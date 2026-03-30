package com.rp.facilities.scripts;

import com.rp.automation.framework.annotations.AzureTestCaseId;
import com.rp.automation.framework.reports.AtuReports;
import com.rp.facilities.base.BasePage;
import com.rp.facilities.base.BaseTest;
import com.rp.facilities.pages.*;
import org.testng.annotations.Test;

import java.awt.*;
import java.text.ParseException;
import java.util.List;
import java.util.Map;

import static com.rp.automation.framework.webdriver.Page.explicitWait;

public class InventoryTests  extends BaseTest {

    public String invLoacDAN = "DAN";

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"896720"})
    @Test(priority = 1, description = "Inventory - Search inventory by name")
    public void Inv_896720() throws InterruptedException {
        AtuReports.setTestCaseId("896720");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        inventoryPage.selectBasicSearchType("Name");
        String name=inventoryPage.VerifyField(1,2);
        inventoryPage.searchText(name);
        inventoryPage.validateDynamicTable("2", name);


    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"896722"})
    @Test(priority = 1, description = "Inventory - Search inventory by NSN")
    public void Inv_896722() throws InterruptedException {
        AtuReports.setTestCaseId("896722");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);

        inventoryPage.selectBasicSearchType("NSN");
        String nsn=inventoryPage.VerifyField(1,1);
        inventoryPage.searchText(nsn);
        inventoryPage.validateDynamicTable("1", nsn);

        inventoryPage.selectBasicSearchType("Name");
        String name=inventoryPage.VerifyField(1,2);
        inventoryPage.searchText(name);
        inventoryPage.validateDynamicTable("2", name);

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"898727","896720","896722"})
    @Test(priority = 1, description = "Add Inventory - Create a Serialized Inventory Item")
    public void Inv_898727() throws InterruptedException {
        AtuReports.setTestCaseId("898727");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN="00";
        explicitWait(5);

        inventoryPage.selectBasicSearchType("NSN");
        String nsn=inventoryPage.VerifyField(1,1);
        inventoryPage.selectBasicSearchType("NSN");
        inventoryPage.searchText(nsn);
        inventoryPage.validateDynamicTable("1", nsn);


        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN= inventoryPage.addInventory("Whirlpool","White","Square Yard",invLoc,"Flooring","Sub floor","5150.000 - Advertising","N","N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "N");
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"898728","901263"})
    @Test(priority = 1, description = "Add Inventory - Create a Non-Serialized Inventory Item")
    public void Inv_898728() throws InterruptedException {
        AtuReports.setTestCaseId("898728");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN="00";

        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN= inventoryPage.addInventory("Whirlpool","White","Square Yard",invLoc,"Flooring","Sub floor","5150.000 - Advertising","Y","N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.editInventory("Edit");
        inventoryPage.editInventoryData("N");


    }


    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"901263"})
    @Test(priority = 1, description = "Edit Inventory - Edit Inventory Item on List View > 3 dotted > Edit")
    public void Inv_901263() throws InterruptedException {
        AtuReports.setTestCaseId("901263");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN="00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN= inventoryPage.addInventory("whirlpool","white","Square Yard",invLoc,"Flooring","Sub floor","5150.000 - Advertising","Y","N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.editInventory("Edit");
        inventoryPage.editInventoryData("N");
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"904318"})
    @Test(priority = 1, description = "[Serialized Inventory] Receive on hand amount - Serviceable")
    public void Inv_904318() throws InterruptedException {
        AtuReports.setTestCaseId("904318");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN="00";
        String serialNumber="00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN= inventoryPage.addInventory("Whirlpool","White","Square Yard",invLoc,"Flooring","Sub floor","5150.000 - Advertising","Y","N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.editInventory("Quantity On-Hand");
        serialNumber=inventoryPage.quantityOnHand("Y");

        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        assetPage.Wait();
        assetPage.Wait();
        assetPage.Wait();

        assetPage.searchValue(serialNumber);
        assetPage.Wait();
        assetPage.verifyLocation(invLoacDAN);
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"904335"})
    @Test(priority = 1, description = "[Non-Serialized Inventory] Receive on hand amount")
    public void Inv_904335() throws InterruptedException {
        AtuReports.setTestCaseId("904335");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN="00";
        String serialNumber="00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN= inventoryPage.addInventory("Whirlpool","White","Square Yard",invLoc,"Flooring","Sub floor","5150.000 - Advertising","N","N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "N");
        inventoryPage.editInventory("Quantity On-Hand");

        serialNumber=inventoryPage.quantityOnHand("N");

        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        assetPage.searchValue(serialNumber);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        explicitWait(10);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        explicitWait(10);
        inventoryPage.selectBasicSearchType("Serial Number");
        inventoryPage.searchText(serialNumber);
        assetPage.verifyNoItems();
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"907339","1500256"})
    @Test(priority = 1, description = "Add serialized inventory used on Service Request")
    public void Inv_907339() throws InterruptedException {
        AtuReports.setTestCaseId("907339");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN="00";
        String serialNumber="00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN= inventoryPage.addInventory("Whirlpool","White","Square Yard",invLoc,"Flooring","Sub floor","5150.000 - Advertising","Y","N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.sleep();
        inventoryPage.editInventory("Quantity On-Hand");
        serialNumber=inventoryPage.quantityOnHand("Y");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        //serviceRequestsPage.createServiceRequest("1","101A1","Bathroom","Flooring","Sub floor","Floor-other problem","5 - Low",serialNumber);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.addInventory(nSN,serialNumber,"Y");

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"907344"})
    @Test(priority = 1, description = "Add non-serialized inventory used on Make Ready Service Request")
    public void Inv_907344() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("907344");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN="00";
        String serialNumber="00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN= inventoryPage.addInventory("Whirlpool","White","Square Yard",invLoc,"Flooring","Sub floor","5150.000 - Advertising","N","N");
        inventoryPage.verifyToastMessage("Inventory added successfully!");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "N");
        inventoryPage.editInventory("Quantity On-Hand");
        serialNumber=inventoryPage.quantityOnHand("N");

        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");

        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        //serviceRequestsPage.createServiceRequest("1","101A1","Bathroom","Flooring","Sub floor","Floor-other problem","5 - Low",serialNumber);

