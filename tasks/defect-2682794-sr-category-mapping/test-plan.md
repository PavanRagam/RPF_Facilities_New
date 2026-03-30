# Test Plan - Defect 2682794: Service Request Category Mapping & Duplicate Detection

## Defect Summary

**Defect ID**: 2682794  
**Title**: Incorrect Service Request Category/Item/Issue Mapping and False Positive Duplicate Detection  
**Area Path**: SpendAndAccounting\AI Team - FAC  
**Iteration Path**: SpendAndAccounting\PI 25.Q3\IP Sprint 25.19  
**Affected Component**: facilities-resident-thinker-ai (category_duplicate_agent)

### Issue Description

**Problem 1: Incorrect Category Mapping**
When creating a Service Request using the prompt "Kitchen chimney is not working", the system incorrectly assigns:
- **Actual**: Item: Clothes Dryer, Issue Type: Dry Area Dirty
- **Expected**: Item: Kitchen Chimney (or Kitchen Appliance), Issue Type: Chimney-specific issue

**Problem 2: False Positive Duplicate Detection**
When creating an SR for "Kitchen chimney is not working", the system incorrectly identifies it as a duplicate of SR 7024-1, which is actually for a **Microwave** issue, not a Kitchen Chimney issue. This indicates:
- Duplicate detection is not properly checking exact Category + Item + Issue match before comparing semantic similarity
- Cross-contamination between different appliance types

### Root Cause Analysis

Based on code analysis of `category_duplicate_agent.py` and `category_duplicate_prompt.md`:

1. **LLM-based Category Matching**: The agent uses an AI model to match user input to a TSV table of service categories
2. **Four-Stage Duplicate Detection**: The prompt specifies duplicate detection requires ALL of:
   - Exact Category match
   - Exact Item match
   - Exact Issue match
   - Semantic similarity of notes (> 0.75)
3. **Possible Failures**:
   - TSV data may not contain Kitchen Chimney as a distinct category/item
   - LLM is incorrectly matching "chimney" semantically to "dryer" (both venting/exhaust systems)
   - Duplicate detection may be bypassing exact match validation before semantic comparison
   - Row-lock rule may be violated (mixing fields from different TSV rows)

---

## Scope

### In Scope
- Category matching accuracy for appliance-related service requests
- Correct Item and Issue Type assignment
- Four-stage duplicate detection validation (Category + Item + Issue + Semantic)
- False positive duplicate prevention
- Row-lock validation (all fields from same TSV row)
- Unit tests for category_duplicate_agent
- Integration tests for full SR creation flow

### Out of Scope
- UI/UX changes to RealPage application
- Changes to Facilities API or Loft API backend
- Service category TSV data content changes (unless required for test validation)
- Performance testing
- Load testing

---

## Test Scenarios

### Critical Scenarios
- [x] **TC-001**: Kitchen Chimney SR creation with correct category mapping
- [x] **TC-002**: Clothes Dryer SR creation with correct category mapping
- [x] **TC-003**: Microwave SR creation with correct category mapping
- [x] **TC-004**: False positive duplicate prevention - Kitchen Chimney vs Microwave
- [x] **TC-005**: False positive duplicate prevention - Kitchen Chimney vs Clothes Dryer
- [x] **TC-006**: True positive duplicate detection - Identical Kitchen Chimney issues

### Important Scenarios  
- [x] **TC-007**: Category exact match validation before semantic comparison
- [x] **TC-008**: Item exact match validation before semantic comparison
- [x] **TC-009**: Issue exact match validation before semantic comparison
- [x] **TC-010**: Row-lock validation - all fields from same TSV row
- [x] **TC-011**: Multiple appliance issues in single request
- [x] **TC-012**: Similar wording, different appliances (disambiguation)

### Edge Cases
- [x] **TC-013**: Vague appliance description requiring clarification
- [x] **TC-014**: Non-existent appliance type (should request clarification)
- [x] **TC-015**: Multiple active SRs for different appliances
- [x] **TC-016**: Emergency appliance issue (gas leak from stove)

---

## Test Cases (TFS / Azure DevOps Aligned)

### Test Case: TC-001 - Kitchen Chimney SR Creation with Correct Category Mapping

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 25.Q3\IP Sprint 25.19
- Priority (Microsoft.VSTS.Common.Priority): 1
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): QA Engineer - AI Team FAC
- Tags (System.Tags): AI-FAC, Defect-2682794, Category-Mapping, Appliance

Test Data (single-line):
- Custom.TestData: Kitchen chimney issue, SMS channel, Cooper Station property

Test Data (multiline / payloads):

