# Test Plan — User Story 2685738

## Story Title
Assign the priority flag based on the category for Resident AI

## Scope

Validate that when a Service Request (SR) is created via the Resident AI (chat workflow / LOFT nightly sync), the system assigns the correct priority based on the service category configuration in Facilities. This includes:

1. **API Enhancement** — `/v1/Settings/ServiceCategorization` (Facilities Common API) returns new fields: `priorityId`, `priorityDescription`, `priorityNumber`, `SelfServiceEnabledFlag`.
2. **Emergency Priority** — Emergency requests always receive Emergency priority.
3. **Category Default Priority** — Non-emergency requests use the priority assigned to the service category/issue in Facilities.
4. **Priority Fallback Logic** — When no category priority is configured, the system follows the fallback chain: health/safety flag → priority 3 → next available enabled priority.
5. **LOFT Integration** — SR ID and priority are correctly returned to LOFT after creation.
6. **Thinker AI** — The Thinker API passes and applies priority correctly when creating SRs.

---

## Test Cases (TFS / Azure DevOps Aligned)

---

### Test Case: TC-FUNC-001 — ServiceCategorization API returns new priority fields

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.05
- Priority (Microsoft.VSTS.Common.Priority): 1
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2685738, API, ServiceCategorization, Priority

Test Data (single-line):
- Custom.TestData: GET /v1/Settings/ServiceCategorization with valid auth token

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
Endpoint: GET https://dev-facilities-commonapi.realpage.com/v1/Settings/ServiceCategorization
Headers:
  Authorization: Bearer <valid_token>
  Content-Type: application/json
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Ensure Facilities Common API is accessible in DEV/SAT environment with valid authentication token. | N/A — precondition |
| 2 | Send GET request to `/v1/Settings/ServiceCategorization`. | HTTP 200 OK response with JSON array |
| 3 | Inspect the response body for each category item. | Each item contains the new fields: `priorityId` (string), `priorityDescription` (string), `priorityNumber` (integer), `SelfServiceEnabledFlag` (boolean) |
| 4 | Verify a category with a configured priority has non-null values for `priorityId`, `priorityDescription`, and `priorityNumber`. | Fields are populated with matching values from Facilities WOPriority table |
| 5 | Verify a category with no configured priority has null/empty values for `priorityId`, `priorityDescription`, and `priorityNumber`. | Fields are null or empty as expected |
| 6 | Verify `SelfServiceEnabledFlag` reflects the self-service setting from Facilities. | `SelfServiceEnabledFlag` is `true` when enabled, `false` when disabled |

---

### Test Case: TC-FUNC-002 — Emergency request assigns Emergency priority

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.05
- Priority (Microsoft.VSTS.Common.Priority): 1
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2685738, Emergency, Priority, ThinkerAI

Test Data (single-line):
- Custom.TestData: Thinker AI request with emergency=true

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
Endpoint: POST Thinker AI (Dev Swagger)
Body:
{
  "message": "My apartment is flooding, water is everywhere",
  "emergency": true,
  "siteId": "<valid_site_id>",
  "unitId": "<valid_unit_id>",
  "residentId": "<valid_resident_id>"
}
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Ensure Dev Thinker API is accessible with valid auth. A category with a non-Emergency default priority (e.g., "Routine") is configured in Facilities. | N/A — precondition |
| 2 | Send a request to Thinker AI with `emergency = true` for a category that has Routine as default priority. | SR is created successfully, HTTP 200 |
| 3 | Retrieve the created SR details via Facilities Service Request API: `GET /v1/ServiceRequests/{srId}`. | Priority is "Emergency" (Priority 1), regardless of the category default priority |
| 4 | Verify the `priorityNumber` field in the SR response. | `priorityNumber` = 1 |
| 5 | Verify the `priorityDescription` / `priorityName` field. | Shows "Emergency" |

---

### Test Case: TC-FUNC-003 — Non-emergency uses category default priority

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.05
- Priority (Microsoft.VSTS.Common.Priority): 1
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2685738, CategoryPriority, NonEmergency, ThinkerAI

