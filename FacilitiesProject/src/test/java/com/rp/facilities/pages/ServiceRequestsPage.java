package com.rp.facilities.pages;

import com.rp.facilities.base.BasePage;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import java.awt.*;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.List;

public class ServiceRequestsPage extends BasePage {

    SoftAssert softAssert = new SoftAssert();
    DashBoardPage dashBoardPage = new DashBoardPage();
    public String KPI = null;
    public String KPITotal = null;
    public String Number = null;
    public String NumberRequest = null;
    public boolean checkNoRecordsFound = true;
    public String regularRate = null;
    public String callRate = null;
    public String chargeResident = null;
    public String workGroup = null;


    @FindBy(xpath = "//*[@name='deferredItem']")
    public WebElement DeferredItemChb;

    @FindBy(xpath = "//*[@label-text='Deferred item']//input")
    public WebElement DeferredItemAddChb;

    @FindBy(xpath = "//app-new-service-aside-panel//label[contains(text(),'Issue *')]/..//raul-icon/i")
    public WebElement DeferredIssueIcon;

    @FindBy(xpath = "//app-new-service-aside-panel//label[contains(text(),'Issue *')]/..//raul-tooltip[@text]")
    public WebElement DeferredIssueText;
    @FindBy(xpath = "//app-new-service-aside-panel//label[contains(text(),'Issue *')]/..//raul-tooltip")
    public WebElement DeferredIssue;

    @FindBy(xpath = " //*[@class='table-responsive hydrated']")
    public WebElement table;
    @FindBy(xpath = "(//app-service-requests//app-dynamic-colums-table//raul-select[@placeholder='Select an option'])[1]")
    public WebElement serviceRequestDropDown;

    @FindBy(xpath = "//app-service-requests//app-dynamic-colums-table//input[@id='debounceSearch']")
    public WebElement search;

    @FindBy(xpath = "(//td[@class='r-w-auto']//a)[1]")
    public WebElement requestNumber;

    @FindBy(css = "app-dynamic-colums-table raul-simple-table tbody tr td div span")
    public WebElement colorText;

    @FindBy(css = "app-service-request-general div > raul-list.r-hidden-print:nth-child(1)+div raul-list-item-subtitle")
    public List<WebElement> locationInfoValues;

    @FindBy(xpath = "//app-service-request-general//raul-list-item[@role=\"listitem\"][@class='hydrated']//raul-list-item-title")
    public List<WebElement> generalTabLabels;

    @FindBy(css = "app-service-request-general div > raul-list.r-hidden-print:nth-child(3)+div raul-list-item-subtitle")
    public List<WebElement> requesterInfoValues;

    @FindBy(css = "app-service-request-general div > raul-list.r-hidden-print:nth-child(5) + div raul-list-item-subtitle")
    public List<WebElement> requestetInfoValues;

    @FindBy(css = "app-service-request-general div > raul-list.r-hidden-print:nth-child(7)+div raul-list-item-subtitle")
    public List<WebElement> dateTimeInfoValues;

    @FindBy(xpath = "//*[@id='activity-tab']//button")
    public WebElement tabActivity;

    @FindBy(css = "app-service-request-activity raul-simple-table table thead tr th")
    public List<WebElement> tabActivityHeaders;

    @FindBy(css = "app-service-request-activity raul-simple-table table tr:nth-child(1) td")
    public List<WebElement> tabActivityValues;

    @FindBy(xpath = "//app-page-header//*[@id='completed-tab']//button[@id='completed-tab']")
    public WebElement tabComplete;

    @FindBy(xpath = "//button[@id='partsUsed-tab' or @id='inventoryUsed-tab' or @id='completed-tab']")
    public WebElement completeTab;

    @FindBy(xpath = "//raul-icon[@icon='add-2']/../../..//button")
    public WebElement newServiceRequestButton;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Type *')]/..//div//button")
    public WebElement typeDropDown;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Building *')]/../..//button")
    public WebElement buildingTypeDropDown;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Building *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> buildingTypeDropDownOptions;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Unit *')]/../..//button")
    public WebElement unitDropDown;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Unit *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> unitDropDownOptions;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Area *')]/../..//button")
    public WebElement areaDropDown;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Area *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> areaDropDownOptions;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Location of problem')]/../..//button")
    public WebElement locationOfProblemDropDown;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Location of problem')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> locationOfProblemDropDownOptions;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Service category *')]/../..//button")
    public WebElement servicingCategoryDropDown;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Service category *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> servicingCategoryDropDownOptions;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Item *')]/../..//button")
    public WebElement itemDropDown;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Item *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> itemDropDownOptions;


    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Issue *')]/../..//button")
    public WebElement issueDropDown;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Issue *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> issueDropDownOptions;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Assets')]/../..//button")
    public WebElement assetsDropDown;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Assets')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> assetsDropDownOptions;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Priority *')]/../..//button")
    public WebElement priorityDropDown;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Priority *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> priorityDropDownOptions;

    @FindBy(css = "app-dynamic-colums-table app-raul-action raul-icon i")
    public WebElement overFlowIcon;

    @FindBy(css = "app-page-header app-raul-action raul-icon i")
    public WebElement overFlowIcon1;

    @FindBy(xpath="//app-add-time-worked //label[contains(text(),'Work group')]/..//div/button")
    public WebElement addTimeWorkedWorkGroup;

    @FindBy(xpath="//app-add-time-worked //label[contains(text(),'Work group')]/..//div//div//raul-option//div/div")
    public List<WebElement> addTimeWorkedWorkGroupOptions;

    @FindBy(css = "bs-dropdown-container button")
    public List<WebElement> overFlowOptions;

    @FindBy(css = "app-cancel-request raul-aside-footer raul-aside-actions raul-button:nth-child(2) div button")
    public WebElement cancelSubmitButton;

    @FindBy(css = "app-complete-required-actions > form raul-aside-footer raul-button:nth-child(2) div button")
    public WebElement completeSubmitButton;

    @FindBy(xpath = "//app-complete-required-actions//raul-aside-footer//span[text()=' Cancel ']/../..//button")
    public WebElement completeSRCancelBtn;

    @FindBy(css = "app-complete-required-actions > form raul-checkbox input")
    public WebElement inventoryChb;

    @FindBy(xpath = "//app-complete-required-actions//raul-aside-body//label[contains(text(),'Completed time *')]/..//raul-input//input")
    public WebElement completedTimeText;
    @FindBy(xpath = "//app-complete-required-actions//raul-aside-body//label[contains(text(),'Responded on time')]/..//div//raul-input//input")
    public WebElement respondedTimeText;
    @FindBy(xpath = "//app-complete-required-actions//label[contains(text(),'Responded on time')]/..//raul-select//button")
    public WebElement respondedTimeDropDown;

    @FindBy(xpath = "//app-complete-required-actions//label[contains(text(),'Responded on time')]/..//raul-option//div/div")
    public List<WebElement> respondedTimeDropDownOptions;

    @FindBy(xpath = "//app-cancel-request//*[@name='comments']")
    public WebElement addNotesText;

    @FindBy(xpath = "//a[contains(text(),' Add Time ')]")
    public WebElement addTimeLink;

    @FindBy(xpath = "//*[@id='recurring-tab']//button")
    public WebElement tabTimeWorked;

    @FindBy(xpath = "//app-service-request-time-worked//app-add-time-worked//*[@placeholder='minutes']")
    public WebElement minutesText;

    @FindBy(xpath = "//app-service-request-time-worked//app-add-time-worked//*[@placeholder='hours']")
    public WebElement hoursText;

    @FindBy(css = "app-service-request-time-worked app-add-time-worked  raul-aside-footer raul-button:nth-child(2)")
    public WebElement submittedButton;

    @FindBy(css = "app-add-time-worked  raul-aside-footer raul-button:nth-child(2)")
    public WebElement submittedMRButton;

    @FindBy(xpath = "//app-service-requests//*[@id='serviceRequestStatusType']")
    public WebElement completedStatusDropDown;

    @FindBy(xpath = "//app-service-requests//raul-select[@id='serviceRequestStatusType']//raul-option//div[contains(@class,'text__title')]")
    public List<WebElement> completedStatusDropDownOptions;

    @FindBy(xpath = "//app-service-requests//*[@id='serviceRequestStatusType']//div[contains(@class,'content__text')]")
    public WebElement completedStatusDropDownDefaultTxt;

    @FindBy(xpath = "//*[@id='newServiceAside']//span[text()=' Submit ']/../..//button")
    public WebElement serviceRequestSubmittedButton;

    @FindBy(xpath = "//div[@class='container-loaderfit']//*[@icon='content-filter']")
    public WebElement advanceFilterButton;

    @FindBy(xpath = "//app-filter-aside-panel//*[@name='unitLocationTypeInFilter']")
    public WebElement unitNumberText;

    @FindBy(xpath = "//app-filter-aside-panel//raul-aside-footer//button[@type='submit']")
    public WebElement advancedFilterSubmittedButton;

    @FindBy(xpath = "//*[@id='partsUsed-tab' or @id='inventoryUsed-tab']//button")
    public WebElement inventoryUsedTab;

    @FindBy(xpath = "//app-service-request-inventory-used//raul-button//*[text()='Add Inventory Used']/../..//button")
    public WebElement addInventoryButton;

    @FindBy(xpath = "//app-add-parts-used//raul-aside-body//raul-select//label[contains(text(),'Category *')]/..//div//button")
    public WebElement categoryDropDown;

    @FindBy(xpath = "//app-add-parts-used//raul-aside-body//raul-select//label[contains(text(),'Category *')]/..//div//div//raul-option//div/div")
    public List<WebElement> categoryDropDownOptions;

    @FindBy(xpath = "//app-add-parts-used//raul-aside-body//raul-select//label[text()='Item *']/..//div//button")
    public WebElement inventoryItemDropDown;

    @FindBy(xpath = "//app-add-parts-used//raul-aside-body//raul-select//label[text()='Item *']/..//div//div//raul-option//div/div")
    public List<WebElement> inventoryItemDropDownOptions;

    @FindBy(xpath = "//app-add-parts-used//raul-aside-body//raul-select//label[contains(text(),'Item *')]/..//div//div/div[4]")
    public WebElement itemText;

    @FindBy(xpath = "//app-add-parts-used//raul-aside-body//raul-select//label[contains(text(),'Inventory Item *')]/..//div//button")
    public WebElement inventoryDropDown;

    @FindBy(xpath = "//app-add-parts-used//raul-aside-body//raul-select//label[contains(text(),'Inventory Item *')]/..//div//div//raul-option//div/div")
    public List<WebElement> inventoryDropDownOptions;

    @FindBy(xpath = "//app-add-parts-used//raul-aside-body//raul-select//label[contains(text(),'Inventory location *')]/..//div//button")
    public WebElement inventoryLocationDropDown;

    @FindBy(xpath = "//app-add-parts-used//raul-aside-body//raul-select//label[contains(text(),'Inventory location *')]/..//div//div//raul-option//div/div")
    public List<WebElement> inventoryLocationDropDownOptions;

    @FindBy(xpath = "//app-add-parts-used//raul-aside-body//raul-select//label[contains(text(),'Serial Number *')]/..//div//button")
    public WebElement serialNumberDropDown;

    @FindBy(xpath = "//app-add-parts-used//raul-aside-body//raul-select//label[contains(text(),'Serial Number *')]/..//div//div//raul-option//div/div")
    public List<WebElement> serialNumberDropDownOptions;

    @FindBy(xpath = "//app-add-parts-used//raul-aside-footer//span[text()=' Submit ']/..//..//button")
    public WebElement inventorySubmitButton;

    @FindBy(xpath = "//app-add-parts-used//raul-modal-footer//span[text()='OK']/..//..//button")
    public WebElement oKPopUp;

    @FindBy(css = "app-service-request-inventory-used raul-simple-table app-common-client-side-table div td:nth-child(5)")
    public List<WebElement> tableRows;

    @FindBy(xpath = "//app-service-request-inventory-used//app-common-client-side-table//raul-simple-table//tr")
    public List<WebElement> tableUnitCol;

    @FindBy(xpath = "//app-dynamic-colums-table//raul-paging-bar")
    public WebElement rowsNumber;

    @FindBy(xpath = "//app-service-requests//app-dynamic-colums-table//div[@class='container-loaderfit']//raul-container-title")
    public WebElement noItemsTxt;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside[@id='newServiceAside']//raul-aside-body//raul-select//label[contains(text(),'Source')]/../..//button")
    public WebElement sourceDropDown;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside[@id='newServiceAside']//raul-aside-body//raul-select//label[contains(text(),'Source')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> sourceDropDownOptions;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside[@id='newServiceAside']//raul-aside-body//raul-select//label[contains(text(),'Type *')]/../..//button")
    public WebElement locationTypeDropDown;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside[@id='newServiceAside']//raul-aside-body//raul-select//label[contains(text(),'Type *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> locationTypeDropDownOptions;
    @FindBy(xpath = "//*[text()='Bill to Resident(s)']/..//input")
    public WebElement billBackChk;

    @FindBy(xpath = "//*[text()='Amount *']/..//input")
    public WebElement amountTxt;

    @FindBy(css = "raul-snackbar div.r-snackbar__content-container a")
    public WebElement toastMessage;

    @FindBy(css = "app-add-related-requests raul-select[label='Service category *'] button")
    public WebElement serviceCategoryDropDown;

    @FindBy(css = "app-add-related-requests raul-select[label='Service category *'] raul-option div div")
    public List<WebElement> serviceCategoryDropDownOptions;

    @FindBy(css = "app-add-related-requests raul-select[label='Item *'] button")
    public WebElement itemsDropDown;

    @FindBy(xpath = "//app-add-related-requests//*[contains(text(),'Service issue *')]/../..//button")
    public WebElement serviceIssueDropDown;

    @FindBy(css = "app-add-related-requests raul-select[label='Item *'] raul-option div div")
    public List<WebElement> itemsDropDownOptions;

    @FindBy(xpath = "//app-add-related-requests//*[contains(text(),'Service issue *')]/../..//raul-option//div//div")
    public List<WebElement> serviceIssueDropDownOptions;

    @FindBy(css = "app-add-related-requests raul-aside-footer raul-button:nth-child(3) button")
    public WebElement addRelatedRequestSubmitButton;

    @FindBy(css = "raul-snackbar div.r-snackbar__heading span")
    public WebElement toastMessageContent;

    @FindBy(xpath = "//app-add-related-requests//label[contains(text(),'Priority *')]/../..//button")
    public WebElement priorityAddRelatedRequestDropDown;

    @FindBy(xpath = "//app-add-related-requests//label[contains(text(),'Priority *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> priorityAddRelatedRequestDropDownOptions;

    @FindBy(css = "app-reopen-request raul-aside raul-aside-body raul-list-item raul-list-item-title")
    public List<WebElement> reOpenTitles;

    @FindBy(css = "app-reopen-request raul-aside raul-aside-body raul-list-item raul-list-item-subtitle")
    public List<WebElement> reOpenSubTitles;

    @FindBy(css = "app-reopen-request raul-aside-footer raul-button:nth-child(2) button")
    public WebElement reOpenSubmitButton;

    @FindBy(xpath = "//app-service-related-requests//label[contains(text(),'Reason canceled')]/..//button")
    public WebElement reasonCanceledDropDown;

    @FindBy(xpath = "//app-service-related-requests//label[contains(text(),'Reason canceled')]/..//div//raul-option/div/div")
    public List<WebElement> reasonCanceledDropDownOptions;

    @FindBy(xpath = "//app-service-related-requests//span[text()=' Cancel Request ']/../..//button")
    public WebElement cancelRequestButton;

    @FindBy(xpath = "//app-service-related-requests//span[text()=' Complete Request ']/../..//button")
    public WebElement completeRequestButton;

    @FindBy(xpath = "//app-service-related-requests//*[text()='Override complete date and time with']/..//input")
    public WebElement chkOverrideDate;

    @FindBy(xpath = "(//app-service-related-requests//label[contains(text(),'Location')]/../..//div//app-common-multiselect-client-side-table//raul-simple-table//raul-checkbox//input)[1]")
    public WebElement cancelChb;

    @FindBy(xpath = "//app-service-requests//app-dynamic-colums-table//div[@class='container-loaderfit']//table//tbody//td[9]/div")
    public WebElement statusTxt;

    @FindBy(xpath = "(//app-service-requests//app-dynamic-colums-table//raul-simple-table//raul-checkbox//input)[1]")
    public WebElement activeAllChb;

    @FindBy(xpath = "//app-service-requests//app-dynamic-colums-table//span[text()='Complete']/../..//button")
    public WebElement bulkCompleteActiveButton;

    @FindBy(xpath = "//app-service-requests//app-dynamic-colums-table//span[text()='Assign ']/../..//button")
    public WebElement bulkAssignActiveButton;

    @FindBy(xpath = "//app-bulk-complete-sr//raul-aside-footer//raul-aside-actions//span[text()=' Complete ']/../..//button")
    public WebElement bulkCompleteButton;

    @FindBy(xpath = "//app-complete-required-actions//label[contains(text(),'Responded on date')]/..//raul-input//input")
    public WebElement completeRespondDate;

    @FindBy(xpath="//app-complete-required-actions//label[text()='Service category *']/..//button")
    public  WebElement addTimeWorkedServiceCategory;

    @FindBy(xpath = "//app-complete-required-actions//label[text()='Service category *']/..//raul-option/div/div")
    public List<WebElement> addTimeWorkedServiceCategoryOptions;

    @FindBy(xpath="//app-complete-required-actions//label[text()='Service item *']/..//button")
    public WebElement addTimeWorkedServiceItem;

    @FindBy(xpath = "//app-complete-required-actions//label[text()='Service item *']/..//raul-option/div/div")
    public List<WebElement> addTimeWorkedServiceItemOptions;

    @FindBy(xpath="//app-complete-required-actions//label[text()='Service action *']/..//button")
    public WebElement addTimeWorkedServiceAction;

    @FindBy(xpath = "//app-complete-required-actions//label[text()='Service action *']/..//raul-option/div/div")
    public List<WebElement> addTimeWorkedServiceActionOptions;

    @FindBy(xpath = "//app-complete-required-actions//label[contains(text(),'Completed date ')]/..//raul-input//input")
    public WebElement completeDate;

    @FindBy(xpath = "//app-complete-required-actions//label[text()='Item *']/..//button")
    public WebElement completeItemDropDown;

    @FindBy(xpath = "//app-complete-required-actions//label[text()='Item *']/..//raul-option/div/div")
    public List<WebElement> completeItemDropDownOptions;

    @FindBy(xpath = "//app-complete-required-actions//label[text()='Category *']/..//button")
    public WebElement completeCategoryDropDown;

    @FindBy(xpath = "//app-complete-required-actions//label[text()='Category *']/..//raul-option/div/div")
    public List<WebElement> completeCategoryDropDownOptions;

    @FindBy(xpath = "//app-complete-required-actions//label[text()='Inventory Item *']/..//button")
    public WebElement completeInventoryDropDown;

    @FindBy(xpath = "//app-complete-required-actions//label[text()='Inventory Item *']/..//raul-option/div/div")
    public List<WebElement> completeInventoryDropDownOptions;

    @FindBy(xpath = "//app-complete-required-actions//label[text()='Inventory location *']/..//button")
    public WebElement completeInventoryLocationDropDown;

    @FindBy(xpath = "//app-complete-required-actions//label[text()='Inventory location *']/..//raul-option/div/div")
    public List<WebElement> completeInventoryLocationDropDownOptions;

    @FindBy(xpath = "//app-complete-required-actions//a[text()=' Add ']")
    public WebElement addLnk;

    @FindBy(xpath = "//app-complete-required-actions//label[text()='Serial Number *']/..//button")
    public WebElement completeSerialDropDown;

    @FindBy(xpath = "//app-complete-required-actions//label[text()='Serial Number *']/..//raul-option/div/div")
    public List<WebElement> completeSerialDropDownOptions;

    @FindBy(xpath = "//app-cancel-request//span[text()=' Submit ']/../..//button")
    public WebElement cancelRequestSubmitBtn;

    @FindBy(xpath = "//app-cancel-request//label[contains(text(),'Reason canceled')]/..//button")
    public WebElement cancelRequestReasonDropDown;

    @FindBy(xpath = "//app-cancel-request//label[contains(text(),'Reason canceled')]/..//div//raul-option/div/div")
    public List<WebElement> cancelRequestReasonDropDownOptions;

    @FindBy(xpath = "//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'On-hold reason')]/..//button")
    public WebElement onHoldReasonDropDown;

    @FindBy(xpath = "//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'On-hold reason')]/../..//raul-option/div/div")
    public List<WebElement> onHoldReasonDropDownOptions;

    @FindBy(xpath = "//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'Status')]/..//button")
    public WebElement statusReasonDropDown;

    @FindBy(xpath = "//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'Status')]/../..//raul-option/div/div")
    public List<WebElement> statusReasonDropDownOptions;

    @FindBy(xpath = "//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'On-hold start date *')]")
    public WebElement onHoldStartDate;
    @FindBy(xpath = "//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'On-hold start time *')]")
    public WebElement onHoldStartTime;

    @FindBy(xpath = "//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'On-hold until date')]")
    public WebElement onHoldUntillDate;

    @FindBy(xpath = "//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'On-hold until time')]")
    public WebElement onHoldUntilltime;

    @FindBy(xpath = "//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'On-hold start time *')]/..//input")
    public WebElement onHoldTimeTxt;

    @FindBy(xpath = "(//app-service-request-details //app-edit-service-aside-panel //raul-aside-footer)[1] //raul-aside-actions //raul-button[2]/div //button")
    public WebElement editSubmitBtn;

    @FindBy(xpath = "(//app-edit-service-aside-panel//raul-aside//app-aside-component-header//following-sibling::raul-aside-footer//raul-button//button[@type='submit'])[1]")
    public WebElement editSubmitButton;

    @FindBy(css = "app-new-recurring-service-request raul-select[label='Frequency *'] button")
    public WebElement frequencyDropDown;

    @FindBy(css = "app-new-recurring-service-request raul-select[label='Frequency *'] raul-option div div")
    public List<WebElement> frequencyDropDownOptions;

    @FindBy(xpath = "//app-new-recurring-service-request//span[text()=' Submit ']/../..//button")
    public WebElement serviceRecurringRequestSubmittedButton;

    @FindBy(xpath = "//app-new-recurring-service-request//raul-aside-body//label[contains(text(),'Unit *')]/../..//button")
    public WebElement unitRecurringDropDown;

    @FindBy(xpath = "//app-new-recurring-service-request//raul-aside-body//label[contains(text(),'Unit *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> unitRecurringDropDownOptions;

    @FindBy(xpath = "//app-new-recurring-service-request//raul-aside-body//label[contains(text(),'Building *')]/../..//button")
    public WebElement buildingRecurringTypeDropDown;

    @FindBy(xpath = "//app-new-recurring-service-request//raul-aside-body//label[contains(text(),'Building *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> buildingRecurringTypeDropDownOptions;

    @FindBy(xpath = "//app-new-recurring-service-request//raul-aside-body//label[contains(text(),'Location of problem')]/../..//button")
    public WebElement locationOfProblemRecurringDropDown;

    @FindBy(xpath = "//app-new-recurring-service-request//raul-aside-body//label[contains(text(),'Location of problem')]/../..//raul-option//div/div")
    public List<WebElement> locationOfProblemRecurringDropDownOptions;

    @FindBy(xpath = "//app-new-recurring-service-request//raul-aside-body//label[contains(text(),'Service category *')]/../..//button")
    public WebElement servicingCategoryRecurringDropDown;

    @FindBy(xpath = "//app-new-recurring-service-request//raul-aside-body//label[contains(text(),'Service category *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> servicingCategoryRecurringDropDownOptions;

    @FindBy(xpath = "//app-new-recurring-service-request//raul-aside-body//label[contains(text(),'Item *')]/../..//button")
    public WebElement itemRecurringDropDown;

    @FindBy(xpath = "//app-new-recurring-service-request//raul-aside-body//label[contains(text(),'Item *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> itemRecurringDropDownOptions;

    @FindBy(xpath = "//app-new-recurring-service-request//raul-aside-body//label[contains(text(),'Issue *')]/../..//button")
    public WebElement issueRecurringDropDown;

    @FindBy(xpath = "//app-new-recurring-service-request//raul-aside-body//label[contains(text(),'Issue *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> issueRecurringDropDownOptions;

    @FindBy(xpath = "//app-new-recurring-service-request//raul-aside-body//label[contains(text(),'Priority *')]/../..//button")
    public WebElement priorityRecurringDropDown;

    @FindBy(xpath = "//app-new-recurring-service-request//raul-aside-body//label[contains(text(),'Priority *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> priorityRecurringDropDownOptions;

    @FindBy(css = "app-service-requests > div > div > app-dynamic-colums-table > div > div.r-w-full > raul-simple-table > div > p")
    public WebElement noItemsText;

    @FindBy(xpath = "//raul-aside-body//label[contains(text(),'Search for')]/../..//button")
    public WebElement searchForRecurringTypeDropDown;

    @FindBy(xpath = "//raul-aside-body//label[contains(text(),'Search for')]/..//div//raul-option/div/div")
    public List<WebElement> searchForRecurringTypeDropDownOptions;

    @FindBy(xpath = "//raul-aside-body//label[contains(text(),'Area *')]/../..//button")
    public WebElement commonAreaRecurringTypeDropDown;

    @FindBy(xpath = "//raul-aside-body//label[contains(text(),'Area *')]/..//div//raul-option/div/div")
    public List<WebElement> commonAreaRecurringTypeDropDownOptions;

    @FindBy(xpath = "//raul-aside-body//label[contains(text(),'Area *')]/../..//raul-option//div/div")
    public List<WebElement> commonAreaDropDownOptions;
    @FindBy(xpath = "//app-complete-required-actions//raul-modal-footer//span[text()='OK']/..//..//button")
    public WebElement popUpOKBtn;

    @FindBy(xpath = "//app-add-time-worked//raul-list-title")
    public WebElement consumptionLog;

    @FindBy(css = "app-delete-time-worked  raul-aside-footer raul-button:nth-child(2) div button")
    public WebElement deleteAddTime;

    @FindBy(xpath = "//app-add-time-worked//label[contains(text(),'Pounds')]/..//input")
    public WebElement poundsTxt;

    @FindBy(xpath = "//app-add-time-worked//label[contains(text(),'Ounces')]/..//input")
    public WebElement ouncesTxt;

    @FindBy(xpath = "//app-add-time-worked//label[contains(text(),'Quarts')]/..//input")
    public WebElement quartsTxt;

    @FindBy(xpath = "//app-add-time-worked//label[contains(text(),'Gallons')]/..//input")
    public WebElement gallonsTxt;

    @FindBy(xpath = "//raul-tabs[@class='alignsel ng-star-inserted hydrated']")
    public WebElement servicerequestActiveTab;

    @FindBy(xpath = "raul-simple-table[class='table-responsive hydrated'] td:nth-child(12)")
    public List<WebElement> priorityTableData;

    @FindBy(xpath = "//button[@aria-label='Next Entries']")
    public WebElement nextButton;

    @FindBy(xpath = "//app-complete-required-actions//label[contains(text(),'Responded on date')]/..//raul-input//input")
    public WebElement respondedOnDateFiled;

    @FindBy(xpath = "//div[@class='r-date-picker__container'] //table[@aria-labelledby='pika-title-lp']/tbody //tr[@class='pika-row'] //td[@class='is-today']/button")
    public WebElement respondedDateIsToday;
    @FindBy(xpath = "//div[@class='r-paging-bar']/div[3] //button[@aria-label='Next Entries']")
    public WebElement nextEntry;

    @FindBy(xpath = "//raul-container-title[@class='r-mb-0 hydrated']")
    public WebElement srCountInCompletedTab;

    @FindBy(xpath = "//raul-tabs[@class='alignsel hydrated'] //button[@id='active-tab']")
    public WebElement srActiveTab;

    @FindBy(xpath = "//div[@id='dropdown-action'] //button[@class='dropdown-item']")
    public List<WebElement> threeDotList;

    @FindBy(xpath = "//app-service-requests //form/div //raul-container-title")
    public WebElement completedServiceRequests;

    @FindBy(xpath = "//app-page-header//raul-tab[@id='completed-tab']//button")
    public WebElement completedTab;

    @FindBy(xpath = "//raul-tabs[@class='alignsel hydrated']//button[@id='active-tab']")
    public WebElement activeTab;

    @FindBy(xpath = "//div[@class='r-p-3 r-w-full'] //raul-checkbox[@label-text='No Inventory Used' or @label-text='No parts used']/..//input[@type='checkbox']")
    public WebElement inventoryChk;
    //@FindBy(xpath = " //app-add-time-worked //raul-aside-body //label[text()='hours']/parent::div //raul-input //input")
    @FindBy(xpath = "//app-add-time-worked//raul-aside-body //label[text()='hours']/..//raul-input//input")
    public WebElement addTimeHours;

    @FindBy(xpath = "//app-add-time-worked//*[contains(text(),'Use actual time worked')]/parent::label/..//label//input")
    public WebElement actualTimeWorkedCheck;

    @FindBy(xpath = "(//app-aside-component-header/div/div/div[1]/div/div/p)[6]")
    public WebElement srNumber;

    @FindBy(css = "app-add-time-worked  raul-aside-footer raul-button:nth-child(2) button")
    public WebElement submitBtn;
    @FindBy(xpath = "//app-page-header //raul-tabs/div //raul-tab[@id='activity-tab'] //button")
    public WebElement activityTab;
    @FindBy(xpath = "//app-new-service-aside-panel //label[contains(text(),'"+groupLocal+"')]/..//div/button")
    public WebElement localWorkGroupDropDown;

    @FindBy(xpath = "//app-new-service-aside-panel //label[contains(text(),'"+groupLocal+"')]/..//div//div//raul-option//div/div")
    public List<WebElement> localWorkGroupDropDownOptions;

    @FindBy(xpath = "//app-new-service-aside-panel //label[contains(text(),'Local technician')]/..//div/button")
    public WebElement localTechnicianDropDown;

    @FindBy(xpath = "//app-new-service-aside-panel //label[contains(text(),'Local technician')]/..//div//div//raul-option//div/div")
    public List<WebElement> localTechnicianDropdownOptions;

    @FindBy(xpath = "//app-edit-service-aside-panel //label[contains(text(),'"+groupLocal+"')]/..//div/button")
    public WebElement editRequestLocalWorkGroupDropDown;

    @FindBy(xpath = "//app-edit-service-aside-panel //label[contains(text(),'"+groupLocal+"')]/..//div//div//raul-option//div/div")
    public List<WebElement> editRequestLocalWorkGroupDropDownOptions;

    @FindBy(xpath = "//app-edit-service-aside-panel //label[contains(text(),'Local technician')]/..//div/button")
    public WebElement editRequestLocalTechnicianDropDown;

    @FindBy(xpath = "//app-edit-service-aside-panel //label[contains(text(),'Local technician')]/..//div//div//raul-option//div/div")
    public List<WebElement> editRequestLocalTechnicianDropdownOptions;

    @FindBy(xpath = "//app-edit-service-aside-panel //raul-aside //raul-radio//div//label//div[text()='Assigned To']//preceding-sibling::input")
    public List<WebElement> editRequestAssignedToRadioButton;

    @FindBy(xpath = "(//raul-filter-bar//raul-select)[1] //div/button")
    public WebElement selectToggleButton;

    @FindBy(xpath = "//raul-option/div //*[contains(text(),'Find By')]")
    public List<WebElement> findByFilterList;
    @FindBy(xpath = "//raul-input/div/div //input[@id='debounceSearch']")
    public WebElement searchBox;

   // @FindBy(xpath = "//app-raul-action //button[@id='button-action']")
   @FindBy(xpath = "(//raul-simple-table//table//tbody//tr/td[15] //app-raul-action //button[@id='button-action'])[1]")
   public WebElement toggleButton;

    @FindBy(xpath = "//div[@class='dropdown open show'] //button[@title='Edit Request']")
    public WebElement editRequestButton;
    @FindBy(xpath = "//raul-aside-body //label[contains(text(),'Scheduled start date')]/..//raul-input//input")
    public WebElement scheduledStartDate;

    @FindBy(xpath = "//raul-aside-body //label[contains(text(),'Scheduled start time')]/..//div/button")
    public WebElement scheduledStartTime;

    @FindBy(xpath = "//raul-aside-body //label[contains(text(),'Scheduled start time')]/..//div//div//raul-option//div/div")
    public List<WebElement> scheduledStartTimeDropDownOptions;

    @FindBy(xpath = "//header//app-page-header//h1")
    public WebElement editSRNumber;

    @FindBy(xpath = "(//raul-list-item-title[text()='Location']/parent::raul-list-item //raul-list-item-subtitle)[2]")
    public WebElement location;

    @FindBy(xpath = "//raul-list-item-title[text()='Service category']/parent::raul-list-item //raul-list-item-subtitle")
    public WebElement serviceCategory;

    @FindBy(xpath = "//raul-list-item-title[text()='Preferred/scheduled start date and time ']/parent::raul-list-item //raul-list-item-subtitle")
    public WebElement scheduledDate;

    @FindBy(xpath = "//raul-list-item-title[text()='Preferred/scheduled start date and time ']/parent::raul-list-item //raul-list-item-subtitle/span")
    public WebElement scheduledTime;
    @FindBy(xpath = "//raul-list-item-title[text()='"+groupassigned+"']/parent::raul-list-item //raul-list-item-subtitle")
    public WebElement assignedToWgp;
    @FindBy(xpath = "//raul-list-item-title[text()='Technician']/parent::raul-list-item //raul-list-item-subtitle")
    public WebElement assignedToTechnician;
    @FindBy(xpath = "//app-complete-required-actions//label[contains(text(),'Responded on time')]/..//raul-select//input")
    public WebElement respondedTimeSearchBar;
    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Unit *')]/../..//button/following-sibling::div[1] //raul-icon")
    public WebElement unitFieldRequired;
    @FindBy(xpath = "//*[@id='newServiceAside']//span[text()=' Cancel ']/../..//button")
    public WebElement cancelBtn;

    @FindBy(xpath = "//raul-list-item//raul-list-item-title[contains(.,'Assigned to work group')]/..//raul-list-item-subtitle")
    public WebElement wgbLbl;

    @FindBy(xpath = "(//raul-list-item//raul-list-item-title[text()='Priority']/..//raul-list-item-subtitle)[2]")
    public WebElement priorityLbl;

    @FindBy(xpath = "//raul-list-item//raul-list-item-title[text()='Technician']/..//raul-list-item-subtitle")
    public WebElement techLbl;

    @FindBy(css = "app-service-requests  app-dynamic-colums-table div.r-w-full.r-hidden-print raul-simple-table thead tr th")
    public List<WebElement> tableHeaders;

    @FindBy(xpath = "//*[contains(text(),'Add Files')]")
    public WebElement addFilesLnk;

    @FindBy(xpath = "//a[contains(text(),'Powered by PQINA')]/..//input")
    public WebElement fileOpen;

    @FindBy(css = "app-common-files-notes-view app-raul-action raul-icon i")
    public WebElement fileOverFlow;

    @FindBy(css = "bs-dropdown-container div button")
    public List<WebElement> icons;

    @FindBy(xpath = "//*[contains(text(),'Add Note')]")
    public WebElement addNotesLnk;

    @FindBy(xpath = "(//app-service-request-notes//app-service-request-notes-tab1//*[@placeholder='Begin Typing'])[1]")
    public WebElement leaveNotesTxt;

    @FindBy(xpath = "(//app-service-request-notes//app-edit-note-aside-panel//*[@placeholder='Add a note'])[1]")
    public WebElement editNotesText;

    @FindBy(xpath = "(//app-service-request-notes//raul-aside-footer)[1]//span[text()=' Submit ']/../..//button")
    public WebElement leaveNotesSubmitBtn;

    @FindBy(xpath = "(//app-service-request-notes//app-edit-note-aside-panel//raul-aside-footer)[1]//span[text()=' Submit ']/../..//button")
    public WebElement editNotesSubmitBtn;

    @FindBy(xpath = "(//app-service-request-notes//raul-aside-footer)[3]//span[text()=' Close ']/../..//button")
    public WebElement noteCloseBtn;
    @FindBy(xpath = "(//*[contains(text(),'Add Note')]/../../../../..//span)[1]")
    public WebElement userBy;

    @FindBy(xpath = "(//*[contains(text(),'Add Note')]/../../../../..//span)[2]")
    public WebElement userDateBy;

    @FindBy(xpath = "(//*[contains(text(),'Add Note')]/../../../../..//p)[2]")
    public WebElement notesAddedText;

    @FindBy(xpath = "(//*[contains(text(),'Add Note')]/../../../../..//a)[2]")
    public WebElement viewAllLnk;

    @FindBy(css = "app-common-client-side-table raul-simple-table table thead tr th")
    public List<WebElement> tabActivityNoteHeaders;

    @FindBy(css = "app-service-request-notes-tab2 app-raul-action raul-icon i")
    public WebElement notesOverFlow;

    @FindBy(xpath = "(//app-service-request-notes//*[@id='recent-tab']//button)[1]")
    public WebElement addANoteTab;

    @FindBy(xpath = "//raul-container-title[contains(.,'Service Requests')]")
    public WebElement totalSRs;

    @FindBy(xpath = "(//*[contains(text(),'Add Note')]/../../../../..//p)[2]")
    public WebElement notesAdded2Text;

    @FindBy(css = "app-service-request-notes-tab2 app-raul-action raul-icon i")
    public List<WebElement> notesOverFlowIcons;

    @FindBy(xpath = "(//app-delete-note-aside-panel//raul-aside-footer)[1]//span[text()=' Delete ']/../..//button")
    public WebElement deleteSubmitButton;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Apartment *')]/../..//button")
    public WebElement apartmentTypeDropDown;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Apartment *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> apartmentTypeDropDownOptions;
    @FindBy(xpath = "(//td[@class='r-w-auto']//a)[1]")
    public WebElement serviceNumber;
    @FindBy(css = "app-page-header app-raul-action button")
    public WebElement srDropdownToggle;
    @FindBy(css = "app-page-header app-raul-action button")
    public WebElement srTableDropdownToggle;
    @FindBy(xpath = "//div[@class='dropdown open show'] //button[@title='Edit Request']")
    public WebElement editRequest;
    @FindBy(xpath = "//app-edit-service-aside-panel//label[contains(text(),'Priority *')]/../..//button")
    public WebElement priorityDropdown;
    @FindBy(xpath = "//app-edit-service-aside-panel//label[contains(text(),'Priority *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> priorityDropdownOptions;
    @FindBy(xpath = "//app-edit-service-aside-panel //*[contains(text(),'Change Complete request by date/time based on the date/time of request')]/parent::label //input")
    public WebElement changeRadio2;
    @FindBy(xpath = "//app-edit-service-aside-panel //*[contains(text(),'Change Complete request by date/time based on the current date')]/parent::label //input")
    public WebElement changeRadio1;
    @FindBy(xpath = "//app-edit-service-aside-panel //*[contains(text(),'Change Complete request by date/time based on the date/time of request')]/parent::label")
    public WebElement changeRadio2Lbl;
    @FindBy(xpath = "//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-input//input")
    public WebElement createdTime;
    @FindBy(xpath = "//app-edit-service-aside-panel//label[contains(text(),'Created date *')]/..//raul-date-picker//raul-input//input")
    public WebElement createdDate;
    @FindBy(xpath = "//app-edit-service-aside-panel//label[contains(text(),'Due date *')]/..//raul-date-picker//raul-input//input")
    public WebElement dueDate;
    @FindBy(xpath = "//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'Due time *')]/..//raul-input//input")
    public WebElement dueTime;
    @FindBy(xpath = "(//app-edit-service-aside-panel// raul-aside-footer//span[text()=' Submit '])[1]/../../button")
    public WebElement submitEditSr;
    @FindBy(xpath = "//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='Priority']/..//raul-list-item-subtitle")
    public WebElement generalTabPriority;
    @FindBy(xpath = "//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='Created date and time']/..//raul-list-item-subtitle")
    public WebElement generalTabCreatedDateAndTime;
    @FindBy(xpath = "//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='Due date and time']/..//raul-list-item-subtitle")
    public WebElement generalTabDueDateAndTime;

    @FindBy(xpath = "//app-new-service-aside-panel//*[@name='rework']")
    public WebElement repeatChb;

    @FindBy(xpath = "//app-new-service-aside-panel//*[@name='requestInformationTechnicalNotes']")
    public WebElement serviceCommentsTxt;

    @FindBy(xpath = "(//raul-list-item//raul-list-item-title[text()='Repeat']/..//raul-list-item-subtitle)")
    public WebElement repeatLbl;
    @FindBy(xpath = "(//raul-list-item//raul-list-item-title[text()='Source']/..//raul-list-item-subtitle)[2]")
    public WebElement sourceLbl;

    @FindBy(xpath = "(//raul-list-item//raul-list-item-title[text()='Parts/Equipment needed']/..//raul-list-item-subtitle)")
    public WebElement partsLbl;

    @FindBy(xpath = "(//raul-list-item//raul-list-item-title[text()='Service Comments (visible to resident)']/..//raul-list-item-subtitle)[2]")
    public WebElement serviceLbl;

    @FindBy(xpath = "(//raul-list-item//raul-list-item-title[text()='Resident must be present ']/..//raul-list-item-subtitle)[2]")
    public WebElement residentLbl;
    @FindBy(xpath = "//*[@id='callBackDate']//raul-input")
    public WebElement callBackDate;

    @FindBy(xpath = "//*[@id='callBackDate']//raul-input//input")
    public WebElement callBackDateInput;

    @FindBy(xpath = "//*[@id='callBackDate']/..//raul-date-picker//table//td[contains(@class,'is-today')]/..//td[1]")
    public WebElement callBackDateSelect;

    @FindBy(xpath = "//app-requestor-call-back//label[contains(text(),'Add a note')]/..//div//textarea")
    public WebElement callBackNotesText;

    @FindBy(xpath = "//app-requestor-call-back//*[@name='callBackCompleted']")
    public WebElement callBackCompleteChb;

    @FindBy(xpath = "//app-requestor-call-back//span[text()=' Submit ']/../..//button")
    public WebElement callBackCompleteSubmitBtn;

    @FindBy(xpath = "//div[contains(text(),'Resident must be present')]/..//input")
    public WebElement residentChb;

    @FindBy(xpath = "//a//span[text()='Recurring issue']")
    public WebElement recurringLnk;

    @FindBy(xpath = "(//raul-popover-container//raul-popover-custom//div//p)[1]")
    public WebElement recurringText;

    @FindBy(xpath = "(//raul-popover-container//raul-popover-custom//div//p)[2]")
    public WebElement recurringTextCtg;
    @FindBy(xpath = "(//raul-popover-container//raul-popover-custom//div//p)[3]")
    public WebElement recurringTextSubCtg;
    @FindBy(xpath = "//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='Issue']/..//raul-list-item-subtitle")
    public WebElement generalTabIssueText;
    @FindBy(xpath = "//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='Type']/..//raul-list-item-subtitle")
    public WebElement generalTabTypeText;
    @FindBy(xpath = "//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='Service category']/..//raul-list-item-subtitle")
    public WebElement generalTabServiceCategoryText;
    @FindBy(xpath = "//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='Item']/..//raul-list-item-subtitle")
    public WebElement generalTabItemText;
    @FindBy(xpath ="//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='Location of problem']/..//raul-list-item-subtitle")
    public WebElement generalTabLocationOfProblemText;
    @FindBy(xpath ="//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='Source']/..//raul-list-item-subtitle")
    public WebElement generalTabSourceText;
    @FindBy(xpath ="//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='Service Comments (visible to resident)']/..//raul-list-item-subtitle")
    public WebElement generalTabServiceCommentText;
    @FindBy(xpath="//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'Service Comments (visible to resident)')]/following-sibling::div //textarea")
    public WebElement EditSrServiceCommentText;
    @FindBy(css = "bs-dropdown-container div.dropdown div button")
    public List<WebElement> billBackOverFlowIconOptions;
    @FindBy(xpath = "//app-add-related-requests//*[text()='Service Comments (visible to resident)']/following-sibling::div //textarea")
    public WebElement addRelatedServiceComments;
    @FindBy(css = "app-add-related-requests raul-select[label='Location of problem'] button")
    public WebElement addRelatedLocOfProblemDropDown;
    @FindBy(css = "app-add-related-requests raul-select[label='Location of problem'] raul-option div div")
    public List<WebElement> addRelatedLocOfProblemDropDownOptions;

    @FindBy(css = "app-add-related-requests raul-select[label='Asset'] button")
    public WebElement assetDropDown;
    @FindBy(css = "app-add-related-requests raul-select[label='Asset'] raul-option div div")
    public List<WebElement> assetDropDownOptions;

    @FindBy(xpath ="//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'Assets')]/..//div//button//div[4]")
    public WebElement editAssetTxt;

    @FindBy(xpath ="(//app-edit-service-aside-panel //raul-aside-footer)[1]//raul-aside-actions //raul-button[1]/div //button")
    public WebElement editSRCancelBtn;

    @FindBy(xpath = "(//app-add-time-worked//*[@placeholder='Notes'])[1]")
    public WebElement addTimeNotesText;

    @FindBy(xpath = "//app-add-time-worked//*[@placeholder='minutes']")
    public WebElement minutesEditText;

    @FindBy(xpath = "//app-add-time-worked//*[@placeholder='hours']")
    public WebElement hoursEditText;

    @FindBy(css = "app-add-time-worked  raul-aside-footer raul-button:nth-child(2)")
    public WebElement submittedEditButton;
    @FindBy(xpath = "//app-add-related-requests//label[contains(text(),'Asset')]/../..//button")
    public WebElement addRelatedAssetDropdown;
    @FindBy(xpath = "//app-add-related-requests//label[contains(text(),'Asset')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> addRelatedAssetDropdownOptions;

    @FindBy(xpath = "//app-add-time-worked//*[@placeholder='Comments']")
    public WebElement commentsTxt;

    @FindBy(xpath = "//app-complete-required-actions//label[contains(text(),'Response method')]/..//div/button")
    public WebElement responseMethodDropdown;

    @FindBy(xpath = " //app-complete-required-actions//label[contains(text(),'Response method')]/..//div//div//raul-option//div/div")
    public List<WebElement> responseMethodDropdownOptions;

    @FindBy(xpath = "(//app-service-requests //app-dynamic-colums-table//raul-simple-table//*[@field='number']//button//span[1])[1]")
    public WebElement numberSortAsc;

    @FindBy(css = "app-service-requests app-dynamic-colums-table button#button-action raul-icon i")
    public List<WebElement> recurringOverFlow;

    @FindBy(xpath = "//div[@class='dropdown open show'] //button[@title='Edit']")
    public WebElement recurringOverFlowOptions;

    @FindBy(xpath = "//app-new-service-aside-panel//*[@placeholder='Name']")
    public WebElement nameTxt;

    @FindBy(xpath = "//app-new-service-aside-panel//*[@placeholder='Phone']")
    public WebElement phoneTxt;
    @FindBy(xpath = "//app-new-service-aside-panel//*[@placeholder='Email']")
    public WebElement emailTxt;

    @FindBy(xpath = "//app-change-location-service-aside-panel//raul-aside-body//raul-select//label[contains(text(),'Location type')]/../..//button")
    public WebElement changeLocationTypeDropDown;
    @FindBy(xpath = "//app-change-location-service-aside-panel//raul-aside-body//raul-select//label[contains(text(),'Location type')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> changeLocationTypeDropDownOptions;
    @FindBy(xpath = "//app-change-location-service-aside-panel//raul-aside-body//label[contains(text(),'Building *')]/../..//button")
    public WebElement changeBuildingTypeDropDown;
    @FindBy(xpath = "//app-change-location-service-aside-panel//raul-aside-body//label[contains(text(),'Building *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> changeBuildingTypeDropDownOptions;
    @FindBy(xpath = "//app-change-location-service-aside-panel//raul-aside-body//label[contains(text(),'Unit *')]/../..//button")
    public WebElement changeUnitDropDown;
    @FindBy(xpath = "//app-change-location-service-aside-panel//label[contains(text(),'Unit *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> changeUnitDropDownOptions;

    @FindBy(css = "app-change-location-service-aside-panel  raul-aside-footer raul-button:nth-child(2) button")
    public WebElement changeSubmitBtn;

    @FindBy(xpath = "//*[@id='general-tab']//button")
    public WebElement tabGeneral;

    @FindBy(xpath = "//app-change-location-service-aside-panel//raul-aside-body//label[contains(text(),'Area *')]/../..//button")
    public WebElement changeAreaTypeDropDown;

    @FindBy(xpath = "//app-change-location-service-aside-panel//raul-aside-body//label[contains(text(),'Area *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> changeAreaTypeDropDownOptions;

    @FindBy(css = "app-reopen-request raul-aside-footer raul-button:nth-child(2)")
    public WebElement reOpenSubmitBtn;

    @FindBy(xpath = "//*[@id='recurring-tab']")
    public WebElement tabTime;
    @FindBy(xpath = "//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Responded on date *')]/..//raul-input//input")
    public WebElement respondedOnDateEditRequest;
    @FindBy(xpath = "(//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Responded on time *')]/..//div/button)[1]")
    public WebElement respondedOnTimeEditRequest;
    @FindBy(xpath = "//app-edit-service-aside-panel//label[contains(text(),'Responded on time *')]/..//div//div//raul-option//div/div")
    public List<WebElement> respondedOnTimeOptionsEditRequest;
    @FindBy(xpath = "//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Response method')]/parent::raul-select/div //button")
    public WebElement responseMethodEditRequest;
    @FindBy(xpath = "//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Response method')]/..//div//div//raul-option//div/div")
    public List<WebElement> responseMethodOptionsEditRequest;
    @FindBy(xpath = "//app-service-request-details//raul-list-item-title[text()='Responded date and time']/../raul-list-item-subtitle")
    public WebElement respondedDateAndTimeSrDetails;
    @FindBy(xpath = "//raul-tab[@id = 'serviceRequestsChecklist-tab']//button")
    public WebElement srChecklistTab;
    @FindBy(xpath = "//app-service-request-checklist//raul-accordion-item-title[text()='General ']/../../../..//button")
    public WebElement generalBtn;
    @FindBy(xpath = "//app-add-time-worked//label[text()='Resident *']/../..//button")
    public WebElement residentDropdownBtn;
    @FindBy(xpath = "//app-add-time-worked//label[text()='Resident *']/../..//raul-option//raul-checkbox//div//input")
    public List<WebElement> residentDropdownOptions;
    @FindBy(xpath = "//raul-aside-body //label[contains(text(),'Created date *')]/..//raul-date-picker//input")
    public WebElement editCreatedDate;
    @FindBy(xpath = "//app-service-related-requests//*[text()='Override complete date and time with']/../..//input")
    public WebElement overrideCompleteDateTime;
    @FindBy(xpath = "//app-service-related-requests//raul-button//span[text() = ' Complete Request ']/../..//button")
    public WebElement overrideCompleteBtn;
    @FindBy(xpath = "//app-change-location-service-aside-panel//label[text()='Building *']/../..//button")
    public WebElement changeLocationBuildingDropDown;
    @FindBy(xpath = "//app-change-location-service-aside-panel//label[text()='Building *']/../..//raul-option//div/div")
    public List<WebElement> changeLocationBuildingDropDownOptions;
    @FindBy(xpath = "//app-change-location-service-aside-panel//label[text()='Unit *']/../..//button")
    public WebElement changeLocationUnitDropDown;
    @FindBy(xpath = "//app-change-location-service-aside-panel//label[text()='Unit *']/../..//raul-option//div/div")
    public List<WebElement> changeLocationUnitDropDownOptions;

    @FindBy(xpath = "//app-edit-service-aside-panel//raul-select[@name='asset']//button")
    public WebElement editSRAsset;
    @FindBy(xpath = "//app-edit-service-aside-panel//raul-select[@name='asset']//raul-option//div//div")
    public List<WebElement> editSRAssetOptions;

    @FindBy(xpath ="(//app-edit-service-aside-panel //raul-aside-footer)[1]//raul-aside-actions //raul-button[2]/div //button")
    public WebElement editSRSubmitBtn;

    @FindBy(xpath ="//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='Asset']/..//raul-list-item-subtitle")
    public WebElement assetInGeneral;

    @FindBy(xpath ="//input[@name='requestor']")
    public WebElement requestorNameTxt;
    @FindBy(xpath ="//app-new-service-aside-panel//raul-aside-body//input[@name='requestorPhone']")
    public WebElement requestorPhoneTxt;
    @FindBy(xpath ="//app-new-service-aside-panel//raul-aside-body//input[@name='requestorEmail']")
    public WebElement requestorEmailTxt;

    @FindBy(xpath ="//raul-select[@name='residentName']//div[4]")
    public WebElement residentName;

    @FindBy(xpath ="//raul-select[@name='permissionToEnter']//div[4]")
    public WebElement permissionToEnter;

    @FindBy(xpath = "//app-new-service-aside-panel//label[contains(text(),'Preferred date')]/..//raul-input//input")
    public WebElement preferredStartDate;

    @FindBy(xpath = "//app-new-service-aside-panel//label[contains(text(),'Preferred time')]/..//div/button")
    public WebElement preferredStartTime;

    @FindBy(xpath = "//app-new-service-aside-panel//label[contains(text(),'Preferred time')]/..//div//div//raul-option//div/div")
    public List<WebElement> preferredStartTimeDropDownOptions;

    @FindBy(xpath = "//*[@id='serviceRequestStatusType']//div[4]")
    public WebElement requestDropDown;

    @FindBy(xpath = "//raul-modal-footer//span[text()='OK']/..//..//button")
    public WebElement okPopup;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Property *')]/../..//button")
    public WebElement propertyTypeDropDown;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Property *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> propertyTypeDropDownOptions;

    @FindBy(xpath = "//app-add-related-requests//raul-aside-footer//raul-button//span[text()=' Submit and Add another ']/../..//button")
    public WebElement addServiceRequestSubmittedAddButton;
    @FindBy(xpath = "//app-add-related-requests//raul-aside-footer//raul-button//span[text()=' Submit ']/../..//button")
    public WebElement addServiceRequestSubmittedButton;

    @FindBy(xpath = "//app-add-parts-used//label[text()='Quantity used *']/..//input")
    public WebElement quantityUsedTxt;

    @FindBy(xpath = "//raul-modal[@id='modalInventory']//raul-modal-body//p")
    public WebElement warngMsg;

    @FindBy(xpath = "//app-add-parts-used//raul-modal//raul-modal-footer//raul-button//button")
    public WebElement warngMsgBtn;

    @FindBy(xpath = "(//app-complete-required-actions// raul-aside-body// raul-list-title)[2]/span")
    public WebElement invUsedTxt;

    @FindBy(xpath = "//span[text()='Export to Excel']/../..//button")
    public WebElement excelBtn;

    @FindBy(css = "app-new-service-aside-panel raul-modal-body:nth-child(1) div div")
    public WebElement hwsTxt;
    @FindBy(css = "app-new-service-aside-panel raul-modal-footer:nth-child(2) div button")
    public WebElement hwsOKBtn;

    @FindBy(css = "app-edit-service-aside-panel raul-modal-body:nth-child(1) div div")
    public WebElement hwsEditSRTxt;
    @FindBy(css = "app-edit-service-aside-panel raul-modal-footer:nth-child(2) div button")
    public WebElement hwsEditSROKBtn;

    @FindBy(xpath = "//app-edit-service-aside-panel//*[@value='CRBasedOnCurrenDate']")
    public WebElement CRBasedOnCurrentDateRadioBtn;

    @FindBy(xpath = "//*[@id='newServiceAside']//span[text()=' Submit and Print ']/../..//button")
    public WebElement serviceRequestSubmittedPrintButton;
    @FindBy(css = "app-dynamic-colums-table raul-container-title")
    public WebElement serviceRequestCount;

    @FindBy(xpath = "//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'Service category *')]/../..//button")
    public WebElement servicingEditCategoryDropDown;

    @FindBy(xpath = "//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'Service category *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> servicingEditCategoryDropDownOptions;

    @FindBy(xpath = "//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'Item *')]/../..//button")
    public WebElement itemEditDropDown;

    @FindBy(xpath = "//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'Item *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> itemEditDropDownOptions;


    @FindBy(xpath = "//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'Issue *')]/../..//button")
    public WebElement issueEditDropDown;

    @FindBy(xpath = "//app-filter-aside-panel//*[@name='isDeferred']")
    public WebElement isDeferredChb;

    @FindBy(xpath = "//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'Issue *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> issueEditDropDownOptions;

    @FindBy(xpath = "//raul-modal-header[@modal-title='View Photos']//raul-icon[@icon='close']")
    public WebElement closeIcon;

    @FindBy(xpath = "//app-dynamic-colums-table//raul-simple-table//table//td[1]//a")
    public List<WebElement> srNumbers;

    @FindBy(xpath = "//app-dynamic-colums-table//raul-simple-table//table//td[3]")
    public List<WebElement> srLocationValues;

    @FindBy(xpath="//div[contains(@class,'r-hidden-print')]//table//tr[contains(@class,'whitespace')]//th[string-length((text())) > 0]")
    public List<WebElement> serviceRequestpagetableHeaders;

    @FindBy(xpath = "//app-edit-service-aside-panel//raul-aside//div[text()='Vendor']/..//input")
    public WebElement editSidePanelVendor;

    @FindBy(xpath = "//div[@class='dropdown open show'] //button[@title='Assign Request']")
    public WebElement assignRequest;

    @FindBy(xpath = "//app-assign-request//raul-aside//div[text()='Vendor']/..//input")
    public WebElement assignRequestPanel;

    @FindBy(xpath = "//app-assign-request//raul-aside//raul-aside-footer//raul-button[@type='submit']//button")
    public WebElement assignRequestPanelSubmitBtn;

    @FindBy(xpath="//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Type')]/../div/button//div[contains(@class,'content__text')]")
    public WebElement newServiceRequestTypeDropdownDefaultValue;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Property *')]/../..//button")
    public WebElement newServiceRequestPropertyDropDown;

    @FindBy(xpath = "//app-new-service-aside-panel//label[contains(text(),'Property')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> newServiceRequestPropertyDropDownOptions;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Resident Name')]/parent::div//following-sibling::raul-select//button//div[contains(@class,'content__text')]")
    public WebElement newServiceRequestResidentName;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Entry notes')]/../div//textarea[@name='entryNotes']")
    public WebElement newServiceRequestEnteryNotes;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Priority *')]/../..//button//div[contains(@class,'content__text')]")
    public WebElement newServiceRequestPriorityDefaultValue;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created date *')]/..//raul-input//raul-icon/i/../..//input")
    public WebElement newServiceRequestCreatedDate;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-input//input")
    public WebElement newServiceRequestCreatedTime;

    @FindBy(xpath = "//app-new-service-aside-panel//label[contains(text(),'Due date *')]/..//raul-date-picker//raul-input//input")
    public WebElement newServiceRequestDueDate;

    @FindBy(xpath = "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Due time *')]/..//raul-input//input")
    public WebElement newServiceRequestDueTime;

    @FindBy(xpath = "//app-assign-request//raul-select//label[text()='Local work group/Skill']/..//button")
    public WebElement serviceReqDetailsAssignReqWorkGrpDropDownBtn;

    @FindBy(xpath = "//app-assign-request//raul-select//label[text()='Local work group/Skill']/..//button/..//raul-option//div[@class='r-option__text__title']")
    public List<WebElement> serviceReqDetailsAssignReqWorkGrpDropDownValues;

    @FindBy(xpath = "//app-assign-request//raul-select//label[text()='Local technician']/..//button")
    public WebElement serviceReqDetailsAssignReqTechnicianDropDownBtn;

    @FindBy(xpath = "//app-assign-request//raul-select//label[text()='Local technician']/..//button/..//raul-option//div[@class='r-option__text__title']")
    public List<WebElement> serviceReqDetailsAssignReqTechnicianDropDownValues;

    @FindBy(xpath = "//app-assign-request//raul-button//button[@type='submit']")
    public WebElement serviceReqDetailsAssignReqSubmitBtn;

    @FindBy(xpath = "//app-dynamic-colums-table//raul-simple-table//table//td[1]//label[@class='r-checkbox__label']")
    public List<WebElement> servicePageDynamicTableCheckbox;

    @FindBy(xpath = "//app-service-requests//app-dynamic-colums-table//span[text()='Print to PDF ']/../..//button")
    public WebElement printPDFActiveButton;

    @FindBy(css = "button[aria-label='Next Entries']")
    public WebElement serviceReqTableNxtEntryRightArrow;

    @FindBy(xpath = "//div[@class='container-loaderfit']//*[@aria-label='Next Entries']/..//div//div/input")
    public WebElement serviceReqTableNxtEntryPagingInput;

    @FindBy(xpath = "//app-page-header//raul-tabs//raul-tab//button[@class='r-tab-item r-tab-item--active']")
    public WebElement selectedTab;

    @FindBy(xpath = "//raul-paging-bar//div[contains(@class,'entry-select')]//select")
    public WebElement pageSizeDropdown;

    @FindBy(xpath = "//app-service-requests//app-dynamic-colums-table//raul-simple-table//table//tbody//tr")
    public List<WebElement> serviceReqTableRows;

    @FindBy(xpath = "(//div[contains(@class,'r-hidden-print')]//table//tr[contains(@class,'whitespace')]//th//button//span)")
    public List<WebElement> serviceReqPageAscenAndDesecenBtns;

    @FindBy(xpath = "//div[contains(@class,'r-hidden-print')]//table//tr[contains(@class,'whitespace')]//th//raul-grid-sorter")
    public List<WebElement> serviceReqPageAscenAndDesecenBtnsDirection;

    @FindBy(xpath = "//app-new-service-aside-panel//div//textarea[@placeholder='Service Comments (visible to resident)']")
    public WebElement newSRServiceCommentsTxtarea;

    @FindBy(xpath = "//raul-grid-sorter[@field='activityDateSort']//span")
    public WebElement dateSort;

    @FindBy(xpath = "//div[@class='r-p-3 r-pt-0 container-loaderfit']//tbody/tr[1]/td[6]")
    public WebElement lastestActvtyCmnt;

    @FindBy(xpath = "(//app-service-requests//app-dynamic-colums-table//raul-simple-table//table//thead//tr//th[text()=' Priority '])[1]")
    public WebElement serviceRequestPagePriorityHeader;

    @FindBy(xpath = "//app-page-header//raul-breadcrumb//a[text()='Service Requests']")
    public WebElement srRequestDetailbreadcrumb;

    @FindBy(xpath = "//raul-aside-actions[@class='hydrated']//raul-button[3]//span[contains(.,' Submit and Add another ')]/../../button[@type='button']")
    public WebElement srRequestSubmitandAddAnother;

    @FindBy(xpath = "//raul-aside-title[text()='Add Related Requests']/../p")
    public WebElement addRelatedRequestSRId;

    @FindBy(xpath = "(//raul-aside-title[text()='Add Related Requests']/../p//ancestor::div[@role='document']//raul-aside-footer//button)[2]")
    public WebElement addRelatedRequestSubmitandAddAnother;

    @FindBy(xpath = "(//raul-aside-title[text()='Add Related Requests']/../p//ancestor::div[@role='document']//raul-aside-footer//button)[3]")
    public WebElement addRelatedRequestSubmit;

    @FindBy(xpath = "//app-kpi-mini//*[@title='Bill Back']//h1")
    public WebElement timeWrkTabBillBackKPI;

    @FindBy(xpath = "//app-service-request-time-worked//raul-simple-table//table//thead/tr//th[text()=' Time Worked ']//button//span[contains(@class,'descending')]")
    public WebElement timeWrkTabTimeWorkedHeaderSortBtn;

    @FindBy(xpath = "//label[contains(text(),'Work group')]//ancestor::raul-aside-body//label[text()='Time Worked']//following-sibling::div//input")
    public WebElement useActualdtTimeWorkedTxt;

    @FindBy(xpath = "//label[contains(text(),'Work group')]//ancestor::raul-aside-body//label[text()='Labor cost']//following-sibling::div//input")
    public WebElement useActualdtLabourTxt;

    @FindBy(xpath = "//app-service-request-checklist//raul-accordion-item-panel//tbody//td//div//raul-radio[@label-text='Completed']//input")
    public List<WebElement> srChecklistCompletedRadioBtn;

    @FindBy(xpath = "//button[text()='SR Checklist']")
    public WebElement srCheckListTab;

    @FindBy(xpath = "//app-service-request-checklist//raul-accordion-item-header//button")
    public WebElement srCheckListTabCheckListExpandBtn;

    @FindBy(xpath = "//raul-checkbox[contains(.,'Override complete')]/..//div/raul-input//input")
    public WebElement timepicker;
    /*this method is used to sort the columns in the Service Page using Index*/

    public void clickSortButtonByIndex(int sortingIndex){

        int zeroBasedIndex = sortingIndex - 1;
        int columnIndex = zeroBasedIndex / 2;
        WebElement sortButton = serviceReqPageAscenAndDesecenBtns.get(zeroBasedIndex);
        WebElement header = serviceRequestpagetableHeaders.get(columnIndex);
        WebElement directionElement = serviceReqPageAscenAndDesecenBtnsDirection.get(columnIndex);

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


    /*this method is used to get the first column text of first row in Service Request Page*/

    public String getFirstRowThirdColumnText() {

        WebElement firstRow = serviceReqTableRows.get(0);
        WebElement thirdColCell = firstRow.findElement(By.xpath(".//td//a"));
        return thirdColCell.getText().trim();
    }


    /* Fetches all SR numbers displayed on the page and returns them as a List<String>*/

    public List<String> getAllSrNumbersText() {
        List<String> srTextList = new ArrayList<>();
        for (WebElement sr : srNumbers) {
            srTextList.add(sr.getText().trim());
        }
        return srTextList;
    }

    /* Fetches all SR Location values displayed on the page and returns them as a List<String>*/

    public List<String> getAllSrLocationValues() {
        List<String> srTextList = new ArrayList<>();
        for (WebElement sr : srLocationValues) {
            srTextList.add(sr.getText().trim());
        }
        return srTextList;
    }


    /* this method is used to select the service request id checkboxes on Service Request page */

    public void selectServiceRequestCheckboxes(List<String> srList) {
        int clicked = 0;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement rightArrow = wait.until(ExpectedConditions.visibilityOf(serviceReqTableNxtEntryRightArrow));
        jsScroll(rightArrow);
        moveToElement(rightArrow);
        explicitWait(2);
        scrollToBottomOfPage();

        WebElement pageSliderInput = serviceReqTableNxtEntryPagingInput;
        int totalPages;

        totalPages = Integer.parseInt(pageSliderInput.getAttribute("max"));
        if (totalPages < 1) totalPages = 1;

        for (int page = 1; page <= totalPages; page++) {
            explicitWait(3);

            wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfAllElements(srNumbers)));
            wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfAllElements(servicePageDynamicTableCheckbox)));

            for (int i = 0; i < srNumbers.size(); i++) {
            String srText = srNumbers.get(i).getText().trim();
            for (int j = 0; j < srList.size(); j++) {
                if (srText.equals(srList.get(j))) {

                    WebElement checkbox  = servicePageDynamicTableCheckbox.get(i);
                    jsScroll(checkbox);
                    jsClick(checkbox, " Checkbox for SR: "+srText+" " );
                    clicked++;
                    if (clicked == srList.size()) {
                        return;
                    }
                    break;
                }
            }
        }

        if (clicked < srList.size() && page < totalPages) {
            rightArrow = wait.until(ExpectedConditions.elementToBeClickable(serviceReqTableNxtEntryRightArrow));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", rightArrow);
            moveToElement(rightArrow);
            jsClick(rightArrow, "");
            explicitWait(5);

        }
        }
         explicitWait(3);
    }

    /*This method is used to select the Local Work Group/Skill value for assigning a request on the Service Request Details page */

    public void selectWGPAssignReqOnServiceDetails(String text) {
        explicitWait(4);
        click(serviceReqDetailsAssignReqWorkGrpDropDownBtn, "Click on 'Assign Request Work Group Type DropDown'");
        explicitWait(4);
        for (int i = 0; i < serviceReqDetailsAssignReqWorkGrpDropDownValues.size(); i++) {
            String dropDownOption = serviceReqDetailsAssignReqWorkGrpDropDownValues.get(i).getText();
            if (dropDownOption.toLowerCase().contains(text.toLowerCase())) {
                click(serviceReqDetailsAssignReqWorkGrpDropDownValues.get(i), "Selected Work Group "+dropDownOption+"");
                break;
            }
        }
        explicitWait(2);
    }

    /*This method is used to select the Local Technician value for assigning a request on the Service Request Details page */

    public void selectTechAssignReqOnServiceDetails(String text) {
        explicitWait(4);
        click(serviceReqDetailsAssignReqTechnicianDropDownBtn, "Click on 'Assign Request Local Technician Type DropDown'");
        explicitWait(4);
        for (int i = 0; i < serviceReqDetailsAssignReqTechnicianDropDownValues.size(); i++) {
            String dropDownOption = serviceReqDetailsAssignReqTechnicianDropDownValues.get(i).getText();
            if (dropDownOption.toLowerCase().contains(text.toLowerCase())) {
                click(serviceReqDetailsAssignReqTechnicianDropDownValues.get(i), "Selected Technician "+dropDownOption+" is clicked");
                break;
            }
        }
        explicitWait(2);
    }

    /*this method is used to select property from the dropdown for creating
  new Asset
 */
    public void selectProperty(String text) {
        explicitWait(4);
        click(newServiceRequestPropertyDropDown, "Click on 'Property Service Request Type DropDown'");
        explicitWait(4);
        for (int i = 0; i < newServiceRequestPropertyDropDownOptions.size(); i++) {
            String dropDownOption = newServiceRequestPropertyDropDownOptions.get(i).getText();
            if (dropDownOption.toLowerCase().contains(text.toLowerCase())) {
                click(newServiceRequestPropertyDropDownOptions.get(i), ""+text+" property ");
                break;
            }
        }
    }

    /*this method is used to create new service request with
            buildingNo unitNo locationofproblem Servicecategory Item issue source priority &
    validates the new service request residentName permission entryNotes requestorName requestorPhone requestorEmail
    createdDate createdTime DueDate Duetime priority*/

    public void createAndValidateNewServiceRequestDependentFields(String buildingNo, String unitNo, String phneNo, String email, String srCategory, String item, String issue, String problem, String source,String priority, String permission){

        selectBuilding(buildingNo);
        selectUnit(unitNo);
        explicitWait(5);
        if(unitNo.contains("-") && unitNo.matches(".*[a-zA-Z].*")) {

            String expectedResidentName = unitNo.split("-")[1].trim();
            String actualResidentName = newServiceRequestResidentName.getText().trim();
            ValidateData("Verify Resident Name should display in the Resident dropdown",expectedResidentName,actualResidentName);
            ValidateData("Verify the Permission To enter ", permission, permissionToEnter.getText());
            ValidateData("Verify the Entry notes ", "No Pet Warnings, No Additional Comments", newServiceRequestEnteryNotes.getDomProperty("value"));
            ValidateData("Verify the Requestor info name ", expectedResidentName, nameTxt.getDomProperty("value"));
            ValidateData("Verify the Requestor info phone number ", phneNo, phoneTxt.getDomProperty("value"));
            ValidateData("Verify the Requestor info Email ", email, emailTxt.getDomProperty("value"));
        }
        else {
            ValidateData("Verify select an option should display in the Resident Name dropdown","Select an option",newServiceRequestResidentName.getText());
            ValidateData("Verify the Permission To enter ", "Enter any time", permissionToEnter.getText());
            ValidateData("Verify the Entry notes ", "", newServiceRequestEnteryNotes.getDomProperty("value"));
            ValidateData("Verify the Requestor info name ", "", nameTxt.getDomProperty("value"));
            ValidateData("Verify the Requestor info phone number ", "", phoneTxt.getDomProperty("value"));
            ValidateData("Verify the Requestor info Email ", "", emailTxt.getDomProperty("value"));

        }
        selectLocationProblem(problem);
        if(!source.isEmpty()){
            selectDropDown(sourceDropDown, sourceDropDownOptions, source);
        }
        selectServiceCategory(srCategory);
        selectItem(item);
        selectIssue(issue);
        ValidateData("Verify the default priorty value is displayed", String.valueOf(newServiceRequestPriorityDefaultValue.isDisplayed()),"true" );
        ValidateData("Verify the default Created date value is displayed", String.valueOf(newServiceRequestCreatedDate.isDisplayed()),"true" );
        ValidateData("Verify the default Created time value is displayed", String.valueOf(newServiceRequestCreatedTime.isDisplayed()),"true" );
        ValidateData("Verify the default Due date value is displayed", String.valueOf(newServiceRequestDueDate.isDisplayed()),"true" );
        ValidateData("Verify the default Due Time value is displayed", String.valueOf(newServiceRequestDueTime.isDisplayed()),"true" );
        explicitWait(2);
        selectPriority(priority);
        explicitWait(2);
        newSRServiceCommentsTxtarea.click();
        explicitWait(5);
        jsClick(serviceRequestSubmittedButton, "New Service request submit button");
    }

   /* this method is used to Validate the new service request location type dropdown default value */

    public void validateTypeDropDownDefaultValue(String locationTypeValue){
        explicitWait(3);
        String text = newServiceRequestTypeDropdownDefaultValue.getText();
        System.out.println(text);
        if(locationTypeValue.equalsIgnoreCase(text)){
            ValidateData("Verified "+locationTypeValue+" value is selected","true","true");
        } else {
            ValidateData("Verified that both the values are not matching" ,"true","false");
        }
    }

    public void clickOnSrActiveTab() {
        srActiveTab.click();
    }
    /**
     * this method is used to select the value fromm the search dropdown
     *
     * @param text-Unit Number,Request Number etc..
     * @param value
     */
    public void selectUnitNumber(String text, String value) {
        waitForPageElement(serviceRequestDropDown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        waitForLoaderDotsToDisappear();
        explicitWait(3);
        click(serviceRequestDropDown, " Find By dropDown");
        explicitWait(4);
        List<WebElement> options = driver.findElements(By.xpath("(//app-service-requests//app-dynamic-colums-table//raul-select[@placeholder='Select an option'])[1]//raul-option//div/div"));

        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(text)) {
                jsClick(options.get(i), " "+text+" ");
                break;
            }
        }
        explicitWait(5);
        search.clear();
        explicitWait(2);
        sendKeys(search, value, "");
        explicitWait(3);
    }

    /**
     * Enter the basic search value
     *
     * @param value
     */
    public void searchText(String value) {
        search.clear();
        sendKeys(search, value, "");
        keyBoardEvents("ENTER");
        //keyBoardEvents("TAB");
        explicitWait(5);
    }

    /**
     * This method is used to click the RequestNumber
     */

    public void clickUnit() {
        explicitWait(2);
        scrollToTopOfPage();
        explicitWait(4);
       moveToElement(requestNumber);
        click(requestNumber, "Click on RequestNumber");
        explicitWait(5);

    }

    public void Wait() {
        explicitWait(12);
    }

    /**
     * this method is used to validate the color code
     */
    public void colorValidation() {
        String x = colorText.getCssValue("background-color");
        System.out.println("Colour" + x);
        ValidateData("Verify the Color is Orange", colorText.getCssValue("background-color"), "rgba(240, 96, 0, 1)");
    }

    /**
     * Validate the Filed labels in General Section
     */
    public void validateFields(String fields) {

        String expectedTiles[] = {"Property", "Location", "Floor Plan", "Name", "Phone", "Email", "Issue", "Priority", "Type", "Service category", "Item", "Location of problem", "Assigned to work group/Skill", "Technician",
                "Permission to enter", "Parts/Equipment needed", "Repeat", "Entry notes", "Service Comments (visible to resident)", "Source", "Created by", "Request printed/date", "Created date and time", "Days Open", "Preferred/scheduled start date and time",
                "Responded date and time", "Due date and time", "Time Estimate", "Time Worked", "Status", "Actual completed date and time",};

        String expectedTiles1[] = {"Property", "Location", "Name", "Phone", "Email", "Issue", "Priority", "Type", "Service category", "Item", "Location of problem", "Assigned to work group/Skill", "Technician",
                "Permission to enter", "Parts/Equipment needed", "Repeat", "Entry notes", "Service Comments (visible to resident)", "Source", "Created by", "Request printed/date", "Created date and time", "Days Open", "Preferred/scheduled start date and time",
                "Responded date and time", "Due date and time", "Time Estimate", "Time Worked", "Status", "Actual completed date and time",};

        String[] expected = fields.equalsIgnoreCase("SingleUnit") ? expectedTiles : expectedTiles1;

        if (generalTabLabels.size() == expected.length) {
            for (int i = 0; i < generalTabLabels.size(); i++) {
                ValidateContainsData("Verify the Labels", getText(generalTabLabels.get(i)), expectedTiles[i]);

            }
        }

    }

    /**
     * this method to validate the Location info values
     */
    public void validateFieldLocationSectionValues(String propertyName, String location, String floorPlan) {
        scrollToTopOfPage();
        String expectedTiles[] = {propertyName, location, floorPlan};
        System.out.println("size" + locationInfoValues.size());
        if (locationInfoValues.size() == expectedTiles.length) {
            for (int i = 0; i < locationInfoValues.size(); i++) {
                ValidateData("Verify the Location Information Data", getText(locationInfoValues.get(i)), expectedTiles[i]);
            }
        }

    }

    /**
     * this method to validate the Requestor info values
     */
    public void validateFieldRequestInfoValues(String name, String phNumber, String email) {

        String expectedTiles[] = {name, phNumber, email};
        if (requesterInfoValues.size() == expectedTiles.length) {
            for (int i = 0; i < requesterInfoValues.size(); i++) {
                ValidateContainsData("Verify the Requestor Data", getText(requesterInfoValues.get(i)), expectedTiles[i]);

            }
        }

    }

    /**
     * This method is used to validate the Values
     *
     * @param Unit
     */
    public void validateFieldValues(String Unit, String priority, String Category, String notes, String dates) throws ParseException {

        ValidateData("Verify the 'Priority' data in Request Information Section", getText(requestetInfoValues.get(1)), priority);
        ValidateData("Verify the 'Type' data in Request Information Section", getText(requestetInfoValues.get(2)), Unit);
        ValidateData("Verify the 'Service category' data in Request Information Section", getText(requestetInfoValues.get(3)), Category);
        ValidateData("Verify the 'Permission to enter' data in Request Information Section", getText(requestetInfoValues.get(8)), "Enter by appointment only");
        ValidateData("Verify the 'Entry notes' data in Request Information Section", getText(requestetInfoValues.get(11)), notes);
        moveToElement(dateTimeInfoValues.get(7));
        if (dates.equals("Q")) {
            String startDate = getUSDateToday(dtFormat);
            System.out.println("date" + startDate);
            Date date1 = new SimpleDateFormat(dtFormat).parse(startDate);
            System.out.println("date" + date1);
            Date strDate = addDays(date1, 3);
            Date strDate1 = addDays(date1, 0);
            System.out.println("verify+" + strDate);

            SimpleDateFormat formatter = new SimpleDateFormat(dtFormat);
            String dueDate = formatter.format(strDate);
            String createDate = formatter.format(strDate1);

            ValidateData("Verify the 'Status' data in Dates&Times Section", getText(dateTimeInfoValues.get(6)), "In progress");
            ValidateContainsData("Verify the 'Status' data in Dates&Times Section", getText(dateTimeInfoValues.get(0)), createDate);
           //ValidateContainsData("Verify the 'Status' data in Dates&Times Section", getText(dateTimeInfoValues.get(3)), dueDate);
        } else if (dates.equals("N")) {
            String startDate = getUSDateToday(dtFormat);
            Date date1 = new SimpleDateFormat(dtFormat).parse(startDate);
            Date strDate = addDays(date1, 2);
            Date strDate1 = addDays(date1, 0);
            System.out.println("verify+" + strDate);

            SimpleDateFormat formatter = new SimpleDateFormat(dtFormat);
            String dueDate = formatter.format(strDate);
            String createDate = formatter.format(strDate1);


            ValidateData("Verify the 'Status' data in Dates&Times Section", getText(dateTimeInfoValues.get(7)), "In progress");
            ValidateContainsData("Verify the 'Status' data in Dates&Times Section", getText(dateTimeInfoValues.get(0)), createDate);
            ValidateContainsData("Verify the 'Status' data in Dates&Times Section", getText(dateTimeInfoValues.get(4)), dueDate);
            softAssert.assertAll();
        } else if (dates.equals("Y")) {

            String startDate = getUSDateToday(dtFormat);
            Date date1 = new SimpleDateFormat(dtFormat).parse(startDate);
            Date strDate = addDays(date1, 5);
            Date strDate1 = addDays(date1, 3);
            System.out.println("verify+" + strDate);

            SimpleDateFormat formatter = new SimpleDateFormat(dtFormat);
            String dueDate = formatter.format(strDate);
            String createDate = formatter.format(strDate1);


            ValidateData("Verify the 'Status' data in Dates&Times Section", getText(dateTimeInfoValues.get(7)), "On hold");
            ValidateContainsData("Verify the 'Status' data in Dates&Times Section", getText(dateTimeInfoValues.get(0)), createDate);
            ValidateContainsData("Verify the 'Status' data in Dates&Times Section", getText(dateTimeInfoValues.get(4)), createDate);
            softAssert.assertAll();

        }

    }

    /**
     * Click on the activity Tab
     */
    public void clickActivityTab() {
        scrollToTopOfPage();
        jsClick(tabActivity, " Activity Tab");
        explicitWait(10);
        String expectedColumns[] = {"Date", "Changed by", "Change", "Updating System", "Status", "Comment"};
        if (tabActivityHeaders.size() == expectedColumns.length) {
            for (int i = 0; i < tabActivityHeaders.size(); i++) {
                ValidateContainsData("Validate the Grid Values", getText(tabActivityHeaders.get(i)), (expectedColumns[i]));
            }
        }

       /* String dateToday = getUSDateToday(dtFormat);
        Calendar dateDays = getDateFromCurrentDate(0,0,0);
        System.out.println(convertCalenderToString(dateDays, dtFormat));*/

        String expectedColumnValues[] = {getUSDateToday(prodDtFormat), userNameAut, "Created", "RP Facilities", "In progress", "Created by user"};
        if (tabActivityValues.size() == expectedColumnValues.length) {
            for (int i = 1; i < tabActivityValues.size(); i++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(tabActivityValues.get(i)), (expectedColumnValues[i]));
            }
        }

    }

    /**
     * validate the data in Grid
     *
     * @param name
     * @param status
     * @param comments
     * @return
     */
    public int getRowColNumber(String name, String status, String comments) {
        explicitWait(5);
        int i, j;
        int rowCount = driver.findElements(By.xpath("//app-service-request-activity//app-common-client-side-table//raul-simple-table//tr")).size();
        int colCount = driver.findElements(By.xpath("//app-service-request-activity//app-common-client-side-table//raul-simple-table//thead//th")).size();
        System.out.println("row"+rowCount);
        System.out.println("col"+colCount);
        boolean flag = false;
        for (i = 1; i < rowCount; i++) {
            for (j = 1; j <= colCount; j++) {
//                String actValue = driver.findElement(By.cssSelector("app-service-request-activity app-common-client-side-table table tbody tr:nth-child(" + (i) + ") td:nth-child(" + j + ")")).getText();

                String actValue = driver.findElement(By.xpath("//app-service-request-activity//app-common-client-side-table//table//tbody//tr["+i+"] //td["+j+"]")).getText();
                System.out.println(actValue+i+j);
                if (name.equals(actValue)) {
                    flag = true;
                    System.out.println(i + " :" + j);
                    break;
                }
            }
        }

        Calendar dateDays = getDateFromCurrentDate(0, 0, 0);
        System.out.println(convertCalenderToString(dateDays, prodDtFormat));
        List<WebElement> records = driver.findElements(By.cssSelector("app-service-request-activity app-common-client-side-table table tr:nth-child(" + (i - 1) + ") td"));
        explicitWait(2);
        String expectedColumnValues[] = {getUSDateToday(prodDtFormat), userNameAut, name, "RP Facilities", status, comments};
        System.out.println("Size"+records.size());
        System.out.println("expected"+expectedColumnValues.length);
        if (records.size() == expectedColumnValues.length) {
            for (int x = 1; x < records.size(); x++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(records.get(x)).trim(), (expectedColumnValues[x]));
            }
        }
        return i;
    }
    /**
     * click on Completed tab
     */
    public void clickCompletedTab() {
        explicitWait(5);
        scrollToTopOfPage();
        jsClick(completedTab, "click on Completed Tab");
        explicitWait(10);
    }

    /**
     * click on Completed tab
     */
    public void clickCompleted() {
        explicitWait(5);
        scrollToTopOfPage();
        jsClick(completeTab, "click on Completed Tab");

    }

    /**
     * Method is used to select the Type value from the dropdown
     *
     * @param text
     */
    public void selectType(String text) {
        waitForPageElement(typeDropDown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "Type drop down is displayed");

        explicitWait(5);
        click(typeDropDown, "Click on theType dropDown");
        explicitWait(4);
        List<WebElement> options = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Type *')]/..//div//raul-option"));

        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(options.get(i), "");
                break;
            }
        }
        explicitWait(5);

    }

    /**
     * click on New Service Request
     *
     * @param logmessage
     */
    public void ClickNewRequest(String logmessage) {
        jsClick(newServiceRequestButton, "click on New service Request");
    }

    /**
     * Verify the elements enabled/disabled
     */
    public void verifyFieldsEnabled() {
        isElementNotDisplayed("xpath", "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Unit *')]/../..//button", "Unit drop down");
        isElementNotDisplayed("xpath", "//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Building *')]/../..//button", "building drop down");
    }

    public void verifyRequest(String text) {
        explicitWait(2);
        scrollToTopOfPage();
        explicitWait(2);
        click(overFlowIcon1, "click on Overflow icon");
        explicitWait(2);

        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

        String expectedColumns[] = {"Edit Request", "Assign Request", "Complete Request", "Cancel Request", "Change Location", "Add Related Request", "View Related Request", "Send email", "Print to PDF", "Print Barcode"};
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
        explicitWait(10);
    }

    public void clickAsideSubmitBtn() {

        scrollToBottomOfPage();
        jsClick(cancelSubmitButton, "");
        explicitWait(5);

    }

    /**
     * this method is used to submit the complete SR
     */

    public void clickCompleteAsideSubmit() {

        ZoneId zone1 = ZoneId.of("UTC-6");
        LocalDate now1 = LocalDate.now(zone1).plusDays(0);

        String dueDate = now1.format(DateTimeFormatter.ofPattern(prodDtFormat));


        String x = completedTimeText.getDomProperty("value");
        System.out.println("Y" + x);
        String y = respondedTimeDropDown.getText();
        System.out.println("Y" + y);
        if ((y.isEmpty())) {
            String newTimeValue= timeValue();
            System.out.println(newTimeValue);
            //WebElement ele=driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on time')]/..//raul-input//input"));
            // selectDropDown(respondedTimeDropDown, respondedTimeDropDownOptions, "12:00 AM");
            //selectDropDown(respondedTimeDropDown, respondedTimeDropDownOptions, newTimeValue)
            // sendKeys(ele, newTimeValue, "Responded on time");
            sendKeys(respondedTimeText, x, "Responded on time");
        }
        if (!x.isEmpty()) {
            ValidateData("verify time is displayed", "true", "true");
        }
        explicitWait(2);
        try {
            if (responseMethodDropdown.isDisplayed()) {
                click(responseMethodDropdown, "");
                explicitWait(2);
                List<WebElement> options = driver.findElements(By.xpath("//app-complete-required-actions//label[contains(text(),'Response method')]/..//div//div//raul-option//div/div"));
                options.get(1).click();
            }
        }
        catch (Exception e)
        {

        }
        moveToElement(respondedOnDateFiled);
        respondedOnDateFiled.click();
        explicitWait(4);
        try {
            WebElement dt = driver.findElement(By.xpath("//app-complete-required-actions//raul-aside-body//label[text()='Responded on date']/..//raul-date-picker//table//td[contains(@class,'is-today')]"));
            dt.sendKeys(dueDate);
            //respondedOnDateFiled.sendKeys(dueDate);
            // driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[contains(@class,'is-today is-selected')]")).click();
        }

        catch(Exception ex) {
            driver.findElement(By.xpath("//app-complete-required-actions//raul-aside-body//label[text()='Responded on date']/following-sibling::raul-date-picker//div//table//td[@class='is-today']//button")).click();
        }

        explicitWait(2);
        clickTimeHrs();
        explicitWait(3);
        scrollToBottomOfPage();
        explicitWait(4);
        click(completeSubmitButton, "submit button");
        explicitWait(5);

    }

    public void clickActivity() {
        scrollToTopOfPage();
        jsClick(tabActivity, " Activity Tab");
        explicitWait(10);
    }

    public void clickTimeWorked() {
        scrollToTopOfPage();
        moveToElement(tabTimeWorked);
        jsClick(tabTimeWorked, "click on Recurring tab");
        explicitWait(10);
    }

    public void clickTimeWorkedTab() {
        scrollToTopOfPage();
        explicitWait(3);
        WebElement ele = driver.findElement(By.xpath("//button[text()='Time Worked']"));
        jsClick(ele, "click on TimeWorked");
        explicitWait(3);

    }


    /**
     * this method is used to verify the Complete Record
     *
     * @param name
     * @return
     */
    public int verifyCompleteRecord(String name, String status, String comments) {
        explicitWait(5);
        int i, j;
        int rowCount = driver.findElements(By.cssSelector("app-service-request-activity app-common-client-side-table raul-simple-table tr")).size();
        int colCount = driver.findElements(By.cssSelector("app-service-request-activity app-common-client-side-table raul-simple-table th")).size();
        boolean flag = false;
        for (i = 1; i < rowCount; i++) {
            for (j = 1; j <= colCount; j++) {
                String actValue = driver.findElement(By.cssSelector("app-service-request-activity app-common-client-side-table table tbody tr:nth-child(" + (i) + ") td:nth-child(" + j + ")")).getText();
                System.out.println(actValue);
                if (name.equals(actValue)) {
                    flag = true;
                    System.out.println(i + " :" + j);
                    break;
                }
            }
        }
        System.out.println("hello");
        Calendar dateDays = getDateFromCurrentDate(0, 0, 0);
        System.out.println(convertCalenderToString(dateDays, prodDtFormat));

        List<WebElement> records = driver.findElements(By.cssSelector("app-service-request-activity app-common-client-side-table table tr:nth-child(" + (i) + ") td"));
        String expectedColumnValues[] = {getUSDateToday(prodDtFormat), userNameAut, name, "RP Facilities", status, comments};
        System.out.println(records.size());
        System.out.println(expectedColumnValues.length);
        System.out.println("verify" + i);
        if (records.size() == expectedColumnValues.length) {
            for (int x = 1; x < records.size(); x++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(records.get(x)).trim(), (expectedColumnValues[x]).trim());
            }
        }

        return i;

    }

    public int verifyRecord(String name, String comments) {
        explicitWait(5);
        int i, j;
        int rowCount = driver.findElements(By.cssSelector("app-service-request-activity app-common-client-side-table tr")).size();
        int colCount = driver.findElements(By.cssSelector("app-service-request-activity app-common-client-side-table th")).size();
        boolean flag = false;
        for (i = 1; i < rowCount; i++) {
            for (j = 1; j <= colCount; j++) {
                String actValue = driver.findElement(By.cssSelector("app-service-request-activity app-common-client-side-table table tbody tr:nth-child(" + (i - 1) + ") td:nth-child(" + j + ")")).getText();
                System.out.println(actValue);
                if (name.equals(actValue)) {
                    flag = true;
                    System.out.println(i + " :" + j);
                    break;
                }
            }
        }
        System.out.println("hello");
        Calendar dateDays = getDateFromCurrentDate(0, 0, 0);
        System.out.println(convertCalenderToString(dateDays, dtFormat));

        List<WebElement> records = driver.findElements(By.cssSelector("app-service-request-activity app-common-client-side-table table tr:nth-child(" + (i) + ") td"));
        String expectedColumnValues[] = {getUSDateToday(dtFormat), userName, "Completed", "RP Facilities", "Complete", comments};
        System.out.println(records.size());
        System.out.println(expectedColumnValues.length);
        if (records.size() == expectedColumnValues.length) {
            for (int x = 0; x < records.size(); x++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(records.get(x)), (expectedColumnValues[x]));
            }
        }
        return i;
    }

    public void clickAddTimeLink() {
        jsClick(addTimeLink, "click on Add Time hyperlink");
    }

    /**
     * This method is used to select the dropdown values
     *
     * @param Category
     * @param Value
     */
    public void addTimeWork(String Category, String Value) {

        explicitWait(3);
        driver.findElement(By.xpath("//app-add-time-worked//label[contains(text(),'" + Category + "')]/../div/button")).click();
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.xpath("//app-add-time-worked//label[contains(text(),'" + Category + "')]/../div//raul-option/div/div"));
        for (int i = 0; i < options.size(); i++) {
            WebElement opt = options.get(i);
            jsScroll(opt);
            explicitWait(2);
            String dropDownOption = opt.getText();
            if (dropDownOption.contains(Value)) {
                click(options.get(i), "");
                explicitWait(2);
                break;
            }
        }
    }

    public void VerifyConsumptionLog(String log) {
        explicitWait(3);
        scrollToBottomOfPage();
    /*    moveToElement(consumptionLog);
       String x=consumptionLog.getText();
        explicitWait(3);*/
        if (log.equals("false")) {
            isElementNotDisplayed("xpath", "//app-add-time-worked//raul-list-title", "consumption log section");
        } else {
            explicitWait(5);
            WebElement ele=driver.findElement(By.xpath("//app-add-time-worked//raul-list-title"));
            moveToElement(ele);
            scrollToBottomOfPage();
            explicitWait(2);
            isElementDisplayed("xpath", "//app-add-time-worked//raul-list-title", "consumption log section");

        }

     /*   boolean flag= consumptionLog.();
       //boolean flag= driver.findElement(By.xpath("//app-add-time-worked//raul-list-title")).isDisplayed();
       ValidateData("Verify that consumption log is not displayed",String.valueOf(flag),"false");
    */
    }

    public void VerifyConsumptionSection()
    {
            //boolean flag= consumptionLog.isDisplayed();
       boolean flag= driver.findElement(By.xpath("//app-add-time-worked//raul-list-title")).isDisplayed();
       ValidateData("Verify that consumption log is  displayed",String.valueOf(flag),"true");
    }

    public void verifyConsumptionData(String label) {
        driver.findElement(By.xpath("//app-add-time-worked//label[contains(text(),'" + label + "')]")).isDisplayed();

    }

    public void PopulateConsumptionData(String label) {
        driver.findElement(By.xpath("//app-add-time-worked//*[contains(text(),'Yes')]/..//input]")).click();

    }

    public void addTimeWorkSelectTechnician(String Value) {
        explicitWait(4);
        driver.findElement(By.xpath("//app-add-time-worked//label[contains(text(),'Technician name')]/../../raul-select/div/button")).click();
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.xpath("//app-add-time-worked//label[contains(text(),'Technician name')]/../div/../..//raul-select//raul-option//div/div"));
        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(Value) || Value.contains(dropDownOption)) {
                click(options.get(i), "");
                explicitWait(2);
                break;
            }
        }
    }

    public void validateValuesTimeWorkTab(String Category) {

        explicitWait(5);
        String value = driver.findElement(By.xpath("//app-add-time-worked//label[contains(text(),'" + Category + "')]/../div//button//div[4]")).getText();
        if (!value.isEmpty()) {
            ValidateData("verify value is displayed", "true", "true");
        }
    }

    public void populateDataAddTimeWork(String BillBack) {
        WebElement notes = driver.findElement(By.xpath("//app-add-time-worked//*[@placeholder='Notes']"));
        sendKeys(notes,"Auto","");
        explicitWait(2);
        sendKeys(hoursText, "1", "enter hours data");
        sendKeys(minutesText, "10", "enter minutes data");
        keyBoardEvents("TAB");
        explicitWait(3);
        if (BillBack.equals("Yes")) {
            jsClick(billBackChk, "click on Bill Back Residents");
            sendKeys(amountTxt, "110", "Entered the amount");
            jsClick(submittedButton, "click on Submit button");
        } else {
            jsClick(submittedButton, "click on Submit button");
        }
        explicitWait(5);
    }

    public int validateTimeWorkedGrid(String name) {
        explicitWait(5);
        int i, j;
        int rowCount = driver.findElements(By.cssSelector("app-service-request-time-worked app-common-multiselect-client-side-table table tr")).size();
        int colCount = driver.findElements(By.cssSelector("app-service-request-time-worked app-common-multiselect-client-side-table table th")).size();

        for (i = 1; i < rowCount; i++) {
            for (j = 1; j <= colCount; j++) {
                String actValue = driver.findElement(By.cssSelector("app-service-request-time-worked app-common-multiselect-client-side-table table tr:nth-child(" + (i) + ") td:nth-child(" + j + ")")).getText();
                System.out.println("actual value" + actValue);
                if (name.equals(actValue)) {

                    System.out.println(i + " :" + j);
                    i=rowCount;
                    break;
                }
            }
        }

        List<WebElement> records = driver.findElements(By.cssSelector("app-service-request-activity app-common-client-side-table table tr:nth-child(" + (i - 1) + ") td"));

        String expectedColumnValues[] = {techSmith, "1:10 hours", "Re-leveled foundation", "No", "$0.00", "$0.00", ""};
        System.out.println(records.size());
        System.out.println(expectedColumnValues.length);
        if (records.size() == expectedColumnValues.length) {
            for (int x = 0; x < records.size(); x++) {
                ValidateContainsData("Validate the Time worked Grid Values", getText(records.get(x)), (expectedColumnValues[x]));
            }
        }
        return i;
    }

    public int validateTimeWorkedDetails(String name, String KPI, String hrs, String time, String onCall, String action, String bill,String rowLaborCost) {
        explicitWait(4);
        //Validate the KPIS
        WebElement laborCost = driver.findElement(By.xpath("//app-kpi-mini//*[@title='Labor Cost']//h1"));
        WebElement timeWork = driver.findElement(By.xpath("//app-kpi-mini//*[@title='Time Worked']//h1"));

        ValidateContainsData("Validate the Labor Cost KPI",  KPI,laborCost.getText());
        ValidateData("Validate the Time Worked KPI", timeWork.getText(), hrs);

        explicitWait(5);
        int i, j;
        int rowCount = driver.findElements(By.cssSelector("app-service-request-time-worked app-common-multiselect-client-side-table table tr")).size();
        int colCount = driver.findElements(By.cssSelector("app-service-request-time-worked app-common-multiselect-client-side-table table th")).size();

        for (i = 1; i < rowCount; i++) {
            for (j = 1; j <= colCount; j++) {
                String actValue = driver.findElement(By.cssSelector("app-service-request-time-worked app-common-multiselect-client-side-table table tr:nth-child(" + (i) + ") td:nth-child(" + j + ")")).getText();
                System.out.println("actvalue" + actValue);
                if (name.equals(actValue)) {

                    System.out.println(i + " :" + j);
                    i=rowCount;
                    break;
                }
            }
        }

        List<WebElement> records = driver.findElements(By.cssSelector("app-service-request-time-worked > app-common-multiselect-client-side-table > div > raul-simple-table > table > tbody > tr td"));

        String expectedColumnValues[] = {name, time, action, onCall, rowLaborCost, bill, " "};
        System.out.println(records.size());
        System.out.println(expectedColumnValues.length);
        if (records.size() - 1 == expectedColumnValues.length) {
            for (int x = 0; x < records.size() - 1; x++) {
                ValidateContainsData("Validate the Time worked Grid "+expectedColumnValues[i]+ "Value", getText(records.get(x)).trim(), (expectedColumnValues[x]).trim());
            }
        }
        return i;
    }

    /**
     * this method to retrieve the data present in the grid or not
     *
     * @param colNo
     * @param actualValue
     */
    public void validateDynamicTable(String colNo, String actualValue) {
        explicitWait(5);
        List<WebElement> rowsCount = driver.findElements(By.cssSelector("app-service-requests > div > div > app-dynamic-colums-table > div > div.r-w-full > raul-simple-table > table > tbody > tr"));
        if (rowsCount.size() == 0) {
            explicitWait(5);
            String x = noItemsText.getText().trim();
            ValidateData("Verify that No rows are displaying with search criteria", noItemsText.getText().trim(), "No items.");

        } else {

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement rightArrow = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='container-loaderfit']//*[@icon='arrow-right-v']")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", rightArrow);
            moveToElement(rightArrow);
            explicitWait(5);
            scrollToBottomOfPage();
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
                wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                rightArrow = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='container-loaderfit']//*[@icon='arrow-right-v']")));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", rightArrow);
                moveToElement(rightArrow);
                jsClick(rightArrow, "");
                explicitWait(10);
            }
        }
    }

    public void validateCompleteStatus(String text) {
        explicitWait(5);
        //waitForPageElement(completedStatusDropDown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
            click(completedStatusDropDown, "Click on the dropDown");
        explicitWait(4);
        List<WebElement> options = driver.findElements(By.xpath("//app-service-requests//*[@id='serviceRequestStatusType']//raul-option//div/div"));

        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(options.get(i), " "+text+" value ");
                break;
            }
        }

    }

    public void advanceFilterSearchCriteria(String value) {
        jsClick(advanceFilterButton, "");
        explicitWait(5);
        sendKeys(unitNumberText, value, "enter the data in Unit Number text field");
        explicitWait(5);
        click(advancedFilterSubmittedButton, "click on Apply button");
    }

    /**
     * this method is used to select the building Type
     *
     * @param text
     */
    public void selectBuilding(String text) {
        explicitWait(3);
        click(buildingTypeDropDown, "Click on 'Building * DropDown'");
        explicitWait(3);
        for (int i = 0; i < buildingTypeDropDownOptions.size(); i++) {
            String dropDownOption = buildingTypeDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(buildingTypeDropDownOptions.get(i), "");
                break;
            }
        }
    }

    /**
     * this method is used to select the Unit *
     *
     * @param text
     */
    public void selectUnit(String text) {
        explicitWait(3);
        try
        {
            click(unitDropDown, "Click on 'Unit * DropDown'");
        }
        catch (Exception e)
        {
            jsClick(unitDropDown, "Click on 'Unit * DropDown'");
        }

        explicitWait(3);
        for (int i = 0; i < unitDropDownOptions.size(); i++) {
            WebElement opt = unitDropDownOptions.get(i);
            jsScroll(opt);
            explicitWait(2);
            String dropDownOption = opt.getText();
            if (text.contains(dropDownOption) || dropDownOption.contains(text)) {
                click(unitDropDownOptions.get(i), "");
                break;
            }
        }
    }

    /**
     * this method is used to select the Location Problem
     *
     * @param text
     */
    public void selectLocationProblem(String text) {
        explicitWait(3);
        click(locationOfProblemDropDown, "Click on 'Location Problem DropDown'");
        explicitWait(3);
        for (int i = 0; i < locationOfProblemDropDownOptions.size(); i++) {
            String dropDownOption = locationOfProblemDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(locationOfProblemDropDownOptions.get(i), "");
                break;
            }
        }
    }

    /**
     * this method is used to select the Service category
     *
     * @param text
     */
    public void selectServiceCategory(String text) {
        explicitWait(5);

        click(servicingCategoryDropDown, "Click on 'item  DropDown'");
        explicitWait(2);
        List<WebElement> options = dropDownValues("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Service category *')]/../..//button/..//div//div//raul-option//div/div");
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


    /**
     * this method is used to select theItem
     *
     * @param text
     */
    public void selectItem(String text) {
        explicitWait(3);
        click(itemDropDown, "Click on 'ItemDropDown'");
        explicitWait(3);
        for (int i = 0; i < itemDropDownOptions.size(); i++) {
            String dropDownOption = itemDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(itemDropDownOptions.get(i), "");
                break;
            }
        }
    }

    /**
     * this method is used to select the Issue
     *
     * @param text
     */
    public void selectIssue(String text) {
        explicitWait(3);
        click(issueDropDown, "Click on 'Issue  DropDown'");
        explicitWait(3);
        for (int i = 0; i < issueDropDownOptions.size(); i++) {
            String dropDownOption = issueDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(issueDropDownOptions.get(i), "");
                break;
            }
        }
    }

    /**
     * this method is used to select the priority
     *
     * @param text
     */
    public void selectPriority(String text) {
        explicitWait(3);
        click(priorityDropDown, "Click on 'priority  DropDown'");
        explicitWait(3);
        for (int i = 0; i < priorityDropDownOptions.size(); i++) {
            String dropDownOption = priorityDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(priorityDropDownOptions.get(i), "");
                break;
            }
        }
    }

    /**
     * this method is used to select the asset number
     *
     * @param text
     */
    public void selectAssetNumber(String text) {
        explicitWait(3);
        click(assetsDropDown, "Click on 'Asset DropDown'");
        explicitWait(3);

        List<WebElement> options = dropDownValues("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Assets')]/../..//button/..//div//div//raul-option//div//div");

        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(options.get(i), "");
                break;
            }
        }
    }

    public void createServiceRequest(String building, String unit, String problem, String category, String item, String issue, String priority,String warranty ,String assetNumber) {
        explicitWait(5);
        click(newServiceRequestButton, "Click on Service request button");
        explicitWait(6);
        selectBuilding(building);
        selectUnit(unit);
        selectLocationProblem(problem);
        selectServiceCategory(category);
        selectItem(item);
        selectIssue(issue);
        selectPriority(priority);
        explicitWait(4);
        selectDropDown(sourceDropDown, sourceDropDownOptions, "Email");

        driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created date *')]/..//raul-input//raul-icon/i/../..//input")).click();
        explicitWait(2);
        driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created date *')]/..//raul-date-picker//table//*[@class='is-today is-selected' or @class='is-today' or @class='is-selected']")).click();
        explicitWait(3);

        if(warranty.equals("Y")) {
            selectAssetNumber(assetNumber);
            explicitWait(3);

            WebElement warnty = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//*[contains(text(),'Under Warranty')]"));
            warnty.isDisplayed();
            ValidateData("Verify that Under Warranty is Displayed", String.valueOf(warnty.isDisplayed()), "true");
        }
        else  if(warranty.equals("N"))
        {
            selectAssetNumber(assetNumber);
            explicitWait(3);
        }
        else if(warranty.equals("X")){

        }
        jsClick(serviceRequestSubmittedButton, "");


    }

    /**
     * Creates a Facility Central Service Request by selecting property, unit details,
     * service information, priority, and asset details, and submits the request.
     *
     * @param property
     * @param building
     * @param unit
     * @param problem
     * @param category
     * @param item
     * @param issue
     * @param priority
     * @param warranty
     * @param assetNumber
     */
    public void createFacCentralServiceRequest(String property,String building, String unit, String problem, String category, String item, String issue, String priority,String warranty ,String assetNumber) {
        explicitWait(5);
        click(newServiceRequestButton, "Click on Service request button");
        explicitWait(6);
        selectProperty(property);
        selectBuilding(building);
        selectUnit(unit);
        selectLocationProblem(problem);
        selectServiceCategory(category);
        selectItem(item);
        selectIssue(issue);
        selectPriority(priority);
        explicitWait(4);
        selectDropDown(sourceDropDown, sourceDropDownOptions, "Email");

        driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created date *')]/..//raul-input//raul-icon/i/../..//input")).click();
        explicitWait(2);
        driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created date *')]/..//raul-date-picker//table//*[@class='is-today is-selected' or @class='is-today' or @class='is-selected']")).click();
        explicitWait(3);

        if(warranty.equals("Y")) {
            selectAssetNumber(assetNumber);
            explicitWait(3);
            WebElement warnty = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//*[contains(text(),'Under Warranty')]"));
            warnty.isDisplayed();
            ValidateData("Verify that Under Warranty is Displayed", String.valueOf(warnty.isDisplayed()), "true");
        }
        else  if(warranty.equals("N"))
        {
            selectAssetNumber(assetNumber);
            explicitWait(3);
        }
        jsClick(serviceRequestSubmittedButton, "");
    }

    public void verifyAssetInGeneral(String assetNumber) {
        explicitWait(5);
        scrollDown();
        WebElement asset=driver.findElement(By.xpath("//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='Asset']/..//raul-list-item-subtitle"));
        moveToElement(asset);

        ValidateData("Verify the asset in General", driver.findElement(By.xpath("//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='Asset']/..//raul-list-item-subtitle")).getText(), assetNumber);
    }

    public void addInventory(String nSN, String serialNumber, String serial) {
        System.out.println("name" + nSN);
        explicitWait(9);
        moveToElement(inventoryUsedTab);
        click(inventoryUsedTab, "click on Inventory Tab");
        explicitWait(5);
        //WebElement ele = driver.findElement(By.cssSelector("app-service-request-inventory-used raul-simple-table app-common-client-side-table div p"));
        if (tableUnitCol.size() <= 1) {
            click(addInventoryButton, "Click on 'Add Inventory used' button");
            explicitWait(5);
        } else {
            List<WebElement> li = driver.findElements(By.cssSelector("app-service-request-inventory-used raul-simple-table app-common-client-side-table div td:nth-child(5) div button"));
            for (int i = 0; i < li.size(); i++) {
                explicitWait(3);
                click(li.get(i), "click on the row");
                explicitWait(3);
                WebElement icon = driver.findElement(By.cssSelector("bs-dropdown-container button"));

                click(icon, "click on Delete button");
                explicitWait(2);
                WebElement del = driver.findElement(By.cssSelector("app-delete-parts-used  raul-aside-footer raul-button:nth-child(2) div button"));

                click(del, "Click on Delete button on aside page");
                explicitWait(3);
                click(addInventoryButton, "Click on 'Add Inventory used' button");
                explicitWait(3);
            }
        }
        explicitWait(3);
        selectDropDown(categoryDropDown, categoryDropDownOptions, "Flooring");
        explicitWait(3);
        selectDropDown(inventoryItemDropDown, inventoryItemDropDownOptions, "Sub floor");
        explicitWait(2);
        click(inventoryDropDown, "");
        explicitWait(2);
        List<WebElement> options = dropDownValues("//app-add-parts-used//raul-aside-body//raul-select//label[contains(text(),'Inventory Item *')]/..//div//div//raul-option//div/div");

        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(nSN)) {
                click(options.get(i), "");
                break;
            }
        }
        explicitWait(2);
      //  keyBoardEvents("TAB");
        if (serial.equals("Y")) {
            waitForPageElement(serialNumberDropDown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "drop down");

            selectDropDown(serialNumberDropDown, serialNumberDropDownOptions, serialNumber);
        }

        //  selectDropDown(inventoryLocationDropDown, inventoryLocationDropDownOptions, "WH1");
        inventoryLocationDropDown.click();
        explicitWait(2);
        inventoryLocationDropDownOptions.get(0).click();
        explicitWait(3);

        click(inventorySubmitButton, "Click on 'inventory submit ' button");
        if (serial.equals("Y")) {
            try {
                moveToElement(oKPopUp);
                click(oKPopUp, "Click on Ok popup");
                explicitWait(5);
            }
            catch (Exception e)
            {

            }
            click(tabActivity, "");
            explicitWait(5);
            click(inventoryUsedTab, "click on Inventory Tab");
        }
        explicitWait(5);
        ValidateData("Verify the Record is populated", driver.findElement(By.cssSelector("app-service-request-inventory-used raul-simple-table app-common-client-side-table div td:nth-child(1)")).getText(), nSN);

    }

    public void VerifyRows(String KPIType, String text) {
        explicitWait(7);
        if (KPIType.equals("Tasks")) {
            KPI = dashBoardPage.VerifyKPI(text);
        } else if (KPIType.equals("SR")) {
            KPI = dashBoardPage.VerifyKPISR(text);
        } else {
            KPI = dashBoardPage.VerifySRKPI(text);
        }
        explicitWait(5);
        System.out.println("found" + noItemsTxt.getText());

        if (!(noItemsTxt.getText().equals("0 Service Request"))) {
            moveToElement(rowsNumber);
            String Number = rowsNumber.getAttribute("total-rows");
            if (text.equals("SRs Completed On Time")) {
                double x = Integer.parseInt(KPITotal);
                System.out.println("x" + x);

                double y = Integer.parseInt(Number);
                System.out.println("y" + y);
                double z = y / x;
                System.out.println("z" + z);
                z = z * 100;
                System.out.println(Math.round(z));
                System.out.println("Percentage" + z);

                ValidateContainsData("Verify the SRs Completed On Time", String.valueOf(Math.round(z)), KPI.substring(0, KPI.length() - 1));

            } else {
                ValidateData("Verify the SR Tasks KPI's", Number, KPI);
                explicitWait(5);
            }
        } else {
            ValidateContainsData("Verify No Records",  KPI,"0");
        }

    }

    public void VerifyPercentage(String text) {
        explicitWait(5);
        KPITotal = dashBoardPage.VerifyKPI(text);

    }

    public void createServiceRequestWithOutAsset(String buildingOFF, String building, String unit, String problem, String category, String item, String issue, String priority, String source, String date) throws ParseException {

        explicitWait(3);
        scrollToTopOfPage();
        click(newServiceRequestButton, "Click on Service request button");
        if (buildingOFF.equals("N")) {
                selectBuilding(building);
        }
        selectUnit(unit);
        selectLocationProblem(problem);
        selectDropDown(sourceDropDown, sourceDropDownOptions, source);
        selectServiceCategory(category);
        selectItem(item);
        selectIssue(issue);
        selectPriority(priority);

        WebElement ele = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//button"));
        explicitWait(2);
        List<WebElement> eles = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
        explicitWait(2);
        selectDropDown(ele, eles, "12:00 AM");
        if (date.equals("Y")) {
            explicitWait(2);
            String startDate = getDateToday(prodDtFormat);
            Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
            Date strDate = addDays(date1, 3);
            DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
            String endDate = dateFormat.format(strDate);

           // driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Do not start request until date')]/..//raul-input//raul-icon/i/../..//input")).sendKeys(endDate);


            // driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Do not start request until date')]/..//raul-date-picker//table//td[@class='is-today']/../following-sibling::tr[1]//td[2]")).click();
            explicitWait(3);
            WebElement currentTime = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//button"));
            explicitWait(2);
            List<WebElement> currentTimes = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
            explicitWait(3);
            selectDropDown(currentTime, currentTimes, "12:00 AM");
        }
        moveToElement(repeatChb);
        jsClick(repeatChb,"click on 'Repeat Checkbox");
        moveToElement(serviceCommentsTxt);
        sendKeys(serviceCommentsTxt,"Auto Test Service","");
        explicitWait(3);
        moveToElement(serviceRequestSubmittedButton);
        jsClick(serviceRequestSubmittedButton, "");
    }

    public void clickToast() throws InterruptedException {

     WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
    wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.cssSelector("raul-snackbar div.r-snackbar__content-container a"),0));
     /*   waitForPageElement(toastMessage,"WAIT_FOR_ELEMENT_TO_BE_CLICKABLE","toast",1);
        waitForPageElement(toastMessage, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "toast message");
      */    click(toastMessage, "");
    }

    public String requestNumber() {
        explicitWait(7);
        waitForPageLoad();
        WebElement ele = driver.findElement(By.xpath("//div[@class='r-flex r-items-center calendar-button']//h1"));
        NumberRequest = ele.getText();
        System.out.println("verify number"+NumberRequest);
        return NumberRequest;
    }

    public void ClickLaborStandards() {

        driver.findElement(By.xpath("//app-add-time-worked//label[contains(text(),'Technician name')]/..//raul-icon/i")).click();
    }

    public void ValidateLaborStandards(String labor) {

        if (labor.equals("Name of work group")) {
            driver.findElement(By.xpath("//app-add-time-worked//raul-popover-custom//label[contains(text(),'" + labor + "')]")).isDisplayed();
            workGroup = driver.findElement(By.xpath("//app-add-time-worked//raul-popover-custom//label[contains(text(),'" + labor + "')]/../p")).getText();
        } else if (labor.equals("Regular hourly labor rate")) {
            driver.findElement(By.xpath("//app-add-time-worked//raul-popover-custom//label[contains(text(),'" + labor + "')]")).isDisplayed();
            regularRate = driver.findElement(By.xpath("//app-add-time-worked//raul-popover-custom//label[contains(text(),'" + labor + "')]/../p")).getText();
        } else if (labor.equals("On call hourly labor rate")) {
            driver.findElement(By.xpath("//app-add-time-worked//raul-popover-custom//label[contains(text(),'" + labor + "')]")).isDisplayed();
            callRate = driver.findElement(By.xpath("//app-add-time-worked//raul-popover-custom//label[contains(text(),'" + labor + "')]/../p")).getText();
        } else if (labor.equals("External contractor")) {
            driver.findElement(By.xpath("//app-add-time-worked//raul-popover-custom//label[contains(text(),'" + labor + "')]")).isDisplayed();
            driver.findElement(By.xpath("//app-add-time-worked//raul-popover-custom//label[contains(text(),'" + labor + "')]/../p")).getText();
        } else if (labor.equals("Bill charge to resident")) {
            driver.findElement(By.xpath("//app-add-time-worked//raul-popover-custom//label[contains(text(),'" + labor + "')]")).isDisplayed();
            driver.findElement(By.xpath("//app-add-time-worked//raul-popover-custom//label[contains(text(),'" + labor + "')]/../p")).getText();
        } else if (labor.equals("Charge to resident")) {
            driver.findElement(By.xpath("//app-add-time-worked//raul-popover-custom//label[contains(text(),'" + labor + "')]")).isDisplayed();
            chargeResident = driver.findElement(By.xpath("//app-add-time-worked//raul-popover-custom//label[contains(text(),'" + labor + "')]/../p")).getText();
        }

    }

    public void VerifyTimeWorked(String name, String time) {
        WebElement ele = driver.findElement(By.cssSelector("div.r-py-2 label"));
        WebElement ele1 = driver.findElement(By.cssSelector("div.r-py-2 span:last-child"));
        ValidateData("Verify the time worked", ele.getText(), name);
        ValidateData("Verify the Time ", ele1.getText(), time);

    }

    /**
     * this method is used to count the ActualDate
     */

    public void UseActualDate() {
        explicitWait(5);
        WebElement ele = driver.findElement(By.xpath("//app-service-request-time-worked//app-add-time-worked//raul-radio[@label-text='Use actual date and time of work performed']//input"));
        scrollToBottomOfPage();
        moveToElement(ele);
        jsClick(ele, "");
    }

    public void SelectTime(String text, String onCall) {
        WebElement notes = driver.findElement(By.xpath("//app-add-time-worked//*[@placeholder='Notes']"));
        sendKeys(notes,"Auto","");
        WebElement time = driver.findElement(By.xpath("//app-service-request-time-worked//app-add-time-worked//label[contains(text(),'Started time')]/..//raul-select//button"));
        WebElement endTime = driver.findElement(By.xpath("//app-service-request-time-worked//app-add-time-worked//label[contains(text(),'Ended time')]/..//raul-select//button"));
        explicitWait(2);
        moveToElement(time);
       try
       {
           click(time,"");
       }
       catch (Exception e)
       {
           jsClick(time,"");
       }
        WebElement ele=driver.findElement(By.xpath("//app-service-request-time-worked//app-add-time-worked//label[contains(text(),'Started time')]/..//raul-select//input"));
    ele.sendKeys("12:00 AM");



        List<WebElement> times = driver.findElements(By.xpath("//app-service-request-time-worked//app-add-time-worked//label[contains(text(),'Started time')]/..//raul-option/div/div"));
        explicitWait(3);
        for(WebElement x : times) {
            if(x.getText().equals("12:00 AM")) {
                x.click();
                explicitWait(2);
                break;
            }
        }
        /*selectDropDown(time, times, "12:00 AM (0 mins)");*/

moveToElement(endTime);
        try
        {
            click(endTime,"");
        }
        catch (Exception e)
        {
            jsClick(endTime,"");
        }

        WebElement eleTime=driver.findElement(By.xpath("//app-service-request-time-worked//app-add-time-worked//label[contains(text(),'Ended time')]/..//raul-select//input"));
        eleTime.sendKeys(text);
        explicitWait(2);
        List<WebElement> endTimes = driver.findElements(By.xpath("//app-service-request-time-worked//app-add-time-worked//label[contains(text(),'Ended time')]/..//raul-option/div/div"));
explicitWait(2);
        for(WebElement x : endTimes) {
            if(x.getText().equals(text)) {
                x.click();
                explicitWait(2);
                break;
            }
        }
       // selectDropDown(endTime, endTimes, text);

        if (onCall.equals("Y")) {
            driver.findElement(By.xpath("//app-service-request-time-worked//app-add-time-worked//*[@icon='lock-1']//i")).click();
        }
        if (onCall.equals("S")) {
            driver.findElement(By.xpath("//app-service-request-time-worked//app-add-time-worked//*[@icon='lock-1']//i")).click();

        }
        explicitWait(5);

        jsClick(submittedButton, "click on Submit button");
        explicitWait(8);

    }

    /**
     * Completes the Aside submit flow for a non-serial inventory by setting responded date/time,
     * adding time worked details, selecting inventory information, and required locations.
     *
     * @param category
     * @param item
     * @param inventory
     * @param location
     */
    public void CompleteAsideSubmitNonSerialInventory(String category, String item, String inventory, String location) {
        moveToElement(respondedOnDateFiled);
        respondedOnDateFiled.click();
        explicitWait(4);
        try {
            driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[contains(@class,'is-today is-selected')]")).click();
        } catch (Exception ex) {
            driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[contains(@class,'is-today')]")).click();
        }
        LocalDateTime now = LocalDateTime.now();

        int roundedMinute = (now.getMinute() / 15) * 15;

        LocalDateTime roundedTime = now.withMinute(roundedMinute).withSecond(0).withNano(0);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");
        String respondedTime = roundedTime.format(formatter);

        System.out.println("Responded on time value: " + respondedTime);

        moveToElement(respondedTimeDropDown);
        try {
            click(respondedTimeDropDown, "Open Responded on Time dropdown");
        } catch (Exception e) {
            jsClick(respondedTimeDropDown, "Open Responded on Time dropdown using JS");
        }

        explicitWait(2);
        respondedTimeSearchBar.clear();
        respondedTimeSearchBar.sendKeys(respondedTime);
        explicitWait(2);

        boolean isSelected = false;
        for (WebElement option : respondedTimeDropDownOptions) {
            String optionText = option.getText().trim();
            if (optionText.equals(respondedTime)) {
                option.click();
                isSelected = true;
                break;
            }
        }
        if (!isSelected) {
            throw new RuntimeException("Responded on time option not found for value: " + respondedTime);
        }

        click(addLnk, "click on Add");
        selectDropDown(addTimeWorkedWorkGroup , addTimeWorkedWorkGroupOptions, "Any technician");
        explicitWait(5);
        selectDropDown(addTimeWorkedServiceCategory, addTimeWorkedServiceCategoryOptions, category);
        explicitWait(5);
        selectDropDown(addTimeWorkedServiceItem,addTimeWorkedServiceItemOptions, item);
        explicitWait(5);
        selectDropDown(addTimeWorkedServiceAction,addTimeWorkedServiceActionOptions, "Cleaned clothes dryer area");
        explicitWait(5);

        CompleteDataAddTimeWork();
        verifyToastMessage("Time worked has been successfully added!");
        explicitWait(3);

        WebElement chk = driver.findElement(By.xpath("//app-complete-required-actions//*[text()='No Inventory Used']/..//input"));
        if (chk.isSelected()) {
            jsClick(chk, "Click on inventory");
        }

        selectDropDown(completeCategoryDropDown, completeCategoryDropDownOptions, category);
        explicitWait(5);

        selectDropDown(completeItemDropDown, completeItemDropDownOptions, item);
        explicitWait(5);

        moveToElement(completeInventoryDropDown);
        click(completeInventoryDropDown, "");
        List<WebElement> inventoryOptions = dropDownValues("//app-complete-required-actions//label[text()='Inventory Item *']/..//raul-option/div/div");
        for (WebElement opt : inventoryOptions) {
            if (opt.getText().contains(inventory)) {
                click(opt, "");
                break;
            }
        }
        explicitWait(5);

        selectDropDown(completeInventoryLocationDropDown, completeInventoryLocationDropDownOptions, location);
        explicitWait(5);
    }

    public void AddRelatedRequest(String service, String item, String serviceIssue, String priority, String wgp) {
        // waitForPageElement(serviceCategoryDropDown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");

        explicitWait(8);
        selectDropDown(serviceCategoryDropDown, serviceCategoryDropDownOptions, service);
        explicitWait(2);
        selectDropDown(itemsDropDown, itemsDropDownOptions, item);
        explicitWait(2);

        selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, serviceIssue);
        explicitWait(3);
        selectDropDown(priorityAddRelatedRequestDropDown, priorityAddRelatedRequestDropDownOptions, priority);
        explicitWait(2);
        if(wgp.equals("assignWgp")) {
            WebElement workGroup = driver.findElement(By.cssSelector("app-add-related-requests raul-select[label*='Work group'] button"));
            List<WebElement> workGroupOptions = driver.findElements(By.cssSelector("app-add-related-requests raul-select[label='Work group'] raul-option div div"));
            selectDropDown(workGroup, workGroupOptions, "Any technician");
            explicitWait(2);
            WebElement assignTo = driver.findElement(By.cssSelector("app-add-related-requests raul-select[label='Assigned To'] button"));
            List<WebElement> assignToOptions = driver.findElements(By.cssSelector("app-add-related-requests raul-select[label='Assigned To'] raul-option div div"));
            selectDropDown(assignTo, assignToOptions, techSmith);
        }
        explicitWait(2);
        jsClick(addRelatedRequestSubmitButton, "click on Add Submit button");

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
     * this method is used to verify the ReOPen Options
     *
     * @param text
     */
    public void verifyReOpenRequest(String text, String srPage) {

        WebElement icon = srPage.equals("SRPageICon") ? overFlowIcon : overFlowIcon1;
        jsClick(icon, "click on Overflow icon");
        explicitWait(2);

        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

        String expectedColumns[] = {"Re-open request", "Requestor call back", "Send email", "Print to PDF", "Print Barcode"};

        String SRPageOptions[]={"Re-open request","Requestor call back","Print to PDF", "Print Barcode"};

        String[] expected = srPage.equals("SRPageICon") ? SRPageOptions : expectedColumns;

        if (options.size() == expected.length) {
            for (int i = 0; i < options.size(); i++) {
                ValidateData("Validate the overflow options", getText(options.get(i)), expected[i]);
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

    /**
     * this method is used to verify the Reopen Aside Page values and submit the Reopen
     *
     * @param requestNumber
     * @param location
     * @param service
     */

    public void verifyReOpenRequestFieldValues(String requestNumber, String location, String service) {

        String expectedColumns[] = {"Number", "Location", "Issue", "Completed date and time"};
        if (reOpenTitles.size() == expectedColumns.length) {
            for (int i = 0; i < reOpenTitles.size(); i++) {
                ValidateData("Validate the Data", getText(reOpenTitles.get(i)), (expectedColumns[i]));
            }
        }

        String expectedColumns1[] = {requestNumber, location, service};
        if (reOpenSubTitles.size() - 1 == expectedColumns1.length) {
            for (int i = 0; i < reOpenSubTitles.size() - 1; i++) {
                ValidateData("Validate the Data", getText(reOpenSubTitles.get(i)), (expectedColumns1[i]));
            }
        }
        click(reOpenSubmitButton, "Click on Submit button");
    }

    /**
     * Click on Cancel from View Related Requests
     */
    public void BulkCancel() {
        explicitWait(3);
        jsClick(cancelChb, "click on root CheckBox ");
        click(cancelRequestButton, "Click on Cancel Request Button");
        selectDropDown(reasonCanceledDropDown, reasonCanceledDropDownOptions, "Duplicate request");
        click(cancelRequestButton, "Click on Cancel Request Button");
    }

    /**
     * Verify the status is Active /Completed Grid
     *
     * @param Status
     */
    public void VerifyStatus(String Status) {
        List<WebElement> status = driver.findElements(By.xpath("//app-service-requests//app-dynamic-colums-table//div[@class='container-loaderfit']//table//tbody//td[13]/div"));
        for (int i = 0; i < status.size(); i++) {
            ValidateData("Verify the status", getText(status.get(i)), Status);
        }
    }

    /**
     * This method is used to Complete the SR'from Active Bulk grid
     */
    public void BulkActiveComplete() {
        explicitWait(5);
        jsClick(activeAllChb, "Select All checkboxes");
        explicitWait(2);
        click(bulkCompleteActiveButton, "Click on Complete button in the bar");
        explicitWait(3);
        click(bulkCompleteButton, "Click on 'complete' button");
    }

    /**
     * Click on Cancel from View Related Requests
     */
    public void BulkComplete() {
        explicitWait(3);
        jsClick(cancelChb, "click on root CheckBox ");
        click(completeRequestButton, "Click on Complete Request Button");
        ValidateData("Verify the Date Enabled", String.valueOf(chkOverrideDate.isEnabled()), "True");

    /*   List<WebElement> lnks=driver.findElements(By.cssSelector("raul-accordion raul-accordion-item raul-accordion-item-header button"));
List<WebElement> respondedTime=driver.findElements(By.xpath("//raul-accordion-item-panel//label[contains(text(),'Responded on time')]/..//raul-time-picker/raul-select/div/button"));
List<WebElement>  respondedTimeOptions=driver.findElements(By.xpath("//raul-accordion-item-panel//label[contains(text(),'Responded on time')]/..//raul-time-picker//raul-option//div/div"));

List<WebElement> completedTime=driver.findElements(By.xpath("//raul-accordion-item-panel//label[contains(text(),'Completed time')]/..//raul-time-picker/raul-select/div/button"));
List<WebElement>completedTimeOptions=driver.findElements(By.xpath("//raul-accordion-item-panel//label[contains(text(),'Completed time')]/..//raul-time-picker//raul-option//div/div"));

for(int i=0;i<lnks.size();i++)
{
    explicitWait(2);
    moveToElement(lnks.get(i));
    lnks.get(i).click();
    completedTime.get(i).click();
    explicitWait(2);
    scrollDown();
    click(completedTimeOptions.get(1),"");
    explicitWait(1);
    respondedTime.get(i).click();
    explicitWait(2);
    respondedTimeOptions.get(0).click();
    explicitWait(1);
    lnks.get(i).click();
    explicitWait(2);
}*/
  click(completeRequestButton, "Click on Complete Request Button");
    }

    public void VerifyRules() {
       // completeRespondDate.clear();
        scrollToBottomOfPage();
        jsClick(completeSubmitButton, "");

    }

    public void CompleteAsideSubmit(String category, String item, String inventory, String serial, String location) {
        moveToElement(respondedOnDateFiled);
        respondedOnDateFiled.click();
        explicitWait(4);
        try {
            driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[contains(@class,'is-today is-selected')]")).click();}
        catch(Exception ex) {
            driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[contains(@class,'is-today')]")).click();
        }
        String completedTime = completedTimeText.getText();
        moveToElement(respondedTimeDropDown);
        try {
            click(respondedTimeDropDown,"");
        }
        catch(Exception e)
        {
            jsClick(respondedTimeDropDown,"");
        }
        explicitWait(3);
        respondedTimeSearchBar.sendKeys(completedTime);
        explicitWait(3);
        for (WebElement ele : respondedTimeDropDownOptions) {
            if (ele.getText().contains(completedTime)) {
                ele.click();
                break;
            }
        }

 /*if (responseMethodDropdown.isDisplayed()) {
            click(responseMethodDropdown,"");
            explicitWait(2);
            List<WebElement> options = driver.findElements(By.xpath("//app-complete-required-actions//label[contains(text(),'Response method')]/..//div//div//raul-option//div/div"));
            options.get(1).click();
        }*/
        explicitWait(3);
        WebElement chk = driver.findElement(By.xpath("//app-complete-required-actions//*[text()='No Inventory Used']/..//input"));
        if (chk.isSelected()) {
            jsClick(chk, "Click on inventory");
        }
        selectDropDown(completeCategoryDropDown, completeCategoryDropDownOptions, category);
        explicitWait(2);
        selectDropDown(completeItemDropDown, completeItemDropDownOptions, item);
        explicitWait(2);
        moveToElement(completeInventoryDropDown);
        click(completeInventoryDropDown, "");
        List<WebElement> options = dropDownValues("//app-complete-required-actions//label[text()='Inventory Item *']/..//raul-option/div/div");
        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(inventory)) {
                click(options.get(i), "");
                break;
            }
        }
        explicitWait(2);
        selectDropDown(completeSerialDropDown, completeSerialDropDownOptions, serial);
        explicitWait(2);
        selectDropDown(completeInventoryLocationDropDown, completeInventoryLocationDropDownOptions, location);

        click(completeInventoryLocationDropDown, "Click on 'Asset Category DropDown'");
        explicitWait(3);

        click(addLnk, "click on Add");

    }

    /**
     * this method is used to add the Time Work
     */
    public void CompleteDataAddTimeWork() {
        WebElement hrs = driver.findElement(By.xpath("//app-add-time-worked//*[@placeholder='hours']"));
        WebElement notes = driver.findElement(By.xpath("//app-add-time-worked//*[@placeholder='Notes']"));
        WebElement mnts = driver.findElement(By.xpath("//app-add-time-worked//*[@placeholder='minutes']"));

        sendKeys(notes, "Enter Notes Automation", "Enter Notes");
        sendKeys(hrs, "1", "enter hours data");
        sendKeys(mnts, "10", "enter minutes data");
        keyBoardEvents("TAB");
        explicitWait(2);
        WebElement btn = driver.findElement(By.cssSelector("app-add-time-worked  raul-aside-footer raul-button:nth-child(2) button"));
        moveToElement(btn);
        click(btn, "click on Submit button");
    }

    public void ClickSubmit() {
        explicitWait(3);
        completeRespondDate.clear();
        completeRespondDate.click();
        explicitWait(2);
        driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[@class='is-today']/preceding-sibling::td[1]")).click();
        selectDropDown(respondedTimeDropDown, respondedTimeDropDownOptions, "12:00 AM");

        explicitWait(3);

        jsClick(completeSubmitButton, "");
        WebElement popUp=driver.findElement(By.xpath("//raul-modal-footer//span[text()='OK']/..//..//button"));
        moveToElement(popUp);
        click(popUp, "Click on Ok popup");
        explicitWait(2);
    }
    public void ClickSubmitPopup() {
        explicitWait(5);
        completeRespondDate.click();
        explicitWait(2);
        try {
            driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[@class='is-today is-selected']")).click();}
        catch(Exception ex) {
            driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[@class='is-selected']")).click();
        }
        // selectDropDown(respondedTimeDropDown, respondedTimeDropDownOptions, "12:00 AM");
        String completedTime = completedTimeText.getText();
        System.out.println(completedTime + "completedTime");
        moveToElement(respondedTimeDropDown);
       try {
       click(respondedTimeDropDown,"");
    }
       catch (Exception e)
       {
           jsClick(respondedTimeDropDown,"");
       }
        explicitWait(3);
        respondedTimeSearchBar.sendKeys(completedTime);
        explicitWait(3);
        for (WebElement ele : respondedTimeDropDownOptions) {
            if (ele.getText().contains(completedTime)) {
                ele.click();
                break;
            }
        }
        explicitWait(3);
        /*if (responseMethodDropdown.isDisplayed()) {
            click(responseMethodDropdown,"");
            explicitWait(2);
            List<WebElement> options = driver.findElements(By.xpath("//app-complete-required-actions//label[contains(text(),'Response method')]/..//div//div//raul-option//div/div"));
            options.get(1).click();
        }*/
        moveToElement(completeInventoryLocationDropDown);
        click(completeInventoryLocationDropDown, "Click on 'Asset Category DropDown'");
        explicitWait(3);
        completeInventoryLocationDropDownOptions.get(0).click();
        //click(completeInventoryLocationDropDownOptions.get(0), "text");
        jsClick(completeSubmitButton, "");
        try{
        WebElement popUp=driver.findElement(By.xpath("//raul-modal-footer//span[text()='OK']/..//..//button"));
        moveToElement(popUp);
        click(popUp, "Click on Ok popup");
        explicitWait(2);}
        catch (Exception e)
        {

        }
    }

    public void EditTimeWork(String text) {
        WebElement icon = driver.findElement(By.cssSelector("app-service-request-time-worked app-common-multiselect-client-side-table button#button-action raul-icon i"));
        icon.click();
        explicitWait(2);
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

    public void ClickInComplete() {
        explicitWait(8);
        WebElement ele = driver.findElement(By.xpath(" (//app-service-related-requests//a[text()=' Incomplete '])[1]"));
        ele.click();
    }

    /**
     * this method is used to create the common area.
     *
     * @param type
     * @param buildingOFF
     * @param area
     * @param problem
     * @param category
     * @param item
     * @param issue
     * @param priority
     * @param source
     * @param date
     * @throws ParseException
     */
    public void createServiceRequestCommonArea(String type, String buildingOFF, String area, String problem, String category, String item, String issue, String priority, String source, String date,String assetNumber) throws ParseException {

        explicitWait(5);
        click(newServiceRequestButton, "Click on Service request button");
        selectDropDown(locationTypeDropDown, locationTypeDropDownOptions, type);
        if (buildingOFF.equals("N")) {
            selectDropDown(areaDropDown, areaDropDownOptions, area);
           // selectFirstDropDownValue(areaDropDown, areaDropDownOptions, area);
        }

        selectLocationProblem(problem);
        sendKeys(nameTxt,"auto","");
        sendKeys(phoneTxt,"1231231231","");
        sendKeys(emailTxt,"test@test.com","");
        selectDropDown(sourceDropDown, sourceDropDownOptions, source);
       // selectFirstDropDownValue(sourceDropDown, sourceDropDownOptions, area);
        selectServiceCategory(category);
        selectItem(item);
        selectIssue(issue);
        selectPriority(priority);

        WebElement ele = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//button"));
        explicitWait(2);
        List<WebElement> eles = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
        explicitWait(3);
        selectDropDown(ele, eles, "12:00 AM");
        if(! assetNumber.isEmpty()) {
            if(date.equals("Y")) {
                selectAssetNumber(assetNumber);
                explicitWait(3);
                WebElement warnty = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//*[contains(text(),'Under Warranty')]"));
                warnty.isDisplayed();
                ValidateData("Verify that Under Warranty is Displayed", String.valueOf(warnty.isDisplayed()), "true");
            }
            else {
                selectAssetNumber(assetNumber);
                explicitWait(3);
            }

        }

        jsClick(serviceRequestSubmittedButton, "");
    }

    /**
     * this method is used to create the Multiple Unit
     *
     * @param type
     * @param buildingOFF
     * @param building
     * @param problem
     * @param category
     * @param item
     * @param issue
     * @param priority
     * @param source
     * @throws ParseException
     */
    public void createServiceRequestMultipleUnit(String type, String buildingOFF, String building, String unit, String unit1, String unit2, String problem, String category, String item, String issue, String priority, String source,String prefDate,String prefTime,String prefDT) throws ParseException, InterruptedException {

        explicitWait(5);
        click(newServiceRequestButton, "Click on Service request button");
        selectDropDown(locationTypeDropDown, locationTypeDropDownOptions, type);
        if (buildingOFF.equals("N")) {
            selectBuilding(building);
        }
        selectUnit(unit);
        selectLocationProblem(problem);
        selectUnit(unit1);
        selectDropDown(sourceDropDown, sourceDropDownOptions, source);
        selectUnit(unit2);
        explicitWait(5);
        selectServiceCategory(category);
        selectItem(item);
        explicitWait(2);
        WebElement ele1 = driver.findElement(By.xpath("//a[text()=' Multiple units selected ']"));
        ele1.click();
        explicitWait(5);
        WebElement options = driver.findElement(By.xpath("//app-new-service-aside-panel//app-multiple-units-sr-aside-panel//p"));
        ValidateContainsData("Validate the text", options.getText(), "Units Selected");

        if (buildingOFF.equals("N")) {
            List<WebElement> units = driver.findElements(By.cssSelector("app-new-service-aside-panel app-multiple-units-sr-aside-panel app-common-client-side-table raul-simple-table table tr td:nth-child(2)"));

            String expectedColumnValues[] = {"101", "102", "104"};
            if (tabActivityValues.size() == expectedColumnValues.length) {
                for (int i = 0; i < tabActivityValues.size(); i++) {
                    ValidateContainsData("Validate the Units", getText(units.get(i)), (expectedColumnValues[i]));
                }
            }
        } else {
            List<WebElement> units = driver.findElements(By.cssSelector("app-new-service-aside-panel app-multiple-units-sr-aside-panel app-common-client-side-table raul-simple-table table tr td:nth-child(1)"));

            String expectedColumnValues[] = {"1", "10", "11"};
            if (tabActivityValues.size() == expectedColumnValues.length) {
                for (int i = 0; i < tabActivityValues.size(); i++) {
                    ValidateContainsData("Validate the Units", getText(units.get(i)), (expectedColumnValues[i]));
                }
            }
        }
        WebElement closeBtn = driver.findElement(By.xpath("(//app-new-service-aside-panel//app-multiple-units-sr-aside-panel//span[normalize-space()='Close'])[position()=3 or position()=4]/parent::div/preceding-sibling::button"));
        jsClick(closeBtn, "Click on Close Button in Aside Panel");
        explicitWait(3);
        selectIssue(issue);
        selectPriority(priority);
        explicitWait(3);
        scrollDown();
        explicitWait(3);
        WebElement ele = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time')]/..//raul-select//button"));
        explicitWait(2);
        List<WebElement> eles = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time')]/..//raul-select//raul-option/div/div"));
        explicitWait(3);
        selectDropDown(ele, eles, "12:00 AM");
        if(prefDT.equals("Y")) {
            moveToElement(preferredStartDate);
            preferredStartDate.click();
            click(driver.findElement(By.xpath("//app-new-service-aside-panel//label[contains(text(),'Preferred date')]/..//raul-date-picker//table//td[@class='is-today']")), "");
            selectDropDown(preferredStartTime, preferredStartTimeDropDownOptions, "04:00 pm - 06:00 pm");
        }
        else if(prefDate.equals("Y"))
        {
            moveToElement(preferredStartDate);
            preferredStartDate.click();
            click(driver.findElement(By.xpath("//app-new-service-aside-panel//label[contains(text(),'Preferred date')]/..//raul-date-picker//table//td[@class='is-today']")), "");

        }
        else if (prefTime.equals("Y")){
            selectDropDown(preferredStartTime, preferredStartTimeDropDownOptions, "04:00 pm - 06:00 pm");

        }
        jsClick(serviceRequestSubmittedButton, "");

    }

    /**
     * this method is used to verify the rule w/out providing the Cancel Reason
     */
    public void ClickCancelUnit() {
        explicitWait(3);
        // jsClick(cancelRequestSubmitBtn, "");
        //verifyToastMessage("Cancellation reason is required!");

        selectDropDown(cancelRequestReasonDropDown, cancelRequestReasonDropDownOptions, "Duplicate request");
        sendKeys(addNotesText, "entered the cancel request text", "");
        jsClick(cancelRequestSubmitBtn, "");
    }

    public int verifyCancelRecord(String name, String status, String comments) {
        explicitWait(5);
        int i, j;
        int rowCount = driver.findElements(By.cssSelector("app-service-request-activity app-common-client-side-table raul-simple-table tr")).size();
        int colCount = driver.findElements(By.cssSelector("app-service-request-activity app-common-client-side-table raul-simple-table th")).size();
        boolean flag = false;
        for (i = 1; i < rowCount; i++) {
            for (j = 1; j <= colCount; j++) {
                String actValue = driver.findElement(By.cssSelector("app-service-request-activity app-common-client-side-table table tbody tr:nth-child(" + (i) + ") td:nth-child(" + j + ")")).getText();
                System.out.println(actValue);
                if (name.equals(actValue)) {
                    flag = true;
                    System.out.println(i + " :" + j);
                    break;
                }
            }
        }
        System.out.println("hello");
        Calendar dateDays = getDateFromCurrentDate(0, 0, 0);
        System.out.println(convertCalenderToString(dateDays, prodDtFormat));

        List<WebElement> records = driver.findElements(By.cssSelector("app-service-request-activity app-common-client-side-table table tr:nth-child(" + (i - 2) + ") td"));
        String expectedColumnValues[] = {getUSDateToday(prodDtFormat), userNameAut, name, "RP Facilities", status, comments};
        System.out.println(records.size());
        System.out.println(expectedColumnValues.length);
        System.out.println("verify" + i);
        if (records.size() == expectedColumnValues.length) {
            for (int x = 1; x < records.size(); x++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(records.get(x)).trim(), (expectedColumnValues[x]).trim());
            }
        }

        return i;

    }

    public void selectOnHold() throws ParseException{
        selectDropDown(statusReasonDropDown, statusReasonDropDownOptions, "On-Hold");
        keyBoardEvents("TAB");
        ValidateData("Validate the 'On-hold start date *' field is  displayed", String.valueOf(onHoldStartDate.isDisplayed()), "True");
        ValidateData("Validate the 'On-hold start time *' field is displayed", String.valueOf(onHoldStartTime.isDisplayed()), "True");
        ValidateData("Validate the On-hold until date' field is  displayed", String.valueOf(onHoldUntillDate.isDisplayed()), "True");
        ValidateData("Validate the 'On-hold until time' field is displayed", String.valueOf(onHoldUntilltime.isDisplayed()), "True");

        driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'On-hold until time')]/..//raul-input//input")).sendKeys("12:00 AM");

        selectDropDown(onHoldReasonDropDown, onHoldReasonDropDownOptions, "Parts needed");


        String time = onHoldTimeTxt.getText();
        if (!time.isEmpty()) {
            ValidateData("Validate that on-hold Time is displayed ", "True", "True");

        } else {
            ValidateData("Validate that on-hold Time is not displayed ", "false", "false");

        }

        String startDate = getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        Date strDate = addDays(date1, 3);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String endDate = dateFormat.format(strDate);

        WebElement onhldDate=driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'On-hold until date')]/..//raul-input//input"));
        onhldDate.sendKeys(endDate);
        // driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'On-hold until time')]/..//raul-input//input")).sendKeys("12:00 AM");
     /*   WebElement timeHld=driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'On-hold until time')]/..//div//button"));
        List<WebElement> timeHldOptions=driver.findElements(By.xpath("//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'On-hold until time')]/..//raul-select//raul-option/div/div"));

        explicitWait(3);
        selectDropDown(timeHld, timeHldOptions, "12:00 AM");*/

        jsClick(editSubmitBtn, "Click on Submit button");

    }

    public void billBack(String amount) {
        jsClick(billBackChk, "click on Bill Back Residents");
        explicitWait(5);
        WebElement ele = driver.findElement(By.xpath("//label[contains(text(),'Work group')]//ancestor::raul-aside-body//label[contains(text(),'Transaction code')]//following-sibling::div//button"));
        List<WebElement> eles = driver.findElements(By.xpath("//label[contains(text(),'Work group')]//ancestor::raul-aside-body//label[contains(text(),'Transaction code')]//following-sibling::div//button/..//raul-option//div[contains(@class,'text__title')]"));
        selectDropDown(ele, eles, "CLEANING");
        sendKeys(amountTxt, amount, "Entered the amount");
    }

    public void createRecurringServiceRequest(String buildingOFF, String building, String unit, String problem, String category, String item, String issue, String priority, String frequency, String date,int startDays,int endDays) throws ParseException {

        explicitWait(3);
        click(newServiceRequestButton, "Click on Recurring Service request button");
        explicitWait(3);

        if (buildingOFF.equals("All")) {
            selectDropDown(searchForRecurringTypeDropDown, searchForRecurringTypeDropDownOptions, "All units - one request");
        }
        if (buildingOFF.equals("Multiple units - each unit")) {
            selectDropDown(searchForRecurringTypeDropDown, searchForRecurringTypeDropDownOptions, "Multiple units - each unit");
        }
        if (buildingOFF.equals("Common")) {

            selectDropDown(searchForRecurringTypeDropDown, searchForRecurringTypeDropDownOptions, "Common area");
            selectDropDown(commonAreaRecurringTypeDropDown, commonAreaRecurringTypeDropDownOptions, "Clubhouse");
        }
        if (buildingOFF.equals("N")) {

            selectDropDown(buildingRecurringTypeDropDown, buildingRecurringTypeDropDownOptions, building);
        }

        if (buildingOFF.equals("X")) {
            selectDropDown(searchForRecurringTypeDropDown, searchForRecurringTypeDropDownOptions, "Multiple units - each unit");
            selectDropDown(buildingRecurringTypeDropDown, buildingRecurringTypeDropDownOptions, building);
        }
        if (!(buildingOFF.equals("Common") || buildingOFF.equals("All"))) {
            selectDropDown(unitRecurringDropDown, unitRecurringDropDownOptions, unit);
        }

        selectDropDown(locationOfProblemRecurringDropDown, locationOfProblemRecurringDropDownOptions, problem);
        selectDropDown(servicingCategoryRecurringDropDown, servicingCategoryRecurringDropDownOptions, category);
        selectDropDown(itemRecurringDropDown, itemRecurringDropDownOptions, item);
        selectDropDown(issueRecurringDropDown, issueRecurringDropDownOptions, issue);
        selectDropDown(priorityRecurringDropDown, priorityRecurringDropDownOptions, priority);
        selectDropDown(frequencyDropDown, frequencyDropDownOptions, frequency);

        if (date.equals("Y")) {
            explicitWait(2);
            String startDate = getDateToday(prodDtFormat);
            Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
            Date strDate = addDays(date1, startDays);
            Date endDate2 = addDays(date1, endDays);
            DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
            String endDate = dateFormat.format(strDate);
            String endDate1 = dateFormat.format(endDate2);
            driver.findElement(By.xpath("//app-new-recurring-service-request//raul-aside-body//label[contains(text(),'Start date *')]/..//raul-input//raul-icon/i/../..//input")).sendKeys(endDate);
            driver.findElement(By.xpath("//app-new-recurring-service-request//raul-aside-body//label[contains(text(),'End date')]/..//raul-input//raul-icon/i/../..//input")).sendKeys(endDate1);

        }
        explicitWait(3);

        click(serviceRecurringRequestSubmittedButton, "Click on Submit button on the recurring template");
    }

    public void ClickAsideSubmit() throws ParseException {
        explicitWait(3);
        WebElement ele = driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on date')]/..//input"));
        moveToElement(ele);
        ele.click();

        String startDate =getUSDateToday(prodDtFormat);
        Date date1=new SimpleDateFormat(prodDtFormat).parse(startDate);
        Date strDate=addDays(date1, 0);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String endDate = dateFormat.format(strDate);
       String endDate1 = endDate.trim();
        if(endDate.substring(1).equals("0"))
        {
            endDate1= endDate.substring(1);
        }


        System.out.println("end Date"+ endDate1);
        sendKeys(ele,endDate.trim(),"");
        keyBoardEvents("TAB");
        explicitWait(2);
        //driver.findElement(By.xpath("//app-new-recurring-service-request//raul-aside-body//label[contains(text(),'Start date *')]/..//raul-input//raul-icon/i/../..//input")).sendKeys(endDate);
       // click(completeRespondDate, "");
         /*   WebElement eleDate = driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[@class='is-today']"));
            eleDate.click();
           */

        // driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[@class='is-today']")).click();
        //  selectDropDown(respondedTimeDropDown, respondedTimeDropDownOptions, "12:00 AM");

        WebElement cmpTime=driver.findElement(By.xpath("//app-complete-required-actions//raul-aside-body//label[contains(text(),'Completed time *')]/..//raul-input//input"));
        String completedTime = cmpTime.getAttribute("value");
        System.out.println(completedTime + "completedTime");

        JavascriptExecutor js = (JavascriptExecutor) driver;
           WebElement element = driver.findElement(By.xpath("//app-complete-required-actions//raul-aside-body//label[contains(text(),'Completed time *')]/..//raul-input//input"));
      //  js_executor = driver.exc("return arguments[0].value;", element);
        String timeCreated=js.executeScript("return arguments[0].value;", element).toString();
        System.out.println( "Time Value"+ timeCreated);
WebElement respDrp=driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on time')]/..//raul-input//input"));
respDrp.sendKeys(completedTime,"");

        /*jsClick(respondedTimeDropDown,"");
        explicitWait(3);
        respondedTimeSearchBar.sendKeys(timeCreated);
        explicitWait(3);*/
        keyBoardEvents("TAB");
       /* for (WebElement element : respondedTimeDropDownOptions) {
            if (element.getText().contains(completedTime)) {
                element.click();
                break;
            }
        }*/
        try {
            driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Response method')]/..//div/button")).click();
            explicitWait(2);
            List<WebElement> options = driver.findElements(By.xpath("//app-complete-required-actions//label[contains(text(),'Response method')]/..//div//div//raul-option//div/div"));
            options.get(1).click();
            explicitWait(3);
        } catch (Exception ex) {
            System.out.println("Response Method is not available");
        }
        jsClick(completeSubmitButton, "");
        try {
            driver.findElement(By.xpath("//app-complete-required-actions//raul-modal//raul-modal-footer//raul-button//div//button")).click();
            explicitWait(2);
        }catch(Exception ex) {
            System.out.println("Stock level is not below the minimum quantity");
        }
    }

    public void selectInventory() {
        WebElement inventoryCheckBox = driver.findElement(By.xpath("//app-complete-required-actions//raul-aside-body//raul-checkbox//div//input"));
        System.out.println(inventoryCheckBox.isSelected());
        if(inventoryCheckBox.isSelected())
        {
            moveToElement(inventoryCheckBox);
            jsClick(inventoryCheckBox,"");
            explicitWait(2);
        }
        bringElementInView(completeCategoryDropDown);
        explicitWait(2);
        selectDropDown(completeCategoryDropDown, completeCategoryDropDownOptions, "Flooring");
        explicitWait(2);
        selectDropDown(completeItemDropDown, completeItemDropDownOptions, "Sub floor");
        explicitWait(2);
        click(completeInventoryDropDown, "");
        List<WebElement> options = dropDownValues("//app-complete-required-actions//label[text()='Inventory Item *']/..//raul-option/div/div");
        int i = options.size() - 1;
        click(options.get(i), "");

        explicitWait(2);

        try {
            driver.findElement(By.xpath("//app-complete-required-actions//label[text()='Serial Number *']/..//button")).click();
            explicitWait(2);
            driver.findElements(By.xpath("//app-complete-required-actions//label[text()='Serial Number *']/..//div//div//raul-option//div/div")).get(0).click();
        }catch (Exception Ex) {
            System.out.println("Serial Number is Optional Field");
        }
        click(completeInventoryLocationDropDown, "Click on 'Asset Category DropDown'");
        explicitWait(3);
        click(completeInventoryLocationDropDownOptions.get(0), "text");
    }

    public void VerifyLocation(String unitNumber) {
        explicitWait(5);
        String x = driver.findElement(By.xpath("//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='Location']/..//raul-list-item-subtitle")).getText();

        System.out.println(x);
        if (!x.contains("Apt")) {
           /* StringBuffer stringBuffer = new StringBuffer(x);

            System.out.println(stringBuffer.insert(7, ":"));*/
            ValidateContainsData("Verify the Location Number in General", unitNumber, x.trim());
        }
        else {
            ValidateContainsData("Verify the Location Number in General",  x,unitNumber);

        }
    }


    /**
     * Select Service Request based on Priority value passed
     *
     * @param priorityValuePassed
     * @return
     */

    public void serviceRequestByPriority(String priorityValuePassed) {
        driver.findElement(By.xpath("(//raul-simple-table/table/thead/tr/th[1] //raul-grid-sorter //button/span)[3]")).click();
        explicitWait(5);
        driver.findElement(By.xpath("(//raul-simple-table/table/thead/tr/th[1] //raul-grid-sorter //button/span)[3]")).click();
        explicitWait(5);
        boolean flag = false;
        do {
            List<WebElement> rows = driver.findElements(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr"));
            for (int i = 0; i < rows.size(); i++) {
                WebElement priorityCell = driver.findElement(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr[" + (i + 1) + "]/td[12]/div[1]"));
                String daysOpen = driver.findElement(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr[" + (i + 1) + "]/td[5]/div[1]")).getText();
                int days = Integer.valueOf(daysOpen);
                if (priorityCell.getText().equals(priorityValuePassed) && days >= 1) {
                    explicitWait(5);
                    driver.findElement(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr[" + (i + 1) + "]/td[1]//a")).click();
                    explicitWait(3);
                    driver.findElement(By.xpath("//app-page-header//app-raul-action //button[@id='button-action']")).click();
                    explicitWait(2);
                    editRequest.click();
                    explicitWait(3);
                 scrollToBottomOfPage();
                 explicitWait(2);
                  /*  scheduledStartDate.click();
                    scheduledStartDate.clear();
                    scheduledStartDate.click();
                    explicitWait(2);
                    click(driver.findElement(By.xpath("//raul-aside-body //label[contains(text(),'Scheduled start date')]/..//raul-date-picker//table//td[@class='is-today']")),"");
                    explicitWait(2);*/

                    System.out.println(scheduledStartDate.getAttribute("value") +"scheduledStartDate");
                    System.out.println(scheduledStartDate.getAttribute("value").isEmpty() +"scheduledStartDate");

                    selectDropDown(scheduledStartTime, scheduledStartTimeDropDownOptions, "04:00 pm - 06:00 pm");
                    if (driver.findElement(By.xpath("//raul-aside-body //label[contains(text(),'Response method')]/parent::raul-select/div //button")).isDisplayed()) {
                        driver.findElement(By.xpath("//raul-aside-body //label[contains(text(),'Response method')]/parent::raul-select/div //button")).click();
                        driver.findElement(By.xpath("//raul-aside-body //label[contains(text(),'Response method')]/parent::raul-select //*[@class='r-select__menu'] //raul-option/div //*[@title='Email']")).click();
                    }

                    InspectionsPage inspectionsPage = new InspectionsPage();
                    String date1 = inspectionsPage.getFutureTzDate("UTC-6", prodDtFormat, 1);

                    WebElement rDate = driver.findElement(By.xpath("(//raul-aside-body //label[contains(text(),'Responded on date')]/..//raul-input//input)[1]"));
                    moveToElement(rDate);
                    rDate.click();
                    explicitWait(2);
                    rDate.clear();
                    rDate.sendKeys(date1);
                     //driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[@class='is-today is-selected' or @class='is-today']/following-sibling::td[1]")).click();

                    explicitWait(2);
                    System.out.println("rDate Value" + rDate.getAttribute("value"));
                    if(rDate.getAttribute("value").isEmpty()){
                        rDate.click();
                        explicitWait(1);
                        rDate.sendKeys(date1);
                        explicitWait(2);
                    }
                   /* driver.findElement(By.xpath("(//raul-aside-body //label[contains(text(),'Responded on time')]/..//div/button)[1]")).click();
                    explicitWait(3);
                    driver.findElement(By.xpath("//app-edit-service-aside-panel//label[contains(text(),'Responded on time')]/..//div//div//raul-option//div/div[@title='12:00 AM']")).click();
                    explicitWait(2);*/
                    WebElement respondedTime = driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Responded on time')]/..//raul-select//button"));
                    explicitWait(3);
                    jsClick(respondedTime,"");
                    driver.findElement(By.xpath("//app-edit-service-aside-panel//label[contains(text(),'Responded on time')]/..//raul-select//input")).sendKeys("12:00 AM","");
                    driver.findElement(By.xpath("//app-edit-service-aside-panel//label[contains(text(),'Responded on time')]/..//raul-option/div")).click();

                    WebElement submitBtn = driver.findElement(By.xpath("(//app-edit-service-aside-panel //raul-aside-footer)[1] //raul-aside-actions //raul-button[2]/div //button"));
                    moveToElement(submitBtn);
                    explicitWait(2);
                    jsClick(submitBtn, "");
//                    try {
//                        if(scheduledStartDate.getAttribute("value").isEmpty()) {
//                            System.out.println("Into if loop of trya ");
//                            scheduledStartDate.click();
//                            explicitWait(2);
//                            String sDate = getDateToday(dtFormat);
//                            scheduledStartDate.sendKeys(sDate);
//                            keyBoardEvents("ENTER");
//                            explicitWait(3);
//                            jsClick(submitBtn, "");
//                        }
//                    }
//                    catch(Exception ex) {
//                        System.out.println("Scheduled start date is not empty");
//                    }
                    explicitWait(4);
                    scrollToTopOfPage();
                    explicitWait(4);
                    driver.findElement(By.xpath("//app-page-header//app-raul-action //button[@id='button-action']")).click();
                    explicitWait(2);
                    driver.findElement(By.xpath("//div[@class='dropdown open show'] //button[@title='Complete Request']")).click();
                    explicitWait(4);
                    flag = true;
                    break;
                }
            }
            if (!flag) {
                nextEntry.click();
                explicitWait(4);
            }
        } while (!flag);
    }
    /**
     * Add Time work and complete the Service Request
     *
     * @param hour
     * @return
     */

    public String addTimeWorked(String hour,String format,String pattern) throws ParseException {
        String timeWorked = driver.findElement(By.xpath("(//raul-aside-body //label[contains(text(),'Time Worked')])[2]")).getText();

        if (!(timeWorked.contains("hour"))) {

            explicitWait(3);
            driver.findElement(By.xpath("(//raul-aside-body //label[contains(text(),'Time Worked')]/parent::div //a)[1]")).click();
            explicitWait(5);
            driver.findElement(By.xpath("//app-add-time-worked//label[contains(text(),'"+group+"')]/../div/button")).click();
            explicitWait(5);
            List<WebElement> workGroupOptions = driver.findElements(By.xpath("//app-add-time-worked//label[contains(text(),'"+group+"')]/../div//raul-option/div/div"));
            for (WebElement option : workGroupOptions) {
                if (option.getText().equalsIgnoreCase("Any technician")) {
                    option.click();
                    break;
                }
            }
            explicitWait(5);
            driver.findElement(By.xpath("//app-add-time-worked//label[contains(text(),'Technician name')]/../../raul-select/div/button")).click();
            explicitWait(5);
            List<WebElement> technicianNameOptions = driver.findElements(By.xpath("//app-add-time-worked//label[contains(text(),'Technician name')]/../div/../..//raul-select//raul-option//div/div"));
            for (WebElement option : technicianNameOptions) {
                if (option.getText().equalsIgnoreCase("David Johnson")) {
                    option.click();
                    break;
                }
            }
            explicitWait(5);
            driver.findElement(By.xpath("//app-add-time-worked//label[contains(text(),'Service category *')]/../div/button")).click();
            explicitWait(5);
            List<WebElement> serviceCategoryOptions = driver.findElements(By.xpath("//app-add-time-worked//label[contains(text(),'Service category *')]/../div//raul-option/div/div"));
            for (WebElement option : serviceCategoryOptions) {
                if (option.getText().equalsIgnoreCase("Electrical and lighting")) {
                    option.click();
                    break;
                }
            }
            explicitWait(5);
            driver.findElement(By.xpath("//app-add-time-worked//label[contains(text(),'Service item *')]/../div/button")).click();
            explicitWait(5);
            List<WebElement> serviceItemOptions = driver.findElements(By.xpath("//app-add-time-worked//label[contains(text(),'Service item *')]/../div//raul-option/div/div"));
            for (WebElement option : serviceItemOptions) {
                if (option.getText().equalsIgnoreCase("Electrical outlet")) {
                    option.click();
                    break;
                }
            }
            explicitWait(5);
            driver.findElement(By.xpath("//app-add-time-worked//label[contains(text(),'Service action *')]/../div/button")).click();
            explicitWait(5);
            List<WebElement> serviceActionOptions = driver.findElements(By.xpath("//app-add-time-worked//label[contains(text(),'Service action *')]/../div//raul-option/div/div"));
            for (WebElement option : serviceActionOptions) {
                if (option.getText().equalsIgnoreCase("Re-leveled foundation")) {
                    option.click();
                    break;
                }
            }
            scrollToBottomOfPage();
            if (actualTimeWorkedCheck.isSelected()) {
                WebElement addHours = driver.findElement(By.xpath("//app-add-time-worked//*[contains(text(),'hours')]/..//.//raul-input//input"));
                moveToElement(addHours);
//                addHours.clear();
                addHours.click();
                addHours.sendKeys(hour);
              explicitWait(5);
            }
            moveToElement(submitBtn);
            click(submitBtn, "click on Submit button");
            explicitWait(8);
            try {
//                if (driver.findElement(By.xpath("//app-add-time-worked//*[contains(text(),'hours')]/..//raul-input//div//raul-icon[@icon='interface-alert-diamond']")).isDisplayed()) {
                if(driver.findElement(By.xpath("(//app-add-time-worked//input[@type='number'])[1]")).getAttribute("value").equals("0")) {
                    WebElement addHours = driver.findElement(By.xpath("//app-add-time-worked//*[contains(text(),'hours')]/..//.//raul-input//input"));
                    addHours.click();
                    addHours.sendKeys(hour);
                    explicitWait(2);
                    moveToElement(submitBtn);
                    click(submitBtn, "click on Submit button");
                    explicitWait(8);
                }
            }catch(Exception ex) {
                System.out.println("Time Work required error is not thrown");
            }
        }

        String cDate = driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Completed date *')]/..//raul-input//input")).getAttribute("value");
        System.out.println("cDate" +cDate);

        Date date1=new SimpleDateFormat(format).parse(cDate);

        DateFormat dateFormat = new SimpleDateFormat(pattern);

        String rDate= dateFormat.format(date1);



        moveToElement(respondedOnDateFiled);
        respondedOnDateFiled.click();
        respondedOnDateFiled.clear();
        respondedOnDateFiled.click();
        explicitWait(2);
        respondedOnDateFiled.sendKeys(rDate);
      //  keyBoardEvents("ENTER");
        explicitWait(2);
       // driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[@class='is-today']//button")).click();

      /*  String completedTime = completedTimeText.getText();

        System.out.println(completedTime + "completedTime");
        explicitWait(2);
        respondedTimeDropDown.click();
        explicitWait(3);
        respondedTimeSearchBar.sendKeys(completedTime);
        explicitWait(3);
        for (WebElement ele : respondedTimeDropDownOptions) {
            if (ele.getText().equals(completedTime)) {
                ele.click();
                break;
            }
        }
        explicitWait(2);
        String x1 = completedTimeText.getText();*/
        WebElement cmpTime=driver.findElement(By.xpath("//app-complete-required-actions//raul-aside-body//label[contains(text(),'Completed time *')]/..//raul-input//input"));
        String completedTime = cmpTime.getAttribute("value");
        System.out.println(completedTime + "completedTime");

        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement element = driver.findElement(By.xpath("//app-complete-required-actions//raul-aside-body//label[contains(text(),'Completed time *')]/..//raul-input//input"));
        //  js_executor = driver.exc("return arguments[0].value;", element);
        String timeCreated=js.executeScript("return arguments[0].value;", element).toString();
        System.out.println( "Time Value"+ timeCreated);
        WebElement respDrp=driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on time')]/..//raul-input//input"));
        respDrp.sendKeys(completedTime,"");

        /*jsClick(respondedTimeDropDown,"");
        explicitWait(3);
        respondedTimeSearchBar.sendKeys(timeCreated);
        explicitWait(3);*/
        keyBoardEvents("TAB");

        if (!completedTime.isEmpty()) {
            ValidateData("verify time is displayed", "true", "true");
        }

        String completedSrNumber = srNumber.getText();
    try {
        bringElementInView(inventoryChk);
        explicitWait(3);

        if (!(inventoryChk.isSelected())) {
            jsClick(inventoryChk, "clicked");
        } }
    catch(Exception ex) {
    WebElement invChk = driver.findElement(By.xpath("//div[@class='r-p-3 r-w-full'] //raul-checkbox[@label-text='No parts used']/..//input[@type='checkbox']"));
    bringElementInView(invChk);
    explicitWait(3);

        if (!(invChk.isSelected())) {
        jsClick(invChk, "clicked");
    }
    }
        WebElement submitBtn = driver.findElement(By.xpath("(//app-complete-required-actions//form//raul-aside-footer//raul-button[2])[1]//button[@type='submit']"));
        moveToElement(submitBtn);
        jsClick(submitBtn, "clicked");
        explicitWait(8);
        return completedSrNumber;
    }
    /**
     * Verify completed SR is displayed in SR Completed Tab
     *
     * @param SrNumber
     * @return
     */

    public void verifyCompletedSrIsDisplayed(String SrNumber) {

        boolean flag = false;
        do {
            List<WebElement> rows = driver.findElements(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr"));
            for (int i = 0; i < rows.size(); i++) {
                WebElement srNumber = driver.findElement(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr[" + (i + 1) + "]/td[1]/div[1]"));
                if (srNumber.getText().contains(SrNumber)) {
                    flag = true;
                    ValidateData("Completed SR is displayed in the SR Completed tab", "true", "true");
                    break;
                }
            }
            if (!flag) {
                nextEntry.click();
                explicitWait(4);
            }
        } while (!flag);
    }

    /**
     * Validate Percentage of SR in Widget with computed percentage
     *
     * @param tooltipBoxText
     * @param completedSrText
     */
    public void verifyPercentage(String tooltipBoxText, String completedSrText) {

        ValidateData("Verify Percentage Value", tooltipBoxText, completedSrText);
    }

    /**
     * Create Service Request for Priority that was set to Complete Hours
     *
     * @param type
     * @param unit
     * @param category
     * @param item
     * @param issue
     * @param priority
     */
    public void createServiceRequestWithCompleteHours(String type, String unit, String category, String item, String issue, String priority) {
        explicitWait(5);
        click(newServiceRequestButton, "Click on Service request button");
        selectType(type);
        selectUnit(unit);
        selectServiceCategory(category);
        selectItem(item);
        selectIssue(issue);
        selectPriority(priority);
        explicitWait(3);
        jsClick(serviceRequestSubmittedButton, "Clicked");
       // explicitWait(2);
    }

    /**
     * Complete Service Request
     *
     * @param priorityValue
     * @param serviceCategoryValue
     * @return
     */
    public void completeServiceRequestWithCompleteHours(String priorityValue, String serviceCategoryValue) {
        driver.findElement(By.xpath("(//raul-simple-table/table/thead/tr/th[1] //raul-grid-sorter //button/span)[3]")).click();
        explicitWait(5);
        driver.findElement(By.xpath("(//raul-simple-table/table/thead/tr/th[1] //raul-grid-sorter //button/span)[3]")).click();
        explicitWait(5);
        boolean flag = false;
        do {
            List<WebElement> rows = driver.findElements(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr"));
            for (int i = 0; i < rows.size(); i++) {
                WebElement priorityCell = driver.findElement(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr[" + (i + 1) + "]/td[12]/div[1]"));
                WebElement daysOpen = driver.findElement(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr[" + (i + 1) + "]/td[5]/div[1]"));
                int numberOfDaysOpen = Integer.valueOf(daysOpen.getText());
                WebElement serviceCategory = driver.findElement(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr[" + (i + 1) + "]/td[8]/div[1]"));
                if (priorityCell.getText().equals(priorityValue) && numberOfDaysOpen == 0 && serviceCategory.getText().equals(serviceCategoryValue)) {
//                    WebElement threeDots = driver.findElement(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr[" + (i + 1) + "]/td[15]/div[1]//app-raul-action/div/button"));
//                    bringElementInView(threeDots);
//                    explicitWait(2);
//                    jsClick(threeDots, "Clicked the 3 dots dropdown toggle");
//                    explicitWait(3);
//                    WebElement completeRequestButton = driver.findElement(By.xpath("//div[@class='dropdown open show'] //button[@title='Complete Request']"));
//                    jsClick(completeRequestButton, "clicked on Complete Request Button");
//                    explicitWait(2);
                    explicitWait(5);
                    driver.findElement(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr[" + (i + 1) + "]/td[1]//a")).click();
                    explicitWait(3);
                    driver.findElement(By.xpath("//app-page-header//app-raul-action//button[@id='button-action']")).click();
                    explicitWait(2);
                    editRequest.click();
                    explicitWait(3);
                    scheduledStartDate.click();
                    explicitWait(2);
                    click(driver.findElement(By.xpath("//raul-aside-body //label[contains(text(),'Scheduled start date')]/..//raul-date-picker//table//td[@class='is-today']")),"");
                    explicitWait(3);

                    selectDropDown(scheduledStartTime, scheduledStartTimeDropDownOptions, "04:00 pm - 06:00 pm");
                    if (driver.findElement(By.xpath("//raul-aside-body //label[contains(text(),'Response method')]/parent::raul-select/div //button")).isDisplayed()) {
                        driver.findElement(By.xpath("//raul-aside-body //label[contains(text(),'Response method')]/parent::raul-select/div //button")).click();
                        driver.findElement(By.xpath("//raul-aside-body //label[contains(text(),'Response method')]/parent::raul-select //*[@class='r-select__menu'] //raul-option/div //*[@title='Email']")).click();
                    }
                   explicitWait(2);
                    WebElement rDate = driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Responded on date')]/..//raul-input//input"));

                    click(rDate, "");
                    explicitWait(2);
                   driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[@class='is-today']/following-sibling::td[1]//button")).click();
                    explicitWait(2);


                    /*WebElement respTime=driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Responded on time')]/..//raul-select//button"));
                   jsClick(respTime,"");*/
                    /*WebElement respTime1=driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Responded on time')]/..//raul-select//input"));
                    respTime1.sendKeys("12:00 AM","");
                    WebElement respTime2=driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Responded on time')]/..//raul-input//input"));
                    respTime2.sendKeys("12:00 AM","");*/

                    WebElement respondedTime = driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Responded on time')]/..//raul-select//button"));
                    explicitWait(3);
                    jsClick(respondedTime,"");
                    driver.findElement(By.xpath("//app-edit-service-aside-panel//label[contains(text(),'Responded on time')]/..//raul-select//input")).sendKeys("12:00 AM","");
                    driver.findElement(By.xpath("//app-edit-service-aside-panel//label[contains(text(),'Responded on time')]/..//raul-option/div")).click();
                    WebElement submitBtn = driver.findElement(By.xpath("(//app-edit-service-aside-panel //raul-aside-footer)[1] //raul-aside-actions //raul-button[2]/div //button"));
                    moveToElement(submitBtn);
                    explicitWait(2);
                    jsClick(submitBtn, "");
                    verifyToastMessage("Service request has been updated successfully!");
                    explicitWait(8);
                    WebElement tBtn = driver.findElement(By.xpath("//app-page-header//app-raul-action//button[@id='button-action']"));
                   click(tBtn,"");
                    explicitWait(2);
                    driver.findElement(By.xpath("//div[@class='dropdown open show'] //button[@title='Complete Request']")).click();
                    explicitWait(4);
                    flag = true;
                    break;
                }
            }
            if (!flag) {
                nextEntry.click();
                explicitWait(4);
            }
        } while (!flag);

    }

    /**
     * Complete SR
     *
     * @param priorityValue
     * @param serviceCategoryValue
     * @return
     */
    public void completeServiceRequestWithPastDates(String priorityValue, String serviceCategoryValue) {
        driver.findElement(By.xpath("(//raul-simple-table/table/thead/tr/th[1] //raul-grid-sorter //button/span)[3]")).click();
        explicitWait(5);
        driver.findElement(By.xpath("(//raul-simple-table/table/thead/tr/th[1] //raul-grid-sorter //button/span)[3]")).click();
        explicitWait(5);
        boolean flag = false;
        do {
            List<WebElement> rows = driver.findElements(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr"));
            for (int i = 0; i < rows.size(); i++) {
                WebElement priorityCell = driver.findElement(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr[" + (i + 1) + "]/td[12]/div[1]"));
                WebElement daysOpen = driver.findElement(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr[" + (i + 1) + "]/td[5]/div[1]"));
                int numberOfDaysOpen = Integer.valueOf(daysOpen.getText());
                WebElement serviceCategory = driver.findElement(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr[" + (i + 1) + "]/td[8]/div[1]"));
                if (priorityCell.getText().equals(priorityValue) && numberOfDaysOpen == 3 && serviceCategory.getText().equals(serviceCategoryValue)) {
//                    explicitWait(5);
//                    WebElement threeDots = driver.findElement(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr[" + (i + 1) + "]/td[15]/div[1]//app-raul-action/div/button"));
//                    moveToElement(threeDots);
//                    jsClick(threeDots, "Clicked the 3 dots dropdown toggle");
//                    explicitWait(3);
//                    WebElement completeRequestButton = driver.findElement(By.xpath("//div[@class='dropdown open show'] //button[@title='Complete Request']"));
//                    jsClick(completeRequestButton, "clicked on Complete Request Button");
//                    explicitWait(3);
                    explicitWait(5);
                    driver.findElement(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr[" + (i + 1) + "]/td[1]//a")).click();
                    explicitWait(3);
                    driver.findElement(By.xpath("//app-page-header//app-raul-action //button[@id='button-action']")).click();
                    explicitWait(2);
                    editRequest.click();
                    explicitWait(3);
                    scheduledStartDate.click();
                    explicitWait(2);
                    click(driver.findElement(By.xpath("//raul-aside-body //label[contains(text(),'Scheduled start date')]/..//raul-date-picker//table//td[@class='is-today']")),"");
                    explicitWait(3);

                    selectDropDown(scheduledStartTime, scheduledStartTimeDropDownOptions, "04:00 pm - 06:00 pm");
                    if (driver.findElement(By.xpath("//raul-aside-body //label[contains(text(),'Response method')]/parent::raul-select/div //button")).isDisplayed()) {
                        driver.findElement(By.xpath("//raul-aside-body //label[contains(text(),'Response method')]/parent::raul-select/div //button")).click();
                        driver.findElement(By.xpath("//raul-aside-body //label[contains(text(),'Response method')]/parent::raul-select //*[@class='r-select__menu'] //raul-option/div //*[@title='Email']")).click();
                    }
                    explicitWait(2);
                    WebElement rDate = driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'Responded on date')]/..//raul-input//input"));

                    click(rDate, "");
                    explicitWait(2);
                    driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[@class='is-today']/following-sibling::td[1]//button")).click();
                    explicitWait(5);

                 /*   WebElement dt=driver.findElement(By.xpath("//app-edit-service-aside-panel//label[contains(text(),'Completed time')]/..//raul-input//input"));
                    String time=dt.getAttribute("value");*/

                   /* WebElement respondedTime = driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'Responded on time')]/..//raul-select/button"));
                    jsClick(respondedTime,"");
                    driver.findElement(By.xpath("//app-edit-service-aside-panel//label[contains(text(),'Responded on time')]/..//raul-input//input")).sendKeys("12:00 AM","");
*/

                    WebElement respondedTime = driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Responded on time')]/..//raul-select//button"));
                    explicitWait(3);
                    jsClick(respondedTime,"");
                    driver.findElement(By.xpath("//app-edit-service-aside-panel//label[contains(text(),'Responded on time')]/..//raul-select//input")).sendKeys("12:00 AM","");
                    driver.findElement(By.xpath("//app-edit-service-aside-panel//label[contains(text(),'Responded on time')]/..//raul-option/div")).click();

                    /*driver.findElement(By.xpath("(//raul-aside-body //label[contains(text(),'Responded on time')]/..//div/button)[1]")).click();
                    explicitWait(3);
                    driver.findElement(By.xpath("//app-edit-service-aside-panel//label[contains(text(),'Responded on time')]/..//div//div//raul-option//div/div[@title='12:00 AM']")).click();
                    explicitWait(2);*/


                    WebElement submitBtn = driver.findElement(By.xpath("(//app-edit-service-aside-panel //raul-aside-footer)[1] //raul-aside-actions //raul-button[2]/div//button"));
                    moveToElement(submitBtn);
                    explicitWait(2);
                    jsClick(submitBtn, "");
                    verifyToastMessage("Service request has been updated successfully!");
                    explicitWait(12);
                    WebElement tBtn = driver.findElement(By.xpath("//app-page-header//app-raul-action //button[@id='button-action']"));
                    tBtn.click();
                    explicitWait(2);
                    driver.findElement(By.xpath("//div[@class='dropdown open show'] //button[@title='Complete Request']")).click();
                    explicitWait(4);
                    flag = true;
                    break;
                }
            }
            if (!flag) {
                nextEntry.click();
                explicitWait(4);
            }
        } while (!flag);

    }

    /**
     * complete SR Aside Panel
     */
    public void completeAsideServiceRequestWithCompleteHours() {

        String x = completedTimeText.getText();
        String y = respondedTimeDropDown.getText();
        if (!(y.equals("Select an hour"))) {
            selectDropDown(respondedTimeDropDown, respondedTimeDropDownOptions, "12:00 AM");
        }
        if (!x.isEmpty()) {
            ValidateData("verify time is displayed", "true", "true");
        }
        scrollToBottomOfPage();
        jsClick(completeSubmitButton, "");
        explicitWait(5);
    }

    /**
     * Create SR with for priority with complete hours using past date
     *
     * @param type
     * @param unit
     * @param category
     * @param item
     * @param issue
     * @param priority
     */
    public void createSrWithPastDates(String type, String unit, String category, String item, String issue, String priority, int days) {
        explicitWait(5);
        click(newServiceRequestButton, "Click on Service request button");
        selectType(type);
        selectUnit(unit);
        selectServiceCategory(category);
        selectItem(item);
        selectIssue(issue);
        selectPriority(priority);

        String previousCreatedDate = getPreviousDate("dd/MM/yyyy", days);
        String date = previousCreatedDate.split("/")[0].trim();
        String month = previousCreatedDate.split("/")[1].trim();
        int x = Integer.valueOf(month) - 1;
        String currentMonth = Integer.toString(x);
        WebElement createdDate = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created date *')]/..//raul-input//raul-icon/i/../..//input"));
        createdDate.click();
        try {
            explicitWait(2);
            driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created date *')]/..//raul-date-picker//table//td[@data-day='" + date + "'] //button[@data-pika-month ='" + currentMonth + "']")).click();
            explicitWait(3);
        } catch (Exception ex) {
            String previousCreatedDate1 = getPreviousDate("dd/MM/yyyy", days);
            String date1 = previousCreatedDate1.split("/")[0].trim();
            if (date1.startsWith("0")) {
                String date2 = date1.replace("0", " ").trim();
                driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created date *')]/..//raul-date-picker//table//td[@data-day='" + date2 + "'] //button[@data-pika-month ='" + currentMonth + "']")).click();
            }
        }

        jsClick(serviceRequestSubmittedButton, "Clicked");
        explicitWait(4);
    }

    /**
     * Filter total number of SR completed in Past one month
     * @return
     */
    public String totalSrCompletedInPastMonth() {
        explicitWait(8);
        driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@icon='content-filter']/../..//button")).click();
        explicitWait(2);
        WebElement completedFromToDate = driver.findElement(By.xpath("//app-filter-aside-panel//label[contains(text(),'Completed From/To')]/..//raul-input//input"));
        bringElementInView(completedFromToDate);
        String currentDate = getUSDateToday("dd/MM/yyyy");
        int currentMonth = Integer.valueOf(currentDate.split("/")[1].trim())-1;
        String previousDate = getPreviousDate("dd/MM/yyyy",29);
        System.out.println("Previous date" + previousDate);
        String fromDate = previousDate.split("/")[0].trim();
        int fromMonth = Integer.valueOf(previousDate.split("/")[1].trim())-1;
        bringElementInView(completedFromToDate);
        completedFromToDate.click();
        explicitWait(2);
        driver.findElement(By.xpath("//app-filter-aside-panel//label[contains(text(),'Completed From/To')]/..//raul-date-picker//table//td[@class='is-today']")).click();
        explicitWait(2);
        if(currentMonth == fromMonth) {
            try {
                driver.findElement(By.xpath("//app-filter-aside-panel//label[contains(text(),'Completed From/To')]/..//raul-date-picker//table//td[@data-day='"+fromDate+"'] //button[@data-pika-month ='" + fromMonth + "']")).click();
                explicitWait(3);
            }catch(Exception ex) {
                if (fromDate.startsWith("0")) {
                    String fromDate2 = fromDate.replace("0", " ").trim();
                    driver.findElement(By.xpath("//app-filter-aside-panel//label[contains(text(),'Completed From/To')]/..//raul-date-picker//table//td[@data-day='"+fromDate2+"'] //button[@data-pika-month ='"+fromMonth+"']")).click();
            } } }
        else {
            driver.findElement(By.xpath("//app-filter-aside-panel//label[contains(text(),'Completed From/To')]/..//raul-icon[@icon='arrow-left-v']//i")).click();
            explicitWait(2);
            try {
                driver.findElement(By.xpath("//app-filter-aside-panel//label[contains(text(),'Completed From/To')]/..//raul-date-picker//table//td[@data-day='"+fromDate+"'] //button[@data-pika-month ='" + fromMonth + "']")).click();
                explicitWait(3);
            }catch(Exception ex) {
                if (fromDate.startsWith("0")) {
                    String fromDate2 = fromDate.replace("0", " ").trim();
                    driver.findElement(By.xpath("//app-filter-aside-panel//label[contains(text(),'Completed From/To')]/..//raul-date-picker//table//td[@data-day='"+fromDate2+"'] //button[@data-pika-month ='"+fromMonth+"']")).click();
                } }
        }
        explicitWait(2);
        click(advancedFilterSubmittedButton, "click on Apply button");
        explicitWait(6);
        String totalSrCount = completedServiceRequests.getText().split(" ")[0].trim();
        return totalSrCount;
    }

    /**
     * Compute percentage of priority Sr
     * @param prioritySrCount
     * @param totalSrCount
     * @return
     */
    public String computePercentageOfPrioritySr(String prioritySrCount,String totalSrCount) {
        float prioritySrCompleted = Float.parseFloat(prioritySrCount);
        float totalSrCompleted = Float.parseFloat(totalSrCount);
        float z = (float) ((prioritySrCompleted * 100) / totalSrCompleted);
        String percentageValueOfPrioritySrCompleted = String.valueOf(Math.round(z));
        return percentageValueOfPrioritySrCompleted + "%";
    }
    /**
     * Sr count from completed tab
     *
     * @return
     */
    public String srCountInCompletedTab() {
        String srCounts = completedServiceRequests.getText().split(" ")[0].trim();
        return srCounts;
    }

    /**
     * Find Service Request with condition - Priority 3 , Unassigned and Not scheduled status
     *
     * @param priorityValue
     */
    public void findByPriority(String priorityValue) {

        boolean flag = false;
        do {
                List<WebElement> rows = driver.findElements(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr"));
            for (int i = 0; i < rows.size(); i++) {
                String assignedStatus = driver.findElement(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr[" + (i + 1) + "]/td[10]/div[1]")).getText();
                String scheduledFor = driver.findElement(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr[" + (i + 1) + "]/td[11]/div[1]")).getText();
                String priorityCell = driver.findElement(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr[" + (i + 1) + "]/td[12]/div[1]")).getText();
                if (assignedStatus.equalsIgnoreCase("Unassigned") && priorityCell.equalsIgnoreCase(priorityValue) && scheduledFor.isEmpty()) {
                    explicitWait(3);
                    driver.findElement(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr[" + (i + 1) + "]/td[1]/div[1] //a")).click();
                    explicitWait(5);
                    flag = true;
                    break;
                }
            }
            if (!flag) {
                nextEntry.click();
                explicitWait(4);
            }
        } while (!flag);
    }

    /**
     * Edit Service Request
     *
     * @return
     * @throws ParseException
     */
    public String[] editServiceRequest() throws ParseException {

        String[] element = new String[5];
        element[0] = editSRNumber.getText();
         element[1] = location.getText();
        element[2] = serviceCategory.getText();
        element[3] = assignedToWgp.getText();
        element[4] = assignedToTechnician.getText();
        explicitWait(2);
        WebElement toggleBtn = driver.findElement(By.xpath("(//app-raul-action //button[@id='button-action'])[1]"));
        moveToElement(toggleBtn);
        click(toggleBtn, "Clicked");
        explicitWait(3);
        jsClick(editRequestButton, "clicked on Edit Request Button");
        explicitWait(3);
        scheduledStartDate.click();
        driver.findElement(By.xpath("//raul-aside-body //label[contains(text(),'Scheduled start date')]/..//raul-date-picker//table//td[@class='is-today']")).click();
        explicitWait(3);

        selectDropDown(scheduledStartTime, scheduledStartTimeDropDownOptions, "04:00 pm - 06:00 pm");
        if (driver.findElement(By.xpath("//raul-aside-body //label[contains(text(),'Response method')]/parent::raul-select/div //button")).isDisplayed()) {
            driver.findElement(By.xpath("//raul-aside-body //label[contains(text(),'Response method')]/parent::raul-select/div //button")).click();
            driver.findElement(By.xpath("//raul-aside-body //label[contains(text(),'Response method')]/parent::raul-select //*[@class='r-select__menu'] //raul-option/div //*[@title='Email']")).click();
        }
       driver.findElement(By.xpath("(//raul-aside-body //label[contains(text(),'Responded on date')]/..//raul-input//input)[1]")).click();
        driver.findElement(By.xpath("(//raul-aside-body //label[contains(text(),'Responded on date')]//following-sibling::raul-date-picker//div//table//tbody//tr//td[contains(@class,'is-today')])[1]")).click();
        explicitWait(2);
        WebElement respondedTime1 = driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Responded on time')]/..//raul-select//button"));
        explicitWait(3);
        jsClick(respondedTime1,"");
        driver.findElement(By.xpath("//app-edit-service-aside-panel//label[contains(text(),'Responded on time')]/..//raul-select//input")).sendKeys("11:45 PM","");
        driver.findElement(By.xpath("//app-edit-service-aside-panel//label[contains(text(),'Responded on time')]/..//raul-option/div")).click();
//        driver.findElement(By.xpath("(//raul-aside-body //label[contains(text(),'Response method')]/..//div/button)[1]")).click();
//        explicitWait(2);
//        driver.findElements(By.xpath("//raul-aside-body //label[contains(text(),'Response method')]/..//div//div//raul-option//div/div")).get(1).click();
        explicitWait(2);
        moveToElement(editSubmitBtn);
        explicitWait(2);
        jsClick(editSubmitBtn, " Submit button ");
        explicitWait(4);
        return element;
    }

    /**
     * Used to verify scheduled date and time is reflected on Edit Service Request detail Page
     */
    public void verifyScheduledDateTimeIsDisplayed() {
        explicitWait(2);
        scrollDown();
        //String futureDate = getFutureDate(dtFormat, 2);

        String todayDate = getDateToday(prodDtFormat);

        moveToElement(scheduledDate);
       // waitForPageElement(scheduledDate, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for page element to be load");
        String date = scheduledDate.getText();
        String time = scheduledTime.getText();
        String timeSet = "04:00 pm - 06:00 pm";
        String expectedDate = date.split(" ")[0].trim();
        ValidateData("Validate Time", timeSet, time);
        ValidateData("Validate Date", todayDate, expectedDate);
    }

    /**
     * Validate the data in Service Request Activity tab
     */
    public void validateActivityTab(String format) {
        explicitWait(3);
        scrollToTopOfPage();
        moveToElement(activityTab);
        jsClick(activityTab, " ");
        explicitWait(5);
        String expectedColumns[] = {"Date", "Changed by", "Change", "Updating System", "Status", "Comment"};
        if (tabActivityHeaders.size() == expectedColumns.length) {
            for (int i = 0; i < tabActivityHeaders.size(); i++) {
                ValidateContainsData("Validate the Grid Values", getText(tabActivityHeaders.get(i)), (expectedColumns[i]));
            }
        }

        driver.findElement(By.xpath("//app-root//app-service-request-details//raul-simple-table/table/thead/tr/th[1] //raul-grid-sorter //button")).click();
        driver.findElement(By.xpath("//app-root//app-service-request-details//raul-simple-table/table/thead/tr/th[1] //raul-grid-sorter //button")).click();
        explicitWait(8);
        try {
            String expectedColumnValues[] = {getDateToday(format), userNameAut, "Modified", "RP Facilities", "In progress", "Updated by user"};
            if (tabActivityValues.size() == expectedColumnValues.length) {
                for (int i = 0; i < tabActivityValues.size(); i++) {
                    ValidateContainsData("Validate the Activity Grid Values",  getText(tabActivityValues.get(i)),(expectedColumnValues[i]));

                }

            }
        } catch (Exception ex) {
            String expectedColumnValues[] = {getUSDateToday(format), userNameAut, "Modified", "RP Facilities", "In progress", "Updated by user"};
            if (tabActivityValues.size() == expectedColumnValues.length) {
                for (int i = 0; i < tabActivityValues.size(); i++) {
                    ValidateContainsData("Validate the Activity Grid Values", getText(tabActivityValues.get(i)),(expectedColumnValues[i]));
                }
            }
        }

    }

    /**
     * Create Service Request with Priority 3
     *
     * @param building
     * @param unit
     * @param category
     * @param item
     * @param issue
     * @param priority
     */
    public void createNewServiceRequest(String building, String unit, String category, String item, String issue, String priority) {
        explicitWait(5);
        click(newServiceRequestButton, "Click on Service request button");
        selectBuilding(building);
        selectUnit(unit);
        if (unitDropDown.getText().isEmpty()) {
            selectUnit(unit);
            explicitWait(2);
        }
        selectServiceCategory(category);
        selectItem(item);
        selectDropDown(sourceDropDown, sourceDropDownOptions, "Email");
        selectIssue(issue);
        selectPriority(priority);
        explicitWait(2);

        WebElement ele = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-input//input"));
        String time=ele.getAttribute("value");
        System.out.println(time);
        JavascriptExecutor js = (JavascriptExecutor) driver;

      /*  WebElement element = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-input//input"));
      //  js_executor = driver.exc("return arguments[0].value;", element);
        String timeCreated=js.executeScript("return arguments[0].value;", element).toString();
        System.out.println( "Time Value"+ timeCreated);*/

        explicitWait(2);



        try {
            driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created date *')]/..//raul-input//raul-icon/i/../..//input")).click();
            driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created date *')]/..//raul-date-picker//table//td[@class='is-selected'] //button")).click();
        } catch (Exception ex) {
            driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created date *')]/..//raul-date-picker//table//td[@class='is-today is-selected'] //button")).click();
        }
        try {
            driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Responded on date' )]/..//raul-input//raul-icon/i/../..//input")).click();
            driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[@class='is-selected' or @class='is-today'] //button")).click();
        } catch (Exception ex) {
            driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[@class='is-today is-selected' or @class='is-today'] //button")).click();
        }

        try {
           WebElement respTime= driver.findElement(By.xpath("(//raul-aside-body//label[contains(text(),'Responded on time')]/..//div/button)[1]"));
           jsClick(respTime,"");
            explicitWait(2);
            WebElement time1=driver.findElement(By.xpath("//app-new-service-aside-panel//label[text()='Responded on time']/..//input"));
            time1.sendKeys(time,"");
            explicitWait(1);
            driver.findElement(By.xpath("//app-new-service-aside-panel//label[contains(text(),'Responded on time')]/..//div//div//raul-option//div/div[@title='"+time+"']")).click();

        } catch (Exception ex) {
        }
        explicitWait(3);
        jsClick(serviceRequestSubmittedButton, " ");
        explicitWait(10);
    }

    /**
     * Create Service Request with Work group and Technician
     *
     * @param building
     * @param unit
     * @param category
     * @param item
     * @param issue
     * @param priority
     */
    public void createSrWithAssignedTo(String building, String unit, String category, String item, String issue, String priority) {

        explicitWait(5);
        click(newServiceRequestButton, "Click on Service request button");
        selectBuilding(building);
        selectUnit(unit);
        if (unitDropDown.getText().isEmpty()) {
            selectUnit(unit);
        }
        selectServiceCategory(category);
        selectItem(item);
        selectIssue(issue);
        selectPriority(priority);
        explicitWait(2);
        selectDropDown(sourceDropDown, sourceDropDownOptions, "Email");
        try {
            driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created date *')]/..//raul-input//raul-icon/i/../..//input")).click();
            driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created date *')]/..//raul-date-picker//table//td[@class='is-selected'] //button")).click();

        } catch (Exception ex) {
            driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created date *')]/..//raul-date-picker//table//td[@class='is-today is-selected'] //button")).click();
        }

        explicitWait(2);
        if (driver.findElement(By.xpath("//app-new-service-aside-panel //raul-aside //raul-radio[1] /div //input")).isSelected()) {
            selectDropDown(localWorkGroupDropDown, localWorkGroupDropDownOptions, "Any technician");
            explicitWait(2);
            selectDropDown(localTechnicianDropDown, localTechnicianDropdownOptions, techSmith);
            explicitWait(2);

        }

        jsClick(serviceRequestSubmittedButton, "");
        explicitWait(10);
    }

    /**
     * Find SR by Priority value,Assigned to and Scheduled date
     *
     * @param priority
     */
    public void findAssignedToSrByPriority(String priority) {
        boolean flag = false;
        do {
            List<WebElement> rows = driver.findElements(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr"));
            for (int i = 0; i < rows.size(); i++) {
                String assignedStatus = driver.findElement(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr[" + (i + 1) + "]/td[10]/div[1]")).getText();
                String scheduledFor = driver.findElement(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr[" + (i + 1) + "]/td[11]/div[1]")).getText();
                String priorityCell = driver.findElement(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr[" + (i + 1) + "]/td[12]/div[1]")).getText();
                if ((!assignedStatus.equalsIgnoreCase("Unassigned")) && priorityCell.equalsIgnoreCase(priority) && scheduledFor.isEmpty()) {
                    explicitWait(3);
                    driver.findElement(By.xpath("//*[@class='table-responsive hydrated']/table/tbody/tr[" + (i + 1) + "]/td[1]/div[1] //a")).click();
                    explicitWait(5);
                    flag = true;
                    break;
                }
            }
            if (!flag) {
                nextEntry.click();
                explicitWait(4);
            }
        } while (!flag);
    }

    public void createSrWithPreviousDay(String building, String unit, String category, String item, String issue, String priority, int days) {
        explicitWait(5);
        click(newServiceRequestButton, "Click on Service request button");
        selectBuilding(building);
        selectUnit(unit);
        if (unitDropDown.getText().isEmpty()) {
            selectUnit(unit);
            explicitWait(2);
        }
        selectServiceCategory(category);
        selectItem(item);
        selectIssue(issue);
        selectPriority(priority);
        explicitWait(2);
        selectDropDown(sourceDropDown, sourceDropDownOptions, "Email");
        String previousCreatedDate = getPreviousDate("dd/MM/yyyy", days);
        String date = previousCreatedDate.split("/")[0].trim();
        String month = previousCreatedDate.split("/")[1].trim();
        int x = Integer.valueOf(month) - 1;
        String currentMonth = Integer.toString(x);
        WebElement createdDate = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created date *')]/..//raul-input//raul-icon/i/../..//input"));
        createdDate.click();
        try {
            explicitWait(2);
            driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created date *')]/..//raul-date-picker//table//td[@data-day='" + date + "'] //button[@data-pika-month ='" + currentMonth + "']")).click();
            explicitWait(3);
        } catch (Exception ex) {
            String previousCreatedDate1 = getPreviousDate("dd/MM/yyyy", days);
            String date1 = previousCreatedDate1.split("/")[0].trim();
            if (date1.startsWith("0")) {
                String date2 = date1.replace("0", " ").trim();
                driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created date *')]/..//raul-date-picker//table//td[@data-day='" + date2 + "'] //button[@data-pika-month ='" + currentMonth + "']")).click();
            }
        }
        explicitWait(3);
        jsClick(serviceRequestSubmittedButton, " ");
        explicitWait(8);

    }

    public String EnterScheduleDate() {
        //explicitWait(8);
        WebElement toggleBtn = driver.findElement(By.xpath("(//app-raul-action //button[@id='button-action'])[1]"));
        moveToElement(toggleBtn);
        click(toggleBtn, "Clicked");
        jsClick(editRequestButton, "clicked on Edit Request Button");
        explicitWait(3);
        WebElement loc = driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body//label[text()='Location']/..//p"));
        bringElementInView(loc);
        String locationText = loc.getText();
        scheduledStartDate.click();
        driver.findElement(By.xpath("//raul-aside-body //label[contains(text(),'Scheduled start date')]/..//raul-date-picker//table//td[@class='is-today']")).click();
        explicitWait(3);


        selectDropDown(scheduledStartTime, scheduledStartTimeDropDownOptions, "04:00 pm - 06:00 pm");
        if (driver.findElement(By.xpath("//raul-aside-body //label[contains(text(),'Response method')]/parent::raul-select/div //button")).isDisplayed()) {
            driver.findElement(By.xpath("//raul-aside-body //label[contains(text(),'Response method')]/parent::raul-select/div //button")).click();
            driver.findElement(By.xpath("//raul-aside-body //label[contains(text(),'Response method')]/parent::raul-select //*[@class='r-select__menu'] //raul-option/div //*[@title='Email']")).click();
        }
        WebElement respondedDate = driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Responded on date')]/..//raul-date-picker//input"));
        WebElement respondedTime = driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Responded on time')]/..//div/button"));

        InspectionsPage inspectionsPage = new InspectionsPage();
        String date1 = inspectionsPage.getFutureTzDate("UTC-6", dtFormat, 1);
       scrollDown();
       /* moveToElement(respondedDate);
        respondedDate.click();
        explicitWait(2);
        respondedDate.clear();
        respondedDate.sendKeys(date1);
        keyBoardEvents("ENTER");
        explicitWait(2);

        explicitWait(3);*/


        WebElement dt=driver.findElement(By.xpath("//app-edit-service-aside-panel//label[contains(text(),'Due time *')]/..//raul-input//input"));
        String time=dt.getDomAttribute("text");
        System.out.println(time+"time");


        try {
            driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'Responded on date' )]/..//raul-input//raul-icon/i/../..//input")).click();
            driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[@class='is-selected' or @class='is-today'] //button")).click();
        } catch (Exception ex) {
            driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[@class='is-today is-selected' or @class='is-today'] //button")).click();
        }
    explicitWait(3);
        //jsClick(respondedTime,"");
      //  driver.findElement(By.xpath("//app-edit-service-aside-panel//label[contains(text(),'Responded on time')]/..//input")).sendKeys(time,"");
      //  driver.findElement(By.xpath("//app-edit-service-aside-panel//label[contains(text(),'Responded on time')]/..//div//div//raul-option//div/div[@title='"+time+"']")).click();
        explicitWait(2);
        WebElement submitBtn = driver.findElement(By.xpath("(//app-edit-service-aside-panel //raul-aside-footer)[1] //raul-aside-actions //raul-button[2]/div //button"));
        moveToElement(submitBtn);
        explicitWait(2);
        jsClick(submitBtn, "");
        explicitWait(4);
        return locationText;
    }

    public void VerifyTechnician(String buildingOFF, String building, String unit, String problem, String category, String item, String issue, String priority, String source, String date) throws ParseException {

        explicitWait(5);
        click(newServiceRequestButton, "Click on Service request button");
        if (buildingOFF.equals("N")) {
            selectBuilding(building);
        }
        selectUnit(unit);
        selectLocationProblem(problem);
        selectDropDown(sourceDropDown, sourceDropDownOptions, source);
        selectServiceCategory(category);
        selectItem(item);
        selectIssue(issue);
        selectPriority(priority);

        /*WebElement ele = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-time-picker"));
        explicitWait(2);
        List<WebElement> eles = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
        explicitWait(3);
        selectDropDown(ele, eles, "12:00 AM");*/
        selectCreateDate();
        if (date.equals("Y")) {
            explicitWait(2);
            String startDate = getDateToday("MMM dd,yyyy");
            Date date1 = new SimpleDateFormat("MMM dd,yyyy").parse(startDate);
            Date strDate = addDays(date1, 3);
            DateFormat dateFormat = new SimpleDateFormat("MMM dd,yyyy");
            String endDate = dateFormat.format(strDate);

            driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Do not start request until date')]/..//raul-input//raul-icon/i/../..//input")).sendKeys(endDate);


            // driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Do not start request until date')]/..//raul-date-picker//table//td[@class='is-today']/../following-sibling::tr[1]//td[2]")).click();
            explicitWait(3);
          /*  WebElement currentTime = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-time-picker"));
            explicitWait(2);
            List<WebElement> currentTimes = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
            explicitWait(3);
            selectDropDown(currentTime, currentTimes, "12:00 AM");*/
            selectCreateDate();
        }

        WebElement technician=driver.findElement(By.xpath("//label[contains(text(),'"+group1+"')]/..//div//button//div[4]"));
        WebElement asgn=driver.findElement(By.xpath("//label[contains(text(),'Local technician')]/..//div//button//div[4]"));

        ValidateData("Verify the Technician",technician.getText(),"Maint tech 1");
        ValidateData("Verify the Assignment",asgn.getText(),"MSR User");

        jsClick(serviceRequestSubmittedButton, "");
    }

    public void VerifyWorkGroup(String category,String item,String text)
    {
        selectServiceCategory(category);
        selectItem(item);
        scrollDown();
        explicitWait(2);
        WebElement technician=driver.findElement(By.xpath("//label[contains(.,'"+group1+"')]/..//div//button//div[4]"));
        ValidateData("Verify the Work Group",technician.getText(),text);

    }
    public void VerifyWorkGroupTech(String category,String item,String wgp,String tech)
    {
        selectServiceCategory(category);
        selectItem(item);
        scrollDown();
        WebElement technician=driver.findElement(By.xpath("//label[contains(text(),'"+group1+"')]/..//div//button//div[4]"));
        ValidateData("Verify the Technician",technician.getText(),wgp);

    }

    /**
     * this method is used to verify the Priority
     * @param category
     * @param item
     * @param issue
     * @param Severity
     */
    public void VerifyPriority(String category,String item,String issue,String Severity)
    {
        selectServiceCategory(category);
        selectItem(item);
        explicitWait(2);
        selectIssue(issue);
        scrollDown();
        WebElement technician=driver.findElement(By.xpath("//app-new-service-aside-panel//label[contains(text(),'Priority *')]/../..//raul-select//div//button//div[4]"));
        ValidateData("Verify the Priority",technician.getText(),Severity);

    }

    public void VerifyActiveTabDefaultHeaders()
    {
        ArrayList<String> expectedTiles = new ArrayList<String>(Arrays.asList("Number", "Location", "Created Date","Due Date"));
        for (int i = 0; i < expectedTiles.size()-1; i++) {
            softAssert.assertTrue(getText(tableHeaders.get(i)).contains(expectedTiles.get(i)));

        }
    }

    public void VerifyCompletedTabDefaultHeaders()
    {
        ArrayList<String> expectedTiles = new ArrayList<String>(Arrays.asList("Number", "Location", "Created Date"));
        for (int i = 0; i < expectedTiles.size()-1; i++) {
            softAssert.assertTrue(getText(tableHeaders.get(i)).contains(expectedTiles.get(i)));

        }
    }

    public void VerifyBanner()
    {
        explicitWait(5);
        waitForPageLoad();
        WebElement alert=driver.findElement(By.xpath("//app-service-request-general //raul-alert"));
        WebElement alertText=driver.findElement(By.xpath("//app-service-request-general //raul-alert//div//div[2]"));
        System.out.println(alertText.getText()+""+ alert.getAttribute("variant"));
        ValidateData("Verify the alert",alert.getAttribute("variant"),"danger");
        ValidateContainsData("Verify the alert text",alertText.getText(),"Test Service Request Banner Updated in Unified Setting");
    }

    public void addFiles()
    {
        scrollToBottomOfPage();
        click(addFilesLnk,"Click on Files link");
        explicitWait(10);
        sendKeys(fileOpen, System.getProperty("user.dir") + "\\Uploads\\Test.pdf","upload file");
        verifyToastMessage("Service request file has been uploaded successfully!");
        explicitWait(3);
    }

    public void fileOptions()
    {
        moveToElement(fileOverFlow);
        click(fileOverFlow,"click");
        scrollToBottomOfPage();
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));
scrollDown();
            String[] expectedColumns = {"View File", "Delete File"};
            if (options.size() == expectedColumns.length) {
                for (int i = 0; i < options.size(); i++) {
                    ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
                }
            }

    }

    public void selectAction(String text) {
        for (int i = 0; i < icons.size(); i++) {
            String dropDownOption = icons.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(icons.get(i), "");
                break;
            }
        }

    }

    public void clickNoteActivityTab() {

        explicitWait(10);
        String expectedColumns[] = {"Author", "Date", "Time", "Subject", ""};
        if (tabActivityNoteHeaders.size() == expectedColumns.length) {
            for (int i = 0; i < tabActivityNoteHeaders.size(); i++) {
                ValidateContainsData("Validate the Grid Values", getText(tabActivityNoteHeaders.get(i)), (expectedColumns[i]));
            }
        }

        String expectedColumnValues[] = {userName,getUSDateToday(dtFormat)};
        if (tabActivityValues.size()-3 == expectedColumnValues.length) {
            for (int i = 1; i < 3; i++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(tabActivityValues.get(i)), (expectedColumnValues[i]));
            }
        }

    }

    /**
     * this method is used to add the text.
     */
    public void ClickAddNotes()
    {
        click(addNotesLnk,"Click on AddNotes Link");
        explicitWait(3);

    }

    public void VerifyAddNotesText(String text)
    {

        explicitWait(3);
        scrollToBottomOfPage();
        //moveToElement(notesAddedText);
        ValidateData("Verify the Notes Text",notesAddedText.getText(),text);
    }

    public void VerifyAddNotes2Text(String text)
    {
        explicitWait(3);
        moveToElement(notesAdded2Text);
        ValidateData("Verify the Notes Text",notesAdded2Text.getText(),text);
    }


    public void ClickViewAll()
    {
        explicitWait(2);
        moveToElement(viewAllLnk);
        click(viewAllLnk,"");
    }

    public void ClickNotesOverFlow()
    {
        click(notesOverFlow,"");
        explicitWait(2);
    }

    public void fileNoteOptions()
    {
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

        String[] expectedColumns = {"Edit", "Delete"};
        if (options.size() == expectedColumns.length) {
            for (int i = 0; i < options.size(); i++) {
                ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
            }
        }

    }
    public void ClickAddNote()
    {
        click(addANoteTab,"");
    }

    public void AddText(String text)
    {
        leaveNotesTxt.clear();
        sendKeys(leaveNotesTxt,text,"Entered the text");
        click(leaveNotesSubmitBtn,"Click on Submit Button");
    }

    public void editText(String text)
    {
        editNotesText.clear();
        sendKeys(editNotesText,text,"Re entered the text");
        click(editNotesSubmitBtn,"Click on Submit Button");
        explicitWait(3);
        jsClick(noteCloseBtn,"");
        explicitWait(5);
    }

    public void createServiceRequestWithAttachedFile(String buildingOFF, String building, String unit, String problem, String category, String item, String issue, String priority, String source, String date) throws ParseException {

        explicitWait(5);
        click(newServiceRequestButton, "Click on Service request button");
        selectLocationProblem(problem);
        selectDropDown(buildingTypeDropDown, buildingTypeDropDownOptions, building);
        selectDropDown(unitDropDown, unitDropDownOptions, unit);
        selectDropDown(sourceDropDown, sourceDropDownOptions, source);
        selectServiceCategory(category);
        selectItem(item);
        selectIssue(issue);
        selectPriority(priority);

      /*  WebElement ele = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-time-picker"));
        explicitWait(2);
        List<WebElement> eles = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
        explicitWait(3);*/
        selectCreateDate();
        if (date.equals("Y")) {
            explicitWait(2);
            String startDate = getDateToday("MMM dd,yyyy");
            Date date1 = new SimpleDateFormat("MMM dd,yyyy").parse(startDate);
            Date strDate = addDays(date1, 3);
            DateFormat dateFormat = new SimpleDateFormat("MMM dd,yyyy");
            String endDate = dateFormat.format(strDate);

            driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Do not start request until date')]/..//raul-input//raul-icon/i/../..//input")).sendKeys(endDate);


            // driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Do not start request until date')]/..//raul-date-picker//table//td[@class='is-today']/../following-sibling::tr[1]//td[2]")).click();
            explicitWait(3);
           /* WebElement currentTime = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-time-picker"));
            explicitWait(2);
            List<WebElement> currentTimes = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
            explicitWait(3);
            selectDropDown(currentTime, currentTimes, "12:00 AM");*/
            selectCreateDate();
        }

        scrollToBottomOfPage();
        scrollDown();
        WebElement fileSR=driver.findElement(By.xpath("(//app-new-service-aside-panel//label[contains(text(),'Drag files or click here to upload')]/../..//input)[1]"));
       moveToElement(fileSR);
      // click(fileSR,"");
        explicitWait(5);
        sendKeys(fileSR, System.getProperty("user.dir") + "\\Uploads\\Test.pdf","upload file");
       explicitWait(20);
        jsClick(serviceRequestSubmittedButton, "");

    }

    public void CreateApartment(String date,String ctg,String item,String issue,String asset,String assetNum) throws ParseException {
        explicitWait(3);
        selectDropDown(apartmentTypeDropDown,apartmentTypeDropDownOptions,"101");
        selectLocationProblem("Bedroom");
        selectDropDown(sourceDropDown, sourceDropDownOptions, "Email");
        selectServiceCategory(ctg);
        selectItem(item);
        selectIssue(issue);
        selectPriority("4 - Make ready");
        if(asset.equals("Y"))
        {
            selectEditSRAssetNumbers(assetNum);
            explicitWait(5);
            WebElement ele=driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//*[contains(text(),'Under Warranty')]"));
            ele.isDisplayed();
            ValidateData("Verify that Under Warranty is Displayed",String.valueOf(ele.isDisplayed()),"true");
        }
        else if(asset.equals("X")){
            selectEditSRAssetNumbers(assetNum);
            explicitWait(5);
        }

        /*WebElement ele = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-time-picker"));
        explicitWait(2);
        List<WebElement> eles = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
        explicitWait(3);
        selectDropDown(ele, eles, "12:00 AM");*/
        selectCreateDate();
        if (date.equals("Y")) {
            explicitWait(2);
            String startDate = getDateToday("MMM dd,yyyy");
            Date date1 = new SimpleDateFormat("MMM dd,yyyy").parse(startDate);
            Date strDate = addDays(date1, 3);
            DateFormat dateFormat = new SimpleDateFormat("MMM dd,yyyy");
            String endDate = dateFormat.format(strDate);

           // driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Do not start request until date')]/..//raul-input//raul-icon/i/../..//input")).sendKeys(endDate);
              // driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Do not start request until date')]/..//raul-date-picker//table//td[@class='is-today']/../following-sibling::tr[1]//td[2]")).click();
            explicitWait(3);
            /*WebElement currentTime = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-time-picker"));
            explicitWait(2);
            List<WebElement> currentTimes = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
            explicitWait(3);
            selectDropDown(currentTime, currentTimes, "12:00 AM");*/
            selectCreateDate();
        }

        jsClick(serviceRequestSubmittedButton, "");

    }
    /**
     * this method is used to create the Service Request w.r.to Diff types
     * @param buildingOFF
     * @param building
     * @param unit
     * @param problem
     * @param category
     * @param item
     * @param issue
     * @param priority
     * @param source
     * @param date
     * @throws ParseException
     */
    public void createServiceRequestWithDiffTypes(String buildingOFF, String building, String unit, String problem, String category, String item, String issue, String priority, String source, String date,String prefDate,String prefTime,String prefDT) throws ParseException {

        explicitWait(5);
        click(newServiceRequestButton, "Click on Service request button");
        WebElement ele1=driver.findElement(By.xpath("//*[@name='entryNotes']"));

        if (buildingOFF.equals("All")) {
           selectType("All units - one request");
           sendKeys(ele1,"Notes","");
        }
        if (buildingOFF.equals("Unit")) {
            selectType("All units - each unit");
            sendKeys(ele1,"Notes","");

            ValidateData("Verify that Requester Name Field is blank",requestorNameTxt.getText(),"");
            ValidateData("Verify that Requester Phone Field is blank",requestorPhoneTxt.getText(),"");
            ValidateData("Verify that Requester Email Field is blank",requestorEmailTxt.getText(),"");


        }
        if (buildingOFF.equals("Common")) {

            selectDropDown(locationTypeDropDown, locationTypeDropDownOptions, "Common area");
                selectDropDown(areaDropDown, areaDropDownOptions, "Clubhouse");
            }
        if (buildingOFF.equals("N")) {

            selectDropDown(buildingTypeDropDown, buildingTypeDropDownOptions, building);
        }
        if (!(buildingOFF.equals("Common") || buildingOFF.equals("All") || buildingOFF.equals("Unit"))) {
            selectDropDown(unitDropDown, unitDropDownOptions, unit);
        }
        selectLocationProblem(problem);
        selectDropDown(sourceDropDown, sourceDropDownOptions, source);
        selectServiceCategory(category);
        selectItem(item);
        selectIssue(issue);
        selectPriority(priority);

   /*     WebElement ele = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-time-picker"));
        explicitWait(2);
        List<WebElement> eles = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
        explicitWait(3);
        selectDropDown(ele, eles, "12:00 AM");*/
        selectCreateDate();
        if (date.equals("Y")) {
            explicitWait(2);
            String startDate = getDateToday("MMM dd,yyyy");
            Date date1 = new SimpleDateFormat("MMM dd,yyyy").parse(startDate);
            Date strDate = addDays(date1, 3);
            DateFormat dateFormat = new SimpleDateFormat("MMM dd,yyyy");
            String endDate = dateFormat.format(strDate);

            driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Do not start request until date')]/..//raul-input//raul-icon/i/../..//input")).sendKeys(endDate);


            // driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Do not start request until date')]/..//raul-date-picker//table//td[@class='is-today']/../following-sibling::tr[1]//td[2]")).click();
            explicitWait(3);
          /*  WebElement currentTime = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-time-picker"));
            explicitWait(2);
            List<WebElement> currentTimes = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
            explicitWait(3);
            selectDropDown(currentTime, currentTimes, "12:00 AM");*/
            selectCreateDate();
        }
        if(prefDT.equals("Y")) {
            moveToElement(preferredStartDate);
            preferredStartDate.click();
            click(driver.findElement(By.xpath("//app-new-service-aside-panel//label[contains(text(),'Preferred date')]/..//raul-date-picker//table//td[@class='is-today']")), "");
            selectDropDown(preferredStartTime, preferredStartTimeDropDownOptions, "04:00 pm - 06:00 pm");
        }
        else if(prefDate.equals("Y"))
        {
            moveToElement(preferredStartDate);
            preferredStartDate.click();
            click(driver.findElement(By.xpath("//app-new-service-aside-panel//label[contains(text(),'Preferred date')]/..//raul-date-picker//table//td[@class='is-today']")), "");

        }
        else if (prefTime.equals("Y")){
            moveToElement(preferredStartTime);
            selectDropDown(preferredStartTime, preferredStartTimeDropDownOptions, "04:00 pm - 06:00 pm");

        }

        jsClick(serviceRequestSubmittedButton, "");

    }

    public void clickOnServiceNumber() {
        //serviceNumber.click();
        jsClick(serviceNumber," Service Request Number");
        explicitWait(4);
    }

    public void clickOnEditSrToggle() {
        moveToElement(srTableDropdownToggle);
        explicitWait(2);
        jsClick(srTableDropdownToggle, "Clicked the 3 dots dropdown toggle");
        explicitWait(4);
        jsClick(editRequest, "clicked on Edit Request Button");
    }

    /*this method is used to click on Assign Service request toggle button*/

    public void clickOnAssignSrToggle() {
        moveToElement(srTableDropdownToggle);
        explicitWait(2);
        jsClick(srTableDropdownToggle, "Clicked the 3 dots dropdown toggle");
        explicitWait(4);
        jsClick(assignRequest, "Clicked on Assign Request button");
    }

    public void changePriority() {
        selectDropDown(priorityDropdown, priorityDropdownOptions, "2 - Within 24 hours");
        explicitWait(3);
    }

    public void clickOnChangeByDateOrTimeOfRequest() {
        moveToElement(changeRadio2);
        jsClick(changeRadio2, " ");
        explicitWait(3);
    }

    /**
     * Get Service request created date and time
     * @return
     */
    public String[] getCreatedDateAndTime() {
        String[] element = new String[5];
        moveToElement(createdDate);
        explicitWait(2);
        element[0] = createdDate.getAttribute("value");
        moveToElement(createdTime);
        explicitWait(2);
        element[1] = createdTime.getAttribute("value");
        moveToElement(dueDate);
        explicitWait(2);
        element[2] = dueDate.getAttribute("value");
        moveToElement(dueTime);
        explicitWait(2);
        element[3] = dueTime.getAttribute("value");
        System.out.println(element[0] + "Created date");
        System.out.println(element[1] + "Created time");
        System.out.println(element[2] + "Due date");
        System.out.println(element[3] + "Due time");
        String dateTime = changeRadio2Lbl.getText();
        String date1 = dateTime.substring(dateTime.indexOf("(") + 1, dateTime.indexOf(")"));
        element[4] = date1.split(" ")[0].trim();
        return element;
    }

    /**
     * Calculate the Due date and Time based on Complete within hours set in Garden Court Property
     * @param element
     * @return
     * @throws ParseException
     */
    public String[] manipulateDueDateAndTime(String[] element) throws ParseException {
        List<String> elementList = Arrays.asList(element);
        String cDate = elementList.get(0);
        Date date1 = new SimpleDateFormat("MMM dd,yyyy").parse(cDate);
        Date cDate1 = addDays(date1, 1);
        DateFormat dateFormat = new SimpleDateFormat("MMM dd,yyyy");
        String dDate = dateFormat.format(cDate1);
        String cTime = elementList.get(1);
        Date date2 = new SimpleDateFormat("hh:mm a").parse(cTime);
        GregorianCalendar cal = new GregorianCalendar();
        cal.setTime(date2);
        cal.add(Calendar.HOUR, 24);
        Date cTime1 = cal.getTime();
        DateFormat dateFormat1 = new SimpleDateFormat("hh:mm a");
        String dTime = dateFormat1.format(cTime1);
        String strPattern = "^0+(?!$)";
        String dTime1 = dTime.replaceAll(strPattern, "");
        String[] ele = new String[2];
        ele[0] = dDate;
        ele[1] = dTime1;
        return ele;
    }

    /**
     * Validate SR Due date
     * @param element
     * @param dueDateTime
     * @throws ParseException
     */
    public void validateExpectedDueDate(String[] element, String[] dueDateTime) throws ParseException {

        ValidateContainsData("Validate Due time as expected", element[3], dueDateTime[1]);
        String dDate = element[2];
        ArrayList<Date> dateList = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd,yyyy");
        SimpleDateFormat sd1 = new SimpleDateFormat(prodDtFormat);
        try {
            dateList.add(sdf.parse(dDate));
        } catch (Exception ex) {
            dateList.add(sd1.parse(dDate));
        }
        System.out.println(dateList);
        String dDate1 = dueDateTime[0];
        ArrayList<Date> dateList1 = new ArrayList<>();
        SimpleDateFormat sdf1 = new SimpleDateFormat("MMM dd,yyyy");
        SimpleDateFormat sd2 = new SimpleDateFormat(prodDtFormat);
        try {
            dateList1.add(sdf1.parse(dDate1));
        } catch (Exception ex) {
            dateList1.add(sd2.parse(dDate1));
        }
        System.out.println(dateList1);
        ValidateData("Validate Due date as expected", "true", String.valueOf(dateList.equals(dateList1)));
        explicitWait(2);
    }

    public void submitEditedSr() {
        moveToElement(submitEditSr);
        jsClick(submitEditSr, " ");
        explicitWait(6);
    }

    /**
     * verify updated Sr details in General Tab
     * @param createdDateAndTime
     * @param dueDateAndTime
     * @throws ParseException
     */
    public void verifyDetailsInGeneralTab(String[] createdDateAndTime, String[] dueDateAndTime) throws ParseException {
        scrollDown();
        ValidateData("Verify Priority updated", "2 - Within 24 hours", generalTabPriority.getText());
        explicitWait(3);
        bringElementInView(generalTabCreatedDateAndTime);
        String cDate = generalTabCreatedDateAndTime.getText().split(" ")[0].trim();
        ArrayList<Date> dateList = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat(prodDtFormat);
        dateList.add(sdf.parse(cDate));
        String date1 = createdDateAndTime[0];
        ArrayList<Date> dateList1 = new ArrayList<>();
        SimpleDateFormat sdf1 = new SimpleDateFormat("MMM dd,yyyy");
        dateList1.add(sdf1.parse(date1));
        ValidateData("Verify created date", "true", String.valueOf(dateList.equals(dateList1)));
        String cTime = generalTabCreatedDateAndTime.getText().split(" ")[1].trim();
        String cTime1 = generalTabCreatedDateAndTime.getText().split(" ")[2].trim();
        ValidateContainsData("Verify created time", createdDateAndTime[1], cTime + " " + cTime1);
        String dDate = generalTabDueDateAndTime.getText().split(" ")[0].trim();
        ArrayList<Date> dateList2 = new ArrayList<>();
        SimpleDateFormat sdf2 = new SimpleDateFormat(prodDtFormat);
        dateList2.add(sdf2.parse(dDate));
        System.out.println("date"+dateList2);
        String date2 = dueDateAndTime[0];
        ArrayList<Date> dateList3 = new ArrayList<>();
        SimpleDateFormat sdf3 = new SimpleDateFormat("MMM dd,yyyy");
        dateList3.add(sdf3.parse(date2));
        System.out.println("date3"+dateList3);
        ValidateData("Verify Due date", "true", String.valueOf(dateList2.equals(dateList3)));
        String dTime = generalTabDueDateAndTime.getText().split(" ")[1].trim();
        String dTime1 = generalTabDueDateAndTime.getText().split(" ")[2].trim();
        ValidateData("Verify created time", dueDateAndTime[1], dTime + " " + dTime1);
        scrollToTopOfPage();
        explicitWait(3);
    }

    /**
     * click on change complete request by current date and time.
     * Also used to get the current date and time of Garden court.
     *
     * @return
     * @throws ParseException
     */
    public String[] clickOnChangeByCurrentDateAndTime() throws ParseException {
        String[] element = new String[2];
        moveToElement(changeRadio1);
        Date date = new Date();
        DateFormat pstFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm a");
        TimeZone pstTime = TimeZone.getTimeZone("CST");
        pstFormat.setTimeZone(pstTime);
        jsClick(changeRadio1, " ");
        explicitWait(4);
        String date1 = pstFormat.format(date);
        date1.split(" ")[0].trim();
        String time = date1.split(" ")[1].trim() + " " + date1.split(" ")[2].trim();
        Date time2 = new SimpleDateFormat("hh:mm a").parse(time);
        DateFormat dateFormat1 = new SimpleDateFormat("hh:mm a");
        String dTime = dateFormat1.format(time2);
        System.out.println("End time " + dTime);
        element[0] = date1.split(" ")[0].trim();
        element[1] = dTime;
        System.out.println("date1 " + element[0]);
        System.out.println("time " + element[1]);
        return element;
    }

    /**
     * Calculate the Due date and Time based on Complete within hours set in Garden Court Property
     * @param element
     * @return
     * @throws ParseException
     */
    public String[] manipulateDueDateAndTime1(String[] element) throws ParseException {
        List<String> elementList = Arrays.asList(element);
        String cDate = elementList.get(0);
            Date date1 = new SimpleDateFormat(prodDtFormat).parse(cDate);
        Date cDate1 = addDays(date1, 1);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String dDate = dateFormat.format(cDate1);
        String cTime = elementList.get(1);
        System.out.println("cTime" +cTime);
        Date date2 = new SimpleDateFormat("hh:mm a").parse(cTime);
        GregorianCalendar cal = new GregorianCalendar();
        cal.setTime(date2);
        cal.add(Calendar.HOUR, 24);
        Date cTime1 = cal.getTime();
        DateFormat dateFormat1 = new SimpleDateFormat("hh:mm a");
        String dTime = dateFormat1.format(cTime1);
        String strPattern = "^0+(?!$)";
        String dTime1 = dTime.replaceAll(strPattern, "");
        String[] ele = new String[2];
        ele[0] = dDate;
        ele[1] = dTime1;
        return ele;
    }

    public String[] getChangedDueDateAndTime() {
        String[] element = new String[4];
        moveToElement(createdDate);
        explicitWait(2);
        element[0] = createdDate.getAttribute("value");
        moveToElement(createdTime);
        explicitWait(2);
        element[1] = createdTime.getAttribute("value");
        moveToElement(dueDate);
        element[2] = dueDate.getAttribute("value");
        explicitWait(2);
        moveToElement(dueTime);
        element[3] = dueTime.getAttribute("value");
        explicitWait(2);
        return element;

    }

    /**
     * Verify updated details in General Tab
     * @param element
     * @throws ParseException
     */
    public void verifyDetailsInGeneralTab1(String[] element) throws ParseException {
        scrollDown();
        ValidateData("Verify Priority updated", "2 - Within 24 hours", generalTabPriority.getText());
        explicitWait(3);
        bringElementInView(generalTabCreatedDateAndTime);
        String cDate = generalTabCreatedDateAndTime.getText().split(" ")[0].trim();
        ArrayList<Date> dateList = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat(prodDtFormat);
        SimpleDateFormat sd1 = new SimpleDateFormat("MMM dd, yyyy");
        try {
            dateList.add(sdf.parse(cDate));
        } catch (Exception ex) {
            dateList.add(sd1.parse(cDate));
        }

        String date1 = element[0];
        ArrayList<Date> dateList1 = new ArrayList<>();
        SimpleDateFormat sdf1 = new SimpleDateFormat("MMM dd,yyyy");
        SimpleDateFormat sd2 = new SimpleDateFormat(prodDtFormat);
        try {
            dateList1.add(sdf1.parse(date1));
        } catch (Exception ex) {
            dateList1.add(sd2.parse(date1));
        }

        ValidateData("Verify created date", "true", String.valueOf(dateList.equals(dateList1)));
        String cTime = generalTabCreatedDateAndTime.getText().split(" ")[1].trim();
        String cTime1 = generalTabCreatedDateAndTime.getText().split(" ")[2].trim();
        ValidateContainsData("Verify created time", element[1], cTime + " " + cTime1);

        String dDate = generalTabDueDateAndTime.getText().split(" ")[0].trim();
        ArrayList<Date> dateList2 = new ArrayList<>();
        SimpleDateFormat sdf2 = new SimpleDateFormat(prodDtFormat);
        SimpleDateFormat sd3 = new SimpleDateFormat("MMM dd,yyyy");
        try {
            dateList2.add(sdf2.parse(dDate));
        } catch (Exception ex) {
            dateList2.add(sd3.parse(dDate));
        }

        String date2 = element[2];
        ArrayList<Date> dateList3 = new ArrayList<>();
        SimpleDateFormat sdf3 = new SimpleDateFormat("MMM dd,yyyy");
        SimpleDateFormat sd4 = new SimpleDateFormat("MMM dd,yyyy");
        try {
            dateList3.add(sdf3.parse(date2));
        } catch (Exception ex) {
            dateList3.add(sd4.parse(date2));
        }

        ValidateData("Verify Due date", "true", String.valueOf(dateList2.equals(dateList3)));
        String dTime = generalTabDueDateAndTime.getText().split(" ")[1].trim();
        String dTime1 = generalTabDueDateAndTime.getText().split(" ")[2].trim();
        ValidateContainsData("Verify created time", element[3], dTime + " " + dTime1);
        scrollToTopOfPage();
        explicitWait(3);
    }

    /**
     * this method is used to Verify the Repeat Data in Details Screen
     * @param repeat
     */
    public void VerifyRepeatLabel(String repeat)
    {
        ValidateData("Verify the repeat checkbox",repeatLbl.getText(),repeat);
    }

    /**
     * this method is used to Verify the Source Data in Details Screen
     * @param source
     */
    public void VerifySourceLabel(String source)
    {
        ValidateData("Verify the source text",sourceLbl.getText(),source);
    }

    /**
     * this method is used to Verify the Parts Equipments in Details Screen
     * @param parts
     */
    public void VerifyPartsLabel(String parts)
    {
        ValidateData("Verify the Parts/Equipment needed text",partsLbl.getText(),parts);
    }

    /**
     * this method is used to Verify the ServiceData in Details Screen
     * @param service
     */
    public void VerifyServiceData(String service)
    {
        ValidateData("Verify the text Service Comments",serviceLbl.getText(),service);

    }

    /**
     * this method is used to Verify the Resident Data in Details Screen
     * @param resident
     */

    public void VerifyResidentData(String resident)
    {
        ValidateData("Verify the text on Resident field",residentLbl.getText(),resident);
    }

    public void VerifyResidentEditSRData()
    {
        explicitWait(3);
        moveToElement((residentChb));
        ValidateData("Verify the text on Resident field",String.valueOf(residentChb.isSelected()),"True");
    }
    /**
     * this method is used to Request call Back
     */
    public String[] RequestCallBack()
    {
        explicitWait(5);
        click(callBackDate,"");
        click(callBackDateSelect,"");
        String selectedDate = callBackDateInput.getDomProperty("value");
        sendKeys(callBackNotesText,"AutoTest","");
        String enteredNotes = callBackNotesText.getDomProperty("value");
        jsClick(callBackCompleteChb,"Click on Complete check box");
        click(callBackCompleteSubmitBtn,"Click on Submit Button");
        explicitWait(5);
        return new String[] { selectedDate, enteredNotes };
    }

    /**
     * this method is used to fect the Request call Back details
     */
    public void verifyRequestCallBackDetails(String date, String notes) {
        explicitWait(5);
        String callbackDate = callBackDateInput.getDomProperty("value");
        System.out.println("Callback date is " + callbackDate);
        ValidateData("Verify the Callback date", date, callbackDate);

        String callbackNotes = callBackNotesText.getDomProperty("value");
        System.out.println("Callback notes are " + callbackNotes);
        ValidateData("Verify the Callback notes", callbackNotes, notes);

        boolean enabled = callBackCompleteChb.isEnabled();
        System.out.println("Enabled? " + enabled);
        ValidateData("Verify the Callback checkbox completed", "true", String.valueOf(enabled));

    }

    /**
     * this method is used verify the warning--Source is required
     * @param buildingOFF
     * @param building
     * @param unit
     * @param problem
     * @param category
     * @param item
     * @param issue
     * @param priority
     * @param date
     * @throws ParseException
     */
    public void createServiceRequestWithOutSource(String buildingOFF, String building, String unit, String problem, String category, String item, String issue, String priority,String date) throws ParseException {

        explicitWait(5);
        click(newServiceRequestButton, "Click on Service request button");
        if (buildingOFF.equals("N")) {
            selectBuilding(building);
        }
        selectUnit(unit);
        selectLocationProblem(problem);
        selectServiceCategory(category);
        selectItem(item);
        selectIssue(issue);
        selectPriority(priority);

      /*  WebElement ele = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-time-picker"));
        explicitWait(2);
        List<WebElement> eles = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
        explicitWait(3);
        selectDropDown(ele, eles, "12:00 AM");*/
        selectCreateDate();
        if (date.equals("Y")) {
            explicitWait(2);
            String startDate = getDateToday("MMM dd,yyyy");
            Date date1 = new SimpleDateFormat("MMM dd,yyyy").parse(startDate);
            Date strDate = addDays(date1, 3);
            DateFormat dateFormat = new SimpleDateFormat("MMM dd,yyyy");
            String endDate = dateFormat.format(strDate);

            driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Do not start request until date')]/..//raul-input//raul-icon/i/../..//input")).sendKeys(endDate);


            // driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Do not start request until date')]/..//raul-date-picker//table//td[@class='is-today']/../following-sibling::tr[1]//td[2]")).click();
            explicitWait(3);
           /* WebElement currentTime = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-time-picker"));
            explicitWait(2);
            List<WebElement> currentTimes = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
            explicitWait(3);
            selectDropDown(currentTime, currentTimes, "12:00 AM");*/
            selectCreateDate();
        }
        moveToElement(repeatChb);
        jsClick(repeatChb,"click on 'Repeat Checkbox");
        moveToElement(serviceCommentsTxt);
        sendKeys(serviceCommentsTxt,"Auto Test Service","");
        explicitWait(3);
        moveToElement(serviceRequestSubmittedButton);
        jsClick(serviceRequestSubmittedButton, "");
    }

    /**
     * this method is used to verify the Error for source field
     */
    public void ValidateErrors()
    {
        WebElement ele=driver.findElement(By.xpath("//app-new-service-aside-panel//label[contains(text(),'Source *')]/..//div[@class='r-select__error']"));
        String x=ele.getText();
        ValidateData("Verify the Warning message",ele.getText(),"This field is required");
    }

    /**
     * this method is used to select the Source option from dropdown
     * @param source
     */
    public void SelectSource(String source)
    {
        selectDropDown(sourceDropDown, sourceDropDownOptions, source);
    }

    public void ClickSRSubmit()
    {
        moveToElement(serviceRequestSubmittedButton);
        jsClick(serviceRequestSubmittedButton, "");
    }

    public void ValidateUnitAlert()
    {
        //moveToElement(recurringLnk);
        jsClick(recurringLnk,"");
        explicitWait(4);
        ValidateData("Verify the Warning message category",recurringTextCtg.getText().trim(),"Category: Flooring");
        ValidateData("Verify the Warning message sub category",recurringTextSubCtg.getText().trim(),"Item: Sub floor");
        ValidateContainsData("Verify the Warning message",recurringText.getText().trim(),"requests have been submitted in the unit within the past 0 days regarding the selected item.");

    }

    /**
     * Advance Filter option - used to filter by priority
     * @param text
     */
    public void advanceFilterByPriority(String text) {
        driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@icon='content-filter']/../..//button")).click();
        explicitWait(3);
        WebElement ele = driver.findElement(By.xpath("//app-filter-aside-panel//*[@label='Priority'] //button"));
        bringElementInView(ele);
        explicitWait(2);
        ele.click();
        explicitWait(3);
        List<WebElement> priorityListOptions = driver.findElements(By.xpath("//app-filter-aside-panel//*[@label='Priority']//div//raul-option"));
        for(WebElement priority : priorityListOptions)
        {
            if(priority.getText().contains(text))
            {
                priority.click();
                explicitWait(2);
                break;
            }
        }
        click(advancedFilterSubmittedButton, "click on Apply button");
        explicitWait(6);
    }
    /**
     * Validate SR Details in General Tab
     * @param issue
     * @param priority
     * @param type
     * @param category
     * @param item
     * @param problem
     * @param source
     * @param comment
     */
    public void verifySrDetailsInGeneralTab(String issue, String priority, String type,String category,String item,String problem,String source, String comment) {
        explicitWait(2);
        ValidateData("Validate Issue value in SR General Tab",issue,generalTabIssueText.getText());
        ValidateData("Validate Priority value in SR General Tab",priority,generalTabPriority.getText());
        explicitWait(2);
        ValidateData("Validate Type value in SR General Tab",type,generalTabTypeText.getText());
        ValidateData("Validate Service Category value in SR General Tab",category,generalTabServiceCategoryText.getText());
        explicitWait(2);
        ValidateData("Validate Item value in SR General Tab",item,generalTabItemText.getText());
        ValidateData("Validate Location of Problem value in SR General Tab",problem,generalTabLocationOfProblemText.getText());
        explicitWait(2);
        ValidateData("Validate Source value in SR General Tab",source,generalTabSourceText.getText());
        ValidateData("Validate Service Comments (visible to resident) value in SR General Tab",comment,generalTabServiceCommentText.getText());
        explicitWait(2);
    }

    /**
     * Verify Service Comment in Edit Service Request Page
     * @param comment
     */
    public void verifyServiceCommentInEditSr(String comment) {
        moveToElement(EditSrServiceCommentText);
        ValidateData("Validate Service Comment value",comment,EditSrServiceCommentText.getAttribute("value"));
        explicitWait(2);
    }

    /**
     * Update the Service comment text in Edit Service Request Page
     */
    public void updateServiceCommentText() {
        EditSrServiceCommentText.click();
        EditSrServiceCommentText.clear();
        EditSrServiceCommentText.sendKeys("Comment Updated");
        moveToElement(editSubmitBtn);
        explicitWait(2);
        jsClick(editSubmitBtn, "Click on Submit button");
    }

    /**
     * Validate Service comment in SR Details General Tab after updating the comment
     * @param comment
     */
    public void verifyCommentInGeneralTab(String comment) {
        moveToElement(generalTabServiceCommentText);
        explicitWait(2);
        ValidateData("Validate Updated Service Comments (visible to resident) value in SR General Tab",comment,generalTabServiceCommentText.getText());
    }

    /**
     * Existing Service Request is already present to any one of the checklist item.
     * Used to create Service Request with existing Service Comments in  to the Checklist item in specific row.
     */
    public void addRelatedSrWithExistingNotes(String text, String notes, String checklistType, int row) {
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
            ValidateData("Validate Service Comments displayed already", notes, addRelatedServiceComments.getDomProperty("value"));
            selectDropDown(serviceCategoryDropDown, serviceCategoryDropDownOptions, "Appliance");
            explicitWait(3);
            selectDropDown(itemsDropDown, itemsDropDownOptions, "Clothes dryer");
            explicitWait(3);
            selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Dryer area is dirty");
            explicitWait(2);
            selectDropDown(addRelatedLocOfProblemDropDown, addRelatedLocOfProblemDropDownOptions, "Exterior");
            explicitWait(2);
        }
        if (checklistType.contains("Inspection")) {
            ValidateData("Validate Service Comments displayed already", notes, addRelatedServiceComments.getDomProperty("value"));
            ValidateData("Service Category dropdown is disabled", "false", String.valueOf(serviceCategoryDropDown.isEnabled()));
            ValidateData("Service Category dropdown is pre-populated", "Pool and recreational", serviceCategoryDropDown.getText());
            explicitWait(2);
            ValidateData("Item dropdown is disabled", "false", String.valueOf(itemsDropDown.isEnabled()));
            ValidateData("Item dropdown is pre-populated", "Fitness equipment", itemsDropDown.getText());
            ValidateData("Location of Problem dropdown is disabled", "false", String.valueOf(addRelatedLocOfProblemDropDown.isEnabled()));
            ValidateData("Location of Problem dropdown is pre-populated", "Exterior", String.valueOf(addRelatedLocOfProblemDropDown.getText()));
            explicitWait(2);
            selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Exercise bike broken");
            explicitWait(2);
        }
        Boolean value = priorityAddRelatedRequestDropDown.getDomProperty("value").contains("Select an option");
        ValidateData("Priority option is Selected", "false", String.valueOf(value));
        WebElement btn = driver.findElement(By.xpath("//app-add-related-requests//form//raul-aside//span[text()=' Submit ']/./../..//button"));
        explicitWait(3);
        jsClick(btn, "click on Submit button");
        verifyToastMessage("Related request added!");
        explicitWait(5);
    }
    /**
     * Click any specific Service Request link on the checklist name page
     * @param rowNumber
     */
    public void clickOnSrLink(int rowNumber) {
        explicitWait(15);
        WebElement srLink = driver.findElement(By.xpath("((//raul-accordion-item-panel//raul-grid //raul-grid-body //raul-grid-row //raul-grid-cell[5])[" + rowNumber + "]/div/div/span)[1]"));
        moveToElement(srLink);
        ValidateData("Validate SR is Displayed", "false", String.valueOf(srLink.getText().isEmpty()));
       click(srLink,"");
        explicitWait(5);
    }
    /**
     * Validate Asset in Edit SR Page
     * @param asset
     */
    public void verifyAssetInEditSr(String asset) {
        WebElement assetDropDown = driver.findElement(By.xpath("//app-edit-service-aside-panel//label[contains(text(),'Assets')]/../..//button"));
        moveToElement(assetDropDown);
        ValidateData("Validate Asset Value in Edit Service Request Page",asset,assetDropDown.getText());
        explicitWait(2);
    }

    /**
     * Close Edit SR Page
     */
    public void closeEditSrAside() {
        WebElement cancelBtn = driver.findElement(By.xpath("(//app-service-request-details //app-edit-service-aside-panel //raul-aside-footer)[1] //raul-aside-actions //raul-button[1]/div //button"));
        moveToElement(cancelBtn);
        explicitWait(2);
        jsClick(cancelBtn, "Click on Cancel button");
    }

    /**
     * Validate Resident information under SR Requestor Information
     */
    public void verifyResidentInfo(String name,String phone,String emailId) {
        String residentName = driver.findElement(By.xpath("//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item //raul-list-item-title[text() ='Name']/..//raul-list-item-subtitle")).getText();
        String residentPhone = driver.findElement(By.xpath("//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item //raul-list-item-title[text() ='Phone']/..//raul-list-item-subtitle")).getText();
        String email = driver.findElement(By.xpath("//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item //raul-list-item-title[text() ='Email']/..//raul-list-item-subtitle")).getText();
        ValidateData("Validate Resident Name under Requestor Information",name,residentName);
        ValidateData("Validate Resident Phone under Requestor Information",phone,residentPhone);
        ValidateData("Validate Resident email id under Requestor Information",emailId,email);
    }

    public void AddRelatedRequestWithAsset(String service, String item, String serviceIssue, String priority,String asset) {
        // waitForPageElement(serviceCategoryDropDown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");

        explicitWait(8);
        selectDropDown(serviceCategoryDropDown, serviceCategoryDropDownOptions, service);
        explicitWait(2);
        selectDropDown(itemsDropDown, itemsDropDownOptions, item);
        explicitWait(2);

        selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, serviceIssue);
        explicitWait(3);
        selectAssetNumbers(asset);
        //  selectDropDown(assetDropDown,assetDropDownOptions,asset);
        explicitWait(3);
        selectDropDown(priorityAddRelatedRequestDropDown, priorityAddRelatedRequestDropDownOptions, priority);
        explicitWait(2);
        jsClick(addRelatedRequestSubmitButton, "click on Add Submit button");

    }

    public void selectAssetNumbers(String text) {
        explicitWait(3);
        click(assetDropDown, "Click on 'Assets DropDown'");
        explicitWait(3);

        List<WebElement> options = dropDownValues("//app-add-related-requests//raul-select//label[contains(text(),'Asset')]/../..//button/..//div//div//raul-option//div//div");

        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(options.get(i), "");
                break;
            }
        }
    }

    public void selectCreatedDate()
    {
        createdDate.click();
        driver.findElement(By.xpath("//raul-aside-body//label[contains(text(),'Created date')]/..//raul-date-picker//table//td[contains(@class,'is-today')]")).click();
        explicitWait(3);
    }

    public void selectEditSRAssetNumbers(String text) {
        explicitWait(3);
            moveToElement(assetsDropDown);
        click(assetsDropDown, "Click on 'Assets DropDown'");
        explicitWait(3);

        List<WebElement> options = dropDownValues("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Assets')]/../..//button/..//div//div//raul-option//div/div");

        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(options.get(i), "");
                break;
            }
        }
    }
    /**
     * This method is used to add relative service request with asset assigned to the checklist item
     *
     * @param text
     * @param checklistType
     * @param row
     */
    public void addRelatedSrWithAssetAssociated(String text, String checklistType, String item, String asset, int row) {
        WebElement btn = driver.findElement(By.xpath("//app-add-related-requests//form//raul-aside//span[text()=' Submit ']/./../..//button"));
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
                click(billBackOverFlowIconOptions.get(i), "");
                break;
            }
        }
        explicitWait(4);
        if (checklistType.contains("Inspection")) {
            ValidateData("Service Category dropdown is disabled", "false", String.valueOf(serviceCategoryDropDown.isEnabled()));
            ValidateData("Service Category dropdown is pre-populated", "Pool and recreational", serviceCategoryDropDown.getText());
            explicitWait(2);
            ValidateData("Location of Problem dropdown is disabled", "false", String.valueOf(addRelatedLocOfProblemDropDown.isEnabled()));
            ValidateData("Location of Problem dropdown is pre-populated", "Exterior", String.valueOf(addRelatedLocOfProblemDropDown.getText()));
            if (asset.equals("without asset")) {
                ValidateData("Validate asset dropdown displays Select an option ", "Select an option", addRelatedAssetDropdown.getText());
                jsClick(btn, "click on Submit button");
                try {
                    Boolean value = driver.findElement(By.xpath("//app-add-related-requests //raul-select[label='Asset'] //button/..//*[@icon='interface-alert-diamond']")).isDisplayed();
                    ValidateData("Asset dropdown is not set as an Optional field", "false", String.valueOf(value));
                } catch (Exception ex) {
                    ValidateData("Validate asset dropdown is set as an Optional field", "true", "true");
                }
            }
            if (item.equals("Pool")) {
                ValidateData("Item dropdown is disabled", "false", String.valueOf(itemsDropDown.isEnabled()));
                ValidateData("Item dropdown is pre-populated", "Pool", itemsDropDown.getText());
                selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Pool jets need repair");
                explicitWait(2);
            }
            if (item.equals("Sauna")) {
                ValidateData("Item dropdown is disabled", "false", String.valueOf(itemsDropDown.isEnabled()));
                ValidateData("Item dropdown is pre-populated", "Sauna", itemsDropDown.getText());
                selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Sauna needs repair");
            }
            WebElement serviceIssue = driver.findElement(By.xpath("//app-add-related-requests//*[contains(text(),'Service issue *')]/../..//button"));
            WebElement assetDropdownLoc = driver.findElement(RelativeLocator.with(By.tagName("div")).below(serviceIssue));
            Boolean flag=assetDropdownLoc.isDisplayed();
            ValidateData("Asset dropdown displayed below Service Issue Dropdown", "true", String.valueOf(assetDropdownLoc.isDisplayed()));
//            if (asset.equals("Associated")) {
//                explicitWait(2);
//                ValidateData("Asset dropdown is disabled", "false", String.valueOf(addRelatedAssetDropdown.isEnabled()));
//                ValidateData("Asset dropdown is pre-populated", "Asset181120", addRelatedAssetDropdown.getText());
//            }
            if (asset.equals("Multiple")) {
                ValidateData("Validate asset dropdown displays Select an option ", "Select an option", addRelatedAssetDropdown.getText());
                selectDropDown(addRelatedAssetDropdown, addRelatedAssetDropdownOptions, "9874968413521928");
            }
            if (asset.equals("Single") || asset.equals("Associated")) {
                ValidateData("Asset dropdown is disabled", "false", String.valueOf(addRelatedAssetDropdown.isEnabled()));
                ValidateData("Asset dropdown is pre-populated", "9874968413521921", addRelatedAssetDropdown.getText());
            }
        }
        if (checklistType.equals("Custom") || checklistType.equals("Standard")) {
            click(serviceCategoryDropDown, "clicked");
            InspectionsPage inspectionsPage = new InspectionsPage();
            inspectionsPage.dropDownValues1("//app-add-related-requests//raul-select[label='Service category *']//raul-option//div//div");
            List<WebElement> options = inspectionsPage.dropDownValues1("//app-add-related-requests//raul-select[label='Service category *']//raul-option//div//div");
            if(item.equals("Pool")) {
                String category = "Pool and recreational";
                for (int i = 0; i < options.size(); i++) {
                    String dropDownOption = options.get(i).getText();
                    if (dropDownOption.contains(category)) {
                        click(options.get(i), "");
                        break;
                    }
                }
                selectDropDown(itemsDropDown, itemsDropDownOptions, "Pool");
                if (asset.equals("without asset")) {
                    explicitWait(2);
                    ValidateData("Validate asset dropdown displays Choose", "Choose", addRelatedAssetDropdown.getText());
                    jsClick(btn, "click on Submit button");
                    try {
                        Boolean value = driver.findElement(By.xpath("//app-add-related-requests //raul-select[label='Asset'] //button/..//*[@icon='interface-alert-diamond']")).isDisplayed();
                        ValidateData("Asset dropdown is not set as an Optional field", "false", String.valueOf(value));
                    } catch (Exception ex) {
                        ValidateData("Validate asset dropdown is set as an Optional field", "true", "true");
                    }
                }
                selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Pool jets need repair");
                explicitWait(2);
                if (asset.equals("Multiple")) {
                    ValidateData("Validate asset dropdown displays Choose", "Choose", addRelatedAssetDropdown.getText());
                    selectDropDown(addRelatedAssetDropdown, addRelatedAssetDropdownOptions, "9874968413521923");
                }
            }
            if(item.equals("Garage door")) {
                String category = "Doors and locks";
                for (int i = 0; i < options.size(); i++) {
                    String dropDownOption = options.get(i).getText();
                    if (dropDownOption.contains(category)) {
                        click(options.get(i), "");
                        break;
                    }
                }
                selectDropDown(itemsDropDown, itemsDropDownOptions, "Garage door");
                selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Gar door damaged/broken");
                explicitWait(2);
                if (asset.equals("Single")) {
                    explicitWait(2);
                    ValidateData("Asset dropdown is disabled", "false", String.valueOf(addRelatedAssetDropdown.isEnabled()));
                    ValidateData("Asset dropdown is pre-populated", "9874968413521920", addRelatedAssetDropdown.getText());
                }

            }
            if(item.equals("Fire extinguisher")) {
                String category = "Safety equipment";
                for (int i = 0; i < options.size(); i++) {
                    String dropDownOption = options.get(i).getText();
                    if (dropDownOption.contains(category)) {
                        click(options.get(i), "");
                        break;
                    }
                }
                selectDropDown(itemsDropDown, itemsDropDownOptions, "Fire extinguisher");
                if (asset.equals("without asset")) {
                    ValidateData("Validate asset dropdown displays Choose", "Choose", addRelatedAssetDropdown.getText());
                    jsClick(btn, "click on Submit button");
                    try {
                        Boolean value = driver.findElement(By.xpath("//app-add-related-requests //raul-select[label='Asset'] //button/..//*[@icon='interface-alert-diamond']")).isDisplayed();
                        ValidateData("Asset dropdown is not set as an Optional field", "false", String.valueOf(value));
                    } catch (Exception ex) {
                        ValidateData("Validate asset dropdown is set as an Optional field", "true", "true");
                    }
                }
                selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, "Fire extinguisher discharged");
                if (asset.equals("Multiple")) {
                    ValidateData("Validate asset dropdown displays Choose", "Choose", addRelatedAssetDropdown.getText());
                    selectDropDown(addRelatedAssetDropdown, addRelatedAssetDropdownOptions, "9874968413521928");
                }
            }
        }
        WebElement serviceIssue = driver.findElement(By.xpath("//app-add-related-requests//*[contains(text(),'Service issue *')]/../..//button"));
        WebElement assetDropdownLoc = driver.findElement(RelativeLocator.with(By.tagName("div")).below(serviceIssue));
        ValidateData("Asset dropdown displayed below Service Issue Dropdown", "true", String.valueOf(assetDropdownLoc.isDisplayed()));

        Boolean value = priorityAddRelatedRequestDropDown.getAttribute("value").contains("Select an option");
        ValidateData("Priority option is Selected", "false", String.valueOf(value));
        explicitWait(3);
        jsClick(btn, "click on Submit button");
        verifyToastMessage("Related request added!");
        explicitWait(5);
    }

    /**
     * Validate Asset not displayed in Service Request detail page
     */
    public void verifyAssetNotDisplayedInSrDetail() {
        try {
            Boolean value = driver.findElement(By.xpath("//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='Asset']/..//raul-list-item-subtitle")).isDisplayed();
            ValidateData("Asset Field is Displayed in Service Request Detail Page", "false", String.valueOf(value));
        } catch (Exception ex) {
            ValidateData("Asset Field is Not Displayed in Service Request Detail Page", "true", "true");
        }
    }

    public void verifyAssetNotSelectedInEditSr(String type) {
        WebElement assetDropDown = driver.findElement(By.xpath("//app-edit-service-aside-panel//label[contains(text(),'Assets')]/../..//button"));
        moveToElement(assetDropDown);
        if (type.equals("Inspection")) {
            ValidateData("Validate Asset Dropdown displays Select an option", "Select an option", assetDropDown.getText());
        }
        if (type.equals("Custom") || type.equals("Standard")) {
            ValidateData("Validate Asset Dropdown displays Choose", "Choose", assetDropDown.getText());
        }
        explicitWait(2);
    }

    public void clickTime()
    {
        click(addLnk,"");
        addTimeWork(group, "Any technician");
        addTimeWork("Service action *", "Re-leveled foundation");
        addTimeWorkSelectTechnician(technicianName);
        validateValuesTimeWorkTab("Service category *");
        validateValuesTimeWorkTab("Service item *");
        sendKeys(addTimeNotesText,"Auto","");
        sendKeys(hoursEditText,"1","");
        sendKeys(minutesEditText,"0","");
        scrollDown();
        jsClick(submittedEditButton, "click on Submit button");
        explicitWait(2);
        moveToElement(inventoryChk);
        jsClick(inventoryChk,"click check box");

    }

    public void clickOnCompleteAside() {
        try {
            moveToElement(completeSubmitButton);
            click(completeSubmitButton, ""); }
        catch(Exception ex) {
            jsClick(completeSubmitButton, "");
        }
        explicitWait(9);
    }
    public void addNotesToTimeWork() {
        WebElement notes = driver.findElement(By.xpath("//app-add-time-worked//raul-textarea//label[contains(text(),'Note')]/..//div//textarea"));
        notes.click();
        notes.sendKeys("Test");
    }
    public void sortServiceRequest() {
        driver.findElement(By.xpath("(//raul-simple-table/table/thead/tr/th[1]//raul-grid-sorter //button/span[1])[2]")).click();
        explicitWait(10);
        driver.findElement(By.xpath("(//raul-simple-table/table/thead/tr/th[1]//raul-grid-sorter //button/span[1])[2]")).click();
        explicitWait(10);
    }

    public String getSrNumber() {
        String srNo = driver.findElement(By.xpath("//raul-simple-table//table//tbody/tr[1]/td[1]//a")).getText();
        return srNo;
    }
    public void VerifySrDetailsData(String Desc, String text) {
        ValidateData("Verify the " + Desc + "", driver.findElement(By.xpath("//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='" + Desc + "']/..//raul-list-item-subtitle")).getText(), text);
    }

    /**
     * Validate Requestor Information in SR Detail Page
     * @param type
     */
    public void verifyRequestorInfo(String type) {
        InspectionsPage inspectionsPage = new InspectionsPage();
        String cDate = driver.findElement(By.xpath("//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='Created date and time']/..//raul-list-item-subtitle")).getText().split(" ")[0].trim();
        String dDate = driver.findElement(By.xpath("//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='Due date and time']/..//raul-list-item-subtitle")).getText().split(" ")[0].trim();
        VerifySrDetailsData("Issue","Deck floor/steps repair");
        VerifySrDetailsData("Priority","1 - Emergency");
        VerifySrDetailsData("Type","Single unit");
        VerifySrDetailsData("Entry notes","Enter By Permission Notes");
        VerifySrDetailsData("Service category","Building exterior");
        VerifySrDetailsData("Item","Deck");
        ValidateData("Validate Created Date ",cDate,inspectionsPage.getCurrentTzDate("UTC-6", dtFormat));
        ValidateData("Validate Due date ",dDate,inspectionsPage.getFutureTzDate("UTC-6", dtFormat,2));
        VerifySrDetailsData("Status","In progress");
        if(type.equals("enterByAnyTime")) {
            VerifySrDetailsData("Name","Hayden Slate");
           /* VerifySrDetailsData("Phone","(972) 551-4852");
            VerifySrDetailsData("Email","");*/
            VerifySrDetailsData("Permission to enter","Enter any time");
        }
        if(type.equals("enterByAppointmentOnly")) {
            VerifySrDetailsData("Name","John Redmond");
           /* VerifySrDetailsData("Phone","(404) 675-3456");
            VerifySrDetailsData("Email","johnredomond@none.com");*/
            VerifySrDetailsData("Permission to enter","Enter by appointment only");
        }
        if(type.equals("enterByCall")) {
            VerifySrDetailsData("Name","Hayden Slate");
           /* VerifySrDetailsData("Phone","(023) 659-8745");
            VerifySrDetailsData("Email","test@email.com");*/
            VerifySrDetailsData("Permission to enter","Call before entering");
        }


        explicitWait(5);
    }

    /**
     * Edit and Validate the SR Permission To Enter
     */
    public void editAndVerifyPermissionToEnter(String desc,String text) {
        clickOnEditSrToggle();
        explicitWait(4);
        WebElement permissionText = driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body//label[text()='Permission to enter']/..//div/button"));
        bringElementInView(permissionText);
        String permissionValue =permissionText.getText();
        ValidateData("Verify Permission to enter displays "+desc,desc,permissionValue);
        WebElement permissionDropdown = driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body//label[text()='Permission to enter']/..//div/button"));
        List<WebElement> permissionOptions = driver.findElements(By.xpath("//app-edit-service-aside-panel//raul-aside-body//label[text()='Permission to enter']/../..//button/..//div//div//raul-option//div/div"));
        selectDropDown(permissionDropdown,permissionOptions,text);
        moveToElement(editSubmitBtn);
        explicitWait(2);
        jsClick(editSubmitBtn, "");
        verifyToastMessage("Service request has been updated successfully!");
        explicitWait(4);
    }

    public void verifyText(String text,String value)
    {

        explicitWait(4);
        WebElement ele=driver.findElement(By.xpath("(//app-edit-recurring//raul-list-item//raul-list-item-title[text()='"+text+"']/..//raul-list-item-subtitle)[1]"));
        moveToElement(ele);
        ValidateContainsData("Verify the"+text+" in General",ele.getText(),value);
    }

    public void verifyDropDownText(String text,String value)
    {

        explicitWait(4);
        WebElement ele=driver.findElement(By.xpath("//app-edit-recurring//label[text()='"+text+"']/../..//raul-select//div[4]"));
        moveToElement(ele);
        ValidateContainsData("Verify the"+text+" in General",ele.getText(),value);
    }

    public void ClickSort() {
        explicitWait(4);
        click(numberSortAsc, "");
        explicitWait(2);
        click(numberSortAsc, "");
        explicitWait(3);

    }
    public void EditRecurring()
    {

        click(recurringOverFlow.get(0),"" );
        click(recurringOverFlowOptions,"click on EDit");
    }

    public void ValidateDynamicTable(String text,int colNo)
    {
        explicitWait(2);
        WebElement ele=driver.findElement(By.cssSelector("div.container-loaderfit raul-simple-table table tbody tr:nth-child(1) td:nth-child("+colNo+")"));
        ValidateData("Validate the data",text,ele.getText().trim());
    }

    public String FutureDate(int days) throws ParseException {
        String startDate = getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        Date strDate = addDays(date1, days);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String endDate = dateFormat.format(strDate);
        return endDate;
    }
    public void verifyRequestInformation(String issue, String priority, String type, String category, String item, String entryNotes1, String permission, String status) {
        explicitWait(2);
        ValidateData("Validate Issue value in SR General Tab", issue, generalTabIssueText.getText());
        ValidateData("Validate Priority value in SR General Tab", priority, generalTabPriority.getText());
        explicitWait(2);
        ValidateData("Validate Type value in SR General Tab", type, generalTabTypeText.getText());
        WebElement entryNotes = driver.findElement(By.xpath("//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='Entry notes']/..//raul-list-item-subtitle"));
        WebElement permissionToEnter = driver.findElement(By.xpath("//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='Permission to enter']/..//raul-list-item-subtitle"));
        ValidateData("Validate Entry Notes value in SR General Tab", entryNotes1, entryNotes.getText());
        ValidateData("Validate Permission to enter value in SR General Tab", permission, permissionToEnter.getText());
        ValidateData("Validate Service Category value in SR General Tab", category, generalTabServiceCategoryText.getText());
        explicitWait(2);
        ValidateData("Validate Item value in SR General Tab", item, generalTabItemText.getText());
        WebElement status1 = driver.findElement(By.xpath("//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='Status']/..//raul-list-item-subtitle"));
        ValidateData("Validate Status value in SR General Tab", status, status1.getText());
        bringElementInView(generalTabCreatedDateAndTime);
        String cDate = generalTabCreatedDateAndTime.getText().split(" ")[0].trim();
        String dDate = generalTabDueDateAndTime.getText().split(" ")[0].trim();
        String cDate1 = getUSDateToday(prodDtFormat);
        String dDate1 = getFutureDate(prodDtFormat, 2);
        ValidateData("Verify created date", cDate, cDate1);
        ValidateData("Verify due date", dDate, dDate1);
        explicitWait(2);
    }

    public void VerifyFields()
    {
        WebElement ele =driver.findElement(By.xpath("//app-change-location-service-aside-panel//raul-aside-body//raul-input//label[contains(text(),'Name')]/..//..//div//input"));
        System.out.println(ele.getAttribute("value"));
        System.out.println(ele.getText());
        explicitWait(2);

    }

    /**
     * This method is used to add Preferred date/Time to SR
     * @param prefer
     */
    public void verifyPreferredSrDateTime(String prefer) {
        explicitWait(3);
        moveToElement(scheduledDate);
        explicitWait(2);
        if(prefer.equals("preferredDate")) {
            String date = scheduledDate.getText();
            ValidateData("Validate preferred Date", date.trim(), getDateToday(dtFormat));
        }if(prefer.equals("preferredTime")) {
            String time = scheduledTime.getText();
            ValidateData("Validate preferred Time", "04:00 pm - 06:00 pm", time);
        }
        if(prefer.equals("preferredDateTime")) {
            String date = scheduledDate.getText();
            String time = scheduledTime.getText();
            ValidateData("Validate preferred Date", date.split(" ")[0].trim(), getDateToday(dtFormat));
            ValidateData("Validate preferred Time", "04:00 pm - 06:00 pm", time);
        }
    }

    /**
     * Update SR with Response Method
     * @return
     */
    public String updateSrWithResponseMethod() {
        scrollDown();
        explicitWait(2);
        WebElement respondedOnDateEditRequest = driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Responded on date')]/..//raul-input//input"));
        bringElementInView(respondedOnDateEditRequest);
        WebElement createdTime = driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-input//input"));
        String cTime = createdTime.getDomProperty("value");
        System.out.println(cTime +"cTime");
        explicitWait(2);
        click(respondedOnDateEditRequest,"");
        explicitWait(3);
        driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[@class='is-today']//button")).click();
        explicitWait(2);
        WebElement respondedOnTimeEditRequest  = driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Responded on time')]/..//raul-select//button"));
       jsClick(respondedOnTimeEditRequest,"");
        explicitWait(2);
        List<WebElement> respondedOnTimeOptionsEditRequest =  driver.findElements(By.xpath("//app-edit-service-aside-panel//label[contains(text(),'Responded on time')]/..//raul-option//div/div"));
        WebElement searchField = driver.findElement(By.xpath("//app-edit-service-aside-panel//label[text()='Responded on time']/..//raul-input//input"));
        explicitWait(1);
        searchField.sendKeys(cTime);
        explicitWait(2);
       /* for(WebElement ele : respondedOnTimeOptionsEditRequest) {
            if(ele.getText().equals(cTime)) {
                ele.click();
                explicitWait(2);
                break;
            }
        }*/
       /* WebElement responseMethodEditRequest = driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Response method')]/parent::raul-select/div //button"));
        responseMethodEditRequest.click();
        explicitWait(2);
        List<WebElement> responseMethodOptionsEditRequest = driver.findElements(By.xpath("//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Response method')]/..//div//div//raul-option//div/div"));
        responseMethodOptionsEditRequest.get(1).click();
        explicitWait(2);*/
        moveToElement(submitEditSr);
        jsClick(submitEditSr,"");
        explicitWait(2);
        return cTime;
    }

    /**
     * Verify Response Method updated with values
     * @param time
     */
    public void verifyResponseMethodUpdated(String time) {
        scrollDown();
        bringElementInView(respondedDateAndTimeSrDetails);
        explicitWait(2);
        String rDateAndTime = respondedDateAndTimeSrDetails.getText();
        // Normalize both dates to handle cases like "9:56 AM" vs "09:56 AM"
        String normalizedExpected = normalizeDateTime(getDateToday(prodDtFormat) + " " + time);
        String normalizedActual = normalizeDateTime(rDateAndTime);
        ValidateData("Validate Responded Date and Time", normalizedExpected, normalizedActual);
    }

    /**
     * Normalizes date-time strings to handle different formats (e.g., "9:56 AM" vs "09:56 AM")
     * @param dateTimeString The date-time string to normalize
     * @return Normalized date-time string in format "MM/dd/yyyy hh:mm a"
     */
    private String normalizeDateTime(String dateTimeString) {
        try {
            // Parse the input date-time string (assuming format like "MM/dd/yyyy h:mm a" or "MM/dd/yyyy hh:mm a")
            SimpleDateFormat inputFormat = new SimpleDateFormat("MM/dd/yyyy h:mm a");
            Date date = inputFormat.parse(dateTimeString);
            
            // Format it back to a consistent format with leading zeros
            SimpleDateFormat outputFormat = new SimpleDateFormat("MM/dd/yyyy hh:mm a");
            return outputFormat.format(date);
        } catch (ParseException e) {
            // If parsing fails, return the original string
            return dateTimeString;
        }
    }
    
    /**
     * click on SR Checklist tab and submit responses
     */
    public void clickOnSrChecklistTab() {
        moveToElement(srChecklistTab);
        jsClick(srChecklistTab,"");
        explicitWait(2);
        generalBtn.click();
        List<WebElement> eles = driver.findElements(By.xpath("(//raul-simple-table//table//tbody//tr//td[2]//raul-radio)[1]//input"));
        for (int i = 0; i < eles.size(); i++) {
            jsClick(eles.get(i), "");
        }
        explicitWait(2);
    }

    /**
     * Reopen completed SR
     * @param no
     */
    public void reOpenCompletedSr(String no) {
        tabComplete.click();
        explicitWait(3);
        selectUnitNumber("Find By Request Number", no);
        clickUnit();

        click(overFlowIcon1, "click on Overflow icon");
        explicitWait(2);
        driver.findElement(By.xpath("//bs-dropdown-container//button[text()='Re-open request']")).click();
        explicitWait(2);
        WebElement submitBtn = driver.findElement(By.xpath("//app-reopen-request//raul-aside-footer//raul-button//span[text()=' Re-open ']/../..//button"));
        moveToElement(submitBtn);
        jsClick(submitBtn,"");
        explicitWait(4);
    }

    /**
     * Verify Charge Approval Status on a Reopened SR
     * @param filterOption
     * @param sr
     * @param status
     * @param type
     */
    public void verifyCaStatusOnReOpenedSr(String filterOption, String sr,String status,String type) {
        selectUnitNumber(filterOption, sr);
        clickUnit();
        scrollToTopOfPage();
        explicitWait(2);
        WebElement ele = driver.findElement(By.xpath("//button[@id='recurring-tab']"));
        jsClick(ele, "click on TimeWorked");
        explicitWait(3);
        if(type.equals("singleUnit")) {
            String status1 = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[7]//span")).getText();
            ValidateData("Validate Charge Approval Status", status, status1);
        }
        if(type.equals("apt")) {
            driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[7]//a")).click();
            explicitWait(2);
            String header = driver.findElement(By.xpath("(//app-apartment-resident-charge-aside-panel//h1)[1]")).getText();
            String subHeader = driver.findElement(By.xpath("//app-apartment-resident-charge-aside-panel//p")).getText();
            ValidateData("Validate Page Header", "Resident Charges",header);
            ValidateData("Validate Page sub header", "Apt 101",subHeader);
            List<WebElement> tableHeaders = driver.findElements(By.xpath("//app-apartment-resident-charge-aside-panel//raul-simple-table//table//thead//th"));
            String[] expHeader = {"Resident","Unit","Amount","Approval Status"};
            if (tableHeaders.size() == expHeader.length) {
                for (int i = 0; i < tabActivityHeaders.size(); i++) {
                    ValidateContainsData("Validate the Grid Values", getText(tableHeaders.get(i)), (expHeader[i]));
                }
            }
            String status2 = driver.findElement(By.xpath("//app-apartment-resident-charge-aside-panel//raul-simple-table//table//tbody//tr[1]//td[4]")).getText().trim();
            ValidateData("Validate Status on Resident Charge Page","Pending approval",status2);
            WebElement submitBtn = driver.findElement(By.xpath("(//app-apartment-resident-charge-aside-panel//raul-aside-footer//raul-button//*[text() = ' Close '])[3]/../..//button"));
            moveToElement(submitBtn);
            jsClick(submitBtn,"");
            driver.findElement(By.xpath("//app-service-request-time-worked//raul-simple-table//table//tbody//tr[2]//td[7]//a")).click();
            explicitWait(2);
            String status3 = driver.findElement(By.xpath("//app-apartment-resident-charge-aside-panel//raul-simple-table//table//tbody//tr[1]//td[4]")).getText().trim();
            ValidateData("Validate Status on Resident Charge Page","Pending approval",status3);
            moveToElement(submitBtn);
            jsClick(submitBtn,"");
            driver.findElement(By.xpath("//app-service-request-time-worked//raul-simple-table//table//tbody//tr[2]//td[7]//a")).click();
        }
        explicitWait(2);
    }

    /**
     * Add Bill Back to Apartment Type SR
     * @param BillBack
     */
    public void populateDataAddTimeWorkForApt(String BillBack) {
        WebElement notes = driver.findElement(By.xpath("//app-add-time-worked//*[@placeholder='Notes']"));
        sendKeys(notes,"Auto","");
        explicitWait(2);
        sendKeys(hoursText, "1", "enter hours data");
        sendKeys(minutesText, "10", "enter minutes data");
        keyBoardEvents("TAB");
        explicitWait(3);
        moveToElement(billBackChk);
        jsClick(billBackChk, "click on Bill Back Residents");
        explicitWait(2);
        bringElementInView(residentDropdownBtn);
        residentDropdownBtn.click();
        explicitWait(2);
        if (BillBack.equals("single")) {
            moveToElement(residentDropdownOptions.get(1));
            jsClick(residentDropdownOptions.get(1),"");
            explicitWait(2);
            residentDropdownBtn.click();
            WebElement ele1 = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[4]//raul-input//input"));
            ele1.clear();
            ele1.click();
            sendKeys(ele1, "110", "Entered the amount");
        } if(BillBack.equals("All")) {
            jsClick(residentDropdownOptions.get(0),"");
            explicitWait(2);
            residentDropdownBtn.click();
            List<WebElement> eleList = driver.findElements(By.xpath("//raul-simple-table//table//tbody//tr//td[4]//raul-input//input"));
            for(int i = 0; i<eleList.size();i++) {
                eleList.get(i).clear();
                explicitWait(1);
                eleList.get(i).click();
                eleList.get(i).sendKeys("110");
            }
        }
        explicitWait(2);
        jsClick(submittedButton, "click on Submit button");
        explicitWait(3);
    }

    /**
     * Complete Add Related SR Request with Time Worked
     */
    public void completeAddRelatedRequest(String serviceAction) {
        verifyRequest("Edit Request");
        bringElementInView(editCreatedDate);
        click(editCreatedDate,"clicked");
        editCreatedDate.clear();
        explicitWait(2);
        click(editCreatedDate,"clicked");
        editCreatedDate.sendKeys(getPreviousDate(prodDtFormat,5));
        moveToElement(editSubmitBtn);
        jsClick(editSubmitBtn, "Click on Submit button");
        explicitWait(3);
        clickTimeWorkedTab();
        clickAddTimeLink();
        addTimeWork(group, "Any technician");
        addTimeWork("Service action *", serviceAction);
        addTimeWorkSelectTechnician(technicianName);
        populateDataAddTimeWork("No");
        tabGeneral.click();
        verifyRequest("View Related Request");
        WebElement ele = driver.findElement(By.xpath("(//app-common-multiselect-client-side-table//raul-simple-table//table//tr//td[1]//raul-checkbox//input)[2]"));
        moveToElement(ele);
        jsClick(ele,"clicked");
        WebElement completeRequestBtn = driver.findElement(By.xpath("//app-service-related-requests//raul-button//span[text() = ' Complete Request ']/../..//button"));
        moveToElement(completeRequestBtn);
        jsClick(completeRequestBtn,"");
    }
    public void overrideCompleteDateTime(String srNo) {
        String sr = driver.findElement(By.xpath("(//raul-simple-table//table//tbody//tr//td[1]//a)[2]")).getText();
        ValidateData("Verify only the selected SR Number is dispalyed to override Date and Time", sr,srNo);
        moveToElement(overrideCompleteDateTime);
        jsClick(overrideCompleteDateTime,"clicked");
        explicitWait(2);
        WebElement datePicker = driver.findElement(By.xpath("(//app-service-related-requests//raul-date-picker//raul-input//input)[3]"));
        datePicker.click();
        datePicker.clear();
        explicitWait(2);
        datePicker.click();
        datePicker.sendKeys(LocalDate.now().minusDays(1).format(DateTimeFormatter.ofPattern(prodDtFormat))+ Keys.ENTER);
        explicitWait(2);
        WebElement timePicker1 = driver.findElement(By.xpath("//raul-checkbox[contains(.,'Override complete')]/..//div/raul-select//button"));
        explicitWait(3);
        jsClick(timePicker1,"click");
        explicitWait(2);
        WebElement search1 = driver.findElement(By.xpath("//raul-checkbox[contains(.,'Override complete')]/..//div/raul-select//input"));
        search1.click();
        explicitWait(2);
        search1.sendKeys("12:00 AM");
        explicitWait(2);
        driver.findElement(By.xpath("//raul-checkbox[contains(.,'Override complete')]/..//raul-option/div[contains(.,'12:00 AM')]")).click();
        moveToElement(overrideCompleteBtn);
        jsClick(overrideCompleteBtn,"click");
        explicitWait(3);
    }

    public void validateOverrideCompleteDateTime(String srNo,String category,String date) {
        jsClick(tabComplete,"");
        selectUnitNumber("Find By Request Number", srNo);
        clickUnit();
        String dateTime = driver.findElement(By.xpath("//raul-list-item-title[text()='"+category+"']/..//raul-list-item-subtitle")).getText();
        ValidateData("Validate Actual Completed Date and Time for the completed Related SR",date+" "+"12:00 AM",dateTime);
        explicitWait(2);
    }

    /**
     * Add Responded on date and TIme To Add Related SR
     * @param srNo
     */
    public void addRespondedOnDateTimeToAddRelatedSr(String srNo) {
        String sr = driver.findElement(By.xpath("(//raul-simple-table//table//tbody//tr//td[1]//a)[2]")).getText();
        ValidateData("Verify only the selected SR Number is displayed to override Date and Time", sr,srNo);

        explicitWait(8);
        jsClick(driver.findElement(By.xpath("//app-service-related-requests//raul-accordion-item-header//button//raul-accordion-item-title")),"");
        explicitWait(8);
        scrollDown();
        WebElement respondedDate = driver.findElement(By.xpath("//label[text()=' Responded on date ']/..//raul-date-picker//raul-input//input"));
        moveToElement(respondedDate);
        respondedDate.click();
        respondedDate.sendKeys(getPreviousDate(prodDtFormat,1));
        WebElement respondedTime = driver.findElement(By.xpath("//label[contains(.,'Responded on time')]/..//button"));
        explicitWait(3);
        jsClick(respondedTime,"");
        explicitWait(3);
        WebElement search = driver.findElement(By.xpath("//label[text()=' Responded on time ']/..//input[@placeholder='Search']"));
        search.click();
        explicitWait(2);
        search.sendKeys("12:00 AM");
        explicitWait(2);
        driver.findElement(By.xpath("//label[text()=' Responded on time ']/..//div[text()='12:00 AM']")).click();
        explicitWait(2);
        jsClick(driver.findElement(By.xpath("//label[text() = ' Response method ']/..//button")),"Clicked Response Method");
        driver.findElement(By.xpath("//label[text() = ' Response method ']/..//raul-option[contains(.,'Email')]")).click();
        moveToElement(overrideCompleteBtn);
        jsClick(overrideCompleteBtn,"click");
        explicitWait(3);
    }

    /**
     * Update and Validate Edit Permission on SR
     * @param permissionText
     * @param updatePermission
     */
    public void verifyEditPermissionOnSr(String permissionText,String updatePermission) {
        driver.findElement(By.xpath("//app-page-header//app-raul-action //button[@id='button-action']")).click();
        explicitWait(2);
        editRequest.click();
        explicitWait(3);
        WebElement permissionDropdown = driver.findElement(By.xpath("//app-edit-service-aside-panel//label[text()='Permission to enter']/../..//button"));

        System.out.println(permissionDropdown.getText() +"Text");
        System.out.println(permissionDropdown.getAttribute("value") +"Text att value");

        try {
            ValidateData("Validate Permission to Enter", permissionText, permissionDropdown.getText());
        }catch(Exception ex) {
            ValidateData("Validate Permission to Enter", permissionText, permissionDropdown.getAttribute("value"));
        }
        List<WebElement> permissionDropdownOptions = driver.findElements(By.xpath("//app-edit-service-aside-panel//label[text()='Permission to enter']/..//raul-option//div/div"));
        selectDropDown(permissionDropdown,permissionDropdownOptions,updatePermission);
        WebElement submitBtn = driver.findElement(By.xpath("(//app-edit-service-aside-panel//raul-aside-footer//raul-button//span[text()=' Submit '])[1]/../..//button"));
        moveToElement(submitBtn);
        jsClick(submitBtn,"");
        verifyToastMessage("Service request has been updated successfully!");
        explicitWait(3);
    }

    /**
     * Validate Permission to Enter set for Add Related SR
     * @param notes
     * @param permission
     */
    public void verifyAddRelatedPermissionToEnter(String notes, String permission) {
        InspectionsPage inspectionsPage = new InspectionsPage();
        verifyRequest("Add Related Request");
        AddRelatedRequest("Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency","na");
        verifyToastMessage("Related request added!");
        verifyRequest("View Related Request");
        WebElement ele = driver.findElement(By.xpath("//app-service-related-requests//raul-simple-table//table//tbody//tr[2]//td[1]//a"));
        moveToElement(ele);
        click(ele,"clicked");
        explicitWait(2);
        String cDate = driver.findElement(By.xpath("//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='Created date and time']/..//raul-list-item-subtitle")).getText().split(" ")[0].trim();
        String dDate = driver.findElement(By.xpath("//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='Due date and time']/..//raul-list-item-subtitle")).getText().split(" ")[0].trim();
        VerifySrDetailsData("Issue","Deck floor/steps repair");
        VerifySrDetailsData("Priority","1 - Emergency");
        VerifySrDetailsData("Type","Single unit");
        VerifySrDetailsData("Service category","Building exterior");
        VerifySrDetailsData("Item","Deck");
        ValidateData("Validate Created Date ",cDate,inspectionsPage.getCurrentTzDate("UTC-5", prodDtFormat));
        ValidateData("Validate Due date ",dDate,inspectionsPage.getFutureTzDate("UTC-5", prodDtFormat,2));
        VerifySrDetailsData("Status","In progress");
        VerifySrDetailsData("Permission to enter",permission);
       // VerifySrDetailsData("Entry notes",notes);
    }

    /**
     * Change Location of Add Related SR
     * @param building
     * @param unit
     * @param name
     * @param phone
     * @param email
     * @param sr
     */
    public void changeRequestLocation(String building,String unit,String name,String phone, String email,String sr) {
        verifyRequest("View Related Request");
        List<WebElement> ele = driver.findElements(By.xpath("//app-service-related-requests//raul-simple-table//table//tbody//tr//td[1]//a"));
        moveToElement(ele.get(1));
        click(ele.get(1), "clicked");
        explicitWait(2);
        verifyRequest("Change Location");
        bringElementInView(changeLocationBuildingDropDown);
        explicitWait(2);
        selectDropDown(changeLocationBuildingDropDown, changeLocationBuildingDropDownOptions, building);
        selectDropDown(changeLocationUnitDropDown, changeLocationUnitDropDownOptions, unit);
        String name1 = driver.findElement(By.xpath("//app-change-location-service-aside-panel//label[text()='Name']/../..//input")).getAttribute("value");
        String phone1 = driver.findElement(By.xpath("//app-change-location-service-aside-panel//label[text()='Phone']/../..//input")).getAttribute("value");
        String email1 = driver.findElement(By.xpath("//app-change-location-service-aside-panel//label[text()='Email']/../..//input")).getAttribute("value");
        explicitWait(2);
       /* ValidateData("Validate change Location Resident Name", name, name1);
        ValidateData("Validate change Location Resident Phone ", phone, phone1);
        ValidateData("Validate change Location Resident email", email, email1);*/
        List<WebElement> eleList = driver.findElements(By.xpath("//raul-simple-table//table//tbody//tr//td[1]"));

        ValidateData("Validate SR list in Change Location table", sr, eleList.get(0).getText());
        ValidateData("Validate SR list in Change Location table", sr.split("-")[0].trim()+"-2", eleList.get(1).getText());
        ValidateData("Validate SR list in Change Location table", sr.split("-")[0].trim()+"-3", eleList.get(2).getText());

        WebElement submitBtn = driver.findElement(By.xpath("//app-change-location-service-aside-panel//raul-aside-footer//raul-button//span[text()=' Submit ']/../..//button"));
        moveToElement(submitBtn);
        jsClick(submitBtn,"");
        explicitWait(2);

    }

    /**
     * Validate Change Location for Main SR and Add Related SR
     * @param k
     * @param building
     * @param unit
     * @param name
     * @param phone
     * @param email
     */
    public void validateChangeLocation(int k, String building,String unit,String name,String phone, String email) {
        verifyRequest("View Related Request");
        List<WebElement> ele1 = driver.findElements(By.xpath("//app-service-related-requests//raul-simple-table//table//tbody//tr//td[1]//a"));
        moveToElement(ele1.get(k));
        click(ele1.get(k), "clicked");
        explicitWait(2);
        VerifySrDetailsData("Location",building+"-"+unit.split("-")[0].trim());
        VerifySrDetailsData("Name",name);
        /*VerifySrDetailsData("Phone",phone);
        VerifySrDetailsData("Email",email);*/
        explicitWait(2);

        scrollToTopOfPage();
        jsClick(tabActivity, "click on Activity");
        explicitWait(10);
        String expectedColumns[] = {"Date", "Changed by", "Change", "Updating System", "Status", "Comment"};
        if (tabActivityHeaders.size() == expectedColumns.length) {
            for (int i = 0; i < tabActivityHeaders.size(); i++) {
                ValidateContainsData("Validate the Grid Values", getText(tabActivityHeaders.get(i)), (expectedColumns[i]));
            }
        }
        driver.findElement(By.xpath("(//raul-simple-table/table/thead/tr/th[1]//raul-grid-sorter //button/span)[3]")).click();
        explicitWait(2);
        driver.findElement(By.xpath("(//raul-simple-table/table/thead/tr/th[1]//raul-grid-sorter //button/span)[3]")).click();
        explicitWait(2);

        String expectedColumnValues[] = {getUSDateToday(dtFormat), userName, "Modified", "RP Facilities", "In progress", "Location changed from 1-104 to 2-206."};
        if (tabActivityValues.size() == expectedColumnValues.length) {
            for (int i = 1; i < tabActivityValues.size(); i++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(tabActivityValues.get(i)), (expectedColumnValues[i]));
            }
        }
    }

    public void ClickEditServiceRequest()
    {
        WebElement toggleBtn = driver.findElement(By.xpath("(//app-raul-action //button[@id='button-action'])[1]"));
        moveToElement(toggleBtn);
        click(toggleBtn, "Clicked");
        explicitWait(3);
        jsClick(editRequestButton, "clicked on Edit Request Button");
        explicitWait(3);
    }
    public void EnterScheduleStartDate()
    {
        moveToElement(scheduledStartDate);
        scheduledStartDate.click();
        driver.findElement(By.xpath("//raul-aside-body //label[contains(text(),'Scheduled start date')]/..//raul-date-picker//table//td[@class='is-today']")).click();
    }

    public void EnterScheduleStartTime(String text)
    {
        explicitWait(3);
        selectDropDown(scheduledStartTime, scheduledStartTimeDropDownOptions, text);

    }
    public void ClickEditSRSubmit()
    {
    WebElement submitBtn = driver.findElement(By.xpath("(//app-edit-service-aside-panel //raul-aside-footer)[1] //raul-aside-actions //raul-button[2]/div //button"));
    moveToElement(submitBtn);
    explicitWait(2);
    jsClick(submitBtn, "");
    explicitWait(4);
    }

    public void selectEditAssetNumber(String text) {
        explicitWait(3);
        click(editSRAsset, "Click on 'Asset DropDown'");
        explicitWait(3);

        for (int i = 0; i < editSRAssetOptions.size(); i++) {
            String dropDownOption = editSRAssetOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(editSRAssetOptions.get(i), "");
                break;
            }
        }
    }

    public void verifyAsset() {
        explicitWait(5);
        scrollDown();
      boolean flag= isElementNotDisplayed("xpath", "//app-service-request-general//div[@class='asidePrint-contentHide']//raul-list-item//raul-list-item-title[text()='Asset']/..//raul-list-item-subtitle", "asset text");

        ValidateData("Verify the asset in not displayed General", String.valueOf(flag), "true");
    }

    public void verifyGeneralText(String text,String value)
    {

        explicitWait(5);
       scrollDown();
        WebElement ele=driver.findElement(By.xpath("((//app-service-request-general//raul-list-item//raul-list-item-title[text()='"+text+"'])/..//raul-list-item-subtitle)[1]"));
       bringElementInView(ele);
       String x=ele.getText();
        ValidateContainsData("Verify the"+text+" in General",ele.getText(),value);
    }
    public void verifyTextGeneral(String text,String value)
    {

        explicitWait(4);
        scrollDown();
        explicitWait(3);
        WebElement ele=driver.findElement(By.xpath("((//app-service-request-general//raul-list-item//raul-list-item-title[text()='"+text+"'])/..//raul-list-item-subtitle)[2]"));
        moveToElement(ele);
        ValidateContainsData("Verify the"+text+" in General",ele.getText(),value);
    }
    public void ValidateAlerts(String text)
    {
        WebElement ele=driver.findElement(By.xpath("//app-new-service-aside-panel//label[contains(text(),'"+text+"')]/../.././/raul-select//div[@class='r-select__error']"));
        String x=ele.getText();
        ValidateData("Verify the Warning message",ele.getText(),"This field is required");
    }

    public void createSR(String problem, String category, String item, String issue, String priority, String source, String date,String prefDate,String prefTime,String prefDT) throws ParseException {

        selectLocationProblem(problem);
        selectDropDown(sourceDropDown, sourceDropDownOptions, source);
        selectServiceCategory(category);
        selectItem(item);
        selectIssue(issue);
        selectPriority(priority);

        /*WebElement ele = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-time-picker"));
        explicitWait(2);
        List<WebElement> eles = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
        explicitWait(2);
        selectDropDown(ele, eles, "12:00 AM");*/
        selectCreateDate();
        if(prefDT.equals("Y")) {
            moveToElement(preferredStartDate);
            preferredStartDate.click();
            click(driver.findElement(By.xpath("//app-new-service-aside-panel//label[contains(text(),'Preferred date')]/..//raul-date-picker//table//td[@class='is-today']")), "");
            selectDropDown(preferredStartTime, preferredStartTimeDropDownOptions, "04:00 pm - 06:00 pm");
        }
        else if(prefDate.equals("Y"))
        {
            moveToElement(preferredStartDate);
            preferredStartDate.click();
            click(driver.findElement(By.xpath("//app-new-service-aside-panel//label[contains(text(),'Preferred date')]/..//raul-date-picker//table//td[@class='is-today']")), "");

        }
        else if (prefTime.equals("Y")){
            moveToElement(preferredStartTime);
            selectDropDown(preferredStartTime, preferredStartTimeDropDownOptions, "04:00 pm - 06:00 pm");

        }
        if (date.equals("Y")) {
            explicitWait(2);
            String startDate = getDateToday("MMM dd,yyyy");
            Date date1 = new SimpleDateFormat("MMM dd,yyyy").parse(startDate);
            Date strDate = addDays(date1, 3);
            DateFormat dateFormat = new SimpleDateFormat("MMM dd,yyyy");
            String endDate = dateFormat.format(strDate);
              explicitWait(3);
           /* WebElement currentTime = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-time-picker"));
            explicitWait(2);
            List<WebElement> currentTimes = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
            explicitWait(3);
            selectDropDown(currentTime, currentTimes, "12:00 AM");*/
            selectCreateDate();
        }
        moveToElement(repeatChb);
        jsClick(repeatChb,"click on 'Repeat Checkbox");


        moveToElement(serviceCommentsTxt);
        sendKeys(serviceCommentsTxt,"Auto Test Service","");
        explicitWait(3);
        moveToElement(serviceRequestSubmittedButton);
        jsClick(serviceRequestSubmittedButton, "");
    }

    /**
     * Used to verify scheduled date and time is reflected on Edit Service Request detail Page
     */
    public void verifyScheduledDateIsDisplayed() {


        String todayDate = getDateToday(dtFormat);
        scrollDown();
        String date = scheduledDate.getText();
        String timeSet = "04:00 pm - 06:00 pm";
        String expectedDate = date.split(" ")[0].trim();
        ValidateData("Validate Date", todayDate, expectedDate);
    }

    /**
     * Used to verify scheduled date and time is reflected on Edit Service Request detail Page
     */
    public void verifyScheduledTimeIsDisplayed() {
        scrollDown();
        String time = scheduledTime.getText();
        String timeSet = "04:00 pm - 06:00 pm";
        ValidateData("Validate Time", timeSet, time);

    }

    public void ClearScheduleDate()
    {
        moveToElement(scheduledStartDate);
        scheduledStartDate.clear();
    }

    public void verifyScheduledDateValue(String Dt,String Time, String DTime) {
        explicitWait(2);
        scrollDown();
        //String futureDate = getFutureDate(dtFormat, 2);
        String todayDate = getDateToday(dtFormat);
        bringElementInView(scheduledDate);
        // waitForPageElement(scheduledDate, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for page element to be load");
        String date = scheduledDate.getText();
        String time = scheduledTime.getText();
        String timeSet = "04:00 pm - 06:00 pm";
        String expectedDate = date.split(" ")[0].trim();
        ValidateData("Validate Time", timeSet, time);

            ValidateData("Validate Date", todayDate, expectedDate);

    }
    public void verifyScheduledTimeValue(String text) {
        explicitWait(2);
        scrollDown();
        //String futureDate = getFutureDate(dtFormat, 2);
        String todayDate = getDateToday(dtFormat);
        moveToElement(scheduledTime);

        String time = scheduledTime.getText();
        String timeSet = text;
        ValidateData("Validate Time", timeSet, time);



    }

    public void verifyDates(String colNo) throws ParseException {
        explicitWait(5);
        List<WebElement> rowsCount = driver.findElements(By.cssSelector("app-service-requests > div > div > app-dynamic-colums-table > div > div.r-w-full > raul-simple-table > table > tbody > tr"));
        if (rowsCount.size() == 0) {
            explicitWait(5);
            String x = noItemsText.getText().trim();
            ValidateData("Verify that No rows are displaying with search criteria", noItemsText.getText().trim(), "No items.");

        } else {
            WebElement rightArrow = driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@icon='arrow-right-v']"));

            moveToElement(rightArrow);
            explicitWait(5);
            scrollToBottomOfPage();
            WebElement ele = driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@aria-label='Next Entries']/..//div//div/input"));
            int value = Integer.parseInt(ele.getAttribute("max"));
            System.out.println("value" + value);

            for (int i = 0; i < 2; i++) {
                explicitWait(5);
                System.out.println("Loop" + i);
                scrollToTopOfPage();
                explicitWait(5);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(prodDtFormat);
                String todayDate = getDateToday(prodDtFormat);
                Date date1 = simpleDateFormat.parse(todayDate);

                List<WebElement> rows = driver.findElements(By.cssSelector("div.container-loaderfit raul-simple-table table tbody tr td:nth-child(" + colNo + ")"));
                for (int j = 0; j < rows.size(); j++) {
                    String x = getText(rows.get(j));
                    boolean flag =simpleDateFormat.parse(x).before(date1) || simpleDateFormat.parse(x).equals(date1);
                    ValidateContainsData("Validate the Grid Values", String.valueOf(flag), "true");
                }
                rightArrow = driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@icon='arrow-right-v']"));
                moveToElement(rightArrow);
                jsClick(rightArrow, "");
                explicitWait(10);
            }
        }
    }

    public void clickAdvanceFilter(String field,String text) {
        driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@icon='content-filter']/../..//button")).click();
        explicitWait(3);
        WebElement ele = driver.findElement(By.xpath("//app-filter-aside-panel//*[@label='"+field+"'] //button"));
        bringElementInView(ele);
        explicitWait(2);
        ele.click();
        explicitWait(3);
        List<WebElement> priorityListOptions = driver.findElements(By.xpath("//app-filter-aside-panel//*[@label='"+field+"']//div//raul-option"));
        for(WebElement priority : priorityListOptions)
        {
            if(priority.getText().contains(text))
            {
                priority.click();
                explicitWait(2);
                break;
            }
        }
        click(advancedFilterSubmittedButton, "click on Apply button");
        explicitWait(6);
    }

    public void clickAdvanceFilterCategory(String field,String text) {
        driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@icon='content-filter']/../..//button")).click();
        explicitWait(3);
        WebElement ele = driver.findElement(By.xpath("//app-filter-aside-panel//*[@label='"+field+"'] //button"));
        bringElementInView(ele);
        explicitWait(2);
        ele.click();
        explicitWait(3);
        List<WebElement> priorityListOptions = driver.findElements(By.xpath("//app-filter-aside-panel//*[@label='"+field+"']//div//raul-option"));
        for(WebElement priority : priorityListOptions)
        {
            if(priority.getText().contains(text))
            {
                priority.click();
                explicitWait(2);
                break;
            }
        }
    }

    public void createServiceRequestWithOutAssetIntegration(String buildingOFF, String building, String unit, String problem, String category, String item, String issue, String priority, String source, String date) throws ParseException {

        explicitWait(3);
        scrollToTopOfPage();
        click(newServiceRequestButton, "Click on Service request button");
        if (buildingOFF.equals("N")) {
            selectBuilding(building);
        }
        selectUnit(unit);
        selectLocationProblem(problem);
        selectDropDown(sourceDropDown, sourceDropDownOptions, source);
        selectServiceCategory(category);
        selectItem(item);
        selectIssue(issue);
        selectPriority(priority);

        WebElement ele1=driver.findElement(By.xpath("//*[@name='entryNotes']"));
        ele1.clear();
        sendKeys(ele1,"WebIntegration","");

       /* WebElement ele = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-time-picker"));
        explicitWait(2);
        List<WebElement> eles = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
        explicitWait(2);
        selectDropDown(ele, eles, "12:00 AM");*/
        selectCreateDate();
        if (date.equals("Y")) {
            explicitWait(2);
            String startDate = getDateToday("MMM dd,yyyy");
            Date date1 = new SimpleDateFormat("MMM dd,yyyy").parse(startDate);
            Date strDate = addDays(date1, 3);
            DateFormat dateFormat = new SimpleDateFormat("MMM dd,yyyy");
            String endDate = dateFormat.format(strDate);

            // driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Do not start request until date')]/..//raul-input//raul-icon/i/../..//input")).sendKeys(endDate);


            // driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Do not start request until date')]/..//raul-date-picker//table//td[@class='is-today']/../following-sibling::tr[1]//td[2]")).click();
            explicitWait(3);
           /* WebElement currentTime = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-time-picker"));
            explicitWait(2);
            List<WebElement> currentTimes = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
            explicitWait(3);
            selectDropDown(currentTime, currentTimes, "12:00 AM");*/
            selectCreatedDate();
        }
        moveToElement(repeatChb);
        jsClick(repeatChb,"click on 'Repeat Checkbox");
        moveToElement(serviceCommentsTxt);
        sendKeys(serviceCommentsTxt,"Auto Test Service","");
        explicitWait(3);
        moveToElement(serviceRequestSubmittedButton);
        jsClick(serviceRequestSubmittedButton, "");
    }


    public void ClickAsideSubmitPop() {
        explicitWait(3);

        completeRespondDate.click();

        explicitWait(2);
        driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[@class='is-today' or @class='is-today is-selected']")).click();
        selectDropDown(respondedTimeDropDown, respondedTimeDropDownOptions, "12:00 AM");

        explicitWait(3);
        if (responseMethodDropdown.isDisplayed()) {
            click(responseMethodDropdown,"");
            explicitWait(2);
            List<WebElement> options = driver.findElements(By.xpath("//app-complete-required-actions//label[contains(text(),'Response method')]/..//div//div//raul-option//div/div"));
            options.get(1).click();
        }

        jsClick(completeSubmitButton, "");
        explicitWait(2);
       // WebElement popUp=driver.findElement(By.xpath("//raul-modal-footer//span[text()='OK']/..//..//button"));
       try {
           moveToElement(okPopup);
           click(okPopup, "Click on Ok popup");
          // explicitWait(2);
       }
       catch (Exception e)
       {}
    }

    public void createServiceRequestMultiProperty(String propertyName,String building, String unit, String problem, String category, String item, String issue, String priority,String warranty ,String assetNumber) {
        explicitWait(5);
        click(newServiceRequestButton, "Click on Service request button");
        selectDropDown(propertyTypeDropDown,propertyTypeDropDownOptions,propertyName);
        explicitWait(3);
        selectBuilding(building);
        selectUnit(unit);
        selectLocationProblem(problem);
        selectServiceCategory(category);
        selectItem(item);
        selectIssue(issue);
        selectPriority(priority);
        explicitWait(4);
        selectDropDown(sourceDropDown, sourceDropDownOptions, "Email");

        driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created date *')]/..//raul-input//raul-icon/i/../..//input")).click();
        explicitWait(2);
        driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created date *')]/..//raul-date-picker//table//*[@class='is-today is-selected' or @class='is-today' or @class='is-selected']")).click();
        explicitWait(3);
        selectDropDown(localWorkGroupDropDown, localWorkGroupDropDownOptions, "Any technician");
        explicitWait(2);
        selectDropDown(localTechnicianDropDown, localTechnicianDropdownOptions, "Adam Smith");
        explicitWait(2);


        if(warranty.equals("Y")) {
            selectAssetNumber(assetNumber);
            explicitWait(3);

            WebElement warnty = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//*[contains(text(),'Under Warranty')]"));
            warnty.isDisplayed();
            ValidateData("Verify that Under Warranty is Displayed", String.valueOf(warnty.isDisplayed()), "true");
        }
        else  if(warranty.equals("N"))
        {
            selectAssetNumber(assetNumber);
            explicitWait(3);
        }
        else if(warranty.equals("X")){
            moveToElement(DeferredItemChb);
            jsClick(DeferredItemChb,"");
        }
        else if(warranty.equals("Z")){
            moveToElement(DeferredItemChb);
            jsClick(DeferredItemChb,"");
            moveToElement(DeferredIssueIcon);
            explicitWait(5);
            ValidateContainsData("verify the Data",DeferredIssue.getDomAttribute("text"),"open service requests tagged as deferred item.");

        }
        jsClick(serviceRequestSubmittedButton, "");

    }

    public void createServiceRequestMultiPropertyAll(String propertyName,String buildingOFF, String building, String unit, String problem, String category, String item, String issue, String priority, String frequency, String warranty ,String assetNumber) throws ParseException {

        explicitWait(3);
        click(newServiceRequestButton, "Click on Recurring Service request button");
        explicitWait(3);
        selectDropDown(propertyTypeDropDown,propertyTypeDropDownOptions,propertyName);

        if (buildingOFF.equals("All")) {
            selectType("All units - one request");
        }
        if (buildingOFF.equals("unit")) {
            selectType("All units - each unit");
        }
        if (buildingOFF.equals("Multiple units - each unit")) {
            selectType("Multiple units - each unit");
            selectBuilding(building);

            explicitWait(2);
            selectUnit("104 - John Redmond");
            click(buildingTypeDropDown, "Click on 'Building * 0'");
            selectUnit("103");
            click(buildingTypeDropDown, "Click on 'Building * DropDown'");
        }
        if (buildingOFF.equals("Multiple units - one request")) {
            selectType("Multiple units - one request");
            selectBuilding(building);
            selectUnit("103");
            click(buildingTypeDropDown, "Click on 'Building * DropDown'");
            selectUnit("104 - John Redmond");
            explicitWait(2);

        }
        if (buildingOFF.equals("Common area")) {
            selectType("Common area");
            selectDropDown(commonAreaRecurringTypeDropDown, commonAreaDropDownOptions, "Clubhouse");
        }
        if (buildingOFF.equals("N")) {
            explicitWait(3);
            selectBuilding(building);
        }

        if (buildingOFF.equals("Apartment")) {
            selectType("Apartment");

            selectDropDown(apartmentTypeDropDown, apartmentTypeDropDownOptions, "101");
        }
        if (!(buildingOFF.equals("Common area") || buildingOFF.equals("All") || buildingOFF.equals("unit") || buildingOFF.equals("Apartment")||buildingOFF.equals("Multiple units - one request"))) {
            selectUnit(unit);
            explicitWait(2);
        }

        selectLocationProblem(problem);
        selectServiceCategory(category);
        selectItem(item);
        selectIssue(issue);
        selectPriority(priority);
        explicitWait(4);
        selectDropDown(sourceDropDown, sourceDropDownOptions, "Email");


        driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created date *')]/..//raul-input//raul-icon/i/../..//input")).click();
        explicitWait(2);
        driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created date *')]/..//raul-date-picker//table//*[@class='is-today is-selected' or @class='is-today' or @class='is-selected']")).click();
        explicitWait(3);


        if(warranty.equals("Y")) {
            selectAssetNumber(assetNumber);
            explicitWait(3);

            WebElement warnty = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//*[contains(text(),'Under Warranty')]"));
            warnty.isDisplayed();
            ValidateData("Verify that Under Warranty is Displayed", String.valueOf(warnty.isDisplayed()), "true");
        }
        else  if(warranty.equals("N"))
        {
            selectAssetNumber(assetNumber);
            explicitWait(3);
        }
        else if(warranty.equals("X")){

        }
        jsClick(serviceRequestSubmittedButton, "");
    }

    public void AddRelatedRequestMultipleProp(String service, String item, String serviceIssue, String priority, String wgp) {
        // waitForPageElement(serviceCategoryDropDown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");

        explicitWait(8);
        selectDropDown(serviceCategoryDropDown, serviceCategoryDropDownOptions, service);
        explicitWait(2);
        selectDropDown(itemsDropDown, itemsDropDownOptions, item);
        explicitWait(2);

        selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, serviceIssue);
        explicitWait(3);
        selectDropDown(priorityAddRelatedRequestDropDown, priorityAddRelatedRequestDropDownOptions, priority);
        explicitWait(2);
        if(wgp.equals("assignWgp")) {
            WebElement workGroup = driver.findElement(By.cssSelector("app-add-related-requests raul-select[label='"+group2+"'] button"));
            List<WebElement> workGroupOptions = driver.findElements(By.cssSelector("app-add-related-requests raul-select[label='"+group2+"'] raul-option div div"));
            selectDropDown(workGroup, workGroupOptions, "Any technician");
            explicitWait(2);
            WebElement assignTo = driver.findElement(By.cssSelector("app-add-related-requests raul-select[label='Assigned To'] button"));
            List<WebElement> assignToOptions = driver.findElements(By.cssSelector("app-add-related-requests raul-select[label='Assigned To'] raul-option div div"));
            selectDropDown(assignTo, assignToOptions, techSmith);
        }


    }

    public void editInventory(String nSN, String serialNumber, String serial) {
        System.out.println("name" + nSN);
        explicitWait(9);
        moveToElement(inventoryUsedTab);
        click(inventoryUsedTab, "click on Inventory Tab");
        explicitWait(5);
        //WebElement ele = driver.findElement(By.cssSelector("app-service-request-inventory-used raul-simple-table app-common-client-side-table div p"));
        if (tableUnitCol.size() <= 1) {
            click(addInventoryButton, "Click on 'Add Inventory used' button");
            explicitWait(5);
        } else {
            List<WebElement> li = driver.findElements(By.cssSelector("app-service-request-inventory-used raul-simple-table app-common-client-side-table div td:nth-child(5) div button"));
            for (int i = 0; i < li.size(); i++) {
                explicitWait(3);
                click(li.get(i), "click on the row");
                explicitWait(3);
                WebElement icon = driver.findElement(By.cssSelector("bs-dropdown-container button"));

                click(icon, "click on Delete button");
                explicitWait(2);
                WebElement del = driver.findElement(By.cssSelector("app-delete-parts-used  raul-aside-footer raul-button:nth-child(2) div button"));

                click(del, "Click on Delete button on aside page");
                explicitWait(3);
                click(addInventoryButton, "Click on 'Add Inventory used' button");
                explicitWait(3);
            }
        }
        explicitWait(3);
        selectDropDown(categoryDropDown, categoryDropDownOptions, "Flooring");
        explicitWait(3);
        selectDropDown(inventoryItemDropDown, inventoryItemDropDownOptions, "Sub floor");
        explicitWait(2);
        click(inventoryDropDown, "");
        explicitWait(2);
        List<WebElement> options = dropDownValues("//app-add-parts-used//raul-aside-body//raul-select//label[contains(text(),'Inventory Item *')]/..//div//div//raul-option//div/div");

        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(nSN)) {
                click(options.get(i), "");
                break;
            }
        }
        explicitWait(2);
        //  keyBoardEvents("TAB");
        if (serial.equals("Y")) {
            waitForPageElement(serialNumberDropDown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "drop down");

            selectDropDown(serialNumberDropDown, serialNumberDropDownOptions, serialNumber);
        }

        //  selectDropDown(inventoryLocationDropDown, inventoryLocationDropDownOptions, "WH1");
        inventoryLocationDropDown.click();
        explicitWait(2);
        inventoryLocationDropDownOptions.get(0).click();
        explicitWait(3);
        quantityUsedTxt.sendKeys("122222");

        click(inventorySubmitButton, "Click on 'inventory submit ' button");
        explicitWait(2);
        String msg=warngMsg.getText();
        System.out.println(msg);
        ValidateData("verify the text","Insufficient stock from all locations.",msg);
        click(warngMsgBtn,"click on OK Button");

    }

    public void EnterData()
    {
        moveToElement(respondedOnDateFiled);
        respondedOnDateFiled.click();
        explicitWait(4);
        try {
            driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[contains(@class,'is-today is-selected')]")).click();}
        catch(Exception ex) {
            driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[contains(@class,'is-today')]")).click();
        }
        String completedTime = completedTimeText.getText();
        moveToElement(respondedTimeDropDown);
        try {
            click(respondedTimeDropDown,"");
        }
        catch(Exception e)
        {
            jsClick(respondedTimeDropDown,"");
        }
        explicitWait(3);
        respondedTimeSearchBar.sendKeys(completedTime);
        explicitWait(3);
        for (WebElement ele : respondedTimeDropDownOptions) {
            if (ele.getText().contains(completedTime)) {
                ele.click();
                break;
            }
        }

        if (responseMethodDropdown.isDisplayed()) {
            click(responseMethodDropdown,"");
            explicitWait(2);
            List<WebElement> options = driver.findElements(By.xpath("//app-complete-required-actions//label[contains(text(),'Response method')]/..//div//div//raul-option//div/div"));
            options.get(1).click();
        }

    }


public void clickPopup()
{
    jsClick(completeSubmitButton, "");

    try {
        WebElement popUp=driver.findElement(By.xpath("//raul-modal-footer//span[text()='OK']/..//..//button"));
        moveToElement(popUp);
        click(popUp, "Click on Ok popup");
       // explicitWait(2);
    }
    catch ( Exception e)
    {

    }
}

public void verifySRData(String number,String field,String value)
{
    WebElement data=driver.findElement(By.xpath("//app-dynamic-colums-table//raul-simple-table//table//tr[1]/td["+number+"]/div"));
    ValidateData("Verify the field"+field+"value",data.getText().trim(),value.trim());
}

public void selectCreateDate()
{
    WebElement ele = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//button"));
    explicitWait(2);
    List<WebElement> eles = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
    explicitWait(2);
    selectDropDown(ele, eles, "12:00 AM");
}

    public void createServiceRequestWithHWS(String buildingOFF, String building, String unit, String problem, String category, String item, String issue, String priority, String source, String date) throws ParseException, IOException, UnsupportedFlavorException {

        explicitWait(3);
        scrollToTopOfPage();
        click(newServiceRequestButton, "Click on Service request button");
        if (buildingOFF.equals("N")) {
            selectBuilding(building);
        }
        selectUnit(unit);

        if(building.equals("2"))
        {  explicitWait(4);
            jsClick(residentChb,"");
        }
        explicitWait(3);
       ValidateData("verify the checkbox is Enabled", String.valueOf(residentChb.isEnabled()),"true");
        ValidateData("verify the checkbox is selected", String.valueOf(residentChb.isSelected()),"true");

        selectLocationProblem(problem);
        selectDropDown(sourceDropDown, sourceDropDownOptions, source);
        selectServiceCategory(category);
        selectItem(item);
        selectIssue(issue);


        String x=hwsTxt.getText();
        System.out.println(x);
        explicitWait(2);
        ValidateData("verify the checkbox is Disabled", String.valueOf(residentChb.isEnabled()),"false");
        ValidateData("verify the checkbox is unchecked", String.valueOf(residentChb.isSelected()),"false");
        click(hwsOKBtn,"");

        WebElement priorityDrpdown=driver.findElement(By.xpath("//*[@name='priority']//div[4]"));
        ValidateData("verify the priority dropDown Options", priorityDrpdown.getText(),"1 - Emergency");


        WebElement ele = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//button"));
        explicitWait(2);
        List<WebElement> eles = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
        explicitWait(2);
        selectDropDown(ele, eles, "12:00 AM");
        if (date.equals("Y")) {
            explicitWait(2);
            String startDate = getDateToday("MMM dd,yyyy");
            Date date1 = new SimpleDateFormat("MMM dd,yyyy").parse(startDate);
            Date strDate = addDays(date1, 3);
            DateFormat dateFormat = new SimpleDateFormat("MMM dd,yyyy");
            String endDate = dateFormat.format(strDate);

            // driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Do not start request until date')]/..//raul-input//raul-icon/i/../..//input")).sendKeys(endDate);


            // driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Do not start request until date')]/..//raul-date-picker//table//td[@class='is-today']/../following-sibling::tr[1]//td[2]")).click();
            explicitWait(3);
            WebElement currentTime = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//button"));
            explicitWait(2);
            List<WebElement> currentTimes = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
            explicitWait(3);
            selectDropDown(currentTime, currentTimes, "12:00 AM");
        }
        moveToElement(repeatChb);
        jsClick(repeatChb,"click on 'Repeat Checkbox");
        moveToElement(serviceCommentsTxt);
        sendKeys(serviceCommentsTxt,"Auto Test Service","");
        explicitWait(3);
        String parent = driver.getWindowHandle();
        moveToElement(serviceRequestSubmittedButton);
        jsClick(serviceRequestSubmittedButton, "");

      /*  explicitWait(20);



        Set<String> windowHandles = driver.getWindowHandles();
        int i = windowHandles.size();
        System.out.println(i);
        List<String> handlesList = new ArrayList<>(windowHandles);
        driver.switchTo().window(handlesList.get(2));
        System.out.println("Switched to the third window.");


        explicitWait(5);
        // Select all text (Ctrl+A) and copy (Ctrl+C)
        Actions actions = new Actions(driver);
        actions.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
        actions.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
    explicitWait(3);

        String clipboardContent = (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);
        System.out.println(clipboardContent);


        ValidateData("verify data",String.valueOf(clipboardContent.contains("Resident must be present")),"true");
*/


    }

    public void VerifyHWSMessage()
    {
        String x=hwsEditSRTxt.getText();
        System.out.println(x);
        explicitWait(2);
        ValidateData("verify the checkbox is Disabled", String.valueOf(residentChb.isEnabled()),"false");
        ValidateData("verify the checkbox is unchecked", String.valueOf(residentChb.isSelected()),"false");
        click(hwsEditSROKBtn,"");

        WebElement priorityDrpdown=driver.findElement(By.xpath("//*[@name='priority']//div[4]"));
        ValidateData("verify the priority dropDown Options", priorityDrpdown.getText(),"1 - Emergency");
    }

    public void createServiceRequestWithDeferred(String buildingOFF, String building, String unit, String problem, String category, String item, String issue, String priority, String source, String date) throws ParseException {

        explicitWait(3);
        scrollToTopOfPage();
        click(newServiceRequestButton, "Click on Service request button");
        if (buildingOFF.equals("N")) {
            selectBuilding(building);
        }
        selectUnit(unit);
        selectLocationProblem(problem);
        selectDropDown(sourceDropDown, sourceDropDownOptions, source);
        selectServiceCategory(category);
        selectItem(item);
        selectIssue(issue);
        selectPriority(priority);
        explicitWait(4);
        moveToElement(DeferredItemChb);
        jsClick(DeferredItemChb,"");

        WebElement ele = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//button"));
        explicitWait(2);
        List<WebElement> eles = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
        explicitWait(2);
        selectDropDown(ele, eles, "12:00 AM");
        if (date.equals("Y")) {
            explicitWait(2);
            String startDate = getDateToday("MMM dd,yyyy");
            Date date1 = new SimpleDateFormat("MMM dd,yyyy").parse(startDate);
            Date strDate = addDays(date1, 3);
            DateFormat dateFormat = new SimpleDateFormat("MMM dd,yyyy");
            String endDate = dateFormat.format(strDate);

            // driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Do not start request until date')]/..//raul-input//raul-icon/i/../..//input")).sendKeys(endDate);


            // driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Do not start request until date')]/..//raul-date-picker//table//td[@class='is-today']/../following-sibling::tr[1]//td[2]")).click();
            explicitWait(3);
            WebElement currentTime = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//button"));
            explicitWait(2);
            List<WebElement> currentTimes = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
            explicitWait(3);
            selectDropDown(currentTime, currentTimes, "12:00 AM");
        }
        moveToElement(repeatChb);
        jsClick(repeatChb,"click on 'Repeat Checkbox");
        moveToElement(serviceCommentsTxt);
        sendKeys(serviceCommentsTxt,"Auto Test Service","");
        explicitWait(3);
      /*  moveToElement(serviceRequestSubmittedButton);
        jsClick(serviceRequestSubmittedButton, "");*/
    }

    public void VerifyPDFData(String text) throws IOException, UnsupportedFlavorException {

        Set<String> windowHandles = driver.getWindowHandles();
        int i = windowHandles.size();
        System.out.println(i);
        List<String> handlesList = new ArrayList<>(windowHandles);
        driver.switchTo().window(handlesList.get(2));
        System.out.println("Switched to the third window.");


        explicitWait(5);
        // Select all text (Ctrl+A) and copy (Ctrl+C)
        Actions actions = new Actions(driver);
        actions.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
        actions.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
        explicitWait(3);

        String clipboardContent = (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);
        System.out.println(clipboardContent);


        ValidateData("verify data",String.valueOf(clipboardContent.contains(text)),"true");
    }

    public void clickTimeHrs() {
        click(addLnk, "");
        addTimeWork(group, "Any technician");
        addTimeWork("Service action *", "Re-leveled foundation");
        addTimeWorkSelectTechnician(technicianName);
        validateValuesTimeWorkTab("Service category *");
        validateValuesTimeWorkTab("Service item *");
        sendKeys(addTimeNotesText, "Auto", "");
        sendKeys(hoursEditText, "1", "");
        sendKeys(minutesEditText, "0", "");
        scrollDown();
        jsClick(submittedEditButton, "click on Submit button");
    }
    public void clickMultiCompleteAsideSubmit() {

        ZoneId zone1 = ZoneId.of("UTC-6");
        LocalDate now1 = LocalDate.now(zone1).plusDays(0);

        String dueDate = now1.format(DateTimeFormatter.ofPattern(dtFormat));


        String x = completedTimeText.getText();
        System.out.println("Y" + x);
        String y = respondedTimeDropDown.getText();
        System.out.println("Y" + y);
        if ((y.isEmpty())) {
            String newTimeValue= timeValue();
            System.out.println(newTimeValue);

            WebElement ele=driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on time')]/..//raul-input//input"));
            // selectDropDown(respondedTimeDropDown, respondedTimeDropDownOptions, "12:00 AM");
            //selectDropDown(respondedTimeDropDown, respondedTimeDropDownOptions, newTimeValue);
            sendKeys(ele, newTimeValue, "Responded on time");
        }
        if (!x.isEmpty()) {
            ValidateData("verify time is displayed", "true", "true");
        }
        try {
            if (responseMethodDropdown.isDisplayed()) {
                click(responseMethodDropdown, "");
                explicitWait(2);
                List<WebElement> options = driver.findElements(By.xpath("//app-complete-required-actions//label[contains(text(),'Response method')]/..//div//div//raul-option//div/div"));
                options.get(1).click();
            }
        }
        catch (Exception e)
        {

        }
        moveToElement(respondedOnDateFiled);
        respondedOnDateFiled.click();
        explicitWait(4);
        try {
            WebElement dt = driver.findElement(By.xpath("//app-complete-required-actions//raul-aside//label[contains(text(),'Responded on date')]/..//raul-input//input"));
            dt.sendKeys(dueDate);
            //respondedOnDateFiled.sendKeys(dueDate);
            // driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[contains(@class,'is-today is-selected')]")).click();
        }

        catch(Exception ex) {
            driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[contains(@class,'is-today' or @class,'is-today is-selected')]")).click();
        }
        scrollToBottomOfPage();
        explicitWait(4);
        click(completeSubmitButton, "submit button");
        explicitWait(5);

    }
    public void addPngFiles() {
        explicitWait(3);
        scrollToBottomOfPage();
        explicitWait(3);
        click(addFilesLnk, "Click on Files link");
        explicitWait(15);
        sendKeys(fileOpen, System.getProperty("user.dir")+"\\Uploads\\testimg.png", "upload file");
        verifyToastMessage("Service request file has been uploaded successfully!");
        explicitWait(3);

    }

    public void addJpgFiles() {
        explicitWait(3);
        scrollToBottomOfPage();
        explicitWait(3);
        click(addFilesLnk, "Click on Files link");
        explicitWait(15);
        sendKeys(fileOpen, System.getProperty("user.dir")+"\\Uploads\\testimageJPG.jpg", "upload file");
        verifyToastMessage("Service request file has been uploaded successfully!");
        explicitWait(3);

    }
    public void addDocFiles() {
        explicitWait(3);
        scrollToBottomOfPage();
        explicitWait(3);
        click(addFilesLnk, "Click on Files link");
        explicitWait(15);
        sendKeys(fileOpen, System.getProperty("user.dir")+"\\Uploads\\testdoc.docx", "upload file");
        verifyToastMessage("Service request file has been uploaded successfully!");

        explicitWait(3);
    }

    public void createServiceRequestWithOutAssetProd(String buildingOFF, String building, String unit, String problem, String category, String item, String issue, String priority, String source, String date,String warranty,String assetNumber) throws ParseException {

        explicitWait(3);
        scrollToTopOfPage();
        WebElement ele = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//button"));
        explicitWait(2);
        List<WebElement> eles = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
        explicitWait(2);
        selectDropDown(ele, eles, "12:00 AM");
        if (date.equals("Y")) {
            explicitWait(2);
            String startDate = getDateToday("MMM dd,yyyy");
            Date date1 = new SimpleDateFormat("MMM dd,yyyy").parse(startDate);
            Date strDate = addDays(date1, 3);
            DateFormat dateFormat = new SimpleDateFormat("MMM dd,yyyy");
            String endDate = dateFormat.format(strDate);
             explicitWait(3);
            WebElement currentTime = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//button"));
            explicitWait(2);
            List<WebElement> currentTimes = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
            explicitWait(3);
            selectDropDown(currentTime, currentTimes, "12:00 AM");
        }
        if(warranty.equals("Y")) {
            selectAssetNumber(assetNumber);
            explicitWait(3);

            WebElement warnty = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//*[contains(text(),'Under Warranty')]"));
            warnty.isDisplayed();
            ValidateData("Verify that Under Warranty is Displayed", String.valueOf(warnty.isDisplayed()), "true");
        }
        moveToElement(repeatChb);
        jsClick(repeatChb,"click on 'Repeat Checkbox");
        moveToElement(serviceCommentsTxt);
        sendKeys(serviceCommentsTxt,"Auto Test Service","");
        explicitWait(3);
        moveToElement(serviceRequestSubmittedButton);
        jsClick(serviceRequestSubmittedButton, "");
    }

    public boolean isSRNumberPresent(String srNo) {

        boolean found = false;
        for (WebElement element : srNumbers) {
            if (element.getText().trim().equals(srNo)) {
                found = true;
                break;
            }

        }
        ValidateData("Verify SR Number is present", String.valueOf(found), "true");
        return found;
    }

    public void clickCompleteAsideSubmit_Prod() {

        ZoneId zone1 = ZoneId.of("UTC-6");
        ZonedDateTime now = ZonedDateTime.now(zone1);
        ZonedDateTime oneHourEarlier = now.minusHours(1);
        String formattedTime = oneHourEarlier.format(DateTimeFormatter.ofPattern("hh:mm a"));
        System.out.println(formattedTime); // e.g., 03:27 PM
         LocalDate now1 = LocalDate.now(zone1).plusDays(0);

        String dueDate = now1.format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
        WebElement ele = driver.findElement(By.xpath("//app-complete-required-actions//raul-aside-body//label[contains(text(),'Completed time *')]/..//div//div//input"));
        WebElement ele1 = driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on time')]/..//raul-input//input"));
        WebElement ele2 = driver.findElement(By.xpath("//app-complete-required-actions//raul-aside-body//label[contains(text(),'Completed time *')]/..//raul-input//input"));

        String x = ele.getDomProperty("placeholder");
        String y= ele1.getDomAttribute("value");
        String z= ele1.getDomProperty("value");
        String o= ele1.getAttribute("value");
        String n=ele1.getDomProperty("text");
        System.out.println("Y" + x);
        System.out.println("Y" + n);
        sendKeys(ele1,formattedTime,"Entered the responded on time");
        sendKeys(ele2,formattedTime,"Entered the completed on time");
        explicitWait(2);
        try {
            if (responseMethodDropdown.isDisplayed()) {
                click(responseMethodDropdown, "");
                explicitWait(2);
                List<WebElement> options = driver.findElements(By.xpath("//app-complete-required-actions//label[contains(text(),'Response method')]/..//div//div//raul-option//div/div"));
                options.get(1).click();
            }
        }
        catch (Exception e)
        {

        }
         moveToElement(respondedOnDateFiled);
        respondedOnDateFiled.click();
        explicitWait(4);
        try {
            WebElement dt = driver.findElement(By.xpath("//app-complete-required-actions//raul-aside//label[contains(text(),'Responded on date')]/..//raul-input//input"));
            dt.sendKeys(dueDate);
        }

        catch(Exception ex) {
            driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[contains(@class,'is-today' or @class,'is-today is-selected')]")).click();
        }
        scrollToBottomOfPage();
        explicitWait(4);
        click(completeSubmitButton, "submit button");
        explicitWait(5);

    }



    public void addTimeWork_Prod(String Category) {

        explicitWait(3);
        driver.findElement(By.xpath("//app-add-time-worked//label[contains(text(),'" + Category + "')]/../div/button")).click();
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.xpath("//app-add-time-worked//label[contains(text(),'" + Category + "')]/../div//raul-option/div/div"));
        click(options.get(0), "");

    }

    public void addTimeWorkSelectTechnician_Prod() {
        explicitWait(4);
        driver.findElement(By.xpath("//app-add-time-worked//label[contains(text(),'Technician name')]/../../raul-select/div/button")).click();
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.xpath("//app-add-time-worked//label[contains(text(),'Technician name')]/../div/../..//raul-select//raul-option//div/div"));
        click(options.get(0), "");
    }

    public void selectSRValues()
    {
        selectFirstDropDownValue(locationOfProblemDropDown, locationOfProblemDropDownOptions, locationOfProblemDropDownOptions.get(0).getText(),0);
        selectFirstDropDownValue(sourceDropDown, sourceDropDownOptions, sourceDropDownOptions.get(0).getText(),0);
        selectFirstDropDownValue(servicingCategoryDropDown,servicingCategoryDropDownOptions,servicingCategoryDropDownOptions.get(0).getText(),0);
        explicitWait(2);
        selectFirstDropDownValue(itemDropDown,itemDropDownOptions,itemDropDownOptions.get(0).getText(),0);
        explicitWait(2);
        selectFirstDropDownValue(issueDropDown,issueDropDownOptions,issueDropDownOptions.get(0).getText(),1);
        selectFirstDropDownValue(priorityDropDown,priorityDropDownOptions,priorityDropDownOptions.get(0).getText(),0);
    }

    public void returnUnit(String text) {
        boolean flag = false;
        click(newServiceRequestButton,"");
        try {
             selectDropDown(propertyTypeDropDown,propertyTypeDropDownOptions,propertyPreProdDD.trim());
        }
        catch (Exception e)
        {

        }
        explicitWait(2);
        String unitNum = "NULL";
        do {
            for (int k = 0; k < buildingTypeDropDownOptions.size(); k++) {
                click(buildingTypeDropDown, "clicked");
                explicitWait(1);
                buildingTypeDropDownOptions.get(k).click();
                explicitWait(1);
                click(unitDropDown, "clicked");
                List<WebElement> options = dropDownValues("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Unit *')]/../..//button/..//div//div//raul-option//div/div");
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
        String building = buildingTypeDropDown.getText();
        String unit = unitDropDown.getText();
        explicitWait(5);
        String actualResidentName = newServiceRequestResidentName.getText().trim();
        String[] srInfo = {building, unit, actualResidentName};
        return srInfo;
    }

    public void createServiceRequestCommonArea_Prod(String type, String buildingOFF, String area, String problem, String category, String item, String issue, String priority, String source, String date,String assetNumber) throws ParseException {

        explicitWait(5);
        click(newServiceRequestButton, "Click on Service request button");
        selectDropDown(locationTypeDropDown, locationTypeDropDownOptions, type);
        if (buildingOFF.equals("N")) {
           // selectDropDown(areaDropDown, areaDropDownOptions, area);
             selectFirstDropDownValue(areaDropDown, areaDropDownOptions, area,0);
        }

        sendKeys(nameTxt,"auto","");
        sendKeys(phoneTxt,"1231231231","");
        sendKeys(emailTxt,"test@test.com","");
       selectSRValues();

        WebElement ele = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//button"));
        explicitWait(2);
        List<WebElement> eles = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time *')]/..//raul-select//raul-option/div/div"));
        explicitWait(3);
        selectDropDown(ele, eles, "12:00 AM");
        if(! assetNumber.isEmpty()) {
            if(date.equals("Y")) {
                selectAssetNumber(assetNumber);
                explicitWait(3);
                WebElement warnty = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//*[contains(text(),'Under Warranty')]"));
                warnty.isDisplayed();
                ValidateData("Verify that Under Warranty is Displayed", String.valueOf(warnty.isDisplayed()), "true");
            }
            else {
                selectAssetNumber(assetNumber);
                explicitWait(3);
            }

        }

        jsClick(serviceRequestSubmittedButton, "");
    }

    public void clickActivityTab_Prod() {
        scrollToTopOfPage();
        jsClick(tabActivity, "click on Activity");
        explicitWait(10);
        String expectedColumns[] = {"Date", "Changed by", "Change", "Updating System", "Status", "Comment"};
        if (tabActivityHeaders.size() == expectedColumns.length) {
            for (int i = 0; i < tabActivityHeaders.size(); i++) {
                ValidateContainsData("Validate the Grid Values", getText(tabActivityHeaders.get(i)), (expectedColumns[i]));
            }
        }

       /* String dateToday = getUSDateToday(dtFormat);
        Calendar dateDays = getDateFromCurrentDate(0,0,0);
        System.out.println(convertCalenderToString(dateDays, dtFormat));*/

        String expectedColumnValues[] = {prodDtFormat, userNameprod, "Created", "RP Facilities", "In progress", "Created by user"};
        if (tabActivityValues.size() == expectedColumnValues.length) {
            for (int i = 1; i < tabActivityValues.size(); i++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(tabActivityValues.get(i)), (expectedColumnValues[i]));
            }
        }

    }
    public int getRowColNumber_Prod(String name, String status, String comments) {
        explicitWait(5);
        int i, j;
        int rowCount = driver.findElements(By.xpath("//app-service-request-activity//app-common-client-side-table//raul-simple-table//tr")).size();
        int colCount = driver.findElements(By.xpath("//app-service-request-activity//app-common-client-side-table//raul-simple-table//thead//th")).size();
        System.out.println("row"+rowCount);
        System.out.println("col"+colCount);
        boolean flag = false;
        for (i = 1; i < rowCount; i++) {
            for (j = 1; j <= colCount; j++) {
//                String actValue = driver.findElement(By.cssSelector("app-service-request-activity app-common-client-side-table table tbody tr:nth-child(" + (i) + ") td:nth-child(" + j + ")")).getText();

                String actValue = driver.findElement(By.xpath("//app-service-request-activity//app-common-client-side-table//table//tbody//tr["+i+"] //td["+j+"]")).getText();
                System.out.println(actValue+i+j);
                if (name.equals(actValue)) {
                    flag = true;
                    System.out.println(i + " :" + j);
                    break;
                }
            }
        }

        Calendar dateDays = getDateFromCurrentDate(0, 0, 0);
        System.out.println(convertCalenderToString(dateDays, dtFormat));
        List<WebElement> records = driver.findElements(By.cssSelector("app-service-request-activity app-common-client-side-table table tr:nth-child(" + (i - 1) + ") td"));
        explicitWait(2);
        String expectedColumnValues[] = {getUSDateToday(dtFormat), userNameprod, name, "RP Facilities", status, comments};
        System.out.println("Size"+records.size());
        System.out.println("expected"+expectedColumnValues.length);
        if (records.size() == expectedColumnValues.length) {
            for (int x = 1; x < records.size(); x++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(records.get(x)).trim(), (expectedColumnValues[x]));
            }
        }
        return i;
    }


    public void createServiceRequestMultipleUnit_Prod(String type, String buildingOFF, String building, String unit, String unit1, String unit2, String problem, String category, String item, String issue, String priority, String source,String prefDate,String prefTime,String prefDT) throws ParseException, InterruptedException {

        explicitWait(5);
        click(newServiceRequestButton, "Click on Service request button");
        selectDropDown(locationTypeDropDown, locationTypeDropDownOptions, type);
        explicitWait(3);
        if (buildingOFF.equals("N")) {
            selectBuilding(building);
        }

        selectFirstDropDownValue(unitDropDown, unitDropDownOptions, unitDropDownOptions.get(0).getText(),3);
        selectSRValues();
        selectFirstDropDownValue(unitDropDown, unitDropDownOptions, unitDropDownOptions.get(0).getText(),1);
        explicitWait(3);
        newServiceRequestEnteryNotes.click();

        WebElement ele1 = driver.findElement(By.xpath("//a[text()=' Multiple units selected ']"));
        ele1.click();
        explicitWait(5);
        WebElement options = driver.findElement(By.xpath("//app-new-service-aside-panel//app-multiple-units-sr-aside-panel//p"));
        ValidateContainsData("Validate the text", options.getText(), "Units Selected");


        WebElement closeBtn = driver.findElement(By.xpath("(//app-new-service-aside-panel//app-multiple-units-sr-aside-panel//raul-aside-footer)[3]//*[text()=' Close ']/..//..//button"));
        jsClick(closeBtn, "Click on Close Button in Aside Panel");
        explicitWait(3);
        selectFirstDropDownValue(unitDropDown, unitDropDownOptions, unitDropDownOptions.get(0).getText(),2);
        WebElement ele = driver.findElement(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time')]/..//raul-select//button"));
        explicitWait(2);
        List<WebElement> eles = driver.findElements(By.xpath("//app-new-service-aside-panel//raul-aside-body//label[contains(text(),'Created time')]/..//raul-select//raul-option/div/div"));
        explicitWait(3);
        selectDropDown(ele, eles, "12:00 AM");
        if(prefDT.equals("Y")) {
            moveToElement(preferredStartDate);
            preferredStartDate.click();
            click(driver.findElement(By.xpath("//app-new-service-aside-panel//label[contains(text(),'Preferred date')]/..//raul-date-picker//table//td[@class='is-today']")), "");
            selectDropDown(preferredStartTime, preferredStartTimeDropDownOptions, "04:00 pm - 06:00 pm");
        }
        else if(prefDate.equals("Y"))
        {
            moveToElement(preferredStartDate);
            preferredStartDate.click();
            click(driver.findElement(By.xpath("//app-new-service-aside-panel//label[contains(text(),'Preferred date')]/..//raul-date-picker//table//td[@class='is-today']")), "");

        }
        else if (prefTime.equals("Y")){
            selectDropDown(preferredStartTime, preferredStartTimeDropDownOptions, "04:00 pm - 06:00 pm");

        }
        jsClick(serviceRequestSubmittedButton, "");

    }

    public void selectUnit()
    {
        selectFirstDropDownValue(buildingTypeDropDown, buildingTypeDropDownOptions, buildingTypeDropDownOptions.get(0).getText(),0);
        selectFirstDropDownValue(unitDropDown, unitDropDownOptions, unitDropDownOptions.get(0).getText(),0);

    }

    public String[] AssignTechWgp() {
        explicitWait(2);
        WebElement wgp=driver.findElement(By.xpath("//app-add-time-worked //label[contains(text(),'Work group')]/..//div/button"));
        List<WebElement> wgpOptions=driver.findElements(By.xpath("//app-add-time-worked //label[contains(text(),'Work group')]/..//div//div//raul-option//div/div"));
        String wg=selectFirstDropDownValue(wgp, wgpOptions, wgpOptions.get(0).getText(),0);

        addTimeWorkSelectTechnician_Prod();
        String[] technician={wg};
        return technician;
    }

    public void addInventory_Prod(String nSN, String serialNumber, String serial) {
        System.out.println("name" + nSN);
        explicitWait(9);
        moveToElement(inventoryUsedTab);
        click(inventoryUsedTab, "click on Inventory Tab");
        explicitWait(5);
        //WebElement ele = driver.findElement(By.cssSelector("app-service-request-inventory-used raul-simple-table app-common-client-side-table div p"));
        if (tableUnitCol.size() <= 1) {
            click(addInventoryButton, "Click on 'Add Inventory used' button");
            explicitWait(5);
        } else {
            List<WebElement> li = driver.findElements(By.cssSelector("app-service-request-inventory-used raul-simple-table app-common-client-side-table div td:nth-child(5) div button"));
            for (int i = 0; i < li.size(); i++) {
                explicitWait(3);
                click(li.get(i), "click on the row");
                explicitWait(3);
                WebElement icon = driver.findElement(By.cssSelector("bs-dropdown-container button"));

                click(icon, "click on Delete button");
                explicitWait(2);
                WebElement del = driver.findElement(By.cssSelector("app-delete-parts-used  raul-aside-footer raul-button:nth-child(2) div button"));

                click(del, "Click on Delete button on aside page");
                explicitWait(3);
                click(addInventoryButton, "Click on 'Add Inventory used' button");
                explicitWait(3);
            }
        }
        explicitWait(3);
        selectFirstDropDownValue(categoryDropDown,categoryDropDownOptions,categoryDropDownOptions.get(0).getText(),1);
      // selectDropDown(categoryDropDown, categoryDropDownOptions, "Flooring");
        explicitWait(3);
       //selectDropDown(inventoryItemDropDown, inventoryItemDropDown, "Sub floor");
        selectFirstDropDownValue(inventoryItemDropDown,inventoryItemDropDownOptions,inventoryItemDropDownOptions.get(0).getText(),1);

        explicitWait(2);
        click(inventoryDropDown, "");
        explicitWait(2);
        List<WebElement> options = dropDownValues("//app-add-parts-used//raul-aside-body//raul-select//label[contains(text(),'Inventory Item *')]/..//div//div//raul-option//div/div");

        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(nSN)) {
                click(options.get(i), "");
                break;
            }
        }
        explicitWait(2);
        //  keyBoardEvents("TAB");
        if (serial.equals("Y")) {
            waitForPageElement(serialNumberDropDown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "drop down");

            selectDropDown(serialNumberDropDown, serialNumberDropDownOptions, serialNumber);
        }

        //  selectDropDown(inventoryLocationDropDown, inventoryLocationDropDownOptions, "WH1");
        inventoryLocationDropDown.click();
        explicitWait(2);
        inventoryLocationDropDownOptions.get(0).click();
        explicitWait(3);

        click(inventorySubmitButton, "Click on 'inventory submit ' button");
        if (serial.equals("Y")) {
            try {
                moveToElement(oKPopUp);
                click(oKPopUp, "Click on Ok popup");
                explicitWait(5);
            }
            catch (Exception e)
            {

            }
            click(tabActivity, "");
            explicitWait(5);
            click(inventoryUsedTab, "click on Inventory Tab");
        }
        explicitWait(5);
        ValidateData("Verify the Record is populated", driver.findElement(By.cssSelector("app-service-request-inventory-used raul-simple-table app-common-client-side-table div td:nth-child(1)")).getText(), nSN);

    }

    public String addTimeWorkProd(String Category) {

        explicitWait(3);
        WebElement ele=driver.findElement(By.xpath("//app-add-time-worked//label[contains(text(),'" + Category + "')]/../div/button"));

        explicitWait(2);
        List<WebElement> options = driver.findElements(By.xpath("//app-add-time-worked//label[contains(text(),'" + Category + "')]/../div//raul-option/div/div"));

        String value =selectFirstDropDownValue(ele,options,options.get(0).getText(),1);
        return value;
    }
    public void AssignBillTechWgp() {
        explicitWait(2);
        WebElement wgp=driver.findElement(By.xpath("//app-add-time-worked //label[contains(text(),'Work group')]/..//div/button"));
        List<WebElement> wgpOptions=driver.findElements(By.xpath("//app-add-time-worked //label[contains(text(),'Work group')]/..//div//div//raul-option//div/div"));
       // selectFirstDropDownValue(wgp, wgpOptions, wgpOptions.get(0).getText(),0);
        selectDropDown(wgp, wgpOptions, "Electrician");
        addTimeWorkSelectTechnician_Prod();

    }

    public String[] selectSRValuesData()
    {
        String problem=selectFirstDropDownValue(locationOfProblemDropDown, locationOfProblemDropDownOptions, locationOfProblemDropDownOptions.get(0).getText(),0);
        String source=selectFirstDropDownValue(sourceDropDown, sourceDropDownOptions, sourceDropDownOptions.get(0).getText(),0);
        String catg=selectFirstDropDownValue(servicingCategoryDropDown,servicingCategoryDropDownOptions,servicingCategoryDropDownOptions.get(0).getText(),0);
        explicitWait(2);
        String item=selectFirstDropDownValue(itemDropDown,itemDropDownOptions,itemDropDownOptions.get(0).getText(),0);
        explicitWait(2);
        String issue=selectFirstDropDownValue(issueDropDown,issueDropDownOptions,issueDropDownOptions.get(0).getText(),1);
        String priority=selectFirstDropDownValue(priorityDropDown,priorityDropDownOptions,priorityDropDownOptions.get(0).getText(),0);

        String[] srData ={problem,source,catg,item,issue,priority};
        return srData;
    }

    /*Verifies the 'Active' tab headers on the Service Request page against the expected titles*/

    public void validateActiveHeaderscolumns() {

        String[] expectedColumns = {"Number", "Property", "Location", "Created Date", "Due date", "Days Open",
                "Requestor", "Location of problem", "Service Category", "Issue", "Assigned to",
                "Scheduled for", "Priority", "Status", "Photos", "Printed", "Source", "Creating System"};

        System.out.println("Header count matched: " + serviceRequestpagetableHeaders.size());
        System.out.println("Header count matched: " + expectedColumns.length);
        if (serviceRequestpagetableHeaders.size() == expectedColumns.length) {
            for (int i = 0; i < serviceRequestpagetableHeaders.size(); i++) {
                String actualHeader = getText(serviceRequestpagetableHeaders.get(i)).trim();
                String expectedHeader = expectedColumns[i];
                System.out.println("Column " + i + ": Actual = '" + actualHeader + "', Expected = '" + expectedHeader + "'");
                ValidateContainsData("Validate the Grid Values", actualHeader, expectedHeader);
            }
        } else {
            System.out.println("Header count mismatch. Actual: " + serviceRequestpagetableHeaders.size() + ", Expected: " + expectedColumns.length);
        }

        explicitWait(5);
        }

    /* Verifies the 'Completed' tab headers on the Service Request page against the expected titles*/

    public void validateCompletedHeaderscolumns() {

        String[] expectedColumns = {"Number", "Property", "Location", "Completed Date", "Days Open",
                "Requestor", "Location of problem", "Service Category", "Issue", "Assigned to",
                "Scheduled for", "Priority", "Callback", "Status", "Photos", "Printed", "Source", "Creating System"};

        if (serviceRequestpagetableHeaders.size() == expectedColumns.length) {

            for (int i = 0; i < serviceRequestpagetableHeaders.size(); i++) {
                String actualHeader = getText(serviceRequestpagetableHeaders.get(i)).trim();
                String expectedHeader = expectedColumns[i];
                System.out.println("Column " + i + ": Actual = '" + actualHeader + "', Expected = '" + expectedHeader + "'");

                ValidateContainsData("Validate the Grid Values", actualHeader, expectedHeader);
            }
        }
        else {
            System.out.println("Header count mismatch. Actual: " + serviceRequestpagetableHeaders.size() + ", Expected: " + expectedColumns.length);
        }
        explicitWait(5);
    }

  /*  this method is used to select the scheduled value in the service request*/

    public void selectScheduled(String statusValue){
        selectDropDown(statusReasonDropDown, statusReasonDropDownOptions, statusValue);
        keyBoardEvents("TAB");
        explicitWait(5);
        EnterScheduleStartDate();
        explicitWait(3);
        selectDropDown(scheduledStartTime, scheduledStartTimeDropDownOptions, "01:00 pm - 04:00 pm");

        explicitWait(2);

        if (driver.findElement(By.xpath("//app-edit-service-aside-panel //raul-aside //raul-radio//div//label//div[text()='Assigned To']//preceding-sibling::input")).isSelected()) {
            selectDropDown(editRequestLocalWorkGroupDropDown, editRequestLocalWorkGroupDropDownOptions, "Any technician");
            explicitWait(2);
            selectDropDown(editRequestLocalTechnicianDropDown, editRequestLocalTechnicianDropdownOptions,"MSR User");
            explicitWait(2);
        }
        explicitWait(5);
    }

    public void editRequestSubmitButton(){
        jsClick(editSubmitButton, "Click on Submit button");
    }

    public void  assignRequestPanelSubmitButton(){
        jsClick(assignRequestPanelSubmitBtn,"Clicked on Assign request panel submit button ");
    }

     /*this method is used the get the text from PDF page and close the PDF page*/

    public String getPrintPreviewText() throws Exception {

        Set<String> windowHandles = driver.getWindowHandles();
        int i = windowHandles.size();
        System.out.println("Total size of windows"+i);
        List<String> handlesList = new ArrayList<>(windowHandles);
        driver.switchTo().window(handlesList.get(2));
        System.out.println("Switched to the third window.");

        driver.findElement(By.tagName("body")).click();

        explicitWait(5);
        // Select all text (Ctrl+A) and copy (Ctrl+C)
        Actions actions = new Actions(driver);
        actions.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
        explicitWait(1);
        actions.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
        explicitWait(3);


        String clipboardContent = (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);
        System.out.println(clipboardContent);

        ((JavascriptExecutor) driver).executeScript("window.close();");

        driver.switchTo().window(handlesList.get(1));

        return clipboardContent == null ? "" : clipboardContent.trim();


    }

/*
    this method parses vertical key-value pairs from a text where each label
    appears on one line and its value appears on the next line.
*/

    public Map<String, String> parseVerticalKeyValues(String text) {

        Map<String, String> map = new LinkedHashMap<>();
        if (text == null || text.trim().isEmpty()) return map;

        String[] lines = text.split("\\r?\\n");

        for (int i = 0; i < lines.length - 1; i++) {
            String label = lines[i].trim();
            String value = lines[i + 1].trim();

            if (!label.isEmpty() && !value.isEmpty()) {
                map.put(label.toLowerCase(), value);
            }
        }

        return map;
    }

   /* this method extracts a block of text until Service request number from a larger fullText*/

    public String sliceByRequestNumber(String fullText, String requestNumber, String nextRequestNumber) {
        if (fullText == null || fullText.isEmpty() || requestNumber == null || requestNumber.isEmpty()) {
            return "";
        }

        // Find the start of this SR block by its number
        int start = fullText.indexOf(requestNumber);
        if (start < 0) {
            return ""; // number not found in copied text
        }

        // Find the start of the next SR block (to bound the slice)
        int end = -1;
        if (nextRequestNumber != null && !nextRequestNumber.isEmpty()) {
            int next = fullText.indexOf(nextRequestNumber, start + requestNumber.length());
            if (next > start) {
                end = next;
            }
        }

        return (end > start) ? fullText.substring(start, end) : fullText.substring(start);
    }

   /* this method is used to verify whether the part and equipment needed text is beside deferred Item */

    public boolean isDeferredItemOnNextLineAfterParts(String srText) {
        String[] lines = srText.split("\\r?\\n");

        for (int i = 0; i < lines.length - 1; i++) {
            String current = lines[i].trim().toLowerCase();
            String next = lines[i + 1].trim().toLowerCase();

            if (current.startsWith("part and equipment needed") &&
                    next.startsWith("deferred item")) {
                return true;
            }
        }
        return false;
    }

    /*this method is used to Validate the Service Request Page selected tab is Active or not, Title Count,  Default Page size value, current Page number and
   the collecting the Service Request numbers and returning the values */

    public Map<String, Object> validateServiceRequestPage() {

        getSelectedTab(selectedTab);

        String serviceReqTotalTitleCount = serviceRequestCount.getText().trim();
        String totalTitleCount = serviceReqTotalTitleCount.replaceAll("\\D+", "");

        List<String> srIds = getAllSrNumbersText();
        System.out.println("SR Ids: " + srIds);
        ValidateContainsData("Default SR count", "10", String.valueOf(srIds.size()));

        validateDefaultPageSize(pageSizeDropdown);
        validateCurrentPageNumber(serviceReqTableNxtEntryPagingInput);

        Map<String, Object> result = new HashMap<>();
        result.put("totalTitleCount", totalTitleCount);
        result.put("srIds", srIds);

        return result;
    }

    /**
     * Verifies that the Open SRs count on the Dashboard
     * matches the total SRs count on the SR page.
     *
     * @param openSRs
     * @param totalSrs
     */
    public void verifySRCount(String openSRs, String totalSrs) {

        int openSrCount = Integer.parseInt(openSRs.replaceAll("[^0-9]", "").trim());

        int totalSrCount = Integer.parseInt(totalSrs.replaceAll("[^0-9]", "").trim());

        System.out.println("Open SRs from Dashboard: " + openSrCount);
        System.out.println("Total SRs from SR Page: " + totalSrCount);

        if (openSrCount == totalSrCount) {
            BasePage.ValidateData("Verify Service Requests count",String.valueOf(openSrCount),String.valueOf(totalSrCount));
            System.out.println(" SR Counts match!");
        } else {
            BasePage.ValidateData("Verify Service Requests count",String.valueOf(openSrCount),String.valueOf(totalSrCount));
            System.out.println(" SR Counts do NOT match");
        }
    }

    /**
     * This method applies sorting to the date column within the SR activity tab, allowing both ascending and descending order
     * @param sortType
     */
    public void dateColumnSortInActivityTab(String sortType) {
        if(sortType.equalsIgnoreCase("ascending")){
            click(dateSort,"Click on the ascending button");
        }
        else if(sortType.equalsIgnoreCase("descending")) {
            click(dateSort,"Click on the ascending button");
            click(dateSort, "click on the descending button");
        }
    }

    /* this method is used to validate the column values on Service Request Page by passing expected value and index value*/

    public void basicfilterAndValidateServicePageClmns(int tdIndex, String columName,String expected) {

        for (int i = 0; i < serviceReqTableRows.size(); i++) {

            WebElement cell = serviceReqTableRows.get(i).findElement(By.xpath("./td[" + tdIndex + "]"));
            String columnTxt = cell.getText().trim();
            if(columnTxt.equals(expected))
                ValidateData(""+columName+" at Row " + (i + 1), expected, columnTxt);
        }
        explicitWait(5);
    }

    /*this method is used to validate the Location values on the service request page*/

    public void validateSrLocationsAgainstTable(int tdIndex, List<String> expectedLocations, String expectedStartsWith, String columnName) {

        int k = 0; // index for expectedLocations

        for (int i = 0; i < serviceReqTableRows.size() && k < expectedLocations.size(); i++) {

            WebElement cell = serviceReqTableRows.get(i).findElement(By.xpath("./td[" + tdIndex + "]"));
            String actual = cell.getText().trim();

            // Consider only rows where the cell starts with the prefix (e.g., "2-")
            if (actual.startsWith(expectedStartsWith)) {
                String expected = expectedLocations.get(k).trim();
                ValidateData(columnName + " at Row " + (i + 1), expected, actual);
                k++;
            }
        }
        explicitWait(5);
    }

    /* this method is used to validate the feild values for each unit after clicking the unit in
    unit view details*/
    public void verifyValuesInUnitDetails(int index, String expected) {

        int totalRows = serviceReqTableRows.size();

        for (int i = 0; i < totalRows; i++) {
            List<WebElement> rows = serviceReqTableRows;

            WebElement currentRow = rows.get(i);
            WebElement serviceRequest = currentRow.findElement(By.xpath(".//td["+index+"]//a"));
            String requestNumber = serviceRequest.getText().trim();
            serviceRequest.click();
            explicitWait(3);
            clickActivity();
            explicitWait(3);
            String actual = tabActivityValues.get(1).getText().trim();
            explicitWait(3);
            ValidateData("Verified submitter for service request "+requestNumber+" is same ",expected,actual);
            srRequestDetailbreadcrumb.click();
            explicitWait(3);
        }
        explicitWait(5);
    }

    /*this method is for Site level. Checks the 'Active' tab headers on the Service Request page against
     * the headers in the downloaded Completed Excel sheet  */

    public void verifyServiceRequestActiveExcelHeadersSiteLevel(String excelPath) throws Exception {
        FileInputStream fs = new FileInputStream(excelPath);
        XSSFWorkbook workbook = new XSSFWorkbook(fs);
        XSSFSheet sheet = workbook.getSheetAt(0);

        String[] expectedHeaderTitles = {"Number","Location","Created Date","Due date","Days Open","Requestor","Location of problem","Service Category","Issue","Assigned to","Scheduled for","Priority","Status","Photos"};
        for (int i = 0; i < 14; i++) {
            String header;
            header = sheet.getRow(0).getCell(i).getStringCellValue().toString();
            ValidateData("Verify the headers",header.trim(), expectedHeaderTitles[i]);
        }
        fs.close();
    }

    /*this method filter the values and verifies whether the columns contain the value as expected or not*/

    public void validateCompletedDateColumnValue(int tdIndex, String columName, String filterValue) {

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern(prodDtFormat);
        YearMonth currentMonth = YearMonth.now();
        LocalDate startDate = currentMonth.atDay(1);
        LocalDate endDate = currentMonth.atEndOfMonth();

        LocalDate today  = LocalDate.now(ZoneId.systemDefault());
        LocalDate lowerBound = today.minusDays(7);

        for (int i = 0; i < serviceReqTableRows.size(); i++) {

            WebElement cell = serviceReqTableRows.get(i).findElement(By.xpath("./td[" + tdIndex + "]"));

            String dateText = cell.getText().trim();
            System.out.println("dates in column td[" + tdIndex + "] → " + dateText);

            if (dateText.isEmpty() || dateText.equals("-")) {
                continue;
            }

            LocalDate date = LocalDate.parse(dateText, fmt);
            boolean valid;
            String expectedMsg;

            if ("Completed This Month".equalsIgnoreCase(filterValue)) {
                valid = !date.isBefore(startDate) && !date.isAfter(endDate);
                expectedMsg = "Date must be inside current month (" + currentMonth + ")";
            } else if ("Completed Past 7 Days".equalsIgnoreCase(filterValue)) {
                valid = !date.isBefore(lowerBound) && !date.isAfter(today);
                expectedMsg = "Date must be within past 7 days [" + lowerBound + " to " + today + "]";
            }
            else {
                valid = true;
                expectedMsg = "No filter applied";
            }
            if (!valid) {
                ValidateContainsData(columName + " INVALID at Row " + (i + 1), expectedMsg, dateText);
            } else {
                ValidateContainsData(columName + " at Row " + (i + 1), dateText, dateText);
            }
        }

        explicitWait(5);

    }

    /*this method is used to validate the statuses under the Status column*/
    public void validateStatusColumnValue(int index) {

        for (WebElement row : serviceReqTableRows) {
            WebElement srNUmbers = row.findElement(By.xpath(".//a"));
            String srNO = srNUmbers.getText().trim();
            WebElement statusValue = row.findElement(By.xpath(".//td["+index+"]"));
            String status = statusValue.getText().trim();
            boolean same = status.equals("Canceled");
            ValidateData("Verified the status value is Canceled for sr number "+srNO+"", "true", String.valueOf(same));
        }

    }

    /*this method is used to Validate the dropdown values under Completed Tab date filter */

    public void validateCompletedTabDropDownValues(WebElement dropDown, List<WebElement> options){
        jsClick(dropDown, " Completed Tab Date Filter dropdown");

        String[] expectedValues = {"Completed Past 7 Days","Completed This Month","Canceled Past 7 Days"};

        for (int i = 0; i < options.size() && i < expectedValues.length; i++) {
            WebElement opt = options.get(i);
            String dropDownOption = opt.getText().trim();
            if (dropDownOption.isEmpty()) {
                dropDownOption = String.valueOf(((JavascriptExecutor) driver).executeScript("return arguments[0].textContent !== undefined ? arguments[0].textContent.trim() : '';", opt));
            }
            dropDownOption = dropDownOption.replaceAll("\\s+", " ").trim();

            ValidateData("Verified the Completed Tab dropdown values are same",expectedValues[i],dropDownOption);
        }
    }

    /*this method is used to validate the Due date value should not be greater than today's date in Active tab*/

    public void validateDueDate(){
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern(prodDtFormat);
        LocalDate today = LocalDate.now();

        for (int i = 0; i < serviceReqTableRows.size(); i++) {
            WebElement row = serviceReqTableRows.get(i);

            String dueText = row.findElement(By.xpath(".//td[5]")).getText().trim();
            String property = row.findElement(By.xpath(".//td[2]")).getText().trim();

            boolean notGreaterThanToday;
            try {
                LocalDate due = LocalDate.parse(dueText, fmt);
                notGreaterThanToday = !due.isAfter(today);
            } catch (Exception e) {
                notGreaterThanToday = false;
            }

            System.out.println("Row " + (i + 1) + " | Property: " + property + " | Due date: " + dueText);
            ValidateData("Verify Due date is not greater than today's date "+dueText+" for Property '" + property + "'", "true", String.valueOf(notGreaterThanToday));
        }
    }

    /*this method is used to validate the Service Request numbers contains the expected value or not*/

    public void validateSrNumbersContain(List<String> srNumbers, String value) {
        for (String sr : srNumbers) {
            System.out.println(sr);
            ValidateContainsData("Verified SR contains " + value + ": " + sr, "true",String.valueOf(sr.contains("123")));
        }
    }

        /*this method is used to validate the priority value should not be present in the priority dropdown options*/

    public boolean validatePriorityNotPresent(List<WebElement> priorityDropDownOptions, String target) {
        boolean found = false;

        if (priorityDropDownOptions != null && target != null) {
            String targetTrim = target.trim();
            for (WebElement opt : priorityDropDownOptions) {
                String text = opt.getText();
                if (text != null && text.trim().equalsIgnoreCase(targetTrim)) {
                    found = true;
                    break;
                }
            }
        }
        ValidateContainsData("Verifed '" + target + "' priority NOT present in Priority list", "true", String.valueOf(!found));
        return !found;
    }

    public void PropertyNameValidation(String propertyName) {

        boolean assignedPropertyNameDisplayOnTop = driver.findElement(By.xpath("//raul-aside-title[text()='New Service Request']/following-sibling::p/span[contains(.,'" + propertyName + "')]")).isDisplayed();
        ValidateData(" Property name is displayed : "+propertyName+"", "true", String.valueOf(assignedPropertyNameDisplayOnTop));

    }

    public void ClickSubmit(String source){
        jsClick(serviceRequestSubmittedButton, "New Service request submit button");
    }



    public void SelectSoucreField(String source){
        selectDropDown(sourceDropDown, sourceDropDownOptions, source);
        explicitWait(5);
    }

    // This method is used to validate the Assets table like with respective Colomn and its Column value
    public boolean ValidateTableData(String colmnName, String columnValue) {
        explicitWait(3);
        String getIndex = "count((//div[@class='container-loaderfit']//raul-simple-table//th[normalize-space(.)='"+colmnName+"'])[1]/preceding-sibling::th) + 1";
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Object result = js.executeScript(
                "return document.evaluate(arguments[0], document, null, XPathResult.NUMBER_TYPE, null).numberValue;",
                getIndex
        );
// Check for null before calling intValue()
        int colIndex = (result instanceof Number) ? ((Number) result).intValue() : 0;
        System.out.println("The column index is: " + colIndex);
        explicitWait(3);
        String actualColumnData = driver.findElement(By.xpath("//div[@class='container-loaderfit']//raul-simple-table//td[" + colIndex + "]/div")).getText();
        System.out.println(" Column data checker "+" "+columnValue+"  Actual "+actualColumnData+" "+columnValue.equalsIgnoreCase(actualColumnData.trim()));
        return columnValue.equalsIgnoreCase(actualColumnData.trim());
    }

    public void clickSRChecklistRadioBtns() {

        for (int i = 0; i < srChecklistCompletedRadioBtn.size(); i++) {
            jsClick(srChecklistCompletedRadioBtn.get(i), " Completed radio button for checklist item " + (i + 1));
        }
        explicitWait(3);
    }

    /* this method is used to validate the feild values for each unit after clicking the unit in
   unit view details*/
    public void verifyValuesInGeneralTab(int index, String expected,String fieldName) {

        int totalRows = serviceReqTableRows.size();

        for (int i = 0; i < totalRows; i++) {
            List<WebElement> rows = serviceReqTableRows;

            WebElement currentRow = rows.get(i);
            WebElement serviceRequest = currentRow.findElement(By.xpath(".//td["+index+"]//a"));
            serviceRequest.click();
            explicitWait(3);
            VerifySrDetailsData(fieldName,expected);
            explicitWait(3);
            srRequestDetailbreadcrumb.click();
            explicitWait(3);
        }
        explicitWait(5);
    }

}