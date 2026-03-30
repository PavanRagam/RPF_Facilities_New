# [Mobile DD] Due Diligence Navigation & Module Structure

**Title**: Due Diligence Navigation & Module Structure  
**Parent Feature**: 2445168 - [MM] Due Diligence Restructure  
**Area Path**: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks  
**Iteration Path**: SpendAndAccounting\PI 26.Q2  
**Launch Project ID**: 2607N-PA  
**Priority**: Critical  
**T-shirt Size**: L  
**Story Points**: 20

## Story
As a **Due Diligence technician**, I want to **have Due Diligence with its own navigation structure and module framework** so that **I can access DD properties and inspections separately from regular site inspections**.

## Description

This story establishes the foundational navigation and module structure for the Due Diligence mobile feature. DD is accessed via the More drawer menu (not a bottom tab) and uses a dedicated stack navigator similar to the existing Inspections module. The module follows the app's existing patterns: drawer navigation, stack navigators, TanStack Query for data fetching, and react-native-paper theming.

## Acceptance Criteria

### Drawer Menu Integration
- [ ] Add "Due Diligence" menu item to `CustomDrawerContent` in `/src/navigation/DrawerNavigator.tsx`
- [ ] Menu item positioned after "Manage AI Data Use" and before "Logout"
- [ ] Label uses i18next translation: `t('drawer_navigation.due_diligence', 'Due Diligence')`
- [ ] Label styling uses `themeStyles.h2` with `{alignItems: 'flex-start'}`
- [ ] Menu item only visible when:
  - User has permission checked via `useUserHasRights(['canViewDueDiligence'])`
  - Feature flag `Config.DUE_DILIGENCE_ENABLE === 'true'` (from environment variables)
- [ ] Tapping menu item navigates to `DueDiligenceList` screen (root of DD stack)

### Due Diligence Stack Navigator
- [ ] Create `DueDiligenceStackNavigator` in `/src/navigation/StackNavigators.tsx`:
  ```typescript
  export const DueDiligenceStackNavigator = () => (
    <DueDiligenceStack.Navigator
      screenOptions={{
        headerShown: false,
      }}>
      <DueDiligenceStack.Screen
        name="DueDiligenceList"
        component={DueDiligenceListScreen}
      />
      <DueDiligenceStack.Screen
        name="ProspectiveSiteDetail"
        component={ProspectiveSiteDetailScreen}
      />
      <DueDiligenceStack.Screen
        name="InspectionDetail"
        component={DDInspectionDetailScreen}
      />
      <DueDiligenceStack.Screen
        name="PerformInspection"
        component={PerformInspectionScreen}
      />
      <DueDiligenceStack.Screen
        name="CreateProspectiveSite"
        component={CreateProspectiveSiteScreen}
        options={{
          cardStyleInterpolator: CardStyleInterpolators.forVerticalIOS,
        }}
      />
      <DueDiligenceStack.Screen
        name="AssignWorkGroup"
        component={AssignWorkGroupScreen}
        options={{
          cardStyleInterpolator: CardStyleInterpolators.forVerticalIOS,
        }}
      />
    </DueDiligenceStack.Navigator>
  );
  ```

### Navigation Type Definitions
- [ ] Add `DueDiligenceStackParamList` to `/src/navigation/types.ts`:
  ```typescript
  export type DueDiligenceStackParamList = {
    DueDiligenceList: undefined;
    ProspectiveSiteDetail: {
      siteGUId: string;
      siteName: string;
    };
    InspectionDetail: {
      inspectionGUId: string;
      siteGUId: string;
      returnToScreen?: string;
    };
    PerformInspection: {
      inspectionGUId: string;
      inspectionType: 'Unit' | 'CommonArea';
      locationName: string;
    };
    CreateProspectiveSite: undefined;
    AssignWorkGroup: {
      siteGUId: string;
      currentWorkGroupId?: string;
      currentTechnicianIds?: string[];
    };
  };
  ```
- [ ] Add to `RootStackParamList` merged type

### Folder Structure
- [ ] Create folder structure:
  ```
  src/
  ├── screens/
  │   └── dueDiligence/
  │       ├── DueDiligenceListScreen.tsx  (Story 03)
  │       ├── ProspectiveSiteDetailScreen.tsx  (Story 06)
  │       ├── DDInspectionDetailScreen.tsx  (Story 07)
  │       ├── PerformInspectionScreen.tsx  (Stories 08-09)
  │       ├── CreateProspectiveSiteScreen.tsx  (Story 11)
  │       └── AssignWorkGroupScreen.tsx  (Story 12)
  ├── components/
  │   └── dueDiligence/
  │       ├── ProspectiveSiteCard.tsx
  │       ├── InspectionCard.tsx
  │       ├── ChecklistSection.tsx
  │       ├── ChecklistItem.tsx
  │       └── PhotoUpload.tsx
  ├── hooks/
  │   └── dueDiligence/
  │       ├── useProspectiveSites.ts
  │       ├── useInspectionDetail.ts
  │       └── useChecklist.ts
  ├── services/
  │   └── dueDiligence/
  │       └── dueDiligenceService.ts
  └── types/
      └── dueDiligence/
          ├── ProspectiveSite.ts
          ├── DDInspection.ts
          └── Checklist.ts
  ```

