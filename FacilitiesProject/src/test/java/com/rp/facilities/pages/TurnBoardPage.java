package com.rp.facilities.pages;

import com.rp.automation.framework.reports.AtuReports;
import com.rp.facilities.base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;

public class TurnBoardPage extends BasePage {
    SoftAssert softAssert = new SoftAssert();
    public int rowNo;
    public int columnNo;
    public String unitNumber = null;
    public String approvedUnit = null;
    public String srNumber = null;

    public int beforeSize = 0;
    public int afterSize = 0;
    public int beforeAptSize = 0;
    public int afterAptSize = 0;

    @FindBy(xpath = "//*[@name='searchBasic']")
    public WebElement searchByUnitNumberText;

    @FindBy(xpath = "//raul-simple-table//div//table//app-raul-action//button[@id='button-action']//raul-icon")
    public List<WebElement> taskIcon;

    @FindBy(css = "bs-dropdown-container div button")
    public List<WebElement> icons;

    @FindBy(css = "raul-snackbar div.r-snackbar__heading span")
    public WebElement toastMessageContent;

    @FindBy(css = "app-page-header app-raul-action raul-icon")
    public WebElement overFlowDetailsIcon;

    @FindBy(xpath = "//app-turn-board//div//raul-filter-bar//raul-select//label[contains(text(),'Task Status')]/..//div/button")
    public WebElement taskStatusDropDown;

    @FindBy(xpath = "//app-turn-board//div//raul-filter-bar//raul-select//label[contains(text(),'Task Status')]/..//div//div//raul-option//div/div")
    public List<WebElement> taskStatusDropDownOptions;

    @FindBy(xpath = "//app-turn-board//raul-simple-table//div[@class='r-overflow-x-auto']//tbody//tr[1]//div[@title]")
    public List<WebElement> taskStatus;

    @FindBy(xpath = "//app-turn-board//raul-simple-table//div[@class='r-overflow-x-auto']//tbody//tr[1]//a")
    public List<WebElement> taskAsgnStatus;

    @FindBy(xpath = "//app-turn-board//raul-simple-table//div[@class='r-overflow-x-auto']//tbody//tr[1]//span")
    public List<WebElement> taskAptBlkStatus;

    @FindBy(xpath = "(//app-turn-task-general//raul-list-item-subtitle)[3]")
    public WebElement viewTaskDetailsGeneralWorkGroup;

    @FindBy(css = "raul-modal#modalTurnCaddy div.r-modal-footer raul-button:nth-child(2) div button")
    public WebElement completedUnitSubmitButton;

    @FindBy(css = "raul-modal#modalTurnCaddy div.r-modal-body")
    public WebElement completeUnitText;

    @FindBy(xpath = "//app-edit-turn-task-details//raul-list-item-subtitle")
    public WebElement editTaskDetailsTurnTasksTitle;

    @FindBy(xpath = "(//app-page-header//div//raul-button//span/../..//button)[1]")
    public WebElement recoverButton;

    @FindBy(xpath = "//app-turn-board-recover//raul-aside-body//raul-filter-bar//raul-select//label[contains(text(),'Recover')]/..//button")
    public WebElement recoverAptButtonDropDown;

    @FindBy(xpath = "//app-turn-board-recover//raul-aside-body//raul-filter-bar//raul-select//label[contains(text(),'Recover')]/..//raul-option//div/div")
    public List<WebElement> recoverAptButtonDropDownOptions;

    @FindBy(css = "raul-grid-sorter[field='TBRDateCanceled'] button  span:nth-child(1)")
    public WebElement tableDateCanceledSorter;

    @FindBy(css = "raul-grid-sorter[field='TBRApartment'] button")
    public WebElement tableAptDateCanceledSorter;

    @FindBy(xpath = "//button[normalize-space()=\"Schedule Task\"]")
    public WebElement scheduleTask;

    @FindBy(xpath = "//*[text()=' Recover ']/../..//button")
    public WebElement recoverSubmitButton;

    @FindBy(xpath = "(//app-assigned-to-aside-panel//div[contains(@class,'r-aside__dialog')])[6]")
    public WebElement technicianKpiAside;

    @FindBy(css = "app-cancel-turn-unit raul-aside raul-alert div.r-alert__heading")
    public WebElement cancelUnitWarning;

    @FindBy(xpath = "//app-view-turn-task-detail//raul-tab[@id='general-tab']/../../../../../following-sibling::raul-aside-body//raul-list-item//raul-list-item-title[text()='Scheduled date']/../raul-list-item-subtitle")
    public WebElement viewTaskDetailsGeneralTabScheduledDate;

    @FindBy(xpath = "//app-view-turn-task-detail//raul-tab[@id='general-tab']/../../../../../following-sibling::raul-aside-body//raul-list-item//raul-list-item-title[text()='Completed date']/../raul-list-item-subtitle")
    public WebElement viewTaskDetailsGeneralTabCompletedDate;

    @FindBy(xpath = "//app-view-turn-task-detail//raul-tab[@id='general-tab']/../../../../../following-sibling::raul-aside-body//raul-list-item//raul-list-item-title[text()='Approved date']/../raul-list-item-subtitle")
    public WebElement viewTaskDetailsGeneralTabApprovedDate;

    @FindBy(xpath = "//app-view-turn-task-detail//raul-tab[@id='general-tab']/../../../../../following-sibling::raul-aside-body//raul-list-item//raul-list-item-title[text()='Canceled date']/../raul-list-item-subtitle")
    public WebElement viewTaskDetailsGeneralTabCanceledDate;

    @FindBy(css = "app-cancel-turn-unit raul-aside raul-alert div.r-alert__content")
    public WebElement cancelUnitWarningMessage;

    @FindBy(xpath = "//*[@id='unitView']//table/thead/tr/th/span")
    public List<WebElement> turnBoardColoumnTitles;

    @FindBy(xpath = "//button[normalize-space()=\"View Task Details\"]")
    public WebElement viewTaskDetails;

    @FindBy(xpath = "//button[normalize-space()=\"Edit Task Details\"]")
    public WebElement editTaskDetails;

    @FindBy(xpath = "//app-edit-turn-task-details//textarea[@name='notes']")
    public WebElement editTaskDetailsNotes;

    @FindBy(xpath = "//app-edit-turn-task-details//raul-aside-footer//button[@type='submit']")
    public WebElement scheduleTaskSubmitButton;

    @FindBy(xpath = "//app-edit-turn-task-details//app-aside-component-header//div[contains(@class,'r-container')]//p")
    public WebElement scheduleTaskPageHeader;

    @FindBy(xpath = "//app-edit-turn-task-details//raul-aside-body//raul-select//label[contains(text(),'Task Status')]/..//div/button")
    public WebElement scheduleTaskTaskStatusDropdown;

    @FindBy(xpath = "//app-edit-turn-task-details//raul-aside-body//raul-select//label[contains(text(),'Task Status')]/..//div//div//raul-option//div/div")
    public List<WebElement> scheduleTaskTaskStatusDropdownOptions;

    @FindBy(xpath = "(//raul-list-item[.//raul-list-item-title[normalize-space()='Notes']]//raul-list-item-subtitle)[1]")
    public WebElement viewTaskDetailsGeneralTabNotes;

    @FindBy(xpath ="(//button[@id='activity-tab' and @role='tab'])[2]")
    public WebElement viewTaskDetailsActivityTab;

    @FindBy(xpath = "//app-view-turn-task-detail//app-turn-task-activity//raul-simple-table//table/tbody/tr[last()]/td")
    public List<WebElement> viewTaskDetailsActivityLastRow;

    @FindBy(xpath = "(//app-view-turn-task-detail//raul-aside-actions//button)[4]")
    public WebElement viewTaskDetailsCloseButton;

    @FindBy(xpath = "//textarea[@name='notes']")
    public WebElement cancleAptTurnNotes;

    @FindBy(xpath = "//raul-simple-table//tbody//tr/td[3]//div")
    public WebElement recoverDateCanceled;

    @FindBy(xpath = "//app-edit-turn-task-details//raul-aside-body//raul-select//label[contains(text(),'Work Group/Skill')]/..//div/button")
    public WebElement editTaskDetailsWorkGroupDropdown;

    @FindBy(xpath = "//app-edit-turn-task-details//label[normalize-space()='Scheduled date']/following-sibling::raul-date-picker//input")
    public WebElement editTaskDetailsScheduledDate;

    @FindBy(xpath = "//app-edit-turn-task-details//label[normalize-space()='Completed date']/following-sibling::raul-date-picker//input")
    public WebElement editTaskDetailsCompletedDate;

    @FindBy(xpath = "//app-edit-turn-task-details//label[normalize-space()='Approved date']/following-sibling::raul-date-picker//input")
    public WebElement editTaskDetailsApprovedDate;

    @FindBy(xpath = "//app-edit-turn-task-details//label[normalize-space()='Canceled date']/following-sibling::raul-date-picker//input")
    public WebElement editTaskDetailsCancledDate;

    @FindBy(xpath = "//app-edit-turn-task-details//raul-aside-body//raul-select//label[contains(text(),'Work Group/Skill')]/..//div//div//raul-option//div/div")
    public List<WebElement> editTaskDetailsWorkGroupDropdownOptions;

    @FindBy(xpath = "//app-edit-turn-task-details//raul-aside-body//raul-select//label[contains(text(),'Technician')]/..//div/button")
    public WebElement editTaskDetailsTechnicianDropdown;

    @FindBy(xpath = "//app-edit-turn-task-details//raul-aside-body//raul-select//label[contains(text(),'Technician')]/..//div//div//raul-option//div/div")
    public List<WebElement> editTaskDetailsTechnicianDropdownOptions;

    @FindBy(css = "app-cancel-turn-unit raul-aside raul-select button")
    public WebElement reasonCanceledDropDown;

    @FindBy(xpath = "//app-view-turn-task-detail//raul-status//div[@title]")
    public WebElement viewTaskDetailsGeneralTabTitle;

    @FindBy(css = "app-cancel-turn-unit raul-aside raul-select raul-option div div")
    public List<WebElement> reasonCanceledDropDownOptions;

