package com.rp.facilities.scripts;

import com.rp.automation.framework.annotations.AzureTestCaseId;
import com.rp.automation.framework.reports.AtuReports;
import com.rp.facilities.base.BaseTest;
import com.rp.facilities.pages.*;

import org.openqa.selenium.WindowType;
import org.testng.annotations.Test;

import java.text.ParseException;

import static com.rp.automation.framework.webdriver.Page.explicitWait;


public class DashBoardTests extends BaseTest {

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"994279"})
    @Test(priority = 1, description = "Create a custom Dashboard view")
    public void DB_994279() throws InterruptedException {
        AtuReports.setTestCaseId("994279");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        topMenu.sleep();
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickOnDashboardIcon();

        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        dashBoardPage.CreateDashBoard();
        dashBoardPage.verifyToastMessage("Dashboard view created successfully");
        dashBoardPage.VerifyCreatedDashBoard();
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"994280"})
    @Test(priority = 1, description = "Edit a custom Dashboard view")
    public void DB_994280() throws InterruptedException {
        AtuReports.setTestCaseId("994280");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        topMenu.sleep();
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickOnDashboardIcon();

        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        dashBoardPage.CreateDashBoard();
        dashBoardPage.verifyToastMessage("Dashboard view created successfully");
        dashBoardPage.VerifyCreatedDashBoard();
        dashBoardPage.EditDashBoardIcon();
        dashBoardPage.EditDashBoard();
        dashBoardPage.verifyToastMessage("Dashboard view updated successfully");
        dashBoardPage.VerifyEditWidgets();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"994281"})
    @Test(priority = 1, description = "Delete a custom Dashboard view - not a default view")
    public void DB_994281() throws InterruptedException {
        AtuReports.setTestCaseId("994281");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        topMenu.sleep();
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickOnDashboardIcon();

        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        dashBoardPage.CreateDashBoard();
        dashBoardPage.verifyToastMessage("Dashboard view created successfully");
        dashBoardPage.VerifyCreatedDashBoard();
        dashBoardPage.EditDashBoardIcon();
        dashBoardPage.DeleteDashBoard();
        dashBoardPage.VerifyMessage("Are you sure you want to delete the current dashboard view? Deleting this will automatically set the dashboard view to the selected default view.");
        dashBoardPage.verifyToastMessage("Dashboard view deleted successfully");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"994282"})
    @Test(priority = 1, description = "Validate data of  Tasks Counts widget")
    public void DB_994282() throws InterruptedException {
        AtuReports.setTestCaseId("994282");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");


        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        topMenu.sleep();
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickOnDashboardIcon();
        explicitWait(2);

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.VerifyRows("Tasks", "Total SRs");
        leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickOnDashboardIcon();
        serviceRequestsPage.VerifyRows("Tasks", "Total SRs Completed");
        leftMenu.clickOnDashboardIcon();
        serviceRequestsPage.VerifyRows("Tasks", "Open SRs");
        leftMenu.clickOnDashboardIcon();
        serviceRequestsPage.VerifyPercentage("Total SRs Completed");
        leftMenu.clickOnDashboardIcon();
        serviceRequestsPage.VerifyRows("Tasks", "SRs Completed On Time");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"994286"})
    @Test(priority = 1, description = "Edit a custom Dashboard view")
    public void DB_994286() throws InterruptedException {
        AtuReports.setTestCaseId("994286");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        topMenu.sleep();
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickOnDashboardIcon();

        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
      /*  dashBoardPage.CreateDashBoard();
        dashBoardPage.verifyToastMessage("Dashboard view created successfully");
        dashBoardPage.VerifyCreatedDashBoard();*/
        dashBoardPage.MovingWidgets();

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"994284"})
    @Test(priority = 1, description = "Validate Make Ready KPIs (Key Performance Indicator)")
    public void DB_994284() throws InterruptedException {
        AtuReports.setTestCaseId("994284");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        leftMenu.clickOnDashboardIcon();

        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.VerifyRows("Vacant ");
        leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickOnDashboardIcon();
        makeReadyBoardPage.VerifyRows("In Progress ");
        leftMenu.clickOnDashboardIcon();

        makeReadyBoardPage.VerifyRows("On Notice ");
        leftMenu.clickOnDashboardIcon();
        makeReadyBoardPage.VerifyRows("Transfers ");
        leftMenu.clickOnDashboardIcon();
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.VerifyRows("Overdue ");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"994283"})
    @Test(priority = 1, description = "Validate Service Request KPIs (Key Performance Indicator)")
    public void DB_994283() throws InterruptedException {
        AtuReports.setTestCaseId("994283");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickOnDashboardIcon();

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.VerifyRows("SR", "Open ");
        leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickOnDashboardIcon();
        serviceRequestsPage.VerifyRows("SR", "Unassigned ");
        leftMenu.clickOnDashboardIcon();
        serviceRequestsPage.VerifyRows("SR", "On Hold ");
        leftMenu.clickOnDashboardIcon();
        serviceRequestsPage.VerifyRows("SR", "Critical ");
        leftMenu.clickOnDashboardIcon();
        serviceRequestsPage.VerifyRows("SR", "Overdue ");
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1341364"})
    @Test(priority = 1, description = "Set Dashboard module as the default page in RPF")
    public void DB_1341364() throws InterruptedException {
        AtuReports.setTestCaseId("1341364");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        leftMenu.verifyDropdownToggle("Dashboard");
        explicitWait(5);
        leftMenu.clickOnDashboardIcon();
        dashBoardPage.makeDashboardDefaultPage();
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(5);
        dashBoardPage.validateDefaultPage();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"994278","994287"})
    @Test(priority = 1, description = "Make the custom dashboard view as default view")
    public void DB_994278() throws InterruptedException {
        AtuReports.setTestCaseId("994278");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        leftMenu.clickOnDashboardIcon();
        dashBoardPage.isCustomDashboardPresent();
        dashBoardPage.setDashBoardDefault();
        leftMenu.clickOnDashboardIcon();
        dashBoardPage.setCustomDashboardView();
        dashBoardPage.verifyToastMessage("Dashboard view updated successfully");
        leftMenu.clickOnDashboardIcon();
        dashBoardPage.validateCustomDashboardSelected();
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(5);
        dashBoardPage.validateCustomDashboardSelected();
        explicitWait(3);
        loginPage.clickOnLogoutButton();
        explicitWait(3);
        loginPage.loginWithSecondUser();
        loginPage.clickAndSwitchToWindow("Facilities");
        explicitWait(5);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickOnDashboardIcon();
        explicitWait(5);
        dashBoardPage.validateDefaultDashBoardSelected();
        loginPage.clickOnLogoutButton();
        explicitWait(5);
        loginPage.driver.switchTo().newWindow(WindowType.TAB);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        leftMenu.clickOnDashboardIcon();
        explicitWait(5);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(5);
        dashBoardPage.validateCustomDashboardSelected();
        explicitWait(3);
        dashBoardPage.setDashBoardDefault();
        dashBoardPage.verifyToastMessage("Dashboard view updated successfully");
        leftMenu.clickOnDashboardIcon();
        dashBoardPage.validateDefaultDashBoardSelected();
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(5);
        dashBoardPage.validateDefaultDashBoardSelected();

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"994293"})
    @Test(priority = 1, description = "Verify Completed SRs on SRs Completed by Priority widget")
    public void DB_994293() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("994293");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createSrWithPreviousDay("1", "102", "Flooring", "Sub floor", "Water seeping through subfloor", "3 - High", 2);
        serviceRequestsPage.advanceFilterByPriority("3 - High");
        serviceRequestsPage.serviceRequestByPriority("3 - High");
        String highPrioritySrNumberCompleted = serviceRequestsPage.addTimeWorked("1", "MMM dd, yyyy", prodDtFormat);
        leftMenu.clickOnDashboardIcon();
        explicitWait(10);
        dashBoardPage.srCompletedByPriorityWidgetIsDisplayed();
        dashBoardPage.moveToSrCompletedHigh();
        serviceRequestsPage.verifyCompletedSrIsDisplayed(highPrioritySrNumberCompleted);
        serviceRequestsPage.clickOnSrActiveTab();
        explicitWait(5);
        serviceRequestsPage.refresh();
        serviceRequestsPage.createSrWithPreviousDay("1", "102", "Flooring", "Sub floor", "Water seeping through subfloor", "4 - Medium", 2);
        serviceRequestsPage.advanceFilterByPriority("4 - Medium");
        serviceRequestsPage.serviceRequestByPriority("4 - Medium");
        String mediumPrioritySrNumberCompleted = serviceRequestsPage.addTimeWorked("1", "MMM dd, yyyy", prodDtFormat);
        leftMenu.clickOnDashboardIcon();
        String tooltipBoxMediumText = dashBoardPage.moveToSrCompletedMedium();
        System.out.println(tooltipBoxMediumText);
        serviceRequestsPage.verifyCompletedSrIsDisplayed(mediumPrioritySrNumberCompleted);
        String mediumPrioritySrCount = serviceRequestsPage.srCountInCompletedTab();
        leftMenu.clickOnDashboardIcon();
        explicitWait(5);
        String tooltipHighPriorityText = dashBoardPage.moveToSrCompletedHigh();
        String highPrioritySrCount = serviceRequestsPage.srCountInCompletedTab();
        explicitWait(5);
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.refresh();
        String totalSrCount = serviceRequestsPage.totalSrCompletedInPastMonth();
        String percentageValueOfMediumPriority = serviceRequestsPage.computePercentageOfPrioritySr(mediumPrioritySrCount, totalSrCount);
        System.out.println(percentageValueOfMediumPriority);
        System.out.println(tooltipBoxMediumText);
        serviceRequestsPage.verifyPercentage(tooltipBoxMediumText, percentageValueOfMediumPriority);
        String percentageValueOfHighPriority = serviceRequestsPage.computePercentageOfPrioritySr(highPrioritySrCount, totalSrCount);
        serviceRequestsPage.verifyPercentage(tooltipHighPriorityText, percentageValueOfHighPriority);
        explicitWait(3);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"994288"})
    @Test(priority = 1, description = "Validate Inspections KPI (Key Performance Indicator)")
    public void DB_994288() throws InterruptedException {
        AtuReports.setTestCaseId("994288");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        leftMenu.clickOnDashboardIcon();
        dashBoardPage.verifyInspectionKpiWidgetIsDisplayed();
        String dueUntilTodayCount = dashBoardPage.moveToInspectionKpiWidget("Due Today Until This Month");
        String inspectionCountInActiveTab = inspectionsPage.countInInspectionActiveTab();
        dashBoardPage.verifyInspectionCounts(dueUntilTodayCount, inspectionCountInActiveTab);
        leftMenu.clickOnDashboardIcon();
        explicitWait(3);
        String completedCount = dashBoardPage.moveToInspectionKpiWidget("Completed");
        String completedInspectionCountInActiveTab = inspectionsPage.countInInspectionActiveTab();
        dashBoardPage.verifyInspectionCounts(completedCount, completedInspectionCountInActiveTab);
        leftMenu.clickOnDashboardIcon();
        explicitWait(3);
        String inProgressCount = dashBoardPage.moveToInspectionKpiWidget("In Progress");
        String inProgressInspectionCountInActiveTab = inspectionsPage.countInInspectionActiveTab();
        dashBoardPage.verifyInspectionCounts(inProgressCount, inProgressInspectionCountInActiveTab);
        leftMenu.clickOnDashboardIcon();
        explicitWait(3);
        String overdueCount = dashBoardPage.moveToInspectionKpiWidget("Overdue");
        String overdueInspectionCountInActiveTab = inspectionsPage.countInInspectionActiveTab();
        dashBoardPage.verifyInspectionCounts(overdueCount, overdueInspectionCountInActiveTab);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"994289"})
    @Test(priority = 1, description = "Validate Charge approvals KPI (Key Performance Indicator)")
    public void DB_994289() throws InterruptedException {
        AtuReports.setTestCaseId("994289");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(4);
        String oneWeekOrLessCountInDashboard = dashBoardPage.moveToChargeApprovalWidget("1 week or less");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        String oneWeekOrLessCountInChargeApprovals = chargeApprovalsPage.chargeApprovalCount();
        dashBoardPage.verifyChargeApprovalCounts(oneWeekOrLessCountInDashboard, oneWeekOrLessCountInChargeApprovals);
        leftMenu.clickOnDashboardIcon();
        explicitWait(3);
        String oneToFourWeeksCountInDashboard = dashBoardPage.moveToChargeApprovalWidget("1-4 weeks");
        String oneToFourWeeksCountInChargeApprovals = chargeApprovalsPage.chargeApprovalCount();
        dashBoardPage.verifyChargeApprovalCounts(oneToFourWeeksCountInDashboard, oneToFourWeeksCountInChargeApprovals);
        leftMenu.clickOnDashboardIcon();
        explicitWait(3);

        String fourPlusWeeksCountInDashboard = dashBoardPage.moveToChargeApprovalWidget("4+ weeks");
        String fourPlusWeeksCountInChargeApprovals = chargeApprovalsPage.chargeApprovalCount();
        dashBoardPage.verifyChargeApprovalCounts(fourPlusWeeksCountInDashboard, fourPlusWeeksCountInChargeApprovals);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"994294"})
    @Test(priority = 1, description = "Verify Completed SRs on SLA Compliance Widget")
    public void DB_994294() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("994294");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameGarden);
        explicitWait(4);
        leftMenu.clickOnDashboardIcon();
        dashBoardPage.setDashBoardDefault();
        String desktopCompletedOnTimeSlaCompliance = dashBoardPage.moveToSlaComplianceWidget();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequestWithCompleteHours("Single unit", "1", "Building exterior", "Deck", "Deck needs washing", "4 - Make ready");
        explicitWait(4);

        serviceRequestsPage.advanceFilterByPriority("4 - Make ready");
        serviceRequestsPage.completeServiceRequestWithCompleteHours("4 - Make ready", "Building exterior");
        // serviceRequestsPage.completeAsideServiceRequestWithCompleteHours();
        serviceRequestsPage.addTimeWorked("1", "MMM dd,yyyy", prodDtFormat);
        explicitWait(10);
        leftMenu.clickAndSwitchToLeftMenu("Dashboard");
        leftMenu.clickOnDashboardIcon();
        explicitWait(10);
        int currentPercentageValue = dashBoardPage.verifyIncreaseInDesktopPercentage(desktopCompletedOnTimeSlaCompliance);
        String makeReadyOnTimeTooltipText = dashBoardPage.completedSrCountOnTimeInSlaComplianceWidget();
        String srCompletedOnTimeCount = serviceRequestsPage.srCountInCompletedTab();
        dashBoardPage.verifyMakeReadySrCompletedCount(makeReadyOnTimeTooltipText, srCompletedOnTimeCount);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createSrWithPastDates("Single unit", "1", "Building exterior", "Deck", "Deck needs washing", "4 - Make ready", 3);


        serviceRequestsPage.advanceFilterByPriority("4 - Make ready");
        serviceRequestsPage.completeServiceRequestWithPastDates("4 - Make ready", "Building exterior");
        // serviceRequestsPage.completeAsideServiceRequestWithCompleteHours();
        serviceRequestsPage.addTimeWorked("1", "MMM dd,yyyy", prodDtFormat);
        leftMenu.clickOnDashboardIcon();
        explicitWait(10);
        dashBoardPage.verifyDecreaseInDesktopPercentage(currentPercentageValue);
        String makeReadyOverDueTooltipText = dashBoardPage.completedSrCountOverDueInSlaComplianceWidget();
        String srCompletedOverDueCount = serviceRequestsPage.srCountInCompletedTab();
        dashBoardPage.verifyMakeReadySrCompletedCount(makeReadyOverDueTooltipText, srCompletedOverDueCount);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"9942788"})
    @Test(priority = 1, description = "Make the custom dashboard view as default view")
    public void DB_9942788() throws InterruptedException {
        AtuReports.setTestCaseId("994278");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        leftMenu.clickOnDashboardIcon();

        dashBoardPage.selectDashBoard("Auto");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"994279"})
    @Test(priority = 1, description = "Create a custom Dashboard view")
    public void DB_Prod_994279() throws InterruptedException {
        AtuReports.setTestCaseId("994279");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.click(topMenu.facilitiesCenterCancelBtn, "Clicked on Cancel Button");
        explicitWait(5);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);

        topMenu.sleep();
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickOnDashboardIcon();

        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        dashBoardPage.CreateDashBoard();
        dashBoardPage.verifyToastMessage("Dashboard view created successfully");
        dashBoardPage.VerifyCreatedDashBoard();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"994280"})
    @Test(priority = 1, description = "Edit a custom Dashboard view")
    public void DB_Prod_994280() throws InterruptedException {
        AtuReports.setTestCaseId("994280");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.click(topMenu.facilitiesCenterCancelBtn, "Clicked on Cancel Button");
        explicitWait(5);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);

        topMenu.sleep();
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickOnDashboardIcon();

        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        dashBoardPage.CreateDashBoard();
        dashBoardPage.verifyToastMessage("Dashboard view created successfully");
        dashBoardPage.VerifyCreatedDashBoard();
        dashBoardPage.EditDashBoardIcon();
        dashBoardPage.EditDashBoard();
        dashBoardPage.verifyToastMessage("Dashboard view updated successfully");
        dashBoardPage.VerifyEditWidgets();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"994281"})
    @Test(priority = 1, description = "Delete a custom Dashboard view - not a default view")
    public void DB_Prod_994281() throws InterruptedException {
        AtuReports.setTestCaseId("994281");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.click(topMenu.facilitiesCenterCancelBtn, "Clicked on Cancel Button");
        explicitWait(5);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);

        topMenu.sleep();
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickOnDashboardIcon();

        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        dashBoardPage.CreateDashBoard();
        dashBoardPage.verifyToastMessage("Dashboard view created successfully");
        dashBoardPage.VerifyCreatedDashBoard();
        dashBoardPage.EditDashBoardIcon();
        dashBoardPage.DeleteDashBoard();
        dashBoardPage.VerifyMessage("Are you sure you want to delete the current dashboard view? Deleting this will automatically set the dashboard view to the selected default view.");
        dashBoardPage.verifyToastMessage("Dashboard view deleted successfully");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"994282"})
    @Test(priority = 1, description = "Validate data of  Tasks Counts widget")
    public void DB_Prod_994282() throws InterruptedException {
        AtuReports.setTestCaseId("994282");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        // loginPage.clickAndSwitchToWindow("Facilities");


        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
       // topMenu.click(topMenu.facilitiesCenterCancelBtn, "Clicked on Cancel Button");
       // explicitWait(5);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);

        topMenu.sleep();
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickOnDashboardIcon();
        explicitWait(2);

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.VerifyRows("Tasks", "Total SRs");
        leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickOnDashboardIcon();
        serviceRequestsPage.VerifyRows("Tasks", "Total SRs Completed");
        leftMenu.clickOnDashboardIcon();
        serviceRequestsPage.VerifyRows("Tasks", "Open SRs");
        leftMenu.clickOnDashboardIcon();
        serviceRequestsPage.VerifyPercentage("Total SRs Completed");
        leftMenu.clickOnDashboardIcon();
        serviceRequestsPage.VerifyRows("Tasks", "SRs Completed On Time");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"994283"})
    @Test(priority = 1, description = "Validate Service Request KPIs (Key Performance Indicator)")
    public void DB_Prod_994283() throws InterruptedException {
        AtuReports.setTestCaseId("994283");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        // loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
       // topMenu.click(topMenu.facilitiesCenterCancelBtn, "Clicked on Cancel Button");
       // explicitWait(5);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickOnDashboardIcon();

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.VerifyRows("SR", "Open ");
        leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickOnDashboardIcon();
        serviceRequestsPage.VerifyRows("SR", "Unassigned ");
        leftMenu.clickOnDashboardIcon();
        serviceRequestsPage.VerifyRows("SR", "On Hold ");
        leftMenu.clickOnDashboardIcon();
        serviceRequestsPage.VerifyRows("SR", "Critical ");
        leftMenu.clickOnDashboardIcon();
        serviceRequestsPage.VerifyRows("SR", "Overdue ");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"994286"})
    @Test(priority = 1, description = "Edit a custom Dashboard view")
    public void DB_Prod_994286() throws InterruptedException {
        AtuReports.setTestCaseId("994286");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);

        topMenu.sleep();
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickOnDashboardIcon();

        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
      /*  dashBoardPage.CreateDashBoard();
        dashBoardPage.verifyToastMessage("Dashboard view created successfully");
        dashBoardPage.VerifyCreatedDashBoard();*/
        dashBoardPage.MovingWidgets();

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"994284"})
    @Test(priority = 1, description = "Validate Make Ready KPIs (Key Performance Indicator)")
    public void DB_Prod_994284() throws InterruptedException {
        AtuReports.setTestCaseId("994284");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
     //   topMenu.click(topMenu.facilitiesCenterCancelBtn, "Clicked on Cancel Button");
       // explicitWait(5);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        leftMenu.clickOnDashboardIcon();

        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.VerifyRows("Vacant ");
        leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickOnDashboardIcon();
        makeReadyBoardPage.VerifyRows("In Progress ");
        leftMenu.clickOnDashboardIcon();

        makeReadyBoardPage.VerifyRows("On Notice ");
        leftMenu.clickOnDashboardIcon();
        makeReadyBoardPage.VerifyRows("Transfers ");
        leftMenu.clickOnDashboardIcon();
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.VerifyRows("Overdue ");

    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"994285"})
    @Test(priority = 2, description = "Create 9 custom Dashboard views")
    public void DB_994285() throws InterruptedException {
        AtuReports.setTestCaseId("994285");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        topMenu.sleep();
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        dashBoardPage.createMultipleDashboards(leftMenu, dashBoardPage,9);
        dashBoardPage.VerifyCreatedDashBoard();
        dashBoardPage.EditDashBoardIcon();
        dashBoardPage.DeleteDashBoard();
        dashBoardPage.VerifyMessage("Are you sure you want to delete the current dashboard view? Deleting this will automatically set the dashboard view to the selected default view.");
        dashBoardPage.verifyToastMessage("Dashboard view deleted successfully");
        explicitWait(3);
        leftMenu.clickOnDashboardIcon();

    }
}