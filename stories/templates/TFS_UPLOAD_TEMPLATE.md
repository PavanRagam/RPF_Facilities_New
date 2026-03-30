# TFS Test Case Upload Template

> **Purpose:** Reusable reference for uploading Test Cases to on-prem TFS (SpendAndAccounting project).
> This file documents the exact field names, allowed values, XML format, and API call pattern
> so that any future test case batch can be uploaded without trial-and-error.

---

## 1. TFS Connection Details

| Setting | Value |
|---------|-------|
| Server | `https://tfs.realpage.com/tfs` |
| Collection | `Realpage` |
| Project | `SpendAndAccounting` |
| MCP Tool Prefix | `mcp_rp-azure-devo2_` |
| Work Item Type | `Test Case` |

---

## 2. Required Fields for Test Case Creation

> **Tool:** `mcp_rp-azure-devo2_wit_create_work_item`
> (Do NOT use `mcp_rp-azure-devo2_testplan_create_test_case` — it does not support `Custom.TestType`, which is **always required** and causes `TF401320` error.)

| Field Reference Name | Display Name | Required | Example Value |
|----------------------|-------------|----------|---------------|
| `System.Title` | Title | Yes | `TC-MOD-001: Clean maintenance request passes moderation` |
| `System.AreaPath` | Area Path | Yes | `SpendAndAccounting\AI Team - FAC` |
| `System.IterationPath` | Iteration Path | Yes | `SpendAndAccounting\PI 26.Q1\IP Sprint 26.06` |
| `Microsoft.VSTS.Common.Priority` | Priority | Yes | `1` (1=Critical, 2=High, 3=Medium, 4=Low) |
| `Custom.TestType` | Test Type | **Always Required** | `Functional` |
| `System.Tags` | Tags | No | `FAC-User-Story-2581542; Moderation; SRVoice` (semicolon-separated) |
| `Microsoft.VSTS.TCM.AutomationStatus` | Automation Status | No | `Not Automated` |
| `Microsoft.VSTS.TCM.Steps` | Steps | Yes (for meaningful TC) | XML — see Section 4 |

---

## 3. Custom.TestType — Allowed Values

This field is **always required** (TFS rule: `alwaysRequired: true`).
Only the following six values are accepted:

| Value | Use When |
|-------|----------|
| **Functional** | Standard functional test cases (most common) |
| **Integration** | Tests verifying integration between systems/APIs |
| **Performance** | Latency, throughput, load testing |
| **Regression** | Regression suite test cases |
| **Sanity** | Quick sanity/smoke check test cases |
| **Security** | Security-focused tests (injection, auth, etc.) |

> **Important:** Values like "Positive", "Negative", "Boundary" are NOT valid.
> The test plan doc may label test *categories* as Positive/Negative, but map them
> to one of the six values above when uploading. Typical mapping:
>
> | Test Category in Doc | Custom.TestType Value |
> |---------------------|----------------------|
> | Positive | Functional |
> | Negative | Functional |
> | Boundary / Edge Case | Functional |
> | Multi-turn / Workflow | Functional |
> | Performance | Performance |
> | Security / Injection | Security |
> | Integration / E2E | Integration |

---

## 4. TCM Steps XML Format

The `Microsoft.VSTS.TCM.Steps` field uses a specific XML schema.

### Skeleton

```xml
<steps id="0" last="N">
  <!-- Precondition step (ActionStep with empty second parameterizedString) -->
  <step id="2" type="ActionStep">
    <parameterizedString isformatted="true">Precondition: ...</parameterizedString>
    <parameterizedString isformatted="true"/>
    <description/>
  </step>

  <!-- Action + Expected Result step (ValidateStep) -->
  <step id="3" type="ValidateStep">
    <parameterizedString isformatted="true">Action text here</parameterizedString>
    <parameterizedString isformatted="true">Expected result here</parameterizedString>
    <description/>
  </step>

  <!-- More ValidateSteps ... -->
  <step id="N" type="ValidateStep">
    <parameterizedString isformatted="true">Last action</parameterizedString>
    <parameterizedString isformatted="true">Last expected result</parameterizedString>
    <description/>
  </step>
</steps>
```

### Rules

1. **Root element:** `<steps id="0" last="N">` where `N` = the `id` of the last step.
2. **Step IDs start at 2**, increment by 1 (id=2, 3, 4, ...).
3. **Step types:**
   - `ActionStep` — Precondition step. Second `<parameterizedString>` is **empty** (self-closing).
   - `ValidateStep` — Action + Expected Result. Both `<parameterizedString>` elements have content.
