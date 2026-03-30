# Domain Overview

## Application Narrative

The Facilities platform is a multi-tenant property maintenance management system built for residential property management companies (PMCs). It covers the full lifecycle of maintenance activity: residents report problems, office staff create and assign work orders, field technicians complete the work, parts are consumed from inventory, and results feed into financial charges and KPI dashboards.

Two client applications consume the platform:

- **Angular web app** (`facilities`) — used by office staff, property managers, and supervisors. Provides list views, search, detail editing, board views, calendars, dashboards, and reporting.
- **React Native mobile app** (`facilities-rn-mobile`) — used by field technicians. Operates offline-first via an initial snapshot + incremental delta sync, allowing technicians to work without reliable connectivity.

Data originates in the **OneSite** platform (MS SQL Server), is served through domain-specific .NET REST APIs, and is streamed to the mobile app in compressed NDJSON batches keyed by per-site timestamps.

---

## API Architecture

The backend is split into eight independently deployable .NET APIs, each scoped to a domain:

| API Project | Base Route | Domain |
|---|---|---|
| `facilities-servicerequest-api` | `/v1/ServiceRequests`, `/v1/MakeReadies`, `/v1/TurnRequests`, `/v1/ConsumptionLogs` | Work orders, make-ready, turn boards, utility consumption |
| `facilities-asset-api` | `/v1/Assets` | Physical property assets |
| `facilities-inspection-api` | `/v1/Inspections` | Inspection templates and inspection records |
| `facilities-inventory-api` | `/v1/Inventory` | Parts and supply catalog, on-hand quantities |
| `facilities-approval-api` | `/v1/Approval` | Resident charge approval workflow |
| `facilities-dashboard-api` | `/v1/Dashboards`, `/v1/Calendars` | KPI metrics, dashboard views, scheduling |
| `facilities-common-api` | `/v1/Technicians`, `/v1/Workgroups`, `/v1/Units`, `/v1/Apartments`, `/v1/Residents`, `/v1/Properties`, `/v1/Files`, `/v1/Barcodes`, `/v1/Settings`, `/v1/Notifications`, `/v1/Users`, `/v1/PMC` | Reference and shared data |
| `mobilefacilities-workorder-api` | `/v1/Workorders`, `/v1/MakeReadies`, `/v1/Assets`, `/v1/Inventories` | Mobile-specific delta-sync work order and setup data |
| `mobilefacilities-inspection-api` | `/v1/Inspection` | Mobile-specific inspection workflows |

Every API follows the **4-layer pattern**: `*.Api` (controllers) → `*.Service` (business logic) → `*.Repository` (stored procedure calls) → `*.Model` (DTOs).

---

## Domain Objects

### Service Request (Work Order)

> API: `facilities-servicerequest-api` · Resource: `/v1/ServiceRequests`

A **Service Request** is the core work order in the system. It represents a maintenance task — either reported by a resident, created by staff, or generated automatically from a recurring schedule.

**Lifecycle**: Created → Assigned to a technician or workgroup → In Progress → Completed (or On Hold / Cancelled).

**Key attributes**: priority, category (e.g., Plumbing, Electrical), assigned technician, scheduled date, completion date, unit, resident, time spent, notes.

**Related data on a Service Request**:
- `InventoryUsage` — parts consumed while completing the request.
- `Activity` — a timestamped audit trail of every status change, assignment, or note.
- Linked inspections (a request can spawn an inspection or result from one).

**Web views**: Active list (filterable by status, date, priority, category, building, unit), Completed list, detail/edit form, Excel export.  
**Mobile screens**: `ServiceRequestDetails`, `CreateServiceRequest`, `EditServiceRequest`, `CompleteServiceRequest`, `OnHoldServiceRequest`, `AddRelatedRequest`, `AddServiceRequestInspection`, `RecordTime`, `AddParts`.

---

### Make Ready

