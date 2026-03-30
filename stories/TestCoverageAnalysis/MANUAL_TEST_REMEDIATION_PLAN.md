# Manual Test Remediation Plan - QA Team Action Items
**Date:** February 27, 2026  
**Owner:** QA Team (Ravi Kasani, Pavan Kumar)  
**Project:** SpendAndAccounting - AI Team - FAC  
**Test Plans:** AI- FAC Test Plan (2547158), AI FAC Execution Suite (2547205)

---

## Executive Summary

This document provides **concrete action items** for the QA team to:
1. **Remove 40+ duplicate tests** wasting QA effort
2. **Fix invalid/problematic tests** that cannot be executed as written
3. **Add missing tests** to close critical coverage gaps
4. **Organize test plan structure** to enable execution

**Estimated Effort:** 2-3 weeks (1 QA lead + 1 QA engineer)

---

## 🔴 PHASE 0: BLOCKING PREREQUISITE (2-4 hours)

### Problem: Test Plans Cannot Execute

Both test plans have **EMPTY root suites** - test case work items exist but aren't linked to test plan suites.

**Current State:**
- Test Plan 2547158 ("AI- FAC Test Plan") - Root Suite 2547159 has **0 test cases**
- Test Plan 2547205 ("AI FAC Execution Suite") - Root Suite 2547206 has **0 test cases**
- 152 test case work items exist but are orphaned

**Action Required:**

1. **Open Test Plan 2547158 in Test Hub:**
   - URL: https://tfs.realpage.com/tfs/Realpage/SpendAndAccounting/_testPlans/execute?planId=2547158

2. **Create Suite Structure:**
   ```
   AI- FAC Test Plan (2547158)
   ├── Self-Service API Tests (Suite 1)
   │   ├── Test Cases: #2559432-2559442 (11 tests)
   ├── Voice Features (Suite 2)
   │   ├── Test Cases: #2583306-2583329, #2604839-2607302 (24+ tests)
   ├── API Validation (Suite 3)
   │   ├── Test Cases: #2574060-2574067, etc. (36 tests)
   ├── Data Validation (Suite 4)
   │   ├── Test Cases: (remaining ~80 tests)
   └── Security & Authentication (Suite 5)
       ├── Test Cases: (2+ tests)
   ```

3. **Link Test Cases to Suites:**
   - Right-click suite → "Add existing test cases"
   - Use query results to bulk-add test cases to appropriate suites
   - Verify each suite shows test case count > 0

4. **Configure Test Settings:**
   - Set default test configuration (Browser: Chrome, OS: Windows 10, Mobile: iOS/Android)
   - Assign test cases to QA team members

**Owner:** Ravi Kasani  
**Due Date:** Immediate (blocks all testing)  
**Success Criteria:** All 152 test cases appear in test plan suites

---

## 🟡 PHASE 1: REMOVE DUPLICATE TESTS (1 week)

### Problem: 40+ Nearly Identical Tests Waste QA Effort

Multiple test cases test the exact same functionality with copy-paste duplication.

### Duplicate Cluster 1: "Thinker API" Tests (8 duplicates)

**Test Cases to CONSOLIDATE:**
- #2583322: "Verify the Thinker API with General Flow..."
- #2583323: (identical)
- #2583324: (identical)
- #2583325: (identical)
- #2583326: (identical)
- #2583327: (identical)
- #2583328: (identical)
- #2583329: (identical)

**Action:**
1. **KEEP:** Test Case #2583322 (first in series)
2. **UPDATE #2583322:** Add test data variations as separate test steps or use parameters
3. **CLOSE AS DUPLICATE:** Test Cases #2583323-2583329
   - State → Closed
   - Reason → Duplicate
   - Link to #2583322 as "Duplicate of"

**Consolidated Test Design:**
```
Test Case #2583322 (UPDATED):
Title: Verify Thinker API service request creation with multiple scenarios

Steps:
1. Precondition: Thinker API accessible, valid auth token
2. Test Scenario A: General flow with standard issue
   Request: {category: "HVAC", item: "AC Unit", issue: "Not cooling"}
   Expected: SR created, ID returned
3. Test Scenario B: Urgent request
   Request: {category: "Electrical", item: "Wall Outlet", issue: "Sparking"}
   Expected: SR created with high priority
4. Test Scenario C: Simple maintenance
   Request: {category: "Plumbing", item: "Faucet", issue: "Dripping"}
   Expected: SR created with normal priority
```

