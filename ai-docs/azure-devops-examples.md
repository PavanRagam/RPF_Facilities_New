# Azure DevOps Integration Examples

This document contains practical examples of using the Azure DevOps Assistant for common workflows.

## Example 1: Sprint Planning Automation

### Scenario
You're starting Sprint 43 and need to:
1. Get all unassigned backlog items
2. Create child tasks for each story
3. Assign tasks to team members
4. Set sprint iteration

### Conversation with Agent

**You:**
```
@azure-devops-assistant I'm planning Sprint 43. Show me unassigned stories in the backlog.
```

**Agent Response:**
```markdown
Found 5 unassigned stories in backlog:

| ID | Title | Points | Priority |
|----|-------|--------|----------|
| 2445300 | Add inspection scheduling | 8 | 1 |
| 2445301 | Implement photo gallery | 5 | 2 |
| 2445302 | Export reports to PDF | 3 | 2 |
| 2445303 | Add push notifications | 5 | 3 |
| 2445304 | Improve search performance | 3 | 3 |

Would you like me to create tasks for any of these stories?
```

**You:**
```
Create standard development tasks for story 2445300
```

**Agent Response:**
```markdown
✅ Created 5 tasks for Story #2445300 (Add inspection scheduling):

- Task #2445305: Design UI mockups and user flow
- Task #2445306: Implement backend API endpoints
- Task #2445307: Build frontend components
- Task #2445308: Write unit tests
- Task #2445309: Update documentation

All tasks linked to parent story. Ready to assign to team members.
```

**You:**
```
Assign tasks 2445306-2445309 to Sprint 43
```

**Agent Response:**
```markdown
✅ Updated 4 tasks:
- Moved to Sprint 43 iteration
- Set state to "New"

Ready for assignment to developers.
```

---

## Example 2: Pipeline Failure Investigation

### Scenario
Your mobile build failed and you need to:
1. Check which build failed
2. Get failure logs
3. Identify the breaking commit
4. Create a bug work item

### Conversation with Agent

**You:**
```
@azure-devops-assistant Why did the mobile iOS build fail?
```

**Agent Response:**
```markdown
Latest mobile iOS build status:

**Build #4567**: facilities-rn-mobile-ios
- Status: Failed ❌
- Branch: integration
- Started: 2026-03-05 14:23
- Duration: 8m 12s
- Failure Stage: iOS Build

Retrieving logs...
```

**Agent follows up:**
```markdown
**Failure Analysis:**

Error in logs:
```
error: Signing for "RealPageFacilities" requires a development team.
Code signing is required for product type 'Application' in SDK 'iOS 17.0'
```

**Breaking Change:**
- Commit: 5f3a9d2 by John Doe
- Message: "Update iOS build configuration"
- Files: ios/RealPageFacilities.xcodeproj/project.pbxproj

**Root Cause:** Missing development team ID in Xcode project after configuration update.

Would you like me to create a bug for this?
```

**You:**
```
Yes, create a bug and link it to this build
```

**Agent Response:**
```markdown
✅ Created Bug #2445310: iOS build fails - missing development team ID

- Priority: 1 (High)
- Severity: Critical
- Reproduces: Always
- Found In Build: 4567
- Related Commit: 5f3a9d2
- State: New
- Assigned To: John Doe

Linked to failed build #4567.
Link: https://dev.azure.com/yourorg/project/_workitems/edit/2445310
```

---

## Example 3: Release Notes Generation

### Scenario
Sprint 42 is complete and you need to generate release notes for stakeholders.

### Conversation with Agent

**You:**
```
@azure-devops-assistant Generate release notes for Sprint 42 with all completed items
```

**Agent Response:**
```markdown
# Sprint 42 Release Notes
**Release Date:** 2026-03-05  
**Sprint Duration:** Feb 16 - Mar 5, 2026

## Summary
- 12 work items completed
- 3 features delivered
- 6 enhancements
- 3 bugs fixed
- 95% story point completion (38/40)

## Features 🎉

### #2323084: Work Order Push to Ops Management
Integration with Ops Management system for automatic work order creation and status sync.
- **Impact:** Reduces manual data entry by 70%
- **Team:** Backend API Team

### #2445168: Due Diligence Mobile Support  
Mobile app support for property due diligence inspections with offline capability.
- **Impact:** Enables field inspections without connectivity
- **Team:** Mobile Team

### #2445150: Automated Report Scheduling
Schedule recurring reports with email delivery and custom filters.
- **Impact:** Saves 10+ hours/week for property managers
- **Team:** Web Team

## Enhancements 🔧

### Mobile App
- #2445170: Improved photo capture quality with HDR support
- #2445175: Added offline sync status indicator
- #2445180: Enhanced map view performance

### Web Application
- #2445185: Faster dashboard load times (3s → 1s)
- #2445190: Improved search with fuzzy matching
- #2445195: Added bulk action support

## Bug Fixes 🐛

- #2445201: Fixed login failure after password reset
- #2445210: Corrected date picker timezone handling
- #2445220: Resolved report export timeout for large datasets

## Known Issues

- #2445225: iOS push notifications delayed on iOS 17.3 (investigating)
- #2445230: PDF export may be slow for reports >100 pages (performance work planned)

## Metrics

- **Test Pass Rate:** 98.5%
- **Code Coverage:** 82%
- **Build Success Rate:** 94%
- **Average PR Review Time:** 4.2 hours

## Dependencies & Infrastructure

- Updated React Native to 0.77.0
- Migrated to MLKit for barcode scanning
- Upgraded .NET dependencies for Container API

## Next Sprint Preview

Sprint 43 will focus on:
- Asset management mobile features
- Advanced filtering capabilities
- Performance optimization

---
*Generated by Azure DevOps Assistant on 2026-03-05*
```