Test Data (single-line):
- Custom.TestData: Thinker AI request with emergency=false, category has "High" priority set

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
Precondition: In Facilities, service category "Plumbing > Leak > Faucet Leak" has default priority set to "High" (e.g., priorityNumber=2).

Endpoint: POST Thinker AI (Dev Swagger)
Body:
{
  "message": "My kitchen faucet is leaking",
  "emergency": false,
  "siteId": "<valid_site_id>",
  "unitId": "<valid_unit_id>",
  "residentId": "<valid_resident_id>"
}
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Configure a service category/issue in Facilities with a specific default priority (e.g., "High" / priorityNumber=2). | N/A — precondition |
| 2 | Send a non-emergency request to the Thinker AI for that category (emergency=false). | SR is created successfully |
| 3 | Retrieve the created SR details: `GET /v1/ServiceRequests/{srId}`. | Priority matches the Facilities category default: "High" (priorityNumber=2) |
| 4 | Verify `priorityNumber` is not null. | `priorityNumber` = 2 |
| 5 | Verify `priorityDescription` matches. | `priorityDescription` = "High" |

---

### Test Case: TC-FUNC-004 — Fallback: No priority set, health/safety flag enabled → Priority 1

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.05
- Priority (Microsoft.VSTS.Common.Priority): 1
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2685738, HealthSafety, Fallback, Priority

Test Data (single-line):
- Custom.TestData: Category with no priority assigned but health/safety flag enabled

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
Precondition: 
- Service category/issue has NO default priority configured.
- The health/safety flag (HWS) IS enabled for this category/issue.
- Priority 1 is enabled on the site.

Endpoint: POST Thinker AI
Body:
{
  "message": "There is mold growing in the bathroom",
  "emergency": false,
  "siteId": "<valid_site_id>",
  "unitId": "<valid_unit_id>",
  "residentId": "<valid_resident_id>"
}
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | In Facilities, ensure the service category/issue has NO default priority and the health/safety flag IS enabled. Ensure priority 1 is enabled. | N/A — precondition |
| 2 | Send a non-emergency request to Thinker AI for the health/safety category. | SR is created successfully |
| 3 | Retrieve the created SR: `GET /v1/ServiceRequests/{srId}`. | Priority should be 1 (per health/safety fallback logic) |
| 4 | Verify `priorityNumber` in the response. | `priorityNumber` = 1 |

**Known Defect**: QA observed priority 3 (Routine) being assigned instead of 1 when health/safety flag is enabled. Verify this is now fixed.

---

### Test Case: TC-FUNC-005 — Fallback: No priority set, no health/safety flag → Default Priority 3

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.05
- Priority (Microsoft.VSTS.Common.Priority): 1
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2685738, DefaultPriority, Fallback

Test Data (single-line):
- Custom.TestData: Category with no priority, no health/safety flag, priority 3 enabled

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
Precondition:
- Service category/issue has NO default priority.
- Health/safety flag is NOT enabled.
- Priority 3 IS enabled on the site.

Endpoint: POST Thinker AI
Body:
{
  "message": "The deck needs washing",
  "emergency": false,
  "siteId": "<valid_site_id>",
  "unitId": "<valid_unit_id>",
  "residentId": "<valid_resident_id>"
}
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Ensure category has no default priority, health/safety flag is disabled, and priority 3 is enabled. | N/A — precondition |
| 2 | Send a non-emergency request to Thinker AI. | SR is created successfully |
| 3 | Retrieve the created SR: `GET /v1/ServiceRequests/{srId}`. | Priority = 3 ("Routine" or equivalent) |
| 4 | Verify `priorityNumber`. | `priorityNumber` = 3 |

---

### Test Case: TC-FUNC-006 — Fallback: Priority 1 & 3 disabled → Next available enabled priority

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.05
- Priority (Microsoft.VSTS.Common.Priority): 1
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2685738, FallbackPriority, DisabledPriorities