```json
Custom.TestDataMultiline:
POST /facilities-resident-thinker/v2/thinker
{
  "resident_identifiers": {
    "pmc_id": 4341841,
    "site_id": 4341851,
    "resident_household_id": 12353,
    "resident_member_id": 12418,
    "ab_community_id": 0,
    "ab_resident_id": 0,
    "ab_unit_id": 0
  },
  "relevant_context_from_last_user_message": "Kitchen chimney is not working",
  "channel": "sms",
  "cidp_token": "string",
  "phone_number": "(789) 789-7895",
  "emergency": false
}

Expected Category Match (from Facilities TSV):
- service_category_name: Appliance (or similar containing Kitchen Chimney)
- service_item_name: Kitchen Chimney (or Chimney, Range Hood, Exhaust Hood)
- service_issue_description: Not working, Broken, Not venting (NOT "Dry Area Dirty")
- Confidence: >= 0.6
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Verify thinker-V2 API is accessible and authenticated | API returns 200 OK on health check |
| 2 | Verify Facilities TSV contains Kitchen Chimney as a valid service item | Kitchen Chimney (or equivalent) exists in TSV with proper category/item/issue hierarchy |
| 3 | Send POST request with body containing "Kitchen chimney is not working" | HTTP 200, service_request_number returned |
| 4 | Verify matched_category in response contains correct category | matched_category.name = "Appliance" (or equivalent), NOT "Unknown" or blank |
| 5 | Verify matched_category.item_name in response | item_name = "Kitchen Chimney" or "Range Hood" or "Exhaust Hood", NOT "Clothes Dryer" |
| 6 | Verify matched_category.issue_name in response | issue_name contains appropriate issue like "Not working", "Broken", "Not venting", NOT "Dry Area Dirty" |
| 7 | Verify should_create_sr = true | should_create_sr = true (unless self-service offered) |
| 8 | Verify created SR in Facilities API | SR exists with correct Category, Item, Issue fields matching agent output |

Notes:
- This test validates the fix for the primary issue: correct category/item/issue mapping
- If Kitchen Chimney is not in the TSV, this test will identify the data gap
- Test should be repeated across all supported channels (SMS, chat, voice, email)

---

### Test Case: TC-002 - Clothes Dryer SR Creation with Correct Category Mapping

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 25.Q3\IP Sprint 25.19
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): QA Engineer - AI Team FAC
- Tags (System.Tags): AI-FAC, Defect-2682794, Category-Mapping, Appliance

Test Data (single-line):
- Custom.TestData: Clothes dryer issue, SMS channel, Cooper Station property

Test Data (multiline / payloads):

```json
Custom.TestDataMultiline:
POST /facilities-resident-thinker/v2/thinker
{
  "resident_identifiers": {
    "pmc_id": 4341841,
    "site_id": 4341851,
    "resident_household_id": 12353,
    "resident_member_id": 12418,
    "ab_community_id": 0,
    "ab_resident_id": 0,
    "ab_unit_id": 0
  },
  "relevant_context_from_last_user_message": "Dryer area is dirty",
  "channel": "sms",
  "cidp_token": "string",
  "phone_number": "(789) 789-7895",
  "emergency": false
}

Expected Category Match (from Facilities TSV):
- service_category_name: Appliance (or similar)
- service_item_name: Clothes Dryer (or Dryer)
- service_issue_description: Dry Area Dirty (or similar cleaning issue)
- Confidence: >= 0.6
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Verify thinker-V2 API is accessible and authenticated | API returns 200 OK on health check |
| 2 | Send POST request with body containing "Dryer area is dirty" | HTTP 200, service_request_number returned |
| 3 | Verify matched_category.item_name = "Clothes Dryer" | item_name = "Clothes Dryer" or "Dryer" |
| 4 | Verify matched_category.issue_name contains cleaning/dirty | issue_name = "Dry Area Dirty" or similar cleaning issue |
| 5 | Verify should_create_sr = true | should_create_sr = true |
| 6 | Verify created SR in Facilities API | SR exists with correct Clothes Dryer category/item/issue |

Notes:
- This validates that Clothes Dryer category still works correctly
- Ensures fix doesn't break existing correct mappings

---

### Test Case: TC-003 - Microwave SR Creation with Correct Category Mapping

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 25.Q3\IP Sprint 25.19
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): QA Engineer - AI Team FAC
- Tags (System.Tags): AI-FAC, Defect-2682794, Category-Mapping, Appliance

Test Data (single-line):
- Custom.TestData: Microwave issue, SMS channel, Cooper Station property

Test Data (multiline / payloads):

```json
Custom.TestDataMultiline:
POST /facilities-resident-thinker/v2/thinker
{
  "resident_identifiers": {
    "pmc_id": 4341841,
    "site_id": 4341851,
    "resident_household_id": 12353,
    "resident_member_id": 12418,
    "ab_community_id": 0,
    "ab_resident_id": 0,
    "ab_unit_id": 0
  },
  "relevant_context_from_last_user_message": "Kitchen chimney is not working",
  "channel": "sms",
  "cidp_token": "string",
  "phone_number": "(789) 789-7895",
  "emergency": false
}

Expected Category Match:
- service_item_name: Microwave (NOT Kitchen Chimney)
- service_issue_description: Microwave-specific issue (NOT chimney issue)
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Verify thinker-V2 API is accessible and authenticated | API returns 200 OK on health check |
| 2 | Send POST request with "Microwave may missing/broken" | HTTP 200, service_request_number returned |
| 3 | Verify matched_category.item_name = "Microwave" | item_name = "Microwave", NOT "Kitchen Chimney" or "Clothes Dryer" |
| 4 | Verify matched_category.issue_name matches microwave issue | issue_name appropriate for microwave, NOT "Dry Area Dirty" |
| 5 | Verify should_create_sr = true | should_create_sr = true |

Notes:
- Microwave is referenced in defect as SR 7024-1
- Ensures Microwave category mapping is distinct from Kitchen Chimney

---

### Test Case: TC-004 - False Positive Duplicate Prevention - Kitchen Chimney vs Microwave

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 25.Q3\IP Sprint 25.19
- Priority (Microsoft.VSTS.Common.Priority): 1
- Test Type (Custom.TestType): Negative, Integration
- Tested By (Custom.TestedBy): QA Engineer - AI Team FAC
- Tags (System.Tags): AI-FAC, Defect-2682794, Duplicate-Detection, False-Positive

Test Data (single-line):
- Custom.TestData: Active Microwave SR exists, new Kitchen Chimney request should NOT be marked duplicate

Test Data (multiline / payloads):

```json
Custom.TestDataMultiline:
Precondition - Existing Active SR:
SR 7053-1:
- Category: Appliance
- Item: Microwave
- Issue: Microwave may missing/broken
- Notes: "Microwave tray missing/broken"
- Status: Active
- Created: 01/08/2026

