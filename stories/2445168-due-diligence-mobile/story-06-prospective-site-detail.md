# [Mobile DD] Prospective Site Detail View

**Title**: Prospective Site Detail View (Due Diligence Module)  
**Parent Feature**: 2445168 - [MM] Due Diligence Restructure  
**Area Path**: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks  
**Iteration Path**: SpendAndAccounting\PI 26.Q2  
**Launch Project ID**: 2607N-PA  
**Priority**: Medium  
**T-shirt Size**: M  
**Story Points**: 13

## Story
As a **Facilities technician**, I want to **view detailed information about a prospective site** so that **I can access site attributes and perform actions (assign, complete, cancel, re-open)**.

## Description

This story implements the detail view screen for a selected prospective site, showing site information, attributes, and a context menu with site-level actions. Navigation leads to inspection list.

## Acceptance Criteria

### Screen Structure & Navigation
- [ ] ProspectiveSiteDetailScreen component at `src/screens/dueDiligence/ProspectiveSiteDetailScreen.tsx`
- [ ] Navigation from DueDiligenceListScreen: Card tap passes `{ siteId: number }`
- [ ] Screen title: Site number `${siteNumber}`
- [ ] Back button returns to DueDiligenceListScreen (preserves tab: Active or Completed)
- [ ] 3-dot menu button in header right (TouchableOpacity)

### Data Fetching (TanStack Query)
- [ ] Custom hook `useProspectiveSiteDetail` at `src/hooks/dueDiligence/useProspectiveSiteDetail.ts`
- [ ] Hook uses `useQuery` with queryKey: `['dueDiligence', 'siteDetail', siteId]`
- [ ] Query calls `dueDiligenceService.getSiteDetail(siteId)`
- [ ] StaleTime: 5 minutes (300000ms)
- [ ] AsyncStorage persistence via query-async-storage-persister
- [ ] Loading state: Shows ActivityIndicator while `isLoading === true`
- [ ] Error handling: Shows error message with retry button on failure

### Site Information Display
- [ ] Section header: `t('due_diligence.site_information', 'Site Information')` with `themeStyles.sectionHeaderText`
- [ ] Site Name: `${siteName}` with `themeStyles.h2`
- [ ] Full Address: `${street}, ${city}, ${state} ${zipCode}` with `themeStyles.body`
- [ ] Assignment: `t('due_diligence.assigned_to', 'Assigned To')`: `${assignedToName}` with `themeStyles.body`
- [ ] Status: Badge showing status (Blue: New, Yellow: In Progress, Green: Completed, Gray: Canceled)
- [ ] Created Date: `formatDate(createDate, 'MM/DD/YYYY')`
- [ ] Completed Date (if status is Completed or Canceled): `formatDate(completeDate, 'MM/DD/YYYY')`

### Site Attributes Display
- [ ] Section header: `t('due_diligence.site_attributes', 'Site Attributes')` with `themeStyles.sectionHeaderText`
- [ ] Number of Units: `${unitCount} Units`
- [ ] Number of Common Areas: `${commonAreaCount} Common Areas`
- [ ] Styling uses `commonStyles(theme)` and `themeStyles.body`

### Context Menu (3-Dot Menu)
- [ ] 3-dot button opens BottomSheet with action options
- [ ] Actions displayed based on site status (context-sensitive):
  - **Always available**:
    - Edit Site (Story 11 - Edit mode)
    - Assign/Re-assign Work Group (Story 12)
  - **Only if status = In Progress**:
    - Complete Due Diligence (Story 13)
    - Cancel Due Diligence (Story 14)
  - **Only if status = Completed**:
    - Re-open Due Diligence (Story 15)
- [ ] BottomSheet follows app pattern with CardStyleInterpolators.forVerticalIOS
- [ ] Selecting action closes sheet and navigates to appropriate screen/modal

### Perform Inspections Button
- [ ] Primary button at bottom: `t('due_diligence.perform_inspections', 'Perform Inspections')`
- [ ] Button styling: Primary CTA (blue background, white text, rounded corners)
- [ ] Tap navigates to DueDiligenceSiteInspectionsScreen (Story 04) with `{ siteId, siteName }`
- [ ] Button enabled for all statuses (view inspections even if completed/canceled)