---

## Example 4: PR Workflow Integration

### Scenario
You've completed work on a feature branch and need to:
1. Create a PR
2. Link it to work items
3. Request reviews
4. Update work item status

### Conversation with Agent

**You:**
```
@azure-devops-assistant Create a PR for my due-diligence feature and link it to story 2445168
```

**Agent Response:**
```markdown
Creating PR for branch feature/due-diligence-mobile...

**Pull Request #789**: Add due diligence navigation and photo capture
- **Source:** feature/due-diligence-mobile
- **Target:** integration
- **Commits:** 12
- **Files Changed:** 23
- **Linked Work Items:** #2445168

**Description:**
Implements navigation module restructure and photo capture screens for due diligence inspections.

Changes include:
- New due diligence navigation stack
- Photo capture with camera integration
- Supporting document upload
- Issue tracking screens
- Checklist management

**Reviewers Auto-Added:**
- John Doe (code owner: src/navigation)
- Jane Smith (team lead)

PR Link: https://dev.azure.com/yourorg/project/_git/facilities-rn-mobile/pullrequest/789

Would you like me to update work item 2445168 to "In Review"?
```

**You:**
```
Yes, update to In Review and add a comment with the PR link
```

**Agent Response:**
```markdown
✅ Updated Story #2445168:
- State: Active → In Review
- Comment added: "PR #789 created - ready for review"
- PR linked to work item

You'll receive notifications when reviewers complete their review.
```

---

## Example 5: Query and Filter Work Items

### Scenario
You need to find all high-priority bugs assigned to your team that are older than 30 days.

### Conversation with Agent

**You:**
```
@azure-devops-assistant Find all P1 bugs assigned to Mobile Team that are more than 30 days old
```

**Agent Response:**
```markdown
Found 7 high-priority bugs for Mobile Team (>30 days old):

| ID | Title | Age | Assigned To | State |
|----|-------|-----|-------------|-------|
| 2445100 | App crashes on iOS 17 | 45d | John Doe | Active |
| 2445120 | Data sync fails offline | 42d | Unassigned | New |
| 2445135 | Camera permission issue | 38d | Jane Smith | Active |
| 2445142 | Barcode scan freezes app | 35d | John Doe | Review |
| 2445155 | Login timeout on slow network | 33d | Bob Jones | Active |
| 2445160 | Photo upload corrupts image | 31d | Jane Smith | Testing |
| 2445165 | Search crashes with emoji | 30d | Unassigned | New |

⚠️ **Alert:** 2 bugs unassigned for 30+ days
⚠️ **Alert:** #2445100 has been active for 45 days

**Recommendations:**
1. Assign unassigned bugs (#2445120, #2445165)
2. Review stuck items (#2445100 - 45d in Active)
3. Verify items in Testing (#2445160)

Would you like me to:
- Assign unassigned bugs?
- Generate a report for standup?
- Create follow-up tasks?
```

---

## Example 6: Batch Updates

### Scenario
Sprint 42 ended and you need to move all incomplete tasks to the next sprint.

### Conversation with Agent

**You:**
```
@azure-devops-assistant Move all incomplete tasks from Sprint 42 to Sprint 43
```

**Agent Response:**
```markdown
Searching for incomplete Sprint 42 tasks...

Found 8 tasks not in "Done" or "Closed" state:

| ID | Title | State | Assigned To |
|----|-------|-------|-------------|
| 2445250 | Update API documentation | Active | John |
| 2445251 | Add unit tests for auth | New | Jane |
| 2445252 | Fix iOS build warnings | Active | John |
| 2445253 | Optimize image loading | New | Bob |
| 2445254 | Update dependencies | Active | Jane |
| 2445255 | Add error logging | New | Unassigned |
| 2445256 | Refactor photo module | Review | Jane |
| 2445257 | Update changelog | New | John |

**Preparing batch update:**
- Change iteration: Sprint 42 → Sprint 43
- Add comment: "Moved from Sprint 42 (incomplete)"
- Preserve current state and assignments

Proceed with update? (yes/no)
```

**You:**
```
yes
```

**Agent Response:**
```markdown
✅ Batch update completed successfully!

**Results:**
- 8 tasks moved to Sprint 43
- All tasks updated with rollover comment
- No errors

**Summary by assignee:**
- John Doe: 3 tasks
- Jane Smith: 3 tasks  
- Bob Jones: 1 task
- Unassigned: 1 task

**Recommendation:** Assign task #2445255 before Sprint 43 starts.

Updated work items: #2445250-2445257
```