Test Data (single-line):
- Custom.TestData: Priorities 1 & 3 disabled, only priority 2 enabled

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
Precondition:
- Service category/issue has NO default priority.
- Health/safety flag is NOT enabled.
- Priority 1 is DISABLED on the site.
- Priority 3 is DISABLED on the site.
- Priority 2 (High) IS enabled.

Endpoint: POST Thinker AI
Body:
{
  "message": "The deck needs washing",
  "emergency": false,
  "siteId": "<valid_site_id>",
  "unitId": "<valid_unit_id>",
  "residentId": "<valid_resident_id>"
}
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | In Facilities site, disable priorities 1 and 3. Only priority 2 remains enabled. Category has no default priority. | N/A — precondition |
| 2 | Send a non-emergency request to Thinker AI. | SR is created successfully (no error message) |
| 3 | Retrieve the created SR: `GET /v1/ServiceRequests/{srId}`. | Priority = the next available enabled priority (e.g., priority 2 — "High") |
| 4 | Verify `priorityNumber` is not null. | `priorityNumber` = 2 |

**Known Defect**: QA observed an error message ("I'm sorry, I encountered a technical issue...") when priorities 1 & 3 are disabled. Verify the fallback to next available priority now works.

---

### Test Case: TC-FUNC-007 — SR details return correct priority fields (non-null)

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.05
- Priority (Microsoft.VSTS.Common.Priority): 1
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2685738, SRDetails, PriorityFields

Test Data (single-line):
- Custom.TestData: GET SR details after AI-created SR

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
Endpoint: GET /v1/ServiceRequests/{srId}
Expected fields in response:
  - priorityNumber: integer (not null)
  - priorityName/priorityDescription: string (not "U0000000007", not null)
  - work_order_id: integer (not null)
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Create an SR via Thinker AI with valid category and emergency=false. | SR created successfully |
| 2 | Retrieve SR details: `GET /v1/ServiceRequests/{srId}`. | HTTP 200 with full SR details |
| 3 | Verify `priorityNumber` is a valid integer (not null). | `priorityNumber` is populated (e.g., 1, 2, 3, etc.) |
| 4 | Verify `priorityName` / `priorityDescription` is a readable string. | Not null, not "U0000000007", matches expected priority name |
| 5 | Verify `work_order_id` is not null. | `work_order_id` is a valid integer |

**Known Defect**: QA observed `priorityNumber` = null, `priorityName` = "U0000000007" or null, and `work_order_id` = null. Verify these are now fixed.

---

### Test Case: TC-FUNC-008 — LOFT receives correct SR ID after chat-channel creation

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.05
- Priority (Microsoft.VSTS.Common.Priority): 1
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2685738, LOFT, SRId, Integration

Test Data (single-line):
- Custom.TestData: SR created via chat channel, verify SR ID returned to LOFT

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
Flow:
1. Resident submits maintenance request via chat (Resident AI).
2. Thinker AI creates SR in Facilities.
3. SR ID, priority, and work order data are returned to LOFT.

Expected: LOFT shows the correct SR ID (not garbled/missing).
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Ensure Resident AI chat channel is functional and connected to LOFT in SAT/DEV. | N/A — precondition |
| 2 | Submit a maintenance request via the Resident AI chat ("My dishwasher is leaking"). | SR is created in Facilities |
| 3 | Retrieve the SR ID from the Thinker AI response. | Valid SR ID returned |
| 4 | Check the LOFT EAWorkWindow for the corresponding SR entry. | SR ID is populated correctly (matches the ID from step 3) |
| 5 | Verify the priority shown in LOFT matches the expected priority. | Priority matches the category default or emergency setting |

**Known Defect**: QA observed SR ID not generating properly in LOFT after chat creation. Verify this is now fixed.

---

### Test Case: TC-POS-001 — Valid category with assigned priority (positive)

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.05
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Positive
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2685738, Positive, HappyPath

