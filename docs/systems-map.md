# Systems Map

> Sketch how systems relate (mobile, web, APIs, DB, external services).

---

## Systems

- **Mobile app(s)**:
  - `facilities-rn-mobile` — React Native 0.77 / React 18 / TypeScript. iOS + Android. Used by field technicians. Bundle ID: `com.realpage.maintenancemgt`. Operates offline-first via snapshot + delta sync.

- **Web app(s)**:
  - `facilities` — Angular 9 SPA. Used by office staff, property managers, and supervisors. Served via IIS. Consumes all Facilities REST APIs directly over HTTPS.

- **Backend APIs / services**:
  - `facilities-servicerequest-api` — Service Requests, Make Readies, Turn Requests, Consumption Logs.
  - `facilities-asset-api` — Asset catalog and service history.
  - `facilities-inspection-api` — Inspection templates and inspection records.
  - `facilities-inventory-api` — Parts catalog, on-hand quantities, restocking.
  - `facilities-approval-api` — Resident charge approval workflow.
  - `facilities-dashboard-api` — KPI metrics, dashboard views, calendar.
  - `facilities-common-api` — Shared/reference data: technicians, workgroups, units, apartments, residents, properties, PMCs, files, barcodes, settings, notifications.
  - `mobilefacilities-workorder-api` — Mobile-specific streaming work order and setup data sync.
  - `mobilefacilities-inspection-api` — Mobile-specific inspection workflows.
  - `siteSnapshotProcessor` — Windows service that builds and pushes the full offline snapshot to `SnapshotDatabase`.

- **AI / agent services**:
  - `facilities-service-request-mcp-server` — MCP server exposing tools for creating and querying service requests based on natural-language input.
  - `facilities-ai-api` — HTTP API fronting the service request AI agent and related AI capabilities.
  - `facilities-resident-thinker-ai` — Thinker agent used by the Resident AI Responder to reason over resident conversations.
  - `facilities-ai-service-proxy` — YARP-based proxy that routes Resident AI traffic to AI services on the Facilities EKS cluster.
  - `facilities-ai-inspection` — AI Inspection service that augments the inspections domain (summaries, reasoning, decision support).

- **Databases**:
  - **OneSite (MS SQL Server)** — Source of truth for all domain data. Facilities-module stored procedures live in `DATABASESETUP/P2/procs/Facilities/`. Connected from APIs via `Unity.DataAccess` (stored procedure calls).
  - **SnapshotDatabase** — Offline-ready copy of work order, inspection, asset, and setup data. Pre-computed by `siteSnapshotProcessor`. The mobile app bootstraps its local state from this on first launch.

- **External integrations**:
  - **Unified Login (OpenID Connect)** — RealPage identity provider. All users (office and mobile) authenticate here. Bearer tokens validated by every API via `AddBaseAuthorizationFilters`.
  - **OneSite Site Security DB** — Rights store. Every API endpoint is decorated with `[RequiredRight("code")]`; the authorization filter validates the right code against this database per request.
  - **LaunchDarkly** — Feature flag service. SDKs injected via `IFeatureFlagService` in APIs and via constants in the mobile app.
  - **Firebase (Google)**:
    - **Crashlytics** — Crash reporting from the mobile app.
    - **Analytics** — Screen tracking and custom event tracking (mobile).
    - **Cloud Messaging (FCM)** — Push notifications to technicians (work order assignments, updates).
    - **Performance Monitoring** — HTTP request tracing (mobile).
  - **Elasticsearch / Kibana** (`elkdev.realpage.com`) — Centralized structured logging for all API projects.
  - **Azure Pipelines** — CI/CD for all repos. Separate pipeline YAML per API project.

---

## Data Flows

### Web: Office staff — view / create / edit

```
Browser (Angular SPA)
  → HTTP GET/POST/PUT/DELETE (bearer token via HTTP interceptor)
  → facilities-*-api (.NET)
    → stored procedure call (Unity.DataAccess)
    → OneSite SQL Server
    ← result set
  ← JSON response envelope { model, statusCode, totalRecordCount, errorList }
  ← Angular service (BehaviorSubject / ReplaySubject updates component)
```

