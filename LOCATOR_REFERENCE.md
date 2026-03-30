# Locator Reference — RPF Facilities Automation

> Quick-reference for all `@FindBy` locators and dynamic locator patterns used across RPF page objects.

---

## 1. Login & Navigation

### LoginPage.java
| Field | Locator | Type |
|-------|---------|------|
| `txtUserName` | `@FindBy` (Page Factory) | Input - username |
| `txtPassword` | `@FindBy` (Page Factory) | Input - password |
| `btnSignIn` | `@FindBy` (Page Factory) | Button - sign in |
| `btnNext` | `@FindBy` (Page Factory) | Button - next |
| `homeTile` | `@FindBy` (Page Factory) | Tile - Facilities |
| `dashboardPageHeader` | `@FindBy` (Page Factory) | Header - Dashboard |
| `logOutLink` | `@FindBy` (Page Factory) | Link - log out |
| `appSwitcher` | `@FindBy` (Page Factory) | Icon - app switcher |

### LeftMenu.java
| Field | Locator | Type |
|-------|---------|------|
| `dashboardIcon` | `@FindBy` (Page Factory) | Icon - Dashboard nav |
| `serviceRequestsIcon` | `@FindBy` (Page Factory) | Icon - SR nav |
| `assetsIcon` | `@FindBy` (Page Factory) | Icon - Assets nav |
| `inspectionsIcon` | `@FindBy` (Page Factory) | Icon - Inspections nav |
| `inventoryIcon` | `@FindBy` (Page Factory) | Icon - Inventory nav |
| `calendarIcon` | `@FindBy` (Page Factory) | Icon - Calendar nav |
| `makeReadyBoardIcon` | `@FindBy` (Page Factory) | Icon - MRB nav |
| `consumptionLogIcon` | `@FindBy` (Page Factory) | Icon - CL nav |
| `turnBoardIcon` | `@FindBy` (Page Factory) | Icon - TB nav |

### TopMenu.java
| Field | Locator | Type |
|-------|---------|------|
| `pageHeader` | `@FindBy` (Page Factory) | Page title header |
| `propertyList` | `@FindBy` (Page Factory) | Property dropdown |
| `propertySearchBox` | `@FindBy` (Page Factory) | Property search input |
| `propertySearchOption` | `@FindBy` (Page Factory) | Property option |
| `propertySelectDropDown` | `@FindBy` (Page Factory) | Property selector |

---

## 2. Dashboard Module — DashBoardPage.java

### KPI Widgets
| Field | Locator | Purpose |
|-------|---------|---------|
| `assetCountTxt` | `@FindBy` | Asset warranty expiration count |
| `assetDropDown` | `@FindBy` | Asset warranty period dropdown |
| `assetDropDownOptions` | `@FindBy` (List) | Dropdown options (30 Day, 60 Day, etc.) |

### Dynamic Locators (Assets KPI)
```java
// "Assets By Item" widget title
By.xpath("//raul-container-title[contains(., 'Assets By Item')]")

// Item name in KPI (e.g., "Carpet")
By.xpath("//span[contains(., '" + itemName + "')]")

// Item count value
By.xpath("//span[contains(., '" + itemName + "')]/..//span[2]")
```

### Other Widgets
| Field | Locator | Purpose |
|-------|---------|---------|
| `taskCountsChk` | `@FindBy` | Task Counts checkbox |
| `kpiChk` | `@FindBy` | KPI checkbox |
| `completionTimesChk` | `@FindBy` | Completion Times checkbox |
| `chargeApprovalWidget` (1week/1to4weeks/4plusweeks) | `@FindBy` | Charge Approval KPI |
| `inspectionKpiWidget` (dueUntilToday/completed/inProgress/overdue) | `@FindBy` | Inspection KPI |
| `makeReadyOnTimeBar` / `makeReadyOverDueBar` | `@FindBy` | Make Ready KPI bars |
| `srCompletedByPriorityWidget` | `@FindBy` | SR Priority widget |

---

## 3. Assets Module — AssetsPage.java