> API: `facilities-servicerequest-api` · Resource: `/v1/MakeReadies`

A **Make Ready** is the unit-turn workflow triggered after a resident vacates. When someone moves out, the property must clean, repair, and inspect the unit before the next resident moves in. A Make Ready groups all the tasks needed to complete that process for a single unit.

**Lifecycle**: Move-out confirmed → Make Ready created → Tasks assigned and worked → Inspection completed → Make Ready closed just before move-in.

**Key attributes**: unit, move-out date, expected move-in date, due date, start-on date, task list (each task has its own assignee and status), inspection number, service request number.

**Board view**: `MakeReadyBoard` — a Kanban-style view showing units organized by status across a property. Supports both unit view and task view. Office managers use this to track which units are ready to rent.

**Web views**: Active board, Completed list, detail, Excel export.  
**Mobile screens**: `MakeReadyDetails`, `MakeReadyList`, `MakeReadyNotes`, `CancelMakeReady`, `MRBulkAssignTask`.

**Custom Fields**: Make Readies support custom field definitions (the service injects `ICustomFieldsService`), allowing PMCs to capture property-specific data.

---

### Turn Request (Student Housing)

> API: `facilities-servicerequest-api` · Resource: `/v1/TurnRequests`  
> Right: `87viewturnboard`

A **Turn Request** is the student-housing equivalent of a Make Ready. Student properties turn units on semester schedules rather than individual move-out dates. The Turn Board organizes units by semester period.

**Key attributes**: semester (academic term), unit, active turn tasks, student move-out/move-in dates.

**Web module**: `turn-board` — a board view filtered by semester showing active and pending unit turns.

---

### Consumption Log

> API: `facilities-servicerequest-api` · Resource: `/v1/ConsumptionLogs`

A **Consumption Log** records utility or resource consumption at the property level (water, electricity, etc.). Office staff use this to monitor usage trends and identify anomalies.

**Web module**: `consumption-log` — searchable list with date range filtering and Excel export.

---

### Asset

> API: `facilities-asset-api` · Resource: `/v1/Assets`

An **Asset** is a tracked physical item belonging to the property — appliances (refrigerators, HVAC units, washers), infrastructure (water heaters, elevators), or equipment. Assets are associated with specific units or common areas.

**Key attributes**: asset type, description, serial number, model number, manufacturer, purchase date, warranty expiration, condition, color, assigned unit, GL account.

**Related data**:
- `Activity` — changes to the asset record over time.
- `ServiceHistory` — all service requests and work orders that referenced this asset.
- `Conditions` / `Colors` / `GLAccounts` — reference lists used when creating or editing assets.

**Web views**: Asset list with search/filter, detail form, service history tab, activity tab, Excel export. Supports bulk file import for large asset catalogs.  
**Mobile screens**: `AssetDetails`, `AssetNotes`, `AssetsList`, `CreateAsset`, `EditAsset`, `RetireAsset`.

---

### Inspection

> API: `facilities-inspection-api` · Resource: `/v1/Inspections`

An **Inspection** is a structured checklist-based assessment of a unit or area of the property. Inspections are used for move-in, move-out, routine, and ad-hoc property reviews.

**Template system**: Inspections are driven by templates. A **Template** defines the sections, checklist items, and allowed responses (pass/fail/N/A, rating, text, photo). Templates are versioned, typed, and can be scoped to a specific floor plan.

**Key concepts**:
- `InspectionTemplate` — the reusable definition (sections, items, response types).
- `InspectionTemplateType` — category of inspection (e.g., Move-In, Move-Out, Routine, Safety).
- `InspectionTemplateVersion` — historical version snapshots; a completed inspection is pinned to the version active at time of completion.
- `InspectionApartmentTemplate` — template variant configured for a specific apartment floor plan.
- `InspectionList` — paginated list of active or completed inspections.

