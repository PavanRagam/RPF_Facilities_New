# [Mobile DD] Perform Unit Inspection

**Title**: Perform Unit Inspection (Checklist Completion)  
**Parent Feature**: 2445168 - [MM] Due Diligence Restructure  
**Area Path**: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks  
**Iteration Path**: SpendAndAccounting\PI 26.Q2  
**Launch Project ID**: 2607N-PA  
**Priority**: High  
**T-shirt Size**: XL  
**Story Points**: 40

## Story
As a **Due Diligence technician**, I want to **complete the inspection checklist for a unit** so that **I can assess each item, record issues, attach photos, and generate inspection data for the due diligence report**.

## Description
This is the core inspection experience screen where technicians work through a structured checklist organized by locations (Kitchen, Bedroom, Bathroom, etc.). Each location contains inspection items that require assessment (Good, Needs Repair, Needs Replacement, N/A). When items need repair/replacement, technicians document issues, quantities, and costs, and can attach photos. The screen follows the `PerformInspectionScreen` component pattern with TanStack Query for data fetching, accordion sections for locations, and BottomSheet modals for item interactions.

## Acceptance Criteria

### Navigation
- [ ] User navigates to Perform Inspection screen by:
  - Tapping "Continue Inspection" button from InspectionDetailScreen (Story 07), OR
  - Auto-navigation after creating new inspection (Story 10)
- [ ] Navigation params: `{ inspectionId: string, checklistName: string, locationIdentifier: string }`
  - `locationIdentifier`: For units: "Building [name] - Unit [number]", For common areas: "[description] - [Inside|Outside]"
- [ ] Screen title: "Inspection #{inspectionNumber}" (e.g., "Inspection #12345")
- [ ] Subtitle: `checklistName` (e.g., "HUD Inspection - Move Out")
- [ ] Back button returns to InspectionDetailScreen

### Header Section
- [ ] Unit Occupied checkbox (UNIT INSPECTIONS ONLY):
  - Label: "Unit Occupied"
  - Default: Unchecked (false)
  - Tapping checkbox toggles state (checked = true, unchecked = false)
  - Checkbox state saved with inspection (included in Save/Complete API calls)
  - Persists when navigating away and returning
- [ ] Location identifier text: `locationIdentifier` from navigation params (themeStyles.body, gray color)
- [ ] Status badge: Displays current inspection status (Blue "New" / Yellow "In Progress" / Green "Completed")

### Checklist Display - Accordion Sections by Location
- [ ] TanStack Query hook `useInspectionChecklist` fetches data:
  - queryKey: `['dueDiligence', 'checklist', inspectionId]`
  - API: `GET /Onesite/DueDiligence/Inspection/{inspectionId}/Detail`
  - staleTime: 5 minutes (data refetches on focus)
  - Response cached in AsyncStorage
- [ ] Checklist organized as accordion sections (expandable/collapsible):
  - Each location (Kitchen, Bedroom, Bathroom, Living Room, etc.) is an accordion section
  - Section header shows: Location name + Progress counter (e.g., "Kitchen (2/5)")
    - Progress: Completed items / Total items under that location
    - Completed = item has inspectionResponseID set (Good, Needs Repair, Needs Replacement, or N/A selected)
  - Expand/collapse icon: Chevron (down when collapsed, up when expanded)
  - Tapping section header toggles expand/collapse state
  - Default: All sections collapsed on initial load
  - Expanded state persists when navigating away and returning (saved in component state or AsyncStorage)

### Checklist Display - Items Under Each Location
- [ ] When location expanded, displays items in vertical FlatList:
  - Each item shows:
    - Item name (themeStyles.body, e.g., "Kitchen Sink", "HVAC Filter")
    - Response badge (if responseID set):
      - Green badge: "Good" or "Acceptable"
      - Yellow badge: "Needs Repair"
      - Red badge: "Needs Replacement" or "Failed"
      - Gray badge: "N/A"
      - No badge: Not yet assessed (gray placeholder text "Not assessed")
    - Issue summary (if serviceIssueID set): Shows "[Issue Name] - Qty [quantity]" in small text below item name (e.g., "Broken Handle - Qty 2")
    - Photo count indicator (if hasImages=true): Small camera icon with number badge (e.g., "3" in circular badge, following app photo badge pattern)
    - Right chevron icon (indicates tappable)
  - Items displayed with commonStyles(theme), similar to PropertyLocationCard pattern but simpler single-row layout
  - Tapping item navigates to ItemDetailScreen (discussed below in Item Interaction section)

