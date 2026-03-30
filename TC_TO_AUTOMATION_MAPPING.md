# Test Case to Automation Mapping Guide

> **Purpose:** A step-by-step guide for converting TFS Test Cases into automated Selenium scripts following the RPF project conventions.

---

## Workflow

```
┌─────────────────────────┐
│  1. Fetch TFS Test Case │
│  (Work Item ID)         │
└───────────┬─────────────┘
            │
            ▼
┌─────────────────────────┐
│  2. Parse Test Steps    │
│  (Actions + Expected)   │
└───────────┬─────────────┘
            │
            ▼
┌─────────────────────────┐
│  3. Map Steps to        │
│  Existing Page Methods  │
└───────────┬─────────────┘
            │
            ▼
┌──────────────────────────────┐
│  4. Identify Missing Methods │
│  / Locators                  │
└───────────┬──────────────────┘
            │
            ▼
┌─────────────────────────┐
│  5. Write Test Method   │  
│  in *Tests.java         │
└───────────┬─────────────┘
            │
            ▼
┌─────────────────────────┐
│  6. Add to TestNG Suite │
│  XML                    │
└─────────────────────────┘
```

---

## Step-by-Step

### Step 1: Fetch the TFS Test Case

Use the Azure DevOps MCP tool or API:
```
Work Item ID: 1763221
Fields needed:
  - System.Title → test description
  - Microsoft.VSTS.TCM.Steps → XML with actions and expected results
  - System.Tags → module identification
  - Custom.TestType → Regression, Functional, etc.
  - Custom.AutomationType → UI, API, etc.
```

### Step 2: Parse the Steps XML

The `Microsoft.VSTS.TCM.Steps` field contains XML:
```xml
<steps id="0" last="13">
  <step id="2" type="ActionStep">
    <parameterizedString isformatted="true">Precondition: User has access</parameterizedString>
    <parameterizedString isformatted="true"/>
  </step>
  <step id="3" type="ValidateStep">
    <parameterizedString isformatted="true">Login to RPF then go to Dashboard</parameterizedString>
    <parameterizedString isformatted="true">Dashboard page is displayed</parameterizedString>
  </step>
  ...
</steps>
```

- `ActionStep` = precondition or setup action (no assertion needed)
- `ValidateStep` = action + expected result (needs assertion)

### Step 3: Map to Existing Methods

Common step → method mappings:

| Test Step Pattern | Page | Method |
|-------------------|------|--------|
| "Login to RPF" | `LoginPage` | `Login()` + `clickAndSwitchToWindow("Facilities")` |
| "Go to Dashboard" | `LeftMenu` | `clickAndSwitchToLeftMenu("Dashboard")` |
| "Select a dashboard view where KPIs are included" | `DashBoardPage` | `selectDashBoard(name)` or `setCustomDashboardView()` |
| "Find the Assets KPI" | `DashBoardPage` | `AssetKPI(itemName)` — scroll to widget, get count |
| "Click the asset item name" | `DashBoardPage` | `clickAssetByName(itemName)` |
| "Click the 3-dotted menu > Edit asset" | `AssetsPage` | `clickAsset("Edit Asset")` (list view) or `EditAssetDetails("Edit Asset")` (detail view) |
| "Change the Item" | `AssetsPage` | `assetCategoryDropdownSelect()` + `assetItemEditDropdownSelectFirst()` |
| "Click Submit" | `AssetsPage` | `click(submitAssetEditButton)` |
| "Verify asset count reduced" | `DashBoardPage` | `AssetKPI(itemName)` → compare old vs new count |
| "Verify asset not in filtered list" | `AssetsPage` | `searchValue()` → `verifyNoRecords()` or `validateDynamicTable()` |

### Step 4: Identify Gaps

If a test step doesn't map to an existing method:
1. **Check locators** — Is the element already in `@FindBy` fields?
2. **Add method** — Write a new method in the relevant Page class
3. **Add locator** — If the element isn't in the Page class, add a `@FindBy` field
4. **Document** — Note the new method/locator in this mapping

### Step 5: Write the Test Method

See `AI_QA_AutomationPrompt.md` Section 3.1 for the template.

Key requirements:
- Method name: `DB_<TFS_ID>` or `Asset_<TFS_ID>` (module prefix + ID)
- `@AzureTestCaseId` annotation with the TFS test case ID
- `AtuReports.setTestCaseId()` as the first line
- Follow login → property select → navigate → interact → assert pattern

### Step 6: Add to TestNG Suite

Add to the appropriate XML in `TestRunner/RPF/`:
```xml
<class name="com.rp.facilities.scripts.AssetsTests">
    <methods>
        <include name="Asset_1763221"/>
    </methods>
</class>
```

---

## Example: TC 1763221 Mapping

**Title:** Change the Item of the asset record displayed on the Assets KPI - New item is not part of the top 5 items

| Step | Action | Method Mapping |
|------|--------|---------------|
| 1 | Precondition: User has access | (setup — handled by login) |
| 2 | Login → Dashboard | `loginPage.Login()` → `leftMenu.clickOnDashboardIcon()` |
| 3 | Select dashboard with KPIs | `dashBoardPage.selectDashBoard(...)` or navigate to default |
| 4 | Find Assets KPI, note item + count | `dashBoardPage.AssetKPI(itemName)` → store value |
| 5 | Click asset item name | `dashBoardPage.clickAssetByName(itemName)` |
| 6 | Click asset number → 3-dot → Edit | `assetsPage.clickFirstRecord()` → `assetsPage.EditAssetDetails("Edit Asset")` |
| 7 | Change Item (not top 5) | `assetsPage.assetItemEditDropdownSelectFirst(...)` |
| 8 | Click Submit | `assetsPage.click(submitAssetEditButton)` |
| 9 | Go back to Dashboard | `leftMenu.clickOnDashboardIcon()` |
| 10 | Verify count reduced | `dashBoardPage.AssetKPI(itemName)` → compare |
| 11 | Click asset item name | `dashBoardPage.clickAssetByName(itemName)` |
| 12 | Verify updated asset not in list | Check list doesn't contain the edited asset |

---

## Locator Discovery Checklist

When analyzing the codebase for locators:

- [ ] Check `@FindBy` fields in the relevant Page class
- [ ] Search for `driver.findElement` in the Page class for dynamic locators
- [ ] Check `BasePage.java` for shared locators
- [ ] Look at existing tests for the same module to see locator usage patterns
- [ ] If locator is missing, inspect the web app's HTML structure (component tags like `raul-*`, `app-*`)
