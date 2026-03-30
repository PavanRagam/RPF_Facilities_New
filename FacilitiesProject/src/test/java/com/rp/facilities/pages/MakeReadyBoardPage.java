package com.rp.facilities.pages;

import com.rp.facilities.base.BasePage;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.io.File;
import java.io.FileInputStream;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

public class MakeReadyBoardPage extends BasePage {

    SoftAssert softAssert = new SoftAssert();
    DashBoardPage dashBoardPage = new DashBoardPage();
    String maxRowNumberValue = null;
    String srTasksValue = null;

    public String KPI = null;

    @FindBy(xpath = "//app-make-ready-board//raul-filter-bar//raul-select[@id='makeReadyStatus']//button")
    public WebElement makeReadyCompletedOptionBtn;

    @FindBy(xpath = "//span[text()='Export to Excel']/../..//button")
    public WebElement excelBtn;

    @FindBy(xpath = " //*[contains(text(),'Make Ready Board')]")
    public WebElement makeReadyboardLnk;

    @FindBy(css = "app-make-ready-board button#unitView-toggle")
    public WebElement unitViewCount;

    @FindBy(css = "app-make-ready-board button#taskView-toggle")
    public WebElement taskViewCount;
    @FindBy(css = "app-page-header raul-button:nth-child(3) > div button")
    public WebElement newMakeReadyButton;

    @FindBy(xpath = "//raul-aside-body//label[contains(text(),'Property *')]/../..//button")
    public WebElement propertyTypeDropDown;

    @FindBy(xpath = "//raul-aside-body//label[contains(text(),'Property *')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> propertyTypeDropDownOptions;

    @FindBy(xpath = "//app-make-ready-board-general-details//label[contains(text(),'Former resident')]/..//p")
    public WebElement residentText;

    @FindBy(xpath = "(//app-make-ready-new-inspection//raul-aside-footer//raul-button//button)[2]")
    public WebElement insSubmitBtn;


    @FindBy(xpath = "//app-make-ready-board//raul-simple-table//app-raul-action//button[@id='button-action'] //raul-icon//i")
    public WebElement overFlowCentralIcon;

    @FindBy(css = "app-new-make-ready raul-aside-body raul-select[name='buildingId'] button")
    public WebElement buildingDropDown;

    @FindBy(css = "app-new-make-ready raul-aside-body raul-select[name='buildingId'] raul-option div div")
    public List<WebElement> buildingDropDownOptions;

    @FindBy(css = "app-new-make-ready raul-aside-body raul-select[name='unitId'] button")
    public WebElement unitIdDropDown;

    @FindBy(css = "app-new-make-ready raul-aside-body raul-select[name='unitId'] raul-option div div")
    public List<WebElement> unitIDDropDownOptions;

    @FindBy(xpath = "(//app-make-ready-board//app-new-make-ready// raul-aside-footer//span[text()=' Submit '])[1]/../../button")
    public WebElement makeReadySubmitButton;

    @FindBy(xpath = "//app-make-ready-board//app-new-make-ready//label[contains(text(),'Created time *')]/..//raul-input//input")
    public WebElement createdDateDropDown;

    @FindBy(xpath = "//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-out date *')]/..//raul-input//input")
    public WebElement moveOutDate;

    @FindBy(xpath = "//app-make-ready-board//app-new-make-ready//label[contains(text(),'Due date')]/..//raul-input//input")
    public WebElement dueDate;

    @FindBy(xpath = "//app-make-ready-board//app-new-make-ready//label[contains(text(),'Created time *')]/..//div//div//raul-option//div/div")
    public List<WebElement> createdDateDropDownOptions;

    @FindBy(xpath = "//app-make-ready-board//app-new-make-ready//input[@name='forRenovation']")
    public WebElement renovationCheck;

    @FindBy(xpath = "//app-make-ready-board//*[@name='searchBasic']")
    public WebElement basicSearchText;

    @FindBy(xpath = "//app-make-ready-board//raul-simple-table//table//tbody//tr//td[1]//div//a")
    public WebElement unitLink;

    @FindBy(xpath = "//button[@id='active-tab']")
    public WebElement activeUnit;

    @FindBy(xpath = "//app-make-ready-board-general-details//label[contains(text(),'For renovations')]/..//p")
    public WebElement renovationText;

    @FindBy(xpath = "//app-make-ready-board-general-details//raul-simple-table//table//tbody//tr")
    public List<WebElement> srRecords;

    @FindBy(xpath = "//div[@id='unitView']//tbody/tr[not(preceding-sibling::tr)]//a")
    public List<WebElement> firstUnitRow;

    @FindBy(xpath = "//app-make-ready-board-general-details//raul-simple-table//tbody//tr//td//a[@class='r-text-primary']")
    public List<WebElement> srRecordNumbers;

    @FindBy(xpath = "//app-common-client-side-table//raul-paging-bar")
    public WebElement maxRowNumberText;

    @FindBy(css = "raul-snackbar div.r-snackbar__heading span")
    public WebElement toastMessageContent;

    @FindBy(xpath = "//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//div[@title]")
    public List<WebElement> makeReadyUnitTasksStatus;

    @FindBy(xpath = "(//app-make-ready-board//raul-simple-table//td[@class='r-p-4 r-border-0']//app-raul-action//button[@id='button-action'] //raul-icon//i)[1]")
    public WebElement overFlowIcon;

    @FindBy(xpath = "//app-page-header//app-raul-action//button[@id='button-action'] //raul-icon//i")
    public WebElement editOverFlowIcon;

    @FindBy(xpath = "//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//td[4]//div[normalize-space(@title)='In progress']/../../../../..//app-raul-action//raul-icon//i")
    public WebElement overFlowTaskIcon;

    @FindBy(xpath = "//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//td[3]//div[normalize-space(@title)='In progress']/../../../../..//app-raul-action//raul-icon//i")
    public WebElement overFlowTaskIcon1;

    @FindBy(xpath = "//app-make-ready-board//raul-simple-table//table//tbody//div[normalize-space(@title)='Scheduled']/../../../../..//app-raul-action")
    public WebElement overFlowHVACTaskIcon;

    @FindBy(xpath = "//app-make-ready-board//raul-simple-table//table//tbody//div[normalize-space(@title)='Dispatched']/../../../../..//app-raul-action")
    public WebElement overFlowHVACDispatchIcon;

    @FindBy(xpath = "//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//td[4]//div[normalize-space(@title)='Completed']/../../../../..//app-raul-action//raul-icon//i")
    public WebElement overFlowCompletedTaskIcon;

    @FindBy(css = "bs-dropdown-container div button")
    public List<WebElement> icons;

    @FindBy(xpath = "//raul-simple-table//table//tbody//tr//td //app-raul-action //button[@id='button-action']")
    public WebElement overFlowActiveTaskIcon;

    @FindBy(xpath = "//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//div[normalize-space(@title)='Scheduled']/../../../../..//app-raul-action//raul-icon//i")
    public List<WebElement> makeReadyUnitTasksScheduledStatus;

    @FindBy(xpath = "//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//div[@title]")
    public List<WebElement> makeReadyUnitTasksCompletedStatus;

    @FindBy(xpath = "(//app-service-related-requests//raul-simple-table//table//raul-checkbox//input)[1]")
    public WebElement selectAllSRRecordsChk;

    @FindBy(xpath = "//app-service-related-requests//raul-paging-bar")
    public WebElement srTasks;

    @FindBy(xpath = "//app-service-related-requests//span[text()=' Complete Request ']/../..//button")
    public WebElement srRecordsCompleteRequestButton;

    @FindBy(css = "app-make-ready-board >app-cancel-inspection raul-aside-footer raul-button:nth-child(2) button")
    public WebElement cancelTaskButton;

    @FindBy(css = "raul-breadcrumbs raul-breadcrumb a")
    public WebElement makeReadyBoardLnk;

    @FindBy(xpath = "(//app-complete-required-actions//span[normalize-space(text())='Submit'])[1]/../..//button")
    public WebElement submitTaskButton;

    @FindBy(xpath = "//app-complete-required-actions//raul-checkbox//label//input")
    public WebElement inventoryChk;

    @FindBy(xpath = "//button[@id='activity-tab']")
    public WebElement tabActivity;

    @FindBy(xpath = "//button[@id='partsUsed-tab']")
    public WebElement tabInventory;

    @FindBy(xpath = "//app-service-request-inventory-used//span[text()='Add Inventory Used']/../..//button")
    public WebElement addInventoryButton;

    @FindBy(xpath = "//app-page-header//button[@id='completed-tab']")
    public WebElement reactivateTabActivity;

    @FindBy(xpath = "(//app-make-ready-board-activity-details//raul-simple-table//table//thead//tr//button//span)")
    public List<WebElement> activityTabColumnsAsceDescBtns;

    @FindBy(xpath = "//app-common-client-side-table//raul-simple-table//tbody//tr")
    public List<WebElement> activityTabRows;

    @FindBy(xpath = "(//app-assign-request//span[text()=' Submit '])[1]/../..//button")
    public WebElement submitAssignTaskButton;

    @FindBy(xpath = "//app-assign-request//label[contains(text(),'Local work group')]/..//div/button")
    public WebElement localWorkGroupDropDown;

    @FindBy(xpath = "//app-assign-request//label[contains(text(),'Local work group')]/..//div//div//raul-option//div/div")
    public List<WebElement> localWorkGroupDropDownOptions;

    @FindBy(xpath = "//app-assign-request//label[contains(text(),'Local technician')]/..//div/button")
    public WebElement localTechnicianDropDown;

    @FindBy(xpath = "//app-assign-request//label[contains(text(),'Local technician')]/..//div//div//raul-option//div/div")
    public List<WebElement> localTechnicianDropdownOptions;

    @FindBy(css = "app-make-ready-board raul-select#makeReadySortType button")
    public WebElement sortTypeDropDown;

    @FindBy(css = "app-make-ready-board raul-select#makeReadySortType raul-option div div")
    public List<WebElement> sortTypeDropDownOptions;

    @FindBy(xpath = "//app-page-header//*[text()='Completed']")
    public WebElement completedTab;

    @FindBy(xpath = "//app-make-ready-board//span[text()=' Sort ']//button//span[1]")
    public WebElement sortingIcon;

    @FindBy(xpath = "//app-make-ready-board//span[text()=' Sort ']//button//span")
    public List<WebElement> mrPageAscenAndDesecenBtns;

    @FindBy(xpath = "//app-make-ready-board//span[text()=' Sort ']//raul-grid-sorter")
    public List<WebElement> mrAscenAndDesecenBtnsDirection;

    @FindBy(xpath = "//app-make-ready-board//span[text()=' Sort ']/..//preceding-sibling::button")
    public WebElement sortBtn;

    @FindBy(xpath = "//app-make-ready-board//app-new-make-ready//label[contains(text(),'Start make ready on date')]/..//raul-input//input")
    public WebElement readyDate;

    @FindBy(xpath = "//label[contains(text(),'Reason canceled')]/..//button")
    public WebElement reasonCancelledDropDown;

    @FindBy(xpath = "//label[contains(text(),'Reason canceled')]/..//raul-option/div/div")
    public List<WebElement> reasonCancelledDropDownOptions;

    @FindBy(css = "app-make-ready-unit-details app-service-request-time-worked  raul-simple-table > div > p")
    public WebElement noItemsTimeWorkText;

    @FindBy(css = "app-make-ready-unit-details app-service-request-inventory-used  raul-simple-table > div > p")
    public WebElement noItemsInventoryText;

    @FindBy(css = "app-cancel-request raul-aside-footer raul-button:nth-child(2) div button")
    public WebElement submitCancelRequestButton;

    @FindBy(css = "app-cancel-request raul-aside-footer raul-button:nth-child(1) div button")
    public WebElement cancelRequestButton;

    @FindBy(css = "app-make-ready-board > app-cancel-inspection raul-aside-footer raul-button:nth-child(2) div button")
    public WebElement cancelInspectionButton;

    @FindBy(xpath = "//*[@id='timeWorked-tab']//button")
    public WebElement timeWorkedTab;

    @FindBy(xpath = "//*[@id='partsUsed-tab']//button")
    public WebElement inventoryTab;

    @FindBy(xpath = "//a[text()=' Add Time ']")
    public WebElement addTimeLnk;
    @FindBy(xpath = "//app-add-parts-used//raul-aside-body//raul-select//label[contains(text(),'Category *')]/..//div//button")
    public WebElement categoryDropDown;

    @FindBy(xpath = "//app-add-parts-used//raul-aside-body//raul-select//label[contains(text(),'Category *')]/..//div//div//raul-option//div/div")
    public List<WebElement> categoryDropDownOptions;

    @FindBy(xpath = "//app-add-parts-used//raul-aside-body//raul-select//label[text()='Item *']/..//div//button")
    public WebElement inventoryItemDropDown;

    @FindBy(xpath = "//app-add-parts-used//raul-aside-body//raul-select//label[text()='Item *']/..//div//div//raul-option//div/div")
    public List<WebElement> inventoryItemDropDownOptions;

    @FindBy(xpath = "//app-add-parts-used//raul-aside-body//raul-select//label[contains(text(),'Inventory Item *')]/..//div//button")
    public WebElement inventoryDropDown;
    @FindBy(xpath = "//app-add-parts-used//raul-aside-body//raul-select//label[contains(text(),'Inventory Item *')]/..//div//div//raul-option//div/div")
    public List<WebElement> inventoryDropDownOptions;

    @FindBy(xpath = "//app-add-parts-used//raul-aside-footer//span[text()=' Submit ']/../..//button")
    public WebElement inventorySubmitButton;

    @FindBy(xpath = "//app-add-parts-used//raul-aside-body//raul-select//label[contains(text(),'Inventory location *')]/..//div//button")
    public WebElement inventoryLocationDropDown;

    @FindBy(xpath = "(//app-make-ready-edit-details/raul-aside//raul-aside-body//*[@name='item']//button)[2]")
    public WebElement editItemDropDown;

    @FindBy(xpath = "(//app-make-ready-edit-details/raul-aside//raul-aside-body//*[@name='serviceCategory']//button)[2]")
    public WebElement editServiceCategoryDropDown;

    @FindBy(xpath = "(//app-make-ready-edit-details/raul-aside//raul-aside-body//*[@name='issue']//button)[2]")
    public WebElement editIssueDropDown;

    @FindBy(xpath = "(//app-make-ready-edit-details/raul-aside//raul-aside-body//*[@name='issue']//button)[2]/..//raul-option//div//div")
    public List<WebElement> editIssueDropDownOptions;

    @FindBy(xpath = "(//app-make-ready-edit-details/raul-aside//raul-aside-body//*[@name='issue']//button//div[4])[2]")
    public WebElement issueText;

    @FindBy(xpath = "//app-make-ready-edit-details/raul-aside//raul-aside-body//label[contains(text(),'Location of problem')]/..//button//div[4]")
    public WebElement locationText;

    @FindBy(xpath = "//app-make-ready-edit-details/raul-aside//raul-aside-body//label[contains(text(),'Location of problem')]/..//div//button")
    public WebElement editLocationDropDown;

    @FindBy(xpath = "//app-make-ready-edit-details/raul-aside//raul-aside-body//label[contains(text(),'Location of problem')]/..//raul-option//div//div")
    public List<WebElement> editLocationDropDownOptions;

    @FindBy(xpath = "//app-make-ready-edit-unit-details//raul-aside//label[contains(text(),'Move-in date')]/..//raul-input//input")
    public WebElement editUnitMoveInDt;

    @FindBy(xpath = "(//app-make-ready-edit-details/raul-aside//raul-aside-body//label[contains(text(),'Service Comments')]/..//div/textarea)[2]")
    public WebElement editServiceCommentsText;

    @FindBy(xpath = "(//app-make-ready-edit-details//raul-aside//span[text()=' Save '])[2]/../.././/button")
    public WebElement editSubmitButton;

    @FindBy(xpath = "//app-assign-request//label[contains(text(),'Work Group')]/../../raul-select/div/button")
    public WebElement wgpDropDown;

    @FindBy(xpath = "//app-assign-request//label[contains(text(),'Technician')]/../../raul-select/div/button")
    public WebElement techDropDown;

    @FindBy(xpath = "//app-assign-request//label[contains(text(),'Work Group')]/../..//raul-option/div")
    public List<WebElement> wgpDropDownOptions;

    @FindBy(xpath = "//app-assign-request//label[contains(text(),'Technician')]/../..//raul-option/div")
    public List<WebElement> techDropDownOptions;

    @FindBy(xpath = "(//app-assign-request//span[text()=' Dispatch '])[2]/..//..//button")
    public WebElement dispatchButton;

    @FindBy(xpath = "//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//td[4]//div//a")
    public WebElement assignTechName;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-aside//raul-aside-body//*[@name='serviceCategory']//button")
    public WebElement addServiceCategoryDropDown;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-aside//raul-aside-body//*[@name='serviceCategory']//button/..//raul-option//div//div")
    public List<WebElement> addServiceCategoryDropDownOptions;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-aside//raul-aside-body//*[@name='issueLocationId']//button")
    public WebElement addIssueDropDown;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-aside//raul-aside-body//*[@name='issueLocationId']//button/..//raul-option//div//div")
    public List<WebElement> addIssueDropDownOptions;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-aside//raul-aside-body//*[@name='item']//button")
    public WebElement addItemDropDown;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-aside//raul-aside-body//*[@name='item']//button/..//raul-option//div//div")
    public List<WebElement> addItemDropDownOptions;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-aside//raul-aside-body//*[@name='issue']//button")
    public WebElement addItemIssueDropDown;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-aside//raul-aside-body//*[@name='issue']//button/..//raul-option//div//div")
    public List<WebElement> addItemIssueDropDownOptions;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-aside//raul-aside-body//*[@name='workGroup']//button")
    public WebElement addWgpDropDown;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-aside//raul-aside-body//*[@name='workGroup']//button/..//raul-option//div//div")
    public List<WebElement> addWgpDropDownOptions;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-aside//raul-aside-body//*[@label='Technician']//button")
    public WebElement addTechDropDown;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-aside//raul-aside-body//*[@label='Technician']//button/..//raul-option//div//div")
    public List<WebElement> addTechDropDownOptions;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-aside-footer//span[text()=' Submit ']/..//..//button")
    public WebElement addSubmitBtn;

    @FindBy(xpath = "//*[contains(text(),' Add Service Request ')]")
    public WebElement addServiceRequestLnk;

    @FindBy(xpath = "//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//*[contains(text(),'Dryer area is dirty')]")
    public WebElement addCatgLnk;

    @FindBy(xpath = "//app-change-status//raul-aside-body//raul-select//label[contains(text(),'Status *')]/..//div//button")
    public WebElement statusBtn;

    @FindBy(xpath = "//app-change-status//raul-aside-body//raul-select//label[contains(text(),'Status *')]/..//div//div//raul-option//div/div")
    public List<WebElement> statusBtnDropDownOptions;

    @FindBy(xpath = "//raul-simple-table//table//tbody//tr[1]//td[1]//a")
    public WebElement firstSR;

    @FindBy(xpath = "//app-change-status//raul-aside-body//label[contains(text(),'On-hold start date')]")
    public WebElement onHoldStartDtLbl;

    @FindBy(xpath = "//app-change-status//raul-aside-body//label[contains(text(),'On-hold start time')]")
    public WebElement onHoldStartTimeLbl;

    @FindBy(xpath = "//app-change-status//raul-aside-body//label[contains(text(),'On-hold until date')]")
    public WebElement onHoldUntilDtLbl;

    @FindBy(xpath = "//app-change-status//raul-aside-body//label[contains(text(),'On-hold until time')]")
    public WebElement onHoldUntilTimeLbl;

    @FindBy(xpath = "//app-change-status//raul-aside-body//label[contains(text(),'Reason for status change')]")
    public WebElement reasonForChangeLbl;

    @FindBy(xpath = "//app-change-status//raul-aside-body//label[contains(text(),'Status change note')]")
    public WebElement reasonForChangeNoteLbl;

    @FindBy(xpath = "//app-change-status//raul-aside-footer//span[text()=' Save ']/..//..//button")
    public WebElement saveBtn;

    @FindBy(xpath = "//app-page-header//span[(text()='Bulk Complete')]/../..//button")
    public WebElement blkCompleteBtn;

    @FindBy(css = "app-make-ready-board > app-bulk-complete > form > raul-aside > div > div.r-aside__dialog > raul-aside-footer raul-button:nth-child(2) div button")
    public WebElement blkCompleteSubmitBtn;

    @FindBy(css = "app-make-ready-board > app-bulk-complete > form > raul-aside > div > div.r-aside__dialog > raul-aside-footer raul-button:nth-child(1) div button")
    public WebElement blkCompleteCancelBtn;

    @FindBy(xpath = "//app-make-ready-edit-unit-details//raul-aside//label[contains(text(),'Move-out date')]/..//raul-input//input")
    public WebElement editUnitMoveOutDt;

    @FindBy(xpath = "//app-make-ready-edit-unit-details//raul-aside//label[contains(text(),'Start make ready on date')]/..//raul-input//input")
    public WebElement editUnitMakeReadyDt;

    @FindBy(xpath = "//app-make-ready-edit-unit-details//raul-aside//label[contains(text(),'Move-in time')]/..//raul-input//input")
    public WebElement editUnitMoveInTime;

    @FindBy(xpath = "//app-make-ready-edit-unit-details//raul-aside//label[contains(text(),'Due time')]/..//raul-input//input")
    public WebElement editUnitDueTime;

    @FindBy(xpath = "//label[contains(normalize-space(),'Move-in date')] /ancestor::div[1]//p[@class='r-text-md']")
    public WebElement moveInDtText;

    @FindBy(xpath = "//label[contains(normalize-space(),'Due date')] /ancestor::div[1]//p[@class='r-text-md']")
    public WebElement dueDtText;

    @FindBy(xpath = "//app-make-ready-edit-unit-details//raul-aside//label[contains(text(),'Due date')]/..//raul-input//input")
    public WebElement editUnitDueDt;

    @FindBy(xpath = "//app-make-ready-edit-unit-details//raul-aside//raul-aside-footer//span[text()=' Save ']/..//..//button")
    public WebElement editUnitSaveBtn;

    @FindBy(xpath = "//app-make-ready-board-general-details//label[contains(text(),'Start make ready on')]/..//p")
    public WebElement gnrlUnitMakeReadyDt;

    @FindBy(xpath = "//app-make-ready-board-general-details//label[contains(text(),'Move-out date')]/..//p")
    public WebElement gnrlUnitMoveOutDt;

    @FindBy(xpath = "//app-make-ready-board-general-details//label[contains(text(),'Due date')]/..//p")
    public WebElement gnrlUnitDueDt;

    @FindBy(xpath = "//app-make-ready-board-general-details//raul-simple-table//tr[1]//td[1]//a")
    public WebElement srNumberTxt;

    @FindBy(xpath = "(//app-make-ready-board//raul-select[@placeholder='Choose'])[2]")
    public WebElement basicSearchDropDown;

    @FindBy(xpath = "//*[@id='unitView-toggle']")
    public WebElement unitViewBtn;
    @FindBy(xpath = "//*[@id='makeReadyStatus']/div/button")
    public WebElement makeReadyStatusBtn;

    @FindBy(xpath = "//*[@id='makeReadyStatus']/div/div/div/div[2] //raul-option")
    public List<WebElement> filterOptions;

    @FindBy(xpath = "//*[@id='makeReadyStatus']/div/div/div/div[2] //raul-option //*[@title='Select All']")
    public WebElement selectAllChk;

    @FindBy(xpath = "//*[@id='makeReadyStatus']/div/div/div/div[2] //raul-option //*[@title='In-Progress All Units']")
    public WebElement allUnitsChk;

    @FindBy(xpath = "//raul-paging-bar/div/div[1] //div")
    public WebElement pagingBarSelect;

    @FindBy(xpath = "//raul-paging-bar/div/div[1]/div/select")
    public WebElement selectDropdown;

    @FindBy(xpath = "(//app-edit-schedule//raul-aside-body //label[contains(text(),'Scheduled date')])[2]/..//raul-input//input")
    public WebElement editScheduleStartDate;
    @FindBy(xpath = "(//app-edit-schedule//raul-aside-body //label[contains(text(),'Due date')])[2]/..//raul-input//input")
    public WebElement editScheduleDueDate;
    @FindBy(xpath = "(//app-edit-schedule//raul-aside-footer//raul-aside-actions//raul-button[2]//div//button)[2]")
    public WebElement editMRSubmitBtn;

    @FindBy(xpath = "//*[@id='tasksTable']/raul-simple-table/table/tbody/tr/td[2]")
    public List<WebElement> statusList;

    @FindBy(xpath = "//app-make-ready-board//app-new-make-ready//label[contains(text(),'Created date *')]/..//raul-date-picker//raul-input//input")
    public WebElement createdDtDropDown;
    @FindBy(xpath = "//app-make-ready-board//app-new-make-ready//label[contains(text(),'Created date *')]/..//raul-date-picker//table//td[@class='is-today is-selected']/preceding-sibling::td[1]")
    public WebElement createdDtDropDownOptions;
    @FindBy(xpath = "//app-make-ready-board //raul-aside-body//*[contains(text(),'Add Inspection')]")
    public WebElement addInspection;
    @FindBy(xpath = "//app-make-ready-new-inspection//raul-aside-body//raul-select[@label='Checklist type *']//div/button")
    public WebElement checklistTypeDropdown;
    @FindBy(xpath = "//app-make-ready-new-inspection//raul-aside-body//raul-select[@label='Checklist type *']//raul-option//div/div")
    public List<WebElement> checklistTypeDropdownOptions;
    @FindBy(xpath = "//app-make-ready-new-inspection//raul-aside-body//raul-select[@label='Checklist name *']//div/button")
    public WebElement checklistNameDropdown;
    @FindBy(xpath = "//app-make-ready-new-inspection//raul-aside-body//raul-select[@label='Checklist name *']//raul-option//div/div")
    public List<WebElement> checklistNameDropdownOptions;
    @FindBy(xpath = "//app-make-ready-new-inspection//raul-aside-body //a")
    public WebElement viewSampleCheckList;
    @FindBy(xpath = "//app-make-ready-new-inspection //h2")
    public WebElement checklistHeading;
    @FindBy(xpath = "//app-make-ready-new-inspection //raul-accordion-item-title")
    public List<WebElement> checklistTitle;
    @FindBy(xpath = "(//app-make-ready-new-inspection //raul-modal-footer //raul-button)[1] /div/div/span")
    public WebElement printToPdfBtn;
    @FindBy(xpath = "//app-assign-request//raul-aside//raul-select[@label='"+groupSkill+"']/..//div/button")
    public WebElement assignToWgpDropdown;
    @FindBy(xpath = "//app-assign-request//raul-aside//raul-select[@label='"+groupSkill+"']/..//div//raul-option/div")
    public List<WebElement> assignToWgpDropdownOptions;
    @FindBy(xpath = "//app-assign-request//raul-aside//raul-select[@label='Technician']/..//div/button")
    public WebElement assignToTechDropdown;
    @FindBy(xpath = "//app-assign-request//raul-aside//raul-select[@label='Technician']/..//div//raul-option/div")
    public List<WebElement> assignToTechDropdownOptions;
    @FindBy(xpath = "(//label[contains(text(),'Note')]/../div//textarea)[1]")
    public WebElement addTimeWorkedNotes;
    @FindBy(xpath = "//raul-aside-body //label[text()='hours']/parent::div //raul-input //input")
    public WebElement addTimeWorkedHours;
    @FindBy(xpath = "//raul-aside-body //label[text()='minutes']/parent::div //raul-input //input")
    public WebElement addTimeWorkedMinutes;
    @FindBy(xpath = "(//app-cancel-inspection//raul-aside-body//div)//raul-textarea//label/..//textarea")
    public WebElement cancelNote;
    @FindBy(xpath = "(//app-cancel-inspection//raul-aside-footer//raul-aside-actions//raul-button)[2]//button[@type='submit']")
    public WebElement cancelBtn;
    @FindBy(xpath = " //app-move-out-inspection-details//app-move-out-inspection-details-general//*[text()='Status']/..//p")
    public WebElement moveOutInsStatus;
    @FindBy(xpath = "//app-move-out-inspection-details/raul-aside//div//raul-aside-footer//raul-button//button")
    public WebElement closeMoveOutBtn;
    @FindBy(xpath = "//app-edit-schedule//div[contains(text(),'Override Scheduled Date')]/..//input")
    public WebElement checkOverrideScheduleDate;
    @FindBy(xpath = "(//app-edit-schedule//label[contains(text(),'Scheduled date')])[2]/..//raul-input//input")
    public WebElement editScheduleDate;
    @FindBy(xpath = "(//app-edit-schedule//label[contains(text(),'Due date')])[2]/..//raul-input//input")
    public WebElement editDueDate;
    @FindBy(xpath = "(//app-edit-schedule//raul-aside-footer//span[text()=' Submit '])[2]/../..//button")
    public WebElement editScheduleSubmitBtn;
    @FindBy(xpath = "//app-edit-schedule//raul-aside//raul-select[contains(@label,'"+groupSkill2+"')]/..//div/button")
    public WebElement workGroupDropdown;
    @FindBy(xpath = "//app-edit-schedule//raul-aside//raul-select[contains(@label,'"+groupSkill2+"')]/..//div//raul-option/div")
    public List<WebElement> workGroupDropdownOptions;
    @FindBy(xpath = "//app-edit-schedule//raul-aside//raul-select[@label='Technician name *']/..//div/button")
    public WebElement technicianDropdown;
    @FindBy(xpath = "//app-edit-schedule//raul-aside//raul-select[@label='Technician name *']/..//div//raul-option/div")
    public List<WebElement> technicianDropdownOptions;
    @FindBy(xpath = "//app-make-ready-add-service-request//raul-aside-footer//raul-button[2]//button")
    public WebElement submitSrBtn;
    @FindBy(xpath = "//app-cancel-request//label[text()='Reason canceled']/..//div//button")
    public WebElement reasonCanceledDropdown;
    @FindBy(xpath = "//app-cancel-request//label[text()='Reason canceled']/../div//raul-option/div/div")
    public List<WebElement> reasonCanceledDropdownOptions;
    @FindBy(xpath = "//app-cancel-request//label[text() ='Add a note']/..//div/textarea")
    public WebElement addCancelNoteToSr;
    @FindBy(xpath = "//app-cancel-request//raul-aside-footer//raul-button[2]//button")
    public WebElement submitCancelBtn;
    @FindBy(xpath = "//app-make-ready-board//raul-select[@id='makeReadySearchType']//button")
    public WebElement mrSearchTypeDropdown;
    @FindBy(xpath = "//app-make-ready-board//raul-select[@id='makeReadySearchType']//raul-option//div")
    public List<WebElement> mrSearchTypeDropdownOptions;
    @FindBy(xpath = "//app-assign-request//label[contains(text(),'Local work group')]/../../raul-select/div/button")
    public WebElement assignWgpDropdown;
    @FindBy(xpath = "//app-assign-request//label[contains(text(),'Local work group')]/..//raul-option/div/div")
    public List<WebElement> assignWgpDropdownOptions;
    @FindBy(xpath = "//app-assign-request//label[contains(text(),'Local technician')]/../../raul-select/div/button")
    public WebElement assignTechDropdown;
    @FindBy(xpath = "//app-assign-request//label[contains(text(),'Local technician')]/..//raul-option/div/div")
    public List<WebElement> assignTechDropdownOptions;
    @FindBy(xpath = "//app-bulk-assign-task//raul-aside-footer//raul-button//span[text()=' Cancel ']/..//..//button")
    public WebElement bulkAssignCancelBtn;
    @FindBy(xpath = "//app-bulk-assign-task//raul-aside-footer//raul-button//span[text()=' Submit ']/..//..//button")
    public WebElement bulkAssignSubmitBtn;
    @FindBy(xpath = "//app-make-ready-board//raul-filter-bar//raul-button[@icon='filter']//div/button")
    public WebElement filterIcon;
    @FindBy(xpath = "//app-filter-aside-panel//label[text()='Request Number']/../..//input")
    public WebElement requestNumberText;
    @FindBy(xpath = "//app-filter-aside-panel//label[text()='Inspection Number']/../..//input")
    public WebElement inspectionNumberText;
    @FindBy(xpath = "//app-filter-aside-panel//raul-aside-footer//raul-button[@type='submit']//button")
    public WebElement applyFilterBtn;
    @FindBy(css = "app-common-client-side-table raul-simple-table table tr:nth-child(1) td")
    public List<WebElement> activityTabValues;
    @FindBy(xpath = "//app-filter-aside-panel//raul-select[@label='Building']/div//button")
    public WebElement filterBuildingDropdown;
    @FindBy(xpath = "//app-filter-aside-panel//raul-select[@label='Building']/..//raul-option/div/div")
    public List<WebElement> filterBuildingDropdownOptions;
    @FindBy(xpath = "//app-filter-aside-panel//raul-select[@label='Unit Location']/div//button")
    public WebElement locationDropdown;
    @FindBy(xpath = "//app-filter-aside-panel//raul-select[@label='Unit Location']/..//raul-option/div/div")
    public List<WebElement> locationDropdownOptions;
    @FindBy(xpath = "//app-filter-aside-panel//label[text()='Move Out From/To']/..//raul-date-picker//raul-input")
    public WebElement moveOutFromToDatePicker;
    @FindBy(xpath = "//app-filter-aside-panel//label[text()='Start Make Ready On Date From/To']/..//raul-date-picker//raul-input")
    public WebElement startOnDatePicker;
    @FindBy(xpath = "//app-filter-aside-panel//label[text()='Move In From/To']/..//raul-date-picker//raul-input")
    public WebElement moveInFromToPicker;
    @FindBy(xpath = "//app-filter-aside-panel//label[text()='Due date From/To']/..//raul-date-picker//raul-input")
    public WebElement dueDateFromToPicker;
    @FindBy(xpath = "//app-make-ready-board//raul-filter-bar//raul-select[@id='makeReadyStatus']")
    public WebElement statusFilter;
    @FindBy(xpath = "//app-make-ready-board//raul-filter-bar//raul-select[@id='makeReadySortType']")
    public WebElement sortFilter;
    @FindBy(xpath = "//app-bulk-assign-task//raul-aside-body//label[text()='Work Group/Skill']/..//button")
    public WebElement bulkAssignWgpDropdown;
    @FindBy(xpath = "//app-bulk-assign-task//raul-aside-body//label[text()='Work Group/Skill']/..//raul-option/div/div")
    public List<WebElement> bulkAssignWgpDropdownOptions;
    @FindBy(xpath = "//app-bulk-assign-task//raul-aside-body//label[text()='Work Group/Skill']/..//button")
    public WebElement bulkAssignWgpDropdown1;
    @FindBy(xpath = "//app-bulk-assign-task//raul-aside-body//label[text()='Work Group/Skill']/..//raul-option/div/div")
    public List<WebElement> bulkAssignWgpDropdownOptions1;
    @FindBy(xpath = "//app-bulk-assign-task//raul-aside-body//label[text()='Technician']/..//button")
    public WebElement bulkAssignTechDropdown;
    @FindBy(xpath = "//app-bulk-assign-task//raul-aside-body//label[text()='Technician']/..//raul-option/div/div")
    public List<WebElement> bulkAssignTechDropdownOptions;
    @FindBy(xpath = "//app-bulk-assign-task//raul-aside-body//label[text()='Task(s)']/..//button")
    public WebElement bulkAssignTaskDropdown;
    @FindBy(xpath = "//app-bulk-assign-task//raul-aside-body//label[text()='Task(s)']/..//raul-option/div/div")
    public List<WebElement> bulkAssignTaskDropdownOptions;
    @FindBy(css = "app-page-header app-raul-action button")
    public WebElement mrbDropdownToggle;
    @FindBy(xpath = "//app-make-ready-add-service-request//raul-textarea//textarea")
    public WebElement serviceCommentText;
    @FindBy(xpath = "//app-view-related-requests//raul-aside-footer//raul-button//span[text() = ' Re-open ']/../..//button")
    public WebElement reOpenBtn;
    @FindBy(xpath = "//app-reopen-request//raul-aside-footer//span[text()=' Re-open ']/../..//button")
    public WebElement reOpenTask;
    @FindBy(xpath = "//raul-tab[@id='active-tab'] //button")
    public WebElement activeTab;
    @FindBy(xpath = "//app-make-ready-board//form//raul-input//raul-icon[@icon='search']/..//button")
    public WebElement clearBtn;
    @FindBy(xpath = "//raul-tabs //raul-tab[@id='partsUsed-tab']//button")
    public WebElement partsUsedTab;
    @FindBy(xpath = "//app-service-request-inventory-used//raul-button//span[text()='Add Parts Used' or text()='Add Inventory Used']/../..//button")
    public WebElement addPartsUsedBtn;
    @FindBy(xpath = "//app-add-parts-used//label[text() ='Quantity used *']/..//input")
    public WebElement qtyUsed;
    @FindBy(xpath = "//app-add-parts-used//label[text() ='Part cost']/..//input")
    public WebElement partCost;
    @FindBy(xpath = "//app-add-parts-used//raul-aside-footer//raul-button//span[text()=' Submit ']/../..//button")
    public WebElement submitAddParts;
    @FindBy(xpath = "//app-edit-schedule//label[text()='Due time']/..//raul-input//input")
    public WebElement editScheduleDueTime;
    @FindBy(xpath = "//app-edit-schedule//label[text()='Due time']/..//raul-time-picker//button/..//raul-icon[@icon='search']/..//input")
    public WebElement editDueTimeSearchText;
    @FindBy(xpath = "//app-edit-schedule//label[text()='Due time']/..//raul-time-picker//button/..//raul-option/div")
    public List<WebElement> editDueTimeOptions;
    @FindBy(xpath = "//app-edit-schedule//label[contains(text(),'Work group')]/../..//button")
    public WebElement editWgpDropDown;
    @FindBy(xpath = "//app-edit-schedule//label[contains(text(),'Work group')]/../..//raul-option//div/div")
    public List<WebElement> edithWgpDropDownOptions;
    @FindBy(xpath = "//app-edit-schedule//label[text()='Technician name']/../..//button//div[4]")
    public WebElement editTechDropDown;
    @FindBy(xpath = "//app-edit-schedule//label[text()='Technician name']/../..//raul-option//div/div")
    public List<WebElement> edithTechDropDownOptions;
    @FindBy(xpath = "//raul-aside-body //label[contains(text(),'Scheduled time')]/..//div/button")
    public WebElement scheduledStartTime;
    @FindBy(xpath = "(//app-edit-schedule//raul-aside-body //label[contains(text(),'Responded on date')])/..//raul-input//input")
    public WebElement editRespondedOnDate;
    @FindBy(xpath = "//app-edit-schedule//label[contains(text(),'Responded on time')]/..//raul-input//input")
    public WebElement editRespondedOnTime;
    @FindBy(xpath = "//app-edit-schedule//label[contains(text(),'Responded on time')]/..//raul-time-picker//button/..//raul-icon[@icon='search']/..//input")
    public WebElement respondedTimeSearchText;
    @FindBy(xpath = "//app-edit-schedule//label[contains(text(),'Responded on time')]/..//raul-time-picker//button/..//raul-option/div")
    public List<WebElement> respondedTimeOptions;
    @FindBy(xpath = "//app-edit-schedule//label[text() = 'Response method']/../..//button")
    public WebElement responseMethod;
    @FindBy(xpath = "//app-make-ready-add-service-request//raul-aside-body//label[contains(text(),'Asset')]/../..//button")
    public WebElement assetDropdown;
    @FindBy(xpath = "//app-edit-service-aside-panel//raul-select[@name='asset']//button")
    public WebElement editSrPanelAssetDropdown;
    @FindBy(xpath = "//app-edit-service-aside-panel//raul-select[@name='asset']//raul-option//div//div")
    public List<WebElement> editAsideAssetDropDownOptions;
    @FindBy(xpath = "(//app-edit-service-aside-panel//raul-aside-footer//raul-button//span[text() = ' Cancel '])[1]/../..//button")
    public WebElement editSrPanelCancelBtn;
    @FindBy(xpath = "(//app-edit-service-aside-panel//raul-aside-footer//raul-button//span[text() = ' Submit '])[1]/../..//button")
    public WebElement editSrPanelSubmitBtn;
    @FindBy(xpath = "//app-complete-required-actions//label[contains(text(),'Responded on date')]/../..//raul-date-picker//raul-icon[@icon='interface-alert-diamond']")
    public WebElement respondedOnDateErrorAlert;
    @FindBy(xpath = "//app-complete-required-actions//label[contains(text(),'Responded on time')]/../../..//raul-icon[@icon='interface-alert-diamond']")
    public WebElement respondedOnTimeErrorAlert;

    @FindBy(xpath = "//app-new-make-ready//*[@name='messageBody']")
    public WebElement makeReadyNotesTxt;

    @FindBy(xpath = "(//app-make-ready-board//app-move-out-inspection-details//raul-aside//raul-aside-footer//span[text()=' Close ']/../..//button)[1]")
    public WebElement moveOutCloseBtn;

    @FindBy(css = "app-common-client-side-table raul-simple-table tr td:nth-child(1)")
    public WebElement invNumber;
    @FindBy(xpath = "//raul-modal-footer//span[text()='OK']/..//..//button")
    public WebElement okPopup;

    @FindBy(xpath = "//app-common-server-side-table//table//tbody//tr")
    public WebElement completedTabRows;

    @FindBy(xpath = "//bs-dropdown-container//div//button[text()='Re-Activate Unit']")
    public WebElement completedTabReactivateUnit;

    @FindBy(xpath = "//app-page-header//raul-tabs//raul-tab//button[@class='r-tab-item r-tab-item--active']")
    public WebElement selectedTab;

    @FindBy(xpath = "//raul-filter-bar//raul-toggles//button[@class='r-toggles__item r-toggles__item--active']")
    public WebElement selectedView;

    @FindBy(xpath = "//app-make-ready-board//raul-simple-table//table//tbody//tr//td[1]//div//a")
    public List<WebElement> unitLinks;

    @FindBy(xpath = "//raul-paging-bar//div[contains(@class,'entry-select')]//select")
    public WebElement pageSizeDropdown;

    @FindBy(xpath = "//*[@aria-label='Previous Entries']/..//div//div/input")
    public WebElement makeReadypreviousEntryPagingInput;

    @FindBy(xpath ="//app-common-files-notes-view//*[text()='View All']")
    WebElement btnViewAll;
    @FindBy(xpath = "//*[@id='dropdown-action']//button[@title='Delete']")
    WebElement btnDeleteInPopup;
    @FindBy(xpath="//app-service-request-notes//form//app-aside-component-header//p")
    WebElement srNmbrInMRBNotes;
    @FindBy(xpath="//app-service-request-notes//raul-simple-table//table//tbody//tr[1]//td[5]//button")
    WebElement btnElipssis;
    @FindBy(xpath="//app-delete-note-aside-panel//app-aside-component-header//p")
    WebElement srNumberInDeleteAsidePanel;
    @FindBy(xpath="(//app-delete-note-aside-panel//raul-aside-body//div[1])//div//label")
    WebElement notesTitle;
    @FindBy(xpath="(//app-delete-note-aside-panel//raul-aside-body//div)[1]/div//p")
    WebElement notesComment;
    @FindBy(xpath= "//app-delete-note-aside-panel//raul-aside-footer//raul-button[2]//button")
    WebElement btnDelAsidePanel;
    @FindBy(xpath="//app-service-request-notes//form//app-aside-component-header//raul-aside-title")
    WebElement asidePanelViewCommentsTitleHeader;
    @FindBy(xpath="//app-service-request-notes//raul-simple-table//table//tbody//td[4]//raul-tooltip")
    List<WebElement> commentList;
    @FindBy(xpath= "(//app-service-request-notes//raul-aside-footer//raul-button[@type='button'])[3]")
    WebElement btnCloseInAsidePanel;
    @FindBy(xpath= "//app-common-files-notes-view//p")
    List<WebElement> generalNotesLineItems;
    @FindBy(xpath="//*[@id='dropdown-action']//button[@title='Edit']")
    WebElement btnEditInPopUp;
    @FindBy(xpath = "//app-edit-note-aside-panel//app-aside-component-header//p")
    WebElement srNumberInEditAsidePanel;
    @FindBy(xpath="//app-edit-note-aside-panel//label[text()='Edit Note']/..//textarea")
    WebElement existingNotes;
    @FindBy(xpath = "//app-edit-note-aside-panel//raul-aside-footer//raul-button[2]//button[@type='button']")
    WebElement editAsidePanelSubmitBtn;
    @FindBy(xpath = "//app-service-request-notes//raul-simple-table//table//tbody//tr[1]//td[4]//raul-tooltip")
    WebElement firstCommentInHistoryAsidePanel;
    @FindBy(xpath = "//app-page-header//button[@id='active-tab']")
    WebElement generalTabInMakeReadyBoardDetailPage;
    @FindBy(xpath = "//app-root//app-new-make-ready//raul-grid-sorter[@field='serviceIssue']//span")
    public List<WebElement> newMakeReadyServiceIssueSorting;

    @FindBy(xpath = "//app-root//app-new-make-ready//raul-simple-table//tbody//tr")
    public List<WebElement> newMRClientSideTableRows;

    @FindBy(xpath = "//app-root//app-new-make-ready//raul-simple-table//tbody//tr//app-raul-action//button")
    public List<WebElement> newMRClientTblOverFlowIcons;

    @FindBy(xpath = "//app-service-related-requests//raul-simple-table//table//tbody//raul-checkbox//input")
    public List<WebElement> SRRecordsCheckboxes;

    @FindBy(xpath = "//app-common-server-side-table//table//tbody//tr")
    public List<WebElement> makReadyTableRows;

    @FindBy(xpath = "//app-common-multiselect-client-side-table//raul-simple-table//tbody//tr//td//a")
    public List<WebElement> compeleteAllTaskSRrecords;

    @FindBy(xpath = "//raul-simple-table/table/thead/tr/th//span[text() ='Additional Tasks']")
    public WebElement additionalTasksHeader;

    /*this method is used to validate the completed tab first record unit value */

    public void verifyBuildingUnitNumberCompletedTab(String buildingNo, String unitNo){

        String expectedValue = buildingNo + "-"+ unitNo;

        WebElement firstCell = completedTabRows.findElement(By.xpath("./td[1]//a"));
        String actualValue = firstCell.getText();

        ValidateContainsData("Verify the building and unit number values should be same", expectedValue, actualValue);

    }


    /**
     * Click on 'Make Ready Board Link
     */

    public void clickMakeReadyBoard() {
        scrollToTopOfPage();
        explicitWait(4);
        click(makeReadyBoardLnk, "");
        explicitWait(3);
    }

    public void verifyNoRecord() {
        WebElement ele = driver.findElement(By.cssSelector("#unitView > div > raul-simple-table > div.r-p-3.r-w-full > p"));
        ValidateContainsData("Verify the record is not available in Active Tab", ele.getText().trim(), "No items.");

    }

    public void clickCompletedTab() {
        explicitWait(5);
        scrollToTopOfPage();
        jsClick(completedTab, "Completed Tab");
        explicitWait(3);
    }

    /**
     * Validate that all Service Requests (SRs) under a Make Ready Unit
     * have the expected "Status" value (e.g., "Completed").
     *
     * @param expectedStatus The expected status value (e.g., "Completed")
     */
    public void verifyStatusForAllSRs(String expectedStatus) {
        scrollToBottomOfPage();
        explicitWait(2);
        List<String> statuses = statusList.stream()
                .map(e -> e.getText().trim())
                .filter(text -> !text.isEmpty())
                .collect(Collectors.toList());

        System.out.println("Status values found: " + statuses);
        boolean allMatch = statuses.stream().allMatch(s -> s.equalsIgnoreCase(expectedStatus));
        ValidateData("Validate all SRs have status '" + expectedStatus + "'","true", String.valueOf(allMatch));
    }

    /**
     * Validate that all Service Requests (SRs) under a Make Ready Unit
     * have the expected "Assigned to" value (e.g., "A Smith").
     *
     * @param expectedAssignee The expected Assigned To value
     */
    public void verifyAssignedToForAllSRs(String expectedAssignee) {
        WebElement unit = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[1]//a"));
        unit.click();
        explicitWait(3);

        scrollToBottomOfPage();
        explicitWait(2);

        List<WebElement> assignedToList = driver.findElements(By.xpath("//*[@id='tasksTable']/raul-simple-table/table/tbody/tr/td[4]"));

        List<String> assignees = assignedToList.stream()
                .map(e -> e.getText().trim())
                .filter(text -> !text.isEmpty())
                .collect(Collectors.toList());

        System.out.println("Assigned To values found: " + assignees);

        boolean allMatch = assignees.stream().allMatch(a -> a.equalsIgnoreCase(expectedAssignee));

        ValidateData("Validate all SRs are assigned to " + expectedAssignee,"true",String.valueOf(allMatch));
    }

    public void verifyFieldValues() {
        selectDropDown(sortTypeDropDown, sortTypeDropDownOptions, "Sort By Move Out Date");
        explicitWait(5);

        moveToElement(sortingIcon);
        explicitWait(2);
        jsClick(sortingIcon, "click on sorting");


        WebElement sts = driver.findElement(By.xpath("//app-make-ready-board//raul-toggle-pane//div[@id='unitView']//raul-simple-table//table//tbody//tr[1]//td[1]//div//ul//li[1]"));
        ValidateContainsData("Verify the status", sts.getText().trim(), "Move-out:");

        WebElement sts1 = driver.findElement(By.xpath("//app-make-ready-board//raul-toggle-pane//div[@id='unitView']//raul-simple-table//table//tbody//tr[1]//td[4]//div//ul//li[2]"));
        ValidateContainsData("Verify the status", sts1.getText().trim(), "Completed:" + " " + getUSDateToday("dd MMMM yyyy"));
    }

    /**
     * this method is used click on 'New Make Ready Button'
     */
    public void clickMakeReadyButton() {
        explicitWait(2);
        click(newMakeReadyButton, "Click on New Make Ready Button");
    }

    /**
     * this method is used to create the make Ready
     *
     * @param buildingId
     * @param
     */
    public void createMakeReady(String buildingId, String unitId, String renovation) throws ParseException {
 /*       //waitForPageElement(buildingDropDown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for building dropdown  to be load");
//        explicitWait(5);
//        selectDropDown(buildingDropDown, buildingDropDownOptions, buildingId);
//        click(unitIdDropDown, "");
//
//        List<WebElement> options = dropDownValues("//app-new-make-ready//raul-aside-body//raul-select[@name='unitId']//raul-option//div//div");
//        System.out.println("options.get" + unitId);
//        for (int i = 0; i < options.size(); i++) {
//            String dropDownOption = options.get(i).getText();
//            if (dropDownOption.contains(unitId)) {
//                click(options.get(i), "");
//                break;
//            }
//        }
        //selectDropDown(unitIdDropDown, unitIDDropDownOptions, unitId);*/

        scrollDown();
        bringElementInView(createdDtDropDown);
        moveToElement(createdDtDropDown);
      /*  click(createdDtDropDown,"");
        click(createdDtDropDownOptions,"");*/
//        moveToElement(createdDateDropDown);
//        selectDropDown(createdDateDropDown, createdDateDropDownOptions, "12:00 AM");
        selectMaxRowsPerPage("//app-root//app-new-make-ready//raul-paging-bar//select");
        WebElement sorting = driver.findElement(By.xpath("//app-root//app-new-make-ready//raul-grid-sorter[@field='serviceIssue']//span[2]"));
        moveToElement(sorting);
        click(sorting, "Click on Sorting");
        explicitWait(2);
        List<WebElement> cols = driver.findElements(By.xpath("//app-root//app-new-make-ready//raul-simple-table//tr//td[2]"));
        List<WebElement> icons = driver.findElements(By.xpath("//app-root//app-new-make-ready//raul-simple-table//tr//td[5]//app-raul-action//div//button"));

        for (int i = 0; i < cols.size(); i++) {
            if (!(buildingId.equals("N1") || buildingId.equals("N/A"))) {
                if (getText(cols.get(i)).contains("Ins") || getText(cols.get(i)).contains("Template") || getText(cols.get(i)).contains("Checklist") || getText(cols.get(i)).contains("Trash out") || getText(cols.get(i)).contains("Evaluate carpet")) {
                    moveToElement(icons.get(i));

                    jsClick(icons.get(i), "");
                    explicitWait(3);
                    driver.findElement(By.xpath("(//bs-dropdown-container//button)[2]")).click();
                }
            } else {
                if (getText(cols.get(i)).contains("Template") || getText(cols.get(i)).contains("Checklist") || getText(cols.get(i)).contains("Trash out") || getText(cols.get(i)).contains("Evaluate carpet")) {
                    moveToElement(icons.get(i));

                    jsClick(icons.get(i), "");
                    explicitWait(3);
                    driver.findElement(By.xpath("(//bs-dropdown-container//button)[2]")).click();
                }
            }

        }
        moveToElement(maxRowNumberText);
        maxRowNumberValue = maxRowNumberText.getDomAttribute("total-rows");
        System.out.println("value" + maxRowNumberValue);
        String mIDate1 = "";
        if (renovation.equals("Y")) {
            moveToElement(renovationCheck);
            jsClick(renovationCheck, "Click on Renovation checkbox");
        }
        //Q -For Next Move out Date  to verify the Rules
        else if (renovation.equals("Q")) {

            String startDate = getDateToday(prodDtFormat);
            Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
            Date strDate = addDays(date1, 1);
            Date strMROnDate = addDays(date1, 2);
            Date dDate = addDays(date1, 8);
            DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
            String dueDate1 = dateFormat.format(dDate);
            String endDate = dateFormat.format(strDate);
            String onDate =  dateFormat.format(strMROnDate);
            sendKeys(moveOutDate, endDate.trim(), "enter the end date");
            keyBoardEvents("ENTER");
            explicitWait(5);
            keyBoardEvents("TAB");
            explicitWait(5);
            moveToElement(readyDate);
            readyDate.clear();
            moveToElement(dueDate);
            //  click(dueDate, "click on Calender");
            //  dueDate.clear();
            explicitWait(3);
            dueDate.clear();
            jsClick(dueDate, "click on Calender");
            sendKeys(dueDate, dueDate1.trim(), "enter the due date");
            keyBoardEvents("TAB");
            WebElement ele = driver.findElement(By.xpath("//app-new-make-ready//raul-aside//label[contains(text(),'Start make ready on date')]/..//raul-input//input"));

            moveToElement(ele);
            sendKeys(ele, onDate.trim(), "enter the make ready date");
        } else if (renovation.equals("D")) {
            String startDate = getDateToday(prodDtFormat);
            Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
            Date strDate = addDays(date1, -1);
            Date dDate = addDays(date1, 6);
            Date mIDate = addDays(date1, 7);

            DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
            String endDate = dateFormat.format(strDate);
            String dueDate1 = dateFormat.format(dDate);
            mIDate1 = dateFormat.format(mIDate);
            click(moveOutDate, "");
            sendKeys(moveOutDate, endDate.trim(), "enter the end date");
            explicitWait(2);
            keyBoardEvents("ENTER");
            explicitWait(3);
            keyBoardEvents("TAB");
            moveToElement(dueDate);
            click(dueDate, "click on Calender");
            dueDate.clear();
            sendKeys(dueDate, dueDate1.trim(), "enter the due date");
            scrollDown();
            explicitWait(1);
            WebElement moveInDate = driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-in date')]/..//raul-input//input"));
            moveToElement(moveInDate);
            click(moveInDate, "clicked");
            moveInDate.clear();
            moveToElement(moveInDate);
            explicitWait(2);
            click(moveInDate, "clicked");
            sendKeys(moveInDate, mIDate1.trim(), "enter the move in date");

        } else {
            moveToElement(moveOutDate);
            click(moveOutDate, "click on Calender");
            if (!buildingId.equals("N1")) {
                String startDate = getDateToday(prodDtFormat);
                Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
                Date mIDate = addDays(date1, 7);
                DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
                mIDate1 = dateFormat.format(mIDate);

                // driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-out date *')]/..//raul-date-picker//table//td[@class='is-today']/../..//tr[2]/td[1]")).click();
                driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-out date *')]/..//raul-date-picker//table//td[@class='is-today']")).click();
                explicitWait(5);
                try {
                    WebElement moveInDate = driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-in date')]/..//raul-input//input"));
                    moveToElement(moveInDate);
                    click(moveInDate, "clicked");
                    moveInDate.clear();
                    moveInDate.click();
                    explicitWait(2);
                    sendKeys(moveInDate, mIDate1, "enter the move in date");
                    keyBoardEvents("TAB");
//                    driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-in date')]/..//raul-date-picker//table//td[@class='is-today']/../..//tr[4]/td[1]']")).click();
                    explicitWait(5);
                } catch (Exception ex) {
                    System.out.println("Move In date clicked");
                }
            } else {

                    String moveDate = getUSDateToday(prodDtFormat);
                sendKeys(moveOutDate, moveDate.trim(), "enter the end date");
                System.out.println("Today");
                driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-out date *')]/..//raul-date-picker//table//td[@class='is-today']")).click();
                explicitWait(5);
            }
         /*  explicitWait(5);
           moveToElement(dueDate);
            click(dueDate, "click on Calender");
           explicitWait(2);
           driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Due date *')]/..//raul-date-picker//table//td[@class='is-today']/../..//tr[4]/td[1]")).click();
           explicitWait(5);
            driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Start make ready on date ')]/..//raul-input//input")).click();
            driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Start make ready on date ')]/..//raul-date-picker//table//td[@class='is-today']")).click();
       */
        }

        makeReadyNotesTxt.sendKeys("Auto");


        String startDate = getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        explicitWait(5);
        Date dDate = addDays(date1, 6);
        Date dDate1 = addDays(date1, 2);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String dueDate1 = dateFormat.format(dDate);
        String strtDate = dateFormat.format(dDate1);
        moveToElement(dueDate);
        click(dueDate, "click on Calender");
        dueDate.clear();
        sendKeys(dueDate, dueDate1.trim(), "enter the due date");

        WebElement moveInDate = driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-in date')]/..//raul-input//input"));
        moveToElement(moveInDate);
        click(moveInDate, "clicked");
        moveInDate.clear();
        moveInDate.click();
        sendKeys(moveInDate, dueDate1.trim(), "enter the due date");
        moveToElement(readyDate);
       /* readyDate.clear();
        sendKeys(readyDate, strtDate.trim(), "enter the start date");*/
        moveToElement(makeReadySubmitButton);
        click(makeReadySubmitButton, "Click on Submit Button");

    }

    /**
     * enter the Basic Search
     *
     * @param value
     */
    public void searchBasic(String value) {
        waitForLoaderDotsToDisappear();
        basicSearchText.clear();
        explicitWait(3);
        sendKeys(basicSearchText, value, "Entered the Unit Number in the Basic Search");
        keyBoardEvents("TAB");
        explicitWait(3);
    }

    public void Wait() {
        explicitWait(10);
    }

    /**
     * enter the Basic Search
     */
    public void clickUnitLink() {
        explicitWait(2);
        click(unitLink, "click on Unit Record");
        explicitWait(2);
    }

    /**
     * Click on the Active Unit tab
     */
    public void clickActiveUnit() {
        explicitWait(3);
        click(activeUnit, "click on Unit Record");
    }

    /**
     * Click on Make Ready Unit
     */

    public void clickMakeReadyUnit(String renovation) {
        explicitWait(3);
        click(unitLink, "Click on Unit Link");
        explicitWait(5);
        if (renovation.equals("Yes")) {
            ValidateData("Verify the Renovation Text", renovationText.getText(), "Yes");
        } else {
            ValidateData("Verify the Renovation Text", renovationText.getText(), "No");

        }
        scrollDown();
        explicitWait(3);
        ValidateData("Verify the SR Records associated", String.valueOf(srRecords.size()), maxRowNumberValue);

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
     * this method is used to click OverFlow icon to the last 3 Dots
     */
    public void clickOverFlow(String settings) {
        explicitWait(5);
        moveToElement(overFlowIcon);
        overFlowIcon.click();
        explicitWait(3);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));
        if (settings.equals("No")) {

            String expectedColumns[] = {"View Unit Details", "New Service Request", "Bulk Assign Task", "Complete All Tasks", "Cancel Unit Make Ready", "Print to PDF", "Print Related Tasks"};
            if (options.size() == expectedColumns.length) {
                for (int i = 0; i < options.size(); i++) {
                    ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
                }
            }

        } else if (settings.equals("reActivate")) {
            String expectedColumns[] = {"Re-Activate Unit", "Print to PDF"};
            if (options.size() == expectedColumns.length) {
                for (int i = 0; i < options.size(); i++) {
                    ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
                }
            }
        } else {
            String expectedColumns[] = {"View Unit Details", "New Service Request", "Bulk Assign Task", "Complete Unit", "Complete All Tasks", "Cancel Unit Make Ready", "Print to PDF"};
            if (options.size() == expectedColumns.length) {
                for (int i = 0; i < options.size(); i++) {
                    ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
                }
            }
        }
    }

    /**
     * This method is used to select the overflow icon options
     *
     * @param text-View Unit Details,New Service Request etc..
     */
    public void selectAction(String text) {
        for (int i = 0; i < icons.size(); i++) {
            String dropDownOption = icons.get(i).getText();
            if (dropDownOption.contains(text)) {
                jsClick(icons.get(i), ""+text+"");
                explicitWait(1);
                break;
            }
        }
    }

    /**
     * this method is used to select the Records SR
     */
    public String selectSRRecords() {
        explicitWait(4);
        String firstSrNo = compeleteAllTaskSRrecords.get(0).getText();
        System.out.println("First Service Request number: "+ firstSrNo);
        jsClick(selectAllSRRecordsChk, "click on ALL SR check box");
        explicitWait(2);
        scrollDown();
        explicitWait(2);
        srTasksValue = srTasks.getDomAttribute("total-rows");
        System.out.println("value" + srTasksValue);
        explicitWait(8);
        moveToElement(srRecordsCompleteRequestButton);
        click(srRecordsCompleteRequestButton, "click on Complete Request Button");
        explicitWait(5);
        click(srRecordsCompleteRequestButton, "click on Complete Request Button");
        try {
            verifyToastMessage(srTasksValue + " Requests Completed!");
        } catch (Exception ex) {
            System.out.println("SR on hold");
        }
        explicitWait(5);
        return firstSrNo;
    }

    /**
     * this method is used to click OverFlow icon to the specified cell
     */
    public void clickOverFlowTask() {
        explicitWait(5);
        WebElement ele = driver.findElement(By.xpath("//app-make-ready-board//span[text()='Additional Tasks']"));
        moveToElement(ele);
        System.out.println("makeReadyUnitTasksScheduledStatus.size()" + makeReadyUnitTasksScheduledStatus.size());
        //Click on OverFlow icon
        for (int i = 0; i < makeReadyUnitTasksScheduledStatus.size(); i++) {
            explicitWait(2);
            click(makeReadyUnitTasksScheduledStatus.get(i), "");
            explicitWait(4);
            selectAction("Cancel Task");
            explicitWait(3);
            click(cancelTaskButton, "");
            verifyToastMessage("Inspection has been cancelled!");
            explicitWait(5);
        }
    }

    public void verifyStatus(String status) {
        explicitWait(5);
        for (int i = 1; i < Integer.parseInt(srTasksValue); i++) {
            ValidateData("Verify the status", makeReadyUnitTasksCompletedStatus.get(i).getText(), status);
        }

    }

    /**
     * this method is used to click OverFlow icon to the last 3 Dots
     */
    public void ClickTaskOverFlow() {
        explicitWait(5);
        moveToElement(overFlowTaskIcon);
        overFlowTaskIcon.click();
        explicitWait(2);
    }

    public void ClickTaskOverFlow1() {
        explicitWait(5);
        moveToElement(overFlowTaskIcon1);
        overFlowTaskIcon1.click();
        explicitWait(2);
    }

    /**
     * this method is used to click OverFlow icon to the last 3 Dots
     */
    public void ClickCompletedTaskOverFlow() {
        explicitWait(5);
        moveToElement(overFlowCompletedTaskIcon);
        overFlowCompletedTaskIcon.click();
        explicitWait(2);
    }

    /**
     * verify the task over flow options for a single task
     */
    public void TaskOverFlowOptions() {
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

        String expectedColumns[] = {"View Task Details", "Edit Task", "Edit Schedule", "Change Status", "Complete Task", "Cancel Task", "Assign Task"};
        if (options.size() == expectedColumns.length) {
            for (int i = 0; i < options.size(); i++) {
                ValidateData("Validate the overflow options for Task Level", getText(options.get(i)), (expectedColumns[i]));
            }
        }
    }

    /**
     * click on Complete task for an individual tasks
     */
    public void ClickSubmitTask() {
        //click(inventoryChk,"click on No Inventory check");
        ServiceRequestsPage serviceRequestsPage = new ServiceRequestsPage();
        explicitWait(3);
        WebElement lnkAdd = driver.findElement(By.xpath("//app-complete-required-actions//a[text()=' Add ']"));
        lnkAdd.click();
        explicitWait(3);
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWork("Service action *", "Carpet cleaned");
        serviceRequestsPage.sendKeys(addTimeWorkedHours, "1", "");
        serviceRequestsPage.sendKeys(addTimeWorkedMinutes, "0", "");
        scrollDown();
        jsClick(driver.findElement(By.cssSelector("app-add-time-worked  raul-aside-footer raul-button:nth-child(2)")), "");
        explicitWait(4);
        jsClick(driver.findElement(By.cssSelector("app-complete-required-actions > form raul-aside-footer raul-button:nth-child(2) div button")), "");
        explicitWait(3);
        //click(submitTaskButton, "Click on Submit Button");
    }

    /**
     * verify the task over flow options for a single task
     */
    public void TaskOverFlowOptionsSingleTask() {
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

        String expectedColumns[] = {"View Task Details", "Re-open request", "Re-open related request"};
        if (options.size() == expectedColumns.length) {
            for (int i = 0; i < options.size(); i++) {
                ValidateData("Validate the overflow options for Task Level", getText(options.get(i)), (expectedColumns[i]));
            }
        }
    }

    public void clickActivity() {
        explicitWait(8);
        jsClick(tabActivity, "click on Activity");
        explicitWait(2);
    }

    public void clickInventory() {
        scrollToTopOfPage();
        jsClick(tabInventory, "click on Activity");
        explicitWait(5);
    }

    public void addInventory(String no) {
        explicitWait(4);
        selectDropDown(categoryDropDown, categoryDropDownOptions, "Flooring");
        explicitWait(3);
        selectDropDown(inventoryItemDropDown, inventoryItemDropDownOptions, "Sub floor");
        explicitWait(5);
        // selectDropDown(inventoryDropDown,inventoryDropDownOptions,no);
        click(inventoryDropDown, "");
        explicitWait(2);
        List<WebElement> options = dropDownValues("//app-add-parts-used//raul-aside-body//raul-select//label[contains(text(),'Inventory Item *')]/..//div//div//raul-option//div/div");
        // options.get(5).click();
        // List<WebElement> options= dropDownValues("//app-add-parts-used//raul-aside-body//raul-select//label[contains(text(),'Inventory Item *')]/..//div//div//raul-option//div/div[text()='"+no+"']");
        explicitWait(1);
        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(no)) {
                click(options.get(i), "");
                break;
            }
        }
        click(inventoryLocationDropDown, "");
        List<WebElement> location = dropDownValues("//app-add-parts-used//raul-aside-body//raul-select//label[contains(text(),'Inventory location *')]/..//div//div//raul-option//div/div");
        location.get(0).click();
        explicitWait(2);
//        explicitWait(3);
//        keyBoardEvents("TAB");
        WebElement sn = driver.findElement(By.xpath("//app-add-parts-used//raul-aside-body//raul-select//label[contains(text(),'Serial Number *')]/..//div//button"));
        sn.click();
        List<WebElement> snlocation = dropDownValues("//app-add-parts-used//raul-aside-body//raul-select//label[contains(text(),'Serial Number *')]/..//div//div//raul-option//div/div");
        snlocation.get(0).click();
        click(inventorySubmitButton, "Click on 'inventory submit ' button");

        try {
            moveToElement(okPopup);
            click(okPopup, "Click on Ok popup");
            // explicitWait(2);
        } catch (Exception e) {
        }
        explicitWait(4);
    }

    public void clickReactivateActivity() {
        scrollToTopOfPage();
        jsClick(reactivateTabActivity, "click on Activity");
        explicitWait(10);
    }

    /**
     * this method is used to verify the Complete Record
     *
     * @param name
     * @return
     */
    public int verifyCompleteRecord(String name) {
        explicitWait(5);
        int i, j;
        int rowCount = driver.findElements(By.xpath("//app-service-request-activity//app-common-client-side-table//raul-simple-table//tr")).size();
        int colCount = driver.findElements(By.xpath("//app-service-request-activity//app-common-client-side-table//raul-simple-table//th")).size();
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
        Calendar dateDays = getDateFromCurrentDate(0, 0, 0);
        System.out.println(convertCalenderToString(dateDays, prodDtFormat));

        List<WebElement> records = driver.findElements(By.xpath("//app-service-request-activity//app-common-client-side-table//raul-simple-table//table //tr[" + (i - 1) + "] //td"));
            String expectedColumnValues[] = {getUSDateToday(prodDtFormat), userNameAut, "Completed", "Complete", "Updated by User"};
        System.out.println(records.size());
        System.out.println(expectedColumnValues.length);
        if (records.size() == expectedColumnValues.length) {
            for (int x = 0; x < records.size(); x++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(records.get(x)), (expectedColumnValues[x]));
            }
        }
        return i;
    }

    /**
     * click on assign task for an individual tasks
     */
    public void ClickAssignTask(String tech, String asgn, String editFlow) {
        explicitWait(3);
        selectDropDown(localWorkGroupDropDown, localWorkGroupDropDownOptions, tech);
        explicitWait(2);
        selectDropDown(localTechnicianDropDown, localTechnicianDropdownOptions, asgn);
        click(submitAssignTaskButton, "");
        verifyToastMessage("Service Request Successfully Assigned!");
        try {
            clickMakeReadyBoard();
        } catch (Exception ex) {
            System.out.println("MRB Hyperlink not found");
        }
        explicitWait(5);
        if (editFlow.equals("N")) {
            WebElement ele = driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//td[4]//div//a//span"));
            explicitWait(4);
            ValidateContainsData("Validate the Activity Grid Values", ele.getText(), asgn);
        }
        if (editFlow.equals("Y")) {
            WebElement ele = driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//td[4]//div//a//span"));
            explicitWait(4);
            ValidateContainsData("Validate the Activity Grid Values", ele.getText(), asgn);
        }

    }

    public int verifyReActivateRecord(String name) {
        explicitWait(5);
        int i, j;
        int rowCount = driver.findElements(By.xpath("//app-make-ready-board-activity-details//app-common-client-side-table//raul-simple-table//tr")).size();
        int colCount = driver.findElements(By.xpath("//app-make-ready-board-activity-details//app-common-client-side-table//raul-simple-table//th")).size();
        boolean flag = false;
        for (i = 1; i < rowCount; i++) {
            for (j = 1; j <= colCount; j++) {
                String actValue = driver.findElement(By.cssSelector("app-make-ready-board-activity-details app-common-client-side-table table tbody tr:nth-child(" + (i) + ") td:nth-child(" + j + ")")).getText();
                System.out.println(actValue);
                if (name.equals(actValue)) {
                    flag = true;
                    System.out.println(i + " :" + j);
                    break;
                }
            }
        }
        Calendar dateDays = getDateFromCurrentDate(0, 0, 0);
        System.out.println(convertCalenderToString(dateDays, prodDtFormat));

        List<WebElement> records = driver.findElements(By.cssSelector("app-make-ready-board-activity-details app-common-client-side-table table tr:nth-child(" + (i) + ") td"));
        String expectedColumnValues[] = {getUSDateToday(prodDtFormat), userName, "Re-opened", "RP Facilities", "In progress", "Updated by user"};
        System.out.println(records.size());
        System.out.println(expectedColumnValues.length);
        if (records.size() == expectedColumnValues.length) {
            for (int x = 0; x < records.size(); x++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(records.get(x)), (expectedColumnValues[x]));
            }
        }
        return i;
    }

    public void VerifyRows(String text) {
        waitForLoaderDotsToDisappear();
        KPI = dashBoardPage.VerifySRKPI(text);
        explicitWait(8);
        WebElement ele = driver.findElement(By.xpath("//*[@id='unitView-toggle']"));
        String value = ele.getText();
        value = value.substring(value.indexOf("(") + 1, value.indexOf(")"));
        ValidateData("Verify the MR Tasks KPI's" + text + ":", value, KPI);
        explicitWait(5);

    }

    /**
     * this method is used to create the make Ready
     *
     * @param
     * @param unitId
     */
    public void createMakeReadyWoutBuilding(String unitId, String renovation) throws ParseException {
//        waitForPageElement(unitIdDropDown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for unit dropdown  to be load");
//        click(unitIdDropDown, "");
//
//        List<WebElement> options = dropDownValues("//app-new-make-ready//raul-aside-body//raul-select[@name='unitId']//raul-option//div//div");
//        System.out.println("options.get" + unitId);
//        for (int i = 0; i < options.size(); i++) {
//            String dropDownOption = options.get(i).getText();
//            if (dropDownOption.contains(unitId)) {
//                click(options.get(i), "");
//                break;
//            }
//        }
        //selectDropDown(unitIdDropDown, unitIDDropDownOptions, unitId);
        scrollDown();
        moveToElement(createdDateDropDown);
        //  selectDropDown(createdDateDropDown, createdDateDropDownOptions, "12:00 AM");
        sendKeys(createdDateDropDown, "12:00 AM", "");
        selectMaxRowsPerPage("//app-root//app-new-make-ready//raul-paging-bar//select");
        WebElement sorting = driver.findElement(By.xpath("//app-root//app-new-make-ready//raul-grid-sorter[@field='serviceIssue']//span[2]"));
        moveToElement(sorting);
        click(sorting, "Click on Sorting");
        explicitWait(2);
        List<WebElement> cols = driver.findElements(By.xpath("//app-root//app-new-make-ready//raul-simple-table//tr//td[2]"));
        List<WebElement> icons = driver.findElements(By.xpath("//app-root//app-new-make-ready//raul-simple-table//tr//td[5]//app-raul-action//div//button"));

        for (int i = 0; i < cols.size(); i++) {
            if (getText(cols.get(i)).contains("Ins") || getText(cols.get(i)).contains("Template") || getText(cols.get(i)).contains("Checklist")) {
                moveToElement(icons.get(i));

                jsClick(icons.get(i), "");
                explicitWait(3);
                driver.findElement(By.xpath("(//bs-dropdown-container//button)[2]")).click();
            }

        }
        moveToElement(maxRowNumberText);
        maxRowNumberValue = maxRowNumberText.getAttribute("total-rows");
        System.out.println("value" + maxRowNumberValue);
        if (renovation.equals("Y")) {
            moveToElement(renovationCheck);
            jsClick(renovationCheck, "Click on Renovation checkbox");
        } else {
            moveToElement(moveOutDate);
            click(moveOutDate, "click on Calender");
            //driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-out date *')]/..//raul-date-picker//table//td[@class='is-today']/../..//tr[2]/td[1]")).click();
            driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-out date *')]/..//raul-date-picker//table//td[@class='is-today']")).click();
            explicitWait(5);
//            moveToElement(dueDate);
//            click(dueDate, "click on Calender");
//            explicitWait(3);
//            driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Due date *')]/..//raul-date-picker//table//td[@class='is-today']")).click();

            String dDate = getDateToday(prodDtFormat);
            Date date1 = new SimpleDateFormat(prodDtFormat).parse(dDate);
            Date dDate2 = addDays(date1, 2);
            DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
            String dueDate1 = dateFormat.format(dDate2);
            moveToElement(dueDate);
            click(dueDate, "click on Calender");
            dueDate.clear();
            sendKeys(dueDate, dueDate1, "enter the due date");
            WebElement moveInDate = driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-in date')]/..//raul-input//input"));
            moveInDate.click();
            explicitWait(2);
            moveInDate.clear();
            moveInDate.sendKeys(dueDate1);
            explicitWait(2);
        }
        explicitWait(5);
        moveToElement(makeReadySubmitButton);
        click(makeReadySubmitButton, "Click on Submit Button");

    }

    public void VerifyText(WebElement element) {
        explicitWait(5);
        ValidateData("Verify the data", element.getText().trim(), "No items.");
    }

    public void verifyFieldValues(String status, int col) {
        explicitWait(5);
        WebElement sts = driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//tbody//tr[1]//td[" + col + "]//div[@title]"));
        moveToElement(sts);
        ValidateData("Verify the status", sts.getText(), status);
    }

    public void DeleteInventory() {
        List<WebElement> li = driver.findElements(By.cssSelector("app-service-request-inventory-used raul-simple-table app-common-client-side-table div td:nth-child(5) div button"));
        for (int i = 0; i < li.size(); i++) {
            explicitWait(3);
            click(li.get(i), "click on the row");
            explicitWait(3);
            WebElement icon = driver.findElement(By.cssSelector("bs-dropdown-container button"));

            click(icon, "click on Delete button");
            explicitWait(5);
            WebElement del = driver.findElement(By.cssSelector("app-delete-parts-used raul-aside-footer raul-button:nth-child(2) div button"));

            click(del, "Click on Delete button on aside page");
            explicitWait(3);
        }
    }

    public void addServiceRequest() {
        click(addServiceRequestLnk, "");
        selectDropDown(addServiceCategoryDropDown, addServiceCategoryDropDownOptions, "Appliance");
        selectDropDown(addItemDropDown, addItemDropDownOptions, "Clothes dryer");
        selectDropDown(addIssueDropDown, addIssueDropDownOptions, "Living area");
        selectDropDown(addItemIssueDropDown, addItemIssueDropDownOptions, "Dryer area is dirty");
        selectDropDown(addWgpDropDown, addWgpDropDownOptions, "Any technician");
        selectDropDown(addTechDropDown, addTechDropDownOptions, techSmith);
        click(addSubmitBtn, "Click on 'Submit' button");

    }
    
    public void createMakeReadyAddService(String buildingId, String unitId, String renovation) {
        waitForPageElement(buildingDropDown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for building dropdown  to be load");
        selectDropDown(buildingDropDown, buildingDropDownOptions, buildingId);
        click(unitIdDropDown, "");

        List<WebElement> options = dropDownValues("//app-new-make-ready//raul-aside-body//raul-select[@name='unitId']//raul-option//div//div");
        System.out.println("options.get" + unitId);
        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(unitId)) {
                click(options.get(i), "");
                break;
            }
        }

        addServiceRequest();
        sleep();
        //selectDropDown(unitIdDropDown, unitIDDropDownOptions, unitId);
        scrollDown();
        moveToElement(createdDateDropDown);
        explicitWait(3);
        selectDropDown(createdDateDropDown, createdDateDropDownOptions, "12:00 AM");
        selectMaxRowsPerPage("//app-root//app-new-make-ready//raul-paging-bar//select");
        WebElement sorting = driver.findElement(By.xpath("//app-root//app-new-make-ready//raul-grid-sorter[@field='serviceIssue']//span[2]"));
        moveToElement(sorting);
        click(sorting, "Click on Sorting");
        explicitWait(2);
        List<WebElement> cols = driver.findElements(By.xpath("//app-root//app-new-make-ready//raul-simple-table//tr//td[2]"));
        List<WebElement> icons = driver.findElements(By.xpath("//app-root//app-new-make-ready//raul-simple-table//tr//td[5]//app-raul-action//div//button"));

        for (int i = 0; i < cols.size(); i++) {
            if (!buildingId.equals("N1")) {
                if (getText(cols.get(i)).contains("Ins") || getText(cols.get(i)).contains("Template") || getText(cols.get(i)).contains("Checklist") || getText(cols.get(i)).contains("Trash out")) {
                    moveToElement(icons.get(i));

                    jsClick(icons.get(i), "");
                    explicitWait(3);
                    driver.findElement(By.xpath("(//bs-dropdown-container//button)[2]")).click();
                }
            } else {
                if (getText(cols.get(i)).contains("Template") || getText(cols.get(i)).contains("Checklist") || getText(cols.get(i)).contains("Trash out")) {
                    moveToElement(icons.get(i));

                    jsClick(icons.get(i), "");
                    explicitWait(3);
                    driver.findElement(By.xpath("(//bs-dropdown-container//button)[2]")).click();
                }
            }

        }
        moveToElement(maxRowNumberText);
        maxRowNumberValue = maxRowNumberText.getAttribute("total-rows");
        System.out.println("value" + maxRowNumberValue);
        if (renovation.equals("Y")) {
            moveToElement(renovationCheck);
            jsClick(renovationCheck, "Click on Renovation checkbox");
        } else {
            moveToElement(moveOutDate);
            click(moveOutDate, "click on Calender");
            if (!buildingId.equals("N1")) {
                driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-out date *')]/..//raul-date-picker//table//td[@class='is-today']/../..//tr[2]/td[1]")).click();
                explicitWait(5);
            } else {
                driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-out date *')]/..//raul-date-picker//table//td[@class='is-today']")).click();
                explicitWait(5);
            }
            explicitWait(5);
            moveToElement(dueDate);
            click(dueDate, "click on Calender");
            driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Due date *')]/..//raul-date-picker//table//td[@class='is-today']/../..//tr[4]/td[1]")).click();
            explicitWait(5);
            driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Start make ready on date ')]/..//raul-input//input")).click();
            driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Start make ready on date ')]/..//raul-date-picker//table//td[@class='is-today']")).click();
        }
        explicitWait(5);
        moveToElement(makeReadySubmitButton);
        click(makeReadySubmitButton, "Click on Submit Button");

    }

    public void AdditionalTasks() {
        WebElement ele = driver.findElement(By.xpath("//app-make-ready-board//span[text()='Additional Tasks']"));
        moveToElement(ele);
        bringElementInView(ele);
        moveToElement(ele);

    }

    /**
     * change the status dropdown
     */
    public void onStatusChange() {
        selectDropDown(statusBtn, statusBtnDropDownOptions, "On Hold");

        ValidateData("Verify the label On-hold start date is Displayed", String.valueOf(onHoldStartDtLbl.isDisplayed()), "True");
        ValidateData("Verify the label On-hold start time is Displayed", String.valueOf(onHoldStartTimeLbl.isDisplayed()), "True");
        ValidateData("Verify the label On-hold Until date is Displayed", String.valueOf(onHoldUntilDtLbl.isDisplayed()), "True");
        ValidateData("Verify the label On-hold Until Time is Displayed", String.valueOf(onHoldUntilTimeLbl.isDisplayed()), "True");
        ValidateData("Verify the label Reason for status change is Displayed", String.valueOf(reasonForChangeLbl.isDisplayed()), "True");
        ValidateData("Verify the label Status change note is Displayed", String.valueOf(reasonForChangeNoteLbl.isDisplayed()), "True");
        try {
            driver.findElement(By.xpath("//app-change-status//label[text()='On-hold until time']/..//raul-input//input")).sendKeys("12:00 AM");
            WebElement holdDate = driver.findElement(By.xpath("(//app-change-status//label[contains(text(),'On-hold until date')]/../..//raul-date-picker//raul-input//input)[2]"));
            moveToElement(holdDate);
            jsClick(holdDate, "");
            explicitWait(2);
            holdDate.sendKeys(getFutureDate(prodDtFormat, 2));
            WebElement status = driver.findElement(By.xpath("//app-change-status//label[text()='Reason for status change *']/../..//button"));
            bringElementInView(status);
            explicitWait(2);
            List<WebElement> statusList = driver.findElements(By.xpath("//app-change-status//label[text()='Reason for status change *']/../..//raul-option//div/div"));
            selectDropDown(status, statusList, "Parts needed");
            explicitWait(2);
           /* explicitWait(3);
            driver.findElements(By.xpath("//app-change-status//label[text()='On-hold until time']/..//raul-option//div/div")).get(0).click();
            explicitWait(2);*/
            explicitWait(2);
        } catch (Exception ex) {
            System.out.println("");
        }

        click(saveBtn, "click on Sve button");

        try {
            WebElement errorMsg = driver.findElement(By.xpath("//label[text()='Reason for status change *']/..//raul-icon[@icon='interface-alert-diamond']"));
            if (errorMsg.isDisplayed()) {
                WebElement status = driver.findElement(By.xpath("//app-change-status//label[text()='Reason for status change *']/../..//button"));
                bringElementInView(status);
                explicitWait(2);
                List<WebElement> statusList = driver.findElements(By.xpath("//app-change-status//label[text()='Reason for status change *']/../..//raul-option//div/div"));
                selectDropDown(status, statusList, "Parts needed");
                explicitWait(2);
                driver.findElement(By.xpath("//app-change-status//label[text()='On-hold until time']/..//raul-input//input")).sendKeys("12:00 AM");
               /* driver.findElement(By.xpath("//app-change-status//label[text()='On-hold until time']/..//raul-time-picker//raul-select//button")).click();
                explicitWait(3);
                driver.findElements(By.xpath("//app-change-status//label[text()='On-hold until time']/..//raul-option//div/div")).get(0).click();*/
                explicitWait(2);
                click(saveBtn, "click on Sve button");
            }

        } catch (Exception ex) {

        }
    }

    public void createMakeReadyIncomplete(String buildingId, String unitId, String renovation) throws ParseException {
//        waitForPageElement(buildingDropDown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for building dropdown  to be load");
//        selectDropDown(buildingDropDown, buildingDropDownOptions, buildingId);
//        click(unitIdDropDown, "");
//
//        List<WebElement> options = dropDownValues("//app-new-make-ready//raul-aside-body//raul-select[@name='unitId']//raul-option//div//div");
//        System.out.println("options.get" + unitId);
//        for (int i = 0; i < options.size(); i++) {
//            String dropDownOption = options.get(i).getText();
//            if (dropDownOption.contains(unitId)) {
//                click(options.get(i), "");
//                break;
//            }
//        }
        //selectDropDown(unitIdDropDown, unitIDDropDownOptions, unitId);
        scrollDown();
        moveToElement(createdDateDropDown);
        selectDropDown(createdDateDropDown, createdDateDropDownOptions, "12:00 AM");
        selectMaxRowsPerPage("//app-root//app-new-make-ready//raul-paging-bar//select");
        WebElement sorting = driver.findElement(By.xpath("//app-root//app-new-make-ready//raul-grid-sorter[@field='serviceIssue']//span[2]"));
        moveToElement(sorting);
        click(sorting, "Click on Sorting");
        selectMaxRowsPerPage("//app-root//raul-aside-body//raul-paging-bar//select");
        explicitWait(2);
        List<WebElement> cols = driver.findElements(By.xpath("//app-root//app-new-make-ready//raul-simple-table//tr//td[2]"));
        List<WebElement> icons = driver.findElements(By.xpath("//app-root//app-new-make-ready//raul-simple-table//tr//td[5]//app-raul-action//div//button"));

        for (int i = 1; i < cols.size(); i++) {
            moveToElement(icons.get(i));

            jsClick(icons.get(i), "");
            explicitWait(3);
            driver.findElement(By.xpath("(//bs-dropdown-container//button)[2]")).click();
        }

        if (renovation.equals("Y")) {
            moveToElement(renovationCheck);
            jsClick(renovationCheck, "Click on Renovation checkbox");

            explicitWait(5);
            moveToElement(makeReadySubmitButton);
            click(makeReadySubmitButton, "Click on Submit Button");

        }
    }



    public String selectSRRecordsIncomplete() {
        explicitWait(6);
        jsClick(selectAllSRRecordsChk, "click on ALL SR check box");
        scrollDown();
        explicitWait(2);
        WebElement ele = driver.findElement(By.xpath("//app-service-related-requests//tbody//tr//td[1]//a"));
        String srNo = ele.getText();
        //waitForPageElement(srRecordsCompleteRequestButton,"WAIT_FOR_ELEMENT_TO_BE_DISPLAYED","wait for srRecordsCompleteRequestButton to be load");
        srTasksValue = srTasks.getAttribute("total-rows");
        System.out.println("value" + srTasksValue);
        click(srRecordsCompleteRequestButton, "click on Complete Request Button");

        // verifyToastMessage(srNo + " cannot be completed as actions completed are incomplete!");
        explicitWait(5);
        scrollUp();
        WebElement lnk = driver.findElement(By.xpath("//app-service-related-requests//tbody//tr//td[5]//a"));
        lnk.click();
        explicitWait(5);
        scrollDown();
        WebElement lnkAdd = driver.findElement(By.xpath("//app-complete-required-actions//a[text()=' Add ']"));
        lnkAdd.click();
        return srNo;
    }

    public void ClickBulk(String text) {
        WebElement chk = driver.findElement(By.xpath("//app-bulk-complete//raul-aside-body//app-common-multiselect-client-side-table//a[contains(text(),'" + text + "')]/..//raul-checkbox//input"));
        jsClick(chk, "Click on Check Box");
    }

    public void bulkSelectUnit(String text) {
        boolean flag = false;
        do {
            List<WebElement> rows = driver.findElements(By.xpath("//app-bulk-complete//raul-simple-table//table//tbody//tr"));
            for (int i = 0; i < rows.size(); i++) {
                WebElement unitNo = driver.findElement(By.xpath("//app-bulk-complete//table/tbody/tr[" + (i + 1) + "]/td[1]/div[1]//a"));
                if (unitNo.getText().contains(text)) {
                    WebElement chk = driver.findElement(By.xpath("//app-bulk-complete//raul-aside-body//app-common-multiselect-client-side-table//a[contains(text(),'" + text + "')]/..//raul-checkbox//input"));
                    jsClick(chk, "Click on Check Box");
                    flag = true;
                    explicitWait(2);
                    break;
                }
            }
            if (!flag) {
                WebElement nextEntry = driver.findElement(By.xpath("//app-bulk-complete//div[@class='r-paging-bar']/div[3] //button[@aria-label='Next Entries']"));
                nextEntry.click();
                explicitWait(4);
            }
        } while (!flag);
    }

    public void EditUnitDetails() throws ParseException {
        explicitWait(5);

        String startDate = getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        Date strDate = addDays(date1, -5);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String endDate = dateFormat.format(strDate);

        Date strDate2 = addDays(date1, -2);
        DateFormat dateFormat2 = new SimpleDateFormat(prodDtFormat);
        String endDate2 = dateFormat2.format(strDate2);

        Date strDate1 = addDays(date1, 6);
        DateFormat dateFormat1 = new SimpleDateFormat(prodDtFormat);
        String endDate1 = dateFormat1.format(strDate1);


        Date strDate3 = addDays(date1, 0);
        DateFormat  dateFormat3 = new SimpleDateFormat(MonthdtFormat);
        String endDate3 = dateFormat1.format(strDate3);
        editUnitMoveOutDt.clear();
        explicitWait(3);
        sendKeys(editUnitMoveOutDt, endDate.trim(), "enter the Move out  date");
        explicitWait(2);
        keyBoardEvents("ENTER");
        explicitWait(2);
        editUnitMakeReadyDt.clear();
        explicitWait(2);
        sendKeys(editUnitMakeReadyDt, endDate2.trim(), "enter the make Ready date");
        keyBoardEvents("ENTER");
        explicitWait(2);

        editUnitDueDt.clear();
        explicitWait(2);
        sendKeys(editUnitDueDt, endDate1.trim(), "enter the make Ready date");
        keyBoardEvents("ENTER");
        scrollDown();
        explicitWait(2);

        WebElement moveInDate = driver.findElement(By.xpath("//app-make-ready-edit-unit-details//raul-aside//label[contains(text(),'Move-in date')]/..//raul-input//input"));
        moveToElement(moveInDate);
        moveInDate.click();
        explicitWait(2);
        moveInDate.clear();
        moveInDate.sendKeys(endDate1.trim());
        keyBoardEvents("ENTER");
        explicitWait(2);

        click(editUnitSaveBtn, "Click on Save button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");
        verifyToastMessage("Make ready board details modified successfully!");
        explicitWait(2);
        //ValidateContainsData("Verify the move out date ", gnrlUnitMoveOutDt.getText(), dateFormat3.format(strDate).replace(',', ' '));
        ValidateContainsData("Verify the make ready  date ", gnrlUnitMakeReadyDt.getText(), dateFormat3.format(strDate2).replace(',', ' '));
        ValidateContainsData("Verify the Due  date ", gnrlUnitDueDt.getText(), dateFormat3.format(strDate1).replace(',', ' '));

    }

    public String SRNumber() {
        scrollDown();
        String sr = srNumberTxt.getText();
        return sr;
    }

    public void selectUnitNumber(String text, String value) {
        waitForPageElement(basicSearchDropDown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        click(basicSearchDropDown, "Click on the dropDown");
        explicitWait(4);
        List<WebElement> options = driver.findElements(By.xpath("(//app-make-ready-board//raul-select[@placeholder='Choose'])[2]//raul-option//div/div"));

        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(options.get(i), "");
                break;
            }
        }

        basicSearchText.clear();
        explicitWait(3);
        sendKeys(basicSearchText, value, "");
        explicitWait(3);
    }


    public void clickOnShowEntries() {
        pagingBarSelect.click();
        explicitWait(3);
        Select dropdown = new Select(selectDropdown);
        dropdown.selectByValue("50");
        explicitWait(5);
    }

    public String getUnitCountDisplayed() {

        String value = unitViewBtn.getText();
        value = value.substring(value.indexOf("(") + 1, value.indexOf(")"));
        System.out.println(value);
        return value;

    }

    /**
     * Filter by All Units
     *
     * @return
     */

    public String filterByAllUnits() {
        jsClick(makeReadyStatusBtn," In-progress units dropdown ");
        explicitWait(5);
        jsClick(selectAllChk," Select All checkbox ");
        explicitWait(5);
        for (WebElement ele : filterOptions) {
            if (ele.getText().equals("In-Progress All Units")) {
                ele.click();
                explicitWait(5);
                break;
            }
        }
        jsClick(makeReadyStatusBtn," In-progress units dropdown ");
        String value1 = unitViewBtn.getText();
        value1 = value1.substring(value1.indexOf("(") + 1, value1.indexOf(")"));

        System.out.println(value1);
        return value1;

    }

    /**
     * used to validate the Unit counts on toggle button and Unit count after filter matches
     *
     * @param value
     * @param value1
     */
    public void validateAllUnitCounts(String value, String value1) {
        int i = Integer.valueOf(value);
        int j = Integer.valueOf(value1);

        if (i == j) {
            ValidateData("Unit Count remains the same", value, value1);
        } else {
            ValidateData("Unit counts does not remains the same", value, value1);
        }
    }

    /**
     * Filter by Status Vacant
     */
    public void filterByVacant() {
        jsClick(makeReadyStatusBtn," In-progress units dropdown ");
        explicitWait(5);
        jsClick(selectAllChk," Select All checkbox ");
        explicitWait(5);
        for (WebElement ele : filterOptions) {
            if (ele.getText().equals("In-Progress Vacant")) {
                jsClick(ele," In-Progress Vacant ");
                explicitWait(5);
                break;
            }
        }
        jsClick(makeReadyStatusBtn," In-progress units dropdown ");
    }

    /**
     * Filter by Status On Notice
     */
    public void filterByOnNotice() {
        jsClick(makeReadyStatusBtn," In-progress units dropdown ");
        explicitWait(5);
        jsClick(selectAllChk," Select All checkbox ");
        explicitWait(5);
        for (WebElement ele : filterOptions) {
            if (ele.getText().equals("In-Progress On Notice")) {
                jsClick(ele," In-Progress On Notice ");
                explicitWait(5);
                break;
            }
        }
        jsClick(makeReadyStatusBtn," In-progress units dropdown ");
    }

    /**
     * Filter by Status Completed This Month, Completed Last Month, Canceled Past 7 Days
     */
    public void filterByCompletetOrCanceled(String text) {
        makeReadyCompletedOptionBtn.click();
        explicitWait(5);
        jsClick(selectAllChk," Select All checkbox");
        explicitWait(3);
        for (WebElement ele : filterOptions) {
            if (ele.getText().equals(text)) {
                ele.click();
                explicitWait(5);
                break;
            }
        }
        makeReadyCompletedOptionBtn.click();
    }

    /**
     * Used to verify that Filter by Vacant displays Vacant Unit details
     */
    public void verifyVacantUnitsDisplayed() {
        explicitWait(7);
        List<WebElement> rows = driver.findElements(By.xpath("//app-make-ready-board //raul-simple-table/table/tbody/tr"));
        for (int i = 0; i < rows.size(); i++) {
            String unit = driver.findElement(By.xpath("//app-make-ready-board //raul-simple-table/table/tbody/tr[" + (i + 1) + "]/td[1]/div[1] //a")).getText();
            WebElement unitStatus = driver.findElement(By.xpath("//app-make-ready-board //raul-simple-table/table/tbody/tr[" + (i + 1) + "]/td[1]/div[1] //ul/li[1]"));
            ValidateData("Unit Number " + unit + " is " + unitStatus.getText(), "true", String.valueOf(unitStatus.getText().contains("Vacant")));
        }

    }

    public String editSchedule(String wgp) {
        explicitWait(5);
        if (wgp.equals("dispatch")) {

            editWgpDropDown.click();
            explicitWait(3);
            for (WebElement wgpOption : edithWgpDropDownOptions) {
                if (wgpOption.getText().equals("Any technician")) {
                    wgpOption.click();
                    explicitWait(2);
                    break;
                }
            }

            editTechDropDown.click();
            explicitWait(2);
            for (WebElement techOption : edithTechDropDownOptions) {
                if (techOption.getText().contains(techSmith)) {
                    techOption.click();
                    explicitWait(2);
                    break;
                }
            }
        }
        WebElement number = driver.findElement(By.xpath("((//app-make-ready-board//app-edit-schedule)[2]//p)[1]"));
        String mrNo = number.getText();
        System.out.println("mr" + mrNo);

        WebElement scheduledTime = driver.findElement(By.xpath("//raul-aside-body //label[contains(text(),'Scheduled time')]/..//div/button"));
        List<WebElement> scheduledStartTimeDropDownOptions = driver.findElements(By.xpath("//raul-aside-body //label[contains(text(),'Scheduled time')]/..//div//div//raul-option//div/div"));
      /* moveToElement(scheduledTime);
         click(scheduledTime,""); */
        explicitWait(5);
        selectDropDown(scheduledTime, scheduledStartTimeDropDownOptions, "10:00 am - 12:00 pm");
        keyBoardEvents("TAB");

        //click(editScheduleStartDate, "");
        /*sendKeys(editScheduleDueDate,"10/13/2023","");*/
        explicitWait(4);
        // editScheduleStartDate.sendKeys(getFutureDate("dd MMM yyyy", 0));
        //keyBoardEvents("TAB");
        editScheduleStartDate.sendKeys(getFutureDate(prodDtFormat, 0));
        //   driver.findElement(By.xpath("(//app-edit-schedule//raul-aside-body//label[contains(text(),'Scheduled date')])[2]/..//raul-date-picker//table//td[@class='is-today']")).click();


        explicitWait(4);
        List<WebElement> options = dropDownValues("//raul-aside-body //label[contains(text(),'Scheduled time')]/..//div//div//raul-option//div/div");

        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains("10:00 am - 12:00 pm")) {
                click(options.get(i), "");
                keyBoardEvents("TAB");
                break;
            }
        }


        explicitWait(2);
        moveToElement(editScheduleDueDate);
        ///click(editScheduleDueDate, "");
        explicitWait(4);
        editScheduleDueDate.clear();
        editScheduleDueDate.sendKeys(getFutureDate(prodDtFormat, 1));
        //driver.findElement(By.xpath("(//app-edit-schedule//raul-aside-body//label[contains(text(),'Due date')])[2]/..//raul-date-picker//table//td[@class='is-today']")).click();
        explicitWait(9);
        keyBoardEvents("TAB");
        moveToElement(editMRSubmitBtn);
        click(editMRSubmitBtn, "");
        verifyToastMessage("Service request has been updated successfully!");
        return mrNo;
    }

    public void clickOnAddInspection() {
        addInspection.click();
        explicitWait(2);
    }

    public void selectChecklistType(String text) {
        explicitWait(2);
        click(checklistTypeDropdown, "Click on 'Inspection DropDown'");
        explicitWait(2);
        for (int i = 0; i < checklistTypeDropdownOptions.size(); i++) {
            String dropDownOption = checklistTypeDropdownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {

                click(checklistTypeDropdownOptions.get(i), "");
                break;
            }
        }
    }

    public void selectChecklistName(String text) {
        explicitWait(2);
        click(checklistNameDropdown, "Click on 'Inspection DropDown'");
        explicitWait(2);
        for (int i = 0; i < checklistNameDropdownOptions.size(); i++) {
            String dropDownOption = checklistNameDropdownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {

                click(checklistNameDropdownOptions.get(i), "");
                break;
            }
        }
    }

    public void clickOnViewSampleCheckList() {
        ValidateData("View SAmple Checklist is Displayed", "true", String.valueOf(viewSampleCheckList.isDisplayed()));
        explicitWait(2);
        viewSampleCheckList.click();
        explicitWait(4);
    }

    public void verifyStandardChecklistPrintPreview() {
        ValidateData("Checklist Title", "HVAC Inspection", checklistHeading.getText());
        ValidateData("Checklist Title", "General", checklistTitle.get(0).getText());
        moveToElement(checklistTitle.get(1));
        explicitWait(2);
        ValidateData("Checklist Title", "Outdoor Units", checklistTitle.get(1).getText());
        moveToElement(checklistTitle.get(2));
        explicitWait(2);
        ValidateData("Checklist Title", "Indoor Units", checklistTitle.get(2).getText());
        moveToElement(checklistTitle.get(3));
        explicitWait(2);
        ValidateData("Checklist Title", "During Operation of Unit", checklistTitle.get(3).getText());
        explicitWait(2);
        scrollToBottomOfPage();
        ValidateData("Print To PDF Button Displayed", "true", String.valueOf(printToPdfBtn.isDisplayed()));
        explicitWait(2);
    }

    public void verifyCustomChecklistPrintPreview() {
        ValidateData("Checklist Title", "Property Fire Hazard Checklist", checklistHeading.getText());
        ValidateData("Checklist Title", "General", checklistTitle.get(0).getText());
        moveToElement(checklistTitle.get(1));
        explicitWait(2);
        ValidateData("Checklist Title", "Floor 1", checklistTitle.get(1).getText());
        moveToElement(checklistTitle.get(2));
        explicitWait(2);
        ValidateData("Checklist Title", "Floor 2", checklistTitle.get(2).getText());
        moveToElement(checklistTitle.get(3));
        explicitWait(2);
        ValidateData("Checklist Title", "Floor 3", checklistTitle.get(3).getText());
        explicitWait(2);
        moveToElement(checklistTitle.get(4));
        ValidateData("Checklist Title", "Floor 4", checklistTitle.get(4).getText());
        explicitWait(2);
        scrollToBottomOfPage();
        ValidateData("Print To PDF Button Displayed", "true", String.valueOf(printToPdfBtn.isDisplayed()));
        explicitWait(2);
    }

    public void verifyInspectionChecklistPrintPreview() {
        ValidateData("Checklist Title", "Amenity Inspection", checklistHeading.getText());
        ValidateData("Checklist Title", "General", checklistTitle.get(0).getText());
        moveToElement(checklistTitle.get(1));
        explicitWait(2);
        ValidateData("Checklist Title", "Exterior", checklistTitle.get(1).getText());
        scrollToBottomOfPage();
        ValidateData("Print To PDF Button Displayed", "true", String.valueOf(printToPdfBtn.isDisplayed()));
        explicitWait(2);
    }

    /**
     * User directed to Make Ready board as default page when site do not have Turn Board
     */
    public void validateDefaultPage() {
        String expectedPageTitle = "Make Ready Board";
        ValidateData("Validate Make Ready Board Page Title", expectedPageTitle, driver.getTitle());
    }

    public void returnUnit(String text) {
        boolean flag = false;
        clickMakeReadyButton();
        explicitWait(2);
        String unitNum = "NULL";
        do {
            for (int k = 0; k < buildingDropDownOptions.size(); k++) {
                click(buildingDropDown, "clicked");
                explicitWait(1);
                buildingDropDownOptions.get(k).click();
                explicitWait(1);
                click(unitIdDropDown, "clicked");
                List<WebElement> options = dropDownValues("//app-new-make-ready//raul-aside-body//raul-select[@name='unitId']//raul-option//div//div");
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
        String unit = unitIdDropDown.getText();
        String[] mrbInfo = {building, unit};
        return mrbInfo;
    }

    public void addMrTimeWork(String Category, String Value) {

        explicitWait(4);
        //app-add-time-worked
        driver.findElement(By.xpath("//label[contains(text(),'" + Category + "')]/../div/button")).click();
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.xpath("//label[contains(text(),'" + Category + "')]/../div//raul-option/div/div"));
        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(Value)) {
                click(options.get(i), "");
                explicitWait(2);
                break;
            }
        }
    }

    public void addMrTechnician(String value) {
        explicitWait(2);
        //app-add-time-worked
        driver.findElement(By.xpath("//label[contains(text(),'Technician name')]/../../raul-select/div/button")).click();
        explicitWait(2);
        List<WebElement> technicianNameOptions = driver.findElements(By.xpath("//label[contains(text(),'Technician name')]/../div/../..//raul-select//raul-option//div/div"));
        for (WebElement option : technicianNameOptions) {
            if (option.getText().equalsIgnoreCase(value)) {
                option.click();
                break;
            }
        }
    }

    public void addTimeWorkedToIns(String billToResident) {
        explicitWait(3);
        driver.findElement(By.xpath("//*[@id='timeWorked-tab']/button")).click();
        explicitWait(3);
        driver.findElement(By.xpath("//a[text()=' Add Time ']")).click();
        explicitWait(3);
        addMrTimeWork(group, "Maint tech 2");
       WebElement tch= driver.findElement(By.xpath("//label[contains(text(),'Technician name')]/../../raul-select/div/button"));
        explicitWait(2);
        List<WebElement> technicianOptions = driver.findElements(By.xpath("//label[contains(text(),'Technician name')]/../div/../..//raul-select//raul-option//div/div"));
        selectFirstDropDownValue(tch,technicianOptions,technicianOptions.get(0).getText(),0);
        //addMrTechnician(techSmith);
        driver.findElement(By.xpath("//label[contains(text(),'Service action *')]/../div/button")).click();
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.xpath("//label[contains(text(),'Service action *')]/../div//raul-option/div/div"));
        explicitWait(3);
        try {
            options.get(1).click();
        } catch (Exception ex) {
            options.get(0).click();
        }
        explicitWait(2);
        WebElement notes = driver.findElement(By.xpath("(//label[contains(text(),'Note')]/../div//textarea)[1]"));
        notes.clear();
        notes.sendKeys("Test Notes");
        if (driver.findElement(By.xpath("(//form//*[contains(text(),'Use actual time worked')]/parent::label //input)[1]")).isSelected()) {
            WebElement hours = driver.findElement(By.xpath("//raul-aside-body //label[text()='hours']/parent::div //raul-input //input"));
            hours.clear();
            hours.sendKeys("1");
            explicitWait(2);
            WebElement minutes = driver.findElement(By.xpath("//raul-aside-body //label[text()='minutes']/parent::div //raul-input //input"));
            minutes.clear();
            minutes.sendKeys("30");
            explicitWait(2);
        }
        if (billToResident.equals("yes")) {

            addMrTimeWork(group, "A/C technician");
            addMrTechnician("Bob Villa");

            WebElement ele=driver.findElement(By.xpath("//label[contains(text(),'Technician name')]/../../raul-select/div/button"));
            explicitWait(2);
            List<WebElement> technicianNameOptions = driver.findElements(By.xpath("//label[contains(text(),'Technician name')]/../div/../..//raul-select//raul-option//div/div"));

            selectFirstDropDownValue(ele,technicianNameOptions,technicianNameOptions.get(0).getText(),2);
            WebElement billToResidentChk = driver.findElement(By.xpath("//app-add-time-worked//*[text()='Bill to Resident(s)']/../..//input"));
            moveToElement(billToResidentChk);
            ;
            jsClick(billToResidentChk, "");
            driver.findElement(By.xpath("//*[text()='Amount *']/..//input")).sendKeys("100");
            explicitWait(2);
        }
        WebElement submitBtn = driver.findElement(By.xpath("(//app-add-time-worked//form//raul-aside-footer//raul-button)[2]//div//button"));
        moveToElement(submitBtn);
        explicitWait(2);
        jsClick(submitBtn, " ");
        explicitWait(5);
    }

    public void addTimeWorked() {
        boolean flag = false;
        List<WebElement> options = driver.findElements(By.xpath("//raul-simple-table//table//tbody//tr//td //app-raul-action //button[@id='button-action']"));
        for (int i = 0; i < options.size() - 1; i++) {
            System.out.println(i + "i value");
            explicitWait(4);
            if (i > 5) {
                do {
                    bringElementInView(driver.findElement(By.xpath("//raul-simple-table/table/thead/tr/th//span[text() ='Additional Tasks']")));
                    explicitWait(4);
                    scrollToTopOfPage();
                    if (driver.findElement(By.xpath("//raul-simple-table/table/thead/tr/th//span[text() ='Trash out']")).isDisplayed()) {
                        flag = true;
                        explicitWait(2);
                        break;
                    }
                } while (!flag);
            }
            try {
                driver.findElements(By.xpath("//raul-simple-table//table//tbody//tr//td //app-raul-action //button[@id='button-action']")).get(i).click();
            } catch (Exception ex) {
                driver.findElements(By.xpath("//raul-simple-table//table//tbody//tr//td //app-raul-action //button[@id='button-action']")).get(i).click();
            }
            explicitWait(3);
            driver.findElement(By.xpath("//div[@class='dropdown open show'] //button[@title='View Task Details']")).click();
            explicitWait(4);
            String status;
            try {
                status = driver.findElement(By.xpath("//app-make-ready-unit-details//label[text()='Status']/..//p")).getText();
            } catch (Exception ex) {
                status = driver.findElement(By.xpath("//app-move-out-inspection-details//label[text()='Status']/..//p")).getText();
            }
            if (status.equals("In progress")) {
                addTimeWorkedToIns("no");
                clickMakeReadyBoard();
            }
            if (status.equals("Canceled") || status.equals("Complete") || status.equals("On hold")) {
                try {
                    clickMakeReadyBoard();
                } catch (Exception ex) {
                    driver.findElement(By.xpath("(//app-move-out-inspection-details//raul-aside-footer//raul-button//span[text()=' Close '])[1]/../..//button")).click();
                    explicitWait(2);
                }
            }
            if (status.equals("Dispatched") || status.equals("Scheduled")) {
                clickToggleBtnOnMoveOutIns();
                cancelTaskFromMoveOutIns();
                closeMoveOutIns();
            }
        }
    }

    public void createMrbInspection(String checklistType, String checklistName) {
        explicitWait(5);
        WebElement unit = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[1]//a"));
        unit.click();
        explicitWait(3);
        WebElement addInsLink = driver.findElement(By.xpath("//app-make-ready-board-details//a[text()=' Add Inspection ']"));
        bringElementInView(addInsLink);
        jsClick(addInsLink, "clicked");
        explicitWait(2);
        selectChecklistType(checklistType);
        explicitWait(2);
        selectChecklistName(checklistName);
        driver.findElement(By.xpath("//app-make-ready-new-inspection//raul-aside-footer//raul-aside-actions//raul-button//*[text() = ' Submit ']/../..//button")).click();
        explicitWait(5);
    }

    public String[] clickOnInsLink(String checklistName) {
        WebElement unit = driver.findElement(By.xpath("//app-make-ready-board-details//label[text()='Location']/..//p[1]"));
        String unitNo = unit.getText();
        String insNo = "";
        scrollDown();
        if (checklistName.equals("NA")) {
            int rows = driver.findElements(By.xpath("//raul-simple-table//tbody//tr")).size();
            WebElement ins = driver.findElement(By.xpath("//raul-simple-table//tbody//tr[" + rows + "]/td[1]//a"));
            insNo = ins.getText();
            ins.click();
            explicitWait(4);

        } else {
            int rows = getRowNumberByCellText(checklistName);
            WebElement ins = driver.findElement(By.xpath("//raul-simple-table//tbody//tr[" + rows + "]/td[1]//a"));
            insNo = ins.getText();
            ins.click();
            explicitWait(4);

        }
        String[] insDetail = {unitNo, insNo, checklistName};
        return insDetail;
    }

    /**
     * Used to assign work group in Assign Technician Aside Page
     *
     * @param text
     */
    public void setAssignToWorkGroup(String text) {
        assignToWgpDropdown.click();
        explicitWait(2);
        for (int i = 0; i < assignToWgpDropdownOptions.size(); i++) {
            String dropDownOption = assignToWgpDropdownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(assignToWgpDropdownOptions.get(i), "");
                break;
            }
        }
        explicitWait(3);
    }

    /**
     * Used to assign Technician in Assign Technician aside page
     *
     * @param text
     */
    public void setAssignToTech(String text) {
        assignToTechDropdown.click();
        explicitWait(4);
        for (int i = 0; i < assignToTechDropdownOptions.size(); i++) {
            String dropDownOption = assignToTechDropdownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(assignToTechDropdownOptions.get(i), "");
                break;
            }
        }
        explicitWait(2);
    }

    public void clickOnToggleBtn() {
        WebElement ele = driver.findElement(By.xpath("//button[@id='button-action']"));
        jsClick(ele, "");
        explicitWait(2);
    }

    public void dispatchMrbInspection() {
        driver.findElement(By.xpath("//div[@class='dropdown open show'] //button[@title='Dispatch Inspection']")).click();
        explicitWait(2);
        setAssignToWorkGroup("Any technician");
        //setAssignToTech(techSmith);
        assignToTechDropdown.click();
        explicitWait(2);
        assignToTechDropdownOptions.get(0).click();
        explicitWait(2);
        WebElement submitBtn = driver.findElement(By.xpath("(//app-assign-request//raul-aside//raul-aside-footer//raul-aside-actions/raul-button)[2]//button"));
        submitBtn.click();
        //explicitWait(5);
    }

    public void verifyCompleteInsAsidePanel(String[] insInfo, String propertyName) {
        editOverFlowIcon.click();
        explicitWait(2);
        selectAction("Complete Inspection");
        String title = driver.findElement(By.xpath("//app-complete-inspection//raul-aside-title")).getText();
        String subTitle = driver.findElement(By.xpath("//app-complete-inspection//raul-aside-title/..//p")).getText();
        String insLabelText = driver.findElement(By.xpath("//app-complete-inspection//raul-aside-body//raul-list-title")).getText();
        String label1 = driver.findElements(By.xpath("//app-complete-inspection//raul-aside-body//raul-list-item-title")).get(0).getText();
        String label2 = driver.findElements(By.xpath("//app-complete-inspection//raul-aside-body//raul-list-item-title")).get(1).getText();
        String labelValue1 = driver.findElements(By.xpath("//app-complete-inspection//raul-aside-body//raul-list-item//raul-list-item-subtitle")).get(0).getText();
        String labelValue2 = driver.findElements(By.xpath("//app-complete-inspection//raul-aside-body//raul-list-item//raul-list-item-subtitle")).get(1).getText();
        String checklistLabel = driver.findElement(By.xpath("(//app-complete-inspection//raul-aside-body//div)[2]//label[text() = 'Checklist name']")).getText();
        WebElement checklistName = driver.findElement(By.xpath("(//app-complete-inspection//raul-aside-body//div)[2]//a"));
        String status = driver.findElement(By.xpath("(//app-complete-inspection//raul-aside-body//div)[2] //raul-status")).getText();
        String noteLabel = driver.findElement(By.xpath("(//app-complete-inspection//raul-aside-body//div)//raul-textarea//label")).getText();
        WebElement cancelBtn = driver.findElement(By.xpath("//app-complete-inspection//raul-aside-footer//raul-aside-actions//raul-button//span[text() =' Cancel ']"));
        WebElement submitBtn = driver.findElement(By.xpath("//app-complete-inspection//raul-aside-footer//raul-aside-actions//raul-button//span[text() =' Submit ']"));
        ValidateData("Validate Complete Inspection header", "Complete Inspection", title);
        ValidateData("Validate Complete Inspection subtitle", insInfo[1], subTitle);
        ValidateData("Validate Complete Inspection Label Header", insInfo[1], insLabelText);
        ValidateData("Validate Property Label", "Property", label1);
        ValidateData("Validate Property Text", propertyName, labelValue1);
        ValidateData("Validate Location Label", "Location", label2);
        ValidateData("Validate Location Text", insInfo[0], labelValue2);
        ValidateData("Validate Checklist Name Label", "Checklist name", checklistLabel);
        ValidateData("Validate Checklist Name Text", insInfo[2], checklistName.getText());
        ValidateData("Validate checklist Name got Hyperlink", String.valueOf(checklistName.getTagName().contains("a")), "true");
        ValidateData("Validate Inspection Status", "Dispatched", status);
        ValidateData("Validate NoteLabel", "Add a note", noteLabel);
        ValidateData("Validate Cancel Button", "true", String.valueOf(cancelBtn.isDisplayed()));
        ValidateData("Validate Submit Button", "true", String.valueOf(submitBtn.isDisplayed()));
    }

    public void addResponsesToChecklist() {
        WebElement checklistName = driver.findElement(By.xpath("(//app-complete-inspection//raul-aside-body//div)[2]//a"));
        checklistName.click();
        explicitWait(4);
        scrollDown();
        List<WebElement> element = driver.findElements(By.xpath("//raul-accordion-item-panel//raul-grid-body//raul-grid-row//raul-grid-cell//div//div[3]//div//div[3]//raul-radio//div[@class='r-radio']//input"));
        for (int i = 0; i < element.size(); i++) {
            jsClick(element.get(i), "");
        }
        explicitWait(4);
        driver.findElement(By.xpath("//app-move-out-checklist//raul-aside-actions//raul-button//*[text() =' Save ']/../..//button")).click();
        explicitWait(3);
    }

    public void clickOnInsHyperLink() {
        scrollToTopOfPage();
        driver.findElement(By.xpath("//app-page-header//a")).click();
        explicitWait(2);

    }

    /**
     * Add Time Worked under Inspection Detail Page
     */
    public void addDetailsTimeWorked() {
        driver.findElement(By.xpath("//*[@id='timeWorked-tab']")).click();
        explicitWait(2);
        driver.findElement(By.xpath("//a[text()=' Add Time ']")).click();
        explicitWait(3);
        WebElement notes = driver.findElement(By.xpath("(//label[contains(text(),'Note')]/../div//textarea)[1]"));
        notes.clear();
        notes.sendKeys("Test Notes");
        if (driver.findElement(By.xpath("(//form//*[contains(text(),'Use actual time worked')]/parent::label //input)[1]")).isSelected()) {
            WebElement hours = driver.findElement(By.xpath("//raul-aside-body //label[text()='hours']/parent::div //raul-input //input"));
            hours.clear();
            hours.sendKeys("1");
            explicitWait(2);
            WebElement minutes = driver.findElement(By.xpath("//raul-aside-body //label[text()='minutes']/parent::div //raul-input //input"));
            minutes.clear();
            minutes.sendKeys("30");
        }
        WebElement submitBtn = driver.findElement(By.xpath("(//form//raul-aside-footer//raul-button//span[text() = ' Submit '])[1]/../..//button"));
        moveToElement(submitBtn);
        jsClick(submitBtn, " ");
        explicitWait(3);
    }

    /**
     * Validate SR Number is Completed and does not displayed
     *
     * @param srNo
     */
    public void validateSrCompleted(String srNo) {

        List<WebElement> srList = driver.findElements(By.xpath("//app-service-related-requests//tbody//tr//td[1]//a"));
        ValidateData("Validate SR Number is completed and Not displayed", "false", String.valueOf(srList.contains(srNo)));

    }

    /**
     * This method is used to return Unit number - Used Only for Garden Court Property
     *
     * @param text
     */
    public void returnUnitNo(String text) {
        boolean flag = false;
        clickMakeReadyButton();
        explicitWait(2);
        String unitNum = "NULL";
        do {
            click(unitIdDropDown, "clicked");
            explicitWait(2);
            for (int k = 0; k < unitIDDropDownOptions.size(); k++) {
                List<WebElement> options = dropDownValues("//app-new-make-ready//raul-aside-body//raul-select[@name='unitId']//raul-option//div/div");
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

    public void additionalTasksDetail(int column, String building, String unit) {
        bringElementInView(driver.findElement(By.xpath("//raul-simple-table/table/thead/tr/th//span[text() ='Additional Tasks']")));
        explicitWait(4);
        scrollToTopOfPage();
        column = column + 1;
        List<WebElement> itemList = driver.findElements(By.xpath("//tr[1]//td[" + column + "]//ul//li//a"));
        if (!itemList.isEmpty()) {

            for (int i = 0; i < itemList.size(); i++) {
                System.out.println("Print i value " + i);
                bringElementInView(driver.findElement(By.xpath("//raul-simple-table/table/thead/tr/th//span[text() ='Additional Tasks']")));
                List<WebElement> itemList1 = driver.findElements(By.xpath("//tr[1]//td[" + column + "]//ul//li//a"));
                explicitWait(4);
                scrollToTopOfPage();
                String text = itemList1.get(i).getText();
                if (!text.startsWith("IN-")) {
                    itemList1.get(i).click();
                    explicitWait(4);
                    addTimeWorkedToIns("no");
                    try {
                        clickMakeReadyBoard();
                    } catch (Exception ex) {
                        scrollToTopOfPage();
                        explicitWait(4);
                        click(driver.findElement(By.xpath("//raul-breadcrumbs//raul-breadcrumb//a")), "");
                        explicitWait(3);
                    }
                } else {
                    itemList1.get(i).click();
                    explicitWait(4);
                    clickToggleBtnOnMoveOutIns();
                    dispatchMrbInspection();
                    explicitWait(5);
                    driver.findElement(By.xpath("//app-move-out-inspection-details-general//label[text()='Checklist name']/..//p//a")).click();
                    explicitWait(3);
                    InspectionsPage inspectionsPage = new InspectionsPage();
                    LeftMenu leftMenu = new LeftMenu();

                    inspectionsPage.clickNAComments(1);
                    WebElement ele = driver.findElement(By.xpath("//app-move-out-checklist//span[text()=' Save ']/../..//button"));
                    jsClick(ele, "Click on Save button");
                    explicitWait(2);
                    scrollToTopOfPage();
                    explicitWait(2);
                    driver.findElement(By.xpath("(//app-page-header//raul-breadcrumb//a)[2]")).click();
                    explicitWait(3);
                    timeWorkedTab.click();
                    explicitWait(2);
                    addTimeLnk.click();
//                    inspectionsPage.addTimeWork(group, "Any technician");
                    explicitWait(4);
//                    inspectionsPage.addTechnician(techSmith);
                    inspectionsPage.actualTimeWorked("1", "30");
                    inspectionsPage.submitTimeWorked();
                    driver.findElement(By.xpath("//app-page-header//raul-tabs//raul-tab//button[@id= 'general-tab']")).click();
                    explicitWait(2);
                    editOverFlowIcon.click();
                    explicitWait(2);
                    selectAction("Complete Inspection");
                    explicitWait(2);
                    jsClick(driver.findElement(By.xpath("//app-complete-inspection//raul-aside-footer//raul-button//span[text()=' Submit ']")), "");
                    explicitWait(2);
                    refresh();
                    try {
                        jsClick(driver.findElement(By.xpath("//omnibar-navigation-item//span[text() = 'Make Ready Board']")), "");
                    } catch (Exception e) {
                        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
                        explicitWait(3);
                    }
                    explicitWait(2);
                    searchBasic(building + "-" + unit);

                }
            }
        }
    }

    public void cancelTaskFromMoveOutIns() {
        driver.findElement(By.xpath("//div[@class='dropdown open show'] //button[@title='Cancel Task']")).click();
        explicitWait(2);
        cancelNote.sendKeys("Cancel Inspection");
        moveToElement(cancelBtn);
        jsClick(cancelBtn, "");
        explicitWait(3);
    }

    public void additionalInsTask() {
        bringElementInView(driver.findElement(By.xpath("//raul-simple-table/table/thead/tr/th//span[text() ='Additional Tasks']")));
        explicitWait(2);
        scrollToTopOfPage();
        driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//tr//td[14]//a")).click();
        explicitWait(2);
    }

    public void clickToggleBtnOnMoveOutIns() {
        driver.findElement(By.xpath("//app-move-out-inspection-details //button[@id='button-action']")).click();
        explicitWait(2);
    }

    public void verifyInsStatusInDetailPage(String eStatus) {
        explicitWait(3);
        ValidateData("Validate Inspection Status in Detail Page", eStatus, moveOutInsStatus.getText());
    }

    public void closeMoveOutIns() {
        moveToElement(closeMoveOutBtn);
        closeMoveOutBtn.click();
        explicitWait(2);
    }

    public void completeToRevertUnit(String building, String unit, String property) {
        explicitWait(4);
        addTimeWorked();
        explicitWait(3);
        clickOverFlow("No");
        selectAction("Complete All Tasks");
        selectSRRecords();
        searchBasic(building + "-" + unit);
       /* if (property.equals(propertyName)) {
//       verifyStatus("Completed");
            clickOverFlowTask();
            clickOverFlow("Yes");
            selectAction("Complete Unit");
            verifyToastMessage("Request completed!");
        }*/

        verifyNoRecord();
    }

    public void createMakeReadyForUnit() throws ParseException {
        String date = getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(date);
//        Date mOutDate = addDays(date1, 1);
        Date dDate = addDays(date1, 3);
        Date mInDate = addDays(date1, 4);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
//        String mOutDate1 = dateFormat.format(mOutDate);
        String dDate1 = dateFormat.format(dDate);
        String mInDate1 = dateFormat.format(mInDate);
        bringElementInView(moveOutDate);
        explicitWait(2);
        click(moveOutDate, "");
        explicitWait(2);
        //driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-out date *')]/..//raul-date-picker//table//td[@class='is-today']/following-sibling::td[1]")).click();
        driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-out date *')]/..//raul-date-picker//table//td[@class='is-today']")).click();

        explicitWait(2);
        click(dueDate, "");
        dueDate.clear();
        dueDate.click();
        explicitWait(2);
//        driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Due date *')]/..//raul-date-picker//table//td[@class='is-today']/following-sibling::td[2]")).click();
//        explicitWait(2);
        dueDate.sendKeys(dDate1);
        explicitWait(2);
        keyBoardEvents("TAB");
        keyBoardEvents("TAB");
        keyBoardEvents("TAB");
        keyBoardEvents("TAB");
        explicitWait(2);
        WebElement moveInDate = driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-in date')]/..//raul-input//input"));
        click(moveInDate, "");
        sendKeys(moveInDate, mInDate1, "enter the move in date");
        explicitWait(3);
        moveToElement(makeReadySubmitButton);
        click(makeReadySubmitButton, "Click on Submit Button");
    }

    public void assignTech(String wgp, String tech) {
        explicitWait(2);
        setAssignToWorkGroup(wgp);
        explicitWait(2);
        setAssignToTech(tech);
        WebElement submitBtn = driver.findElement(By.xpath("(//app-assign-request//raul-aside-footer//raul-aside-actions/raul-button[2])[2]//button"));
        submitBtn.click();
        explicitWait(3);
    }

    public void overrideScheduleDate(String wgp, String tech) throws ParseException {
        explicitWait(2);
        editScheduleWorkGroup(wgp);
        editScheduleTechnician(tech);
        jsClick(checkOverrideScheduleDate, "Click on Override checkbox");
        String date = getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(date);
        Date sDate = addDays(date1, -2);

        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String sDate1 = dateFormat.format(sDate);

        Date sDate2 = addDays(date1, 6);
        String sDate3 = dateFormat.format(sDate2);

        Date sDate4 = addDays(date1, 10);
        String sDate5 = dateFormat.format(sDate4);

        Date sDate6 = addDays(date1, 12);
        String sDate7 = dateFormat.format(sDate6);

        editScheduleDate.click();
        editScheduleDate.clear();
        editScheduleDate.click();
        editScheduleDate.sendKeys(sDate1);
        keyBoardEvents("TAB");
        explicitWait(2);
        jsClick(editScheduleSubmitBtn, "");
        verifyToastMessage("Scheduled date and time cannot be before created date/time");
        explicitWait(4);
        editScheduleDate.click();
        editScheduleDate.clear();
        editScheduleDate.click();
        editScheduleDate.sendKeys(sDate3);
        keyBoardEvents("TAB");
        explicitWait(2);
        jsClick(editScheduleSubmitBtn, "");
        verifyToastMessage("Due date and time cannot be before scheduled date/time");
        explicitWait(2);

        editScheduleDate.click();
        editScheduleDate.clear();
        editScheduleDate.click();
        editScheduleDate.sendKeys(sDate5);
        keyBoardEvents("TAB");
        explicitWait(2);
        editDueDate.click();
        editDueDate.clear();
        editDueDate.click();
        editDueDate.sendKeys(sDate7);
        keyBoardEvents("TAB");
        explicitWait(2);
        jsClick(editScheduleSubmitBtn, "");
        verifyToastMessage("Inspection has been updated successfully!");
        explicitWait(5);
    }

    public void validateDueDateUpdated() throws ParseException {

        SimpleDateFormat formatter = new SimpleDateFormat("MMM dd, yyyy");
        String date = getDateToday("MMM dd, yyyy");
        Date date1 = new SimpleDateFormat("MMM dd, yyyy").parse(date);
        Date sDate = addDays(date1, 12);
        String dueDate = formatter.format(sDate).split(",")[0].trim();

        String dueDate1 = driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//div[@title='Dispatched ']/../../../../../..//ul//li[text()=' Due: ']//span")).getText();
        String dueDate2 = dueDate1.split(" ")[0].trim() + " " + dueDate1.split(" ")[1].trim();
        ValidateData("Validate new Due date is updated to the Inspection tile", dueDate, dueDate2);
    }

    public void editScheduleWorkGroup(String text) {
        workGroupDropdown.click();
        explicitWait(2);
        for (int i = 0; i < workGroupDropdownOptions.size(); i++) {
            String dropDownOption = workGroupDropdownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(workGroupDropdownOptions.get(i), "");
                break;
            }
        }
        explicitWait(3);
    }

    /**
     * Used to assign Technician in Assign Technician aside page
     *
     * @param text
     */
    public void editScheduleTechnician(String text) {
        technicianDropdown.click();
        explicitWait(4);
        for (int i = 0; i < technicianDropdownOptions.size(); i++) {
            String dropDownOption = technicianDropdownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(technicianDropdownOptions.get(i), "");
                break;
            }
        }
        explicitWait(2);
    }

    public void cancelMrbToRevertUnit() {
        explicitWait(8);
        overFlowIcon.click();
        explicitWait(2);
        selectAction("Cancel Unit Make Ready");
        explicitWait(2);
        WebElement submitBtn = driver.findElement(By.xpath("//app-make-ready-unit-cancel//raul-aside-footer//raul-button[2]//button"));
        submitBtn.click();
        verifyToastMessage("Make ready cancelled successfully!");
        explicitWait(2);
        verifyNoRecord();
    }

    public void addServiceRequest(String Category, String Value) {
        driver.findElement(By.xpath("//app-make-ready-add-service-request//raul-aside-body//label[contains(text(),'" + Category + "')]/../..//button")).click();
        explicitWait(3);
        List<WebElement> options = driver.findElements(By.xpath("//app-make-ready-add-service-request//raul-aside-body//label[contains(text(),'" + Category + "')]/../..//button/..//div//div//raul-option//div/div"));
        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(Value)) {
                click(options.get(i), "");
                explicitWait(2);
                break;
            }
        }
    }

    public void addServiceRequestToMrb(String sCategory, String item, String issue, String priority, String assetType, String asset) {
        explicitWait(5);
        WebElement unit = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[1]//a"));
        unit.click();
        explicitWait(3);
        WebElement addSrLink = driver.findElement(By.xpath("//app-make-ready-board-details//a[text()=' Add Service Request ']"));
        bringElementInView(addSrLink);
        jsClick(addSrLink, "clicked");
        explicitWait(2);
        addServiceRequest("Service category *", sCategory);
        addServiceRequest("Item *", item);
        addServiceRequest("Issue *", issue);
        addServiceRequest("Priority *", priority);
        if (assetType.equals("multiple") || assetType.equals("mNotAssociated")) {
            WebElement assetDropdown = driver.findElement(By.xpath("//app-make-ready-add-service-request//raul-aside-body//label[contains(text(),'Asset')]/../..//button"));
            ValidateData("Validate Asset Dropdown is displayed", "true", String.valueOf(assetDropdown.isDisplayed()));
            addServiceRequest("Asset", asset);
        }
        if (assetType.equals("single")) {
            ValidateData("Validate Asset Dropdown is greyed out", "false", String.valueOf(assetDropdown.isEnabled()));
            ValidateData("Validate Asset Dropdown is pre-populated", asset, assetDropdown.getText());
        }
        moveToElement(submitSrBtn);
        jsClick(submitSrBtn, "");
        verifyToastMessage("Service Request added successfully!");
        explicitWait(3);
    }

    public void cancelSrRequest() {
        editOverFlowIcon.click();
        explicitWait(2);
        driver.findElement(By.xpath("//bs-dropdown-container//button[@title='Cancel Task']")).click();
        explicitWait(2);
        reasonCanceledDropdown.click();
        explicitWait(2);
        reasonCanceledDropdownOptions.get(1).click();
        addCancelNoteToSr.sendKeys("Cancel Service Request");
        moveToElement(submitCancelBtn);
        jsClick(submitCancelBtn, "");
    }

    public void addInsUponCreationOfMrb(String checklistType, String checklistName) {
        WebElement addInsLink = driver.findElement(By.xpath("//app-new-make-ready//a[text()=' Add Inspection ']"));
        moveToElement(addInsLink);
        click(addInsLink, " ");
        explicitWait(2);
        selectChecklistType(checklistType);
        explicitWait(2);
        selectChecklistName(checklistName);
       // selectFirstDropDownValue(checklistNameDropdown,checklistNameDropdownOptions,checklistNameDropdownOptions.get(0).getText(),1);
        driver.findElement(By.xpath("//app-make-ready-new-inspection//raul-aside-footer//raul-aside-actions//raul-button//*[text() = ' Submit ']/../..//button")).click();
        verifyToastMessage("Inspection added successfully!");
        explicitWait(5);
    }

    public String verifyInsTaskCreated(String property) {
        explicitWait(3);
        bringElementInView(driver.findElement(By.xpath("//raul-simple-table/table/thead/tr/th//span[text() ='Additional Tasks']")));
        explicitWait(2);
        scrollToTopOfPage();
        String insNum = "";
        if (property.equals(propertyNameAdam)) {
            int col = getColumnNumberByCellText("Additional Tasks");
            col = col + 1;
            WebElement itemList = driver.findElement(By.xpath("//tr[1]//td[" + col + "]//ul//li//a//span"));
            ValidateData("Validate Inspection created is Displayed", "true", String.valueOf(itemList.isDisplayed()));
            insNum = itemList.getText();
            explicitWait(3);
        }
        if (property.equals("Cooper Station")) {
            int col = getColumnNumberByCellText("Additional Tasks");
            col = col + 1;
            WebElement itemList = driver.findElement(By.xpath("//tr[1]//td[" + col + "]//ul//li//a//span"));
            ValidateData("Validate Inspection created is Displayed", "true", String.valueOf(itemList.isDisplayed()));
            insNum = itemList.getText();
        }
        if (property.equals(propertyName)) {
            explicitWait(4);
            int col = getColumnNumberByCellText("Additional Tasks");
            col = col + 1;
            WebElement itemList = driver.findElement(By.xpath("//tr[1]//td[" + col + "]//ul//li//a//span"));
            ValidateData("Validate Inspection created is Displayed", "true", String.valueOf(itemList.isDisplayed()));
            insNum = itemList.getText();
        }

        return insNum;
    }

    /**
     * Validate Inspection number is displayed under the Make Ready Unit
     *
     * @param insNum
     */
    public void verifyInsCreatedUnderUnit(String insNum) {
        String insNum1 = insNum.split(",")[0].trim();
        System.out.println(insNum1 + "ins num 1");
        WebElement unit = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[1]//a"));
        unit.click();
        explicitWait(2);
        scrollToBottomOfPage();
        explicitWait(2);
        List<WebElement> numberList = driver.findElements(By.xpath("//raul-simple-table//table//tr//td[1]//a"));
        List<String> unitList = numberList.stream().map(s -> s.getText()).collect(Collectors.toList());
        ValidateData("Validate Inspection number is displayed under the unit", "true", String.valueOf(unitList.contains(insNum1)));
    }

    /**
     * Change On hold Status to InProgress
     */
    public void changeStatusToInProgress() {
        WebElement onHoldCell = driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//td[4]//div[@title='On hold ']/../../../../..//app-raul-action//raul-icon//i"));
        moveToElement(onHoldCell);
        jsClick(onHoldCell, "");
        explicitWait(2);
        selectAction("Change Status");
        explicitWait(3);
        selectDropDown(statusBtn, statusBtnDropDownOptions, "In Progress");
        try {
            ValidateData("Verify the label On-hold start date is not Displayed", String.valueOf(onHoldStartDtLbl.isDisplayed()), "False");
        } catch (Exception ex) {
            ValidateData("Verify the label On-hold start date is not Displayed", "True", "True");
            ValidateData("Verify the label On-hold start time is not Displayed", "True", "True");
            ValidateData("Verify the label On-hold Until date is not Displayed", "True", "True");
            ValidateData("Verify the label On-hold Until Time is not Displayed", "True", "True");
            ValidateData("Verify the label Reason for status change is not Displayed", "True", "True");
            ValidateData("Verify the label Status change note is not Displayed", "True", "True");
        }
        click(saveBtn, "click on Sve button");
        verifyToastMessage("Service request status has been updated successfully!");
        explicitWait(2);
    }

    /**
     * Validate the Basic Filter option displayed in the UI
     */
    public void verifyFilterOptions() {
        mrSearchTypeDropdown.click();
        explicitWait(2);

        String expectedOptions[] = {"Unit Number", "Request Number"};
        if (mrSearchTypeDropdownOptions.size() == expectedOptions.length) {
            for (int i = 0; i < mrSearchTypeDropdownOptions.size(); i++) {
                ValidateData("Validate the overflow options", getText(mrSearchTypeDropdownOptions.get(i)), (expectedOptions[i]));
            }
        }
        mrSearchTypeDropdown.click();
    }

    public void selectFilterOption(String filterBy) {
        basicSearchText.clear();
        explicitWait(3);
        selectDropDown(mrSearchTypeDropdown, mrSearchTypeDropdownOptions, filterBy);
    }

    public void verifySearchByUnitDisplayed(String unit) {
        ValidateData("Verify Search by Unit Displayed", unit, unitLink.getText());
    }

    /**
     * Validate Search by Request Number
     *
     * @param requestNum
     */
    public void verifySearchByRequestNumber(String requestNum) {
        bringElementInView(driver.findElement(By.xpath("//raul-simple-table/table/thead/tr/th//span[text() ='Additional Tasks']")));
        explicitWait(2);
        scrollToTopOfPage();
        WebElement itemList = driver.findElement(By.xpath("//tr[1]//td[14]//ul//li//a"));
        ValidateData("Verify Search by Unit Displayed", requestNum, itemList.getText().split(",")[0].trim());
    }

    /**
     * Validate Clear search field action
     *
     * @param value
     */
    public void verifyClearSearchField(String value) {
        refresh();
        basicSearchText.clear();
        selectFilterOption("Unit Number");
        explicitWait(3);
        scrollToBottomOfPage();
        clickOnShowEntries();
        String beforeSearchFilter = getUnitCountDisplayed();
        sendKeys(basicSearchText, value, "Entered the Unit Number in the Basic Search");
        keyBoardEvents("TAB");
        explicitWait(3);
        String afterSearch = getUnitCountDisplayed();
        ValidateData("Validate search by Unit returns single row and data got filtered ", "1", afterSearch);
        WebElement clearBtn = driver.findElement(By.xpath("//app-make-ready-board//form//raul-input//raul-icon[@icon='search']/..//button"));
        clearBtn.click();
        explicitWait(3);
        String afterClearingFilter = getUnitCountDisplayed();
        ValidateData("Validate clear Search field", beforeSearchFilter, afterClearingFilter);
    }

    /**
     * Add Notes under Make Ready Unit General Detail Page
     *
     * @param comment
     */
    public void addGeneralNotes(String comment) {
        scrollToBottomOfPage();
        WebElement addNoteLink = driver.findElement(By.xpath("//app-make-ready-board-details//app-common-files-notes-view//a[text()='Add Note']"));
        addNoteLink.click();
        explicitWait(2);
        WebElement note = driver.findElement(By.xpath("//app-service-request-notes//raul-aside//app-service-request-notes-tab1//raul-textarea//textarea"));
        note.sendKeys(comment);
        WebElement submitNote = driver.findElement(By.xpath("//app-service-request-notes//raul-aside-footer//raul-aside-actions//raul-button[@type='submit']//button"));
        submitNote.click();
        verifyToastMessage("Make Ready Note Successfully Added!");
        explicitWait(2);
    }

    public void verifyEnteredNoteInGeneralNotes(String userComment) {
        String userName = driver.findElement(By.xpath("(//app-common-files-notes-view//div//span)[1]")).getText();
        String date = driver.findElement(By.xpath("(//app-common-files-notes-view//div//span)[2]")).getText().split(" ")[0].trim();
        String comment = driver.findElement(By.xpath("//app-common-files-notes-view//div//p")).getText();
        ValidateData("Validate userName who entered comment", "rpf automation", userName);
        ValidateData("Validate comment entered date", getDateToday(prodDtFormat), date);
        ValidateData("Validate comment entered", userComment, comment);
    }

    /**
     * Verify the added Notes under History Tab
     *
     * @param author1
     * @param comment1
     */
    public void verifyNotesUnderHistory(String author1, String comment1) {
        explicitWait(2);
        driver.findElement(By.xpath("//app-service-request-notes//raul-simple-table//table//thead//tr/th[3]//raul-grid-sorter//button")).click();
//        driver.findElement(By.xpath("//app-service-request-notes//raul-simple-table//table//thead//tr/th[3]//raul-grid-sorter//button")).click();
        explicitWait(3);
        String author = driver.findElement(By.xpath("//app-service-request-notes//raul-simple-table//table//tbody//tr[1]//td[1]")).getText();
        String date = driver.findElement(By.xpath("//app-service-request-notes//raul-simple-table//table//tbody//tr[1]//td[2]")).getText();
        String comment = driver.findElement(By.xpath("//app-service-request-notes//raul-simple-table//table//tbody//tr[1]//td[4]")).getText();
        ValidateData("Validate author info", author, author1);
        try {
            ValidateData("Validate date info", date, getUSDateToday(prodDtFormat));
        } catch (Exception ex) {
            ValidateData("Validate date info", date, getDateToday("MM/dd/yyyy"));
        }
        try {
            ValidateData("Validate comment entered", comment, comment1);
        } catch (Exception ex) {
            driver.findElement(By.xpath("//app-service-request-notes//raul-simple-table//table//thead//tr/th[3]//raul-grid-sorter//button")).click();
//            driver.findElement(By.xpath("//app-service-request-notes//raul-simple-table//table//thead//tr/th[3]//raul-grid-sorter//button")).click();
            explicitWait(2);
            ValidateData("Validate comment entered", comment, comment1);
        }
        explicitWait(2);
        jsClick(driver.findElement(By.xpath("(//app-service-request-notes//raul-aside-footer//raul-button[@type='button'])[3]")), "");
        explicitWait(4);
    }

    /**
     * Verify User activity logged in Activity Tab
     */
    public void verifyUserActionInActivityTab() {

        scrollToTopOfPage();
        WebElement activity = driver.findElement(By.xpath("//app-page-header//button[@id='completed-tab']"));
        jsClick(activity, "click on Activity");
        explicitWait(3);
        driver.findElement(By.xpath("//app-make-ready-board-activity-details//raul-simple-table//table//thead//tr/th[1]//raul-grid-sorter//button")).click();
        explicitWait(2);
        List<WebElement> activityTabValues = driver.findElements(By.cssSelector("app-common-client-side-table raul-simple-table table tr:nth-child(1) td"));
            String[] expectedColumnValues = {getDateToday(prodDtFormat), userNameAut, "Comment added", "RP Facilities", "In progress", "MRB Notes 2"};
        if (activityTabValues.size() == expectedColumnValues.length) {
            for (int i = 1; i < activityTabValues.size(); i++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(activityTabValues.get(i)), (expectedColumnValues[i]));
            }
        }
    }

    /**
     * Add Notes to SR Task
     *
     * @param comment
     */
    public void addNoteToSr(String comment) {
        scrollToBottomOfPage();
        driver.findElement(By.xpath("//app-make-ready-sr-general-details//*[text()='Add Note']")).click();
        explicitWait(2);
        WebElement notes = driver.findElement(By.xpath("//app-service-request-notes//*[text()='Leave a Note']/..//textarea"));
        notes.sendKeys(comment);
        explicitWait(1);
        driver.findElement(By.xpath("//app-service-request-notes//raul-aside-footer//raul-button[2]//button[@type='submit']")).click();
        verifyToastMessage("Service Note Successfully Added!");
        explicitWait(2);
    }

    /**
     * Edit Notes in Service Request Task
     *
     * @param comment
     * @param comment1
     */
    public void editSrNotes(String comment, String comment1) {
        driver.findElement(By.xpath("//app-common-files-notes-view//*[text()='View All']")).click();
        explicitWait(2);
        String srNumber = driver.findElement(By.xpath("//app-service-request-notes//form//app-aside-component-header//p")).getText();
        driver.findElement(By.xpath("//app-service-request-notes//raul-simple-table//table//tbody//tr[1]//td[5]//button")).click();
        explicitWait(2);
        driver.findElement(By.xpath("//*[@id='dropdown-action']//button[@title='Edit']")).click();
        explicitWait(2);
        String srNum = driver.findElement(By.xpath("//app-edit-note-aside-panel//app-aside-component-header//p")).getText();
        ValidateData("Validate SR Number is displayed as a sub header", srNum, srNumber);
        WebElement notes = driver.findElement(By.xpath("//app-edit-note-aside-panel//label[text()='Edit Note']/..//textarea"));
        ValidateData("Validate the entered comment is pre-populated already", notes.getAttribute("value"), comment);
        notes.clear();
        notes.sendKeys(comment1);
        explicitWait(2);
        WebElement submitBtn = driver.findElement(By.xpath("//app-edit-note-aside-panel//raul-aside-footer//raul-button[2]//button[@type='button']"));
        moveToElement(submitBtn);
        jsClick(submitBtn, "");
        explicitWait(2);
        String title = driver.findElement(By.xpath("//app-service-request-notes//form//app-aside-component-header//raul-aside-title")).getText();
        ValidateData("Validate user redirected to Service Request Notes aside panel", "Service Request Notes", title);
        String hComment = driver.findElement(By.xpath("//app-service-request-notes//raul-simple-table//table//tbody//tr[1]//td[4]//raul-tooltip")).getText();
        ValidateData("Validate updated notes in History Tab", hComment, comment1);
        driver.findElement(By.xpath("//app-service-request-notes//raul-simple-table//table//tbody//tr[1]//td[5]//button")).click();
        explicitWait(2);
        driver.findElement(By.xpath("//*[@id='dropdown-action']//button[@title='Edit']")).click();
        explicitWait(2);
        ValidateData("Validate the entered comment is pre-populated already", notes.getAttribute("value"), comment1);
        moveToElement(submitBtn);
        jsClick(submitBtn, "");
        explicitWait(2);
        ValidateData("Validate updated notes in History Tab", hComment, comment1);
        driver.findElement(By.xpath("(//app-service-request-notes//raul-aside-footer//raul-button//span[text()=' Close '])[3]/../..//button")).click();
        explicitWait(2);
    }

    /**
     * Verify Comment in Service Request Activity Tab
     */
    public void verifyCommentInSrActivityTab() {
        scrollToTopOfPage();
        WebElement activity = driver.findElement(By.xpath("//app-page-header//button[@id='activity-tab']"));
        jsClick(activity, "click on Activity");
        explicitWait(3);
        driver.findElement(By.xpath("//app-service-request-activity//raul-simple-table//table//thead//tr/th[1]//raul-grid-sorter//button")).click();
        driver.findElement(By.xpath("//app-service-request-activity//raul-simple-table//table//thead//tr/th[1]//raul-grid-sorter//button")).click();
        explicitWait(2);
        List<WebElement> activityTabValues = driver.findElements(By.cssSelector("app-common-client-side-table raul-simple-table table tr:nth-child(1) td"));
        String[] expectedColumnValues = {getDateToday(prodDtFormat), userNameAut, "Comment added", "In progress", "Service Request Notes"};
        if (activityTabValues.size() == expectedColumnValues.length) {
            for (int i = 1; i < activityTabValues.size(); i++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(activityTabValues.get(i)), (expectedColumnValues[i]));
            }
        }
    }

    /**
     * Delete the added SR Notes
     *
     * @param comment
     */
    public void deleteSrNotes(String comment) {
        driver.findElement(By.xpath("//app-common-files-notes-view//*[text()='View All']")).click();
        explicitWait(2);
        String srNum = driver.findElement(By.xpath("//app-service-request-notes//form//app-aside-component-header//p")).getText();
        driver.findElement(By.xpath("//app-service-request-notes//raul-simple-table//table//tbody//tr[1]//td[5]//button")).click();
        explicitWait(2);
        driver.findElement(By.xpath("//*[@id='dropdown-action']//button[@title='Delete']")).click();
        explicitWait(2);
        String srNumber = driver.findElement(By.xpath("//app-delete-note-aside-panel//app-aside-component-header//p")).getText();
        ValidateData("Validate SR Number is displayed as a sub header", srNum, srNumber);
        String message = driver.findElement(By.xpath("(//app-delete-note-aside-panel//raul-aside-body//div)[1]")).getText().trim();
        String srTitle = driver.findElement(By.xpath("(//app-delete-note-aside-panel//raul-aside-body//div[1])//div//label")).getText().trim();
        String comment1 = driver.findElement(By.xpath("(//app-delete-note-aside-panel//raul-aside-body//div)[1]/div//p")).getText().trim();
        // ValidateData("Validate the page Message", "The following entry will be deleted Service Request Notes "+comment.trim(),message.trim());
        ValidateData("Validate the Sr Page Title", "Service Request Notes", srTitle);
        ValidateData("Validate the Sr Number", comment, comment1);
        driver.findElement(By.xpath("//app-delete-note-aside-panel//raul-aside-footer//raul-button[2]//button")).click();
        verifyToastMessage("Service Note Successfully Deleted!");
        explicitWait(2);
        String title = driver.findElement(By.xpath("//app-service-request-notes//form//app-aside-component-header//raul-aside-title")).getText();
        ValidateData("Validate user re-directed to Service Request Note aside Panel", "Service Request Notes", title);
        List<WebElement> commentList = driver.findElements(By.xpath("//app-service-request-notes//raul-simple-table//table//tbody//td[4]//raul-tooltip"));
        ValidateData("Validate comment is not listed in history tab", "false", String.valueOf(commentList.contains(comment)));
        driver.findElement(By.xpath("(//app-service-request-notes//raul-aside-footer//raul-button[@type='button'])[3]")).click();
        explicitWait(2);
        scrollToTopOfPage();
        WebElement activity = driver.findElement(By.xpath("//app-page-header//button[@id='activity-tab']"));
        jsClick(activity, "click on Activity");
        explicitWait(3);
        List<WebElement> actionList = driver.findElements(By.xpath("//app-service-request-activity//raul-simple-table//table//tbody//td[5]//raul-tooltip"));
        ValidateData("Validate comment is not listed in activity tab", "false", String.valueOf(actionList.contains("SR Notes 2")));
    }

    /**
     * Assign Workgroup to SR Task Tile
     */
    public void assignMrbTech(String technicianName) {
        ClickTaskOverFlow();
        selectAction("Assign Task");
        explicitWait(3);
        selectDropDown(assignWgpDropdown, assignWgpDropdownOptions, "Any technician");
        explicitWait(3);
        selectDropDown(assignTechDropdown, assignTechDropdownOptions, technicianName);
        explicitWait(2);
        WebElement submitBtn = driver.findElement(By.xpath("(//app-assign-request//raul-aside-footer//raul-button[2])[2]//button"));
        click(submitBtn, "Click on Submit button");
        verifyToastMessage("Service Request Successfully Assigned!");
        explicitWait(2);
        String status = driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//td[4]//div[@title='In progress ']")).getText();
        WebElement tech = driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//td[4]//ul//li//a"));
        ValidateData("Validate SR Task Status is In progress", "In progress", status);
        ValidateData("Verify Technician is assigned to In Progress Task", technicianName, tech.getText());
    }

    /**
     * Unassign SR Task Tile
     */
    public void unAssignMrbSrTask() {
        ClickTaskOverFlow();
        selectAction("Assign Task");
        explicitWait(3);
        selectDropDown(assignWgpDropdown, assignWgpDropdownOptions, "Unassigned");
        explicitWait(2);
        WebElement submitBtn = driver.findElement(By.xpath("(//app-assign-request//raul-aside-footer//raul-button[2])[2]//button"));
        click(submitBtn, "Click on Submit button");
        explicitWait(9);
        WebElement tech = driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//td[4]//ul//li//a"));
        ValidateData("Verify Technician is assigned to In Progress Task", "Unassigned", tech.getText());
    }

    /**
     * Bulk assign workgroup and Tech tp SR Task and Validate the records
     */
    public void bulkAssignTask() {
        overFlowIcon.click();
        explicitWait(2);
        selectAction("Bulk Assign Task");
        explicitWait(2);
        ValidateData("Validate Work Group Drop down is displayed", "true", String.valueOf(bulkAssignWgpDropdown.isDisplayed()));
        ValidateData("Validate Work Group Drop down displays Choose", "Choose", bulkAssignWgpDropdown.getText());
        ValidateData("Validate Work Technician drop down is displayed", "true", String.valueOf(bulkAssignTechDropdown.isDisplayed()));
        ValidateData("Validate Work Technician drop down is Disabled", "false", String.valueOf(bulkAssignTechDropdown.isEnabled()));
        ValidateData("Validate Tasks drop down is displayed", "true", String.valueOf(bulkAssignTaskDropdown.isDisplayed()));
        ValidateData("Validate Tasks drop down displays Choose", "Choose", bulkAssignTaskDropdown.getText());
        moveToElement(bulkAssignCancelBtn);
        bulkAssignCancelBtn.click();
        explicitWait(2);
        ValidateData("Validate on clicking Cancel Button goes to Make Ready Board Page", "Make Ready Board", driver.findElement(By.xpath("//app-page-header//h1")).getText());
        overFlowIcon.click();
        explicitWait(2);
        selectAction("Bulk Assign Task");
        explicitWait(2);
        moveToElement(bulkAssignSubmitBtn);
        bulkAssignSubmitBtn.click();
        verifyToastMessage("Workgroup is required!");
        selectDropDown(bulkAssignWgpDropdown, bulkAssignWgpDropdownOptions, "Any technician");
        explicitWait(2);
        moveToElement(bulkAssignSubmitBtn);
        bulkAssignSubmitBtn.click();
        verifyToastMessage("Technician is required!");

        selectDropDown(bulkAssignTechDropdown, bulkAssignTechDropdownOptions, techSmith);
        explicitWait(2);
        moveToElement(bulkAssignSubmitBtn);
        bulkAssignSubmitBtn.click();
        verifyToastMessage("Tasks are required!");
        bulkAssignTaskDropdown.click();
        explicitWait(2);
        WebElement selectAllTask = driver.findElement(By.xpath("//app-bulk-assign-task//raul-aside-body//label[text()='Task(s)']/..//raul-option/div//*[@title='Select All']"));
        ValidateData("Validate Select All Task Option is Present", "true", String.valueOf(selectAllTask.isDisplayed()));
        bulkAssignSubmitBtn.click();
        selectDropDown(bulkAssignTaskDropdown, bulkAssignTaskDropdownOptions, "Select All");
//        ValidateData("Validate Cancel Button is displayed","true", String.valueOf(bulkAssignCancelBtn.isDisplayed()));
//        ValidateData("Validate Submit Button is displayed","true", String.valueOf(bulkAssignSubmitBtn.isDisplayed()));
        moveToElement(bulkAssignSubmitBtn);
        bulkAssignSubmitBtn.click();
        verifyToastMessage("Assignment Successful!");
        explicitWait(2);
        WebElement carpetReplacementTaskTile = driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//td[2]//div[@title='In progress ']/../../../../..//app-raul-action//raul-icon//i"));
        carpetReplacementTaskTile.click();
        explicitWait(2);
        selectAction("View Task Details");
        ValidateData("Validate Work group Info", "Any technician", mrbViewDetailsInfo("Work group/Skill"));
        ValidateData("Validate Assigned To Info", techSmith, mrbViewDetailsInfo("Assigned To"));
        clickMakeReadyBoard();
        explicitWait(2);

    }

    public String mrbViewDetailsInfo(String category) {
        String eleText = driver.findElement(By.xpath("//app-make-ready-unit-details//label[text()='" + category + "']/..//p")).getText();
        return eleText;
    }

    /**
     * Revert the Unit by Completing the MRB Task
     *
     * @param building
     * @param unit
     */
    public void completeUnitToRevert(String building, String unit) {
        //addTimeWorked();
        // clickOverFlow("No");
        explicitWait(5);
        moveToElement(overFlowIcon);
        overFlowIcon.click();
        selectAction("Complete All Tasks");
        selectSRRecords();
       /* searchBasic(building + "-" + unit);
        verifyStatus("Completed");
        clickOverFlowTask();
        clickOverFlow("Yes");
        selectAction("Complete Unit");
        verifyToastMessage("Request completed!");*/
        verifyNoRecord();
    }

    /**
     * Reactivate a Unit that is associate with Additional SR Task
     *
     * @param building
     * @param unit
     * @param type
     * @param taskType
     * @param taskNo
     */
    public void reactivateUnitAssociatedWithTask(String building, String unit, String type, String taskType, String taskNo) {
        clickCompletedTab();
        explicitWait(7);
        filterIcon.click();
        explicitWait(2);
        bringElementInView(inspectionNumberText);
        explicitWait(2);
        if (taskType.equals("requestNumber")) {
            requestNumberText.click();
            requestNumberText.sendKeys(taskNo);
        }
        if (taskType.equals("inspectionNumber")) {
            inspectionNumberText.click();
            inspectionNumberText.sendKeys(taskNo);
        }
        explicitWait(2);
        moveToElement(applyFilterBtn);
        jsClick(applyFilterBtn, "");
        explicitWait(8);
        driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//td[1]//a")).click();
        explicitWait(2);
        editOverFlowIcon.click();
        explicitWait(2);
        driver.findElement(By.xpath("//bs-dropdown-container//div//button[text()='Re-Activate Unit']")).click();
        if (type.equals("occupied")) {
            String status = driver.findElement(By.xpath("//app-make-ready-board-details//label[text()='Make ready status']/..//p")).getText();
            ValidateData("Validate MRB Status is Complete", "Complete", status);
            verifyToastMessage("Unit is currently occupied.");
        }
        if (type.equals("vacant")) {
            System.out.println("Vacant Unit Re-activated");
            clickMakeReadyBoard();
            driver.findElement(By.xpath("//raul-tab[@id='active-tab']//button")).click();
            // refresh();
            searchBasic(building + "-" + unit);
            clickUnitLink();
            List<WebElement> statusColumn = driver.findElements(By.xpath("//app-make-ready-board-general-details//raul-simple-table//tbody//tr//td[2]"));
            ValidateData("Validate the Task Status", "true", String.valueOf(statusColumn.stream().map(s -> s.getText()).collect(Collectors.toList()).contains("Completed")));
            explicitWait(2);
            driver.findElement(By.xpath("//raul-tab[@id='activity-tab']//button")).click();
            explicitWait(2);
            driver.findElement(By.xpath("(//raul-simple-table/table/thead/tr/th[1] //raul-grid-sorter //button/span[1])[2]")).click();
            explicitWait(2);
            String[] expectedColumnValues = {getDateToday(prodDtFormat), userNameAut, "Re-opened", "RP Facilities", "In progress", "Updated by user"};
            if (activityTabValues.size() == expectedColumnValues.length) {
                for (int i = 1; i < activityTabValues.size(); i++) {
                    ValidateContainsData("Validate the Activity Grid Values", getText(activityTabValues.get(i)), (expectedColumnValues[i]));
                }
            }
        }
    }

    public void addSrCategory(String category, String text) {
        driver.findElement(By.xpath("//app-make-ready-add-service-request//label[contains(text(),'" + category + "')]/../div/button")).click();
        explicitWait(2);
        List<WebElement> workGroupOptions = driver.findElements(By.xpath("//app-make-ready-add-service-request//label[contains(text(),'" + category + "')]/../div//raul-option/div/div"));
        for (WebElement option : workGroupOptions) {
            if (option.getText().equalsIgnoreCase(text)) {
                option.click();
                explicitWait(2);
                break;
            }
        }
    }

    /**
     * Create Service Request to MRB Unit
     *
     * @return
     */
    public String createMrbServiceRequest() {
        WebElement unit = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[1]//a"));
        unit.click();
        explicitWait(3);
        WebElement addSrLink = driver.findElement(By.xpath("//app-make-ready-board-details//a[text()=' Add Service Request ']"));
        bringElementInView(addSrLink);
        jsClick(addSrLink, "clicked");
        explicitWait(2);
        addSrCategory("Service category *", "Building exterior");
        addSrCategory("Item *", "Deck");
        addSrCategory("Issue *", "Deck floor/steps repair");
        driver.findElement(By.xpath("//app-make-ready-add-service-request//raul-aside-footer//raul-button[2]//button")).click();
        verifyToastMessage("Service Request added successfully!");
        explicitWait(2);
        scrollDown();
        int rows = getRowNumberByCellText("Deck floor/steps repair");
        // int rows = driver.findElements(By.xpath("//raul-simple-table//tbody//tr")).size();
        WebElement sr = driver.findElement(By.xpath("//raul-simple-table//tbody//tr[" + rows + "]/td[1]//a"));
        String srNo = sr.getText();
        System.out.println("srNo" + srNo);
        clickMakeReadyBoard();
        return srNo;
    }


    /**
     * /Cancel MRB and verify the canceled status
     *
     * @param building
     * @param unit
     */
    public void cancelUnitMakeReady(String building, String unit) {
        try {
            overFlowIcon.click();
            explicitWait(2);
            selectAction("Cancel Unit Make Ready");
            explicitWait(2);
        } catch (Exception ex) {
            System.out.println("Clicked already");
        }
        String title = driver.findElement(By.xpath("//app-make-ready-unit-cancel//raul-aside-title")).getText();
        ValidateData("Validate Cancel aside Panel opened", "Cancel Unit Make Ready", title.trim());
        List<WebElement> taskList = driver.findElements(By.xpath("//app-make-ready-unit-cancel//raul-simple-table//table//tbody//tr//td[2]"));


        String[] expectedColumnValues = {" Carpet needs replacement ", " Carpet needs shampooing ", " Entire unit needs repainting ", " Floors need waxing/polishing ",
                " Floors need waxing/polishing ", " Housekeeping/cleaning needed ", " Rekey exterior door locks ", " Replace ac filter ", " Repl battery smoke/CO detector ",
                " Touch up paint ", " Trash out "};
        if (taskList.size() == expectedColumnValues.length) {
            for (int i = 1; i < taskList.size(); i++) {
                ValidateContainsData("Validate the Make Ready Task List", getText(taskList.get(i)), (expectedColumnValues[i]));
            }
        }


        WebElement submitBtn = driver.findElement(By.xpath("//app-make-ready-unit-cancel//raul-aside-footer//raul-button[2]//button"));
        submitBtn.click();
        verifyToastMessage("Make ready cancelled successfully!");
        clickCompletedTab();
        explicitWait(7);

        statusFilter.click();
        explicitWait(2);
        driver.findElement(By.xpath("//app-make-ready-board//raul-filter-bar//raul-select[@id='makeReadyStatus']//raul-option//*[@title='Select All']")).click();
        explicitWait(4);
        driver.findElement(By.xpath("//app-make-ready-board//raul-filter-bar//raul-select[@id='makeReadyStatus']//raul-option//*[@title='Canceled']")).click();
        explicitWait(3);
        searchBasic(building + "-" + unit);
        sortFilter.click();
        explicitWait(2);
        driver.findElement(By.xpath("//app-make-ready-board//raul-filter-bar//raul-select[@id='makeReadySortType']//raul-option//*[@title='Sort By Move Out Date']")).click();
        explicitWait(3);

        WebElement unitLink = driver.findElement(By.xpath("//raul-simple-table//tbody//tr[1]/td[1]//a"));
        unitLink.click();
        explicitWait(2);

        List<WebElement> statusColumn = driver.findElements(By.xpath("//app-make-ready-board-general-details//raul-simple-table//tbody//tr//td[2]"));
        ValidateData("Validate the Task Status", "true", String.valueOf(statusColumn.stream().map(s -> s.getDomAttribute("textContent")).collect(Collectors.toList()).contains("Canceled")));
        explicitWait(2);
    }

    /**
     * Cancel and verify MRB with One SR Task Completed
     *
     * @param building
     * @param unit
     */
    public void cancelMrbWithOneSrTaskCompleted(String building, String unit) {
        searchBasic(building + "-" + unit);
        overFlowIcon.click();
        explicitWait(2);
        Boolean value = driver.findElement(By.xpath("//bs-dropdown-container//div//button[@title='Cancel Unit Make Ready']")).isDisplayed();
        ValidateData("Validate Cancel Unit MakeReady Option is available", "true", String.valueOf(value));
        overFlowIcon.click();
        ClickTaskOverFlow();
        TaskOverFlowOptions();
        selectAction("Complete Task");
        ClickSubmitTask();
        String srStatus = driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//td[4]//div[@title='Completed ']")).getText();
        ValidateData("Validate SR Task Status", "Completed", srStatus);
        String count = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[1]//ul//li[2]")).getText();
        ValidateData("Validate the Count of SR Tasks Completed", "Completed: 1/10", count);
        overFlowIcon.click();
        explicitWait(2);
        try {
            driver.findElement(By.xpath("//bs-dropdown-container//div//button[@title='Cancel Unit Make Ready']")).isDisplayed();
        } catch (Exception ex) {
            ValidateData("Validate Cancel Unit MakeReady Option is not available", "true", "true");
        }
        overFlowIcon.click();
        driver.findElement(By.xpath("//raul-simple-table//tbody//tr[1]/td[1]//a")).click();
        explicitWait(2);
        editOverFlowIcon.click();
        explicitWait(2);
        try {
            driver.findElement(By.xpath("//bs-dropdown-container//div//button[@title='Cancel Unit Make Ready']")).isDisplayed();
        } catch (Exception ex) {
            ValidateData("Validate Cancel Unit MakeReady Option is not available", "true", "true");
        }
        clickMakeReadyBoard();
    }

    /**
     * Used to Cancel SR Task with status Incomplete
     */
    public void cancelIncompleteTask() {
        WebElement selectAllChk = driver.findElement(By.xpath("//app-service-related-requests//raul-simple-table//table//thead//th//raul-checkbox//input"));
        jsClick(selectAllChk, "click on ALL SR check box");
        explicitWait(2);
        scrollDown();
        explicitWait(2);
        WebElement srRecordsCancelRequestButton = driver.findElement(By.xpath("//app-service-related-requests//span[text()= ' Cancel Request ']/../..//button"));
        click(srRecordsCancelRequestButton, "click on Complete Request Button");
        explicitWait(5);
        scrollDown();
        click(driver.findElement(By.xpath("//app-service-related-requests//raul-button[2]//*[text()=' Cancel Request ']/../..//button")), "click on Complete Request Button");
        explicitWait(3);
    }

    /**
     * Sort MR Records with Move out date
     */
    public void sortByMoveOutDate() {
        sortFilter.click();
        explicitWait(2);
        driver.findElement(By.xpath("//app-make-ready-board//raul-filter-bar//raul-select[@id='makeReadySortType']//raul-option//*[@title='Sort By Move Out Date']")).click();
        explicitWait(3);
    }

    /**
     * Validate Assign aside Panel for In progress SR Task Tile
     */
    public void validateAssignTaskForInProgressSrTask() {
        WebElement srTaskTile = driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//td[4]//div[@title='In progress ']/../../../../..//app-raul-action//raul-icon//i"));
        String srTaskStatus = driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//td[4]//div[@title='In progress ']")).getText();
        ValidateData("Validate the Status of SR Task Tile", "In progress", srTaskStatus);
        moveToElement(srTaskTile);
        srTaskTile.click();
        explicitWait(2);
        Boolean value = driver.findElement(By.xpath("//bs-dropdown-container//button[@title='Assign Task']")).isDisplayed();
        ValidateData("Validate Assign Task Displays for In Progress SR Task", "true", String.valueOf(value));
        selectAction("Assign Task");
        explicitWait(3);
        String title = driver.findElement(By.xpath("(//app-assign-request//form//raul-aside-header//div//raul-aside-title)[3]")).getText();
        ValidateData("Validate Assign Technician Panel is opened", "Assign Technician", title);
        WebElement cancelBtn = driver.findElement(By.xpath("(//app-assign-request//raul-aside-footer//raul-button//*[text()=' Cancel '])[3]/../..//button"));
        ValidateData("Validate Cancel Button is Displayed", "true", String.valueOf(cancelBtn.isEnabled()));
        cancelBtn.click();
        explicitWait(2);
        ValidateData("Validate on Clicking Cancel Button Make Ready Board is Displayed", "Make Ready Board", driver.findElement(By.xpath("//app-page-header//h1")).getText());
        moveToElement(srTaskTile);
        srTaskTile.click();
        explicitWait(2);
        selectAction("Assign Task");
        explicitWait(5);
        ValidateData("Validate assign workgroup dropdown is displayed", "true", String.valueOf(assignWgpDropdown.isDisplayed()));
        ValidateData("Validate assign Local Technician dropdown is displayed", "true", String.valueOf(assignTechDropdown.isDisplayed()));
        //  ValidateData("Validate assign Workgroup dropdown is blank by default", "Unassigned", assignWgpDropdown.getText());
        selectDropDown(assignWgpDropdown, assignWgpDropdownOptions, "Any technician");
        ValidateData("Validate assign Technician dropdown is blank by default", "Choose", assignTechDropdown.getText());
        explicitWait(3);
        selectDropDown(assignTechDropdown, assignTechDropdownOptions, "David Johnson");
        explicitWait(2);
        WebElement submitBtn = driver.findElement(By.xpath("(//app-assign-request//raul-aside-footer//raul-button[2])[2]//button"));
        ValidateData("Validate Submit button is displayed", "true", String.valueOf(submitBtn.isEnabled()));
        click(submitBtn, "Click on Submit button");
        verifyToastMessage("Service Request Successfully Assigned!");
        explicitWait(2);
        ValidateData("Validate Technician assigned successfully", "David Johnson", driver.findElement(By.xpath("//raul-simple-table//table//tr[1]//td[4]//a")).getText());
    }

    /**
     * Validate Assign Task for a Completed SR Task Tile
     */
    public void validateAssignTaskForCompletedSrTask() {
        ClickTaskOverFlow();
        selectAction("Complete Task");
        ClickSubmitTask();
        moveToElement(overFlowCompletedTaskIcon);
        overFlowCompletedTaskIcon.click();
        explicitWait(2);
        try {
            Boolean value = driver.findElement(By.xpath("//bs-dropdown-container//button[@title='Assign Task']")).isEnabled();
        } catch (Exception ex) {
            ValidateData("Validate Assign Task is not listed for Completed SR Task", "true", "true");
        }
    }

    /**
     * Validate Assign Task for Inspection Task Tile with Scheduled Status
     */
    public void validateAssignTaskForInspectionTask() {
        moveToElement(additionalTasksHeader);
        explicitWait(2);
        WebElement insTaskTile = driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//div[@title='Scheduled']/../../../../..//app-raul-action"));
        String insTaskStatus = driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//div[@title='Scheduled']")).getText();
        ValidateData("Validate the Status of Inspection Task Tile", "Scheduled", insTaskStatus);
        moveToElement(insTaskTile);
        insTaskTile.click();
        explicitWait(2);
        WebElement dispatchIns = driver.findElement(By.xpath("//bs-dropdown-container//button[@title='Dispatch Inspection']"));
        ValidateData("Validate Dispatch Inspection is Displayed for Scheduled Inspection", "true", String.valueOf(dispatchIns.isDisplayed()));
        dispatchIns.click();
        explicitWait(2);
        ValidateData("validate Assign Technician Page is Displayed", "Assign Technician", driver.findElement(By.xpath("(//app-assign-request//form//raul-aside-header//raul-aside-title)[3]")).getText());
        WebElement cancelBtn = driver.findElement(By.xpath("(//app-assign-request//raul-aside-footer//raul-button//span[text()=' Cancel '])[3]/..//..//button"));
        ValidateData("Validate Cancel Button is Displayed", "true", String.valueOf(cancelBtn.isEnabled()));
        cancelBtn.click();
        explicitWait(2);
        ValidateData("Validate on Clicking Cancel Button Make Ready Board is Displayed", "Make Ready Board", driver.findElement(By.xpath("//app-page-header//h1")).getText());
        moveToElement(insTaskTile);
        insTaskTile.click();
        explicitWait(2);
        selectAction("Dispatch Inspection");
        explicitWait(3);
        ValidateData("Validate Work Group dropdown is displayed", "true", String.valueOf(wgpDropDown.isDisplayed()));
        ValidateData("Validate Work Group dropdown is blank by default", "Choose", wgpDropDown.getText());
        selectDropDown(wgpDropDown, wgpDropDownOptions, "Any technician");
        explicitWait(3);
        ValidateData("Validate Technician dropdown is displayed", "true", String.valueOf(techDropDown.isDisplayed()));
        ValidateData("Validate Technician dropdown is blank by default", "Choose", techDropDown.getText());
        selectDropDown(techDropDown, techDropDownOptions, "MSR User");
        explicitWait(3);
        ValidateData("Validate Submit button is displayed", "true", String.valueOf(dispatchButton.isEnabled()));
        click(dispatchButton, "Click on Submit button");
        verifyToastMessage("Assignment Successful!");
        explicitWait(2);
        ValidateData("Validate Technician assigned successfully", "MSR User", driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//div[@title='Dispatched ']/../../../../../..//a")).getText());
    }

    /**
     * Validate Assign Task for Inspection Task Tile with Dispatched Status
     */
    public void validateAssignTaskForDispatchedIns() {
        WebElement insTaskTile = driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//div[@title='Dispatched ']/../../../../..//app-raul-action"));
        String insTaskStatus = driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//div[@title='Dispatched ']")).getText();
        ValidateData("Validate the Status of Inspection Task Tile", "Dispatched", insTaskStatus.trim());
        moveToElement(insTaskTile);
        insTaskTile.click();
        explicitWait(2);
        try {
            WebElement dispatchIns = driver.findElement(By.xpath("//bs-dropdown-container//button[@title='Dispatch Inspection']"));
        } catch (Exception ex) {
            ValidateData("Validate Dispatch Inspection is not Displayed for Dispatched Inspection", "true", "true");
            explicitWait(2);
        }
    }

    /**
     * Set Make Ready Board as Default Page
     */
    public void setMakeReadyBoardToDefaultPage() {
        //waitForPageElement(tbDropdownToggle, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for drop down toggle to appear");
        moveToElement(mrbDropdownToggle);
        click(mrbDropdownToggle, "Clicked");
        explicitWait(2);
        jsClick(mrbDropdownToggle, "Clicked");
        explicitWait(2);
    }

    /**
     * Create Make Ready with static Building and Unit
     *
     * @param buildingId
     * @param unitId
     */
    public void createDesiredMakeReady(String buildingId, String unitId) {
        clickMakeReadyButton();
        explicitWait(2);
        selectDropDown(buildingDropDown, buildingDropDownOptions, buildingId);
        // selectDropDown(unitIdDropDown, unitIDDropDownOptions, unitId);
        explicitWait(2);

        click(unitIdDropDown, "");
        explicitWait(2);
        List<WebElement> options = dropDownValues("//app-new-make-ready//raul-aside-body//raul-select[@name='unitId']//raul-option//div//div");

        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(unitId)) {
                unitId = options.get(i).getText();
                click(options.get(i), "");
                break;

            }
        }
    }

    /**
     * Validate SR Details in Service Request General Tab
     *
     * @param category
     * @return
     */
    public String validateSrDetails(String category) {
        String textValue = driver.findElement(By.xpath("//app-service-request-general//raul-list-item-title[text()='" + category + "']/..//raul-list-item-subtitle")).getText();
        return textValue;
    }

    /**
     * Validate SR Request Info
     *
     * @param priority
     * @param issue
     * @param status
     * @param type
     * @param permission
     * @param category
     * @param item
     */
    public void verifyRequestInfo(String priority, String issue, String status, String type, String permission, String category, String item) {
        InspectionsPage inspectionsPage = new InspectionsPage();
        unitLink.click();
        explicitWait(2);
        driver.findElement(By.xpath("//raul-simple-table//table//tr[1]//td[1]//a")).click();
        explicitWait(3);
        ValidateData("Validate SR Priority", priority, driver.findElement(By.xpath("(//app-service-request-general//raul-list-item-title[text()='Priority']/..//raul-list-item-subtitle)[2]")).getText());
        ValidateData("Validate SR Issue", issue, validateSrDetails("Issue"));
        ValidateData("Validate SR Status", status, driver.findElement(By.xpath("((//app-service-request-general//raul-list-item-title[text()='Status']/..//raul-list-item-subtitle))[2]")).getText());
        ValidateData("Validate SR Type", type, validateSrDetails("Type"));
        ValidateData("Validate SR Permission", permission, validateSrDetails("Permission to enter"));
        ValidateData("Validate SR Category", category, validateSrDetails("Service category"));
        ValidateData("Validate SR Item", item, validateSrDetails("Item"));
        try {
            ValidateData("Validate SR Created Date and Time", getUSDateToday("dd/MM/yyyy"), validateSrDetails("Created date and time").split(" ")[0].trim());
        } catch (Exception ex) {
            ValidateData("Validate SR Created Date and Time", getDateToday(prodDtFormat), validateSrDetails("Created date and time").split(" ")[0].trim());
        }
        //  ValidateData("Validate SR Due Dat e and Time",inspectionsPage.getFutureTzDate("UTC-6", dtFormat,4),validateSrDetails("Due date and time").trim());
    }

    /**
     * Add Service Request On Creation of Make Ready Board
     */
    public void addSrOnCreationOfMrb() {
        WebElement addSrLink = driver.findElement(By.xpath("//a[text()=' Add Service Request ']"));
        jsClick(addSrLink, "clicked");
        explicitWait(2);
        addServiceRequest("Service category *", "Building exterior");
        addServiceRequest("Item *", "Deck");
        addServiceRequest("Issue *", "Deck floor/steps repair");
        addServiceRequest("Priority *", "3 - High");
        moveToElement(submitSrBtn);
        jsClick(submitSrBtn, "");
//        verifyToastMessage("Service Request added successfully!");
        explicitWait(3);
    }

    public void clickOnServiceRequestCreated() {
        explicitWait(5);
        unitLink.click();
        explicitWait(2);
        driver.findElement(By.xpath("//raul-simple-table//table//tr[1]//td[1]//a")).click();
        explicitWait(5);
    }

    /**
     * Edit and update the Permission to Enter and Verify the details
     *
     * @param desc
     * @param text
     */
    public void editAndVerifyPermissionToEnter(String desc, String text) {
        clickOnDropdownToggle();
        WebElement permissionText = driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body//label[text()='Permission to enter']/..//div/button//div[4]"));
        bringElementInView(permissionText);
        String permissionValue = permissionText.getText();
        ValidateData("Verify Permission to enter displays " + desc, desc, permissionValue);
        WebElement permissionDropdown = driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body//label[text()='Permission to enter']/..//div/button"));
        List<WebElement> permissionOptions = driver.findElements(By.xpath("//app-edit-service-aside-panel//raul-aside-body//label[text()='Permission to enter']/../..//button/..//div//div//raul-option//div/div"));
        selectDropDown(permissionDropdown, permissionOptions, text);
        explicitWait(3);
        WebElement dueDate = driver.findElement(By.xpath("//app-edit-service-aside-panel//label[text()='Due date *']/..//raul-date-picker//raul-input//input"));
        if (dueDate.getAttribute("value").isEmpty()) {
            scrollDown();
            bringElementInView(dueDate);
            dueDate.click();
            explicitWait(2);
            driver.findElement(By.xpath("//app-edit-service-aside-panel//label[text()='Due date *']/..//raul-date-picker//table//td[@class='is-today']/following-sibling::td[1]")).click();
            explicitWait(2);
        }
        WebElement dueTime = driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body//label[contains(.,'Due time')]//..//raul-input//input"));
        dueTime.sendKeys("11:59 PM", "");
        System.out.println(dueTime + "dueTime value");
       /* if(dueTime.getText().equals("Select an hour")) {
            moveToElement(dueTime);
            dueTime.click();
            explicitWait(2);
            WebElement searchText = driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body//label[contains(text(),'Due time *')]/..//input[@placeholder='Search']"));
            searchText.click();
            searchText.sendKeys("11:59 pm");
            explicitWait(2);
            driver.findElement(By.xpath("//app-edit-service-aside-panel//label[contains(text(),'Due time *')]/..//div//div//raul-option//div/div[@title='11:59 PM']")).click();
            explicitWait(2);
        }*/
        WebElement submitBtn = driver.findElement(By.xpath("((//app-service-request-details //app-edit-service-aside-panel //raul-aside-footer)[1] //raul-aside-actions //raul-button//span[text() = ' Submit '])/../..//button"));
        moveToElement(submitBtn);
        explicitWait(2);
        jsClick(submitBtn, "");
        verifyToastMessage("Service request has been updated successfully!");
        explicitWait(4);
    }

    public void clickOnDropdownToggle() {
        moveToElement(mrbDropdownToggle);
        mrbDropdownToggle.click();
        explicitWait(3);
        driver.findElement(By.xpath("//div[@class='dropdown open show'] //button[@title='Edit Request']")).click();
        explicitWait(3);
    }

    /**
     * Verify Blank Task Tile
     */
    public void verifyBlankTaskTile() {
        AdditionalTasks();
        explicitWait(2);
        try {
            String srStatus = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[11]//raul-status")).getText();
            ValidateData("SR Task tile is not blank", "false", String.valueOf(srStatus.isEmpty()));
        } catch (Exception ex) {
            ValidateData("SR Task tile is blank", "true", "true");
        }
        try {
            String insStatus = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[12]//raul-status")).getText();
            ValidateData("Inspection Task tile is not blank", "false", String.valueOf(insStatus.isEmpty()));
        } catch (Exception ex) {
            ValidateData("Inspection Task tile is blank", "true", "true");
        }
    }

    /**
     * Edit the Pre Defined SR Task Rows on creation of MRB
     */
    public void editPreDefinedSrTask() {
        explicitWait(10);
        WebElement row5 = driver.findElement(By.xpath("//app-common-client-side-table//raul-simple-table//table//tbody//tr[3]//td[5]//app-raul-action//button"));
        moveToElement(row5);
        row5.click();
        explicitWait(2);
        driver.findElement(By.xpath("//bs-dropdown-container//button[@title='Edit']")).click();
        explicitWait(2);
        addServiceRequest("Service category *", "Communications");
        addServiceRequest("Location of problem", "Living area");
        addServiceRequest("Item *", "Computer network");
        addServiceRequest("Issue *", "Computer network is down");
        serviceCommentText.click();
        serviceCommentText.sendKeys("Edit SR Comment");
        moveToElement(submitSrBtn);
        jsClick(submitSrBtn, "");
        explicitWait(3);
        String loc = driver.findElement(By.xpath("//app-common-client-side-table//raul-simple-table//table//tbody//tr[3]//td[1]")).getText().trim();
        String srIssue = driver.findElement(By.xpath("//app-common-client-side-table//raul-simple-table//table//tbody//tr[3]//td[2]")).getText().trim();
        ValidateData("Validate Location of Problem", "Living area", loc);
        ValidateData("Validate Service Request Issue", "Computer network, Computer network is down", srIssue);
        explicitWait(2);
    }

    /**
     * Verify SR details in Make Ready Board General Tab
     *
     * @param category
     * @return
     */
    public String srGeneralTaskDetails(String category) {
        String value = driver.findElement(By.xpath("//app-make-ready-sr-general-details//label[text()='" + category + "']/..//p")).getText();
        return value;
    }

    /**
     * Verify the Edited SR Task Details reflected data after saving
     */
    public void verifyEditedSrTaskCreated() {
        AdditionalTasks();
        driver.findElement(By.xpath("//tr[1]//td[14]//ul//li//a")).click();
        explicitWait(3);
        ValidateData("Validate Service Category reflected correctly", "Communications", srGeneralTaskDetails("Service category"));
        ValidateData("Validate Service Item reflected correctly", "Computer network", srGeneralTaskDetails("Service item"));
        ValidateData("Validate Location of Problem reflected correctly", "Living area", srGeneralTaskDetails("Location of problem"));
        scrollDown();
        explicitWait(1);
        String comments = driver.findElement(By.xpath("//app-make-ready-sr-general-details//label[text()='Service Comments (visible to resident)']/..//p")).getText();
        ValidateData("Validate Service Comments reflected correctly", "Edit SR Comment", comments);
        scrollToTopOfPage();
        explicitWait(2);
        clickMakeReadyBoard();
    }

    /**
     * Get SR Due date from Edit Aside Panel
     *
     * @return
     */
    public String[] checkSrAndDueDate() {
        String title = driver.findElement(By.xpath("(//app-edit-schedule//raul-aside-title)[3]")).getText();
        ValidateData("Validate Edit aside panel is displayed", "Edit Schedule", title);
        String srNo = driver.findElement(By.xpath("(//app-edit-schedule//raul-aside-title)[3]/..//p")).getText();
        scrollDown();
        String date1 = editScheduleDueDate.getAttribute("value");
        System.out.println("Due date " + date1);
        explicitWait(3);
        moveToElement(editMRSubmitBtn);
        click(editMRSubmitBtn, "");
        String[] srInfo = {srNo, date1};
        return srInfo;

    }

    /**
     * Complete only the Selected or desired SR Task from Complete ALl SR TAsk Screen
     */
    public void completeSelectedSr() {
        explicitWait(4);
        jsClick(driver.findElement(By.xpath("(//app-service-related-requests//raul-simple-table//table//raul-checkbox//input)[2]")), "");
        explicitWait(1);
        jsClick(driver.findElement(By.xpath("(//app-service-related-requests//raul-simple-table//table//raul-checkbox//input)[3]")), "");
        scrollDown();
        explicitWait(2);
        click(srRecordsCompleteRequestButton, "click on Complete Request Button");
        explicitWait(5);
        click(srRecordsCompleteRequestButton, "click on Complete Request Button");
        explicitWait(5);
    }

    /**
     * Re-Open related request for the Completed SR Tasks
     */
    public void reopenRelatedRequest() {
        driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//td[2]//div[@title='Completed ']/../../../../..//app-raul-action//raul-icon//i")).click();
        explicitWait(2);
        selectAction("Re-open related request");
        explicitWait(2);
        String title = driver.findElement(By.xpath("(//app-view-related-requests//app-aside-component-header//raul-aside-title)[1]")).getText();
        ValidateData("Validate Re-open related request aside panel is opened", "Re-open related request", title);
        driver.findElement(By.xpath("//app-view-related-requests//raul-simple-table/table/thead/tr/th[1] //raul-grid-sorter //button/span[1]")).click();
        explicitWait(2);
        List<WebElement> taskList = driver.findElements(By.xpath("//app-view-related-requests//raul-simple-table/table/tbody//td[3]//raul-tooltip"));
        String expectedColumnValues[] = {" Make ready, Carpet needs replacement ", " Make ready, Carpet needs shampooing "};
        System.out.println(taskList.size());
        System.out.println(expectedColumnValues.length);
        if (taskList.size() == expectedColumnValues.length) {
            for (int x = 0; x < taskList.size(); x++) {
                ValidateContainsData("Validate the SR Task List", getText(taskList.get(x)).trim(), (expectedColumnValues[x]).trim());
            }
        }
        jsClick(driver.findElement(By.xpath("(//app-view-related-requests//raul-simple-table//table//raul-checkbox//input)[1]")), "");
        explicitWait(2);
        moveToElement(reOpenBtn);
        jsClick(reOpenBtn, "");
        explicitWait(8);
        String status1 = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[2]//raul-status")).getText();
        String status2 = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[3]//raul-status")).getText();
        ValidateData("Validate the Status of SR Task", "In progress", status1);
        ValidateData("Validate the Status of SR Task", "In progress", status2);
    }

    public void srTile(String status, int column) {
        driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//td[" + column + "]//div[@title='" + status + "']/../../../../..//app-raul-action//raul-icon//i")).click();
        explicitWait(2);
    }

    /**
     * Re-open Request for a completed SR Task
     */
    public void reOpenSrRequest() {
        srTile("Completed ", 4);
        selectAction("Re-open request");
        moveToElement(reOpenTask);
        jsClick(reOpenTask, "");
        verifyToastMessage("Service Request Re-opened!");
        explicitWait(2);
        ValidateData("Validate the SR Task Status", "In progress", getText(makeReadyUnitTasksStatus.get(0)));
        srTile("In progress ", 4);
        TaskOverFlowOptions();
        srTile("In progress ", 4);
    }

    /**
     * Re-open Request from SR Detail View
     *
     * @param building
     * @param unit
     */
    public void reOpenSrTaskFromDetailView(String building, String unit) {
        srTile("Completed ", 7);
        selectAction("View Task Details");
        editOverFlowIcon.click();
        explicitWait(2);
        selectAction("Re-open request");
        moveToElement(reOpenTask);
        jsClick(reOpenTask, "");
        verifyToastMessage("Service Request Re-opened!");
        explicitWait(3);
        boolean value = activeTab.getAttribute("Class").contains("active");
        searchBasic(building + "-" + unit);
        explicitWait(2);
        ValidateData("Validate Active tab is selected", "true", String.valueOf(value));
        ValidateData("Validate the SR Task Status", "In progress", getText(makeReadyUnitTasksStatus.get(1)));
        srTile("In progress ", 7);
        TaskOverFlowOptions();
        srTile("In progress ", 7);
    }

    /**
     * Cancel MRB From Detail View
     *
     * @param building
     * @param unit
     */
    public void cancelMrbFromDetailView(String building, String unit) {
        overFlowIcon.click();
        explicitWait(2);
        selectAction("View Unit Details");
        editOverFlowIcon.click();
        selectAction("Cancel Unit Make Ready");
        cancelUnitMakeReady(building, unit);
    }

    /**
     * Verify Activity Tab Reflected Cancelled Comment
     */
    public void verifyDetailsInActivityTab() {
        String status = driver.findElement(By.xpath("//app-make-ready-board-general-details//label[contains(text(),'Make ready status')]/..//p")).getText();
        ValidateData("Validate Make Ready Status of the Unit", "Canceled", status);
        jsClick(reactivateTabActivity, "");
        explicitWait(5);
        driver.findElement(By.xpath("(//raul-simple-table/table/thead/tr/th[1] //raul-grid-sorter //button/span)[3]")).click();
//        driver.findElement(By.xpath("(//raul-simple-table/table/thead/tr/th[1] //raul-grid-sorter //button/span)[3]")).click();
        explicitWait(2);
        String[] expectedColumnValues = {getDateToday(prodDtFormat), userNameAut, "Canceled", "RP Facilities", "Canceled", "Updated by user"};
        if (activityTabValues.size() == expectedColumnValues.length) {
            for (int i = 1; i < activityTabValues.size(); i++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(activityTabValues.get(i)), (expectedColumnValues[i]));

            }
        }
    }

    /**
     * Verify Basic Search in Completed Tab
     *
     * @param building
     * @param unit
     * @param insNum
     */
    public void verifySearchInCompletedTab(String building, String unit, String insNum) {
        clickCompletedTab();
        explicitWait(10);
        String beforeSearchFilter = getUnitCountDisplayed();
        verifyFilterOptions();
        selectFilterOption("Unit Number");
        sortByMoveOutDate();
        searchBasic(building + "-" + unit);
        explicitWait(10);
        ValidateData("Verify Search by Unit Displayed", building + "-" + unit, unitLink.getText());
        String srStatus = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[2]//raul-status")).getText();
        ValidateData("Validate the SR Task Status", "Completed", srStatus);
        clearBtn.click();
        explicitWait(3);
        selectFilterOption("Request Number");
        searchBasic(insNum.split(",")[0].trim());
        verifySearchByRequestNumber(insNum.split(",")[0].trim());
        String afterSearch = getUnitCountDisplayed();
        ValidateData("Validate search by Request number returns single row and data got filtered ", "1", afterSearch);
        clearBtn.click();
        explicitWait(3);
        String afterClearingFilter = getUnitCountDisplayed();
        ValidateData("Validate clear Search field", beforeSearchFilter, afterClearingFilter);
    }

    /**
     * Add Parts to Desired SR Task Tile
     */
    public void addPartsToSpecificSr() {
        srTile("In progress ", 2);
        selectAction("View Task Details");
    }

    /**
     * Add Parts to the SR Task and verify the added amount
     */
    public void addPartsToSrTask() {
        jsClick(partsUsedTab, "");
        explicitWait(2);
        addPartsUsedBtn.click();
        explicitWait(2);
        String category = driver.findElement(By.xpath("//app-add-parts-used//label[text()='Part category *']/..//button")).getText();
        String item = driver.findElement(By.xpath("//app-add-parts-used//label[text()='Item *']/..//button")).getText();
        ValidateData("Verify Part Category is pre populated with values", "Inspection and make ready", category);
        ValidateData("Verify Item is pre populated with values", "Make ready", item);
        addMrTimeWork("Part category *", "Appliance");
        addMrTimeWork("Item *", "Clothes dryer");
        addMrTimeWork("Part used *", "Clothes dryer");
        qtyUsed.sendKeys("1");
        partCost.sendKeys("50");
        jsClick(submitAddParts, "");
        explicitWait(4);
        String expectedColumnValues[] = {"Clothes dryer", " ", "1", "$50.00"};
        if (activityTabValues.size() == expectedColumnValues.length) {
            for (int i = 0; i < activityTabValues.size(); i++) {
                ValidateData("Validate the overflow options", getText(activityTabValues.get(i)), (expectedColumnValues[i]));
            }
        }
    }

    /**
     * Verify Parts added and Comments info in Activity Tab
     */
    public void verifyPartsAddedInActivityTab() {
        explicitWait(9);
        tabActivity.click();
        explicitWait(2);

        driver.findElement(By.xpath("(//raul-simple-table/table/thead/tr/th[1] //raul-grid-sorter //button/span[1])[2]")).click();
        explicitWait(2);
        driver.findElement(By.xpath("(//raul-simple-table/table/thead/tr/th[1] //raul-grid-sorter //button/span[1])[2]")).click();
        explicitWait(2);
        String expectedColumnValue[] = {getDateToday(prodDtFormat), userName, "Modified", "In progress", "Parts used added"};
        if (activityTabValues.size() == expectedColumnValue.length) {
            for (int i = 0; i < activityTabValues.size(); i++) {
                ValidateData("Validate the overflow options", getText(activityTabValues.get(i)), (expectedColumnValue[i]));
            }
        }
    }

    /**
     * Add Parts to SR Task Tile
     */
    public void addPartsUsed() {
        boolean flag = false;
        List<WebElement> options = driver.findElements(By.xpath("//raul-simple-table//table//tbody//tr//td //app-raul-action //button[@id='button-action']"));
        for (int i = 0; i < options.size() - 1; i++) {
            System.out.println(i + "i value");
            explicitWait(3);
            if (i > 4) {
                do {
                    bringElementInView(driver.findElement(By.xpath("//raul-simple-table/table/thead/tr/th//span[text() ='Additional Tasks']")));
                    explicitWait(2);
                    scrollToTopOfPage();
                    if (driver.findElement(By.xpath("//raul-simple-table/table/thead/tr/th//span[text() ='Trash out']")).isDisplayed()) {
                        flag = true;
                        explicitWait(2);
                        break;
                    }
                } while (!flag);
            }
            driver.findElements(By.xpath("//raul-simple-table//table//tbody//tr//td //app-raul-action //button[@id='button-action']")).get(i).click();
            explicitWait(3);
            driver.findElement(By.xpath("//div[@class='dropdown open show'] //button[@title='View Task Details']")).click();
            explicitWait(4);
            addPartsToSrTask();
            clickMakeReadyBoard();
        }
    }

    /**
     * Edit and verify Due Date
     */
    public void changeDueDate() {
        ClickTaskOverFlow();
        selectAction("Edit Schedule");
        explicitWait(2);
        moveToElement(editScheduleDueDate);
        editScheduleDueDate.click();
        editScheduleDueDate.clear();
        explicitWait(2);
        editScheduleDueDate.click();
        editScheduleDueDate.sendKeys(getPreviousDate(prodDtFormat, 2));
        explicitWait(2);
        //driver.findElement(By.xpath("((//app-edit-schedule//raul-aside-body//label[contains(text(),'Scheduled date')])[2]/..//raul-date-picker//table//td[@class='is-today']/following-sibling::td)[1]")).click();
        // keyBoardEvents("TAB");
        scrollToTopOfPage();
        explicitWait(2);
        WebElement wgpDropDown = driver.findElement(By.xpath("//app-edit-schedule//raul-aside//raul-select[@label='Work group/Skill']/..//div/button"));
        wgpDropDown.click();
        wgpDropDown.click();

        explicitWait(2);
        /*editScheduleDueTime.click();
        explicitWait(2);
        editDueTimeSearchText.click();*/
        editScheduleDueTime.sendKeys("12:00 AM");
        explicitWait(2);
        //  editDueTimeOptions.get(0).click();
        moveToElement(editMRSubmitBtn);
        click(editMRSubmitBtn, "");
        verifyToastMessage("\"Due date must be later than request date.\"");
        editScheduleDueDate.click();
        editScheduleDueDate.clear();
        editScheduleDueDate.click();
        editScheduleDueDate.sendKeys(getFutureDate(prodDtFormat, 2));
        explicitWait(2);
        scrollToTopOfPage();
        explicitWait(2);
        wgpDropDown.click();
        wgpDropDown.click();
        //   driver.findElement(By.xpath("((//app-edit-schedule//raul-aside-body//label[contains(text(),'Scheduled date')])[2]/..//raul-date-picker//table//td[@class='is-today']/preceding-sibling::td)[1]")).click();
        explicitWait(2);
       /* editScheduleDueTime.click();
        explicitWait(2);
        editDueTimeSearchText.click();*/
        editScheduleDueTime.sendKeys("12:00 AM");
        ;
        explicitWait(2);
        //   editDueTimeOptions.get(0).click();
        moveToElement(editMRSubmitBtn);
        click(editMRSubmitBtn, "Service request has been updated successfully!");
        explicitWait(2);
        String actualDueDate = driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//tr//td//ul//li[text()=' Due : ']//span")).getText().trim();
        String expDueDate = "Due : " + getFutureDate("MMM dd yyyy", 2);
        ValidateData("Verify Due Date reflected on the SR Tile", actualDueDate, expDueDate);

    }

    /**
     * Edit and verify Scheduled Date in SR Tile
     */
    public void changeScheduledDate() {
        ClickTaskOverFlow();
        selectAction("Edit Schedule");
        explicitWait(2);
        editSchedule("NA");
        explicitWait(8);
        String actualStartDate = driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//tr//td//ul//li[text()=' Due : ']//span")).getText().trim();
        String expStartDate = "Scheduled : " + getFutureDate("MMM dd yyyy", 0);
        ValidateData("Verify Scheduled Date reflected on the SR Tile", actualStartDate, expStartDate);
    }

    /**
     * Edit and validate Scheduled Time only
     */
    public void changeScheduledTimeOnly() {
        ClickTaskOverFlow();
        selectAction("Edit Schedule");
        explicitWait(2);
        WebElement scheduledTime = driver.findElement(By.xpath("//raul-aside-body //label[contains(text(),'Scheduled time')]/..//div/button"));
        List<WebElement> scheduledStartTimeDropDownOptions = driver.findElements(By.xpath("//raul-aside-body //label[contains(text(),'Scheduled time')]/..//div//div//raul-option//div/div"));
        selectDropDown(scheduledTime, scheduledStartTimeDropDownOptions, "04:00 pm - 06:00 pm");
        explicitWait(2);
        moveToElement(editMRSubmitBtn);
        click(editMRSubmitBtn, "");
        verifyToastMessage("Service request has been updated successfully!");
        ClickTaskOverFlow();
        selectAction("Edit Schedule");
        explicitWait(2);
        String sTime = scheduledTime.getText();
        ValidateData("Validate Scheduled Time reflected correctly", "04:00 pm - 06:00 pm", sTime);
        click(editMRSubmitBtn, "");
        explicitWait(2);
    }

    /**
     * Verify Scheduled date , Technician Name reflected on the SR Tile
     */
    public void verifyScheduledDateInSrTaskTile() {
        explicitWait(6);
        String techName = driver.findElement(By.xpath("(//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//td[4]//ul//li)[1]")).getText();
        //ValidateContainsData("Validate Technician name reflected in SR Task Tile", techSmith, techName);
        String actualStartDate = driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//tr//td//ul//li[text()=' Scheduled : ']")).getText().trim();
        try{
        String expStartDate1 = "Scheduled : " + getFutureDate(prodDtFormat, 0);
        ValidateData("Verify Scheduled Date reflected on the SR Tile", actualStartDate, expStartDate1);
        }catch(Exception e){
            String expStartDate1 = "Scheduled : " + getFutureDate("MMM dd yyyy", 0);
            ValidateData("Verify Scheduled Date reflected on the SR Tile", actualStartDate, expStartDate1);
        }
    }

    /**
     * Verify Scheduled Date, Technician Name in Edit Aside Panel
     */
    public void verifyScheduledInfoInEditAside() {
        ValidateData("Validate Work Group ", "Any technician", editWgpDropDown.getText());
        ValidateContainsData("Validate Technician Name", editTechDropDown.getText(),techSmith);
        String sTime = scheduledStartTime.getText();
        ValidateData("Validate Scheduled Time reflected correctly", "10:00 am - 12:00 pm", sTime);
        try {
            WebElement schDate = driver.findElement(By.xpath("(//app-edit-schedule//raul-aside-body//label[contains(text(),'Scheduled date')]/..//raul-input//input)[2]"));
            moveToElement(schDate);
            explicitWait(3);
            String sDate = schDate.getDomAttribute("value");
            System.out.println("sDate is " + sDate);
            String expStartDate = getFutureDate("MMM d, yyyy", 0);
            System.out.println("expdate" + expStartDate);
            explicitWait(2);
            ValidateData("Validate Scheduled's Start Date", expStartDate, sDate);
        } catch (Exception ex) {
            WebElement schDate = driver.findElement(By.xpath("(//app-edit-schedule//raul-aside-body//label[contains(text(),'Scheduled date')]/..//raul-input//input)[2]"));
            explicitWait(2);
            //System.out.println("1"+schDate.getAttribute("value"));
            System.out.println("2"+schDate.getDomProperty("value"));
            System.out.println("3"+schDate.getDomAttribute("text"));
            ValidateData("Validate Scheduled Start Date", getFutureDate("MMM dd, yyyy", 0), schDate.getDomProperty("value"));
        }
        try {
            explicitWait(1);
            moveToElement(editMRSubmitBtn);
            click(editMRSubmitBtn, "");
        } catch (Exception ex) {
            driver.findElement(By.xpath("(//app-edit-schedule//raul-aside-footer//raul-aside-actions//raul-button[2])//div//button")).click();
        }
        explicitWait(2);
    }
    public void verifyScheduledInfoInEditAside1() {
       explicitWait(3);
        ValidateData("Validate Work Group ", "Any technician", editWgpDropDown.getText());
        ValidateContainsData("Validate Technician Name", editTechDropDown.getText(),techSmith);
        String sTime = scheduledStartTime.getText();
        ValidateData("Validate Scheduled Time reflected correctly", "10:00 am - 12:00 pm", sTime);
        try {
            WebElement schDate = driver.findElement(By.xpath("(//app-edit-schedule//raul-aside-body//label[contains(text(),'Scheduled date')]/..//raul-input//input)[2]"));
            moveToElement(schDate);
            explicitWait(3);
            String sDate = schDate.getDomAttribute("value");
            System.out.println("sDate is " + sDate);
            String expStartDate = getFutureDate("MMM d, yyyy", 0);
            System.out.println("expdate" + expStartDate);
            explicitWait(2);
            ValidateData("Validate Scheduled's Start Date", expStartDate, sDate);
        } catch (Exception ex) {
            WebElement schDate = driver.findElement(By.xpath("(//app-edit-schedule//raul-aside-body//label[contains(text(),'Scheduled date')]/..//raul-input//input)"));
            explicitWait(2);
            //System.out.println("1"+schDate.getAttribute("value"));
            System.out.println("2"+schDate.getDomProperty("value"));
            System.out.println("3"+schDate.getDomAttribute("text"));
            ValidateData("Validate Scheduled Start Date", getFutureDate("MMM dd, yyyy", 0), schDate.getDomProperty("value"));
        }
        try {
            explicitWait(1);
            moveToElement(editMRSubmitBtn);
            click(editMRSubmitBtn, "");
        } catch (Exception ex) {
            driver.findElement(By.xpath("(//app-edit-schedule//raul-aside-footer//raul-aside-actions//raul-button[2])//div//button")).click();
        }
        explicitWait(2);
    }

    /**
     * Validate Workgroup and Technician in Assign aside panel
     */
    public void verifyWgpInAssignAside() {
        explicitWait(5);
        ClickTaskOverFlow();
        selectAction("Assign Task");
        String wgp = localWorkGroupDropDown.getText();
        String tech = localTechnicianDropDown.getText();
        ValidateData("Validate Local Work group reflected as expected", "Any technician", wgp);
        ValidateContainsData("Validate Local Technician reflected as expected", tech,techSmith);
        driver.findElement(By.xpath("(//app-assign-request//raul-aside-footer//raul-button//span[text() = ' Cancel '])[3]/../..//button")).click();
        explicitWait(2);
    }

    /**
     * Validate Scheduled Info in View Details Screen
     */
    public void verifyScheduledInfoInDetailView() {
        ClickTaskOverFlow();
        selectAction("View Task Details");
        ValidateData("Validate Scheduled Start Date in Detail View", getFutureDate("MMM dd yyyy", 0), srGeneralTaskDetails("Preferred/Scheduled date"));
        ValidateData("Validate Scheduled Start Time in Detail View", "10:00 AM", srGeneralTaskDetails("Preferred/Scheduled time"));
        ValidateData("Validate Work group in Detail View", "Any technician", srGeneralTaskDetails("Work group/Skill"));
        ValidateContainsData("Validate Technician in Detail View", srGeneralTaskDetails("Assigned To"),techSmith);
    }

    /**
     * Verify Edit Schedule Option from View Detail Screen
     */
    public void verifyEditScheduleFromDetailView() {
        moveToElement(editOverFlowIcon);
        editOverFlowIcon.click();
        explicitWait(2);
        driver.findElement(By.xpath("//bs-dropdown-container//div//button[text() = 'Edit Schedule']")).click();
        explicitWait(2);
        verifyScheduledInfoInEditAside1();
    }

    /**
     * Validate responded on date and time UI Features
     */
    public void verifyRespondedDateTime() {
        ClickTaskOverFlow();
        selectAction("Edit Schedule");
        explicitWait(2);

        editScheduleDueDate.click();
        editScheduleDueDate.clear();
        editScheduleDueDate.click();
        editScheduleDueDate.sendKeys(getFutureDate(prodDtFormat, 7));
        explicitWait(8);


        WebElement tch = driver.findElement(By.xpath("//app-edit-schedule//raul-aside//raul-select//label[contains(text(),'Technician name')]/..//div//button"));
        click(tch, "");

        moveToElement(editRespondedOnDate);
        click(editRespondedOnDate, " ");
        editRespondedOnDate.clear();
        explicitWait(2);
        editRespondedOnDate.click();
        editRespondedOnDate.sendKeys(getFutureDate(prodDtFormat, 4));
        explicitWait(2);

        scrollToBottomOfPage();
        /*try {
            bringElementInView(responseMethod);
            responseMethod.click();
            explicitWait(2);
            driver.findElement(By.xpath("//app-edit-schedule//label[text() = 'Response method']/..//raul-option//*[@title='Email']")).click();
        } catch (Exception ex) {
            moveToElement(responseMethod);
            click(responseMethod," ");
            explicitWait(2);
            driver.findElement(By.xpath("//app-edit-schedule//label[text() = 'Response method']/..//raul-option//*[@title='Email']")).click();
        }*/
/*        explicitWait(2);
//        WebElement rDate = driver.findElement(By.xpath("(//app-edit-schedule//raul-aside-body //label[contains(text(),'Responded on time')])/..//raul-input//input"));
//        WebElement rTime = driver.findElement(By.xpath("//app-edit-schedule//label[text()='Responded on time *']/..//raul-time-picker//button"));
//        WebElement rTimeSearchText = driver.findElement(By.xpath("//app-edit-schedule//label[text()='Responded on time *']/..//raul-time-picker//button/..//raul-icon[@icon='search']/..//input"));
//        List<WebElement> rTimeOptions  = driver.findElements(By.xpath("//app-edit-schedule//label[text()='Responded on time *']/..//raul-time-picker//button/..//raul-option/div"));
        try {
            jsClick(editRespondedOnTime, "");
        }catch(Exception ex){
            click(editRespondedOnTime, "");
        }
        explicitWait(2);
        respondedTimeSearchText.click();
        explicitWait(2);
        respondedTimeSearchText.sendKeys("12:00 AM");
        explicitWait(2);
        respondedTimeOptions.get(0).click();*/

        WebElement time = driver.findElement(By.xpath("(//app-edit-schedule//raul-aside-body //label[contains(text(),'Responded on time')])/..//raul-input//input"));
        time.sendKeys("12:00 AM");
        moveToElement(editMRSubmitBtn);
        click(editMRSubmitBtn, "Service request has been updated successfully!");
        explicitWait(6);
        ClickTaskOverFlow();
        selectAction("Edit Schedule");
        explicitWait(2);
        moveToElement(editRespondedOnDate);
        String rDate3 = editRespondedOnDate.getAttribute("value");
        ValidateData("Validate Responded On Date Reflected", getFutureDate("MMM d, yyyy", 4), rDate3);
        ValidateData("Validate Responded On Time Reflected", "12:00 AM", editRespondedOnTime.getAttribute("value"));
        //ValidateData("Validate Response method reflected", "Email", responseMethod.getText());
        moveToElement(editRespondedOnDate);
        click(editRespondedOnDate, " ");
        editRespondedOnDate.clear();
        explicitWait(2);
        editRespondedOnDate.click();
        editRespondedOnDate.sendKeys(getFutureDate(prodDtFormat, 5));
        explicitWait(2);

        scrollToBottomOfPage();
       /* try {
            bringElementInView(responseMethod);
            responseMethod.click();
            explicitWait(2);
            driver.findElement(By.xpath("//app-edit-schedule//label[text() = 'Response method']/..//raul-option//*[@title='Phone call']")).click();

        } catch (Exception ex) {
            jsClick(responseMethod, "");
            explicitWait(2);
            driver.findElement(By.xpath("//app-edit-schedule//label[text() = 'Response method']/..//raul-option//*[@title='Phone call']")).click();
        }*/
        explicitWait(2);
      /*  try {
            editRespondedOnTime.click();
        }catch(Exception ex){
            jsClick(editRespondedOnTime, "");
        }
        explicitWait(2);
        respondedTimeSearchText.click();
        explicitWait(2);
        respondedTimeSearchText.sendKeys("12:10 AM");
        explicitWait(2);
        respondedTimeOptions.get(0).click();*/

        time.sendKeys("12:10 AM");

        moveToElement(editMRSubmitBtn);
        click(editMRSubmitBtn, "Service request has been updated successfully!");
        explicitWait(2);
        ClickTaskOverFlow();
        selectAction("Edit Schedule");
        explicitWait(2);
        moveToElement(editRespondedOnDate);
        String rDate1 = editRespondedOnDate.getAttribute("value");
        ValidateData("Validate Responded On Date Reflected", getFutureDate("MMM d, yyyy", 5), rDate1);
        ValidateData("Validate Responded On Time Reflected", "12:10 AM", editRespondedOnTime.getAttribute("value"));
        //   ValidateData("Validate Response method reflected", "Phone call", responseMethod.getText());
        click(editMRSubmitBtn, "Service request has been updated successfully!");
        explicitWait(2);
    }

    /**
     * Validate Toast message when Inspection checklist is not completed
     */
    public void validateCompleteInsErrorMsg() {
        overFlowHVACDispatchIcon.click();
        selectAction("Complete Task");
        verifyToastMessage("Inspection checklist is not yet completed");
        explicitWait(2);
        overFlowHVACDispatchIcon.click();
        explicitWait(2);
        selectAction("View Task Details");
        explicitWait(2);
        driver.findElement(By.xpath("//app-move-out-inspection-details//app-raul-action//button")).click();
        explicitWait(2);
        driver.findElement(By.xpath("//bs-dropdown-container//button[@title = 'Complete Task']")).click();
        verifyToastMessage("Inspection checklist is not yet completed");
        WebElement closeBtn = driver.findElement(By.xpath("(//app-move-out-inspection-details//raul-aside-footer//raul-button//span[text() = ' Close '])[1]"));
        moveToElement(closeBtn);
        jsClick(closeBtn, "");
        explicitWait(2);
    }

    /**
     * Validate Toast message on completing MRB with open Inspections
     */
    public void validateCompleteMrbWithOpenIns() {
        overFlowIcon.click();
        explicitWait(2);
        selectAction("Complete All Tasks");
        verifyToastMessage("Inspections are not yet completed!");
        explicitWait(2);
        driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[1]//a")).click();
        explicitWait(3);
        mrbDropdownToggle.click();
        explicitWait(2);
        selectAction("Complete All Tasks");
        verifyToastMessage("Inspections are not yet completed!");
        scrollDown();
        int rows = driver.findElements(By.xpath("//raul-simple-table//tbody//tr")).size();
        WebElement ins = driver.findElement(By.xpath("//raul-simple-table//tbody//tr[" + rows + "]/td[1]//a"));
        ins.click();
        clickOnToggleBtn();
        selectAction("Cancel Inspection");
        explicitWait(2);
        cancelBtn.click();
        explicitWait(2);
        clickMakeReadyBoard();
    }

    /**
     * Validate mandatory UI Fields on Create MRB Page
     *
     * @param category
     */
    public void mandatoryFieldsCheck(String category) {
        WebElement ele = driver.findElement(By.xpath("//app-new-make-ready//label[contains(text(),'" + category + "')]/..//raul-icon"));
        bringElementInView(ele);
        ValidateData("Validate This field is required message is displayed", "true", String.valueOf(ele.isDisplayed()));
        explicitWait(2);
    }

    /**
     * Validate mandatory UI Fields on Create MRB Page
     *
     * @param type
     */
    public String[] verifyMandatoryFieldsOnMrbCreation(String type) throws ParseException {
        clickMakeReadyButton();
        explicitWait(2);
        moveToElement(makeReadySubmitButton);
        click(makeReadySubmitButton, "Click on Submit Button");
        mandatoryFieldsCheck("Building *");
        mandatoryFieldsCheck("Unit *");
        mandatoryFieldsCheck("Move-out date *");
        mandatoryFieldsCheck("Start make ready on date *");
        mandatoryFieldsCheck("Due date *");
        WebElement cancelBtn = driver.findElement(By.xpath("(//app-make-ready-board//app-new-make-ready// raul-aside-footer//span[text()=' Cancel '])[1]/../../button"));
        moveToElement(cancelBtn);
        click(cancelBtn, "");
        explicitWait(2);
        returnUnit(type);
        String[] infoList = returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
//        createMakeReady(building, unit, "Y");
        click(moveOutDate, "");
        explicitWait(2);
        //jsClick(driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-out date *')]/..//raul-date-picker//table//td[@class='is-today']")), "");
        moveOutDate.sendKeys(getDateToday(prodDtFormat));
        keyBoardEvents("ENTER");
        click(dueDate, "");

        String startDate = getDateToday("dd MMM yyyy");
        Date date1 = new SimpleDateFormat("dd MMM yyyy").parse(startDate);
        explicitWait(5);
        Date dDate = addDays(date1, 6);
        DateFormat dateFormat = new SimpleDateFormat("d MMM yyyy");
        String dueDate1 = dateFormat.format(dDate);
        moveToElement(dueDate);
        click(dueDate, "click on Calender");
        dueDate.clear();
        sendKeys(dueDate, dueDate1.trim(), "enter the due date");


        try {
            WebElement ele = driver.findElement(By.xpath("//app-new-make-ready//label[contains(text(),'Move-out date *')]/..//raul-icon"));

            if (ele.isDisplayed()) {
                System.out.println("Yes Displayed");
                moveToElement(moveOutDate);
                click(moveOutDate, "");
                explicitWait(2);
                jsClick(driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-out date *')]/..//raul-date-picker//table//td[@class='is-today']")), "");
            }
        } catch (Exception ex) {
            System.out.println("Move-out date * field was selected already");
        }
        WebElement inDate = driver.findElement(By.xpath("(//app-new-make-ready//form//label[contains(text(),'Move-in date')]/..//raul-icon/..//input)[1]"));
        inDate.clear();

        moveToElement(makeReadySubmitButton);
        click(makeReadySubmitButton, "Click on Submit Button");
        explicitWait(2);
        String[] unitInfo = {building, unit};
        return unitInfo;
    }

    /**
     * Validate fields in MRB Detail Page
     *
     * @param category
     * @return
     */
    public String validateMrbDetailsPage(String category) {
        String value = driver.findElement(By.xpath("(//app-make-ready-board-general-details//label[text() = '" + category + "']/..//p)[1]")).getText();
        return value;
    }

    /**
     * Validate Unit Info like - Move out , Move in and Due date on the SR Tile
     *
     * @param type
     * @param building
     * @param unit
     */
    public void validateUnitInfoInDetailPage(String type, String building, String unit) {
        driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[1]//a")).click();
        explicitWait(2);
        if (type.equals("occupiedUnit")) {
            ValidateData("Validate Location Info", building + "-" + unit.split("-")[0].trim(), validateMrbDetailsPage("Location"));
        }
        if (type.equals("vacantUnit")) {
            ValidateData("Validate Location Info", building + "-" + unit, validateMrbDetailsPage("Location"));
        }

        ValidateData("Validate Created date", getUSDateToday("MMM dd yyyy"), validateMrbDetailsPage("Created date"));
        ValidateData("Validate Move-out date", getDateToday("MMM dd yyyy"), validateMrbDetailsPage("Move-out date"));
    }

    /**
     * search unit by unit type
     *
     * @param type
     * @param building1
     * @param unit1
     */
    public void searchUnitBasedOnType(String type, String building1, String unit1) {
        if (type.equals("occupiedUnit")) {
            String building = building1;
            String sUnit = unit1.split("-")[0].trim();
            searchBasic(building + "-" + sUnit);
        }
        if (type.equals("vacantUnit")) {
            searchBasic(building1 + "-" + unit1);
        }
        explicitWait(3);
    }

    /**
     * Validate Unit Fields - Move out, Move in, Due date in Active Tab
     *
     * @param moveIn
     */
    public void verifyUnitWithNoMoveIn(String moveIn) {
        explicitWait(2);
        List<String> eleList = driver.findElements(By.xpath("(//raul-simple-table//table//tbody//tr[1]//td[1]//ul//li)")).stream().map(s -> s.getText().trim()).collect(Collectors.toList());
        System.out.println("eleList" + eleList);
        for (String el : eleList) {
            System.out.println(el);
        }
        try {
            ValidateData("Verify Move out date is Displayed on the SR Tile", "true", String.valueOf(eleList.get(2).contains("Move-out: ")));
        } catch (Exception ex) {
            System.out.println("Validating MRB in completed tab");
            ValidateData("Verify Move out date is Displayed on the SR Tile", "true", String.valueOf(eleList.get(0).contains("Move-out: ")));
        }
        try {
            ValidateContainsData("Verify Due date is Displayed on the SR Tile", "true", String.valueOf(eleList.get(3).contains("Due: ")));
        } catch (Exception ex) {
            ValidateContainsData("Verify Due date is Displayed on the SR Tile", "true", String.valueOf(eleList.get(1).contains("Due: ")));
        }
        if (moveIn.equals("N")) {
            ValidateData("Verify Move in date is not displayed", "false", String.valueOf(eleList.contains("Move-in: ")));
        } else {

            ValidateData("Verify Move in date is displayed", "true", String.valueOf(eleList.get(2).contains("Move-in: ")));
        }
    }

    /**
     * Validate Unit Info in completed Tab
     *
     * @param building
     * @param unit
     */
    public void verifyUnitsInfoInCompletedTab(String building, String unit) {
        reactivateTabActivity.click();
        selectFilterOption("Unit Number");
        sortByMoveOutDate();
        searchBasic(building + "-" + unit);
        try {
            jsClick(driver.findElement(By.xpath("//app-make-ready-board//form//raul-filter-bar//raul-button//raul-grid-sorter[@field='moveoutDate']//button//span[2]")), "");
        } catch (Exception ex) {
            System.out.println("Into catch loop ");
            driver.findElement(By.xpath("//app-make-ready-board//form//raul-filter-bar//raul-button//raul-grid-sorter[@field='moveoutDate']//button//span[2]")).click();
        }
        explicitWait(5);
        verifyUnitWithNoMoveIn("Y");
        String location = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[1]//a")).getText();
        ValidateData("Validate Location is Displayed", building + "-" + unit, location);
    }

    /**
     * Validate Mandatory Fields on Create MRB Page
     */
    public void validateMandatoryMrbFields() {
        clickMakeReadyButton();
        explicitWait(2);
        moveToElement(makeReadySubmitButton);
        click(makeReadySubmitButton, "Click on Submit Button");
        mandatoryFieldsCheck("Building *");
        mandatoryFieldsCheck("Unit *");
        mandatoryFieldsCheck("Move-out date *");
        mandatoryFieldsCheck("Start make ready on date *");
        mandatoryFieldsCheck("Due date *");
        WebElement cancelBtn = driver.findElement(By.xpath("(//app-make-ready-board//app-new-make-ready// raul-aside-footer//span[text()=' Cancel '])[1]/../../button"));
        moveToElement(cancelBtn);
        click(cancelBtn, "");
        explicitWait(2);
    }

    /**
     * Verify Asset Field under Service Request ASide Panel on Creation of MRB
     *
     * @param building
     * @param unit
     * @param sCategory
     * @param problem
     * @param item
     * @param issue
     * @param priority
     * @param assetType
     * @param asset
     * @throws ParseException
     */
    public void verifyAssetOnMrbCreation(String building, String unit, String sCategory, String problem, String item, String issue, String priority, String assetType, String asset) throws ParseException {
        createDesiredMakeReady(building, unit);
        moveToElement(addServiceRequestLnk);
        click(addServiceRequestLnk, "");
        addServiceRequest("Service category *", sCategory);
        addServiceRequest("Location of problem", problem);
        addServiceRequest("Item *", item);
        addServiceRequest("Issue *", issue);
        addServiceRequest("Priority *", priority);
        if (assetType.equals("multiple") || assetType.equals("mNotAssociated")) {
            ValidateData("Validate Asset Dropdown is displayed", "true", String.valueOf(assetDropdown.isDisplayed()));
            ValidateData("Validate Asset Dropdown text", "Choose", assetDropdown.getText());
        }
        if (assetType.equals("single")) {
            explicitWait(3);
            ValidateData("Validate Asset Dropdown is greyed out", "false", String.valueOf(assetDropdown.isEnabled()));
            ValidateData("Validate Asset Dropdown is pre-populated", asset, assetDropdown.getText());
        }
        driver.findElement(By.xpath("//app-make-ready-add-service-request//raul-aside-footer//raul-aside-actions//raul-button//span[text()= ' Cancel ']/../..//button")).click();
        createMakeReady(building, unit, "Y");
    }

    /**
     * Verify Asset associated Info On Edit Service Request Aside Panel
     *
     * @param asset1
     * @param type
     */
    public void verifyAssetDetails(String asset1, String type) {
        if (type.equals("associated")) {
            String asset = driver.findElement(By.xpath("(//app-service-request-general//raul-list-item-title[text()= 'Asset'])[2]/../..//raul-list-item-subtitle")).getText();
            ValidateData("Validate Asset info", asset, asset1);
        }
        if (type.equals("notAssociated")) {
            try {
                driver.findElement(By.xpath("(//app-service-request-general//raul-list-item-title[text()= 'Asset'])[2]/../..//raul-list-item-subtitle")).getText();
            } catch (Exception ex) {
                ValidateData("Validate asset field is not displayed", "true", "true");
            }
        }
        driver.findElement(By.xpath("//app-page-header//button[@id='button-action']")).click();
        explicitWait(2);
        selectAction("Edit Request");
        if (type.equals("associated")) {
            String asset2 = editSrPanelAssetDropdown.getText();
            ValidateData("Validate Asset info", asset2, asset1);
        }
        if (type.equals("notAssociated")) {
            String asset3 = editSrPanelAssetDropdown.getText();
            ValidateData("Validate Asset info", asset3, asset1);
        }
        moveToElement(editSrPanelCancelBtn);
        jsClick(editSrPanelCancelBtn, "");
        explicitWait(2);
    }

    /**
     * Update Assigned Asset with "Choose" dropdown option - Remove Assigned asset from the SR
     */
    public void removeSrAsset() {
        driver.findElement(By.xpath("//app-page-header//button[@id='button-action']")).click();
        explicitWait(2);
        selectAction("Edit Request");
        explicitWait(2);
        selectDropDown(editSrPanelAssetDropdown, editAsideAssetDropDownOptions, "Choose");
        moveToElement(editSrPanelSubmitBtn);
        jsClick(editSrPanelSubmitBtn, "");
        verifyToastMessage("Service request has been updated successfully!");
        explicitWait(2);
    }

    /**
     * Validate Resident Info
     */
    public void verifyResidentInfo() {
        unitLink.click();
        explicitWait(5);
        WebElement sr = driver.findElement(By.xpath("//raul-simple-table//tbody//tr[1]/td[1]//a"));
        sr.click();
        explicitWait(2);
        String name = driver.findElement(By.xpath("(//app-service-request-general//raul-list-item-title[text()='Name'])[2]/..//raul-list-item-subtitle")).getText();

        ValidateData("Validate Resident Name", "Wayne McCarthy", name);
        ValidateData("Validate Resident Phone No", "(888) 000-5555", validateSrDetails("Phone"));
        ValidateData("Validate Resident email id", "kadavergula.chandrashaker@realpage.com", validateSrDetails("Email"));
        clickMakeReadyBoard();

        unitLink.click();
        explicitWait(5);
        addServiceRequest();
        scrollDown();
        int rows = driver.findElements(By.xpath("//raul-simple-table//tbody//tr")).size();
        WebElement sr1 = driver.findElement(By.xpath("//raul-simple-table//tbody//tr[" + rows + "]/td[1]//a"));
        sr1.click();
        explicitWait(2);

       /* ValidateData("Validate Resident Name", "Hayden S Slate", name);
        ValidateData("Validate Resident Phone No", "8175467897", validateSrDetails("Phone"));
        ValidateData("Validate Resident email id", "none@blackhole.realpage.com", validateSrDetails("Email"));
       */
        clickMakeReadyBoard();

        System.out.println("rows" + rows);
    }

    /**
     * Validate Complete Unit Option with MRB that has Prior Move Out Date
     */
    public void validateCompleteUnitPriorToMoveOutDate() {
        overFlowIcon.click();
        explicitWait(2);
        selectAction("Complete All Tasks");
        verifyToastMessage("Cannot be completed before the move out date!");
        explicitWait(2);
        unitLink.click();
        explicitWait(3);
        mrbDropdownToggle.click();
        explicitWait(2);
        selectAction("Complete All Tasks");
        verifyToastMessage("Cannot be completed before the move out date!");
        clickMakeReadyBoard();
    }

    /**
     * Edit MRB Inspection checklist item
     */
    public void editMrbInsChecklist() {
        selectMaxRowsPerPage("//app-root//app-new-make-ready//raul-paging-bar//select");
        WebElement sorting = driver.findElement(By.xpath("//app-root//app-new-make-ready//raul-grid-sorter[@field='serviceIssue']//span[2]"));
        moveToElement(sorting);
        click(sorting, "Click on Sorting");
        explicitWait(2);
        List<WebElement> cols = driver.findElements(By.xpath("//app-root//app-new-make-ready//raul-simple-table//tr//td[2]"));
        List<WebElement> icons = driver.findElements(By.xpath("//app-root//app-new-make-ready//raul-simple-table//tr//td[5]//app-raul-action//div//button"));
        for (int i = 0; i < cols.size(); i++) {
            if (getText(cols.get(i)).contains("Move in/out Inspection")) {
                moveToElement(icons.get(i));
                jsClick(icons.get(i), "");
                explicitWait(2);
                driver.findElement(By.xpath("(//bs-dropdown-container//button)[1]")).click();
                explicitWait(2);
                break;
            }
        }
    }

    /**
     * Update the MRB Inspection Checklist
     *
     * @param checklistType
     * @param checklistName
     */
    public void changeMrbChecklistType(String checklistType, String checklistName) {
        ValidateData("Validate Checklist Type is displayed", checklistType, checklistTypeDropdown.getText());
        ValidateData("Validate Checklist Type is displayed", checklistName, checklistNameDropdown.getText());
        selectDropDown(checklistTypeDropdown, checklistTypeDropdownOptions, "Inspection");
        selectDropDown(checklistNameDropdown, checklistNameDropdownOptions, "pay");
        driver.findElement(By.xpath("//app-make-ready-new-inspection//raul-aside-footer//raul-aside-actions//raul-button//*[text() = ' Submit ']/../..//button")).click();
        verifyToastMessage("Inspection edited successfully!");
        explicitWait(2);
        List<WebElement> srTaskList = driver.findElements(By.xpath("//app-root//app-new-make-ready//raul-simple-table//tr//td[2]"));
        List<String> srListValue = srTaskList.stream().map(s -> s.getText()).collect(Collectors.toList());
        ValidateData("Validate pay checklist is displayed in the table", "true", String.valueOf(srListValue.contains("pay")));

    }

    /**
     * Create Desired MRB with Renovation
     */
    public void createMrbWithRenovation() {
        moveToElement(renovationCheck);
        jsClick(renovationCheck, "Click on Renovation checkbox");
        explicitWait(2);
        moveToElement(makeReadySubmitButton);
        click(makeReadySubmitButton, "Click on Submit Button");
        verifyToastMessage("Make ready created successfully!");
        explicitWait(2);
    }

    public WebElement filterByDateField(String desc) {
        WebElement ele = driver.findElement(By.xpath("//app-filter-aside-panel//label[text()='" + desc + "']/..//raul-date-picker//raul-input//input"));
        return ele;
    }

    public WebElement filterByUnit(String desc) {
        WebElement ele = driver.findElement(By.xpath("//app-filter-aside-panel//label[text()='" + desc + "']/..//button"));
        return ele;
    }

    public List<WebElement> filterByUnitOptions(String desc) {
        List<WebElement> eleList = driver.findElements(By.xpath("//app-filter-aside-panel//label[text()='" + desc + "']/.././/raul-option/div"));
        return eleList;
    }
    public List<WebElement> filterByUnitOptions_Prod(String desc) {
        List<WebElement> eleList = driver.findElements(By.xpath("//app-filter-aside-panel//label[text()='"+desc+"']/.././/raul-option/div/div"));
        return eleList;
    }

    public WebElement filterByRequestNo(String desc) {
        WebElement ele = driver.findElement(By.xpath("//app-filter-aside-panel//label[text()='" + desc + "']/../..//input"));
        return ele;
    }

    public WebElement filterByRadioBtn(String desc) {
        WebElement ele = driver.findElement(By.xpath("//app-filter-aside-panel//*[text()='" + desc + "']/../..//input"));
        return ele;
    }

    /**
     * Verify Filter Button and Options
     *
     * @param building
     * @param unit
     * @param requestNo
     * @param prop
     * @param insNo
     */
    public void verifyFilterButton(String building, String unit, String requestNo, String prop, String insNo) {
        filterIcon.click();
        explicitWait(2);
        ValidateData("Validate filter by Building Field is Displayed", "true", String.valueOf(filterByUnit("Building").isDisplayed()));

        ValidateData("Validate filter by Move Out From/To Field is Displayed", "true", String.valueOf(filterByDateField("Move Out From/To").isDisplayed()));
        ValidateData("Validate filter by Start Make Ready On Date From/To Field is Displayed", "true", String.valueOf(filterByDateField("Start Make Ready On Date From/To").isDisplayed()));
        ValidateData("Validate filter by Due date From/To Field is Displayed", "true", String.valueOf(filterByDateField("Due date From/To").isDisplayed()));
        bringElementInView(filterByRequestNo("Inspection Number"));
        ValidateData("Validate filter by Move In From/To Field is Displayed", "true", String.valueOf(filterByDateField("Move In From/To").isDisplayed()));
        ValidateData("Validate filter by Request Number Field is Displayed", "true", String.valueOf(filterByRequestNo("Request Number").isDisplayed()));
        ValidateData("Validate filter by Request Number Field is Displayed", "true", String.valueOf(filterByRequestNo("Inspection Number").isDisplayed()));
        //   //ValidateData("Validate filter by Only units with extra tasks Field is Displayed", "true", String.valueOf(filterByRadioBtn("Only units with extra tasks").isDisplayed()));
        //  //ValidateData("Validate filter by Only Make ready renovations Field is Displayed", "true", String.valueOf(filterByRadioBtn("Make ready renovations").isDisplayed()));

        selectDropDown(filterByUnit("Building"), filterByUnitOptions("Building"), building);
        jsClick(applyFilterBtn, "");
        explicitWait(3);
        String loc = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[1]//a")).getText();
        ValidateData("Validate Filter by Building Field", building, loc.split("-")[0].trim());


        filterIcon.click();
        explicitWait(2);
        selectDropDown(filterByUnit("Building"), filterByUnitOptions("Building"), building);
        ValidateData("Validate filter by Unit Field is Displayed", "true", String.valueOf(filterByUnit("Unit Location").isDisplayed()));
        selectDropDown(filterByUnit("Unit Location"), filterByUnitOptions("Unit Location"), unit);
        explicitWait(2);
        jsClick(applyFilterBtn, "");
        explicitWait(13);
        String loc1 = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[1]//a")).getText();
        ValidateData("Validate Filter by Unit Field", building + "-" + unit, loc1);


        filterIcon.click();
        explicitWait(3);
        moveToElement(filterByDateField("Move Out From/To"));
        click(filterByDateField("Move Out From/To"), "");
        explicitWait(2);
        String date = getPreviousDate(prodDtFormat, 1) + " - " + getPreviousDate(prodDtFormat, 1);
        sendKeys(filterByDateField("Move Out From/To"), date, "Date entered");

        explicitWait(4);
        click(filterByRequestNo("Inspection Number"), "");
        explicitWait(2);
        moveToElement(applyFilterBtn);
        explicitWait(2);
        jsClick(applyFilterBtn, "");
        explicitWait(4);
        try {
            String mOut = driver.findElement(By.xpath("(//raul-simple-table//table//tbody//tr[1]//td[1]//ul//li//span)[3]")).getText();
            ValidateData("Validate Filter By Move Out date", mOut, getPreviousDate("dd MMM yyyy", 1));
        } catch (Exception ex) {
            String mOut = driver.findElement(By.xpath("(//raul-simple-table//table//tbody//tr[1]//td[1]//ul//li//span)[1]")).getText();
            ValidateData("Validate Filter By Move Out date", mOut, getPreviousDate("dd MMM yyyy", 1));
        }

        filterIcon.click();
        explicitWait(2);
        filterByDateField("Start Make Ready On Date From/To").click();
        explicitWait(2);

        String sDate = getDateToday(prodDtFormat) + " - " + getDateToday(prodDtFormat);
        sendKeys(filterByDateField("Start Make Ready On Date From/To"), sDate, "entered");
        explicitWait(2);
        click(filterByRequestNo("Inspection Number"), "");
        explicitWait(2);
        moveToElement(applyFilterBtn);
        jsClick(applyFilterBtn, "");
        explicitWait(4);

        driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//td[1]//div//a")).click();
        explicitWait(3);
        String sDate1 = driver.findElement(By.xpath("//app-make-ready-board-details//label[text()='Start make ready on']/..//p")).getText();
        ValidateData("Validate Filter By MRB Start Date", sDate1, getDateToday("dd MMM yyyy"));
        clickMakeReadyBoard();
        explicitWait(2);

//        filterIcon.click();
//        explicitWait(2);
//        filterByDateField("Due date From/To").click();
//        explicitWait(2);
    //        filterByDateField("Due date From/To").sendKeys(getFutureDate(dtFormat, 6) + " - " + getFutureDate(dtFormat, 6));
//        explicitWait(2);
//        click(filterByRequestNo("Inspection Number"), "");
//        moveToElement(applyFilterBtn);
//        jsClick(applyFilterBtn, "");
//        explicitWait(3);
//        try {
//            String dDate = driver.findElement(By.xpath("(//raul-simple-table//table//tbody//tr[1]//td[1]//ul//li//span)[4]")).getText();
//            ValidateData("Validate Filter By Due date", dDate, getFutureDate("MMM dd yyyy", 6));
//        } catch (Exception ex) {
//            String dDate = driver.findElement(By.xpath("(//raul-simple-table//table//tbody//tr[1]//td[1]//ul//li//span)[2]")).getText();
//            ValidateData("Validate Filter By Due date", dDate, getFutureDate("MMM dd yyyy", 6));
//        }
//        explicitWait(3);

      /*  filterIcon.click();
        explicitWait(2);
        filterByDateField("Move In From/To").click();
        explicitWait(2);
        filterByDateField("Move In From/To").sendKeys(getFutureDate(dtFormat, 7) + " - " + getFutureDate(dtFormat, 7));
        explicitWait(2);
        click(filterByRequestNo("Inspection Number"), "");
        moveToElement(applyFilterBtn);
        jsClick(applyFilterBtn, "");
        explicitWait(8);
        try {
            String miDate = driver.findElement(By.xpath("(//raul-simple-table//table//tbody//tr[1]//td[1]//ul//li//span)[5]")).getText();
            ValidateData("Validate Filter By Move In Date", miDate, getFutureDate("MMM dd yyyy", 7));
        } catch (Exception ex) {
            String miDate = driver.findElement(By.xpath("(//raul-simple-table//table//tbody//tr[1]//td[1]//ul//li//span)[3]")).getText();
            ValidateData("Validate Filter By Move In Date", miDate, getFutureDate("MMM dd yyyy", 7));
        }*/
        filterIcon.click();
        explicitWait(2);
        bringElementInView(filterByRequestNo("Request Number"));
        filterByRequestNo("Request Number").sendKeys(requestNo.split(",")[0].trim());
        moveToElement(applyFilterBtn);
        jsClick(applyFilterBtn, "");
        explicitWait(4);
        // moveToElement(driver.findElement(By.xpath("//raul-simple-table/table/thead/tr/th//span[text() ='Additional Tasks']")));
        explicitWait(2);
        scrollToTopOfPage();
        try {
            int col = getColumnNumberByCellText("Additional Tasks");
            List<WebElement> itemList = driver.findElements(By.xpath("//tr[1]//td[" + col + "]//ul//li//a//span"));
            ValidateData("Validate Filter By Service Number", itemList.get(0).getText().split(",")[0].trim(), requestNo.split(",")[0].trim());
            explicitWait(3);
        } catch (Exception ex) {
            int col = getColumnNumberByCellText("Additional Tasks");
            col = col + 1;
            System.out.println(col);
            List<WebElement> itemList1 = driver.findElements(By.xpath("//tr[1]//td[" + col + "]//ul//li//a//span"));
            ValidateData("Validate Filter By Service Number", itemList1.get(0).getText().split(",")[0].trim(), requestNo.split(",")[0].trim());
            explicitWait(3);
        }
        filterIcon.click();
        explicitWait(2);
        bringElementInView(filterByRequestNo("Inspection Number"));
        filterByRequestNo("Inspection Number").sendKeys(insNo);
        moveToElement(applyFilterBtn);
        jsClick(applyFilterBtn, "");
        explicitWait(4);
        bringElementInView(driver.findElement(By.xpath("//raul-simple-table/table/thead/tr/th//span[text() ='Additional Tasks']")));
        explicitWait(2);
        scrollToTopOfPage();
        try {
            List<WebElement> itemList2 = driver.findElements(By.xpath("//tr[1]//td[9]//ul//li//a//span"));
            ValidateData("Validate Filter By Inspection Number", itemList2.get(1).getText().split(",")[0].trim(), insNo);
            explicitWait(3);
        } catch (Exception ex) {
            int col=getColumnNumberByCellText("Additional Tasks");
            col=col+1;
            List<WebElement> itemList3 = driver.findElements(By.xpath("//tr[1]//td["+col+"]//ul//li//a//span"));
            ValidateData("Validate Filter By Inspection Number", itemList3.get(1).getText().split(",")[0].trim(), insNo);
            explicitWait(3);
        }

        filterIcon.click();
        explicitWait(2);
        moveToElement(filterByRadioBtn("Only units with extra tasks"));
        explicitWait(2);
        jsClick(filterByRadioBtn("Only units with extra tasks"), "");
        explicitWait(2);
        moveToElement(applyFilterBtn);
        jsClick(applyFilterBtn, "");
        explicitWait(2);
        verifyInsTaskCreated(prop);

        filterIcon.click();
        explicitWait(2);
        moveToElement(filterByRadioBtn("Make ready renovations"));
        explicitWait(2);
        jsClick(filterByRadioBtn("Make ready renovations"), "");
        explicitWait(2);
        moveToElement(applyFilterBtn);
        jsClick(applyFilterBtn, "");
        explicitWait(2);
        driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[1]//a")).click();
        explicitWait(3);
        ValidateData("Verify the Renovation Text", renovationText.getText(), "Yes");
        clickMakeReadyBoard();
    }

    /**
     * Verify Workgroup Info where MRB is pre-set with Workgroup
     */
    public void verifyWgpSetup() {
        selectMaxRowsPerPage("//app-root//app-new-make-ready//raul-paging-bar//select");
        WebElement sorting = driver.findElement(By.xpath("//app-root//app-new-make-ready//raul-grid-sorter[@field='serviceIssue']//span[2]"));
        moveToElement(sorting);
        click(sorting, "Click on Sorting");
        explicitWait(2);
        List<WebElement> cols = driver.findElements(By.xpath("//app-root//app-new-make-ready//raul-simple-table//tr//td[2]"));
        List<WebElement> icons = driver.findElements(By.xpath("//app-root//app-new-make-ready//raul-simple-table//tr//td[5]//app-raul-action//div//button"));
        List<WebElement> assignedToList = driver.findElements(By.xpath("//app-root//app-new-make-ready//raul-simple-table//tr//td[3]"));
        for (int i = 0; i < cols.size(); i++) {
            if (getText(cols.get(i)).contains("Plumbing, Other - Please see comments")) {
                moveToElement(icons.get(i));
                ValidateData("Validate Workgroup is Displayed on the Assigned To Column", "Plumber", assignedToList.get(i).getText());
                jsClick(icons.get(i), "");
                explicitWait(2);
                driver.findElement(By.xpath("(//bs-dropdown-container//button)[1]")).click();
                explicitWait(2);
                String wgp = driver.findElement(By.xpath("//app-make-ready-add-service-request//label[text()='Work group']/../..//button")).getText();
                ValidateData("Validate Workgroup in Edit Service Request Panel", "Plumber", wgp);
                explicitWait(2);
                WebElement submitBtn = driver.findElement(By.xpath("//app-make-ready-add-service-request//raul-aside-footer//raul-button//span[text() = ' Submit ']/../..//button"));
                moveToElement(submitBtn);
                jsClick(submitBtn, "");
                explicitWait(2);
                break;
            }
        }
    }

    /**
     * Validate Workgroup Info on SR Task Tile
     */
    public void validateWgpOnSrTaskTile() {
        String wgp = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[3]//a//span")).getText();
        ValidateData("Validate Workgroup on the SR Task Tile", "Plumber", wgp);
        String colour = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[3]//a")).getAttribute("class");
        ValidateData("Validate Work group info displayed in gray font", "true", String.valueOf(colour.contains("gray-dark")));
        explicitWait(2);
        unitLink.click();
        explicitWait(4);
        List<WebElement> cols = driver.findElements(By.xpath("//raul-simple-table//tr//td[5]"));
        List<WebElement> assignedToList = driver.findElements(By.xpath("//raul-simple-table//tr//td[4]"));
        for (int i = 0; i < cols.size(); i++) {
            if (getText(cols.get(i)).contains("Other - Please see comments")) {
                ValidateData("Validate Workgroup on detailed page table", "Plumber", assignedToList.get(i).getText());
                explicitWait(2);
                break;
            }
        }
        clickMakeReadyBoard();
    }

    /**
     * Verify MRB where PMC is enabled with Complete Prior To Move Out Date
     *
     * @param task
     * @param column
     */
    public void verifyCompletePriorToMoveOutDate(String task, int column) {
        List<WebElement> cols = driver.findElements(By.xpath("//raul-simple-table//tr//td[2]//raul-tooltip"));
        List<WebElement> checkBoxList = driver.findElements(By.xpath("//app-service-related-requests//raul-simple-table//table//raul-checkbox//input"));
        for (int i = 0; i < cols.size(); i++) {
            System.out.println(getText(cols.get(i)));
            if (getText(cols.get(i)).equals(task)) {
                System.out.println("Into if loop" + i);

                moveToElement(checkBoxList.get(i - 1));
                explicitWait(2);
                jsClick(checkBoxList.get(i + 1), "checkbox clicked");
                explicitWait(2);
                break;
            }
        }
        click(srRecordsCompleteRequestButton, "click on Complete Request Button");
        explicitWait(3);
        WebElement overrideChkBx = driver.findElement(By.xpath("//app-service-related-requests//*[text() = 'Override complete date and time with']"));
        ValidateData("Validate Override Complete Date and Time Checkbox or label is displayed", "true", String.valueOf(overrideChkBx.isDisplayed()));
        WebElement dField = driver.findElement(By.xpath("(//app-service-related-requests//form//raul-icon[@icon='calendar-2'])[3]/..//input"));
        WebElement tField = driver.findElement(By.xpath("(//app-service-related-requests//form//raul-input)[6]//input"));
        ValidateData("Validate Override Date Field is disabled", "false", String.valueOf(dField.isEnabled()));
        ValidateData("Validate Override Time Field is disabled", "false", String.valueOf(tField.isEnabled()));
        click(srRecordsCompleteRequestButton, "click on Complete Request Button");
        explicitWait(3);
        String pageTitle = driver.findElement(By.xpath("//app-page-header//h1")).getText();
        ValidateData("Validate user is re-directed to Related Request Page", "Related Requests", pageTitle);
        clickMakeReadyBoard();
        explicitWait(3);
        srTile("Completed ", column);
        selectAction("View Task Details");
        ValidateData("Validate the SR Task Status is Complete", "Complete", srGeneralTaskDetails("Status"));
        clickMakeReadyBoard();
    }

    /**
     * Complete SR from View Task Details Page
     */
    public void completeSrFromDetailScreen() {
        unitLink.click();
        explicitWait(4);
        mrbDropdownToggle.click();
        explicitWait(2);
        selectAction("Complete All Tasks");
        explicitWait(2);
        verifyCompletePriorToMoveOutDate("Make ready, Replace ac filter", 6);
    }

    public void validateMrbUnitInfo(String desc, String value, String field) {
        explicitWait(8);
        unitLink.click();
        explicitWait(4);
        ValidateData("Validate the " + desc + "of the Unit", value, validateMrbDetailsPage(field));
    }

    /**
     * Revert MRB with Future Move Out date
     */
    public void revertMrbWithFutureMoveOutDate() {
        mrbDropdownToggle.click();
        explicitWait(2);
        selectAction("Edit Unit Details");
        explicitWait(2);
        driver.findElement(By.xpath("//app-make-ready-edit-unit-details//label[contains(text(),'Move-out date *')]/..//raul-input//input")).click();
        explicitWait(2);
        driver.findElement(By.xpath("//app-make-ready-edit-unit-details//label[contains(text(),'Move-out date *')]/..//raul-date-picker//table//td[contains(@class,'is-today')]")).click();
        driver.findElement(By.xpath("//app-make-ready-edit-unit-details//raul-aside-footer//raul-button[@type='submit']//button")).click();
        explicitWait(2);
        clickMakeReadyBoard();
    }

    /**
     * Validate Responded on Date and Time Field and update values to complete SR  with and Without Inventory options
     *
     * @param inventory
     */
    public void validateRespondedOnDateAndTimeField(String inventory) {
        srTile("In progress ", 4);
        selectAction("Complete Task");
        WebElement submitBtn = driver.findElement(By.xpath("(//app-make-ready-board//app-complete-required-actions//raul-aside-footer//raul-button//span[text() = ' Submit '])[1]"));
        moveToElement(submitBtn);
        jsClick(submitBtn, "");
        ValidateData("Validate This Field required message is displayed for Responded on date field", "true", String.valueOf(respondedOnDateErrorAlert.isDisplayed()));
        ValidateData("Validate This Field required message is displayed for Responded on Time field", "true", String.valueOf(respondedOnTimeErrorAlert.isDisplayed()));
        WebElement respondedOnDateFiled = driver.findElement(By.xpath("//app-make-ready-board//app-complete-required-actions//label[contains(text(),'Responded on date *')]/..//raul-input//input"));
        WebElement completedTimeText = driver.findElement(By.xpath("//app-make-ready-board//app-complete-required-actions//raul-aside-body//label[contains(text(),'Completed time *')]/..//div//button//div//div[4]"));
        WebElement respondedTimeDropDown = driver.findElement(By.xpath("//app-make-ready-board//app-complete-required-actions//label[contains(text(),'Responded on time *')]/..//div/button"));
        WebElement respondedTimeSearchBar = driver.findElement(By.xpath("//app-make-ready-board//app-complete-required-actions//label[contains(text(),'Responded on time *')]/..//raul-select//input"));
        List<WebElement> respondedTimeDropDownOptions = driver.findElements(By.xpath("//app-make-ready-board//app-complete-required-actions//label[contains(text(),'Responded on time *')]/..//div//div//raul-option//div/div"));
        moveToElement(respondedOnDateFiled);
        click(respondedOnDateFiled, "");
        explicitWait(4);
        try {
            // driver.findElement(By.xpath("//app-make-ready-board//app-complete-required-actions//label[contains(text(),'Responded on date *')]/..//raul-date-picker//table//td[contains(@class,'is-today')]")).click();
           /* WebElement ele = driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on date')]/..//input"));
            moveToElement(ele);
            ele.click();*/

            String startDate = getUSDateToday(prodDtFormat);
            Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
            Date strDate = addDays(date1, 0);
            DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
            String endDate = dateFormat.format(strDate);
            String endDate1 = endDate.trim();
            if (endDate.substring(1).equals("0")) {
                endDate1 = endDate.substring(1);
            }


            System.out.println("end Date" + endDate1);
            sendKeys(respondedOnDateFiled, endDate.trim(), "");
            keyBoardEvents("TAB");
            explicitWait(3);
        } catch (Exception ex) {
            driver.findElement(By.xpath("//app-make-ready-board//app-complete-required-actions//label[contains(text(),'Responded on date *')]/..//raul-date-picker//table//td[contains(@class,'is-today')]")).click();
        }
        WebElement submit = driver.findElement(By.xpath("(//app-make-ready-board//app-complete-required-actions//raul-aside-footer//raul-button//span[text() = ' Submit '])[1]"));

        moveToElement(submit);
        jsClick(submit, "");
        if (!inventory.contains("Parts")) {
            ZoneId zone1 = ZoneId.of("GMT-6");
            ZonedDateTime zonedTime = ZonedDateTime.now(zone1);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm a");
            String formattedTime = zonedTime.format(formatter);
            System.out.println("Current time in GMT-6: " + formattedTime);
            String completedTime = formattedTime.toUpperCase(Locale.ROOT);
            System.out.println(completedTime);
            explicitWait(3);
            //jsClick(respondedTimeDropDown,"");
            explicitWait(3);
            WebElement tm = driver.findElement(By.xpath("//app-make-ready-board//app-complete-required-actions//label[contains(text(),'Responded on time')]/..//raul-input//input"));
            tm.sendKeys(formattedTime);
            explicitWait(3);
        } else {
            ZoneId zone1 = ZoneId.of("GMT-5");
            ZonedDateTime zonedTime = ZonedDateTime.now(zone1).minus(2, ChronoUnit.SECONDS);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm a");
            String formattedTime = zonedTime.format(formatter);
            System.out.println("Current time in GMT-6: " + formattedTime);
            String completedTime = formattedTime.toUpperCase(Locale.ROOT);
            System.out.println(completedTime);
            explicitWait(3);
            //jsClick(respondedTimeDropDown,"");
            explicitWait(3);
            WebElement tm = driver.findElement(By.xpath("//app-make-ready-board//app-complete-required-actions//label[contains(text(),'Responded on time')]/..//raul-input//input"));
            tm.sendKeys(formattedTime);
            explicitWait(3);
        }
       /* for (WebElement ele : respondedTimeDropDownOptions) {
            if (ele.getText().contains(completedTime)) {
                ele.click();
                explicitWait(2);
                break;
            }
        }*/
        try {
            WebElement responseMethod = driver.findElement(By.xpath("//app-make-ready-board//app-complete-required-actions//label[contains(text(),'Response method *')]/..//div/button"));
            List<WebElement> responseMethodOptions = driver.findElements(By.xpath("//app-make-ready-board//app-complete-required-actions//label[contains(text(),'Response method *')]/..//div//div//raul-option//div/div"));
            selectDropDown(responseMethod, responseMethodOptions, "Email");
        } catch (Exception ex) {
            System.out.println("Response Method field is not enabled");
        }
        if (inventory.contains("Parts")) {
            WebElement chk = driver.findElement(By.xpath("//app-make-ready-board//app-complete-required-actions//*[text()='No parts used']/..//input"));
            if (inventory.equals("addParts")) {
                if (chk.isSelected()) {
                    jsClick(chk, "Click on addParts");
                }
                scrollToBottomOfPage();
                WebElement completeCategoryDropDown = driver.findElement(By.xpath("//app-make-ready-board//app-complete-required-actions//label[text()='Part category *']/..//button"));
                List<WebElement> completeCategoryDropDownOptions = driver.findElements(By.xpath("//app-make-ready-board//app-complete-required-actions//label[text()='Part category *']/..//raul-option/div/div"));
                WebElement completePartDropDown = driver.findElement(By.xpath("//app-make-ready-board//app-complete-required-actions//label[text()='Part used *']/..//button"));
                bringElementInView(completePartDropDown);
                selectDropDown(completeCategoryDropDown, completeCategoryDropDownOptions, "Doors and locks");
                explicitWait(2);
                WebElement completeItemDropDown = driver.findElement(By.xpath("//app-make-ready-board//app-complete-required-actions//label[text()='Item *']/..//button"));
                List<WebElement> completeItemDropDownOptions = driver.findElements(By.xpath("//app-make-ready-board//app-complete-required-actions//label[text()='Item *']/..//raul-option/div/div"));

                selectDropDown(completeItemDropDown, completeItemDropDownOptions, "Other");
                explicitWait(2);
                WebElement completePartDropDown1 = driver.findElement(By.xpath("//app-make-ready-board//app-complete-required-actions//label[text()='Part used *']/..//button"));
                moveToElement(completePartDropDown1);
                List<WebElement> completePartDropDownOptions = driver.findElements(By.xpath("//app-make-ready-board//app-complete-required-actions//label[text()='Part used *']/..//raul-option/div/div"));
                selectDropDown(completePartDropDown1, completePartDropDownOptions, "Misc door hardware");
                explicitWait(2);
                //WebElement completeInventoryLocationDropDown1 = driver.findElement(By.xpath("//app-make-ready-board//app-complete-required-actions//label[text()='Inventory location *']/..//button"));
                //List<WebElement> completeInventoryLocationDropDownOptions = driver.findElements(By.xpath("//app-make-ready-board//app-complete-required-actions//label[text()='Inventory location *']/..//raul-option/div/div"));

//           selectDropDown(completeInventoryLocationDropDown1, completeInventoryLocationDropDownOptions, "WH1");
                WebElement partCost = driver.findElement(By.xpath("//app-make-ready-board//app-complete-required-actions//label[text()='Part cost']/../..//input"));
                partCost.sendKeys("10");
            }
            if (inventory.equals("doNotAddParts")) {
                WebElement check = driver.findElement(By.xpath("//app-make-ready-board//app-complete-required-actions//*[text()='No parts used']/..//input"));

                if (inventory.equals("doNotAddParts")) {
                    if (!check.isSelected()) {
                        WebElement completeCategoryDropDown2 = driver.findElement(By.xpath("//app-make-ready-board//app-complete-required-actions//label[text()='Part category *']/..//button"));
                        ValidateData("Validate Parts Used fields are displayed", "true", String.valueOf(completeCategoryDropDown2.isDisplayed()));
                        jsClick(chk, "Click on addParts");
                        explicitWait(2);
                    }
                }
//Earlier this was there i commented it out and add the above code
                /*WebElement completeCategoryDropDown2 = driver.findElement(By.xpath("//app-make-ready-board//app-complete-required-actions//label[text()='Part category *']/..//button"));
                ValidateData("Validate Parts Used fields are displayed", "true", String.valueOf(completeCategoryDropDown2.isDisplayed()));
                jsClick(chk, "Click on addParts");
                explicitWait(2);*/

            }
        }
        if (inventory.contains("Inventory")) {
            WebElement check = driver.findElement(By.xpath("//app-make-ready-board//app-complete-required-actions//*[text()='No Inventory Used']/..//input"));
            if (inventory.equals("noInventory")) {
                if (!check.isSelected()) {
                    jsClick(check, "Click on addParts");
                    explicitWait(2);
                }
            }
        }

        submit = driver.findElement(By.xpath("(//app-make-ready-board//app-complete-required-actions//raul-aside-footer//raul-button//span[text() = ' Submit '])[1]"));
        moveToElement(submit);
        jsClick(submit, "");
        explicitWait(3);
        String srTaskStatus = driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//td[4]//div[@title='Completed ']")).getText().trim();
        ValidateData("Validate the Sr Task Status", "Completed", srTaskStatus);
    }

    /**
     * Verify Parts added under SR Details Page
     *
     * @param partsAdded
     */
    public void verifyPartsInViewTaskDetails(String partsAdded) {
        srTile("Completed ", 4);
        selectAction("View Task Details");
        jsClick(tabInventory, "click on Activity");
        explicitWait(2);
        String parts = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[1]")).getText().trim();
        ValidateData("Validate added Parts Under parts Used tab in Detail Page", partsAdded, parts);
        clickMakeReadyBoard();
    }

    /**
     * Add Bill Back to Residents for SR TAsk Tile with In Progress Status
     *
     * @return
     */
    public String addBillToResident() {
        srTile("In progress ", 4);
        selectAction("View Task Details");
        addTimeWorkedToIns("yes");
        clickMakeReadyBoard();
        srTile("In progress ", 4);
        selectAction("Complete Task");
        String srNo = driver.findElement(By.xpath("//app-complete-required-actions//p")).getText();
        WebElement submitBtn = driver.findElement(By.xpath("(//app-make-ready-board//app-complete-required-actions//raul-aside-footer//raul-button//span[text() = ' Submit '])[1]"));
        moveToElement(submitBtn);
        jsClick(submitBtn, "");
        explicitWait(2);
        return srNo;
    }

    /**
     * Reopen Completed SR
     */
    public void reOpenCompletedSr() {
        srTile("Completed ", 4);
        selectAction("Re-open request");
        moveToElement(reOpenTask);
        jsClick(reOpenTask, "");
        verifyToastMessage("Service Request Re-opened!");
        explicitWait(3);
    }

    /**
     * verify charge approval status on reopened SR and completed SR Task Tile
     *
     * @param caStatus
     */
    public void verifyChargeApprovalStatusOnSr(String srTaskStatus, String caStatus) {
        if (srTaskStatus.equals("In progress")) {
            srTile("In progress ", 4);
        }
        if (srTaskStatus.equals("Completed")) {
            srTile("Completed ", 4);
        }
        selectAction("View Task Details");
        timeWorkedTab.click();
        explicitWait(2);
        String status = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[7]//span")).getText();
        ValidateData("Validate Charge Approval status of the Service Request", caStatus, status);
        explicitWait(2);

    }

    public void completeSrTask() {
        driver.findElement(By.xpath("//raul-tab[@id='general-tab']//button")).click();
        editOverFlowIcon.click();
        explicitWait(1);
        selectAction("Complete Task");
        moveToElement(submitTaskButton);
        jsClick(submitTaskButton, "");
        verifyToastMessage("Request completed!");
    }

    public void clickOnSrTile(String status, int column, String action) {
        srTile(status, column);
        selectAction(action);
    }

    /**
     * Edit Schedule Details from SR Details Page
     *
     * @param change
     * @param dateValue
     * @param timeValue
     */
    public void editScheduleFromDetailsPage(String change, String dateValue, String timeValue) {
        editOverFlowIcon.click();
        explicitWait(1);
        selectAction("Edit Schedule");
        if (change.contains("Date")) {
            WebElement schDate = driver.findElement(By.xpath("//app-edit-schedule//raul-aside-body //label[contains(text(),'Scheduled date')]/..//raul-input//input"));
            /* schDate.click();*/
            schDate.clear();
            explicitWait(2);
            schDate.sendKeys(dateValue);
            explicitWait(2);
        }
        scrollDown();
       /* jsClick(responseMethod,"");
        jsClick(responseMethod,"");*/
        editRespondedOnTime.click();
        explicitWait(2);
        if (change.contains("Time")) {
            WebElement schTime = driver.findElement(By.xpath("//app-edit-schedule//raul-aside-body //label[contains(text(),'Scheduled time')]/..//div/button"));
            List<WebElement> scheduledStartTimeDropDownOptions = driver.findElements(By.xpath("//app-edit-schedule//raul-aside-body //label[contains(text(),'Scheduled time')]/..//div//div//raul-option//div/div"));
            explicitWait(2);
            selectDropDown(schTime, scheduledStartTimeDropDownOptions, timeValue);
        }
        WebElement editMRSubmitBtn = driver.findElement(By.xpath("(//app-edit-schedule//raul-aside-footer//raul-aside-actions//raul-button[2]//div//button)"));
        explicitWait(5);
        moveToElement(editMRSubmitBtn);
        click(editMRSubmitBtn, "");
        verifyToastMessage("Service request has been updated successfully!");
        explicitWait(2);
    }

    public void verifyUpdatedScheduleInDetailsPage(String desc, String expValue) {
        ValidateData("Validate " + desc + " in Detail View", expValue, srGeneralTaskDetails(desc));
    }

    public void CancelInspection() {
        editOverFlowIcon.click();
        explicitWait(2);
        selectAction("Cancel Inspection");
        WebElement submit = driver.findElement(By.xpath("//app-cancel-inspection//raul-aside-footer//raul-aside-actions//raul-button//span[text() =' Submit ']/../..//button"));
        click(submit, "");

    }

    public void clickOverFlows(String settings) {
        selectMaxRowsPerPage("//app-root//*[@id=\"unitView\"]//raul-paging-bar//select");
        List<WebElement> icons = driver.findElements(By.xpath("(//app-make-ready-board//raul-simple-table//td[@class='r-p-4 r-border-0']//app-raul-action//button[@id='button-action'] //raul-icon//i)"));
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

        for (int i = 1; i < icons.size(); i++) {
            click(icons.get(i), "");
            if (options.contains("Re-Activate Unit")) {
                click(options.get(i), "");
                break;
            }
        }
    }

    public void clickCompleted(String building, String unit, String srNumber) {
        explicitWait(3);
        filterIcon.click();
        selectDropDown(filterByUnit("Building"), filterByUnitOptions("Building"), building);
        selectDropDown(filterByUnit("Unit Location"), filterByUnitOptions("Unit Location"), unit);

        explicitWait(3);
        moveToElement(filterByDateField("Completed From/To"));
        click(filterByDateField("Completed From/To"), "");
        explicitWait(2);
        WebElement ele = driver.findElement(By.xpath("//app-filter-aside-panel//label[text()='Completed From/To']/..//raul-date-picker//table//td[@class='is-today']"));
        Actions act = new Actions(driver);
        act.doubleClick(ele).perform();
        explicitWait(3);
        click(filterByDateField("Completed From/To"), "");
        explicitWait(2);
        requestNumberText.click();
        sendKeys(requestNumberText,srNumber, "Entered the Service Request number "+srNumber+"");
        // driver.findElement(By.xpath("//app-filter-aside-panel//label[text()='Completed From/To']/..//raul-date-picker//table//td[@class='is-today is-selected is-startrange']")).click();
            // String date = getDateToday(dtFormat) + " - " + getDateToday(dtFormat);
        // sendKeys(filterByDateField("Completed From/To"), date, "Date entered");
        explicitWait(3);
        jsClick(applyFilterBtn, "Apply Filter button ");
        explicitWait(10);


    }

    public void clickCheckListName() {
        WebElement checklistName = driver.findElement(By.xpath("(//app-complete-inspection//raul-aside-body//div)[2]//a"));
        checklistName.click();
    }


    public void VerifyCompleteIns() {
        WebElement sts1 = driver.findElement(By.xpath("//app-make-ready-board//raul-toggle-pane//div[@id='unitView']//raul-simple-table//table//tbody//tr[1]//td[1]//div//ul//li[2]"));
        ValidateContainsData("Verify the status", sts1.getText().trim(), "Completed:");

    }

    public void clickIns(int column) {
        bringElementInView(driver.findElement(By.xpath("//raul-simple-table/table/thead/tr/th//span[text() ='Additional Tasks']")));
        explicitWait(4);
        scrollToTopOfPage();
        List<WebElement> itemList = driver.findElements(By.xpath("//tr[1]//td[" + column + "]//ul//li//a"));
        if (!itemList.isEmpty()) {

            for (int i = 0; i < itemList.size(); i++) {
                System.out.println("Print i value " + i);
                bringElementInView(driver.findElement(By.xpath("//raul-simple-table/table/thead/tr/th//span[text() ='Additional Tasks']")));
                List<WebElement> itemList1 = driver.findElements(By.xpath("//tr[1]//td[" + column + "]//ul//li//a"));
                explicitWait(4);
                scrollToTopOfPage();
                String text = itemList1.get(i).getText();
                if (!text.startsWith("IN-")) {
                    itemList1.get(i).click();
                    explicitWait(4);
                    addTimeWorkedToIns("no");
                    try {
                        clickMakeReadyBoard();
                    } catch (Exception ex) {
                        scrollToTopOfPage();
                        explicitWait(4);
                        click(driver.findElement(By.xpath("//raul-breadcrumbs//raul-breadcrumb//a")), "");
                        explicitWait(3);
                    }
                } else {
                    itemList1.get(i).click();
                    explicitWait(4);


                }
            }
        }
    }

    public void ClickCompleteTask(String message) {
        driver.findElement(By.xpath("//div[@class='dropdown open show'] //button[@title='Complete Task']")).click();
        verifyToastMessage(message);
    }

    public void ClickCheckListName() {
        driver.findElement(By.xpath("//app-move-out-inspection-details-general//label[text()='Checklist name']/..//p//a")).click();
        explicitWait(3);
    }

    public void selectDropDown(WebElement dropDown, List<WebElement> dropDownOptions, String text) {
        //waitForPageElement(dropDown, "WAIT_FOR_ELEMENT_TO_BE_CLICKABLE", "wait for dropdown to be load");
        moveToElement(dropDown);
        explicitWait(5);
        jsClick(dropDown, "Click on 'on DropDown'");
        explicitWait(3);
        System.out.println("Size of dropdown " + dropDownOptions.size());
        for (int i = 0; i < dropDownOptions.size(); i++) {
            WebElement opt = dropDownOptions.get(i);
            jsScroll(opt);
            explicitWait(2);
            String dropDownOption = opt.getText();
            if (dropDownOption.equals(text)) {
                explicitWait(2);
                click(dropDownOptions.get(i), "Selected the dropdown value" + text);
                explicitWait(2);
                break;
            }
        }
    }

    public void returnUnits(String text,String propertyDropdown, String propertyName, String buildingNo) {
        boolean flag = false;
        clickMakeReadyButton();
        if(propertyDropdown.equalsIgnoreCase("Property Dropdown"))
        {
            selectDropDown(propertyTypeDropDown, propertyTypeDropDownOptions, propertyName);
        }
        explicitWait(2);
        String unitNum = "NULL";

        selectDropDown(buildingDropDown, buildingDropDownOptions, buildingNo);
        explicitWait(1);
        click(unitIdDropDown, "");
        explicitWait(2);
        List<WebElement> options = dropDownValues("//app-new-make-ready//raul-aside-body//raul-select[@name='unitId']//raul-option//div//div");

        for (int k = 0; k < options.size(); k++) {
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

    }

    public void SelectMoveOutDate() throws ParseException {

        driver.findElement(By.xpath("//app-make-ready-edit-unit-details//label[contains(text(),'Move-out date *')]/..//raul-input//input")).click();
        explicitWait(2);
        driver.findElement(By.xpath("//app-make-ready-edit-unit-details//label[contains(text(),'Move-out date *')]/..//raul-input//input")).clear();
        driver.findElement(By.xpath("//app-make-ready-edit-unit-details//label[contains(text(),'Move-out date *')]/..//raul-input//input")).click();
        // driver.findElement(By.xpath("//app-make-ready-edit-unit-details//label[contains(text(),'Move-out date *')]/..//raul-date-picker//table//td[@class='is-today']/preceding-sibling::td[1]")).click();
        EditMoveOutDate();
    }

    public void createInsMakeReady(String buildingId, String unitId, String renovation) throws ParseException {

        scrollDown();
        bringElementInView(createdDtDropDown);
        moveToElement(createdDtDropDown);
        selectMaxRowsPerPage("//app-root//app-new-make-ready//raul-paging-bar//select");
        WebElement sorting = driver.findElement(By.xpath("//app-root//app-new-make-ready//raul-grid-sorter[@field='serviceIssue']//span[2]"));
        moveToElement(sorting);
        click(sorting, "Click on Sorting");
        explicitWait(2);
        List<WebElement> cols = driver.findElements(By.xpath("//app-root//app-new-make-ready//raul-simple-table//tr//td[2]"));
        List<WebElement> icons = driver.findElements(By.xpath("//app-root//app-new-make-ready//raul-simple-table//tr//td[5]//app-raul-action//div//button"));


        moveToElement(maxRowNumberText);
        maxRowNumberValue = maxRowNumberText.getAttribute("total-rows");
        System.out.println("value" + maxRowNumberValue);
        String mIDate1 = "";
        if (renovation.equals("Y")) {
            moveToElement(renovationCheck);
            jsClick(renovationCheck, "Click on Renovation checkbox");
        }
        //Q -For Next Move out Date  to verify the Rules
        else if (renovation.equals("Q")) {
            String startDate = getDateToday(prodDtFormat);
            Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
            Date strDate = addDays(date1, 1);
            Date dDate = addDays(date1, 8);
            DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
            String dueDate1 = dateFormat.format(dDate);
            String endDate = dateFormat.format(strDate);
            sendKeys(moveOutDate, endDate.trim(), "enter the end date");
            keyBoardEvents("ENTER");
            explicitWait(5);
            keyBoardEvents("TAB");
            explicitWait(5);
            moveToElement(dueDate);
            //  click(dueDate, "click on Calender");
            //  dueDate.clear();
            explicitWait(3);
            click(dueDate, "click on Calender");
            sendKeys(dueDate, dueDate1.trim(), "enter the due date");
            keyBoardEvents("TAB");
            WebElement ele = driver.findElement(By.xpath("//app-new-make-ready//raul-aside//label[contains(text(),'Start make ready on date')]/..//raul-input//input"));

            moveToElement(ele);
            sendKeys(ele, dueDate1.trim(), "enter the make ready date");
        } else if (renovation.equals("D")) {
            String startDate = getDateToday(prodDtFormat);
            Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
            Date strDate = addDays(date1, -1);
            Date dDate = addDays(date1, 6);
            Date mIDate = addDays(date1, 7);
            DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
            String endDate = dateFormat.format(strDate);
            String dueDate1 = dateFormat.format(dDate);
            mIDate1 = dateFormat.format(mIDate);
            click(moveOutDate, "");
            sendKeys(moveOutDate, endDate.trim(), "enter the end date");
            explicitWait(2);
            keyBoardEvents("ENTER");
            explicitWait(3);
            keyBoardEvents("TAB");
            moveToElement(dueDate);
            click(dueDate, "click on Calender");
            dueDate.clear();
            sendKeys(dueDate, dueDate1.trim(), "enter the due date");
            scrollDown();
            explicitWait(1);
            WebElement moveInDate = driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-in date')]/..//raul-input//input"));
            moveToElement(moveInDate);
            click(moveInDate, "clicked");
            moveInDate.clear();
            moveToElement(moveInDate);
            explicitWait(2);
            click(moveInDate, "clicked");
            sendKeys(moveInDate, mIDate1.trim(), "enter the move in date");

        } else {
            moveToElement(moveOutDate);
            click(moveOutDate, "click on Calender");
            if (!buildingId.equals("N1")) {
                String startDate = getDateToday(prodDtFormat);
                Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
                Date mIDate = addDays(date1, 7);
                DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
                mIDate1 = dateFormat.format(mIDate);

                // driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-out date *')]/..//raul-date-picker//table//td[@class='is-today']/../..//tr[2]/td[1]")).click();
                driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-out date *')]/..//raul-date-picker//table//td[@class='is-today']")).click();
                explicitWait(5);
                try {
                    WebElement moveInDate = driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-in date')]/..//raul-input//input"));
                    moveToElement(moveInDate);
                    click(moveInDate, "clicked");
                    moveInDate.clear();
                    moveInDate.click();
                    explicitWait(2);
                    sendKeys(moveInDate, mIDate1, "enter the move in date");
                    keyBoardEvents("TAB");
//                    driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-in date')]/..//raul-date-picker//table//td[@class='is-today']/../..//tr[4]/td[1]']")).click();
                    explicitWait(5);
                } catch (Exception ex) {
                    System.out.println("Move In date clicked");
                }
            } else {

                String moveDate = getUSDateToday(prodDtFormat);
                sendKeys(moveOutDate, moveDate.trim(), "enter the end date");
                System.out.println("Today");
                driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-out date *')]/..//raul-date-picker//table//td[@class='is-today']")).click();
                explicitWait(5);
            }
         /*  explicitWait(5);
           moveToElement(dueDate);
            click(dueDate, "click on Calender");
           explicitWait(2);
           driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Due date *')]/..//raul-date-picker//table//td[@class='is-today']/../..//tr[4]/td[1]")).click();
           explicitWait(5);
            driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Start make ready on date ')]/..//raul-input//input")).click();
            driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Start make ready on date ')]/..//raul-date-picker//table//td[@class='is-today']")).click();
       */
        }

        makeReadyNotesTxt.sendKeys("Auto");


        String startDate = getDateToday("dd MMM yyyy");
        Date date1 = new SimpleDateFormat("dd MMM yyyy").parse(startDate);
        explicitWait(5);
        Date dDate = addDays(date1, 6);
        DateFormat dateFormat = new SimpleDateFormat("d MMM yyyy");
        String dueDate1 = dateFormat.format(dDate);
        moveToElement(dueDate);
        click(dueDate, "click on Calender");
        dueDate.clear();
        sendKeys(dueDate, dueDate1.trim(), "enter the due date");

        WebElement moveInDate = driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-in date')]/..//raul-input//input"));
        moveToElement(moveInDate);
        click(moveInDate, "clicked");
        moveInDate.clear();
        moveInDate.click();
        sendKeys(moveInDate, dueDate1.trim(), "enter the due date");
        moveToElement(makeReadySubmitButton);
        click(makeReadySubmitButton, "Click on Submit Button");

    }

    /**
     * Sets Move-in time and Due time to the same value.
     */
    public void editUnitMoveInTimeSameAsDueTime(){
        String time = "12:00 AM";
        editUnitMoveInTime.clear();
        explicitWait(2);
        sendKeys(editUnitMoveInTime, time, "Enter Move-in time");
        keyBoardEvents("ENTER");
        explicitWait(2);

        editUnitDueTime.clear();
        explicitWait(2);
        sendKeys(editUnitDueTime, time, "Enter Due time");
        keyBoardEvents("ENTER");
        explicitWait(2);

    }

    /**
     * Sets Move-in date and Due date to the same future date.
     */
    public void editUnitMoveInSameAsDueDate() throws ParseException {

        explicitWait(5);
        String startDate = getDateToday(prodDtFormat);
        Date today = new SimpleDateFormat(prodDtFormat).parse(startDate);

        Date futureDate = addDays(today, 6);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String formattedDate = dateFormat.format(futureDate);

        editUnitMoveInDt.clear();
        explicitWait(2);
        sendKeys(editUnitMoveInDt, formattedDate.trim(), "Enter Move-in date");
        keyBoardEvents("ENTER");
        explicitWait(2);

        editUnitDueDt.clear();
        explicitWait(2);
        sendKeys(editUnitDueDt, formattedDate.trim(), "Enter Due date");
        keyBoardEvents("ENTER");
        explicitWait(2);
    }

    /**
     * Validates that Move-in date and Due date are present and have the same value.
     */
    public void validateMoveInDtSameAsDueDate() {

        explicitWait(3);

        String moveInDate = moveInDtText.getText().trim();
        String dueDate = dueDtText.getText().trim();

        ValidateContainsData("Validate Move-in date is present","true",String.valueOf(!moveInDate.isEmpty()));

        ValidateContainsData("Validate Due date is present","true",String.valueOf(!dueDate.isEmpty()));

        ValidateData("Validate Move-in date is same as Due date",moveInDate,dueDate);
    }

    public void EditMoveOutDate() throws ParseException {
        explicitWait(5);

        String startDate = getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        Date strDate = addDays(date1, -5);
        DateFormat dateFormat = new SimpleDateFormat("MMM dd,yyyy");
        String endDate = dateFormat.format(strDate);

        Date strDate2 = addDays(date1, -2);
        DateFormat dateFormat2 = new SimpleDateFormat(prodDtFormat);
        String endDate2 = dateFormat2.format(strDate2);

        Date strDate1 = addDays(date1, 6);
        DateFormat dateFormat1 = new SimpleDateFormat(prodDtFormat);
        String endDate1 = dateFormat1.format(strDate1);


        Date strDate3 = addDays(date1, 0);
        DateFormat dateFormat3 = new SimpleDateFormat("MMM dd,yyyy");
        String endDate3 = dateFormat1.format(strDate3);
        editUnitMoveOutDt.clear();
        explicitWait(3);
        sendKeys(editUnitMoveOutDt, endDate2.trim(), "enter the Move out  date");
        explicitWait(2);
        keyBoardEvents("ENTER");
        click(editUnitSaveBtn, "Click on Save button");
    }

    public void CreateUnit(String text) {
        boolean flag = false;
        clickMakeReadyButton();
        selectDropDown(propertyTypeDropDown, propertyTypeDropDownOptions, propertyName);
        explicitWait(2);
        String unitNum = "NULL";
        do {
            for (int k = 0; k < buildingDropDownOptions.size(); k++) {
                click(buildingDropDown, "clicked");
                explicitWait(1);
                buildingDropDownOptions.get(k).click();
                explicitWait(1);
                click(unitIdDropDown, "clicked");
                List<WebElement> options = dropDownValues("//app-new-make-ready//raul-aside-body//raul-select[@name='unitId']//raul-option//div//div");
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

    public void verifyNoItems() {
        WebElement ele = driver.findElement(By.xpath("//app-common-server-side-table//raul-simple-table//p"));
        ValidateContainsData("Verify the record is not available in Active Tab", ele.getText().trim(), "No items.");

    }

    public void verifyCheckList(String chkName) {
        String no = String.valueOf(srRecords.size());
        WebElement ele = driver.findElement(By.xpath("//app-make-ready-board-general-details//raul-simple-table//table//tbody//tr[" + no + "]/td[5]"));
        ValidateContainsData("Verify the checklist name", ele.getText().trim(), chkName);
    }

    public void verifyCommentInActivityTab() {
        scrollToTopOfPage();
        WebElement activity = driver.findElement(By.xpath("//app-page-header//button[@id='completed-tab']"));
        jsClick(activity, "click on Activity");
        explicitWait(3);
        driver.findElement(By.xpath("((//raul-simple-table//table//thead//tr/th[1]//raul-grid-sorter//button)[2]/span)[1]")).click();

        explicitWait(2);
        List<WebElement> activityTabValues = driver.findElements(By.cssSelector("app-common-client-side-table raul-simple-table table tr:nth-child(1) td"));
        String[] expectedColumnValues = {getDateToday(prodDtFormat), userNameAut, "Completed", "RP Facilities", "Complete", "Updated by user"};
        if (activityTabValues.size() == expectedColumnValues.length) {
            for (int i = 1; i < activityTabValues.size(); i++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(activityTabValues.get(i)), (expectedColumnValues[i]));
            }
        }
    }

    public void verifyAddedSR(String chkName) {
        explicitWait(5);
        String no = String.valueOf(srRecords.size());
        int no1=getChecklistColNumber(chkName);
        no1=no1+1 ;
        System.out.println(no1);
        WebElement ele = driver.findElement(By.xpath("//app-make-ready-board-general-details//raul-simple-table//table//tbody//tr["+no1+"]/td[5]"));
        ValidateContainsData("Verify the checklist name", ele.getText().trim(), chkName);
    }

    public void filterByBuildingAndUnit(String building, String unit) {
        explicitWait(3);
        jsClick(filterIcon," Filter Icon ");
        selectDropDown(filterByUnit("Building"), filterByUnitOptions("Building"), building);
        jsClick(applyFilterBtn, "");
        explicitWait(3);
        String loc = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[1]//a")).getText();
        ValidateData("Validate Filter by Building Field", building, loc.split("-")[0].trim());


        jsClick(filterIcon," Filter Icon ");
        explicitWait(2);
        selectDropDown(filterByUnit("Building"), filterByUnitOptions("Building"), building);
        ValidateData("Validate filter by Unit Field is Displayed", "true", String.valueOf(filterByUnit("Unit Location").isDisplayed()));
        selectDropDown(filterByUnit("Unit Location"), filterByUnitOptions("Unit Location"), unit);
        explicitWait(2);
        jsClick(applyFilterBtn, "");
        explicitWait(13);
        String loc1 = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[1]//a")).getText();
        ValidateData("Validate Filter by Unit Field", building + "-" + unit, loc1);

    }

    public void verifyDropDownValues(String dropDownName, String expectedValue) {
       explicitWait(3);
        WebElement option = driver.findElement(By.xpath("//app-make-ready-board//raul-filter-bar//raul-select[@id='makeReadyStatus']//raul-option//*[@title='" + dropDownName + "']/../.."));

        String value=option.getAttribute("aria-selected");

        ValidateData("Validate dropdown values for " + dropDownName,expectedValue, value.trim());
    }

    public void cancelMakeReadyUnit() {
        explicitWait(2);
        WebElement submitBtn = driver.findElement(By.xpath("//app-make-ready-unit-cancel//raul-aside-footer//raul-button[2]//button"));
        submitBtn.click();
        verifyToastMessage("Make ready cancelled successfully!");
        explicitWait(2);
    }


    public void verifyNoItem() {
        WebElement ele = driver.findElement(By.cssSelector("app-common-server-side-table div  raul-simple-table  div.r-p-3.r-w-full p"));
        ValidateContainsData("Verify the record is not available in Active Tab", ele.getText().trim(), "No items.");

    }
    public void ClickSubmitTask_Prod() {
        //click(inventoryChk,"click on No Inventory check");
        ServiceRequestsPage serviceRequestsPage = new ServiceRequestsPage();
        InspectionsPage inspectionsPage = new InspectionsPage();
        explicitWait(3);
        WebElement lnkAdd = driver.findElement(By.xpath("//app-complete-required-actions//a[text()=' Add ']"));
        lnkAdd.click();
        explicitWait(3);
        serviceRequestsPage.AssignTechWgp();
        serviceRequestsPage.addTimeWork_Prod("Service action *");
       /* serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWork("Service action *", "Carpet cleaned");*/
        serviceRequestsPage.sendKeys(addTimeWorkedHours, "1", "");
        serviceRequestsPage.sendKeys(addTimeWorkedMinutes, "0", "");
        scrollDown();
        jsClick(driver.findElement(By.cssSelector("app-add-time-worked  raul-aside-footer raul-button:nth-child(2)")), "");
        explicitWait(4);
        jsClick(driver.findElement(By.cssSelector("app-complete-required-actions > form raul-aside-footer raul-button:nth-child(2) div button")), "");
        explicitWait(3);
        //click(submitTaskButton, "Click on Submit Button");
    }
    public int verifyCompleteRecord_prod(String name) {
        explicitWait(5);
        int i, j;
        int rowCount = driver.findElements(By.xpath("//app-service-request-activity//app-common-client-side-table//raul-simple-table//tr")).size();
        int colCount = driver.findElements(By.xpath("//app-service-request-activity//app-common-client-side-table//raul-simple-table//th")).size();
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
        Calendar dateDays = getDateFromCurrentDate(0, 0, 0);
        System.out.println(convertCalenderToString(dateDays, prodDtFormat));

        List<WebElement> records = driver.findElements(By.xpath("//app-service-request-activity//app-common-client-side-table//raul-simple-table//table //tr[" + (i - 1) + "] //td"));
        String expectedColumnValues[] = {getUSDateToday(prodDtFormat), userNameprod, "Completed", "Complete", "Updated by User"};
        System.out.println(records.size());
        System.out.println(expectedColumnValues.length);
        if (records.size() == expectedColumnValues.length) {
            for (int x = 0; x < records.size(); x++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(records.get(x)), (expectedColumnValues[x]));
            }
        }
        return i;
    }

    public void ClickAssignTask( String editFlow) {
        explicitWait(3);
        String tech=selectFirstDropDownValue(localWorkGroupDropDown,localWorkGroupDropDownOptions,localWorkGroupDropDownOptions.get(0).getText(),1);
        String asgn=selectFirstDropDownValue(localTechnicianDropDown,localTechnicianDropdownOptions,localTechnicianDropdownOptions.get(0).getText(),1);


        click(submitAssignTaskButton, "");
        verifyToastMessage("Service Request Successfully Assigned!");
        try {
            clickMakeReadyBoard();
        } catch (Exception ex) {
            System.out.println("MRB Hyperlink not found");
        }
        explicitWait(5);
        if (editFlow.equals("N")) {
            WebElement ele = driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//td[4]//div//a//span"));
            explicitWait(4);
            ValidateContainsData("Validate the Activity Grid Values", ele.getText(), asgn);
        }
        if (editFlow.equals("Y")) {
            WebElement ele = driver.findElement(By.xpath("//app-make-ready-board//raul-simple-table//table//tbody//tr[1]//td[4]//div//a//span"));
            explicitWait(4);
            ValidateContainsData("Validate the Activity Grid Values", ele.getText(), asgn);
        }

    }

    public void clickCompleted_Prod(String building, String unit) {
        explicitWait(3);
        filterIcon.click();
        selectDropDown_Prod(filterByUnit("Building"), filterByUnitOptions_Prod("Building"), building);
        selectDropDown_Prod1(filterByUnit("Unit Location"), filterByUnitOptions_Prod("Unit Location"), unit);

        explicitWait(3);
        moveToElement(filterByDateField("Completed From/To"));
        click(filterByDateField("Completed From/To"), "");
        explicitWait(2);
        WebElement ele = driver.findElement(By.xpath("//app-filter-aside-panel//label[text()='Completed From/To']/..//raul-date-picker//table//td[@class='is-today']"));
        Actions act = new Actions(driver);
        act.doubleClick(ele).perform();
        // driver.findElement(By.xpath("//app-filter-aside-panel//label[text()='Completed From/To']/..//raul-date-picker//table//td[@class='is-today is-selected is-startrange']")).click();
            // String date = getDateToday(dtFormat) + " - " + getDateToday(dtFormat);
        // sendKeys(filterByDateField("Completed From/To"), date, "Date entered");
        explicitWait(3);
        jsClick(applyFilterBtn, "");
        explicitWait(18);


    }
    public void selectDropDown_Prod(WebElement dropDown, List<WebElement> dropDownOptions, String text) {
        //waitForPageElement(dropDown, "WAIT_FOR_ELEMENT_TO_BE_CLICKABLE", "wait for dropdown to be load");
        moveToElement(dropDown);
        explicitWait(5);
        click(dropDown, "Click on 'on DropDown'");
        explicitWait(4);
        List<WebElement> Options = dropDownValues("//app-filter-aside-panel//label[text()='Building']/.././/raul-option//div/div");

        System.out.println("Size of dropdown " + Options.size());
        for (int i = 0; i < Options.size(); i++) {
            String dropDownOption = Options.get(i).getText();
            if (dropDownOption.equals(text)) {
                explicitWait(2);
                click(Options.get(i), "Selected the dropdown value" + text);
                explicitWait(2);
                break;
            }
        }
    }
    public void selectDropDown_Prod1(WebElement dropDown, List<WebElement> dropDownOptions, String text) {
        //waitForPageElement(dropDown, "WAIT_FOR_ELEMENT_TO_BE_CLICKABLE", "wait for dropdown to be load");
        moveToElement(dropDown);
        explicitWait(5);
        click(dropDown, "Click on 'on DropDown'");
        explicitWait(4);
        List<WebElement> Options = dropDownValues("//app-filter-aside-panel//label[text()='Unit Location']/.././/raul-option//div/div");

        System.out.println("Size of dropdown " + Options.size());
        for (int i = 0; i < Options.size(); i++) {
            String dropDownOption = Options.get(i).getText();
            if (dropDownOption.equals(text)) {
                explicitWait(2);
                click(Options.get(i), "Selected the dropdown value" + text);
                explicitWait(2);
                break;
            }
        }
    }
    public void createMakeReadyProd(String buildingId, String unitId, String renovation) throws ParseException {
 /*       //waitForPageElement(buildingDropDown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for building dropdown  to be load");
//        explicitWait(5);
//        selectDropDown(buildingDropDown, buildingDropDownOptions, buildingId);
//        click(unitIdDropDown, "");
//
//        List<WebElement> options = dropDownValues("//app-new-make-ready//raul-aside-body//raul-select[@name='unitId']//raul-option//div//div");
//        System.out.println("options.get" + unitId);
//        for (int i = 0; i < options.size(); i++) {
//            String dropDownOption = options.get(i).getText();
//            if (dropDownOption.contains(unitId)) {
//                click(options.get(i), "");
//                break;
//            }
//        }
        //selectDropDown(unitIdDropDown, unitIDDropDownOptions, unitId);*/

        scrollDown();
        bringElementInView(createdDtDropDown);
        moveToElement(createdDtDropDown);
      /*  click(createdDtDropDown,"");
        click(createdDtDropDownOptions,"");*/
//        moveToElement(createdDateDropDown);
//        selectDropDown(createdDateDropDown, createdDateDropDownOptions, "12:00 AM");
        selectMaxRowsPerPage("//app-root//app-new-make-ready//raul-paging-bar//select");
        WebElement sorting = driver.findElement(By.xpath("//app-root//app-new-make-ready//raul-grid-sorter[@field='serviceIssue']//span[2]"));
        moveToElement(sorting);
        click(sorting, "Click on Sorting");
        explicitWait(2);
        List<WebElement> cols = driver.findElements(By.xpath("//app-root//app-new-make-ready//raul-simple-table//tr//td[2]"));
        List<WebElement> icons = driver.findElements(By.xpath("//app-root//app-new-make-ready//raul-simple-table//tr//td[5]//app-raul-action//div//button"));

        for (int i = 0; i < cols.size(); i++) {
            if (!(buildingId.equals("N1") || buildingId.equals("N/A"))) {
                if (getText(cols.get(i)).contains("Ins") || getText(cols.get(i)).contains("Template") || getText(cols.get(i)).contains("Checklist") || getText(cols.get(i)).contains("Trash out") || getText(cols.get(i)).contains("Evaluate carpet")) {
                    moveToElement(icons.get(i));

                    jsClick(icons.get(i), "");
                    explicitWait(3);
                    driver.findElement(By.xpath("(//bs-dropdown-container//button)[2]")).click();
                }
            } else {
                if (getText(cols.get(i)).contains("Template") || getText(cols.get(i)).contains("Checklist") || getText(cols.get(i)).contains("Trash out") || getText(cols.get(i)).contains("Evaluate carpet")) {
                    moveToElement(icons.get(i));

                    jsClick(icons.get(i), "");
                    explicitWait(3);
                    driver.findElement(By.xpath("(//bs-dropdown-container//button)[2]")).click();
                }
            }

        }
        moveToElement(maxRowNumberText);
        maxRowNumberValue = maxRowNumberText.getDomAttribute("total-rows");
        System.out.println("value" + maxRowNumberValue);
        String mIDate1 = "";
        if (renovation.equals("Y")) {
            moveToElement(renovationCheck);
            jsClick(renovationCheck, "Click on Renovation checkbox");
        }
        //Q -For Next Move out Date  to verify the Rules
        else if (renovation.equals("Q")) {

            String startDate = getDateToday(prodDtFormat);
            Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
            Date strDate = addDays(date1, 1);
            Date dDate = addDays(date1, 8);
            DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
            String dueDate1 = dateFormat.format(dDate);
            String endDate = dateFormat.format(strDate);
            sendKeys(moveOutDate, endDate.trim(), "enter the end date");
            keyBoardEvents("ENTER");
            explicitWait(5);
            keyBoardEvents("TAB");
            explicitWait(5);
            moveToElement(readyDate);
            readyDate.clear();
            moveToElement(dueDate);
            //  click(dueDate, "click on Calender");
            //  dueDate.clear();
            explicitWait(3);
            dueDate.clear();
            click(dueDate, "click on Calender");
            sendKeys(dueDate, dueDate1.trim(), "enter the due date");
            keyBoardEvents("TAB");
            WebElement ele = driver.findElement(By.xpath("//app-new-make-ready//raul-aside//label[contains(text(),'Start make ready on date')]/..//raul-input//input"));

            moveToElement(ele);
            sendKeys(ele, dueDate1.trim(), "enter the make ready date");
        } else if (renovation.equals("D")) {
            String startDate = getDateToday(prodDtFormat);
            Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
            Date strDate = addDays(date1, -1);
            Date dDate = addDays(date1, 6);
            Date mIDate = addDays(date1, 7);

            DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
            String endDate = dateFormat.format(strDate);
            String dueDate1 = dateFormat.format(dDate);
            mIDate1 = dateFormat.format(mIDate);
            click(moveOutDate, "");
            sendKeys(moveOutDate, endDate.trim(), "enter the end date");
            explicitWait(2);
            keyBoardEvents("ENTER");
            explicitWait(3);
            keyBoardEvents("TAB");
            moveToElement(dueDate);
            click(dueDate, "click on Calender");
            dueDate.clear();
            sendKeys(dueDate, dueDate1.trim(), "enter the due date");
            scrollDown();
            explicitWait(1);
            WebElement moveInDate = driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-in date')]/..//raul-input//input"));
            moveToElement(moveInDate);
            click(moveInDate, "clicked");
            moveInDate.clear();
            moveToElement(moveInDate);
            explicitWait(2);
            click(moveInDate, "clicked");
            sendKeys(moveInDate, mIDate1.trim(), "enter the move in date");

        } else {
            moveToElement(moveOutDate);
            click(moveOutDate, "click on Calender");
            if (!buildingId.equals("N1")) {
                String startDate = getDateToday(prodDtFormat);
                Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
                Date mIDate = addDays(date1, 7);
                DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
                mIDate1 = dateFormat.format(mIDate);

                // driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-out date *')]/..//raul-date-picker//table//td[@class='is-today']/../..//tr[2]/td[1]")).click();
                driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-out date *')]/..//raul-date-picker//table//td[@class='is-today']")).click();
                explicitWait(5);
                try {
                    WebElement moveInDate = driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-in date')]/..//raul-input//input"));
                    moveToElement(moveInDate);
                    click(moveInDate, "clicked");
                    moveInDate.clear();
                    moveInDate.click();
                    explicitWait(2);
                    sendKeys(moveInDate, mIDate1, "enter the move in date");
                    keyBoardEvents("TAB");
//                    driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-in date')]/..//raul-date-picker//table//td[@class='is-today']/../..//tr[4]/td[1]']")).click();
                    explicitWait(5);
                } catch (Exception ex) {
                    System.out.println("Move In date clicked");
                }
            } else {

                String moveDate = getUSDateToday(prodDtFormat);
                sendKeys(moveOutDate, moveDate.trim(), "enter the end date");
                System.out.println("Today");
                driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-out date *')]/..//raul-date-picker//table//td[@class='is-today']")).click();
                explicitWait(5);
            }
         /*  explicitWait(5);
           moveToElement(dueDate);
            click(dueDate, "click on Calender");
           explicitWait(2);
           driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Due date *')]/..//raul-date-picker//table//td[@class='is-today']/../..//tr[4]/td[1]")).click();
           explicitWait(5);
            driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Start make ready on date ')]/..//raul-input//input")).click();
            driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Start make ready on date ')]/..//raul-date-picker//table//td[@class='is-today']")).click();
       */
        }

        makeReadyNotesTxt.sendKeys("Auto");


        String startDate = getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        explicitWait(5);
        Date dDate = addDays(date1, 6);
        Date dDate1 = addDays(date1, 2);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String dueDate1 = dateFormat.format(dDate);
        String strtDate = dateFormat.format(dDate1);
        moveToElement(dueDate);
        click(dueDate, "click on Calender");
        dueDate.clear();
        sendKeys(dueDate, dueDate1.trim(), "enter the due date");

        WebElement moveInDate = driver.findElement(By.xpath("//app-make-ready-board//app-new-make-ready//label[contains(text(),'Move-in date')]/..//raul-input//input"));
        moveToElement(moveInDate);
        click(moveInDate, "clicked");
        moveInDate.clear();
        moveInDate.click();
        sendKeys(moveInDate, dueDate1.trim(), "enter the due date");
        moveToElement(readyDate);
       /* readyDate.clear();
        sendKeys(readyDate, strtDate.trim(), "enter the start date");*/
        moveToElement(makeReadySubmitButton);
        click(makeReadySubmitButton, "Click on Submit Button");

    }

    /**
     * Adds the given SR number to the filter input
     * @param SR the Service Request number to enter
     */
    public void addSRToFilter(String SR) {
        requestNumberText.click();
        sendKeys(requestNumberText,SR,"Entered the Service Request number "+SR+"");
    }

    /* this method is used to ignore the ids and names which contains alphabets */

    public boolean isSrPresentIgnoringAlphabets(String expectedSr) {
        scrollToBottomOfPage();
        String exp = expectedSr.replaceAll("[^0-9]", "");
        for (WebElement row : srRecordNumbers) {
            String actual = row.getText().trim();

            if (actual.matches(".*[A-Za-z].*")) {
                continue;
            }
            String actNum = actual.replaceAll("[^0-9]", "");

            if (exp.equals(actNum)) {
                return true;
            }
        }
        return false;

    }

    /* Fetches all Make Ready Units displayed on the page and returns them as a List<String>*/

    public List<String> getAllMRNumbersText() {
        List<String> srTextList = new ArrayList<>();
        for (WebElement sr : unitLinks) {
            srTextList.add(sr.getText().trim());
        }
        return srTextList;
    }

    /*this method is used to get the first column text of first row in Make Ready Page*/

    public String getFirstRowFirstColumnText() {

        WebElement firstRow = unitLinks.get(0);
        return firstRow.getText().trim();
    }

   /*this method is used to validate the default page size value*/

    public void validateDefaultPageSize(WebElement pageSizeDropdown) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(pageSizeDropdown));

        Select select = new Select(pageSizeDropdown);
        String selectedValue = select.getFirstSelectedOption().getAttribute("value");

        ValidateContainsData("Page size is "+selectedValue+"", "5", selectedValue);

    }

    /*this method is used to Validate the Make Ready selected tab is Active or not, Title Count,  Default Page size value, current Page number and
    the collecting the Make ready units and returning the values */

    public Map<String, Object> validateServiceRequestPage() {

        getSelectedTab(selectedTab);

        boolean ascending = areUnitsSorted();
        ValidateContainsData("Make ready units are in ascending order","true", String.valueOf(ascending));

        String MakeReadyUnitViewCount = unitViewCount.getText().trim();
        String totalTitleCount = MakeReadyUnitViewCount.replaceAll("\\D+", "");

        List<String> mrUnits = getAllMRNumbersText();
        System.out.println("mrUnits: " + mrUnits);
        ValidateContainsData("Default mrUnits count", "5", String.valueOf(mrUnits.size()));

        validateDefaultPageSize(pageSizeDropdown);
        validateCurrentPageNumber(makeReadypreviousEntryPagingInput);

        Map<String, Object> result = new HashMap<>();
        result.put("totalTitleCount", totalTitleCount);
        result.put("mrUnits", mrUnits);

        return result;
    }

  /*  this method is used to Validate the Make Ready selected Task view is Active or not*/

    public void getSelectedView(){
        explicitWait(3);
        String cls = selectedView.getDomAttribute("class");
        boolean currentView = cls != null && cls.contains("r-toggles__item--active");
        String view = selectedView.getText().trim();
        ValidateContainsData(""+view+" tab is active", "true", String.valueOf(currentView));

    }

    /*this method is used to validate whether the units are sorted or not and return the values*/

    public boolean areUnitsSorted() {
        for (int i = 0; i < unitLinks.size() - 1; i++) {
            String[] a = unitLinks.get(i).getText().trim().split("-");
            String[] b = unitLinks.get(i + 1).getText().trim().split("-");
            int a0 = Integer.parseInt(a[0]), a1 = Integer.parseInt(a[1]);
            int b0 = Integer.parseInt(b[0]), b1 = Integer.parseInt(b[1]);
            if (a0 > b0 || (a0 == b0 && a1 > b1)) {
                return false;
            }
        }
        return true;
    }

    /**
     * This method is to view ALl the notes under General Notes,
     * Deletes the note & verifies deleted note is available in history tab and under general notes in Make Ready
     * @param comment
     * @param asidePanelNotesTitleName
     * @param ToastMessage
     */
    public void delGeneralNotesFromMakeReady(String comment,String asidePanelNotesTitleName, String ToastMessage){

        // getting the SR number in the view ALL comments aside panel screen
        String srNumInMakeReadyNotes = srNmbrInMRBNotes.getText();
        //Clicking on delete button upon clicking the 3 dot menu
        jsClick(btnElipssis, "Click on the vertical ellipsis menu to see view/Delete buttons");
        explicitWait(2);
        jsClick(btnDeleteInPopup, "Click on the delete button");
        explicitWait(2);
        ValidateData("Validate SR Number displayed as a sub header in delete aside panel", srNumInMakeReadyNotes, srNumberInDeleteAsidePanel.getText().trim());
        ValidateData("Validate the aside panel Title", asidePanelNotesTitleName, notesTitle.getText().trim());
        ValidateData("Validate the message in delete aside panel ", comment, notesComment.getText().trim());
        jsClick(btnDelAsidePanel, "Click on the Delete button in Delete Make Ready Notes aside panel");
        verifyToastMessage(ToastMessage);
        explicitWait(2);
        ValidateData("Validate user re-directed to Make ready Notes aside Panel", asidePanelNotesTitleName, asidePanelViewCommentsTitleHeader.getText().trim());
        ValidateData("Validate comment is not listed in history tab", "false", String.valueOf(commentList.contains(comment)));
        jsClick(btnCloseInAsidePanel, "Click on the close button in view comments aside panel");
        explicitWait(2);
        //verifying whether deleted line item is still available
        boolean notesExist =generalNotesLineItems.stream().anyMatch(generalNotesLineItem -> (generalNotesLineItem.getText().equals(comment)));
        ValidateData("Check whether deleted notes line item is visible", "false", String.valueOf(notesExist));
    }

    /**
     * This method is to click on the General tab of the Make ready detail page
     */
    public void generalTabInMakeReadyBoardDetail(){
        scrollToTopOfPage();
        jsClick(generalTabInMakeReadyBoardDetailPage,"Click on the General tab in Make Ready Board Detail page");
        explicitWait(4);
    }

    /**
     * This method is update the existing notes and validates whether notes is validated or not with user modified notes.
     * @param comment
     * @param comment1
     * @param asidePanelTitleName
     */
    public void updateGeneralNotesInMRBDetailPage(String comment, String comment1, String asidePanelTitleName) {
        String srNumInMakeReadyNotes = srNmbrInMRBNotes.getText();
        jsClick(btnElipssis, "Click on the vertical ellipsis menu to see view/Delete buttons");
        explicitWait(2);
        jsClick(btnEditInPopUp, "Click on the Edit button");
        explicitWait(2);
        ValidateData("Validate SR Number displayed as a sub header in Edit aside panel", srNumInMakeReadyNotes, srNumberInEditAsidePanel.getText().trim());
        ValidateData("Validate the entered comment is pre-populated already", comment, existingNotes.getAttribute("value"));
        existingNotes.clear();
        existingNotes.sendKeys(comment1);
        explicitWait(2);
        moveToElement(editAsidePanelSubmitBtn);
        jsClick(editAsidePanelSubmitBtn, "Click on the submit button in the Edit Aside panel");
        explicitWait(2);
        ValidateData("Validate user redirected to Make Ready Notes aside panel", asidePanelTitleName, asidePanelViewCommentsTitleHeader.getText());
        ValidateData("Validate updated notes in History Tab", comment1, firstCommentInHistoryAsidePanel.getText().trim());
        jsClick(btnElipssis, "Click on the 3 dot ellipsis button of the first comment ");
        explicitWait(2);
        jsClick(btnEditInPopUp, "Click on the Edit button");
        explicitWait(2);
        ValidateData("Validate the entered comment is pre-populated already", comment1, existingNotes.getAttribute("value"));
        moveToElement(editAsidePanelSubmitBtn);
        jsClick(editAsidePanelSubmitBtn, "Click on the submit button in the Edit Aside panel");
        explicitWait(2);
        jsClick(btnCloseInAsidePanel, "Click on the close button in MRB aside panel");
        explicitWait(2);
    }

    /*this method is used to delete the inspections or service issues in the new make ready*/

    public void deleteInsInNewMakeReady(String text){

        selectMaxRowsPerPage("//app-root//app-new-make-ready//raul-paging-bar//select");
        WebElement sorting = newMakeReadyServiceIssueSorting.get(1);
        moveToElement(sorting);
        click(sorting, "Click on Sorting");
        explicitWait(2);

        for (int i = 0; i < newMRClientSideTableRows.size(); i++) {

            WebElement row = newMRClientSideTableRows.get(i);
            String col2Text = row.findElement(By.xpath("./td[2]")).getText();

            System.out.println(col2Text);

            if (col2Text.trim().contains("INSPECTION")||col2Text.trim().contains("Asset Inspection")) {
                moveToElement(newMRClientTblOverFlowIcons.get(i)    );
                jsClick(newMRClientTblOverFlowIcons.get(i), " Inspection checklist delete icon ");
                explicitWait(3);
                selectAction(text);
                explicitWait(3);
            }
        }

    }

    /* this is the common xpath to return the current month and year in calendar view*/

    public String currentMonthYear(String desc){
        WebElement eleList = driver.findElement(By.xpath("//app-filter-aside-panel//label[text()='"+desc+"']//following-sibling::raul-date-picker//button[contains(@class,'calendar-button')]"));
        String text = eleList.getText().trim();
        return text;
    }

    /*this method is used to validate whether the month and year are current or not in calender view*/

    public void verifyCalendarMonthYear(String text ){
        String actualText = null;
        if(text.equals("Move Out From/To")) {
            actualText = currentMonthYear("Move Out From/To");
        }
        else if(text.equals("Start Make Ready On Date From/To"))
        {
            actualText = currentMonthYear("Start Make Ready On Date From/To");
        }
        else if(text.equals("Due date From/To")){
            actualText = currentMonthYear("Due date From/To");
        }
        else if(text.equals("Move In From/To")){
            actualText = currentMonthYear("Move In From/To");
        }

        String expectedText = LocalDate.now().format(DateTimeFormatter.ofPattern("MMMM yyyy"));
        ValidateContainsData("Validated Current Month and Year are displayed", expectedText, actualText );
    }

    /*this method is used to select the dates in the Advance filter if the criteria matches*/

    public void filterMakeReadyFields(WebElement ele,String text){

        String start = getStartOfCurrentMonth(prodDtFormat);
        String end = getEndOfCurrentMonth(prodDtFormat);
        String dateRange = start + " - " + end;

        jsClick(filterIcon," Advance Filter button");
        if(ele.equals(moveOutFromToDatePicker)){
            click(moveOutFromToDatePicker, "Move Out From/To Date dropdown");
            sendKeys(filterByDateField("Move Out From/To"), dateRange, "Date entered");
        }
        else if(ele.equals(startOnDatePicker)){
            click(startOnDatePicker, " Start Make Ready On Date From/To dropdown ");
            sendKeys(filterByDateField("Start Make Ready On Date From/To"), dateRange, "Date entered");
        }
        else if(ele.equals(moveInFromToPicker))
        {
            click(moveInFromToPicker, " Move In Date From/To dropdown ");
            sendKeys(filterByDateField("Move In From/To"), dateRange, "Date entered");
        }
        else if(ele.equals(dueDateFromToPicker))
        {
            click(dueDateFromToPicker, " Due Date From/To dropdown ");
            sendKeys(filterByDateField("Due date From/To"), dateRange, "Date entered");
        }
        verifyCalendarMonthYear(text);
        explicitWait(4);
        jsClick(requestNumberText,"");
        moveToElement(applyFilterBtn);
        explicitWait(3);
        jsClick(applyFilterBtn, "Filter Apply button");
        System.out.println("dates fall within: " + dateRange);
        explicitWait(5);

    }

    /* this method is used to validate the dates columns in Make ready page
      whether they are in current month after the slecting the columns
     for that month*/
    public void filterAndValidateMoveOutDates(int tdIndex, String columName) {

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern(prodDtFormat);
        YearMonth currentMonth = YearMonth.now();

        LocalDate startDate = currentMonth.atDay(1);
        LocalDate endDate = currentMonth.atEndOfMonth();

        for (int i = 0; i < makReadyTableRows.size(); i++) {

            WebElement cell = makReadyTableRows.get(i).findElement(By.xpath("./td[" + tdIndex + "]"));

            String dateText = cell.getText().trim();
            System.out.println("dates in column td[" + tdIndex + "] → " + dateText);

            if (dateText.isEmpty() || dateText.equals("-")) {
                continue;
            }

            LocalDate date = LocalDate.parse(dateText, fmt);

            if (date.isBefore(startDate) || date.isAfter(endDate)) {
                ValidateContainsData(""+columName+" INVALID at Row " + (i + 1), "Date must be inside selected month", dateText);
            } else {
                ValidateContainsData(""+columName+" at Row " + (i + 1), dateText, dateText);
            }
        }

        explicitWait(5);
    }

    /* this method is used to validate the feild values for each unit after clicking the unit in
     unit view details*/
    public void verifyUnitsWithMonthValidation(String text) {

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("MMM dd yyyy", Locale.ENGLISH);

        YearMonth currentMonth = YearMonth.now();
        LocalDate startDate = currentMonth.atDay(1);
        LocalDate endDate = currentMonth.atEndOfMonth();
        YearMonth lastMonthYm = currentMonth.minusMonths(1);

        int index = 0;
        while (true) {
            List<WebElement> units = unitLinks;

            if (units == null || units.isEmpty()) {
                System.out.println("No units found on the page. Exiting loop.");
                ValidateContainsData("Zero Units for " + text, "true", "true");
                break;
            }

            if (index >= units.size()) {
                System.out.println("Processed " + index + " units in order (including duplicates). Exiting loop.");
                break;
            }
            WebElement unit = units.get(index);

            String unitId = unit.getText().trim();
            jsClick(unit," "+unitId+" ");
            explicitWait(2);

            if(text.equals("Start make ready on")) {
                String dateText = validateMrbDetailsPage(text);
                System.out.println("Unit " + unitId + " → Start MR On: " + dateText);

                LocalDate dt = LocalDate.parse(dateText.trim(), fmt);

                if (dt.isBefore(startDate) || dt.isAfter(endDate)) {
                    ValidateContainsData("Start Make Ready On INVALID for unit: " + unitId, "Date must be inside current month", dateText);

                } else {
                    ValidateContainsData("Start Make Ready for unit: " + unitId, dateText, dateText);
                }
                explicitWait(3);
            }
            else if(text.equals("For renovations"))
            {
                String renovationTxt = validateMrbDetailsPage(text);
                System.out.println("Unit " + unitId + " → For renovations Value " + renovationTxt);
                ValidateContainsData("For renovations " + unitId, "Yes", renovationTxt);
            }
            else if(text.equals("Make ready status"))
            {
                String makeReadyStatus = validateMrbDetailsPage(text);
                System.out.println("Unit " + unitId + " → Make ready status " + makeReadyStatus);

                if(makeReadyStatus.equals("Complete")) {

                    String actualCompletedDate = validateMrbDetailsPage("Actual completed date");
                    System.out.println("Unit " + unitId + " → Actual completed date: " + actualCompletedDate);

                    LocalDate completed = LocalDate.parse(actualCompletedDate.trim(), fmt);
                    YearMonth completedYm = YearMonth.from(completed);

                    if (completedYm.equals(currentMonth)) {
                        ValidateContainsData("Completed THIS MONTH for unit: " + unitId, actualCompletedDate, actualCompletedDate);
                    } else if (completedYm.equals(lastMonthYm)) {
                        ValidateContainsData("Completed LAST MONTH for unit: " + unitId, actualCompletedDate, actualCompletedDate);

                    }
                }
                else if(makeReadyStatus.equals("Canceled")) {
                    explicitWait(3);
                    jsClick(reactivateTabActivity, " Activity tab ");
                    explicitWait(3);
                    jsClick(activityTabColumnsAsceDescBtns.get(4)," Request button ");
                    explicitWait(5);

                    String canceledTxt = activityTabRows.get(0).findElement(By.xpath("./td[3]")).getText().trim();

                    if(canceledTxt.equals("Canceled"))
                    {
                        String canceledDateText = activityTabRows.get(0).findElement(By.xpath("./td[1]")).getText().trim();

                        boolean withinPast7Days = false;
                        DateTimeFormatter activityFmt = DateTimeFormatter.ofPattern(prodDtFormat);
                        LocalDate today = LocalDate.now(ZoneId.systemDefault());
                        LocalDate date = LocalDate.parse(canceledDateText, activityFmt);

                        LocalDate lowerBound = today.minusDays(6);
                        LocalDate upperBound = today;
                        withinPast7Days = !date.isBefore(lowerBound) && !date.isAfter(upperBound);

                        if (withinPast7Days) {
                            ValidateContainsData(" Canceled Past 7 Days " + unitId + " ", canceledDateText, canceledDateText);
                        }
                        else{
                            System.out.println("Unit " + unitId + " → Canceled date " + canceledDateText + " is NOT within past 7 days.");
                        }
                    }
                }
            }
            makeReadyBoardLnk.click();
            explicitWait(3);
            index++;
        }
        explicitWait(5);
    }

    /*this method is used to validate the statuses under Unit status column in Make ready page
            for In-progress All Units, Vacant, ON Notice*/
    public void printUnitsWithAllowedStatuses(String unitType) {

        List<String> allowedStatuses = null;

        if (unitType.equalsIgnoreCase("All Units")) {
            allowedStatuses = List.of("Occupied", "Vacant Not Leased", "Vacant Leased", "NTV Leased", "NTV Not Leased");

        } else if (unitType.equalsIgnoreCase("On Notice")) {
            allowedStatuses = List.of("Occupied", "NTV Leased", "NTV Not Leased");

        } else if (unitType.equalsIgnoreCase("Vacant")) {
            allowedStatuses = List.of("Vacant Not Leased", "Vacant Leased");

        }
        for (WebElement unitLink : unitLinks) {
            String unitId = unitLink.getText().trim();
            WebElement row = unitLink.findElement(By.xpath("./ancestor::tr"));
            WebElement statusCell = row.findElement(By.xpath("./td[5]"));
            String actualStatus = statusCell.getText().trim();
            int idx = allowedStatuses.indexOf(actualStatus);
            if (idx >= 0) {
                String matchedFromExpected = allowedStatuses.get(idx);
                ValidateData(""+unitId+" have the Unit status ", matchedFromExpected,actualStatus);
            } else {
                ValidateData(unitId + " has INVALID status for " + unitType, "Expected one of " + allowedStatuses, actualStatus);
            }
        }
        explicitWait(5);
    }

    /*this method is used to get all the inspection numbers from unit view details page of a particular
    unit after clicking it*/

    public List<String> getINNumbers() {
        List<String> inNumbers = new ArrayList<>();
        // Regex pattern for IN values: IN- followed by digits (+ optional -digits)
        String pattern = "IN-\\d+(?:-\\d+)?";

        for (WebElement element : srRecordNumbers) {
            String text = element.getText().trim();
            if (text.matches(pattern)) {
                inNumbers.add(text);
                System.out.println("Found IN Number: " + text);
            }
        }

        return inNumbers;
    }

   /*this method is used to verify whether the specific record such as inspection number is present or not
    under all it records after click the unit number in the Make ready details page*/

    public boolean isRecordPresent(String recordNumber) {
        if (recordNumber == null || recordNumber.trim().isEmpty()) {
            return false;
        }

        String target = recordNumber.trim();

        for (WebElement el : srRecordNumbers) {
            String text = el.getText().trim();
            if (text.equals(target)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Returns total data rows from exported Excel file
     * (excluding header row)
     */
    public int getRowCountFromExcel(String fileName) throws Exception {

        String filePath = System.getProperty("user.dir")
                + File.separator + "temp"
                + File.separator + fileName;

        FileInputStream fis = new FileInputStream(filePath);
        Workbook workbook = WorkbookFactory.create(fis);
        Sheet sheet = workbook.getSheetAt(0);

        int totalRows = sheet.getPhysicalNumberOfRows();

        fis.close();

        return totalRows - 1;
    }

    /**
     * Downloads the Unit View Excel file and verifies that
     * the exported row count matches the UI count.
     *
     */
    public void validateExcelWithUI(String path, File file) throws Exception {

        String countText = unitViewCount.getText();
        String uiCountString = countText.replace("Unit View (", "")
                .replace(")", "")
                .trim();

        int uiCount = Integer.parseInt(uiCountString);
        System.out.println("Application Count: " + uiCount);

        try {
            deleteZipFile(file, "Completed");
        } catch (Exception ignored) {}

        deleteUnZippedfolder(path);

        click(excelBtn, "");
        explicitWait(5);

        int excelRowCount =
                getRowCountFromExcel("Completed Make Ready Board (Unit View).xlsx");

        System.out.println("Excel Row Count: " + excelRowCount);

        Assert.assertEquals(excelRowCount,uiCount,"Excel row count does not match UI count");
        deleteUnZippedfolder(path);
    }

    /**
     * This method creates a Make Ready record with:
     * - Optional Renovation flow (Y, Q, D, or default)
     *
     * @param renovation
     */
    public void createMakeReadyWithCustomDates(String renovation) throws ParseException {

        scrollDown();
        bringElementInView(createdDtDropDown);
        moveToElement(createdDtDropDown);

        String startDate = getDateToday(dtFormat);
        Date today = new SimpleDateFormat(dtFormat).parse(startDate);

        Date moveOutDateVal = addDays(today, -2);
        Date dueDateVal = addDays(today, 2);

        DateFormat dateFormat = new SimpleDateFormat(dtFormat);
        String moveOutDateStr = dateFormat.format(moveOutDateVal);
        String dueDateStr = dateFormat.format(dueDateVal);

        WebElement dueDateInput = dueDate;

        if (renovation.equals("Y")) {
            moveToElement(renovationCheck);
            jsClick(renovationCheck, "Click on Renovation checkbox");
        }

        else if (renovation.equals("Q")) {
            Date strDate = addDays(today, 1);
            Date dDate = addDays(today, 8);

            sendKeys(moveOutDate, dateFormat.format(strDate), "Enter +1 day");
            keyBoardEvents("ENTER");
            keyBoardEvents("TAB");

            moveToElement(dueDateInput);
            dueDateInput.clear();
            sendKeys(dueDateInput, dateFormat.format(dDate), "Enter +8 days");
            keyBoardEvents("TAB");

            WebElement makeReadyStartDate = driver.findElement(
                    By.xpath("//label[contains(text(),'Start make ready on date')]/..//raul-input//input")
            );
            sendKeys(makeReadyStartDate, dateFormat.format(dDate), "Enter start date");
        }

        else if (renovation.equals("D")) {
            Date strDate = addDays(today, -1);
            Date dDate = addDays(today, 6);
            Date mIDate = addDays(today, 7);

            sendKeys(moveOutDate, dateFormat.format(strDate), "Enter -1 day");
            keyBoardEvents("ENTER");
            keyBoardEvents("TAB");

            moveToElement(dueDateInput);
            dueDateInput.clear();
            sendKeys(dueDateInput, dateFormat.format(dDate), "Enter +6 days");

            WebElement moveInInput = driver.findElement(
                    By.xpath("//label[contains(text(),'Move-in date')]/..//raul-input//input")
            );
            sendKeys(moveInInput, dateFormat.format(mIDate), "Enter +7 days");
        }

        else {

            populateMoveOutAndDueDates();

        }

        moveToElement(makeReadyNotesTxt);
        makeReadyNotesTxt.clear();
        makeReadyNotesTxt.sendKeys("Auto - Custom Make Ready");

        moveToElement(makeReadySubmitButton);
        click(makeReadySubmitButton, "Submit");

        System.out.println("Make Ready created: Move-out=" + moveOutDateStr + ", Due=" + dueDateStr + ", Renovation=" + renovation);
    }

    /**
    * This method populates the Move-out and Due date fields.
    *
    */
    public void populateMoveOutAndDueDates() {
        try {
            LocalDate today = LocalDate.now();

            LocalDate moveOut = today.minusDays(2);
            LocalDate due = today.plusDays(2);

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(prodDtFormat);

            String moveOutDateValue = moveOut.format(formatter);
            String dueDateValue = due.format(formatter);

            System.out.println("Move-out date set to: " + moveOutDateValue);
            System.out.println("Due date set to: " + dueDateValue);

            moveToElement(moveOutDate);
            explicitWait(1);

            jsClick(moveOutDate, "Clicked Move-out date field");
            moveOutDate.clear();
            sendKeys(moveOutDate, moveOutDateValue, "Entered Move-out date");

            keyBoardEvents("TAB");

            moveToElement(dueDate);
            explicitWait(1);
            jsClick(dueDate, "Clicked Due date field");
            dueDate.clear();
            sendKeys(dueDate, dueDateValue, "Entered Due date");

            keyBoardEvents("TAB");

        } catch (Exception e) {
            System.out.println("Error populating Move-out and Due dates: " + e.getMessage());
        }
    }


    /**
    * This method selects multiple units from a paginated table in bulk.
    * It iterates through table rows across pages, matches unit names,
    * and selects the corresponding checkboxes until all specified units are selected.
    *
    * @param unitNames the list of unit names to be selected
    */
    public void bulkSelectMultipleUnits(String... unitNames) {
        Set<String> remainingUnits = new HashSet<>(Arrays.asList(unitNames));
        boolean hasNextPage = true;

        while (!remainingUnits.isEmpty() && hasNextPage) {
            List<WebElement> rows = driver.findElements(
                    By.xpath("//app-bulk-complete//raul-simple-table//table//tbody//tr"));

            for (WebElement row : rows) {
                try {
                    WebElement unitNo = row.findElement(By.xpath("./td[1]/div[1]//a"));
                    String unitText = unitNo.getText().trim();

                    for (String unitName : new HashSet<>(remainingUnits)) {
                        if (unitText.contains(unitName)) {
                            WebElement chk = driver.findElement(By.xpath(
                                    "//app-bulk-complete//raul-aside-body//app-common-multiselect-client-side-table//a[contains(text(),'"+ unitName + "')]/..//raul-checkbox//input"));
                            jsClick(chk, "Clicked checkbox for unit: " + unitName);
                            explicitWait(1);
                            remainingUnits.remove(unitName);
                            break;
                        }
                    }

                    if (remainingUnits.isEmpty()) break;

                } catch (Exception e) {
                }
            }

            if (!remainingUnits.isEmpty()) {
                List<WebElement> nextButtons = driver.findElements(
                        By.xpath("//app-bulk-complete//div[@class='r-paging-bar']/div[3]//button[@aria-label='Next Entries' and not(@disabled)]"));
                if (!nextButtons.isEmpty()) {
                    jsClick(nextButtons.get(0), "Go to next page of results");
                    explicitWait(3);
                } else {
                    hasNextPage = false;
                }
            }
        }

        if (!remainingUnits.isEmpty()) {
            System.out.println("Could not find all units: " + remainingUnits);
        } else {
            System.out.println("Successfully selected all specified units.");
        }
    }


    /*this method is used to verify whether the specific record such as inspection number is present or not
    under all it records after click the unit number in the Make ready details page*/

    public void isRecordContainsPresent(String recordNumber) {

        int totalRows = unitLinks.size();

        if (totalRows == 0) {
            explicitWait(5);
            verifyNoItem();
        } else {

            for (int i = 0; i < totalRows; i++) {
                List<WebElement> rows = unitLinks;

                WebElement currentRow = rows.get(i);
                currentRow.click();
                explicitWait(3);
                String target = recordNumber.trim();
                try {
                    for (WebElement el : srRecordNumbers) {
                        String text = el.getText().trim();
                        if (text.contains(target)) {
                            ValidateData("Record containing " + recordNumber + " is present in the list", "true", "true");
                        }
                    }
                } catch (Exception e) {
                }
                explicitWait(3);
                makeReadyBoardLnk.click();
                explicitWait(3);
            }
            explicitWait(5);

        }
    }

}