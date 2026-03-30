# Desktop/Web Due Diligence Requirements
**Extracted from Feature 2445168 — [MM] Due Diligence Restructure**

*This document contains ONLY requirements specific to desktop/web (Angular) implementation, separated from mobile-dependent scope.*

---

## Overview
The current Angular Due Diligence module provides property inspection management for prospective property acquisitions. These enhancements focus on desktop/web user workflows that do not depend on mobile application features.

---

## Current State (Baseline)
- **Desktop/Web Module**: `repos/facilities/src/app/modules/due-diligence/*`
  - Dashboard with active/completed sites
  - Inspections list view
  - Inspection checklist screen with item-level response capture
- **Current DD Creation Flow**:
  1. Create DD Site (prospective property)
  2. Add Building(s)
  3. Add Unit Inspections
  4. Add Common Area Inspections (Inside/Outside)
  5. Map DD site to active OneSite property
  6. Generate Service Requests from failed inspection items
- **Current Limitations**:
  - DD inspections limited to 3 standard types: Unit, Common Inside, Common Outside
  - Fixed response set (no dynamic response options based on checklist type)
  - Manual building/unit/common area creation (no bulk import)
  - No photo/comment requirements enforcement from checklist templates
  - No export/conversion to OneSite site structure

---

## Desktop/Web-Specific Requirements

### 1. File Import (CSV) for Building/Unit/Common Area Setup
**Priority**: High  
**Complexity**: Medium

#### Functional Requirements
- **FR-1.1**: System shall accept CSV file upload to bulk-create buildings, units, apartments, and common areas for a DD site
- **FR-1.2**: CSV template shall include columns:
  - Building (all other columns blank when defining building row)
  - Apartment (optional — only if property has apartments enabled)
  - Unit (requires parent Building or Apartment)
  - Common Area (requires parent Building)
- **FR-1.3**: System shall validate CSV structure and data before processing:
  - Column headers match expected format
  - Parent references exist (e.g., Unit references valid Building)
  - Required fields populated per row type
- **FR-1.4**: System shall report import results:
  - Count of buildings created
  - Count of apartments created (if applicable)
  - Count of units created
  - Count of common areas created
  - List of errors/warnings with row numbers
- **FR-1.5**: System shall roll back entire import on critical error (e.g., duplicate building name, invalid parent reference)

#### Technical Considerations
- **Client-side parse + batch API calls** (simpler, more round-trips) vs **Server-side bulk endpoint** (faster, better error handling)
- Reuse existing API endpoints: `POST DueDiligence/Property/{propertyId}/Building`, `POST DueDiligence/Property/{propertyId}/Unit`, etc.
- Consider rate limiting / progress indicator for large imports (100+ units)

#### Acceptance Criteria
- **AC-1.1**: User can download CSV template from DD site screen
- **AC-1.2**: User can upload CSV file via DD site screen
- **AC-1.3**: System displays validation errors with row/column references if CSV is malformed
- **AC-1.4**: Successfully processed CSV creates all buildings/units/common areas visible in DD site structure
- **AC-1.5**: User can retry import after correcting CSV errors without duplicate creation

#### Out of Scope (Phase 1)
- AI-based rent roll parsing (mentioned in Product Vision, not included in desktop-only scope)
- Export to Excel/CSV of existing DD site structure

---

### 2. Expand DD to All Checklist Types (Desktop UI Components)
**Priority**: High  
**Complexity**: High  
**Dependencies**: API changes to support template selection, inspection template infrastructure

#### Functional Requirements
- **FR-2.1**: DD inspection creation screens shall include:
  - **Checklist Type selector** (dropdown sourced from `InspectionsController` template types)
  - **Checklist selector** (dropdown sourced from `InspectionsController` template list for chosen type)
- **FR-2.2**: System shall replace fixed DD response set (Unit/Common Inside/Common Outside) with dynamic response set per selected checklist
- **FR-2.3**: Inspection checklist screen shall render:
  - Response options matching selected checklist template
  - Photo requirement indicator per item (if template specifies photo required)
  - Comment requirement indicator per item (if template specifies comment required)
- **FR-2.4**: System shall enforce photo/comment requirements during inspection completion:
  - Block "Complete Inspection" if required photos missing
  - Block "Complete Inspection" if required comments missing
- **FR-2.5**: System shall display checklist item failure criteria (if defined by template) to guide user response selection
- **FR-2.6**: System shall allow ad-hoc addition of items/tasks during DD inspection (assuming Inspection Restructure completed)

#### Technical Considerations
- **API Model Changes**: DD inspection models must extend to carry template identifiers, response sets, requirement flags
- **UI Component Refactor**: Reuse existing inspection checklist rendering logic where possible; extract DD-specific orchestration
- **Backward Compatibility**: Existing DD inspections with legacy response sets must continue to render correctly

