# [Mobile DD] Assign Work Group and Technicians

**Title**: Assign Work Group and Technicians  
**Parent Feature**: 2445168 - [MM] Due Diligence Restructure  
**Area Path**: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks  
**Iteration Path**: SpendAndAccounting\PI 26.Q2  
**Launch Project ID**: 2607N-PA  
**Priority**: Medium  
**T-shirt Size**: S  
**Story Points**: 6.5

## Story
As a **Due Diligence coordinator**, I want to **assign or re-assign work groups and technicians to prospective sites** so that **inspections can be delegated to the appropriate field staff for completion**.

## Description
This story implements the assignment functionality via a simple BottomSheet modal accessible from the Site Detail 3-dot menu (Story 06). Users select a Work Group, then select a Technician filtered by that Work Group, and submit the assignment. The assigned work group and technician are visible on the Active Tab (Story 03) under the "Assigned To" column. Re-assignment updates the existing assignment.

## Acceptance Criteria

### Navigation
- [ ] User navigates to Assign form by:
  - Tapping "Assign" option in Site Detail 3-dot menu (Story 06)
  - (Story 06 already defines "Assign" as context menu option for sites in New/In Progress status)
- [ ] Displays as **BottomSheet modal** (CardStyleInterpolators.forVerticalIOS)
- [ ] Title: "Assign Work Group" or "Re-Assign Work Group" (if site already has assignment)
- [ ] "Cancel" button top-right closes BottomSheet without saving

### Form Display - Work Group Selector
- [ ] "Work Group" dropdown (required)
  - Label: "Work Group" (themeStyles.sectionHeaderText)
  - Display: TouchableOpacity with selected work group name + right chevron
  - Placeholder: "Select work group"
  - Tapping opens nested BottomSheet with scrollable list of work groups
  - Data source: API `GET /Onesite/DueDiligence/WorkGroups`
  - Response: `[{ workGroupId: number, workGroupName: string }]`
  - List displays work group names (alphabetical)
  - **Unique work groups only** (deduplicated across all active sites linked to PMC)
  - Selecting work group closes nested BottomSheet, updates display, **enables Technician dropdown**

### Form Display - Technician Selector
- [ ] "Technician" dropdown (required, dependent on Work Group)
  - Label: "Technician" (themeStyles.sectionHeaderText)
  - Display: TouchableOpacity with selected technician name + right chevron
  - Placeholder: "Select technician"
  - **Disabled (gray) until Work Group selected**
  - Once Work Group selected: Data source: API `GET /Onesite/DueDiligence/Technicians?workGroupId={workGroupId}`
  - Response: `[{ technicianId: number, technicianName: string, propertyName: string }]`
  - List displays format: **"Technician Name – Property Name"** (e.g., "John Doe – Sunset Apartments")
  - **Only technicians with OneSite login mapping** (can use mobile app)
  - Filtered by selected Work Group (alphabetical by technician name)
  - Selecting technician closes nested BottomSheet, updates display

### Pre-population (Re-Assignment)
- [ ] If site already has work group/technician assigned:
  - Work Group dropdown pre-populated with current work group
  - Technician dropdown enabled and pre-populated with current technician
  - Title updates to "Re-Assign Work Group"
  - User can change either dropdown and submit to update assignment

### Validation
- [ ] "Assign" button **disabled (gray)** until both Work Group and Technician selected
- [ ] Once both selected, button **enabled (primary blue)**
- [ ] If user taps disabled button, show validation error above button (red text):
  - Missing Work Group: "Please select a work group"
  - Missing Technician: "Please select a technician"
- [ ] Validation errors clear once dropdowns are selected

### Assign Action
- [ ] "Assign" button (primary blue, full width at bottom of BottomSheet)
- [ ] Tapping "Assign" with valid selections:
  - Button shows loading state: "Assigning..." with spinner
  - Calls API: `POST /Onesite/DueDiligence/Property/{siteId}/Assign`
  - Request body:
    ```json
    {
      "siteId": 12345,
      "workGroupId": 101,
      "technicianId": 2345
    }
    ```
- [ ] On success (HTTP 200):
  - Show success toast: "Work group assigned" or "Work group re-assigned"
  - Invalidate TanStack Query cache: `queryClient.invalidateQueries({ queryKey: ['dueDiligence', 'sites'] })`
  - Also invalidate: `queryClient.invalidateQueries({ queryKey: ['dueDiligence', 'siteDetail', siteId] })`
  - Dismiss BottomSheet, return to Site Detail screen
  - Site Detail page shows updated assignment in site attributes
  - Active Tab list shows updated "Assigned To" column (Work Group name)
- [ ] On error (API returns `errors` array or HTTP 4xx/5xx):
  - Button returns to normal state
  - Show Alert with error message from API `errors[0]` or generic "Failed to assign work group. Please try again."
  - User can retry or tap Cancel

### Cancel Action
- [ ] "Cancel" button at top-right of BottomSheet
- [ ] Tapping "Cancel" dismisses BottomSheet, no changes saved
- [ ] No confirmation prompt (dropdowns are non-destructive)

### Display Assignment on List View (Story 03 Integration)
- [ ] After assignment, Active Tab (Story 03) shows:
  - PropertyLocationCard includes "Assigned To: {Work Group Name}" text (themeStyles.body, gray color)
  - Displayed below property name or in secondary text position
- [ ] If no assignment: "Assigned To: Unassigned" (gray, italic)