Test Data (single-line):
- Custom.TestData: Multiple categories with different assigned priorities

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
Test Matrix:
| Category/Issue           | Configured Priority | Emergency | Expected Priority |
|--------------------------|---------------------|-----------|-------------------|
| Plumbing > Leak          | High (2)            | false     | High (2)          |
| Electrical > Outlet      | Routine (3)         | false     | Routine (3)       |
| HVAC > No Heat           | Emergency (1)       | false     | Emergency (1)     |
| Plumbing > Leak          | High (2)            | true      | Emergency (1)     |
| General > Cleaning       | Low (4)             | false     | Low (4)           |
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | For each row in the test matrix, send a request to Thinker AI with the corresponding category and emergency flag. | SR created successfully |
| 2 | Retrieve each SR via `GET /v1/ServiceRequests/{srId}`. | Priority matches the "Expected Priority" column for each row |
| 3 | Verify `priorityNumber` and `priorityDescription` for each SR. | Fields are non-null and correctly populated |

---

### Test Case: TC-POS-002 — ServiceCategorization correctly lists SelfServiceEnabledFlag

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.05
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Positive
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2685738, SelfService, Positive

Test Data (single-line):
- Custom.TestData: Verify SelfServiceEnabledFlag for enabled and disabled categories

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | In Facilities, enable self-service for a category (e.g., Plumbing). | N/A — precondition |
| 2 | In Facilities, disable self-service for another category (e.g., Electrical). | N/A — precondition |
| 3 | Call `GET /v1/Settings/ServiceCategorization`. | HTTP 200 |
| 4 | Find the Plumbing category in the response. | `SelfServiceEnabledFlag` = true |
| 5 | Find the Electrical category in the response. | `SelfServiceEnabledFlag` = false |

---

### Test Case: TC-NEG-001 — Invalid/expired auth token on ServiceCategorization endpoint

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.05
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Negative
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2685738, Negative, Auth, ServiceCategorization

Test Data (single-line):
- Custom.TestData: GET /v1/Settings/ServiceCategorization with invalid/expired token

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Send GET request to `/v1/Settings/ServiceCategorization` with an expired or invalid bearer token. | HTTP 401 Unauthorized |
| 2 | Send GET request with no Authorization header. | HTTP 401 Unauthorized |
| 3 | Send GET request with a valid token but insufficient rights. | HTTP 403 Forbidden (or 401 per API convention) |

---

### Test Case: TC-NEG-002 — Non-existent category/issue in Thinker AI request

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.05
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Negative
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2685738, Negative, InvalidCategory

Test Data (single-line):
- Custom.TestData: Thinker AI request for a message that doesn't map to any valid category

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
Endpoint: POST Thinker AI
Body:
{
  "message": "asdfghjkl random nonsense xyz123",
  "emergency": false,
  "siteId": "<valid_site_id>",
  "unitId": "<valid_unit_id>",
  "residentId": "<valid_resident_id>"
}
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Send request to Thinker AI with a message that doesn't map to any known service category. | System handles gracefully (either asks for clarification or uses a default category) |
| 2 | If SR is created, retrieve details and check priority. | Priority follows fallback logic (default priority 3 or next available) |
| 3 | Verify no unhandled exceptions or error messages are returned to the user. | No "technical issue" error message |

---

### Test Case: TC-NEG-003 — All priorities disabled on a site

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.05
- Priority (Microsoft.VSTS.Common.Priority): 1
- Test Type (Custom.TestType): Negative
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2685738, Negative, AllPrioritiesDisabled

Test Data (single-line):
- Custom.TestData: Site with all priorities disabled

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | In Facilities, disable ALL priorities for the site (if possible). | N/A — precondition |
| 2 | Send a non-emergency request to Thinker AI. | System returns a user-friendly error or handles gracefully (NOT an unhandled exception) |
| 3 | Verify the error message is meaningful. | Message does not say "technical issue" — provides actionable guidance |

---

### Test Case: TC-REG-001 — Existing SR creation flow still works (no category priority changes)

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.05
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Regression
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2685738, Regression, SRCreation

