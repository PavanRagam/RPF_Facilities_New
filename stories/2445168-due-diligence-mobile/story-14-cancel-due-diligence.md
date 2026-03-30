# [Mobile DD] Cancel Due Diligence Site

**Title**: Cancel Due Diligence Site  
**Parent Feature**: 2445168 - [MM] Due Diligence Restructure  
**Area Path**: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks  
**Iteration Path**: SpendAndAccounting\PI 26.Q2  
**Launch Project ID**: 2607N-PA  
**Priority**: Medium  
**T-shirt Size**: S  
**Story Points**: 6.5

## Story
As a **Due Diligence coordinator**, I want to **cancel a prospective site's Due Diligence inspection** so that **I can terminate inspection work when a property acquisition is no longer pursued**.

## Description
This story implements site-level cancellation via a confirmation Alert dialog accessible from the Site Detail 3-dot menu (Story 06). When the user confirms cancellation, the site status changes to "Canceled", open inspections are marked as "Canceled", and the site moves from Active Tab to Completed Tab. Canceled Date is recorded for audit purposes. This is a **destructive action** (cannot be undone - different from Story 15 which reopens completed sites).

## Acceptance Criteria

### Navigation
- [ ] User accesses "Cancel" action via:
  - Site Detail (Story 06) 3-dot BottomSheet menu → "Cancel" option
  - (Story 06 already defines "Cancel" as context menu option for sites in Active/In Progress status)
- [ ] "Cancel" option **only visible** when site status is:
  - "New" (no inspections started)
  - "In Progress" (some inspections completed, some open)
  - **Not visible** if status is "Completed" or "Canceled"

### Confirmation Dialog
- [ ] Tapping "Cancel" shows React Native **Alert dialog** (not BottomSheet)
- [ ] **Title**: "Cancel Due Diligence?"
- [ ] **Message**: "You are about to cancel the due diligence inspections for **{Property Name}**. Any open inspections will be canceled. This action cannot be undone. Do you wish to continue?"
- [ ] **Buttons**:
  - "Keep Working" (default, gray) - dismisses dialog, no changes
  - "Cancel Site" (destructive red) - confirms cancellation

### Cancel Action
- [ ] User taps "Cancel Site" button in Alert dialog:
  - Show loading indicator overlay (or modal with "Canceling..." text)
  - Calls API: `POST /Onesite/DueDiligence/Property/{siteId}/Cancel`
  - Request body:
    ```json
    {
      "siteId": 12345
    }
    ```
- [ ] On success (HTTP 200):
  - Show success toast: "Site canceled"
  - Invalidate TanStack Query cache:
    - `queryClient.invalidateQueries({ queryKey: ['dueDiligence', 'sites'] })`
    - `queryClient.invalidateQueries({ queryKey: ['dueDiligence', 'siteDetail', siteId] })`
  - Site status updates to **"Canceled"**
  - **Canceled Date** recorded (server-side timestamp)
  - Site **moves from Active Tab to Completed Tab**
  - Navigate back to Active Tab list (site no longer visible in Active)
- [ ] On error (API returns `errors` array or HTTP 4xx/5xx):
  - Dismiss loading indicator
  - Show Alert with error message from API `errors[0]` or generic: "Failed to cancel site. Please try again."
  - User can retry or tap "Keep Working"

### Inspection Status Updates (Backend Logic)
- [ ] When site is marked "Canceled":
  - All inspections (Completed, In Progress, Incomplete) change to **"Canceled"** status
  - Canceled inspections are read-only (cannot be reopened or edited)
  - (Note: Story 15 allows reopening canceled **sites**, which may revert inspection statuses per business rules)

### Keep Working Action
- [ ] Tapping "Keep Working" in Alert dialog dismisses dialog, no API calls, no changes saved

### Display Updates
- [ ] After cancellation, site appears in **Completed Tab** (Story 05):
  - Status badge: "Canceled" (gray or red)
  - Canceled Date displayed (e.g., "Canceled 12/15/2023")
- [ ] Site Detail (Story 06):
  - 3-dot menu no longer shows "Cancel" or "Complete" actions
  - 3-dot menu shows "Re-open" action (Story 15) if business rules allow reopening canceled sites

### Offline Support
- [ ] Canceling sites **requires internet connection** (NOT queued offline)
- [ ] If offline, "Cancel" action in Site Detail 3-dot menu is **disabled (gray)** with note: "Connect to internet to cancel site"
- [ ] If user somehow reaches Cancel dialog offline:
  - Alert buttons disabled or error message: "Canceling sites requires internet connection"
  - NetInfo listener: When connection restored, enable buttons

