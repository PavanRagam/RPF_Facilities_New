# Feature 2323084 — Work Order Push to Ops Management

## Snapshot (from on-prem Azure DevOps)
- **ID:** 2323084
- **Title:** Work Order Push to Ops Management
- **State:** New
- **Area Path:** SpendAndAccounting\\Migrators-FAC
- **Iteration Path:** SpendAndAccounting\\PI 26.Q2
- **Assigned To:** William Chung
- **Created By:** Whitney McGinnis (2025-04-18)
- **Tags:** BA:WC; Work Order Push
- **Attachment:** Work Order Push to Spend Management BRD.docx (ADO attachment)

## Feature Acceptance Criteria (verbatim)
> Create an event to send over to the Ops team so they could determine if a service or a Purchase Order is required. The event will be sent over whenever a new Service Request is created.

## Child Work Items
Parent link:
- **2323064** (Parent of feature 2323084)

Child user stories:
- **2633788 (Defined)** — 1.1a Add "Purchase Notes" field to a new Service Request
- **2635017 (Defined)** — 1.1b Add "Purchase Notes" field in Service Request Template - API
- **2413525 (Defined)** — 1.2 Create Kafka event (New SR) — Single Unit / All Units / Building / MultiUnits
- **2533306 (Defined)** — 1.3 Create Kafka event (New SR) — Common Area
- **2580539 (Defined)** — 1.4 UI: Vendor column in Purchase Details tab + move Qty column
- **2633797 (Removed)** — 1.X Purchase Notes field in Service Request Details (superseded/removed)

## Key Requirements Extract (from child stories)
### Kafka event on Work Order / Service Request create
- **Purpose:** When a work order is created, send a Kafka event with a JSON payload to notify the Ops team.
- **Workflow:**
  1. Ops system receives event and identifies items to be purchased.
  2. Ops team reviews and decides whether to create a purchase order.
  3. If they proceed, Ops sends PO details back; these appear in the **Purchase Details** tab on the **Service Request Detail** page.

### Required payload fields (high level)
The user stories specify the event should include many fields grouped by UI sections, and that:
- Required fields must be populated.
- Fields that are not required (or not applicable to the SR type) must be sent as `NULL`.

Notable categories called out:
- Vendor info (including VendorId / Vendor Account Number)
- Location section (varies by SR type; e.g., Type, Building, Unit, Area)
- Request information (Source, Service Category, Item, Issue, Priority, Repeat, Purchase Notes)
- Dates (Preferred date/time, Due date/time, Do-not-start-until date/time)
- Assignment (Assigned To, Local Work Group)
- Notes & Files (Notes, Add Files, Service Comments)

## Links
- **ADO work item:** https://tfs.realpage.com/tfs/Realpage/SpendAndAccounting/_workitems/edit/2323084
- **BRD attachment (API URL):** https://tfs.realpage.com/tfs/Realpage/51f5a94c-181f-44c2-bd3c-a19191403d53/_apis/wit/attachments/12a3b174-1ad6-46a6-804b-f0534b8e864f
