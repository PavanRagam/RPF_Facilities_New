package com.rp.facilities.scripts;

import com.rp.automation.framework.annotations.AzureTestCaseId;
import com.rp.automation.framework.reports.AtuReports;
import com.rp.facilities.base.BasePage;
import com.rp.facilities.base.BaseTest;
import com.rp.facilities.pages.*;
import org.testng.annotations.Test;

import java.text.ParseException;

import static com.rp.automation.framework.webdriver.Page.explicitWait;

public class CalendarTests extends BaseTest {

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063797"})
    @Test(priority = 1, description = "Schedule a Priority 3 Service Request with no assignment")
    public void CAL_1063797() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063797");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        CalendarPage calendarPage = getPageFactory().getPageObject(CalendarPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createNewServiceRequest("1", name2, "Flooring", "Sub floor", "Water seeping through subfloor", "3 - High");
        serviceRequestsPage.advanceFilterByPriority("3 - High");
        serviceRequestsPage.findByPriority("3 - High");
        String[] srDetail = serviceRequestsPage.editServiceRequest();
        serviceRequestsPage.verifyScheduledDateTimeIsDisplayed();
        serviceRequestsPage.validateActivityTab(prodDtFormat);
        leftMenu.clickOnSRIcon();
        leftMenu.clickOnCalendarIcon();
        calendarPage.goToUnassignedSrScheduledDate(srDetail);
        calendarPage.validateUnassignedDataInLegendSection(srDetail);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063800"})
    @Test(priority = 1, description = "Schedule and assign a Priority 1 Service Request")
    public void CAL_1063800() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063800");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        CalendarPage calendarPage = getPageFactory().getPageObject(CalendarPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createSrWithAssignedTo("2", "206 - Sarah Davis", "Doors and locks", "Interior door", "Int door damaged/broken", "1 - Emergency");
        serviceRequestsPage.advanceFilterByPriority("1 - Emergency");
        serviceRequestsPage.findAssignedToSrByPriority("1 - Emergency");
        explicitWait(5);
        String[] srDetail = serviceRequestsPage.editServiceRequest();
        serviceRequestsPage.verifyScheduledDateTimeIsDisplayed();
        serviceRequestsPage.validateActivityTab(prodDtFormat);
        leftMenu.clickOnSRIcon();
        leftMenu.clickOnCalendarIcon();
        //leftMenu.clickAndSwitchToLeftMenu("Calendar");
        calendarPage.goToAssignedSrScheduledDate(srDetail);
        calendarPage.validateAssignedDataInLegendSection(srDetail);
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1052374"})
    @Test(priority = 1, description = "Bulk assign tasks from Calendar")
    public void Cal_1052374() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1052374");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", name2, "Bedroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("SR" + no);
        serviceRequestsPage.Wait();
        serviceRequestsPage.Wait();
        leftMenu.clickOnSRIcon();
        //leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", name2, "Bedroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no1 = serviceRequestsPage.requestNumber();
        System.out.println("SR" + no1);
        explicitWait(5);
        leftMenu.clickOnSRIcon();
        leftMenu.clickOnCalendarIcon();

        CalendarPage calendarPage = getPageFactory().getPageObject(CalendarPage.class);
        calendarPage.sleep();
        calendarPage.Wait();
        calendarPage.ClickBulkAction();
        calendarPage.selectCheckbox(no);
        calendarPage.selectCheckbox(no1);
        explicitWait(2);
        calendarPage.ClickAssignButton();
        calendarPage.sleep();
        calendarPage.selectAsideWorkGroup("Maint tech 2");
       calendarPage.selectAsideWorkGroup("Maint tech 2");
        calendarPage.selectAsideTechnician(techSmith);
        calendarPage.selectAsideTechnician(techSmith);
        calendarPage.ClickAssignTechButton();
        calendarPage.sleep();
        explicitWait(10);
        calendarPage.VerifyTechnician(no, techSmith);
        calendarPage.VerifyTechnician(no1, techSmith);


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1052371","1052366"})
    @Test(priority = 1, description = "Complete the service request from Calendar")
    public void Cal_1052371() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1052371");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createNewServiceRequest("1", name1, "Flooring", "Sub floor", "Water seeping through subfloor", "3 - High");
        //serviceRequestsPage.clickToast();
        //serviceRequestsPage.sortServiceRequest();
        String srNo = serviceRequestsPage.getSrNumber();

        serviceRequestsPage.selectUnitNumber("Request Number", srNo);
        serviceRequestsPage.clickUnit();