Test Data (single-line):
- Custom.TestData: Standard SR creation via Thinker AI (no special priority configuration)

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Ensure default Facilities site configuration (standard priorities, categories). | N/A — precondition |
| 2 | Create an SR via Thinker AI with a standard non-emergency request (e.g., "My sink is clogged"). | SR created successfully, HTTP 200 |
| 3 | Retrieve the SR: `GET /v1/ServiceRequests/{srId}`. | SR exists with valid priority, work_order_id, and all standard fields populated |
| 4 | Verify the response envelope structure (`model`, `statusCode`, `totalRecordCount`, `errorList`). | Envelope is intact, no unexpected errors |

---

### Test Case: TC-REG-002 — ServiceCategorization existing fields unchanged

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.05
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Regression
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2685738, Regression, ServiceCategorization, BackwardCompatibility

Test Data (single-line):
- Custom.TestData: Verify existing fields in /v1/Settings/ServiceCategorization still present and correct

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Call `GET /v1/Settings/ServiceCategorization`. | HTTP 200 |
| 2 | Verify existing fields are still present: `serviceCategoryId`, `serviceCategory`, `serviceItemId`, `serviceItem`, `serviceIssueId`, `serviceIssue`, `residentSeesBit`, `viewInContactCenterBit`. | All existing fields present with same data types and values as before the change |
| 3 | Verify new fields are added as additional fields (not replacing existing ones). | New fields (`priorityId`, `priorityDescription`, `priorityNumber`, `SelfServiceEnabledFlag`) are additive |

---

### Test Case: TC-REG-003 — Emergency flag behavior unchanged

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.05
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Regression
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2685738, Regression, Emergency

Test Data (single-line):
- Custom.TestData: Emergency=true still overrides all priority logic

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Send emergency=true request via Thinker AI for various categories (with and without default priorities). | SR created with Emergency priority in all cases |
| 2 | Verify the existing emergency detection (flooding, fire, gas leak keywords) still triggers correctly. | Emergency is correctly identified from natural language |
| 3 | Verify emergency=false does NOT assign Emergency priority. | Non-emergency requests use category-based priority logic |

---

### Test Case: TC-EDGE-001 — Category has health/safety flag AND a configured priority

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.05
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Edge Case
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2685738, EdgeCase, HealthSafety, ConfiguredPriority

Test Data (single-line):
- Custom.TestData: Category with both health/safety flag and priority configured

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Configure a category with BOTH health/safety flag enabled AND a default priority set (e.g., priority 2 - High). | N/A — precondition |
| 2 | Send a non-emergency request for this category. | SR created successfully |
| 3 | Retrieve SR and check priority. | Should use the explicitly configured priority (priority 2), since the explicit assignment takes precedence over the fallback chain |

---

### Test Case: TC-EDGE-002 — Multiple categories map to same priority

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.05
- Priority (Microsoft.VSTS.Common.Priority): 3
- Test Type (Custom.TestType): Edge Case
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2685738, EdgeCase, MultipleCategorySamePriority

Test Data (single-line):
- Custom.TestData: Two categories both configured as Priority 2

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Configure two different categories both with priority 2 (High). | N/A — precondition |
| 2 | Create SRs for both categories (non-emergency). | Both SRs created successfully |
| 3 | Verify both SRs have priority 2. | `priorityNumber` = 2 for both SRs |

---

### Test Case: TC-EDGE-003 — Priority changes in Facilities mid-session

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.05
- Priority (Microsoft.VSTS.Common.Priority): 3
- Test Type (Custom.TestType): Edge Case
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2685738, EdgeCase, PriorityChangeRealTime

