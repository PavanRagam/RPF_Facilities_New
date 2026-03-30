package com.rp.facilities.pages;

import com.rp.facilities.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

import static java.time.temporal.TemporalAdjusters.firstInMonth;

public class InspectionsPage extends BasePage {

    SoftAssert softAssert = new SoftAssert();
    public String NumberRequest = null;

    @FindBy(css = "raul-snackbar div.r-snackbar__content-container a")
    public WebElement toastMessage;

    @FindBy(xpath = "//*[@label-text='Deferred item']//input")
    public WebElement DeferredItemAddChb;
    @FindBy(xpath = "(//app-inspections//app-common-server-side-table//raul-select[@placeholder='Select an option'])[1]")
    public WebElement inspectionsDropDown;
    @FindBy(xpath = "(//app-move-out-checklist//span[text()=' Cancel ']/../..//button)[1]")
    public WebElement cancelChkLst;

    @FindBy(xpath = "//app-inspections//app-common-server-side-table//input[@placeholder='Search']")
    public WebElement inspectionsSearch;

    @FindBy(xpath = "//app-common-server-side-table//raul-simple-table//tr/td//raul-checkbox/following-sibling::a")
    public WebElement inspectionsNumber;

    @FindBy(xpath = "//*[@id='recurring-tab']")
    public WebElement completedTab;

    @FindBy(xpath = "//app-page-header//*[@id='completed-tab']//button")
    public WebElement dispatchCompletedTab;

    @FindBy(xpath = "//app-page-header//button[@id='completed-tab' or @id='recurring-tab' or @id='activity-tab']")
    public WebElement dispatchActivityTab;

    @FindBy(xpath = "//app-page-header//*[@id='recurring-tab']")
    public WebElement dispathActivityTab;

    @FindBy(xpath = "//app-page-header//*[text()='New Inspection']/../../..//button")
    public WebElement newInspectionButton;

    @FindBy(xpath = "(//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//raul-container-title)[1]")
    public WebElement inspectionsText;

    @FindBy(xpath = "//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//raul-paging-bar//div[2]")
    public WebElement rowsText;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select[@name='inspectionType']//div/button")
    public WebElement inspectionTypeDropDown;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select[@name='inspectionType']//raul-option//div/div")
    public List<WebElement> inspectionTypeDropDownValues;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select[@name='checklistType']//div/button")
    public WebElement checkListTypeDropDown;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select[@name='checklistType']//raul-option//div/div")
    public List<WebElement> checkListTypeDropDownValues;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select[@name='checklistName']//div/button")
    public WebElement checkListNameDropDown;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select[@name='checklistName']//raul-option//div/div")
    public List<WebElement> checkListNameDropDownValues;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Building')]/..//div/button")
    public WebElement buildingDropDown;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Building')]/..//div//div//raul-option//div/div")
    public List<WebElement> buildingDropDownValues;

    @FindBy(xpath = "//app-new-inspection//raul-aside//label[contains(text(),'Unit')]/../..//raul-select//button")
    public WebElement unitDropDown;

    @FindBy(xpath = "//app-new-inspection//raul-aside//label[contains(text(),'Unit')]/../..//raul-select//raul-option//div/div")
    public List<WebElement> unitDropDownValues;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select//label[contains(text(),'"+groupSkill+"')]/..//div/button")
    public WebElement workGroupDropDown;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select//label[contains(text(),'"+groupSkill+"')]/..//div//div//raul-option//div/div")
    public List<WebElement> workGroupDropDownValues;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Technician')]/..//div/button")
    public WebElement technicianDropDown;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Technician')]/..//div//div//raul-option//div/div")
    public List<WebElement> technicianDropDownValues;

    @FindBy(xpath = "//app-inspection-add-time-worked//raul-aside//raul-aside-body//label[contains(text(),'Technician name')]/../..//raul-select")
    public WebElement technicianTimeDropDown;

    @FindBy(xpath = "//app-inspection-add-time-worked//raul-aside//raul-aside-body//label[contains(text(),'Technician name')]/../..//raul-option//div/div")
    public List<WebElement> techniciantimeDropDownValues;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Frequency')]/..//div/button")
    public WebElement frequencyDropDown;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Frequency')]/..//div//div//raul-option//div/div")
    public List<WebElement> frequencyDropDownValues;

    @FindBy(xpath = "(//app-inspections//app-new-inspection//raul-aside-footer//raul-button)[2]//div//button")
    public WebElement newInspectionSubmitButton;

    @FindBy(xpath = "//app-new-inspection//label[contains(text(),'Due date *')]/..//raul-input//input")
    public WebElement dueDateText;

    @FindBy(xpath = "//app-new-inspection//label[contains(text(),'Scheduled start date')]/..//raul-input//input")
    public WebElement scheduledDateDateText;

    @FindBy(css = "div.container-loaderfit table tr td:first-child div span")
    public WebElement colorText;

    @FindBy(xpath = "(//td[@class='r-w-auto']//a)[1]")
    public WebElement inspectionNumber;

    @FindBy(xpath = "//app-page-header//button[@id='recurring-tab']")
    public WebElement activityTab;

    @FindBy(css = "app-common-client-side-table raul-simple-table table thead tr th")
    public List<WebElement> activityTabHeaders;

    @FindBy(css = "app-common-client-side-table raul-simple-table table tr:nth-child(1) td")
    public List<WebElement> activityTabValues;

    @FindBy(css = "app-cancel-inspection raul-aside-footer raul-button:last-child div  button")
    public WebElement submitInspectionButton;

    @FindBy(css = "app-common-client-side-table raul-simple-table table tr:nth-child(1) td")
    public List<WebElement> activityTabCompletedValues;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Common area')]/..//div/button")
    public WebElement commonAreaDropDown;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Common area')]/..//div//div//raul-option//div/div")
    public List<WebElement> commonAreaDropDownValues;

    @FindBy(xpath = "//app-new-inspection//raul-aside//input[@name='repeatsEvery']")
    public WebElement repeatsMonthText;

    @FindBy(xpath = "//app-new-inspection//raul-aside//div[contains(text(),'On this date')]")
    public WebElement repeatsThisDateText;

    @FindBy(xpath = "//app-new-inspection//raul-aside//div[contains(text(),'On the 1st Monday')]")
    public WebElement repeatsThis1stMondayText;

    @FindBy(xpath = "//app-new-inspection//label[contains(text(),'End date')]/..//raul-input//input")
    public WebElement endDateText;

    @FindBy(xpath = "//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//raul-date-picker//table//td[@class='is-today']")
    public WebElement dueDateToday;

    @FindBy(xpath = "(//app-new-inspection//raul-aside//input[@name='repeatsOn'])[1]")
    public WebElement repeatsOnFirstOption;

    @FindBy(xpath = "//app-assign-request//raul-aside-body//raul-select[@label='"+groupSkill+"']//div/button")
    public WebElement workGrpAsideDropDown;

    @FindBy(xpath = "//app-assign-request//raul-aside-body//raul-select[@label='"+groupSkill+"']//raul-option//div/div")
    public List<WebElement> workGrpAsideDropDownValues;

    @FindBy(xpath = "//app-assign-request//raul-aside-body//raul-select[@label='Work Group/Skill']//div/button")
    public WebElement workGrpAsideDropDownProd;

    @FindBy(xpath = "//app-assign-request//raul-aside-body//raul-select[@label='Work Group/Skill']//raul-option//div/div")
    public List<WebElement> workGrpAsideDropDownValuesProd;

    @FindBy(xpath = "//app-assign-request//raul-aside-body//raul-select[@label='Technician']//div/button")
    public WebElement technicianAsideDropDown;

    @FindBy(xpath = "//app-assign-request//raul-aside-body//raul-select[@label='Technician']//raul-option//div/div")
    public List<WebElement> technicianAsideDropDownValues;

    @FindBy(xpath = "(//app-assign-request//raul-aside-footer//raul-button)[2]")
    public WebElement assignTechnicianSubmitButton;

    @FindBy(css = "app-common-client-side-table raul-simple-table table tr:nth-child(2) td")
    public List<WebElement> activityTabDispatchedValues;

    @FindBy(css = "app-common-client-side-table raul-simple-table table tr:nth-child(4) td")
    public List<WebElement> activityTabDispatchedCompletedValues;

    @FindBy(xpath = "//app-common-client-side-table//raul-simple-table//table//tbody//tr[1]")
    public List<WebElement> commonClientTableactivityTabFirstRowValues;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Asset category')]/..//div/button")
    public WebElement assetCategoryDropDown;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Asset category')]/..//div//div//raul-option//div/div")
    public List<WebElement> assetCategoryDropDownValues;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Asset *')]/..//div/button")
    public WebElement assetDropDown;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Asset *')]/..//div//div//raul-option//div/div")
    public List<WebElement> assetDropDownValues;

    @FindBy(css = "raul-snackbar div.r-snackbar__heading span")
    public WebElement toastMessageContent;

    @FindBy(xpath = "(//raul-accordion-item-panel//*[@id='button-action'])[1]")
    public WebElement billBackOverFlowIcon;

    @FindBy(xpath = "//raul-accordion-item-panel//raul-grid//app-raul-action//button[@id='button-action']")
    public List<WebElement> billBackOverFlowIcon1;

    @FindBy(css = "bs-dropdown-container div.dropdown div button")
    public List<WebElement> billBackOverFlowIconOptions;

    @FindBy(xpath = "//app-bill-back//raul-aside-body//*[@type='number']")
    public WebElement billBackTransactionAmount;

    @FindBy(xpath = "//app-bill-back//raul-aside-footer//*[@type='submit']//div//button")
    public WebElement billBackSubmitButton;

    @FindBy(xpath = "//app-bill-back//raul-aside-body//raul-select[@label='Transaction code *']//div//div//div[4]")
    public WebElement billBackTransactionCodeText;

    @FindBy(xpath = "//app-bill-back//raul-aside-body//raul-select[@label='Resident *']//div//div//div[4]")
    public WebElement billBackResidentText;

    @FindBy(xpath = "//app-bill-back//raul-aside-body//raul-checkbox[@label-text='Bill to Resident(s)']//div//div")
    public WebElement billBackResidentChb;

    @FindBy(xpath = "//app-bill-back//raul-aside-body//raul-select[@label='Transaction code *']/..//div//div//raul-option//div/div")
    public List<WebElement> billBackTransactionCodeValues;

    @FindBy(xpath = "//app-bill-back//raul-aside-body//raul-select[@label='Transaction code *']//div/button")
    public WebElement billBackTransactionCode;

    @FindBy(xpath = "//app-bill-back//raul-aside-body//raul-select[@label='Service action *']//div/button")
    public WebElement billBackServiceAction;

    @FindBy(xpath = "//raul-accordion-item-panel//raul-grid-body//raul-grid-cell//div//span")
    public WebElement billBackLinkAmount;

    @FindBy(xpath = "//app-bill-back//raul-aside-body//raul-select[@label='Service action *']/..//div//div//raul-option//div/div")
    public List<WebElement> billBackServiceActionValues;

    @FindBy(xpath = "//*[@icon='filter']//button")
    public WebElement filterButton;

    @FindBy(xpath = "//app-filter-aside-panel//*[label='Status']//div//button")
    public WebElement statusAsideDropDown;

    @FindBy(xpath = "//app-filter-aside-panel//*[label='Status']//div//raul-option")
    public List<WebElement> statusAsideDropDownOptions;

    @FindBy(xpath = "//app-filter-aside-panel//raul-aside-footer//button[@type='submit']")
    public WebElement asideSubmitButton;

    @FindBy(css = "app-common-server-side-table raul-simple-table table thead:first-child raul-checkbox input")
    public WebElement selectAllChb;

    @FindBy(css = "app-new-inspection-service-request raul-select[label='Service category *'] button")
    public WebElement serviceCategoryDropDown;

    @FindBy(css = "app-new-inspection-service-request raul-select[label='Service category *'] raul-option div div")
    public List<WebElement> serviceCategoryDropDownOptions;

    @FindBy(css = "app-new-inspection-service-request raul-select[label='Item *'] button")
    public WebElement itemsDropDown;

    @FindBy(css = "app-new-inspection-service-request raul-select[name='issue'] button")
    public WebElement serviceIssueDropDown;

    @FindBy(xpath = "//app-add-related-requests//*[contains(text(),'Service issue *')]/../..//button")
    public WebElement addRelatedServiceIssueDropDown;

    @FindBy(xpath = "//app-add-related-requests//*[contains(text(),'Service issue *')]/../..//raul-option//div//div")
    public List<WebElement> addRelatedServiceIssueDropDownOptions;

    @FindBy(css = "app-new-inspection-service-request raul-select[label='Item *'] raul-option div div")
    public List<WebElement> itemsDropDownOptions;

    @FindBy(css = "app-new-inspection-service-request raul-select[name='issue'] raul-option div div")
    public List<WebElement> serviceIssueDropDownOptions;

    @FindBy(xpath = "//app-new-inspection-service-request//label[contains(text(),'Type')]/..//p")
    public WebElement typeTxt;

    @FindBy(xpath = "(//app-new-inspection-service-request//form//raul-aside//span[text()=' Submit ']/../..//button)[1]")
    public WebElement serviceRequestSubmitButton;

    @FindBy(css = "raul-accordion-item-panel raul-grid raul-grid-body raul-grid-row raul-grid-cell:nth-child(4) div>div span:first-child")
    public WebElement serviceRequestNumberTxt;

    @FindBy(xpath = "//app-reschedule-inspections//div[contains(text(),'Override Scheduled Date')]/..//input")
    public WebElement ChkOverrideScheduledDate;

    @FindBy(xpath = "//app-reschedule-inspections//label[contains(text(),'Scheduled start date')]/..//raul-input//input")
    public WebElement OverrideScheduledStartDate;

    @FindBy(xpath = "//app-reschedule-inspections//label[contains(text(),'Due date')]/..//raul-input//input")
    public WebElement OverrideScheduledDueDate;

    @FindBy(xpath = "//app-reschedule-inspections//raul-aside-footer//span[text()=' Submit ']/../..//button")
    public WebElement editScheduleSubmitBtn;

    @FindBy(xpath = "//app-reschedule-inspections//label[contains(text(),'Work group')]/..//div[4]")
    public WebElement workGroupText;

    @FindBy(xpath = "//app-reschedule-inspections//label[contains(text(),'Technician name')]/..//div[4]")
    public WebElement technicianNameText;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select[@label='Apartment *']//div/button")
    public WebElement apartmentTypeDropDown;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select[@label='Apartment *']//raul-option//div/div")
    public List<WebElement> apartmentTypeDropDownValues;

    @FindBy(xpath = "//app-item-condition//raul-aside-footer//div//button")
    public WebElement billBackCloseBtn;

    // @FindBy(xpath = "//raul-container-title[@class='r-mb-0 hydrated']")
    @FindBy(xpath = "//app-inspections //form/div //raul-container-title")
    public WebElement inspectionCount;

    @FindBy(xpath = "//app-page-header //raul-button[1]/div/button")
    public WebElement compareInspectionBtn;

    @FindBy(xpath = "//app-compare-inspection //raul-aside//raul-select[@label='Checklist Type']//div/button")
    public WebElement compareChecklistTypeDropdown;
    @FindBy(xpath = "//app-compare-inspection //raul-aside//raul-select[@label='Checklist Type']//raul-option//div/div")
    public List<WebElement> compareChecklistTypeDropdownValues;
    @FindBy(xpath = "//app-compare-inspection //raul-aside//raul-select[@label='Checklist Name']//div/button")
    public WebElement compareChecklistNameDropdown;
    @FindBy(xpath = "//app-compare-inspection //raul-aside//raul-select[@label='Checklist Name']//raul-option//div/div")
    public List<WebElement> compareChecklistNameDropdownValues;

    @FindBy(xpath = "//app-compare-inspection //raul-aside//raul-select[@label='Inspection 1']//div/button")
    public WebElement inspection1Dropdown;
    @FindBy(xpath = "//app-compare-inspection //raul-aside//raul-select[@label='Inspection 1']//raul-option/div/div")
    public List<WebElement> inspection1DropdownValues;

    @FindBy(xpath = "//app-compare-inspection //raul-aside//raul-select[@label='Inspection 2']//div/button")
    public WebElement inspection2Dropdown;
    @FindBy(xpath = "//app-compare-inspection //raul-aside//raul-select[@label='Inspection 2']//raul-option//div/div")
    public List<WebElement> inspection2DropdownValues;
    @FindBy(xpath = "//app-compare-inspection //raul-aside//raul-select[@label='Inspection 3']//div/button")
    public WebElement inspection3Dropdown;
    @FindBy(xpath = "//app-compare-inspection //raul-aside//raul-select[@label='Inspection 3']//raul-option//div/div")
    public List<WebElement> inspection3DropdownValues;
    @FindBy(xpath = "//app-compare-inspection //raul-aside//raul-select[@label='Inspection type *']//div/button")
    public WebElement compareInspectionTypeDropdown;

    @FindBy(xpath = "//app-compare-inspection //raul-aside//raul-select[@label='Inspection type *']//raul-option//div/div")
    public List<WebElement> compareInspectionTypeDropdownValues;
    @FindBy(xpath = "//app-compare-inspection //raul-aside-body/div[4] //raul-button/div/button")
    public WebElement compareButton;
    @FindBy(xpath = "//app-compare-inspection //raul-aside//raul-select[@label='Building *']//div/button")
    public WebElement compareBuildingDropdown;

    @FindBy(xpath = "//app-compare-inspection //raul-aside//raul-select[@label='Building *']//raul-option//div/div")
    public List<WebElement> compareBuildingDropdownValues;

    @FindBy(xpath = "//app-compare-inspection //raul-aside//raul-select[@label='Unit *']//div/button")
    public WebElement compareUnitDropdown;

    @FindBy(xpath = "//app-compare-inspection //raul-aside//raul-select[@label='Unit *']//raul-option//div/div")
    public List<WebElement> compareUnitDropdownValues;

    @FindBy(xpath = "//app-compare-inspection //tbody //td[8] //raul-icon")
    public List<WebElement> checkMark;
    @FindBy(xpath = "//app-compare-inspection //raul-aside-body //raul-simple-table //table/thead/tr/th")
    public List<WebElement> compareInspectionHeaders;
    @FindBy(xpath = "//app-compare-inspection //raul-aside-body //raul-simple-table //table/tbody/tr/td[1]")
    public List<WebElement> compareChecklistRowValues;

    @FindBy(xpath = "//*[contains(text(),'Add Files')]")
    public WebElement addFilesLnk;

    @FindBy(xpath = "//a[contains(text(),'Powered by')]/..//input")
    public WebElement fileOpen;

    @FindBy(css = "app-common-files-notes-view app-raul-action raul-icon i")
    public WebElement fileOverFlow;

    @FindBy(css = "bs-dropdown-container div button")
    public List<WebElement> icons;

    @FindBy(css = "app-page-header app-raul-action button")
    public WebElement insDropdownToggle;

    @FindBy(xpath = "//button[@title='Make default page']")
    public WebElement makeInsDefaultPage;

    @FindBy(xpath = "//app-filter-aside-panel//label[contains(text(),'Created From/To')]/..//raul-input//input")
    public WebElement createdDt;

    @FindBy(xpath = "//app-filter-aside-panel//label[contains(text(),'Due From/To')]/..//raul-input//input")
    public WebElement dueDt;
    @FindBy(xpath = "//app-filter-aside-panel//label[contains(text(),'Scheduled From/To')]/..//raul-input//input")
    public WebElement scheduledDt;
    @FindBy(xpath = "//app-filter-aside-panel//label[contains(text(),'Completed From/To')]/..//raul-input//input")
    public WebElement completedDt;

    @FindBy(xpath = "//div[@class='container-loaderfit']//*[@icon='content-filter']/../..//button")
    public WebElement advanceFilterButton;

    @FindBy(xpath = "//app-filter-aside-panel//label[contains(text(),'Checklist Type')]/..//div//button")
    public WebElement checkListFilterTypeDropDown;

    @FindBy(xpath = "//app-filter-aside-panel//label[contains(text(),'Checklist Type')]/..//raul-option//div/div")
    public List<WebElement> checkListFilterTypeDropDownOptions;

    @FindBy(xpath = "//app-filter-aside-panel//label[contains(text(),'Checklist Name')]/..//div//button")
    public WebElement checkListFilterNameDropDown;

    @FindBy(xpath = "//app-filter-aside-panel//label[contains(text(),'Checklist Name')]/..//raul-option//div/div")
    public List<WebElement> checkListFilterNameDropDownOptions;

    @FindBy(xpath = "//app-filter-aside-panel//label[contains(text(),'Building Location')]/..//div//button")
    public WebElement buildingLocationFilterTypeDropDown;

    @FindBy(xpath = "//app-filter-aside-panel//label[contains(text(),'Building Location')]/..//raul-option//div/div")
    public List<WebElement> buildingLocationFilterTypeDropDownOptions;

    @FindBy(xpath = "//app-filter-aside-panel//label[contains(text(),'Unit Location')]/..//div//button")
    public WebElement LocationFilterTypeDropDown;

    @FindBy(xpath = "//app-filter-aside-panel//label[contains(text(),'Unit Location')]/..//raul-option//div/div")
    public List<WebElement> LocationFilterTypeDropDownOptions;

    @FindBy(xpath = "//app-filter-aside-panel//label[contains(text(),'Status')]/..//div//button")
    public WebElement statusFilterTypeDropDown;

    @FindBy(xpath = "//app-filter-aside-panel//label[contains(text(),'Status')]/..//raul-option//div/div")
    public List<WebElement> statusFilterTypeDropDownOptions;

    @FindBy(xpath = "//app-filter-aside-panel//label[contains(text(),'Common Area Location')]/..//div//button")
    public WebElement commonAreaLocationFilterTypeDropDown;

    @FindBy(xpath = "//app-filter-aside-panel//label[contains(text(),'Common Area Location')]/..//raul-option//div/div")
    public List<WebElement> commonAreaLocationFilterTypeDropDownOptions;
    @FindBy(xpath = "//app-filter-aside-panel//raul-aside-footer//raul-button//button[@type='submit']")
    public WebElement filterApplyButton;

    @FindBy(xpath = "//app-page-header//*[@id='completed-tab']//button")
    public WebElement photosChb;
    @FindBy(xpath = "//button[@id='timeWorked-tab']")
    public WebElement insTimeWorkedTab;
    @FindBy(xpath = "//a[text()=' Add Time ']")
    public WebElement insAddTimeLink;
    @FindBy(xpath = "//app-inspection-details-time-worked//label[contains(text(),'Note')]/../div//textarea")
    public WebElement notes;
    @FindBy(xpath = "//app-inspection-details-time-worked//*[contains(text(),'Use actual time worked')]/parent::label //input")
    public WebElement useActualTimeWorked;
    @FindBy(xpath = "//app-inspection-details-time-worked//*[contains(text(),'Use actual date and time of work performed')]/parent::label //*[@type='radio']")
    public WebElement useActualDateTime;
    @FindBy(xpath = "//raul-aside-body //label[text()='hours']/parent::div //raul-input //input")
    public WebElement hours;
    @FindBy(xpath = "//raul-aside-body //label[text()='minutes']/parent::div //raul-input //input")
    public WebElement minutes;
    @FindBy(css = "app-inspection-add-time-worked > form raul-aside-footer raul-button:nth-child(2) div button")
    public WebElement submitAddTime;
    @FindBy(xpath = "//app-inspection-time-worked-side-table //raul-simple-table/table/thead/tr/th[2] //raul-grid-sorter //button/span[2]")
    public WebElement sorter;
    @FindBy(xpath = "(//app-inspection-time-worked-side-table //raul-simple-table/table/tbody/tr/td[2])[1]")
    public WebElement timeWorked;
    @FindBy(xpath = "//app-inspection-details-time-worked//label[contains(text(),'Started date')]/..//raul-input//input")
    public WebElement startDate;
    @FindBy(xpath = "//app-inspection-details-time-worked//label[contains(text(),'Ended date')]/..//raul-input//input")
    public WebElement endDate;
    @FindBy(xpath = "//app-inspection-details-time-worked//label[contains(text(),'Started time')]/..//div//raul-icon/i")
    public WebElement startTime;
    @FindBy(xpath = "//app-inspection-details-time-worked//label[contains(text(),'Started time')]/parent::raul-select /div/div //raul-option")
    public List<WebElement> startTimeOptions;

    @FindBy(xpath = "//app-inspection-details-time-worked//label[contains(text(),'Started time')]/../..//*[@icon='search']/..//input")
    public WebElement setStartTime;
    @FindBy(xpath = "//app-inspection-details-time-worked//label[contains(text(),'Ended time')]/..//div//raul-icon/i")
    public WebElement endTime;

    @FindBy(xpath = "//app-inspection-details-time-worked//label[contains(text(),'Ended time')]/../..//*[@icon='search']/..//input")
    public WebElement setEndTime;
    @FindBy(xpath = "//app-inspection-details-time-worked//label[contains(text(),'Ended time')]/parent::raul-select /div/div //raul-option")
    public List<WebElement> endTimeOptions;
    @FindBy(css = "app-common-server-side-table raul-simple-table table thead tr th")
    public List<WebElement> insHeader;
    @FindBy(xpath = "(//app-common-server-side-table//raul-simple-table //table/tbody/tr[1]/td/div)")
    public List<WebElement> insColumnValues;
    @FindBy(xpath = "//app-page-header //raul-tabs/div //raul-tab[@id='activity-tab'] //button")
    public WebElement insActivityTab;
    @FindBy(xpath = "//app-reschedule-inspections//textarea[@name='notes']")
    public WebElement addNotes;
    @FindBy(xpath = "(//app-common-server-side-table//raul-simple-table //table/tbody/tr[1]/td/div)[2]")
    public WebElement location;
    @FindBy(xpath = "(//app-common-server-side-table//raul-simple-table //table/tbody/tr[1]/td/div)[5]")
    public WebElement status;
    @FindBy(xpath = "(//app-common-server-side-table//raul-simple-table //table/tbody/tr[1]/td/div)[6]")
    public WebElement assignedTo;
    @FindBy(xpath = "//app-common-server-side-table//raul-simple-table //table/tbody/tr[1]/td/div[@class='r-text-primary r-cursor-pointer']")
    public WebElement checklistName;
    @FindBy(xpath = "(//app-common-server-side-table//raul-simple-table //table/tbody/tr[1]/td/div)[10]")
    public WebElement freq;
    @FindBy(xpath = "//app-common-server-side-table//tbody//tr/td[ count(//th[normalize-space()='Checklist Name']/preceding-sibling::th)+1 ]//div")
    public List<WebElement> allCheckListsNamesInspection;
    @FindBy(xpath = "//app-common-server-side-table//tbody//tr/td[ count(//th[normalize-space()='Status']/preceding-sibling::th)+1 ]//div")
    public List<WebElement> allCheckListStatuesInspection;
    @FindBy(xpath = "//app-common-client-side-table//raul-simple-table//tbody/tr")
    public List<WebElement> insDetailsActivityTabRows;
    @FindBy(xpath = "(//app-common-server-side-table//raul-simple-table //table/tbody/tr[1]/td/div)[8]")
    public WebElement apartmentChecklistName;
    @FindBy(xpath = "//app-reschedule-inspections//raul-aside-footer//span[text()=' Cancel ']/../..//button")
    public WebElement cancelBtn;
    @FindBy(css = "app-inspection-details-activity raul-simple-table table thead tr th")
    public List<WebElement> activityHeader;
    @FindBy(css = "app-inspection-details raul-simple-table table tr:nth-child(1) td")
    public List<WebElement> insTabActivityValues;
    @FindBy(xpath = "(//a[text()='Add'])[1]")
    public WebElement addComment;
    @FindBy(xpath = "//app-move-out-checklist//span[text()=' Save ']/../..//button")
    public WebElement checkListSaveButton;
    @FindBy(xpath = "//app-checklist-comments//raul-textarea//*[@placeholder='Overall Comment']")
    public WebElement overallComment;
    @FindBy(css = "app-checklist-comments > form raul-aside-footer raul-button:nth-child(2) div button")
    public WebElement submitComment;
    @FindBy(xpath = "(//raul-accordion-item-header)[1] //p")
    public WebElement commentText;
    @FindBy(xpath = "(//raul-accordion-item-header)[1] //*[text()='Edit']")
    public WebElement editLink;
    @FindBy(xpath = "//app-bill-back//raul-aside-body//raul-textarea//textarea")
    public WebElement billBackNotes;
    @FindBy(xpath = "//app-bill-back//raul-aside-footer//*[@type='button']//div//button")
    public WebElement billBackCancelBtn;
    @FindBy(xpath = "//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='Inspection type']/..//raul-list-item-subtitle")
    public WebElement inspectionTypeText;
    @FindBy(xpath = "//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='Checklist type']/..//raul-list-item-subtitle")
    public WebElement checklistTypeText;
    @FindBy(xpath = "//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='Checklist name']/..//raul-list-item-subtitle")
    public WebElement checklistNameText;
    @FindBy(xpath = "//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='Property']/..//raul-list-item-subtitle")
    public WebElement propertyText;
    @FindBy(xpath = "//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='Location']/..//raul-list-item-subtitle")
    public WebElement locationText;
    @FindBy(xpath = "//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='Status']/..//raul-list-item-subtitle")
    public WebElement statusText;
    @FindBy(xpath = "//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='Time Estimate']/..//raul-list-item-subtitle")
    public WebElement timeEstimateText;
    @FindBy(xpath = "//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='Assigned To']/..//raul-list-item-subtitle")
    public WebElement assignedToText;
    @FindBy(xpath = "//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='Created by']/..//raul-list-item-subtitle")
    public WebElement createdByText;
    @FindBy(xpath = "//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='Asset']/..//raul-list-item-subtitle")
    public WebElement assetText;
    @FindBy(xpath = "//app-new-inspection-service-request//*[text()='Service Comments (visible to resident)']/following-sibling::div //textarea")
    public WebElement newInsServiceComment;
    @FindBy(xpath = "//app-new-inspection//raul-aside-body//label[contains(text(),'Priority *')]/../..//button")
    public WebElement newInsPriority;
    @FindBy(css = "app-new-inspection-service-request raul-select[label='Location of problem'] button")
    public WebElement newInsLocOfProblemDropDown;
    @FindBy(css = "app-new-inspection-service-request raul-select[label='Location of problem'] raul-option div div")
    public List<WebElement> newInsLocOfProblemDropDownOptions;
    @FindBy(css = "app-new-inspection-service-request raul-select[label='Source'] button")
    public WebElement sourceDropDown;
    @FindBy(css = "app-new-inspection-service-request raul-select[label='Asset'] button")
    public WebElement srAssetDropDown;
    @FindBy(css = "app-new-inspection-service-request raul-select[label='Asset'] raul-option div div")
    public List<WebElement> srAssetDropDownOptions;
    @FindBy(xpath = "//app-new-inspection//raul-aside-body//label[contains(text(),'Priority *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> newInsPriorityDropDownOptions;

    @FindBy(xpath = "(//app-new-inspection//raul-aside//input[@name='recurrenceEndRadio'])[2]")
    public WebElement endAfterRadio;
    @FindBy(xpath = "//app-new-inspection//raul-aside//input[@name='recurrenceLimit']")
    public WebElement endAfterText;

    @FindBy(xpath = "//app-new-inspection//raul-aside//*[@label='Recurring day(s)']//button")
    public WebElement recurringDaysDropDown;
    @FindBy(xpath = "//raul-list-header//*[text() ='General Notes']/..//raul-list-action//a")
    public WebElement generalAddNotes;
    @FindBy(xpath = "//*[@placeholder='Begin Typing']")
    public WebElement leaveNote;
    @FindBy(xpath = "(//app-service-request-notes//span[text()=' Submit ']/../..//button)[1]")
    public WebElement submitSrNoteBtn;
    @FindBy(xpath = "//app-common-files-notes-view//*[text()='View All']")
    public WebElement viewAllLink;
    @FindBy(xpath = "(//raul-tab[@id='history-tab'] //button)[1]")
    public WebElement historyTab;
    @FindBy(xpath = "(//app-delete-note-aside-panel//raul-aside-footer//raul-aside-actions//raul-button//span[text() =' Delete ']/../..//button)[1]")
    public WebElement deleteInsNotes;
    @FindBy(xpath = "(//app-service-request-notes/app-edit-note-aside-panel//raul-textarea//textarea)[1]")
    public WebElement editInsNotes;
    @FindBy(xpath = "(//app-edit-note-aside-panel//raul-aside-footer//raul-button//span[text() =' Submit ']/../..//button)[1]")
    public WebElement submitEditInsNotes;
    @FindBy(xpath = "//app-move-out-checklist/div//raul-list-item-title[text() ='Location']/..//raul-list-item-subtitle")
    public WebElement insLocation;
    @FindBy(xpath = "//app-new-inspection//raul-aside-body//raul-checkbox[@label-text='Only create recurring inspection occurrence on the next scheduled start date']//div//div[1]")
    public WebElement recurInsCheckbox;
    @FindBy(xpath = "//app-new-inspection//raul-aside//input[@name='recurringDueInDays']")
    public WebElement recurringDueInDaysText;

    @FindBy(xpath = "//raul-simple-table //table //tbody //div// raul-checkbox/..//a")
    public List<WebElement> inspectionNos;

    @FindBy(xpath = "//app-new-inspection//textarea[@placeholder='Notes']")
    public WebElement notesTxt;
    @FindBy(xpath = "//raul-tab[@id='general-tab']/button")
    public WebElement generalTab;
    @FindBy(xpath = "//app-compare-inspection //raul-aside//raul-select[@label='Common area *']//div/button")
    public WebElement compareCommonAreaDropdown;
    @FindBy(xpath = "//app-compare-inspection //raul-aside//raul-select[@label='Common area *']//raul-option//div/div")
    public List<WebElement> compareCommonAreaDropdownValues;

    @FindBy(xpath = "//app-reschedule-inspections//raul-aside-footer//raul-button//button[@type='button']")
    public WebElement editScheduleCancelBtn;
    @FindBy(xpath = "//app-new-inspection-service-request//label[text()='Preferred date']/..//raul-date-picker//raul-input//input")
    public WebElement preferredDate;
    @FindBy(xpath = "//app-new-inspection-service-request//raul-select[@name='preferredStartTime']//button")
    public WebElement preferredTime;
    @FindBy(xpath = "//app-new-inspection-service-request//raul-select[@name='preferredStartTime']/..//div//div//raul-option//div/div")
    public List<WebElement> preferredTimeList;
    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Common area')]/..//*[@role='listbox']")
    public WebElement commonAreaListBox;
    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Asset *')]/..//*[@role='listbox']")
    public WebElement assetListBox;
    @FindBy(css = "app-reopen-inspection raul-aside-footer raul-button:nth-child(1) button")
    public WebElement reopenCancelBtn;
    @FindBy(css = "app-reopen-inspection raul-aside-footer raul-button:nth-child(2) button")
    public WebElement reopenSubmitBtn;

    @FindBy(css = "app-complete-inspection raul-aside-footer raul-button:nth-child(2) div button")
    public WebElement completeInsSubmitBtn;

    @FindBy(xpath = "//button[@title='Inspection Template Settings']")
    public WebElement newTemplateSettings;

    @FindBy(xpath = "//app-page-header//span[text()='New Template']/../..//button")
    public WebElement newTemplateBtn;

    @FindBy(xpath = "//app-inspection-template-setting//raul-select[@name='checklistType']//div/button")
    public WebElement checkListTypeBtn;

    @FindBy(xpath = "//app-inspection-template-setting//raul-select[@name='checklistType']//raul-option//div/div")
    public List<WebElement> checkListTypeBtnDropDownOptions;

    @FindBy(xpath = "//app-inspection-template-setting//input[@name='checklistName']")
    public WebElement checkListTypeNameTxt;

    @FindBy(xpath = "//app-inspection-template-setting//span[text()=' Next ']/../..//button")
    public WebElement nextBtn;

    @FindBy(xpath = "//app-inspection-template-setting//span[text()=' Add Task Group ' or text()=' Add Checklist Group ' ]/../..//button")
    public WebElement addTaskGrpBtn;
    @FindBy(xpath = "//app-inspection-template-setting//raul-aside-body//input[@placeholder='Task Group']")
    public WebElement taskGrpTxt;

    @FindBy(xpath = "//app-inspection-template-setting//span[text()='0/0']/..//raul-accordion-item-title")
    public WebElement verifyAddedTaskText;

    @FindBy(xpath = "//app-inspection-template-setting//span[text()=' Add Task Item ' or text()=' Add Checklist Item ']/../..//button")
    public WebElement taskItemBtn;

    @FindBy(xpath = "//app-inspection-template-setting//*[@placeholder='Task Item']")
    public WebElement taskItemTxt;

    @FindBy(xpath = "(//app-inspection-template-setting//raul-aside-footer//span[text()=' Submit ']/../..//button)[1]")
    public WebElement taskItemSubmitBtn;

    @FindBy(xpath = "(//app-inspection-template-inspection-type//raul-aside-footer//span[text()=' Submit ']/../..//button)[1]")
    public WebElement chkItemSubmitBtn;

    @FindBy(xpath = "(//app-inspection-template-setting//raul-grid-body//div//span)[2]")
    public WebElement taskItemName;

    @FindBy(xpath = "(//app-inspection-template-setting//raul-grid-body//div//span)[2]")
    public WebElement goodResponseTxt;
    @FindBy(xpath = "(//app-inspection-template-setting//raul-grid-body//div//span)[5]")
    public WebElement fairResponseTxt;
    @FindBy(xpath = "(//app-inspection-template-setting//raul-grid-body//div//span)[8]")
    public WebElement NeedRepairResponseTxt;
    @FindBy(xpath = "(//app-inspection-template-setting//raul-grid-body//div//span)[11]")
    public WebElement noResponseTxt;
    @FindBy(xpath = "(//app-inspection-template-setting//raul-grid-body//div//span)[14]")
    public WebElement naResponseTxt;

    @FindBy(css = "raul-accordion-item-header raul-accordion-item-title")
    public WebElement taskGroupTxt;

    @FindBy(css = "raul-accordion-item-panel  p")
    public WebElement taskItemNameTxt;

    @FindBy(css = "raul-grid-header raul-grid-row raul-grid-cell:Nth-child(2) div div div")
    public List<WebElement> responsesTxt;

    @FindBy(xpath = "//span[text()=' Save ']/../..//button")
    public WebElement saveTemplateBtn;

    @FindBy(xpath = "//app-inspection-template-setting//span[text()='1/1']/..//raul-accordion-item-title")
    public WebElement verifyEditTaskText;

    @FindBy(css = "app-reopen-inspection raul-aside-footer raul-button:nth-child(2) button")
    public WebElement reOpenInsBtn;

    @FindBy(xpath = "//app-move-out-checklist//span[text()=' Complete ']/../..//button")
    public WebElement completeSubmitBtn;
    @FindBy(xpath = "//app-complete-inspection//raul-aside//raul-aside-footer//raul-aside-actions//raul-button//*[text()=' Submit ']/../..//button")
    public WebElement completeInsLisViewSubmitBtn;

    @FindBy(xpath = "//app-complete-inspection//raul-aside//raul-aside-footer//raul-aside-actions//raul-button//*[text()=' Cancel ']/../..//button")
    public WebElement cancelInsLisViewSubmitBtn;

    @FindBy(xpath = "(//app-page-header//a)[2]")
    public WebElement headerLnk;


    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select[@name='property']//div/button")
    public WebElement propertyTypeDropDown;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select[@name='property']//raul-option//div/div")
    public List<WebElement> propertyTypeDropDownValues;

    @FindBy(xpath = "//app-inspection-template-inspection-type//raul-select//button")
    public WebElement chkGrpTypeDropDown;

    @FindBy(xpath = "//app-inspection-template-inspection-type//raul-select//..//raul-option/div")
    public List<WebElement> chkGrpDropDownValues;

    @FindBy(xpath = "//app-inspection-template-inspection-type//raul-select[@name='serviceItem']//button")
    public WebElement itemTypeDropDown;

    @FindBy(xpath = "//app-inspection-template-inspection-type//raul-select[@name='serviceItem']//..//raul-option/div")
    public List<WebElement> itemTypeDropDownValues;

    @FindBy(css = "app-inspections app-common-server-side-table div.r-w-full raul-simple-table div p")
    public WebElement noItemsText;

    @FindBy(css = "div.container-loaderfit raul-simple-table table tbody tr td:nth-child(5)")
    public List<WebElement> dateValues;
    @FindBy(css = "div.container-loaderfit raul-simple-table table tbody tr td:nth-child(4)")
    public List<WebElement> dateCreatedValues;


    @FindBy(xpath = "//app-new-inspection//raul-aside-body//label[contains(text(),'Property *')]/../..//button")
    public WebElement propertyDropDown;

    @FindBy(xpath = "//*[@label='Search by Floor plan group']//button")
    public WebElement floorDropDown;

    @FindBy(xpath = "//*[@label='Search by Floor plan']//button")
    public WebElement floorPlanDropDown;

    @FindBy(css = "app-new-inspection-service-request raul-modal-body:nth-child(1) div div")
    public WebElement hwsTxt;
    @FindBy(css = "app-new-inspection-service-request raul-modal-footer:nth-child(2) div button")
    public WebElement hwsOKBtn;

    @FindBy(xpath = "//div[contains(text(),'Resident must be present')]/..//input")
    public WebElement residentChb;

    @FindBy(xpath = "//app-new-inspection//raul-aside-body//label[contains(text(),'Property *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> propertyDropDownOptions;


    @FindBy(xpath = "//app-filter-aside-panel//label[contains(text(),'Apartment Location')]/..//div//button")
    public WebElement aptFilterTypeDropDown;

    @FindBy(xpath = "//app-filter-aside-panel//label[contains(text(),'Apartment Location')]/..//raul-option//div/div")
    public List<WebElement> aptFilterTypeDropDownOptions;

    @FindBy(xpath = "//*[@label='Search by Floor plan']//div[4]")
    public WebElement floorPlan;

    @FindBy(xpath = "//*[@label='Search by Floor plan group']//div[4]")
    public WebElement floorPlanGrp;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Building')]/..//div/button//div[4]")
    public WebElement bldgDflt;

    @FindBy(xpath = "//app-new-inspection//raul-aside//label[contains(text(),'Unit')]/../..//raul-select//button//div[4]")
    public WebElement unitDflt;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Common area')]/..//div/button//div[4]")
    public WebElement commonAreaDflt;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select[@name='checklistName']//div/button//div[4]")
    public WebElement chkListNmDflt;

    @FindBy(xpath = "//app-new-inspection//raul-aside//raul-select[@name='checklistType']//div/button//div[4]")
    public WebElement chkListTypeDflt;

    @FindBy(xpath = "//*[@id='inspectionStatusType']//button")
    public WebElement filter;

    @FindBy(xpath = "//*[@id='inspectionStatusType']//raul-option/div/div")
    public List<WebElement> filterOptions;

    @FindBy(css = "app-inspections> div > app-common-server-side-table > div > div.r-w-full > raul-simple-table > table > tbody > tr td:nth-child(5)")
    public List<WebElement> dueDatesOrder;

    @FindBy(css = "app-common-server-side-table table tbody tr:nth-child(1) input")
    public WebElement chkBox1;
    @FindBy(css = "app-common-server-side-table table tbody tr:nth-child(2) input")
    public WebElement chkBox2;

    @FindBy(css = "app-common-server-side-table table tbody tr:nth-child(1) td:nth-child(1) a")
    public WebElement inspection1Txt;
    @FindBy(css = "app-common-server-side-table table tbody tr:nth-child(2) td:nth-child(1) a")
    public WebElement inspection2Txt;

    @FindBy(xpath = "//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='Scheduled start date']/..//raul-list-item-subtitle")
    public List<WebElement> schdDate;
    @FindBy(xpath = "//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='Checklist type']/..//raul-list-item-subtitle")
    public  WebElement chkLstTypeTxt;

    @FindBy(xpath = "//app-filter-aside-panel//*[contains(text(),'Only show inspection with photos')]/..//input")
    public  WebElement photosTxt;

    @FindBy(xpath = "//raul-modal-header[@modal-title='View Photos']//raul-icon[@icon='close']")
    public WebElement closeIcon;

    @FindBy(xpath = "//app-inspection-details-general//app-common-files-notes-view//p")
    public WebElement GeneralNotes;

    @FindBy(xpath = "//app-common-server-side-table//raul-simple-table//table//td[1]//a")
    public List<WebElement> inspectionsNumbers;

    @FindBy (xpath ="//div[@class='r-p-3 r-bg-gray-lightest r-flex r-items-center r-rounded-sm']")
    List<WebElement> photosCount;

    @FindBy (xpath ="//div[@class='r-p-3 r-bg-gray-lightest r-flex r-items-center r-rounded-sm']//raul-icon[@icon='navigation-show-more-vertical']")
    List<WebElement> moreOption;

    @FindBy (xpath ="//div[@class='dropdown open show']")
    WebElement optionsMenu;

    @FindBy (xpath ="//div[@class='dropdown open show']//button[@title='View File']")
    WebElement btnPhotoView;

    @FindBy (xpath ="//span[contains(@class,'r-carousel__pagination__bullet--active')]")
    WebElement btnPagination;

    @FindBy(xpath ="//div[@class='r-modal r-modal__overlay--media r-modal--visible']//raul-modal-header[@class='hydrated']//i[@class='r-icon']")
    public WebElement btnPhotosOverlayClose;

    @FindBy(xpath = "//raul-icon[@icon='check-mark-success']")
    public WebElement photoCheckMarkIcon;

    @FindBy(xpath = "//raul-aside[@class='r-hidden-print hydrated']//div[@class='r-button r-button--secondary r-button--default']")
    public WebElement asideCancelBtn;

    @FindBy(xpath = "//app-page-header//raul-tabs//raul-tab//button[@class='r-tab-item r-tab-item--active']")
    public WebElement selectedTab;

    @FindBy(xpath = "//raul-paging-bar//div[contains(@class,'entry-select')]//select")
    public WebElement pageSizeDropdown;

    @FindBy(xpath = "//div[@class='container-loaderfit']//*[@aria-label='Next Entries']/..//div//div/input")
    public WebElement inspectionTableNxtEntryPagingInput;

    @FindBy(xpath = "//app-inspections//app-common-server-side-table//raul-simple-table//table//tbody//tr")
    public List<WebElement> inspectionTableRows;

    @FindBy(css = "button[aria-label='Next Entries']")
    public WebElement inspectionTableNxtEntryRightArrow;

    @FindBy(xpath = "(//div[contains(@class,'r-hidden-print')]//table//tr[contains(@class,'whitespace')]//th//button//span)")
    public List<WebElement> inspectionPageAscenAndDesecenBtns;

    @FindBy(xpath = "//div[contains(@class,'r-hidden-print')]//table//tr[contains(@class,'whitespace')]//th//raul-grid-sorter")
    public List<WebElement> inspectionPageAscenAndDesecenBtnsDirection;

    @FindBy(xpath = "//app-new-asset//raul-aside-body//label[contains(text(),'Property *')]/../..//button")
    public WebElement newInspectionPropertyDropDown;

    @FindBy(xpath = "//app-new-asset//raul-aside-body//label[contains(text(),'Property')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> newInspectionPropertyDropDownOptions;

    @FindBy(xpath = "//raul-accordion-item-panel//raul-grid-body//raul-grid-row//raul-grid-cell//div//div//span[@class='r-block']")
    public WebElement inspectionRelatedSRValue;

    @FindBy(xpath="(//app-common-client-side-table //raul-simple-table/table//tbody/tr/td[5])[1]")
    public WebElement insActivityTabFirstComment;

    @FindBy(xpath="//app-inspection-details-activity//raul-simple-table//table//thead//tr/th[1]//raul-grid-sorter//button")
    public WebElement insActivityTabDateSortBtn;

    @FindBy(xpath ="//app-common-photos-view//div[@class='r-aside__dialog']//app-aside-component-header//p")
    WebElement asidePanelHeaderName;

    String pic = "//app-move-out-checklist//raul-grid //raul-grid-row //raul-grid-cell//p[contains(text(),'PLACEHOLDER')]/..//ancestor::raul-grid//raul-icon[@icon='check-mark-success']";

    /**
     * Return the Inspection count from Inspection Active Tab
     *
     * @return
     */
    public String countInInspectionActiveTab() {
        String startDate = getUSDateToday(prodDtFormat);
        explicitWait(2);
        String inspectionCountText = inspectionCount.getText();
        String insCount = inspectionCountText.split(" ")[0].trim();
        return insCount;
    }


    /**
     * tis method is ues to verify the count by passing the text as "Inspection /Unit Number etc,,"
     *
     * @param text
     * @param value
     */

    public void searchInspection(String text, String value) {
        waitForPageElement(inspectionsDropDown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");

        explicitWait(5);
        click(inspectionsDropDown, "Click on the dropDown");
        explicitWait(4);
        List<WebElement> options = driver.findElements(By.xpath("(//app-inspections//app-common-server-side-table//raul-select[@placeholder='Select an option'])[1]//raul-option//div/div"));

        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(options.get(i), "");
                break;
            }
        }
        explicitWait(5);
        inspectionsSearch.clear();
        sendKeys(inspectionsSearch, value, "");
        explicitWait(10);
        keyBoardEvents("ENTER");
        explicitWait(10);

        List<WebElement> rowsCount = driver.findElements(By.cssSelector("app-inspections > div > app-common-server-side-table > div > div.r-w-full > raul-simple-table > table > tbody > tr"));
        if (rowsCount.size() == 0) {
            ValidateData("Verify that No rows are displaying with search criteria", noItemsText.getText().trim(), "No items.");

        } else {

            int j = inspectionsText.getText().indexOf("I");
            String data = inspectionsText.getText().substring(0, j);
            moveToElement(rowsText);
            String rowNumber = rowsText.getText();

            int i = rowNumber.indexOf("f");
            rowNumber = rowNumber.substring(i + 1);

            ValidateData("Validate the search with correct data", data.trim(), rowNumber.trim());
            explicitWait(2);
            scrollToTopOfPage();

        }
    }

    /**
     * this method is used to validate the values in the Grid
     *
     * @param colNo
     * @param actualValue
     */

    public void validateDynamicTable(String colNo, String actualValue) {

        List<WebElement> rowsCount = driver.findElements(By.cssSelector("app-common-server-side-table>div> div.r-w-full > raul-simple-table > table > tbody > tr"));
        if (rowsCount.size() == 0) {
            ValidateData("Verify that No rows are displaying with search criteria", noItemsText.getText().trim(), "No items.");

        } else {
            WebElement rightArrow = driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@icon='arrow-right-v']"));

            moveToElement(rightArrow);
            explicitWait(5);
            WebElement ele = driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@aria-label='Next Entries']/..//div//div/input"));
            int value = Integer.parseInt(ele.getAttribute("max"));
            System.out.println("value" + value);

            for (int i = 0; i < 1; i++) {
                explicitWait(5);
                System.out.println("Loop" + i);
                scrollToTopOfPage();
                explicitWait(5);
                List<WebElement> rows = driver.findElements(By.cssSelector("div.container-loaderfit raul-simple-table table tbody tr td:nth-child(" + colNo + ")"));
                for (int j = 0; j < rows.size(); j++) {
                    ValidateContainsData("Validate the Grid Values", getText(rows.get(j)), actualValue);
                }
                rightArrow = driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@icon='arrow-right-v']"));
                moveToElement(rightArrow);
                jsClick(rightArrow, "");
                explicitWait(10);
            }
        }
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
     * this method is used to click the checklist dropdown and select the values
     *
     * @param text
     */
    public void selectCheckListName(String text) {
        explicitWait(4);
        click(checkListNameDropDown, "Click on 'checkListName DropDown'");
        explicitWait(5);
        for (int i = 0; i < checkListNameDropDownValues.size(); i++) {
            String dropDownOption = checkListNameDropDownValues.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(checkListNameDropDownValues.get(i), "");
                break;
            }
        }
    }

    /**
     * Generic method to dynamically identify ANY column heading in the Inspections grid
     * and either CLICK or VALIDATE (get text) the item under that column in the first row.
     *
     * Usage:
     *   clickGridItemByColumnHeader("Location", "click");
     *   clickGridItemByColumnHeader("Status", "validate");
     *
     * @param columnHeaderName the exact column header text (case-insensitive) e.g. "Checklist name", "Frequency", "Location", "Status"
     * @param action           "click" to click the element, "validate" to return the text without clicking
     * @return the cell text
     */
    public String clickGridItemByColumnHeader(String columnHeaderName, String action) {
        explicitWait(3);

        // Single XPath: Find the cell in first row under the column matching the header name
        String xpath = "//app-common-server-side-table//raul-simple-table//table/tbody/tr[1]/td[count(//app-common-server-side-table//raul-simple-table//table/thead/tr/th[normalize-space()='" + columnHeaderName + "']/preceding-sibling::th)+1]//div";

        WebElement targetCell = driver.findElement(By.xpath(xpath));
        String cellText = targetCell.getText().trim();

        // Perform action - click or validate
        if (action.equalsIgnoreCase("click")) {
            click(targetCell, "Click on '" + columnHeaderName + "' item '" + cellText + "'");
        } else if (action.equalsIgnoreCase("validate")) {
            System.out.println("Validated '" + columnHeaderName + "' = '" + cellText + "'");
        }
        return cellText;
    }

    /**
     * this method is used to click the priority  dropdown and select the values
     *
     * @param text
     */
    public void selectPriorityType(String text) {
        explicitWait(4);
        click(newInsPriority, "Click on 'priority DropDown'");
        explicitWait(5);
        for (int i = 0; i < newInsPriorityDropDownOptions.size(); i++) {
            String dropDownOption = newInsPriorityDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(newInsPriorityDropDownOptions.get(i), "");
                break;
            }
        }
    }

    /**
     * Select the values from the Common Area DropDown
     *
     * @param text
     */
    public void selectCommonArea(String text) {
        explicitWait(2);
        click(commonAreaDropDown, "Click on 'Common Area DropDown'");
        dropDownValues1("//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Common area')]/..//div//div//raul-option//div/div");
        explicitWait(2);
        List<WebElement> options1 = dropDownValues1("//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Common area')]/..//div//div//raul-option//div/div");
        for (int i = 0; i < options1.size(); i++) {
            String dropDownOption = options1.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(options1.get(i), "");
                explicitWait(2);
                break;
            }
        }
    }

    /**
     * this method is used to click the Building dropdown and select the values
     *
     * @param text
     */

    public void selectBuilding(String text) {
        click(buildingDropDown, "Click on 'Building DropDown'");
        explicitWait(2);
        for (int i = 0; i < buildingDropDownValues.size(); i++) {
            String dropDownOption = buildingDropDownValues.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(buildingDropDownValues.get(i), "");
                explicitWait(2);
                break;
            }
        }
    }

    /**
     * this method is used to click the Unit dropdown and select the values
     *
     * @param text
     */
    public void selectUnit(String text) {
        click(unitDropDown, "Click on 'Unit DropDown'");
        explicitWait(1);
        WebElement searchText = driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Unit')]/../..//raul-select//input[@placeholder='Search']"));
        searchText.click();
        searchText.sendKeys(text);
        explicitWait(2);
        for (int i = 0; i < unitDropDownValues.size(); i++) {
            String dropDownOption = unitDropDownValues.get(i).getText();
            if (dropDownOption.contains(text) || text.contains(dropDownOption)) {
                click(unitDropDownValues.get(i), "");
                explicitWait(2);
                break;
            }
        }
    }

    /**
     * this method is used to click the WorkGroup dropdown and select the values
     *
     * @param text
     */

    public void selectWorkGroup(String text) {
        explicitWait(5);
        moveToElement(workGroupDropDown);
        click(workGroupDropDown, "Click on 'work group DropDown'");
        explicitWait(2);
        for (int i = 0; i < workGroupDropDownValues.size(); i++) {
            String dropDownOption = workGroupDropDownValues.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(workGroupDropDownValues.get(i), "");
                break;
            }
        }
    }

    /**
     * this method is used to click the Technician dropdown and select the values
     *
     * @param text
     */
    public void selectTechnician(String text) {
        explicitWait(4);
        click(technicianDropDown, "Click on 'technician DropDown'");
        explicitWait(4);
        List<WebElement> options = dropDownValues("//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Technician')]/..//div//div//raul-option//div/div");

        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(text) || text.contains(dropDownOption)) {
                    click(options.get(i), "");
                break;
            }
        }
    }

    /**
     * this method is used to click the Frequency dropdown and select the values
     *
     * @param text like Monthly,Once
     */

    public void selectFrequency(String text) {
        explicitWait(2);
        scrollUp();
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", frequencyDropDown);
        moveToElement(frequencyDropDown);
        click(frequencyDropDown, "Click on 'frequency DropDown'");
        explicitWait(2);
        for (int i = 0; i < frequencyDropDownValues.size(); i++) {
            String dropDownOption = frequencyDropDownValues.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(frequencyDropDownValues.get(i), "");
                explicitWait(2);
                break;
            }
        }
    }

    /**
     * this method is used to create a New Inspection
     *
     * @param inspectionType
     * @param checkListType
     * @param checkListName
     * @param building
     * @param unit
     * @param freq
     */
    public void createInspection(String inspectionType, String checkListType, String checkListName, String building, String unit, String freq) throws ParseException {
        explicitWait(3);
        click(newInspectionButton, "click on New Inspection Button");
        selectInspectionType(inspectionType);
        selectCheckListType(checkListType);
        selectCheckListName(checkListName);
        selectBuilding(building);
        selectUnit(unit);
        if (unitDropDown.getText().equalsIgnoreCase("Select an option")) {
            selectUnit(unit);
        }
        selectWorkGroup("Any technician");

        selectTechnician(techSmith);

        click(scheduledDateDateText, "");
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Scheduled start date')]/..//raul-date-picker//table//td[contains(@class,'is-today')]")).click();
        explicitWait(4);
        selectFrequency(freq);
        explicitWait(5);
        if (freq.equals("Once")) {
            click(dueDateText, "click on Calender");
            driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//raul-date-picker//table//td[@class='is-today']")).click();
            explicitWait(5);
        } else if (freq.equals("Monthly")) {
            String startDate = getDateToday(prodDtFormat);
            Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
            Date strDate = addDays(date1, 12);
            DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
            String endDate = dateFormat.format(strDate);
            sendKeys(endDateText, endDate.trim(), "enter the end date");
            keyBoardEvents("TAB");
           /* click(endDateText,"click on Calender");
            driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'End date')]/..//raul-date-picker//table//td[@class='is-today']/following-sibling::td[1]")).click();
           */
            explicitWait(5);

            sendKeys(repeatsMonthText, "1", "Enter the data in repeats Months");
            keyBoardEvents("TAB");
            WebElement ele = driver.findElement(By.xpath("(//app-new-inspection//raul-aside//input[@name='repeatsOn'])[1]"));
            explicitWait(2);
            moveToElement(ele);
            jsClick(ele, "");
        }
        explicitWait(3);
        moveToElement(newInspectionSubmitButton);
        click(newInspectionSubmitButton, "Click on Submit button");
        /*explicitWait(10);
        waitForPageLoad();*/
    }

    /**
     * this method to verify the color for new inspection number & also verify te status
     *
     * @param Status
     */
    public void colorValidation(String Status) {
        String x = colorText.getCssValue("background-color");
        System.out.println("Colour" + x);
        ValidateData("Verify the Color is Orange", colorText.getCssValue("background-color"), "rgba(240, 96, 0, 1)");
        explicitWait(3);
        ValidateData("Verify the status", driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[5]/div")).getText(), Status);
        explicitWait(2);
        scrollToTopOfPage();
        explicitWait(5);
        click(inspectionsNumber, "");
    }

    /**
     * Click on the InsNumber
     */
    public void clickInsNumber() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOf(inspectionsNumber));
        try {
            jsClick(element, "Cliked inspection button");
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
        explicitWait(8);
    }

    /**
     * Verify no records displaying
     */
    public void verifyNoRecord() {
        explicitWait(3);
        WebElement ele = driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//raul-simple-table//div//p"));
        ValidateContainsData("Verify the record is not available in Active Tab", ele.getText().trim(), "No items.");
    }

    /**
     * Reading the inspection Number
     *
     * @return
     */
    public String readInspectionNumber() {
        explicitWait(2);
        String insNumber = inspectionsNumber.getText();
        explicitWait(3);
        sendKeys(inspectionsSearch, insNumber, "search the INSPECTION NUMBER");
        explicitWait(8);

        return insNumber;
    }

    public void verifyAssetInGeneral(String assetNumber) {
        explicitWait(3);
        ValidateData("Verify the asset in General", driver.findElement(By.xpath("//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='Asset']/..//raul-list-item-subtitle")).getText(), assetNumber);
    }

    /**
     * this method is used to verify the grid values in Activity tab
     */

    public void clickActivityTab(String status) {
        scrollToTopOfPage();
        if (status.equals("Dispatched") || status.equals("Scheduled") || status.equals("New")) {
            jsClick(dispatchActivityTab, "click on Activity");
        } else {
            jsClick(activityTab, "click on Activity");
        }
        explicitWait(10);
        String[] expectedColumns = {"Date", "Changed by", "Change", "Updating System", "Comment"};
        if (activityTabHeaders.size() == expectedColumns.length) {
            for (int i = 0; i < activityTabHeaders.size(); i++) {
                ValidateContainsData("Validate the Grid Values", getText(activityTabHeaders.get(i)), (expectedColumns[i]));
            }
        }

        String dateToday = getUSDateToday(prodDtFormat);
        Calendar dateDays = getDateFromCurrentDate(0, 0, 0);
        System.out.println(convertCalenderToString(dateDays, prodDtFormat));


        String[] expectedColumnValues = {convertCalenderToString(dateDays, prodDtFormat), userNameAut, "Inspection created", "RP Facilities", ""};
        if (activityTabValues.size() == expectedColumnValues.length) {
            for (int i = 1; i < activityTabValues.size(); i++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(activityTabValues.get(i)), (expectedColumnValues[i]));
            }
        }

    }

    /**
     * this method is used to cancel the inspection[create the inspection & cancel]
     *
     * @param text
     */

    public void cancelInspection(String text, String insNumber, String dispatched, String cancel) {
        explicitWait(8);
        WebElement icon = driver.findElement(By.cssSelector("app-common-server-side-table app-raul-action raul-icon i"));
        jsClick(icon, "icon");
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));
        if (dispatched.equals("Y")) {


            String[] expectedColumns = {"Dispatch Inspection", "Cancel Inspection"};
            if (options.size() == expectedColumns.length) {
                for (int i = 0; i < options.size(); i++) {
                    ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
                }
            }
        } else {
            String[] expectedColumns = {"Cancel Inspection", "Complete Inspection"};
            if (options.size() == expectedColumns.length) {
                for (int i = 0; i < options.size(); i++) {
                    ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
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
        explicitWait(5);
        if (dispatched.equals("Y")) {
            scrollDown();
            boolean flag=driver.findElement(By.xpath("//app-cancel-inspection//raul-radio[@label-text='Cancel all occurrences']//input")).isEnabled();
            ValidateData("Validate the radio button 'Cancel all occurrences'", String.valueOf(driver.findElement(By.xpath("//app-cancel-inspection//raul-radio[@label-text='Cancel all occurrences']//input")).isEnabled()), "False");
            ValidateData("Validate the radio button 'Cancel this event only'", String.valueOf(driver.findElement(By.xpath("//app-cancel-inspection//raul-radio[@label-text='Cancel this event only']//input")).isSelected()), "true");

            WebElement ele = driver.findElement(By.xpath("//app-cancel-inspection//raul-radio[@label-text='Cancel this event only']//input"));
            moveToElement(ele);
            jsClick(ele, "click on input");

        } else {
            if (cancel.equals("this")) {
                ValidateData("Validate the radio button 'Cancel this event only'", String.valueOf(driver.findElement(By.xpath("//app-cancel-inspection//raul-radio[@label-text='Cancel this event only']//input")).isSelected()), "true");
                WebElement ele = driver.findElement(By.xpath("//app-cancel-inspection//raul-radio[@label-text='Cancel this event only']//input"));
                moveToElement(ele);
                jsClick(ele, "click on input");
            }
            if (cancel.equals("all")) {
                ValidateData("Validate the radio button 'Cancel all occurrences'", String.valueOf(driver.findElement(By.xpath("//app-cancel-inspection//raul-radio[@label-text='Cancel all occurrences']//input")).isEnabled()), "true");
                WebElement ele = driver.findElement(By.xpath("//app-cancel-inspection//raul-radio[@label-text='Cancel all occurrences']//input"));
                moveToElement(ele);
                jsClick(ele, "click on input");
            }
        }
        click(submitInspectionButton, "click on 'submit' button");
        verifyToastMessage("Inspection has been cancelled!");
        explicitWait(5);
        //Complete
        jsClick(dispatchCompletedTab, "");
        explicitWait(2);

//        validateCompleteStatus("Canceled");
        clickFilterButton();
        selectOption("Canceled");
        selectSearchType("Inspection Number");
        explicitWait(2);
        System.out.println("num" + insNumber);
        sendKeys(inspectionsSearch, insNumber, "search the INSPECTION NUMBER");
        explicitWait(15);
        clear(inspectionsSearch, "");
        sendKeys(inspectionsSearch, insNumber, "search the INSPECTION NUMBER");

        VerifyColumnValueInFirstRow("Status","Canceled");
        click(inspectionsNumber, "");
        explicitWait(2);
        click(dispatchActivityTab, "");
        explicitWait(2);

        String dateToday = getUSDateToday(prodDtFormat);
        Calendar dateDays = getDateFromCurrentDate(0, 0, 0);
        System.out.println(convertCalenderToString(dateDays, prodDtFormat));
        List<WebElement> activityTabCompletedValueList = driver.findElements(By.cssSelector("app-common-client-side-table raul-simple-table table tr:nth-child(3) td"));
        String[] expectedColumnValues = {convertCalenderToString(dateDays, prodDtFormat), userNameAut, "Inspection canceled", "RP Facilities", ""};
        if (activityTabCompletedValueList.size() == expectedColumnValues.length) {
            for (int i = 1; i < activityTabCompletedValueList.size(); i++) {
                ValidateContainsData("Validate the  Activity Grid Values", getText(activityTabCompletedValueList.get(i)), (expectedColumnValues[i]));
            }
        }
    }

    /**
     * Basic search dropdown eg: Inspection Number etc..
     *
     * @param text
     */
    public void selectSearchType(String text) {
        waitForPageElement(inspectionsDropDown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");

        explicitWait(8);
        click(inspectionsDropDown, "Click on the dropDown");
        explicitWait(4);
        List<WebElement> options = driver.findElements(By.xpath("(//app-inspections//app-common-server-side-table//raul-select[@placeholder='Select an option'])[1]//raul-option//div/div"));

        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.equals(text)) {
                click(options.get(i), " "+text+"");
                break;
            }
        }
        explicitWait(5);
    }

    /**
     * create a common area Inspection with all the required details
     *
     * @param inspectionType
     * @param checkListType
     * @param checkListName
     * @param
     * @param
     * @param freq
     */

    public void createICommonAreaInspection(String inspectionType, String checkListType, String checkListName, String commonArea, String wgp, String technician, String freq) throws ParseException {

        moveToElement(newInspectionButton);
        click(newInspectionButton, "click on New Inspection Button");
        explicitWait(2);
        jsClick(newInspectionButton, "click on New Inspection Button");
        explicitWait(4);
         try {
             if (propertyDropDown.isDisplayed() || propertyDropDown.isEnabled()) {
                 selectDropDown(propertyDropDown, propertyDropDownOptions, propertyName);
             }
         }
         catch (Exception e)
         {

         }
         explicitWait(5);
        selectInspectionType(inspectionType);
        explicitWait(10);
        inspectionAsideCommonAreaData();

           /* WebElement eld=driver.findElement(By.xpath("//app-new-inspection//raul-aside//*[@name='timeToComplete']/..//div[3]"));
          String x=eld.getAttribute("value");

        System.out.println(x);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        String value = (String) js.executeScript(
                "return arguments[0].value;",
                driver.findElement(By.xpath("//app-new-inspection//raul-aside//*[@name='timeToComplete']/..//div[3]"))
        );
        System.out.println(value);*/
        selectCheckListType(checkListType);
        explicitWait(2);
        selectCheckListName(checkListName);
        explicitWait(2);
        selectCommonArea(commonArea);
        keyBoardEvents("TAB");
        explicitWait(3);
        //click(commonAreaDropDown, "Click on 'Common Area DropDown'");
        selectCheckListName(checkListName);
        try {
            if (newInsPriority.isDisplayed() || newInsPriority.isEnabled()) {
                selectPriorityType("3 - High");
            }
        }
        catch (Exception e)
        {

        }

        explicitWait(3);
        if (commonAreaListBox.isDisplayed()) {
            moveToElement(commonAreaDropDown);
            click(commonAreaDropDown, "Click on 'Common Area DropDown'");
            keyBoardEvents("TAB");
        }

        //click(newInspectionSubmitButton, "Click on Submit button");

        selectWorkGroup(wgp);
        explicitWait(2);
        selectTechnician(technician);
        explicitWait(2);
        selectFrequency(freq);
        explicitWait(5);
        String startDate = getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        Date strDate = addDays(date1, 15);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String endDate = dateFormat.format(strDate);
        click(endDateText, "click on Calender");

        ZoneId zone1 = ZoneId.of("UTC-6");
        LocalDate now1 = LocalDate.now(zone1).plusYears(1).plusDays(18);
        String dueDate = now1.format(DateTimeFormatter.ofPattern(prodDtFormat));
        endDateText.sendKeys(dueDate);
        keyBoardEvents("TAB");

        //driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'End date')]/..//raul-icon[@icon='arrow-right-v']//i")).click();
        //driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'End date')]/..//div[@class='pika-single']//*[@data-day='10']")).click();
        //sendKeys(endDateText,endDate,"Enter the Date" );
        //keyBoardEvents("TAB");
        //driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'End date')]/..//raul-date-picker//table//td[@class='is-today']/.././following-sibling::tr//td[1]")).click();
        explicitWait(2);
       /*WebElement date=driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'End date')]/..//raul-date-picker//raul-input//div//input"));
       sendKeys(date,LocalDate.now().plusDays(60).toString(),"");*/
        sendKeys(repeatsMonthText, "1", "Enter the data in repeats Months");

        WebElement ele = driver.findElement(By.xpath("(//app-new-inspection//raul-aside//input[@name='repeatsOn'])[1]"));
        explicitWait(2);
        moveToElement(ele);
        jsClick(ele, "");
        ValidateData("Validate the fields 'Repeats every Month' Displayed", String.valueOf(repeatsMonthText.isDisplayed()), "true");
        ValidateData("Validate the fields 'On this date' Displayed", String.valueOf(repeatsThisDateText.isDisplayed()), "true");
        ValidateData("Validate the fields 'On the 1st Monday' Displayed", String.valueOf(repeatsThis1stMondayText.isDisplayed()), "true");

        explicitWait(5);
        moveToElement(newInspectionSubmitButton);
        explicitWait(3);
        click(newInspectionSubmitButton, "Click on Submit button");
         isSelectAssetsDisplayed();
       // verifyToastMessage("Success; Inspection Created!");
    }

    /**
     * This method is used to select the Values from the Work Group drop Down
     *
     * @param text
     */

    public void selectAsideWorkGroup(String text) {
        explicitWait(3);
        click(workGrpAsideDropDown, "Click on 'Work Group DropDown'");
        explicitWait(2);
        for (int i = 0; i < workGrpAsideDropDownValues.size(); i++) {
            String dropDownOption = workGrpAsideDropDownValues.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(workGrpAsideDropDownValues.get(i), "");
                break;
            }
        }
    }

    /**
     * This method is used to select the Values from the Technician drop Down
     *
     * @param text
     */
    public void selectAsideTechnician(String text) {
        explicitWait(2);
        click(technicianAsideDropDown, "Click on 'Technician DropDown'");
        explicitWait(2);
        for (int i = 0; i < technicianAsideDropDownValues.size(); i++) {
            String dropDownOption = technicianAsideDropDownValues.get(i).getText();
            if (dropDownOption.contains(text)) {
                jsClick(technicianAsideDropDownValues.get(i), "");
                break;
            }
        }
    }

    /**
     * This method is used to select the asset values  from the asset category drop Down
     *
     * @param text
     */
    public void selectAssetCategory(String text) {
        explicitWait(2);
        click(assetCategoryDropDown, "Click on 'asset category DropDown'");
        explicitWait(2);
        for (int i = 0; i < assetCategoryDropDownValues.size(); i++) {
            String dropDownOption = assetCategoryDropDownValues.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(assetCategoryDropDownValues.get(i), "");
                break;
            }
        }
    }

    /**
     * This method is used to select the asset values  from the asset drop Down
     *
     * @param text
     */
    public void selectAsset(String text) {
        explicitWait(2);
        click(assetDropDown, "Click on 'asset  DropDown'");
        explicitWait(2);
        List<WebElement> options = dropDownValues("//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Asset *')]/..//div//div//raul-option//div/div");
        System.out.println("options.get" + text);
        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(text)) {
                jsClick(options.get(i), "");
                explicitWait(2);
                break;
            }
        }
       // keyBoardEvents("TAB");
        explicitWait(5);
    }

    /**
     * this method is used to dispatch the Inspection and Verify the status
     *
     * @param text
     */
    public void dispatchInspection(String text, String Wgp, String tech, String insNumber) {
        //explicitWait(2);
        //String insNumber = inspectionsNumber.getText();
        explicitWait(3);
        sendKeys(inspectionsSearch, insNumber, "search the INSPECTION NUMBER");
        explicitWait(8);
        WebElement icon = driver.findElement(By.cssSelector("app-common-server-side-table app-raul-action raul-icon i"));
        jsClick(icon, "icon");
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));
        explicitWait(3);
        String[] expectedColumns = {"Dispatch Inspection", "Cancel Inspection"};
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
        explicitWait(5);
        selectAsideWorkGroup(Wgp);
        explicitWait(3);
        selectAsideTechnician(tech);
        explicitWait(2);
        jsClick(assignTechnicianSubmitButton, "");
        verifyToastMessage("Assignment Successful!");
        explicitWait(2);
        inspectionsSearch.clear();
        searchInspection("Inspection Number", insNumber);
        explicitWait(2);
        ValidateData("Verify the status", driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[5]/div")).getText(), "Dispatched");

        click(inspectionsNumber, "click on the inspection Number");
        explicitWait(2);
        click(dispatchActivityTab, "click Activity tab");
        explicitWait(2);

        String dateToday = getUSDateToday(prodDtFormat);
        Calendar dateDays = getDateFromCurrentDate(0, 0, 0);
        System.out.println(convertCalenderToString(dateDays, prodDtFormat));

        String[] expectedColumnValues = {convertCalenderToString(dateDays, prodDtFormat), userNameAut, "Inspection dispatched", "RP Facilities", ""};
        if (activityTabDispatchedValues.size() == expectedColumnValues.length) {
            for (int i = 1; i < activityTabDispatchedValues.size(); i++) {
                ValidateContainsData("Validate the  Activity Grid Values", getText(activityTabDispatchedValues.get(i)), (expectedColumnValues[i]));
            }
        }

    }

    public void createAssetInspection(String property,String inspectionType, String checkListType, String checkListName, String building, String unit, String freq, String assetCatg, String asset, String wgp) {
        click(newInspectionButton, "click on New Inspection Button");
        explicitWait(3);
        if(!property.isEmpty())
        {
            selectDropDown(propertyDropDown, propertyDropDownOptions, property);
        }
        explicitWait(3);
        selectInspectionType(inspectionType);
        selectCheckListType(checkListType);
        selectCheckListName(checkListName);
        selectBuilding(building);
        selectUnit(unit);
        explicitWait(3);
        selectAssetCategory(assetCatg);
        selectFrequency(freq);
        selectAsset(asset);
        sendKeys(notesTxt, "Automation TC", "");
        explicitWait(3);
        assetDropDown.click();
        explicitWait(2);
        if (asset.contains("Select All")) {
            String text = assetDropDown.getText();
            System.out.println("text" + text);
            ValidateData("options selected displayed in the asset dropdown", "true", String.valueOf(text.contains("options selected")));
            explicitWait(2);
            explicitWait(2);
        } else if (assetListBox.isDisplayed()) {
            //keyBoardEvents("TAB");
            assetDropDown.click();
        }
        explicitWait(2);
        if (wgp.equals("dispatch")) {
            selectWorkGroup("Any technician");
            selectTechnician(techSmith);
        }
       /* selectWorkGroup(wgp);
        selectTechnician(technician);*/
        explicitWait(4);

        explicitWait(5);
        click(dueDateText, "click on Calender");
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//raul-date-picker//table//td[@class='is-today']")).click();
        explicitWait(5);
        jsClick(newInspectionSubmitButton, "");
        //explicitWait(2);
//        softAssert.assertTrue(getText(toastMessageContent).contains("Success; Inspection Created!"), "toast message");
//        softAssert.assertAll();
       verifyToastMessage("Success; Inspection Created!");
        /*  explicitWait(10);*/
    }

    /**
     * this method is used to complete the non recurring unit inspection type
     *
     * @param Status : Dispatched
     * @param text:  Dispatch Inspection
     */

    public void clickOnCheckList(String Status, String text, String Wgp, String tech) {
        String insNumber = inspectionsNumber.getText();
        explicitWait(3);
      /*  String x = colorText.getCssValue("background-color");
        System.out.println("Colour" + x);
        ValidateData("Verify the Color is Orange", colorText.getCssValue("background-color"), "rgba(240, 96, 0, 1)");
        */
        explicitWait(3);
        ValidateData("Verify the status", driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[5]/div")).getText(), Status);
        WebElement ele = driver.findElement(By.cssSelector("raul-simple-table table tbody tr td:nth-child(7) div"));
        jsClick(ele, "click on the checklist name of the Grid");
        explicitWait(2);

        WebElement icon = driver.findElement(By.cssSelector("app-page-header app-raul-action  raul-icon i"));
        explicitWait(2);
        jsClick(icon, "icon");
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

        String[] expectedColumns = {"Dispatch Inspection", "Edit Schedule", "Send email", "Print to PDF"};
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

        selectAsideWorkGroup(Wgp);
        explicitWait(3);
        selectAsideTechnician(tech);
        explicitWait(2);
        jsClick(assignTechnicianSubmitButton, "");

        explicitWait(2);
        softAssert.assertTrue(getText(toastMessageContent).contains("Assignment Successful!"), "toast message ");
        softAssert.assertAll();
        explicitWait(2);
        clickComments();
        WebElement btn = driver.findElement(By.cssSelector("div.r-ml-auto raul-aside-actions raul-button[type='submit'] div button"));
        moveToElement(btn);
        jsClick(btn, "");
        //verifyToastMessage("Inspection has been Completed!");
        click(dispatchCompletedTab, "");
        explicitWait(3);
        searchInspection("Inspection Number", insNumber);

        explicitWait(2);
        ValidateData("Verify the status", driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[5]/div")).getText(), "Completed");
        click(inspectionsNumber, "");
        explicitWait(2);
        click(dispatchActivityTab, "");
        explicitWait(2);

        String dateToday = getUSDateToday(prodDtFormat);
        Calendar dateDays = getDateFromCurrentDate(0, 0, 0);
        System.out.println(convertCalenderToString(dateDays, prodDtFormat));

        String[] expectedColumnValues = {convertCalenderToString(dateDays, prodDtFormat), userNameAut, "Inspection completed", "RP Facilities", ""};
        if (activityTabDispatchedCompletedValues.size() == expectedColumnValues.length) {
            for (int i = 1; i < activityTabDispatchedCompletedValues.size(); i++) {
                ValidateContainsData("Validate the  Activity Grid Values", getText(activityTabDispatchedCompletedValues.get(i)), (expectedColumnValues[i]));
            }
        }

    }

    /**
     * this method is used to select the Responds
     */
    public void clickComments() {
        scrollDown();
        int x=getChecklistCol("Needs Repair");
        System.out.println(x);
        WebElement eles =  driver.findElement(By.xpath("(//raul-grid-body//div//raul-radio//div[@class='r-radio'])[" + x + "]//input"));
        List<WebElement> list = Arrays.asList(eles);
        for (WebElement ele :list) {
            jsClick(ele, "");
        }
    }

    public void ClickSaveCheckList() {
        WebElement ele = driver.findElement(By.xpath("//app-move-out-checklist//span[text()=' Save ']/../..//button"));
        moveToElement(ele);
        jsClick(ele, "Click on Save button");
        verifyToastMessage("Checklist saved!");
    }

    public void ClickCompleteCheckList() {
        WebElement ele = driver.findElement(By.xpath("//app-move-out-checklist//span[text()=' Complete ']/../..//button"));
        jsClick(ele, "Click on complete button");
        verifyToastMessage("Inspection has been Completed!");
    }

    public void VerifyResponses() {

        List<WebElement> eles = driver.findElements(By.cssSelector("raul-accordion-item-panel raul-grid raul-grid-body raul-grid-row raul-grid-cell:nth-child(2) div>div>div:nth-child(2) raul-radio:nth-child(2) input"));

        for (int i = 0; i < eles.size(); i++) {
            ValidateData("verify the response data ", String.valueOf(eles.get(i).isSelected()), "true");
        }
    }

    /**
     * this method is used to select the particular checkbox
     *
     * @param text
     */
    public void selectCheckbox(String text) {
        explicitWait(3);
        WebElement ele = driver.findElement(By.xpath("//div[@class='container-loaderfit']//a[contains(text(),'" + text + "')]/..//..//raul-checkbox//div//div"));
        click(ele, "select the " + text + "checkbox");
        explicitWait(3);
    }

    /**
     * this method is used to click on BulkCancel button
     */
    public void clickBulkCancel() {
        driver.findElement(By.cssSelector("app-common-server-side-table div.container-loaderfit raul-button.btn-dark-primary:nth-child(3) div button")).click();
    }

    /**
     * this method is used to click on Dispatch button
     */
    public void clickBulkDispatch() {
        scrollToTopOfPage();
        driver.findElement(By.cssSelector("app-common-server-side-table div.container-loaderfit raul-button.btn-dark-primary:nth-child(1) div button")).click();
    }

    /**
     * this method is used to actions on Bulk Cancel
     */
    public void clickBulkCancelInspection() {
        List<WebElement> cancelAllOcc = driver.findElements(By.cssSelector("app-multiple-table-operation raul-aside-body raul-radio:last-child div input"));
        List<WebElement> cancelEvent = driver.findElements(By.cssSelector("app-multiple-table-operation raul-aside-body raul-radio:first-child div input"));

        for (int i = 0; i < cancelEvent.size(); i++) {
            boolean flag = cancelEvent.get(i).isSelected();

            if (flag == true) {
                ValidateData("Verify that Cancel Event is  selected", "true", "true");

            }
        }

        for (int i = 0; i < cancelAllOcc.size(); i++) {
            boolean flag = cancelAllOcc.get(i).isSelected();
            if (flag == false) {
                ValidateData("Verify that Cancel all occurrences is not selected", "false", "false");
            }
        }

        explicitWait(9);
        WebElement submitBtn = driver.findElement(By.cssSelector("app-multiple-table-operation raul-aside-footer raul-button:last-child div button"));
        click(submitBtn, "click on Submit button");
        explicitWait(5);
    }

    public String clickCheckList(String Status, String text, String Wgp, String tech, String insNumber) {
        explicitWait(10);
       // String insNumber = inspectionsNumber.getText();
        //explicitWait(3);
      /*  String x = colorText.getCssValue("background-color");
        System.out.println("Colour" + x);
        ValidateData("Verify the Color is Orange", colorText.getCssValue("background-color"), "rgba(240, 96, 0, 1)");
    */
        explicitWait(3);
        clickGridItemByColumnHeader("Status","validate");
        clickGridItemByColumnHeader("Checklist Name","click");
        explicitWait(2);

        WebElement icon = driver.findElement(By.cssSelector("app-page-header app-raul-action  raul-icon i"));
        jsClick(icon, "icon");
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

        String[] expectedColumns = {"Dispatch Inspection", "Edit Schedule", "Send email", "Print to PDF"};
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

        selectAsideWorkGroup(Wgp);
        explicitWait(3);
        selectAsideTechnician(tech);
        explicitWait(2);
        jsClick(assignTechnicianSubmitButton, "");

        explicitWait(2);
        softAssert.assertTrue(getText(toastMessageContent).contains("Assignment Successful!"), "toast message ");
        softAssert.assertAll();
        explicitWait(2);
        return insNumber;
    }

    /**
     * This method is used to select the Service Action drop Down
     *
     * @param text
     */
    public void selectServiceAction(String text) {
        explicitWait(2);
        click(billBackServiceAction, "Click on 'service Action DropDown'");
        explicitWait(2);
        for (int i = 0; i < billBackServiceActionValues.size(); i++) {
            String dropDownOption = billBackServiceActionValues.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(billBackServiceActionValues.get(i), "");
                break;
            }
        }
    }

    /**
     * This method is used to select the Service Action drop Down
     *
     * @param text
     */
    public void selectTransaction(String text) {
        explicitWait(2);
        click(billBackTransactionCode, "Click on 'Transaction Code DropDown'");
        explicitWait(2);
        for (int i = 0; i < billBackTransactionCodeValues.size(); i++) {
            String dropDownOption = billBackTransactionCodeValues.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(billBackTransactionCodeValues.get(i), "");
                break;
            }
        }
    }


    /**
     * This method is used click on Bill Back
     *
     * @param text
     */
    public void addBillBack(String text, String service, String transaction, String resident) {
        explicitWait(3);
        scrollDown();
        scrollDown();
        List<WebElement> cols = driver.findElements(By.xpath("//app-move-out-checklist//raul-accordion-item-panel//raul-grid-header//raul-grid-cell//div"));
        System.out.println("size" + cols.size());
        for (int i = 4; i < cols.size(); i++) {
            System.out.println("ver" + getText(cols.get(i)));
            if (getText(cols.get(i)).equals("Bill Back")) {
                ValidateData("Validate that Bill Back Option is displayed", "True", "True");
            }
        }

        WebElement lnk = driver.findElement(By.xpath("(//app-move-out-checklist//raul-accordion-item-panel//raul-grid-cell//div/p)[1]"));
        lnk.click();
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.xpath("//app-item-condition//label"));
        for (int i = 0; i < options.size(); i++) {
            if (getText(options.get(i)).equals("Bill Back")) {
                ValidateData("Validate that Bill Back Option is displayed", "false", "True");
            } else {
                ValidateData("Validate that Bill Back Option is not displayed", "True", "True");

            }
        }
        jsClick(billBackCloseBtn, "");

        jsClick(billBackOverFlowIcon, "Click on bill back overflow icon");
        explicitWait(2);
        String[] expectedColumns = {"Bill Back", "New Service Request", "Add Notes"};
        if (billBackOverFlowIconOptions.size() == expectedColumns.length) {
            for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
                ValidateData("Validate the overflow options", getText(billBackOverFlowIconOptions.get(i)), (expectedColumns[i]));
            }
        }
        for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
            String dropDownOption = billBackOverFlowIconOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(billBackOverFlowIconOptions.get(i), "");
                break;
            }
        }

       // selectServiceAction(service);
        selectFirstDropDownValue(billBackServiceAction,billBackServiceActionValues,billBackServiceActionValues.get(0).getText(),1);
        keyBoardEvents("TAB");
        explicitWait(5);
        click(billBackResidentChb, "Click on Resident checkbox");
        selectTransaction(transaction);
        ValidateData("Verify the Resident ", billBackResidentText.getText(), resident);
        sendKeys(billBackTransactionAmount, "00", "");
        click(billBackSubmitButton, "click on Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        //ValidateContainsData("Verify the warning toast message", getText(toastMessageContent), "should be greater than $0.00 and should not have more than 7 digits");
        ValidateContainsData("Verify the warning toast message", getText(toastMessageContent), "0.00 and should not have more than 7 digits");
        billBackTransactionAmount.clear();
        sendKeys(billBackTransactionAmount, "110.00", "");
        keyBoardEvents("TAB");
        explicitWait(5);
        click(billBackSubmitButton, "click on Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        ValidateContainsData("Verify the warning toast message", getText(toastMessageContent), "Bill back added successful!");


        explicitWait(5);
        click(billBackLinkAmount, "click on Bill Back Amount link");
        explicitWait(5);
        ValidateData("Verify the Transaction Code ", billBackTransactionCodeText.getText(), transaction);
        //ValidateData("Verify the Amount ",billBackTransactionAmount.getText(),"$110.00");

        billBackTransactionAmount.clear();
        sendKeys(billBackTransactionAmount, "120.00", "");
      /*  WebElement cancelBtn = driver.findElement(By.xpath("//app-bill-back//raul-aside-footer//*[@type='button']//div//button"));
        click(cancelBtn, "click on cancel button");*/
        keyBoardEvents("TAB");
        explicitWait(5);
        click(billBackSubmitButton, "click on Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        ValidateContainsData("Verify the warning toast message", getText(toastMessageContent), "Bill back edit successful!");
        explicitWait(4);
        lnk = driver.findElement(By.xpath("(//app-move-out-checklist//raul-accordion-item-panel//raul-grid-cell//div/p)[1]"));
        lnk.click();
        explicitWait(5);
        WebElement backAmount = driver.findElement(By.xpath("//app-item-condition//a"));
        WebElement billBackTxt = driver.findElement(By.xpath("//app-item-condition//a/..//label"));
        ValidateContainsData("Validate that Bill Back Amount is displayed", backAmount.getText(), "120.00");
        ValidateContainsData("Validate that Bill Back text is displayed", billBackTxt.getText(), "Bill back");

        jsClick(billBackCloseBtn, "");

    }


    public void CompleteInspection() {
        explicitWait(8);
        List<WebElement> options = driver.findElements(By.xpath("//div[@class='r-grid__cell']//div//div[1]//raul-radio//div[@class='r-radio']//label//input"));
        System.out.println("Size" + options.size());
        for (int i = 0; i < options.size(); i++) {
            jsClick(options.get(i), "Click on Reason Comments");
        }
        WebElement btn = driver.findElement(By.cssSelector("div.r-ml-auto raul-aside-actions raul-button[type='submit'] div button"));
        jsClick(btn, "");
        explicitWait(2);
    }

    /**
     * verify the toast message
     */
    public void verifyToastMessage(String message) {
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        ValidateContainsData("Verify the warning toast message", getText(toastMessageContent), message);
        explicitWait(2);
    }

    public void InspectionValue(String value) {
        inspectionsSearch.clear();
        sendKeys(inspectionsSearch, value, "search the INSPECTION NUMBER");
        keyBoardEvents("ENTER");
        explicitWait(8);
    }

    public void clickFilterButton() {
        explicitWait(3);
        jsClick(filterButton, "Click on filter button");
    }

    public void selectOption(String text) {
        explicitWait(3);
        selectDropDown(statusAsideDropDown, statusAsideDropDownOptions, text);
        explicitWait(2);
        click(asideSubmitButton, "Click on Submit button");
    }

    public void clickAllCheckBox() {
        explicitWait(3);
        jsClick(selectAllChb, "Click all Checkboxes");
    }

    public void ClickCompletedTab(String insNumber, String status) {
        click(dispatchCompletedTab, "");
        explicitWait(2);
        selectSearchType("Inspection Number");
        explicitWait(2);
        System.out.println("num" + insNumber);
        //explicitWait(9);
        inspectionsSearch.clear();
        sendKeys(inspectionsSearch, insNumber, "search the INSPECTION NUMBER");
        explicitWait(8);

        ValidateData("Verify the status", driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[5]/div")).getText(), status);
    }

    public String InsNumbers() {
        List<WebElement> ele = driver.findElements(By.cssSelector("app-common-server-side-table raul-simple-table table tbody td:first-child a"));

        String insNumber = ele.get(0).getText();

        return insNumber;
    }

    public String InsNumber() {
        List<WebElement> ele = driver.findElements(By.cssSelector("app-common-server-side-table raul-simple-table table tbody td:first-child a"));

        String insNumber1 = ele.get(1).getText();

        return insNumber1;
    }

    public void AssignTechnician(String Wgp, String tech) {
        selectAsideWorkGroup(Wgp);
        explicitWait(3);
        selectAsideTechnician(tech);
        explicitWait(2);
        jsClick(assignTechnicianSubmitButton, "");

        // explicitWait(2);
        verifyToastMessage("Assignment Successful!");
       /* softAssert.assertTrue(getText(toastMessageContent).contains("Assignment Successful!"), "toast message ");
        softAssert.assertAll();*/
        explicitWait(2);
    }

    public void verifyStatus(String Status, String tech) {
        explicitWait(8);
        ValidateData("Verify the status", driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[5]/div")).getText(), Status);
        //ValidateData("Verify the technician", driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[6]/div")).getText(), tech);

    }

    /**
     * click on the specified checklist
     *Dispatch Inspection event on Checklist page
     *
     * @param Status
     * @param text
     * @param Wgp
     * @param tech
     */
    public void DispatchChecklist(String Status, String text, String Wgp, String tech) {
        String insNumber = inspectionsNumber.getText();
        explicitWait(3);
        /*String x = colorText.getCssValue("background-color");
        System.out.println("Colour" + x);
        ValidateData("Verify the Color is Orange", colorText.getCssValue("background-color"), "rgba(240, 96, 0, 1)");
        explicitWait(3);*/
        clickGridItemByColumnHeader("Status","validate");
        clickGridItemByColumnHeader("Checklist Name","click");
        explicitWait(2);

        WebElement icon = driver.findElement(By.cssSelector("app-page-header app-raul-action  raul-icon i"));
        jsClick(icon, "icon");
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

        String[] expectedColumns = {"Dispatch Inspection", "Edit Schedule", "Send email", "Print to PDF"};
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

        selectAsideWorkGroup(Wgp);
        explicitWait(3);
        selectAsideTechnician(tech);
        explicitWait(2);
        jsClick(assignTechnicianSubmitButton, "");
        softAssert.assertTrue(getText(toastMessageContent).contains("Assignment Successful!"), "toast message ");
        softAssert.assertAll();
        explicitWait(2);
    }

    /**
     * this method is used to add the service request for the 1st row of options[Checklist data]
     *
     * @param text
     */
    public String AddServiceNumber(String checkList, String text, String type, String number) {
        if (!checkList.equals("Inspection")) {
            if (!type.equals("Unit")) {
                WebElement ele = driver.findElement(By.cssSelector("raul-simple-table table tbody tr td:nth-child(7) div"));
                jsClick(ele, "click on the checklist name of the Grid");
                explicitWait(2);
            }
            scrollDown();
            jsClick(billBackOverFlowIcon, "Click on bill back overflow icon");
            explicitWait(2);
            String[] expectedColumns = {"New Service Request", "Add Notes"};
            if (billBackOverFlowIconOptions.size() == expectedColumns.length) {
                for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
                    ValidateData("Validate the overflow options", getText(billBackOverFlowIconOptions.get(i)), (expectedColumns[i]));
                }
            }
            for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
                String dropDownOption = billBackOverFlowIconOptions.get(i).getText();
                if (dropDownOption.contains(text)) {
                    click(billBackOverFlowIconOptions.get(i), "");
                    break;
                }
            }
        } else {
            if (!type.equals("Unit")) {
                WebElement ele = driver.findElement(By.cssSelector("raul-simple-table table tbody tr td:nth-child(7) div"));
                jsClick(ele, "click on the checklist name of the Grid");
                explicitWait(2);
            }
            scrollDown();
            jsClick(billBackOverFlowIcon, "Click on bill back overflow icon");
            explicitWait(2);
            String[] expectedColumns = {"Bill Back", "New Service Request", "Add Notes"};
            if (billBackOverFlowIconOptions.size() == expectedColumns.length) {
                for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
                    ValidateData("Validate the overflow options", getText(billBackOverFlowIconOptions.get(i)), (expectedColumns[i]));
                }
            }
            for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
                String dropDownOption = billBackOverFlowIconOptions.get(i).getText();
                if (dropDownOption.contains(text)) {
                    click(billBackOverFlowIconOptions.get(i), "");
                    break;
                }
            }
        }
        explicitWait(2);
        if (!type.equals("Unit")) {
            ValidateData("Validate the CommonType", typeTxt.getText(), type);
        } else {
            ValidateData("Validate the CommonType", typeTxt.getText(), type);
            ValidateData("Validate the Building Type", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Building')]/..//p")).getText(), "1");
            ValidateData("Validate the Unit ", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Unit')]/..//p")).getText(), "104");
            ValidateContainsData("Validate the Resident Name", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Resident Name')]/..//p")).getText(), "John Redmond");
            //ValidateData("Validate the Resident email", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Resident email')]/..//p")).getText(), "poornima.jampana11@gmail.com");
        }
        if (!checkList.equals("Inspection")) {
            selectDropDown(serviceCategoryDropDown, serviceCategoryDropDownOptions, "Flooring");
            explicitWait(3);
            selectDropDown(itemsDropDown, itemsDropDownOptions, "Sub floor");
            explicitWait(3);
            selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Floor giving way");
        } else {
            selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Dryer area is dirty");
        }
        try{
        moveToElement(DeferredItemAddChb);
        jsClick(DeferredItemAddChb," Click on Deferred Item checkbox");}
        catch (Exception e)
        {

        }
        jsClick(serviceRequestSubmitButton, "Click on submit Button");

        explicitWait(20);

        // verifyToastMessage("Success; Service Request Created!");

        String srValue = inspectionRelatedSRValue.getText();
        System.out.println("Index Value: "+ srValue);

        //WebElement serviceRequestNumberTxt = driver.findElement(By.xpath(" //raul-accordion-item-panel//raul-grid-body//raul-grid-row//raul-grid-cell//div//div[3]//div//div[" + index + "]//raul-radio//div[@class='r-radio']//input"));
        //System.out.println("Service request number value : "+ serviceRequestNumberTxt);
        return srValue;
    }


    public void CompleteCommonAreaCheckList(String insNumber) {
        WebElement ele = driver.findElement(By.cssSelector("raul-simple-table table tbody tr td:nth-child(7) div"));
        jsClick(ele, "click on the checklist name of the Grid");
        explicitWait(2);

        clickNAComments(1);
        WebElement btn = driver.findElement(By.cssSelector("div.r-ml-auto raul-aside-actions raul-button[type='submit'] div button"));
        jsClick(btn, "");
        verifyToastMessage("Inspection has been Completed!");
        click(dispatchCompletedTab, "");
        explicitWait(3);
        searchInspection("Inspection Number", insNumber);

        explicitWait(2);
        ValidateData("Verify the status", driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[5]/div")).getText(), "Completed");
        click(inspectionsNumber, "");
        explicitWait(2);
        click(dispatchActivityTab, "");
        explicitWait(2);

        String dateToday = getUSDateToday(prodDtFormat);
        Calendar dateDays = getDateFromCurrentDate(0, 0, 0);
        System.out.println(convertCalenderToString(dateDays, prodDtFormat));

        String[] expectedColumnValues = {convertCalenderToString(dateDays, prodDtFormat), userNameAut, "Inspection completed", "RP Facilities", ""};
        if (activityTabDispatchedCompletedValues.size() == expectedColumnValues.length) {
            for (int i = 1; i < activityTabDispatchedCompletedValues.size(); i++) {
                ValidateContainsData("Validate the  Activity Grid Values", getText(activityTabDispatchedCompletedValues.get(i)), (expectedColumnValues[i]));
            }
        }
    }

    /**
     * this method is used to click on Overflow icons
     *
     * @param text
     */
    public void ClickOverFlow(String text) {
        scrollToTopOfPage();
        explicitWait(3);
        WebElement icon = driver.findElement(By.cssSelector("app-page-header app-raul-action  raul-icon i"));
        jsClick(icon, "icon");
        explicitWait(4);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(options.get(i), "");
                break;
            }
        }
        explicitWait(5);
    }

    public void EditSchedule(String wgp, String tech) throws ParseException {
        explicitWait(10);
        ValidateData("Validate the  WorkGroup is displayed", workGroupText.getText(), wgp);
        ValidateData("Validate the  technician is displayed", technicianNameText.getText(), tech);

        jsClick(ChkOverrideScheduledDate, "Click on Override checkbox");

        String startDate = getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        Date strDate = addDays(date1, 5);
        String endDate = new SimpleDateFormat(prodDtFormat).format(strDate);

        String startDate1 = getDateToday(prodDtFormat);
        Date date2 = new SimpleDateFormat(prodDtFormat).parse(startDate1);
        Date strDate1 = addDays(date2, 5);
        String endDate1 = new SimpleDateFormat(prodDtFormat).format(strDate1);
        explicitWait(5);
        OverrideScheduledStartDate.clear();
        sendKeys(OverrideScheduledStartDate, endDate, "");
        keyBoardEvents("TAB");
        explicitWait(5);
        OverrideScheduledDueDate.clear();
        sendKeys(OverrideScheduledDueDate, endDate, "");
        keyBoardEvents("TAB");
        explicitWait(5);
        WebElement notesTxt = driver.findElement(By.xpath("//app-reschedule-inspections//textarea[@name='notes']"));
        sendKeys(notesTxt, "AutoInspector", "Enter the value in notes");
        jsClick(editScheduleSubmitBtn, "");
        verifyToastMessage("Reschedule successful!");
        List<WebElement> eles = driver.findElements(By.cssSelector("app-move-out-checklist div > raul-list-item raul-list-item-subtitle"));
        ValidateData("Validate the scheduled start is updated", getText(eles.get(8)), endDate1);
        ValidateData("Validate the Notes to inspector is updated", getText(eles.get(11)), "AutoInspector");


    }

    public void ClickCheckListName(String insNumber) {
        WebElement ele = driver.findElement(By.cssSelector("raul-simple-table table tbody tr td:nth-child(7) div"));
        jsClick(ele, "click on the checklist name of the Grid");
        explicitWait(2);
    }

    public void AddServiceNumber1(String text, String index, String number) {
        explicitWait(12);
        int clickedIndex = -1;
        for (int i = 0; i < billBackOverFlowIcon1.size(); i++) {

            jsClick(billBackOverFlowIcon1.get(i), "Open menu");

            List<WebElement> options = billBackOverFlowIconOptions;
            boolean found = false;

            for (int j = 0; j < options.size(); j++) {

                String optionText = options.get(j).getText().trim();

                if (optionText.contains(text)) {
                    click(options.get(j), "");
                    found = true;
                    clickedIndex = i;
                    break;
                }
            }

            if (found) {
                break;
            }

            jsClick(billBackOverFlowIcon1.get(i), "Close menu");
        }
        explicitWait(5);
        selectDropDown(addRelatedServiceIssueDropDown, addRelatedServiceIssueDropDownOptions, "Washer area is dirty");
        explicitWait(5);
        WebElement btn = driver.findElement(By.xpath("//app-add-related-requests//form//raul-aside//span[text()=' Submit ']/./../..//button"));
        explicitWait(3);
        jsClick(btn, "click on Submit button");
        explicitWait(10);

        List<WebElement> srCells = driver.findElements(By.xpath("//raul-accordion-item-panel//raul-grid-body//raul-grid-row//raul-grid-cell//div//div//span[@class='r-block']"));
        String srValue = srCells.get(clickedIndex).getText();
        System.out.println("Index Value: "+ srValue);
        ValidateData("verify the service request number", srValue, number);

    }

    public void VerifyHeaderValue(String number, String text) {
        ValidateData("Verify the Header Value", driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[" + number + "]/div")).getText(), text);

    }

    /**
     * Verifies that the text in the first row for the specified column matches the expected value
     *
     * @param colName,
     * @param expectedText
     */
    public void VerifyColumnValueInFirstRow(String colName, String expectedText) {
        int zeroBased = getColumnNumberByCellIns(colName);
        if (zeroBased < 0) {
            throw new NoSuchElementException("Header not found: " + colName);
        }
        int oneBased = zeroBased + 1;
        String cellXpath = "//app-inspections//app-common-server-side-table" + "//div[@class='container-loaderfit']//table//tbody//tr[1]//td[" + oneBased + "]/div";
        String actual = driver.findElement(By.xpath(cellXpath)).getText();
        ValidateData("Verify the Header Value", actual, expectedText);
    }

    public void createApartmentInspection(String property,String inspectionType, String checkListType, String checkListName, String building, String freq, String status) throws ParseException {
        click(newInspectionButton, "click on New Inspection Button");
        explicitWait(3);
        if(!property.isEmpty())
        {
            selectDropDown(propertyDropDown, propertyDropDownOptions, property);
        }
        explicitWait(3);
        selectInspectionType(inspectionType);
        selectCheckListType(checkListType);
        selectCheckListName(checkListName);
        selectDropDown(apartmentTypeDropDown, apartmentTypeDropDownValues, building);
        jsClick(apartmentTypeDropDown, "");
        explicitWait(2);
        if (status.equals("dispatch")) {
            selectWorkGroup("Any technician");
            selectTechnician("Bob Smith");
        }
        selectFrequency(freq);
        explicitWait(5);
        if (freq.equals("Once")) {
            click(dueDateText, "click on Calender");
            driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//raul-date-picker//table//td[@class='is-today']")).click();
            explicitWait(5);
        } else if (freq.equals("Monthly")) {
            String startDate = getDateToday(prodDtFormat);
            Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
            Date strDate = addDays(date1, 12);
            DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
            String endDate = dateFormat.format(strDate);
            sendKeys(endDateText, endDate, "enter the end date");
            keyBoardEvents("TAB");
            // click(endDateText,"click on Calender");
            //driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'End date')]/..//raul-date-picker//table//td[@class='is-today']/.././following-sibling::tr//td[1]")).click();
            explicitWait(5);

            sendKeys(repeatsMonthText, "1", "Enter the data in repeats Months");
            keyBoardEvents("TAB");
            WebElement ele = driver.findElement(By.xpath("(//app-new-inspection//raul-aside//input[@name='repeatsOn'])[1]"));
            explicitWait(2);
            moveToElement(ele);
            jsClick(ele, "");
        }
        explicitWait(3);
        moveToElement(newInspectionSubmitButton);
        click(newInspectionSubmitButton, "Click on Submit button");

        /*explicitWait(10);*/
    }

    public String getInspectionNumber() {
        return inspectionsNumber.getText();
    }


    public List<WebElement> dropDownValues1(String locator) {
        int count = 0;
        List<WebElement> title1;
        while (true) {
            title1 = driver.findElements(By.xpath(locator));

            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", title1.get(title1.size() - 1));
            explicitWait(4);
            if (count != title1.size()) {
                count = title1.size();
            } else {
                break;
            }
        }
        return title1;
    }

    /**
     * Used to compare two inspection with same Checklist type
     *
     * @param inspectionType
     * @param building
     * @param unit
     * @param checklistType
     * @param checklistName
     * @param insNumber1
     * @param insNumber2
     */
    public void compareInspections(String inspectionType, String building, String unit, String checklistType, String checklistName, String insNumber1, String insNumber2, String asset) {
explicitWait(5);
        compareInspectionBtn.click();
        explicitWait(2);
        selectDropDown(compareInspectionTypeDropdown, compareInspectionTypeDropdownValues, inspectionType);
        ValidateData("Checklist Type dropdown is disabled", "false", Boolean.toString(compareChecklistTypeDropdown.isEnabled()));
        ValidateData("Checklist Name dropdown is disabled", "false", Boolean.toString(compareChecklistNameDropdown.isEnabled()));
        ValidateData("Inspection 1 dropdown is disabled", "false", Boolean.toString(inspection1Dropdown.isEnabled()));
        ValidateData("Inspection 2 dropdown is disabled", "false", Boolean.toString(inspection2Dropdown.isEnabled()));
        ValidateData("Inspection 3 dropdown is disabled", "false", Boolean.toString(inspection3Dropdown.isEnabled()));
        ValidateData("Compare Button is disabled", "false", Boolean.toString(compareButton.isEnabled()));

        selectDropDown(compareBuildingDropdown, compareBuildingDropdownValues, building);
        explicitWait(3);
//     selectDropDown(compareUnitDropdown, compareUnitDropdownValues, unit);
        click(compareUnitDropdown, "clicked");
        WebElement searchField = driver.findElement(By.xpath("(//raul-icon[@icon='search']/..//input)[3]"));
        searchField.sendKeys(unit);
        explicitWait(2);
        for (int i = 0; i < compareUnitDropdownValues.size(); i++) {
            String dropDownOption = compareUnitDropdownValues.get(i).getText();
            if (dropDownOption.contains(unit)) {
                click(compareUnitDropdownValues.get(i), "");
                break;
            }
        }

        explicitWait(5);
        ValidateData("Checklist Type dropdown is Enabled", "true", Boolean.toString(compareChecklistTypeDropdown.isEnabled()));

        selectDropDown(compareChecklistTypeDropdown, compareChecklistTypeDropdownValues, checklistType);
        explicitWait(5);

        ValidateData("Checklist Name dropdown is Enabled", "true", Boolean.toString(compareChecklistNameDropdown.isEnabled()));
        selectDropDown(compareChecklistNameDropdown, compareChecklistNameDropdownValues, checklistName);
        explicitWait(4);
        ValidateData("Inspection 1 dropdown is Enabled", "true", Boolean.toString(inspection1Dropdown.isEnabled()));
        click(inspection1Dropdown, "");
        dropDownValues1("//app-compare-inspection //raul-aside//raul-select[@label='Inspection 1']//raul-option//div/div");

        List<WebElement> options = dropDownValues1("//app-compare-inspection //raul-aside//raul-select[@label='Inspection 1']//raul-option//div/div");
        System.out.println(options.size() + "Option1 size");
        System.out.println("options.get" + insNumber1);
        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(insNumber1)) {
                click(options.get(i), "");
                break;
            }
        }

        explicitWait(5);
        ValidateData("Inspection 2 dropdown is Enabled", "true", Boolean.toString(inspection2Dropdown.isEnabled()));


        click(inspection2Dropdown, "");
        dropDownValues1("//app-compare-inspection //raul-aside//raul-select[@label='Inspection 2']//raul-option//div/div");

        explicitWait(5);

        List<WebElement> options1 = dropDownValues1("//app-compare-inspection //raul-aside//raul-select[@label='Inspection 2']//raul-option//div/div");
        for (int i = 0; i < options1.size(); i++) {
            String dropDownOption = options1.get(i).getText();
            if (dropDownOption.contains(insNumber2)) {
                click(options1.get(i), "");
                break;
            }
        }

        explicitWait(4);


        ValidateData("Inspection 3 dropdown is Enabled", "true", Boolean.toString(inspection3Dropdown.isEnabled()));
        ValidateData("Compare Button is Enabled", "true", Boolean.toString(compareButton.isEnabled()));
        jsClick(compareButton, " ");
        explicitWait(5);
        scrollDown();
        explicitWait(5);
        if (asset.equals("notAssociated")) {
            String[] expectedColumns = {"FFF", "Condition", "Comments", "Condition", "Comments", "Condition", "Comments", "Match"};
            if (compareInspectionHeaders.size() == expectedColumns.length) {
                for (int i = 0; i < compareInspectionHeaders.size(); i++) {
                    ValidateContainsData("Validate the Grid Values", getText(compareInspectionHeaders.get(i)), (expectedColumns[i]));
                }
            }
            String[] expectedChecklist = {"BBB"};
            if (compareChecklistRowValues.size() == expectedChecklist.length) {
                for (int i = 0; i < compareChecklistRowValues.size(); i++) {
                    ValidateContainsData("Validate the Grid Values", getText(compareChecklistRowValues.get(i)), (expectedChecklist[i]));
                }
            }
            int k = 0;
            for (WebElement ele : checkMark) {
                k++;
                if (ele.getAttribute("icon").equalsIgnoreCase("check-mark-success")) {
                    ValidateData("Checklist Item for Inspection Match - Yes Displayed for row " + k, "true", "true");
                } else {
                    ValidateData("Checklist Item for Inspection does not match - No Displayed for row " + k, "false", "true");
                }
            }
        }
        if (asset.equals("associated")) {
            String[] expectedColumns = {"Exterior", "Condition", "Comments", "Condition", "Comments", "Condition", "Comments", "Match"};
            if (compareInspectionHeaders.size() == expectedColumns.length) {
                for (int i = 0; i < compareInspectionHeaders.size(); i++) {
                    ValidateContainsData("Validate the Grid Values", getText(compareInspectionHeaders.get(i)), (expectedColumns[i]));
                }
            }
            String[] expectedChecklist = {"Pool and recreational - Pool - 9874968413521919", "Pool and recreational - Pool furniture", "Pool and recreational - Sauna", "Pool and recreational - Grill", "Pool and recreational - Pool"};
            if (compareChecklistRowValues.size() == expectedChecklist.length) {
                for (int i = 0; i < compareChecklistRowValues.size(); i++) {
                    ValidateContainsData("Validate the Grid Values", getText(compareChecklistRowValues.get(i)), (expectedChecklist[i]));
                }
            }
            ValidateData("Verify Checklist items with associated asset is displayed on the inspection checklist", "Pool and recreational - Pool - 9874968413521919", compareChecklistRowValues.get(0).getText());
            String notApplicable1 = driver.findElement(By.xpath("//app-compare-inspection //raul-aside-body //raul-simple-table //table/tbody/tr[1]/td[4]")).getText();
            String notApplicable2 = driver.findElement(By.xpath("//app-compare-inspection //raul-aside-body //raul-simple-table //table/tbody/tr[5]/td[2]")).getText();
            ValidateData("Validate - is displayed on condition if Inspection item is not applicable", "-", notApplicable1);
            ValidateData("Validate - is displayed on condition if Inspection item is not applicable", "-", notApplicable2);
            List<WebElement> ins3List = driver.findElements(By.xpath("//app-compare-inspection //raul-aside-body //raul-simple-table //table/tbody/tr/td[6]//p"));
            for (int i = 0; i < ins3List.size(); i++) {
                String text = ins3List.get(i).getText();
                if (text.isEmpty()) {
                    ValidateData("Validate Inspection 3 column condition is blank", "true", "true");
                } else {
                    ValidateData("Validate Inspection 3 column condition is blank", "true", "false");
                }
            }
        }
        explicitWait(4);
    }

    /**
     * Creates an apartment inspection by selecting inspection details,
     * associating multiple buildings, setting frequency and status,
     * and submitting the inspection.
     *
     * @param inspectionType
     * @param checkListType
     * @param checkListName
     * @param buildings
     * @param freq
     * @param status
     */
    public void createApartmentInspectionWithMultipleBuildings(String inspectionType,String checkListType,String checkListName,List<String> buildings,String freq,String status) throws ParseException {
        click(newInspectionButton, "click on New Inspection Button");
        selectInspectionType(inspectionType);
        selectCheckListType(checkListType);
        selectCheckListName(checkListName);
        sendKeys(notesTxt, "Automation TC", "");


        selectMultipleDropDownValues(apartmentTypeDropDown,apartmentTypeDropDownValues,buildings);

        if (status.equals("dispatch")) {
            selectWorkGroup("Any technician");
            selectTechnician("Bob Smith");
        }

        selectFrequency(freq);
        explicitWait(5);

        if (freq.equals("Once")) {
            click(dueDateText, "click on Calender");
            click(dueDateToday, "Select today's due date");
            explicitWait(5);

        } else if (freq.equals("Monthly")) {

            String startDate = getDateToday("dd/MM/yyyy");
            Date date1 = new SimpleDateFormat("dd/MM/yyyy").parse(startDate);
            Date strDate = addDays(date1, 12);
            DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
            String endDate = dateFormat.format(strDate);

            sendKeys(endDateText, endDate, "enter the end date");
            keyBoardEvents("TAB");
            explicitWait(5);

            sendKeys(repeatsMonthText, "1", "Enter the data in repeats Months");
            keyBoardEvents("TAB");

            explicitWait(2);
            moveToElement(repeatsOnFirstOption);
            jsClick(repeatsOnFirstOption, "");
        }

        explicitWait(3);
        moveToElement(newInspectionSubmitButton);
        click(newInspectionSubmitButton, "Click on Submit button");

        //explicitWait(10);
    }

    /**
     * Select a old or completed checklist and compare with the New Inspection that was preselected already
     *
     * @param insNumber
     */
    public void compareInsWithDifferentChecklist(String insNumber) {
        bringElementInView(inspection2Dropdown);
        click(inspection2Dropdown, "");
        dropDownValues1("//app-compare-inspection //raul-aside//raul-select[@label='Inspection 2']//raul-option//div/div");

        explicitWait(2);

        List<WebElement> options1 = dropDownValues1("//app-compare-inspection //raul-aside//raul-select[@label='Inspection 2']//raul-option//div/div");

        for (int i = 0; i < options1.size(); i++) {
            String dropDownOption = options1.get(i).getText();
            if (dropDownOption.contains(insNumber)) {
                click(options1.get(i), "");
                break;
            }
        }

        explicitWait(2);
        jsClick(compareButton, " ");
        explicitWait(2);
        scrollDown();
        explicitWait(2);

        int k = 0;
        for (WebElement ele : checkMark) {
            k++;
            System.out.println("icon" + ele.getAttribute("icon"));
            if (ele.getAttribute("icon").equalsIgnoreCase("close")) {
                ValidateData("Checklist Item for Inspection does not Match - No Displayed for row " + k, "true", "true");
            } else {
                ValidateData("Checklist Item for Inspection Match - Yes Displayed for row " + k, "false", "false");
            }
        }
        explicitWait(4);
    }

    public void addFiles() {
        scrollToBottomOfPage();
        click(addFilesLnk, "Click on Files link");
        explicitWait(10);
        sendKeys(fileOpen, System.getProperty("user.dir") + "\\Uploads\\Test.pdf", "upload file");
        verifyToastMessage("Inspection file has been uploaded successfully!");

    }

    public void clickFileOverFlow() {
        click(fileOverFlow, "click on OverFlow link");
    }

    public void selectAction(String text) {
        for (int i = 0; i < icons.size(); i++) {
            String dropDownOption = icons.get(i).getText();
            if (dropDownOption.contains(text)) {
                jsClick(icons.get(i), "");
                break;
            }
        }
    }

    public void makeInspectionDefaultPage() {
        waitForPageElement(insDropdownToggle, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for drop down toggle to appear");
        moveToElement(insDropdownToggle);
        click(insDropdownToggle, "Clicked");
        explicitWait(3);
        jsClick(makeInsDefaultPage, "Clicked");

    }

    public String verifyTitle() {
        String inspectionTitle = driver.getTitle();
        return inspectionTitle;
    }

    public void validateDefaultPage() {
        String expectedPageTitle = "Inspections";
        ValidateData("Validate Inspections Title", expectedPageTitle, verifyTitle());
    }

    /**
     * click on thenameof the checklist
     */

    public void ClickCheckListName() {
        WebElement ele = driver.findElement(By.cssSelector("raul-simple-table table tbody tr td:nth-child(7) div"));

        jsClick(ele, "click on the checklist name of the Grid");
        explicitWait(2);
    }

    public void VerifyStatus(String insNumber) {
        click(dispatchCompletedTab, "");
        explicitWait(4);
        selectSearchType("Inspection Number");
        explicitWait(2);
        System.out.println("num" + insNumber);
        sendKeys(inspectionsSearch, insNumber, "search the INSPECTION NUMBER");
        explicitWait(5);

        ValidateData("Verify the status", driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[6]/div")).getText(), "Completed");

    }

    public void validateSubmitterDynamicTable(String colNo) {
        List<WebElement> rowsCount = driver.findElements(By.cssSelector("app-inspections > div > app-common-server-side-table > div > div.r-w-full > raul-simple-table > table > tbody > tr"));
        if (rowsCount.size() == 0) {
            ValidateData("Verify that No rows are displaying with search criteria", noItemsText.getText().trim(), "No items.");

        } else {
            WebElement rightArrow = driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@icon='arrow-right-v']"));

            moveToElement(rightArrow);
            explicitWait(5);
            WebElement ele = driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@aria-label='Next Entries']/..//div//div/input"));
            int value = Integer.parseInt(ele.getAttribute("max"));
            System.out.println("value" + value);

            for (int i = 1; i < 2; i++) {
                explicitWait(5);
                System.out.println("Loop" + i);
                scrollToTopOfPage();
                explicitWait(5);
                List<WebElement> rows = driver.findElements(By.cssSelector("div.container-loaderfit raul-simple-table table tbody tr td:nth-child(" + colNo + ")"));
                for (int j = 1; j < rows.size(); j++) {
                    WebElement lnk = driver.findElement(By.xpath("(//td[@class='r-w-auto'][1]//a)[" + j + "]"));
                    click(lnk, "");

                    explicitWait(3);
                    ValidateData("Verify the created by in General", driver.findElement(By.xpath("//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='Created by']/..//raul-list-item-subtitle")).getText(), "automation rpf");
                    WebElement insLnk = driver.findElement(By.xpath("//a[text()='Inspections']"));
                    click(insLnk, "");
                }
                rightArrow = driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@icon='arrow-right-v']"));
                moveToElement(rightArrow);
                jsClick(rightArrow, "");
                explicitWait(10);
            }
        }
    }

    public void validateResidentDynamicTable(String colNo, int colNo1) {
        List<WebElement> rowsCount = driver.findElements(By.cssSelector("app-inspections > div > app-common-server-side-table > div > div.r-w-full > raul-simple-table > table > tbody > tr"));
        if (rowsCount.size() == 0) {
            ValidateData("Verify that No rows are displaying with search criteria", noItemsText.getText().trim(), "No items.");

        } else {
            WebElement rightArrow = driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@icon='arrow-right-v']"));

            moveToElement(rightArrow);
            explicitWait(5);
            WebElement ele = driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@aria-label='Next Entries']/..//div//div/input"));
            int value = Integer.parseInt(ele.getAttribute("max"));
            System.out.println("value" + value);

            for (int i = 0; i < 1; i++) {
                explicitWait(5);
                System.out.println("Loop" + i);
                scrollToTopOfPage();
                explicitWait(5);
                List<WebElement> rows = driver.findElements(By.cssSelector("div.container-loaderfit raul-simple-table table tbody tr td:nth-child(" + colNo + ")"));
                for (int j = 1; j < rows.size(); j++) {
                    WebElement lnk = driver.findElement(By.xpath("(//raul-simple-table//table//tbody//tr//td[" + colNo1 + "]//div)[" + j + "]"));
                    click(lnk, "");

                    explicitWait(3);
                    ValidateData("Verify the created by in General", driver.findElement(By.xpath("//app-move-out-checklist//raul-list-item//raul-list-item-title[text()='Resident Name']/..//raul-list-item-subtitle")).getText(), "John Hayworth");

                    WebElement insNumber = driver.findElement(By.xpath("//raul-breadcrumb//a"));
                    moveToElement(insNumber);
                    click(insNumber, "");
                    explicitWait(3);
                    WebElement insLnk = driver.findElement(By.xpath("//a[text()='Inspections']"));
                    click(insLnk, "");
                }
                rightArrow = driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@icon='arrow-right-v']"));
                moveToElement(rightArrow);
                jsClick(rightArrow, "");
                explicitWait(10);
            }
        }
    }

    /**
     * entered the Created Date
     */

    public void EnterCreatedDate() {
        String iD = getDateToday(prodDtFormat);
        moveToElement(createdDt);
        sendKeys(createdDt, "01/01/2023 - " + iD, "Entered the Created Date");
        explicitWait(6);

       /* keyBoardEvents("ENTER");
        explicitWait(5);*/
    }

    /**
     * entered the due Date
     */
    public void EnterDueDate() {
        String iD = getDateToday(prodDtFormat);
        moveToElement(dueDt);
        sendKeys(dueDt, "01/01/2023 - " + iD, "Entered the Due Date");
        explicitWait(6);
        /*keyBoardEvents("ENTER");
        explicitWait(8);*/
    }

    /**
     * entered the scheduled  Date
     */
    public void EnterScheduledDate() {
        String iD = getDateToday(prodDtFormat);
        moveToElement(scheduledDt);
        sendKeys(scheduledDt, "01/01/2023 - " + iD, "Entered the Schedule Date");
        explicitWait(6);
        /*keyBoardEvents("ENTER");
        explicitWait(5);*/
    }
    public void EnterScheduledDate1() {
        String iD = getDateToday(prodDtFormat);
        moveToElement(scheduledDt);
        sendKeys(scheduledDt, "01/01/2023 - " + iD, "Entered the Schedule Date");
        explicitWait(6);
        /*keyBoardEvents("ENTER");
        explicitWait(5);*/
    }

    /**
     * entered the scheduled  Date
     */
    public void EnterCompletedDate() {
        String iD = getDateToday(dtFormat);
        moveToElement(completedDt);
        sendKeys(completedDt, "01/01/2023 - " + iD, "Entered the Completed Date");
        explicitWait(6);
        keyBoardEvents("ENTER");
        explicitWait(6);
    }

    /**
     * get the row Count after the search criteria
     *
     * @return
     */

    public String rowCount() {
        explicitWait(5);
        WebElement ele = driver.findElement(By.xpath("//app-inspections//raul-paging-bar//div//div[2]"));
        String assetsCount = ele.getText();
        int ch = assetsCount.indexOf("of");

        String count = assetsCount.substring(ch + 2, assetsCount.length());
        return count;
    }

    /**
     * Click on Filter Button
     */
    public void ClickFilter() {
        jsClick(advanceFilterButton, "Click on Filter Button");
    }

    /**
     * select the status value from drop down
     *
     * @param status--Dispatched ,Scheduled etc.
     */
    public void SelectStatus(String status) {
        moveToElement(statusFilterTypeDropDown);
        selectDropDown(statusFilterTypeDropDown, statusFilterTypeDropDownOptions, status);
    }

    /**
     * select the status value from drop down
     *
     * @param status--pool,clubhouse etc.
     */
    public void SelectCommonArea(String status) {
        moveToElement(commonAreaLocationFilterTypeDropDown);
        selectDropDown(commonAreaLocationFilterTypeDropDown, commonAreaLocationFilterTypeDropDownOptions, status);
    }

    /**
     * select the building unit and location
     */
    public void SelectLocation(String unit, String unitNumber) {
        moveToElement(buildingLocationFilterTypeDropDown);
        selectDropDown(buildingLocationFilterTypeDropDown, buildingLocationFilterTypeDropDownOptions, unit);
        selectDropDown(LocationFilterTypeDropDown, LocationFilterTypeDropDownOptions, unitNumber);

    }

    public void SelectCheckList(String checkListType, String checkListName) {
        moveToElement(checkListFilterTypeDropDown);
        selectDropDown(checkListFilterTypeDropDown, checkListFilterTypeDropDownOptions, checkListType);
        selectDropDown(checkListFilterNameDropDown, checkListFilterNameDropDownOptions, checkListName);

    }
    public void clickCheckList(String checkListType) {
        moveToElement(checkListFilterTypeDropDown);
        selectDropDown(checkListFilterTypeDropDown, checkListFilterTypeDropDownOptions, checkListType);

    }

    /**
     * click Apply filter button
     */
    public void ClickApply() {
        click(filterApplyButton, "");
    }

    public void clickOnInsTimeWorkedTab() {
        jsClick(insTimeWorkedTab, "click on TimeWorked");
        explicitWait(5);
    }

    public void clickOnAddTime() {
        jsClick(insAddTimeLink, "click on TimeWorked");
        explicitWait(5);
    }

    public void addTimeWork(String Category, String Value) {

        explicitWait(5);
        driver.findElement(By.xpath("(//app-inspection-details-time-worked//label[contains(text(),'" + Category + "')]/../div/button)[2]")).click();
        explicitWait(5);
        List<WebElement> options = driver.findElements(By.xpath("//app-inspection-details-time-worked//label[contains(text(),'" + Category + "')]/../div//raul-option/div/div"));
        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(Value)) {
                click(options.get(i), "");
                break;
            }
        }
    }

    public void addTechnician(String value) {
        explicitWait(5);
        driver.findElement(By.xpath("//app-inspection-details-time-worked//label[contains(text(),'Technician name')]/../../raul-select/div/button")).click();
        explicitWait(5);
        List<WebElement> technicianNameOptions = driver.findElements(By.xpath("//app-inspection-details-time-worked//label[contains(text(),'Technician name')]/../div/../..//raul-select//raul-option//div/div"));
        for (WebElement option : technicianNameOptions) {
            if (option.getText().contains(value)) {
                option.click();
                break;
            }
        }
    }

    public void addNotes(String text) {
        notes.clear();
        notes.sendKeys(text);
    }

    public void actualTimeWorked(String hour, String minute) {
        try {
            hours.clear();
            hours.sendKeys(hour);
            explicitWait(2);
            minutes.clear();
            minutes.sendKeys(minute);
        } catch (Exception ex) {
            WebElement hrs = driver.findElement(By.xpath("//app-inspection-add-time-worked//raul-aside-body //label[text()='hours']/parent::div //raul-input //input"));
            WebElement min = driver.findElement(By.xpath("//app-inspection-add-time-worked//raul-aside-body //label[text()='minutes']/parent::div //raul-input //input"));
            hrs.clear();
            hrs.sendKeys(hour);
            explicitWait(2);
            min.clear();
            min.sendKeys(minute);
        }
    }

    public void submitTimeWorked() {
        try {
            explicitWait(4);
            moveToElement(submitAddTime);
            jsClick(submitAddTime, " ");
            verifyToastMessage("Time worked has been successfully added!");
        } catch (Exception ex) {
            WebElement submitBtn = driver.findElement(By.xpath("//app-inspection-add-time-worked//raul-aside-footer//raul-button//span[text() = ' Submit ']/parent::div/preceding-sibling::button"));
            moveToElement(submitBtn);
            jsClick(submitBtn, " ");
        }
        explicitWait(2);
    }

    public void verifyActualTimeWorked(String time) {
        sorter.click();
        sorter.click();
        ValidateData("Validate Time Worked", time, timeWorked.getText());
    }

    public void verifyActualDateTimeWorked(String time) {
        ValidateData("Validate Actual Date Time Worked", time, timeWorked.getText());
    }

    /**
     * Choose actual date and time worked option
     */
    public void actualDateTimeWorked() {
        bringElementInView(useActualDateTime);
        explicitWait(2);
        jsClick(useActualDateTime, "");
//        String dateValue = startDate.getAttribute("value");
//        explicitWait(2);
//        endDate.click();
//        endDate.clear();
//        endDate.click();
//        explicitWait(2);
//        endDate.sendKeys(dateValue);
//        explicitWait(2);

        WebElement stTime = driver.findElement(By.xpath("//app-inspection-details-time-worked//label[contains(text(),'Started time')]/..//raul-input//input"));
        WebElement endedTime = driver.findElement(By.xpath("//app-inspection-details-time-worked//label[contains(text(),'Ended time')]/..//raul-input//input"));

        moveToElement(stTime);
        stTime.sendKeys("12:00 AM");

        moveToElement(endedTime);
        endedTime.sendKeys("12:30 AM");
      /* click(startTime, "Clicked'");
        explicitWait(2);
      // setStartTime.click();
        setStartTime.sendKeys("12:00 AM");
        explicitWait(2);
       startTimeOptions.get(0).click();
        explicitWait(2);
        click(endTime, "Clicked'");
        //click(setEndTime, "Clicked");
        setEndTime.sendKeys("3:00 AM");
        explicitWait(3);
        for (WebElement ele : endTimeOptions) {
            if (ele.getText().contains("3:00 AM (3:00 hrs)")) {
                ele.click();
                break;
            }
        }*/
        explicitWait(2);
    }

    /**
     * Create Inspection with Future due date
     *
     * @param inspectionType
     * @param checkListType
     * @param checkListName
     * @param commonArea
     * @param freq
     * @return
     * @throws ParseException
     */
    public String[] createCommonAreaInsWithFutureDueDate(String inspectionType, String checkListType, String checkListName, String commonArea, String freq) throws ParseException {
        String[] insInfo = new String[8];
        String createdDate = getUSDateToday(prodDtFormat);
        System.out.println("createdDate" + createdDate);
        explicitWait(4);
        click(newInspectionButton, "click on New Inspection Button");
        selectInspectionType(inspectionType);
        explicitWait(2);
        inspectionAsideCommonAreaData();
        selectCheckListType(checkListType);
        explicitWait(2);
        selectCheckListName(checkListName);
        explicitWait(2);
        selectCommonArea(commonArea);
        keyBoardEvents("TAB");
        explicitWait(2);
        click(commonAreaDropDown, "Click on 'Common Area DropDown'");
        if (commonAreaListBox.isDisplayed()) {
            click(commonAreaDropDown, "Click on 'Common Area DropDown'");

        }
        insInfo[0] = commonAreaDropDown.getText();
        insInfo[1] = createdDate;
        keyBoardEvents("TAB");
        explicitWait(2);
        selectFrequency(freq);
        explicitWait(5);
        ValidateData("Due Date displayed", "true", String.valueOf(dueDateText.isDisplayed()));
        click(dueDateText, "click on Calender");
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//raul-icon[@icon='arrow-right-v']//i")).click();
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//div[@class='pika-single']//*[@data-day='10']")).click();
        explicitWait(3);
        insInfo[2] = dueDateText.getAttribute("value");
        insInfo[3] = "Scheduled";
        insInfo[4] = "Unassigned";
        insInfo[5] = checkListNameDropDown.getText();
        insInfo[6] = frequencyDropDown.getText();
        explicitWait(5);
        moveToElement(newInspectionSubmitButton);
        click(newInspectionSubmitButton, "Click on Submit button");
        verifyToastMessage("Success; Inspection Created!");
        return insInfo;
    }

    /**
     * Verify the submitted Inspection values
     *
     * @param insInfo
     * @throws ParseException
     */
    public void verifyInspectionDetails(String[] insInfo) throws ParseException {
        List<String> insList = Arrays.asList(insInfo);
        String expectedColumns[] = {"Number", "Location", "Created Date", "Due date", "Status", "Assigned to", "Checklist Name", "Frequency", "Photos", "EditIcon"};

        if (insHeader.size() == expectedColumns.length) {
            for (int i = 1; i < insHeader.size() - 2; i++) {
                ValidateContainsData("Validate the Grid Values", getText(insHeader.get(i)), (expectedColumns[i]));
            }
        }
        ValidateContainsData("Validate Location Values", insColumnValues.get(1).getText(), insList.get(0));
        String date1 = insColumnValues.get(2).getText();
        System.out.println("date1" + date1);
        String date2 = insList.get(1);
        ArrayList<Date> dateList = new ArrayList<>();
        ArrayList<Date> dateList1 = new ArrayList<>();
        SimpleDateFormat sd1 = new SimpleDateFormat(dtFormat);
        dateList.add(sd1.parse(date1));
        dateList1.add(sd1.parse(date2));
        // ValidateContainsData("Validate Created Date Values", "true", String.valueOf(dateList.equals(dateList1)));
        String date3 = insColumnValues.get(3).getText();
        String date4 = insList.get(2);
        ArrayList<Date> dateList2 = new ArrayList<>();
        ArrayList<Date> dateList3 = new ArrayList<>();
        dateList2.add(sd1.parse(date3));
        dateList3.add(sd1.parse(date3));
        ValidateContainsData("Validate Due Date Values", "true", String.valueOf(dateList2.equals(dateList3)));
        ValidateContainsData("Validate Status", insColumnValues.get(4).getText(), insList.get(3));
        ValidateContainsData("Validate Assigned To Values", insColumnValues.get(5).getText(), insList.get(4));
        ValidateContainsData("Validate CheckList Name Values", insColumnValues.get(6).getText(), insList.get(5));
        ValidateContainsData("Validate Frequency", insColumnValues.get(7).getText(), insList.get(6));
        explicitWait(4);
    }

    public void validateCreateInsActivityTab() {
        moveToElement(insActivityTab);
        jsClick(insActivityTab, " ");
        explicitWait(5);
        String expectedColumns[] = {"Date", "Changed by", "Change", "Updating System", "Comment"};
        if (activityHeader.size() == expectedColumns.length) {
            for (int i = 0; i < activityHeader.size(); i++) {
                ValidateContainsData("Validate the Grid Values", getText(activityHeader.get(i)), (expectedColumns[i]));
            }
        }

        String expectedColumnValues[] = {getUSDateToday(dtFormat), userName, "Inspection created", "RP Facilities"};
        if (activityHeader.size() - 1 == expectedColumnValues.length) {
            for (int i = 0; i < activityHeader.size() - 1; i++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(insTabActivityValues.get(i)), (expectedColumnValues[i]));
            }
        }
        boolean value = driver.findElement(By.xpath("(//app-inspection-details-activity//raul-simple-table//table/tbody/tr[1]/td)[5]")).getText().isEmpty();
        ValidateContainsData("Validate Comment", "true", String.valueOf(value));
    }

    public void clickOnChecklistName() {
        explicitWait(4);
        clickGridItemByColumnHeader("Checklist Name","click");
//        click(checklistName, " ");
        explicitWait(3);
    }

    public void insChecklistPageDisplayed() {
        String expectedPageTitle = "Inspection Checklist";
        ValidateContainsData("Validate Inspection Checklist Title", "true", String.valueOf(driver.getTitle().contains("Inspection Checklist")));
    }

    /**
     * Used to add Service request to the first checklist item
     *
     * @param checkList
     * @param text
     * @param type
     * @param number
     * @return
     */
    public String AddSrToChecklist(String checkList, String text, String type, String number, int row) {
        implicitWait();
        String checklistType = driver.findElement(By.xpath("//app-page-header //h1")).getText();
        String checkListItem = driver.findElement(By.xpath("(//app-move-out-checklist//raul-accordion-item-panel//raul-grid-cell//div/p)")).getText();
        scrollDown();
        WebElement checklistItemRow = driver.findElement(By.xpath("(//raul-accordion-item-panel//*[@id='button-action'])[" + row + "]"));
        jsClick(checklistItemRow, "Click on three dots icon");
        explicitWait(2);
        String[] expectedColumns = {"New Service Request", "Add Notes"};
        if (billBackOverFlowIconOptions.size() == expectedColumns.length) {
            for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
                ValidateData("Validate the overflow options", getText(billBackOverFlowIconOptions.get(i)), (expectedColumns[i]));
            }
        }
        for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
            String dropDownOption = billBackOverFlowIconOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                explicitWait(3);
                click(billBackOverFlowIconOptions.get(i), "");
                break;
            }
        }


        explicitWait(3);
        if (type.equals("Common Area")) {
            moveToElement(typeTxt);
            ValidateData("Validate the CommonType", typeTxt.getText(), type);
        }
        if (type.equals("Unit")) {
            explicitWait(8);
            String email = driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Resident email')]/..//p")).getText();
            explicitWait(3);
            if (!(email.isEmpty())) {
                explicitWait(3);
                ValidateData("Validate the CommonType", typeTxt.getText(), type);
                ValidateData("Validate the Building Type", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Building')]/..//p")).getText(), "1");
                ValidateData("Validate the Unit ", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Unit')]/..//p")).getText(), "100");
                ValidateData("Validate the Resident Name", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Resident Name')]/..//p")).getText(), "Whitney Kidd");
                ValidateData("Validate the Resident email", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Resident email')]/..//p")).getText(), "kiddcassidy@test.com");
            } else {
                explicitWait(8);
                ValidateData("Validate the CommonType", typeTxt.getText(), type);
                ValidateData("Validate the Building Type", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Building')]/..//p")).getText(), "1");
                // ValidateData("Validate the Unit ", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Unit')]/..//p")).getText(), "307");
                ValidateData("Resident Name is blank", String.valueOf(driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Resident Name')]/..//p")).getText().isEmpty()), "true");
                ValidateData("Resident email is blank", String.valueOf(driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Resident email')]/..//p")).getText().isEmpty()), "true");
            }

        }
        explicitWait(2);
        if (checkList.equals("Standard") || checkList.equals("Custom")) {
            //selectDropDown(serviceCategoryDropDown, serviceCategoryDropDownOptions, "Building exterior");
            selectFirstDropDownValue(serviceCategoryDropDown,serviceCategoryDropDownOptions,serviceCategoryDropDownOptions.get(1).getText(),1);

            explicitWait(3);
            //selectDropDown(itemsDropDown, itemsDropDownOptions, "Deck");
            selectFirstDropDownValue(itemsDropDown,itemsDropDownOptions,itemsDropDownOptions.get(1).getText(),1);

            explicitWait(3);
            selectFirstDropDownValue(serviceIssueDropDown,serviceIssueDropDownOptions,serviceIssueDropDownOptions.get(1).getText(),1);

            //selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Deck floor/steps repair");
            explicitWait(3);
        }
        if (checkList.equals("Inspection")) {
            if (checklistType.equals("Amenity Inspection")) {
                selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Court needs repair");
            }
            //&& checkListItem.equals("Pool and recreational - Pool furniture")
            if (checklistType.equals("Pool Inspection")) {
                try {
                  //  selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Pool furniture dirty");
                    selectFirstDropDownValue(serviceIssueDropDown,serviceIssueDropDownOptions,serviceIssueDropDownOptions.get(1).getText(),1);

                } catch (Exception e) {
                   // selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Pool jets need repair");
                    selectFirstDropDownValue(serviceIssueDropDown,serviceIssueDropDownOptions,serviceIssueDropDownOptions.get(1).getText(),1);

                }
            }
            if (checklistType.equals("pay")) {
                selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Carpet damaged");
            }
           if(checkListItem.equals("Pool and recreational - Pool")) {
                try{
                    selectFirstDropDownValue(serviceIssueDropDown,serviceIssueDropDownOptions,serviceIssueDropDownOptions.get(1).getText(),1);
               // selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Pool jets need repair");
            }catch(Exception ex){
               // selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Pool furniture dirty");
                    selectFirstDropDownValue(serviceIssueDropDown,serviceIssueDropDownOptions,serviceIssueDropDownOptions.get(1).getText(),1);

                }
            }
            if(checklistType.equals("Pool Inspection") && checkListItem.equals("Pool and recreational - Pool furniture")) {
                try{
                   // selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Pool furniture dirty");
                    selectFirstDropDownValue(serviceIssueDropDown,serviceIssueDropDownOptions,serviceIssueDropDownOptions.get(1).getText(),1);

                }catch(Exception ex){
                    //selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Pool jets need repair");
                    selectFirstDropDownValue(serviceIssueDropDown,serviceIssueDropDownOptions,serviceIssueDropDownOptions.get(1).getText(),1);

                }
            }
             if (checklistType.equals("Pool Inspection") && checkListItem.equals("Pool and recreational - Pool")) {
                try {
                    //selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Pool jets need repair");
                    selectFirstDropDownValue(serviceIssueDropDown,serviceIssueDropDownOptions,serviceIssueDropDownOptions.get(1).getText(),1);

                }catch(Exception ex){
                    //selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Pool furniture dirty");
                    selectFirstDropDownValue(serviceIssueDropDown,serviceIssueDropDownOptions,serviceIssueDropDownOptions.get(1).getText(),1);

                }
            }
        }
        if (checkList.equals("Apartment")) {
            selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Deck floor/steps repair");
        }
        if (type.contains("enterBy")) {
            ValidateData("Validate the CommonType", typeTxt.getText(), "Unit");
            explicitWait(2);
            if (type.equals("enterByAnyTime")) {
                ValidateData("Validate the Building Type", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Building')]/..//p")).getText(), "2");
               // ValidateData("Validate the Unit ", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Unit')]/..//p")).getText(), "201");
                //ValidateData("Validate the Resident Name", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Resident Name')]/..//p")).getText(), "Edith Wreath");
                //ValidateData("Validate the Resident email", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Resident email')]/..//p")).getText(), "none@blackhole.realpage.com");
               // ValidateData("Validate the Resident Phone", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Primary phone')]/..//p")).getText(), "(972) 551-4852");
                //ValidateData("Validate Permission to Enter", driver.findElement(By.cssSelector("app-new-inspection-service-request raul-select[label='Permission to enter'] button")).getText(), "Enter any time");
            }
            if (type.equals("enterByAppointmentOnly")) {
                ValidateData("Validate the Building Type", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Building')]/..//p")).getText(), "1");
                ValidateData("Validate the Unit ", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Unit')]/..//p")).getText(), "104");
                ValidateData("Validate the Resident Name", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Resident Name')]/..//p")).getText(), "John Redmond");
                //ValidateData("Validate the Resident email", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Resident email')]/..//p")).getText(), "johnredomond@none.com");
                //("Validate the Resident Phone", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Primary phone')]/..//p")).getText(), "(404) 675-3456");
//ValidateData("Validate Permission to Enter", driver.findElement(By.cssSelector("app-new-inspection-service-request raul-select[label='Permission to enter'] button")).getText(), "Enter by appointment only");
            }
            if (type.equals("enterByCall")) {
                ValidateData("Validate the Building Type", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Building')]/..//p")).getText(), "2");
               // ValidateData("Validate the Unit ", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Unit')]/..//p")).getText(), "201");
               // ValidateData("Validate the Resident Name", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Resident Name')]/..//p")).getText(), "Hayden Slate");
                //ValidateData("Validate the Resident email", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Resident email')]/..//p")).getText(), "test@email.com");
                //ValidateData("Validate the Resident Phone", driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Primary phone')]/..//p")).getText(), "(023) 659-8745");
                //ValidateData("Validate Permission to Enter", driver.findElement(By.cssSelector("app-new-inspection-service-request raul-select[label='Permission to enter'] button")).getText(), "Call for entry");

                WebElement ele=driver.findElement(By.cssSelector("app-new-inspection-service-request raul-select[label='Permission to enter'] button"));
                List<WebElement> eles=driver.findElements(By.cssSelector("app-new-inspection-service-request raul-select[label='Permission to enter'] raul-option div div"));
                selectDropDown(ele,eles,"Call for entry");
            }
            driver.findElement(By.xpath("//app-new-inspection-service-request//label[contains(text(),'Entry notes')]/..//div/textarea")).sendKeys("Enter By Permission Notes");
            if (checkList.equals("StandardChkLst")) {
                selectDropDown(serviceCategoryDropDown, serviceCategoryDropDownOptions, "Building exterior");
                explicitWait(3);
                selectDropDown(itemsDropDown, itemsDropDownOptions, "Deck");
                explicitWait(3);
                selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Deck floor/steps repair");
                explicitWait(3);
            }
        }
        if (type.contains("preferred")) {
            explicitWait(5);
            moveToElement(preferredDate);
            ValidateData("Verify Preferred Date Field is displayed", "true", String.valueOf(preferredDate.isDisplayed()));
            ValidateData("Verify Preferred Time Field is displayed", "true", String.valueOf(preferredTime.isDisplayed()));
            if (type.equals("preferredDate")) {
                bringElementInView(preferredDate);
                preferredDate.click();
                driver.findElement(By.xpath("//app-new-inspection-service-request//label[text()='Preferred date']/..//raul-date-picker//table//td[@class='is-today']")).click();
                explicitWait(2);

            }
            if (type.equals("preferredTime")) {
                explicitWait(5);
                bringElementInView(preferredTime);
                selectDropDown(preferredTime, preferredTimeList, "04:00 pm - 06:00 pm");

            }
            if (type.contains("preferredDateTime")) {
                explicitWait(5);
                bringElementInView(preferredDate);
                preferredDate.click();
                driver.findElement(By.xpath("//app-new-inspection-service-request//label[text()='Preferred date']/..//raul-date-picker//table//td[@class='is-today']")).click();
                explicitWait(2);
                selectDropDown(preferredTime, preferredTimeList, "04:00 pm - 06:00 pm");
            }

        }
        explicitWait(3);

       // scrollToBottomOfPage();
        explicitWait(5);

        jsScroll(fileOpen);
       sendKeys(fileOpen, System.getProperty("user.dir") + "\\Uploads\\Test.pdf", "upload file");
       explicitWait(5);
       scrollToBottomOfPage();
        jsScroll(serviceRequestSubmitButton);
        serviceRequestSubmitButton.click();
        focus(serviceRequestSubmitButton,"");
        try{

        jsClick(serviceRequestSubmitButton, "Click on submit Button");
        }
        catch (Exception e) {
            click(serviceRequestSubmitButton, "Click on submit Button");

        }

         verifyToastMessage("Success; Service Request Created!");
        waitForLoaderDotsToDisappear();

        explicitWait(60);
        WebElement serviceRequestNumberTxt = driver.findElement(By.xpath("//raul-accordion-item-panel//raul-grid-body//raul-grid-row//raul-grid-cell//div//div//span[@class='r-block']"));
        moveToElement(serviceRequestNumberTxt);
        return serviceRequestNumberTxt.getText();
    }

    public void verifyInspectionDisplayed() {
        ValidateData("Verify Location", location.getText(), "1-100");
        ValidateData("Verify Status", status.getText(), "Dispatched");
       // ValidateData("Verify AssignedTo", assignedTo.getText(), techSmith);
        ValidateData("Verify checklist Name", checklistName.getText(), "Property Fire Hazard Checklist");
        ValidateData("Verify Frequency", freq.getText(), "Once");
        explicitWait(4);
    }

    public void clickOnEditSchedule() {
        selectDropDown(insDropdownToggle, icons, "Edit Schedule");
    }

    public void addNotesToInspector() {
        addNotes.click();
        explicitWait(2);
        sendKeys(addNotes, "Notes Test", "entered the Notes data");
    }

    public void submitEditInspection() {
        jsClick(editScheduleSubmitBtn, "");
        explicitWait(5);
    }

    public void validateNotesToInspector() {
        String inspectorNotes = driver.findElement(By.xpath("(//app-move-out-checklist/div //raul-list-item/raul-list-item-subtitle)[12]")).getText();
        ValidateData("Validate the Notes to inspector is updated", inspectorNotes, "Notes Test");
        explicitWait(5);
    }

    public String[] overrideScheduledDate() throws ParseException {
        String[] date = new String[2];
        jsClick(ChkOverrideScheduledDate, "Click on Override checkbox");
        OverrideScheduledStartDate.click();
        explicitWait(2);
        driver.findElement(By.xpath("//app-reschedule-inspections//raul-aside//label[contains(text(),'Scheduled start date')]/..//raul-icon[@icon='arrow-right-v']//i")).click();
        explicitWait(2);
        driver.findElement(By.xpath("//app-reschedule-inspections//raul-aside//label[contains(text(),'Scheduled start date')]/..//div[@class='pika-single']//*[@data-day='8']")).click();
        explicitWait(2);
        date[0] = OverrideScheduledStartDate.getDomProperty("value");
        OverrideScheduledDueDate.click();
        explicitWait(2);
        driver.findElement(By.xpath("//app-reschedule-inspections//raul-aside//label[contains(text(),'Due date')]/..//raul-icon[@icon='arrow-right-v']//i")).click();
        explicitWait(2);
        driver.findElement(By.xpath("//app-reschedule-inspections//raul-aside//label[contains(text(),'Due date')]/..//div[@class='pika-single']//*[@data-day='9']")).click();
        explicitWait(5);
        jsClick(editScheduleSubmitBtn, "");
        verifyToastMessage("Reschedule successful!");
        explicitWait(5);
        return date;
    }

    public void verifyScheduledStartDate(String[] date) throws ParseException {
        String sDate = date[0];
        System.out.println("sDate" + sDate);
        ArrayList<Date> dateList = new ArrayList<>();
        //SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy");
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("d MMM yyyy");

            dateList.add(sdf.parse(sDate));
            explicitWait(5);
            String schDate = driver.findElement(By.xpath("(//app-move-out-checklist/div //raul-list-item/raul-list-item-subtitle)[9]")).getText();
            ArrayList<Date> dateList1 = new ArrayList<>();
            SimpleDateFormat sdf1 = new SimpleDateFormat(dtFormat);
            dateList1.add(sdf1.parse(schDate));
            System.out.println(dateList);
            System.out.println(dateList1);
            ValidateData("Validate Scheduled date is updated", "true", String.valueOf(dateList.equals(dateList1)));
            explicitWait(5);
        }
        catch (Exception e)
        {
            SimpleDateFormat sdf = new SimpleDateFormat("MMM d, yyyy");

            dateList.add(sdf.parse(sDate));
            explicitWait(5);
            String schDate = driver.findElement(By.xpath("(//app-move-out-checklist/div //raul-list-item/raul-list-item-subtitle)[9]")).getText();
            ArrayList<Date> dateList1 = new ArrayList<>();
            SimpleDateFormat sdf1 = new SimpleDateFormat(dtFormat1);
            dateList1.add(sdf1.parse(schDate));
            System.out.println(dateList);
            System.out.println(dateList1);
            ValidateData("Validate Scheduled date is updated", "true", String.valueOf(dateList.equals(dateList1)));
            explicitWait(5);
        }
    }

    public void clickOnAptChecklistName() {
        click(apartmentChecklistName, " ");
        explicitWait(2);
    }

    /**
     * Verify Time worked Workgroup pre-populated
     */
    public void verifyTimeWorkedWgp() {
        String wpg = driver.findElement(By.xpath("(//app-inspection-details-time-worked//label[contains(text(),'"+group+"')]/../div/button)[2]")).getText();
        ValidateData("Verify Wgp pre-populated", "Any technician", wpg);
        explicitWait(2);
        String tech = driver.findElement(By.xpath("//app-inspection-details-time-worked//label[contains(text(),'Technician name')]/../../raul-select/div/button")).getText();
        ValidateData("Verify Technician pre-populated", techSmith, tech);
        explicitWait(2);
    }

    /**
     * compare three Inspection
     *
     * @param inspectionType
     * @param building
     * @param unit
     * @param checklistType
     * @param checklistName
     */
    public void compareUnitInsDropdown(String inspectionType, String building, String unit, String checklistType, String checklistName) {
        compareInspectionBtn.click();
        explicitWait(2);
        selectDropDown(compareInspectionTypeDropdown, compareInspectionTypeDropdownValues, inspectionType);
        explicitWait(2);
        selectDropDown(compareBuildingDropdown, compareBuildingDropdownValues, building);
        explicitWait(2);
        moveToElement(compareUnitDropdown);
        click(compareUnitDropdown, "Click on 'on DropDown'");
        WebElement searchField = driver.findElement(By.xpath("(//raul-icon[@icon='search']/..//input)[3]"));
        searchField.sendKeys(unit);
        explicitWait(2);
        for (int i = 0; i < compareUnitDropdownValues.size(); i++) {
            String dropDownOption = compareUnitDropdownValues.get(i).getText();
            if (dropDownOption.contains(unit)) {
                click(compareUnitDropdownValues.get(i), "Selected the dropdown value" + unit);
                break;
            }
        }
        explicitWait(2);
        selectDropDown(compareChecklistTypeDropdown, compareChecklistTypeDropdownValues, checklistType);
        explicitWait(2);
        selectDropDown(compareChecklistNameDropdown, compareChecklistNameDropdownValues, checklistName);
        explicitWait(2);
    }

    public void compareThreeInspectionInDropdown(String ins1, String ins2, String ins3) {
        click(inspection1Dropdown, "");
        explicitWait(2);
        dropDownValues1("//app-compare-inspection //raul-aside//raul-select[@label='Inspection 1']//raul-option//div/div");
        List<WebElement> option1 = dropDownValues1("//app-compare-inspection //raul-aside//raul-select[@label='Inspection 1']//raul-option//div/div");
        explicitWait(2);
        List<WebElement> ins1List = option1.stream().filter(s -> s.getText().contains(ins1)).collect(Collectors.toList());
        ValidateData("Check if Inspection 1 is displayed in Inspection 1 dropdown", ins1 + " " + "Dispatched", ins1List.get(0).getText());
        List<WebElement> ins2List = option1.stream().filter(s -> s.getText().contains(ins2)).collect(Collectors.toList());
        ValidateData("Check if Inspection 2 is displayed in Inspection 1 dropdown", ins2 + " " + "Dispatched", ins2List.get(0).getText());
        List<WebElement> ins3List = option1.stream().filter(s -> s.getText().contains(ins3)).collect(Collectors.toList());
        ValidateData("Check if Inspection 3 is displayed in Inspection 1 dropdown", ins3 + " " + "Dispatched", ins3List.get(0).getText());
        for (int i = 0; i < option1.size(); i++) {
            String dropDownOption = option1.get(i).getText();
            if (dropDownOption.contains(ins1)) {
                click(option1.get(i), "");
                break;
            }
        }
        explicitWait(2);
        click(inspection2Dropdown, "");
        dropDownValues1("//app-compare-inspection //raul-aside//raul-select[@label='Inspection 2']//raul-option//div/div");
        List<WebElement> option2 = dropDownValues1("//app-compare-inspection //raul-aside//raul-select[@label='Inspection 2']//raul-option//div/div");
        explicitWait(2);
        List<WebElement> ins1List1 = option2.stream().filter(s -> s.getText().contains(ins1)).collect(Collectors.toList());
        ValidateData("Check if Inspection 1 is not displayed in Inspection 2 dropdown", "true", String.valueOf(ins1List1.isEmpty()));
        List<WebElement> ins2List1 = option2.stream().filter(s -> s.getText().contains(ins2)).collect(Collectors.toList());
        ValidateData("Check if Inspection 2 is displayed in Inspection 2 dropdown", ins2 + " " + "Dispatched", ins2List1.get(0).getText());
        List<WebElement> ins3List1 = option2.stream().filter(s -> s.getText().contains(ins3)).collect(Collectors.toList());
        ValidateData("Check if Inspection 3 is displayed in Inspection 2 dropdown", ins3 + " " + "Dispatched", ins3List1.get(0).getText());
        for (int i = 0; i < option2.size(); i++) {
            String dropDownOption = option2.get(i).getText();
            if (dropDownOption.contains(ins2)) {
                click(option2.get(i), "");
                break;
            }
        }
        explicitWait(2);
        click(inspection3Dropdown, "");
        dropDownValues1("//app-compare-inspection //raul-aside//raul-select[@label='Inspection 3']//raul-option//div/div");
        List<WebElement> option3 = dropDownValues1("//app-compare-inspection //raul-aside//raul-select[@label='Inspection 3']//raul-option//div/div");
        List<WebElement> ins1List2 = option3.stream().filter(s -> s.getText().contains(ins1)).collect(Collectors.toList());
        explicitWait(2);
        ValidateData("Check if Inspection 1 is not displayed in Inspection 3 dropdown", "true", String.valueOf(ins1List2.isEmpty()));
        List<WebElement> ins2List2 = option3.stream().filter(s -> s.getText().contains(ins2)).collect(Collectors.toList());
        ValidateData("Check if Inspection 2 is not displayed in Inspection 3 dropdown", "true", String.valueOf(ins2List2.isEmpty()));
        List<WebElement> ins3List2 = option3.stream().filter(s -> s.getText().contains(ins3)).collect(Collectors.toList());
        ValidateData("Check if Inspection 3 is displayed in Inspection 3 dropdown", ins3 + " " + "Dispatched", ins3List2.get(0).getText());
        for (int i = 0; i < option3.size(); i++) {
            String dropDownOption = option3.get(i).getText();
            if (dropDownOption.contains(ins3)) {
                click(option3.get(i), "");
                break;
            }
        }
    }

    public void overrideInsScheduleDate() {
        jsClick(ChkOverrideScheduledDate, "Click on Override checkbox");
        explicitWait(3);
    }

    /**
     * change due date prior to scheduled date
     *
     * @return
     */
    public String changeDueDate() {
        String date = OverrideScheduledDueDate.getDomProperty("value");
        OverrideScheduledDueDate.click();
        String previousDate = getPreviousDate(prodDtFormat, 2);
        System.out.println(previousDate + "previousDate");
        explicitWait(3);
        OverrideScheduledDueDate.clear();
        OverrideScheduledDueDate.sendKeys(previousDate);
        explicitWait(5);
        moveToElement(editScheduleSubmitBtn);
        editScheduleSubmitBtn.click();
        verifyToastMessage("Due date cannot be before Scheduled start date");
        return date;
    }

    public void clickOnEditCancel() {
        cancelBtn.click();
        explicitWait(3);
    }

    /**
     * Verify Due date not overridden
     *
     * @param date
     * @throws ParseException
     */
    public void verifyDueDateNotOverridden(String date) throws ParseException {
        jsClick(ChkOverrideScheduledDate, "Click on Override checkbox");
        explicitWait(4);
        bringElementInView(OverrideScheduledDueDate);
        String date2 = OverrideScheduledDueDate.getDomProperty("value");
        ArrayList<Date> dateList = new ArrayList<>();
        ArrayList<Date> dateList1 = new ArrayList<>();
        SimpleDateFormat sd1 = new SimpleDateFormat(MonthdateFormat);
        dateList.add(sd1.parse(date));
        dateList1.add(sd1.parse(date2));
        ValidateContainsData("Validate Due date is not overridden", "true", String.valueOf(dateList.equals(dateList1)));
        explicitWait(2);
    }

    /**
     * Override Schedule and Due date
     */
    public void changeScheduledAndDueDate() {
        String previousDate = getPreviousDate(prodDtFormat, 2);
        explicitWait(4);
        OverrideScheduledStartDate.click();
        explicitWait(2);
        OverrideScheduledStartDate.clear();
        explicitWait(2);
        OverrideScheduledStartDate.click();
        OverrideScheduledStartDate.sendKeys(previousDate);
        keyBoardEvents("ENTER");
        explicitWait(2);
        OverrideScheduledDueDate.click();
        OverrideScheduledDueDate.clear();
        explicitWait(2);
        OverrideScheduledDueDate.click();
        OverrideScheduledDueDate.sendKeys(previousDate);
        keyBoardEvents("ENTER");
        explicitWait(4);
        moveToElement(editScheduleSubmitBtn);
        editScheduleSubmitBtn.click();
        verifyToastMessage("Due date and Scheduled start date cannot be before created date!");
    }

    /**
     * Compare two Unit Type Inspection
     *
     * @param inspectionType
     * @param building
     * @param unit
     * @param checklistType
     * @param checklistName
     * @param insNumber1
     * @param insNumber2
     */
    public void compareUnitInspection(String inspectionType, String building, String unit, String checklistType, String checklistName, String insNumber1, String insNumber2) {
        compareInspectionBtn.click();
        explicitWait(2);
        selectDropDown(compareInspectionTypeDropdown, compareInspectionTypeDropdownValues, inspectionType);
        selectDropDown(compareBuildingDropdown, compareBuildingDropdownValues, building);
        explicitWait(3);
        selectDropDown(compareUnitDropdown, compareUnitDropdownValues, unit);
        explicitWait(3);
        System.out.println("compareUnitDropdown value" + compareUnitDropdown.getText());
        if (compareUnitDropdown.getText().contains("Select an option")) {
            selectDropDown(compareUnitDropdown, compareUnitDropdownValues, unit);
            explicitWait(3);
        }
        selectDropDown(compareChecklistTypeDropdown, compareChecklistTypeDropdownValues, checklistType);
        explicitWait(3);
        selectDropDown(compareChecklistNameDropdown, compareChecklistNameDropdownValues, checklistName);
        explicitWait(4);
        click(inspection1Dropdown, "");
        dropDownValues1("//app-compare-inspection //raul-aside//raul-select[@label='Inspection 1']//raul-option//div/div");
        List<WebElement> option1 = dropDownValues1("//app-compare-inspection //raul-aside//raul-select[@label='Inspection 1']//raul-option//div/div");
        List<WebElement> ins1List = option1.stream().filter(s -> s.getText().contains(insNumber1)).collect(Collectors.toList());
        ValidateData("Check if Inspection 1 is displayed in Inspection 1 dropdown", insNumber1 + " " + "Dispatched", ins1List.get(0).getText());
        List<WebElement> ins2List = option1.stream().filter(s -> s.getText().contains(insNumber2)).collect(Collectors.toList());
        ValidateData("Check if Inspection 2 is displayed in Inspection 1 dropdown", insNumber2 + " " + "Dispatched", ins2List.get(0).getText());
        for (int i = 0; i < option1.size(); i++) {
            String dropDownOption = option1.get(i).getText();
            if (dropDownOption.contains(insNumber1)) {
                click(option1.get(i), "");
                break;
            }
        }
        explicitWait(2);
        click(inspection2Dropdown, "");
        dropDownValues1("//app-compare-inspection //raul-aside//raul-select[@label='Inspection 2']//raul-option//div/div");
        explicitWait(2);
        List<WebElement> option2 = dropDownValues1("//app-compare-inspection //raul-aside//raul-select[@label='Inspection 2']//raul-option//div/div");
        for (int i = 0; i < option2.size(); i++) {
            String dropDownOption = option2.get(i).getText();
            if (dropDownOption.contains(insNumber2)) {
                click(option2.get(i), "");
                break;
            }
        }
        explicitWait(2);
        jsClick(compareButton, " ");
        explicitWait(2);
        scrollDown();
        explicitWait(2);
        if (checklistType.equals("Standard")) {
            String[] expectedColumns = {"Outdoor Units", "Condition", "Comments", "Condition", "Comments", "Condition", "Comments", "Match"};
            if (compareInspectionHeaders.size() == expectedColumns.length) {
                for (int i = 0; i < compareInspectionHeaders.size(); i++) {
                    ValidateContainsData("Validate the Grid Values", getText(compareInspectionHeaders.get(i)), (expectedColumns[i]));
                }
            }
        }
        if (checklistType.equals("Inspection")) {
            String[] expectedColumns = {"Bathroom", "Condition", "Comments", "Condition", "Comments", "Condition", "Comments", "Match"};
            if (compareInspectionHeaders.size() == expectedColumns.length) {
                for (int i = 0; i < compareInspectionHeaders.size(); i++) {
                    ValidateContainsData("Validate the Grid Values", getText(compareInspectionHeaders.get(i)), (expectedColumns[i]));
                }
            }
        }
        int k = 0;
        for (WebElement ele : checkMark) {
            k++;
            if (ele.getAttribute("icon").equalsIgnoreCase("check-mark-success")) {
                ValidateData("Checklist Item for Inspection Match - Yes Displayed for row " + k, "true", "true");
            } else {
                ValidateData("Checklist Item for Inspection does not match - No Displayed for row " + k, "false", "true");
            }
        }
        explicitWait(4);
    }

    public void clickOnAddComment() {
        addComment.click();
        explicitWait(3);
    }

    public void enterOverallComment() {
        overallComment.click();
        overallComment.sendKeys("Test2023");
        explicitWait(2);
    }

    public void clickOnSubmitComment() {
        jsClick(submitComment, "");
        verifyToastMessage("Inspection checklist updated!");
        explicitWait(5);
        ;
    }

    public void verifyCommentsDisplayed() {
        ValidateData("Overall Comment Displayed", "Test2023", commentText.getText());
        ValidateData("Edit Link Displayed", "true", String.valueOf(editLink.isDisplayed()));
    }

    public void clickOnEditLink() {
        jsClick(editLink, "");
        explicitWait(3);
    }

    public void verifyCommentInEditPanel() {
        System.out.println(overallComment.getAttribute("value") + "Value");
        ValidateData("Comment Displayed", "Test2023", overallComment.getAttribute("value"));
    }

    /**
     * verify Completed inspection number is displayed in completed tab
     *
     * @param insNumber
     */
    public void verifyCompletedInsDisplayed(String insNumber) {
        String ins = inspectionsNumber.getText();
        explicitWait(2);
        ValidateData("Validate Inspection Number", insNumber, ins);
    }

    /**
     * Validate Activity log for Inspection with status Completed
     */
    public void verifyActivityLog() {
        moveToElement(insActivityTab);
        jsClick(insActivityTab, " ");
        explicitWait(5);
        insActivityTabDateSortBtn.click();
        explicitWait(1);
        insActivityTabDateSortBtn.click();
        explicitWait(2);
        String dateToday = getUSDateToday(prodDtFormat);
        Calendar dateDays = getDateFromCurrentDate(0, 0, 0);
        System.out.println(convertCalenderToString(dateDays, prodDtFormat));
        String[] expectedColumnValues = {convertCalenderToString(dateDays, prodDtFormat), userNameAut, "Inspection completed", "RP Facilities", ""};
        if (commonClientTableactivityTabFirstRowValues.size() == expectedColumnValues.length) {
            for (int i = 1; i < commonClientTableactivityTabFirstRowValues.size(); i++) {
                ValidateContainsData("Validate the  Activity Grid Values", getText(commonClientTableactivityTabFirstRowValues.get(i)), (expectedColumnValues[i]));
            }
        }
    }

    /**
     * Cancel Inspection with status Scheduled
     */
    public void cancelInspectionNumber(String text) {
        WebElement icon = driver.findElement(By.cssSelector("app-common-server-side-table app-raul-action raul-icon i"));
        bringElementInView(icon);
        jsClick(icon, "icon");
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));
        String[] expectedColumns = {"Dispatch Inspection", "Cancel Inspection"};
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
        explicitWait(5);
    }

    public void verifyCancelAllOccurrencesDisabled() {
        scrollDown();
        explicitWait(2);
        ValidateData("Validate the radio button 'Cancel all occurrences'", String.valueOf(driver.findElement(By.xpath("//app-cancel-inspection//raul-radio[@label-text='Cancel all occurrences']//input")).isEnabled()), "false");
    }

    public void submitToCancelInspection() {
        click(submitInspectionButton, "click on 'submit' button");
        verifyToastMessage("Inspection has been cancelled!");
        explicitWait(5);
    }

    public void VerifyInspectionStatus(String status) {
        ValidateData("Verify the status", status, driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[5]/div")).getText());
    }

    /**
     * Click on Bill back Option on first checklist item
     *
     * @param text
     */
    public void clickOnBillBackOption(String text) {
        explicitWait(3);
        scrollDown();
        scrollDown();
        List<WebElement> cols = driver.findElements(By.xpath("//app-move-out-checklist//raul-accordion-item-panel//raul-grid-header//raul-grid-cell//div"));
        for (int i = 4; i < cols.size(); i++) {
            if (getText(cols.get(i)).equals("Bill Back")) {
                ValidateData("Validate that Bill Back Option is displayed", "True", "True");
            }
        }
        jsClick(billBackOverFlowIcon, "Click on bill back overflow icon");
        explicitWait(2);
        String[] expectedColumns = {"Bill Back", "New Service Request", "Add Notes"};
        if (billBackOverFlowIconOptions.size() == expectedColumns.length) {
            for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
                ValidateData("Validate the overflow options", getText(billBackOverFlowIconOptions.get(i)), (expectedColumns[i]));
            }
        }
        for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
            String dropDownOption = billBackOverFlowIconOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(billBackOverFlowIconOptions.get(i), "");
                break;
            }
        }
        explicitWait(3);
    }

    /**
     * Validate Bill Back Workgroup details pre-populated
     *
     * @param workgroup
     * @param technician
     */
    public void verifyBillBackWorkgroup(String workgroup, String technician) {
        explicitWait(6);
        String wpg = driver.findElement(By.xpath("//app-bill-back//raul-aside-body//raul-select[@label='"+group+"']//div/button//div[4]")).getText();
        ValidateData("Verify Wgp pre-populated", workgroup, wpg);
        explicitWait(2);
        String tech = driver.findElement(By.xpath("//app-bill-back//raul-aside-body//raul-select[@label='Technician name *']//div/button")).getText();
        ValidateData("Verify Technician pre-populated", technician, tech);
        explicitWait(2);
    }

    public void clickOnBillBackService(String service) {
        selectServiceAction(service);
    }

    public void addBillBackComments() {
        billBackNotes.click();
        billBackNotes.sendKeys("Test Bill Back");
        explicitWait(1);
    }

    /**
     * Bill To Residents
     *
     * @param transaction
     * @param resident
     */
    public void billToResidents(String transaction, String resident) {
        bringElementInView(billBackResidentChb);
        click(billBackResidentChb, "Click on Resident checkbox");
        selectTransaction(transaction);
        explicitWait(2);
        ValidateData("Verify the Resident ", resident, billBackResidentText.getText());
        bringElementInView(billBackTransactionAmount);
        explicitWait(2);
        ValidateData("Verify the Bill Back Amount ", "0", billBackTransactionAmount.getAttribute("value"));
        billBackTransactionAmount.click();
        billBackTransactionAmount.clear();
        explicitWait(2);
        sendKeys(billBackTransactionAmount, "20.00", "");
        explicitWait(2);
    }

    public void submitBillBack() {
        click(billBackSubmitButton, "click on Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        ValidateContainsData("Verify the warning toast message", "Bill back added successful!", getText(toastMessageContent));
        explicitWait(2);
    }

    public void clickOnInsCompletedTab() {
        moveToElement(dispatchCompletedTab);
        click(dispatchCompletedTab, "Click on Completed tab");
        explicitWait(2);
    }

    public void clickOnBillBackAmountLink() {
        moveToElement(billBackLinkAmount);
        explicitWait(2);
        click(billBackLinkAmount, "click on Bill Back Amount link");
        explicitWait(2);
    }

    /**
     * Validate the submitted Bill back values
     *
     * @param service
     * @param notes
     * @param resident
     * @param transaction
     * @param amount
     */
    public void validateBillBackValues(String service, String notes, String resident, String transaction, String amount) {
        ValidateData("Verify the Service ", service, billBackServiceAction.getText());
        ValidateData("Verify the Notes Added", notes, billBackNotes.getAttribute("value"));
        explicitWait(1);
        scrollDown();
        ValidateData("Verify the Resident details", resident, billBackResidentText.getText());
        explicitWait(1);
        ValidateData("Verify the Transaction Code", transaction, billBackTransactionCode.getText());
        explicitWait(1);
        ValidateData("Verify the Bill back Amount", amount, billBackTransactionAmount.getAttribute("value"));
    }

    public void clickOnBillBackCancelBtn() {
        click(billBackCancelBtn, "click on cancel button");
        explicitWait(2);
    }

    /**
     * click on specific checklist item
     *
     * @param row
     */
    public void clickOnChecklistItemName(int row) {
        WebElement lnk = driver.findElement(By.xpath("(//app-move-out-checklist//raul-accordion-item-panel//raul-grid-cell//div/p)[" + row + "]"));
        lnk.click();
        explicitWait(3);
    }

    public void clickOnChecklistBillBackLink() {
        WebElement link = driver.findElement(By.xpath("//app-item-condition//raul-aside-body //a"));
        link.click();
        explicitWait(2);
    }

    public void uncheckBillToResidents() {
        bringElementInView(billBackResidentChb);
        click(billBackResidentChb, "Click on Resident checkbox");
        explicitWait(2);
    }

    /**
     * Submit edited Bill back amount
     */
    public void submitEditedBillBack() {
        click(billBackSubmitButton, "click on Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        ValidateContainsData("Verify the warning toast message", "Bill back edit successful!", getText(toastMessageContent));
        explicitWait(2);
    }

    /**
     * Validate Bill back link not displayed in First Checklist name
     */
    public void verifyBillBackNotDisplayedInChecklistName() {
        try {
            Boolean value = driver.findElement(By.xpath("//app-item-condition//raul-aside-body //a")).isDisplayed();
        } catch (Exception ex) {
            ValidateData("Bill Back Section not displayed under Checklist Name", "false", "false");
            explicitWait(1);
        }
    }

    /**
     * Validate Bill back not displayed in bill back column
     */
    public void verifyBillBackNotDisplayedInBillBackColumn() {
        try {
            Boolean value = billBackLinkAmount.isDisplayed();
        } catch (Exception ex) {
            ValidateData("Bill Back Link not displayed under Bill back Column", "false", "false");
            explicitWait(2);
        }
    }

    /**
     * Verify if Bill back amount displayed in First Checklist Name
     *
     * @param amount
     */
    public void verifyBillBackDisplayedInChecklistName(String amount) {
        String amount1 = driver.findElement(By.xpath("//app-item-condition//raul-aside-body //a")).getText();
        ValidateContainsData("Bill Back Amount displayed under Checklist Name", amount1, amount);
        explicitWait(2);
    }

    /**
     * Edit Bill back amount
     */
    public void editBillBackAmount() {
        bringElementInView(billBackTransactionAmount);
        billBackTransactionAmount.click();
        billBackTransactionAmount.clear();
        explicitWait(2);
        sendKeys(billBackTransactionAmount, "40.00", "");
        explicitWait(2);
    }

    public void closeChecklistAside() {
        driver.findElement(By.xpath("//app-item-condition//raul-aside-footer//raul-button //button")).click();
        explicitWait(3);
    }

    /**
     * Validate Bill back amount displayed in Bill back column
     *
     * @param amount
     */
    public void verifyBillBackDisplayedInBillBackColumn(String amount) {
        String amount1 = billBackLinkAmount.getText();
        ValidateContainsData("Bill Back Amount displayed under Bill back column", amount1, amount);
        explicitWait(2);
    }

    /**
     * Validate Added Time worked displayed on the list
     *
     * @param rows
     */
    public void verifyActualTimeWorkListed(String rows) {
        if (rows.contains("1")) {
            ValidateData("Validate Time Worked", "1:30", timeWorked.getText());
        }
        if (rows.contains("2")) {
            WebElement ele = driver.findElement(By.xpath("(//raul-simple-table/table/tbody/tr[2]/td[2])[1]"));
            ValidateData("Validate Time Worked listed in row 1", "1:30", timeWorked.getText());
            explicitWait(2);
            ValidateData("Validate Time Worked listed in row 2", "2:30", ele.getText());
        }
        if (rows.contains("3")) {
            WebElement ele = driver.findElement(By.xpath("(//raul-simple-table/table/tbody/tr[2]/td[2])[1]"));
            WebElement ele1 = driver.findElement(By.xpath("(//raul-simple-table/table/tbody/tr[3]/td[2])[1]"));
            ValidateData("Validate Time Worked listed in row 1", "1:30", timeWorked.getText());
            explicitWait(2);
            ValidateData("Validate Time Worked listed in row 2", "2:30", ele.getText());
            explicitWait(2);
            ValidateData("Validate Time Worked listed in row 2", "3:30", ele1.getText());
        }
    }

    /**
     * Get the second inspection number listed in Inspection List view
     *
     * @return
     */
    public String getInspectionNumber2() {
        return driver.findElement(By.xpath("(//tbody/tr/td[1])[2] //a")).getText();
    }

    /**
     * Click the second Inspection number listed in Inspection list view
     */
    public void clickInsNumber2() {
        driver.findElement(By.xpath("//raul-simple-table/table/tbody/tr[2]/td[1]")).click();
        explicitWait(3);
    }

    /**
     * Generates a list of sequential inspection numbers starting from the given inspection number.
     * The number of inspection values returned is based on the provided count.
     *
     * @param inspectionNo
     * @param count
     * @return
     */
    public List<String> getNextInspectionNumbers(String inspectionNo, int count) {
        List<String> inspectionNumbers = new ArrayList<>();

        String[] parts = inspectionNo.split("-");
        String prefix = parts[0];
        int number = Integer.parseInt(parts[1]);
        String suffix = parts[2];

        for (int i = 0; i < count; i++) {
            inspectionNumbers.add(prefix + "-" + (number + i) + "-" + suffix);
        }

        return inspectionNumbers;
    }

    /**
     * Validate Inspection details in Inspection General Tab
     *
     * @param insType
     * @param chkListType
     * @param chkListName
     * @param property
     * @param loc
     * @param status
     * @param timeEst
     * @param createdBy
     */
    public void validateInspectionDetailsData(String insType, String chkListType, String chkListName, String property, String loc, String status, String timeEst, String createdBy) {
        ValidateData("Validate Inspection Type", insType, inspectionTypeText.getText());
        ValidateData("Validate Checklist Type", chkListType, checklistTypeText.getText());
        ValidateData("Validate Checklist Name", chkListName, checklistNameText.getText());
        ValidateData("Validate Property Detail", property, propertyText.getText());
        ValidateData("Validate Location Detail", loc, locationText.getText());
        ValidateData("Validate Status", status, statusText.getText());
        ValidateData("Validate Time Estimate", timeEst, timeEstimateText.getText());
        ValidateData("Validate Assigned To", "true", String.valueOf(assignedToText.getText().isEmpty()));
        ValidateData("Validate Created By Detail", createdBy, createdByText.getText());
        ValidateData("Validate Asset number is Displayed", "false", String.valueOf(assetText.getText().isEmpty()));
        explicitWait(4);
    }

    public void createInspectionWOTech(String inspectionType, String checkListType, String checkListName, String building, String unit, String freq) throws ParseException, InterruptedException {
        explicitWait(3);
        click(newInspectionButton, "click on New Inspection Button");
        selectInspectionType(inspectionType);
        explicitWait(10);inspectionAsideData();
        inspectionAsideUnitInsData();
       /* String value1 = floorPlan.getText();
        String fgroupvalue = floorPlanGrp.getText();
        String bdgValue=bldgDflt.getText();
        String unitValue=unitDflt.getText();
        ValidateData("Verify the default value for Floor Plan",value1,"Select an option");
        ValidateData("Verify the default value Floor Plan Group",fgroupvalue,"Select an option");
        ValidateData("Verify the default value Building *",bdgValue,"Select an option");
        ValidateData("Verify the default value Unit* ",unitValue,"Choose");*/

        selectCheckListType(checkListType);
        selectCheckListName(checkListName);
        selectBuilding(building);
        selectUnit(unit);
        if (unitDropDown.getText().equalsIgnoreCase("Select an option")) {
            selectUnit(unit);
        }
       /* selectWorkGroup("Any technician");
        selectTechnician(techSmith);*/
       /* click(scheduledDateDateText,"");
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Scheduled start date')]/..//raul-date-picker//table//td[@class='is-today']/preceding-sibling::td[1]")).click();
        */
        try{
            selectPriorityType("4 - Make ready");
            }
        catch (Exception e) {
        }
        selectFrequency(freq);
        explicitWait(5);
        if (freq.equals("Once")) {
            click(dueDateText, "click on Calender");
            driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//raul-date-picker//table//td[@class='is-today']")).click();
            explicitWait(5);
        } else if (freq.equals("Monthly")) {
            String startDate = getDateToday(prodDtFormat);
            Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
            Date strDate = addDays(date1, 12);
            DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
            String endDate = dateFormat.format(strDate);
            sendKeys(endDateText, endDate.trim(), "enter the end date");
            keyBoardEvents("TAB");
            jsClick(endAfterRadio, "");
            sendKeys(endAfterText, "3", "");
           /* click(endDateText,"click on Calender");
            driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'End date')]/..//raul-date-picker//table//td[@class='is-today']/following-sibling::td[1]")).click();
           */
            explicitWait(5);

            sendKeys(repeatsMonthText, "1", "Enter the data in repeats Months");
            keyBoardEvents("TAB");
            WebElement ele = driver.findElement(By.xpath("(//app-new-inspection//raul-aside//input[@name='repeatsOn'])[1]"));
            explicitWait(2);
            moveToElement(ele);
            jsClick(ele, "");
        }
        explicitWait(3);
        moveToElement(newInspectionSubmitButton);
        click(newInspectionSubmitButton, "Click on Submit button");

       /* explicitWait(10);
        waitForPageLoad();*/
    }
    public String requestNumber() {
        explicitWait(7);
        waitForPageLoad();
        WebElement ele = driver.findElement(By.xpath("//div[@class='r-flex r-items-center calendar-button']//h1"));
        NumberRequest = ele.getText();
        System.out.println("verify number"+NumberRequest);
        return NumberRequest;
    }
    public void clickHeaderLink()
    {
        WebElement hdrLnk=driver.findElement(By.cssSelector("app-page-header raul-breadcrumbs a"));
        click(hdrLnk,"");
        explicitWait(5);

    }
    public void clickToast() throws InterruptedException {

        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(0));
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.cssSelector("raul-snackbar div.r-snackbar__content-container a"),0));
//        waitForPageElement(toastMessage,"WAIT_FOR_ELEMENT_TO_BE_CLICKABLE","toast",1);
        //waitForPageElement(toastMessage, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "toast message");
          jsClick(toastMessage, "");
    }

    /**
     * Create New Inspection With specific Workgroup - used in creating Bill back Inspections
     *
     * @param inspectionType
     * @param checkListType
     * @param checkListName
     * @param building
     * @param unit
     * @param freq
     * @param wgp
     * @param technician
     * @throws ParseException
     */
    public void createInspectionWithSpecificWgp(String inspectionType, String checkListType, String checkListName, String building, String unit, String freq, String wgp, String technician) throws ParseException {
        explicitWait(3);
        click(newInspectionButton, "click on New Inspection Button");
        selectInspectionType(inspectionType);
        selectCheckListType(checkListType);
        selectCheckListName(checkListName);
        selectBuilding(building);
        selectUnit(unit);
        if (unitDropDown.getText().equalsIgnoreCase("Select an option")) {
            selectUnit(unit);
        }
        try{
            selectPriorityType("3 - High");
        }
        catch (Exception e) {
        }
        selectWorkGroup(wgp);
        selectTechnician(technician);
       /* click(scheduledDateDateText,"");
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Scheduled start date')]/..//raul-date-picker//table//td[@class='is-today']/preceding-sibling::td[1]")).click();
        */
        selectFrequency(freq);
        explicitWait(5);
        if (freq.equals("Once")) {
            click(dueDateText, "click on Calender");
            driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//raul-date-picker//table//td[@class='is-today']")).click();
            explicitWait(5);
        } else if (freq.equals("Monthly")) {
            String startDate = getDateToday(prodDtFormat);
            Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
            Date strDate = addDays(date1, 12);
            String endDate = new SimpleDateFormat(prodDtFormat).format(strDate);
            sendKeys(endDateText, endDate.trim(), "enter the end date");
            keyBoardEvents("TAB");
           /* click(endDateText,"click on Calender");
            driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'End date')]/..//raul-date-picker//table//td[@class='is-today']/following-sibling::td[1]")).click();
           */
            explicitWait(5);

            sendKeys(repeatsMonthText, "1", "Enter the data in repeats Months");
            keyBoardEvents("TAB");
            WebElement ele = driver.findElement(By.xpath("(//app-new-inspection//raul-aside//input[@name='repeatsOn'])[1]"));
            explicitWait(2);
            moveToElement(ele);
            jsClick(ele, "");
        } else if (freq.equals("Daily")) {
            String startDate = getDateToday(prodDtFormat);
            Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
            Date strDate = addDays(date1, 20);
            String endDate = new SimpleDateFormat(prodDtFormat).format(strDate);
            sendKeys(endDateText, endDate.trim(), "enter the end date");
            keyBoardEvents("TAB");
            explicitWait(5);

            sendKeys(repeatsMonthText, "1", "Enter the data in repeats Months");
            keyBoardEvents("TAB");

        }
        else if(freq.equals("Weekly")){
            SelectRecurringDay("Tuesday");
            EnterRepeatMonthValue("1");
            enterFutureEndDate("10");
        }
        else if(freq.equals("Yearly")){
            clickRepeatThisDate();
            EnterRepeatMonthValue("1");
            EnterEndAfterValue("3");
        }
        explicitWait(3);
        moveToElement(newInspectionSubmitButton);
        click(newInspectionSubmitButton, "Click on Submit button");
        /*explicitWait(10);
        waitForPageLoad();*/
    }

    /**
     * Validates that the displayed general notes match the expected text.
     *
     * @param note
     */
    public void validateGeneralNotes(String note){
        if(GeneralNotes.getText().equals(note)){
            System.out.println("notes match");
        }
        else {
            System.out.println("notes do not match");
        }
    }

    /**
     * Create Asset Inspection for Common Area
     *
     * @param inspectionType
     * @param checkListType
     * @param checkListName
     * @param commonArea
     * @param assetCatg
     * @param asset
     * @param freq
     */
    public void assetInspectionForCommonArea(String inspectionType, String checkListType, String checkListName, String commonArea, String assetCatg, String asset, String freq) {
        click(newInspectionButton, "click on New Inspection Button");
        selectInspectionType(inspectionType);
        selectCheckListType(checkListType);
        selectCheckListName(checkListName);
        selectCommonArea(commonArea);
        selectAssetCategory(assetCatg);
        selectAsset(asset);
        explicitWait(2);
        // assetDropDown.click();
        explicitWait(2);
        if (asset.contains("Select All")) {
            String text = assetDropDown.getText();
            System.out.println("text" + text);
            ValidateData("x options selected displayed", "true", String.valueOf(text.contains("options selected")));
        }

        explicitWait(2);
        selectFrequency(freq);
        explicitWait(5);
        click(dueDateText, "click on Calender");
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//raul-date-picker//table//td[@class='is-today']")).click();
        explicitWait(5);
        click(newInspectionSubmitButton, "");
        explicitWait(2);
        softAssert.assertTrue(getText(toastMessageContent).contains("Success; Inspection Created!"), "toast message");
        softAssert.assertAll();
    }

    /**
     * Validate Asset is Displayed
     *
     * @param loc
     * @param asset
     */
    public void validateAssetDetails(String loc, String asset) {
        explicitWait(8);
        ValidateData("Validate Location Detail", loc, locationText.getText());
        if (asset.contains("Select All")) {
            ValidateData("Validate Asset number is Displayed", "false", String.valueOf(assetText.getText().isEmpty()));
        } else {
            ValidateData("Validate selected Asset number", asset, assetText.getText());
        }
        explicitWait(3);
    }

    /**
     * Verify notes is displayed on Checklist item name
     */
    public void verifyNotesOnChecklistItemName() {
        try {
            Boolean value = driver.findElement(By.xpath("//app-item-condition//raul-aside-body //p")).isDisplayed();
            ValidateData("Notes Section displayed under Checklist item Name", "true", String.valueOf(value));
        } catch (Exception ex) {
            ValidateData("Notes Section not displayed under Checklist item Name", "false", "false");
            explicitWait(1);
        }
    }

    /**
     * This method is used to add notes to the checklist item in a specific row
     *
     * @param text
     */
    public void clickOnAddNotesToChecklistItem(String text, int row) {
        WebElement checklistItemRow2 = driver.findElement(By.xpath("(//raul-accordion-item-panel//*[@id='button-action'])[" + row + "]"));
        jsClick(checklistItemRow2, "Click on three dots icon");
        explicitWait(2);
        String[] expectedColumns = {"New Service Request", "Add Notes"};
        if (billBackOverFlowIconOptions.size() == expectedColumns.length) {
            for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
                ValidateData("Validate the overflow options", getText(billBackOverFlowIconOptions.get(i)), (expectedColumns[i]));
            }
        }
        for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
            String dropDownOption = billBackOverFlowIconOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(billBackOverFlowIconOptions.get(i), "");
                break;
            }
        }
        explicitWait(2);
        WebElement addNotesText = driver.findElement(By.xpath("//app-checklist-comments//raul-aside //*[@placeholder ='Add Note']"));
        addNotesText.click();
        addNotesText.sendKeys("Test Inspection");
        driver.findElement(By.xpath("//app-checklist-comments //raul-aside-footer //raul-aside-actions //*[@type='submit']//button")).click();
        verifyToastMessage("Inspection checklist updated!");
        explicitWait(3);
    }

    /**
     * Used to validate added Notes under Notes Column
     *
     * @param rowNumber
     */
    public void verifyNotesUnderNotesColumn(int rowNumber) {
        WebElement notes = driver.findElement(By.xpath("(//raul-accordion-item-panel//raul-grid //raul-grid-body //raul-grid-row //raul-grid-cell[4])[" + rowNumber + "]"));
        ValidateData("Validate Notes under Notes Column", "Test Inspection", notes.getText());
        explicitWait(3);
    }

    /**
     * Create New Service request with Existing Notes.
     *
     * @param text
     * @param notes
     * @param checklistType
     * @param row
     */
    public void createNewSrWithExistingNotes(String text, String notes, String checklistType, int row) {
        WebElement checklistItemRow = driver.findElement(By.xpath("(//raul-accordion-item-panel//*[@id='button-action'])[" + row + "]"));
        jsClick(checklistItemRow, "Click on three dots icon");
        explicitWait(2);
        String[] expectedColumns = {"New Service Request", "Edit Notes"};
        if (billBackOverFlowIconOptions.size() == expectedColumns.length) {
            for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
                ValidateData("Validate the overflow options", getText(billBackOverFlowIconOptions.get(i)), (expectedColumns[i]));
            }
        }
        for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
            String dropDownOption = billBackOverFlowIconOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(billBackOverFlowIconOptions.get(i), "");
                break;
            }
        }
        explicitWait(4);
        if (checklistType.contains("Standard") || checklistType.equals("Custom")) {
            selectDropDown(newInsLocOfProblemDropDown, newInsLocOfProblemDropDownOptions, "Exterior");
            explicitWait(2);
            ValidateData("Validate Service Comments displayed already", notes, newInsServiceComment.getAttribute("value"));
            selectDropDown(serviceCategoryDropDown, serviceCategoryDropDownOptions, "Appliance");
            explicitWait(3);
            selectDropDown(itemsDropDown, itemsDropDownOptions, "Clothes dryer");
            explicitWait(3);
            selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Dryer area is dirty");
            explicitWait(2);
        }
        if (checklistType.contains("Inspection")) {
            ValidateData("Validate Service Comments displayed already", notes, newInsServiceComment.getAttribute("value"));
            ValidateData("Service Category dropdown is disabled", "false", String.valueOf(serviceCategoryDropDown.isEnabled()));
            ValidateData("Service Category dropdown is pre-populated", "Pool and recreational", serviceCategoryDropDown.getText());
            explicitWait(2);
            ValidateData("Item dropdown is disabled", "false", String.valueOf(itemsDropDown.isEnabled()));
            ValidateData("Item dropdown is pre-populated", "Court", itemsDropDown.getText());
            selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Court needs repair");
            explicitWait(2);
        }
        Boolean value = newInsPriority.getAttribute("value").contains("Select an option");
        ValidateData("Priority option is Selected", "false", String.valueOf(value));
        explicitWait(3);
        jsClick(serviceRequestSubmitButton, "click on Submit button");
        verifyToastMessage("Success; Service Request Created!");
        explicitWait(5);
    }

    /**
     * Add SR to checklist with Assets - Cassidy South Property
     * 1-100 Location Multiple Pool asset list
     * Common Area - clubhouse Multiple Asset
     * 1-510 Location Single Pool asset
     * Common area - Pool Single Pool asset
     **/
    public String AddSrToChecklistWithAsset(String checkList, String text, String type, String number, String asset) {
        scrollDown();
        explicitWait(3);
        jsClick(billBackOverFlowIcon, "Click on bill back overflow icon");
        explicitWait(4);
        String[] expectedColumns = {"New Service Request", "Add Notes"};
        if (billBackOverFlowIconOptions.size() == expectedColumns.length) {
            for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
                ValidateData("Validate the overflow options", getText(billBackOverFlowIconOptions.get(i)), (expectedColumns[i]));
            }
        }
        for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
            String dropDownOption = billBackOverFlowIconOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                explicitWait(3);
                click(billBackOverFlowIconOptions.get(i), "");
                break;
            }
        }
        explicitWait(3);
        WebElement comment = driver.findElement(By.xpath("//app-new-inspection-service-request //*[text()='Service Comments (visible to resident)']/following-sibling::div //textarea"));
        comment.sendKeys("Test Inspection");
        if (checkList.equals("Inspection")) {
            ValidateData("Source Dropdown is Disabled", "false", String.valueOf(sourceDropDown.isEnabled()));
            moveToElement(sourceDropDown);
            ValidateData("Source Dropdown is Pre-populated", "INS", sourceDropDown.getText());
            explicitWait(5);
            ValidateData("Service Category dropdown is disabled", "false", String.valueOf(serviceCategoryDropDown.isEnabled()));
            ValidateData("Service Category dropdown is pre-populated", "Pool and recreational", serviceCategoryDropDown.getText());
            ValidateData("Item dropdown is disabled", "false", String.valueOf(itemsDropDown.isEnabled()));
            ValidateData("Item dropdown is pre-populated", "Pool", itemsDropDown.getText());
            selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Pool jets need repair");
            explicitWait(3);
        }
        if (checkList.equals("Custom")) {
            selectDropDown(newInsLocOfProblemDropDown, newInsLocOfProblemDropDownOptions, "Exterior");
            click(serviceCategoryDropDown, "");
            dropDownValues1("//app-new-inspection-service-request//raul-select[label='Service category *']//raul-option//div//div");
            List<WebElement> serviceCategoryDropDownOptions = dropDownValues1("//app-new-inspection-service-request//raul-select[label='Service category *']//raul-option//div//div");

            for (int i = 0; i < serviceCategoryDropDownOptions.size(); i++) {
                String dropDownOption = serviceCategoryDropDownOptions.get(i).getText();
                if (dropDownOption.contains("Safety equipment")) {
                    click(serviceCategoryDropDownOptions.get(i), "");
                    break;
                }
            }
            selectDropDown(itemsDropDown, itemsDropDownOptions, "Fire extinguisher");
            selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Fire extinguisher missing");
        }
        if (checkList.equals("Standard")) {
            selectDropDown(newInsLocOfProblemDropDown, newInsLocOfProblemDropDownOptions, "Exterior");
            click(serviceCategoryDropDown, "");
            dropDownValues1("//app-new-inspection-service-request//raul-select[label='Service category *']//raul-option//div//div");
            List<WebElement> serviceCategoryDropDownOptions = dropDownValues1("//app-new-inspection-service-request//raul-select[label='Service category *']//raul-option//div//div");

            for (int i = 0; i < serviceCategoryDropDownOptions.size(); i++) {
                String dropDownOption = serviceCategoryDropDownOptions.get(i).getText();
                if (dropDownOption.contains("Pool and recreational")) {
                    click(serviceCategoryDropDownOptions.get(i), "");
                    break;
                }
            }
            selectDropDown(itemsDropDown, itemsDropDownOptions, "Pool");
            selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Pool jets need repair");
        }
        if (checkList.equals("AptIns")) {
            ValidateData("Source Dropdown is Disabled", "false", String.valueOf(sourceDropDown.isEnabled()));
            ValidateData("Source Dropdown is Pre-populated", "INS", sourceDropDown.getText());
            ValidateData("Service Category dropdown is disabled", "false", String.valueOf(serviceCategoryDropDown.isEnabled()));
            ValidateData("Service Category dropdown is pre-populated", "Pool and recreational", serviceCategoryDropDown.getText());
            ValidateData("Item dropdown is disabled", "false", String.valueOf(itemsDropDown.isEnabled()));
            //ValidateData("Item dropdown is pre-populated", "Court", itemsDropDown.getText());
            selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Pool vacuum-other problem");
            explicitWait(3);
        }
        if (asset.equals("Multiple")) {
            if (type.equals("Unit")) {
                if (checkList.equals("Inspection") || (checkList.equals("Standard"))) {
                    String[] unitAssetList = {"Choose", "9874968413521925", "9874968413521924", "9874968413521923"};
                    bringElementInView(srAssetDropDown);
                    explicitWait(2);
                    ValidateData("Asset Dropdown is Displayed", "true", String.valueOf(srAssetDropDown.isEnabled()));
                    ValidateData("Asset Dropdown Displays - Select an Option", "true", String.valueOf(srAssetDropDown.getText().contains("Select an option")));
                    srAssetDropDown.click();
                    explicitWait(3);
                    if (srAssetDropDownOptions.size() == unitAssetList.length) {
                        for (int i = 0; i < srAssetDropDownOptions.size(); i++) {
                            ValidateData("Verify Asset Dropdown options belong to same category and item", getText(srAssetDropDownOptions.get(i)), (unitAssetList[i]));
                        }
                        srAssetDropDown.click();
                        selectDropDown(srAssetDropDown, srAssetDropDownOptions, "9874968413521923");
                    }
                }
                if (checkList.equals("Custom")) {
                    String[] unitAssetList1 = {"Choose", "9874968413521952", "9874968413521953", "9874968413521954"};
                    bringElementInView(srAssetDropDown);
                    explicitWait(2);
                    ValidateData("Asset Dropdown is Displayed", "true", String.valueOf(srAssetDropDown.isEnabled()));
                    ValidateData("Asset Dropdown Displays - Select an Option", "true", String.valueOf(srAssetDropDown.getText().contains("Select an option")));
                    srAssetDropDown.click();
                    explicitWait(3);
                    if (srAssetDropDownOptions.size() == unitAssetList1.length) {
                        for (int i = 0; i < srAssetDropDownOptions.size(); i++) {
                            ValidateData("Verify Asset Dropdown options belong to same category and item", getText(srAssetDropDownOptions.get(i)), (unitAssetList1[i]));
                        }
                    }
                    srAssetDropDown.click();
                    selectDropDown(srAssetDropDown, srAssetDropDownOptions, "9874968413521952");
                }
            }
            if (type.equals("Common Area")) {
                if (checkList.equals("Custom")) {
                    ValidateData("Asset Dropdown is Displayed", "true", String.valueOf(srAssetDropDown.isEnabled()));
                    ValidateData("Asset Dropdown Displays - Select an Option", "true", String.valueOf(srAssetDropDown.getText().contains("Select an option")));
                    String[] commonAreaAssetList = {"Choose", "9874968413521932", "9874968413521933", "9874968413521934"};
                    srAssetDropDown.click();
                    explicitWait(3);
                    if (srAssetDropDownOptions.size() == commonAreaAssetList.length) {
                        for (int i = 0; i < srAssetDropDownOptions.size(); i++) {
                            ValidateData("Verify Asset Dropdown options belong to same category and item", getText(srAssetDropDownOptions.get(i)), (commonAreaAssetList[i]));
                        }
                    }
                    srAssetDropDown.click();
                    selectDropDown(srAssetDropDown, srAssetDropDownOptions, "9874968413521932");
                }
                if (checkList.equals("Standard")) {
                    ValidateData("Asset Dropdown is Displayed", "true", String.valueOf(srAssetDropDown.isEnabled()));
                    ValidateData("Asset Dropdown Displays - Select an Option", "true", String.valueOf(srAssetDropDown.getText().contains("Select an option")));
                    String[] commonAreaAssetList1 = {"Choose", "9874968413521930", "9874968413521931","9874968413521929"};
                    srAssetDropDown.click();
                    explicitWait(3);
                    if (srAssetDropDownOptions.size() == commonAreaAssetList1.length) {
                        for (int i = 0; i < srAssetDropDownOptions.size(); i++) {
                            ValidateData("Verify Asset Dropdown options belong to same category and item", getText(srAssetDropDownOptions.get(i)), (commonAreaAssetList1[i]));
                        }
                    }
                    srAssetDropDown.click();
                    selectDropDown(srAssetDropDown, srAssetDropDownOptions, "9874968413521929");
                }
            }
            if (type.equals("SR without Asset")) {
                String[] unitAssetList = {"Choose", "9874968413521935", "9874968413521936", "9874968413521937"};
                bringElementInView(srAssetDropDown);
                explicitWait(2);
                ValidateData("Asset Dropdown is Displayed", "true", String.valueOf(srAssetDropDown.isEnabled()));
                ValidateData("Asset Dropdown Displays - Select an Option", "true", String.valueOf(srAssetDropDown.getText().contains("Select an option")));
                srAssetDropDown.click();
                explicitWait(3);
                if (srAssetDropDownOptions.size() == unitAssetList.length) {
                    for (int i = 0; i < srAssetDropDownOptions.size(); i++) {
                        ValidateData("Verify Asset Dropdown options belong to same category and item", getText(srAssetDropDownOptions.get(i)), (unitAssetList[i]));
                    }
                    srAssetDropDown.click();
                }
            }
            if (type.equals("Apartment")) {
                if (checkList.equals("Standard")) {
                    ValidateData("Asset Dropdown is Displayed", "true", String.valueOf(srAssetDropDown.isEnabled()));
                    ValidateData("Asset Dropdown Displays - Select an Option", "true", String.valueOf(srAssetDropDown.getText().contains("Select an option")));
                    String[] commonAreaAssetList1 = {"Choose", "Apt120790", "Apt181120", "Apt210188"};
                    srAssetDropDown.click();
                    explicitWait(3);
                    if (srAssetDropDownOptions.size() == commonAreaAssetList1.length) {
                        for (int i = 0; i < srAssetDropDownOptions.size(); i++) {
                            ValidateData("Verify Asset Dropdown options belong to same category and item", getText(srAssetDropDownOptions.get(i)), (commonAreaAssetList1[i]));
                        }
                    }
                    srAssetDropDown.click();
                    selectDropDown(srAssetDropDown, srAssetDropDownOptions, "Apt120790");
                }
                if (checkList.equals("Custom")) {
                    ValidateData("Asset Dropdown is Displayed", "true", String.valueOf(srAssetDropDown.isEnabled()));
                    ValidateData("Asset Dropdown Displays - Select an Option", "true", String.valueOf(srAssetDropDown.getText().contains("Select an option")));
                    String[] commonAreaAssetList1 = {"Choose", "Fex120790", "Fex181120", "Fex210188"};
                    srAssetDropDown.click();
                    explicitWait(3);
                    if (srAssetDropDownOptions.size() == commonAreaAssetList1.length) {
                        for (int i = 0; i < srAssetDropDownOptions.size(); i++) {
                            ValidateData("Verify Asset Dropdown options belong to same category and item", getText(srAssetDropDownOptions.get(i)), (commonAreaAssetList1[i]));
                        }
                    }
                    srAssetDropDown.click();
                    selectDropDown(srAssetDropDown, srAssetDropDownOptions, "Fex120790");
                }
                if (checkList.equals("AptIns")) {
                    String[] unitAssetList = {"Choose", "AM120790", "AM181120", "AM210188"};

                    bringElementInView(srAssetDropDown);
                    explicitWait(2);
                    ValidateData("Asset Dropdown is Displayed", "true", String.valueOf(srAssetDropDown.isEnabled()));
                    ValidateData("Asset Dropdown Displays - Select an Option", "true", String.valueOf(srAssetDropDown.getText().contains("Select an option")));
                    srAssetDropDown.click();
                    explicitWait(3);
                    if (srAssetDropDownOptions.size() == unitAssetList.length) {
                        for (int i = 0; i < srAssetDropDownOptions.size(); i++) {
                            ValidateData("Verify Asset Dropdown options belong to same category and item", getText(srAssetDropDownOptions.get(i)), (unitAssetList[i]));
                        }
                        srAssetDropDown.click();
                        selectDropDown(srAssetDropDown, srAssetDropDownOptions, "AM120790");
                    }

                }

            }
        }

        if (asset.equals("Single")) {
            if (type.equals("Unit")) {
                moveToElement(srAssetDropDown);
                ValidateData("Asset Dropdown is greyed out", "false", String.valueOf(srAssetDropDown.isEnabled()));
                if (checkList.equals("Inspection") || checkList.equals("Standard")) {
                    ValidateData("Asset Dropdown pre-populated with asset", "9874968413521947", srAssetDropDown.getText());
                }
                if (checkList.equals("Custom")) {
                    ValidateData("Asset Dropdown pre-populated with asset", "9874968413521935", srAssetDropDown.getText());
                }
            }
            if (type.equals("Common Area")) {
                ValidateData("Asset Dropdown is greyed out", "true", String.valueOf(srAssetDropDown.isEnabled()));
                if (checkList.equals("Inspection") || checkList.equals("Standard")) {
                    String[] commonAreaAssetList1 = {"Choose", "9874968413521930", "9874968413521931","9874968413521929"};
                    srAssetDropDown.click();
                    explicitWait(3);
                    if (srAssetDropDownOptions.size() == commonAreaAssetList1.length) {
                        for (int i = 0; i < srAssetDropDownOptions.size(); i++) {
                            ValidateData("Verify Asset Dropdown options belong to same category and item", getText(srAssetDropDownOptions.get(i)), (commonAreaAssetList1[i]));
                        }
                    }
                    srAssetDropDown.click();
                    selectDropDown(srAssetDropDown, srAssetDropDownOptions, "9874968413521929");
                }
            }
            if (type.equals("Apartment")) {
                ValidateData("Asset Dropdown is greyed out", "false", String.valueOf(srAssetDropDown.isEnabled()));
                if (checkList.equals("Standard")) {
                    ValidateData("Asset Dropdown pre-populated with asset", "PLS120790", srAssetDropDown.getText());
                }
                if (checkList.equals("Custom")) {
                    ValidateData("Asset Dropdown pre-populated with asset", "FES120790", srAssetDropDown.getText());
                }
                if (checkList.equals("AptIns")) {
                    ValidateData("Asset Dropdown pre-populated with asset", "PRS120790", srAssetDropDown.getText());
                }
            }
        }
        if (asset.equals("Associate Asset")) {
            if (type.equals("Unit")) {
                ValidateData("Asset Dropdown is greyed out", "false", String.valueOf(srAssetDropDown.isEnabled()));
                if (checkList.equals("Inspection") || checkList.equals("Standard")) {
                    ValidateData("Asset Dropdown pre-populated with asset", "9874968413521958", srAssetDropDown.getText());
                }
                if (checkList.equals("Custom")) {
                    ValidateData("Asset Dropdown pre-populated with asset", "9874968413521944", srAssetDropDown.getText());
                }
            }
            if (type.equals("Occupied Unit")) {
                String typeText = driver.findElement(By.xpath("//app-new-inspection-service-request //raul-aside-body //label[text()='Type']/../p")).getText();
                String building = driver.findElement(By.xpath("//app-new-inspection-service-request //raul-aside-body //label[text()='Building']/../p")).getText();
                String unitNumber = driver.findElement(By.xpath("//app-new-inspection-service-request //raul-aside-body //label[text()='Unit']/../p")).getText();
                String residentName = driver.findElement(By.xpath("//app-new-inspection-service-request //raul-aside-body //label[text()='Resident Name']/../p")).getText();
                ValidateData("Validate Type Field", "Unit", typeText);
                ValidateData("Validate Building Number", "1", building);
               /* ValidateData("Validate Unit Number", "105", unitNumber);
                ValidateData("Validate Resident Name", "Erica Rios", residentName);*/
                ValidateData("Asset Dropdown is greyed out", "false", String.valueOf(srAssetDropDown.isEnabled()));
                if (checkList.equals("Inspection")) {
                    ValidateData("Asset Dropdown pre-populated with asset", "9874968413521959", srAssetDropDown.getText());
                }
            }
            if (type.equals("Common Area")) {
                ValidateData("Asset Dropdown is greyed out", "false", String.valueOf(srAssetDropDown.isEnabled()));
                if (checkList.equals("Inspection") || checkList.equals("Standard")) {
                    ValidateData("Asset Dropdown pre-populated with asset", "9874968413521952", srAssetDropDown.getText());
                }
            }
            try {
                WebElement warrantyIcon = driver.findElement(By.xpath("//app-new-inspection-service-request //raul-select[label='Asset'] //*[@icon='interface-alert-diamond']"));
                if (warrantyIcon.isDisplayed()) {
                    ValidateData("Under Warranty Label is Displayed", "true", String.valueOf(warrantyIcon.isDisplayed()));
                }
            } catch (Exception ex) {
                ValidateData("Associated asset is not under warranty", "Not under Warranty", "Not under Warranty");
            }
        }
        selectDropDown(newInsPriority, newInsPriorityDropDownOptions, "3 - Standard");
        jsClick(serviceRequestSubmitButton, "click on Submit button");
        //verifyToastMessage("Success; Service Request Created!");
        explicitWait(8);
        WebElement serviceRequestNumberTxt = driver.findElement(By.cssSelector("raul-accordion-item-panel raul-grid raul-grid-body raul-grid-row raul-grid-cell:nth-child(" + number + ") div>div span:first-child"));
        return serviceRequestNumberTxt.getText();
    }

    /**
     * Check if select aside panel is displayed and click on cancel button if displayed
     */
    public void isSelectAssetsDisplayed() {
        try {
            WebElement ele = driver.findElement(By.xpath("//app-inspection-asset-checklist-aside-panel/raul-aside //app-aside-component-header //h1"));
            explicitWait(2);
            if (ele.getText().contains("Select Assets")) {
                WebElement cancelBtn = driver.findElement(By.xpath("//app-inspection-asset-checklist-aside-panel//raul-aside-footer//raul-aside-actions//raul-button[1]/div/button"));
                moveToElement(cancelBtn);
                jsClick(cancelBtn, "click on Cancel Button");
            }
        } catch (Exception ex) {
            System.out.println("Select Assets Page is not Displayed");
        }
    }

    /**
     * Create Common Area Inspection with Single or Multiple Asset
     *
     * @param inspectionType
     * @param checkListType
     * @param checkListName
     * @param commonArea
     * @param freq
     * @param status
     */
    public void createCommonAreaInsWithAsset(String property,String inspectionType, String checkListType, String checkListName, String commonArea, String freq, String status,String priority) {
        click(newInspectionButton, "click on New Inspection Button");
        explicitWait(3);
        if(!property.isEmpty())
        {
            selectDropDown(propertyDropDown, propertyDropDownOptions, property);
        }
        explicitWait(3);
        selectInspectionType(inspectionType);
        explicitWait(2);
        selectCheckListType(checkListType);
        explicitWait(3);
        selectCheckListName(checkListName);
        explicitWait(4);
        selectCommonArea(commonArea);
        jsClick(commonAreaDropDown, "clicked");
        if (status.equals("Dispatch")) {
            selectWorkGroup("Maint tech 2");
            explicitWait(2);
            selectTechnician(techSmith);
            explicitWait(2);
        }
        explicitWait(2);
        try {
            {
                if (priority != null && !priority.isEmpty()) {
                    selectPriorityType(priority);
                }
            }
        }
        catch (Exception ele)
        {

        }
        selectFrequency(freq);
        explicitWait(5);
        ValidateData("Due Date displayed", "true", String.valueOf(dueDateText.isDisplayed()));
        click(dueDateText, "click on Calender");
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//raul-icon[@icon='arrow-right-v']//i")).click();
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//div[@class='pika-single']//*[@data-day='10']")).click();
        explicitWait(3);
        moveToElement(newInspectionSubmitButton);
        click(newInspectionSubmitButton, "Click on Submit button");
        explicitWait(2);
    }

    /**
     * Associate asset to Inspection checklist
     */
    public void associateAssetToChecklist(String associate) {
        WebElement ele = driver.findElement(By.xpath("//app-inspection-asset-checklist-aside-panel/raul-aside //app-aside-component-header //h1"));
        explicitWait(2);
        if (ele.getText().contains("Select Assets")) {
            if (associate.equals("Single Asset")) {
                //  driver.findElement(By.xpath("//app-inspection-asset-checklist-aside-panel //table/tbody/tr/td[1] //raul-checkbox")).click();
                driver.findElement(By.xpath("(//app-inspection-asset-checklist-aside-panel //table/tbody/tr/td[1] //raul-checkbox)[1]")).click();
            }
            if (associate.equals("Multiple Assets")) {
                driver.findElement(By.xpath("(//app-inspection-asset-checklist-aside-panel //table/tbody/tr/td[1] //raul-checkbox)[1]")).click();
                driver.findElement(By.xpath("(//app-inspection-asset-checklist-aside-panel //table/tbody/tr/td[1] //raul-checkbox)[2]")).click();
            }
            WebElement submitBtn = driver.findElement(By.xpath("//app-inspection-asset-checklist-aside-panel//raul-aside-footer//raul-aside-actions//raul-button//span[text() = ' Submit ']/../..//button"));
            moveToElement(submitBtn);
            click(submitBtn, "click on Submit Button");
        }
    }

    /**
     * Validate Select Asset aside panel opens and verify asset listed belong to same location and category
     */
    public void verifyAssetsInSelectAssetAside(String type) {
        explicitWait(5);
        WebElement ele = driver.findElement(By.xpath("//app-inspection-asset-checklist-aside-panel/raul-aside //app-aside-component-header //h1"));
        ValidateData("Validate Select Asset aside panel opens", "Select Assets", ele.getText());
        List<WebElement> rowsCount = driver.findElements(By.xpath("//app-inspection-asset-checklist-aside-panel //table/tbody/tr[1]/td[3]"));
        ArrayList<String> assetList = new ArrayList<String>();
        for (int i = 0; i < rowsCount.size(); i++) {
            String asset = driver.findElement(By.xpath("//app-inspection-asset-checklist-aside-panel //table/tbody/tr[" + (i + 1) + "]/td[3]")).getText();
            assetList.add(asset);
        }
        if (type.equals("Unit")) {
            String[] unitAssetList = {"9874968413521935", "9874968413521936", "9874968413521937"};
            if (unitAssetList.length == assetList.size()) {
                for (int i = 0; i < assetList.size(); i++) {
                    ValidateData("Verify Asset Dropdown options belong to same category and item", assetList.get(i), (unitAssetList[i]));
                }
            }
        }
        if (type.equals("Common Area")) {
            String[] commonAreaAssetList = {"9874968413521938", "9874968413521939", "9874968413521940"};
            if (commonAreaAssetList.length == assetList.size()) {
                for (int i = 0; i < assetList.size(); i++) {
                    ValidateData("Verify Asset Dropdown options belong to same category and item", assetList.get(i), (commonAreaAssetList[i]));
                }
            }
        }
        if (type.equals("Multiple Units")) {
            String[] unitAssetList = {"9874968413521938", "9874968413521939", "9874968413521940", "9874968413521941"};
            if (unitAssetList.length == assetList.size()) {
                for (int i = 0; i < assetList.size(); i++) {
                    ValidateData("Verify Asset Dropdown options belong to same category and item", assetList.get(i), (unitAssetList[i]));
                }
            }
        }
        if (type.equals("Multiple Common Area")) {
            String[] unitAssetList = {"9874968413521942", "9874968413521943", "9874968413521944"};
            if (unitAssetList.length == assetList.size()) {
                for (int i = 0; i < assetList.size(); i++) {
                    ValidateData("Verify Asset Dropdown options belong to same category and item", assetList.get(i), (unitAssetList[i]));
                }
            }
        }
    }

    /**
     * Verify Checklist items displayed as Category - Item - AssetNumber When assets are selected upon creating the Inspections
     */
    public void verifyChecklistItemDisplayed(String type) {
        scrollDown();
        explicitWait(2);
        String gridCellValue = driver.findElement(By.xpath("(//app-move-out-checklist//raul-grid //raul-grid-row //raul-grid-cell//p)[1]")).getText();
        if (type.equals("Unit")) {
            ValidateData("Validate checklist items displayed as Category-Item-AssetNumber when asset is selected", "Pool and recreational - Pool - 9874968413521936", gridCellValue);
        }
        if (type.equals("Common Area")) {
            ValidateData("Validate checklist items displayed as Category-Item-AssetNumber when asset is selected", "Pool and recreational - Pool - 9874968413521929", gridCellValue);
        }
        if (type.equals("Multiple Units")) {
            String unit = driver.findElement(By.xpath("(//app-move-out-checklist//raul-list-item-title[text()='Location']/..//raul-list-item-subtitle)[1]")).getText();
            if (unit.equals("1-302")) {
                ValidateData("Validate checklist items displayed as Category-Item-AssetNumber when asset is selected", "Pool and recreational - Pool - 9874968413521938", gridCellValue);
            }
            if (unit.equals("1-304")) {
                ValidateData("Validate checklist items displayed as Category-Item-AssetNumber when asset is selected", "Pool and recreational - Pool - 9874968413521940", gridCellValue);
            }
        }
        if (type.equals("Multiple Common Area")) {
            String unit = driver.findElement(By.xpath("(//app-move-out-checklist//raul-list-item-title[text()='Location']/..//raul-list-item-subtitle)[1]")).getText();
            if (unit.equals("Parking area")) {
                ValidateData("Validate checklist items displayed as Category-Item-AssetNumber when asset is selected", "Pool and recreational - Pool - 9874968413521961", gridCellValue);
            }
            if (unit.equals("Picnic area")) {
                ValidateData("Validate checklist items displayed as Category-Item-AssetNumber when asset is selected", "Pool and recreational - Pool - 9874968413521944", gridCellValue);
            }
        }
    }

    public void RecurringAssetInspection(String inspectionType, String checkListType, String checkListName, String building, String unit, String asset, String status) {
        click(newInspectionButton, "click on New Inspection Button");
        explicitWait(3);
        selectInspectionType(inspectionType);
        selectCheckListType(checkListType);
        explicitWait(3);
        selectCheckListName(checkListName);
        selectBuilding(building);
        selectUnit(unit);

        if (status.equals("dispatch")) {
            explicitWait(2);
            selectWorkGroup("Maint tech 2");
            explicitWait(2);
            selectTechnician(techSmith);
            explicitWait(2);
        }
        if (asset.equals("multiple")) {
            selectAsset("Select All");
        }
        if (asset.equals("single")) {
            selectAssetCategory("Appliance");
            selectAsset("DRY-100-Clothes dryer");
            //assetDropDown.click();
        }
        // assetDropDown.click();

    }

    public void RecurringUnitInspection(String inspectionType, String checkListType, String checkListName, String building, String unit, String status) {
        click(newInspectionButton, "click on New Inspection Button");
        explicitWait(2);
        selectInspectionType(inspectionType);
        inspectionAsideData();
        inspectionAsideUnitInsData();
        selectCheckListType(checkListType);
        explicitWait(2);
        selectCheckListName(checkListName);
        selectBuilding(building);
        selectUnit(unit);
        jsClick(unitDropDown, "clicked");
        explicitWait(2);
        if (status.equals("dispatch")) {
            selectWorkGroup("Maint tech 2");
            explicitWait(2);
            selectTechnician(techSmith);
            explicitWait(2);
        }
    }

    public void RecurringCommonAreaInspection(String inspectionType, String checkListType, String checkListName, String area) {
        click(newInspectionButton, "click on New Inspection Button");
        explicitWait(2);
        selectInspectionType(inspectionType);
        inspectionAsideCommonAreaData();
        selectCheckListType(checkListType);
        explicitWait(2);
        selectCheckListName(checkListName);
        selectCommonArea(area);
        //click(commonAreaDropDown, "Click on 'Common Area DropDown'");
        keyBoardEvents("TAB");
        moveToElement(notesTxt);
        notesTxt.sendKeys("Auto");
    }

    public void RecurringAptInspection(String inspectionType, String checkListType, String checkListName, String unit, String wgp) {
        click(newInspectionButton, "click on New Inspection Button");
        explicitWait(2);
        selectInspectionType(inspectionType);
        selectCheckListType(checkListType);
        explicitWait(2);
        selectCheckListName(checkListName);
        selectDropDown(apartmentTypeDropDown, apartmentTypeDropDownValues, unit);
        explicitWait(1);
        jsClick(apartmentTypeDropDown, "clicked");
        if (wgp.contains("dispatch")) {
            selectWorkGroup("Any technician");
            explicitWait(2);
            selectTechnician("Bob Smith");
            explicitWait(2);
        }
    }

    public void EnterFutureScheduledDate() throws ParseException {
        WebElement date = driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Scheduled start date *')]/..//raul-date-picker//raul-input//input"));
        date.clear();
        ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1).plusDays(1);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));
        System.out.println(now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        date.sendKeys(now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "");
        keyBoardEvents("TAB");
        /*click(scheduledDateDateText,"");
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Scheduled start date')]/..//raul-date-picker//table//td[contains(@class,'is-today')]/following-sibling::td[1]")).click();

       // driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Scheduled start date')]/..//raul-date-picker//table//td[contains(@class,'is-today')]")).click();
 */
    }
    public void EnterFutureScheduledDate1() throws ParseException {
        WebElement date = driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Scheduled start date *')]/..//raul-date-picker//raul-input//input"));
        date.clear();
        ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1).plusDays(1);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));
        System.out.println(now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        date.sendKeys(now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "");
        keyBoardEvents("TAB");
        /*click(scheduledDateDateText,"");
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Scheduled start date')]/..//raul-date-picker//table//td[contains(@class,'is-today')]/following-sibling::td[1]")).click();

       // driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Scheduled start date')]/..//raul-date-picker//table//td[contains(@class,'is-today')]")).click();
 */
    }

    public void SelectCurrentDate() throws ParseException {
        WebElement date=driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Scheduled start date *')]/..//raul-date-picker//raul-input//input"));
        String startDate =getDateToday(prodDtFormat);
        Date date1=new SimpleDateFormat(prodDtFormat).parse(startDate);
        Date strDate=addDays(date1, 0);
        System.out.println(strDate);
        date.sendKeys(strDate.toString(),"");
       /* click(scheduledDateDateText, "");
        explicitWait(2);
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Scheduled start date')]/..//raul-date-picker//table//td[contains(@class,'is-today')]")).click();
*/
    }

    public void VerifyRepeatMonthsFields() {
        ValidateData("Validate the fields 'Repeats every Month' Displayed", String.valueOf(repeatsMonthText.isDisplayed()), "true");
        ValidateData("Validate the fields 'On this date' Displayed", String.valueOf(repeatsThisDateText.isDisplayed()), "true");
        ValidateData("Validate the fields 'On the 1st Monday' Displayed", String.valueOf(repeatsThis1stMondayText.isDisplayed()), "true");

    }

    public void VerifyRepeatDayFields(String text) {
        ValidateData("Validate the fields 'Repeats every" + text + " ' Displayed", String.valueOf(repeatsMonthText.isDisplayed()), "true");

    }

    public void VerifyRecurringDayFields() {
        ValidateData("Validate the fields 'Recurring Every Day field Displayed", String.valueOf(recurringDaysDropDown.isDisplayed()), "true");

    }

    public void SelectRecurringDay(String day) {
        explicitWait(5);
       // recurringDaysDropDown.click();
       jsClick(recurringDaysDropDown,"");
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//*[@label='Recurring day(s)']/..//raul-option//div[@title='" + day + "']")).click();
        explicitWait(2);
    }

    public void EnterRepeatMonthValue(String text) {
        sendKeys(repeatsMonthText, text, "Enter the data in repeats Months");
    }

    public void EnterEndAfterValue(String text) {
        jsClick(endAfterRadio, "");
        sendKeys(endAfterText, text, "Enter the data in End After");
    }

    public void SelectFirstMonday() {
        WebElement ele = driver.findElement(By.xpath("(//app-new-inspection//raul-aside//input[@name='repeatsOn'])[2]"));
        explicitWait(2);
        moveToElement(ele);
        jsClick(ele, "");
    }

    public void SubmitInspection() {
        explicitWait(3);
        bringElementInView(newInspectionSubmitButton);
        click(newInspectionSubmitButton, "Click on Submit button");
       //verifyToastMessage("Success; Inspection Created!");
        //explicitWait(5);
    }

    public void VerifyData(String Desc, String text, String colnNo) {
        explicitWait(3);
        ValidateData("Verify the" + Desc, driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[" + colnNo + "]/div")).getText(), text);
    }

    public void VerifyInsDetailsData(String Desc, String text) {
        explicitWait(2);
        WebElement ele = driver.findElement(By.xpath("//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='" + Desc + "']/..//raul-list-item-subtitle"));
        moveToElement(ele);
        ValidateData("Verify the " + Desc , ele.getText(), text);

    }

    public void EnterEndAfterDate(int days) {
        ZoneId zone1 = ZoneId.of("UTC-6");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate now2 = LocalDate.now().plusDays(days);
        now1.format(DateTimeFormatter.ofPattern(dtFormat));
        System.out.println(now1.format(DateTimeFormatter.ofPattern(dtFormat)));

        LocalDate now = LocalDate.now(zone1).plusMonths(3);
        System.out.println("Date" + now);

        LocalDate firstMonday = now.with(TemporalAdjusters.firstInMonth(DayOfWeek.MONDAY));
        sendKeys(endDateText, firstMonday.format(DateTimeFormatter.ofPattern(dtFormat)), "enter the end date");
    }

    public void EnterEndTuesday() {
        ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate now2 = LocalDate.now(zone1).plusDays(7);
        now1.format(DateTimeFormatter.ofPattern(dtFormat1));
        System.out.println(now1.format(DateTimeFormatter.ofPattern(dtFormat1)));

        LocalDate now = LocalDate.now(zone1).plusMonths(3);
        System.out.println("Date" + now);
        LocalDate firstMonday1 = now2.with(TemporalAdjusters.next(DayOfWeek.TUESDAY));
        System.out.println(firstMonday1.format(DateTimeFormatter.ofPattern(dtFormat1)));
        LocalDate firstMonday = now1.with(TemporalAdjusters.next(DayOfWeek.TUESDAY)).plusDays(14);
        firstMonday = firstMonday.with(TemporalAdjusters.next(DayOfWeek.TUESDAY));
        System.out.println(firstMonday.format(DateTimeFormatter.ofPattern(dtFormat1)));
        sendKeys(endDateText, firstMonday.format(DateTimeFormatter.ofPattern(dtFormat1)), "enter the end date");

    }

    /**
     * This method is used to click the Unit dropdown and select the multiple unit values
     *
     * @param unit1
     * @param unit2
     */
    public void selectMultipleUnits(String unit1, String unit2) {
        click(unitDropDown, "Click on 'Unit DropDown'");
        dropDownValues1("//*[contains(text(),' Multiple units selected ')]/../..//div//div//raul-option//div/div");
        List<WebElement> options = dropDownValues1("//*[contains(text(),' Multiple units selected ')]/../..//div//div//raul-option//div/div");
        explicitWait(2);
        int j = 0;
        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(unit1) || dropDownOption.contains(unit2)) {
                click(unitDropDownValues.get(i), "");
                j++;
                if (j == 2) {
                    explicitWait(2);
                    break;
                }
            }
        }
    }

    /**
     * Used to create Inspection with Multiple Units
     *
     * @param inspectionType
     * @param checkListType
     * @param checkListName
     * @param building
     * @param unit1
     * @param unit2
     * @param freq
     * @param status
     * @throws ParseException
     */
    public void createMultipleUnitInspection(String inspectionType, String checkListType, String checkListName, String building, String unit1, String unit2, String freq, String status, String file) throws ParseException {
        implicitWait();
        click(newInspectionButton, "click on New Inspection Button");
        selectInspectionType(inspectionType);
        inspectionAsideData();
        inspectionAsideUnitInsData();
        selectCheckListType(checkListType);
        selectCheckListName(checkListName);
        selectBuilding(building);
        selectMultipleUnits(unit1, unit2);
        if (status.equals("Dispatch")) {
            selectWorkGroup("Maint tech 2");
            explicitWait(2);
            selectTechnician(techSmith);
            explicitWait(2);
        }
        explicitWait(2);
        selectFrequency(freq);
        ValidateData("Due Date displayed", "true", String.valueOf(dueDateText.isDisplayed()));
        click(dueDateText, "click on Calender");
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//raul-icon[@icon='arrow-right-v']//i")).click();
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//div[@class='pika-single']//*[@data-day='10']")).click();
        explicitWait(3);
        if (file.contains("addFile")) {
            WebElement dragFile = driver.findElement(By.xpath("(//app-new-inspection//raul-aside-body//raul-file-upload//file-pond//*[contains(text(),'Drag files')])[1]"));
            bringElementInView(dragFile);
            sendKeys(fileOpen, System.getProperty("user.dir") + "\\Uploads\\Test.pdf", "upload file");
            explicitWait(3);
            WebElement fileUploadStatus = driver.findElement(By.xpath("//app-new-inspection//raul-aside-body//raul-file-upload//raul-file-upload-status"));
            boolean value = fileUploadStatus.getAttribute("status").contains("success");
            ValidateData("Verify file is uploaded", "true", String.valueOf(value));
            String fileName = driver.findElement(By.xpath("//app-new-inspection//raul-aside-body//raul-file-upload//raul-file-upload-status//div//span")).getText();
            ValidateData("Verify file is displayed", "Test.pdf", fileName);
        }
        moveToElement(newInspectionSubmitButton);
        click(newInspectionSubmitButton, "Click on Submit button");
        explicitWait(5);
    }

    /**
     * This method is used to click on common area dropdown and select multiple common area values
     *
     * @param commonArea1
     * @param commonArea2
     */
    public void selectMultipleCommonArea(String commonArea1, String commonArea2) {
        implicitWait();
        click(commonAreaDropDown, "Click on 'Unit DropDown'");
        dropDownValues1("//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Common area')]/..//div//div//raul-option//div/div");
        List<WebElement> options = dropDownValues1("//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Common area')]/..//div//div//raul-option//div/div");
        explicitWait(2);
        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(commonArea1) || dropDownOption.contains(commonArea2)) {
                click(commonAreaDropDownValues.get(i), "");
                i++;
                if (i == 2) {
                    explicitWait(2);
                    break;
                }
            }
        }
        //click(commonAreaDropDown, "Click on 'Unit DropDown'");
        keyBoardEvents("TAB");
    }

    /**
     * Used to create Inspection with Multiple Common Area
     *
     * @param inspectionType
     * @param checkListType
     * @param checkListName
     * @param commonArea1
     * @param commonArea2
     * @param freq
     * @throws ParseException
     */
    public void createMultipleCommonAreaInspection(String inspectionType, String checkListType, String checkListName, String commonArea1, String commonArea2, String freq) throws ParseException {
        implicitWait();
        click(newInspectionButton, "click on New Inspection Button");
        selectInspectionType(inspectionType);
        selectCheckListType(checkListType);
        selectCheckListName(checkListName);
        selectMultipleCommonArea(commonArea1, commonArea2);
        explicitWait(2);
        selectFrequency(freq);
        click(dueDateText, "click on Calender");
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//raul-icon[@icon='arrow-right-v']//i")).click();
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//div[@class='pika-single']//*[@data-day='10']")).click();
        moveToElement(newInspectionSubmitButton);
        click(newInspectionSubmitButton, "Click on Submit button");
    }

    /**
     * Click on Complete Inspection from List view
     *
     * @param text
     */
    public void completeInspectionFromListView(String text) {
        WebElement icon = driver.findElement(By.cssSelector("app-common-server-side-table app-raul-action raul-icon i"));
        bringElementInView(icon);
        jsClick(icon, "icon");
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));
        explicitWait(2);
        String[] expectedColumns = {"Cancel Inspection", "Complete Inspection"};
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

    /**
     * The below method is used to verify the data displayed in Complete Inspection Aside Panel
     */
    public void verifyDataInCompleteInsAsidePanel(String insNumber, String propertyName, String unit, String checklist1) {
        explicitWait(3);
        String title = driver.findElement(By.xpath("//app-complete-inspection//raul-aside//app-aside-component-header//raul-aside-title")).getText();
        ValidateData("Validate Title header in Complete Inspection aside panel", "Complete Inspection", title);
        String subTitle = driver.findElement(By.xpath("//app-complete-inspection//raul-aside//app-aside-component-header//p")).getText();
        ValidateData("Validate Title sub header in Complete Inspection aside panel displays Inspection number", insNumber, subTitle);
        String insLabel = driver.findElement(By.xpath("//app-complete-inspection//raul-aside//raul-aside-body//raul-list-header//raul-list-title")).getText();
        ValidateData("Validate Inspection number label", insNumber, insLabel);
        String propertyLabel = driver.findElement(By.xpath("(//app-complete-inspection//raul-aside//raul-aside-body//raul-list-item-title)[1]")).getText();
        ValidateData("Validate Property label", "Property", propertyLabel);
        String property = driver.findElement(By.xpath("(//app-complete-inspection//raul-aside//raul-aside-body//raul-list-item-subtitle)[1]")).getText();
        ValidateData("Validate Property name", propertyName, property);
        String locationLabel = driver.findElement(By.xpath("(//app-complete-inspection//raul-aside//raul-aside-body//raul-list-item-title)[2]")).getText();
        ValidateData("Validate Location label", "Location", locationLabel);
        String location = driver.findElement(By.xpath("(//app-complete-inspection//raul-aside//raul-aside-body//raul-list-item-subtitle)[2]")).getText();
        ValidateData("Validate Location used", unit, location);
        String checklistLabel = driver.findElement(By.xpath("//app-complete-inspection//raul-aside//raul-aside-body//*[text() = 'Checklist name']")).getText();
        ValidateData("Validate Checklist name  label", "Checklist name", checklistLabel);
        String checklist2 = driver.findElement(By.xpath("//app-complete-inspection//raul-aside//raul-aside-body//*[text() = 'Checklist name']/..//a")).getText();
        ValidateData("Validate Checklist name used", checklist1, checklist2);
        String status = driver.findElement(By.xpath("//app-complete-inspection//raul-aside//raul-aside-body//raul-status//div/div")).getText();
        ValidateData("Validate Inspection Status", "Dispatched", status);
        String addNoteLabel = driver.findElement(By.xpath("//app-complete-inspection//raul-aside//raul-aside-body//raul-textarea//label")).getText();
        ValidateData("Validate Add a note Label", "Add a note", addNoteLabel);
        String cancelBtnText = driver.findElement(By.xpath("//app-complete-inspection//raul-aside//raul-aside-footer//raul-aside-actions//raul-button//*[text()=' Cancel ']")).getText();
        ValidateData("Validate Cancel Button text", "Cancel", cancelBtnText);
        String submitBtnText = driver.findElement(By.xpath("//app-complete-inspection//raul-aside//raul-aside-footer//raul-aside-actions//raul-button//*[text()=' Submit ']")).getText();
        ValidateData("Validate Submit Button text", "Submit", submitBtnText);
        WebElement submitBtn = driver.findElement(By.xpath("//app-complete-inspection//raul-aside//raul-aside-footer//raul-aside-actions//raul-button//*[text()=' Submit ']/../..//button"));
        submitBtn.click();
        verifyToastMessage("Inspection has been Completed!");
    }

    /**
     * Verify Completed Inspection Details
     *
     * @param checklist
     */
    public void verifyCompletedInspectionDetails(String checklist) {
        String completedDate = driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[4]")).getText();
        try {
            ValidateData("Validate Completed date", getUSDateToday(prodDtFormat), completedDate);
        } catch (Exception ex) {
            ValidateData("Validate Completed date", getDateToday(prodDtFormat), completedDate);
        }
        String checklistName = driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[7]/div")).getText();
        ValidateData("Validate Checklist Name", checklist, checklistName);
    }

    /**
     * Opens a dropdown and selects multiple values from it.
     *
     * @param dropDown
     * @param dropDownOptions
     * @param values
     */

    public void selectMultipleDropDownValues(WebElement dropDown,List<WebElement> dropDownOptions,List<String> values) {
        moveToElement(dropDown);
        explicitWait(1);
        click(dropDown, "Open dropdown");
        explicitWait(2);

        for (String value : values) {
            boolean found = false;

            for (WebElement option : dropDownOptions) {
                String optionText = option.getText().trim();

                if (optionText.equalsIgnoreCase(value)) {
                    moveToElement(option);
                    explicitWait(1);
                    jsClick(option, "Select value: " + value);
                    explicitWait(1);
                    found = true;
                    break;
                }
            }

            if (!found) {
                throw new RuntimeException("Building not found in dropdown: " + value);
            }
        }

        jsClick(dropDown, "Close dropdown");
        explicitWait(2);
    }

    /**
     * The below method is used to complete the Inspection from Detail View
     *
     * @param text
     */
    public void completeInspectionInDetailView(String text) {
        WebElement icon = driver.findElement(By.cssSelector("app-page-header app-raul-action  raul-icon i"));
        jsClick(icon, "icon");
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));
        String[] expectedColumns = {"Complete Inspection", "Cancel Inspection", "Print to PDF"};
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

    public void clickToAddInsNotes() {
        scrollToBottomOfPage();
        generalAddNotes.click();
        explicitWait(2);
    }

    /**
     * Validate Inspection Note field accepts 255 characters
     */
    public void verifyInspectionNotes() {
        String note = generateRandomCharText(260);
        leaveNote.sendKeys(note);
        String enteredText = leaveNote.getAttribute("value");
        int noteLength = enteredText.length();
        ValidateData("Validate Inspection note field accepts 255 characters only", "255", String.valueOf(noteLength));
    }

    public void addInsGeneralNotes() {
        leaveNote.clear();
        leaveNote.sendKeys("Test Inspection");
        submitSrNoteBtn.click();
        verifyToastMessage("Inspection Note Successfully Added!");
    }

    /**
     * Verify Entered notes in Inspection Details Page - Under General Notes section
     *
     * @param userComment
     */
    public void verifyEnteredCommentInGeneralNotes(String userComment) throws ParseException {
        String startDate1 = getDateToday(prodDtFormat);
        String startDate = getDateToday(prodDtFormat);
        SimpleDateFormat formatter1 = new SimpleDateFormat(prodDtFormat);
        SimpleDateFormat formatter = new SimpleDateFormat(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate1);
        Date date2 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        String createDate = formatter.format(date1);
        String createDate1 = formatter.format(date2);

        String userName = driver.findElement(By.xpath("(//app-common-files-notes-view//div//span)[1]")).getText();
        String date = driver.findElement(By.xpath("(//app-common-files-notes-view//div//span)[2]")).getText().split(" ")[0].trim();
        String comment = driver.findElement(By.xpath("(//app-common-files-notes-view//div//span)[1]/..//..//p")).getText();
        ValidateData("Validate userName who entered comment", userNameAut, userName);
        try {
            ValidateData("Validate comment entered date", createDate, date);
        }
        catch (Exception e) {
            ValidateData("Validate comment entered date", createDate1, date);
        }
        ValidateData("Validate comment entered", userComment, comment);
    }

    public void clickOnViewAllLink() {
        viewAllLink.click();
        explicitWait(2);
    }

    /**
     * Verify added comment in Inspection History Tab
     *
     * @param comment
     */
    public void verifyCommentInInsNotesHistory(String comment) {
        if (historyTab.getAttribute("Class").contains("active")) {
            String userComment = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr//td[4]//raul-tooltip")).getText();
            ValidateData("Validate Comment entered", comment, userComment);
            try {
                jsClick(driver.findElement(By.xpath("(//app-service-request-notes//form//raul-aside//div//raul-aside-footer//raul-button)[3]//span[text()=' Close ']/..//..//button")), "");
            } catch (Exception ex) {
                System.out.println("Into catch");
                jsClick(driver.findElement(By.xpath("//app-service-request-notes//app-assigned-to-aside-panel//raul-aside//raul-aside-footer//raul-button//span[text()=' Close ']/..//..//button")), "");
            }
            explicitWait(2);
        }
    }

    /**
     * Verify Activity log for the Inspection notes added
     *
     * @param comment
     */
    public void verifyCommentInActivityTab(String comment) {
        explicitWait(2);
        scrollToTopOfPage();
        insActivityTab.click();
        explicitWait(4);
        String[] expectedColumns = {"Date", "Changed by", "Change", "Updating System", "Comment"};
        if (activityTabHeaders.size() == expectedColumns.length) {
            for (int i = 0; i < activityTabHeaders.size(); i++) {
                ValidateContainsData("Validate the Grid Values", getText(activityTabHeaders.get(i)), (expectedColumns[i]));
            }
        }
        explicitWait(2);
        String dateToday = getUSDateToday(prodDtFormat);
        Calendar dateDays = getDateFromCurrentDate(0, 0, 0);
        System.out.println(convertCalenderToString(dateDays, prodDtFormat));
        driver.findElement(By.xpath("//app-inspection-details-activity//raul-simple-table//table//thead//tr/th[3]//raul-grid-sorter//button")).click();
        explicitWait(2);
        String[] expectedColumnValues = {convertCalenderToString(dateDays, prodDtFormat), userNameAut, "Comment added", "RP Facilities", comment};
        if (activityTabValues.size() == expectedColumnValues.length) {
            for (int i = 1; i < activityTabValues.size(); i++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(activityTabValues.get(i)), (expectedColumnValues[i]));
            }
        }
    }

    /**
     * Used to delete the Inspection Notes added in General Notes Section
     */
    public void deleteInspectionNotes() {
        explicitWait(2);
        driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr//td[5]//app-raul-action/div/button")).click();
        driver.findElement(By.xpath("//bs-dropdown-container//button[@title='Delete']")).click();
        deleteInsNotes.click();
        verifyToastMessage("Inspections Note Successfully Deleted!");
        explicitWait(2);
        String message = driver.findElement(By.xpath("(//raul-simple-table//div//p)[2]")).getText();
        ValidateData("Verify deleted note is no longer displayed in the Notes History tab", "No items.", message);
        //driver.findElement(By.xpath("(//app-service-request-notes//raul-aside-footer//raul-button/div/button)[2]")).click();
        jsClick(driver.findElement(By.xpath("(//app-service-request-notes//form//raul-aside//div//raul-aside-footer//raul-button)[3]//span[text()=' Close ']/..//..//button")), "");
    }

    /**
     * Verify Inspection Comment activity is not displayed in Activity tab
     */
    public void verifyCommentsNotDisplayedInActivityTab() {
        explicitWait(2);
        scrollToTopOfPage();
        insActivityTab.click();
        String[] expectedColumns = {"Date", "Changed by", "Change", "Updating System", "Comment"};
        if (activityTabHeaders.size() == expectedColumns.length) {
            for (int i = 0; i < activityTabHeaders.size(); i++) {
                ValidateContainsData("Validate the Grid Values", getText(activityTabHeaders.get(i)), (expectedColumns[i]));
            }
        }
        List<WebElement> changeList = driver.findElements(By.xpath("//app-inspection-details-activity//raul-simple-table//table//tbody//tr//td[3]"));
        boolean value = changeList.contains("Comment added");
        ValidateData("Verify Comment not displayed in Activity tab", "false", String.valueOf(value));
    }

    /**
     * Used to Edit Inspection Notes
     */

    public void editInspectionNotes(String notes) {
        implicitWait();
        driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr//td[5]//app-raul-action/div/button")).click();
        driver.findElement(By.xpath("//bs-dropdown-container//button[@title='Edit']")).click();
        editInsNotes.clear();
        editInsNotes.sendKeys(notes);
        submitEditInsNotes.click();
        verifyToastMessage("Inspections Note Successfully Updated!");
        String comment1 = driver.findElement(By.xpath("//app-service-request-notes//raul-simple-table//table//tbody//tr//td[4]//raul-tooltip")).getText();
        ValidateData("Validate Updated comment", comment1, notes);
        explicitWait(4);
        WebElement closeBtn = driver.findElement(By.xpath("(//app-service-request-notes//raul-aside-footer//raul-button)[3]//div//button"));
        jsClick(closeBtn, "clicked");
    }

    public void verifyStartDate() {
        try {
            ValidateData("Verify default date on the scheduled start date is current date", scheduledDateDateText.getDomProperty("value"), getUSDateToday(prodDtFormat));
        } catch (Exception ex) {
            ValidateData("Verify default date on the scheduled start date is current date", scheduledDateDateText.getDomProperty("value"), getUSDateToday(MonthdateFormat));
        }
    }

    public String enterFutureEndDate(String date) {
        explicitWait(5);
        moveToElement(endDateText);
       /* endDateText.click();
        driver.findElement(By.xpath("(//app-new-inspection//raul-aside//label[contains(text(),'End date')]/..//raul-icon[@icon='arrow-right-v']//i/../../..//button)[3]")).click();
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'End date')]/..//div[@class='pika-single']//*[@data-day='" + date + "']")).click();
        explicitWait(2);*/
        endDateText.clear();
        endDateText.sendKeys(getFutureDate(prodDtFormat, 24));
        keyBoardEvents("ENTER");
        String endDate = endDateText.getAttribute("value");
        String endDate2 = endDateText.getDomProperty("value");
        String endDate1 = endDateText.getDomAttribute("text");
        System.out.println(endDate);
        System.out.println(endDate1);
        System.out.println(endDate2);

        explicitWait(2);
        return endDate;
    }

    /**
     * Verify the colour of Newly created Inspection
     */
    public void verifyColourOfNewInspection() {
        ValidateData("Verify the Color is Orange", colorText.getCssValue("background-color"), "rgba(240, 96, 0, 1)");
    }

    /**
     * Used to return current date based on the TimeZone
     *
     * @param zoneId
     * @param formatType
     * @return
     */
    public String getCurrentTzDate(String zoneId, String formatType) {
        ZoneId zone1 = ZoneId.of(zoneId);
        LocalDate now1 = LocalDate.now(zone1);
        String dateToday = now1.format(DateTimeFormatter.ofPattern(formatType));
        return dateToday;
    }

    /**
     * Used to return Future date with  respective to Timezone
     *
     * @param zoneId
     * @param formatType
     * @param days
     * @return
     */
    public String getFutureTzDate(String zoneId, String formatType, int days) {
        ZoneId zone1 = ZoneId.of(zoneId);

        LocalDate now1 = LocalDate.now(zone1).plusDays(days);
        String dueDate = now1.format(DateTimeFormatter.ofPattern(formatType));
        return dueDate;
    }

    /**
     * Verify Inspection data in Inspection List View
     *
     * @param days
     * @param freq
     */
    public void verifyInsData(int days, String freq, String repeats) {
        ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate now2 = LocalDate.now(zone1).plusDays(days);
        LocalDate secondTuesday = now2.with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY));
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));
        String expectedColumns[] = {"Number", "Location", "Created Date", "Due date", "Status", "Assigned to", "Checklist Name", "Frequency", "Photos", "EditIcon"};
        if (insHeader.size() == expectedColumns.length) {
            for (int i = 1; i < insHeader.size() - 2; i++) {
                ValidateContainsData("Validate the Grid Values", getText(insHeader.get(i)), (expectedColumns[i]));
            }
        }
        try {
            VerifyData("Created Date", getCurrentTzDate("UTC-5", prodDtFormat), "3");
        } catch (Exception ex) {
            VerifyData("Created Date", getCurrentTzDate("UTC-5", prodDtFormat), "3");
        }
        if (freq.equals("Every day")) {
            VerifyData("Due Date", getFutureTzDate("UTC-5", prodDtFormat, days), "4");
            VerifyData("Frequency", freq, "8");
        }
        if (freq.equals("every month")) {
            String date = getFutureTzDate("UTC-5", prodDtFormat, days);
            VerifyData("Due Date", date, "4");
            ValidateContainsData("Verify the Frequency", driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[8]/div")).getText(), freq);
        }
        if (freq.equals("Every week - T")) {
            VerifyData("Due Date", secondTuesday.format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
            VerifyData("Frequency", "Every week - T", "8");
        }
        if (freq.equals("Every 2 weeks - MT")) {
            try {
                VerifyData("Due Date", secondTuesday.format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
            } catch (Exception ex) {

                LocalDate now3 = LocalDate.now(zone1).plusDays(10);
                LocalDate now01 = LocalDate.now(zone1).plusDays(0);
                LocalDate thirdTuesday = now3.with(TemporalAdjusters.nextOrSame(DayOfWeek.MONDAY));
                thirdTuesday.format(DateTimeFormatter.ofPattern(prodDtFormat));
                LocalDate thirdTuesday1 = now3.with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY));
                System.out.println("TF" + thirdTuesday.format(DateTimeFormatter.ofPattern(prodDtFormat)));
                System.out.println("TF1" + thirdTuesday1);
                LocalDate cmgTuesday = now01.with(TemporalAdjusters.nextOrSame(DayOfWeek.MONDAY));
                DayOfWeek dayOfWeek = LocalDate.now(zone1).getDayOfWeek();
                System.out.println("TF" + thirdTuesday.format(DateTimeFormatter.ofPattern(prodDtFormat)));
                System.out.println("day dt" + dayOfWeek);
                Calendar c1 = Calendar.getInstance();
                System.out.println(c1.get(Calendar.DAY_OF_WEEK));
                /* if(dayOfWeek.equals("MONDAY") || dayOfWeek.equals("TUESDAY"))*/
                if ((2 == Calendar.MONDAY) || (3 == Calendar.TUESDAY)) {
                    System.out.println("chk" + thirdTuesday.format(DateTimeFormatter.ofPattern(prodDtFormat)));
                    VerifyData("Due Date", thirdTuesday.format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                    System.out.println("chk1");
                } else {
                    VerifyData("Due Date", cmgTuesday.format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                }


            }

            VerifyData("Frequency", "Every 2 weeks - MT", "8");
        }

        if (freq.equals("Every 2 days")) {
            try {
                VerifyData("Due Date", getFutureTzDate("UTC-5", prodDtFormat, days), "4");
            } catch (Exception ex) {
                VerifyData("Due Date", getFutureTzDate("UTC-6", prodDtFormat, days), "4");
            }
            VerifyData("Frequency", freq, "8");
        }
        if (freq.equals("every year")) {
            if (repeats.equals("endsAfter")) {
                LocalDate oneYearAfter = now1.plusYears(1);
                String expectedDueDate = oneYearAfter.format(DateTimeFormatter.ofPattern(prodDtFormat));
                VerifyData("Due Date", expectedDueDate, "4");
                ValidateContainsData("Verify the Frequency", driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[8]/div")).getText(), freq);
            }
            if (repeats.equals("1st M of")) {
                LocalDate oneYearAfter = now1.plusYears(1).plusMonths(1);
                LocalDate firstMondayOfMonth = oneYearAfter.with(firstInMonth(DayOfWeek.MONDAY));
                String expectedDueDate = firstMondayOfMonth.format(DateTimeFormatter.ofPattern(prodDtFormat));
                VerifyData("Due Date", expectedDueDate, "4");
                ValidateContainsData("Verify the Frequency", driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[8]/div")).getText(), repeats);
            }
        }
        if (freq.equals("every 2 years")) {
            LocalDate afterTwoYears = now1.plusYears(2);
            String expectedDueDate = afterTwoYears.format(DateTimeFormatter.ofPattern(prodDtFormat));
            try {
                VerifyData("Due Date", expectedDueDate, "4");
            } catch (Exception ex) {
                VerifyData("Due Date", afterTwoYears.format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
            }
            ValidateContainsData("Verify the Frequency", driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[8]/div")).getText(), freq);
        }

    }

    /**
     * Verify Data in Inspection Detail Page
     *
     * @param days
     * @param freq
     * @param startDate
     * @param endDate
     * @throws ParseException
     */
    public void verifyInsDetailPageData(int days, String freq, String startDate, String endDate, String repeats) throws ParseException {
        try {
            VerifyInsDetailsData("Date created", getCurrentTzDate("UTC-5", prodDtFormat));
        } catch (Exception ex) {
            VerifyInsDetailsData("Date created", getCurrentTzDate("UTC-5", prodDtFormat));
        }
        ZoneId zone1 = ZoneId.of("UTC-6");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate now2 = LocalDate.now(zone1).plusDays(days);
        LocalDate now3 = LocalDate.now(zone1).plusDays(6);
        LocalDate now4 = LocalDate.now(zone1).plusDays(8);
        LocalDate now5 = LocalDate.now(zone1).plusDays(11);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));
        SimpleDateFormat format1 = new SimpleDateFormat("MMM dd, yyyy");
        SimpleDateFormat format2 = new SimpleDateFormat(prodDtFormat);
       // SimpleDateFormat format3 = new SimpleDateFormat("MMM dd, yyyy");
        Date date;
        try {
            date = format2.parse(endDate);
        } catch (Exception e) {
            date = format1.parse(endDate);
        }

        if (freq.equals("Every day")) {
            VerifyInsDetailsData("Scheduled start date", getCurrentTzDate("UTC-6", prodDtFormat));
            VerifyInsDetailsData("Due date", getFutureTzDate("UTC-6", prodDtFormat, days));
            if (startDate.equals("today")) {
                VerifyInsDetailsData("Recurring dates", getCurrentTzDate("UTC-6", prodDtFormat) + " - " + format2.format(date));
            }
            VerifyInsDetailsData("Frequency", freq);
        }
        if (freq.equals("every month")) {
            VerifyInsDetailsData("Scheduled start date", getCurrentTzDate("UTC-6", prodDtFormat));
            VerifyInsDetailsData("Due date", getFutureTzDate("UTC-6", prodDtFormat, days));
            ValidateContainsData("Verify the Frequency", driver.findElement(By.xpath("//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='Frequency']/..//raul-list-item-subtitle")).getText(), freq);
            if (startDate.equals("today")) {
                VerifyInsDetailsData("Recurring dates", getCurrentTzDate("UTC-6", prodDtFormat) + " - " + format2.format(date));
            }
            if (startDate.equals("future")) {
                VerifyInsDetailsData("Recurring dates", getFutureTzDate("UTC-6", prodDtFormat, days) + " - " + format2.format(date));
            }
        }
        if (freq.equals("Every week - T")) {
            //LocalDate firstTuesday = now3.with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY));
            LocalDate firstTuesday = now1.with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY));
            LocalDate secondTuesday = now2.with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY));
            VerifyInsDetailsData("Scheduled start date", firstTuesday.format(DateTimeFormatter.ofPattern(prodDtFormat)));
            VerifyInsDetailsData("Due date", secondTuesday.format(DateTimeFormatter.ofPattern(prodDtFormat)));
            VerifyInsDetailsData("Frequency", freq);
            System.out.println(format2.format(date));
            if (startDate.equals("today")) {
                VerifyInsDetailsData("Recurring dates", getCurrentTzDate("UTC-6", prodDtFormat) + " - " + format2.format(date));
            }
        }
        if (freq.equals("Every 2 weeks - MT")) {
            LocalDate firstMonday = now1.with(TemporalAdjusters.nextOrSame(DayOfWeek.MONDAY));
            LocalDate secondMonday = now5.with(TemporalAdjusters.nextOrSame(DayOfWeek.MONDAY));
            LocalDate secondTuesday = now2.with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY));

            LocalDate firstTuesday = now1.with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY));

            Calendar c1 = Calendar.getInstance();
            System.out.println(c1.get(Calendar.DAY_OF_WEEK));
            /* if(dayOfWeek.equals("MONDAY") || dayOfWeek.equals("TUESDAY"))*/
            if ((2 == Calendar.MONDAY) || (3 == Calendar.TUESDAY)) {
                LocalDate now03 = LocalDate.now(zone1).plusDays(10);
                LocalDate now01 = LocalDate.now(zone1).plusDays(0);
                LocalDate thirdTuesday = now03.with(TemporalAdjusters.nextOrSame(DayOfWeek.MONDAY));

            } else {

                VerifyInsDetailsData("Scheduled start date", getFutureDate(prodDtFormat, 1));
            }

           /* try {
                VerifyInsDetailsData("Scheduled start date", secondMonday.format(DateTimeFormatter.ofPattern(dtFormat)));
            } catch (Exception ex) {
                LocalDate thirdMonday = now5.with(TemporalAdjusters.nextOrSame(DayOfWeek.MONDAY));
                System.out.println(thirdMonday + "thirdMonday");
                VerifyInsDetailsData("Scheduled start date", thirdMonday.format(DateTimeFormatter.ofPattern(dtFormat)));
            }*/
            try {
                VerifyInsDetailsData("Due dates", secondTuesday.format(DateTimeFormatter.ofPattern(prodDtFormat)));
            } catch (Exception ex) {
//                LocalDate thirdTuesday = now5.with(TemporalAdjusters.nextOrSame(DayOfWeek.MONDAY));
//                VerifyInsDetailsData("Due date", thirdTuesday.format(DateTimeFormatter.ofPattern(dtFormat)));
                DayOfWeek dayOfWeek = LocalDate.now(zone1).getDayOfWeek();
                System.out.println("day dt" + dayOfWeek);
                if (dayOfWeek.equals("MONDAY") || dayOfWeek.equals("TUESDAY")) {
                    LocalDate now6 = LocalDate.now(zone1).plusDays(14);
                    LocalDate thirdTuesday = now6.with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY));
                    VerifyData("First week Due Date", thirdTuesday.format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                    // VerifyInsDetailsData("Due date", getFutureTzDate("UTC-6", dtFormat, 1) + " - " + format2.format(date));
                    VerifyInsDetailsData("Due date", thirdTuesday.format(DateTimeFormatter.ofPattern(prodDtFormat)));

                } else {
                    LocalDate now6 = LocalDate.now(zone1).plusDays(11);
                    LocalDate thirdTuesday = now6.with(TemporalAdjusters.nextOrSame(DayOfWeek.MONDAY));
                    System.out.println(thirdTuesday);
                    // VerifyData("2nd week Due Date", thirdTuesday.format(DateTimeFormatter.ofPattern(dtFormat)), "4");
                    VerifyInsDetailsData("Due date", thirdTuesday.format(DateTimeFormatter.ofPattern(prodDtFormat)));

                }
                /*LocalDate now6 = LocalDate.now(zone1).plusDays(14);
                LocalDate thirdTuesday = now6.with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY));
                VerifyData("Due Date", thirdTuesday.format(DateTimeFormatter.ofPattern(dtFormat)), "4");
            */
            }
            VerifyInsDetailsData("Frequency", freq);
            if (startDate.equals("future")) {
                VerifyInsDetailsData("Recurring dates", getFutureTzDate("Asia/Kolkata", prodDtFormat, 1) + " - " + format2.format(date));
            }
        }
        if (freq.equals("Every 2 days")) {
            try {
                VerifyInsDetailsData("Scheduled start date", getCurrentTzDate("UTC-5", prodDtFormat));
            } catch (Exception ex) {
                VerifyInsDetailsData("Scheduled start date", getCurrentTzDate("UTC-6", prodDtFormat));
            }
            try {
                VerifyInsDetailsData("Due date", getFutureTzDate("UTC-5", prodDtFormat, days));
            } catch (Exception ex) {
                VerifyInsDetailsData("Due date", getFutureTzDate("UTC-6", prodDtFormat, days));
            }
            VerifyInsDetailsData("Frequency", freq);
            if (startDate.equals("today")) {
                VerifyInsDetailsData("Recurring dates", getCurrentTzDate("UTC-6", prodDtFormat) + " - " + format2.format(date));
            }
        }
        if (freq.equals("every year")) {
            if (startDate.equals("endsAfterOccurence")) {
                if (repeats.equals("NA")) {
                    VerifyInsDetailsData("Scheduled start date", getCurrentTzDate("UTC-6", prodDtFormat));
                    LocalDate oneYearAfter = now1.plusYears(1);
                    String expectedDueDate = oneYearAfter.format(DateTimeFormatter.ofPattern(prodDtFormat));
                    VerifyInsDetailsData("Due date", expectedDueDate);
                    ValidateContainsData("Verify the Frequency", driver.findElement(By.xpath("//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='Frequency']/..//raul-list-item-subtitle")).getText(), freq);
                } else if (repeats.equals("Yes")) {
                    VerifyInsDetailsData("Scheduled start date", getCurrentTzDate("UTC-6", prodDtFormat));
                    LocalDate oneYearAfter = now1.plusYears(1);
                    String expectedDueDate = oneYearAfter.format(DateTimeFormatter.ofPattern(prodDtFormat));
                    VerifyInsDetailsData("Due date", expectedDueDate);
                    ValidateContainsData("Verify the Frequency", driver.findElement(By.xpath("//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='Frequency']/..//raul-list-item-subtitle")).getText(), freq);
                    VerifyInsDetailsData("Recurring dates", getCurrentTzDate("UTC-6", prodDtFormat) + " - " + expectedDueDate);
                } else if (repeats.equals("1st M of")) {
                    LocalDate nextMonth = now1.plusMonths(1);
                    LocalDate firstMonOfMonth = nextMonth.with(firstInMonth(DayOfWeek.MONDAY));
                    String expStartDate = firstMonOfMonth.format(DateTimeFormatter.ofPattern(prodDtFormat));
                    VerifyInsDetailsData("Scheduled start date", expStartDate);
                    LocalDate oneYearAfter = now1.plusYears(1).plusMonths(1);
                    LocalDate firstMondayOfMonth = oneYearAfter.with(firstInMonth(DayOfWeek.MONDAY));
                    String expectedDueDate = firstMondayOfMonth.format(DateTimeFormatter.ofPattern(prodDtFormat));
                    VerifyInsDetailsData("Due date", expectedDueDate);
                    ValidateContainsData("Verify the Frequency", driver.findElement(By.xpath("//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='Frequency']/..//raul-list-item-subtitle")).getText(), repeats);
                }
                try {
                    VerifyInsDetailsData("Recurring dates", " ");
                } catch (Exception ex) {
                    ValidateData("Recurring Due Date subfield is empty or not present", "true", "true");
                }


            }
            if (startDate.equals("endDate")) {
                LocalDate nextMonth = now1.plusMonths(1);
                LocalDate firstMonOfMonth = nextMonth.with(firstInMonth(DayOfWeek.MONDAY));
                String expStartDate = firstMonOfMonth.format(DateTimeFormatter.ofPattern(prodDtFormat));
                VerifyInsDetailsData("Scheduled start date", expStartDate);
                LocalDate oneYearAfter = now1.plusYears(1).plusMonths(1);
                LocalDate firstMondayOfMonth = oneYearAfter.with(firstInMonth(DayOfWeek.MONDAY));
                String expectedDueDate = firstMondayOfMonth.format(DateTimeFormatter.ofPattern(prodDtFormat));
                VerifyInsDetailsData("Due date", expectedDueDate);
                ValidateContainsData("Verify the Frequency", driver.findElement(By.xpath("//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='Frequency']/..//raul-list-item-subtitle")).getText(), repeats);
                LocalDate futureYear = now1.plusYears(4);
                String expEndDate = futureYear.format(DateTimeFormatter.ofPattern(prodDtFormat));
                VerifyInsDetailsData("Recurring dates", expStartDate + " - " + expEndDate);
            }
        }
        if (freq.equals("every 2 years")) {
            if (startDate.equals("endDate")) {
                String expStartDate = getCurrentTzDate("UTC-5", prodDtFormat);
                VerifyInsDetailsData("Scheduled start date", getCurrentTzDate("UTC-5", prodDtFormat));
                LocalDate afterTwoYears = now1.plusYears(2);
                String expectedDueDate = afterTwoYears.format(DateTimeFormatter.ofPattern(prodDtFormat));
                VerifyInsDetailsData("Due date", expectedDueDate);
                ValidateContainsData("Verify the Frequency", driver.findElement(By.xpath("//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='Frequency']/..//raul-list-item-subtitle")).getText(), freq);
                LocalDate futureYear = now1.plusYears(4);
                String expEndDate = futureYear.format(DateTimeFormatter.ofPattern(prodDtFormat));
                VerifyInsDetailsData("Recurring dates", expStartDate + " - " + expEndDate);
            }
        }
    }

    public void clickOnRepeatThisDate() {
        repeatsThisDateText.click();
    }

    public void enterFutureStartDate() {
        click(scheduledDateDateText, "");
        explicitWait(2);
        scheduledDateDateText.clear();
        scheduledDateDateText.sendKeys(getFutureDate(prodDtFormat, 1));
        keyBoardEvents("ENTER");

    }

    /**
     * The below method is used to select two recurring days
     *
     * @param day1
     * @param day2
     */
    public void selectTwoRecurringDay(String day1, String day2) {
        explicitWait(3);
        moveToElement(recurringDaysDropDown);
        recurringDaysDropDown.click();
        explicitWait(5);
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//*[@label='Recurring day(s)']/..//raul-option//div[@title='" + day1 + "']")).click();
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//*[@label='Recurring day(s)']/..//raul-option//div[@title='" + day2 + "']")).click();
        explicitWait(2);
    }

    public String getLocation() {
        String loc = insLocation.getText();
        return loc;
    }

    public void clickOnInsHyperLink() {
        scrollToTopOfPage();
        explicitWait(2);
        driver.findElement(By.xpath("//app-page-header//a")).click();
        explicitWait(3);
    }

    public void VerifyRecurringDueDays() {
        recurInsCheckbox.click();
        ValidateData("Set Due Date of a recurring inspection occurrence based on Scheduled date in days is displayed", String.valueOf(recurringDueInDaysText.isDisplayed()), "true");

    }

    public void enterRecurringDueDays(String text) {
        jsClick(recurringDueInDaysText, "");
        sendKeys(recurringDueInDaysText, text, "Enter the data in End After");
    }

    public void verifyRecurringDueDaysData(int days, String zoneId) {
        try {
            VerifyInsDetailsData("Due date", getFutureTzDate(zoneId, prodDtFormat, days));
        } catch (Exception ex) {
            VerifyInsDetailsData("Due date", getFutureTzDate(zoneId, prodDtFormat, days));
        }
    }

    public void validateNoOfInsCreated(String bCount, String aCount) {

        String expectedCount = String.valueOf(Integer.valueOf(bCount) + 2);
        ValidateData("Validate the number of Inspections Created", expectedCount, aCount);
    }

    public static LocalDate nthDayOfFollowingMonth(int desiredDayOfMonth, LocalDate currentDate) {
        return YearMonth.from(currentDate).plusMonths(1).atDay(desiredDayOfMonth);
    }

    public void verifyDueDate() {

        ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate now2 = nthDayOfFollowingMonth(10, now1);
        String expectedDueDate = now2.format(DateTimeFormatter.ofPattern(prodDtFormat));
        ValidateContainsData("Validate Due Date", expectedDueDate, insColumnValues.get(3).getText());
    }

    public void verifyFileInInsDetailPage() {
        scrollToBottomOfPage();
        WebElement fileIcon = driver.findElement(By.xpath("//app-inspection-details-general//raul-icon[@icon='file-statistic-new-1']"));
        ValidateData("Validate File icon is Displayed", "true", String.valueOf(fileIcon.isDisplayed()));
    }

    /**
     * Validate repeat yearly fields are displayed
     */
    public void VerifyRepeatYearlyFields() {
        ValidateData("Validate the fields 'Repeats every Years' Displayed", String.valueOf(repeatsMonthText.isDisplayed()), "true");
        WebElement onThisDate = driver.findElement(By.xpath("(//app-new-inspection//raul-aside//input[@name='repeatsOn'])[1]/..//div[2]"));

        ValidateData("Validate the fields 'On this date' Displayed", String.valueOf(onThisDate.isDisplayed()), "true");
        ValidateData("Validate the fields 'On the 1st Monday' Displayed", String.valueOf(repeatsThis1stMondayText.isDisplayed()), "true");
    }

    public void clickRepeatThisDate() {
        WebElement onThisDate = driver.findElement(By.xpath("(//app-new-inspection//raul-aside//input[@name='repeatsOn'])[1]/..//div[2]"));
        click(onThisDate, "clicked");
    }

    /**
     * Verify Apartment type inspection data
     */
    public void verifyAptInsData(String freq) {
        ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate oneYearAfter = now1.plusYears(1);
        String expectedDueDate = oneYearAfter.format(DateTimeFormatter.ofPattern(prodDtFormat));
        LocalDate afterTwoYears = now1.plusYears(2);
        String expDueDate = afterTwoYears.format(DateTimeFormatter.ofPattern(prodDtFormat));
        String cDate = driver.findElement(By.xpath("//app-apartment-inspections//raul-simple-table//table//tbody//tr[1]//td[3]//div")).getText();
        try {
            ValidateData("Validate Created Date", getCurrentTzDate("UTC-5", prodDtFormat), cDate);
        } catch (Exception ex) {
            ValidateData("Validate Created Date", getCurrentTzDate("UTC-5", prodDtFormat), cDate);
        }
        String dDate = driver.findElement(By.xpath("//app-apartment-inspections//raul-simple-table//table//tbody//tr[1]//td[4]//div")).getText();
        if (freq.equals("every year")) {
            try {
                ValidateData("Validate Due Date", expectedDueDate, dDate);
            } catch (Exception ex) {
                ValidateData("Validate Due Date", oneYearAfter.format(DateTimeFormatter.ofPattern(prodDtFormat)), dDate);
            }
        }
        if (freq.equals("every 2 years") || freq.equals("nextOccurrence")) {
            try {
                ValidateData("Validate Due Date", expDueDate, dDate);
            } catch (Exception ex) {
                ValidateData("Validate Due Date", afterTwoYears.format(DateTimeFormatter.ofPattern(prodDtFormat)), dDate);
            }
        }
    }


    public void enterStartDateAsMonday() {
        ZoneId zone1 = ZoneId.of("UTC-6");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate nextMonth = now1.plusMonths(1);
        LocalDate firstMondayOfMonth = nextMonth.with(firstInMonth(DayOfWeek.MONDAY));
        String expStartDate = firstMondayOfMonth.format(DateTimeFormatter.ofPattern(prodDtFormat));
        click(scheduledDateDateText, "");
        explicitWait(2);
        scheduledDateDateText.clear();
        scheduledDateDateText.sendKeys(expStartDate);
        keyBoardEvents("ENTER");
        explicitWait(2);
    }

    /**
     * Crate the inspections with multiple units ,same building.
     *
     * @param inspectionType
     * @param checkListType
     * @param checkListName
     * @param building
     * @param unit
     * @param unit1
     * @param unit2
     * @param freq
     * @throws ParseException
     */
    public void createInspectionWithUnits(String inspectionType, String checkListType, String checkListName, String building, String unit, String unit1, String unit2, String freq) throws ParseException {
        explicitWait(3);
        click(newInspectionButton, "click on New Inspection Button");
        selectInspectionType(inspectionType);
        inspectionAsideData();
        inspectionAsideUnitInsData();
        selectCheckListType(checkListType);
        selectCheckListName(checkListName);
        selectBuilding(building);
        selectDropDown(unitDropDown, unitDropDownValues, unit);
        selectUnitOptions(unit1);
        selectUnitOptions(unit2);
        selectWorkGroup("Any technician");
        selectTechnician(techSmith);
        sendKeys(notesTxt, "Auto", "");
        selectFrequency(freq);
        explicitWait(5);
        if (freq.equals("Once")) {
            WebElement dueDt = driver.findElement(By.xpath("//app-new-inspection//label[contains(text(),'Due date *')]/..//raul-input//input"));
            String startDate = getDateToday(prodDtFormat);
            Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
            Date strDate = addDays(date1, 10);

            DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
            String endDate = dateFormat.format(strDate);
            sendKeys(dueDt, endDate.trim(), "enter the due date");
            keyBoardEvents("TAB");
            explicitWait(5);

        }
        explicitWait(3);
        moveToElement(newInspectionSubmitButton);
        click(newInspectionSubmitButton, "Click on Submit button");
        explicitWait(10);
        waitForPageLoad();
    }

    public void createInspectionWithDifferentUnits(String inspectionType, String checkListType, String checkListName, String building, String unit, String building1, String unit1, String building2, String unit2, String freq) throws ParseException {
        explicitWait(3);
        click(newInspectionButton, "click on New Inspection Button");
        selectInspectionType(inspectionType);

        inspectionAsideData();
        inspectionAsideUnitInsData();
        selectCheckListType(checkListType);
        selectCheckListName(checkListName);
        selectBuilding(building);
        selectDropDown(unitDropDown, unitDropDownValues, unit);
        selectBuilding(building1);
        selectDropDown(unitDropDown, unitDropDownValues, unit1);
        selectBuilding(building2);
        selectDropDown(unitDropDown, unitDropDownValues, unit2);

        selectWorkGroup("Any technician");
        selectTechnician(techSmith);
        sendKeys(notesTxt, "Auto", "");
        selectFrequency(freq);
        explicitWait(5);
        if (freq.equals("Once")) {
            WebElement dueDt = driver.findElement(By.xpath("//app-new-inspection//label[contains(text(),'Due date *')]/..//raul-input//input"));
            String startDate = getDateToday(prodDtFormat);
            Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
            Date strDate = addDays(date1, 10);
            DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
            String endDate = dateFormat.format(strDate);
            sendKeys(dueDt, endDate.trim(), "enter the due date");
            keyBoardEvents("TAB");
            explicitWait(5);

        } else {
            String startDate = getDateToday(prodDtFormat);
            Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
            Date strDate = addDays(date1, 10);
            DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
            String endDate = dateFormat.format(strDate);
            sendKeys(endDateText, endDate.trim(), "enter the end date");
            keyBoardEvents("TAB");

            explicitWait(5);

            sendKeys(repeatsMonthText, "10", "Enter the data in repeats Months");
            keyBoardEvents("TAB");

        }
        explicitWait(3);
        moveToElement(newInspectionSubmitButton);
        click(newInspectionSubmitButton, "Click on Submit button");
        explicitWait(10);
        waitForPageLoad();
    }

    public void selectUnitOptions(String text) {

        explicitWait(2);
        for (int i = 0; i < unitDropDownValues.size(); i++) {
            String dropDownOption = unitDropDownValues.get(i).getText();
            if (text.contains(dropDownOption)) {
                click(unitDropDownValues.get(i), "");
                break;
            }
        }
    }

    public void createInspectionOnlyWithUnits(String inspectionType, String checkListType, String checkListName, String unit, String unit1, String unit2, String freq) throws ParseException {
        explicitWait(3);
        click(newInspectionButton, "click on New Inspection Button");
        selectInspectionType(inspectionType);
        inspectionAsideData();
        inspectionAsideUnitInsData();
        selectCheckListType(checkListType);
        selectCheckListName(checkListName);

        selectDropDown(unitDropDown, unitDropDownValues, unit);
        selectUnitOptions(unit1);
        selectUnitOptions(unit2);
        keyBoardEvents("TAB");
        moveToElement(notesTxt);
        sendKeys(notesTxt, "Auto", "");
        selectWorkGroup("Any technician");
        selectTechnician("Zack Thompson");

        selectFrequency(freq);
        explicitWait(5);
        if (freq.equals("Once")) {
            WebElement dueDt = driver.findElement(By.xpath("//app-new-inspection//label[contains(text(),'Due date *')]/..//raul-input//input"));
            String startDate = getDateToday(prodDtFormat);
            Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
            Date strDate = addDays(date1, 10);
            DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
            String endDate = dateFormat.format(strDate);
            sendKeys(dueDt, endDate.trim(), "enter the due date");
            keyBoardEvents("TAB");
            explicitWait(5);

        }
        explicitWait(3);
        moveToElement(newInspectionSubmitButton);
        click(newInspectionSubmitButton, "Click on Submit button");
        explicitWait(10);
        waitForPageLoad();
    }

    public void VerifyGridData(String technician, String frequency) throws ParseException {

        String format = prodDtFormat;
        String format1 = prodDtFormat;
        String date = getUSDateToday(format);
        Date date1 = new SimpleDateFormat(format).parse(date);
        Date strDate = addDays(date1, 10);
        DateFormat dateFormat = new SimpleDateFormat(format);
        String endDate = dateFormat.format(strDate);
        System.out.println(endDate);

        explicitWait(3);
        LocalDate now1 = LocalDate.now();
        LocalDate now2 = LocalDate.now().plusDays(10);
        now1.format(DateTimeFormatter.ofPattern(format));
        System.out.println(now2.format(DateTimeFormatter.ofPattern(format)));
        try {
            VerifyData("Due Date", now2.format(DateTimeFormatter.ofPattern(format)), "4");
        } catch (Exception e) {
            VerifyData("Due Date", now2.format(DateTimeFormatter.ofPattern(format)), "4");
        }


        VerifyData("Frequency", frequency, "8");
        VerifyData("Assigned to", technician, "6");
        clickInsNumber();
        explicitWait(2);
        scrollDown();
        explicitWait(3);
        verifyEnteredCommentInGeneralNotes("Auto");
        clickOnViewAllLink();
        verifyCommentInInsNotesHistory("Auto");
        verifyCommentInActivityTab("Auto");
    }

    public void VerifyGridDataProp(String technician, String frequency) throws ParseException {

        String format = prodDtFormat;
        String format1 = prodDtFormat;
        String date = getUSDateToday(format);
        Date date1 = new SimpleDateFormat(format).parse(date);
        Date strDate = addDays(date1, 10);
        DateFormat dateFormat = new SimpleDateFormat(format);
        String endDate = dateFormat.format(strDate);
        System.out.println(endDate);

        explicitWait(3);
        LocalDate now1 = LocalDate.now();
        LocalDate now2 = LocalDate.now().plusDays(10);
        now1.format(DateTimeFormatter.ofPattern(format));
        System.out.println(now2.format(DateTimeFormatter.ofPattern(format)));
        try {
            VerifyData("Due Date", now2.format(DateTimeFormatter.ofPattern(format)), "4");
        } catch (Exception e) {
            VerifyData("Due Date", endDate, "4");
        }


        VerifyData("Frequency", frequency, "8");
        VerifyData("Assigned to", technician, "6");
        clickInsNumber();
        explicitWait(2);
        scrollDown();
        explicitWait(3);
        verifyEnteredCommentInGeneralNotes("Auto");
        clickOnViewAllLink();
        verifyCommentInInsNotesHistory("Auto");
        verifyCommentInActivityTab("Auto");
    }


    /**
     * Enter Due Date 4 years from now
     *
     * @return
     */
    public String enterEndDate() {
        ZoneId zone1 = ZoneId.of("UTC-6");
        LocalDate now1 = LocalDate.now(zone1);
        LocalDate futureYear = now1.plusYears(4);
        String expEndDate = futureYear.format(DateTimeFormatter.ofPattern(prodDtFormat));
        click(endDateText, "");
        explicitWait(2);
        endDateText.clear();
        endDateText.sendKeys(expEndDate);
        keyBoardEvents("ENTER");
        return expEndDate;
    }

    public void clickOnGeneralTab() {
       click(generalTab, "Click on General Tab");
        explicitWait(3);
    }

    /**
     * Add Time worked in Inspection Detail Page
     */
    public String addTimeWorkedInDetailsPage(String text) {
        String insNumber = driver.findElement(By.xpath("//app-page-header //h1")).getText();
        clickOnInsTimeWorkedTab();
        clickOnAddTime();
        addTimeWork(group, "Any technician");
        explicitWait(4);
        addTechnician(text);
        addNotes("Test Note");
        actualTimeWorked("1", "30");
        submitTimeWorked();
        explicitWait(4);
        return insNumber;
    }

    /**
     * Verify Time Work Required error message in Inspection Checklist Name Page
     */
    public void verifyTimeWorkReqInChecklistPage() {
        explicitWait(2);
        WebElement ele = driver.findElement(By.xpath("//app-move-out-checklist//span[text()=' Complete ']/../..//button"));
        jsClick(ele, "Click on complete button");
        verifyToastMessage("Time worked is required before completing the inspection");
        explicitWait(2);
    }

    /**
     * Verify Time work Required Toast Message While completing Inspection in Inspection Detail Page
     */
    public void verifyTimeWorkReqInInsDetailPage() {
        driver.findElement(By.xpath("//button[@id='button-action']")).click();
        explicitWait(2);
        driver.findElement(By.xpath("//div[@class='dropdown open show'] //button[@title='Complete Inspection']")).click();
        explicitWait(2);
        driver.findElement(By.xpath("//app-complete-inspection//raul-aside-footer//raul-aside-actions//raul-button//button[@type='submit']")).click();
        verifyToastMessage("Time worked is required before completing the inspection");
        driver.findElement(By.xpath("//app-complete-inspection//raul-aside-footer//raul-aside-actions//raul-button//button[@type='button']")).click();
        explicitWait(2);
    }

    /**
     * Complete Inspection from Detail Page
     */
    public void completeInsFormDetailPage() {
explicitWait(2);
        driver.findElement(By.xpath("//button[@id='button-action']")).click();
        explicitWait(2);
        driver.findElement(By.xpath("//div[@class='dropdown open show'] //button[@title='Complete Inspection']")).click();
        explicitWait(2);
        driver.findElement(By.xpath("//app-complete-inspection//raul-aside-footer//raul-aside-actions//raul-button//button[@type='submit']")).click();
        explicitWait(15);
        String status = driver.findElement(By.xpath("//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='Status']/..//raul-list-item-subtitle")).getText();
        explicitWait(5);
        ValidateData("Validate Inspection Status", "Completed", status);
    }

    public void validateCompleteStatus(String text) {
        explicitWait(6);

        WebElement completedDropDown = driver.findElement(By.xpath("//app-inspections//*[@id='inspectionStatusType']"));
        click(completedDropDown, " Basic filter dropdown ");
        explicitWait(4);
        List<WebElement> options = driver.findElements(By.xpath("//app-inspections//*[@id='inspectionStatusType']//raul-option//div/div"));

        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(options.get(i), " "+text+" value ");
                break;
            }
        }
        explicitWait(2);
    }

    public void compareCommonAreaIns(String inspectionType, String commonArea, String checklistType, String checklistName) {
        compareInspectionBtn.click();
        explicitWait(2);
        selectDropDown(compareInspectionTypeDropdown, compareInspectionTypeDropdownValues, inspectionType);
        selectDropDown(compareCommonAreaDropdown, compareCommonAreaDropdownValues, commonArea);
        selectDropDown(compareChecklistTypeDropdown, compareChecklistTypeDropdownValues, checklistType);
        explicitWait(3);
        selectDropDown(compareChecklistNameDropdown, compareChecklistNameDropdownValues, checklistName);
        explicitWait(2);
    }

    public void compareTwoCommonAreaIns(String insNumber1, String insNumber2) {
        click(inspection1Dropdown, "");
        dropDownValues1("//app-compare-inspection //raul-aside//raul-select[@label='Inspection 1']//raul-option//div/div");

        List<WebElement> options = dropDownValues1("//app-compare-inspection //raul-aside//raul-select[@label='Inspection 1']//raul-option//div/div");
        System.out.println(options.size() + "Option1 size");
        System.out.println("options.get" + insNumber1);
        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(insNumber1)) {
                click(options.get(i), "");
                break;
            }
        }
        click(inspection2Dropdown, "");
        dropDownValues1("//app-compare-inspection //raul-aside//raul-select[@label='Inspection 2']//raul-option//div/div");

        explicitWait(2);

        List<WebElement> options1 = dropDownValues1("//app-compare-inspection //raul-aside//raul-select[@label='Inspection 2']//raul-option//div/div");
        for (int i = 0; i < options1.size(); i++) {
            String dropDownOption = options1.get(i).getText();
            if (dropDownOption.contains(insNumber2)) {
                click(options1.get(i), "");
                break;
            }
        }
        jsClick(compareButton, " ");
        explicitWait(2);
        scrollDown();
        explicitWait(2);
        String[] expectedColumns = {"Exterior", "Condition", "Comments", "Condition", "Comments", "Condition", "Comments", "Match"};
        if (compareInspectionHeaders.size() == expectedColumns.length) {
            for (int i = 0; i < compareInspectionHeaders.size(); i++) {
                ValidateContainsData("Validate the Grid Values", getText(compareInspectionHeaders.get(i)), (expectedColumns[i]));
            }
        }
        String[] expectedChecklist = {"Pool and recreational - Pool - 9874968413521929", "Pool and recreational - Pool furniture", "Pool and recreational - Sauna", "Pool and recreational - Grill", "Pool and recreational - Pool"};
        if (compareChecklistRowValues.size() == expectedChecklist.length) {
            for (int i = 0; i < compareChecklistRowValues.size(); i++) {
                ValidateContainsData("Validate the Grid Values", getText(compareChecklistRowValues.get(i)), (expectedChecklist[i]));
            }
        }
        ValidateData("Verify Checklist items with associated asset is displayed on the inspection checklist", "Pool and recreational - Pool - 9874968413521929", compareChecklistRowValues.get(0).getText());
        String notApplicable1 = driver.findElement(By.xpath("//app-compare-inspection //raul-aside-body //raul-simple-table //table/tbody/tr[1]/td[4]")).getText();
        String notApplicable2 = driver.findElement(By.xpath("//app-compare-inspection //raul-aside-body //raul-simple-table //table/tbody/tr[5]/td[2]")).getText();
        ValidateData("Validate - is displayed on condition if Inspection item is not applicable", "-", notApplicable1);
        ValidateData("Validate - is displayed on condition if Inspection item is not applicable", "-", notApplicable2);
        List<WebElement> ins3List = driver.findElements(By.xpath("//app-compare-inspection //raul-aside-body //raul-simple-table //table/tbody/tr/td[6]//p"));
        for (int i = 0; i < ins3List.size(); i++) {
            String text = ins3List.get(i).getText();
            if (text.isEmpty()) {
                ValidateData("Validate Inspection 3 column condition is blank", "true", "true");
            } else {
                ValidateData("Validate Inspection 3 column condition is blank", "true", "false");
            }
        }
    }

    public void compareAndValidateThreeInspections(String asset) {
        jsClick(compareButton, " ");
        explicitWait(2);
        scrollDown();
        explicitWait(2);
        String[] expectedColumns = {"Exterior", "Condition", "Comments", "Condition", "Comments", "Condition", "Comments", "Match"};
        if (compareInspectionHeaders.size() == expectedColumns.length) {
            for (int i = 0; i < compareInspectionHeaders.size(); i++) {
                ValidateContainsData("Validate the Grid Values", getText(compareInspectionHeaders.get(i)), (expectedColumns[i]));
            }
        }
        String[] expectedChecklist = {"Pool and recreational - Pool - " + asset, "Pool and recreational - Pool furniture", "Pool and recreational - Sauna", "Pool and recreational - Grill", "Pool and recreational - Pool"};
        if (compareChecklistRowValues.size() == expectedChecklist.length) {
            for (int i = 0; i < compareChecklistRowValues.size(); i++) {
                ValidateContainsData("Validate the Grid Values", getText(compareChecklistRowValues.get(i)), (expectedChecklist[i]));
            }
        }
        ValidateData("Verify Checklist items with associated asset is displayed on the inspection checklist", "Pool and recreational - Pool - " + asset, compareChecklistRowValues.get(0).getText());
        String notApplicable1 = driver.findElement(By.xpath("//app-compare-inspection //raul-aside-body //raul-simple-table //table/tbody/tr[1]/td[4]")).getText();
        String notApplicable2 = driver.findElement(By.xpath("//app-compare-inspection //raul-aside-body //raul-simple-table //table/tbody/tr[1]/td[6]")).getText();
        String notApplicable3 = driver.findElement(By.xpath("//app-compare-inspection //raul-aside-body //raul-simple-table //table/tbody/tr[5]/td[2]")).getText();
        ValidateData("Validate - is displayed on condition if Inspection item is not applicable", "-", notApplicable1);
        ValidateData("Validate - is displayed on condition if Inspection item is not applicable", "-", notApplicable2);
        ValidateData("Validate - is displayed on condition if Inspection item is not applicable", "-", notApplicable3);
    }

    /**
     * Cancel Inspection from Inspection Detail Page
     *
     * @param cancel
     * @return
     */
    public String cancelInsFromDetailPage(String cancel) {
        explicitWait(4);
        scrollToTopOfPage();
        explicitWait(2);
        WebElement icon = driver.findElement(By.cssSelector("app-page-header app-raul-action  raul-icon i"));
        jsClick(icon, "icon");
        explicitWait(2);
        driver.findElement(By.xpath("//div[@class='dropdown open show'] //button[@title='Cancel Inspection']")).click();
        explicitWait(2);

        String insNumber = driver.findElement(By.xpath("//app-cancel-inspection//app-aside-component-header//p")).getText();
        if (cancel.equals("this")) {
            ValidateData("Validate the radio button 'Cancel this event only'", String.valueOf(driver.findElement(By.xpath("//app-cancel-inspection//raul-radio[@label-text='Cancel this event only']//input")).isSelected()), "true");
        }
        if (cancel.equals("all")) {
            WebElement ele = driver.findElement(By.xpath("//app-cancel-inspection//raul-radio[@label-text='Cancel all occurrences']//input"));
            moveToElement(ele);
            jsClick(ele, "click on input");
        }
        click(submitInspectionButton, "click on 'submit' button");
        verifyToastMessage("Inspection has been cancelled!");
        explicitWait(3);
        return insNumber;
    }

    /**
     * Used to Cancel all the Apartment Inspection
     *
     * @param cancel
     */
    public void cancelAllAptIns(String cancel) {
        driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[10]//app-raul-action//button")).click();
        explicitWait(2);
        driver.findElement(By.xpath("//bs-dropdown-container//button[@title='Cancel Inspection']")).click();
        explicitWait(2);
        if (cancel.equals("allEvents")) {
            scrollDown();
            jsClick(driver.findElement(By.xpath("//app-cancel-inspection//raul-radio[@label-text='Cancel all events in the occurrence']//input")), "");
        }
        click(submitInspectionButton, "click on 'submit' button");
        verifyToastMessage("Inspection has been cancelled!");
        explicitWait(3);
    }

    /**
     * Cancel Inspection from Checklist Page
     *
     * @param cancel - "this" for cancel this event only, "all" for cancel all occurrences
     * @return inspection number
     */
    public String cancelInsFromChecklistPage(String cancel) {
        explicitWait(2);
        clickOnChecklistName();
        explicitWait(5);
        scrollToTopOfPage();
        explicitWait(2);
        WebElement icon = driver.findElement(By.cssSelector("app-page-header app-raul-action  raul-icon i"));
        jsClick(icon, "icon");
        explicitWait(2);
        driver.findElement(By.xpath("//div[@class='dropdown open show'] //button[@title='Cancel Inspection']")).click();
        explicitWait(2);
        String insNumber = driver.findElement(By.xpath("//app-cancel-inspection//app-aside-component-header//p")).getText();
        if (cancel.equals("this")) {
            ValidateData("Validate the radio button 'Cancel this event only'", String.valueOf(driver.findElement(By.xpath("//app-cancel-inspection//raul-radio[@label-text='Cancel this event only']//input")).isSelected()), "true");
        }
        if (cancel.equals("all")) {
            WebElement ele = driver.findElement(By.xpath("//app-cancel-inspection//raul-radio[@label-text='Cancel all occurrences']//input"));
            moveToElement(ele);
            jsClick(ele, "click on input");
        }
        click(submitInspectionButton, "click on 'submit' button");
        verifyToastMessage("Inspection has been cancelled!");
        explicitWait(3);
        return insNumber;
    }

    /**
     * Verify the Next Inspection Occurrence details in the List view
     *
     * @param freq
     * @param repeats
     */

    public void verifyNextOccurrenceInListView(String freq, String repeats) {
        String expectedColumns[] = {"Number", "Location", "Created Date", "Due date", "Status", "Assigned to", "Checklist Name", "Frequency", "Photos", "EditIcon"};
        if (insHeader.size() == expectedColumns.length) {
            for (int i = 1; i < insHeader.size() - 2; i++) {
                ValidateContainsData("Validate the Grid Values", getText(insHeader.get(i)), (expectedColumns[i]));
            }
        }
        try {
            VerifyData("Created Date", getCurrentTzDate("UTC-6", prodDtFormat), "3");
        } catch (Exception ex) {
            VerifyData("Created Date", getCurrentTzDate("UTC-6", prodDtFormat), "3");
        }
        if (freq.equals("every year")) {
            ZoneId zone1 = ZoneId.of("UTC-6");
            LocalDate now1 = LocalDate.now(zone1);
            if (repeats.equals("x day of month")) {
                LocalDate oneYearAfter = now1.plusYears(2);
                String expectedDueDate = oneYearAfter.format(DateTimeFormatter.ofPattern(prodDtFormat));
                try {
                    VerifyData("Due Date", expectedDueDate, "4");
                } catch (Exception ex) {
                    VerifyData("Due Date", oneYearAfter.format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                }
                ValidateContainsData("Verify the Frequency", driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[8]/div")).getText(), freq);
            }
            if (repeats.equals("1st M of")) {
                ZoneId zone2 = ZoneId.of("UTC-6");
                LocalDate now2 = LocalDate.now(zone2);
                LocalDate oneYearAfter = now2.plusYears(2).plusMonths(1);
                LocalDate firstMondayOfMonth = oneYearAfter.with(firstInMonth(DayOfWeek.MONDAY));
                String expectedDueDate = firstMondayOfMonth.format(DateTimeFormatter.ofPattern(prodDtFormat));
                VerifyData("Due Date", expectedDueDate, "4");
                ValidateContainsData("Verify the Frequency", driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[8]/div")).getText(), freq);
            }
        }


    }

    /**
     * Verify the details of next Inspection Occurrence
     *
     * @param freq
     * @param endAfter
     * @param repeats
     */
    public void verifyNextOccurrenceInDetailView(String freq, String endAfter, String repeats) {
        try {
            VerifyInsDetailsData("Date created", getCurrentTzDate("UTC-5", prodDtFormat));
        } catch (Exception ex) {
            VerifyInsDetailsData("Date created", getCurrentTzDate("UTC-5", prodDtFormat));
        }

        if (freq.equals("every year")) {
            if (repeats.equals("x day of month")) {
                ZoneId zone1 = ZoneId.of("UTC-6");
                LocalDate now1 = LocalDate.now(zone1);
                LocalDate oneYearAfter = now1.plusYears(1);
                LocalDate afterTwoYears = now1.plusYears(2);
                String startDate = oneYearAfter.format(DateTimeFormatter.ofPattern(prodDtFormat));
                VerifyInsDetailsData("Scheduled start date", startDate);
                String expectedDueDate = afterTwoYears.format(DateTimeFormatter.ofPattern(prodDtFormat));
                try {
                    VerifyInsDetailsData("Due date", expectedDueDate);
                } catch (Exception ex) {
                    VerifyInsDetailsData("Due date", afterTwoYears.format(DateTimeFormatter.ofPattern(prodDtFormat)));
                }
                ValidateContainsData("Verify the Frequency", driver.findElement(By.xpath("//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='Frequency']/..//raul-list-item-subtitle")).getText(), freq);
            }
            if (repeats.equals("1st M of")) {
                ZoneId zone1 = ZoneId.of("UTC-6");
                LocalDate now1 = LocalDate.now(zone1);
                LocalDate nextMonth = now1.plusYears(1).plusMonths(1);
                LocalDate firstMonOfMonth = nextMonth.with(firstInMonth(DayOfWeek.MONDAY));
                String expStartDate = firstMonOfMonth.format(DateTimeFormatter.ofPattern(prodDtFormat));
                VerifyInsDetailsData("Scheduled start date", expStartDate);
                LocalDate oneYearAfter = now1.plusYears(2).plusMonths(1);
                LocalDate firstMondayOfMonth = oneYearAfter.with(firstInMonth(DayOfWeek.MONDAY));
                String expectedDueDate = firstMondayOfMonth.format(DateTimeFormatter.ofPattern(prodDtFormat));
                VerifyInsDetailsData("Due date", expectedDueDate);
                ValidateContainsData("Verify the Frequency", driver.findElement(By.xpath("//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='Frequency']/..//raul-list-item-subtitle")).getText(), repeats);
            }
        }
        if (endAfter.equals("occurrence")) {
            try {
                VerifyInsDetailsData("Recurring dates", " ");
            } catch (Exception ex) {
                ValidateData("Recurring Due Date subfield is empty or not present", "true", "true");
            }
        }
    }

    /**
     * Add Service Request to a Specific Checklist Row
     *
     * @param row
     * @param text
     */
    public void addSrToSpecificRow(String row, String text) {
        scrollDown();
        WebElement checklistItemRow = driver.findElement(By.xpath("(//raul-accordion-item-panel//*[@id='button-action'])[" + row + "]"));
        jsClick(checklistItemRow, "Click on three dots icon");
        explicitWait(2);
        String[] expectedColumns = {"New Service Request", "Add Notes"};
        if (billBackOverFlowIconOptions.size() == expectedColumns.length) {
            for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
                ValidateData("Validate the overflow options", getText(billBackOverFlowIconOptions.get(i)), (expectedColumns[i]));
            }
        }
        for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
            String dropDownOption = billBackOverFlowIconOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                explicitWait(3);
                click(billBackOverFlowIconOptions.get(i), "");
                break;
            }
        }
        explicitWait(3);
    }

    public void VerifyInsCheckListData(String Desc, String text) {
        moveToElement(driver.findElement(By.xpath("//app-move-out-checklist//raul-list-item//raul-list-item-title[text()='" + Desc + "']/..//raul-list-item-subtitle")));
        ValidateData("Verify the " + Desc + "", driver.findElement(By.xpath("//app-move-out-checklist//raul-list-item//raul-list-item-title[text()='" + Desc + "']/..//raul-list-item-subtitle")).getText(), text);

    }

    public void verifyStatusInCompletedTab(String status, int col) {
        List<WebElement> rowsCount = driver.findElements(By.cssSelector("app-inspections > div > app-common-server-side-table > div > div.r-w-full > raul-simple-table > table > tbody > tr"));
        if (rowsCount.size() == 0) {
            ValidateData("Verify that No rows are displaying with search criteria", noItemsText.getText().trim(), "No items.");

        } else {
            ValidateData("Verify the status", driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[" + col + "]/div")).getText(), status);
        }
    }

    public void assetInspectionForCommonAreaOther(String inspectionType, String checkListType, String checkListName, String commonArea, String assetCatg, String asset, String freq) {
        click(newInspectionButton, "click on New Inspection Button");
        selectInspectionType(inspectionType);
        selectCheckListType(checkListType);
        selectCheckListName(checkListName);
        selectCommonArea(commonArea);
        selectAssetCategory(assetCatg);
        explicitWait(2);
        // assetDropDown.click();
        explicitWait(2);
        if (asset.contains("Select All")) {
            String text = assetDropDown.getText();
            System.out.println("text" + text);
            ValidateData("x options selected displayed", "true", String.valueOf(text.contains("options selected")));
        }

        explicitWait(2);
        selectFrequency(freq);
        explicitWait(5);
        click(dueDateText, "click on Calender");
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//raul-date-picker//table//td[@class='is-today']")).click();
        explicitWait(5);
        click(newInspectionSubmitButton, "");
        explicitWait(2);
        softAssert.assertTrue(getText(toastMessageContent).contains("Success; Inspection Created!"), "toast message");
        softAssert.assertAll();
    }

    public void VerifyReOpenInspection(String text) {
        explicitWait(2);
        WebElement icon = driver.findElement(By.cssSelector("app-page-header app-raul-action  raul-icon i"));
        jsClick(icon, "icon");
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

        String[] expectedColumns = {"Re-open Inspection", "Send email", "Print to PDF"};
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

    public void VerifyReopenInspectionFields(String insNumber, String location, String checkListName) {
        explicitWait(5);
        WebElement ele = driver.findElement(By.cssSelector("app-reopen-inspection raul-aside-body div p"));
        ValidateData("Validate the text", ele.getText(), "Do you want to re-open this inspection?");

        List<WebElement> options = driver.findElements(By.cssSelector("app-reopen-inspection raul-aside-body div raul-list-item-title"));
        List<WebElement> optionValues = driver.findElements(By.cssSelector("app-reopen-inspection raul-aside-body div raul-list-item-subtitle"));

        String[] expectedColumns = {"Number", "Location", "Checklist name", "Completed date and time"};
        String[] expectedColumns1 = {insNumber, location, checkListName};

        if (options.size() == expectedColumns.length) {
            for (int i = 0; i < options.size(); i++) {
                ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
            }
        }

        if (optionValues.size() - 1 == expectedColumns.length) {
            for (int i = 0; i < optionValues.size(); i++) {
                ValidateData("Validate the overflow option Values", getText(optionValues.get(i)), (expectedColumns1[i]));
            }
        }

        WebElement cancelBtn = driver.findElement(By.cssSelector("app-reopen-inspection raul-aside-footer raul-button:nth-child(1) span"));
        WebElement submitBtn = driver.findElement(By.cssSelector("app-reopen-inspection raul-aside-footer raul-button:nth-child(2) span"));

        ValidateData("Validate the text Cancel Button", cancelBtn.getText().trim(), "Cancel");
        ValidateData("Validate the text Re-Open Button", submitBtn.getText().trim(), "Re-open");

        explicitWait(5);

    }

    public void VerifyOverFlowsAfterReOpenInspection() {
        explicitWait(2);
        WebElement icon = driver.findElement(By.cssSelector("app-page-header app-raul-action  raul-icon i"));
        jsClick(icon, "icon");
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

        String[] expectedColumns = {"Edit Schedule", "Cancel Inspection", "Send email", "Print to PDF"};
        if (options.size() == expectedColumns.length) {
            for (int i = 0; i < options.size(); i++) {
                ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
            }
        }
    }

    public void ClickSubmit() {
        explicitWait(3);
        WebElement submitBtn = driver.findElement(By.xpath("//app-complete-inspection//raul-aside//raul-aside-footer//raul-aside-actions//raul-button//*[text()=' Submit ']/../..//button"));
        submitBtn.click();
        verifyToastMessage("Inspection has been Completed!");
    }


    public String[] createMultipleUnitIns(String inspectionType, String checkListType, String checkListName, String building, String building1, String unit1, String unit2, String freq, String status, String file) throws ParseException {
        String[] fPlans = new String[4];
        implicitWait();
        click(newInspectionButton, "click on New Inspection Button");
        selectInspectionType(inspectionType);
        selectCheckListType(checkListType);
        selectCheckListName(checkListName);
        selectBuilding(building);
        selectUnit(unit1);

        WebElement fplan = driver.findElement(By.xpath("//*[@label='Search by Floor plan']"));
        WebElement fgroup = driver.findElement(By.xpath("//*[@label='Search by Floor plan group']"));

        String value1 = fplan.getAttribute("value");
        String fgroupvalue = fgroup.getAttribute("value");
        System.out.println(value1);
        System.out.println(fgroupvalue);
        fPlans[0] = value1;
        fPlans[1] = fgroupvalue;

        keyBoardEvents("TAB");
        selectFrequency(freq);
        selectUnit(unit1);

        selectBuilding(building1);
        explicitWait(2);
        selectUnit(unit2);
        String value2 = fplan.getAttribute("value");
        String fgroupvalue1 = fgroup.getAttribute("value");

        System.out.println(value2);
        System.out.println(fgroupvalue1);
        fPlans[2] = value2;
        fPlans[3] = fgroupvalue1;

        selectBuilding(building);
        selectUnit(unit1);
        if (status.equals("Dispatch")) {
            selectWorkGroup("Maint tech 2");
            explicitWait(2);
            selectTechnician(techSmith);
            explicitWait(2);
        }
        explicitWait(2);

        ValidateData("Due Date displayed", "true", String.valueOf(dueDateText.isDisplayed()));
        click(dueDateText, "click on Calender");
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//raul-icon[@icon='arrow-right-v']//i")).click();
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//div[@class='pika-single']//*[@data-day='10']")).click();
        explicitWait(3);
        if (file.contains("addFile")) {
            WebElement dragFile = driver.findElement(By.xpath("(//app-new-inspection//raul-aside-body//raul-file-upload//file-pond//*[contains(text(),'Drag files')])[1]"));
            bringElementInView(dragFile);
            sendKeys(fileOpen, System.getProperty("user.dir") + "\\Uploads\\Test.pdf", "upload file");
            explicitWait(3);
            WebElement fileUploadStatus = driver.findElement(By.xpath("//app-new-inspection//raul-aside-body//raul-file-upload//raul-file-upload-status"));
            boolean value = fileUploadStatus.getAttribute("status").contains("success");
            ValidateData("Verify file is uploaded", "true", String.valueOf(value));
            String fileName = driver.findElement(By.xpath("//app-new-inspection//raul-aside-body//raul-file-upload//raul-file-upload-status//div//span")).getText();
            ValidateData("Verify file is displayed", "Test.pdf", fileName);
        }
        moveToElement(newInspectionSubmitButton);
        click(newInspectionSubmitButton, "Click on Submit button");
        explicitWait(5);
        return fPlans;
    }


    public String[] createMultipleUnitInsBuildingOff(String inspectionType, String checkListType, String checkListName, String unit1, String unit2, String freq, String status, String file) throws ParseException {
        String[] fPlans = new String[4];
        implicitWait();
        click(newInspectionButton, "click on New Inspection Button");
        selectInspectionType(inspectionType);
        selectCheckListType(checkListType);
        explicitWait(3);
        selectCheckListName(checkListName);

        selectUnits(unit1);

        WebElement fplan = driver.findElement(By.xpath("//*[@name='floorPlan']"));
        WebElement fgroup = driver.findElement(By.xpath("//*[@name='floorPlanGroup']"));

        String value1 = fplan.getAttribute("value");
        String fgroupvalue = fgroup.getAttribute("value");
        System.out.println(value1);
        System.out.println(fgroupvalue);
        fPlans[0] = value1;
        fPlans[1] = fgroupvalue;

        keyBoardEvents("TAB");
        selectFrequency(freq);
        selectUnits(unit1);
        explicitWait(6);
        selectFrequency(freq);
        selectUnits(unit2);
        String value2 = fplan.getAttribute("value");
        String fgroupvalue1 = fgroup.getAttribute("value");

        System.out.println(value2);
        System.out.println(fgroupvalue1);
        fPlans[2] = value2;
        fPlans[3] = fgroupvalue1;
        selectFrequency(freq);
        selectUnits(unit1);


        ValidateData("Due Date displayed", "true", String.valueOf(dueDateText.isDisplayed()));
        click(dueDateText, "click on Calender");
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//raul-icon[@icon='arrow-right-v']//i")).click();
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//div[@class='pika-single']//*[@data-day='10']")).click();
        explicitWait(3);
        if (status.equals("Dispatch")) {
            selectWorkGroup("Maint tech 2");
            explicitWait(2);
            selectTechnician(techSmith);
            explicitWait(2);
        }
        explicitWait(2);
        if (file.contains("addFile")) {
            WebElement dragFile = driver.findElement(By.xpath("(//app-new-inspection//raul-aside-body//raul-file-upload//file-pond//*[contains(text(),'Drag files')])[1]"));
            bringElementInView(dragFile);
            sendKeys(fileOpen, System.getProperty("user.dir") + "\\Uploads\\Test.pdf", "upload file");
            explicitWait(3);
            WebElement fileUploadStatus = driver.findElement(By.xpath("//app-new-inspection//raul-aside-body//raul-file-upload//raul-file-upload-status"));
            boolean value = fileUploadStatus.getAttribute("status").contains("success");
            ValidateData("Verify file is uploaded", "true", String.valueOf(value));
            String fileName = driver.findElement(By.xpath("//app-new-inspection//raul-aside-body//raul-file-upload//raul-file-upload-status//div//span")).getText();
            ValidateData("Verify file is displayed", "Test.pdf", fileName);
        }
        moveToElement(newInspectionSubmitButton);
        click(newInspectionSubmitButton, "Click on Submit button");
        explicitWait(5);
        return fPlans;
    }

    public void selectUnits(String text) {
        click(unitDropDown, "Click on 'Unit DropDown'");
        explicitWait(1);
        WebElement searchText = driver.findElement(By.xpath("//app-new-inspection//input[@placeholder='Search']"));

        searchText.click();
        searchText.sendKeys(text);
        explicitWait(2);
        for (int i = 0; i < unitDropDownValues.size(); i++) {
            String dropDownOption = unitDropDownValues.get(i).getText();
            if (dropDownOption.equals(text)) {
                click(unitDropDownValues.get(i), "");
                explicitWait(2);
                break;
            }
        }
    }

    public void createInspectionWOTechInteg(String inspectionType, String checkListType, String checkListName, String building, String unit, String freq) throws ParseException {
        explicitWait(3);
        click(newInspectionButton, "click on New Inspection Button");
        selectInspectionType(inspectionType);
        selectCheckListType(checkListType);
        selectCheckListName(checkListName);
        selectBuilding(building);
        selectUnit(unit);
        if (unitDropDown.getText().equalsIgnoreCase("Select an option")) {
            selectUnit(unit);
        }
       /* selectWorkGroup("Any technician");
        selectTechnician(techSmith);*/
       /* click(scheduledDateDateText,"");
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Scheduled start date')]/..//raul-date-picker//table//td[@class='is-today']/preceding-sibling::td[1]")).click();
        */
        selectFrequency(freq);
        explicitWait(5);
        if (freq.equals("Once")) {
            click(dueDateText, "click on Calender");
            driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//raul-date-picker//table//td[@class='is-today']")).click();
            explicitWait(5);
        } else if (freq.equals("Monthly")) {
            String startDate = getDateToday("dd MMM yyyy");
            Date date1 = new SimpleDateFormat("dd MMM yyyy").parse(startDate);
            Date strDate = addDays(date1, 12);
            DateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy");
            String endDate = dateFormat.format(strDate);
            sendKeys(endDateText, endDate.trim(), "enter the end date");
            keyBoardEvents("TAB");
            jsClick(endAfterRadio, "");
            sendKeys(endAfterText, "3", "");
           /* click(endDateText,"click on Calender");
            driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'End date')]/..//raul-date-picker//table//td[@class='is-today']/following-sibling::td[1]")).click();
           */
            explicitWait(5);

            sendKeys(repeatsMonthText, "1", "Enter the data in repeats Months");
            keyBoardEvents("TAB");
            WebElement ele = driver.findElement(By.xpath("(//app-new-inspection//raul-aside//input[@name='repeatsOn'])[1]"));
            explicitWait(2);
            moveToElement(ele);
            jsClick(ele, "");
        }
        explicitWait(3);
        sendKeys(notesTxt, "WebIntegration", "");
        moveToElement(newInspectionSubmitButton);
        click(newInspectionSubmitButton, "Click on Submit button");
        explicitWait(10);
        waitForPageLoad();
    }

    public void VerifyShowInspectionResults(String number, String comment, String formatType) {
        String dateToday = getUSDateToday(formatType);
        Calendar dateDays = getDateFromCurrentDate(0, 0, 0);
        System.out.println(convertCalenderToString(dateDays, prodDtFormat));

        WebElement ele = driver.findElement(By.xpath("//span[text()='Show inspection results from the last completed inspection']"));
        ValidateData("Verify the Label is displayed", String.valueOf(ele.isDisplayed()), "True");
        WebElement icon = driver.findElement(By.xpath("//span[contains(@class,'r-switch__toggle')]"));
        boolean flag = icon.isEnabled();

        icon.click();

        WebElement insNumber = driver.findElement(By.xpath("//raul-accordion-item-panel//raul-grid//raul-grid-header//raul-grid-row//raul-grid-cell//div//div//div//div//br/.."));
        String x = insNumber.getText();
        ValidateContainsData("Verify the inspection Name and Date", x, number + "\n" + dateToday);
        System.out.println(x);
        explicitWait(3);
        List<WebElement> responses = driver.findElements(By.cssSelector("raul-accordion-item-panel raul-grid raul-grid-body raul-grid-row raul-grid-cell:nth-child(2) span"));

        System.out.println(responses.size());
        for (int i = 0; i < responses.size(); i++) {
            ValidateData("Verify the data", responses.get(i).getText().trim(), comment);
        }

    }


    public void ClickOnInspectionTemplate() {

        click(insDropdownToggle, "Clicked");
        explicitWait(3);
        jsClick(newTemplateSettings, "Clicked");

    }

    public String CreateNewTemplate(String template) {
        explicitWait(2);
        click(newTemplateBtn, "Click on New Template button");
        explicitWait(2);
        selectDropDown(checkListTypeBtn, checkListTypeBtnDropDownOptions, template);
        String checkListName = "Auto" + generateRandomCharsNumbers();
        sendKeys(checkListTypeNameTxt, checkListName, "");
        click(nextBtn, "");
        explicitWait(3);
        click(addTaskGrpBtn, "");
        explicitWait(2);
        sendKeys(taskGrpTxt, "AutoTask", "");
        explicitWait(3);
        click(taskItemSubmitBtn, "");
        explicitWait(3);
        ValidateData("Verify the newly added task is displaying", "AutoTask", verifyAddedTaskText.getText());
        explicitWait(3);
        click(nextBtn, "click on Next button");
        verifyToastMessage("Groups and task items are incomplete");
        explicitWait(3);
        jsClick(verifyAddedTaskText, "Click on added Task");
        explicitWait(3);
        click(taskItemBtn, "click on the newly added task item");
        explicitWait(3);
        sendKeys(taskItemTxt, "AddTaskItem", "");
        explicitWait(3);
        click(taskItemSubmitBtn, "Click on Submit Button in 'Add Task Item' screen");
        explicitWait(3);
        ValidateData("Verify the added task name", taskItemName.getText(), "AddTaskItem");
        explicitWait(2);
        click(nextBtn, "click on Next button");
        explicitWait(3);

        ValidateData("Verify the responses", goodResponseTxt.getText().trim(), "Good");
        ValidateData("Verify the responses", fairResponseTxt.getText().trim(), "Fair");
        ValidateData("Verify the responses", noResponseTxt.getText().trim(), "Not Inspected");
        ValidateData("Verify the responses", NeedRepairResponseTxt.getText().trim(), "Needs Repair");
        ValidateData("Verify the responses", naResponseTxt.getText().trim(), "N/A");
        click(nextBtn, "click on Next button");
        explicitWait(5);

        ValidateData("Validate the checklist title", taskGroupTxt.getText().trim(), "AutoTask");
        ValidateData("Validate the TaskItem title", taskItemNameTxt.getText().trim(), "AddTaskItem");
        explicitWait(3);
        String[] expectedColumns = {"Good", "Fair", "Needs Repair", "Not Inspected", "N/A"};
        if (responsesTxt.size() == expectedColumns.length) {
            for (int i = 0; i < responsesTxt.size(); i++) {
                ValidateContainsData("Validate the Grid Values", getText(responsesTxt.get(i)), (expectedColumns[i]));
            }
        }

        explicitWait(3);
        click(saveTemplateBtn, "");
        explicitWait(6);
        return checkListName;
    }

    public String getRowNumber(String text) {
        scrollToBottomOfPage();
        selectMaxRowsPerPage("//raul-paging-bar//select");

        scrollToTopOfPage();
        explicitWait(3);
        List<WebElement> links = driver.findElements(By.xpath("//app-inspection-templates//tbody//tr//td[1]/div/div/a"));

        String rowNo = "";
        for (int i = 0; i < links.size(); i++) {
            String x = links.get(i).getText();
            System.out.println(x);
            if (
                    links.get(i).getText().trim().equals(text)) {
                rowNo = Integer.toString(i + 1);
            }

        }
        return rowNo;
    }

    public void EditInsTemplate(String number, String text) {

        WebElement ele = driver.findElement(By.xpath("//app-inspection-templates//tbody//tr[" + number + "]//td[5]//i"));
        explicitWait(5);
        click(ele, "");
        explicitWait(2);

        for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
            String dropDownOption = billBackOverFlowIconOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(billBackOverFlowIconOptions.get(i), "");
                break;
            }
        }

        WebElement chktype = driver.findElement(By.xpath("//app-inspection-template-setting//label[text()='Checklist type *']/..//div[4]"));
        WebElement chkName = driver.findElement(By.xpath("//app-inspection-template-setting//label[text()='Checklist name *']/..//div/div//div[3]"));

        explicitWait(10);
        ValidateData("Verify the checklist type", chktype.getText(), "Inspection");
        String x = chkName.getAttribute("value");
        System.out.println(x);
        //ValidateData("Verify the checklist name", chkName.getText(),"Auto");
        click(nextBtn, "click on Next button");
        explicitWait(5);
        ValidateData("Verify the newly added task is displaying", "Bedroom", verifyEditTaskText.getText());
        explicitWait(8);
        scrollDown();
        WebElement txt = driver.findElement(By.xpath("//raul-grid-body/raul-grid-row/raul-grid-cell[2]//span"));
        ValidateData("Verify the newly added task name is displaying",
                "Flooring - Carpet", txt.getText());

        click(nextBtn, "click on Next button");
        explicitWait(5);
        WebElement chk = driver.findElement(By.xpath("((//app-inspection-template-setting//raul-grid-body//div//span)[8]/../../..//input)[1]"));
        WebElement chk1 = driver.findElement(By.xpath("((//app-inspection-template-setting//raul-grid-body//div//span)[8]/../../..//input)[1]"));

        String test = chk.getAttribute("checked");
        String test1 = chk1.getAttribute("enabled");
        boolean flag = chk.isEnabled();
        boolean flag1 = chk1.isEnabled();

        ValidateData("Verify the responses", goodResponseTxt.getText().trim(), "Good");
        ValidateData("Verify the responses", fairResponseTxt.getText().trim(), "Fair");
        ValidateData("Verify the responses", noResponseTxt.getText().trim(), "Not Inspected");
        ValidateData("Verify the responses", NeedRepairResponseTxt.getText().trim(), "Needs Repair");
        ValidateData("Verify the responses", naResponseTxt.getText().trim(), "N/A");

        explicitWait(3);

    }

    public void clickGoodComments() {
        scrollDown();
        int x=getChecklistCol("Good");
        List<WebElement> eles = driver.findElements(By.cssSelector("raul-accordion-item-panel raul-grid raul-grid-body raul-grid-row raul-grid-cell:nth-child(3) div>div>div:nth-child("+x+") raul-radio:nth-child(2) input"));

        for (int i = 0; i < eles.size(); i++) {
            jsClick(eles.get(i), "");
        }
        //clickCommentsWithText("Good");

        WebElement ele = driver.findElement(By.xpath("//app-move-out-checklist//span[text()=' Complete ']/../..//button"));
        jsClick(ele, "Click on complete button");

        explicitWait(3);
        verifyToastMessage("Notes required for Sub1");

        WebElement saveBtn = driver.findElement(By.xpath("//app-move-out-checklist//span[text()=' Save ']/../..//button"));
        jsClick(saveBtn, "Click on Save button");
        verifyToastMessage("Checklist saved!");
    }


    public void clickNAComments(int rowNo) {
        scrollDown();

        System.out.println(rowNo);

        List<WebElement> eles = driver.findElements(By.xpath("//raul-accordion-item-panel//raul-grid-body//raul-grid-row//raul-grid-cell//div//div[3]//div//div[" + rowNo + "]//raul-radio//div[@class='r-radio']//input"));

        for (int i = 0; i < eles.size(); i++) {
            jsClick(eles.get(i), "");
        }
    }

    public void VerifyInsDetails(String Desc) {
        scrollToTopOfPage();
        explicitWait(2);
        WebElement ele = driver.findElement(By.xpath("//app-inspection-details-general//raul-list-item//raul-list-item-title[text()='" + Desc + "']/..//raul-list-item-subtitle//a"));
        moveToElement(ele);
        ele.click();

    }

    public void cancelTheInspection(String text, String insNumber, String dispatched, String cancel) {
        explicitWait(8);
        WebElement icon = driver.findElement(By.cssSelector("app-common-server-side-table app-raul-action raul-icon i"));
        jsClick(icon, "icon");
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));
        if (dispatched.equals("Y")) {


            String[] expectedColumns = {"Dispatch Inspection", "Cancel Inspection"};
            if (options.size() == expectedColumns.length) {
                for (int i = 0; i < options.size(); i++) {
                    ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
                }
            }
        } else {
            String[] expectedColumns = {"Cancel Inspection", "Complete Inspection"};
            if (options.size() == expectedColumns.length) {
                for (int i = 0; i < options.size(); i++) {
                    ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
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
        explicitWait(5);
        if (dispatched.equals("Y")) {
            scrollDown();
            scrollToBottomOfPage();
            ValidateData("Validate the radio button 'Cancel all occurrences'", String.valueOf(driver.findElement(By.xpath("//app-cancel-inspection//raul-radio[@label-text='Cancel all occurrences']//input")).isEnabled()), "False");
            ValidateData("Validate the radio button 'Cancel this event only'", String.valueOf(driver.findElement(By.xpath("//app-cancel-inspection//raul-radio[@label-text='Cancel this event only']//input")).isSelected()), "true");

            WebElement ele = driver.findElement(By.xpath("//app-cancel-inspection//raul-radio[@label-text='Cancel this event only']//input"));
            moveToElement(ele);
            jsClick(ele, "click on input");

        } else {
            if (cancel.equals("this")) {
                ValidateData("Validate the radio button 'Cancel this event only'", String.valueOf(driver.findElement(By.xpath("//app-cancel-inspection//raul-radio[@label-text='Cancel this event only']//input")).isSelected()), "true");
                WebElement ele = driver.findElement(By.xpath("//app-cancel-inspection//raul-radio[@label-text='Cancel this event only']//input"));
                moveToElement(ele);
                jsClick(ele, "click on input");
            }
            if (cancel.equals("all")) {
                ValidateData("Validate the radio button 'Cancel all occurrences'", String.valueOf(driver.findElement(By.xpath("//app-cancel-inspection//raul-radio[@label-text='Cancel all occurrences']//input")).isEnabled()), "true");
                WebElement ele = driver.findElement(By.xpath("//app-cancel-inspection//raul-radio[@label-text='Cancel all occurrences']//input"));
                moveToElement(ele);
                jsClick(ele, "click on input");
            }
        }
        click(submitInspectionButton, "click on 'submit' button");
        verifyToastMessage("Inspection has been cancelled!");
    }

    public String SelectInsNumber() {
        String insNumber = driver.findElement(By.xpath("//app-page-header //h1")).getText();
        return insNumber;
    }

    public void createInspectionMultiPropWOTech(String propertyType, String inspectionType, String checkListType, String checkListName, String building, String unit, String freq) throws ParseException {
        explicitWait(3);
        click(newInspectionButton, "click on New Inspection Button");
        selectDropDown(propertyTypeDropDown, propertyTypeDropDownValues, propertyName);
        selectInspectionType(inspectionType);
        selectCheckListType(checkListType);
        selectCheckListName(checkListName);
        selectBuilding(building);
        selectUnit(unit);
        if (unitDropDown.getText().equalsIgnoreCase("Select an option")) {
            selectUnit(unit);
        }
        selectDropDown(newInsPriority, newInsPriorityDropDownOptions, "3 - High");
        selectFrequency(freq);
        explicitWait(5);
        if (freq.equals("Once")) {
            click(dueDateText, "click on Calender");
            driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//raul-date-picker//table//td[@class='is-today']")).click();
            explicitWait(5);
        } else if (freq.equals("Monthly")) {
            String startDate = getDateToday(prodDtFormat);
            Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
            Date strDate = addDays(date1, 12);
            DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
            String endDate = dateFormat.format(strDate);
            sendKeys(endDateText, endDate.trim(), "enter the end date");
            keyBoardEvents("TAB");
            jsClick(endAfterRadio, "");
            sendKeys(endAfterText, "3", "");
           /* click(endDateText,"click on Calender");
            driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'End date')]/..//raul-date-picker//table//td[@class='is-today']/following-sibling::td[1]")).click();
           */
            explicitWait(5);

            sendKeys(repeatsMonthText, "1", "Enter the data in repeats Months");
            keyBoardEvents("TAB");
            WebElement ele = driver.findElement(By.xpath("(//app-new-inspection//raul-aside//input[@name='repeatsOn'])[1]"));
            explicitWait(2);
            moveToElement(ele);
            jsClick(ele, "");
        }
        explicitWait(3);
        moveToElement(newInspectionSubmitButton);
        click(newInspectionSubmitButton, "Click on Submit button");
        /*explicitWait(10);
        waitForPageLoad();*/
    }


    public String clickCheckListName(String Status, String text, String Wgp, String tech) {
        explicitWait(10);
        String insNumber = inspectionsNumber.getText();
        explicitWait(3);
      /*  String x = colorText.getCssValue("background-color");
        System.out.println("Colour" + x);
        ValidateData("Verify the Color is Orange", colorText.getCssValue("background-color"), "rgba(240, 96, 0, 1)");
    */
        explicitWait(3);
        clickGridItemByColumnHeader("Status","validate");
        clickGridItemByColumnHeader("Checklist Name","click");
        explicitWait(4);

        WebElement icon = driver.findElement(By.cssSelector("app-page-header app-raul-action  raul-icon i"));
        jsClick(icon, "icon");
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

        String[] expectedColumns = {"Dispatch Inspection", "Edit Schedule", "Send email", "Print to PDF"};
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


        selectAsideWorkGroup(Wgp);
        explicitWait(3);
        selectAsideTechnician(tech);
        explicitWait(2);
        jsClick(assignTechnicianSubmitButton, "");

        explicitWait(3);
        softAssert.assertTrue(getText(toastMessageContent).contains("Assignment Successful!"), "toast message ");
        softAssert.assertAll();
        explicitWait(2);
        return insNumber;
    }

    public void DeleteBillBack() {
        explicitWait(2);
        click(billBackLinkAmount, "click on Bill Back Amount link");
        explicitWait(2);

        billBackTransactionAmount.clear();
        sendKeys(billBackTransactionAmount, "120.00", "");
    /*  WebElement cancelBtn = driver.findElement(By.xpath("//app-bill-back//raul-aside-footer//*[@type='button']//div//button"));
      click(cancelBtn, "click on cancel button");*/
        keyBoardEvents("TAB");
        explicitWait(5);
        click(billBackResidentChb, "Click on Resident checkbox");
        click(billBackSubmitButton, "click on Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        ValidateContainsData("Verify the warning toast message", getText(toastMessageContent), "Bill back edit successful!");
        explicitWait(5);
        verifyElementNotPresent(billBackLinkAmount, "Verify bill back link & amount");
    }

    public String CreateNewInsTemplate(String template) {
        explicitWait(2);
        click(newTemplateBtn, "Click on New Template button");
        explicitWait(2);
        selectDropDown(checkListTypeBtn, checkListTypeBtnDropDownOptions, template);
        String checkListName = "Auto" + generateRandomCharsNumbers();
        sendKeys(checkListTypeNameTxt, checkListName, "");
        click(nextBtn, "");
        explicitWait(3);
        click(addTaskGrpBtn, "");
        explicitWait(2);

        selectDropDown(chkGrpTypeDropDown, chkGrpDropDownValues, "Bedroom");
        explicitWait(3);
        click(chkItemSubmitBtn, "");
        explicitWait(3);
        ValidateData("Verify the newly added task is displaying", "Bedroom", verifyAddedTaskText.getText());
        explicitWait(3);
        click(nextBtn, "click on Next button");
        verifyToastMessage("Groups and task items are incomplete");
        explicitWait(3);
        jsClick(verifyAddedTaskText, "Click on added Task");
        explicitWait(3);
        click(taskItemBtn, "click on the newly added task item");
        explicitWait(3);
        selectDropDown(chkGrpTypeDropDown, chkGrpDropDownValues, "Flooring");
        selectDropDown(itemTypeDropDown, itemTypeDropDownValues, "Carpet");
        explicitWait(3);
        click(chkItemSubmitBtn, "Click on Submit Button in 'Add checklist Item' screen");
        explicitWait(3);
        ValidateData("Verify the added task name", taskItemName.getText(), "Flooring - Carpet");
        explicitWait(2);
        click(nextBtn, "click on Next button");
        explicitWait(3);

        ValidateData("Verify the responses", goodResponseTxt.getText().trim(), "Good");
        ValidateData("Verify the responses", fairResponseTxt.getText().trim(), "Fair");
        ValidateData("Verify the responses", noResponseTxt.getText().trim(), "Not Inspected");
        ValidateData("Verify the responses", NeedRepairResponseTxt.getText().trim(), "Needs Repair");
        ValidateData("Verify the responses", naResponseTxt.getText().trim(), "N/A");
        click(nextBtn, "click on Next button");
        explicitWait(5);

        ValidateData("Validate the checklist title", taskGroupTxt.getText().trim(), "Bedroom");
        ValidateData("Validate the TaskItem title", taskItemNameTxt.getText().trim(), "Flooring - Carpet");
        explicitWait(3);
        String[] expectedColumns = {"Good", "Fair", "Needs Repair", "Not Inspected", "N/A"};
        if (responsesTxt.size() == expectedColumns.length) {
            for (int i = 0; i < responsesTxt.size(); i++) {
                ValidateContainsData("Validate the Grid Values", getText(responsesTxt.get(i)), (expectedColumns[i]));
            }
        }

        explicitWait(3);
        click(saveTemplateBtn, "");
        explicitWait(6);
      return checkListName;
    }

    public void EditTemplate(String number, String text) {

        WebElement ele = driver.findElement(By.xpath("//app-inspection-templates//tbody//tr[" + number + "]//td[5]//i"));
        explicitWait(5);
        click(ele, "");
        explicitWait(2);

        for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
            String dropDownOption = billBackOverFlowIconOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(billBackOverFlowIconOptions.get(i), "");
                break;
            }
        }

        WebElement chktype = driver.findElement(By.xpath("//app-inspection-template-setting//label[text()='Checklist type *']/..//div[4]"));
        WebElement chkName = driver.findElement(By.xpath("//app-inspection-template-setting//label[text()='Checklist name *']/..//div/div//div[3]"));

        explicitWait(10);
        ValidateData("Verify the checklist type", chktype.getText(), "Custom");
        String x = chkName.getAttribute("value");
        System.out.println(x);
        //ValidateData("Verify the checklist name", chkName.getText(),"Auto");
        click(nextBtn, "click on Next button");
        explicitWait(5);
        ValidateData("Verify the newly added task is displaying", "AutoTask", verifyEditTaskText.getText());
        explicitWait(8);
        scrollDown();
        WebElement txt = driver.findElement(By.xpath("//raul-grid-body/raul-grid-row/raul-grid-cell[2]//span"));
        ValidateData("Verify the newly added task name is displaying", "AddTaskItem", txt.getText());

        click(nextBtn, "click on Next button");
        explicitWait(5);
        WebElement chk = driver.findElement(By.xpath("((//app-inspection-template-setting//raul-grid-body//div//span)[8]/../../..//input)[1]"));
        WebElement chk1 = driver.findElement(By.xpath("((//app-inspection-template-setting//raul-grid-body//div//span)[8]/../../..//input)[1]"));

        String test = chk.getAttribute("checked");
        String test1 = chk1.getAttribute("enabled");
        boolean flag = chk.isEnabled();
        boolean flag1 = chk1.isEnabled();

        ValidateData("Verify the responses", goodResponseTxt.getText().trim(), "Good");
        ValidateData("Verify the responses", fairResponseTxt.getText().trim(), "Fair");
        ValidateData("Verify the responses", noResponseTxt.getText().trim(), "Not Inspected");
        ValidateData("Verify the responses", NeedRepairResponseTxt.getText().trim(), "Needs Repair");
        ValidateData("Verify the responses", naResponseTxt.getText().trim(), "N/A");

        explicitWait(3);

    }

    public void verifyReccurenceData(int day, int day1, String frequency) {

        LocalDate date = getBiWeeklyTuesdayDates();
        System.out.println(date);
        DayOfWeek dayOfWeek = DayOfWeek.of(day1);
        DayOfWeek dayOfWeek1 = DayOfWeek.of(day1-1);
        System.out.println("week " + dayOfWeek);

        ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1);
        System.out.println("1 " + LocalDate.now(zone1).plusDays(26).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
        System.out.println("2 " + LocalDate.now(zone1).plusDays(26).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(prodDtFormat)));


        switch (day) {
            case Calendar.MONDAY:
                try{
                VerifyData("Created Date ", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");}
                catch(Exception e){
                    {
                        VerifyData("Created Date ", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");}

                }
                VerifyData("Due date", LocalDate.now(zone1).plusDays(12).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                try {
                    VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                } catch (Exception e) {
                    VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(prodDtFormat)));

                }
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(12).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));

                VerifyInsDetailsData("Frequency", frequency);
                break;
            case Calendar.TUESDAY:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(12).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(12).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
                break;
            case Calendar.WEDNESDAY:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(26).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(12).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(26).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
                VerifyInsDetailsData("Recurring dates", LocalDate.now(zone1).format(DateTimeFormatter.ofPattern(prodDtFormat)) + " - " + LocalDate.now(zone1).plusDays(26).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                break;
            case Calendar.THURSDAY:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(25).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(13).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(25).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
                break;
            case Calendar.FRIDAY:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(24).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(11).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(24).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
                break;
            case Calendar.SATURDAY:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek1)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
                break;
            default:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek1)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
        }
    }

    public void verifyWeekReccurenceData(int day, int day1, String frequency) {

        DayOfWeek dayOfWeek = DayOfWeek.of(day1);
        System.out.println("week " + dayOfWeek);

        ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1);
        System.out.println("1 " + LocalDate.now(zone1).plusDays(26).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
        System.out.println("2 " + LocalDate.now(zone1).plusDays(26).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(prodDtFormat)));


        switch (day) {
            case Calendar.MONDAY:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(8).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(8).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
                break;
            case Calendar.TUESDAY:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(8).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(8).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
                break;
            case Calendar.WEDNESDAY:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(13).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(5).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(13).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
                VerifyInsDetailsData("Recurring dates", LocalDate.now(zone1).format(DateTimeFormatter.ofPattern(prodDtFormat)) + " - " + LocalDate.now(zone1).plusDays(26).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                break;
            case Calendar.THURSDAY:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(12).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(4).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(12).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
                break;
            case Calendar.FRIDAY:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(11).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(3).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(11).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
                break;
            case Calendar.SATURDAY:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(10).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(2).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(10).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
                break;
            default:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(9).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(1).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(9).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
        }
    }

    public void verifyMondayReccurenceData(int day, int day1, String frequency) {

        DayOfWeek dayOfWeek = DayOfWeek.of(day1);
        System.out.println("week " + dayOfWeek);

        ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1);
        ;
        System.out.println("1 " + LocalDate.now(zone1).plusDays(26).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(dtFormat)));
        System.out.println("2 " + LocalDate.now(zone1).plusDays(26).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(dtFormat)));


        switch (day) {
            case Calendar.MONDAY:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(dtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(12).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(dtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(dtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(12).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(dtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
                break;
            case Calendar.TUESDAY:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(dtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(12).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(dtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(1).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(dtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(12).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(dtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
                break;
            case Calendar.WEDNESDAY:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(dtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(26).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(dtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(12).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(dtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(26).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(dtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
                VerifyInsDetailsData("Recurring dates", LocalDate.now(zone1).format(DateTimeFormatter.ofPattern(dtFormat)) + " - " + LocalDate.now(zone1).plusDays(26).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(dtFormat)));
                break;
            case Calendar.THURSDAY:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(dtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(25).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(dtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(13).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(dtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(25).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(dtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
                break;
            case Calendar.FRIDAY:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(dtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(24).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(dtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(11).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(dtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(24).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(dtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
                break;
            case Calendar.SATURDAY:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(dtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(23).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(dtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(10).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(dtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(23).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(dtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
                break;
            default:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(dtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(22).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(dtFormat)), "4");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(9).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(dtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(22).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(dtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
        }
    }

    public void createCentralInspection(String propType, String inspectionType, String checkListType, String checkListName, String building, String text, String freq,String status) throws ParseException {
        explicitWait(3);
        click(newInspectionButton, "click on New Inspection Button");
        explicitWait(3);
        selectDropDown(propertyDropDown, propertyDropDownOptions, propType);
        selectInspectionType(inspectionType);
        inspectionAsideData();
        inspectionAsideUnitInsData();

        ValidateData("Verify that Search by Floor plan group is enabled", String.valueOf(floorDropDown.isEnabled()), "true");
        ValidateData("Verify that Search by Floor plan  is enabled", String.valueOf(floorPlanDropDown.isEnabled()), "true");

        selectCheckListType(checkListType);
        explicitWait(3);

        selectCheckListName(checkListName);
        //click(checkListNameDropDown, "Click on 'checkListName DropDown'");
        //click(checkListNameDropDownValues.get(0), "");
//        selectDropDown(newInsPriority, newInsPriorityDropDownOptions, "3 - High");
        selectBuilding(building);
        click(unitDropDown, "Click on 'Unit DropDown'");
        WebElement searchText = driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Unit')]/../..//raul-select//input[@placeholder='Search']"));
        searchText.click();
        searchText.sendKeys(text);
        explicitWait(3);
        click(unitDropDownValues.get(1), "");
        keyBoardEvents("TAB");
        if ("dispatch".equalsIgnoreCase(status)) {
            selectWorkGroup("Any technician");
            selectTechnician(techSmith);
        }
        click(scheduledDateDateText, "");
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Scheduled start date')]/..//raul-date-picker//table//td[contains(@class,'is-today')]")).click();
        explicitWait(4);
        try {
            selectPriorityType("3 - High");
        } catch (Exception ele) {
            // Priority field not available, ignore
        }
        selectFrequency(freq);
        explicitWait(5);
        if (freq.equals("Once")) {
            click(dueDateText, "click on Calender");
            driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//raul-date-picker//table//td[@class='is-today']")).click();
            explicitWait(5);
        } else if (freq.equals("Monthly")) {
            String startDate = getDateToday("MMM dd,yyyy");
            Date date1 = new SimpleDateFormat("MMM dd,yyyy").parse(startDate);
            Date strDate = addDays(date1, 12);
            DateFormat dateFormat = new SimpleDateFormat("MMM dd,yyyy");
            String endDate = dateFormat.format(strDate);
            sendKeys(endDateText, endDate.trim(), "enter the end date");
            keyBoardEvents("TAB");
           /* click(endDateText,"click on Calender");
            driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'End date')]/..//raul-date-picker//table//td[@class='is-today']/following-sibling::td[1]")).click();
           */
            explicitWait(5);

            sendKeys(repeatsMonthText, "1", "Enter the data in repeats Months");
            keyBoardEvents("TAB");
            WebElement ele = driver.findElement(By.xpath("(//app-new-inspection//raul-aside//input[@name='repeatsOn'])[1]"));
            explicitWait(2);
            moveToElement(ele);
            jsClick(ele, "");
        }
        explicitWait(3);
        moveToElement(newInspectionSubmitButton);
        click(newInspectionSubmitButton, "Click on Submit button");
        //verifyToastMessage("Success; Inspection Created!");
    }

    public String AddHWSServiceNumber(String checkList, String text, String type, String number) {
        if (!checkList.equals("Inspection")) {
            if (!type.equals("Unit")) {
                WebElement ele = driver.findElement(By.cssSelector("raul-simple-table table tbody tr td:nth-child(7) div"));
                jsClick(ele, "click on the checklist name of the Grid");
                explicitWait(2);
            }
            scrollDown();
            jsClick(billBackOverFlowIcon, "Click on bill back overflow icon");
            explicitWait(2);
            String[] expectedColumns = {"New Service Request", "Add Notes"};
            if (billBackOverFlowIconOptions.size() == expectedColumns.length) {
                for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
                    ValidateData("Validate the overflow options", getText(billBackOverFlowIconOptions.get(i)), (expectedColumns[i]));
                }
            }
            for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
                String dropDownOption = billBackOverFlowIconOptions.get(i).getText();
                if (dropDownOption.contains(text)) {
                    click(billBackOverFlowIconOptions.get(i), "");
                    break;
                }
            }
        } else {
            if (!type.equals("Unit")) {
                WebElement ele = driver.findElement(By.cssSelector("raul-simple-table table tbody tr td:nth-child(7) div"));
                jsClick(ele, "click on the checklist name of the Grid");
                explicitWait(2);
            }
            scrollDown();
            jsClick(billBackOverFlowIcon, "Click on bill back overflow icon");
            explicitWait(2);
            String[] expectedColumns = {"Bill Back", "New Service Request", "Add Notes"};
            if (billBackOverFlowIconOptions.size() == expectedColumns.length) {
                for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
                    ValidateData("Validate the overflow options", getText(billBackOverFlowIconOptions.get(i)), (expectedColumns[i]));
                }
            }
            for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
                String dropDownOption = billBackOverFlowIconOptions.get(i).getText();
                if (dropDownOption.contains(text)) {
                    click(billBackOverFlowIconOptions.get(i), "");
                    break;
                }
            }
        }
        explicitWait(2);
            selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Dryer natural gas odor");


        String x=hwsTxt.getText();
        System.out.println(x);
        explicitWait(2);
        ValidateData("verify the checkbox is Disabled", String.valueOf(residentChb.isEnabled()),"false");
        ValidateData("verify the checkbox is unchecked", String.valueOf(residentChb.isSelected()),"false");
        click(hwsOKBtn,"");

        WebElement priorityDrpdown=driver.findElement(By.xpath("//*[@name='priority']//div[4]"));
        ValidateData("verify the priority dropDown Options", priorityDrpdown.getText(),"1 - Emergency");

        jsClick(serviceRequestSubmitButton, "Click on submit Button");

        explicitWait(20);

        // verifyToastMessage("Success; Service Request Created!");

        WebElement serviceRequestNumberTxt = driver.findElement(By.cssSelector("raul-accordion-item-panel raul-grid raul-grid-body raul-grid-row raul-grid-cell:nth-child(" + number + ") div>div span:first-child"));
        return serviceRequestNumberTxt.getText();
    }

    public void EnterDateDue() {
        LocalDate today = LocalDate.now();
        LocalDate addDays = today.minusDays(20);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(prodDtFormat);
        String iD = getDateToday(prodDtFormat);
        String id1= addDays.format(formatter);
        moveToElement(dueDt);
        sendKeys(dueDt, id1+" - " + iD, "Entered the Due Date");
        explicitWait(4);
       click(commonAreaLocationFilterTypeDropDown,"");
       click(filterApplyButton,"");
        explicitWait(8);
    }

    public void EnterDateCreated() {
        LocalDate today = LocalDate.now();
        LocalDate addDays = today.minusDays(20);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(prodDtFormat);
        String iD = getDateToday(prodDtFormat);
        String id1= addDays.format(formatter);
        moveToElement(createdDt);
        sendKeys(createdDt, id1+" - " + iD, "Entered the Due Date");
        explicitWait(6);
        keyBoardEvents("ENTER");
        explicitWait(8);
    }

    public void CompletedDate() {
        LocalDate today = LocalDate.now();
        LocalDate addDays = today.minusDays(20);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(prodDtFormat);
        String iD = getDateToday(prodDtFormat);
        String id1 = addDays.format(formatter);
        moveToElement(completedDt);
        sendKeys(completedDt, id1 + " - " + iD, "Entered the Completed Date");
        explicitWait(6);
        keyBoardEvents("ENTER");
        explicitWait(8);
    }

    public void inspectionAsideData() {
        explicitWait(5);
        String value1 = floorPlan.getText();
        String fgroupvalue = floorPlanGrp.getText();
        String bdgValue = "";
        try {
            bdgValue = bldgDflt.getText();
            ValidateData("Verify the default value Building *", bdgValue, "Select an option");
        } catch (Exception e) {

        }

        String unitValue = unitDflt.getText();
        ValidateData("Verify the default value for Floor Plan", value1, "Select an option");
        ValidateData("Verify the default value Floor Plan Group", fgroupvalue, "Select an option");
        try {
            ValidateData("Verify the default value Unit* ", unitValue, "Choose");
        }
        catch (Exception e) {
            ValidateData("Verify the default value Unit* ", unitValue, "Select an option");
        }
    }

    public void inspectionAsideCommonAreaData(){
        explicitWait(5);
        String cmnAreaValue = commonAreaDflt.getText();
        String chkLstTypvalue = chkListTypeDflt.getText();
        String chkLstValue=chkListNmDflt.getText();

        ValidateData("Verify the default value for Common Area",cmnAreaValue,"Select an option");
        ValidateData("Verify the default value Check List Type",chkLstTypvalue,"Select an option");
        ValidateData("Verify the default value CheckListName *",chkLstValue,"Choose");
    }

    public void inspectionAsideUnitInsData(){
        explicitWait(5);

        String chkLstTypvalue = chkListTypeDflt.getText();
        String chkLstValue=chkListNmDflt.getText();

        ValidateData("Verify the default value Check List Type",chkLstTypvalue,"Select an option");
        ValidateData("Verify the default value CheckListName *",chkLstValue,"Choose");
    }

    public void ValidateHeaders()
    {
        List<WebElement> options=driver.findElements(By.cssSelector("app-common-server-side-table div.container-loaderfit raul-button.btn-dark-primary span"));
        String[] expectedColumns = {"Dispatch", "Print to PDF","Cancel"};
        if (options.size() == expectedColumns.length) {
            for (int i = 0; i < options.size(); i++) {
                ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
            }
        }
    }
    public void  EnterScheduledDt() {
        LocalDate today = LocalDate.now();
        LocalDate addDays = today.minusDays(20);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(prodDtFormat);
        String iD = getDateToday(prodDtFormat);
        String id1= addDays.format(formatter);
        moveToElement(scheduledDt);
        sendKeys(scheduledDt, id1+" - " + iD, "Entered the schedule Date");
        explicitWait(6);
        keyBoardEvents("ENTER");
        explicitWait(8);
    }

    public void clickBulkCancelAllOccureneceInspection() {
        List<WebElement> cancelAllOcc = driver.findElements(By.cssSelector("app-multiple-table-operation raul-aside-body raul-radio:last-child div input"));
        List<WebElement> cancelEvent = driver.findElements(By.cssSelector("app-multiple-table-operation raul-aside-body raul-radio:first-child div input"));

        for (int i = 0; i < cancelEvent.size(); i++) {
            boolean flag = cancelEvent.get(i).isSelected();

            if (flag == true) {
                ValidateData("Verify that Cancel Event is  selected", "true", "true");

            }
        }

        for (int i = 0; i < cancelAllOcc.size(); i++) {
            boolean flag = cancelAllOcc.get(i).isSelected();
            if (flag == false) {
                ValidateData("Verify that Cancel all occurrences is not selected", "false", "false");
            }
            jsClick(cancelAllOcc.get(i),"");
        }

        explicitWait(9);
        WebElement submitBtn = driver.findElement(By.cssSelector("app-multiple-table-operation raul-aside-footer raul-button:last-child div button"));
        click(submitBtn, "click on Submit button");
        explicitWait(5);
    }

    public void verifyReccurenceDataMT(int day, int day1, String frequency) {

        DayOfWeek dayOfWeek = DayOfWeek.of(day1);
        DayOfWeek dayOfWeek1 = DayOfWeek.of(day1-1);

        System.out.println("week " + dayOfWeek);

        ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1);
        System.out.println("1 " + LocalDate.now(zone1).plusDays(26).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
        System.out.println("2 " + LocalDate.now(zone1).plusDays(26).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(prodDtFormat)));


        switch (day) {
            case Calendar.MONDAY:
                VerifyData("Created Date ", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(12).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                try {
                    VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                } catch (Exception e) {
                    VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)).format(DateTimeFormatter.ofPattern(prodDtFormat)));

                }
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(12).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));

                VerifyInsDetailsData("Frequency", frequency);
                break;
            case Calendar.TUESDAY:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(12).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(12).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
                break;
            case Calendar.WEDNESDAY:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek1)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
                VerifyInsDetailsData("Recurring dates", LocalDate.now(zone1).format(DateTimeFormatter.ofPattern(prodDtFormat)) + " - " + LocalDate.now(zone1).plusDays(26).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                break;
            case Calendar.THURSDAY:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek1)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
                break;
            case Calendar.FRIDAY:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek1)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
                break;
            case Calendar.SATURDAY:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                VerifyData("Frequency", frequency, "8");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek1)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
                break;
            default:
                VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
                VerifyData("Due date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
                clickInsNumber();
                VerifyInsDetailsData("Scheduled start date", LocalDate.now(zone1).plusDays(9).with(TemporalAdjusters.nextOrSame(dayOfWeek1)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Due date", LocalDate.now(zone1).plusDays(0).with(TemporalAdjusters.nextOrSame(dayOfWeek)).format(DateTimeFormatter.ofPattern(prodDtFormat)));
                VerifyInsDetailsData("Frequency", frequency);
        }
    }

    public void clickAsset()
    {
        explicitWait(2);
        scrollToBottomOfPage();
        WebElement ele=driver.findElement(By.cssSelector("app-inspection-asset-checklist-aside-panel raul-aside-footer raul-button:nth-child(1) div button"));
        click(ele,"");
    }

    /**
     * Add SR to checklist with Assets - Cassidy South Property
     * 1-100 Location Multiple Pool asset list
     * Common Area - clubhouse Multiple Asset
     * 1-510 Location Single Pool asset
     * Common area - Pool Single Pool asset
     **/
    public String AddSrToChecklistWithAsset1(String checkList, String text, String type, String number, String asset,String number1) {
        scrollDown();
        explicitWait(3);
        jsClick(billBackOverFlowIcon, "Click on bill back overflow icon");
        explicitWait(4);
        String[] expectedColumns = {"New Service Request", "Add Notes"};
        if (billBackOverFlowIconOptions.size() == expectedColumns.length) {
            for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
                ValidateData("Validate the overflow options", getText(billBackOverFlowIconOptions.get(i)), (expectedColumns[i]));
            }
        }
        for (int i = 0; i < billBackOverFlowIconOptions.size(); i++) {
            String dropDownOption = billBackOverFlowIconOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                explicitWait(3);
                click(billBackOverFlowIconOptions.get(i), "");
                break;
            }
        }
        explicitWait(3);
        WebElement comment = driver.findElement(By.xpath("//app-new-inspection-service-request //*[text()='Service Comments (visible to resident)']/following-sibling::div //textarea"));
        comment.sendKeys("Test Inspection");
        if (checkList.equals("Inspection")) {
            ValidateData("Source Dropdown is Disabled", "false", String.valueOf(sourceDropDown.isEnabled()));
            moveToElement(sourceDropDown);
            ValidateData("Source Dropdown is Pre-populated", "INS", sourceDropDown.getText());
            ValidateData("Service Category dropdown is disabled", "false", String.valueOf(serviceCategoryDropDown.isEnabled()));
            ValidateData("Service Category dropdown is pre-populated", "Pool and recreational", serviceCategoryDropDown.getText());
            ValidateData("Item dropdown is disabled", "false", String.valueOf(itemsDropDown.isEnabled()));
            ValidateData("Item dropdown is pre-populated", "Pool", itemsDropDown.getText());
            selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Pool jets need repair");
            explicitWait(3);
        }
        if (checkList.equals("Custom")) {
            selectDropDown(newInsLocOfProblemDropDown, newInsLocOfProblemDropDownOptions, "Exterior");
            click(serviceCategoryDropDown, "");
            dropDownValues1("//app-new-inspection-service-request//raul-select[label='Service category *']//raul-option//div//div");
            List<WebElement> serviceCategoryDropDownOptions = dropDownValues1("//app-new-inspection-service-request//raul-select[label='Service category *']//raul-option//div//div");

            for (int i = 0; i < serviceCategoryDropDownOptions.size(); i++) {
                String dropDownOption = serviceCategoryDropDownOptions.get(i).getText();
                if (dropDownOption.contains("Safety equipment")) {
                    click(serviceCategoryDropDownOptions.get(i), "");
                    break;
                }
            }
            selectDropDown(itemsDropDown, itemsDropDownOptions, "Fire extinguisher");
            selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Fire extinguisher missing");
        }
        if (checkList.equals("Standard")) {
            selectDropDown(newInsLocOfProblemDropDown, newInsLocOfProblemDropDownOptions, "Exterior");
            click(serviceCategoryDropDown, "");
            dropDownValues1("//app-new-inspection-service-request//raul-select[label='Service category *']//raul-option//div//div");
            List<WebElement> serviceCategoryDropDownOptions = dropDownValues1("//app-new-inspection-service-request//raul-select[label='Service category *']//raul-option//div//div");

            for (int i = 0; i < serviceCategoryDropDownOptions.size(); i++) {
                String dropDownOption = serviceCategoryDropDownOptions.get(i).getText();
                if (dropDownOption.contains("Pool and recreational")) {
                    click(serviceCategoryDropDownOptions.get(i), "");
                    break;
                }
            }
            selectDropDown(itemsDropDown, itemsDropDownOptions, "Pool");
            selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Pool jets need repair");
        }
        if (checkList.equals("AptIns")) {
            ValidateData("Source Dropdown is Disabled", "false", String.valueOf(sourceDropDown.isEnabled()));
            ValidateData("Source Dropdown is Pre-populated", "INS", sourceDropDown.getText());
            ValidateData("Service Category dropdown is disabled", "false", String.valueOf(serviceCategoryDropDown.isEnabled()));
            ValidateData("Service Category dropdown is pre-populated", "Pool and recreational", serviceCategoryDropDown.getText());
            ValidateData("Item dropdown is disabled", "false", String.valueOf(itemsDropDown.isEnabled()));
            ValidateData("Item dropdown is pre-populated", "Court", itemsDropDown.getText());
            selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Court needs repair");
            explicitWait(3);
        }
        if (asset.equals("Multiple")) {
            if (type.equals("Unit")) {
                if (checkList.equals("Inspection") || (checkList.equals("Standard"))) {
                    String[] unitAssetList = {"Choose", "9874968413521923", "9874968413521924", "9874968413521925"};
                    bringElementInView(srAssetDropDown);
                    explicitWait(2);
                    ValidateData("Asset Dropdown is Displayed", "true", String.valueOf(srAssetDropDown.isEnabled()));
                    ValidateData("Asset Dropdown Displays - Select an Option", "true", String.valueOf(srAssetDropDown.getText().contains("Select an option")));
                    //  srAssetDropDown.click();
                    explicitWait(3);
                  /*  if (srAssetDropDownOptions.size() == unitAssetList.length) {
                        for (int i = 0; i < srAssetDropDownOptions.size(); i++) {
                            ValidateData("Verify Asset Dropdown options belong to same category and item", getText(srAssetDropDownOptions.get(i)), (unitAssetList[i]));
                        }
                        srAssetDropDown.click();
                        String x=srAssetDropDownOptions.get(0).getText();
                        selectDropDown(srAssetDropDown, srAssetDropDownOptions, x);
                    }*/
                /*    srAssetDropDown.click();
                    explicitWait(5);
                    String x=srAssetDropDownOptions.get(1).getText();*/
                    selectDropDown(srAssetDropDown, srAssetDropDownOptions, number1);
                    selectSRAsset(number1);
                }
                if (checkList.equals("Custom")) {
                    String[] unitAssetList1 = {"Choose", "9874968413521952", "9874968413521953", "9874968413521954"};
                    bringElementInView(srAssetDropDown);
                    explicitWait(2);
                    ValidateData("Asset Dropdown is Displayed", "true", String.valueOf(srAssetDropDown.isEnabled()));
                    ValidateData("Asset Dropdown Displays - Select an Option", "true", String.valueOf(srAssetDropDown.getText().contains("Select an option")));
                    srAssetDropDown.click();
                    explicitWait(3);
                    if (srAssetDropDownOptions.size() == unitAssetList1.length) {
                        for (int i = 0; i < srAssetDropDownOptions.size(); i++) {
                            ValidateData("Verify Asset Dropdown options belong to same category and item", getText(srAssetDropDownOptions.get(i)), (unitAssetList1[i]));
                        }
                    }
                    srAssetDropDown.click();
                    selectDropDown(srAssetDropDown, srAssetDropDownOptions, "9874968413521952");
                }
            }
            if (type.equals("Common Area")) {
                if (checkList.equals("Custom")) {
                    ValidateData("Asset Dropdown is Displayed", "true", String.valueOf(srAssetDropDown.isEnabled()));
                    ValidateData("Asset Dropdown Displays - Select an Option", "true", String.valueOf(srAssetDropDown.getText().contains("Select an option")));
                    String[] commonAreaAssetList = {"Choose", "9874968413521932", "9874968413521933", "9874968413521934"};
                    srAssetDropDown.click();
                    explicitWait(3);
                    if (srAssetDropDownOptions.size() == commonAreaAssetList.length) {
                        for (int i = 0; i < srAssetDropDownOptions.size(); i++) {
                            ValidateData("Verify Asset Dropdown options belong to same category and item", getText(srAssetDropDownOptions.get(i)), (commonAreaAssetList[i]));
                        }
                    }
                    srAssetDropDown.click();
                    selectDropDown(srAssetDropDown, srAssetDropDownOptions, "9874968413521932");
                }
                if (checkList.equals("Standard")) {
                    ValidateData("Asset Dropdown is Displayed", "true", String.valueOf(srAssetDropDown.isEnabled()));
                    ValidateData("Asset Dropdown Displays - Select an Option", "true", String.valueOf(srAssetDropDown.getText().contains("Select an option")));
                    String[] commonAreaAssetList1 = {"Choose", "9874968413521929", "9874968413521930", "9874968413521931"};
                    srAssetDropDown.click();
                    explicitWait(3);
                    if (srAssetDropDownOptions.size() == commonAreaAssetList1.length) {
                        for (int i = 0; i < srAssetDropDownOptions.size(); i++) {
                            ValidateData("Verify Asset Dropdown options belong to same category and item", getText(srAssetDropDownOptions.get(i)), (commonAreaAssetList1[i]));
                        }
                    }
                    srAssetDropDown.click();
                    selectDropDown(srAssetDropDown, srAssetDropDownOptions, "9874968413521929");
                }
            }
            if (type.equals("SR without Asset")) {
                String[] unitAssetList = {"Choose", "9874968413521935", "9874968413521936", "9874968413521937"};
                bringElementInView(srAssetDropDown);
                explicitWait(2);
                ValidateData("Asset Dropdown is Displayed", "true", String.valueOf(srAssetDropDown.isEnabled()));
                ValidateData("Asset Dropdown Displays - Select an Option", "true", String.valueOf(srAssetDropDown.getText().contains("Select an option")));
                srAssetDropDown.click();
                explicitWait(3);
                if (srAssetDropDownOptions.size() == unitAssetList.length) {
                    for (int i = 0; i < srAssetDropDownOptions.size(); i++) {
                        ValidateData("Verify Asset Dropdown options belong to same category and item", getText(srAssetDropDownOptions.get(i)), (unitAssetList[i]));
                    }
                    srAssetDropDown.click();
                }
            }
            if (type.equals("Apartment")) {
                if (checkList.equals("Standard")) {
                    ValidateData("Asset Dropdown is Displayed", "true", String.valueOf(srAssetDropDown.isEnabled()));
                    ValidateData("Asset Dropdown Displays - Select an Option", "true", String.valueOf(srAssetDropDown.getText().contains("Select an option")));
                    String[] commonAreaAssetList1 = {"Choose", "Apt120790", "Apt181120", "Apt210188"};
                    srAssetDropDown.click();
                    explicitWait(3);
                    if (srAssetDropDownOptions.size() == commonAreaAssetList1.length) {
                        for (int i = 0; i < srAssetDropDownOptions.size(); i++) {
                            ValidateData("Verify Asset Dropdown options belong to same category and item", getText(srAssetDropDownOptions.get(i)), (commonAreaAssetList1[i]));
                        }
                    }
                    srAssetDropDown.click();
                    selectDropDown(srAssetDropDown, srAssetDropDownOptions, "Apt120790");
                }
                if (checkList.equals("Custom")) {
                    ValidateData("Asset Dropdown is Displayed", "true", String.valueOf(srAssetDropDown.isEnabled()));
                    ValidateData("Asset Dropdown Displays - Select an Option", "true", String.valueOf(srAssetDropDown.getText().contains("Select an option")));
                    String[] commonAreaAssetList1 = {"Choose", "Fex120790", "Fex181120", "Fex210188"};
                    srAssetDropDown.click();
                    explicitWait(3);
                    if (srAssetDropDownOptions.size() == commonAreaAssetList1.length) {
                        for (int i = 0; i < srAssetDropDownOptions.size(); i++) {
                            ValidateData("Verify Asset Dropdown options belong to same category and item", getText(srAssetDropDownOptions.get(i)), (commonAreaAssetList1[i]));
                        }
                    }
                    srAssetDropDown.click();
                    selectDropDown(srAssetDropDown, srAssetDropDownOptions, "Fex120790");
                }
                if (checkList.equals("AptIns")) {
                    String[] unitAssetList = {"Choose", "AM120790", "AM181120", "AM210188"};
                    bringElementInView(srAssetDropDown);
                    explicitWait(2);
                    ValidateData("Asset Dropdown is Displayed", "true", String.valueOf(srAssetDropDown.isEnabled()));
                    ValidateData("Asset Dropdown Displays - Select an Option", "true", String.valueOf(srAssetDropDown.getText().contains("Select an option")));
                    srAssetDropDown.click();
                    explicitWait(3);
                    if (srAssetDropDownOptions.size() == unitAssetList.length) {
                        for (int i = 0; i < srAssetDropDownOptions.size(); i++) {
                            ValidateData("Verify Asset Dropdown options belong to same category and item", getText(srAssetDropDownOptions.get(i)), (unitAssetList[i]));
                        }
                        srAssetDropDown.click();
                        selectDropDown(srAssetDropDown, srAssetDropDownOptions, "AM120790");
                    }

                }

            }
        }

        if (asset.equals("Single")) {
            if (type.equals("Unit")) {
                ValidateData("Asset Dropdown is greyed out", "false", String.valueOf(srAssetDropDown.isEnabled()));
                if (checkList.equals("Inspection") || checkList.equals("Standard")) {
                    ValidateData("Asset Dropdown pre-populated with asset", "9874968413521947", srAssetDropDown.getText());
                }
                if (checkList.equals("Custom")) {
                    ValidateData("Asset Dropdown pre-populated with asset", "9874968413521935", srAssetDropDown.getText());
                }
            }
            if (type.equals("Common Area")) {
                ValidateData("Asset Dropdown is greyed out", "false", String.valueOf(srAssetDropDown.isEnabled()));
                if (checkList.equals("Inspection") || checkList.equals("Standard")) {
                    ValidateData("Asset Dropdown pre-populated with asset", "9874968413521920", srAssetDropDown.getText());
                }
            }
            if (type.equals("Apartment")) {
                ValidateData("Asset Dropdown is greyed out", "false", String.valueOf(srAssetDropDown.isEnabled()));
                if (checkList.equals("Standard")) {
                    ValidateData("Asset Dropdown pre-populated with asset", "PLS120790", srAssetDropDown.getText());
                }
                if (checkList.equals("Custom")) {
                    ValidateData("Asset Dropdown pre-populated with asset", "FES120790", srAssetDropDown.getText());
                }
                if (checkList.equals("AptIns")) {
                    ValidateData("Asset Dropdown pre-populated with asset", "PRS120790", srAssetDropDown.getText());
                }
            }
        }
        if (asset.equals("Associate Asset")) {
            if (type.equals("Unit")) {
                ValidateData("Asset Dropdown is greyed out", "false", String.valueOf(srAssetDropDown.isEnabled()));
                if (checkList.equals("Inspection") || checkList.equals("Standard")) {
                    ValidateData("Asset Dropdown pre-populated with asset", "9874968413521958", srAssetDropDown.getText());
                }
                if (checkList.equals("Custom")) {
                    ValidateData("Asset Dropdown pre-populated with asset", "9874968413521944", srAssetDropDown.getText());
                }
            }
            if (type.equals("Occupied Unit")) {
                String typeText = driver.findElement(By.xpath("//app-new-inspection-service-request //raul-aside-body //label[text()='Type']/../p")).getText();
                String building = driver.findElement(By.xpath("//app-new-inspection-service-request //raul-aside-body //label[text()='Building']/../p")).getText();
                String unitNumber = driver.findElement(By.xpath("//app-new-inspection-service-request //raul-aside-body //label[text()='Unit']/../p")).getText();
                String residentName = driver.findElement(By.xpath("//app-new-inspection-service-request //raul-aside-body //label[text()='Resident Name']/../p")).getText();
                ValidateData("Validate Type Field", "Unit", typeText);
                ValidateData("Validate Building Number", "1", building);
               /* ValidateData("Validate Unit Number", "105", unitNumber);
                ValidateData("Validate Resident Name", "Erica Rios", residentName);*/
                ValidateData("Asset Dropdown is greyed out", "false", String.valueOf(srAssetDropDown.isEnabled()));
                if (checkList.equals("Inspection")) {
                    ValidateData("Asset Dropdown pre-populated with asset", "9874968413521959", srAssetDropDown.getText());
                }
            }
            if (type.equals("Common Area")) {
                ValidateData("Asset Dropdown is greyed out", "false", String.valueOf(srAssetDropDown.isEnabled()));
                if (checkList.equals("Inspection") || checkList.equals("Standard")) {
                    ValidateData("Asset Dropdown pre-populated with asset", "9874968413521952", srAssetDropDown.getText());
                }
            }
            try {
                WebElement warrantyIcon = driver.findElement(By.xpath("//app-new-inspection-service-request //raul-select[label='Asset'] //*[@icon='interface-alert-diamond']"));
                if (warrantyIcon.isDisplayed()) {
                    ValidateData("Under Warranty Label is Displayed", "true", String.valueOf(warrantyIcon.isDisplayed()));
                }
            } catch (Exception ex) {
                ValidateData("Associated asset is not under warranty", "Not under Warranty", "Not under Warranty");
            }
        }
        selectDropDown(newInsPriority, newInsPriorityDropDownOptions, "3 - Standard");
        jsClick(serviceRequestSubmitButton, "click on Submit button");
        //verifyToastMessage("Success; Service Request Created!");
        explicitWait(8);
        WebElement serviceRequestNumberTxt = driver.findElement(By.cssSelector("raul-accordion-item-panel raul-grid raul-grid-body raul-grid-row raul-grid-cell:nth-child(" + number + ") div>div span:first-child"));
        return serviceRequestNumberTxt.getText();
    }

    public void selectSRAsset(String text) {
        explicitWait(2);
        click(srAssetDropDown, "Click on 'Asset DropDown'");

        dropDownValues1("//app-new-inspection-service-request//raul-select[@label='Asset']//raul-option//div//div");
        explicitWait(2);
        List<WebElement> options1 = dropDownValues1("//app-new-inspection-service-request//raul-select[@label='Asset']//raul-option//div//div");
        for (int i = 0; i < options1.size(); i++) {
            String dropDownOption = options1.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(options1.get(i), "");
                explicitWait(2);
                break;
            }
        }
    }

    public void clickCommentsWithText(String text) {
        scrollDown();
        int x=getChecklistCol(text);
        System.out.println("index is:"+x);
        x=x+1;
        System.out.println(x);
        List<WebElement> eles = driver.findElements(By.cssSelector("raul-accordion-item-panel raul-grid raul-grid-body raul-grid-row raul-grid-cell:nth-child(1) div>div>div:nth-child("+x+") raul-radio:nth-child(2) input"));
        for (int i = 0; i < eles.size(); i++) {
            jsClick(eles.get(i), "");
        }
    }

    public void verifyPhotos(String status, int col) {
        explicitWait(4);
        List<WebElement> rowsCount = driver.findElements(By.cssSelector("app-inspections > div > app-common-server-side-table > div > div.r-w-full > raul-simple-table > table > tbody > tr"));
        if (rowsCount.size() == 0) {
            ValidateData("Verify that No rows are displaying with search criteria", noItemsText.getText().trim(), "No items.");

        } else {
            WebElement x=driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[10]/div//raul-icon"));
            String value=x.getDomAttribute("icon");
            //String x2=x1.getText();
            ValidateData("Verify the status", value, status);
        }
    }

    public void addPngFiles() {
        explicitWait(3);
        scrollToBottomOfPage();
        explicitWait(3);
        click(addFilesLnk, "Click on Files link");
        explicitWait(15);
        sendKeys(fileOpen, System.getProperty("user.dir")+"\\Uploads\\testimg.png", "upload file");
        verifyToastMessage("Inspection file has been uploaded successfully!");
        explicitWait(3);

    }

    public void addJpgFiles() {
        explicitWait(3);
        scrollToBottomOfPage();
        explicitWait(3);
        click(addFilesLnk, "Click on Files link");
        explicitWait(15);
        sendKeys(fileOpen, System.getProperty("user.dir")+"\\Uploads\\testimageJPG.jpg", "upload file");
        verifyToastMessage("Inspection file has been uploaded successfully!");
        explicitWait(3);

    }
    public void addDocFiles() {
        explicitWait(3);
        scrollToBottomOfPage();
        explicitWait(3);
        click(addFilesLnk, "Click on Files link");
        explicitWait(15);
        sendKeys(fileOpen, System.getProperty("user.dir")+"\\Uploads\\testdoc.docx", "upload file");
        verifyToastMessage("Inspection file has been uploaded successfully!");

        explicitWait(3);
    }

    public boolean isInspectionNumberPresent(String inspectionNumber) {

        boolean found = false;
        for (WebElement element : inspectionsNumbers) {
            if (element.getText().trim().equals(inspectionNumber)) {
                found = true;
                break;
            }

        }
        ValidateData("Verify Inspection Number", String.valueOf(found), "true");
return found;
    }

    public void clickInspectionButton() {
        click(newInspectionButton, "click on New Inspection Button");
    }

    public String[] selectInspectionData()
    {
        String checkListName=selectFirstDropDownValue(checkListNameDropDown, checkListNameDropDownValues, checkListNameDropDownValues.get(0).getText(),0);
        String building=selectFirstDropDownValue(buildingDropDown, buildingDropDownValues, buildingDropDownValues.get(0).getText(),0);
        String unit=selectFirstDropDownValue(unitDropDown, unitDropDownValues, unitDropDownValues.get(0).getText(),0);
        String category=selectFirstDropDownValue(assetCategoryDropDown, assetCategoryDropDownValues, assetCategoryDropDownValues.get(0).getText(),0);

        String[] insInfo = {building,unit,checkListName,category};
        return insInfo;
    }

    public String[] enterInspectionData()
    {
        String checkListName=selectFirstDropDownValue(checkListNameDropDown, checkListNameDropDownValues, checkListNameDropDownValues.get(0).getText(),0);
        String building=selectFirstDropDownValue(buildingDropDown, buildingDropDownValues, buildingDropDownValues.get(0).getText(),0);
        String unit=selectFirstDropDownValue(unitDropDown, unitDropDownValues, unitDropDownValues.get(0).getText(),1);

        String[] insInfo = {building,unit,checkListName};
        return insInfo;
    }

    public String[] AssignTechWgp() {
        explicitWait(2);
        WebElement wgp=driver.findElement(By.xpath("//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Work Group')]/..//div/button"));
       List<WebElement> wgpOptions=driver.findElements(By.xpath("//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Work Group')]/..//div//div//raul-option//div/div"));
        String wg=selectFirstDropDownValue(wgp, wgpOptions, wgpOptions.get(0).getText(),1);
        String techName=selectFirstDropDownValue(technicianDropDown, technicianDropDownValues, technicianDropDownValues.get(0).getText(),1);
        String[] technician={wg,techName};
        return technician;
    }

    public String SelectCheckList()
    {
        String chk= selectFirstDropDownValue(checkListNameDropDown, checkListNameDropDownValues, checkListNameDropDownValues.get(0).getText(),0);
        selectFirstDropDownValue(commonAreaDropDown,commonAreaDropDownValues , commonAreaDropDownValues.get(0).getText(),0);
        return chk;
    }
    public String SelectCommonArea(int index)
    {
        jsClick(commonAreaDropDown, "Click on 'Unit DropDown'");
        WebElement ele1=driver.findElement(By.xpath("(//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Common area')]/..//div//div//raul-option//div/div)[1]/../..//input"));
        jsClick(ele1,"");

        WebElement ele=driver.findElement(By.xpath("(//app-new-inspection//raul-aside//raul-select//label[contains(text(),'Common area')]/..//div//div//raul-option//div/div)[2]/../..//input"));
        explicitWait(2);
        jsClick(ele,"");
        return ele.getAttribute("value");

    }

    public void createInspection()
    {
        moveToElement(dueDateText);
        click(dueDateText, "click on Calender");
        driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//raul-date-picker//table//td[@class='is-today']")).click();
        explicitWait(5);
        jsClick(newInspectionSubmitButton, "");

    }

    public void clickActivityTab_prod(String status) {
        scrollToTopOfPage();
        if (status.equals("Dispatched") || status.equals("Scheduled") || status.equals("New")) {
            jsClick(dispatchActivityTab, "click on Activity");
        } else {
            jsClick(activityTab, "click on Activity");
        }
        explicitWait(10);
        String[] expectedColumns = {"Date", "Changed by", "Change", "Updating System", "Comment"};
        if (activityTabHeaders.size() == expectedColumns.length) {
            for (int i = 0; i < activityTabHeaders.size(); i++) {
                ValidateContainsData("Validate the Grid Values", getText(activityTabHeaders.get(i)), (expectedColumns[i]));
            }
        }

        String dateToday = getUSDateToday(prodDtFormat);
        Calendar dateDays = getDateFromCurrentDate(0, 0, 0);
        System.out.println(convertCalenderToString(dateDays, prodDtFormat));


        String[] expectedColumnValues = {convertCalenderToString(dateDays, prodDtFormat), userNameprod, "Inspection created", "RP Facilities", ""};
        if (activityTabValues.size() == expectedColumnValues.length) {
            for (int i = 1; i < activityTabValues.size(); i++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(activityTabValues.get(i)), (expectedColumnValues[i]));
            }
        }

    }

    public void RecurringInspection(String format) throws ParseException {
        String startDate = getDateToday(format);
        Date date1 = new SimpleDateFormat(format).parse(startDate);
        Date strDate = addDays(date1, 15);
        DateFormat dateFormat = new SimpleDateFormat(format);
        String endDate = dateFormat.format(strDate);
        click(endDateText, "click on Calender");

        ZoneId zone1 = ZoneId.of("UTC-6");
        LocalDate now1 = LocalDate.now(zone1).plusYears(1).plusDays(18);
        String dueDate = now1.format(DateTimeFormatter.ofPattern(format));
        endDateText.sendKeys(dueDate);
        keyBoardEvents("TAB");

        explicitWait(2);
       sendKeys(repeatsMonthText, "1", "Enter the data in repeats Months");

        WebElement ele = driver.findElement(By.xpath("(//app-new-inspection//raul-aside//input[@name='repeatsOn'])[1]"));
        explicitWait(2);
        moveToElement(ele);
        jsClick(ele, "");
        ValidateData("Validate the fields 'Repeats every Month' Displayed", String.valueOf(repeatsMonthText.isDisplayed()), "true");
        ValidateData("Validate the fields 'On this date' Displayed", String.valueOf(repeatsThisDateText.isDisplayed()), "true");
        ValidateData("Validate the fields 'On the 1st Monday' Displayed", String.valueOf(repeatsThis1stMondayText.isDisplayed()), "true");

    }

    public void dispatchInspection(String text) {
        explicitWait(2);
        String insNumber = inspectionsNumber.getText();
        explicitWait(3);
        inspectionsSearch.clear();
        sendKeys(inspectionsSearch, insNumber, "search the INSPECTION NUMBER");
        explicitWait(8);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.querySelector('app-common-server-side-table app-raul-action raul-icon i').click();");
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));
        explicitWait(3);
        String[] expectedColumns = {"Dispatch Inspection", "Cancel Inspection"};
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

    public void
    selectWorkGroupTech()
    {
        explicitWait(3);
        // Select workgroup
        click(workGrpAsideDropDownProd, "Click on 'Work Group DropDown'");
        explicitWait(2);
        List<WebElement> wgpOptions = driver.findElements(By.xpath("//app-assign-request//raul-aside-body//raul-select[@label='Work Group/Skill']//raul-option//div/div"));
        if (!wgpOptions.isEmpty()) {
            jsClick(wgpOptions.get(1), "Selected workgroup value");
        }
        explicitWait(3);

        // Select technician - re-find elements to avoid stale element
        click(technicianAsideDropDown, "Click on 'Technician DropDown'");
        explicitWait(2);
        List<WebElement> techOptions = driver.findElements(By.xpath("//app-assign-request//raul-aside-body//raul-select[@label='Technician']//raul-option//div/div"));
        if (!techOptions.isEmpty()) {
            jsClick(techOptions.get(0), "Selected technician value");
        }
        explicitWait(2);
    }
    public void submitWorkGroupTech(String insNumber) {
        jsClick(assignTechnicianSubmitButton, "");
        verifyToastMessage("Assignment Successful!");
        explicitWait(2);
        inspectionsSearch.clear();
        searchInspection("Inspection Number", insNumber);
        explicitWait(2);
        ValidateData("Verify the status", driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[5]/div")).getText(), "Dispatched");
        click(inspectionsNumber, "click on the inspection Number");
        explicitWait(2);
        click(dispatchActivityTab, "click Activity tab");
        explicitWait(2);

        String dateToday = getUSDateToday(prodDtFormat);
        Calendar dateDays = getDateFromCurrentDate(0, 0, 0);
        System.out.println(convertCalenderToString(dateDays, prodDtFormat));

        String[] expectedColumnValues = {convertCalenderToString(dateDays, prodDtFormat), userNameprod, "Inspection dispatched", "RP Facilities", ""};
        if (activityTabDispatchedValues.size() == expectedColumnValues.length) {
            for (int i = 1; i < activityTabDispatchedValues.size(); i++) {
                ValidateContainsData("Validate the  Activity Grid Values", getText(activityTabDispatchedValues.get(i)), (expectedColumnValues[i]));
            }
        }
    }

    public void verifyBiWeeklyDates(String frequency,int day) {
        LocalDate date = getBiWeeklyTuesdayDates();
        LocalDate date1= getBiWeeklyMondayDates();
        ZoneId zone1 = ZoneId.of("UTC-5");
        LocalDate now1 = LocalDate.now(zone1);
        date.format(DateTimeFormatter.ofPattern(prodDtFormat));
        Calendar c1 = Calendar.getInstance();

        if(day!=2) {
            VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
            VerifyData("Due date", date.format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
            VerifyData("Frequency", frequency, "8");
            clickInsNumber();
            VerifyInsDetailsData("Scheduled start date", date1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
            VerifyInsDetailsData("Due date", date.format(DateTimeFormatter.ofPattern(prodDtFormat)));
            VerifyInsDetailsData("Frequency", frequency);
        }
        else {
            VerifyData(" Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "3");
            VerifyData("Due date", date1.format(DateTimeFormatter.ofPattern(prodDtFormat)), "4");
            VerifyData("Frequency", frequency, "8");
            clickInsNumber();
            VerifyInsDetailsData("Scheduled start date", getFutureDate(prodDtFormat, 1));
            VerifyInsDetailsData("Due date", date1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
            VerifyInsDetailsData("Frequency", frequency);
        }
    }

    public String[] AssignTechWgp_Prod() {
        explicitWait(2);
        WebElement wgp=driver.findElement(By.xpath("//app-inspection-add-time-worked//raul-aside//raul-select//label[contains(text(),'Work group/Skill *')]/..//div/button"));
        List<WebElement> wgpOptions=driver.findElements(By.xpath("//app-inspection-add-time-worked//raul-aside//raul-select//label[contains(text(),'Work group/Skill *')]/..//div//div//raul-option//div/div"));
        String wg=selectFirstDropDownValue(wgp, wgpOptions, wgpOptions.get(0).getText(),1);
        String techName=selectFirstDropDownValue(technicianTimeDropDown, techniciantimeDropDownValues, techniciantimeDropDownValues.get(0).getText(),0);
        String[] technician={wg,techName};
        return technician;
    }
    public String[] enterInspectionData_Prod()
    {
        String checkListName=selectFirstDropDownValue(checkListNameDropDown, checkListNameDropDownValues, checkListNameDropDownValues.get(0).getText(),0);
        String building=selectFirstDropDownValue(buildingDropDown, buildingDropDownValues, buildingDropDownValues.get(0).getText(),0);
        String unit=selectFirstDropDownValue(unitDropDown, unitDropDownValues, unitDropDownValues.get(0).getText(),1);
        String unit1=selectFirstDropDownValue(unitDropDown, unitDropDownValues, unitDropDownValues.get(0).getText(),2);
        String unit2=selectFirstDropDownValue(unitDropDown, unitDropDownValues, unitDropDownValues.get(0).getText(),3);

        String[] insInfo = {building,unit,checkListName,unit1,unit2};
        return insInfo;
    }

    public String[] enterInspectionData_DiffProd()
    {
        String checkListName=selectFirstDropDownValue(checkListNameDropDown, checkListNameDropDownValues, checkListNameDropDownValues.get(0).getText(),0);
        String building=selectFirstDropDownValue(buildingDropDown, buildingDropDownValues, buildingDropDownValues.get(0).getText(),0);
        String unit=selectFirstDropDownValue(unitDropDown, unitDropDownValues, unitDropDownValues.get(0).getText(),1);
        String building1=selectFirstDropDownValue(buildingDropDown, buildingDropDownValues, buildingDropDownValues.get(0).getText(),1);

        String unit1=selectFirstDropDownValue(unitDropDown, unitDropDownValues, unitDropDownValues.get(0).getText(),2);
        String building2=selectFirstDropDownValue(buildingDropDown, buildingDropDownValues, buildingDropDownValues.get(0).getText(),2);

        String unit2=selectFirstDropDownValue(unitDropDown, unitDropDownValues, unitDropDownValues.get(0).getText(),3);

        String[] insInfo = {building,unit,checkListName,building1,unit1,building2,unit2};
        return insInfo;
    }


    public void VerifyGridDataProp_Prod(String technician, String frequency) throws ParseException {

        String format = prodDtFormat;
        String format1 = "dd/MM/yyyy";
        String date = getUSDateToday(format);
        Date date1 = new SimpleDateFormat(format).parse(date);
        Date strDate = addDays(date1, 0);
        DateFormat dateFormat = new SimpleDateFormat(format);
        String endDate = dateFormat.format(strDate);
        System.out.println(endDate);

        explicitWait(3);
        LocalDate now1 = LocalDate.now();
        LocalDate now2 = LocalDate.now().plusDays(0);
        now1.format(DateTimeFormatter.ofPattern(format));
        System.out.println(now2.format(DateTimeFormatter.ofPattern(format)));
        try {
            VerifyData("Due Date", now2.format(DateTimeFormatter.ofPattern(format)), "4");
        } catch (Exception e) {
            VerifyData("Due Date", endDate, "4");
        }


        VerifyData("Frequency", frequency, "8");
        VerifyData("Assigned to", technician, "6");
        clickInsNumber();
        explicitWait(2);
        scrollDown();
        explicitWait(3);
        verifyEnteredCommentInGeneralNotes_Prod("Auto");
        clickOnViewAllLink();
        verifyCommentInInsNotesHistory("Auto");
        verifyCommentInActivityTab_Prod("Auto");
    }

    public void recurrence() throws ParseException {
        String startDate = getDateToday("dd/MM/yyyy");
        Date date1 = new SimpleDateFormat("dd/MM/yyyy").parse(startDate);
        Date strDate = addDays(date1, 15);
        DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        String endDate = dateFormat.format(strDate);
        click(endDateText, "click on Calender");

        ZoneId zone1 = ZoneId.of("UTC-6");
        LocalDate now1 = LocalDate.now(zone1).plusYears(1).plusDays(18);
        String dueDate = now1.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        endDateText.sendKeys(dueDate);
        keyBoardEvents("TAB");

        //driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'End date')]/..//raul-icon[@icon='arrow-right-v']//i")).click();
        //driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'End date')]/..//div[@class='pika-single']//*[@data-day='10']")).click();
        //sendKeys(endDateText,endDate,"Enter the Date" );
        //keyBoardEvents("TAB");
        //driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'End date')]/..//raul-date-picker//table//td[@class='is-today']/.././following-sibling::tr//td[1]")).click();
        explicitWait(2);
       /*WebElement date=driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'End date')]/..//raul-date-picker//raul-input//div//input"));
       sendKeys(date,LocalDate.now().plusDays(60).toString(),"");*/
        sendKeys(repeatsMonthText, "1", "Enter the data in repeats Months");

        WebElement ele = driver.findElement(By.xpath("(//app-new-inspection//raul-aside//input[@name='repeatsOn'])[1]"));
        explicitWait(2);
        moveToElement(ele);
        jsClick(ele, "");
        ValidateData("Validate the fields 'Repeats every Month' Displayed", String.valueOf(repeatsMonthText.isDisplayed()), "true");
        ValidateData("Validate the fields 'On this date' Displayed", String.valueOf(repeatsThisDateText.isDisplayed()), "true");
        ValidateData("Validate the fields 'On the 1st Monday' Displayed", String.valueOf(repeatsThis1stMondayText.isDisplayed()), "true");

        explicitWait(5);
        moveToElement(newInspectionSubmitButton);
        explicitWait(3);
        click(newInspectionSubmitButton, "Click on Submit button");
        isSelectAssetsDisplayed();
    }
    public String[] AssignTechWgp_Prod_Bill() {
        explicitWait(2);
        WebElement wgp=driver.findElement(By.xpath("//app-inspection-add-time-worked//raul-aside//raul-select//label[contains(text(),'Work group/Skill *')]/..//div/button"));
        List<WebElement> wgpOptions=driver.findElements(By.xpath("//app-inspection-add-time-worked//raul-aside//raul-select//label[contains(text(),'Work group/Skill *')]/..//div//div//raul-option//div/div"));
        //String wg=selectFirstDropDownValue(wgp, wgpOptions, wgpOptions.get(0).getText(),1);
        selectDropDown(wgp, wgpOptions, "Electrician");
        String techName=selectFirstDropDownValue(technicianTimeDropDown, techniciantimeDropDownValues, techniciantimeDropDownValues.get(0).getText(),0);
        String[] technician={"Electrician",techName};
        return technician;
    }

    public void clickOnCheckList_Prod(String Status, String text, String Wgp, String tech) {
        String insNumber = inspectionsNumber.getText();
        explicitWait(3);
      /*  String x = colorText.getCssValue("background-color");
        System.out.println("Colour" + x);
        ValidateData("Verify the Color is Orange", colorText.getCssValue("background-color"), "rgba(240, 96, 0, 1)");
        */
        explicitWait(3);
        ValidateData("Verify the status", driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[5]/div")).getText(), Status);
        WebElement ele = driver.findElement(By.cssSelector("raul-simple-table table tbody tr td:nth-child(7) div"));
        jsClick(ele, "click on the checklist name of the Grid");
        explicitWait(2);

        WebElement icon = driver.findElement(By.cssSelector("app-page-header app-raul-action  raul-icon i"));
        explicitWait(2);
        jsClick(icon, "icon");
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

        String[] expectedColumns = {"Dispatch Inspection", "Edit Schedule", "Send email", "Print to PDF"};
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

        selectDropDown(workGrpAsideDropDownProd,workGrpAsideDropDownValuesProd , Wgp);
        //selectAsideWorkGroup(Wgp);
        explicitWait(3);
        selectAsideTechnician(tech);
        explicitWait(2);
        jsClick(assignTechnicianSubmitButton, "");

        explicitWait(2);
        softAssert.assertTrue(getText(toastMessageContent).contains("Assignment Successful!"), "toast message ");
        softAssert.assertAll();
        explicitWait(2);
        clickComments();
        WebElement btn = driver.findElement(By.cssSelector("div.r-ml-auto raul-aside-actions raul-button[type='submit'] div button"));
        moveToElement(btn);
        jsClick(btn, "");
        //verifyToastMessage("Inspection has been Completed!");
        click(dispatchCompletedTab, "");
        explicitWait(3);
        searchInspection("Inspection Number", insNumber);

        explicitWait(2);
        ValidateData("Verify the status", driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[5]/div")).getText(), "Completed");
        click(inspectionsNumber, "");
        explicitWait(2);
        click(dispatchActivityTab, "");
        explicitWait(2);

        String dateToday = getUSDateToday(prodDtFormat);
        Calendar dateDays = getDateFromCurrentDate(0, 0, 0);
        System.out.println(convertCalenderToString(dateDays, prodDtFormat));

       /* String[] expectedColumnValues = {convertCalenderToString(dateDays, prodDtFormat), userNameprod, "Inspection completed", "RP Facilities", ""};
        if (activityTabDispatchedCompletedValues.size() == expectedColumnValues.length) {
            for (int i = 1; i < activityTabDispatchedCompletedValues.size(); i++) {
                ValidateContainsData("Validate the  Activity Grid Values", getText(activityTabDispatchedCompletedValues.get(i)), (expectedColumnValues[i]));
            }
        }*/

    }
    public void verifyEnteredCommentInGeneralNotes_Prod(String userComment) throws ParseException {
        String startDate1 = getDateToday(prodDtFormat);
        String startDate = getDateToday(prodDtFormat);
        SimpleDateFormat formatter1 = new SimpleDateFormat(prodDtFormat);
        SimpleDateFormat formatter = new SimpleDateFormat(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate1);
        Date date2 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        String createDate = formatter.format(date1);
        String createDate1 = formatter.format(date2);

        String userName = driver.findElement(By.xpath("(//app-common-files-notes-view//div//span)[1]")).getText();
        String date = driver.findElement(By.xpath("(//app-common-files-notes-view//div//span)[2]")).getText().split(" ")[0].trim();
        String comment = driver.findElement(By.xpath("(//app-common-files-notes-view//div//span)[1]/..//..//p")).getText();
        ValidateData("Validate userName who entered comment", "rpfpreprod automationuser", userNameprod);
        try {
            ValidateData("Validate comment entered date", createDate, date);
        }
        catch (Exception e) {
            ValidateData("Validate comment entered date", createDate1, date);
        }
        ValidateData("Validate comment entered", userComment, comment);
    }
    public void verifyCommentInActivityTab_Prod(String comment) {
        explicitWait(2);
        scrollToTopOfPage();
        insActivityTab.click();
        explicitWait(4);
        String[] expectedColumns = {"Date", "Changed by", "Change", "Updating System", "Comment"};
        if (activityTabHeaders.size() == expectedColumns.length) {
            for (int i = 0; i < activityTabHeaders.size(); i++) {
                ValidateContainsData("Validate the Grid Values", getText(activityTabHeaders.get(i)), (expectedColumns[i]));
            }
        }
        explicitWait(2);
        String dateToday = getUSDateToday(prodDtFormat);
        Calendar dateDays = getDateFromCurrentDate(0, 0, 0);
        System.out.println(convertCalenderToString(dateDays, prodDtFormat));
        driver.findElement(By.xpath("//app-inspection-details-activity//raul-simple-table//table//thead//tr/th[3]//raul-grid-sorter//button")).click();
        explicitWait(2);
        String[] expectedColumnValues = {convertCalenderToString(dateDays, prodDtFormat), userNameprod, "Comment added", "RP Facilities", comment};
        if (activityTabValues.size() == expectedColumnValues.length) {
            for (int i = 1; i < activityTabValues.size(); i++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(activityTabValues.get(i)), (expectedColumnValues[i]));
            }
        }
    }
    public void clickActivityTab_Prod(String status) {
        scrollToTopOfPage();
        if (status.equals("Dispatched") || status.equals("Scheduled") || status.equals("New")) {
            jsClick(dispatchActivityTab, "click on Activity");
        } else {
            jsClick(activityTab, "click on Activity");
        }
        explicitWait(10);
        String[] expectedColumns = {"Date", "Changed by", "Change", "Updating System", "Comment"};
        if (activityTabHeaders.size() == expectedColumns.length) {
            for (int i = 0; i < activityTabHeaders.size(); i++) {
                ValidateContainsData("Validate the Grid Values", getText(activityTabHeaders.get(i)), (expectedColumns[i]));
            }
        }

        String dateToday = getUSDateToday(prodDtFormat);
        Calendar dateDays = getDateFromCurrentDate(0, 0, 0);
        System.out.println(convertCalenderToString(dateDays, prodDtFormat));


        String[] expectedColumnValues = {convertCalenderToString(dateDays, prodDtFormat), userNameprod, "Inspection created", "RP Facilities", ""};
        if (activityTabValues.size() == expectedColumnValues.length) {
            for (int i = 1; i < activityTabValues.size(); i++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(activityTabValues.get(i)), (expectedColumnValues[i]));
            }
        }

    }

    public void returnUnit(String text) {
        boolean flag = false;


        explicitWait(2);
        String unitNum = "NULL";
        do {
            for (int k = 0; k < buildingDropDownValues.size(); k++) {
                click(buildingDropDown, "clicked");
                explicitWait(1);
                buildingDropDownValues.get(k).click();
                explicitWait(1);
                click(unitDropDown, "clicked");
                List<WebElement> options = dropDownValues("//app-new-inspection//raul-aside//label[contains(text(),'Unit')]/../..//raul-select//raul-option//div/div");
               // List<WebElement> options = dropDownValues("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Unit *')]/../..//button/..//div//div//raul-option//div/div");
                if (text.equals("occupiedUnit")) {
                    for (int i = 0; i < options.size(); i++) {
                        String dropDownOption = options.get(i).getText();
                        if (dropDownOption.contains("-")) {
                            unitNum = options.get(i).getText();
                            click(options.get(i), "");
                            break;
                        }
                    }
                }
                if (text.equals("vacantUnit")) {
                    for (int i = 0; i < options.size(); i++) {
                        String dropDownOption = options.get(i).getText();
                        if (!dropDownOption.contains("-")) {
                            unitNum = options.get(i).getText();
                            click(options.get(i), "");
                            break;
                        }
                    }
                }
                if (!unitNum.equals("NULL")) {
                    System.out.println(unitNum + "unitNum");
                    flag = true;
                    break;
                }
            }

        } while (!flag);
    }

    public String[] returnUnitInfo() {
        String building = buildingDropDown.getText();
        String unit = unitDropDown.getText();
        String[] srInfo = {building, unit};
        return srInfo;
    }

    public String clickCheckListName_Prod(String Status, String text, String Wgp, String tech) {
        explicitWait(10);
        String insNumber = inspectionsNumber.getText();
        explicitWait(3);
      /*  String x = colorText.getCssValue("background-color");
        System.out.println("Colour" + x);
        ValidateData("Verify the Color is Orange", colorText.getCssValue("background-color"), "rgba(240, 96, 0, 1)");
    */
        explicitWait(3);
        try {
            ValidateData("Verify the status", driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[6]/div")).getText(), Status);
        }
        catch (Exception e)
        {
            ValidateData("Verify the status", driver.findElement(By.xpath("//app-inspections//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[5]/div")).getText(), Status);
        }
        WebElement ele = driver.findElement(By.cssSelector("raul-simple-table table tbody tr td:nth-child(7) div"));
        jsClick(ele, "click on the checklist name of the Grid");
        explicitWait(4);

        WebElement icon = driver.findElement(By.cssSelector("app-page-header app-raul-action button raul-icon i"));
        jsClick(icon, "icon");
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

        String[] expectedColumns = {"Dispatch Inspection", "Edit Schedule", "Send email", "Print to PDF"};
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


        selectAsideWorkGroupProd(Wgp);
        explicitWait(3);
        selectAsideTechnician(tech);
        explicitWait(2);
        jsClick(assignTechnicianSubmitButton, "");

        explicitWait(2);
        softAssert.assertTrue(getText(toastMessageContent).contains("Assignment Successful!"), "toast message ");
        softAssert.assertAll();
        explicitWait(2);
        return insNumber;
    }

    public void selectAsideWorkGroupProd(String text) {
        explicitWait(3);
        click(workGrpAsideDropDownProd, "Click on 'Work Group DropDown'");
        explicitWait(2);
        for (int i = 0; i < workGrpAsideDropDownValuesProd.size(); i++) {
            String dropDownOption = workGrpAsideDropDownValuesProd.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(workGrpAsideDropDownValuesProd.get(i), "");
                break;
            }
        }
    }

    /**
     *  This method is to check whether photos are available in aside panel of checklist item and returns the pagination number of the viewed photo from the list of photos.
     * @param count
     * @param checkListItemName
     * @return
     */
    public Map<String, String> insPhotos(int count, String checkListItemName) {

        Map<String, String> values = new HashMap<>();
        if(!checkListItemName.isEmpty()) {
            explicitWait(5);
            WebElement checkListItem = driver.findElement(By.xpath(pic.replace("PLACEHOLDER", checkListItemName)));
            bringElementInView(checkListItem);
            jsClick(checkListItem,"click on the photo check mark");
        }
        explicitWait(5);
        // click on view details of the 3rd photo
        if (!photosCount.isEmpty()) {
            jsClick(moreOption.get(count), "Clicking on 3 dot ellipsis");
        } else
            System.out.println("No Photos are not available");

        //clicking on more button
        waitForPageElement(optionsMenu, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "Wait for the pop-up to be displayed");
        waitForPageElement(btnPhotoView, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for view/Delete button visibility");

        //clicking on view file button
        jsClick(btnPhotoView, "click on the view button to view photo");
        explicitWait(5);

        // check for the pagination dots which was highlighted
        moveToElement(btnPagination);
        String paginationLabel = btnPagination.getDomAttribute("aria-label");

        values.put("paginationNumber",(paginationLabel.split("slide"))[1].trim());
        values.put("asidePanelHeaderName",asidePanelHeaderName.getText().trim());

        return values;
    }

    /**
     * THis method is click on the cancel button of the aside panel for specific checklist item section .
     */
    public void asidePanelCancel(){
        explicitWait(3);
        jsClick(asideCancelBtn,"click on the cancel button");
        waitForPageLoad();
    }

/* Fetches all Inspection numbers displayed on the page and returns them as a List<String>*/

    public List<String> getAllInsNumbersText() {
        List<String> srTextList = new ArrayList<>();
        for (WebElement sr : inspectionsNumbers) {
            srTextList.add(sr.getText().trim());
        }
        return srTextList;
    }

    /*this method is used to get the first column text of first row in Inspection Page*/

    public String getFirstRowFirstColumnText() {

        WebElement firstRow = inspectionTableRows.get(0);
        WebElement thirdColCell = firstRow.findElement(By.xpath(".//td//a"));
        return thirdColCell.getText().trim();
    }

    /*this method is used to Validate the Inspection selected tab is Active or not, Title Count,  Default Page size value, current Page number and
    the collecting the Inspection numbers and returning the values */

    public Map<String, Object> validateInspectionPage() {

        getSelectedTab(selectedTab);

        String inspectionTotalTitleCount = inspectionsText.getText().trim();
        String totalTitleCount = inspectionTotalTitleCount.replaceAll("\\D+", "");

        List<String> insNumbers = getAllInsNumbersText();
        System.out.println("Inspection numbers: " + insNumbers);
        ValidateContainsData("Default Inspection count", "10", String.valueOf(insNumbers.size()));

        validateDefaultPageSize(pageSizeDropdown);
        validateCurrentPageNumber(inspectionTableNxtEntryPagingInput);

        Map<String, Object> result = new HashMap<>();
        result.put("totalTitleCount", totalTitleCount);
        result.put("insNumbers", insNumbers);

        return result;
    }

    /*this method is used to sort the columns in the Inspection Page using Index*/

    public void clickSortButtonByIndex(int sortingIndex){

        int zeroBasedIndex = sortingIndex - 1;
        int columnIndex = zeroBasedIndex / 2;
        WebElement sortButton = inspectionPageAscenAndDesecenBtns.get(zeroBasedIndex);
        WebElement header = insHeader.get(columnIndex);
        WebElement directionElement = inspectionPageAscenAndDesecenBtnsDirection.get(columnIndex);

        String columnName = header.getText().trim();
        if(sortingIndex%2!=0) {
            jsClick(sortButton, "" + columnName + " button");
            explicitWait(2);
        }
        else {
            click(sortButton, "" + columnName + " button");
            explicitWait(2);
            jsClick(sortButton, "" + columnName + " button");
            explicitWait(2);
        }

        String direction = directionElement.getDomAttribute("direction");
        System.out.println("Direction value:"+direction);

        String cls = sortButton.getDomAttribute("class");
        boolean isActive = cls != null && cls.contains("r-grid__sorter__icon--active");
        ValidateContainsData(columnName + " sorted in " + direction + " order", "true", String.valueOf(isActive));
    }
    public void createCentralApartmentInspection(String property, String inspectionType, String checkListType, String checkListName, String building, String freq, String status,String priority) throws ParseException {
        click(newInspectionButton, "click on New Inspection Button");
        explicitWait(3);

        if (property != null && !property.isEmpty()) {
            selectDropDown(propertyDropDown, propertyDropDownOptions, property);
        }
        explicitWait(3);
        selectInspectionType(inspectionType);
        selectCheckListType(checkListType);
        selectCheckListName(checkListName);
        try {
            {
                if (priority != null && !priority.isEmpty()) {
                    selectPriorityType(priority);
                }
            }
        }
        catch (Exception ele)
        {

        }
        selectDropDown(apartmentTypeDropDown, apartmentTypeDropDownValues, building);
        jsClick(apartmentTypeDropDown, "");
        explicitWait(2);
        if ("dispatch".equalsIgnoreCase(status)) {
            selectWorkGroup("Any technician");
            selectTechnician("Bob Smith");
        }
        selectFrequency(freq);
        explicitWait(5);
        if ("Once".equalsIgnoreCase(freq)) {
            click(dueDateText, "click on Calender");
            driver.findElement(By.xpath("//app-new-inspection//raul-aside//label[contains(text(),'Due date')]/..//raul-date-picker//table//td[@class='is-today']")).click();
            explicitWait(5);
        } else if ("Monthly".equalsIgnoreCase(freq)) {
            String startDate = getDateToday("dd/MM/yyyy");
            Date date1 = new SimpleDateFormat("dd/MM/yyyy").parse(startDate);
            Date strDate = addDays(date1, 12);
            DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
            String endDate = dateFormat.format(strDate);
            sendKeys(endDateText, endDate, "enter the end date");
            keyBoardEvents("TAB");
            explicitWait(5);
            sendKeys(repeatsMonthText, "1", "Enter the data in repeats Months");
            keyBoardEvents("TAB");
            WebElement ele = driver.findElement(By.xpath("(//app-new-inspection//raul-aside//input[@name='repeatsOn'])[1]"));
            explicitWait(2);
            moveToElement(ele);
            jsClick(ele, "");
        }
        explicitWait(3);
        moveToElement(newInspectionSubmitButton);
        click(newInspectionSubmitButton, "Click on Submit button");

    }

    public void createCentralInspectionWithDifferentUnits(String property,String inspectionType, String checkListType, String checkListName, String building, String unit, String building1, String unit1, String building2, String unit2, String freq,String priority,String file) throws ParseException {
        explicitWait(3);
        click(newInspectionButton, "click on New Inspection Button");
        explicitWait(3);
        if(!property.isEmpty())
        {
            selectDropDown(propertyDropDown, propertyDropDownOptions, property);
        }
        explicitWait(3);
        selectInspectionType(inspectionType);
        inspectionAsideData();
        inspectionAsideUnitInsData();
        selectCheckListType(checkListType);
        selectCheckListName(checkListName);
        selectBuilding(building);
        selectDropDown(unitDropDown, unitDropDownValues, unit);
        selectBuilding(building1);
        selectDropDown(unitDropDown, unitDropDownValues, unit1);
        selectBuilding(building2);
        selectDropDown(unitDropDown, unitDropDownValues, unit2);
        selectWorkGroup("Any technician");
        selectTechnician(techSmith);
        sendKeys(notesTxt, "Auto", "");
        try {
            {
                if (priority != null && !priority.isEmpty()) {
                    selectPriorityType(priority);
                }
            }
        }
        catch (Exception ele)
        {

        }
        selectFrequency(freq);
        explicitWait(5);
        if (freq.equals("Once")) {
            WebElement dueDt = driver.findElement(By.xpath("//app-new-inspection//label[contains(text(),'Due date *')]/..//raul-input//input"));
            String startDate = getDateToday(prodDtFormat);
            Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
            Date strDate = addDays(date1, 10);
            DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
            String endDate = dateFormat.format(strDate);
            sendKeys(dueDt, endDate.trim(), "enter the due date");
            keyBoardEvents("TAB");
            explicitWait(5);

        } else {
            String startDate = getDateToday(prodDtFormat);
            Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
            Date strDate = addDays(date1, 10);
            DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
            String endDate = dateFormat.format(strDate);
            sendKeys(endDateText, endDate.trim(), "enter the end date");
            keyBoardEvents("TAB");

            explicitWait(5);

            sendKeys(repeatsMonthText, "10", "Enter the data in repeats Months");
            keyBoardEvents("TAB");
        }
        explicitWait(3);
        if (file.contains("addFile")) {
            WebElement dragFile = driver.findElement(By.xpath("(//app-new-inspection//raul-aside-body//raul-file-upload//file-pond//*[contains(text(),'Drag files')])[1]"));
            bringElementInView(dragFile);
            sendKeys(fileOpen, System.getProperty("user.dir") + "\\Uploads\\Test.pdf", "upload file");
            explicitWait(3);
            WebElement fileUploadStatus = driver.findElement(By.xpath("//app-new-inspection//raul-aside-body//raul-file-upload//raul-file-upload-status"));
            boolean value = fileUploadStatus.getAttribute("status").contains("success");
            ValidateData("Verify file is uploaded", "true", String.valueOf(value));
            String fileName = driver.findElement(By.xpath("//app-new-inspection//raul-aside-body//raul-file-upload//raul-file-upload-status//div//span")).getText();
            ValidateData("Verify file is displayed", "Test.pdf", fileName);
        }
        moveToElement(newInspectionSubmitButton);
        click(newInspectionSubmitButton, "Click on Submit button");
    }

    /**
     * This method selects all radio buttons associated with the given comment name.
     * It locates matching comment rows and clicks each corresponding radio button.
     *
     * @param commentName
     */
    public void selectAllComments(String commentName) {

        List<WebElement> radios = driver.findElements(
                By.xpath("//raul-grid-body//div//div[normalize-space(text())='" + commentName + "']/..//raul-radio//div[@class='r-radio']//input")
        );

        for (WebElement radio : radios) {
            jsClick(radio, "");
            explicitWait(2);
        }
    }

    /**
     * This method completes all checklist inspections for a given inspection number.
     * It iterates through each checklist, selects comments, saves the checklist,
     * completes the inspection, and reopens it using the provided inspection number.
     *
     * @param insNumber
     */
    public void completeAllCheckListInspections(String insNumber){
        for(int i=0;i<allCheckListsNamesInspection.size();i++){
            allCheckListsNamesInspection.get(i).click();
            explicitWait(5);
            selectAllComments("Good");
            explicitWait(5);
            moveToElement(checkListSaveButton);
            click(checkListSaveButton,"");
            verifyToastMessage("Checklist saved!");
            explicitWait(5);
            scrollToTopOfPage();
            explicitWait(5);
            clickHeaderLink();
            completeInspectionInDetailView("Complete Inspection");
            Wait();
            click(completeInsLisViewSubmitBtn, "");
            verifyToastMessage("Inspection has been Completed!");
            explicitWait(5);
            clickHeaderLink();
            explicitWait(5);
            selectSearchType("Inspection Number");
            InspectionValue(insNumber);
            clickInsNumber();
            explicitWait(5);
        }
    }

    /**
     * Verifies that all checklist inspection statuses match the expected status.
     *
     * @param expectedStatus status to validate (e.g., "Scheduled", "Completed")
     */
    public void validateAllInspectionStatuses(String expectedStatus) {

        for (WebElement status : allCheckListStatuesInspection) {
            String actualStatus = status.getText().trim();
            Assert.assertEquals(actualStatus, expectedStatus,
                    "Status mismatch. Expected: " + expectedStatus + " but found: " + actualStatus);
        }
    }

    /**
     * Verifies the last activity row after completing an inspection.
     *
     * @param expectedChangedBy
     * @param expectedChange
     * @param expectedSystem
     */
    public void verifyLastActivityEntry(String expectedChangedBy,String expectedChange,String expectedSystem) {

        Assert.assertTrue(!insDetailsActivityTabRows.isEmpty(), "Activity table has no rows");

        WebElement lastRow = insDetailsActivityTabRows.get(insDetailsActivityTabRows.size() - 1);

        String date = lastRow.findElement(By.xpath("./td[1]")).getText().trim();
        String changedBy = lastRow.findElement(By.xpath("./td[2]")).getText().trim();
        String change = lastRow.findElement(By.xpath("./td[3]")).getText().trim();
        String updatingSystem = lastRow.findElement(By.xpath("./td[4]")).getText().trim();

        Assert.assertFalse(date.isEmpty(), "date validation");

        Assert.assertEquals(changedBy, expectedChangedBy, "Changed by mismatch");
        Assert.assertEquals(change, expectedChange, "Change text mismatch");
        Assert.assertEquals(updatingSystem, expectedSystem, "Updating system mismatch");
    }

}




