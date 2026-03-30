package com.rp.facilities.pages;

import com.rp.automation.framework.reports.AtuReports;
import com.rp.facilities.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.testng.asserts.SoftAssert;

import java.text.ParseException;
import java.util.List;

public class DashBoardPage extends BasePage {
    SoftAssert softAssert = new SoftAssert();
    String dashBoardName = null;
    String KPI = null;


    @FindBy(xpath = "(//app-page-header//raul-icon[@kind='icon']//i)[2]/../../../..//button")
    public WebElement newDashBoardButton;

    @FindBy(xpath = "(//app-page-header//raul-icon[@kind='icon']//i)[1]/../.././../..//button")
    public WebElement dashBoardEditIcon;

    @FindBy(xpath = "//app-page-header//raul-select[@placeholder='Select an option']//button")
    public WebElement dashBoardDropDown;

    @FindBy(xpath = "//app-page-header//raul-select[@placeholder='Select an option']//raul-option//div/div")
    public List<WebElement> dashBoardDropDownOptions;

    @FindBy(xpath = "//raul-aside-body//label[contains(text(),'Save this view as *')]/..//input")
    public WebElement dashBoardNameTxt;

    @FindBy(xpath = "//*[text()='Tasks Counts']/..//input")
    public WebElement taskCountsChk;

    @FindBy(xpath = "//*[text()='Make default view']/..//input")
    public WebElement makeDefaultViewCheckbox;

    @FindBy(xpath = "//*[text()='KPIs']/..//input")
    public WebElement kpiChk;

    @FindBy(xpath = "(//*[text()='View task completions by hour spent'])/../..//input")
    public WebElement completionTimesChk;

    @FindBy(xpath = "//*[text()='Service Request']")
    public WebElement serviceRequestLbl;

    @FindBy(xpath = "//*[text()='Charts & Graphs']")
    public WebElement appUsageLbl;

    @FindBy(xpath = "//raul-aside//span[text()=' Save ']/../..//button")
    public WebElement saveButton;

    @FindBy(xpath = "//raul-aside//span[text()=' Delete ']/../..//button")
    public WebElement deleteButton;

    @FindBy(xpath = "//raul-modal-footer//span[text()='Delete']/../..//button")
    public WebElement dltBtn;

    @FindBy(xpath = "//raul-modal-body//div[@class='r-modal-body']//p")
    public WebElement msg;

    @FindBy(xpath = "//app-dashboard//raul-aside//span[text()=' Cancel ']/../..//button")
    public WebElement cancelButton;

    @FindBy(css = "raul-snackbar div.r-snackbar__heading span")
    public WebElement toastMessageContent;

    @FindBy(xpath = "//app-raul-action //button[@id='button-action']")
    public WebElement dropdownToggle;

    @FindBy(xpath = "//button[@class='dropdown-item']")
    public WebElement makeDashboardDefaultPage;

    @FindBy(xpath = "//raul-container-title[text()='Charge Approvals']/parent::div/parent::div/parent::raul-container-header/parent::div")
    public WebElement chargeApprovalWidget;

    @FindBy(xpath = "//raul-container-title[text()='Charge Approvals']/parent::div/parent::div/parent::raul-container-header/parent::div //li[1]")
    public WebElement chargeApprovalOneWeekOrLess;

    @FindBy(xpath = "//raul-container-title[text()='Charge Approvals']/parent::div/parent::div/parent::raul-container-header/parent::div //li[2]")
    public WebElement chargeApprovalOneToFourWeeks;
    @FindBy(xpath = "//raul-container-title[text()='Charge Approvals']/parent::div/parent::div/parent::raul-container-header/parent::div //li[3]")
    public WebElement chargeApprovalFourPlusWeeks;
    @FindBy(xpath = "//raul-container-title[text()='Charge Approvals']/parent::div/parent::div/parent::raul-container-header/parent::div //li[1]/span")
    public WebElement chargeApprovalOneWeekOrLessCount;

    @FindBy(xpath = "//raul-container-title[text()='Charge Approvals']/parent::div/parent::div/parent::raul-container-header/parent::div //li[2]/span")
    public WebElement chargeApprovalOneToFourWeeksCount;
    @FindBy(xpath = "//raul-container-title[text()='Charge Approvals']/parent::div/parent::div/parent::raul-container-header/parent::div //li[3]/span")
    public WebElement chargeApprovalFourPlusWeeksCount;
    @FindBy(xpath ="//raul-aside-body/raul-list[6]//raul-list-item //input[@type='checkbox']")
    public WebElement srCompletedByPriorityCheckbox;