    @FindBy(css = "app-cancel-turn-unit raul-aside raul-aside-footer raul-button:nth-child(2) button")
    public WebElement cancelUnitTurnSubmitButton;

    @FindBy(css = "app-turn-board > app-add-related-requests raul-select[label='Service category *'] button")
    public WebElement serviceCategoryDropDown;

    @FindBy(css = "app-turn-board > app-add-related-requests raul-select[label='Service category *'] raul-option div div")
    public List<WebElement> serviceCategoryDropDownOptions;

    @FindBy(css = "app-turn-board > app-add-related-requests raul-select[label='Item *'] button")
    public WebElement itemsDropDown;

    @FindBy(css = "app-turn-board > app-add-related-requests raul-select[label='Item *'] raul-option div div")
    public List<WebElement> itemsDropDownOptions;

    @FindBy(xpath = "//app-turn-board// app-add-related-requests//*[contains(text(),'Service issue *')]/../..//button")
    public WebElement serviceIssueDropDown;

    @FindBy(xpath = "//app-turn-board// app-add-related-requests//*[contains(text(),'Service issue *')]/../..//raul-option//div//div")
    public List<WebElement> serviceIssueDropDownOptions;

    @FindBy(xpath = "(//app-view-turn-task-detail//raul-aside-actions//button)[1]")
    public WebElement viewTaskDetailsGeneralCloseButton;

    @FindBy(css = "app-turn-board > app-add-related-requests raul-select[label='Priority *'] button")
    public WebElement priorityDropDown;

    @FindBy(css = "app-turn-board > app-add-related-requests raul-select[label='Priority *'] raul-option div div")
    public List<WebElement> priorityDropDownOptions;

    @FindBy(css = "app-turn-board > app-add-related-requests raul-aside-footer raul-button:nth-child(3) button")
    public WebElement addRelatedRequestSubmitButton;

    @FindBy(css = "app-turn-board > app-add-related-requests raul-list-item raul-list-item-subtitle")
    public WebElement serviceRequestNumberText;

    @FindBy(css = "app-turn-board raul-filter-bar raul-button button")
    public WebElement bulkActionButton;

    @FindBy(css = "app-turn-board-bulk-action raul-aside-body raul-select[label='Task(s) *'] button")
    public WebElement taskDropDown;

    @FindBy(css = "app-turn-board-bulk-action raul-aside-body raul-select[label='Action'] button")
    public WebElement bulkActionDropDown;

    @FindBy(css = "app-turn-board-bulk-action raul-aside-body raul-select[label='Action'] raul-option div div")
    public List<WebElement> bulkActionDropDownOptions;

    @FindBy(css = "app-turn-board-bulk-action raul-aside-body raul-select[label='"+group+"'] button")
    public WebElement bulkActionWgpDropDown;

    @FindBy(css = "app-turn-board-bulk-action raul-aside-body raul-select[label='"+group+"'] raul-option div div")
    public List<WebElement> bulkActionWgpDropDownOptions;

    @FindBy(css = "app-turn-board-bulk-action raul-aside-body raul-select[label='Technician'] button")
    public WebElement bulkActionTechDropDown;

    @FindBy(css = "app-turn-board-bulk-action raul-aside-body raul-select[label='Technician'] raul-option div div")
    public List<WebElement> bulkActionTechDropDownOptions;

    @FindBy(css = "app-turn-board-bulk-action raul-aside-body raul-select[label='By'] button")
    public WebElement bulkActionByDropDown;

    @FindBy(css = "app-turn-board-bulk-action raul-aside-body raul-select[label='By'] raul-option div div")
    public List<WebElement> bulkActionByDropDownOptions;

    @FindBy(css = "app-turn-board-bulk-action raul-aside-body raul-select[label='Task(s) *'] raul-option div div[title]")
    public List<WebElement> taskDropDownSelectAll;

    @FindBy(css = "app-turn-board-bulk-action raul-aside-footer raul-button:nth-child(2) button")
    public WebElement bulkActionApproveButton;

    @FindBy(xpath = "//app-turn-board-bulk-action//app-common-server-side-table//table//tbody//tr[1]//td[1]//div")
    public WebElement firstUnitText;

    @FindBy(xpath = "//app-turn-board-bulk-action//app-common-server-side-table//table//tbody//tr//td[1]//div/text()")
    public List<WebElement> first5UnitText;

    @FindBy(css = "app-turn-board-bulk-action app-common-server-side-table table tbody tr:nth-child(1) td raul-checkbox input")
    public WebElement firstUnitCheckBox;

    @FindBy(css = "app-turn-board-bulk-action app-common-server-side-table table thead raul-checkbox input")
    public WebElement selectAllUnitCheckBox;

    @FindBy(css = "app-turn-board raul-toggle-pane raul-simple-table > table tr:nth-child(1) td a:nth-child(1)")
    public WebElement unitLnk;

    @FindBy(xpath = "//app-turn-board-details//div//a[text()=' Add Service Request ']")
    public WebElement addUnitSRLnk;

    @FindBy(xpath = "//app-turn-board-apt-general//div//a[text()=' Add Service Request ']")
    public WebElement addAptSRLnk;

    @FindBy(css = "app-turn-board raul-toggle-pane raul-simple-table > table tr:nth-child(1) li:nth-child(1)")
    public WebElement locationLnk;

    @FindBy(css = "#apartmentView-toggle")
    public WebElement aptBtn;

    @FindBy(xpath = "(//*[@id='unitView']//table//tr[td[count(preceding-sibling::td)=count(//table//th[normalize-space()='Assigned To']/preceding-sibling::th)]]//span)[1]")
    public WebElement unitViewTileWorkGroupLable;

    /**
     * WebElements for Add Related request
     */

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-select//label[contains(text(),'Service category')]/..//button")
    public WebElement addSRCtgDropDown;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-select//label[contains(text(),'Service category')]/..//raul-option//div/div")
    public List<WebElement> addSRCtgDropDownOptions;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-select//label[contains(text(),'Location of problem')]/..//button")
    public WebElement addSRLocationDropDown;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-select//label[contains(text(),'Location of problem')]/..//raul-option//div/div")
    public List<WebElement> addSRLocationDropDownOptions;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-select//label[contains(text(),'Item')]/..//button")
    public WebElement addSRItemDropDown;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-select//label[contains(text(),'Item')]/..//raul-option//div/div")
    public List<WebElement> addSRItemDropDownOptions;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-select//label[contains(text(),'Issue')]/..//button")
    public WebElement addSRIssueDropDown;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-select//label[contains(text(),'Issue')]/..//raul-option//div/div")
    public List<WebElement> addSRIssueDropDownOptions;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-select//label[contains(text(),'Work group')]/..//button")
    public WebElement addSRWgpDropDown;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-select//label[contains(text(),'Work group')]/..//raul-option//div/div")
    public List<WebElement> addSRWgpDropDownOptions;

    @FindBy(xpath = "//app-make-ready-add-service-request//*[contains(text(),'Priority')]/../..//raul-select//button")
    public WebElement addSRPriorityDropDown;

    @FindBy(xpath = "//app-make-ready-add-service-request//*[contains(text(),'Priority')]/../..//raul-select//button//following-sibling::div//raul-option")
    public List<WebElement> addSRPriorityDropDownOptions;

    @FindBy(xpath = "//app-make-ready-add-service-request//*[contains(text(),'Technician')]/../..//raul-select//button")
    public WebElement addSRTechnicianDropDown;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-select//label[contains(text(),'Technician')]/..//raul-option//div/div")
    public List<WebElement> addSRTechnicianDropDownOptions;

    @FindBy(xpath = "//app-make-ready-add-service-request//raul-input//label[contains(text(),'Estimated completion time')]/..//input")
    public WebElement addSREstimationTxt;

    @FindBy(css = "app-make-ready-add-service-request raul-aside-footer raul-button:nth-child(2) button")
    public WebElement addSRSubmitBtn;

    @FindBy(xpath = "(//app-turn-board-details//div//a[text()=' Add Service Request ']/../../..//app-common-client-side-table)[2]//tr//td[1]//a")
    public List<WebElement> addSRCount;

    @FindBy(xpath = "(//app-turn-board-apt-general//div//a[text()=' Add Service Request ']/../../..//app-common-client-side-table)[2]//tr//td[1]//a")
    public List<WebElement> addAptSRCount;

    @FindBy(css = "raul-breadcrumbs raul-breadcrumb a")
    public WebElement turnBoardLnk;

    @FindBy(xpath = "//raul-tab[@id='approved-tab'] /button")
    public WebElement approvedTab;
    @FindBy(xpath = "//app-turn-board //raul-filter-bar //raul-toggles //button[@id='unitView-toggle']")
    public WebElement unitViewToggle;
    @FindBy(xpath = "//app-turn-board //raul-filter-bar //raul-toggles //button[@id='apartmentView-toggle']")
    public WebElement apartmentViewToggle;
    @FindBy(xpath = "(//table//tbody//tr/td[1])[1]//a[1]")
    public WebElement row1UnitNumber;
    @FindBy(xpath = "//app-turn-board//raul-toggle-pane //raul-container-title")
    public WebElement unitCounts;
    @FindBy(xpath = "(//app-turn-board//raul-filter-bar//*[text() = 'Semester'])[1]/..//div/button")
    public WebElement semesterDropDown;
    @FindBy(xpath = "(//app-turn-board//raul-filter-bar//*[text() = 'Semester'])[1]/..//div//div//raul-option//div/div")
    public List<WebElement> semesterDropDownOptions;
    @FindBy(xpath = "(//app-turn-board//raul-filter-bar//*[text() = 'Search By:'])[1]/..//div/button")
    public WebElement searchByDropDown;
    @FindBy(xpath = "(//app-turn-board//raul-filter-bar//*[text() = 'Search By:'])[1]/..//div//div//raul-option//div/div")
    public List<WebElement> searchByDropDownOptions;
    @FindBy(xpath = "//raul-tab[@id='active-tab'] /button")
    public WebElement activeTab;

    @FindBy(css = "app-page-header app-raul-action button")
    public WebElement tbDropdownToggle;

    @FindBy(xpath = "//button[@title='Make default page']")
    public WebElement makeTbDefaultPage;
    @FindBy(css = "app-turn-board raul-toggle-pane raul-simple-table > table tr:nth-child(1) td ul li:nth-child(1)")
    public WebElement aptLocation;

