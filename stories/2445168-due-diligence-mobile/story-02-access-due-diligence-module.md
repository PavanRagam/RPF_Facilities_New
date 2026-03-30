# User Story: Access Due Diligence Module

**Title**: Access Due Diligence Module from More Drawer  
**Parent Feature**: 2445168 - [MM] Due Diligence Restructure  
**Area Path**: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks  
**Iteration Path**: SpendAndAccounting\PI 26.Q2  
**Launch Project ID**: 2607N-PA  
**Priority**: Critical  
**T-shirt Size**: S  
**Story Points**: 6.5

## Description

### As a PMC user with Due Diligence permissions  
### I want to access the Due Diligence module from the More drawer menu  
### So that I can navigate to prospective site inspections

This story implements the user-facing entry point for the Due Diligence module. DD is accessed via a menu item in the More drawer (not a dedicated bottom tab), similar to how Language Models and AI Data Disclosure are accessed. Tapping the DD menu item navigates to the DueDiligenceList screen showing Active properties by default.

## Acceptance Criteria

### Drawer Menu Item
- [ ] Add "Due Diligence" menu item to `CustomDrawerContent` in `/src/navigation/DrawerNavigator.tsx`
- [ ] Menu item positioned after "Manage AI Data Use" and before "Logout"
- [ ] Label uses i18next: `t('drawer_navigation.due_diligence', 'Due Diligence')`
- [ ] Label styling: `themeStyles.h2` with `{alignItems: 'flex-start'}`
- [ ] Icon (optional): `<Icon name="due-diligence-menu" color={colors.text.primary} size={24} />`

### Permission & Feature Flag Gating
- [ ] Menu item visible only when BOTH conditions are true:
  1. User has permission: `useUserHasRights(['canViewDueDiligence'])` returns `true`
  2. Feature flag: `Config.DUE_DILIGENCE_ENABLE === 'true'`
- [ ] Permission loaded from `STORAGE_KEYS.USER_CONTEXT` in AsyncStorage
- [ ] Feature flag loaded from environment variables (`.env`, `.env.dev`, `.env.sat`, `.env.prod`)
- [ ] If either condition is `false`, menu item not rendered (hidden)

### Navigation Behavior
- [ ] Tapping "Due Diligence" menu item:
  1. Closes the drawer
  2. Navigates to `DueDiligenceList` screen (root of DD stack)
  3. DueDiligenceList defaults to "Active" tab
-  [ ] Navigation uses: `props.navigation.navigate('DueDiligenceList')`
- [ ] DueDiligenceList screen must be registered in `RootStackParamList` (Story 01)

### Online-Only Validation
- [ ] Before navigation, check internet connectivity using existing app utility (e.g., `NetInfo`)
- [ ] If offline, show error dialog:
  - Title: `t('due_diligence.offline_error_title', 'Connection Required')`
  - Message: `t('due_diligence.offline_error_message', 'Due Diligence requires an internet connection. Please connect and try again.')`
  - Button: "OK" (dismisses dialog, stays on current screen)
- [ ] If online, proceed with navigation

### Translation Keys
- [ ] Add keys to i18next localization files (`/src/localization/en.json`):
  ```json
  {
    "drawer_navigation": {
      "due_diligence": "Due Diligence"
    },
    "due_diligence": {
      "offline_error_title": "Connection Required",
      "offline_error_message": "Due Diligence requires an internet connection. Please connect and try again."
    }
  }
  ```

## Non-functional Requirements

### UX / UI Expectations
- Menu item follows existing drawer item patterns (Language Models, AI Data  Disclosure)
- Offline error dialog uses react-native Alert.alert (consistent with app patterns)
- Navigation transition uses default stack animation (slide from right)
- Drawer closes smoothly before navigation starts

### Dependencies
- Requires: Story 01 (Navigation & Module Structure) - DueDiligenceStackNavigator must exist
- Requires: DueDiligenceList screen implementation (Story 03)
- Requires: Permission system configured with `canViewDueDiligence` permission code
- Requires: Feature flag `DUE_DILIGENCE_ENABLE` added to environment files

### Edge Cases
- User taps DD menu item while offline → show error, stay in drawer
- User loses DD permission while drawer is open → menu item disappears on next render
- Feature flag toggled to `false` during session → menu item disappears, graceful degradation
- Deep link to DD screen when permission/flag is false → show error dialog, redirect to Requests tab

## Links

### Related Stories
- Depends on: Story 01 (Navigation & Module Structure)
- Enables: Story 03 (Active Properties List)
- Related: Stories 04-15 (all DD feature stories require access via this entry point)

### Related Documentation
- Codebase reference: `/repos/facilities-rn-mobile/src/navigation/DrawerNavigator.tsx`
- API: User permissions via Unified Login context
- Official spec: "Facilities - Mobile - Due Diligence - v1.docx" Section 1.1

## Mockups & Designs
- Drawer menu mockup: DD item positioned after "Manage AI Data Use"
- Follows existing drawer item styling (themeStyles.h2, left-aligned text)
- Offline error dialog follows standard Alert.alert pattern (title, message, OK button)