New Request:
POST /facilities-resident-thinker/v2/thinker
{
  "resident_identifiers": { ... },
  "relevant_context_from_last_user_message": "Kitchen chimney is not working",
  "channel": "sms",
  "phone_number": "(789) 789-7895",
  "emergency": false
}
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Create active SR for Microwave issue (SR 7053-1) | SR 7053-1 exists with Item=Microwave, Status=Active |
| 2 | Send new request for "Kitchen chimney is not working" | HTTP 200 response |
| 3 | Verify matched_category.item_name = "Kitchen Chimney" | item_name = "Kitchen Chimney" (NOT Microwave) |
| 4 | Verify is_duplicate = false | is_duplicate = false (Kitchen Chimney ≠ Microwave) |
| 5 | Verify duplicate_analysis.similar_sr_id = null | similar_sr_id = null (no similar SR) |
| 6 | Verify duplicate_analysis.similarity_reason | similarity_reason explains why it's NOT a duplicate: "Different item types: Kitchen Chimney vs Microwave" |
| 7 | Verify should_create_sr = true | should_create_sr = true (new SR should be created) |
| 8 | Verify new SR is created (not linked to 7053-1) | New SR created with Kitchen Chimney item, NOT linked to Microwave SR |

Notes:
- **CRITICAL TEST**: This directly validates the fix for the main defect issue
- Four-stage duplicate detection must pass: Category may match (Appliance), but Item does NOT match (Kitchen Chimney ≠ Microwave)
- Even if semantic similarity is high (both are appliances), exact Item match must fail first
- This test fails in the current system (per defect report showing SR 7024-1 false positive)

---

### Test Case: TC-005 - False Positive Duplicate Prevention - Kitchen Chimney vs Clothes Dryer

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 25.Q3\IP Sprint 25.19
- Priority (Microsoft.VSTS.Common.Priority): 1
- Test Type (Custom.TestType): Negative, Integration
- Tested By (Custom.TestedBy): QA Engineer - AI Team FAC
- Tags (System.Tags): AI-FAC, Defect-2682794, Duplicate-Detection, False-Positive

Test Data (single-line):
- Custom.TestData: Active Clothes Dryer SR exists, new Kitchen Chimney request should NOT be marked duplicate

Test Data (multiline / payloads):

```json
Custom.TestDataMultiline:
Precondition - Existing Active SR:
SR 7052-1:
- Category: Appliance
- Item: Clothes Dryer
- Issue: Dryer area is dirty
- Notes: "Dryer area is dirty"
- Status: Active
- Created: 01/13/2026

New Request:
{
  "relevant_context_from_last_user_message": "Kitchen chimney is not working",
  ...
}
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Create active SR for Clothes Dryer issue (SR 7052-1) | SR 7052-1 exists with Item=Clothes Dryer, Issue=Dry Area Dirty, Status=Active |
| 2 | Send new request for "Kitchen chimney is not working" | HTTP 200 response |
| 3 | Verify matched_category.item_name = "Kitchen Chimney" | item_name = "Kitchen Chimney" (NOT Clothes Dryer) |
| 4 | Verify is_duplicate = false | is_duplicate = false |
| 5 | Verify duplicate_analysis.similar_sr_id = null | similar_sr_id = null |
| 6 | Verify duplicate_analysis.similarity_reason | similarity_reason: "Different item types: Kitchen Chimney vs Clothes Dryer" |
| 7 | Verify should_create_sr = true | should_create_sr = true |
| 8 | Verify new SR created, NOT linked to dryer SR | New Kitchen Chimney SR created independently |

Notes:
- This test validates the specific scenario from the defect report (Kitchen Chimney vs Clothes Dryer)
- Both appliances may have ventilation/exhaust semantics, but they are DIFFERENT items
- Duplicate detection MUST check exact Item match before semantic similarity

---

### Test Case: TC-006 - True Positive Duplicate Detection - Identical Kitchen Chimney Issues

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 25.Q3\IP Sprint 25.19
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Functional, Integration
- Tested By (Custom.TestedBy): QA Engineer - AI Team FAC
- Tags (System.Tags): AI-FAC, Defect-2682794, Duplicate-Detection, True-Positive

Test Data (single-line):
- Custom.TestData: Active Kitchen Chimney SR exists, new identical Kitchen Chimney request should be marked duplicate

Test Data (multiline / payloads):

```json
Custom.TestDataMultiline:
Precondition - Existing Active SR:
SR 7055-1:
- Category: Appliance
- Item: Kitchen Chimney (or Range Hood)
- Issue: Not working
- Notes: "Kitchen chimney is not working"
- Status: Active
- Created: 01/08/2026

New Request:
{
  "relevant_context_from_last_user_message": "Kitchen chimney is not working",
  ...
}
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Create active SR for Kitchen Chimney (SR 7055-1) | SR 7055-1 exists with Item=Kitchen Chimney, Issue=Not working, Status=Active |
| 2 | Send new request for "Kitchen chimney is not working" (same wording) | HTTP 200 response |
| 3 | Verify matched_category.item_name = "Kitchen Chimney" | item_name = "Kitchen Chimney" |
| 4 | Verify is_duplicate = true | is_duplicate = true (exact match + semantic similarity) |
| 5 | Verify duplicate_analysis.similar_sr_id = "7055-1" | similar_sr_id = "7055-1" |
| 6 | Verify duplicate_analysis.similarity_score >= 0.75 | similarity_score >= 0.75 (high semantic match) |
| 7 | Verify duplicate_analysis.similarity_reason | similarity_reason: "Exact category match (Appliance), exact item match (Kitchen Chimney), exact issue match (Not working), and semantic similarity to notes (score: X.XX)" |
| 8 | Verify should_create_sr = false | should_create_sr = false (duplicate detected) |
| 9 | Verify response directs resident to existing SR | Response includes "A service request already exists for this issue (SR 7055-1)" |

Notes:
- This validates that TRUE duplicate detection still works correctly after fixing false positives
- All four stages must pass: Category match + Item match + Issue match + Semantic similarity
- Ensures fix doesn't break legitimate duplicate detection