    @FindBy(css = "app-turn-board raul-toggle-pane raul-simple-table > table tr:nth-child(1) td div div a:nth-child(1)")
    public WebElement aptUnit;

    @FindBy(xpath = "(//app-turn-board/app-turn-board-recover//raul-select//*[text() = 'Semester'])[1]/..//div/button")
    public WebElement semesterRecoverDropDown;
    @FindBy(xpath = "(//app-turn-board/app-turn-board-recover//raul-select//*[text() = 'Semester'])[1]/..//div//div//raul-option//div/div")
    public List<WebElement> semesterRecoverDropDownOptions;
    @FindBy (xpath = "//app-turn-board//div[@class='table-scrolled r-inline-block r-w-full']//thead//span")
    public List<WebElement> tableHeaders;
    @FindBy(xpath = "//raul-aside//raul-input[@class='hydrated']//div[@class='r-form-element__error'][normalize-space()='This field is required']")
    public WebElement asidePanelScheduleDateError;
    @FindBy(xpath = "//app-turn-board//div[@class='table-scrolled r-inline-block r-w-full']//ancestor::table//tbody/tr")
    List<WebElement> allRows;
    @FindBy(xpath = "//raul-aside-title[text()='Schedule Inspection']/ancestor::div[@class='r-aside__dialog']//raul-aside-footer//raul-button//span[text()=' Cancel ']")
    public WebElement scheduleInspectionAsideCancelBtn;
    @FindBy(xpath = "//raul-aside-title[text()='Schedule Inspection']/ancestor::div[@class='r-aside__dialog']//raul-aside-footer//raul-button//span[text()=' Save ']")
    public WebElement scheduleInspectionAsideSAVEBtn;
    @FindBy(xpath = "//raul-aside-title[text()='Schedule Inspection']/ancestor::div[@class='r-aside__dialog']//input")
    public WebElement scheduleInspectionScheduledDate;
    @FindBy(xpath = "//raul-aside-title[text()='Schedule Inspection']/ancestor::div[@class='r-aside__dialog']//p")
    public WebElement scheduleInspectionAsidePanelHeaderUnitNumber;

    @FindBy(xpath ="//app-turn-board-move-out-inspection-details//div[@title='Scheduled']/ancestor::div[@class='r-aside__dialog']//app-aside-component-header//p")
    public WebElement inspectionScheduleTaskPageHeader;

    @FindBy(xpath="//app-turn-board-move-out-inspection-details//div[@title='Scheduled']/ancestor::div[@class='r-aside__dialog']//app-tab-general//raul-list-item-title[text()='Scheduled date']/following-sibling::raul-list-item-subtitle")
    public WebElement getViewInspectionTaskDetailsGeneralTabScheduledDate;

    @FindBy(xpath="//app-turn-board-move-out-inspection-details//div[@title='Scheduled']/ancestor::div[@class='r-aside__dialog']//app-tab-general//p")
    public WebElement getViewInspectionTaskDetailsNotes;

    @FindBy(xpath="//app-turn-board-move-out-inspection-details//div[@title='Scheduled']/ancestor::div[@class='r-aside__dialog']//raul-aside-footer//button")
    public WebElement btnCloseInTaskDetailsGeneralTabScheduledDate;

    @FindBy(xpath="//app-turn-board-edit-schedule//raul-aside-title[text()='Edit Schedule' and not(ancestor::app-apartment-task-detail)  and not(ancestor::app-turn-board-move-out-inspection-details)]")
    public WebElement editScheduleAsidePanelHeader;

    @FindBy(xpath="//app-turn-board-edit-schedule//raul-aside-body//input[@type='text' and not(ancestor::app-apartment-task-detail)  and not(ancestor::app-turn-board-move-out-inspection-details)]")
    public WebElement editScheduleInspectionAsidePanelScheduledDate;

    @FindBy(xpath="//app-turn-board-edit-schedule//raul-aside-body//textarea[@maxlength='255' and not(ancestor::app-apartment-task-detail)  and not(ancestor::app-turn-board-move-out-inspection-details)]")
    public WebElement editScheduleInspectionAsidePanelComment;


    @FindBy(xpath="//app-turn-board-edit-schedule//raul-aside-footer//button[@type='submit' and not(ancestor::app-apartment-task-detail)  and not(ancestor::app-turn-board-move-out-inspection-details)]")
    public WebElement editScheduleAsidePanelSaveBtn;

    @FindBy(xpath="//raul-aside-title[text()='Schedule Inspection']/ancestor::div[@class='r-aside__dialog']//textarea")
    public WebElement scheduleInspectionAsidePanelCommentNotes;

    String statusType = "//app-turn-board//div[@class='table-scrolled r-inline-block r-w-full']//span[text()='PLACEHOLDER1']/ancestor::table//tbody/tr/td[PLACEHOLDER2]//div[@title='PLACEHOLDER3']";
    String unitNo ="(//table//tbody//tr/td[1])[PLACEHOLDERINDEX]//a[1]";
    String actionBtn = "//app-turn-board//div[@class='table-scrolled r-inline-block r-w-full']//ancestor::table//tbody/tr/td[PLACEHOLDERCOLUMN]//button";


    public String season="Academic Year 2025";
    public void Wait() {
        explicitWait(5);
    }

    /**
     * Select the Max Rows per Page
     */
    public void selectMaxRowsPerPage() {
        // id="rowsPerPage"
        scrollToBottomOfPage();
        String selectXpath = "//app-root//raul-paging-bar//select";
        WebElement rowsSelect = driver.findElement(By.xpath(selectXpath));

        bringElementInView(rowsSelect);

        Select rSelect = new Select(rowsSelect);
        rSelect.selectByIndex(rSelect.getOptions().size() - 1);
        scrollToTopOfPage();
        explicitWait(1);
    }

    /**
     * this method is used to select the Particular dropdown value
     *
     * @param text
     */
    public void selectScheduled(String text) {
        selectDropDown(taskStatusDropDown, taskStatusDropDownOptions, text);
        explicitWait(3);
    }

    /**
     * this method is used to get the Row /Col no of specific Scheduled/unscheduled
     */

    public void validateDynamicTable() {

        //WebElement rightArrow=driver.findElement(By.xpath("//raul-paging-bar//*[@icon='arrow-right-v']"));

        List<WebElement> number = driver.findElements(By.cssSelector("app-turn-board raul-simple-table div.r-overflow-x-auto tbody tr"));
        boolean flag = false;
        System.out.println("print" + number.size());
        for (int i = number.size() - 1; i < number.size(); i--) {
            for (int j = 2; j < 7; j++) {
                try {
                    System.out.println("i" + i);
                    System.out.println("loop iJ" + j);
                    //flag = driver.findElement(By.xpath("//app-turn-board//raul-simple-table//div[@class='r-overflow-x-auto']//tbody//tr[" + i + "]//td[" + j + "]//div[@title='Unscheduled' or @title='Scheduled']")).isDisplayed();
                    flag = driver.findElement(By.xpath("//app-turn-board//raul-simple-table//div[@class='r-overflow-x-auto']//tbody//tr[" + i + "]//td[" + j + "]//div[@title='Unscheduled']")).isDisplayed();

                    rowNo = i;
                    columnNo = j;
                    System.out.println("row" + rowNo);
                    System.out.println("ColNo" + columnNo);
                    break;
                } catch (Exception e) {

                }
            }
            if (flag)
                break;
        }

        //this is used to get the unit number
        WebElement unit = driver.findElement(By.xpath("(//app-turn-board//raul-simple-table//tbody//tr[" + rowNo + "]//div//a)[1]"));
        unitNumber = unit.getText();

    }

    public void clickTab() {
        keyBoardEvents("TAB");
    }

    /**
     * this method is used to click OverFlow icon to the specified cell
     */
    public void clickOverFlow() {

        explicitWait(3);
        //Click on OverFlow icon
        WebElement icon = driver.findElement(By.xpath("//app-turn-board//raul-simple-table//div[@class='r-overflow-x-auto']//tbody//tr[1]//td[" + columnNo + "]//div[@title='Unscheduled']/../../../../..//app-raul-action//raul-icon//i"));
        moveToElement(icon);
        icon.click();
        explicitWait(3);
    }

    /**
     * this method is used to click onOverFlow unit
     */
    public void clickOverFlowOnUnit() {
        explicitWait(3);
        //Click on OverFlow icon
        WebElement icon = driver.findElement(By.xpath("(//app-turn-board//raul-simple-table//tbody//tr[1]//div//a)[1]/../..//app-raul-action//raul-icon//i"));
        moveToElement(icon);
        icon.click();
        explicitWait(3);
    }

    /**
     * this method is used to click the unit number
     */
    public void ClickUnit() {
        explicitWait(3);
        WebElement icon = driver.findElement(By.xpath("(//app-turn-board//raul-simple-table//tbody//tr[1]//div//a)[1]"));
        moveToElement(icon);
        icon.click();
        explicitWait(3);
    }

    /**
     * This method is used to select the overflow icon options
     *
     * @param text-Complete/approve/cancel
     */
    public void selectAction(String text) {
        for (int i = 0; i < icons.size(); i++) {
            String dropDownOption = icons.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(icons.get(i), "");
                break;
            }
        }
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
     * this method is used to search the Unit
     */
    public void searchUnit() {
        explicitWait(3);
        searchByUnitNumberText.clear();
        sendKeys(searchByUnitNumberText, unitNumber, "enter the unit Number");
        explicitWait(5);
    }

    /**
     * this method is used to verify the status of a Column w.r.to Unit
     *
     * @param status
     * @param status1
     */
    public void verifyFieldValues(String status, String status1) {
        explicitWait(5);
        WebElement sts = driver.findElement(By.xpath("//app-turn-board//raul-simple-table//div[@class='r-overflow-x-auto']//tbody//tr[1]//td[" + columnNo + "]//div[@title]"));
        moveToElement(sts);
        ValidateData("Verify the status", sts.getText(), status);

        WebElement sts1 = driver.findElement(By.xpath("//app-turn-board//raul-simple-table//div[@class='r-overflow-x-auto']//tbody//tr[1]//td[" + columnNo + "]//div[@title]/../../../../../..//ul//li[2]//span"));
        try {
            ValidateContainsData("Verify the status", sts1.getText(), status1 + " " + getUSDateToday("MMM dd yyyy"));
        }catch(Exception ex)
        {
            ValidateContainsData("Verify the status", sts1.getText(), status1 + " " + getDateToday("MMM dd yyyy"));
        }
    }

