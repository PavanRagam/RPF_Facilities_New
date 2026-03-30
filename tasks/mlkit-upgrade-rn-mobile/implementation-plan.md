# Implementation Plan — RN Mobile MLKit Upgrade

## Goal
Upgrade the React Native mobile app’s MLKit-backed features to the latest compatible library versions (translation + barcode scanning) and validate iOS/Android builds and core flows.

**In-scope**
- Barcode scanning: `react-native-vision-camera` + `@mgcrea/vision-camera-barcode-scanner`
- On-device translation: `react-native-mlkit-translate-text`

**Out of scope**
- Any UX changes to scanning/translation flows
- Any React Native version upgrade (but we’ll call out the current RN version mismatch below)

## Current State (as of `16KBpage` branch)
- React Native version: `0.77.2`
- Translation: `react-native-mlkit-translate-text` `^1.0.3` (already at latest from prior discovery)
- Barcode scanning:
  - `react-native-vision-camera` `^4.6.4` (latest found: `4.7.3`)
  - `@mgcrea/vision-camera-barcode-scanner` `^0.12.1` (latest found: `0.12.3`)
- Barcode scanner implementation: [repos/facilities-rn-mobile/src/components/screens/BarcodeScanner/BarcodeScanner.tsx](repos/facilities-rn-mobile/src/components/screens/BarcodeScanner/BarcodeScanner.tsx)
  - Uses `useCameraDevices()` + `getCameraDevice()` and `useBarcodeScanner()`
  - Uses `react-native-worklets-core` `Worklets.createRunOnJS(...)` to bridge from worklet → JS
  - Has app-state resume reset and a 15s “no barcode” timeout
- iOS: Podfile enforces `platform :ios, '15.5'` specifically for `GoogleMLKit/Translate`

## Steps

### 0) Prereqs / unblockers (iOS toolchain)
1. Fix local Ruby toolchain so `bundler` and CocoaPods run cleanly.
   - Repo constraint is `ruby >= 2.6.10` (Gemfile).
   - CocoaPods is currently locked via bundler (Gemfile.lock shows `cocoapods 1.15.2`), so prefer `bundle exec pod install`.
   - Choose one path (lowest friction):
     - `rbenv` or `asdf` with a Ruby version you already standardize on (3.1/3.2 are typical), OR
     - system Ruby if it satisfies Gemfile and you can install CocoaPods.
2. In `repos/facilities-rn-mobile/ios` run pods via bundler (to match Gemfile.lock):
   - `bundle install`
   - `bundle exec pod install`

**Exit for this step:** `bundle exec pod install` succeeds without ruby-version errors.

### 1) Baseline snapshot (before changing versions)
1. From `repos/facilities-rn-mobile/`:
   - `yarn install`
   - `yarn test`
2. Build sanity (to ensure issues aren’t pre-existing):
   - Android: `cd android && ./gradlew assembleDebug`
   - iOS (after pods): open Xcode workspace and build `facilitiesApp` (or `yarn ios` if that’s your normal flow)

**Exit for this step:** tests pass and both platforms build at HEAD.

### 2) Upgrade JS dependencies (barcode stack)
1. Update [repos/facilities-rn-mobile/package.json](repos/facilities-rn-mobile/package.json):
   - Bump `react-native-vision-camera` from `^4.6.4` → `^4.7.3`
   - Bump `@mgcrea/vision-camera-barcode-scanner` from `^0.12.1` → `^0.12.3`
2. `yarn install`

**Notes**
- Translation lib stays pinned at `^1.0.3` unless a newer release is verified.
- Keep `react-native-worklets-core` as-is initially; only bump if required by peer dependency constraints.

**Exit for this step:** `yarn install` completes; TypeScript compiles (no missing types).

### 3) Re-sync native dependencies
1. iOS:
   - `cd ios && bundle exec pod install`
   - If CocoaPods resolution is odd after upgrades, do a clean re-resolve:
     - delete `ios/Pods`, `ios/Podfile.lock` (only if needed)
     - rerun `bundle exec pod install`
2. Android:
   - `cd android && ./gradlew clean`
   - `./gradlew assembleDebug`

**Exit for this step:** iOS pods install and Android debug build succeed.

### 4) Fix any API changes in barcode scanning code
Target file: [repos/facilities-rn-mobile/src/components/screens/BarcodeScanner/BarcodeScanner.tsx](repos/facilities-rn-mobile/src/components/screens/BarcodeScanner/BarcodeScanner.tsx)

Things to verify/adjust after dependency bumps:
1. **VisionCamera device hooks:** if `useCameraDevices()` / `getCameraDevice()` are deprecated/changed, migrate to the current recommended API (often `useCameraDevice('back')`) with minimal behavior change.
2. **`useBarcodeScanner` contract:** confirm `barcodeTypes` typing and `onBarcodeScanned` payload shape still matches; adjust `BarcodeType[]` casting only if required.
3. **Worklets bridge:** ensure `Worklets.createRunOnJS` remains correct for the versions in use.
4. **Runtime behavior checks remain intact:**
   - debounce (1s)
   - 15s “no scan” timeout (resets via `timeoutResetKey`)
   - app foreground → restart camera by `setResetKey`

**Exit for this step:** app builds and scanner screen loads without runtime errors.

### 5) Validate translation flow still works
Primary implementation:
- [repos/facilities-rn-mobile/src/services/TranslationService.ts](repos/facilities-rn-mobile/src/services/TranslationService.ts)
- Tests: [repos/facilities-rn-mobile/src/services/__tests__/TranslationService.test.ts](repos/facilities-rn-mobile/src/services/__tests__/TranslationService.test.ts)

1. Run `yarn test` and ensure translation tests remain green.
2. Manual smoke on device/simulator:
   - non-English language selected
   - model download path still succeeds
   - `translateWithFallback` path works

**Exit for this step:** tests pass and manual translation works.

### 6) Ship-ready validation
1. Android release build (optional but recommended for native-link regressions):
   - `yarn android:satbuild` or `cd android && ./gradlew assembleRelease`
2. iOS archive build (if your CI does this, align with pipeline):
   - Xcode Archive

**Exit for this step:** no build-time native linkage errors in release mode.

## Risks / Unknowns
- **Branch baseline:** this plan is based on the `16KBpage` branch (RN `0.77.2`). If you intend to ship from another branch, re-verify dependency versions and native configs there.
- **iOS Ruby/CocoaPods environment:** local ruby mismatch can block all iOS validation until resolved.
- **Peer dependency constraints:** `@mgcrea/vision-camera-barcode-scanner` may require minimum VisionCamera/worklets versions; expect possible peer bumps.
- **Camera permissions / entitlements:** if upstream changes require additional permissions, iOS/Android manifests may need adjustment.

## Validation
- `yarn test` passes
- Android builds: `./gradlew assembleDebug` (and ideally `assembleRelease`)
- iOS builds after `bundle exec pod install`
- Manual smoke:
  - Barcode scan success path calls `onBarcodeScanned(serial)`
  - 15s no-scan triggers `onScanFailed()`
  - Torch toggle works
  - Background → foreground resets camera without crash
  - Translation model download + translate still works