#### Acceptance Criteria
- **AC-2.1**: User creating new DD inspection can select Checklist Type from dropdown
- **AC-2.2**: User selecting Checklist Type populates Checklist dropdown with available checklists for that type
- **AC-2.3**: User completing DD inspection sees response options matching selected checklist (not fixed DD responses)
- **AC-2.4**: User attempting to complete inspection without required photo sees validation error
- **AC-2.5**: User attempting to complete inspection without required comment sees validation error
- **AC-2.6**: Existing DD inspections (pre-change) continue to display and function correctly

#### Open Questions
- Should "all checklist types" include guardrails (allowlist, search/filter) for usability, or truly any inspection template?
- Where does checklist template selection metadata live (company-level C database vs property-level P database)?

---

### 3. Accept Site → Create SRs for Failed Items (Desktop UI Flow)
**Priority**: Medium  
**Complexity**: Medium  
**Dependencies**: Expanded checklist types (FR-2.x)

#### Functional Requirements
- **FR-3.1**: "Accept Site" action shall allow user to convert failed inspection items into Service Requests
- **FR-3.2**: System shall differentiate SR creation flow based on checklist type:
  - **Inspection-style checklists** (Category/Item pre-populated): Prompt only for Issue selection
  - **Non-inspection checklists** (no Category/Item mapping): Prompt for Category, Item, AND Issue selection
- **FR-3.3**: System shall handle item quantity during SR creation:
  - If failed item has Quantity > 1, prompt user:
    - "Create 1 SR with total quantity" OR
    - "Create N SRs (one per unit)"
- **FR-3.4**: System shall maintain one-time action constraints:
  - User cannot re-run "Create SRs for all failed items" after completion
  - System displays which items already have SRs generated (prevent duplicates)
- **FR-3.5**: System shall allow selective SR creation:
  - User can choose which failed items to convert (not forced to create SRs for all)

#### Technical Considerations
- Reuse existing `POST DueDiligence/Property/{propertyId}/ServiceRequests` API
- API already calls `AddServiceRequestsForInspections` + `CreateUnitMappingXml`
- Need to extend API to return Category/Item suggestions if missing from checklist item metadata

#### Acceptance Criteria
- **AC-3.1**: User accepting DD site is prompted to create SRs for failed items
- **AC-3.2**: User selecting "Create SRs" for inspection-style checklist items is prompted only for Issue (Category/Item auto-populated)
- **AC-3.3**: User selecting "Create SRs" for non-inspection checklist items is prompted for Category, Item, and Issue
- **AC-3.4**: User entering Quantity = 3 for failed item is prompted for SR creation strategy (1 SR or 3 SRs)
- **AC-3.5**: User completing SR creation sees confirmation with SR IDs generated
- **AC-3.6**: User cannot re-trigger "Create SRs" for items already converted

---

### 4. Desktop-Specific UX Refinements
**Priority**: Low  
**Complexity**: Low

#### Functional Requirements
- **FR-4.1**: Add "Unit Occupied" field to DD unit inspection creation (informational only, no behavior change)
- **FR-4.2**: Display DD site completion status prominently on dashboard (e.g., "14 of 100 inspections complete")
- **FR-4.3**: Allow filtering/sorting of DD inspection list by status (In Progress, Complete, Failed Items)

#### Acceptance Criteria
- **AC-4.1**: User sees "Unit Occupied" checkbox when adding unit inspection
- **AC-4.2**: DD dashboard displays progress bar or percentage for site inspection completion
- **AC-4.3**: User can filter inspection list to show only incomplete inspections

---

## Explicitly Out of Scope (Desktop/Web)
The following items from the original Product Vision are NOT included in desktop-only requirements:

### Mobile-Dependent Features
- Add "New Site" from mobile (mobile-specific implementation)
- Lidar/Tracker (iPhone Pro only, mobile-specific)
- Mobile inspection walkthrough enhancements

### Future Integrations (Deferred)
- **AI Rent Roll Parsing**: Mentioned in Product Vision but not scoped for Phase 1
- **Export to OneSite Site (DataHub)**: "Convert DD into OS site" — requires separate integration design
- **Source 7 Integration**: Asset information, manuals, parts lists, warranty data
- **Asset Management Integration**: Access Asset Management actions from within DD inspections
- **Building-Only Inspections**: New object type for building-level inspections (no units/common areas)
- **Multi-Tech Coordination View**: "Which inspections haven't been done yet, which have, which are in progress" across multiple technicians (Winn Residential use case)

### Infrastructure Decisions (Not Requirements)
- Company-level (C Database) vs Property-level (P Database) template storage — this is an architectural decision, not a desktop-specific requirement

---

## Technical Architecture Notes

### API Layer
- Due Diligence endpoints: `repos/FacilitiesAPI/facilities-inspection-api/Facilities.Inspection.Api/Controllers/DueDiligenceController.cs`
- Inspection Template endpoints: `repos/FacilitiesAPI/facilities-inspection-api/Facilities.Inspection.Api/Controllers/InspectionsController.cs`
- Business logic: `DueDiligenceService.cs`, repository: `DueDiligenceRepository.cs`
- Stored procedures: `RPF_*` procedures (OneSite database, not in this workspace)

