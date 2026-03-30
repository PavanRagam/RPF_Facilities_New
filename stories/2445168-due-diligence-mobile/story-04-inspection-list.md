# [Mobile DD] Inspection List for Selected Site

**Title**: DD Inspection List for Selected Site  
**Parent Feature**: 2445168 - [MM] Due Diligence Restructure  
**Area Path**: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks  
**Iteration Path**: SpendAndAccounting\PI 26.Q2  
**Launch Project ID**: 2607N-PA  
**Priority**: High  
**T-shirt Size**: M  
**Story Points**: 13

## Story
As a **Facilities technician**, I want to **view all Due Diligence inspections for a selected prospective site** so that **I can see inspection details and perform new inspections**.

## Description

This story implements the inspection list screen that displays all DD inspections (unit + common area) for a selected prospective site. Follows InspectionListScreen patterns with TanStack Query, card components, and pull-to-refresh.

## Acceptance Criteria

### Screen Structure & Navigation
- [ ] DueDiligenceSiteInspectionsScreen component at `src/screens/dueDiligence/DueDiligenceSiteInspectionsScreen.tsx`
- [ ] Navigation from DueDiligenceListScreen: Card tap passes `{ siteId: number, siteName: string }`
- [ ] Screen title shows site name from params: `route.params.siteName`
- [ ] Back button returns to DueDiligenceListScreen with Active tab selected
- [ ] Header shows "+ New Inspection" button (only when online, disabled offline)

### Data Fetching (TanStack Query)
- [ ] Custom hook `useDueDiligenceSiteInspectionsLogic` at `src/hooks/dueDiligence/useDueDiligenceSiteInspectionsLogic.ts`
- [ ] Hook uses `useQuery` with queryKey: `['dueDiligence', 'inspections', siteId]`
- [ ] Query calls `dueDiligenceService.getSiteInspections(siteId)` (fetches all, no pagination per spec)
- [ ] StaleTime: 5 minutes (300000ms)
- [ ] AsyncStorage persistence via query-async-storage-persister
- [ ] Loading state: Shows ActivityIndicator while `isLoading === true`
- [ ] Error handling: Shows error message with retry button on failure
- [ ] Pull-to-refresh gesture triggers `refetch()`

### Inspection Card Display
- [ ] FlatList renders array of DD inspections
- [ ] Each card shows:
  - Location: `${buildingName} - Unit ${unitNumber}` OR `${commonAreaName}`
  - Checklist type: `${checklistName}` (e.g., "Unit Inspection", "Common Area Inside")
  - Status badge: Blue (New), Yellow (In Progress), Green (Completed)
  - Created date: `formatDate(createDate, 'MM/DD/YYYY')`
  - Photo count: Icon + count (e.g., "5 photos") if `imageCount > 0`
  - Occupied indicator (unit inspections only): Green chip "Occupied" or Gray chip "Vacant"
- [ ] Card styling uses themed styles with `commonStyles(theme)` and `themeStyles.h2`
- [ ] Card tap navigates to InspectionDetailScreen with `{ inspectionId: number }`

### Create New Inspection
- [ ] "+ New Inspection" button in heade right (TouchableOpacity with icon)
- [ ] Button text: `t('due_diligence.new_inspection', '+ New Inspection')`
- [ ] Button tap navigates to CreateProspectiveSite screen (Story 10) with vertical modal animation
- [ ] **Online-only**: Before navigation, check `NetInfo.fetch()` for connection
- [ ] If offline: Show Alert dialog with title `t('due_diligence.offline_error_title')`, message `t('due_diligence.create_offline_message')`, OK button dismisses
- [ ] Button disabled when offline (grayed out with tooltip icon)

### Empty States
- [ ] No inspections for site: Shows Icon (name: 'empty-state-inspection') + message `t('due_diligence.no_inspections', 'No inspections yet')` + subtext `"Tap + New Inspection to get started"`
- [ ] Empty state follows InspectionListScreen empty state pattern

### Offline Support (Online-Only Module)
- [ ] Cached inspection data from AsyncStorage displays while offline (TanStack Query automatic)
- [ ] Pull-to-refresh disabled when offline (shows toast: "Connect to internet to refresh")
- [ ] "+ New Inspection" button disabled offline
- [ ] Inspection card tap navigates even when offline (detail view shows cached data)

## Translation Keys Required
- [ ] `due_diligence.inspections_title` — default: "Inspections"
- [ ] `due_diligence.new_inspection` — default: "+ New Inspection"
- [ ] `due_diligence.no_inspections` — default: "No inspections yet"
- [ ] `due_diligence.no_inspections_subtext` — default: "Tap + New Inspection to get started"
- [ ] `due_diligence.status_new` — default: "New"
- [ ] `due_diligence.status_in_progress` — default: "In Progress"
- [ ] `due_diligence.status_completed` — default: "Completed"
- [ ] `due_diligence.occupied` — default: "Occupied"
- [ ] `due_diligence.vacant` — default: "Vacant"
- [ ] `due_diligence.photo_count` — default: "{count} photos"
- [ ] `due_diligence.offline_error_title` — default: "Offline"
- [ ] `due_diligence.create_offline_message` — default: "Connect to internet to create new inspection"

## Technical Notes

### Architecture
- Screen component: `DueDiligenceSiteInspectionsScreen` at `src/screens/dueDiligence/DueDiligenceSiteInspectionsScreen.tsx`
- Custom hook: `useDueDiligenceSiteInspectionsLogic` manages data fetching, state, and pull-to-refresh
- Navigation: Receives `{ siteId: number, siteName: string }` from DueDiligenceListScreen card tap
- API endpoint: `GET /Onesite/DueDiligence/Site/{siteId}/Inspections` returns all inspections (no pagination)