### Offline Support (Online-Only Module)
- [ ] Cached site detail from AsyncStorage displays while offline (TanStack Query automatic)
- [ ] Context menu actions that require API calls (Complete, Cancel, Re-open, Assign) disabled when offline
- [ ] Tapping disabled action shows Alert dialog: `t('due_diligence.offline_error_title')` / `t('due_diligence.action_offline_message')`
- [ ] "Perform Inspections" button enabled offline (navigates to cached inspection list)

## Translation Keys Required
- [ ] `due_diligence.site_information` — default: "Site Information"
- [ ] `due_diligence.site_attributes` — default: "Site Attributes"
- [ ] `due_diligence.assigned_to` — default: "Assigned To"
- [ ] `due_diligence.units_count` — default: "{count} Units"
- [ ] `due_diligence.common_areas_count` — default: "{count} Common Areas"
- [ ] `due_diligence.perform_inspections` — default: "Perform Inspections"
- [ ] `due_diligence.edit_site` — default: "Edit Site"
- [ ] `due_diligence.assign_work_group` — default: "Assign Work Group"
- [ ] `due_diligence.complete_dd` — default: "Complete Due Diligence"
- [ ] `due_diligence.cancel_dd` — default: "Cancel Due Diligence"
- [ ] `due_diligence.reopen_dd` — default: "Re-open Due Diligence"
- [ ] `due_diligence.action_offline_message` — default: "Connect to internet to perform this action"

## Technical Notes

### Architecture
- Screen component: `ProspectiveSiteDetailScreen` at `src/screens/dueDiligence/ProspectiveSiteDetailScreen.tsx`
- Custom hook: `useProspectiveSiteDetail` manages data fetching with TanStack Query
- Navigation: Receives `{ siteId: number }` from DueDiligenceListScreen (Active or Completed tab)
- API endpoint: `GET /Onesite/DueDiligence/SiteDetail/{siteId}` returns site detail object
- Context menu: BottomSheet component with context-sensitive actions based on site status

### Component Structure
- ScrollView with two main sections: Site Information, Site Attributes
- Header: Back button (left), site number (center), 3-dot menu button (right)
- Site Information section: Site name, full address, assignment, status badge, dates
- Site Attributes section: Unit count, common area count
- Fixed bottom button: "Perform Inspections" (primary CTA)
- Context menu (BottomSheet): Edit, Assign, Complete, Cancel, Re-open (status-dependent)

### Data Flow
- TanStack Query: `useQuery` with queryKey `['dueDiligence', 'siteDetail', siteId]`
- Query function: `dueDiligenceService.getSiteDetail(siteId)`
- Stale time: 5 minutes (300000ms)
- AsyncStorage persistence: Cached data available offline
- Context menu actions: API calls disabled when offline, Alert shown on tap
- Navigation to inspections: Always enabled (offline-friendly, shows cached data)

### Component Patterns
- 3-dot menu: TouchableOpacity opens BottomSheet with vertical modal animation
- Status badge: Context-aware styling (Blue: New, Yellow: In Progress, Green: Completed, Gray: Canceled)
- Context-sensitive actions: Menu items shown/hidden based on `siteStatus`:
  - Always: Edit, Assign
  - `status === 'In Progress'`: Complete, Cancel
  - `status === 'Completed'`: Re-open
- Offline detection: `NetInfo.fetch()` checks connection before API-dependent actions
- Navigation patterns: Back preserves originating tab (Active or Completed), forward to inspection list passes `{ siteId, siteName }`

### Performance Considerations
- ScrollView (not FlatList) - limited content, no virtualization needed
- TanStack Query caching: Reduces API calls on re-visits
- Offline-first: Cached data displayed immediately, refetch in background
- Context menu lazy loading: BottomSheet component only rendered when opened

## Dependencies

### Blocking
- [Story 01 - Navigation & Module Structure](story-01-navigation-module-structure.md): DueDiligenceStackNavigator must include ProspectiveSiteDetail screen
- [Story 03 - Active Tab - Prospective Site List](story-03-active-tab.md) OR [Story 05 - Completed Tab](story-05-completed-canceled-tab.md): Navigation source (card tap from list)

