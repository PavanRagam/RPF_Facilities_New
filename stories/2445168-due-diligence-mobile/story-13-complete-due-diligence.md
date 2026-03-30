# [Mobile DD] Complete Due Diligence Site

**Title**: Complete Due Diligence Site  
**Parent Feature**: 2445168 - [MM] Due Diligence Restructure  
**Area Path**: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks  
**Iteration Path**: SpendAndAccounting\PI 26.Q2  
**Launch Project ID**: 2607N-PA  
**Priority**: Medium  
**T-shirt Size**: S  
**Story Points**: 6.5

## Story
As a **Due Diligence coordinator**, I want to **mark a prospective site's Due Diligence inspection as complete** so that **I can finalize inspection data for reporting and move the site to the Completed tab**.

## Description
This story implements site-level completion via a confirmation Alert dialog accessible from the Site Detail 3-dot menu (Story 06). When the user confirms completion, the site status changes to "Completed", open inspections are marked as "Incomplete", and the site moves from Active Tab to Completed Tab. Completed Date is recorded for reporting.

## Acceptance Criteria

### Navigation
- [ ] User accesses "Complete" action via:
  - Site Detail (Story 06) 3-dot BottomSheet menu → "Complete" option
  - (Story 06 already defines "Complete" as context menu option for sites in Active/In Progress status)
- [ ] "Complete" option **only visible** when site status is:
  - "New" (no inspections started)
  - "In Progress" (some inspections completed, some open)
  - **Not visible** if status is "Completed" or "Canceled"

### Confirmation Dialog
- [ ] Tapping "Complete" shows React Native **Alert dialog** (not BottomSheet)
- [ ] **Title**: "Complete Due Diligence?"
- [ ] **Message**: "You are about to complete the due diligence inspections for **{Property Name}**. Any open inspections will be marked as incomplete. Do you wish to continue?"
- [ ] **Buttons**:
  - "Cancel" (default, gray) - dismisses dialog, no changes
  - "Complete" (primary blue) - confirms completion

### Complete Action
- [ ] User taps "Complete" button in Alert dialog:
  - Show loading indicator overlay (or modal with "Completing..." text)
  - Calls API: `POST /Onesite/DueDiligence/Property/{siteId}/Complete`
  - Request body:
    ```json
    {
      "siteId": 12345
    }
    ```
- [ ] On success (HTTP 200):
  - Show success toast: "Site marked complete"
  - Invalidate TanStack Query cache:
    - `queryClient.invalidateQueries({ queryKey: ['dueDiligence', 'sites'] })`
    - `queryClient.invalidateQueries({ queryKey: ['dueDiligence', 'siteDetail', siteId] })`
  - Site status updates to **"Completed"**
  - **Completed Date** recorded (server-side timestamp)
  - Site **moves from Active Tab to Completed Tab**
  - Navigate back to Active Tab list (site no longer visible in Active)
- [ ] On error (API returns `errors` array or HTTP 4xx/5xx):
  - Dismiss loading indicator
  - Show Alert with error message from API `errors[0]` or generic: "Failed to complete site. Please try again."
  - User can retry or tap Cancel

### Inspection Status Updates (Backend Logic)
- [ ] When site is marked "Completed":
  - Inspections with status "Completed" remain "Completed" (no change)
  - Inspections with status "In Progress" (open/incomplete) change to **"Incomplete"** status
  - (Note: Story 15 handles reopening - "Incomplete" inspections revert to "In Progress" if site is reopened)

### Cancel Action
- [ ] Tapping "Cancel" in Alert dialog dismisses dialog, no API calls, no changes saved

### Display Updates
- [ ] After completion, site appears in **Completed Tab** (Story 05):
  - Status badge: "Completed" (green)
  - Completed Date displayed (e.g., "Completed 12/15/2023")
- [ ] Site Detail (Story 06):
  - 3-dot menu no longer shows "Complete" action
  - 3-dot menu shows "Re-open" action (Story 15) instead

### Offline Support
- [ ] Completing sites **requires internet connection** (NOT queued offline)
- [ ] If offline, "Complete" action in Site Detail 3-dot menu is **disabled (gray)** with note: "Connect to internet to complete site"
- [ ] If user somehow reaches Complete dialog offline:
  - Alert buttons disabled or error message: "Completing sites requires internet connection"
  - NetInfo listener: When connection restored, enable buttons

