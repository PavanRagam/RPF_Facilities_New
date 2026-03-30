package com.rp.facilities.pages;

import com.rp.facilities.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DueDiligencePage extends BasePage {
    @FindBy(xpath = "//raul-tab[@id='dashboard-tab'] //button")
    public WebElement dashboardTab;
    @FindBy(xpath = "//raul-tab[@id='active-tab'] //button")
    public WebElement activeTab;
    @FindBy(xpath = "//app-due-diligence//raul-filter-bar//div[1]//raul-select //button")
    public WebElement filterDropdown;
    @FindBy(xpath = "//app-due-diligence//raul-filter-bar//div[1]//raul-select //raul-option")
    public List<WebElement> filterDropdownOptions;
    @FindBy(xpath = "(//app-due-diligence//raul-filter-bar//raul-select)[2]//button")
    public WebElement filterDropdown1;
    @FindBy(xpath = "(//app-due-diligence//raul-filter-bar //raul-select)[2] //raul-option")
    public List<WebElement> filterDropdownOptions1;
    @FindBy(xpath = "//app-due-diligence//form//raul-container-title")
    public WebElement title;
    @FindBy(xpath = "(//app-page-header//raul-button)[1] //button")
    public WebElement newSiteButton;
    @FindBy(xpath = "//app-new-site //raul-select[@label='Country *']/..//div/button")
    public WebElement countryDropdown;
    @FindBy(xpath = "//app-new-site //raul-select[@label='Country *']/..//raul-option//div/div")
    public List<WebElement> countryDropdownOptions;
    @FindBy(xpath = "//app-new-site //raul-input //*[text()='Site Name *']/..//div/input")
    public WebElement siteNameText;
    @FindBy(xpath = "//app-new-site //raul-input //*[text()='Address 1 *']/..//div/input")
    public WebElement address1Text;
    @FindBy(xpath = "//app-new-site //raul-input //*[text()='City *']/..//div/input")
    public WebElement cityText;
    @FindBy(xpath = "//app-new-site //raul-select[@label='State *']/..//div/button")
    public WebElement stateDropdown;
    @FindBy(xpath = "//app-new-site //raul-select[@label='State *']/..//raul-option//div/div")
    public List<WebElement> stateDropdownOptions;
    @FindBy(xpath = "//app-new-site //raul-input //*[text()='Zip Code *']/..//div/input")
    public WebElement zipCodeText;
    @FindBy(xpath = "//app-new-site //raul-input //*[text()='# of Units *']/..//div/input")
    public WebElement noOfUnitsText;
    @FindBy(xpath = "//app-new-site //raul-input //*[text()='# of Common Areas *']/..//div/input")
    public WebElement noOfCommonAreasText;
    @FindBy(xpath = "//app-new-site//raul-aside-footer//raul-aside-actions//span[text()=' Cancel ']/../..//button")
    public WebElement cancelButton;
    @FindBy(xpath = "//app-new-site//raul-aside-footer//raul-aside-actions//span[text()=' Submit ']/../..//button")
    public WebElement submitBtn;
    @FindBy(css = "app-due-diligence raul-simple-table table thead tr th div")
    public List<WebElement> tabActivityHeaders;
    @FindBy(xpath = "(//raul-simple-table //table/tbody/tr/td[1])[1] //a")
    public WebElement siteNumber;
    @FindBy(xpath = "(//app-prospective-site-detail-panel //app-aside-component-header //raul-aside-title)[1]")
    public WebElement prospectivePanelTitle;
    @FindBy(xpath = "//app-prospective-site-detail-panel //app-aside-component-header //raul-aside-title/..//p")
    public WebElement prospectivePanelSiteInfo;
    @FindBy(xpath = "//app-prospective-site-detail-panel//app-aside-component-header//app-raul-action//button")
    public WebElement prospectiveEditToggle;
    @FindBy(xpath = "//bs-dropdown-container//*[@id='dropdown-action']/div")
    public List<WebElement> bsDropdownOptions;
    @FindBy(xpath = "(//app-edit-site //raul-input //*[text()='Site Name *']/..//div/input)[1]")
    public WebElement editAsideSiteNameText;
    @FindBy(xpath = "(//app-edit-site //raul-input //*[text()='Address 1 *']/..//div/input)[1]")
    public WebElement editAsideAddress1Text;
    @FindBy(xpath = "(//app-edit-site //raul-input //*[text()='City *']/..//div/input)[1]")
    public WebElement editAsideCityText;
    @FindBy(xpath = "(//app-edit-site //raul-select[@label='State *']/..//div/button)[1]")
    public WebElement editAsideStateDropdown;
    @FindBy(xpath = "(//app-edit-site //raul-input //*[text()='Zip Code *']/..//div/input)[1]")
    public WebElement editAsideZipCodeText;
    @FindBy(xpath = "(//app-edit-site //raul-input //*[text()='# of Units *']/..//div/input)[1]")
    public WebElement editAsideNoOfUnitsText;
    @FindBy(xpath = "(//app-edit-site //raul-input //*[text()='# of Common Areas *']/..//div/input)[1]")
    public WebElement editAsideNoOfCommonAreasText;
    @FindBy(xpath = "//app-new-site //raul-input //*[text()='Country *']/..//div/input")
    public WebElement countryText;
    @FindBy(xpath = "//app-new-site //raul-input //*[text()='City / Town *']/..//div/input")
    public WebElement townText;
    @FindBy(xpath = "//app-new-site //raul-select[@label='State / Province *']/..//div/button")
    public WebElement provinceDropDown;
    @FindBy(xpath = "//app-new-site //raul-select[@label='State / Province *']/..//raul-option//div/div")
    public List<WebElement> provinceDropDownOptions;
    @FindBy(xpath = "//app-new-site //raul-input //*[text()='Postal Code *']/..//div/input")
    public WebElement postalText;
    @FindBy(xpath = "(//app-edit-site //raul-input //*[text()='City / Town *']/..//div/input)[1]")
    public WebElement editAsideTownText;
    @FindBy(xpath = "(//app-edit-site //raul-select[@label='State / Province *']/..//div/button)[1]")
    public WebElement editAsideProvinceDropdown;
    @FindBy(xpath = "(//app-edit-site //raul-input //*[text()='Postal Code *']/..//div/input)[1]")
    public WebElement editAsidePostalCodeText;
    @FindBy(xpath = "//app-new-site//raul-aside-footer//raul-aside-actions//span[text()=' Submit and Add another ']/../..//button")
    public WebElement submitAndAddAnotherBtn;

    @FindBy(css = "raul-snackbar div.r-snackbar__heading span")
    public WebElement toastMessageContent;
    @FindBy(xpath = "//app-due-diligence//raul-filter-bar //raul-input //input")
    public WebElement searchText;
    @FindBy(xpath = "//app-new-site//raul-aside-body//raul-select[@label='"+groupSkill+"']/..//div/button")
    public WebElement workGroupDropdown;
    @FindBy(xpath = "//app-new-site//raul-aside-body//raul-select[@label='"+groupSkill+"']/..//div//raul-option")
    public List<WebElement> workGroupDropdownOptions;
    @FindBy(xpath = "//app-new-site//raul-aside-body//raul-select[@label='Technician']/..//div/button")
    public WebElement technicianDropdown;
    @FindBy(xpath = "//app-new-site//raul-aside-body//raul-select[@label='Technician']/..//div//raul-option/div")
    public List<WebElement> technicianDropdownOptions;
    @FindBy(xpath = "(//app-assign-due-diligence//raul-aside//raul-select[@label='"+groupSkill+"'])[2]/..//div/button")
    public WebElement assignToWorkGroupDropdown;
    @FindBy(xpath = "(//app-assign-due-diligence//raul-aside//raul-select[@label='"+groupSkill+"'])[2]/..//div//raul-option/div")
    public List<WebElement> assignToWorkGroupDropdownOptions;
    @FindBy(xpath = "(//app-assign-due-diligence//raul-aside//raul-select[@label='Technician'])[2]/..//div/button")
    public WebElement assignToTechDropdown;
    @FindBy(xpath = "(//app-assign-due-diligence//raul-aside//raul-select[@label='Technician'])[2]/..//div//raul-option/div")
    public List<WebElement> assignToTechDropdownOptions;
    @FindBy(xpath = "//app-due-diligence-new-inspection//raul-aside//*[@label='Inspection type *']/..//div/button")
    public WebElement inspectionTypeDropDown;
    @FindBy(xpath = "//app-due-diligence-new-inspection//raul-aside//*[@label='Inspection type *']/.//raul-option/div")
    public List<WebElement> inspectionTypeDropDownValues;
    @FindBy(xpath = "//app-due-diligence-new-inspection//raul-aside//*[@label='Checklist type *']/..//div/button")
    public WebElement checkListTypeDropDown;
    @FindBy(xpath = "//app-due-diligence-new-inspection//raul-aside//*[@label='Checklist type *']/.//raul-option/div")
    public List<WebElement> checkListTypeDropDownValues;
    @FindBy(xpath = "//app-due-diligence-new-inspection//raul-aside//*[text()='Common area *']/..//input")
    public WebElement commonAreaText;
    @FindBy(xpath = "//raul-tab[@id='completed-tab'] //button")
    public WebElement completedTab;
    @FindBy(xpath = "//app-due-diligence-new-inspection//raul-aside//*[@label='Building *']/..//div/button")
    public WebElement buildingDropDown;
    @FindBy(xpath = "//app-due-diligence-new-inspection//raul-aside//*[@label='Building *']/.//raul-option/div")
    public List<WebElement> buildingDropDownValues;
    @FindBy(xpath = "//app-due-diligence-new-inspection//raul-aside//*[text()='Unit *']/..//input")
    public WebElement unitText;
    @FindBy(xpath = "//app-inspection-checklist//raul-aside-actions//raul-button[3]//*[text() =' Save ']/../..//button")
    public WebElement saveResponses;

    @FindBy(xpath = "(//raul-accordion-item-panel// raul-grid// raul-grid-body// raul-grid-row //raul-grid-cell// p)[1]")
    public WebElement checkListName;

    @FindBy(xpath = "(//raul-accordion-item-panel// raul-grid// raul-grid-body// raul-grid-row //raul-grid-cell//raul-select[@placeholder='Select an option'])[1]")
    public WebElement selectOptionDropDown;

    @FindBy(xpath = "(//raul-accordion-item-panel// raul-grid// raul-grid-body// raul-grid-row //raul-grid-cell//raul-select[@placeholder='Select an option'])")
    public List<WebElement> dropDownOption;

    @FindBy(xpath = "//raul-accordion-item-panel// raul-grid// raul-grid-body// raul-grid-row //raul-grid-cell[5]//input")
    public List<WebElement> quantityInputTxt;
    @FindBy(xpath = "//raul-accordion-item-panel// raul-grid// raul-grid-body// raul-grid-row //raul-grid-cell//raul-select[@placeholder='Select an option']//raul-option//div/div")
    public List<WebElement> selectOptionDropDownOptions;

    @FindBy(xpath = "(//raul-accordion-item-panel// raul-grid// raul-grid-body// raul-grid-row //raul-grid-cell)[5]//input")
    public WebElement quantityTxt;

    @FindBy(xpath = "//app-inspection-checklist//raul-aside-actions//raul-button[4]//*[text() =' Complete ']/../..//button")
    public WebElement completeResponses;

    @FindBy(css = "app-inspections-list raul-simple-table app-raul-action raul-icon i")
    public WebElement overFlowIcon;
    @FindBy(css = "app-inspections-list raul-simple-table app-raul-action raul-icon i")
    public WebElement overFlowIconOptions;
    @FindBy(xpath = "//*[text()=' Add Item ']/../..//button")
    public List<WebElement> addItems;
    @FindBy(xpath = "//*[text()=' Add Location ']/../..//button")
    public WebElement addLocation;
    @FindBy(css = "app-due-diligence-add-location-item button:nth-child(1)")
    public WebElement itemDropDown;
    @FindBy(css = "app-due-diligence-add-location-item raul-option div div")
    public List<WebElement> itemDropDownOptions;
    @FindBy(css = "app-due-diligence-add-location-item raul-aside-footer raul-button:nth-child(2) div button")
    public WebElement itemSubmitButton;
    @FindBy(css = "app-due-diligence-add-location-item raul-aside-footer raul-button:nth-child(1) div button")
    public WebElement itemCancelButton;
    @FindBy(xpath = "//app-new-site //raul-input //*[text()='Address 2']/..//div/input")
    public WebElement address2Text;
    @FindBy(xpath = "//app-new-site //raul-input //*[text()='Address 3']/..//div/input")
    public WebElement address3Text;
    @FindBy(xpath = "(//app-edit-site //raul-input //*[text()='Address 2']/..//div/input)[1]")
    public WebElement editAsideAddress2Text;
    @FindBy(xpath = "(//app-edit-site //raul-input //*[text()='Address 3']/..//div/input)[1]")
    public WebElement editAsideAddress3Text;
    @FindBy(xpath = "(//app-edit-site//app-aside-component-header/..//raul-aside-body//label[text()='Technician']/..//div//div//div[contains(text(),'Choose')])[3]")
    public WebElement editTechnician;
    @FindBy(xpath = "//app-edit-site//form//raul-aside-body//label[text()='Work Group/Skill']/..//div/div[text()='Select an option']")
    public WebElement editWgp;
    @FindBy(css = "raul-accordion-item-title span")
    public List<WebElement> chkListNames;
    @FindBy(xpath = "//raul-filter-bar//raul-date-picker/raul-input//input")
    public WebElement datePicker;
    @FindBy(xpath = "//app-inspections-list//raul-filter-bar//div[1]//raul-select //button")
    public WebElement ddInsFilterDropdown;
    @FindBy(xpath = "//app-inspections-list//raul-filter-bar//div[1]//raul-select //raul-option//div/div")
    public List<WebElement> ddInsFilterDropdownValues;
    @FindBy(xpath = "//app-inspections-list//raul-filter-bar //raul-input //input")
    public WebElement searchInspection;
    @FindBy(xpath = "//app-inspections-list//raul-filter-bar/div[3]//raul-select/div//button")
    public WebElement insStatusFilterDropdown;
    @FindBy(xpath = "(//app-inspections-list//raul-select)[2]/div/div//*[@role='listbox']//raul-option//div/div")
    public List<WebElement> insStatusFilterDropdownValues;
    @FindBy(css = "app-due-diligence-add-location-item div:nth-child(3) > raul-select > div > button")
    public WebElement locationItemDropDown;
    @FindBy(css = "app-due-diligence-add-location-item div:nth-child(3) div > raul-option div div")
    public List<WebElement> locationItemDropDownOptions;
    @FindBy(xpath = "//app-due-diligence-add-location-item//*[contains(text(),'Location *')]/..//input")
    public WebElement locationTxt;
    @FindBy(xpath = "//app-due-diligence-add-location-item//*[contains(text(),'Item *')]/..//input")
    public WebElement itemTxt;
    @FindBy(xpath = "(//app-inspections-list//raul-select[@placeholder='Select an option'])[1]")
    public WebElement inspectionDropDown;
    @FindBy(xpath = "(//app-inspections-list//raul-select[@placeholder='Select an option'])[1]//raul-option//div/div")
    public List<WebElement> inspectionDropDownOptions;

    @FindBy(xpath = "//raul-simple-table//table//tr//td[7] //app-raul-action//button")
    public WebElement overFlowIconLnk;

    @FindBy(xpath = "//app-due-diligence-modal//div[@class='r-modal-header__content']//h2")
    public WebElement repairModalPopup;

    @FindBy(xpath = "//*[contains(@class,'r-py')]/..//input")
    public WebElement repairTxt;

    @FindBy(xpath = "(//app-assign-due-diligence//raul-aside//raul-select[@label='Work Group'])[2]/..//div/button")
    public WebElement assignToWorkGroupDropdownProd;
    @FindBy(xpath = "(//app-assign-due-diligence//raul-aside//raul-select[@label='Work Group'])[2]/..//div//raul-option/div")
    public List<WebElement> assignToWorkGroupDropdownProdOptions;
    @FindBy(xpath = "(//app-assign-due-diligence//raul-aside//raul-select[@label='Technician'])[2]/..//div/button")
    public WebElement assignToTechDropdownProd;
    @FindBy(xpath = "(//app-assign-due-diligence//raul-aside//raul-select[@label='Technician'])[2]/..//div//raul-option/div")
    public List<WebElement> assignToTechDropdownProdOptions;

    @FindBy(xpath = "(//raul-simple-table//table//tr//td[6]//app-raul-action//button)")
    public WebElement activeTabToggleBtn ;

    @FindBy(css = "bs-dropdown-container button")
    public List<WebElement> activeTabToggleBtnOptions ;

    @FindBy(xpath = "//app-inspection-checklist//div//div//raul-list/../div//div[contains(@class,'flex-wrap')]//raul-list-item-title")
    public List<WebElement> ddNewInspectionGeneralTabHeaders ;

    @FindBy(xpath = "//app-inspection-checklist//div//div//raul-list/../div//div[contains(@class,'flex-wrap')]//raul-list-item-subtitle")
    public List<WebElement> ddNewInspectionGeneralTabHeaderValues ;

    @FindBy(xpath = "//app-inspection-checklist//div//raul-accordion//raul-accordion-item-header//raul-accordion-item-title//span")
    public List<WebElement> ddNewInsGeneralTabCheckListNames;

    @FindBy(xpath = "//app-inspection-checklist//div//raul-accordion//raul-accordion-item-panel//p[contains(@class,'pre-wrap')]")
    public List<WebElement> ddNewInsGeneralTabCheckListItems;

    /*this method is to click  active tab due dilligence table record
     toggle button and select the required option from the avilabale options*/

    public void selectActiveTabToggleOption(String option){

        explicitWait(4);
        click(activeTabToggleBtn, "Clicked on Active tab Toggle button");
        explicitWait(4);
        for (int i = 0; i < activeTabToggleBtnOptions.size(); i++) {
            String dropDownOption = activeTabToggleBtnOptions.get(i).getText();
            if (dropDownOption.toLowerCase().contains(option.toLowerCase())) {
                click(activeTabToggleBtnOptions.get(i), "Selected '"+option+"' is clicked");
                break;
            }
        }
    }


    /**
     * Validate Dashboard tab is set as default in Due Diligence page
     */
    public void verifyDefaultTab() {
        WebElement ele =driver.findElement(By.xpath("//app-due-diligence-dashboard//*[@placeholder='Select an option']//button"));
        click(ele,"");
        WebElement eles= driver.findElement(By.xpath("(//app-due-diligence-dashboard//*[@placeholder='Select an option']//raul-option/div/div)[3]"));
        click(eles,"");
        explicitWait(3);
        boolean value = dashboardTab.getAttribute("Class").contains("active");
        ValidateData("Validate Dashboard tab is set as default", "true", String.valueOf(value));
    }

    /**
     * Get the count Due diligence Projects in Progress count in Dashboard tab
     */
    public String ddInProgressCountInDashboard() {
        String count = driver.findElement(By.xpath("(//raul-container-body)[1]")).getText();
        return count;
    }

    public void clickOnActiveTab() {
        activeTab.click();
    }

    /**
     * This method is used to click on the filter option and select the filter by category
     *
     * @param text
     */
    public void clickOnFilterDropdown(String text) {
       explicitWait(3);
        filterDropdown.click();
        explicitWait(2);
        for (int i = 0; i < filterDropdownOptions.size(); i++) {
            String dropDownOption = filterDropdownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(filterDropdownOptions.get(i), "");
                break;
            }
        }
        explicitWait(2);
    }

    /**
     * Click on Filter bby status drop down and select the values
     * @param text
     */
    public void filterByStatusOption(String text) {
        filterDropdown1.click();
        explicitWait(2);
        for (int i = 0; i < filterDropdownOptions1.size(); i++) {
            String dropDownOption = filterDropdownOptions1.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(filterDropdownOptions1.get(i), "");
                break;
            }
        }
        explicitWait(3);
        filterDropdown1.click();
    }

    public String ddInProgressCountInActiveTab() {
        String count = title.getText().split(" ")[0].trim();
        return count;
    }

    public void validateInProgressCounts(String count1, String count2) {
        ValidateData("Validate InProgress site Count in Dashboard and Active Tab Matches", count1, count2);
    }

    public void clickOnNewSite() {
        newSiteButton.click();
    }

    /**
     * This method is ued to click on country drop down and select the value
     *
     * @param text
     */
    public void selectCountry(String text) {
        countryDropdown.click();
        explicitWait(2);
        for (int i = 0; i < countryDropdownOptions.size(); i++) {
            String dropDownOption = countryDropdownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(countryDropdownOptions.get(i), "");
                break;
            }
        }
    }

    /**
     * This method is used to click on state drop down and select from the values
     *
     * @param text
     */
    public void selectState(String text) {
        stateDropdown.click();
        explicitWait(2);
        for (int i = 0; i < stateDropdownOptions.size(); i++) {
            String dropDownOption = stateDropdownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(stateDropdownOptions.get(i), "");
                break;
            }
        }
    }

    public String LastSiteNumberCreated() {
        String siteNumber = driver.findElement(By.xpath("(//raul-simple-table //table/tbody/tr/td[1])[1] //a")).getText();
        return siteNumber;
    }

    /**
     * Click ono Province drop down and select the values
     * @param text
     */
    public void selectProvince(String text) {
        provinceDropDown.click();
        explicitWait(2);
        for (int i = 0; i < provinceDropDownOptions.size(); i++) {
            String dropDownOption = provinceDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(provinceDropDownOptions.get(i), "");
                break;
            }
        }

    }

    /**
     * Enter New Site Information
     *
     * @param country
     * @param address
     * @param city
     * @param state
     * @param zipcode
     * @param unit
     * @param commonArea
     * @return
     */
    public String[] enterNewSiteInfo(String country, String address, String city, String state, String zipcode, String unit, String commonArea) {
       explicitWait(2);
        selectCountry(country);
        String site = "Site " + generateRandomCharsNumbers();
        siteNameText.sendKeys(site);
        address1Text.sendKeys(address);
        if (country.equals("United States")) {
            cityText.sendKeys(city);
            selectState(state);
            zipCodeText.sendKeys(zipcode);
        }
        if (country.equals("Canada")) {
            townText.sendKeys(city);
            selectProvince(state);
            postalText.sendKeys(zipcode);
        }
        if (country.equals("Other")) {
            countryText.sendKeys("Chicago");
        }
        noOfUnitsText.click();
        noOfUnitsText.clear();
        noOfUnitsText.sendKeys(unit);
        noOfCommonAreasText.click();
        noOfCommonAreasText.clear();
        noOfCommonAreasText.sendKeys(commonArea);
        String[] siteInfo = {country, site, address, city, state, zipcode, unit, commonArea, "Chicago"};
        return siteInfo;
    }

    /**
     * Verify Site values are not saved
     */
    public void verifySiteValuesNotSaved(String country) {
      explicitWait(3);
        if (country.equals("United States")) {
            selectCountry(country);
            explicitWait(2);
            ValidateData("City Name not displayed", "true", String.valueOf(cityText.getAttribute("value").isEmpty()));
            ValidateData("State Value not displayed", "true", String.valueOf(stateDropdown.getText().contains("Select an option")));
            ValidateData("Zip Code not displayed", "true", String.valueOf(zipCodeText.getAttribute("value").isEmpty()));
        }
        if (country.equals("Canada")) {
            selectCountry(country);
            explicitWait(2);
            ValidateData("City/Town Name not displayed", "true", String.valueOf(townText.getAttribute("value").isEmpty()));
            ValidateData("State/Province Value not displayed", "true", String.valueOf(provinceDropDown.getText().contains("Select an option")));
            ValidateData("Postal code not displayed", "true", String.valueOf(postalText.getAttribute("value").isEmpty()));
        }
        if (country.equals("Other")) {
            selectCountry(country);
            explicitWait(2);
            ValidateData("Country Name not displayed", "true", String.valueOf(countryText.getAttribute("value").isEmpty()));
        }
        ValidateData("Site Name value not displayed", "true", String.valueOf(siteNameText.getAttribute("value").isEmpty()));
        ValidateData("Address value not displayed", "true", String.valueOf(address1Text.getAttribute("value").isEmpty()));
        ValidateData("Number of Units not displayed", "true", String.valueOf(noOfUnitsText.getAttribute("value").equals("0")));
        ValidateData("Number of common area not displayed", "true", String.valueOf(noOfCommonAreasText.getAttribute("value").equals("0")));
    }

    public void clickOnSubmitBtn() {
        submitBtn.click();
        explicitWait(8);
    }

    /**
     * Validate the data of new Site created
     * @param siteNumber
     * @param siteInfo
     * @param workgroup
     */
    public void validateDataInTable(String siteNumber, String[] siteInfo,String workgroup) {
        explicitWait(4);
        String expectedColumns[] = {"Number", "Site Name", "Created Date", "Status", "Assigned to"};
        if (tabActivityHeaders.size() == expectedColumns.length) {
            for (int i = 0; i < tabActivityHeaders.size(); i++) {
                ValidateContainsData("Validate the Grid Values", getText(tabActivityHeaders.get(i)), (expectedColumns[i]));
            }
        }
        List<String> siteName1 = Arrays.asList(siteInfo);
        int siteNumber1 = Integer.parseInt(siteNumber) + 1;
        System.out.println(siteNumber1);
        explicitWait(3);
        String siteNumber2 = driver.findElement(By.xpath("(//raul-simple-table //table/tbody/tr/td[1])[1] //a")).getText();
        String siteName2 = driver.findElement(By.xpath("(//raul-simple-table //table/tbody/tr/td[2])[1] //span")).getText();
        String createdDate = driver.findElement(By.xpath("(//raul-simple-table //table/tbody/tr/td[3])[1]")).getText();
        String status = driver.findElement(By.xpath("(//raul-simple-table //table/tbody/tr/td[4])[1] //span")).getText();
        String assignedTo = driver.findElement(By.xpath("(//raul-simple-table //table/tbody/tr/td[5])[1]")).getText();
        explicitWait(5);
        ValidateData("Validate Site Number", String.valueOf(siteNumber1), siteNumber2);
        ValidateData("Validate Site Name", siteName1.get(1), siteName2);
        ValidateData("Validate Status", "New", status);
        if(workgroup.equals("Assigned"))
        {
            ValidateData("Validate Assigned To is not blank", technicianNameRPFautomationuser,assignedTo);
        }
        if(workgroup.equals("Unassigned"))
        {
            ValidateData("Validate Assigned To is blank", "true", String.valueOf(assignedTo.isEmpty()));
        }
        try {
            ValidateData("Validate Created date", getUSDateToday(prodDtFormat), createdDate);
        }catch(Exception ex) {
            ValidateData("Validate Created date", getDateToday(prodDtFormat), createdDate);
        }
    }

    public void clickOnSiteNumber() {
        siteNumber.click();
    }

    public void verifyHeaderInfo(String[] siteInfo2) {
        ValidateData("Validate Prospective panel Title", "Due Diligence", prospectivePanelTitle.getText());
        ValidateData("Validate Prospective panel Title", "Site Number " + siteNumber.getText(), prospectivePanelSiteInfo.getText());
    }

    /**
     * Verify Site Information in Prospective Panel
     * @param siteInfo2
     * @param country
     */
    public void verifySiteInfoInProspectivePanel(String[] siteInfo2, String country) {
        String siteName = driver.findElement(By.xpath("(//app-prospective-site-detail-panel//raul-list-item //raul-list-item-subtitle)[1]")).getText();
        String address = driver.findElement(By.xpath("(//app-prospective-site-detail-panel//raul-list-item //raul-list-item-subtitle)[2]")).getText();
        ValidateData("Validate Site Name in Prospective aside panel", siteInfo2[1], siteName);
        if (country.equals("United States")) {
            ValidateData("Validate Site address in Prospective aside panel", siteInfo2[2] + ", " + siteInfo2[3]+", AL, "+siteInfo2[5], address);
        }
        if (country.equals("Canada")) {
            ValidateData("Validate Site address in Prospective aside panel", siteInfo2[2] + ", " + siteInfo2[3]+", AB, "+siteInfo2[5], address);
        }
        if (country.equals("Other")) {
            ValidateData("Validate Site address in Prospective aside panel", siteInfo2[2]+", Chicago", address);
        }
    }

    /**
     * Verify Site Attributes value in the Prospective panel
     *
     * @param siteInfo2
     */
    public void verifySiteAttributesInProspectivePanel(String[] siteInfo2) {
        String noOfUnits = driver.findElement(By.xpath("(//app-prospective-site-detail-panel//raul-list-item //raul-list-item-subtitle)[3]")).getText();
        String noOfCommonAreas = driver.findElement(By.xpath("(//app-prospective-site-detail-panel//raul-list-item //raul-list-item-subtitle)[4]")).getText();
        ValidateData("Validate number of units in Prospective aside panel", siteInfo2[6], noOfUnits);
        ValidateData("Validate number of common areas in Prospective aside panel", siteInfo2[7], noOfCommonAreas);
    }

    /**
     * This method is used to click on edit toggle icon in Prospective aside panel and click on specific dropdown option
     *
     * @param text
     */
    public void clickOnEditProspectivePanel(String text) {
        prospectiveEditToggle.click();
        explicitWait(2);
        for (int i = 0; i < bsDropdownOptions.size(); i++) {
            String dropDownOption = bsDropdownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(bsDropdownOptions.get(i), "");
                break;
            }
        }
    }

    /**
     * Validate entered data in Edit aside Prospective Panel
     *
     * @param siteInfo2
     */
    public void verifyDataInEditPanel(String[] siteInfo2, String country) {
       explicitWait(5);
        ValidateData("Validate Site Name value in Edit Aside Panel", siteInfo2[1], editAsideSiteNameText.getAttribute("value"));
        ValidateData("Validate Address value in Edit Aside Panel", siteInfo2[2], editAsideAddress1Text.getAttribute("value"));
        if (country.equals("United States")) {
            explicitWait(5);
            ValidateData("Validate City Name in Edit Aside Panel", siteInfo2[3], editAsideCityText.getAttribute("value"));
            //ValidateData("Validate State Value in Edit Aside Panel", siteInfo2[4], editAsideStateDropdown.getText());
            ValidateData("Validate Zip Code in Edit Aside Panel", siteInfo2[5], editAsideZipCodeText.getAttribute("value"));
        }
        if (country.equals("Canada")) {
            ValidateData("Validate City/Town Name in Edit Aside Panel", siteInfo2[3], editAsideTownText.getAttribute("value"));
            //ValidateData("Validate State/Province Value in Edit Aside Panel", siteInfo2[4], editAsideProvinceDropdown.getText());
            ValidateData("Validate Postal Code in Edit Aside Panel", siteInfo2[5], editAsidePostalCodeText.getAttribute("value"));
        }
        if (country.equals("Other")) {
            ValidateData("Validate country text in Edit Aside Panel", siteInfo2[8], countryText.getAttribute("value"));
        }
        ValidateData("Validate Number of Units in Edit Aside Panel", siteInfo2[6], editAsideNoOfUnitsText.getAttribute("value"));
        ValidateData("Validate Number of common area in Edit Aside Panel", siteInfo2[7], editAsideNoOfCommonAreasText.getAttribute("value"));
    }

    public void clickOnSubmitAndAddAnotherBtn() {
        submitAndAddAnotherBtn.click();
    }

    /**
     * verify the toast message
     */
    public void verifyToastMessage(String message) {
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        ValidateContainsData("Verify the warning toast message", getText(toastMessageContent), message);
        explicitWait(2);
    }

    /**
     * Create New Site with already existing siteName. Country - United States
     *
     * @param siteInfo
     */
    public String[] enterDuplicateSiteName(String[] siteInfo, String country, String address, String city, String state, String zipcode, String unit, String commonArea) {
        String site = siteInfo[1];
        selectCountry(country);
        siteNameText.sendKeys(site);
        address1Text.sendKeys(address);
        cityText.sendKeys(city);
        selectState(state);
        zipCodeText.sendKeys(zipcode);
        noOfUnitsText.click();
        noOfUnitsText.clear();
        noOfUnitsText.sendKeys(unit);
        noOfCommonAreasText.click();
        noOfCommonAreasText.clear();
        noOfCommonAreasText.sendKeys(commonArea);
        clickOnSubmitAndAddAnotherBtn();
        verifyToastMessage("Duplicate property name.");
        String siteName = "Site " + generateRandomCharsNumbers();
        siteNameText.click();
        siteNameText.clear();
        String[] siteNameInfo = {country, siteName};
        siteNameText.sendKeys(siteName);
        clickOnSubmitAndAddAnotherBtn();
        explicitWait(3);
        return siteNameInfo;
    }

    public void isNewSitePageDisplayed() {
        String title = driver.findElement(By.xpath("//app-new-site//app-aside-component-header//raul-aside-title")).getText();
        ValidateData("Validate New Site Information Page is Displayed", "New Site Information", title);
        explicitWait(2);
    }

    public void clickOnCancelButton() {
        cancelButton.click();
        explicitWait(2);
    }

    public void isActiveTabSelected() {
        boolean value = activeTab.getAttribute("Class").contains("active");
        ValidateData("Validate Active tab is selected", "true", String.valueOf(value));
    }

    public void isNewSiteDisplayedInActiveTab(String[] siteInfo) {
        String siteName = siteInfo[1];
        String expectedColumns[] = {"Number", "Site Name", "Created Date", "Status", "Assigned to"};
        if (tabActivityHeaders.size() == expectedColumns.length) {
            for (int i = 0; i < tabActivityHeaders.size(); i++) {
                ValidateContainsData("Validate the Grid Values", getText(tabActivityHeaders.get(i)), (expectedColumns[i]));
            }
        }
        String siteName1 = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]/td[2]/span")).getText();
        ValidateData("Validate Created Site Name is displayed under Active Tab", siteName, siteName1);
    }

    /**
     * Used to Search the site name
     * @param siteInfo
     */
    public void searchEnteredText(String[] siteInfo) {
        String siteName = siteInfo[1];
        searchText.click();
        searchText.clear();
        searchText.sendKeys(siteName);
        explicitWait(3);
    }

    /**
     * The below method is used to click on workgroup dropdown and select the value in create new site info page
     *
     * @param text
     */
    public void selectWorkGroup(String text) {
        workGroupDropdown.click();
        explicitWait(2);
        for (int i = 0; i < workGroupDropdownOptions.size(); i++) {
            String dropDownOption = workGroupDropdownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(workGroupDropdownOptions.get(i), "");
                break;
            }
        }
    }

    /**
     * The below method is used to click on Technician dropdown and select the value
     *
     * @param text
     */
    public void selectTechnician(String text) {
        technicianDropdown.click();
        explicitWait(3);
        List<WebElement> options=dropDownValues("//app-new-site//raul-aside-body//raul-select[@label='Technician']/..//div//raul-option/div");
        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(options.get(i), "");
                break;
            }
        }
        explicitWait(2);
    }

    /**
     * Used to assign Workgroup and Technician
     * @param workgroup
     * @param tech
     */
    public void assignWorkGroup(String workgroup, String tech) {
        selectWorkGroup(workgroup);
        bringElementInView(technicianDropdown);
        explicitWait(3);
        selectTechnician(tech);
    }

    /**
     * Used to assign work group in Assign Technician Aside Page
     * @param text
     */
    public void setAssignToWorkGroup(String text) {
        assignToWorkGroupDropdown.click();
        explicitWait(2);
        for (int i = 0; i < assignToWorkGroupDropdownOptions.size(); i++) {
            String dropDownOption = assignToWorkGroupDropdownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(assignToWorkGroupDropdownOptions.get(i), "");
                break;
            }
        }
        explicitWait(3);
    }

    /**
     * Used to assign Technician in Assign Technician aside page
     * @param text
     */
    public void setAssignToTech(String text) {
        assignToTechDropdown.click();
        WebElement searchField = driver.findElement(By.xpath("(//app-assign-due-diligence//input[@placeholder ='Search'])[2]"));
        explicitWait(2);
        searchField.sendKeys(text);
        explicitWait(2);
//        selectDropDown(assignToTechDropdown,assignToTechDropdownOptions,text);
        for (int i = 0; i < assignToTechDropdownOptions.size(); i++) {
            String dropDownOption = assignToTechDropdownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                    click(assignToTechDropdownOptions.get(i), "");
                break;
            }
        }
        explicitWait(2);
    }

    /**
     * This method is used to reAssign the Workgroup and Technician
     * @param text
     */
    public void reAssignTechnician(String text) {
        driver.findElement(By.xpath("//raul-simple-table//table//tr//td[6]//app-raul-action//button")).click();
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));
        explicitWait(3);
        String expectedColumns[] = {"View Details", "Edit", "Re-Assign To", "Inspection List"};
        if (options.size() == expectedColumns.length) {
            for (int i = 0; i < options.size(); i++) {
                ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
            }
        }
        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(options.get(i), "");
                break;
            }
        }
        explicitWait(4);
        String title = driver.findElement(By.xpath("(//app-assign-due-diligence//raul-aside-header//raul-aside-title)[2]")).getText();
        ValidateData("Verify Assign To Technician aside is open", "true", String.valueOf(title.contains("Assign Technician")));
        setAssignToWorkGroup("Any technician");
        setAssignToTech(technicianNameRPFautomationuser);
        WebElement submitBtn = driver.findElement(By.xpath("(//app-assign-due-diligence//raul-aside//raul-aside-footer//raul-aside-actions/raul-button)[4]//button"));
        submitBtn.click();
        verifyToastMessage("Service Request Successfully Assigned!");
    }

    /**
     * Used to verify Technician listed in Assigned To column under the dynamic table
     * @param tech
     */
    public void verifyTechnicianInDynamicTable(String tech) {
        String expectedColumns[] = {"Number", "Site Name", "Created Date", "Status", "Assigned to"};
        if (tabActivityHeaders.size() == expectedColumns.length) {
            for (int i = 0; i < tabActivityHeaders.size(); i++) {
                ValidateContainsData("Validate the Grid Values", getText(tabActivityHeaders.get(i)), (expectedColumns[i]));
            }
        }
        String assignedTo = driver.findElement(By.xpath("//raul-simple-table//table/tbody//tr/td[5]")).getText();
        ValidateContainsData("Verify Assigned To Technician in Dynamic Table", assignedTo,tech );
    }

    /**
     * This method is used to click on three dots toggle option and select the values
     * @param text
     * @param status
     * @param assignType
     */
    public void clickOnToggleOption(String text,String status,String assignType) {
        explicitWait(10);
        driver.findElement(By.xpath("//raul-simple-table//table//tr//td[6]//app-raul-action//button")).click();
        List<WebElement> options = activeTabToggleBtnOptions;
        explicitWait(3);
        if(status.equals("New")) {
            if (assignType.equals("reAssignTo")) {
                String expectedColumns[] = {"View Details", "Edit", "Re-Assign To", "Inspection List"};
                if (options.size() == expectedColumns.length) {
                    for (int i = 0; i < options.size(); i++) {
                        ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
                    }
                }
            }
            if (assignType.equals("assignTo")) {
                String expectedColumns[] = {"View Details", "Edit", "Assign To", "Inspection List"};
                if (options.size() == expectedColumns.length) {
                    for (int i = 0; i < options.size(); i++) {
                        ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
                    }
                }
            }
        }
        if(status.equals("InProgress")) {
            if(assignType.equals("assignTo")) {
                String expectedColumns[] = {"View Details", "Edit", "Assign To", "Complete Due Diligence Inspection","Cancel Due Diligence Inspection","Inspection List"};
                if (options.size() == expectedColumns.length) {
                    for (int i = 0; i < options.size(); i++) {
                        ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
                    }
                }
            }
        }
        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(options.get(i), "");
                break;
            }
        }
        explicitWait(4);
    }

    /**
     * USed to verify workgroup pre-populated in edit aside page
     * @param workgroup
     * @param tech
     */
    public void verifyWorkGroupInEditAside(String workgroup, String tech) {
        try {
            scrollToElement(driver.findElement(By.xpath("(//app-edit-site//*[@label='"+groupSkill+"'])[2]/..//div/button")));
            explicitWait(2);
            String workGroup1 = driver.findElement(By.xpath("(//app-edit-site//*[@label='"+groupSkill+"'])[2]/..//div/button")).getText();
            String tech1 = driver.findElement(By.xpath("(//app-edit-site//*[@label='Technician'])[2]/..//div/button")).getText();
            ValidateData("Validate Workgroup value pre-populated in edit aside panel", workgroup, workGroup1);
            ValidateContainsData("Validate Technician value pre-populated in edit aside panel", tech1, tech);
        }
        catch(Exception ex){
            scrollToElement(driver.findElement(By.xpath("(//app-edit-site//*[@label='"+groupSkill+"'])[1]/..//div/button")));
            explicitWait(2);
            String workGroup1 = driver.findElement(By.xpath("(//app-edit-site//*[@label='"+groupSkill+"'])[1]/..//div/button")).getText();
            String tech1 = driver.findElement(By.xpath("(//app-edit-site//*[@label='Technician'])[1]/..//div/button")).getText();
            ValidateData("Validate Workgroup value pre-populated in edit aside panel", workgroup, workGroup1);
            ValidateContainsData("Validate Technician value pre-populated in edit aside panel", tech1, tech);
        }
    }

    public void clickOnCancelEditAside() {
        explicitWait(3);
        scrollToBottomOfPage();
        driver.findElement(By.xpath("(//app-edit-site//raul-aside//raul-aside-footer//raul-aside-actions//raul-button[1])[2] //button")).click();
        explicitWait(3);
    }

    /**
     * Verify Workgroup pre-populated in Assign Tech aside page
     * @param workgroup
     * @param tech
     */
    public void verifyWorkgroupInAssignTech(String workgroup, String tech) {
        String workGroup1 = assignToWorkGroupDropdown.getText();
        String tech1 = assignToTechDropdown.getText();
        ValidateData("Validate Workgroup value in Assign Technician aside panel", workgroup, workGroup1);
        ValidateContainsData("Validate Technician value in Assign Technician aside panel", tech1, tech);
    }

    /**
     * this method is used to click the InspectionType dropdown and select the values
     *
     * @param text
     */
    public void selectInspectionType(String text) {
        explicitWait(5);
        click(inspectionTypeDropDown, "Click on 'Inspection DropDown'");
        explicitWait(2);
        for (int i = 0; i < inspectionTypeDropDownValues.size(); i++) {
            String dropDownOption = inspectionTypeDropDownValues.get(i).getText();
            if (dropDownOption.contains(text)) {

                click(inspectionTypeDropDownValues.get(i), "");
                break;
            }
        }
    }

    /**
     * this method is used to click the checklistType dropdown and select the values
     *
     * @param text
     */

    public void selectCheckListType(String text) {
        click(checkListTypeDropDown, "Click on 'checkList Type DropDown'");
        explicitWait(3);
        for (int i = 0; i < checkListTypeDropDownValues.size(); i++) {
            String dropDownOption = checkListTypeDropDownValues.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(checkListTypeDropDownValues.get(i), "");
                break;
            }
        }
    }

    /**
     * The below method is used to add and Complete Inspection
     *
     * @param inspectionType
     * @param checkListType
     */
    public void addInspectionToDdSite(String inspectionType, String checkListType,String area) {
        implicitWait();
        driver.findElement(By.xpath("//app-page-header//*[text()='New Inspection']/../../..//button")).click();
        explicitWait(3);
        selectInspectionType(inspectionType);
        explicitWait(2);
        if(inspectionType.equals("Common Area Inspection")) {
            selectCheckListType(checkListType);
            commonAreaText.sendKeys(area);
        }
        if(inspectionType.equals("Unit Inspection")) {
            selectBuilding("Other");
            unitText.sendKeys("101A");
        }
        explicitWait(3);
        WebElement submitBtn = driver.findElement(By.xpath("(//app-due-diligence-new-inspection//raul-aside//raul-aside-footer//raul-aside-actions//raul-button)[2]//button"));
        submitBtn.click();
        explicitWait(3);
    }

    /**
     * Complete DD inspection from List view
     * @return
     */
    public String completeInspectionFromList() {
        String inspectionNo = driver.findElement(By.xpath("//app-inspections-list//raul-simple-table//table//tbody//tr/td[1]//a")).getText();
        driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr//td[7]//app-raul-action//button")).click();
        explicitWait(2);
        driver.findElement(By.xpath("//bs-dropdown-container //button[@title='Complete Inspection']")).click();
        explicitWait(3);
        return inspectionNo;
    }

    /**
     * Verify Complete DD Pop up message
     * @param siteInfo1
     */
    public void verifyPopupMessage(String[] siteInfo1) {
        String msg1 = driver.findElement(By.xpath("(//app-due-diligence-modal //raul-modal //raul-modal-body//p)[1]")).getText();
        String msg2 = driver.findElement(By.xpath("(//app-due-diligence-modal //raul-modal //raul-modal-body//p)[2]")).getText();
        String expectedMsg = "You are about to complete the due diligence inspections for " + siteInfo1[1] + ". Any open inspections will be marked as completed.";
        ValidateContainsData("Validate Pop up message ", expectedMsg, msg1);
        ValidateContainsData("Validate Pop up message", "Do you wish to continue?", msg2);
    }

    public void closePopupMessage() {
        driver.findElement(By.xpath("(//app-due-diligence-modal //raul-modal//raul-modal-footer//raul-button)[3]//button")).click();
    }
    public void clickOnCompleteBtn() {
        driver.findElement(By.xpath("(//app-due-diligence-modal //raul-modal//raul-modal-footer//raul-button)[4]//button")).click();
        verifyToastMessage("Due Diligence Completed.");
    }

    /**
     * Verify completed DD site not displayed under Active tab
     * @param siteInfo1
     */
    public void verifyCompletedSiteInActiveTab(String[] siteInfo1) {
        isActiveTabSelected();
        String site = searchText.getAttribute("value");
        ValidateData("Search by site name is already entered in the search field",siteInfo1[1],site);
        String count = driver.findElement(By.xpath("(//app-due-diligence//form//raul-container-title)[1]")).getText();
        ValidateData("Verify completed dd site not displayed in active tab","0 Due Diligence",count);
    }

    /**
     * click on DD Completed tab
     */
    public void clickOnCompletedTab() {
        completedTab.click();
        explicitWait(3);
    }

    /**
     * Verify Completed site is located in Completed Tab
     */
    public void verifyCompletedSiteInCompletedTab() {
        explicitWait(3);
        String count = driver.findElement(By.xpath("(//app-due-diligence//form//raul-container-title)[1]")).getText();
        ValidateData("Verify completed dd site not displayed in active tab","1 Due Diligence",count);
    }

    /**
     * Used to click on three dots toggle option in completed tab and select the values
     * @param text
     */
    public void clickOnToggleBtnInCompletedTab(String text) {
        driver.findElement(By.xpath("//raul-simple-table//table//tr//td[7] //app-raul-action//button")).click();
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));
        explicitWait(3);
        if (text.equals("View Details")) {
            String expectedColumns[] = {"View Details", "View Inspections", "Re-open Due Diligence Inspection"};
            if (options.size() == expectedColumns.length) {
                for (int i = 0; i < options.size(); i++) {
                    ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
                }
            }
            for (int i = 0; i < options.size(); i++) {
                String dropDownOption = options.get(i).getText();
                if (dropDownOption.contains(text)) {
                    click(options.get(i), "");
                    break;
                }
            }
        } else {
            String expectedColumns[] = {"View Details", "View Inspections", "Generate Service Requests", "Re-open Due Diligence Inspection"};
            if (options.size() == expectedColumns.length) {
                for (int i = 0; i < options.size(); i++) {
                    ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
                }
            }
            for (int i = 0; i < options.size(); i++) {
                String dropDownOption = options.get(i).getText();
                if (dropDownOption.contains(text)) {
                    click(options.get(i), "");
                    break;
                }
            }
        }
        explicitWait(4);
    }
    public void clickOnToggleInProspectiveDetailPanel() {
        driver.findElement(By.xpath("//app-prospective-site-detail-panel//app-aside-component-header//app-raul-action//button")).click();
        explicitWait(3);
        int size = driver.findElements(By.xpath("//bs-dropdown-container //button")).size();
        List<WebElement> option = driver.findElements(By.xpath("//bs-dropdown-container //button"));
        ValidateData("Validate Only Re-open Due Diligence Inspection is Displayed by option count","2",String.valueOf(size));
        ValidateData("Validate Only Re-open Due Diligence Inspection is Displayed","Generate Service Requests",option.get(0).getText());
        ValidateData("Validate Only Re-open Due Diligence Inspection is Displayed","Re-open Due Diligence Inspection",option.get(1).getText());
    }

    /**
     * Assign Workgroup and Technician
     * @param wgp
     * @param tech
     */
    public void setAssignTechnicianAside(String wgp,String tech) {
        setAssignToWorkGroup(wgp);
        setAssignToTech(tech);
        WebElement submitBtn = driver.findElement(By.xpath("(//app-assign-due-diligence//raul-aside//raul-aside-footer//raul-aside-actions/raul-button)[4]//button"));
        submitBtn.click();
        verifyToastMessage("Service Request Successfully Assigned!");
    }

    /**
     * Verify Inspection status in Completed Tab
     * @param status1
     */
    public void verifyInspectionStatus(String status1) {
        List<WebElement> options = driver.findElements(By.xpath("//table//thead//th//div"));
        String expectedColumns[] = {"Number", "Location", "Created Date","Status","Checklist Name","Photos"};
        if (options.size() == expectedColumns.length) {
            for (int i = 0; i < options.size(); i++) {
                ValidateData("Validate the table headers", getText(options.get(i)), (expectedColumns[i]));
            }
        }
        String status2 = driver.findElement(By.xpath("//tbody//tr[1]/td[4]/span")).getText();
        ValidateData("Verify Inspection Status",status1, status2);
    }

    /**
     * This method is used to Re-open DD Inspection
     */
    public void clickOnReOpenDd() {
        clickOnToggleBtnInCompletedTab("Re-open Due Diligence Inspection");
        driver.findElement(By.xpath("//app-due-diligence//app-due-diligence-modal/raul-modal//raul-modal-footer//raul-button[2]//*[text() ='Re-open']/../..//button")).click();
        verifyToastMessage("Due Diligence reopened.");
        explicitWait(2);
    }
    /**
     * Verify In progress site not displayed in completed tab
     */
    public void verifySiteNotDisplayedInCompletedTab() {
        String count = driver.findElement(By.xpath("(//app-due-diligence//form//raul-container-title)[1]")).getText();
        ValidateData("Verify Site not displayed in completed Tab","0 Due Diligence",count);
    }

    /**
     * Verify Inspection status in Active tab
     * @param status1
     */
    public void verifyInsStatusInActiveTab(String status1) {
        List<WebElement> options = driver.findElements(By.xpath("//table//thead//th//div"));
        String expectedColumns[] = {"Number", "Site Name", "Created Date","Status","Assigned to"};
        if (options.size() == expectedColumns.length) {
            for (int i = 0; i < options.size(); i++) {
                ValidateData("Validate the table headers", getText(options.get(i)), (expectedColumns[i]));
            }
        }
        String status2 = driver.findElement(By.xpath("//tbody//tr/td[4]/span")).getText();
        ValidateData("Verify Inspection Status",status1, status2);
    }

    /**
     * Verify Inspection number and status
     * @param insNum
     * @param status1
     */
    public void verifyDdInspectionStatus(String insNum, String status1) {
        explicitWait(4);
        String ins = driver.findElement(By.xpath("//table//tr//td[1]//div//a")).getText();
        System.out.println("Before"+ins.trim());
        System.out.println("after"+ insNum.trim());
        ValidateContainsData("Verify Inspection Number", insNum.trim(),ins.trim());
        String status2 = driver.findElement(By.xpath("//table//tr//td[4]//span")).getText();
        ValidateData("Verify Inspection Status", status1,status2);
    }

    /**
     * Click on hyperlink and navigate to DD Inspection list page
     * @return
     */
    public String goToDdInspectionList() {
        explicitWait(2);
        scrollToTopOfPage();
        explicitWait(2);
        driver.findElement(By.xpath("//app-page-header//raul-breadcrumbs//a")).click();
        explicitWait(3);
        String inspectionNo = driver.findElement(By.xpath("//table//tbody//tr/td[1]//a")).getText();
        return inspectionNo;
    }

    /**
     * Click on DD hyperlink and navigate to DD Inspection list Page
     */
    public void clickOnDdInsLink() {
        driver.findElement(By.xpath("//raul-breadcrumbs//raul-breadcrumb//a")).click();
    }

    /**
     * Verify Inspection number and status of Multiple Inspections in DD Sites
     * @param insNum1
     * @param insNum2
     * @param status1
     * @param status2
     */
    public void verifyMultipleInsStatusInDd(String insNum1,String insNum2,String status1, String status2) {
        String ins1 = driver.findElement(By.xpath("//table//tr[1]//td[1]//div//a")).getText();
        ValidateData("Verify Inspection Number", insNum1,ins1);
        String status3 = driver.findElement(By.xpath("//table//tr[1]//td[4]//span")).getText();
        ValidateData("Verify Inspection Status", status1,status3);
        String ins2 = driver.findElement(By.xpath("//table//tr[2]//td[1]//div//a")).getText();
        ValidateData("Verify Inspection Number", insNum2,ins2);
        String status4 = driver.findElement(By.xpath("//table//tr[2]//td[4]//span")).getText();
        ValidateData("Verify Inspection Status", status2,status4);
    }

    /**
     * Used to click and select the Building options
     */
    public void selectBuilding(String text) {
        click(buildingDropDown, "Click on 'building Type DropDown'");
        explicitWait(3);
        for (int i = 0; i < buildingDropDownValues.size(); i++) {
            String dropDownOption = buildingDropDownValues.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(buildingDropDownValues.get(i), "");
                driver.findElement(By.xpath(" //app-due-diligence-modal//raul-modal-body//raul-input/div/div//input")).sendKeys("1");
                driver.findElement(By.xpath(" //app-due-diligence-modal//raul-modal-footer//raul-button//*[text() ='Add']/../..//button")).click();
                break;
            }
        }
    }

    /**
     * click on checklist comments
     */
    public void clickOnResponse() {
        scrollDown();
        List<WebElement> element = driver.findElements(By.cssSelector("raul-accordion-item-panel raul-grid raul-grid-body raul-grid-row raul-grid-cell:nth-child(2) div>div>div:nth-child(1)  raul-radio:nth-child(1) input"));
        for (int i = 0; i < element.size(); i++) {
            jsClick(element.get(i), "");
        }
        explicitWait(4);
    }
    public void clickOnSaveResponse() {
        scrollDown();
        saveResponses.click();

    }

    /**
     * click on checklist name
     */
    public void clickOnCheckListName() {
        driver.findElement(By.xpath("//table//tr/td[5]//a")).click();
        explicitWait(2);
    }
    public void verifySavedResponses(int number) {
        explicitWait(3);
        scrollDown();
        explicitWait(3);
        List<WebElement> element = driver.findElements(By.cssSelector("raul-accordion-item-panel raul-grid raul-grid-body raul-grid-row raul-grid-cell:nth-child(2) div>div>div:nth-child("+number+")  raul-radio:nth-child(1) input"));
        for (int i = 0; i < element.size(); i++) {
            boolean check = element.get(i).isSelected();
            ValidateData("Verify response is saved ", "true",String.valueOf(check));
        }
    }

    public void clickResponse(int number) {

        List<WebElement> element = driver.findElements(By.cssSelector("raul-accordion-item-panel raul-grid raul-grid-body raul-grid-row raul-grid-cell:nth-child(2) div>div>div:nth-child("+number+")  raul-radio:nth-child(1) input"));
        for (int i = 0; i < element.size(); i++) {
            jsClick(element.get(i), "");
        }
    }

    /**
     * this method is used to click on the first row selected indexes.
     * @param number
     */
    public void clickFirstResponse(int number) {
        scrollUp();
        List<WebElement> element = driver.findElements(By.cssSelector("raul-accordion-item-panel raul-grid raul-grid-body raul-grid-row raul-grid-cell:nth-child(2) div>div>div:nth-child("+number+")  raul-radio:nth-child(1) input"));
        for (int i = 0; i < 1; i++) {
            jsClick(element.get(i), "");
        }
    }

    public void selectValueFromDropDown() {
        click(selectOptionDropDown, "");
        explicitWait(3);
        for (int i = 0; i < selectOptionDropDownOptions.size(); i++) {
            click(selectOptionDropDownOptions.get(1), "Selected the dropdown value" + selectOptionDropDownOptions.get(1).getText());
            break;
        }
    }

    public void selectValuesFromDropDown() {
        scrollUp();
        explicitWait(3);
        for (int i = 1; i < dropDownOption.size(); i++) {
            click(dropDownOption.get(i),"");
            explicitWait(1);

            List<WebElement> eles=driver.findElements(By.xpath("(//raul-accordion-item-panel//raul-grid//raul-grid-body// raul-grid-row //raul-grid-cell//raul-select[@placeholder='Select an option'])["+i+"]//raul-option//div/div"));
            //Selecting the first drop down option
            jsClick(eles.get(0),"");
            if(driver.findElement(By.xpath("//*[@id='modalDD']//div[@class='r-modal-body']//input")).isDisplayed())
            {
                WebElement other=driver.findElement(By.xpath("//*[@id='modalDD']//div[@class='r-modal-body']//input"));
                other.sendKeys("auto");
                explicitWait(2);
                driver.findElement(By.xpath("//*[@id='modalDD']//div[@class='r-modal-body']//input/../../../../../../../..//raul-modal-footer//raul-button[2]//div[2]/..//button")).click();
                explicitWait(1);
            }

        }
        explicitWait(2);
    }

    public void EnterQuantity() {

        explicitWait(3);
        for (int i = 0; i < quantityInputTxt.size()-1; i++) {
            sendKeys(quantityInputTxt.get(i),"1","");
        }

        explicitWait(3);
    }

    /**
     * click on Complete button
     */

    public void clickOnCompleteResponse() {
        scrollToBottomOfPage();
        completeResponses.click();
        explicitWait(3);
    }

    public void clickLastResponse(int number) {
        scrollDown();
        List<WebElement> element = driver.findElements(By.cssSelector("raul-accordion-item-panel raul-grid raul-grid-body raul-grid-row raul-grid-cell:nth-child(2) div>div>div:nth-child("+number+")  raul-radio:nth-child(1) input"));
        scrollDown();
        jsClick(element.get(element.size()-1), "");
        explicitWait(10);

    }
    public void verifyAfterSavedResponses(int number) {
        scrollDown();
        List<WebElement> element = driver.findElements(By.cssSelector("raul-accordion-item-panel raul-grid raul-grid-body raul-grid-row raul-grid-cell:nth-child(2) div>div>div:nth-child("+number+")  raul-radio:nth-child(1) input"));
        for (int i = 0; i < element.size()-1; i++) {
            boolean check = element.get(i).isSelected();
            ValidateData("Verify response is saved ", "true",String.valueOf(check));
        }
    }

    public String inspectionNumber()
    {
        scrollToTopOfPage();
        WebElement insNo=driver.findElement(By.xpath("//app-page-header//raul-breadcrumbs//raul-breadcrumb[2]"));
        return insNo.getText().replace("(Unit inspection)","").replace("(Common area inspection)","").trim();
    }

    public void overFlowOptions(String text) {

        explicitWait(2);
        for (int i = 0; i < bsDropdownOptions.size(); i++) {
            String dropDownOption = bsDropdownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(bsDropdownOptions.get(i), "");
                break;
            }
        }
    }

    public void ClickLastAddItem()
    {
        scrollToBottomOfPage();
        // List<WebElement> addItems=driver.findElements(By.xpath("//*[text()=' Add Item ']/../..//button"));
        explicitWait(1);
        click(addItems.get(addItems.size()-1),"");
    }

    public void VerifyAddress()
    {
        ValidateData("Validate Address2 value in Edit Aside Panel", "address2", editAsideAddress2Text.getAttribute("value"));
        ValidateData("Validate Address3 value in Edit Aside Panel", "address3", editAsideAddress3Text.getAttribute("value"));

    }

    public void verifyFullSiteInfoInProspectivePanel(String[] siteInfo2, String country) {
        String siteName = driver.findElement(By.xpath("(//app-prospective-site-detail-panel//raul-list-item //raul-list-item-subtitle)[1]")).getText();
        String address = driver.findElement(By.xpath("(//app-prospective-site-detail-panel//raul-list-item //raul-list-item-subtitle)[2]")).getText();
        ValidateData("Validate Site Name in Prospective aside panel", siteInfo2[1], siteName);
        if (country.equals("United States")) {
            ValidateData("Validate Site address in Prospective aside panel", siteInfo2[2]+ "," +" address2, address3" + ", " + siteInfo2[3]+", AL, "+siteInfo2[5], address);
        }
        if (country.equals("Canada")) {
            ValidateData("Validate Site address in Prospective aside panel", siteInfo2[2]+ "," +" address2, address3"  + ", " + siteInfo2[3]+", AB, "+siteInfo2[5], address);
        }
        if (country.equals("Other")) {
            ValidateData("Validate Site address in Prospective aside panel", siteInfo2[2]+ "," +" address2, address3" +", Chicago", address);
        }
    }
    /**
     * This method is used to validate the search bar test conditions
     */
    public String[] verifySearchBar() {
        String beforeCount = ddInProgressCountInActiveTab();
        searchText.sendKeys("q");
        String afterCount1 = ddInProgressCountInActiveTab();
        ValidateData("Validate Completed list is not responding to single char search and the DD completed count remains same", beforeCount, afterCount1);
        searchText.clear();
        searchText.sendKeys("qw");
        String afterCount2 = ddInProgressCountInActiveTab();
        ValidateData("Validate Completed list is not responding to two char search and the DD completed count remains same", beforeCount, afterCount2);
        searchText.clear();
        searchText.sendKeys("qw#");
        explicitWait(3);
        String afterCount3 = ddInProgressCountInActiveTab();
        ValidateData("Validate Completed list is responding to three char search and return no items", "0", afterCount3);
        searchText.clear();
        searchText.sendKeys("Site");
        String result = driver.findElement(By.xpath("//table//tbody//tr[1]//td[2]/span")).getText();
        ValidateData("Validate Completed list is responding to the search keyword and returns the matched data", "true", String.valueOf(result.contains("Site")));
        searchText.clear();
        WebElement ele=driver.findElement(By.cssSelector("raul-simple-table tbody tr:nth-child(1) td:nth-child(2) span"));
        WebElement ele1=driver.findElement(By.cssSelector("raul-simple-table tbody tr:nth-child(2) td:nth-child(2) span"));
        WebElement ele2=driver.findElement(By.cssSelector("raul-simple-table tbody tr:nth-child(3) td:nth-child(2) span"));
        String x=ele.getText();
        String x1=ele.getText();
        String x2=ele.getText();
        String[] siteInfo = {x, x1};

        searchText.sendKeys(x1);
        explicitWait(3);
        WebElement row1Data = driver.findElement(By.xpath("//table//tbody//tr[1]//td[2]/span"));
        ValidateData("Validate Completed list is responding to the search by site name and returns the matched data", "true", String.valueOf(row1Data.getText().equals(x1)));
        return siteInfo;
    }
    public void clearSearchFilter() {
        driver.findElement(By.xpath("//raul-filter-bar//raul-input//button")).click();
        explicitWait(2);
    }

    /**
     * Validate Filter by created date
     */
    public void filterByDateRange() {
        waitForPageElement(datePicker, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "Date Field Display");
        String iD = getUSDateToday(prodDtFormat);
        datePicker.click();
        datePicker.sendKeys(iD + "-" + iD);
        keyBoardEvents("ENTER");
        explicitWait(8);
        WebElement dateField = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]/td[3]"));
        ValidateContainsData("Validate Filter by create date", iD, dateField.getText());
    }

    /**
     * Verify selected filter option cleared and switched to default filter option
     */
    public void verifyFilterOptionsCleared() {
        waitForPageElement(filterDropdown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "Filter dropdown Display");
        String option = filterDropdown.getText();
        ValidateData("Validate filter option gets cleared and switch to default value while switching between tabs", "Property name", option);
        explicitWait(2);
        String ddTitleCount = ddInProgressCountInActiveTab();
        scrollToBottomOfPage();
        String totalRowCount = driver.findElement(By.xpath("//raul-paging-bar")).getAttribute("total-rows");
        ValidateData("Validate the filtered data gets cleared", totalRowCount, ddTitleCount);
        scrollToTopOfPage();
    }

    /**
     * Filter Dropdown using Technician dropdown and verify filter option in both DD Active and Completed Tab
     */
    public void verifyTechnicianDropDown() {
        WebElement techFilter = driver.findElement(By.xpath("//app-due-diligence//raul-filter-bar/div[3]//raul-select/div//button"));
        waitForPageElement(techFilter, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "Tech filter dropdown");

        ValidateData("Validate Technician filter drop down is displayed", "Select an option", techFilter.getText());
        techFilter.click();
        explicitWait(2);
        WebElement searchField = driver.findElement(By.xpath("(//raul-filter-bar//raul-select)[2]/div/div//raul-icon[@icon='search']/..//input"));
        String searchText = searchField.getAttribute("placeholder");
        ValidateData("Validate search text box is displayed", "Search", searchText);
        List<WebElement> techList = driver.findElements(By.xpath("(//raul-filter-bar//raul-select)[2]/div/div//*[@role='listbox']//raul-option//div/div"));

        String techName = techList.get(1).getText().trim();

        String tech1 = techList.get(5).getText().trim();
        System.out.println("techName" + techName);
        System.out.println("techName" + techList.get(1).getText());
        ValidateData("Validate Select All option is displayed", "Select All", techList.get(0).getText());
        ValidateData("Validate Filter By Technician name is displayed", techName, techList.get(1).getText());
        searchField.click();
        searchField.sendKeys(techName);
        techList.get(1).click();
        explicitWait(2);
        ValidateData("Validate Tech Filter drop down value", techName, techFilter.getText().trim());
        try {
            String assignedTech = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]/td[6]")).getText();
            ValidateData("Validate Dynamic table Filtered using search by Tech Name text", techName, assignedTech);
        } catch (Exception ex) {
            String assignedTech1 = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]/td[5]")).getText();
            ValidateData("Validate Dynamic table Filtered using search by Tech Name text", techName, assignedTech1);
        }
        driver.navigate().refresh();
        clickOnFilterDropdown("Assigned To");
        explicitWait(5);
        driver.findElement(By.xpath("//app-due-diligence//raul-filter-bar/div[3]//raul-select/div//button")).click();
        explicitWait(2);
        driver.findElements(By.xpath("(//raul-filter-bar//raul-select)[2]/div/div//*[@role='listbox']//raul-option//div/div")).get(0).click();
        explicitWait(8);
       /* try {
            List<WebElement> filteredTechList = driver.findElements(By.xpath("//raul-simple-table//table//tbody//tr//td[6]"));
            List<String> technicianListText = filteredTechList.stream().map(s -> s.getText()).collect(Collectors.toList());
            ValidateData("Validate Dynamic table Filtered using Select All option", "true", String.valueOf(technicianListText.contains(techName)));
        } catch (Exception ex) {
            List<WebElement> filteredTechList1 = driver.findElements(By.xpath("//raul-simple-table//table//tbody//tr//td[5]"));
            List<String> technicianListText1 = filteredTechList1.stream().map(s -> s.getText()).collect(Collectors.toList());
            ValidateData("Validate Dynamic table Filtered using Select All option", "true", String.valueOf(technicianListText1.contains(techName)));
            keyBoardEvents("TAB");
            explicitWait(5);
        }*/
        driver.navigate().refresh();
        clickOnFilterDropdown("Assigned To");
        explicitWait(5);
        driver.findElement(By.xpath("//app-due-diligence//raul-filter-bar/div[3]//raul-select/div//button")).click();
        explicitWait(3);
        driver.findElements(By.xpath("(//raul-filter-bar//raul-select)[2]/div/div//*[@role='listbox']//raul-option//div/div")).get(5).click();
        explicitWait(3);
        try {
            String rowData = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr//td[6]")).getText();
            ValidateData("Validate Dynamic table Filtered using search by Tech Name text", tech1, rowData);
        } catch (Exception ex) {
            String rowData1 = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr//td[5]")).getText();
            ValidateData("Validate Dynamic table Filtered using search by Tech Name text", tech1, rowData1);
        }
    }

    /**
     * Used to validate Filter dropdown option in completed tab
     */
    public void validateCompletedTabDropdownValues() {
        filterDropdown.click();
        explicitWait(2);
        String[] expectedOptions = {"Property name", "Created date", "Completed date", "Assigned To"};
        if (filterDropdownOptions.size() == expectedOptions.length) {
            for (int i = 0; i < filterDropdownOptions.size(); i++) {
                ValidateContainsData("Validate the dropdown values", getText(filterDropdownOptions.get(i)), (expectedOptions[i]));
            }
        }
        filterDropdown.click();
    }

    /**
     * Used to validate drop down options in Active tab
     */
    public void validateActiveTabDropdownValues() {
        ValidateData("Validate default dropdown option selected", "Property name", filterDropdown.getText());
        filterDropdown.click();
        explicitWait(2);
        String[] expectedOptions = {"Property name", "Status", "Created date", "Assigned To"};
        if (filterDropdownOptions.size() == expectedOptions.length) {
            for (int i = 0; i < filterDropdownOptions.size(); i++) {
                ValidateContainsData("Validate the dropdown values", getText(filterDropdownOptions.get(i)), (expectedOptions[i]));
            }
        }
        filterDropdown.click();
    }

    public void validateSearchSiteIsDisplayed() {
        String count = driver.findElement(By.xpath("(//app-due-diligence//form//raul-container-title)[1]")).getText();
        ValidateData("Verify dd site displayed ", "1 Due Diligence", count);
    }

    public void verifySearchFieldIsCleared() {
        ValidateData("Validate Search data gets cleared", "true", String.valueOf(searchText.getText().isEmpty()));
    }

    public void clearFilterByDateRange() {
        datePicker.click();
        datePicker.clear();
        keyBoardEvents("ENTER");
        waitForPageLoad();
    }

    /**
     * Validate Filter option using status in DD Active Tab
     */
    public void filterByStatusInDdActiveTab() {
        waitForPageElement(filterDropdown1, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "element displayed");
        filterDropdown1.click();
        explicitWait(2);
        List<WebElement> statusList = driver.findElements(By.xpath("(//raul-filter-bar//raul-select)[2]//div//div//raul-option/div"));
        String[] expectedOptions = {"Select All", "New", "In-Progress"};
        if (statusList.size() == expectedOptions.length) {
            for (int i = 0; i < statusList.size(); i++) {
                ValidateData("Validate Status Dropdown value", getText(statusList.get(i)), expectedOptions[i]);
            }
        }
        String beforeCount = ddInProgressCountInActiveTab();
        statusList.get(0).click();
        scrollToBottomOfPage();
        String totalRowCount = driver.findElement(By.xpath("//raul-paging-bar")).getAttribute("total-rows");
        ValidateData("Validate filter by Select All Status", totalRowCount, beforeCount);
        scrollToTopOfPage();
        statusList.get(0).click();
        statusList.get(1).click();
        explicitWait(2);
        WebElement statusColumn = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[4]/span"));
        ValidateData("Validate Filter dropdown option", "New", filterDropdown1.getText());
        ValidateData("Validate filter by New Status", "New", statusColumn.getText());
        statusList.get(1).click();
        statusList.get(2).click();
        filterDropdown1.click();
        explicitWait(2);
        WebElement statusColumn1 = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[4]/span"));
        ValidateData("Validate Filter dropdown option", "In-Progress", filterDropdown1.getText());
        ValidateData("Validate filter by New Status", "In progress", statusColumn1.getText());
    }

    /**
     * Used to add Unit Inspection
     *
     * @param inspectionType
     * @param unit
     */
    public void addUnitInspection(String inspectionType, String unit) {
        implicitWait();
        driver.findElement(By.xpath("//app-page-header//*[text()='New Inspection']/../../..//button")).click();
        explicitWait(3);
        selectInspectionType(inspectionType);
        explicitWait(2);

        if (inspectionType.equals("Unit Inspection")) {
            selectBuilding("Other");
            unitText.sendKeys(unit);
        }
        WebElement submitBtn = driver.findElement(By.xpath("(//app-due-diligence-new-inspection//raul-aside//raul-aside-footer//raul-aside-actions//raul-button)[2]//button"));
        submitBtn.click();
        explicitWait(3);
    }

    /**
     * Used to select the filter option in DD Inspection
     *
     * @param text
     */
    public void inspectionFilter(String text) {
        ddInsFilterDropdown.click();
        explicitWait(2);
        for (int i = 0; i < ddInsFilterDropdownValues.size(); i++) {
            String dropDownOption = ddInsFilterDropdownValues.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(ddInsFilterDropdownValues.get(i), "");
                break;
            }
        }
    }


    /**
     * Verify basic filter option in DD Inspection
     *
     * @param insNum
     */
    public void verifyBasicInsFilterOptions(String insNum) {
        String expectedColumns[] = {"Unit number", "Inspection number", "Common area", "Created date", "Status"};
        ValidateData("Verify Default filter option is set as Unit number", "Unit number", ddInsFilterDropdown.getText());
        ddInsFilterDropdown.click();
        explicitWait(2);
        if (ddInsFilterDropdownValues.size() == expectedColumns.length) {
            for (int i = 0; i < ddInsFilterDropdownValues.size(); i++) {
                ValidateContainsData("Validate the dropdown values", getText(ddInsFilterDropdownValues.get(i)), (expectedColumns[i]));
            }
        }
        searchInspection.sendKeys("101A");
        explicitWait(2);
        String location = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr//td[2]/span")).getText();
        ValidateData("Validate filter by Unit number", "101A", location);
        clearSearchFilter();
        searchInspection.sendKeys("101");
        explicitWait(5);
        int rowCount = driver.findElements(By.xpath("//raul-simple-table//table//tbody//tr")).size();
        for (int i = 0; i < rowCount; i++) {
            String location1 = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[" + (i + 1) + "]//td[2]/span")).getText();
            ValidateData("Validate filter by Unit number", "true", String.valueOf(location1.contains("101")));
        }
        clearSearchFilter();
        inspectionFilter("Inspection number");
        explicitWait(2);
        searchInspection.sendKeys(insNum);
        explicitWait(2);
        String insNum2 = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr/td[1]//a")).getText();
        ValidateData("Validate filter by Inspection number", insNum, insNum2);
        clearSearchFilter();
    }

    /**
     * Verify Filter by Inspection status - for DD InProgress Status
     *
     * @param insNum
     */
    public void filterInsStatusWithInProgressDd(String insNum) {
        inspectionFilter("Status");
        WebElement insCount = driver.findElement(By.xpath("//app-inspections-list//form//raul-container-title"));
        String beforeCount = insCount.getText().split(" ")[0].trim();
        insStatusFilterDropdown.click();
        List<WebElement> statusList = driver.findElements(By.xpath("(//app-inspections-list//raul-select)[2]/div/div//*[@role='listbox']//raul-option//div/div"));
        statusList.get(0).click();
        String totalRowCount = driver.findElement(By.xpath("//raul-paging-bar")).getAttribute("total-rows");
        ValidateData("Validate filter by Select All Status", totalRowCount, beforeCount);
        statusList.get(0).click();
        statusList.get(1).click();
        explicitWait(3);
        WebElement statusColumn = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[4]/span"));
        ValidateData("Validate Filter dropdown option", "Saved", insStatusFilterDropdown.getText());
        ValidateData("Validate filter by Saved Status", "Saved", statusColumn.getText());
        statusList.get(1).click();
        statusList.get(2).click();
        explicitWait(2);
        WebElement statusColumn1 = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[4]/span"));
        ValidateData("Validate Filter dropdown option", "Complete", insStatusFilterDropdown.getText());
        ValidateData("Validate filter by Completed Status", "Completed", statusColumn1.getText());
        statusList.get(1).click();
        explicitWait(2);
        insStatusFilterDropdown.click();
        WebElement statusColumn3 = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[4]/span"));
        WebElement statusColumn4 = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[2]//td[4]/span"));
        ValidateData("Validate Filter dropdown option", "2 options selected", insStatusFilterDropdown.getText());
        ValidateData("Validate dynamic table displays Saved and Completed Status data", "Completed", statusColumn3.getText());
        ValidateData("Validate dynamic table displays Saved and Completed Status data", "Saved", statusColumn4.getText());
    }

    /**
     * Filter Inspection by Common area
     *
     * @param commonArea
     */
    public void filterInsByCommonArea(String commonArea) {
        inspectionFilter("Common area");
        searchInspection.sendKeys(commonArea);
        String location = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr/td[2]/span")).getText();
       explicitWait(5);
        ValidateData("Validate filter by Inspection number", commonArea.toLowerCase(), location.toLowerCase());
        clearSearchFilter();
    }

    public void filterByInsCreatedDate() {
        inspectionFilter("Created date");
        filterByDateRange();
        clearFilterByDateRange();
    }

    /**
     * The below method is used to Filter Inspection by status - for a DD site Completed
     */
    public void filterInsStatusWithCompletedDd() {
        inspectionFilter("Status");
        String expectedColumns[] = {"Select All", "Saved", "Complete", "Incomplete"};
        insStatusFilterDropdown.click();
        explicitWait(2);
        if (insStatusFilterDropdownValues.size() == expectedColumns.length) {
            for (int i = 0; i < insStatusFilterDropdownValues.size(); i++) {
                ValidateContainsData("Validate the dropdown values", getText(insStatusFilterDropdownValues.get(i)), (expectedColumns[i]));
            }
        }
        WebElement insCount = driver.findElement(By.xpath("//app-inspections-list//form//raul-container-title"));
        String beforeCount = insCount.getText().split(" ")[0].trim();
        List<WebElement> statusList = driver.findElements(By.xpath("(//app-inspections-list//raul-select)[2]/div/div//*[@role='listbox']//raul-option//div/div"));
        statusList.get(0).click();
        String totalRowCount = driver.findElement(By.xpath("//raul-paging-bar")).getAttribute("total-rows");
        ValidateData("Validate filter by Select All Status", totalRowCount, beforeCount);
        statusList.get(0).click();
        statusList.get(2).click();
        explicitWait(3);
        WebElement statusColumn = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[4]/span"));
        ValidateData("Validate Filter dropdown option", "Complete", insStatusFilterDropdown.getText());
        ValidateData("Validate filter by Saved Status", "Completed", statusColumn.getText());
        statusList.get(2).click();
        statusList.get(3).click();
        explicitWait(3);
        WebElement statusColumn1 = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[4]/span"));
        ValidateData("Validate Filter dropdown option", "Incomplete", insStatusFilterDropdown.getText());
        ValidateData("Validate filter by Completed Status", "Incomplete", statusColumn1.getText());
        statusList.get(2).click();
        //keyBoardEvents("TAB");
         explicitWait(3);
        insStatusFilterDropdown.click();
        explicitWait(2);
        WebElement statusColumn2 = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[4]/span"));
        WebElement statusColumn3 = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[2]//td[4]/span"));
        ValidateData("Validate Filter dropdown option", "2 options selected", insStatusFilterDropdown.getText());
        ValidateData("Validate dynamic table displays Saved and Completed Status data", "Completed", statusColumn2.getText());
        ValidateData("Validate dynamic table displays Saved and Completed Status data", "Incomplete", statusColumn3.getText());
    }

    /**
     * Used to create a New DD Site
     * @param country
     * @param address
     * @param city
     * @param state
     * @param zipcode
     * @param unit
     * @param commonArea
     * @param wgp
     * @return
     */
    public String[] createNewSite(String country, String address, String city, String state, String zipcode, String unit, String commonArea, String wgp) {
        clickOnNewSite();

        String[] siteInfo2 = enterNewSiteInfo(country, address, city, state, zipcode, unit, commonArea);
        if (wgp.equals("assign")) {
            assignWorkGroup("Electrician", technicianNameRPFautomationuser);
        }
        clickOnSubmitBtn();
        explicitWait(4);
        return siteInfo2;
    }
    public String[] validateCompletedSiteInCompletedTab() {
        clickOnCompletedTab();
        validateCompletedTabDropdownValues();
        clickOnFilterDropdown("Property name");
        String[] siteInfo = verifySearchBar();
        return siteInfo;
    }

    public void validateCompletedSiteInActiveTab(String[] siteInfo) {
        clickOnActiveTab();
        explicitWait(2);
        isActiveTabSelected();
        clickOnFilterDropdown("Property name");
        searchEnteredText(siteInfo);
        verifyCompletedSiteInActiveTab(siteInfo);
    }

    /**
     * Verify Basic Filter Option in Completed Tab
     * @param siteInfo
     */
    public void verifyFilterOptionInCompletedTab(String[] siteInfo) {
        clickOnCompletedTab();
        clickOnFilterDropdown("Property name");
        searchEnteredText(siteInfo);
        verifyCompletedSiteInCompletedTab();
        clearSearchFilter();
        clickOnFilterDropdown("Created date");
        filterByDateRange();
        clickOnActiveTab();
        verifyFilterOptionsCleared();
        clickOnCompletedTab();
        verifyFilterOptionsCleared();
        clickOnFilterDropdown("Completed date");
        filterByDateRange();
        clickOnActiveTab();
        verifyFilterOptionsCleared();
        clickOnCompletedTab();
        verifyFilterOptionsCleared();
        clickOnFilterDropdown("Assigned To");
        verifyTechnicianDropDown();
    }

    public void validateActiveSiteInActiveTab(String[] siteInfo) {
        isActiveTabSelected();
        validateActiveTabDropdownValues();
        searchEnteredText(siteInfo);
        validateSearchSiteIsDisplayed();
    }

    public void validateActiveSiteInCompletedTab(String[] siteInfo) {
        clickOnCompletedTab();
        clickOnFilterDropdown("Property name");
        searchEnteredText(siteInfo);
        verifySiteNotDisplayedInCompletedTab();
    }

    /**
     * Validate Basic Filter Option in Active Tab
     */
    public void filterOptionInActiveTab() {
        clickOnActiveTab();
        verifySearchFieldIsCleared();
        clickOnFilterDropdown("Status");
        filterByStatusInDdActiveTab();
        clickOnCompletedTab();
        verifyFilterOptionsCleared();
        clickOnActiveTab();
        verifyFilterOptionsCleared();
        clickOnFilterDropdown("Created date");
        filterByDateRange();
        clearFilterByDateRange();
        clickOnFilterDropdown("Assigned To");
        verifyTechnicianDropDown();
    }

    /**
     * Complete DD
     */
    public void completeDueDiligenceIns() {
        clickOnToggleOption("Complete Due Diligence Inspection", "InProgress", "assignTo");
        clickOnCompleteBtn();
    }

    /**
     * Validate Inspection Filter option in DD Completed Tab
     * @param siteInfo1
     * @param insNumber1
     */
    public void validateInsFilterOptionInCompletedTab(String[] siteInfo1, String insNumber1) {
        clickOnFilterDropdown("Property name");
        searchEnteredText(siteInfo1);
        clickOnToggleBtnInCompletedTab("View Inspections");
        verifyBasicInsFilterOptions(insNumber1);
        filterInsByCommonArea("clubhouse");
        explicitWait(7);
        filterByInsCreatedDate();
        explicitWait(3);
        filterInsStatusWithCompletedDd();
    }

    /**
     * Verify DD Site data in Prospective aside Panel
     * @param siteInfo2
     * @param country
     */
    public void verifyProspectiveSiteData(String[] siteInfo2, String country) {
        ValidateData("Validate Prospective panel Title", "Due Diligence", prospectivePanelTitle.getText());
        ValidateData("Validate Prospective panel Title", "Site Number " + siteNumber.getText(), prospectivePanelSiteInfo.getText());
        verifySiteInfoInProspectivePanel(siteInfo2, country);
        verifySiteAttributesInProspectivePanel(siteInfo2);
    }

    /**
     * Search DD site by Property Name
     * @param siteInfo1
     */
    public void searchDdSite(String[] siteInfo1) {
        explicitWait(4);
        clickOnFilterDropdown("Property name");
        searchEnteredText(siteInfo1);
        explicitWait(2);
    }

