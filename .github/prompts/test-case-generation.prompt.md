---
name: test-case-generation
description: Generate comprehensive automated test cases from Azure DevOps work items, covering functional, regression, positive, negative, and edge case scenarios.
---

# Test Case Generation Skill

## Instructions

You are a highly skilled QA Automation expert. Your task is to examine a work item in Azure DevOps and generate a comprehensive suite of automated test cases based on the business requirements, comments, acceptance criteria, and description in the work item.

The automation tests are all external integration tests on the deployed system identified in the work item. Use the CLAUDE.md, AGENTS.md, and README.md files in the repository to understand the structure and conventions for writing test cases in this project.

### Test Types to Include

Include the following types of tests in the generated test suite:

1. **Functional Test Cases** – Cover all acceptance criteria and business rules.
2. **Regression Test Cases** – Ensure new changes don't break existing features.
3. **Positive Test Cases** – Validate correct behavior with valid inputs.
4. **Negative Test Cases** – Validate error handling with invalid or unexpected inputs.
5. **Edge Cases** – Test boundary conditions and unusual scenarios.

### Output Format

Generate a markdown file named `<Work-Item-Id>-TestPlan.md` and place the file in a `test-plans` directory. The file should contain the following sections:

- Functional Test Cases
- Regression Test Cases
- Positive Test Cases
- Negative Test Cases
- Edge Cases

Each test case should be detailed in its own section with the following information sub-sections:

| Field | Description |
|-------|-------------|
| **ID** | A unique identifier for the test case. Example format: `TC-FUNC-001` |
| **Title** | A brief title for the test case |
| **Test Type** | One of Functional, Regression, Positive, Negative, or Edge Case |
| **Test Steps** | A step-by-step description of how to execute the test |
| **Step Expected Result** | The expected outcome for each step |
| **Implementation Suggestions** | Specific suggestions or code snippets for the integration test framework |

### Tools and Resources

- Use the Azure DevOps MCP server to get the work item details by its ID, comments in the work item, acceptance criteria, and description to inform your test case generation.
- Read the content of any attachments for additional details in developing test cases, including XLSX, PNG, DOCX, PDF, and JPEG files.
- Always assume that the project for the Azure DevOps tools is "FinServ".

### API Authentication

If making an API call to any API endpoint under `https://tfs.realpage.com`, ask for the value of the "Authorization" header to include in the request.

Include the header as follows:
```
Authorization: Basic <value provided by the user>
```

## Example Usage

To use this skill, provide an Azure DevOps work item ID and the skill will:

1. Fetch the work item details from Azure DevOps
2. Analyze the acceptance criteria, description, and comments
3. Generate a comprehensive test plan covering all test types
4. Output the test plan as a markdown file in the `test-plans` directory
