# Test Plan — RN Mobile MLKit Upgrade

## Scope
Validate that upgrading the MLKit-related libraries in the RN mobile app does not regress:
- Barcode scanning functionality (VisionCamera + barcode scanner)
- MLKit translation functionality
- iOS/Android builds (debug + at least one release build)

Not in scope:
- UX changes or new scanning/translation behaviors

## Test Scenarios
- [ ] JS unit tests pass (`yarn test`)
- [ ] iOS pods install succeeds via bundler (`bundle exec pod install`)
- [ ] iOS debug build succeeds (Xcode build)
- [ ] Android debug build succeeds (`./gradlew assembleDebug`)
- [ ] Barcode scanning smoke test (success path)
- [ ] Barcode scanning smoke test (no-scan timeout path)
- [ ] Translation smoke test (model download + translate)
- [ ] App state smoke test (background/foreground scanner reset)

## Manual Smoke Details

### Barcode scanning — success path
1. Navigate to a screen that opens the scanner overlay (e.g., Inventory flow).
2. Confirm camera preview renders.
3. Scan each of the configured barcode types if you have samples:
   - `ean-13`, `code-128`, `code-39`, `code-93`, `qr`, `itf`, `upc-e`, `aztec`
4. Verify:
   - `onBarcodeScanned(serial)` fires once per barcode (debounced ~1s)
   - Any downstream UI that consumes the serial behaves as before

### Barcode scanning — no-scan timeout
1. Open scanner overlay.
2. Do not scan anything for 15 seconds.
3. Verify `onScanFailed()` is invoked and the parent flow handles it correctly.
4. If the parent dismisses a sheet/modal and increments `timeoutResetKey`, verify the 15s timer restarts.

### Torch toggle
1. Tap the torch button.
2. Verify:
   - torch state flips (`torch on`/`torch off` label)
   - camera torch visibly toggles on a physical device (simulators may not reflect torch behavior)

### Background/foreground
1. Open scanner.
2. Send app to background and return to foreground.
3. Verify scanner restarts and does not crash (the component increments internal `resetKey`).

### Translation
1. Set app language to a non-English language (any supported by `LANG_TAGS`).
2. Trigger a translation flow that uses `translateWithFallback`.
3. Verify:
   - model download occurs (first run)
   - translation result is non-empty and consistent with baseline

## Automation (existing)
- Jest tests:
  - Translation coverage exists in [repos/facilities-rn-mobile/src/services/__tests__/TranslationService.test.ts](repos/facilities-rn-mobile/src/services/__tests__/TranslationService.test.ts)

## Exit Criteria
- All scenarios checked above pass on at least one iOS device/simulator and one Android device/emulator
- No new crashes or native-link errors introduced by dependency upgrades