//        makeReadyBoardPage.clickMakeReadyButton();
//        makeReadyBoardPage.createMakeReady("1","106","Y");
//        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
//        makeReadyBoardPage.searchBasic("1-106");
//        makeReadyBoardPage.ClickTaskOverFlow();
//        makeReadyBoardPage.TaskOverFlowOptions();
//        makeReadyBoardPage.selectAction("Complete Task");
//        makeReadyBoardPage.ClickSubmitTask();
//        makeReadyBoardPage.ClickCompletedTaskOverFlow();
//        makeReadyBoardPage.TaskOverFlowOptionsSingleTask();
//        makeReadyBoardPage.selectAction("View Task Details");
        explicitWait(3);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building,unit,"Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptions();
        makeReadyBoardPage.selectAction("Complete Task");
        makeReadyBoardPage.ClickSubmitTask();
        makeReadyBoardPage.ClickCompletedTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptionsSingleTask();
        makeReadyBoardPage.selectAction("View Task Details");

      /*  makeReadyBoardPage.clickInventory();
        makeReadyBoardPage.addInventory();*/

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.addInventory(nSN,serialNumber,"N");

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063121"})
    @Test(priority = 1, description = "Disable a non-serialized inventory item  ")
    public void Inv_1063121() throws InterruptedException {
        AtuReports.setTestCaseId("1063121");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN="00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN= inventoryPage.addInventory("Whirlpool","White","Square Yard",invLoc,"Flooring","Sub floor","5150.000 - Advertising","N","N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "N");
        inventoryPage.editInventory("Edit");
        inventoryPage.editInventoryData("Y");
        inventoryPage.validateDynamicTable("4", "Inactive");
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063122"})
    @Test(priority = 1, description = "Disable a serialized inventory item")
    public void Inv_1063122() throws InterruptedException {
        AtuReports.setTestCaseId("1063122");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN = "00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN = inventoryPage.addInventory("whirlpool", "white", "Square Yard", invLoc, "Flooring", "Sub floor", "5150.000 - Advertising", "Y","N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.editInventory("Edit");
        inventoryPage.editInventoryData("Y");
        inventoryPage.validateDynamicTable("4", "Inactive");

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063125"})
    @Test(priority = 1, description = "Add inventory items - All fields are populated")
    public void Inv_1063125() throws InterruptedException {
        AtuReports.setTestCaseId("1063125");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN = "00";
        String nSN1 = "00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN = inventoryPage.addInventory("whirlpool", "white", "Square Yard", invLoc, "Flooring", "Sub floor", "5150.000 - Advertising", "Y","Y");
        inventoryPage.SubmitAnother();
        explicitWait(5);
       // inventoryPage.verifyToastMessage("Inventory added successfully!");
        nSN1 = inventoryPage.addInventory("whirlpool", "white", "Square Yard", invLoc, "Flooring", "Sub floor", "5150.000 - Advertising", "Y","N");
        inventoryPage.sleep();
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "N");

        inventoryPage.searchText(nSN1);
       inventoryPage.validateDynamicTable("7", "Y");

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063126","1830802"})
    @Test(priority = 1, description = "Change serialized inventory item to a non-serialized inventory")
    public void Inv_1063126() throws InterruptedException {
        AtuReports.setTestCaseId("1063126");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN="00";
        String serialNumber="00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN= inventoryPage.addInventory("Whirlpool","White","Square Yard",invLoc,"Flooring","Sub floor","5150.000 - Advertising","Y","N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.editInventory("Quantity On-Hand");
        serialNumber=inventoryPage.quantityOnHand("Y");
        inventoryPage.sleep();
        inventoryPage.editInventory("Edit");
        inventoryPage.VerifyInventoryData("N");
        inventoryPage.sleep();
        inventoryPage.CancelButton();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        inventoryPage.sleep();
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        //serviceRequestsPage.createServiceRequest("1","101A1","Bathroom","Flooring","Sub floor","Floor-other problem","5 - Low",serialNumber);
       serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.addInventory(nSN,serialNumber,"Y");

        leftMenu.clickAndSwitchToLeftMenu("Inventory");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.editInventory("Edit");
        inventoryPage.VerifyInventoryData("Y");
        inventoryPage.SubmitButton();
        inventoryPage.validateDynamicTable("7", "N");
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063129"})
    @Test(priority = 1, description = "Move on hand amount to a different location - Non-serialized inventory item")
    public void Inv_1063129() throws InterruptedException {
        AtuReports.setTestCaseId("1063129");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN="00";
        String serialNumber="00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN= inventoryPage.addInventory("Whirlpool","White","Square Yard",invLoc,"Flooring","Sub floor","6310.000 - Office Salaries","N","N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "N");
        inventoryPage.editInventory("Quantity On-Hand");
        inventoryPage.VerifyMoveQuantity(nSN);

    }


    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063138"})
    @Test(priority = 1, description = "Update on hand amount of a NON-serialized inventory item")
    public void Inv_1063138() throws InterruptedException {
        AtuReports.setTestCaseId("1063138");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN="00";
        String serialNumber="00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN= inventoryPage.addInventory("Whirlpool","White","Square Yard",invLoc,"Flooring","Sub floor","6310.000 - Office Salaries","N","N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "N");
        inventoryPage.editInventory("Quantity On-Hand");
        inventoryPage.VerifyMoveQuantity(nSN);
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063139"})
    @Test(priority = 1, description = "Move on hand amount of a NON-serialized inventory item")
    public void Inv_1063139() throws InterruptedException {
        AtuReports.setTestCaseId("1063139");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN="00";
        String serialNumber="00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN= inventoryPage.addInventory("Whirlpool","White","Square Yard",invLoc,"Flooring","Sub floor","6310.000 - Office Salaries","N","N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "N");
        inventoryPage.editInventory("Quantity On-Hand");
        inventoryPage.VerifyMoveQuantity(nSN);

    }


    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063130"})
    @Test(priority = 1, description = "Move on hand amount to a different location - Non-serialized inventory item")
    public void Inv_1063130() throws InterruptedException {
        AtuReports.setTestCaseId("1063130");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN="00";
        String serialNumber="00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN= inventoryPage.addInventory("Whirlpool","White","Square Yard",invLoc,"Flooring","Sub floor","6310.000 - Office Salaries","Y","N");
        inventoryPage.selectBasicSearchType("Name");

        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.sleep();
        inventoryPage.editInventory("Quantity On-Hand");
        inventoryPage.VerifySerializeMoveQuantity("Serviceable");

    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063135"})
    @Test(priority = 1, description = "Update on hand amount of a serialized inventory item to Non-repairable")
    public void Inv_1063135() throws InterruptedException {
        AtuReports.setTestCaseId("1063135");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN="00";
        String serialNumber="00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN= inventoryPage.addInventory("Whirlpool","White","Square Yard",invLoc,"Flooring","Sub floor","6310.000 - Office Salaries","Y","N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.sleep();
        inventoryPage.editInventory("Quantity On-Hand");
        inventoryPage.VerifySerializeMoveQuantity("Non-Repairable");

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063136"})
    @Test(priority = 1, description = "Update on hand amount of a serialized inventory item to Unserviceable")
    public void Inv_1063136() throws InterruptedException {
        AtuReports.setTestCaseId("1063136");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN="00";
        String serialNumber="00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN= inventoryPage.addInventory("Whirlpool","White","Square Yard",invLoc,"Flooring","Sub floor","6310.000 - Office Salaries","Y","N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.sleep();
        inventoryPage.editInventory("Quantity On-Hand");
        inventoryPage.VerifySerializeMoveQuantity("Unserviceable");

    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063137"})
    @Test(priority = 1, description = "Update on hand amount of a serialized inventory item to serviceable")
    public void Inv_1063137() throws InterruptedException {
        AtuReports.setTestCaseId("1063137");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN="00";
        String serialNumber="00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN= inventoryPage.addInventory("Whirlpool","White","Square Yard",invLoc,"Flooring","Sub floor","6310.000 - Office Salaries","Y","N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.sleep();
        inventoryPage.editInventory("Quantity On-Hand");
        inventoryPage.VerifySerializeMoveQuantity("Serviceable");

    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063120"})
    @Test(priority = 1, description = "Add Inventory - Create Inventory Item with Notes")
    public void Inv_1063120() throws InterruptedException {
        AtuReports.setTestCaseId("1063120");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN = "00";
        String serialNumber = "00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN = inventoryPage.addInventory("Whirlpool", "White", "Square Yard", invLoc, "Flooring", "Sub floor", "6310.000 - Office Salaries", "Y", "N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.sleep();
        inventoryPage.editInventory("Edit");
        inventoryPage.editInventoryData("Notes");
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1351989","1063171","1063172","1063173","1063174","1063175","1063177","1063178","1063161","1063162","1063164","1063165","1063166","1063167","1063168","1063169"})
    @Test(priority = 1, description = "Edit an inventory item - Change all the fields")
    public void Inv_1351989() throws InterruptedException {
        AtuReports.setTestCaseId("1351989");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");
        explicitWait(7);
        String nSN = inventoryPage.generateNsnValue();
        inventoryPage.clickOnEditInventory();
        String[] inventoryDetails =inventoryPage.editInventoryItemFields(nSN);
        inventoryPage.selectBasicSearchType("NSN");
        inventoryPage.searchText(nSN);
        explicitWait(2);
        inventoryPage.clickOnEditInventory();
        inventoryPage.validateChangesUpdated(nSN,inventoryDetails);
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063056"})
    @Test(priority = 1, description = "Verify default filter in Inventory Management page")
    public void Inv_1063056() throws InterruptedException {
        AtuReports.setTestCaseId("1063056");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAllen);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        inventoryPage.waitForLoaderDotsToDisappear();
        inventoryPage.selectMaxRowsPerPage();
        inventoryPage.sleep();
       // inventoryPage.validateTable("verify the rows");
        inventoryPage.sortByColumnName("Category", "3");
        inventoryPage.sortByColumnName("Status", "4");
        inventoryPage.sortByColumnName("Low Stock", "5");
        inventoryPage.sortByColumnName("On Hand", "6");
        inventoryPage.sortByColumnName("Serial", "7");

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063179","1063158"})
    @Test(priority = 1, description = "Edit Inventory - Verify that Track Serial Number checkbox is only tickable once inventory item is disabled")
    public void Inv_1063179() throws InterruptedException {
        AtuReports.setTestCaseId("1063179");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN = "00";
        String serialNumber = "00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN = inventoryPage.addInventory("Whirlpool", "White", "Square Yard", invLoc, "Flooring", "Sub floor", "6310.000 - Office Salaries", "Y", "N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);

        inventoryPage.editInventory("Edit");
        inventoryPage.Wait();
        inventoryPage.moveToElement(inventoryPage.serialNumberEditChb);
        inventoryPage.ValidateContainsData("Verify Track Serial Number checkbox is disabled","false",String.valueOf(inventoryPage.serialNumberEditChb.isEnabled()));
        inventoryPage.moveToElement(inventoryPage.editActiveChb);
        explicitWait(3);
        inventoryPage.jsClick(inventoryPage.editActiveChb, "");
        inventoryPage.ValidateContainsData("Verify Track Serial Number checkbox is enabled","true",String.valueOf(inventoryPage.serialNumberEditChb.isEnabled()));
        inventoryPage.jsClick(inventoryPage.editActiveChb, "");
        inventoryPage.click(inventoryPage.submitEditButton,"");
        inventoryPage.verifyToastMessage("Inventory updated successfully!");

        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.sleep();
        inventoryPage.editInventory("Edit");
        inventoryPage.Wait();

        inventoryPage.moveToElement(inventoryPage.editActiveChb);
        inventoryPage.jsClick(inventoryPage.editActiveChb, "");
        inventoryPage.moveToElement(inventoryPage.serialNumberEditChb);
        inventoryPage.jsClick(inventoryPage.serialNumberEditChb,"");
        inventoryPage.click(inventoryPage.submitEditButton,"");
        inventoryPage.verifyToastMessage("Inventory updated successfully!");

        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "N");
        inventoryPage.validateDynamicTable("4", "Inactive");
        inventoryPage.editInventory("Edit");
        inventoryPage.Wait();

        inventoryPage.moveToElement(inventoryPage.editActiveChb);
        inventoryPage.jsClick(inventoryPage.editActiveChb, "");
        inventoryPage.moveToElement(inventoryPage.serialNumberEditChb);
      //  inventoryPage.jsClick(inventoryPage.serialNumberEditChb,"");
        inventoryPage.ValidateContainsData("Verify Track Serial Number checkbox is disabled","false",String.valueOf(inventoryPage.serialNumberEditChb.isEnabled()));

        inventoryPage.click(inventoryPage.submitEditButton,"");
        inventoryPage.verifyToastMessage("Inventory updated successfully!");

        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("4", "Active");
    }


    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063180"})
    @Test(priority = 1, description = "Edit Inventory - Verify that Track Serial Number checkbox is only tickable once inventory item is disabled")
    public void Inv_1063180() throws InterruptedException {
        AtuReports.setTestCaseId("1063180");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN = "00";
        String serialNumber = "00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN = inventoryPage.addInventory("Whirlpool", "White", "Square Yard", invLoc, "Flooring", "Sub floor", "6310.000 - Office Salaries", "Y", "N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);

        inventoryPage.editInventory("Edit");
        inventoryPage.Wait();
        inventoryPage.moveToElement(inventoryPage.editActiveChb);
        explicitWait(3);
        inventoryPage.jsClick(inventoryPage.editActiveChb, "");
        inventoryPage.ValidateContainsData("Verify Track Serial Number checkbox is enabled","true",String.valueOf(inventoryPage.serialNumberEditChb.isEnabled()));
        inventoryPage.jsClick(inventoryPage.editActiveChb, "");
        inventoryPage.click(inventoryPage.submitEditButton,"");
        inventoryPage.verifyToastMessage("Inventory updated successfully!");

        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.validateDynamicTable("4", "Active");
        inventoryPage.sleep();
        inventoryPage.editInventory("Edit");
        inventoryPage.Wait();

        inventoryPage.moveToElement(inventoryPage.editActiveChb);
        inventoryPage.jsClick(inventoryPage.editActiveChb, "");

        inventoryPage.click(inventoryPage.submitEditButton,"");
        inventoryPage.verifyToastMessage("Inventory updated successfully!");

        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("4", "Inactive");
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063204"})
    @Test(priority = 1, description = "Edit Inventory - Verify that all 'Non required' dropdown should have blank/choose option")
    public void Inv_1063204() throws InterruptedException {
        AtuReports.setTestCaseId("1063204");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN = "00";
        String serialNumber = "00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN = inventoryPage.addInventory("Whirlpool", "White", "Square Yard", "WH1", "Flooring", "Sub floor", "6310.000 - Office Salaries", "Y", "N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);

        inventoryPage.editInventory("Edit");
        inventoryPage.Wait();
        inventoryPage.selectDropDown(inventoryPage.makeEditDropDown, inventoryPage.makeEditDropDownOptions, "Choose");
        inventoryPage.selectDropDown(inventoryPage.colorEditDropDown, inventoryPage.colorEditDropDownOptions, "Choose");
        inventoryPage.selectDropDown(inventoryPage.measureEditDropDown, inventoryPage.measureEditDropDownOptions, "Choose");
        inventoryPage.selectDropDown(inventoryPage.gLAccountEditDropDown, inventoryPage.gLAccountEditOptions, "Choose");

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1547094"})
    @Test(priority = 1, description = "Create Asset from Inventory (Asset Inventory)")
    public void Inv_1547094() throws InterruptedException {
        AtuReports.setTestCaseId("1547094");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN = "00";
        String serialNumber = "00";
        inventoryPage.click(inventoryPage.newInventoryButton, "");
        nSN = inventoryPage.addInventory("Whirlpool", "White", "Square Yard", invLoc, "Flooring", "Sub floor", "5150.000 - Advertising", "Y", "N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.sleep();
        inventoryPage.editInventory("Quantity On-Hand");
        serialNumber = inventoryPage.quantityOnHand("Y");
        System.out.println("SN"+serialNumber);

        leftMenu.clickAndSwitchToLeftMenu("Assets");
        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        explicitWait(2);
        assetPage.searchValue(serialNumber);
        assetPage.clickFirstRecord();
        assetPage.Wait();
        assetPage.scrollDown();
        assetPage.verifyCommentInActivityTab("Created","Created by User");
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063212"})
    @Test(priority = 1, description = "[Serialized Inventory] Receive on hand amount - Unserviceable")
    public void Inv_1063212() throws InterruptedException {
        AtuReports.setTestCaseId("1063212");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN="00";
        String serialNumber="00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN= inventoryPage.addInventory("Whirlpool","White","Square Yard",invLoc,"Flooring","Sub floor","6310.000 - Office Salaries","Y","N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.sleep();
        inventoryPage.editInventory("Quantity On-Hand");
        inventoryPage.VerifySerialize("Unserviceable");

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063220"})
    @Test(priority = 1, description = "Add serialized inventory used on Make ready service request")
    public void Inv_1063220() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063220");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        explicitWait(2);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");
        explicitWait(3);


        String nSN="00";
        String serialNumber="00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        nSN= inventoryPage.addInventory("Whirlpool","White","Square Yard",invLoc,"Flooring","Sub floor","5150.000 - Advertising","Y","N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.sleep();
        inventoryPage.editInventory("Quantity On-Hand");
        serialNumber=inventoryPage.quantityOnHand("Y");
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");

        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);

        explicitWait(3);
        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReady(building,unit,"Y");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building+"-"+sUnit);
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptions();
        makeReadyBoardPage.selectAction("Complete Task");
        makeReadyBoardPage.ClickSubmitTask();
        makeReadyBoardPage.ClickCompletedTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptionsSingleTask();
        makeReadyBoardPage.selectAction("View Task Details");

      /*  makeReadyBoardPage.clickInventory();
        makeReadyBoardPage.addInventory();*/

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.addInventory(nSN,serialNumber,"Y");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1341370"})
    @Test(priority = 1, description = "Set Inventory module as the default page in RPF")
    public void Inv_1341370() throws InterruptedException {
        AtuReports.setTestCaseId("1341370");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAllen);
        explicitWait(5);
        leftMenu.verifyDropdownToggle("Inventory");
        explicitWait(5);
        leftMenu.clickOnInventoryIcon();

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);

        inventoryPage.makeInventoryDefaultPage();


        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        explicitWait(5);
        inventoryPage.validateDefaultPage();
        leftMenu.verifyDropdownToggle("Dashboard");
        explicitWait(5);
        leftMenu.clickOnDashboardIcon();
        dashBoardPage.makeDashboardDefaultPage();
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(5);
        dashBoardPage.validateDefaultPage();
    }

    @AzureTestCaseId(productName="SpendAndAccounting", testCaseIds = {"1063113"})
    @Test(priority = 2, description = "Filter Inventory Item by \"Active\"")
    public void Inv_1063113() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063113");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);

        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        String defaultFilter = inventoryPage.invFilterBy.getText().trim();
        BasePage.ValidateData("Verify Filter dropdown default value", "All", defaultFilter);


        inventoryPage.selectDropDown(inventoryPage.invFilterBy, inventoryPage.invFilterByValues, "Active");
        explicitWait(5);
        inventoryPage.selectMaxRowsPerPage();

        inventoryPage.verifyAllStatuses("Active");
    }

    @AzureTestCaseId(productName="SpendAndAccounting", testCaseIds = {"1063114"})
    @Test(priority = 2, description = "Filter Inventory Item by \"Inactive\"")
    public void Inv_1063114() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063114");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);

        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        String defaultFilter = inventoryPage.invFilterBy.getText().trim();
        BasePage.ValidateData("Verify Filter dropdown default value", "All", defaultFilter);

        inventoryPage.selectDropDown(inventoryPage.invFilterBy, inventoryPage.invFilterByValues, "Inactive");
        explicitWait(5);
        inventoryPage.selectMaxRowsPerPage();
        inventoryPage.verifyAllStatuses("Inactive");
    }

    @AzureTestCaseId(productName="SpendAndAccounting", testCaseIds = {"1063115"})
    @Test(priority = 2, description = "Filter Inventory Item by \"Low on Stock\"")
    public void Inv_1063115() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063115");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);

        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        String defaultFilter = inventoryPage.invFilterBy.getText().trim();
        BasePage.ValidateData("Verify Filter dropdown default value", "All", defaultFilter);

        inventoryPage.selectDropDown(inventoryPage.invFilterBy, inventoryPage.invFilterByValues, "Low on Stock");
        explicitWait(5);
        inventoryPage.selectMaxRowsPerPage();

        inventoryPage.verifyLowStockColumn("Yes");
    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063170"})
    @Test(priority = 2, description = "Inventory - Filter Inventory Item by \"All\"")
    public void Inv_1063170() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063170");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");
        String selectedText = inventoryPage.invFilterBy.getText().trim();
        BasePage.ValidateData("Verify Filter dropdown default value", "All", selectedText);
        inventoryPage.selectDropDown(inventoryPage.invFilterBy, inventoryPage.invFilterByValues, "Active");
        explicitWait(5);
        inventoryPage.verifyAllStatuses("Active");
        explicitWait(5);
        inventoryPage.selectDropDown(inventoryPage.invFilterBy, inventoryPage.invFilterByValues, "All");
        inventoryPage.selectMaxRowsPerPage();
        explicitWait(5);
        inventoryPage.verifyAllInventoryItemsDisplayed();

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"898727","896720","896722","898728","901263","904318"})
    @Test(priority = 1, description = "Add Inventory - Create a Serialized Inventory Item")
    public void Inv_Prod_898727() throws InterruptedException {
        AtuReports.setTestCaseId("898727");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();


        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyMRB);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN="00";
        String nSN1="00";
        explicitWait(5);

        inventoryPage.selectBasicSearchType("NSN");
        String nsn=inventoryPage.VerifyField(1,1);
        inventoryPage.selectBasicSearchType("NSN");
        inventoryPage.searchText(nsn);
        inventoryPage.validateDynamicTable("1", nsn);

        inventoryPage.click(inventoryPage.newInventoryButton,"");
        String[] invDataInfo = inventoryPage.addInventory_Prod("Whirlpool","White","Square Yard",invLoc,"Flooring","Sub floor","5150.000 - Advertising","N","N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(invDataInfo[0]);
        inventoryPage.validateDynamicTable("7", "N");
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        String[] invData= inventoryPage.addInventory_Prod("Whirlpool","White","Square Yard",invLoc,"Flooring","Sub floor","5150.000 - Advertising","Y","N");
        System.out.println(invData[0]+invData[1]+invData[2]+invData[3]+invData[4]+invData[5]+invData[6]+invData[7]);
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(invData[0]);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.editInventory("Edit");
        inventoryPage.editInventoryData("N");

        leftMenu.clickAndSwitchToLeftMenu("Inventory");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(invData[0]);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.editInventory("Quantity On-Hand");
        String serialNumber=inventoryPage.quantityOnHand("Y");
        explicitWait(5);

        leftMenu.clickOnAssetIcon();

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        assetPage.Wait();
        assetPage.waitForLoaderDotsToDisappear();
        assetPage.searchValue(serialNumber);
        assetPage.Wait();
         assetPage.verifyLocation(invData[4]);


    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"907344","904335"})
    @Test(priority = 1, description = "Add non-serialized inventory used on Make Ready Service Request")
    public void Inv_Prod_907344() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("907344");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();


        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyMRB);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN="00";
        String serialNumber="00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        String[] invDataInfo = inventoryPage.addInventory_Prod("Whirlpool","White","Square Yard",invLoc,"Flooring","Sub floor","5150.000 - Advertising","N","N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(invDataInfo[0]);
        inventoryPage.validateDynamicTable("7", "N");
        inventoryPage.editInventory("Quantity On-Hand");
        serialNumber=inventoryPage.quantityOnHand("N");
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        explicitWait(10);
        inventoryPage.selectBasicSearchType("Serial Number");
        inventoryPage.searchText(serialNumber);
        assetPage.verifyNoItems();

        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");

        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);

        makeReadyBoardPage.returnUnit("occupiedUnit");
        String[] infoList = makeReadyBoardPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        makeReadyBoardPage.createMakeReadyProd(building, unit, "D");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        makeReadyBoardPage.searchBasic(building + "-" + sUnit);
        makeReadyBoardPage.ClickTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptions();
        makeReadyBoardPage.selectAction("Complete Task");
        makeReadyBoardPage.ClickSubmitTask_Prod();
        makeReadyBoardPage.ClickCompletedTaskOverFlow();
        makeReadyBoardPage.TaskOverFlowOptionsSingleTask();
        makeReadyBoardPage.selectAction("View Task Details");


        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.addInventory_Prod(invDataInfo[0],serialNumber,"N");

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"907339","1500256"})
    @Test(priority = 1, description = "Add serialized inventory used on Service Request")
    public void Inv_Prod_907339() throws InterruptedException {
        AtuReports.setTestCaseId("907339");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyMRB);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN="00";
        String serialNumber="00";
        inventoryPage.click(inventoryPage.newInventoryButton,"");
        String[] invData= inventoryPage.addInventory_Prod("Whirlpool","White","Square Yard",invLoc,"Flooring","Sub floor","5150.000 - Advertising","Y","N");
        System.out.println(invData[0]+invData[1]+invData[2]+invData[3]+invData[4]+invData[5]+invData[6]+invData[7]);
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(invData[0]);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.sleep();
        inventoryPage.editInventory("Quantity On-Hand");
        serialNumber=inventoryPage.quantityOnHand("Y");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.addInventory_Prod(invData[0],serialNumber,"Y");

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"1063219"})
    @Test(priority = 1, description = "Add non-serialized inventory used on  Service Request")
    public void Inv_1063219() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063219");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN = "00";
        String serialNumber = "00";
        inventoryPage.click(inventoryPage.newInventoryButton, "");
        nSN = inventoryPage.addInventory("Whirlpool", "White", "Square Yard", invLoc, "Flooring", "Sub floor", "5150.000 - Advertising", "N", "N");
        inventoryPage.verifyToastMessage("Inventory added successfully!");
        explicitWait(5);
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        explicitWait(10);
        String x=inventoryPage.handAmtTxt.getText().trim();
        int before=Integer.parseInt(x);
        System.out.println("On hand before adding quantity:"+before);
        inventoryPage.validateDynamicTable("7", "N");
        inventoryPage.editInventory("Quantity On-Hand");
        serialNumber = inventoryPage.quantityOnHand("N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        explicitWait(10);
         x=inventoryPage.handAmtTxt.getText().trim();
         before=Integer.parseInt(x);
        System.out.println("On hand before adding quantity1:"+before);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        //serviceRequestsPage.createServiceRequest("1","101A1","Bathroom","Flooring","Sub floor","Floor-other problem","5 - Low",serialNumber);
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.addInventory(nSN,serialNumber,"N");

        leftMenu.clickAndSwitchToLeftMenu("Inventory");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        explicitWait(10);
        String i=inventoryPage.handAmtTxt.getText().trim();
        int after=Integer.parseInt(i);
        System.out.println("On hand after remove quantity:"+after);
        if (before > after) {

            inventoryPage.ValidateData("Verify that on hand amount is decreased", "true", "true");
        } else {
            inventoryPage.ValidateData("Verify that on hand amount is not decreased", "true", "false");

        }

    }

    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"2248081"})
    @Test(priority = 2, description = "Verify that the feature refreshes every time Inventory is clicked on the left pane")
    public void Inv_2248081() {
        AtuReports.setTestCaseId("2248081");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);

        Map<String, Object> data = inventoryPage.validateInventoryPage();
        System.out.println("Total Title Count: " + data.get("totalTitleCount"));
        System.out.println("NSNnumbers " + data.get("NSNnumbers"));

        String no = inventoryPage.getFirstRowFirstColumnText();
        inventoryPage.selectBasicSearchType("NSN");
        inventoryPage.searchText(no);
        explicitWait(3);
        String inventoryTitleCount = inventoryPage.inventoryPageTitleCount.getText().trim();
        String actualCount = inventoryTitleCount.replaceAll("\\D+", "");
        inventoryPage.ValidateContainsData("After searching the "+no+" in the basic search Inventory title count changes and matched with the new count", "1", actualCount);
        explicitWait(3);

        leftMenu.clickOnInventoryIcon();
        explicitWait(3);
        data = inventoryPage.validateInventoryPage();
        List<String> reqIds = inventoryPage.getAllNSNValues();
        boolean equal = reqIds.equals(data.get("NSNnumbers"));
        inventoryPage.ValidateContainsData("Inventory numbers are exactly equal after refreshing the page", "true", String.valueOf(equal));
        inventoryPage.jsScroll(inventoryPage.invFilterBy);
        inventoryPage.selectDropDown(inventoryPage.invFilterBy, inventoryPage.invFilterByValues, "Inactive");
        explicitWait(3);
        inventoryTitleCount = inventoryPage.inventoryPageTitleCount.getText().trim();
        actualCount = inventoryTitleCount.replaceAll("\\D+", "");
        boolean countsMatch = data.get("totalTitleCount").equals(actualCount);
        inventoryPage.ValidateContainsData("Title count and actual count should NOT match", "true", String.valueOf(!countsMatch));

        leftMenu.clickOnInventoryIcon();
        explicitWait(3);
         data = inventoryPage.validateInventoryPage();
        reqIds = inventoryPage.getAllNSNValues();
        equal = reqIds.equals(data.get("NSNnumbers"));
        inventoryPage.ValidateContainsData("Inventory numbers are exactly equal after refreshing the page", "true", String.valueOf(equal));
        inventoryPage.clickSortButtonByIndex(2);
        List<String> descenReqIds = inventoryPage.getAllNSNValues();
        System.out.println("AscendSR Ids " + descenReqIds);
        boolean notequal = descenReqIds.equals(reqIds);
        inventoryPage.ValidateContainsData("Invetory NSN numbers are not equal after changing the sorting order", "true", String.valueOf(!notequal));

        leftMenu.clickOnInventoryIcon();
        explicitWait(3);
        data = inventoryPage.validateInventoryPage();
        reqIds = inventoryPage.getAllNSNValues();
        equal = reqIds.equals(data.get("NSNnumbers"));
        inventoryPage.ValidateContainsData("Inventory numbers are exactly equal after refreshing the page", "true", String.valueOf(equal));
    }
}