## Translation Keys
- [ ] `due_diligence.complete_due_diligence_title` = "Complete Due Diligence?"
- [ ] `due_diligence.complete_due_diligence_message` = "You are about to complete the due diligence inspections for **{propertyName}**. Any open inspections will be marked as incomplete. Do you wish to continue?"
- [ ] `due_diligence.complete` = "Complete"
- [ ] `due_diligence.completing` = "Completing..."
- [ ] `due_diligence.site_completed_success` = "Site marked complete"
- [ ] `due_diligence.complete_offline_error` = "Completing sites requires internet connection"
- [ ] `due_diligence.complete_failed` = "Failed to complete site. Please try again."

## Technical Notes

### Component Structure
```typescript
// File: src/screens/dueDiligence/SiteDetailScreen.tsx
const handleComplete = () => {
  Alert.alert(
    t('due_diligence.complete_due_diligence_title', 'Complete Due Diligence?'),
    t('due_diligence.complete_due_diligence_message', `You are about to complete the due diligence inspections for ${propertyName}. Any open inspections will be marked as incomplete. Do you wish to continue?`),
    [
      { text: t('common.cancel', 'Cancel'), style: 'cancel' },
      { text: t('due_diligence.complete', 'Complete'), onPress: () => completeMutation.mutate({ siteId }) }
    ]
  );
};

const completeMutation = useCompleteSite({
  onSuccess: () => {
    showToast(t('due_diligence.site_completed_success', 'Site marked complete'));
    queryClient.invalidateQueries({ queryKey: ['dueDiligence', 'sites'] });
    queryClient.invalidateQueries({ queryKey: ['dueDiligence', 'siteDetail', siteId] });
    navigation.navigate('DueDiligenceListScreen', { tab: 'active' });
  },
  onError: (error) => {
    Alert.alert(t('common.error', 'Error'), error.message || t('due_diligence.complete_failed', 'Failed to complete site. Please try again.'));
  }
});
```

### API Endpoint
- **POST** `/Onesite/DueDiligence/Property/{siteId}/Complete`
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
      "completedDate": "2023-12-15T10:30:00Z",
      "errors": []
    }
    ```
  - **Backend logic**:
    - Site status → "Completed"
    - Completed Date timestamp recorded
    - In-Progress inspections → "Incomplete" status
    - Completed inspections remain "Completed"

## Dependencies
- **Requires**: Story 06 (Site Detail) - "Complete" action in 3-dot menu triggers this dialog
- **Requires**: Story 03 (Active Tab) - site disappears from Active after completion
- **Requires**: Story 05 (Completed Tab) - site appears here after completion
- **Related**: Story 15 (Reopen Due Diligence) - inverse action (Completed → In Progress)

## Non-functional Requirements
- **Permission**: Users must have `canViewDueDiligence` permission to access Complete action
- **Confirmation Dialog**: Alert prevents accidental completion, requires explicit "Complete" button tap
- **Status Management**: Backend updates site status and inspection statuses atomically
- **Completed Date**: Server-side timestamp recorded for reporting
- **Navigation**: After completion, user returned to Active Tab (site no longer visible there)
- **Dependencies**: @react-native-community/netinfo, @tanstack/react-query
- **Testing**: Test confirmation flow, status updates (site + inspections), tab transitions (Active → Completed), offline behavior, API error handling
- **Estimated Effort**: ~0.5 days (simple confirmation dialog + API call + cache invalidation)

## Mockups & Designs
- **Official Spec**: Story 1.12 "Complete Site" (Low Priority) in `mobile-dd-spec.txt`
- **UX Pattern**: React Native Alert dialog with Cancel/Complete buttons

## Links
- **Official Spec**: Story 1.12 "Complete Site" in `mobile-dd-spec.txt`
- **Related Story**: Story 06 (Site Detail) - source of "Complete" action
- **Related Story**: Story 03 (Active Tab) - site removed after completion
- **Related Story**: Story 05 (Completed Tab) - site appears after completion
- **Related Story**: Story 15 (Reopen Due Diligence) - inverse action
- **API Docs**: `ai-docs/api-inventory.md`