### Component Structure
- FlatList with inspection cards (TouchableOpacity wrappers)
- Card component structure: Location header, checklist type, status badge, created date, photo count, occupied/vacant chip (units only)
- Header: Back button (left), site name (center), "+ New Inspection" button (right)
- Empty state: Icon + message + subtext (follows InspectionListScreen pattern)
- Loading state: ActivityIndicator centered on screen
- Error state: Error message + retry button

### Data Flow
- TanStack Query: `useQuery` with queryKey `['dueDiligence', 'inspections', siteId]`
- Query function: `dueDiligenceService.getSiteInspections(siteId)`
- Stale time: 5 minutes (300000ms)
- AsyncStorage persistence: Cached data available offline via `query-async-storage-persister`
- Refetch triggered by: Pull-to-refresh gesture, retry button on error
- Cache invalidation: Triggered after creating new inspection (Story 10)

### Component Patterns
- Pull-to-refresh: `RefreshControl` component on FlatList with `onRefresh={() => refetch()}`
- Status badges: Blue (New), Yellow (In Progress), Green (Completed) with styled Text components
- Occupied/Vacant chips: Green (#4CAF50) for Occupied, Gray (#9E9E9E) for Vacant
- Photo count: Camera icon + badge with `imageCount` value
- Offline detection: `NetInfo.fetch()` checks connection before "+ New Inspection" navigation
- Card navigation: `navigation.navigate('InspectionDetail', { inspectionId })`

### Performance Considerations
- FlatList with `keyExtractor={(item) => item.inspectionId.toString()}`
- No pagination (fetches all inspections per spec - expected <100 per site)
- AsyncStorage caching reduces API calls on subsequent visits
- TanStack Query automatic request cancellation on component unmount

## Dependencies

### Blocking
- [Story 01 - Navigation & Module Structure](story-01-navigation-module-structure.md): DueDiligenceStackNavigator must include DueDiligenceSiteInspections screen
- [Story 03 - Active Tab - Prospective Site List](story-03-active-tab.md): User must be able to select site from list to navigate to this screen

### Related
- [Story 07 - Inspection Detail](story-07-inspection-detail.md): Card tap navigates to detail screen
- [Story 10 - Create New Inspection](story-10-create-inspection.md): Header "+ New Inspection" button navigates to create screen

### External
- API: `dueDiligenceService.getSiteInspections(siteId)` from `/Onesite/DueDiligence/Site/{siteId}/Inspections`
- Translation keys: All `due_diligence.*` keys must be added to i18n files
- Navigation types: `DueDiligenceStackParamList` must include `DueDiligenceSiteInspections` screen params

## Non-functional Requirements

### UX Expectations
- Screen follows InspectionListScreen.tsx patterns (TanStack Query custom hook, card components, pull-to-refresh)
- Inspection cards use TouchableOpacity with activeOpacity={0.7}
- Loading states show ActivityIndicator centered on screen
- Error states show retry button to call `refetch()`
- Occupied/Vacant chips use colors: green (#4CAF50) for Occupied, gray (#9E9E9E) for Vacant
- Photo count icon: 'camera' icon with badge showing count

### Edge Cases
- Site with 0 inspections: Shows empty state with "+ New Inspection" button enabled
- API returns empty array: Shows empty state
- Image count is 0 or null: Photo count not displayed
- Unit inspection with isOccupied === null: Default to "Vacant" chip
- Screen unmounts during data fetch: TanStack Query cancels request automatically
- Permission revoked while on screen: Query fails, error handler shows message, back button navigates to previous screen
- Create button tapped while offline: Alert dialog shows error, stays on current screen

## Links

### Depends On
- [Story 01 - Navigation & Module Structure](story-01-navigation-module-structure.md)
- [Story 03 - Active Tab - Prospective Site List](story-03-active-tab.md)

### Enables
- [Story 07 - Inspection Detail](story-07-inspection-detail.md)
- [Story 10 - Create New Inspection (Unit or Common Area)](story-10-create-inspection.md)

### Related
- [Story 08 - Perform Unit Inspection](story-08-perform-unit-inspection.md)
- [Story 09 - Perform Common Area Inspection](story-09-perform-common-area-inspection.md)

### Codebase References
- `/repos/facilities-rn-mobile/src/screens/inspections/InspectionListScreen.tsx` (pattern reference)
- API: `/Onesite/DueDiligence/Site/{siteId}/Inspections` (GET returns all inspections)

## Mockups & Designs

### Inspection List Layout
```
┌─────────────────────────────────┐
│ < Site Name       [+ New Insp.] │  Header with back + create button
├─────────────────────────────────┤
│ ┌─────────────────────────────┐ │
│ │ Building A - Unit 101    [NE]│ │  Inspection card with status badge
│ │ Unit Inspection             │ │
│ │ Created 01/15/2025 [Occupied]│ │  Occupied chip
│ │ 📷 5 photos                 │ │  Photo count
│ └─────────────────────────────┘ │
│ ┌─────────────────────────────┐ │
│ │ Pool Area                [IP]│ │
│ │ Common Area Inside Insp.    │ │
│ │ Created 01/12/2025          │ │
│ │ 📷 2 photos                 │ │
│ └─────────────────────────────┘ │
│                                 │
└─────────────────────────────────┘
```

### Empty State
```
┌─────────────────────────────────┐
│ < Site Name       [+ New Insp.] │
├─────────────────────────────────┤
│                                 │
│         [📋 Icon]               │
│     No inspections yet          │
│  Tap + New Inspection to start  │
│                                 │
└─────────────────────────────────┘
```
