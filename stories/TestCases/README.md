# AI Facilities Test Cases

This directory contains **detailed, QA-ready test cases** for the AI Facilities Platform. Each test case is designed to be imported into Azure DevOps Test Plans and executed by the QA team.

---

## 📋 Test Case Inventory

| Test Case ID | Test Case Name | Layer | Priority | API Verified | Status | File |
|--------------|----------------|-------|----------|--------------|--------|------|
| TBD | Hallucination Detection - API | API | P1 Critical | ✅ Yes (Feb 27, 2026) | ✏️ Draft | [hallucination_detection_api_testcase.md](hallucination_detection_api_testcase.md) |
| TBD | Hallucination Detection - UI | UI (Mobile + Web) | P1 Critical | ✅ Yes (Feb 27, 2026) | ✏️ Draft | [hallucination_detection_ui_testcase.md](hallucination_detection_ui_testcase.md) |

**Backend API:** Service Request Hydration API v1.0.0  
**API Endpoint:** `POST /hydrate`  
**Swagger Docs:** https://facilities-ai-sat.realpage.com/facilities-service-request-api/docs  
**OpenAPI Spec:** https://facilities-ai-sat.realpage.com/facilities-service-request-api/openapi.json

**Status Legend:**
- ✏️ **Draft** - Test case designed, pending QA review
- ✅ **Approved** - QA reviewed and approved, ready for execution
- 🚀 **Active** - Test case imported to Azure DevOps, in execution
- ✔️ **Completed** - Test executed and results documented

---

## 🎯 Test Case Categories

### 1. AI Quality & Safety (2 test cases)
Tests focused on AI-specific risks like hallucination, prompt injection, and model drift.

**Test Cases:**
- ✏️ Hallucination Detection - API (7 scenarios)
- ✏️ Hallucination Detection - UI (10 scenarios)

**Coming Soon:**
- Adversarial Prompt Injection (20+ scenarios)
- Model Drift Detection
- Semantic Consistency Testing
- Context Window Management
- AI Cost & Latency SLAs

### 2. Security & Privacy (0 test cases - coming soon)
Tests focused on multi-tenant isolation, PII protection, and authentication.

**Coming Soon:**
- Multi-Tenant Isolation
- Cross-Tenant Data Access Prevention
- OAuth Token Security & Expiration
- SQL Injection & XSS Prevention
- PII/PHI Data Handling

### 3. Performance & Load (0 test cases - coming soon)
Tests focused on AI response latency, concurrent users, and rate limiting.

**Coming Soon:**
- AI Response Latency SLA (p50, p95, p99)
- Concurrent Users (50, 100, 200)
- Rate Limiting & Throttling
- Cost Per Request Tracking

### 4. Integration & E2E (0 test cases - coming soon)
Tests focused on end-to-end flows across UI → API → Database → Mobile sync.

**Coming Soon:**
- Service Request Creation E2E Flow
- Voice Inspection E2E Flow
- Mobile-to-Web Sync
- Offline Mode & Sync Recovery

### 5. Accessibility (0 test cases - coming soon)
Tests focused on screen reader compatibility, keyboard navigation, and WCAG compliance.

**Coming Soon:**
- Screen Reader Compatibility (VoiceOver, TalkBack)
- Keyboard Navigation & Focus Management
- Color Contrast & ARIA Labels
- Voice Command Accessibility

---

## 📖 How to Use These Test Cases

### For QA Engineers:

1. **Review the test case** - Read the markdown file thoroughly
2. **Validate test data** - Confirm SAT environment access and test accounts
3. **Import to Azure DevOps:**
   - Create a new Test Case work item in TFS
   - Copy/paste sections from markdown into appropriate TFS fields:
     - Title → Test Case Title
     - Steps → Test Steps (with Actions and Expected Results)
     - Test Data → Test Data field or Parameters
     - Priority → Priority field
   - Link test case to Test Suite in Test Plan 2547158
4. **Execute the test** - Follow steps precisely and document results
5. **Log defects** - If test fails, create Bug work item and link to test case
6. **Update status** - Mark test as Passed/Failed in Test Hub

### For QA Lead (Ravi Kasani):

1. **Review test case design** - Validate test coverage and scenarios
2. **Approve test case** - Update status from Draft → Approved
3. **Assign to QA engineer** - Allocate test execution to team member (Pavan Kumar)
4. **Monitor execution** - Track progress in Test Plan 2547158 execution
5. **Review results** - Ensure pass/fail criteria applied correctly
6. **Escalate issues** - Report critical failures to AI dev team

