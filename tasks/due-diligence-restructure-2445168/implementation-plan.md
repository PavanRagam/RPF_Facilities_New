# Implementation Plan — 2445168 — [MM] Due Diligence Restructure

## Goal
Deliver an increment of “Due Diligence Restructure” grounded in the existing Due Diligence implementation (Inspection API + Facilities web module), while safely expanding capability based on agreed scope (Phase 1).

Near-term prerequisite: refine requirements (the feature work item’s structured narrative fields are currently TBD). If you want, we can also update the on-prem Azure DevOps/TFS work item fields, but that is a write operation and requires explicit approval.

## Context / What Exists Today

### Web (Angular)
- Due Diligence module already exists (dashboard, active/completed sites, inspections list, checklist screen).
  - `repos/facilities/src/app/modules/due-diligence/*`
  - Shared DD components: `repos/facilities/src/app/shared/components/*due-diligence*`
- Current DD creation flows on web:
  - Create “DD Site” (prospective property)
  - Add Building, add Unit inspection, add Common Area (Inside/Outside) inspections
  - Map DD site to an active OneSite property, then generate SRs from failed items

### API (Facilities Inspection API)
- Dedicated controller/service/repository already exist:
  - `repos/FacilitiesAPI/facilities-inspection-api/Facilities.Inspection.Api/Controllers/DueDiligenceController.cs`
  - `repos/FacilitiesAPI/facilities-inspection-api/Facilities.Inspection.Service/DueDiligenceService.cs`
  - `repos/FacilitiesAPI/facilities-inspection-api/Facilities.Inspection.Repository/DueDiligenceRepository.cs`
- The API already supports:
  - Property (DD site) create/update + status transitions
  - Building add
  - Unit inspection add
  - Common Area Inside / Outside inspection add
  - Inspection list + inspection checklist retrieval
  - Updating inspection notes + checklist item fields
  - Generating Service Requests from failed DD inspections:
    - `POST DueDiligence/Property/{propertyId}/ServiceRequests` → `AddServiceRequestsForInspections(...)`
- Backing persistence is stored-proc based (`RPF_*` procedures called from `DueDiligenceRepository`). The actual SQL is not in this workspace, so DB changes will require coordinating with the OneSite / DB setup repo.

### Inspection Templates (Non-DD)
- The Inspection API already has endpoints for inspection template types + template lists + template details:
  - `repos/FacilitiesAPI/facilities-inspection-api/Facilities.Inspection.Api/Controllers/InspectionsController.cs`
- This is the most likely source for “expand DD to all checklist types”, but the DD API/web currently uses DD-specific checklist shapes.

## Proposed Delivery Slices (Phase 0 → pick Phase 1)
The feature’s “Product Vision” mixes multiple initiatives. To avoid a long, risky big-bang, propose slicing into phases.

### Phase 0: Requirements refinement (documentation)
- Convert Product Vision into:
  - background
  - objectives
  - key results
  - assumptions
- Capture explicit in-scope / out-of-scope decisions for Phase 1.

### Phase 1 (Recommended): “DD supports selecting a checklist type + checklist”
- Add checklist type + checklist selection to DD inspection creation flows
- Target scope for “all checklist types”: any inspection template available via the Inspection Template endpoints
- Make DD checklist UI + response handling compatible with the chosen template (including photo/comment requirements if that data exists in the template model)

### Phase 2: “Accept Site → create SRs for failed items” UX refinements
- Re-use existing SR creation API (`AddServiceRequestsForInspections`) but update web UX to:
  - prompt for category/item/issue when missing
  - handle quantities consistently (including multi-qty failures)
  - ensure “one-time action” constraints are enforced and visible

### Phase 3: “CSV import buildings/units/common areas”
- Implement CSV template + import UI
- Decide between:
  - Client-side parse + call existing endpoints (simpler, more round-trips)
  - New bulk API endpoint (faster, better error reporting, more server work)

### Explicitly out-of-scope (until separately approved)
- “AI read a rent roll”
- Lidar/tracker/floorplan mapping
- Source 7 integrations/manuals/parts lists
- “Convert DD into OS site (DataHub)”

## Steps

### 1) Phase 0: refine requirements + acceptance criteria
- Break down the “Product Vision” blob into crisp, testable requirements.
- Define success metrics that can be validated in SAT.
- (Optional, requires explicit approval) write the refined narrative back into work item 2445168 fields in on-prem TFS.

### 2) API: extend DD to support additional checklist types
Depending on the chosen approach:

**Option A (Incremental / lowest risk):**
- Keep DD endpoints but add template identifiers to new inspection creation.
- Update DD stored procedures to create and retrieve checklist content for the selected template.
- Update DD view models if needed to carry additional requirements (e.g., photo required, comment required).

**Option B (Strategic / larger refactor):**
- Re-use the core inspection template/checklist domain for DD checklist rendering.
- Reduce DD-specific checklist surface over time; keep DD-specific “site + mapping + SR generation” as the differentiator.

### 3) Web: update DD UI to support selection + rendering
- Update DD “Add Inspection” flows to include:
  - Checklist Type selector (from `InspectionsController` template types)
  - Checklist selector (from `InspectionsController` template list)
- Update checklist screen logic to:
  - handle response sets per template
  - enforce any photo/comment rules provided by the API

Primary areas:
- `repos/facilities/src/app/modules/due-diligence/*`
- `repos/facilities/src/app/shared/components/due-diligence-*`

### 4) Mobile (in Phase 1 scope)
- Implement DD site creation + DD inspections on RN mobile.
- Decide whether mobile should call the same Inspection API DD endpoints directly or via Mobile Inspection API proxy.
- Implement:
  - Create DD site
  - Add DD inspection(s) using the chosen template
  - Checklist completion flow compatibility

### 5) Tests + validation
- Extend existing API tests:
  - `repos/FacilitiesAPI/facilities-inspection-api/Tests/Facilities.Inspection.Api.Tests/DueDiligenceServiceTests.cs`
- Add/extend web unit tests where patterns exist (Angular specs already exist for DD components).

## Risks / Unknowns
- The work item’s structured fields (Background/Objectives/Key Results/Assumptions) are currently “TBD”, so Phase 1 must be explicitly chosen.
- The DD API is stored-proc backed; “expand to all checklist types” likely requires SQL changes not in this workspace.
- DD checklist shape differs from the core inspection checklist/template shape; bridging them is the main complexity.
- Mobile architecture decision (direct call vs proxy) impacts effort/scope.
- Permissions/righting: DD uses `8ddinspection`; mobile users may not currently have this right.
- Updating on-prem TFS work items is a write operation and must be explicitly approved before proceeding.

## Validation
- Web: user can create a DD site, choose a checklist type + checklist, complete an inspection, and see expected validation (including photo/comment requirements if enabled).
- API: new/updated endpoints return consistent models and do not break existing Unit/CommonArea Inside/CommonArea Outside DD flows.
- Regression: existing SR generation flow continues working for legacy DD inspections.

## Open Questions (Need Answers — do not assume)
1) On-prem ADO/TFS updates: do you want me to update work item 2445168’s narrative fields (Background/Objectives/Key Results/Assumptions) directly in on-prem TFS?
2) Mobile API path: should RN call `facilities-inspection-api` Due Diligence endpoints directly, or should we add proxy endpoints in `mobilefacilities-inspection-api`?
3) Template selection UX: since we’re targeting “any inspection template”, do we need guardrails (search/filter/allow-list) for usability, or truly everything?
4) Company-level configuration: where should the company-level config live (feature flags, DB config, template metadata), and who owns updates?

