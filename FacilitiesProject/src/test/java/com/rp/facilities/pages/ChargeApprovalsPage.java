package com.rp.facilities.pages;

import com.rp.facilities.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class ChargeApprovalsPage extends BasePage {

    @FindBy(css = "app-charge-approvals> div >app-common-server-side-table >div >div.r-w-full raul-simple-table table tr:nth-child(1) td")
    public List<WebElement> chargeApprovalValues;

    @FindBy(css = "app-charge-approvals> div >app-common-server-side-table >div >div.r-w-full raul-simple-table table tr:nth-child(2) td")
    public List<WebElement> addRelatedCharge;

    @FindBy(xpath = "(//app-charge-approvals//app-common-server-side-table//raul-select[@placeholder='Select an option'])[1]")
    public WebElement basicSearchDropDown;

    @FindBy(xpath = "(//app-charge-approvals//app-common-server-side-table//input[@id='debounceSearch'])[1]")
    public WebElement search;

    @FindBy(css = "app-charge-approvals> div >app-common-server-side-table >div >div.r-w-full raul-simple-table table td:nth-child(10) div i ")
    public WebElement overFlowIcon;

    @FindBy(css = "bs-dropdown-container div button")
    public List<WebElement> icons;

    @FindBy(xpath = "//app-approve-waive-reject-charge// raul-aside-body//label[text()='Enter approver notes']/..//div/textarea")
    public WebElement commentsText;

    @FindBy(css = "app-raul-action button raul-icon i")
    public WebElement detailsPageOverFlowIcon;

    @FindBy(xpath = "//app-approve-waive-reject-charge// raul-aside-body//label[text()='Enter approver notes *']/..//div/textarea")
    public WebElement waiveText;

    @FindBy(xpath = "//app-approve-waive-reject-charge//raul-aside-footer//button[@type='submit']")
    public WebElement approveButton;

    @FindBy(xpath = "//app-add-related-charge//*[@type='number']")
    public WebElement amountText;

    @FindBy(xpath = "//app-add-related-charge//raul-aside-body//*[label='Transaction code *']//div//button")
    public WebElement transactionCodeDropDown;

    @FindBy(xpath = "//app-add-related-charge//raul-aside-body//*[label='Transaction code *']//div//raul-option")
    public List<WebElement> transactionCodeDropDownOptions;

    @FindBy(xpath = "//app-add-related-charge//raul-aside-footer//button[@type='submit']")
    public WebElement saveButton;

    @FindBy(xpath = "//app-approval-panels/app-edit-charge-approval//raul-aside-body//raul-textarea//textarea")
    public WebElement approvalNotes;

    @FindBy(xpath = "//app-show-related-charge/app-edit-charge-approval//raul-textarea//textarea")
    public WebElement showRelatedApprovalNotes;

    @FindBy(xpath = "//app-show-related-charge //app-edit-charge-approval //textarea[@name='note']")
    public WebElement editChargeApprovalNotes;

    @FindBy(xpath = "//raul-list-item[.//raul-list-item-title[normalize-space()='Approval notes']]//raul-list-item-subtitle")
    public WebElement approvalNotesTextGeneralTab;

    @FindBy(xpath = "//app-show-related-charge//table[thead[@class='r-thead-sticky']]//tbody//tr")
    public List<WebElement> realtedChargesAllRows;

    @FindBy(xpath = "(//app-charge-approvals//raul-simple-table//table//raul-checkbox//input[@type='checkbox'])[1]")
    public WebElement chkAll;

    @FindBy(xpath = "//app-charge-approvals//div[@class='container-loaderfit']//span[text()='Approve']/../..//button")
    public WebElement blkApproveButton;

    @FindBy(xpath = "//app-charge-approvals//div[@class='container-loaderfit']//span[text()='Reject']/../..//button")
    public WebElement blkRejectButton;

    @FindBy(xpath = "//app-charge-approvals//div[@class='container-loaderfit']//span[text()='Waive']/../..//button")
    public WebElement blkWaiveButton;

    @FindBy(css = "app-charge-approvals> div >app-common-server-side-table >div >div.r-w-full raul-simple-table table tr td:nth-child(1) div a")
    public List<WebElement> approvalNumber;

    @FindBy(xpath = "//div[@class='container-loaderfit']//*[@icon='content-filter']")
    public WebElement advanceFilterButton;

    @FindBy(xpath = "//app-approval-filters//label[contains(text(),'Created Date From/To')]/..//raul-input//input")
    public WebElement createdDt;

    @FindBy(xpath = "//app-approval-filters//raul-aside-footer//button[@type='submit']")
    public WebElement advanceFilterFindButton;

    @FindBy(xpath = "//app-approval-filters//label[contains(text(),'Status')]/..//div/div[4]")
    public WebElement advanceFilterStatusDropDown;

    @FindBy(xpath = "//app-approval-filters//label[contains(text(),'Status')]/..//div/raul-option/div/div")
    public List<WebElement> advanceFilterStatusDropDownOptions;

    @FindBy(xpath = "//app-approval-filters//label[contains(text(),'Building')]/..//div/div[4]")
    public WebElement advanceFilterBuildingDropDown;

    @FindBy(xpath = "//app-approval-filters//label[contains(text(),'Building')]/..//div/raul-option/div/div")
    public List<WebElement> advanceFilterBuildingDropDownOptions;

    @FindBy(xpath = "//app-approval-filters//label[contains(text(),'Unit')]/..//div/div[4]")
    public WebElement advanceFilterUnitDropDown;

    @FindBy(xpath = "//app-approval-filters//label[contains(text(),'Unit')]/..//div/raul-option/div/div")
    public List<WebElement> advanceFilterUnitDropDownOptions;

    @FindBy(xpath = "//app-approval-filters//label[contains(text(),'Amount')]/..//input")
    public WebElement advanceFilterAmountText;

    @FindBy(xpath = "//app-approval-filters//label[contains(text(),'Request number')]/..//input")
    public WebElement advanceFilterRequestNumberText;

    @FindBy(css = "app-charge-approvals app-common-server-side-table div.r-w-full raul-simple-table div p")
    public WebElement noItemsText;

    @FindBy(css = "app-charge-approvals app-common-server-side-table raul-filter-bar raul-select button")
    public WebElement filterDropDown;

    @FindBy(css = "app-charge-approvals app-common-server-side-table raul-filter-bar raul-select div raul-option div div")
    public List<WebElement> filterDropDownOptions;

    @FindBy(xpath = "//app-charge-approvals//app-common-server-side-table//raul-input[@type='search']")
    public WebElement searchText;

    @FindBy(xpath = "(//app-edit-charge-approval//*[@placeholder='Amount'])[1]")
    public WebElement chargeEditTxt;

    @FindBy(xpath = "//app-show-related-charge/app-edit-charge-approval//raul-input//input")
    public WebElement realatedChargeEditTxt;

    @FindBy(xpath = "(//app-edit-charge-approval//raul-aside-body//raul-select[@label='Transaction code *']//button)[1]/..//raul-option//div/div")
    public List<WebElement> transactionCodeOptions;
    @FindBy(xpath = "(//app-edit-charge-approval//raul-aside-body//raul-select[@label='Transaction code *']//button)[1]")
    public  WebElement transactionCodeButton;
    @FindBy(xpath = "(//app-edit-charge-approval//raul-aside-body//raul-select[@label='Transaction code *']//button)[1]//div[4]")
    public  WebElement transactionTxt;

    @FindBy(xpath = "(//*[@field='CAresidentStatus']//span)[1]")
    public  WebElement residentDsc;

    @FindBy(xpath = "(//*[@field='CArequestNumber']//span)[1]")
    public WebElement requestNumDesc;

    @FindBy(xpath = "(//*[@field='CAapprovalStatus']//span)[1]")
    public WebElement statusDesc;

    @FindBy(xpath = "//tbody//tr[1]//td[6]//a")
    public  WebElement apprvlNumber;

    @FindBy(xpath = "//tbody//tr[1]//td[1]//a")
    public  WebElement chrgApprvlNumber;

    @FindBy(xpath = "//button[@id='approvalHistory-tab']")
    public  WebElement activitytab;

    @FindBy(xpath = "//app-add-related-charge//raul-aside-body//raul-select[@label='Transaction code *']//button")
    public  WebElement transactionCodeAddChargeButton;
    @FindBy(xpath = "//app-add-related-charge//raul-aside-body//raul-select[@label='Transaction code *']//button/..//raul-option//div/div")
    public  List<WebElement> transactionCodeAddChargeOptions;
    @FindBy(xpath = "//app-add-related-charge//input")
    public  WebElement transactionAddChargeTxt;
    @FindBy(xpath = "//app-add-related-charge//raul-button//span[text()=' Save ']/../..//button")
    public  WebElement addChrgSaveBtn;
    @FindBy(xpath = "//raul-simple-table//table//tbody//tr//td[9]")
    public List<WebElement> Status;




 @FindBy(xpath = "(//app-approval-panels//app-edit-charge-approval//raul-aside-footer//raul-aside-actions//raul-button//span[text()=' Submit '])[1]")
   // @FindBy(xpath = "//app-edit-consumption-log//raul-aside-footer//raul-aside-actions//raul-button//span[text()  =' Submit ']")
    public WebElement editChargeSubmitBtn;
    @FindBy(xpath = "//app-charge-approval-multi-action/../app-edit-charge-approval//raul-aside-footer//button[@type='submit']")
    public WebElement editChrgSubmitBtn;
    @FindBy(xpath = "//app-approval-panels/app-show-related-charge/app-edit-charge-approval//raul-aside-footer//button[@type='submit']")
    public WebElement editChargeApprovalsRelatedChargeSubmitButton;
    @FindBy(xpath = "//app-approval-panels/app-edit-charge-approval//raul-aside-footer//button[@type='submit']")
    public WebElement editChargeApprovalsRelatedChargeSubmitButtonIns;
    @FindBy(xpath = "(//app-show-related-charge//raul-aside-footer//span[normalize-space()='Close']/ancestor::div[contains(@class,'r-button')]//button)[last()]")
    public WebElement relatedChargesCloseButton;
    @FindBy(xpath = "//raul-container-title[@class='r-mb-0 hydrated']")
    public WebElement chargeApprovalCount;

    @FindBy(xpath = "(//td[@class='r-w-auto']//a)[1]")
    public WebElement assetNumberFirstRecord;
    @FindBy(xpath = "(//app-show-related-charge//app-common-client-side-table//raul-grid-sorter[@field='approvalNumber']//button//span)")
    public List<WebElement> approvalNumberSorter;
    @FindBy(xpath = "(//app-show-related-charge//app-common-client-side-table//raul-grid-sorter[@field='createdDate']//button//span)[1]")
    public WebElement createdDateSorter;
    @FindBy(xpath = "(//app-show-related-charge//app-common-client-side-table//raul-grid-sorter[@field='createdDate']//button//span)[2]")
    public WebElement createdDateSorterDesc;
    @FindBy(xpath = "(//app-show-related-charge//app-common-client-side-table//raul-grid-sorter[@field='amount']//button//span)")
    public List<WebElement> amountSorter;


    @FindBy(xpath = "//app-show-related-charge//app-common-client-side-table//raul-simple-table//table//tr[1]//td[5]/p")
    public WebElement chargeAmountTxt;

    @FindBy(xpath = "//app-charge-approval-history//raul-list-item[.//*[normalize-space()='Amount']]//raul-list-item-subtitle")
    public WebElement approvalHistoryAmountTxt;

    @FindBy(xpath = "//app-charge-approval-history//raul-list-item[.//*[normalize-space()='Status']]//raul-list-item-subtitle")
    public WebElement approvalHistoryStatus;

    @FindBy(xpath = "//app-show-related-charge//app-common-client-side-table//raul-simple-table//table//tr[1]//td[7]/a")
    public WebElement EditBtn;

    @FindBy(css = "app-page-header app-raul-action button")
    public WebElement chargeApprovalDefaultPageButton;

    @FindBy(css = "app-common-server-side-table raul-container-title")
    public WebElement chargeApprovalsCount;

    @FindBy(xpath = "//raul-paging-bar//div[contains(@class,'entry-select')]//select")
    public WebElement pageSizeDropdown;

    @FindBy(xpath = "//div[@class='container-loaderfit']//*[@aria-label='Next Entries']/..//div//div/input")
    public WebElement pageInput;

    @FindBy(xpath = "//raul-paging-bar//div[contains(@class,'paging-bar__nav')]")
    public WebElement navBar;

    @FindBy(xpath = "//div[@class='container-loaderfit']//*[@aria-label='Next Entries']/..//div//div/input")
    public WebElement chargeApprovalTableNxtEntryPagingInput;

    @FindBy(css = "app-charge-approvals> div >app-common-server-side-table >div >div.r-w-full raul-simple-table table tbody tr ")
    public List<WebElement> chargeApprovalTableRows;

    @FindBy(xpath = "//app-common-server-side-table//table//tr[contains(@class,'whitespace')]//th//button//span")
    public List<WebElement> caPageAscenAndDesecenBtns;

    @FindBy(xpath = "//app-common-server-side-table//table//tr[contains(@class,'whitespace')]//th//raul-grid-sorter")
    public List<WebElement> caPageAscenAndDesecenBtnsDirection;

    @FindBy(xpath = "(//app-charge-approvals// raul-simple-table//table //thead/tr)[1]//th")
    public List<WebElement> caPageTableRows;

    @FindBy(xpath = "//tr/td[1]//a[@class='r-text-primary']")
    public List<WebElement> chargeApprovalNumbers;

    @FindBy(xpath = "//div[contains(@class,'r-aside__dialog') and not(contains(@style,'display: none'))]//app-common-client-side-table//tbody/tr")
    public List<WebElement> relatedChargeRows;

    @FindBy(xpath = "(//raul-breadcrumb//a)[2]")
    public WebElement breadCrmbInsNum;

    @FindBy(css = "raul-snackbar div.r-snackbar__heading span")
    public WebElement toastMessageContent;

    /**
     * Retrieves the maximum number of pages from the navigation bar.
     *
     */
    public int getMaxPages() {
        String text = navBar.getText();
        String max = text.substring(text.lastIndexOf("of") + 2).trim();
        return Integer.parseInt(max);
    }

    /**
     * Navigates through all pages using the page input field
     * and verifies that each record matches the expected status.
     *
     * @param expectedStatus
     */
    public void paginateUsingInput(String expectedStatus)
    {
        int maxPages = getMaxPages();

        for (int page = 1; page <= maxPages; page++)
        {
            pageInput.clear();
            pageInput.sendKeys(String.valueOf(page));
            pageInput.sendKeys(Keys.ENTER);
            explicitWait(3);

            System.out.println(" On page: " + page);
            verifyAllStatuses(expectedStatus);
        }
        System.out.println(" Completed pagination for: " + expectedStatus);
    }

    /**
     * Verifies that all values in the Status column match the expected status.
     *
     * @param expectedStatus status that every row should display
     */
    public void verifyAllStatuses(String expectedStatus)
    {
        explicitWait(2);

        for (WebElement statusCell : Status)
        {
            String actual = statusCell.getText().trim();
            ValidateData("Validate the Status column", expectedStatus, actual);

            if (!actual.equalsIgnoreCase(expectedStatus)) {
                throw new AssertionError(
                        " Status mismatch! Expected=" + expectedStatus + " but found=" + actual
                );
            }
        }

        System.out.println(" All rows verified for Status: " + expectedStatus);
    }

    /**
     * Return Charge Approval counts
     * @return
     */
    public String chargeApprovalCount()
    {
        String chargeApprovalCountText = chargeApprovalCount.getText();
        String x = chargeApprovalCountText.split(" ")[0].trim();
        return x;
    }


    public void VerifyData(String Value,String amount)
    {
        amount = "$"+amount;
        ZoneId zone1 = ZoneId.of("UTC-6");
        LocalDate now1 = LocalDate.now(zone1);

        Calendar dateDays = getDateFromCurrentDate(0,0,0);
        System.out.println(convertCalenderToString(dateDays, prodDtFormat));
        explicitWait(8);
        String[] expectedColumnValues = {"1-104","John Redmond",now1.format(DateTimeFormatter.ofPattern(prodDtFormat)),
                "[Regional Property Manager]",Value, amount,"Current","Pending approval"};
        System.out.println("Size"+chargeApprovalValues.size());
        System.out.println("Size"+(expectedColumnValues.length-1));
        if (chargeApprovalValues.size()-2 == expectedColumnValues.length) {
            for (int i = 1; i < chargeApprovalValues.size()-2; i++) {
                ValidateContainsData("Validate the  Grid Values",getText(chargeApprovalValues.get(i)),(expectedColumnValues[i-1]));
            }
        }
    }

    public void selectUnitNumber(String text,String value)
    {
        waitForPageElement(basicSearchDropDown,"WAIT_FOR_ELEMENT_TO_BE_DISPLAYED","column header");
        click(basicSearchDropDown,"Click on the dropDown");
        explicitWait(4);
        List<WebElement> options = driver.findElements(By.xpath("(//app-charge-approvals//app-common-server-side-table//raul-select[@placeholder='Select an option'])[1]//raul-option//div/div"));

        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if(dropDownOption.contains(text))
            {
                click(options.get(i)," "+text+"");
                break;
            }
        }
        explicitWait(4);
        search.clear();
        explicitWait(3);
        sendKeys(search,value,"");
        explicitWait(5);
    }

    /**
     * this method is used to click OverFlow icon to the last 3 Dots
     */
    public void clickOverFlow() {
        explicitWait(5);
        moveToElement(overFlowIcon);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", overFlowIcon);
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

            String expectedColumns[] = {"Edit Charge", "Add Related Charge", "Approve Charge", "Waive Charge", "Reject Charge", "Print to PDF"};
            if (options.size() == expectedColumns.length) {
                for (int i = 0; i < options.size(); i++) {
                    ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
                }
        }
    }

    /**
     * This method is used to select the overflow icon options
     *
     * @param text-Edit Charge..
     */
    public void selectAction(String text) {
        for (int i = 0; i < icons.size(); i++) {
            String dropDownOption = icons.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(icons.get(i), "");
                break;
            }
        }
    }

    public void approveCharge(String text)
    {
        explicitWait(3);
        if(text !="Approved")
        {
            sendKeys(waiveText,text,"Entered the Comments");
        }
        else {
            sendKeys(commentsText, text, "Entered the Comments");
        }
        explicitWait(3);
        moveToElement(approveButton);
        try {
            click(approveButton, "Click on Approve Button");
        }
        catch(Exception e)
        {
            jsClick(approveButton, "Click on Approve Button");
        }
        explicitWait(12);
    }

    public void verifyStatusColumn(String text)
    {
        explicitWait(5);
        ValidateData("Validate the status column", text, chargeApprovalValues.get(8).getText());

    }

    public void PopulateAddRelatedCharge()
    {
        sendKeys(amountText,"120","entered the value");
        selectDropDown(transactionCodeDropDown,transactionCodeDropDownOptions,"DAMAGES");
        click(saveButton,"Click on Save Button");
        explicitWait(3);
    }

    /**
     * Populates the Add Related Charge form with a custom amount
     * and submits the charge.
     *
     * @param amt
     */
    public void PopulateAddRelatedChargeCustomAmt(String amt)
    {
        sendKeys(amountText,amt,"entered the value");
        selectDropDown(transactionCodeDropDown,transactionCodeDropDownOptions,"DAMAGES");
        click(saveButton,"Click on Save Button");
        explicitWait(3);
    }

    public void VerifyAddRelatedCharge()
    {
        explicitWait(5);
        ValidateContainsData("Validate the amount column", "$120.00", addRelatedCharge.get(6).getText());
        ValidateData("Validate the status column", "Pending approval", addRelatedCharge.get(8).getText());

    }


    public void BulkApprove()
    {
        explicitWait(2);
        WebElement checkAll = driver.findElement(By.xpath("(//table//thead//tr//th//raul-checkbox//input)[1]"));
        moveToElement(checkAll);
        jsClick(checkAll,"Click on CheckBox");
        explicitWait(5);
        moveToElement(blkApproveButton);
        jsClick(blkApproveButton,"Click on Approve Button");
    }

    /**
     * Selects all listed charge approvals and performs a bulk Waive action
     */
    public void BulkWaive()
    {
        explicitWait(2);
        WebElement checkAll = driver.findElement(By.xpath("(//table//thead//tr//th//raul-checkbox//input)[1]"));
        moveToElement(checkAll);
        jsClick(checkAll,"Click on CheckBox");
        explicitWait(5);
        moveToElement(blkWaiveButton);
        jsClick(blkWaiveButton,"Click on Waive Button");
    }
    /**
     * Verifies that the first three charge approvals are in Waived status
     */
    public void VerifyWaivedStatus()
    {
        explicitWait(3);
        List<WebElement> ele=driver.findElements(By.cssSelector("app-charge-approvals> div >app-common-server-side-table >div >div.r-w-full raul-simple-table table tr:nth-child(1) td"));
        List<WebElement> ele1=driver.findElements(By.cssSelector("app-charge-approvals> div >app-common-server-side-table >div >div.r-w-full raul-simple-table table tr:nth-child(2) td"));
        List<WebElement> ele2=driver.findElements(By.cssSelector("app-charge-approvals> div >app-common-server-side-table >div >div.r-w-full raul-simple-table table tr:nth-child(3) td"));

        ValidateData("Validate the status column", "Waived", ele.get(8).getText());
        ValidateData("Validate the status column", "Waived", ele1.get(8).getText());
        ValidateData("Validate the status column", "Waived", ele2.get(8).getText());

    }

    public void VerifyBulkApproveStatus()
    {
        explicitWait(3);
        List<WebElement> ele=driver.findElements(By.cssSelector("app-charge-approvals> div >app-common-server-side-table >div >div.r-w-full raul-simple-table table tr:nth-child(1) td"));
        List<WebElement> ele1=driver.findElements(By.cssSelector("app-charge-approvals> div >app-common-server-side-table >div >div.r-w-full raul-simple-table table tr:nth-child(2) td"));
        List<WebElement> ele2=driver.findElements(By.cssSelector("app-charge-approvals> div >app-common-server-side-table >div >div.r-w-full raul-simple-table table tr:nth-child(3) td"));

        ValidateData("Validate the status column", "Approved", ele.get(8).getText());
       // ValidateData("Validate the status column", "Approved", ele1.get(8).getText());
        //ValidateData("Validate the status column", "Approved", ele2.get(8).getText());

    }

    /**
     * Verifies that the first three charge approvals are in Rejected status
     */
    public void VerifyBulkRejectStatus()
    {
        explicitWait(3);
        List<WebElement> ele=driver.findElements(By.cssSelector("app-charge-approvals> div >app-common-server-side-table >div >div.r-w-full raul-simple-table table tr:nth-child(1) td"));
        List<WebElement> ele1=driver.findElements(By.cssSelector("app-charge-approvals> div >app-common-server-side-table >div >div.r-w-full raul-simple-table table tr:nth-child(2) td"));
        List<WebElement> ele2=driver.findElements(By.cssSelector("app-charge-approvals> div >app-common-server-side-table >div >div.r-w-full raul-simple-table table tr:nth-child(3) td"));

        ValidateData("Validate the status column", "Rejected", ele.get(8).getText());
        ValidateData("Validate the status column", "Rejected", ele1.get(8).getText());
        ValidateData("Validate the status column", "Rejected", ele2.get(8).getText());

    }

    /**
     * Selects all listed charge approvals and performs a bulk Reject action
     */
    public void BulkReject()
    {
        explicitWait(2);
        WebElement checkAll = driver.findElement(By.xpath("(//table//thead//tr//th//raul-checkbox//input)[1]"));
        moveToElement(checkAll);
        jsClick(checkAll,"Click on CheckBox");
        explicitWait(5);
        moveToElement(blkRejectButton);
        jsClick(blkRejectButton,"Click on Reject Button");
    }

    /**
     * Click on Filter Button
     */
    public void ClickFilter()
    {
        jsClick(advanceFilterButton,"Click on Filter Button");
    }

    /**
     * Click on Find Button
     */
    public void ClickFind()
    {
        jsClick(advanceFilterFindButton,"Click on Find Button");
    }


    /**
     * this method to retrieve the data present in the grid or not
     * @param colNo
     * @param actualValue
     */
    public void validateDynamicTable(String colNo, String actualValue) {
        List<WebElement> rowsCount = driver.findElements(By.cssSelector("app-charge-approvals > div > app-common-server-side-table > div > div.r-w-full > raul-simple-table > table > tbody > tr"));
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

            for (int i = 0; i < 1; i++) {
                explicitWait(5);
                System.out.println("Loop" + i);
                scrollToTopOfPage();
                explicitWait(5);
                List<WebElement> rows = driver.findElements(By.cssSelector("app-charge-approvals > div > app-common-server-side-table > div > div.r-w-full > raul-simple-table > table > tbody > tr td:nth-child(" + colNo + ")"));
                System.out.println("rows" + rows.size());
                for (int j = 0; j < rows.size(); j++) {
                    try {
                        ValidateContainsData("Validate the Grid Values", getText(rows.get(j)).toLowerCase(Locale.ROOT), actualValue);
                    } catch (Exception ex) {
                        ValidateContainsData("Validate the Grid Values", getText(rows.get(j)), actualValue);
                    }
                }
                rightArrow = driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@icon='arrow-right-v']"));
                moveToElement(rightArrow);
                jsClick(rightArrow, "");
                explicitWait(10);
            }
        }
    }
    /**
     * Select the Building
     */
    public void SelectBuilding(String building)
    {
        explicitWait(5);
        selectDropDown(advanceFilterBuildingDropDown,advanceFilterBuildingDropDownOptions,building);
        explicitWait(5);
    }

    /**
     * Select the unit
     */
    public void SelectUnit(String unit)
    {
        explicitWait(5);
        selectDropDown(advanceFilterUnitDropDown,advanceFilterUnitDropDownOptions,unit);
    }

    /**
     * Select the Status
     */
    public void SelectStatus(String status)
    {
        explicitWait(5);
        selectDropDown(advanceFilterStatusDropDown,advanceFilterStatusDropDownOptions,status);
    }

    /**
     * Enter the Amount
     */
    public void EnterAmount(String text)
    {
        explicitWait(5);
        sendKeys(advanceFilterAmountText,text,"enter the Amount");
    }

    /**
     * Enter the Amount
     */
    public void EnterRequestNumber(String text)
    {
        explicitWait(5);
        sendKeys(advanceFilterRequestNumberText,text,"enter the Amount");
    }
    public void selectSearchCriteria(String text)
    {
        explicitWait(5);
       selectDropDown(filterDropDown,filterDropDownOptions,text);
       explicitWait(10);
    }

    public void enterSearchText(String text)
    {
        explicitWait(5);
       sendKeys(searchText,text,"enter the text");

    }

    public void EditCharge()
    {
        sleep();
        moveToElement(chargeEditTxt);
        chargeEditTxt.clear();
        sendKeys(chargeEditTxt,"1","Enter the charge value");
        explicitWait(5);
        jsClick(editChargeSubmitBtn,"Click on Submit button");
        explicitWait(5);
    }

    public void purchaseDate(String dt1,String dt2)
    {
        scrollDown();
        moveToElement(createdDt);
     //sendKeys(createdDt,date+" - "+endDate,"2010-01-01");
          sendKeys(createdDt,dt1+" - "+dt2,"created date entered");
        keyBoardEvents("ENTER");

        explicitWait(5);


        ClickFind();

       /* explicitWait(5);
        WebElement ele=driver.findElement(By.xpath("//app-charge-approvals//raul-paging-bar//div//div[2]"));
        String assetsCount=ele.getText();
        int ch= assetsCount.indexOf("of");

        String count=assetsCount.substring(ch+2,assetsCount.length());
        return count;*/
    }

    public void clickFirstRecord()
    {
        explicitWait(2);
        click(assetNumberFirstRecord,"");
    }

    public String TextInGeneral(String text)
    {
        explicitWait(3);
        String value= driver.findElement(By.xpath("(//app-charge-approval-general//raul-list-item//raul-list-item-title[text()='"+text+"']/..//raul-list-item-subtitle)[1]")).getText();
        return value;
    }

    /**
     * Verify Resident Info for an Apartment type SR
     * @param value
     */
    public void verifyResidentInfo(String value) {
        ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1);
        Calendar dateDays = getDateFromCurrentDate(0,0,0);
        System.out.println(convertCalenderToString(dateDays, dtFormat));
        explicitWait(8);
        String[] expectedColumnValues = {now1.format(DateTimeFormatter.ofPattern(dtFormat)),
                "[SUPERUSER]",value, "$110.00","Current","Pending approval"};
        System.out.println("Size"+chargeApprovalValues.size());
        System.out.println("Size"+(expectedColumnValues.length-1));
        if (chargeApprovalValues.size()-2 == expectedColumnValues.length) {
            for (int i = 3; i < chargeApprovalValues.size()-2; i++) {
                ValidateContainsData("Validate the  Grid Values",getText(chargeApprovalValues.get(i)),(expectedColumnValues[i-1]));
            }
        }
        String[] arr = {"1-01","1-02","1-03","Katie Jones","Lindsey Towns","Matt Dubois"};
        List al = Arrays.asList(arr);
        String loc = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[2]//div")).getText();
        ValidateContainsData("Validate Location","true", String.valueOf(al.contains(loc)));
        String resident = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[3]//div")).getText();
        ValidateContainsData("Validate Resident","true", String.valueOf(al.contains(resident)));
        explicitWait(2);
    }

    public void VerifyDataProd(String Value,String amount,String building,String unit)
    {
        ZoneId zone1 = ZoneId.of("UTC-6");
        LocalDate now1 = LocalDate.now(zone1);

        Calendar dateDays = getDateFromCurrentDate(0,0,0);
        System.out.println(convertCalenderToString(dateDays, prodDtFormat));
        explicitWait(8);
        String[] expectedColumnValues = {building,unit,now1.format(DateTimeFormatter.ofPattern(prodDtFormat)),
                "[Regional Property Manager]",Value, amount,"Current","Pending approval"};
        System.out.println("Size"+chargeApprovalValues.size());
        System.out.println("Size"+(expectedColumnValues.length-1));
        if (chargeApprovalValues.size()-2 == expectedColumnValues.length) {
            for (int i = 1; i < chargeApprovalValues.size()-2; i++) {
                ValidateContainsData("Validate the  Grid Values",getText(chargeApprovalValues.get(i)),(expectedColumnValues[i-1]));
            }
        }
    }

    public void VerifyData_Prod(String Value,String amount,String building,String unit,String resident)
    {
        ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1);

        Calendar dateDays = getDateFromCurrentDate(0,0,0);
        System.out.println(convertCalenderToString(dateDays, prodDtFormat));
        explicitWait(8);
        String[] expectedColumnValues = {building+"-"+unit,resident,now1.format(DateTimeFormatter.ofPattern(prodDtFormat)),
                "[Regional Property Manager]",Value, amount,"Current","Pending approval"};
        System.out.println("Size"+chargeApprovalValues.size());
        System.out.println("Size"+(expectedColumnValues.length-1));
        if (chargeApprovalValues.size()-2 == expectedColumnValues.length) {
            for (int i = 1; i < chargeApprovalValues.size()-2; i++) {
                ValidateContainsData("Validate the  Grid Values",getText(chargeApprovalValues.get(i)),(expectedColumnValues[i-1]));
            }
        }
    }

    public String EditChargeTransaction()
    {
        sleep();
        moveToElement(transactionCodeButton);
        explicitWait(3);
       String value =selectFirstDropDownValue(transactionCodeButton,transactionCodeOptions,transactionCodeOptions.get(0).getText(),1);
        /*jsClick(editChargeSubmitBtn,"Click on Submit button");
        explicitWait(5);*/
        return value;
    }

    public int getRowColNumber(String name, String status, String comments) {
        explicitWait(5);
        int i, j;
        int rowCount = driver.findElements(By.xpath("//app-charge-approval-history//app-common-client-side-table//raul-simple-table//table//tr")).size();
        int colCount = driver.findElements(By.xpath("//app-charge-approval-history//app-common-client-side-table//raul-simple-table//thead//th")).size();
        System.out.println("row"+rowCount);
        System.out.println("col"+colCount);
        boolean flag = false;
        for (i = 1; i < rowCount; i++) {
            for (j = 1; j <= colCount; j++) {
//                String actValue = driver.findElement(By.cssSelector("app-service-request-activity app-common-client-side-table table tbody tr:nth-child(" + (i) + ") td:nth-child(" + j + ")")).getText();

                String actValue = driver.findElement(By.xpath("//app-charge-approval-history//app-common-client-side-table//table//tbody//tr["+i+"] //td["+j+"]")).getText();
                System.out.println("log"+actValue+i+j);
                if (name.equals(actValue)) {
                    flag = true;
                    System.out.println(i + " :" + j);
                    break;
                }
            }
        }

        Calendar dateDays = getDateFromCurrentDate(0, 0, 0);
        System.out.println(convertCalenderToString(dateDays, dtFormat));
        List<WebElement> records = driver.findElements(By.cssSelector("app-charge-approval-history app-common-client-side-table table tr:nth-child(" + (i - 2) + ") td"));
        explicitWait(2);
        String expectedColumnValues[] = {getUSDateToday(dtFormat),status, userName, name, userName, comments};
        System.out.println("Size"+records.size());
        System.out.println("expected"+expectedColumnValues.length);
        if (records.size() == expectedColumnValues.length) {
            for (int x = 1; x < records.size(); x++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(records.get(x)).trim(), (expectedColumnValues[x]));
            }
        }
        return i;
    }

    /**
     * verifies whether an updated approval history entry is present in the table.
     * It checks each row for matching status, role, user, and amount details.
     *
     * @param expectedRole
     * @param expectedUser
     * @param expectedAmount
     * @return
     */
    public boolean verifyUpdatedApprovalHistoryEntry(String expectedRole,String expectedUser,String expectedAmount) {

        List<WebElement> rows = driver.findElements(
                By.xpath("//app-common-client-side-table//raul-simple-table/table/tbody/tr"));

        for (WebElement row : rows) {

            String date = row.findElement(By.xpath("./td[1]")).getText().trim();
            String status = row.findElement(By.xpath("./td[2]")).getText().trim();
            String assignedTo = row.findElement(By.xpath("./td[3]")).getText().trim();
            String action = row.findElement(By.xpath("./td[4]")).getText().trim();
            String user = row.findElement(By.xpath("./td[5]")).getText().trim();
            String comments = row.findElement(By.xpath("./td[6]")).getText().trim();

            if (!date.isEmpty()
                    && status.contains("Pending approval")
                    && assignedTo.contains(expectedRole)
                    && action.contains("Updated")
                    && user.contains(expectedUser)
                    && comments.contains(expectedAmount)) {

                return true;
            }
        }

        return false;
    }

    public void clickApprovedOverFlow() {
       // app-raul-action button raul-icon i
        explicitWait(5);
        moveToElement(overFlowIcon);
        overFlowIcon.click();
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

        String expectedColumns[] = {"Print to PDF"};
        if (options.size() == expectedColumns.length) {
            for (int i = 0; i < options.size(); i++) {
                ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
            }
        }
    }

    public void clickChDetailsApprovedOverFlow() {

        explicitWait(5);
        WebElement ele=driver.findElement(By.cssSelector("app-raul-action button raul-icon i"));
        moveToElement(ele);
        ele.click();
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

        String expectedColumns[] = {"Print to PDF"};
        if (options.size() == expectedColumns.length) {
            for (int i = 0; i < options.size(); i++) {
                ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
            }
        }
    }

    public void setAddRelatedCharge()
    {
        transactionAddChargeTxt.clear();
        sendKeys(transactionAddChargeTxt,"110.00","entered the value");
        selectFirstDropDownValue(transactionCodeAddChargeButton,transactionCodeAddChargeOptions,transactionCodeAddChargeOptions.get(0).getText(),1);
        explicitWait(3);
        jsClick(addChrgSaveBtn,"Click on Save Button");
        explicitWait(2);
    }

    /*this method is used to get the first row Charge approval values*/

    public List<String> getAllChargeApprovalsNumbers() {
        List<String> caTextList = new ArrayList<>();
        for (WebElement row : chargeApprovalTableRows) {
            WebElement firstColCell = row.findElement(By.cssSelector("td:nth-of-type(6)"));
            caTextList.add(firstColCell.getText().trim());
        }
        return caTextList;
    }

    /*this method is used to Validate the Charge Approval Title Count,  Default Page size value, current Page number and
    the collecting the request numbers and returning the values */

    public Map<String, Object> validateChargeApprovalsPage() {

        String chargeApprovalTotalTitleCount = chargeApprovalsCount.getText().trim();
        String totalTitleCount = chargeApprovalTotalTitleCount.replaceAll("\\D+", "");

        List<String> caNumbers = getAllChargeApprovalsNumbers();
        System.out.println("Charge Approval Numbers: " + caNumbers);
        ValidateContainsData("Default caNumbers are ", "10", String.valueOf(caNumbers.size()));

        validateDefaultPageSize(pageSizeDropdown);
        validateCurrentPageNumber(chargeApprovalTableNxtEntryPagingInput);

        Map<String, Object> result = new HashMap<>();
        result.put("totalTitleCount", totalTitleCount);
        result.put("caNumbers", caNumbers);

        return result;
    }

    /*  this method is used to get the First Row First column text from the Charge Approval Page*/

    public String getFirstRowFirstColumnText() {

        WebElement firstRow = chargeApprovalTableRows.get(0);
        WebElement firstColCell = firstRow.findElement(By.cssSelector("td:nth-of-type(6)"));
        return firstColCell.getText().trim();
    }

    /*this method is used to sort the columns in the Charge Approval Page using Index*/

    public void clickSortButtonByIndex(int sortingIndex){

        int zeroBasedIndex = sortingIndex - 1;
        int columnIndex = zeroBasedIndex / 2;
        WebElement sortButton = caPageAscenAndDesecenBtns.get(zeroBasedIndex);
        WebElement header = caPageTableRows.get(columnIndex);
        WebElement directionElement = caPageAscenAndDesecenBtnsDirection.get(columnIndex);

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

    /**
     * This method returns all charge approval IDs from the first page according to the number of entries.
     * @return
     */
    public List<Integer> getApprovalIdNumbers() {
        List<Integer> chargeApprovalIds = chargeApprovalNumbers.stream()
                .map(ele -> ele.getText())
                .map(ele -> ele.replace("*", "").trim())
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        return chargeApprovalIds;
    }

    /**
     * This method verifies whether all elements in the list are sorted either in ascending or descending order.
     * @param list
     * @param sortType
     * @return
     * @param <s>
     */
    public <s extends Comparable<? super s>> boolean isSorted(List<s> list, String sortType) {

        for (int i = 1; i < list.size(); i++) {
            if (sortType.equalsIgnoreCase("ascending")) {
                if (list.get(i - 1).compareTo(list.get(i)) > 0) {
                    return false;
                }
            }
            else if (sortType.equalsIgnoreCase("descending")) {
                if (list.get(i - 1).compareTo(list.get(i)) < 0) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * This method is to click on the Request Number link.
     */
    public void clickRequestNumber(){
        click(apprvlNumber,"clicking on the Request number");
        explicitWait(5);
    }

    /**
     * This method clicks on the inspection number id in breadcrumb of inspection detail page in CA page.
     */
    public void clickInsNmbrInBrdCrmb(){
        click(breadCrmbInsNum,"clicking on the INS number in breadcrumb in approval details page");
        explicitWait(3);
    }

    /**
     * Clicks the first row that has a Pending Approval
     * stores the approval number from the first column,
     * and returns the stored approval number.
     *
     * @return
     */
    public String clickFirstPendingApprovalAndStoreNumber() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement row = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//app-show-related-charge//table//tr[.//a[normalize-space()='Edit']]")));

        String approvalNumber = row.findElement(By.xpath("./td[1]")).getText().trim();

        row.findElement(By.xpath(".//a[normalize-space()='Edit']")).click();

        return approvalNumber;
    }

    /**
     * Retrieves all non-empty values from a specified column in the related charges table.
     *
     * @param columnIndex
     * @return
     */
    public List<String> getColumnData(int columnIndex) {

        List<String> values = new ArrayList<>();

        for (WebElement row : relatedChargeRows) {

            List<WebElement> cells = row.findElements(By.tagName("td"));

            if (cells.size() > columnIndex) {
                String text = cells.get(columnIndex).getText().trim();

                if (!text.equalsIgnoreCase("Edit") && !text.isEmpty()) {
                    values.add(text);
                }
            }
        }
        return values;
    }

    /**
     * Retrieves approval numbers from the first column
     *
     * @return
     */
    public List<Integer> getApprovalNumbers() {

        List<Integer> numbers = new ArrayList<>();

        for (String value : getColumnData(0)) {
            numbers.add(Integer.parseInt(value));
        }
        return numbers;
    }

    /**
     * Retrieves created dates from the second column
     *
     * @return
     */
    public List<LocalDate> getCreatedDates() {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(prodDtFormat);
        List<LocalDate> dates = new ArrayList<>();

        for (String value : getColumnData(1)) {
            dates.add(LocalDate.parse(value, formatter));
        }
        return dates;
    }

    /**
     * Retrieves amount values from the Amount column.
     * @return
     */
    public List<Double> getAmounts() {

        List<Double> amounts = new ArrayList<>();

        for (String value : getColumnData(4)) {
            value = value.replace("$", "").replace(",", "");
            amounts.add(Double.parseDouble(value));
        }
        return amounts;
    }

    /**
     * Adds multiple related charges by repeating the Add Related Charge action.
     *
     * @param num
     */
    public void addMultipleRelatedCharges(int num){
        for(int i=0;i<num;i++){
            clickOverFlow();
            explicitWait(5);
            selectAction("Add Related Charge");
            PopulateAddRelatedCharge();
        }
    }

    /**
     * This method verifies whether a specific action option is present in the UI.
     *
     * @param text
     */
    public void verifyActionOptionExists(String text) {

        boolean found = false;

        for (WebElement option : icons) {
            if (option.getText().contains(text)) {
                found = true;
                break;
            }
        }

        Assert.assertTrue(found, text + " option is not displayed.");
    }

    /**
     * Verifies that a related charge exists in the table
     * with the specified amount and status.
     *
     * @param expectedAmount
     * @param expectedStatus
     */
    public void verifyRelatedChargeCreated(String expectedAmount,String expectedStatus) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfAllElements(realtedChargesAllRows));

        boolean found = false;

        for (WebElement row : realtedChargesAllRows) {

            String amount = row.findElement(By.xpath("./td[5]")).getText().trim();
            String status = row.findElement(By.xpath("./td[6]")).getText().trim();

            if (amount.equals(expectedAmount) && status.equals(expectedStatus)) {
                found = true;
                break;
            }
        }

        Assert.assertTrue(found, "Related charge with amount " + expectedAmount + " and status "+ expectedStatus +" not found.");
    }
}
