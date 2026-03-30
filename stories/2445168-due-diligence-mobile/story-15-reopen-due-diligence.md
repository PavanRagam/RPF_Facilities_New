# [Mobile DD] Reopen Due Diligence Site

**Title**: Reopen Due Diligence Site  
**Parent Feature**: 2445168 - [MM] Due Diligence Restructure  
**Area Path**: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks  
**Iteration Path**: SpendAndAccounting\PI 26.Q2  
**Launch Project ID**: 2607N-PA  
**Priority**: Medium  
**T-shirt Size**: S  
**Story Points**: 6.5

## Story
As a **Due Diligence coordinator**, I want to **reopen a completed or canceled prospective site's Due Diligence inspection** so that **I can continue working on inspections if additional work is needed after completion or if a canceled property becomes available again**.

## Description
This story implements site-level reopening via a confirmation Alert dialog accessible from the Site Detail 3-dot menu (Story 06). When the user confirms reopening, the site status changes to "In Progress", "Incomplete" inspections revert to "In Progress", and the site moves from Completed Tab back to Active Tab. This allows users to resume work on previously finalized sites.

## Acceptance Criteria

### Navigation
- [ ] User accesses "Re-open" action via:
  - Site Detail (Story 06) 3-dot BottomSheet menu → "Re-open" option
  - (Story 06 already defines "Re-open" as context menu option for sites with "Completed" or "Canceled" status)
- [ ] "Re-open" option **only visible** when site status is:
  - "Completed" (site was marked complete via Story 13)
  - "Canceled" (site was canceled via Story 14, if business rules allow reopening canceled sites)
  - **Not visible** if status is "New" or "In Progress"

### Confirmation Dialog
- [ ] Tapping "Re-open" shows React Native **Alert dialog** (not BottomSheet)
- [ ] **Title**: "Reopen Due Diligence?"
- [ ] **Message**: "You are about to reopen the due diligence inspections for **{Property Name}**. Incomplete inspections will be placed back in progress. Do you wish to continue?"
- [ ] **Buttons**:
  - "Cancel" (default, gray) - dismisses dialog, no changes
  - "Reopen" (primary blue) - confirms reopening

### Reopen Action
- [ ] User taps "Reopen" button in Alert dialog:
  - Show loading indicator overlay (or modal with "Reopening..." text)
  - Calls API: `POST /Onesite/DueDiligence/Property/{siteId}/Reopen`
  - Request body:
    ```json
    {
      "siteId": 12345
    }
    ```
- [ ] On success (HTTP 200):
  - Show success toast: "Site reopened"
  - Invalidate TanStack Query cache:
    - `queryClient.invalidateQueries({ queryKey: ['dueDiligence', 'sites'] })`
    - `queryClient.invalidateQueries({ queryKey: ['dueDiligence', 'siteDetail', siteId] })`
  - Site status updates to **"In Progress"**
  - Site **moves from Completed Tab to Active Tab**
  - Navigate to Active Tab list (site now visible in Active)
- [ ] On error (API returns `errors` array or HTTP 4xx/5xx):
  - Dismiss loading indicator
  - Show Alert with error message from API `errors[0]` or generic: "Failed to reopen site. Please try again."
  - User can retry or tap Cancel

### Inspection Status Restoration (Backend Logic)
- [ ] When site is marked "In Progress" (reopened):
  - Inspections with status **"Incomplete"** → **"In Progress"** (user can resume work)
  - Inspections with status **"Completed"** → remain **"Completed"** (no change)
  - Inspections with status **"Canceled"** → remain **"Canceled"** (no change, cannot be resumed)
- [ ] (Note: This is **site-level** reopen. **Inspection-level** reopen is handled in Story 07 Inspection Detail for individual inspections)

### Cancel Action
- [ ] Tapping "Cancel" in Alert dialog dismisses dialog, no API calls, no changes saved

### Display Updates
- [ ] After reopening, site appears in **Active Tab** (Story 03):
  - Status badge: "In Progress" (yellow)
  - Original Created Date displayed (NOT reopened date)
  - Site visible in Active list
- [ ] Site Detail (Story 06):
  - 3-dot menu no longer shows "Re-open" action
  - 3-dot menu shows context-appropriate actions: "Complete" (Story 13), "Cancel" (Story 14), "Assign" (Story 12)

### Offline Support
- [ ] Reopening sites **requires internet connection** (NOT queued offline)
- [ ] If offline, "Re-open" action in Site Detail 3-dot menu is **disabled (gray)** with note: "Connect to internet to reopen site"
- [ ] If user somehow reaches Reopen dialog offline:
  - Alert buttons disabled or error message: "Reopening sites requires internet connection"
  - NetInfo listener: When connection restored, enable buttons

