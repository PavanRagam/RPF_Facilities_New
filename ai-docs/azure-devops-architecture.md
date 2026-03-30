# Azure DevOps Assistant - Architecture & Usage

## What You've Created

You now have a complete **multi-layer Azure DevOps integration** that any AI agent in your workspace can use:

```
┌─────────────────────────────────────────────────────────────┐
│                   Any Copilot Agent                          │
│         (Senior Dev, QA, Mobile Dev, SQL Dev, etc.)          │
└─────────────────────────────────────────────────────────────┘
                              │
                              │ can invoke
                              ▼
┌─────────────────────────────────────────────────────────────┐
│           Azure DevOps Assistant (Custom Agent)              │
│     Specialized AI for work item & pipeline workflows       │
│                                                              │
│  • Auto-activates on story files, YAML, task plans         │
│  • Can be invoked manually: @azure-devops-assistant         │
│  • Maintains session context for efficiency                 │
└─────────────────────────────────────────────────────────────┘
                              │
                              │ uses
                              ▼
┌─────────────────────────────────────────────────────────────┐
│      Azure DevOps Workflow Skill (Domain Knowledge)          │
│       Patterns, best practices, decision trees              │
│                                                              │
│  • Work item management workflows                          │
│  • Pipeline troubleshooting patterns                        │
│  • Query and search strategies                              │
│  • Batch operation templates                                │
└─────────────────────────────────────────────────────────────┘
                              │
                              │ calls
                              ▼
┌─────────────────────────────────────────────────────────────┐
│        Azure DevOps MCP Server (Tool Layer)                  │
│          50+ tools for ADO operations                        │
│                                                              │
│  mcp_rp-azure-devo_wit_* (work items)                       │
│  mcp_rp-azure-devo_pipelines_* (builds)                     │
│  mcp_rp-azure-devo_repo_* (PRs, commits)                    │
│  mcp_rp-azure-devo_search_* (queries)                       │
│  mcp_rp-azure-devo_testplan_* (testing)                     │
└─────────────────────────────────────────────────────────────┘
                              │
                              │ connects to
                              ▼
┌─────────────────────────────────────────────────────────────┐
│              Azure DevOps Instances                          │
│                                                              │
│  ┌──────────────────┐      ┌──────────────────┐            │
│  │   On-Premises    │      │   Cloud (SaaS)   │            │
│  │ tfs.internal     │      │ dev.azure.com    │            │
│  └──────────────────┘      └──────────────────┘            │
└─────────────────────────────────────────────────────────────┘
```

## The Three Layers

### 1. MCP Tools (Foundation)
**Location:** External MCP server  
**Type:** 50+ individual tools  
**Purpose:** Direct API calls to Azure DevOps

Examples:
- `mcp_rp-azure-devo_wit_get_work_item` - Get work item by ID
- `mcp_rp-azure-devo_pipelines_run_pipeline` - Trigger build
- `mcp_rp-azure-devo_repo_create_pull_request` - Create PR

**Loaded via:**
```javascript
tool_search_tool_regex(pattern: "mcp_rp-azure-devo")
```

### 2. Skill (Knowledge Layer)
**Location:** `.github/skills/azure-devops-workflow/SKILL.md`  
**Type:** Markdown document with workflow patterns  
**Purpose:** Best practices, decision trees, common patterns

Contains:
- ✅ Workflow templates (sprint planning, release notes, etc.)
- ✅ Error handling strategies
- ✅ Performance optimization tips
- ✅ Multi-instance handling
- ✅ Integration patterns

**Invoked by:** Any agent reading the skill file when needed

### 3. Agent (Orchestration Layer)
**Location:** `.github/agents/azure-devops-assistant.agent.md`  
**Type:** Custom Copilot agent  
**Purpose:** Specialized AI assistant that orchestrates tools using skill knowledge

Features:
- 🤖 Auto-activates on relevant files (stories, YAML, tasks)
- 🧠 Maintains session context
- 🔄 Multi-step workflows
- 💬 Natural language interface
- 📊 Formatted output

**Invoked via:**
- Automatic: Open story file → agent activates
- Manual: `@azure-devops-assistant [request]`
- Delegated: Any agent can invoke as subagent

## File Locations

```
ProjectManagement/
├── .github/
│   ├── agents/
│   │   └── azure-devops-assistant.agent.md      [Custom Agent]
│   └── skills/
│       └── azure-devops-workflow/
│           └── SKILL.md                          [Workflow Skill]
└── ai-docs/
    ├── azure-devops-assistant-guide.md           [Quick Start]
    └── azure-devops-examples.md                  [Examples]
```

## Usage Modes

### Mode 1: Direct Agent Invocation
**When:** You need focused Azure DevOps work  
**How:** Mention the agent explicitly