        String no1 = serviceRequestsPage.EnterScheduleDate();
        //String no1 = serviceRequestsPage.requestNumber();

        System.out.println("np" + no1);
        serviceRequestsPage.sleep();
        leftMenu.clickAndSwitchToLeftMenu("Calendar");
        leftMenu.waitForPageLoad();
        leftMenu.Wait();
        CalendarPage calendarPage = getPageFactory().getPageObject(CalendarPage.class);
        calendarPage.completeSR(no1,srNo);
        serviceRequestsPage.jsClick(serviceRequestsPage.addLnk,"");
        calendarPage.sleep();
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWork("Service action *", "Re-leveled foundation");
        serviceRequestsPage.addTimeWorkSelectTechnician(technicianName);
        serviceRequestsPage.addTimeWork("Service category *", "Flooring");
        serviceRequestsPage.addTimeWork("Service item *", "Carpet");
        serviceRequestsPage.addTimeWork("Service action *", "Cleaned carpet");
        serviceRequestsPage.sendKeys(serviceRequestsPage.addTimeNotesText,"Auto","");
        serviceRequestsPage.sendKeys(serviceRequestsPage.hoursEditText,"1","");
        serviceRequestsPage.sendKeys(serviceRequestsPage.minutesEditText,"0","");
        serviceRequestsPage.scrollDown();
        serviceRequestsPage.jsClick(serviceRequestsPage.submittedEditButton, "click on Submit button");

//        serviceRequestsPage.moveToElement(serviceRequestsPage.inventoryChk);
//        serviceRequestsPage.jsClick(serviceRequestsPage.inventoryChk,"click check box");
//        serviceRequestsPage.sleep();

        // String no=calendarPage.ClickCompleteAction();
        calendarPage.ClickCompleteSubmit();
        calendarPage.verifyToastMessage("Request completed!");
        calendarPage.sleep();
        calendarPage.ClickClose();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.validateCompleteStatus("Completed This Month");

        serviceRequestsPage.selectUnitNumber("Request Number", srNo);
        serviceRequestsPage.VerifyStatus("Complete");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1052372","1052368"})
    @Test(priority = 1, description = "Complete a Make Ready SR Task from Calendar")
    public void Cal_1052372() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1052372");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        //MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        explicitWait(2);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
//        makeReadyBoardPage.clickMakeReadyButton();
//        makeReadyBoardPage.createMakeReady("4", "408", "Y");
//        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
//        makeReadyBoardPage.searchBasic("4-408");

        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit ,"Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);

        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptions();
        makeReadyBoardPage.selectAction("View Task Details");
        makeReadyBoardPage.addTimeWorkedToIns("no");
        explicitWait(3);
        makeReadyBoardPage. clickMakeReadyBoard();
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.selectAction("Edit Schedule");
        String no=makeReadyBoardPage.editSchedule("NA");
        makeReadyBoardPage.sleep();
        leftMenu.clickAndSwitchToLeftMenu("Calendar");
        leftMenu.waitForPageLoad();
        leftMenu.Wait();
        CalendarPage calendarPage = getPageFactory().getPageObject(CalendarPage.class);
        calendarPage.completeMR(no,building + "-" + sUnit);

        //String no=calendarPage.ClickCompleteAction();
        calendarPage.ClickCompleteSubmit();
        calendarPage.verifyToastMessage("Request completed!");
        calendarPage.sleep();
        calendarPage.ClickClose();
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.verifyFieldValues("Completed",4);

    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1052373","1052367"})
    @Test(priority = 1, description = "Complete the inspection from Calendar - Checklist Items are responded")
    public void Cal_1052373() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1052373");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);

