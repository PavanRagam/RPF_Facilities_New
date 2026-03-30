# [Mobile DD] New Inspection Event

**Title**: New Inspection Event (Create Inspection Form)  
**Parent Feature**: 2445168 - [MM] Due Diligence Restructure  
**Area Path**: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks  
**Iteration Path**: SpendAndAccounting\PI 26.Q2  
**Launch Project ID**: 2607N-PA  
**Priority**: Medium  
**T-shirt Size**: M  
**Story Points**: 13

## Story
As a **Due Diligence technician**, I want to **create a new inspection event for a unit or common area** so that **I can open an inspection checklist and begin assessing specific locations within the prospective property**.

## Description
This story implements the "Create Inspection" modal form where users select inspection type (Unit or Common Area), enter location details, and initiate a new inspection. The form has conditional fields based on inspection type: Unit inspections require Building + Unit Number, while Common Area inspections require Inside/Outside Type + Description. Upon successful creation, the user navigates directly to the inspection checklist screen (Stories 08-09).

**Note**: This is the **creation form** - NOT the checklist screen itself. The checklist screens are Stories 08-09.

## Acceptance Criteria

### Navigation
- [ ] User navigates to Create Inspection screen by:
  - Tapping "+ New Inspection" button from InspectionListScreen (Story 04)
- [ ] Screen displays as **modal** with vertical slide-up animation (CardStyleInterpolators.forVerticalIOS)
- [ ] Screen title: "New Inspection"
- [ ] "Cancel" button top-left navigates back to InspectionListScreen (dismisses modal)

### Form Display - Inspection Type Selector
- [ ] First field: "Inspection Type" dropdown (required)
  - Label: "Inspection Type" (themeStyles.sectionHeaderText)
  - Display: TouchableOpacity with current selection text + right chevron icon
  - Placeholder: "Select an option" (gray color)
  - Tapping opens BottomSheet modal with radio button options:
    - "Unit Inspection"
    - "Common Area Inspection"
  - Selecting option closes BottomSheet, updates display text, shows conditional fields below

### Form Display - Unit Inspection Fields (Conditional)
If "Unit Inspection" selected:
- [ ] "Location" section label (themeStyles.sectionHeaderText)
- [ ] "Building" dropdown (required)
  - Label: "Building"
  - Display: TouchableOpacity with selected building name + right chevron
  - Placeholder: "Select building"
  - Tapping opens BottomSheet with scrollable list of buildings
  - Data source: API `GET /Onesite/DueDiligence/Property/{propertyId}/Buildings`
  - Response: `[{ buildingId: number, buildingName: string }]`
  - BottomSheet shows building names as radio buttons (alphabetical)
  - Selecting closes BottomSheet, updates display
- [ ] "Unit Number" text input (required)
  - Label: "Unit Number"
  - Placeholder: "e.g., 101, 2A, B-302"
  - Alphanumeric input (keyboardType: 'default')
  - Max length: 20 characters
  - Trim whitespace on blur

### Form Display - Common Area Inspection Fields (Conditional)
If "Common Area Inspection" selected:
- [ ] "Common Area Type" dropdown (required)
  - Label: "Common Area Type"
  - Display: TouchableOpacity with selected type + right chevron
  - Placeholder: "Select type"
  - Tapping opens BottomSheet with radio button options:
    - "Inside"
    - "Outside"
  - Selecting closes BottomSheet, updates display
- [ ] "Description" text input (required)
  - Label: "Description"
  - Placeholder: "e.g., Pool Area, Gym, Main Lobby, Building A Exterior"
  - Multiline text input (minHeight: 80px, 3 visible lines)
  - Max length: 500 characters
  - Character counter below: "{X}/500" (gray text)

### Validation
- [ ] "Create Inspection" button disabled (gray) until all required fields filled
  - Unit: Inspection Type + Building + Unit Number all filled
  - Common Area: Inspection Type + Type + Description all filled
- [ ] "Create Inspection" button enabled (primary blue) once all required fields valid
- [ ] If user taps disabled button, show validation errors above button (red text):
  - Missing Inspection Type: "Please select an inspection type"
  - Missing Building: "Please select a building"
  - Missing Unit Number: "Please enter a unit number"
  - Missing Common Area Type: "Please select Inside or Outside"
  - Missing Description: "Please enter a description"
- [ ] Validation error text clears once field is filled

### Duplicate Location Validation
- [ ] When user taps "Create Inspection", check if inspection already exists for this location:
  - Unit: Check if active inspection exists for this Building + Unit Number combination
  - Common Area: Check if active inspection exists for this Common Area Type + Description combination
