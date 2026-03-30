# Azure DevOps Assistant - Quick Start Guide

## Overview

You now have two new assets for Azure DevOps operations:

1. **Skill** (`.github/skills/azure-devops-workflow/SKILL.md`) - Workflow knowledge and patterns
2. **Agent** (`.github/agents/azure-devops-assistant.agent.md`) - Specialized AI assistant

These work together to provide comprehensive Azure DevOps support for any agent in your workspace.

## How It Works

### Automatic Activation

The **Azure DevOps Assistant agent** automatically activates when you work with:
- Any file containing "work item", "azure devops", or "ado"
- Story files in `stories/` directory
- YAML pipeline files (`azure-pipelines*.yml`)
- Task planning files in `tasks/` directory

### Manual Invocation

You can explicitly invoke the agent:
```
@azure-devops-assistant Show me my active work items
```

Or ask any agent to use the skill:
```
Using the azure-devops-workflow skill, create a bug for the login issue
```

## Common Use Cases

### 1. Daily Standup - Get My Work Items

**What you say:**
```
Show me my work items in progress
```

**What happens:**
1. Agent loads Azure DevOps MCP tools
2. Asks which instance (on-prem or cloud)
3. Calls `wit_my_work_items` with state filter
4. Formats results as table with ID, Title, State

**Example output:**
```markdown
| ID | Title | State | Priority |
|----|-------|-------|----------|
| 2445168 | Due Diligence Mobile | Active | 1 |
| 2323084 | Work Order Push to Ops | Active | 2 |
```

### 2. Create a Bug from Test Failure

**What you say:**
```
Create a bug: Login fails after password reset
```

**What happens:**
1. Agent asks for project (if not in context)
2. Prompts for optional details (reproduction steps, priority)
3. Calls `wit_create_work_item`
4. Returns work item ID and link

**Example output:**
```markdown
✅ Created Bug #2445201: Login fails after password reset
- State: New
- Priority: 2
- Assigned To: Unassigned
- Link: https://dev.azure.com/yourorg/project/_workitems/edit/2445201
```

### 3. Check Pipeline Status

**What you say:**
```
What's the status of the mobile build?
```

**What happens:**
1. Agent lists pipeline definitions matching "mobile"
2. Gets recent builds for selected pipeline
3. Shows latest build status with logs if failed

**Example output:**
```markdown
**Build #1234**: facilities-rn-mobile-ios
- Status: Succeeded ✅
- Branch: integration
- Started: 2026-03-05 09:15 AM
- Duration: 12m 34s
- Commit: Add biometric auth support (a3f5b2c)
```

### 4. Sprint Planning - Create Child Tasks

**What you say:**
```
Create tasks for work item 2445168:
1. Update navigation module
2. Add photo capture screen
3. Update API integration
```

**What happens:**
1. Agent creates 3 task work items
2. Links them as children to 2445168
3. Sets iteration to match parent
4. Returns summary with IDs

**Example output:**
```markdown
✅ Created 3 tasks for Story #2445168:
- Task #2445202: Update navigation module
- Task #2445203: Add photo capture screen
- Task #2445204: Update API integration

All tasks assigned to current sprint and linked to parent story.
```

### 5. Query and Report - Generate Release Notes

**What you say:**
```
Generate release notes for all completed items in Sprint 42
```

**What happens:**
1. Agent queries items with iteration="Sprint 42" and state="Done"
2. Groups by work item type (Feature, Story, Bug)
3. Formats as markdown with categories

**Example output:**
```markdown
# Release Notes - Sprint 42

## Features
- #2323084: Work Order Push to Ops Management
- #2445168: Due Diligence Mobile Support

## Enhancements
- #2445170: Improve photo capture quality
- #2445175: Add offline sync indicator

## Bug Fixes
- #2445201: Fixed login after password reset
- #2445210: Corrected date picker timezone issue
```

## Advanced Patterns

### Bulk State Updates

**What you say:**
```
Move all tasks in story 2445168 to "Done"
```

**What happens:**
1. Agent gets all child tasks
2. Uses `wit_update_work_items_batch`
3. Updates all states in one operation
4. Reports results