### Item Interaction - Response Selection
- [ ] Tapping checklist item opens BottomSheet modal (CardStyleInterpolators.forVerticalIOS):
  - Modal title: Item name (e.g., "Kitchen Sink")
  - Response options list (radio buttons, single-select):
    - "Good"
    - "Needs Repair"
    - "Needs Replacement"
    - "N/A"
  - Selecting option:
    - Updates local state immediately (optimistic UI)
    - Calls API: `PUT /Onesite/DueDiligence/Inspection/ChecklistItem/{itemId}`
      - Request body: `{ inspectionResponseID: number }`
    - On success: BottomSheet closes, item in list updates with colored badge
    - On failure: Shows error Alert, reverts local state
  - If "Needs Repair" or "Needs Replacement" selected:
    - BottomSheet expands to show additional fields:
      - **Add Issue** (REQUIRED): Dropdown/Picker showing issue list
        - Populated from API: `GET /Onesite/DueDiligence/Issues` (SEED data)
        - Options: Alphabetical list + "Other" at bottom
        - If "Other" selected, shows free-text input "Issue Comment" (REQUIRED, multiline, 200 char max, placeholder: "Describe the issue...")
      - **Add Quantity** (REQUIRED): Number input (minimum 1, default 1, increment/decrement buttons)
      - **Cost:** Display-only calculated field (auto-calculated by API based on PMC standard categorization settings)
        - Shows as "$XXX.XX" (formatted currency)
        - Fetched from API response after selecting issue + quantity
    - Validation: Cannot close BottomSheet until Issue and Quantity filled
    - Error display: Red text above "Save" button if validation fails
  - If "Good" or "N/A" selected:
    - No additional fields shown
    - BottomSheet closes immediately after selection
  - "Save" button at bottom of BottomSheet (primary blue button)
  - "Cancel" button closes BottomSheet without saving

### Item Interaction - Photo Management
- [ ] Within BottomSheet modal, below response/issue fields, shows "Photos" section:
  - Heading: "Photos (X/10)" where X = current photo count
  - If no photos: Shows "+ Add Photo" button
  - If photos exist: Horizontal scrollable grid (3 columns visible, scroll for more)
    - Each photo: Thumbnail with small "X" delete button overlay (top-right corner)
    - "+ Add Photo" button at end of grid (if < 10 photos)
  - Tapping "+ Add Photo" shows action sheet:
    - "Take Photo" → Opens Camera (react-native-vision-camera)
    - "Choose from Library" → Opens photo picker
    - "Cancel" → Closes action sheet
  - After photo captured/selected:
    - Photo compressed client-side (max 1920x1080, 85% JPEG quality)
    - Photo added to local AsyncStorage with `uuid` (for offline queue)
    - Photo shows "Uploading..." overlay
    - If online: Immediately uploads via API `POST /Onesite/DueDiligence/Inspection/ChecklistImage/{pmeId}/{checklistItemId}` (multipart form data)
    - If offline: Shows "Pending upload" badge, queued for sync via offline queue (Story 10 offline sync)
  - Upload success: "Uploading..." removed, photo marked as uploaded, API returns `inspectionImageID`
  - Upload failure: "Failed" overlay with retry button
  - Photo limit: Max 10 photos per item, "+ Add Photo" hidden when limit reached
  - Delete photo: Tapping "X" shows confirmation Alert ("Delete this photo?"), on confirm:
    - If uploaded: Calls API `DELETE /Onesite/DueDiligence/Inspection/DeleteChecklistImage` with `{ inspectionImageID, inspectionItemID }`
    - If not uploaded: Removes from local queue, no API call
    - If offline: Queues delete action for sync, photo grayed with "Pending delete" overlay
  - Tapping photo thumbnail: Opens full-screen photo viewer (swipe between photos, pinch to zoom, close button returns)

### Add Location Functionality
- [ ] "Add Location" button fixed below last location section (or at top if no locations):
  - Button style: Secondary outlined button (blue border, white background), icon: "+"
- [ ] Tapping "Add Location" opens BottomSheet modal:
  - Modal title: "Add Location"
  - Location dropdown/picker: Scrollable list (single-select) populated from SEED data
    - Standard locations: Kitchen, Bedroom, Bathroom, Living Room, Dining Room, Balcony, Hallway, Entry, Closet, Laundry, etc. (alphabetical)
    - "Other" option at bottom
  - If "Other" selected: Free-text input appears below (placeholder: "Enter location name...", max 100 chars)
  - "Add" button (primary blue)
  - "Cancel" button