```
@azure-devops-assistant Show me my active work items
```

The agent:
1. Loads Azure DevOps MCP tools
2. Reads the skill for workflow patterns
3. Executes appropriate tools
4. Formats results

### Mode 2: Automatic Activation
**When:** You're working in relevant files  
**Files that trigger:**
- `stories/**/*.md` - Story documents
- `**/azure-pipelines*.yml` - Pipeline YAML
- `tasks/**/*.md` - Task planning docs
- Any file with "work item", "azure devops", "ado"

**Example:** You open `stories/2445168-due-diligence-mobile/story-01-*.md`

Agent automatically becomes active and can:
- Load work item details from ADO
- Create child tasks
- Update work item state
- Link PRs

### Mode 3: Subagent Delegation
**When:** Another agent needs ADO capabilities  
**How:** Any agent can delegate to the Azure DevOps Assistant

```
User: "Senior Dev, create tasks for this story"

Senior Dev Agent thinks:
  "I need to create work items in Azure DevOps.
   I should use the Azure DevOps Assistant subagent."

Senior Dev Agent:
  runSubagent(
    agentName: "Azure DevOps Assistant",
    prompt: "Create 5 standard dev tasks for story 2445168"
  )
```

### Mode 4: Skill Reference Only
**When:** Agent just needs pattern guidance  
**How:** Any agent reads the skill directly

```
Agent reads: .github/skills/azure-devops-workflow/SKILL.md
Agent learns: "For batch updates, use wit_update_work_items_batch"
Agent applies knowledge without invoking the specialized agent
```

## Key Capabilities

### ✅ Work Item Management
- Create stories, tasks, bugs, features
- Update fields (state, assignment, priority)
- Query by various criteria
- Batch operations for efficiency
- Parent/child relationships
- Link to PRs, commits, builds

### ✅ Pipeline Operations
- Trigger builds with parameters
- Monitor build status
- Retrieve failure logs
- View pipeline definitions
- Cancel or retry builds
- Check build history

### ✅ Search & Queries
- Full-text search across work items
- Execute saved queries
- Filter by iteration, team, state
- Find related items
- Generate reports

### ✅ Repository Integration
- Create pull requests
- List branches and commits
- Link PRs to work items
- Review PR threads
- Search code

### ✅ Test Management
- Create test cases
- Build test suites
- Link tests to work items
- View test results from builds

### ✅ Documentation
- Update wiki pages
- Link documentation to work items
- Auto-generate from work items

## Configuration

### Session Context (Recommended)
Create once per session to avoid repeated prompts:

```
@azure-devops-assistant Remember for this session:
- Instance: Cloud
- Project: RealPage-Facilities  
- Team: Mobile Team
- Sprint: Sprint 43
```

This gets saved to `/memories/session/azure-devops-context.md`

### User Preferences (Optional)
Store long-term preferences in user memory:

```
I prefer:
- Always use cloud instance unless specified
- Default to current sprint for new work items
- Include parent work item in summaries
- Format work item lists as tables
```

## Integration Examples

### In Story Files
When working in `stories/2445168-*/story-01-*.md`:

```markdown
# Story: Due Diligence Navigation

<!-- Ask agent for ADO details -->
@azure-devops-assistant Load the full details for work item 2445168

<!-- Later, create tasks -->
@azure-devops-assistant Create implementation tasks:
1. Update navigation structure
2. Add photo capture screen
3. Implement API integration
```

### In Task Planning
When in `tasks/due-diligence-restructure-2445168/implementation-plan.md`:

```markdown
## Tracking

<!-- Create ADO tasks -->
@azure-devops-assistant Create tracking tasks for this plan and link to 2445168

<!-- Update status -->
@azure-devops-assistant Mark task 2445201 as complete
```

### In Pipeline Debugging
When viewing `repos/facilities-rn-mobile/azure-pipelines-ios.yml`:

```bash
# Check latest build
@azure-devops-assistant What's the status of the iOS build?

# If failed, investigate
@azure-devops-assistant Show me the failure logs for build 4567
```

## Advanced Patterns

### Pattern 1: End-to-End Feature Workflow

```
Step 1: Create story
@azure-devops-assistant Create story "Add export feature" in Sprint 43

Step 2: Break down into tasks
@azure-devops-assistant Create dev tasks for story 2445300

Step 3: Update as you work
@azure-devops-assistant Move task 2445301 to Active

Step 4: Create PR
@azure-devops-assistant Create PR for feature/export and link to 2445300

Step 5: After merge
@azure-devops-assistant Move story 2445300 to Done
```

### Pattern 2: Sprint Management