### Related
- [Story 04 - Inspection List for Selected Site](story-04-inspection-list.md): "Perform Inspections" button navigates to inspection list
- [Story 11 - Create/Edit Prospective Site](story-11-new-prospective-site.md): Context menu "Edit Site" action
- [Story 12 - Assign Work Group](story-12-assign-work-group-technicians.md): Context menu "Assign" action
- [Story 13 - Complete Due Diligence](story-13-complete-due-diligence.md): Context menu "Complete" action (In Progress sites only)
- [Story 14 - Cancel Due Diligence](story-14-cancel-due-diligence.md): Context menu "Cancel" action (In Progress sites only)
- [Story 15 - Re-open Due Diligence](story-15-reopen-due-diligence.md): Context menu "Re-open" action (Completed sites only)

### External
- API: `dueDiligenceService.getSiteDetail(siteId)` from `/Onesite/DueDiligence/SiteDetail/{siteId}`
- Translation keys: All `due_diligence.*` keys must be added to i18n files
- Navigation types: `DueDiligenceStackParamList` must include `ProspectiveSiteDetail` screen params (`{ siteId: number }`)

## Non-functional Requirements

### UX Expectations
- Screen layout uses ScrollView with sections (Site Information, Site Attributes)
- Section headers use consistent styling (`themeStyles.sectionHeaderText`)
- Status badge follows consistent color scheme (match inspection status badges)
- "Perform Inspections" button fixed at bottom (not scrolling with content)
- 3-dot menu follows BottomSheet pattern (similar to existing app patterns)
- Context-sensitive menu actions: disabled items grayed out or hidden based on status

### Edge Cases
- Site with status = New: Context menu shows Edit, Assign options only (Complete/Cancel/Re-open not available)
- Site fetched successfully but has null values: Display "N/A" for missing fields
- User taps action while offline: Alert dialog shows error, menu closes, stays on detail screen
- Permission revoked while on screen: Query fails, error handler shows message, back button navigates to previous screen
- Screen unmounts during data fetch: TanStack Query cancels request automatically

## Links

### Depends On
- [Story 01 - Navigation & Module Structure](story-01-navigation-module-structure.md)
- [Story 03 - Active Tab - Prospective Site List](story-03-active-tab.md)
- [Story 05 - Completed Tab - Prospective Site List](story-05-completed-canceled-tab.md)

### Enables
- [Story 04 - Inspection List for Selected Site](story-04-inspection-list.md) (via "Perform Inspections" button)
- [Story 11 - Create/Edit Prospective Site](story-11-new-prospective-site.md) (via Edit action)
- [Story 12 - Assign Work Group](story-12-assign-work-group-technicians.md) (via Assign action)
- [Story 13 - Complete Due Diligence](story-13-complete-due-diligence.md) (via Complete action)
- [Story 14 - Cancel Due Diligence](story-14-cancel-due-diligence.md) (via Cancel action)
- [Story 15 - Re-open Due Diligence](story-15-reopen-due-diligence.md) (via Re-open action)

### Codebase References
- API: `/Onesite/DueDiligence/SiteDetail/{siteId}` (GET returns site detail object)

## Mockups & Designs

### Site Detail Layout
```
┌─────────────────────────────────┐
│ < #12345               [⋮]      │  Header with site number + 3-dot menu
├─────────────────────────────────┤
│ SITE INFORMATION                │  Section header
│                                 │
│ Oak Ridge Apartments            │  Site name (h2)
│ Assigned To: John Doe           │  (body text)
│ Status: [In Progress]           │  Yellow badge
│ Created: 01/15/2025             │
│                                 │
│ SITE ATTRIBUTES                 │  Section header
│                                 │
│ 15 Units                        │  (body text)
│ 3 Common Areas                  │
│                                 │
├─────────────────────────────────┤
│ [  Perform Inspections  ]       │  Primary CTA button (fixed bottom)
└─────────────────────────────────┘
```

### Context Menu (3-Dot)
```
┌─────────────────────────────────┐
│ Edit Site                       │
│ Assign Work Group               │
│ ───────────────────────────     │  Divider
│ Complete Due Diligence          │  (only if In Progress)
│ Cancel Due Diligence            │  (only if In Progress)
│ Re-open Due Diligence           │  (only if Completed)
└─────────────────────────────────┘
```