### Mobile: First launch — full snapshot bootstrap

```
React Native app (cold start)
  → authenticate via Unified Login (OIDC) → bearer token stored
  → GET SnapshotDatabase (full offline dataset: workorders, make-readies,
    assets, inspection templates, reference data)
  → TanStack Query persists all data to AsyncStorage (src/persister/)
  ← device is now fully operational offline
```

### Mobile: Incremental delta sync (subsequent launches / background refresh)

```
React Native app
  → POST mobilefacilities-workorder-api /v1/Workorders/GetListStream
      body: [ { siteId, timestamp }, ... ]   ← one entry per property
  → API queries OneSite SQL for records changed since each timestamp
  → response: NDJSON stream (gzip) — one JSON object per line, batched
      ... { workorder record } \n
      ... { workorder record } \n
      __done \n   (or __error \n on failure)
  → mobile parses stream, merges into SnapshotDatabase row by row
  → TanStack Query cache invalidated for affected queries
  ← UI reflects updated data
```

### Mobile: Setup / reference data sync

```
React Native app
  → POST mobilefacilities-workorder-api /v1/Workorders/GetSetupStream
      body: [ { siteId, timestamp }, ... ]
  → API streams workgroups, technicians, units, inventory catalog,
    inspection templates, PMC language pack, etc.
  → Merged into local SnapshotDatabase and AsyncStorage
```

### Mobile: Techncian completes a work order

```
Technician taps "Complete" on ServiceRequestDetails screen
  → react-hook-form / zod validates inputs
  → useMutation → POST /v1/Workorders/{id}/Complete (or PATCH)
      mobilefacilities-workorder-api
      → OneSite stored procedure (uspWorkOrderComplete or similar)
      → OneSite SQL Server updates record, sets completion timestamp
  ← 200 OK
  → queryClient.invalidateQueries([workorderKeys.list])
  → Next delta sync will carry the completed record to any other device
    viewing the same property
```

### Mobile: Offline mutation (no connectivity)

```
Technician performs action while offline
  → TanStack Query mutation queued (optimistic update shown in UI)
  → persisted to AsyncStorage via src/persister/
  → When connectivity restored: queued mutations replayed in order
  → Server confirms; delta sync re-run to reconcile
```

### Snapshot processor — nightly push

```
siteSnapshotProcessor (Windows service, scheduled)
  → reads OneSite SQL Server (all active sites)
  → computes full per-site snapshot of work orders, make-readies,
    assets, inventory, inspection templates, reference data
  → writes to SnapshotDatabase (replaces or merges per-site partition)
  ← mobile app pulls fresh full snapshot on next cold start
     (or falls back to SnapshotDatabase for delta base)
```

### Charge approval flow

```
Technician or office staff marks work as billable damage
  → Service Request flagged for resident charge
  → Approval record created in OneSite
  → facilities-approval-api surfaces it in the approval queue
  → Approver (office manager) logs in via Angular web app
  → Inspects charge, related charges, charge history
  → Approves or rejects via PUT /v1/Approval/{id}/Approve (or /Reject)
  → On approval: charge posts to resident's account in OneSite ledger
  → On rejection: record closed without financial posting
```

### Push notification — work order assigned

```
Office staff assigns SR to technician (Angular web)
  → PUT /v1/ServiceRequests/{id} (facilities-servicerequest-api)
  → OneSite stores assignment
  → API notifies facilities-common-api /v1/Notifications
  → Notification service calls Firebase Cloud Messaging (FCM)
  → FCM pushes notification to technician's device
  → Technician sees banner: "New work order assigned: #SR-1234"
  → Tap opens ServiceRequestDetails screen
```

---

## Diagrams

### System Context

