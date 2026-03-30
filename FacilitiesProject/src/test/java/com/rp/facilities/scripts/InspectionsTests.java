package com.rp.facilities.scripts;

import com.rp.automation.framework.annotations.AzureTestCaseId;
import com.rp.automation.framework.reports.AtuReports;
import com.rp.automation.framework.util.DBUtil;
import com.rp.facilities.base.BaseTest;
import com.rp.facilities.pages.*;
import org.openqa.selenium.WebElement;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.*;


import static com.rp.automation.framework.webdriver.Page.explicitWait;
import static com.rp.facilities.base.BasePage.ValidateData;
import static com.rp.facilities.base.BasePage.userNameAut;

public class InspectionsTests extends BaseTest {


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"791898"})
    @Test(priority = 1, description = "[Bldg ON] Find by Unit number using the Basic Find ")
    public void Ins_791898() throws InterruptedException {
        AtuReports.setTestCaseId("791898");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.searchInspection("Unit Number", "10");

        inspectionsPage.validateDynamicTable("2", "10");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"791950"})
    @Test(priority = 1, description = "[Bldg ON] Create a non-recurring Unit type inspection for an Occupied unit -  Inspection checklist Type ")
    public void Ins_791950() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("791950");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameReilly);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", chkName, "1", "104 - Heather Watson", "Once");
        inspectionsPage. clickToast();
        String no=inspectionsPage.requestNumber();
        // inspectionsPage.colorValidation("Scheduled");
        inspectionsPage.clickActivityTab("Scheduled");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"806117"})
    @Test(priority = 1, description = "Cancel a non-recurring Unit inspection - Inspection type")
    public void Ins_806117() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("806117");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        String insNumber = "00";
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", chkName, "1", "105", "Once");
        inspectionsPage.clickToast();
        insNumber=inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();

        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.cancelInspection("Cancel Inspection", insNumber, "Y", "NA");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"791954","791898"})
    @Test(priority = 1, description = "Create a recurring Common area type inspection - Standard checklist type - Repeat on a specific date Monthly")
    public void Ins_791954() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("791954");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");


        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);

        inspectionsPage.searchInspection("Unit Number", "10");

        inspectionsPage.validateDynamicTable("2", "10");

        inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Standard", "HVAC Inspection", "Clubhouse", "Maint tech 2", "Adam Smith", "Monthly");
        inspectionsPage.clickToast();
        inspectionsPage.sleep();
        // inspectionsPage.colorValidation("Dispatched");
        inspectionsPage.clickActivityTab("Dispatched");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"831137"})
    @Test(priority = 1, description = "Dispatch a scheduled Inspection")
    public void Ins_831137() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("831137");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", chkName, "1", "105", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();

        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.dispatchInspection("Dispatch Inspection", "Maint tech 2", techSmith,insNumber);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1446725"})
    @Test(priority = 1, description = "Create a non-recurring Asset type inspection - Custom checklist type")
    public void Ins_1446725() throws InterruptedException {
        AtuReports.setTestCaseId("1446725");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createAssetInspection("","Asset Inspection", "Custom", chkName, "1", "103", "Once", "Appliance", "Dry-103-Clothes dryer", "schedule");
        //inspectionsPage.colorValidation("Scheduled");
        inspectionsPage.clickActivityTab("Scheduled");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"810926"})
    @Test(priority = 1, description = "Complete a non-recurring Unit Inspection type assigned to an occupied Unit")
    public void Ins_810926() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("810926");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", chkName, "1", name2, "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.clickOnInsTimeWorkedTab();
        inspectionsPage.clickOnAddTime();
        inspectionsPage.addTimeWork(group, "Any technician");
        explicitWait(2);
        inspectionsPage.addTechnician(techSmith);
        inspectionsPage.addNotes("Test Note");
        inspectionsPage.actualTimeWorked("1", "30");
        inspectionsPage.submitTimeWorked();
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.Wait();
        inspectionsPage.clickOnCheckList("Scheduled", "Dispatch Inspection", "Maint tech 2", techSmith);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1102988"})
    @Test(priority = 1, description = "Cancel recurring inspections from Bulk Cancel using \"Cancel this event only\"")
    public void Ins_1102988() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1102988");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        String insNumber = "000";
        String insNumber1 = "000";
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Standard", "HVAC Inspection", "Building 1", "Maint tech 2", techSmith, "Monthly");
        inspectionsPage.selectSearchType("Inspection Number");
        insNumber = inspectionsPage.readInspectionNumber();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Standard", "HVAC Inspection", "Building 1", "Maint tech 2", techSmith, "Monthly");
        inspectionsPage.selectSearchType("Inspection Number");
        insNumber1 = inspectionsPage.readInspectionNumber();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectCheckbox(insNumber);
        inspectionsPage.selectCheckbox(insNumber1);
        inspectionsPage.clickBulkCancel();
        inspectionsPage.clickBulkCancelInspection();
        inspectionsPage.sleep();
        inspectionsPage.sleep();
        inspectionsPage.selectCheckbox(insNumber.substring(0, insNumber.length() - 1) + "2");
        inspectionsPage.selectCheckbox(insNumber1.substring(0, insNumber1.length() - 1) + "2");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1446728"})
    @Test(priority = 1, description = "Add Bill back on a checklist item")
    public void Ins_1446728() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1446728");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", chkName, "2", "206 - Sarah Davis", "Monthly");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.clickCheckList("Scheduled", "Dispatch Inspection", "Maint tech 2", techSmith,insNumber);
        inspectionsPage.addBillBack("Bill Back", "Replaced dryer", "DAMAGES", "Sarah Davis");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063603"})
    @Test(priority = 1, description = "Dispatch a scheduled Inspection")
    public void Ins_1063603() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063603");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", chkName, "1", "105", "Once");

        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.dispatchInspection("Dispatch Inspection", "Maint tech 2", techSmith,insNumber);
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063604"})
    @Test(priority = 1, description = "Cancel Non Recurring Unit Inspection")
    public void Ins_1063604() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063604");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        String insNumber = "00";
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", chkName, "1", "105", "Once");
        inspectionsPage.selectSearchType("Inspection Number");
        insNumber = inspectionsPage.readInspectionNumber();
        inspectionsPage.cancelInspection("Cancel Inspection", insNumber, "Y", "NA");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063605"})
    @Test(priority = 1, description = "Cancel a recurring unit inspection - one event only")
    public void Ins_1063605() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063605");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);

        inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Standard", "HVAC Inspection", "Exercise area", "Maint tech 2", techSmith, "Monthly");
        String insNumber = inspectionsPage.getInspectionNumber();
        //inspectionsPage.colorValidation("Dispatched");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.sleep();
        //inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.cancelInspection("Cancel Inspection", insNumber, "N", "this");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        insNumber = insNumber.substring(0, insNumber.length() - 1) + "2";
        explicitWait(5);
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(11);
        inspectionsPage.clickInsNumber();
        inspectionsPage.clickActivityTab("New");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063610"})
    @Test(priority = 1, description = "Cancel a recurring unit inspection - All Occurences")
    public void Ins_1063610() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063610");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);

        inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Standard", "HVAC Inspection", "Exercise area", "Maint tech 2", techSmith, "Monthly");
        String insNumber = inspectionsPage.getInspectionNumber();
        //inspectionsPage.colorValidation("Dispatched");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.sleep();
        inspectionsPage.cancelInspection("Cancel Inspection", insNumber, "N", "all");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        insNumber = insNumber.substring(0, insNumber.length() - 1) + "2";
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyNoRecord();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063613"})
    @Test(priority = 1, description = "Dispatch inspections in bulk - Status of inspection is Dispatched")
    public void Ins_1063613() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063613");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.clickFilterButton();
        inspectionsPage.selectOption("Dispatched");
        inspectionsPage.clickAllCheckBox();
        inspectionsPage.clickBulkDispatch();
        inspectionsPage.verifyToastMessage("One or more inspections selected are already dispatched.");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063616"})
    @Test(priority = 1, description = "Cancel inspections in bulk")
    public void Ins_1063616() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063616");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        String insNumber = "000";
        String insNumber1 = "000";
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        insNumber = inspectionsPage.InsNumbers();

        inspectionsPage.selectSearchType("Inspection Number");
        insNumber1 = inspectionsPage.InsNumber();
        System.out.println("num1" + insNumber);
        System.out.println("num11" + insNumber1);

        inspectionsPage.selectCheckbox(insNumber);
        inspectionsPage.selectCheckbox(insNumber1);
        inspectionsPage.clickBulkCancel();
        inspectionsPage.clickBulkCancelInspection();
//        inspectionsPage.ClickCompletedTab(insNumber,"Canceled");
//        inspectionsPage.ClickCompletedTab(insNumber1,"Canceled");
        inspectionsPage.click(inspectionsPage.dispatchCompletedTab, "");
        explicitWait(2);
        inspectionsPage.clickFilterButton();
        inspectionsPage.selectOption("Canceled");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyStatusInCompletedTab("Canceled",5);

        inspectionsPage.clickFilterButton();
        inspectionsPage.selectOption("Canceled");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.verifyStatusInCompletedTab("Canceled",5);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063618"})
    @Test(priority = 1, description = "Dispatch inspections in bulk")
    public void Ins_1063618() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063618");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        String insNumber = "000";
        String insNumber1 = "000";
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        /*inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", chkName, "1", "105", "Once");
        inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", chkName, "1", "105", "Once");
        inspectionsPage.sleep();
        inspectionsPage.clickActivityTab("Scheduled");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");*/
        inspectionsPage.clickFilterButton();
        inspectionsPage.selectOption("Scheduled");

        inspectionsPage.sleep();
        insNumber = inspectionsPage.InsNumbers();
        insNumber1 = inspectionsPage.InsNumber();

        inspectionsPage.selectCheckbox(insNumber);
        inspectionsPage.selectCheckbox(insNumber1);
        inspectionsPage.clickBulkDispatch();
        inspectionsPage.AssignTechnician("Maint tech 2", techSmith);
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyStatus("Dispatched", techSmith);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.verifyStatus("Dispatched", techSmith);


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063621"})
    @Test(priority = 1, description = "Inspection New SR - Create SR from Inspection assigned to Common Area - Custom type - Checklist item/subtask")
    public void Ins_1063621() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063621");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Custom", chkName, "Building", "Maint tech 2", techSmith, "Monthly");
        inspectionsPage.selectSearchType("Inspection Number");
        String insNumber = inspectionsPage.readInspectionNumber();
        inspectionsPage.InspectionValue(insNumber);
        //  inspectionsPage.DispatchChecklist("Scheduled","Dispatch Inspection","Maint tech 2",techSmith);
        String srNumber = inspectionsPage.AddServiceNumber("Custom", "New Service Request", "Common Area", "5");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        serviceRequestsPage.selectUnitNumber("Request Number", srNumber);

        //Click on 'Request Number'
        serviceRequestsPage.clickUnit();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063622"})
    @Test(priority = 1, description = "Inspection New SR - Create SR from Inspection assigned to an Occupied Unit - Standard type - Checklist item/subtask")
    public void Ins_1063622() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063622");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createInspectionWOTech("Unit Inspection", "Standard", "HVAC Inspection", "1", name1, "Once");
        inspectionsPage.selectSearchType("Inspection Number");
        String insNumber = inspectionsPage.readInspectionNumber();
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.DispatchChecklist("Scheduled", "Dispatch Inspection", "Maint tech 2", techSmith);
        String srNumber = inspectionsPage.AddServiceNumber("Standard", "New Service Request", "Unit", "5");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        serviceRequestsPage.selectUnitNumber("Request Number", srNumber);

        //Click on 'Request Number'
        serviceRequestsPage.clickUnit();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063623"})
    @Test(priority = 1, description = "Inspection New SR - Create SR from Inspection assigned to an Occupied Unit - Inspection type - Checklist item/subtask")
    public void Ins_1063623() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063623");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);

        inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", chkName, "1", name1, "Once");
        inspectionsPage.selectSearchType("Inspection Number");
        String insNumber = inspectionsPage.readInspectionNumber();
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.DispatchChecklist("Scheduled", "Dispatch Inspection", "Maint tech 2", techSmith);
        String srNumber = inspectionsPage.AddServiceNumber("Inspection", "New Service Request", "Unit", "6");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.selectUnitNumber("Request Number", srNumber);

        //Click on 'Request Number'
        serviceRequestsPage.clickUnit();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063651", "1965492"})
    @Test(priority = 1, description = "Complete Inspection assigned to Unit - Standard type - Frequency - Once")
    public void Ins_1063651() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063651");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);

        inspectionsPage.createInspectionWOTech("Unit Inspection", "Standard", "HVAC Inspection", "1", "103", "Once");
        inspectionsPage.selectSearchType("Inspection Number");
        String insNumber = inspectionsPage.readInspectionNumber();
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.clickOnInsTimeWorkedTab();
        inspectionsPage.clickOnAddTime();
        inspectionsPage.addTimeWork(group, "Any technician");
        explicitWait(2);
        inspectionsPage.addTechnician(techSmith);
        inspectionsPage.addNotes("Test Note");
        inspectionsPage.actualTimeWorked("1", "30");
        inspectionsPage.submitTimeWorked();
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnCheckList("Scheduled", "Dispatch Inspection", "Maint tech 2", techSmith);
        explicitWait(3);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(3);
        inspectionsPage.VerifyReOpenInspection("Re-open Inspection");
        inspectionsPage.VerifyReopenInspectionFields(insNumber, "1-103", "HVAC Inspection");
        inspectionsPage.click(inspectionsPage.reopenCancelBtn, "Clicked on Cancel Button in Reopen Section");
        inspectionsPage.VerifyReOpenInspection("Re-open Inspection");
        inspectionsPage.VerifyReopenInspectionFields(insNumber, "1-103", "HVAC Inspection");
        inspectionsPage.click(inspectionsPage.reopenSubmitBtn, "Clicked on Submit Button in Reopen Section");
        inspectionsPage.verifyToastMessage("Inspection Re-opened!");

        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyStatus("Dispatched", techSmith);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.VerifyOverFlowsAfterReOpenInspection();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063653"})
    @Test(priority = 1, description = "Complete Inspection assigned to Unit - Inspection type - Frequency - Once")
    public void Ins_1063653() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063653");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", chkName, "1", name2, "Once");
        inspectionsPage.selectSearchType("Inspection Number");
        String insNumber = inspectionsPage.readInspectionNumber();
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.clickOnInsTimeWorkedTab();
        inspectionsPage.clickOnAddTime();
        inspectionsPage.addTimeWork(group, "Any technician");
        explicitWait(2);
        inspectionsPage.addTechnician(techSmith);
        inspectionsPage.addNotes("Test Note");
        inspectionsPage.actualTimeWorked("1", "30");
        inspectionsPage.submitTimeWorked();
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        inspectionsPage.selectSearchType("Inspection Number");

        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnCheckList("Scheduled", "Dispatch Inspection", "Maint tech 2", techSmith);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063655"})
    @Test(priority = 1, description = "Complete Inspection assigned to Common Area - Custom type - Frequency - Once")
    public void Ins_1063655() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063655");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Custom", chkName, "Building 1", "Maint tech 2", techSmith, "Monthly");
         explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.CompleteCommonAreaCheckList(insNumber);
        explicitWait(3);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063683"})
    @Test(priority = 1, description = "Edit schedule details of an inspection")
    public void Ins_1063683() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063683");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);

        inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", chkName, "1", name1, "Once");
        inspectionsPage.selectSearchType("Inspection Number");
        String insNumber = inspectionsPage.readInspectionNumber();
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.DispatchChecklist("Scheduled", "Dispatch Inspection", "Maint tech 2", techSmith);
        String srNumber = inspectionsPage.AddServiceNumber("Inspection", "New Service Request", "Unit", "6");
        inspectionsPage.ClickOverFlow("Edit Schedule");
        inspectionsPage.EditSchedule("Maint tech 2", techSmith);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063629"})
    @Test(priority = 1, description = "Complete Inspection assigned to Unit - Standard type - Frequency - Once")
    public void Ins_1063629() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063629");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);

        inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", chkName, "1", "105", "Once");
        inspectionsPage.selectSearchType("Inspection Number");
        String insNumber = inspectionsPage.readInspectionNumber();
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.DispatchChecklist("Scheduled", "Dispatch Inspection", "Maint tech 2", techSmith);
        inspectionsPage.clickComments();
        inspectionsPage.Wait();
        inspectionsPage.ClickSaveCheckList();
        inspectionsPage.VerifyResponses();
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063636"})
    @Test(priority = 1, description = "Inspection Checklist - Add SR when there is already an existing SR")
    public void Ins_1063636() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063636");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);

        inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", "INSPECTION CPO2", "1", name1, "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();;
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.DispatchChecklist("Scheduled", "Dispatch Inspection", "Maint tech 2", techSmith);
        String srNumber = inspectionsPage.AddServiceNumber("Inspection", "New Service Request", "Unit", "6");
        srNumber = srNumber.substring(0, srNumber.length() - 1) + "2";
        inspectionsPage.AddServiceNumber1("New Service Request", "6", srNumber);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063687"})
    @Test(priority = 1, description = "Create a new unit type inspection event - Occupied unit -  Standard checklist Type")
    public void Ins_1063687() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063687");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);

        inspectionsPage.createInspectionWOTech("Unit Inspection", "Standard", "HVAC Inspection", "1", name1, "Once");
        inspectionsPage.selectSearchType("Inspection Number");
        String insNumber = inspectionsPage.readInspectionNumber();
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyHeaderValue("2", "1-104");
        inspectionsPage.VerifyHeaderValue("5", "Scheduled");
        inspectionsPage.VerifyHeaderValue("6", "Unassigned");
        inspectionsPage.VerifyHeaderValue("7", "HVAC Inspection");
        inspectionsPage.VerifyHeaderValue("8", "Once");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063688"})
    @Test(priority = 1, description = "Create a new unit type inspection event - Occupied unit - Custom checklist type")
    public void Ins_1063688() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063688");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        explicitWait(5);
        inspectionsPage.createInspectionWOTech("Unit Inspection", "Custom", chkName, "1", name1, "Once");
        explicitWait(3);
        inspectionsPage.selectSearchType("Inspection Number");
        String insNumber = inspectionsPage.readInspectionNumber();
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyHeaderValue("2", "1-104");
        inspectionsPage.VerifyHeaderValue("5", "Scheduled");
        inspectionsPage.VerifyHeaderValue("6", "Unassigned");
        inspectionsPage.VerifyHeaderValue("7", "CPO INSPECTION");
        inspectionsPage.VerifyHeaderValue("8", "Once");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063686"})
    @Test(priority = 1, description = "Add notes to inspector on Edit schedule page")
    public void Ins_1063686() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063686");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);

        inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", chkName, "1", name1, "Once");
        explicitWait(3);
        inspectionsPage.selectSearchType("Inspection Number");
        String insNumber = inspectionsPage.readInspectionNumber();
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.DispatchChecklist("Scheduled", "Dispatch Inspection", "Maint tech 2", techSmith);
        String srNumber = inspectionsPage.AddServiceNumber("Inspection", "New Service Request", "Unit", "6");
        inspectionsPage.ClickOverFlow("Edit Schedule");
        inspectionsPage.EditSchedule("Maint tech 2", techSmith);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1341361"})
    @Test(priority = 1, description = "Create Apartment Inspection - Apartment type Inspection Event")
    public void Ins_1341361() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1341361");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);

        inspectionsPage.createApartmentInspection("","Apartment Inspection", "Apartment", "apt", "101", "Once", "schedule");
        inspectionsPage.selectSearchType("Inspection Number");
        String insNumber = inspectionsPage.readInspectionNumber();
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyHeaderValue("2", "Apt 101");
        inspectionsPage.VerifyHeaderValue("5", "Scheduled");
        inspectionsPage.VerifyHeaderValue("6", "Unassigned");
        inspectionsPage.VerifyHeaderValue("7", "apt");
        inspectionsPage.VerifyHeaderValue("8", "Once");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063668"})
    @Test(priority = 1, description = "Compare 2 inspection checklists - Custom type - Assigned to a Unit")
    public void Ins_1063668() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063668");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Custom", chkName, "1", "105", "Once");
        String insNumber1 = inspectionsPage.getInspectionNumber();
        System.out.println(insNumber1);
        inspectionsPage.createInspection("Unit Inspection", "Custom", chkName, "1", "105", "Once");
        String insNumber2 = inspectionsPage.getInspectionNumber();
        System.out.println(insNumber2);
        inspectionsPage.compareInspections("Unit Inspection", "1", "105", "Custom", chkName, insNumber1, insNumber2, "notAssociated");
        inspectionsPage.compareInsWithDifferentChecklist("IN-226-1 Dispatched");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063710","1273888"})
    @Test(priority = 1, description = "Add a file on the Inspection General tab")
    public void Ins_1063710() throws Exception {
        AtuReports.setTestCaseId("1063710");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);

        inspectionsPage.createInspectionWithSpecificWgp("Unit Inspection", "Inspection", "pay", "1", "101 - Megan Tisdale", "Once", "Electrician", "Sam Williams");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();;
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.Wait();
        inspectionsPage.addFiles();
        inspectionsPage.sleep();
        inspectionsPage.clickFileOverFlow();
        inspectionsPage.selectAction("View File");
        inspectionsPage.SetWindow();
        inspectionsPage.clickFileOverFlow();
        inspectionsPage.selectAction("Delete File");

        inspectionsPage.addDocFiles();
        inspectionsPage.clickFileOverFlow();
        inspectionsPage.selectAction("View File");
        explicitWait(2);
        readWordFile("testdoc.docx");
        inspectionsPage.clickFileOverFlow();
        inspectionsPage.selectAction("Delete File");

        inspectionsPage.addJpgFiles();
        inspectionsPage.clickFileOverFlow();
        inspectionsPage.selectAction("View File");
        inspectionsPage.click(inspectionsPage.closeIcon, "");
        inspectionsPage.clickFileOverFlow();
        inspectionsPage.selectAction("Delete File");

        inspectionsPage.addPngFiles();
        inspectionsPage.clickFileOverFlow();
        inspectionsPage.selectAction("View File");
        inspectionsPage.click(inspectionsPage.closeIcon, "");
        inspectionsPage.clickFileOverFlow();
        inspectionsPage.selectAction("Delete File");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1341367"})
    @Test(priority = 1, description = "Set 'Inspections' module as the default page in RPF")
    public void Ins_1341367() throws InterruptedException {
        AtuReports.setTestCaseId("1341367");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        explicitWait(5);
        leftMenu.verifyDropdownToggle("Inspections");
        explicitWait(5);
        leftMenu.clickOnInspectionIcon();

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);

        inspectionsPage.makeInspectionDefaultPage();

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(5);
        inspectionsPage.validateDefaultPage();
        leftMenu.verifyDropdownToggle("Dashboard");
        explicitWait(5);
        leftMenu.clickOnDashboardIcon();
        dashBoardPage.makeDashboardDefaultPage();
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(5);
        dashBoardPage.validateDefaultPage();

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063640"})
    @Test(priority = 1, description = "Add Bill back on a checklist item")
    public void Ins_1063640() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063640");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", "pay", "2", "203 - Faye Evans", "Monthly");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
         inspectionsPage.clickCheckList("Scheduled", "Dispatch Inspection", "Maint tech 2", techSmith,insNumber);
        inspectionsPage.addBillBack("Bill Back", "Removed carpet", "DAMAGES", "Faye Evans");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063718"})
    @Test(priority = 1, description = "Active tab - Basic search functionality")
    public void Ins_1063718() throws InterruptedException {
        AtuReports.setTestCaseId("1063718");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.searchInspection("Unit Number", "10");

        inspectionsPage.validateDynamicTable("2", "10");

        inspectionsPage.searchInspection("Common Area", "Building");

        inspectionsPage.validateDynamicTable("2", "Building");

        inspectionsPage.searchInspection("Resident", "John Hayworth");
        inspectionsPage.validateResidentDynamicTable("1",7);

        inspectionsPage.searchInspection("Submitter", "automation rpf");
        inspectionsPage.validateSubmitterDynamicTable("1");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063733"})
    @Test(priority = 1, description = "Completed Tab - Basic search functionality")
    public void Ins_1063733() throws InterruptedException {
        AtuReports.setTestCaseId("1063733");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.click(inspectionsPage.dispatchCompletedTab, "Click on Completed tab");
        inspectionsPage.sleep();
      /*  inspectionsPage.searchInspection("Unit Number", "10");

        inspectionsPage.validateDynamicTable("2","10");*/

        inspectionsPage.searchInspection("Common Area", "Building 1");

        inspectionsPage.validateDynamicTable("2", "Building 1");

        inspectionsPage.searchInspection("Resident", "John Hayworth");
        inspectionsPage.validateResidentDynamicTable("1",7);

        inspectionsPage.searchInspection("Submitter", "automation rpf");
        inspectionsPage.validateSubmitterDynamicTable("1");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063722"})
    @Test(priority = 1, description = "Completed Tab - Advanced Filter search functionality")
    public void Ins_1063722() throws InterruptedException {
        AtuReports.setTestCaseId("1063722");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Cooper Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);


        String iD = leftMenu.getDateToday(prodDtFormat);
        System.out.println("ID" + iD);

        Object[] params = new Object[]{iD};
        DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
        ((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(serverDetails);
        List<Map<String, Object>> list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("insCreatedDate"), params);
        String totalRecords = list_DB.get(0).get("number").toString();
        System.out.println("total records" + totalRecords);

        explicitWait(8);
        inspectionsPage.ClickFilter();
        explicitWait(2);
        inspectionsPage.EnterCreatedDate();
        inspectionsPage.ClickApply();
        explicitWait(3);
        String count = inspectionsPage.rowCount();
        System.out.println(count);
         inspectionsPage.ValidateContainsData("Verify the inspection Created count w.r.to the DB & UI", count, totalRecords);

        dbutil = ((DBUtil) getContext().getBean("dbUtil"));
        ((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(serverDetails);
        list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("insCompDueDate"), params);
        totalRecords = list_DB.get(0).get("number").toString();
        System.out.println("total records Due" + totalRecords);

      /*  inspectionsPage.ClickFilter();

        inspectionsPage.EnterDueDate();
        count = inspectionsPage.rowCount();
        System.out.println(count);
        inspectionsPage.ValidateContainsData("Verify the inspection Due count w.r.to the DB & UI", count, totalRecords);*/

        dbutil = ((DBUtil) getContext().getBean("dbUtil"));
        ((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(serverDetails);
        list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("insCompScheduleDate"), params);
        totalRecords = list_DB.get(0).get("number").toString();
        System.out.println("total records" + totalRecords);

        inspectionsPage.ClickFilter();

        inspectionsPage.EnterScheduledDate();
        inspectionsPage.ClickApply();
        explicitWait(3);
        count = inspectionsPage.rowCount();
        System.out.println(count);
        inspectionsPage.ValidateContainsData("Verify the inspection Schedule Date count w.r.to the DB & UI", count, totalRecords);
        inspectionsPage.ClickFilter();
        inspectionsPage.SelectStatus("Dispatched");
        inspectionsPage.ClickApply();
        explicitWait(3);
        inspectionsPage.validateDynamicTable("5", "Dispatched");

        inspectionsPage.ClickFilter();
        inspectionsPage.SelectStatus("Scheduled");
        inspectionsPage.ClickApply();
        explicitWait(3);
        inspectionsPage.validateDynamicTable("5", "Scheduled");

      /*  inspectionsPage.ClickFilter();
        inspectionsPage.SelectLocation("1", "2");
        inspectionsPage.ClickApply();
        explicitWait(3);
        inspectionsPage.validateDynamicTable("2", "2");*/

        inspectionsPage.ClickFilter();
        inspectionsPage.SelectCommonArea("Clubhouse");
        inspectionsPage.ClickApply();
        explicitWait(3);
        inspectionsPage.validateDynamicTable("2", "Clubhouse");

        inspectionsPage.ClickFilter();
        inspectionsPage.SelectCheckList("Custom", "Asset Inspection");
        inspectionsPage.ClickApply();
        explicitWait(3);
        inspectionsPage.validateDynamicTable("7", "Asset Inspection");

     /*   inspectionsPage.ClickFilter();
        inspectionsPage.jsClick(inspectionsPage.photosChb,"");
        inspectionsPage.ClickApply();
        explicitWait(3);
        inspectionsPage.validateDynamicTable("7","Asset Inspection");*/
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063737"})
    @Test(priority = 1, description = "Completed Tab - Advanced Filter functionality")
    public void Ins_1063737() throws InterruptedException {
        AtuReports.setTestCaseId("1063737");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        explicitWait(8);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.click(inspectionsPage.dispatchCompletedTab, "");

        String iD = leftMenu.getDateToday(prodDtFormat);
        System.out.println("ID" + iD);


        Object[] params = new Object[]{iD};
        DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
        ((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(serverDetails1);
        List<Map<String, Object>> list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("insCompletedDueDate"), params);
        String totalRecords = list_DB.get(0).get("number").toString();
        System.out.println("total records" + totalRecords);

        inspectionsPage.ClickFilter();

        inspectionsPage.EnterDueDate();
        explicitWait(4);
        inspectionsPage.ClickApply();
        explicitWait(3);
        String count = inspectionsPage.rowCount();
        System.out.println("Row Count:"+count);
            inspectionsPage.ValidateContainsData("Verify the inspection Due count w.r.to the DB & UI", count, totalRecords);

        dbutil = ((DBUtil) getContext().getBean("dbUtil"));
        ((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(serverDetails1);
        list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("insCompletedScheduleDate"), params);
        totalRecords = list_DB.get(0).get("number").toString();
        System.out.println("total records" + totalRecords);

        inspectionsPage.ClickFilter();
        explicitWait(3);
        inspectionsPage.EnterScheduledDate1();
        explicitWait(3);
        inspectionsPage.ClickApply();
        explicitWait(3);
        count = inspectionsPage.rowCount();
        System.out.println("Scheduled rows count :"+count);
        inspectionsPage.ValidateContainsData("Verify the inspection Schedule Date count w.r.to the DB & UI", count, totalRecords);


        dbutil = ((DBUtil) getContext().getBean("dbUtil"));
        ((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(serverDetails1);
        list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("insCompletedDate"), params);
        totalRecords = list_DB.get(0).get("number").toString();
        System.out.println("total records" + totalRecords);

       /* inspectionsPage.ClickFilter();

        inspectionsPage.EnterCompletedDate();
        explicitWait(5);
        count = inspectionsPage.rowCount();
        System.out.println(count);
        inspectionsPage.ValidateContainsData("Verify the inspection Completed Date count w.r.to the DB & UI", count, totalRecords);
*/
        /*inspectionsPage.ClickFilter();
        inspectionsPage.SelectStatus("Completed");
        inspectionsPage.ClickApply();
        explicitWait(3);
        inspectionsPage.validateDynamicTable("5","Completed");*/

      /*  inspectionsPage.ClickFilter();
        inspectionsPage.SelectStatus("Scheduled");
        inspectionsPage.ClickApply();
        explicitWait(3);
        inspectionsPage.validateDynamicTable("5", "Scheduled");*/

        inspectionsPage.ClickFilter();
        inspectionsPage.SelectCommonArea("Clubhouse");
        inspectionsPage.ClickApply();
        explicitWait(3);
        inspectionsPage.validateDynamicTable("2", "Clubhouse");

        inspectionsPage.ClickFilter();
        inspectionsPage.SelectLocation("2", "203");
        inspectionsPage.ClickApply();
        explicitWait(3);
        inspectionsPage.validateDynamicTable("2", "2-203");

        inspectionsPage.ClickFilter();
        inspectionsPage.SelectCheckList("Custom", "INSPECTION CPO");
        inspectionsPage.ClickApply();
        explicitWait(3);
        inspectionsPage.validateDynamicTable("7", "INSPECTION CPO");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063569"})
    @Test(priority = 1, description = "View Task Details – Inspection Task - Time Worked Tab - Add Time")
    public void Ins_1063569() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063569");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Custom", chkName, "1", "103", "Once");
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.clickOnInsTimeWorkedTab();
        inspectionsPage.clickOnAddTime();
        inspectionsPage.addTimeWork(group, "Any technician");
        explicitWait(2);
        inspectionsPage.addTechnician(techSmith);
        inspectionsPage.addNotes("Test Note");
        inspectionsPage.actualTimeWorked("1", "30");
        inspectionsPage.submitTimeWorked();
        explicitWait(4);
        inspectionsPage.verifyActualTimeWorked("1:30");

        explicitWait(3);
        inspectionsPage.clickOnAddTime();
        inspectionsPage.addTimeWork(group, "Any technician");
        inspectionsPage.addTechnician(techSmith);
        inspectionsPage.addNotes("Test Note");
        inspectionsPage.actualDateTimeWorked();
        inspectionsPage.submitTimeWorked();
        explicitWait(4);
        inspectionsPage.verifyActualDateTimeWorked("0:30");
        explicitWait(3);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"791955"})
    @Test(priority = 1, description = "Create a new common area type inspection - Inspection checklist type")
    public void Ins_791955() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("791955");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        String[] insInfo = inspectionsPage.createCommonAreaInsWithFutureDueDate("Common Area Inspection", "Inspection", chkName, "Exercise area", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.verifyInspectionDetails(insInfo);
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.validateCreateInsActivityTab();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063619"})
    @Test(priority = 1, description = "[CreateSR on INS] Create SR from Inspection assigned to Common Area - Standard type - Checklist item/subtask")
    public void Ins_1063619() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063619");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Standard", "HVAC Inspection", "Executive offices", "Maint tech 2", techSmith, "Monthly");
        explicitWait(4);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.insChecklistPageDisplayed();

        String srNumber = inspectionsPage.AddSrToChecklist("Standard", "New Service Request", "Common Area", "5", 1);
        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", srNumber);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063620"})
    @Test(priority = 1, description = "[CreateSR on INS] Create SR from Inspection assigned to Common Area - Inspection type - Checklist item/subtask")
    public void Ins_1063620() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063620");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Inspection", "pay", "Executive offices", "Maint tech 2", techSmith, "Monthly");
        explicitWait(4);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.insChecklistPageDisplayed();
        String srNumber = inspectionsPage.AddSrToChecklist("Inspection", "New Service Request", "Common Area", "5", 1);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", srNumber);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063624"})
    @Test(priority = 1, description = "[createSR on INS] Create SR from Inspection assigned to an Occupied Unit - Custom type - Checklist item/subtask")
    public void Ins_1063624() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063624");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Custom", chkName, "1", "103", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        String srNumber = inspectionsPage.AddSrToChecklist("Custom", "New Service Request", "Unit", "5", 1);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", srNumber);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063625"})
    @Test(priority = 1, description = "[createSR on INS] Create SR from Inspection assigned to a Vacant Unit - Standard type - Checklist item/subtask")
    public void Ins_1063625() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063625");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Standard", "HVAC Inspection", "1", "103", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        String srNumber = inspectionsPage.AddSrToChecklist("Standard", "New Service Request", "Unit", "5", 1);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", srNumber);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063626"})
    @Test(priority = 1, description = "[createSR on INS] Create SR from Inspection assigned to Vacant Unit - Inspection type - Checklist item/subtask")
    public void Ins_1063626() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063626");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Inspection", "pay", "1", "103", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        String srNumber = inspectionsPage.AddSrToChecklist("Inspection", "New Service Request", "Unit", "5", 1);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", srNumber);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063627"})
    @Test(priority = 1, description = "[createSR on INS] Create SR from Inspection assigned to Vacant Unit - Custom type - Checklist item/subtask")
    public void Ins_1063627() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063627");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Custom", chkName, "1", "103", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        String srNumber = inspectionsPage.AddSrToChecklist("Custom", "New Service Request", "Unit", "5", 1);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", srNumber);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1468618"})
    @Test(priority = 1, description = "Enter Notes to Inspector using RPF")
    public void Ins_1468618() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1468618");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Custom", "Property Fire Hazard Checklist", "1", "100", "Once");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.verifyInspectionDisplayed();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.clickOnEditSchedule();
        inspectionsPage.addNotesToInspector();
        inspectionsPage.submitEditInspection();
        inspectionsPage.validateNotesToInspector();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1446729"})
    @Test(priority = 1, description = "Edit schedule date on an Inspection Type Inspection Event")
    public void Ins_1446729() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1446729");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Inspection", "Amenity Inspection", "1", "100", "Once");
        explicitWait(4);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(3);
        inspectionsPage.clickOnEditSchedule();
        explicitWait(3);
        String[] date = inspectionsPage.overrideScheduledDate();
        inspectionsPage.verifyScheduledStartDate(date);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1554851"})
    @Test(priority = 1, description = "Edit schedule date on an Custom Type Inspection Event")
    public void Ins_1554851() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1554851");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Custom", "Property Fire Hazard Checklist", "1", "100", "Once");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(3);
        inspectionsPage.clickOnEditSchedule();
        explicitWait(3);
        String[] date = inspectionsPage.overrideScheduledDate();
        inspectionsPage.verifyScheduledStartDate(date);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1554856"})
    @Test(priority = 1, description = "Edit schedule date on a Standard Type Inspection Event")
    public void Ins_1554856() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1554856");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Standard", "HVAC Inspection", "1", "100", "Once");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(3);
        inspectionsPage.clickOnEditSchedule();
        explicitWait(3);
        String[] date = inspectionsPage.overrideScheduledDate();
        inspectionsPage.verifyScheduledStartDate(date);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1554913"})
    @Test(priority = 1, description = "Edit schedule date on an Apartment Type Inspection Event")
    public void Ins_1554913() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1554913");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createApartmentInspection("","Apartment Inspection", "Apartment", "apt", "101", "Once", "schedule");
        inspectionsPage.clickInsNumber();
        explicitWait(2);
        inspectionsPage.clickOnAptChecklistName();
        inspectionsPage.clickOnEditSchedule();
        explicitWait(3);
        String[] date = inspectionsPage.overrideScheduledDate();
        inspectionsPage.verifyScheduledStartDate(date);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1545833"})
    @Test(priority = 1, description = "Print to PDF - View sample inspection checklist on New Make Ready - Standard Type Inspection event")
    public void Ins_1545833() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1545833");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.clickMakeReadyButton();
        explicitWait(2);
        makeReadyBoardPage.clickOnAddInspection();
        makeReadyBoardPage.selectChecklistType("Standard");
        makeReadyBoardPage.selectChecklistName("HVAC Inspection");
        makeReadyBoardPage.clickOnViewSampleCheckList();
        makeReadyBoardPage.verifyStandardChecklistPrintPreview();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1545843"})
    @Test(priority = 1, description = "Print to PDF - View sample inspection checklist on New Make Ready - Custom Type Inspection event")
    public void Ins_1545843() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1545843");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.clickMakeReadyButton();
        explicitWait(2);
        makeReadyBoardPage.clickOnAddInspection();
        makeReadyBoardPage.selectChecklistType("Custom");
        makeReadyBoardPage.selectChecklistName("Property Fire Hazard Checklist");
        makeReadyBoardPage.clickOnViewSampleCheckList();
        makeReadyBoardPage.verifyCustomChecklistPrintPreview();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1545844"})
    @Test(priority = 1, description = "Print to PDF - View sample inspection checklist on New Make Ready - Inspection Type Inspection event")
    public void Ins_1545844() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1545844");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.clickMakeReadyButton();
        explicitWait(2);
        makeReadyBoardPage.clickOnAddInspection();
        makeReadyBoardPage.selectChecklistType("Inspection");
        makeReadyBoardPage.selectChecklistName("Amenity Inspection");
        makeReadyBoardPage.clickOnViewSampleCheckList();
        makeReadyBoardPage.verifyInspectionChecklistPrintPreview();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1446730"})
    @Test(priority = 1, description = "Add time worked on inspection")
    public void Ins_1446730() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1446730");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Custom", chkName, "1", "103", "Once");
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.clickOnInsTimeWorkedTab();
        inspectionsPage.clickOnAddTime();
        explicitWait(3);
        inspectionsPage.verifyTimeWorkedWgp();
        inspectionsPage.actualTimeWorked("1", "30");
        inspectionsPage.submitTimeWorked();
        explicitWait(4);
        inspectionsPage.verifyActualTimeWorked("1:30");
        explicitWait(3);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1484878"})
    @Test(priority = 1, description = "Verify the Options displayed in Inspection 1, 2, 3 dropdown in 'Compare Inspections' screen aside page")
    public void Ins_1484878() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1484878");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Standard", "HVAC Inspection", "1", "103", "Once");
        String ins1 = inspectionsPage.getInspectionNumber();
        inspectionsPage.createInspection("Unit Inspection", "Standard", "HVAC Inspection", "1", "103", "Once");
        String ins2 = inspectionsPage.getInspectionNumber();
        inspectionsPage.createInspection("Unit Inspection", "Standard", "HVAC Inspection", "1", "103", "Once");
        String ins3 = inspectionsPage.getInspectionNumber();
        System.out.println("Compare Inspection numbers " + ins1 + " " + ins2 + " " + ins3);
        inspectionsPage.compareUnitInsDropdown("Unit Inspection", "1", "103", "Standard", "HVAC Inspection");
        inspectionsPage.compareThreeInspectionInDropdown(ins1, ins2, ins3);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1589016"})
    @Test(priority = 1, description = "Edit Schedule on an Inspection Event - Verify that toast message is correct upon editing Scheduled date and Due Date")
    public void Ins_1589016() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1589016");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Custom", chkName, "1", "103", "Once");
        inspectionsPage.waitForLoaderDotsToDisappear();
        explicitWait(20);
        inspectionsPage.createInspection("Unit Inspection", "Custom", chkName, "1", "105", "Once");
        inspectionsPage.waitForLoaderDotsToDisappear();
        explicitWait(20);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(3);
        inspectionsPage.clickOnEditSchedule();
        explicitWait(3);
        inspectionsPage.overrideInsScheduleDate();
        String dueDate = inspectionsPage.changeDueDate();
        explicitWait(4);
        inspectionsPage.clickOnEditCancel();
        inspectionsPage.clickOnEditSchedule();
        explicitWait(3);
        inspectionsPage.verifyDueDateNotOverridden(dueDate);
        inspectionsPage.changeScheduledAndDueDate();
        explicitWait(5);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063665"})
    @Test(priority = 1, description = "Compare 2 inspection checklists - Standard type - Assigned to a Unit")
    public void Ins_1063665() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063665");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Standard", "HVAC Inspection", "1", "102", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber1=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        System.out.println(insNumber1);
        inspectionsPage.createInspection("Unit Inspection", "Standard", "HVAC Inspection", "1", "102", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber2=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        System.out.println(insNumber2);
        inspectionsPage.compareUnitInspection("Unit Inspection", "1", "102", "Standard", "HVAC Inspection", insNumber1, insNumber2);
        inspectionsPage.compareInsWithDifferentChecklist("IN-31252-1");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063670"})
    @Test(priority = 1, description = "Compare 2 inspection checklists - Inspection type - Assigned to a Unit")
    public void Ins_1063670() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063670");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Inspection", chkName, "1", "103", "Once");
        inspectionsPage.associateAssetToChecklist("Single Asset");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber1=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        System.out.println(insNumber1);
        inspectionsPage.createInspection("Unit Inspection", "Inspection", chkName, "1", "103", "Once");
        //inspectionsPage.associateAssetToChecklist("Single Asset");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber2=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        System.out.println(insNumber2);
        inspectionsPage.compareUnitInspection("Unit Inspection", "1", "103", "Inspection", chkName, insNumber1, insNumber2);
        inspectionsPage.compareInsWithDifferentChecklist("IN-30860-1");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063631"})
    @Test(priority = 1, description = "Inspection Checklist - Add Overall Comments")
    public void Ins_1063631() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063631");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Standard", "Light Check Inspection", "2", "202", "Once");
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.clickOnAddComment();
        inspectionsPage.enterOverallComment();
        inspectionsPage.clickOnSubmitComment();
        inspectionsPage.verifyCommentsDisplayed();
        inspectionsPage.clickOnEditLink();
        inspectionsPage.verifyCommentInEditPanel();
        inspectionsPage.clickOnSubmitComment();
        inspectionsPage.verifyCommentsDisplayed();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063652", "2073125"})
    @Test(priority = 1, description = "Complete Inspection assigned to Unit - Custom type - Frequency - Once")
    public void Ins_1063652() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063652");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Custom", chkName, "1", "103", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();;
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.clickOnInsTimeWorkedTab();
        inspectionsPage.clickOnAddTime();
        inspectionsPage.addTimeWork(group, "Any technician");
        explicitWait(2);
        inspectionsPage.addTechnician(techSmith);
        inspectionsPage.addNotes("Test Note");
        inspectionsPage.actualTimeWorked("1", "30");
        inspectionsPage.submitTimeWorked();
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        inspectionsPage.selectSearchType("Inspection Number");

        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.clickNAComments(1);
        inspectionsPage.ClickCompleteCheckList();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyCompletedInsDisplayed(insNumber);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Custom", chkName, "1", "103", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber1=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();;
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.VerifyShowInspectionResults(insNumber, "Good", prodDtFormat);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063753", "1957037"})
    @Test(priority = 1, description = "Complete Asset Inspection assigned to Standard type Inspection Checklist")
    public void Ins_1063753() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063753");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createAssetInspection("","Asset Inspection", "Standard", "Pool Inspection", "1", "103", "Once", "Appliance", "Dry-103-Clothes dryer", "dispatch");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.clickComments();
        inspectionsPage.ClickCompleteCheckList();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Completed Past 7 Days");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyCompletedInsDisplayed(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.verifyActivityLog();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        //inspectionsPage.createInspection("Unit Inspection","Custom","Custom 1","1","102","Once");
        inspectionsPage.createAssetInspection("","Asset Inspection", "Standard", "Pool Inspection", "1", "103", "Once", "Appliance", "Dry-103-Clothes dryer", "dispatch");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber1=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.clickOnChecklistName();
        explicitWait(3);
        inspectionsPage.VerifyShowInspectionResults(insNumber, "No", prodDtFormat);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1673068"})
    @Test(priority = 1, description = "Complete Asset Inspection - Custom type Inspection Event")
    public void Ins_1673068() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1673068");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createAssetInspection("","Asset Inspection", "Custom", chkName, "1", "103", "Once", "Appliance", "232323-Dishwasher", "schedule");
        explicitWait(3);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.dispatchInspection("Dispatch Inspection", "Maint tech 2", techSmith,insNumber);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.clickComments();
        inspectionsPage.ClickCompleteCheckList();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyCompletedInsDisplayed(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.verifyActivityLog();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"806122"})
    @Test(priority = 1, description = "Cancel common area inspection - Standard type - Single event")
    public void Ins_806122() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("806122");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createCommonAreaInsWithFutureDueDate("Common Area Inspection", "Standard", "HUD Inspection - Move In", "Exercise area", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.cancelInspectionNumber("Cancel Inspection");
        inspectionsPage.verifyCancelAllOccurrencesDisabled();
        inspectionsPage.submitToCancelInspection();
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Canceled");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyInspectionStatus("Canceled");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1648985"})
    @Test(priority = 1, description = "Inspection Checklist - Add a Bill back with Notes")
    public void Ins_1648985() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1648985");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspectionWithSpecificWgp("Unit Inspection", "Inspection", "pay", "1", "101 - Megan Tisdale", "Once", "Electrician", "Sam Williams");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.clickOnInsTimeWorkedTab();
        inspectionsPage.clickOnAddTime();
        inspectionsPage.actualTimeWorked("1", "30");
        inspectionsPage.submitTimeWorked();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.clickOnBillBackOption("Bill Back");
        inspectionsPage.verifyBillBackWorkgroup("Electrician", "Sam Williams");
        inspectionsPage.clickOnBillBackService("Replaced carpet");
        inspectionsPage.addBillBackComments();
        inspectionsPage.billToResidents("DAMAGES", "Megan Tisdale");
        inspectionsPage.submitBillBack();
        inspectionsPage.clickOnBillBackAmountLink();
        inspectionsPage.verifyBillBackWorkgroup("Electrician", "Sam Williams");
        inspectionsPage.validateBillBackValues("Replaced carpet", "Test Bill Back", "Megan Tisdale", "DAMAGES", "20.00");
        inspectionsPage.clickOnBillBackCancelBtn();
        inspectionsPage.clickComments();
        inspectionsPage.ClickCompleteCheckList();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
       /* inspectionsPage.clickOnBillBackAmountLink();
        inspectionsPage.verifyBillBackWorkgroup("Electrician","Sam Williams");
        inspectionsPage.validateBillBackValues("Replaced carpet","Test Bill Back","Megan Tisdale","DAMAGES","20.00");*/
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1650960"})
    @Test(priority = 1, description = "Delete/Remove Bill back from Checklist aside panel")
    public void Ins_1650960() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1650960");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspectionWithSpecificWgp("Unit Inspection", "Inspection", "pay", "1", "101 - Megan Tisdale", "Once", "Electrician", "Sam Williams");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.clickOnBillBackOption("Bill Back");
        inspectionsPage.clickOnBillBackService("Replaced carpet");
        inspectionsPage.billToResidents("DAMAGES", "Megan Tisdale");
        inspectionsPage.submitBillBack();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.clickOnChecklistItemName(1);
        inspectionsPage.clickOnChecklistBillBackLink();
        inspectionsPage.uncheckBillToResidents();
        inspectionsPage.submitEditedBillBack();
        inspectionsPage.clickOnChecklistItemName(1);
        inspectionsPage.verifyBillBackNotDisplayedInChecklistName();
        inspectionsPage.closeChecklistAside();
        inspectionsPage.verifyBillBackNotDisplayedInBillBackColumn();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1650961"})
    @Test(priority = 1, description = "Edit bill back amount from Checklist aside panel")
    public void Ins_1650961() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1650961");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspectionWithSpecificWgp("Unit Inspection", "Inspection", "pay", "1", "101 - Megan Tisdale", "Once", "Electrician", "Sam Williams");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.clickOnBillBackOption("Bill Back");
        inspectionsPage.clickOnBillBackService("Replaced carpet");
        inspectionsPage.billToResidents("DAMAGES", "Megan Tisdale");
        inspectionsPage.submitBillBack();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.clickOnChecklistItemName(1);
        inspectionsPage.verifyBillBackDisplayedInChecklistName("20.00");
        inspectionsPage.clickOnChecklistBillBackLink();
        inspectionsPage.editBillBackAmount();
        inspectionsPage.submitEditedBillBack();
        inspectionsPage.clickOnChecklistItemName(1);
        inspectionsPage.verifyBillBackDisplayedInChecklistName("40.00");
        inspectionsPage.closeChecklistAside();
        inspectionsPage.verifyBillBackDisplayedInBillBackColumn("40.00");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1665599"})
    @Test(priority = 1, description = "Add multiple time worked entry on an Inspection Event")
    public void Ins_1665599() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1665599");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Custom", chkName, "1", "103", "Once");
        explicitWait(3);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");

        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.clickOnInsTimeWorkedTab();
        inspectionsPage.clickOnAddTime();
        inspectionsPage.verifyTimeWorkedWgp();
        inspectionsPage.actualTimeWorked("1", "30");
        inspectionsPage.submitTimeWorked();
        explicitWait(4);
        inspectionsPage.verifyActualTimeWorkListed("1");
        explicitWait(2);
        inspectionsPage.clickOnAddTime();
        inspectionsPage.verifyTimeWorkedWgp();
        inspectionsPage.actualTimeWorked("2", "30");
        inspectionsPage.submitTimeWorked();
        explicitWait(4);
        inspectionsPage.verifyActualTimeWorkListed("2");
        explicitWait(2);
        inspectionsPage.clickOnAddTime();
        inspectionsPage.verifyTimeWorkedWgp();
        inspectionsPage.actualTimeWorked("3", "30");
        inspectionsPage.submitTimeWorked();
        explicitWait(4);
        inspectionsPage.verifyActualTimeWorkListed("3");
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1640248"})
    @Test(priority = 1, description = "Create Asset Inspection - Custom type Inspection event assigned to Unit - Multiple Assets selected")
    public void Ins_1640248() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1640248");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        //AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cooper Station");
        //leftMenu.clickAndSwitchToLeftMenu("Assets");
        // String assetNumber1 =assetPage.createNewAsset("Single unit","building" ,"2","26 - Denny Myers","Bathroom","Appliance","Clothes dryer","Whirlpool","White","Good");
        // assetPage.isDuplicateAssetPageDisplayed();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createAssetInspection("","Asset Inspection", "Custom", "Asset Inspection", "2", "26", "Once", "Appliance", "Select All", "schedule");
        explicitWait(4);
        String insNumber1 = inspectionsPage.getInspectionNumber();
        explicitWait(2);
        String insNumber2 = inspectionsPage.getInspectionNumber2();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.clickInsNumber();
        inspectionsPage.validateInspectionDetailsData("Asset", "Custom", "Asset Inspection", "Cooper Station", "2-26", "Scheduled", "0 hours 0 minutes", "automation rpf");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber2);
        inspectionsPage.clickInsNumber();
        inspectionsPage.validateInspectionDetailsData("Asset", "Custom", "Asset Inspection", "Cooper Station", "2-26", "Scheduled", "0 hours 0 minutes", "automation rpf");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1640300"})
    @Test(priority = 1, description = "Create Asset Inspection - Custom type Inspection event assigned to Unit - Multiple Assets are selected")
    public void Ins_1640300() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1640300");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cooper Station");
//        leftMenu.clickAndSwitchToLeftMenu("Assets");
//        String assetNumber1 =assetPage.createNewAsset("Single unit","building","2","26 - Denny Myers","Bathroom","Appliance","Clothes dryer","Whirlpool","White","Good");
//        assetPage.isDuplicateAssetPageDisplayed();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createAssetInspection("","Asset Inspection", "Custom", "Asset Inspection", "2", "26", "Once", "Appliance", "Select All", "schedule");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.readInspectionNumber();
        inspectionsPage.clickInsNumber();
        inspectionsPage.validateInspectionDetailsData("Asset", "Custom", "Asset Inspection", "Cooper Station", "2-26", "Scheduled", "0 hours 0 minutes", "automation rpf");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1640270"})
    @Test(priority = 1, description = "Create Asset Inspection - Standard type Inspection event assigned to Common Area - Single Asset selected")
    public void Ins_1640270() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1640270");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        //AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cooper Station");
        topMenu.Wait();
        //leftMenu.clickAndSwitchToLeftMenu("Assets");
        // String assetNumber =assetPage.createCommonArea("Common area", "Clubhouse","Bathroom","Appliance","Clothes dryer","Whirlpool","White","Fair","Retire Asset");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.assetInspectionForCommonAreaOther("Asset Inspection", "Standard", "HVAC Inspection", "Clubhouse", "Appliance", "465841-Clothes dryer", "Once");
        inspectionsPage.Wait();
        inspectionsPage.Wait();
        inspectionsPage.Wait();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.readInspectionNumber();
        inspectionsPage.Wait();
        inspectionsPage.clickInsNumber();
        inspectionsPage.validateAssetDetails("Clubhouse", "465841");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1640299"})
    @Test(priority = 1, description = "Create Asset Inspection - Standard type Inspection event assigned to Unit - Single Asset selected")
    public void Ins_1640299() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1640299");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cooper Station");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createAssetInspection("","Asset Inspection", "Standard", "HVAC Inspection", "2", "26", "Once", "Appliance", "101-Microwave", "schedule");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.validateAssetDetails("2-26", "101");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1640301"})
    @Test(priority = 1, description = "Create Asset Inspection - Standard type Inspection event assigned to Common Area - Multiple Assets are selected")
    public void Ins_1640301() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1640301");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        //AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cooper Station");
        //leftMenu.clickAndSwitchToLeftMenu("Assets");
        // String assetNumber =assetPage.createCommonArea("Common area", "Clubhouse","Bathroom","Appliance","Clothes dryer","Whirlpool","White","Fair","Retire Asset");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.assetInspectionForCommonArea("Asset Inspection", "Standard", "HVAC Inspection", "Executive offices", "Appliance", "Select All", "Once");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.validateAssetDetails("Executive offices", "Select All");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1629221"})
    @Test(priority = 1, description = "[addRelated SR on INS] Create SR from Standard type - Inspection event when Notes is added on any of the Inspection checklist item")
    public void Ins_1629221() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1629221");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Standard", "HVAC Inspection", "Executive offices", "Maint tech 2", techSmith, "Monthly");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklist("Standard", "New Service Request", "Common Area", "5", 1);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.clickOnChecklistItemName(2);
        inspectionsPage.verifyNotesOnChecklistItemName();
        inspectionsPage.closeChecklistAside();
        inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 2);
        inspectionsPage.verifyNotesUnderNotesColumn(2);
        inspectionsPage.clickOnChecklistItemName(2);
        inspectionsPage.verifyNotesOnChecklistItemName();
        inspectionsPage.closeChecklistAside();
        serviceRequestsPage.addRelatedSrWithExistingNotes("New Service Request", "Test Inspection", "Standard", 2);
        serviceRequestsPage.clickOnSrLink(2);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Dryer area is dirty", "3 - Standard", "Common area", "Appliance", "Clothes dryer", "Exterior", "INS", "Test Inspection");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyServiceCommentInEditSr("Test Inspection");
        serviceRequestsPage.updateServiceCommentText();
        explicitWait(3);
        serviceRequestsPage.verifyCommentInGeneralTab("Comment Updated");
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1629222"})
    @Test(priority = 1, description = "[addRelated SR on INS] Create SR from Inspection type - Inspection event when Notes is added on any of the Inspection checklist item")
    public void Ins_1629222() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1629222");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Inspection", "pay", "Executive offices", "Maint tech 2", techSmith, "Monthly");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklist("Inspection", "New Service Request", "Common Area", "5", 1);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.clickOnChecklistItemName(2);
        inspectionsPage.verifyNotesOnChecklistItemName();
        inspectionsPage.closeChecklistAside();
        inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 2);
        inspectionsPage.verifyNotesUnderNotesColumn(2);
        inspectionsPage.clickOnChecklistItemName(2);
        inspectionsPage.verifyNotesOnChecklistItemName();
        inspectionsPage.closeChecklistAside();
        serviceRequestsPage.addRelatedSrWithExistingNotes("New Service Request", "Test Inspection", "Inspection", 2);
        serviceRequestsPage.clickOnSrLink(2);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Exercise bike broken", "3 - Standard", "Common area", "Pool and recreational", "Fitness equipment", "Exterior", "INS", "Test Inspection");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyServiceCommentInEditSr("Test Inspection");
        serviceRequestsPage.updateServiceCommentText();
        explicitWait(3);
        serviceRequestsPage.verifyCommentInGeneralTab("Comment Updated");
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1629223"})
    @Test(priority = 1, description = "[addRelated SR on INS] Create SR from Custom type - Inspection event when Notes is added on any of the Inspection checklist item")
    public void Ins_1629223() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1629223");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Custom", "Property Fire Hazard Checklist", "Executive offices", "Maint tech 2", techSmith, "Monthly");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklist("Custom", "New Service Request", "Common Area", "5", 1);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.clickOnChecklistItemName(2);
        inspectionsPage.verifyNotesOnChecklistItemName();
        inspectionsPage.closeChecklistAside();
        inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 2);
        inspectionsPage.verifyNotesUnderNotesColumn(2);
        inspectionsPage.clickOnChecklistItemName(2);
        inspectionsPage.verifyNotesOnChecklistItemName();
        inspectionsPage.closeChecklistAside();
        serviceRequestsPage.addRelatedSrWithExistingNotes("New Service Request", "Test Inspection", "Custom", 2);
        serviceRequestsPage.clickOnSrLink(2);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Dryer area is dirty", "3 - Standard", "Common area", "Appliance", "Clothes dryer", "Exterior", "INS", "Test Inspection");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyServiceCommentInEditSr("Test Inspection");
        serviceRequestsPage.updateServiceCommentText();
        explicitWait(3);
        serviceRequestsPage.verifyCommentInGeneralTab("Comment Updated");
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1629219"})
    @Test(priority = 1, description = "[create SR on INS] Create SR from Inspection type - Inspection event when Notes is added on any of the Inspection checklist item")
    public void Ins_1629219() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1629219");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Inspection", "pay", "Executive offices", "Maint tech 2", techSmith, "Monthly");
        explicitWait(15);
        inspectionsPage.waitForLoaderDotsToDisappear();
        explicitWait(10);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.clickOnChecklistItemName(1);
        inspectionsPage.verifyNotesOnChecklistItemName();
        inspectionsPage.closeChecklistAside();
        inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 1);
        inspectionsPage.verifyNotesUnderNotesColumn(1);
        inspectionsPage.createNewSrWithExistingNotes("New Service Request", "Test Inspection", "Inspection", 1);
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Court needs repair", "3 - Standard", "Common area", "Pool and recreational", "Court", "Exterior", "INS", "Test Inspection");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyServiceCommentInEditSr("Test Inspection");
        serviceRequestsPage.updateServiceCommentText();
        explicitWait(3);
        serviceRequestsPage.verifyCommentInGeneralTab("Comment Updated");
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1629220"})
    @Test(priority = 1, description = "[create SR on INS] Create SR from Custom type - Inspection event when Notes is added on any of the Inspection checklist item")
    public void Ins_1629220() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1629220");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Custom", chkName, "Executive offices", "Maint tech 2", techSmith, "Monthly");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.clickOnChecklistItemName(1);
        inspectionsPage.verifyNotesOnChecklistItemName();
        inspectionsPage.closeChecklistAside();
        inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 1);
        inspectionsPage.verifyNotesUnderNotesColumn(1);
        inspectionsPage.createNewSrWithExistingNotes("New Service Request", "Test Inspection", "Custom", 1);
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Dryer area is dirty", "3 - Standard", "Common area", "Appliance", "Clothes dryer", "Exterior", "Email", "Test Inspection");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyServiceCommentInEditSr("Test Inspection");
        serviceRequestsPage.updateServiceCommentText();
        explicitWait(3);
        serviceRequestsPage.verifyCommentInGeneralTab("Comment Updated");
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1629042"})
    @Test(priority = 1, description = "[create SR on INS] Create SR from Standard type - Inspection event when Notes is added on any of the Inspection checklist item")
    public void Ins_1629042() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1629042");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Standard", "HVAC Inspection", "Executive offices", "Maint tech 2", techSmith, "Monthly");
       explicitWait(10);
        inspectionsPage.waitForLoaderDotsToDisappear();
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.clickOnChecklistItemName(1);
        inspectionsPage.verifyNotesOnChecklistItemName();
        inspectionsPage.closeChecklistAside();
        inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 1);
        inspectionsPage.verifyNotesUnderNotesColumn(1);
        inspectionsPage.createNewSrWithExistingNotes("New Service Request", "Test Inspection", "Standard", 1);
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Dryer area is dirty", "3 - Standard", "Common area", "Appliance", "Clothes dryer", "Exterior", "INS", "Test Inspection");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyServiceCommentInEditSr("Test Inspection");
        serviceRequestsPage.updateServiceCommentText();
        explicitWait(15);
        serviceRequestsPage.waitForLoaderDotsToDisappear();
        serviceRequestsPage.verifyCommentInGeneralTab("Comment Updated");
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063754"})
    @Test(priority = 1, description = "Create Asset Inspection - Standard type Inspection event assigned to Common Area - Multiple Assets selected")
    public void Ins_1063754() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063754");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        //AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cooper Station");
        //leftMenu.clickAndSwitchToLeftMenu("Assets");
        //String assetNumber1 =assetPage.createNewAsset("Common area","Common area", "NA","NA","Bathroom","Appliance","Clothes dryer","Whirlpool","White","Good");
        //assetPage.isDuplicateAssetPageDisplayed();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.assetInspectionForCommonArea("Asset Inspection", "Standard", "HVAC Inspection", "Gazebo", "Appliance", "Select All", "Once");
        explicitWait(4);
        String insNumber1 = inspectionsPage.getInspectionNumber();
        explicitWait(2);
        String insNumber2 = inspectionsPage.getInspectionNumber2();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.Wait();
        inspectionsPage.clickInsNumber();
        inspectionsPage.validateInspectionDetailsData("Asset", "Standard", "HVAC Inspection", "Cooper Station", "Gazebo", "Scheduled", "0 hours 0 minutes", "automation rpf");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber2);
        inspectionsPage.clickInsNumber();
        inspectionsPage.validateInspectionDetailsData("Asset", "Standard", "HVAC Inspection", "Cooper Station", "Gazebo", "Scheduled", "0 hours 0 minutes", "automation rpf");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063755"})
    @Test(priority = 1, description = "Create Asset Inspection - Custom type Inspection event assigned to Common Area - Multiple Assets selected")
    public void Ins_1063755() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063755");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        //AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cooper Station");
        //leftMenu.clickAndSwitchToLeftMenu("Assets");
        //String assetNumber1 =assetPage.createNewAsset("Common area","Common area", "NA","NA","Bathroom","Appliance","Clothes dryer","Whirlpool","White","Good");
        //assetPage.isDuplicateAssetPageDisplayed();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.assetInspectionForCommonArea("Asset Inspection", "Custom", "Asset Inspection", "Gazebo", "Appliance", "Select All", "Once");
        explicitWait(4);
        String insNumber1 = inspectionsPage.getInspectionNumber();
        explicitWait(2);
        String insNumber2 = inspectionsPage.getInspectionNumber2();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.clickInsNumber();
        inspectionsPage.validateInspectionDetailsData("Asset", "Custom", "Asset Inspection", "Cooper Station", "Gazebo", "Scheduled", "0 hours 0 minutes", "automation rpf");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber2);
        inspectionsPage.clickInsNumber();
        inspectionsPage.validateInspectionDetailsData("Asset", "Custom", "Asset Inspection", "Cooper Station", "Gazebo", "Scheduled", "0 hours 0 minutes", "automation rpf");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063756"})
    @Test(priority = 1, description = "Create Asset Inspection - Standard type Inspection event assigned to Unit - Multiple Assets selected")
    public void Ins_1063756() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063756");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        // AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cooper Station");
        //leftMenu.clickAndSwitchToLeftMenu("Assets");
        //String assetNumber1 =assetPage.createNewAsset("Single unit","building" ,"2","26 - Denny Myers","Bathroom","Appliance","Clothes dryer","Whirlpool","White","Good");
        // assetPage.isDuplicateAssetPageDisplayed();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createAssetInspection("","Asset Inspection", "Standard", "HVAC Inspection", "2", "26", "Once", "Appliance", "Select All", "schedule");
        explicitWait(4);
        String insNumber1 = inspectionsPage.getInspectionNumber();
        explicitWait(2);
        String insNumber2 = inspectionsPage.getInspectionNumber2();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        explicitWait(2);
        inspectionsPage.clickInsNumber();
        inspectionsPage.validateInspectionDetailsData("Asset", "Standard", "HVAC Inspection", "Cooper Station", "2-26", "Scheduled", "0 hours 0 minutes", "automation rpf");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber2);
        explicitWait(2);
        inspectionsPage.clickInsNumber();
        inspectionsPage.validateInspectionDetailsData("Asset", "Standard", "HVAC Inspection", "Cooper Station", "2-26", "Scheduled", "0 hours 0 minutes", "automation rpf");
        System.out.println("INS" + insNumber1 + insNumber2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"812552"})
    @Test(priority = 1, description = "[createSR on INS] Create SR with Asset from Inspection type Inspection Event with Multiple created Assets similar to the checklist item")
    public void Ins_812552() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("812552");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");

        leftMenu.clickAndSwitchToLeftMenu("Assets");

        /*AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createSingleUnitAsset("Single unit", "1", "100", "Bathroom", "Pool and recreational", "Pool", "Whirlpool", "White", "Poor");
        */leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Inspection", "Pool Inspection", "1", "307", "Once");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklistWithAsset("Inspection", "New Service Request", "Unit", "5", "Multiple");
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Pool jets need repair", "3 - Standard", "Single unit", "Pool and recreational", "Pool", "Exterior", "INS", "Test Inspection");
        serviceRequestsPage.verifyAssetInGeneral("9874968413521928");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("9874968413521928");
        serviceRequestsPage.closeEditSrAside();
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"923994"})
    @Test(priority = 1, description = "[createSR on INS] Create SR from Inspection type Inspection Event with ONLY 1 created Asset similar to the checklist item")
    public void Ins_923994() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("923994");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Inspection", "Pool Inspection", "1", "509", "Once");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklistWithAsset("Inspection", "New Service Request", "Unit", "5", "Single");
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Pool jets need repair", "3 - Standard", "Single unit", "Pool and recreational", "Pool", "Exterior", "INS", "Test Inspection");
        serviceRequestsPage.verifyAssetInGeneral("9874968413521947");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("9874968413521947");
        serviceRequestsPage.closeEditSrAside();
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1624151"})
    @Test(priority = 1, description = "[createSR on INS] Create SR with Asset from Inspection event assigned to Common Area - Custom type with Multiple created Assets")
    public void Ins_1624151() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1624151");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createCommonAreaInsWithAsset("","Common Area Inspection", "Custom", "Property Fire Hazard Checklist", "Pool", "Once", "Dispatch","");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklistWithAsset("Custom", "New Service Request", "Common Area", "5", "Multiple");
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Fire extinguisher missing", "3 - Standard", "Common area", "Safety equipment", "Fire extinguisher", "Exterior", "INS", "Test Inspection");
        serviceRequestsPage.verifyAssetInGeneral("9874968413521932");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("9874968413521932");
        serviceRequestsPage.closeEditSrAside();
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1624254"})
    @Test(priority = 1, description = "[createSR on INS] Create SR with Asset from Inspection event assigned to Unit - Custom type with Multiple created Assets")
    public void Ins_1624254() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1624254");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Custom", "Property Fire Hazard Checklist", "1", "101", "Once");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklistWithAsset("Custom", "New Service Request", "Unit", "5", "Multiple");
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Fire extinguisher missing", "3 - Standard", "Single unit", "Safety equipment", "Fire extinguisher", "Exterior", "INS", "Test Inspection");
        serviceRequestsPage.verifyAssetInGeneral("9874968413521952");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("9874968413521952");
        serviceRequestsPage.closeEditSrAside();
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1624255"})
    @Test(priority = 1, description = "[createSR on INS] Create SR with Asset from Inspection event assigned to Common Area - Standard type with Multiple created Assets")
    public void Ins_1624255() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1624255");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createCommonAreaInsWithAsset("","Common Area Inspection", "Standard", "Pool Inspection", "Building", "Once", "Dispatch","");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklistWithAsset("Standard", "New Service Request", "Common Area", "5", "Multiple");
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Pool jets need repair", "3 - Standard", "Common area", "Pool and recreational", "Pool", "Exterior", "INS", "Test Inspection");
        serviceRequestsPage.verifyAssetInGeneral("9874968413521929");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("9874968413521929");
        serviceRequestsPage.closeEditSrAside();
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1624256"})
    @Test(priority = 1, description = "[createSR on INS] Create SR with Asset from Inspection event assigned to Unit - Standard type with Multiple created Assets")
    public void Ins_1624256() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1624256");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Standard", "Pool Inspection", "1", "307", "Once");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklistWithAsset("Standard", "New Service Request", "Unit", "5", "Multiple");
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Pool jets need repair", "3 - Standard", "Single unit", "Pool and recreational", "Pool", "Exterior", "INS", "Test Inspection");
        serviceRequestsPage.verifyAssetInGeneral("9874968413521923");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("9874968413521923");
        serviceRequestsPage.closeEditSrAside();
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1624260"})
    @Test(priority = 1, description = "[createSR on INS] Create SR from Inspection event assigned to Common Area - Custom type with ONLY 1 created asset")
    public void Ins_1624260() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1624260");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createCommonAreaInsWithAsset("","Common Area Inspection", "Inspection", "pay", "Building", "Once", "Dispatch","");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklistWithAsset("Inspection", "New Service Request", "Common Area", "5", "Single");
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Carpet damaged", "3 - Standard", "Common area", "Flooring", "Carpet", "Exterior", "Email", "Test Inspection");
        serviceRequestsPage.verifyAssetInGeneral("9874968413521929");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("9874968413521929");
        serviceRequestsPage.closeEditSrAside();
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1624261"})
    @Test(priority = 1, description = "[createSR on INS] Create SR from Inspection event assigned to Unit - Custom type with ONLY 1 created asset")
    public void
    Ins_1624261() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1624261");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Custom", chkName, "1", "103", "Once");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklistWithAsset("Custom", "New Service Request", "Unit", "5", "Single");
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Fire extinguisher missing", "3 - Standard", "Single unit", "Safety equipment", "Fire extinguisher", "Exterior", "Email", "Test Inspection");
        serviceRequestsPage.verifyAssetInGeneral("9874968413521935");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("9874968413521935");
        serviceRequestsPage.closeEditSrAside();
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1624262"})
    @Test(priority = 1, description = "[createSR on INS] Create SR from Inspection event assigned to Common Area - Standard type with ONLY 1 created asset")
    public void Ins_1624262() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1624262");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createCommonAreaInsWithAsset("","Common Area Inspection", "Standard", "Light Check Inspection", "Building", "Once", "Dispatch","");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklistWithAsset("Standard", "New Service Request", "Common Area", "5", "Single");
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Pool jets need repair", "3 - Standard", "Common area", "Pool and recreational", "Pool", "Exterior", "INS", "Test Inspection");
        serviceRequestsPage.verifyAssetInGeneral("9874968413521929");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("9874968413521929");
        serviceRequestsPage.closeEditSrAside();
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1624263"})
    @Test(priority = 1, description = "[createSR on INS] Create SR from Inspection event assigned to Unit - Standard type with ONLY 1 created asset")
    public void Ins_1624263() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1624263");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Standard", "Pool Inspection", "1", "103", "Once");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklistWithAsset("Standard", "New Service Request", "Unit", "5", "Single");
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Pool jets need repair", "3 - Standard", "Single unit", "Pool and recreational", "Pool", "Exterior", "INS", "Test Inspection");
        serviceRequestsPage.verifyAssetInGeneral("9874968413521947");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("9874968413521947");
        serviceRequestsPage.closeEditSrAside();
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"923990"})
    @Test(priority = 1, description = "[createSR on INS] Create SR from Inspection event assigned to Common Area - Inspection type with Associated Asset to a Checklist item")
    public void Ins_923990() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("923990");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createCommonAreaInsWithAsset("","Common Area Inspection", "Inspection", chkName, "Building 1", "Once", "Dispatch","");
        inspectionsPage.associateAssetToChecklist("Single Asset");
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklistWithAsset("Inspection", "New Service Request", "Common Area", "5", "Associate Asset");
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Pool jets need repair", "3 - Standard", "Common area", "Pool and recreational", "Pool", "Exterior", "INS", "Test Inspection");
        serviceRequestsPage.verifyAssetInGeneral("9874968413521952");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("9874968413521952");
        serviceRequestsPage.closeEditSrAside();
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"923991"})
    @Test(priority = 1, description = "[createSR on INS] Create SR from Inspection event assigned to Vacant Unit - Inspection type with Associated Asset to a Checklist item")
    public void Ins_923991() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("923991");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Inspection", "Pool Inspection", "1", "505", "Once");
        inspectionsPage.associateAssetToChecklist("Single Asset");
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklistWithAsset("Inspection", "New Service Request", "Unit", "5", "Associate Asset");
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Pool jets need repair", "3 - Standard", "Single unit", "Pool and recreational", "Pool", "Exterior", "INS", "Test Inspection");
        serviceRequestsPage.verifyAssetInGeneral("9874968413521958");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("9874968413521958");
        serviceRequestsPage.closeEditSrAside();
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"923992"})
    @Test(priority = 1, description = "[createSR on INS] Create SR from Inspection event assigned to an Occupied Unit - Inspection type with Associated Asset to a Checklist item")
    public void Ins_923992() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("923992");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Inspection", "Pool Inspection", "1", "105 - Alejandro Chavez", "Once");
        inspectionsPage.associateAssetToChecklist("Single Asset");
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklistWithAsset("Inspection", "New Service Request", "Occupied Unit", "5", "Associate Asset");
        serviceRequestsPage.clickOnSrLink(1);
        //serviceRequestsPage.verifyResidentInfo("Luke N Simpson", "(469) 552-1648", "none@blackhole.realpage.com");
        serviceRequestsPage.verifySrDetailsInGeneralTab("Pool jets need repair", "3 - Standard", "Single unit", "Pool and recreational", "Pool", "Exterior", "INS", "Test Inspection");
        serviceRequestsPage.verifyAssetInGeneral("9874968413521959");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("9874968413521959");
        serviceRequestsPage.closeEditSrAside();
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"923993"})
    @Test(priority = 1, description = "[createSR on INS] Create SR withOUT Asset from Inspection type Inspection Event with Multiple created Assets similar to the checklist item")
    public void Ins_923993() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("923993");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Inspection", "Pool Inspection", "1", "307", "Once");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklistWithAsset("Inspection", "New Service Request", "SR without Asset", "5", "Single");
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Pool jets need repair", "3 - Standard", "Single unit", "Pool and recreational", "Pool", "Exterior", "INS", "Test Inspection");
        explicitWait(4);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1577860"})
    @Test(priority = 1, description = "Create Unit Inspection assigned to Inspection type Inspection event with associated Assets to a Checklist Item")
    public void Ins_1577860() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1577860");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Inspection", "Pool Inspection", "1", "100", "Once");
        inspectionsPage.verifyAssetsInSelectAssetAside("Unit");
        inspectionsPage.associateAssetToChecklist("Single Asset");
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(2);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.verifyChecklistItemDisplayed("Unit");
        explicitWait(3);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1679434"})
    @Test(priority = 1, description = "Create a recurring Inspection for Asset - Recur on first Monday of every 3 months that will end based the number of occurrences")
    public void Ins_1679434() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1679434");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.RecurringAssetInspection("Asset Inspection", "Custom", chkName, "1", unit, "single", "dispatch");
        explicitWait(3);
        inspectionsPage.selectFrequency("Monthly");
        explicitWait(3);
        inspectionsPage.EnterFutureScheduledDate();
        inspectionsPage.VerifyRepeatMonthsFields();
        inspectionsPage.EnterRepeatMonthValue("3");
        inspectionsPage.EnterEndAfterValue("3");
        inspectionsPage.SelectFirstMonday();
        inspectionsPage.sleep();
        inspectionsPage.SubmitInspection();
        explicitWait(2);
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(3);

        ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate now2 = LocalDate.now().plusDays(1);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));
        System.out.println(now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        LocalDate now = LocalDate.now(zone1).plusMonths(3);
        System.out.println("Date" + now);

        LocalDate firstMonday = now.with(TemporalAdjusters.firstInMonth(DayOfWeek.MONDAY));
        System.out.println(firstMonday.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        inspectionsPage.VerifyData("Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
        inspectionsPage.VerifyData("Due Date", firstMonday.format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
        inspectionsPage.VerifyData("Frequency", "1st M - every 3 months", "8");

        inspectionsPage.clickInsNumber();

        inspectionsPage.VerifyInsDetailsData("Date created", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Scheduled start date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Due date", firstMonday.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Frequency", "1st M - every 3 months");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1679430"})
    @Test(priority = 1, description = "Create a recurring Inspection for Asset - Recur everyday that will end based the number of occurrences")
    public void Ins_1679430() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1679430");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.RecurringAssetInspection("Asset Inspection", "Custom", chkName, "1", name2, "single", "dispatch");
        explicitWait(3);
        inspectionsPage.selectFrequency("Daily");
        explicitWait(3);
        inspectionsPage.SelectCurrentDate();
        inspectionsPage.VerifyRepeatDayFields("Days");
        inspectionsPage.EnterRepeatMonthValue("1");
        inspectionsPage.EnterEndAfterValue("3");
        inspectionsPage.SubmitInspection();
        explicitWait(5);
        inspectionsPage.selectSearchType("Inspection Number");
        String insNumber = inspectionsPage.readInspectionNumber();
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(3);

        ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate now2 = LocalDate.now(zone1).plusDays(1);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));
        System.out.println(now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        LocalDate now = LocalDate.now(zone1).plusMonths(3);
        System.out.println("Date" + now);

        LocalDate firstMonday = now.with(TemporalAdjusters.firstInMonth(DayOfWeek.MONDAY));
        System.out.println(firstMonday.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        inspectionsPage.VerifyData("Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
        inspectionsPage.VerifyData("Due Date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
        inspectionsPage.VerifyData("Frequency", "Every day", "8");

        inspectionsPage.clickInsNumber();

        inspectionsPage.VerifyInsDetailsData("Date created", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Scheduled start date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Due date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Frequency", "Every day");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1679431","1679425"})
    @Test(priority = 1, description = "Create a recurring Inspection for Asset - Recur once every week that will end based the number of occurrences")
    public void Ins_1679431() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1679431");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");


        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.RecurringAssetInspection("Asset Inspection", "Custom", chkName, "1", name2, "multiple", "dispatch");
        explicitWait(3);
        inspectionsPage.selectFrequency("Weekly");
        explicitWait(3);
        inspectionsPage.SelectCurrentDate();
        inspectionsPage.VerifyRepeatDayFields("Weekly");
        inspectionsPage.EnterRepeatMonthValue("1");
        inspectionsPage.EnterEndAfterValue("1");
        inspectionsPage.VerifyRecurringDayFields();
        inspectionsPage.SelectRecurringDay("Tuesday");
        inspectionsPage.SubmitInspection();
        explicitWait(1);
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        //  inspectionsPage.verifyToastMessage("Success; Inspection Created!");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(3);

        Calendar c1 = Calendar.getInstance();
        int day=Calendar.TUESDAY;
        int today=c1.get(Calendar.DAY_OF_WEEK);
        inspectionsPage.verifyWeekReccurenceData(today,day-1,"Every week - T");

       /* ZoneId zone1 = ZoneId.of("UTC-6");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate now2=LocalDate.now(zone1);
        DayOfWeek dayOfWeek = now1.getDayOfWeek();

        Calendar c1 = Calendar.getInstance();
        System.out.println("Day"+c1.get(Calendar.DAY_OF_WEEK));

        if( ! (5 == Calendar.THURSDAY )) {
            now2 = LocalDate.now(zone1).plusDays(7);
        }
        else {
            now2 = LocalDate.now(zone1).plusDays(0);
        }
        now1.format(DateTimeFormatter.ofPattern(dtFormat));
        System.out.println(now1.format(DateTimeFormatter.ofPattern(dtFormat)));

        LocalDate now = LocalDate.now(zone1).plusMonths(3);
        System.out.println("Date" + now);


        LocalDate firstMonday1 = now1.with(TemporalAdjusters.nextOrSame(DayOfWeek.THURSDAY));
        System.out.println(firstMonday1.format(DateTimeFormatter.ofPattern(dtFormat)));
        LocalDate firstMonday = now2.with(TemporalAdjusters.nextOrSame(DayOfWeek.THURSDAY));
        System.out.println(firstMonday.format(DateTimeFormatter.ofPattern(dtFormat)));

        inspectionsPage.VerifyData("Created Date", now1.format(DateTimeFormatter.ofPattern(dtFormat)), "3");

        if(!(5 == Calendar.THURSDAY)) {
            inspectionsPage.VerifyData("Due Date", firstMonday.format(DateTimeFormatter.ofPattern(dtFormat)), "4");
        } else{
            inspectionsPage.VerifyData("Due Date", firstMonday1.format(DateTimeFormatter.ofPattern(dtFormat)), "4");
        }
        inspectionsPage.VerifyData("Frequency", "Every week - Th", "8");

        inspectionsPage.clickInsNumber();

        inspectionsPage.VerifyInsDetailsData("Date created", now1.format(DateTimeFormatter.ofPattern(dtFormat)));
        inspectionsPage.VerifyInsDetailsData("Scheduled start date", firstMonday1.format(DateTimeFormatter.ofPattern(dtFormat)));
        if(!(5 == Calendar.THURSDAY)){
            inspectionsPage.VerifyInsDetailsData("Due date", firstMonday.format(DateTimeFormatter.ofPattern(dtFormat)));
        } else {
            inspectionsPage.VerifyInsDetailsData("Due date", firstMonday1.format(DateTimeFormatter.ofPattern(dtFormat)));
        }
        inspectionsPage.VerifyInsDetailsData("Frequency", "Every week - Th");*/


        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.sleep();
        inspectionsPage.cancelTheInspection("Cancel Inspection", insNumber, "N", "Y");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        insNumber = insNumber.substring(0, insNumber.length() - 1) + "2";
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.sleep();
        inspectionsPage.cancelTheInspection("Cancel Inspection", insNumber, "N", "all");

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyNoRecord();

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1679432"})
    @Test(priority = 1, description = "Create a recurring Inspection for Asset - Recur twice every other week that will end based the number of occurrences")
    public void Ins_1679432() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1679432");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.RecurringAssetInspection("Asset Inspection", "Custom", chkName, "1", name2, "single", "dispatch");
        explicitWait(3);
        inspectionsPage.selectFrequency("Weekly");
        explicitWait(3);
        inspectionsPage.SelectCurrentDate();
        inspectionsPage.VerifyRepeatDayFields("Weekly");
        inspectionsPage.EnterRepeatMonthValue("2");
        inspectionsPage.EnterEndAfterValue("2");
        inspectionsPage.VerifyRecurringDayFields();
        inspectionsPage.SelectRecurringDay("Tuesday");
        inspectionsPage.SubmitInspection();
        explicitWait(1);
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(3);

        ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate now2 = LocalDate.now(zone1).plusDays(14);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));
        System.out.println(now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        LocalDate now = LocalDate.now(zone1).plusMonths(3);
        System.out.println("Date" + now);

        LocalDate firstMonday1 = now2.with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY));
        System.out.println(firstMonday1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        LocalDate firstMonday = now1.plusDays(14).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY));
        // firstMonday=firstMonday.with(TemporalAdjusters.next(DayOfWeek.TUESDAY));
        System.out.println(firstMonday.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        Calendar c1 = Calendar.getInstance();
        System.out.println(c1.get(Calendar.DAY_OF_WEEK));
        /* if(dayOfWeek.equals("MONDAY") || dayOfWeek.equals("TUESDAY"))*/

        inspectionsPage.VerifyData("Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
        if (!(3 == Calendar.TUESDAY)) {
            inspectionsPage.VerifyData("Due Date", firstMonday1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
        } else {
            inspectionsPage.VerifyData("Due Date", firstMonday.format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
        }
        inspectionsPage.VerifyData("Frequency", "Every 2 weeks - T", "8");

        inspectionsPage.clickInsNumber();

        inspectionsPage.VerifyInsDetailsData("Date created", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        if (!(3 == Calendar.TUESDAY)) {
            inspectionsPage.VerifyInsDetailsData("Scheduled start date", now1.plusDays(6).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
        } else {
            inspectionsPage.VerifyInsDetailsData("Scheduled start date", now1.with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
            //inspectionsPage.VerifyInsDetailsData("Scheduled start date", now1.format(DateTimeFormatter.ofPattern(dtFormat)));
        }
        if (!(3 == Calendar.TUESDAY)) {
            inspectionsPage.VerifyInsDetailsData("Due date", firstMonday1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        } else {
            inspectionsPage.VerifyInsDetailsData("Due date", firstMonday.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        }
        inspectionsPage.VerifyInsDetailsData("Frequency", "Every 2 weeks - T");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1679435", "1683561"})
    @Test(priority = 1, description = "Create a recurring Inspection for Asset - Recur every other day that will end based the number of occurrences")
    public void Ins_1679435() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1679435");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.RecurringAssetInspection("Asset Inspection", "Custom", chkName, "1", name2, "multiple", "dispatch");
        explicitWait(3);
        inspectionsPage.selectFrequency("Daily");
        explicitWait(3);
        inspectionsPage.EnterFutureScheduledDate();
        inspectionsPage.VerifyRepeatDayFields("Days");
        inspectionsPage.EnterRepeatMonthValue("2");
        inspectionsPage.EnterEndAfterValue("2");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(3);

        ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate now2 = LocalDate.now(zone1).plusDays(3);
        LocalDate now3 = LocalDate.now(zone1).plusDays(1);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));
        System.out.println(now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        LocalDate now = LocalDate.now(zone1).plusMonths(3);
        System.out.println("Date" + now);

        LocalDate firstMonday = now.with(TemporalAdjusters.firstInMonth(DayOfWeek.MONDAY));
        System.out.println(firstMonday.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        inspectionsPage.VerifyData("Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
        inspectionsPage.VerifyData("Due Date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
        inspectionsPage.VerifyData("Frequency", "Every 2 days", "8");

        inspectionsPage.clickInsNumber();

        inspectionsPage.VerifyInsDetailsData("Date created", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Scheduled start date", now3.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Due date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Frequency", "Every 2 days");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1683546","1681617"})
    @Test(priority = 1, description = "Create a recurring Inspection for Unit - Recur every other day that will end based the number of occurrences")
    public void Ins_1683546() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1683546");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.RecurringUnitInspection("Unit Inspection", "Custom", chkName, "1", name2, "dispatch");
        inspectionsPage.selectFrequency("Daily");
        explicitWait(3);
        inspectionsPage.EnterFutureScheduledDate();
        inspectionsPage.VerifyRepeatDayFields("Days");
        inspectionsPage.EnterRepeatMonthValue("2");
        inspectionsPage.EnterEndAfterValue("2");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(3);

        ZoneId zone1 = ZoneId.of("UTC-6");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate now2 = LocalDate.now(zone1).plusDays(3);
        LocalDate now3 = LocalDate.now(zone1).plusDays(1);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));
        System.out.println(now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        LocalDate now = LocalDate.now(zone1).plusMonths(3);
        System.out.println("Date" + now);

        LocalDate firstMonday = now.with(TemporalAdjusters.firstInMonth(DayOfWeek.MONDAY));
        System.out.println(firstMonday.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        inspectionsPage.VerifyData("Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
        inspectionsPage.VerifyData("Due Date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
        inspectionsPage.VerifyData("Frequency", "Every 2 days", "8");

        inspectionsPage.clickInsNumber();

        inspectionsPage.VerifyInsDetailsData("Date created", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Scheduled start date", now3.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Due date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Frequency", "Every 2 days");


        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.sleep();
        inspectionsPage.cancelTheInspection("Cancel Inspection", insNumber, "N", "Y");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        insNumber = insNumber.substring(0, insNumber.length() - 1) + "2";
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.sleep();
        inspectionsPage.cancelTheInspection("Cancel Inspection", insNumber, "N", "all");

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyNoRecord();

    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1681625"})
    @Test(priority = 1, description = "Create a recurring Inspection for Apartment - Recur every other day that will end based the number of occurrences")
    public void Ins_1681625() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1681625");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.RecurringAptInspection("Apartment Inspection", "Inspection", "Amenity Inspection", "101", "schedule");
        explicitWait(3);
        inspectionsPage.selectFrequency("Daily");
        explicitWait(3);
        inspectionsPage.EnterFutureScheduledDate1();
        explicitWait(3);
        inspectionsPage.VerifyRepeatDayFields("Days");
        inspectionsPage.EnterRepeatMonthValue("2");
        inspectionsPage.EnterEndAfterValue("2");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(3);

        ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate now2 = LocalDate.now(zone1).plusDays(3);
        LocalDate now3 = LocalDate.now(zone1).plusDays(1);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));
        System.out.println(now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        LocalDate now = LocalDate.now(zone1).plusMonths(3);
        System.out.println("Date" + now);

        LocalDate firstMonday = now.with(TemporalAdjusters.firstInMonth(DayOfWeek.MONDAY));
        System.out.println(firstMonday.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        inspectionsPage.VerifyData("Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
        inspectionsPage.VerifyData("Due Date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
        inspectionsPage.VerifyData("Frequency", "Every 2 days", "8");

        inspectionsPage.clickInsNumber();

        inspectionsPage.VerifyInsDetailsData("Date created", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Scheduled start date", now3.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Due date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Frequency", "Every 2 days");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1681622"})
    @Test(priority = 1, description = "Create a recurring Inspection for Apartment - Recur once every week that will end based the number of occurrences")
    public void Ins_1681622() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1681622");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.RecurringAptInspection("Apartment Inspection", "Inspection", "Amenity Inspection", "101", "schedule");
        explicitWait(3);
        inspectionsPage.selectFrequency("Weekly");
        explicitWait(3);
        inspectionsPage.SelectCurrentDate();
        inspectionsPage.VerifyRepeatDayFields("Weekly");
        inspectionsPage.EnterRepeatMonthValue("1");
        inspectionsPage.EnterEndAfterValue("1");
        inspectionsPage.VerifyRecurringDayFields();
        inspectionsPage.SelectRecurringDay("Monday");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(3);

        ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate now2 = LocalDate.now(zone1).plusDays(7);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));
        System.out.println(now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        LocalDate secondTuesday = now2.with(TemporalAdjusters.nextOrSame(DayOfWeek.MONDAY));
        LocalDate firstTuesday = now1.with(TemporalAdjusters.nextOrSame(DayOfWeek.MONDAY));

        System.out.println(secondTuesday.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        inspectionsPage.VerifyData("Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
        inspectionsPage.VerifyData("Due Date", secondTuesday.format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
        inspectionsPage.VerifyData("Frequency", "Every week - M", "8");

        inspectionsPage.clickInsNumber();

        inspectionsPage.VerifyInsDetailsData("Date created", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Scheduled start date", firstTuesday.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Due date", secondTuesday.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Frequency", "Every week - M");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1681621"})
    @Test(priority = 1, description = "Create a recurring Inspection for Apartment - Recur everyday that will end based the number of occurrences")
    public void Ins_1681621() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1681621");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.RecurringAptInspection("Apartment Inspection", "Inspection", "Amenity Inspection", "101", "schedule");
        explicitWait(3);
        inspectionsPage.selectFrequency("Daily");
        explicitWait(3);
        inspectionsPage.SelectCurrentDate();
        inspectionsPage.VerifyRepeatDayFields("Days");
        inspectionsPage.EnterRepeatMonthValue("1");
        inspectionsPage.EnterEndAfterValue("1");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(3);

        ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate now2 = LocalDate.now(zone1).plusDays(1);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));
        System.out.println(now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        LocalDate now = LocalDate.now(zone1).plusMonths(3);
        System.out.println("Date" + now);

        LocalDate firstMonday = now.with(TemporalAdjusters.firstInMonth(DayOfWeek.MONDAY));
        System.out.println(firstMonday.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        inspectionsPage.VerifyData("Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
        inspectionsPage.VerifyData("Due Date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
        inspectionsPage.VerifyData("Frequency", "Every day", "8");

        inspectionsPage.clickInsNumber();

        inspectionsPage.VerifyInsDetailsData("Date created", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Scheduled start date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Due date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Frequency", "Every day");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1681623"})
    @Test(priority = 1, description = "Create a recurring Inspection for Apartment - Recur twice every other week that will end based the number of occurrences")
    public void Ins_1681623() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1681623");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.RecurringAptInspection("Apartment Inspection", "Inspection", "Amenity Inspection", "101", "schedule");
        explicitWait(3);
        inspectionsPage.selectFrequency("Weekly");
        explicitWait(3);
        inspectionsPage.SelectCurrentDate();
        //inspectionsPage.EnterFutureScheduledDate();
        inspectionsPage.VerifyRepeatDayFields("Weekly");
        inspectionsPage.EnterRepeatMonthValue("2");
        inspectionsPage.EnterEndAfterValue("2");
        inspectionsPage.VerifyRecurringDayFields();
        inspectionsPage.SelectRecurringDay("Tuesday");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(3);

        Calendar c1 = Calendar.getInstance();
        int day=Calendar.TUESDAY;
        int today= c1.get(Calendar.DAY_OF_WEEK);
        inspectionsPage.verifyReccurenceData(today, day - 1, "Every 2 weeks - T");

       /* int day=c1.get(Calendar.DAY_OF_WEEK);
        switch(day) {
            case Calendar.MONDAY :
                inspectionsPage.VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(dtFormat)), "3");
                inspectionsPage.VerifyData("Due date", LocalDate.now(zone1).plusDays(12).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)),"4");
                inspectionsPage.VerifyData("Frequency", "Every 2 weeks - T", "8");
                inspectionsPage.clickInsNumber();
                inspectionsPage.VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)));
                inspectionsPage.VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(13).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)));
                inspectionsPage.VerifyInsDetailsData("Frequency", "Every 2 weeks - T");
                break;
            case Calendar.TUESDAY:
                inspectionsPage.VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(dtFormat)), "3");
                inspectionsPage.VerifyData("Due date", LocalDate.now(zone1).plusDays(12).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)),"4");
                inspectionsPage.VerifyData("Frequency", "Every 2 weeks - T", "8");
                inspectionsPage.clickInsNumber();
                inspectionsPage.VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)));
                inspectionsPage.VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(13).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)));
                inspectionsPage.VerifyInsDetailsData("Frequency", "Every 2 weeks - T");
                break;
            case Calendar.WEDNESDAY:
                inspectionsPage.VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(dtFormat)), "3");
                inspectionsPage.VerifyData("Due date", LocalDate.now(zone1).plusDays(26).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)),"4");
                inspectionsPage.VerifyData("Frequency", "Every 2 weeks - T", "8");
                inspectionsPage.clickInsNumber();
                inspectionsPage.VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(13).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)));
                inspectionsPage.VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(26).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)));
                inspectionsPage.VerifyInsDetailsData("Frequency", "Every 2 weeks - T");
                break;
            case Calendar.THURSDAY:
                inspectionsPage.VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(dtFormat)), "3");
                inspectionsPage.VerifyData("Due date", LocalDate.now(zone1).plusDays(25).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)),"4");
                inspectionsPage.VerifyData("Frequency", "Every 2 weeks - T", "8");
                inspectionsPage.clickInsNumber();
                inspectionsPage.VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(13).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)));
                inspectionsPage.VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(25).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)));
                inspectionsPage.VerifyInsDetailsData("Frequency", "Every 2 weeks - T");
                break;
            case Calendar.FRIDAY:
                inspectionsPage.VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(dtFormat)), "3");
                inspectionsPage.VerifyData("Due date", LocalDate.now(zone1).plusDays(24).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)),"4");
                inspectionsPage.VerifyData("Frequency", "Every 2 weeks - T", "8");
                inspectionsPage.clickInsNumber();
                inspectionsPage.VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(13).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)));
                inspectionsPage.VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(24).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)));
                inspectionsPage.VerifyInsDetailsData("Frequency", "Every 2 weeks - T");
            case Calendar.SATURDAY:
                inspectionsPage.VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(dtFormat)), "3");
                inspectionsPage.VerifyData("Due date", LocalDate.now(zone1).plusDays(23).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)),"4");
                inspectionsPage.VerifyData("Frequency", "Every 2 weeks - T", "8");
                inspectionsPage.clickInsNumber();
                inspectionsPage.VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(13).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)));
                inspectionsPage.VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(23).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)));
                inspectionsPage.VerifyInsDetailsData("Frequency", "Every 2 weeks - T");
            default:
                inspectionsPage.VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(dtFormat)), "3");
                inspectionsPage.VerifyData("Due date", LocalDate.now(zone1).plusDays(22).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)),"4");
                inspectionsPage.clickInsNumber();
                inspectionsPage.VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(13).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)));
                inspectionsPage.VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(22).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)));
                inspectionsPage.VerifyInsDetailsData("Frequency", "Every 2 weeks - T");
        }*/

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1681620"})
    @Test(priority = 1, description = "Create a recurring Inspection for Common Area - Recur on first Monday of every 3 months that will end based the number of occurrences")
    public void Ins_1681620() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1681620");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.RecurringCommonAreaInspection("Common Area Inspection", "Custom", chkName, "Building 1");
        explicitWait(3);
        inspectionsPage.selectFrequency("Monthly");
        explicitWait(3);
        inspectionsPage.EnterFutureScheduledDate();
        inspectionsPage.VerifyRepeatMonthsFields();
        inspectionsPage.EnterRepeatMonthValue("3");
        inspectionsPage.EnterEndAfterValue("3");
        inspectionsPage.SelectFirstMonday();
        inspectionsPage.sleep();
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(3);

        ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate now2 = LocalDate.now().plusDays(1);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));
        System.out.println(now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        LocalDate now = LocalDate.now(zone1).plusMonths(3);
        System.out.println("Date" + now);

        LocalDate firstMonday = now.with(TemporalAdjusters.firstInMonth(DayOfWeek.MONDAY));
        System.out.println(firstMonday.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        inspectionsPage.VerifyData("Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
        inspectionsPage.VerifyData("Due Date", firstMonday.format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
        inspectionsPage.VerifyData("Frequency", "1st M - every 3 months", "8");

        inspectionsPage.clickInsNumber();

        inspectionsPage.VerifyInsDetailsData("Date created", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Scheduled start date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Due date", firstMonday.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Frequency", "1st M - every 3 months");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1681618"})
    @Test(priority = 1, description = "Create a recurring Inspection for Common Area- - Recur twice every other week that will end based the number of occurrences")
    public void Ins_1681618() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1681618");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.RecurringCommonAreaInspection("Common Area Inspection", "Custom", chkName, "Building 1");
        explicitWait(3);
        inspectionsPage.selectFrequency("Weekly");
        explicitWait(3);
        inspectionsPage.SelectCurrentDate();
        inspectionsPage.VerifyRepeatDayFields("Weekly");
        inspectionsPage.EnterRepeatMonthValue("2");
        inspectionsPage.EnterEndAfterValue("2");
        inspectionsPage.VerifyRecurringDayFields();
        inspectionsPage.SelectRecurringDay("Tuesday");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(3);
        Calendar c1 = Calendar.getInstance();
        int day = Calendar.TUESDAY;
        int today = c1.get(Calendar.DAY_OF_WEEK);
        inspectionsPage.verifyReccurenceData(today, day - 1, "Every 2 weeks - T");

     /*   ZoneId zone1 = ZoneId.of("UTC-6");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate now2 = LocalDate.now(zone1).plusDays(14);
        LocalDate now3 = LocalDate.now(zone1).plusDays(7);
        System.out.print(now2 + "now2");
        now1.format(DateTimeFormatter.ofPattern(dtFormat));
        System.out.println(now1.format(DateTimeFormatter.ofPattern(dtFormat)));

//        LocalDate now = LocalDate.now(zone1).plusMonths(3);
//        System.out.println("Date"+now);

        LocalDate secondTuesday = now2.with(TemporalAdjusters.nextOrSame(DayOfWeek.WEDNESDAY));
        LocalDate firstTuesday = now1.with(TemporalAdjusters.nextOrSame(DayOfWeek.WEDNESDAY));

        System.out.println(firstTuesday.format(DateTimeFormatter.ofPattern(dtFormat)));

        inspectionsPage.VerifyData("Created Date", now1.format(DateTimeFormatter.ofPattern(dtFormat)), "3");
        inspectionsPage.VerifyData("Due Date", secondTuesday.format(DateTimeFormatter.ofPattern(dtFormat)), "4");
        inspectionsPage.VerifyData("Frequency", "Every 2 weeks - W", "8");

        inspectionsPage.clickInsNumber();

        inspectionsPage.VerifyInsDetailsData("Date created", now1.format(DateTimeFormatter.ofPattern(dtFormat)));
        try {
            inspectionsPage.VerifyInsDetailsData("Scheduled start date", firstTuesday.format(DateTimeFormatter.ofPattern(dtFormat)));
        } catch (Exception ex) {
            inspectionsPage.VerifyInsDetailsData("Scheduled start date", now3.with(TemporalAdjusters.nextOrSame(DayOfWeek.WEDNESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)));
        }
        inspectionsPage.VerifyInsDetailsData("Due date", secondTuesday.format(DateTimeFormatter.ofPattern(dtFormat)));
        inspectionsPage.VerifyInsDetailsData("Frequency", "Every 2 weeks - W");*/

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1679436"})
    @Test(priority = 1, description = "Create a recurring Inspection for Common Area - Recur everyday that will end based the number of occurrences")
    public void Ins_1679436() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1679436");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.RecurringCommonAreaInspection("Common Area Inspection", "Custom", chkName, "Building 1");
        explicitWait(3);
        inspectionsPage.selectFrequency("Daily");
        explicitWait(3);
        inspectionsPage.SelectCurrentDate();
        inspectionsPage.VerifyRepeatDayFields("Days");
        inspectionsPage.EnterRepeatMonthValue("1");
        inspectionsPage.EnterEndAfterValue("1");
        inspectionsPage.SubmitInspection();
        explicitWait(2);
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(3);

        ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate now2 = LocalDate.now(zone1).plusDays(1);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));
        System.out.println(now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        LocalDate now = LocalDate.now(zone1).plusMonths(3);
        System.out.println("Date" + now);

        LocalDate firstMonday = now.with(TemporalAdjusters.firstInMonth(DayOfWeek.MONDAY));
        System.out.println(firstMonday.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        inspectionsPage.VerifyData("Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
        inspectionsPage.VerifyData("Due Date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
        inspectionsPage.VerifyData("Frequency", "Every day", "8");

        inspectionsPage.clickInsNumber();

        inspectionsPage.VerifyInsDetailsData("Date created", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Scheduled start date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Due date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Frequency", "Every day");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063814"})
    @Test(priority = 1, description = "Create a recurring Inspection for Asset- Recur on first Monday of every 3 months that will end on a specific date")
    public void Ins_1063814() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063814");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);

        inspectionsPage.RecurringAssetInspection("Asset Inspection", "Custom", chkName, "1", name2, "multiple", "dispatch");
        explicitWait(3);
        inspectionsPage.selectFrequency("Monthly");
        explicitWait(3);
        inspectionsPage.EnterFutureScheduledDate();
        inspectionsPage.VerifyRepeatMonthsFields();
        inspectionsPage.EnterRepeatMonthValue("3");
        inspectionsPage.EnterEndAfterDate(1);
        inspectionsPage.SelectFirstMonday();
        inspectionsPage.Wait();
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(3);

        ZoneId zone1 = ZoneId.of("UTC-6");

        LocalDate now1 = LocalDate.now(zone1);

        LocalDate now2 = LocalDate.now().plusDays(1);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));
        System.out.println(now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        LocalDate now = LocalDate.now(zone1).plusMonths(3);
        System.out.println("Date" + now);

        LocalDate firstMonday = now.with(TemporalAdjusters.firstInMonth(DayOfWeek.MONDAY));
        System.out.println(firstMonday.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        inspectionsPage.VerifyData("Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
        inspectionsPage.VerifyData("Due Date", firstMonday.format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
        inspectionsPage.VerifyData("Frequency", "1st M - every 3 months", "8");

        inspectionsPage.clickInsNumber();
        String scheduleDate = now2.format(DateTimeFormatter.ofPattern(prodDtFormat));
        String endDate = firstMonday.format(DateTimeFormatter.ofPattern(prodDtFormat));


        inspectionsPage.VerifyInsDetailsData("Date created", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Scheduled start date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Due date", firstMonday.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Frequency", "1st M - every 3 months");
        inspectionsPage.VerifyInsDetailsData("Recurring dates", scheduleDate + " - " + endDate);


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063809"})
    @Test(priority = 1, description = "Create a recurring Inspection for Asset - Recur twice every other week that will end on a specific date")
    public void Ins_1063809() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063809");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.RecurringAssetInspection("Asset Inspection", "Custom", chkName, "1", name2, "multiple", "dispatch");
        explicitWait(3);
        inspectionsPage.selectFrequency("Weekly");
        explicitWait(3);
        inspectionsPage.SelectCurrentDate();
        inspectionsPage.VerifyRepeatDayFields("Weekly");
        inspectionsPage.SelectRecurringDay("Tuesday");
        inspectionsPage.EnterRepeatMonthValue("2");
        inspectionsPage.EnterEndTuesday();
        inspectionsPage.VerifyRecurringDayFields();
        inspectionsPage.SubmitInspection();
        explicitWait(5);
        inspectionsPage.selectSearchType("Inspection Number");
        String insNumber = inspectionsPage.readInspectionNumber();
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(3);
        Calendar c1 = Calendar.getInstance();
        int day = Calendar.TUESDAY;
        int today = c1.get(Calendar.DAY_OF_WEEK);
        inspectionsPage.verifyReccurenceData(today, day - 1, "Every 2 weeks - T");
        ZoneId zone1 = ZoneId.of("UTC-5");
      /*  ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate now3 = LocalDate.now();
        LocalDate now2 = LocalDate.now(zone1).plusDays(7);
        LocalDate now4 = LocalDate.now(zone1).plusDays(1);
        now1.format(DateTimeFormatter.ofPattern(dtFormat));
        System.out.println(now1.format(DateTimeFormatter.ofPattern(dtFormat)));

        LocalDate now = LocalDate.now(zone1).plusMonths(3);
        System.out.println("Date" + now);
        LocalDate firstMonday1 = now2.with(TemporalAdjusters.next(DayOfWeek.TUESDAY));
        System.out.println(firstMonday1.format(DateTimeFormatter.ofPattern(dtFormat)));
        LocalDate firstMonday = now1.with(TemporalAdjusters.next(DayOfWeek.TUESDAY)).plusDays(14);
        firstMonday = firstMonday.with(TemporalAdjusters.next(DayOfWeek.TUESDAY));
        LocalDate firstMon1 = now1.with(TemporalAdjusters.next(DayOfWeek.TUESDAY)).plusDays(7);
        firstMon1 = firstMon1.with(TemporalAdjusters.next(DayOfWeek.TUESDAY));
        System.out.println(firstMonday.format(DateTimeFormatter.ofPattern(dtFormat)));

        inspectionsPage.VerifyData("Created Date", now1.format(DateTimeFormatter.ofPattern(dtFormat)), "3");
        try {
            inspectionsPage.VerifyData("Due Date", firstMonday.format(DateTimeFormatter.ofPattern(dtFormat)), "4");
        } catch (Exception ex) {
            inspectionsPage.VerifyData("Due Date", firstMon1.format(DateTimeFormatter.ofPattern(dtFormat)), "4");
        }
        inspectionsPage.VerifyData("Frequency", "Every 2 weeks - T", "8");

        inspectionsPage.clickInsNumber();

        String scheduleDate = now3.format(DateTimeFormatter.ofPattern(dtFormat));
        String endDate = firstMonday.format(DateTimeFormatter.ofPattern(dtFormat));

        inspectionsPage.VerifyInsDetailsData("Date created", now1.format(DateTimeFormatter.ofPattern(dtFormat)));
        try {
            inspectionsPage.VerifyInsDetailsData("Scheduled start date", firstMonday1.format(DateTimeFormatter.ofPattern(dtFormat)));
        } catch (Exception ex) {
            inspectionsPage.VerifyInsDetailsData("Scheduled start date", now4.with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)));
        }
        try {
            inspectionsPage.VerifyInsDetailsData("Due date", firstMonday.format(DateTimeFormatter.ofPattern(dtFormat)));
        } catch (Exception ex) {
            inspectionsPage.VerifyInsDetailsData("Due date", firstMon1.format(DateTimeFormatter.ofPattern(dtFormat)));
        }
        inspectionsPage.VerifyInsDetailsData("Frequency", "Every 2 weeks - T");*/


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063815"})
    @Test(priority = 1, description = "Create a recurring Inspection for Asset - Recur every other day that will end on a specific date")
    public void Ins_1063815() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063815");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate now2 = LocalDate.now(zone1).plusDays(3);
        LocalDate now3 = LocalDate.now(zone1).plusDays(1);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));
        System.out.println(now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        LocalDate now = LocalDate.now(zone1).plusMonths(3);
        System.out.println("Date" + now);

        LocalDate firstMonday = now.with(TemporalAdjusters.firstInMonth(DayOfWeek.MONDAY));
        System.out.println(firstMonday.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.RecurringAssetInspection("Asset Inspection", "Custom", chkName, "1", name2, "single", "dispatch");
        explicitWait(3);
        inspectionsPage.selectFrequency("Daily");
        explicitWait(3);
        inspectionsPage.enterFutureStartDate();
        inspectionsPage.VerifyRepeatDayFields("Days");
        inspectionsPage.EnterRepeatMonthValue("2");
        inspectionsPage.sendKeys(inspectionsPage.endDateText, now2.format(DateTimeFormatter.ofPattern(dtFormat)), "");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(3);


        inspectionsPage.VerifyData("Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
        inspectionsPage.VerifyData("Due Date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
        inspectionsPage.VerifyData("Frequency", "Every 2 days", "8");

        inspectionsPage.clickInsNumber();

        inspectionsPage.VerifyInsDetailsData("Date created", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Scheduled start date", now3.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Due date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        inspectionsPage.VerifyInsDetailsData("Frequency", "Every 2 days");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063802"})
    @Test(priority = 1, description = "Create a recurring Inspection for Asset - Recur once every week that will end on a specific date")
    public void Ins_10638020() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063802");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        ZoneId zone1 = ZoneId.of("UTC-6");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate now2 = LocalDate.now(zone1).plusDays(7);
        now1.format(DateTimeFormatter.ofPattern(dtFormat));
        System.out.println(now1.format(DateTimeFormatter.ofPattern(dtFormat)));

        LocalDate now = LocalDate.now(zone1).plusMonths(3);
        System.out.println("Date" + now);


        LocalDate firstMonday1 = now1.with(TemporalAdjusters.next(DayOfWeek.TUESDAY));
        System.out.println(firstMonday1.format(DateTimeFormatter.ofPattern(dtFormat)));
        LocalDate firstMonday = now2.with(TemporalAdjusters.next(DayOfWeek.TUESDAY));
        System.out.println(firstMonday.format(DateTimeFormatter.ofPattern(dtFormat)));


        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.RecurringAssetInspection("Asset Inspection", "Custom", chkName, "1", name2, "multiple", "dispatch");
        explicitWait(3);
        inspectionsPage.selectFrequency("Weekly");
        explicitWait(3);
        inspectionsPage.SelectCurrentDate();
        inspectionsPage.VerifyRepeatDayFields("Weekly");
        inspectionsPage.EnterRepeatMonthValue("1");
        inspectionsPage.VerifyRecurringDayFields();
        inspectionsPage.SelectRecurringDay("Tuesday");
        inspectionsPage.sendKeys(inspectionsPage.endDateText, firstMonday.format(DateTimeFormatter.ofPattern(dtFormat)), "");

        inspectionsPage.SubmitInspection();
        explicitWait(5);
        inspectionsPage.selectSearchType("Inspection Number");
        String insNumber = inspectionsPage.readInspectionNumber();
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(3);


        inspectionsPage.VerifyData("Created Date", now1.format(DateTimeFormatter.ofPattern(dtFormat)), "3");
        inspectionsPage.VerifyData("Due Date", firstMonday.format(DateTimeFormatter.ofPattern(dtFormat)), "4");
        inspectionsPage.VerifyData("Frequency", "Every week - T", "8");

        inspectionsPage.clickInsNumber();

        inspectionsPage.VerifyInsDetailsData("Date created", now1.format(DateTimeFormatter.ofPattern(dtFormat)));
        inspectionsPage.VerifyInsDetailsData("Scheduled start date", firstMonday1.format(DateTimeFormatter.ofPattern(dtFormat)));
        inspectionsPage.VerifyInsDetailsData("Due date", firstMonday.format(DateTimeFormatter.ofPattern(dtFormat)));
        inspectionsPage.VerifyInsDetailsData("Frequency", "Every week - T");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1577935"})
    @Test(priority = 1, description = "Create Common area Inspection assigned to Inspection type Inspection event with associated Assets to a Checklist Item")
    public void Ins_1577935() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1577935");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createCommonAreaInsWithAsset("","Common Area Inspection", "Inspection", "Pool Inspection", "Building", "Once", "Dispatch","");
        inspectionsPage.verifyAssetsInSelectAssetAside("Common Area");
        inspectionsPage.associateAssetToChecklist("Single Asset");
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(2);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.verifyChecklistItemDisplayed("Common Area");
        explicitWait(3);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1577936"})
    @Test(priority = 1, description = "Create Multiple Unit Inspections assigned to Inspection type Inspection event with associated Assets to a Checklist Item")
    public void Ins_1577936() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1577936");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createMultipleUnitInspection("Unit Inspection", "Inspection", "Pool Inspection", "1", "305", "306", "Once", "Dispatch", "NA");
        inspectionsPage.verifyAssetsInSelectAssetAside("Multiple Units");
        inspectionsPage.associateAssetToChecklist("Multiple Assets");
        explicitWait(5);
        String insNumber1 = inspectionsPage.getInspectionNumber();
        String insNumber2 = inspectionsPage.getInspectionNumber2();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        explicitWait(2);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.verifyChecklistItemDisplayed("Multiple Units");
        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber2);
        explicitWait(2);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.verifyChecklistItemDisplayed("Multiple Units");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1577937"})
    @Test(priority = 1, description = "Create Multiple Common area Inspections assigned to Inspection type Inspection event with associated Assets to a Checklist Item")
    public void Ins_1577937() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1577937");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createMultipleCommonAreaInspection("Common Area Inspection", "Inspection", "Pool Inspection", "Building", "Generator", "Once");
        explicitWait(3);
        inspectionsPage.verifyAssetsInSelectAssetAside("Multiple Common Area");
        inspectionsPage.associateAssetToChecklist("Multiple Assets");
        explicitWait(4);
        String insNumber1 = inspectionsPage.getInspectionNumber();
        String insNumber2 = inspectionsPage.getInspectionNumber2();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.verifyChecklistItemDisplayed("Multiple Common Area");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber2);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.verifyChecklistItemDisplayed("Multiple Common Area");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1621463"})
    @Test(priority = 1, description = "[createRelatedSR on INS] Create related SR from Inspection type Inspection Event to a checklist item with associated Asset")
    public void Ins_1621463() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1621463");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Inspection", "pay", "1", "103", "Once");
        inspectionsPage.associateAssetToChecklist("Single Asset");
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklist("Inspection", "New Service Request", "Unit", "5", 2);
        serviceRequestsPage.addRelatedSrWithAssetAssociated("New Service Request", "Inspection", "Carpet damaged", "Associated", 3);
        serviceRequestsPage.clickOnSrLink(3);
        serviceRequestsPage.verifyAssetInGeneral("9874968413521921");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("9874968413521921");
        serviceRequestsPage.closeEditSrAside();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1607962"})
    @Test(priority = 1, description = "[createRelated SR on INS] Create related SR with Asset from Inspection type Inspection Event when there are Multiple created Assets similar to the checklist item")
    public void Ins_1607962() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1607962");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Inspection", "Pool Inspection", "1", "307", "Once");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklist("Inspection", "New Service Request", "Unit", "5", 2);
        serviceRequestsPage.addRelatedSrWithAssetAssociated("New Service Request", "Inspection", "Pool", "Multiple", 1);
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifyAssetInGeneral("9874968413521928");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("9874968413521928");
        serviceRequestsPage.closeEditSrAside();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1608228"})
    @Test(priority = 1, description = "[createRelatedSR on INS] Create related SR withOUT Asset from Inspection type Inspection Event when there are Multiple created Assets similar to the checklist item")
    public void Ins_1608228() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1608228");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Inspection", "Pool Inspection", "1", "307", "Once");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklist("Inspection", "New Service Request", "Unit", "5", 2);
        explicitWait(10);
        serviceRequestsPage.addRelatedSrWithAssetAssociated("New Service Request", "Inspection", "Pool", "without asset", 1);
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifyAssetNotDisplayedInSrDetail();
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetNotSelectedInEditSr("Inspection");
        serviceRequestsPage.closeEditSrAside();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1608229"})
    @Test(priority = 1, description = "[createRelatedSR on INS] Create related SR from Inspection type Inspection Event when ONLY 1 created Asset similar to the checklist item")
    public void Ins_1608229() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1608229");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Inspection", "pay", "1", "103", "Once");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklist("Inspection", "New Service Request", "Unit", "5", 2);
        serviceRequestsPage.addRelatedSrWithAssetAssociated("New Service Request", "Inspection", "Sauna", "Single", 3);
        serviceRequestsPage.clickOnSrLink(3);
        serviceRequestsPage.verifyAssetInGeneral("9874968413521921");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("9874968413521921");
        serviceRequestsPage.closeEditSrAside();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1622081"})
    @Test(priority = 1, description = "[createRelated SR on INS] Create related SR with Asset from Custom type Inspection Event when there are Multiple created Assets similar to the checklist item")
    public void Ins_1622081() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1622081");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Custom", "Property Fire Hazard Checklist", "1", "307", "Once");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklist("Custom", "New Service Request", "Unit", "5", 2);
        serviceRequestsPage.addRelatedSrWithAssetAssociated("New Service Request", "Custom", "Fire extinguisher", "Multiple", 1);
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifyAssetInGeneral("9874968413521928");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("9874968413521928");
        serviceRequestsPage.closeEditSrAside();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1622082"})
    @Test(priority = 1, description = "[createRelatedSR on INS] Create related SR withOUT Asset from Custom type Inspection Event when there are Multiple created Assets similar to the checklist item")
    public void Ins_1622082() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1622082");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Custom", "Property Fire Hazard Checklist", "1", "307", "Once");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklist("Custom", "New Service Request", "Unit", "5", 2);
        serviceRequestsPage.addRelatedSrWithAssetAssociated("New Service Request", "Custom", "Fire extinguisher", "without asset", 1);
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifyAssetNotDisplayedInSrDetail();
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetNotSelectedInEditSr("Custom");
        serviceRequestsPage.closeEditSrAside();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1622083"})
    @Test(priority = 1, description = "[createRelatedSR on INS] Create related SR from Custom type Inspection Event when ONLY 1 created Asset similar to the checklist item")
    public void Ins_1622083() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1622083");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Custom", chkName, "1", "103", "Once");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklist("Custom", "New Service Request", "Unit", "5", 2);
        serviceRequestsPage.addRelatedSrWithAssetAssociated("New Service Request", "Custom", "Carpet damaged", "Single", 1);
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifyAssetInGeneral("9874968413521920");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("9874968413521920");
        serviceRequestsPage.closeEditSrAside();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1622084"})
    @Test(priority = 1, description = "[createRelated SR on INS] Create related SR with Asset from Standard type Inspection Event when there are Multiple created Assets similar to the checklist item")
    public void Ins_1622084() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1622084");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Standard", "Pool Inspection", "1", "307", "Once");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklist("Standard", "New Service Request", "Unit", "5", 2);
        serviceRequestsPage.addRelatedSrWithAssetAssociated("New Service Request", "Standard", "Pool", "Multiple", 1);
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifyAssetInGeneral("9874968413521923");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("9874968413521923");
        serviceRequestsPage.closeEditSrAside();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1622085"})
    @Test(priority = 1, description = "[createRelated SR on INS] Create related SR with Asset from Standard type Inspection Event when there are Multiple created Assets similar to the checklist item")
    public void Ins_1622085() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1622085");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Standard", "Pool Inspection", "1", "307", "Once");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklist("Standard", "New Service Request", "Unit", "5", 2);
        serviceRequestsPage.addRelatedSrWithAssetAssociated("New Service Request", "Standard", "Pool", "without asset", 1);
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifyAssetNotDisplayedInSrDetail();
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetNotSelectedInEditSr("Standard");
        serviceRequestsPage.closeEditSrAside();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1622086"})
    @Test(priority = 1, description = "[createRelatedSR on INS] Create related SR from Standard type Inspection Event when ONLY 1 created Asset similar to the checklist item")
    public void Ins_1622086() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1622086");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Standard", "pay", "1", "103", "Once");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklist("Standard", "New Service Request", "Unit", "5", 2);
        serviceRequestsPage.addRelatedSrWithAssetAssociated("New Service Request", "Standard", "Carpet damaged", "Single", 1);
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifyAssetInGeneral("9874968413521920");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("9874968413521920");
        serviceRequestsPage.closeEditSrAside();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"907748"})
    @Test(priority = 1, description = "Complete Standard Type Inspection Event on Inspection List view")
    public void Ins_907748() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("907748");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Standard", "Pool Inspection", "1", "103", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.clickComments();
        inspectionsPage.ClickSaveCheckList();
        inspectionsPage.VerifyResponses();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.completeInspectionFromListView("Complete Inspection");
        inspectionsPage.verifyDataInCompleteInsAsidePanel(insNumber, propertyName, "1-103", "Pool Inspection");
        inspectionsPage.ClickCompletedTab(insNumber, "Completed");
        inspectionsPage.verifyCompletedInspectionDetails("Pool Inspection");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"914445", "1965461"})
    @Test(priority = 1, description = "Complete Custom Type Inspection Event on Inspection List view")
    public void Ins_914445() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("914445");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Custom", chkName, "1", "103", "Once");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.clickComments();
        inspectionsPage.ClickSaveCheckList();
        inspectionsPage.VerifyResponses();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.completeInspectionFromListView("Complete Inspection");
        inspectionsPage.verifyDataInCompleteInsAsidePanel(insNumber, propertyName, "1-103", "INSPECTION CPO1");
//        inspectionsPage.ClickCompletedTab(insNumber,"Completed");

        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Completed Past 7 Days");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyStatusInCompletedTab("Completed", 5);
        inspectionsPage.verifyCompletedInspectionDetails("INSPECTION CPO1");


        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(3);
        inspectionsPage.VerifyReOpenInspection("Re-open Inspection");
        inspectionsPage.VerifyReopenInspectionFields(insNumber, "1-103", "INSPECTION CPO1");
        inspectionsPage.click(inspectionsPage.reopenCancelBtn, "Clicked on Cancel Button in Reopen Section");
        inspectionsPage.VerifyReOpenInspection("Re-open Inspection");
        inspectionsPage.VerifyReopenInspectionFields(insNumber, "1-103", "INSPECTION CPO1");
        inspectionsPage.click(inspectionsPage.reopenSubmitBtn, "Clicked on Submit Button in Reopen Section");
        inspectionsPage.verifyToastMessage("Inspection Re-opened!");

        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyStatus("Dispatched", techSmith);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.VerifyOverFlowsAfterReOpenInspection();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"914448", "2073124"})
    @Test(priority = 1, description = "Complete Inspection Type Inspection Event on Inspection List view")
    public void Ins_914448() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("914448");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Inspection", chkName, "1", name2, "Once");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.clickComments();
        inspectionsPage.ClickSaveCheckList();
        inspectionsPage.VerifyResponses();

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);

        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.ClickCompleteCheckList();
        explicitWait(4);
       /* leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.completeInspectionFromListView("Complete Inspection");
        inspectionsPage.verifyDataInCompleteInsAsidePanel(insNumber, propertyName, "1-103", chkName);*/
        inspectionsPage.ClickCompletedTab(insNumber, "Completed");
        inspectionsPage.verifyCompletedInspectionDetails("INSPECTION CPO");


        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        //inspectionsPage.createInspection("Unit Inspection","Custom","Custom 1","1","102","Once");
        inspectionsPage.createInspection("Unit Inspection", "Inspection", chkName, "1", name2, "Once");

        String insNumber1 = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        explicitWait(8);
        inspectionsPage.clickOnChecklistName();
        explicitWait(3);
        inspectionsPage.VerifyShowInspectionResults(insNumber, "Fair", prodDtFormat);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"915615"})
    @Test(priority = 1, description = "Complete Standard Type Inspection Event on Inspection Details Page")
    public void Ins_915615() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("915615");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Standard", "Pool Inspection", "1", "103", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.clickComments();
        inspectionsPage.ClickSaveCheckList();
        //  inspectionsPage.ClickCompleteCheckList();
        inspectionsPage.VerifyResponses();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        inspectionsPage.clickOnGeneralTab();
        inspectionsPage.completeInspectionInDetailView("Complete Inspection");
        inspectionsPage.verifyDataInCompleteInsAsidePanel(insNumber, propertyName, "1-103", "Pool Inspection");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
//        inspectionsPage.ClickCompletedTab(insNumber,"Completed");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Completed Past 7 Days");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyStatusInCompletedTab("Completed", 5);
        inspectionsPage.verifyCompletedInspectionDetails("Pool Inspection");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063156"})
    @Test(priority = 1, description = "Add Inspection Notes")
    public void Ins_1063156() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063156");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Standard", "HUD Inspection - Move In", "1", "101", "Once");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.clickToAddInsNotes();
        inspectionsPage.verifyInspectionNotes();
        inspectionsPage.addInsGeneralNotes();
        inspectionsPage.verifyEnteredCommentInGeneralNotes("Test Inspection");
        inspectionsPage.clickOnViewAllLink();
        inspectionsPage.verifyCommentInInsNotesHistory("Test Inspection");
        inspectionsPage.verifyCommentInActivityTab("Test Inspection");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063226"})
    @Test(priority = 1, description = "Delete Inspection Notes")
    public void Ins_1063226() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063226");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Standard", "HUD Inspection - Move In", "1", "101", "Once");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.clickToAddInsNotes();
        inspectionsPage.verifyInspectionNotes();
        inspectionsPage.addInsGeneralNotes();
        inspectionsPage.verifyEnteredCommentInGeneralNotes("Test Inspection");
        inspectionsPage.clickOnViewAllLink();
        inspectionsPage.deleteInspectionNotes();
        inspectionsPage.verifyCommentsNotDisplayedInActivityTab();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1762515"})
    @Test(priority = 1, description = "Edit Inspection Notes")
    public void Ins_1762515() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1762515");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Standard", "HUD Inspection - Move In", "1", "101", "Once");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.clickToAddInsNotes();
        inspectionsPage.addInsGeneralNotes();
        inspectionsPage.clickOnViewAllLink();
        inspectionsPage.editInspectionNotes("Updated Notes");
        inspectionsPage.verifyCommentInActivityTab("Updated Notes");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063116"})
    @Test(priority = 1, description = "Create a recurring inspection for Unit - Recur every day that will end on a specific date")
    public void Ins_1063116() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063116");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringUnitInspection("Unit Inspection", "Custom", chkName, "1", name2, "schedule");
        inspectionsPage.selectFrequency("Daily");
        explicitWait(3);
        inspectionsPage.verifyStartDate();
        inspectionsPage.VerifyRepeatDayFields("days");
        inspectionsPage.EnterRepeatMonthValue("1");
        String endDate = inspectionsPage.enterFutureEndDate("10");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyColourOfNewInspection();
        inspectionsPage.verifyInsData(1, "Every day", "NA");
        inspectionsPage.clickInsNumber();
        inspectionsPage.verifyInsDetailPageData(1, "Every day", "today", endDate, "NA");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063147"})
    @Test(priority = 1, description = "Create a recurring Inspection for Unit - Recur every month that will end on a specific date")
    public void Ins_1063147() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063147");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringUnitInspection("Unit Inspection", "Inspection", chkName, "1", name2, "schedule");
        inspectionsPage.selectFrequency("Monthly");
        explicitWait(3);
        inspectionsPage.verifyStartDate();
        inspectionsPage.VerifyRepeatMonthsFields();
        inspectionsPage.clickOnRepeatThisDate();
        inspectionsPage.EnterRepeatMonthValue("1");
        String endDate = inspectionsPage.enterFutureEndDate("10");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyColourOfNewInspection();
        Calendar cal = Calendar.getInstance();
        int monthMaxDays = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
        inspectionsPage.verifyInsData(monthMaxDays, "every month", "NA");
        inspectionsPage.clickInsNumber();
        inspectionsPage.verifyInsDetailPageData(monthMaxDays, "every month", "today", endDate, "NA");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063140"})
    @Test(priority = 1, description = "Create a recurring Inspection for Unit - Recur once every week that will end on a specific date")
    public void Ins_1063140() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063140");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringUnitInspection("Unit Inspection", "Inspection", chkName, "1", name2, "schedule");
        inspectionsPage.selectFrequency("Weekly");
        explicitWait(3);
        inspectionsPage.verifyStartDate();
        inspectionsPage.VerifyRecurringDayFields();
        inspectionsPage.VerifyRepeatDayFields("weeks");
        inspectionsPage.SelectRecurringDay("Tuesday");
        inspectionsPage.EnterRepeatMonthValue("1");
        String endDate = inspectionsPage.enterFutureEndDate("10");
        inspectionsPage.SubmitInspection();
        explicitWait(1);
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyColourOfNewInspection();
     /*   inspectionsPage.verifyInsData(7, "Every week - T", "NA");
        inspectionsPage.clickInsNumber();
        inspectionsPage.verifyInsDetailPageData(7, "Every week - T", "today", endDate, "NA");
*/
        Calendar c1 = Calendar.getInstance();
        int day = Calendar.TUESDAY;
        int today = c1.get(Calendar.DAY_OF_WEEK);
        inspectionsPage.verifyWeekReccurenceData(today, day - 1, "Every week - T");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063141"})
    @Test(priority = 1, description = "Create a recurring Inspection for Unit - Recur twice every other week that will end on a specific date")
    public void Ins_1063141() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063141");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringUnitInspection("Unit Inspection", "Inspection", chkName, "1", name2, "schedule");
        inspectionsPage.selectFrequency("Weekly");
        explicitWait(3);
        inspectionsPage.enterFutureStartDate();

        inspectionsPage.selectTwoRecurringDay("Monday", "Tuesday");
        inspectionsPage.EnterRepeatMonthValue("2");
        String endDate = inspectionsPage.enterFutureEndDate("24");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        //inspectionsPage.verifyColourOfNewInspection();
     /*   inspectionsPage.verifyInsData(12, "Every 2 weeks - MT", "NA");
        inspectionsPage.clickInsNumber();
        System.out.println("endDate" + endDate);
        inspectionsPage.verifyInsDetailPageData(12, "Every 2 weeks - MT", "future", endDate, "NA");*/
        Calendar c1 = Calendar.getInstance();
        int day = Calendar.MONDAY;
       // DayOfWeek today = LocalDate.now().getDayOfWeek();
        int today = c1.get(Calendar.DAY_OF_WEEK);
        //inspectionsPage.verifyReccurenceData(today, day - 1, "Every 2 weeks - MT");
        inspectionsPage.verifyBiWeeklyDates("Every 2 weeks - MT",today);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063813"})
    @Test(priority = 1, description = "Create a recurring Inspection for Asset - Recur every month that will end on a specific date")
    public void Ins_1063813() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063813");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringAssetInspection("Asset Inspection", "Custom", chkName, "1", name2, "single", "dispatch");
        inspectionsPage.selectFrequency("Monthly");
        explicitWait(3);
        inspectionsPage.verifyStartDate();
        inspectionsPage.VerifyRepeatMonthsFields();
        inspectionsPage.clickOnRepeatThisDate();
        inspectionsPage.EnterRepeatMonthValue("1");
        String endDate = inspectionsPage.enterFutureEndDate("10");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyColourOfNewInspection();
        Calendar cal = Calendar.getInstance();
        int monthMaxDays = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
        inspectionsPage.verifyInsData(monthMaxDays, "every month", "NA");
        inspectionsPage.clickInsNumber();
        inspectionsPage.verifyInsDetailPageData(monthMaxDays, "every month", "today", endDate, "NA");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063148"})
    @Test(priority = 1, description = "Create a recurring Inspection for Common Area - Recur every other day that will end on a specific date")
    public void Ins_1063148() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063148");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringCommonAreaInspection("Common Area Inspection", "Custom", chkName, "Building 1");
        inspectionsPage.selectFrequency("Daily");
        explicitWait(3);
        inspectionsPage.verifyStartDate();
        inspectionsPage.VerifyRepeatDayFields("days");
        inspectionsPage.EnterRepeatMonthValue("2");
        String endDate = inspectionsPage.enterFutureEndDate("10");
        inspectionsPage.SubmitInspection();
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyColourOfNewInspection();
        inspectionsPage.verifyInsData(2, "Every 2 days", "NA");
        inspectionsPage.clickInsNumber();
        inspectionsPage.verifyInsDetailPageData(2, "Every 2 days", "today", endDate, "NA");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063153"})
    @Test(priority = 1, description = "Create a recurring Inspection for Common Area - Recur every week that will end on a specific date")
    public void Ins_1063153() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063153");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringCommonAreaInspection("Common Area Inspection", "Custom", chkName, "Building 1");
        inspectionsPage.selectFrequency("Weekly");
        explicitWait(3);
        inspectionsPage.verifyStartDate();
        inspectionsPage.VerifyRecurringDayFields();
        inspectionsPage.VerifyRepeatDayFields("weeks");
        inspectionsPage.SelectRecurringDay("Tuesday");
        inspectionsPage.EnterRepeatMonthValue("1");
        String endDate = inspectionsPage.enterFutureEndDate("10");
        inspectionsPage.SubmitInspection();
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyColourOfNewInspection();
        inspectionsPage.verifyInsData(7, "Every week - T", "NA");
        inspectionsPage.clickInsNumber();
        inspectionsPage.verifyInsDetailPageData(7, "Every week - T", "today", endDate, "NA");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1679428"})
    @Test(priority = 1, description = "Create a recurring Inspection for Common Area - Recur every other day that will end based the number of occurrences")
    public void Ins_1679428() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1679428");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringCommonAreaInspection("Common Area Inspection", "Inspection", chkName, "Building 1");
        inspectionsPage.selectFrequency("Daily");
        inspectionsPage.verifyStartDate();
        inspectionsPage.VerifyRepeatDayFields("days");
        inspectionsPage.EnterRepeatMonthValue("2");
        inspectionsPage.EnterEndAfterValue("2");
        inspectionsPage.SubmitInspection();
        explicitWait(2);
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyColourOfNewInspection();
        inspectionsPage.verifyInsData(2, "Every 2 days", "NA");
        inspectionsPage.clickInsNumber();
        String endDate = inspectionsPage.getFutureDate(prodDtFormat, 2);
        inspectionsPage.verifyInsDetailPageData(2, "Every 2 days", "NA", endDate, "NA");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1683544"})
    @Test(priority = 1, description = "Create a recurring Inspection for Unit - Recur every month on specific date that will end based on the number of occurrences")
    public void Ins_1683544() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1683544");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringUnitInspection("Unit Inspection", "Inspection", chkName, "1", name2, "dispatch");
        inspectionsPage.selectFrequency("Monthly");
        explicitWait(3);
        inspectionsPage.verifyStartDate();
        inspectionsPage.VerifyRepeatMonthsFields();
        inspectionsPage.clickOnRepeatThisDate();
        inspectionsPage.EnterRepeatMonthValue("1");
        inspectionsPage.EnterEndAfterValue("3");
        inspectionsPage.SubmitInspection();
        explicitWait(1);
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        //inspectionsPage.verifyColourOfNewInspection();
        Calendar cal = Calendar.getInstance();
        int monthMaxDays = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
        inspectionsPage.verifyInsData(monthMaxDays, "every month", "NA");
        inspectionsPage.clickInsNumber();
        String endDate = inspectionsPage.getFutureDate(prodDtFormat, monthMaxDays);
        inspectionsPage.verifyInsDetailPageData(monthMaxDays, "every month", "NA", endDate, "NA");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1683542"})
    @Test(priority = 1, description = "Create a recurring Inspection for Unit - Recur once every week that will end based the number of occurrences")
    public void Ins_1683542() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1683542");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringUnitInspection("Unit Inspection", "Inspection", chkName, "1", name2, "dispatch");
        inspectionsPage.selectFrequency("Weekly");
        inspectionsPage.verifyStartDate();
        inspectionsPage.VerifyRecurringDayFields();
        inspectionsPage.VerifyRepeatDayFields("weeks");
        inspectionsPage.SelectRecurringDay("Tuesday");
        inspectionsPage.EnterRepeatMonthValue("1");
        inspectionsPage.EnterEndAfterValue("1");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
//        inspectionsPage.verifyColourOfNewInspection();
        Calendar c1 = Calendar.getInstance();
        int day = Calendar.TUESDAY;
        int today = c1.get(Calendar.DAY_OF_WEEK);
        inspectionsPage.verifyWeekReccurenceData(today, day - 1, "Every week - T");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1683543"})
    @Test(priority = 1, description = "Create a recurring Inspection for Unit - Recur twice every other week that will end based the number of occurrences")
    public void Ins_1683543() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1683543");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        //inspectionsPage.implicitWait();
        loginPage.Login();
        DayOfWeek dayOfWeek = LocalDate.now().getDayOfWeek();
        System.out.println("day" + dayOfWeek);
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringUnitInspection("Unit Inspection", "Inspection", chkName, "1", name2, "schedule");
        inspectionsPage.selectFrequency("Weekly");

        inspectionsPage.enterFutureStartDate();
        inspectionsPage.selectTwoRecurringDay("Monday", "Tuesday");
        inspectionsPage.EnterRepeatMonthValue("2");
        inspectionsPage.EnterEndAfterValue("1");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyColourOfNewInspection();
      /*  inspectionsPage.verifyInsData(14, "Every 2 weeks - MT", "NA");
        inspectionsPage.clickInsNumber();
        String endDate = inspectionsPage.getFutureDate("MMM dd, yyyy", 14);
        inspectionsPage.verifyInsDetailPageData(14, "Every 2 weeks - MT", "NA", endDate, "NA");*/
        Calendar c1 = Calendar.getInstance();
        int day = Calendar.TUESDAY;
        int today = c1.get(Calendar.DAY_OF_WEEK);
        inspectionsPage.verifyReccurenceDataMT(today, day - 1, "Every 2 weeks - MT");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1679429"})
    @Test(priority = 1, description = "Create a recurring Inspection for Common Area - Recur every week that will end based the number of occurrences")
    public void Ins_1679429() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1679429");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringCommonAreaInspection("Common Area Inspection", "Custom", chkName, "Building 1");
        inspectionsPage.selectFrequency("Weekly");
        inspectionsPage.verifyStartDate();
        inspectionsPage.VerifyRecurringDayFields();
        inspectionsPage.VerifyRepeatDayFields("weeks");
        inspectionsPage.SelectRecurringDay("Tuesday");
        inspectionsPage.EnterRepeatMonthValue("1");
        inspectionsPage.EnterEndAfterValue("1");
        inspectionsPage.SubmitInspection();
        explicitWait(2);
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyColourOfNewInspection();

        Calendar c1 = Calendar.getInstance();
        int day = Calendar.TUESDAY;
        int today = c1.get(Calendar.DAY_OF_WEEK);
        inspectionsPage.verifyWeekReccurenceData(today, day - 1, "Every week - T");
    /*    inspectionsPage.verifyInsData(7, "Every week - T", "NA");
        inspectionsPage.clickInsNumber();
        String endDate = inspectionsPage.getFutureDate("MMM dd, yyyy", 7);
        inspectionsPage.verifyInsDetailPageData(7, "Every week - T", "NA", endDate, "NA");*/
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1679433"})
    @Test(priority = 1, description = "Create a recurring Inspection for Asset - Recur every month on specific date that will end based the number of occurrences")
    public void Ins_1679433() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1679433");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        //inspectionsPage.RecurringCommonAreaInspection("Common Area Inspection", "Custom", "Custom Temp", "Building 1");
        inspectionsPage.RecurringAssetInspection("Asset Inspection", "Custom", chkName, "1", name2, "single", "dispatch");
        inspectionsPage.selectFrequency("Monthly");
        inspectionsPage.verifyStartDate();
        inspectionsPage.VerifyRepeatMonthsFields();
        inspectionsPage.clickOnRepeatThisDate();
        inspectionsPage.EnterRepeatMonthValue("1");
        inspectionsPage.EnterEndAfterValue("1");
        inspectionsPage.SubmitInspection();
        explicitWait(2);
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        // inspectionsPage.verifyColourOfNewInspection();
        Calendar cal = Calendar.getInstance();
        int monthMaxDays = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
        inspectionsPage.verifyInsData(monthMaxDays, "every month", "NA");
        inspectionsPage.clickInsNumber();
        String endDate = inspectionsPage.getFutureDate(prodDtFormat, monthMaxDays);
        inspectionsPage.verifyInsDetailPageData(monthMaxDays, "every month", "NA", endDate, "NA");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1681619"})
    @Test(priority = 1, description = "Create a recurring Inspection for Common Area - Recur every month on specific date that will end based the number of occurrences")
    public void Ins_1681619() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1681619");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringCommonAreaInspection("Common Area Inspection", "Standard", "HVAC Inspection", "Building 1");
        inspectionsPage.selectFrequency("Monthly");
        inspectionsPage.verifyStartDate();
        inspectionsPage.VerifyRepeatMonthsFields();
        inspectionsPage.clickOnRepeatThisDate();
        inspectionsPage.EnterRepeatMonthValue("1");
        inspectionsPage.EnterEndAfterValue("1");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyColourOfNewInspection();
        Calendar cal = Calendar.getInstance();
        int monthMaxDays = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
        inspectionsPage.verifyInsData(monthMaxDays, "every month", "NA");
        inspectionsPage.clickInsNumber();
        String endDate = inspectionsPage.getFutureDate(prodDtFormat, monthMaxDays);
        inspectionsPage.verifyInsDetailPageData(monthMaxDays, "every month", "NA", endDate, "NA");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1681624"})
    @Test(priority = 1, description = "Create a recurring Inspection for Apartment - Recur every month on specific date that will end based the number of occurrences")
    public void Ins_1681624() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1681624");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringAptInspection("Apartment Inspection", "Apartment", "apt", "101", "schedule");
        inspectionsPage.selectFrequency("Monthly");
        inspectionsPage.verifyStartDate();
        inspectionsPage.VerifyRepeatMonthsFields();
        inspectionsPage.clickOnRepeatThisDate();
        inspectionsPage.EnterRepeatMonthValue("1");
        inspectionsPage.EnterEndAfterValue("1");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
//        inspectionsPage.verifyColourOfNewInspection();
        Calendar cal = Calendar.getInstance();
        int monthMaxDays = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
        inspectionsPage.verifyInsData(monthMaxDays, "every month", "NA");
        inspectionsPage.clickInsNumber();
        String endDate = inspectionsPage.getFutureDate(prodDtFormat, monthMaxDays);
        inspectionsPage.verifyInsDetailPageData(monthMaxDays, "every month", "NA", endDate, "NA");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1683541"})
    @Test(priority = 1, description = "Create a recurring inspection for Unit - Recur Daily that will end based the number of occurrences")
    public void Ins_1683541() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1683541");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringUnitInspection("Unit Inspection", "Inspection", chkName, "1", name2, "schedule");
        inspectionsPage.selectFrequency("Daily");
        explicitWait(3);
        inspectionsPage.verifyStartDate();
        inspectionsPage.VerifyRepeatDayFields("days");
        inspectionsPage.EnterRepeatMonthValue("1");
        inspectionsPage.EnterEndAfterValue("1");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyColourOfNewInspection();
        inspectionsPage.verifyInsData(1, "Every day", "NA");
        inspectionsPage.clickInsNumber();
        String endDate = inspectionsPage.getFutureDate(prodDtFormat, 1);
        inspectionsPage.verifyInsDetailPageData(1, "Every day", "NA", endDate, "NA");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1681638"})
    @Test(priority = 1, description = "[New setting] Create a recurring Unit inspection using End Date - Recur Daily")
    public void Ins_1681638() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1681638");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringUnitInspection("Unit Inspection", "Standard", "Light Check Inspection", "1", name2, "schedule");
        inspectionsPage.selectFrequency("Daily");
        explicitWait(3);
        inspectionsPage.VerifyRepeatDayFields("days");
        inspectionsPage.EnterRepeatMonthValue("1");
        inspectionsPage.VerifyRecurringDueDays();
        inspectionsPage.enterRecurringDueDays("5");
        inspectionsPage.enterFutureEndDate("10");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.verifyRecurringDueDaysData(5, "UTC-6");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1681666"})
    @Test(priority = 1, description = "[New Setting] Create a recurring Asset inspection using Ends After - Recur Daily")
    public void Ins_1681666() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1681666");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringAssetInspection("Asset Inspection", "Custom", chkName, "1", name2, "single", "dispatch");
        inspectionsPage.selectFrequency("Daily");
        inspectionsPage.VerifyRepeatDayFields("days");
        inspectionsPage.EnterRepeatMonthValue("1");
        inspectionsPage.VerifyRecurringDueDays();
        inspectionsPage.enterRecurringDueDays("5");
        inspectionsPage.EnterEndAfterValue("1");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.verifyRecurringDueDaysData(5, "UTC-5");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1681667"})
    @Test(priority = 1, description = "[New Setting] Create a recurring Common Area inspection using End Date - Recur Daily")
    public void Ins_1681667() throws InterruptedException {
        AtuReports.setTestCaseId("1681667");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringCommonAreaInspection("Common Area Inspection", "Custom", chkName, "Building 1");
        inspectionsPage.selectFrequency("Daily");
        explicitWait(3);
        inspectionsPage.VerifyRepeatDayFields("days");
        inspectionsPage.EnterRepeatMonthValue("2");
        inspectionsPage.VerifyRecurringDueDays();
        inspectionsPage.enterRecurringDueDays("5");
        inspectionsPage.enterFutureEndDate("10");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1681670"})
    @Test(priority = 1, description = "[New Setting] Create a recurring Common Area inspection using End Date - Recur Daily")
    public void Ins_1681670() throws InterruptedException {
        AtuReports.setTestCaseId("1681670");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringAptInspection("Apartment Inspection", "Apartment", "apt", "101", "schedule");
        inspectionsPage.selectFrequency("Daily");
        inspectionsPage.VerifyRepeatDayFields("days");
        inspectionsPage.EnterRepeatMonthValue("1");
        inspectionsPage.VerifyRecurringDueDays();
        inspectionsPage.enterRecurringDueDays("5");
        inspectionsPage.EnterEndAfterValue("1");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.verifyRecurringDueDaysData(5, "UTC-6");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063465"})
    @Test(priority = 1, description = "[Building Off] Create multiple Unit inspections using a Custom type template")
    public void Ins_1063465() throws ParseException {
        AtuReports.setTestCaseId("1063465");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        String beforeCount = inspectionsPage.countInInspectionActiveTab();
        System.out.println(beforeCount + "beforeCount");
        inspectionsPage.createMultipleUnitInspection("Unit Inspection", "Custom", "INSPECTION CPO1", "1", "103", "105", "Once", "Dispatch", "NA");
        String afterCount = inspectionsPage.countInInspectionActiveTab();
        System.out.println("afterCount" + afterCount);
        inspectionsPage.validateNoOfInsCreated(beforeCount, afterCount);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyDueDate();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063467"})
    @Test(priority = 1, description = "[Building Off] Create multiple Unit inspections using a Standard type template with attached files")
    public void Ins_1063467() throws ParseException {
        AtuReports.setTestCaseId("1063467");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        String beforeCount = inspectionsPage.countInInspectionActiveTab();
        inspectionsPage.createMultipleUnitInspection("Unit Inspection", "Custom", "INSPECTION CPO1", "1", "103", "105", "Once", "Dispatch", "addFile");
        String afterCount = inspectionsPage.countInInspectionActiveTab();
        String insNum1 = inspectionsPage.getInspectionNumber();
        String insNum2 = inspectionsPage.getInspectionNumber2();
        inspectionsPage.validateNoOfInsCreated(beforeCount, afterCount);
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNum1);
        inspectionsPage.verifyDueDate();
        inspectionsPage.clickInsNumber();
        inspectionsPage.verifyFileInInsDetailPage();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNum2);
        inspectionsPage.verifyDueDate();
        inspectionsPage.clickInsNumber();
        inspectionsPage.verifyFileInInsDetailPage();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1679437", "1665469"})
    @Test(priority = 1, description = "Create a recurring inspection for Apartment - Recur every year on specific date that will end based the number of occurrences")
    public void Ins_1679437() throws ParseException, InterruptedException {
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();

        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");


        inspectionsPage.RecurringAptInspection("Apartment Inspection", "Apartment", "apt", "101", "dispatch");
        inspectionsPage.selectFrequency("Yearly");
        inspectionsPage.VerifyRepeatDayFields("years");
        inspectionsPage.VerifyRepeatYearlyFields();
        inspectionsPage.clickRepeatThisDate();
        inspectionsPage.EnterRepeatMonthValue("1");
        // inspectionsPage.EnterEndAfterValue("1");
        ZoneId zone1 = ZoneId.of("UTC-6");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate now2 = LocalDate.now(zone1).plusDays(365);
        now1.format(DateTimeFormatter.ofPattern("MMM dd,yyyy"));
        System.out.println(now2.format(DateTimeFormatter.ofPattern("MMM dd,yyyy")));

        inspectionsPage.sendKeys(inspectionsPage.endDateText, now2.format(DateTimeFormatter.ofPattern(prodDtFormat)), "");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        // inspectionsPage.verifyColourOfNewInspection();
        inspectionsPage.verifyInsData(365, "every year", "endsAfter");
        inspectionsPage.clickInsNumber();
        inspectionsPage.verifyAptInsData("every year");
        inspectionsPage.clickInsNumber();
        String endDate = inspectionsPage.getFutureDate(prodDtFormat, 365);
        inspectionsPage.verifyInsDetailPageData(365, "every year", "endsAfterOccurence", endDate, "Yes");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1683545", "1679438"})
    @Test(priority = 1, description = "Create a recurring inspection for Unit - Recur yearly every first Monday of the month that will end based the number of occurrences")
    public void Ins_1683545() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1683545");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringUnitInspection("Unit Inspection", "Standard", "Light Check Inspection", "1", name2, "dispatch");
        inspectionsPage.enterStartDateAsMonday();
        inspectionsPage.click(inspectionsPage.notesTxt,"");
        inspectionsPage.selectFrequency("Yearly");
        inspectionsPage.VerifyRepeatDayFields("years");
        inspectionsPage.VerifyRepeatYearlyFields();
        inspectionsPage.EnterRepeatMonthValue("1");
        inspectionsPage.SelectFirstMonday();
        inspectionsPage.EnterEndAfterValue("3");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        // inspectionsPage.verifyColourOfNewInspection();
        inspectionsPage.verifyInsData(365, "every year", "1st M of");
        inspectionsPage.clickInsNumber();
        String endDate = inspectionsPage.getFutureDate(prodDtFormat, 365);
        inspectionsPage.verifyInsDetailPageData(365, "every year", "endsAfterOccurence", endDate, "1st M of");


        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
     /*   inspectionsPage.sleep();
        inspectionsPage.cancelTheInspection("Cancel Inspection", insNumber, "N", "Y");*/
        /*leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        insNumber = insNumber.substring(0, insNumber.length() - 1) + "2";
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.sleep();
        inspectionsPage.cancelTheInspection("Cancel Inspection", insNumber, "N", "all");

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyNoRecord();*/
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063439"})
    @Test(priority = 1, description = "[Custom Type template] Create multiple Unit inspections - Units are in the same building")
    public void Ins_1063439() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063439");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        String count = inspectionsPage.countInInspectionActiveTab();
        explicitWait(5);
        int x = Integer.parseInt(count);
        x = x + 3;
        inspectionsPage.createInspectionWithUnits("Unit Inspection", "Custom", chkName, "1", name2, "103", "105", "Once");
        explicitWait(5);
        String count1 = inspectionsPage.countInInspectionActiveTab();
        System.out.println(count1);

        if (Integer.parseInt(count1) > Integer.parseInt(count) && Integer.parseInt(count1) == x) {

            ValidateData("Verify that inspections are created as expected", "true", "true");
        } else {
            ValidateData("Verify that inspections are created as expected", "true", "false");

        }

        String x1 = inspectionsPage.inspectionNos.get(0).getText();
        String y = inspectionsPage.inspectionNos.get(1).getText();
        String z = inspectionsPage.inspectionNos.get(2).getText();
        System.out.println(x1);
        System.out.println(y);
        System.out.println(z);

        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(x1);
        explicitWait(3);

        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(x1);
        explicitWait(5);
        inspectionsPage.VerifyGridDataProp(techSmith, "Once");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(y);
        inspectionsPage.VerifyGridDataProp(techSmith, "Once");

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(z);
        inspectionsPage.VerifyGridDataProp(techSmith, "Once");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063464"})
    @Test(priority = 1, description = "[Inspection Type template] Create multiple Unit inspections with additional notes - Units are in the DIFFERENT building")
    public void Ins_1063464() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063464");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(8);
        String count = inspectionsPage.countInInspectionActiveTab();
        int x = Integer.parseInt(count);
        x = x + 3;
        //  inspectionsPage.createInspectionWithDifferentUnits("Unit Inspection", "Custom", "Asset Inspection", "1", "01 - Katie Jones", "2", "27", "3", "31 - Madison James", "Once");
        inspectionsPage.createInspectionWithDifferentUnits("Unit Inspection", "Inspection", chkName, "1", "105", "2", "206 - Sarah Davis", "3", "303 - Kelly Thompson", "Once");

        explicitWait(8);
        String count1 = inspectionsPage.countInInspectionActiveTab();

        if (Integer.parseInt(count1) > Integer.parseInt(count) && Integer.parseInt(count1) == x) {

            ValidateData("Verify that inspections are created as expected", "true", "true");
        } else {
            ValidateData("Verify that inspections are created as expected", "true", "false");

        }
        String x1 = inspectionsPage.inspectionNos.get(0).getText();
        String y = inspectionsPage.inspectionNos.get(1).getText();
        String z = inspectionsPage.inspectionNos.get(2).getText();
        System.out.println(x1);
        System.out.println(y);
        System.out.println(z);

        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(x1);
        explicitWait(3);


        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(x1);
        explicitWait(5);
        inspectionsPage.VerifyGridData(techSmith, "Once");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(y);
        inspectionsPage.VerifyGridData(techSmith, "Once");

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(z);
        inspectionsPage.VerifyGridData(techSmith, "Once");

    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063466"})
    @Test(priority = 1, description = "[Building Off] Create multiple Unit inspections using an Inspection type template with additional notes")
    public void Ins_1063466() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063466");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();


        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Garden Court");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(6);
        String count = inspectionsPage.countInInspectionActiveTab();
        int x = Integer.parseInt(count);
        x = x + 3;
        inspectionsPage.createInspectionOnlyWithUnits("Unit Inspection", "Standard", "HVAC Inspection", "1 - Amy Walsh", "11 - Louise King", "12", "Once");
        explicitWait(7);
        String count1 = inspectionsPage.countInInspectionActiveTab();

        if (Integer.parseInt(count1) > Integer.parseInt(count) && Integer.parseInt(count1) == x) {

            ValidateData("Verify that inspections are created as expected", "true", "true");
        } else {
            ValidateData("Verify that inspections are created as expected", "false", "false");

        }
        String x1 = inspectionsPage.inspectionNos.get(0).getText();
        String y = inspectionsPage.inspectionNos.get(1).getText();
        String z = inspectionsPage.inspectionNos.get(2).getText();
        System.out.println(x1);
        System.out.println(y);
        System.out.println(z);

        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(x1);
        explicitWait(8);
        inspectionsPage.VerifyGridData("Zack Thompson", "Once");

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(y);
        explicitWait(8);
        inspectionsPage.VerifyGridData("Zack Thompson", "Once");

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(z);
        explicitWait(8);
        inspectionsPage.VerifyGridData("Zack Thompson", "Once");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063459"})
    @Test(priority = 1, description = "[Standard Type template] Create multiple recurring  Unit inspections using the old recurrence pattern - Units are from DIFFERENT buildings")
    public void Ins_1063459() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063459");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(5);
        String count = inspectionsPage.countInInspectionActiveTab();
        int x = Integer.parseInt(count);
        x = x + 3;
        System.out.println("Before" + x);
        inspectionsPage.createInspectionWithDifferentUnits("Unit Inspection", "Inspection", chkName, "1", name1, "2", "202", "3", "303 - Kelly Thompson", "Daily");
        explicitWait(5);
        String count1 = inspectionsPage.countInInspectionActiveTab();
        System.out.println("after" + count1);

        if (Integer.parseInt(count1) > Integer.parseInt(count) && Integer.parseInt(count1) == x) {

            ValidateData("Verify that inspections are created as expected", "true", "true");
        } else {
            ValidateData("Verify that inspections are created as expected", "false", "false");

        }
        String x1 = inspectionsPage.inspectionNos.get(0).getText();
        String y = inspectionsPage.inspectionNos.get(1).getText();
        String z = inspectionsPage.inspectionNos.get(2).getText();
        System.out.println(x1);
        System.out.println(y);
        System.out.println(z);
        explicitWait(9);
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(x1);
        inspectionsPage.VerifyGridDataProp(techSmith, "Every 10 days");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(y);
        inspectionsPage.VerifyGridDataProp(techSmith, "Every 10 days");

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(z);
        inspectionsPage.VerifyGridDataProp(techSmith, "Every 10 days");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1665470"})
    @Test(priority = 1, description = "Create a recurring inspection for Asset - Recur yearly every first Monday of the month")
    public void Ins_1665470() throws ParseException {
        AtuReports.setTestCaseId("1665470");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringAssetInspection("Asset Inspection", "Custom", chkName, "1", name2, "single", "dispatch");
        inspectionsPage.enterStartDateAsMonday();
        inspectionsPage.selectFrequency("Yearly");
        explicitWait(2);
        inspectionsPage.VerifyRepeatDayFields("years");
        inspectionsPage.VerifyRepeatYearlyFields();
        inspectionsPage.enterEndDate();
        inspectionsPage.EnterRepeatMonthValue("1");
        inspectionsPage.SelectFirstMonday();
        inspectionsPage.SubmitInspection();
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        //  inspectionsPage.verifyColourOfNewInspection();
        inspectionsPage.verifyInsData(365, "every year", "1st M of");
        inspectionsPage.clickInsNumber();
        String endDate = inspectionsPage.getFutureDate("MMM dd, yyyy", 365);
        inspectionsPage.verifyInsDetailPageData(365, "every year", "endDate", endDate, "1st M of");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1590177"})
    @Test(priority = 1, description = "Create a recurring inspection for Asset - Recur yearly every first Monday of the month")
    public void Ins_1590177() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1590177");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringAptInspection("Apartment Inspection", "Apartment", "apt", "101", "dispatch");
        inspectionsPage.selectFrequency("Yearly");
        inspectionsPage.VerifyRepeatDayFields("years");
        inspectionsPage.VerifyRepeatYearlyFields();
        inspectionsPage.enterEndDate();
        inspectionsPage.EnterRepeatMonthValue("2");
        inspectionsPage.clickRepeatThisDate();
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        // inspectionsPage.verifyColourOfNewInspection();
        inspectionsPage.verifyInsData(730, "every 2 years", "endsAfter");
        inspectionsPage.clickInsNumber();
        inspectionsPage.verifyAptInsData("every 2 years");
        inspectionsPage.clickInsNumber();
        String endDate = inspectionsPage.getFutureDate(prodDtFormat, 730);
        inspectionsPage.verifyInsDetailPageData(730, "every 2 years", "endDate", endDate, "NA");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1604074"})
    @Test(priority = 1, description = "[create SR on INS] Create Service Request to an Occupied Unit from Inspection event - Permission To Enter set to: Enter any time")
    public void Ins_1604074() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1604074");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Standard", "Pool Inspection", "1", "109 - Beverly Lee", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.AddSrToChecklist("StandardChkLst", "New Service Request", "enterByAnyTime", "5", 1);
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifyRequestorInfo("enterByAnyTime");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1604073"})
    @Test(priority = 1, description = "[create SR on INS] Create Service Request to an Occupied Unit from Inspection event - Permission To Enter set to: Enter by appointment only")
    public void Ins_1604073() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1604073");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Standard", "Pool Inspection", "1", "104 - John Redmond", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(2);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.AddSrToChecklist("StandardChkLst", "New Service Request", "enterByAppointmentOnly", "5", 1);
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifyRequestorInfo("enterByAppointmentOnly");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1604072"})
    @Test(priority = 1, description = "[create SR on INS] Create Service Request to an Occupied Unit from Inspection event - Permission To Enter set to: Call for entry")
    public void Ins_1604072() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1604072");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Standard", "Pool Inspection", "1", "110 - Samantha Trenton", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.AddSrToChecklist("StandardChkLst", "New Service Request", "enterByCall", "5", 1);
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifyRequestorInfo("enterByCall");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1606879"})
    @Test(priority = 1, description = "[INS] Edit the Permission to Enter of the created Service Request from Inspection")
    public void Ins_1606879() throws ParseException {
        AtuReports.setTestCaseId("1606879");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Standard", "Pool Inspection", "2", "206 - Sarah Davis", "Once");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.AddSrToChecklist("StandardChkLst", "New Service Request", "enterByCall", "5", 1);
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.editAndVerifyPermissionToEnter("Call for entry", "Enter any time");
        serviceRequestsPage.editAndVerifyPermissionToEnter("Enter any time", "Enter by appointment only");
        serviceRequestsPage.editAndVerifyPermissionToEnter("Enter by appointment only", "Enter by appointment only");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1733142"})
    @Test(priority = 1, description = "Complete Custom Type Inspection Event on Inspection Details Page")
    public void Ins_1733142() throws ParseException {
        AtuReports.setTestCaseId("1733142");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Custom", chkName, "1", "103", "Once");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.clickComments();
        inspectionsPage.ClickSaveCheckList();
        inspectionsPage.VerifyResponses();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        inspectionsPage.clickOnGeneralTab();

        inspectionsPage.completeInspectionInDetailView("Complete Inspection");
        inspectionsPage.verifyDataInCompleteInsAsidePanel(insNumber, propertyName, "1-103", "INSPECTION CPO1");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
//        inspectionsPage.ClickCompletedTab(insNumber,"Completed");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Completed Past 7 Days");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyStatusInCompletedTab("Completed", 5);
        inspectionsPage.verifyCompletedInspectionDetails("INSPECTION CPO1");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1733143"})
    @Test(priority = 1, description = "Complete Inspection Type Inspection Event on Inspection Details Page")
    public void Ins_1733143() throws ParseException {
        AtuReports.setTestCaseId("1733143");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Inspection", "INSPECTION CPO", "1", "103", "Once");
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.clickComments();

        inspectionsPage.ClickSaveCheckList();
        inspectionsPage.VerifyResponses();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        inspectionsPage.clickOnGeneralTab();
        inspectionsPage.completeInspectionInDetailView("Complete Inspection");
        inspectionsPage.verifyDataInCompleteInsAsidePanel(insNumber, propertyName, "1-103", "INSPECTION CPO");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
//        inspectionsPage.ClickCompletedTab(insNumber,"Completed");

        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Completed Past 7 Days");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyStatusInCompletedTab("Completed", 5);

        inspectionsPage.verifyCompletedInspectionDetails("INSPECTION CPO");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063403"})
    @Test(priority = 1, description = "Complete Standard Type Inspection Event - when The work time spent on an inspection event is required when completing a checklist setting is ENABLED/checked.")
    public void Ins_1063403() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1063403");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createAssetInspection("","Asset Inspection", "Standard", "Pool Inspection", "1", name2, "Once", "Appliance", "DISH-105-Dishwasher", "dispatch");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.clickComments();
        inspectionsPage.ClickSaveCheckList();
        inspectionsPage.verifyTimeWorkReqInChecklistPage();
        inspectionsPage.clickOnInsHyperLink();
        inspectionsPage.verifyTimeWorkReqInInsDetailPage();
        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        inspectionsPage.clickOnGeneralTab();
        inspectionsPage.completeInsFormDetailPage();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063404"})
    @Test(priority = 1, description = "Complete Standard Type Inspection Event - when The work time spent on an inspection event is required when completing a checklist setting is ENABLED/checked.")
    public void Ins_1063404() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1063404");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Inspection", "pay", "1", "103", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.clickComments();
        inspectionsPage.ClickSaveCheckList();
        inspectionsPage.verifyTimeWorkReqInChecklistPage();
        inspectionsPage.clickOnInsHyperLink();
        inspectionsPage.verifyTimeWorkReqInInsDetailPage();
        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        inspectionsPage.clickOnGeneralTab();
        inspectionsPage.completeInsFormDetailPage();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063405"})
    @Test(priority = 1, description = "Complete Standard Type Inspection Event - when The work time spent on an inspection event is required when completing a checklist setting is ENABLED/checked.")
    public void Ins_1063405() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1063405");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Custom", chkName, "1", "103", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.clickCommentsWithText("N/A");
        inspectionsPage.ClickSaveCheckList();
        inspectionsPage.verifyTimeWorkReqInChecklistPage();
        inspectionsPage.clickOnInsHyperLink();
        inspectionsPage.verifyTimeWorkReqInInsDetailPage();
        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        inspectionsPage.clickOnGeneralTab();
        inspectionsPage.completeInsFormDetailPage();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1683557"})
    @Test(priority = 1, description = "Complete a recurring Inspection for Unit - Recur once every week that will end based the number of occurrences")
    public void Ins_1683557() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1683557");
        InspectionsTests inspectionsTests = new InspectionsTests();
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        inspectionsTests.Ins_1683542();
        String insNumber = inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.clickComments();
        inspectionsPage.ClickCompleteCheckList();
        String insNumber1 = insNumber.substring(0, insNumber.length() - 1) + "2";
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.verifyCompletedInsDisplayed(insNumber1);
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Completed Past 7 Days");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyStatusInCompletedTab("Completed", 5);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1683559"})
    @Test(priority = 1, description = "Complete a recurring Inspection for Unit - Recur every month on specific date that will end based on the number of occurrences")
    public void Ins_1683559() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1683559");
        InspectionsTests inspectionsTests = new InspectionsTests();
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        inspectionsTests.Ins_1683544();
        String insNumber = inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.clickComments();
        inspectionsPage.ClickCompleteCheckList();
        String insNumber1 = insNumber.substring(0, insNumber.length() - 1) + "2";
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.verifyCompletedInsDisplayed(insNumber1);
        inspectionsPage.clickOnInsCompletedTab();
        explicitWait(4);
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyCompletedInsDisplayed(insNumber);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1684532"})
    @Test(priority = 1, description = "Create a recurring inspection for Asset - Recur yearly every first Monday of the month that will end on a specific date")
    public void createRecurringAssetInspection() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1684532");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringAssetInspection("Asset Inspection", "Standard", "HVAC Inspection", "1", name2, "single", "dispatch");
        inspectionsPage.selectFrequency("Yearly");
        inspectionsPage.enterStartDateAsMonday();
        inspectionsPage.VerifyRepeatDayFields("years");
        inspectionsPage.VerifyRepeatYearlyFields();
        inspectionsPage.EnterRepeatMonthValue("1");
        inspectionsPage.SelectFirstMonday();
        inspectionsPage.EnterEndAfterValue("1");
        inspectionsPage.SubmitInspection();
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        //inspectionsPage.verifyColourOfNewInspection();
        inspectionsPage.verifyInsData(365, "every year", "1st M of");
        inspectionsPage.clickInsNumber();
        String endDate = inspectionsPage.getFutureDate("MMM dd, yyyy", 365);
        inspectionsPage.verifyInsDetailPageData(365, "every year", "endsAfterOccurence", endDate, "1st M of");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1684532"})
    @Test(priority = 1, description = "Complete a recurring inspection for Asset - Recur yearly every first Monday of the month that will end based the number of occurrences")
    public void Ins_1684532() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1684532");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        InspectionsTests inspectionsTests = new InspectionsTests();
        inspectionsTests.createRecurringAssetInspection();
        String insNumber = inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.clickComments();
        inspectionsPage.ClickCompleteCheckList();
        String insNumber1 = insNumber.substring(0, insNumber.length() - 1) + "2";
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.verifyCompletedInsDisplayed(insNumber1);
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Completed Past 7 Days");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyCompletedInsDisplayed(insNumber);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"923995"})
    @Test(priority = 1, description = "Compare 2 Inspection Events - Inspection type - Assigned to Unit (Inspection type Inspection event with associated asset to checklist item vs regular Inspection type Inspection events )")
    public void Ins_923995() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("923995");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Inspection", "Pool Inspection", "1", "204", "Once");
        inspectionsPage.associateAssetToChecklist("Single Asset");
        explicitWait(5);
        String insNumber1 = inspectionsPage.getInspectionNumber();
        System.out.println(insNumber1);
        explicitWait(5);
        inspectionsPage.createInspection("Unit Inspection", "Inspection", "Pool Inspection", "1", "204", "Once");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber2 = inspectionsPage.getInspectionNumber();
        System.out.println(insNumber2);
        inspectionsPage.compareInspections("Unit Inspection", "1", "204", "Inspection", "Pool Inspection", insNumber1, insNumber2, "associated");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"923997"})
    @Test(priority = 1, description = "Compare 2 Inspection Events - Inspection type - Assigned to Common Area (Inspection type Inspection event with associated asset to checklist item vs regular Inspection type Inspection events )")
    public void Ins_923997() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("923997");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createCommonAreaInsWithAsset("","Common Area Inspection", "Inspection", "Pool Inspection", "Building", "Once", "Dispatch","");
        inspectionsPage.associateAssetToChecklist("Single Asset");
        explicitWait(5);
        String insNumber1 = inspectionsPage.getInspectionNumber();
        System.out.println(insNumber1);
        inspectionsPage.createCommonAreaInsWithAsset("","Common Area Inspection", "Inspection", "Pool Inspection", "Building", "Once", "Dispatch","");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber2 = inspectionsPage.getInspectionNumber();
        System.out.println(insNumber2);
        inspectionsPage.compareCommonAreaIns("Common Area Inspection", "Building", "Inspection", "Pool Inspection");
        inspectionsPage.compareTwoCommonAreaIns(insNumber1, insNumber2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"923996"})
    @Test(priority = 1, description = "Compare 3 Inspection Events - Inspection type - Assigned to Unit (Inspection type Inspection event with associated asset to checklist item vs regular Inspection type Inspection events )")
    public void Ins_923996() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("923996");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Inspection", "Pool Inspection", "1", "204", "Once");
        inspectionsPage.associateAssetToChecklist("Single Asset");
        explicitWait(5);
        String insNumber1 = inspectionsPage.getInspectionNumber();
        inspectionsPage.createInspection("Unit Inspection", "Inspection", "Pool Inspection", "1", "204", "Once");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber2 = inspectionsPage.getInspectionNumber();
        inspectionsPage.createInspection("Unit Inspection", "Inspection", "Pool Inspection", "1", "204", "Once");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber3 = inspectionsPage.getInspectionNumber();
        System.out.println("Inspection numbers " + insNumber1 + " " + insNumber2 + " " + insNumber3);
        inspectionsPage.compareUnitInsDropdown("Unit Inspection", "1", "204", "Inspection", "Pool Inspection");
        inspectionsPage.compareThreeInspectionInDropdown(insNumber1, insNumber2, insNumber3);
        inspectionsPage.compareAndValidateThreeInspections("9874968413521919");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"923998"})
    @Test(priority = 1, description = "Compare 3 Inspection Events - Inspection type - Assigned to Common Area (Inspection type Inspection event with associated asset to checklist item vs regular Inspection type Inspection events )")
    public void Ins_923998() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("923998");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createCommonAreaInsWithAsset("","Common Area Inspection", "Inspection", "Pool Inspection", "Building", "Once", "Dispatch","");
        inspectionsPage.associateAssetToChecklist("Single Asset");
        explicitWait(5);
        String insNumber1 = inspectionsPage.getInspectionNumber();
        inspectionsPage.createCommonAreaInsWithAsset("","Common Area Inspection", "Inspection", "Pool Inspection", "Building", "Once", "Dispatch","");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber2 = inspectionsPage.getInspectionNumber();
        inspectionsPage.createCommonAreaInsWithAsset("","Common Area Inspection", "Inspection", "Pool Inspection", "Building", "Once", "Dispatch","");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber3 = inspectionsPage.getInspectionNumber();
        System.out.println("Inspection numbers " + insNumber1 + " " + insNumber2 + " " + insNumber3);
        inspectionsPage.compareCommonAreaIns("Common Area Inspection", "Building", "Inspection", "Pool Inspection");
        inspectionsPage.compareThreeInspectionInDropdown(insNumber1, insNumber2, insNumber3);
        inspectionsPage.compareAndValidateThreeInspections("9874968413521929");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1679424"})
    @Test(priority = 1, description = "Cancel a recurring inspection for Asset - Recur Daily that will end based the number of occurrences")
    public void Ins_1679424() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1679424");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsTests inspectionsTests = new InspectionsTests();
        inspectionsTests.Ins_1679430();
        String insNumber = inspectionsPage.cancelInsFromDetailPage("this");
        String insNumber1 = insNumber.substring(0, insNumber.length() - 1) + "2";
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.verifyCompletedInsDisplayed(insNumber1);
        inspectionsPage.clickInsNumber();
        inspectionsPage.cancelInsFromDetailPage("all");
        String insNumber2 = insNumber.substring(0, insNumber.length() - 1) + "3";
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber2);
        inspectionsPage.verifyNoRecord();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1679426"})
    @Test(priority = 1, description = "Cancel a recurring inspection for Asset - Recur Daily that will end based the number of occurrences")
    public void Ins_1679426() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1679426");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsTests inspectionsTests = new InspectionsTests();
        inspectionsTests.Ins_1679432();
        String insNumber = inspectionsPage.cancelInsFromDetailPage("this");
        String insNumber1 = insNumber.substring(0, insNumber.length() - 1) + "2";
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.verifyCompletedInsDisplayed(insNumber1);
        inspectionsPage.clickInsNumber();
        inspectionsPage.cancelInsFromDetailPage("all");
        String insNumber2 = insNumber.substring(0, insNumber.length() - 1) + "3";
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber2);
        inspectionsPage.verifyNoRecord();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1683552"})
    @Test(priority = 1, description = "Cancel a recurring Inspection for Unit - Recur every month on specific date that will end based on the number of occurrences")
    public void Ins_1683552() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1683552");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsTests inspectionsTests = new InspectionsTests();
        inspectionsTests.Ins_1683544();
        String insNumber = inspectionsPage.cancelInsFromDetailPage("this");
        String insNumber1 = insNumber.substring(0, insNumber.length() - 1) + "2";
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.verifyCompletedInsDisplayed(insNumber1);
        inspectionsPage.clickInsNumber();
        inspectionsPage.cancelInsFromDetailPage("all");
        String insNumber2 = insNumber.substring(0, insNumber.length() - 1) + "3";
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber2);
        inspectionsPage.verifyNoRecord();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1683553"})
    @Test(priority = 1, description = "Cancel a recurring inspection for Unit - Recur yearly every first Monday of the month that will end based the number of occurrences")
    public void Ins_1683553() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1683553");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsTests inspectionsTests = new InspectionsTests();
        inspectionsTests.Ins_1683545();
        String insNumber = inspectionsPage.cancelInsFromDetailPage("this");
        String insNumber1 = insNumber.substring(0, insNumber.length() - 1) + "2";
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.verifyCompletedInsDisplayed(insNumber1);
        inspectionsPage.clickInsNumber();
        inspectionsPage.cancelInsFromDetailPage("all");
        String insNumber2 = insNumber.substring(0, insNumber.length() - 1) + "3";
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber2);
        inspectionsPage.verifyNoRecord();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063658"})
    @Test(priority = 1, description = "Cancel a recurring inspection for Apartment - Frequency Yearly repeats every X day of the Month")
    public void Ins_1063658() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063658");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringAptInspection("Apartment Inspection", "Apartment", "apt", "101", "dispatch");
        inspectionsPage.selectFrequency("Yearly");
        inspectionsPage.VerifyRepeatDayFields("years");
        inspectionsPage.VerifyRepeatYearlyFields();
        inspectionsPage.clickRepeatThisDate();
        inspectionsPage.EnterRepeatMonthValue("1");
        inspectionsPage.EnterEndAfterValue("4");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.cancelAllAptIns("allEvents");
        String insNumber1 = insNumber.substring(0, insNumber.length() - 1) + "2";
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.verifyCompletedInsDisplayed(insNumber1);
        inspectionsPage.verifyNextOccurrenceInListView("every year", "x day of month");
        inspectionsPage.clickInsNumber();
        inspectionsPage.verifyAptInsData("nextOccurrence");
        inspectionsPage.clickInsNumber();
        inspectionsPage.verifyNextOccurrenceInDetailView("every year", "occurrence", "x day of month");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063659"})
    @Test(priority = 1, description = "Cancel a recurring inspection for Unit - Frequency Yearly repeats every first Monday of the Month")
    public void Ins_1063659() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063659");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsTests inspectionsTests = new InspectionsTests();
        inspectionsTests.Ins_1683545();
        String insNumber = inspectionsPage.cancelInsFromDetailPage("this");
        String insNumber1 = insNumber.substring(0, insNumber.length() - 1) + "2";
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.verifyCompletedInsDisplayed(insNumber1);
        inspectionsPage.verifyNextOccurrenceInListView("every year", "1st M of");
        inspectionsPage.clickInsNumber();
        inspectionsPage.verifyNextOccurrenceInDetailView("every year", "occurrence", "1st M of");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Canceled");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyCompletedInsDisplayed(insNumber);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1606883"})
    @Test(priority = 1, description = "[INS] Add Related SR - Permission To Enter is set")
    public void Ins_1606883() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1606883");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Standard", "Pool Inspection", "2", "206 - Sarah Davis", "Once");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.AddSrToChecklist("StandardChkLst", "New Service Request", "enterByCall", "5", 1);
        inspectionsPage.addSrToSpecificRow("2", "New Service Request");
        serviceRequestsPage.AddRelatedRequest("Building exterior", "Deck", "Deck floor/steps repair", "3 - High", "na");
        serviceRequestsPage.verifyToastMessage("Related request added!");
        serviceRequestsPage.clickOnSrLink(2);
        serviceRequestsPage.verifyRequestInformation("Deck floor/steps repair", "3 - High", "Single unit", "Building exterior", "Deck", "Enter By Permission Notes", "Call before entering", "In progress");

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Standard", "Pool Inspection", "1", "104 - John Redmond", "Once");
        String insNumber1 = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.AddSrToChecklist("StandardChkLst", "New Service Request", "enterByAppointmentOnly", "5", 1);
        inspectionsPage.addSrToSpecificRow("2", "New Service Request");
        serviceRequestsPage.AddRelatedRequest("Building exterior", "Deck", "Deck floor/steps repair", "3 - High", "na");
        serviceRequestsPage.verifyToastMessage("Related request added!");
        serviceRequestsPage.clickOnSrLink(2);
        serviceRequestsPage.verifyRequestInformation("Deck floor/steps repair", "3 - High", "Single unit", "Building exterior", "Deck", "Enter By Permission Notes", "Enter by appointment only", "In progress");

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Standard", "Pool Inspection", "2", "206 - Sarah Davis", "Once");
        String insNumber2 = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber2);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.AddSrToChecklist("StandardChkLst", "New Service Request", "enterByAnyTime", "5", 1);
        inspectionsPage.addSrToSpecificRow("2", "New Service Request");
        serviceRequestsPage.AddRelatedRequest("Building exterior", "Deck", "Deck floor/steps repair", "3 - High", "na");
        serviceRequestsPage.verifyToastMessage("Related request added!");
        serviceRequestsPage.clickOnSrLink(2);
        serviceRequestsPage.verifyRequestInformation("Deck floor/steps repair", "3 - High", "Single unit", "Building exterior", "Deck", "Enter By Permission Notes", "Enter any time", "In progress");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1624257"})
    @Test(priority = 1, description = "[createSR on INS] Create SR with Asset from Inspection event assigned to Apartment - Standard type with Multiple created Assets")
    public void Ins_1624257() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1624257");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createApartmentInspection("","Apartment Inspection", "Standard", "Pool Inspection", "101", "Once", "dispatch");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.AddSrToChecklistWithAsset("Standard", "New Service Request", "Apartment", "5", "Multiple");
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Pool jets need repair", "3 - High", "Apartment", "Pool and recreational", "Pool", "Exterior", "INS", "Test Inspection");
        serviceRequestsPage.verifyAssetInGeneral("Apt120790");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("Apt120790");
        serviceRequestsPage.closeEditSrAside();
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1624258"})
    @Test(priority = 1, description = "[createSR on INS] Create SR with Asset from Inspection event assigned to Apartment - Custom type with Multiple created Assets")
    public void Ins_1624258() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1624258");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createApartmentInspection("","Apartment Inspection", "Custom", "Security Patrol Light Check", "102", "Once", "dispatch");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.AddSrToChecklistWithAsset("Custom", "New Service Request", "Apartment", "5", "Multiple");
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Fire extinguisher missing", "3 - High", "Apartment", "Safety equipment", "Fire extinguisher", "Exterior", "INS", "Test Inspection");
        serviceRequestsPage.verifyAssetInGeneral("Fex120790");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("Fex120790");
        serviceRequestsPage.closeEditSrAside();
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1624259"})
    @Test(priority = 1, description = "[createSR on INS] Create SR with Asset from Inspection event assigned to Apartment - Inspection type with Multiple created Assets")
    public void Ins_1624259() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1624259");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createApartmentInspection("","Apartment Inspection", "Inspection", "Amenity Inspection", "103", "Once", "dispatch");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.AddSrToChecklistWithAsset("AptIns", "New Service Request", "Apartment", "5", "Multiple");
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Court needs repair", "3 - High", "Apartment", "Pool and recreational", "Court", "Exterior", "INS", "Test Inspection");
        serviceRequestsPage.verifyAssetInGeneral("AM120790");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("AM120790");
        serviceRequestsPage.closeEditSrAside();
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1624264"})
    @Test(priority = 1, description = "[createSR on INS] Create SR from Inspection event assigned to Apartment - Standard type with ONLY 1 created asset")
    public void Ins_1624264() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1624264");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createApartmentInspection("","Apartment Inspection", "Standard", "Pool Inspection", "104", "Once", "dispatch");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.AddSrToChecklistWithAsset("Standard", "New Service Request", "Apartment", "5", "Single");
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Pool jets need repair", "3 - High", "Apartment", "Pool and recreational", "Pool", "Exterior", "INS", "Test Inspection");
        serviceRequestsPage.verifyAssetInGeneral("PLS120790");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("PLS120790");
        serviceRequestsPage.closeEditSrAside();
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1624265"})
    @Test(priority = 1, description = "[createSR on INS] Create SR from Inspection event assigned to Apartment - Custom type with ONLY 1 created asset")
    public void Ins_1624265() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1624265");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createApartmentInspection("","Apartment Inspection", "Custom", "Security Patrol Light Check", "105", "Once", "dispatch");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.AddSrToChecklistWithAsset("Custom", "New Service Request", "Apartment", "5", "Single");
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Fire extinguisher missing", "3 - High", "Apartment", "Safety equipment", "Fire extinguisher", "Exterior", "INS", "Test Inspection");
        serviceRequestsPage.verifyAssetInGeneral("FES120790");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("FES120790");
        serviceRequestsPage.closeEditSrAside();
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1624266"})
    @Test(priority = 1, description = "[createSR on INS] Create SR from Inspection event assigned to Apartment - Inspection type with ONLY 1 created asset")
    public void Ins_1624266() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1624266");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createApartmentInspection("","Apartment Inspection", "Inspection", "Amenity Inspection", "106", "Once", "dispatch");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.AddSrToChecklistWithAsset("AptIns", "New Service Request", "Apartment", "5", "Single");
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifySrDetailsInGeneralTab("Pool vacuum-other problem", "3 - High", "Apartment", "Pool and recreational", "Pool vacuum", "Exterior", "INS", "Test Inspection");
        serviceRequestsPage.verifyAssetInGeneral("PRS120790");
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInEditSr("PRS120790");
        serviceRequestsPage.closeEditSrAside();
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1801765"})
    @Test(priority = 1, description = "[OLD RECURRENCE PATTERN] Complete a dispatched recurring Unit inspection in Inspections List -  Assigned to a work group and a technician")
    public void Ins_1801765() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1801765");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspectionWithSpecificWgp("Unit Inspection", "Inspection", chkName, "1", "101 - John Hayworth", "Daily", "Electrician", "Sam Williams");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.validateDynamicTable("5", "Dispatched");
        inspectionsPage.validateDynamicTable("6", "Sam Williams");
        inspectionsPage.validateDynamicTable("7", "INSPECTION CPO");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(5);
        inspectionsPage.clickInsNumber();
        inspectionsPage.clickOnInsTimeWorkedTab();
        inspectionsPage.clickOnAddTime();
        inspectionsPage.actualTimeWorked("1", "30");
        inspectionsPage.submitTimeWorked();

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.clickComments();
        inspectionsPage.ClickSaveCheckList();
        inspectionsPage.clickOnInsHyperLink();
        inspectionsPage.clickOnGeneralTab();
        inspectionsPage.completeInsFormDetailPage();

        insNumber = insNumber.substring(0, insNumber.length() - 1) + "2";
        explicitWait(10);

        //2nd Iteration
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.validateDynamicTable("5", "Dispatched");
        inspectionsPage.validateDynamicTable("6", "Sam Williams");
        inspectionsPage.validateDynamicTable("7", "INSPECTION CPO");
        inspectionsPage.clickInsNumber();

        inspectionsPage.VerifyInsDetailsData("Assigned To", "Sam Williams");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(2);
        inspectionsPage.clickOnChecklistName();
        explicitWait(3);
        inspectionsPage.VerifyInsCheckListData("Assigned To", "Sam Williams");

        inspectionsPage.ClickOverFlow("Edit Schedule");

        ValidateData("Validate the  WorkGroup is displayed", inspectionsPage.workGroupText.getText(), "Electrician");
        ValidateData("Validate the  technician is displayed", inspectionsPage.technicianNameText.getText(), "Sam Williams");

        inspectionsPage.click(inspectionsPage.editScheduleCancelBtn, "");

        explicitWait(5);
        inspectionsPage.scrollToTopOfPage();
        inspectionsPage.clickComments();
        inspectionsPage.ClickSaveCheckList();
        inspectionsPage.clickOnInsHyperLink();

        inspectionsPage.clickOnInsTimeWorkedTab();
        inspectionsPage.clickOnAddTime();
        inspectionsPage.actualTimeWorked("1", "30");
        inspectionsPage.submitTimeWorked();
        inspectionsPage.clickOnGeneralTab();
        inspectionsPage.completeInsFormDetailPage();

        insNumber = insNumber.substring(0, insNumber.length() - 1) + "3";

        // 3rd Iteration
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.validateDynamicTable("5", "Dispatched");
        inspectionsPage.validateDynamicTable("6", "Sam Williams");
        inspectionsPage.validateDynamicTable("7", "INSPECTION CPO");
        inspectionsPage.clickInsNumber();

        inspectionsPage.VerifyInsDetailsData("Assigned To", "Sam Williams");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();

        inspectionsPage.VerifyInsCheckListData("Assigned To", "Sam Williams");

        inspectionsPage.ClickOverFlow("Edit Schedule");
        ValidateData("Validate the  WorkGroup is displayed", inspectionsPage.workGroupText.getText(), "Electrician");
        ValidateData("Validate the  technician is displayed", inspectionsPage.technicianNameText.getText(), "Sam Williams");
        inspectionsPage.click(inspectionsPage.editScheduleCancelBtn, "");
        inspectionsPage.scrollToTopOfPage();
        inspectionsPage.clickComments();
        inspectionsPage.ClickSaveCheckList();
        inspectionsPage.clickOnInsHyperLink();
        inspectionsPage.clickOnInsTimeWorkedTab();
        inspectionsPage.clickOnAddTime();
        inspectionsPage.actualTimeWorked("1", "30");
        inspectionsPage.submitTimeWorked();
        inspectionsPage.clickOnGeneralTab();
        inspectionsPage.completeInsFormDetailPage();


        insNumber = insNumber.substring(0, insNumber.length() - 1) + "4";

        //2nd Iteration
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1801756"})
    @Test(priority = 1, description = "[OLD Recurrence Pattern] Cancel a dispatched recurring Unit inspection assigned to \"Any Technician\" and Technician in the Inspections page")
    public void Ins_1801756() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1801756");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspectionWithSpecificWgp("Unit Inspection", "Inspection", chkName, "1", "101 - John Hayworth", "Daily", "Electrician", "Sam Williams");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();;
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.validateDynamicTable("5", "Dispatched");
        inspectionsPage.validateDynamicTable("6", "Sam Williams");
        inspectionsPage.validateDynamicTable("7", "INSPECTION CPO");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.clickOnInsTimeWorkedTab();
        inspectionsPage.clickOnAddTime();
        inspectionsPage.actualTimeWorked("1", "30");
        inspectionsPage.submitTimeWorked();

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.clickComments();
        inspectionsPage.ClickSaveCheckList();
        inspectionsPage.clickOnInsHyperLink();
        inspectionsPage.clickOnGeneralTab();
        inspectionsPage.cancelInsFromDetailPage("this");

        insNumber = insNumber.substring(0, insNumber.length() - 1) + "2";
        explicitWait(10);
        //2nd Iteration
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.validateDynamicTable("5", "Dispatched");
        inspectionsPage.validateDynamicTable("6", "Sam Williams");
        inspectionsPage.validateDynamicTable("7", "INSPECTION CPO");
        inspectionsPage.clickInsNumber();

        inspectionsPage.VerifyInsDetailsData("Assigned To", "Sam Williams");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(2);
        inspectionsPage.clickOnChecklistName();
        explicitWait(3);
        inspectionsPage.VerifyInsCheckListData("Assigned To", "Sam Williams");

        inspectionsPage.ClickOverFlow("Edit Schedule");

        ValidateData("Validate the  WorkGroup is displayed", inspectionsPage.workGroupText.getText(), "Electrician");
        ValidateData("Validate the  technician is displayed", inspectionsPage.technicianNameText.getText(), "Sam Williams");

        inspectionsPage.click(inspectionsPage.editScheduleCancelBtn, "");

        explicitWait(5);
        inspectionsPage.scrollToTopOfPage();
        inspectionsPage.clickComments();
        inspectionsPage.ClickSaveCheckList();
        inspectionsPage.clickOnInsHyperLink();

        inspectionsPage.clickOnInsTimeWorkedTab();
        inspectionsPage.clickOnAddTime();
        inspectionsPage.actualTimeWorked("1", "30");
        inspectionsPage.submitTimeWorked();
        inspectionsPage.clickOnGeneralTab();
        inspectionsPage.cancelInsFromDetailPage("this");

        insNumber = insNumber.substring(0, insNumber.length() - 1) + "3";

        // 3rd Iteration
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.validateDynamicTable("5", "Dispatched");
        inspectionsPage.validateDynamicTable("6", "Sam Williams");
        inspectionsPage.validateDynamicTable("7", "INSPECTION CPO");
        inspectionsPage.clickInsNumber();

        inspectionsPage.VerifyInsDetailsData("Assigned To", "Sam Williams");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();

        inspectionsPage.VerifyInsCheckListData("Assigned To", "Sam Williams");

        inspectionsPage.ClickOverFlow("Edit Schedule");
        ValidateData("Validate the  WorkGroup is displayed", inspectionsPage.workGroupText.getText(), "Electrician");
        ValidateData("Validate the  technician is displayed", inspectionsPage.technicianNameText.getText(), "Sam Williams");
        inspectionsPage.click(inspectionsPage.editScheduleCancelBtn, "");
        inspectionsPage.scrollToTopOfPage();
        inspectionsPage.clickComments();
        inspectionsPage.ClickSaveCheckList();
        inspectionsPage.clickOnInsHyperLink();
        inspectionsPage.clickOnInsTimeWorkedTab();
        inspectionsPage.clickOnAddTime();
        inspectionsPage.actualTimeWorked("1", "30");
        inspectionsPage.submitTimeWorked();
        inspectionsPage.clickOnGeneralTab();
        inspectionsPage.cancelInsFromDetailPage("this");


        insNumber = insNumber.substring(0, insNumber.length() - 1) + "4";

        //4th Iteration
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1801753"})
    @Test(priority = 1, description = "[OLD RECURRENCE PATTERN] Cancel a dispatched recurring Unit inspection assigned to a Work group and technician in Bulk actions")
    public void Ins_1801753() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1801753");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspectionWithSpecificWgp("Unit Inspection", "Inspection", chkName, "1", "101 - John Hayworth", "Daily", "Electrician", "Sam Williams");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();;
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.validateDynamicTable("5", "Dispatched");
        inspectionsPage.validateDynamicTable("6", "Sam Williams");
        inspectionsPage.validateDynamicTable("7", "INSPECTION CPO");
        inspectionsPage.selectCheckbox(insNumber);

        inspectionsPage.clickBulkCancel();
        inspectionsPage.clickBulkCancelInspection();

        insNumber = insNumber.substring(0, insNumber.length() - 1) + "2";

        //2nd Iteration
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.validateDynamicTable("5", "Dispatched");
        inspectionsPage.validateDynamicTable("6", "Sam Williams");
        inspectionsPage.validateDynamicTable("7", "INSPECTION CPO");
        inspectionsPage.clickInsNumber();

        inspectionsPage.VerifyInsDetailsData("Assigned To", "Sam Williams");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();

        inspectionsPage.VerifyInsCheckListData("Assigned To", "Sam Williams");

        inspectionsPage.ClickOverFlow("Edit Schedule");
        ValidateData("Validate the  WorkGroup is displayed", inspectionsPage.workGroupText.getText(), "Electrician");
        ValidateData("Validate the  technician is displayed", inspectionsPage.technicianNameText.getText(), "Sam Williams");
        inspectionsPage.click(inspectionsPage.editScheduleCancelBtn, "");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063780"})
    @Test(priority = 1, description = "Create a recurring Inspection for Asset - Recur everyday that will end on a specific date")
    public void Ins_1063780() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063780");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringAssetInspection("Asset Inspection", "Custom", chkName, "1", name2, "single", "dispatch");
        inspectionsPage.selectFrequency("Daily");
        explicitWait(3);
        //inspectionsPage.verifyStartDate();
        inspectionsPage.VerifyRepeatDayFields("days");
        inspectionsPage.EnterRepeatMonthValue("1");
        String endDate = inspectionsPage.enterFutureEndDate("10");
        inspectionsPage.SubmitInspection();
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyColourOfNewInspection();
        inspectionsPage.verifyInsData(1, "Every day", "NA");
        inspectionsPage.clickInsNumber();
        inspectionsPage.verifyInsDetailPageData(1, "Every day", "today", endDate, "NA");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063802"})
    @Test(priority = 1, description = "Create a recurring Inspection for Asset - Recur once every week that will end on a specific date")
    public void Ins_1063802() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063802");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringAssetInspection("Asset Inspection", "Custom", chkName, "1", name2, "single", "dispatch");
        inspectionsPage.selectFrequency("Weekly");
        explicitWait(3);
        inspectionsPage.verifyStartDate();
        inspectionsPage.VerifyRecurringDayFields();
        inspectionsPage.VerifyRepeatDayFields("weeks");
        inspectionsPage.SelectRecurringDay("Tuesday");
        inspectionsPage.EnterRepeatMonthValue("1");
        String endDate = inspectionsPage.enterFutureEndDate("10");
        inspectionsPage.SubmitInspection();
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyColourOfNewInspection();

        Calendar c1 = Calendar.getInstance();
        int day = Calendar.TUESDAY;
        int today = c1.get(Calendar.DAY_OF_WEEK);
        inspectionsPage.verifyWeekReccurenceData(today, day - 1, "Every week - T");

      /*  inspectionsPage.verifyInsData(7, "Every week - T", "NA");
        inspectionsPage.clickInsNumber();
        inspectionsPage.verifyInsDetailPageData(7, "Every week - T", "today", endDate, "NA");*/

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063873"})
    @Test(priority = 1, description = "Create a recurring Inspection for Common Area - Recur everyday that will end on a specific date")
    public void Ins_1063873() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063873");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.RecurringCommonAreaInspection("Common Area Inspection", "Inspection", chkName, "Building 1");
        inspectionsPage.selectFrequency("Daily");
      //  inspectionsPage.verifyStartDate();
        inspectionsPage.VerifyRepeatDayFields("days");
        inspectionsPage.EnterRepeatMonthValue("1");
        String endDate = inspectionsPage.enterFutureEndDate("10");
        inspectionsPage.SubmitInspection();
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyColourOfNewInspection();
        inspectionsPage.verifyInsData(1, "Every day", "NA");
        inspectionsPage.clickInsNumber();
        inspectionsPage.verifyInsDetailPageData(1, "Every day", "today", endDate, "NA");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1836310"})
    @Test(priority = 1, description = "Create Service Request from Inspection for different Inspection and checklist types - populate Preferred date and Preferred time")
    public void Ins_1836310() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1836310");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createAssetInspection("","Asset Inspection", "Custom", "Property Fire Hazard Checklist", "1", "101", "Once", "Appliance", "DW - 001-Dishwasher", "dispatch");
        explicitWait(3);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklist("Custom", "New Service Request", "preferredDateTime", "5", 1);
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifyPreferredSrDateTime("preferredDateTime");

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Inspection", "Pool Inspection", "Building", "Maint tech 2", techSmith, "Monthly");
       explicitWait(20);
        String insNumber1 = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklist("Inspection", "New Service Request", "preferredDateTime", "5", 1);
       explicitWait(3);
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifyPreferredSrDateTime("preferredDateTime");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1836312"})
    @Test(priority = 1, description = "Create Service Request from Inspection for different Inspection and checklist types - populate Preferred date and Preferred time")
    public void Ins_1836312() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1836312");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Inspection", "Pool Inspection", "1", "101", "Once");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklist("Inspection", "New Service Request", "preferredDate", "5", 2);
        serviceRequestsPage.clickOnSrLink(2);
        serviceRequestsPage.verifyPreferredSrDateTime("preferredDate");

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Standard", "Pool Inspection", "1", "101", "Once");
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        String insNumber1 = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklist("Standard", "New Service Request", "preferredDate", "5", 2);
        serviceRequestsPage.clickOnSrLink(2);
        serviceRequestsPage.verifyPreferredSrDateTime("preferredDate");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1836314"})
    @Test(priority = 1, description = "Create Service Request from Inspection - populate Preferred time ONLY")
    public void Ins_1836314() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1836314");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Custom", "Property Fire Hazard Checklist", "Executive offices", "Maint tech 2", techSmith, "Monthly");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklist("Custom", "New Service Request", "preferredTime", "5", 1);
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifyPreferredSrDateTime("preferredTime");

        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createApartmentInspection("","Apartment Inspection", "Apartment", "apt", "101", "Once", "dispatch");
        String insNumber2 = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber2);
        inspectionsPage.clickInsNumber();
        inspectionsPage.clickOnAptChecklistName();
        explicitWait(5);
        inspectionsPage.AddSrToChecklist("Apartment", "New Service Request", "preferredTime", "5", 1);
        serviceRequestsPage.clickOnSrLink(1);
        serviceRequestsPage.verifyPreferredSrDateTime("preferredTime");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1965494"})
    @Test(priority = 1, description = "Re-open Completed Apartment type Inspection event")
    public void Ins_1965494() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1965494");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createApartmentInspection("","Apartment Inspection", "Custom", "Security Patrol Light Check", "105", "Once", "dispatch");
        explicitWait(7);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.clickComments();
        inspectionsPage.ClickSaveCheckList();
        inspectionsPage.VerifyResponses();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.addTimeWorkedInDetailsPage("Bob Smith");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.completeInspectionFromListView("Complete Inspection");
        explicitWait(2);
        inspectionsPage.ClickSubmit();

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(3);
        inspectionsPage.VerifyReOpenInspection("Re-open Inspection");
        inspectionsPage.VerifyReopenInspectionFields(insNumber, "Apt 105", "Security Patrol Light Check");
        inspectionsPage.click(inspectionsPage.reopenCancelBtn, "Clicked on Cancel Button in Reopen Section");
        inspectionsPage.VerifyReOpenInspection("Re-open Inspection");
        inspectionsPage.VerifyReopenInspectionFields(insNumber, "Apt 105", "Security Patrol Light Check");
        inspectionsPage.click(inspectionsPage.reopenSubmitBtn, "Clicked on Submit Button in Reopen Section");
        inspectionsPage.verifyToastMessage("Inspection Re-opened!");

        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyStatus("Dispatched", "Bob Smith");
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.VerifyOverFlowsAfterReOpenInspection();

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1894166"})
    @Test(priority = 1, description = "[Building ON] Create inspections for multiple units from different buildings and different floor plans ")
    public void Ins_1894166() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1894167");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        String info[] = inspectionsPage.createMultipleUnitIns("Unit Inspection", "Inspection", chkName, "1", "2", name2, "202", "Once", "Dispatch", "NA");
        info[0] = info[0].substring(5, info[0].length()).trim();
        info[2] = info[2].substring(5, info[2].length()).trim();
        System.out.println(info[0]);
        System.out.println(info[2]);
        inspectionsPage.associateAssetToChecklist("None");
        explicitWait(5);
        String insNumber1 = inspectionsPage.getInspectionNumber();
        String insNumber2 = inspectionsPage.getInspectionNumber2();

        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        explicitWait(2);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.VerifyInsCheckListData("Floor Plan", info[0]);

        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber2);
        explicitWait(2);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.VerifyInsCheckListData("Floor Plan", info[2]);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1894167"})
    @Test(priority = 1, description = "[Building ON] Create inspections for multiple units from same building but different floor plans ")
    public void Ins_1894167() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1894167");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        String info[] = inspectionsPage.createMultipleUnitIns("Unit Inspection", "Inspection", chkName, "1", "1", "102", name2, "Once", "Dispatch", "NA");
        info[0] = info[0].substring(5, info[0].length()).trim();
        info[2] = info[2].substring(5, info[2].length()).trim();
        System.out.println(info[0]);
        System.out.println(info[2]);
        inspectionsPage.associateAssetToChecklist("None");
        explicitWait(5);
        String insNumber1 = inspectionsPage.getInspectionNumber();
        String insNumber2 = inspectionsPage.getInspectionNumber2();

        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        explicitWait(2);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.VerifyInsCheckListData("Floor Plan", info[0]);

        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber2);
        explicitWait(2);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.VerifyInsCheckListData("Floor Plan", info[2]);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1894168"})
    @Test(priority = 1, description = "[Building ON] Create inspections for multiple units from DIFFERENT buildings but SAME floor plan ")
    public void Ins_1894168() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1894168");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        String info[] = inspectionsPage.createMultipleUnitIns("Unit Inspection", "Inspection", chkName, "2", "5", "202", "501", "Once", "Dispatch", "NA");
        info[0] = info[0].substring(5, info[0].length()).trim();
        info[2] = info[2].substring(5, info[2].length()).trim();
        System.out.println(info[0]);
        System.out.println(info[2]);
        inspectionsPage.associateAssetToChecklist("None");
        explicitWait(5);
        String insNumber1 = inspectionsPage.getInspectionNumber();
        String insNumber2 = inspectionsPage.getInspectionNumber2();

        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        explicitWait(2);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.VerifyInsCheckListData("Floor Plan", info[0]);

        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber2);
        explicitWait(2);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.VerifyInsCheckListData("Floor Plan", info[2]);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1894169"})
    @Test(priority = 1, description = "[Building ON] Create inspections for multiple units from same building AND floor plan")
    public void Ins_1894169() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1894169");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        String info[] = inspectionsPage.createMultipleUnitIns("Unit Inspection", "Inspection", chkName, "1", "1", "105", "103", "Once", "Dispatch", "NA");
        info[0] = info[0].substring(5, info[0].length()).trim();
        info[2] = info[2].substring(5, info[2].length()).trim();
        System.out.println(info[0]);
        System.out.println(info[2]);
        inspectionsPage.associateAssetToChecklist("None");
        explicitWait(5);
        String insNumber1 = inspectionsPage.getInspectionNumber();
        String insNumber2 = inspectionsPage.getInspectionNumber2();

        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        explicitWait(2);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.VerifyInsCheckListData("Floor Plan", info[0]);

        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber2);
        explicitWait(2);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.VerifyInsCheckListData("Floor Plan", info[2]);
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1894171"})
    @Test(priority = 1, description = "[Building OFF] Create inspections for multiple units with different floor plans ")
    public void Ins_1894171() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1894171");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Garden Court");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        String info[] = inspectionsPage.createMultipleUnitInsBuildingOff("Unit Inspection", "Standard", "HVAC Inspection", "1 - Amy Walsh", "20 - Sebastian Nelson", "Once", "Dispatch", "NA");
        info[0] = info[0].substring(5, info[0].length()).trim();
        info[2] = info[2].substring(5, info[2].length()).trim();
        System.out.println(info[0]);
        System.out.println(info[2]);
        inspectionsPage.associateAssetToChecklist("None");
        explicitWait(5);
        String insNumber1 = inspectionsPage.getInspectionNumber();
        String insNumber2 = inspectionsPage.getInspectionNumber2();

        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        explicitWait(2);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.VerifyInsCheckListData("Floor Plan", info[0]);

        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber2);
        explicitWait(2);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.VerifyInsCheckListData("Floor Plan", info[2]);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1894172"})
    @Test(priority = 1, description = "[Building OFF] Create inspections for multiple units with same floor plan ")
    public void Ins_1894172() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1894172");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Garden Court");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        String info[] = inspectionsPage.createMultipleUnitInsBuildingOff("Unit Inspection", "Standard", "HVAC Inspection", "1 - Amy Walsh", "10 - Erin Dennis", "Once", "Dispatch", "NA");
        info[0] = info[0].substring(5, info[0].length()).trim();
        info[2] = info[2].substring(5, info[2].length()).trim();
        System.out.println(info[0]);
        System.out.println(info[2]);
        inspectionsPage.associateAssetToChecklist("None");
        explicitWait(5);
        String insNumber1 = inspectionsPage.getInspectionNumber();
        String insNumber2 = inspectionsPage.getInspectionNumber2();

        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        explicitWait(2);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.VerifyInsCheckListData("Floor Plan", info[0]);

        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber2);
        explicitWait(2);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.VerifyInsCheckListData("Floor Plan", info[2]);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {""})
    @Test(priority = 1, description = "INS Created from Mobile and verification")
    public void MobileInsIntegration() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Adams Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
        ((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(serverDetails1);
        List<Map<String, Object>> list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("INSNumber"));
        String number = list_DB.get(0).get("insesID").toString();

        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(number);
        inspectionsPage.clickInsNumber();
        inspectionsPage.VerifyInsDetailsData("Frequency", "Once");
        inspectionsPage.VerifyInsDetailsData("Inspection type", "Asset");
        inspectionsPage.VerifyInsDetailsData("Checklist type", "Standard");
        inspectionsPage.VerifyInsDetailsData("Checklist name", "Pool Inspection");
        inspectionsPage.VerifyInsDetailsData("Location", "Picnic area");
        inspectionsPage.VerifyInsDetailsData("Status", "Dispatched");
        inspectionsPage.VerifyInsDetailsData("Property", "Adams Stations");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {""})
    @Test(priority = 1, description = "Cancel Non Recurring Unit Inspection")
    public void InsIntegration() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Adams Stations");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        String insNumber = "00";
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createInspectionWOTechInteg("Unit Inspection", "Inspection", "pay", "1", "101 - Megan Tisdale", "Once");
        inspectionsPage.selectSearchType("Inspection Number");
        insNumber = inspectionsPage.readInspectionNumber();
        System.out.println("Inspection number created" + insNumber);


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2073120"})
    @Test(priority = 1, description = "Re-open Completed Apartment type Inspection event")
    public void Ins_2073120() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2073120");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createApartmentInspection("","Apartment Inspection", "Custom", "Security Patrol Light Check", "105", "Once", "dispatch");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.clickComments();
        explicitWait(3);
        inspectionsPage.ClickSaveCheckList();
        inspectionsPage.VerifyResponses();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.addTimeWorkedInDetailsPage("Bob Smith");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.completeInspectionFromListView("Complete Inspection");
        explicitWait(2);
        inspectionsPage.ClickSubmit();


        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createApartmentInspection("","Apartment Inspection", "Custom", "Security Patrol Light Check", "105", "Once", "dispatch");
        String insNumber1 = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.clickOnChecklistName();
        explicitWait(3);
        inspectionsPage.VerifyShowInspectionResults(insNumber, "Fair", prodDtFormat);


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1976995"})
    @Test(priority = 1, description = "[RPF-Inspection Template Settings] Create an custom template")
    public void Ins_1976995() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1976995");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DeleteInsRecords(armStrong);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.ClickOnInspectionTemplate();
        String templateName = inspectionsPage.CreateNewTemplate("Custom");
        String no = inspectionsPage.getRowNumber(templateName);
        System.out.println(no);
        inspectionsPage.EditTemplate(no, "Edit");
        explicitWait(2);


    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063628"})
    @Test(priority = 1, description = "Attach a file upon creation of new service request from inspection")
    public void Ins_1063628() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063628");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Standard", "HVAC Inspection", "Executive offices", "Maint tech 2", techSmith, "Monthly");
        explicitWait(4);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.insChecklistPageDisplayed();
        String srNumber = inspectionsPage.AddSrToChecklist("Standard", "New Service Request", "Common Area", "5", 1);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", srNumber);
        serviceRequestsPage.clickUnit();
        explicitWait(4);
        serviceRequestsPage.scrollToBottomOfPage();
        serviceRequestsPage.click(serviceRequestsPage.fileOverFlow, "click");
        serviceRequestsPage.fileOptions();
        serviceRequestsPage.selectAction("Delete File");
        serviceRequestsPage.verifyToastMessage("File deleted successfully!");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1273887"})
    @Test(priority = 1, description = "Delete File/ Photo on Inspection checklist page > Inspection item > Check icon > Photo aside")
    public void Ins_1273887() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1273887");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspectionWithSpecificWgp("Unit Inspection", "Inspection", "pay", "1", "103", "Daily", "Electrician", "Sam Williams");
        String insNumber = inspectionsPage.getInspectionNumber();
        explicitWait(7);
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.validateDynamicTable("5", "Dispatched");
        inspectionsPage.clickInsNumber();
        explicitWait(3);
        inspectionsPage.addFiles();
        inspectionsPage.verifyToastMessage("Inspection file has been uploaded successfully!");
        inspectionsPage.sleep();
        inspectionsPage.clickFileOverFlow();
        inspectionsPage.selectAction("Delete File");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1886652"})
    @Test(priority = 1, description = "Complete Inspection on Make Ready > Inspection task > 3 dot > View task details > 3 dot > Complete Task when Require a comment when an Item/Task fails is ENABLED")
    public void Ins_1886652() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1886652");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        /*leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Custom", "Custom Temp", "1", "102", "Once");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();

        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
       inspectionsPage.clickOnChecklistName();
       inspectionsPage.clickGoodComments();
       explicitWait(3);*/
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        explicitWait(4);
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.createMrbInspection("Custom", chkName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        int col = makeReadyBoardPage.getColumnNumberByCellText("Additional Tasks");
        System.out.println(col);
        makeReadyBoardPage.clickIns(col+1);
        makeReadyBoardPage.clickToggleBtnOnMoveOutIns();
        explicitWait(2);
        makeReadyBoardPage.dispatchMrbInspection();
        makeReadyBoardPage.ClickCheckListName();

        String no = inspectionsPage.headerLnk.getText();
        inspectionsPage.click(inspectionsPage.headerLnk, "");
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(no);
        explicitWait(3);
        inspectionsPage.clickInsNumber();
        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(no);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.clickCommentsWithText("Good");
        inspectionsPage.clickGoodComments();
        explicitWait(3);

        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        col = makeReadyBoardPage.getColumnNumberByCellText("Additional Tasks");
        makeReadyBoardPage.clickIns(col+1);
        makeReadyBoardPage.clickToggleBtnOnMoveOutIns();
        explicitWait(2);
        makeReadyBoardPage.ClickCompleteTask("Notes required for Sub1");
        makeReadyBoardPage.ClickCheckListName();
        no = inspectionsPage.headerLnk.getText();
        inspectionsPage.click(inspectionsPage.headerLnk, "");
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(no);
        inspectionsPage.clickOnChecklistName();
       // inspectionsPage.clickNAComments(2);
        inspectionsPage.ClickSaveCheckList();
        explicitWait(5);
        inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 1);
       // inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 2);
      /*  inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 3);
        inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 4);
        inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 5);*/
        inspectionsPage.ClickSaveCheckList();


        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        col = makeReadyBoardPage.getColumnNumberByCellText("Additional Tasks");
        makeReadyBoardPage.clickIns(col+1);
        makeReadyBoardPage.clickToggleBtnOnMoveOutIns();
        makeReadyBoardPage.ClickCompleteTask("Inspection has been Completed!");
        makeReadyBoardPage.click(makeReadyBoardPage.moveOutCloseBtn, "");

        explicitWait(4);
        makeReadyBoardPage.VerifyCompleteIns();


        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(no);
        inspectionsPage.clickOnChecklistName();
        explicitWait(3);
        inspectionsPage.VerifyReOpenInspection("Re-open Inspection");
        inspectionsPage.click(inspectionsPage.reOpenInsBtn, "");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1887264"})
    @Test(priority = 1, description = "Complete Inspection on Inspection Details Page > 3 dot > Complete Inspection when time spent on an inspection event is required when completing a checklist setup is ENABLED")
    public void Ins_1887264() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1887264");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);

        inspectionsPage.createInspection("Unit Inspection", "Standard", "HVAC Inspection", "1", "103", "Once");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.ClickCheckListName();
        String location = inspectionsPage.getLocation();
        inspectionsPage.clickNAComments(3);
        inspectionsPage.ClickSaveCheckList();
        explicitWait(7);
        inspectionsPage.scrollToBottomOfPage();
        inspectionsPage.click(inspectionsPage.completeSubmitBtn, "");
        inspectionsPage.verifyToastMessage("Time worked is required before completing the inspection");

        leftMenu.clickAndSwitchToLeftMenu("Calendar");
        leftMenu.waitForPageLoad();
        leftMenu.Wait();
        CalendarPage calendarPage = getPageFactory().getPageObject(CalendarPage.class);
        calendarPage.completeIns(insNumber, location);
        calendarPage.ClickCompleteInsSubmit();
        calendarPage.verifyToastMessage("Time worked is required before completing the inspection");
        explicitWait(5);
        calendarPage.click(calendarPage.cancelInsSubmitButton, "");
        explicitWait(2);
        calendarPage.click(calendarPage.closeBtn, "");
        explicitWait(2);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(14);
        inspectionsPage.clickInsNumber();
        inspectionsPage.clickOnInsTimeWorkedTab();
        inspectionsPage.clickOnAddTime();
        inspectionsPage.addTimeWork(group, "Any technician");
        explicitWait(2);
        inspectionsPage.addTechnician(techSmith);
        inspectionsPage.addNotes("Test Note");
        inspectionsPage.actualTimeWorked("1", "30");
        inspectionsPage.submitTimeWorked();
        System.out.println("np" + insNumber);
        inspectionsPage.sleep();
        inspectionsPage.waitForPageLoad();
        leftMenu.clickAndSwitchToLeftMenu("Calendar");
        leftMenu.waitForPageLoad();
        leftMenu.Wait();
        calendarPage.completeIns(insNumber, location);
//        inspectionsPage.completeInsResponse();
        calendarPage.ClickCompleteInsSubmit();
        calendarPage.verifyToastMessage("Inspection has been Completed!");
        calendarPage.sleep();
        calendarPage.ClickClose();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        calendarPage.sleep();
        inspectionsPage.VerifyStatus(insNumber);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1887265"})
    @Test(priority = 1, description = "Complete Inspection on Inspection List view > 3 dot > Complete Inspection when time spent on an inspection event is required when completing a checklist setup is ENABLED")
    public void Ins_1887265() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1887265");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Inspection", chkName, "1", "103", "Once");
        inspectionsPage.clickAsset();
        explicitWait(10);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.clickNAComments(5);
        inspectionsPage.ClickSaveCheckList();
        explicitWait(7);
        inspectionsPage.scrollToBottomOfPage();
        inspectionsPage.click(inspectionsPage.completeSubmitBtn, "");
        inspectionsPage.verifyToastMessage("Time worked is required before completing the inspection");

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(14);
        inspectionsPage.clickInsNumber();
        inspectionsPage.clickOnInsTimeWorkedTab();
        inspectionsPage.clickOnAddTime();
        inspectionsPage.addTimeWork(group, "Any technician");
        explicitWait(2);
        inspectionsPage.addTechnician(techSmith);
        inspectionsPage.addNotes("Test Note");
        inspectionsPage.actualTimeWorked("1", "30");
        inspectionsPage.submitTimeWorked();
        explicitWait(3);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.completeInspectionFromListView("Complete Inspection");
        explicitWait(2);
        inspectionsPage.ClickSubmit();

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(5);
        inspectionsPage.VerifyStatus(insNumber);
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1034680"})
    @Test(priority = 1, description = "Complete Inspection on Calendar view > Inspection > Complete button when Require a comment when an Item/Task fails is ENABLED")
    public void Ins_1034680() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1034680");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Custom", chkName, "1", "103", "Once");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();

        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        String location = inspectionsPage.getLocation();
        inspectionsPage.clickCommentsWithText("Good");

        inspectionsPage.clickGoodComments();
        explicitWait(3);
        inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 2);
       /* inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 3);
        inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 4);
        inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 5);*/
        inspectionsPage.Wait();
        leftMenu.clickAndSwitchToLeftMenu("Calendar");
        leftMenu.waitForPageLoad();
        leftMenu.Wait();
        CalendarPage calendarPage = getPageFactory().getPageObject(CalendarPage.class);
        calendarPage.completeIns(insNumber, location);
        calendarPage.ClickCompleteInsSubmit();
        calendarPage.verifyToastMessage("Notes required for Sub1");
        explicitWait(5);
        calendarPage.click(calendarPage.cancelInsSubmitButton, "");
        explicitWait(2);
        calendarPage.click(calendarPage.closeBtn, "");
        explicitWait(2);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);

        inspectionsPage.clickOnChecklistName();
        explicitWait(3);
        inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 1);
        leftMenu.clickAndSwitchToLeftMenu("Calendar");
        calendarPage = getPageFactory().getPageObject(CalendarPage.class);

        leftMenu.waitForPageLoad();
        leftMenu.Wait();
        calendarPage.completeIns(insNumber, location);
        calendarPage.ClickCompleteInsSubmit();
        calendarPage.verifyToastMessage("Inspection has been Completed!");
        calendarPage.sleep();
        calendarPage.ClickClose();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        calendarPage.sleep();
        inspectionsPage.VerifyStatus(insNumber);
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1034683"})
    @Test(priority = 1, description = "Complete Inspection on Inspection List view > 3 dot > Complete Inspection when Require a comment when an Item/Task fails is ENABLED")
    public void Ins_1034683() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1034683");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Custom", chkName, "1", "103", "Once");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.clickCommentsWithText("Good");
        inspectionsPage.clickGoodComments();
        explicitWait(3);
        inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 2);
       /* inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 3);
        inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 4);
        inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 5);*/
        inspectionsPage.Wait();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.completeInspectionFromListView("Complete Inspection");
        inspectionsPage.Wait();
        inspectionsPage.click(inspectionsPage.completeInsLisViewSubmitBtn, "");
        inspectionsPage.verifyToastMessage("Notes required for Sub1");
        inspectionsPage.Wait();
        inspectionsPage.click(inspectionsPage.cancelInsLisViewSubmitBtn, "");

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(3);
        inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 1);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.completeInspectionFromListView("Complete Inspection");
        inspectionsPage.Wait();
        inspectionsPage.click(inspectionsPage.completeInsLisViewSubmitBtn, "");
        inspectionsPage.verifyToastMessage("Inspection has been Completed!");
        inspectionsPage.VerifyStatus(insNumber);
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1034729", "1554997"})
    @Test(priority = 1, description = "Complete Inspection on Inspection Details Page > 3 dot > Complete Inspection when Require a comment when an Item/Task fails is ENABLED")
    public void Ins_1034729() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1034729");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Custom", chkName, "1", "103", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        //Verify the schedule Start Date.
        //inspectionsPage.VerifyInsDetailsData("Scheduled start date", inspectionsPage.getCurrentTzDate("UTC-5", dtFormat));
        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.clickCommentsWithText("Good");
        inspectionsPage.clickGoodComments();
        explicitWait(3);
        inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 2);
     /*   inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 3);
        inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 4);
        inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 5);*/
        inspectionsPage.Wait();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.completeInspectionInDetailView("Complete Inspection");
        inspectionsPage.Wait();
        inspectionsPage.click(inspectionsPage.completeInsLisViewSubmitBtn, "");
        inspectionsPage.verifyToastMessage("Notes required for Sub1");
        inspectionsPage.Wait();
        inspectionsPage.click(inspectionsPage.cancelInsLisViewSubmitBtn, "");

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(3);
        inspectionsPage.clickOnAddNotesToChecklistItem("Add Notes", 1);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.Wait();
        inspectionsPage.clickInsNumber();
        inspectionsPage.completeInspectionInDetailView("Complete Inspection");
        inspectionsPage.Wait();
        inspectionsPage.click(inspectionsPage.completeInsLisViewSubmitBtn, "");
        inspectionsPage.verifyToastMessage("Inspection has been Completed!");

        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        inspectionsPage.VerifyStatus(insNumber);
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1887266"})
    @Test(priority = 1, description = "Complete Inspection on Inspection Details Page > 3 dot > Complete Inspection when time spent on an inspection event is required when completing a checklist setup is ENABLED")
    public void Ins_1887266() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1887266");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspection("Unit Inspection", "Inspection", chkName, "1", name1, "Once");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);

        inspectionsPage.clickOnChecklistName();
        inspectionsPage.clickNAComments(5);
        inspectionsPage.ClickSaveCheckList();
        explicitWait(7);
        inspectionsPage.scrollToBottomOfPage();
        inspectionsPage.click(inspectionsPage.completeSubmitBtn, "");
        inspectionsPage.verifyToastMessage("Time worked is required before completing the inspection");

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(14);

        inspectionsPage.completeInspectionFromListView("Complete Inspection");
        inspectionsPage.Wait();
        inspectionsPage.click(inspectionsPage.completeInsLisViewSubmitBtn, "");
        inspectionsPage.verifyToastMessage("Time worked is required before completing the inspection");
        inspectionsPage.Wait();
        inspectionsPage.click(inspectionsPage.cancelInsLisViewSubmitBtn, "");
        explicitWait(2);
        inspectionsPage.clickInsNumber();
        explicitWait(4);
        inspectionsPage.clickOnInsTimeWorkedTab();
        inspectionsPage.clickOnAddTime();
        inspectionsPage.addTimeWork(group, "Any technician");
        explicitWait(2);
        inspectionsPage.addTechnician(techSmith);
        inspectionsPage.addNotes("Test Note");
        inspectionsPage.actualTimeWorked("1", "30");
        inspectionsPage.submitTimeWorked();
        explicitWait(3);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(3);
        inspectionsPage.completeInspectionFromListView("Complete Inspection");
        inspectionsPage.Wait();
        inspectionsPage.click(inspectionsPage.completeInsLisViewSubmitBtn, "");
        inspectionsPage.verifyToastMessage("Inspection has been Completed!");

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(5);
        inspectionsPage.VerifyStatus(insNumber);
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1887267", "1887268"})
    @Test(priority = 1, description = "Complete Inspection on Make Ready Board > Inspection task > 3 dot > Complete task when time spent on an inspection event is required when completing a checklist setup is ENABLED")
    public void Ins_1887267() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1887267");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        explicitWait(4);
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.createMrbInspection("Custom", "CPO INSPECTION");
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        int col = makeReadyBoardPage.getColumnNumberByCellText("Additional Tasks");
        System.out.println(col);
        makeReadyBoardPage.clickIns(col+1);
        makeReadyBoardPage.clickToggleBtnOnMoveOutIns();
        explicitWait(2);
        makeReadyBoardPage.dispatchMrbInspection();
        makeReadyBoardPage.ClickCheckListName();

        String no = inspectionsPage.headerLnk.getText();
        inspectionsPage.click(inspectionsPage.headerLnk, "");
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(no);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.clickNAComments(5);
        inspectionsPage.ClickSaveCheckList();
        explicitWait(7);
        inspectionsPage.scrollToBottomOfPage();
        inspectionsPage.click(inspectionsPage.completeSubmitBtn, "");
        inspectionsPage.verifyToastMessage("Time worked is required before completing the inspection");


        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.clickIns(col+1);
        makeReadyBoardPage.clickToggleBtnOnMoveOutIns();
        explicitWait(2);
        makeReadyBoardPage.ClickCompleteTask("Time worked is required before completing the inspection");
        makeReadyBoardPage.ClickCheckListName();
        inspectionsPage.click(inspectionsPage.headerLnk, "");
        explicitWait(3);

        inspectionsPage.clickOnInsTimeWorkedTab();
        inspectionsPage.clickOnAddTime();
        inspectionsPage.addTimeWork(group, "Any technician");
        explicitWait(2);
        inspectionsPage.addTechnician(techSmith);
        inspectionsPage.addNotes("Test Note");
        inspectionsPage.actualTimeWorked("1", "30");
        inspectionsPage.submitTimeWorked();
        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.clickIns(col+1);
        makeReadyBoardPage.clickToggleBtnOnMoveOutIns();
        makeReadyBoardPage.ClickCompleteTask("Inspection has been Completed!");
        makeReadyBoardPage.click(makeReadyBoardPage.moveOutCloseBtn, "");

        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.VerifyCompleteIns();

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(no);
        inspectionsPage.clickOnChecklistName();
        explicitWait(3);
        inspectionsPage.VerifyReOpenInspection("Re-open Inspection");
        inspectionsPage.click(inspectionsPage.reOpenInsBtn, "");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1679427"})
    @Test(priority = 1, description = "Cancel a recurring Inspection for Unit - Recur every month on specific date that will end based on the number of occurrences")
    public void Ins_1679427() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1679427");
        InspectionsTests inspectionsTests = new InspectionsTests();
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        inspectionsTests.Ins_1683544();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.sleep();
        inspectionsPage.cancelTheInspection("Cancel Inspection", insNumber, "N", "Y");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        insNumber = insNumber.substring(0, insNumber.length() - 1) + "2";
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.sleep();
        inspectionsPage.cancelTheInspection("Cancel Inspection", insNumber, "N", "all");

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyNoRecord();
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1681642", "1681644"})
    @Test(priority = 1, description = "Unit inspection uses the new behavior - Cancel using the \"Cancel this event only\"")
    public void Ins_1681642() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1681642");
        InspectionsTests inspectionsTests = new InspectionsTests();
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        inspectionsTests.Ins_1681638();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        // inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.sleep();
        inspectionsPage.dispatchInspection("Dispatch Inspection", "Maint tech 2", techSmith,insNumber);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.cancelTheInspection("Cancel Inspection", insNumber, "N", "Y");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        insNumber = insNumber.substring(0, insNumber.length() - 1) + "2";
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyNoRecord();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1682319", "1682320"})
    @Test(priority = 1, description = "Asset inspection is created using the new recurrence pattern - Cancel using the \"Cancel this event only\"")
    public void Ins_1682319() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1681642");
        InspectionsTests inspectionsTests = new InspectionsTests();
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        inspectionsTests.Ins_1681666();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.sleep();
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.cancelTheInspection("Cancel Inspection", insNumber, "N", "Y");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        insNumber = insNumber.substring(0, insNumber.length() - 1) + "2";
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyNoRecord();
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2155656", "2155659", "2155657"})
    @Test(priority = 1, description = "[Multiple Properties] Add Bill back on a checklist item")
    public void Ins_2155656() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2155656");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createInspectionMultiPropWOTech(propertyName, "Unit Inspection", "Inspection", chkName, "2", "206 - Sarah Davis", "Monthly");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();;
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        inspectionsPage.clickCheckListName("Scheduled", "Dispatch Inspection", "Maint tech 2", techSmith);

        inspectionsPage.addBillBack("Bill Back", "Replaced cook top", "DAMAGES", "Sarah Davis");

        inspectionsPage.clickComments();
        inspectionsPage.ClickCompleteCheckList();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyCompletedInsDisplayed(insNumber);
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2155658"})
    @Test(priority = 1, description = "[Multiple Properties] Delete/Remove Bill back from Checklist aside panel")
    public void Ins_2155658() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2155658");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Multiple Properties");
        topMenu.selectPropertyFromMultipleProperties(" Armstrong Ridge (MN) ");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createInspectionMultiPropWOTech(propertyName, "Unit Inspection", "Inspection", "Inspection Temp", "2", "206 - Sarah Davis", "Monthly");
        explicitWait(4);
        String insNumber = inspectionsPage.clickCheckListName("Scheduled", "Dispatch Inspection", "Maint tech 2", techSmith);
        inspectionsPage.addBillBack("Bill Back", "Replaced cook top", "DAMAGES", "Sarah Davis");
        inspectionsPage.DeleteBillBack();


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1976994"})
    @Test(priority = 1, description = "[RPF-Inspection Template Settings] Create an inspection-type template")
    public void Ins_1976994() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1976994");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DeleteInsRecords(armStrong);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.ClickOnInspectionTemplate();
        String insTemplate = inspectionsPage.CreateNewInsTemplate("Inspection");
        String no = inspectionsPage.getRowNumber(insTemplate);
        System.out.println(no);
        inspectionsPage.EditInsTemplate(no, "Edit");
        explicitWait(2);


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1980012","1980013","1980015","1980016"})
    @Test(priority = 1, description = "Active tab - Basic search functionality")
    public void Ins_1980012() throws InterruptedException {
        AtuReports.setTestCaseId("1980012");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");


        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
       String ino= inspectionsPage.readInspectionNumber();

        inspectionsPage.searchInspection("Inspection Number", ino);
        inspectionsPage.validateDynamicTable("1", ino);

        inspectionsPage.searchInspection("Inspection Number", "10");
        inspectionsPage.validateDynamicTable("1", "10");
        inspectionsPage.searchInspection("Inspection Number", "@@");
        inspectionsPage.validateDynamicTable("1", "No items.");


        inspectionsPage.searchInspection("Unit Number", "102");
        inspectionsPage.validateDynamicTable("3", "10");

        inspectionsPage.searchInspection("Unit Number", "1-101");
        inspectionsPage.validateDynamicTable("3", "1-101");
        inspectionsPage.searchInspection("Unit Number", "@@");
        inspectionsPage.validateDynamicTable("3", "No items.");

        inspectionsPage.searchInspection("Common Area", "Building");
        inspectionsPage.validateDynamicTable("3", "Building");
        inspectionsPage.searchInspection("Common Area", "res");
        inspectionsPage.validateDynamicTable("3", "No items.");

        inspectionsPage.searchInspection("Submitter", userNameAut);
        inspectionsPage.validateSubmitterDynamicTable("1");

        inspectionsPage.refresh();
        explicitWait(5);
        inspectionsPage.searchInspection("Submitter", "example");
        inspectionsPage.validateSubmitterDynamicTable("1");

        explicitWait(3);
        inspectionsPage.refresh();
        explicitWait(5);
        inspectionsPage.searchInspection("Resident", "John Hayworth");
        inspectionsPage.validateResidentDynamicTable("1", 8);
        inspectionsPage.refresh();
        explicitWait(5);
        inspectionsPage.searchInspection("Resident", "example");
        inspectionsPage.validateResidentDynamicTable("1", 8);

        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Completed Past 7 Days");
        inspectionsPage.searchInspection("Unit Number", "102");
        inspectionsPage.validateDynamicTable("3", "10");

        inspectionsPage.searchInspection("Unit Number", "1-101");
        inspectionsPage.validateDynamicTable("3", "1-101");
        inspectionsPage.searchInspection("Unit Number", "@@");
        inspectionsPage.validateDynamicTable("3", "No items.");

        inspectionsPage.searchInspection("Common Area", "Building");
        inspectionsPage.validateDynamicTable("3", "Building");
        inspectionsPage.searchInspection("Common Area", "example");
        inspectionsPage.validateDynamicTable("3", "No items.");

        inspectionsPage.searchInspection("Submitter", userNameAut);
        inspectionsPage.validateSubmitterDynamicTable("1");
        inspectionsPage.refresh();
        inspectionsPage.searchInspection("Submitter", "example");
        inspectionsPage.validateSubmitterDynamicTable("1");

        explicitWait(3);
        inspectionsPage.refresh();
        explicitWait(5);
        inspectionsPage.searchInspection("Resident", "John Hayworth");
        inspectionsPage.validateResidentDynamicTable("1", 8);
        inspectionsPage.refresh();
        explicitWait(5);
        inspectionsPage.searchInspection("Resident", "example");
        inspectionsPage.validateResidentDynamicTable("1", 8);

        inspectionsPage.validateCompleteStatus("Completed This Month");
        inspectionsPage.searchInspection("Unit Number", "10");
        inspectionsPage.validateDynamicTable("3", "10");

        inspectionsPage.searchInspection("Unit Number", "1-101");
        inspectionsPage.validateDynamicTable("3", "1-101");
        inspectionsPage.searchInspection("Unit Number", "@@");
        inspectionsPage.validateDynamicTable("3", "No items.");

        inspectionsPage.searchInspection("Common Area", "Building");
        inspectionsPage.validateDynamicTable("3", "Building");
        inspectionsPage.searchInspection("Common Area", "example");
        inspectionsPage.validateDynamicTable("3", "No items.");

        inspectionsPage.searchInspection("Submitter", userNameAut);
        inspectionsPage.validateSubmitterDynamicTable("1");
        inspectionsPage.refresh();
        explicitWait(5);
        inspectionsPage.searchInspection("Submitter", "example");
        inspectionsPage.validateSubmitterDynamicTable("1");

        explicitWait(3);
        inspectionsPage.refresh();
        explicitWait(5);
        inspectionsPage.searchInspection("Resident", "John Hayworth");
        inspectionsPage.validateResidentDynamicTable("1", 8);
        explicitWait(3);
        inspectionsPage.refresh();
        explicitWait(3);
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.searchInspection("Resident", "example");
        inspectionsPage.validateResidentDynamicTable("1", 8);

        inspectionsPage.validateCompleteStatus("Canceled Past 7 Days");
        inspectionsPage.searchInspection("Unit Number", "10");
        inspectionsPage.validateDynamicTable("3", "10");

        inspectionsPage.searchInspection("Unit Number", "1-101");
        inspectionsPage.validateDynamicTable("3", "1-101");
        inspectionsPage.searchInspection("Unit Number", "@@");
        inspectionsPage.validateDynamicTable("3", "No items.");

        inspectionsPage.searchInspection("Common Area", "Building");
        inspectionsPage.validateDynamicTable("3", "Building");
        inspectionsPage.searchInspection("Common Area", "example");
        inspectionsPage.validateDynamicTable("3", "No items.");


        inspectionsPage.searchInspection("Submitter", userNameAut);
        inspectionsPage.validateSubmitterDynamicTable("1");
        inspectionsPage.refresh();
        explicitWait(5);
        inspectionsPage.searchInspection("Submitter", "example");
        inspectionsPage.validateSubmitterDynamicTable("1");

        explicitWait(3);
        inspectionsPage.refresh();
        explicitWait(5);
        inspectionsPage.searchInspection("Resident", "John Hayworth");
        inspectionsPage.validateResidentDynamicTable("1", 8);

        explicitWait(3);
        inspectionsPage.refresh();
        explicitWait(10);
        inspectionsPage.searchInspection("Resident", "example");
        inspectionsPage.validateResidentDynamicTable("1", 8);

        inspectionsPage.refresh();
        explicitWait(5);
        String ino1= inspectionsPage.readInspectionNumber();

        inspectionsPage.searchInspection("Inspection Number", ino1);
        inspectionsPage.validateDynamicTable("1", ino1);

        inspectionsPage.searchInspection("Inspection Number", "10");
        inspectionsPage.validateDynamicTable("1", "10");
        inspectionsPage.searchInspection("Inspection Number", "@@");
        inspectionsPage.validateDynamicTable("1", "No items.");



    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1980018", "1980019", "1980020"})
    @Test(priority = 1, description = "[Centralized INS] Filter the Inspection > Completed tab to Canceled 7 days")
    public void Ins_1980020() throws InterruptedException {
        AtuReports.setTestCaseId("1980020");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);

        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Completed Past 7 Days");
        explicitWait(4);
        List<LocalDate> rows = inspectionsPage.convertToDates(inspectionsPage.dateValues);
        inspectionsPage.DateVerifier(rows, 7);
        inspectionsPage.verifyStatusInCompletedTab("Completed", 6);

        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Completed This Month");
        explicitWait(4);
        rows = inspectionsPage.convertToDates(inspectionsPage.dateValues);
        inspectionsPage.DateVerifier(rows, 30);
        inspectionsPage.verifyStatusInCompletedTab("Completed", 6);

        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Canceled Past 7 Days");
        explicitWait(5);
        inspectionsPage.verifyStatusInCompletedTab("Canceled", 6);


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1985570"})
    @Test(priority = 1, description = "[Centralized INS] Bulk Cancel Inspection - Inspection events - Cancel this event Only")
    public void Ins_1985570() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1985570");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        String insNumber = "000";
        String insNumber1 = "000";
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        insNumber = inspectionsPage.InsNumbers();

        inspectionsPage.selectSearchType("Inspection Number");
        insNumber1 = inspectionsPage.InsNumber();
        System.out.println("num1" + insNumber);
        System.out.println("num11" + insNumber1);

        inspectionsPage.selectCheckbox(insNumber);
        inspectionsPage.selectCheckbox(insNumber1);
        inspectionsPage.clickBulkCancel();
        inspectionsPage.clickBulkCancelInspection();
//        inspectionsPage.ClickCompletedTab(insNumber,"Canceled");
//        inspectionsPage.ClickCompletedTab(insNumber1,"Canceled");
        inspectionsPage.click(inspectionsPage.dispatchCompletedTab, "");
        explicitWait(2);
        inspectionsPage.clickFilterButton();
        inspectionsPage.selectOption("Canceled");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyStatusInCompletedTab("Canceled", 6);

        inspectionsPage.clickFilterButton();
        inspectionsPage.selectOption("Canceled");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.verifyStatusInCompletedTab("Canceled", 6);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1992738"})
    @Test(priority = 1, description = "[Centralized INS] Create Unit Inspection - Standard type Inspection event")
    public void Ins_1992738() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1992738");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Standard", "HVAC Inspection", "1", " ", "Once","dispatch");
       explicitWait(3);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.VerifyInsDetailsData("Frequency", "Once");
        inspectionsPage.VerifyInsDetailsData("Inspection type", "Unit");
        inspectionsPage.VerifyInsDetailsData("Checklist type", "Standard");
        inspectionsPage.VerifyInsDetailsData("Status", "Dispatched");
        inspectionsPage.VerifyInsDetailsData("Property", propertyName);
        inspectionsPage.clickActivityTab("Dispatched");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1992735"})
    @Test(priority = 1, description = "[Centralized INS] Create Unit Inspection - Custom type Inspection event")
    public void Ins_1992735() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1992735");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(3);
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Custom", chkName, "1", " ", "Once","dispatch");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();

       // inspectionsPage.VerifyInsDetailsData("Frequency", "Once");
        inspectionsPage.VerifyInsDetailsData("Inspection type", "Unit");
        inspectionsPage.VerifyInsDetailsData("Checklist type", "Custom");
        inspectionsPage.VerifyInsDetailsData("Status", "Dispatched");
        inspectionsPage.VerifyInsDetailsData("Property", propertyName);
        inspectionsPage.clickActivityTab("Scheduled");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1992736"})
    @Test(priority = 1, description = "[Centralized INS] Create Unit Inspection - Inspection type Inspection event - assigned to Vacant Unit")
    public void Ins_1992736() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1992736");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Inspection", chkName, "1", " ", "Once","dispatch");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();

        inspectionsPage.VerifyInsDetailsData("Frequency", "Once");
        inspectionsPage.VerifyInsDetailsData("Inspection type", "Unit");
        inspectionsPage.VerifyInsDetailsData("Checklist type", "Inspection");
        inspectionsPage.VerifyInsDetailsData("Status", "Dispatched");
        inspectionsPage.VerifyInsDetailsData("Property", propertyName);
        inspectionsPage.clickActivityTab("Scheduled");
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1992737"})
    @Test(priority = 1, description = "[Centralized INS] Create Unit Inspection - Inspection type Inspection event - assigned to occupied Unit")
    public void Ins_1992737() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1992737");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Inspection", chkName, "1", "-", "Monthly","dispatch");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();

        //inspectionsPage.VerifyInsDetailsData("Frequency", "Monthly");
        inspectionsPage.VerifyInsDetailsData("Inspection type", "Unit");
        inspectionsPage.VerifyInsDetailsData("Checklist type", "Inspection");
        inspectionsPage.VerifyInsDetailsData("Status", "Dispatched");
        inspectionsPage.VerifyInsDetailsData("Property", propertyName);
        inspectionsPage.clickActivityTab("Scheduled");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2250494"})
    @Test(priority = 1, description = "Create an HWS service request from inspection - Resident must be present is selected by default")
    public void Ins_2250494() throws InterruptedException, ParseException, IOException, UnsupportedFlavorException {
        AtuReports.setTestCaseId("2250494");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", chkName, "1", name2, "Once");
        inspectionsPage.selectSearchType("Inspection Number");
        String insNumber = inspectionsPage.readInspectionNumber();
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.DispatchChecklist("Scheduled", "Dispatch Inspection", "Maint tech 2", techSmith);
        String srNumber = inspectionsPage.AddHWSServiceNumber("Inspection", "New Service Request", "Unit", "6");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        serviceRequestsPage.selectUnitNumber("Request Number", srNumber);
        explicitWait(4);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyTextGeneral("Resident must be present ", "No");
        //Click on 'Request Number'
        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.Wait();
        serviceRequestsPage.Wait();

        ValidateData("verify the checkbox is Disabled", String.valueOf(serviceRequestsPage.residentChb.isEnabled()),"false");
        ValidateData("verify the checkbox is unchecked", String.valueOf(serviceRequestsPage.residentChb.isSelected()),"false");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1980024","1980023","1980027","1980028","1980029","1980030","1980032","1985317"})
    @Test(priority = 1, description = "Completed Tab - Advanced Filter search functionality")
    public void Ins_1980024() throws InterruptedException {
        AtuReports.setTestCaseId("1980024");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);


        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);


        inspectionsPage.ClickFilter();
        inspectionsPage.EnterDateDue();
        List<LocalDate> rows = inspectionsPage.convertToDates(inspectionsPage.dateValues);
        rows = inspectionsPage.convertToDates(inspectionsPage.dateValues);
        inspectionsPage.DateVerifier(rows, 20);

        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.ClickFilter();
        inspectionsPage.EnterDateDue();
        rows = inspectionsPage.convertToDates(inspectionsPage.dateValues);
        inspectionsPage.DateVerifier(rows, 20);

        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.ClickFilter();
        inspectionsPage.CompletedDate();
        rows = inspectionsPage.convertToDates(inspectionsPage.dateValues);
        inspectionsPage.DateVerifier(rows, 20);
        explicitWait(5);
        inspectionsPage.refresh();
        leftMenu.clickOnInspectionIcon();
        explicitWait(5);
        inspectionsPage.ClickFilter();
        inspectionsPage.EnterDateCreated();
        rows = inspectionsPage.convertToDates(inspectionsPage.dateCreatedValues);
        inspectionsPage.DateVerifier(rows, 20);

        inspectionsPage.refresh();
        inspectionsPage.ClickFilter();
        inspectionsPage.SelectStatus("Dispatched");
        inspectionsPage.ClickApply();
        explicitWait(3);
        inspectionsPage.validateDynamicTable("6", "Dispatched");

        inspectionsPage.ClickFilter();
        inspectionsPage.SelectStatus("Scheduled");
        inspectionsPage.ClickApply();
        explicitWait(3);
        inspectionsPage.validateDynamicTable("6", "Scheduled");

        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.ClickFilter();
        inspectionsPage.SelectStatus("Completed");
        inspectionsPage.ClickApply();
        explicitWait(3);
        inspectionsPage.validateDynamicTable("6", "Completed");

        inspectionsPage.ClickFilter();
        inspectionsPage.SelectStatus("Canceled");
        inspectionsPage.ClickApply();
        explicitWait(3);
        inspectionsPage.validateDynamicTable("6", "Canceled");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        inspectionsPage.ClickFilter();
        inspectionsPage.SelectLocation("2", "201");
        inspectionsPage.ClickApply();
        explicitWait(3);
        inspectionsPage.validateDynamicTable("3", "2-201");
        leftMenu.clickOnInspectionIcon();
        explicitWait(5);

        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.ClickFilter();
        inspectionsPage.SelectLocation("2", "201");
        inspectionsPage.ClickApply();
        explicitWait(3);
        inspectionsPage.validateDynamicTable("3", "2-201");

        leftMenu.clickOnInspectionIcon();
        explicitWait(5);
        inspectionsPage.ClickFilter();
        inspectionsPage.SelectCommonArea("Clubhouse");
        inspectionsPage.ClickApply();
        explicitWait(3);
        inspectionsPage.validateDynamicTable("3", "Clubhouse");

        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.ClickFilter();
        inspectionsPage.SelectCommonArea("Clubhouse");
        inspectionsPage.ClickApply();
        explicitWait(3);
        inspectionsPage.validateDynamicTable("3", "Clubhouse");

        leftMenu.clickOnInspectionIcon();
        explicitWait(5);
        inspectionsPage.ClickFilter();
        inspectionsPage.SelectCheckList("Custom", "CPO INSPECTION");
        inspectionsPage.ClickApply();
        explicitWait(3);
        inspectionsPage.validateDynamicTable("8", "CPO INSPECTION");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.ClickFilter();
        inspectionsPage.SelectCheckList("Custom", "CPO INSPECTION");
        inspectionsPage.ClickApply();
        explicitWait(3);
        inspectionsPage.validateDynamicTable("8", "CPO INSPECTION");

    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1980017","1980031"})
    @Test(priority = 1, description = "[Centralized INS][Basic Find] Search Inspection event using Apartment Number")
    public void Ins_1980017() throws InterruptedException {
        AtuReports.setTestCaseId("1980017");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(" Shepard Station ");
        explicitWait(4);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.searchInspection("Apartment Number", "101");
        inspectionsPage.validateDynamicTable("3", "101");

        inspectionsPage.searchInspection("Apartment Number", "Apt 101");
        inspectionsPage.validateDynamicTable("3", "No items.");
        inspectionsPage.searchInspection("Apartment Number", "@@");
        inspectionsPage.validateDynamicTable("3", "No items.");

        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Completed Past 7 Days");
        inspectionsPage.searchInspection("Apartment Number", "101");
        inspectionsPage.validateDynamicTable("3", "101");

        inspectionsPage.searchInspection("Apartment Number", "Apt 101");
        inspectionsPage.validateDynamicTable("3", "No items.");
        inspectionsPage.searchInspection("Apartment Number", "@@");
        inspectionsPage.validateDynamicTable("3", "No items.");

        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Canceled Past 7 Days");
        inspectionsPage.searchInspection("Apartment Number", "101");
        inspectionsPage.validateDynamicTable("3", "101");

        inspectionsPage.searchInspection("Apartment Number", "Apt 101");
        inspectionsPage.validateDynamicTable("3", "No items.");
        inspectionsPage.searchInspection("Apartment Number", "@@");
        inspectionsPage.validateDynamicTable("3", "No items.");
        inspectionsPage.ClickFilter();
        inspectionsPage.selectDropDown(inspectionsPage.aptFilterTypeDropDown,inspectionsPage.aptFilterTypeDropDownOptions,"101");
        inspectionsPage.ClickApply();
        explicitWait(3);
        inspectionsPage.validateDynamicTable("3", "101");

        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.ClickFilter();
        inspectionsPage.selectDropDown(inspectionsPage.aptFilterTypeDropDown,inspectionsPage.aptFilterTypeDropDownOptions,"105");
        inspectionsPage.ClickApply();
        explicitWait(3);
        inspectionsPage.validateDynamicTable("3", "105");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1980022"})
    @Test(priority = 1, description = "[Centralized INS] Filter the Inspection > Active tab to Due This Month")
    public void Ins_1980022() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1980022");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectDropDown(inspectionsPage.filter,inspectionsPage.filterOptions,"Due This Month");
        explicitWait(3);

        List<LocalDate> rows = inspectionsPage.convertToDates(inspectionsPage.dueDatesOrder);
        rows = inspectionsPage.convertToDates(inspectionsPage.dueDatesOrder);
        inspectionsPage.DateVerifierWithInMonth(rows);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1985565","1985566"})
    @Test(priority = 1, description = "[Centralized INS] Bulk Dispatch Unassigned Inspection events on Active Inspection - Unassigned Inspection events within the same site/property")
        public void Ins_1985565() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1985565");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropAdam);
        explicitWait(4);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        inspectionsPage.clickFilterButton();
        inspectionsPage.selectOption("Scheduled");
        explicitWait(5);
        inspectionsPage.waitForLoaderDotsToDisappear();
        String ins1=inspectionsPage.inspection1Txt.getText();
        String ins2=inspectionsPage.inspection2Txt.getText();
        inspectionsPage.jsClick(inspectionsPage.chkBox1,"");
        explicitWait(4);
        inspectionsPage.jsClick(inspectionsPage.chkBox2,"");
        inspectionsPage.ValidateHeaders();
        inspectionsPage.clickBulkDispatch();
        inspectionsPage.jsClick(inspectionsPage.assignTechnicianSubmitButton, "");
        inspectionsPage.verifyToastMessage("Both workgroup and technician are required!");
        inspectionsPage.AssignTechnician("Maint tech 2", techSmith);
        explicitWait(5);
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(ins1);
        inspectionsPage.verifyStatusInCompletedTab("Dispatched",7);
        explicitWait(5);
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(ins2);
        inspectionsPage.verifyStatusInCompletedTab("Dispatched",7);
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1985567"})
    @Test(priority = 1, description = "[Centralized INS] Bulk Dispatch Unassigned Inspection event - Dispatched Inspection events")
    public void Ins_1985567() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1985567");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        inspectionsPage.clickFilterButton();
        inspectionsPage.selectOption("Dispatched");
        explicitWait(5);
        inspectionsPage.waitForLoaderDotsToDisappear();
        String ins1=inspectionsPage.inspection1Txt.getText();
        String ins2=inspectionsPage.inspection2Txt.getText();
        inspectionsPage.jsClick(inspectionsPage.chkBox1,"");
        explicitWait(4);
        inspectionsPage.jsClick(inspectionsPage.chkBox2,"");
        inspectionsPage.ValidateHeaders();
        inspectionsPage.clickBulkDispatch();
        inspectionsPage.verifyToastMessage("One or more inspections selected are already dispatched.");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1980025"})
    @Test(priority = 1, description = "[Centralized INS] Advance Filters - Search for Inspection using Scheduled From/To")
    public void Ins_1980025() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1980025");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        inspectionsPage.clickFilterButton();
        inspectionsPage.EnterScheduledDt();
        explicitWait(5);
        inspectionsPage.clickInsNumber();

        explicitWait(2);
        List<LocalDate> rows = inspectionsPage.convertToDates(inspectionsPage.schdDate);
        rows = inspectionsPage.convertToDates(inspectionsPage.schdDate);
        inspectionsPage.DateVerifier(rows,20);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1980026"})
    @Test(priority = 1, description = "[Centralized INS] Advance Filters - Search for Inspection using Checklist Type")
    public void Ins_1980026() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1980026");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        inspectionsPage.clickFilterButton();
        inspectionsPage.clickCheckList("Inspection");
        inspectionsPage.ClickApply();
        explicitWait(5);
        inspectionsPage.clickInsNumber();


        inspectionsPage.ValidateContainsData("Verify the CheckList Type", inspectionsPage.chkLstTypeTxt.getText(), "Inspection");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickOnInsCompletedTab();

        inspectionsPage.clickFilterButton();
        inspectionsPage.clickCheckList("Inspection");
        inspectionsPage.ClickApply();
        explicitWait(5);
        inspectionsPage.clickInsNumber();


        inspectionsPage.ValidateContainsData("Verify the CheckList Type", inspectionsPage.chkLstTypeTxt.getText(), "Inspection");

    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1985571"})
    @Test(priority = 1, description = "[Centralized INS] Bulk Cancel Inspection - Inspection events - Cancel all occurences")
    public void Ins_1985571() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1985571");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);

        inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Standard", "HVAC Inspection", "Exercise area", "Maint tech 2", techSmith, "Monthly");
        explicitWait(4);
        String insNumber1 = inspectionsPage.getInspectionNumber();
        //inspectionsPage.colorValidation("Dispatched");
       /* inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.sleep();*/
        inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Standard", "HVAC Inspection", "Exercise area", "Maint tech 2", techSmith, "Monthly");
        explicitWait(4);
        String insNumber = inspectionsPage.getInspectionNumber();
        //inspectionsPage.colorValidation("Dispatched");
      /*  inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);*/
        inspectionsPage.sleep();


        inspectionsPage.selectCheckbox(insNumber);
        inspectionsPage.selectCheckbox(insNumber1);
        inspectionsPage.clickBulkCancel();
        inspectionsPage.clickBulkCancelAllOccureneceInspection();

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
      String  insNumber2 = insNumber.substring(0, insNumber.length() - 1) + "2";
        inspectionsPage.InspectionValue(insNumber2);
        inspectionsPage.verifyNoRecord();

        inspectionsPage.selectSearchType("Inspection Number");
      String  insNumber3 = insNumber1.substring(0, insNumber1.length() - 1) + "2";
        inspectionsPage.InspectionValue(insNumber3);
        inspectionsPage.verifyNoRecord();

        inspectionsPage.click(inspectionsPage.dispatchCompletedTab, "");
        explicitWait(2);

        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyStatusInCompletedTab("Canceled", 6);

        inspectionsPage.clickFilterButton();
        inspectionsPage.selectOption("Canceled");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.verifyStatusInCompletedTab("Canceled", 6);


    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1980033"})
    @Test(priority = 1, description = "[Centralized INS] Advance Filters - Search for Inspection using Only show inspection with photos")
    public void Ins_1980033() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1980033");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        inspectionsPage.clickFilterButton();
        inspectionsPage.jsClick(inspectionsPage.photosTxt,"");
        inspectionsPage.click(inspectionsPage.asideSubmitButton,"");
        explicitWait(5);
        inspectionsPage.waitForLoaderDotsToDisappear();

        inspectionsPage.verifyPhotos("check-mark-success",10);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1980021"})
    @Test(priority = 1, description = "[Centralized INS] Filter the Inspection > Active tab to Assigned To Me")
    public void Ins_1980021() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1980021");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectDropDown(inspectionsPage.filter,inspectionsPage.filterOptions,"Assigned To Me");
        explicitWait(3);


        inspectionsPage.validateDynamicTable("7", "David Johnson");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2440759"})
    @Test(priority = 1, description = "[Centralized Facilities] Filter by Work group and technician in Open Tasks widget for open Inspections")
    public void Ins_2440759() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2440759");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        explicitWait(4);
        topMenu.selectAllProperties();
        topMenu.click(topMenu.okBtn,"");
        explicitWait(8);
        topMenu.waitForLoaderDotsToDisappear();
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        inspectionsPage.createCentralInspection("Adams Stations (MN)", "Unit Inspection", "Inspection", chkName, "1", "-", "Monthly","dispatch");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        explicitWait(4);
        inspectionsPage.InspectionValue(insNumber);
        leftMenu.clickOnCentralizedFacilities();
        explicitWait(4);
        CentralizedFacilitiesPage centralizedFacilitiesPage = getPageFactory().getPageObject(CentralizedFacilitiesPage.class);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.assignedToButton,"");
        explicitWait(2);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.selectAllChb,"");
        centralizedFacilitiesPage.sendKeys(centralizedFacilitiesPage.assignedToSearch,"Any Technician","" );
        explicitWait(2);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.selectChb,"");
        centralizedFacilitiesPage.assignedToSearch.clear();

        centralizedFacilitiesPage.sendKeys(centralizedFacilitiesPage.assignedToSearch,"David Johnson",""   );
        explicitWait(2);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.selectChb,"");
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.assignedToButton,"");
        //centralizedFacilitiesPage.click(centralizedFacilitiesPage.assignedToButton,"");
        explicitWait(5);
        String insValue =centralizedFacilitiesPage.insLnk.getText();
        System.out.println("OPEN INS's"+insValue);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.insLnk,"");
        explicitWait(5);
        String count = inspectionsPage.countInInspectionActiveTab();

       inspectionsPage.isInspectionNumberPresent(insNumber);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2445494"})
    @Test(priority = 1, description = "[Centralized Facilities] Filter the Open Tasks Widget by 'Property' for inspections")
    public void Ins_2445494() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2445494");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        explicitWait(4);
        List<WebElement> list2 = topMenu.centralPropertiesList;

        List<String> texts = new ArrayList<>();

        for (WebElement element : topMenu.centralPropertiesList) {
            texts.add(element.getText());
        }
        System.out.println(texts);

        System.out.println(list2);
        topMenu.selectAllProperties();
        topMenu.click(topMenu.okBtn,"");
        explicitWait(8);
        topMenu.waitForLoaderDotsToDisappear();
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        CentralizedFacilitiesPage centralizedFacilitiesPage = getPageFactory().getPageObject(CentralizedFacilitiesPage.class);


        explicitWait(10);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.propertyDropdown,"");
        explicitWait(5);
        List<WebElement> list1 = centralizedFacilitiesPage.PropertiesList;


        List<String> texts1 = new ArrayList<>();

        for (WebElement element : list1) {
            texts1.add(element.getText());
        }
        System.out.println("List1"+texts1);
        texts1=texts1.subList(1, texts1.size());
         boolean result = texts.equals(texts1);
        System.out.println(result);
        System.out.println(texts1);
        leftMenu.clickOnCentralizedFacilities();

        centralizedFacilitiesPage.click(centralizedFacilitiesPage.propertyDropdown,"");
        explicitWait(2);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.propertyAllChb,"");
        centralizedFacilitiesPage.sendKeys(centralizedFacilitiesPage.propertySearch,"Akers Lake","" );
        explicitWait(2);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.selectPropertyChb,"");
        explicitWait(8);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.dayDropdown,"");
        explicitWait(10);

        centralizedFacilitiesPage.verifyElementNotPresent(centralizedFacilitiesPage.insLnk,"");

        leftMenu.clickOnCentralizedFacilities();
        explicitWait(3);
        String insValue =centralizedFacilitiesPage.insLnk.getText();
        System.out.println("OPEN INS's"+insValue);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.insLnk,"");

        explicitWait(10);
        String count = inspectionsPage.countInInspectionActiveTab();
        ValidateData("Verify the Open inspection count",count, insValue);
      }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"972903"})
    @Test(priority = 2, description = "[Custom Type template] Create multiple Asset inspections with additional notes")
    public void Ins_972903() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("972903");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cooper Station");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createAssetInspection("","Asset Inspection", "Custom", "Asset Inspection", "", "", "Once", "Doors and locks", "Select All", "schedule");
        explicitWait(4);
        String insNumber1 = inspectionsPage.getInspectionNumber();
        explicitWait(2);
        String insNumber2 = inspectionsPage.getInspectionNumber2();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.clickInsNumber();
        inspectionsPage.validateGeneralNotes("Automation TC");
        inspectionsPage.clickOnViewAllLink();
        inspectionsPage.verifyCommentInInsNotesHistory("Automation TC");
        inspectionsPage.validateCreateInsActivityTab();
        explicitWait(5);
        inspectionsPage.backNavigation();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber2);
        inspectionsPage.clickInsNumber();
        inspectionsPage.validateGeneralNotes("Automation TC");
        inspectionsPage.clickOnViewAllLink();
        inspectionsPage.verifyCommentInInsNotesHistory("Automation TC");
        inspectionsPage.validateCreateInsActivityTab();
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"972904"})
    @Test(priority = 2, description = "[Standard Type template] Create multiple Common Area inspections with additional notes")
    public void Ins_972904() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("972904");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cooper Station");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createAssetInspection("","Asset Inspection", "Custom", "Asset Inspection", "", "", "Once", "Doors and locks", "Select All", "schedule");
        explicitWait(4);
        String insNumber1 = inspectionsPage.getInspectionNumber();
        explicitWait(2);
        String insNumber2 = inspectionsPage.getInspectionNumber2();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.clickInsNumber();
        inspectionsPage.validateGeneralNotes("Automation TC");
        inspectionsPage.clickOnViewAllLink();
        inspectionsPage.verifyCommentInInsNotesHistory("Automation TC");
        inspectionsPage.validateCreateInsActivityTab();
        explicitWait(5);
        inspectionsPage.backNavigation();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber2);
        inspectionsPage.clickInsNumber();
        inspectionsPage.validateGeneralNotes("Automation TC");
        inspectionsPage.clickOnViewAllLink();
        inspectionsPage.verifyCommentInInsNotesHistory("Automation TC");
        inspectionsPage.validateCreateInsActivityTab();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"791950","831137"})
    @Test(priority = 1, description = "[Bldg ON] Create a non-recurring Unit type inspection for an Occupied unit -  Inspection checklist Type ")
    public void Ins_Prod_791950() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("791950");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();


        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyMRB);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.clickInspectionButton();
        inspectionsPage.selectInspectionType("Unit Inspection");
        inspectionsPage.selectCheckListType("Inspection");
        String[] insData=inspectionsPage.enterInspectionData();
        inspectionsPage.selectFrequency("Once");
        inspectionsPage.createInspection();
        inspectionsPage.isSelectAssetsDisplayed();
        String insNumber = inspectionsPage.readInspectionNumber();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.clickActivityTab_prod("Scheduled");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.dispatchInspection("Dispatch Inspection");
        inspectionsPage.selectWorkGroupTech();
        inspectionsPage.submitWorkGroupTech(insNumber);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"791954"})
    @Test(priority = 1, description = "Create a recurring Common area type inspection - Standard checklist type - Repeat on a specific date Monthly ")
    public void Ins_Prod_791954() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("791954");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();


        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyMRB);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.clickInspectionButton();
        inspectionsPage.selectInspectionType("Common Area Inspection");
        inspectionsPage.selectCheckListType("Standard");
        String chkName=inspectionsPage.SelectCheckList();
        String area=inspectionsPage.SelectCommonArea(2);
         inspectionsPage.selectFrequency("Monthly");
         inspectionsPage.RecurringInspection(prodDtFormat);
         explicitWait(2);
        inspectionsPage.jsClick(inspectionsPage.newInspectionSubmitButton,"");
        explicitWait(5);
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(10);
        String insNumber = inspectionsPage.readInspectionNumber();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.clickActivityTab_prod("Dispatched");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"972953"})
    @Test(priority = 2, description = "[Apartment Type template] Create multiple apartment inspections with additional notes")
    public void Ins_972953() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("972953");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        List<String> buildings = Arrays.asList("101","103","104");
        inspectionsPage.createApartmentInspectionWithMultipleBuildings("Apartment Inspection", "Standard", "HVAC Inspection", buildings, "Once", "");
        inspectionsPage.clickToast();
        explicitWait(5);
        String no = inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        explicitWait(5);
        List<String> inspectionNumbers = inspectionsPage.getNextInspectionNumbers(no, buildings.size());
        explicitWait(2);
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(inspectionNumbers.get(0));
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.validateGeneralNotes("Automation TC");
        inspectionsPage.clickOnViewAllLink();
        inspectionsPage.verifyCommentInInsNotesHistory("Automation TC");
        inspectionsPage.validateCreateInsActivityTab();
        explicitWait(5);
        inspectionsPage.backNavigation();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(inspectionNumbers.get(1));
        inspectionsPage.clickInsNumber();
        inspectionsPage.validateGeneralNotes("Automation TC");
        inspectionsPage.clickOnViewAllLink();
        inspectionsPage.verifyCommentInInsNotesHistory("Automation TC");
        inspectionsPage.validateCreateInsActivityTab();
        inspectionsPage.backNavigation();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(inspectionNumbers.get(2));
        inspectionsPage.clickInsNumber();
        inspectionsPage.validateGeneralNotes("Automation TC");
        inspectionsPage.clickOnViewAllLink();
        inspectionsPage.verifyCommentInInsNotesHistory("Automation TC");
        inspectionsPage.validateCreateInsActivityTab();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1446725"})
    @Test(priority = 1, description = "Create Asset Inspection assigned to Standard type Inspection Checklist - Bldg&Unit or Unit")
    public void Ins_Prod_1446725() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1446725");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyMRB);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String[] assetNumber1 = assetPage.createSingleUnitAsset_Prod("Single unit", "1", "105", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.searchValue(assetNumber1[0]);


        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.clickInspectionButton();
        inspectionsPage.selectInspectionType("Asset Inspection");
        inspectionsPage.selectCheckListType("Custom");
        String[] insData=inspectionsPage.selectInspectionData();
        String[] insTech=inspectionsPage.AssignTechWgp();
        inspectionsPage.selectFrequency("Once");
        inspectionsPage.selectAsset(assetNumber1[0]+"-"+ assetNumber1[4]);
        inspectionsPage.createInspection();
        explicitWait(10);
        String insNumber = inspectionsPage.readInspectionNumber();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(3);
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.verifyAssetInGeneral(assetNumber1[0]);
        inspectionsPage.clickActivityTab_prod("Scheduled");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"806117"})
    @Test(priority = 1, description = "Create a recurring Common area type inspection - Standard checklist type - Repeat on a specific date Monthly ")
    public void Ins_Prod_806117() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("806117");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();


        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyMRB);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.clickInspectionButton();
        inspectionsPage.selectInspectionType("Common Area Inspection");
        inspectionsPage.selectCheckListType("Standard");
        String chkName=inspectionsPage.SelectCheckList();
        String area=inspectionsPage.SelectCommonArea(2);
        inspectionsPage.selectFrequency("Once");
       // inspectionsPage.RecurringInspection(prodDtFormat);
        explicitWait(2);
        inspectionsPage.createInspection();
        explicitWait(5);
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(10);
        String insNumber = inspectionsPage.readInspectionNumber();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.clickActivityTab_prod("Dispatched");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(2);
        inspectionsPage.cancelInspection("Cancel Inspection",insNumber, "Y", "NA");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2327081"})
    @Test(priority = 1, description = "Inspection New SR - Create SR from Inspection assigned to an Occupied Unit - Standard type - Checklist item/subtask")
    public void Ins_2327081() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063622");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createInspectionWOTech("Unit Inspection", "Standard", "HVAC Inspection", "1", name1, "Once");
        inspectionsPage.selectSearchType("Inspection Number");
        String insNumber = inspectionsPage.readInspectionNumber();
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.DispatchChecklist("Scheduled", "Dispatch Inspection", "Maint tech 2", techSmith);
        String srNumber = inspectionsPage.AddServiceNumber("Standard", "New Service Request", "Unit", "5");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        serviceRequestsPage.selectUnitNumber("Request Number", srNumber);

        //Click on 'Request Number'
        serviceRequestsPage.clickUnit();

        serviceRequestsPage.getRowColNumber("Created", "In progress", "Service request is a deferred item");
        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, "");

        explicitWait(5);
        serviceRequestsPage.verifyTextGeneral("Deferred item", "Yes");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"810926"})
    @Test(priority = 1, description = "Complete a non-recurring Unit Inspection type assigned to an occupied Unit")
    public void Ins_Prod_810926() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("810926");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyMRB);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.clickInspectionButton();
        inspectionsPage.selectInspectionType("Unit Inspection");
        inspectionsPage.selectCheckListType("Inspection");
        String[] insData=inspectionsPage.enterInspectionData();
       //String[] insTech=inspectionsPage.AssignTechWgp();
        inspectionsPage.selectFrequency("Once");
        inspectionsPage.createInspection();
        inspectionsPage.isSelectAssetsDisplayed();
        String insNumber = inspectionsPage.readInspectionNumber();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.clickOnInsTimeWorkedTab();
        inspectionsPage.clickOnAddTime();
        String[] insTech=inspectionsPage.AssignTechWgp_Prod();
        inspectionsPage.addTimeWork(prodGroup, insTech[0]);
        explicitWait(2);
        inspectionsPage.addTechnician(insTech[1]);
        inspectionsPage.addNotes("Test Note");
        inspectionsPage.actualTimeWorked("1", "30");
        inspectionsPage.submitTimeWorked();
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.Wait();
        inspectionsPage.clickOnCheckList_Prod("Scheduled", "Dispatch Inspection", insTech[0],insTech[1]);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063439"})
    @Test(priority = 1, description = "[Custom Type template] Create multiple Unit inspections - Units are in the same building")
    public void Ins_Prod_1063439() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063439");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyMRB);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        String count = inspectionsPage.countInInspectionActiveTab();
        explicitWait(5);
        int x = Integer.parseInt(count);
        x = x + 3;
        inspectionsPage.clickInspectionButton();
        inspectionsPage.selectInspectionType("Unit Inspection");
        inspectionsPage.selectCheckListType("Custom");
        String[] insData=inspectionsPage.enterInspectionData_Prod();
        String[] insTech=inspectionsPage.AssignTechWgp();
        inspectionsPage.selectFrequency("Once");
        inspectionsPage.sendKeys(inspectionsPage.notesTxt, "Auto", "");
        inspectionsPage.createInspection();
        inspectionsPage.isSelectAssetsDisplayed();
        //String insNumber = inspectionsPage.readInspectionNumber();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
       // inspectionsPage.createInspectionWithUnits("Unit Inspection", "Custom", chkName, "1", name2, "103", "105", "Once");
        explicitWait(5);
        String count1 = inspectionsPage.countInInspectionActiveTab();
        System.out.println(count1);

        if (Integer.parseInt(count1) > Integer.parseInt(count) && Integer.parseInt(count1) == x) {

            ValidateData("Verify that inspections are created as expected", "true", "true");
        } else {
            ValidateData("Verify that inspections are created as expected", "true", "false");

        }

        String x1 = inspectionsPage.inspectionNos.get(0).getText();
        String y = inspectionsPage.inspectionNos.get(1).getText();
        String z = inspectionsPage.inspectionNos.get(2).getText();
        System.out.println(x1);
        System.out.println(y);
        System.out.println(z);

        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(x1);
        explicitWait(3);

        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(x1);
        explicitWait(5);
        inspectionsPage.VerifyGridDataProp_Prod(insTech[1], "Once");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(y);
        inspectionsPage.VerifyGridDataProp_Prod(insTech[1], "Once");

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(z);
        inspectionsPage.VerifyGridDataProp_Prod(insTech[1], "Once");

    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063464"})
    @Test(priority = 1, description = "[Inspection Type template] Create multiple Unit inspections with additional notes - Units are in the DIFFERENT building")
    public void Ins_Prod_1063464() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063464");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyMRB);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        String count = inspectionsPage.countInInspectionActiveTab();
        explicitWait(5);
        int x = Integer.parseInt(count);
        x = x + 3;
        inspectionsPage.clickInspectionButton();
        inspectionsPage.selectInspectionType("Unit Inspection");
        inspectionsPage.selectCheckListType("Inspection");
        String[] insData=inspectionsPage.enterInspectionData_DiffProd();
        String[] insTech=inspectionsPage.AssignTechWgp();
        inspectionsPage.selectFrequency("Once");
        inspectionsPage.sendKeys(inspectionsPage.notesTxt, "Auto", "");
        inspectionsPage.createInspection();
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(5);
        //String insNumber = inspectionsPage.readInspectionNumber();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        // inspectionsPage.createInspectionWithUnits("Unit Inspection", "Custom", chkName, "1", name2, "103", "105", "Once");
        explicitWait(5);
        String count1 = inspectionsPage.countInInspectionActiveTab();
        System.out.println(count1);

        if (Integer.parseInt(count1) > Integer.parseInt(count) && Integer.parseInt(count1) == x) {

            ValidateData("Verify that inspections are created as expected", "true", "true");
        } else {
            ValidateData("Verify that inspections are created as expected", "true", "false");

        }

        String x1 = inspectionsPage.inspectionNos.get(0).getText();
        String y = inspectionsPage.inspectionNos.get(1).getText();
        String z = inspectionsPage.inspectionNos.get(2).getText();
        System.out.println(x1);
        System.out.println(y);
        System.out.println(z);

        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(x1);
        explicitWait(3);

        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(x1);
        explicitWait(5);
        inspectionsPage.VerifyGridDataProp_Prod(insTech[1], "Once");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(y);
        inspectionsPage.VerifyGridDataProp_Prod(insTech[1], "Once");

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(z);
        inspectionsPage.VerifyGridDataProp_Prod(insTech[1], "Once");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1102988"})
    @Test(priority = 1, description = "Cancel recurring inspections from Bulk Cancel using \"Cancel this event only\"")
    public void Ins_Prod_1102988() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1102988");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
       // loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyMRB);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        String insNumber = "000";
        String insNumber1 = "000";
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
       // inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Standard", "HVAC Inspection", "Building 1", "Maint tech 2", techSmith, "Monthly");

        inspectionsPage.clickInspectionButton();
        inspectionsPage.selectInspectionType("Common Area Inspection");
        inspectionsPage.selectCheckListType("Standard");
        String chkName=inspectionsPage.SelectCheckList();
        String area=inspectionsPage.SelectCommonArea(2);
        inspectionsPage.selectFrequency("Monthly");
        inspectionsPage.RecurringInspection(prodDtFormat);
        explicitWait(2);
        inspectionsPage.jsClick(inspectionsPage.newInspectionSubmitButton,"");
        explicitWait(5);
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(4);
        inspectionsPage.selectSearchType("Inspection Number");
        insNumber = inspectionsPage.readInspectionNumber();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        //inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Standard", "HVAC Inspection", "Building 1", "Maint tech 2", techSmith, "Monthly");
        inspectionsPage.clickInspectionButton();
        inspectionsPage.selectInspectionType("Common Area Inspection");
        inspectionsPage.selectCheckListType("Standard");
          chkName=inspectionsPage.SelectCheckList();
          area=inspectionsPage.SelectCommonArea(2);
        inspectionsPage.selectFrequency("Monthly");
        inspectionsPage.RecurringInspection(prodDtFormat);
        explicitWait(2);
        inspectionsPage.jsClick(inspectionsPage.newInspectionSubmitButton,"");
        explicitWait(5);
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(4);
        inspectionsPage.selectSearchType("Inspection Number");
        insNumber1 = inspectionsPage.readInspectionNumber();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectCheckbox(insNumber);
        inspectionsPage.selectCheckbox(insNumber1);
        inspectionsPage.clickBulkCancel();
        inspectionsPage.clickBulkCancelInspection();
        inspectionsPage.sleep();
        inspectionsPage.sleep();
        inspectionsPage.selectCheckbox(insNumber.substring(0, insNumber.length() - 1) + "2");
        inspectionsPage.selectCheckbox(insNumber1.substring(0, insNumber1.length() - 1) + "2");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1992738"})
    @Test(priority = 1, description = "[Centralized INS] Create Unit Inspection - Standard type Inspection event")
    public void Ins_Prod_1992738() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1992738");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");

        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(propertyProdDD);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickInspectionButton();
        inspectionsPage.selectDropDown(inspectionsPage.propertyDropDown, inspectionsPage.propertyDropDownOptions, propertyProdDD.trim());
        inspectionsPage.selectInspectionType("Unit Inspection");
        inspectionsPage.selectCheckListType("Standard");
        String[] insData=inspectionsPage.enterInspectionData();
        String[] insTech=inspectionsPage.AssignTechWgp();
        inspectionsPage.selectFrequency("Once");
        inspectionsPage.selectPriorityType("4 - Medium");
        inspectionsPage.sendKeys(inspectionsPage.notesTxt, "Auto", "");
        inspectionsPage.createInspection();
        inspectionsPage.isSelectAssetsDisplayed();
        //inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Standard", "HVAC Inspection", "1", " ", "Once","dispatch");
        explicitWait(3);
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.VerifyInsDetailsData("Frequency", "Once");
        inspectionsPage.VerifyInsDetailsData("Inspection type", "Unit");
        inspectionsPage.VerifyInsDetailsData("Checklist type", "Standard");
        inspectionsPage.VerifyInsDetailsData("Status", "Dispatched");
        inspectionsPage.VerifyInsDetailsData("Property", propertyProdDD.trim());
        inspectionsPage.clickActivityTab_Prod("Dispatched");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063651", "1965492"})
    @Test(priority = 1, description = "Complete Inspection assigned to Unit - Standard type - Frequency - Once")
    public void Ins_Prod_1063651() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063651");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyMRB);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickInspectionButton();
       // inspectionsPage.selectDropDown(inspectionsPage.propertyDropDown, inspectionsPage.propertyDropDownOptions, propertyProdDD.trim());
        inspectionsPage.selectInspectionType("Unit Inspection");
        inspectionsPage.selectCheckListType("Standard");
        String[] insData=inspectionsPage.enterInspectionData();
       // String[] insTech=inspectionsPage.AssignTechWgp();
        inspectionsPage.selectFrequency("Once");
        inspectionsPage.sendKeys(inspectionsPage.notesTxt, "Auto", "");
        inspectionsPage.createInspection();
        inspectionsPage.isSelectAssetsDisplayed();

        //inspectionsPage.createInspectionWOTech("Unit Inspection", "Standard", "HVAC Inspection", "1", "103", "Once");
        inspectionsPage.selectSearchType("Inspection Number");
        String insNumber = inspectionsPage.readInspectionNumber();
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.clickOnInsTimeWorkedTab();
        inspectionsPage.clickOnAddTime();
        String[] insTech=inspectionsPage.AssignTechWgp_Prod();
        inspectionsPage.addTimeWork(prodGroup, insTech[0]);
        explicitWait(2);
        inspectionsPage.addTechnician(insTech[1]);
        inspectionsPage.addNotes("Test Note");
        inspectionsPage.actualTimeWorked("1", "30");
        inspectionsPage.submitTimeWorked();

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnCheckList_Prod("Scheduled", "Dispatch Inspection", insTech[0], insTech[1]);
        explicitWait(3);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(3);
        inspectionsPage.VerifyReOpenInspection("Re-open Inspection");
        inspectionsPage.VerifyReopenInspectionFields(insNumber, insData[1]+"-"+insData[2], insData[0]);
        inspectionsPage.click(inspectionsPage.reopenCancelBtn, "Clicked on Cancel Button in Reopen Section");
        inspectionsPage.VerifyReOpenInspection("Re-open Inspection");
        inspectionsPage.VerifyReopenInspectionFields(insNumber, insData[1]+"-"+insData[2], insData[0]);
        inspectionsPage.click(inspectionsPage.reopenSubmitBtn, "Clicked on Submit Button in Reopen Section");
        inspectionsPage.verifyToastMessage("Inspection Re-opened!");

        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyStatus("Dispatched", insTech[1]);
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.VerifyOverFlowsAfterReOpenInspection();
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1985571"})
    @Test(priority = 1, description = "[Centralized INS] Bulk Cancel Inspection - Inspection events - Cancel all occurences")
    public void Ins_Prod_1985571() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1985571");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(propertyProdDD);
        explicitWait(4);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);

        inspectionsPage.clickInspectionButton();
        inspectionsPage.selectDropDown(inspectionsPage.propertyDropDown, inspectionsPage.propertyDropDownOptions, propertyProdDD.trim());
        inspectionsPage.selectInspectionType("Common Area Inspection");
        inspectionsPage.selectCheckListType("Standard");
        String chkName=inspectionsPage.SelectCheckList();
        String area=inspectionsPage.SelectCommonArea(2);
        inspectionsPage.selectPriorityType("4 - Medium");
        inspectionsPage.selectFrequency("Monthly");
        inspectionsPage.RecurringInspection(prodDtFormat);
        explicitWait(2);
        inspectionsPage.jsClick(inspectionsPage.newInspectionSubmitButton, "");
        explicitWait(5);
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(10);
        String insNumber1 = inspectionsPage.readInspectionNumber();
        inspectionsPage.refresh();
        explicitWait(3);

        /*inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Standard", "HVAC Inspection", "Exercise area", "Maint tech 2", techSmith, "Monthly");
        explicitWait(4);
        String insNumber1 = inspectionsPage.getInspectionNumber();*/
        //inspectionsPage.colorValidation("Dispatched");
       /* inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.sleep();*/
        /*inspectionsPage.createICommonAreaInspection("Common Area Inspection", "Standard", "HVAC Inspection", "Exercise area", "Maint tech 2", techSmith, "Monthly");
        explicitWait(4);
        String insNumber = inspectionsPage.getInspectionNumber();
        //inspectionsPage.colorValidation("Dispatched");
      *//*  inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);*//*
        inspectionsPage.sleep();*/

        inspectionsPage.clickInspectionButton();
        inspectionsPage.selectDropDown(inspectionsPage.propertyDropDown, inspectionsPage.propertyDropDownOptions, propertyProdDD.trim());
        inspectionsPage.selectInspectionType("Common Area Inspection");
        inspectionsPage.selectCheckListType("Standard");
          chkName=inspectionsPage.SelectCheckList();
          area=inspectionsPage.SelectCommonArea(2);
        inspectionsPage.selectPriorityType("4 - Medium");
        inspectionsPage.selectFrequency("Monthly");
        inspectionsPage.RecurringInspection(prodDtFormat);
        explicitWait(2);
        inspectionsPage.jsClick(inspectionsPage.newInspectionSubmitButton, "");
        explicitWait(5);
        inspectionsPage.isSelectAssetsDisplayed();
        explicitWait(10);
        String insNumber = inspectionsPage.readInspectionNumber();

        inspectionsPage.refresh();
        explicitWait(3);
        inspectionsPage.selectCheckbox(insNumber);
        inspectionsPage.selectCheckbox(insNumber1);
        inspectionsPage.clickBulkCancel();
        inspectionsPage.clickBulkCancelAllOccureneceInspection();

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        String  insNumber2 = insNumber.substring(0, insNumber.length() - 1) + "2";
        inspectionsPage.InspectionValue(insNumber2);
        inspectionsPage.verifyNoRecord();

        inspectionsPage.selectSearchType("Inspection Number");
        String  insNumber3 = insNumber1.substring(0, insNumber1.length() - 1) + "2";
        inspectionsPage.InspectionValue(insNumber3);
        inspectionsPage.verifyNoRecord();

        inspectionsPage.click(inspectionsPage.dispatchCompletedTab, "");
        explicitWait(2);

        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyStatusInCompletedTab("Canceled", 6);

        inspectionsPage.clickFilterButton();
        inspectionsPage.selectOption("Canceled");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber1);
        inspectionsPage.verifyStatusInCompletedTab("Canceled", 6);


    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2155656", "2155659", "2155657"})
    @Test(priority = 1, description = "[Multiple Properties] Add Bill back on a checklist item")
    public void Ins_Prod_2155656() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2155656");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(propertyProdDD);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);

        inspectionsPage.clickInspectionButton();
         inspectionsPage.selectDropDown(inspectionsPage.propertyDropDown, inspectionsPage.propertyDropDownOptions, propertyProdDD.trim());
        inspectionsPage.selectInspectionType("Unit Inspection");
        inspectionsPage.selectCheckListType("Inspection");
        String checkListName=inspectionsPage.selectFirstDropDownValue(inspectionsPage.checkListNameDropDown, inspectionsPage.checkListNameDropDownValues, inspectionsPage.checkListNameDropDownValues.get(0).getText(),0);

        inspectionsPage.returnUnit("occupiedUnit");
        String[] infoList = inspectionsPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        String name = infoList[1].split("-", 2)[1].trim();
        inspectionsPage.selectPriorityType("4 - Medium");
        inspectionsPage.selectFrequency("Once");
        inspectionsPage.sendKeys(inspectionsPage.notesTxt, "Auto", "");
        inspectionsPage.createInspection();
        inspectionsPage.isSelectAssetsDisplayed();

      //  inspectionsPage.createInspectionMultiPropWOTech(propertyName, "Unit Inspection", "Inspection", "Inspection Temp", "2", "206 - Sarah Davis", "Monthly");
        explicitWait(4);

        String insNumber = inspectionsPage.readInspectionNumber();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.clickOnInsTimeWorkedTab();
        inspectionsPage.clickOnAddTime();
        String[] insTech=inspectionsPage.AssignTechWgp_Prod_Bill();
        inspectionsPage.addTimeWork(group, insTech[0]);
        explicitWait(2);
        inspectionsPage.addTechnician(insTech[1]);
        inspectionsPage.addNotes("Test Note");
        inspectionsPage.actualTimeWorked("1", "30");
        inspectionsPage.submitTimeWorked();
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.Wait();
      //  inspectionsPage.clickOnCheckList_Prod("Scheduled", "Dispatch Inspection", insTech[0],insTech[1]);

        insNumber = inspectionsPage.clickCheckListName_Prod("Scheduled", "Dispatch Inspection", insTech[0],insTech[1]);
        inspectionsPage.addBillBack("Bill Back", "Cleaned clothes dryer area", "DAMAGES", name);

        inspectionsPage.clickComments();
        inspectionsPage.ClickCompleteCheckList();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyCompletedInsDisplayed(insNumber);
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2442217","2442487","2317997","2319069"})
    @Test(priority = 1, description = "Validate photos of inspections in Inspection checklist page at site, Facilities central level & landing pages")
    public void Ins_2442217() throws InterruptedException, ParseException {

        AtuReports.setTestCaseId("2442217");
        System.out.println("********************* TC: 2442217 Starts *****************");

        //Creating an Inspection via DB Script & retrieving insID, ChecklistItem Name, 'inseciID' values upon DB execution & Uploading photos for the created Inspection by passing the 'inseciID'.
        Map<String, String> insValues = createINS(serverDetails1);
        System.out.println(insValues.get("insID"));
        uploadPhotoInINS(serverDetails1, insValues.get("inseciID"), 3,adamsStationPropertyId);

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        CentralizedFacilitiesPage centralFac = getPageFactory().getPageObject(CentralizedFacilitiesPage.class);

        //Logging into Unified platform and switching to new Facilities application
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        //Selecting desired Property from dropdown list
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        // Clicking on inspections section on menu level
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        //Searching for the created inspection
        inspectionsPage.searchInspection("Inspection Number", insValues.get("insID"));
        String fetchedInsNumber = inspectionsPage.getInspectionNumber();

        //Added assertions for validating INS & Photo checkmark.
        ValidateData("Validate inspection number displayed on the inspection grid", insValues.get("insID"), fetchedInsNumber);

        //checking PhotoCheck mark is visible on grid row level
        boolean iconDisplayedStatus = inspectionsPage.photoCheckMarkIcon.isDisplayed();
        ValidateData("Validate photoCheckMark icon is displayed on the inspection grid row level", "True", String.valueOf(iconDisplayedStatus));

        //Clicking on the checklistName on the grid level
        inspectionsPage.clickOnChecklistName();
        //Getting the pagination label number of the image from view photos pop-up overlay screen through checklist items page.
        Map<String,String> val = inspectionsPage.insPhotos(2, insValues.get("checkListItemName"));

        //validating on which page the picture appears
        ValidateData("Check whether opened image is on exact page or not","3", val.get("paginationNumber"));

        //closing photos pop-up overlay
        inspectionsPage.btnPhotosOverlayClose.click();
        inspectionsPage.asidePanelCancel();

        System.out.println("********************* TC: 2317997 Starts *****************");

        // Clicking on inspections section on menu level
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        //Searching for the created inspection
        inspectionsPage.searchInspection("Inspection Number", insValues.get("insID"));
        explicitWait(5);
        String fetchedInsNumber3 = inspectionsPage.getInspectionNumber();
        ValidateData("Validate inspection number displayed on the inspection grid", insValues.get("insID"), fetchedInsNumber3);

        //checking PhotoCheck mark is visible on grid row level
        boolean iconDisplayedStatus3 = inspectionsPage.photoCheckMarkIcon.isDisplayed();
        ValidateData("Validate photoCheckMark icon is displayed on the inspection grid row level", "True", String.valueOf(iconDisplayedStatus3));

        //clicking on the photoCheckMark icon on INS landing page
        inspectionsPage.jsClick(inspectionsPage.photoCheckMarkIcon, "Clicked on photo check mark icon on inspection landing page");

        Map<String,String> val2 = inspectionsPage.insPhotos(2, "");

        //validating on which page the picture appears
        ValidateData("Check whether opened image is on exact page or not","3", val2.get("paginationNumber"));

        String asidePanelHeader = adamsStationPropertyId+"_".concat(insValues.get("insID"));
        ValidateData("check the aside panel header Name",asidePanelHeader,val2.get("asidePanelHeaderName"));

        //closing photos pop-up overlay
        inspectionsPage.btnPhotosOverlayClose.click();
        inspectionsPage.asidePanelCancel();

        System.out.println("********************* TC: 2442487 Starts *****************");

        // navigating to property selection dropdown and selecting central facilities option
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropAdam);

        // Clicking on inspections section on menu level
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(5);

        //Searching for the created inspection
        inspectionsPage.searchInspection("Inspection Number", insValues.get("insID"));  // insValues.get("insID")
        String fetchedInsNumber1 = inspectionsPage.getInspectionNumber();

        //Added assertions for validating INS & Photo checkmark.
        ValidateData("Validate inspection number displayed on the inspection grid", insValues.get("insID"), fetchedInsNumber1);

        // Assert.assertTrue(inspectionsPage.photoCheckMarkIcon.isDisplayed());
        boolean iconDisplayedStatus1 = inspectionsPage.photoCheckMarkIcon.isDisplayed();
        ValidateData("Validate photoCheckMark icon is displayed on the inspection grid row level", "True", String.valueOf(iconDisplayedStatus1));

        //Clicking on checklist name on the grid level
        centralFac.centralFacChecklist();

        //Getting the pagination label number of the image from view photos pop-up overlay screen through checklist items page.
        Map<String,String> val3 = inspectionsPage.insPhotos(1, insValues.get("checkListItemName"));

        //validating on which page the picture appears
        ValidateData("Check whether opened image is on exact pagination number or not", "2", val3.get("paginationNumber"));

        //closing photos pop-up overlay
        inspectionsPage.btnPhotosOverlayClose.click();
        inspectionsPage.asidePanelCancel();

        System.out.println("********************* TC: 2319069 Starts *****************");
        // Clicking on inspections section on menu level
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        //Searching for the created inspection
        inspectionsPage.searchInspection("Inspection Number", insValues.get("insID"));
        explicitWait(5);
        String fetchedInsNumber4 = inspectionsPage.getInspectionNumber();

        //Added assertions for validating INS & Photo checkmark.
        ValidateData("Validate inspection number displayed on the inspection grid", insValues.get("insID"), fetchedInsNumber4);

        //checking PhotoCheck mark is visible on grid row level
        boolean iconDisplayedStatus4 = inspectionsPage.photoCheckMarkIcon.isDisplayed();
        ValidateData("Validate photoCheckMark icon is displayed on the inspection grid row level", "True", String.valueOf(iconDisplayedStatus4));

        //clicking on the photoCheckMark icon on INS landing page
        inspectionsPage.jsClick(inspectionsPage.photoCheckMarkIcon,"Clicked on photo check mark icon on inspection landing page");

        Map<String,String> val4 = inspectionsPage.insPhotos(2, "");

        //validating on which page the picture appears
        ValidateData("Check whether opened image is on exact page or not","3", val4.get("paginationNumber"));
        String asidePanelHeader3 = adamsStationPropertyId+"_".concat(insValues.get("insID"));
        ValidateData("check the aside panel header Name",asidePanelHeader3,val4.get("asidePanelHeaderName"));

        //closing photos pop-up overlay
        inspectionsPage.btnPhotosOverlayClose.click();
        inspectionsPage.asidePanelCancel();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2248074"})
    @Test(priority = 2, description = "Verify that the feature refreshes every time Inspection is clicked on the left pane")
    public void Ins_2248074() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2248074");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);

        Map<String, Object> data = inspectionsPage.validateInspectionPage();
        System.out.println("Total Title Count: " + data.get("totalTitleCount"));
        System.out.println("inspection count" + data.get("insNumbers"));


        String no = inspectionsPage.getFirstRowFirstColumnText();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(no);
        explicitWait(3);
        String inspectionTitleCount = inspectionsPage.inspectionsText.getText().trim();
        String actualCount = inspectionTitleCount.replaceAll("\\D+", "");
        inspectionsPage.ValidateContainsData(" After searching the "+no+" in the basic search Inspection title count changes and matched with the new count", "1", actualCount);

        leftMenu.clickOnInspectionIcon();
        explicitWait(3);
        data = inspectionsPage.validateInspectionPage();
        List<String> reqIds = inspectionsPage.getAllInsNumbersText();
        boolean equal = reqIds.equals(data.get("insNumbers"));
        inspectionsPage.ValidateContainsData("Inspection lists are exactly equal after refreshing the page", "true", String.valueOf(equal));
        inspectionsPage.clickFilterButton();
        inspectionsPage.selectOption("Dispatched");
        explicitWait(5);
        inspectionTitleCount = inspectionsPage.inspectionsText.getText().trim();
        actualCount = inspectionTitleCount.replaceAll("\\D+", "");
        boolean countsMatch = data.get("totalTitleCount").equals(actualCount);
        inspectionsPage.ValidateContainsData("Title count and actual count should NOT match", "true", String.valueOf(!countsMatch));

        leftMenu.clickOnInspectionIcon();
        explicitWait(3);
        data = inspectionsPage.validateInspectionPage();
        reqIds = inspectionsPage.getAllInsNumbersText();
        equal = reqIds.equals(data.get("insNumbers"));
        inspectionsPage.ValidateContainsData("Inspection lists are exactly equal after refreshing the page", "true", String.valueOf(equal));
        inspectionsPage.validateNextButtonDisabledForSinglePage(inspectionsPage.inspectionTableNxtEntryPagingInput, inspectionsPage.inspectionTableNxtEntryRightArrow);
        explicitWait(3);



        leftMenu.clickOnInspectionIcon();
        explicitWait(3);
        data = inspectionsPage.validateInspectionPage();
        reqIds = inspectionsPage.getAllInsNumbersText();
        equal = reqIds.equals(data.get("insNumbers"));
        inspectionsPage.ValidateContainsData("Inspection lists are exactly equal after refreshing the page", "true", String.valueOf(equal));
        inspectionsPage.clickSortButtonByIndex(1);
        List<String> ascenInsIds = inspectionsPage.getAllInsNumbersText();
        System.out.println("Ascend Inspection numbers " + ascenInsIds);
        boolean notequal = ascenInsIds.equals(reqIds);
        inspectionsPage.ValidateContainsData("Inspection numbers are not equal after changing the sorting order", "true", String.valueOf(!notequal));

        leftMenu.clickOnInspectionIcon();
        explicitWait(3);
        data = inspectionsPage.validateInspectionPage();
        reqIds = inspectionsPage.getAllInsNumbersText();
        equal = reqIds.equals(data.get("insNumbers"));
        inspectionsPage.ValidateContainsData("Inspection lists are exactly equal after refreshing the page", "true", String.valueOf(equal));
        explicitWait(3);
        inspectionsPage.click(inspectionsPage.dispatchCompletedTab, " Compledted Tab ");
        explicitWait(3);
        inspectionsPage.getSelectedTab(inspectionsPage.selectedTab);
        no = inspectionsPage.getFirstRowFirstColumnText();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(no);
        explicitWait(3);
        inspectionTitleCount = inspectionsPage.inspectionsText.getText().trim();
        actualCount = inspectionTitleCount.replaceAll("\\D+", "");
        inspectionsPage.ValidateContainsData("After searching the "+no+" in the basic search Inspection title count changes and matched with the new count", "1", actualCount);
        explicitWait(3);

        leftMenu.clickOnInspectionIcon();
        explicitWait(3);
        data = inspectionsPage.validateInspectionPage();
        reqIds = inspectionsPage.getAllInsNumbersText();
        equal = reqIds.equals(data.get("insNumbers"));
        inspectionsPage.ValidateContainsData("Inspection lists are exactly equal after refreshing the page", "true", String.valueOf(equal));
        explicitWait(3);
        inspectionsPage.click(inspectionsPage.dispatchCompletedTab, " Compledted Tab ");
        explicitWait(3);
        inspectionTitleCount = inspectionsPage.inspectionsText.getText().trim();
        actualCount = inspectionTitleCount.replaceAll("\\D+", "");
        explicitWait(3);
        inspectionsPage.clickFilterButton();
        inspectionsPage.selectOption("Canceled");
        explicitWait(5);
        String dispatchedTitleCount = inspectionsPage.inspectionsText.getText().trim();
        String dispatchedCount = dispatchedTitleCount.replaceAll("\\D+", "");
         countsMatch = dispatchedCount.equals(actualCount);
        inspectionsPage.ValidateContainsData("Title count and actual count should NOT match", "true", String.valueOf(!countsMatch));

        leftMenu.clickOnInspectionIcon();
        explicitWait(3);
        data = inspectionsPage.validateInspectionPage();
        reqIds = inspectionsPage.getAllInsNumbersText();
        equal = reqIds.equals(data.get("insNumbers"));
        inspectionsPage.ValidateContainsData("Inspection lists are exactly equal after refreshing the page", "true", String.valueOf(equal));
        explicitWait(3);
        inspectionsPage.click(inspectionsPage.dispatchCompletedTab, " Compledted Tab ");
        explicitWait(3);
        inspectionsPage.getSelectedTab(inspectionsPage.selectedTab);
        inspectionsPage.validateNextButtonDisabledForSinglePage(inspectionsPage.inspectionTableNxtEntryPagingInput, inspectionsPage.inspectionTableNxtEntryRightArrow);
        explicitWait(3);

        leftMenu.clickOnInspectionIcon();
        explicitWait(3);
        data = inspectionsPage.validateInspectionPage();
        reqIds = inspectionsPage.getAllInsNumbersText();
        equal = reqIds.equals(data.get("insNumbers"));
        inspectionsPage.ValidateContainsData("Inspection lists are exactly equal after refreshing the page", "true", String.valueOf(equal));
        explicitWait(3);
        inspectionsPage.click(inspectionsPage.dispatchCompletedTab, " Compledted Tab ");
        explicitWait(3);
        inspectionsPage.getSelectedTab(inspectionsPage.selectedTab);
        inspectionsPage.clickSortButtonByIndex(1);
        ascenInsIds = inspectionsPage.getAllInsNumbersText();
        System.out.println("Ascend Inspection numbers " + ascenInsIds);
        notequal = ascenInsIds.equals(reqIds);
        inspectionsPage.ValidateContainsData("Inspection numbers are not equal after changing the sorting order", "true", String.valueOf(!notequal));

        leftMenu.clickOnInspectionIcon();
        explicitWait(3);
        data = inspectionsPage.validateInspectionPage();
        reqIds = inspectionsPage.getAllInsNumbersText();
        equal = reqIds.equals(data.get("insNumbers"));
        inspectionsPage.ValidateContainsData("Inspection lists are exactly equal after refreshing the page", "true", String.valueOf(equal));
        explicitWait(3);
        inspectionsPage.click(inspectionsPage.dispatchCompletedTab, " Compledted Tab ");
        explicitWait(3);
        inspectionsPage.getSelectedTab(inspectionsPage.selectedTab);
        inspectionTitleCount = inspectionsPage.inspectionsText.getText().trim();
        actualCount = inspectionTitleCount.replaceAll("\\D+", "");
        explicitWait(3);
        inspectionsPage.validateCompleteStatus("Canceled");
        explicitWait(3);
        String inspectionTotalTitleCount = inspectionsPage.inspectionsText.getText().trim();
        String canceledCount = inspectionTotalTitleCount.replaceAll("\\D+", "");
        countsMatch = canceledCount.equals(actualCount);
        inspectionsPage.ValidateContainsData("Title count and actual count should NOT match", "true", String.valueOf(!countsMatch));

        leftMenu.clickOnInspectionIcon();
        explicitWait(3);
        data = inspectionsPage.validateInspectionPage();
        reqIds = inspectionsPage.getAllInsNumbersText();
        equal = reqIds.equals(data.get("insNumbers"));
        inspectionsPage.ValidateContainsData("Inspection lists are exactly equal after refreshing the page", "true", String.valueOf(equal));
        explicitWait(3);

    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"973949"})
    @Test(priority = 2, description = "[Inspection Type Inspection] Create multiple inspection events assigned to All Units of different buildings")
    public void Ins_973949() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("973949");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameReilly);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(8);
        String count = inspectionsPage.countInInspectionActiveTab();
        int x = Integer.parseInt(count);
        x = x + 2;
        inspectionsPage.createInspectionWithDifferentUnits("Unit Inspection", "Inspection", chkName, "1", "102 - Marena Lozano  ", "2", "202 - Virgina Cook", "3", "1", "Once");
        explicitWait(10);
        String count1 = inspectionsPage.countInInspectionActiveTab();
        if (Integer.parseInt(count1) > Integer.parseInt(count) && Integer.parseInt(count1) == x) {
            ValidateData("Verify that inspections are created as expected", "true", "true");
        } else {
            ValidateData("Verify that inspections are created as expected", "true", "false");
        }
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"973948"})
    @Test(priority = 2, description = "[Custom Type Inspection] Created multiple inspection events assigned to all units of different buildings")
    public void Ins_973948() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("973948");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameReilly);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(8);
        String count = inspectionsPage.countInInspectionActiveTab();
        int x = Integer.parseInt(count);
        x = x + 2;
        inspectionsPage.createInspectionWithDifferentUnits("Unit Inspection", "Standard", "HUD Inspection - Move In", "1", "102 - Marena Lozano  ", "2", "202 - Virgina Cook", "3", "1", "Once");
        explicitWait(10);
        String count1 = inspectionsPage.countInInspectionActiveTab();
        if (Integer.parseInt(count1) > Integer.parseInt(count) && Integer.parseInt(count1) == x) {
            ValidateData("Verify that inspections are created as expected", "true", "true");
        } else {
            ValidateData("Verify that inspections are created as expected", "true", "false");
        }

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"973946"})
    @Test(priority = 2, description = "[Standard Type Inspection] Create multiple inspection events for all units of different buildings")
    public void Ins_973946() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("973946");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameReilly);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(8);
        String count = inspectionsPage.countInInspectionActiveTab();
        int x = Integer.parseInt(count);
        x = x + 2;
        inspectionsPage.createInspectionWithDifferentUnits("Unit Inspection", "Standard", "HUD Inspection - Move In", "1", "102 - Marena Lozano  ", "2", "202 - Virgina Cook", "3", "1", "Once");
        explicitWait(10);
        String count1 = inspectionsPage.countInInspectionActiveTab();
        if (Integer.parseInt(count1) > Integer.parseInt(count) && Integer.parseInt(count1) == x) {
            ValidateData("Verify that inspections are created as expected", "true", "true");
        } else {
            ValidateData("Verify that inspections are created as expected", "true", "false");
        }
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1992745"})
    @Test(priority = 2, description = "[Centralized INS] Create Apartment Inspection - Apartment type Inspection event")
    public void Ins_1992745() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1992745");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        //For priority been disabled
        //inspectionsPage.createApartmentInspection("Shepard Station","Apartment Inspection", "Apartment", "apt", "101", "Once", "schedule");
        inspectionsPage.createCentralApartmentInspection("Shepard Station","Apartment Inspection", "Apartment", "apt", "101", "Once", "schedule","4 - Medium");
        String insNumber = inspectionsPage.getInspectionNumber();
        System.out.println(insNumber);
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Property", "Shepard Station");
        inspectionsPage.VerifyColumnValueInFirstRow("Checklist Name", "apt");
        inspectionsPage.VerifyColumnValueInFirstRow("Frequency", "Once");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1992744"})
    @Test(priority = 2, description = "[Centralized INS] Create Apartment Inspection - Standard type Inspection event")
    public void Ins_1992744() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1992744");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        explicitWait(8);
        topMenu.selectAllPropertiesExcept(propertyNameAdam);
        makeReadyBoardPage.click(topMenu.okBtn,"");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Centralized Facilities");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        //For priority been disabled
        //inspectionsPage.createApartmentInspection("Shepard Station","Apartment Inspection", "Standard", "Pool Inspection", "101", "Once", "schedule");
        inspectionsPage.createCentralApartmentInspection("Shepard Station","Apartment Inspection", "Standard", "Pool Inspection", "101", "Once", "schedule","4 - Medium");
        String insNumber = inspectionsPage.getInspectionNumber();
        System.out.println(insNumber);
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Property","Shepard Station");
        inspectionsPage.VerifyColumnValueInFirstRow("Checklist Name", "Pool Inspection");
        inspectionsPage.VerifyColumnValueInFirstRow("Frequency", "Once");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1992743"})
    @Test(priority = 2, description = "[Centralized INS] Create Apartment Inspection - Inspection type Inspection event")
    public void Ins_1992743() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1992743");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        explicitWait(8);
        topMenu.selectAllPropertiesExcept(propertyNameAdam);
        makeReadyBoardPage.click(topMenu.okBtn,"");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Centralized Facilities");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        //For priority been disabled
        //inspectionsPage.createApartmentInspection("Shepard Station","Apartment Inspection", "Inspection", "Pool Inspection", "101", "Once", "schedule");
        inspectionsPage.createCentralApartmentInspection("Shepard Station","Apartment Inspection", "Inspection", "Pool Inspection", "101", "Once", "schedule","4 - Medium");
        explicitWait(2);
        inspectionsPage. clickToast();
        String insNumber=inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Property","Shepard Station");
        inspectionsPage.VerifyColumnValueInFirstRow("Checklist Name", "Pool Inspection");
        inspectionsPage.VerifyColumnValueInFirstRow("Frequency", "Once");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1992742"})
    @Test(priority = 2, description = "[Centralized INS] Create Apartment Inspection - Custom type Inspection event")
    public void Ins_1992742() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1992742");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        explicitWait(8);
        topMenu.selectAllPropertiesExcept(propertyNameAdam);
        makeReadyBoardPage.click(topMenu.okBtn,"");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Centralized Facilities");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        //For priority been disabled
        //inspectionsPage.createApartmentInspection("Shepard Station","Apartment Inspection", "Custom", "Security Patrol Light Check", "101", "Once", "schedule");
        inspectionsPage.createCentralApartmentInspection("Shepard Station","Apartment Inspection", "Custom", "Security Patrol Light Check", "101", "Once", "schedule","4 - Medium");
        explicitWait(2);
        inspectionsPage. clickToast();
        String insNumber=inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Property","Shepard Station");
        inspectionsPage.VerifyColumnValueInFirstRow("Checklist Name", "Security Patrol Light Check");
        inspectionsPage.VerifyColumnValueInFirstRow("Frequency", "Once");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1992753"})
    @Test(priority = 2, description = "[Centralized INS] Create Multiple Inspection events - Standard Type - assigned to Unit from different Buildings")
    public void Ins_1992753() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1992753");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        explicitWait(8);
        topMenu.selectAllPropertiesExcept(propertyNameAdam);
        makeReadyBoardPage.click(topMenu.okBtn,"");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Centralized Facilities");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralInspectionWithDifferentUnits(propertyNameReilly,"Unit Inspection", "Standard", "HUD Inspection - Move In", "1", "102 - Marena Lozano  ", "2", "202 - Virgina Cook", "3", "1", "Once","4 - Make ready","");
        explicitWait(3);
        inspectionsPage. clickToast();
        String insNumber=inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Property",propertyNameReilly);
        inspectionsPage.VerifyColumnValueInFirstRow("Checklist Name", "HUD Inspection - Move In");
        inspectionsPage.VerifyColumnValueInFirstRow("Frequency", "Once");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1992755"})
    @Test(priority = 2, description = "[Centralized INS] Create Multiple Inspection events - Inspection Type - assigned to Unit from different Buildings")
    public void Ins_1992755() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1992755");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        explicitWait(8);
        topMenu.selectAllPropertiesExcept(propertyNameAdam);
        makeReadyBoardPage.click(topMenu.okBtn,"");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Centralized Facilities");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralInspectionWithDifferentUnits(propertyNameReilly,"Unit Inspection", "Inspection", "INSPECTION CPO", "1", "102 - Marena Lozano  ", "2", "202 - Virgina Cook", "3", "1", "Once","4 - Make ready","");
        explicitWait(2);
        inspectionsPage. clickToast();
        String insNumber=inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Property",propertyNameReilly);
        inspectionsPage.VerifyColumnValueInFirstRow("Checklist Name", "INSPECTION CPO");
        inspectionsPage.VerifyColumnValueInFirstRow("Frequency", "Once");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1992754"})
    @Test(priority = 2, description = "[Centralized INS] Create Multiple Inspection events - Custom Type - assigned to Unit from different Buildings")
    public void Ins_1992754() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1992754");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        explicitWait(8);
        topMenu.selectAllPropertiesExcept(propertyNameAdam);
        makeReadyBoardPage.click(topMenu.okBtn,"");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Centralized Facilities");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralInspectionWithDifferentUnits(propertyName,"Unit Inspection", "Custom","INSPECTION CPO1", "1", "104 - John Redmond", "2", "201 - Edith Wreath", "3", "301", "Once","4 - Medium","");
        explicitWait(2);
        inspectionsPage. clickToast();
        String insNumber=inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Property", propertyName);
        inspectionsPage.VerifyColumnValueInFirstRow("Checklist Name", "INSPECTION CPO1");
        inspectionsPage.VerifyColumnValueInFirstRow("Frequency", "Once");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1992756"})
    @Test(priority = 2, description = "[Centralized INS] Create Inspection event - Inspection Type - with Attached file/s")
    public void Ins_1992756() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1992756");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        explicitWait(8);
        topMenu.selectAllPropertiesExcept(propertyNameAdam);
        makeReadyBoardPage.click(topMenu.okBtn,"");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Centralized Facilities");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralInspectionWithDifferentUnits(propertyNameReilly,"Unit Inspection", "Inspection", "INSPECTION CPO", "1", "102 - Marena Lozano  ", "2", "202 - Virgina Cook", "3", "1", "Once","4 - Make ready","addFile");
        inspectionsPage. clickToast();
        explicitWait(3);
        inspectionsPage.verifyFileInInsDetailPage();
        inspectionsPage.scrollToTopOfPage();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Property", propertyNameReilly);
        inspectionsPage.VerifyColumnValueInFirstRow("Checklist Name", "INSPECTION CPO");
        inspectionsPage.VerifyColumnValueInFirstRow("Frequency", "Once");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1992758"})
    @Test(priority = 2, description = "[Centralized INS] Create Inspection events - Standard Type - with Attached file/s")
    public void Ins_1992758() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1992758");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        explicitWait(8);
        topMenu.selectAllPropertiesExcept(propertyNameAdam);
        makeReadyBoardPage.click(topMenu.okBtn,"");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Centralized Facilities");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralInspectionWithDifferentUnits(propertyNameReilly,"Unit Inspection", "Standard", "HUD Inspection - Move In", "1", "102 - Marena Lozano  ", "2", "202 - Virgina Cook", "3", "1", "Once","4 - Make ready","addFile");
        inspectionsPage. clickToast();
        explicitWait(3);
        inspectionsPage.verifyFileInInsDetailPage();
        inspectionsPage.scrollToTopOfPage();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Property",propertyNameReilly);
        inspectionsPage.VerifyColumnValueInFirstRow("Checklist Name", "HUD Inspection - Move In");
        inspectionsPage.VerifyColumnValueInFirstRow("Frequency", "Once");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1992741"})
    @Test(priority = 2, description = "[Centralized INS] Create Common Area Inspection - Standard type Inspection event")
    public void Ins_1992741() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1992741");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        explicitWait(8);
        topMenu.selectAllPropertiesExcept(propertyNameAdam);
        makeReadyBoardPage.click(topMenu.okBtn,"");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Centralized Facilities");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCommonAreaInsWithAsset(propertyName,"Common Area Inspection", "Standard", "Pool Inspection", "Clubhouse", "Once", "Dispatch","4 - Medium");
        inspectionsPage. clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Property", propertyName);
        inspectionsPage.VerifyColumnValueInFirstRow("Checklist Name", "Pool Inspection");
        inspectionsPage.VerifyColumnValueInFirstRow("Frequency", "Once");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1992740"})
    @Test(priority = 2, description = "[Centralized INS] Create Common Area Inspection - Inspection type Inspection event")
    public void Ins_1992740() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1992740");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        explicitWait(8);
        topMenu.selectAllPropertiesExcept(propertyNameAdam);
        makeReadyBoardPage.click(topMenu.okBtn,"");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Centralized Facilities");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCommonAreaInsWithAsset(propertyName,"Common Area Inspection", "Inspection", "INSPECTION CPO", "Clubhouse", "Once", "Dispatch","4 - Medium");
        inspectionsPage. clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Property", propertyName);
        inspectionsPage.VerifyColumnValueInFirstRow("Checklist Name", "INSPECTION CPO");
        inspectionsPage.VerifyColumnValueInFirstRow("Frequency", "Once");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1992739"})
    @Test(priority = 2, description = "[Centralized INS] Create Common Area Inspection - Custom type Inspection event")
    public void Ins_1992739() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1992739");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCommonAreaInsWithAsset(propertyName, "Common Area Inspection", "Custom", "CPO INSPECTION", "Clubhouse", "Once", "Dispatch", "4 - Medium");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber = inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Property", propertyName);
        inspectionsPage.VerifyColumnValueInFirstRow("Checklist Name", "CPO INSPECTION");
        inspectionsPage.VerifyColumnValueInFirstRow("Frequency", "Once");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1987945"})
    @Test(priority = 2, description = "[Centralized INS] Create an Asset Inspection - Custom type Inspection event")
    public void Ins_1987945() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1987945");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createAssetInspection(propertyName,"Asset Inspection", "Custom", "INSPECTION CPO1", "1", "101 - John Hayworth", "Once", "Appliance", "Range 101-Range","dispatch");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber = inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Property",propertyName);
        inspectionsPage.VerifyColumnValueInFirstRow("Checklist Name", "INSPECTION CPO1");
        inspectionsPage.VerifyColumnValueInFirstRow("Frequency", "Once");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1987946"})
    @Test(priority = 2, description = "[Centralized INS] Create an Asset Inspection - Standard type Inspection event")
    public void Ins_1987946() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1987946");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createAssetInspection(propertyName,"Asset Inspection", "Standard", "Pool Inspection", "1", "101 - John Hayworth", "Once", "Appliance", "Range 101-Range","dispatch");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber = inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Property",propertyName);
        inspectionsPage.VerifyColumnValueInFirstRow("Checklist Name", "Pool Inspection");
        inspectionsPage.VerifyColumnValueInFirstRow("Frequency", "Once");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1986541"})
    @Test(priority = 2, description = "[Centralized INS] Cancel Inspection event on Inspection Details Page - Inspection Type Inspection event")
    public void Ins_1986541() throws Exception {

        AtuReports.setTestCaseId("1986541");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Inspection", chkName, "1", "-", "Monthly","");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber = inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.cancelInsFromDetailPage("this");
        explicitWait(2);
        inspectionsPage.click(inspectionsPage.dispatchCompletedTab, "");
        explicitWait(2);
        inspectionsPage.clickFilterButton();
        inspectionsPage.selectOption("Canceled");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyStatusInCompletedTab("Canceled",6);
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.validateCreateInsActivityTab();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1986542"})
    @Test(priority = 2, description = "[Centralized INS] Cancel Inspection event on Inspection Details Page - Apartment Type Inspection event")
    public void Ins_1986542() throws Exception {

        AtuReports.setTestCaseId("1986542");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralApartmentInspection(propertyNameShepard,"Apartment Inspection", "Inspection", "Pool Inspection", "101", "Once", "dispatch","");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber = inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.cancelInsFromDetailPage("this");
        explicitWait(2);
        inspectionsPage.click(inspectionsPage.dispatchCompletedTab, "");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyStatusInCompletedTab("Canceled",6);
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.validateCreateInsActivityTab();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1986553","1986119"})
    @Test(priority = 2, description = "[Centralized INS] Dispatch Inspection event on Inspection List View - Apartment Type Inspection event")
    public void Ins_1986553() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1986553");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralApartmentInspection("Shepard Station","Apartment Inspection", "Inspection", "Pool Inspection", "101", "Once", "schedule","");
        explicitWait(2);
        inspectionsPage.clickToast();
        String insNumber=inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.dispatchInspection("Dispatch Inspection");
        inspectionsPage.selectWorkGroupTech();
        inspectionsPage.jsClick(inspectionsPage.assignTechnicianSubmitButton, "");
        inspectionsPage.verifyToastMessage("Assignment Successful!");
        explicitWait(2);
        inspectionsPage.inspectionsSearch.clear();
        inspectionsPage.searchInspection("Inspection Number", insNumber);
        explicitWait(2);
        inspectionsPage.VerifyColumnValueInFirstRow("Status", "Dispatched");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1986551","1986117"})
    @Test(priority = 2, description = "[Centralized INS] Dispatch Inspection event on Inspection List View - Custom Type Inspection event")
    public void Ins_1986551() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1986551");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Custom","Auto057646", "1", "-", "Once","");
        explicitWait(2);
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.dispatchInspection("Dispatch Inspection");
        inspectionsPage.selectWorkGroupTech();
        inspectionsPage.jsClick(inspectionsPage.assignTechnicianSubmitButton, "");
        inspectionsPage.verifyToastMessage("Assignment Successful!");
        explicitWait(2);
        inspectionsPage.inspectionsSearch.clear();
        inspectionsPage.searchInspection("Inspection Number", insNumber);
        explicitWait(2);
        inspectionsPage.VerifyColumnValueInFirstRow("Status","Dispatched");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1986552","1986118"})
    @Test(priority = 2, description = "[Centralized INS] Dispatch Inspection event on Inspection List View - Inspection Type Inspection event")
    public void Ins_1986552() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1986552");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Inspection", chkName, "1", "-", "Monthly","");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.dispatchInspection("Dispatch Inspection");
        inspectionsPage.selectWorkGroupTech();
        inspectionsPage.jsClick(inspectionsPage.assignTechnicianSubmitButton, "");
        inspectionsPage.verifyToastMessage("Assignment Successful!");
        explicitWait(2);
        inspectionsPage.inspectionsSearch.clear();
        inspectionsPage.searchInspection("Inspection Number", insNumber);
        explicitWait(2);
        inspectionsPage.VerifyColumnValueInFirstRow("Status", "Dispatched");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1986550"})
    @Test(priority = 2, description = "[Centralized INS] Dispatch Inspection event on Inspection Details Page - Standard Type Inspection event")
    public void Ins_1986550() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1986550");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Standard", "HVAC Inspection", "1", " ", "Once","");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.dispatchInspection("Dispatch Inspection");
        inspectionsPage.selectWorkGroupTech();
        inspectionsPage.jsClick(inspectionsPage.assignTechnicianSubmitButton, "");
        inspectionsPage.verifyToastMessage("Assignment Successful!");
        explicitWait(2);
        inspectionsPage.inspectionsSearch.clear();
        inspectionsPage.searchInspection("Inspection Number", insNumber);
        explicitWait(2);
        inspectionsPage.VerifyColumnValueInFirstRow("Status", "Dispatched");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1987857"})
    @Test(priority = 2, description = "[Centralized INS] Complete Inspection event on Inspection Details Page - Custom type Inspection event")
    public void Ins_1987857() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1987857");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        CentralizedFacilitiesPage centralizedFacilitiesPage = getPageFactory().getPageObject(CentralizedFacilitiesPage.class);
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Custom","Auto057646", "1", "-", "Once","dispatch");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber = inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.clickComments();
        explicitWait(3);
        centralizedFacilitiesPage.scrollDown();
        inspectionsPage.ClickSaveCheckList();
        inspectionsPage.VerifyResponses();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        inspectionsPage.clickOnGeneralTab();
        inspectionsPage.completeInspectionInDetailView("Complete Inspection");
        inspectionsPage.verifyDataInCompleteInsAsidePanel(insNumber,"Facilities Central", "1-101","Auto057646");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Status", "Completed");
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.validateCreateInsActivityTab();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1987849"})
    @Test(priority = 2, description = "[Centralized INS] Complete Inspection event on List View - Custom type Inspection event")
    public void Ins_1987849() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1987849");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        CentralizedFacilitiesPage centralizedFacilitiesPage = getPageFactory().getPageObject(CentralizedFacilitiesPage.class);
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Custom","Auto057646", "1", "-", "Once","dispatch");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber = inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.clickComments();
        explicitWait(3);
        centralizedFacilitiesPage.scrollDown();
        inspectionsPage.ClickSaveCheckList();
        inspectionsPage.VerifyResponses();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(3);
        inspectionsPage.completeInspectionFromListView("Complete Inspection");
        inspectionsPage.Wait();
        inspectionsPage.click(inspectionsPage.completeInsLisViewSubmitBtn, "");
        inspectionsPage.verifyToastMessage("Inspection has been Completed!");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Status", "Completed");
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.validateCreateInsActivityTab();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1987850"})
    @Test(priority = 2, description = "[Centralized INS] Complete Inspection event on List View - Inspection type Inspection event")
    public void Ins_1987850() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1987850");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        CentralizedFacilitiesPage centralizedFacilitiesPage = getPageFactory().getPageObject(CentralizedFacilitiesPage.class);
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Inspection", chkName, "1", " ", "Once","dispatch");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber = inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.clickComments();
        explicitWait(3);
        centralizedFacilitiesPage.scrollDown();
        inspectionsPage.ClickSaveCheckList();
        inspectionsPage.VerifyResponses();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(3);
        inspectionsPage.completeInspectionFromListView("Complete Inspection");
        inspectionsPage.Wait();
        inspectionsPage.click(inspectionsPage.completeInsLisViewSubmitBtn, "");
        inspectionsPage.verifyToastMessage("Inspection has been Completed!");
        explicitWait(3);
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Status", "Completed");
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.validateCreateInsActivityTab();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1987854","1986122"})
    @Test(priority = 2, description = "[Centralized INS] Complete Inspection event on Checklist Page - Inspection type Inspection event")
    public void Ins_1987854() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1987854");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Inspection", chkName, "1", " ", "Once","schedule");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber = inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        //Dispatch Inspection on Checklist page
        inspectionsPage.clickCheckList("Scheduled", "Dispatch Inspection", "Maint tech 2", techSmith,insNumber);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.CompleteInspection();
        inspectionsPage.verifyToastMessage("Inspection has been Completed!");
        explicitWait(3);
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Status", "Completed");
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.validateCreateInsActivityTab();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1987853","1986121"})
    @Test(priority = 2, description = "[Centralized INS] Complete Inspection event on Checklist Page - Custom type Inspection event")
    public void Ins_1987853() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1987853");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Custom","Auto057646", "1", "-", "Once","schedule");
        explicitWait(2);
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber = inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        //Dispatch Inspection on Checklist page
        inspectionsPage.clickCheckList("Scheduled", "Dispatch Inspection", "Maint tech 2", techSmith,insNumber);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.CompleteInspection();
        inspectionsPage.verifyToastMessage("Inspection has been Completed!");
        explicitWait(3);
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Status", "Completed");
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.validateCreateInsActivityTab();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1987855"})
    @Test(priority = 2, description = "[Centralized INS] Complete Inspection event on Checklist Page - Apartment type Inspection event")
    public void Ins_1987855() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1987855");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralApartmentInspection("Shepard Station","Apartment Inspection", "Inspection", "Pool Inspection", "101", "Once", "dispatch","");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber = inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.CompleteInspection();
        inspectionsPage.verifyToastMessage("Inspection has been Completed!");
        explicitWait(3);
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Status", "Completed");
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.validateCreateInsActivityTab();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1987852","1985610"})
    @Test(priority = 2, description = "[Centralized INS] Complete Inspection event on Checklist Page- Standard type Inspection event")
    public void Ins_1987852() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1987852");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Standard", "HVAC Inspection", "1", " ", "Once","schedule");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber = inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        //Dispatch Inspection on List View
        inspectionsPage.dispatchInspection("Dispatch Inspection");
        inspectionsPage.selectWorkGroupTech();
        inspectionsPage.jsClick(inspectionsPage.assignTechnicianSubmitButton, "");
        inspectionsPage.verifyToastMessage("Assignment Successful!");
        explicitWait(2);
        inspectionsPage.inspectionsSearch.clear();
        inspectionsPage.searchInspection("Inspection Number", insNumber);
        //Complete inspection on checklist page
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.CompleteInspection();
        inspectionsPage.verifyToastMessage("Inspection has been Completed!");
        explicitWait(3);
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Status", "Completed");
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.validateCreateInsActivityTab();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1987858"})
    @Test(priority = 2, description = "[Centralized INS] Complete Inspection event on Inspection Details Page - Inspection type Inspection event")
    public void Ins_1987858() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1987858");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        explicitWait(4);
        topMenu.selectAllPropertiesExcept(propertyNameAdam);
        explicitWait(5);
        topMenu.click(topMenu.okBtn, "");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Inspection", "INSPECTION CPO", "1", "101 - John Hayworth", "Once","dispatch");
        inspectionsPage.clickToast();
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(2);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(5);
        inspectionsPage.selectAllComments("Good");
        explicitWait(5);
        inspectionsPage.click(inspectionsPage.checkListSaveButton,"");
        inspectionsPage.verifyToastMessage("Checklist saved!");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.completeInspectionInDetailView("Complete Inspection");
        inspectionsPage.Wait();
        inspectionsPage.click(inspectionsPage.completeInsLisViewSubmitBtn, "");
        inspectionsPage.verifyToastMessage("Inspection has been Completed!");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.VerifyStatus(insNumber);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1987859"})
    @Test(priority = 2, description = "[Centralized INS] Complete Inspection event on Inspection Details Page - Apartment type Inspection event")
    public void Ins_1987859() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1987859");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        explicitWait(4);
        topMenu.selectAllPropertiesExcept(propertyNameAdam);
        explicitWait(5);
        topMenu.click(topMenu.okBtn, "");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createApartmentInspection(propertyNameShepard, "Apartment Inspection", "Apartment", "pay22","104","Once","dispatch");
        String insNumber = inspectionsPage.getInspectionNumber();
        System.out.println(insNumber);
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.completeAllCheckListInspections(insNumber);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.VerifyStatus(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.validateAllInspectionStatuses("Completed");
        explicitWait(5);
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.click(inspectionsPage.dispatchActivityTab,"");
        inspectionsPage.verifyLastActivityEntry(userNameAut,"Inspection completed","RP Facilities");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1986120","1986531"})
    @Test(priority = 2, description = "[Centralized INS] Dispatch Inspection event on Checklist page - Standard Type Inspection event")
    public void Ins_1986120() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1986120");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Standard", "HVAC Inspection", "1", " ", "Once","schedule");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber = inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(5);
        inspectionsPage.clickCheckListName("Scheduled", "Dispatch Inspection", "Maint tech 2", techSmith);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Status","Dispatched");
        //Cancel Inspection on ChecklistPage
        inspectionsPage.cancelInsFromChecklistPage("all");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Canceled");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Status","Canceled");
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.validateCreateInsActivityTab();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1992757"})
    @Test(priority = 2, description = "[Centralized INS] Create Inspection events - Custom Type - with Attached file/s")
    public void Ins_1992757() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1992757");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        explicitWait(8);
        topMenu.selectAllPropertiesExcept(propertyNameAdam);
        makeReadyBoardPage.click(topMenu.okBtn,"");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Centralized Facilities");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralInspectionWithDifferentUnits(propertyNameReilly,"Unit Inspection", "Custom", "INSPECTION CPO2", "1", "102 - Marena Lozano", "2", "202 - Virgina Cook", "3", "104 - Heat", "Once","4 - Make ready","addFile");
        inspectionsPage. clickToast();
        explicitWait(3);
        inspectionsPage.verifyFileInInsDetailPage();
        inspectionsPage.scrollToTopOfPage();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Property", propertyNameReilly);
        inspectionsPage.VerifyColumnValueInFirstRow("Checklist Name", "INSPECTION CPO2");
        inspectionsPage.VerifyColumnValueInFirstRow("Frequency", "Once");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1986131"})
    @Test(priority = 2, description = "[Centralized INS] Cancel Inspection event on List View - Standard Type Inspection event")
    public void Ins_1986131() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1986131");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Standard", "HVAC Inspection", "1", " ", "Once","schedule");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber = inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.cancelInspectionNumber("Cancel Inspection");
        inspectionsPage.submitToCancelInspection();
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Canceled");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Status","Canceled");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1986528"})
    @Test(priority = 2, description = "[Centralized INS] Cancel Inspection event on List View - Custom Type Inspection event")
    public void Ins_1986528() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1986528");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Custom","Auto057646", "1", "-", "Once","");
        explicitWait(2);
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber = inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.cancelInspectionNumber("Cancel Inspection");
        inspectionsPage.submitToCancelInspection();
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Canceled");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Status","Canceled");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1986529"})
    @Test(priority = 2, description = "[Centralized INS] Cancel Inspection event on List View - Inspection Type Inspection event")
    public void Ins_1986529() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1986529");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.  clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Inspection", chkName, "1", "-", "Once","");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber = inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.cancelInspectionNumber("Cancel Inspection");
        inspectionsPage.submitToCancelInspection();
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Canceled");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Status","Canceled");
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1986530"})
    @Test(priority = 2, description = "[Centralized INS] Cancel Inspection event on List View - Apartment Type Inspection event")
    public void Ins_1986530() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1986530");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralApartmentInspection("Shepard Station","Apartment Inspection", "Inspection", "Pool Inspection", "101", "Once", "schedule","");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber = inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.cancelInspectionNumber("Cancel Inspection");
        inspectionsPage.submitToCancelInspection();
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Canceled");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Status","Canceled");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1986540"})
    @Test(priority = 2, description = "[Centralized INS] Cancel Inspection event on Inspection Details Page - Custom Type Inspection event")
    public void Ins_1986540() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1986540");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Custom","Auto057646", "1", "-", "Once","");
        explicitWait(2);
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber = inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.cancelInsFromDetailPage("all");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Canceled");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Status","Canceled");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1986539"})
    @Test(priority = 2, description = "[Centralized INS] Cancel Inspection event on Inspection Details Page - Standard Type Inspection event")
    public void Ins_1986539() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1986539");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Standard", "HVAC Inspection", "1", " ", "Once","schedule");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber = inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.cancelInsFromDetailPage("all");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Canceled");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Status","Canceled");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2757497","2757442"})
    @Test(priority = 1, description = "Complete an Inspection with Time Worked")
    public void Ins_2757497() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2757497");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        inspectionsPage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", chkName, "1", name1, "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.dispatchInspection("Dispatch Inspection", "Maint tech 2", techSmith,insNumber);
        inspectionsPage.clickOnInsTimeWorkedTab();
        inspectionsPage.clickOnAddTime();
        inspectionsPage.actualTimeWorked("1", "30");
        inspectionsPage.submitTimeWorked();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.clickOnBillBackOption("Bill Back");
        inspectionsPage.clickOnBillBackService("Replaced dryer");
        inspectionsPage.billToResidents("DAMAGES", "John Redmond");
        inspectionsPage.submitBillBack();
        explicitWait(3);
        inspectionsPage.clickNAComments(5);
        inspectionsPage.click(inspectionsPage.completeSubmitBtn, "");
        inspectionsPage.verifyToastMessage("Inspection has been Completed!");
        explicitWait(5);
        inspectionsPage.click(inspectionsPage.dispatchCompletedTab, " Completed Tab");
        explicitWait(3);
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyStatusInCompletedTab("Completed",5);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1986532"})
    @Test(priority = 2, description = "[Centralized INS] Cancel Inspection event on Checklist Page - Custom Type Inspection event")
    public void Ins_1986532() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1986532");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Custom","Auto057646", "1", "-", "Once","dispatch");
        explicitWait(2);
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber = inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.cancelInsFromChecklistPage("all");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Canceled");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Status","Canceled");
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.validateCreateInsActivityTab();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1986533"})
    @Test(priority = 2, description = "[Centralized INS] Cancel Inspection event on Checklist Page - Inspection Type Inspection event")
    public void Ins_1986533() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("1986533");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.  clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard,propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Inspection", chkName, "1", "-", "Once","dispatch");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber = inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.cancelInsFromChecklistPage("all");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.validateCompleteStatus("Canceled");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.VerifyColumnValueInFirstRow("Status","Canceled");
        inspectionsPage.clickInsNumber();
        explicitWait(5);
        inspectionsPage.validateCreateInsActivityTab();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2001123"})
    @Test(priority = 2, description = "[Centralized INS] Complete Inspection event with checklist items that are NOT yet responded")
    public void Ins_2001123() throws ParseException, InterruptedException {
        AtuReports.setTestCaseId("2001123");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameShepard, propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        explicitWait(2);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createCentralInspection(propertyName, "Unit Inspection", "Standard", "HVAC Inspection", "1", " ", "Once", "dispatch");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber = inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(2);
        topMenu.scrollToBottomOfPage();
        inspectionsPage.click(inspectionsPage.completeSubmitBtn, "");
        inspectionsPage.verifyToastMessage("Response required for Inspect unit for proper refrigerant level");
    }

}


