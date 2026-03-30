# [Mobile DD] New Prospective Site

**Title**: New Prospective Site (Create Site Form)  
**Parent Feature**: 2445168 - [MM] Due Diligence Restructure  
**Area Path**: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks  
**Iteration Path**: SpendAndAccounting\PI 26.Q2  
**Launch Project ID**: 2607N-PA  
**Priority**: Medium  
**T-shirt Size**: L  
**Story Points**: 20

## Story
As a **Due Diligence coordinator**, I want to **create a new prospective site in the mobile app** so that **I can initiate Due Diligence inspections for units and common areas at a property under consideration for acquisition**.

## Description
This story implements a comprehensive site creation form with multi-country address support (United States, Canada, Other). The form displays country-specific address fields and collects units/common areas counts, work group assignment, and technician assignment. Users can submit the form to create a single site or submit and continue adding more sites. This is a **lower priority story** per official spec - implement after core inspection workflows (Stories 01-10) are complete.

## Acceptance Criteria

### Navigation
- [ ] User navigates to Create Site screen by:
  - Tapping "+ New Site" button from DueDiligenceListScreen Active Tab (Story 03)
  - Optional: "+ New Site" button also available on Completed Tab (Story 05)
- [ ] Screen displays as **modal** with vertical slide-up animation (CardStyleInterpolators.forVerticalIOS)
- [ ] Screen title: "New Prospective Site"
- [ ] "Cancel" button top-left navigates back to Active Tab (dismisses modal)

### Form Display - Country Selection
- [ ] First field: "Country" dropdown (required, defaults to "United States")
  - Label: "Country" (themeStyles.sectionHeaderText)
  - Display: TouchableOpacity with selected country + right chevron
  - Tapping opens BottomSheet with radio button options:
    - "United States"
    - "Canada"
    - "Other"
  - Selecting country closes BottomSheet, updates display, shows appropriate address fields below

### Form Display - United States Fields
If "United States" selected:
- [ ] "Site Name" text input (required)
  - Label: "Site Name"
  - Placeholder: "Enter site name"
  - Max length: 70 characters
- [ ] "Address 1" text input (optional)
  - Label: "Address 1"
  - Placeholder: "Street address, P.O. box"
  - Max length: 100 characters
- [ ] "Address 2" text input (optional)
  - Label: "Address 2"
  - Placeholder: "Apartment, suite, unit, building, floor, etc."
  - Max length: 100 characters
- [ ] "Address 3" text input (optional)
  - Label: "Address 3"
  - Placeholder: "Additional address information"
  - Max length: 100 characters
- [ ] "City" text input (optional)
  - Label: "City"
  - Placeholder: "City name"
  - Max length: 50 characters
- [ ] "State" dropdown (optional)
  - Label: "State"
  - Placeholder: "Select state"
  - Tapping opens BottomSheet with scrollable list of US states (abbreviations: AL, AK, AZ, ...)
  - Data source: API `GET /Onesite/DueDiligence/USStates`
  - Response: `[{ stateCode: "CA", stateName: "California" }]`
  - BottomSheet shows full state names with abbreviations (e.g., "California (CA)")
- [ ] "Zip Code" text input (optional, but validated if filled)
  - Label: "Zip Code"
  - Placeholder: "5-digit zip code"
  - Keyboard type: 'numeric'
  - Max length: 5 characters
  - Validation: If filled, must be exactly 5 numeric digits
    - If invalid (not 5 digits), show red error text below field: "Zip code must be 5 digits"
- [ ] "# of Units" number input (required, >=1)
  - Label: "Number of Units"
  - Placeholder: "0"
  - Keyboard type: 'numeric'
  - Min value: 1
  - Increment/decrement buttons (+ / -) on right side
  - Validation: Must be >= 1 (if 0 or blank, show error: "Must have at least 1 unit")
- [ ] "# of Common Areas" number input (required, >=1)
  - Label: "Number of Common Areas"
  - Placeholder: "0"
  - Keyboard type: 'numeric'
  - Min value: 1
  - Increment/decrement buttons (+ / -)
  - Validation: Must be >= 1 (if 0 or blank, show error: "Must have at least 1 common area")
- [ ] "Standard Categorization" dropdown (optional)
  - Label: "Standard Categorization"
  - Placeholder: "Select categorization"
  - Default: Auto-populated from user's business model if available
  - Data source: API `GET /Onesite/DueDiligence/StandardCategories`
  - Tapping opens BottomSheet with scrollable list

