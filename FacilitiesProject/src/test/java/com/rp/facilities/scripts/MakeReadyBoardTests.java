package com.rp.facilities.scripts;

import com.rp.automation.framework.annotations.AzureTestCaseId;
import com.rp.automation.framework.reports.AtuReports;
import com.rp.automation.framework.util.DBUtil;
import com.rp.automation.framework.webdriver.Page;
import com.rp.facilities.base.BasePage;
import com.rp.facilities.base.BaseTest;
import com.rp.facilities.pages.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.testng.annotations.Test;

import javax.xml.validation.Validator;
import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import static com.rp.automation.framework.webdriver.Page.explicitWait;

public class MakeReadyBoardTests extends BaseTest {

    public String prop="Anderson Creek";
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"843319"})
    @Test(priority = 1, description = "Create a make ready for renovation on a vacant unit - Building On")
    public void MRB_843319() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("843319");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        DeleteRecords(armStrong);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit,"Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.clickMakeReadyUnit("Yes");
        makeReadyBoardPage.clickMakeReadyBoard();


       /* makeReadyBoardPage.addTimeWorked();
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.verifyStatus("Completed");
        makeReadyBoardPage.clickOverFlowTask();
        makeReadyBoardPage.clickOverFlow("Yes");
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");
        makeReadyBoardPage.verifyNoRecord();*/
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"2154826"})
    @Test(priority = 2, description = "[CENTRALIZED MR] Export to Excel Unit Make Ready on Completed > Make Ready Board")
    public void MRB_2154826() throws Exception {
        AtuReports.setTestCaseId("2154826");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoPropertiesFromMultipleProperites();
        explicitWait(3);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        String path = System.getProperty("user.dir") + File.separator + "\\temp";
        File file=new File(path);
        deleteUnZippedfolder(path);
        try {
            deleteZipFile(file, "Active");
        }
        catch (Exception e)
        {

        }
        explicitWait(4);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk,"");
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(2);
        makeReadyBoardPage.clickCompletedTab();
        explicitWait(3);
        String x = makeReadyBoardPage.unitViewCount.getText();
        String substringToRemove = "Unit View (";
        String substringToRemove1 = ")";
        String newString = x.replace(substringToRemove, "").trim();
        newString = newString.replace(substringToRemove1, "").trim();
        System.out.println(newString);
        System.out.println("count" + newString);
        makeReadyBoardPage.click(makeReadyBoardPage.excelBtn, "");
        explicitWait(5);
        System.out.println("Excel button got clicked");
        int count = verificationOfData("Completed Make Ready Board (Unit View).xlsx");
        System.out.println("excel" + count);
        makeReadyBoardPage.ValidateData("Verify the Count matched excel to the application",newString, String.valueOf(count));
        deleteUnZippedfolder(path);
        try {
            deleteZipFile(file, "Active");
        }
        catch (Exception e)
        {

        }
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"2154824"})
    @Test(priority = 2, description = "[CENTRALIZED MR] Export to Excel Unit Make Ready on Active > Make Ready Board")
    public void MRB_2154824() throws Exception {
        AtuReports.setTestCaseId("2154824");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoPropertiesFromMultipleProperites();
        explicitWait(3);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        String path = System.getProperty("user.dir") + File.separator + "\\temp";
        File file=new File(path);
        deleteUnZippedfolder(path);
        try {
            deleteZipFile(file, "Active");
        }
        catch (Exception e)
        {

        }
        explicitWait(4);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk,"");
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(2);
        explicitWait(3);
        String x = makeReadyBoardPage.unitViewCount.getText();
        String substringToRemove = "Unit View (";
        String substringToRemove1 = ")";
        String newString = x.replace(substringToRemove, "").trim();
        newString = newString.replace(substringToRemove1, "").trim();
        System.out.println(newString);
        System.out.println("count" + newString);
        makeReadyBoardPage.click(makeReadyBoardPage.excelBtn, "");
        explicitWait(5);
        int count = verificationOfData("Active Make Ready Board (Unit View).xlsx");
        System.out.println("excel" + count);
        makeReadyBoardPage.ValidateData("Verify the Count matched excel to the application",newString, String.valueOf(count));
        deleteUnZippedfolder(path);
        try {
            deleteZipFile(file, "Active");
        }
        catch (Exception e)
        {

        }
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1445507"})
    @Test(priority = 1, description = "Create a make ready for an occupied unit")
    public void MRB_1445507() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1445507");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit,"N");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);

        makeReadyBoardPage.clickMakeReadyUnit("No");
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.click(makeReadyBoardPage.unitLink,"");
        explicitWait(7);
        makeReadyBoardPage.click(makeReadyBoardPage.editOverFlowIcon,"Click on Over Flowicon");
        makeReadyBoardPage.selectAction("Edit Unit Details");
        makeReadyBoardPage.SelectMoveOutDate();
        //makeReadyBoardPage.EditUnitDetails();
      // makeReadyBoardPage. click(makeReadyBoardPage.editUnitSaveBtn, "Click on Save button");
        makeReadyBoardPage.clickMakeReadyBoard();
        DeleteRecords(armStrong);

        // makeReadyBoardPage.addTimeWorked();
      /*  makeReadyBoardPage.clickOverFlow("Yes");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.verifyStatus("Completed");
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.clickOverFlowTask();
        makeReadyBoardPage.clickOverFlow("Yes");
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");
        makeReadyBoardPage.verifyNoRecord();*/

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"848646"})
    @Test(priority = 1, description = "Complete SR Task from the Task card with no required actions - Move-out date is past date")
    public void MRB_848646() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("848646");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit,"Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptions();
        makeReadyBoardPage.selectAction("Complete Task");
        makeReadyBoardPage.ClickSubmitTask();
        makeReadyBoardPage.ClickCompletedTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptionsSingleTask();
        makeReadyBoardPage.selectAction("View Task Details");
        makeReadyBoardPage.clickActivity();
        makeReadyBoardPage.Wait();
        makeReadyBoardPage.verifyCompleteRecord("Completed");
        makeReadyBoardPage.Wait();
        DeleteRecords(armStrong);

        /*leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.addTimeWorked();
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.verifyStatus("Completed");
        makeReadyBoardPage.clickOverFlowTask();
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");*/

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1445510","1643714"})
    @Test(priority = 1, description = "Assign SR Task from the Task card to Work group and technician")
    public void MRB_1445510() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1445510");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit,"Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptions();
        makeReadyBoardPage.selectAction("Assign Task");
        makeReadyBoardPage.ClickAssignTask("Maint tech 1","MSR User","N");


        DeleteRecords(armStrong);

       /* makeReadyBoardPage.addTimeWorked();
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.verifyStatus("Completed");
        makeReadyBoardPage.clickOverFlowTask();
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");
        makeReadyBoardPage.verifyNoRecord();*/

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"843319"})
    @Test(priority = 1, description = "Create a make ready for renovation on a vacant unit - Building On")
    public void MRB_8433190() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("843319");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.createMakeReady(building, unit,"Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.clickMakeReadyUnit("Yes");
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.addTimeWorked();
        makeReadyBoardPage.clickOverFlow("Yes");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.verifyStatus("Completed");
        makeReadyBoardPage.clickOverFlowTask();
        makeReadyBoardPage.clickOverFlow("Yes");
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1445511"})
    @Test(priority = 1, description = "Complete a make ready unit using Complete All tasks option - No Inspection")
    public void MRB_1445511() throws InterruptedException , ParseException{
        AtuReports.setTestCaseId("1445511");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameGarden);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        makeReadyBoardPage.clickMakeReadyButton();
        explicitWait(2);

          String x=  makeReadyBoardPage.selectValueDropDown(makeReadyBoardPage.unitIdDropDown,makeReadyBoardPage.unitIDDropDownOptions);
       // makeReadyBoardPage.unitIdDropDown.click();
        makeReadyBoardPage.scrollToBottomOfPage();
        makeReadyBoardPage.makeReadyNotesTxt.click();
        makeReadyBoardPage.scrollToTopOfPage();
      makeReadyBoardPage.selectDropDown(makeReadyBoardPage.unitIdDropDown,makeReadyBoardPage.unitIDDropDownOptions,x);
//        makeReadyBoardPage.returnUnit("occupiedUnit");
        explicitWait(2);
        String unit = makeReadyBoardPage.unitIdDropDown.getText().split("-")[0].trim();
        makeReadyBoardPage.createMakeReadyWoutBuilding(unit,"N");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(unit);
        makeReadyBoardPage.clickMakeReadyUnit("No");
        makeReadyBoardPage.clickMakeReadyBoard();
        //makeReadyBoardPage.addTimeWorked();
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.searchBasic(unit);
        makeReadyBoardPage.verifyNoRecord();
        /*makeReadyBoardPage.clickCompletedTab();
        makeReadyBoardPage.searchBasic("1-104");
        makeReadyBoardPage.verifyFieldValues();*/


                /*searchBasic("1-104");
        makeReadyBoardPage.verifyStatus("Completed");
        makeReadyBoardPage.clickOverFlowTask();
        makeReadyBoardPage.clickOverFlow();
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");*/

    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1446689"})
    @Test(priority = 1, description = "Complete a make ready unit using Complete unit option - No Inspection")
    public void MRB_1446689() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1446689");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        DeleteRecords(armStrong);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "N");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.clickMakeReadyUnit("No");
        makeReadyBoardPage.clickMakeReadyBoard();
            //makeReadyBoardPage.addTimeWorked();
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
       /* makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.verifyStatus("Completed");
        makeReadyBoardPage.clickOverFlowTask();
        makeReadyBoardPage.clickOverFlow("Yes");
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");*/
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.verifyNoRecord();


    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1445677"})
    @Test(priority = 1, description = "Reactivate make ready where unit is not yet occupied")
    public void MRB_1445677() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1445677");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        DeleteRecords(anderson);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit,"N");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.clickMakeReadyUnit("No");
        makeReadyBoardPage.clickMakeReadyBoard();
        //makeReadyBoardPage.addTimeWorked();
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
            String firstSRrecord =  makeReadyBoardPage.selectSRRecords();
        /*makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.verifyStatus("Completed");
        makeReadyBoardPage.clickOverFlowTask();
        makeReadyBoardPage.clickOverFlow("Yes");
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");
        makeReadyBoardPage.verifyNoRecord();*/
        makeReadyBoardPage.clickCompletedTab();
        makeReadyBoardPage.clickCompleted(building , unit,firstSRrecord);
       // makeReadyBoardPage.sortByMoveOutDate();
        makeReadyBoardPage.clickOverFlow("reActivate");
        makeReadyBoardPage.selectAction("Re-Activate Unit");
        makeReadyBoardPage.clickActiveUnit();
        makeReadyBoardPage.Wait();
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.clickUnitLink();
        makeReadyBoardPage.clickReactivateActivity();
        makeReadyBoardPage.verifyReActivateRecord("Re-opened");

        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.Wait();
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063483"})
    @Test(priority = 1, description = "Cancel an SR Task")
    public void MRB_1063483() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063483");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];

        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);

        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptions();
        makeReadyBoardPage.selectAction("View Task Details");
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.click(makeReadyBoardPage.timeWorkedTab,"click on Time Worked Tab");
        makeReadyBoardPage.VerifyText(makeReadyBoardPage.noItemsTimeWorkText);

        makeReadyBoardPage.click(makeReadyBoardPage.inventoryTab,"click on Inventory Tab");
        makeReadyBoardPage.VerifyText(makeReadyBoardPage.noItemsInventoryText);
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.selectAction("Cancel Task");
        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.reasonCancelledDropDown,makeReadyBoardPage.reasonCancelledDropDownOptions,"Duplicate request");
        makeReadyBoardPage.click(makeReadyBoardPage.submitCancelRequestButton,"Click on Submit Button");
        makeReadyBoardPage.verifyToastMessage("Cancelled!");
        makeReadyBoardPage.verifyFieldValues("Canceled",4);
        makeReadyBoardPage.addTimeWorked();
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.searchBasic(building + "-" + unit);
       /* makeReadyBoardPage.clickOverFlowTask();
        makeReadyBoardPage.clickOverFlow("Yes");
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");*/
        makeReadyBoardPage.verifyNoRecord();
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063485"})
    @Test(priority = 1, description = "Cancel an SR task with Time worked")
    public void MRB_1063485() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063485");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);

        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptions();
        makeReadyBoardPage.selectAction("View Task Details");
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.click(makeReadyBoardPage.timeWorkedTab,"click on Time Worked Tab");
        makeReadyBoardPage.VerifyText(makeReadyBoardPage.noItemsTimeWorkText);

        makeReadyBoardPage.click(makeReadyBoardPage.addTimeLnk,"Click on Add Time");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        serviceRequestsPage.addTimeWork(group,"Any technician");
        serviceRequestsPage.addTimeWork("Service action *","Carpet cleaned");
        serviceRequestsPage.addTimeWorkSelectTechnician(technicianName);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("No");
        serviceRequestsPage.validateTimeWorkedGrid(technicianName);

        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.selectAction("Cancel Task");
        makeReadyBoardPage.verifyToastMessage("Time worked entry already added!");

        //Re-Navigate to Time Worked Tab:

        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptions();
        makeReadyBoardPage.selectAction("View Task Details");
        makeReadyBoardPage.sleep();

        //Delete the Added Time worked Entry
        makeReadyBoardPage.click(makeReadyBoardPage.timeWorkedTab,"click on Time Worked Tab");
        serviceRequestsPage.EditTimeWork("Delete");
        serviceRequestsPage.jsClick(serviceRequestsPage.deleteAddTime,"Click on Delete");
        serviceRequestsPage.verifyToastMessage("Time entry deleted!");

        //Complete all the Tasks and Complete Unit
        makeReadyBoardPage.clickMakeReadyBoard();
        //makeReadyBoardPage.addTimeWorked();
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        /*makeReadyBoardPage.clickOverFlowTask();
        makeReadyBoardPage.clickOverFlow("Yes");
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");*/
        makeReadyBoardPage.verifyNoRecord();
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063487"})
    @Test(priority = 1, description = "Cancel an SR task with Inventory used")
    public void MRB_1063487() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063487");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);


        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Inventory");
        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);

        String nSN="00";
        String serialNumber="00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
            nSN= inventoryPage.addInventory("Whirlpool","White","Square Yard","WH1","Flooring","Sub floor","5150.000 - Advertising","Y","N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);

        inventoryPage.editInventory("Quantity On-Hand");
        serialNumber=inventoryPage.quantityOnHand("Y");
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building+"-"+unit);

        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptions();
        makeReadyBoardPage.selectAction("View Task Details");
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.click(makeReadyBoardPage.inventoryTab,"click on inventory tab");
        makeReadyBoardPage.VerifyText(makeReadyBoardPage.noItemsInventoryText);
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.jsClick(makeReadyBoardPage.addInventoryButton,"Click on add inventory");
        makeReadyBoardPage.addInventory(nSN);
        explicitWait(6);
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.selectAction("Cancel Task");
        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.reasonCancelledDropDown,makeReadyBoardPage.reasonCancelledDropDownOptions,"Duplicate Request");
        makeReadyBoardPage.click(makeReadyBoardPage.submitCancelRequestButton,"");
        makeReadyBoardPage.verifyToastMessage("The service request has time/parts defined and cannot be cancelled.");

        makeReadyBoardPage.click(makeReadyBoardPage.cancelRequestButton,"Click on cancel");

        //Re-Navigate to inventory Tab:

        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptions();
        makeReadyBoardPage.selectAction("View Task Details");
        makeReadyBoardPage.sleep();

        //Delete the Added Inventory record
        makeReadyBoardPage.click(makeReadyBoardPage.inventoryTab,"click on Inventory Tab");
        makeReadyBoardPage.DeleteInventory();
        makeReadyBoardPage.sleep();

        //Complete all the Tasks and Complete Unit
        makeReadyBoardPage.clickMakeReadyBoard();
      //  makeReadyBoardPage.addTimeWorked();
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.searchBasic(building+"-"+unit);
      /*  makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");*/
        makeReadyBoardPage.verifyNoRecord();
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063488"})
    @Test(priority = 1, description = "Cancel an Inspection task")
    public void  MRB_1063488() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063488");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        String building = "2";
        String unit = "09";
        makeReadyBoardPage.createDesiredMakeReady(building,unit);
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createInsMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.click(makeReadyBoardPage.overFlowHVACTaskIcon,"");
        makeReadyBoardPage.selectAction("Cancel Task");
        makeReadyBoardPage.click(makeReadyBoardPage.cancelInspectionButton,"Click on Submit Button");
        makeReadyBoardPage.verifyToastMessage("Inspection has been cancelled!");
        makeReadyBoardPage.verifyFieldValues("Canceled",2);
       // makeReadyBoardPage.addTimeWorked();
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
      /*  explicitWait(3);
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.searchBasic(building + "-" + unit);*/
        makeReadyBoardPage.verifyNoRecord();
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063494"})
    @Test(priority = 1, description = "Dispatch an inspection task")
    public void MRB_1063494() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063494");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        String building = "2";
        String unit = "09";
        makeReadyBoardPage.createDesiredMakeReady(building,unit);
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createInsMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.sleep();
        explicitWait(4);
        makeReadyBoardPage.click(makeReadyBoardPage.overFlowHVACTaskIcon,"");
        makeReadyBoardPage.selectAction("Dispatch Inspection");

        makeReadyBoardPage.sleep();
        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.wgpDropDown, makeReadyBoardPage.wgpDropDownOptions,"Any technician");

        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.techDropDown, makeReadyBoardPage.techDropDownOptions,"Alesa Gibson");
        makeReadyBoardPage.click(makeReadyBoardPage.dispatchButton, "Click on Submit button");
        makeReadyBoardPage.verifyToastMessage("Assignment Successful!");
        makeReadyBoardPage.verifyFieldValues("Dispatched",2);
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.click(makeReadyBoardPage.overFlowHVACDispatchIcon,"");
        makeReadyBoardPage.selectAction("Cancel Task");
        makeReadyBoardPage.click(makeReadyBoardPage.cancelInspectionButton,"Click on Submit Button");
        makeReadyBoardPage.verifyToastMessage("Inspection has been cancelled!");
        makeReadyBoardPage.verifyFieldValues("Canceled",2);
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.searchBasic(building + "-" + unit);
       /* explicitWait(3);
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.searchBasic(building + "-" + unit);*/
        makeReadyBoardPage.verifyNoRecord();

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063489"})
    @Test(priority = 1, description = "Edit SR Task Detail")
    public void MRB_1063489() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063489");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);

        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.createMakeReady(building,unit,"Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);

        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptions();
        makeReadyBoardPage.selectAction("Edit Task");
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.ValidateContainsData("Verify the Service category *",String.valueOf(makeReadyBoardPage.editServiceCategoryDropDown.isEnabled()),"false");
        makeReadyBoardPage.ValidateContainsData("Verify the Item **",String.valueOf(makeReadyBoardPage.editItemDropDown.isEnabled()),"false");

        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.editLocationDropDown, makeReadyBoardPage.editLocationDropDownOptions,"Bedroom");

        makeReadyBoardPage.sleep();makeReadyBoardPage.sleep();
        makeReadyBoardPage.sendKeys(makeReadyBoardPage.editServiceCommentsText, "text","");
        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.editIssueDropDown, makeReadyBoardPage.editIssueDropDownOptions,"Carpet needs shampooing");
        makeReadyBoardPage.click(makeReadyBoardPage.editSubmitButton, "Click on Submit");
        makeReadyBoardPage.sleep();

        makeReadyBoardPage.ClickTaskOverFlow1();
        makeReadyBoardPage.selectAction("Edit Task");
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.ValidateContainsData("Verify the issue",makeReadyBoardPage.issueText.getText(),"Carpet needs shampooing");
        makeReadyBoardPage.ValidateContainsData("Verify the location of Problem",makeReadyBoardPage.locationText.getText(),"Bedroom");

        makeReadyBoardPage.click(makeReadyBoardPage.editSubmitButton, "Click on Submit");

        //Complete all the Tasks and Complete Unit
       /* makeReadyBoardPage.addTimeWorked();
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.clickOverFlowTask();
        makeReadyBoardPage.clickOverFlow("Yes");
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");
        makeReadyBoardPage.verifyNoRecord();*/
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063492"})
    @Test(priority = 1, description = "[View Task Details page] Assign the SR Task to a Work group and a Technician")
    public void MRB_1063492() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063492");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building,unit,"Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.selectAction("View Task Details");
        makeReadyBoardPage.sleep();

        //Click on Edit Over Flow icon and click on Assign Task.
        makeReadyBoardPage.click(makeReadyBoardPage.editOverFlowIcon,"Click on Edit OVer Flow Icon");
        makeReadyBoardPage.selectAction("Assign Task");
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.ClickAssignTask("Maint tech 1","David Johnson","Y");
       // makeReadyBoardPage.clickMakeReadyBoard();

        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.ValidateContainsData("Verify the Technician Name", makeReadyBoardPage.assignTechName.getText(), "David Johnson");
        //Complete all the Tasks and Complete Unit
        //makeReadyBoardPage.addTimeWorked();
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
       /* makeReadyBoardPage.clickOverFlowTask();
        makeReadyBoardPage.clickOverFlow("Yes");
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");*/
        makeReadyBoardPage.verifyNoRecord();
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063520"})
    @Test(priority = 1, description = "Create a make ready with additional SR task")
    public void MRB_1063520() throws InterruptedException {
        AtuReports.setTestCaseId("1063520");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReadyAddService(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);
        explicitWait(2);
        makeReadyBoardPage.AdditionalTasks();
        explicitWait(2);
        makeReadyBoardPage.click(makeReadyBoardPage.addCatgLnk,"click on newly added SR");
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.sleep();
       // makeReadyBoardPage.addTimeWorked();
        makeReadyBoardPage.additionalTasksDetail(13, building,sUnit);
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);
       /* explicitWait(3);
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);*/
        makeReadyBoardPage.verifyNoRecord();
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1373116"})
    @Test(priority = 1, description = "[Building OFF] Create a make ready - Unit is vacant")
    public void MRB_1373116() throws InterruptedException ,ParseException {
        AtuReports.setTestCaseId("1373116");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Garden Court");
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnitNo("vacantUnit");
        explicitWait(2);
        String unit = makeReadyBoardPage.unitIdDropDown.getText().trim();
        makeReadyBoardPage.createMakeReadyWoutBuilding(unit,"N");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(unit);
        makeReadyBoardPage.clickMakeReadyUnit("No");
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.addTimeWorked();
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
            makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.searchBasic(unit);
        makeReadyBoardPage.verifyNoRecord();
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1373117"})
    @Test(priority = 1, description = "[Building ON] Create a make ready - Unit is occupied")
    public void MRB_1373117() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1373117");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu     = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.clickMakeReadyUnit("Yes");
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.sleep();
       // makeReadyBoardPage.addTimeWorked();
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        /*makeReadyBoardPage.clickOverFlowTask();
        makeReadyBoardPage.clickOverFlow("Yes");
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");*/
        makeReadyBoardPage.verifyNoRecord();
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063495"})
    @Test(priority = 1, description = "Change the status of SR task from in progress to On hold")
    public void MRB_1063495() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063495");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();

        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);

        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.selectAction("Change Status");
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.onStatusChange();

        makeReadyBoardPage.sleep();
        makeReadyBoardPage.verifyFieldValues("On hold",4);
        makeReadyBoardPage.cancelMrbToRevertUnit();