```mermaid
graph TD
    subgraph Clients
        WEB["Angular Web App\n(office staff)"]
        MOB["React Native App\n(field technicians)"]
    end

    subgraph FacilitiesAPI [FacilitiesAPI — .NET Services]
        SRAPI["facilities-servicerequest-api\n(SR / MakeReady / TurnRequest)"]
        ASSETAPI["facilities-asset-api"]
        INSPAPI["facilities-inspection-api"]
        INVAPI["facilities-inventory-api"]
        APPROVALAPI["facilities-approval-api"]
        DASHAPI["facilities-dashboard-api"]
        COMMONAPI["facilities-common-api\n(reference data)"]
        MWOAPI["mobilefacilities-workorder-api\n(delta stream)"]
        MINSPAPI["mobilefacilities-inspection-api"]
        SNAPPROC["siteSnapshotProcessor\n(Windows service)"]
    end

    subgraph Data
        ONESITE[("OneSite\nSQL Server")]
        SNAPDB[("SnapshotDatabase\n(offline bootstrap)")]
    end

    subgraph External
        UL["Unified Login\n(OpenID Connect)"]
        LD["LaunchDarkly\n(feature flags)"]
        FIREBASE["Firebase\n(Crashlytics / FCM / Analytics)"]
        ELK["Elasticsearch\n(structured logging)"]
        SITESEC[("Site Security DB\n(rights validation)")]
    end

    WEB -->|HTTPS + bearer token| SRAPI
    WEB -->|HTTPS + bearer token| ASSETAPI
    WEB -->|HTTPS + bearer token| INSPAPI
    WEB -->|HTTPS + bearer token| INVAPI
    WEB -->|HTTPS + bearer token| APPROVALAPI
    WEB -->|HTTPS + bearer token| DASHAPI
    WEB -->|HTTPS + bearer token| COMMONAPI

    MOB -->|delta sync — NDJSON stream| MWOAPI
    MOB -->|inspection sync| MINSPAPI
    MOB -->|reference data| COMMONAPI
    MOB -->|bootstrap snapshot| SNAPDB

    SRAPI & ASSETAPI & INSPAPI & INVAPI & APPROVALAPI & DASHAPI & COMMONAPI & MWOAPI & MINSPAPI -->|stored procs| ONESITE
    SNAPPROC -->|reads OneSite| ONESITE
    SNAPPROC -->|writes snapshot| SNAPDB

    WEB & MOB -->|authenticate| UL
    FacilitiesAPI -->|validate rights| SITESEC
    FacilitiesAPI -->|feature flags| LD
    FacilitiesAPI -->|structured logs| ELK
    MOB -->|crashes / events / push| FIREBASE
    COMMONAPI -->|send push| FIREBASE
```

### Mobile Sync State Machine

```mermaid
stateDiagram-v2
    [*] --> Unauthenticated
    Unauthenticated --> Authenticated : OIDC token obtained
    Authenticated --> BootstrappingSnapshot : first launch / no local data
    BootstrappingSnapshot --> Synced : full snapshot loaded
    Authenticated --> DeltaSyncing : has local data + connectivity
    DeltaSyncing --> Synced : stream complete (__done)
    DeltaSyncing --> SyncError : stream failed (__error)
    SyncError --> DeltaSyncing : retry
    Synced --> Offline : connectivity lost
    Offline --> DeltaSyncing : connectivity restored
    Synced --> DeltaSyncing : background refresh interval
    Offline --> Offline : mutations queued locally
```

### Make Ready Lifecycle

```mermaid
stateDiagram-v2
    [*] --> Created : resident move-out confirmed
    Created --> InProgress : tasks assigned to technicians
    InProgress --> InProgress : tasks completed incrementally
    InProgress --> PendingInspection : all tasks done, inspection required
    PendingInspection --> InProgress : inspection fails (creates new SR)
    PendingInspection --> Completed : inspection passes
    InProgress --> Cancelled : unit re-rented before completion
    Completed --> [*]
    Cancelled --> [*]
```

  ---

  ## Related AI Architecture

  For AI-specific system and sequence diagrams (Resident AI, MCP server, and AI APIs on top of the Facilities stack), see [docs/ai-architecture.md](docs/ai-architecture.md).
