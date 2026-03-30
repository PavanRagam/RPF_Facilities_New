# AI QA Automation Prompt — RPF Facilities

> **Purpose:** Guide AI assistants (GitHub Copilot, Claude, etc.) when generating or modifying Selenium-based UI automation scripts in this repository.

---

## 1. Project Overview

| Attribute | Value |
|-----------|-------|
| **Repo** | `RPF_Facilities` (TFS: `SpendAndAccounting/_git/RPF_Facilities`) |
| **Language** | Java 15 |
| **Build Tool** | Maven (`pom.xml` at `FacilitiesProject/pom.xml`) |
| **Framework** | RealPage Automation Framework (`rpframework`) + Selenium WebDriver + TestNG |
| **Design Pattern** | Page Object Model (POM) using Page Factory (`@FindBy`) |
| **Reporting** | ATU Reports (`AtuReports.setTestCaseId(...)`) |
| **Test Runner** | TestNG XML suites under `FacilitiesProject/TestRunner/RPF/` |
| **Environment Config** | `src/test/resources/env/sat.properties` |
| **Test Data** | Excel workbooks under `FacilitiesProject/TestData/` |

---

## 2. Directory Structure

```
FacilitiesProject/
├── pom.xml                          # Maven project config
├── src/test/java/com/rp/facilities/
│   ├── base/
│   │   ├── BasePage.java            # Shared page utilities, constants, helper methods
│   │   └── BaseTest.java            # Test base class (extends WebDriverBase), test data constants
│   ├── pages/                       # Page Object classes (one per RPF module)
│   │   ├── LoginPage.java
│   │   ├── LeftMenu.java            # Left sidebar navigation
│   │   ├── TopMenu.java             # Property selector, app switcher
│   │   ├── DashBoardPage.java       # Dashboard KPIs, widgets
│   │   ├── AssetsPage.java          # Asset CRUD, filters, transfers, retire
│   │   ├── ServiceRequestsPage.java
│   │   ├── InspectionsPage.java
│   │   ├── InventoryPage.java
│   │   ├── CalendarPage.java
│   │   ├── ChargeApprovalsPage.java
│   │   ├── ConsumptionLogPage.java
│   │   ├── MakeReadyBoardPage.java
│   │   ├── TurnBoardPage.java
│   │   ├── DueDiligencePage.java
│   │   ├── CentralizedFacilitiesPage.java
│   │   └── UnifiedPlatformFacilitiesPage.java
│   └── scripts/                     # TestNG test classes (one per module)
│       ├── DashBoardTests.java
│       ├── AssetsTests.java
│       ├── ServiceRequestsTests.java
│       ├── InspectionsTests.java
│       ├── ... (mirrors pages/ structure)
│       └── LoginTests.java
├── TestRunner/RPF/                  # TestNG XML suite files
│   ├── DBSanity.xml
│   ├── AssetP1.xml
│   ├── SRP1.xml
│   └── ... (per module & priority level)
├── TestData/                        # Excel test data files
├── TestCases/                       # Documentation
└── src/test/resources/
    ├── atu.properties               # ATU report config
    └── env/
        ├── sat.properties           # SAT environment URLs & credentials
        └── spring-beans.xml         # Spring context config
```

---

## 3. Coding Conventions

### 3.1 Test Class Structure

```java
package com.rp.facilities.scripts;

import com.rp.facilities.base.BaseTest;
import com.rp.facilities.pages.*;
import com.rp.reports.ATUReports;
import com.rp.selenium.annotations.AzureTestCaseId;
import org.testng.annotations.Test;

public class ModuleTests extends BaseTest {

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"<TFS_TC_ID>"})
    @Test(priority = 1, description = "<Brief test description>")
    public void Module_<TFS_TC_ID>() throws Exception {
        AtuReports.setTestCaseId("<TFS_TC_ID>");

        // 1. Login
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        // 2. Select property
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        // 3. Navigate to module
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("<Module Name>");

        // 4. Page interactions
        ModulePage modulePage = getPageFactory().getPageObject(ModulePage.class);
        // ... test steps ...
    }
}
```

### 3.2 Naming Conventions

| Element | Pattern | Example |
|---------|---------|---------|
| Test method | `Module_<TFS_ID>` | `Asset_1763221`, `DB_994279` |
| Page class | `<Module>Page.java` | `AssetsPage.java`, `DashBoardPage.java` |
| Test class | `<Module>Tests.java` | `AssetsTests.java`, `DashBoardTests.java` |
| Locator fields | camelCase | `editAssetItemDropDown`, `assetSubmitButton` |
| Action methods | camelCase verb | `clickFirstRecord()`, `selectItem()` |
| Validation methods | `Validate*` or `verify*` | `ValidateData()`, `verifyStatus()` |

### 3.3 Locator Strategy Priority

1. **`@FindBy` annotations** — For stable, reusable elements (preferred)
2. **Dynamic `driver.findElement(By.xpath(...))`** — For elements that depend on runtime data
3. **CSS selectors** — For 3-dot menu, action buttons
4. **XPath with text** — For KPI widgets, dynamic labels

### 3.4 Common Locator Patterns in This Project