/*
    this method is used to validate the Checklist names in General Tab Inspection List
*/

    public void validateInspectionGeneralTabCheckListNames(String insType, String checklist) {

        explicitWait(3);

        List<String> expectedTitles = null;

        if(insType.equalsIgnoreCase("Unit Inspection")) {
            expectedTitles = Arrays.asList("Bathroom(s)", "Bedroom(s)", "Dining room", "Entrance/Halls", "Kitchen", "Living room", "Other equipment");
        }

        else if(insType.equalsIgnoreCase("Common Area Inspection") && checklist.equalsIgnoreCase("Inside")){
            expectedTitles = Arrays.asList("Basement/Garage/Carport", "Closet/Utility/Mechanical", "Community Room", "Day Care", "Halls/Corridors/Stairs", "Health & Safety", "Kitchen", "Laundry Room",
                                           "Lobby", "Office", "Other Community Spaces", "Patio/Porch/Balcony", "Pools & Related Structures", "Restrooms/Pool Structures", "Storage", "Trash Collection Areas");
        }
        else if(insType.equalsIgnoreCase("Common Area Inspection") && checklist.equalsIgnoreCase("Outside")){
            expectedTitles = Arrays.asList("Fencing & Gates", "Grounds", "Health & Safety", "Mailboxes/Project Signs", "Market Appeal", "Parking Lots/Driveways/Roads", "Play Areas & Equipment",
                                           "Refuse Disposal", "Retaining Walls", "Storm Drainage", "Walkways/Steps");

        }
        if (ddNewInsGeneralTabCheckListNames.size() == expectedTitles.size()) {
            for (int i = 0; i < ddNewInsGeneralTabCheckListNames.size(); i++) {
                System.out.println(getText(ddNewInsGeneralTabCheckListNames.get(i)));
                ValidateData("Validate the General Tab Checklist Names",getText(ddNewInsGeneralTabCheckListNames.get(i)),(expectedTitles.get(i)));
            }
        }

    }

    /*this method is used to validate the Check List Items in General Tab Inspection List*/

    public void validateInspectionGeneralTabCheckListItems(String insType, String checklist) {

        explicitWait(3);

        List<String> expectedTitles = null;

        if(insType.equalsIgnoreCase("Unit Inspection")) {

            expectedTitles = Arrays.asList("Sink/Faucets - Water Pressure & Hot Water", "Shower/Tub - Water Pressure & Hot Water", "Curtain rack/Door", "Towel rack", "Toilet", "Doors/Locks", "Floor/Coverings", "Walls/Coverings", "Ceiling", "Windows/Coverings", "Closets - Floor/Walls/Ceiling, Shelves/Rods, Lighting", "Cabinets", "Exhaust Fan", "Lighting - Fixtures, Bulbs, Switches, & Timers", "Electrical Outlets",
                                           "Doors & Locks", "Floor/Coverings", "Walls/Coverings", "Ceiling", "Windows/Coverings", "Closets - Floor/Walls/Ceiling, Shelves/Rods, Lighting", "Lighting - Fixtures, Bulbs, Switches, & Timers", "Electrical Outlets",
                                           "Floor/Coverings", "Walls/Coverings", "Ceiling", "Windows/Coverings", "Lighting - Fixtures, Bulbs, Switches, & Timers", "Electrical Outlets",
                                           "Steps & Landings", "Handrails", "Doors", "Hardware/Locks", "Floors/Coverings", "Walls/Coverings", "Ceilings", "Windows/Coverings", "Lighting - Fixtures, Bulbs, Switches, & Timers", "Electrical Outlets", "Closets - Floor/Walls/Ceiling, Shelves/Rods, Lighting", "Fire alarms/equipment",
                                           "Range", "Refrigerator", "Sink/Faucets - Water Pressure & Hot Water", "Floor/Coverings", "Walls/Coverings", "Ceiling", "Windows/Coverings", "Lighting", "Electrical Outlets", "Cabinets", "Closets/Pantry - Floor/Walls/Ceiling, Shelves/Rods, Lighting", "Exhaust Fan", "Fire alarms/equipment",
                                           "Floor/Coverings", "Walls/Coverings", "Ceiling", "Windows/Coverings", "Lighting - Fixtures, Bulbs, Switches, & Timers", "Electrical Outlets",
                                          "Heating Equipment", "Air-Conditioning Unit(s)", "Hot-water Heater", "Smoke/Fire alarms", "Thermostat", "Door Bell");

        }
        else if(insType.equalsIgnoreCase("Common Area Inspection") && checklist.equalsIgnoreCase("Inside")) {
            expectedTitles = Arrays.asList("Baluster/Side Railings - Damaged", "Cabinets - Missing/Damaged", "Call for Aid - Inoperable", "Ceiling - Bulging/Buckling", "Ceiling - Holes/Missing Tiles/Panels/Cracks", "Air Quality - Mold &/or Mildew Observed", "Air Quality - Propane/Natural Gas/Methane Gas Detected", "Air Quality - Sewer Odor Detected", "Electrical Hazards - Exposed Wires/Open Panels", "Electrical Hazards - Water Leaks on/near Electrical Equipment",
                                           "Emergency Fire Exits - Emergency/Fire Exits Blocked/Unusable", "Emergency Fire Exits - Missing Exit Signs", "Flammable/Combustible Materials - Improperly Stored", "Garbage & Debris - Indoors", "Hazards - Other", "Hazards - Sharp Edges", "Hazards - Tripping", "Infestation - Insects", "Infestation - Rats/Mice/Vermin", "Ceiling - Peeling/Needs Paint",
                                           "Ceiling - Water Stains/Water Damage/Mold/Mildew", "Countertops - Missing/Damaged", "Dishwasher/Garbage Disposal - Inoperable", "Doors - Damaged Frames/Threshold/Lintels/Trim", "Doors - Damaged Hardware/Locks", "Fencing - Damaged/Not Intact", "Pool - Not Operational", "Doors - Damaged Surface (Holes/Paint/Rust/Glass)", "Doors - Damaged/Missing Screen/Storm/Security Door", "Doors - Deteriorated/Missing Seals (Entry Only)",
                                           "Doors - Missing Door", "Dryer Vent - Missing/Damaged/Inoperable", "Electrical - Blocked Access to Electrical Panel", "Electrical - Burnt Breakers", "Electrical - Evidence of Leaks/Corrosion", "Electrical - Frayed Wiring", "Electrical - Missing Breakers", "Electrical - Missing  Covers", "Floors - Bulging/Buckling", "Floors - Floor Covering Damaged",
                                           "Floors - Missing Floor/Tiles", "Floors - Peeling/Needs Paint", "Floors - Rot/Detriorated Subfloor", "Floors - Water Stains/Water Damage/Mold/Mildew", "GFI - Inoperable", "Graffiti", "HVAC - Convection/Radiant Heat System Covers Missing/Damaged", "HVAC - General Rust/Corrosion", "HVAC - Inoperable", "HVAC - Misaligned Chimney/Ventilation System",
                                           "HVAC - Noisy/Vibrating/Leaking", "Lavatory Sink - Damaged/Missing", "Lighting - Missing/Damaged/Inoperable Fixture", "Mailbox - Missing/Damaged", "Outlets/Switches/Cover Plates - Missing/Broken", "Pedestrian/Wheelchair Ramp", "Plumbing - Clogged Drains", "Plumbing - Leaking Faucets/Pipes", "Range Hood/Exhaust Fans - Excessive Grease/Inoperable", "Range/Stove - Missing/Damaged/Inoperable",
                                           "Refrigerator - Damaged/Inoperable", "Restroom Cabinet - Damaged/Missing", "Shower/Tub - Damaged/Missing", "Sink - Missing/Damaged", "Smoke Detector - Missing/Inoperable", "Stairs - Broken/Damaged/Missing Steps", "Stairs - Broken/Missing Hand Railing", "Ventilation/Exhaust System - Inoperable", "Walls - Bulging/Buckling", "Walls - Damaged",
                                           "Walls - Damaged/Deteriorated Trim", "Walls - Peeling/Needs Paint", "Walls - Water Stains/Water Damage/Mold/Mildew", "Water Closet/Toilet - Damaged/Clogged/Missing", "Windows - Cracked/Broken/Missing Panes", "Windows - Damaged Window Sill", "Windows - Inoperable/Not Lockable", "Windows - Missing/Deteriorated Caulking/Seals/Glazing Compound", "Windows - Peeling/Needs Paint", "Windows - Security Bars Prevent Egress", "Chutes - Damaged/Missing Components");

        }
        else if(insType.equalsIgnoreCase("Common Area Inspection") && checklist.equalsIgnoreCase("Outside")) {
            expectedTitles = Arrays.asList("Damaged/Falling/Leaning", "Holes", "Missing Sections", "Erosion/Rutting Areas", "Overgrown/Penetrating Vegetation", "Ponding/Site Drainage", "Air Quality - Sewer Odor Detected", "Air Quality - Propane/Natural Gas/Methane Gas Detected", "Electrical Hazards - Exposed Wires/Open Panels", "Electrical Hazards - Water Leaks on/near Electrical Equipment",
                                           "Flammable Materials - Improperly Stored", "Garbage & Debris - Outdoors", "Hazards - Other", "Hazards - Sharp Edges", "Hazards - Tripping", "Infestation - Insects", "Infestation - Rats/Mice/Vermin", "Mailbox Missing/Damaged", "Signs Damaged", "Graffiti",
                                           "Litter", "Cracks", "Ponding", "Potholes/Loose Material", "Settlement/Heaving", "Damaged/Broken Equipment", "Deteriorated Play Area Surface", "Broken/Damaged Enclosure-Inadequate Outside Storage Space", "Damaged/Falling/Leaning", "Damaged/Obstructed",
                                           "Broken/Missing Hand Railing", "Cracks/Settlement/Heaving", "Spalling");
        }


            if (ddNewInsGeneralTabCheckListItems.size() == expectedTitles.size()) {
            for (int i = 0; i < ddNewInsGeneralTabCheckListItems.size(); i++) {
                System.out.println(getText(ddNewInsGeneralTabCheckListItems.get(i)));
                ValidateData("Validate the General Tab Checklist Items",getText(ddNewInsGeneralTabCheckListItems.get(i)),(expectedTitles.get(i)));
            }
        }

    }

    /*this method is used to validate the General Tab Headers in Inspection List*/

    public void validateInspectionGeneralTabHeaders(String insType, String checklist, String location) {


        ZoneId appZone = ZoneId.of("America/Chicago");
        LocalDate todayInAppZone = LocalDate.now(appZone);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(prodDtFormat);
        String formattedDate = todayInAppZone.format(formatter);

        explicitWait(3);

        String[] expectedTitles = {"Building", "Location", "Technician Assigned", "Date created", "Date Completed", "Total Charges"};

        if (ddNewInspectionGeneralTabHeaders.size() == expectedTitles.length) {
            for (int i = 0; i < ddNewInspectionGeneralTabHeaders.size(); i++) {
                System.out.println(getText(ddNewInspectionGeneralTabHeaders.get(i)));
                ValidateData("Validate the General Tab Headers",getText(ddNewInspectionGeneralTabHeaders.get(i)).trim(),(expectedTitles[i]));
            }

            explicitWait(3);

            List<String> expectedValues = null;

            if(insType.equalsIgnoreCase("Unit Inspection")) {
                expectedValues = Arrays.asList("1", "101A", "", formattedDate, "", "$ 0");
            }
            else if(insType.equalsIgnoreCase("Common Area Inspection") && (checklist.equalsIgnoreCase("Inside") || (checklist.equalsIgnoreCase("Outside")))){
                expectedValues = Arrays.asList("", location, "", formattedDate, "", "$ 0");
            }

            for (int i = 0; i < ddNewInspectionGeneralTabHeaderValues.size(); i++) {
                System.out.println(getText(ddNewInspectionGeneralTabHeaderValues.get(i)));
                ValidateData("Validate the General Tab Header values",getText(ddNewInspectionGeneralTabHeaderValues.get(i)).trim(),(expectedValues.get(i)));
            }
        }

    }

    /**
     * Used to create New Inspection to DD site
     * @param insType
     * @param checklist
     * @param area
     * @return
     */
    public String createInspection(String insType, String checklist, String area) {
        addInspectionToDdSite(insType, checklist, area);
        validateInspectionGeneralTabHeaders(insType, checklist, area);
        validateInspectionGeneralTabCheckListNames(insType, checklist);
        validateInspectionGeneralTabCheckListItems(insType, checklist);
        clickOnResponse();
        clickOnSaveResponse();
        explicitWait(10);
        String insNum = goToDdInspectionList();
        return insNum;
    }

    /**
     * This method is used to complete DD site and verify status
     * @param siteInfo1
     */
    public void completeDd(String[] siteInfo1) {
        clickOnToggleOption("Complete Due Diligence Inspection", "InProgress", "assignTo");
        clickOnCompleteBtn();
        clickOnCompletedTab();
        searchDdSite(siteInfo1);
        clickOnToggleBtnInCompletedTab("View Inspections");
        verifyInspectionStatus("Completed");
    }

    public void verifyCancelPopupMessage(String[] siteInfo1) {
        String msg1 = driver.findElement(By.xpath("(//app-due-diligence-modal //raul-modal //raul-modal-body//p)[1]")).getText();
        String msg2 = driver.findElement(By.xpath("(//app-due-diligence-modal //raul-modal //raul-modal-body//p)[2]")).getText();
        String expectedMsg = "You are about to cancel the due diligence inspections for " + siteInfo1[1] + ". Any open inspections will be marked as canceled.";
        ValidateContainsData("Validate Pop up message ", expectedMsg, msg1);
        ValidateContainsData("Validate Pop up message", "Do you wish to continue?", msg2);
    }

    public void clickOnCancelBtn() {
        driver.findElement(By.xpath("(//app-due-diligence-modal //raul-modal//raul-modal-footer//raul-button)[4]//button")).click();
        verifyToastMessage("Due Diligence Canceled.");
        explicitWait(10);
    }

    public void searchInspectionNumber(String ins) {
        WebElement insnumber=driver.findElement(By.xpath("//*[@name='meterName']"));
        insnumber.clear();
        insnumber.sendKeys(ins);
        explicitWait(3);
    }

    public void ValidateOverflowOptions() {
        driver.findElement(By.xpath("//raul-simple-table//table//tr//td[7] //app-raul-action//button")).click();
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));
        explicitWait(3);

        String expectedColumns[] = {"View Details", "View Inspections", "Generate Service Requests", "Re-open Due Diligence Inspection"};
        if (options.size() == expectedColumns.length) {
            for (int i = 0; i < options.size(); i++) {
                ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
            }
        }

    }

    public void VerifyLocationCheckList(String location,String checkList)
    {
        WebElement pos=driver.findElement(By.xpath("//*[contains(text(),'"+location+"')]"));
        moveToElement(pos);
        explicitWait(4);
        List<WebElement> locations=driver.findElements(By.cssSelector("raul-accordion-item-header raul-accordion-item-title span"));
        if(locations.get(0).getText().equals(location))
        {
            WebElement ele=driver.findElement(By.cssSelector("raul-accordion-item-panel raul-grid-body raul-grid-row:nth-child(1) div p:nth-child(1)"));
            ValidateData("verify the checklist is displayed",checkList,ele.getText());
        }
    }

    public void selectLocation(String text) {
        explicitWait(2);
        click(itemDropDown, "Click on 'item  DropDown'");
        explicitWait(2);
        List<WebElement> options = dropDownValues("//app-due-diligence-add-location-item//raul-option//div/div");
        System.out.println("options.get" + text);
        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.equals(text)) {
                click(options.get(i), "");
                break;
            }
        }
        keyBoardEvents("TAB");
        explicitWait(5);
    }

    public ArrayList<String> getLocationChecklist(String location)
    {
        WebElement pos=driver.findElement(By.xpath("//*[contains(text(),'"+location+"')]"));
        moveToElement(pos);
        ArrayList<String> checklists = new ArrayList<String>();
        explicitWait(4);
        List<WebElement> locations=driver.findElements(By.cssSelector("raul-accordion-item-header raul-accordion-item-title span"));
        System.out.println("location size"+locations.size());
        for ( int i = 0; i < locations.size(); i++) {
            String dropDownOption = locations.get(i).getText();

            if (dropDownOption.equals(location)) {
                List<WebElement> els=driver.findElements(By.xpath("//raul-accordion-item-header//raul-accordion-item-title//span[text()='"+location+"']/../../../../../..//raul-accordion-item-panel//raul-grid-cell[1]//div//p"));
                int size=els.size();
                System.out.println("cl"+size);
                for( i=0;i<els.size();i++)
                {
                    checklists.add(els.get(i).getText());
                }
            }
        }

        return checklists;
    }

    public void clickCancelDiligence(String text) {
        driver.findElement(By.xpath("//raul-simple-table//table//tr//td[7]//app-raul-action//button")).click();
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));
        explicitWait(3);
        if (text.equals("View Details")) {
            String expectedColumns[] = {"View Details", "View Inspections"};
            if (options.size() == expectedColumns.length) {
                for (int i = 0; i < options.size(); i++) {
                    ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
                }
            }
            for (int i = 0; i < options.size(); i++) {
                String dropDownOption = options.get(i).getText();
                if (dropDownOption.contains(text)) {
                    click(options.get(i), "");
                    break;
                }
            }
        }

    }

    public ArrayList<String> checkListNames()
    {
        ArrayList<String> checklists = new ArrayList<String>();
        explicitWait(4);

        List<WebElement> locations=driver.findElements(By.cssSelector("raul-accordion-item-header raul-accordion-item-title span"));
        System.out.println("location size"+locations.size());
        for ( int i = 0; i < locations.size(); i++) {
            checklists.add(locations.get(i).getText());
        }

        for(int i =0;i <checklists.size()-3;i++)
        {
            selectCheckListResponse(checklists.get(i).toString(),"1");
        }
        for(int i =checklists.size()-3;i <checklists.size()-2;i++)
        {
            selectCheckListResponse(checklists.get(i).toString(),"2");
            EnterQuantity(checklists.get(i).toString(),"2");
            List<WebElement> dropDown=driver.findElements(By.xpath("//raul-accordion-item-header//raul-accordion-item-title//span[text()='"+checklists.get(i).toString()+"']/../../../../../..//raul-accordion-item-panel//raul-grid-cell[3]//div//button"));
            explicitWait(4);
            moveToElement(dropDown.get(1));
            for (int z = 0; z < dropDown.size(); z++) {
                System.out.println("size"+dropDown.size());
                 explicitWait(9);
                moveToElement(dropDown.get(z));
                click(dropDown.get(z),"");
                List<WebElement> eles = driver.findElements(By.xpath("(//raul-accordion-item-header//raul-accordion-item-title//span[text()='" + checklists.get(i).toString() + "']/../../../../../..//raul-accordion-item-panel//raul-grid-cell[3])[" + (z + 2) + "]//raul-option//div/div"));
                    explicitWait(2);
                    jsClick(eles.get(0), "");
                    explicitWait(2);

                if (driver.findElement(By.xpath("//*[@id='modalDD']//div[@class='r-modal-body']//input")).isDisplayed()) {
                    WebElement other = driver.findElement(By.xpath("//*[@id='modalDD']//div[@class='r-modal-body']//input"));
                    other.sendKeys("auto");
                    explicitWait(2);
                    driver.findElement(By.xpath("//*[@id='modalDD']//div[@class='r-modal-body']//input/../../../../../../../..//raul-modal-footer//raul-button[2]//div[2]/..//button")).click();
                    explicitWait(1);
                    dropDown=driver.findElements(By.xpath("//raul-accordion-item-header//raul-accordion-item-title//span[text()='"+checklists.get(i).toString()+"']/../../../../../..//raul-accordion-item-panel//raul-grid-cell[3]//div//button"));
                    explicitWait(4);
                  moveToElement(dropDown.get(z+1));
                  explicitWait(2);

                }
                System.out.println("index"+z);

            }

        }
        for(int i =checklists.size()-2;i <checklists.size()-1;i++)
        {
            selectCheckListResponse(checklists.get(i).toString(),"3");
            EnterQuantity(checklists.get(i).toString(),"2");
            List<WebElement> dropDown=driver.findElements(By.xpath("//raul-accordion-item-header//raul-accordion-item-title//span[text()='"+checklists.get(i).toString()+"']/../../../../../..//raul-accordion-item-panel//raul-grid-cell[3]//div//button"));
            explicitWait(2);
            scrollUp();
            for (int z = 0; z < dropDown.size(); z++) {
                click(dropDown.get(z),"");
                explicitWait(2);
                List<WebElement> eles=driver.findElements(By.xpath("(//raul-accordion-item-header//raul-accordion-item-title//span[text()='"+checklists.get(i).toString()+"']/../../../../../..//raul-accordion-item-panel//raul-grid-cell[3])["+(z+2)+"]//raul-option//div/div"));
                explicitWait(2);
                jsClick(eles.get(0),"");
                if(driver.findElement(By.xpath("//*[@id='modalDD']//div[@class='r-modal-body']//input")).isDisplayed())
                {
                    WebElement other=driver.findElement(By.xpath("//*[@id='modalDD']//div[@class='r-modal-body']//input"));
                    other.sendKeys("auto");
                    explicitWait(2);
                    driver.findElement(By.xpath("//*[@id='modalDD']//div[@class='r-modal-body']//input/../../../../../../../..//raul-modal-footer//raul-button[2]//div[2]/..//button")).click();
                    explicitWait(1);
                    dropDown=driver.findElements(By.xpath("//raul-accordion-item-header//raul-accordion-item-title//span[text()='"+checklists.get(i).toString()+"']/../../../../../..//raul-accordion-item-panel//raul-grid-cell[3]//div//button"));
                    explicitWait(4);
                    moveToElement(dropDown.get(z+1));
                    explicitWait(2);
                }
            }
        }
        for(int i =checklists.size()-1;i <checklists.size();i++)
        {
            selectCheckListResponse(checklists.get(i).toString(),"4");
        }
        return checklists;
    }

    public void selectCheckListResponse(String checkList,String Value)
    {

        List<WebElement> options=driver.findElements(By.xpath("//raul-accordion-item-header//raul-accordion-item-title//span[text()='"+checkList+"']/../../../../../..//raul-accordion-item-panel//raul-grid-cell[2]//input[@value='"+Value+"']"));
        System.out.println("Size"+options.size());
        for ( int i = 0; i < options.size(); i++) {
            jsClick(options.get(i),"verify the "+checkList+" is saving ");
        }
    }

    public void verifyCheckListResponse(String checkList,String Value)
    {

        List<WebElement> options=driver.findElements(By.xpath("//raul-accordion-item-header//raul-accordion-item-title//span[text()='"+checkList+"']/../../../../../..//raul-accordion-item-panel//raul-grid-cell[2]//input[@value='"+Value+"']"));
        System.out.println("Size"+options.size());
        for ( int i = 0; i < options.size(); i++) {
            ValidateData("Verify the Response",String.valueOf(options.get(i).isSelected()),"true");
        }
    }

    public void EnterQuantity(String checkList,String Value)
    {

        List<WebElement> options=driver.findElements(By.xpath("//raul-accordion-item-header//raul-accordion-item-title//span[text()='"+checkList+"']/../../../../../..//raul-accordion-item-panel//raul-grid-cell[5]//input"));
        System.out.println("Size"+options.size());
        for ( int i = 0; i < options.size(); i++) {
            sendKeys(options.get(i),Value,"");
        }
    }

    public ArrayList<String> VerifyResponses()
    {
        ArrayList<String> checklists = new ArrayList<String>();
        explicitWait(4);

        List<WebElement> locations=driver.findElements(By.cssSelector("raul-accordion-item-header raul-accordion-item-title span"));
        System.out.println("location size"+locations.size());
        for ( int i = 0; i < locations.size(); i++) {
            checklists.add(locations.get(i).getText());
        }

        for(int i =0;i <checklists.size()-3;i++)
        {
            verifyCheckListResponse(checklists.get(i).toString(),"1");
        }
        for(int i =checklists.size()-3;i <checklists.size()-2;i++)
        {
            verifyCheckListResponse(checklists.get(i).toString(),"2");
        }
        for(int i =checklists.size()-2;i <checklists.size()-1;i++)
        {
            verifyCheckListResponse(checklists.get(i).toString(),"3");
        }
        for(int i =checklists.size()-1;i <checklists.size();i++)
        {
            verifyCheckListResponse(checklists.get(i).toString(),"4");
        }
        return checklists;
    }

    public void assignTechnician(String text,String technicianName) {
        driver.findElement(By.xpath("//raul-simple-table//table//tr//td[6]//app-raul-action//button")).click();
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));
        explicitWait(3);
        String expectedColumns[] = {"View Details", "Edit", "Assign To", "Inspection List"};
        if (options.size() == expectedColumns.length) {
            for (int i = 0; i < options.size(); i++) {
                ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
            }
        }
        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(options.get(i), "");
                break;
            }
        }
        explicitWait(4);
        String title = driver.findElement(By.xpath("(//app-assign-due-diligence//raul-aside-header//raul-aside-title)[2]")).getText();
        ValidateData("Verify Assign To Technician aside is open", "true", String.valueOf(title.contains("Assign Technician")));
        setAssignToWorkGroup("Any technician");
        setAssignToTech(technicianName);
        WebElement submitBtn = driver.findElement(By.xpath("(//app-assign-due-diligence//raul-aside//raul-aside-footer//raul-aside-actions/raul-button)[4]//button"));
        submitBtn.click();
        verifyToastMessage("Service Request Successfully Assigned!");
    }

    public String[] setAssignTechnicianAside_Prod() {
        String wgp=selectFirstDropDownValue(assignToWorkGroupDropdownProd,assignToWorkGroupDropdownProdOptions,assignToWorkGroupDropdownProdOptions.get(0).getText(),2);
        String tech=selectFirstDropDownValue(assignToTechDropdownProd,assignToTechDropdownProdOptions,assignToTechDropdownProdOptions.get(0).getText(),0);

        WebElement submitBtn = driver.findElement(By.xpath("(//app-assign-due-diligence//raul-aside//raul-aside-footer//raul-aside-actions/raul-button)[4]//button"));
        submitBtn.click();
        verifyToastMessage("Service Request Successfully Assigned!");
        String [] values={wgp,tech};
        return values;
    }

    public void verifyWorkGroupInEditAside_Prod(String workgroup, String tech) {
        try {
            scrollToElement(driver.findElement(By.xpath("(//app-edit-site//*[@label='"+groupSkillProd+"'])[2]/..//div/button")));
            explicitWait(2);
            String workGroup1 = driver.findElement(By.xpath("(//app-edit-site//*[@label='"+groupSkillProd+"'])[2]/..//div/button")).getText();
            String tech1 = driver.findElement(By.xpath("(//app-edit-site//*[@label='Technician'])[2]/..//div/button")).getText();
            ValidateData("Validate Workgroup value pre-populated in edit aside panel", workgroup, workGroup1);
            ValidateContainsData("Validate Technician value pre-populated in edit aside panel", tech1, tech);
        }
        catch(Exception ex){
            scrollToElement(driver.findElement(By.xpath("(//app-edit-site//*[@label='"+groupSkillProd+"'])[1]/..//div/button")));
            explicitWait(2);
            String workGroup1 = driver.findElement(By.xpath("(//app-edit-site//*[@label='"+groupSkillProd+"'])[1]/..//div/button")).getText();
            String tech1 = driver.findElement(By.xpath("(//app-edit-site//*[@label='Technician'])[1]/..//div/button")).getText();
            ValidateData("Validate Workgroup value pre-populated in edit aside panel", workgroup, workGroup1);
            ValidateContainsData("Validate Technician value pre-populated in edit aside panel", tech1, tech);
        }
    }

    public void validateDataInTableProd(String siteNumber, String[] siteInfo,String workgroup,String tech) {
        explicitWait(4);
        String expectedColumns[] = {"Number", "Site Name", "Created Date", "Status", "Assigned to"};
        if (tabActivityHeaders.size() == expectedColumns.length) {
            for (int i = 0; i < tabActivityHeaders.size(); i++) {
                ValidateContainsData("Validate the Grid Values", getText(tabActivityHeaders.get(i)), (expectedColumns[i]));
            }
        }
        List<String> siteName1 = Arrays.asList(siteInfo);
        int siteNumber1 = Integer.parseInt(siteNumber) + 1;
        System.out.println(siteNumber1);
        explicitWait(3);
        String siteNumber2 = driver.findElement(By.xpath("(//raul-simple-table //table/tbody/tr/td[1])[1] //a")).getText();
        String siteName2 = driver.findElement(By.xpath("(//raul-simple-table //table/tbody/tr/td[2])[1] //span")).getText();
        String createdDate = driver.findElement(By.xpath("(//raul-simple-table //table/tbody/tr/td[3])[1]")).getText();
        String status = driver.findElement(By.xpath("(//raul-simple-table //table/tbody/tr/td[4])[1] //span")).getText();
        String assignedTo = driver.findElement(By.xpath("(//raul-simple-table //table/tbody/tr/td[5])[1]")).getText();
        explicitWait(5);
        ValidateData("Validate Site Number", String.valueOf(siteNumber1), siteNumber2);
        ValidateData("Validate Site Name", siteName1.get(1), siteName2);
        ValidateData("Validate Status", "New", status);
        if(workgroup.equals("Assigned"))
        {
            ValidateData("Validate Assigned To is not blank", tech,assignedTo);
        }
        if(workgroup.equals("Unassigned"))
        {
            ValidateData("Validate Assigned To is blank", "true", String.valueOf(assignedTo.isEmpty()));
        }
        try {
            ValidateData("Validate Created date", getUSDateToday("MM/dd/yyyy"), createdDate);
        }catch(Exception ex) {
            ValidateData("Validate Created date", getDateToday(dtFormat), createdDate);
        }
    }

    public void verifyWorkgroupInAssignTechProd(String workgroup, String tech) {
        String workGroup1 = assignToWorkGroupDropdownProd.getText();
        String tech1 = assignToTechDropdown.getText();
        ValidateData("Validate Workgroup value in Assign Technician aside panel", workgroup, workGroup1);
        ValidateContainsData("Validate Technician value in Assign Technician aside panel", tech1, tech);
    }

}