### Web Layer
- Angular module: `repos/facilities/src/app/modules/due-diligence/*`
- Shared components: `repos/facilities/src/app/shared/components/*due-diligence*`
- Key components:
  - `DueDiligenceComponent` (dashboard)
  - `InspectionsListModule` (inspection list)
  - `InspectionChecklistComponent` (checklist screen)

### Feature Flags
- TBD: LaunchDarkly flag for expanded checklist types (desktop rollout control)

---

## Risk Assessment

| Risk | Severity | Mitigation |
|------|----------|------------|
| CSV import with malformed data creates partial DD site | High | Implement transaction rollback; validate entire CSV before processing |
| Expanded checklist types break existing DD inspections | High | Maintain backward compatibility; regression test legacy DD workflows |
| User selects invalid checklist for DD context (e.g., Work Order checklist) | Medium | Implement allowlist or type-based filtering for DD-appropriate checklists |
| Performance degradation on CSV import of 1000+ units | Medium | Implement server-side batch processing; progress indicator; timeout handling |
| SR creation from failed items duplicates existing SRs | Medium | API-side duplicate detection; UI display of already-generated SRs |

---

## Validation Strategy

### SAT (System Acceptance Testing) Criteria
1. **CSV Import**:
   - Import 100-unit CSV → verify all buildings/units/common areas created
   - Import malformed CSV → verify detailed error report with row numbers
   - Import CSV with duplicate building name → verify rollback, no partial creation
2. **Expanded Checklist Types**:
   - Create DD inspection with non-standard checklist type → verify response options render correctly
   - Complete DD inspection missing required photo → verify validation error blocks completion
   - Load existing DD inspection (pre-change) → verify legacy response set displays correctly
3. **SR Creation**:
   - Accept DD site with 5 failed items → verify SR creation prompt
   - Select "Create SRs" for inspection-style checklist → verify only Issue prompt (Category/Item auto-filled)
   - Select "Create SRs" for non-inspection checklist → verify Category/Item/Issue prompts
   - Failed item with Quantity = 3 → verify SR quantity strategy prompt

### Regression Testing
- Ensure all existing DD workflows continue functioning:
  - Create DD site → Add building → Add unit inspection → Complete → Accept → Generate SRs
  - Update DD inspection notes
  - Update DD property status
  - Complete DD property

---

## Open Questions (Need Answers Before Implementation)

1. **CSV Import Architecture**: Client-side parse + batch API calls vs server-side bulk endpoint?
   - Recommendation: Server-side bulk endpoint for better error handling and performance
2. **Checklist Type Filtering**: Should DD allow "any inspection template" or enforce an allowlist/guardrails?
   - Recommendation: Allowlist based on checklist metadata flag (e.g., `IsDDEligible`)
3. **Company-Level Templates**: Should DD-eligible checklists live in C database (company-level) or P database (property-level)?
   - Recommendation: C database for company-wide DD standardization, but property admins can extend with property-specific checklists
4. **SR Creation Quantity**: How does current DD handle Quantity > 1 when generating SRs?
   - **Action**: Test existing DD in SAT to document current behavior before designing new flow
5. **Feature Flag Strategy**: Should CSV import and expanded checklist types roll out together or independently?
   - Recommendation: Independent flags (`facilities-dd-csv-import`, `facilities-dd-expanded-checklists`)

---

## Success Metrics

### Phase 1 Goals (Desktop/Web Only)
- **Efficiency**: Reduce DD site setup time by 50% (CSV import vs manual entry for 100-unit property)
- **Flexibility**: Support 10+ checklist types in DD (vs current 3 fixed types)
- **Accuracy**: < 5% SR creation errors from failed DD items (Category/Item/Issue mapping)
- **Adoption**: 50% of DD sites use CSV import within 90 days post-launch (SAT → Prod)

---

## Next Steps
1. **Phase 1 Scope Approval**: Review this document with Product Owner (Josh Kenaley) and confirm prioritization
2. **API Design**: Define contract for CSV import endpoint + expanded checklist type models
3. **SQL Changes**: Coordinate with OneSite DB team for stored procedure updates (RPF_* procedures)
4. **UI Prototype**: Mock up CSV import screen + expanded checklist selection UX
5. **Implementation Plan**: Break down into User Stories (estimate 2-3 sprints for Phase 1)

---

*Document created: 2026-03-04*  
*Related Work Item: [2445168 - [MM] Due Diligence Restructure](https://tfs.realpage.com/tfs/Realpage/SpendAndAccounting/_workitems/edit/2445168)*  
*See also: `mobile-due-diligence-documentation.md` (baseline requirements from legacy iOS app)*