```java
// 3-dot kebab menu on asset detail
WebElement icon = driver.findElement(By.cssSelector("app-page-header app-raul-action raul-icon i"));

// 3-dot menu on asset list row
WebElement icon = driver.findElement(By.cssSelector("app-common-server-side-table app-raul-action raul-icon i"));

// Dropdown options (after clicking a dropdown)
List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

// KPI widget title
driver.findElement(By.xpath("//raul-container-title[contains(., 'Assets By Item')]"));

// KPI item value
driver.findElement(By.xpath("//span[contains(., '" + itemName + "')]/..//span[2]"));

// Today button in date pickers
driver.findElement(By.xpath("...//td[@class='is-today']"));

// Toast messages
// Use verifyToastMessage() or containsMessage() from page objects
```

### 3.5 Wait Strategy

```java
explicitWait(seconds);                              // Thread.sleep wrapper
assetsPage.waitForLoaderDotsToDisappear();           // Loader dots
wait.until(ExpectedConditions.elementToBeClickable(By.xpath("...")));  // Explicit WebDriver wait
```

### 3.6 Assertions

```java
ValidateData("Description", expectedValue, actualValue);           // Exact match
ValidateContainsData("Description", expectedValue, actualValue);   // Contains match
containsMessage("Expected toast text");                            // Toast validation
verify("Expected text on page");                                   // Page source contains
```

---

## 4. Key Page Object Methods — Quick Reference

### LoginPage
| Method | Purpose |
|--------|---------|
| `Login()` | Full login flow (username, password, sign-in) |
| `clickAndSwitchToWindow("Facilities")` | Switch to Facilities app window |

### LeftMenu
| Method | Purpose |
|--------|---------|
| `clickAndSwitchToLeftMenu("Dashboard")` | Navigate to Dashboard |
| `clickAndSwitchToLeftMenu("Assets")` | Navigate to Assets |
| `clickOnDashboardIcon()` | Click Dashboard icon |
| `clickOnAssetIcon()` | Click Assets icon |

### TopMenu
| Method | Purpose |
|--------|---------|
| `selectPropertyFromPropertySelectorFromScript(propertyName)` | Select a property |

### DashBoardPage
| Method | Purpose |
|--------|---------|
| `AssetKPI(itemName)` | Get count for an item in "Assets By Item" widget |
| `clickAssetByName(itemName)` | Click an item name in Assets KPI to navigate to Assets list |
| `selectDashBoard(name)` | Select a dashboard view |

### AssetsPage
| Method | Purpose |
|--------|---------|
| `createSingleUnitAsset(...)` | Create new asset (single unit) |
| `createCommonAreaAsset(...)` | Create new asset (common area) |
| `searchValue(assetNumber)` | Search/filter by asset number |
| `clickFirstRecord()` | Click first asset in list |
| `clickAsset("Edit Asset")` | Open 3-dot menu and select "Edit Asset" |
| `assetCategoryDropdownSelect(text)` | Change category in edit panel |
| `assetItemEditDropdownSelectFirst(text)` | Change item in edit panel |
| `EditAssetDetails(text)` | Open detail-view 3-dot menu and select action |
| `getColumnNumberByCell(headerName)` | Get column index by header name |
| `validateDynamicTable(colIndex, value)` | Validate value in table column |
| `waitForLoaderDotsToDisappear()` | Wait for loading spinner |

---

## 5. How to Generate a New Test

### Step 1: Get the TFS Test Case
Use the Azure DevOps MCP server to fetch work item details:
- Read `Microsoft.VSTS.TCM.Steps` for step-by-step actions and expected results
- Read `System.Tags` for module context (e.g., `RPF - Dashboard`, `RPF-Dashboard`)
- Note the test case ID for method naming and `@AzureTestCaseId` annotation

### Step 2: Identify the Module & Pages
Map the test steps to existing page objects:
- Dashboard → `DashBoardPage.java` + `DashBoardTests.java`
- Assets → `AssetsPage.java` + `AssetsTests.java`
- Service Requests → `ServiceRequestsPage.java` + `ServiceRequestsTests.java`
- Cross-module tests may use multiple page objects

### Step 3: Check for Existing Methods
Before creating new locators or methods:
1. Search existing page objects for reusable methods
2. Check if similar tests already exist (the ID may have related tests)
3. Reuse locators from `@FindBy` fields

### Step 4: Write the Test
Follow the template in Section 3.1. Key patterns:
- All tests extend `BaseTest`
- Use `getPageFactory().getPageObject(PageClass.class)` to get page instances
- Use `AtuReports.setTestCaseId()` for reporting
- Add `@AzureTestCaseId` annotation with TFS ID

### Step 5: Add to TestNG Suite
Add the test method to the appropriate XML suite in `TestRunner/RPF/`.

---

## 6. Environment & Properties

| Property | SAT Value |
|----------|-----------|
| `base_web_url` | `https://www-sat.realpage.com/login/identity/Account/SignIn` |
| `grid` | `true` (runs on Selenium Grid) |
| `grid_url` | `http://rcedvoapwin002.corp.realpage.com:4444/wd/hub` |
| Default property | `Armstrong Ridge` / `propertyName` constant |

---

## 7. Important Notes

- **Do NOT hardcode credentials** — Use `sat.properties` values via framework config.
- **Reuse existing page methods** — The page objects are comprehensive; search before creating new locators.
- **Follow the 3-dot menu pattern** — Asset actions (Edit, Retire, Transfer, Print) use `clickAsset("Action Name")` or `EditAssetDetails("Action Name")`.
- **Wait after navigation** — Always add `explicitWait()` or `waitForLoaderDotsToDisappear()` after page transitions.
- **Test data constants** — Use constants from `BaseTest` (e.g., `propertyName`, `propertyProd`, `unit`).