---

## Example 7: Test Plan Integration

### Scenario
You need to create test cases for a new feature and link them to the work item.

### Conversation with Agent

**You:**
```
@azure-devops-assistant Create test cases for story 2445168 due diligence feature
```

**Agent Response:**
```markdown
Creating test plan for Story #2445168: Due Diligence Mobile Support

**Test Cases Created:**

### Navigation Tests
- TC #2445400: Verify due diligence nav appears in main menu
- TC #2445401: Test navigation to inspection list
- TC #2445402: Test navigation to photo capture
- TC #2445403: Verify back navigation works correctly

### Photo Capture Tests
- TC #2445404: Capture single photo successfully
- TC #2445405: Capture multiple photos in sequence
- TC #2445406: Verify photo quality settings
- TC #2445407: Test camera permission handling
- TC #2445408: Verify photo storage and retrieval

### Offline Tests
- TC #2445409: Save inspection data offline
- TC #2445410: Sync data when network restored
- TC #2445411: Handle sync conflicts

### Integration Tests
- TC #2445412: Submit inspection to backend API
- TC #2445413: Verify data appears in web app
- TC #2445414: Test inspection status updates

**Test Suite:** Due Diligence Mobile - Sprint 42
**Total Test Cases:** 15
**Linked to:** Story #2445168

All test cases added to "Mobile Testing" test suite.
Link: https://dev.azure.com/yourorg/project/_testManagement/...

Would you like me to assign these to QA team members?
```

---

## Example 8: Cross-Instance Work Item Migration

### Scenario
You need to migrate a work item from on-prem to cloud instance.

### Conversation with Agent

**You:**
```
@azure-devops-assistant Copy work item 12345 from on-prem to cloud Azure DevOps
```

**Agent Response:**
```markdown
Loading work item #12345 from on-prem instance...

**Source Work Item (On-Prem):**
- ID: 12345
- Type: User Story
- Title: Mobile barcode scanning
- State: Done
- Points: 8
- Description: [2,450 characters]
- Acceptance Criteria: [present]
- Attachments: 3 files
- Child Tasks: 6 (all Done)

**Migration Options:**
1. Copy work item only (without children)
2. Copy work item + child tasks
3. Copy work item + tasks + attachments

Which option? (1/2/3)
```

**You:**
```
2
```

**Agent Response:**
```markdown
Migrating work item #12345 and 6 child tasks to cloud instance...

✅ **Migration Complete!**

**Cloud Instance Work Items Created:**

**Story #2445500**: Mobile barcode scanning
- All fields copied (title, description, acceptance criteria)
- State preserved: Done
- Story points: 8
- Comment added: "Migrated from on-prem #12345"

**Child Tasks:**
- Task #2445501: Research barcode libraries (Done)
- Task #2445502: Integrate MLKit SDK (Done)
- Task #2445503: Build scan UI (Done)
- Task #2445504: Add result validation (Done)
- Task #2445505: Write tests (Done)
- Task #2445506: Update documentation (Done)

**Notes:**
- ⚠️ Attachments not migrated (manual download required)
- ⚠️ Comment history not preserved
- ✅ Parent-child relationships maintained
- ✅ Acceptance criteria copied
- ✅ Story points preserved

**Cloud Link:** https://dev.azure.com/yourorg/project/_workitems/edit/2445500
**On-Prem Link:** http://tfs.internal/project/_workitems/edit/12345

Would you like me to add a link between on-prem and cloud items?
```

---

## Integration Patterns for Scripts

### Pattern 1: Automated Daily Standup Report

```bash
# Example: Generate standup notes for team
@azure-devops-assistant "Generate standup report for Mobile Team:
- Show yesterday's completed items
- Show today's active items
- Flag any blockers
- Include build status for mobile pipelines"
```

### Pattern 2: Pre-PR Checklist

```bash
# Before creating PR, verify:
@azure-devops-assistant "For work item 2445168:
1. Verify all child tasks are done
2. Check if tests are passing
3. Confirm PR template requirements met
4. Suggest reviewers based on file changes"
```

### Pattern 3: Sprint Retrospective Data

```bash
# Generate metrics for retro:
@azure-devops-assistant "Sprint 42 retrospective data:
- Velocity (planned vs completed points)
- Cycle time per work item type
- Bug escape rate
- Rollover percentage
- Build failure rate
- PR review time average"
```

---

## Tips for Efficient Usage

1. **Set context once per session:**
   ```
   Working on cloud instance, RealPage-Facilities project, Sprint 43
   ```

2. **Use work item IDs when known:**
   ```
   Update work item 2445168 to Done
   ```
   Better than:
   ```
   Find the due diligence story and mark it done
   ```

3. **Batch related operations:**
   ```
   For story 2445168: create PR, link to item, request reviews, update state to Review
   ```

4. **Be specific about instance:**
   ```
   From on-prem instance, query...
   ```

5. **Use saved queries:**
   ```
   Run saved query "My Sprint Items" (ID: 12345)
   ```

---

**More Examples:** See [ai-docs/azure-devops-assistant-guide.md](./azure-devops-assistant-guide.md) for basic usage patterns.
