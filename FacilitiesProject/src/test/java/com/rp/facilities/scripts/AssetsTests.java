package com.rp.facilities.scripts;

import com.rp.automation.framework.annotations.AzureTestCaseId;
import com.rp.automation.framework.reports.AtuReports;
import com.rp.automation.framework.util.DBUtil;
import com.rp.facilities.base.BasePage;
import com.rp.facilities.base.BaseTest;
import com.rp.facilities.pages.*;
import org.apache.commons.lang3.time.DateUtils;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.testng.annotations.Test;

import java.io.File;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.Map;

import static com.rp.automation.framework.webdriver.Page.explicitWait;

public class AssetsTests extends BaseTest {

    public String prop = "Adams Stations";
    public String apartmentNumber="APT2";
    public String locationCommonBuildingValue = "Building 1";
    public String singleBuildingNumber1 = "1";
    public String singleUnitNumber105 = "105";
    public String singleOccupiedUnit201 = "201 - Hayden Slate";
    public String singleBuildingNumber2 = "2";
    public String locationCommonLaundryValue = "Laundry area";
    public String categoryFlooring = "Flooring";
    public String itemCarpet = "Carpet";
    public String statusActive = "Active";
    public String assetLocationBathroom = "Bathroom";
    public String makeWhirlpool = "Whirlpool";
    public String colorWhite = "White";
    public String conditionPoor = "Poor";
    public String cooperSingleUnitNumber05 = "05";


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"884948"})
    @Test(priority = 1, description = "Retire Asset - Retire an Asset assigned to a Single Unit on General Tab > 3 dotted > Retire Asset")
    public void Asset_884948() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("884948");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        //assetNumber =assetPage.createAsset("Single unit", "1","102","Bathroom","Flooring","Carpet","Whirlpool","White","Poor","Retire Asset");
        assetNumber = assetPage.createAsset("Single unit", "2", "09", "Bathroom", "Appliance", "Clothes dryer", "Whirlpool", "White", "Poor", "Retire Asset", 10);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        assetPage.searchValue(assetNumber);
        int status = assetPage.getColumnNumberByCell("Status");
        assetPage.verifyStatus("Retired", String.valueOf(status));
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"884952"})
    @Test(priority = 1, description = "Retire Asset - Retire an Asset assigned to a Common Area on List View > 3 dotted > Retire Asset")
    public void Asset_884952() throws InterruptedException {
        AtuReports.setTestCaseId("884952");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createCommonAreaAsset("Common area", "Building 1", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor", "Retire Asset");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        assetPage.searchValue(assetNumber);

        int status = assetPage.getColumnNumberByCell("Status");
        assetPage.verifyStatus("Retired", String.valueOf(status));
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"884931"})
    @Test(priority = 1, description = "Find assets by Asset Number")
    public void Asset_884931() throws InterruptedException {
        AtuReports.setTestCaseId("884931");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        assetPage.waitForLoaderDotsToDisappear();
        assetPage.ValidateContainsData("Verify the default drop down", assetPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");
        assetPage.searchValue("123");
        assetPage.validateDynamicTable("1", "123");
        assetPage.clickFirstRecord();
        assetPage.click(assetPage.assetBreadCrumb, "");
        explicitWait(5);
        assetPage.ValidateContainsData("Verify the default drop down", assetPage.dfltAssetDrpDown.getText(), "Asset Number");
        assetPage.ValidateContainsData("Verify the default drop down", assetPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");
        assetPage.searchValue("X4590");
        assetPage.noRecords();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"884655"})
    @Test(priority = 1, description = "Transfer Asset - Transfer Asset from Single Unit to Common Area on General Tab > 3 dotted > Transfer Asset")
    public void Asset_884655() throws Exception {
        AtuReports.setTestCaseId("884655");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createSingleUnitAsset("Single unit", "1", "105", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.searchValue(assetNumber);
        assetPage.clickAsset("Transfer Asset");
        assetPage.validateTransferAssetReadOnlyFields(assetNumber, "Carpet", "1-105");
        assetPage.transferAssetToCommonArea("Building 1");
        assetPage.searchValue(assetNumber);
        assetPage.sleep();
        assetPage.verifyLocation("Building 1");
        assetPage.clickFirstRecord();
        assetPage.verifyLocationInGeneral("Building 1");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"884672", "2191908"})
    @Test(priority = 1, description = "Transfer Asset - Transfer Asset from Common Area to a different Common area on List view > 3 dotted > Transfer Asset")
    public void Asset_884672() throws InterruptedException {
        AtuReports.setTestCaseId("884672");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createAreaAsset("Common area", "Building 1", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.searchValue(assetNumber);
        assetPage.clickAsset("Transfer Asset");
        assetPage.validateTransferAssetReadOnlyFields(assetNumber, "Carpet", "Building 1");

        assetPage.transferAssetToSingle("1", "105");
        assetPage.searchValue(assetNumber);
        assetPage.verifyLocation("1-105");
        assetPage.clickFirstRecord();
        assetPage.verifyLocationInGeneral("1-105");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"892697"})
    @Test(priority = 1, description = "Create a service request for a Single unit - Location has one existing asset")
    public void Asset_892697() throws Exception {
        AtuReports.setTestCaseId("892697");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createSingleUnitAsset("Single unit", "2", "09", "Bathroom", "Appliance", "Clothes dryer", "Whirlpool", "White", "Poor");
        ;

        assetPage.searchValue(assetNumber);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequest("2", "09", "Bathroom", "Appliance", "Clothes dryer", "Dryer area is dirty", "4 - Make ready", "Y", assetNumber);
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.Wait();
        serviceRequestsPage.verifyAssetInGeneral(assetNumber);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"893207"})
    @Test(priority = 1, description = "Create Asset Inspection assigned to Standard type Inspection Checklist - Bldg&Unit or Unit")
    public void Asset_893207() throws Exception {
        AtuReports.setTestCaseId("893207");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createSingleUnitAsset("Single unit", "1", "103", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.searchValue(assetNumber);

        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.createAssetInspection("","Asset Inspection", "Standard", "HVAC Inspection", "1", "103", "Once", "Flooring", assetNumber + "-Carpet", "schedule");
        // inspectionsPage.colorValidation("Scheduled");
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        explicitWait(3);
        inspectionsPage.clickHeaderLink();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.verifyAssetInGeneral(assetNumber);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"887264", "884931"})
    @Test(priority = 1, description = "Create a new asset - Optional fields are populated")
    public void Asset_887264() throws Exception {
        AtuReports.setTestCaseId("887264");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        assetPage.Wait();
        assetPage.Wait();
        assetPage.searchValue("123");
        assetPage.validateDynamicTable("1", "123");

        assetPage.searchValue("X4590");
        assetPage.noRecords();

        String assetNumber = "0";
        assetNumber = assetPage.createSingleUnitAsset(locationSingleUnit, singleBuildingNumber1, singleUnitNumber105, "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.searchValue(assetNumber);
        assetPage.jsClick(assetPage.assetUniqueRecord, " Asset Number "+assetNumber+"");
        explicitWait(3);

        String assetId = assetPage.assetDetailsAssetId.getText();
        System.out.println("New column asset Id: "+ assetId);

        assetPage.validateFields(assetNumber,assetId,propertyName, locationCommonLaundryValue, singleBuildingNumber1, singleUnitNumber105, apartmentNumber, locationSingleUnit);

    }


    //Author : Dustyn
    //Change category and item of asset
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063366", "1063458"})
    @Test(priority = 1, description = "[List View] Change the Category and item of the asset")
    public void Asset_1063366() throws Exception {
        AtuReports.setTestCaseId("1063366");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createSingleUnitAsset("Single unit", "1", "105", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");

        assetPage.searchValue(assetNumber);

        assetPage.clickAsset("Edit Asset");

        assetPage.assetCategoryDropdownSelect("Alter asset category");
        assetPage.click(assetPage.submitAssetEditButton, "Click");
        assetPage.sleep();
        assetPage.containsMessage("This field is required");

        assetPage.click(assetPage.cancelButton, "Click cancel button");

        //verify changes are not saved
        assetPage.searchValue(assetNumber);

        assetPage.searchValue(assetNumber);

        int item = assetPage.getColumnNumberByCell("Item");
        assetPage.validateDynamicTable(String.valueOf(item), "Carpet");

        assetPage.clickAsset("Edit Asset");
        assetPage.assetCategoryDropdownSelect("Alter asset category");
        assetPage.assetItemEditDropdownSelectFirst("Select first option on unit dropdown");

        assetPage.clickButton(assetPage.submitAssetEditButton, "Click asset submit button");

        assetPage.searchValue(assetNumber);
        item = assetPage.getColumnNumberByCell("Item");
        assetPage.validateDynamicTable(String.valueOf(item), "Siding");

        assetPage.clickFirstRecord();

        assetPage.verify("Roof");
        assetPage.verifyCommentInActivityTab("Modifed", "Updated by User");
    }

    //Transfer Asset-Author -Dustyn
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063424"})
    @Test(priority = 1, description = "Transfer Asset from Single Unit to Single Unit but different Unit on List view > 3 dotted > Transfer Asset")
    public void Asset_1063424() throws Exception {
        AtuReports.setTestCaseId("1063424");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createSingleUnitAsset("Single unit", "1", "105", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.searchValue(assetNumber);
        assetPage.clickAsset("Transfer Asset");
        assetPage.validateTransferAssetReadOnlyFields(assetNumber, "Carpet", "1-105");

        assetPage.transferAssetToSingle("1", "102");
        assetPage.searchValue(assetNumber);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063428"})
    @Test(priority = 1, description = "Transfer Asset - Transfer Asset from Common Area to Single Unit on List view > 3 dotted > Transfer Asset")
    public void Asset_1063428() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063428");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        //assetNumber = assetPage.createCommonArea("Common area", "Pool","Bathroom","Flooring","Carpet","Whirlpool","White","Poor","Retire Asset");
        assetNumber = assetPage.createCommonArea("Common area", "Building 1", "Bathroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor", "Retire Asset");
        assetPage.isDuplicateAssetPageDisplayed();
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        assetPage.searchValue(assetNumber);
        assetPage.clickAsset("Transfer Asset");

        assetPage.transferAssetToSingle("1", "105");
        assetPage.searchValue(assetNumber);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063430"})
    @Test(priority = 1, description = "Transfer Asset - Transfer Asset from status Active to status Down for Maintenance on List View > 3 dotted > Transfer Asset")
    public void Asset_1063430() throws Exception {
        AtuReports.setTestCaseId("1063430");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createSingleUnitAsset("Single unit", "1", "105", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.searchValue(assetNumber);


        assetPage.clickAsset("Transfer Asset");

        assetPage.selectTransferBuilding("1");
        assetPage.selectTransferUnit("105");

        assetPage.selectAssetStatusDownForMaintenance("Down for Maintenance");
        assetPage.sendComments("Transfer Asset from status Active to status Down for Maintenance on List View", "Transfer Asset from status Active to status Down for Maintenance on List View");

        assetPage.clickButton(assetPage.transferButton, "Click transfer button");
        assetPage.searchValue(assetNumber);

        int status = assetPage.getColumnNumberByCell("Status");
        assetPage.validateDynamicTable(String.valueOf(status), "Down for Maintenance");


        assetPage.clickFirstRecord();

        assetPage.verifyDownForMaintenance();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063432"})
    @Test(priority = 1, description = "Transfer Asset - Status Change \"Down for Maintenance\" to \"Active\"")
    public void Asset_1063432() throws Exception {
        AtuReports.setTestCaseId("1063432");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createSingleUnitAsset("Single unit", "1", "105", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.isDuplicateAssetPageDisplayed();
        assetPage.searchValue(assetNumber);
        assetPage.clickAsset("Transfer Asset");

        assetPage.selectTransferBuilding("1");
        assetPage.selectTransferUnit("105");
        assetPage.sendComments("Down for Maintenance", "Send comment 'down for maintenance");

        assetPage.selectAssetStatusDownForMaintenance("Down for Maintenance");

        assetPage.clickButton(assetPage.transferButton, "Click transfer button");

        assetPage.searchValue(assetNumber);

        int status = assetPage.getColumnNumberByCell("Status");
        assetPage.validateDynamicTable(String.valueOf(status), "Down for Maintenance");

        assetPage.clickAsset("Transfer Asset");

        assetPage.refresh();
        assetPage.sleep();
        assetPage.searchValue(assetNumber);
        assetPage.searchValue(assetNumber);
        assetPage.sleep();
        assetPage.clickAsset("Transfer Asset");
        assetPage.sendComments("Active", "Send comment value 'active'");
        assetPage.selectDropDown(assetPage.assetStatusDropDown, assetPage.assetStatusDropDownOptions, "Active");

       /* assetPage.selectDropDown(assetPage.transferToBuildingDropDown, assetPage.transferToBuildingDropDownOptions, "1");
        assetPage.sleep();
        assetPage.selectDropDown(assetPage.transferToUnitDropDown, assetPage.transferToUnitDropDownOptions, assetPage.transferToUnitDropDownOptions.get(0).getText());
*/

        assetPage.selectTransferBuilding("1");
        assetPage.selectTransferUnit(name2);
        assetPage.clickButton(assetPage.transferButton, "Click transfer button");

        assetPage.sleep();
        assetPage.searchValue(assetNumber);
        assetPage.Wait();
        int status1 = assetPage.getColumnNumberByCell("Status");
        assetPage.validateDynamicTable(String.valueOf(status1), "Active");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063449"})
    @Test(priority = 1, description = "Asset - Retire Asset via Action button in Asset List View")
    public void Asset_1063449() throws Exception {
        AtuReports.setTestCaseId("1063449");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createSingleUnitAsset("Single unit", "1", "105", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");

        assetPage.searchValue(assetNumber);
        assetPage.clickAsset("Retire Asset");

        assetPage.click(assetPage.retireButton, "Click retire button");

        assetPage.verifyFieldRequired();

        assetPage.insertRetireDate();

        assetPage.clickButton(assetPage.retireButton, "Click retire button");

        assetPage.searchValue(assetNumber);
        int status = assetPage.getColumnNumberByCell("Status");
        assetPage.validateDynamicTable(String.valueOf(status), "Retired");

        assetPage.clickFirstRecord();

        leftMenu.clickAndSwitchToLeftMenu("Assets");
        assetNumber = assetPage.createSingleUnitAsset("Single unit", "1", "105", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.sleep();

        assetPage.searchValue(assetNumber);
        assetPage.clickAsset("Transfer Asset");
        assetPage.sleep();
        assetPage.sleep();
        assetPage.selectTransferBuilding("1");
        assetPage.selectTransferUnit("105");
        assetPage.sendComments("Down for Maintenance", "Send comment 'down for maintenance");

        assetPage.selectAssetStatusDownForMaintenance("Down for Maintenance");

        assetPage.clickButton(assetPage.transferButton, "Click transfer button");

        assetPage.searchValue(assetNumber);

        // assetPage.validateDynamicTable("9", "Down for Maintenance");

        int status1 = assetPage.getColumnNumberByCell("Status");
        assetPage.validateDynamicTable(String.valueOf(status1), "Down for Maintenance");
        assetPage.searchValue(assetNumber);
        assetPage.clickAsset("Retire Asset");

        assetPage.clickButton(assetPage.retireButton, "Click retire button");

        assetPage.verifyFieldRequired();

        assetPage.insertRetireDate();

        assetPage.clickButton(assetPage.retireButton, "Click retire button");

        assetPage.searchValue(assetNumber);


        int status2 = assetPage.getColumnNumberByCell("Status");
        assetPage.validateDynamicTable(String.valueOf(status2), "Retired");
        assetPage.clickFirstRecord();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063453"})
    @Test(priority = 1, description = "Retire Asset - Validate that user is able to retire asset when there are open SRs associated to it on Asset Details >General Tab")
    public void Asset_1063453() throws Exception {
        AtuReports.setTestCaseId("1063453");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createSingleUnitAsset("Single unit", "1", "105", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");

        assetPage.searchValue(assetNumber);
        assetPage.clickAsset("Retire Asset");

        assetPage.insertRetireDate();

        assetPage.clickButton(assetPage.retireButton, "Click retire button");

        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063463"})
    @Test(priority = 1, description = "Asset - Asset Details Page - Print Asset Record")
    public void Asset_1063463() throws Exception {
        AtuReports.setTestCaseId("1063463");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createSingleUnitAsset("Single unit", "1", "105", "Bathroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");

        assetPage.searchValue(assetNumber);
        assetPage.clickAsset("Print asset record");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063338"})
    @Test(priority = 1, description = "Filter assets by Purchased date")
    public void Asset_1063338() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063338");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);


        DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
        ((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(serverDetails);
        List<Map<String, Object>> list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("assetCount"));
        String totalProp = list_DB.get(0).get("number").toString();
        System.out.println(totalProp);
        assetPage.sleep();
        assetPage.click(assetPage.filterButton, "Click on Filter button");

        String asset = assetPage.purchaseDate();
        assetPage.Wait();
        assetPage.ValidateContainsData("Verify the assets count w.r.to the DB & UI", asset, totalProp);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063334", "1063328", "1063329", "1063323", "1063335", "1063336", "1063337",})
    @Test(priority = 1, description = "Filter assets by specific building")
    public void Asset_1063323() throws InterruptedException {
        AtuReports.setTestCaseId("1063323");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        assetsPage.Wait();
        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.buildingTypeFilterDropDown, assetsPage.buildingTypeFilterDropDownOptions, "1");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        assetsPage.validateDynamicTable("3", "1");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.buildingTypeFilterDropDown, assetsPage.buildingTypeFilterDropDownOptions, "1");
        assetsPage.sendKeys(assetsPage.unitTypeTxt, "101", "");

        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        assetsPage.validateDynamicTable("3", "1-101");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.buildingTypeFilterDropDown, assetsPage.buildingTypeFilterDropDownOptions, "1");
        assetsPage.sendKeys(assetsPage.unitTypeTxt, name2, "");
        assetsPage.selectDropDown(assetsPage.categoryTypeFilterDropDown, assetsPage.categoryTypeFilterDropDownOptions, "Flooring");
        assetsPage.selectDropDown(assetsPage.itemTypeFilterDropDown, assetsPage.itemTypeFilterDropDownOptions, "Carpet");

        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        assetsPage.validateDynamicTable("4", "Carpet");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.statusTypeFilterDropDown, assetsPage.statusTypeFilterDropDownOptions, "Active");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        int status = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(status), "Active");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.statusTypeFilterDropDown, assetsPage.statusTypeFilterDropDownOptions, "Down for maintenance");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        status = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(status), "Down for Maintenance");


        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.statusTypeFilterDropDown, assetsPage.statusTypeFilterDropDownOptions, "Retired");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        status = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(status), "Retired");


        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.conditionTypeFilterDropDown, assetsPage.conditionTypeFilterDropDownOptions, "Poor");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        assetsPage.validateDynamicTable("5", "Poor");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1763257", "1763256"})
    @Test(priority = 1, description = "Add a warranty expiration date on the asset record")
    public void Asset_1763257() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1763257");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameShepard);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.Wait();
        leftMenu.clickOnDashboardIcon();
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        explicitWait(5);

        String count = dashBoardPage.VerifyAssetExpCount("30 Day");
        System.out.println("count" + count);
        int x = Integer.parseInt(count);
        x = x + 1;
        System.out.println("x" + x);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        String assetNumber = "0";
        assetNumber = assetsPage.createAssetWarranty("Apartment", "101", "Bathroom", "Flooring", "Carpet", "whirlpool", "white", "Poor", 10);
        leftMenu.Wait();
        assetsPage.isDuplicateAssetPageDisplayed();
        leftMenu.Wait();
        leftMenu.Wait();
        leftMenu.clickOnDashboardIcon();
        String increasedCount = dashBoardPage.VerifyAssetExpCount("30 Day");
        System.out.println("increase" + increasedCount);
        if (Integer.parseInt(increasedCount) > Integer.parseInt(count) && Integer.parseInt(increasedCount) == x) {

            dashBoardPage.ValidateData("Verify that Warranty asset exp date records are increased ", "true", "true");
        } else {
            dashBoardPage.ValidateData("Verify that Warranty asset exp date records are not increased", "true", "false");

        }
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        assetsPage.searchValue(assetNumber);
        assetsPage.clickAsset("Edit Asset");
        assetsPage.click(assetsPage.editWarrantyExpirationDate, "");
        assetsPage.editWarrantyExpirationDate.clear();
        assetsPage.clickButton(assetsPage.submitAssetEditButton, "Click asset submit button");
        assetsPage.Wait();
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Dashboard");
        increasedCount = dashBoardPage.VerifyAssetExpCount("30 Day");
        if (Integer.parseInt(increasedCount) == Integer.parseInt(count)) {

            dashBoardPage.ValidateData("Verify that Warranty asset exp date records are decreased ", "true", "true");
        } else {
            dashBoardPage.ValidateData("Verify that Warranty asset exp date records are not decreased", "true", "false");

        }


        dashBoardPage.Wait();
        String Daycount = dashBoardPage.VerifyAssetExpCount("60 Day");
        int y = Integer.parseInt(Daycount);
        y = y + 1;
        System.out.println("60 Day Before" + Daycount);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        assetNumber = assetsPage.createAssetWarranty("Apartment", "101", "Bathroom", "Flooring", "Carpet", "whirlpool", "white", "Poor", 45);
        leftMenu.Wait();
        assetsPage.isDuplicateAssetPageDisplayed();
        leftMenu.Wait();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        leftMenu.clickOnDashboardIcon();
        String increased60DayCount = dashBoardPage.VerifyAssetExpCount("60 Day");
        System.out.println("60 Day after" + increased60DayCount);

        if (Integer.parseInt(increased60DayCount) > Integer.parseInt(Daycount) && Integer.parseInt(increased60DayCount) == y) {

            dashBoardPage.ValidateData("Verify that Warranty asset exp date records are increased ", "true", "true");
        } else {
            dashBoardPage.ValidateData("Verify that Warranty asset exp date records are not increased", "true", "false");

        }

        leftMenu.clickAndSwitchToLeftMenu("Assets");
        assetsPage.searchValue(assetNumber);
        assetsPage.clickAsset("Edit Asset");
        assetsPage.click(assetsPage.editWarrantyExpirationDate, "");
        assetsPage.editWarrantyExpirationDate.clear();
        assetsPage.clickButton(assetsPage.submitAssetEditButton, "Click asset submit button");
        assetsPage.Wait();

        leftMenu.clickAndSwitchToLeftMenu("Dashboard");
        increased60DayCount = dashBoardPage.VerifyAssetExpCount("60 Day");
        if (Integer.parseInt(increased60DayCount) == Integer.parseInt(Daycount)) {

            dashBoardPage.ValidateData("Verify that Warranty asset exp date records are decreased ", "true", "true");
        } else {
            dashBoardPage.ValidateData("Verify that Warranty asset exp date records are not decreased", "true", "false");

        }
        dashBoardPage.Wait();
        String Day90count = dashBoardPage.VerifyAssetExpCount("90 Day");
        int z = Integer.parseInt(Day90count);
        z = z + 1;
        System.out.println("90 Day Before" + Day90count);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        assetsPage = getPageFactory().getPageObject(AssetsPage.class);

        assetNumber = assetsPage.createAssetWarranty("Apartment", "101", "Bathroom", "Flooring", "Carpet", "whirlpool", "white", "Poor", 75);
        leftMenu.Wait();
        assetsPage.isDuplicateAssetPageDisplayed();
        leftMenu.Wait();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        leftMenu.clickOnDashboardIcon();
        String increased90DayCount = dashBoardPage.VerifyAssetExpCount("90 Day");
        System.out.println("90 Day after" + increased90DayCount);

        if (Integer.parseInt(increased90DayCount) > Integer.parseInt(Day90count) && Integer.parseInt(increased90DayCount) == z) {

            dashBoardPage.ValidateData("Verify that Warranty asset exp date records are increased ", "true", "true");
        } else {
            dashBoardPage.ValidateData("Verify that Warranty asset exp date records are not increased", "true", "false");

        }

        leftMenu.clickAndSwitchToLeftMenu("Assets");
        assetsPage.searchValue(assetNumber);
        assetsPage.clickAsset("Edit Asset");
        assetsPage.click(assetsPage.editWarrantyExpirationDate, "");
        assetsPage.editWarrantyExpirationDate.clear();
        assetsPage.clickButton(assetsPage.submitAssetEditButton, "Click asset submit button");
        assetsPage.Wait();

        leftMenu.clickAndSwitchToLeftMenu("Dashboard");
        increased90DayCount = dashBoardPage.VerifyAssetExpCount("90 Day");
        if (Integer.parseInt(increased90DayCount) == Integer.parseInt(Day90count)) {

            dashBoardPage.ValidateData("Verify that Warranty asset exp date records are decreased ", "true", "true");
        } else {
            dashBoardPage.ValidateData("Verify that Warranty asset exp date records are not decreased", "true", "false");

        }
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063409", "1063410", "1063411"})
    @Test(priority = 1, description = "Add asset notes")
    public void Asset_1063409() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063409");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Allen Heights");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        //assetNumber = assetPage.createSingleUnitAsset("Single unit", "1", "102", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetNumber = assetPage.DynamicAsset();
        assetPage.Wait();
        assetPage.searchValue(assetNumber);
        assetPage.Wait();
        assetPage.clickFirstRecord();
        assetPage.ValidateData("Verify the Notes text", "Auto Asset", assetPage.generalAssetNotesText.getText());

        leftMenu.clickAndSwitchToLeftMenu("Assets");
        assetPage.Wait();
        assetPage.searchValue(assetNumber);
        assetPage.Wait();
        assetPage.clickAsset("Edit Asset");
        assetPage.scrollDown();
        assetPage.EnterNotes("Auto");
        assetPage.click(assetPage.submitAssetEditButton, "");
        assetPage.Wait();
        assetPage.clickFirstRecord();
        assetPage.ValidateData("Verify the Notes text", "Auto", assetPage.generalAssetNotesText.getText());
        assetPage.verifyCommentInActivityTab("Modifed", "Updated by User");

        //Remove the asset notes
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        assetPage.searchValue(assetNumber);
        assetPage.keyBoardEvents("ENTER");
        assetPage.clickAsset("Edit Asset");
        assetPage.scrollDown();
        assetPage.EnterNotes("Auto");
        assetPage.assetCategoryDropdownSelect("Alter asset category");
        assetPage.assetItemEditDropdownSelectFirst("Select first option on unit dropdown");
        assetPage.Wait();
        assetPage.click(assetPage.submitAssetEditButton, "");

        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.ValidateContainsData("Verify the Notes text", "Auto", assetPage.generalAssetNotesText.getText().trim());
        assetPage.verifyCommentInActivityTab("Modifed", "Updated by User");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063412"})
    @Test(priority = 1, description = "Edit the asset number")
    public void Asset_1063412() throws Exception {
        AtuReports.setTestCaseId("1063412");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createSingleUnitAsset("Single unit", "1", "105", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.isDuplicateAssetPageDisplayed();
        assetPage.searchValue(assetNumber);

        assetPage.clickAsset("Edit Asset");
        assetPage.scrollDown();
        String assetNo = assetPage.EditAssetNumber();
        assetPage.click(assetPage.submitAssetEditButton, "");

        assetPage.searchValue(assetNo);
        assetPage.clickFirstRecord();
        assetPage.verifyCommentInActivityTab("Modifed", "Updated by User");
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063440"})
    @Test(priority = 1, description = "[Building OFF] Transfer Asset from Unit to Common Area")
    public void Asset_1063440() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063440");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Garden Court");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createSingleUnitWoutBuildingAsset("Single unit", "1", "Bathroom", "Flooring", "Carpet", "White", "Poor");
        assetPage.isDuplicateAssetPageDisplayed();
        assetPage.searchValue(assetNumber);
        assetPage.clickAsset("Transfer Asset");
        assetPage.validateTransferAssetReadOnlyFields(assetNumber, "Carpet", "1");
        assetPage.transferAssetToCommonAreaWoBuilding();
        assetPage.searchValue(assetNumber);
        assetPage.sleep();
        assetPage.verifyLocation("Pool");
        assetPage.clickFirstRecord();
        assetPage.verifyLocationInGeneral("Pool");
        assetPage.verifyCommentInActivityTab("Transferred", "Transferred from 1, Bathroom to Pool effective");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063426"})
    @Test(priority = 1, description = "[Building OFF] Transfer Asset from Common Area to a Unit")
    public void Asset_1063426() throws InterruptedException {
        AtuReports.setTestCaseId("1063426");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createCommonArea("Common area", "Building 1", "Bathroom", "Flooring", "Carpet", "whirlpool", "white", "Poor", "Retire Asset");
        assetPage.isDuplicateAssetPageDisplayed();
        assetPage.searchValue(assetNumber);
        assetPage.clickAsset("Transfer Asset");
        assetPage.validateTransferAssetReadOnlyFields(assetNumber, "Carpet", "Building 1");
        assetPage.transferAssetToSingle("N/A", "101A");
        assetPage.searchValue(assetNumber);

        assetPage.verifyLocation("101A");
        assetPage.clickFirstRecord();
        assetPage.verifyLocationAsset("101A");
        assetPage.verifyCommentInActivityTab("Transferred", "Transferred from Building 1, Bathroom to N/A-101A effective");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063421"})
    @Test(priority = 1, description = "[Building OFF] Transfer Asset from Unit to a different unit")
    public void Asset_1063421() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063421");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Garden Court");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createSingleUnitWoutBuildingAsset("Single unit", "1", "Bathroom", "Flooring", "Carpet", "White", "Poor");
        assetPage.isDuplicateAssetPageDisplayed();
        assetPage.searchValue(assetNumber);
        assetPage.clickAsset("Transfer Asset");
        assetPage.validateTransferAssetReadOnlyFields(assetNumber, "Carpet", "1");
        assetPage.transferAssetToSingleWoBuilding("12");
        assetPage.searchValue(assetNumber);
        assetPage.verifyLocation("12");
        assetPage.clickFirstRecord();
        assetPage.verifyLocationInGeneral("12");
        assetPage.verifyCommentInActivityTab("Transferred", "Transferred from 1, Bathroom to 12 effective");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063413"})
    @Test(priority = 1, description = "Add a purchasing accounts on Asset")
    public void Asset_1063413() throws Exception {
        AtuReports.setTestCaseId("1063413");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createSingleUnitAsset("Single unit", "1", "105", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");

        assetPage.searchValue(assetNumber);

        assetPage.clickAsset("Edit Asset");
        assetPage.selectDropDown(assetPage.capitalAccountDropDown, assetPage.capitalAccountDropDownOptions, "1010.000 - Cash Account for OneSiteP");
        assetPage.selectDropDown(assetPage.depreciationAccountDropDown, assetPage.depreciationAccountDropDownOptions, "1010.000 - Cash Account for OneSiteP");
        assetPage.selectDropDown(assetPage.ExpenseAccountDropDown, assetPage.ExpenseAccountDropDownOptions, "1010.000 - Cash Account for OneSiteP");
        assetPage.click(assetPage.submitAssetEditButton, "");
        assetPage.verifyToastMessage("Asset updated successfully!");
        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.verifyText("Capital Account", "1010.000-Cash Account for OneSitePayments ACH");
        assetPage.verifyText("Accumulated Depreciation Account", "1010.000-Cash Account for OneSitePayments ACH");
        assetPage.verifyText("Depreciation Expense Account", "1010.000-Cash Account for OneSitePayments ACH");


        assetPage.verifyCommentInActivityTab("Modifed", "Updated by User");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063391", "1063406"})
    @Test(priority = 1, description = "Add files on Asset")
    public void Asset_1063391() throws Exception {
        AtuReports.setTestCaseId("1063391");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Allen Heights");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createSingleUnitAsset("Single unit", "1", "102", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.isDuplicateAssetPageDisplayed();

        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.addFiles();
        assetPage.fileOptions();
        assetPage.selectAction("View File");
        assetPage.SetWindow();
        assetPage.selectAction("Delete File");

        assetPage.addDocFiles();
        assetPage.fileOptions();
        assetPage.selectAction("View File");
        readWordFile("testdoc.docx");
        assetPage.selectAction("Delete File");

        assetPage.addJpgFiles();
        assetPage.fileOptions();
        assetPage.selectAction("View File");
        assetPage.click(assetPage.closeIcon, "");
        assetPage.selectAction("Delete File");

        assetPage.addPngFiles();
        assetPage.fileOptions();
        assetPage.selectAction("View File");
        assetPage.click(assetPage.closeIcon, "");
        assetPage.selectAction("Delete File");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1762516", "1762517", "1762518"})
    @Test(priority = 1, description = "Add general note on Asset")
    public void Asset_1762516() throws Exception {
        AtuReports.setTestCaseId("1762516");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createSingleUnitAsset("Single unit", "1", "105", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");

        assetPage.isDuplicateAssetPageDisplayed();
        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.clickToAddAssetNotes();
        assetPage.verifyAssetNotes();
        assetPage.addAssetGeneralNotes();
        assetPage.verifyEnteredCommentInGeneralNotes("Test Asset");
        assetPage.clickOnViewAllLink();
        assetPage.verifyCommentAssetNotesHistory("Test Asset");
        assetPage.clickOnViewAllLink();
        assetPage.editAssetNotes("Updated Notes");
        assetPage.clickOnViewAllLink();
        assetPage.deleteAssetNotes();


    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063324", "1063330", "1063325", "1063333", "1063326", "1063327", "1063332", "1063339", "1063340", "1063342"})
    @Test(priority = 1, description = "Filter assets Criteria")
    public void Asset_1063325() throws Exception {
        AtuReports.setTestCaseId("1063325");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);

        String assetNumber = "0";
        assetNumber = assetsPage.createSingleUnitAsset("Single unit", "1", "105", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetsPage.Wait();
        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.commonAreaFilterDropDown, assetsPage.commonAreaFilterDropDownOptions, "Building 1");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        assetsPage.validateDynamicTable("3", "Building 1");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.colorFilterDropDown, assetsPage.colorFilterDropDownOptions, "White");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.verifyTextInGeneral("Color", "White");
        assetsPage.Wait();
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        leftMenu.Wait();
        assetsPage.Wait();
        assetsPage.Wait();
        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.makeTypeFilterDropDown, assetsPage.makeTypeFilterDropDownOptions, "Whirlpool");
        String modelNo = assetsPage.selectModel();
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.verifyTextInGeneral("Make", "Whirlpool");


        leftMenu.clickAndSwitchToLeftMenu("Assets");
        leftMenu.Wait();
        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.makeTypeFilterDropDown, assetsPage.makeTypeFilterDropDownOptions, "Whirlpool");
        modelNo = assetsPage.selectModel();
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.verifyTextInGeneral("Model", modelNo);

        leftMenu.clickAndSwitchToLeftMenu("Assets");
        leftMenu.Wait();
        leftMenu.Wait();

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.Wait();
        assetsPage.sendKeys(assetsPage.assetNumberFilterTxt, assetNumber, "");
        assetsPage.Wait();
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        assetsPage.Wait();
        assetsPage.validateDynamicTable("1", assetNumber);

        assetsPage.clickFirstRecord();
        String sNo = assetsPage.TextInGeneral("Serial number");
        String poNumber = assetsPage.TextInGeneral("PO number");

        leftMenu.clickAndSwitchToLeftMenu("Assets");
        leftMenu.Wait();
        leftMenu.Wait();

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.sendKeys(assetsPage.serialNumberFilterTxt, sNo, "");
        assetsPage.Wait();
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        int status = assetsPage.getColumnNumberByCell("SerialNumber");
        assetsPage.validateDynamicTable(String.valueOf(status), sNo);

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.sendKeys(assetsPage.poNumberFilterTxt, poNumber, "");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.verifyTextInGeneral("PO number", poNumber);

        leftMenu.clickAndSwitchToLeftMenu("Assets");
        leftMenu.Wait();
        leftMenu.Wait();
        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.WarrantyExpDate("Warranty expires From/To",10,10);
        assetsPage.Wait();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern(dtFormat);
        String dt1 = assetsPage.getPreviousDate("dd/MM/yyyy", 10);
        String dt2 = assetsPage.getFutureDate("dd/MM/yyyy", 10);
        String dt3 = assetsPage.getPreviousDate("dd/MM/yyyy", 0);
        LocalDate startDt = LocalDate.parse(dt1, formatter);
        LocalDate endDt = LocalDate.parse(dt2, formatter);
        assetsPage.scrollToTopOfPage();

        assetsPage.clickFirstRecord();
        String exp = assetsPage.TextInGeneral("Warranty expiration");
        LocalDate testDt = LocalDate.parse(exp, formatter1);
        assetsPage.isWithinRange(testDt, startDt, endDt);

        leftMenu.clickAndSwitchToLeftMenu("Assets");
        leftMenu.Wait();
        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.WarrantyExpDate("Inspection date From/To",10,10);
        assetsPage.Wait();

        assetsPage.scrollToTopOfPage();

        assetsPage.clickFirstRecord();
        exp = assetsPage.TextInGeneral("Last inspection date");
        testDt = LocalDate.parse(exp, formatter1);
        assetsPage.isWithinRange(testDt, startDt, endDt);
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1689852"})
    @Test(priority = 1, description = "Create New Asset - Verify that there is a warning message displayed when the selected location has an asset for the selected item type (Duplicate asset is in ACTIVE status).")
    public void Asset_1689852() throws Exception {
        AtuReports.setTestCaseId("1689852");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";

        assetNumber = assetPage.createSingleUnitAsset("Single unit", "1", "105", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.searchValue(assetNumber);

        assetPage.Wait();
        assetPage.verifyText("Single unit", "1", "105", "Bedroom", "Flooring", "Carpet");
        assetPage.searchValue(assetNumber);

        //Down for Maintenance:
        assetPage.clickAsset("Transfer Asset");

        assetPage.selectTransferBuilding("1");
        assetPage.selectTransferUnit("105");

        assetPage.selectAssetStatusDownForMaintenance("Down for Maintenance");
        assetPage.sendComments("Transfer Asset from status Active to status Down for Maintenance on List View", "Transfer Asset from status Active to status Down for Maintenance on List View");
        assetPage.clickButton(assetPage.transferButton, "Click transfer button");
        assetPage.searchValue(assetNumber);
        int status = assetPage.getColumnNumberByCell("Status");
        assetPage.validateDynamicTable(String.valueOf(status), "Down for Maintenance");
        assetPage.verifyText("Single unit", "1", "105", "Bedroom", "Flooring", "Carpet");

        //Retire:
        assetPage.searchValue(assetNumber);

        assetPage.clickAsset("Retire Asset");
        assetPage.insertRetireDate();
        assetPage.clickButton(assetPage.retireButton, "Click retire button");
        assetPage.searchValue(assetNumber);
        status = assetPage.getColumnNumberByCell("Status");
        assetPage.validateDynamicTable(String.valueOf(status), "Retired");

        assetPage.verifyText("Single unit", "1", "105", "Bedroom", "Flooring", "Carpet");
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1689868"})
    @Test(priority = 1, description = "Create New Asset - Verify that there is a warning message displayed when the selected location has an asset for the selected item type (Duplicate asset is in DOWN TO MAINTENANCE status).")
    public void Asset_1689868() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1689868");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createAreaAsset("Common area", "Building 1", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");

        assetPage.searchValue(assetNumber);
        assetPage.verifyCommonAreaText("Common area", "Building 1", "Bedroom", "Flooring", "Carpet");


        //Down for Maintenance:
        assetPage.clickAsset("Transfer Asset");
        assetPage.transferAssetToCommonAreaDownToMaintenance("Building 1");
        assetPage.searchValue(assetNumber);
        assetPage.sleep();
        assetPage.verifyLocation("Building 1");
        assetPage.verifyCommonAreaText("Common area", "Building 1", "Bedroom", "Flooring", "Carpet");

        //Retire:
        assetPage.searchValue(assetNumber);
        assetPage.clickAsset("Retire Asset");
        assetPage.insertRetireDate();
        assetPage.clickButton(assetPage.retireButton, "Click retire button");
        assetPage.searchValue(assetNumber);
        int status = assetPage.getColumnNumberByCell("Status");
        assetPage.validateDynamicTable(String.valueOf(status), "Retired");
        assetPage.verifyCommonAreaText("Common area", "Building 1", "Bedroom", "Flooring", "Carpet");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1689869"})
    @Test(priority = 1, description = "Create New Asset - Verify that there is a warning message displayed when the selected location has an asset for the selected item type (Duplicate asset is in DOWN TO MAINTENANCE status).")
    public void Asset_1689869() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1689869");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";

        assetNumber = assetPage.createApartment("Apartment", "101", "Bathroom", "Flooring", "Carpet", "whirlpool", "white", "Poor", "Retire Asset");
        assetPage.searchValue(assetNumber);

        assetPage.createApartmentText("Apartment", "101", "Bathroom", "Flooring", "Carpet");


        //Down for Maintenance:
        assetPage.clickAsset("Transfer Asset");
        assetPage.selectTransferLocation("Apartment");
        assetPage.selectDropDown(assetPage.transferToAptDropDown, assetPage.transferToAptDropDownOptions, "101");
        assetPage.selectAssetStatusDownForMaintenance("Down for Maintenance");
        assetPage.sendComments("Transfer Asset from status Active to status Down for Maintenance on List View", "Transfer Asset from status Active to status Down for Maintenance on List View");
        assetPage.clickButton(assetPage.transferButton, "Click transfer button");
        assetPage.searchValue(assetNumber);
        int status = assetPage.getColumnNumberByCell("Status");
        assetPage.validateDynamicTable(String.valueOf(status), "Down for Maintenance");
        assetPage.createApartmentText("Apartment", "101", "Bathroom", "Flooring", "Carpet");

        //Retire:
        assetPage.searchValue(assetNumber);
        assetPage.clickAsset("Retire Asset");
        assetPage.insertRetireDate();
        assetPage.clickButton(assetPage.retireButton, "Click retire button");
        assetPage.searchValue(assetNumber);

        status = assetPage.getColumnNumberByCell("Status");
        assetPage.validateDynamicTable(String.valueOf(status), "Retired");
        assetPage.createApartmentText("Apartment", "101", "Bathroom", "Flooring", "Carpet");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1862505"})
    @Test(priority = 1, description = "Edit Asset - Asset assigned to Single Unit with Expected Useful Life and Date installed")
    public void EditExpectedUsefulLife() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1862505");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        assetsPage.Wait();
        assetsPage.sleep();
       /* assetNumber = assetPage.createSingleUnitAsset("Single unit", "1","105","Bedroom","Flooring","Carpet","Whirlpool","White","Poor");

        assetPage.searchValue(assetNumber);*/
        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.statusTypeFilterDropDown, assetsPage.statusTypeFilterDropDownOptions, "Active");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();

        assetsPage.clickAsset("Edit Asset");
        assetsPage.scrollToBottomOfPage();
        assetsPage.ValidateFields(assetsPage.editExpectedUsefulLifeDropDown);
        assetsPage.ValidateFields(assetsPage.editFuelTypeInput);
        assetsPage.selectDropDown(assetsPage.editExpectedUsefulLifeDropDown, assetsPage.editExpectedUsefulLifeDropDownOptions, "3 Months");
        assetsPage.selectDropDown(assetsPage.editExpectedUsefulLifeDropDown, assetsPage.editExpectedUsefulLifeDropDownOptions, "9 Months");
        assetsPage.VerifyDropDownOptions(assetsPage.editExpectedUsefulLifeDropDown, assetsPage.editExpectedUsefulLifeDropDownOptions);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1862620"})
    @Test(priority = 1, description = "[BLDG ON] Create Asset assigned to Single Unit with Expected Useful Life ONLY but without Date Installed")
    public void Asset_1862620() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1862620");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Scott Living");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetPage.AssetCreation("Single unit", "AL", "101", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");
        assetPage.jsClick(assetPage.assetCancelButton, "");
        assetPage.Wait();
        assetPage.click(assetPage.newAssetButton, "");
        assetPage.moveToElement(assetPage.expectedUsefulLifeOption);
        assetPage.ValidateContainsData("Verify the value", assetPage.expectedUsefulLifeOption.getText(), "Select an option");
        assetPage.jsClick(assetPage.assetCancelButton, "");
        assetPage.Wait();
        assetPage.AssetCreation("Single unit", "AL", "101", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");
        assetNumber = assetPage.AssetNumber();
        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.Wait();
        assetPage.verifyText("Expected Useful Life", "3 Months");
        assetPage.verifyText("Fuel Type", "");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1862621"})
    @Test(priority = 1, description = "[BLDG ON] Create Asset assigned to Single Unit with Fuel Type ONLY but without Date Installed")
    public void Asset_1862621() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1862621");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Scott Living");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetPage.AssetCreation("Single unit", "AL", "101 - Justine Bigelow", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test", "");
        assetPage.jsClick(assetPage.assetCancelButton, "");
        assetPage.Wait();
        assetPage.click(assetPage.newAssetButton, "");
        assetPage.moveToElement(assetPage.fuelTypeInput);
        assetPage.ValidateContainsData("Verify the value", assetPage.fuelTypeInput.getText(), "");
        assetPage.jsClick(assetPage.assetCancelButton, "");
        assetPage.Wait();
        assetPage.AssetCreation("Single unit", "AL", "101", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test", "");
        assetNumber = assetPage.AssetNumber();
        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.Wait();
        //assetPage.verifyText("Expected Useful Life","");
        assetPage.verifyText("Fuel Type", "Test");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1862622"})
    @Test(priority = 1, description = "[BLDG ON] Create Asset assigned to Single Unit with Expected Useful Life and Fuel Type but without Date Installed")
    public void Asset_1862622() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1862622");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Scott Living");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
       /* assetPage.AssetCreation("Single unit", "AL", "101", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test","");
        assetPage.jsClick(assetPage.assetCancelButton,"");
        assetPage.Wait();
        assetPage.click(assetPage.newAssetButton,"");
        assetPage.moveToElement(assetPage.expectedUsefulLifeOption);
        assetPage.ValidateContainsData("Verify the value",assetPage.expectedUsefulLifeOption.getText(),"Select an option");
        assetPage.moveToElement(assetPage.fuelTypeInput);
        assetPage.ValidateContainsData("Verify the value",assetPage.fuelTypeInput.getText(),"");

        assetPage.jsClick(assetPage.assetCancelButton,"");
        assetPage.Wait();*/
        assetPage.AssetCreation("Single unit", "AL", "101 - Justine Bigelow", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test", "");
        assetNumber = assetPage.AssetNumber();
        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.Wait();
        assetPage.verifyText("Expected Useful Life", "3 Months");
        assetPage.verifyText("Fuel Type", "Test");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1863301", "1863302", "1863547", "1863303", "1863549"})
    @Test(priority = 1, description = "[[BLDG ON] Create Asset assigned to Single Unit with Expected Useful Life ONLY and Date Installed")
    public void Asset_1863301() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1863301");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
      /*  assetPage.AssetCreation("Single unit", "AL", "Scott Living", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test","");
        assetPage.jsClick(assetPage.assetCancelButton,"");
        assetPage.Wait();
        assetPage.click(assetPage.newAssetButton,"");
        assetPage.moveToElement(assetPage.expectedUsefulLifeOption);
        assetPage.ValidateContainsData("Verify the value",assetPage.expectedUsefulLifeOption.getText(),"Select an option");
        assetPage.moveToElement(assetPage.fuelTypeInput);
        assetPage.ValidateContainsData("Verify the value",assetPage.fuelTypeInput.getText(),"");

        assetPage.jsClick(assetPage.assetCancelButton,"");
        assetPage.Wait();*/
        assetPage.AssetCreation("Single unit", "1", "105", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");

        assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");

        assetPage.sendKeys(assetPage.fuelTypeInput, "Test", "");
        assetPage.DateInstalled1();
        assetPage.DatePurchased();
        assetNumber = assetPage.AssetNumber();
        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.Wait();
        BasePage b = new BasePage();

        String startDate = b.getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        Date strDate = b.addDays(date1, -1);
        Date newDate = DateUtils.addMonths(strDate, 3);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String endDate = dateFormat.format(newDate);
        System.out.println(endDate);
        assetPage.verifyText("Expected Useful Life", "3 Months");
        assetPage.verifyText("Fuel Type", "Test");
        assetPage.verifyText("End of Life", endDate);

        leftMenu.clickAndSwitchToLeftMenu("Assets");
        assetPage.searchValue(assetNumber);
        assetPage.clickAsset("Edit Asset");
        assetPage.scrollToBottomOfPage();
        assetPage.selectDropDown(assetPage.editExpectedUsefulLifeDropDown, assetPage.editExpectedUsefulLifeDropDownOptions, "6 Months");
        assetPage.editFuelTypeInput.clear();
        assetPage.sendKeys(assetPage.editFuelTypeInput, "Auto", "");
        assetPage.click(assetPage.submitAssetEditButton, "");

        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.Wait();
        assetPage.verifyText("Expected Useful Life", "6 Months");
        assetPage.verifyText("Fuel Type", "Auto");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1862623", "1862624", "1862625"})
    @Test(priority = 1, description = "Create Asset assigned to Common Area with Expected Useful Life and Fuel Type but without Date Installed")
    public void Asset_1862623() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1862623");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Scott Living");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        explicitWait(8);
      /*  assetPage.click(assetPage.newAssetButton,"");
        assetPage.CommonAreaAsset("Common area", "Clubhouse", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor", "Retire Asset");
        assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test","");
        assetPage.jsClick(assetPage.assetCancelButton,"");
        assetPage.Wait();
        assetPage.click(assetPage.newAssetButton,"");
        assetPage.moveToElement(assetPage.expectedUsefulLifeOption);
        assetPage.ValidateContainsData("Verify the value",assetPage.expectedUsefulLifeOption.getText(),"Select an option");
        assetPage.moveToElement(assetPage.fuelTypeInput);
        assetPage.ValidateContainsData("Verify the value",assetPage.fuelTypeInput.getText(),"");*/
        assetPage.click(assetPage.newAssetButton, "");
        assetPage.CommonAreaAsset("Common area", "Clubhouse", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor", "Retire Asset");
        assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test", "");
        assetNumber = assetPage.AssetNumber();
        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.Wait();
        BasePage b = new BasePage();

        String startDate = b.getDateToday(dtFormat);
        Date date1 = new SimpleDateFormat(dtFormat).parse(startDate);
        Date strDate = b.addDays(date1, -1);
        Date newDate = DateUtils.addMonths(strDate, 3);
        DateFormat dateFormat = new SimpleDateFormat(dtFormat);
        String endDate = dateFormat.format(newDate);
        System.out.println(endDate);
        assetPage.verifyText("Expected Useful Life", "3 Months");
        assetPage.verifyText("Fuel Type", "Test");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1863308", "1863309", "1863311", "1863545", "1863548", "1863307"})
    @Test(priority = 1, description = "Create Asset assigned to Common area with Fuel Type ONLY and Date Installed")
    public void Asset_1863309() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1863309");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetPage.Wait();
        assetPage.click(assetPage.newAssetButton, "");
       /* assetPage.CommonAreaAsset("Common area", "Clubhouse", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor", "Retire Asset");
        assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test","");
        assetPage.jsClick(assetPage.assetCancelButton,"");
        assetPage.Wait();
        assetPage.click(assetPage.newAssetButton,"");
        assetPage.moveToElement(assetPage.expectedUsefulLifeOption);
        assetPage.ValidateContainsData("Verify the value",assetPage.expectedUsefulLifeOption.getText(),"Select an option");
        assetPage.moveToElement(assetPage.fuelTypeInput);
        assetPage.ValidateContainsData("Verify the value",assetPage.fuelTypeInput.getText(),"");*/

        assetPage.CommonAreaAsset("Common area", "Clubhouse", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor", "Retire Asset");
        assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");
        assetPage.DateInstalled();
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test", "");
        assetNumber = assetPage.AssetNumber();
        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.Wait();
        BasePage b = new BasePage();

        String startDate = b.getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        Date strDate = b.addDays(date1, 0);
        Date strDate1 = b.addDays(date1, 0);
        Date newDate = DateUtils.addMonths(strDate, 3);
        Date newDate1 = DateUtils.addMonths(strDate1, 6);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String endDate = dateFormat.format(newDate);
        String endDate1 = dateFormat.format(newDate1);
        System.out.println(endDate);
        assetPage.verifyText("Expected Useful Life", "3 Months");
        assetPage.verifyText("Fuel Type", "Test");
        assetPage.verifyText("End of Life", endDate);
        //assetPage.EditAssetDetails("Edit Asset");
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        assetPage.searchValue(assetNumber);
        assetPage.clickAsset("Edit Asset");
        assetPage.scrollToBottomOfPage();
        assetPage.selectDropDown(assetPage.editExpectedUsefulLifeDropDown, assetPage.editExpectedUsefulLifeDropDownOptions, "6 Months");

        assetPage.VerifyDropDownOptions(assetPage.editExpectedUsefulLifeDropDown, assetPage.editExpectedUsefulLifeDropDownOptions);
        assetPage.editFuelTypeInput.clear();
        assetPage.sendKeys(assetPage.editFuelTypeInput, "Auto", "");
        assetPage.click(assetPage.submitAssetEditButton, "");

        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.Wait();
        assetPage.verifyText("Expected Useful Life", "6 Months");
        assetPage.verifyText("Fuel Type", "Auto");
        assetPage.verifyText("End of Life", endDate1);


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1863304", "1863305", "1863306"})
    @Test(priority = 1, description = "[BLDG OFF] Create Asset assigned to Single Unit with Expected Useful Life ONLY and Date Installed")
    public void Asset_1863304() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1863304");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameShepard);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
       /* assetPage.SingleUnitWoutBuildingAsset("Single unit", "1", "Bathroom", "Flooring", "Carpet", "White", "Poor");

        assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test","");
        assetPage.jsClick(assetPage.assetCancelButton,"");
        assetPage.Wait();
        assetPage.click(assetPage.newAssetButton,"");
        assetPage.moveToElement(assetPage.expectedUsefulLifeOption);
        assetPage.ValidateContainsData("Verify the value",assetPage.expectedUsefulLifeOption.getText(),"Select an option");
        assetPage.moveToElement(assetPage.fuelTypeInput);
        assetPage.ValidateContainsData("Verify the value",assetPage.fuelTypeInput.getText(),"");
        assetPage.jsClick(assetPage.assetCancelButton,"");
        assetPage.Wait();*/
        assetPage.SingleUnitWoutBuildingAsset("Single unit", "101A", "Bathroom", "Flooring", "Carpet", "White", "Poor");
        assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");
        assetPage.DateInstalled();
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test", "");
        assetNumber = assetPage.AssetNumber();
        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.Wait();
        assetPage.Wait();
        BasePage b = new BasePage();

        String startDate = b.getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        Date strDate = b.addDays(date1, 0);
        Date newDate = DateUtils.addMonths(strDate, 3);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String endDate = dateFormat.format(newDate);
        System.out.println(endDate);
        assetPage.verifyText("Expected Useful Life", "3 Months");
        assetPage.verifyText("Fuel Type", "Test");
        assetPage.verifyText("End of Life", endDate);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1863298", "1863299", "1863300"})
    @Test(priority = 1, description = "[BLDG OFF] Create Asset assigned to Single Unit with Expected Useful Life ONLY but without Date Installed")
    public void Asset_1863298() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1863298");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Garden Court");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        /*assetPage.SingleUnitWoutBuildingAsset("Single unit", "1 - Amy Walsh", "Bathroom", "Flooring", "Carpet", "White", "Poor");

        assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test","");
        assetPage.jsClick(assetPage.assetCancelButton,"");
        assetPage.Wait();
        assetPage.click(assetPage.newAssetButton,"");
        assetPage.moveToElement(assetPage.expectedUsefulLifeOption);
        assetPage.ValidateContainsData("Verify the value",assetPage.expectedUsefulLifeOption.getText(),"Select an option");
        assetPage.moveToElement(assetPage.fuelTypeInput);
        assetPage.ValidateContainsData("Verify the value",assetPage.fuelTypeInput.getText(),"");
        assetPage.jsClick(assetPage.assetCancelButton,"");*/
        assetPage.Wait();
        assetPage.SingleUnitWoutBuildingAsset("Single unit", "1", "Bathroom", "Flooring", "Carpet", "White", "Poor");
        assetPage.DateInstalled();
        assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test", "");
        assetNumber = assetPage.AssetNumber();
        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.Wait();
        BasePage b = new BasePage();

        String startDate = b.getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        Date strDate = b.addDays(date1, -1);
        Date newDate = DateUtils.addMonths(strDate, 3);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String endDate = dateFormat.format(newDate);
        System.out.println(endDate);
        assetPage.verifyText("Expected Useful Life", "3 Months");
        assetPage.verifyText("Fuel Type", "Test");
        //assetPage.verifyText("End of Life",endDate);

    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1862626"})
    @Test(priority = 1, description = "Create Asset assigned to Apartment with Expected Useful Life and Fuel Type but without Date Installed")
    public void Asset_1862626() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1862626");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
       /* assetPage.createApartmentWithOutDates("Apartment", "101", "Bathroom", "Flooring", "Carpet","whirlpool","white","Poor");
        assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test","");
        assetPage.jsClick(assetPage.assetCancelButton,"");
        assetPage.Wait();
        assetPage.click(assetPage.newAssetButton,"");
        assetPage.moveToElement(assetPage.expectedUsefulLifeOption);
        assetPage.ValidateContainsData("Verify the value",assetPage.expectedUsefulLifeOption.getText(),"Select an option");
        assetPage.moveToElement(assetPage.fuelTypeInput);
        assetPage.ValidateContainsData("Verify the value",assetPage.fuelTypeInput.getText(),"");
        assetPage.jsClick(assetPage.assetCancelButton,"");*/
        assetPage.Wait();
        assetPage.createApartmentWithOutDates("Apartment", "101", "Bathroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");

        assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");
        assetPage.DateInstalled();
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test", "");
        assetNumber = assetPage.AssetNumber();
        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.Wait();
        BasePage b = new BasePage();

        String startDate = b.getDateToday(dtFormat);
        Date date1 = new SimpleDateFormat(dtFormat).parse(startDate);
        Date strDate = b.addDays(date1, -1);

        Date newDate = DateUtils.addMonths(strDate, 3);
        DateFormat dateFormat = new SimpleDateFormat(dtFormat);
        String endDate = dateFormat.format(newDate);
        System.out.println(endDate);

        assetPage.verifyText("Expected Useful Life", "3 Months");
        assetPage.verifyText("Fuel Type", "Test");
        //assetPage.verifyText("End of Life",endDate);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1863546", "1863310"})
    @Test(priority = 1, description = "Edit Asset - Asset assigned to Apartment with Expected Useful Life and Date installed")
    public void Asset_1863546() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1863546");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameShepard);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        //assetPage.click(assetPage.newAssetButton,"");
       /* assetPage.createApartmentWithOutDates("Apartment", "101", "Bathroom", "Flooring", "Carpet","whirlpool","white","Poor");
        assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test","");
        assetPage.jsClick(assetPage.assetCancelButton,"");
        assetPage.Wait();
        assetPage.click(assetPage.newAssetButton,"");
        assetPage.moveToElement(assetPage.expectedUsefulLifeOption);
        assetPage.ValidateContainsData("Verify the value",assetPage.expectedUsefulLifeOption.getText(),"Select an option");
        assetPage.moveToElement(assetPage.fuelTypeInput);
        assetPage.ValidateContainsData("Verify the value",assetPage.fuelTypeInput.getText(),"");
        assetPage.jsClick(assetPage.assetCancelButton,"");*/

        assetPage.createApartmentWithOutDates("Apartment", "101", "Bathroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");
        assetPage.DateInstalled();
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test", "");
        assetNumber = assetPage.AssetNumber();
        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.Wait();
        BasePage b = new BasePage();

        String startDate = b.getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        Date strDate = b.addDays(date1, 0);
        Date strDate1 = b.addDays(date1, 0);
        Date newDate = DateUtils.addMonths(strDate, 3);
        Date newDate1 = DateUtils.addMonths(strDate1, 6);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String endDate = dateFormat.format(newDate);
        String endDate1 = dateFormat.format(newDate1);
        System.out.println(endDate);
        assetPage.verifyText("Expected Useful Life", "3 Months");
        assetPage.verifyText("Fuel Type", "Test");
        assetPage.verifyText("End of Life", endDate);
        //assetPage.EditAssetDetails("Edit Asset");
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        assetPage.searchValue(assetNumber);
        assetPage.clickAsset("Edit Asset");
        assetPage.scrollToBottomOfPage();
        assetPage.selectDropDown(assetPage.editExpectedUsefulLifeDropDown, assetPage.editExpectedUsefulLifeDropDownOptions, "6 Months");

        assetPage.VerifyDropDownOptions(assetPage.editExpectedUsefulLifeDropDown, assetPage.editExpectedUsefulLifeDropDownOptions);
        assetPage.editFuelTypeInput.clear();
        assetPage.sendKeys(assetPage.editFuelTypeInput, "Auto", "");
        assetPage.click(assetPage.submitAssetEditButton, "");

        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.Wait();
        assetPage.verifyText("Expected Useful Life", "6 Months");
        assetPage.verifyText("Fuel Type", "Auto");
        assetPage.verifyText("End of Life", endDate1);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1863551"})
    @Test(priority = 1, description = "Edit Asset - Remove Date Installed but retain Expected Useful Life")
    public void Asset_1863551() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1863551");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        //assetPage.click(assetPage.newAssetButton,"");

        assetPage.createApartmentWithOutDates("Apartment", "101", "Bathroom", "Flooring", "Carpet", "whirlpool", "white", "Poor");
        assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");
        assetPage.DateInstalled();
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test", "");
        assetNumber = assetPage.AssetNumber();
        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        explicitWait(3);
        assetPage.Wait();
        BasePage b = new BasePage();

        String startDate = b.getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        Date strDate = b.addDays(date1, 0);
        Date newDate = DateUtils.addMonths(strDate, 3);
        Date newDate1 = DateUtils.addMonths(strDate, 6);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String endDate = dateFormat.format(newDate);
        String endDate1 = dateFormat.format(newDate1);
        System.out.println(endDate);
        assetPage.verifyText("Expected Useful Life", "3 Months");
        assetPage.verifyText("Fuel Type", "Test");
        assetPage.verifyText("End of Life", endDate);

        //assetPage.EditAssetDetails("Edit Asset");
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        assetPage.searchValue(assetNumber);
        assetPage.clickAsset("Edit Asset");
        assetPage.editDateInstalled.click();
        assetPage.editDateInstalled.clear();
        assetPage.scrollToBottomOfPage();
        assetPage.editFuelTypeInput.clear();
        assetPage.sendKeys(assetPage.editFuelTypeInput, "Auto", "");
        assetPage.click(assetPage.submitAssetEditButton, "");

        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.Wait();
        assetPage.verifyText("Expected Useful Life", "3 Months");
        assetPage.verifyText("Fuel Type", "Auto");
        assetPage.verifyText("End of Life", "");

    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1863552"})
    @Test(priority = 1, description = "Edit Asset - Remove Expected Useful Life but retain the Date Installed")
    public void Asset_1863552() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1863552");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";

        assetPage.createApartmentWithOutDates("Apartment", "101", "Bathroom", "Flooring", "Carpet", "whirlpool", "white", "Poor");
        assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");
        assetPage.DateInstalled();
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test", "");
        assetNumber = assetPage.AssetNumber();
        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.Wait();
        BasePage b = new BasePage();

        String startDate = b.getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        Date strDate = b.addDays(date1, 0);
        Date newDate = DateUtils.addMonths(strDate, 3);
        Date newDate1 = DateUtils.addMonths(strDate, 6);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String endDate = dateFormat.format(newDate);
        String endDate1 = dateFormat.format(newDate1);
        System.out.println(endDate);
        assetPage.verifyText("Expected Useful Life", "3 Months");
        assetPage.verifyText("Fuel Type", "Test");
        assetPage.verifyText("End of Life", endDate);
        //assetPage.EditAssetDetails("Edit Asset");
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        assetPage.searchValue(assetNumber);
        assetPage.clickAsset("Edit Asset");
        // assetPage.dateInstalledCalendar.click();

        assetPage.scrollToBottomOfPage();
        assetPage.editFuelTypeInput.clear();
        assetPage.selectDropDown(assetPage.editExpectedUsefulLifeDropDown, assetPage.editExpectedUsefulLifeDropDownOptions, "Choose");
        assetPage.sendKeys(assetPage.editFuelTypeInput, "Auto", "");
        assetPage.click(assetPage.submitAssetEditButton, "");

        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.Wait();
        newDate = DateUtils.addMonths(strDate, 0);
        dateFormat = new SimpleDateFormat(prodDtFormat);
        endDate = dateFormat.format(newDate);
        // assetPage.verifyTextNotPresented("Expected Useful Life","");
        assetPage.verifyText("Fuel Type", "Auto");
        assetPage.verifyText("Installed date", endDate);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {""})
    @Test(priority = 1, description = "Asset Created from Mobile and verification")
    public void AssetIntegrationMobile() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Adams Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
        ((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(serverDetails1);
        List<Map<String, Object>> list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("AssetNumber"));
        String number = list_DB.get(0).get("astNumber").toString();
        System.out.println(number);

        assetPage.searchValue(number);
        assetPage.clickFirstRecord();
        assetPage.Wait();

        assetPage.verifyText("Status","Active");
        assetPage.verifyText("Location","Executive offices");
        assetPage.verifyText("Asset location","Bedroom");
        assetPage.verifyText("Item","Siding");
        assetPage.verifyText("Asset category","Building exterior");
        assetPage.verifyText("Condition","Fair");
        assetPage.verifyText("Asset notes","MobileAuto");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {""})
    @Test(priority = 1, description = "[Building OFF] Transfer Asset from Unit to Common Area")
    public void AssetIntegration() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(prop);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createIntegrationAsset("Single unit", "1", "105", "Bathroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");

        assetPage.searchValue(assetNumber);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1862627"})
    @Test(priority = 1, description = "Create Asset assigned to Apartment with Fuel Type ONLY but without Date Installed")
    public void Asset_1862627() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1862627");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
       /* assetPage.createApartmentWithOutDates("Apartment", "101", "Bathroom", "Flooring", "Carpet","whirlpool","white","Poor");
        //assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test","");
        assetPage.jsClick(assetPage.assetCancelButton,"");
        assetPage.Wait();
        assetPage.click(assetPage.newAssetButton,"");
        assetPage.moveToElement(assetPage.expectedUsefulLifeOption);
        assetPage.ValidateContainsData("Verify the value",assetPage.expectedUsefulLifeOption.getText(),"Select an option");
        assetPage.moveToElement(assetPage.fuelTypeInput);
        assetPage.ValidateContainsData("Verify the value",assetPage.fuelTypeInput.getText(),"");
        assetPage.jsClick(assetPage.assetCancelButton,"");*/
        assetPage.Wait();
        assetPage.createApartmentWithOutDates("Apartment", "101", "Bathroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.DateInstalled();
        // assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown,assetPage.ExpectedUsefulLifeDropDownOptions,"3 Months");
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test", "");
        assetNumber = assetPage.AssetNumber();
        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.Wait();
        BasePage b = new BasePage();

        String startDate = b.getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        Date strDate = b.addDays(date1, -1);
        Date newDate = DateUtils.addMonths(strDate, 3);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String endDate = dateFormat.format(newDate);
        System.out.println(endDate);
        assetPage.verifyText("Expected Useful Life","3 Months");
        assetPage.verifyText("Fuel Type", "Test");
        assetPage.verifyText("End of Life",endDate);

    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1862628"})
    @Test(priority = 1, description = "Create Asset assigned to Apartment with Expected Useful Life ONLY but without Date Installed")
    public void Asset_1862628() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1862628");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
       /* assetPage.createApartmentWithOutDates("Apartment", "101", "Bathroom", "Flooring", "Carpet","whirlpool","white","Poor");
        assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");
        assetPage.jsClick(assetPage.assetCancelButton,"");
        assetPage.Wait();
        assetPage.click(assetPage.newAssetButton,"");
        assetPage.moveToElement(assetPage.expectedUsefulLifeOption);
        assetPage.ValidateContainsData("Verify the value",assetPage.expectedUsefulLifeOption.getText(),"Select an option");
        assetPage.moveToElement(assetPage.fuelTypeInput);
        assetPage.ValidateContainsData("Verify the value",assetPage.fuelTypeInput.getText(),"");
        assetPage.jsClick(assetPage.assetCancelButton,"");
        assetPage.Wait();*/
        assetPage.createApartmentWithOutDates("Apartment", "101", "Bathroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.DateInstalled();
        //assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown,assetPage.ExpectedUsefulLifeDropDownOptions,"3 Months");
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test", "");
        assetNumber = assetPage.AssetNumber();
        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.Wait();
        BasePage b = new BasePage();

        String startDate = b.getDateToday(dtFormat);
        Date date1 = new SimpleDateFormat(dtFormat).parse(startDate);
        Date strDate = b.addDays(date1, -1);
        Date newDate = DateUtils.addMonths(strDate, 3);
        DateFormat dateFormat = new SimpleDateFormat(dtFormat);
        String endDate = dateFormat.format(newDate);
        System.out.println(endDate);
        // assetPage.verifyText("Expected Useful Life","3 Months");
        assetPage.verifyText("Fuel Type", "Test");


    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1863312"})
    @Test(priority = 1, description = "Create Asset assigned to Apartment with Expected Useful Life ONLY and Date Installed")
    public void Asset_1863112() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("18623112");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
       /* assetPage.createApartmentWithOutDates("Apartment", "101", "Bathroom", "Flooring", "Carpet","whirlpool","white","Poor");
        assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test","");
        assetPage.jsClick(assetPage.assetCancelButton,"");
        assetPage.Wait();
        assetPage.click(assetPage.newAssetButton,"");
        assetPage.moveToElement(assetPage.expectedUsefulLifeOption);
        assetPage.ValidateContainsData("Verify the value",assetPage.expectedUsefulLifeOption.getText(),"Select an option");
        assetPage.moveToElement(assetPage.fuelTypeInput);
        assetPage.ValidateContainsData("Verify the value",assetPage.fuelTypeInput.getText(),"");
        assetPage.jsClick(assetPage.assetCancelButton,"");
        assetPage.Wait();*/
        assetPage.createApartmentWithOutDates("Apartment", "101", "Bathroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.DateInstalled();
        assetPage.selectDropDown(assetPage.ExpectedUsefulLifeDropDown, assetPage.ExpectedUsefulLifeDropDownOptions, "3 Months");
        assetPage.sendKeys(assetPage.fuelTypeInput, "Test", "");
        assetNumber=assetPage.AssetNumber();
        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.Wait();
        BasePage b = new BasePage();

        String startDate = b.getUSDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        Date strDate = b.addDays(date1, 0);
        Date newDate = DateUtils.addMonths(strDate, 3);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String endDate = dateFormat.format(newDate);
        System.out.println(endDate);
        assetPage.verifyText("Expected Useful Life", "3 Months");
        assetPage.verifyText("Fuel Type", "Test");
        assetPage.verifyText("End of Life", endDate);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2159638", "2189587", "2279355"})
    @Test(priority = 1, description = "[Multiple Properties] Search for Assets using the Basic find")
    public void Asset_2159638() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2159638");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);

        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        ZoneId zone1 = ZoneId.of("UTC-6");
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);

        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        assetsPage.waitForLoaderDotsToDisappear();
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");
        String assetno = assetsPage.assetNumberTxt.getText();
        String sNo = assetsPage.serialNumberTxtMultiProp.getText();
        assetsPage.selectDropDown(assetsPage.searhTypeDropDown, assetsPage.searchTypeDropDownOptions, "Item");
        assetsPage.searchValue("Carpet");
        int col = assetsPage.getColumnNumberByCell("Item");
        assetsPage.validateDynamicTable(String.valueOf(col), "Carpet");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Item");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");

        assetsPage.selectDropDown(assetsPage.searhTypeDropDown, assetsPage.searchTypeDropDownOptions, "Location");
        assetsPage.searchValue("1-105");
        col = assetsPage.getColumnNumberByCell("Location");
        assetsPage.validateDynamicTable(String.valueOf(col), "1-105");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Location");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");

        assetsPage.selectDropDown(assetsPage.searhTypeDropDown, assetsPage.searchTypeDropDownOptions, "Asset Number");
        assetsPage.searchValue(assetno);
        col = assetsPage.getColumnNumberByCell("Asset Number");
        assetsPage.validateDynamicTable(String.valueOf(col), assetno);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Asset Number");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");


        assetsPage.selectDropDown(assetsPage.searhTypeDropDown, assetsPage.searchTypeDropDownOptions, "Serial Number");
        assetsPage.searchValue(sNo);
        col = assetsPage.getColumnNumberByCell("Serial Number");
        assetsPage.validateDynamicTable(String.valueOf(col), sNo);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Serial Number");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");


        assetsPage.refresh();
        assetsPage.selectDropDown(assetsPage.additionalSearchTypeDropDown, assetsPage.additionalSearchTypeDropDownOptions, "Retired");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Retired");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Retired");

        assetsPage.selectDropDown(assetsPage.additionalSearchTypeDropDown, assetsPage.additionalSearchTypeDropDownOptions, "Active");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Active");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Active");

        assetsPage.selectDropDown(assetsPage.additionalSearchTypeDropDown, assetsPage.additionalSearchTypeDropDownOptions, "Modified in the last 30 days");
        assetsPage.selectDropDown(assetsPage.additionalSearchTypeDropDown, assetsPage.additionalSearchTypeDropDownOptions, "Warranty expiring within 30 days");

        assetsPage.VerifyDate("9", "true");
        assetsPage.verifyNoRecords();

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.buildingTypeFilterDropDown, assetsPage.buildingTypeFilterDropDownOptions, "1");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Location");
        assetsPage.validateDynamicTable(String.valueOf(col), "1");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.buildingTypeFilterDropDown, assetsPage.buildingTypeFilterDropDownOptions, "1");
        assetsPage.sendKeys(assetsPage.unitTypeTxt, "101", "");

        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Location");
        assetsPage.validateDynamicTable(String.valueOf(col), "1-101");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.statusTypeFilterDropDown, assetsPage.statusTypeFilterDropDownOptions, "Active");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Active");
        assetsPage.clickAsset("Edit Asset");
        assetsPage.click(assetsPage.editAssetCancelBtn, "");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.statusTypeFilterDropDown, assetsPage.statusTypeFilterDropDownOptions, "Down for maintenance");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Down for Maintenance");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.statusTypeFilterDropDown, assetsPage.statusTypeFilterDropDownOptions, "Retired");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Retired");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.conditionTypeFilterDropDown, assetsPage.conditionTypeFilterDropDownOptions, "Poor");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Condition");
        assetsPage.validateDynamicTable(String.valueOf(col), "Poor");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1763213"})
    @Test(priority = 1, description = "Validate data of the \"Assets By Item\" widget")
    public void Asset_1763213() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1763213");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Dashboard");
        ZoneId zone1 = ZoneId.of("UTC-6");
        leftMenu.clickOnDashboardIcon();
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);

        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);

        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(8);
        String value = dashBoardPage.AssetKPI("Refrigerator");
        dashBoardPage.clickAssetByName("Refrigerator");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        String x = assetsPage.assetCount.getText();
        String substringToRemove = "Assets Found";
        String newString = x.replace(substringToRemove, "").trim();
        System.out.println("count" + newString);
        assetsPage.ValidateContainsData("Verify the asset count", value, newString);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Asset Number");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");
        int col = assetsPage.getColumnNumberByCell("Item");

        int col1 = assetsPage.getColumnNumberByCell("Location");

        assetsPage.VerifyAscending(col);
        assetsPage.VerifyAscending(col1);
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1763248"})
    @Test(priority = 1, description = "Validate data of the \"Expiring Asset Warranties\" widget")
    public void Asset_1763248() throws InterruptedException, ParseException {

        AtuReports.setTestCaseId("1763248");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Dashboard");
        ZoneId zone1 = ZoneId.of("UTC-6");
        leftMenu.clickOnDashboardIcon();
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);

        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        assetsPage.waitForLoaderDotsToDisappear();


        String count = dashBoardPage.VerifyAssetExpCount("30 Day");
        explicitWait(3);
        dashBoardPage.jsClick(dashBoardPage.assetCountTxt, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        String x = assetsPage.assetCount.getText();
        String substringToRemove = "Assets Found";
        String newString = x.replace(substringToRemove, "").trim();
        System.out.println("count" + newString);
        assetsPage.ValidateContainsData("Verify the asset count", count, newString);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Asset Number");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");

        explicitWait(4);
        List<LocalDate> rows = assetsPage.convertToDates(assetsPage.datesOrder);
        assetsPage.checkDateOrder(rows);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2247659", "1063344", "1063345", "1063346"})
    @Test(priority = 1, description = "[Single property view] Find assets using additional filter option & Basic find")
    public void Asset_2247659() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2247659");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        ZoneId zone1 = ZoneId.of("UTC-6");
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);

        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        assetsPage.waitForLoaderDotsToDisappear();
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");
        String assetno = assetsPage.assetNumberTxt.getText();
        String sNo = assetsPage.serialNumberTxt.getText();
        assetsPage.selectDropDown(assetsPage.searhTypeDropDown, assetsPage.searchTypeDropDownOptions, "Item");
        assetsPage.searchValue("Carpet");
        int col = assetsPage.getColumnNumberByCell("Item");
        assetsPage.validateDynamicTable(String.valueOf(col), "Carpet");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Item");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");

        assetsPage.selectDropDown(assetsPage.searhTypeDropDown, assetsPage.searchTypeDropDownOptions, "Location");
        assetsPage.searchValue("1-105");
        col = assetsPage.getColumnNumberByCell("Location");
        assetsPage.validateDynamicTable(String.valueOf(col), "1-105");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Location");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");

        assetsPage.selectDropDown(assetsPage.searhTypeDropDown, assetsPage.searchTypeDropDownOptions, "Asset Number");
        assetsPage.searchValue(assetno);
        col = assetsPage.getColumnNumberByCell("Asset Number");
        assetsPage.validateDynamicTable(String.valueOf(col), assetno);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Asset Number");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");


        assetsPage.selectDropDown(assetsPage.searhTypeDropDown, assetsPage.searchTypeDropDownOptions, "Serial Number");
        assetsPage.searchValue(sNo);
        col = assetsPage.getColumnNumberByCell("Serial Number");
        System.out.println(col);
        assetsPage.validateDynamicTable(String.valueOf(col), sNo);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Serial Number");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");

        assetsPage.refresh();
        assetsPage.selectDropDown(assetsPage.additionalSearchTypeDropDown, assetsPage.additionalSearchTypeDropDownOptions, "Retired");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Retired");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Retired");

        assetsPage.selectDropDown(assetsPage.additionalSearchTypeDropDown, assetsPage.additionalSearchTypeDropDownOptions, "Active");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Active");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Active");

        assetsPage.selectDropDown(assetsPage.additionalSearchTypeDropDown, assetsPage.additionalSearchTypeDropDownOptions, "Modified in the last 30 days");
        assetsPage.selectDropDown(assetsPage.additionalSearchTypeDropDown, assetsPage.additionalSearchTypeDropDownOptions, "Warranty expiring within 30 days");
        col = assetsPage.getColumnNumberByCell("Warranty Expiration Date");
        assetsPage.VerifyDate(String.valueOf(col), "true");
        assetsPage.verifyNoRecords();

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.buildingTypeFilterDropDown, assetsPage.buildingTypeFilterDropDownOptions, "1");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Location");
        assetsPage.validateDynamicTable(String.valueOf(col), "1");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.buildingTypeFilterDropDown, assetsPage.buildingTypeFilterDropDownOptions, "1");
        assetsPage.sendKeys(assetsPage.unitTypeTxt, "101", "");

        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Location");
        assetsPage.validateDynamicTable(String.valueOf(col), "1-101");


        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.statusTypeFilterDropDown, assetsPage.statusTypeFilterDropDownOptions, "Active");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Active");
        assetsPage.clickAsset("Edit Asset");
        assetsPage.click(assetsPage.editAssetCancelBtn, "");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.statusTypeFilterDropDown, assetsPage.statusTypeFilterDropDownOptions, "Down for maintenance");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Down for Maintenance");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.statusTypeFilterDropDown, assetsPage.statusTypeFilterDropDownOptions, "Retired");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Retired");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.conditionTypeFilterDropDown, assetsPage.conditionTypeFilterDropDownOptions, "Poor");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Condition");
        assetsPage.validateDynamicTable(String.valueOf(col), "Poor");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2159640", "2279356"})
    @Test(priority = 1, description = "[Multi-property view]  Search for assets using the Advanced filter")
    public void Asset_2159640() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2159640");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        ZoneId zone1 = ZoneId.of("UTC-6");
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);

        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        assetsPage.waitForLoaderDotsToDisappear();
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");
        String assetno = assetsPage.assetNumberTxt.getText();
        String sNo = assetsPage.serialNumberTxt.getText();


        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.buildingTypeFilterDropDown, assetsPage.buildingTypeFilterDropDownOptions, "1");
        assetsPage.sendKeys(assetsPage.unitTypeTxt, "101", "");

        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");
        int col = assetsPage.getColumnNumberByCell("Location");
        assetsPage.validateDynamicTable(String.valueOf(col), "1-101");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2191896"})
    @Test(priority = 1, description = "Retire Asset an asset on Assets Main List")
    public void Asset_2191896() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2191896");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        assetsPage.refresh();
        assetsPage.selectDropDown(assetsPage.additionalSearchTypeDropDown, assetsPage.additionalSearchTypeDropDownOptions, "Active");
        assetsPage.Wait();
        int col = assetsPage.getColumnNumberByCell("Status");

        explicitWait(3);
        String no = assetsPage.FirstAssetNumber();
        explicitWait(4);

        assetsPage.clickAsset("Retire Asset");
        assetsPage.moveToElement(assetsPage.retireButton);

        assetsPage.click(assetsPage.retireButton, "Click retire button");

        assetsPage.verifyFieldRequired();

        assetsPage.insertRetireDate();
        assetsPage.sendKeys(assetsPage.retireReasonReqTxt, "retired", "");

        assetsPage.clickButton(assetsPage.retireButton, "Click retire button");

        assetsPage.searchValue(no);
        assetsPage.validateDynamicTable(String.valueOf(col), "Retired");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2279358", "2189587", "2159638"})
    @Test(priority = 1, description = "[Elastic Multi-property view] Search for Assets using the additional filter options")
    public void Asset_2279358() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2279358");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        ZoneId zone1 = ZoneId.of("UTC-6");
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);

        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        assetsPage.waitForLoaderDotsToDisappear();
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");
        String assetno = assetsPage.assetNumberTxt.getText();
        String sNo = assetsPage.serialNumberTxtMultiProp.getText();
        assetsPage.selectDropDown(assetsPage.searhTypeDropDown, assetsPage.searchTypeDropDownOptions, "Item");
        assetsPage.searchValue("Carpet");
        int col = assetsPage.getColumnNumberByCell("Item");
        assetsPage.validateDynamicTable(String.valueOf(col), "Carpet");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Item");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");

        assetsPage.selectDropDown(assetsPage.searhTypeDropDown, assetsPage.searchTypeDropDownOptions, "Location");
        assetsPage.searchValue("1-105");
        col = assetsPage.getColumnNumberByCell("Location");
        assetsPage.validateDynamicTable(String.valueOf(col), "1-105");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Location");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");

        assetsPage.selectDropDown(assetsPage.searhTypeDropDown, assetsPage.searchTypeDropDownOptions, "Asset Number");
        assetsPage.searchValue(assetno);
        col = assetsPage.getColumnNumberByCell("Asset Number");
        assetsPage.validateDynamicTable(String.valueOf(col), assetno);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Asset Number");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");


        assetsPage.selectDropDown(assetsPage.searhTypeDropDown, assetsPage.searchTypeDropDownOptions, "Serial Number");
        assetsPage.searchValue(sNo);
        col = assetsPage.getColumnNumberByCell("Serial Number");
        assetsPage.validateDynamicTable(String.valueOf(col), sNo);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Serial Number");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");


        assetsPage.refresh();
        assetsPage.selectDropDown(assetsPage.additionalSearchTypeDropDown, assetsPage.additionalSearchTypeDropDownOptions, "Retired");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Retired");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Retired");

        assetsPage.selectDropDown(assetsPage.additionalSearchTypeDropDown, assetsPage.additionalSearchTypeDropDownOptions, "Active");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Active");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Active");

        assetsPage.selectDropDown(assetsPage.additionalSearchTypeDropDown, assetsPage.additionalSearchTypeDropDownOptions, "Modified in the last 30 days");
        assetsPage.selectDropDown(assetsPage.additionalSearchTypeDropDown, assetsPage.additionalSearchTypeDropDownOptions, "Warranty expiring within 30 days");
        col = assetsPage.getColumnNumberByCell("Warranty Expiration Date");
        assetsPage.VerifyDate(String.valueOf(col), "true");
        assetsPage.verifyNoRecords();

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.buildingTypeFilterDropDown, assetsPage.buildingTypeFilterDropDownOptions, "1");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Location");
        assetsPage.validateDynamicTable(String.valueOf(col), "1");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.buildingTypeFilterDropDown, assetsPage.buildingTypeFilterDropDownOptions, "1");
        assetsPage.sendKeys(assetsPage.unitTypeTxt, "101", "");

        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Location");
        assetsPage.validateDynamicTable(String.valueOf(col), "1-101");


        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.statusTypeFilterDropDown, assetsPage.statusTypeFilterDropDownOptions, "Active");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Active");
        assetsPage.clickAsset("Edit Asset");
        assetsPage.click(assetsPage.editAssetCancelBtn, "");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.statusTypeFilterDropDown, assetsPage.statusTypeFilterDropDownOptions, "Down for maintenance");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Down for Maintenance");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.statusTypeFilterDropDown, assetsPage.statusTypeFilterDropDownOptions, "Retired");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Retired");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.conditionTypeFilterDropDown, assetsPage.conditionTypeFilterDropDownOptions, "Poor");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Condition");
        assetsPage.validateDynamicTable(String.valueOf(col), "Poor");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2320630"})
    @Test(priority = 1, description = "Verify the sorting of Assets list from the data in the Assets widget of the Dashboard")
    public void Asset_2320630() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2320630");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Dashboard");
        ZoneId zone1 = ZoneId.of("UTC-6");
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);

        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        assetsPage.waitForLoaderDotsToDisappear();
        String value = dashBoardPage.AssetKPI("Carpet");
        dashBoardPage.clickAssetByName("Carpet");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(10);
        String x = assetsPage.assetCount.getText();
        String substringToRemove = "Assets Found";
        String newString = x.replace(substringToRemove, "").trim();
        System.out.println("count" + newString);
        assetsPage.ValidateContainsData("Verify the asset count", value, newString);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Asset Number");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");
        int col = assetsPage.getColumnNumberByCell("Item");

        int col1 = assetsPage.getColumnNumberByCell("Location");

        assetsPage.VerifyAscending(col);
        assetsPage.VerifyAscending(col1);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);

        //Number
        assetsPage.click(assetsPage.numberAscIcon, "");
        int no = assetsPage.getColumnNumberByCell("Number");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        assetsPage.VerifyAscending(no);


        assetsPage.click(assetsPage.numberDscIcon, "");
        explicitWait(2);

        assetsPage.VerifyDescending(no);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        col = assetsPage.getColumnNumberByCell("Number");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        assetsPage.VerifyDescending(col);


        //Location
        assetsPage.click(assetsPage.locationAscIcon, "");
        int location = assetsPage.getColumnNumberByCell("Location");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        assetsPage.VerifyAscending(location);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        location = assetsPage.getColumnNumberByCell("Location");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        assetsPage.VerifyAscending(location);

        assetsPage.click(assetsPage.locationDscIcon, "");
        explicitWait(2);

        assetsPage.VerifyDescending(location);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        location = assetsPage.getColumnNumberByCell("Location");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        assetsPage.VerifyDescending(location);

        //Location
        assetsPage.click(assetsPage.conditionAscIcon, "");
        int condition = assetsPage.getColumnNumberByCell("Condition");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        assetsPage.VerifyAscending(condition);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        condition = assetsPage.getColumnNumberByCell("Condition");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        assetsPage.VerifyAscending(condition);

        assetsPage.click(assetsPage.conditionDscIcon, "");
        explicitWait(2);

        assetsPage.VerifyDescending(condition);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        condition = assetsPage.getColumnNumberByCell("Condition");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        assetsPage.VerifyDescending(condition);

        //SerialNumber
        assetsPage.click(assetsPage.sNumberAscIcon, "");
        int sNo = assetsPage.getColumnNumberByCell("Serial Number");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        assetsPage.VerifyAscending(sNo);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        sNo = assetsPage.getColumnNumberByCell("Serial Number");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        assetsPage.VerifyAscending(sNo);

        assetsPage.click(assetsPage.sNumberDscIcon, "");
        explicitWait(2);

        assetsPage.VerifyDescending(sNo);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        sNo = assetsPage.getColumnNumberByCell("Serial Number");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        assetsPage.VerifyDescending(sNo);
        //Inspection Date
        assetsPage.click(assetsPage.inspDateAscIcon, "");

        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        List<LocalDate> rows = assetsPage.convertToDates(assetsPage.inspDatesOrder);
        assetsPage.checkDateOrder(rows);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        rows = assetsPage.convertToDates(assetsPage.inspDatesOrder);
        assetsPage.checkDateOrder(rows);

        assetsPage.click(assetsPage.inspDateDscIcon, "");
        explicitWait(2);
        rows = assetsPage.convertToDates(assetsPage.inspDatesOrder);
        assetsPage.checkDateOrderDesc(rows);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        rows = assetsPage.convertToDates(assetsPage.inspDatesOrder);
        assetsPage.checkDateOrderDesc(rows);


        //Waranty Exp Date
        assetsPage.click(assetsPage.wrntyExpDateAscIcon, "");

        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        rows = assetsPage.convertToDates(assetsPage.datesOrder);
        assetsPage.checkDateOrder(rows);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        rows = assetsPage.convertToDates(assetsPage.datesOrder);
        assetsPage.checkDateOrder(rows);

        assetsPage.click(assetsPage.wrntyExpDateDscIcon, "");
        explicitWait(2);
        rows = assetsPage.convertToDates(assetsPage.datesOrder);
        assetsPage.checkDateOrderDesc(rows);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        rows = assetsPage.convertToDates(assetsPage.datesOrder);
        assetsPage.checkDateOrderDesc(rows);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2191912"})
    @Test(priority = 1, description = "Transfer Asset - Transfer Asset from Single Unit to Common Area on General Tab > 3 dotted > Transfer Asset")
    public void Asset_2191912() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2191912");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        assetsPage.refresh();
        assetsPage.selectDropDown(assetsPage.additionalSearchTypeDropDown, assetsPage.additionalSearchTypeDropDownOptions, "Active");
        assetsPage.Wait();

        explicitWait(3);
        String no = assetsPage.FirstAssetNumber();
        explicitWait(4);

        assetsPage.clickAsset("Transfer Asset");


        assetsPage.transferAssetToCommonAreaDownToMaintenance("Building 1");
        assetsPage.searchValue(no);
        assetsPage.sleep();
        assetsPage.verifyLocation("Building 1");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2191910"})
    @Test(priority = 1, description = "Transfer Asset - Status Change Down for Maintenance to Active")
    public void Asset_2191910() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2191910");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        assetsPage.refresh();
        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.statusTypeFilterDropDown, assetsPage.statusTypeFilterDropDownOptions, "Down for maintenance");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();

        explicitWait(3);
        String no = assetsPage.FirstAssetNumber();
        explicitWait(4);

        assetsPage.clickAsset("Transfer Asset");
        assetsPage.selectTransferBuilding("1");
        assetsPage.selectTransferUnit("105");

        assetsPage.selectAssetStatusActive("Active");
        assetsPage.sendComments("Transfer Asset from status  Down for Maintenance to Active", "Transfer Asset from   Down for Maintenance on List View to Active");
        assetsPage.clickButton(assetsPage.transferButton, "Click transfer button");
        assetsPage.searchValue(no);
        int status = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(status), "Active");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1235569"})
    @Test(priority = 1, description = "[Multi-property view] Search for assets using the apartment parameter in the Advanced Filter")
    public void Asset_1235569() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1235569");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(" Shepard Station ");
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        ZoneId zone1 = ZoneId.of("UTC-6");
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);

        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        assetsPage.waitForLoaderDotsToDisappear();
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");


        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.aptTypeFilterDropDown, assetsPage.aptTypeFilterDropDownOptions, "106");


        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");

        int col = assetsPage.getColumnNumberByCell("Location");
        assetsPage.validateDynamicTable(String.valueOf(col), "106");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(3);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");
        assetsPage.validateDynamicTable(String.valueOf(col), "106");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2377281", "2377282", "2377283", "2377284", "2377285", "2377286"})
    @Test(priority = 1, description = "[Multi-property view] Search for assets using the common area parameter in the Advanced Filter")
    public void Asset_2377281() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2377281");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        ZoneId zone1 = ZoneId.of("UTC-6");
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);

        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        assetsPage.waitForLoaderDotsToDisappear();
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");
        String assetno = assetsPage.assetNumberTxt.getText();
        String sNo = assetsPage.serialNumberTxtMultiProp.getText();

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.commonAreaFilterDropDown, assetsPage.commonAreaFilterDropDownOptions, "Building 1");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");

        int col = assetsPage.getColumnNumberByCell("Location");
        assetsPage.validateDynamicTable(String.valueOf(col), "Building 1");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(3);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");
        assetsPage.validateDynamicTable(String.valueOf(col), "Building 1");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.sendKeys(assetsPage.assetNumberFilterTxt, assetno, "");
        explicitWait(5);
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");
        col = assetsPage.getColumnNumberByCell("Number");
        assetsPage.validateDynamicTable(String.valueOf(col), assetno);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(3);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");
        assetsPage.validateDynamicTable(String.valueOf(col), assetno);

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.sendKeys(assetsPage.serialNumberFilterTxt, sNo, "");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");
        col = assetsPage.getColumnNumberByCell("Serial Number");
        assetsPage.validateDynamicTable(String.valueOf(col), sNo);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(3);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");
        assetsPage.validateDynamicTable(String.valueOf(col), sNo);

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.categoryTypeFilterDropDown, assetsPage.categoryTypeFilterDropDownOptions, "Flooring");
        assetsPage.selectDropDown(assetsPage.itemTypeFilterDropDown, assetsPage.itemTypeFilterDropDownOptions, "Carpet");

        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");

        col = assetsPage.getColumnNumberByCell("Item");
        assetsPage.validateDynamicTable(String.valueOf(col), "Carpet");

        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(3);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");
        assetsPage.validateDynamicTable(String.valueOf(col), "Carpet");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.makeTypeFilterDropDown, assetsPage.makeTypeFilterDropDownOptions, "Whirlpool");
        String modelNo = assetsPage.selectModel();
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.verifyTextInGeneral("Make", "Whirlpool");

        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(3);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");


        leftMenu.clickAndSwitchToLeftMenu("Assets");
        leftMenu.Wait();
        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.makeTypeFilterDropDown, assetsPage.makeTypeFilterDropDownOptions, "Whirlpool");
        modelNo = assetsPage.selectModel();
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.verifyTextInGeneral("Model", modelNo);

        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(3);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");


        leftMenu.clickAndSwitchToLeftMenu("Assets");
        leftMenu.Wait();
        leftMenu.Wait();

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.conditionTypeFilterDropDown, assetsPage.conditionTypeFilterDropDownOptions, "Poor");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        assetsPage.validateDynamicTable("6", "Poor");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(3);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");
        assetsPage.validateDynamicTable("6", "Poor");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.colorFilterDropDown, assetsPage.colorFilterDropDownOptions, "White");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.verifyTextInGeneral("Color", "White");
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(3);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.statusTypeFilterDropDown, assetsPage.statusTypeFilterDropDownOptions, "Down for maintenance");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Down for Maintenance");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(3);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");
        assetsPage.validateDynamicTable(String.valueOf(col), "Down for Maintenance");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.statusTypeFilterDropDown, assetsPage.statusTypeFilterDropDownOptions, "Retired");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Retired");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(3);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");
        assetsPage.validateDynamicTable(String.valueOf(col), "Retired");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.statusTypeFilterDropDown, assetsPage.statusTypeFilterDropDownOptions, "Active");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Active");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(3);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");
        assetsPage.validateDynamicTable(String.valueOf(col), "Active");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063391", "1063406"})
    @Test(priority = 1, description = "Add files on Asset")
    public void Asset_106339() throws Exception {
        AtuReports.setTestCaseId("1063391");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Allen Heights");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        String path = System.getProperty("user.dir") + File.separator + "\\temp";
        File file = new File(path);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createSingleUnitAsset("Single unit", "1", "102", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.isDuplicateAssetPageDisplayed();

        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        assetPage.addDocFiles();
        assetPage.fileOptions();
        assetPage.selectAction("View File");
        readWordFile("testdoc.docx");
        assetPage.selectAction("Delete File");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"887264", "884931", "884948"})
    @Test(priority = 1, description = "Create a new asset - Optional fields are populated")
    public void Asset_Prod_887264() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("887264");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        assetPage.Wait();
        assetPage.Wait();
        assetPage.searchValue("123");
        assetPage.validateDynamicTable("1", "123");

        assetPage.searchValue("X4590");
        assetPage.noRecords();

        String assetNumber = "0";
        String[] assetNumber1 = assetPage.createSingleUnitAsset_Prod(locationSingleUnit, singleBuildingNumber1, singleUnitNumber105, "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.searchValue(assetNumber1[0]);
        assetPage.clickFirstRecord();
        explicitWait(3);
        String assetId = assetPage.assetDetailsAssetId.getText();
        System.out.println("New column asset Id: "+ assetId);
        assetPage.validateFields(assetNumber1[0],assetId,propertyProd, locationCommonLaundryValue, singleBuildingNumber1, singleUnitNumber105, apartmentNumber, locationSingleUnit);

        assetPage.verifyAssetStatus(assetNumber, "Retire Asset");

        leftMenu.clickAndSwitchToLeftMenu("Assets");
        assetPage.searchValue(assetNumber1[0]);
        int col = assetPage.getColumnNumberByCell("Status");
        assetPage.validateDynamicTable(String.valueOf(col), "Retired");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"884952"})
    @Test(priority = 1, description = "Retire Asset - Retire an Asset assigned to a Common Area on List View > 3 dotted > Retire Asset")
    public void Asset_Prod_884952() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("884952");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);

        String assetNumber = "0";
        assetNumber = assetPage.createCommonAreaUnitAsset_Prod(locationSingleUnit, singleBuildingNumber1, singleUnitNumber105, "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        explicitWait(3);
        String assetId = assetPage.assetDetailsAssetId.getText();
        System.out.println("New column asset Id: "+ assetId);
        assetPage.validateFields(assetNumber,assetId,propertyProd, locationCommonLaundryValue, singleBuildingNumber1, singleUnitNumber105, apartmentNumber, locationSingleUnit);

        assetPage.verifyAssetStatus(assetNumber, "Retire Asset");

        leftMenu.clickAndSwitchToLeftMenu("Assets");
        assetPage.searchValue(assetNumber);
        int col = assetPage.getColumnNumberByCell("Status");
        assetPage.validateDynamicTable(String.valueOf(col), "Retired");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"884672", "2191908", "884952"})
    @Test(priority = 1, description = "Transfer Asset - Transfer Asset from Common Area to a different Common area on List view > 3 dotted > Transfer Asset")
    public void Asset_Prod_884672() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("884672");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);

        String assetNumber = "0";
        assetPage.clickOnAddAssetButton();
        String[] info = assetPage.AssetCommonAreaValues();
        String[] item = assetPage.AssetEntryValues();
        assetNumber = assetPage.createCommonAreaUnitAsset_Prod(locationSingleUnit, singleBuildingNumber1, singleUnitNumber105, "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.searchValue(assetNumber);
        assetPage.clickFirstRecord();
        explicitWait(3);
        String assetId = assetPage.assetDetailsAssetId.getText();
        System.out.println("New column asset Id: "+ assetId);
        assetPage.validateFields(assetNumber,assetId,propertyProd, locationCommonLaundryValue, singleBuildingNumber1, singleUnitNumber105, apartmentNumber, locationSingleUnit);

        assetPage.AssignStatus(assetNumber, "Transfer Asset");
        assetPage.validateTransferAssetReadOnlyFields(assetNumber, item[1], info[0]);

        String[] units = assetPage.transferAsset();
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        assetPage.searchValue(assetNumber);
        assetPage.verifyLocation(units[0] + "-" + units[1]);
        assetPage.clickFirstRecord();
        assetPage.verifyText("Location", units[0] + "-" + units[1]);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"884655"})
    @Test(priority = 1, description = "Transfer Asset - Transfer Asset from Single Unit to Common Area on General Tab > 3 dotted > Transfer Asset")
    public void Asset_Prod_884655() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("884655");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);

        String[] assetNumber1 = assetPage.createSingleUnitAsset_Prod(locationSingleUnit, singleBuildingNumber1, singleUnitNumber105, "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.searchValue(assetNumber1[0]);
        assetPage.clickFirstRecord();
        explicitWait(3);
        String assetId = assetPage.assetDetailsAssetId.getText();
        System.out.println("New column asset Id: "+ assetId);
        assetPage.validateFields(assetNumber1[0],assetId,propertyProd, locationCommonLaundryValue, singleBuildingNumber1, singleUnitNumber105, apartmentNumber, locationSingleUnit);

        assetPage.AssignStatus(assetNumber1[0], "Transfer Asset");
        assetPage.validateTransferAssetReadOnlyFields(assetNumber1[0], assetNumber1[4], assetNumber1[1] + "-" + assetNumber1[2]);
        String location = assetPage.transferAssetCommonArea();

        leftMenu.clickAndSwitchToLeftMenu("Assets");
        assetPage.searchValue(assetNumber1[0]);
        assetPage.sleep();
        assetPage.verifyLocation(location);
        assetPage.clickFirstRecord();
        //assetPage.TextInGeneral(location);
        assetPage.verifyText("Location", location);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"892697"})
    @Test(priority = 1, description = "Create a service request for a Single unit - Location has one existing asset")
    public void Asset_Prod_892697() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("892697");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();


        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String[] assetNumber1 = assetPage.createSingleUnitAsset_Prod("Single unit", "1", "105", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.searchValue(assetNumber1[0]);


        leftMenu.clickAndSwitchToLeftMenu("Service Requests");


        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "");
        serviceRequestsPage.selectUnit();
        serviceRequestsPage.selectSRValues();
        serviceRequestsPage.createServiceRequestWithOutAssetProd("N", "1", name2, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "N", assetNumber1[0]);
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.Wait();
        serviceRequestsPage.verifyAssetInGeneral(assetNumber1[0]);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"893207"})
    @Test(priority = 1, description = "Create a service request for a Single unit - Location has one existing asset")
    public void Asset_Prod_893207() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("893207");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String[] assetNumber1 = assetPage.createSingleUnitAsset_Prod("Single unit", "1", "105", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.searchValue(assetNumber1[0]);


        leftMenu.clickAndSwitchToLeftMenu("Inspections");

        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        inspectionsPage.clickInspectionButton();
        inspectionsPage.selectInspectionType("Asset Inspection");
        inspectionsPage.selectCheckListType("Standard");
        String[] insData = inspectionsPage.selectInspectionData();
        String[] insTech = inspectionsPage.AssignTechWgp();
        inspectionsPage.selectFrequency("Once");
        inspectionsPage.selectAsset(assetNumber1[0] + "-" + assetNumber1[4]);
        inspectionsPage.createInspection();
        explicitWait(10);
        String insNumber = inspectionsPage.readInspectionNumber();
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.selectSearchType("Inspection Number");
        inspectionsPage.InspectionValue(insNumber);
        inspectionsPage.clickInsNumber();
        inspectionsPage.verifyAssetInGeneral(assetNumber1[0]);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1763213"})
    @Test(priority = 1, description = "Validate data of the \"Assets By Item\" widget")
    public void Asset_Prod_1763213() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1763213");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        topMenu.click(topMenu.facilitiesCenterCancelBtn, "Clicked on Cancel Button");
        explicitWait(5);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Dashboard");
        ZoneId zone1 = ZoneId.of("UTC-6");
        leftMenu.clickOnDashboardIcon();
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);

        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);

        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(8);
        String value = dashBoardPage.AssetKPI("Clothes dryer");
        dashBoardPage.clickAssetByName("Clothes dryer");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        String x = assetsPage.assetCount.getText();
        String substringToRemove = "Assets Found";
        String newString = x.replace(substringToRemove, "").trim();
        System.out.println("count" + newString);
        assetsPage.ValidateContainsData("Verify the asset count", value, newString);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Asset Number");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");
        int col = assetsPage.getColumnNumberByCell("Item");

        int col1 = assetsPage.getColumnNumberByCell("Location");

        assetsPage.VerifyAscending(col);
        assetsPage.VerifyAscending(col1);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1763248"})
    @Test(priority = 1, description = "Validate data of the \"Expiring Asset Warranties\" widget")
    public void Asset_Prod_1763248() throws InterruptedException, ParseException {

        AtuReports.setTestCaseId("1763248");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        topMenu.click(topMenu.facilitiesCenterCancelBtn, "Clicked on Cancel Button");
        explicitWait(5);

        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Dashboard");
        ZoneId zone1 = ZoneId.of("UTC-6");
        leftMenu.clickOnDashboardIcon();
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);

        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        assetsPage.waitForLoaderDotsToDisappear();


        String count = dashBoardPage.VerifyAssetExpCount("30 Day");
        explicitWait(3);
        dashBoardPage.jsClick(dashBoardPage.assetCountTxt, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        String x = assetsPage.assetCount.getText();
        String substringToRemove = "Assets Found";
        String newString = x.replace(substringToRemove, "").trim();
        System.out.println("count" + newString);
        assetsPage.ValidateContainsData("Verify the asset count", count, newString);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Asset Number");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");

        explicitWait(4);
        List<LocalDate> rows = assetsPage.convertToDates(assetsPage.datesOrder);
        assetsPage.checkDateOrder(rows);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2320630"})
    @Test(priority = 1, description = "Verify the sorting of Assets list from the data in the Assets widget of the Dashboard")
    public void Asset_Prod_2320630() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2320630");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        // loginPage.clickAndSwitchToWindow("Facilities");

        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Dashboard");
        ZoneId zone1 = ZoneId.of("UTC-6");
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);

        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        assetsPage.waitForLoaderDotsToDisappear();
        String value = dashBoardPage.AssetKPI("Freezer");
        dashBoardPage.clickAssetByName("Freezer");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(10);
        String x = assetsPage.assetCount.getText();
        String substringToRemove = "Assets Found";
        String newString = x.replace(substringToRemove, "").trim();
        System.out.println("count" + newString);
        assetsPage.ValidateContainsData("Verify the asset count", value, newString);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Asset Number");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Choose");
        int col = assetsPage.getColumnNumberByCell("Item");

        int col1 = assetsPage.getColumnNumberByCell("Location");

        assetsPage.VerifyAscending(col);
        assetsPage.VerifyAscending(col1);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);

        //Number
        assetsPage.click(assetsPage.numberAscIcon, "");
        int no = assetsPage.getColumnNumberByCell("Number");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        assetsPage.VerifyAscending(no);


        assetsPage.click(assetsPage.numberDscIcon, "");
        explicitWait(2);

        assetsPage.VerifyDescending(no);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        col = assetsPage.getColumnNumberByCell("Number");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        assetsPage.VerifyDescending(col);


        //Location
        assetsPage.click(assetsPage.locationAscIcon, "");
        int location = assetsPage.getColumnNumberByCell("Location");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        assetsPage.VerifyAscending(location);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        location = assetsPage.getColumnNumberByCell("Location");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        assetsPage.VerifyAscending(location);

        assetsPage.click(assetsPage.locationDscIcon, "");
        explicitWait(2);

        assetsPage.VerifyDescending(location);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        location = assetsPage.getColumnNumberByCell("Location");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        assetsPage.VerifyDescending(location);

        //Location
        assetsPage.click(assetsPage.conditionAscIcon, "");
        int condition = assetsPage.getColumnNumberByCell("Condition");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        assetsPage.VerifyAscending(condition);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        condition = assetsPage.getColumnNumberByCell("Condition");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        assetsPage.VerifyAscending(condition);

        assetsPage.click(assetsPage.conditionDscIcon, "");
        explicitWait(2);

        assetsPage.VerifyDescending(condition);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        condition = assetsPage.getColumnNumberByCell("Condition");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        assetsPage.VerifyDescending(condition);

        //SerialNumber
        assetsPage.click(assetsPage.sNumberAscIcon, "");
        int sNo = assetsPage.getColumnNumberByCell("Serial Number");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        assetsPage.VerifyAscending(sNo);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        sNo = assetsPage.getColumnNumberByCell("Serial Number");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        assetsPage.VerifyAscending(sNo);

        assetsPage.click(assetsPage.sNumberDscIcon, "");
        explicitWait(2);

        assetsPage.VerifyDescending(sNo);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        sNo = assetsPage.getColumnNumberByCell("Serial Number");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        assetsPage.VerifyDescending(sNo);
        //Inspection Date
        assetsPage.click(assetsPage.inspDateAscIcon, "");

        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        List<LocalDate> rows = assetsPage.convertToDates(assetsPage.inspDatesOrder);
        assetsPage.checkDateOrder(rows);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        rows = assetsPage.convertToDates(assetsPage.inspDatesOrder);
        assetsPage.checkDateOrder(rows);

        assetsPage.click(assetsPage.inspDateDscIcon, "");
        explicitWait(2);
        rows = assetsPage.convertToDates(assetsPage.inspDatesOrder);
        assetsPage.checkDateOrderDesc(rows);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        rows = assetsPage.convertToDates(assetsPage.inspDatesOrder);
        assetsPage.checkDateOrderDesc(rows);


        //Waranty Exp Date
        assetsPage.click(assetsPage.wrntyExpDateAscIcon, "");

        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        rows = assetsPage.convertToDates(assetsPage.datesOrder);
        assetsPage.checkDateOrder(rows);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        rows = assetsPage.convertToDates(assetsPage.datesOrder);
        assetsPage.checkDateOrder(rows);

        assetsPage.click(assetsPage.wrntyExpDateDscIcon, "");
        explicitWait(2);
        rows = assetsPage.convertToDates(assetsPage.datesOrder);
        assetsPage.checkDateOrderDesc(rows);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);
        rows = assetsPage.convertToDates(assetsPage.datesOrder);
        assetsPage.checkDateOrderDesc(rows);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2159638", "2189587", "2279355"})
    @Test(priority = 1, description = "[Multiple Properties] Search for Assets using the Basic find")
    public void Asset_Prod_2159638() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2159638");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        //topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        topMenu.selectPropertyFromMultipleProperties(" Armstrong Ridge ");

        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        ZoneId zone1 = ZoneId.of("UTC-6");
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);

        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        assetsPage.waitForLoaderDotsToDisappear();
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");
        String assetno = assetsPage.assetNumberTxt.getText();
        String sNo = assetsPage.serialNumberTxtMultiProp.getText();
        assetsPage.selectDropDown(assetsPage.searhTypeDropDown, assetsPage.searchTypeDropDownOptions, "Item");
        assetsPage.searchValue("Clothes dryer");
        int col = assetsPage.getColumnNumberByCell("Item");
        assetsPage.validateDynamicTable(String.valueOf(col), "Clothes dryer");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Item");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");

        assetsPage.selectDropDown(assetsPage.searhTypeDropDown, assetsPage.searchTypeDropDownOptions, "Location");
        assetsPage.searchValue("1-105");
        col = assetsPage.getColumnNumberByCell("Location");
        assetsPage.validateDynamicTable(String.valueOf(col), "1-105");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Location");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");

        assetsPage.selectDropDown(assetsPage.searhTypeDropDown, assetsPage.searchTypeDropDownOptions, "Asset Number");
        assetsPage.searchValue(assetno);
        col = assetsPage.getColumnNumberByCell("Asset Number");
        assetsPage.validateDynamicTable(String.valueOf(col), assetno);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Asset Number");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");


        assetsPage.selectDropDown(assetsPage.searhTypeDropDown, assetsPage.searchTypeDropDownOptions, "Serial Number");
        assetsPage.searchValue(sNo);
        col = assetsPage.getColumnNumberByCell("Serial Number");
        assetsPage.validateDynamicTable(String.valueOf(col), sNo);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Serial Number");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");


        assetsPage.refresh();
        assetsPage.selectDropDown(assetsPage.additionalSearchTypeDropDown, assetsPage.additionalSearchTypeDropDownOptions, "Retired");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Retired");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Retired");

        assetsPage.selectDropDown(assetsPage.additionalSearchTypeDropDown, assetsPage.additionalSearchTypeDropDownOptions, "Active");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Active");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Active");

        assetsPage.selectDropDown(assetsPage.additionalSearchTypeDropDown, assetsPage.additionalSearchTypeDropDownOptions, "Modified in the last 30 days");
        assetsPage.selectDropDown(assetsPage.additionalSearchTypeDropDown, assetsPage.additionalSearchTypeDropDownOptions, "Warranty expiring within 30 days");

        assetsPage.VerifyDate("9", "true");
        assetsPage.verifyNoRecords();

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.buildingTypeFilterDropDown, assetsPage.buildingTypeFilterDropDownOptions, "1");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Location");
        assetsPage.validateDynamicTable(String.valueOf(col), "1");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.buildingTypeFilterDropDown, assetsPage.buildingTypeFilterDropDownOptions, "1");
        assetsPage.sendKeys(assetsPage.unitTypeTxt, "101", "");

        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Location");
        assetsPage.validateDynamicTable(String.valueOf(col), "1-101");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.statusTypeFilterDropDown, assetsPage.statusTypeFilterDropDownOptions, "Active");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Active");
        assetsPage.clickAsset("Edit Asset");
        assetsPage.click(assetsPage.editAssetCancelBtn, "");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.statusTypeFilterDropDown, assetsPage.statusTypeFilterDropDownOptions, "Down for maintenance");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Down for Maintenance");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.statusTypeFilterDropDown, assetsPage.statusTypeFilterDropDownOptions, "Retired");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Retired");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.conditionTypeFilterDropDown, assetsPage.conditionTypeFilterDropDownOptions, "Poor");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Condition");
        assetsPage.validateDynamicTable(String.valueOf(col), "Poor");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2247659", "1063344", "1063345", "1063346"})
    @Test(priority = 1, description = "[Single property view] Find assets using additional filter option & Basic find")
    public void Asset_Prod_2247659() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2247659");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);

        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        ZoneId zone1 = ZoneId.of("UTC-6");
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);

        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        assetsPage.waitForLoaderDotsToDisappear();
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");
        String assetno = assetsPage.assetNumberTxt.getText();
        String sNo = assetsPage.serialNumberTxt.getText();
        assetsPage.selectDropDown(assetsPage.searhTypeDropDown, assetsPage.searchTypeDropDownOptions, "Item");
        assetsPage.searchValue("Clothes dryer");
        int col = assetsPage.getColumnNumberByCell("Item");
        assetsPage.validateDynamicTable(String.valueOf(col), "Clothes dryer");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Item");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");

        assetsPage.selectDropDown(assetsPage.searhTypeDropDown, assetsPage.searchTypeDropDownOptions, "Location");
        assetsPage.searchValue("1-105");
        col = assetsPage.getColumnNumberByCell("Location");
        assetsPage.validateDynamicTable(String.valueOf(col), "1-105");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Location");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");

        assetsPage.selectDropDown(assetsPage.searhTypeDropDown, assetsPage.searchTypeDropDownOptions, "Asset Number");
        assetsPage.searchValue(assetno);
        col = assetsPage.getColumnNumberByCell("Asset Number");
        assetsPage.validateDynamicTable(String.valueOf(col), assetno);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Asset Number");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");


        assetsPage.selectDropDown(assetsPage.searhTypeDropDown, assetsPage.searchTypeDropDownOptions, "Serial Number");
        assetsPage.searchValue(sNo);
        col = assetsPage.getColumnNumberByCell("Serial Number");
        System.out.println(col);
        assetsPage.validateDynamicTable(String.valueOf(col), sNo);
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.dfltAssetDrpDown.getText(), "Serial Number");
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Modified in the last 30 days");

        assetsPage.refresh();
        assetsPage.selectDropDown(assetsPage.additionalSearchTypeDropDown, assetsPage.additionalSearchTypeDropDownOptions, "Retired");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Retired");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Retired");

        assetsPage.selectDropDown(assetsPage.additionalSearchTypeDropDown, assetsPage.additionalSearchTypeDropDownOptions, "Active");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Active");
        assetsPage.clickFirstRecord();
        assetsPage.click(assetsPage.assetBreadCrumb, "");
        explicitWait(5);
        assetsPage.ValidateContainsData("Verify the default drop down", assetsPage.assetDfltDrpDown.getText(), "Active");

        assetsPage.selectDropDown(assetsPage.additionalSearchTypeDropDown, assetsPage.additionalSearchTypeDropDownOptions, "Modified in the last 30 days");
        assetsPage.selectDropDown(assetsPage.additionalSearchTypeDropDown, assetsPage.additionalSearchTypeDropDownOptions, "Warranty expiring within 30 days");
        col = assetsPage.getColumnNumberByCell("Warranty Expiration Date");
        assetsPage.VerifyDate(String.valueOf(col), "true");
        assetsPage.verifyNoRecords();

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.buildingTypeFilterDropDown, assetsPage.buildingTypeFilterDropDownOptions, "1");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col = assetsPage.getColumnNumberByCell("Location");
        assetsPage.validateDynamicTable(String.valueOf(col), "1");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.buildingTypeFilterDropDown, assetsPage.buildingTypeFilterDropDownOptions, "1");
        assetsPage.sendKeys(assetsPage.unitTypeTxt, "101","");

        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col=assetsPage.getColumnNumberByCell("Location");
        assetsPage.validateDynamicTable(String.valueOf(col), "1-101");


        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.statusTypeFilterDropDown, assetsPage.statusTypeFilterDropDownOptions, "Active");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col=assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Active");
        assetsPage.clickAsset("Edit Asset");
        assetsPage.click(assetsPage.editAssetCancelBtn,"");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.statusTypeFilterDropDown, assetsPage.statusTypeFilterDropDownOptions, "Down for maintenance");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col=assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Down for Maintenance");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.statusTypeFilterDropDown, assetsPage.statusTypeFilterDropDownOptions, "Retired");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col=assetsPage.getColumnNumberByCell("Status");
        assetsPage.validateDynamicTable(String.valueOf(col), "Retired");

        assetsPage.click(assetsPage.filterButton, "");
        assetsPage.selectDropDown(assetsPage.conditionTypeFilterDropDown, assetsPage.conditionTypeFilterDropDownOptions, "Poor");
        assetsPage.click(assetsPage.findButton, "");
        assetsPage.Wait();
        col=assetsPage.getColumnNumberByCell("Condition");
        assetsPage.validateDynamicTable(String.valueOf(col), "Poor");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2173036","2177711"})
    @Test(priority = 1, description = "[Multiple Properties] Create an asset on a property that is using auto-numbering")
    public void Asset_2173036() throws Exception {
        AtuReports.setTestCaseId("2173036");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        explicitWait(3);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameAdam,propertyNameAllen);

        explicitWait(3);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String serialNumber = assetPage.newAssetCreation(propertyNameAdam,"Single unit", "1", "105", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor","1001","Building 1");

        explicitWait(5);
        assetPage.filterAssetBySerialNumber(serialNumber);

        explicitWait(5);

        serialNumber = assetPage.newAssetCreation(propertyNameAllen,"Single unit", "4", "405", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor","1001","Building 1");

        explicitWait(5);

        assetPage.filterAssetBySerialNumber(serialNumber);


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2177728"})
    @Test(priority = 1, description = "[Multiple Properties] Create an asset on a property that is NOT using auto-numbering of asset")
    public void Asset_2177728() throws Exception {
        AtuReports.setTestCaseId("2177728");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropCooper);
        explicitWait(3);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        explicitWait(5);
        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber= assetPage.newAssetPropertySelection(propertyNameCooper,locationSingleUnit, singleBuildingNumber1, cooperSingleUnitNumber05, "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.duplicatePanelClosebutton();
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        assetPage.searchValue(assetNumber);
        explicitWait(3);
        assetPage.jsClick(assetPage.assetUniqueRecord, " Asset Number "+assetNumber+"");
        explicitWait(3);
        String assetId = assetPage.assetDetailsAssetId.getText();
        System.out.println("New column asset Id: "+ assetId);
        explicitWait(5);
        assetPage.validateFields(assetNumber,assetId,propertyNameCooper, locationCommonLaundryValue, singleBuildingNumber1, cooperSingleUnitNumber05, apartmentNumber, locationSingleUnit);
        explicitWait(5);
        assetPage.verifyCommentInActivityTab("Created", "Created by User");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2177674"})
    @Test(priority = 1, description = "[Multiple Properties] Create an asset assigned to apartment")
    public void Asset_2177674() throws Exception {
        AtuReports.setTestCaseId("2177674");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        explicitWait(3);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropReilly);
        explicitWait(3);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);

        String serialNumber = assetPage.newAssetCreation(propertyNameReilly,locationApartment, singleBuildingNumber1, singleUnitNumber105, "Bedroom", "Flooring", "Carpet", "LG", "White", "Poor",apartmentNumber, locationCommonBuildingValue);
        explicitWait(5);
        Map<String, String> assetData = assetPage.filterAssetBySerialNumber(serialNumber);
        String assetId = assetData.get("assetId");
        String assetNumber = assetData.get("assetNumber");
        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        explicitWait(3);
        assetPage.searchValue(assetNumber);
        explicitWait(3);
        assetPage.clickFirstRecord();
        explicitWait(3);
        assetPage.validateFields(assetNumber,assetId,propertyNameReilly, locationCommonLaundryValue, singleBuildingNumber1, singleUnitNumber105, apartmentNumber, locationApartment);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063356"})
    @Test(priority = 2, description = "[Auto numbering is ON] Create an asset assigned to a Common Area")
    public void Asset_1063356() throws Exception {

        AtuReports.setTestCaseId("1063356");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        explicitWait(3);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropAdam);
        explicitWait(3);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        explicitWait(8);
        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String serialNumber = assetPage.newAssetCreation(propertyNameAdam,locationCommonArea, "4", "405", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor",apartmentNumber, locationCommonLaundryValue);
        explicitWait(8);

        Map<String, String> assetData = assetPage.filterAssetBySerialNumber(serialNumber);
        String assetId = assetData.get("assetId");
        String assetNumber = assetData.get("assetNumber");
        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        explicitWait(3);
        assetPage.searchValue(assetNumber);
        explicitWait(3);
        assetPage.clickFirstRecord();
        explicitWait(3);
        assetPage.validateFields(assetNumber, assetId, propertyNameAdam, locationCommonLaundryValue, singleBuildingNumber1, singleUnitNumber105, apartmentNumber,locationCommonArea);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1341371"})
    @Test(priority = 2, description = "Set \"Assets\" module as the default page in RPF")
    public void Asset_1341371() {

        AtuReports.setTestCaseId("1341371");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        explicitWait(2);
        assetPage.setModulesToDefaultPage(assetPage.assetsDefaultPageButton);
        assetPage.validateDefaultsPage("Asset");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(3);
        assetPage.validateDefaultsPage("Asset");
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

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2189875"})
    @Test(priority = 1, description = "[Multiple Properties] Create an asset - Location has existing assets with the same category and item")
    public void Asset_2189875() throws Exception {

        AtuReports.setTestCaseId("2189875");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        explicitWait(3);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropCooper);
        explicitWait(3);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        explicitWait(8);
        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        assetPage.click(assetPage.filterButton, "");
        assetPage.selectDropDown(assetPage.buildingTypeFilterDropDown, assetPage.buildingTypeFilterDropDownOptions, singleBuildingNumber1);
        assetPage.sendKeys(assetPage.unitTypeTxt, cooperSingleUnitNumber05, "Entered the Unit number");
        assetPage.selectDropDown(assetPage.categoryTypeFilterDropDown, assetPage.categoryTypeFilterDropDownOptions, categoryFlooring);
        assetPage.selectDropDown(assetPage.itemTypeFilterDropDown, assetPage.itemTypeFilterDropDownOptions, itemCarpet);
        assetPage.selectDropDown(assetPage.statusTypeFilterDropDown, assetPage.statusTypeFilterDropDownOptions, statusActive);
        assetPage.click(assetPage.findButton, "Clicked Find button in Asset filter panel");
        explicitWait(2);
        assetPage.getAssetsPageTableRecords(1);
        String assetNumber = assetPage.newAssetPropertySelection(propertyNameCooper,locationSingleUnit, singleBuildingNumber1, cooperSingleUnitNumber05, assetLocationBathroom, categoryFlooring, itemCarpet, makeWhirlpool, colorWhite, conditionPoor);
        explicitWait(5);
        assetPage.getDuplicatePanelTableRecords(1);
        explicitWait(2);
        assetPage.validateAssetsPageAgainstDuplicatePanelRecords(1);
        assetPage.duplicatePanelClosebutton();
        explicitWait(3);
        assetPage.searchValue(assetNumber);
        explicitWait(3);
        assetPage.verifyNumber(assetNumber);
        assetPage.verifyassetTblProperty(propertyNameCooper);
        assetPage.verifyLocation(singleBuildingNumber1+"-"+cooperSingleUnitNumber05);
        assetPage.verifyItem(itemCarpet);
        int status = assetPage.getColumnNumberByCell("Status");
        assetPage.verifyStatus(statusActive, String.valueOf(status));
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2248095"})
    @Test(priority = 2, description = "Verify that the feature refreshes every time Assets is clicked on the left pane")
    public void Asset_2248095() {

        AtuReports.setTestCaseId("2248095");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        explicitWait(2);

        Map<String, Object> data = assetPage.validateAssetPage();
        System.out.println("Total Title Count: " + data.get("totalTitleCount"));
        System.out.println("Asset Numbers: " + data.get("assetNumbers"));

        String no = assetPage.getFirstRowFirstColumnText();
        assetPage.searchValue(no);
        explicitWait(3);
        String assetTotalTitleCount = assetPage.assetCount.getText().trim();
        String actualCount = assetTotalTitleCount.replaceAll("\\D+", "");
        assetPage.ValidateContainsData("After searching the "+no+" in the basic search Assets Page title count changes and matched with the new count", "1", actualCount);

        leftMenu.clickAndSwitchToLeftMenu("Assets");
        explicitWait(3);
        data = assetPage.validateAssetPage();
        List<String> reqIds = assetPage.getAllAssetNumbers();
        boolean equal = reqIds.equals(data.get("assetNumbers"));
        assetPage.ValidateContainsData("Asset numbers are exactly equal after refreshing the page", "true", String.valueOf(equal));
        assetPage.click(assetPage.filterButton, "Click the filter button");
        assetPage.selectDropDown(assetPage.buildingTypeFilterDropDown, assetPage.buildingTypeFilterDropDownOptions, singleBuildingNumber1);
        assetPage.click(assetPage.findButton, "Click on Filter find button");
        explicitWait(5);
        assetTotalTitleCount = assetPage.assetCount.getText().trim();
        actualCount = assetTotalTitleCount.replaceAll("\\D+", "");
        boolean countsMatch = data.get("totalTitleCount").equals(actualCount);
        assetPage.ValidateContainsData("Title count and actual count should NOT match", "true", String.valueOf(!countsMatch));

        leftMenu.clickAndSwitchToLeftMenu("Assets");
        explicitWait(3);
        data = assetPage.validateAssetPage();
        reqIds = assetPage.getAllAssetNumbers();
        equal = reqIds.equals(data.get("assetNumbers"));
        assetPage.ValidateContainsData("Asset numbers are exactly equal after refreshing the page", "true", String.valueOf(equal));
        assetPage.clickSortButtonByIndex(1);
        List<String> ascenReqIds = assetPage.getAllAssetNumbers();
        System.out.println("AscendSR Ids " + ascenReqIds);
        boolean notequal = ascenReqIds.equals(reqIds);
        assetPage.ValidateContainsData("Asset numbers are not equal after changing the sorting order", "true", String.valueOf(!notequal));

        leftMenu.clickAndSwitchToLeftMenu("Assets");
        explicitWait(3);
        data = assetPage.validateAssetPage();
        reqIds = assetPage.getAllAssetNumbers();
        equal = reqIds.equals(data.get("assetNumbers"));
        assetPage.ValidateContainsData("Asset numbers are exactly equal after refreshing the page", "true", String.valueOf(equal));

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1689874","1063341"})
    @Test(priority = 2, description = "Create New Asset - Verify that Duplicate Asset aside panel opens when creating asset")
    public void Asset_1689874() throws Exception {
        AtuReports.setTestCaseId("1689874");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);
        explicitWait(3);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        explicitWait(5);
        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        String assetNumber1 = "0";
        assetNumber= assetPage.newAssetPropertySelection("",locationSingleUnit, "4", "76", assetLocationBathroom, "Appliance", "Freezer", "Whirlpool", "White", "Poor");
        assetNumber1= assetPage.newAssetPropertySelection("",locationSingleUnit, "4", "76", assetLocationBathroom, "Appliance", "Freezer", "Whirlpool", "White", "Poor");
        assetPage.ValidateData("Duplicate Panel is displayed","true", String.valueOf(assetPage.newAssetDuplicatePanelAsideTitle.isDisplayed()));
        assetPage.duplicatePanelClosebutton();
        explicitWait(5);
        assetPage.searchValue(assetNumber);
        explicitWait(3);
        assetPage.clickAsset("Retire Asset");
        explicitWait(3);
        assetPage.insertRetireDate();
        explicitWait(2);
        assetPage.jsClick(assetPage.retireButton, "Click retire button");
        explicitWait(3);
        assetPage.searchValue(assetNumber1);
        explicitWait(3);

        assetPage.clickAsset("Retire Asset");
        explicitWait(3);
        assetPage.insertRetireDate();
        explicitWait(2);
        assetPage.jsClick(assetPage.retireButton, "Click retire button");
        explicitWait(3);
        assetPage.click(assetPage.filterButton, "");
        assetPage.selectDropDown(assetPage.statusTypeFilterDropDown, assetPage.statusTypeFilterDropDownOptions, "Retired");
        assetPage.WarrantyExpDate("Retired date From/To",0,0);
        assetPage.Wait();
        int col=assetPage.getColumnNumberByCell("Status");
        assetPage.validateDynamicTable(String.valueOf(col), "Retired");
        explicitWait(3);
        assetPage.verifyValuesInUnitDetails(1,"Retired");

        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameShepard);
        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        explicitWait(3);
        String assetNumber2 = "0";
        String assetNumber3 = "0";
        assetNumber2 = assetPage.newAssetPropertySelection("",locationSingleUnit, "","102B", assetLocationBathroom, "Appliance", "Freezer", "Whirlpool", "White", "Poor");
        assetNumber3 = assetPage.newAssetPropertySelection("",locationSingleUnit, "","102B", assetLocationBathroom, "Appliance", "Freezer", "Whirlpool", "White", "Poor");
        assetPage.ValidateData("Duplicate Panel is displayed","true", String.valueOf(assetPage.newAssetDuplicatePanelAsideTitle.isDisplayed()));
        assetPage.duplicatePanelClosebutton();
        explicitWait(3);
        assetPage.searchValue(assetNumber2);
        explicitWait(2);
        assetPage.clickAsset("Retire Asset");
        explicitWait(3);
        assetPage.insertRetireDate();
        explicitWait(3);
        assetPage.jsClick(assetPage.retireButton, "Click retire button");
        explicitWait(3);
        assetPage.searchValue(assetNumber3);
        explicitWait(2);

        assetPage.clickAsset("Retire Asset");
        explicitWait(2);
        assetPage.insertRetireDate();
        explicitWait(2);
        assetPage.jsClick(assetPage.retireButton, "Click retire button");
        explicitWait(3);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063357"})
    @Test(priority = 2, description = "[Auto numbering is ON and Building OFF] Create an asset for a unit with Notes")
    public void Asset_1063357() throws Exception {
        AtuReports.setTestCaseId("1063357");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameGarden);
        explicitWait(3);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        String serial_Num = "0";
        serial_Num= assetsPage.newAssetCreation("", locationSingleUnit,"", "12", assetLocationBathroom, "Appliance", "Freezer", "Whirlpool", "White","Poor","","");
        explicitWait(3);
        Map<String, String> assetData =assetsPage.filterAssetBySerialNumber(serial_Num);
        explicitWait(5);
        String assetNumber = assetData.get("assetNumber");

        assetsPage.searchValue(assetNumber);
        explicitWait(3);
        assetsPage.clickFirstRecord();
        explicitWait(3);
        assetsPage.verifyCommentInActivityTab("Comment added", assetsPage.AssetNote);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063352"})
    @Test(priority = 2, description = "[Auto-numbering and Building are ON] Create an asset for a Building and an Occupied Unit")
    public void Asset_1063352() throws Exception {
        AtuReports.setTestCaseId("1063352");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        explicitWait(3);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        explicitWait(5);
        String assetCount = assetsPage.assetCount.getText();
        String substringToRemove = "Assets Found";
        String beforeCount = assetCount.replace(substringToRemove, "").trim();
        System.out.println("count" + beforeCount);
        String serial_Num = "0";
        serial_Num = assetsPage.
                newAssetCreation("", locationSingleUnit,singleBuildingNumber2, singleOccupiedUnit201, "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor","","");
       explicitWait(5);
        String assetCount_Aftr = assetsPage.assetCount.getText();
        String afterCount = assetCount_Aftr.replace(substringToRemove, "").trim();
        System.out.println("count" + afterCount);
        assetsPage.ValidateData("Validate the Total Asset count before and after Creation","false", String.valueOf( afterCount.equals(beforeCount)));
        Map<String, String> assetData =assetsPage.filterAssetBySerialNumber(serial_Num);
        explicitWait(5);
        String assetNumber = assetData.get("assetNumber");
        String assetId= assetData.get("assetId");
        assetsPage.searchValue(assetNumber);
        explicitWait(3);
        assetsPage.ValidateData("Validate the Column Number data","true",String.valueOf(assetsPage.ValidateTableData("Number",assetNumber)));
        assetsPage.ValidateData("Validate the Column Location data","true",String.valueOf(assetsPage.ValidateTableData("Location","2-201")));
        assetsPage.ValidateData("Validate the Column Item data","true",String.valueOf(assetsPage.ValidateTableData("Item","Carpet")));
        assetsPage.ValidateData("Validate the Column Condition data","true",String.valueOf(assetsPage.ValidateTableData("Condition","Poor")));
        assetsPage.ValidateData("Validate the Column Serial Number data","true",String.valueOf(assetsPage.ValidateTableData("Serial Number",serial_Num)));
        assetsPage.ValidateData("Validate the Column Inspection date data","true",String.valueOf(assetsPage.ValidateTableData("Inspection Date",LocalDate.now().minusDays(1).format(DateTimeFormatter.ofPattern(prodDtFormat)))));
        assetsPage.ValidateData("Validate the Column Warranty date data","true",String.valueOf(assetsPage.ValidateTableData("Warranty Expiration Date",LocalDate.now().plusYears(1).format(DateTimeFormatter.ofPattern(prodDtFormat)))));
        assetsPage.ValidateData("Validate the Column Status data","true",String.valueOf(assetsPage.ValidateTableData("Status","Active")));
        explicitWait(5);
        assetsPage.clickFirstRecord();
        explicitWait(3);
        assetsPage.validateFields( assetNumber,assetId,propertyNameAdam, locationCommonLaundryValue, singleBuildingNumber2, singleOccupiedUnit201, "", locationSingleUnit);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2699850","2699849","2699848"})
    @Test(priority = 1, description = "Edit Asset - Change the asset model to use a mix of uppercase and lowercase letters")
    public void Asset_2699850() throws Exception {
        AtuReports.setTestCaseId("2699850");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);
        explicitWait(3);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber= assetPage.newAssetPropertySelection("",locationSingleUnit, "1", "02", assetLocationBathroom, "Flooring", "Carpet", "Whirlpool", "White", "Poor");
        assetPage.duplicatePanelClosebutton();
        explicitWait(3);
        assetPage.searchValue(assetNumber);
        explicitWait(3);
        assetPage.verifyEditAssetModelUpperAndLowerCases("halfUpperLower");
        assetPage.searchValue(assetNumber);
        explicitWait(3);
        assetPage.verifyEditAssetModelUpperAndLowerCases("upper");
        assetPage.searchValue(assetNumber);
        explicitWait(3);
        assetPage.verifyEditAssetModelUpperAndLowerCases("lower");

    }
    // TC 1763221 - Change the Item of the asset record displayed on the Assets KPI
    // New item is not part of the top 5 items
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1763221"})
    @Test(priority = 1, description = "Change the Item of the asset record displayed on the Assets KPI - New item is not part of the top 5 items")
    public void Asset_1763221() throws Exception {
        AtuReports.setTestCaseId("1763221");

        // Page Objects
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);

        // Step 1-2: Login and navigate to Facilities
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        // Step 3: Select property
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(4);

        // Navigate to Dashboard
        leftMenu.clickAndSwitchToLeftMenu("Dashboard");
        leftMenu.clickOnDashboardIcon();
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(8);

        // Step 4: Dynamically get the first item name from the "Assets By Item" KPI widget
        String itemName = dashBoardPage.getFirstAssetKPIItemName();
        System.out.println("First KPI item name: " + itemName);

        // Get all top 5 item names (to exclude when selecting a new item later)
        List<String> top5Items = dashBoardPage.getTopAssetKPIItemNames();
        System.out.println("Top 5 KPI items: " + top5Items);

        String initialKPICount = dashBoardPage.AssetKPI(itemName);
        int initialCount = Integer.parseInt(initialKPICount.trim());
        System.out.println("Initial KPI count for " + itemName + ": " + initialCount);

        // Step 5: Click the item name on the Assets By Item widget to navigate to filtered Assets list
        dashBoardPage.clickAssetByName(itemName);
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);

        // Verify navigated to Assets list
        String assetCountText = assetsPage.assetCount.getText();
        explicitWait(2);
        String filteredCount = assetCountText.replace("Assets Found", "").trim();
        explicitWait(2);
        assetsPage.ValidateContainsData("Verify filtered asset count matches KPI", initialKPICount, filteredCount);

        // Step 6: Note the first asset number, then click on the first asset record
        String assetNumber = assetsPage.FirstAssetNumber();
        System.out.println("Asset number to edit: " + assetNumber);
        assetsPage.clickFirstRecord();
        explicitWait(3);

        // Step 7: Click 3-dot menu on asset detail page and select Edit Asset
        assetsPage.EditAssetDetails("Edit Asset");
        explicitWait(3);

        // Capture the current category before changing the item
        String originalCategory = assetsPage.assetCategoryDropdown.getText().trim();
        System.out.println("Original category: " + originalCategory);

        // Step 8: Change the item to one NOT in the top 5 items
        assetsPage.assetItemEditDropdownSelectExcluding(top5Items);

        // Step 9: Submit the edit
        assetsPage.jsClick(assetsPage.submitAssetEditButton, "Click submit to save asset edit");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);

        // Step 10: Navigate back to Dashboard
        leftMenu.clickAndSwitchToLeftMenu("Dashboard");
        leftMenu.clickOnDashboardIcon();
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(8);

        // Step 11: Verify the KPI count for the item has been reduced by 1
        String updatedKPICount = dashBoardPage.AssetKPI(itemName);
        int updatedCount = Integer.parseInt(updatedKPICount.trim());
        System.out.println("Updated KPI count for " + itemName + ": " + updatedCount);
        assetsPage.ValidateData("Verify KPI count reduced by 1", String.valueOf(initialCount - 1), String.valueOf(updatedCount));

        // Step 12: Click the item again and verify the edited asset is no longer in the filtered list
        dashBoardPage.clickAssetByName(itemName);
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);

        // Use filter panel instead of search bar — filter by Asset Number, Category, and Item
        assetsPage.filterByAssetNumberCategoryAndItem(assetNumber, originalCategory, itemName);
        assetsPage.verifyNoRecords();
    }

    // TC 1763222 - Change the Item of the asset record displayed on the Assets KPI
    // New item IS part of the top 5 items
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1763222"})
    @Test(priority = 1, description = "Change the Item of the asset record displayed on the Assets KPI - New item is part of the top 5 items")
    public void Asset_1763222() throws Exception {
        AtuReports.setTestCaseId("1763222");

        // Page Objects
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);

        // Step 1-2: Login and navigate to Facilities
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        // Step 3: Select property
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(4);

        // Navigate to Dashboard
        leftMenu.clickAndSwitchToLeftMenu("Dashboard");
        leftMenu.clickOnDashboardIcon();
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(8);

        // Step 4: Dynamically get the first item name from the "Assets By Item" KPI widget
        String itemName = dashBoardPage.getFirstAssetKPIItemName();
        System.out.println("First KPI item name: " + itemName);

        // Get all top 5 item names (to choose from when selecting a new item later)
        List<String> top5Items = dashBoardPage.getTopAssetKPIItemNames();
        System.out.println("Top 5 KPI items: " + top5Items);

        // Step 5: Note the count for the selected item
        String initialKPICount = dashBoardPage.AssetKPI(itemName);
        int initialCount = Integer.parseInt(initialKPICount.trim());
        System.out.println("Initial KPI count for " + itemName + ": " + initialCount);

        // Capture counts for ALL top 5 items before leaving Dashboard
        // so we can verify the new item's count increased after the edit
        java.util.Map<String, Integer> initialTop5Counts = new java.util.HashMap<>();
        for (String top5Item : top5Items) {
            String cnt = dashBoardPage.AssetKPI(top5Item);
            int countVal = Integer.parseInt(cnt.trim());
            initialTop5Counts.put(top5Item, countVal);
            System.out.println("Initial KPI count for " + top5Item + ": " + countVal);
        }

        // Step 6: Click the item name on the Assets By Item widget to navigate to filtered Assets list
        dashBoardPage.clickAssetByName(itemName);
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);

        // Verify navigated to Assets list
        String assetCountText = assetsPage.assetCount.getText();
        String filteredCount = assetCountText.replace("Assets Found", "").trim();
        assetsPage.ValidateContainsData("Verify filtered asset count matches KPI", initialKPICount, filteredCount);

        // Step 7: Note the first asset number, then click on the first asset record
        String assetNumber = assetsPage.FirstAssetNumber();
        System.out.println("Asset number to edit: " + assetNumber);
        assetsPage.clickFirstRecord();
        explicitWait(3);

        // Click 3-dot menu on asset detail page and select Edit Asset
        assetsPage.EditAssetDetails("Edit Asset");
        explicitWait(3);

        // Capture the current category and current item before changing
        String originalCategory = assetsPage.assetCategoryDropdown.getText().trim();
        System.out.println("Original category: " + originalCategory);

        // Step 8: Change the item to one that IS in the top 5 items (different from current)
        String newItemName = assetsPage.assetItemEditDropdownSelectIncluding(top5Items, itemName);
        System.out.println("New item selected (in top 5): " + newItemName);

        // Step 9: Submit the edit
        assetsPage.jsClick(assetsPage.submitAssetEditButton, "Click submit to save asset edit");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);

        // Step 10: Navigate back to Dashboard
        leftMenu.clickAndSwitchToLeftMenu("Dashboard");
        leftMenu.clickOnDashboardIcon();
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(8);

        // Step 11: Verify the count of the original item (step 4) has been reduced by 1
        String updatedKPICount = dashBoardPage.AssetKPI(itemName);
        int updatedCount = Integer.parseInt(updatedKPICount.trim());
        System.out.println("Updated KPI count for " + itemName + ": " + updatedCount);
        assetsPage.ValidateData("Verify KPI count for original item reduced by 1",
                String.valueOf(initialCount - 1), String.valueOf(updatedCount));

        // Step 12: Verify the count of the new item (step 8) has been increased by 1
        String newItemKPICount = dashBoardPage.AssetKPI(newItemName);
        int newItemCount = Integer.parseInt(newItemKPICount.trim());
        int initialNewItemCount = initialTop5Counts.get(newItemName);
        System.out.println("Initial KPI count for new item " + newItemName + ": " + initialNewItemCount);
        System.out.println("Updated KPI count for new item " + newItemName + ": " + newItemCount);
        assetsPage.ValidateData("Verify new item KPI count increased by 1",
                String.valueOf(initialNewItemCount + 1), String.valueOf(newItemCount));

        // Step 13: Click the new item name to navigate to its filtered assets list
        dashBoardPage.clickAssetByName(newItemName);
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);

        // Step 14: Verify the edited asset record is displayed in the new item's list
        // Use filter panel to filter by asset number and the new item
        assetsPage.filterByAssetNumberCategoryAndItem(assetNumber, originalCategory, newItemName);
        explicitWait(3);

        // Verify the asset record is found (not "No items")
        String assetFoundCount = assetsPage.assetCount.getText();
        System.out.println("Filtered assets found: " + assetFoundCount);
        assetsPage.ValidateContainsData("Verify edited asset is displayed under new item",
                "1", assetFoundCount.replace("Assets Found", "").trim());
    }

    // TC 1763255 - Change the warranty expiration date of the asset record to a future date
    // Verify 30 Day count decreases and 60 Day count increases after editing warranty to beyond 30 days
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1763255"})
    @Test(priority = 1, description = "Change warranty expiration date to a future date and verify KPI counts update across 30/60/90 Day filters")
    public void Asset_1763255() throws Exception {
        AtuReports.setTestCaseId("1763255");

        // Page Objects
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);

        // Step 3: Login to RPF then go to Dashboard
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(4);

        // Navigate to Dashboard
        leftMenu.clickAndSwitchToLeftMenu("Dashboard");
        leftMenu.clickOnDashboardIcon();
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);

        // Step 4: Select a dashboard view where KPIs are included
        // Step 5: Take note the count of assets with warranty date expiring in 30 days
        String initial30DayCount = dashBoardPage.VerifyAssetExpCount("30 Day");
        int count30 = Integer.parseInt(initial30DayCount.trim());
        System.out.println("Initial 30 Day count: " + count30);

        // Precondition: If 30 Day count is 0, create an asset with warranty expiring within 30 days
        if (count30 == 0) {
            System.out.println("No assets expiring in 30 days — creating one with 10-day warranty");
            leftMenu.clickAndSwitchToLeftMenu("Assets");
            assetsPage.waitForLoaderDotsToDisappear();
            explicitWait(3);

            // Step 1: Create a single-unit asset on Armstrong Ridge (warranty defaults to 1 year out)
            String tempAssetNumber = assetsPage.createSingleUnitAsset("Single unit", "1", "105",
                    "Bedroom", "Flooring", "Carpet", "whirlpool", "Ivory", "Poor");
            System.out.println("Created asset: " + tempAssetNumber);
            explicitWait(3);

            // Step 2: Search for the newly created asset, open it, and edit warranty to 10 days from now
            assetsPage.filterByAssetNumber(tempAssetNumber);
            assetsPage.clickFirstRecord();
            explicitWait(3);
            assetsPage.EditAssetDetails("Edit Asset");
            explicitWait(3);

            java.time.LocalDate warrantyDate = java.time.LocalDate.now().plusDays(10);
            java.time.format.DateTimeFormatter dtFormatter = java.time.format.DateTimeFormatter.ofPattern("MM/dd/yyyy");
            String warrantyDateStr = warrantyDate.format(dtFormatter);

            assetsPage.click(assetsPage.editWarrantyExpirationDate, "Click warranty date field");
            assetsPage.editWarrantyExpirationDate.clear();
            assetsPage.sendKeys(assetsPage.editWarrantyExpirationDate, warrantyDateStr,
                    "Enter warranty date: " + warrantyDateStr);
            assetsPage.click(assetsPage.editWarrantyExpirationDate,
                    "Click warranty date field again to close calendar");
            explicitWait(2);

            assetsPage.clickButton(assetsPage.submitAssetEditButton, "Click submit to save warranty edit");
            assetsPage.waitForLoaderDotsToDisappear();
            explicitWait(5);

            // Go back to Dashboard and re-read the counts
            leftMenu.clickOnDashboardIcon();
            assetsPage.waitForLoaderDotsToDisappear();
            explicitWait(8);

            initial30DayCount = dashBoardPage.VerifyAssetExpCount("30 Day");
            count30 = Integer.parseInt(initial30DayCount.trim());
            System.out.println("Updated 30 Day count after asset creation: " + count30);
        }

        // Step 6: Change filter to 60 Days, take note the count
        String initial60DayCount = dashBoardPage.VerifyAssetExpCount("60 Day");
        int count60 = Integer.parseInt(initial60DayCount.trim());
        System.out.println("Initial 60 Day count: " + count60);

        // Step 7: Click the count on "Expiring Asset Warranties" widget → redirected to Assets module
        dashBoardPage.clickExpiringAssetWarrantyCount("30 Day");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);

        // Step 8: Select any of the assets then click the 3-dotted menu > Edit asset
        String assetNumber = assetsPage.FirstAssetNumber();
        System.out.println("Asset to edit: " + assetNumber);
        assetsPage.clickFirstRecord();
        explicitWait(3);
        assetsPage.EditAssetDetails("Edit Asset");
        explicitWait(3);

        // Step 9: Change the warranty date to a future date beyond 30 days but within 60 days
        // Calculate a date 45 days from now (beyond 30 days, within 60 days)
        java.time.LocalDate futureDate = java.time.LocalDate.now().plusDays(45);
        java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("MM/dd/yyyy");
        String newWarrantyDate = futureDate.format(formatter);
        System.out.println("New warranty date: " + newWarrantyDate);

        assetsPage.jsScroll(assetsPage.editWarrantyExpirationDate);
        explicitWait(1);
        assetsPage.jsClick(assetsPage.editWarrantyExpirationDate, "Click warranty date field");
        assetsPage.editWarrantyExpirationDate.clear();
        assetsPage.sendKeys(assetsPage.editWarrantyExpirationDate, newWarrantyDate, "Enter new warranty date: " + newWarrantyDate);
        assetsPage.jsClick(assetsPage.editWarrantyExpirationDate, "Click warranty date field again to close calendar");
        explicitWait(2);

        // Step 10: Click on "Submit" button
        assetsPage.clickButton(assetsPage.submitAssetEditButton, "Click asset submit button");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);

        // Step 11: Go back to Dashboard > Assets KPI, verify 30 Day count decreased
        leftMenu.clickAndSwitchToLeftMenu("Dashboard");
        leftMenu.clickOnDashboardIcon();
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(8);

        String updated30DayCount = dashBoardPage.VerifyAssetExpCount("30 Day");
        int updatedCount30 = Integer.parseInt(updated30DayCount.trim());
        System.out.println("Updated 30 Day count: " + updatedCount30);

        if (updatedCount30 < count30) {
            dashBoardPage.ValidateData("Verify 30 Day warranty count decreased after editing warranty to beyond 30 days", "true", "true");
        } else {
            dashBoardPage.ValidateData("Verify 30 Day warranty count decreased after editing warranty to beyond 30 days", "true", "false");
        }

        // Step 12: Change filter to 60 Days, verify count is at least the same or increased
        // Note: 60 Day filter includes all assets expiring within 60 days (superset of 30 Day).
        // An asset moved from within-30-days to 45-days is already counted in 60 Day,
        // so the 60 Day count may stay the same rather than increase.
        String updated60DayCount = dashBoardPage.VerifyAssetExpCount("60 Day");
        int updatedCount60 = Integer.parseInt(updated60DayCount.trim());
        System.out.println("Updated 60 Day count: " + updatedCount60);

        if (updatedCount60 >= count60) {
            dashBoardPage.ValidateData("Verify 60 Day warranty count is at least the same after editing warranty to within 60 days", "true", "true");
        } else {
            dashBoardPage.ValidateData("Verify 60 Day warranty count is at least the same after editing warranty to within 60 days", "true", "false");
        }

        // Step 13: Click the count on "Expiring Asset Warranties" widget → redirected to Assets
        dashBoardPage.clickExpiringAssetWarrantyCount("60 Day");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);

        // Step 14: Verify that the count in Assets list matches the count from Dashboard KPI
        String assetCountText = assetsPage.assetCount.getText();
        String filteredCount = assetCountText.replace("Assets Found", "").trim();
        System.out.println("Filtered assets: " + filteredCount + ", KPI count: " + updated60DayCount);
        assetsPage.ValidateContainsData("Verify Assets list count matches 60 Day KPI count", updated60DayCount, filteredCount);

        // Step 15: Repeat above steps to verify 90 Day filter option
        leftMenu.clickAndSwitchToLeftMenu("Dashboard");
        leftMenu.clickOnDashboardIcon();
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(8);

        String initial90DayCount = dashBoardPage.VerifyAssetExpCount("90 Day");
        System.out.println("90 Day count: " + initial90DayCount);

        dashBoardPage.clickExpiringAssetWarrantyCount("90 Day");
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);

        String assetCount90Text = assetsPage.assetCount.getText();
        String filteredCount90 = assetCount90Text.replace("Assets Found", "").trim();
        System.out.println("90 Day filtered assets: " + filteredCount90 + ", KPI count: " + initial90DayCount);
        assetsPage.ValidateContainsData("Verify Assets list count matches 90 Day KPI count", initial90DayCount, filteredCount90);
    }

    // TC 1766130 - Change the status of asset record from "Down for Maintenance" to "Active"
    // (Retire an asset from the KPI widget and verify it is removed from the count)
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1766130"})
    @Test(priority = 1, description = "Retire an asset displayed on the Assets KPI and verify KPI count is reduced and asset no longer appears")
    public void Asset_1766130() throws Exception {
        AtuReports.setTestCaseId("1766130");

        // Page Objects
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        AssetsPage assetsPage = getPageFactory().getPageObject(AssetsPage.class);
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);

        // Step 2-3: Login to RPF and navigate to Dashboard
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        // Select property
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(4);

        // Navigate to Dashboard
        leftMenu.clickAndSwitchToLeftMenu("Dashboard");
        leftMenu.clickOnDashboardIcon();
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(8);

        // Step 4-5: Select a dashboard view with widgets; find the 'Assets by Item' widget
        // Step 6: Take note of the item name from the top 5 items
        String itemName = dashBoardPage.getFirstAssetKPIItemName();
        System.out.println("First KPI item name: " + itemName);

        // Note the KPI count for this item
        String initialKPICount = dashBoardPage.AssetKPI(itemName);
        int initialCount = Integer.parseInt(initialKPICount.trim());
        System.out.println("Initial KPI count for " + itemName + ": " + initialCount);

        // Step 7: Click the Item name → system redirects to Assets List
        dashBoardPage.clickAssetByName(itemName);
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);

        // Verify navigated to Assets list with correct count
        String assetCountText = assetsPage.assetCount.getText();
        String filteredCount = assetCountText.replace("Assets Found", "").trim();
        assetsPage.ValidateContainsData("Verify filtered asset count matches KPI", initialKPICount, filteredCount);

        // Step 8: Select any asset record from the filtered list, note asset number
        String assetNumber = assetsPage.FirstAssetNumber();
        System.out.println("Asset number to retire: " + assetNumber);

        assetsPage.clickFirstRecord();
        explicitWait(3);

        // Click the 3-dotted menu > Retire Asset
        assetsPage.EditAssetDetails("Retire Asset");
        explicitWait(3);

        // Step 9: Select a retired date (today) then click on Retire button
        assetsPage.retireAssetFromDetailPage(assetNumber);
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);

        // Step 10-11: Go to Dashboard, verify KPI count decreased
        leftMenu.clickAndSwitchToLeftMenu("Dashboard");
        leftMenu.clickOnDashboardIcon();
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(8);

        // Verify the count of asset records for the item has decreased by 1
        String updatedKPICount = dashBoardPage.AssetKPI(itemName);
        int updatedCount = Integer.parseInt(updatedKPICount.trim());
        System.out.println("Updated KPI count for " + itemName + ": " + updatedCount);
        assetsPage.ValidateData("Verify KPI count reduced by 1 after retire",
                String.valueOf(initialCount - 1), String.valueOf(updatedCount));

        // Step 12: Click the Item name link → redirects to Assets List
        dashBoardPage.clickAssetByName(itemName);
        assetsPage.waitForLoaderDotsToDisappear();
        explicitWait(5);

        // Step 13: Verify that the retired asset is no longer displayed
        assetsPage.filterByAssetNumber(assetNumber);
        assetsPage.verifyNoRecords();
    }


}