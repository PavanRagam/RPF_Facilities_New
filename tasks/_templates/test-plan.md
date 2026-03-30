# Test Plan

## Scope

## Test Scenarios
- [ ] Scenario 1
- [ ] Scenario 2

## Test Cases (TFS / Azure DevOps Aligned)

For each scenario, define one or more Test Cases using the structure below. This aligns with the on-prem SpendAndAccounting Test Case work item fields (System.*, Microsoft.VSTS.Common.*, Custom.*, Microsoft.VSTS.TCM.*).

### Test Case: {System.Title}

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: {System.AreaPath}
- Iteration Path: {System.IterationPath}
- Priority (Microsoft.VSTS.Common.Priority): {1-4}
- Test Type (Custom.TestType): {e.g., Functional, Integration, Regression}

> **Allowed values for Custom.TestType:** `Functional`, `Integration`, `Performance`, `Regression`, `Sanity`, `Security`.
> Values like "Positive" or "Negative" are test categories — map them to one of the above when uploading.
> See [TFS Upload Template](../../stories/templates/TFS_UPLOAD_TEMPLATE.md) for full upload guide, TCM Steps XML format, and error fixes.
- Tested By (Custom.TestedBy): {role or person}
- Tags (System.Tags): {comma-separated tags, e.g., AI-FAC, API}

Test Data (single-line):
- Custom.TestData: {short summary or "None"}

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
{include representative JSON bodies, query parameters, or other detailed data as needed}
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | {precondition, e.g., "API endpoint is accessible, valid authentication token."} | {usually blank or N/A} |
| 2 | {request or interaction, e.g., "Send POST request with body: {...}"} | {status code and/or response assertion} |
| 3 | {follow-up / observation if needed} | {detailed expected response body or side effect} |

Notes:
- Mirror wording and structure from existing AI Team - FAC Test Cases where practical.
- Create separate Test Cases for materially different behaviors (happy path, missing fields, invalid types, unauthorized, etc.).

## Data / Environments

- Primary project: SpendAndAccounting
- Typical Area Path: SpendAndAccounting\\AI Team - FAC
- Iteration Path: {e.g., SpendAndAccounting\\PI 25.Q3\\IP Sprint 25.19}
- Environment(s): {dev/sat/prod and relevant base URLs; see ai-docs/api-inventory.md}

## Exit Criteria

- All planned Test Cases created and linked to their stories.
- All Test Cases executed or explicitly deferred with rationale.
- No open Critical/Major defects against in-scope stories.
