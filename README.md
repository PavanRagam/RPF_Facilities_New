# **Introduction** 
The RealPage Test Automation project is a generic project that can be used across the organization with minimal effort.

Automation Framework build on Page Factory design pattern. It’s an optimized way to create object repository in POM concept and it helps make the code more readable, maintainable, and reusable.

The beauty of this framework is once the framework got setup from the day one you can start work and use for automation script development. 

Please find the Automation framework provides flexibility to handle below listed type of testing:-
1.	User Interface Testing
2.	Web Services Testing
3.	Data Base Testing
4.	End – To – End Testing
5.  Performance testing
6.  Parallel Tests Execution
7.  Dynamic handling the WebDriver binaries management


# **Setting file configuration on Local Machine**
As we already move to Arifactory. For download dependencies from artifactory, We just need to place the settings.xml in .m2 folder path as show in below screenshot. 

Settings.xml file path:- /RPAutomationDocuments/settings.xml

C:\Users\<username>\.m2

 ![](testAutomationDoc's/setting.png)

# Getting Started
- `git clone`
- `mvn compile`

---

# AI-Assisted Automation with GitHub Copilot

This project supports AI-powered workflows via **GitHub Copilot Chat** + **MCP (Model Context Protocol)** servers for Azure DevOps. Below are the key capabilities and how to use them.

---

## 1. Generate Automation Script from a Work Item

Use Copilot Chat to auto-generate a Selenium/TestNG test method directly from a TFS/Azure DevOps work item.

**Prompt:**
```
Generate automation script for work item 2564779
```

**What happens:**
- Copilot fetches the work item details (title, steps, expected results) from TFS via the MCP Azure DevOps server
- It generates a complete `@Test` method following the project's Page Object Model (BasePage/BaseTest pattern)
- The method is added to the appropriate test class (e.g., `AssetsTests.java`, `ServiceRequestTests.java`)
- It also adds the `<include>` entry to the relevant TestNG XML runner file

**Tips:**
- Specify the module if ambiguous: *"Generate automation script for work item 2564779 in AssetsTests"*
- Review the generated locators and adjust as needed
- The work item must be a **Test Case** type in TFS

---

## 2. Generate Test Cases from a User Story

Use Copilot Chat to write detailed test cases (with steps, expected results, and categories) from a User Story or Feature work item.

**Prompt:**
```
Generate test cases for work item 2581542
```

**What happens:**
- Copilot reads the User Story details (title, description, acceptance criteria) from TFS
- It generates comprehensive test cases covering positive, negative, edge-case, and security scenarios
- Test cases are output in a structured Markdown table with: ID, Title, Category, Steps, Expected Result, Test Type
- Optionally saved to `stories/TestCases/<workItemId>/test-plan.md`

**Tips:**
- You can ask for specific focus: *"Generate test cases for work item 2581542 focusing on API validation"*
- Specify the count if needed: *"Generate 10 test cases for work item 2581542"*

---

## 3. Upload Test Cases to TFS

After generating test cases, upload them to a TFS Test Plan and Suite directly from Copilot Chat.

**Prompt:**
```
Upload test cases to suite 2784814 in plan 2547158
```

**What happens:**
- Copilot creates each test case as a TFS Work Item (type: `Test Case`) under `SpendAndAccounting\AI Team - FAC`
- Sets required fields: Title, Steps, Expected Result, `Custom.TestType` (allowed values: **Functional**, **Integration**, **Performance**, **Regression**, **Sanity**, **Security**)
- Adds all created test cases to the specified Test Suite in batch
- Reports back with TFS IDs and direct links

**Tips:**
- Make sure the test plan and suite already exist in TFS before uploading
- If upload fails with `TF401320`, check that `Custom.TestType` uses one of the allowed values listed above

---

## 4. MCP Configuration & PAT Tokens

The MCP servers are configured in [`mcp-config/mcp.json`](mcp-config/mcp.json). This file connects Copilot to Azure DevOps (cloud + on-prem TFS).

### PAT Tokens Required

| Server | Purpose | PAT Location in `mcp.json` | Permissions Needed |
|--------|---------|---------------------------|-------------------|
| `rp-azure-devops` | Azure DevOps **Cloud** (dev.azure.com) | `servers.rp-azure-devops.env.AZDO_PAT` | Work Items (Read/Write), Test Management (Read/Write), Code (Read) |
| `rp-azure-devops-onprem` | TFS **On-Prem** (tfs.realpage.com) | `servers.rp-azure-devops-onprem.env.AZDO_PAT` | Work Items (Read/Write), Test Management (Read/Write), Code (Read) |

### How to Update PAT Tokens

1. Open `mcp-config/mcp.json`
2. Locate the server block you need to update (`rp-azure-devops` or `rp-azure-devops-onprem`)
3. Replace the value of `AZDO_PAT` with your new token:
   ```json
   "env": {
     "AZDO_BASE_URL": "https://tfs.realpage.com/tfs",
     "AZDO_PAT": "<YOUR_NEW_PAT_TOKEN_HERE>"
   }
   ```
4. Save the file and **restart VS Code** (or reload the Copilot Chat window) for changes to take effect

### How to Generate a PAT Token

**For TFS On-Prem (tfs.realpage.com):**
1. Go to `https://tfs.realpage.com/tfs/_details/security/tokens`
2. Click **+ New Token**
3. Set expiration and select scopes: **Work Items** (Read & Write), **Test Management** (Read & Write)
4. Copy the generated token into `mcp.json`

**For Azure DevOps Cloud (dev.azure.com):**
1. Go to `https://dev.azure.com/Realpage-Azure/_usersSettings/tokens`
2. Click **+ New Token**
3. Select scopes: **Work Items** (Read & Write), **Test Management** (Read & Write), **Code** (Read)
4. Copy the generated token into `mcp.json`

> **Note:** PAT tokens expire. If Copilot's TFS commands start failing with 401/403 errors, regenerate and update the token.

---

## 5. Self-Healing Locators

The framework includes AI-powered self-healing for broken Selenium locators. Configure in `src/test/resources/selfhealing.properties`:

| Property | Values | Description |
|----------|--------|-------------|
| `healing.enabled` | `true` / `false` | Enable/disable AI-powered locator healing |
| `ai.provider` | `openai` / `claude` | Which AI provider to use for healing |
| `Auto_update_HealedLocators` | `true` / `false` | Auto-write healed locators back to source code |

When `Auto_update_HealedLocators=true`, the framework automatically replaces broken locators in your `.java` source files. When `false`, it prints a manual update recommendation in the console and HTML report.