Test Data (single-line):
- Custom.TestData: Change priority configuration between two SR submissions

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Set category "Plumbing > Leak" default priority to "High" (2). | N/A — precondition |
| 2 | Create SR via Thinker AI for "Plumbing > Leak". | SR created with priority 2 |
| 3 | Change configuration: set "Plumbing > Leak" priority to "Routine" (3). | N/A — mid-test change |
| 4 | Create another SR via Thinker AI for "Plumbing > Leak". | SR created with priority 3 (reflects updated configuration) |
| 5 | Verify `/v1/Settings/ServiceCategorization` reflects the change. | `priorityNumber` = 3 for the Plumbing > Leak category |

---

### Test Case: TC-EDGE-004 — Concurrent emergency and non-emergency for same category

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.05
- Priority (Microsoft.VSTS.Common.Priority): 3
- Test Type (Custom.TestType): Edge Case
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2685738, EdgeCase, ConcurrentRequests

Test Data (single-line):
- Custom.TestData: Same category, one emergency and one non-emergency

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Category "Plumbing > Leak" has default priority "High" (2). | N/A — precondition |
| 2 | Send emergency=true request for "Plumbing > Leak". | SR created with Emergency (priority 1) |
| 3 | Send emergency=false request for "Plumbing > Leak". | SR created with High (priority 2) |
| 4 | Verify the two SRs have different priorities. | First SR: priority 1; Second SR: priority 2 |

---

## Data / Environments

- **Primary project**: SpendAndAccounting
- **Area Path**: SpendAndAccounting\AI Team - FAC
- **Iteration Path**: SpendAndAccounting\PI 26.Q1\Sprint 26.05
- **Environments**:
  - DEV: https://dev-facilities-commonapi.realpage.com (Common API), Thinker AI Dev Swagger
  - SAT: https://sat-facilities-commonapi.realpage.com (Common API)
  - Service Request API (DEV): https://dev-facilities-srapi.realpage.com

## Exit Criteria

- All 18 Test Cases created and linked to User Story 2685738.
- All Test Cases executed or explicitly deferred with rationale.
- No open Critical/Major defects against in-scope stories.
- Known defects from QA comments (health/safety fallback, null priorityNumber, null work_order_id, LOFT SR ID, disabled priority fallback) have been verified as fixed or new defects filed.

## Test Case Summary

| ID | Title | Type | Priority |
|----|-------|------|----------|
| TC-FUNC-001 | ServiceCategorization API returns new priority fields | Functional | 1 |
| TC-FUNC-002 | Emergency request assigns Emergency priority | Functional | 1 |
| TC-FUNC-003 | Non-emergency uses category default priority | Functional | 1 |
| TC-FUNC-004 | Fallback: No priority set, health/safety flag → Priority 1 | Functional | 1 |
| TC-FUNC-005 | Fallback: No priority, no health/safety → Default Priority 3 | Functional | 1 |
| TC-FUNC-006 | Fallback: Priority 1 & 3 disabled → Next available | Functional | 1 |
| TC-FUNC-007 | SR details return correct priority fields (non-null) | Functional | 1 |
| TC-FUNC-008 | LOFT receives correct SR ID after chat creation | Functional | 1 |
| TC-POS-001 | Valid category with assigned priority (matrix) | Positive | 2 |
| TC-POS-002 | SelfServiceEnabledFlag correctly returned | Positive | 2 |
| TC-NEG-001 | Invalid/expired auth on ServiceCategorization | Negative | 2 |
| TC-NEG-002 | Non-existent category in Thinker AI request | Negative | 2 |
| TC-NEG-003 | All priorities disabled on a site | Negative | 1 |
| TC-REG-001 | SR creation flow still works (regression) | Regression | 2 |
| TC-REG-002 | ServiceCategorization existing fields unchanged | Regression | 2 |
| TC-REG-003 | Emergency flag behavior unchanged | Regression | 2 |
| TC-EDGE-001 | Health/safety flag AND configured priority | Edge Case | 2 |
| TC-EDGE-002 | Multiple categories same priority | Edge Case | 3 |
| TC-EDGE-003 | Priority changes mid-session | Edge Case | 3 |
| TC-EDGE-004 | Concurrent emergency and non-emergency, same category | Edge Case | 3 |