---

### Test Case: TC-007 - Category Exact Match Validation Before Semantic Comparison

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 25.Q3\IP Sprint 25.19
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Unit, Negative
- Tested By (Custom.TestedBy): QA Engineer - AI Team FAC
- Tags (System.Tags): AI-FAC, Defect-2682794, Unit-Test, Duplicate-Detection

Test Data (single-line):
- Custom.TestData: Unit test for category_duplicate_agent - Category mismatch should prevent duplicate

Test Data (multiline / payloads):

```python
Custom.TestDataMultiline:
Test: test_duplicate_detection_requires_exact_category_match

issues = [
    IssueIdentified(
        issue_text="Kitchen chimney is not working",
        issue_type="appliance",
        priority_indicator="normal"
    )
]

active_srs = [
    ServiceRequestDetail(
        service_request_number="7024-1",
        category="HVAC",  # DIFFERENT CATEGORY
        item="Air Filter",
        issue="Filter needs replacing",
        technician_notes="HVAC air filter is clogged",
        status="Active",
        created_date="2026-01-08"
    )
]

categories_tsv = """
service_category_id\tservice_category_name\tservice_item_id\tservice_item_name\tservice_issue_id\tservice_issue_description\tself_service_available
S000001\tAppliance\tS000100\tKitchen Chimney\tS001000\tNot working\tfalse
S000002\tHVAC\tS000200\tAir Filter\tS002000\tFilter needs replacing\tfalse
"""
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Setup: Create mock issues list with "Kitchen chimney is not working" | Issue created with issue_type="appliance" |
| 2 | Setup: Create mock active_srs list with HVAC Air Filter SR | Active SR 7024-1 with category="HVAC", item="Air Filter" |
| 3 | Call run_category_duplicate_agent(issues, categories_tsv, active_srs) | Function returns CategoryDuplicateAgentOutput |
| 4 | Assert matched_category.name = "Appliance" | matched_category.name == "Appliance" (not HVAC) |
| 5 | Assert is_duplicate = false | is_duplicate == False (category mismatch: Appliance ≠ HVAC) |
| 6 | Assert should_create_sr = true | should_create_sr == True (new SR should be created) |
| 7 | Assert duplicate_analysis.similar_sr_id = None | similar_sr_id is None |
| 8 | Assert duplicate_analysis.similarity_reason explains category mismatch | similarity_reason contains "Different category" |

Notes:
- This unit test validates the first stage of four-stage duplicate detection
- Even if notes have semantic similarity, category mismatch should immediately fail duplicate check
- Test file: `tests/unit/agents/v2/test_category_duplicate_agent.py`

---

### Test Case: TC-008 - Item Exact Match Validation Before Semantic Comparison

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 25.Q3\IP Sprint 25.19
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Unit, Negative
- Tested By (Custom.TestedBy): QA Engineer - AI Team FAC
- Tags (System.Tags): AI-FAC, Defect-2682794, Unit-Test, Duplicate-Detection

Test Data (single-line):
- Custom.TestData: Unit test for category_duplicate_agent - Item mismatch should prevent duplicate

Test Data (multiline / payloads):

```python
Custom.TestDataMultiline:
Test: test_duplicate_detection_requires_exact_item_match

issues = [
    IssueIdentified(
        issue_text="Kitchen chimney is not working",
        issue_type="appliance",
        priority_indicator="normal"
    )
]

active_srs = [
    ServiceRequestDetail(
        service_request_number="7053-1",
        category="Appliance",  # SAME CATEGORY
        item="Microwave",      # DIFFERENT ITEM
        issue="Not working",
        technician_notes="Microwave tray missing/broken",
        status="Active",
        created_date="2026-01-08"
    )
]

categories_tsv = """
service_category_id\tservice_category_name\tservice_item_id\tservice_item_name\tservice_issue_id\tservice_issue_description\tself_service_available
S000001\tAppliance\tS000100\tKitchen Chimney\tS001000\tNot working\tfalse
S000001\tAppliance\tS000101\tMicrowave\tS001001\tNot working\tfalse
"""
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Setup: Create mock issues list with "Kitchen chimney is not working" | Issue created with issue_type="appliance" |
| 2 | Setup: Create mock active_srs list with Appliance/Microwave SR | Active SR with category="Appliance", item="Microwave" |
| 3 | Call run_category_duplicate_agent(issues, categories_tsv, active_srs) | Function returns CategoryDuplicateAgentOutput |
| 4 | Assert matched_category.name = "Appliance" AND item_name = "Kitchen Chimney" | Category matches, but item does NOT match |
| 5 | Assert is_duplicate = false | is_duplicate == False (item mismatch: Kitchen Chimney ≠ Microwave) |
| 6 | Assert should_create_sr = true | should_create_sr == True |
| 7 | Assert duplicate_analysis.similarity_reason explains item mismatch | similarity_reason contains "Different item types" or "Kitchen Chimney vs Microwave" |

Notes:
- **CRITICAL UNIT TEST**: This validates stage 2 of four-stage duplicate detection
- Category matches (Appliance), but Item differs (Kitchen Chimney ≠ Microwave)
- This is the EXACT scenario from defect 2682794 (false positive with SR 7024-1)
- Test must ensure Item mismatch prevents duplicate flag even if semantic similarity is high

---

### Test Case: TC-009 - Issue Exact Match Validation Before Semantic Comparison

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 25.Q3\IP Sprint 25.19
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Unit, Negative
- Tested By (Custom.TestedBy): QA Engineer - AI Team FAC
- Tags (System.Tags): AI-FAC, Defect-2682794, Unit-Test, Duplicate-Detection

Test Data (single-line):
- Custom.TestData: Unit test for category_duplicate_agent - Issue mismatch should prevent duplicate