### Form Display - Canada Fields
If "Canada" selected:
- [ ] Same fields as United States, with these differences:
  - "State" becomes "Province/Territory" dropdown with Canadian provinces (ON, QC, BC, AB, ...)
    - Data source: API `GET /Onesite/DueDiligence/CanadianProvinces`
  - "Zip Code" becomes "Postal Code" text input (format: "A1A 1A1", 7 characters alphanumeric with space)
    - Placeholder: "e.g., K1A 0B1"
    - Keyboard type: 'default'
    - Max length: 7 characters
    - Validation: If filled, must match pattern `^[A-Z]\d[A-Z] \d[A-Z]\d$` (case-insensitive)
    - If invalid, show error: "Postal code must be in format A1A 1A1"
  - All other fields identical (Site Name, Address 1-3, City, # Units, # Common Areas, Standard Categorization)

### Form Display - Other Fields
If "Other" selected:
- [ ] "Site Name" text input (required, 70 chars max)
- [ ] "Address 1" text input (optional, 100 chars max)
- [ ] "Address 2" text input (optional, 100 chars max)
- [ ] "Address 3" text input (optional, 100 chars max)
- [ ] "Address 4" text input (optional, 100 chars max) - **Extra address line for international**
- [ ] "Country" text input (free text, optional)
  - Label: "Country"
  - Placeholder: "Enter country name"
  - Max length: 50 characters
- [ ] "# of Units" number input (required, >=1, same as US)
- [ ] "# of Common Areas" number input (required, >=1, same as US)
- [ ] **No State/Postal Code fields** (free-form international addresses)
- [ ] **No Standard Categorization** (only for US/Canada)

### Form Display - Work Group & Technician Assignment (All Countries)
- [ ] "Work Group" dropdown (required)
  - Label: "Work Group"
  - Placeholder: "Select work group"
  - Data source: API `GET /Onesite/DueDiligence/WorkGroups`
  - Response: `[{ workGroupId: number, workGroupName: string }]`
  - Tapping opens BottomSheet with scrollable list of work groups (alphabetical)
  - Selecting work group closes BottomSheet, updates display, **enables Technician dropdown**
- [ ] "Technician" dropdown (required, dependent on Work Group)
  - Label: "Technician"
  - Placeholder: "Select technician"
  - **Disabled (gray) until Work Group selected**
  - Once Work Group selected: Data source: API `GET /Onesite/DueDiligence/Technicians?workGroupId={workGroupId}`
  - Response: `[{ technicianId: number, technicianName: string }]`
  - Tapping opens BottomSheet with scrollable list of technicians (filtered by Work Group, alphabetical)
  - Selecting technician closes BottomSheet, updates display

### Validation
- [ ] "Submit" and "Submit and Add Another" buttons **disabled (gray)** until all required fields filled:
  - Site Name (all countries)
  - # of Units >= 1 (all countries)
  - # of Common Areas >= 1 (all countries)
  - Work Group (all countries)
  - Technician (all countries)
  - Zip Code validation (US only, if filled)
  - Postal Code validation (Canada only, if filled)
- [ ] Once all required fields valid, buttons **enabled (primary blue / secondary outlined)**
- [ ] If user taps disabled button, show validation errors above buttons (red text):
  - Missing Site Name: "Please enter a site name"
  - Missing # Units: "Must have at least 1 unit"
  - Missing # Common Areas: "Must have at least 1 common area"
  - Missing Work Group: "Please select a work group"
  - Missing Technician: "Please select a technician"
  - Invalid Zip Code: "Zip code must be 5 digits"
  - Invalid Postal Code: "Postal code must be in format A1A 1A1"
- [ ] Validation errors clear once fields are filled/corrected

### Submit Action
- [ ] "Submit" button (primary blue, full width, above "Submit and Add Another")
- [ ] Tapping "Submit" with valid inputs:
  - Button shows loading state: "Creating..." with spinner
  - Calls API: `POST /Onesite/DueDiligence/ProspectiveSite`
  - Request body:
    ```json
    {
      "siteName": "Sunset Apartments",
      "country": "United States",
      "address1": "123 Main St",
      "address2": "Suite 100",
      "address3": "",
      "address4": "",
      "city": "Austin",
      "stateCode": "TX",
      "zipCode": "78701",
      "postalCode": "",
      "numberOfUnits": 50,
      "numberOfCommonAreas": 5,
      "standardCategoryId": 12,
      "workGroupId": 101,
      "technicianId": 2345
    }
    ```
- [ ] On success (HTTP 200, `resultID` returned):
  - Show success toast: "Prospective site created"
  - Invalidate TanStack Query cache: `queryClient.invalidateQueries({ queryKey: ['dueDiligence', 'sites'] })`
  - Navigate back to Active Tab (Story 03), dismiss modal
  - New site appears at top of Active Tab list
- [ ] On error (API returns `errors` array or HTTP 4xx/5xx):
  - Button returns to normal state
  - Show Alert with error message from API `errors[0]` or generic "Failed to create site. Please try again."
  - User can edit fields and retry or tap Cancel

### Submit and Add Another Action
- [ ] "Submit and Add Another" button (secondary outlined, full width, below "Submit")
- [ ] Tapping with valid inputs:
  - Button shows loading state: "Creating..." with spinner
  - Calls same API as "Submit" button
- [ ] On success:
  - Show success toast: "Prospective site created"
  - Invalidate TanStack Query cache (same as Submit)
  - **Stay on Create Site screen** (do NOT dismiss modal)
  - **Clear all form fields** (reset to defaults: Country = "United States", all inputs blank, all dropdowns reset)
  - User can immediately enter another site
- [ ] On error: Same error handling as "Submit"

### Cancel Action
- [ ] "Cancel" button at top-left
- [ ] Tapping "Cancel" dismisses modal, navigates back to Active Tab
- [ ] If form has unsaved data, show confirmation Alert: "Discard unsaved site? This cannot be undone."
  - Buttons: "Discard" (red), "Keep Editing" (default)
  - "Discard": Dismiss modal, discard data
  - "Keep Editing": Close alert, stay on Create screen

### Offline Support
- [ ] Creating sites **requires internet connection** (NOT queued offline)
- [ ] "+ New Site" button on Active Tab is **disabled (gray) when offline** with note: "Connect to internet to create sites"
- [ ] If user somehow reaches Create screen offline:
  - Show error message above buttons: "Creating sites requires internet connection"
  - "Submit" and "Submit and Add Another" buttons disabled
  - NetInfo listener: When connection restored, enable buttons and remove error message

### Empty State
- [ ] N/A (this is a form, always displays fields)

## Translation Keys
- [ ] `due_diligence.new_prospective_site` = "New Prospective Site"
- [ ] `due_diligence.country` = "Country"
- [ ] `due_diligence.united_states` = "United States"
- [ ] `due_diligence.canada` = "Canada"
- [ ] `due_diligence.other_country` = "Other"
- [ ] `due_diligence.site_name` = "Site Name"
- [ ] `due_diligence.site_name_placeholder` = "Enter site name"
- [ ] `due_diligence.address_1` = "Address 1"
- [ ] `due_diligence.address_2` = "Address 2"
- [ ] `due_diligence.address_3` = "Address 3"
- [ ] `due_diligence.address_4` = "Address 4"
- [ ] `due_diligence.city` = "City"
- [ ] `due_diligence.state` = "State"
- [ ] `due_diligence.province` = "Province/Territory"
- [ ] `due_diligence.zip_code` = "Zip Code"
- [ ] `due_diligence.zip_code_placeholder` = "5-digit zip code"
- [ ] `due_diligence.postal_code` = "Postal Code"
- [ ] `due_diligence.postal_code_placeholder` = "e.g., K1A 0B1"
- [ ] `due_diligence.number_of_units` = "Number of Units"
- [ ] `due_diligence.number_of_common_areas` = "Number of Common Areas"
- [ ] `due_diligence.standard_categorization` = "Standard Categorization"
- [ ] `due_diligence.work_group` = "Work Group"
- [ ] `due_diligence.select_work_group` = "Select work group"
- [ ] `due_diligence.technician` = "Technician"
- [ ] `due_diligence.select_technician` = "Select technician"
- [ ] `due_diligence.submit` = "Submit"
- [ ] `due_diligence.submit_and_add_another` = "Submit and Add Another"
- [ ] `due_diligence.creating` = "Creating..."
- [ ] `due_diligence.site_created_success` = "Prospective site created"
- [ ] `due_diligence.validation_enter_site_name` = "Please enter a site name"
- [ ] `due_diligence.validation_units_min` = "Must have at least 1 unit"
- [ ] `due_diligence.validation_common_areas_min` = "Must have at least 1 common area"
- [ ] `due_diligence.validation_select_work_group` = "Please select a work group"
- [ ] `due_diligence.validation_select_technician` = "Please select a technician"
- [ ] `due_diligence.validation_zip_code_format` = "Zip code must be 5 digits"
- [ ] `due_diligence.validation_postal_code_format` = "Postal code must be in format A1A 1A1"
- [ ] `due_diligence.create_site_offline_error` = "Creating sites requires internet connection"
- [ ] `due_diligence.create_site_failed` = "Failed to create site. Please try again."
- [ ] `due_diligence.discard_unsaved_site_title` = "Discard unsaved site?"
- [ ] `due_diligence.discard_unsaved_site_message` = "This cannot be undone."
- [ ] `due_diligence.discard` = "Discard"
- [ ] `due_diligence.keep_editing` = "Keep Editing"

## Technical Notes

### Component Structure
```typescript
// File: src/screens/dueDiligence/CreateSiteScreen.tsx
const CreateSiteScreen: React.FC<CreateSiteScreenProps> = ({ route, navigation }) => {
  const [country, setCountry] = useState<'US' | 'CA' | 'Other'>('US');
  const [siteName, setSiteName] = useState<string>('');
  const [address1, setAddress1] = useState<string>('');
  const [city, setCity] = useState<string>('');
  const [stateCode, setStateCode] = useState<string>('');
  const [zipCode, setZipCode] = useState<string>('');
  const [postalCode, setPostalCode] = useState<string>('');
  const [numberOfUnits, setNumberOfUnits] = useState<number>(1);
  const [numberOfCommonAreas, setNumberOfCommonAreas] = useState<number>(1);
  const [workGroupId, setWorkGroupId] = useState<number | null>(null);
  const [technicianId, setTechnicianId] = useState<number | null>(null);
  const [validationErrors, setValidationErrors] = useState<string[]>([]);
  
  const createSiteMutation = useCreateSite();
  const { data: states } = useStates(country, { enabled: country === 'US' || country === 'CA' });
  const { data: workGroups } = useWorkGroups();
  const { data: technicians } = useTechnicians(workGroupId, { enabled: !!workGroupId });
  const isOnline = useNetInfo();
  
  // Validate form, submit, optionally clear fields for "Submit and Add Another"
};
```

### API Endpoints
- **GET** `/Onesite/DueDiligence/USStates`
  - Returns US states: `[{ stateCode: "CA", stateName: "California" }]`

- **GET** `/Onesite/DueDiligence/CanadianProvinces`
  - Returns Canadian provinces: `[{ stateCode: "ON", stateName: "Ontario" }]`

- **GET** `/Onesite/DueDiligence/StandardCategories`
  - Returns categorizations: `[{ categoryId: number, categoryName: string }]`

- **GET** `/Onesite/DueDiligence/WorkGroups`
  - Returns work groups: `[{ workGroupId: number, workGroupName: string }]`

- **GET** `/Onesite/DueDiligence/Technicians?workGroupId={workGroupId}`
  - Returns technicians filtered by work group: `[{ technicianId: number, technicianName: string }]`

- **POST** `/Onesite/DueDiligence/ProspectiveSite`
  - Request body: (See Submit Action above)
  - Response:
    ```json
    {
      "resultID": "11223",  // siteId
      "errors": []
    }
    ```

## Dependencies
- **Requires**: Story 03 (Active Tab) - navigation source via "+ New Site" button
- **Requires**: Story 01 (Navigation) - part of DueDiligence module
- **Related**: Story 12 (Assign Work Group) - similar work group/technician selection pattern
- **Enables**: New sites appear in Active Tab (Story 03), ready for inspection creation (Story 04/10)

## Non-functional Requirements
- **Modal UX**: Vertical slide-up animation, dismissable via Cancel, confirmation prompt if unsaved data
- **Validation**: Real-time field validation, format validation for Zip/Postal codes, red error text, disabled button state
- **Conditional Fields**: Different address fields based on country selection (US, Canada, Other)
- **Performance**: States/provinces API called lazily (only when country selected), Technicians API called lazily (only when Work Group selected)
- **Dependencies**: @react-navigation/stack, @tanstack/react-query, @react-native-community/netinfo
- **Testing**: Test conditional field rendering (US vs Canada vs Other), validation logic (Zip/Postal formats, min counts), Work Group → Technician filtering, "Submit and Add Another" clears form but stays on screen, offline behavior, API error handling
- **Estimated Effort**: ~3 days (large form with conditional country fields, validation, dependency dropdowns, two submit variants)

## Mockups & Designs
- **Official Spec**: Story 1.9 "New Prospective Site" in `mobile-dd-spec.txt` line 700+
- **Variations**: Three mockups (US form, Canada form, Other form)
- **UX Pattern**: Modal form with country-specific conditional fields, Submit vs Submit and Add Another

## Links
- **Official Spec**: Story 1.9 "New Prospective Site" (Low Priority) in `mobile-dd-spec.txt`
- **Related Story**: Story 03 (Active Tab) - source screen
- **Related Story**: Story 12 (Assign Work Group) - similar dropdown patterns
- **API Docs**: `ai-docs/api-inventory.md`