### Feature Flag Configuration
- [ ] Add to `.env`, `.env.dev`, `.env.sat`, `.env.prod`:
  ```
  DUE_DILIGENCE_ENABLE=true
  ```
- [ ] Feature flag follows existing pattern (same as `INSPECTIONS_ENABLE`, `MAKEREADY_ENABLE`)

### Permission Check
- [ ] Permission check using `useUserHasRights(['canViewDueDiligence'])` hook
- [ ] Hook follows existing pattern (same as Inspections: `useUserHasRights(['8vwsr', '8addsr', '8edsr'])`)
- [ ] Permission loaded from `STORAGE_KEYS.USER_CONTEXT` (AsyncStorage)
- [ ] If permission not granted, DD menu item hidden

### API Service Layer
- [ ] Create `/src/services/dueDiligence/dueDiligenceService.ts`:
  - Uses existing API utility patterns from app
  - Base URL from environment configuration
### API Service Layer
- [ ] Create `/src/services/dueDiligence/dueDiligenceService.ts`:
  - Uses existing API utility patterns from app
  - Base URL from environment configuration
  - Example methods:
    ```typescript
    export const getDueDiligenceSites = (params) => api.get('/Onesite/DueDiligence/Sites', { params });
    export const getDueDiligenceInspections = (siteId) => api.get(`/Onesite/DueDiligence/Site/${siteId}/Inspections`);
    export const getInspectionDetail = (inspectionId) => api.get(`/Onesite/DueDiligence/Inspection/${inspectionId}`);
    ```

### React Query Hooks
- [ ] Create TanStack Query hooks following app patterns:
  ```typescript
  // Example: useProspectiveSites
  export const useProspectiveSites = (filters) => {
    return useQuery({
      queryKey: ['dueDiligence', 'sites', filters],
      queryFn: () => getDueDiligenceSites(filters),
      staleTime: 5 * 60 * 1000, // 5 minutes
    });
  };
  ```
- [ ] Hooks use AsyncStorage persistence via `@tanstack/query-async-storage-persister`

## Technical Notes

### Architecture
- Due Diligence module is accessed via **drawer navigation** (not bottom tabs like Requests/Inspections)
- Uses dedicated stack navigator (`DueDiligenceStackNavigator`) isolated from other modules
- Module follows existing patterns: drawer → stack → screens (same as Inspections module)
- Feature flag `Config.DUE_DILIGENCE_ENABLE` controls module visibility
- Permission check `canViewDueDiligence` gates drawer menu item display

### Component Structure
- `CustomDrawerContent` in `/src/navigation/DrawerNavigator.tsx` renders DD menu item
- `DueDiligenceStackNavigator` in `/src/navigation/StackNavigators.tsx` manages DD screen stack
- Navigation types in `/src/navigation/types.ts` define `DueDiligenceStackParamList`
- Folder structure: `src/screens/dueDiligence/`, `src/components/dueDiligence/`, `src/hooks/dueDiligence/`, `src/services/dueDiligence/`, `src/types/dueDiligence/`

### Data Flow
- TanStack Query hooks (e.g., `useProspectiveSites`) fetch DD data via `dueDiligenceService.ts`
- AsyncStorage persistence via `@tanstack/query-async-storage-persister` enables offline data access
- Redux slices (if needed) follow pattern: `dueDiligence: combineReducers({ properties, inspections, ... })`
- API service layer uses existing API utility patterns with base URL from environment config

### Component Patterns
- Stack navigator screens use `headerShown: false` (custom headers in each screen)
- Modal screens (CreateProspectiveSite, AssignWorkGroup) use `CardStyleInterpolators.forVerticalIOS`
- Drawer menu item uses `useUserHasRights` hook for permission check + feature flag check
- Navigation params use TypeScript types from `DueDiligenceStackParamList`

### Performance Considerations
- Lazy loading: Only load DD module assets when user has permission + feature enabled
- TanStack Query staleTime: 5 minutes (reduces unnecessary API calls)
- AsyncStorage persistence: Cached data available offline
- Navigation state persistence: User returns to last DD screen on app restart

## Non-functional Requirements

