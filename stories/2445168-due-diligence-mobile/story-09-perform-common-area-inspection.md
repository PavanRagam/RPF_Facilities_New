# [Mobile DD] Perform Common Area Inspection

**Title**: Perform Common Area Inspection (Checklist Completion)  
**Parent Feature**: 2445168 - [MM] Due Diligence Restructure  
**Area Path**: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks  
**Iteration Path**: SpendAndAccounting\PI 26.Q2  
**Launch Project ID**: 2607N-PA  
**Priority**: High  
**T-shirt Size**: L  
**Story Points**: 20

## Story
As a **Due Diligence technician**, I want to **complete the inspection checklist for a common area** so that **I can assess shared spaces (pools, gyms, lobbies, parking lots, building exteriors), record issues, attach photos, and generate inspection data for the due diligence report**.

## Description
This story implements the common area inspection experience, which is **nearly identical to Story 08 (Perform Unit Inspection)** with one key difference: **NO "Unit Occupied" checkbox**. The screen reuses the same `PerformInspectionScreen` component, just with conditional logic to hide the checkbox for common area inspection types. All other functionality (checklist display, accordion sections, item responses, issue/quantity/cost fields, photo management, add location/item, save/end/cancel actions, offline support) is identical to Story 08.

## Acceptance Criteria

### Navigation
- [ ] User navigates to Perform Inspection screen by:
  - Tapping "Continue Inspection" button from InspectionDetailScreen (Story 07), OR
  - Auto-navigation after creating new common area inspection (Story 10)
- [ ] Navigation params: `{ inspectionId: string, checklistName: string, locationIdentifier: string, inspectionType: 'unit' | 'commonArea' }`
  - `locationIdentifier`: For common areas: "[description] - [Inside|Outside]" (e.g., "Pool Area - Outside", "Main Lobby - Inside")
  - `inspectionType`: Used to conditionally hide Unit Occupied checkbox
- [ ] Screen title: "Inspection #{inspectionNumber}" (e.g., "Inspection #12345")
- [ ] Subtitle: `checklistName` (e.g., "Common Area Inspection - Outside")
- [ ] Back button returns to InspectionDetailScreen

### Header Section
- [ ] **NO "Unit Occupied" checkbox** (this is the main difference from Story 08)
  - Checkbox only rendered if `inspectionType === 'unit'`
  - For common areas, checkbox section not displayed at all
- [ ] Location identifier text: `locationIdentifier` from navigation params (themeStyles.body, gray color)
  - Example: "Pool Area - Outside" or "Main Lobby - Inside"
- [ ] Status badge: Displays current inspection status (Blue "New" / Yellow "In Progress" / Green "Completed")

### Checklist Display - Identical to Story 08
- [ ] All checklist display functionality **identical to Story 08**:
  - TanStack Query hook `useInspectionChecklist` with queryKey `['dueDiligence', 'checklist', inspectionId]`
  - Accordion sections by location (Kitchen, Bathroom, Pool Area, Gym, Parking Lot, etc.)
  - Section header shows: Location name + Progress counter (e.g., "Pool Area (3/8)")
  - Expand/collapse with chevron icons
  - Default: All sections collapsed
  - Items displayed with response badges, issue summaries, photo counts, chevrons

### Item Interaction - Identical to Story 08
- [ ] All item interaction functionality **identical to Story 08**:
  - Tapping item opens BottomSheet modal
  - Response selection: Good, Needs Repair, Needs Replacement, N/A
  - If Repair/Replacement: Issue dropdown + Comment + Quantity + Cost (calculated)
  - Photo management: Upload, delete, view full-screen (max 10 per item)
  - Validation: Issue + Quantity required for Repair/Replacement

### Add Location & Add Item - Identical to Story 08
- [ ] All Add Location and Add Item functionality **identical to Story 08**:
  - "Add Location" button (secondary outlined) opens BottomSheet with location dropdown (SEED data + "Other" option)
  - Duplicate locations increment name (e.g., "Pool Area 2")
  - Each location header has "+" icon to add item
  - "Add Item" BottomSheet with item dropdown (SEED data + "Other" option)
  - Items cannot be deleted (can be marked N/A)