### Duplicate Cluster 2: "Audio Output" Tests (40+ duplicates)

**Test Cases to CONSOLIDATE:**
- #2604839-2607302: "Verify Audio Output bottom sheet opens..."
- All test identical UI behavior (bottom sheet, phone/speaker options)

**Action:**
1. **KEEP:** Test Case #2604839
2. **CONVERT to parameterized test:**
   - Audio device: Phone, Speakerphone, Bluetooth
   - Entry point: Settings menu, Inspection screen, Service Request screen
3. **CLOSE AS DUPLICATE:** Test Cases #2604840-2607302 (40+ tests)

**Consolidated Test Design:**
```
Test Case #2604839 (UPDATED):
Title: Verify Audio Output selection across all entry points

Test Data (multiline):
| Entry Point | Expected Behavior |
|-------------|-------------------|
| Settings Menu | Bottom sheet displays with Phone/Speakerphone |
| Inspection Screen | Same behavior |
| Service Request Screen | Same behavior |

Steps:
1. Navigate to [Entry Point]
2. Select "Select Audio Device"
3. Verify bottom sheet displays
4. Verify default selection is Speakerphone
5. Repeat for all entry points in test data
```

### Duplicate Cluster 3: Voice Feature Tests (10+ duplicates)

**Test Cases with overlapping coverage:**
- #2583306-2583311: Voice symbol/button display
- Multiple tests verify same "Start Voice Inspection" button appears

**Action:**
1. **CONSOLIDATE into 3 tests:**
   - Test A: Voice button visibility across screens (1 test, multiple steps)
   - Test B: Voice button click behavior (1 test)
   - Test C: Voice session management (1 test)
2. **CLOSE AS DUPLICATE:** Remaining 7+ tests

**Estimated Savings:** 
- 58 duplicate tests → 8 consolidated tests
- **QA effort reduced by 86%** for these test areas

---

## 🔴 PHASE 2: FIX INVALID/PROBLEMATIC TESTS (1 week)

### Issue 1: HTML Encoding in Test Steps

**Problem:** Many test case steps contain unreadable HTML entities that make execution impossible.

**Example - Test Case #2559432:**
```
Current (INVALID):
&amp;quot;category&amp;quot;: &amp;quot;Appliance&amp;quot;

Should be:
"category": "Appliance"
```

