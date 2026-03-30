package com.rp.facilities.scripts;

import com.rp.automation.framework.annotations.AzureTestCaseId;
import com.rp.automation.framework.reports.AtuReports;
import com.rp.facilities.base.BaseTest;
import com.rp.facilities.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

import static com.rp.automation.framework.webdriver.Page.explicitWait;
import static com.rp.facilities.base.BasePage.ValidateData;

public class TurnBoardTests extends BaseTest {
    public String prop="Shepard Station";
    public String season="Academic Year 2026";
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"972869"})
    @Test(priority = 1, description = "Turn Board List View - Completing Task on List View Turn Task > 3 dotted")
    public void TB_972869() throws InterruptedException {
        AtuReports.setTestCaseId("972869");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.selectSemester(season);
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.selectStatus("Unscheduled");
        turnBoardPage.selectMaxRowsPerPage();
        turnBoardPage.Wait();

        turnBoardPage.validateDynamicTable();
        turnBoardPage.searchUnit();
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.Wait();
        turnBoardPage.click(turnBoardPage.taskStatusDropDown,"");

        turnBoardPage.clickOverFlow();
        turnBoardPage.selectAction("Complete Task");
        turnBoardPage.verifyToastMessage("Success - Turn Task Completed");
        turnBoardPage.searchUnit();
        turnBoardPage.verifyFieldValues("Completed - Approve","Completed - Approve:");
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"972871"})
    @Test(priority = 1, description = "Turn Board List View - Approving Task on List View Turn Task > 3 dotted")
    public void TB_972871() throws InterruptedException {
        AtuReports.setTestCaseId("972871");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.selectSemester(season);
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.selectStatus("Unscheduled");
        turnBoardPage.selectMaxRowsPerPage();
        turnBoardPage.Wait();

        turnBoardPage.validateDynamicTable();
        turnBoardPage.searchUnit();
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.sleep();
        turnBoardPage.clickTab();
        turnBoardPage.click(turnBoardPage.taskStatusDropDown,"");
        turnBoardPage.clickOverFlow();
        turnBoardPage.selectAction("Approve Task");
        turnBoardPage.verifyToastMessage("Success - Turn Task Approved");
        turnBoardPage.searchUnit();
        turnBoardPage.verifyFieldValues("Approved","Approved:");
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"972872"})
    @Test(priority = 1, description = "Turn Board List View - Canceling Task on List View Turn Task > 3 dotted")
    public void TB_972872() throws InterruptedException {
        AtuReports.setTestCaseId("972872");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.selectSemester(season);
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.selectStatus("Unscheduled");
        turnBoardPage.selectMaxRowsPerPage();
        turnBoardPage.Wait();

        turnBoardPage.validateDynamicTable();
        turnBoardPage.searchUnit();

        turnBoardPage.clickOverFlow();
        turnBoardPage.selectAction("Cancel Task");
        turnBoardPage.verifyToastMessage("Success - Turn Task Canceled");
        turnBoardPage.searchUnit();
        turnBoardPage.sleep();
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.verifyFieldValues("Canceled","Canceled:");
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"972850"})
    @Test(priority = 1, description = "Turn Board List View - Completing Unit Turn on Unit Turn Board List View > 3 dotted")
    public void TB_972850() throws InterruptedException {
        AtuReports.setTestCaseId("972850");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");

        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.selectSemester(season);
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.selectStatus("Unscheduled");
        turnBoardPage.selectMaxRowsPerPage();
        turnBoardPage.Wait();
        turnBoardPage.unitNumber();
        turnBoardPage.searchUnit();
        turnBoardPage.clickOverFlowOnUnit();
        turnBoardPage.selectAction("Complete Unit Turn");
        turnBoardPage.verifyPopUp(" Complete Unit Turn. All Unscheduled and Scheduled turn tasks for this unit will be marked Completed - Approve. Do you want to Complete this unit turn now? ");
        turnBoardPage.verifyToastMessage("Success - Unit Turn Completed");
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.verifyStatus("Completed - Approve");
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"972851"})
    @Test(priority = 1, description = "Turn Board List View - Approving Unit Turn on Unit Turn Board List View > 3 dotted")
    public void TB_972851() throws InterruptedException {
        AtuReports.setTestCaseId("972851");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");

        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.sleep();
        turnBoardPage.selectSemester(season);
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.selectStatus("Unscheduled");
        turnBoardPage.selectMaxRowsPerPage();
        turnBoardPage.unitNumber();
        turnBoardPage.searchUnit();
        turnBoardPage.clickOverFlowOnUnit();
        turnBoardPage.selectAction("Approve Unit Turn");
        turnBoardPage.verifyPopUp("Approve Unit Turn. All turn tasks for this unit will be marked Approved. Approved and Canceled tasks will not be overriden. Do you want to approve this unit turn now?");
        turnBoardPage.verifyToastMessage("Success - Unit Turn Approved");
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.verifyStatus("Approved");
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"972853"})
    @Test(priority = 1, description = "Turn Board List View - Canceling Unit Turn on Unit Turn Board List View > 3 dotted")
    public void TB_972853() throws InterruptedException {
        AtuReports.setTestCaseId("972853");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");

        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.selectSemester(season);
        turnBoardPage.selectScheduled("Select All");
        //turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.selectStatus("Unscheduled");
        turnBoardPage.selectMaxRowsPerPage();
        turnBoardPage.sleep();
        turnBoardPage.unitNumber();
        turnBoardPage.searchUnit();
        turnBoardPage.clickOverFlowOnUnit();
        turnBoardPage.selectAction("Cancel Unit Turn");
        turnBoardPage.cancelUnit("Duplicate request");
        turnBoardPage.verifyToastMessage("Turn Canceled");
        /*turnBoardPage.searchUnit();
        turnBoardPage.verifyStatus("Cancelled");*/
        turnBoardPage.Recover();
        turnBoardPage.verifyToastMessage("Request completed!");
        turnBoardPage.searchUnit();
        turnBoardPage.verifyStatus("Unscheduled");
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"972847"})
    @Test(priority = 1, description = "Turn Board List View - Create New Related Requests on Unit Turn Board List View > 3 dotted")
    public void TB_972847() throws InterruptedException {
        AtuReports.setTestCaseId("972847");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");
String srNumber="00";
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.selectSemester(season);
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.selectStatus("Unscheduled");
        turnBoardPage.selectMaxRowsPerPage();
        turnBoardPage.sleep();
        turnBoardPage.unitNumber();
        turnBoardPage.searchUnit();
        explicitWait(3);
        turnBoardPage.clickOverFlowOnUnit();
        turnBoardPage.selectAction("New Related Request");
       // srNumber= turnBoardPage.AddRelatedRequest("Appliance","Cook top","Cook top dirty");
        srNumber= turnBoardPage.AddRelatedRequest("Building exterior","Patio","Patio cracked");

        turnBoardPage.verifyToastMessage("Related request added!");
        turnBoardPage.searchUnit();
        turnBoardPage.sleep();
        turnBoardPage.ClickUnit();
        turnBoardPage.validateSRTable(srNumber);
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1033503"})
    @Test(priority = 1, description = "Bulk Actions - Bulk Approve Unit - Single Unit")
    public void TB_1033503() throws InterruptedException {
        AtuReports.setTestCaseId("1033503");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.selectSemester(season);
        turnBoardPage.singleBulkApproveUnit();
        turnBoardPage.sleep();
        turnBoardPage.verifyStatus("Approved");

    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1033490"})
    @Test(priority = 1, description = "Bulk Actions - Bulk Approve Tasks - Multiple Tasks to Single Unit")
    public void TB_1033490() throws InterruptedException {
        AtuReports.setTestCaseId("1033490");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.selectSemester(season);
        turnBoardPage.singleBulkApproveTasks();
        turnBoardPage.verifyStatus("Approved");

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1530059"})
    @Test(priority = 1, description = "Create Service Request on Turn board > Unit Details Page")
    public void TB_1530059() throws InterruptedException {
        AtuReports.setTestCaseId("1530059");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");

        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
       turnBoardPage.waitForLoaderDotsToDisappear();
        turnBoardPage.selectSemester(season);
       turnBoardPage.sleep();
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Canceled");
       String unitNo=turnBoardPage.unitLnk.getText();
       turnBoardPage.click(turnBoardPage.unitLnk,"Click on the First Unit Number");
        turnBoardPage.SelectRows();
        turnBoardPage.SRBeforeCount();
       turnBoardPage.ClickSRLink("Unit");
       turnBoardPage.AddSR();
       turnBoardPage.refresh();
       turnBoardPage.SelectRows();
        turnBoardPage.SRAfterCount();
        turnBoardPage.refresh();
        turnBoardPage.Wait();
        turnBoardPage.ClickSRLink();
        turnBoardPage.Wait();
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.VerifyLocation(unitNo);
        serviceRequestsPage.clickActivityTab();

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1530108"})
    @Test(priority = 1, description = "Create Service Request on Turn board > Apartment Details Page")
    public void TB_1530108() throws InterruptedException {
        AtuReports.setTestCaseId("1530108");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");

        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.sleep();

        turnBoardPage.click(turnBoardPage.aptBtn,"Click on Apartment Button");
        turnBoardPage.sleep();
        turnBoardPage.selectSemester(season);
        turnBoardPage.sleep();
       // String unitNo=turnBoardPage.aptLocation.getText().split(":")[0].trim()+" " +turnBoardPage.aptLocation.getText().split(":")[1].trim();

        String unitNo=turnBoardPage.aptUnit.getText();
        System.out.println(unitNo);
        turnBoardPage.waitForLoaderDotsToDisappear();
        turnBoardPage.click(turnBoardPage.unitLnk,"Click on the First Apartment Number");
        turnBoardPage.SelectAptRows();
        turnBoardPage.SRAptBeforeCount();
        turnBoardPage.ClickSRLink("Apt");
        turnBoardPage.AddSR();
        explicitWait(5);
        turnBoardPage.SelectAptRows();
        explicitWait(5);
        turnBoardPage.SRAptAfterCount();
        explicitWait(5);
        turnBoardPage.Wait();
        turnBoardPage.ClickAptSRLink();
        turnBoardPage.Wait();
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.VerifyLocation(unitNo);
        serviceRequestsPage.clickActivityTab();

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1535165"})
    @Test(priority = 1, description = "Bulk Actions - Bulk Assign Technicians - Work Group and Technician for Single Unit Turn")
    public void TB_1535165() throws InterruptedException {
        AtuReports.setTestCaseId("1535165");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.sleep();
        turnBoardPage.selectSemester(season);
        turnBoardPage.singleBulkAsgnTech("Assignment");
        turnBoardPage.VerifyAssignment("Bob Smith");

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1535150"})
    @Test(priority = 1, description = "Bulk Actions - Bulk Approve Apartments - Single Apartment")
    public void TB_1535150() throws InterruptedException {
        AtuReports.setTestCaseId("1535150");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.click(turnBoardPage.aptBtn,"Click on Apt button");
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.selectStatus("Unscheduled");
        turnBoardPage.selectMaxRowsPerPage();
        turnBoardPage.Wait();

        turnBoardPage.validateDynamicAptTable();

        turnBoardPage.singleBulkAsgnTech("Apartment");
        turnBoardPage.searchUnit();
        turnBoardPage.sleep();
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.verifyBulkAptApproveStatus("Approved");

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1530104"})
    @Test(priority = 1, description = "Create Service Request on Turn board Unit List view > 3 dot > New Related Request")
    public void TB_1530104() throws InterruptedException {
        AtuReports.setTestCaseId("1530104");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");
        String srNumber="00";
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.selectSemester(season);
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.selectStatus("Unscheduled");
        turnBoardPage.selectMaxRowsPerPage();
        turnBoardPage.sleep();
        turnBoardPage.unitNumber();
        turnBoardPage.searchUnit();
        turnBoardPage.clickOverFlowOnUnit();
        turnBoardPage.selectAction("New Related Request");
        srNumber= turnBoardPage.AddRelatedRequest("Appliance","Cook top","Cook top dirty");
        turnBoardPage.verifyToastMessage("Related request added!");
        turnBoardPage.searchUnit();
        turnBoardPage.sleep();
        turnBoardPage.ClickUnit();
        turnBoardPage.validateSRTable(srNumber);
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1530107"})
    @Test(priority = 1, description = "Create Service Request on Turn board Apartment List view > 3 dot > New Related Request")
    public void TB_1530107() throws InterruptedException {
        AtuReports.setTestCaseId("1530107");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");
        String srNumber="00";
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.Wait();
        turnBoardPage.click(turnBoardPage.aptBtn,"Click on Apt button");
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.selectStatus("Unscheduled");
        turnBoardPage.selectMaxRowsPerPage();
        turnBoardPage.Wait();

        turnBoardPage.validateDynamicAptTable();
        turnBoardPage.sleep();
        turnBoardPage.searchUnit();

        //To check the Count
        turnBoardPage.click(turnBoardPage.unitLnk,"Click on the First Apartment Number");
        turnBoardPage.SelectAptRows();
        turnBoardPage.SRAptBeforeCount();

        turnBoardPage.clickTurnBoard();
        turnBoardPage.clickOverFlowOnUnit();
        turnBoardPage.selectAction("New Related Request");
         turnBoardPage.AddAptRelatedRequest("Appliance","Cook top","Cook top dirty");
        turnBoardPage.verifyToastMessage("Related request added!");
        turnBoardPage.searchUnit();
        turnBoardPage.sleep();
        turnBoardPage.click(turnBoardPage.unitLnk,"Click on the First Apartment Number");
        turnBoardPage.SelectAptRows();
        turnBoardPage.SRAptAfterCount();

        turnBoardPage.Wait();
        turnBoardPage.ClickAptSRLink();
        turnBoardPage.Wait();
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.clickActivityTab();
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1033706"})
    @Test(priority = 1, description = "Recover - Recover a Single Canceled Apartment Turn")
    public void TB_1033706() throws InterruptedException {
        AtuReports.setTestCaseId("1033706");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");
        String srNumber="00";
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.Wait();
        turnBoardPage.selectSemester(season);
        turnBoardPage.click(turnBoardPage.aptBtn,"Click on Apt button");
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.selectStatus("Unscheduled");
        turnBoardPage.selectMaxRowsPerPage();
        turnBoardPage.Wait();

        turnBoardPage.validateDynamicAptTable();
        turnBoardPage.sleep();
        turnBoardPage.searchUnit();

        turnBoardPage.clickOverFlowOnUnit();
        turnBoardPage.selectAction("Cancel Apartment Turn");

        turnBoardPage.cancelUnit("Duplicate request");
        turnBoardPage.verifyToastMessage("Turn Canceled");
        /*turnBoardPage.searchUnit();
        turnBoardPage.verifyStatus("Cancelled");*/
        turnBoardPage.RecoverApt();
        turnBoardPage.verifyToastMessage("Request completed!");
        turnBoardPage.searchUnit();
        turnBoardPage.verifyAptStatus("scheduled");
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"972840"})
    @Test(priority = 1, description = "Unit Turn Details - Complete Unit Turn on Unit Turn Details Page")
    public void TB_972840() throws InterruptedException {
        AtuReports.setTestCaseId("972840");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");

        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.selectSemester(season);
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.selectStatus("Unscheduled");
        turnBoardPage.selectMaxRowsPerPage();
        turnBoardPage.Wait();
        turnBoardPage.unitNumber();
        turnBoardPage.searchUnit();
        turnBoardPage.clickOverFlowOnUnit();
        turnBoardPage.selectAction("Complete Unit Turn");
        turnBoardPage.verifyPopUp(" Complete Unit Turn. All Unscheduled and Scheduled turn tasks for this unit will be marked Completed - Approve. Do you want to Complete this unit turn now? ");
        turnBoardPage.verifyToastMessage("Success - Unit Turn Completed");
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.verifyStatus("Completed - Approve");
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"972841"})
    @Test(priority = 1, description = "TUnit Turn Details - Approve Unit Turn on Unit Turn Details Page")
    public void TB_972841() throws InterruptedException {
        AtuReports.setTestCaseId("972841");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");

        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.sleep();
        turnBoardPage.selectSemester(season);
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.selectStatus("Unscheduled");
        turnBoardPage.selectMaxRowsPerPage();
        turnBoardPage.unitNumber();
        turnBoardPage.searchUnit();
        turnBoardPage.clickOverFlowOnUnit();
        turnBoardPage.selectAction("Approve Unit Turn");
        turnBoardPage.verifyPopUp("Approve Unit Turn. All turn tasks for this unit will be marked Approved. Approved and Canceled tasks will not be overriden. Do you want to approve this unit turn now?");
        turnBoardPage.verifyToastMessage("Success - Unit Turn Approved");
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.verifyStatus("Approved");
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"972842","1033703","975053","975050"})
    @Test(priority = 1, description = "Unit Turn Details - Cancel Unit Turn on Unit Turn Details Page")
    public void TB_972842() throws InterruptedException {
        AtuReports.setTestCaseId("972842");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");

        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.selectSemester(season);
        turnBoardPage.selectScheduled("Select All");
        //turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.selectStatus("Unscheduled");
        turnBoardPage.selectMaxRowsPerPage();
        turnBoardPage.sleep();
        turnBoardPage.unitNumber();
        turnBoardPage.searchUnit();
        turnBoardPage.clickOverFlowOnUnit();
        turnBoardPage.selectAction("Cancel Unit Turn");
        explicitWait(5);
        turnBoardPage.cancleAptTurnNotes.clear();
        turnBoardPage.cancleAptTurnNotes.sendKeys("Automation TC");
        turnBoardPage.cancelUnit("Duplicate request");
        turnBoardPage.verifyToastMessage("Turn Canceled");
        /*turnBoardPage.searchUnit();
        turnBoardPage.verifyStatus("Cancelled");*/
        turnBoardPage.Recover();
        turnBoardPage.verifyToastMessage("Request completed!");
        turnBoardPage.searchUnit();
        turnBoardPage.verifyStatus("Unscheduled");
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"972905","975051"})
    @Test(priority = 1, description = "Apartment Turn Details - Cancel Apartment Turn on Apartment Turn Details Page")
    public void TB_972905() throws InterruptedException {
        AtuReports.setTestCaseId("972905");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");
        String srNumber="00";
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.Wait();
        turnBoardPage.selectSemester(season);
        turnBoardPage.click(turnBoardPage.aptBtn,"Click on Apt button");
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.selectStatus("Unscheduled");
        turnBoardPage.selectMaxRowsPerPage();
        turnBoardPage.Wait();

        turnBoardPage.validateDynamicAptTable();
        turnBoardPage.sleep();
        turnBoardPage.searchUnit();


        turnBoardPage.click(turnBoardPage.unitLnk,"Click on the First Apartment Number");
        turnBoardPage.Wait();
        turnBoardPage.click(turnBoardPage.overFlowDetailsIcon,"");
        turnBoardPage.selectAction( "Cancel Apartment Turn");
        turnBoardPage.cancleAptTurnNotes.clear();
        turnBoardPage.cancleAptTurnNotes.sendKeys("Automation TC");
        turnBoardPage.cancelUnit("Duplicate request");
        turnBoardPage.verifyToastMessage("Turn Canceled");
        /*turnBoardPage.searchUnit();
        turnBoardPage.verifyStatus("Cancelled");*/
        turnBoardPage.RecoverApt();
        turnBoardPage.verifyToastMessage("Request completed!");
      /*  turnBoardPage.click(turnBoardPage.aptBtn,"Click on Apt button");
        turnBoardPage.searchUnit();
        turnBoardPage.verifyAptStatus("scheduled");*/
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"973933"})
    @Test(priority = 1, description = "[Unit View]Search turn tasks by Unit Number in Approved tab")
    public void TB_973933() throws InterruptedException {
        AtuReports.setTestCaseId("973933");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameShepard);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");
        explicitWait(3);
        turnBoardPage.clickOnApprovedTab();
        turnBoardPage.selectSemester(season);
        turnBoardPage.clickOnUnitViewToggle();
        turnBoardPage.searchByUnitNumber("101A");
        turnBoardPage.verifySearchByUnitDisplayed("101A","1 units found","Unit");
      /*  turnBoardPage.selectSemester("Summer 2024");
        turnBoardPage.verifyNoUnitsDisplayed("Unit");
        turnBoardPage.selectSemester(season);
        turnBoardPage.verifySearchByUnitDisplayed("101A","1 units found","Unit");*/
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"973934"})
    @Test(priority = 1, description = "[Apartment View] Search turn tasks by Unit Number in Approved tab")
    public void TB_973934() throws InterruptedException {
        AtuReports.setTestCaseId("973934");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameShepard);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");
        explicitWait(3);
        turnBoardPage.clickOnApprovedTab();
        turnBoardPage.selectSemester(season);
        turnBoardPage.clickOnApartmentViewToggle();
        turnBoardPage.selectSearchBy("Unit Number");
        turnBoardPage.searchByUnitNumber("104");
        turnBoardPage.verifySearchByUnitDisplayed("104","1 apartments found","Apartment");
       /* turnBoardPage.selectSemester("Summer 2024");
        turnBoardPage.verifyNoUnitsDisplayed("Apartment");
        turnBoardPage.selectSemester("Spring 2024");
        turnBoardPage.verifySearchByUnitDisplayed("2-102C1","1 apartments found","Apartment");*/
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"973935"})
    @Test(priority = 1, description = "[Apartment View] Search turn tasks by Apartment Number in Approved tab")
    public void TB_973935() throws InterruptedException {
        AtuReports.setTestCaseId("973935");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameShepard);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");
        explicitWait(3);
        turnBoardPage.clickOnApprovedTab();
        turnBoardPage.selectSemester(season);
        turnBoardPage.clickOnApartmentViewToggle();
        turnBoardPage.selectSearchBy("Apartment Number");
        turnBoardPage.searchByUnitNumber("201");
        turnBoardPage.verifySearchByUnitDisplayed("201","1 apartments found","Apartment");
       /* turnBoardPage.selectSemester("Summer 2024");
        turnBoardPage.verifyNoUnitsDisplayed("Apartment");
        turnBoardPage.selectSemester("Spring 2024");
        turnBoardPage.verifySearchByUnitDisplayed("201","1 apartments found","Apartment");*/
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1704574"})
    @Test(priority = 1, description = "[Apartment View] Search turn tasks by Unit Number in Active tab")
    public void TB_1704574() throws InterruptedException {
        AtuReports.setTestCaseId("1704574");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameShepard);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");
        explicitWait(3);
        turnBoardPage.isActiveTabSelected();
        turnBoardPage.selectSemester(season);
        turnBoardPage.clickOnApartmentViewToggle();
        turnBoardPage.selectSearchBy("Unit Number");
        turnBoardPage.searchByUnitNumber("102");
        turnBoardPage.verifySearchByUnitDisplayed("102","1 apartments found","Apartment");
    /*    turnBoardPage.selectSemester("Spring 2024");
        turnBoardPage.verifyNoUnitsDisplayed("Apartment");
        turnBoardPage.selectSemester("Summer 2024");
        turnBoardPage.verifySearchByUnitDisplayed("2-101B1","1 apartments found","Apartment");*/
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1704575"})
    @Test(priority = 1, description = "[Apartment View] Search turn tasks by Apartment Number in Active tab")
    public void TB_1704575() throws InterruptedException {
        AtuReports.setTestCaseId("1704575");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameShepard);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");
        explicitWait(8);
        turnBoardPage.isActiveTabSelected();
        turnBoardPage.selectSemester(season);
        turnBoardPage.clickOnApartmentViewToggle();
        turnBoardPage.selectSearchBy("Apartment Number");
        turnBoardPage.searchByUnitNumber("202");
        turnBoardPage.verifySearchByUnitDisplayed("202","1 apartments found","Apartment");
      /*  turnBoardPage.selectSemester("Spring 2024");
        turnBoardPage.verifyNoUnitsDisplayed("Apartment");
        turnBoardPage.selectSemester(season);
        turnBoardPage.verifySearchByUnitDisplayed("202","1 apartments found","Apartment");*/
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1704572"})
    @Test(priority = 1, description = "[Apartment View] Search turn tasks by Apartment Number in Active tab")
    public void TB_1704572() throws InterruptedException {
        AtuReports.setTestCaseId("1704572");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameShepard);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");
        explicitWait(3);
        turnBoardPage.isActiveTabSelected();
        turnBoardPage.selectSemester(season);
        turnBoardPage.searchByUnitNumber("202A");
        turnBoardPage.verifySearchByUnitDisplayed("202A","1 units found","Unit");
        turnBoardPage.verifyUnitTaskCardOptions();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1341369"})
    @Test(priority = 1, description = "Set Turn Board module as the default page in RPF")
    public void TB_1341369() throws InterruptedException {
        AtuReports.setTestCaseId("1341369");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        turnBoardPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.verifyDropdownToggle("Turn Board");
        leftMenu.clickOnTurnBoardIcon();
        turnBoardPage.makeTurnBoardDefaultPage();
        turnBoardPage.validateDefaultPage();
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        makeReadyBoardPage.validateDefaultPage();
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"973954"})
    @Test(priority = 1, description = "Edit Task Details - Edit/ Remove the Notes")
    public void TB_973954() throws InterruptedException {
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");
        explicitWait(5);
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Completed");
        turnBoardPage.click(turnBoardPage.taskStatusDropDown,"Clicked on Task Status dropdown");
       // turnBoardPage.clickTab();
        explicitWait(5);
        turnBoardPage.clickEditTaskDetails();
        explicitWait(5);
        String unitNumber = turnBoardPage.getUnitNumberFromHeader();
        explicitWait(5);
        turnBoardPage.editTaskDetailsNotes.clear();
        turnBoardPage.editTaskDetailsNotes.sendKeys("Automation TC");
        turnBoardPage.click(turnBoardPage.scheduleTaskSubmitButton,"Clicked on Submit Button");
        turnBoardPage.verifyToastMessage("TurnTask details updated successfully.");
        explicitWait(5);
        turnBoardPage.searchByUnitNumber(unitNumber);
        explicitWait(5);
        turnBoardPage.clickViewTaskDetails();
        turnBoardPage.click(turnBoardPage.viewTaskDetailsActivityTab,"Clicked on Activity Tab");
        explicitWait(5);
        turnBoardPage.verifyActivityEntryCreated(userNameAut,"Completed","Completed","Updated by user.");
        explicitWait(5);
        turnBoardPage.click(turnBoardPage.viewTaskDetailsCloseButton,"");
        explicitWait(5);
        turnBoardPage.searchByUnitNumber(unitNumber);
        explicitWait(5);
        turnBoardPage.clickEditTaskDetails();
        explicitWait(5);
        turnBoardPage.validateNotesCommentIsDisplayed("Automation TC");
        turnBoardPage.editTaskDetailsNotes.clear();
        turnBoardPage.click(turnBoardPage.scheduleTaskSubmitButton,"Clicked on Submit Button");
        turnBoardPage.verifyToastMessage("TurnTask details updated successfully.");
        explicitWait(5);
        turnBoardPage.searchByUnitNumber(unitNumber);
        explicitWait(5);
        turnBoardPage.clickViewTaskDetails();
        turnBoardPage.click(turnBoardPage.viewTaskDetailsActivityTab,"Clicked on Activity Tab");
        explicitWait(5);
        turnBoardPage.verifyActivityEntryCreated(userNameAut,"Completed","Completed","Updated by user.");
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1033704"})
    @Test(priority = 2, description = "Recover - Recover a Multiple canceled Units")
    public void TB_1033704() throws InterruptedException {
        AtuReports.setTestCaseId("1033704");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.selectSemester(season);
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.selectStatus("Unscheduled");
        turnBoardPage.selectMaxRowsPerPage();
        turnBoardPage.sleep();
        List<String> units = turnBoardPage.getMultipleUnitNumbers(2);
        String unit1 = units.get(0);
        String unit2 = units.get(1);

        turnBoardPage.searchUnitWithParam(unit1);
        turnBoardPage.clickOverFlowOnUnit();
        turnBoardPage.selectAction("Cancel Unit Turn");
        explicitWait(5);
        turnBoardPage.cancleAptTurnNotes.clear();
        turnBoardPage.cancleAptTurnNotes.sendKeys("Automation TC");
        turnBoardPage.cancelUnit("Duplicate request");
        turnBoardPage.verifyToastMessage("Success - Unit Turn Canceled");

        turnBoardPage.searchUnitWithParam(unit2);
        turnBoardPage.clickOverFlowOnUnit();
        turnBoardPage.selectAction("Cancel Unit Turn");
        explicitWait(5);
        turnBoardPage.cancleAptTurnNotes.clear();
        turnBoardPage.cancleAptTurnNotes.sendKeys("Automation TC");
        turnBoardPage.cancelUnit("Duplicate request");
        turnBoardPage.verifyToastMessage("Success - Unit Turn Canceled");

        turnBoardPage.RecoverMultipleUnits(unit1,unit2);
        turnBoardPage.verifyToastMessage("Request completed!");
        turnBoardPage.searchUnitWithParam(unit1);
        turnBoardPage.verifyAptStatus("Unscheduled");
        explicitWait(5);
        turnBoardPage.searchUnitWithParam(unit2);
        turnBoardPage.verifyAptStatus("Unscheduled");
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1033707"})
    @Test(priority = 2, description = "Recover Multiple Aparments")
    public void TB_1033707() throws InterruptedException {
        AtuReports.setTestCaseId("1033707");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");
        String srNumber="00";
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.Wait();
        turnBoardPage.selectSemester(season);
        turnBoardPage.click(turnBoardPage.aptBtn,"Click on Apt button");
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.selectStatus("Unscheduled");
        turnBoardPage.selectMaxRowsPerPage();
        turnBoardPage.Wait();
        ArrayList<String> units = turnBoardPage.validateDynamicAptTableAndGetMultipleUnits(2);
        String firstUnit = units.get(0);
        String secondUnit = units.get(1);
        turnBoardPage.sleep();
        turnBoardPage.searchUnitWithParam(firstUnit);

        turnBoardPage.clickOverFlowOnUnit();
        turnBoardPage.selectAction("Cancel Apartment Turn");
        turnBoardPage.cancelUnit("Duplicate request");
        turnBoardPage.verifyToastMessage("Turn Canceled");
        turnBoardPage.sleep();

        turnBoardPage.searchUnitWithParam(secondUnit);
        turnBoardPage.clickOverFlowOnUnit();
        turnBoardPage.selectAction("Cancel Apartment Turn");
        turnBoardPage.cancelUnit("Duplicate request");
        turnBoardPage.verifyToastMessage("Turn Canceled");

        turnBoardPage.recoverMultipleApts(firstUnit,secondUnit);
        turnBoardPage.verifyToastMessage("Request completed!");
        turnBoardPage.searchUnitWithParam(firstUnit);
        turnBoardPage.verifyAptStatus("Unscheduled");
        explicitWait(5);
        turnBoardPage.searchUnitWithParam(secondUnit);
        turnBoardPage.verifyAptStatus("Unscheduled");
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1034568"})
    @Test(priority = 2, description = "Edit Task Details - Populate WorkGroup only on Unit view > Turn task 3-dotted menu > Edit Task Details")
    public void TB_1034568() throws InterruptedException {
        AtuReports.setTestCaseId("1034568");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");

        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.selectSemester(season);
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.selectMaxRowsPerPage();
        turnBoardPage.sleep();
        turnBoardPage.clickEditTaskDetails();
        explicitWait(5);
        String unitNumber = turnBoardPage.getUnitNumberFromHeader();

        explicitWait(5);
        turnBoardPage.selectDropDown(turnBoardPage.editTaskDetailsWorkGroupDropdown,turnBoardPage.editTaskDetailsWorkGroupDropdownOptions,"Maint tech 1");
        explicitWait(5);
//        turnBoardPage.selectDropDown(turnBoardPage.editTaskDetailsTechnicianDropdown,turnBoardPage.editTaskDetailsTechnicianDropdownOptions,"Bob Smith");
        explicitWait(5);
        turnBoardPage.click(turnBoardPage.scheduleTaskSubmitButton,"clicked on submit button");
        turnBoardPage.verifyToastMessage("TurnTask details updated successfully.");
        explicitWait(5);
        turnBoardPage.searchByUnitNumber(unitNumber);
        explicitWait(5);
        ValidateData("Validate Workgroup label is displayed on Turn task tile","true",String.valueOf(!turnBoardPage.unitViewTileWorkGroupLable.getText().trim().isEmpty()));
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"973953"})
    @Test(priority = 2, description = "Schedule Task - Add Notes on a Turn Task")
    public void TB_973953() throws InterruptedException {
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");
        explicitWait(5);
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Unscheduled");
        turnBoardPage.clickTab();
        explicitWait(5);
        turnBoardPage.selectMaxRowsPerPage();
        explicitWait(5);
        turnBoardPage.clickScheduleTask();
        explicitWait(5);
        String unitNumber = turnBoardPage.getUnitNumberFromHeader();
        String col = turnBoardPage.getTurnTasksColoumn();
        System.out.println(unitNumber+" "+col);
        explicitWait(5);
        turnBoardPage.editTaskDetailsNotes.clear();
        turnBoardPage.editTaskDetailsNotes.sendKeys("Automation TC");
        turnBoardPage.click(turnBoardPage.scheduleTaskSubmitButton,"Clicked on Submit Button");
        turnBoardPage.verifyToastMessage("TurnTask details updated successfully.");
        explicitWait(5);
        turnBoardPage.searchByUnitNumber(unitNumber);
        explicitWait(5);
        turnBoardPage.clickViewTaskDetailsForSpecificColoumn(col);
        explicitWait(5);
        ValidateData("Verify Notes","true",String.valueOf(turnBoardPage.viewTaskDetailsGeneralTabNotes.isDisplayed()));
        turnBoardPage.click(turnBoardPage.viewTaskDetailsActivityTab,"Clicked on Activity Tab");
        explicitWait(5);
        turnBoardPage.verifyActivityEntryCreated("automation rpf","Modified","In progress","Updated by user");

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1034570"})
    @Test(priority = 2, description = "Edit Task Details - Populate WorkGroup and Technician on Unit view > Turn task 3-dotted menu > Edit Task Details")
    public void TB_1034570() throws InterruptedException {
        AtuReports.setTestCaseId("1034570");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.selectSemester(season);
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.selectMaxRowsPerPage();
        turnBoardPage.sleep();
        turnBoardPage.clickEditTaskDetails();
        explicitWait(5);
        String unitNumber = turnBoardPage.getUnitNumberFromHeader();
        String col = turnBoardPage.getTurnTasksColoumn();
        explicitWait(5);
        turnBoardPage.selectDropDown(turnBoardPage.editTaskDetailsWorkGroupDropdown,turnBoardPage.editTaskDetailsWorkGroupDropdownOptions,"Maint tech 1");
        explicitWait(5);
        turnBoardPage.selectDropDown(turnBoardPage.editTaskDetailsTechnicianDropdown,turnBoardPage.editTaskDetailsTechnicianDropdownOptions,"Bob Smith");
        explicitWait(5);
        turnBoardPage.click(turnBoardPage.scheduleTaskSubmitButton,"clicked on submit button");
        turnBoardPage.verifyToastMessage("TurnTask details updated successfully.");
        explicitWait(5);
        turnBoardPage.searchByUnitNumber(unitNumber);
        explicitWait(5);
        turnBoardPage.clickViewTaskDetailsForSpecificColoumn(col);
        ValidateData("Validate Technician name is displayed on Turn task tile","true",String.valueOf(!turnBoardPage.viewTaskDetailsGeneralWorkGroup.getText().trim().isEmpty()));
        explicitWait(2);
        turnBoardPage.click(turnBoardPage.viewTaskDetailsGeneralCloseButton,"Clicked Close");
        explicitWait(5);
        turnBoardPage.click(turnBoardPage.unitViewTileWorkGroupLable,"Clicked on Technician Name");
        explicitWait(5);
        Assert.assertTrue(turnBoardPage.technicianKpiAside.isDisplayed(),"Technician KPI aside did not open");
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1034578"})
    @Test(priority = 2, description = "Edit Task Details - Update Scheduled date on Unit view > Turn task 3-dotted menu > Edit Task Details")
    public void TB_1034578() throws InterruptedException {
        AtuReports.setTestCaseId("1034578");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");

        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        turnBoardPage.selectSemester(season);
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.selectMaxRowsPerPage();
        turnBoardPage.clickEditTaskDetails();
        explicitWait(5);
        String unitNumber = turnBoardPage.getUnitNumberFromHeader();
        String col = turnBoardPage.getTurnTasksColoumn();
        turnBoardPage.editScheduledDate(1);
        explicitWait(5);
        turnBoardPage.click(turnBoardPage.scheduleTaskSubmitButton,"Clicked Submit button");
        turnBoardPage.verifyToastMessage("TurnTask details updated successfully.");
        explicitWait(5);
        turnBoardPage.searchByUnitNumber(unitNumber);
            turnBoardPage.clickViewTaskDetailsForSpecificColoumn(col);
        turnBoardPage.verifyTurnTaskStatusInGeneralTab("Scheduled");
        ValidateData("Verify Scheduled date","true",String.valueOf(turnBoardPage.viewTaskDetailsGeneralTabScheduledDate.isDisplayed()));
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1034580"})
    @Test(priority = 2, description = "Edit Task Details - Populate Completed date on Unit view > Turn task 3-dotted menu > Edit Task Details")
    public void TB_1034580() throws InterruptedException {
        AtuReports.setTestCaseId("1034580");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);

        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");

        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);

        turnBoardPage.selectSemester(season);
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.selectMaxRowsPerPage();
        turnBoardPage.sleep();
        turnBoardPage.clickEditTaskDetails();
        explicitWait(5);
        String unitNumber = turnBoardPage.getUnitNumberFromHeader();
        String col = turnBoardPage.getTurnTasksColoumn();
        explicitWait(5);
        ValidateData("Verify Completed Date field is disabled","false",String.valueOf(turnBoardPage.editTaskDetailsCompletedDate.isEnabled()));
        turnBoardPage.selectDropDown(turnBoardPage.scheduleTaskTaskStatusDropdown,turnBoardPage.scheduleTaskTaskStatusDropdownOptions,"Completed - Approve");
        explicitWait(5);
        ValidateData("Verify Completed Date field is enabled","true",String.valueOf(turnBoardPage.editTaskDetailsCompletedDate.isEnabled()));
        explicitWait(5);
        turnBoardPage.editCompletedDate(-1);
        turnBoardPage.click(turnBoardPage.scheduleTaskSubmitButton,"Clicked Submit button");
        turnBoardPage.verifyToastMessage("TurnTask details updated successfully.");
        explicitWait(5);
        turnBoardPage.selectScheduled("Scheduled");
        explicitWait(5);
        turnBoardPage.selectStatus("Completed");
        turnBoardPage.searchByUnitNumber(unitNumber);
        turnBoardPage.clickViewTaskDetailsForSpecificColoumn(col);
        turnBoardPage.verifyTurnTaskStatusInGeneralTab("Completed - Approve");
        ValidateData("Verify Scheduled date ","true",String.valueOf(turnBoardPage.viewTaskDetailsGeneralTabCompletedDate.isDisplayed()));
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1034582"})
    @Test(priority = 2, description = "Edit Task Details - Populate Approved date on Unit view > Turn task 3-dotted menu > Edit Task Details")
    public void TB_1034582() throws InterruptedException {
        AtuReports.setTestCaseId("1034582");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");

        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);

        turnBoardPage.selectSemester(season);
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.selectMaxRowsPerPage();
        turnBoardPage.sleep();
        turnBoardPage.clickEditTaskDetails();
        explicitWait(5);
        String unitNumber = turnBoardPage.getUnitNumberFromHeader();
        String col = turnBoardPage.getTurnTasksColoumn();
        explicitWait(5);
        ValidateData("Verify Completed Date field is disabled","false",String.valueOf(turnBoardPage.editTaskDetailsApprovedDate.isEnabled()));
        turnBoardPage.selectDropDown(turnBoardPage.scheduleTaskTaskStatusDropdown,turnBoardPage.scheduleTaskTaskStatusDropdownOptions,"Approved");
        explicitWait(5);
        ValidateData("Verify Completed Date field is enabled","true",String.valueOf(turnBoardPage.editTaskDetailsApprovedDate.isEnabled()));
        explicitWait(5);
        turnBoardPage.editApprovedDate(-1);
        turnBoardPage.click(turnBoardPage.scheduleTaskSubmitButton,"Clicked Submit button");
        turnBoardPage.verifyToastMessage("TurnTask details updated successfully.");
        explicitWait(5);
        turnBoardPage.selectScheduled("Scheduled");
        explicitWait(5);
        turnBoardPage.selectStatus("Approved");
        turnBoardPage.searchByUnitNumber(unitNumber);
        turnBoardPage.clickViewTaskDetailsForSpecificColoumn(col);
        turnBoardPage.verifyTurnTaskStatusInGeneralTab("Approved");
        ValidateData("Verify Scheduled date ","true",String.valueOf(turnBoardPage.viewTaskDetailsGeneralTabApprovedDate.isDisplayed()));
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1034585"})
    @Test(priority = 2, description = "Edit Task Details - Populate Canceled date on Unit view > Turn task 3-dotted menu > Edit Task Details")
    public void TB_1034585() throws InterruptedException {
        AtuReports.setTestCaseId("1034585");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");

        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);

        turnBoardPage.selectSemester(season);
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.selectMaxRowsPerPage();
        turnBoardPage.sleep();
        turnBoardPage.clickEditTaskDetails();
        explicitWait(5);
        String unitNumber = turnBoardPage.getUnitNumberFromHeader();
        String col = turnBoardPage.getTurnTasksColoumn();
        explicitWait(5);
        ValidateData("Verify Completed Date field is disabled","false",String.valueOf(turnBoardPage.editTaskDetailsCancledDate.isEnabled()));
        turnBoardPage.selectDropDown(turnBoardPage.scheduleTaskTaskStatusDropdown,turnBoardPage.scheduleTaskTaskStatusDropdownOptions,"Canceled");
        explicitWait(5);
        ValidateData("Verify Completed Date field is enabled","true",String.valueOf(turnBoardPage.editTaskDetailsCancledDate.isEnabled()));
        explicitWait(5);
        turnBoardPage.editCanceledDate(-1);
        turnBoardPage.click(turnBoardPage.scheduleTaskSubmitButton,"Clicked Submit button");
        turnBoardPage.verifyToastMessage("TurnTask details updated successfully.");
        explicitWait(5);
        turnBoardPage.selectScheduled("Scheduled");
        explicitWait(5);
        turnBoardPage.selectStatus("Canceled");
        turnBoardPage.searchByUnitNumber(unitNumber);
        turnBoardPage.clickViewTaskDetailsForSpecificColoumn(col);
        ValidateData("Verify Scheduled date","true",String.valueOf(turnBoardPage.viewTaskDetailsGeneralTabCanceledDate.isDisplayed()));
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1034723","1034726"})
    @Test(priority = 2, description = "[TB] Schedule Move out Inspection Task - Populate Scheduled date on Unit View with Comments")
    public void TB_1034723() throws InterruptedException {
        AtuReports.setTestCaseId("1034723");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TurnBoardPage turnBoardPage = getPageFactory().getPageObject(TurnBoardPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        topMenu.selectPropertyFromPropertySelectorFromScript(prop);
        leftMenu.clickAndSwitchToLeftMenu("Turn Board");

        //Selecting the Unscheduled status in Task Status dropdown
        turnBoardPage.selectScheduled("Select All");
        turnBoardPage.selectStatus("Unscheduled");
        turnBoardPage.clickTab();
        explicitWait(5);

        //setting the count of rows to display on the turn board landing page
        turnBoardPage.selectMaxRowsPerPage();
        explicitWait(5);

        int colIndex = turnBoardPage.fetchAllHeaderNames("Move-Out Inspection");
        String unitNumber = turnBoardPage.getUnitNumberForTaskByColumnAndStatus("Move-Out Inspection", String.valueOf(colIndex),"Unscheduled");
        turnBoardPage.searchByUnitNumber(unitNumber);
        explicitWait(5);
        //clicking on the action button for the specific task card based on the column index
        turnBoardPage.clickActionButton(colIndex);

        turnBoardPage.selectAction("Schedule");
        explicitWait(5);

        String asidePanelUnitNumber= turnBoardPage.getScheduleInspectionAsidePanelUnitNumber();
        ValidateData("Verify the unit number in the schedule inspection aside panel is correct","Unit "+unitNumber,asidePanelUnitNumber);

        //capturing error message when we try to save the schedule inspection aside panel without entering the required fields
        turnBoardPage.clickScheduleInspectionSAVEBtn();
        String fieldRequired= turnBoardPage.asidePanelScheduleDateError.getText();
        ValidateData("Verify error message when scheduled date is not selected","This field is required",fieldRequired);

        // Entering the schedule date
        String inputDate= turnBoardPage.editScheduledDateInScheduleInspectionAsidePanel(2);
        //Entering the comments in the aside panel
        String inputNotes = turnBoardPage.clearAndEnterScheduleInspectionNotes("Automation TC");
        turnBoardPage.clickScheduleInspectionSAVEBtn();
        turnBoardPage.verifyToastMessage("Task updated.");

        //unselect the unscheduled & Checking for the scheduled status in the task details page
        turnBoardPage.selectScheduled("Unscheduled");
        turnBoardPage.selectStatus("Scheduled");
        turnBoardPage.clickTab();
        explicitWait(5);

        turnBoardPage.searchByUnitNumber(unitNumber);
        explicitWait(5);

        //verifying the status of the task on the turn board landing page for a specific unit number
        turnBoardPage.verifySearchByUnitDisplayed(unitNumber,"1 units found","Unit");
        turnBoardPage.verifyStatus("Scheduled");

        //Clicking on VIEW inspection details
        turnBoardPage.clickActionButton(colIndex);

        turnBoardPage.selectAction("View Inspection Details");
        explicitWait(5);


        //Validating the scheduled date in the inspection details page
        String checklistHeader = turnBoardPage.getInspectionTaskScheduleHeader();
        ValidateData("Verify the scheduled date in the inspection details page","Move-Out Inspection Checklist Unit "+unitNumber,checklistHeader);

        String scheduleDate= turnBoardPage.getViewInspectionTaskDetailsGeneralTabScheduledDate.getText().trim();
        ValidateData("Verify the scheduled date in the inspection details page is same as the input date",inputDate,scheduleDate);

        String notesInInspectionDetails= turnBoardPage.getViewInspectionTaskDetailsNotes.getText().trim();
        ValidateData("Verify the notes in the inspection details page is same as the input notes",inputNotes,notesInInspectionDetails);

        //close the inspection details page and navigate back to the turn board landing page
        turnBoardPage.click(turnBoardPage.btnCloseInTaskDetailsGeneralTabScheduledDate,"clicked on close button in inspection details page");
        explicitWait(5);

        //update the scheduled date to a different date and validate the updated date in the inspection details page
        turnBoardPage.clickActionButton(colIndex);
        turnBoardPage.selectAction("Edit Schedule");
        explicitWait(5);

        String updatedInputDate = turnBoardPage.validateHeaderAndUpdateDateInEditScheduleAsidePanel("Edit Schedule",1);
        String updatedNotes = turnBoardPage.clearAndEnterEditScheduleInspectionComment("Updating the schedule date - Automation TC");
        turnBoardPage.btnEditScheduleAsideSave();
        turnBoardPage.verifyToastMessage("Task updated.");
        //verifying the updated scheduled date in the inspection details page
        turnBoardPage.clickActionButton(colIndex);
        turnBoardPage.selectAction("View Inspection Details");
        explicitWait(5);

        String checklistHeader2 = turnBoardPage.getInspectionTaskScheduleHeader();
        ValidateData("Verify the scheduled date in the inspection details page","Move-Out Inspection Checklist Unit "+unitNumber,checklistHeader2);

        String scheduleDate2= turnBoardPage.getViewInspectionTaskDetailsGeneralTabScheduledDate.getText().trim();
        ValidateData("Verify the scheduled date in the inspection details page is same as the input date",updatedInputDate,scheduleDate2);

        String notesInInspectionDetails2= turnBoardPage.getViewInspectionTaskDetailsNotes.getText().trim();
        ValidateData("Verify the notes in the inspection details page is same as the input notes",updatedNotes,notesInInspectionDetails2);
    }
}