    @FindBy(xpath = "//raul-container-title[text()='SRs Completed by Priority']/parent::div/parent::div/parent::raul-container-header/parent::div")
    public WebElement srCompletedByPriorityWidget;

    @FindBy(xpath = "//div[@id='column-comparison-chart-6'] //*[local-name()='svg'] //*[name()='g' and @class='highcharts-series-group'] //*[name()='path']")
    public List<WebElement> priorityPie;
    @FindBy(xpath = "//raul-container-title[text()='Inspections']/parent::div/parent::div/parent::raul-container-header/parent::div")
    public WebElement inspectionKpiWidget;

    @FindBy(xpath = "//raul-container-title[text()='Inspections']/parent::div/parent::div/parent::raul-container-header/parent::div //li[1]")
    public WebElement dueUntilTodayInspection;

    @FindBy(xpath = "//raul-container-title[text()='Inspections']/parent::div/parent::div/parent::raul-container-header/parent::div //li[2]")
    public WebElement completedInspection;
    @FindBy(xpath = "//raul-container-title[text()='Inspections']/parent::div/parent::div/parent::raul-container-header/parent::div //li[3]")
    public WebElement inProgressInspection;
    @FindBy(xpath = "//raul-container-title[text()='Inspections']/parent::div/parent::div/parent::raul-container-header/parent::div //li[4]")
    public WebElement overdueInspection;
    @FindBy(xpath = "//raul-container-title[text()='Inspections']/parent::div/parent::div/parent::raul-container-header/parent::div //li[1]/span")
    public WebElement dueUntilTodayInspectionCount;
    @FindBy(xpath = "//raul-container-title[text()='Inspections']/parent::div/parent::div/parent::raul-container-header/parent::div //li[2]/span")
    public WebElement completedInspectionCount;
    @FindBy(xpath = "//raul-container-title[text()='Inspections']/parent::div/parent::div/parent::raul-container-header/parent::div //li[3]/span")
    public WebElement inProgressInspectionCount;
    @FindBy(xpath = "//raul-container-title[text()='Inspections']/parent::div/parent::div/parent::raul-container-header/parent::div //li[4]/span")
    public WebElement overdueInspectionCount;

    @FindBy(xpath = "(//div[@id='column-comparison-chart-6'] //*[name()='path'][@class='highcharts-point highcharts-color-4'])[1]")
    public WebElement lowPriority;

    @FindBy(xpath = "//*[@class='highcharts-label highcharts-tooltip highcharts-color-2'] //*[name()='tspan'][contains(text(),'%')]")
    public WebElement tooltipBoxHigh;
    @FindBy(xpath = "//*[@class='highcharts-label highcharts-tooltip highcharts-color-3'] //*[name()='tspan'][contains(text(),'%')]")
    public WebElement tooltipBoxMedium;
    @FindBy(xpath = "//*[@class='highcharts-label highcharts-tooltip highcharts-color-4'] //*[name()='tspan'][contains(text(),'%')]")
    public WebElement tooltipBoxLow;

    @FindBy(xpath = "(//div[@id='column-comparison-chart-7'] //*[local-name() ='svg'] //*[name()='g' and @class ='highcharts-series highcharts-series-1 highcharts-column-series highcharts-tracker'] //*[name()='rect'])")
    public List<WebElement> makeReadyOnTimeBar;

    @FindBy(xpath = "(//div[@id='column-comparison-chart-7'] //*[local-name() ='svg'] //*[name()='g' and @class ='highcharts-series highcharts-series-0 highcharts-column-series highcharts-tracker'] //*[name()='rect'])")
    public List<WebElement> makeReadyOverDueBar;

    @FindBy(xpath = "//div[@id='column-comparison-chart-7'] //*[@class='highcharts-label highcharts-tooltip highcharts-color-undefined'] //*[name()='tspan'][1]")
    public WebElement makeReadyTooltip;

    @FindBy(xpath = "//raul-container-title[text()='SLA Compliance']/parent::div/parent::div/parent::raul-container-header/parent::div")
    public WebElement moveToSlaComplianceWidget;

