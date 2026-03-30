# Lessons

Use this file to record meta-lessons about how you and AI assistants collaborate effectively in this repo.

Template entry:
- Date:
- Situation:
- What worked:
- What to change next time:

---

- Date: 2026-03-04
- Situation: I documented the Kafka publish trigger as “Service Request created”, and the user corrected it to “Work Order created”.
- What worked:
	- Updating the implementation plan immediately once corrected.
- What to change next time:
	- Explicitly confirm domain terminology up front (Service Request vs Work Order) and write the trigger in terms of the persisted identifier (`workOrderId`) to avoid ambiguity.
	- When acceptance criteria mention both terms, treat them as potentially different lifecycle events until verified.

- Date: 2026-03-04
- Situation: While attempting to retrieve an on-prem Azure DevOps work item, I accidentally created new Task work items.
- What worked:
	- Detecting the mistake quickly once IDs were created.
- What to change next time:
	- **Never perform write operations (create/update/link/comment) in Azure DevOps unless the user explicitly requests it.**
	- For connectivity checks, use read-only operations only (e.g., `wit_get_work_item` on a known ID).
	- If a write is ever needed, ask for an explicit “yes, create/update” confirmation first.

- Date: 2026-03-05
- Situation: Creating work item mockups/wireframes in Azure DevOps Custom.MockUps field
- What worked:
	- **HTML-based wireframes** render perfectly in Azure DevOps custom fields
	- ASCII art wireframes in `<pre>` tags show screen layouts clearly
	- Styled divs with borders make sections visually distinct
	- Lists (numbered/bulleted) work well for navigation flows and user journeys
- What to change next time:
	- **AVOID external diagram services** like mermaid.ink - they frequently fail with "unknown diagram error" or don't render in Azure DevOps due to security restrictions on external images
	- **Use HTML directly**: Combine `<div>` styling, `<pre>` ASCII art, lists, and headings to create clear wireframes
	- **Structure for wireframes**: (1) Navigation Structure (lists/hierarchy), (2) User Flow (numbered steps with nested bullets), (3) Screen Layout (ASCII art in `<pre>` tags), (4) Key Properties (bulleted technical details)
	- This approach is more reliable, loads faster, and doesn't depend on external services

- Date: 2026-03-02
- Situation: On-prem TFS / Azure DevOps MCP Configuration and Test Management System Access
- What worked:
	- **CRITICAL**: The correct MCP tool prefix for on-prem TFS is `mcp_rp-azure-devo2_` (NOT `mcp_rp-azure-devo_`)
	- **MCP Server Configuration** in `~/Library/Application Support/Code/User/mcp.json`:
		- Server name: `rp-azure-devops-onprem`
		- Organization: `Realpage`
		- Base URL: `https://tfs.realpage.com/tfs`
		- Requires valid PAT token scoped to SpendAndAccounting project
	- **Work Item Tools** (use `mcp_rp-azure-devo2_` prefix):
		- `wit_get_work_item` - Get work items from on-prem TFS
		- `wit_create_work_item` - Create work items
		- `wit_get_query_results_by_id` - Run saved queries
		- `wit_get_work_items_batch_by_ids` - Batch retrieve work items
	- **Test Management System Tools** (use `mcp_rp-azure-devo2_` prefix):
		- `testplan_list_test_plans` - Retrieves test plans with metadata (name, dates, owners, root suite IDs)
		- `testplan_list_test_cases` - Retrieves test cases within a test plan/suite
		- `testplan_create_test_case` - Create test cases in TFS
		- `testplan_add_test_cases_to_suite` - Link test cases to test plan suites
	- **Test Case Field Naming Conventions** (discovered via saved query inspection):
		- `System.Title`, `System.State`, `System.AreaPath`, `System.IterationPath`
		- `Microsoft.VSTS.Common.Priority`, `Microsoft.VSTS.TCM.Steps`, `Microsoft.VSTS.TCM.AutomationStatus`
		- `Custom.TestType`, `Custom.TestData`, `Custom.TestDataMultiline`, `Custom.TestedBy`
	- **Test Plan Metadata to Check**:
		- `testPlan.rootSuite.testCaseCount` - **CRITICAL**: Shows how many test cases are actually linked (vs. how many exist as work items)
		- `testPlan.state` - Active vs. Inactive
		- `testPlan.startDate` and `testPlan.endDate` - Execution window
		- `testPlan.owner.displayName` - Ownership/accountability
		- Test cases in "Design" state = never executed (0% execution rate)