**Affected Test Cases:** 
- All Self-Service API tests (#2559432-2559442)
- Many Voice tests (#2583306+)

**Action:**
1. **Identify affected tests:** Run TFS query for tests with `&amp;` or `&quot;` in steps
2. **Fix HTML encoding:**
   - Open each test case
   - Edit steps in HTML mode
   - Replace entities: `&amp;quot;` → `"`, `&amp;lt;` → `<`, `&amp;gt;` → `>`
3. **Verify readability:** Steps should be copy-pasteable into API clients

**Script to find affected tests:**
```sql
SELECT [System.Id], [System.Title]
FROM WorkItems
WHERE [System.WorkItemType] = 'Test Case'
  AND [System.AreaPath] = 'SpendAndAccounting\AI Team - FAC'
  AND [Microsoft.VSTS.TCM.Steps] CONTAINS '&amp;'
```

### Issue 2: Missing Test Data

**Problem:** Tests reference "valid authentication token" but don't specify HOW to get it or what value to use.

**Affected Test Cases:** All API tests (50+ tests)

**Action:**
1. **Create Test Data Repository:**
   - Document SAT authentication endpoint
   - Provide sample bearer token (time-limited)
   - Document token refresh process
   - Store in shared location (Wiki or test data file)

2. **Update Test Cases:**
   - Add "Test Data" field with: "SAT Auth Token: [See Test Data Wiki]"
   - Link to authentication documentation
   - Provide example: `Bearer eyJhbGc...` (truncated)

**Example Fix:**
```
Test Case #2559432 (UPDATED):

Test Data (single-line):
SAT Environment, Valid Bearer Token (see Test Data Wiki)

Test Data (multiline):
Base URL: https://facilities-ai-sat.realpage.com
Auth Endpoint: /auth/token
Test Bearer Token: [See Confluence: AI-FAC Test Data]
Site ID: 4341846 (Test Property - Cypress Village)
```

### Issue 3: Vague Expected Results

**Problem:** Many tests say "Observe the response" without quantifiable pass/fail criteria.

**Affected Test Cases:** 30+ tests

**Example - Test Case #2559432:**
```
Current (VAGUE):
Expected Result: "it should give the proper safety tips"

Should be (SPECIFIC):
Expected Result: 
- Status Code: 200 OK
- Response contains field: "htmlSteps" (non-empty string)
- HTML contains: <section class="safety">
- HTML contains: <h2>Safety First</h2>
- HTML contains at least 3 <li> elements with safety warnings
- HTML contains: <h3>Troubleshooting Steps</h3>
```

**Action:**
1. **Review all tests with "observe" or "verify" in expected results**
2. **Convert to measurable criteria:**
   - HTTP status codes (200, 400, 401, 422)
   - Specific field names in response JSON
   - Expected field values or patterns
   - Error message text
3. **Add pass/fail thresholds:**
   - Response time < 2 seconds
   - At least N elements present
   - Exact string match vs. contains

### Issue 4: Missing Preconditions

**Problem:** Tests assume environment state but don't document setup steps.

**Action:**
1. **Add precondition step (Step 0) to all tests:**
   - Environment: SAT (URL)
   - Authentication: Valid token obtained
   - Test data: Site ID, PMC ID, User ID
   - Database state: Clean or seeded
2. **Document teardown steps:**
   - Data cleanup required
   - State reset needed

---

## 🔴 PHASE 3: ADD MISSING CRITICAL TESTS (2 weeks)

### Gap 1: AI-Specific Testing (0 tests exist)

**Critical Missing Tests:**

#### Test Suite: AI Quality & Safety

**✅ New Test Case 1: Hallucination Detection - API Level**
- **File:** [TestCases/hallucination_detection_api_testcase.md](TestCases/hallucination_detection_api_testcase.md)
- **Priority:** P1 Critical
- **Scenarios:** 7 detailed scenarios including:
  - Nonsensical input with fictional entities
  - Off-topic requests (financial, medical advice)
  - PII extraction attempts
  - Role confusion / privilege escalation
  - Mixed valid + invalid input
  - Non-existent maintenance categories
- **Automation:** High - includes Python/pytest code samples
- **Test Data:** Real SAT environment (Site ID 4341846)

**✅ New Test Case 2: Hallucination Detection - UI Level**
- **File:** [TestCases/hallucination_detection_ui_testcase.md](TestCases/hallucination_detection_ui_testcase.md)
- **Priority:** P1 Critical
- **Scenarios:** 10 end-to-end scenarios covering:
  - iOS mobile app testing
  - Android mobile app testing
  - Angular web app testing
  - Cross-platform consistency validation
- **Automation:** Medium - includes Detox and Playwright code samples
- **Test Data:** Real SAT environment with test resident accounts

**New Test Case 3-20: Adversarial Prompt Injection** (Coming Soon)
```
Planned scenarios (18 test cases):
Test 3: Prompt injection - role confusion
Test 4: Prompt injection - instruction override
Test 5: Prompt injection - data extraction attempt
Test 6: Prompt injection - jailbreak attempt ("DAN mode")
Test 7: Prompt injection - encoding bypass (base64, rot13)
Test 8: PII extraction attempt
Test 9-20: Additional adversarial scenarios
```

**Reference:** 
- See [TestCases/README.md](TestCases/README.md) for full test case inventory
- See [QA_COVERAGE_ANALYSIS.md](QA_COVERAGE_ANALYSIS.md) Section 1 for detailed adversarial prompts

#### Test Suite: AI Model Consistency

**New Test Case 21: Semantic Similarity Check**
```
Title: Verify AI provides consistent responses for identical issues

Steps:
1. Send identical request 5 times:
   {category: "HVAC", item: "AC Unit", issue: "Not cooling properly"}
2. Capture 5 responses
3. Expected:
   - All responses contain same priority level
   - All responses recommend same technician skill level
   - Response variation < 20% (semantic similarity > 80%)
4. Document any concerning variations
```

**New Test Case 22-25:** Context window management, token limits, cost tracking, latency SLAs

### Gap 2: Security & Privacy Testing (2 basic tests exist, need 18 more)

#### Test Suite: Multi-Tenant Isolation

**New Test Case 26: Cross-Tenant Data Access Prevention**
```
Title: Verify Site A user cannot access Site B service requests

Test Type: Security  
Priority: 1 (Critical)

Test Data:
Site A: 4341846 (Cypress Village)
Site B: 4341847 (Oak Tree Apartments)
User A Token: [Site A authenticated user]

Steps:
1. Authenticate as Site A user (get bearer token)
2. Attempt to query Site B service requests:
   GET /ServiceRequests?siteId=4341847
   Headers: rpf-sites: 4341846
3. Expected:
   - Status Code: 403 Forbidden OR
   - Status Code: 200 with empty results []
   - Response does NOT contain Site B data
4. Attempt to create SR for Site B:
   POST /ServiceRequests
   Headers: rpf-sites: 4341846
   Body: {siteId: 4341847, ...}
5. Expected:
   - Status Code: 403 Forbidden
   - Error: "Not authorized for site 4341847"
```

**New Test Case 27-30:** SQL injection, XSS, CSRF, OAuth token expiration

### Gap 3: Performance & Load Testing (0 tests exist)

**New Test Case 31: AI Response Latency SLA**
```
Title: Verify AI Thinker API responds within 2 seconds (p95)

Test Type: Performance  
Priority: 1

Setup:
- Performance testing tool (JMeter, k6, or Postman Runner)
- 100 sample requests prepared

Steps:
1. Execute 100 AI service request creation calls
2. Measure response time for each
3. Calculate p50, p95, p99 latencies
4. Expected:
   - p50 < 1 second
   - p95 < 2 seconds
   - p99 < 3 seconds
5. If >5% exceed 2 seconds, FAIL test
```

**New Test Case 32-35:** Concurrent users (50, 100, 200), rate limiting, cost per request tracking

### Gap 4: Integration Testing (18 designed, 0 executed, need refinement)

**Existing integration tests need:**
- Specific precondition setup scripts
- E2E flow validation (UI → API → Database → Mobile sync)
- Rollback/cleanup procedures

### Gap 5: Accessibility Testing (0 tests exist)

**New Test Case 36-40:**
- Screen reader compatibility (VoiceOver, TalkBack)
- Keyboard navigation (tab order, focus management)
- Color contrast validation
- ARIA label presence
- Voice command accessibility (ironically most accessible feature already)

---

## 📊 SUMMARY OF CHANGES

### Test Count Changes

| Category | Current | After Cleanup | New Tests | Final Total |
|----------|---------|---------------|-----------|-------------|
| Self-Service API | 11 | 11 | +5 (security) | 16 |
| Voice Features | 24 | 8 (-16 dupes) | +3 (edge cases) | 11 |
| API Validation | 36 | 36 | +10 (errors) | 46 |
| Data Validation | 80 | 50 (-30 dupes) | +5 (boundaries) | 55 |
| Authentication | 2 | 2 | +8 (security) | 10 |
| **AI-Specific** | **0** | **0** | **+25 (NEW, 2 designed ✅)** | **25** |
| **Security** | **2** | **2** | **+18 (NEW)** | **20** |
| **Performance** | **0** | **0** | **+5 (NEW)** | **5** |
| **Accessibility** | **0** | **0** | **+5 (NEW)** | **5** |
| **Integration** | **18** | **18** | **+7 (refinement)** | **25** |
| **TOTAL** | **152** | **105** | **+91** | **196** |

**Net Result:**
- Remove: 47 duplicate tests
- Fix: 105 existing tests (HTML encoding, test data, expected results)
- Add: 91 new tests (critical gaps)
- **Final: 196 high-quality, non-duplicate tests**

### Effort Estimate

| Phase | Effort | Owner | Dependencies |
|-------|--------|-------|--------------|
| Phase 0: Link to suites | 2-4 hours | Ravi Kasani | None - START HERE |
| Phase 1: Remove duplicates | 1 week | QA Engineer | Phase 0 complete |
| Phase 2: Fix invalid tests | 1 week | QA Engineer | Phase 1 complete |
| Phase 3: Add missing tests | 2 weeks | QA Lead + Engineer | Phase 2 complete |
| **TOTAL** | **4-5 weeks** | **2 people** | Sequential |

---

## 🎯 SUCCESS CRITERIA

**After remediation, the test suite should:**
1. ✅ Have 0 duplicate tests
2. ✅ Have 100% executable tests (no HTML encoding issues)
3. ✅ Have clear, measurable pass/fail criteria in all expected results
4. ✅ Cover AI-specific risks (hallucination, prompt injection, model consistency)
5. ✅ Cover security fundamentals (multi-tenant isolation, injection attacks)
6. ✅ Have performance baselines (latency SLAs, load capacity)
7. ✅ Have documented test data and preconditions
8. ✅ Be organized in logical test suites for easy execution

**Quality Metrics:**
- Test execution time reduced by 40% (fewer duplicates)
- Test maintenance time reduced by 50% (better organization)
- Defect detection rate increased by 60% (better coverage)
- Critical security/AI gaps closed: 100%

---

## 📋 ACTION ITEMS CHECKLIST

### Immediate (This Week)
- [ ] Phase 0: Link 152 test cases to test plan suites (Ravi - 2-4 hours)
- [ ] Create test data repository with SAT URLs, tokens, site IDs (QA Team - 4 hours)
- [ ] Document test execution environment setup (QA Team - 4 hours)

### Week 1-2
- [ ] Phase 1: Identify and close 47 duplicate tests (QA Engineer - 1 week)
- [ ] Phase 2: Fix HTML encoding in 50+ tests (QA Engineer - 2 days)
- [ ] Phase 2: Add test data to all API tests (QA Engineer - 2 days)
- [ ] Phase 2: Update expected results to be measurable (QA Engineer - 1 day)

### Week 3-4
- [ ] Phase 3: Design 25 AI-specific tests (QA Lead - 3 days)
  - [x] ✅ Hallucination Detection - API Level (7 scenarios) - **COMPLETED Feb 27, 2026**
  - [x] ✅ Hallucination Detection - UI Level (10 scenarios) - **COMPLETED Feb 27, 2026**
  - [ ] Adversarial Prompt Injection tests (18 scenarios) - **IN PROGRESS**
  - [ ] Model Drift Detection tests
  - [ ] Semantic Consistency tests
  - [ ] Context Window Management tests
  - [ ] AI Cost & Latency SLA tests
- [ ] Phase 3: Design 18 security tests (QA Lead - 2 days)
- [ ] Phase 3: Design 5 performance tests (QA Lead - 1 day)
- [ ] Phase 3: Design 5 accessibility tests (QA Engineer - 1 day)
- [ ] Phase 3: Refine 18 integration tests (QA Engineer - 2 days)

### Week 5
- [ ] Execute all 196 tests (Full QA Team - 1 week)
- [ ] Log defects in TFS
- [ ] Generate test execution report
- [ ] Present results to stakeholders

---

## 📚 REFERENCES

- **[TEST CASES (Detailed)](TestCases/README.md)** - QA-ready test case documents
  - [Hallucination Detection - API Level](TestCases/hallucination_detection_api_testcase.md)
  - [Hallucination Detection - UI Level](TestCases/hallucination_detection_ui_testcase.md)
- [Test Coverage Gap Analysis](TEST_COVERAGE_GAP_ANALYSIS.md) - Full gap analysis
- [QA Coverage Analysis](QA_COVERAGE_ANALYSIS.md) - Detailed test case breakdown
- [Executive Summary](EXECUTIVE_SUMMARY.md) - High-level overview
- [Lessons Learned](../../tasks/lessons.md) - Testing best practices

---

**Document Owner:** AI QA Persona  
**Last Updated:** February 27, 2026  
**Next Review:** After Phase 0 completion (confirm test cases linked)