## Translation Keys
- [ ] `due_diligence.reopen_due_diligence_title` = "Reopen Due Diligence?"
- [ ] `due_diligence.reopen_due_diligence_message` = "You are about to reopen the due diligence inspections for **{propertyName}**. Incomplete inspections will be placed back in progress. Do you wish to continue?"
- [ ] `due_diligence.reopen` = "Reopen"
- [ ] `due_diligence.reopening` = "Reopening..."
- [ ] `due_diligence.site_reopened_success` = "Site reopened"
- [ ] `due_diligence.reopen_offline_error` = "Reopening sites requires internet connection"
- [ ] `due_diligence.reopen_failed` = "Failed to reopen site. Please try again."

## Technical Notes

### Component Structure
```typescript
// File: src/screens/dueDiligence/SiteDetailScreen.tsx
const handleReopen = () => {
  Alert.alert(
    t('due_diligence.reopen_due_diligence_title', 'Reopen Due Diligence?'),
    t('due_diligence.reopen_due_diligence_message', `You are about to reopen the due diligence inspections for ${propertyName}. Incomplete inspections will be placed back in progress. Do you wish to continue?`),
    [
      { text: t('common.cancel', 'Cancel'), style: 'cancel' },
      { text: t('due_diligence.reopen', 'Reopen'), onPress: () => reopenMutation.mutate({ siteId }) }
    ]
  );
};

const reopenMutation = useReopenSite({
  onSuccess: () => {
    showToast(t('due_diligence.site_reopened_success', 'Site reopened'));
    queryClient.invalidateQueries({ queryKey: ['dueDiligence', 'sites'] });
    queryClient.invalidateQueries({ queryKey: ['dueDiligence', 'siteDetail', siteId] });
    navigation.navigate('DueDiligenceListScreen', { tab: 'active' });
  },
  onError: (error) => {
    Alert.alert(t('common.error', 'Error'), error.message || t('due_diligence.reopen_failed', 'Failed to reopen site. Please try again.'));
  }
});
```

### API Endpoint
- **POST** `/Onesite/DueDiligence/Property/{siteId}/Reopen`
  - Request body:
    ```json
    {
      "siteId": 12345
    }
    ```
  - Response:
    ```json
    {
      "resultID": "12345",  // siteId
      "errors": []
    }
    ```
  - **Backend logic**:
    - Site status → "In Progress"
    - "Incomplete" inspections → "In Progress" (user can resume)
    - "Completed" inspections remain "Completed"
    - "Canceled" inspections remain "Canceled"
    - Original Created Date preserved (NOT updated to reopened date)

## Dependencies
- **Requires**: Story 06 (Site Detail) - "Re-open" action in 3-dot menu triggers this dialog
- **Requires**: Story 05 (Completed Tab) - site disappears from Completed after reopening
- **Requires**: Story 03 (Active Tab) - site reappears in Active after reopening
- **Related**: Story 13 (Complete Due Diligence) - inverse action (In Progress → Completed)
- **Related**: Story 14 (Cancel Due Diligence) - inverse action (In Progress → Canceled)
- **Related**: Story 07 (Inspection Detail) - handles **inspection-level** reopen (different from this site-level reopen)

## Non-functional Requirements
- **Permission**: Users must have `canViewDueDiligence` permission to access Re-open action
- **Confirmation Dialog**: Alert prevents accidental reopening, requires explicit "Reopen" button tap
- **Status Restoration**: Backend restores "Incomplete" inspections to "In Progress" (allows resuming work), preserves "Completed" and "Canceled" inspections
- **Date Handling**: Original Created Date preserved, NOT updated to reopened date (maintains audit trail)
- **Navigation**: After reopening, user redirected to Active Tab (site visible there)
- **Site-Level vs Inspection-Level**: This story handles **site-level** reopen (entire site returns to Active), Story 07 handles **inspection-level** reopen (individual completed inspection returns to In Progress)
- **Dependencies**: @react-native-community/netinfo, @tanstack/react-query
- **Testing**: Test confirmation flow, status restoration (Incomplete → In Progress, others unchanged), tab transitions (Completed → Active), preserving Created Date, offline behavior, API error handling, reopening Completed vs Canceled sites
- **Estimated Effort**: ~0.5 days (simple confirmation dialog + API call + cache invalidation, similar to Stories 13-14)

## Mockups & Designs
- **Official Spec**: Story 1.14 "Reopen Site" (Low Priority) in `mobile-dd-spec.txt`
- **UX Pattern**: React Native Alert dialog with Cancel/Reopen buttons

## Links
- **Official Spec**: Story 1.14 "Reopen Site" in `mobile-dd-spec.txt`
- **Related Story**: Story 06 (Site Detail) - source of "Re-open" action
- **Related Story**: Story 05 (Completed Tab) - site removed after reopening
- **Related Story**: Story 03 (Active Tab) - site appears after reopening
- **Related Story**: Story 13 (Complete Due Diligence) - inverse action
- **Related Story**: Story 14 (Cancel Due Diligence) - inverse action
- **Related Story**: Story 07 (Inspection Detail) - inspection-level reopen (different scope)
- **API Docs**: `ai-docs/api-inventory.md`