### Offline Support
- [ ] Assigning work groups **requires internet connection** (NOT queued offline)
- [ ] If offline, "Assign" action in Site Detail 3-dot menu is **disabled (gray)** with note: "Connect to internet to assign work group"
- [ ] If user somehow reaches Assign BottomSheet offline:
  - Show error message above "Assign" button: "Assigning work groups requires internet connection"
  - "Assign" button disabled
  - NetInfo listener: When connection restored, enable button and remove error message

## Translation Keys
- [ ] `due_diligence.assign_work_group` = "Assign Work Group"
- [ ] `due_diligence.reassign_work_group` = "Re-Assign Work Group"
- [ ] `due_diligence.work_group` = "Work Group"
- [ ] `due_diligence.select_work_group` = "Select work group"
- [ ] `due_diligence.technician` = "Technician"
- [ ] `due_diligence.select_technician` = "Select technician"
- [ ] `due_diligence.assign` = "Assign"
- [ ] `due_diligence.assigning` = "Assigning..."
- [ ] `due_diligence.work_group_assigned_success` = "Work group assigned"
- [ ] `due_diligence.work_group_reassigned_success` = "Work group re-assigned"
- [ ] `due_diligence.validation_select_work_group` = "Please select a work group"
- [ ] `due_diligence.validation_select_technician` = "Please select a technician"
- [ ] `due_diligence.assign_offline_error` = "Assigning work groups requires internet connection"
- [ ] `due_diligence.assign_failed` = "Failed to assign work group. Please try again."
- [ ] `due_diligence.assigned_to` = "Assigned To: {workGroupName}"
- [ ] `due_diligence.unassigned` = "Unassigned"

## Technical Notes

### Component Structure
```typescript
// File: src/screens/dueDiligence/AssignWorkGroupBottomSheet.tsx
const AssignWorkGroupBottomSheet: React.FC<AssignWorkGroupBottomSheetProps> = ({ siteId, currentWorkGroupId, currentTechnicianId, isVisible, onClose, onSuccess }) => {
  const [workGroupId, setWorkGroupId] = useState<number | null>(currentWorkGroupId || null);
  const [technicianId, setTechnicianId] = useState<number | null>(currentTechnicianId || null);
  
  const { data: workGroups } = useWorkGroups();
  const { data: technicians } = useTechnicians(workGroupId, { enabled: !!workGroupId });
  const assignMutation = useAssignWorkGroup();
  const isOnline = useNetInfo();
  
  // Validate form, submit assignment, close BottomSheet on success
};
```

### API Endpoints
- **GET** `/Onesite/DueDiligence/WorkGroups`
  - Returns unique work groups across all active sites:
    ```json
    [
      { "workGroupId": 101, "workGroupName": "Maintenance Team A" },
      { "workGroupId": 102, "workGroupName": "Inspection Crew B" }
    ]
    ```

- **GET** `/Onesite/DueDiligence/Technicians?workGroupId={workGroupId}`
  - Returns technicians filtered by work group (only those with OneSite login):
    ```json
    [
      { "technicianId": 2345, "technicianName": "John Doe", "propertyName": "Sunset Apartments" },
      { "technicianId": 2346, "technicianName": "Jane Smith", "propertyName": "River Oaks" }
    ]
    ```

- **POST** `/Onesite/DueDiligence/Property/{siteId}/Assign`
  - Request body:
    ```json
    {
      "siteId": 12345,
      "workGroupId": 101,
      "technicianId": 2345
    }
    ```
  - Response:
    ```json
    {
      "resultID": "12345",  // siteId
      "errors": []
    }
    ```

## Dependencies
- **Requires**: Story 06 (Site Detail) - "Assign" action in 3-dot menu triggers this BottomSheet
- **Requires**: Story 03 (Active Tab) - displays "Assigned To" column on list view
- **Related**: Story 11 (New Prospective Site) - same work group/technician selection pattern

## Non-functional Requirements
- **Permission**: Users must have `canViewDueDiligence` permission to access Assign action
- **BottomSheet UX**: Smooth slide-up animation, dismissable via Cancel button
- **Dependent Dropdowns**: Technician dropdown disabled until Work Group selected, technicians filtered by Work Group
- **Display Format**: Technician list shows "Technician Name – Property Name" format
- **Re-Assignment**: If site already has assignment, pre-populate dropdowns and update title to "Re-Assign"
- **Performance**: Technicians API called lazily (only when Work Group selected)
- **Dependencies**: @react-navigation/bottom-sheet (or BottomSheet component), @tanstack/react-query, @react-native-community/netinfo
- **Testing**: Test dependent dropdown logic (Technician enabled only when Work Group selected), re-assignment pre-population, offline behavior, API error handling
- **Estimated Effort**: ~1 day (simple form with two dependent dropdowns, API integration, TanStack Query cache invalidation)

## Mockups & Designs
- **Official Spec**: Story 1.10 "Assign Work Group" (Low Priority) in `mobile-dd-spec.txt`
- **UX Pattern**: BottomSheet modal with two dropdowns, similar to filter/selector patterns in Stories 03-04

## Links
- **Official Spec**: Story 1.10 "Assign Work Group" in `mobile-dd-spec.txt`
- **Related Story**: Story 06 (Site Detail) - source of "Assign" action
- **Related Story**: Story 03 (Active Tab) - displays assignment on list view
- **Related Story**: Story 11 (New Prospective Site) - same dropdown patterns
- **API Docs**: `ai-docs/api-inventory.md`