### Save / End / Cancel Actions - Identical to Story 08
- [ ] All action functionality **identical to Story 08**:
  - "Save" button (secondary outlined): Saves to API or AsyncStorage if offline
  - "End Inspection" button (primary blue): Validates all required items completed, shows confirmation Alert, calls API `PUT /Inspection/{inspectionId}/MarkComplete`, updates status to "Completed"
  - "Cancel" button: Confirmation Alert if unsaved changes, navigates back
  - Offline support: Save enabled, End disabled (Alert: "Connect to internet to complete inspection")

### Offline Support - Identical to Story 08
- [ ] All offline functionality **identical to Story 08**:
  - Cached checklist with "Last updated" timestamp, "Offline" indicator badge
  - Can select responses, add issues/quantities, capture photos (queued for sync)
  - "Pending sync" badges on items, "Pending upload" badges on photos
  - Auto-sync when online, success toast: "Inspection synced"

### Empty State - Identical to Story 08
- [ ] If no locations: Icon 'empty-state-inspection', message "No checklist items yet", subtext "Tap 'Add Location' to get started"

## Translation Keys
- [ ] **Reuses all translation keys from Story 08** (35 keys defined in Story 08)
- [ ] No new translation keys needed (only difference is checkbox visibility, no text changes)

## Technical Notes

### Component Structure
```typescript
// File: src/screens/dueDiligence/PerformInspectionScreen.tsx
const PerformInspectionScreen: React.FC<PerformInspectionScreenProps> = ({ route, navigation }) => {
  const { inspectionId, checklistName, locationIdentifier, inspectionType } = route.params;
  const { data: checklist, isLoading } = useInspectionChecklist(inspectionId);
  const [isOccupied, setIsOccupied] = useState<boolean>(false);
  
  // Conditional rendering: Only show checkbox if inspectionType === 'unit'
  const showUnitOccupiedCheckbox = inspectionType === 'unit';
  
  // ... rest of logic identical to Story 08
};
```

### API Endpoints
- [ ] **All API endpoints identical to Story 08**:
  - GET `/Onesite/DueDiligence/Inspection/{inspectionId}/Detail`
  - PUT `/Onesite/DueDiligence/Inspection/ChecklistItem/{itemId}`
  - POST/DELETE `/Onesite/DueDiligence/Inspection/ChecklistImage/...`
  - POST `/Onesite/DueDiligence/Inspection/{inspectionId}/AddLocation`
  - POST `/Onesite/DueDiligence/Inspection/{inspectionId}/Location/{locationId}/AddItem`
  - PUT `/Onesite/DueDiligence/Inspection/{inspectionId}/Save`
  - PUT `/Onesite/DueDiligence/Inspection/{inspectionId}/MarkComplete`
  - GET `/Onesite/DueDiligence/Issues`

### Differences from Story 08
1. **Navigation param**: Includes `inspectionType: 'commonArea'` (vs 'unit')
2. **Checkbox rendering**: `showUnitOccupiedCheckbox` flag conditionally renders checkbox component
3. **API request body**: When saving/completing, `isOccupied` field either omitted or sent as `null` for common areas (vs `true/false` for units)
4. **Location identifier format**: "[description] - [Inside|Outside]" (vs "Building [name] - Unit [number]")

All other functionality (checklist structure, accordion animations, item interactions, response selection, issue/quantity/cost handling, photo upload/delete/view, add location/item, save/end/cancel, offline support, validation, error handling) is **100% identical to Story 08**.

## Dependencies
- **Requires**: Story 07 (Inspection Detail) - navigation source via "Continue Inspection" button
- **Requires**: Story 10 (New Inspection Event) - post-creation navigation for common areas
- **Requires**: Story 08 (Perform Unit Inspection) - **reuses same PerformInspectionScreen component** with conditional checkbox logic
- **Enables**: Common area inspection data flows to Due Diligence report generation (future stories)

## Non-functional Requirements
- **Code Reuse**: **MUST reuse Story 08's PerformInspectionScreen component** - do NOT duplicate logic, just pass `inspectionType` param and conditionally render checkbox
- **UX**: All UX requirements identical to Story 08 (smooth animations, optimistic updates, progress indicators, confirmation dialogs)
- **Performance**: All performance requirements identical to Story 08 (photo compression, lazy loading, caching)
- **Offline**: All offline requirements identical to Story 08 (queued sync, pending indicators, auto-sync)
- **Validation**: All validation requirements identical to Story 08 (required items for End Inspection, photo limits, issue+quantity for Repair/Replacement)