- [ ] On "Add":
  - If location already exists in checklist: Adds duplicate instance with incremented counter (e.g., "Bedroom 2" if "Bedroom" exists)
    - Duplicate inherits all standard checklist items from first instance
  - If "Other" with custom text: Creates new location with name from text input
    - New location initially has no items (user must "Add Item" to populate)
  - Calls API: `POST /Onesite/DueDiligence/Inspection/{inspectionId}/AddLocation`
    - Request body: `{ locationName: string, isDuplicate: boolean }`
  - On success: New location appears at bottom of checklist (accordion collapsed), success toast: "Location added"
  - On failure: Error Alert with API message

### Add Item Functionality
- [ ] Each location accordion section header has small "+" icon button (right side):
  - Tapping "+" opens "Add Item" BottomSheet modal
- [ ] BottomSheet modal:
  - Modal title: "Add Item to [Location Name]"
  - Item dropdown/picker: Scrollable list (single-select) populated from SEED data for that location type
    - Standard items for location (e.g., for Kitchen: Sink, Faucet, Cabinets, Countertop, etc.)
    - "Other" option at bottom
  - If "Other" selected: Free-text input appears (placeholder: "Enter item name...", max 100 chars)
  - "Add" button (primary blue)
  - "Cancel" button
- [ ] On "Add":
  - New item added to location's item list
  - Calls API: `POST /Onesite/DueDiligence/Inspection/{inspectionId}/Location/{locationId}/AddItem`
    - Request body: `{ itemName: string, serviceItemID: number | null }`
  - On success: Item appears in location's expanded list (initially "Not assessed" state), success toast: "Item added"
  - On failure: Error Alert with API message
- [ ] Once item added, cannot be deleted (can only be marked "N/A" to skip)
- [ ] If location is duplicated later (via "Add Location"), new items added to original location also appear under duplicate location

### Save Inspection Action
- [ ] "Save" button fixed at bottom of screen (secondary outlined button, blue border, white background)
- [ ] Tapping "Save":
  - Shows loading spinner on button ("Saving...")
  - Calls API: `PUT /Onesite/DueDiligence/Inspection/{inspectionId}/Save`
    - Request body: Includes `isOccupied` checkbox state, all unsaved item responses, issues, quantities, photos queued for upload
  - On success: Success toast: "Inspection saved", button returns to normal
  - On failure: Error Alert with API message, button returns to normal
  - Status badge updates to "In Progress" (if was "New")
- [ ] Save enabled offline: Saves to local AsyncStorage, queued for sync when online, shows "Pending sync" badge on inspection

### End Inspection Action
- [ ] "End Inspection" button fixed at bottom of screen (primary blue button, white text)
- [ ] Button enabled only when inspection status is "New" or "In Progress"
- [ ] Tapping "End Inspection":
  - Validates: All locations and their **required items** must have responses selected
    - If validation fails: Shows Alert: "Cannot End Inspection - All areas and their required items must be completed to submit the inspection."
    - Note: Items marked "N/A" count as completed
    - Optional items (added by user via "Add Item") are NOT required
  - Shows confirmation Alert: "Mark this inspection complete? You can reopen it later if needed."
  - On confirm:
    - Shows loading spinner on button ("Completing...")
    - Calls API: `PUT /Onesite/DueDiligence/Inspection/{inspectionId}/MarkComplete`
      - Request body: Includes `isOccupied`, all item data, queued photos
    - On success:
      - Status badge updates to "Completed"
      - All action buttons disabled except navigation
      - Success toast: "Inspection marked complete"
      - queryClient.invalidateQueries(['dueDiligence', 'inspectionDetail', inspectionId]) (refetch detail data)
      - Navigates back to InspectionDetailScreen
    - On failure: Error Alert with API message, button returns to normal
- [ ] End Inspection disabled offline: Shows Alert: "Connect to internet to complete inspection"

### Cancel Action
- [ ] "Cancel" button in header (top-left) or as "Cancel Inspection" option in 3-dot menu
- [ ] Tapping "Cancel":
  - If inspection has unsaved changes: Shows confirmation Alert: "Cancel this inspection? Unsaved changes will be lost."
    - "Discard" button: Navigates back without saving
    - "Keep Editing" button: Stays on screen
  - If NO unsaved changes: Navigates back immediately