### Pipeline Trigger with Parameters

**What you say:**
```
Run the SAT deployment pipeline for branch feature/due-diligence
```

**What happens:**
1. Agent finds pipeline by name
2. Calls `pipelines_run_pipeline` with branch parameter
3. Returns build ID and monitoring link

### Cross-Instance Work

**What you say:**
```
Copy work item 12345 from on-prem to cloud instance
```

**What happens:**
1. Agent loads item from on-prem
2. Extracts relevant fields
3. Creates new item in cloud
4. Creates link noting original source

## Integration with Your Workflows

### In Story Files

When working in `stories/2445168-due-diligence-mobile/story-01-*.md`, the agent auto-activates and can:
- Load work item details from ADO
- Update story state as you progress
- Create child tasks from your story breakdown
- Link PRs to the story

### In Task Planning

When in `tasks/{branch-name}/implementation-plan.md`:
- Query related work items
- Create tracking tasks
- Link commits and PRs
- Update task status

### In Pipeline YAML

When editing `azure-pipelines*.yml`:
- Validate syntax
- Trigger test builds
- View recent build history
- Debug build failures

## Configuration

### Setting Default Instance

Create session memory to avoid repeated prompts:

**In chat:**
```
Remember I'm working on cloud Azure DevOps for this session
```

Agent creates `/memories/session/azure-devops-context.md`:
```markdown
- **Instance**: Cloud (dev.azure.com)
- **Project**: RealPage-Facilities
- **Team**: Mobile Team
- **Current Sprint**: Sprint 42
```

### Saving Common Queries

**In chat:**
```
Save query ID 12345 as "my active stories"
```

Agent updates session memory with query shortcuts.

## MCP Tool Reference

The agent uses these Azure DevOps MCP tools (loaded automatically):

| Category | Tool Pattern | Purpose |
|----------|-------------|---------|
| Work Items | `wit_*` | Create, update, query work items |
| Pipelines | `pipelines_*` | Build operations and monitoring |
| Repos | `repo_*` | PR management, branches, commits |
| Search | `search_*` | Full-text search across ADO |
| Test Plans | `testplan_*` | Test case management |
| Wiki | `wiki_*` | Documentation updates |

### Most Common Tools

- `wit_get_work_item` - Load single work item by ID
- `wit_my_work_items` - Get items assigned to me
- `wit_create_work_item` - Create new item
- `wit_update_work_item` - Modify existing item
- `wit_update_work_items_batch` - Bulk updates
- `pipelines_get_build_status` - Check build state
- `pipelines_run_pipeline` - Trigger build
- `search_workitem` - Full-text search

## Troubleshooting

### "Tool not found" errors

The MCP server may not be loaded. Agent will auto-retry, or manually load:
```
Load Azure DevOps tools
```

### "401 Unauthorized"

Your PAT (Personal Access Token) needs renewal:
1. Go to Azure DevOps user settings
2. Generate new PAT with appropriate scopes
3. Update MCP configuration in VS Code settings

### Agent not activating automatically

File may not match `applyTo` patterns. Manually invoke:
```
@azure-devops-assistant [your request]
```

### Wrong instance selected

Explicitly state instance in your request:
```
From cloud instance, show me work item 2445168
```

## Best Practices

1. **Be specific about instance**: "on-prem" or "cloud" to avoid confusion
2. **Use work item IDs**: More reliable than searching by title
3. **Batch operations**: When updating >3 items, mention "batch" or "all"
4. **Session context**: Set project/sprint at session start for efficiency
5. **Link everything**: Always connect PRs, commits, and builds to work items

## Examples Directory

See `ai-docs/azure-devops-examples/` for more detailed examples:
- `sprint-planning-workflow.md`
- `pipeline-troubleshooting.md`
- `release-notes-generation.md`
- `work-item-templates.md`

## Next Steps

1. **Try it out**: Open any story file and ask "Show me this work item from ADO"
2. **Set context**: Tell the agent your current project and sprint
3. **Explore**: Ask "What can you help me with for Azure DevOps?"

---

**Need help?** Ask any agent: "How do I use the Azure DevOps assistant?"