    @FindBy(xpath = "(//raul-container-title[text()='SLA Compliance']/parent::div/parent::div/parent::raul-container-header/parent::div //h3)[1]")
    public WebElement mobileCompletedOnTimeSlaCompliance;

    @FindBy(xpath = "(//raul-container-title[text()='SLA Compliance']/parent::div/parent::div/parent::raul-container-header/parent::div //h3)[2]")
    public WebElement desktopCompletedOnTimeSlaCompliance;
    @FindBy(xpath = "//*[contains(text(),'Expiring Asset Warranties')]/../..//h1")
    public WebElement assetCountTxt;

    @FindBy(xpath = "//*[contains(text(),'Expiring Asset Warranties')]/../.././..//raul-select//button")
    public WebElement assetDropDown;

    @FindBy(xpath = "//*[contains(text(),'Expiring Asset Warranties')]/../.././..//raul-select//raul-option//div/div")
    public List<WebElement> assetDropDownOptions;

    @FindBy(xpath = "//app-widget-library//raul-aside//span[text()=' Cancel ']/../..//button")
    public WebElement cancelWidgetButton;



    public String verifyDashboardTitle() {
        String dashboardPageTitle = driver.getTitle();
        return dashboardPageTitle;
    }

    /**
     * To Set Dashboard Default template
     */
    public void makeDashboardDefaultPage() {
        waitForPageElement(dropdownToggle, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for drop down toggle to appear");
        moveToElement(dropdownToggle);
        click(dropdownToggle, "Clicked");
        explicitWait(3);
        moveToElement(makeDashboardDefaultPage);
        explicitWait(2);
        jsClick(makeDashboardDefaultPage, "Clicked");
        //explicitWait(3);
    }

    /**
     * Validate Dashboard page set default
     */
    public void validateDefaultPage() {
        String expectedPageTitle = "RealPage - Dashboard";
        ValidateData("Validate Dashboard Title", expectedPageTitle, verifyDashboardTitle());
    }

    /**
     * Verify if custom dashboard present. If not present create a new Custom dashboard.
     */
    public void isCustomDashboardPresent() {

        if (!(dashBoardDropDownOptions.size() > 1)) {
            explicitWait(3);
            jsClick(newDashBoardButton, "Click on DashBoard icon");
            // waitForPageElement(dashBoardNameTxt,"WAIT_FOR_ELEMENT_TO_BE_DISPLAYED","dashBoardName is displayed");
            dashBoardName = "Auto" + generateRandomCharsNumbers();
            sendKeys(dashBoardNameTxt, dashBoardName, "enter the dashboard name");
            keyBoardEvents("TAB");
            jsClick(taskCountsChk, "Click on Tasks Count");
            explicitWait(3);
            moveToElement(appUsageLbl);
            jsClick(completionTimesChk, "Click on Completion times checkbox");
            moveToElement(saveButton);
            click(saveButton, "Click on Save button in aside Page");
        }
    }

    /**
     * Set Dashboard default template
     */

    public void setDashBoardDefault() {
        if (!(dashBoardDropDown.getText().equals("Dashboard default"))) {
            dashBoardDropDown.click();
            explicitWait(5);
            for (WebElement option : dashBoardDropDownOptions) {
                if (option.getText().equals("Dashboard default")) {
                    option.click();
                    dashBoardEditIcon.click();
                    explicitWait(5);
                    jsClick(makeDefaultViewCheckbox, "Make Default View checkbox");
                    saveButton.click();
                    explicitWait(3);
                    break;
                }
            }
        }
    }

    /**
     * Set Custom dashboard template as default view
     */
    public void setCustomDashboardView() {
        if (dashBoardDropDown.getText().equals("Dashboard default")) {
            dashBoardDropDown.click();
            explicitWait(5);
            for (WebElement customDashboardElement : dashBoardDropDownOptions) {
                if (!(customDashboardElement.getText().matches("Dashboard default"))) {
                    customDashboardElement.click();
                    break;
                }
            }
            explicitWait(5);
            dashBoardEditIcon.click();
            explicitWait(5);
            jsClick(makeDefaultViewCheckbox, "clicked");
            saveButton.click();
        }
    }

    /**
     * Validate Custom Dashboard is set default
     */
    public void validateCustomDashboardSelected() {
        String dbTextBeforeSplit = dashBoardDropDown.getText();
        String actualDashboardText = dbTextBeforeSplit.split("o")[0].toUpperCase();
        ValidateData("Custom Dashboard selected", "AUT", actualDashboardText);
    }

    /**
     * Validate Default dashboard selected
     */
    public void validateDefaultDashBoardSelected() {
        String dashboardText = dashBoardDropDown.getText();
        if (!(dashboardText.equalsIgnoreCase("Dashboard default"))) {
            ValidateData("Default Dashboard is not Selected", "false", "false");
        } else {
            ValidateData("Default Dashboard is Selected", "Dashboard default", dashboardText);
        }
    }


    /**
     * Check if Priority Widget is Displayed in Dashboard page. Enable if not displayed.
     */

    public void srCompletedByPriorityWidgetIsDisplayed() {
        explicitWait(4);
        moveToElement(dashBoardDropDown);
        if (!(dashBoardDropDown.getText().equals("Dashboard default"))) {
            moveToElement(dashBoardEditIcon);
            click(dashBoardEditIcon, "Click on Pencil Icon");
            explicitWait(3);
            scrollToBottomOfPage();
            explicitWait(3);
            moveToElement(srCompletedByPriorityCheckbox);

            if (!(srCompletedByPriorityCheckbox.isSelected())) {
                explicitWait(3);
                jsClick(srCompletedByPriorityCheckbox, "Service Request Completed By Priority Checkbox is clicked");
                moveToElement(saveButton);
                saveButton.click();
                explicitWait(5);
            } else {
                moveToElement(cancelWidgetButton);
                cancelWidgetButton.click();
                explicitWait(5);
            }

        }
    }

    /**
     * Verify Inspection KPI Widget is Displayed. Enable if not Displayed.
     */
    public void verifyInspectionKpiWidgetIsDisplayed() {
        explicitWait(4);
        moveToElement(dashBoardDropDown);
        if (!(dashBoardDropDown.getText().equals("Dashboard default"))) {
            moveToElement(dashBoardEditIcon);
            click(dashBoardEditIcon, "Click on Pencil Icon");
            explicitWait(3);
            scrollDown();
            moveToElement(kpiChk);
            explicitWait(3);
            if (!(kpiChk.isSelected())) {
                explicitWait(3);
                jsClick(kpiChk, "Click on KPI's checkbox");
                explicitWait(3);
                moveToElement(saveButton);
                saveButton.click();
                explicitWait(5);
            } else {
                scrollToBottomOfPage();
                moveToElement(cancelButton);
                cancelButton.click();
                explicitWait(5);
            }
        }
        waitForPageElement(inspectionKpiWidget, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "Wait for Inspect KPI Dashboard");
    }

    /**
     * Move to KPI Widget based on status
     * @param status
     * @return
     */

    public String moveToInspectionKpiWidget(String status) {

        moveToElement(inspectionKpiWidget);

        if (status.equalsIgnoreCase("Due Today Until This Month")) {
            moveToElement(dueUntilTodayInspection);
            explicitWait(3);
            String count = dueUntilTodayInspectionCount.getText();
            dueUntilTodayInspection.click();
            explicitWait(5);
            return count;
        }
        if (status.equalsIgnoreCase("Completed")) {
            moveToElement(completedInspection);
            explicitWait(3);
            String count = completedInspectionCount.getText();
            completedInspection.click();
            explicitWait(5);
            return count;
        }
        if (status.equalsIgnoreCase("In Progress")) {
            moveToElement(inProgressInspection);
            explicitWait(3);
            String count = inProgressInspectionCount.getText();
            inProgressInspection.click();
            explicitWait(5);
            return count;
        }
        if (status.equalsIgnoreCase("Overdue")) {
            moveToElement(overdueInspection);
            explicitWait(3);
            String count = overdueInspectionCount.getText();
            overdueInspection.click();
            explicitWait(5);
            return count;
        }
        return null;
    }

    /**
     * Validate Inspection KPI count from widget and in Inspection Active tab
     * @param value1
     * @param value2
     */
    public void verifyInspectionCounts(String value1, String value2) {

        ValidateData("Verify Inspection KPI Count in Inspection Active Tab", value1, value2);
    }

    public void verifyChargeApprovalCounts(String value1, String value2) {
        ValidateData("Verify Charge Approval KPI Count in Charge Approval Page", value1, value2);
    }

    public void verifyMakeReadySrCompletedCount(String value1, String value2) {
        ValidateData(" SR completed requests on Time matches the count of completed requests from the SLA Compliance widget ", value1, value2);
    }


    public String moveToChargeApprovalWidget(String status) {
        moveToElement(chargeApprovalWidget);
        if (status.equalsIgnoreCase("1 week or less")) {
            moveToElement(chargeApprovalOneWeekOrLess);
            explicitWait(3);
            String count = chargeApprovalOneWeekOrLessCount.getText();
            chargeApprovalOneWeekOrLess.click();
            explicitWait(5);
            return count;
        }
        if (status.equalsIgnoreCase("1-4 weeks")) {
            moveToElement(chargeApprovalOneToFourWeeks);
            explicitWait(3);
            String count = chargeApprovalOneToFourWeeksCount.getText();
            chargeApprovalOneToFourWeeks.click();
            explicitWait(5);
            return count;
        }
        if (status.equalsIgnoreCase("4+ weeks")) {
            moveToElement(chargeApprovalFourPlusWeeks);
            explicitWait(3);
            String count = chargeApprovalFourPlusWeeksCount.getText();
            chargeApprovalFourPlusWeeks.click();
            explicitWait(5);
            return count;
        }
        return null;
    }



    /**
     * Move to SR Completed by Priority Widget with Priority value high
     * @return
     */
    public String moveToSrCompletedHigh() {
        explicitWait(3);
        // scrollToElement(srCompletedByPriorityWidget);
        moveToElement(srCompletedByPriorityWidget);
        boolean flag = false;
        String tooltipHighPriorityText = null;
        for (WebElement ele : priorityPie) {
            Actions a = new Actions(driver);
            a.moveToElement(ele).perform();
            explicitWait(2);
            if (ele.getAttribute("class").contains("highcharts-point highcharts-color-2")) {
                waitForPageElement(tooltipBoxHigh, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");
                tooltipHighPriorityText = tooltipBoxHigh.getText();
                System.out.println("test"+tooltipHighPriorityText);
                a.click(ele).perform();
                explicitWait(5);
                flag = true;
                break;
            }
        }
        if (!flag) {
            return null;
        }
        return tooltipHighPriorityText;
    }

    /**
     * Move to SR Completed by Priority Widget with Priority value Medium
     * @return
     */
    public String moveToSrCompletedMedium() {
        explicitWait(10);
        scrollToElement(srCompletedByPriorityWidget);
        moveToElement(srCompletedByPriorityWidget);
        explicitWait(4);
        boolean flag = false;
        String tooltipMediumPriorityText = null;

        for (WebElement ele : priorityPie) {
            Actions a = new Actions(driver);
            a.moveToElement(ele).perform();
            System.out.println(ele.getDomAttribute("class"));
            explicitWait(5);
            if (ele.getDomAttribute("class").contains("highcharts-point highcharts-color-3")) {
                explicitWait(5);
                moveToElement(ele);
                mouseHover(ele);
                explicitWait(4);

                tooltipMediumPriorityText = tooltipBoxMedium.getText();
              /*  waitForPageElement(tooltipBoxMedium, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait fortool tip");
               moveToElement(tooltipBoxMedium);
                explicitWait(4);*/
                //  tooltipMediumPriorityText = tooltipBoxMedium.getText();
                a.click(ele).perform();
                explicitWait(5);
                flag = true;
                break;
            }
        }
        if (!flag) {
            return null;
        }
        return tooltipMediumPriorityText;
    }

    /**
     * Move to SR Completed by Priority Widget with Priority value Low
     * @return
     */
    public String moveToSrCompletedLow() {
        String tooltipLowPriorityText = null;
        scrollToElement(srCompletedByPriorityWidget);
        moveToElement(srCompletedByPriorityWidget);
        boolean flag = false;
        for (WebElement ele : priorityPie) {
            Actions a = new Actions(driver);
            a.moveToElement(ele).perform();
            explicitWait(2);
            if (ele.getAttribute("class").contains("highcharts-point highcharts-color-4")) {
                waitForPageElement(tooltipBoxLow, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");
                tooltipLowPriorityText = tooltipBoxLow.getText();
                a.click(ele).perform();
                explicitWait(5);
                flag = true;
                break;
            }

        }
        if (!flag) {
            return null;
        }
        return tooltipLowPriorityText;
    }

    /**
     * move to SLA Compliance Widget
     * @return
     */

    public String moveToSlaComplianceWidget() {

        scrollToElement(moveToSlaComplianceWidget);
        moveToElement(moveToSlaComplianceWidget);
        String x = mobileCompletedOnTimeSlaCompliance.getText();
        String y = desktopCompletedOnTimeSlaCompliance.getText();
        return y;
    }
    /**
     * Verify Desktop Percentage Increase in SLA Compliance for on time SR complete
     * @param previousPercentage
     * @return
     */

    public int verifyIncreaseInDesktopPercentage(String previousPercentage) {

        String x = previousPercentage.split("%")[0].trim();
        scrollToElement(moveToSlaComplianceWidget);
        moveToElement(moveToSlaComplianceWidget);
        String y = desktopCompletedOnTimeSlaCompliance.getText().split("%")[0].trim();


        int previousPercentageValue = Integer.valueOf(x);
        int currentPercentageValue = Integer.valueOf(y);
        if (currentPercentageValue >= previousPercentageValue) {
            ValidateData("Percentage of Desktop Completed on time Increased", "True", "True");
        } else {
            AtuReports.failResults("Percentage of Desktop Completed on time is not Increased", "", "False", "False");
        }
        return currentPercentageValue;
    }

    /**
     * Verify Desktop Percentage Decreases for Over time SR complete
     * @param previousPercentageValue
     * @return
     */
    public int verifyDecreaseInDesktopPercentage(int previousPercentageValue) {
        explicitWait(5);
        scrollToElement(moveToSlaComplianceWidget);
        moveToElement(moveToSlaComplianceWidget);
        String x = desktopCompletedOnTimeSlaCompliance.getText().split("%")[0].trim();
        int currentPercentageValue = Integer.valueOf(x);
        if (currentPercentageValue <= previousPercentageValue) {
            ValidateData("Percentage of Desktop Completed on time Decreased", "True", "True");
        } else {
            AtuReports.failResults("Percentage of Desktop Completed on time is not Decreased", "", "False", "False");
        }
        return currentPercentageValue;

    }

    /**
     * Get On time SR Completed count from SLA Widget in Dashboard
     * @return
     */

    public String completedSrCountOnTimeInSlaComplianceWidget() {

        String makeReadyOnTimeTooltipText = null;
        scrollToElement(moveToSlaComplianceWidget);
        moveToElement(moveToSlaComplianceWidget);
        boolean flag = false;
        int j = 0;
        for (WebElement ele : makeReadyOnTimeBar) {
            j++;
            Actions a = new Actions(driver);
            a.moveToElement(ele).perform();
            explicitWait(2);
            if (j == 4) {
                makeReadyOnTimeTooltipText = makeReadyTooltip.getText();
                a.click(ele).perform();
                explicitWait(5);
                flag = true;
                break;
            }

        }
        if (!flag) {
            return null;
        }
        return makeReadyOnTimeTooltipText;
    }

    /**
     * Get Over time SR completed count from SLA Widget in Dashboard
     * @return
     */
    public String completedSrCountOverDueInSlaComplianceWidget() {
        String makeReadyOverDueTooltipText = null;
        scrollToElement(moveToSlaComplianceWidget);
        moveToElement(moveToSlaComplianceWidget);
        boolean flag = false;
        int j = 0;
        for (WebElement ele : makeReadyOverDueBar) {
            j++;
            Actions a = new Actions(driver);
            a.moveToElement(ele).perform();
            explicitWait(2);
            if (j == 4) {
                makeReadyOverDueTooltipText = makeReadyTooltip.getText();
                a.click(ele).perform();
                explicitWait(5);
                flag = true;
                break;
            }

        }
        if (!flag) {
            return null;
        }
        return makeReadyOverDueTooltipText;

    }

    /**
     * this method is used to create the DashBoard
     */
    public void CreateDashBoard() {
        explicitWait(3);
        jsClick(newDashBoardButton, "Click on DashBoard icon");
        // waitForPageElement(dashBoardNameTxt,"WAIT_FOR_ELEMENT_TO_BE_DISPLAYED","dashBoardName is displayed");
        dashBoardName = "Auto" + generateRandomCharsNumbers();
        sendKeys(dashBoardNameTxt, dashBoardName, "enter the dashboard name");
        keyBoardEvents("TAB");
        jsClick(taskCountsChk, "Click on Tasks Count");
        explicitWait(3);
        moveToElement(appUsageLbl);
        jsClick(completionTimesChk, "Click on Completion times checkbox");
        moveToElement(saveButton);
        click(saveButton, "Click on Save button in aside Page");
    }

    /**
     * verify the toast message
     */
    public void verifyToastMessage(String message) {
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        ValidateContainsData("Verify the warning toast message", getText(toastMessageContent), message);
        explicitWait(2);
    }

    /**
     * verify the created DashBoard Name is available in DashBoardDropDown List
     */
    public void VerifyCreatedDashBoard() {
        scrollToTopOfPage();
        explicitWait(5);
        selectDropDown(dashBoardDropDown, dashBoardDropDownOptions, dashBoardName);
        explicitWait(3);
    }

    /**
     * verify the cancelLayout saveLayout buttons are displaying
     */
    public void MovingWidgets() {
        explicitWait(5);
        WebElement ele = driver.findElement(By.xpath("//*[text()='Total SRs Completed']/../../h1"));
        WebElement target = driver.findElement(By.cssSelector("app-footer raul-footer"));
        Actions act = new Actions(driver);
        act.dragAndDropBy(ele, 100, 100);
        act.clickAndHold(ele);
        act.release(target).perform();
        act.dragAndDrop(ele, target).perform();
        act.dragAndDrop(ele, target);
        explicitWait(30);
    }

    public void EditDashBoard() {
        explicitWait(2);
        moveToElement(kpiChk);
        jsClick(kpiChk, "Click on KPI's checkbox");
        moveToElement(saveButton);
        click(saveButton, "Click on Save button in aside Page");
    }

    public void EditDashBoardIcon() {
        explicitWait(3);
        moveToElement(dashBoardEditIcon);
        click(dashBoardEditIcon, "Click on Pencil Icon");
    }

    public void DeleteDashBoard() {

        moveToElement(deleteButton);
        click(deleteButton, "Click on delete button in aside Page");
    }

    public void VerifyMessage(String msgText) {
        ValidateData("Verify the Text", msg.getText(), msgText);
        click(dltBtn, "Click on Delete button on alert popup");
    }

    /**
     * Verify that after Edit the Dash board ,New Widget Displaying or not
     */
    public void VerifyEditWidgets() {
        moveToElement(serviceRequestLbl);
        ValidateData("Verify KPI's Label ", String.valueOf(serviceRequestLbl.isDisplayed()), "True");
    }

    public String VerifyKPI(String text) {
        WebElement ele = driver.findElement(By.xpath("//*[text()='" + text + "']/../../h1"));
        KPI = ele.getText();
        System.out.println("KPI" + KPI);
        ele.click();
        return KPI;

    }

    public String VerifyKPISR(String text) {
        WebElement ele = driver.findElement(By.xpath("//app-metrics-kpi//../../../..//raul-container-body//*[text()='" + text + "']//span"));
        moveToElement(ele);
        KPI = ele.getText();
        System.out.println("KPI" + KPI);
        ele.click();
        explicitWait(10);
        return KPI;

    }

    public String VerifySRKPI(String text) {
        waitForLoaderDotsToDisappear();
        explicitWait(3);
        WebElement ele = driver.findElement(By.xpath("//app-metrics-kpi//*[text()='Make Readies']/../../../..//raul-container-body//*[text()='" + text + "']//span"));
        moveToElement(ele);
        KPI = ele.getText();
        System.out.println("KPI" + KPI);
        ele.click();
        return KPI;

    }
    public String VerifyAssetExpCount(String days) {
        waitForLoaderDotsToDisappear();
        explicitWait(12);
        moveToElement(assetDropDown);
        selectDropDown(assetDropDown,assetDropDownOptions,days);
        explicitWait(4);
        KPI = assetCountTxt.getText();
        System.out.println("KPI" + KPI);
        return KPI;
    }

    /**
     * Click the count on the "Expiring Asset Warranties" widget to navigate to Assets module.
     * Optionally selects the day filter first.
     */
    public void clickExpiringAssetWarrantyCount(String days) {
        waitForLoaderDotsToDisappear();
        explicitWait(8);
        moveToElement(assetDropDown);
        selectDropDown(assetDropDown, assetDropDownOptions, days);
        explicitWait(4);
        moveToElement(assetCountTxt);
        click(assetCountTxt, "Click on Expiring Asset Warranty count for " + days);
    }

    public void selectDashBoard(String name) {
        explicitWait(4);
        scrollToTopOfPage();
        moveToElement(dashBoardDropDown);
        click(dashBoardDropDown,"");
        int y=dashBoardDropDownOptions.size();
        y=y-1;
        System.out.println(y);
        System.out.println("test"+y);
        for(int i=0;i<y; i++)
        {
            explicitWait(6);
            click(dashBoardDropDown,"");
            click(dashBoardDropDownOptions.get(0),"");
            explicitWait(2);
            EditDashBoardIcon();
            explicitWait(2);
            click(deleteButton,"");
            explicitWait(1);
            WebElement ele=driver.findElement(By.xpath("//*[@id='modalWarranty']//raul-modal-footer//raul-button[2]"));
            click(ele,"");
            explicitWait(5);
            System.out.println(i);
        }




    }
    /**
     * Gets the name of the first (top) item in the "Assets By Item" KPI widget.
     */
    public String getFirstAssetKPIItemName() throws InterruptedException {
        scrollDown();
        WebElement assetKPI = driver.findElement(By.xpath("//raul-container-title[contains(., 'Assets By Item')]"));
        moveToElement(assetKPI);
        WebElement firstItem = driver.findElement(By.xpath("//raul-container-title[contains(., 'Assets By Item')]/ancestor::raul-container-header/following-sibling::raul-container-body//li[1]/span[contains(@class, 'r-text-primary')]"));
        moveToElement(firstItem);
        return firstItem.getText().trim();
    }

    /**
     * Gets all item names displayed in the "Assets By Item" KPI widget (top 5).
     */
    public List<String> getTopAssetKPIItemNames() throws InterruptedException {
        scrollDown();
        WebElement assetKPI = driver.findElement(By.xpath("//raul-container-title[contains(., 'Assets By Item')]"));
        moveToElement(assetKPI);
        List<WebElement> items = driver.findElements(By.xpath("//raul-container-title[contains(., 'Assets By Item')]/ancestor::raul-container-header/following-sibling::raul-container-body//li/span[contains(@class, 'r-text-primary')]"));
        List<String> names = new java.util.ArrayList<>();
        for (WebElement item : items) {
            names.add(item.getText().trim());
        }
        return names;
    }

    public String AssetKPI(String itemName) throws ParseException, InterruptedException {
        scrollDown();
        WebElement assetKPI=driver.findElement(By.xpath("//raul-container-title[contains(., 'Assets By Item')]"));
        moveToElement(assetKPI);
        WebElement assetKPIValue=driver.findElement(By.xpath("//span[contains(., '"+itemName+"')]"));
        moveToElement(assetKPIValue);
        WebElement assetKPIValue1=driver.findElement(By.xpath("//span[contains(., '"+itemName+"')]/..//span[2] "));
        String value= assetKPIValue1.getText();
        return value;
    }

    public void clickAssetByName(String itemName) throws ParseException, InterruptedException {
        scrollDown();
        WebElement assetKPI=driver.findElement(By.xpath("//raul-container-title[contains(., 'Assets By Item')]"));
        moveToElement(assetKPI);
        WebElement assetKPIValue=driver.findElement(By.xpath("//span[contains(., '"+itemName+"')]"));
        moveToElement(assetKPIValue);
        click(assetKPIValue,"");


    }
    /**
     * To create multiple Dashboards
     *
     */
    public void createMultipleDashboards(LeftMenu leftMenu, DashBoardPage dashBoardPage, int numberOfDashboards) throws InterruptedException {
        for (int i = 1; i <= numberOfDashboards; i++) {
            // Click on Dashboard icon to start fresh
            leftMenu.clickOnDashboardIcon();
            // Create the dashboard
            dashBoardPage.CreateDashBoard();

            // Confirm success toast
            dashBoardPage.verifyToastMessage("Dashboard view created successfully");

        }
    }
}