- [ ] If inspection is new and never saved: Optionally deletes inspection event from system (per spec: "If user cancels out of an incomplete inspection, the inspection event will no longer show up in the Inspection list")

### Slide-to-Select Gesture (Optional Enhancement)
- [ ] Implements swipe gesture on checklist items:
  - Swipe right on item (or location section header): Shows quick-select buttons: "Good", "Needs Repair", "Needs Replacement", "N/A"
  - Tapping quick-select button: Same behavior as selecting in BottomSheet (skips opening modal if Good/N/A, opens modal for Repair/Replacement to capture issue/quantity)
- [ ] Uses react-native-swipeable or similar library for gesture handling

### Offline Support
- [ ] When offline:
  - Displays cached inspection checklist with "Last updated: [timestamp]" message at top
  - "Offline" indicator badge in header (orange dot)
  - Can view all checklist items, expand/collapse sections
  - Can select responses, add issues/quantities (saved locally)
  - Can capture photos (queued for upload, shows "Pending upload" badges)
  - "Save" button enabled: Saves all changes to AsyncStorage, queued for sync
  - "End Inspection" button disabled: Shows Alert: "Connect to internet to complete inspection"
  - Item updates show "Pending sync" badge (small orange dot next to item name)
- [ ] When device comes back online:
  - Queued changes auto-sync in background (handled by offline sync service)
  - "Pending sync" badges removed as sync completes
  - Success toast: "Inspection synced"

### Empty State
- [ ] If inspection has no locations (edge case): Shows empty state:
  - Icon: 'empty-state-inspection'
  - Message: "No checklist items yet"
  - Subtext: "Tap 'Add Location' to get started"

## Translation Keys
```typescript
const translationKeys = {
  'due_diligence.perform_inspection_title': 'Inspection #{inspectionNumber}',
  'due_diligence.unit_occupied': 'Unit Occupied',
  'due_diligence.location_identifier': '{buildingName} - Unit {unitNumber}',
  'due_diligence.progress_counter': '{completed}/{total}',
  'due_diligence.not_assessed': 'Not assessed',
  'due_diligence.response_good': 'Good',
  'due_diligence.response_needs_repair': 'Needs Repair',
  'due_diligence.response_needs_replacement': 'Needs Replacement',
  'due_diligence.response_na': 'N/A',
  'due_diligence.add_issue': 'Add Issue (Required)',
  'due_diligence.issue_comment': 'Issue Comment',
  'due_diligence.add_quantity': 'Add Quantity (Required)',
  'due_diligence.cost': 'Cost',
  'due_diligence.photos_count': 'Photos ({count}/10)',
  'due_diligence.add_photo': 'Add Photo',
  'due_diligence.upload_pending': 'Pending upload',
  'due_diligence.upload_failed': 'Failed',
  'due_diligence.retry_upload': 'Retry',
  'due_diligence.delete_photo_confirm': 'Delete this photo?',
  'due_diligence.add_location': 'Add Location',
  'due_diligence.add_item': 'Add Item to {location}',
  'due_diligence.location_added_success': 'Location added',
  'due_diligence.item_added_success': 'Item added',
  'due_diligence.save_inspection': 'Save',
  'due_diligence.end_inspection': 'End Inspection',
  'due_diligence.cancel_inspection': 'Cancel',
  'due_diligence.saving': 'Saving...',
  'due_diligence.completing': 'Completing...',
  'due_diligence.inspection_saved_success': 'Inspection saved',
  'due_diligence.inspection_completed_success': 'Inspection marked complete',
  'due_diligence.end_inspection_confirm_title': 'Mark this inspection complete?',
  'due_diligence.end_inspection_confirm_message': 'You can reopen it later if needed.',
  'due_diligence.end_inspection_validation_error': 'Cannot End Inspection - All areas and their required items must be completed to submit the inspection.',
  'due_diligence.complete_offline_message': 'Connect to internet to complete inspection',
  'due_diligence.cancel_unsaved_confirm': 'Cancel this inspection? Unsaved changes will be lost.',
  'due_diligence.discard': 'Discard',
  'due_diligence.keep_editing': 'Keep Editing',
  'due_diligence.offline_indicator': 'Offline',
  'due_diligence.last_updated': 'Last updated: {timestamp}',
  'due_diligence.pending_sync': 'Pending sync',
  'due_diligence.no_checklist_items': 'No checklist items yet',
  'due_diligence.no_checklist_items_subtext': 'Tap \'Add Location\' to get started',
};
```

