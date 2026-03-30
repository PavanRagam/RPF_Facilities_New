# User Story: Active Tab - Prospective Site List

**Title**: Active Tab - Prospective Site List (Due Diligence Module)  
**Parent Feature**: 2445168 - [MM] Due Diligence Restructure  
**Area Path**: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks  
**Iteration Path**: SpendAndAccounting\PI 26.Q2  
**Launch Project ID**: 2607N-PA  
**Priority**: High  
**T-shirt Size**: M  
**Story Points**: 13

## Description

### As a Facilities technician
### I want to view a list of active prospective sites (Due Diligence) in the mobile app
### So that I can select a site to view inspections and perform DD work

This story implements the "Active" tab screen within the DueDiligenceStackNavigator (Story 01). The screen displays prospective sites with status "New" or "In Progress", using TanStack Query for data fetching and PropertyLocationCard components for rendering similar to InspectionListScreen patterns.

## Acceptance Criteria

### Screen Structure & Navigation
- [ ] DueDiligenceListScreen component at `src/screens/dueDiligence/DueDiligenceListScreen.tsx`
- [ ] Screen title: `t('due_diligence.active_tab', 'Active Sites')`
- [ ] Tab bar with two tabs: "Active" (default selected) and "Completed"
- [ ] Tapping "Completed" tab navigates to same screen with tab param (Story 05)
- [ ] Pull-to-refresh gesture triggers data reload

### Data Fetching (TanStack Query)
- [ ] Custom hook `useDueDiligenceListScreenLogic` at `src/hooks/dueDiligence/useDueDiligenceListScreenLogic.ts`
- [ ] Hook uses `useQuery` with queryKey: `['dueDiligence', 'activeSites', searchText, filterStatus]`
- [ ] Query calls `dueDiligenceService.getActiveSites({ searchText, status: filterStatus })`
- [ ] StaleTime: 5 minutes (300000ms)
- [ ] AsyncStorage persistence via query-async-storage-persister
- [ ] Loading state: Shows ActivityIndicator while `isLoading === true`
- [ ] Error handling: Shows error message with retry button on failure

### Search Functionality
- [ ] Search bar component at top of list (SearchBar from common components)
- [ ] Search input updates `searchText` state
- [ ] Debounced search with `useDebouncedValue(searchText, 500)` hook
- [ ] Debounced value triggers data refetch
- [ ] Clear button (X icon) resets search: `setSearchText('')`
- [ ] Empty search result shows: `t('due_diligence.no_sites_found', 'No sites found')`

### Status Filter (Bottom Sheet)
- [ ] Filter button in header (filter icon) shows current filter (default: "All Active")
- [ ] Tapping filter opens BottomSheet with options: "New", "In Progress", "All Active"
- [ ] Selecting option updates `filterStatus` state and closes sheet
- [ ] Filter value persists via useState (resets on unmount)
- [ ] Filter options: NE (New), IP (In Progress), null (All Active)
- [ ] BottomSheet follows InspectionListFilters pattern with CardStyleInterpolators.forVerticalIOS

### Property Card Display
- [ ] FlatList renders array of prospective sites
- [ ] Each item uses PropertyLocationCard component (existing: `src/components/screens/PropertyLocationCard/PropertyLocationCard.tsx`)
- [ ] Card props:
  - `title`: prospectiveSiteName
  - `secondaryText`: `${assignedToName} · Created ${formatDate(createDate, 'MM/DD/YYYY')}`
  - `teritaryText`: siteAddress (full address string)
  - `onPress`: Navigate to ProspectiveSiteDetail with siteId param
- [ ] Card styling uses `propertyLocationCardStyles(themeStyles)`
- [ ] Status badge overlay (top-right corner): Blue for New, Yellow for In Progress
- [ ] Badge text: `t('due_diligence.status_new')` or `t('due_diligence.status_in_progress')`

### Empty States
- [ ] No active sites: `t('due_diligence.no_active_sites', 'No active sites assigned')`
- [ ] Empty state shows Icon (name: 'empty-state-inspection') + message + subtext
- [ ] Search with no results: `t('due_diligence.no_sites_found', 'No sites found matching "{searchText}"')`