**Web views**: Active list, Completed list, template manager, detail/score sheet, linking to make-readies and service requests.  
**Mobile screens**: `InspectionDetails`, `AddInspection`, `CompleteInspectionRequest`, `CreateInspection`.

---

### Inventory

> API: `facilities-inventory-api` · Resource: `/v1/Inventory`

The **Inventory** module manages the property's supply of parts and materials used by technicians when completing maintenance work.

**Key concepts**:
- `Inventory` (catalog entry) — a part or supply item tracked by the property. Has a description, unit of measure, GL account, reorder point, and supplier info.
- `InventoryLocation` — storage locations on the property (supply room, van, building). Each inventory item can exist at multiple locations.
- `InventoryItem` — an instance or lot of a part at a location.
- `InventoryOnHand` — current quantity available at each location.
- `InventoryUnitOfMeasure` — reference data (each, box, roll, gallon, etc.).
- `InventoryGeneralLedgerAccount` — GL account codes for cost tracking.
- Restocking support — flags items below reorder threshold.
- File import — bulk import of parts catalog via spreadsheet.

**Web views**: Inventory list with search, detail/edit form, on-hand quantities by location, GL account assignment.  
**Mobile**: Part lookup and usage recording from the `AddParts` screen on a Service Request.

---

### Approval (Resident Charge)

> API: `facilities-approval-api` · Resource: `/v1/Approval`  
> Right: `8approveresidentcharge`

When maintenance work results in a **charge billed to a resident** (damage repairs beyond normal wear, etc.), the charge must pass through an approval workflow before posting to the resident's account.

**Key concepts**:
- `Approval` — the pending charge record awaiting approval. Has charge amount, description, source service request, resident, and current approver.
- `ApprovalHistory` — timestamped log of each approval action (approved, denied, sent back for revision).
- `RelatedCharges` — other charges on the same work order or resident account that are grouped for review.
- `ChargeHistory` — historical charges posted to this resident for context.

**Web module**: `charge-approvals` — a queue of pending charges that can be reviewed, approved, or rejected.

---

### Dashboard & Calendar

> API: `facilities-dashboard-api` · Resources: `/v1/Dashboards`, `/v1/Calendars`

The **Dashboard** provides rolling KPI metrics and configurable widget views for managers and supervisors.

**Metric types**:
- `DashboardMetrics` — aggregate counts (open SRs, overdue SRs, SRs closed today, etc.).
- `CompletionTimeMetrics` — average and distribution of time to complete tasks. Filterable by technician and period (today / this week / this month / 3 months / this year).
- `MobileAppMetrics` — mobile adoption and usage data.
- `SRPriorityMetrics` — service request breakdown by priority (emergency, routine, etc.) and status (open, overdue).
- `DashboardView` — the user's saved widget layout configuration.

The **Calendar** provides a scheduling view of assigned work, make-ready timelines, and inspection schedules.

**Web modules**: `dashboard` (Highcharts-powered charts), `calendar` (angular-calendar).

---

### Technician

> API: `facilities-common-api` · Resource: `/v1/Technicians`

A **Technician** is a maintenance staff member who is assigned to and completes service requests, make-ready tasks, and inspections.

**Key attributes**: name, workgroup membership, assigned sites.

**Task history**:
- `CompleteHistory` — paginated list of tasks this technician has completed.
- `IncompleteHistory` — tasks currently or previously assigned but not completed.

**Auto-assign**: The `AutoAssignController` drives rules that automatically assign incoming service requests to the appropriate technician or workgroup based on configurable criteria (workgroup, location, skill).

---

### Workgroup

> API: `facilities-common-api` · Resource: `/v1/Workgroups`

A **Workgroup** is a named team of technicians (e.g., "Plumbing Team", "Groundskeeping"). Service requests and make-ready tasks can be assigned to a workgroup rather than a specific individual, allowing the team to self-manage the queue.

---

### Unit & Apartment