### Asset Creation
| Field | Locator | Purpose |
|-------|---------|---------|
| `newAssetButton` | `@FindBy` | "+ New Asset" button |
| `assetButton` | `@FindBy` | Asset button in create form |
| `locationTypeDropDown` | `@FindBy` | Location type selector |
| `buildingTypeDropDown` | `@FindBy` | Building selector |
| `unitTypeDropDown` | `@FindBy` | Unit selector |
| `areaDropDown` | `@FindBy` | Area selector |
| `assetCategoryDropDown` | `@FindBy` | Category selector |
| `itemDropDown` | `@FindBy` | Item selector |
| `makeDropDown` | `@FindBy` | Make selector |
| `colorDropDown` | `@FindBy` | Color selector |
| `conditionDropDown` | `@FindBy` | Condition selector |
| `assetNumberText` | `@FindBy` | Asset number input |
| `serialNumberText` | `@FindBy` | Serial number input |
| `modelText` | `@FindBy` | Model input |
| `assetSubmitButton` | `@FindBy` | Submit button (create) |

### Asset Edit
| Field | Locator | Purpose |
|-------|---------|---------|
| `editAssetCategoryDropDown` | `@FindBy` | Edit panel - category |
| `editAssetCategoryDropDownOptions` | `@FindBy` (List) | Edit panel - category options |
| `editAssetItemDropDown` | `@FindBy` | Edit panel - item |
| `editAssetItemDropDownOptions` | `@FindBy` (List) | Edit panel - item options |
| `submitAssetEditButton` | `@FindBy` | Edit panel - submit |
| `editAssetCancelBtn` | `@FindBy` | Edit panel - cancel |
| `editAssetNumber` | `@FindBy` | Edit panel - asset number |

### 3-Dot Menu (Dynamic)
```java
// 3-dot icon on asset list row
By.cssSelector("app-common-server-side-table app-raul-action raul-icon i")

// 3-dot icon on asset detail header
By.cssSelector("app-page-header app-raul-action raul-icon i")

// Menu options (after click)
By.cssSelector("bs-dropdown-container button")
// Options: "Edit Asset", "Retire Asset", "Transfer Asset", "Print asset record", "Print Barcode"
```

### Asset List & Search
| Field | Locator | Purpose |
|-------|---------|---------|
| `txtSearchButton` | `@FindBy` | Search button |
| `filterButton` | `@FindBy` | Filter button |
| `assetCount` | `@FindBy` | "X Assets Found" text |
| `assetNumberFirstRecord` | `@FindBy` | First asset link in list |
| `dfltAssetDrpDown` | `@FindBy` | Default search dropdown |
| `assetDfltDrpDown` | `@FindBy` | Additional search dropdown |
| `findButton` | `@FindBy` | Find button |

### Filter Dropdowns
| Field | Purpose |
|-------|---------|
| `buildingTypeFilterDropDown` | Filter by building |
| `categoryTypeFilterDropDown` | Filter by category |
| `itemTypeFilterDropDown` | Filter by item |
| `statusTypeFilterDropDown` | Filter by status |
| `conditionTypeFilterDropDown` | Filter by condition |
| `makeTypeFilterDropDown` | Filter by make |
| `assetNumberFilterTxt` | Filter by asset number |

---

## 4. Common Dynamic Patterns

### Toast Messages
```java
// Checked via page object methods:
verifyToastMessage("Dashboard view created successfully");
containsMessage("Asset updated successfully");
```

### Table Validation
```java
// Get column index by header
int col = assetsPage.getColumnNumberByCell("Item");

// Validate value in that column
assetsPage.validateDynamicTable(String.valueOf(col), "Carpet");
```

### Sorting Validation
```java
assetsPage.VerifyAscending(columnIndex);
assetsPage.VerifyDescending(columnIndex);
```

---

## 5. Notes for AI Code Generation

1. **Always check existing `@FindBy` fields first** before adding dynamic `findElement()` calls.
2. **The 3-dot menu locator differs** between the list view (`app-common-server-side-table`) and detail view (`app-page-header`).
3. **Dropdown selections** follow a pattern: click the dropdown element, then iterate `dropDownOptions` list to find and click the matching text.
4. **Wait strategy** is critical — use `explicitWait()` after every navigation and `waitForLoaderDotsToDisappear()` after page loads.
5. **Closing date-picker / calendar dropdowns**: After entering a date via `sendKeys()` into a date input field (e.g., `editWarrantyExpirationDate`), **click the same date field element again** to close the calendar popup. **Do NOT use `keyBoardEvents("TAB")`** to dismiss date pickers — it can cause focus issues and unreliable behavior. Pattern:
   ```java
   assetsPage.click(assetsPage.editWarrantyExpirationDate, "Click to open");
   assetsPage.editWarrantyExpirationDate.clear();
   assetsPage.sendKeys(assetsPage.editWarrantyExpirationDate, newDate, "Enter date");
   assetsPage.click(assetsPage.editWarrantyExpirationDate, "Click again to close calendar");
   ```