## Translation Keys
- [ ] `due_diligence.cancel_due_diligence_title` = "Cancel Due Diligence?"
- [ ] `due_diligence.cancel_due_diligence_message` = "You are about to cancel the due diligence inspections for **{propertyName}**. Any open inspections will be canceled. This action cannot be undone. Do you wish to continue?"
- [ ] `due_diligence.cancel_site` = "Cancel Site"
- [ ] `due_diligence.keep_working` = "Keep Working"
- [ ] `due_diligence.canceling` = "Canceling..."
- [ ] `due_diligence.site_canceled_success` = "Site canceled"
- [ ] `due_diligence.cancel_offline_error` = "Canceling sites requires internet connection"
- [ ] `due_diligence.cancel_failed` = "Failed to cancel site. Please try again."

## Technical Notes

### Component Structure
```typescript
// File: src/screens/dueDiligence/SiteDetailScreen.tsx
const handleCancel = () => {
  Alert.alert(
    t('due_diligence.cancel_due_diligence_title', 'Cancel Due Diligence?'),
    t('due_diligence.cancel_due_diligence_message', `You are about to cancel the due diligence inspections for ${propertyName}. Any open inspections will be canceled. This action cannot be undone. Do you wish to continue?`),
    [
      { text: t('due_diligence.keep_working', 'Keep Working'), style: 'cancel' },
      { 
        text: t('due_diligence.cancel_site', 'Cancel Site'), 
        style: 'destructive',
        onPress: () => cancelMutation.mutate({ siteId }) 
      }
    ]
  );
};

const cancelMutation = useCancelSite({
  onSuccess: () => {
    showToast(t('due_diligence.site_canceled_success', 'Site canceled'));
    queryClient.invalidateQueries({ queryKey: ['dueDiligence', 'sites'] });
    queryClient.invalidateQueries({ queryKey: ['dueDiligence', 'siteDetail', siteId] });
    navigation.navigate('DueDiligenceListScreen', { tab: 'active' });
  },
  onError: (error) => {
    Alert.alert(t('common.error', 'Error'), error.message || t('due_diligence.cancel_failed', 'Failed to cancel site. Please try again.'));
  }
});
```

### API Endpoint
- **POST** `/Onesite/DueDiligence/Property/{siteId}/Cancel`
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
      "canceledDate": "2023-12-15T10:30:00Z",
      "errors": []
    }
    ```
  - **Backend logic**:
    - Site status → "Canceled"
    - Canceled Date timestamp recorded
    - All inspections (Completed/In Progress/Incomplete) → "Canceled" status
    - Inspections are read-only (cannot be edited)

## Dependencies
- **Requires**: Story 06 (Site Detail) - "Cancel" action in 3-dot menu triggers this dialog
- **Requires**: Story 03 (Active Tab) - site disappears from Active after cancellation
- **Requires**: Story 05 (Completed Tab) - site appears here with "Canceled" status after cancellation
- **Related**: Story 15 (Reopen Due Diligence) - allows reopening canceled sites (if business rules permit)

## Non-functional Requirements
- **Permission**: Users must have `canViewDueDiligence` permission to access Cancel action
- **Confirmation Dialog**: Alert prevents accidental cancellation, requires explicit "Cancel Site" button tap
- **Destructive Action**: "Cancel Site" button styled as destructive (red text in Alert), "This action cannot be undone" warning in message
- **Status Management**: Backend updates site status and all inspection statuses to "Canceled"
- **Canceled Date**: Server-side timestamp recorded for audit purposes
- **Navigation**: After cancellation, user returned to Active Tab (site no longer visible there)
- **Dependencies**: @react-native-community/netinfo, @tanstack/react-query
- **Testing**: Test confirmation flow (Keep Working vs Cancel Site), status updates (site + all inspections → Canceled), tab transitions (Active → Completed with Canceled badge), offline behavior, API error handling
- **Estimated Effort**: ~0.5 days (simple confirmation dialog + API call + cache invalidation, similar to Story 13)

## Mockups & Designs
- **Official Spec**: Story 1.13 "Cancel Site" (Low Priority) in `mobile-dd-spec.txt`
- **UX Pattern**: React Native Alert dialog with Keep Working/Cancel Site buttons (destructive)

## Links
- **Official Spec**: Story 1.13 "Cancel Site" in `mobile-dd-spec.txt`
- **Related Story**: Story 06 (Site Detail) - source of "Cancel" action
- **Related Story**: Story 03 (Active Tab) - site removed after cancellation
- **Related Story**: Story 05 (Completed Tab) - site appears as "Canceled" after cancellation
- **Related Story**: Story 15 (Reopen Due Diligence) - may allow reopening canceled sites
- **API Docs**: `ai-docs/api-inventory.md`