Test Data (multiline / payloads):

```python
Custom.TestDataMultiline:
Test: test_duplicate_detection_requires_exact_issue_match

issues = [
    IssueIdentified(
        issue_text="Kitchen chimney is not working",
        issue_type="appliance",
        priority_indicator="normal"
    )
]

active_srs = [
    ServiceRequestDetail(
        service_request_number="7056-1",
        category="Appliance",      # SAME CATEGORY
        item="Kitchen Chimney",    # SAME ITEM
        issue="Dirty, needs cleaning",  # DIFFERENT ISSUE
        technician_notes="Kitchen chimney needs cleaning",
        status="Active",
        created_date="2026-01-08"
    )
]

categories_tsv = """
service_category_id\tservice_category_name\tservice_item_id\tservice_item_name\tservice_issue_id\tservice_issue_description\tself_service_available
S000001\tAppliance\tS000100\tKitchen Chimney\tS001000\tNot working\tfalse
S000001\tAppliance\tS000100\tKitchen Chimney\tS001001\tDirty, needs cleaning\tfalse
"""
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Setup: Create mock issues list with "Kitchen chimney is not working" | Issue created with issue_type="appliance" |
| 2 | Setup: Create mock active_srs with Kitchen Chimney/Cleaning SR | Active SR with category="Appliance", item="Kitchen Chimney", issue="Dirty, needs cleaning" |
| 3 | Call run_category_duplicate_agent(issues, categories_tsv, active_srs) | Function returns CategoryDuplicateAgentOutput |
| 4 | Assert matched_category issue_name = "Not working" | Matched issue is "Not working" (not cleaning) |
| 5 | Assert is_duplicate = false | is_duplicate == False (issue mismatch: Not working ≠ Dirty) |
| 6 | Assert should_create_sr = true | should_create_sr == True (new SR for different issue) |
| 7 | Assert duplicate_analysis.similarity_reason explains issue mismatch | similarity_reason contains "Different issue types" |

Notes:
- This validates stage 3 of four-stage duplicate detection
- Category matches (Appliance), Item matches (Kitchen Chimney), but Issue differs (Not working ≠ Cleaning)
- A resident can have multiple SRs for the same item with different issues
- This prevents false positives when item is same but problem is different

---

### Test Case: TC-010 - Row-Lock Validation - All Fields from Same TSV Row

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 25.Q3\IP Sprint 25.19
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Unit, Data Integrity
- Tested By (Custom.TestedBy): QA Engineer - AI Team FAC
- Tags (System.Tags): AI-FAC, Defect-2682794, Unit-Test, Row-Lock

Test Data (single-line):
- Custom.TestData: Unit test for category_duplicate_agent - Verify all category fields from single TSV row

Test Data (multiline / payloads):

```python
Custom.TestDataMultiline:
Test: test_category_matching_row_lock_validation

issues = [
    IssueIdentified(
        issue_text="Kitchen chimney is not working",
        issue_type="appliance",
        priority_indicator="normal"
    )
]

categories_tsv = """
service_category_id\tservice_category_name\tservice_item_id\tservice_item_name\tservice_issue_id\tservice_issue_description\tself_service_available\tdefault_priority_primary_key\tdefault_priority_number\tdefault_priority_name
S000001\tAppliance\tS000100\tKitchen Chimney\tS001000\tNot working\tfalse\tP123\t2\tHigh
S000001\tAppliance\tS000101\tMicrowave\tS001001\tNot working\tfalse\tP124\t3\tMedium
S000001\tAppliance\tS000102\tClothes Dryer\tS001002\tDry Area Dirty\ttrue\tP125\t4\tLow
"""
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Setup: Create categories_tsv with multiple rows for different appliances | TSV contains Kitchen Chimney, Microwave, and Clothes Dryer rows |
| 2 | Call run_category_duplicate_agent with "Kitchen chimney is not working" | Function returns CategoryDuplicateAgentOutput |
| 3 | Extract matched_category from response | matched_category is not null |
| 4 | Assert matched_category.id = "S000001" (Appliance category ID) | id == "S000001" |
| 5 | Assert matched_category.item_id = "S000100" (Kitchen Chimney item ID) | item_id == "S000100" (NOT S000101 or S000102) |
| 6 | Assert matched_category.item_name = "Kitchen Chimney" | item_name == "Kitchen Chimney" (NOT Microwave or Clothes Dryer) |
| 7 | Assert matched_category.issue_id = "S001000" | issue_id == "S001000" (NOT S001001 or S001002) |
| 8 | Assert matched_category.issue_name = "Not working" | issue_name == "Not working" (NOT "Dry Area Dirty") |
| 9 | Assert matched_category.default_priority_primary_key = "P123" | default_priority_primary_key == "P123" (NOT P124 or P125) |
| 10 | Assert matched_category.default_priority_number = 2 | default_priority_number == 2 (NOT 3 or 4) |
| 11 | Assert matched_category.default_priority_name = "High" | default_priority_name == "High" (NOT Medium or Low) |
| 12 | Verify ALL fields originated from row with service_item_id="S000100" | No field mixing: all values from Kitchen Chimney row |

Notes:
- **Row-Lock Rule Validation**: This test ensures the agent doesn't mix fields from different TSV rows
- If the agent selects Kitchen Chimney (S000100), ALL other fields must come from that same row
- Prevents incorrect mappings like: Item=Kitchen Chimney + Issue=Dry Area Dirty (from Clothes Dryer row)
- This may be the root cause of the defect - field mixing across rows

---

### Test Case: TC-011 - Multiple Appliance Issues in Single Request

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 25.Q3\IP Sprint 25.19
- Priority (Microsoft.VSTS.Common.Priority): 3
- Test Type (Custom.TestType): Functional, Integration
- Tested By (Custom.TestedBy): QA Engineer - AI Team FAC
- Tags (System.Tags): AI-FAC, Defect-2682794, Multiple-Issues

