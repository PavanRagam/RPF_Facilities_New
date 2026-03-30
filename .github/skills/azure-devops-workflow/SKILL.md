# Azure DevOps Workflow Skill

## Purpose
Encapsulates best practices and workflow patterns for Azure DevOps operations across cloud and on-premises instances. Use this skill when working with work items, pipelines, queries, or repositories in Azure DevOps.

## When to Use This Skill
- Creating, updating, or searching work items (stories, tasks, bugs)
- Running pipeline builds or viewing pipeline status
- Querying work items by criteria
- Managing work item relationships (parent/child, links)
- Setting up or modifying YAML pipeline definitions
- Working with both on-prem and cloud Azure DevOps instances

## Prerequisites
1. **Available MCP Tools**: This skill requires Azure DevOps MCP server to be enabled. Load tools with:
   ```
   tool_search_tool_regex: pattern="mcp_rp-azure-devo"
   ```

2. **Authentication**: Azure DevOps PAT (Personal Access Token) must be configured in MCP settings

3. **Instance Discovery**: User may work with multiple Azure DevOps instances:
   - **On-premises**: Legacy enterprise instance
   - **Cloud**: Modern cloud-hosted instance (dev.azure.com)
   
   Always verify which instance the user wants to target.

## Common Workflows

### 1. Load Work Items
```markdown
**Goal**: Retrieve work items by ID, query, or criteria

**Steps**:
1. Search for work item tools:
   - `mcp_rp-azure-devo_wit_get_work_item` (single item by ID)
   - `mcp_rp-azure-devo_wit_get_work_items_batch_by_ids` (multiple by IDs)
   - `mcp_rp-azure-devo_wit_my_work_items` (assigned to me)
   - `mcp_rp-azure-devo_wit_get_query_results_by_id` (saved query)

2. For filtered queries, use:
   - `mcp_rp-azure-devo_wit_list_backlog_work_items`
   - `mcp_rp-azure-devo_wit_get_work_items_for_iteration`

3. Extract relevant fields: ID, Title, State, AssignedTo, Description, Tags
```

### 2. Create/Update Work Items
```markdown
**Goal**: Modify or create work items programmatically

**Create**:
- Tool: `mcp_rp-azure-devo_wit_create_work_item`
- Required: project, workItemType, title
- Optional: description, assignedTo, tags, parent link

**Update**:
- Tool: `mcp_rp-azure-devo_wit_update_work_item`
- Use JSON Patch format for updates
- Common operations:
  - `/fields/System.State`: Change state
  - `/fields/System.AssignedTo`: Reassign
  - `/fields/Microsoft.VSTS.Common.Priority`: Set priority
  - `/fields/System.Tags`: Add tags

**Batch Updates**:
- Tool: `mcp_rp-azure-devo_wit_update_work_items_batch`
- Efficient for updating multiple items at once
```

### 3. Search and Query Work Items
```markdown
**Goal**: Find work items by criteria

**Approaches**:
1. **Text Search**:
   - Tool: `mcp_rp-azure-devo_search_workitem`
   - Searches titles, descriptions, comments
   - Returns ranked results

2. **Saved Queries**:
   - Tool: `mcp_rp-azure-devo_wit_get_query`
   - Tool: `mcp_rp-azure-devo_wit_get_query_results_by_id`
   - Use team's existing queries

3. **Filtered Lists**:
   - By iteration: `mcp_rp-azure-devo_wit_get_work_items_for_iteration`
   - By backlog: `mcp_rp-azure-devo_wit_list_backlog_work_items`
   - Assigned to me: `mcp_rp-azure-devo_wit_my_work_items`
```

### 4. Pipeline Operations
```markdown
**Goal**: Trigger builds, check status, view logs

**View Pipelines**:
- Tool: `mcp_rp-azure-devo_pipelines_get_build_definitions`
- Lists available pipelines in a project

**Run a Build**:
- Tool: `mcp_rp-azure-devo_pipelines_run_pipeline`
- Requires: project, pipelineId
- Optional: branch, parameters

**Check Build Status**:
- Tool: `mcp_rp-azure-devo_pipelines_get_build_status`
- Returns: status, result, startTime, finishTime

**View Build Logs**:
- Tool: `mcp_rp-azure-devo_pipelines_get_build_log`
- Useful for debugging failures

**Manage Build Stages**:
- Tool: `mcp_rp-azure-devo_pipelines_update_build_stage`
- Cancel, retry, or approve stages
```