- What to change next time:
	- **ALWAYS use `mcp_rp-azure-devo2_` prefix for ALL on-prem TFS operations**
	- **Use `mcp_rp-azure-devo_` prefix for cloud Azure DevOps** (https://dev.azure.com/Realpage-Azure) operations
	- **When starting a session, test connection immediately** by pulling a known work item (e.g., work item 2682794)
	- **If getting `null` or `401` responses, verify:**
		1. Using correct tool prefix (`mcp_rp-azure-devo2_` for on-prem)
		2. PAT token is not expired
		3. Project name is correct (SpendAndAccounting)
	- **When designing test case formats:**
		- Ask the user for the project name, area path, and any saved query names they rely on
		- Use Azure DevOps tools to fetch a small sample of work items or query results before designing prompts or formats
		- Base QA persona's markdown output shape directly on the fields and example values returned by those queries
		- Capture field naming conventions here and in relevant persona prompts so future sessions do not need to rediscover them
	- **When investigating test execution, always check:**
		1. Do test plans exist? (use `testplan_list_test_plans`)
		2. Do test cases exist as work items? (use `wit_get_work_items_batch_by_ids` or queries)
		3. **Are test cases linked to test plan suites?** (check `rootSuite.testCaseCount`)
		4. What is the execution state? (Design = not executed, Active = in progress, etc.)
	- **Empty test plans are a common issue:**
		- Test infrastructure may be created (plans, suites) but test cases never associated
		- This blocks test execution until manual linking is performed
		- Document as "Phase 0" blocking prerequisite in any test strategy
		- Don't assume test plans can execute just because they exist
		- Verify actual test case count in suites before reporting execution metrics

---

- Date: 2026-02-26
- Situation: Understanding the split between on-prem and cloud Azure DevOps for test infrastructure in Facilities AI.
- What we learned:
	- **On-Prem Azure DevOps (TFS: https://tfs.realpage.com/tfs/Realpage/SpendAndAccounting):**
		- Contains ALL manual test plans, test suites, and test cases (152 test cases)
		- Used for test planning, test case design, and manual test execution tracking
		- Test cases in "Design" state with 0% execution means no manual QA has been performed yet
		- This is the source of truth for WHAT should be tested (requirements-based testing)
	- **Cloud Azure DevOps (https://dev.azure.com/Realpage-Azure/SpendAndAccounting):**
		- Contains ALL repositories (facilities-service-request-mcp-server, facilities-ai-inspection, etc.)
		- Contains ALL pipelines (PR verification, build-and-deploy, coverage analysis)
		- Contains ALL automated test execution (pytest unit tests, evaluators, integration tests)
		- This is where HOW testing is automated (developer-driven testing)
	- **The Gap:**
		- No formal linkage between on-prem test cases and cloud automated tests
		- Manual test plans (on-prem) ≠ Automated test execution (cloud)
		- Test coverage metrics exist in two disconnected systems
		- PR approvals in cloud Azure DevOps cannot reference test case execution from on-prem TFS
- What worked:
	- Using git commands to analyze cloud repos locally instead of Azure DevOps API (avoids connection confusion)
	- Analyzing both systems independently to understand complementary coverage
	- Creating separate analysis documents for each system (QA_COVERAGE_ANALYSIS.md for on-prem, CLOUD_QA_PR_TEST_ANALYSIS.md for cloud)
- What to change next time:
	- **Always clarify which Azure DevOps instance** when user mentions "Azure DevOps" or "TFS"
	- **Document the split explicitly** in any test coverage analysis - don't assume they're integrated
	- **Consider traceability solutions:**
		- Option 1: Add test case IDs (e.g., "TFS-2583322") to automated test docstrings in cloud repos
		- Option 2: Use work item links in PR descriptions (e.g., "Covers test cases: #2583322, #2583360")
		- Option 3: Create Azure DevOps Query that joins work items from on-prem with PRs from cloud (if possible)
		- Option 4: Export on-prem test cases → import to cloud Azure DevOps Test Plans (consolidation)
		- Option 5: Use tags/labels in cloud PRs (e.g., "manual-test-case-2583322") for grep searching
	- **Coverage analysis must account for both:**
		- Automated coverage (cloud): What's being tested automatically in CI/CD
		- Manual test coverage (on-prem): What's being tested manually by QA team
		- Gap coverage: What's designed but not executed (on-prem) + What's not designed at all
	- **Recommendation for future test planning:**
		- Automated unit/integration tests should live in cloud repos (developer-owned)
		- Manual E2E/UI/exploratory tests should be tracked in on-prem TFS (QA-owned)
		- Establish a formal process to link them (e.g., PR checklist requires test case IDs)

---

- Date: 2026-02-27
- Situation: Stakeholder skepticism about "0% test execution" claims in test gap analysis - requested verification of actual test case work items for hidden notes or related links indicating execution.
- What we learned:
	- **Direct work item inspection is the gold standard for verification:**
		- Used `wit_get_query_results_by_id` to retrieve all 152 test case IDs from saved query
		- Used `wit_get_work_item` with `expand=all` to get full details including relations, comments, revisions
		- Checked multiple representative test cases (#2559432, #2583322, #2583360, #2604839)
	- **Key fields that prove/disprove execution:**
		- `System.State` - "Design" = never executed (confirmed across all sampled test cases)
		- `System.CommentCount` - 0 = no execution notes or QA comments
		- `System.Rev` (revision) - 1 = never updated since creation (typical for unexecuted tests)
		- `System.ChangedDate` = `System.CreatedDate` - no post-creation activity
		- `relations[]` - Only "Tests" links to user stories, NO "Microsoft.VSTS.Common.TestedBy-Forward" links to test runs
		- `Microsoft.VSTS.TCM.AutomationStatus` - "Not Automated" on all cases
	- **Test execution creates specific artifacts:**
		- Test Run work items linked via relations
		- State changes from "Design" → "Active" or "Ready"
		- Comments with pass/fail notes
		- Multiple revisions (rev > 1) as results are recorded
		- Changed dates significantly after creation dates
	- **None of these artifacts existed** - confirming 0% execution
- What worked:
	- Querying saved query first to get comprehensive test case ID list
	- Sampling diverse test cases (early/late creation dates, different assignees)
	- Checking test plan suites directly (`testplan_list_test_cases` returned `[]` - empty)
	- Documenting exact field names and values as verification evidence
- What to change next time:
	- **When stakeholders question execution metrics:**
		1. Acknowledge skepticism as valid - ask what evidence would convince them
		2. Query actual work items directly (don't rely on summaries)
		3. Check 5-10 representative samples across different dates/assignees
		4. Look for execution artifacts: test runs, comments, state changes, revision history
		5. Verify test plan suites are populated (empty suites = can't execute)
		6. Document findings with specific work item IDs and field values
	- **Proactive verification for future analyses:**
		- Always sample actual work items before making "0% execution" claims
		- Include field-level evidence in gap analyses (not just summaries)
		- Call out the "empty test plan suite" blocker explicitly
		- Provide stakeholders with direct TFS URLs to verify themselves
	- **This verification strengthens credibility:**
		- "0% execution" backed by field-level data is irrefutable
		- Shows thoroughness and willingness to validate assumptions
		- Turns skepticism into confirmation and urgency for action
---

- Date: 2026-02-27
- Situation: Creating comprehensive test cases for AI Facilities platform - started with Hallucination Detection (2 test cases: API level and UI level) before expanding to 89+ additional planned test cases.
- What we learned:
	- **Start small and establish patterns before scaling:**
		- Created 2 detailed test case examples (Hallucination Detection API + UI) covering ~1,000 lines of documentation
		- User requested review/approval of these samples before creating the remaining 89+ test cases
		- This prevents wasted effort if format, detail level, or approach needs adjustment
	- **Key decisions that need validation before scaling:**
		1. **Format:** Markdown (Azure DevOps-importable) vs. direct TFS work item creation
		2. **Detail level:** Step-by-step instructions vs. high-level scenarios
		3. **Test data specificity:** Real SAT data (Site ID 4341846) vs. generic placeholders
		4. **Layer coverage:** Separate test cases for API and UI vs. combined
		5. **Automation guidance:** Include code samples (Python/Detox/Playwright) vs. just manual steps
		6. **Organization:** Individual files per test vs. consolidated documents
	- **Benefits of iterative expansion:**
		- User can refine format/approach early (cheap to fix 2 test cases, expensive to fix 91)
		- Team can confirm test cases meet QA needs before bulk creation
		- Patterns/templates emerge from examples (copy structure for new tests)
		- Stakeholder buy-in increases (see quality early, approve expansion)
- What worked:
	- Creating TestCases/ directory with README.md for organization
	- Providing both API-level and UI-level examples (shows breadth of coverage)
	- Including automation code samples (shows automation potential)
	- Using real SAT environment data (makes test cases immediately executable)
	- Comprehensive documentation (~500 lines per test case = very detailed)
	- Linking test cases back to MANUAL_TEST_REMEDIATION_PLAN.md for traceability
- What to change next time:
	- **For any multi-deliverable effort (test cases, documentation, code refactoring):**
		1. **Create 1-3 examples first** - enough to show pattern variation
		2. **Explicitly ask for review** - "Please review before I create the remaining N items"
		3. **Document the paradigm** - create README/template showing the pattern
		4. **Wait for approval** - don't assume stakeholders want the same approach at scale
		5. **Iterate on feedback** - adjust examples based on input
		6. **Scale validated patterns** - once approved, create remaining deliverables
	- **Signs you should pause for feedback:**
		- Creating 10+ similar artifacts (test cases, API endpoints, database tables)
		- Uncertain about format, detail level, or organization
		- Stakeholder input would significantly impact approach
		- Multiple valid approaches exist (need to pick one)
	- **Benefits of "start small, agree, then scale":**
		- Reduces rework (fix 2 examples vs. 91 deliverables)
		- Increases stakeholder engagement (reviewing 2 is manageable, 91 is overwhelming)
		- Validates assumptions early (format, tooling, data sources)
		- Establishes reusable templates (copy pattern for future work)
		- Builds confidence incrementally (prove quality before committing to scale)
	- **Apply this lesson to:**
		- Test case creation (✅ applied - created 2, waiting for feedback)
		- API endpoint design (create 1-2 sample endpoints before full API)
		- Database migrations (validate schema on 1 table before migrating all)
		- Documentation (write 1 detailed guide, get feedback, then create rest)
		- UI component libraries (design 2-3 components, establish pattern, scale)

---

- Date: 2026-02-27
- Situation: Testing AI API endpoints (Facilities AI API and MCP Server) to validate test case assumptions and update documentation before creating additional test cases.
- What we learned:
	- **Always verify API endpoints before writing test cases:**
		- Initially assumed endpoint was `/api/thinker/service-request` based on naming conventions
		- Actual endpoint is `/hydrate` (Service Request Hydration API v1.0.0)
		- Wrong endpoint would cause all test cases to fail immediately (100% failure rate)
		- 5 minutes of endpoint verification saves hours of debugging failed tests
	- **Swagger/OpenAPI docs are the source of truth:**
		- Swagger UI available at: `https://facilities-ai-sat.realpage.com/facilities-service-request-api/docs`
		- OpenAPI spec at: `/openapi.json` provides complete request/response schemas
		- Checked actual schema models: `SRHydrationRequest` and `SRHydrationResponse`
		- Request structure is nested (`{sr_data: {...}, user_message, session_id, ...}`) not flat
		- Response structure: `{sr_data: {...}, agent_response, hydration_complete, session_id}`
	- **MCP Server requires special tooling:**
		- MCP (Model Context Protocol) endpoints don't use traditional REST patterns
		- Use `npx @modelcontextprotocol/inspector@latest` to discover MCP tools
		- MCP tools for Facilities: `create-service-request` and `get-active-service-requests`
		- Different authentication flow than REST APIs (still OAuth 2.0 but different token scopes)
		- MCP endpoints return large SSE/streaming responses (handle timeouts gracefully)
	- **Documentation drift is real:**
		- `/ai-docs/api-inventory.md` had placeholder "TBD" for Swagger URL
		- Actual Swagger docs were live and accessible but not documented
		- Without verification, test cases referenced non-existent endpoints
		- Test cases assumed wrong request structure (flat vs. nested objects)
	- **Key discoveries from verification:**
		- 6 endpoints available: `/health/ready`, `/hydrate/demo`, `/hydrate`, `/auth/token-info`, `/openai/realtime/session`, `/event`
		- Main endpoint: `POST /hydrate` with 30+ optional fields in `sr_data` object
		- Deployment info: AWS EKS, namespace `mcp-sat`, account ID `997334016768`
		- OAuth scopes required: `facilitiescommonapi`, `facilitiesinspectionsapi`, `facilitiesservicerequestsapi`
- What worked:
	- Using `curl` to test endpoints before writing tests: `curl -s <endpoint> | jq '.'`
	- Fetching OpenAPI spec: `curl https://.../openapi.json` to get exact schemas
	- Reading source code: Checked `server.py` and models in workspace to understand request/response structure
	- Verifying accessibility: Confirmed both SAT endpoints are reachable (HTTP 200 OK status)
	- Documenting findings immediately in `/ai-docs/api-inventory.md` with "✅ Tested and accessible" status
	- Falling back to README.md documentation when MCP endpoint timed out (large SSE response)
- What to change next time:
	- **Before writing API test cases:**
		1. ✅ Check `/ai-docs/api-inventory.md` for documented endpoints
		2. ✅ Test endpoint accessibility: `curl -I <endpoint>` (verify 200/401, not 404)
		3. ✅ Fetch OpenAPI spec if available: `curl <base_url>/openapi.json`
		4. ✅ Extract request/response schemas: `jq '.paths | keys[]'` and `jq '.components.schemas'`
		5. ✅ Review Swagger UI in browser: `<base_url>/docs` to see interactive documentation
		6. ✅ Validate one successful API call manually before writing test cases
		7. ✅ Update `/ai-docs/api-inventory.md` if documentation is missing/outdated
	- **For MCP Server testing:**
		- Use MCP Inspector tool: `npx @modelcontextprotocol/inspector@latest <mcp_endpoint>`
		- Connect to MCP endpoint to discover available tools interactively
		- MCP tools have different structure than REST (tool name, parameters, responses)
		- Test MCP tools require OAuth scopes: `facilitiescommonapi`, `facilitiesinspectionsapi`, `facilitiesservicerequestsapi`
		- If MCP endpoint times out (large SSE response), check workspace README.md for tool documentation
	- **Documentation maintenance:**
		- If Swagger URL is "TBD", test common patterns: `/docs`, `/swagger`, `/api-docs`, `/openapi.json`
		- Update `api-inventory.md` immediately when endpoints are verified (mark with date and status)
		- Include sample request/response payloads in documentation (copy from OpenAPI spec)
		- Document authentication requirements (OAuth scopes, bearer token headers)
		- Note deployment details (Kubernetes namespace, AWS account, environment URLs)
	- **Test case assumptions:**
		- Never assume endpoint paths based on naming conventions alone
		- Never assume request structure without checking schemas (flat vs. nested objects)
		- Wrong endpoint = 100% test failure rate (complete waste of QA time)
		- Wrong request structure = 100% invalid test data (false failures)
		- Always include actual endpoint URLs in test cases, not generic placeholders
		- Document exact request/response format in test case prerequisites
	- **Impact on test case creation:**
		- Must update both existing test cases (hallucination_detection_api_testcase.md and hallucination_detection_ui_testcase.md)
		- Change endpoint from `/api/thinker/service-request` to `/hydrate`
		- Update request structure to use `SRHydrationRequest` format with nested `sr_data`
		- Update expected response structure to match `SRHydrationResponse`
		- Prevents creating 89+ additional test cases with incorrect endpoint information

---

- Date: 2026-03-02
- Situation: Created 16 test cases for Defect 2682794 (SR Category Mapping), used adversarial architecture review to validate test plan quality before execution.
- What we learned:
	- **Architect reviews catch critical issues before test execution:**
		- Architect-Response.md identified 17 issues across 446 lines of analysis
		- **Critical Blocker #1**: TC-003 payload mismatch - test described "Microwave" validation but JSON payload said "Kitchen chimney is not working" instead of "Microwave tray is missing"
		- **Critical Blocker #2**: TSV data unverified - 10+ test cases assumed "Kitchen Chimney" exists in SAT service categories TSV but availability was never confirmed
		- **Critical Gap #3**: LLM non-determinism strategy undefined - no guidance on run count, pass thresholds, or temperature settings for non-deterministic LLM behavior
		- Identified 15 additional test cases needed (TC-017 through TC-032) for boundary conditions, error handling, and edge cases
		- Test plan rated 7/10 - strong foundation but needed clarification and additional coverage
	- **Test case internal consistency is critical:**
		- Test case name, description, test data payload, and expected results must align perfectly
		- Mismatches between description and payload cause false failures (test fails but defect is actually fixed)
		- TC-003 would have failed even if category mapping worked correctly (wrong payload)
		- Reviewing test cases in isolation doesn't catch this - need adversarial review comparing all sections
	- **Test data prerequisites are often overlooked:**
		- Test cases assumed Kitchen Chimney exists in service categories TSV without verification
		- If data doesn't exist, 10+ tests would fail immediately with "0% execution" result
		- This creates false urgency ("critical failures") when root cause is missing test data, not broken code
		- Must verify test data availability BEFORE marking tests ready for execution
	- **Architect review format was effective:**
		- System understanding section (confirmed architecture comprehension)
		- Test plan strengths (acknowledged what worked well)
		- Issues list (17 numbered items with severity and impact)
		- Recommendations (15 specific additional test cases with rationale)
		- Summary (quality rating, critical blockers, next steps)
		- Adversarial tone helped identify gaps without being merely critical
- What worked:
	- Creating Ai-Responses/Architect-Response.md for structured adversarial review
	- Extracting test cases to individual files BEFORE architect review (easier to reference TC-003 specifically)
	- Architect provided actionable recommendations (not just criticism)
	- Review happened BEFORE test execution (cheap to fix now, expensive to debug false failures later)
	- Architect was specific (line numbers, field names, exact payloads) not vague
	- User activated AI QA persona to review architect feedback and create action plan
- What to change next time:
	- **Always conduct adversarial architecture review before test execution:**
		1. Create test plan with all test cases defined
		2. Extract test cases to individual files for easier review
		3. Request architect review document (Ai-Responses/Architect-Response.md)
		4. Architect validates: test case consistency, test data availability, coverage gaps, LLM strategy
		5. AI QA reviews architect feedback and creates remediation plan
		6. Fix critical blockers before marking test plan "Ready for Execution"
	- **Test case consistency checks (prevent TC-003 type errors):**
		- Test case title must match the scenario being tested
		- Test data payload must align with test case description
		- Expected results must match what the payload would produce
		- If multiple test cases use similar payloads, verify differences are intentional
		- Create a checklist: "Does this test case title accurately describe what the payload will test?"
	- **Test data prerequisites (prevent TSV data gaps):**
		- Document ALL test data dependencies (TSV files, database records, API mock data)
		- Verify test data exists in target environment BEFORE creating test cases
		- If test data doesn't exist, document setup steps in "Pre-Execution Checklist"
		- For SAT environment, include queries/API calls to verify data: `SELECT * FROM service_categories WHERE item_name = 'Kitchen Chimney'`
		- If data can't be verified remotely, assign to QA engineer as "Phase 0" task
	- **LLM non-determinism strategy (prevent flaky tests):**
		- Define run count per test priority: P1 = 3 runs (100% pass), P2 = 3 runs (2/3 pass), P3 = 2 runs (1/2 pass)
		- Document expected LLM temperature setting (0 = deterministic, 0.7 = creative)
		- Define re-test protocol for failures below threshold
		- Include in test plan prerequisites: "Verify LLM temperature setting in production config"
	- **Architect review quality indicators:**
		- Specific issues (line numbers, field names) not vague complaints
		- Actionable recommendations (TC-017 boundary test) not just "add more tests"
		- Severity classification (Blocker, High, Medium) to prioritize fixes
		- Quality rating (7/10) to set expectations
		- Acknowledgment of strengths (not purely negative)
	- **Benefits of architect review:**
		- Catches test case errors before execution (TC-003 would have wasted QA time)
		- Identifies missing coverage (15 additional test cases recommended)
		- Validates test data assumptions (TSV verification blocker)
		- Improves test plan quality from 7/10 to 9/10 after remediation
		- Reduces false failures (better payloads = more accurate results)
		- Increases confidence in test results (fewer "is this a test bug or code bug?" debates)
	- **When to skip architect review:**
		- Simple smoke tests (5 or fewer tests, no complex scenarios)
		- Regression tests with proven history (already executed successfully)
		- Exploratory testing (no formal test cases)
	- **When architect review is mandatory:**
		- New feature testing (first-time test coverage)
		- Complex scenarios (LLM behavior, duplicate detection, semantic similarity)
		- High-stakes testing (production deployments, customer-facing features)
		- Test data dependencies (external APIs, TSV files, database queries)
		- 10+ test cases being created at once