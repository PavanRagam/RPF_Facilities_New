package com.rp.facilities.scripts;

import com.rp.automation.framework.annotations.AzureTestCaseId;
import com.rp.automation.framework.reports.AtuReports;
import com.rp.automation.framework.webdriver.Page;
import com.rp.facilities.base.BaseTest;
import com.rp.facilities.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import static com.rp.facilities.base.BasePage.ValidateData;
import static io.restassured.RestAssured.given;
import static com.rp.automation.framework.webdriver.Page.explicitWait;
public class ChargeApprovalsTests extends BaseTest {

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1527947","1574976","1574978","1575057","917815"})
    @Test(priority = 1, description = "Create Pending Charges on Service Request")
    public void CA_1527947() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1527947");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "104 - John Redmond", "Bedroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);

        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Maint tech 1");
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.addTimeWorkSelectTechnician("MSR User");
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Maint tech 1");
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.addTimeWorkSelectTechnician("MSR User");
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();

        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.VerifyData(no, "110.00");

        //1574976
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Edit Charge");
        explicitWait(5);
        chargeApprovalsPage.moveToElement(chargeApprovalsPage.approvalNotes);
        chargeApprovalsPage.approvalNotes.clear();
        chargeApprovalsPage.approvalNotes.sendKeys("Automation TC");
        chargeApprovalsPage.keyBoardEvents("TAB");
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.editChrgSubmitBtn,"Clicked Submit button");
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.chrgApprvlNumber,"");
        explicitWait(5);
        String actualComment = chargeApprovalsPage.approvalNotesTextGeneralTab.getText().trim();
        String actualComment1 = chargeApprovalsPage.approvalNotesTextGeneralTab.getAttribute("textContent").trim();
        Assert.assertTrue(actualComment.contains("Automation TC"),"Approval note text is not displayed correctly");

        // 1574978
        chargeApprovalsPage.click(chargeApprovalsPage.detailsPageOverFlowIcon,"");
        explicitWait(5);
        chargeApprovalsPage.selectAction("Edit Charge");
        explicitWait(5);
        chargeApprovalsPage.moveToElement(chargeApprovalsPage.approvalNotes);
        chargeApprovalsPage.approvalNotes.clear();
        chargeApprovalsPage.approvalNotes.sendKeys("Automation TC");
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.editChrgSubmitBtn,"Clicked Submit button");
        explicitWait(5);
        Assert.assertTrue(actualComment1.contains("Automation TC"),"Approval note text is not displayed correctly");

        // 1575057
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        explicitWait(5);
        chargeApprovalsPage.clickOverFlow();
        explicitWait(5);
        chargeApprovalsPage.selectAction("Add Related Charge");
        chargeApprovalsPage.PopulateAddRelatedCharge();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.clickOverFlow();
        explicitWait(5);
        chargeApprovalsPage.selectAction("Show Related Charge");
        String num =  chargeApprovalsPage.clickFirstPendingApprovalAndStoreNumber();
        explicitWait(5);
        chargeApprovalsPage.moveToElement(chargeApprovalsPage.showRelatedApprovalNotes);
        chargeApprovalsPage.showRelatedApprovalNotes.clear();
        chargeApprovalsPage.showRelatedApprovalNotes.sendKeys("Automation TC");
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.editChargeApprovalsRelatedChargeSubmitButton,"Clicked Submit button");
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.relatedChargesCloseButton,"Clicked Close");
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        chargeApprovalsPage.selectUnitNumber("Approval Number", num);
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.chrgApprvlNumber,"");
        explicitWait(5);
        Assert.assertTrue(actualComment.contains("Automation TC"),"Approval note text is not displayed correctly");
        explicitWait(5);

        // 917815
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        explicitWait(5);
        chargeApprovalsPage.addMultipleRelatedCharges(3);
        explicitWait(5);
        chargeApprovalsPage.clickOverFlow();
        explicitWait(5);
        chargeApprovalsPage.selectAction("Show Related Charge");
        explicitWait(5);

        chargeApprovalsPage.click(chargeApprovalsPage.approvalNumberSorter.get(0),"");
        List<Integer> numbers = chargeApprovalsPage.getApprovalNumbers();
        boolean isAsc = chargeApprovalsPage.isSorted(numbers, "ascending");
        ValidateData("Approval Number Ascending", "true", String.valueOf(isAsc));

        chargeApprovalsPage.click(chargeApprovalsPage.approvalNumberSorter.get(1),"");
        List<Integer> numbersDesc = chargeApprovalsPage.getApprovalNumbers();
        boolean isDesc = chargeApprovalsPage.isSorted(numbersDesc, "descending");
        ValidateData("Approval Number Descending", "true", String.valueOf(isDesc));

        chargeApprovalsPage.click(chargeApprovalsPage.createdDateSorter,"");
        List<LocalDate> dates = chargeApprovalsPage.getCreatedDates();
        boolean isAscDt = chargeApprovalsPage.isSorted(dates, "ascending");
        ValidateData("Created Date Ascending", "true", String.valueOf(isAscDt));

        chargeApprovalsPage.click(chargeApprovalsPage.createdDateSorterDesc,"");
        List<LocalDate> datesDesc = chargeApprovalsPage.getCreatedDates();
        boolean isDescDt = chargeApprovalsPage.isSorted(datesDesc, "descending");
        ValidateData("Created Date Descending", "true", String.valueOf(isDescDt));

        chargeApprovalsPage.click(chargeApprovalsPage.amountSorter.get(0),"");
        List<Double> amounts = chargeApprovalsPage.getAmounts();
        boolean isAscAmt = chargeApprovalsPage.isSorted(amounts, "ascending");
        ValidateData("Amount Ascending", "true", String.valueOf(isAscAmt));

        chargeApprovalsPage.click(chargeApprovalsPage.amountSorter.get(1),"");
        List<Double> amountsDesc = chargeApprovalsPage.getAmounts();
        boolean isDescAmt = chargeApprovalsPage.isSorted(amountsDesc, "descending");
        ValidateData("Amount Descending", "true", String.valueOf(isDescAmt));

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"916713","914519"})
    @Test(priority = 1, description = "Approve Charge - Approve Charge on 3 dotted menu > Charge Approval Details")
    public void CA_916713() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("916713");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "104 - John Redmond", "Bedroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.Wait();
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();

        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Maint tech 2");
        serviceRequestsPage.addTimeWork("Service action *", "Re-leveled foundation");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        serviceRequestsPage.validateTimeWorkedGrid(techSmith);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.sleep();
        explicitWait(10);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();
        serviceRequestsPage.Wait();

        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.sleep();
        explicitWait(20);
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.sleep();

        chargeApprovalsPage.VerifyData(no, "110.00");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Approve Charge");
        chargeApprovalsPage.approveCharge("Approved");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.verifyStatusColumn("Approved");

        //Retrieve the approval number of the request
        String approvalNum = chargeApprovalsPage.assetNumberFirstRecord.getText().replace("*","").trim();
        //click on the request number
        chargeApprovalsPage.clickRequestNumber();
        //navigate to activity tab to check the message
        serviceRequestsPage.clickActivity();
        //click Date column to be in descending order
        serviceRequestsPage.dateColumnSortInActivityTab("descending");
        // retrieve the text in the comment column & validate the approved message
        String LatestActivityCommentMessage= serviceRequestsPage.lastestActvtyCmnt.getText().trim();
        ValidateData("validating approval notes in SR activity tab","Resident charge approved: Approval " + approvalNum +" approved, Approved",LatestActivityCommentMessage);
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"917035"})
    @Test(priority = 1, description = "Waive Charge - Waive Charge on 3 dotted menu > Charge Approval List View")
    public void CA_917035() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("917035");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "104", "Bedroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        serviceRequestsPage.refresh();
        serviceRequestsPage.Wait();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        serviceRequestsPage.Wait();
        serviceRequestsPage.Wait();
        leftMenu.clickOnSRIcon();
        // leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();

        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Maint tech 2");
        serviceRequestsPage.addTimeWork("Service action *", "Re-leveled foundation");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        serviceRequestsPage.validateTimeWorkedGrid(techSmith);

        leftMenu.clickOnSRIcon();
        //leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();
        serviceRequestsPage.sleep();
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.sleep();
        explicitWait(20);
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.VerifyData(no, "110.00");
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Waive Charge");
        chargeApprovalsPage.approveCharge("Waived");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.verifyStatusColumn("Waived");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"916850"})
    @Test(priority = 1, description = "Reject Charge - Reject a pending charge on 3 dotted menu > Charge Approval Details")
    public void CA_916850() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("916850");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "104", "Bedroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();

        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Maint tech 2");
        serviceRequestsPage.addTimeWork("Service action *", "Re-leveled foundation");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        serviceRequestsPage.validateTimeWorkedGrid(techSmith);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();
        serviceRequestsPage.sleep();
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.sleep();
        explicitWait(20);
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.VerifyData(no, "110.00");
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Reject Charge");
        chargeApprovalsPage.approveCharge("Rejected");
        chargeApprovalsPage.sleep();
        explicitWait(5);
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.verifyStatusColumn("Rejected");
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1575055"})
    @Test(priority = 2, description = "Add Approval Notes on Edit Aside Panel on Charge Approvals Details > 3 dotted > Show related > Edit for Charge Approval created from Service Request")
    public void CA_1575055() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1575055");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");

        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectStatus("Pending Approval");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFind();
        explicitWait(10);
        chargeApprovalsPage.click(chargeApprovalsPage.residentDsc, "");
        explicitWait(3);
        String no = chargeApprovalsPage.apprvlNumber.getText().trim();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        System.out.println(no);
        explicitWait(5);
        chargeApprovalsPage.keyBoardEvents("TAB");
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Add Related Charge");
        chargeApprovalsPage.PopulateAddRelatedCharge();
        explicitWait(5);
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Show Related Charge");
        explicitWait(5);
        String num =  chargeApprovalsPage.clickFirstPendingApprovalAndStoreNumber();
        explicitWait(5);
        chargeApprovalsPage.moveToElement(chargeApprovalsPage.editChargeApprovalNotes);
        chargeApprovalsPage.editChargeApprovalNotes.clear();
        chargeApprovalsPage.editChargeApprovalNotes.sendKeys("Automation TC");
        chargeApprovalsPage.keyBoardEvents("TAB");
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.editChargeApprovalsRelatedChargeSubmitButton,"Clicked Submit button");
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.relatedChargesCloseButton,"Clicked Close");
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        chargeApprovalsPage.selectUnitNumber("Approval Number", num);
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.chrgApprvlNumber,"");
        explicitWait(5);
        String actualComment = chargeApprovalsPage.approvalNotesTextGeneralTab.getText().trim();
        Assert.assertTrue(actualComment.contains("Automation TC"),"Approval note text is not displayed correctly");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"917873","917897"})
    @Test(priority = 2, description = "Add Related Charges - Add related charge that will trigger Workflow Approval Rule from a Pending charge created from Service Request")
    public void CA_917873() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("917873");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");

        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectStatus("Pending Approval");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFind();
        explicitWait(10);
        chargeApprovalsPage.click(chargeApprovalsPage.residentDsc, "");
        explicitWait(3);
        String no = chargeApprovalsPage.apprvlNumber.getText().trim();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        System.out.println(no);
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Add Related Charge");
        chargeApprovalsPage.PopulateAddRelatedCharge();
        explicitWait(5);
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Show Related Charge");
        explicitWait(5);
        chargeApprovalsPage.verifyRelatedChargeCreated("$120.00","Pending approval");
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.relatedChargesCloseButton,"Clicked Close");
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Add Related Charge");
        chargeApprovalsPage.PopulateAddRelatedChargeCustomAmt("10");
        explicitWait(5);
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Show Related Charge");
        explicitWait(5);
        chargeApprovalsPage.verifyRelatedChargeCreated("$10.00","Approved");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"917876","917893"})
    @Test(priority = 2, description = "Add Related Charges - Add related charge that will trigger Workflow Approval Rule from a Pending charge created from Inspection")
    public void CA_917876() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("917876");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");

        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectStatus("Pending Approval");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFind();
        explicitWait(10);
        chargeApprovalsPage.click(chargeApprovalsPage.requestNumDesc, "");
        explicitWait(3);
        String no = chargeApprovalsPage.apprvlNumber.getText().trim();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        System.out.println(no);
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Add Related Charge");
        chargeApprovalsPage.PopulateAddRelatedCharge();
        explicitWait(5);
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Show Related Charge");
        explicitWait(5);

        chargeApprovalsPage.verifyRelatedChargeCreated("$120.00","Pending approval");
        explicitWait(5);

        chargeApprovalsPage.click(chargeApprovalsPage.relatedChargesCloseButton,"Clicked Close");
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Add Related Charge");
        chargeApprovalsPage.PopulateAddRelatedChargeCustomAmt("10");
        explicitWait(5);
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Show Related Charge");
        explicitWait(5);
        chargeApprovalsPage.verifyRelatedChargeCreated("$10.00","Approved");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"917902"})
    @Test(priority = 2, description = "Add Related Charges - Verify that Add Related Charge option is only available for Charges with Pending Status")
    public void CA_917902() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("917902");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");

        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectStatus("Pending Approval");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFind();
        explicitWait(10);
        chargeApprovalsPage.click(chargeApprovalsPage.requestNumDesc, "");
        explicitWait(3);
        String no = chargeApprovalsPage.apprvlNumber.getText().trim();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        System.out.println(no);
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.verifyActionOptionExists("Add Related Charge");
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.chrgApprvlNumber,"");
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.detailsPageOverFlowIcon,"");
        explicitWait(5);
        chargeApprovalsPage.verifyActionOptionExists("Add Related Charge");
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectStatus("Approved");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFind();
        explicitWait(10);
        chargeApprovalsPage.click(chargeApprovalsPage.statusDesc,"");
        no = chargeApprovalsPage.apprvlNumber.getText().trim();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        System.out.println(no);
        chargeApprovalsPage.clickOverFlow();
        explicitWait(5);
        chargeApprovalsPage.verifyActionOptionExists("Print to PDF");
        chargeApprovalsPage.click(chargeApprovalsPage.chrgApprvlNumber,"");
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.detailsPageOverFlowIcon,"");
        explicitWait(5);
        chargeApprovalsPage.verifyActionOptionExists("Print to PDF");
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectStatus("Waived");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFind();
        explicitWait(10);
        no = chargeApprovalsPage.apprvlNumber.getText().trim();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        System.out.println(no);
        explicitWait(5);
        chargeApprovalsPage.clickOverFlow();
        explicitWait(5);
        chargeApprovalsPage.verifyActionOptionExists("Print to PDF");
        chargeApprovalsPage.click(chargeApprovalsPage.chrgApprvlNumber,"");
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.detailsPageOverFlowIcon,"");
        explicitWait(3);
        chargeApprovalsPage.verifyActionOptionExists("Print to PDF");
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectStatus("Rejected");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFind();
        explicitWait(10);
        no = chargeApprovalsPage.apprvlNumber.getText().trim();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        System.out.println(no);
        explicitWait(5);
        chargeApprovalsPage.clickOverFlow();
        explicitWait(5);
        chargeApprovalsPage.verifyActionOptionExists("Print to PDF");
        chargeApprovalsPage.click(chargeApprovalsPage.chrgApprvlNumber,"");
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.detailsPageOverFlowIcon,"");
        explicitWait(5);
        chargeApprovalsPage.verifyActionOptionExists("Print to PDF");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"917869"})
    @Test(priority = 1, description = "Add Related Charges - Add related charges on 3 dotted > Charge Approval List View")
    public void CA_917869() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("917869");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "104 - John Redmond", "Bedroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        serviceRequestsPage.refresh();
        serviceRequestsPage.Wait();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        serviceRequestsPage.sleep();
        leftMenu.clickOnSRIcon();
        //leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.Wait();
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();

        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Maint tech 2");
        serviceRequestsPage.addTimeWork("Service action *", "Re-leveled foundation");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        serviceRequestsPage.validateTimeWorkedGrid(techSmith);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();

        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        explicitWait(20);
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        explicitWait(6);
        chargeApprovalsPage.VerifyData(no, "110.00");
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Add Related Charge");
        chargeApprovalsPage.PopulateAddRelatedCharge();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.VerifyAddRelatedCharge();

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"923656"})
    @Test(priority = 1, description = "Charge Approval Bulk Action - Approve a Charge approval/s with Approver Notes")
    public void CA_923656() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("923656");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "104", "Bedroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);

        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Maint tech 2");
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.addTimeWorkSelectTechnician(technicianName);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Maint tech 2");
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.addTimeWorkSelectTechnician(technicianName);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Maint tech 2");
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.addTimeWorkSelectTechnician(technicianName);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();

        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.sleep();
        explicitWait(10);
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.BulkApprove();
        chargeApprovalsPage.sleep();
        explicitWait(20);
        chargeApprovalsPage.approveCharge("Approved");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.VerifyBulkApproveStatus();

    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"923695"})
    @Test(priority = 2, description = "Charge Approval Bulk Action - Waive a Charge approval/s")
    public void CA_923695() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("923695");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "104", "Bedroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Maint tech 2");
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.addTimeWorkSelectTechnician(technicianName);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        explicitWait(10);
        serviceRequestsPage.click(serviceRequestsPage.addTimeLink,"");
        serviceRequestsPage.addTimeWork(group, "Maint tech 2");
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.addTimeWorkSelectTechnician(technicianName);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        explicitWait(20);
        serviceRequestsPage.click(serviceRequestsPage.addTimeLink,"");
        serviceRequestsPage.addTimeWork(group, "Maint tech 2");
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.addTimeWorkSelectTechnician(technicianName);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        explicitWait(10);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();
        serviceRequestsPage.waitForLoaderDotsToDisappear();
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.sleep();
        explicitWait(10);
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.BulkWaive();
        chargeApprovalsPage.sleep();
        explicitWait(20);
        chargeApprovalsPage.approveCharge("Waived");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.VerifyWaivedStatus();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"923694"})
    @Test(priority = 2, description = "Charge Approval Bulk Action - Reject a Charge approval/s")
    public void CA_923694() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("923694");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", name1, "Bedroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Maint tech 2");
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.addTimeWorkSelectTechnician(technicianName);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        explicitWait(10);
        serviceRequestsPage.click(serviceRequestsPage.addTimeLink,"");
        serviceRequestsPage.addTimeWork(group, "Maint tech 2");
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.addTimeWorkSelectTechnician(technicianName);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        explicitWait(10);
        serviceRequestsPage.click(serviceRequestsPage.addTimeLink,"");
        serviceRequestsPage.addTimeWork(group, "Maint tech 2");
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.addTimeWorkSelectTechnician(technicianName);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        explicitWait(10);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.sleep();
        explicitWait(10);
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.BulkReject();
        chargeApprovalsPage.sleep();
        explicitWait(20);
        chargeApprovalsPage.approveCharge("Rejected");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.VerifyBulkRejectStatus();
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1527978","1574926","1574977","1575056","1575060"})
    @Test(priority = 1, description = "Add Bill back on a checklist item")
    public void CA_1527978() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1527978");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);


        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        leftMenu.sleep();
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", chkName, "1", "104 - John Redmond", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        System.out.println(insNumber);
        explicitWait(3);
        inspectionsPage.selectSearchType("Inspection Number");
        explicitWait(3);
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(3);
        inspectionsPage.clickInsNumber();
        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickCheckList("Scheduled", "Dispatch Inspection", "Maint tech 2", techSmith, insNumber);
        inspectionsPage.addBillBack("Bill Back", "Cleaned clothes dryer area", "DAMAGES", "John Redmond");
        inspectionsPage.CompleteInspection();

        inspectionsPage.sleep();

        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);

        chargeApprovalsPage.selectUnitNumber("Request Number", insNumber);
        chargeApprovalsPage.VerifyData(insNumber, "120.00");

        //1574926
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Edit Charge");
        explicitWait(5);
        chargeApprovalsPage.moveToElement(chargeApprovalsPage.approvalNotes);
        chargeApprovalsPage.approvalNotes.clear();
        chargeApprovalsPage.approvalNotes.sendKeys("Automation TC");
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.editChrgSubmitBtn,"Clicked Submit button");
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.chrgApprvlNumber,"");
        explicitWait(5);
        String actualComment1 = chargeApprovalsPage.approvalNotesTextGeneralTab.getAttribute("textContent").trim();
        String actualComment = chargeApprovalsPage.approvalNotesTextGeneralTab.getText().trim();
        Assert.assertTrue(actualComment1.contains("Automation TC"),"Approval note text is not displayed correctly");

        // 1574977
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.detailsPageOverFlowIcon,"");
        explicitWait(5);
        chargeApprovalsPage.selectAction("Edit Charge");
        explicitWait(5);
        chargeApprovalsPage.moveToElement(chargeApprovalsPage.approvalNotes);
        chargeApprovalsPage.approvalNotes.clear();
        chargeApprovalsPage.approvalNotes.sendKeys("Automation TC");
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.editChrgSubmitBtn,"Clicked Submit button");
        explicitWait(5);
        Assert.assertTrue(actualComment1.contains("Automation TC"),"Approval note text is not displayed correctly");

        // 1575056
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.detailsPageOverFlowIcon,"");
        explicitWait(5);
        chargeApprovalsPage.selectAction("Add Related Charge");
        chargeApprovalsPage.PopulateAddRelatedCharge();
        explicitWait(5);
        chargeApprovalsPage.refresh();
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.detailsPageOverFlowIcon,"");
        explicitWait(5);
        chargeApprovalsPage.selectAction("Show Related Charge");
        explicitWait(5);
        String num =  chargeApprovalsPage.clickFirstPendingApprovalAndStoreNumber();
        explicitWait(5);
        chargeApprovalsPage.moveToElement(chargeApprovalsPage.editChargeApprovalNotes);
        chargeApprovalsPage.editChargeApprovalNotes.clear();
        chargeApprovalsPage.editChargeApprovalNotes.sendKeys("Automation TC");
        chargeApprovalsPage.keyBoardEvents("TAB");
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.editChargeApprovalsRelatedChargeSubmitButtonIns,"Clicked Submit button");
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.relatedChargesCloseButton,"Clicked Close");
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        chargeApprovalsPage.selectUnitNumber("Approval Number", num);
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.chrgApprvlNumber,"");
        explicitWait(5);
        Assert.assertTrue(actualComment.contains("Automation TC"),"Approval note text is not displayed correctly");

        // 1575060
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        chargeApprovalsPage.selectUnitNumber("Request Number", insNumber);
        explicitWait(5);
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Add Related Charge");
        chargeApprovalsPage.PopulateAddRelatedCharge();
        explicitWait(5);
        chargeApprovalsPage.refresh();
        explicitWait(5);
        chargeApprovalsPage.selectUnitNumber("Request Number", insNumber);
        explicitWait(10);
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.click(chargeApprovalsPage.overFlowIcon,"");
        explicitWait(5);
        chargeApprovalsPage.selectAction("Show Related Charge");
        explicitWait(5);
        String num1 =  chargeApprovalsPage.clickFirstPendingApprovalAndStoreNumber();
        explicitWait(5);
        chargeApprovalsPage.moveToElement(chargeApprovalsPage.editChargeApprovalNotes);
        chargeApprovalsPage.editChargeApprovalNotes.clear();
        chargeApprovalsPage.editChargeApprovalNotes.sendKeys("Automation TC");
        chargeApprovalsPage.keyBoardEvents("TAB");
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.editChargeApprovalsRelatedChargeSubmitButton,"Clicked Submit button");
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.relatedChargesCloseButton,"Clicked Close");
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        chargeApprovalsPage.selectUnitNumber("Approval Number", num1);
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.chrgApprvlNumber,"");
        explicitWait(5);
        Assert.assertTrue(actualComment.contains("Automation TC"),"Approval note text is not displayed correctly");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"907741"})
    @Test(priority = 1, description = "Charge Approval - Filter charge approval using 'Building'")
    public void CA_907741() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("907741");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);


        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectBuilding("1");
        chargeApprovalsPage.ClickFind();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.validateDynamicTable("2", "1");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"907742"})
    @Test(priority = 1, description = "Charge Approval - Filter charge approval using 'Unit'")
    public void CA_907742() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("907742");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);


        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectBuilding("1");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.SelectUnit("101");
        chargeApprovalsPage.ClickFind();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.validateDynamicTable("2", "1-101");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"909496"})
    @Test(priority = 1, description = "Charge Approval - Filter charge approval using Status - 'Approved'")
    public void CA_909496() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("909496");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);


        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectStatus("Approved");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFind();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.validateDynamicTable("9", "approv");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"909501"})
    @Test(priority = 1, description = "Charge Approval - Filter charge approval using Status - 'Pending'")
    public void CA_909501() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("909501");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);


        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectStatus("Pending approval");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFind();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.validateDynamicTable("9", "approv");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"909506"})
    @Test(priority = 1, description = "Charge Approval - Filter charge approval using Status - 'Rejected'")
    public void CA_909506() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("909506");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);


        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectStatus("Rejected");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFind();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.validateDynamicTable("9", "Rejected");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"909509"})
    @Test(priority = 1, description = "Charge Approval - Filter charge approval using Status - 'Waived'")
    public void CA_909509() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("909509");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);


        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectStatus("Waived");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFind();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.validateDynamicTable("9", "Waived");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"907750"})
    @Test(priority = 1, description = "Charge Approval - Filter charge approval using 'Amount'")
    public void CA_907750() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("907750");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);


        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.EnterAmount("75.00");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFind();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.validateDynamicTable("7", "75.00");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"907751"})
    @Test(priority = 1, description = "Charge Approval - Filter charge approval using 'Request Number'")
    public void CA_907751() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("907751");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");


        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "104 - John Redmond", "Bedroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();

        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Maint tech 2");
        serviceRequestsPage.addTimeWork("Service action *", "Re-leveled foundation");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        serviceRequestsPage.validateTimeWorkedGrid(techSmith);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();

        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.EnterRequestNumber(no);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFind();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.validateDynamicTable("6", no);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"917051"})
    @Test(priority = 1, description = "Waive Charge - Waive a pending charge from Service Request")
    public void CA_917051() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("917051");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "104 - John Redmond", "Bedroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        serviceRequestsPage.Wait();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();

        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Maint tech 2");
        serviceRequestsPage.addTimeWork("Service action *", "Re-leveled foundation");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        serviceRequestsPage.validateTimeWorkedGrid(techSmith);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();
        serviceRequestsPage.sleep();
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.Wait();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.VerifyData(no, "110.00");
        chargeApprovalsPage.Wait();
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Waive Charge");
        chargeApprovalsPage.approveCharge("Waived");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.verifyStatusColumn("Waived");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"916853"})
    @Test(priority = 1, description = "Reject Charge - Reject a pending charge from Service request")
    public void CA_916853() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("916853");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");


        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", name1, "Bedroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        serviceRequestsPage.Wait();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Maint tech 2");
        serviceRequestsPage.addTimeWork("Service action *", "Re-leveled foundation");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        serviceRequestsPage.validateTimeWorkedGrid(techSmith);

        leftMenu.clickOnSRIcon();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();
        serviceRequestsPage.sleep();
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.VerifyData(no, "110.00");
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Reject Charge");
        chargeApprovalsPage.approveCharge("Rejected");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.verifyStatusColumn("Rejected");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"916715","916898"})
    @Test(priority = 1, description = "Approve Charge - Approve pending charge from Service Request")
    public void CA_916715() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("916715");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");


        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "104 - John Redmond", "Bedroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        serviceRequestsPage.Wait();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();

        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Maint tech 2");
        serviceRequestsPage.addTimeWork("Service action *", "Re-leveled foundation");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        serviceRequestsPage.validateTimeWorkedGrid(techSmith);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();

        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.VerifyData(no, "110.00");
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Approve Charge");
        chargeApprovalsPage.approveCharge("Approved");
        chargeApprovalsPage.sleep();
        serviceRequestsPage.Wait();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.verifyStatusColumn("Approved");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"916717","915545","916896"})
    @Test(priority = 1, description = "Approve Charge - Approve a pending charge from Inspection")
    public void CA_916717() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("916717");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameReilly);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", chkName, "1", "104 - Heather Watson", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        System.out.println(insNumber);
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickCheckList("Scheduled", "Dispatch Inspection", "Maint tech 1", techSmith, insNumber);
        inspectionsPage.addBillBack("Bill Back", "Replaced dryer", "DAMAGES", "Heather Watson");
        inspectionsPage.CompleteInspection();


        inspectionsPage.sleep();
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", insNumber);
        chargeApprovalsPage.VerifyData(insNumber, "120.00");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Approve Charge");
        chargeApprovalsPage.approveCharge("Approved");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", insNumber);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.verifyStatusColumn("Approved");

        //Retrieve the approval number of the request
        String approvalNum = chargeApprovalsPage.assetNumberFirstRecord.getText().replace("*","").trim();
        //click on the request number
        chargeApprovalsPage.clickRequestNumber();
        chargeApprovalsPage.clickInsNmbrInBrdCrmb();

        //Click on the activity tab of the inspection details page
        serviceRequestsPage.clickActivity();

        //click Date column to be in descending order
        serviceRequestsPage.dateColumnSortInActivityTab("descending");

        // retrieve the text in the comment column & validate the approved message
        String LatestActivityCommentMessage= inspectionsPage.insActivityTabFirstComment.getText().trim();
        ValidateData("validating approval notes in INS activity tab","Inspection completed - resident charge approved: Approval " + approvalNum +" approved, Approved",LatestActivityCommentMessage);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"916854"})
    @Test(priority = 1, description = "Reject Charge - Reject a pending charge from Inspection")
    public void CA_916854() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("916854");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameReilly);


        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", chkName, "1", "104 - Heather Watson", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        System.out.println(insNumber);
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickCheckList("Scheduled", "Dispatch Inspection", "Maint tech 1", techSmith,insNumber);
        inspectionsPage.addBillBack("Bill Back", "Replaced dryer", "DAMAGES", "Heather Watson");
        inspectionsPage.CompleteInspection();


        inspectionsPage.sleep();
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", insNumber);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.VerifyData(insNumber, "120.00");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Reject Charge");
        chargeApprovalsPage.approveCharge("Rejected");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.Wait();
        explicitWait(5);
        chargeApprovalsPage.selectUnitNumber("Request Number", insNumber);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.verifyStatusColumn("Rejected");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"917052"})
    @Test(priority = 1, description = "Waive Charge - Waive a pending charge from Inspection")
    public void CA_917052() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("917052");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameReilly);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", chkName, "1", "104 - Heather Watson", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        System.out.println(insNumber);
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickCheckList("Scheduled", "Dispatch Inspection", "Maint tech 1", techSmith, insNumber);
        inspectionsPage.addBillBack("Bill Back", "Replaced dryer", "DAMAGES", "Heather Watson");
        inspectionsPage.CompleteInspection();

        inspectionsPage.sleep();
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);

        chargeApprovalsPage.selectUnitNumber("Request Number", insNumber);
        chargeApprovalsPage.VerifyData(insNumber, "120.00");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Waive Charge");
        chargeApprovalsPage.approveCharge("Waived");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", insNumber);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.verifyStatusColumn("Waived");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"916621"})
    @Test(priority = 1, description = "Edit Charge - Change Amount on Pending charge from Inspection that will make the charge be auto approve")
    public void CA_916621() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("916621");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameReilly);


        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", chkName, "1", "104 - Heather Watson", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        System.out.println(insNumber);
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickCheckList("Scheduled", "Dispatch Inspection", "Maint tech 1", techSmith, insNumber);
        inspectionsPage.addBillBack("Bill Back", "Replaced dryer", "DAMAGES", "Heather Watson");
        inspectionsPage.CompleteInspection();

        inspectionsPage.sleep();
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        explicitWait(20);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        explicitWait(20);
        chargeApprovalsPage.selectUnitNumber("Request Number", insNumber);
        chargeApprovalsPage.VerifyData(insNumber, "120.00");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Edit Charge");
        chargeApprovalsPage.EditCharge();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", insNumber);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.verifyStatusColumn("Approved");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"916620"})
    @Test(priority = 1, description = "Edit Charge - Change Amount on Pending charge from Service Request that will make the charge be auto approve")
    public void CA_916620() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("916620");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "104 - John Redmond", "Bedroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        serviceRequestsPage.Wait();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();

        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Maint tech 2");
        serviceRequestsPage.addTimeWork("Service action *", "Re-leveled foundation");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        serviceRequestsPage.validateTimeWorkedGrid(techSmith);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();
        serviceRequestsPage.sleep();
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.sleep();
        explicitWait(20);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.VerifyData(no, "110.00");
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Edit Charge");
        chargeApprovalsPage.EditCharge();
        chargeApprovalsPage.Wait();
        chargeApprovalsPage.Wait();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.verifyStatusColumn("Approved");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"907545", "907537", "907547", "907544"})
    @Test(priority = 1, description = "Charge Approval - Search Charge Approval by Resident")
    public void CA_907545() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("907545");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);


        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "104 - John Redmond", "Bedroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.Wait();
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();

        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Maint tech 2");
        serviceRequestsPage.addTimeWork("Service action *", "Re-leveled foundation");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        serviceRequestsPage.validateTimeWorkedGrid(techSmith);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();
        serviceRequestsPage.sleep();
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.VerifyData(no, "110.00");

        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);

        chargeApprovalsPage.validateDynamicTable("6", no);
        chargeApprovalsPage.sleep();

        chargeApprovalsPage.selectUnitNumber("Resident", "John Redmond");
        chargeApprovalsPage.validateDynamicTable("3", "john redmond");
        chargeApprovalsPage.sleep();

        chargeApprovalsPage.selectUnitNumber("Unit Number", "1-104");
        chargeApprovalsPage.validateDynamicTable("2", "1-104");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Approval Number", "1");
        chargeApprovalsPage.validateDynamicTable("1", "1");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"907744"})
    @Test(priority = 1, description = "Charge Approval - Filter charge approval using 'Created Date From/To'")
    public void CA_907744() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("907744");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");

        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        /*DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
        ((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(serverDetails);
        List<Map<String, Object>> list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"),DBUtil.getNamedQuery("chargeCount"));
            String totalProp = list_DB.get(0).get("number").toString();*/

        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();

        DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern(prodDtFormat);
        String dt1 = chargeApprovalsPage.getPreviousDate(prodDtFormat, 1000);
        String dt2 = chargeApprovalsPage.getFutureDate(prodDtFormat, 10);
        String dt3 = chargeApprovalsPage.getPreviousDate(prodDtFormat, 0);
        LocalDate startDt = LocalDate.parse(dt1, formatter1);
        LocalDate endDt = LocalDate.parse(dt2, formatter1);
        chargeApprovalsPage.purchaseDate(dt1, dt2);
        chargeApprovalsPage.scrollToTopOfPage();
        chargeApprovalsPage.clickFirstRecord();

        String exp = chargeApprovalsPage.TextInGeneral("Created date");
        exp = exp.substring(0, 10);
        LocalDate testDt = LocalDate.parse(exp, formatter1);
        chargeApprovalsPage.isWithinRange(testDt, startDt, endDt);


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1034732"})
    @Test(priority = 1, description = "Complete Reopened Service Request assigned to an Occupied Single Unit with Approved Charge")
    public void CA_1034732() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1034732");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Cooper Station");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "01", "Bedroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Maint tech 2");
        serviceRequestsPage.addTimeWork("Service action *", "Re-leveled foundation");
        serviceRequestsPage.addTimeWorkSelectTechnician("Bob Villa");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        serviceRequestsPage.clickOnSrChecklistTab();
        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, "");
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Approve Charge");
        chargeApprovalsPage.approveCharge("Approved");
        leftMenu.Wait();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        leftMenu.Wait();
        serviceRequestsPage.reOpenCompletedSr(no);
        serviceRequestsPage.verifyCaStatusOnReOpenedSr("Request Number", no, "Approved", "singleUnit");
        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, "");
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();
        serviceRequestsPage.click(serviceRequestsPage.tabComplete, "");
        explicitWait(4);
        serviceRequestsPage.verifyCaStatusOnReOpenedSr("Find By Request Number", no, "Approved", "singleUnit");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1034544"})
    @Test(priority = 1, description = "Create Pending Charge on Service Request assigned to an Occupied Apartment")
    public void CA_1034544() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1034544");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        serviceRequestsPage.ClickNewRequest("click on New Request button");
        serviceRequestsPage.selectType("Apartment");
        serviceRequestsPage.CreateApartment("N", "Appliance", "Clothes dryer", "Dryer area is dirty", "N", "");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        explicitWait(5);
        //Add Bill Back to Multiple Resident
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.Wait();
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWork("Service action *", "Cleaned dryer exhaust duct");
        serviceRequestsPage.addTimeWorkSelectTechnician("Bob Smith");
        serviceRequestsPage.populateDataAddTimeWorkForApt("All");
        //Single Resident
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWork("Service action *", "Cleaned dryer exhaust duct");
        serviceRequestsPage.addTimeWorkSelectTechnician("Bob Smith");
        serviceRequestsPage.populateDataAddTimeWorkForApt("single");
        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, "");
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.verifyResidentInfo(no);
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.verifyResidentInfo(no);
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.verifyResidentInfo(no);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.click(serviceRequestsPage.tabComplete, "");
        explicitWait(4);
        serviceRequestsPage.verifyCaStatusOnReOpenedSr("Find By Request Number", no, "Pending approval", "apt");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2185363"})
    @Test(priority = 2, description = "Filter Charge Approval then change its pagination")
    public void CA_2185363() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2185363");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        Page page = getPageFactory().getPageObject(Page.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        explicitWait(5);
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectStatus("Approved");
        chargeApprovalsPage.ClickFind();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.paginateUsingInput("Approved");
        page.refresh();
        explicitWait(5);
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectStatus("Waived");
        chargeApprovalsPage.ClickFind();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.paginateUsingInput("Waived");
        page.refresh();
        explicitWait(5);
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectStatus("Rejected");
        chargeApprovalsPage.ClickFind();
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.paginateUsingInput("Rejected");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1527947", "916713","917869"})
    @Test(priority = 1, description = "Create Pending Charges on Service Request")
    public void CA_Prod_1527947() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1527947");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.returnUnit("occupiedUnit");
        String[] infoList = serviceRequestsPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        String sUnit1 = infoList[1].split("-")[1].trim();
        serviceRequestsPage.selectSRValues();
        serviceRequestsPage.createServiceRequestWithOutAssetProd("N", "1", name2, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "N", "");
        serviceRequestsPage.clickToast();
        // serviceRequestsPage.validateFieldLocationSectionValues(propertyProd, building + "-" + sUnit, building + " " + "Studio");
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);

        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        //  serviceRequestsPage.addTimeWork(group, "Maint tech 1");
        serviceRequestsPage.AssignBillTechWgp();
        serviceRequestsPage.addTimeWorkProd("Service action *");
        //serviceRequestsPage.addTimeWorkSelectTechnician("MSR User");
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.AssignBillTechWgp();
        serviceRequestsPage.addTimeWorkProd("Service action *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();

        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.VerifyDataProd(no, "110.00", sUnit, sUnit1);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Approve Charge");
        chargeApprovalsPage.approveCharge("Approved");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.verifyStatusColumn("Approved");

    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"917035"})
    @Test(priority = 1, description = "Waive Charge - Waive Charge on 3 dotted menu > Charge Approval List View")
    public void CA_Prod_917035() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("917035");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();


        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.returnUnit("occupiedUnit");
        String[] infoList = serviceRequestsPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        String sUnit1 = infoList[1].split("-")[1].trim();
        serviceRequestsPage.selectSRValues();
        serviceRequestsPage.createServiceRequestWithOutAssetProd("N", "1", name2, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "N", "");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);

        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        //  serviceRequestsPage.addTimeWork(group, "Maint tech 1");
        serviceRequestsPage.AssignBillTechWgp();
        serviceRequestsPage.addTimeWorkProd("Service action *");
        //serviceRequestsPage.addTimeWorkSelectTechnician("MSR User");
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();

        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.VerifyDataProd(no, "110.00", sUnit, sUnit1);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Waive Charge");
        chargeApprovalsPage.approveCharge("Waived");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.verifyStatusColumn("Waived");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"916850"})
    @Test(priority = 1, description = "Reject Charge - Reject a pending charge on 3 dotted menu > Charge Approval Details")
    public void CA_Prod_916850() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("916850");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();


        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.returnUnit("occupiedUnit");
        String[] infoList = serviceRequestsPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        String sUnit1 = infoList[1].split("-")[1].trim();
        serviceRequestsPage.selectSRValues();
        serviceRequestsPage.createServiceRequestWithOutAssetProd("N", "1", name2, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "N", "");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);

        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        //  serviceRequestsPage.addTimeWork(group, "Maint tech 1");
        serviceRequestsPage.AssignBillTechWgp();
        serviceRequestsPage.addTimeWorkProd("Service action *");
        //serviceRequestsPage.addTimeWorkSelectTechnician("MSR User");
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();

        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.VerifyDataProd(no, "110.00", sUnit, sUnit1);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Reject Charge");
        chargeApprovalsPage.approveCharge("Rejected");
        chargeApprovalsPage.sleep();
        explicitWait(5);
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.verifyStatusColumn("Rejected");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"923656"})
    @Test(priority = 1, description = "Charge Approval Bulk Action - Approve a Charge approval/s with Approver Notes")
    public void CA_Prod_923656() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("923656");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.returnUnit("occupiedUnit");
        String[] infoList = serviceRequestsPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        String sUnit1 = infoList[1].split("-")[1].trim();
        serviceRequestsPage.selectSRValues();
        serviceRequestsPage.createServiceRequestWithOutAssetProd("N", "1", name2, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "N", "");
        serviceRequestsPage.clickToast();
        // serviceRequestsPage.validateFieldLocationSectionValues(propertyProd, building + "-" + sUnit, building + " " + "Studio");
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);

        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        //  serviceRequestsPage.addTimeWork(group, "Maint tech 1");
        serviceRequestsPage.AssignBillTechWgp();
        serviceRequestsPage.addTimeWorkProd("Service action *");
        //serviceRequestsPage.addTimeWorkSelectTechnician("MSR User");
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.AssignBillTechWgp();
        serviceRequestsPage.addTimeWorkProd("Service action *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.AssignBillTechWgp();
        serviceRequestsPage.addTimeWorkProd("Service action *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();

        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.sleep();
        explicitWait(10);
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.BulkApprove();
        chargeApprovalsPage.sleep();
        explicitWait(20);
        chargeApprovalsPage.approveCharge("Approved");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.VerifyBulkApproveStatus();

    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1527978"})
    @Test(priority = 1, description = "Add Bill back on a checklist item")
    public void CA_Prod_1527978() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1527978");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
       // loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);


        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        /*leftMenu.clickAndSwitchToLeftMenu("Inspections");
        leftMenu.sleep();
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createInspectionWOTech("Unit Inspection", "Inspection", chkName, "1", "104 - John Redmond", "Once");
        String insNumber = inspectionsPage.getInspectionNumber();
        inspectionsPage.clickInsNumber();
        inspectionsPage.addTimeWorkedInDetailsPage(techSmith);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickCheckList("Scheduled", "Dispatch Inspection", "Maint tech 2", techSmith);*/

       /* leftMenu.clickAndSwitchToLeftMenu("Inspections");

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
        String[] insTech=inspectionsPage.AssignTechWgp_Prod_Bill();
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

        *//*serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        //  serviceRequestsPage.addTimeWork(group, "Maint tech 1");
        serviceRequestsPage.AssignBillTechWgp();*//*
        inspectionsPage.addBillBack("Bill Back", "Cleaned clothes dryer area", "DAMAGES", "Megan Tisdale");
        inspectionsPage.CompleteInspection();

        inspectionsPage.sleep();*/
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        inspectionsPage.clickInspectionButton();
        //inspectionsPage.selectDropDown(inspectionsPage.propertyDropDown, inspectionsPage.propertyDropDownOptions, propertyProdDD.trim());
        inspectionsPage.selectInspectionType("Unit Inspection");
        inspectionsPage.selectCheckListType("Inspection");
        String checkListName=inspectionsPage.selectFirstDropDownValue(inspectionsPage.checkListNameDropDown, inspectionsPage.checkListNameDropDownValues, inspectionsPage.checkListNameDropDownValues.get(0).getText(), 0);

        inspectionsPage.returnUnit("occupiedUnit");
        String[] infoList = inspectionsPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        String name = infoList[1].split("-", 2)[1].trim();
        inspectionsPage.selectFrequency("Once");
        inspectionsPage.selectPriorityType("4 - Medium");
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
        //  inspectionsPage.clickOnCheckList_Prod("Scheduled", "Dispatch Inspection", insTech[0],insTech[1]);

        insNumber = inspectionsPage.clickCheckListName_Prod("Scheduled", "Dispatch Inspection", insTech[0],insTech[1]);
        inspectionsPage.addBillBack("Bill Back", "Replaced cook top", "DAMAGES", name);

        inspectionsPage.clickComments();
        inspectionsPage.ClickCompleteCheckList();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.verifyCompletedInsDisplayed(insNumber);

        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);

        chargeApprovalsPage.selectUnitNumber("Request Number", insNumber);
        chargeApprovalsPage.VerifyData_Prod(insNumber, "120.00",building,sUnit,name);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"916622"})
    @Test(priority = 1, description = "Edit Charge - Change Transaction Code on Pending  charge created from Inspection")
    public void CA_916622() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("916622");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");

        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectStatus("Pending approval");
        chargeApprovalsPage.EnterRequestNumber("IN");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFind();
        explicitWait(10);
        chargeApprovalsPage.click(chargeApprovalsPage.residentDsc,"");
        explicitWait(3);
        String no=chargeApprovalsPage.apprvlNumber.getText().trim();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);

        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Edit Charge");
        String data=chargeApprovalsPage.EditChargeTransaction();

        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Edit Charge");
        chargeApprovalsPage.ValidateContainsData("",data.trim(),chargeApprovalsPage.transactionTxt.getText().trim());


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"916623"})
    @Test(priority = 1, description = "Edit Charge - Change Transaction Code on Pending  charge created from Inspection")
    public void CA_916623() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("916623");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");

        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectStatus("Pending approval");
        //chargeApprovalsPage.EnterRequestNumber("IN");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFind();
        explicitWait(10);
        chargeApprovalsPage.click(chargeApprovalsPage.residentDsc,"");
        explicitWait(3);
        String no=chargeApprovalsPage.apprvlNumber.getText().trim();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Edit Charge");
        String data=chargeApprovalsPage.EditChargeTransaction();
        chargeApprovalsPage.jsClick(chargeApprovalsPage.editChargeSubmitBtn,"Click on Submit button");
        explicitWait(5);

        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Edit Charge");
        chargeApprovalsPage.ValidateContainsData("", data.trim(),chargeApprovalsPage.transactionTxt.getText().trim());

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"916673","916675"})
    @Test(priority = 1, description = "Edit Charge - Verify that if the edited charge triggers any of the approval rules, pending charge will undergo the approval workflow")
    public void CA_916673() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("916673");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");

        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectStatus("Pending approval");
        //chargeApprovalsPage.EnterRequestNumber("IN");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFind();
        explicitWait(10);
        chargeApprovalsPage.click(chargeApprovalsPage.residentDsc,"");
        explicitWait(3);
        String no=chargeApprovalsPage.apprvlNumber.getText().trim();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Edit Charge");
        String data=chargeApprovalsPage.EditChargeTransaction();
        chargeApprovalsPage.chargeEditTxt.clear();
        chargeApprovalsPage.sendKeys(chargeApprovalsPage.chargeEditTxt,"125","Enter the charge value");
        chargeApprovalsPage.jsClick(chargeApprovalsPage.editChargeSubmitBtn,"Click on Submit button");
        explicitWait(5);

        /*chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Edit Charge");
        chargeApprovalsPage.ValidateContainsData("",data.trim(),chargeApprovalsPage.transactionTxt.getText().trim());*/
        chargeApprovalsPage.click(chargeApprovalsPage.chrgApprvlNumber,"");
        explicitWait(3);
        chargeApprovalsPage.click(chargeApprovalsPage.activitytab,"");
        chargeApprovalsPage.getRowColNumber("Updated","Pending approval","Updated by user; Charges changed to 125.00");
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"917635","909908"})
    @Test(priority = 1, description = "Charge Approval - 3 dotted menu options for a Waived / Rejected/ Approved")
    public void CA_917635() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("917635");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");

        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectStatus("Approved");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFind();
        explicitWait(10);
        chargeApprovalsPage.click(chargeApprovalsPage.residentDsc,"");
        explicitWait(3);
        String no=chargeApprovalsPage.apprvlNumber.getText().trim();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);

        chargeApprovalsPage.clickApprovedOverFlow();
        chargeApprovalsPage.click(chargeApprovalsPage.chrgApprvlNumber,"");
        explicitWait(3);
        chargeApprovalsPage.clickChDetailsApprovedOverFlow();
        //chargeApprovalsPage.getRowColNumber("Updated","Pending approval","Updated by user; Charges changed to 125.00");

        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");

        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectStatus("Waived");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFind();
        explicitWait(10);
        chargeApprovalsPage.click(chargeApprovalsPage.residentDsc,"");
        explicitWait(3);
          no=chargeApprovalsPage.apprvlNumber.getText().trim();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);

        chargeApprovalsPage.clickApprovedOverFlow();
        chargeApprovalsPage.click(chargeApprovalsPage.chrgApprvlNumber,"");
        explicitWait(3);
        chargeApprovalsPage.clickChDetailsApprovedOverFlow();

        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");

        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectStatus("Rejected");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFind();
        explicitWait(10);
        chargeApprovalsPage.click(chargeApprovalsPage.residentDsc,"");
        explicitWait(3);
          no=chargeApprovalsPage.apprvlNumber.getText().trim();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);

        chargeApprovalsPage.clickApprovedOverFlow();
        chargeApprovalsPage.click(chargeApprovalsPage.chrgApprvlNumber,"");
        explicitWait(3);
        chargeApprovalsPage.clickChDetailsApprovedOverFlow();
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"917778"})
    @Test(priority = 1, description = "Show Related Charge - Verify that option will only be displayed when there are related charges to show")
    public void CA_917778() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("917778");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");

        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectStatus("Pending Approval");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFind();
        explicitWait(10);
        chargeApprovalsPage.click(chargeApprovalsPage.residentDsc, "");
        explicitWait(3);
        String no = chargeApprovalsPage.apprvlNumber.getText().trim();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Add Related Charge");
        chargeApprovalsPage.setAddRelatedCharge();
        explicitWait(8);
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Show Related Charge");
        explicitWait(8);
        chargeApprovalsPage.click(chargeApprovalsPage.createdDateSorter,"clicked");
        explicitWait(2);
        chargeApprovalsPage.click(chargeApprovalsPage.createdDateSorter,"clicked");
        chargeApprovalsPage.ValidateContainsData("Verify the amount",chargeApprovalsPage.chargeAmountTxt.getText().trim(),"110.00");
        chargeApprovalsPage.click(chargeApprovalsPage.EditBtn,"");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"909940"})
    @Test(priority = 1, description = "Charge Approval - Verify that INS Number is a link under Request number column on Charge Approval List table")
    public void CA_909940() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("909940");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        explicitWait(2);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.clickAndSwitchToWindow("Facilities");
        explicitWait(2);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectStatus("Pending approval");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.EnterRequestNumber("IN");
        chargeApprovalsPage.ClickFind();
        explicitWait(5);
        chargeApprovalsPage.moveToElement(chargeApprovalsPage.apprvlNumber);
        chargeApprovalsPage.click(chargeApprovalsPage.apprvlNumber,"inspection number clicked");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
            explicitWait(2);
        inspectionsPage.click(inspectionsPage.cancelChkLst,"cancel button clicked in completion checklist page");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1341372"})
    @Test(priority = 2, description = "Set \"Charge Approvals\" module as the default page in RPF")
    public void CA_1341372() {
        AtuReports.setTestCaseId("1341372");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        explicitWait(2);
        chargeApprovalsPage.setModulesToDefaultPage(chargeApprovalsPage.chargeApprovalDefaultPageButton);
        explicitWait(3);
        chargeApprovalsPage.validateDefaultsPage("Charge Approvals");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);
        explicitWait(5);
        chargeApprovalsPage.validateDefaultsPage("Charge Approvals");
        explicitWait(2);
        leftMenu.verifyDropdownToggle("Dashboard");
        explicitWait(5);
        leftMenu.clickOnDashboardIcon();
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        dashBoardPage.makeDashboardDefaultPage();
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(5);
        dashBoardPage.validateDefaultPage();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2248083"})
    @Test(priority = 2, description = "Verify that the feature refreshes every time Charge Approvals is clicked on the left pane")
    public void CA_2248083() {
        AtuReports.setTestCaseId("2248083");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        explicitWait(2);

        Map<String, Object> data = chargeApprovalsPage.validateChargeApprovalsPage();
        System.out.println("Total Title Count: " + data.get("totalTitleCount"));
        System.out.println("Charge Approval numbers: " + data.get("caNumbers"));

        String no = chargeApprovalsPage.getFirstRowFirstColumnText();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        explicitWait(3);
        String chargeApprovalTotalTitleCount = chargeApprovalsPage.chargeApprovalsCount.getText().trim();
        String actualCount = chargeApprovalTotalTitleCount.replaceAll("\\D+", "");
        chargeApprovalsPage.ValidateContainsData("After searching the "+no+" in the basic search Charge Approvals title count changes and matched with the new count", "1", actualCount);

        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        explicitWait(3);
        data = chargeApprovalsPage.validateChargeApprovalsPage();
        List<String> reqIds = chargeApprovalsPage.getAllChargeApprovalsNumbers();
        boolean equal = reqIds.equals(data.get("caNumbers"));
        chargeApprovalsPage.ValidateContainsData("Charge Approval numbers are exactly equal after refreshing the page", "true", String.valueOf(equal));
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectBuilding("1");
        chargeApprovalsPage.ClickFind();
        explicitWait(5);
        chargeApprovalTotalTitleCount = chargeApprovalsPage.chargeApprovalsCount.getText().trim();
        actualCount = chargeApprovalTotalTitleCount.replaceAll("\\D+", "");
        boolean countsMatch = data.get("totalTitleCount").equals(actualCount);
        chargeApprovalsPage.ValidateContainsData("Title count and actual count should NOT match", "true", String.valueOf(!countsMatch));

        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        explicitWait(3);
        data = chargeApprovalsPage.validateChargeApprovalsPage();
        reqIds = chargeApprovalsPage.getAllChargeApprovalsNumbers();
        equal = reqIds.equals(data.get("caNumbers"));
        chargeApprovalsPage.ValidateContainsData("Charge Approval numbers are exactly equal after refreshing the page", "true", String.valueOf(equal));
        chargeApprovalsPage.clickSortButtonByIndex(2);
        List<String> descenReqIds = chargeApprovalsPage.getAllChargeApprovalsNumbers();
        System.out.println("Descending numbers " + descenReqIds);
        boolean notequal = descenReqIds.equals(reqIds);
        chargeApprovalsPage.ValidateContainsData("Charge Approval numbers are not equal after changing the sorting order", "true", String.valueOf(!notequal));

        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        explicitWait(3);
        data = chargeApprovalsPage.validateChargeApprovalsPage();
        reqIds = chargeApprovalsPage.getAllChargeApprovalsNumbers();
        equal = reqIds.equals(data.get("caNumbers"));
        chargeApprovalsPage.ValidateContainsData("Charge Approval numbers are exactly equal after refreshing the page", "true", String.valueOf(equal));

    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"914441"})
    @Test(priority = 2, description = "Verify Charge Approval list view screen is sorted by default along with all the columns")
    public void CA_914441() {
        AtuReports.setTestCaseId("914441");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);

        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");

        //getting the list of Charge Approval numbers available in the 1st page
        List<Integer> chargeApprovalIds= chargeApprovalsPage.getApprovalIdNumbers();
        //verifying whether the list is in the ascending order by default
        boolean IsAsc = chargeApprovalsPage.isSorted(chargeApprovalIds,"ascending");
        ValidateData("Verify Charge approval Id number are in default ascending order ","true", String.valueOf(IsAsc));
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"917806"})
    @Test(priority = 2, description = "Show Related Charge - Verify that 'Edit' link is only available/displayed only on Pending related charges")
    public void CA_917806() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("917806");


        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");

        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFilter();
        chargeApprovalsPage.SelectStatus("Pending approval");
        chargeApprovalsPage.EnterRequestNumber("IN");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.ClickFind();
        explicitWait(10);
        chargeApprovalsPage.click(chargeApprovalsPage.residentDsc,"");
        explicitWait(3);
        String no=chargeApprovalsPage.apprvlNumber.getText().trim();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Show Related Charge");
        explicitWait(4);


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"917862","917864"})
    @Test(priority = 2, description = "Show Related Charge - Verify that if the edited related charge triggers any of the approval rules, pending related charge will undergo the approval workflow")
    public void CA_917862() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("917862");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "104 - John Redmond", "Bedroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number " + no);

        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Maint tech 1");
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.addTimeWorkSelectTechnician("MSR User");
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Maint tech 1");
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.addTimeWorkSelectTechnician("MSR User");
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("Yes");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        explicitWait(5);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();

        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        explicitWait(5);
        chargeApprovalsPage.clickOverFlow();
        explicitWait(5);
        chargeApprovalsPage.selectAction("Add Related Charge");
        chargeApprovalsPage.PopulateAddRelatedCharge();
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        chargeApprovalsPage.clickOverFlow();
        explicitWait(5);
        chargeApprovalsPage.selectAction("Show Related Charge");
        String num =  chargeApprovalsPage.clickFirstPendingApprovalAndStoreNumber();
        explicitWait(5);
        chargeApprovalsPage.moveToElement(chargeApprovalsPage.realatedChargeEditTxt);
        chargeApprovalsPage.realatedChargeEditTxt.clear();
        chargeApprovalsPage.sendKeys(chargeApprovalsPage.realatedChargeEditTxt,"1000","Enter the charge value");
        chargeApprovalsPage.jsClick(chargeApprovalsPage.editChargeApprovalsRelatedChargeSubmitButton,"Click on Submit button");
        explicitWait(5);

        chargeApprovalsPage.click(chargeApprovalsPage.relatedChargesCloseButton,"Clicked close");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        chargeApprovalsPage.selectUnitNumber("Approval Number", num);
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.chrgApprvlNumber,"");
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.activitytab,"");
        explicitWait(5);
        Assert.assertEquals(chargeApprovalsPage.approvalHistoryAmountTxt.getText().trim(), "$1000.00");
        Assert.assertEquals(chargeApprovalsPage.approvalHistoryStatus.getText().trim(), "Pending approval");

        Assert.assertTrue( chargeApprovalsPage.verifyUpdatedApprovalHistoryEntry( "[Regional Property Manager]", "automation rpf", "1000.00"), "Updated approval history entry not found" );

        // 917864
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        chargeApprovalsPage.selectUnitNumber("Request Number", no);
        explicitWait(5);
        chargeApprovalsPage.clickOverFlow();
        explicitWait(5);
        chargeApprovalsPage.selectAction("Add Related Charge");
        chargeApprovalsPage.PopulateAddRelatedChargeCustomAmt("10");
        chargeApprovalsPage.clickOverFlow();
        explicitWait(5);
        chargeApprovalsPage.selectAction("Show Related Charge");
        String num1 =  chargeApprovalsPage.clickFirstPendingApprovalAndStoreNumber();
        explicitWait(5);
        chargeApprovalsPage.moveToElement(chargeApprovalsPage.realatedChargeEditTxt);
        chargeApprovalsPage.realatedChargeEditTxt.clear();
        chargeApprovalsPage.sendKeys(chargeApprovalsPage.realatedChargeEditTxt,"10","Enter the charge value");
        chargeApprovalsPage.jsClick(chargeApprovalsPage.editChargeApprovalsRelatedChargeSubmitButton,"Click on Submit button");
        explicitWait(5);

        chargeApprovalsPage.click(chargeApprovalsPage.relatedChargesCloseButton,"Clicked close");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        chargeApprovalsPage.selectUnitNumber("Approval Number", num1);
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.chrgApprvlNumber,"");
        explicitWait(5);
        chargeApprovalsPage.click(chargeApprovalsPage.activitytab,"");
        explicitWait(5);
        Assert.assertEquals(chargeApprovalsPage.approvalHistoryAmountTxt.getText().trim(), "$10.00");
        Assert.assertEquals(chargeApprovalsPage.approvalHistoryStatus.getText().trim(), "Approved");
        Assert.assertTrue( chargeApprovalsPage.verifyUpdatedApprovalHistoryEntry( "[Regional Property Manager]", "automation rpf", "1000.00"), "Updated approval history entry not found" );

    }

}