# User Story: Completed Tab - Prospective Site List

**Title**: Completed Tab - Prospective Site List (Due Diligence Module)  
**Parent Feature**: 2445168 - [MM] Due Diligence Restructure  
**Area Path**: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks  
**Iteration Path**: SpendAndAccounting\PI 26.Q2  
**Launch Project ID**: 2607N-PA  
**Priority**: Medium  
**T-shirt Size**: S  
**Story Points**: 6.5

## Description

### As a Facilities technician
### I want to view a list of completed or canceled prospective sites (Due Diligence)
### So that I can review historical DD inspections and site status

This story implements the "Completed" tab screen within DueDiligenceListScreen (same component as Story 03, different tab). The tab displays prospective sites with status "Completed" or "Canceled", reusing Active tab logic with different query params.

## Acceptance Criteria

### Screen Structure & Navigation
- [ ] Same component as Story 03: DueDiligenceListScreen at `src/screens/dueDiligence/DueDiligenceListScreen.tsx`
- [ ] Tab bar with two tabs: "Active" and "Completed" (Completed selected)
- [ ] Screen title: `t('due_diligence.completed_tab', 'Completed Sites')`
- [ ] Tapping "Active" tab switches to Active view (Story 03)
- [ ] Pull-to-refresh gesture triggers data reload

### Data Fetching (TanStack Query)
- [ ] Hook logic checks `activeTab` state to determine which query to use
- [ ] When `activeTab === 'completed'`, use `dueDiligenceService.getCompletedSites({ searchText })`
- [ ] Query key: `['dueDiligence', 'completedSites', searchText]`
- [ ] StaleTime: 5 minutes (300000ms)
- [ ] AsyncStorage persistence via query-async-storage-persister
- [ ] Loading state: Shows ActivityIndicator while `isLoading === true`
- [ ] Error handling: Shows error message with retry button on failure

### Search Functionality
- [ ] Same search bar component as Active tab (SearchBar from common components)
- [ ] Search input updates `searchText` state
- [ ] Debounced search with `useDebouncedValue(searchText, 500)` hook
- [ ] Debounced value triggers data refetch
- [ ] Clear button (X icon) resets search: `setSearchText('')`
- [ ] Empty search result shows: `t('due_diligence.no_sites_found', 'No sites found')`

### No Status Filter (Completed Tab)
- [ ] Filter button NOT displayed on Completed tab (no status filtering needed)
- [ ] All completed/canceled sites shown together (both CO and CA statuses)

### Property Card Display
- [ ] FlatList renders array of completed/canceled prospective sites
- [ ] Each item uses PropertyLocationCard component (same as Active tab)
- [ ] Card props:
  - `title`: prospectiveSiteName
  - `secondaryText`: `${assignedToName} · Completed ${formatDate(completeDate, 'MM/DD/YYYY')}`
  - `teritaryText`: siteAddress (full address string)
  - `onPress`: Navigate to ProspectiveSiteDetail with siteId param
- [ ] Card styling uses `propertyLocationCardStyles(themeStyles)`
- [ ] Status badge overlay (top-right corner): Green for Completed, Gray for Canceled
- [ ] Badge text: `t('due_diligence.status_completed')` or `t('due_diligence.status_canceled')`

### Empty States
- [ ] No completed sites: `t('due_diligence.no_completed_sites', 'No completed sites yet')`
- [ ] Empty state shows Icon (name: 'empty-state-inspection') + message
- [ ] Search with no results: `t('due_diligence.no_sites_found', 'No sites found matching "{searchText}"')`

### Offline Support (Online-Only Module)
- [ ] Before data fetch, check `NetInfo.fetch()` for connection
- [ ] If offline: Show Alert dialog (same as Active tab)
- [ ] Cached data from AsyncStorage displays while offline (TanStack Query handles automatically)
- [ ] Pull-to-refresh disabled when offline (shows toast: "Connect to internet to refresh")
- [ ] Site tap navigates even when offline (detail view shows cached data)

### Translation Keys Required
- [ ] `due_diligence.completed_tab`
- [ ] `due_diligence.no_completed_sites`
- [ ] `due_diligence.status_completed`
- [ ] `due_diligence.status_canceled`
- [ ] (Other keys reused from Story 03: no_sites_found, offline_error_title, offline_error_message, search_placeholder)

## Non-functional Requirements

### UX Expectations
- **Reuses Active tab component**: Same DueDiligenceListScreen.tsx file, conditional logic based on `activeTab` state
- Tab switching preserves scroll position within each tab (managed by React Navigation)
- Tab switch clears search text (resets to empty string)
- Default sort: Completed Date descending (newest completed first) - API handles sorting
- Loading states show ActivityIndicator centered on screen
- Error states show retry button to call `refetch()`

### Dependencies
- Story 03 (Active Tab) must be complete: Same component and base logic
- Story 01 (Navigation & Module Structure) must be complete: DueDiligenceStackNavigator exists
- dueDiligenceService.ts API methods: getCompletedSites(params)
- PropertyLocationCard component (existing)
- Translation keys added to i18n files
- DueDiligenceStackParamList types include: DueDiligenceList (undefined), ProspectiveSiteDetail ({ siteId: number })

### Edge Cases
- User with no completed sites: Shows empty state with "No completed sites yet"
- API returns empty array: Shows empty state
- Tab switch while search active: Search text clears on switch
- Tab switch during data fetch: TanStack Query cancels previous request, starts new query
- Screen unmounts during data fetch: TanStack Query cancels request automatically
- Permission revoked while on screen: Query fails, error handler shows message, back button navigates to previous screen

## Links

### Depends On
- [Story 01 - Navigation & Module Structure](story-01-navigation-module-structure.md)
- [Story 03 - Active Tab - Prospective Site List](story-03-active-tab.md) (reuses same component)

### Enables
- [Story 04 - Inspection List for Selected Site](story-04-inspection-list.md) (navigation destination)
- [Story 06 - Prospective Site Detail](story-06-prospective-site-detail.md) (navigation destination)

### Codebase References
- Same component as Story 03: `/repos/facilities-rn-mobile/src/screens/dueDiligence/DueDiligenceListScreen.tsx`
- API: `/Onesite/DueDiligence/CompletedSites` (GET with query params: searchText, pageSize, fromPage)

## Mockups & Designs

### Completed Tab Layout
```
┌─────────────────────────────────┐
│ < Completed Sites               │  Header (no filter button)
├─────────────────────────────────┤
│ [Search: "Search sites..."]   X │  Search bar with clear
├─────────────────────────────────┤
│  Active  ┌─ Completed ─┐       │  Tab bar (Completed selected)
├─────────────────────────────────┤
│ ┌─────────────────────────────┐ │
│ │ [✓] Property Name        [CO]│ │  PropertyLocationCard with status badge
│ │ Assigned To · Completed 01/20│ │  Shows completed date
│ │ 📍 123 Main St, City, ST   │ │
│ └─────────────────────────────┘ │
│ ┌─────────────────────────────┐ │
│ │ [✓] Canceled Site        [CA]│ │  Gray badge for Canceled
│ │ Tech Name · Completed 01/18 │ │
│ │ 📍 456 Oak Ave, City, ST   │ │
│ └─────────────────────────────┘ │
│                                 │
└─────────────────────────────────┘
```

### Empty State
```
┌─────────────────────────────────┐
│ < Completed Sites               │
├─────────────────────────────────┤
│                                 │
│         [📋 Icon]               │
│    No completed sites yet       │
│                                 │
└─────────────────────────────────┘
```
