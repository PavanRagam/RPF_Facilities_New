package com.rp.facilities.scripts;

import com.rp.automation.framework.annotations.AzureTestCaseId;
import com.rp.automation.framework.reports.AtuReports;
import com.rp.facilities.base.BaseTest;
import com.rp.facilities.pages.*;
import org.testng.annotations.Test;

import static com.rp.automation.framework.webdriver.Page.explicitWait;

public class CentralizedFacilitiesTests extends BaseTest {

    public String propertySelectAll = "Select All" ;
    public String dayValueMonth = "This month";


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2419426"})
    @Test(priority = 1, description = "[Facilities Central] Filtering Open SRs on Open SRs by Priority - selecting a single property on the dropdown")
    public void CenFacilities_2419426() {
        AtuReports.setTestCaseId("2419426");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectAllProperties();
        topMenu.click(topMenu.okBtn,"Click on OK button in the Multiple Properties Aside Poop up");
        explicitWait(4);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickOnCentralizedFacilities();
        CentralizedFacilitiesPage cenFacilities = getPageFactory().getPageObject(CentralizedFacilitiesPage.class);
        cenFacilities.filterCompletedTasksByProperty(propertySelectAll,propertyNameAnderson, dayValueMonth);
        int totalServiceRqeCount = cenFacilities.getTotalCompletedServiceReqValue();
        cenFacilities.completedTabIsActive();
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        String completedTabCount = serviceRequestsPage.srCountInCompletedTab();
        cenFacilities.ValidateContainsData("Verify the Cen Facilities Total Service Requests Completed count w.r.to completed tab SR count ", completedTabCount, String.valueOf(totalServiceRqeCount));
        leftMenu.clickOnCentralizedFacilities();
        cenFacilities.filterCompletedTasksByProperty(propertySelectAll,propertyName, dayValueMonth);
        totalServiceRqeCount = cenFacilities.getTotalCompletedServiceReqValue();
        cenFacilities.completedTabIsActive();
        completedTabCount = serviceRequestsPage.srCountInCompletedTab();
        cenFacilities.ValidateContainsData("Verify the Cen Facilities Total Service Requests Completed count w.r.to completed tab SR count ", completedTabCount, String.valueOf(totalServiceRqeCount));
        leftMenu.clickOnCentralizedFacilities();
        cenFacilities.filterCompletedTasksByProperty(propertySelectAll,propertyName, dayValueMonth);
        int totalInspectioneCount = cenFacilities.getTotalCompletedInspectionValue();
        cenFacilities.completedTabIsActive();
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        completedTabCount = inspectionsPage.countInInspectionActiveTab();
        cenFacilities.ValidateContainsData("Verify the Cen Facilities Total inspections completed count w.r.to completed tab inspection count ", completedTabCount, String.valueOf(totalInspectioneCount));

    }
}