### Offline Support (Online-Only Module)
- [ ] Before data fetch, check `NetInfo.fetch()` for connection
- [ ] If offline: Show Alert dialog with title `t('due_diligence.offline_error_title')`, message `t('due_diligence.offline_error_message')`
- [ ] Cached data from AsyncStorage displays while offline (TanStack Query handles automatically)
- [ ] Pull-to-refresh disabled when offline (shows toast: "Connect to internet to refresh")
- [ ] Site tap navigates even when offline (detail view shows cached data)

### Translation Keys Required
- [ ] `due_diligence.active_tab`
- [ ] `due_diligence.completed_tab`
- [ ] `due_diligence.no_active_sites`
- [ ] `due_diligence.no_sites_found`
- [ ] `due_diligence.filter_new`
- [ ] `due_diligence.filter_in_progress`
- [ ] `due_diligence.filter_all_active`
- [ ] `due_diligence.status_new`
- [ ] `due_diligence.status_in_progress`
- [ ] `due_diligence.offline_error_title`
- [ ] `due_diligence.offline_error_message`
- [ ] `due_diligence.search_placeholder`

## Non-functional Requirements

### UX Expectations
- Screen follows InspectionListScreen.tsx patterns (TanStack Query custom hook, search debounce, filter bottom sheet, card components)
- Tab switching preserves scroll position (React Navigation native behavior)
- Loading states show ActivityIndicator centered on screen
- Error states show retry button to call `refetch()`
- Pull-to-refresh uses RefreshControl from react-native

### Dependencies
- Story 01 (Navigation & Module Structure) must be complete: DueDiligenceStackNavigator with DueDiligenceList screen exists
- Story 02 (Access Module) must be complete: Drawer menu navigates to this screen
- dueDiligenceService.ts API methods: getActiveSites, getProspectiveSiteDetail
- PropertyLocationCard component (existing)
- Translation keys added to i18n files
- DueDiligenceStackParamList types include: DueDiligenceList (undefined), ProspectiveSiteDetail ({ siteId: number })

### Edge Cases
- User with no sites assigned: Shows empty state with "No active sites assigned"
- API returns empty array: Shows empty state
- Filter changed while search active: Both filters apply (AND logic)
- Rapid filter changes: Debouncing prevents excessive API calls
- Screen unmounts during data fetch: TanStack Query cancels request automatically
- Permission revoked while on screen: Query fails, error handler shows message, back button navigates to previous screen

## Links

### Depends On
- [Story 01 - Navigation & Module Structure](story-01-navigation-module-structure.md)
- [Story 02 - Access Due Diligence Module](story-02-access-due-diligence-module.md)

### Enables
- [Story 04 - Inspection List for Selected Site](story-04-inspection-list.md)
- [Story 06 - Prospective Site Detail](story-06-prospective-site-detail.md)

### Codebase References
- `/repos/facilities-rn-mobile/src/screens/inspections/InspectionListScreen.tsx` (pattern reference)
- `/repos/facilities-rn-mobile/src/components/screens/PropertyLocationCard/PropertyLocationCard.tsx` (card component)
- API: `/Onesite/DueDiligence/ActiveSites` (GET with query params: searchText, status, pageSize, fromPage)

## Mockups & Designs

### Active Tab Layout
```
┌─────────────────────────────────┐
│ < Active Sites          [Filter]│  Header with back + filter button
├─────────────────────────────────┤
│ [Search: "Search sites..."]   X │  Search bar with clear
├─────────────────────────────────┤
│ ┌─ Active ─┐ Completed         │  Tab bar (Active selected)
├─────────────────────────────────┤
│ ┌─────────────────────────────┐ │
│ │ [✓] Property Name        [NE]│ │  PropertyLocationCard with status badge
│ │ Assigned To · Created 01/15 │ │
│ │ 📍 123 Main St, City, ST   │ │
│ └─────────────────────────────┘ │
│ ┌─────────────────────────────┐ │
│ │ [✓] Another Site         [IP]│ │
│ │ Tech Name · Created 01/10   │ │
│ │ 📍 456 Oak Ave, City, ST   │ │
│ └─────────────────────────────┘ │
│                                 │
└─────────────────────────────────┘
```

### Filter Bottom Sheet
```
┌─────────────────────────────────┐
│ Filter by Status                │
├─────────────────────────────────┤
│ ○ New                           │
│ ○ In Progress                   │
│ ● All Active                    │  (selected)
└─────────────────────────────────┘
```