- [ ] If duplicate found:
  - Show Alert: "An inspection already exists for this location. Please select a different location or continue the existing inspection."
  - Button: "OK" (closes alert, stays on Create screen)
  - Do NOT create new inspection
- [ ] If no duplicate, proceed with creation

### Create Inspection Action
- [ ] Tapping "Create Inspection" with valid inputs:
  - Button shows loading state: "Creating..." with spinner
  - Calls appropriate API endpoint based on inspection type:
    - **Unit Inspection**: `POST /Onesite/DueDiligence/Property/{propertyId}/UnitInspection`
      - Request body: `{ propertyId: number, buildingId: number, unitNumber: string }`
    - **Common Area (Inside)**: `POST /Onesite/DueDiligence/Property/{propertyId}/CommonAreaInsideInspection`
      - Request body: `{ propertyId: number, commonAreaName: string }`
    - **Common Area (Outside)**: `POST /Onesite/DueDiligence/Property/{propertyId}/CommonAreaOutsideInspection`
      - Request body: `{ propertyId: number, commonAreaName: string }`
- [ ] On success (HTTP 200, `resultID` returned):
  - Show success toast: "Inspection created"
  - Invalidate TanStack Query cache: `queryClient.invalidateQueries({ queryKey: ['dueDiligence', 'inspections', siteId] })`
  - Navigate to PerformInspectionScreen (Story 08 or 09) with params:
    - `{ inspectionId: resultID, checklistName: "{Type} Inspection", locationIdentifier: "{Building} - Unit {Number}" or "{Description} - {Inside|Outside}", inspectionType: "unit" or "commonArea" }`
  - Dismiss Create Inspection modal
- [ ] On error (API returns `errors` array or HTTP 4xx/5xx):
  - Button returns to normal state (not loading)
  - Show Alert with error message from API `errors[0]` or generic "Failed to create inspection. Please try again."
  - User can edit fields and retry or tap Cancel

### Cancel Action
- [ ] "Cancel" button at top-left
- [ ] Tapping "Cancel" dismisses modal, navigates back to InspectionListScreen
- [ ] No confirmation prompt (form data discarded)

### Offline Support
- [ ] Creating inspections **requires internet connection** (NOT queued offline - per Story 04 design)
- [ ] "+ New Inspection" button on InspectionListScreen (Story 04) is **disabled (gray) when offline** with note: "Connect to internet to create inspections"
- [ ] This prevents users from reaching Create Inspection form while offline
- [ ] If user somehow reaches Create screen offline:
  - Show error message above "Create Inspection" button: "Creating inspections requires internet connection"
  - "Create Inspection" button disabled
  - NetInfo listener: When connection restored, enable button and remove error message

### Empty State
- [ ] N/A (this is a form, always displays fields)

## Translation Keys
- [ ] `due_diligence.new_inspection` = "New Inspection"
- [ ] `due_diligence.inspection_type` = "Inspection Type"
- [ ] `due_diligence.select_option` = "Select an option"
- [ ] `due_diligence.unit_inspection` = "Unit Inspection"
- [ ] `due_diligence.common_area_inspection` = "Common Area Inspection"
- [ ] `due_diligence.location` = "Location"
- [ ] `due_diligence.building` = "Building"
- [ ] `due_diligence.select_building` = "Select building"
- [ ] `due_diligence.unit_number` = "Unit Number"
- [ ] `due_diligence.unit_number_placeholder` = "e.g., 101, 2A, B-302"
- [ ] `due_diligence.common_area_type` = "Common Area Type"
- [ ] `due_diligence.select_type` = "Select type"
- [ ] `due_diligence.inside` = "Inside"
- [ ] `due_diligence.outside` = "Outside"
- [ ] `due_diligence.description` = "Description"
- [ ] `due_diligence.description_placeholder` = "e.g., Pool Area, Gym, Main Lobby, Building A Exterior"
- [ ] `due_diligence.character_count` = "{count}/500"
- [ ] `due_diligence.create_inspection` = "Create Inspection"
- [ ] `due_diligence.creating` = "Creating..."
- [ ] `due_diligence.inspection_created_success` = "Inspection created"
- [ ] `due_diligence.validation_select_inspection_type` = "Please select an inspection type"
- [ ] `due_diligence.validation_select_building` = "Please select a building"
- [ ] `due_diligence.validation_enter_unit_number` = "Please enter a unit number"
- [ ] `due_diligence.validation_select_common_area_type` = "Please select Inside or Outside"
- [ ] `due_diligence.validation_enter_description` = "Please enter a description"
- [ ] `due_diligence.duplicate_location_error_title` = "Duplicate Location"
- [ ] `due_diligence.duplicate_location_error_message` = "An inspection already exists for this location. Please select a different location or continue the existing inspection."
- [ ] `due_diligence.create_inspection_offline_error` = "Creating inspections requires internet connection"
- [ ] `due_diligence.create_inspection_failed` = "Failed to create inspection. Please try again."