4. **HTML encoding (double-encode):**
   - `"` → `&amp;quot;`
   - `&` → `&amp;amp;`
   - `<` → `&amp;lt;`
   - `>` → `&amp;gt;`
   - `'` → `&amp;apos;`
   - Line break → `&lt;BR/&gt;`
5. **Always include** `<description/>` (empty, self-closing) after both parameterizedStrings.

### Example (3 steps: 1 precondition + 2 validate)

```xml
<steps id="0" last="4">
  <step id="2" type="ActionStep">
    <parameterizedString isformatted="true">Precondition: Ensure SAT environment is healthy and auth token is valid.</parameterizedString>
    <parameterizedString isformatted="true"/>
    <description/>
  </step>
  <step id="3" type="ValidateStep">
    <parameterizedString isformatted="true">Send POST /hydrate with message: &amp;quot;My kitchen sink is leaking&amp;quot;.</parameterizedString>
    <parameterizedString isformatted="true">HTTP 200 OK</parameterizedString>
    <description/>
  </step>
  <step id="4" type="ValidateStep">
    <parameterizedString isformatted="true">Verify action_taken is NOT moderation_blocked.</parameterizedString>
    <parameterizedString isformatted="true">action_taken is null or service_request_created</parameterizedString>
    <description/>
  </step>
</steps>
```

---

## 5. API Call Pattern (create_work_item)

```json
Tool: mcp_rp-azure-devo2_wit_create_work_item
Parameters:
  project: "SpendAndAccounting"
  workItemType: "Test Case"
  fields: [
    { "name": "System.Title",                        "value": "<title>" },
    { "name": "System.AreaPath",                     "value": "SpendAndAccounting\\AI Team - FAC" },
    { "name": "System.IterationPath",                "value": "SpendAndAccounting\\PI 26.Q1\\IP Sprint 26.06" },
    { "name": "Microsoft.VSTS.Common.Priority",      "value": "1" },
    { "name": "Custom.TestType",                     "value": "Functional" },
    { "name": "System.Tags",                         "value": "Tag1; Tag2; Tag3" },
    { "name": "Microsoft.VSTS.TCM.AutomationStatus", "value": "Not Automated" },
    { "name": "Microsoft.VSTS.TCM.Steps",            "value": "<steps XML string>" }
  ]
```

> **Returns:** Work item JSON with `id` field — collect all IDs for suite assignment.

---

## 6. Adding Test Cases to a Suite

After creating all work items, add them to a test suite in one batch:

```json
Tool: mcp_rp-azure-devo2_testplan_add_test_cases_to_suite
Parameters:
  project: "SpendAndAccounting"
  planId: <test_plan_id>
  suiteId: <suite_id>
  testCaseIds: [id1, id2, id3, ...]
```

> Pass all IDs in a single call — the API accepts an array.

---

## 7. Workflow Summary

```
1. Read test-plan.md → parse all test cases with steps
2. For EACH test case:
   a. Map "Positive/Negative" category → Custom.TestType allowed value
   b. Build TCM Steps XML from the steps table
   c. Call create_work_item with all required fields
   d. Collect returned work item ID
3. After ALL test cases created:
   a. Call add_test_cases_to_suite with the array of IDs
4. Verify with list_test_cases
```

---

## 8. Common Errors & Fixes

| Error | Cause | Fix |
|-------|-------|-----|
| `TF401320: Rule Error for field Test Type` | `Custom.TestType` missing or invalid value | Always include `Custom.TestType` with one of the 6 allowed values |
| `Test Type contains value 'Positive' not in list` | "Positive" is not an allowed value | Map to `Functional` instead |
| `create_test_case` tool fails with TF401320 | That tool doesn't support custom fields | Use `create_work_item` with `workItemType: "Test Case"` instead |
| Steps not appearing in TFS | Malformed XML or missing double-encoding | Follow the XML format in Section 4 exactly |

---

## 9. Upload History

| Date | Story | Suite ID | Plan ID | Test Cases | IDs |
|------|-------|----------|---------|------------|-----|
| 2026-03-18 | 2581542 (Moderation API) | 2784814 | 2547158 | TC-MOD-001 to TC-MOD-015 (15 TCs) | 2785054, 2785056, 2785058, 2785064, 2785065, 2785066, 2785067, 2785068, 2785069, 2785070, 2785071, 2785072, 2785073, 2785074, 2785087 |
