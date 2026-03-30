# Mobile Due Diligence Documentation (iOS Legacy Baseline)
**Extracted from Facilities-ios (Swift/iOS Native App)**

*This document captures the current state of Due Diligence functionality in the legacy iOS mobile application. These features represent the baseline requirements that must be implemented in the new React Native mobile application (facilities-rn-mobile) to achieve feature parity.*

---

## Overview
The iOS Due Diligence module provides mobile property inspection workflows for prospective property acquisitions. Technicians can create DD "sites" (properties), perform inspections on units and common areas, capture issues with photos and quantities, and generate service requests from failed items.

---

## User Workflows

### 1. Property Management Flow
**Entry Point**: Due Diligence tab → Property List

#### 1.1 View Properties
- User sees paginated list of DD properties (10 per page, scroll to load more)
- Properties grouped by status tabs:
  - **Active tab**: Shows "New" and "In Progress" properties
    - Default filter: "New" status
    - Additional filters: "New", "In Progress"
  - **Completed tab**: Shows "Completed" and "Canceled" properties
- Search properties by property name

#### 1.2 Property List Display
Each property card shows:
- Property name
- Property number
- Assignment name (who it's assigned to)
- Create date
- Complete date (if completed)
- Inspection status badge

#### 1.3 Property Selection
- Tap property → Navigate to Inspection List for that property

---

### 2. Inspection Management Flow
**Entry Point**: Property Detail → Inspection List

#### 2.1 View Inspections for Property
- User sees list of all inspections for selected property
- Each inspection shows:
  - Inspection number
  - Location (building/unit or common area description)
  - Checklist name
  - Inspection status
  - Building name (if unit inspection)
  - Create date
  - Complete date (if completed)
  - Image count
  - isOccupied flag (for unit inspections)

#### 2.2 Create New Inspection
- Tap "+ New Inspection" button
- Select **Inspection Type**:
  - **Unit Inspection**
  - **Common Area Inspection**
    - Sub-type: Inside OR Outside

**If Unit Inspection selected:**
1. Select **Location** (Building from dropdown)
   - Dropdown populated from `/DueDiligence/Property/{propertyId}/Buildings`
   - Option to add new building if not in list
2. Enter **Unit Number** (text input)
3. Tap "Create Inspection" → Navigates to inspection checklist screen

**If Common Area Inspection selected:**
1. Select **Common Area Type**: Inside OR Outside
2. Enter **Common Area Description** (text input)
3. Tap "Create Inspection" → Navigates to inspection checklist screen

---

### 3. Perform Inspection Flow
**Entry Point**: Inspection List → Select Inspection

#### 3.1 Inspection Checklist Screen
Displays hierarchical structure:
- **Inspection header**: inspection number, checklist name, status
- **Locations** (expandable sections):
  - Location name (e.g., "Building A - Unit 101" or "Pool Area")
  - isOccupied indicator (for units)
  - **Items under each location**:
    - Item name (e.g., "Kitchen Sink", "HVAC Filter")
    - Response badge (e.g., "Good", "Needs Repair", "Replace")
    - Image count indicator
    - Service Issue name + Quantity (if set)

#### 3.2 Item Detail Screen
Tap item → Navigate to item detail:
- **Item name** (read-only)
- **Location name** (read-only)
- **Add Issue & Quantity** button
  - Opens Issue & Quantity modal
  - Select service issue from dropdown (fetched from `/ServiceItem/{serviceItemID}/ServiceIssues`)
  - Enter quantity (integer)
  - Enter notes (text)
  - Option: "Other" issue allows custom issue name entry
- **Photo Management**:
  - "Add Photo" button (camera or photo library)
  - Up to 10 photos per item
  - Photos displayed in horizontal collection view
  - Tap photo → Full-screen photo viewer with delete option
- **Upload Status**: Shows which photos are uploaded vs pending

#### 3.3 Save Item Changes
- Changes auto-save when navigating back
- API calls:
  - `POST /DueDiligence/Inspection/{inspectionId}/Location` (if new location)
  - `POST /DueDiligence/Inspection/{inspectionId}/Location/{locationId}/Item` (if new item or update)
  - `POST /DueDiligence/Inspection/ChecklistImage/{pmeId}/{checklistItemId}` (upload photo)

#### 3.4 Complete Inspection
- User completes all items
- Mark inspection as complete
- Status changes from "In Progress" → "Completed"

#### 3.5 Reopen Completed Inspection
- User can reopen completed inspection from detail screen
- API: `PUT` reopen endpoint
- Status changes back to "In Progress"

---

## Data Models

### Property Model
```swift
struct DueDiligenceProperty: Codable {
    let propertyID: Int
    let propertyName: String
    let propertyNumber: Int
    let createDate: String
    let completeDate: String
    let inspectionStatus: String  // "NE", "IP", "CO", "CA"
    let assignmentName: String
}
```

### Inspection Model
```swift
struct DueDiligenceInspection: Codable {
    let inspectionID: Int
    let inspectionNumber: String
    let location: String?
    let checkListName: String
    let inspectionStatus: String?
    let createDate: String
    let hasImages: Bool?
    let propertyID: Int?
    let propertyName: String?
    let propertyNumber: Int?
    let assignmentName: String?
    let notes: String?
    let statusCode: String?
    let status: String?
    let buildingName: String?
    let completeDate: String?
    let isOccupied: Bool?
    let imageCount: Int?
}
```

### Inspection Detail Model
```swift
struct DueDiligenceInspectionDetail: Codable {
    let inspection: DueDiligenceInspection
    var locations: [DueDiligenceInspectionLocation]?
    let responses: [DueDiligenceInspectionResponse]
}

struct DueDiligenceInspectionLocation: Codable {
    var isOccupied: Bool?
    var inspectionLocationID: Int?
    var locationName: String?
    var inspectionItems: [DueDiligenceInspectionItem]?
}

struct DueDiligenceInspectionItem: Codable {
    var inspectionItemID: Int?
    var inspectionLocationID: Int?
    var serviceItemID: Int?
    var itemName: String?
    var inspectionResponseID: Int?
    var serviceIssueID: Int?
    var serviceIssueName: String?
    var itemQuantity: Int?
    var notes: String?
    var hasImages: Bool?
    var repairCost: Double?
    var replaceCost: Double?
    var images: [DueDiligenceInspectionItemImage]?
}

struct DueDiligenceInspectionItemImage: Codable {
    var inspectionImageID: Int
    var inspectionItemID: Int
    var imageName: String  // URL to image
}

struct DueDiligenceInspectionResponse: Codable {
    let inspectionResponseID: Int
    let responseDescription: String  // "Good", "Needs Repair", "Replace", etc.
    let serviceRequestRequired: Bool  // flag for SR generation
}
```

---

## API Endpoints (Mobile → Facilities Inspection API)

### Property Endpoints
| Method | Endpoint | Purpose | Query Params |
|--------|----------|---------|--------------|
| GET | `/Onesite/DueDiligence/ActiveProperties` | Fetch active properties (New, In Progress) | `pageSize`, `fromPage`, `status`, `searchText`, `SortField`, `SortDirection` |
| GET | `/Onesite/DueDiligence/CompletedProperties` | Fetch completed properties (Completed, Canceled) | `pageSize`, `fromPage`, `searchText`, `SortField`, `SortDirection` |

**Pagination**: `pageSize=10`, increment `fromPage` starting from 1  
**Status Codes**: "NE" (New), "IP" (In Progress), "CO" (Completed), "CA" (Canceled)  
**Search**: `searchType=PropertyName` (hard-coded in iOS)

### Inspection Type Endpoints
| Method | Endpoint | Purpose |
|--------|----------|---------|
| GET | `/Onesite/DueDiligence/InspectionTypes` | Fetch available inspection types (Unit, Common Area) |
| GET | `/Onesite/DueDiligence/CommonAreaTypes` | Fetch common area sub-types (Inside, Outside) |

### Building/Location Endpoints
| Method | Endpoint | Purpose |
|--------|----------|---------|
| GET | `/Onesite/DueDiligence/Property/{propertyId}/Buildings` | Fetch building list for property |
| POST | `/Onesite/DueDiligence/Property/{propertyId}/Building` | Add new building to property |

### Inspection Creation Endpoints
| Method | Endpoint | Purpose | Request Body |
|--------|----------|---------|--------------|
| POST | `/Onesite/DueDiligence/Property/Building/UnitInspection` | Create unit inspection | `{ propertyId, buildingId, unitNumber, isOccupied }` |
| POST | `/Onesite/DueDiligence/Property/{propertyId}/CommonAreaInsideInspection` | Create common area (inside) inspection | `{ propertyId, commonAreaName }` |
| POST | `/Onesite/DueDiligence/Property/{propertyId}/CommonAreaOutsideInspection` | Create common area (outside) inspection | `{ propertyId, commonAreaName }` |

**Response**: `{ resultId: string, errors: [] }`

### Inspection Detail Endpoints
| Method | Endpoint | Purpose |
|--------|----------|---------|
| GET | `/Onesite/DueDiligence/Inspection/{inspectionId}/Detail` | Fetch inspection detail (locations, items, responses) |
| GET | `/Onesite/DueDiligence/InspectionLocationNames/{inspectionId}` | Fetch location names for dropdown |
| GET | `/Onesite/DueDiligence/InspectionItemNames/{inspectionId}` | Fetch item names for dropdown |
| GET | `/Onesite/DueDiligence/ServiceItem/{serviceItemId}/ServiceIssues` | Fetch service issues for item |

### Inspection Update Endpoints
| Method | Endpoint | Purpose | Request Body |
|--------|----------|---------|--------------|
| POST | `/Onesite/DueDiligence/Inspection/{inspectionId}/Location` | Add/update location | `{ inspectionId, locationName, inspectionItems: [] }` |
| POST | `/Onesite/DueDiligence/Inspection/{inspectionId}/Location/{locationId}/Item` | Add/update item | `{ inspectionId, inspectionItems: [{ ...itemFields }] }` |
| PUT | `/Onesite/DueDiligence/Inspection/{inspectionId}/Reopen` | Reopen completed inspection | N/A |

### Image Management Endpoints
| Method | Endpoint | Purpose | Request Body |
|--------|----------|---------|--------------|
| POST | `/Onesite/DueDiligence/Inspection/ChecklistImage/{pmeId}/{checklistItemId}` | Upload image | Multipart form data with image |
| DELETE | `/Onesite/DueDiligence/Inspection/DeleteChecklistImage` | Delete image | `{ inspectionImageId, inspectionItemId }` |

---

## Key Business Rules

### 1. Inspection Type Constraints (iOS Fixed Types)
- **Unit Inspection**: Requires Building selection + Unit Number
- **Common Area Inside Inspection**: Requires Common Area description
- **Common Area Outside Inspection**: Requires Common Area description

**iOS Pattern**: Hard-coded to 3 inspection types (Unit, Common Inside, Common Outside). This aligns with the legacy DD API design.

### 2. Photo Limits
- Maximum **10 photos per item**
- Validation: iOS blocks additional photo selection when limit reached
- Error message: "Maximum limit of 10 media reached. Further selections are not allowed."

### 3. Issue & Quantity Pattern
- Each item can have:
  - **Service Issue** (dropdown from `/ServiceItem/{serviceItemId}/ServiceIssues`)
  - **Quantity** (integer, e.g., "3 broken sinks")
  - **Notes** (text)
- Special case: "Other" issue allows custom issue name entry

### 4. Service Request Generation (Not Implemented in iOS Yet)
- `DueDiligenceInspectionResponse` has `serviceRequestRequired` flag
- Intent: If response has `serviceRequestRequired=true`, generate SR on inspection completion
- **Note**: SR generation flow not observed in iOS codebase (may be desktop-only)

### 5. isOccupied Flag
- Unit inspections have `isOccupied` boolean
- Default: `true` (iOS hard-coded)
- Used for reporting/filtering (informational, no behavior change)

### 6. Pagination Behavior
- Default page size: 10 properties
- `fromPage` starts at 1, increments on scroll
- iOS uses `isEnd` flag to stop fetching when `totalCount` reached

### 7. Property Status Lifecycle
```
New (NE) → In Progress (IP) → Completed (CO)
                           └→ Canceled (CA)

Completed → Reopen → In Progress
```

---

## UI Patterns

### Navigation Hierarchy
```
Due Diligence Tab
    └─ Property List (Active | Completed)
        └─ Inspection List
            └─ Perform Inspection (Checklist)
                └─ Item Detail
                    ├─ Issue & Quantity Modal
                    └─ Photo Viewer
```

### Screen Components

#### Property List Screen
- Segmented control: Active | Completed
- Status filter button (for Active tab): New | In Progress
- Search bar (property name)
- Table view with property cards
- Pull-to-refresh
- Infinite scroll (pagination)

#### Inspection List Screen
- Property name in header
- "+ New Inspection" button
- Table view with inspection cards
- Status badges (In Progress, Completed)
- Image count indicators

#### New Inspection Screen
- Form fields:
  - Inspection Type (dropdown)
  - [If Unit] Location (dropdown)
  - [If Unit] Unit Number (text input)
  - [If Common Area] Common Area Type (dropdown: Inside/Outside)
  - [If Common Area] Description (text input)
- Cancel button
- Create Inspection button (validates required fields)

#### Perform Inspection Screen
- Inspection header (number, checklist name)
- Expandable location sections
- Item list under each location
- Item cards show: name, response badge, image count, issue/quantity summary

#### Item Detail Screen
- Item name (header)
- Location name (sub-header)
- "Add Issue & Quantity" button
- Issue & Quantity display (if set): "Issue Name - Quantity"
- "Add Photo" button
- Photo collection view (horizontal scroll)
- "Upload More" button (if photos < 10)

---

## Technical Implementation Notes

### API Pattern
- Base URL: `{server_URL}/Onesite/DueDiligence/...`
- Authentication: Bearer token (RPServices handles auth)
- Response format: JSON
- Error handling: `errors` array in response body

### Networking Layer
- Uses `RPRequest` / `RPRequestOperation` (RealPage SDK)
- Success/failure closures
- JSON decoding with `Codable`

### State Management
- View controllers hold state locally
- No centralized state management (Redux, etc.)
- Page state (`fromPage`, `isEnd`, `isLoading`) managed per view controller

### Photo Management
- `PhotoSelectorController`: Presents camera/photo library picker
- `PhotosCollectionView`: Displays photos in grid
- `MediaDDInspection` struct: Tracks UUID, image, URL, upload status
- Upload: `DDUploadImageRequest` encodes image as multipart form data

### Validation
- Form validation on "Create Inspection" tap
- Required fields: Inspection Type, Building (if unit), Unit Number (if unit), Common Area Type + Description (if common area)
- Error messages displayed in red label above form

---

## Feature Gaps vs. Desktop/Web (By Design)

Based on comparison with Angular Due Diligence module. **Note**: These are intentional design decisions following iOS pattern, not missing functionality.

### 1. No "DD Site" Creation Flow ✅ **Decision: Desktop-only**
- **Desktop**: User creates "DD Site" (prospective property) first, then adds inspections
- **iOS**: User selects existing property from list (assumes DD properties pre-exist)
- **RN Phase 1**: Follow iOS pattern - desktop-only property creation
- **Workflow**: Property management (create, map to OneSite property, complete site) remains desktop responsibility

### 2. No SR Generation from Failed Items ✅ **Decision: Desktop-only**
- **Desktop**: "Accept Site" action prompts SR creation for all failed items
- **iOS**: No SR generation flow
- **RN Phase 1**: Follow iOS pattern - desktop-only SR generation
- **Workflow**: Mobile captures inspection data; desktop reviews and approves SR creation in bulk

### 3. No Property Completion Flow ✅ **Decision: Desktop-only**
- **Desktop**: "Complete Property" marks entire DD site as done (site-level action)
- **iOS**: Individual inspections marked complete (inspection-level action)
- **RN Phase 1**: Follow iOS pattern - inspection-level completion only
- **Workflow**: Desktop marks site as complete after reviewing all inspections

### 4. No Mapping to OneSite Property ✅ **Decision: Desktop-only**
- **Desktop**: Maps DD site to active OneSite property (for SR generation context)
- **iOS**: No property mapping flow
- **RN Phase 1**: Follow iOS pattern - no property mapping in mobile
- **Workflow**: Desktop handles property mapping as part of site setup

### 5. Limited Inspection Types ✅ **Decision: Fixed 3 types for Phase 1**
- **Both iOS and Desktop Today**: Fixed 3 types (Unit, Common Inside, Common Outside)
- **Product Vision 2445168**: Wants "expand DD to all checklist types"
- **RN Phase 1**: Follow current pattern - fixed 3 types
- **Future Work**: Checklist expansion requires API changes (separate work item after Phase 1)

### 6. Offline Support ✅ **Decision: Required enhancement (not in iOS)**
- **iOS**: Online-only (fails if no connectivity)
- **Desktop**: Online-only (browser-based)
- **RN Phase 1**: **Offline-first architecture** (critical business requirement)
- **Competitive Advantage**: RN enables field work in areas with poor connectivity (basements, rural properties)

---

## React Native Migration Considerations

### High Priority (Core Parity)
1. ✅ Property list with pagination, status filtering, search
2. ✅ Inspection list for property
3. ✅ Create new inspection (Unit or Common Area)
4. ✅ Perform inspection checklist (locations → items)
5. ✅ Item detail with issue/quantity/notes/photos
6. ✅ Photo upload/delete (max 10)
7. ✅ Inspection status lifecycle (New → In Progress → Completed)
8. ✅ Reopen completed inspection
9. ✅ **Offline support for inspection checklist** (required enhancement over iOS)
10. ✅ **Offline photo capture and sync** (required enhancement over iOS)

### Medium Priority (Enhanced Functionality)
- Bulk photo upload progress indicator
- Photo compression before upload
- Draft save on interruption (e.g., phone call)

### Low Priority (Future Enhancements from 2445168)
- Expand inspection types beyond fixed 3 (requires API changes - **out of scope for Phase 1**)
- SR generation from failed items (**intentionally desktop-only, not implemented in RN**)
- Property creation from mobile (**intentionally desktop-only, not implemented in RN**)
- CSV import buildings/units (**desktop-only**)

---

## API Compatibility Notes

The iOS app calls the **same Facilities Inspection API** that the Angular web app uses:
- Base path: `/Onesite/DueDiligence/...`
- Controller: `DueDiligenceController.cs`
- Service: `DueDiligenceService.cs`
- Repository: `DueDiligenceRepository.cs` (stored procedures: `RPF_*`)

**React Native app should also call these endpoints directly** (no mobile-specific proxy needed for DD).

---

## Validation Criteria for React Native Parity

### Functional Parity Checklist
| Feature | iOS (Legacy) | RN (Target) | Notes |
|---------|--------------|-------------|-------|
| View active properties (paginated) | ✅ | ⬜ | pageSize=10, fromPage increment |
| View completed properties | ✅ | ⬜ | |
| Search properties by name | ✅ | ⬜ | |
| Filter properties by status | ✅ | ⬜ | New, In Progress, Completed, Canceled |
| Create unit inspection | ✅ | ⬜ | Requires building + unit number |
| Create common area inspection (inside) | ✅ | ⬜ | Requires description |
| Create common area inspection (outside) | ✅ | ⬜ | Requires description |
| View inspection checklist (locations + items) | ✅ | ⬜ | Hierarchical display |
| Add issue & quantity to item | ✅ | ⬜ | Dropdown from service issues |
| Add notes to item | ✅ | ⬜ | |
| Upload photos (camera or library) | ✅ | ⬜ | Max 10 per item |
| Delete photos | ✅ | ⬜ | |
| View photos full-screen | ✅ | ⬜ | |
| Mark inspection complete | ✅ | ⬜ | Status transition |
| Reopen completed inspection | ✅ | ⬜ | |
| Display isOccupied flag (unit inspections) | ✅ | ⬜ | Informational only |
| Display image count per item | ✅ | ⬜ | |
| Display repair/replace cost (if available) | ✅ | ⬜ | iOS shows but doesn't edit |

### Non-Functional Requirements
- **Performance**: Property list loads in < 2 seconds (10 properties)
- **Photo Upload**: Shows progress indicator, handles network failures with retry
- **Offline Support**: **REQUIRED** - Save inspection changes locally if offline, sync when back online (critical enhancement over iOS)
- **Accessibility**: Screen reader support for all controls
- **Cross-Platform**: Identical functionality on iOS and Android

---

## Known Issues / Edge Cases

### 1. Building Creation from Inspection Screen
- iOS allows adding new building on-the-fly if not in list
- API: `POST /DueDiligence/Property/{propertyId}/Building`
- RN should implement same flow (avoid forcing user back to desktop)

### 2. "Other" Issue Handling
- When user selects "Other" issue, iOS shows text input for custom issue name
- RN should replicate this UX pattern

### 3. Photo Upload Failures
- iOS doesn't show clear retry mechanism for failed uploads
- RN should improve: show upload status per photo, allow retry

### 4. Inspection Number Format
- iOS displays inspection number (e.g., "12345") but doesn't show generation logic
- API returns `inspectionNumber` in response; RN should display prominently

### 5. isOccupied Hard-Coded Default
- iOS hard-codes `isOccupied=true` when creating unit inspections
- RN should either:
  - Keep default true (match iOS)
  - Add checkbox to let user set (enhancement)

---

## Success Metrics for RN Implementation

### Phase 1: Core Parity with Offline Support (MVP)
- ✅ All checklist items above marked complete
- 50 unit inspections completed via RN app in SAT environment (25 online, 25 offline)
- 20 common area inspections completed via RN app in SAT (10 online, 10 offline)
- Offline support: 90% of offline inspections sync successfully when back online
- Photo upload success rate: > 95%
- Zero critical bugs (app crashes, data loss)

### Phase 2: Enhanced Functionality
- User satisfaction: > 4.0/5.0 rating from pilot users
- Offline usage: 50%+ of inspections start in offline mode
- Sync success rate: > 98% for all offline data

---

## Design Decisions (Resolved)

### ✅ **Decision 1: Property Creation**
**Question**: Should RN allow creating new DD properties, or continue desktop-only pattern?  
**Decision**: **Desktop-only** (follow iOS pattern)  
**Rationale**: 
- iOS app does not support property creation; users must create properties via desktop/web first
- Product Vision 2445168 mentions "add a new Site from Mobile" but this is future enhancement, not Phase 1 requirement
- Phase 1 focuses on inspection parity, not property management expansion

---

### ✅ **Decision 2: SR Generation from Failed Items**
**Question**: Should RN implement SR generation from failed items, or leave as desktop-only?  
**Decision**: **Desktop-only** (follow iOS pattern)  
**Rationale**:
- iOS app does not generate service requests; this is desktop "Accept Site" workflow
- Mobile captures inspection data (issues, quantities, photos); desktop reviews and generates SRs in bulk
- Separates data collection (mobile) from business decision (desktop approval)

---

### ✅ **Decision 3: Inspection Type Expansion**
**Question**: Should RN prepare for "all checklist types" now, or stick with fixed 3 types?  
**Decision**: **Fixed 3 types** (follow iOS pattern)  
**Rationale**:
- iOS and desktop both support only 3 fixed types today: Unit Inspection, Common Area Inside, Common Area Outside
- Product Vision 2445168 wants "expand DD to all checklist types" but this requires API changes (new stored procedures, controller methods)
- Phase 1 achieves parity with existing functionality; checklist expansion is separate work item

---

### ✅ **Decision 4: isOccupied User Input**
**Question**: Should RN add checkbox for isOccupied, or keep hard-coded default?  
**Decision**: **Hard-coded `true`** (follow iOS pattern)  
**Rationale**:
- iOS hard-codes `isOccupied=true` when creating unit inspections
- Field is informational (used for reporting), doesn't affect workflow
- Simplifies inspection creation UX (one less field to complete)
- If future requirement emerges for user input, can add checkbox in Phase 2

---

### ✅ **Decision 5: Offline Support**
**Question**: Offline-first or online-only?  
**Decision**: **Offline-first** (enhancement over iOS pattern)  
**Rationale**:
- iOS is online-only, but technicians frequently work in areas with poor connectivity (basements, parking garages, rural properties)
- Offline support is **critical business requirement** for React Native to be viable replacement for iOS
- Modern mobile apps (2026) are expected to have offline capabilities
- Architecture: Local SQLite/Realm for inspection data, queue photo uploads, sync when connected

**Offline Scope for Phase 1**:
- ✅ View cached property list (read-only, refreshes when online)
- ✅ Create new inspections offline (queued for API sync)
- ✅ Perform inspection checklist offline (save locally)
- ✅ Add issue/quantity/notes offline (save locally)
- ✅ Capture photos offline (save to device storage)
- ✅ Auto-sync when back online (with conflict resolution)
- ✅ Manual sync button (user-initiated)
- ✅ Visual indicator: Online vs Offline mode
- ✅ Visual indicator: Pending sync items count

---

## Next Steps

### For React Native Implementation
1. **API Contract Validation**: Test all DD endpoints in SAT environment with Postman/Insomnia
2. **UI Mockups**: Design RN screens matching iOS UX patterns (or improve where iOS has gaps)
3. **Data Models**: Define TypeScript interfaces for DD models (mirror Swift structs)
4. **Redux/State Management**: Design state slices for properties, inspections, photos
5. **Offline Support Design**: Determine sync strategy (if offline support is in scope)
6. **Photo Upload**: Implement multipart upload with progress, retry, and compression
7. **Navigation**: Define RN navigation stack (React Navigation or equivalent)

### For Feature 2445168 (Due Diligence Restructure)
- **Desktop Requirements**: See `new-desktop-due-diligence-requirements.md`
- **Mobile Requirements**: This document serves as baseline; expanded checklist types require API + mobile changes
- **Dependency**: Mobile RN parity must complete before mobile DD expansion (can't expand what doesn't exist yet in RN)

---

*Document created: 2026-03-04*  
*Source: Facilities-ios repository (master branch, commit 3495e8ae2)*  
*Related Work Item: [2445168 - [MM] Due Diligence Restructure](https://tfs.realpage.com/tfs/Realpage/SpendAndAccounting/_workitems/edit/2445168)*  
*See also: `new-desktop-due-diligence-requirements.md` (desktop/web-specific requirements)*
