package com.rp.facilities.pages;

import com.rp.facilities.base.BasePage;
import io.restassured.response.Validatable;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;


import java.io.FileInputStream;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class ConsumptionLogPage extends BasePage {

    @FindBy(xpath = "//*[@id='debounceSearch']")
    public WebElement searchTxt;
    @FindBy(css = "app-consumption-log app-raul-action raul-icon i")
    public WebElement overFlowIcon;
    @FindBy(xpath = "//app-edit-consumption-log//*[contains(text(),'Yes')]/..//input")
    public WebElement yesRadioButton;
    @FindBy(xpath = "//app-edit-consumption-log//*[contains(text(),'No')]/..//input")
    public WebElement noRadioButton;
    @FindBy(xpath = "//app-edit-consumption-log//span[text()=' Submit ']/../..//button")
    public WebElement submitButton;

    @FindBy(xpath = "//app-edit-consumption-log//*[@placeholder='Comments']")
    public WebElement commentsText;

    @FindBy(css = "bs-dropdown-container div button")
    public List<WebElement> icons;

    @FindBy(css = "raul-snackbar div.r-snackbar__heading span")
    public WebElement toastMessageContent;

    @FindBy(xpath = "//app-edit-consumption-log//label[contains(text(),'Type')]/..//div//button")
    public WebElement typeDropDown;

    @FindBy(xpath = "//app-edit-consumption-log//label[contains(text(),'Type')]/..//raul-option//div/div")
    public List<WebElement> typeDropDownOptions;

    @FindBy(xpath = "//app-edit-consumption-log//label[contains(text(),'Gallons')]/..//raul-input")
    public WebElement gallonsText;

    @FindBy(xpath = "//app-edit-consumption-log//label[contains(text(),'Quarts')]/..//raul-input")
    public WebElement quartsText;

    @FindBy(xpath = "//app-edit-consumption-log//label[contains(text(),'Pounds')]/..//raul-input//input")
    public WebElement poundsText;

    @FindBy(xpath = "//app-edit-consumption-log//label[contains(text(),'Ounces')]/..//raul-input//input")
    public WebElement ouncesText;

    @FindBy(css = "app-consumption-log app-common-server-side-table div.r-w-full raul-simple-table div p")
    public WebElement noItemsText;

    @FindBy(xpath = "(//app-consumption-log//app-common-server-side-table//raul-select[@placeholder='Select an option'])[1]")
    public WebElement basicSearchDropDown;

    @FindBy(xpath = "(//app-consumption-log//app-common-server-side-table//input[@id='debounceSearch'])[1]")
    public WebElement search;

    @FindBy(css = "app-page-header app-raul-action button")
    public WebElement cnLDropdownToggle;

    @FindBy(xpath = "//button[@title='Make default page']")
    public WebElement makeCNLDefaultPage;

    @FindBy(xpath = "//app-consumption-log//app-common-server-side-table//raul-container-title")
    public WebElement consumptionLogTitleCount;

    @FindBy(xpath = "//app-consumption-log//app-common-server-side-table//a[text()=' Export to Excel ']")
    public WebElement consumptionLogExportToExcelBtn;

    @FindBy(xpath = "//app-consumption-log//app-common-server-side-table//raul-simple-table//tbody//tr")
    public List<WebElement> cLServerSideTableRows;

    @FindBy(xpath = "//raul-paging-bar//div[contains(@class,'entry-select')]//select")
    public WebElement pageSizeDropdown;

    @FindBy(xpath = "//div[@class='container-loaderfit']//*[@aria-label='Next Entries']/..//div//div/input")
    public WebElement clNxtEntryPagingInput;

    @FindBy(xpath = "//app-common-server-side-table//table//tr[contains(@class,'whitespace')]//th//button//span")
    public List<WebElement> clPageAscenAndDesecenBtns;

    @FindBy(xpath = "//app-common-server-side-table//table//tr[contains(@class,'whitespace')]//th//raul-grid-sorter")
    public List<WebElement> clPageAscenAndDesecenBtnsDirection;

    @FindBy(xpath="//app-consumption-log//app-common-server-side-table//raul-simple-table//thead//tr//th[string-length((text())) > 0]")
    public List<WebElement> clpagetableHeaders;

    /*this method is used to get the third column text of first row in Consupmtion Log Page*/

    public String getFirstRowThirdColumnText() {

        WebElement firstRow = cLServerSideTableRows.get(0);
        WebElement thirdColCell = firstRow.findElement(By.xpath(".//td[3]"));
        return thirdColCell.getText().trim();
    }

    /**
     * search basic criteria
     *
     * @param value
     */
    public void searchRequestNumber(String value) {
        explicitWait(2);
        searchTxt.clear();
        sendKeys(searchTxt, value, "Entered the Request Number");
        keyBoardEvents("ENTER");
        keyBoardEvents("TAB");
        explicitWait(3);
    }

    /**
     * this method is used to click OverFlow icon to the last 3 Dots
     */
    public void clickOverFlow() {
        explicitWait(12);
        moveToElement(overFlowIcon);
        overFlowIcon.click();
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));
        String expectedColumns[] = {"Edit", "Delete"};
        if (options.size() == expectedColumns.length) {
            for (int i = 0; i < options.size(); i++) {
                ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
            }
        }

    }

    /**
     * This method is used to select the overflow icon options
     *
     * @param text-Edit,Delete etc..
     */
    public void selectAction(String text) {
        explicitWait(3);
        for (int i = 0; i < icons.size(); i++) {
            String dropDownOption = icons.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(icons.get(i), "");
                break;
            }
        }
    }

    /**
     * Provide the Data in Edit Aside Page
     */
    public void PopulateConsumptionData() {
        moveToElement(yesRadioButton);
        jsClick(yesRadioButton, "Click on Yes radio Button");
        click(submitButton, "Click on Submit button");
    }

    /**
     * verify the Data in Edit Aside Page
     */
    public void ValidateConsumptionData() {
        explicitWait(3);
        ValidateData("Yes Radio Button Selected", String.valueOf(yesRadioButton.isSelected()), "True");

    }

    public void verifyNoRecord() {
        explicitWait(3);
        WebElement ele = driver.findElement(By.cssSelector("app-common-server-side-table raul-simple-table > div.r-p-3.r-w-full > p"));
        ValidateContainsData("Verify the record is not available in Active Tab", ele.getText().trim(), "No items.");

    }

    /**
     * verify the toast message
     */
    public void verifyToastMessage(String message) {
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        ValidateContainsData("Verify the warning toast message", getText(toastMessageContent), message);
        explicitWait(2);
    }

    public void EnterText(String text) {
        commentsText.clear();
        sendKeys(commentsText, text, "");
        System.out.println(commentsText.getAttribute("maxlength"));
        ValidateData("Verify the  Length of the Comments text field", commentsText.getAttribute("maxlength"), "255");
    }

    public void ClickSubmit() {
        moveToElement(submitButton);
        click(submitButton, "Click on Submit button");
    }

    public void VerifyTextInGrid(int ColNo, String data) {
        WebElement ele = driver.findElement(By.cssSelector("app-consumption-log app-common-server-side-table table tbody tr td:nth-child(" + ColNo + ") div"));
        ValidateData("Verify the Data for a Column in Grid", data, ele.getText());

    }


    public void validateDynamicTable(String colNo, String actualValue) {
        List<WebElement> rowsCount = driver.findElements(By.cssSelector("app-consumption-log > div > app-common-server-side-table > div > div.r-w-full > raul-simple-table > table > tbody > tr"));
        if (rowsCount.size() == 0) {
            ValidateData("Verify that No rows are displaying with search criteria", noItemsText.getText().trim(), "No items.");

        } else {
            WebElement rightArrow = driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@icon='arrow-right-v']"));

            moveToElement(rightArrow);
            explicitWait(5);
            scrollToBottomOfPage();
            WebElement ele = driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@aria-label='Next Entries']/..//div//div/input"));
            int value = Integer.parseInt(ele.getAttribute("max"));
            System.out.println("value" + value);

            for (int i = 0; i < 2; i++) {
                explicitWait(5);
                System.out.println("Loop" + i);
                scrollToTopOfPage();
                explicitWait(5);
                List<WebElement> rows = driver.findElements(By.cssSelector("app-consumption-log > div > app-common-server-side-table > div > div.r-w-full > raul-simple-table > table > tbody > tr td:nth-child(" + colNo + ")"));
                System.out.println("rows" + rows.size());
                for (int j = 0; j < rows.size(); j++) {
                    ValidateContainsData("Validate the Grid Values", getText(rows.get(j)).toLowerCase(Locale.ROOT), actualValue);
                }
                rightArrow = driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@icon='arrow-right-v']"));
                moveToElement(rightArrow);
                jsClick(rightArrow, "");
                explicitWait(10);
            }
        }
    }

    public void selectUnitNumber(String text, String value) {
        waitForPageElement(basicSearchDropDown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        click(basicSearchDropDown, "Click on the dropDown");
        explicitWait(4);
        List<WebElement> options = driver.findElements(By.xpath("(//app-consumption-log//app-common-server-side-table//raul-select[@placeholder='Select an option'])[1]//raul-option//div/div"));

        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(options.get(i), "");
                break;
            }
        }

        search.clear();
        explicitWait(3);
        sendKeys(search, value, "");
        explicitWait(3);
    }

    @FindBy(xpath = "//raul-paging-bar/div/div[1] //div")
    public WebElement pagingBarSelect;

    @FindBy(xpath = "//raul-paging-bar/div/div[1]/div/select")
    public WebElement selectDropdown;
    @FindBy(xpath = "//raul-simple-table/table/thead/tr/th[1] //raul-grid-sorter //button/span[1]")
    public WebElement sortTypeAscending;

    @FindBy(xpath = "//raul-simple-table/table/thead/tr/th[1] //raul-grid-sorter //button/span[2]")
    public WebElement sortTypeDescending;

    public void clickOnShowEntries() {
        explicitWait(3);
        bringElementInView(pagingBarSelect);
        explicitWait(2);
        pagingBarSelect.click();
        explicitWait(3);
        Select dropdown = new Select(selectDropdown);
        dropdown.selectByValue("50");
        explicitWait(5);
    }

    /**
     * Method is used to Sort Column Values in Ascending and Descending order
     */

    public void sortByColumnName(String columnName, String columnNumber) {

        // STEP 1: Click ASC icon first (NO list taken before clicking)
        try {
            driver.findElement(By.xpath("(//raul-simple-table/table/thead/tr/th[" + columnNumber + "] //raul-grid-sorter //button/span[1])[1]")).click();
        } catch (Exception ex) {
            driver.findElement(By.xpath("(//raul-simple-table/table/thead/tr/th[" + columnNumber + "] //raul-grid-sorter //button/span[1])[2]")).click();
        }
        explicitWait(5);

        // NOW take UI values after clicking ASC
        List<WebElement> elementList = driver.findElements(By.xpath("//raul-simple-table/table//tbody/tr/td[" + columnNumber + "]/div"));
        List<String> afterSortingAscending2 = elementList.stream().map(s -> s.getText()).collect(Collectors.toList());

        // Java sorted list created from UI list
        List<String> afterSortAscending1 = afterSortingAscending2.stream().sorted().collect(Collectors.toList());

        boolean value = afterSortAscending1.equals(afterSortingAscending2);
        ValidateData("Consumption table column name " + columnName + " sorted in ascending order", "true", String.valueOf(value));

        // STEP 2: Now click DESC
        try {
            driver.findElement(By.xpath("(//raul-simple-table/table/thead/tr/th[" + columnNumber + "] //raul-grid-sorter //button/span[2])[1]")).click();
        } catch(Exception exception) {
            driver.findElement(By.xpath("(//raul-simple-table/table/thead/tr/th[" + columnNumber + "] //raul-grid-sorter //button/span[2])[2]")).click();
        }

        explicitWait(8);

        // NOW take UI values after clicking DESC
        List<WebElement> elementList3 = driver.findElements(By.xpath("//raul-simple-table/table//tbody/tr/td[" + columnNumber + "]/div"));
        List<String> afterSortDescending2 = elementList3.stream().map(s -> s.getText()).collect(Collectors.toList());

        // Java sorted reverse list created from UI list
        List<String> afterSortDescending1 = afterSortDescending2.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());

        boolean value1 = afterSortDescending1.equals(afterSortDescending2);
        ValidateData("Consumption table column name " + columnName + " sorted in descending order", "true", String.valueOf(value1));

        explicitWait(4);
    }

    public void sortByDateColumn(String columnName, String columnNumber) {
        SimpleDateFormat sdf = new SimpleDateFormat(prodDtFormat);
        sdf.setLenient(false);

        // ----------------- ASCENDING -----------------

        // 1) Click ASC
        explicitWait(4);
        driver.findElement(By.xpath("//raul-simple-table/table/thead/tr/th[" + columnNumber + "] //raul-grid-sorter //button/span[1]")).click();
        explicitWait(8);

        // 2) Read UI after ASC click
        List<WebElement> ascCells = driver.findElements(By.xpath("//raul-simple-table/table//tbody/tr/td[" + columnNumber + "]/div"));
        List<String> ascTexts = ascCells.stream()
                .map(WebElement::getText)
                .map(t -> t == null ? "" : t.trim())
                .filter(t -> !t.isEmpty())                 // skip blanks
                .collect(Collectors.toList());

        // 3) Parse AFTER-click list
        List<Date> ascActual = new ArrayList<>();
        for (String t : ascTexts) {
            try {
                ascActual.add(sdf.parse(t));
            } catch (Exception ex) {
                System.out.println("ASC parse skip: " + t + " | " + ex.getMessage());
            }
        }

        // 4) Build expected from the same AFTER-click set
        List<Date> ascExpected = ascActual.stream()
                .sorted()
                .collect(Collectors.toList());

        boolean ascOk = ascExpected.equals(ascActual);
        ValidateData("Consumption table column name " + columnName + " sorted in ascending order", "true", String.valueOf(ascOk));

        // ----------------- DESCENDING -----------------

        // 5) Click DESC
        explicitWait(4);
        driver.findElement(By.xpath("//raul-simple-table/table/thead/tr/th[" + columnNumber + "] //raul-grid-sorter //button/span[2]")).click();
        explicitWait(8);

        // 6) Read UI after DESC click
        List<WebElement> descCells = driver.findElements(By.xpath("//raul-simple-table/table//tbody/tr/td[" + columnNumber + "]/div"));
        List<String> descTexts = descCells.stream()
                .map(WebElement::getText)
                .map(t -> t == null ? "" : t.trim())
                .filter(t -> !t.isEmpty())
                .collect(Collectors.toList());

        // 7) Parse AFTER-click list
        List<Date> descActual = new ArrayList<>();
        for (String t : descTexts) {
            try {
                descActual.add(sdf.parse(t));             // same prodDtFormat
            } catch (Exception ex) {
                System.out.println("DESC parse skip: " + t + " | " + ex.getMessage());
            }
        }

        // 8) Build expected descending from the same set
        List<Date> descExpected = descActual.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());

        boolean descOk = descExpected.equals(descActual);
        ValidateData("Consumption table column name " + columnName + " sorted in descending order", "true", String.valueOf(descOk));

        explicitWait(4);
    }

    public void sortByQuantityColumn(String columnName, String columnNumber) {

        // ---------------- ASCENDING ----------------
        // 1) Click ASC
        explicitWait(4);
        driver.findElement(By.xpath("//raul-simple-table/table/thead/tr/th[" + columnNumber + "] //raul-grid-sorter //button/span[1]")).click();
        explicitWait(8);

        // 2) Read UI values AFTER clicking ASC
        List<WebElement> ascCells = driver.findElements(By.xpath("//raul-simple-table/table//tbody/tr/td[" + columnNumber + "]/div"));
        List<String> ascTexts = ascCells.stream().map(WebElement::getText).collect(Collectors.toList());

        // 3) Parse the first numeric token from each cell
        ArrayList<Double> ascActual = new ArrayList<>();
        for (String cell : ascTexts) {
            try {
                if (cell != null) {
                    String firstToken = cell.trim().split("\\s+")[0].replace(",", "");
                    if (!firstToken.isEmpty()) {
                        ascActual.add(Double.parseDouble(firstToken));
                    }
                }
            } catch (Exception ex) {
                System.out.println("ASC parse skip: '" + cell + "' | " + ex.getMessage());
            }
        }

        // 4) Build expected from the same AFTER-click set
        List<Double> ascExpected = ascActual.stream().sorted().collect(Collectors.toList());

        boolean ascOk = ascExpected.equals(ascActual);
        ValidateData("Consumption table column name " + columnName + " sorted in ascending order", "true", String.valueOf(ascOk));

        // ---------------- DESCENDING ----------------
        // 5) Click DESC
        explicitWait(4);
        driver.findElement(By.xpath("//raul-simple-table/table/thead/tr/th[" + columnNumber + "] //raul-grid-sorter //button/span[2]")).click();
        explicitWait(8);

        // 6) Read UI values AFTER clicking DESC
        List<WebElement> descCells = driver.findElements(
                By.xpath("//raul-simple-table/table//tbody/tr/td[" + columnNumber + "]/div")
        );
        List<String> descTexts = descCells.stream().map(WebElement::getText).collect(Collectors.toList());

        // 7) Parse again
        ArrayList<Double> descActual = new ArrayList<>();
        for (String cell : descTexts) {
            try {
                if (cell != null) {
                    String firstToken = cell.trim().split("\\s+")[0].replace(",", "");
                    if (!firstToken.isEmpty()) {
                        descActual.add(Double.parseDouble(firstToken));
                    }
                }
            } catch (Exception ex) {
                System.out.println("DESC parse skip: '" + cell + "' | " + ex.getMessage());
            }
        }

        // 8) Build expected descending from the same set
        List<Double> descExpected = descActual.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());

        boolean descOk = descExpected.equals(descActual);
        ValidateData("Consumption table column name " + columnName + " sorted in descending order", "true", String.valueOf(descOk));
        explicitWait(4);
    }

    public String Date() throws ParseException {

        ZoneId zone1 = ZoneId.of("UTC-5");
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);
        java.time.LocalDate now2= LocalDate.now().plusDays(0);
        now1.format(DateTimeFormatter.ofPattern(dtFormat));
        System.out.println(now1.format(DateTimeFormatter.ofPattern(dtFormat)));
       /* Calendar dateDays = getDateFromCurrentDate(0,0,0);
        System.out.println(convertCalenderToString(dateDays, dtFormat));
*/
       /* String startDate = getUSDateToday(dtFormat);
        System.out.println("date" + startDate);
        Date date1 = new SimpleDateFormat(dtFormat).parse(startDate);
        Date strDate = addDays(date1, 0);
        SimpleDateFormat formatter = new SimpleDateFormat(dtFormat);
        String createDate = formatter.format(strDate);
        return createDate;*/
        return now1.format(DateTimeFormatter.ofPattern(dtFormat));
    }

    public void makeConsumptionLogDefaultPage() {
        waitForPageElement(cnLDropdownToggle, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for drop down toggle to appear");
        moveToElement(cnLDropdownToggle);
        click(cnLDropdownToggle, "Clicked");
        explicitWait(3);
        jsClick(makeCNLDefaultPage, "Clicked");

    }

    public String verifyTitle() {
        String cnlTitle = driver.getTitle();
        return cnlTitle;
    }
    public void validateDefaultPage() {
        String expectedPageTitle = "Consumption Log";
        ValidateData("Validate Consumption Log Title", expectedPageTitle, verifyTitle());
    }

    /*this method is used verify the Consumption Log Page headers with the Excel Headers*/

    public void verifyConsumptionLogExcelHeaders(String excelPath) throws Exception {
        FileInputStream fs = new FileInputStream(excelPath);
        XSSFWorkbook workbook = new XSSFWorkbook(fs);
        XSSFSheet sheet = workbook.getSheetAt(0);

        String[] expectedHeaderTitles = {"Type", "Date", "Number", "Location", "Quantity",
                                         "Fixed", "Technician", "Comment"};
        for (int i = 0; i < 8; i++) {
            String header;
            header = sheet.getRow(0).getCell(i).getStringCellValue().toString();

            ValidateData("Verify the headers",header.trim(), expectedHeaderTitles[i]);
        }

        fs.close();
    }

    /*this method is used to collect all the Numbers from the Consumption Log Page*/

    public List<String> getAllCLNumbers() {
        List<String> thirdColumnValues = new ArrayList<>();
        for (WebElement row : cLServerSideTableRows) {
            WebElement thirdColCell = row.findElement(By.xpath(".//td[3]"));
            thirdColumnValues.add(thirdColCell.getText().trim());
        }
        return thirdColumnValues;
    }

    /*this method is used to Validate the Consumption Log Title Count,  Default Page size value, current Page number and
    the collecting the numbers and returning the values */

    public Map<String, Object> validateConsumptionLogPage() {

        String clTotalTitleCount = consumptionLogTitleCount.getText().trim();
        String totalTitleCount = clTotalTitleCount.replaceAll("\\D+", "");

        List<String> clNumbers = getAllCLNumbers();
        System.out.println("Consumption log " + clNumbers);
        ValidateContainsData("Default consumption count", "10", String.valueOf(clNumbers.size()));

        validateDefaultPageSize(pageSizeDropdown);
        validateCurrentPageNumber(clNxtEntryPagingInput);

        Map<String, Object> result = new HashMap<>();
        result.put("totalTitleCount", totalTitleCount);
        result.put("clNumbers", clNumbers);

        return result;
    }

    /*this method is used to sort the columns in the Consumption Log Page using Index*/

    public void clickSortButtonByIndex(int sortingIndex){

        int zeroBasedIndex = sortingIndex - 1;
        int columnIndex = zeroBasedIndex / 2;
        WebElement sortButton = clPageAscenAndDesecenBtns.get(zeroBasedIndex);
        WebElement header = clpagetableHeaders.get(columnIndex);
        WebElement directionElement = clPageAscenAndDesecenBtnsDirection.get(columnIndex);

        String columnName = header.getText().trim();
        if(sortingIndex%2!=0) {
            jsClick(sortButton, "" + columnName + " button");
            explicitWait(2);
        }
        else {
            click(sortButton, "" + columnName + " button");
            explicitWait(2);
            jsClick(sortButton, "" + columnName + " button");
            explicitWait(2);
        }

        String direction = directionElement.getDomAttribute("direction");
        System.out.println("Direction value:"+direction);

        String cls = sortButton.getDomAttribute("class");
        boolean isActive = cls != null && cls.contains("r-grid__sorter__icon--active");
        ValidateContainsData(columnName + " sorted in " + direction + " order", "true", String.valueOf(isActive));
    }



}
