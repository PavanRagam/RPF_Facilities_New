# Implementation Plan — Feature 2323084 (Work Order Push to Ops Management)

This plan is based on the on-prem ADO Feature **2323084** and child stories:

- 2413525, 2533306 (Kafka event)
- 2633788, 2635017 (Purchase Notes)
- 2580539 (UI Purchase Details adjustments)

## 1) Scope clarification (decisions to lock early)

1. **Trigger (corrected):** Publish **when the work order is created** (after persistence succeeds and we have the final saved `workOrderId`). In practice this is implemented in the SR create flow at the point where `_repo.AddServiceRequest(...)` returns success and `workOrderId` is available (see touchpoints below).
2. **Kafka payload format (confirmed):** **Avro** payload using the existing Confluent Schema Registry-based producer (`repos/FacilitiesAPI/core/Facilities.Core/Service/KafkaService.cs`).
3. **Reliability semantics (confirmed):** **Best-effort with retry**.
  - Work order creation should still succeed even if publish ultimately fails.
  - Publishing should retry transient failures (policy details below) and then give up with structured logging/metrics.

Concrete SR-create touchpoints (current code):
- API endpoint: `repos/FacilitiesAPI/facilities-servicerequest-api/Facilities.ServiceRequest.Api/Controllers/ServiceRequestsController.cs` → `AddServiceRequests` (`[HttpPost]`).
- Service method: `repos/FacilitiesAPI/facilities-servicerequest-api/Facilities.ServiceRequest.Service/ServiceRequestService.cs` → `AddServiceRequest(ServiceRequestAdd serviceRequest, bool returnSRId = false)`.
- Where the SR becomes “real”: inside `AddServiceRequest` after `_repo.AddServiceRequest(...)` returns `resultCode == "0"`, `workOrderId` is parsed, and `newServiceRequest = await GetServiceRequest(workOrderId)` succeeds.

## 2) Backend work (FacilitiesAPI)
### 2.1 Add “Purchase Notes” field (Stories 2633788 / 2635017)
- **API Model:** Extend the SR create/edit models to include `purchaseNotes`.
  - Primary create model is `repos/FacilitiesAPI/facilities-servicerequest-api/Facilities.ServiceRequest.Model/ViewModel/ServiceRequestAdd.cs`.
  - This model uses `[Bind(...)]` with an explicit allow-list; adding `purchaseNotes` requires updating both the property *and* the `[Bind]` list, otherwise the field won’t bind from requests.
- **Persistence:** Ensure the field is stored and returned where the SR details endpoint(s) read SR request information.
- **Authorization:** Enforce “editable by authorized users” consistently with existing SR edit patterns.

### 2.2 Kafka event publishing on work order create (Stories 2413525 / 2533306)
- **Where to implement (concrete):** `repos/FacilitiesAPI/facilities-servicerequest-api/Facilities.ServiceRequest.Service/ServiceRequestService.cs` in `AddServiceRequest(...)`.
  - Publish only after `_repo.AddServiceRequest(...)` returns success and `newServiceRequest = await GetServiceRequest(workOrderId)` is available (so payload fields can be built from the saved SR).
- **New service:** Create a focused component (e.g., `IOpsManagementWorkOrderEventPublisher`) responsible for:
  - Building a payload from the saved SR (and related lookups where needed).
  - Applying SR-type-specific nullability rules:
    - Single Unit / All Units / Building / MultiUnits (2413525)
    - Common Area (2533306)
  - Publishing to Kafka with a stable message key (recommend: SR/workOrder ID for ordering).
- **Config:** Add configuration entries for:
  - Topic name
  - Enable/disable switch (feature flag or config gate)
  - Broker/auth settings (reuse existing Kafka config patterns where possible)
- **Retry semantics (best-effort with retry):** Wrap publish in a retry policy (prefer reusing repo Polly patterns) tuned for SR-create latency, then:
  - On final failure: log a single error with SR/work order ID + correlation ID + topic and return success from the work order/SR create request.
  - Ensure we do not throw an unhandled exception that turns the work order/SR create request into an HTTP failure.
- **Observability:** Emit structured logs with correlation IDs and include “published/not-published” outcome for support.

Notes on existing Kafka plumbing:
- Existing Kafka producer implementation is in `repos/FacilitiesAPI/core/Facilities.Core/Service/KafkaService.cs` (Avro/Schema Registry oriented today). This is the starting point for deciding whether we need a JSON producer path vs an Avro contract.

