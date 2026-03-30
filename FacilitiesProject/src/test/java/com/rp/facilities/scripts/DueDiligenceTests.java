package com.rp.facilities.scripts;

import com.rp.automation.framework.annotations.AzureTestCaseId;
import com.rp.automation.framework.reports.AtuReports;
import com.rp.automation.framework.util.DBUtil;
import com.rp.facilities.base.BaseTest;
import com.rp.facilities.pages.*;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static com.rp.automation.framework.webdriver.Page.explicitWait;

public class DueDiligenceTests extends BaseTest {

    public String activeTabInspectionList = "Inspection List";
    public String newInspectionUnitIns = "Unit Inspection";
    public String leftMenuDueDiligence = "Due Diligence";
    public String newSiteUSCountry = "United States";
    public String newSiteAddress = "Address 730605";
    public String newSiteCity = "city 730";
    public String newSiteStateAlabama = "Alabama";
    public String newSiteAlabamaZipCode = "73060";
    public String newSiteUnitNumber = "3";
    public String newSiteCommonArea = "5";
    public String newInspectionTypeCommonArea ="Common Area Inspection";
    public String newInsCommonChecklistInside = "Inside";
    public String newInsCommonChecklistOutside = "Outside";
    public String newInsCommonAreaInput = "Clubhouse";
    public String technicianNameArmstrong = "automation rpf - Armstrong Ridge";
    public String techinicianNameSmartABC = "smart abc - Adams Station";
    public String technicianSamWilliams= "Sam Williams";


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1672525"})
    @Test(priority = 1, description = "Verify number of Due Diligence projects that are in progress")
    public void DD_1672525() throws InterruptedException {
        AtuReports.setTestCaseId("1672525");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.verifyDefaultTab();
        String inProgressCount1 = dueDiligencePage.ddInProgressCountInDashboard();
        dueDiligencePage.clickOnActiveTab();
        dueDiligencePage.clickOnFilterDropdown("Status");
        dueDiligencePage.filterByStatusOption("In-Progress");
        String inProgressCount2 = dueDiligencePage.ddInProgressCountInActiveTab();
        dueDiligencePage.validateInProgressCounts(inProgressCount1, inProgressCount2);
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1711951"})
    @Test(priority = 1, description = "Create a New prospective Site - Country is United States")
    public void DD_1711951() throws InterruptedException {
        AtuReports.setTestCaseId("1711951");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        explicitWait(5);
        dueDiligencePage.clickOnActiveTab();
        String siteNumber = dueDiligencePage.LastSiteNumberCreated();
        dueDiligencePage.clickOnNewSite();
        dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnCancelButton();
        dueDiligencePage.clickOnNewSite();
        dueDiligencePage.verifySiteValuesNotSaved("United States");
        String[] siteInfo2 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.validateDataInTable(siteNumber,siteInfo2,"Unassigned");
        dueDiligencePage.clickOnSiteNumber();
        explicitWait(4);
        dueDiligencePage.verifyHeaderInfo(siteInfo2);
        dueDiligencePage.verifySiteInfoInProspectivePanel(siteInfo2,"United States");
        dueDiligencePage.verifySiteAttributesInProspectivePanel(siteInfo2);
        dueDiligencePage.clickOnEditProspectivePanel("Edit");
        explicitWait(8);
        dueDiligencePage.verifyDataInEditPanel(siteInfo2,"United States");
        explicitWait(2);
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1711952"})
    @Test(priority = 1, description = "Create a New prospective Site - Country is Canada")
    public void DD_1711952() throws InterruptedException {
        AtuReports.setTestCaseId("1711952");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        explicitWait(3);
        dueDiligencePage.clickOnActiveTab();
        String siteNumber = dueDiligencePage.LastSiteNumberCreated();
        dueDiligencePage.clickOnNewSite();
        dueDiligencePage.enterNewSiteInfo("Canada", "Address 730935", "city 935", "Alberta", "73093", "4", "6");
        dueDiligencePage.clickOnCancelButton();
        dueDiligencePage.clickOnNewSite();
        dueDiligencePage.verifySiteValuesNotSaved("Canada");
        String[] siteInfo2 = dueDiligencePage.enterNewSiteInfo("Canada", "Address 730935", "city 935", "Alberta", "73093", "4", "6");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.validateDataInTable(siteNumber,siteInfo2,"Unassigned");
        dueDiligencePage.clickOnSiteNumber();
        explicitWait(4);
        dueDiligencePage.verifyHeaderInfo(siteInfo2);
        dueDiligencePage.verifySiteInfoInProspectivePanel(siteInfo2,"Canada");
        dueDiligencePage.verifySiteAttributesInProspectivePanel(siteInfo2);
        dueDiligencePage.clickOnEditProspectivePanel("Edit");
        explicitWait(4);
        dueDiligencePage.verifyDataInEditPanel(siteInfo2,"Canada");
        explicitWait(2);
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1711953"})
    @Test(priority = 1, description = "Create a New prospective Site - Country is Other")
    public void DD_1711953() throws InterruptedException {
        AtuReports.setTestCaseId("1711953");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        explicitWait(3);
        dueDiligencePage.clickOnActiveTab();
        String siteNumber = dueDiligencePage.LastSiteNumberCreated();
        dueDiligencePage.clickOnNewSite();
        dueDiligencePage.enterNewSiteInfo("Other", "Address 730935", "city 935", "Alberta", "73093", "4", "6");
        dueDiligencePage.clickOnCancelButton();
        dueDiligencePage.clickOnNewSite();
        dueDiligencePage.verifySiteValuesNotSaved("Other");
        String[] siteInfo2 = dueDiligencePage.enterNewSiteInfo("Other", "Address 730935", "city 935", "Alberta", "73093", "4", "6");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.validateDataInTable(siteNumber,siteInfo2,"Unassigned");
        dueDiligencePage.clickOnSiteNumber();
        explicitWait(4);
        dueDiligencePage.verifyHeaderInfo(siteInfo2);
        dueDiligencePage.verifySiteInfoInProspectivePanel(siteInfo2,"Other");
        dueDiligencePage.verifySiteAttributesInProspectivePanel(siteInfo2);
        dueDiligencePage.clickOnEditProspectivePanel("Edit");
        explicitWait(4);
        dueDiligencePage.verifyDataInEditPanel(siteInfo2,"Other");
        explicitWait(2);
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1712761"})
    @Test(priority = 1, description = "Create a new prospective Site using 'Submit and Add another' option")
    public void DD_1712761() throws InterruptedException {
        AtuReports.setTestCaseId("1712761");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();
        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitAndAddAnotherBtn();
        explicitWait(3);
        dueDiligencePage.isNewSitePageDisplayed();
        dueDiligencePage.clickOnCancelButton();
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.isNewSiteDisplayedInActiveTab(siteInfo1);
        dueDiligencePage.clickOnNewSite();
        String[] siteName = dueDiligencePage.enterDuplicateSiteName(siteInfo1,"United States", "Address 730123", "city 123", "Alaska", "73012", "2", "4");
        dueDiligencePage.isNewSitePageDisplayed();
        dueDiligencePage.clickOnCancelButton();
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.isNewSiteDisplayedInActiveTab(siteName);
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1714963"})
    @Test(priority = 1, description = "Re-assign a DD site to 'Any technician' with a technician")
    public void DD_1714963() throws InterruptedException {
        AtuReports.setTestCaseId("1714963");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        String[] siteInfo1 = dueDiligencePage.createNewSite("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5", "assign");
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.reAssignTechnician("Re-Assign To");
        dueDiligencePage.verifyTechnicianInDynamicTable(technicianpfautomation);
        dueDiligencePage.clickOnToggleOption("Edit", "New", "reAssignTo");
        dueDiligencePage.verifyWorkGroupInEditAside("Any Technician", technicianpfautomation);
        dueDiligencePage.clickOnCancelEditAside();
        dueDiligencePage.clickOnToggleOption("Re-Assign To", "New", "reAssignTo");
        dueDiligencePage.verifyWorkgroupInAssignTech("Any Technician", technicianpfautomation);
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1725512"})
    @Test(priority = 1, description = "Complete a prospective site all inspections are completed - Country is Canada")
    public void DD_1725512() throws InterruptedException {
        AtuReports.setTestCaseId("1725512");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        String[] siteInfo1 = dueDiligencePage.createNewSite("Canada", "Address 730935", "city 935", "Alberta", "73093", "4", "6", "unAssign");
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List", "New", "assignTo");
        dueDiligencePage.createInspection("Common Area Inspection", "Inside", "Clubhouse");
        dueDiligencePage.completeInspectionFromList();
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        explicitWait(3);
        dueDiligencePage.clickOnActiveTab();
        dueDiligencePage.searchDdSite(siteInfo1);

        dueDiligencePage.clickOnToggleOption("Complete Due Diligence Inspection", "InProgress", "assignTo");
        dueDiligencePage.verifyPopupMessage(siteInfo1);
        dueDiligencePage.closePopupMessage();
        dueDiligencePage.clickOnToggleOption("Complete Due Diligence Inspection", "InProgress", "assignTo");
        dueDiligencePage.clickOnCompleteBtn();
        dueDiligencePage.verifyCompletedSiteInActiveTab(siteInfo1);
        dueDiligencePage.clickOnCompletedTab();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.verifyCompletedSiteInCompletedTab();
        dueDiligencePage.clickOnToggleBtnInCompletedTab("View Details");
        dueDiligencePage.clickOnToggleInProspectiveDetailPanel();
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1725513"})
    @Test(priority = 1, description = "Complete a prospective site all inspections are completed - Country is Other")
    public void DD_1725513() throws InterruptedException {
        AtuReports.setTestCaseId("1725513");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        String[] siteInfo1 =dueDiligencePage.createNewSite("Other", "Address 730935", "city 935", "Alberta", "73093", "4", "6", "unAssign");
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List", "New", "assignTo");
        dueDiligencePage.createInspection("Common Area Inspection", "Inside", "Clubhouse");
        dueDiligencePage.completeInspectionFromList();
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        explicitWait(3);
        dueDiligencePage.clickOnActiveTab();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Complete Due Diligence Inspection", "InProgress", "assignTo");
        dueDiligencePage.verifyPopupMessage(siteInfo1);
        dueDiligencePage.closePopupMessage();
        dueDiligencePage.clickOnToggleOption("Complete Due Diligence Inspection", "InProgress", "assignTo");
        dueDiligencePage.clickOnCompleteBtn();
        dueDiligencePage.verifyCompletedSiteInActiveTab(siteInfo1);
        dueDiligencePage.clickOnCompletedTab();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.verifyCompletedSiteInCompletedTab();
        dueDiligencePage.clickOnToggleBtnInCompletedTab("View Details");
        dueDiligencePage.clickOnToggleInProspectiveDetailPanel();
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1725897"})
    @Test(priority = 1, description = "Create a New prospective Site - Work group and Technician are selected")
    public void DD_1725897() throws InterruptedException {
        AtuReports.setTestCaseId("1725897");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        explicitWait(3);
        dueDiligencePage.clickOnActiveTab();
        String siteNumber = dueDiligencePage.LastSiteNumberCreated();
        dueDiligencePage.clickOnNewSite();
        dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnCancelButton();
        dueDiligencePage.clickOnNewSite();
        dueDiligencePage.verifySiteValuesNotSaved("United States");
        String[] siteInfo2 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.assignWorkGroup("Electrician", techinicianNameSmartABC);
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(10);
        dueDiligencePage.validateDataInTable(siteNumber, siteInfo2, "Assigned");
        dueDiligencePage.clickOnSiteNumber();
        explicitWait(4);
        dueDiligencePage.verifyProspectiveSiteData(siteInfo2, "United States");
        dueDiligencePage.clickOnEditProspectivePanel("Edit");
        explicitWait(5);
        dueDiligencePage.verifyDataInEditPanel(siteInfo2, "United States");
        dueDiligencePage.verifyWorkGroupInEditAside("Electrician", techinicianNameSmartABC);
        explicitWait(2);
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1714956","1714959","1714961"})
    @Test(priority = 1, description = "Assign the DD site to a work group and a technician")
    public void DD_1714956() throws InterruptedException {
        AtuReports.setTestCaseId("1714956");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        explicitWait(3);
        dueDiligencePage.clickOnActiveTab();
        String siteNumber = dueDiligencePage.LastSiteNumberCreated();
        dueDiligencePage.clickOnNewSite();
        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.validateDataInTable(siteNumber, siteInfo1, "Unassigned");
        dueDiligencePage.clickOnToggleOption("Assign To", "New", "assignTo");
        dueDiligencePage.setAssignTechnicianAside("Electrician", technicianpfautomation);
        dueDiligencePage.validateDataInTable(siteNumber, siteInfo1, "Assigned");
        explicitWait(3);
        dueDiligencePage.clickOnToggleOption("Edit", "New", "reAssignTo");
        dueDiligencePage.verifyWorkGroupInEditAside("Electrician", technicianpfautomation);
        dueDiligencePage.clickOnCancelEditAside();
        dueDiligencePage.clickOnToggleOption("Re-Assign To", "New", "reAssignTo");
        dueDiligencePage.verifyWorkgroupInAssignTech("Electrician", technicianpfautomation);
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1714987"})
    @Test(priority = 1, description = "Complete a prospective site all inspections are completed - Country is United States")
    public void DD_1714987() throws InterruptedException {
        AtuReports.setTestCaseId("1714987");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();
        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.searchDdSite(siteInfo1);

        dueDiligencePage.clickOnToggleOption("Inspection List", "New", "assignTo");
        dueDiligencePage.createInspection("Common Area Inspection", "Inside", "Clubhouse");
        dueDiligencePage.completeInspectionFromList();
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        explicitWait(3);
        dueDiligencePage.clickOnActiveTab();
        dueDiligencePage.searchDdSite(siteInfo1);

        dueDiligencePage.clickOnToggleOption("Complete Due Diligence Inspection", "InProgress", "assignTo");
        dueDiligencePage.verifyPopupMessage(siteInfo1);
        dueDiligencePage.closePopupMessage();
        dueDiligencePage.clickOnToggleOption("Complete Due Diligence Inspection", "InProgress", "assignTo");
        dueDiligencePage.clickOnCompleteBtn();
        dueDiligencePage.verifyCompletedSiteInActiveTab(siteInfo1);
        dueDiligencePage.clickOnCompletedTab();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.verifyCompletedSiteInCompletedTab();
        dueDiligencePage.clickOnToggleBtnInCompletedTab("View Details");
        dueDiligencePage.clickOnToggleInProspectiveDetailPanel();
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1741790","1751463"})
    @Test(priority = 1, description = "Re-open a completed DD Site - all inspections are completed")
    public void DD_1741790() throws InterruptedException {
        AtuReports.setTestCaseId("1741790");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropAdam);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        explicitWait(3);
        dueDiligencePage.clickOnNewSite();
        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List", "New", "assignTo");
        dueDiligencePage.createInspection("Common Area Inspection", "Inside", "Clubhouse");
        String insNumber = dueDiligencePage.completeInspectionFromList();
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        explicitWait(3);
        dueDiligencePage.clickOnActiveTab();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.completeDueDiligenceIns();
        dueDiligencePage.clickOnCompletedTab();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.verifyCompletedSiteInCompletedTab();
        dueDiligencePage.clickOnToggleBtnInCompletedTab("View Inspections");
        dueDiligencePage.verifyInspectionStatus("Completed");
        dueDiligencePage.backNavigation();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.clickOnReOpenDd();
        dueDiligencePage.clickOnCompletedTab();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.verifySiteNotDisplayedInCompletedTab();
        dueDiligencePage.clickOnActiveTab();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.verifyInsStatusInActiveTab("In progress");
        dueDiligencePage.clickOnToggleOption("Inspection List", "InProgress", "assignTo");
        dueDiligencePage.verifyDdInspectionStatus(insNumber, "Completed");
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1741789"})
    @Test(priority = 1, description = "Re-open a completed DD Site - all inspections are incomplete")
    public void DD_1741789() throws InterruptedException {
        AtuReports.setTestCaseId("1741789");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();
        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List", "New", "assignTo");
        String insNumber = dueDiligencePage.createInspection("Common Area Inspection", "Inside", "Clubhouse");
        dueDiligencePage.clickOnDdInsLink();
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.completeDueDiligenceIns();
        dueDiligencePage.clickOnCompletedTab();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.clickOnToggleBtnInCompletedTab("View Inspections");
        dueDiligencePage.verifyInspectionStatus("Incomplete");
        dueDiligencePage.backNavigation();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.clickOnReOpenDd();
        dueDiligencePage.clickOnCompletedTab();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.verifySiteNotDisplayedInCompletedTab();
        dueDiligencePage.clickOnActiveTab();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List", "InProgress", "assignTo");
        dueDiligencePage.verifyDdInspectionStatus(insNumber, "Saved");
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1741810"})
    @Test(priority = 1, description = "Re-open a completed DD Site - Combination of incomplete and completed inspections")
    public void DD_1741810() throws InterruptedException {
        AtuReports.setTestCaseId("1741810");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();
        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List", "New", "assignTo");
        String insNumber1 = dueDiligencePage.createInspection("Common Area Inspection", "Inside", "Clubhouse");
        String insNumber2 = dueDiligencePage.createInspection("Common Area Inspection", "Inside", "Executive Offices");
        dueDiligencePage.completeInspectionFromList();
        dueDiligencePage.clickOnDdInsLink();
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.completeDd(siteInfo1);
        dueDiligencePage.backNavigation();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.clickOnReOpenDd();
        dueDiligencePage.clickOnCompletedTab();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.verifySiteNotDisplayedInCompletedTab();
        dueDiligencePage.clickOnActiveTab();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.verifyInsStatusInActiveTab("In progress");
        dueDiligencePage.clickOnToggleOption("Inspection List", "InProgress", "assignTo");
        dueDiligencePage.verifyMultipleInsStatusInDd(insNumber2, insNumber1, "Completed", "Saved");
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1751455","1751462"})
    @Test(priority = 1, description = "Quick complete the Unit inspection of a DD Site - Status is Saved AND all checklist items have been responded")
    public void DD_1751455() throws InterruptedException {
        AtuReports.setTestCaseId("1751455");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropAdam);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();
        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List", "New", "assignTo");
        String inspectionNo = dueDiligencePage.createInspection("Unit Inspection", "NA", "NA");
        dueDiligencePage.verifyDdInspectionStatus(inspectionNo, "Saved");
        dueDiligencePage.completeInspectionFromList();
        dueDiligencePage.clickOnCheckListName();
        dueDiligencePage.verifySavedResponses(1);
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1751467","1751474"})
    @Test(priority = 1, description = "Save the checklist page of Unit Inspection - \"Needs repair\" is selected on the location level")
    public void DD_1751467() throws InterruptedException {
        AtuReports.setTestCaseId("1751467");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();
        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List","New","assignTo");
        dueDiligencePage.addInspectionToDdSite("Unit Inspection","NA","NA");

        dueDiligencePage.clickFirstResponse(2);
        dueDiligencePage.clickOnSaveResponse();

        dueDiligencePage.verifyToastMessage("Issue is required for "+ dueDiligencePage.checkListName.getText());
        dueDiligencePage.scrollToTopOfPage();
        dueDiligencePage.selectValueFromDropDown();
        explicitWait(2);
        dueDiligencePage.scrollToBottomOfPage();
        dueDiligencePage.clickOnSaveResponse();
        dueDiligencePage.verifyToastMessage("Quantity is required for "+ dueDiligencePage.checkListName.getText());
        dueDiligencePage.scrollToTopOfPage();
        dueDiligencePage.sendKeys(dueDiligencePage.quantityTxt,"1","");
        dueDiligencePage.clickOnSaveResponse();
        explicitWait(4);
        String inspectionNo = dueDiligencePage.goToDdInspectionList();
        dueDiligencePage.verifyDdInspectionStatus(inspectionNo,"Saved");
        dueDiligencePage.clickOnCheckListName();
        dueDiligencePage.clickResponse(2);
        dueDiligencePage.clickFirstResponse(2);
        dueDiligencePage.clickLastResponse(4);
        dueDiligencePage.selectValuesFromDropDown();
        dueDiligencePage.EnterQuantity();
        dueDiligencePage.clickOnSaveResponse();
        explicitWait(4);

         dueDiligencePage.verifyAfterSavedResponses(2);
        dueDiligencePage.clickOnCompleteResponse();
     //   dueDiligencePage.ClickInspectionLink();
        dueDiligencePage.verifyDdInspectionStatus(inspectionNo,"Completed");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1751468","1751475"})
    @Test(priority = 1, description = "Save the checklist page - \"Needs replacement\" is selected on the location level")
    public void DD_1751468() throws InterruptedException {
        AtuReports.setTestCaseId("1751468");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();
        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List","New","assignTo");
        dueDiligencePage.addInspectionToDdSite("Unit Inspection","NA","NA");

        dueDiligencePage.clickFirstResponse(3);
        dueDiligencePage.clickOnSaveResponse();

        dueDiligencePage.verifyToastMessage("Issue is required for "+ dueDiligencePage.checkListName.getText());
        dueDiligencePage.scrollToTopOfPage();
        dueDiligencePage.selectValueFromDropDown();
        dueDiligencePage.clickOnSaveResponse();
        dueDiligencePage.scrollToTopOfPage();
        dueDiligencePage.verifyToastMessage("Quantity is required for "+ dueDiligencePage.checkListName.getText());
        dueDiligencePage.sendKeys(dueDiligencePage.quantityTxt,"1","");
        dueDiligencePage.clickOnSaveResponse();
        explicitWait(4);
        String inspectionNo = dueDiligencePage.goToDdInspectionList();
        dueDiligencePage.verifyDdInspectionStatus(inspectionNo,"Saved");
        dueDiligencePage.clickOnCheckListName();
        dueDiligencePage.clickResponse(3);
        dueDiligencePage.clickFirstResponse(3);
        dueDiligencePage.clickLastResponse(4);
        dueDiligencePage.selectValuesFromDropDown();
        dueDiligencePage.EnterQuantity();
        dueDiligencePage.clickOnSaveResponse();
        explicitWait(4);
        dueDiligencePage.verifyAfterSavedResponses(3);
        dueDiligencePage.clickOnCompleteResponse();
       // dueDiligencePage.ClickInspectionLink();
        dueDiligencePage.verifyDdInspectionStatus(inspectionNo,"Completed");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1751470"})
    @Test(priority = 1, description = "Save the checklist page - \"Good\" is selected on the location level")
    public void DD_1751470() throws InterruptedException {
        AtuReports.setTestCaseId("1751470");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();
        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List","New","assignTo");
        dueDiligencePage.addInspectionToDdSite("Unit Inspection","NA","NA");
        dueDiligencePage.clickResponse(1);
        dueDiligencePage.clickOnSaveResponse();
        dueDiligencePage.verifySavedResponses(1);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1751471"})
    @Test(priority = 1, description = "Save the checklist page - \"N/A\" is selected on the location level")
    public void DD_1751471() throws InterruptedException {
        AtuReports.setTestCaseId("1751471");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();
        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List","New","assignTo");
        dueDiligencePage.addInspectionToDdSite("Unit Inspection","NA","NA");
        dueDiligencePage.clickResponse(4);
        dueDiligencePage.clickOnSaveResponse();
        dueDiligencePage.verifySavedResponses(4);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1751476"})
    @Test(priority = 1, description = "Complete the unit inspection from the checklist page - \"Good\" is selected on the location level")
    public void DD_1751476() throws InterruptedException {
        AtuReports.setTestCaseId("1751476");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();
        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List","New","assignTo");
        dueDiligencePage.addInspectionToDdSite("Unit Inspection","NA","NA");

        dueDiligencePage.clickResponse(1);
        dueDiligencePage.clickOnSaveResponse();
        explicitWait(4);
        String inspectionNo = dueDiligencePage.inspectionNumber();
        dueDiligencePage.verifyAfterSavedResponses(1);
        dueDiligencePage.clickOnCompleteResponse();


      //  dueDiligencePage.ClickInspectionLink();
        dueDiligencePage.verifyDdInspectionStatus(inspectionNo,"Completed");
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1714959"})
    @Test(priority = 1, description = "Assign a DD site to \"Any technician\" with a technician")
    public void DD_1714959() throws InterruptedException {
        AtuReports.setTestCaseId("1714959");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();
        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.assignWorkGroup("Electrician","Sam Williams - Adams Stations");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(3);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.reAssignTechnician("Re-Assign To");
        dueDiligencePage.verifyTechnicianInDynamicTable("David Johnson - Adams Stations");
        dueDiligencePage.clickOnToggleOption("Edit","New","reAssignTo");
        dueDiligencePage.verifyWorkGroupInEditAside("Any Technician","David Johnson - Adams Stations");
        dueDiligencePage.clickOnCancelEditAside();
        dueDiligencePage.clickOnToggleOption("Re-Assign To","New","reAssignTo");
        dueDiligencePage.verifyWorkgroupInAssignTech("Any Technician","David Johnson - Adams Stations");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1751456","1777103"})
    @Test(priority = 1, description = "Quick complete the Unit inspection of a DD Site - Status is \"Saved\" with additional custom checklist item")
    public void DD_1751456() throws InterruptedException {
        AtuReports.setTestCaseId("1751456");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();
        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List","New","assignTo");
        dueDiligencePage.addInspectionToDdSite("Unit Inspection","NA","NA");

        dueDiligencePage.clickLastResponse(4);
        dueDiligencePage.clickOnSaveResponse();
        explicitWait(5);
        String inspectionNo = dueDiligencePage.inspectionNumber();
        dueDiligencePage.ClickLastAddItem();
        dueDiligencePage.selectDropDown(dueDiligencePage.itemDropDown,dueDiligencePage.itemDropDownOptions,"Ceiling");
        dueDiligencePage.click(dueDiligencePage.itemSubmitButton, "");

        dueDiligencePage.ClickLastAddItem();
        dueDiligencePage.selectDropDown(dueDiligencePage.itemDropDown,dueDiligencePage.itemDropDownOptions,"Ceiling");
        dueDiligencePage.click(dueDiligencePage.itemSubmitButton, "");
        dueDiligencePage.verifyToastMessage("Duplicate service item.");
        dueDiligencePage.click(dueDiligencePage.itemCancelButton, "");

        dueDiligencePage.clickOnSaveResponse();
        dueDiligencePage.goToDdInspectionList();
        dueDiligencePage.verifyDdInspectionStatus(inspectionNo,"Saved");

    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1751454"})
    @Test(priority = 1, description = "Quick complete the Unit inspection of a DD Site - Status is \"Saved\" with missing responses on the checklist items")
    public void DD_1751454() throws InterruptedException {
        AtuReports.setTestCaseId("1751454");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();
        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List","New","assignTo");
        dueDiligencePage.addInspectionToDdSite("Unit Inspection","NA","NA");

        dueDiligencePage.clickLastResponse(4);
        String inspectionNo = dueDiligencePage.goToDdInspectionList();

        dueDiligencePage.verifyDdInspectionStatus(inspectionNo,"Saved");
        dueDiligencePage.click(dueDiligencePage.overFlowIcon,"");
        dueDiligencePage.overFlowOptions("Complete Inspection");
        dueDiligencePage.sleep();
        dueDiligencePage.clickOnCheckListName();
        dueDiligencePage.verifyAfterSavedResponses(1);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1725892"})
    @Test(priority = 1, description = "Create a New prospective Site located to United States - Populate all addresses")
    public void DD_1725892() throws InterruptedException {
        AtuReports.setTestCaseId("1725892");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        explicitWait(3);
        dueDiligencePage.clickOnActiveTab();
        String siteNumber = dueDiligencePage.LastSiteNumberCreated();
        dueDiligencePage.clickOnNewSite();
        dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnCancelButton();
        dueDiligencePage.clickOnNewSite();
        dueDiligencePage.verifySiteValuesNotSaved("United States");
        String[] siteInfo2 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
       dueDiligencePage.sendKeys(dueDiligencePage.address2Text, "address2","");
        dueDiligencePage.sendKeys(dueDiligencePage.address3Text, "address3","");

        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(15);
        dueDiligencePage.validateDataInTable(siteNumber,siteInfo2,"Unassigned");
        dueDiligencePage.clickOnSiteNumber();
        explicitWait(4);
        dueDiligencePage.verifyHeaderInfo(siteInfo2);
        dueDiligencePage.verifyFullSiteInfoInProspectivePanel(siteInfo2,"United States");
        dueDiligencePage.verifySiteAttributesInProspectivePanel(siteInfo2);
        explicitWait(5);
        dueDiligencePage.clickOnEditProspectivePanel("Edit");
        dueDiligencePage.waitForLoaderDotsToDisappear();
        explicitWait(15);
        dueDiligencePage.verifyDataInEditPanel(siteInfo2,"United States");
        dueDiligencePage.VerifyAddress();
        dueDiligencePage.ValidateContainsData("Verify technician","Choose",dueDiligencePage.editTechnician.getText());
        dueDiligencePage.ValidateContainsData("Verify Work Group","Select an option",dueDiligencePage.editWgp.getText());

        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1725893"})
    @Test(priority = 1, description = "Create a New prospective Site located to Canada - Populate all addresses")
    public void DD_1725893() throws InterruptedException {
        AtuReports.setTestCaseId("1725893");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        explicitWait(3);
        dueDiligencePage.clickOnActiveTab();
        String siteNumber = dueDiligencePage.LastSiteNumberCreated();
        dueDiligencePage.clickOnNewSite();
        dueDiligencePage.enterNewSiteInfo("Canada", "Address 730935", "city 935", "Alberta", "73093", "4", "6");
        dueDiligencePage.clickOnCancelButton();
        dueDiligencePage.clickOnNewSite();
        dueDiligencePage.verifySiteValuesNotSaved("Canada");
        String[] siteInfo2 = dueDiligencePage.enterNewSiteInfo("Canada", "Address 730935", "city 935", "Alberta", "73093", "4", "6");
        dueDiligencePage.sendKeys(dueDiligencePage.address2Text, "address2","");
        dueDiligencePage.sendKeys(dueDiligencePage.address3Text, "address3","");

        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.validateDataInTable(siteNumber,siteInfo2,"Unassigned");
        dueDiligencePage.clickOnSiteNumber();
        explicitWait(4);
        dueDiligencePage.verifyHeaderInfo(siteInfo2);
        dueDiligencePage.verifyFullSiteInfoInProspectivePanel(siteInfo2,"Canada");
        dueDiligencePage.verifySiteAttributesInProspectivePanel(siteInfo2);
        dueDiligencePage.clickOnEditProspectivePanel("Edit");
        explicitWait(4);
        dueDiligencePage.verifyDataInEditPanel(siteInfo2,"Canada");
        dueDiligencePage.VerifyAddress();
        explicitWait(2);
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1725894","1725897"})
    @Test(priority = 1, description = "Create a New prospective Site located to other country - Populate all addresses")
    public void DD_1725894() throws InterruptedException {
        AtuReports.setTestCaseId("1725894");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        explicitWait(3);
        dueDiligencePage.clickOnActiveTab();
        String siteNumber = dueDiligencePage.LastSiteNumberCreated();
        dueDiligencePage.clickOnNewSite();
        dueDiligencePage.enterNewSiteInfo("Other", "Address 730935", "city 935", "Alberta", "73093", "4", "6");
        dueDiligencePage.clickOnCancelButton();
        dueDiligencePage.clickOnNewSite();
        dueDiligencePage.verifySiteValuesNotSaved("Other");
        String[] siteInfo2 = dueDiligencePage.enterNewSiteInfo("Other", "Address 730935", "city 935", "Alberta", "73093", "4", "6");
        dueDiligencePage.sendKeys(dueDiligencePage.address2Text, "address2","");
        dueDiligencePage.sendKeys(dueDiligencePage.address3Text, "address3","");
        dueDiligencePage.assignWorkGroup("Electrician",technicianpfautomation);
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(8);
        dueDiligencePage.validateDataInTable(siteNumber,siteInfo2,"Assigned");
        dueDiligencePage.clickOnSiteNumber();
        explicitWait(4);
        dueDiligencePage.verifyHeaderInfo(siteInfo2);
        dueDiligencePage.verifyFullSiteInfoInProspectivePanel(siteInfo2,"Other");
        dueDiligencePage.verifySiteAttributesInProspectivePanel(siteInfo2);
        dueDiligencePage.clickOnEditProspectivePanel("Edit");
        explicitWait(4);
        dueDiligencePage.verifyDataInEditPanel(siteInfo2,"Other");
        dueDiligencePage.VerifyAddress();

        explicitWait(2);
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1709532"})
    @Test(priority = 1, description = "Search prospective sites in the Completed tab using the Basic Filter")
    public void DD_1709532() throws InterruptedException {
        AtuReports.setTestCaseId("1709532");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        String[] siteInfo0 = dueDiligencePage.createNewSite("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5", "unAssign");
        dueDiligencePage.assignTechnician("Assign To",technicianpfautomation);
        String[] siteInfo1 = dueDiligencePage.createNewSite("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5", "unAssign");
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List", "New", "assignTo");
        dueDiligencePage.createInspection("Unit Inspection", "NA", "NA");
        dueDiligencePage.completeInspectionFromList();
        dueDiligencePage.clickOnDdInsLink();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.completeDueDiligenceIns();
        String[] siteInfo2 = dueDiligencePage.validateCompletedSiteInCompletedTab();
        dueDiligencePage.validateCompletedSiteInActiveTab(siteInfo2);
        dueDiligencePage.verifyFilterOptionInCompletedTab(siteInfo2);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnCompletedTab();
        dueDiligencePage.verifyFilterOptionsCleared();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1709536"})
    @Test(priority = 1, description = "Search prospective sites in the active tab using the Basic Filter")
    public void DD_1709536() throws InterruptedException {
        AtuReports.setTestCaseId("1709536");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        String[] siteInfo = dueDiligencePage.createNewSite("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5", "unAssign");
        dueDiligencePage.assignTechnician("Assign To",technicianpfautomation);
        dueDiligencePage.validateActiveSiteInActiveTab(siteInfo);
        dueDiligencePage.validateActiveSiteInCompletedTab(siteInfo);
        dueDiligencePage.Wait();

        dueDiligencePage.filterOptionInActiveTab();
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnCompletedTab();
        dueDiligencePage.verifyFilterOptionsCleared();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1741853"})
    @Test(priority = 1, description = "In-progress DD Site > Inspections List - Search inspections using the Basic Filter")
    public void DD_1741853() throws InterruptedException {
        AtuReports.setTestCaseId("1741853");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        String[] siteInfo1 = dueDiligencePage.createNewSite("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5", "unAssign");
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List", "New", "assignTo");
        String insNumber1 = dueDiligencePage.createInspection("Unit Inspection", "NA", "NA");
        dueDiligencePage.addUnitInspection("Unit Inspection", "101B");
        dueDiligencePage.clickOnResponse();
        dueDiligencePage.clickOnSaveResponse();
        dueDiligencePage.goToDdInspectionList();
        dueDiligencePage.completeInspectionFromList();
        dueDiligencePage.verifyBasicInsFilterOptions(insNumber1);
        dueDiligencePage.filterInsStatusWithInProgressDd(insNumber1);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1744252"})
    @Test(priority = 1, description = "Completed DD Site > Inspections List - Search inspections using the Basic Filter")
    public void DD_1744252() throws InterruptedException {
        AtuReports.setTestCaseId("1744252");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        String[] siteInfo1 = dueDiligencePage.createNewSite("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5", "unAssign");
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List", "New", "assignTo");
        String insNumber1 = dueDiligencePage.createInspection("Unit Inspection", "NA", "NA");
        dueDiligencePage.createInspection("Common Area Inspection", "Inside", "Clubhouse");
        dueDiligencePage.completeInspectionFromList();
        dueDiligencePage.clickOnDdInsLink();
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.completeDueDiligenceIns();
        dueDiligencePage.clickOnCompletedTab();
        explicitWait(10);
        dueDiligencePage.validateInsFilterOptionInCompletedTab(siteInfo1, insNumber1);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1751457"})
    @Test(priority = 1, description = "Quick complete the Unit inspection of a DD Site - Status is Saved with additional custom checklist group")
    public void DD_1751457() throws InterruptedException {
        AtuReports.setTestCaseId("1751457");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        explicitWait(3);
        dueDiligencePage.clickOnActiveTab();
        explicitWait(5);
        dueDiligencePage.clickOnNewSite();
        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List","New","assignTo");
        dueDiligencePage.addInspectionToDdSite("Unit Inspection","NA","NA");
        explicitWait(5);
        dueDiligencePage.click(dueDiligencePage.addLocation,"");
        explicitWait(2);
        dueDiligencePage.selectExactDropDown(dueDiligencePage.itemDropDown,dueDiligencePage.itemDropDownOptions,"Other");
        explicitWait(6);
        dueDiligencePage.sendKeys(dueDiligencePage.locationTxt,"Automation","");
        dueDiligencePage.moveToElement(dueDiligencePage.locationItemDropDown);
        dueDiligencePage.selectExactDropDown(dueDiligencePage.locationItemDropDown,dueDiligencePage.locationItemDropDownOptions,"Cabinets");
        dueDiligencePage.click(dueDiligencePage.itemSubmitButton,"");
        explicitWait(10);
        String inspectionNo = dueDiligencePage.goToDdInspectionList();

        dueDiligencePage.verifyDdInspectionStatus(inspectionNo,"Saved");
        dueDiligencePage.click(dueDiligencePage.overFlowIcon,"");
        dueDiligencePage.overFlowOptions("Complete Inspection");
        dueDiligencePage.sleep();
        dueDiligencePage.clickOnCheckListName();
        dueDiligencePage.verifySavedResponses(1);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1725924"})
    @Test(priority = 1, description = "Cancel a prospective site with open inspections - Country is Canada")
    public void DD_1725924() throws InterruptedException {
        AtuReports.setTestCaseId("1725924");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();

        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("Canada", "Address 730935", "city 935", "Alberta", "73093", "4", "6");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List","New","assignTo");
        dueDiligencePage.addInspectionToDdSite("Common Area Inspection","Inside","Clubhouse");
        dueDiligencePage.clickOnResponse();
        dueDiligencePage.clickOnSaveResponse();
        explicitWait(15);
        dueDiligencePage.goToDdInspectionList();
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.click(dueDiligencePage.activeTab,"");
        explicitWait(2);
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Cancel Due Diligence Inspection","InProgress","assignTo");
        dueDiligencePage.verifyCancelPopupMessage(siteInfo1);
        dueDiligencePage.closePopupMessage();
        dueDiligencePage.clickOnToggleOption("Cancel Due Diligence Inspection","InProgress","assignTo");
        dueDiligencePage.clickOnCancelBtn();
        dueDiligencePage.verifyCompletedSiteInActiveTab(siteInfo1);
        dueDiligencePage.clickOnCompletedTab();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.verifyCompletedSiteInCompletedTab();
        dueDiligencePage.clickOnToggleBtnInCompletedTab("canceled");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1725925"})
    @Test(priority = 1, description = "Cancel a prospective site with open inspection - Country is Other")
    public void DD_1725925() throws InterruptedException {
        AtuReports.setTestCaseId("1725925");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();

        String[] siteInfo1 =dueDiligencePage.enterNewSiteInfo("Other", "Address 730635", "city 635", "Alberta", "73063", "4", "6");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(10);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List","New","assignTo");
        dueDiligencePage.addInspectionToDdSite("Common Area Inspection","Inside","Clubhouse");
        dueDiligencePage.clickOnResponse();
        dueDiligencePage.clickOnSaveResponse();
        explicitWait(14);
        dueDiligencePage.goToDdInspectionList();
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.click(dueDiligencePage.activeTab,"");
        explicitWait(2);
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Cancel Due Diligence Inspection","InProgress","assignTo");
        dueDiligencePage.verifyCancelPopupMessage(siteInfo1);
        dueDiligencePage.closePopupMessage();
        dueDiligencePage.clickOnToggleOption("Cancel Due Diligence Inspection","InProgress","assignTo");
        dueDiligencePage.clickOnCancelBtn();
        dueDiligencePage.verifyCompletedSiteInActiveTab(siteInfo1);
        dueDiligencePage.clickOnCompletedTab();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.verifyCompletedSiteInCompletedTab();
        dueDiligencePage.clickOnToggleBtnInCompletedTab("canceled");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1751507"})
    @Test(priority = 1, description = "Add a new location on Unit Inspection - Location is already existing as part of the Standard checklist for Unit")
    public void DD_1751507() throws InterruptedException {
        AtuReports.setTestCaseId("1751507");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();

        String[] siteInfo1 =dueDiligencePage.enterNewSiteInfo("Other", "Address 730635", "city 635", "Alberta", "73063", "4", "6");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List","New","assignTo");
        dueDiligencePage.addInspectionToDdSite("Common Area Inspection","Inside","Clubhouse");
        dueDiligencePage.click(dueDiligencePage.addLocation,"");
        explicitWait(2);
        dueDiligencePage.selectLocation("Other");
        explicitWait(4);
        dueDiligencePage.sendKeys(dueDiligencePage.locationTxt,"Automation","");
        dueDiligencePage.selectDropDown(dueDiligencePage.locationItemDropDown,dueDiligencePage.locationItemDropDownOptions,"Air Quality - Mold &/or Mildew Observed");
        dueDiligencePage.click(dueDiligencePage.itemSubmitButton,"");
        explicitWait(2);
        dueDiligencePage.VerifyLocationCheckList("Automation","Air Quality - Mold &/or Mildew Observed");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1725684"})
    @Test(priority = 1, description = "Complete a prospective site - Combination of \"Saved\" and \"Completed\" Inspections")
    public void DD_1725684() throws InterruptedException {
        AtuReports.setTestCaseId("1725684");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();

        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("Canada", "Address 730935", "city 935", "Alberta", "73093", "4", "6");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List", "New", "assignTo");
        dueDiligencePage.addInspectionToDdSite("Common Area Inspection", "Inside", "Clubhouse");
        dueDiligencePage.clickResponse(1);
        dueDiligencePage.clickOnSaveResponse();
        String insNumber = dueDiligencePage.inspectionNumber();
        explicitWait(13);
        dueDiligencePage.goToDdInspectionList();
        dueDiligencePage.verifyDdInspectionStatus(insNumber, "Saved");

        dueDiligencePage.addInspectionToDdSite("Common Area Inspection", "Inside", "Clubhouse1");
        dueDiligencePage.clickResponse(1);
        dueDiligencePage.clickOnSaveResponse();
        String insNumber1 = dueDiligencePage.inspectionNumber();

        dueDiligencePage.clickOnCompleteResponse();

        dueDiligencePage.verifyDdInspectionStatus(insNumber1, "Completed");

        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.click(dueDiligencePage.activeTab,"");
        explicitWait(2);
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Complete Due Diligence Inspection","InProgress","assignTo");
        dueDiligencePage.verifyPopupMessage(siteInfo1);
        dueDiligencePage.closePopupMessage();
        dueDiligencePage.clickOnToggleOption("Complete Due Diligence Inspection","InProgress","assignTo");
        dueDiligencePage.clickOnCompleteBtn();

        explicitWait(3);
        dueDiligencePage.clickOnCompletedTab();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.ValidateOverflowOptions();
        dueDiligencePage.click(dueDiligencePage.overFlowIconLnk,"");
        dueDiligencePage.clickOnToggleBtnInCompletedTab("View Inspections");
        dueDiligencePage.verifyDdInspectionStatus(insNumber1, "Completed");
        dueDiligencePage.selectDropDown(dueDiligencePage.inspectionDropDown,dueDiligencePage.inspectionDropDownOptions,"Inspection number");
        dueDiligencePage.searchInspectionNumber(insNumber);
        explicitWait(5);
        dueDiligencePage.verifyDdInspectionStatus(insNumber, "Incomplete");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1725685"})
    @Test(priority = 1, description = "Complete a prospective site - All inspections are open")
    public void DD_1725685() throws InterruptedException {
        AtuReports.setTestCaseId("1725685");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();

        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("Canada", "Address 730935", "city 935", "Alberta", "73093", "4", "6");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List", "New", "assignTo");
        dueDiligencePage.addInspectionToDdSite("Common Area Inspection", "Inside", "Clubhouse");
        dueDiligencePage.clickResponse(1);
        dueDiligencePage.clickOnSaveResponse();
        String insNumber = dueDiligencePage.inspectionNumber();
        explicitWait(4);
        dueDiligencePage.waitForLoaderDotsToDisappear();
        explicitWait(10);
        dueDiligencePage.goToDdInspectionList();
        dueDiligencePage.verifyDdInspectionStatus(insNumber, "Saved");

        dueDiligencePage.addInspectionToDdSite("Common Area Inspection", "Inside", "Clubhouse1");
        dueDiligencePage.clickResponse(1);
        dueDiligencePage.clickOnSaveResponse();
        String insNumber1 = dueDiligencePage.inspectionNumber();
        dueDiligencePage.waitForLoaderDotsToDisappear();
        explicitWait(15);
        dueDiligencePage.goToDdInspectionList();
        dueDiligencePage.verifyDdInspectionStatus(insNumber1, "Saved");
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.click(dueDiligencePage.activeTab,"");
        explicitWait(2);
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Complete Due Diligence Inspection","InProgress","assignTo");
        dueDiligencePage.verifyPopupMessage(siteInfo1);
        dueDiligencePage.closePopupMessage();
        dueDiligencePage.clickOnToggleOption("Complete Due Diligence Inspection","InProgress","assignTo");
        dueDiligencePage.clickOnCompleteBtn();

        explicitWait(3);
        dueDiligencePage.clickOnCompletedTab();
        explicitWait(3);
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.ValidateOverflowOptions();
        dueDiligencePage.click(dueDiligencePage.overFlowIconLnk,"");
        dueDiligencePage.clickOnToggleBtnInCompletedTab("View Inspections");
        dueDiligencePage.verifyDdInspectionStatus(insNumber1, "Incomplete");
        dueDiligencePage.selectDropDown(dueDiligencePage.inspectionDropDown,dueDiligencePage.inspectionDropDownOptions,"Inspection number");
        dueDiligencePage.searchInspectionNumber(insNumber);
        dueDiligencePage.verifyDdInspectionStatus(insNumber, "Incomplete");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1777182"})
    @Test(priority = 1, description = "Add an item on the standard checklist location of a DD Unit Inspection")
    public void DD_1777182() throws InterruptedException {
        AtuReports.setTestCaseId("1777182");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();
        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List","New","assignTo");
        dueDiligencePage.addInspectionToDdSite("Unit Inspection","NA","NA");

        dueDiligencePage.clickLastResponse(4);
        dueDiligencePage.clickOnSaveResponse();
        String inspectionNo = dueDiligencePage.inspectionNumber();
        dueDiligencePage.ClickLastAddItem();
        dueDiligencePage.selectLocation("Other");
        explicitWait(4);
        dueDiligencePage.sendKeys(dueDiligencePage.itemTxt,"Automation","");
        dueDiligencePage.click(dueDiligencePage.itemSubmitButton, "");
        explicitWait(4);
        dueDiligencePage.clickLastResponse(2);
        dueDiligencePage.ValidateData("Verify the Modal popup Displayed",dueDiligencePage.repairModalPopup.getText(),"Add Repair Cost");
        dueDiligencePage.sendKeys(dueDiligencePage.repairTxt,"15","");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1751508"})
    @Test(priority = 1, description = "Add a new location on Unit Inspection - Location is already existing as part of the Standard checklist for Unit")
    public void DD_1751508() throws InterruptedException {
        AtuReports.setTestCaseId("1751508");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();

        String[] siteInfo1 =dueDiligencePage.enterNewSiteInfo("Other", "Address 730635", "city 635", "Alberta", "73063", "4", "6");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List","New","assignTo");
        dueDiligencePage.addInspectionToDdSite("Unit Inspection","Inside","Clubhouse");
        explicitWait(3);
        dueDiligencePage.click(dueDiligencePage.addLocation,"");
        explicitWait(2);
        dueDiligencePage.selectLocation("Bathroom(s)");
        explicitWait(4);
        dueDiligencePage.click(dueDiligencePage.itemSubmitButton,"");
        explicitWait(2);

        ArrayList<String> chk=dueDiligencePage.getLocationChecklist("Bathroom(s)");
        System.out.println("dt"+chk);
        ArrayList<String> chk1=dueDiligencePage.getLocationChecklist("Bathroom(s) 2");
        System.out.println("dt1"+chk1);
        Assert.assertTrue(chk.equals(chk1));

    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1725923"})
    @Test(priority = 1, description = "Cancel a prospective site with open inspections - Country is United States")
    public void DD_1725923() throws InterruptedException {
        AtuReports.setTestCaseId("1725923");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();

        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(14);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List","New","assignTo");
        dueDiligencePage.addInspectionToDdSite("Common Area Inspection","Inside","Clubhouse");
        dueDiligencePage.clickOnResponse();
        dueDiligencePage.clickOnSaveResponse();
        explicitWait(15);
        dueDiligencePage.goToDdInspectionList();
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.click(dueDiligencePage.activeTab,"");
        explicitWait(2);
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Cancel Due Diligence Inspection","InProgress","assignTo");
        dueDiligencePage.verifyCancelPopupMessage(siteInfo1);
        dueDiligencePage.closePopupMessage();
        dueDiligencePage.clickOnToggleOption("Cancel Due Diligence Inspection","InProgress","assignTo");
        dueDiligencePage.clickOnCancelBtn();
        dueDiligencePage.verifyCompletedSiteInActiveTab(siteInfo1);
        dueDiligencePage.clickOnCompletedTab();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.verifyCompletedSiteInCompletedTab();
        dueDiligencePage.clickCancelDiligence("View Details");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1751478"})
    @Test(priority = 1, description = "Complete the unit inspection from the checklist page - combination of all responses")
    public void DD_1751478() throws InterruptedException {
        AtuReports.setTestCaseId("1751478");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();
        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List","New","assignTo");
        dueDiligencePage.addInspectionToDdSite("Unit Inspection","NA","NA");
        explicitWait(3);
        ArrayList<String> chk=dueDiligencePage.checkListNames();
        System.out.println(chk);

        String inspectionNo = dueDiligencePage.inspectionNumber();
        dueDiligencePage.scrollToBottomOfPage();
        dueDiligencePage.clickOnCompleteResponse();

        dueDiligencePage.verifyDdInspectionStatus(inspectionNo,"Completed");
        dueDiligencePage.clickOnCheckListName();
        dueDiligencePage.VerifyResponses();

        explicitWait(4);

    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {""})
    @Test(priority = 1, description = "Complete the unit inspection from the checklist page - combination of all responses")
    public void DD80() throws InterruptedException {
        AtuReports.setTestCaseId("1751478");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties("Adams Stations  (MN)");
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();
        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);


        DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
        ((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(dueDiligence);
        List<Map<String, Object>> list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("DD"));
        String propName=list_DB.get(0).get("PropertyName").toString();
        System.out.println("DDnumber"+propName);


      /*  dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List","New","assignTo");
        dueDiligencePage.addInspectionToDdSite("Unit Inspection","NA","NA");
        explicitWait(3);
        ArrayList<String> chk=dueDiligencePage.checkListNames();
        System.out.println(chk);

        String inspectionNo = dueDiligencePage.inspectionNumber();
        dueDiligencePage.scrollToBottomOfPage();
        dueDiligencePage.clickOnCompleteResponse();

        dueDiligencePage.verifyDdInspectionStatus(inspectionNo,"Completed");
        dueDiligencePage.clickOnCheckListName();
        dueDiligencePage.VerifyResponses();

        explicitWait(4);*/

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1672525"})
    @Test(priority = 1, description = "Verify number of Due Diligence projects that are in progress")
    public void DD_Prod_1672525() throws InterruptedException {
        AtuReports.setTestCaseId("1672525");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
       // loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(propertyProdDD);
        /*topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);*/
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.verifyDefaultTab();
        String inProgressCount1 = dueDiligencePage.ddInProgressCountInDashboard();
        dueDiligencePage.clickOnActiveTab();
        dueDiligencePage.clickOnFilterDropdown("Status");
        dueDiligencePage.filterByStatusOption("In-Progress");
        String inProgressCount2 = dueDiligencePage.ddInProgressCountInActiveTab();
        dueDiligencePage.validateInProgressCounts(inProgressCount1, inProgressCount2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1714987"})
    @Test(priority = 1, description = "Complete a prospective site all inspections are completed - Country is United States")
    public void DD_Prod_1714987() throws InterruptedException {
        AtuReports.setTestCaseId("1714987");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(propertyProdDD);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();
        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.searchDdSite(siteInfo1);

        dueDiligencePage.clickOnToggleOption("Inspection List", "New", "assignTo");
        dueDiligencePage.createInspection("Common Area Inspection", "Inside", "Clubhouse");
        dueDiligencePage.completeInspectionFromList();
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        explicitWait(3);
        dueDiligencePage.clickOnActiveTab();
        dueDiligencePage.searchDdSite(siteInfo1);

        dueDiligencePage.clickOnToggleOption("Complete Due Diligence Inspection", "InProgress", "assignTo");
        dueDiligencePage.verifyPopupMessage(siteInfo1);
        dueDiligencePage.closePopupMessage();
        dueDiligencePage.clickOnToggleOption("Complete Due Diligence Inspection", "InProgress", "assignTo");
        dueDiligencePage.clickOnCompleteBtn();
        dueDiligencePage.verifyCompletedSiteInActiveTab(siteInfo1);
        dueDiligencePage.clickOnCompletedTab();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.verifyCompletedSiteInCompletedTab();
        dueDiligencePage.clickOnToggleBtnInCompletedTab("View Details");
        dueDiligencePage.clickOnToggleInProspectiveDetailPanel();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1741790"})
    @Test(priority = 1, description = "Re-open a completed DD Site - all inspections are completed")
    public void DD_Prod_1741790() throws InterruptedException {
        AtuReports.setTestCaseId("1741790");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(propertyProdDD);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();
        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.searchDdSite(siteInfo1);

        dueDiligencePage.clickOnToggleOption("Inspection List", "New", "assignTo");
        dueDiligencePage.createInspection("Common Area Inspection", "Inside", "Clubhouse");
        String insNumber = dueDiligencePage.completeInspectionFromList();
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        explicitWait(3);
        dueDiligencePage.clickOnActiveTab();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.completeDueDiligenceIns();
        dueDiligencePage.clickOnCompletedTab();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.verifyCompletedSiteInCompletedTab();
        dueDiligencePage.clickOnToggleBtnInCompletedTab("View Inspections");
        dueDiligencePage.verifyInspectionStatus("Completed");
        dueDiligencePage.backNavigation();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.clickOnReOpenDd();
        dueDiligencePage.clickOnCompletedTab();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.verifySiteNotDisplayedInCompletedTab();
        dueDiligencePage.clickOnActiveTab();
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.verifyInsStatusInActiveTab("In progress");
        dueDiligencePage.clickOnToggleOption("Inspection List", "InProgress", "assignTo");
        dueDiligencePage.verifyDdInspectionStatus(insNumber, "Completed");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1725923"})
    @Test(priority = 1, description = "Cancel a prospective site with open inspections - Country is United States")
    public void DD_Prod_1725923() throws InterruptedException {
        AtuReports.setTestCaseId("1725923");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
      //  loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(propertyProdDD);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.clickOnNewSite();

        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(14);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Inspection List","New","assignTo");
        dueDiligencePage.addInspectionToDdSite("Common Area Inspection","Inside","Clubhouse");
        dueDiligencePage.clickOnResponse();
        dueDiligencePage.clickOnSaveResponse();
        explicitWait(15);
        dueDiligencePage.goToDdInspectionList();
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        dueDiligencePage.click(dueDiligencePage.activeTab,"");
        explicitWait(2);
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.clickOnToggleOption("Cancel Due Diligence Inspection","InProgress","assignTo");
        dueDiligencePage.verifyCancelPopupMessage(siteInfo1);
        dueDiligencePage.closePopupMessage();
        dueDiligencePage.clickOnToggleOption("Cancel Due Diligence Inspection","InProgress","assignTo");
        dueDiligencePage.clickOnCancelBtn();
        dueDiligencePage.verifyCompletedSiteInActiveTab(siteInfo1);
        dueDiligencePage.clickOnCompletedTab();
        dueDiligencePage.clickOnFilterDropdown("Property name");
        dueDiligencePage.searchEnteredText(siteInfo1);
        dueDiligencePage.verifyCompletedSiteInCompletedTab();
        dueDiligencePage.clickCancelDiligence("View Details");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1711953"})
    @Test(priority = 1, description = "Create a New prospective Site - Country is Other")
    public void DD_Prod_1711953() throws InterruptedException {
        AtuReports.setTestCaseId("1711953");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(propertyProdDD);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        explicitWait(3);
        dueDiligencePage.clickOnActiveTab();
        explicitWait(4);
        String siteNumber = dueDiligencePage.LastSiteNumberCreated();
        dueDiligencePage.clickOnNewSite();
        dueDiligencePage.enterNewSiteInfo("Other", "Address 730935", "city 935", "Alberta", "73093", "4", "6");
        dueDiligencePage.clickOnCancelButton();
        dueDiligencePage.clickOnNewSite();
        dueDiligencePage.verifySiteValuesNotSaved("Other");
        String[] siteInfo2 = dueDiligencePage.enterNewSiteInfo("Other", "Address 730935", "city 935", "Alberta", "73093", "4", "6");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.validateDataInTable(siteNumber,siteInfo2,"Unassigned");
        dueDiligencePage.clickOnSiteNumber();
        explicitWait(4);
        dueDiligencePage.verifyHeaderInfo(siteInfo2);
        dueDiligencePage.verifySiteInfoInProspectivePanel(siteInfo2,"Other");
        dueDiligencePage.verifySiteAttributesInProspectivePanel(siteInfo2);
        dueDiligencePage.clickOnEditProspectivePanel("Edit");
        explicitWait(4);
        dueDiligencePage.verifyDataInEditPanel(siteInfo2,"Other");
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1714956","1714959","1714961"})
    @Test(priority = 1, description = "Assign the DD site to a work group and a technician")
    public void DD_Prod_1714956() throws InterruptedException {
        AtuReports.setTestCaseId("1714956");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
       // loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(propertyProdDD);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        explicitWait(3);
        dueDiligencePage.clickOnActiveTab();
        String siteNumber = dueDiligencePage.LastSiteNumberCreated();
        dueDiligencePage.clickOnNewSite();
        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.searchDdSite(siteInfo1);
        dueDiligencePage.validateDataInTable(siteNumber, siteInfo1, "Unassigned");
        dueDiligencePage.clickOnToggleOption("Assign To", "New", "assignTo");
        String [] setAssignTechnicianAside_Prod=dueDiligencePage.setAssignTechnicianAside_Prod();
        explicitWait(3);
        dueDiligencePage.validateDataInTableProd(siteNumber, siteInfo1, "Assigned",setAssignTechnicianAside_Prod[1]);
        explicitWait(3);
        dueDiligencePage.clickOnToggleOption("Edit", "New", "reAssignTo");
        dueDiligencePage.verifyWorkGroupInEditAside_Prod(setAssignTechnicianAside_Prod[0], setAssignTechnicianAside_Prod[1]);
        dueDiligencePage.clickOnCancelEditAside();
        dueDiligencePage.clickOnToggleOption("Re-Assign To", "New", "reAssignTo");
        dueDiligencePage.verifyWorkgroupInAssignTechProd(setAssignTechnicianAside_Prod[0], setAssignTechnicianAside_Prod[1]);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1711951"})
    @Test(priority = 1, description = "Create a New prospective Site - Country is United States")
    public void DD_Prod_1711951() throws InterruptedException {
        AtuReports.setTestCaseId("1711951");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(propertyProdDD);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        explicitWait(3);
        dueDiligencePage.clickOnActiveTab();
        String siteNumber = dueDiligencePage.LastSiteNumberCreated();
        dueDiligencePage.clickOnNewSite();
        dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnCancelButton();
        dueDiligencePage.clickOnNewSite();
        dueDiligencePage.verifySiteValuesNotSaved("United States");
        String[] siteInfo2 = dueDiligencePage.enterNewSiteInfo("United States", "Address 730605", "city 730", "Alabama", "73060", "3", "5");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.validateDataInTable(siteNumber,siteInfo2,"Unassigned");
        dueDiligencePage.clickOnSiteNumber();
        explicitWait(4);
        dueDiligencePage.verifyHeaderInfo(siteInfo2);
        dueDiligencePage.verifySiteInfoInProspectivePanel(siteInfo2,"United States");
        dueDiligencePage.verifySiteAttributesInProspectivePanel(siteInfo2);
        dueDiligencePage.clickOnEditProspectivePanel("Edit");
        explicitWait(8);
        dueDiligencePage.verifyDataInEditPanel(siteInfo2,"United States");
        explicitWait(2);
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1711952"})
    @Test(priority = 1, description = "Create a New prospective Site - Country is Canada")
    public void DD_Prod_1711952() throws InterruptedException {
        AtuReports.setTestCaseId("1711952");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
       // loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(propertyProdDD);
        leftMenu.clickAndSwitchToLeftMenu("Due Diligence");
        explicitWait(3);
        dueDiligencePage.clickOnActiveTab();
        String siteNumber = dueDiligencePage.LastSiteNumberCreated();
        dueDiligencePage.clickOnNewSite();
        dueDiligencePage.enterNewSiteInfo("Canada", "Address 730935", "city 935", "Alberta", "73093", "4", "6");
        dueDiligencePage.clickOnCancelButton();
        dueDiligencePage.clickOnNewSite();
        dueDiligencePage.verifySiteValuesNotSaved("Canada");
        String[] siteInfo2 = dueDiligencePage.enterNewSiteInfo("Canada", "Address 730935", "city 935", "Alberta", "73093", "4", "6");
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.validateDataInTable(siteNumber,siteInfo2,"Unassigned");
        dueDiligencePage.clickOnSiteNumber();
        explicitWait(4);
        dueDiligencePage.verifyHeaderInfo(siteInfo2);
        dueDiligencePage.verifySiteInfoInProspectivePanel(siteInfo2,"Canada");
        dueDiligencePage.verifySiteAttributesInProspectivePanel(siteInfo2);
        dueDiligencePage.clickOnEditProspectivePanel("Edit");
        explicitWait(4);
        dueDiligencePage.verifyDataInEditPanel(siteInfo2,"Canada");
        explicitWait(2);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1751464"})
    @Test(priority = 1, description = "Create a Common Area OUTSIDE inspection for a DD Site")
    public void DD_1751464() {
        AtuReports.setTestCaseId("1751464");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        DueDiligencePage dueDiligencePage = getPageFactory().getPageObject(DueDiligencePage.class);
        dueDiligencePage.implicitWait();
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropAdam);
        leftMenu.clickAndSwitchToLeftMenu(leftMenuDueDiligence);
        explicitWait(3);
        dueDiligencePage.clickOnNewSite();
        String[] siteInfo1 = dueDiligencePage.enterNewSiteInfo(newSiteUSCountry, newSiteAddress, newSiteCity, newSiteStateAlabama, newSiteAlabamaZipCode, newSiteUnitNumber, newSiteCommonArea);
        dueDiligencePage.clickOnSubmitBtn();
        explicitWait(4);
        dueDiligencePage.isActiveTabSelected();
        dueDiligencePage.searchDdSite(siteInfo1);
        explicitWait(2);
        dueDiligencePage.selectActiveTabToggleOption(activeTabInspectionList);
        explicitWait(3);
        dueDiligencePage.createInspection(newInspectionTypeCommonArea, newInsCommonChecklistOutside, newInsCommonAreaInput);

    }

}