//        makeReadyBoardPage.addTimeWorked();
//        makeReadyBoardPage.clickOverFlow("No");
//        makeReadyBoardPage.selectAction("Complete All Tasks");
//        makeReadyBoardPage.selectSRRecords();
//        makeReadyBoardPage.cancelIncompleteTask();
//        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
//        makeReadyBoardPage.clickOverFlowTask();
//        makeReadyBoardPage.clickOverFlow("Yes");
//        makeReadyBoardPage.selectAction("Complete Unit");
//        makeReadyBoardPage.verifyToastMessage("Request completed!");
//        makeReadyBoardPage.verifyNoRecord();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063551"})
    @Test(priority = 1, description = "Complete an SR task when Make ready items cannot be completed prior to residents move out is enabled")
    public void MRB_1063551() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063551");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("McCully Towers");
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        //This is to complete the existing tasks.
       /* makeReadyBoardPage.searchBasic("N2-201");
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.searchBasic("N2-201");
        makeReadyBoardPage.clickOverFlowTask();
        makeReadyBoardPage.clickOverFlow("Yes");
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");
        makeReadyBoardPage.verifyNoRecord();
        makeReadyBoardPage.sleep();*/

        //This is to create the MR for the same unit
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "Q");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.verifyToastMessage("Cannot be completed before the move out date!");
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063543"})
    @Test(priority = 1, description = "Complete all SR tasks - Time worked record is required")
    public void MRB_1063543() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063543");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Allen Heights");
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();

        makeReadyBoardPage.createMakeReadyIncomplete(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecordsIncomplete();
        makeReadyBoardPage.sleep();

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        serviceRequestsPage.addTimeWork(group,"Any technician");
        serviceRequestsPage.addTimeWork("Service action *","Carpet cleaned");
        serviceRequestsPage.addTimeWorkSelectTechnician(technicianName);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.sendKeys(makeReadyBoardPage.addTimeWorkedNotes,"Auto","");
        serviceRequestsPage.sendKeys(makeReadyBoardPage.addTimeWorkedHours,"1","");
        serviceRequestsPage.sendKeys(makeReadyBoardPage.addTimeWorkedMinutes,"0","");
        serviceRequestsPage.sleep();
        serviceRequestsPage.click(serviceRequestsPage.submittedMRButton,"");
        serviceRequestsPage.sleep();
        if(!serviceRequestsPage.inventoryChk.isSelected()) {
            serviceRequestsPage.jsClick(serviceRequestsPage.inventoryChb, "");
        }
        serviceRequestsPage.ClickAsideSubmit();
        makeReadyBoardPage.Wait();
        explicitWait(3);
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
           /* explicitWait(4);
            makeReadyBoardPage.overFlowIcon.click();
            explicitWait(2);
            makeReadyBoardPage.selectAction("Complete Unit");
            makeReadyBoardPage.searchBasic(building + "-" + sUnit);*/
        makeReadyBoardPage.verifyNoRecord();
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063549"})
    @Test(priority = 1, description = "Complete SR task when Inventory used is required")
    public void MRB_1063549() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063549");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReadyIncomplete(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        String srNo = makeReadyBoardPage.selectSRRecordsIncomplete();
        makeReadyBoardPage.sleep();
        serviceRequestsPage.addTimeWork(group,"Any technician");
        serviceRequestsPage.addTimeWork("Service action *","Carpet cleaned");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.sendKeys(makeReadyBoardPage.addTimeWorkedNotes,"Auto","");
        serviceRequestsPage.sendKeys(makeReadyBoardPage.addTimeWorkedHours,"1","");
        serviceRequestsPage.sendKeys(makeReadyBoardPage.addTimeWorkedMinutes,"0","");
        serviceRequestsPage.sleep();
        serviceRequestsPage.click(serviceRequestsPage.submittedMRButton,"");
        serviceRequestsPage.sleep();
        serviceRequestsPage.selectInventory();
        serviceRequestsPage.ClickAsideSubmit();
        makeReadyBoardPage.validateSrCompleted(srNo);
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063550"})
    @Test(priority = 1, description = "Complete SR task when Responsed on date/time is required")
    public void MRB_1063550() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063550");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Allen Heights");
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReadyIncomplete(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        String srNo = makeReadyBoardPage.selectSRRecordsIncomplete();
        makeReadyBoardPage.sleep();
        serviceRequestsPage.addTimeWork(group,"Any technician");
        serviceRequestsPage.addTimeWork("Service action *","Carpet cleaned");
        serviceRequestsPage.addTimeWorkSelectTechnician(technicianName);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.sendKeys(makeReadyBoardPage.addTimeWorkedNotes,"Auto","");
        serviceRequestsPage.sendKeys(makeReadyBoardPage.addTimeWorkedHours,"1","");
        serviceRequestsPage.sendKeys(makeReadyBoardPage.addTimeWorkedMinutes,"0","");
        serviceRequestsPage.sleep();
        serviceRequestsPage.click(serviceRequestsPage.submittedMRButton,"");
        serviceRequestsPage.sleep();
        serviceRequestsPage.selectInventory();
        serviceRequestsPage.ClickAsideSubmit();
        makeReadyBoardPage.validateSrCompleted(srNo);
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063490"})
    @Test(priority = 1, description = "Change the work group and technician")
    public void MRB_1063490() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063490");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(2);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit,"Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.selectAction("View Task Details");
        makeReadyBoardPage.sleep();

        //Click on Edit Over Flow icon and click on Assign Task.
        makeReadyBoardPage.click(makeReadyBoardPage.editOverFlowIcon,"Click on Edit OVer Flow Icon");
        makeReadyBoardPage.selectAction("Assign Task");
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.ClickAssignTask("Maint tech 1","David Johnson","Y");
       // makeReadyBoardPage.clickMakeReadyBoard();

        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.ValidateContainsData("Verify the Technican Name",makeReadyBoardPage.assignTechName.getText(),"David Johnson");
        //change the localwg to technician to another

        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.selectAction("View Task Details");
        makeReadyBoardPage.sleep();

        //Click on Edit Over Flow icon and click on Assign Task.
        makeReadyBoardPage.click(makeReadyBoardPage.editOverFlowIcon,"Click on Edit OVer Flow Icon");
        makeReadyBoardPage.selectAction("Assign Task");
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.ClickAssignTask("Maint tech 2",techSmith,"Y");
        //makeReadyBoardPage.clickMakeReadyBoard();

        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.ValidateContainsData("Verify the Technican Name",makeReadyBoardPage.assignTechName.getText(),techSmith);


        //Complete all the Tasks and Complete Unit
      //  makeReadyBoardPage.addTimeWorked();
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.searchBasic(building + "-" + unit);
       /* makeReadyBoardPage.clickOverFlowTask();
        makeReadyBoardPage.clickOverFlow("Yes");
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");*/
        makeReadyBoardPage.verifyNoRecord();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063515"})
    @Test(priority = 1, description = "Bulk complete make ready - Select All make readies")
    public void MRB_1063515() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063515");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("McCully Towers");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        explicitWait(3);
        DeleteRecords(mcTowers);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        //This is to create the MR for the same unit
        makeReadyBoardPage.returnUnits("occupiedUnit","","","N1");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();

        makeReadyBoardPage.createMakeReady(building, unit, "D");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        explicitWait(4);

      /* makeReadyBoardPage.searchBasic(building + "-" + sUnit);
       makeReadyBoardPage.createMrbInspection("Standard", "HVAC Inspection");
       leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");*/

        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList1 = makeReadyBoardPage.returnUnitInfo();
        String building1 = infoList1[0];
        String unit1 = infoList1[1];
        String sUnit1 = infoList1[1].split("-")[0].trim();

        makeReadyBoardPage.createMakeReady(building1, unit1, "D");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.sleep();
      /*  makeReadyBoardPage.searchBasic(building1 + "-" + sUnit1);

      makeReadyBoardPage.searchBasic(building1 + "-" + sUnit1);
       makeReadyBoardPage.createMrbInspection("Standard", "HVAC Inspection");
       leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
*/
        makeReadyBoardPage.moveToElement(makeReadyBoardPage.blkCompleteBtn);
        explicitWait(2);
        makeReadyBoardPage.click(makeReadyBoardPage.blkCompleteBtn, "Click on Bulk Complete Button");
        explicitWait(2);
        makeReadyBoardPage.bulkSelectUnit(sUnit);
        makeReadyBoardPage.click(makeReadyBoardPage.blkCompleteSubmitBtn, "Click on Complete button");
      /*  makeReadyBoardPage.verifyToastMessage("Inspections are not yet completed for unit " + sUnit);

        makeReadyBoardPage.bulkSelectUnit(sUnit);
        makeReadyBoardPage.bulkSelectUnit(sUnit1);
        makeReadyBoardPage.click(makeReadyBoardPage.blkCompleteSubmitBtn, "click on complete button");
        makeReadyBoardPage.verifyToastMessage("Inspections are not yet completed for unit " + sUnit1);

        makeReadyBoardPage.click(makeReadyBoardPage.blkCompleteCancelBtn, "click on close button");
        explicitWait(10);

        //Cancel Task
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.click(makeReadyBoardPage.overFlowHVACTaskIcon, "");
        makeReadyBoardPage.selectAction("Dispatch Inspection");

        makeReadyBoardPage.sleep();
        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.wgpDropDown, makeReadyBoardPage.wgpDropDownOptions, "Any technician");

        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.techDropDown, makeReadyBoardPage.techDropDownOptions, "Bob Builder");
        makeReadyBoardPage.click(makeReadyBoardPage.dispatchButton, "Click on Submit button");
        makeReadyBoardPage.verifyToastMessage("Assignment Successful!");
        makeReadyBoardPage.verifyFieldValues("Dispatched", 2);
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.click(makeReadyBoardPage.overFlowHVACDispatchIcon, "");
        makeReadyBoardPage.selectAction("Cancel Task");
        makeReadyBoardPage.click(makeReadyBoardPage.cancelInspectionButton, "Click on Submit Button");
        makeReadyBoardPage.verifyToastMessage("Inspection has been cancelled!");
        makeReadyBoardPage.verifyFieldValues("Canceled", 2);
        explicitWait(5);
        //Cancel Task
        makeReadyBoardPage.searchBasic(building1 + "-" + sUnit1);
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.click(makeReadyBoardPage.overFlowHVACTaskIcon, "");
        makeReadyBoardPage.selectAction("Dispatch Inspection");

        makeReadyBoardPage.sleep();
        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.wgpDropDown, makeReadyBoardPage.wgpDropDownOptions, "Any technician");

        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.techDropDown, makeReadyBoardPage.techDropDownOptions, "Bob Builder");
        makeReadyBoardPage.click(makeReadyBoardPage.dispatchButton, "Click on Submit button");
        makeReadyBoardPage.verifyToastMessage("Assignment Successful!");
        makeReadyBoardPage.verifyFieldValues("Dispatched", 2);
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.click(makeReadyBoardPage.overFlowHVACDispatchIcon, "");
        makeReadyBoardPage.selectAction("Cancel Task");
        makeReadyBoardPage.click(makeReadyBoardPage.cancelInspectionButton, "Click on Submit Button");
        makeReadyBoardPage.verifyToastMessage("Inspection has been cancelled!");
        makeReadyBoardPage.verifyFieldValues("Canceled", 2);
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.click(makeReadyBoardPage.blkCompleteBtn, "Click on Bulk Complete Button");
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.bulkSelectUnit(sUnit);
        makeReadyBoardPage.bulkSelectUnit(sUnit1);
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.click(makeReadyBoardPage.blkCompleteSubmitBtn, "click on complete button");*/
        makeReadyBoardPage.verifyToastMessage("Request completed!");

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063586"})
    @Test(priority = 1, description = "Edit make ready details")
    public void MRB_1063586() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063586");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.click(makeReadyBoardPage.unitLink,"");
        explicitWait(5);
        makeReadyBoardPage.click(makeReadyBoardPage.editOverFlowIcon,"Click on Over Flowicon");
        makeReadyBoardPage.selectAction("Edit Unit Details");
        makeReadyBoardPage.EditUnitDetails();
        makeReadyBoardPage.clickMakeReadyBoard();
       /*  makeReadyBoardPage.addTimeWorked();
        makeReadyBoardPage.clickOverFlow("Yes");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.verifyStatus("Completed");
       makeReadyBoardPage.clickOverFlowTask();
        makeReadyBoardPage.clickOverFlow("Yes");
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");*/

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063596"})
    @Test(priority = 1, description = "Make Ready Board - Basic search functionality")
        public void MRB_1063596() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063596");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit,"Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.ValidateContainsData("Verify the unit",makeReadyBoardPage.unitLink.getText(),building + "-" + unit);
        makeReadyBoardPage.click(makeReadyBoardPage.unitLink,"");
        String number= makeReadyBoardPage.SRNumber();
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.selectUnitNumber("Request Number",number);
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.ValidateContainsData("Verify the unit",makeReadyBoardPage.unitLink.getText(),building + "-" + unit);
        explicitWait(3);
        //makeReadyBoardPage.addTimeWorked();
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.sleep();
       // makeReadyBoardPage.selectUnitNumber("Unit Number", building + "-" + unit);


     /*   makeReadyBoardPage.clickOverFlow("Yes");
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");
        makeReadyBoardPage.sleep();*/
        makeReadyBoardPage.selectUnitNumber("Request Number", number + "1");
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.verifyNoRecord();


    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063599"})
    @Test(priority = 1, description = "Make Ready Board - Status filters functionality")
    public void MRB_1063599() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063599");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);

        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.clickOnShowEntries();
        String value = makeReadyBoardPage.getUnitCountDisplayed();
        String value1 = makeReadyBoardPage.filterByAllUnits();
        makeReadyBoardPage.validateAllUnitCounts(value, value1);
        explicitWait(3);
        makeReadyBoardPage.filterByVacant();
        makeReadyBoardPage.verifyVacantUnitsDisplayed();

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1733144"})
    @Test(priority = 1, description = "Complete Standard Type Inspection Event on Make Ready > Inspection > Inspection Details Page")
    public void MRB_1733144() throws ParseException {
        AtuReports.setTestCaseId("1733144");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.createMrbInspection("Standard", "HVAC Inspection");
        String[] insInfo = makeReadyBoardPage.clickOnInsLink("HVAC Inspection");
        makeReadyBoardPage.clickOnToggleBtn();
        makeReadyBoardPage.dispatchMrbInspection();
        makeReadyBoardPage.addDetailsTimeWorked();
        inspectionsPage.clickOnGeneralTab();
        makeReadyBoardPage.verifyCompleteInsAsidePanel(insInfo, propertyName);
        makeReadyBoardPage.addResponsesToChecklist();
        makeReadyBoardPage.clickOnInsHyperLink();
        inspectionsPage.completeInsFormDetailPage();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1733145","1974883"})
    @Test(priority = 1, description = "Complete Custom Type Inspection Event on Make Ready > Inspection > Inspection Details Page")
        public void MRB_1733145() throws ParseException {
        AtuReports.setTestCaseId("1733145");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.createMrbInspection("Custom", "CPO INSPECTION");
        String[] insInfo = makeReadyBoardPage.clickOnInsLink("CPO INSPECTION");
        String insNumber=insInfo[1];
        String unitNo=insInfo[0];
        makeReadyBoardPage.clickOnToggleBtn();
        makeReadyBoardPage.dispatchMrbInspection();
        explicitWait(3);
        makeReadyBoardPage.addDetailsTimeWorked();
        explicitWait(4);
        inspectionsPage.clickOnGeneralTab();
        makeReadyBoardPage.verifyCompleteInsAsidePanel(insInfo, propertyName);
        makeReadyBoardPage.addResponsesToChecklist();
        makeReadyBoardPage.clickOnInsHyperLink();
        explicitWait(4);
        inspectionsPage.completeInsFormDetailPage();


        explicitWait(3);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.clickOnInsCompletedTab();
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickOnChecklistName();
        explicitWait(3);
        inspectionsPage.VerifyReOpenInspection("Re-open Inspection");
        inspectionsPage.VerifyReopenInspectionFields(insNumber,unitNo,"CPO INSPECTION");
        inspectionsPage.click(inspectionsPage.reopenCancelBtn,"Clicked on Cancel Button in Reopen Section");
        inspectionsPage.VerifyReOpenInspection("Re-open Inspection");
        inspectionsPage.VerifyReopenInspectionFields(insNumber,unitNo,"CPO INSPECTION");
        inspectionsPage.click(inspectionsPage.reopenSubmitBtn,"Clicked on Submit Button in Reopen Section");
        inspectionsPage.verifyToastMessage("Inspection Re-opened!");

        explicitWait(3);
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        explicitWait(3);
        inspectionsPage.verifyStatus("Dispatched","A Smith");
        inspectionsPage.clickOnChecklistName();
        inspectionsPage.VerifyOverFlowsAfterReOpenInspection();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1733146"})
    @Test(priority = 1, description = "Complete Inspection Type Inspection Event on Make Ready > Inspection > Inspection Details Page")
    public void MRB_1733146() throws ParseException {
        AtuReports.setTestCaseId("1733146");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.createMrbInspection("Inspection", chkName);
        String[] insInfo = makeReadyBoardPage.clickOnInsLink("INSPECTION CPO");
        makeReadyBoardPage.clickOnToggleBtn();
        makeReadyBoardPage.dispatchMrbInspection();
        makeReadyBoardPage.addDetailsTimeWorked();
        inspectionsPage.clickOnGeneralTab();
        makeReadyBoardPage.verifyCompleteInsAsidePanel(insInfo, propertyName);
        makeReadyBoardPage.addResponsesToChecklist();
        makeReadyBoardPage.clickOnInsHyperLink();
        inspectionsPage.completeInsFormDetailPage();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"877530"})
    @Test(priority = 1, description = "Cancel Task - Cancel a Dispatched Inspection")
    public void MRB_877530() throws ParseException {
        AtuReports.setTestCaseId("877530");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(2);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.createMrbInspection("Inspection", "pay");
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.additionalInsTask();
        makeReadyBoardPage.clickToggleBtnOnMoveOutIns();
        makeReadyBoardPage.dispatchMrbInspection();
        makeReadyBoardPage.verifyToastMessage("Assignment Successful!");
        makeReadyBoardPage.clickToggleBtnOnMoveOutIns();
        makeReadyBoardPage.cancelTaskFromMoveOutIns();
        explicitWait(15);
        makeReadyBoardPage.verifyInsStatusInDetailPage("Canceled");
        makeReadyBoardPage.closeMoveOutIns();
        makeReadyBoardPage.refresh();
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.completeToRevertUnit(building, sUnit,propertyName);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063493"})
    @Test(priority = 1, description = "Cancel Task - Cancel a Dispatched Inspection")
    public void MRB_1063493() throws ParseException {
        AtuReports.setTestCaseId("1063493");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReadyForUnit();
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.moveToElement(makeReadyBoardPage.additionalTasksHeader);
        explicitWait(2);
        makeReadyBoardPage.click(makeReadyBoardPage.overFlowHVACTaskIcon, "");
        makeReadyBoardPage.selectAction("Dispatch Inspection");
        makeReadyBoardPage.assignTech("Any technician", techSmith);
        makeReadyBoardPage.moveToElement(makeReadyBoardPage.additionalTasksHeader);
        explicitWait(2);
        makeReadyBoardPage.click(makeReadyBoardPage.overFlowHVACDispatchIcon, "");
        makeReadyBoardPage.selectAction("Edit Schedule");
        makeReadyBoardPage.overrideScheduleDate("Electrician", "Sam Williams");
        makeReadyBoardPage.validateDueDateUpdated();
        makeReadyBoardPage.refresh();
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063482"})
    @Test(priority = 1, description = "Cancel SR task from the View Task detail")
    public void MRB_1063482() throws ParseException {
        AtuReports.setTestCaseId("1063482");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.addServiceRequestToMrb("Building exterior","Deck","Deck floor/steps repair","3 - High","NA","NA");
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.additionalInsTask();
        makeReadyBoardPage.cancelSrRequest();
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063526"})
    @Test(priority = 1, description = "Add an inspection upon creation of make ready - Custom Type")
    public void MRB_1063526() throws ParseException {
        AtuReports.setTestCaseId("1063526");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.addInsUponCreationOfMrb("Custom", "Custom 1");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        String insNum = makeReadyBoardPage.verifyInsTaskCreated(propertyName);
        makeReadyBoardPage.verifyInsCreatedUnderUnit(insNum);
        makeReadyBoardPage.clickMakeReadyBoard();
       // makeReadyBoardPage.cancelMrbToRevertUnit();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1643720","1063496"})
    @Test(priority = 1, description = "Change the status of SR task from On hold To In progress")
        public void MRB_1643720() throws ParseException {
        AtuReports.setTestCaseId("1643720");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.selectAction("Change Status");
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.onStatusChange();
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.verifyFieldValues("On hold", 4);
        makeReadyBoardPage.changeStatusToInProgress();
        makeReadyBoardPage.verifyFieldValues("In progress", 4);
        makeReadyBoardPage.cancelMrbToRevertUnit();
        makeReadyBoardPage.sleep();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063592"})
    @Test(priority = 1, description = "Make Ready Board - Simple Find on Active tab")
        public void MRB_1063592() throws ParseException {
        AtuReports.setTestCaseId("1063592");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.addInsUponCreationOfMrb("Custom", "Custom 1");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        String insNum = makeReadyBoardPage.verifyInsTaskCreated(propertyName);
        System.out.println("number"+insNum);
        makeReadyBoardPage.refresh();
        makeReadyBoardPage.verifyFilterOptions();
        makeReadyBoardPage.selectFilterOption("Unit Number");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.verifySearchByUnitDisplayed(building + "-" + unit);
        makeReadyBoardPage.refresh();
        makeReadyBoardPage.selectFilterOption("Request Number");
        makeReadyBoardPage.searchBasic(insNum.split(",")[0].trim());
        makeReadyBoardPage.verifySearchByRequestNumber(insNum.split(",")[0].trim());
        makeReadyBoardPage.verifyClearSearchField(building + "-" + unit);
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1832305","2125563","2267519","2267521"})
    @Test(priority = 1, description = "Add general notes on Make ready unit")
        public void MRB_1832305() throws ParseException {
        AtuReports.setTestCaseId("1832305");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        explicitWait(5);
        makeReadyBoardPage.clickUnitLink();
        makeReadyBoardPage.addGeneralNotes("MRB Notes 1");
        inspectionsPage.verifyEnteredCommentInGeneralNotes("MRB Notes 1");
        inspectionsPage.clickOnViewAllLink();
        makeReadyBoardPage.verifyNotesUnderHistory(userNameAut,"MRB Notes 1");
        makeReadyBoardPage.addGeneralNotes("MRB Notes 2");
        inspectionsPage.verifyEnteredCommentInGeneralNotes("MRB Notes 2");

        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        explicitWait(5);
        makeReadyBoardPage.clickUnitLink();
        inspectionsPage.clickOnViewAllLink();
        makeReadyBoardPage.verifyNotesUnderHistory(userNameAut,"MRB Notes 2");
        makeReadyBoardPage.verifyUserActionInActivityTab();
        makeReadyBoardPage.generalTabInMakeReadyBoardDetail();

        //Clicking on view All button under the general notes section
        inspectionsPage.clickOnViewAllLink();
        //Updating notes for make ready unit & validating updates notes is reflected for the make ready unit in general notes
        makeReadyBoardPage.updateGeneralNotesInMRBDetailPage("MRB Notes 2","Updated MRB Notes","Make Ready Notes");
        inspectionsPage.clickOnViewAllLink();
        //deleting general notes and validating whether it is visible or not
        makeReadyBoardPage.delGeneralNotesFromMakeReady("Updated MRB Notes", "Make Ready Notes", "Make Ready Note Successfully Deleted!");

        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1832306"})
    @Test(priority = 1, description = "Add general notes on SR Task")
    public void MRB_1832306() throws ParseException {
        AtuReports.setTestCaseId("1832306");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(2);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.selectAction("View Task Details");
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.addNoteToSr("SR Notes 1");
        inspectionsPage.verifyEnteredCommentInGeneralNotes("SR Notes 1");
        inspectionsPage.clickOnViewAllLink();
        makeReadyBoardPage.verifyNotesUnderHistory(userNameAut,"SR Notes 1");
        makeReadyBoardPage.clickMakeReadyBoard();
      //  makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1832307"})
    @Test(priority = 1, description = "Edit general notes on SR Task")
    public void MRB_1832307() throws ParseException {
        AtuReports.setTestCaseId("1832307");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(2);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.selectAction("View Task Details");
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.addNoteToSr("SR Notes 1");
        inspectionsPage.verifyEnteredCommentInGeneralNotes("SR Notes 1");
        inspectionsPage.clickOnViewAllLink();
        makeReadyBoardPage.verifyNotesUnderHistory(userNameAut,"SR Notes 1");
        makeReadyBoardPage.addNoteToSr("SR Notes 2");
        inspectionsPage.verifyEnteredCommentInGeneralNotes("SR Notes 2");
        inspectionsPage.clickOnViewAllLink();
        makeReadyBoardPage.verifyNotesUnderHistory(userNameAut,"SR Notes 2");
        makeReadyBoardPage.editSrNotes("SR Notes 2", "Service Request Notes");
        makeReadyBoardPage.verifyCommentInSrActivityTab();
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1832310"})
    @Test(priority = 1, description = "Delete general notes on SR task")
    public void MRB_1832310() throws ParseException {
        AtuReports.setTestCaseId("1832310");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(2);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.selectAction("View Task Details");
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.addNoteToSr("SR Notes 1");
        inspectionsPage.verifyEnteredCommentInGeneralNotes("SR Notes 1");
        inspectionsPage.clickOnViewAllLink();
        makeReadyBoardPage.verifyNotesUnderHistory(userNameAut, "SR Notes 1");
        makeReadyBoardPage.addNoteToSr("SR Notes 2");
        inspectionsPage.verifyEnteredCommentInGeneralNotes("SR Notes 2");
        inspectionsPage.clickOnViewAllLink();
        makeReadyBoardPage.verifyNotesUnderHistory(userNameAut, "SR Notes 2");
        makeReadyBoardPage.deleteSrNotes("SR Notes 2");
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063502"})
    @Test(priority = 1, description = "Unassign the SR task")
    public void MRB_1063502() throws ParseException {
        AtuReports.setTestCaseId("1063502");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameReilly);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.assignMrbTech("Joe Curd");
        makeReadyBoardPage.unAssignMrbSrTask();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063590"})
    @Test(priority = 1, description = "Bulk Assign tasks - UI and Functionality")
    public void MRB_1063590() throws ParseException {
        AtuReports.setTestCaseId("1063590");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.bulkAssignTask();
            makeReadyBoardPage.cancelMrbToRevertUnit();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1517557"})
    @Test(priority = 1, description = "Re-activate Unit Make Ready assigned to Occupied Unit and with Inspection on Completed > Make Ready Details Page")
    public void MRB_1517557() throws ParseException {
        AtuReports.setTestCaseId("1517557");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.createMrbInspection("Standard", "HVAC Inspection");
        String[] insInfo = makeReadyBoardPage.clickOnInsLink("HVAC Inspection");
        makeReadyBoardPage.clickOnToggleBtn();
        makeReadyBoardPage.dispatchMrbInspection();
        explicitWait(5);
        makeReadyBoardPage.addDetailsTimeWorked();
        inspectionsPage.clickOnGeneralTab();
        makeReadyBoardPage.verifyCompleteInsAsidePanel(insInfo, propertyName);
        makeReadyBoardPage.addResponsesToChecklist();
        makeReadyBoardPage.clickOnInsHyperLink();
        inspectionsPage.completeInsFormDetailPage();
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.completeUnitToRevert(building, sUnit);
        makeReadyBoardPage.reactivateUnitAssociatedWithTask(building, sUnit, "occupied", "inspectionNumber", insInfo[1]);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1517558","1517680"})
    @Test(priority = 1, description = "Re-activate Unit Make Ready assigned to Occupied Unit on Completed > Make Ready Details Page")
    public void MRB_1517558() throws ParseException {
        AtuReports.setTestCaseId("1517558");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        String srNo = makeReadyBoardPage.createMrbServiceRequest();
       // makeReadyBoardPage.addTimeWorked();
        int col=makeReadyBoardPage.getColumnNumberByCellText("Additional Tasks");
        System.out.println("col"+col);
        makeReadyBoardPage.additionalTasksDetail(col, building,sUnit);
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        String firstSRrecord =  makeReadyBoardPage.selectSRRecords();
       /* makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.clickOverFlowTask();
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete Unit");*/
        makeReadyBoardPage.reactivateUnitAssociatedWithTask(building, sUnit, "occupied", "requestNumber", srNo);
        explicitWait(5);
        leftMenu.clickOnMakeReadyBoardIcon();
        explicitWait(5);
        makeReadyBoardPage.clickMakeReadyButton();
        explicitWait(2);
        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.buildingDropDown, makeReadyBoardPage.buildingDropDownOptions, building);
        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.unitIdDropDown, makeReadyBoardPage.unitIDDropDownOptions, unit);
        makeReadyBoardPage.createMakeReady(building, unit, "N");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.clickCompletedTab();
        makeReadyBoardPage.clickCompleted(building, sUnit,firstSRrecord);
        makeReadyBoardPage.overFlowIcon.click();
        makeReadyBoardPage.completedTabReactivateUnit.click();
        makeReadyBoardPage.verifyToastMessage("Unit is currently occupied.");
        makeReadyBoardPage.clickUnitLink();
        makeReadyBoardPage.click(makeReadyBoardPage.editOverFlowIcon, "Clicked Over Flow Icon in view unit details");
        makeReadyBoardPage.completedTabReactivateUnit.click();
        makeReadyBoardPage.verifyToastMessage("Unit is currently occupied.");
        explicitWait(2);
        leftMenu.clickOnMakeReadyBoardIcon();
        explicitWait(2);
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.cancelMrbToRevertUnit();

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1517534"})
    @Test(priority = 1, description = "Re-activate Unit Make Ready assigned to Vacant Unit and with Inspection on Completed > Make Ready Details Page")
    public void  MRB_1517534() throws ParseException {
        AtuReports.setTestCaseId("1517534");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.createMrbInspection("Standard", "HVAC Inspection");
        String[] insInfo = makeReadyBoardPage.clickOnInsLink("HVAC Inspection");
        makeReadyBoardPage.clickOnToggleBtn();
        makeReadyBoardPage.dispatchMrbInspection();
        explicitWait(5);
        makeReadyBoardPage.addDetailsTimeWorked();
        inspectionsPage.clickOnGeneralTab();
        makeReadyBoardPage.verifyCompleteInsAsidePanel(insInfo, propertyName);
        makeReadyBoardPage.addResponsesToChecklist();
        makeReadyBoardPage.clickOnInsHyperLink();
        inspectionsPage.completeInsFormDetailPage();
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.completeUnitToRevert(building, unit);
        makeReadyBoardPage.reactivateUnitAssociatedWithTask(building, unit, "vacant", "inspectionNumber", insInfo[1]);
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete Unit");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1517535","1517712"})
    @Test(priority = 1, description = "Re-activate Unit Make Ready assigned to Vacant Unit on Completed > Make Ready Details Page   ")
    public void MRB_1517535() throws ParseException {
        AtuReports.setTestCaseId("1517535");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        String srNo = makeReadyBoardPage.createMrbServiceRequest();
        makeReadyBoardPage.Wait();
        //makeReadyBoardPage.addTimeWorked();
        int col=makeReadyBoardPage.getColumnNumberByCellText("Additional Tasks");
        System.out.println("col"+col);
        makeReadyBoardPage.additionalTasksDetail(col+1,building,unit);
        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        String firstSRrecord =  makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.clickOverFlowTask();
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.reactivateUnitAssociatedWithTask(building, unit, "vacant", "requestNumber", srNo);
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete Unit");
        explicitWait(5);
        makeReadyBoardPage.clickMakeReadyButton();
        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.buildingDropDown, makeReadyBoardPage.buildingDropDownOptions, building);
        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.unitIdDropDown, makeReadyBoardPage.unitIDDropDownOptions, unit);
        makeReadyBoardPage.createMakeReady(building, unit, "N");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.clickCompletedTab();
        makeReadyBoardPage.clickCompleted(building, unit,firstSRrecord);
        makeReadyBoardPage.overFlowIcon.click();
        makeReadyBoardPage.completedTabReactivateUnit.click();
        makeReadyBoardPage.verifyToastMessage("Make ready in progress exists for this unit.");
        makeReadyBoardPage.clickUnitLink();
        makeReadyBoardPage.click(makeReadyBoardPage.editOverFlowIcon, "Clicked Over Flow Icon in view unit details");
        makeReadyBoardPage.completedTabReactivateUnit.click();
        makeReadyBoardPage.verifyToastMessage("Make ready in progress exists for this unit.");

    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1517533"})
    @Test(priority = 1, description = "Cancel Unit Make Ready without Inspection on Make Ready List View")
    public void MRB_1517533() throws ParseException {
        AtuReports.setTestCaseId("1517533");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.cancelUnitMakeReady(building.trim(), unit.trim());
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1517532"})
    @Test(priority = 1, description = "Cancel a Unit Make Ready with at least 1 completed SR task")
    public void MRB_1517532() throws ParseException {
        AtuReports.setTestCaseId("1517532");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.cancelMrbWithOneSrTaskCompleted(building,sUnit);
        makeReadyBoardPage.completeToRevertUnit(building, sUnit,propertyName);
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063591"})
    @Test(priority = 1, description = "Assign Task - UI and Functionality")
    public void MRB_1063591() throws ParseException {
        AtuReports.setTestCaseId("1063591");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.validateAssignTaskForInProgressSrTask();
        makeReadyBoardPage.validateAssignTaskForCompletedSrTask();
        makeReadyBoardPage.validateAssignTaskForInspectionTask();
        makeReadyBoardPage.validateAssignTaskForDispatchedIns();
//        makeReadyBoardPage.completeToRevertUnit(building,sUnit,"McCully Towers");
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1341368"})
    @Test(priority = 1, description = "Set Make Ready module as the default page in RPF")
    public void MRB_1341368() throws InterruptedException {
        AtuReports.setTestCaseId("1341368");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.verifyDropdownToggle("Make Ready Board");
        leftMenu.clickOnMakeReadyBoardIcon();
        makeReadyBoardPage.setMakeReadyBoardToDefaultPage();
        makeReadyBoardPage.validateDefaultPage();
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        makeReadyBoardPage.validateDefaultPage();
        explicitWait(2);
        leftMenu.verifyDropdownToggle("Dashboard");
        explicitWait(5);
        leftMenu.clickOnDashboardIcon();
        dashBoardPage.makeDashboardDefaultPage();
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(5);
        dashBoardPage.validateDefaultPage();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1604075"})
    @Test(priority = 1, description = "[createSR on MR] Create additional SR Task to an Occupied Unit from Make Ready - Permission To Enter set to: Call for entry")
    public void MRB_1604075() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1604075");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        String building = "4";
        String unit = "88 - Maddie Lynde";
        String sUnit = unit.split("-")[0].trim();
        makeReadyBoardPage.createDesiredMakeReady(building,unit);
        makeReadyBoardPage.addSrOnCreationOfMrb();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.verifyRequestInfo("1 - Emergency","Deck floor/steps repair","In progress","Single unit","Enter by appointment only","Building exterior","Deck");
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1604076"})
    @Test(priority = 1, description = "[createSR on MR] Create additional SR Task to an Occupied Unit from Make Ready - Permission To Enter set to: Enter by appointment only")
    public void MRB_1604076() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1604076");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        String building = "4";
        String unit = "80 - Mary Honnold";
        String sUnit = unit.split("-")[0].trim();
        makeReadyBoardPage.createDesiredMakeReady(building,unit);
        makeReadyBoardPage.addSrOnCreationOfMrb();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.verifyRequestInfo("1 - Emergency","Deck floor/steps repair","In progress","Single unit","Enter by appointment only","Building exterior","Deck");
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1604077"})
    @Test(priority = 1, description = "[createSR on MR] Create additional SR Task to an Occupied Unit from Make Ready - Permission To Enter set to: Enter any time")
    public void MRB_1604077() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1604077");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        String building = "3";
        String unit = "63";
        String sUnit = unit.split("-")[0].trim();
        makeReadyBoardPage.createDesiredMakeReady(building,unit);
        makeReadyBoardPage.addSrOnCreationOfMrb();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.verifyRequestInfo("1 - Emergency","Deck floor/steps repair","In progress","Single unit","Enter any time","Building exterior","Deck");
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1606877"})
    @Test(priority = 1, description = "[MR] Edit the Permission to Enter of the created Service Request from Make Ready Board")
    public void  MRB_1606877() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1606877");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        String building = "4";
        String unit = "86 - Lexi Bakken";
        String sUnit = unit.split("-")[0].trim();
        makeReadyBoardPage.createDesiredMakeReady(building,unit);
        makeReadyBoardPage.addSrOnCreationOfMrb();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.clickOnServiceRequestCreated();
        makeReadyBoardPage.editAndVerifyPermissionToEnter("Enter by appointment only","Enter by appointment only");
        makeReadyBoardPage.editAndVerifyPermissionToEnter("Enter by appointment only","Enter any time");
        makeReadyBoardPage.editAndVerifyPermissionToEnter("Enter any time","Call for entry");

        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063522"})
    @Test(priority = 1, description = "Delete the pre-defined tasks (SR and Inspection)")
    public void MRB_1063522() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063522") ;
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.verifyBlankTaskTile();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063523"})
    @Test(priority = 1, description = "Edit the pre-defined tasks (SR and Inspection)")
    public void MRB_1063523() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063523");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.editPreDefinedSrTask();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.verifyEditedSrTaskCreated();
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1642662","1643740"})
    @Test(priority = 1, description = "[Task Card] Assign the SR task to Work group Any Technician with no selected technician")
    public void MRB_1642662() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1642662");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        CalendarPage calendarPage = getPageFactory().getPageObject(CalendarPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");

        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.createMakeReady(building, unit, "D");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptions();
        makeReadyBoardPage.selectAction("Assign Task");
        makeReadyBoardPage.ClickAssignTask("Any technician", "", "Y");
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.selectAction("Edit Schedule");
        String[] srInfo = makeReadyBoardPage.checkSrAndDueDate();
        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Calendar");
        explicitWait(4);
        calendarPage.verifyMrbTechnician(srInfo,building,unit);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063447"})
    @Test(priority = 1, description = "Re-open related SR tasks")
    public void MRB_1063447() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063447");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.addTimeWorked();
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.completeSelectedSr();
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.reopenRelatedRequest();
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.searchBasic(building + "-" + unit);
      /*  makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);;
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");*/
        makeReadyBoardPage.verifyNoRecord();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063443"})
    @Test(priority = 1, description = "Re-open a completed SR task on Make ready Board")
    public void MRB_1063443() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063443");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.addTimeWorked();
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.completeSelectedSr();
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.reOpenSrRequest();
        makeReadyBoardPage.reOpenSrTaskFromDetailView(building,unit);
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);;
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");
        makeReadyBoardPage.verifyNoRecord();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063585"})
    @Test(priority = 1, description = "View Unit Details - General Tab - 3 dotted menu - Cancel Unit Make Ready")
    public void MRB_1063585() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063585");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.cancelMrbFromDetailView(building.trim(),unit.trim());
        makeReadyBoardPage.verifyDetailsInActivityTab();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063598"})
    @Test(priority = 1, description = "Make Ready Board - Sorting options functionality")
    public void MRB_1063598() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063598");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.addInsUponCreationOfMrb("Custom", "CPO INSPECTION");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        String insNum = makeReadyBoardPage.verifyInsTaskCreated(propertyName);
        makeReadyBoardPage.refresh();
        explicitWait(3);
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        //makeReadyBoardPage.addTimeWorked();
        explicitWait(8);
        int col=makeReadyBoardPage.getColumnNumberByCellText("Additional Tasks");
        System.out.println(col);
        makeReadyBoardPage.additionalTasksDetail(col, building, unit);
        explicitWait(8);
//        makeReadyBoardPage.clickOverFlow("No");
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyNoRecord();
        makeReadyBoardPage.verifySearchInCompletedTab(building,unit,insNum);
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063582"})
    @Test(priority = 1, description = "Make Ready Board - Sorting options functionality")
    public void MRB_1063582() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063582");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.addPartsToSpecificSr();
        makeReadyBoardPage.addPartsToSrTask();
        makeReadyBoardPage.verifyPartsAddedInActivityTab();
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyNoRecord();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063544"})
    @Test(priority = 1, description = "Complete all SR tasks - Parts used is required")
    public void MRB_1063544() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063544");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.addPartsUsed();
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        /*makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);*/
        makeReadyBoardPage.verifyNoRecord();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063504"})
    @Test(priority = 1, description = "Change the Due date and time")
    public void MRB_1063504() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063504");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.assignMrbTech(technicianName);
        makeReadyBoardPage.changeDueDate();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063505"})
    @Test(priority = 1, description = "Change only the scheduled date")
    public void MRB_1063505() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063505");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.changeScheduledDate();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063507"})
    @Test(priority = 1, description = "Change only the scheduled time")
    public void MRB_1063507() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063507");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.selectAction("Edit Schedule");
        makeReadyBoardPage.editSchedule("NA");
        makeReadyBoardPage.changeScheduledTimeOnly();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063500","1063499"})
    @Test(priority = 1, description = "Change the Scheduled date and time of SR task")
    public void MRB_1063500() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063500");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.selectAction("Edit Schedule");
        makeReadyBoardPage.editSchedule("dispatch");
        makeReadyBoardPage.verifyScheduledDateInSrTaskTile();
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.selectAction("Edit Schedule");
        makeReadyBoardPage.verifyScheduledInfoInEditAside();
        makeReadyBoardPage.verifyWgpInAssignAside();
        makeReadyBoardPage.verifyScheduledInfoInDetailView();
        makeReadyBoardPage.verifyEditScheduleFromDetailView();
        explicitWait(5);
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063510"})
    @Test(priority = 1, description = "Change the Responded date and time")
    public void MRB_1063510() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063510");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.verifyRespondedDateTime();
        //makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063556"})
    @Test(priority = 1, description = "Complete Inspection Task when checklists not yet completed")
    public void MRB_1063556() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063556");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("McCully Towers");
        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        String building = "N1";
        String unit = "109";
        makeReadyBoardPage.createDesiredMakeReady(building,unit);
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.click(makeReadyBoardPage.overFlowTaskIcon1,"");
        makeReadyBoardPage.selectAction("Dispatch Inspection");
        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.wgpDropDown, makeReadyBoardPage.wgpDropDownOptions,"Any technician");
        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.techDropDown, makeReadyBoardPage.techDropDownOptions,"Bob Builder");
        makeReadyBoardPage.click(makeReadyBoardPage.dispatchButton, "Click on Submit button");
        makeReadyBoardPage.validateCompleteInsErrorMsg();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063559"})
    @Test(priority = 1, description = "Complete the make ready unit when there is an open Inspection task")
    public void MRB_1063559() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063559");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
       // makeReadyBoardPage.addTimeWorked();
        makeReadyBoardPage.createMrbInspection("Standard", "HVAC Inspection");
        makeReadyBoardPage.clickOnInsLink("HVAC Inspection");
        makeReadyBoardPage.clickOnToggleBtn();
        makeReadyBoardPage.dispatchMrbInspection();
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.validateCompleteMrbWithOpenIns();
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        /* makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete Unit");*/
        makeReadyBoardPage.verifyNoRecord();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1373115"})
    @Test(priority = 1, description = "[Building OFF] Create a make ready - Unit is occupied")
    public void  MRB_1373115() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1373115");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameReilly);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        String[] unitInfo = makeReadyBoardPage.verifyMandatoryFieldsOnMrbCreation("occupiedUnit");
        makeReadyBoardPage.searchUnitBasedOnType("occupiedUnit",unitInfo[0], unitInfo[1]);
        makeReadyBoardPage.validateUnitInfoInDetailPage("occupiedUnit", unitInfo[0], unitInfo[1]);
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1373118"})
    @Test(priority = 1, description = "[Building ON] Create a make ready - Unit is vacant")
    public void MRB_1373118() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1373118");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        String[] unitInfo = makeReadyBoardPage.verifyMandatoryFieldsOnMrbCreation("vacantUnit");
        makeReadyBoardPage.searchUnitBasedOnType("occupiedUnit",unitInfo[0], unitInfo[1]);
        makeReadyBoardPage.validateUnitInfoInDetailPage("vacantUnit",unitInfo[0], unitInfo[1]);
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1341389"})
    @Test(priority = 1, description = "Active tab - Unit with Move-out and Due Date but no Move-in")
    public void MRB_1341389() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1341389");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "Q");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.verifyUnitWithNoMoveIn("N");
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1341391"})
    @Test(priority = 1, description = "Completed Tab – Units with Move Out, Due date, and Move In")
    public void  MRB_1341391() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1341391");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "D");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        explicitWait(10);
        //        makeReadyBoardPage.completeToRevertUnit(building, sUnit,"Adams Stations");
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.verifyUnitsInfoInCompletedTab(building,sUnit);
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1608234"})
    @Test(priority = 1, description = "[createRelated SR on MR] Create related SR with Asset when there are multiple created assets with the same Location, category and item")
    public void MRB_1608234() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1608234");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        String building = "3";
        String unit1 = "71";
        makeReadyBoardPage.verifyAssetOnMrbCreation(building,unit1,"Flooring","Bedroom","Sub floor","Floor giving way","3 - High","multiple","NA");
        makeReadyBoardPage.searchBasic(building + "-" + unit1);
        makeReadyBoardPage.addServiceRequestToMrb("Flooring","Sub floor","Floor giving way","3 - High","multiple","asset6358421");
        makeReadyBoardPage.clickOnInsLink("Floor giving way");
        makeReadyBoardPage.verifyAssetDetails("asset6358421","associated");
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1608235"})
    @Test(priority = 1, description = "[createRelatedSR on MR] Create related SR with ONLY 1 created Asset with the same Location, category and item")
    public void MRB_1608235() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1608235");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        String building = "4";
        String unit = "82";
        makeReadyBoardPage.verifyAssetOnMrbCreation(building,unit,"Building exterior","Exterior","Roof","Roof leaks","3 - High","single","auto9090");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.addServiceRequestToMrb("Building exterior","Roof","Roof leaks","3 - High","single","auto9090");
        makeReadyBoardPage.clickOnInsLink("Roof leaks");
        makeReadyBoardPage.verifyAssetDetails("auto9090","associated");
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1608236"})
    @Test(priority = 1, description = "[createRelatedSR on MR] Create related SR withOUT Asset when there are multiple created assets with the same Location, category and item")
    public void   MRB_1608236() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1608236");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        String building = "4";
        String unit = "91";
        makeReadyBoardPage.verifyAssetOnMrbCreation(building,unit,"Building exterior","Exterior","Roof","Roof leaks","3 - High","mNotAssociated","NA");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.addServiceRequestToMrb("Building exterior","Roof","Roof leaks","3 - High","mNotAssociated","NA");
        makeReadyBoardPage.clickOnInsLink("Roof leaks");
        makeReadyBoardPage.verifyAssetDetails("Choose","notAssociated");
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1636180"})
    @Test(priority = 1, description = "[MRSR] Edit Service Request on SR task - Remove the Asset")
    public void MRB_1636180() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1636180");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        String building = "4";
        String unit = "78";
        makeReadyBoardPage.verifyAssetOnMrbCreation(building,unit,"Building exterior","Exterior","Roof","Roof leaks","3 - High","multiple","NA");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.addServiceRequestToMrb("Building exterior","Roof","Roof leaks","3 - High","multiple","MR900912");
        makeReadyBoardPage.clickOnInsLink("Roof leaks");
        makeReadyBoardPage.removeSrAsset();
        makeReadyBoardPage.verifyAssetDetails("Choose","notAssociated");
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1589050"})
    @Test(priority = 1, description = "[MR Feature] Create a Service Request assigned to Occupied Unit (when the Resident has Home, Work, and Phone/Cell numbers available)")
    public void MRB_1589050() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1589050");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        String building = "1";
        String unit = "18 - Meghana Bai";
        String sUnit = unit.split("-")[0].trim();
        makeReadyBoardPage.createDesiredMakeReady(building,unit);
        makeReadyBoardPage.addSrOnCreationOfMrb();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.verifyResidentInfo();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063542"})
    @Test(priority = 1, description = "Complete Unit Make Ready - Complete Unit - when Make ready items cannot be completed prior to residents move out is ENABLED")
    public void MRB_1063542() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063542");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "Q");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.validateCompleteUnitPriorToMoveOutDate();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063521"})
    @Test(priority = 1, description = "Create a make ready - Edit the make ready inspection checklist")
    public void MRB_1063521() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063521");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.editMrbInsChecklist();
        makeReadyBoardPage.changeMrbChecklistType("Standard","Move in/out Inspection");
        makeReadyBoardPage.createMrbWithRenovation();
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.verifyInsTaskCreated(propertyName);
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063593","1063442"})
    @Test(priority = 1, description = "Make Ready Board - Filters button on Active tab")
    public void MRB_1063593() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063593");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.addSrOnCreationOfMrb();
        makeReadyBoardPage.createMakeReady(building, unit, "D");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        String requestNum = makeReadyBoardPage.verifyInsTaskCreated(propertyName);
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.createMrbInspection("Standard", "HVAC Inspection");
        String[] insInfo = makeReadyBoardPage.clickOnInsLink("NA");
        String insNo = insInfo[1];
        System.out.println(insNo);
        makeReadyBoardPage.clickMakeReadyBoard();

        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building1 = mrbInfo[0];
        String unit1 = mrbInfo[1];
        makeReadyBoardPage.createMakeReady(building1, unit1,"Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        explicitWait(8);
        makeReadyBoardPage.verifyFilterButton(building, sUnit,requestNum, propertyName,insNo);
        explicitWait(7);
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.cancelMrbToRevertUnit();

        makeReadyBoardPage.searchBasic(building1 + "-" + unit1);
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063594"})
    @Test(priority = 1, description = "Make Ready Board - Filters button on Completed tab")
    public void  MRB_1063594() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063594");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.addSrOnCreationOfMrb();
        makeReadyBoardPage.createMakeReady(building, unit, "D");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        explicitWait(8);
        String requestNum = makeReadyBoardPage.verifyInsTaskCreated(propertyName);
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.createMrbInspection("Standard", "HVAC Inspection");
        String[] insInfo = makeReadyBoardPage.clickOnInsLink("HVAC Inspection");
        String insNo = insInfo[1];
        System.out.println(insNo);
        makeReadyBoardPage.clickMakeReadyBoard();
        //makeReadyBoardPage.addTimeWorked();
        int col=makeReadyBoardPage.getColumnNumberByCellText("Additional Tasks");
        makeReadyBoardPage.additionalTasksDetail(col+1, building,sUnit);
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
       /*makeReadyBoardPage.searchBasic(building+"-"+sUnit);
       makeReadyBoardPage.overFlowIcon.click();
       explicitWait(2);
       makeReadyBoardPage.selectAction("Complete Unit");
*/
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building1 = mrbInfo[0];
        String unit1 = mrbInfo[1];
        makeReadyBoardPage.createMakeReady(building1, unit1,"Y");
        makeReadyBoardPage.searchBasic(building1 + "-" + unit1);
        //makeReadyBoardPage.addTimeWorked();
        explicitWait(5);
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
//        makeReadyBoardPage.searchBasic(building1 + "-" + unit1);
//        makeReadyBoardPage.overFlowIcon.click();
//        explicitWait(2);
//        makeReadyBoardPage.selectAction("Complete Unit");


        makeReadyBoardPage.reactivateTabActivity.click();
        explicitWait(7);
        System.out.println("Req and Ins"+requestNum + insNo);
        makeReadyBoardPage.verifyFilterButton(building, sUnit,requestNum, propertyName,insNo);
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063519"})
    @Test(priority = 1, description = "Create a make ready - make ready tasks has assigned Work group from setup")
    public void MRB_1063519() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063519");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.verifyWgpSetup();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);
        makeReadyBoardPage.validateWgpOnSrTaskTile();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1790474"})
    @Test(priority = 1, description = "Complete Unit Make Ready - when Make Ready items can be completed prior to resident's move out is ENABLED")
    public void MRB_1790474() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1790474");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "Q");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);

        makeReadyBoardPage.click(makeReadyBoardPage.unitLink,"");
        explicitWait(7);
        makeReadyBoardPage.click(makeReadyBoardPage.editOverFlowIcon,"Click on Over Flowicon");
        makeReadyBoardPage.selectAction("Edit Unit Details");
        makeReadyBoardPage.SelectMoveOutDate();
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(3);
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.verifyCompletePriorToMoveOutDate("Make ready, Rekey exterior door locks",4);
        makeReadyBoardPage.completeSrFromDetailScreen();
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        makeReadyBoardPage.validateDefaultPage();
       /* makeReadyBoardPage.validateMrbUnitInfo("Make ready status","In progress","Make ready status");
        makeReadyBoardPage.revertMrbWithFutureMoveOutDate();
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete Unit");*/
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1747995"})
    @Test(priority = 1, description = "Create Make Ready - Occupied Unit with 30 or more characters Resident name")
    public void MRB_1747995() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1747995");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAnderson);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.validateMandatoryMrbFields();
        explicitWait(4);
        String building = "4";
        String unit = "403 - James Tucker";
        String sUnit = unit.split("-")[0].trim();
        makeReadyBoardPage.createDesiredMakeReady(building,unit);
        makeReadyBoardPage.createMakeReady(building, unit, "D");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);
        makeReadyBoardPage.validateMrbUnitInfo("Former resident","James Tucker","Former resident");
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.cancelMrbToRevertUnit();

    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063600","1063546"})
    @Test(priority = 1, description = "Make Ready Board - Verify UI of Unit View")
    public void MRB_1063600() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063600");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit,"D");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.validateRespondedOnDateAndTimeField("addParts");
        makeReadyBoardPage.verifyPartsInViewTaskDetails("Misc door hardware");
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.cancelIncompleteTask();
       /* makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete Unit");*/
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063565"})
    @Test(priority = 1, description = "Complete SR Task - Enable No parts used")
    public void MRB_1063565() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063565");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit,"Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.validateRespondedOnDateAndTimeField("doNotAddParts");
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.cancelIncompleteTask();
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete Unit");
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063545"})
    @Test(priority = 1, description = "Complete all SR tasks - Inventory used is required")
    public void MRB_1063545() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063545");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("McCully Towers");


        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit,"Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);

            makeReadyBoardPage.validateRespondedOnDateAndTimeField("noInventory");
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.cancelIncompleteTask();
      /*  makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete Unit");*/
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1861685"})
    @Test(priority = 1, description = "Complete Reopened SR task with Approved Charge")
    public void MRB_1861685() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1861685");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);
        String srNo = makeReadyBoardPage.addBillToResident();
        explicitWait(10);
         leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        chargeApprovalsPage.selectUnitNumber("Request Number", srNo);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage. clickOverFlow();
        chargeApprovalsPage.selectAction("Approve Charge");
        chargeApprovalsPage.approveCharge("Approved");
        chargeApprovalsPage.sleep();
        explicitWait(30);
        explicitWait(2);
        chargeApprovalsPage.approveCharge("Approved");

        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);
        makeReadyBoardPage.reOpenCompletedSr();
        makeReadyBoardPage.verifyChargeApprovalStatusOnSr("In progress","Approved");
        makeReadyBoardPage.completeSrTask();
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);
        makeReadyBoardPage.verifyChargeApprovalStatusOnSr("Completed","Approved");
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1861686"})
    @Test(priority = 1, description = "Complete Reopened SR task with Rejected Charge")
    public void MRB_1861686() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1861686");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);
        String srNo = makeReadyBoardPage.addBillToResident();
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        chargeApprovalsPage.selectUnitNumber("Request Number", srNo);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Reject Charge");
        chargeApprovalsPage.approveCharge("Rejected");
        chargeApprovalsPage.sleep();
        explicitWait(100);
        explicitWait(2);
        chargeApprovalsPage.approveCharge("Rejected");

        chargeApprovalsPage.sleep();
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);
        makeReadyBoardPage.reOpenCompletedSr();
        makeReadyBoardPage.verifyChargeApprovalStatusOnSr("In progress","Rejected");
        makeReadyBoardPage.completeSrTask();
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);
        makeReadyBoardPage.verifyChargeApprovalStatusOnSr("Completed","Rejected");
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1861687"})
    @Test(priority = 1, description = "Complete Reopened SR task with Waived Charge")
    public void MRB_1861687() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1861687");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        ChargeApprovalsPage chargeApprovalsPage = getPageFactory().getPageObject(ChargeApprovalsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);
        String srNo = makeReadyBoardPage.addBillToResident();
        leftMenu.clickAndSwitchToLeftMenu("Charge Approvals");
        chargeApprovalsPage.selectUnitNumber("Request Number", srNo);
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.clickOverFlow();
        chargeApprovalsPage.selectAction("Waive Charge");
        chargeApprovalsPage.approveCharge("Waived");
        chargeApprovalsPage.sleep();
        chargeApprovalsPage.sleep();
        explicitWait(100);
        explicitWait(2);
        chargeApprovalsPage.approveCharge("Waived");
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);
        makeReadyBoardPage.reOpenCompletedSr();
        makeReadyBoardPage.verifyChargeApprovalStatusOnSr("In progress","Waived");
        makeReadyBoardPage.completeSrTask();
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);
        makeReadyBoardPage.verifyChargeApprovalStatusOnSr("Completed","Waived");
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1034587"})
    @Test(priority = 1, description = "Edit Schedule on SR Task > View task details - Update/Change Schedule start date ONLY")
    public void MRB_1034587() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1034587");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "D");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);
        makeReadyBoardPage.clickOnSrTile("In progress ",4,"View Task Details");
        makeReadyBoardPage.editScheduleFromDetailsPage("Date",makeReadyBoardPage.getFutureDate(prodDtFormat,1),"NA");
        makeReadyBoardPage.verifyUpdatedScheduleInDetailsPage("Preferred/Scheduled date",makeReadyBoardPage.getFutureDate("MMM dd yyyy",1));
        makeReadyBoardPage.editScheduleFromDetailsPage("Date",makeReadyBoardPage.getFutureDate(prodDtFormat,2),"NA");
        makeReadyBoardPage.verifyUpdatedScheduleInDetailsPage("Preferred/Scheduled date",makeReadyBoardPage.getFutureDate("MMM dd yyyy",2));
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1034602"})
    @Test(priority = 1, description = "Edit Schedule on SR Task > View task details - Update/Change Schedule start time ONLY")
    public void MRB_1034602() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1034602");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "D");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);
        makeReadyBoardPage.clickOnSrTile("In progress ",4,"View Task Details");
        makeReadyBoardPage.editScheduleFromDetailsPage("Time","NA","10:00 am - 12:00 pm");
        makeReadyBoardPage.verifyUpdatedScheduleInDetailsPage("Preferred/Scheduled time","10:00 am");
        makeReadyBoardPage.editScheduleFromDetailsPage("Time","NA","12:00 pm - 02:00 pm");
        makeReadyBoardPage.verifyUpdatedScheduleInDetailsPage("Preferred/Scheduled time","12:00 pm");
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1034660"})
    @Test(priority = 1, description = "Edit Schedule on SR Task > View task details - Update/Change Schedule start date and time")
    public void MRB_1034660() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1034660");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(4);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "D");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);
        makeReadyBoardPage.clickOnSrTile("In progress ",4,"View Task Details");
        makeReadyBoardPage.editScheduleFromDetailsPage("DateTime",makeReadyBoardPage.getFutureDate(prodDtFormat,1),"10:00 am - 12:00 pm");
        makeReadyBoardPage.verifyUpdatedScheduleInDetailsPage("Preferred/Scheduled time","10:00 am");
        makeReadyBoardPage.verifyUpdatedScheduleInDetailsPage("Preferred/Scheduled date",makeReadyBoardPage.getFutureDate("MMM dd yyyy",1));
        makeReadyBoardPage.editScheduleFromDetailsPage("DateTime",makeReadyBoardPage.getFutureDate(prodDtFormat,2),"12:00 pm - 02:00 pm");
        makeReadyBoardPage.verifyUpdatedScheduleInDetailsPage("Preferred/Scheduled time","12:00 pm");
        makeReadyBoardPage.verifyUpdatedScheduleInDetailsPage("Preferred/Scheduled date",makeReadyBoardPage.getFutureDate("MMM dd yyyy",2));
        makeReadyBoardPage.clickMakeReadyBoard();
       // makeReadyBoardPage.cancelMrbToRevertUnit();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063516"})
    @Test(priority = 1, description = "Create a make ready - Inspection is added")
    public void MRB_1063516() throws ParseException {
        AtuReports.setTestCaseId("1063516");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.addInsUponCreationOfMrb("Standard", "Preventative Maintenance");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        String insNum = makeReadyBoardPage.verifyInsTaskCreated(propertyNameAdam);
        makeReadyBoardPage.verifyInsCreatedUnderUnit(insNum);
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.cancelMrbToRevertUnit();
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {""})
    @Test(priority = 1, description = "Create a make ready - Inspection is added")
    public void MRBUnit() throws ParseException {
        AtuReports.setTestCaseId("1063516");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.createMakeReady(building, unit, "Y");



        DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
        ((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(armStrong);
        List<Map<String, Object>> list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("MR"));
        String srNumber=list_DB.get(0).get("srNumber").toString();
        System.out.println("SRNUMBER"+srNumber);
        String unitID = list_DB.get(0).get("unitID").toString();
        Object[] params = new Object[]{unitID};

         list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("MRNumber"), params);
        String bldgId = list_DB.get(0).get("bldgId").toString();
        String bldgNumber = list_DB.get(0).get("unitNumber").toString();
        String x= bldgId+"-"+bldgNumber;
        System.out.println("number"+x);

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063223"})
    @Test(priority = 1, description = "Delete inventory used for Make Ready")
    public void MRB_1063223() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063223");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);


        leftMenu.clickAndSwitchToLeftMenu("Inventory");
        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);

        String nSN="00";
        String serialNumber="00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN= inventoryPage.addInventory("Whirlpool","White","Square Yard",invLoc,"Flooring","Sub floor","5150.000 - Advertising","Y","N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);

        inventoryPage.editInventory("Quantity On-Hand");
        serialNumber=inventoryPage.quantityOnHand("Y");

        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);

        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptions();
        makeReadyBoardPage.selectAction("View Task Details");
        makeReadyBoardPage.sleep();
       /* makeReadyBoardPage.click(makeReadyBoardPage.inventoryTab, "click on inventory tab");
        makeReadyBoardPage.VerifyText(makeReadyBoardPage.noItemsInventoryText);
        makeReadyBoardPage.sleep();
        makeReadyBoardPage.jsClick(makeReadyBoardPage.addInventoryButton, "Click on add inventory");
        makeReadyBoardPage.addInventory();*/

        serviceRequestsPage.addInventory(nSN,serialNumber,"Y");


        //String no= makeReadyBoardPage.getText(makeReadyBoardPage.invNumber);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        explicitWait(6);
        String name=inventoryPage.VerifyField(1,6);
        System.out.println("old"+name);
        explicitWait(2);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptions();
        makeReadyBoardPage.selectAction("View Task Details");
        makeReadyBoardPage.sleep();

        //Delete the Added Inventory record
        makeReadyBoardPage.click(makeReadyBoardPage.inventoryTab,"click on Inventory Tab");
        makeReadyBoardPage.DeleteInventory();
        makeReadyBoardPage.sleep();

        leftMenu.clickAndSwitchToLeftMenu("Inventory");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        explicitWait(6);
        String name1=inventoryPage.VerifyField(1,6);
        System.out.println("new"+name1);

        if(Integer.parseInt(name1) > Integer.parseInt(name))
        {
            inventoryPage.ValidateData("Verify that inventory >> on hand amount is increased", "true", "true");
        } else {
            inventoryPage.ValidateData("Verify that inventory >> on hand amount is not increased", "true", "false");

        }



    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063497"})
    @Test(priority = 1, description = "Make Ready Board - Active > Unit View - Export to Excel")
    public void Excel1063497() throws Exception {
        AtuReports.setTestCaseId("1063497");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);


        String path = System.getProperty("user.dir") + File.separator + "\\temp";
        File file=new File(path);
        deleteUnZippedfolder(path);
        try {
            deleteZipFile(file, "Active");
        }
        catch (Exception e)
        {

        }
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(2);

        explicitWait(3);
        String x = makeReadyBoardPage.unitViewCount.getText();
        String substringToRemove = "Unit View (";
        String substringToRemove1 = ")";

        String newString = x.replace(substringToRemove, "").trim();
        newString = newString.replace(substringToRemove1, "").trim();

        System.out.println(newString);
       // newString=newString.substring(newString.length()-1,newString.length());
        System.out.println("count" + newString);

        makeReadyBoardPage.click(makeReadyBoardPage.excelBtn, "");
        explicitWait(5);
        int count = verificationOfData("Active Make Ready Board (Unit View).xlsx");
        System.out.println("excel" + count);
        makeReadyBoardPage.VerifyExcelHeaders(System.getProperty("user.dir")+ File.separator + "\\temp"+ File.separator+"Active Make Ready Board (Unit View).xlsx");
        makeReadyBoardPage.ValidateData("Verify the Count matched excel to the application",newString, String.valueOf(count));
        deleteUnZippedfolder(path);
        try {
            deleteZipFile(file, "Active");
        }
        catch (Exception e)
        {

        }
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1730529","1063497"})
    @Test(priority = 1, description = "Export the completed Make readies in the Unit View using the default filters")
    public void Excel1730529() throws Exception {
        AtuReports.setTestCaseId("1730529");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);


        String path = System.getProperty("user.dir") + File.separator + "\\temp";
        File file=new File(path);
        deleteUnZippedfolder(path);
        try {
            deleteZipFile(file, "Active");
        }
        catch (Exception e)
        {

        }
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(2);

        explicitWait(3);
        String x = makeReadyBoardPage.unitViewCount.getText();
        String substringToRemove = "Unit View (";
        String substringToRemove1 = ")";

        String newString = x.replace(substringToRemove, "").trim();
        newString = newString.replace(substringToRemove1, "").trim();

        System.out.println("application"+newString);
        List<List<String>> tets= makeReadyBoardPage.getAllTableData("//*[@class='r-whitespace-no-wrap r-text-charcoal-dark fixed-column-table hydrated']");


        makeReadyBoardPage.click(makeReadyBoardPage.excelBtn, "");
        explicitWait(5);
        int count = verificationOfData("Active Make Ready Board (Unit View).xlsx");
        System.out.println("excel" + count);
        makeReadyBoardPage.checkData(tets,System.getProperty("user.dir")+ File.separator + "\\temp"+ File.separator+"Active Make Ready Board (Unit View).xlsx");
        makeReadyBoardPage.VerifyExcelHeaders(System.getProperty("user.dir")+ File.separator + "\\temp"+ File.separator+"Active Make Ready Board (Unit View).xlsx");
        makeReadyBoardPage.ValidateData("Verify the Count matched excel to the application",newString, String.valueOf(count));
        deleteUnZippedfolder(path);
        try {
            deleteZipFile(file, "Active");
        }
        catch (Exception e)
        {

        }

        makeReadyBoardPage.click(makeReadyBoardPage.taskViewCount,"");
        explicitWait(2);

        x = makeReadyBoardPage.taskViewCount.getText();
         substringToRemove = "Task View (";
         substringToRemove1 = ")";

        newString = x.replace(substringToRemove, "").trim();
        newString = newString.replace(substringToRemove1, "").trim();

        System.out.println("application task"+newString);
         tets= makeReadyBoardPage.getAllTableData("//*[@class='r-whitespace-no-wrap r-text-charcoal-dark fixed-column-table hydrated']");


        makeReadyBoardPage.click(makeReadyBoardPage.excelBtn, "");
        explicitWait(5);
       count = verificationOfData("Active Make Ready Board (Task View).xlsx");
        System.out.println("excel" + count);
        makeReadyBoardPage.ValidateData("Verify the Count matched excel to the application",newString, String.valueOf(count));
        deleteUnZippedfolder(path);
        try {
            deleteZipFile(file, "Active");
        }
        catch (Exception e)
        {

        }
    }

    @AzureTestCaseId(productName="SpendAndAccounting", testCaseIds = {"1730590"})
    @Test(priority = 2, description = "Export the completed Make readies in the Unit View - Filtered by specific unit number")
    public void Excel1730590() throws Exception {

        AtuReports.setTestCaseId("1730590");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);

        String path = System.getProperty("user.dir") + File.separator + "temp";
        File file = new File(path);

        deleteUnZippedfolder(path);

        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(4);

        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(5);

        makeReadyBoardPage.clickCompletedTab();
        explicitWait(3);

        makeReadyBoardPage.selectFilterOption("Unit Number");
        explicitWait(3);
        String firstUnit = makeReadyBoardPage.firstUnitRow.get(0).getText().trim();
        makeReadyBoardPage.searchBasic(firstUnit);
        makeReadyBoardPage.validateExcelWithUI(path, file);
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"2250565"})
    @Test(priority = 1, description = "Change the service issue of existing MRSR task to HWS - Resident must be present is selected by default")
    public void MRB_2250565() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2250565");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");

        //This is to create the MR for the same unit
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "Q");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.clickUnitLink();

        String srNo=makeReadyBoardPage.SRNumber();
        makeReadyBoardPage.click(makeReadyBoardPage.srNumberTxt,"");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.moveToElement(serviceRequestsPage.residentChb);
        boolean flag=serviceRequestsPage.residentChb.isSelected();
        if(flag)
        {
           //todo
        }
        {
            serviceRequestsPage.jsClick(serviceRequestsPage.residentChb,"");
        }
        serviceRequestsPage.Wait();
        serviceRequestsPage.Wait();

        serviceRequestsPage.selectDropDown(serviceRequestsPage.servicingEditCategoryDropDown,serviceRequestsPage.servicingEditCategoryDropDownOptions,"Flooring");
        serviceRequestsPage.selectDropDown(serviceRequestsPage.itemEditDropDown,serviceRequestsPage.itemEditDropDownOptions,"Vinyl tile");
        serviceRequestsPage.selectDropDown(serviceRequestsPage.issueEditDropDown,serviceRequestsPage.issueEditDropDownOptions,"Vinyl flooring damaged");
        serviceRequestsPage.VerifyHWSMessage();
        serviceRequestsPage.jsClick(serviceRequestsPage.CRBasedOnCurrentDateRadioBtn,"");
        serviceRequestsPage.ValidateData("verify the checkbox is Disabled", String.valueOf(serviceRequestsPage.residentChb.isEnabled()),"false");
        serviceRequestsPage. ValidateData("verify the checkbox is unchecked", String.valueOf(serviceRequestsPage.residentChb.isSelected()),"false");

        serviceRequestsPage.ClickEditSRSubmit();
        serviceRequestsPage.Wait();
        explicitWait(4);
        //  serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyTextGeneral("Resident must be present ", "No");
        //Click on 'Request Number'
        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.Wait();
        serviceRequestsPage.Wait();

        serviceRequestsPage.ValidateData("verify the checkbox is Disabled", String.valueOf(serviceRequestsPage.residentChb.isEnabled()),"false");
        serviceRequestsPage. ValidateData("verify the checkbox is unchecked", String.valueOf(serviceRequestsPage.residentChb.isSelected()),"false");


        explicitWait(5);

    }


    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"2149388"})
    @Test(priority = 2, description = "[CENTRALIZED MR] Bulk Complete Unit Make Ready - with Inspection tasks tha are still Dispatched/Scheduled")
    public void MRB_2149388() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2149388");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk,"");
        explicitWait(10);

        makeReadyBoardPage.CreateUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building1 = infoList[0];
        String unit1 = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        System.out.println("UNIT"+sUnit);
        makeReadyBoardPage.clickOnAddInspection();
        makeReadyBoardPage.selectChecklistType("Standard");
        explicitWait(3);
        makeReadyBoardPage.selectChecklistName("Preventative Maintenance");
        makeReadyBoardPage.click(makeReadyBoardPage.insSubmitBtn,"");
        explicitWait(4);
        makeReadyBoardPage.createMakeReadyWithCustomDates("N");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");

        makeReadyBoardPage.CreateUnit("occupiedUnit");
        String[] infoList2 = makeReadyBoardPage.returnUnitInfo();
        String building2 = infoList2[0];
        String unit2 = infoList2[1];
        String sUnit2 = infoList2[1].split("-")[0].trim();
        System.out.println("UNIT"+sUnit2);
        makeReadyBoardPage.clickOnAddInspection();
        makeReadyBoardPage.selectChecklistType("Standard");
        explicitWait(3);
        makeReadyBoardPage.selectChecklistName("Preventative Maintenance");
        makeReadyBoardPage.click(makeReadyBoardPage.insSubmitBtn,"");
        explicitWait(4);
        makeReadyBoardPage.createMakeReadyWithCustomDates("N");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");

        explicitWait(5);
        makeReadyBoardPage.click(makeReadyBoardPage.blkCompleteBtn,"");
        makeReadyBoardPage.bulkSelectMultipleUnits(sUnit);
        explicitWait(5);
        makeReadyBoardPage.click(makeReadyBoardPage.blkCompleteSubmitBtn,"");
        String toastMsg = "Inspections are not yet completed for unit "+building1+"-"+sUnit;
        System.out.println(toastMsg);
        makeReadyBoardPage.verifyToastMessage(toastMsg);
        explicitWait(5);
        makeReadyBoardPage.click(makeReadyBoardPage.blkCompleteCancelBtn,"");
        explicitWait(5);
        makeReadyBoardPage.click(makeReadyBoardPage.blkCompleteBtn,"");
        makeReadyBoardPage.bulkSelectMultipleUnits(sUnit2);
        explicitWait(5);
        makeReadyBoardPage.click(makeReadyBoardPage.blkCompleteSubmitBtn,"");
        String toastMsg2 = "Inspections are not yet completed for unit "+building2+"-"+sUnit2;
        System.out.println(toastMsg2);
        makeReadyBoardPage.verifyToastMessage(toastMsg2);
        explicitWait(5);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2147608","2148845","2149489","2147604","2147605"})
    @Test(priority = 1, description = "[CENTRALIZED MR] Basic search Unit Make Ready using Unit Number")
    public void MRB_2147608() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2147608");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk,"");
        explicitWait(10);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);

        makeReadyBoardPage.searchBasic("888");
        makeReadyBoardPage.verifyNoItems();
        //This is to create the MR for the same unit
        makeReadyBoardPage.CreateUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        String sName = infoList[1].split("-")[1].trim();
        makeReadyBoardPage.clickOnAddInspection();
        makeReadyBoardPage.selectChecklistType("Standard");
        explicitWait(3);
        makeReadyBoardPage.selectChecklistName("Preventative Maintenance");
        makeReadyBoardPage.click(makeReadyBoardPage.insSubmitBtn,"");
        explicitWait(4);
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "Q");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.clickMakeReadyUnit("No");
        String sr = makeReadyBoardPage.srRecordNumbers.get(0).getText();
        System.out.println("Service request Number: " + sr);
        explicitWait(2);
        List<String> inNumbers = makeReadyBoardPage.getINNumbers();
        String firstIN = inNumbers.get(0);
        System.out.println("FIRST IN Number: " + firstIN);
        makeReadyBoardPage.ValidateContainsData("Verify the former resident text",makeReadyBoardPage.residentText.getText(),sName);
        makeReadyBoardPage.verifyCheckList("Preventative Maintenance");
        makeReadyBoardPage.clickMakeReadyBoard();
        explicitWait(5);

        //Filter and validate using Service request number in Active tab

        makeReadyBoardPage.basicSearchText.clear();
        makeReadyBoardPage.filterIcon.click();
        explicitWait(2);
        makeReadyBoardPage.addSRToFilter(sr);
        makeReadyBoardPage.click(makeReadyBoardPage.applyFilterBtn,"clicked apply");
        explicitWait(5);
        String expectedCount= "1";
        String MakeReadyUnitViewCount = makeReadyBoardPage.unitViewCount.getText().trim();
        String actualCount = MakeReadyUnitViewCount.replaceAll("\\D+", "");
        makeReadyBoardPage.ValidateContainsData("Verify the unit view Count should match after entering the SR Number in Active Tab",expectedCount,actualCount);
        String expectedUnitNo = building + "-" + sUnit;
        makeReadyBoardPage.ValidateContainsData("Verify the unit Number should match after entering the SR Number in Active Tab",expectedUnitNo,makeReadyBoardPage.unitLink.getText());
        explicitWait(3);
        makeReadyBoardPage.clickUnitLink();
        explicitWait(3);
        boolean found = makeReadyBoardPage.isSrPresentIgnoringAlphabets(sr);
        makeReadyBoardPage.ValidateData("Verify SR " + sr + "exists", found ? "Yes" : "No", "Yes");
        makeReadyBoardPage.jsClick(makeReadyBoardPage.makeReadyBoardLnk," Breadcrumb ");
        explicitWait(3);


       // Filter and validate using Inspection number in Active Tab
        makeReadyBoardPage.filterIcon.click();
        explicitWait(2);
        makeReadyBoardPage.filterByRequestNo("Inspection Number");
        makeReadyBoardPage.sendKeys(makeReadyBoardPage.inspectionNumberText,firstIN,"Enterted the Inspection Number "+firstIN+"");
        makeReadyBoardPage.click(makeReadyBoardPage.applyFilterBtn,"clicked apply");
        explicitWait(5);
        expectedCount= "1";
        MakeReadyUnitViewCount = makeReadyBoardPage.unitViewCount.getText().trim();
        actualCount = MakeReadyUnitViewCount.replaceAll("\\D+", "");
        makeReadyBoardPage.ValidateContainsData("Verify the unit view Count should match after Entering the Inspection number ",expectedCount,actualCount);
        expectedUnitNo = building + "-" + sUnit;
        makeReadyBoardPage.ValidateContainsData("Verify the unit Number should match after Entering the Inspection number",expectedUnitNo,makeReadyBoardPage.unitLink.getText());
        explicitWait(3);
        makeReadyBoardPage.clickUnitLink();
        explicitWait(3);
        found = makeReadyBoardPage.isRecordPresent(firstIN);

        makeReadyBoardPage.ValidateData("Verify Inspection number " + firstIN + "exists", found ? "Yes" : "No", "Yes");
        makeReadyBoardPage.jsClick(makeReadyBoardPage.makeReadyBoardLnk," Breadcrumb ");
        explicitWait(3);

        // Filter and validate using Service request number in Completed Tab

        makeReadyBoardPage.clickCompletedTab();
        explicitWait(3);
        makeReadyBoardPage.getSelectedTab(makeReadyBoardPage.selectedTab);
        String unitTxt = makeReadyBoardPage.unitLink.getText();
        makeReadyBoardPage.jsClick(makeReadyBoardPage.unitLink," Unit Link ");
        explicitWait(3);
        String text = makeReadyBoardPage.srRecordNumbers.get(0).getText();
        System.out.println("Service request Number: " + text);
        List<String> inspectionNumbers = makeReadyBoardPage.getINNumbers();
        String insNo = inspectionNumbers.get(0);
        System.out.println("FIRST IN Number: " + insNo);
        explicitWait(3);
        makeReadyBoardPage.makeReadyBoardLnk.click();
        explicitWait(3);
        makeReadyBoardPage.filterIcon.click();
        explicitWait(2);
        makeReadyBoardPage.addSRToFilter(text);
        makeReadyBoardPage.click(makeReadyBoardPage.applyFilterBtn,"clicked apply");
        explicitWait(5);
        expectedCount= "1";
        MakeReadyUnitViewCount = makeReadyBoardPage.unitViewCount.getText().trim();
        actualCount = MakeReadyUnitViewCount.replaceAll("\\D+", "");
        makeReadyBoardPage.ValidateContainsData("Verify the unit view Count should match after entering the SR Number in Completed Tab",expectedCount,actualCount);
        makeReadyBoardPage.ValidateContainsData("Verify the unit Number should match after entering the SR Number in Completed Tab",unitTxt,makeReadyBoardPage.unitLink.getText());
        explicitWait(3);
        makeReadyBoardPage.clickUnitLink();
        explicitWait(3);
        found = makeReadyBoardPage.isSrPresentIgnoringAlphabets(text);
        makeReadyBoardPage.ValidateData("Verify SR " + text + "exists", found ? "Yes" : "No", "Yes");
        makeReadyBoardPage.jsClick(makeReadyBoardPage.makeReadyBoardLnk," Breadcrumb ");
        explicitWait(3);

        // Filter and validate using Inspection number in Completed Tab

        makeReadyBoardPage.filterIcon.click();
        explicitWait(2);
        makeReadyBoardPage.filterByRequestNo("Inspection Number");
        makeReadyBoardPage.sendKeys(makeReadyBoardPage.inspectionNumberText,insNo,"Enterted the Inspection Number "+insNo+"");
        makeReadyBoardPage.click(makeReadyBoardPage.applyFilterBtn,"clicked apply");
        explicitWait(5);
        expectedCount= "1";
        MakeReadyUnitViewCount = makeReadyBoardPage.unitViewCount.getText().trim();
        actualCount = MakeReadyUnitViewCount.replaceAll("\\D+", "");
        makeReadyBoardPage.ValidateContainsData("Verify the unit view Count should match after Entering the Inspection number ",expectedCount,actualCount);
        makeReadyBoardPage.ValidateContainsData("Verify the unit Number should match after Entering the Inspection number",unitTxt,makeReadyBoardPage.unitLink.getText());
        explicitWait(3);
        makeReadyBoardPage.clickUnitLink();
        explicitWait(3);
        found = makeReadyBoardPage.isRecordPresent(insNo);
        makeReadyBoardPage.ValidateData("Verify Inspection number " + insNo + "exists", found ? "Yes" : "No", "Yes");
        makeReadyBoardPage.jsClick(makeReadyBoardPage.makeReadyBoardLnk," Breadcrumb ");
        explicitWait(3);

        DeleteRecords(armStrong);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2149512","2149517","2149408","2149515","2153489","2157194","2157216","2157217","2157193"})
    @Test(priority = 1, description = "[CENTRALIZED MR] Complete Unit Make Ready - with SR tasks ONLY on MR List view > 3-dotted menu > Complete unit")
    public void MRB_2149512() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2149512");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk,"");
        explicitWait(10);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        //This is to create the MR for the same unit
        makeReadyBoardPage.CreateUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        String sName = infoList[1].split("-")[1].trim();

        explicitWait(4);
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);

        makeReadyBoardPage.createMrbInspection("Standard", "HVAC Inspection");
        makeReadyBoardPage.clickMakeReadyBoard();
        explicitWait(3);
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.click(makeReadyBoardPage.overFlowCentralIcon,"");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.verifyToastMessage("Inspections are not yet completed!");
        makeReadyBoardPage.clickUnitLink();

        String[] insInfo = makeReadyBoardPage.clickOnInsLink("HVAC Inspection");
        makeReadyBoardPage.clickOnToggleBtn();
        makeReadyBoardPage.dispatchMrbInspection();
        makeReadyBoardPage.addDetailsTimeWorked();
        inspectionsPage.clickOnGeneralTab();
        makeReadyBoardPage.verifyCompleteInsAsidePanel(insInfo, propertyCentral);
        makeReadyBoardPage.addResponsesToChecklist();
        makeReadyBoardPage.clickOnInsHyperLink();
        inspectionsPage.completeInsFormDetailPage();
        explicitWait(5);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk,"");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.click(makeReadyBoardPage.overFlowCentralIcon,"");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        String firstSRrecord =  makeReadyBoardPage.selectSRRecords();

        makeReadyBoardPage.clickCompletedTab();
        makeReadyBoardPage.clickCompleted(building,sUnit,firstSRrecord);

        makeReadyBoardPage.clickUnitLink();
        explicitWait(3);
        makeReadyBoardPage.verifyCommentInActivityTab();
         DeleteRecords(armStrong);

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"2149526"})
    @Test(priority = 1, description = "[CENTRALIZED MR] Create Unit Make Ready with Additional SR tasks")
    public void MRB_2149526() throws InterruptedException {
        AtuReports.setTestCaseId("2149526");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk,"");
        explicitWait(10);
        makeReadyBoardPage.CreateUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReadyAddService(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);
        makeReadyBoardPage.clickMakeReadyUnit("Yes");
        makeReadyBoardPage.verifyAddedSR("Dryer area is dirty");
        makeReadyBoardPage.clickMakeReadyBoard();
        DeleteRecords(armStrong);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2153484","2153485","2153490"})
    @Test(priority = 1, description = "[CENTRALIZED MR] Create Make Ready for an Occupied Unit - Add Custom Type Inspection tasks")
    public void MRB_2153484() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2147608");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk,"");
        explicitWait(10);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);

        //This is to create the MR for the same unit
        makeReadyBoardPage.CreateUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        String sName = infoList[1].split("-")[1].trim();
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        explicitWait(2);
        makeReadyBoardPage.clickOnAddInspection();
        makeReadyBoardPage.selectChecklistType("Custom");
        explicitWait(3);
        makeReadyBoardPage.selectChecklistName("CPO INSPECTION");
        makeReadyBoardPage.click(makeReadyBoardPage.insSubmitBtn,"");
        explicitWait(4);

        makeReadyBoardPage.createMakeReady(building, unit, "Q");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.clickMakeReadyUnit("No");
        makeReadyBoardPage.ValidateContainsData("Verify the former resident text",makeReadyBoardPage.residentText.getText(),sName);
        makeReadyBoardPage.verifyCheckList("CPO INSPECTION");
        makeReadyBoardPage.clickMakeReadyBoard();
        DeleteRecords(armStrong);


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2147598","2147599","2147614","2147615","2147616"})
    @Test(priority = 1, description = "[CENTRALIZED MR] Filter Unit Make Ready using Building")
    public void MRB_2147598() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2147598");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropAdam);
        explicitWait(4);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk, "");
        explicitWait(10);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        String bldUnitNo = makeReadyBoardPage.unitLinks.get(0).getText();
        String[] parts = bldUnitNo.split("\\s*-\\s*");
        if (parts.length == 2) {
            String building = parts[0].trim();
            String unit = parts[1].trim();
            System.out.println("Building: " + building);
            System.out.println("Unit: " + unit);
            makeReadyBoardPage.filterByBuildingAndUnit(building, unit);
        }
        explicitWait(3);
        makeReadyBoardPage.clickCompletedTab();
        makeReadyBoardPage.click(makeReadyBoardPage.makeReadyCompletedOptionBtn,"");
        explicitWait(3);
        makeReadyBoardPage.verifyDropDownValues("Completed This Month","true");
        makeReadyBoardPage.verifyDropDownValues("Completed Last Month","true");
        makeReadyBoardPage.verifyDropDownValues("Canceled Past 7 Days","true");
        explicitWait(3);
        makeReadyBoardPage.makeReadyCompletedOptionBtn.click();
        explicitWait(3);

        makeReadyBoardPage.clickCompletedTab();
        explicitWait(3);
        //Filter and validate by Completed This Month in Completed tab
        makeReadyBoardPage.filterByCompletetOrCanceled("Completed This Month");
        makeReadyBoardPage.verifyUnitsWithMonthValidation("Make ready status");
        explicitWait(2);
        makeReadyBoardPage.refresh();
        explicitWait(7);

        //Filter and validate by Completed Last Month in Completed tab
        makeReadyBoardPage.filterByCompletetOrCanceled("Completed Last Month");
        makeReadyBoardPage.verifyUnitsWithMonthValidation("Make ready status");
        explicitWait(2);
        makeReadyBoardPage.refresh();
        explicitWait(7);

        //Filter and validate by Canceled Past 7 Days in Completed tab
        makeReadyBoardPage.filterByCompletetOrCanceled("Canceled Past 7 Days");
        makeReadyBoardPage.verifyUnitsWithMonthValidation("Make ready status");
        makeReadyBoardPage.filterByBuildingAndUnit("1" , "102");
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"2149527"})
    @Test(priority = 1, description = "[CENTRALIZED MR] Add Additional SR tasks on MR Unit details Page")
    public void MRB_2149527() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2149527");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk,"");
        explicitWait(10);
        makeReadyBoardPage.CreateUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
       makeReadyBoardPage.clickUnitLink();
       makeReadyBoardPage.addServiceRequest();
       explicitWait(5);
       makeReadyBoardPage.verifyAddedSR("Touch up paint");
     //   makeReadyBoardPage.verifyAddedSR("Dryer area is dirty");
        makeReadyBoardPage.clickMakeReadyBoard();
        DeleteRecords(armStrong);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2154811"})
    @Test(priority = 1, description = "Cancel Unit Make Ready without Inspection on Make Ready List View")
    public void MRB_2154811() throws ParseException {
        AtuReports.setTestCaseId("2154811");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk,"");
        explicitWait(10);
        makeReadyBoardPage.CreateUnit("vacantUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.clickUnitLink();
        makeReadyBoardPage.click(makeReadyBoardPage.editOverFlowIcon,"");
        makeReadyBoardPage.selectAction("Cancel Unit Make Ready");
        makeReadyBoardPage.cancelMakeReadyUnit();
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.verifyNoItem();
        DeleteRecords(armStrong);

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"2148846"})
    @Test(priority = 1, description = "[CENTRALIZED MR] Create Make Ready for an Vacant Unit - For Renovation")
    public void MRB_2148846() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2148846");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk,"");
        explicitWait(10);
        makeReadyBoardPage.CreateUnit("vacantUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit,"Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.clickMakeReadyUnit("Yes");
        makeReadyBoardPage.clickMakeReadyBoard();
      DeleteRecords(propertyName);

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"2148847"})
    @Test(priority = 1, description = "[CENTRALIZED MR] Create Make Ready for an Vacant Unit")
    public void MRB_2148847() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2148847");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk,"");
        explicitWait(10);
        makeReadyBoardPage.CreateUnit("vacantUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit,"N");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.clickMakeReadyUnit("No");
        makeReadyBoardPage.clickMakeReadyBoard();
        DeleteRecords(armStrong);

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"2154814"})
    @Test(priority = 2, description = "[CENTRALIZED MR] Cancel Unit Make Ready on Make Ready Board > 3 dot")
    public void MRB_2154814() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2154814");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.makeReadyboardLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk,"");
        explicitWait(10);


        makeReadyBoardPage.CreateUnit("vacantUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        makeReadyBoardPage.createMakeReady(building, unit,"Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.click(makeReadyBoardPage.unitLink, "");
        explicitWait(5);
        String SR  = makeReadyBoardPage.firstSR.getText();
        explicitWait(5);
        makeReadyBoardPage.click(makeReadyBoardPage.makeReadyBoardLnk,"");
        explicitWait(5);
        makeReadyBoardPage.click(makeReadyBoardPage.overFlowActiveTaskIcon,"clicked three dots");
        makeReadyBoardPage.selectAction("Cancel Unit Make Ready");
        makeReadyBoardPage.cancelMakeReadyUnit();

        makeReadyBoardPage.clickCompletedTab();
        makeReadyBoardPage.filterIcon.click();
        explicitWait(2);
        makeReadyBoardPage.addSRToFilter(SR);
        makeReadyBoardPage.click(makeReadyBoardPage.applyFilterBtn,"clicked apply");
        explicitWait(5);
        makeReadyBoardPage.validateMrbUnitInfo("Make ready status","Canceled","Make ready status");
        makeReadyBoardPage.verifyStatusForAllSRs("Canceled");
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"2148804"})
    @Test(priority = 1, description = "[CENTRALIZED MR] Bulk Assign Tasks")
    public void MRB_2148804() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2148804");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();

        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk,"");
        explicitWait(10);

        makeReadyBoardPage.CreateUnit("vacantUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        makeReadyBoardPage.createMakeReady(building, unit,"Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.click(makeReadyBoardPage.overFlowActiveTaskIcon,"clicked three dots");
        makeReadyBoardPage.selectAction("Bulk Assign Task");

        BasePage.ValidateData("Validate Work Group Drop down is displayed", "true", String.valueOf(makeReadyBoardPage.bulkAssignWgpDropdown1.isDisplayed()));
        BasePage.ValidateData("Validate Work Group Drop down displays Choose", "Choose", makeReadyBoardPage.bulkAssignWgpDropdown1.getText());
        BasePage.ValidateData("Validate Work Technician drop down is displayed", "true", String.valueOf(makeReadyBoardPage.bulkAssignTechDropdown.isDisplayed()));
        BasePage.ValidateData("Validate Work Technician drop down is Disabled", "false", String.valueOf(makeReadyBoardPage.bulkAssignTechDropdown.isEnabled()));
        BasePage.ValidateData("Validate Tasks drop down is displayed", "true", String.valueOf(makeReadyBoardPage.bulkAssignTaskDropdown.isDisplayed()));
        BasePage.ValidateData("Validate Tasks drop down displays Choose", "Choose", makeReadyBoardPage.bulkAssignTaskDropdown.getText());
        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.bulkAssignWgpDropdown1, makeReadyBoardPage.bulkAssignWgpDropdownOptions1, "Any technician");
        explicitWait(5);
        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.bulkAssignTechDropdown, makeReadyBoardPage.bulkAssignTechDropdownOptions, "Adam Smith");
        explicitWait(5);
        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.bulkAssignTaskDropdown, makeReadyBoardPage.bulkAssignTaskDropdownOptions, "Select All");
        explicitWait(5);
        makeReadyBoardPage.moveToElement(makeReadyBoardPage.bulkAssignSubmitBtn);
        makeReadyBoardPage.bulkAssignSubmitBtn.click();
        makeReadyBoardPage.verifyToastMessage("Assignment Successful!");
        explicitWait(2);
        makeReadyBoardPage.verifyAssignedToForAllSRs(technicianName);
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"2445495"})
    @Test(priority = 2, description = "[Centralized Facilities] Filter the Open Tasks Widget by 'Day' for Make Readies")
    public void MRB_2445495() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2445495");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        CentralizedFacilitiesPage centralizedFacilitiesPage = getPageFactory().getPageObject(CentralizedFacilitiesPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        explicitWait(8);
        topMenu.selectAllPropertiesExcept(propertyNameAdam);
        makeReadyBoardPage.click(topMenu.okBtn,"");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Centralized Facilities");
        explicitWait(5);
        centralizedFacilitiesPage.scrollDown();
        centralizedFacilitiesPage.scrollDown();
        makeReadyBoardPage.selectDropDown(centralizedFacilitiesPage.dayDropdown,centralizedFacilitiesPage.dayDropdownOptions,"Last 7 days");
        explicitWait(5);
        String openMrsCount = centralizedFacilitiesPage.mrLnk.getText();
        makeReadyBoardPage.click(centralizedFacilitiesPage.mrLnk,"clicked on Grand Total");
        explicitWait(5);
        String totalMrsCount = makeReadyBoardPage.getUnitCountDisplayed();
        makeReadyBoardPage.validateAllUnitCounts(openMrsCount,totalMrsCount);
        leftMenu.clickAndSwitchToLeftMenu("Centralized Facilities");
        explicitWait(5);
        centralizedFacilitiesPage.scrollDown();
        centralizedFacilitiesPage.scrollDown();
        makeReadyBoardPage.selectDropDown(centralizedFacilitiesPage.dayDropdown,centralizedFacilitiesPage.dayDropdownOptions,"This month");
        explicitWait(5);
        String openMrsCount1 = centralizedFacilitiesPage.mrLnk.getText();
        makeReadyBoardPage.click(centralizedFacilitiesPage.mrLnk,"clicked on Grand Total");
        explicitWait(5);
        String totalMrsCount1 = makeReadyBoardPage.getUnitCountDisplayed();
        makeReadyBoardPage.validateAllUnitCounts(openMrsCount1,totalMrsCount1);
        leftMenu.clickAndSwitchToLeftMenu("Centralized Facilities");
        explicitWait(5);
        centralizedFacilitiesPage.scrollDown();
        centralizedFacilitiesPage.scrollDown();
        makeReadyBoardPage.selectDropDown(centralizedFacilitiesPage.dayDropdown,centralizedFacilitiesPage.dayDropdownOptions,"Overdue");
        explicitWait(5);
        String openMrsCount2 = centralizedFacilitiesPage.mrLnk.getText();
        makeReadyBoardPage.click(centralizedFacilitiesPage.mrLnk,"clicked on Grand Total");
        explicitWait(5);
        String totalMrsCount2 = makeReadyBoardPage.getUnitCountDisplayed();
        makeReadyBoardPage.validateAllUnitCounts(openMrsCount2,totalMrsCount2);
        leftMenu.clickAndSwitchToLeftMenu("Centralized Facilities");
        explicitWait(5);
        centralizedFacilitiesPage.scrollDown();
        centralizedFacilitiesPage.scrollDown();
        String firstpropcount = centralizedFacilitiesPage.getFirstOpenMRPropertyCount();
        makeReadyBoardPage.click(centralizedFacilitiesPage.openMrPropertyLnk,"clicked on property");
        String totalcount = makeReadyBoardPage.getUnitCountDisplayed();
        makeReadyBoardPage.validateAllUnitCounts(firstpropcount,totalcount);
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"2445493"})
    @Test(priority = 2, description = "[Centralized Facilities] Filter the Open Tasks Widget by 'Property' for make ready")
    public void MRB_2445493() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2445493");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        CentralizedFacilitiesPage centralizedFacilitiesPage = getPageFactory().getPageObject(CentralizedFacilitiesPage.class);
        Page page = getPageFactory().getPageObject(CentralizedFacilitiesPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        explicitWait(8);
        topMenu.selectAllPropertiesExcept("Adams Station");
        makeReadyBoardPage.click(topMenu.okBtn,"");
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Centralized Facilities");
        makeReadyBoardPage.click(centralizedFacilitiesPage.propertyDropdown,"");
        explicitWait(10);
        centralizedFacilitiesPage.verifyTop3OpenMRs(centralizedFacilitiesPage.mRTop3Lnk);
        String openMrsCount = centralizedFacilitiesPage.mrLnk.getText();
        makeReadyBoardPage.click(centralizedFacilitiesPage.mrLnk,"clicked on open MRs");
        explicitWait(10);
        String totalMrsCount = makeReadyBoardPage.getUnitCountDisplayed();
        makeReadyBoardPage.validateAllUnitCounts(openMrsCount,totalMrsCount);
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Centralized Facilities");
        explicitWait(5);
        page.scrollDown();
        page.scrollDown();
        makeReadyBoardPage.click(centralizedFacilitiesPage.mrLnk,"clicked on grand total of MRs");
        leftMenu.clickAndSwitchToLeftMenu("Centralized Facilities");
        page.scrollDown();
        page.scrollDown();
        makeReadyBoardPage.unselectDropDown(centralizedFacilitiesPage.propertyDropdown,centralizedFacilitiesPage.propertyDropdownOptions,"Select All");
        makeReadyBoardPage.click(centralizedFacilitiesPage.propertyDropdown,"");
        explicitWait(5);
        makeReadyBoardPage.selectDropDown(centralizedFacilitiesPage.propertyDropdown,centralizedFacilitiesPage.propertyDropdownOptions,"Shepard Station");
        makeReadyBoardPage.click(centralizedFacilitiesPage.propertyDropdown,"");
        explicitWait(5);
        centralizedFacilitiesPage.isElementNotDisplayedCentralizedFacilities(centralizedFacilitiesPage.openMrsTitle,"Open MRs tile for Turn Caddy property");
        explicitWait(10);
        makeReadyBoardPage.unselectDropDown(centralizedFacilitiesPage.propertyDropdown,centralizedFacilitiesPage.propertyDropdownOptions,"Shepard Station");
        makeReadyBoardPage.click(centralizedFacilitiesPage.propertyDropdown,"");
        explicitWait(5);
        makeReadyBoardPage.selectDropDown(centralizedFacilitiesPage.propertyDropdown,centralizedFacilitiesPage.propertyDropdownOptions,"Allen Heights");
        makeReadyBoardPage.click(centralizedFacilitiesPage.propertyDropdown,"");
        explicitWait(10);
        centralizedFacilitiesPage.isElementDisplayedCentralizedFacilities(centralizedFacilitiesPage.openMrsTitle,"Open MRs tile for non Turn Caddy property");
        String openMrsCount1 = centralizedFacilitiesPage.mrLnk.getText();
        makeReadyBoardPage.click(centralizedFacilitiesPage.openMrPropertyLnk,"Clicked on property name");
        String totalMrsCount1 = makeReadyBoardPage.getUnitCountDisplayed();
        makeReadyBoardPage.validateAllUnitCounts(openMrsCount1,totalMrsCount1);
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1359493"})
    @Test(priority = 2, description = "Update Move in date with the same as Due date on the make ready unit")
    public void MRB_1359493() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1359493");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk,"");
        explicitWait(10);
        makeReadyBoardPage.CreateUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUni = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit,"N");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(sUni);
        makeReadyBoardPage.click(makeReadyBoardPage.unitLink,"");
        explicitWait(5);
        makeReadyBoardPage.click(makeReadyBoardPage.editOverFlowIcon,"");
        makeReadyBoardPage.selectAction("Edit Unit Details");
        explicitWait(5);
        makeReadyBoardPage.editUnitMoveInSameAsDueDate();
        explicitWait(5);
        makeReadyBoardPage.click(makeReadyBoardPage.editUnitSaveBtn,"clicked on save");
        makeReadyBoardPage.verifyToastMessage("Make ready board details modified successfully!");
        explicitWait(5);
        makeReadyBoardPage.click(makeReadyBoardPage.editOverFlowIcon,"");
        makeReadyBoardPage.selectAction("Edit Unit Details");
        makeReadyBoardPage.editUnitMoveInTimeSameAsDueTime();
        makeReadyBoardPage.click(makeReadyBoardPage.editUnitSaveBtn,"clicked on save");
        makeReadyBoardPage.verifyToastMessage("Make ready board details modified successfully!");
        explicitWait(5);
        makeReadyBoardPage.validateMoveInDtSameAsDueDate();
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"848646","1446689","1445511","1445677","1445507"})
    @Test(priority = 1, description = "Complete SR Task from the Task card with no required actions - Move-out date is past date")
    public void MRB_Prod_848646() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("848646");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        // loginPage.clickAndSwitchToWindow("Facilities");
            topMenu.selectPropertyFromPropertySelectorFromScript(propertyMRB);
        explicitWait(2);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.createMakeReady(building, unit,"Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);

        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptions();
        makeReadyBoardPage.selectAction("Complete Task");
        makeReadyBoardPage.ClickSubmitTask_Prod();
        makeReadyBoardPage.ClickCompletedTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptionsSingleTask();
        makeReadyBoardPage.selectAction("View Task Details");
        makeReadyBoardPage.clickActivity();
        makeReadyBoardPage.Wait();
        makeReadyBoardPage.verifyCompleteRecord_prod("Completed");
        makeReadyBoardPage.Wait();
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.searchBasic(unit);
        makeReadyBoardPage.clickMakeReadyUnit("Yes");
        makeReadyBoardPage.clickMakeReadyBoard();
        //makeReadyBoardPage.addTimeWorked();
        makeReadyBoardPage.clickOverFlowTask();
        makeReadyBoardPage.moveToElement(makeReadyBoardPage.overFlowIcon);
        makeReadyBoardPage.overFlowIcon.click();
        makeReadyBoardPage.selectAction("Complete All Tasks");
        makeReadyBoardPage.selectSRRecords();
        //makeReadyBoardPage.searchBasic(building + "-" + unit);

        /*makeReadyBoardPage.verifyStatus("Completed");
        makeReadyBoardPage.clickOverFlowTask();
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");*/
        makeReadyBoardPage.clickCompletedTab();
        makeReadyBoardPage.clickCompleted_Prod(building, unit);
        // makeReadyBoardPage.sortByMoveOutDate();
        makeReadyBoardPage.clickOverFlow("reActivate");
        makeReadyBoardPage.selectAction("Re-Activate Unit");
        makeReadyBoardPage.clickActiveUnit();
        makeReadyBoardPage.Wait();
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.clickUnitLink();
        makeReadyBoardPage.clickReactivateActivity();
        makeReadyBoardPage.verifyReActivateRecord("Re-opened");

        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.Wait();
        makeReadyBoardPage.overFlowIcon.click();
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1445510","1643714"})
    @Test(priority = 1, description = "Assign SR Task from the Task card to Work group and technician")
    public void MRB_Prod_1445510() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1445510");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyMRB);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptions();
        makeReadyBoardPage.selectAction("Assign Task");
        makeReadyBoardPage.ClickAssignTask("N");
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1445507"})
    @Test(priority = 1, description = "Create a make ready for an occupied unit")
    public void MRB_Prod_1445507() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1445507");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyMRB);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit,"N");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);

        makeReadyBoardPage.clickMakeReadyUnit("No");
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.click(makeReadyBoardPage.unitLink,"");
        explicitWait(7);
        makeReadyBoardPage.click(makeReadyBoardPage.editOverFlowIcon,"Click on Over Flowicon");
        makeReadyBoardPage.selectAction("Edit Unit Details");
        makeReadyBoardPage.SelectMoveOutDate();
        //makeReadyBoardPage.EditUnitDetails();
        // makeReadyBoardPage. click(makeReadyBoardPage.editUnitSaveBtn, "Click on Save button");


    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"843319"})
    @Test(priority = 1, description = "Create a make ready for renovation on a vacant unit - Building On")
    public void MRB_Prod_843319() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("843319");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyMRB);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("vacantUnit");
        String[] mrbInfo = makeReadyBoardPage.returnUnitInfo();
        String building = mrbInfo[0];
        String unit = mrbInfo[1];
        makeReadyBoardPage.createMakeReady(building, unit,"Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + unit);
        makeReadyBoardPage.clickMakeReadyUnit("Yes");
        makeReadyBoardPage.clickMakeReadyBoard();

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"2255057"})
    @Test(priority = 2, description = "[CentralizedMR] Reactivate Completed Unit Make Ready - when there is an In progress Unit Make Ready for a Vacant Unit")
    public void MRB_2255057() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2255057");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropAdam);
        explicitWait(4);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk, "");
        explicitWait(10);
        makeReadyBoardPage.returnUnits("vacantUnit","Property Dropdown",propertyNameAdam,"1");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "N");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.clickUnitLink();
        String[] insInfo = makeReadyBoardPage.clickOnInsLink("temp");
        makeReadyBoardPage.clickOnToggleBtn();
        makeReadyBoardPage.dispatchMrbInspection();
        makeReadyBoardPage.addDetailsTimeWorked();
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.clickOnGeneralTab();
        makeReadyBoardPage.verifyCompleteInsAsidePanel(insInfo, propertyCentral);
        makeReadyBoardPage.addResponsesToChecklist();
        makeReadyBoardPage.clickOnInsHyperLink();
        inspectionsPage.completeInsFormDetailPage();
        explicitWait(5);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk,"");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.click(makeReadyBoardPage.overFlowCentralIcon,"");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        String firstSRrecord =  makeReadyBoardPage.selectSRRecords();
        explicitWait(3);
        makeReadyBoardPage.clickCompletedTab();
        makeReadyBoardPage.clickCompleted(building, unit,firstSRrecord);
        makeReadyBoardPage.verifyBuildingUnitNumberCompletedTab(building,unit);
        explicitWait(2);
        makeReadyBoardPage.clickActiveUnit();
        makeReadyBoardPage.clickMakeReadyButton();
        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.propertyTypeDropDown, makeReadyBoardPage.propertyTypeDropDownOptions, propertyNameAdam);
        explicitWait(2);
        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.buildingDropDown, makeReadyBoardPage.buildingDropDownOptions, building);
        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.unitIdDropDown, makeReadyBoardPage.unitIDDropDownOptions, unit);
        makeReadyBoardPage.createMakeReady(building, unit, "N");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.clickCompletedTab();
        makeReadyBoardPage.clickCompleted(building, unit,firstSRrecord);
        makeReadyBoardPage.overFlowCentralIcon.click();
        makeReadyBoardPage.completedTabReactivateUnit.click();
        makeReadyBoardPage.verifyToastMessage("Make ready in progress exists for this unit.");
        makeReadyBoardPage.clickUnitLink();
        makeReadyBoardPage.click(makeReadyBoardPage.editOverFlowIcon, "Clicked Over Flow Icon in view unit details");
        makeReadyBoardPage.completedTabReactivateUnit.click();
        makeReadyBoardPage.verifyToastMessage("Make ready in progress exists for this unit.");

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"2255123"})
    @Test(priority = 2, description = "[CentralizedMR] Reactivate Completed Unit Make Ready - when Unit is occupied ")
    public void MRB_2255123() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2255123");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropAdam);
        explicitWait(4);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk, "");
        explicitWait(10);
        makeReadyBoardPage.returnUnits("occupiedUnit","Property Dropdown",propertyNameAdam,"1");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "N");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.clickUnitLink();
        String[] insInfo = makeReadyBoardPage.clickOnInsLink("temp");
        makeReadyBoardPage.clickOnToggleBtn();
        makeReadyBoardPage.dispatchMrbInspection();
        makeReadyBoardPage.addDetailsTimeWorked();
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.clickOnGeneralTab();
        makeReadyBoardPage.verifyCompleteInsAsidePanel(insInfo, propertyCentral);
        makeReadyBoardPage.addResponsesToChecklist();
        makeReadyBoardPage.clickOnInsHyperLink();
        inspectionsPage.completeInsFormDetailPage();
        explicitWait(5);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk,"");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.click(makeReadyBoardPage.overFlowCentralIcon,"");
        makeReadyBoardPage.selectAction("Complete All Tasks");
        String firstSRrecord =  makeReadyBoardPage.selectSRRecords();
        explicitWait(3);
        makeReadyBoardPage.clickCompletedTab();
        makeReadyBoardPage.clickCompleted(building, sUnit,firstSRrecord);
        makeReadyBoardPage.verifyBuildingUnitNumberCompletedTab(building,sUnit);
        explicitWait(2);
        makeReadyBoardPage.clickActiveUnit();
        makeReadyBoardPage.clickMakeReadyButton();
        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.propertyTypeDropDown, makeReadyBoardPage.propertyTypeDropDownOptions, propertyNameAdam);
        explicitWait(2);
        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.buildingDropDown, makeReadyBoardPage.buildingDropDownOptions, building);
        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.unitIdDropDown, makeReadyBoardPage.unitIDDropDownOptions, unit);
        makeReadyBoardPage.createMakeReady(building, unit, "N");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.clickCompletedTab();
        makeReadyBoardPage.clickCompleted(building, sUnit,firstSRrecord);
        makeReadyBoardPage.overFlowCentralIcon.click();
        makeReadyBoardPage.completedTabReactivateUnit.click();
        makeReadyBoardPage.verifyToastMessage("Unit is currently occupied.");
        makeReadyBoardPage.clickUnitLink();
        makeReadyBoardPage.click(makeReadyBoardPage.editOverFlowIcon, "Clicked Over Flow Icon in view unit details");
        makeReadyBoardPage.completedTabReactivateUnit.click();
        makeReadyBoardPage.verifyToastMessage("Unit is currently occupied.");

    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2248078"})
    @Test(priority = 2, description = "Verify that the feature refreshes every time Make Ready Board is clicked on the left pane")
    public void MRB_2248078() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2248078");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickOnMakeReadyBoardIcon();

        Map<String, Object> data = makeReadyBoardPage.validateServiceRequestPage();
        System.out.println("Total Title Count: " + data.get("totalTitleCount"));
        System.out.println("mrUnits : " + data.get("mrUnits"));

        String no = makeReadyBoardPage.getFirstRowFirstColumnText();
        makeReadyBoardPage.searchBasic(no);
        explicitWait(3);
        String MakeReadyUnitViewCount = makeReadyBoardPage.unitViewCount.getText().trim();
        String actualCount = MakeReadyUnitViewCount.replaceAll("\\D+", "");
        boolean countsMatch = data.get("mrUnits").equals(actualCount);
        makeReadyBoardPage.ValidateContainsData("Unit view and actual count should NOT match", "true", String.valueOf(!countsMatch));

        leftMenu.clickOnMakeReadyBoardIcon();
        explicitWait(3);
        data = makeReadyBoardPage.validateServiceRequestPage();
        List<String> reqIds = makeReadyBoardPage.getAllMRNumbersText();
        boolean equal = reqIds.equals(data.get("mrUnits"));
        makeReadyBoardPage.ValidateContainsData("Make Ready units are exactly equal after refreshing the page", "true", String.valueOf(equal));
        makeReadyBoardPage.filterIcon.click();
        explicitWait(2);
        makeReadyBoardPage.moveToElement(makeReadyBoardPage.filterByRadioBtn("Make ready renovations"));
        explicitWait(2);
        makeReadyBoardPage.jsClick(makeReadyBoardPage.filterByRadioBtn("Make ready renovations"), " Make ready renovations checkbox ");
        explicitWait(2);
        makeReadyBoardPage.moveToElement(makeReadyBoardPage.applyFilterBtn);
        makeReadyBoardPage.jsClick(makeReadyBoardPage.applyFilterBtn, " Submit button ");
        explicitWait(2);
        MakeReadyUnitViewCount = makeReadyBoardPage.unitViewCount.getText().trim();
        actualCount = MakeReadyUnitViewCount.replaceAll("\\D+", "");
         countsMatch = reqIds.equals(actualCount);
        makeReadyBoardPage.ValidateContainsData("Unit view and actual count should NOT match", "true", String.valueOf(!countsMatch));

        leftMenu.clickOnMakeReadyBoardIcon();
        explicitWait(3);
        data = makeReadyBoardPage.validateServiceRequestPage();
        reqIds = makeReadyBoardPage.getAllMRNumbersText();
        equal = reqIds.equals(data.get("mrUnits"));
        makeReadyBoardPage.ValidateContainsData("Make Ready units are exactly equal after refreshing the page", "true", String.valueOf(equal));
        makeReadyBoardPage.jsClick(makeReadyBoardPage.sortBtn," Sort Button ");
        explicitWait(3);
        List<String> descenUnits = makeReadyBoardPage.getAllMRNumbersText();
        System.out.println("descenUnits " + descenUnits);
        boolean notequal = descenUnits.equals(reqIds);
        makeReadyBoardPage.ValidateContainsData("Make Ready units are not equal after changing the sorting order", "true", String.valueOf(!notequal));

        leftMenu.clickOnMakeReadyBoardIcon();
        explicitWait(3);
        data = makeReadyBoardPage.validateServiceRequestPage();
        reqIds = makeReadyBoardPage.getAllMRNumbersText();
        equal = reqIds.equals(data.get("mrUnits"));
        makeReadyBoardPage.ValidateContainsData("Make Ready units are exactly equal after refreshing the page", "true", String.valueOf(equal));
        makeReadyBoardPage.click(makeReadyBoardPage.taskViewCount," Task View ");
        makeReadyBoardPage.getSelectedView();

        leftMenu.clickOnMakeReadyBoardIcon();
        explicitWait(3);
        data = makeReadyBoardPage.validateServiceRequestPage();
        reqIds = makeReadyBoardPage.getAllMRNumbersText();
        equal = reqIds.equals(data.get("mrUnits"));
        makeReadyBoardPage.ValidateContainsData("Make Ready units are exactly equal after refreshing the page", "true", String.valueOf(equal));
        explicitWait(3);
        makeReadyBoardPage.clickCompletedTab();
        explicitWait(5);
        no = makeReadyBoardPage.getFirstRowFirstColumnText();
        makeReadyBoardPage.searchBasic(no);
        explicitWait(3);
        MakeReadyUnitViewCount = makeReadyBoardPage.unitViewCount.getText().trim();
        actualCount = MakeReadyUnitViewCount.replaceAll("\\D+", "");
        countsMatch = reqIds.equals(actualCount);
        makeReadyBoardPage.ValidateContainsData("Unit view and actual count should NOT match", "true", String.valueOf(!countsMatch));

        leftMenu.clickOnMakeReadyBoardIcon();
        explicitWait(3);
        data = makeReadyBoardPage.validateServiceRequestPage();
        reqIds = makeReadyBoardPage.getAllMRNumbersText();
        equal = reqIds.equals(data.get("mrUnits"));
        makeReadyBoardPage.ValidateContainsData("Make Ready units are exactly equal after refreshing the page", "true", String.valueOf(equal));
        explicitWait(3);
        makeReadyBoardPage.clickCompletedTab();
        explicitWait(5);
        makeReadyBoardPage.filterIcon.click();
        explicitWait(2);
        makeReadyBoardPage.moveToElement(makeReadyBoardPage.filterByRadioBtn("Make ready renovations"));
        explicitWait(2);
        makeReadyBoardPage.jsClick(makeReadyBoardPage.filterByRadioBtn("Make ready renovations"), " Make ready renovations checkbox ");
        explicitWait(2);
        makeReadyBoardPage.moveToElement(makeReadyBoardPage.applyFilterBtn);
        makeReadyBoardPage.jsClick(makeReadyBoardPage.applyFilterBtn, " Filter Submit button ");
        explicitWait(2);
        MakeReadyUnitViewCount = makeReadyBoardPage.unitViewCount.getText().trim();
        actualCount = MakeReadyUnitViewCount.replaceAll("\\D+", "");
        countsMatch = reqIds.equals(actualCount);
        makeReadyBoardPage.ValidateContainsData("Unit view and actual count should NOT match", "true", String.valueOf(!countsMatch));

        leftMenu.clickOnMakeReadyBoardIcon();
        explicitWait(3);
        data = makeReadyBoardPage.validateServiceRequestPage();
        reqIds = makeReadyBoardPage.getAllMRNumbersText();
        equal = reqIds.equals(data.get("mrUnits"));
        makeReadyBoardPage.ValidateContainsData("Make Ready units are exactly equal after refreshing the page", "true", String.valueOf(equal));
        explicitWait(3);
        makeReadyBoardPage.clickCompletedTab();
        explicitWait(5);
        makeReadyBoardPage.jsClick(makeReadyBoardPage.sortBtn," Sort Button ");
        explicitWait(3);
        descenUnits = makeReadyBoardPage.getAllMRNumbersText();
        System.out.println("descenUnits " + descenUnits);
        notequal = descenUnits.equals(reqIds);
        makeReadyBoardPage.ValidateContainsData("Make Ready units are not equal after changing the sorting order", "true", String.valueOf(!notequal));

        leftMenu.clickOnMakeReadyBoardIcon();
        explicitWait(3);
        data = makeReadyBoardPage.validateServiceRequestPage();
        reqIds = makeReadyBoardPage.getAllMRNumbersText();
        equal = reqIds.equals(data.get("mrUnits"));
        makeReadyBoardPage.ValidateContainsData("Make Ready units are exactly equal after refreshing the page", "true", String.valueOf(equal));
        explicitWait(3);
        makeReadyBoardPage.clickCompletedTab();
        explicitWait(5);
        makeReadyBoardPage.click(makeReadyBoardPage.taskViewCount," Task View ");
        makeReadyBoardPage.getSelectedView();

        leftMenu.clickOnMakeReadyBoardIcon();
        explicitWait(3);
        data = makeReadyBoardPage.validateServiceRequestPage();
        reqIds = makeReadyBoardPage.getAllMRNumbersText();
        equal = reqIds.equals(data.get("mrUnits"));
        makeReadyBoardPage.ValidateContainsData("Make Ready units are exactly equal after refreshing the page", "true", String.valueOf(equal));
        explicitWait(3);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2149514"})
    @Test(priority = 2, description = "[CENTRALIZED MR] Complete Unit Make Ready - with SR tasks ONLY on MR unit detail page > Complete unit")
    public void MRB_2149514() throws ParseException {
        AtuReports.setTestCaseId("2149514");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk,"");
        explicitWait(10);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        //This is to create the MR for the same unit
        makeReadyBoardPage.CreateUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();

        explicitWait(4);
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        explicitWait(4);
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        explicitWait(3);
        makeReadyBoardPage.clickUnitLink();
        makeReadyBoardPage.click(makeReadyBoardPage.editOverFlowIcon,"Click on Edit OVer Flow Icon");
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Service Requests or Inspections are not yet completed");
        explicitWait(3);
        makeReadyBoardPage.click(makeReadyBoardPage.editOverFlowIcon,"Click on Edit OVer Flow Icon");
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete All Tasks");
        explicitWait(3);
        makeReadyBoardPage.jsClick(makeReadyBoardPage.SRRecordsCheckboxes.get(0)," Service Request checkbox ");
        makeReadyBoardPage.moveToElement(makeReadyBoardPage.srRecordsCompleteRequestButton);
        makeReadyBoardPage.click(makeReadyBoardPage.srRecordsCompleteRequestButton, "click on Complete Request Button");
        explicitWait(5);
        makeReadyBoardPage.click(makeReadyBoardPage.srRecordsCompleteRequestButton, "click on Complete Request Button");
        makeReadyBoardPage.verifyToastMessage("1 Requests Completed!");
        explicitWait(3);
        makeReadyBoardPage.click(makeReadyBoardPage.makeReadyBoardLnk," Breadcrumb ");
        explicitWait(3);
        makeReadyBoardPage.clickUnitLink();
        explicitWait(3);
        makeReadyBoardPage.click(makeReadyBoardPage.editOverFlowIcon,"Click on Edit OVer Flow Icon");
        explicitWait(2);
        makeReadyBoardPage.selectAction("Complete All Tasks");
        String firstSRrecord =  makeReadyBoardPage.selectSRRecords();
        explicitWait(2);
        makeReadyBoardPage.getSelectedTab(makeReadyBoardPage.selectedTab);
        explicitWait(3);
        makeReadyBoardPage.clickUnitLink();
        makeReadyBoardPage.click(makeReadyBoardPage.editOverFlowIcon,"Click on Edit OVer Flow Icon");
        explicitWait(3);
        makeReadyBoardPage.selectAction("Complete Unit");
        makeReadyBoardPage.verifyToastMessage("Request completed!");
        explicitWait(3);
        makeReadyBoardPage.clickCompletedTab();
        makeReadyBoardPage.clickCompleted(building,sUnit,firstSRrecord);
        explicitWait(3);
        makeReadyBoardPage.validateMrbUnitInfo("Make ready status","Complete","Make ready status");
        explicitWait(2);
        makeReadyBoardPage.verifyCommentInActivityTab();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2147600","2147602","2147603"})
    @Test(priority = 2, description = "[CENTRALIZED MR] Filter Unit Make Ready using Move Out From/To date range")
    public void MRB_2147600() throws ParseException {
        AtuReports.setTestCaseId("2147600");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropAdam);
        explicitWait(4);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk,"");
        explicitWait(10);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);

        //Filter and validating Move out date in Active tab
        makeReadyBoardPage.filterMakeReadyFields(makeReadyBoardPage.moveOutFromToDatePicker, "Move Out From/To");
        makeReadyBoardPage.filterAndValidateMoveOutDates(7,"Move-out date");

        //Filter and validating Move In Date in Active tab
        makeReadyBoardPage.filterMakeReadyFields(makeReadyBoardPage.moveInFromToPicker, "Move In From/To");
        makeReadyBoardPage.filterAndValidateMoveOutDates(8,"Move In Date From/To");

        //Filter and validating Move In Date in Active tab
        makeReadyBoardPage.filterMakeReadyFields(makeReadyBoardPage.dueDateFromToPicker, "Due date From/To");
        makeReadyBoardPage.filterAndValidateMoveOutDates(9,"Due date From/To");


        makeReadyBoardPage.clickCompletedTab();
        explicitWait(3);
        makeReadyBoardPage.getSelectedTab(makeReadyBoardPage.selectedTab);

        //Filter and validating Move out date in Completed tab
        makeReadyBoardPage.filterMakeReadyFields(makeReadyBoardPage.moveOutFromToDatePicker, "Move Out From/To");
        makeReadyBoardPage.filterAndValidateMoveOutDates(6,"Move-out date");

        //Filter and validating Move In Date in Completed tab
        makeReadyBoardPage.filterMakeReadyFields(makeReadyBoardPage.moveInFromToPicker, "Move In From/To");
        makeReadyBoardPage.filterAndValidateMoveOutDates(7,"Move In Date From/To");

        //Filter and validating Move In Date in Completed tab
        makeReadyBoardPage.filterMakeReadyFields(makeReadyBoardPage.dueDateFromToPicker, "Due date From/To");
        makeReadyBoardPage.filterAndValidateMoveOutDates(8,"Due date From/To");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2147601","2147607"})
    @Test(priority = 2, description = "[CENTRALIZED MR] Filter Unit Make Ready using Start Make Ready On Date From/To date range")
    public void MRB_2147601() throws ParseException {
        AtuReports.setTestCaseId("2147601");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropAdam);
        explicitWait(4);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk,"");
        explicitWait(10);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);

        //Filter and validated the Start Make Ready On Date From/To in Active Tab
        makeReadyBoardPage.filterMakeReadyFields(makeReadyBoardPage.startOnDatePicker,"Start Make Ready On Date From/To");
        makeReadyBoardPage.verifyUnitsWithMonthValidation("Start make ready on");

        //Filter and validated the For Renovations in Active Tab
        makeReadyBoardPage.jsClick(makeReadyBoardPage.filterIcon," Filter Icon ");
        explicitWait(5);
        makeReadyBoardPage.moveToElement(makeReadyBoardPage.filterByRadioBtn("Make ready renovations"));
        explicitWait(2);
        makeReadyBoardPage.jsClick(makeReadyBoardPage.filterByRadioBtn("Make ready renovations"), " Make ready renovations checkbox ");
        explicitWait(2);
        makeReadyBoardPage.moveToElement(makeReadyBoardPage.applyFilterBtn);
        makeReadyBoardPage.jsClick(makeReadyBoardPage.applyFilterBtn, " Filter Submit button ");
        explicitWait(3);
        makeReadyBoardPage.verifyUnitsWithMonthValidation("For renovations");


        makeReadyBoardPage.clickCompletedTab();
        explicitWait(3);
        makeReadyBoardPage.getSelectedTab(makeReadyBoardPage.selectedTab);

        //Filter and validated the Start Make Ready On Date From/To in Completed Tab
        makeReadyBoardPage.filterMakeReadyFields(makeReadyBoardPage.startOnDatePicker,"Start Make Ready On Date From/To");
        makeReadyBoardPage.verifyUnitsWithMonthValidation("Start make ready on");

        //Filter and validated the For Renovations in Completed Tab
        makeReadyBoardPage.jsClick(makeReadyBoardPage.filterIcon," Filter Icon ");
        explicitWait(5);
        makeReadyBoardPage.moveToElement(makeReadyBoardPage.filterByRadioBtn("Make ready renovations"));
        explicitWait(2);
        makeReadyBoardPage.jsClick(makeReadyBoardPage.filterByRadioBtn("Make ready renovations"), " Make ready renovations checkbox ");
        explicitWait(2);
        makeReadyBoardPage.moveToElement(makeReadyBoardPage.applyFilterBtn);
        makeReadyBoardPage.jsClick(makeReadyBoardPage.applyFilterBtn, " Filter Submit button ");
        explicitWait(3);
        makeReadyBoardPage.verifyUnitsWithMonthValidation("For renovations");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2147610","2147611","2147612"})
    @Test(priority = 2, description = "[CENTRALIZED MR] Filter status of Unit Make Ready to Only In-Progress All Units on Active tab")
    public void MRB_2147610() throws ParseException {
        AtuReports.setTestCaseId("2147610");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropAdam);
        explicitWait(4);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk,"");
        explicitWait(10);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        makeReadyBoardPage.getSelectedTab(makeReadyBoardPage.selectedTab);

        //Filter and validated the In-Progress All Units in the Active tab
        makeReadyBoardPage.filterByAllUnits();
        explicitWait(5);
        makeReadyBoardPage.printUnitsWithAllowedStatuses("All Units");

        //Filter and validated the In-Progress On Notice in the Active tab
        explicitWait(2);
        makeReadyBoardPage.refresh();
        explicitWait(7);
        makeReadyBoardPage.filterByOnNotice();
        explicitWait(5);
        makeReadyBoardPage.printUnitsWithAllowedStatuses("On Notice");

        //Filter and validated the In-Progress Vacant in the Active tab
        explicitWait(2);
        makeReadyBoardPage.refresh();
        explicitWait(7);
        makeReadyBoardPage.filterByVacant();
        explicitWait(5);
        makeReadyBoardPage.printUnitsWithAllowedStatuses("Vacant");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2268457","2268371","2268500"})
    @Test(priority = 1, description = "[CentralizedMR] Add general notes on Make ready unit")
    public void MRB_2268457() throws ParseException {
        AtuReports.setTestCaseId("2268457");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk," Make Ready Board ");
        explicitWait(10);
        makeReadyBoardPage.CreateUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        explicitWait(5);
        makeReadyBoardPage.clickUnitLink();
        makeReadyBoardPage.addGeneralNotes("MRB Notes 1");
        inspectionsPage.verifyEnteredCommentInGeneralNotes("MRB Notes 1");
        inspectionsPage.clickOnViewAllLink();
        makeReadyBoardPage.verifyNotesUnderHistory("automation rpf","MRB Notes 1");
        makeReadyBoardPage.addGeneralNotes("MRB Notes 2");
        inspectionsPage.verifyEnteredCommentInGeneralNotes("MRB Notes 2");

        explicitWait(2);
        leftMenu.clickOnSRIcon();
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk," Make Ready Board ");
        explicitWait(10);
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        explicitWait(5);
        makeReadyBoardPage.clickUnitLink();
        inspectionsPage.clickOnViewAllLink();
        makeReadyBoardPage.verifyNotesUnderHistory("automation rpf","MRB Notes 2");
        makeReadyBoardPage.verifyUserActionInActivityTab();
        makeReadyBoardPage.generalTabInMakeReadyBoardDetail();
        //Clicking on view All button under the general notes section
        inspectionsPage.clickOnViewAllLink();
        //Updating notes for make ready unit & validating updates notes is reflected for the make ready unit in general notes
        makeReadyBoardPage.updateGeneralNotesInMRBDetailPage("MRB Notes 2","Updated MRB Notes","Make Ready Notes");
        inspectionsPage.clickOnViewAllLink();
        //deleting general notes and validating whether it is visible or not
        makeReadyBoardPage.delGeneralNotesFromMakeReady("Updated MRB Notes", "Make Ready Notes", "Make Ready Note Successfully Deleted!");
        explicitWait(2);
        leftMenu.clickOnSRIcon();
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk," Make Ready Board ");
        explicitWait(10);
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.jsClick(makeReadyBoardPage.overFlowCentralIcon," Central Icon");
        makeReadyBoardPage.selectAction("Cancel Unit Make Ready");
        makeReadyBoardPage.cancelMakeReadyUnit();
    }
    @AzureTestCaseId(productName="SpendAndAccounting", testCaseIds = {"1063486"})
    @Test(priority = 2, description = "Cancel an SR task with Parts used")
    public void MRB_1063486() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063486");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameReilly);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(sUnit);
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptions();
        makeReadyBoardPage.selectAction("View Task Details");
        explicitWait(3);
        makeReadyBoardPage.addPartsToSrTask();
        makeReadyBoardPage.generalTabInMakeReadyBoardDetail();
        makeReadyBoardPage.click(makeReadyBoardPage.editOverFlowIcon,"Click on Over Flowicon");
        makeReadyBoardPage.selectAction("Cancel Task");
        explicitWait(3);
        makeReadyBoardPage.click(makeReadyBoardPage.cancelRequestButton,"Cancel task");
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"907746"})
    @Test(priority = 2, description = "Time worked on Completed SR Task - Verify time worked functionality when user is assigned to \"Edit closed MR\"")
    public void MRB_907746() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("907746");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameReilly);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building, unit, "Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(sUnit);
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptions();
        makeReadyBoardPage.selectAction("View Task Details");
        explicitWait(3);
        makeReadyBoardPage.click(makeReadyBoardPage.timeWorkedTab,"click on Time Worked Tab");
        makeReadyBoardPage.click(makeReadyBoardPage.addTimeLnk,"Click on Add Time");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.addTimeWork(group,"Any technician");
        serviceRequestsPage.addTimeWork("Service action *","Carpet cleaned");
        serviceRequestsPage.addTimeWorkSelectTechnician(technicianName);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("No");
        serviceRequestsPage.validateTimeWorkedGrid(technicianName);
        makeReadyBoardPage.clickMakeReadyBoard();
        makeReadyBoardPage.click(makeReadyBoardPage.overFlowActiveTaskIcon,"clicked three dots");
        makeReadyBoardPage.selectAction("View");
        explicitWait(3);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2147609"})
    @Test(priority = 1, description = "[CENTRALIZED MR] Basic search Unit Make Ready using Request Number")
    public void MRB_2147609() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2147609");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.moveToElement(leftMenu.unitTurnOverLnk);
        leftMenu.mouseHover(leftMenu.unitTurnOverLnk);
        leftMenu.click(leftMenu.makeReadyboardLnk, "");
        explicitWait(10);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        //This is to create the MR for the same unit
        makeReadyBoardPage.CreateUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        String sName = infoList[1].split("-")[1].trim();
        explicitWait(4);
        makeReadyBoardPage.deleteInsInNewMakeReady("Delete");
        makeReadyBoardPage.createMakeReady(building, unit, "Q");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.clickMakeReadyUnit("No");
        String srNumber = makeReadyBoardPage.srRecordNumbers.get(0).getText();
        explicitWait(2);
        makeReadyBoardPage.jsClick(makeReadyBoardPage.makeReadyBoardLnk," Breadcrumb ");
        explicitWait(2);
        makeReadyBoardPage.refresh();
        explicitWait(5);
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        List<String> MRunitsBeforeFilter = makeReadyBoardPage.getAllMRNumbersText();

        makeReadyBoardPage.selectUnitNumber("Request Number","22");
        explicitWait(3);
        List<String> MRNumbersAfterFilter = makeReadyBoardPage.getAllMRNumbersText();
        boolean equal = MRunitsBeforeFilter.equals(MRNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify MR units data is not modified after entering 2 digits in the Request Number Filter in Active Tab","true", String.valueOf(equal));
        explicitWait(3);

        makeReadyBoardPage.selectUnitNumber("Request Number","321");
        explicitWait(3);
        MRNumbersAfterFilter = makeReadyBoardPage.getAllMRNumbersText();
        makeReadyBoardPage.isRecordContainsPresent("321");
        equal = MRunitsBeforeFilter.equals(MRNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify MR Units data is modified after entering 3 digits in the Request Number Filer in Active Tab","true", String.valueOf(!equal));
        explicitWait(2);
        serviceRequestsPage.refresh();
        explicitWait(4);

        makeReadyBoardPage.selectUnitNumber("Request Number",srNumber);
        explicitWait(3);
        makeReadyBoardPage.clickUnitLink();
        explicitWait(2);
        boolean found = makeReadyBoardPage.isRecordPresent(srNumber);
        makeReadyBoardPage.ValidateData("Verify Request number " + srNumber + "exists", found ? "Yes" : "No", "Yes");
        makeReadyBoardPage.jsClick(makeReadyBoardPage.makeReadyBoardLnk," Breadcrumb ");
        explicitWait(3);

        makeReadyBoardPage.selectUnitNumber("Request Number","625223");
        makeReadyBoardPage.verifyNoItem();
        makeReadyBoardPage.ValidateData("Verify the Unit View count is displaying in Active Tab", makeReadyBoardPage.unitViewCount.getText().trim(), "Unit View (0)");
        explicitWait(3);

    }
}