## Technical Notes

### Component Structure
```typescript
// File: src/screens/dueDiligence/CreateInspectionScreen.tsx
const CreateInspectionScreen: React.FC<CreateInspectionScreenProps> = ({ route, navigation }) => {
  const { siteId, propertyId } = route.params;
  const [inspectionType, setInspectionType] = useState<'unit' | 'commonArea' | null>(null);
  const [buildingId, setBuildingId] = useState<number | null>(null);
  const [unitNumber, setUnitNumber] = useState<string>('');
  const [commonAreaType, setCommonAreaType] = useState<'inside' | 'outside' | null>(null);
  const [description, setDescription] = useState<string>('');
  const [validationErrors, setValidationErrors] = useState<string[]>([]);
  
  const createInspectionMutation = useCreateInspection();
  const { data: buildings } = useBuildings(propertyId, { enabled: inspectionType === 'unit' });
  const isOnline = useNetInfo();
  
  // Validate form, create inspection, navigate to PerformInspectionScreen on success
};
```

### API Endpoints
- **GET** `/Onesite/DueDiligence/Property/{propertyId}/Buildings`
  - Returns building list for property:
    ```json
    [
      { "buildingId": 101, "buildingName": "Building A" },
      { "buildingId": 102, "buildingName": "Building B" }
    ]
    ```

- **POST** `/Onesite/DueDiligence/Property/{propertyId}/UnitInspection`
  - Request body:
    ```json
    {
      "propertyId": 12345,
      "buildingId": 101,
      "unitNumber": "2A"
    }
    ```
  - Response:
    ```json
    {
      "resultID": "67890",  // inspectionId
      "errors": []
    }
    ```

- **POST** `/Onesite/DueDiligence/Property/{propertyId}/CommonAreaInsideInspection`
  - Request body:
    ```json
    {
      "propertyId": 12345,
      "commonAreaName": "Main Lobby"
    }
    ```
  - Response: same as UnitInspection

- **POST** `/Onesite/DueDiligence/Property/{propertyId}/CommonAreaOutsideInspection`
  - Request body:
    ```json
    {
      "propertyId": 12345,
      "commonAreaName": "Pool Area"
    }
    ```
  - Response: same as UnitInspection

## Dependencies
- **Requires**: Story 04 (Inspection List) - navigation source via "+ New Inspection" button
- **Enables**: Story 08 (Perform Unit Inspection) - navigation target for unit inspections
- **Enables**: Story 09 (Perform Common Area Inspection) - navigation target for common area inspections
- **Related**: Story 11 (New Prospective Site) - similar form pattern with conditional fields

## Non-functional Requirements
- **Modal UX**: Vertical slide-up animation (CardStyleInterpolators.forVerticalIOS), dismissable via Cancel button
- **Validation**: Real-time field validation, red error text, disabled button state until valid
- **Duplicate Prevention**: Check for existing inspections at same location before creation
- **Offline Handling**: Button disabled on InspectionListScreen when offline (prevents reaching Create screen)
- **Performance**: Buildings API called lazily (only when "Unit Inspection" selected)
- **Dependencies**: @react-navigation/stack, @tanstack/react-query, @react-native-community/netinfo
- **Testing**: Test conditional field rendering (Unit vs Common Area), validation logic, duplicate detection, offline behavior, API error handling
- **Estimated Effort**: ~2 days (form with conditional fields, validation, API integration, navigation to checklist)

## Mockups & Designs
- **Official Spec**: Story 1.7 "New Inspection Event" in `mobile-dd-spec.txt` line 560+
- **Variations**: Two mockups (Unit inspection form, Common Area inspection form)
- **UX Pattern**: Modal form with conditional fields based on dropdown selection

## Links
- **Official Spec**: Story 1.7 "New Inspection Event" in `mobile-dd-spec.txt`
- **Related Story**: Story 04 (Inspection List) - source screen
- **Related Stories**: Story 08 & 09 (Perform Inspections) - target screens
- **API Docs**: `ai-docs/api-inventory.md`
