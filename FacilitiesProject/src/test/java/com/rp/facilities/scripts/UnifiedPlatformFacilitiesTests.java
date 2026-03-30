package com.rp.facilities.scripts;

import com.rp.automation.framework.annotations.AzureTestCaseId;
import com.rp.automation.framework.reports.AtuReports;
import com.rp.facilities.base.BaseTest;
import com.rp.facilities.pages.*;
import org.testng.annotations.Test;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;
import java.util.Map;

import static com.rp.automation.framework.webdriver.Page.explicitWait;
import static com.rp.facilities.base.BasePage.ValidateData;

public class UnifiedPlatformFacilitiesTests extends BaseTest {

    public String levelProperty = "Property";
    public String unifiedPropertyAdam = "Adams Stations  (MN)";
    public String levelCompany = "Company";
    public String levelTemplate ="Template";
    public String templateName ="2020 Default Business Model - 4827218";
    public String unifiedPropertyShepard = "RPFShepard StationQ2 CLONE";
    public String unifiedPropertyShawStation = "RPFShaw StationQ2 CLONE";
    public String newFacilitiesShawStation = "RPFShaw StationQ2";
    public String apartmentInsConfigAutoApartment = "AutoApartment";
    public String apartmentInsConfigapt = "apt";
    public String apartmentAssignmentValueApartment = "Apartment";
    public String apartmentAssignmentValueUnitBed = "Unit/Bed";
    public String apartmentAssignmentValueBoth = "Both";
    public String checklistNameLightCheck = "Light Check Inspection";
    public String checkListNamePool = "Pool Inspection";
    public String checklistNamePay = "pay";
    public String buildingNo1 = "1";
    public String unitNo106 = "106 - NIta Hollier";
    public String frequencyDaily = "Daily";
    public String frequencyWeekly = "Weekly";
    public String frequencyYearly = "Yearly";
    public String frequencyMonthly = "Monthly";



    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2583247","2583319","2583396","2583305"})
    @Test(priority = 1, description = "Edit an existing service issue - Enable the 'Resident self-assist'")
    public void UnifiedFacilities_2583247() throws IOException {
        AtuReports.setTestCaseId("2583247");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.selectSettings();
        loginPage.clickFacilities();
        UnifiedPlatformFacilitiesPage unifiedPage = getPageFactory().getPageObject(UnifiedPlatformFacilitiesPage.class);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectManageSettingsLevel(levelProperty);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectProperty(unifiedPropertyAdam);
        explicitWait(3);
        unifiedPage.click(unifiedPage.facilitiesServiceIssues,"Clicked on Service issues");
        unifiedPage.enableResidentSelfAssistForServiceIssue("Cable TV does not work");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2583246"})
    @Test(priority = 1, description = "Create a service issue where resident self-assist is enabled")
    public void UnifiedFacilities_2583246() throws IOException {
        AtuReports.setTestCaseId("2583246");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.selectSettings();
        loginPage.clickFacilities();
        UnifiedPlatformFacilitiesPage unifiedPage = getPageFactory().getPageObject(UnifiedPlatformFacilitiesPage.class);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectManageSettingsLevel(levelProperty);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectProperty(unifiedPropertyAdam);
        explicitWait(3);
        unifiedPage.click(unifiedPage.facilitiesServiceIssues, "Clicked on Service issues");
        unifiedPage.createNewServiceIssue("Appliance", "Freezer", "3 - High","0","10");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2613061"})
    @Test(priority = 1, description = "Stale unit alert settings")
    public void UnifiedFacilities_2613061() throws IOException {
        AtuReports.setTestCaseId("2613061");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        UnifiedPlatformFacilitiesPage unifiedPage = getPageFactory().getPageObject(UnifiedPlatformFacilitiesPage.class);

        //Enabling the AI Flag on company level
        List<Map<String, Object>> dbFlagValues = enableOrDisableCompanyAIFlag(dueDiligence,"1");
        ValidateData("Validate whether Flag is enabled or not by retrieving value","true",dbFlagValues.get(0).get("FacilitiesStaffAiEnabled").toString());

        loginPage.Login();
        loginPage.selectSettings();
        loginPage.clickFacilities();

        //switch to company level
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectManageSettingsLevel(levelCompany);
        String level = unifiedPage.getSwitchLevelTxt();
        ValidateData("Validate whether we switched to company or Site level","My Company",level);

        //Verify Facilities option is available & Stale Unit alerts section
        unifiedPage.clickFacilitiesTile();

        //verify Field "Enable stale unit alert is visible or not
        String sectionPageTitle= unifiedPage.clickSideBarMenuItem("Facilities Options");
        ValidateData("verify user is landed on right module","Facilities Options",sectionPageTitle);

        //Validate Stale unit alert toggle is switch off by default,
        boolean visibility = unifiedPage.verifySectionAvailbility("Stale Unit Alerts");
        ValidateData("Verify whether section is displayed or not","true", String.valueOf(visibility));

        //validating stale unit alert settings when toggle is OFF & ON, Selecting a role & saving the settings
        unifiedPage.verifyStaleUnitSettings(dbFlagValues.get(0).get("StaleUnitAlertsEnabled").toString());
        String roleSelected = unifiedPage.selectStaleUnitRoles("Accountant");
        ValidateData("Verify which role is selected","Accountant",roleSelected);

        //disabling the toggle
        String toggleStatusValue = unifiedPage.unifiedSettingToggle("Enable stale unit alerts ");
        ValidateData("Verify toggle is in off status", "0", toggleStatusValue);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2701269","2701255","2701267","2701254"})
    @Test(priority = 1, description = "Disable the 'Include number of days a request is on hold in the total number of days when completing a service request' toggle")
    public void UnifiedFacilities_2701269() throws IOException {
        AtuReports.setTestCaseId("2701269");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        UnifiedPlatformFacilitiesPage unifiedPage = getPageFactory().getPageObject(UnifiedPlatformFacilitiesPage.class);

        //Enable include number of days toggle via DB
        srIncludeNoOfDaysToggleUpdate(serverDetails1);

        loginPage.Login();
        loginPage.selectSettings();

        //switch to site level
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectManageSettingsLevel(levelProperty);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectProperty(unifiedPropertyAdam);
        String level = unifiedPage.getSwitchLevelTxt();
        ValidateData("Validate whether we switched to company or Site level","Adams Stations (MN)",level);
        unifiedPage.clickFacilitiesTile();

        //verify Field "Enable stale unit alert is visible or not
        String sectionPageTitle = unifiedPage.clickSideBarMenuItem("Service Requests");
        ValidateData("verify user is landed on right module", "Service Requests", sectionPageTitle);

        //validating toggle status whether it is disabled or not
        String toggleStatus= unifiedPage.unifiedSettingIncludeNoOfDaysSRToggle("1");
        ValidateData("verify the toggle is disabled", "0", toggleStatus);

        //Switching ON the toggle - TC: 2701267
        loginPage.refresh();
        String sectionPageTitle1 = unifiedPage.clickSideBarMenuItem("Service Requests");
        ValidateData("verify user is landed on right module", "Service Requests", sectionPageTitle1);

        String toggleStatus1 = unifiedPage.unifiedSettingToggle("Include number of days a request is on hold in the total number of days when completing a service request ");
        ValidateData("verify the toggle is enabled", "1", toggleStatus1);

        System.out.println("********************TC_2701255 ==> Starts Here***********");

        //Check whether toggle is enabled/disabled
        srIncludeNoOfDaysToggleUpdate(unifiedTemplateSite);

        //Switching to template level
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectManageSettingsLevel(levelTemplate);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectProperty(templateName);
        String level1 = unifiedPage.getSwitchLevelTxt();
        ValidateData("Validate whether we switched to company or Site level",templateName,level1);

        //verify user is landed on the Service Request module
        String sectionPageTitleInTemplate = unifiedPage.clickSideBarMenuItem("Service Requests");
        ValidateData("verify user is landed on right module", "Service Requests", sectionPageTitleInTemplate);

        //validating toggle status whether is disabled or not
        String toggleStatus2 = unifiedPage.unifiedSettingIncludeNoOfDaysSRToggle("1");
        ValidateData("verify the toggle is disabled", "0", toggleStatus2);

        //Click on the global link & update sites which we don't want to this toggle as enabled
        unifiedPage.getSectionSettingGlobalLink("Include number of days a request is on hold in the total number of days when completing a service request ");
        String toggleValue = unifiedPage.asideGlobalPanelToggleStatus("Include number of days a request is on hold in the total number of days when completing a service request ");
        ValidateData("verify toggle status value in aside panel section", "0", toggleValue);

        unifiedPage.globalAsidePanelScreen(List.of(unifiedPropertyAdam));

        List<Map<String, Object>> site1ToggleStatus = unifiedSettingSRToggleStatus(serverDetails1);
        ValidateData("validate toggle in this site selected", "false", site1ToggleStatus.get(0).get("includeOnHoldTimesFromDaysOpen").toString());

        System.out.println("******************** TC : 2701254 Starts *********");

        loginPage.refresh();
        String sectionPageTitle5 = unifiedPage.clickSideBarMenuItem("Service Requests");
        ValidateData("verify user is landed on right module", "Service Requests", sectionPageTitle5);

        //validating toggle status whether is disabled or not
        String toggleStatus4 = unifiedPage.unifiedSettingIncludeNoOfDaysSRToggle("0");
        ValidateData("verify the toggle is disabled", "1", toggleStatus4);

        //Click on the global link & update sites which we don't want to this toggle as enabled
        unifiedPage.getSectionSettingGlobalLink("Include number of days a request is on hold in the total number of days when completing a service request ");
        String toggleValue5 = unifiedPage.asideGlobalPanelToggleStatus("Include number of days a request is on hold in the total number of days when completing a service request ");
        ValidateData("verify toggle status value in aside panel section", "1", toggleValue5);

        unifiedPage.globalAsidePanelScreen(List.of(unifiedPropertyAdam));

        List<Map<String, Object>> site1ToggleStatus5 = unifiedSettingSRToggleStatus(serverDetails1);
        ValidateData("validate toggle in this site selected", "true", site1ToggleStatus5.get(0).get("includeOnHoldTimesFromDaysOpen").toString());

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2580439"})
    @Test(priority = 1, description = "Update Service Issue on Edit aside & validate all the updated fields in the aside panel")
    public void UnifiedFacilities_2580439() throws IOException {
        AtuReports.setTestCaseId("2580439");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        UnifiedPlatformFacilitiesPage unifiedPage = getPageFactory().getPageObject(UnifiedPlatformFacilitiesPage.class);

        loginPage.Login();
        loginPage.selectSettings();

        //switch to site level
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectManageSettingsLevel(levelProperty);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectProperty(unifiedPropertyAdam);
        String level1 = unifiedPage.getSwitchLevelTxt();
        ValidateData("Validate whether we switched to company or Site level","Adams Stations (MN)",level1);

        unifiedPage.clickFacilitiesTile();

        //verify Field "Enable stale unit alert is visible or not
        String sectionPageTitle = unifiedPage.clickSideBarMenuItem("Service Issues");
        ValidateData("verify user is landed on right module", "Service Issues", sectionPageTitle);

        String serviceIssueName = unifiedPage.createServiceIssue("Appliance", "Freezer", "3 - High", "0", "10");
        System.out.println(serviceIssueName);
        unifiedPage.searchServiceIssue(serviceIssueName);

        //updating the fields in Service issue aside panel -
        unifiedPage.updateServiceIssue("4 - Medium","","","1","1","Misc freezer part","1");

        //verify updated values for a service issue
        String sectionPageTitle2 = unifiedPage.clickSideBarMenuItem("Service Issues");
        ValidateData("verify user is landed on right module", "Service Issues", sectionPageTitle2);

        unifiedPage.searchServiceIssue(serviceIssueName);
        Map<String,String> fetchedUpdatedValInAsidePanel= unifiedPage.validateFieldsOnServiceIssueAsidePanel();

        ValidateData("Validate priority field","4 - Medium",fetchedUpdatedValInAsidePanel.get("priority"));
        ValidateData("Validate HSWIssueToggleStatus field","0",fetchedUpdatedValInAsidePanel.get("HSWIssueToggleStatus"));
        ValidateData("Validate HWSIssueType field","[None]",fetchedUpdatedValInAsidePanel.get("HWSIssueType"));
        ValidateData("Validate completionTimeHours field","1",fetchedUpdatedValInAsidePanel.get("completionTimeHours"));
        ValidateData("Validate completionTimeMinutes field","1",fetchedUpdatedValInAsidePanel.get("completionTimeMinutes"));
        ValidateData("Validate equipmentNeededValue field","Misc freezer part",fetchedUpdatedValInAsidePanel.get("equipmentNeededValue"));
        ValidateData("Validate includeSRChecklistToggleValue field","1",fetchedUpdatedValInAsidePanel.get("includeSRChecklistToggleValue"));

        //updating priority in service issue
        unifiedPage.updateServiceIssue("","1","Mold/ water infiltration","","","","");
        String sectionPageTitle1 = unifiedPage.clickSideBarMenuItem("Service Issues");
        ValidateData("verify user is landed on right module", "Service Issues", sectionPageTitle1);

        unifiedPage.searchServiceIssue(serviceIssueName);
        Map<String,String> updatedPriorityVal= unifiedPage.validateFieldsOnServiceIssueAsidePanel();
        ValidateData("Validate HSWIssueToggleStatus field","1",updatedPriorityVal.get("HSWIssueToggleStatus"));
        ValidateData("Validate HWSIssueType field","Mold/ water infiltration",updatedPriorityVal.get("HWSIssueType"));
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2701729","2701735","2701731"})
    @Test(priority = 1, description = "[Site Level] Change the 'Assign To' of an apartment template to 'Both' of existing template")
    public void UnifiedFacilities_2701729() throws IOException {
        AtuReports.setTestCaseId("2701729");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.selectSettings();
        loginPage.clickFacilities();
        UnifiedPlatformFacilitiesPage unifiedPage = getPageFactory().getPageObject(UnifiedPlatformFacilitiesPage.class);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectManageSettingsLevel(levelProperty);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectProperty(unifiedPropertyShepard);
        explicitWait(5);
        unifiedPage.jsScroll(unifiedPage.facilitiesApartmentInspectionConfiguration);
        explicitWait(3);
        unifiedPage.click(unifiedPage.facilitiesApartmentInspectionConfiguration, " Apartment Inspection Configuration");
        explicitWait(5);
        unifiedPage.click(unifiedPage.facilitiesApartmentInspectionConfigurationDropdown," Apartment Inspection Configuration dropdown");
        unifiedPage.selectConfigByText(apartmentInsConfigAutoApartment);
        unifiedPage.click(unifiedPage.facilitiesApartmentInspConfigApplyBtn," Apply button");
        unifiedPage.getFirstSelectedOptionFromDropdown(unifiedPage.facilitiesApartmentInspectionConfigurationDropdown, apartmentInsConfigAutoApartment);
        unifiedPage.moveToElement(unifiedPage.apartmentInsChecklistConfignameColumn);
        unifiedPage.scrollToBottomOfPage();
        unifiedPage.verifyApartmentInspChecklistConfigurationName(apartmentInsConfigAutoApartment, apartmentInsConfigAutoApartment);
        unifiedPage.clickPencilByChecklistAndAssignTo(checklistNameLightCheck,apartmentAssignmentValueApartment);
        explicitWait(10);
        unifiedPage.validateChecklistDetailsFromEditPanel("Configuration Name", apartmentInsConfigAutoApartment);
        unifiedPage.validateChecklistDetailsFromEditPanel("Checklist Name", checklistNameLightCheck);
        unifiedPage.validateChecklistDetailsFromEditPanel("Assign To", apartmentAssignmentValueApartment);
        unifiedPage.selectApartmentEditAssignToValue(apartmentAssignmentValueBoth);
        unifiedPage.click(unifiedPage.apartmentInsChecklistEditFormSaveBtn," Edit Cheklist Panel Save button");
        explicitWait(7);
        unifiedPage.refresh();
        unifiedPage.click(unifiedPage.facilitiesApartmentInspectionConfigurationDropdown," Apartment Inspection Configuration dropdown");
        unifiedPage.selectConfigByText(apartmentInsConfigAutoApartment);
        unifiedPage.click(unifiedPage.facilitiesApartmentInspConfigApplyBtn," Apply button");
        unifiedPage.getFirstSelectedOptionFromDropdown(unifiedPage.facilitiesApartmentInspectionConfigurationDropdown, apartmentInsConfigAutoApartment);
        unifiedPage.moveToElement(unifiedPage.apartmentInsChecklistConfignameColumn);
        unifiedPage.scrollToBottomOfPage();
        explicitWait(5);
        unifiedPage.getAssignToForChecklist(apartmentAssignmentValueBoth, checklistNameLightCheck);
        explicitWait(5);
        unifiedPage.clickPencilByChecklistAndAssignTo(checklistNameLightCheck,apartmentAssignmentValueBoth);
        explicitWait(5);
        unifiedPage.validateChecklistDetailsFromEditPanel("Configuration Name", apartmentInsConfigAutoApartment);
        unifiedPage.validateChecklistDetailsFromEditPanel("Checklist Name", checklistNameLightCheck);
        unifiedPage.validateChecklistDetailsFromEditPanel("Assign To", apartmentAssignmentValueBoth);
        unifiedPage.selectApartmentEditAssignToValue(apartmentAssignmentValueUnitBed);
        unifiedPage.click(unifiedPage.apartmentInsChecklistEditFormSaveBtn," Edit Cheklist Panel Save button");
        explicitWait(7);
        unifiedPage.refresh();
        unifiedPage.click(unifiedPage.facilitiesApartmentInspectionConfigurationDropdown," Apartment Inspection Configuration dropdown");
        unifiedPage.selectConfigByText(apartmentInsConfigAutoApartment);
        unifiedPage.click(unifiedPage.facilitiesApartmentInspConfigApplyBtn," Apply button");
        unifiedPage.getFirstSelectedOptionFromDropdown(unifiedPage.facilitiesApartmentInspectionConfigurationDropdown, apartmentInsConfigAutoApartment);
        unifiedPage.moveToElement(unifiedPage.apartmentInsChecklistConfignameColumn);
        unifiedPage.scrollToBottomOfPage();
        explicitWait(5);
        unifiedPage.getAssignToForChecklist(apartmentAssignmentValueUnitBed, checklistNameLightCheck);

        explicitWait(5);
        unifiedPage.clickPencilByChecklistAndAssignTo(checklistNameLightCheck,apartmentAssignmentValueUnitBed);
        explicitWait(5);
        unifiedPage.validateChecklistDetailsFromEditPanel("Configuration Name", apartmentInsConfigAutoApartment);
        unifiedPage.validateChecklistDetailsFromEditPanel("Checklist Name", checklistNameLightCheck);
        unifiedPage.validateChecklistDetailsFromEditPanel("Assign To", apartmentAssignmentValueUnitBed);
        unifiedPage.selectApartmentEditAssignToValue(apartmentAssignmentValueApartment);
        unifiedPage.click(unifiedPage.apartmentInsChecklistEditFormSaveBtn," Edit Cheklist Panel Save button");
        explicitWait(7);
        unifiedPage.getAssignToForChecklist(apartmentAssignmentValueApartment, checklistNameLightCheck);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2703655","2703657","2703656"})
    @Test(priority = 1, description = "[Site Level] Create an apartment template where the ‘Assign To’ field is set to ‘Both.’")
    public void UnifiedFacilities_2703655() throws IOException {
        AtuReports.setTestCaseId("2703655");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.selectSettings();
        loginPage.clickFacilities();
        UnifiedPlatformFacilitiesPage unifiedPage = getPageFactory().getPageObject(UnifiedPlatformFacilitiesPage.class);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectManageSettingsLevel(levelProperty);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectProperty(unifiedPropertyShepard);
        explicitWait(5);
        unifiedPage.jsScroll(unifiedPage.facilitiesApartmentInspectionConfiguration);
        explicitWait(3);
        unifiedPage.click(unifiedPage.facilitiesApartmentInspectionConfiguration, " Apartment Inspection Configuration");
        explicitWait(5);
        unifiedPage.moveToElement(unifiedPage.apartmentInsConifgurationBtn);
        String cofigNameApartment = unifiedPage.createNewConfiguration(apartmentAssignmentValueApartment);
        unifiedPage.searchServiceIssue(cofigNameApartment);
        explicitWait(5);
        unifiedPage.validateInspectionConfigurationName(cofigNameApartment);
        unifiedPage.refresh();
        explicitWait(5);
        unifiedPage.selectConfigByText(cofigNameApartment);
        unifiedPage.click(unifiedPage.facilitiesApartmentInspConfigApplyBtn," Apply button");
        unifiedPage.getFirstSelectedOptionFromDropdown(unifiedPage.facilitiesApartmentInspectionConfigurationDropdown, cofigNameApartment);
        unifiedPage.scrollToBottomOfPage();
        unifiedPage.click(unifiedPage.apartmentInsChecklistBtn," Cheklist button");
        unifiedPage.selectCreatedNewConfigurationName(cofigNameApartment);
        unifiedPage.selectCreatedNewCheklList(checklistNameLightCheck);
        unifiedPage.selectApartmentEditAssignToValue(apartmentAssignmentValueApartment);
        unifiedPage.click(unifiedPage.apartmentInsChecklistEditFormSaveBtn," Create new Cheklist Panel Save button");
        unifiedPage.getAssignToForChecklist(apartmentAssignmentValueApartment, checklistNameLightCheck);
        explicitWait(7);

        unifiedPage.moveToElement(unifiedPage.apartmentInsConifgurationBtn);
        String cofigNameBoth = unifiedPage.createNewConfiguration(apartmentAssignmentValueBoth);
        unifiedPage.searchServiceIssue(cofigNameBoth);
        explicitWait(5);
        unifiedPage.validateInspectionConfigurationName(cofigNameBoth);
        unifiedPage.refresh();
        explicitWait(10);
        unifiedPage.selectConfigByText(cofigNameBoth);
        unifiedPage.click(unifiedPage.facilitiesApartmentInspConfigApplyBtn," Apply button");
        unifiedPage.getFirstSelectedOptionFromDropdown(unifiedPage.facilitiesApartmentInspectionConfigurationDropdown, cofigNameBoth);
        unifiedPage.scrollToBottomOfPage();
        unifiedPage.click(unifiedPage.apartmentInsChecklistBtn," Cheklist button");
        unifiedPage.selectCreatedNewConfigurationName(cofigNameBoth);
        unifiedPage.selectCreatedNewCheklList(checklistNameLightCheck);
        unifiedPage.selectApartmentEditAssignToValue(apartmentAssignmentValueBoth);
        unifiedPage.click(unifiedPage.apartmentInsChecklistEditFormSaveBtn," Create new Cheklist Panel Save button");
        unifiedPage.getAssignToForChecklist(apartmentAssignmentValueBoth, checklistNameLightCheck);
        explicitWait(7);

        unifiedPage.moveToElement(unifiedPage.apartmentInsConifgurationBtn);
        String cofigNameUnitBed = unifiedPage.createNewConfiguration(apartmentAssignmentValueUnitBed);
        unifiedPage.searchServiceIssue(cofigNameUnitBed);
        explicitWait(5);
        unifiedPage.validateInspectionConfigurationName(cofigNameUnitBed);
        unifiedPage.refresh();
        explicitWait(5);
        unifiedPage.selectConfigByText(cofigNameUnitBed);
        unifiedPage.click(unifiedPage.facilitiesApartmentInspConfigApplyBtn," Apply button");
        unifiedPage.getFirstSelectedOptionFromDropdown(unifiedPage.facilitiesApartmentInspectionConfigurationDropdown, cofigNameUnitBed);
        unifiedPage.scrollToBottomOfPage();
        unifiedPage.click(unifiedPage.apartmentInsChecklistBtn," Cheklist button");
        unifiedPage.selectCreatedNewConfigurationName(cofigNameUnitBed);
        unifiedPage.selectCreatedNewCheklList(checklistNameLightCheck);
        unifiedPage.selectApartmentEditAssignToValue(apartmentAssignmentValueUnitBed);
        unifiedPage.click(unifiedPage.apartmentInsChecklistEditFormSaveBtn," Create new Cheklist Panel Save button");
        unifiedPage.getAssignToForChecklist(apartmentAssignmentValueUnitBed, checklistNameLightCheck);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2708592"})
    @Test(priority = 1, description = "[Site Level - Bulk Edit] Change the 'Assign To' of an apartment template to 'Both' of existing template")
    public void UnifiedFacilities_2708592() throws IOException {
        AtuReports.setTestCaseId("2708592");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.selectSettings();
        loginPage.clickFacilities();
        UnifiedPlatformFacilitiesPage unifiedPage = getPageFactory().getPageObject(UnifiedPlatformFacilitiesPage.class);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectManageSettingsLevel(levelProperty);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectProperty(unifiedPropertyShepard);
        explicitWait(5);
        unifiedPage.jsScroll(unifiedPage.facilitiesApartmentInspectionConfiguration);
        explicitWait(3);
        unifiedPage.click(unifiedPage.facilitiesApartmentInspectionConfiguration, " Apartment Inspection Configuration");
        explicitWait(5);
        unifiedPage.selectConfigByText(apartmentInsConfigapt);
        unifiedPage.click(unifiedPage.facilitiesApartmentInspConfigApplyBtn," Apply button");
        unifiedPage.getFirstSelectedOptionFromDropdown(unifiedPage.facilitiesApartmentInspectionConfigurationDropdown,apartmentInsConfigapt);
        unifiedPage.moveToElement(unifiedPage.apartmentInsChecklistConfignameColumn);
        unifiedPage.scrollToBottomOfPage();
        unifiedPage.verifyApartmentInspChecklistConfigurationName(apartmentInsConfigapt, apartmentInsConfigapt);
        unifiedPage.selectApartmentCheckboxesByChecklistNames(apartmentAssignmentValueApartment, checkListNamePool,checklistNamePay);
        unifiedPage.click(unifiedPage.apartmentInsChecklistBulkEditBtn," Bulk Edit button");
        explicitWait(5);
        unifiedPage.click(unifiedPage.apartmentInsChecklistBulkEditCheckbox," Bulk Edit checkbox");
        unifiedPage.selectApartmentEditAssignToValue(apartmentAssignmentValueBoth);
        unifiedPage.click(unifiedPage.apartmentInsChecklistBulkEditUpdateBtn," Bulk Edit Update button");
        explicitWait(7);
        unifiedPage.getAssignToForChecklist(apartmentAssignmentValueBoth,checkListNamePool);
        unifiedPage.getAssignToForChecklist(apartmentAssignmentValueBoth,checklistNamePay);
        explicitWait(5);
        unifiedPage.refresh();

        explicitWait(5);
        unifiedPage.selectConfigByText(apartmentInsConfigapt);
        unifiedPage.click(unifiedPage.facilitiesApartmentInspConfigApplyBtn," Apply button");
        unifiedPage.getFirstSelectedOptionFromDropdown(unifiedPage.facilitiesApartmentInspectionConfigurationDropdown,apartmentInsConfigapt);
        unifiedPage.moveToElement(unifiedPage.apartmentInsChecklistConfignameColumn);
        unifiedPage.scrollToBottomOfPage();
        unifiedPage.verifyApartmentInspChecklistConfigurationName(apartmentInsConfigapt, apartmentInsConfigapt);
        unifiedPage.selectApartmentCheckboxesByChecklistNames(apartmentAssignmentValueBoth,checkListNamePool,checklistNamePay);
        unifiedPage.click(unifiedPage.apartmentInsChecklistBulkEditBtn," Bulk Edit button");
        explicitWait(5);
        unifiedPage.click(unifiedPage.apartmentInsChecklistBulkEditCheckbox," Bulk Edit checkbox");
        unifiedPage.selectApartmentEditAssignToValue(apartmentAssignmentValueApartment);
        unifiedPage.click(unifiedPage.apartmentInsChecklistBulkEditUpdateBtn," Bulk Edit Update button");
        explicitWait(7);
        unifiedPage.getAssignToForChecklist(apartmentAssignmentValueApartment,checkListNamePool);
        unifiedPage.getAssignToForChecklist(apartmentAssignmentValueApartment,checklistNamePay);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2729150"})
    @Test(priority = 1, description = "[Unified Settings Site Level] Disable a technician assigned to canceled recurring inspections that use the new daily frequency pattern")
    public void UnifiedFacilities_2729150() throws IOException, ParseException, InterruptedException {
        AtuReports.setTestCaseId("2729150");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        String homeTab = loginPage.homeTabHandle();

        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspectionWithSpecificWgp("Unit Inspection", "Inspection", cheklistNamePay, buildingNo1, unitNo106, frequencyDaily, workGroupMainTech2, technicianNagarjuna);
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectCheckbox(insNumber);
        inspectionsPage.clickBulkCancel();
        inspectionsPage.clickBulkCancelAllOccureneceInspection();
        loginPage.switchToNewTab(homeTab);
        explicitWait(3);
        loginPage.selectSettings();
        explicitWait(5);
        loginPage.clickFacilities();
        explicitWait(3);
        UnifiedPlatformFacilitiesPage unifiedPage = getPageFactory().getPageObject(UnifiedPlatformFacilitiesPage.class);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectManageSettingsLevel(levelProperty);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectProperty(unifiedPropertyAdam);
        explicitWait(5);
        unifiedPage.click(unifiedPage.facilitiesTechAndWorkGroupsTab, " Technicians and Workgroups/skills tab");
        explicitWait(5);
        unifiedPage.showAllColumns();
        unifiedPage.sendKeys(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianSearchBox,technicianNagarjuna," Search technician");
        explicitWait(3);
        unifiedPage.TechniciansPageSaveBtn();
        unifiedPage.jsClick(unifiedPage.facilitiesTechAndWorkGroupsTabFirstTechnicianToggleBtn," Technician Enable toggle button");
        explicitWait(3);
        unifiedPage.jsClick(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianPecnilIcon," Technician Pecnil Icon");
        explicitWait(3);
        unifiedPage.jsClick(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianEditToggleBtn," Technician Enable toggle button");
        explicitWait(3);
        unifiedPage.click(unifiedPage.serviceIssuesEditPanelSaveBtn, " Save button");
        explicitWait(2);
        unifiedPage.unifiedToastMessage("The Data Was Saved Successfully.");
        explicitWait(4);
        unifiedPage.refresh();
        explicitWait(5);
        unifiedPage.showAllColumns();
        unifiedPage.sendKeys(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianSearchBox,technicianNagarjuna," Search technician");
        explicitWait(3);
        unifiedPage.jsClick(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianPecnilIcon," Technician Pencil Icon ");
        explicitWait(3);
        String enableResidentInputValue = unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianEditToggleInput.getDomAttribute("value");
        boolean isDisabled = !"1".equals(enableResidentInputValue);
        unifiedPage.ValidateContainsData("Verified Enable Resident Self-Assist is turned OFF","true",String.valueOf(isDisabled));
        explicitWait(3);
        unifiedPage.jsClick(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianEditToggleBtn," Technician Enable toggle button");
        explicitWait(2);
        unifiedPage.click(unifiedPage.serviceIssuesEditPanelSaveBtn, " Save button");
        explicitWait(2);
       unifiedPage.unifiedToastMessage("The Data Was Saved Successfully.");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2729172"})
    @Test(priority = 1, description = "[Unified Settings Company Level] Disable a technician assigned to canceled recurring inspections that use the new daily weekly pattern")
    public void UnifiedFacilities_2729172() throws IOException, ParseException, InterruptedException {
        AtuReports.setTestCaseId("2729172");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        UnifiedPlatformFacilitiesPage unifiedPage = getPageFactory().getPageObject(UnifiedPlatformFacilitiesPage.class);

        String homeTab = loginPage.homeTabHandle();

        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspectionWithSpecificWgp("Unit Inspection", "Inspection", cheklistNamePay, buildingNo1, unitNo106, frequencyWeekly, workGroupMainTech2, technicianNagarjuna);
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectCheckbox(insNumber);
        inspectionsPage.clickBulkCancel();
        inspectionsPage.clickBulkCancelAllOccureneceInspection();
        loginPage.switchToNewTab(homeTab);
        explicitWait(3);
        loginPage.selectSettings();
        loginPage.clickFacilities();
        //switch to company level
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectManageSettingsLevel(levelCompany);
        String level = unifiedPage.getSwitchLevelTxt();
        ValidateData("Validate whether we switched to company or Site level","My Company",level);

        unifiedPage.clickFacilitiesTile();

        explicitWait(5);
        unifiedPage.click(unifiedPage.companyLevelTechniciansSideMenu," Technicians tab");
        explicitWait(30);
        unifiedPage.showAllColumns();
        unifiedPage.sendKeys(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianSearchBox,technicianNagarjuna," Search technician");
        explicitWait(3);
        unifiedPage.TechniciansPageSaveBtn();
        unifiedPage.jsClick(unifiedPage.facilitiesTechAndWorkGroupsTabFirstTechnicianToggleBtn," Technician Enable toggle button");
        explicitWait(3);
        unifiedPage.jsClick(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianPecnilIcon," Technician Pecnil Icon");
        explicitWait(3);
        unifiedPage.jsClick(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianEditToggleBtn," Technician Enable toggle button");
        explicitWait(3);
        unifiedPage.click(unifiedPage.serviceIssuesEditPanelSaveBtn, " Save button");
        explicitWait(2);
        unifiedPage.unifiedToastMessage("The Data Was Saved Successfully.");
        explicitWait(30);
        unifiedPage.refresh();
        explicitWait(5);
        unifiedPage.showAllColumns();
        unifiedPage.sendKeys(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianSearchBox,technicianNagarjuna," Search technician");
        explicitWait(3);
        unifiedPage.jsClick(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianPecnilIcon," Technician Pencil Icon ");
        explicitWait(3);
        String enableResidentInputValue = unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianEditToggleInput.getDomAttribute("value");
        boolean isDisabled = !"1".equals(enableResidentInputValue);
        unifiedPage.ValidateContainsData("Verified Enable Resident Self-Assist is turned OFF","true",String.valueOf(isDisabled));
        explicitWait(3);
        unifiedPage.jsClick(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianEditToggleBtn," Technician Enable toggle button");
        explicitWait(2);
        unifiedPage.click(unifiedPage.serviceIssuesEditPanelSaveBtn, " Save button");
        explicitWait(2);
       unifiedPage.unifiedToastMessage("The Data Was Saved Successfully.");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2729180"})
    @Test(priority = 1, description = "[Unified Settings Company Level] Disable a technician assigned to canceled recurring inspections that use the new yearly frequency pattern")
    public void UnifiedFacilities_2729180() throws IOException, ParseException, InterruptedException {
        AtuReports.setTestCaseId("2729180");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        explicitWait(5);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        UnifiedPlatformFacilitiesPage unifiedPage = getPageFactory().getPageObject(UnifiedPlatformFacilitiesPage.class);

        String homeTab = loginPage.homeTabHandle();

        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspectionWithSpecificWgp("Unit Inspection", "Inspection", cheklistNamePay, buildingNo1, unitNo106, frequencyYearly, workGroupMainTech2, technicianNagarjuna);
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectCheckbox(insNumber);
        inspectionsPage.clickBulkCancel();
        inspectionsPage.clickBulkCancelAllOccureneceInspection();
        loginPage.switchToNewTab(homeTab);
        explicitWait(3);
        loginPage.selectSettings();
        loginPage.clickFacilities();
        //switch to company level
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectManageSettingsLevel(levelCompany);
        String level = unifiedPage.getSwitchLevelTxt();
        ValidateData("Validate whether we switched to company or Site level","My Company",level);

        unifiedPage.clickFacilitiesTile();

        explicitWait(5);
        unifiedPage.click(unifiedPage.companyLevelTechniciansSideMenu," Technicians tab");
        explicitWait(30);
        unifiedPage.showAllColumns();
        unifiedPage.sendKeys(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianSearchBox,technicianNagarjuna," Search technician");
        explicitWait(3);
        unifiedPage.TechniciansPageSaveBtn();
        unifiedPage.jsClick(unifiedPage.facilitiesTechAndWorkGroupsTabFirstTechnicianToggleBtn," Technician Enable toggle button");
        explicitWait(3);
        unifiedPage.jsClick(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianPecnilIcon," Technician Pecnil Icon");
        explicitWait(3);
        unifiedPage.jsClick(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianEditToggleBtn," Technician Enable toggle button");
        explicitWait(3);
        unifiedPage.click(unifiedPage.serviceIssuesEditPanelSaveBtn, " Save button");
        explicitWait(2);
        unifiedPage.unifiedToastMessage("The Data Was Saved Successfully.");
        explicitWait(26);
        unifiedPage.refresh();
        explicitWait(5);
        unifiedPage.showAllColumns();
        unifiedPage.sendKeys(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianSearchBox,technicianNagarjuna," Search technician");
        explicitWait(3);
        unifiedPage.jsClick(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianPecnilIcon," Technician Pencil Icon ");
        explicitWait(3);
        String enableResidentInputValue = unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianEditToggleInput.getDomAttribute("value");
        boolean isDisabled = !"1".equals(enableResidentInputValue);
        unifiedPage.ValidateContainsData("Verified Enable Resident Self-Assist is turned OFF","true",String.valueOf(isDisabled));
        explicitWait(3);
        unifiedPage.jsClick(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianEditToggleBtn," Technician Enable toggle button");
        explicitWait(2);
        unifiedPage.click(unifiedPage.serviceIssuesEditPanelSaveBtn, " Save button");
        explicitWait(2);
        unifiedPage.unifiedToastMessage("The Data Was Saved Successfully.");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2729175"})
    @Test(priority = 1, description = "[Unified Settings Site Level] Disable a technician assigned to canceled recurring inspections that use the new monthly frequency pattern")
    public void UnifiedFacilities_2729175() throws IOException, ParseException, InterruptedException {
        AtuReports.setTestCaseId("2729175");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        String homeTab = loginPage.homeTabHandle();

        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Inspections");
        inspectionsPage.createInspectionWithSpecificWgp("Unit Inspection", "Inspection", cheklistNamePay, buildingNo1, unitNo106, frequencyMonthly, workGroupMainTech2, technicianNagarjuna);
        inspectionsPage.clickToast();
        explicitWait(3);
        String insNumber=inspectionsPage.requestNumber();
        inspectionsPage.clickHeaderLink();
        inspectionsPage.selectCheckbox(insNumber);
        inspectionsPage.clickBulkCancel();
        inspectionsPage.clickBulkCancelAllOccureneceInspection();
        loginPage.switchToNewTab(homeTab);
        explicitWait(3);
        loginPage.selectSettings();
        explicitWait(5);
        loginPage.clickFacilities();
        explicitWait(3);
        UnifiedPlatformFacilitiesPage unifiedPage = getPageFactory().getPageObject(UnifiedPlatformFacilitiesPage.class);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectManageSettingsLevel(levelProperty);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectProperty(unifiedPropertyAdam);
        explicitWait(5);
        unifiedPage.click(unifiedPage.facilitiesTechAndWorkGroupsTab, " Technicians and Workgroups/skills tab");
        explicitWait(5);
        unifiedPage.showAllColumns();
        unifiedPage.sendKeys(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianSearchBox,technicianNagarjuna," Search technician");
        explicitWait(3);
        unifiedPage.TechniciansPageSaveBtn();
        unifiedPage.jsClick(unifiedPage.facilitiesTechAndWorkGroupsTabFirstTechnicianToggleBtn," Technician Enable toggle button");
        explicitWait(3);
        unifiedPage.jsClick(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianPecnilIcon," Technician Pecnil Icon");
        explicitWait(3);
        unifiedPage.jsClick(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianEditToggleBtn," Technician Enable toggle button");
        explicitWait(3);
        unifiedPage.click(unifiedPage.serviceIssuesEditPanelSaveBtn, " Save button");
        explicitWait(2);
        unifiedPage.unifiedToastMessage("The Data Was Saved Successfully.");
        explicitWait(4);
        unifiedPage.refresh();
        explicitWait(5);
        unifiedPage.showAllColumns();
        unifiedPage.sendKeys(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianSearchBox,technicianNagarjuna," Search technician");
        explicitWait(4);
        unifiedPage.jsClick(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianPecnilIcon," Technician Pencil Icon ");
        explicitWait(3);
        String enableResidentInputValue = unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianEditToggleInput.getDomAttribute("value");
        boolean isDisabled = !"1".equals(enableResidentInputValue);
        unifiedPage.ValidateContainsData("Verified Enable Resident Self-Assist is turned OFF","true",String.valueOf(isDisabled));
        explicitWait(3);
        unifiedPage.jsClick(unifiedPage.facilitiesTechAndWorkGroupsTabTechnicianEditToggleBtn," Technician Enable toggle button");
        explicitWait(2);
        unifiedPage.click(unifiedPage.serviceIssuesEditPanelSaveBtn, " Save button");
        explicitWait(2);
       unifiedPage.unifiedToastMessage("The Data Was Saved Successfully.");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063435"})
    @Test(priority = 2, description = "Create a new asset color")
    public void UnifiedFacilities_1063435() throws IOException {
        AtuReports.setTestCaseId("1063435");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        String homeTab = loginPage.homeTabHandle();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        String newFacilitiesTab = loginPage.homeTabHandle();
        explicitWait(5);
        loginPage.switchToNewTab(homeTab);
        loginPage.selectSettings();
        loginPage.clickFacilities();
        UnifiedPlatformFacilitiesPage unifiedPage = getPageFactory().getPageObject(UnifiedPlatformFacilitiesPage.class);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectManageSettingsLevel(levelProperty);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectProperty(unifiedPropertyAdam);
        explicitWait(3);
        unifiedPage.jsScroll(unifiedPage.facilitiesAssetsTab);
        explicitWait(3);
        unifiedPage.click(unifiedPage.facilitiesAssetsTab, " Assets tab");
        explicitWait(5);
        unifiedPage.jsScroll(unifiedPage.facilitiesAssetsColorsBtn);
        explicitWait(2);
        unifiedPage.click(unifiedPage.facilitiesAssetsColorsBtn, " Assets colors button");
        explicitWait(5);
        String colorName = unifiedPage.getAssetColor();
        loginPage.switchToNewTab(newFacilitiesTab);
        explicitWait(5);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        explicitWait(3);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        explicitWait(5);
        assetPage.click(assetPage.newAssetButton, " New Assets Button");
        explicitWait(3);
        unifiedPage.isOptionPresent(assetPage.colorDropDown,assetPage.colorDropDownOptions,colorName);
        explicitWait(3);
        assetPage.click(assetPage.assetCancelButton, " Asset Cancel Button");
        explicitWait(2);
        assetPage.selectDropDown(assetPage.additionalSearchTypeDropDown, assetPage.additionalSearchTypeDropDownOptions, "Active");
        explicitWait(3);
        assetPage.clickAsset("Edit Asset");
        unifiedPage.isOptionPresent(assetPage.editAssetColorDropDown,assetPage.editAssetColorDropDownOptions,colorName);
        explicitWait(3);
        assetPage.click(assetPage.editAssetCancelBtn, " Cancel button");
  }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063434"})
    @Test(priority = 2, description = "Create a new asset make")
    public void UnifiedFacilities_1063434() throws IOException {
        AtuReports.setTestCaseId("1063434");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        String homeTab = loginPage.homeTabHandle();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        String newFacilitiesTab = loginPage.homeTabHandle();
        explicitWait(5);
        loginPage.switchToNewTab(homeTab);
        loginPage.selectSettings();
        loginPage.clickFacilities();
        UnifiedPlatformFacilitiesPage unifiedPage = getPageFactory().getPageObject(UnifiedPlatformFacilitiesPage.class);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectManageSettingsLevel(levelProperty);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectProperty(unifiedPropertyAdam);
        explicitWait(3);
        unifiedPage.jsScroll(unifiedPage.facilitiesAssetsTab);
        explicitWait(3);
        unifiedPage.click(unifiedPage.facilitiesAssetsTab, " Assets tab");
        explicitWait(5);
        unifiedPage.jsScroll(unifiedPage.facilitiesAssetsMake);
        explicitWait(2);
        unifiedPage.click(unifiedPage.facilitiesAssetsMake, " Assets Make button");
        explicitWait(5);
        String makeName = unifiedPage.getAssetMake();
        explicitWait(2);
        loginPage.switchToNewTab(newFacilitiesTab);
        explicitWait(5);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        explicitWait(3);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        explicitWait(5);
        assetPage.click(assetPage.newAssetButton, " New Assets Button");
        explicitWait(3);
        unifiedPage.isOptionPresent(assetPage.makeDropDown,assetPage.makeDropDownOptions, makeName);
        explicitWait(3);
        assetPage.click(assetPage.assetCancelButton, " Asset Cancel Button");
        explicitWait(2);
        assetPage.selectDropDown(assetPage.additionalSearchTypeDropDown, assetPage.additionalSearchTypeDropDownOptions, "Active");
        explicitWait(3);
        assetPage.clickAsset("Edit Asset");
        unifiedPage.isOptionPresent(assetPage.editAssetMakeDropDown,assetPage.editAssetMakeDropDownOptions, makeName);
        explicitWait(3);
        assetPage.click(assetPage.editAssetCancelBtn, " Cancel button");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063433"})
    @Test(priority = 2, description = "Enable the \"Auto-numbering of assets\"")
    public void UnifiedFacilities_1063433() throws IOException {
        AtuReports.setTestCaseId("1063433");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        String homeTab = loginPage.homeTabHandle();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        String newFacilitiesTab = loginPage.homeTabHandle();

        explicitWait(5);
        loginPage.switchToNewTab(homeTab);
        loginPage.selectSettings();
        loginPage.clickFacilities();
        UnifiedPlatformFacilitiesPage unifiedPage = getPageFactory().getPageObject(UnifiedPlatformFacilitiesPage.class);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectManageSettingsLevel(levelProperty);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectProperty(unifiedPropertyShawStation);
        explicitWait(3);
        unifiedPage.jsScroll(unifiedPage.facilitiesAssetsTab);
        explicitWait(3);
        unifiedPage.click(unifiedPage.facilitiesAssetsTab, " Assets tab");
        explicitWait(5);
        unifiedPage.click(unifiedPage.facilitiesAssetsAutoNumberToggleBtn," Auto Number toggle button");
        explicitWait(2);
        String enableResidentInputValue = unifiedPage.facilitiesAssetsAutoNumberToggleBtn.getDomAttribute("value");
        boolean isEnabled = !"0".equals(enableResidentInputValue);
        unifiedPage.ValidateContainsData("Verified Autonumber is turned on ","true",String.valueOf(isEnabled));
        explicitWait(3);
        unifiedPage.facilitiesAssetsAutoNumberInput.clear();
        explicitWait(2);
        unifiedPage.sendKeys(unifiedPage.facilitiesAssetsAutoNumberInput,"1"," Auto Number input");
        explicitWait(3);
        unifiedPage.click(unifiedPage.btnSave," Save button");
        explicitWait(1);
        unifiedPage.unifiedToastMessage("The Data Was Saved");
        explicitWait(5);
        loginPage.switchToNewTab(newFacilitiesTab);
        explicitWait(5);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(newFacilitiesShawStation);
        explicitWait(3);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        explicitWait(5);
        assetPage.click(assetPage.newAssetButton, " New Assets Button");
        explicitWait(3);
        unifiedPage.verifyAssetNumberDisabled(assetPage.assetNumberText);
        loginPage.switchToNewTab(homeTab);
        explicitWait(3);
        unifiedPage.refresh();
        explicitWait(5);
        unifiedPage.click(unifiedPage.facilitiesAssetsAutoNumberToggleBtn," Auto Number toggle button");
        explicitWait(2);
         enableResidentInputValue = unifiedPage.facilitiesAssetsAutoNumberToggleBtn.getDomAttribute("value");
        boolean isDisabled = !"1".equals(enableResidentInputValue);
        unifiedPage.ValidateContainsData("Verified Autonumber is turned OFF ","true",String.valueOf(isDisabled));
        explicitWait(3);
        unifiedPage.click(unifiedPage.btnSave," Save button");
        explicitWait(1);
        unifiedPage.unifiedToastMessage("The Data Was Saved");
        explicitWait(5);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1663634"})
    @Test(priority = 2, description = "Enter Service Request banner in Unified Settings")
    public void UnifiedFacilities_1663634() throws IOException {
        AtuReports.setTestCaseId("1663634");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        String homeTab = loginPage.homeTabHandle();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        String newFacilitiesTab = loginPage.homeTabHandle();
        explicitWait(5);
        loginPage.switchToNewTab(homeTab);
        loginPage.selectSettings();
        loginPage.clickFacilities();
        UnifiedPlatformFacilitiesPage unifiedPage = getPageFactory().getPageObject(UnifiedPlatformFacilitiesPage.class);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectManageSettingsLevel(levelProperty);
        unifiedPage.clickManageSettingsIcon();
        unifiedPage.selectProperty(propertyNameReilly);
        explicitWait(3);
        unifiedPage.jsScroll(unifiedPage.facilitiesServiceRequestTab);
        explicitWait(3);
        unifiedPage.click(unifiedPage.facilitiesServiceRequestTab, " Service Requests tab");
        explicitWait(5);
        unifiedPage.jsScroll(unifiedPage.facilitiesServiceRequestInfoBannerTxtarea);
        explicitWait(2);
        unifiedPage.facilitiesServiceRequestInfoBannerTxtarea.clear();
        explicitWait(2);
        unifiedPage.sendKeys(unifiedPage.facilitiesServiceRequestInfoBannerTxtarea,"Test Service Request Banner Updated in Unified Setting", " Service Request Info Banner Textarea");
        explicitWait(3);
        unifiedPage.click(unifiedPage.btnSave," Save button");
        explicitWait(1);
        unifiedPage.unifiedToastMessage("The Data Was Saved");
        explicitWait(5);
        loginPage.switchToNewTab(newFacilitiesTab);
        explicitWait(5);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameReilly);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.Wait();
        serviceRequestsPage.VerifyBanner();


    }

}