> API: `facilities-common-api` · Resources: `/v1/Units`, `/v1/Apartments`

A **Unit** is the physical space (apartment, building section, or common area) that work is performed on. Units have building and floor plan attributes.

An **Apartment** is a resident-facing representation of a unit — it carries lease and occupancy context (who lives there, what term, what rent). Within the Facilities domain, apartments are referenced whenever maintenance work intersects with a current resident's tenancy (entry permissions, notifications, charges).

---

### Resident

> API: `facilities-common-api` · Resource: `/v1/Residents`

A **Resident** is the person currently leasing a unit. Residents are referenced by service requests (who reported the issue, permission to enter, notification preferences) and by the charge approval workflow (who will be billed).

Resident data is read-only within the Facilities domain — it is mastered in OneSite's leasing and financial modules.

---

### Property (Community)

> API: `facilities-common-api` · Resource: `/v1/Properties`

A **Property** (also called a "site") is the top-level unit within the Facilities domain — a physical apartment community. All service requests, assets, inventory, and inspections belong to a property.

Multi-property managers can switch between properties. Each API call carries a `siteId` query parameter that scopes the result set to a single property.

---

### PMC (Property Management Company)

> API: `facilities-common-api` · Resource: `/v1/PMC`

The **PMC** is the organization that owns or manages one or more properties. PMC-level settings govern defaults across all properties (language packs, auto-assign rules, charge approval thresholds).

---

## Cross-Cutting Concepts

### Mobile Delta Sync

The mobile app uses a snapshot + delta model to operate offline. On first launch, a full snapshot is downloaded from `SnapshotDatabase`. Thereafter, the app sends a list of `SiteTimestamp` objects (one per property, holding the last-sync timestamp) to the work order API. The API returns only records changed since that timestamp. This keeps payload sizes small while ensuring the device stays current.

Streaming endpoints (`GetListStream`, `GetSetupStream`) deliver data as **NDJSON** — one JSON object per line — with gzip compression and a configurable batch size. A sentinel `__done` marker signals completion; a `__error` marker signals a server-side failure mid-stream.

### Setup / Reference Data Sync

Beyond work records, the mobile app syncs reference/lookup data via `GetSetup` / `GetSetupStream`. This includes workgroups, technicians, units, inventory catalog, inspection templates, and other data needed to render forms and pickers while offline.

### Rights Model

Every API endpoint is decorated with `[RequiredRight("rightCode")]`. The right codes are validated against the OneSite Site Security database. Key codes:

| Right Code | Meaning |
|---|---|
| `8vwsr` | View service requests / make readies / inventory |
| `8edsr` | Edit service requests |
| `8vwasset` | View assets |
| `8approveresidentcharge` | Approve resident charges |
| `87viewturnboard` | View the turn board (student housing) |

### Response Envelope

All API responses wrap their payload in a standard envelope:

```json
{
  "model": { ... },
  "statusCode": 200,
  "totalRecordCount": 142,
  "errorList": []
}
```

Validation and business rule failures return HTTP `400` with a populated `errorList`. HTTP `200` is only returned when the operation fully succeeded.

### Activity Log

Most domain objects (`ServiceRequest`, `MakeReady`, `Asset`, `Inspection`) carry an `Activity` sub-resource — a paginated, sortable audit trail of every change, assignment, status transition, and note. This provides full traceability for both operational review and dispute resolution.

### Custom Fields

Make-ready records support custom field definitions at the PMC level, allowing property management companies to capture data fields that are unique to their workflows without requiring schema changes.

### File Attachments

The `FilesController` in the Common API provides upload and retrieval of file attachments (photos, documents) across domain objects. Photos are commonly attached to inspection responses, service request notes, and asset records.

### Barcode Scanning

The `BarcodesController` and the mobile app's `@mgcrea/vision-camera-barcode-scanner` integration support scanning QR codes or barcodes on inventory items and assets to look them up instantly without manual search.

### Localization