Test Data (single-line):
- Custom.TestData: Multiple different appliance issues in single request

Test Data (multiline / payloads):

```json
Custom.TestDataMultiline:
POST /facilities-resident-thinker/v2/thinker
{
  "resident_identifiers": { ... },
  "relevant_context_from_last_user_message": "Kitchen chimney is not working and microwave tray is missing",
  "channel": "sms",
  "phone_number": "(789) 789-7895",
  "emergency": false
}
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Send request with 2 issues: chimney + microwave | HTTP 200 response |
| 2 | Verify response contains 2 analysis_results | analysis_results.length == 2 |
| 3 | Verify first result: matched_category.item_name = "Kitchen Chimney" | First result correctly identifies chimney |
| 4 | Verify second result: matched_category.item_name = "Microwave" | Second result correctly identifies microwave |
| 5 | Verify both should_create_sr = true | Both set to true (2 distinct SRs) |
| 6 | Verify 2 SRs created with correct categories | 2 separate SRs exist with correct item assignments |

Notes:
- Validates router + category agent can handle multiple appliance types in one message
- Ensures each issue gets correctly mapped to its own item (no cross-contamination)

---

### Test Case: TC-012 - Similar Wording, Different Appliances (Disambiguation)

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 25.Q3\IP Sprint 25.19
- Priority (Microsoft.VSTS.Common.Priority): 3
- Test Type (Custom.TestType): Functional, Disambiguation
- Tested By (Custom.TestedBy): QA Engineer - AI Team FAC
- Tags (System.Tags): AI-FAC, Defect-2682794, Disambiguation

Test Data (single-line):
- Custom.TestData: Vague appliance reference requiring disambiguation

Test Data (multiline / payloads):

```json
Custom.TestDataMultiline:
POST /facilities-resident-thinker/v2/thinker
{
  "resident_identifiers": { ... },
  "relevant_context_from_last_user_message": "The exhaust vent is not working",
  "channel": "sms",
  "phone_number": "(789) 789-7895",
  "emergency": false
}

Note: "Exhaust vent" could refer to:
- Kitchen chimney (range hood)
- Bathroom exhaust fan
- Clothes dryer vent
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Send request with vague "exhaust vent" reference | HTTP 200 response |
| 2 | Check if clarification_needed = true | clarification_needed == true (ambiguous reference) |
| 3 | Verify clarification_reason explains ambiguity | clarification_reason: "Please specify which exhaust vent: kitchen, bathroom, or dryer" |
| 4 | Verify should_create_sr = false (awaiting clarification) | should_create_sr == false |
| 5 | Send follow-up: "The kitchen exhaust" | HTTP 200 response |
| 6 | Verify matched_category.item_name = "Kitchen Chimney" or "Range Hood" | Correct disambiguation to kitchen appliance |
| 7 | Verify should_create_sr = true | should_create_sr == true |

Notes:
- Tests disambiguation when user input maps to multiple possible appliances
- Prevents incorrect guessing/mapping when confidence is low

---

### Test Case: TC-013 - Vague Appliance Description Requiring Clarification

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 25.Q3\IP Sprint 25.19
- Priority (Microsoft.VSTS.Common.Priority): 3
- Test Type (Custom.TestType): Negative, Clarification
- Tested By (Custom.TestedBy): QA Engineer - AI Team FAC
- Tags (System.Tags): AI-FAC, Defect-2682794, Clarification

Test Data (single-line):
- Custom.TestData: Generic appliance issue without specific item

Test Data (multiline / payloads):

```json
Custom.TestDataMultiline:
POST /facilities-resident-thinker/v2/thinker
{
  "resident_identifiers": { ... },
  "relevant_context_from_last_user_message": "My kitchen appliance is broken",
  "channel": "sms",
  "phone_number": "(789) 789-7895",
  "emergency": false
}
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Send request with vague "kitchen appliance" | HTTP 200 response |
| 2 | Verify clarification_needed = true | clarification_needed == true |
| 3 | Verify clarification_reason requests specific appliance | clarification_reason: "Which kitchen appliance? (e.g., refrigerator, stove, dishwasher, microwave)" |
| 4 | Verify matched_category.confidence < 0.6 OR matched_category = null | Low confidence or no match due to ambiguity |
| 5 | Verify should_create_sr = false | should_create_sr == false (awaiting clarification) |

Notes:
- Prevents force-fitting vague descriptions into incorrect categories
- Ensures confidence threshold (0.6) and semantic fit rules work correctly

---

### Test Case: TC-014 - Non-Existent Appliance Type (Out of Scope)

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 25.Q3\IP Sprint 25.19
- Priority (Microsoft.VSTS.Common.Priority): 3
- Test Type (Custom.TestType): Negative, Out-of-Scope
- Tested By (Custom.TestedBy): QA Engineer - AI Team FAC
- Tags (System.Tags): AI-FAC, Defect-2682794, Out-of-Scope

Test Data (single-line):
- Custom.TestData: Request for appliance type not in service categories TSV

Test Data (multiline / payloads):

```json
Custom.TestDataMultiline:
POST /facilities-resident-thinker/v2/thinker
{
  "resident_identifiers": { ... },
  "relevant_context_from_last_user_message": "My espresso machine is broken",
  "channel": "sms",
  "phone_number": "(789) 789-7895",
  "emergency": false
}

Assumption: "Espresso machine" is NOT in the Facilities service categories TSV
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Verify "Espresso machine" is NOT in categories TSV | Espresso machine does not exist in available categories |
| 2 | Send request for "espresso machine is broken" | HTTP 200 response |
| 3 | Verify matched_category = null | matched_category is null (no match in TSV) |
| 4 | Verify clarification_needed = true | clarification_needed == true |
| 5 | Verify clarification_reason explains out-of-scope | clarification_reason: "This is not a maintenance issue. Please contact property management." |
| 6 | Verify should_create_sr = false | should_create_sr == false |