### For Developers:

1. **Reference test cases** - Understand acceptance criteria before coding
2. **Review fail scenarios** - If test fails, check logs and debug
3. **Automation** - Use provided Python/TypeScript code samples to automate tests
4. **LangSmith integration** - Monitor AI quality metrics via LangSmith evaluators

---

## 🔗 Related Documents

- [**Manual Test Remediation Plan**](../MANUAL_TEST_REMEDIATION_PLAN.md) - QA Team action items
- [**QA Coverage Analysis**](../QA_COVERAGE_ANALYSIS.md) - Detailed gap analysis
- [**Test Coverage Gap Analysis**](../TEST_COVERAGE_GAP_ANALYSIS.md) - Coverage metrics
- [**Executive Summary**](../EXECUTIVE_SUMMARY.md) - High-level overview

---

## ✍️ Contributing New Test Cases

When creating new test cases, follow this structure:

### Required Sections:
1. **Test Case Metadata** (ID, Title, Type, Priority, Component, Layer)
2. **Test Objective** (what are you validating?)
3. **Test Environment** (SAT URLs, test data, devices)
4. **Test Data** (specific values, test accounts)
5. **Preconditions** (setup steps before execution)
6. **Test Steps & Expected Results** (detailed scenarios)
7. **Post-Conditions** (cleanup steps)
8. **Pass/Fail Criteria** (quantifiable thresholds)
9. **Automation Strategy** (can this be automated? how?)
10. **Related Test Cases** (links to dependent tests)
11. **Notes & Observations** (tips, known issues, future enhancements)

### File Naming Convention:
```
{test_category}_{short_description}_{layer}_testcase.md
```

Examples:
- `hallucination_detection_api_testcase.md`
- `hallucination_detection_ui_testcase.md`
- `prompt_injection_api_testcase.md`
- `multi_tenant_isolation_api_testcase.md`

### Best Practices:
- ✅ Use **real SAT environment data** (Site IDs, PMC IDs)
- ✅ Include **quantifiable pass/fail criteria** (no vague "observe the response")
- ✅ Add **automation code samples** (Python, TypeScript, etc.)
- ✅ Reference **actual API endpoints and payloads**
- ✅ Include **preconditions and test data setup**
- ✅ Add **screenshots or diagrams** for complex UI flows (in a `/screenshots` subfolder)
- ✅ Link to **LangSmith evaluators** for AI quality tests
- ❌ Avoid **HTML encoding issues** (use plain text, not `&amp;quot;`)
- ❌ Avoid **vague expected results** ("it should work")
- ❌ Avoid **missing test data** ("use a valid token")

---

## 📊 Test Case Metrics

| Metric | Current | Target | Status |
|--------|---------|--------|--------|
| **Total Test Cases** | 2 | 91+ | 🟡 2% |
| **Approved Test Cases** | 0 | 91+ | 🔴 0% |
| **Imported to Azure DevOps** | 0 | 91+ | 🔴 0% |
| **Executed Test Cases** | 0 | 91+ | 🔴 0% |
| **Automated Test Cases** | 0 | 50+ | 🔴 0% |

**Next Milestones:**
- [ ] QA review and approve Hallucination Detection tests (2 test cases)
- [ ] Import to Azure DevOps Test Plan 2547158 (2 test cases)
- [ ] Create 20+ Adversarial Prompt Injection test cases
- [ ] Create 18+ Security & Privacy test cases
- [ ] Create 5+ Performance & Load test cases
- [ ] Create 5+ Accessibility test cases

---

## 🚀 Quick Links

### Azure DevOps:
- [Test Plan 2547158 (AI- FAC Test Plan)](https://tfs.realpage.com/tfs/Realpage/SpendAndAccounting/_testPlans/execute?planId=2547158)
- [Test Plan 2547205 (AI FAC Execution Suite)](https://tfs.realpage.com/tfs/Realpage/SpendAndAccounting/_testPlans/execute?planId=2547205)

### Test Environments:
- **SAT:** https://facilities-ai-sat.realpage.com
- **PROD:** https://facilities-ai.realpage.com (⚠️ DO NOT TEST IN PROD)

### Documentation:
- **LangSmith Dashboard:** https://smith.langchain.com (AI quality metrics)
- **Test Data Wiki:** [TBD - QA to create]
- **API Documentation:** [TBD - link to Swagger/OpenAPI docs]

---

**Document Owner:** Dev Agent + QA Team  
**Created:** February 27, 2026  
**Last Updated:** February 27, 2026  
**Next Review:** After each new test case addition