        inspectionsPage.createInspection("Unit Inspection", "Standard", "HVAC Inspection", "1", "102", "Once");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.ClickCheckListName();
        String location = inspectionsPage.getLocation();
        inspectionsPage.clickComments();
        inspectionsPage.ClickSaveCheckList();
        inspectionsPage.clickOnInsHyperLink();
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
        CalendarPage calendarPage = getPageFactory().getPageObject(CalendarPage.class);
        calendarPage.completeIns(insNumber,location);
//        inspectionsPage.completeInsResponse();
        calendarPage.ClickCompleteInsSubmit();
        calendarPage.verifyToastMessage("Inspection has been Completed!");
        calendarPage.sleep();
        calendarPage.ClickClose();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        calendarPage.sleep();
        inspectionsPage.VerifyStatus(insNumber);
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"974914"})
    @Test(priority = 1, description = "Edit request on Service Request > Calendar View - Populate/Change Schedule start date and time")
    public void CAL_974914() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("974914");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        CalendarPage calendarPage = getPageFactory().getPageObject(CalendarPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createNewServiceRequest("1", name2, "Flooring", "Sub floor", "Water seeping through subfloor", "3 - High");
        serviceRequestsPage.advanceFilterByPriority("3 - High");
        serviceRequestsPage.findByPriority("3 - High");
        String[] srDetail = serviceRequestsPage.editServiceRequest();
        leftMenu.clickAndSwitchToLeftMenu("Calendar");
        calendarPage.changeScheduledDateTimeFromCalendar(srDetail,"today",serviceRequestsPage.getFutureDate(dtFormat,1),"08:00 am - 10:00 am",1,serviceRequestsPage.getDateToday("EEEE, MMMM d, yyyy"),"04:00 pm - 06:00 pm (120 minutes)","changeDateTime","changeDateTime");
        calendarPage.changeScheduledDateTimeFromCalendar(srDetail,"future",serviceRequestsPage.getFutureDate(dtFormat,2),"10:00 am - 12:00 pm",1,serviceRequestsPage.getFutureDate("EEEE, MMMM d, yyyy",1),"08:00 am - 10:00 am (120 minutes)","na","na");
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1034569"})
    @Test(priority = 1, description = "Edit request on Service Request > Calendar View - Populate/Change Schedule start date ONLY")
    public void CAL_1034569() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1034569");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        CalendarPage calendarPage = getPageFactory().getPageObject(CalendarPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createNewServiceRequest("1", name2, "Flooring", "Sub floor", "Water seeping through subfloor", "3 - High");
        serviceRequestsPage.advanceFilterByPriority("3 - High");
        serviceRequestsPage.findByPriority("3 - High");
        String[] srDetail = serviceRequestsPage.editServiceRequest();
        leftMenu.clickAndSwitchToLeftMenu("Calendar");
        calendarPage.changeScheduledDateTimeFromCalendar(srDetail,"today",serviceRequestsPage.getFutureDate(dtFormat,1),"08:00 am - 10:00 am",1,serviceRequestsPage.getDateToday("EEEE, MMMM d, yyyy"),"04:00 pm - 06:00 pm (120 minutes)","changeDate","changeDate");
        calendarPage.changeScheduledDateTimeFromCalendar(srDetail,"future",serviceRequestsPage.getFutureDate(dtFormat,2),"10:00 am - 12:00 pm",1,serviceRequestsPage.getFutureDate("EEEE, MMMM d, yyyy",1),"08:00 am - 10:00 am (120 minutes)","na","na");
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1034577"})
    @Test(priority = 1, description = "Edit request on Service Request > Calendar View - Populate/Change Schedule start time ONLY")
    public void CAL_1034577() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1034577");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        CalendarPage calendarPage = getPageFactory().getPageObject(CalendarPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createNewServiceRequest("1", name2, "Flooring", "Sub floor", "Water seeping through subfloor", "3 - High");
        serviceRequestsPage.advanceFilterByPriority("3 - High");
        serviceRequestsPage.findByPriority("3 - High");
        String[] srDetail = serviceRequestsPage.editServiceRequest();
        explicitWait(3);
        leftMenu.clickOnCalendarIcon();
        //leftMenu.clickAndSwitchToLeftMenu("Calendar");
        calendarPage.changeScheduledDateTimeFromCalendar(srDetail,"today",serviceRequestsPage.getFutureDate(dtFormat,1),"08:00 am - 10:00 am",1,serviceRequestsPage.getDateToday("EEEE, MMMM dd, yyyy"),"04:00 pm - 06:00 pm (120 minutes)","changeTime","changeTime");
        calendarPage.changeScheduledDateTimeFromCalendar(srDetail,"today",serviceRequestsPage.getFutureDate(dtFormat,2),"10:00 am - 12:00 pm",1,serviceRequestsPage.getFutureDate("EEEE, MMMM dd, yyyy",1),"08:00 am - 10:00 am (120 minutes)","na","na");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1477220"})
    @Test(priority = 2, description = "Set \"Calendar View\" module as the default page in RPF")
    public void CAL_1477220() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1477220");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Calendar");
        CalendarPage calendarPage = getPageFactory().getPageObject(CalendarPage.class);
        calendarPage.setModulesToDefaultPage(calendarPage.calendarDefaultPageButton);
        calendarPage.validateDefaultsPage("Calendar");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(3);
        calendarPage.validateDefaultsPage("Calendar");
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

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1364270"})
    @Test(priority = 2, description = "Bulk assign multiple SR tasks")
    public void CAL_1364270() {
        AtuReports.setTestCaseId("1364270");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Calendar");
        CalendarPage calendarPage = getPageFactory().getPageObject(CalendarPage.class);
        calendarPage.validateDefaultsPage("Calendar");
        explicitWait(2);
        calendarPage.ClickBulkAction();
        calendarPage.ClickMakeReadyTab();
        explicitWait(5);
        calendarPage.processSelection( 1,"","","Assign technician Panel");
        explicitWait(3);
        calendarPage.processSelection( 2,"","Any technician","WORKGROUP");
        explicitWait(3);
        // For technician validation, the user needs to select both work group and  technician, But in the Make Ready panel will display only the technician name.
        calendarPage.processSelection( 2,"Adam Smith","Any technician","TECHNICIAN");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1364269"})
    @Test(priority = 2, description = "Bulk assign multiple service requests")
    public void CAL_1364269() {
        AtuReports.setTestCaseId("1364269");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Calendar");
        CalendarPage calendarPage = getPageFactory().getPageObject(CalendarPage.class);
        calendarPage.validateDefaultsPage("Calendar");
        explicitWait(2);
        calendarPage.ClickBulkAction();
        calendarPage.ClickServiceReqtTab();
        explicitWait(5);
        calendarPage.processSelection( 1,"","","Assign technician Panel");
        explicitWait(3);
        calendarPage.processSelection( 2,"","Any technician","WORKGROUP");
        explicitWait(3);
        // For technician validation, the user needs to select both work group and  technician, But in the Make Ready panel will display only the technician name.
        calendarPage.processSelection( 2,"Adam Smith","Any technician","TECHNICIAN");

    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1341365"})
    @Test(priority = 2, description = "Filter the current month using Work group and Assigned To")
    public void CAL_1341365() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1341365");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        CalendarPage calendarPage = getPageFactory().getPageObject(CalendarPage.class);
        BasePage basepage = getPageFactory().getPageObject(CalendarPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAllenHeights);
        leftMenu.clickAndSwitchToLeftMenu("Calendar");
        explicitWait(5);
        String wg= "General labor";
        String assignedTo="Raine Sydnor the Third";
        calendarPage.selectDropDown(calendarPage.workgroupDropdown,calendarPage.workgroupDropdownOptions,wg);
        calendarPage.keyBoardEvents("TAB");
        calendarPage.scrollDown();
        explicitWait(8);
        calendarPage.click(calendarPage.srCalEvent.get(0),"clicked on first event");
        explicitWait(8);
        calendarPage.click(calendarPage.editBtn,"clicked on edit button");
        explicitWait(8);
        calendarPage.scrollToElement(calendarPage.editSrSkillText);
        String actualSkill = calendarPage.editSrSkillText.getText().trim();
        basepage.ValidateContainsData("Workgroup/Skill dropdown value matches selected option",wg,actualSkill);
        calendarPage.click(calendarPage.editSrCancelBtn,"clicked on cancel");
        explicitWait(8);
        calendarPage.selectDropDown(calendarPage.assignedToDropdown,calendarPage.assignedToDropdownOptions,assignedTo);
        explicitWait(5);
        calendarPage.keyBoardEvents("TAB");
        explicitWait(3);
        calendarPage.click(calendarPage.srCalEvent.get(0),"clicked on first event");
        explicitWait(8);
        calendarPage.click(calendarPage.editBtn,"clicked on edit button");
        explicitWait(8);
        calendarPage.scrollToElement(calendarPage.editSrLocalTechnicianText);
        String actualtechnician = calendarPage.editSrLocalTechnicianText.getText().trim();
        basepage.ValidateContainsData("technician value matches selected option",assignedTo,actualtechnician);
        calendarPage.click(calendarPage.editSrCancelBtn,"clicked on cancel");
        explicitWait(8);
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1364271"})
    @Test(priority = 2, description = "Bulk assign multiple inspections")
    public void CAL_1364271() {
        AtuReports.setTestCaseId("1364271");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Calendar");
        CalendarPage calendarPage = getPageFactory().getPageObject(CalendarPage.class);
        calendarPage.validateDefaultsPage("Calendar");
        explicitWait(2);
        calendarPage.ClickBulkAction();
        calendarPage.ClickInspectionTab();
        explicitWait(5);
        calendarPage.processSelection( 2,"Adam Smith","Any technician","INSPECTION");


    }


}