User-visible text in the mobile app is managed at two layers:
1. **Static strings** (`src/localization/en.json`, `es.json`, etc.) — translated at build time via `i18next`.
2. **Database strings** — values stored in OneSite (unit types, category names, etc.) are translated at runtime via a PMC-specific language pack downloaded from `v1/Workorders/GetPMCLanguagePack` and injected into the `database` i18next namespace.
3. **MLKit on-device translation** — used as a fallback or supplement when network-fetched translations are unavailable.

---

## Data Flow Summary

```
OneSite (SQL Server)
       │
       │  stored procedures via Unity.DataAccess
       ▼
  FacilitiesAPI (.NET)
  ├── facilities-servicerequest-api   ──► Angular (web — office staff)
  ├── facilities-asset-api            ──► Angular (web — office staff)
  ├── facilities-inspection-api       ──► Angular + Mobile
  ├── facilities-inventory-api        ──► Angular + Mobile
  ├── facilities-approval-api         ──► Angular (charge approvers)
  ├── facilities-dashboard-api        ──► Angular (managers / supervisors)
  ├── facilities-common-api           ──► Angular + Mobile (reference data)
  ├── mobilefacilities-workorder-api  ──► React Native (technicians — field)
  └── mobilefacilities-inspection-api ──► React Native (technicians — field)
```

Field technicians interact with the system primarily through the mobile app: receiving assigned work orders via delta sync, recording time and parts used, completing inspections, and capturing photos. Office staff create, manage, and report on all of the above through the Angular web app.

---

## AI-Oriented Services

Beyond the core Facilities APIs, several AI-first services provide natural-language and agent-based experiences on top of the existing domain model:

### Facilities Service Request MCP Server

> Repo: `facilities-service-request-mcp-server` · Endpoint (SAT MCP): `http://facilities-ai-sat.realpage.com/facilities-service-request-mcp/mcp/`

This Model Context Protocol (MCP) server exposes tools that allow an AI assistant to:
- Create new service requests from free-form resident chat text.
- Fetch the list of active service requests for a given resident context.

It does **not** introduce a new data model. Instead, it:
- Uses OAuth 2.0 bearer tokens with Facilities scopes (`facilitiescommonapi`, `facilitiesinspectionsapi`, `facilitiesservicerequestsapi`).
- Calls existing Facilities APIs under the hood to create and read service requests.

### Facilities Resident AI

> Repo: `facilities-resident-ai` · Components: `facilities-resident-thinker-ai`, `facilities-ai-service-proxy`

This repository contains resident-facing AI services used by the RealPage Resident AI project:
- **facilities-resident-thinker-ai** — a "thinker" agent invoked by the Resident AI Responder to reason about resident conversations.
- **facilities-ai-service-proxy** — a YARP-based reverse proxy that fronts AI services running on the Facilities EKS cluster.

Resident AI experiences (e.g., a resident chatting in a portal or app) ultimately drive standard Facilities workflows like creating service requests, checking status, or answering questions, but through an AI-assisted interface.

### Facilities AI Inspection Service

> Repo: `facilities-ai-inspection`

The Facilities AI Inspection service provides AI-powered support around the inspections domain (e.g., summarization, reasoning, or decision support) and is deployed alongside the core `facilities-inspection-api`. It consumes existing inspection data and APIs rather than defining a new inspections model.

### Shared AI Tooling

> Repo: `facilities-ai-common`

This repository holds shared AI infrastructure and tooling, such as:
- Event production libraries used by AI services.
- LangSmith evaluation helpers (`facilities-langsmith-evals`) for online/offline evaluation of AI workflows.

These tools support experimentation, evaluation, and observability for AI features but do not change the core Facilities domain definitions above.

---

## Related Diagrams

For a visual view of how the AI services and MCP server sit on top of the core Facilities APIs, see [docs/ai-architecture.md](docs/ai-architecture.md).