### 2.3 Define payload contract (Avro schema)
- Create an Avro schema/contract section (in this doc or a sibling doc) enumerating the fields required by stories 2413525/2533306.
- Map each required field to:
  - Source model property / DB field / lookup
  - Required vs optional
  - "Not applicable" rules per SR type (must serialize as `null`)

### 2.4 Purchase Order details backflow (dependency)
Child story descriptions state that Ops will send PO details back and these appear in the Purchase Details tab.
- Verify whether there is already:
  - An inbound webhook/endpoint for PO details
  - A polling mechanism
  - Existing persistence + UI binding
- If not present, capture as a follow-up technical story: “Receive PO details from Ops and persist for Purchase Details tab”.

## 3) Web UI work (Angular `repos/facilities`)
### 3.1 Purchase Details tab updates (Story 2580539)
- Add a **Vendor** column after **PO Number**.
- Move **Qty** column to be after **Description**.
- Confirm which API populates Purchase Details:
  - Current SR API endpoint: `GET {id}/PurchaseDetail` in `repos/FacilitiesAPI/facilities-servicerequest-api/Facilities.ServiceRequest.Api/Controllers/ServiceRequestsController.cs`.
  - This returns `Facilities.Core.Model.Spend.PoDetailList` (`repos/FacilitiesAPI/core/Facilities.Core/Model/Spend/PoDetailList.cs`) with `PoDetail` items (`repos/FacilitiesAPI/core/Facilities.Core/Model/Spend/PoDetail.cs`).
- Vendor is not currently a field on `PoDetail`; adding the Vendor column likely requires:
  - Extending `Facilities.Core.Model.Spend.PoDetail` to include a vendor identifier/display name.
  - Mapping/populating it inside the Spend integration:
    - Ops-backed PO details currently map in `repos/FacilitiesAPI/core/Facilities.Core/Service/OpsService.cs` → `GetServiceRequestPo(...)`.

### 3.2 Purchase Notes field (Story 2633788)
- Add a Purchase Notes free-text field in the SR create/edit UI (Request Information section).
- Ensure it is included in any SR creation flows that should trigger the Kafka event.

## 4) Testing plan (minimum)
### Backend
- Unit tests for payload builder:
  - Required fields present
  - Non-required fields are `null`
  - SR-type-specific rules (Common Area vs Unit-based)
- Integration test around SR create:
  - When SR create succeeds, publish is attempted
  - Publish failures follow the decided reliability semantics

Existing test footholds (to extend rather than invent):
- `repos/FacilitiesAPI/facilities-servicerequest-api/Tests/Facilities.ServiceRequest.Api.Tests/ServiceRequestServiceTests.cs` already has coverage around Spend PO methods (`GetPOPage` etc). Similar patterns can be used for SR-create/publish behavior.

### Web
- UI regression checks:
  - Purchase Details grid renders Vendor column
  - Column order is correct
  - Purchase Notes field appears and saves

## 5) Rollout
- Gate Kafka publishing behind a config flag / feature flag until Ops confirms consumption.
- Provide a safe way to validate in DEV/SAT:
  - Known SR creation → verify a message exists in the target topic
  - Verify payload content matches the required field list

## Open questions (needs your input)
- Kafka topic name(s): what is the exact topic name for Ops Management (and does it differ by env: DEV/SAT/PROD)?
- Kafka cluster/credentials: should we use the same Confluent Cloud cluster and Vault secrets currently used by `KafkaService` (TaskManagementKafka*), or will Ops provide separate brokers/Schema Registry creds?
- Message key strategy: confirm the Kafka message key should be **workOrderId** (preferred for ordering) vs serviceRequestId vs something else.
- Avro schema strategy:
  - Do we have an existing Ops-owned schema to target, or are we defining the initial schema on the Facilities side?
  - Expected compatibility mode (backward/forward/full) and schema evolution rules.
- Retry tuning: max retries + backoff and the maximum acceptable additional latency added to the SR-create request.
- Failure handling after retries: log-only vs also emit a secondary “publish-failed” event / persist for later replay (still best-effort, but improves supportability).
- PO details backflow: what endpoint/process provides PO details back to Facilities, and what is the data contract?