### 5. Work Item Relationships
```markdown
**Goal**: Link work items, create hierarchies

**Parent/Child**:
- Tool: `mcp_rp-azure-devo_wit_add_child_work_items`
- Creates hierarchical relationships

**Link to PR**:
- Tool: `mcp_rp-azure-devo_wit_link_work_item_to_pull_request`
- Associates work with code changes

**Generic Links**:
- Tool: `mcp_rp-azure-devo_wit_work_items_link`
- Link types: Related, Duplicate, Blocks, etc.

**Artifact Links**:
- Tool: `mcp_rp-azure-devo_wit_add_artifact_link`
- Link to builds, commits, external resources
```

## Best Practices

### Multi-Instance Handling
```markdown
When user mentions work items without specifying instance:
1. Ask: "Which Azure DevOps instance? (on-prem or cloud)"
2. For bulk operations, confirm instance before proceeding
3. Document instance choice in memory for session continuity
```

### Error Handling
```markdown
Common errors and solutions:
- **401 Unauthorized**: PAT expired or not configured
- **404 Not Found**: Work item doesn't exist or user lacks permissions
- **400 Bad Request**: Invalid field values (check work item type rules)
- **VS403123**: Field value exceeds max length
```

### Performance Tips
```markdown
- Use batch operations when updating >3 items
- Cache work item types and field definitions
- For large queries, use iteration-based filtering
- Avoid polling build status - use webhooks when available
```

### Pipeline YAML Editing
```markdown
When modifying pipeline YAML files in repos:
1. Read existing YAML: `read_file` from project repo
2. Validate syntax before committing
3. Test in non-production branch first
4. Use `mcp_rp-azure-devo_repo_*` tools for Git operations
5. Link commits to work items for traceability
```

## Integration with Other Workflows

### With Git/PR Workflows
```markdown
- Create PR: `mcp_rp-azure-devo_repo_create_pull_request`
- Auto-link work items via commit messages: `Fixes #12345`
- Review PRs: `mcp_rp-azure-devo_repo_list_pull_requests_by_repo`
```

### With Test Plans
```markdown
- Create test cases: `mcp_rp-azure-devo_testplan_create_test_case`
- Associate with suite: `mcp_rp-azure-devo_testplan_add_test_cases_to_suite`
- View test results: `mcp_rp-azure-devo_testplan_show_test_results_from_build_id`
```

### With Documentation
```markdown
- Update wiki: `mcp_rp-azure-devo_wiki_create_or_update_page`
- Link work items to wiki pages
- Auto-generate release notes from work items
```

## Example Usage Patterns

### Daily Standup Report
```markdown
1. Load my work items: `mcp_rp-azure-devo_wit_my_work_items`
2. Filter by state: Active, Resolved
3. Format as standup notes with titles and IDs
```

### Sprint Planning
```markdown
1. List backlog: `mcp_rp-azure-devo_wit_list_backlog_work_items`
2. Get team capacity: `mcp_rp-azure-devo_work_list_team_iterations`
3. Assign items to iteration
4. Update priorities and assignments
```

### Release Verification
```markdown
1. Query items in release: Use saved query
2. Check linked PRs are merged
3. Verify builds succeeded: `mcp_rp-azure-devo_pipelines_get_builds`
4. Validate test results
5. Update item states to Done/Closed
```

### Pipeline Troubleshooting
```markdown
1. Get recent builds: `mcp_rp-azure-devo_pipelines_get_builds`
2. Identify failures
3. Retrieve logs: `mcp_rp-azure-devo_pipelines_get_build_log`
4. Check changes: `mcp_rp-azure-devo_pipelines_get_build_changes`
5. Link to work item if new bug found
```

## Session Memory Recommendations

Store in `/memories/session/azure-devops-context.md`:
- Current project/team context
- Active instance (on-prem vs cloud)
- Current sprint/iteration
- Frequently used query IDs
- Pipeline definitions for active work

## Tool Loading Pattern

Always load AZD tools at the start of any session involving work items:
```markdown
1. tool_search_tool_regex: pattern="mcp_rp-azure-devo"
2. Verify tools loaded successfully
3. Proceed with workflow operations
```

## Related Skills
- Git workflow skills (for PR/repo operations)
- Test automation skills (for test plan integration)
- CI/CD skills (for pipeline design patterns)

---

**Version**: 1.0  
**Last Updated**: 2026-03-05  
**Maintained By**: Dev Agent Team