    /**
     * This method is used to search a Unit by passing the unit number as parameter
     *
     * @param unitNo
     */
    public void searchUnitWithParam(String unitNo) {
        explicitWait(3);
        searchByUnitNumberText.clear();
        sendKeys(searchByUnitNumberText, unitNo, "Enter the unit number");
        explicitWait(5);
    }

    /**
     * this method is used to get the unit with all the columns as Unique
     */
    public void unitNumber() {

        WebElement rightArrow = driver.findElement(By.xpath("//raul-paging-bar//*[@icon='arrow-right-v']"));

        List<WebElement> number = driver.findElements(By.cssSelector("app-turn-board raul-simple-table div.r-overflow-x-auto tbody tr"));
        System.out.println("test" + number.size());
        boolean flag1 = false;
        boolean flag2 = false;
        boolean flag3 = false;
        boolean flag4 = false;
        boolean flag5 = false;
        for (int i = number.size() - 1; i < number.size(); i--) {

            try {
                flag1 = driver.findElement(By.xpath("//app-turn-board//raul-simple-table//div[@class='r-overflow-x-auto']//tbody//tr[" + i + "]//td[2]//div[@title='Unscheduled' or @title='Scheduled']")).isDisplayed();
                flag2 = driver.findElement(By.xpath("//app-turn-board//raul-simple-table//div[@class='r-overflow-x-auto']//tbody//tr[" + i + "]//td[3]//div[@title='Unscheduled' or @title='Scheduled']")).isDisplayed();
                flag3 = driver.findElement(By.xpath("//app-turn-board//raul-simple-table//div[@class='r-overflow-x-auto']//tbody//tr[" + i + "]//td[4]//div[@title='Unscheduled' or @title='Scheduled']")).isDisplayed();
                flag4 = driver.findElement(By.xpath("//app-turn-board//raul-simple-table//div[@class='r-overflow-x-auto']//tbody//tr[" + i + "]//td[5]//div[@title='Unscheduled' or @title='Scheduled']")).isDisplayed();
                flag5 = driver.findElement(By.xpath("//app-turn-board//raul-simple-table//div[@class='r-overflow-x-auto']//tbody//tr[" + i + "]//td[6]//div[@title='Unscheduled' or @title='Scheduled']")).isDisplayed();
                if (flag1 & flag2 & flag3 & flag4 & flag5) {

                    rowNo = i;

                    System.out.println("row" + rowNo);

                    break;
                }
            } catch (Exception e) {

            }
        }

        //this is used to get the unit number
        WebElement unit = driver.findElement(By.xpath("(//app-turn-board//raul-simple-table//tbody//tr[" + rowNo + "]//div//a)[1]"));
        unitNumber = unit.getText();
        System.out.println("nou" + unitNumber);

    }

    /**
     * this method is used to verify the message when we complete /Approve the unit
     *
     * @param message
     */
    public void verifyPopUp(String message) {
        ValidateData("verify the warning message", completeUnitText.getText().trim(), message.trim());
        click(completedUnitSubmitButton, "");
    }

    /**
     * this method is used to verify the status of the single unit when we make action like Complete/Approve
     *
     * @param status -complete Approve, Approved etc..
     */
    public void verifyStatus(String status) {
        explicitWait(5);
        for (int i = 1; i < taskStatus.size(); i++) {
            ValidateData("Verify the status", taskStatus.get(i).getText(), status);
        }

    }

    public void verifyAptStatus(String status) {
        explicitWait(5);
        List<WebElement> taskAptStatus = driver.findElements(By.xpath("//app-turn-board//raul-simple-table//div[@class='r-overflow-x-auto']//tbody//tr[4]//div//span"));
        for (int i = 1; i < taskAptStatus.size(); i++) {
            ValidateData("Verify the status", taskAptStatus.get(i).getText(), status);
        }

    }

    /**
     * This method fetches multiple unit numbers where all Turn Tasks
     * are either Unscheduled or Scheduled.
     *
     * @param requiredCount
     * @return
     */
    public List<String> getMultipleUnitNumbers(int requiredCount) {

        List<String> unitNumbers = new ArrayList<>();

        List<WebElement> rows = driver.findElements(
                By.cssSelector("app-turn-board raul-simple-table div.r-overflow-x-auto tbody tr")
        );

        System.out.println("Total rows found: " + rows.size());

        for (int i = rows.size(); i >= 1; i--) {

            try {
                boolean flag1 = driver.findElement(By.xpath("//app-turn-board//raul-simple-table//tbody//tr[" + i + "]//td[2]//div[@title='Unscheduled' or @title='Scheduled']")).isDisplayed();

                boolean flag2 = driver.findElement(By.xpath("//app-turn-board//raul-simple-table//tbody//tr[" + i + "]//td[3]//div[@title='Unscheduled' or @title='Scheduled']")).isDisplayed();

                boolean flag3 = driver.findElement(By.xpath("//app-turn-board//raul-simple-table//tbody//tr[" + i + "]//td[4]//div[@title='Unscheduled' or @title='Scheduled']")).isDisplayed();

                boolean flag4 = driver.findElement(By.xpath("//app-turn-board//raul-simple-table//tbody//tr[" + i + "]//td[5]//div[@title='Unscheduled' or @title='Scheduled']")).isDisplayed();

                boolean flag5 = driver.findElement(By.xpath("//app-turn-board//raul-simple-table//tbody//tr[" + i + "]//td[6]//div[@title='Unscheduled' or @title='Scheduled']")).isDisplayed();

                if (flag1 && flag2 && flag3 && flag4 && flag5) {

                    WebElement unit = driver.findElement(By.xpath("(//app-turn-board//raul-simple-table//tbody//tr[" + i + "]//div//a)[1]"));

                    String unitNo = unit.getText().trim();
                    unitNumbers.add(unitNo);

                    System.out.println("Captured unit: " + unitNo);

                    if (unitNumbers.size() == requiredCount) {
                        break;
                    }
                }

            } catch (Exception e) {

            }
        }
        return unitNumbers;
    }

    /**
     * this method is used to select the dropdown values
     *
     * @param text-Scheduled,Unscheduled
     */