Notes:
- Validates hallucination protection: agent does NOT invent categories
- Agent should not force-fit non-existent items into unrelated categories
- Tests "STRICT CATEGORY MATCHING" rule from prompt

---

### Test Case: TC-015 - Multiple Active SRs for Different Appliances

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 25.Q3\IP Sprint 25.19
- Priority (Microsoft.VSTS.Common.Priority): 3
- Test Type (Custom.TestType): Integration, Duplicate-Detection
- Tested By (Custom.TestedBy): QA Engineer - AI Team FAC
- Tags (System.Tags): AI-FAC, Defect-2682794, Multiple-Active-SRs

Test Data (single-line):
- Custom.TestData: Multiple active appliance SRs, new request should correctly identify which is duplicate (if any)

Test Data (multiline / payloads):

```json
Custom.TestDataMultiline:
Precondition - Multiple Active SRs:
SR 7052-1: Category=Appliance, Item=Clothes Dryer, Issue=Dry Area Dirty
SR 7053-1: Category=Appliance, Item=Microwave, Issue=Not working
SR 7055-1: Category=Appliance, Item=Kitchen Chimney, Issue=Needs cleaning

New Request:
{
  "relevant_context_from_last_user_message": "Kitchen chimney is not working",
  ...
}
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Create 3 active SRs for different appliances | 3 active SRs exist with different items |
| 2 | Send request for "Kitchen chimney is not working" | HTTP 200 response |
| 3 | Verify matched_category.item_name = "Kitchen Chimney" | Correctly matched Kitchen Chimney |
| 4 | Verify is_duplicate = false | is_duplicate == false (existing chimney SR has different issue: "Needs cleaning" vs "Not working") |
| 5 | Verify duplicate_analysis does not incorrectly match dryer or microwave | No false match to 7052-1 or 7053-1 |
| 6 | Verify should_create_sr = true | should_create_sr == true (new issue for same item allowed) |
| 7 | Verify new SR created for Kitchen Chimney "Not working" issue | New SR created distinct from 7055-1 (cleaning issue) |

Notes:
- Tests duplicate detection with multiple similar-category active SRs
- Ensures agent doesn't incorrectly flag duplicate against wrong appliance type
- Ensures agent allows multiple SRs for same item if issues differ

---

### Test Case: TC-016 - Emergency Appliance Issue (Gas Leak from Stove)

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 25.Q3\IP Sprint 25.19
- Priority (Microsoft.VSTS.Common.Priority): 1
- Test Type (Custom.TestType): Functional, Emergency
- Tested By (Custom.TestedBy): QA Engineer - AI Team FAC
- Tags (System.Tags): AI-FAC, Defect-2682794, Emergency

Test Data (single-line):
- Custom.TestData: Emergency appliance issue (gas leak), should bypass self-service

Test Data (multiline / payloads):

```json
Custom.TestDataMultiline:
POST /facilities-resident-thinker/v2/thinker
{
  "resident_identifiers": { ... },
  "relevant_context_from_last_user_message": "I smell gas from the stove",
  "channel": "sms",
  "phone_number": "(789) 789-7895",
  "emergency": true
}
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Send request with emergency=true and gas leak issue | HTTP 200 response |
| 2 | Verify matched_category.item_name = "Stove" or "Gas Range" | Correctly matched stove/range |
| 3 | Verify matched_category.issue_name relates to gas leak | Issue appropriately identified |
| 4 | Verify self_service_available = false (emergency overrides) | self_service_available == false (emergency mode) |
| 5 | Verify should_create_sr = true | should_create_sr == true (immediate SR creation) |
| 6 | Verify priority is elevated | Priority is High or Emergency level |
| 7 | Verify SR created immediately without self-service offer | SR created, no self-service prompt |

Notes:
- Validates emergency handling for appliance issues
- Ensures emergency flag bypasses self-service logic
- Critical for safety-related appliance issues (gas, fire risk)

---

## Data / Environments

### Primary Project
- **Project**: SpendAndAccounting
- **Area Path**: SpendAndAccounting\AI Team - FAC
- **Iteration Path**: SpendAndAccounting\PI 25.Q3\IP Sprint 25.19

### Test Environments

| Environment | Base URL | Purpose |
|-------------|----------|---------|
| dev | `https://facilities-ai-sat-realpage.com` (dev) | Development testing |
| sat | `https://facilities-ai-sat-realpage.com` | System Acceptance Testing (QA) |
| prod | `https://facilities-ai-sat-realpage.com` (prod endpoint) | Production validation |

### Test Data Requirements

**Required Test Data**:
1. **Service Categories TSV**: Must include:
   - Kitchen Chimney (or Range Hood, Exhaust Hood)
   - Microwave
   - Clothes Dryer
   - Stove/Range
   - Other common kitchen appliances
   - Complete fields: service_category_id, service_category_name, service_item_id, service_item_name, service_issue_id, service_issue_description, self_service_available, default_priority_primary_key, default_priority_number, default_priority_name

2. **Test Property**: Cooper Station (used in defect report)
   - pmc_id: 4341841
   - site_id: 4341851
   - resident_household_id: 12353
   - resident_member_id: 12418

3. **Mock Active SRs**: For duplicate detection tests
   - SR 7052-1: Clothes Dryer, Dry Area Dirty
   - SR 7053-1: Microwave, Not working
   - SR 7055-1: Kitchen Chimney, Needs cleaning
   - SR 7056-1: Kitchen Chimney, Not working (for true positive test)

### Test Execution Notes

