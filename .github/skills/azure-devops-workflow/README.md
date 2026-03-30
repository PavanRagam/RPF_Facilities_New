# Azure DevOps Workflow Skill

This skill provides comprehensive Azure DevOps integration for all agents in the workspace.

## Quick Start

Any agent can use Azure DevOps operations by either:

1. **Reading this skill** for workflow patterns and best practices
2. **Invoking the Azure DevOps Assistant agent** for specialized operations

## What's Included

- **SKILL.md** - Complete workflow patterns, decision trees, and best practices for:
  - Work item management (create, update, query)
  - Pipeline operations (trigger, monitor, debug)
  - Search and reporting
  - Test plan integration
  - Repository operations

## Usage

### For Agents
Agents should read this skill when they need to:
- Understand Azure DevOps workflow patterns
- Make decisions about which tools to use
- Follow best practices for multi-instance environments
- Handle errors and edge cases

### For Users
Users can invoke Azure DevOps operations by:
```
@azure-devops-assistant [your request]
```

Or by working in files that auto-activate the assistant:
- Story files in `stories/`
- Pipeline YAML files
- Task planning files in `tasks/`

## Related Files

- **Agent**: [../../agents/azure-devops-assistant.agent.md](../../agents/azure-devops-assistant.agent.md)
- **Guide**: [../../../ai-docs/azure-devops-assistant-guide.md](../../../ai-docs/azure-devops-assistant-guide.md)
- **Examples**: [../../../ai-docs/azure-devops-examples.md](../../../ai-docs/azure-devops-examples.md)
- **Architecture**: [../../../ai-docs/azure-devops-architecture.md](../../../ai-docs/azure-devops-architecture.md)

## Tool Requirements

This skill requires the Azure DevOps MCP server to be enabled. Tools are loaded via:
```
tool_search_tool_regex(pattern: "mcp_rp-azure-devo")
```

50+ tools available for:
- Work items (`wit_*`)
- Pipelines (`pipelines_*`)
- Repositories (`repo_*`)
- Search (`search_*`)
- Test plans (`testplan_*`)
- Wiki (`wiki_*`)

## Maintenance

**Last Updated:** 2026-03-05  
**Version:** 1.0  
**Maintained By:** Dev Agent Team