    public void selectStatus(String text) {
        for (int i = 0; i < taskStatusDropDownOptions.size(); i++) {
            String dropDownOption = taskStatusDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                jsClick(taskStatusDropDownOptions.get(i), "");
                explicitWait(2);
                break;
            }
        }
    }

    /**
     * this method is used to Cancel the Unit Turn [aside page]
     *
     * @param reason
     */
    public void cancelUnit(String reason) {
        explicitWait(3);
        String heading = cancelUnitWarning.getText();
        String message = cancelUnitWarningMessage.getText();
        System.out.println("ead" + heading);
        System.out.println("out" + message);
        String warning = heading + message;
        ValidateContainsData("Verify the Warning message in The Cancel Unit Turn", warning, "Do you want to Cancel all tasks?" +
                "All Unscheduled, Scheduled and Completed - Approve turn tasks");
        //for this unit will be marked as Canceled if you submit this form.
        selectDropDown(reasonCanceledDropDown, reasonCanceledDropDownOptions, reason);
        click(cancelUnitTurnSubmitButton, "Click on Submit button in Cancel Unit Turn aside popup");

    }

    /**
     * this method is used to Cancel the Unit Turn [aside page]
     *
     * @param reason
     */
    public void cancelAptUnit(String reason) {
        explicitWait(3);
        String heading = cancelUnitWarning.getText();
        String message = cancelUnitWarningMessage.getText();
        System.out.println("ead" + heading);
        System.out.println("out" + message);
        String warning = heading + message;
        ValidateContainsData("Verify the Warning message in The Cancel Unit Turn", warning, "Do you want to Cancel all tasks?" +
                "All Unscheduled, Scheduled and Completed - Approve turn tasks for the apartment AND its units will be marked as Canceled if you submit this form.");
        //for this unit will be marked as Canceled if you submit this form.
        selectDropDown(reasonCanceledDropDown, reasonCanceledDropDownOptions, reason);
        click(cancelUnitTurnSubmitButton, "Click on Submit button in Cancel Unit Turn aside popup");

    }

    public void Recover() {
        explicitWait(5);
        scrollToTopOfPage();
        explicitWait(5);
        moveToElement(recoverButton);
        click(recoverButton, "Click on Recover Button");
        explicitWait(10);
        // waitForPageElement(tableDateCanceledSorter, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        jsClick(tableDateCanceledSorter, "Sorting");
        jsClick(tableDateCanceledSorter, "Sorting");
        explicitWait(3);
        WebElement chk = driver.findElement(By.xpath("//*[text()='" + " " + unitNumber + " " + "']//raul-checkbox//input"));
        explicitWait(3);
        jsClick(chk, "");
        click(recoverSubmitButton, "");

    }


    public void RecoverApt() {
        explicitWait(5);
        scrollToTopOfPage();
        explicitWait(5);
        moveToElement(recoverButton);
        click(recoverButton, "Click on Recover Button");
        explicitWait(2);
        jsClick(recoverButton, "Click on Recover Button");
        explicitWait(10);
        // waitForPageElement(tableDateCanceledSorter, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        selectDropDown(recoverAptButtonDropDown, recoverAptButtonDropDownOptions, "Apartment");
        selectRecoverSemester(season);
        selectMaxRowsPerPage("//app-turn-board-recover//raul-aside-body//raul-paging-bar//select");
        explicitWait(3);
        WebElement chk = driver.findElement(By.xpath("//*[text()='" + " " + unitNumber + " " + "']//raul-checkbox//input"));
        explicitWait(3);
        jsClick(chk, "");
        click(recoverSubmitButton, "");

    }

    /**
     * This method recovers multiple canceled apartment turns
     * by selecting multiple units and submitting the Recover action.
     *
     * @param unitNumbers
     */
    public void RecoverMultipleUnits(String... unitNumbers) {

        explicitWait(5);
        scrollToTopOfPage();
        explicitWait(5);

        moveToElement(recoverButton);
        click(recoverButton, "Click on Recover Button");
        explicitWait(10);

        click(tableDateCanceledSorter, "Sorting");
        click(tableDateCanceledSorter, "Sorting");
        explicitWait(3);

        for (String unit : unitNumbers) {

            WebElement chk = driver.findElement(By.xpath("//*[text()=' " + unit + " ']//raul-checkbox//input"));

            moveToElement(chk);
            explicitWait(2);
            jsClick(chk, "Select unit: " + unit);

            ValidateContainsData("Validate Date canceled for unit " + unit,"true",String.valueOf(!recoverDateCanceled.getText().trim().isEmpty()));
        }

        click(recoverSubmitButton, "Click Recover Submit");
    }


    public String AddRelatedRequest(String service, String item, String serviceIssue) {
        waitForPageElement(serviceCategoryDropDown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        srNumber = serviceRequestNumberText.getText();
        explicitWait(2);
        selectDropDown(serviceCategoryDropDown, serviceCategoryDropDownOptions, service);
        explicitWait(2);
        selectDropDown(itemsDropDown, itemsDropDownOptions, item);
        explicitWait(2);

        selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, serviceIssue);
        explicitWait(3);
        click(addRelatedRequestSubmitButton, "click on Add Submit button");
        return srNumber;
    }

    /**
     * this method is used to validate the SR number placed under unit
     *
     * @param actualValue
     */
    public void validateSRTable(String actualValue) {
        scrollToBottomOfPage();
        explicitWait(2);
        WebElement arrow = driver.findElement(By.xpath(("(//div[@class='r-paging-bar']//*[@icon='arrow-right-v'])[2]")));
        WebElement ele = driver.findElement(By.xpath("(//app-common-client-side-table//raul-paging-bar)[2]"));
        int value = Integer.parseInt(ele.getAttribute("total-rows"));
        System.out.println("value" + value);
        for (int i = 0; i < value; i++) {
            explicitWait(2);
            List<WebElement> rows = driver.findElements(By.xpath("(//app-turn-board-details//app-common-client-side-table//raul-simple-table)[2]//table//tr//td[1]"));
            for (int j = 0; j < rows.size(); j++) {
                ValidateContainsData("Validate the Grid Values", getText(rows.get(j)), actualValue);
            }
            arrow = driver.findElement(By.xpath(("(//div[@class='r-paging-bar']//*[@icon='arrow-right-v'])[2]")));
            moveToElement(arrow);
            jsClick(arrow, "");
        }
    }

    /**
     * This method is used to recover multiple Apartments
     *
     * @param unitNumbers
     */
    public void recoverMultipleApts(String... unitNumbers) {

        explicitWait(5);
        scrollToTopOfPage();
        explicitWait(5);

        moveToElement(recoverButton);
        click(recoverButton, "Click on Recover Button");
        explicitWait(2);
        jsClick(recoverButton, "Click on Recover Button");
        explicitWait(10);

        selectDropDown(recoverAptButtonDropDown, recoverAptButtonDropDownOptions, "Apartment");
        selectRecoverSemester(season);
        selectMaxRowsPerPage("//app-turn-board-recover//raul-aside-body//raul-paging-bar//select");
        explicitWait(3);

        for (String unitNo : unitNumbers) {
            WebElement chk = driver.findElement(By.xpath("//*[text()=' " + unitNo + " ']//raul-checkbox//input"));
            explicitWait(2);
            jsClick(chk, "Select unit checkbox : " + unitNo);
        }
        click(recoverSubmitButton, "Click Recover button");
    }

    /**
     * this method is used to Approve the single unit
     */
    public void singleBulkApproveUnit() {
        click(bulkActionButton, "Click on Bulk Action Button");
        waitForPageElement(taskDropDown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "Task dropdown");
        explicitWait(2);
        selectDropDown(bulkActionDropDown, bulkActionDropDownOptions, "Bulk Approve Units");
        String approvedUnit = firstUnitText.getText();
        explicitWait(2);
        moveToElement(firstUnitCheckBox);
        jsClick(firstUnitCheckBox, "click on First Unit checkbox");
        click(bulkActionApproveButton, "click on Approve button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        ValidateContainsData("Verify the warning toast message", getText(toastMessageContent), "Success - Unit Turn Approved");
        explicitWait(2);
        sendKeys(searchByUnitNumberText, approvedUnit, "enter the unit number");
        explicitWait(2);
    }

    /**
     * this method is used to Approve the single unit w.r.to selecting the all tasks
     */
    public void singleBulkApproveTasks() {
        click(bulkActionButton, "Click on Bulk Action Button");
        waitForPageElement(taskDropDown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "Task dropdown");
        explicitWait(2);
        selectDropDown(taskDropDown, taskDropDownSelectAll, "Select All");
        jsClick(taskDropDown,"click on Task dropdown");
        explicitWait(2);
        String approvedUnit = firstUnitText.getText();
        explicitWait(4);
        moveToElement(firstUnitCheckBox);
        jsClick(firstUnitCheckBox, "click on First Unit checkbox");
        click(bulkActionApproveButton, "click on Approve button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        ValidateContainsData("Verify the warning toast message", getText(toastMessageContent), "Success - Turn Task/s Approved");
        explicitWait(2);
        sendKeys(searchByUnitNumberText, approvedUnit, "enter the unit number");
        explicitWait(2);
    }

    /**
     * this method is used to click on SR Link
     *
     * @param text
     */
    public void ClickSRLink(String text) {
        explicitWait(5);
        if (text.equals("Unit")) {
            moveToElement(addUnitSRLnk);
            click(addUnitSRLnk, "click on SR Link");
        } else {
            moveToElement(addAptSRLnk);
            scrollToTopOfPage();
            click(addAptSRLnk, "click on SR Link");
        }
    }

    /**
     * This method is used to add new SR.
     */
    public void AddSR() {
        explicitWait(4);

        selectDropDown(addSRCtgDropDown, addSRCtgDropDownOptions, "Flooring");
        selectDropDown(addSRLocationDropDown, addSRLocationDropDownOptions, "Bedroom");
        selectDropDown(addSRItemDropDown, addSRItemDropDownOptions, "Sub floor");
        selectDropDown(addSRIssueDropDown, addSRIssueDropDownOptions, "Floor-other problem");
        selectDropDown(addSRWgpDropDown, addSRWgpDropDownOptions, "Maint tech 1");
       // selectDropDown(addSRPriorityDropDown, addSRPriorityDropDownOptions, "5 - Preventative");
        selectFirstDropDownValue(addSRPriorityDropDown,addSRPriorityDropDownOptions,addSRPriorityDropDownOptions.get(0).getText(),2);
        selectDropDown(addSRTechnicianDropDown, addSRTechnicianDropDownOptions, "Bob Smith");

        explicitWait(5);
        jsClick(addSRSubmitBtn, "Click on Submit Button");

    }


    public void SelectRows() {
        explicitWait(5);
        scrollToBottomOfPage();
        WebElement text = driver.findElement(By.xpath("//app-turn-board-details/div/div[5]/raul-container-title"));
        String sr = text.getText().trim();
        System.out.println(sr);
        if (!(sr.equals("Service Requests (0 Total)"))) {
            selectMaxRowsPerPage("(//app-root//app-common-client-side-table//raul-paging-bar//select)[2]");
        }
    }

    public void apartmentGeneralTab(){
        WebElement ele=driver.findElement(By.xpath("//button [@id='active-tab'] | //button[@id='general-tab']"));
        ele.click();
        explicitWait(2);
        jsClick(ele,"clicked");
    }
    public void SelectAptRows() {
        explicitWait(5);
        WebElement ele=driver.findElement(By.xpath("//button [@id='active-tab'] | //button[@id='general-tab']"));
        ele.click();
        explicitWait(2);
        jsClick(ele,"clicked");
        scrollToBottomOfPage();
        WebElement text = driver.findElement(By.xpath("//app-turn-board-apt-general/div/div[4]/raul-container-title"));
        String sr = text.getText().trim();
        System.out.println(sr);
        if (!(sr.equals("Service Requests (0 Total)"))) {
            selectMaxRowsPerPage("(//app-common-client-side-table//raul-paging-bar//div//select)[2]");
        }
    }

    public void SRBeforeCount() {
        scrollToBottomOfPage();
        WebElement text = driver.findElement(By.xpath("//app-turn-board-details/div/div[5]/raul-container-title"));
        String sr = text.getText().trim();
        if ((sr.equals("Service Requests (0 Total)"))) {
            beforeSize = 0;
        } else {
            WebElement ele = driver.findElement(By.xpath("(//app-turn-board-details//div//a[text()=' Add Service Request ']/../../..//app-common-client-side-table)[2]//raul-paging-bar//div//div[2]"));
          /*String size=ele.getText();
            int x=ele.getText().indexOf('f');
            String length=ele.getText().substring(x,size.length()-1);
            beforeSize=Integer.parseInt(length);*/
            beforeSize = addSRCount.size();
        }
    }

    public void SRAfterCount() {
        scrollToBottomOfPage();
        explicitWait(4);
        WebElement ele = driver.findElement(By.xpath("(//app-turn-board-details//div//a[text()=' Add Service Request ']/../../..//app-common-client-side-table)[2]//raul-paging-bar//div//div[2]"));
            /*scrollToBottomOfPage();
            String size=ele.getText();
            int x=ele.getText().indexOf('f');
            String length=ele.getText().substring(x,size.length()-1);
            afterSize=Integer.parseInt(length);*/
        afterSize = addSRCount.size();
    }

    public void SRAptBeforeCount() {
        scrollToBottomOfPage();
        WebElement text = driver.findElement(By.xpath("//app-turn-board-apt-general/div/div[4]/raul-container-title"));
        String sr = text.getText().trim();
        if ((sr.equals("Service Requests (0 Total)"))) {
            beforeAptSize = 0;
        } else {
            beforeAptSize = addAptSRCount.size();
        }
    }

    public void SRAptAfterCount() {
        scrollToBottomOfPage();
        afterAptSize = addAptSRCount.size();
    }

    public void ClickSRLink() {
        System.out.println("Before" + beforeSize);
        System.out.println("After" + afterSize);
        if (afterSize > beforeSize) {

            explicitWait(3);
            WebElement ele = driver.findElement(By.xpath("(//app-turn-board-details//div//a[text()=' Add Service Request ']/../../..//app-common-client-side-table)[2]//tr[" + afterSize + "]//td[1]//a"));
               /*String SR=ele.getText();
                SR=SR.substring(0,5);*/
moveToElement(ele);
            jsClick(ele, "");
            explicitWait(4);
        } else {
            ValidateData("No New Records", "False", "True");
        }
    }

    public void ClickAptSRLink() {
        explicitWait(3);
        System.out.println("Before" + beforeAptSize);
        System.out.println("After" + afterAptSize);
        if (afterAptSize > beforeAptSize) {
            scrollToBottomOfPage();
            explicitWait(3);
            WebElement ele = driver.findElement(By.xpath("(//app-turn-board-apt-general//div//a[text()=' Add Service Request ']/../../..//app-common-client-side-table)[2]//tr[" + afterAptSize + "]//td[1]//a"));
            jsClick(ele, "");
            explicitWait(4);
        } else {
            ValidateData("No New Records", "False", "True");
        }
    }

    /**
     * this method is used to Assign Technician,WorkGroup the single unit
     */
    public void singleBulkAsgnTech(String Action) {
        click(bulkActionButton, "Click on Bulk Action Button");
        waitForPageElement(taskDropDown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "Task dropdown");
        explicitWait(2);
        if (Action.equals("Assignment")) {
            selectDropDown(bulkActionDropDown, bulkActionDropDownOptions, "Bulk Assign Technicians");
            selectDropDown(bulkActionWgpDropDown, bulkActionWgpDropDownOptions, "Maint tech 1");
            selectDropDown(bulkActionTechDropDown, bulkActionTechDropDownOptions, "Bob Smith");
            selectDropDown(bulkActionByDropDown, bulkActionByDropDownOptions, "Unit");
            click(bulkActionByDropDown,"click on By dropdown");
            explicitWait(8);
            approvedUnit = firstUnitText.getText();
            explicitWait(4);
            moveToElement(firstUnitCheckBox);
            jsClick(firstUnitCheckBox, "click on First Unit checkbox");
        } else if (Action.equals("Apartment")) {
            selectDropDown(bulkActionDropDown, bulkActionDropDownOptions, "Bulk Approve Apartments");
            explicitWait(8);

            selectMaxRowsPerPage("//app-common-server-side-table//raul-paging-bar//select");
            explicitWait(5);
            WebElement ele = driver.findElement(By.xpath("//app-turn-board-bulk-action//raul-aside//raul-simple-table//tbody//td[1]//div[contains(text(),'" + unitNumber + "')]//input"));
            jsScroll(ele);
            explicitWait(3);
            jsClick(ele, "");
        }

        click(bulkActionApproveButton, "click on Approve button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        if (Action.equals("Assignment")) {
            ValidateContainsData("Verify the warning toast message", getText(toastMessageContent), "Request completed!");
        } else {
            ValidateContainsData("Verify the warning toast message", getText(toastMessageContent), "Success - Apartment Turn Approved");
            explicitWait(5);
            click(aptBtn, "Click on Apartment button");
            explicitWait(8);

        }
        explicitWait(2);
        if (Action.equals("Assignment")) {
            sendKeys(searchByUnitNumberText, approvedUnit, "enter the unit number");
        }
        explicitWait(2);
    }

    /**
     * this method is used to verify the Assigned user to the single unit when we make action like bulk
     */
    public void VerifyAssignment(String assignedUser) {
        explicitWait(5);
        for (int i = 1; i < taskAsgnStatus.size(); i++) {
            ValidateData("Verify the Assigned User", taskAsgnStatus.get(i).getText(), assignedUser);
        }

    }

    /**
     * this method is used to verify the status of the single unit when we make action like Complete/Approve
     *
     * @param status -complete Approve, Approved etc..
     */
    public void verifyBulkAptApproveStatus(String status) {
        explicitWait(5);

        for (int i = 1; i < taskAptBlkStatus.size(); i++) {
            ValidateContainsData("Verify the status", taskAptBlkStatus.get(i).getText(), status);
        }

    }

    /**
     * this method is used to get the Row /Col no of specific Scheduled/unscheduled
     */

    public void validateDynamicAptTable() {
        explicitWait(8);
        List<WebElement> number = driver.findElements(By.cssSelector("app-turn-board raul-simple-table div.r-overflow-x-auto tbody tr"));
        boolean flag = false;
        System.out.println("print" + number.size());
        for (int i = number.size() - 1; i < number.size(); i--) {
            for (int j = 2; j < 7; j++) {
                try {
                    System.out.println("i" + i);
                    System.out.println("loop iJ" + j);
                    flag = driver.findElement(By.xpath("//app-turn-board//raul-simple-table//div[@class='r-overflow-x-auto']//tbody//tr[" + i + "]//td[" + j + "]//span[contains(text(),'scheduled')]")).isDisplayed();
                    rowNo = i;
                    columnNo = j;
                    System.out.println("row" + rowNo);
                    System.out.println("ColNo" + columnNo);
                    break;
                } catch (Exception e) {

                }
            }
            if (flag)
                break;
        }

        //this is used to get the unit number
        WebElement unit = driver.findElement(By.xpath("(//app-turn-board//raul-simple-table//tbody//tr[" + rowNo + "]//div//a)[1]"));
        unitNumber = unit.getText();

    }

    public void AddAptRelatedRequest(String service, String item, String serviceIssue) {
        waitForPageElement(serviceCategoryDropDown, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        explicitWait(2);
        selectDropDown(serviceCategoryDropDown, serviceCategoryDropDownOptions, service);
        explicitWait(2);
        selectDropDown(itemsDropDown, itemsDropDownOptions, item);
        explicitWait(2);

        selectDropDown(serviceIssueDropDown, serviceIssueDropDownOptions, serviceIssue);
        explicitWait(3);
        click(addRelatedRequestSubmitButton, "click on Add Submit button");

    }

    /**
     * Click on 'Turn Board Link
     */

    public void clickTurnBoard() {
        scrollToTopOfPage();
        click(turnBoardLnk, "");
        explicitWait(3);
    }

    public void clickOnApprovedTab() {
        approvedTab.click();
        explicitWait(4);
    }

    public void clickOnUnitViewToggle() {
        unitViewToggle.click();
        explicitWait(4);
    }

    public void clickOnApartmentViewToggle() {
        apartmentViewToggle.click();
        explicitWait(4);
    }

    /**
     * This method is used to search by unit number in the turn board page
     *
     * @param unit
     */
    public void searchByUnitNumber(String unit) {
        searchByUnitNumberText.click();
        searchByUnitNumberText.clear();
        searchByUnitNumberText.sendKeys(unit);
        explicitWait(3);
    }

    public void verifySearchByUnitDisplayed(String unit, String count, String type) {
        String unit1 = row1UnitNumber.getText();
        if (type.equals("Unit")) {
            ValidateData("Entered Unit is displayed in the Turn Board", unit, unit1);
            ValidateData("Number of Units displayed", count, unitCounts.getText());
        }
        if (type.equals("Apartment")) {
            ValidateContainsData("Entered Apartment is displayed in the Turn Board", unit, unit1);
            ValidateData("Number of Apartment displayed", count, unitCounts.getText());
        }
    }

    /**
     * This method is used to click on semester dropdown and select the values
     *
     * @param text
     */
    public void selectSemester(String text) {
        moveToElement(semesterDropDown);
        semesterDropDown.click();
        explicitWait(2);
        for (int i = 0; i < semesterDropDownOptions.size(); i++) {
            String dropDownOption = semesterDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(semesterDropDownOptions.get(i), "");
                break;
            }
        }
        explicitWait(3);
    }

    public void verifyNoUnitsDisplayed(String type) {
        explicitWait(5);
        String searchResults = driver.findElement(By.xpath("(//raul-simple-table//p)[2]")).getText();
        ValidateData("Validate No search items Displayed", "No items.", searchResults);
        if (type.equals("Unit")) {
            ValidateData("Verify 0 units found displayed in title", "0 units found", unitCounts.getText());
        }
        if (type.equals("Apartment")) {
            ValidateData("Verify 0 apartments found displayed in title", "0 apartments found", unitCounts.getText());
        }
    }

    /**
     * The below method is used to click on search by dropdown and select the values
     */
    public void selectSearchBy(String text) {
        searchByDropDown.click();
        explicitWait(3);
        for (int i = 0; i < searchByDropDownOptions.size(); i++) {
            String dropDownOption = searchByDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(searchByDropDownOptions.get(i), "");
                break;
            }
        }
        explicitWait(3);
    }
    public void isActiveTabSelected() {
        boolean value = activeTab.getAttribute("class").contains("active");
        ValidateData("Active Tab is Selected","true",String.valueOf(value));
    }
    public void verifyUnitTaskCardOptions() {
        driver.findElement(By.xpath("(//raul-simple-table/table/tbody/tr/td[1])[1] //app-raul-action //button")).click();
        explicitWait(3);
        List<WebElement> options =  driver.findElements(By.xpath("//bs-dropdown-container //button"));
        String expectedOptions[] = {"View Unit Details", "New Related Request","Bulk Assign Task","Complete Unit Turn","Approve Unit Turn","Cancel Unit Turn"};
        if (options.size() == expectedOptions.length) {
            for (int i = 0; i < options.size(); i++) {
                ValidateData("Validate the overflow options",getText(options.get(i)),(expectedOptions[i]));
            }
        }
    }

    /**
     * The below method is used to set Turn Board page as Default Page
     */

    public void makeTurnBoardDefaultPage() {
        //waitForPageElement(tbDropdownToggle, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for drop down toggle to appear");
        moveToElement(tbDropdownToggle);
        click(tbDropdownToggle, "Clicked");
        explicitWait(2);
        jsClick(makeTbDefaultPage, "Clicked");
        explicitWait(2);
    }

    public void validateDefaultPage() {
        String expectedPageTitle = "Turn Board";
        ValidateData("Validate Turn Board Title", expectedPageTitle, driver.getTitle());
    }

    public void selectRecoverSemester(String text) {
        semesterRecoverDropDown.click();
        explicitWait(2);
        for (int i = 0; i < semesterRecoverDropDownOptions.size(); i++) {
            String dropDownOption = semesterRecoverDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(semesterRecoverDropDownOptions.get(i), "");
                break;
            }
        }
        explicitWait(3);
    }

    /**
     * Iterates through all task tiles, clicks the three-dot menu,
     * and opens the "Edit Task Details" option
     *
     */
    public void clickEditTaskDetails() {

        for (WebElement threeDots : taskIcon) {

            click(threeDots, "Click task 3 dots");
            explicitWait(2);

            try {
                if (editTaskDetails.isDisplayed()) {
                    click(editTaskDetails, "Click Edit Task Details");
                    explicitWait(5);
                    return;
                }
            } catch (Exception e) {

            }
        }

        throw new AssertionError("Edit Task Details option not found on any task");
    }

    /**
     * Retrieves the unit number from the schedule task page header.
     *
     * @return
     */
    public String getUnitNumberFromHeader() {
        String headerText = scheduleTaskPageHeader.getText().trim();
        String unitNumber = headerText
                .replace("Unit", "")
                .split(",")[0]
                .trim();

        return unitNumber;
    }

    /**
     * Iterates through all task tiles, clicks the three-dot menu,
     * and opens the "View Task Details" option for the first task
     *
     */
    public void clickViewTaskDetails() {

        for (WebElement threeDots : taskIcon) {

            click(threeDots, "Click task 3 dots");
            explicitWait(2);

            try {
                if (viewTaskDetails.isDisplayed()) {
                    click(viewTaskDetails, "Click View Task Details");
                    explicitWait(5);
                    return;
                }
            } catch (Exception e) {

            }
        }
        throw new AssertionError("View Task Details option not found on any task");
    }

    /**
     * Verifies the latest activity entry in the Activity table.
     *
     * @param expectedChangedBy
     * @param expectedChange
     * @param expectedStatus
     * @param expectedCommentPrefix
     */
    public void verifyActivityEntryCreated(String expectedChangedBy,String expectedChange,String expectedStatus,String expectedCommentPrefix) {

        selectMaxRowsPerPage();
        explicitWait(5);

        String actualDate = viewTaskDetailsActivityLastRow.get(0).getText().trim();
        String actualChangedBy = viewTaskDetailsActivityLastRow.get(1).getText().trim();
        String actualChange = viewTaskDetailsActivityLastRow.get(2).getText().trim();
        String actualStatus = viewTaskDetailsActivityLastRow.get(3).getText().trim();
        String actualComment = viewTaskDetailsActivityLastRow.get(4).getText().trim();

        ValidateContainsData("Validate Activity Date is present", "true",String.valueOf(!actualDate.isEmpty()));

        ValidateData("Validate Changed By", expectedChangedBy, actualChangedBy);
        ValidateData("Validate Change Type", expectedChange, actualChange);
        ValidateData("Validate Status", expectedStatus, actualStatus);
        System.out.println("done");
        ValidateContainsData("Validate Comment text", actualComment, expectedCommentPrefix);

    }

    /**
     * Verifies that the Notes field displays the expected comment.
     *
     * @param expectedComment
     */
    public void validateNotesCommentIsDisplayed(String expectedComment) {

        explicitWait(3);

        String actualComment = editTaskDetailsNotes.getAttribute("value").trim();

        ValidateContainsData("Validate Notes field displays entered comment",expectedComment,actualComment);
    }

    /**
     * Finds and returns unit numbers from the dynamic apartment table
     * that contain a scheduled activity.
     *
     * @param requiredCount
     * @return
     */
    public ArrayList<String> validateDynamicAptTableAndGetMultipleUnits(int requiredCount) {

        explicitWait(8);
        ArrayList<String> unitNumbers = new ArrayList<>();

        List<WebElement> rows = driver.findElements(By.cssSelector("app-turn-board raul-simple-table div.r-overflow-x-auto tbody tr"));

        System.out.println("Total rows: " + rows.size());

        for (int i = rows.size(); i >= 1; i--) {

            boolean found = false;

            for (int j = 2; j < 7; j++) {
                try {
                    found = driver.findElement(By.xpath("//app-turn-board//raul-simple-table//div[@class='r-overflow-x-auto']//tbody//tr[" + i + "]//td[" + j + "]//span[contains(text(),'scheduled')]")).isDisplayed();

                    if (found) {
                        WebElement unit = driver.findElement(By.xpath("(//app-turn-board//raul-simple-table//tbody//tr[" + i + "]//div//a)[1]"));

                        String unitNumber = unit.getText().trim();
                        unitNumbers.add(unitNumber);
                        System.out.println("Captured unit: " + unitNumber);
                        break;
                    }

                } catch (Exception e) {

                }
            }

            if (unitNumbers.size() == requiredCount) {
                break;
            }
        }

        if (unitNumbers.size() < requiredCount) {
            throw new RuntimeException("Expected " + requiredCount + " units, but found only " + unitNumbers.size());
        }

        return unitNumbers;
    }

    /**
     * Clicks "View Task Details" for the given column name.
     *
     * @param columnName Column header name (e.g., TrashOut, Paint, Carpet, Keys, Cleaning)
     */
    public void clickViewTaskDetailsForSpecificColoumn(String columnName) {

        explicitWait(5);

        for (WebElement icon : taskIcon) {

            WebElement parentCell = icon.findElement(By.xpath("./ancestor::td"));

            int cellIndex = Integer.parseInt(
                    parentCell.getAttribute("cellIndex")
            );

            String headerText = turnBoardColoumnTitles
                    .get(cellIndex)
                    .getText()
                    .trim();

            if (headerText.equalsIgnoreCase(columnName)) {

                click(icon, "Click 3 dots for column: " + columnName);
                explicitWait(2);

                click(viewTaskDetails, "Click View Task Details");
                explicitWait(5);
                return;
            }
        }

        throw new AssertionError("3 dots not present for column: " + columnName);
    }


    /**
     * Clicks on the first available 3-dots task menu and selects the "Schedule Task" option.
     *
     */
    public void clickScheduleTask() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        for (int i = 0; i < taskIcon.size(); i++) {
            try {
                WebElement icon = taskIcon.get(i);
                wait.until(ExpectedConditions.elementToBeClickable(icon));
                click(icon, "");

                wait.until(ExpectedConditions.visibilityOf(scheduleTask));
                wait.until(ExpectedConditions.elementToBeClickable(scheduleTask)).click();
                explicitWait(2);
                return;

            } catch (TimeoutException te) {
                try {
                    WebElement icon = taskIcon.get(i);
                    wait.until(ExpectedConditions.elementToBeClickable(icon));
                    click(icon, "toggle close");
                    explicitWait(1);
                } catch (Exception ignore) {
                }

            } catch (ElementClickInterceptedException eci) {
                WebElement icon = taskIcon.get(i);
                jsClick(icon,"");
                try {
                    explicitWait(1);
                    jsClick(icon,"");
                } catch (Exception ignore) {

                }
            }
        }

        throw new NoSuchElementException("‘Schedule Task’ was not found after checking all 3-dots menus.");
    }

    /**
     * Returns the Turn Tasks column title text.
     *
     * @return
     */
    public String getTurnTasksColoumn() {

        explicitWait(3);

        return editTaskDetailsTurnTasksTitle.getText().trim();
    }

    /**
     * Edits the Scheduled Date by adding the specified number of days
     * to today's date and entering it in the Scheduled Date field.
     *
     * @param daysOffset
     */
    public void editScheduledDate(int daysOffset) {

        explicitWait(5);

        try {
            String today = getDateToday(prodDtFormat);
            Date baseDate = new SimpleDateFormat(prodDtFormat).parse(today);

            Date updatedDate = addDays(baseDate, daysOffset);
            DateFormat formatter = new SimpleDateFormat(prodDtFormat);
            String scheduledDate = formatter.format(updatedDate);

            editTaskDetailsScheduledDate.clear();
            explicitWait(2);
            sendKeys(editTaskDetailsScheduledDate, scheduledDate.trim(), "Enter Scheduled Date");
            explicitWait(2);
            keyBoardEvents("ENTER");

        } catch (ParseException e) {
            throw new RuntimeException("Failed to parse date while editing Scheduled Date", e);
        }
    }

    /**
     * Verifies that the Turn task tile displays the expected status.
     *
     * @param expectedStatus
     */
    public void verifyTurnTaskStatusInGeneralTab(String expectedStatus) {

        explicitWait(3);

        String actualStatus = viewTaskDetailsGeneralTabTitle.getText().trim();

        ValidateData("Verify Turn task status",
                expectedStatus,
                actualStatus);
    }

    /**
     * Edits the Completed Date by adding the specified number of days
     * to today's date and entering it in the Scheduled Date field.
     *
     * @param daysOffset
     */
    public void editCompletedDate(int daysOffset) {

        explicitWait(5);

        try {
            String today = getDateToday(prodDtFormat);
            Date baseDate = new SimpleDateFormat(prodDtFormat).parse(today);

            Date updatedDate = addDays(baseDate, daysOffset);
            DateFormat formatter = new SimpleDateFormat(prodDtFormat);
            String scheduledDate = formatter.format(updatedDate);

            editTaskDetailsCompletedDate.clear();
            explicitWait(2);
            sendKeys(editTaskDetailsCompletedDate, scheduledDate.trim(), "Enter Scheduled Date");
            explicitWait(2);
            keyBoardEvents("ENTER");

        } catch (ParseException e) {
            throw new RuntimeException("Failed to parse date while editing Scheduled Date", e);
        }
    }

    /**
     * Edits the Approved Date by adding the specified number of days
     * to today's date and entering it in the Approved Date field.
     *
     * @param daysOffset
     */
    public void editApprovedDate(int daysOffset) {

        explicitWait(5);

        try {
            String today = getDateToday(prodDtFormat);
            Date baseDate = new SimpleDateFormat(prodDtFormat).parse(today);

            Date updatedDate = addDays(baseDate, daysOffset);
            DateFormat formatter = new SimpleDateFormat(prodDtFormat);
            String ApprovedDate = formatter.format(updatedDate);

            editTaskDetailsApprovedDate.clear();
            explicitWait(2);
            sendKeys(editTaskDetailsApprovedDate, ApprovedDate.trim(), "Enter Scheduled Date");
            explicitWait(2);
            keyBoardEvents("ENTER");

        } catch (ParseException e) {
            throw new RuntimeException("Failed to parse date while editing Approved Date", e);
        }
    }

    /**
     * Edits the Canceled Date by adding the specified number of days
     * to today's date and entering it in the Canceled Date field.
     *
     * @param daysOffset
     */
    public void editCanceledDate(int daysOffset) {

        explicitWait(5);

        try {
            String today = getDateToday(prodDtFormat);
            Date baseDate = new SimpleDateFormat(prodDtFormat).parse(today);

            Date updatedDate = addDays(baseDate, daysOffset);
            DateFormat formatter = new SimpleDateFormat(prodDtFormat);
            String CanceledDate = formatter.format(updatedDate);

            editTaskDetailsCancledDate.clear();
            explicitWait(2);
            sendKeys(editTaskDetailsCancledDate, CanceledDate.trim(), "Enter Scheduled Date");
            explicitWait(2);
            keyBoardEvents("ENTER");

        } catch (ParseException e) {
            throw new RuntimeException("Failed to parse date while editing Approved Date", e);
        }
    }

    /**
     * Clicks the SAVE button on the Edit Schedule inspection aside panel.
     */
        public void btnEditScheduleAsideSave() {
        explicitWait(3);
        moveToElement(editScheduleAsidePanelSaveBtn);
        jsClick(editScheduleAsidePanelSaveBtn, "Click SAVE on Edit Schedule Inspection aside");
        explicitWait(2);
    }

    /**
     * Retrieves the unit number from the Schedule Inspection aside panel header.
     * @return
     */
    public String getScheduleInspectionAsidePanelUnitNumber() {
        explicitWait(3);
        return scheduleInspectionAsidePanelHeaderUnitNumber.getText().trim().split(",")[0];
    }

    /**
     * Retrieves the unit number from the Schedule Inspection Task Details page header.
     * @return
     */
    public String getInspectionTaskScheduleHeader() {
        explicitWait(3);
        return inspectionScheduleTaskPageHeader.getText().trim().split(",")[0];
    }

    /**
     * Fetches all column header names from the Turn Board table and returns the index of the specified header name.
     * @param headerName
     * @return
     */
    public int fetchAllHeaderNames(String headerName) {
        LinkedHashMap<String, Integer> hmap = new LinkedHashMap<>();
        int i = 0;
        for (WebElement element : tableHeaders) {
            moveToElement(element);
            hmap.put(element.getText(), i + 1);
            i++;
        }

        int index = 1;
        for (String key : hmap.keySet()) {
            if (Objects.equals(key, headerName)) {
                return index;
            }
            index++;
        }
        return -1;
    }

    /**
     * Clicks the action button in the specified column of the Turn Board table.
     *
     * @param columnIndex the 1-based column index where the action button is located
     */
    public void clickActionButton(int columnIndex) {
        explicitWait(3);
        List<WebElement> buttons = driver.findElements(By.xpath(
                actionBtn.replace("PLACEHOLDERCOLUMN", String.valueOf(columnIndex))));
        if (!buttons.isEmpty()) {
            moveToElement(buttons.get(0));
            click(buttons.get(0), "Click action button in column " + columnIndex);
            explicitWait(2);
        } else {
            AtuReports.failResults("Action button not found in column " + columnIndex, "", "true", "false");
        }
    }

    /**
     * Retrieves the unit number for a task based on the specified task name, column index, and status on a turn board landing page.
     * @param taskName
     * @param columnIndex
     * @param status
     * @return
     */
    public String getUnitNumberForTaskByColumnAndStatus(String taskName, String columnIndex, String status){
       List <WebElement> ele = driver.findElements(By.xpath(statusType.replace("PLACEHOLDER1", taskName)
                .replace("PLACEHOLDER2", columnIndex)
                .replace("PLACEHOLDER3", status)));
        int rowIndex = -1;
       if(!ele.isEmpty()){
           WebElement cell = ele.get(0);
           WebElement row = cell.findElement(By.xpath("./ancestor::tr"));
           for (int i = 0; i < allRows.size(); i++) {
               if (row.equals(allRows.get(i))) {
                   rowIndex = i;
                   break;
               }
           }
           if (rowIndex == -1) {
               // Fallback: match by row text content if object equality fails
               String rowText = row.getText();
               for (int i = 0; i < allRows.size(); i++) {
                   if (allRows.get(i).getText().equals(rowText)) {
                       rowIndex = i;
                       break;
                   }
               }
           }
           System.out.println(rowIndex + 1);
       }
       else{
           AtuReports.failResults("No unscheduled tasks are available","","true","false");
       }
         String tbUnitNumber= driver.findElement(By.xpath(unitNo.replace("PLACEHOLDERINDEX", String.valueOf(rowIndex + 1)))).getText();
          return tbUnitNumber.trim();
    }

    /**
     * Clicks the Cancel button on the Schedule Inspection aside panel.
     */
    public void clickScheduleInspectionCancelBtn() {
        explicitWait(3);
        moveToElement(scheduleInspectionAsideCancelBtn);
        jsClick(scheduleInspectionAsideCancelBtn, "Click Cancel on Schedule Inspection aside");
        explicitWait(2);
    }

    /**
     * Clicks the Save button on the Schedule Inspection aside panel.
     */
    public void clickScheduleInspectionSAVEBtn() {
        explicitWait(3);
        moveToElement(scheduleInspectionAsideSAVEBtn);
        jsClick(scheduleInspectionAsideSAVEBtn, "Click SAVE btn on Schedule Inspection aside");
        explicitWait(2);
    }

    /**
     * Edits the Scheduled Date in the Schedule Inspection aside panel by adding the specified number of days to today's date.
     * @param daysOffset
     * @return
     */
    public String editScheduledDateInScheduleInspectionAsidePanel(int daysOffset) {

        explicitWait(5);

        try {
            String today = getDateToday(prodDtFormat);
            Date baseDate = new SimpleDateFormat(prodDtFormat).parse(today);

            Date updatedDate = addDays(baseDate, daysOffset);
            DateFormat formatter = new SimpleDateFormat(prodDtFormat);
            String scheduledDate = formatter.format(updatedDate);

            scheduleInspectionScheduledDate.clear();
            explicitWait(2);
            sendKeys(scheduleInspectionScheduledDate, scheduledDate.trim(), "Enter Scheduled Date");
            explicitWait(2);
            click(scheduleInspectionAsidePanelHeaderUnitNumber,"random click to populate the value in the field");
            explicitWait(2);
            return ((JavascriptExecutor) driver).executeScript("return arguments[0].value;", scheduleInspectionScheduledDate).toString().replace(",","").trim();

        } catch (ParseException e) {
            throw new RuntimeException("Failed to parse date while editing Scheduled Date", e);
        }
    }

    /**
     * Validates the Edit Schedule aside panel header and updates the Scheduled Date
     * by adding the specified number of days to today's date.
     *
     * @param expectedHeader the expected aside panel header text
     * @param daysOffset     the number of days to add to today's date
     * @return the updated scheduled date value from the input field
     */
    public String validateHeaderAndUpdateDateInEditScheduleAsidePanel(String expectedHeader, int daysOffset) {

        explicitWait(5);

        String actualHeader = editScheduleAsidePanelHeader.getText().trim();
        ValidateData("Validate Edit Schedule aside panel header", expectedHeader, actualHeader);

        try {
            String today = getDateToday(prodDtFormat);
            Date baseDate = new SimpleDateFormat(prodDtFormat).parse(today);

            Date updatedDate = addDays(baseDate, daysOffset);
            DateFormat formatter = new SimpleDateFormat(prodDtFormat);
            String scheduledDate = formatter.format(updatedDate);

            editScheduleInspectionAsidePanelScheduledDate.clear();
            explicitWait(2);
            sendKeys(editScheduleInspectionAsidePanelScheduledDate, scheduledDate.trim(), "Enter Scheduled Date");
            explicitWait(2);
            click(editScheduleAsidePanelHeader, "Click header to populate the value in the field");
            explicitWait(2);
            return ((JavascriptExecutor) driver).executeScript("return arguments[0].value;", editScheduleInspectionAsidePanelScheduledDate).toString().replace(",", "").trim();

        } catch (ParseException e) {
            throw new RuntimeException("Failed to parse date while editing Scheduled Date in Edit Schedule aside panel", e);
        }
    }

    /**
     * Clears the notes section in the Schedule Inspection aside panel,
     * enters the provided input, and returns the entered notes value.
     *
     * @param notes the text to enter in the notes section
     * @return the notes value read back from the input field
     */
    public String clearAndEnterScheduleInspectionNotes(String notes) {
        explicitWait(3);
        moveToElement(scheduleInspectionAsidePanelCommentNotes);
        scheduleInspectionAsidePanelCommentNotes.clear();
        explicitWait(2);
        sendKeys(scheduleInspectionAsidePanelCommentNotes, notes.trim(), "Enter notes in Schedule Inspection aside panel");
        explicitWait(2);
        return ((JavascriptExecutor) driver).executeScript("return arguments[0].value;", scheduleInspectionAsidePanelCommentNotes).toString().trim();
    }

    /**
     * Clears the comment field in the Edit Schedule Inspection aside panel,
     * enters the provided notes, and returns the entered value.
     *
     * @param notes the text to enter in the comment field
     * @return the notes value read back from the input field
     */
    public String clearAndEnterEditScheduleInspectionComment(String notes) {
        explicitWait(3);
        moveToElement(editScheduleInspectionAsidePanelComment);
        editScheduleInspectionAsidePanelComment.clear();
        explicitWait(2);
        sendKeys(editScheduleInspectionAsidePanelComment, notes.trim(), "Enter notes in Edit Schedule Inspection aside panel");
        explicitWait(2);
        return ((JavascriptExecutor) driver).executeScript("return arguments[0].value;", editScheduleInspectionAsidePanelComment).toString().trim();
    }


}