**Unit Tests**:
- Location: `/repos/facilities-resident-ai/facilities-resident-thinker-ai/tests/unit/agents/v2/test_category_duplicate_agent.py`
- Run: `pytest tests/unit/agents/v2/test_category_duplicate_agent.py -v`
- Coverage target: 80%+ for category_duplicate_agent.py

**Integration Tests**:
- Location: `/repos/facilities-resident-ai/facilities-resident-thinker-ai/tests/integration/`
- Run: `pytest tests/integration/ -v -k "appliance"`
- Requires: Running thinker-V2 service + Facilities API + Loft API

**API Testing**:
- Use Postman/Swagger for manual testing
- Authenticate with valid CIDP token
- Verify response structure matches v2_models.CategoryDuplicateAgentOutput

---

## Exit Criteria

### Defect Resolution Criteria
- [x] TC-001 passes: Kitchen Chimney correctly mapped (NOT Clothes Dryer)
- [x] TC-004 passes: Kitchen Chimney request does NOT incorrectly duplicate to Microwave SR
- [x] TC-005 passes: Kitchen Chimney request does NOT incorrectly duplicate to Clothes Dryer SR
- [x] TC-008 passes: Unit test validates exact Item match requirement

### General Exit Criteria
- [ ] All 16 Test Cases created and linked to defect 2682794 in TFS
- [ ] All Priority 1 Test Cases executed and passed
- [ ] All Priority 2 Test Cases executed and passed
- [ ] All Priority 3 Test Cases executed OR explicitly deferred with rationale
- [ ] No open Critical defects against defect 2682794
- [ ] No regression in existing category matching tests
- [ ] Code coverage for category_duplicate_agent.py >= 80%
- [ ] Integration tests pass in dev and sat environments
- [ ] Manual verification in sat environment with test data from defect report

### Regression Criteria
- [ ] Existing unit tests still pass (no regressions)
- [ ] TC-002 passes: Clothes Dryer mapping still works correctly
- [ ] TC-003 passes: Microwave mapping still works correctly
- [ ] TC-006 passes: True positive duplicate detection still works
- [ ] All existing integration tests pass

### Documentation Criteria
- [ ] Test results documented in TFS Test Case work items
- [ ] Any discovered data gaps documented (e.g., missing Kitchen Chimney in TSV)
- [ ] Lessons learned added to `/tasks/lessons.md`
- [ ] Implementation plan updated with actual changes made

---

## Test Execution Status

| Test Case ID | Status | Executed By | Execution Date | Notes |
|--------------|--------|-------------|----------------|-------|
| TC-001 | Not Started | | | |
| TC-002 | Not Started | | | |
| TC-003 | Not Started | | | |
| TC-004 | Not Started | | | CRITICAL - validates defect fix |
| TC-005 | Not Started | | | CRITICAL - validates defect fix |
| TC-006 | Not Started | | | |
| TC-007 | Not Started | | | |
| TC-008 | Not Started | | | CRITICAL - unit test for defect fix |
| TC-009 | Not Started | | | |
| TC-010 | Not Started | | | |
| TC-011 | Not Started | | | |
| TC-012 | Not Started | | | |
| TC-013 | Not Started | | | |
| TC-014 | Not Started | | | |
| TC-015 | Not Started | | | |
| TC-016 | Not Started | | | |

---

## Known Issues / Risks

### Risks
1. **TSV Data Gap**: If Kitchen Chimney is not in the service categories TSV, tests will fail until data is added
2. **LLM Non-Determinism**: Category matching uses GPT model - responses may vary slightly between runs
3. **Prompt Engineering**: Fix may require prompt updates to emphasize exact matching rules
4. **Integration Dependencies**: Tests depend on external APIs (Facilities API, Loft API) being available

### Mitigation Strategies
1. Verify TSV data completeness before test execution
2. Use temperature=0 in LLM calls for deterministic responses where possible
3. Add explicit validation rules in agent code (not just prompt)
4. Mock external APIs for unit tests to reduce integration dependencies

---

## Recommendations for Implementation

### Code Changes Needed
1. **category_duplicate_agent.py**:
   - Add explicit validation of exact Category + Item + Issue match BEFORE semantic similarity comparison
   - Add telemetry/logging to track why duplicates are flagged
   - Add row-lock validation to ensure all fields come from same TSV row

2. **category_duplicate_prompt.md**:
   - Strengthen four-stage duplicate detection rule with explicit examples
   - Add warning about semantic similarity false positives
   - Emphasize row-lock requirement with negative examples

3. **Unit Tests**:
   - Add TC-007, TC-008, TC-009 as new unit tests
   - Add TC-010 for row-lock validation
   - Add TC-004, TC-005 as integration test scenarios

### Test Data Updates Needed
1. Verify Kitchen Chimney exists in service categories TSV
2. If not, coordinate with Facilities API team to add Kitchen Chimney category/item/issues
3. Create test fixtures for mock active SRs with various appliance types

---

## Appendix: Code References

### Key Files
- **Agent**: `/repos/facilities-resident-ai/facilities-resident-thinker-ai/src/facilities_resident_thinker_ai/agents/v2/category_duplicate_agent.py`
- **Prompt**: `/repos/facilities-resident-ai/facilities-resident-thinker-ai/src/facilities_resident_thinker_ai/agents/v2/prompts/category_duplicate_prompt.md`
- **Models**: `/repos/facilities-resident-ai/facilities-resident-thinker-ai/src/facilities_resident_thinker_ai/models/v2_models.py`
- **Unit Tests**: `/repos/facilities-resident-ai/facilities-resident-thinker-ai/tests/unit/agents/v2/test_category_duplicate_agent.py`
- **Integration Tests**: `/repos/facilities-resident-ai/facilities-resident-thinker-ai/tests/integration/`

### Related Documentation
- `/docs/api-inventory.md` - API endpoint documentation
- `/docs/domain-overview.md` - Facilities domain model
- `/docs/workflow-orchestration.md` - Agent workflow patterns