## Technical Notes

### Component Structure
```typescript
// File: src/screens/dueDiligence/PerformInspectionScreen.tsx
const PerformInspectionScreen: React.FC<PerformInspectionScreenProps> = ({ route, navigation }) => {
  const { inspectionId, checklistName, locationIdentifier } = route.params;
  const { data: checklist, isLoading } = useInspectionChecklist(inspectionId);
  const [isOccupied, setIsOccupied] = useState<boolean>(false);
  const [expandedLocations, setExpandedLocations] = useState<number[]>([]);
  // ... state management, render accordion sections, BottomSheet modals, photo management
};
```

### API Endpoints
- **GET** `/Onesite/DueDiligence/Inspection/{inspectionId}/Detail` - Fetch checklist
- **PUT** `/Onesite/DueDiligence/Inspection/ChecklistItem/{itemId}` - Update item response
- **POST** `/Onesite/DueDiligence/Inspection/ChecklistImage/{pmeId}/{checklistItemId}` - Upload photo (multipart/form-data)
- **DELETE** `/Onesite/DueDiligence/Inspection/DeleteChecklistImage` - Delete photo (body: `{ inspectionImageID, inspectionItemID }`)
- **POST** `/Onesite/DueDiligence/Inspection/{inspectionId}/AddLocation` - Add location (body: `{ locationName, isDuplicate }`)
- **POST** `/Onesite/DueDiligence/Inspection/{inspectionId}/Location/{locationId}/AddItem` - Add item (body: `{ itemName, serviceItemID }`)
- **PUT** `/Onesite/DueDiligence/Inspection/{inspectionId}/Save` - Save inspection
- **PUT** `/Onesite/DueDiligence/Inspection/{inspectionId}/MarkComplete` - Complete inspection
- **GET** `/Onesite/DueDiligence/Issues` - Fetch issue list (SEED data)

## Dependencies
- **Requires**: Story 07 (Inspection Detail) - navigation source via "Continue Inspection" button
- **Requires**: Story 10 (New Inspection Event) - post-creation navigation
- **Enables**: Inspection data flows to Due Diligence report generation (future stories)
- **Related**: Story 09 (Perform Common Area Inspection) - similar screen, minus Unit Occupied checkbox

## Non-functional Requirements
- **UX**: Smooth accordion animations (LayoutAnimation or Reanimated), optimistic UI updates, progress indicators for uploads, confirmation dialogs for destructive actions
- **Performance**: Photo compression (max 1920x1080, 85% JPEG quality), lazy loading for checklist items (FlatList with windowSize optimization), AsyncStorage caching with 5-minute staleTime
- **Offline**: Full offline support for viewing checklist, selecting responses, capturing photos; queued sync for Save/Complete actions; "Pending sync" indicators; auto-sync when online
- **Validation**: Required item validation before "End Inspection", photo limit enforcement (10 max), issue+quantity required for Repair/Replacement responses
- **Dependencies**: react-native-vision-camera (camera), @react-native-async-storage/async-storage (offline queue), react-native-reanimated (accordion animations), axios with multipart/form-data support (photo upload)
- **Edge Cases**: Duplicate location handling (incremented names), delete vs N/A for items, unsaved changes prompt on cancel, offline queue prioritization (Save > Item updates > Photo uploads)

## Mockups & Designs
- Official Spec Story 1.5 screens showing:
  - Accordion sections collapsed/expanded
  - Unit Occupied checkbox at top
  - Item response BottomSheet modal with Good/Needs Repair/Replacement/N/A options
  - Issue + Quantity fields expanded for Repair/Replacement
  - Photo grid with "+ Add Photo" button
  - Add Location / Add Item buttons
  - Save / End Inspection buttons at bottom

## Links
- **Official Spec**: Story 1.5 "Perform Unit Inspection" in `mobile-dd-spec.txt` line 350-500
- **Supporting Docs**: `temp-supporting-checklist.md` (accordion patterns), `temp-supporting-photos.md` (photo upload patterns)
- **API Docs**: `ai-docs/api-inventory.md` (Facilities Inspection API - Due Diligence Inspection endpoints)
- **Codebase Reference**: Similar inspection patterns in `src/screens/inspections/PerformInspectionScreen.tsx`  (if exists)