## Mockups & Designs
- **Official Spec**: Story 1.6 "Perform Common Area Inspection" in `mobile-dd-spec.txt` line 500+
- **Visual Difference**: Same mockups as Story 08, but WITHOUT "Unit Occupied" checkbox in header section
- **Location Examples**: "Pool Area - Outside", "Gym - Inside", "Parking Lot - Outside", "Main Lobby - Inside"

## Links
- **Official Spec**: Story 1.6 "Perform Common Area Inspection" in `mobile-dd-spec.txt`
- **Related Story**: Story 08 (Perform Unit Inspection) - **THIS STORY REUSES THE SAME COMPONENT**
- **Supporting Docs**: `temp-supporting-checklist.md`, `temp-supporting-photos.md` (same patterns as Story 08)
- **API Docs**: `ai-docs/api-inventory.md` (same endpoints as Story 08)

## Implementation Notes for Developers
- **DO NOT duplicate code from Story 08** - this story reuses the exact same `PerformInspectionScreen.tsx` component
- **Single change**: Add conditional rendering for checkbox:
  ```typescript
  {showUnitOccupiedCheckbox && (
    <View style={styles.checkboxContainer}>
      <CheckBox value={isOccupied} onValueChange={setIsOccupied} />
      <Text>{t('due_diligence.unit_occupied', 'Unit Occupied')}</Text>
    </View>
  )}
  ```
- **Navigation**: Calling screen (InspectionDetailScreen or CreateInspectionScreen) must pass `inspectionType` param
- **API handling**: When saving/completing common area inspections, omit `isOccupied` field from request body (or send `null`)
- **Estimated effort**: ~1 day (simple conditional logic change to existing component, plus testing common area flows)

interface CreateInspectionResponse {
  resultID: string;  // inspectionID as string
  errors: string[];
}

interface CommonAreaType {
  typeId: number;
  typeName: 'Inside' | 'Outside';
}
```

### Redux Actions
```typescript
// Thunk action
createCommonAreaInspection({ propertyId, commonAreaType, description })
  -> Determine endpoint based on commonAreaType
  -> API call to Inside or Outside endpoint
  -> on success: navigate to PerformInspection({ inspectionId: resultID })
  -> on error: show alert
```

## Dependencies
- **Story Dependency**: Story 02 (Inspection List) must be complete (navigation source)
- **Related**: Story 03 (Create Unit Inspection) uses same screen, different form fields
- **Follows**: Story 05 (Perform Inspection) handles post-creation navigation

## Design Notes
- Same screen as Story 03, conditionally renders Unit vs Common Area form fields based on Inspection Type selection
- Description input uses multi-line text area with character counter (e.g., "250/500")
- Common Area Type dropdown uses same styling as Building dropdown in Unit Inspection
- Form dynamically shows/hides fields based on Inspection Type selection (smooth transition)

## Test Cases
1. **Happy Path - Inside**: Select "Common Area Inspection", choose "Inside", enter "Main Lobby", tap "Create Inspection" → Success, navigates to Perform Inspection
2. **Happy Path - Outside**: Select "Common Area Inspection", choose "Outside", enter "Building A Exterior", tap "Create Inspection" → Success
3. **Validation - Missing Type**: Select "Common Area Inspection", enter description, tap "Create Inspection" → Error "Please select Inside or Outside"
4. **Validation - Missing Description**: Select "Common Area Inspection", choose "Inside", tap "Create Inspection" → Error "Please enter a description"
5. **Character Limit**: Enter 501 characters in description → Input stops at 500, counter shows "500/500"
6. **API Error**: Server returns error → Error alert displays message
7. **Cancel**: Fill out form partially, tap "Cancel" → Returns to Inspection List without saving
8. **Switch Type**: Select "Unit Inspection", fill out building/unit, switch to "Common Area Inspection" → Form fields update, previous values cleared
9. **Offline**: When offline, "+ New Inspection" button disabled on Inspection List (cannot reach this screen)

## Links
- **Mobile DD Documentation**: `tasks/due-diligence-restructure-2445168/mobile-due-diligence-documentation.md` (Section: "Create New Inspection - Common Area")
- **iOS Reference**: `repos/Facilities-ios/Inspections/PerformInspectionModule/Controller/NewDDInspectionVC.swift` (Common Area flow)
- **API Inventory**: `ai-docs/api-inventory.md` (Facilities Inspection API - Due Diligence endpoints)