### UX / UI Expectations
- Navigation follows existing app patterns (drawer menu + stack navigator)
- Uses react-native-paper theme system (CustomTheme, commonStyles, themeStyles)
- Icon component follows app pattern: `<Icon name="due-diligence" color={color} />`
- Translations use i18next pattern: `t('due_diligence.key', 'Fallback')`
- Feature flag and permission checks follow existing patterns

### Dependencies
- Depends on: Existing navigation infrastructure, authentication, permissions system
- Required for: All other DD stories (02-15)
- Blocks: All DD feature stories until navigation framework is in place

### Edge Cases
- User loses DD permission while using module → show error, redirect to Requests tab
- Feature flag disabled during active use → graceful degradation, show message
- Deep link to DD screen without permission → show error dialog
- Navigation state persistence on app restart

## Links

### Related Stories
- Blocks: Stories 02-15 (all DD features depend on this navigation structure)
- Related: Story 02 (Access Module - implements drawer menu integration specifics)

### Related Documentation
- Codebase reference: `/repos/facilities-rn-mobile/src/navigation/`
- API endpoints: `/Onesite/DueDiligence/*`
- Official spec: "Facilities - Mobile - Due Diligence - v1.docx"

## Mockups & Designs
- Navigation pattern follows existing Inspections module
- See InspectionStackNavigator in codebase as reference implementation
- Drawer menu mockup: DD option between "Manage AI Data Use" and "Logout"

```typescript
// src/store/index.ts
import { configureStore } from '@reduxjs/toolkit';
import dueDiligencePropertiesReducer from './slices/dueDiligencePropertiesSlice';
import dueDiligenceInspectionsReducer from './slices/dueDiligenceInspectionsSlice';
// ... other DD slices

export const store = configureStore({
  reducer: {
    // Existing slices
    auth: authReducer,
    serviceRequests: serviceRequestsReducer,
    inspections: inspectionsReducer,
    
    // Due Diligence module
    dueDiligence: combineReducers({
      properties: dueDiligencePropertiesReducer,
      inspections: dueDiligenceInspectionsReducer,
      inspectionDetails: dueDiligenceInspectionDetailsReducer,
      photos: dueDiligencePhotosReducer,
      offline: dueDiligenceOfflineReducer,
      photoQueue: dueDiligencePhotoQueueReducer
    })
  }
});
```

## Dependencies
- **Foundation Story**: Must be implemented first (enables all other DD stories)
- **Library**: `@react-navigation/native`, `@react-navigation/stack`, `@react-navigation/bottom-tabs` (already in project)
- **Library**: `@reduxjs/toolkit`, `react-redux` (already in project)
- **Library**: `launchdarkly-react-native-client-sdk` for feature flags (already in project)
- **Permission API**: Unified Login user profile endpoint returns `canViewDueDiligence` boolean

## Design Notes
- DD tab icon should be visually distinct from Inspections tab (clipboard with checklist vs. clipboard with magnifying glass)
- Module isolation: No imports from `src/screens/inspections/` into `src/screens/dueDiligence/` (clean separation)
- Shared UI components (e.g., `PhotoPicker`, `LoadingSpinner`) can be imported from `src/components/common/`
- Redux slices namespaced under `dueDiligence` to avoid naming conflicts with Inspections module

## Test Cases
1. **Tab Visibility - Enabled**: Feature flag `true`, permission `true` → DD tab visible
2. **Tab Visibility - Flag Off**: Feature flag `false` → DD tab hidden
3. **Tab Visibility - No Permission**: Permission `false` → DD tab hidden
4. **Navigation - Property to Inspection**: Tap property → Navigates to Inspection List with correct propertyId
5. **Navigation - Back Button**: From Item Detail, tap back → Returns to Perform Inspection
6. **Navigation - Deep Link**: Open `facilities://duediligence/property/12345` → Opens Inspection List for property 12345
7. **Navigation - Deep Link No Permission**: Deep link, user lacks permission → Alert "You do not have permission"
8. **Error Boundary**: Throw error in Item Detail → Error screen shows with "Go Back" button
9. **Redux State Isolation**: Update DD inspection → Regular inspections state unaffected
10. **Offline Storage Isolation**: Cache DD inspections → Regular inspections cache separate

## Links
- **Mobile DD Documentation**: `tasks/due-diligence-restructure-2445168/mobile-due-diligence-documentation.md` (Section: "Architectural Approach - Separate Module")
- **React Navigation Docs**: https://reactnavigation.org/docs/stack-navigator
- **Redux Toolkit Docs**: https://redux-toolkit.js.org/
- **LaunchDarkly RN SDK**: https://docs.launchdarkly.com/sdk/client-side/react/react-native