```
Start of sprint:
@azure-devops-assistant Show unassigned backlog items for Sprint 43
@azure-devops-assistant Assign top 5 stories to Mobile Team

During sprint:
@azure-devops-assistant Daily standup report for Mobile Team
@azure-devops-assistant Show blocked items

End of sprint:
@azure-devops-assistant Generate release notes for Sprint 43
@azure-devops-assistant Move incomplete items to Sprint 44
```

### Pattern 3: Pipeline Monitoring

```
@azure-devops-assistant Monitor mobile builds and alert on failures
@azure-devops-assistant If build fails, create bug and assign to commit author
@azure-devops-assistant Generate weekly build reliability report
```

## Comparison: Before vs After

### Before (Manual ADO Management)
```
1. Open browser, navigate to Azure DevOps
2. Search for work item
3. Read details, copy to notes
4. Open new work item form
5. Fill in all fields manually
6. Link to parent
7. Save and repeat for each task
8. Switch back to VS Code
9. Update local documentation
```
**Time:** ~15-20 minutes for a story with 5 tasks

### After (With Azure DevOps Assistant)
```
@azure-devops-assistant Load story 2445168 details and create 5 standard dev tasks
```
**Time:** ~30 seconds, all work items created and linked

### Impact
- ⚡ **95% time savings** on work item operations
- 🎯 **Zero context switching** - stay in VS Code
- 🤖 **Consistent formatting** - uses templates
- 📊 **Rich reporting** - instant queries and reports
- 🔗 **Better linking** - automatic relationships
- 📝 **Audit trail** - all operations logged

## Extensibility

### Add New Workflows
Edit `.github/skills/azure-devops-workflow/SKILL.md`:

```markdown
### 6. Custom Approval Workflow
```markdown
Goal: Route work items through approval chain

Steps:
1. Check work item type requires approval
2. Identify approvers from team settings
3. Add approval comments
4. Send notifications
5. Track approval status
```

### Add New Agent Capabilities
Edit `.github/agents/azure-devops-assistant.agent.md`:

```markdown
## New Feature: Automatic Bug Triage

When a bug is created:
1. Analyze title and description
2. Suggest priority based on keywords
3. Recommend team assignment
4. Link to similar bugs
5. Add appropriate tags
```

### Create Specialized Agents
Clone the agent for team-specific workflows:

```bash
cp .github/agents/azure-devops-assistant.agent.md \
   .github/agents/qa-devops-assistant.agent.md
```

Customize for QA workflows:
- Focus on test case management
- Bug report creation patterns
- Test result analysis

## Troubleshooting

### Agent Not Responding
1. Check MCP server is running
2. Verify PAT is valid
3. Try manual tool load: `tool_search_tool_regex: "mcp_rp-azure-devo"`

### Wrong Instance Selected
Be explicit in requests:
```
From cloud instance, show me work item 2445168
```

### Tools Not Found
Load tools explicitly before complex workflows:
```
@azure-devops-assistant Load Azure DevOps tools first, then show my work items
```

### Performance Issues
Use batch operations:
```
Update all 20 tasks to Sprint 43 in one batch operation
```

## Best Practices

1. **Set session context early** - Avoids repeated prompts
2. **Use work item IDs when possible** - More precise than searching
3. **Batch related operations** - More efficient, fewer API calls
4. **Be explicit about instance** - Especially in multi-instance environments
5. **Link everything** - PRs to work items, builds to work items, etc.
6. **Use natural language** - Agent understands intent
7. **Review before destructive ops** - Agent will confirm
8. **Leverage saved queries** - Faster than ad-hoc searches

## Next Steps

### 1. Try Basic Operations
```
@azure-devops-assistant Show me my work items
@azure-devops-assistant What's the status of our last mobile build?
```

### 2. Set Your Context
```
@azure-devops-assistant Remember I'm working on:
- Cloud Azure DevOps
- RealPage-Facilities project
- Mobile Team
- Sprint 43
```

### 3. Integrate with Workflows
- Open a story file and ask for ADO details
- Create tasks from your implementation plans
- Generate release notes at sprint end

### 4. Customize
- Add your own workflow patterns to the skill
- Extend the agent with team-specific capabilities
- Create specialized agents for different roles

## Documentation

- **Quick Start:** [ai-docs/azure-devops-assistant-guide.md](./azure-devops-assistant-guide.md)
- **Examples:** [ai-docs/azure-devops-examples.md](./azure-devops-examples.md)
- **Skill Reference:** [.github/skills/azure-devops-workflow/SKILL.md](../.github/skills/azure-devops-workflow/SKILL.md)
- **Agent Config:** [.github/agents/azure-devops-assistant.agent.md](../.github/agents/azure-devops-assistant.agent.md)

---

**Created:** 2026-03-05  
**For:** ProjectManagement workspace  
**Maintained by:** Dev Agent Team
