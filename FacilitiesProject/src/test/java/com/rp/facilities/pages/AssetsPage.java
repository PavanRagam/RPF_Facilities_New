package com.rp.facilities.pages;

import com.rp.facilities.base.BasePage;
import org.apache.commons.lang3.time.DateUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import java.awt.*;
import java.awt.datatransfer.DataFlavor;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AssetsPage extends BasePage {

    @FindBy(css = "raul-snackbar div.r-snackbar__heading span")
    public WebElement toastMessageContent;

    @FindBy(css = "raul-snackbar div.r-snackbar__heading span")
    public List<WebElement> toastMessagesContent;

    @FindBy(xpath = "//span[text()='New Asset']/../../button")
    public WebElement newAssetButton;

    @FindBy(xpath = "//span[text()='New Asset']/../../button")
    public WebElement assetButton;
    @FindBy(css = "app-page-header raul-button:nth-child(2) div button")
    public WebElement importAssetsButton;
    @FindBy(xpath = "//input[@name='meterName']")
    public WebElement txtSearchButton;
    @FindBy(xpath = "//*[@icon='content-filter']//i/../../..//button")
    public WebElement filterButton;
    @FindBy(xpath = "//app-asset-filters//label[contains(text(),'Purchased date From/To')]/..//raul-input//input")
    public WebElement purchaseDateTxt;
    //New Asset Controls:
    @FindBy(xpath = "//app-assets/app-new-asset//*[@name='poNumber']")
    public WebElement PoNumberText;
    @FindBy(xpath = "//app-assets/app-new-asset//*[@name='assetNumber']")
    public WebElement assetNumberText;
    @FindBy(xpath = "(//app-assets//app-new-asset)[2]//form//*[@name='purchasePrice']")
    public WebElement purchasePriceText;
    @FindBy(xpath = "(//app-assets//app-new-asset)[2]//form//*[@name='replacementCost']")
    public WebElement costToReplaceText;
    @FindBy(xpath = "(//app-assets//app-new-asset)[2]//form//*[@name='userNote']")
    public WebElement addNotesText;
    @FindBy(xpath = "(//app-assets//app-new-asset)[2]//form//*[contains(text(),'Drag files or click here to upload')]")
    public WebElement addFilesText;
    @FindBy(xpath = "//app-new-asset//raul-file-upload-status//span")
    public WebElement newAssetUploadedFileLabel;
    @FindBy(xpath = "//app-new-asset//raul-aside-body//input[@class='filepond--browser']")
    public WebElement newAssetFileOpen;
    @FindBy(xpath = "//app-assets/app-new-asset//raul-aside//div[@class='r-aside']//label[contains(text(),'Location type *')]/parent::raul-select/div/button")
    public WebElement locationTypeDropDown;
    @FindBy(xpath = "//app-assets/app-new-asset//raul-aside//div[@class='r-aside']//label[contains(text(),'Location type *')]/parent::raul-select/div/button/parent::div/div/div/div[@class='r-select__menu__body']/div/raul-option")
    public List<WebElement> locationTypeDropDownOptions;
    @FindBy(xpath = "//app-assets/app-new-asset//raul-aside//div[@class='r-aside']//label[contains(text(),'Building *')]/parent::raul-select/div/button")
    public WebElement buildingTypeDropDown;
    @FindBy(xpath = "//app-assets/app-new-asset//raul-aside//div[@class='r-aside']//label[contains(text(),'Building *')]/parent::raul-select/div/button/parent::div/div/div/div[@class='r-select__menu__body']/div/raul-option")
    public List<WebElement> buildingTypeDropDownOptions;
    @FindBy(xpath = "//app-assets/app-new-asset//raul-aside//div[@class='r-aside']//label[contains(text(),'Unit *')]/parent::raul-select/div/button")
    public WebElement unitTypeDropDown;
    @FindBy(xpath = "//app-assets/app-new-asset//raul-aside//div[@class='r-aside']//label[contains(text(),'Unit *')]/parent::raul-select/div/button/parent::div/div/div/div[@class='r-select__menu__body']/div/raul-option")
    public List<WebElement> unitTypeDropDownOptions;
    @FindBy(xpath = "(//app-assets//app-new-asset)[2]//raul-select//label[contains(text(),'Area *')]/..//div/button")
    public WebElement areaDropDown;
    @FindBy(xpath = "(//app-assets//app-new-asset)[2]//raul-select//label[contains(text(),'Area *')]/..//div//div//raul-option//div/div")
    public List<WebElement> areaDropDownOptions;
    @FindBy(xpath = "//app-assets/app-new-asset//raul-aside//div[@class='r-aside']//label[contains(text(),'Asset location')]/parent::div/following-sibling::raul-select/div/button")
    public WebElement assetLocationDropDown;
    @FindBy(xpath = "//app-assets/app-new-asset//raul-aside//div[@class='r-aside']//label[contains(text(),'Asset location')]/parent::div/following-sibling::raul-select/div/button/parent::div/div/div/div[@class='r-select__menu__body']/div/raul-option")
    public List<WebElement> assetLocationDropDownOptions;
    @FindBy(xpath = "//app-assets/app-new-asset//raul-aside//div[@class='r-aside']//label[contains(text(),'Asset category')]/parent::div/following-sibling::raul-select/div/button")
    public WebElement assetCategoryDropDown;
    @FindBy(xpath = "//app-assets/app-new-asset//raul-aside//div[@class='r-aside']//label[contains(text(),'Asset category')]/parent::div/following-sibling::raul-select/div/button/parent::div/div/div/div[@class='r-select__menu__body']/div/raul-option")
    public List<WebElement> assetCategoryDropDownOptions;
    @FindBy(xpath = "//app-assets/app-new-asset//raul-aside//div[@class='r-aside']//label[contains(text(),'Item')]/parent::div/following-sibling::raul-select/div/button")
    public WebElement itemDropDown;
    @FindBy(xpath = "//app-assets/app-new-asset//raul-aside//div[@class='r-aside']//label[contains(text(),'Item')]/parent::div/following-sibling::raul-select/div/button/parent::div/div/div/div[@class='r-select__menu__body']/div/raul-option")
    public List<WebElement> itemDropDownOptions;
    @FindBy(xpath = "//app-assets/app-new-asset//raul-aside//div[@class='r-aside']//label[contains(text(),'Make')]/parent::div/following-sibling::raul-select/div/button")
    public WebElement makeDropDown;
    @FindBy(xpath = "//app-assets/app-new-asset//raul-aside//div[@class='r-aside']//label[contains(text(),'Make')]/parent::div/following-sibling::raul-select/div/button/parent::div/div/div/div[@class='r-select__menu__body']/div/raul-option")
    public List<WebElement> makeDropDownOptions;
    @FindBy(xpath = "//app-assets/app-new-asset//raul-aside//div[@class='r-aside']//label[contains(text(),'Model')]/following-sibling::div/input")
    public WebElement modelText;
    @FindBy(xpath = "//app-assets/app-new-asset//raul-aside//div[@class='r-aside']//label[contains(text(),'Serial number')]/following-sibling::div/input")
    public WebElement serialNumberText;
    @FindBy(xpath = "//app-assets/app-new-asset//raul-aside//div[@class='r-aside']//label[contains(text(),'Color')]/following-sibling::div/button")
    public WebElement colorDropDown;
    @FindBy(xpath = "//app-assets/app-new-asset//raul-aside//div[@class='r-aside']//label[contains(text(),'Color')]/following-sibling::div/button/following-sibling::div/div/div[@class='r-select__menu__body']/div/raul-option")
    public List<WebElement> colorDropDownOptions;
    @FindBy(xpath = "//app-assets/app-new-asset//raul-aside//div[@class='r-aside']//label[contains(text(),'Condition')]/following-sibling::div/button")
    public WebElement conditionDropDown;
    @FindBy(xpath = "//app-assets/app-new-asset//raul-aside//div[@class='r-aside']//label[contains(text(),'Condition')]/following-sibling::div/button/following-sibling::div/div/div[@class='r-select__menu__body']/div/raul-option")
    public List<WebElement> conditionDropDownOptions;
    @FindBy(xpath = "(//app-assets//app-new-asset)[2]//label[contains(text(),' Date purchased ')]/..//raul-input//div//input")
    public WebElement datePurchasedCalendar;
    @FindBy(xpath = "(//app-assets//app-new-asset)[2]//label[contains(text(),' Date installed')]/..//raul-input//div//input")
    public WebElement dateInstalledCalendar;
    @FindBy(xpath = "(//app-assets//app-new-asset)[2]//label[contains(text(),' Warranty expiration date ')]/..//raul-input//div//input")
    public WebElement warrantyExpirationDateCalendar;
    @FindBy(xpath = "(//app-assets//app-new-asset)[2]//label[contains(text(),' Last inspection date ')]/..//raul-input//div//input")
    public WebElement lastInspectionDateCalendar;
    @FindBy(xpath = "//app-assets/app-new-asset//span[text()=' Submit ']/..//..//button")
    public WebElement assetSubmitButton;
    @FindBy(xpath = "(//td[@class='r-w-auto']//a)[1]")
    public WebElement assetNumberFirstRecord;
    @FindBy(xpath = "//app-transfer-assets//label[contains(text(),'Transfer to building *')]/..//div/button")
    public WebElement transferToBuildingDropDown;
    @FindBy(xpath = "//app-transfer-assets//label[contains(text(),'Transfer to building *')]/..//div//div//raul-option//div/div")
    public List<WebElement> transferToBuildingDropDownOptions;
    @FindBy(xpath = "//app-transfer-assets//label[contains(text(),'Transfer to location type *')]/..//div/button")
    public WebElement transferLocationTypeDropDown;
    @FindBy(xpath = "//app-transfer-assets//label[contains(text(),'Transfer to location type *')]/..//div//div//raul-option//div/div")
    public List<WebElement> transferLocationTypeDropDownOptions;
    @FindBy(xpath = "//app-transfer-assets//label[contains(text(),'Transfer to unit *')]/..//div/button")
    public WebElement transferToUnitDropDown;
    @FindBy(xpath = "//app-transfer-assets//label[contains(text(),'Transfer to unit *')]/..//div//div//raul-option//div/div")
    public List<WebElement> transferToUnitDropDownOptions;
    @FindBy(xpath = "//app-transfer-assets//label[contains(text(),'Asset location')]/..//div/button")
    public WebElement transferToAssetDropDown;
    @FindBy(xpath = "//app-transfer-assets//label[contains(text(),'Asset location')]/..//div//div//raul-option//div/div")
    public List<WebElement> transferToAssetDropDownOptions;
    @FindBy(xpath = "//app-transfer-assets//label[contains(text(),'Transferred on date *')]/..//raul-date-picker//raul-input")
    public List<WebElement> transferDateCalendar;
    @FindBy(xpath = "//app-transfer-assets//*[@for='textarea-0']/..//div/textarea")
    public WebElement transferCommentsText;
    @FindBy(xpath = "//app-transfer-assets//label[contains(text(),'Asset status *')]/..//div/button")
    public WebElement assetStatusDropDown;
    @FindBy(xpath = "//app-transfer-assets//label[contains(text(),'Asset status *')]/..//div//div//raul-option//div/div")
    public List<WebElement> assetStatusDropDownOptions;
    @FindBy(xpath = "//app-transfer-assets//span[text()=' Transfer ']/../..//button")
    public WebElement transferButton;
    @FindBy(css = "app-transfer-assets raul-aside-body raul-list-item-title")
    public List<WebElement> transferAssetLabelHeaders;
    @FindBy(css = "app-transfer-assets raul-aside-body raul-list-item-subtitle")
    public List<WebElement> transferAssetLabelValues;
    @FindBy(xpath = "//app-transfer-assets//label[contains(text(),'Transfer to common area *')]/..//div/button")
    public WebElement transferToCommonAreaDropDown;
    @FindBy(xpath = "//app-transfer-assets//label[contains(text(),'Transfer to common area *')]/..//div//div//raul-option//div/div")
    public List<WebElement> transferToCommonAreaDropDownOptions;
    @FindBy(css = "app-asset-general div.r-w-full raul-list-item raul-list-item-title")
    public List<WebElement> generalTabLabels;
    @FindBy(css = "app-asset-general div.r-w-full raul-list-item raul-list-item-subtitle")
    public List<WebElement> generalTabLabelValues;
    @FindBy(xpath = "//raul-select[@name='serviceCategory']//button[contains(@class,'r-select__toggle')]")
    public WebElement editAssetCategoryDropDown;
    @FindBy(xpath = "//raul-select[@name='serviceCategory']//raul-option//div/div")
    public List<WebElement> editAssetCategoryDropDownOptions;
    @FindBy(xpath = "//raul-select[@name='item']//button[contains(@class,'r-select__toggle')]")
    public WebElement editAssetItemDropDown;
    @FindBy(xpath = "//raul-select[@name='item']//raul-option//div/div")
    public List<WebElement> editAssetItemDropDownOptions;
    @FindBy(xpath = "(//app-assets//app-retire-assets)[3]//label[contains(text(),' Retired date ')]/..//raul-input//div//input")
    public WebElement dateRetiredCalendar;
    @FindBy(xpath = "(//app-edit-assets//span[text()=' Submit ']/../..//button)[1]")
    public WebElement submitAssetEditButton;
    @FindBy(xpath = "(//app-retire-assets//raul-aside-footer//raul-button//*[@type='submit'])[3]")
    public WebElement retireButton;

    @FindBy(xpath = "(//app-retire-assets//form//label[contains(text(),'Reason retired')])[3]/..//div//textarea")
    public WebElement retireReasonReqTxt;
    @FindBy(xpath = "//raul-aside-footer//raul-aside-actions//raul-button[@variant='secondary']")
    public WebElement cancelButton;
    @FindBy(xpath = "//*[text()='Close']")
    public WebElement closeButton;
    @FindBy(xpath = "//raul-select[@name='serviceCategory']//button[contains(@class,'r-select__toggle')]//div[contains(@class,'r-select__toggle__content__text')]")
    public WebElement assetCategoryDropdown;
    @FindBy(xpath = "//app-asset-filters//span[text()=' Find ']/../..//button")
    public WebElement findButton;
    @FindBy(xpath = "(//app-assets//app-new-asset)[2]//raul-select//label[contains(text(),'Apartment *')]/..//div/button")
    public WebElement apartmentTypeDropDown;
    @FindBy(xpath = "(//app-assets//app-new-asset)[2]//raul-select//label[contains(text(),'Apartment *')]/..//div//div//raul-option//div/div")
    public List<WebElement> apartmentTypeDropDownOptions;
    @FindBy(css = "app-assets > div > app-common-server-side-table > div > div.r-w-full.r-p-3.r-pt-0 > raul-simple-table > div > p")
    public WebElement noItemsText;
    @FindBy(xpath = "//app-asset-filters //raul-aside //raul-aside-body //raul-select[@id='building']//button")
    public WebElement buildingTypeFilterDropDown;
    @FindBy(xpath = "//app-asset-filters //raul-aside //raul-aside-body //raul-select[@id='building']//raul-option//div/div")
    public List<WebElement> buildingTypeFilterDropDownOptions;
    @FindBy(xpath = "//app-asset-filters//raul-aside//raul-aside-body//raul-select[@id='unit']//button")
    public WebElement unitTypeFilterDropDown;
    @FindBy(xpath = "//app-asset-filters//raul-aside//raul-aside-body//raul-select[@id='unit']//raul-option//div/div")
    public List<WebElement> unitTypeFilterDropDownOptions;
    @FindBy(xpath = "//app-asset-filters//raul-aside//raul-aside-body//raul-select[@id='category']//button")
    public WebElement categoryTypeFilterDropDown;
    @FindBy(xpath = "//app-asset-filters//raul-aside//raul-aside-body//raul-select[@id='category']//raul-option//div/div")
    public List<WebElement> categoryTypeFilterDropDownOptions;
    @FindBy(xpath = "//app-asset-filters//raul-aside//raul-aside-body//raul-select[@id='item']//button")
    public WebElement itemTypeFilterDropDown;
    @FindBy(xpath = "//app-asset-filters//raul-aside//raul-aside-body//raul-select[@id='item']//raul-option//div/div")
    public List<WebElement> itemTypeFilterDropDownOptions;
    @FindBy(xpath = "//app-asset-filters//raul-aside//raul-aside-body//raul-select[@id='status']//button")
    public WebElement statusTypeFilterDropDown;
    @FindBy(xpath = "//app-asset-filters//raul-aside//raul-aside-body//raul-select[@id='status']//raul-option//div/div")
    public List<WebElement> statusTypeFilterDropDownOptions;
    @FindBy(xpath = "//app-asset-filters//raul-aside//raul-aside-body//raul-select[@id='condition']//button")
    public WebElement conditionTypeFilterDropDown;
    @FindBy(xpath = "//app-asset-filters//raul-aside//raul-aside-body//raul-select[@id='condition']//raul-option//div/div")
    public List<WebElement> conditionTypeFilterDropDownOptions;
    @FindBy(xpath = "//app-asset-filters//raul-aside//raul-aside-body//raul-select[@id='make']//button")
    public WebElement makeTypeFilterDropDown;
    @FindBy(xpath = "//app-asset-filters//raul-aside//raul-aside-body//raul-select[@id='make']//raul-option//div/div")
    public List<WebElement> makeTypeFilterDropDownOptions;
    @FindBy(xpath = "//app-asset-filters//raul-aside//raul-aside-body//raul-select[@id='model']//button")
    public WebElement modelTypeFilterDropDown;
    @FindBy(xpath = "//app-asset-filters//raul-aside//raul-aside-body//raul-select[@id='model']//raul-option//div/div")
    public List<WebElement> modelTypeFilterDropDownOptions;
    @FindBy(xpath = "//app-asset-filters//raul-aside//raul-aside-body//*[@placeholder='Serial number']")
    public WebElement serialNumberFilterTxt;
    @FindBy(xpath = "//app-asset-filters//raul-aside//raul-aside-body//*[@placeholder='Asset number']")
    public WebElement assetNumberFilterTxt;
    @FindBy(xpath = "//app-asset-filters//raul-aside//raul-aside-body//*[@placeholder='PO number']")
    public WebElement poNumberFilterTxt;
    @FindBy(xpath = "//app-asset-filters//raul-aside//raul-aside-body//raul-select[@id='commonArea']//button")
    public WebElement commonAreaFilterDropDown;
    @FindBy(xpath = "//app-asset-filters//raul-aside//raul-aside-body//raul-select[@id='commonArea']//raul-option//div/div")
    public List<WebElement> commonAreaFilterDropDownOptions;
    @FindBy(xpath = "//app-asset-filters//raul-aside//raul-aside-body//raul-select[@id='color']//button")
    public WebElement colorFilterDropDown;
    @FindBy(xpath = "//app-asset-filters//raul-aside//raul-aside-body//raul-select[@id='color']//raul-option//div/div")
    public List<WebElement> colorFilterDropDownOptions;
    @FindBy(xpath = "//app-edit-assets//*[@name='assetNotes']")
    public WebElement EditAssetNotesTxt;
    @FindBy(xpath = "//app-page-header //raul-tabs/div //raul-tab[@id='activity-tab'] //button")
    public WebElement insActivityTab;
    @FindBy(css = "app-asset-activity app-common-client-side-table raul-simple-table table thead tr th")
    public List<WebElement> activityTabHeaders;
    @FindBy(css = "app-asset-activity app-common-client-side-table raul-simple-table table tr:nth-child(1) td")
    public List<WebElement> activityTabValues;
    @FindBy(xpath = "(//app-asset-general//div[@class='r-p-3 r-pb-0 r-w-full']//raul-list-item//raul-list-item-title[text()='Asset notes']/..//raul-list-item-subtitle)")
    public WebElement generalAssetNotesText;
    @FindBy(xpath = "(//app-assets//app-new-asset)[2]//form//*[@name='assetNotes']")
    public WebElement addAssetNotesText;
    @FindBy(xpath = "//app-edit-assets//*[@name='assetNumber']")
    public WebElement editAssetNumber;
    @FindBy(xpath = "//app-edit-assets//label[contains(text(),' Warranty expiration date ')]/..//raul-input//div//input")
    public WebElement editWarrantyExpirationDate;
    @FindBy(xpath = "//app-edit-assets//raul-select[@name='capitalAccount']//div//button")
    public WebElement capitalAccountDropDown;
    @FindBy(xpath = "//app-edit-assets//raul-select[@name='accumulatedDepreciationAccount']//div//button")
    public WebElement depreciationAccountDropDown;
    @FindBy(xpath = "//app-edit-assets//raul-select[@name='depreciationExpenseAccount']//div//button")
    public WebElement ExpenseAccountDropDown;
    @FindBy(xpath = "//app-edit-assets//raul-select[@name='capitalAccount']//raul-option//div/div")
    public List<WebElement> capitalAccountDropDownOptions;
    @FindBy(xpath = "//app-edit-assets//raul-select[@name='accumulatedDepreciationAccount']//raul-option//div/div")
    public List<WebElement> depreciationAccountDropDownOptions;
    @FindBy(xpath = "//app-edit-assets//raul-select[@name='depreciationExpenseAccount']//raul-option//div/div")
    public List<WebElement> ExpenseAccountDropDownOptions;
    @FindBy(xpath = "//*[contains(text(),'Add Files')]")
    public WebElement addFilesLnk;
    @FindBy(xpath = "//input[@class='filepond--browser']")
    public WebElement fileOpen;
    @FindBy(css = "app-common-files-notes-view app-raul-action raul-icon i")
    public WebElement fileOverFlow;
    @FindBy(css = "bs-dropdown-container div button")
    public List<WebElement> icons;
    @FindBy(xpath = "//raul-list-header//*[text() ='General Notes']/..//raul-list-action//a")
    public WebElement generalAddNotes;
    @FindBy(xpath = "//raul-list-title[normalize-space()='General Notes']   /ancestor::raul-list   /following-sibling::div//p")
    public WebElement generalNoteTxt;
    @FindBy(xpath = "//*[@placeholder='Begin Typing']")
    public WebElement leaveNote;
    @FindBy(xpath = "(//app-service-request-notes//span[text()=' Submit ']/../..//button)[1]")
    public WebElement submitSrNoteBtn;
    @FindBy(xpath = "//app-common-files-notes-view//a[contains(text(),'View All')]")
    public WebElement viewAllLink;
    @FindBy(xpath = "(//raul-tab[@id='history-tab'] //button)[1]")
    public WebElement historyTab;
    @FindBy(xpath = "(//app-delete-note-aside-panel//raul-aside-footer//raul-aside-actions//raul-button//span[text() =' Delete ']/../..//button)[1]")
    public WebElement deleteAssetNotes;
    @FindBy(xpath = "(//app-service-request-notes/app-edit-note-aside-panel//raul-textarea//textarea)[1]")
    public WebElement editAssetNotes;
    @FindBy(xpath = "(//app-edit-note-aside-panel//raul-aside-footer//raul-button//span[text() =' Submit ']/../..//button)[1]")
    public WebElement submitEditAssetNotes;
    @FindBy(css = "raul-tooltip raul-icon #Filled_Icons")
    public WebElement iIconTxt;
    @FindBy(xpath = "(//app-assets/app-new-asset//span[text()=' Cancel ']/..//..//button)[1]")
    public WebElement assetCancelButton;
    @FindBy(xpath = "//app-transfer-assets//label[contains(text(),'Transfer to apartment *')]/..//div/button")
    public WebElement transferToAptDropDown;
    @FindBy(xpath = "//app-transfer-assets//label[contains(text(),'Transfer to apartment *')]/..//div//div//raul-option//div/div")
    public List<WebElement> transferToAptDropDownOptions;

    @FindBy(xpath = "//app-asset-panels/app-edit-assets//label[contains(text(),'Expected Useful Life')]/..//button")
    public WebElement editExpectedUsefulLifeDropDown;

    @FindBy(xpath = "//app-asset-panels/app-edit-assets//label[contains(text(),'Expected Useful Life')]/..//raul-option//div/div")
    public List<WebElement> editExpectedUsefulLifeDropDownOptions;

    @FindBy(xpath = "(//app-assets/app-new-asset//*[contains(text(),'Expected Useful Life')])/..//button")
    public WebElement ExpectedUsefulLifeDropDown;

    @FindBy(xpath = "(//app-assets/app-new-asset//*[contains(text(),'Expected Useful Life')])/..//raul-option//div/div")
    public List<WebElement> ExpectedUsefulLifeDropDownOptions;
    @FindBy(xpath = "(//app-assets/app-new-asset//*[contains(text(),'Fuel Type')])/..//div//input")
    public WebElement fuelTypeInput;
    @FindBy(xpath = "//app-asset-panels/app-edit-assets//label[contains(text(),'Fuel Type')]/..//input")
    public WebElement editFuelTypeInput;
    @FindBy(xpath = "(//app-assets/app-new-asset//*[contains(text(),'Expected Useful Life')])/..//button//div[4]")
    public WebElement expectedUsefulLifeOption;

    @FindBy(xpath = "(//app-assets//app-edit-assets)[1]//label[contains(text(),' Date installed ')]/..//raul-input//div//input")
    public WebElement editDateInstalled;

    @FindBy(xpath = "(//app-asset-general//raul-list-item//raul-list-item-title[text()='Expected Useful Life'])[1]/..//raul-list-item-subtitle")
    public WebElement expectedLbl;

    @FindBy(xpath = "//app-asset-filters//raul-aside//raul-aside-body//*[@name='unit']")
    public WebElement unitTypeTxt;

    @FindBy(xpath = "(//raul-filter-bar//raul-select[@placeholder='Select an option']//button)[1]")
    public WebElement searhTypeDropDown;
    @FindBy(xpath = "(//raul-filter-bar//raul-select[@placeholder='Select an option'])[1]//raul-option//div/div")
    public List<WebElement> searchTypeDropDownOptions;
    @FindBy(xpath = "(//raul-filter-bar//raul-select[@placeholder='Select an option']//button)[2]")
    public WebElement additionalSearchTypeDropDown;
    @FindBy(xpath = "(//raul-filter-bar//raul-select[@placeholder='Select an option'])[2]//raul-option//div/div")
    public List<WebElement> additionalSearchTypeDropDownOptions;

    @FindBy(xpath = "(//raul-simple-table //table //td //a)[1]")
    public WebElement assetNumberTxt;
    @FindBy(xpath = "(//raul-simple-table //table //td[6]//div)[1]")
    public WebElement serialNumberTxt;
    @FindBy(xpath = "(//raul-simple-table //table //td[7]//div)[1]")
    public WebElement serialNumberTxtMultiProp;

    @FindBy(xpath = "(//app-edit-assets//span[text()=' Cancel ']/..//..//button)[1]")
    public WebElement editAssetCancelBtn;

    @FindBy(css = "#assetStatusType div:nth-child(4)")
    public WebElement assetDfltDrpDown;

    @FindBy(xpath = "(//*[@PLACEHOLDER='Select an option'])[2]//button//div[4]")
    public WebElement dfltAssetDrpDown;
    @FindBy(css = "app-page-header raul-breadcrumb a")
    public WebElement assetBreadCrumb;
    @FindBy(xpath = "(//app-assets//app-common-server-side-table//div//raul-container-title)[1]")
    public WebElement assetCount;

    @FindBy(css = "app-assets> div > app-common-server-side-table > div > div.r-w-full > raul-simple-table > table > tbody > tr td:nth-child(8)")
    public List<WebElement> datesOrder;
    @FindBy(css = "app-assets> div > app-common-server-side-table > div > div.r-w-full > raul-simple-table > table > tbody > tr td:nth-child(8)")
    public List<WebElement> inspDatesOrder;

    @FindBy(xpath = "//app-assets//raul-simple-table//th[text()=' Number ']//span[contains(@class, 'ascending')]")
    public WebElement numberAscIcon;
    @FindBy(xpath = "//app-assets//raul-simple-table//th[text()=' Number ']//span[contains(@class, 'descending')]")
    public WebElement numberDscIcon;

    @FindBy(xpath = "//app-assets//raul-simple-table//th[contains(text(),' Location ')]//span[contains(@class, 'ascending')]")
    public WebElement locationAscIcon;
    @FindBy(xpath = "//app-assets//raul-simple-table//th[contains(text(),' Location ')]//span[contains(@class, 'descending')]")
    public WebElement locationDscIcon;

    @FindBy(xpath = "//app-assets//raul-simple-table//th[contains(text(),' Condition ')]//span[contains(@class, 'ascending')]")
    public WebElement conditionAscIcon;
    @FindBy(xpath = "//app-assets//raul-simple-table//th[contains(text(),' Condition ')]//span[contains(@class, 'descending')]")
    public WebElement conditionDscIcon;

    @FindBy(xpath = "//app-assets//raul-simple-table//th[contains(text(),' Serial Number ')]//span[contains(@class, 'ascending')]")
    public WebElement sNumberAscIcon;
    @FindBy(xpath = "//app-assets//raul-simple-table//th[contains(text(),' Serial Number ')]//span[contains(@class, 'descending')]")
    public WebElement sNumberDscIcon;

    @FindBy(xpath = "//app-assets//raul-simple-table//th[contains(text(),' Inspection Date ')]//span[contains(@class, 'ascending')]")
    public WebElement inspDateAscIcon;
    @FindBy(xpath = "//app-assets//raul-simple-table//th[contains(text(),' Inspection Date ')]//span[contains(@class, 'descending')]")
    public WebElement inspDateDscIcon;

    @FindBy(xpath = "//app-assets//raul-simple-table//th[contains(text(),' Warranty Expiration Date ')]//span[contains(@class, 'ascending')]")
    public WebElement wrntyExpDateAscIcon;
    @FindBy(xpath = "//app-assets//raul-simple-table//th[contains(text(),' Warranty Expiration Date ')]//span[contains(@class, 'descending')]")
    public WebElement wrntyExpDateDscIcon;

    @FindBy(xpath = "//app-transfer-assets//label")
    public List<WebElement> transferAssetLbl;

    @FindBy(xpath = "//app-transfer-assets//raul-list-item//raul-list-item-title")
    public List<WebElement> transferAssetReadOnlyLbl;

    @FindBy(xpath = "//app-asset-filters //raul-aside //raul-aside-body //raul-select[@id='apartment']//button")
    public WebElement aptTypeFilterDropDown;
    @FindBy(xpath = "//app-asset-filters //raul-aside //raul-aside-body //raul-select[@id='apartment']//raul-option//div/div")
    public List<WebElement> aptTypeFilterDropDownOptions;

    @FindBy(xpath = "//raul-modal-header[@modal-title='View Photos']//raul-icon[@icon='close']")
    public WebElement closeIcon;

    @FindBy(xpath = "//app-new-asset//raul-aside-body//label[contains(text(),'Property *')]/../..//button")
    public WebElement newAssetPropertyDropDown;

    @FindBy(xpath = "//app-new-asset//raul-aside-body//label[contains(text(),'Property')]/../..//button/..//div//div//raul-option//div/div")
    public List<WebElement> newAssetPropertyDropDownOptions;

    @FindBy(xpath = "//tbody//div//a")
    public WebElement assetUniqueRecord;

    @FindBy(xpath = "//app-page-header//div//h1")
    public WebElement assetNumber;

    @FindBy(css = "app-page-header app-raul-action button")
    public WebElement assetsDefaultPageButton;

    @FindBy(xpath = "//app-asset-general//raul-list-item-title[text()='Asset ID']//following-sibling::raul-list-item-subtitle")
    public WebElement assetDetailsAssetId;

    @FindBy(xpath = "(//app-assets/app-new-asset/app-duplicate-assets-aside-panel/raul-aside//span[text()=' Close '])[position()=3 or position()=4]/parent::div/preceding-sibling::button")
    public List<WebElement> duplicateSidePanelCloseButton;

    @FindBy(xpath = "//app-common-server-side-table//raul-simple-table//tbody//tr")
    public List<WebElement> assetPageCommonServerTableRows;

    @FindBy(xpath = "//app-common-client-side-table//raul-simple-table//tbody//tr")
    public List<WebElement> assetDuplicatePanelTableRows;

    @FindBy(xpath = "(//div[@class='container-loaderfit']//*[@icon='arrow-right-v'])[1]")
    public WebElement assetTableNxtEntryRightArrow;

    @FindBy(xpath = "//app-common-client-side-table//button[@aria-label='Next Entries']//raul-icon")
    public WebElement assetDuplicatePanelNxtEntryRightArrow;

    @FindBy(xpath = "//div[@class='container-loaderfit']//*[@aria-label='Next Entries']/..//div//div/input")
    public WebElement assetPageTableNxtEntryPagingInput;

    @FindBy(xpath = "//app-common-client-side-table//raul-paging-bar//div[contains(@class,'bar__input')]//input")
    public WebElement assetDuplicatePanelTblNxtEntryPagingInput;

    @FindBy(xpath = "//raul-paging-bar//div[contains(@class,'entry-select')]//select")
    public WebElement pageSizeDropdown;

    @FindBy(xpath = "//app-common-server-side-table//table//tr[contains(@class,'whitespace')]//th//button//span")
    public List<WebElement> assetPageAscenAndDesecenBtns;

    @FindBy(xpath = "//app-common-server-side-table//table//tr[contains(@class,'whitespace')]//th//raul-grid-sorter")
    public List<WebElement> assetPageAscenAndDesecenBtnsDirection;

    @FindBy(xpath = "//app-assets//app-common-server-side-table//raul-simple-table//table//thead//th")
    public List<WebElement> assetpagetableHeaders;

    @FindBy(xpath = "//app-new-asset//raul-tooltip//raul-icon/..")
    public WebElement newAssetItemTooltip;

    @FindBy(xpath = "//app-assets/app-new-asset//app-duplicate-assets-aside-panel//raul-aside-title[text()='Duplicate Assets']")
    public WebElement newAssetDuplicatePanelAsideTitle;

    @FindBy(xpath = "//app-edit-assets//raul-aside-body//label[contains(text(),'Model')]//following-sibling::div//input")
    public WebElement editAssetModelInput;

    @FindBy(xpath = "//app-edit-assets//raul-aside//div[@class='r-aside']//label[contains(text(),'Color')]/following-sibling::div/button")
    public WebElement editAssetColorDropDown;

    @FindBy(xpath = "//app-edit-assets//raul-aside//div[@class='r-aside']//label[contains(text(),'Color')]/following-sibling::div/button/following-sibling::div/div/div[@class='r-select__menu__body']/div/raul-option")
    public List<WebElement> editAssetColorDropDownOptions;

    @FindBy(xpath = "//app-edit-assets//raul-aside//div[@class='r-aside']//label[contains(text(),'Make')]/following-sibling::div/button")
    public WebElement editAssetMakeDropDown;

    @FindBy(xpath = "//app-edit-assets//raul-aside//div[@class='r-aside']//label[contains(text(),'Make')]/following-sibling::div/button/following-sibling::div/div/div[@class='r-select__menu__body']/div/raul-option")
    public List<WebElement> editAssetMakeDropDownOptions;

    @FindBy(xpath = "//app-common-files-notes-view//ancestor::raul-aside-body//following-sibling::raul-aside-footer//span[text()=' Submit ']/../..//button")
    public WebElement editAssetSubmitBtn;

    @FindBy(xpath = "//app-asset-filters//raul-aside//raul-aside-body//raul-select[@id='model']//button//div[contains(@class,'content__text')]")
    public WebElement assetFilterModelSelectedOption;

    @FindBy(xpath = "//app-asset-filters//span[text()=' Cancel ']/../..//button")
    public WebElement assetFilterCancelBtn;

    @FindBy(xpath = "//app-asset-activity//app-common-client-side-table//raul-simple-table//table//thead//tr/th[1]//raul-grid-sorter//button")
    public WebElement assetActivityDateAscAndDscBtn;

    SoftAssert softAssert = new SoftAssert();
    String serialNumber = null;
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    String PurchasedCalender= null;
    String installedCalendar = null;
    String warrantyExpiration = null;
    String lastInspection = null;

    /*this method is used to get the Asset Page Table records*/

    public List<String> getAssetsPageTableRecords(int assetPageColIndex) {

        int assetPages = Integer.parseInt(assetPageTableNxtEntryPagingInput.getAttribute("max"));
        List<String> assetValues = new ArrayList<>();

        for (int page = 1; page <= assetPages; page++) {
            for (WebElement row : assetPageCommonServerTableRows) {
                String value = row.findElement(By.xpath(".//td[" + assetPageColIndex + "]")).getText().trim();
                assetValues.add(value);
                System.out.println(value);
            }
            if (page < assetPages) {
                moveToElement(assetTableNxtEntryRightArrow);
                jsClick(assetTableNxtEntryRightArrow, "Click on next page " + page + "");
                explicitWait(5);

            }
        }
        return assetValues;
    }
    /*this method is used to get the Duplicate Panel Table records*/

    public List<String> getDuplicatePanelTableRecords(int assetPageColIndex) {

        int assetPages = Integer.parseInt(assetDuplicatePanelTblNxtEntryPagingInput.getAttribute("max"));
        List<String> assetValues = new ArrayList<>();

        for (int page = 1; page <= assetPages; page++) {
            for (WebElement row : assetDuplicatePanelTableRows) {
                String value = row.findElement(By.xpath(".//td[" + assetPageColIndex + "]")).getText().trim();
                assetValues.add(value);
                System.out.println(value);
            }
            if (page < assetPages) {
                moveToElement(assetTableNxtEntryRightArrow);
                jsClick(assetTableNxtEntryRightArrow, "Click on next page " + page + "");
                explicitWait(5); // Wait for next page to load
            }
        }
        return assetValues;
    }

    /*this method is used to validate assest page table records with the duplicate panel table records*/

    public void validateAssetsPageAgainstDuplicatePanelRecords(int assetPageColIndex) {

        List<String> assets = getAssetsPageTableRecords(assetPageColIndex);
        List<String> duplicates = getDuplicatePanelTableRecords(assetPageColIndex);

        Collections.sort(assets);
        Collections.sort(duplicates);

        if (assets.size() == duplicates.size()) {
            for (int i = 0; i < assets.size(); i++) {
                ValidateContainsData("Verify the asset number values: ", assets.get(i), duplicates.get(i));
            }
        }

    }


    /* this method is used to select the PurchaseDate from the Calendar */

    public void selectDatePurchase() throws Exception {

        click(datePurchasedCalendar, "Click on Date Purchased calendar");

        LocalDate today = LocalDate.now();
        LocalDate purchasedDate = today.minusDays(2);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(prodDtFormat);
        PurchasedCalender = purchasedDate.format(formatter);

        sendKeys(datePurchasedCalendar, PurchasedCalender, "Entered Purchased calendar date");
        keyBoardEvents("TAB");

        System.out.println("Purchased Calendar complete date: " + PurchasedCalender);
        explicitWait(2);

    }

    /*
    this method is used to select the installedDate from the installedCalendar
    */

    public void selectInstalledDate() throws Exception {

        click(dateInstalledCalendar, "Click on Date Installed calendar");

        LocalDate today = LocalDate.now();
        LocalDate installedDate = today.minusDays(2);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(prodDtFormat);
        installedCalendar = installedDate.format(formatter);

        sendKeys(dateInstalledCalendar, installedCalendar, "Entered installed calendar date");
        keyBoardEvents("TAB");

        System.out.println("InstalledCalender complete date: " + installedCalendar);
        explicitWait(2);


    }

     /*
    this method is used to select the WarrantyExpiration from the WarrantyCalendar
    */

    public void selectwarrantyExpirationDate() throws Exception {
        click(warrantyExpirationDateCalendar, "click on Warranty Expiration calendar");

        LocalDate today = LocalDate.now();
        LocalDate warrantyDate = today.plusYears(1);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(prodDtFormat);
        warrantyExpiration = warrantyDate.format(formatter);

        sendKeys(warrantyExpirationDateCalendar, warrantyExpiration, "Entered Warranty calendar date");
        keyBoardEvents("TAB");

        System.out.println("WarrantyCalender complete date: " + warrantyExpiration);
        explicitWait(2);

    }

     /*
    this method is used to select the lastInspectionDate from the inspectionCalendar
    */

    public void selectLastInspectionDate() throws Exception {

        click(lastInspectionDateCalendar, "click on Last Inspection calendar");

        LocalDate today = LocalDate.now();
        LocalDate inspectionDate = today.minusDays(1);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(prodDtFormat);
        lastInspection = inspectionDate.format(formatter);

        sendKeys(lastInspectionDateCalendar, lastInspection, "Entered inspection calendar date");
        keyBoardEvents("TAB");

        System.out.println("InspectionCalender complete date: " + lastInspection);
        explicitWait(2);

    }

     /*
    this method is used to Close the duplicatePanel
    */

    public void duplicatePanelClosebutton() {

        if (!duplicateSidePanelCloseButton.isEmpty()) {
            explicitWait(2);
            jsClick(duplicateSidePanelCloseButton.get(0), "Click on Close");
        }

    }

    /**
     * this method is used to select the LocationType
     *
     * @param text
     */
    public void selectLocationType(String text) {
        explicitWait(5);
       /* List<WebElement> locationTypes= driver.findElements(By.xpath("//app-new-asset//raul-aside-body//label[contains(text(),'Location type *')]/..//div[@class='r-select__menu__body']//raul-option//div/div"));
        wait.until(ExpectedConditions.attributeContains(locationTypes.get(locationTypes.size()-1),"title",text));*/
        click(locationTypeDropDown, "Click on 'Location Type DropDown'");
//        wait.until(ExpectedConditions.visibilityOfAllElements(locationTypeDropDown.findElements(By.xpath("ancestor::raul-select//div[@class='r-select__menu']/div/div[@class='r-select__menu__body']/div/raul-option"))));
        // wait.until(ExpectedConditions.visibilityOfAllElements(locationTypeDropDownOptions));
        explicitWait(5);
        for (int i = 0; i < locationTypeDropDownOptions.size(); i++) {
            String dropDownOption = locationTypeDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                jsClick(locationTypeDropDownOptions.get(i), "");
                explicitWait(1);
                break;
            }
        }
    }

    /**
     * this method is used to select the Building Type
     *
     * @param text
     */
    public void selectBuildingType(String text) {
//        explicitWait(3);
        waitForPageElement(buildingTypeDropDown, "WAIT_FOR_ELEMENT_TO_BE_CLICKABLE", "wait for dropdown to be load");
        moveToElement(buildingTypeDropDown);
        click(buildingTypeDropDown, "Click on 'Building Type DropDown'");
        wait.until(ExpectedConditions.visibilityOfAllElements(buildingTypeDropDownOptions));
//        explicitWait(3);
//        wait.until(d -> buildingTypeDropDownOptions.stream().findFirst().get().getText());
        for (int i = 0; i < buildingTypeDropDownOptions.size(); i++) {
            String dropDownOption = buildingTypeDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                jsClick(buildingTypeDropDownOptions.get(i), "");
                break;
            }
        }
    }

    /**
     * this method is used to select the Unit Type
     *
     * @param text
     */
    public void selectUnitType(String text) {
        explicitWait(3);

        click(unitTypeDropDown, "Click on 'Unit Type DropDown'");
        explicitWait(7);
        wait.until(d -> unitTypeDropDownOptions.size() > 3);
        //  wait.until(ExpectedConditions.visibilityOfAllElements(unitTypeDropDownOptions));
        for (int i = 0; i < unitTypeDropDownOptions.size(); i++) {
            String dropDownOption = unitTypeDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text) || text.contains(dropDownOption)) {
                click(unitTypeDropDownOptions.get(i), "");
                break;
            }
        }
    }

    /**
     * this method is used to select the Asset Location Type
     *
     * @param text
     */
    public void selectArea(String text) {
        explicitWait(3);
        click(areaDropDown, "Click on 'Area Type DropDown'");
        explicitWait(2);
        // wait.until(d -> areaDropDownOptions.size() > 2);
        wait.until(ExpectedConditions.visibilityOfAllElements(areaDropDownOptions));
        for (int i = 0; i < areaDropDownOptions.size(); i++) {
            String dropDownOption = areaDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(areaDropDownOptions.get(i), "");
                break;
            }
        }
    }

    /**
     * this method is used to select the Asset Location Type
     *
     * @param text
     */
    public void selectAsset(String text) {
        explicitWait(4);
        moveToElement(assetLocationDropDown);
        click(assetLocationDropDown, "Click on 'Asset Location Type DropDown'");
        explicitWait(10);
        wait.until(d -> assetLocationDropDownOptions.size() > 1);
        //wait.until(ExpectedConditions.visibilityOfAllElements(assetLocationDropDownOptions));
        for (int i = 0; i < assetLocationDropDownOptions.size(); i++) {
            String dropDownOption = assetLocationDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(assetLocationDropDownOptions.get(i), "");
                break;
            }
        }
        keyBoardEvents("TAB");
    }

    /**
     * this method is used to select the Asset Category Type
     *
     * @param text
     */
    public void selectAssetCategory(String text) {
        explicitWait(3);
        click(assetCategoryDropDown, "Click on 'Asset Category Type DropDown'");
        explicitWait(4);
       /* wait.until(d -> assetCategoryDropDownOptions.size() > 2);
        wait.until(ExpectedConditions.visibilityOfAllElements(assetCategoryDropDownOptions));*/
        for (int i = 0; i < assetCategoryDropDownOptions.size(); i++) {
            String dropDownOption = assetCategoryDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(assetCategoryDropDownOptions.get(i), "");
                break;
            }
        }
    }

    /**
     * this method is used to select the Item Type
     *
     * @param text
     */
    public void selectItem(String text) {
        explicitWait(3);
        click(itemDropDown, "Click on 'Item  Type DropDown'");
        explicitWait(8);
        // wait.until(d -> itemDropDownOptions.size() > 2);
        // wait.until(ExpectedConditions.visibilityOfAllElements(itemDropDownOptions));
        for (int i = 0; i < itemDropDownOptions.size(); i++) {
            String dropDownOption = itemDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(itemDropDownOptions.get(i), "");
                break;
            }
        }
    }

    /*this method is used to select property from the dropdown for creating
    new Asset
   */
    public void selectProperty(String text) {
        explicitWait(4);
        click(newAssetPropertyDropDown, "Click on 'Property Asset Type DropDown'");
        explicitWait(4);
        for (int i = 0; i < newAssetPropertyDropDownOptions.size(); i++) {
            String dropDownOption = newAssetPropertyDropDownOptions.get(i).getText();
            if (dropDownOption.toLowerCase().contains(text.toLowerCase())) {
                click(newAssetPropertyDropDownOptions.get(i), "Selected property is clicked");
                break;
            }
        }
    }

    /**
     * this method is used to select the make Type
     *
     * @param text
     */
    public void selectMake(String text) {
        explicitWait(4);
        click(makeDropDown, "Click on 'Make  Type DropDown'");
        /* wait.until(d -> makeDropDownOptions.size() >= 2);*/
        /*wait.until(ExpectedConditions.visibilityOfAllElements(makeDropDownOptions));*/
        explicitWait(4);
        for (int i = 0; i < makeDropDownOptions.size(); i++) {
            String dropDownOption = makeDropDownOptions.get(i).getText();
            if (dropDownOption.toLowerCase().contains(text.toLowerCase())) {
                click(makeDropDownOptions.get(i), "");
                break;
            }
        }
    }

    /**
     * this method is used to select the Color
     *
     * @param text
     */
    public void selectColor(String text) {
        explicitWait(2);
        click(colorDropDown, "Click on 'color  Type DropDown'");
        // wait.until(d -> colorDropDownOptions.size() > 1);
        wait.until(ExpectedConditions.visibilityOfAllElements(colorDropDownOptions));
        for (int i = 0; i < colorDropDownOptions.size(); i++) {
            String dropDownOption = colorDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(colorDropDownOptions.get(i), "");
                break;
            }
        }
    }

    /**
     * this method is used to select the Condition
     *
     * @param text
     */
    public void selectCondition(String text) {
        explicitWait(3);
        click(conditionDropDown, "Click on 'Condition Type DropDown'");
        wait.until(d -> conditionDropDownOptions.size() > 2);
        wait.until(ExpectedConditions.visibilityOfAllElements(conditionDropDownOptions));
        for (int i = 0; i < conditionDropDownOptions.size(); i++) {
            String dropDownOption = conditionDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(conditionDropDownOptions.get(i), "");
                break;
            }
        }
    }

    /**
     * this method is used to select TransferLocation
     *
     * @param text
     */
    public void selectTransferLocation(String text) {
        explicitWait(5);
        moveToElement(transferLocationTypeDropDown);
        click(transferLocationTypeDropDown, "Click on 'Transfer Location type DropDown'");
        explicitWait(2);
        wait.until(d -> transferLocationTypeDropDownOptions.size() > 1);
        for (int i = 0; i < transferLocationTypeDropDownOptions.size(); i++) {
            String dropDownOption = transferLocationTypeDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(transferLocationTypeDropDownOptions.get(i), "");
                break;
            }
        }
    }

    /**
     * this method is used to select Transfer Common area
     *
     * @param text
     */
    public void selectTransferCommonArea(String text) {
        explicitWait(3);
        click(transferToCommonAreaDropDown, "Click on 'Transfer common area DropDown'");
        wait.until(d -> transferToCommonAreaDropDownOptions.size() > 2);
        wait.until(ExpectedConditions.visibilityOfAllElements(transferToCommonAreaDropDownOptions));
        for (int i = 0; i < transferToCommonAreaDropDownOptions.size(); i++) {
            String dropDownOption = transferToCommonAreaDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(transferToCommonAreaDropDownOptions.get(i), "");
                break;
            }
        }
    }

    /**
     * this method is used to select Transfer Building
     *
     * @param text
     */
    public void selectTransferBuilding(String text) {
        explicitWait(2);
        click(transferToBuildingDropDown, "Click on 'Transfer Building type DropDown'");
        explicitWait(3);
        // wait.until(d -> transferToBuildingDropDownOptions.size() > 2);
        for (int i = 0; i < transferToBuildingDropDownOptions.size(); i++) {
            String dropDownOption = transferToBuildingDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(transferToBuildingDropDownOptions.get(i), "");
                break;
            }
        }
    }

    /**
     * this method is used to select Transfer to unit
     *
     * @param text
     */
    public void selectTransferUnit(String text) {
        explicitWait(3);
        click(transferToUnitDropDown, "Click on 'Transfer UnitDropDown'");
        explicitWait(2);
        // wait.until(d -> transferToUnitDropDownOptions.size() > 2);
        for (int i = 0; i < transferToUnitDropDownOptions.size(); i++) {
            String dropDownOption = transferToUnitDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(transferToUnitDropDownOptions.get(i), "");
                break;
            }
        }
    }

    /**
     * this method is used to select asset location
     *
     * @param text
     */
    public void selectAssetLocation(String text) {
        explicitWait(3);
        click(assetLocationDropDown, "Click on 'asset location'");
        wait.until(d -> assetLocationDropDownOptions.size() > 2);
        for (int i = 0; i < assetLocationDropDownOptions.size(); i++) {
            String dropDownOption = assetLocationDropDownOptions.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(assetLocationDropDownOptions.get(i), "");
                break;
            }
        }
    }

    /**
     * this method is used to create the single unt asset
     *
     * @param location
     * @param building
     * @param unit
     * @param asset
     * @param assetCatg
     * @param item
     * @param make
     * @param color
     * @param condition
     * @param text
     * @return
     */
    public String createAsset(String location, String building, String unit, String asset, String assetCatg, String item, String make, String color, String condition, String text, int days) throws ParseException, InterruptedException {
        click(newAssetButton, "Click on Assets Button");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//app-assets/app-new-asset//span[text()=' Submit ']/ancestor::raul-button")));
        selectLocationType(location);
        selectBuildingType(building);
        selectUnitType(unit);
//        explicitWait(2);
        selectAsset(asset);
        selectAssetCategory(assetCatg);
//        explicitWait(3);
        selectItem(item);
        selectMake(make);
        selectColor(color);
        selectCondition(condition);
//        explicitWait(2);
        serialNumber = "SN" + generateRandomCharsNumbers();
        String assetNumber = "asset" + generateRandomCharsNumbers();
        System.out.println("Number" + assetNumber);
        sendKeys(modelText, "454", "");
        sendKeys(serialNumberText, serialNumber, "");
        sendKeys(assetNumberText, assetNumber, "");
        String startDate = getDateToday("MMM dd,yyyy");
        Date date1 = new SimpleDateFormat("MMM dd,yyyy").parse(startDate);
        Date strDate = addDays(date1, days);
        DateFormat dateFormat = new SimpleDateFormat("MMM dd,yyyy");
        String endDate = dateFormat.format(strDate);

        click(dateInstalledCalendar, "click on Date Installed calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),' Date installed ')]/..//raul-date-picker//table//td[@class='is-today']/../td[1]")).click();
        explicitWait(2);
        click(warrantyExpirationDateCalendar, "click on warranty expiration calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),' Warranty expiration date ')]/..//raul-date-picker//table//td[@class='is-today']/button")).click();
        warrantyExpirationDateCalendar.clear();
        sendKeys(warrantyExpirationDateCalendar, endDate.trim(), "enter the due date");
        keyBoardEvents("TAB");
        explicitWait(5);
        explicitWait(2);
        click(lastInspectionDateCalendar, "click on last Inspection calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),' Last inspection date ')]/..//raul-date-picker//table//td[@class='is-today']/../td[1]")).click();
        explicitWait(2);
        // sendKeys(PoNumberText,"234","");
        sendKeys(purchasePriceText, "120.00", "entered the Purchase Price");
        explicitWait(2);
        jsClick(assetSubmitButton, "click on Asset Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");

        System.out.println("Print" + toastMessageContent.getText());
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset created successfully!"), "toast message");
        softAssert.assertAll();
        explicitWait(3);
        WebElement ele = driver.findElement(By.xpath("(//app-assets/app-new-asset/app-duplicate-assets-aside-panel/raul-aside//span[text()=' Close '])[3]"));
        if (ele.isDisplayed()) {
            explicitWait(2);
            jsClick(ele, "click on close");
        }
        explicitWait(3);
        sendKeys(txtSearchButton, assetNumber, "Search criteria based on Asset Number");
        explicitWait(5);
        click(assetNumberFirstRecord, "");
        WebElement icon = driver.findElement(By.cssSelector("app-page-header app-raul-action raul-icon i"));
        jsClick(icon, "icon");
        explicitWait(3);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));
        explicitWait(2);
        String expectedColumns[] = {"Edit Asset", "Retire Asset", "Transfer Asset", "Print Barcode", "Print asset record"};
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
        explicitWait(3);
        WebElement continueBtn = driver.findElement(By.xpath("//app-asset-details/app-open-service-retire-asset//span[text()=' Continue ']/..//../button"));
        boolean flag = continueBtn.isDisplayed();
        boolean flag1 = continueBtn.isEnabled();
        System.out.println("1" + flag);
        System.out.println("2" + flag1);
        explicitWait(5);

           /* if(flag)
            {
                jsClick(continueBtn,"");
            }
            if (flag1)
            {
                click(continueBtn,"");
            }
            explicitWait(3);*/


         /*   driver.findElement(By.xpath("(//app-asset-details//app-open-service-retire-asset//app-retire-assets)//raul-aside//label[contains(text(),'Retired date *')]/../raul-date-picker/raul-input")).click();
            driver.findElement(By.xpath("(//app-asset-details//app-open-service-retire-asset//app-retire-assets)//raul-aside//label[contains(text(),'Retired date *')]/..//raul-date-picker//table//td[@class='is-today']")).click();
       explicitWait(2);
            driver.findElement(By.xpath("//app-asset-details//app-open-service-retire-asset//app-retire-assets//raul-aside//span[text()=' Retire ']/../..//button")).click();
            */
        driver.findElement(By.xpath("(//app-asset-details//app-retire-assets)[2]//raul-aside//label[contains(text(),'Retired date *')]/../raul-date-picker/raul-input")).click();
        driver.findElement(By.xpath("(//app-asset-details//app-retire-assets)[2]//raul-aside//label[contains(text(),'Retired date *')]/..//raul-date-picker//table//td[@class='is-today']")).click();
        driver.findElement(By.xpath("(//app-asset-details//app-retire-assets//raul-aside//span[text()=' Retire ']/../..//button)[2]")).click();
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");

        System.out.println("Print" + toastMessageContent.getText());
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset Retired!"), "toast message");
        softAssert.assertAll();

        return assetNumber;

    }


    /**
     * this method is used to create the common area asset
     *
     * @param location
     * @param asset
     * @param assetCatg
     * @param item
     * @param make
     * @param color
     * @param condition
     * @param text
     * @return
     */
    public String createCommonAreaAsset(String location, String area, String asset, String assetCatg, String item, String make, String color, String condition, String text) {
        click(newAssetButton, "Click on Assets Button");
        explicitWait(5);
        selectLocationType(location);
        selectArea(area);
        selectAsset(asset);
        explicitWait(2);
        //selectDropDown(assetLocationDropDown,assetLocationDropDownOptions,"Bedroom");
        selectAssetCategory(assetCatg);
        explicitWait(2);
        selectItem(item);
        selectMake(make);
        selectColor(color);
        selectCondition(condition);
        explicitWait(2);
        String serialNumber = "SN" + generateRandomCharsNumbers();
        String assetNumber = "asset" + generateRandomCharsNumbers();
        System.out.println("Number" + assetNumber);
        sendKeys(serialNumberText, serialNumber, "");
        sendKeys(assetNumberText, assetNumber, "");
        sendKeys(modelText, "444", "Entered the model data");
        sendKeys(PoNumberText, "123", "");
        click(datePurchasedCalendar, "");

        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date purchased ')]/..//raul-date-picker//table//*[contains(@class,'is-today')]/../td[1]")).click();

        click(dateInstalledCalendar, "click on Date Installed calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date installed ')]/..//raul-date-picker//table//td[@class='is-today']/../td[1]")).click();
        explicitWait(2);
        click(warrantyExpirationDateCalendar, "click on warranty expiration calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Warranty expiration date ')]/..//raul-date-picker//table//td[@class='is-today']/button")).click();
        explicitWait(2);
        click(lastInspectionDateCalendar, "click on last Inspection calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),' Last inspection date ')]/..//raul-date-picker//table//td[@class='is-today']/../td[1]")).click();
        explicitWait(2);
        sendKeys(purchasePriceText, "120.00", "entered the Purchase Price");
        explicitWait(2);
        jsClick(assetSubmitButton, "click on Asset Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");

        System.out.println("Print" + toastMessageContent.getText());
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset created successfully!"), "toast message");
        softAssert.assertAll();
        WebElement ele = driver.findElement(By.xpath("(//app-assets/app-new-asset/app-duplicate-assets-aside-panel/raul-aside//span[text()=' Close '])[3]"));
        if (ele.isDisplayed()) {
            explicitWait(2);
            jsClick(ele, "click on close");
        }
        explicitWait(10);
        sendKeys(txtSearchButton, assetNumber, "Search criteria based on Asset Number");
        explicitWait(5);
        keyBoardEvents("ENTER");
        isDuplicateAssetPageDisplayed();
        click(assetNumberFirstRecord, "");

        WebElement icon = driver.findElement(By.cssSelector("app-page-header app-raul-action raul-icon i"));
        jsClick(icon, "icon");
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

        String expectedColumns[] = {"Edit Asset", "Retire Asset", "Transfer Asset", "Print Barcode", "Print asset record"};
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
        WebElement continueBtn = driver.findElement(By.xpath("//app-asset-details/app-open-service-retire-asset//span[text()=' Continue ']/..//../button"));
        boolean flag = continueBtn.isDisplayed();
        boolean flag1 = continueBtn.isEnabled();
        System.out.println("1" + flag);
        System.out.println("2" + flag1);

           /* if(flag)
            {
                jsClick(continueBtn,"");
            }
            if (flag1)
            {
                click(continueBtn,"");
            }
            explicitWait(3);*/


         /*   driver.findElement(By.xpath("(//app-asset-details//app-open-service-retire-asset//app-retire-assets)//raul-aside//label[contains(text(),'Retired date *')]/../raul-date-picker/raul-input")).click();
            driver.findElement(By.xpath("(//app-asset-details//app-open-service-retire-asset//app-retire-assets)//raul-aside//label[contains(text(),'Retired date *')]/..//raul-date-picker//table//td[@class='is-today']")).click();
       explicitWait(2);
            driver.findElement(By.xpath("//app-asset-details//app-open-service-retire-asset//app-retire-assets//raul-aside//span[text()=' Retire ']/../..//button")).click();
            */
        scrollToBottomOfPage();
        driver.findElement(By.xpath("(//app-asset-details//app-retire-assets)[2]//raul-aside//label[contains(text(),'Retired date *')]/../raul-date-picker/raul-input")).click();
        driver.findElement(By.xpath("(//app-asset-details//app-retire-assets)[2]//raul-aside//label[contains(text(),'Retired date *')]/..//raul-date-picker//table//td[@class='is-today']")).click();
        driver.findElement(By.xpath("(//app-asset-details//app-retire-assets//raul-aside//span[text()=' Retire ']/../..//button)[2]")).click();
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");

        System.out.println("Print" + toastMessageContent.getText());
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset Retired!"), "toast message");
        softAssert.assertAll();

        return assetNumber;

    }

    /**
     * this method is used to search the basic criteria either asset number etc..
     *
     * @param value-asset number value
     */
    public void searchValue(String value) {
        explicitWait(12);
        txtSearchButton.clear();
        sendKeys(txtSearchButton, value, "Search criteria based on Asset Number");
        keyBoardEvents("ENTER");


    }

    /**
     * This method is used to verify the status for a particular row in the Grid
     *
     * @param status
     */
    public void verifyStatus(String status, String index) {
        explicitWait(3);
        ValidateData("Verify the status", driver.findElement(By.xpath("//app-assets//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[" + index + "]/div")).getText(), status);
    }

    /**
     * Verify Location
     *
     * @param location
     */
    public void verifyLocation(String location) {
        explicitWait(3);
        int location1 = getColumnNumberByCell("Location");
        ValidateContainsData("Verify the Location", location, driver.findElement(By.xpath("//app-assets//app-common-server-side-table//div[@class='container-loaderfit']//table//tbody//tr[1]//td[" + location1 + "]/div")).getText());
    }

    /**
     * Verify asset table record Property value
     *
     * @param property
     */
    public void verifyassetTblProperty(String property) {
        explicitWait(3);
        for (WebElement row : assetPageCommonServerTableRows) {
            WebElement cells = row.findElement(By.xpath("./td[2]/div"));
            String cellValue = cells.getText().trim();
            ValidateContainsData("Verify the Property", property, cellValue);
        }
    }

    /**
     * Verify asset table record Number value
     *
     * @param number
     */
    public void verifyNumber(String number) {
        explicitWait(3);
        int number1 = getColumnNumberByCell("Number");
        for (WebElement row : assetPageCommonServerTableRows) {
            ValidateContainsData("Verify the Number", number, row.findElement(By.xpath(".//td[" + number1 + "]/div/a")).getText());
        }
    }

    /**
     * Verify asset table record Item value
     *
     * @param item
     */
    public void verifyItem(String item) {
        explicitWait(3);
        int item1 = getColumnNumberByCell("Item");
        for (WebElement row : assetPageCommonServerTableRows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            String cellValue = cells.get(item1 - 1).getText().trim();
            ValidateContainsData("Verify the Number", item, cellValue);
        }
    }

    /**
     * Verify no items
     */
    public void verifyNoItems() {
        explicitWait(3);
        WebElement ele = driver.findElement(By.cssSelector("app-assets app-common-server-side-table:first-child >div.container-loaderfit>div >raul-simple-table:first-child div p"));
        ValidateData("Verify No records", ele.getText().trim(), "No items.");
    }


    public void verifyLocationInGeneral(String location) {
        explicitWait(3);

        ValidateData("Verify the Location in General", driver.findElement(By.xpath("//app-asset-details//app-asset-general//div[2]/div[5]/raul-list-item/raul-list-item-subtitle")).getText(), location);

    }

     /* this method is used to get the asset type value from the Asset details page
            Example AssetId Location Category Item*/

    public String getAssetTypeValue(String assetType) {
        explicitWait(3);

        String assetTypeValue = driver.findElement(By.xpath("//app-asset-details//app-asset-general//raul-list-item[@class='hydrated']/raul-list-item-title[text()='" + assetType + "']/..//raul-list-item-subtitle")).getText();
        return assetTypeValue;

    }

    public void verifyLocationAsset(String location) {
        explicitWait(3);
        ValidateContainsData("Verify the Location in General", location, driver.findElement(By.xpath("//app-asset-details//app-asset-general//div[2]/div[4]/raul-list-item/raul-list-item-subtitle")).getText());
    }

    /**
     * This method is used to verify that No records displaying
     */
    public void noRecords() {
        String noData = driver.findElement(By.cssSelector("app-assets app-common-server-side-table >div.container-loaderfit >div >raul-simple-table:first-child div p")).getText();
        ValidateData("Verify the Records", noData, "No items.");
    }

    /**
     * verify the grid criteria
     *
     * @param colNo
     * @param actualValue
     */
  /*  public void validateDynamicTable(String colNo,String actualValue)
    {
        WebElement rightArrow=driver.findElement(By.xpath("(//div[@class='container-loaderfit']//*[@icon='arrow-right-v'])[1]"));

        moveToElement(rightArrow);
        explicitWait(5);
        WebElement ele=driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@aria-label='Next Entries']/..//div//div/input"));
        int value= Integer.parseInt(ele.getAttribute("max"));
        System.out.println("value"+ value);

        for(int i=0;i<value;i++)
        {
            explicitWait(5);
            System.out.println("Loop"+i);
            scrollToTopOfPage();
            explicitWait(15);
            List<WebElement>  rows=driver.findElements(By.cssSelector("app-assets> div > app-common-server-side-table > div > div.r-w-full > raul-simple-table > table > tbody > tr td:nth-child("+colNo+")"));
            System.out.println("rows" + rows.size());
            for(int j=0;j<rows.size();j++)
            {
                ValidateContainsData("Validate the Grid Values",getText(rows.get(j)),actualValue);
            }
            rightArrow=driver.findElement(By.xpath("(//div[@class='container-loaderfit']//*[@icon='arrow-right-v'])[1]"));
            moveToElement(rightArrow);
            jsClick(rightArrow,"");
            explicitWait(10);
        }
    }*/
    public void validateDynamicTable(String colNo, String actualValue) {
        explicitWait(8);
        List<WebElement> rowsCount = driver.findElements(By.cssSelector("app-assets> div > app-common-server-side-table > div > div.r-w-full > raul-simple-table > table > tbody > tr"));
        if (rowsCount.size() == 0) {
            explicitWait(5);
            String x = noItemsText.getText().trim();
            ValidateData("Verify that No rows are displaying with search criteria", noItemsText.getText().trim(), "No items.");

        } else {
            WebElement rightArrow = driver.findElement(By.xpath("(//div[@class='container-loaderfit']//*[@icon='arrow-right-v'])[1]"));

            moveToElement(rightArrow);
            explicitWait(5);
            WebElement ele = driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@aria-label='Next Entries']/..//div//div/input"));
            int value = Integer.parseInt(ele.getAttribute("max"));
            System.out.println("value" + value);

            for (int i = 0; i < 1; i++) {
                explicitWait(5);
                System.out.println("Loop" + i);
                scrollToTopOfPage();
                explicitWait(10);
                List<WebElement> rows = driver.findElements(By.cssSelector("app-assets> div > app-common-server-side-table > div > div.r-w-full > raul-simple-table > table > tbody > tr td:nth-child(" + colNo + ")"));
                System.out.println("rows" + rows.size());
                for (int j = 0; j < rows.size(); j++) {
                    ValidateContainsData("Validate the Grid Values", getText(rows.get(j)), actualValue);
                }
                rightArrow = driver.findElement(By.xpath("(//div[@class='container-loaderfit']//*[@icon='arrow-right-v'])[1]"));
                moveToElement(rightArrow);
                jsClick(rightArrow, "");
                explicitWait(10);
            }
        }
    }

    public void clickFirstRecord() {
        explicitWait(2);
        jsClick(assetNumberFirstRecord, "");
    }

    public void clickAsset(String text) {
        explicitWait(3);
        WebElement icon = driver.findElement(By.cssSelector("app-common-server-side-table app-raul-action raul-icon i"));
        jsClick(icon, "icon");
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

        String expectedColumns[] = {"Edit Asset", "Retire Asset", "Transfer Asset", "Print asset record", "Print Barcode"};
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
        explicitWait(3);
    }

    public String createSingleUnitAsset(String location, String building, String unit, String asset, String assetCatg, String item, String make, String color, String condition) throws Exception {
        explicitWait(5);
        click(newAssetButton, "Click on Assets Button");
        // wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//app-assets/app-new-asset//span[text()=' Submit ']/ancestor::raul-button")));

        /*String startDate = getDateToday("dd MMM yyyy");
        Date date1 = new SimpleDateFormat("dd MMM yyyy").parse(startDate);
        Date strDate = addDays(date1, -1);
        DateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy");
        String endDate = dateFormat.format(strDate);*/

        selectLocationType(location);
        selectBuildingType(building);

        selectUnitType(unit);
        selectAsset(asset);
        // explicitWait(5);
        //selectAssetLocation("Bedroom");
        selectAssetCategory(assetCatg);
        explicitWait(3);
        selectItem(item);
        selectMake(make);
        selectColor(color);
        explicitWait(3);
        sendKeys(modelText, "123SNO", "entered the Model");
        explicitWait(3);
        selectCondition(condition);

        explicitWait(2);
        serialNumber = "SN" + generateRandomCharsNumbers();
        String assetNumber = "asset" + generateRandomCharsNumbers();
        System.out.println("Number" + assetNumber);
        explicitWait(2);
        sendKeys(serialNumberText, serialNumber, "");
        sendKeys(assetNumberText, assetNumber, "");
        sendKeys(addAssetNotesText, "Auto Asset", "Asset Notes Entered");
        explicitWait(2);
        // Date strDate1 = addDays(date1, 2);
        // String endDate1 = dateFormat.format(strDate1);
        // sendKeys(dateInstalledCalendar, endDate, "Entered installed calendar");
        // keyBoardEvents("TAB");

        selectDatePurchase();
        selectInstalledDate();
        selectwarrantyExpirationDate();
        selectLastInspectionDate();

        sendKeys(PoNumberText, "123455", "entered the PO Number");
        sendKeys(costToReplaceText, "120.00", "'entered Cost to replace value'");
        sendKeys(purchasePriceText, "120.00", "entered the Purchase Price");
        explicitWait(2);
        sendKeys(addNotesText, "Notes Test", "entered the Notes data");
        jsClick(assetSubmitButton, "click on Asset Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");

        System.out.println("Print" + toastMessageContent.getText());
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset created successfully!"), "toast message");
        softAssert.assertAll();
        explicitWait(5);
        WebElement ele = driver.findElement(By.xpath("(//app-assets/app-new-asset/app-duplicate-assets-aside-panel/raul-aside//span[text()=' Close '])[3]"));
        if (ele.isDisplayed()) {
            explicitWait(2);
            jsClick(ele, "click on close");
        }
        return assetNumber;
    }


    /**
     * verify the Readonly data
     *
     * @param assetNumber
     * @param item
     * @param from
     */
    public void validateTransferAssetReadOnlyFields(String assetNumber, String item, String from) {
        String expectedTiles[] = {"Asset number", "Item", "Transfer from"};
        String expectedValues[] = {assetNumber, item, from};

        if (transferAssetLabelHeaders.size() == expectedTiles.length) {
            for (int i = 0; i < transferAssetLabelHeaders.size(); i++) {
                ValidateData("Verify the Labels", getText(transferAssetLabelHeaders.get(i)), expectedTiles[i]);

            }
        }
        if (transferAssetLabelValues.size() == expectedValues.length) {
            for (int i = 0; i < transferAssetLabelValues.size(); i++) {
                ValidateContainsData("Verify the Label values", expectedValues[i], getText(transferAssetLabelValues.get(i)));
            }
        }

    }

    public void transferAssetToCommonArea(String text) {
        explicitWait(3);
        isElementDisplayed(transferToUnitDropDown, "");
        // isElementDisplayed(transferToBuildingDropDown,"");
        //isElementPresent(transferToCommonAreaDropDown,"");
        explicitWait(3);
        selectTransferLocation("Common area");
        explicitWait(3);
        isElementDisplayed(transferToCommonAreaDropDown, "");
        selectTransferCommonArea(text);
        sendKeys(transferCommentsText, "Transfer to Common area", "Transfer to common area from single unit");
        jsClick(transferButton, "Click on Transfer button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset Transferred!"), "toast message");
        softAssert.assertAll();
    }

    public void transferAssetToSingle(String building, String unit) {
        explicitWait(3);
        isElementDisplayed(transferToUnitDropDown, "");
        isElementDisplayed(transferToBuildingDropDown, "");
        //isElementPresent(transferToCommonAreaDropDown,"");
        explicitWait(3);
        selectTransferLocation("Single unit");
        explicitWait(3);
        VerifyTransferAssetFields("Single Unit");
        selectTransferBuilding(building);
        selectTransferUnit(unit);
        sendKeys(transferCommentsText, "Transfer to Common area", "Transfer to common area from single unit");
        jsClick(transferButton, "Click on Transfer button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset Transferred!"), "toast message");
        softAssert.assertAll();
    }

    public String createAreaAsset(String location, String area, String asset, String assetCatg, String item, String make, String color, String condition) {
        click(newAssetButton, "Click on Assets Button");
        explicitWait(5);
        selectLocationType(location);
        selectArea(area);
        selectAsset(asset);
        //selectDropDown(assetLocationDropDown,assetLocationDropDownOptions,"Bedroom");
        selectAssetCategory(assetCatg);
        explicitWait(2);
        selectItem(item);
        selectMake(make);
        selectColor(color);
        selectCondition(condition);
        explicitWait(2);
        String serialNumber = "SN" + generateRandomCharsNumbers();
        String assetNumber = "asset" + generateRandomCharsNumbers();
        System.out.println("Number" + assetNumber);
        sendKeys(serialNumberText, serialNumber, "");
        sendKeys(assetNumberText, assetNumber, "");
        sendKeys(modelText, "123", "");

        click(datePurchasedCalendar, "Click on Date Purchased Calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date purchased ')]/..//raul-date-picker//table//td[@class='is-today']/../td[1]")).click();
        explicitWait(2);
        click(dateInstalledCalendar, "click on Date Installed calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date installed ')]/..//raul-date-picker//table//td[@class='is-today']/../td[1]")).click();
        explicitWait(2);
        click(warrantyExpirationDateCalendar, "click on warranty expiration calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Warranty expiration date ')]/..//raul-date-picker//table//td[@class='is-today']/button")).click();
        explicitWait(2);
        click(lastInspectionDateCalendar, "click on last Inspection calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Last inspection date ')]/..//raul-date-picker//table//td[@class='is-today']/../td[1]")).click();
        explicitWait(2);
        sendKeys(purchasePriceText, "120.00", "entered the Purchase Price");
        sendKeys(PoNumberText, "1234", "entered the Purchase Price");

        explicitWait(2);
        jsClick(assetSubmitButton, "click on Asset Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");

        System.out.println("Print" + toastMessageContent.getText());
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset created successfully!"), "toast message");
        softAssert.assertAll();
        explicitWait(3);
        WebElement ele = driver.findElement(By.xpath("(//app-assets/app-new-asset/app-duplicate-assets-aside-panel/raul-aside//span[text()=' Close '])[3]"));
        if (ele.isDisplayed()) {
            explicitWait(2);
            jsClick(ele, "click on close");
        }
        explicitWait(3);


        return assetNumber;


    }

    /**
     * Validate the Filed labels in General Section
     */
    public void validateFields(String assetNumber, String assetId, String propertyName, String locationCommonValue, String buildingNumber, String unitNumber, String apartmentNumber, String locationValue) throws ParseException {

        explicitWait(5);
        /*Calendar datePlus1Days = getDateFromCurrentDate(0, 0, 0);
        System.out.println(convertCalenderToString(datePlus1Days, dtFormat));*/

        /*Calendar dateNegative1Days = getDateFromCurrentDate(0, 0, -2);
        System.out.println(convertCalenderToString(dateNegative1Days, "dd/MM/yyyy"));*/

       /* String startDate = getDateToday(dtFormat);
        Date date1 = new SimpleDateFormat(dtFormat).parse(startDate);
        Date strDate = addDays(date1, -1);
        DateFormat dateFormat = new SimpleDateFormat(dtFormat);
        String endDate = dateFormat.format(strDate);*/

        String location = null;
        String make = null;
        if (locationValue.equalsIgnoreCase("Common area")) {
            location = locationCommonValue;
            make = "Whirlpool";
        } else if (locationValue.equalsIgnoreCase("Single unit")) {
            location = buildingNumber + "-" + unitNumber.replaceAll(".*?(\\d+).*", "$1");
            make = "Whirlpool";
        } else if (locationValue.equalsIgnoreCase("Apartment")) {
            location = "Apt " + apartmentNumber;
            make = "LG";
        }

        String expectedTiles[] = {"Asset ID", "Number", "Status", "Property", "Location", "Asset location", "Asset category", "Item", "Make", "Model", "Serial number", "Color", "Condition", "Last service date", "Purchased date", "Installed date", "Warranty expiration", "Last inspection date", "PO number", "Purchase price", "Cost to replace", "Capital Account", "Accumulated Depreciation Account", "Depreciation Expense Account", "Expected Useful Life", "End of Life", "Fuel Type", "Asset notes"};
        String expectedValues[] = {assetId, assetNumber, "Active", propertyName, location, "Bedroom", "Flooring", "Carpet", make, "123SNO", serialNumber, "White", "Poor", "", PurchasedCalender, installedCalendar, warrantyExpiration, lastInspection, "123455", "$120.00", "$120.00", "", "", "", "", "Auto Asset"};

        if ((generalTabLabels.size() - 3) == expectedTiles.length) {
            for (int i = 0; i < (generalTabLabels.size() - 3); i++) {
                explicitWait(1);
                System.out.println(getText(generalTabLabels.get(i))+" "+expectedTiles[i]);
                ValidateData("Verify the Labels", getText(generalTabLabels.get(i)), expectedTiles[i]);

            }
        }

        System.out.println("check" + generalTabLabelValues.size());
        System.out.println("check" + expectedValues.length);
        if ((generalTabLabelValues.size() - 3) == expectedValues.length) {
            for (int i = 0; i < (generalTabLabelValues.size() - 3); i++) {
                explicitWait(1);
                System.out.println(getText(generalTabLabelValues.get(i))+" "+expectedTiles[i]);
                ValidateData("Verify the Label values", getText(generalTabLabelValues.get(i)), expectedValues[i]);

            }
        }

    }


    public void verifyDownForMaintenance() {
        driver.getPageSource().contains("Down for Maintenance");
    }

    public void verifyFieldRequired() {
        driver.getPageSource().contains("This field is required!");
    }

    /**
     * method is used to verify the Text
     *
     * @param text
     */
    public void verify(String text) {
        driver.getPageSource().contains(text);
    }

    public void assetCategoryDropdownSelect(String text) {
        explicitWait(2);
        click(editAssetCategoryDropDown, "Click on 'Asset Category DropDown'");
        explicitWait(3);
        click(editAssetCategoryDropDownOptions.get(1), text);
    }

    public void assetItemEditDropdownSelectFirst(String text) {
        explicitWait(2);
        click(editAssetItemDropDown, "Click on 'Asset Category DropDown'");
        explicitWait(3);
        click(editAssetItemDropDownOptions.get(1), text);

    }

    /**
     * This method is used to click the button
     */
    public void clickButton(WebElement button, String logComment) {
        button.click();
    }

    public void sendComments(String value, String logComment) {
        sendKeys(transferCommentsText, value, logComment);
    }

    public void insertRetireDate() throws ParseException {

        String startDate = getDateToday("dd MMM yyyy");
        Date date = new SimpleDateFormat("dd MMM yyyy").parse(startDate);
        Date strDate = addDays(date, 0);
        DateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy");
        String endDate = dateFormat.format(strDate);

        jsScroll(dateRetiredCalendar);
        System.out.println(endDate);
        explicitWait(2);
        click(dateRetiredCalendar, " Retired date calendar ");
        driver.findElement(By.xpath("(//app-assets//app-retire-assets)[3]//label[contains(text(),' Retired date ')]/..//raul-date-picker//table//td[@class='is-today']")).click();
        /*sendKeys(dateRetiredCalendar,endDate,"Insert date retired");
        //dateRetiredCalendar.sendKeys(endDate);*/
        click(dateRetiredCalendar, " Retired date calendar");
    }

    public boolean containsMessage(String msg) {
        if (driver.getPageSource().contains(msg)) {
            return true;
        } else {
            return false;
        }
    }

    public void selectAssetStatusDownForMaintenance(String text) {
        explicitWait(3);
        click(assetStatusDropDown, "Click on 'Transfer AssetStatus'");
        explicitWait(3);
        click(assetStatusDropDownOptions.get(1), text);
    }

    public String createCommonArea(String location, String area, String asset, String assetCatg, String item, String make, String color, String condition, String text) {
        explicitWait(5);
        click(newAssetButton, "Click on Assets Button");
        explicitWait(5);
        selectLocationType(location);
        selectArea(area);
        selectAsset(asset);
        selectAssetCategory(assetCatg);
        selectItem(item);
        selectMake(make);
        sendKeys(modelText, "444", "Entered the model data");

        selectColor(color);
        selectCondition(condition);
        explicitWait(2);
        String serialNumber = "SN" + generateRandomCharsNumbers();
        String assetNumber = "asset" + generateRandomCharsNumbers();
        System.out.println("Number" + assetNumber);
        sendKeys(serialNumberText, serialNumber, "");
        sendKeys(assetNumberText, assetNumber, "");

        click(datePurchasedCalendar, "");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date purchased ')]/..//raul-date-picker//table//*[contains(@class,'is-today')]/../td[1]")).click();
        explicitWait(2);


        click(dateInstalledCalendar, "click on Date Installed calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date installed ')]/..//raul-date-picker//table//*[contains(@class,'is-today')]/../td[1]")).click();
        explicitWait(2);
        click(warrantyExpirationDateCalendar, "click on warranty expiration calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Warranty expiration date ')]/..//raul-date-picker//table//td[@class='is-today']/button")).click();
        explicitWait(2);
        click(lastInspectionDateCalendar, "click on last Inspection calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),' Last inspection date ')]/..//raul-date-picker//table//*[contains(@class,'is-today')]/../td[1]")).click();
        explicitWait(2);
        sendKeys(purchasePriceText, "120.00", "entered the Purchase Price");
        explicitWait(2);
        sendKeys(PoNumberText, "120.00", "entered the Purchase Price");

        jsClick(assetSubmitButton, "click on Asset Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");

        System.out.println("Print" + toastMessageContent.getText());
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset created successfully!"), "toast message");
        softAssert.assertAll();
        explicitWait(3);
        WebElement ele = driver.findElement(By.xpath("(//app-assets/app-new-asset/app-duplicate-assets-aside-panel/raul-aside//span[text()=' Close '])[3]"));
        if (ele.isDisplayed()) {
            explicitWait(2);
            jsClick(ele, "click on close");
        }
        explicitWait(3);

        return assetNumber;

    }

    public String purchaseDate() {
        scrollDown();
        moveToElement(purchaseDateTxt);
        String dt1 = getPreviousDate(prodDtFormat, 10);
        String dt2 = getFutureDate(prodDtFormat, 10);
        String dt3 = getPreviousDate(prodDtFormat, 0);
        purchaseDateTxt.click();
        sendKeys(purchaseDateTxt, dt1 + " - " + dt2, "enter purchase date");
        System.out.println(dt1 + " - " + dt2);
        explicitWait(4);
        keyBoardEvents("ENTER");
        keyBoardEvents("ENTER");
    /* keyBoardEvents("TAB");
        click(findButton,"");*/
        //25/11/2024 - 26/11/2024
        //11/15/2024 - 12/05/2024


        explicitWait(5);
        WebElement ele = driver.findElement(By.xpath("//app-assets//raul-paging-bar//div//div[2]"));
        String assetsCount = ele.getText();
        int ch = assetsCount.indexOf("of");

        String count = assetsCount.substring(ch + 2, assetsCount.length());
        return count;
    }

    public void ClickFind() {
        moveToElement(findButton);
        click(findButton, "");
    }

    public void verifyToastMessage(String message) {
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        ValidateContainsData("Verify the warning toast message", getText(toastMessageContent), message);
        explicitWait(2);
    }

    /**
     * Used to close the duplicate asset page
     */
    public void isDuplicateAssetPageDisplayed() {
        try {
            WebElement ele = driver.findElement(By.xpath("(//app-assets/app-new-asset/app-duplicate-assets-aside-panel/raul-aside//span[text()=' Close '])[3]"));
            if (ele.isDisplayed()) {
                explicitWait(2);
                jsClick(ele, "click on close");
            }
            explicitWait(3);
        } catch (Exception ex) {
            System.out.println("Duplicate Asset Page is not displayed");
        }
    }

    public String createApartment(String location, String building, String asset, String assetCatg, String item, String make, String color, String condition, String text) {
        click(assetButton, "Click on Assets Button");
        explicitWait(2);

        selectLocationType(location);
        /*click(apartmentTypeDropDown,"");

        List<WebElement> loc=driver.findElements(By.xpath("//app-new-asset//raul-aside-body//label[contains(text(),'Apartment *')]/..//div[@class='r-select__menu__body']//raul-option//div/div"));
        wait.until(ExpectedConditions.attributeContains(loc.get(0),"title",building));
        //explicitWait(2);*/
        selectDropDown(apartmentTypeDropDown, apartmentTypeDropDownOptions, building);
        selectAsset(asset);
        selectAssetCategory(assetCatg);

        selectItem(item);
        selectMake(make);
        selectColor(color);
        selectCondition(condition);

        serialNumber = "SN" + generateRandomCharsNumbers();
        String assetNumber = "asset" + generateRandomCharsNumbers();
        System.out.println("Number" + assetNumber);

        sendKeys(modelText, "454", "");
        sendKeys(serialNumberText, serialNumber, "");
        sendKeys(assetNumberText, assetNumber, "");


        sendKeys(purchasePriceText, "120.00", "entered the Purchase Price");
        click(datePurchasedCalendar, "click on Date Purchased Calendar");
        explicitWait(2);
        jsClick(driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),' Date purchased ')]/..//raul-icon[@icon='arrow-left-v']//i")), "");
        explicitWait(2);
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),' Date purchased ')]/..//div[@class='pika-single']//*[@data-day='10']")).click();
        explicitWait(2);
        click(dateInstalledCalendar, "click on Date Installed calendar");
        jsClick(driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date installed')]/..//raul-icon[@icon='arrow-left-v']//i")), "");
        explicitWait(2);
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date installed')]/..//div[@class='pika-single']//*[@data-day='10']")).click();
        explicitWait(2);
        click(warrantyExpirationDateCalendar, "click on warranty expiration calendar");
        jsClick(driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Warranty expiration date')]/..//raul-icon[@icon='arrow-right-v']//i")), "");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Warranty expiration date')]/..//div[@class='pika-single']//*[@data-day='10']")).click();
        explicitWait(2);
        click(lastInspectionDateCalendar, "click on last Inspection calendar");
        jsClick(driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Last inspection date')]/..//raul-icon[@icon='arrow-left-v']//i")), " ");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Last inspection date')]/..//div[@class='pika-single']//*[@data-day='10']")).click();

        jsClick(assetSubmitButton, "click on Asset Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");

        System.out.println("Print" + toastMessageContent.getText());
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset created successfully!"), "toast message");
        softAssert.assertAll();

        WebElement ele = driver.findElement(By.xpath("(//app-assets/app-new-asset/app-duplicate-assets-aside-panel/raul-aside//span[text()=' Close '])[3]"));
      /*  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(ele));*/
        if (ele.isDisplayed()) {
            explicitWait(2);
            jsClick(ele, "click on close");
        }
        explicitWait(3);
        return assetNumber;

    }

    public String createApartmentWithDates(String location, String building, String asset, String assetCatg, String item, String make, String color, String condition, String text) {
        click(assetButton, "Click on Assets Button");
        explicitWait(5);
        selectLocationType(location);
        selectDropDown(apartmentTypeDropDown, apartmentTypeDropDownOptions, building);

        explicitWait(2);
        selectAsset(asset);
        selectAssetCategory(assetCatg);
        explicitWait(3);
        selectItem(item);
        selectMake(make);
        selectColor(color);
        selectCondition(condition);
        explicitWait(2);
        serialNumber = "SN" + generateRandomCharsNumbers();
        String assetNumber = "asset" + generateRandomCharsNumbers();
        System.out.println("Number" + assetNumber);
        explicitWait(3);
        sendKeys(modelText, "454", "");
        sendKeys(serialNumberText, serialNumber, "");
        sendKeys(assetNumberText, assetNumber, "");
        click(datePurchasedCalendar, "");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date purchased ')]/..//raul-date-picker//table//td[@class='is-today']/../td[1]")).click();
        explicitWait(2);
        click(dateInstalledCalendar, "click on Date Installed calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date installed ')]/..//raul-date-picker//table//td[@class='is-today']/../td[1]")).click();
        explicitWait(2);
        click(warrantyExpirationDateCalendar, "click on warranty expiration calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Warranty expiration date ')]/..//raul-date-picker//table//td[@class='is-today']/button")).click();
        explicitWait(2);
        click(lastInspectionDateCalendar, "click on last Inspection calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),' Last inspection date ')]/..//raul-date-picker//table//td[@class='is-today']/../td[1]")).click();
        explicitWait(2);


        sendKeys(purchasePriceText, "120.00", "entered the Purchase Price");
        explicitWait(2);
        jsClick(assetSubmitButton, "click on Asset Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");

        System.out.println("Print" + toastMessageContent.getText());
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset created successfully!"), "toast message");
        softAssert.assertAll();
        explicitWait(3);
        WebElement ele = driver.findElement(By.xpath("(//app-assets/app-new-asset/app-duplicate-assets-aside-panel/raul-aside//span[text()=' Close '])[2]"));
        if (ele.isDisplayed()) {
            explicitWait(2);
            jsClick(ele, "click on close");
        }
        explicitWait(3);

        return assetNumber;

    }

    public String createCommonAreaWoutDates(String location, String area, String asset, String assetCatg, String item, String make, String color, String condition, String text) {
        explicitWait(5);
        click(newAssetButton, "Click on Assets Button");
        explicitWait(5);
        selectLocationType(location);
        selectArea(area);
        selectAsset(asset);
        selectAssetCategory(assetCatg);
        selectItem(item);
        selectMake(make);
        sendKeys(modelText, "444", "Entered the model data");

        selectColor(color);
        selectCondition(condition);
        explicitWait(2);
        String serialNumber = "SN" + generateRandomCharsNumbers();
        String assetNumber = "asset" + generateRandomCharsNumbers();
        System.out.println("Number" + assetNumber);
        sendKeys(serialNumberText, serialNumber, "");
        sendKeys(assetNumberText, assetNumber, "");

        sendKeys(purchasePriceText, "120.00", "entered the Purchase Price");
        explicitWait(2);
        sendKeys(PoNumberText, "120.00", "entered the Purchase Price");

        jsClick(assetSubmitButton, "click on Asset Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");

        System.out.println("Print" + toastMessageContent.getText());
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset created successfully!"), "toast message");
        softAssert.assertAll();
        explicitWait(3);
//
//        WebElement ele=driver.findElement(By.xpath("(//app-assets/app-new-asset/app-duplicate-assets-aside-panel/raul-aside//span[text()=' Close '])[2]"));
//        if(ele.isDisplayed())
//        {
//            explicitWait(2);
//            jsClick(ele,"click on close");
//        }
        isDuplicateAssetPageDisplayed();
        explicitWait(3);

        click(filterButton, "");
        sendKeys(serialNumberFilterTxt, serialNumber, "");
        click(findButton, "");
        explicitWait(2);
        assetNumber = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[1]//a")).getText();
        return assetNumber;

    }

    public String createSingleUnitAssetWoutDates(String location, String building, String unit, String asset, String assetCatg, String item, String make, String color, String condition) throws ParseException, InterruptedException {
        click(newAssetButton, "Click on Assets Button");
        explicitWait(5);

        String startDate = getDateToday("dd MMM yyyy");
        Date date1 = new SimpleDateFormat("dd MMM yyyy").parse(startDate);
        Date strDate = addDays(date1, -1);
        DateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy");
        String endDate = dateFormat.format(strDate);

        selectLocationType(location);
        selectBuildingType(building);
        selectUnitType(unit);
        selectAsset(asset);
        selectAssetCategory(assetCatg);
        selectItem(item);
        selectMake(make);
        selectColor(color);
        sendKeys(modelText, "123SNO", "entered the Model");
        selectCondition(condition);
        explicitWait(2);
        Date strDate1 = addDays(date1, 2);
        String endDate1 = dateFormat.format(strDate1);
        sendKeys(dateInstalledCalendar, endDate, "Entered installed calendar");
        keyBoardEvents("TAB");
        explicitWait(2);
        serialNumber = "SN" + generateRandomCharsNumbers();
        String assetNumber = "asset" + generateRandomCharsNumbers();
        System.out.println("Number" + assetNumber);
        explicitWait(2);
        sendKeys(serialNumberText, serialNumber, "");
        sendKeys(assetNumberText, assetNumber, "");


        sendKeys(PoNumberText, "123455", "entered the PO Number");
        sendKeys(costToReplaceText, "120.00", "'entered Cost to replace value'");
        sendKeys(purchasePriceText, "120.00", "entered the Purchase Price");
        explicitWait(2);
        sendKeys(addNotesText, "Notes Test", "entered the Notes data");
        jsClick(assetSubmitButton, "click on Asset Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");

        System.out.println("Print" + toastMessageContent.getText());
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset created successfully!"), "toast message");
        softAssert.assertAll();
        explicitWait(5);
        WebElement ele = driver.findElement(By.xpath("(//app-assets/app-new-asset/app-duplicate-assets-aside-panel/raul-aside//span[text()=' Close '])[2]"));
        if (ele.isDisplayed()) {
            explicitWait(2);
            jsClick(ele, "click on close");
        }
        return assetNumber;
    }

    public void SearchCriteria(String elementType, String value) {
        /*WebElement ele=driver.findElement(By.xpath("//app-asset-filters//raul-aside//raul-aside-body//raul-select[@id='"+elementType+"']//button"));
        List<WebElement> eles=driver.findElements(By.xpath("//app-asset-filters//raul-aside//raul-aside-body//raul-select[@id='"+elementType+"']//raul-option//div/div"));
        explicitWait(3);*/
        selectDropDown(buildingTypeFilterDropDown, buildingTypeFilterDropDownOptions, value);

    }

    public String createAssetWarranty(String location, String building, String asset, String assetCatg, String item, String make, String color, String condition, int days) throws ParseException, InterruptedException {
        click(assetButton, "Click on Assets Button");
        explicitWait(5);
        selectLocationType(location);
        explicitWait(2);
        selectDropDown(apartmentTypeDropDown, apartmentTypeDropDownOptions, building);
        selectAsset(asset);
        selectAssetCategory(assetCatg);
        explicitWait(3);
        selectItem(item);
        selectMake(make);
        selectColor(color);
        selectCondition(condition);
        explicitWait(2);
        serialNumber = "SN" + generateRandomCharsNumbers();
        String assetNumber = "asset" + generateRandomCharsNumbers();
        System.out.println("Number" + assetNumber);
        sendKeys(modelText, "454", "");
        sendKeys(serialNumberText, serialNumber, "");
        sendKeys(assetNumberText, assetNumber, "");
        String startDate = getUSDateToday(dtFormat);
        Date date1 = new SimpleDateFormat(dtFormat).parse(startDate);
        Date strDate = addDays(date1, 0);

        Date newDate = DateUtils.addDays(strDate, days);
        DateFormat dateFormat = new SimpleDateFormat("MMM dd,yyyy");
        String endDate = dateFormat.format(newDate);

        click(dateInstalledCalendar, "click on Date Installed calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),' Date installed ')]/..//raul-date-picker//table//td[@class='is-today']/../td[1]")).click();
        explicitWait(2);
        click(warrantyExpirationDateCalendar, "click on warranty expiration calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),' Warranty expiration date ')]/..//raul-date-picker//table//td[@class='is-today']/button")).click();
        warrantyExpirationDateCalendar.clear();
        sendKeys(warrantyExpirationDateCalendar, endDate, "enter the due date");
        keyBoardEvents("TAB");
        explicitWait(5);
        explicitWait(2);
        click(lastInspectionDateCalendar, "click on last Inspection calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),' Last inspection date ')]/..//raul-date-picker//table//td[@class='is-today']/../td[1]")).click();
        explicitWait(2);
        // sendKeys(PoNumberText,"234","");
        sendKeys(purchasePriceText, "120.00", "entered the Purchase Price");
        explicitWait(2);
        jsClick(assetSubmitButton, "click on Asset Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");

        System.out.println("Print" + toastMessageContent.getText());
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset created successfully!"), "toast message");
        softAssert.assertAll();
        explicitWait(4);
        WebElement ele = driver.findElement(By.xpath("(//app-assets/app-new-asset/app-duplicate-assets-aside-panel/raul-aside//span[text()=' Close '])[2]"));
        if (ele.isDisplayed()) {
            explicitWait(2);
            jsClick(ele, "click on close");
        }
        return assetNumber;
    }

    public void verifyCommentInActivityTab(String action, String comment) {
        explicitWait(2);
        scrollToTopOfPage();
        insActivityTab.click();
        explicitWait(2);
        By sortBtn = By.xpath("//app-asset-activity//app-common-client-side-table//raul-simple-table//table//thead//tr/th[5]//raul-grid-sorter//button");
        WebElement btn = driver.findElement(sortBtn);
        String[] expectedColumns = {"Date", "Asset Action", "User", "Updating System", "Comments"};
        if (activityTabHeaders.size() == expectedColumns.length) {
            for (int i = 0; i < activityTabHeaders.size(); i++) {
                ValidateContainsData("Validate the Grid Values", getText(activityTabHeaders.get(i)), (expectedColumns[i]));
            }
        }

        ZoneId zone1 = ZoneId.of("UTC-6");
        LocalDate now1 = LocalDate.now(zone1);
        String utc6Date = now1.format(DateTimeFormatter.ofPattern(prodDtFormat));

        if (!action.equalsIgnoreCase("Created")) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
            for (int i = 0; i < 2; i++) {
                driver.findElement(sortBtn).click();
            }
        }
        explicitWait(2);
        String[] expectedColumnValues = {utc6Date, action, userNameAut, "RP Facilities", comment};
        if (activityTabValues.size() == expectedColumnValues.length) {
            for (int i = 0; i < activityTabValues.size(); i++) {
                ValidateContainsData("Validate the Activity Grid Values", getText(activityTabValues.get(i)), (expectedColumnValues[i]));
            }
        }

    }

    public void EnterNotes(String text) {
        explicitWait(3);
        scrollToBottomOfPage();
        moveToElement(EditAssetNotesTxt);
        EditAssetNotesTxt.clear();
        sendKeys(EditAssetNotesTxt, text, "Notes text box");

    }

    public String EditAssetNumber() {
        String assetNumber = "asset" + generateRandomCharsNumbers();
        System.out.println("Number" + assetNumber);
        editAssetNumber.clear();
        sendKeys(editAssetNumber, assetNumber, "");
        return assetNumber;
    }

    public String createSingleUnitWoutBuildingAsset(String location, String unit, String asset, String assetCatg, String item, String color, String condition) throws ParseException, InterruptedException {
        explicitWait(3);
        click(newAssetButton, "Click on Assets Button");
        explicitWait(5);

        String startDate = getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        Date strDate = addDays(date1, -1);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String endDate = dateFormat.format(strDate);

        selectLocationType(location);

        selectUnitType(unit);

        selectAsset(asset);
        selectAssetCategory(assetCatg);
        explicitWait(3);
        selectItem(item);

        selectColor(color);
        explicitWait(3);

        selectCondition(condition);
        explicitWait(2);
        Date strDate1 = addDays(date1, 2);
        String endDate1 = dateFormat.format(strDate1);
        sendKeys(dateInstalledCalendar, endDate, "Entered installed calendar");
        keyBoardEvents("TAB");
        explicitWait(2);
        serialNumber = "SN" + generateRandomCharsNumbers();
        String assetNumber = "asset" + generateRandomCharsNumbers();
        System.out.println("Number" + assetNumber);
        explicitWait(2);
        sendKeys(serialNumberText, serialNumber, "");
        sendKeys(assetNumberText, assetNumber, "");
        sendKeys(addAssetNotesText, "Auto Asset", "Asset Notes Entered");

        click(datePurchasedCalendar, "Click on Purchase Calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date purchased ')]/..//raul-date-picker//table//td[@class='is-today']/../td[1]")).click();

        click(dateInstalledCalendar, "click on Date Installed calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date installed ')]/..//raul-date-picker//table//td[contains(@class,'is-today')]/../td[1]")).click();
        explicitWait(2);
        click(warrantyExpirationDateCalendar, "click on warranty expiration calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Warranty expiration date ')]/..//raul-date-picker//table//td[@class='is-today']/button")).click();
        explicitWait(2);
        click(lastInspectionDateCalendar, "click on last Inspection calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Last inspection date ')]/..//raul-date-picker//table//td[@class='is-today']/../td[1]")).click();
        explicitWait(2);
        explicitWait(2);

        sendKeys(lastInspectionDateCalendar, endDate, "click on last Inspection calendar");
        keyBoardEvents("TAB");
        sendKeys(PoNumberText, "123455", "entered the PO Number");
        sendKeys(costToReplaceText, "120.00", "'entered Cost to replace value'");
        sendKeys(purchasePriceText, "120.00", "entered the Purchase Price");
        explicitWait(2);
        sendKeys(addNotesText, "Notes Test", "entered the Notes data");
        jsClick(assetSubmitButton, "click on Asset Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");

        System.out.println("Print" + toastMessageContent.getText());
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset created successfully!"), "toast message");
        softAssert.assertAll();
        explicitWait(5);
        WebElement ele = driver.findElement(By.xpath("(//app-assets/app-new-asset/app-duplicate-assets-aside-panel/raul-aside//span[text()=' Close '])[2]"));
        if (ele.isDisplayed()) {
            explicitWait(2);
            jsClick(ele, "click on close");
        }
        return assetNumber;
    }

    public void transferAssetToCommonAreaWoBuilding() {
        explicitWait(3);
        isElementDisplayed(transferToUnitDropDown, "");
        explicitWait(3);
        selectTransferLocation("Common area");
        explicitWait(3);
        isElementDisplayed(transferToCommonAreaDropDown, "");
        selectTransferCommonArea("Pool");
        sendKeys(transferCommentsText, "Transfer to Common area", "Transfer to common area from single unit");
        jsClick(transferButton, "Click on Transfer button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset Transferred!"), "toast message");
        softAssert.assertAll();
    }

    public void transferAssetToSingleWoBuilding(String unit) {
        explicitWait(3);
        isElementDisplayed(transferToUnitDropDown, "");
        explicitWait(3);
        selectTransferLocation("Single unit");
        explicitWait(3);
        selectTransferUnit(unit);
        sendKeys(transferCommentsText, "Transfer to Common area", "Transfer to common area from single unit");
        jsClick(transferButton, "Click on Transfer button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset Transferred!"), "toast message");
        softAssert.assertAll();
    }

    public void verifyTextInGeneral(String text, String value) {
        scrollToTopOfPage();
        explicitWait(9);
        List<WebElement> rowsCount = driver.findElements(By.cssSelector("app-assets> div > app-common-server-side-table > div > div.r-w-full > raul-simple-table > table > tbody > tr"));
        if (rowsCount.size() == 0) {
            explicitWait(5);
            String x = noItemsText.getText().trim();
            ValidateData("Verify that No rows are displaying with search criteria", noItemsText.getText().trim(), "No items.");

        }
        explicitWait(4);
        clickFirstRecord();
        WebElement ele = driver.findElement(By.xpath("(//app-asset-general//raul-list-item//raul-list-item-title[text()='" + text + "']/..//raul-list-item-subtitle)[1]"));
        moveToElement(ele);
        ValidateContainsData("Verify the" + text + " in General", ele.getText(), value);
    }

    public void verifyText(String text, String value) {

        explicitWait(12);
        WebElement ele = driver.findElement(By.xpath("(//app-asset-general//raul-list-item//raul-list-item-title[text()='" + text + "']/..//raul-list-item-subtitle)[1]"));
        moveToElement(ele);
        ValidateContainsData("Verify the" + text + " in General", value, ele.getText());
    }

    /*this method is used to add files in new asset page*/

    public void addFileInNewAsset() throws AWTException {

        explicitWait(3);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", newAssetFileOpen);
        sendKeys(newAssetFileOpen, System.getProperty("user.dir") + "\\Uploads\\Test.pdf", "upload file");
        explicitWait(3);

        WebElement labelEl = wait.until(ExpectedConditions.visibilityOf(newAssetUploadedFileLabel));
        boolean isDisplayed = labelEl.isDisplayed();
        ValidateData("Verify uploaded label visibility", "true", String.valueOf(isDisplayed));
        explicitWait(3);
    }

    /**
     * Method to add files to the asset page.
     * This function scrolls to the bottom of the page, clicks the file link to open file upload dialog,
     * uploads a specified file and verifies the success toast message.
     */
    public void addFiles() {
        // Wait for 3 seconds
        explicitWait(3);

        // Scroll to the bottom of the page
        scrollToBottomOfPage();

        // Wait for 3 seconds
        explicitWait(3);

        // Click on the 'Add Files' link
        explicitWait(3);
        click(addFilesLnk, "Click on Files link");

        // Wait for 15 seconds to ensure file dialog is ready
        explicitWait(15);

        // Verify that the success toast message is displayed
        sendKeys(fileOpen, System.getProperty("user.dir") + "\\Uploads\\Test.pdf", "upload file");
        verifyToastMessage("Asset file has been uploaded successfully!");


        // Wait for 3 seconds
        explicitWait(3);
    }

    /**
     * Method to validate the options available in the file overflow menu.
     * This function retrieves the list of options from the dropdown menu and compares them
     * against the expected options ("View File", "Delete File"). It ensures that the actual
     * options match the expected options in both name and order.
     */
    public void fileOptions() {
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

        String[] expectedColumns = {"View File", "Delete File"};
        if (options.size() == expectedColumns.length) {
            for (int i = 0; i < options.size(); i++) {
                ValidateData("Validate the overflow options", getText(options.get(i)), (expectedColumns[i]));
            }
        }

    }


    public void selectAction(String text) {
        moveToElement(fileOverFlow);
        click(fileOverFlow, "click");
        for (int i = 0; i < icons.size(); i++) {
            String dropDownOption = icons.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(icons.get(i), "");
                explicitWait(2);

                break;
            }

        }
        explicitWait(3);
    }

    public void clickToAddAssetNotes() {
        explicitWait(3);
        moveToElement(generalAddNotes);
        generalAddNotes.click();
        explicitWait(2);
    }

    public void verifyAssetNotes() {
        explicitWait(2);
        String note = generateRandomCharText(260);
        leaveNote.sendKeys(note);
        String enteredText = leaveNote.getAttribute("value");
        int noteLength = enteredText.length();
        ValidateData("Validate Leave note field accepts 255 characters only", "255", String.valueOf(noteLength));
    }

    public void addAssetGeneralNotes() {
        leaveNote.clear();
        leaveNote.sendKeys("Test Asset");
        submitSrNoteBtn.click();
        verifyToastMessage("Asset Note Successfully Added!");
    }

    public void clickOnViewAllLink() {
        scrollToBottomOfPage();
        explicitWait(3);
        moveToElement(viewAllLink);
        jsClick(viewAllLink, "");
        explicitWait(2);
    }

    public void verifyCommentAssetNotesHistory(String comment) {
        if (historyTab.getAttribute("Class").contains("active")) {
            String userComment = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr//td[4]//raul-tooltip")).getText();
            ValidateData("Validate Comment entered", comment, userComment);
            driver.findElement(By.xpath("(//app-service-request-notes//raul-aside-footer//raul-button/div/button)[3]")).click();
            explicitWait(2);
        }
    }

    public void editAssetNotes(String notes) {
        explicitWait(2);
        driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr//td[5]//app-raul-action/div/button")).click();
        explicitWait(2);
        driver.findElement(By.xpath("//bs-dropdown-container//button[@title='Edit']")).click();
        editAssetNotes.clear();
        editAssetNotes.sendKeys(notes);
        submitEditAssetNotes.click();
        verifyToastMessage("Asset Note Successfully Updated!");
        String comment1 = driver.findElement(By.xpath("//app-service-request-notes//raul-simple-table//table//tbody//tr//td[4]//raul-tooltip")).getText();
        ValidateData("Validate Updated comment", comment1, notes);
        explicitWait(4);
        WebElement closeBtn = driver.findElement(By.xpath("(//app-service-request-notes//raul-aside-footer//raul-button)[2]//div//button"));
        jsClick(closeBtn, "clicked");
    }

    public void deleteAssetNotes() {
        explicitWait(2);
        List<WebElement> links = driver.findElements(By.xpath("//raul-simple-table//table//tbody//tr//td[5]//app-raul-action/div/button"));
        System.out.println("Size" + links.size());
        if (links.size() > 1) {
            for (int i = 1; i <= links.size(); i++) {
                explicitWait(2);
                driver.findElement(By.xpath("(//raul-simple-table//table//tbody//tr//td[5]//app-raul-action/div/button)[1]")).click();
                explicitWait(2);
                driver.findElement(By.xpath("//bs-dropdown-container//button[@title='Delete']")).click();
                deleteAssetNotes.click();
                verifyToastMessage("Asset Note Successfully Deleted!");
                explicitWait(2);
            }
        } else {
            driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr//td[5]//app-raul-action/div/button")).click();
            explicitWait(2);
            driver.findElement(By.xpath("//bs-dropdown-container//button[@title='Delete']")).click();
            deleteAssetNotes.click();
            verifyToastMessage("Asset Note Successfully Deleted!");
            explicitWait(2);
        }
        String message = driver.findElement(By.xpath("//app-service-request-notes-tab2//raul-simple-table//div//p")).getText();
        ValidateData("Verify deleted note is no longer displayed in the Notes History tab", "No items.", message);
        driver.findElement(By.xpath("(//app-service-request-notes//raul-aside-footer//span[text() = ' Close '])[3]/../..//button")).click();
    }

    public void verifyEnteredCommentInGeneralNotes(String userComment) {
        String userName = driver.findElement(By.xpath("(//app-common-files-notes-view//div//span)[1]")).getText();
        String date = driver.findElement(By.xpath("(//app-common-files-notes-view//div//span)[2]")).getText().split(" ")[0].trim();
        String comment = driver.findElement(By.xpath("//app-common-files-notes-view//div//p")).getText();
        ValidateData("Validate userName who entered comment", "rpf automation", userName);
        ValidateData("Validate comment entered date", getDateToday(dtFormat), date);
        ValidateData("Validate comment entered", userComment, comment);
    }

    public String TextInGeneral(String text) {
        explicitWait(3);
        String value = driver.findElement(By.xpath("(//app-asset-general//raul-list-item//raul-list-item-title[text()='" + text + "']/..//raul-list-item-subtitle)[1]")).getText();
        return value;
    }

    public String selectModel() {
        explicitWait(5);
        click(modelTypeFilterDropDown, "");
        explicitWait(2);
        click(modelTypeFilterDropDownOptions.get(1), "");

        String modelNo = driver.findElement(By.xpath("//app-asset-filters//raul-aside//raul-aside-body//raul-select[@id='model']//div[4]")).getText();
        return modelNo;
    }

    public void WarrantyExpDate(String text, int days1, int days2) {
        WebElement ele = driver.findElement(By.xpath("//app-asset-filters//label[contains(text(),'" + text + "')]/..//raul-input//input"));
        scrollDown();
        moveToElement(ele);
        String dt1 = getPreviousDate(prodDtFormat, days1);
        String dt2 = getFutureDate(prodDtFormat, days2);
        String dt3 = getPreviousDate(prodDtFormat, 0);
        sendKeys(ele, dt1 + " - " + dt2, "warranty date entered");
        explicitWait(2);
        click(poNumberFilterTxt,"");
//        keyBoardEvents("ENTER");
//        keyBoardEvents("ENTER");
        WebElement findBtn = driver.findElement(By.xpath("//app-asset-filters//raul-aside-footer//raul-button[2]//button"));
        moveToElement(findBtn);
        jsClick(findBtn, "");
        explicitWait(2);
    }


    public void verifyText(String location, String building, String unit, String asset, String assetCatg, String item) throws ParseException, InterruptedException {
        explicitWait(3);
        click(newAssetButton, "Click on Assets Button");
        explicitWait(5);
        selectLocationType(location);
        selectBuildingType(building);
        selectUnitType(unit);
        selectAsset(asset);
        selectAssetCategory(assetCatg);
        explicitWait(3);
        selectItem(item);
        /*selectMake(make);
        selectColor(color);
        explicitWait(3);
        sendKeys(modelText, "123SNO", "entered the Model");
        selectCondition(condition);*/
        explicitWait(2);
        moveToElement(iIconTxt);
        WebElement ele = driver.findElement(By.xpath("//app-new-asset//raul-tooltip//raul-icon/.."));
        //iIconTxt.click();
        System.out.println(ele.getAttribute("text"));
        ValidateData("Verify the Tool tip", "The selected location already has an asset for this item type.", (ele.getAttribute("text")));
        click(assetCancelButton, "");
        explicitWait(3);

    }

    public void verifyCommonAreaText(String location, String area, String asset, String assetCatg, String item) throws ParseException {
        explicitWait(3);
        click(newAssetButton, "Click on Assets Button");
        explicitWait(5);
        selectLocationType(location);
        selectArea(area);
        selectAsset(asset);
        selectAssetCategory(assetCatg);
        explicitWait(3);
        selectItem(item);
        explicitWait(2);
        moveToElement(iIconTxt);
        WebElement ele = driver.findElement(By.xpath("//app-new-asset//raul-tooltip//raul-icon/.."));
        //iIconTxt.click();
        System.out.println(ele.getAttribute("text"));
        ValidateData("Verify the Tool tip", "The selected location already has an asset for this item type.", (ele.getAttribute("text")));
        explicitWait(5);
        click(assetCancelButton, "");
        explicitWait(3);

    }

    public void transferAssetToCommonAreaDownToMaintenance(String text) {
        explicitWait(3);
        isElementDisplayed(transferToUnitDropDown, "");
        selectTransferLocation("Common area");
        VerifyTransferAssetFields("Common area");
        explicitWait(3);
        isElementDisplayed(transferToCommonAreaDropDown, "");
        selectTransferCommonArea(text);
        sendKeys(transferCommentsText, "Transfer to Common area", "Transfer to common area from single unit");
        selectAssetStatusDownForMaintenance("Down for Maintenance");
        jsClick(transferButton, "Click on Transfer button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset Transferred!"), "toast message");
        softAssert.assertAll();
    }


    public void createApartmentText(String location, String building, String asset, String assetCatg, String item) {
        click(assetButton, "Click on Assets Button");
        explicitWait(2);
        selectLocationType(location);
        selectDropDown(apartmentTypeDropDown, apartmentTypeDropDownOptions, building);
        selectAsset(asset);
        selectAssetCategory(assetCatg);
        selectItem(item);
        explicitWait(2);
        moveToElement(iIconTxt);
        WebElement ele = driver.findElement(By.xpath("//app-new-asset//raul-tooltip//raul-icon/.."));
        //iIconTxt.click();
        System.out.println(ele.getAttribute("text"));
        explicitWait(5);
        ValidateData("Verify the Tool tip", "The selected location already has an asset for this item type.", (ele.getAttribute("text")));

        click(assetCancelButton, "");
        explicitWait(3);
    }

    public void ValidateFields(WebElement ele) {
        ValidateData("Verify the field" + ele.getText() + "is Displayed", String.valueOf(ele.isDisplayed()), "true");

    }

    public void VerifyDropDownOptions(WebElement el, List<WebElement> ele) {
        click(el, "");
        explicitWait(5);
        List<WebElement> options = dropDownValues("//app-asset-panels/app-edit-assets//label[contains(text(),'Expected Useful Life')]/..//raul-option//div/div");
        String expectedTiles1[] = {"Choose", "3 Months", "6 Months", "9 Months", "12 Months", "15 Months", "18 Months", "21 Months", "24 Months", "27 Months", "30 Months", "33 Months", "36 Months", "39 Months", "42 Months", "45 Months", "48 Months", "51 Months",
                "54 Months", "57 Months", "60 Months", "63 Months", "66 Months", "69 Months", "72 Months", "75 Months", "78 Months", "81 Months", "84 Months", "87 Months", "90 Months", "93 Months", "96 Months", "99 Months", "102 Months", "105 Months", "108 Months", "111 Months",
                "114 Months", "117 Months", "120 Months", "123 Months", "126 Months", "129 Months", "132 Months", "135 Months", "138 Months", "141 Months", "144 Months", "147 Months", "150 Months", "153 Months", "156 Months", "159 Months", "162 Months", "165 Months", "168 Months",
                "171 Months", "174 Months", "177 Months", "180 Months", "183 Months", "186 Months", "189 Months", "192 Months", "195 Months", "198 Months", "201 Months", "204 Months", "207 Months", "210 Months", "213 Months", "216 Months", "219 Months", "222 Months", "225 Months",
                "228 Months", "231 Months", "234 Months", "237 Months", "240 Months"};

        System.out.println(options.size());
        System.out.println(expectedTiles1.length);
        for (int i = 0; i < options.size(); i++) {
            // String dropDownOption = options.get(i).getText();
            ValidateContainsData("Verify the DropDown Values", getText(options.get(i)), expectedTiles1[i]);

        }
/*
        String expectedTiles[] = {"Choose","3 Months", "6 Months", "9 Months", "12 Months", "15 Months", "18 Months", "21 Months", "24 Months", "27 Months", "30 Months", "33 Months", "36 Months"};
        System.out.println(options.size());
        System.out.println(expectedTiles.length);
        if (options.size() == expectedTiles.length) {
            for (int i = 0; i < options.size(); i++) {
                ValidateContainsData("Verify the DropDown Values", getText(options.get(i)), expectedTiles[i]);

            }
        }*/
    }

    public void AssetCreation(String location, String building, String unit, String asset, String assetCatg, String item, String make, String color, String condition) throws ParseException, InterruptedException {
        explicitWait(5);
        click(newAssetButton, "Click on Assets Button");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//app-assets/app-new-asset//span[text()=' Submit ']/ancestor::raul-button")));

        String startDate = getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        Date strDate = addDays(date1, -1);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String endDate = dateFormat.format(strDate);

        selectLocationType(location);
        selectBuildingType(building);

        selectUnitType(unit);
        selectAsset(asset);
        selectAssetCategory(assetCatg);
        explicitWait(3);
        selectItem(item);
        selectMake(make);
        selectColor(color);
        explicitWait(3);
        sendKeys(modelText, "123SNO", "entered the Model");
        explicitWait(3);
        selectCondition(condition);
        explicitWait(2);
        Date strDate1 = addDays(date1, 2);

        serialNumber = "SN" + generateRandomCharsNumbers();
        String assetNumber = "asset" + generateRandomCharsNumbers();
        System.out.println("Number" + assetNumber);
        explicitWait(2);
        sendKeys(serialNumberText, serialNumber, "");
        sendKeys(assetNumberText, assetNumber, "");
        sendKeys(addAssetNotesText, "Auto Asset", "Asset Notes Entered");

        click(datePurchasedCalendar, "Click on Purchase Calendar");
        // driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date purchased ')]/..//raul-date-picker//table//td[@class='is-today']/../td[4]")).click();
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date purchased ')]/..//raul-date-picker//table//td[@class='is-today']")).click();


        click(warrantyExpirationDateCalendar, "click on warranty expiration calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Warranty expiration date ')]/..//raul-date-picker//table//td[@class='is-today']/button")).click();
        explicitWait(2);
        click(lastInspectionDateCalendar, "click on last Inspection calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Last inspection date ')]/..//raul-date-picker//table//td[@class='is-today']")).click();
        explicitWait(2);
        explicitWait(2);
      /*  lastInspectionDateCalendar.clear();
        sendKeys(lastInspectionDateCalendar, endDate, "click on last Inspection calendar");
       */
        keyBoardEvents("TAB");
        sendKeys(PoNumberText, "123455", "entered the PO Number");
        sendKeys(costToReplaceText, "120.00", "'entered Cost to replace value'");
        sendKeys(purchasePriceText, "120.00", "entered the Purchase Price");
        explicitWait(2);
        click(addNotesText, "");
        sendKeys(addNotesText, "Notes Test", "entered the Notes data");

    }

    public String AssetNumber() {
        scrollToTopOfPage();
        String assetNumber = "asset" + generateRandomCharsNumbers();
        System.out.println("Number" + assetNumber);
        assetNumberText.clear();
        explicitWait(2);
        sendKeys(assetNumberText, assetNumber, "");
        scrollToBottomOfPage();
        jsClick(assetSubmitButton, "click on Asset Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");

        System.out.println("Print" + toastMessageContent.getText());
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset created successfully!"), "toast message");
        softAssert.assertAll();
        explicitWait(5);
        WebElement ele = driver.findElement(By.xpath("(//app-assets/app-new-asset/app-duplicate-assets-aside-panel/raul-aside//span[text()=' Close '])[3]"));
        if (ele.isDisplayed()) {
            explicitWait(2);
            jsClick(ele, "click on close");
        }
        return assetNumber;
    }

    public void DateInstalled() throws ParseException {
        String startDate = getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        Date strDate = addDays(date1, 0);
        Date prchDate = addDays(date1, -1);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String endDate = dateFormat.format(strDate);
        dateInstalledCalendar.clear();
        sendKeys(dateInstalledCalendar, endDate, "Entered installed calendar");

        keyBoardEvents("TAB");
    }

    public void DateInstalled1() throws ParseException {
        String startDate = getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        Date strDate = addDays(date1, -1);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String endDate = dateFormat.format(strDate);
        dateInstalledCalendar.clear();
        sendKeys(dateInstalledCalendar, endDate, "Entered installed calendar");

        keyBoardEvents("TAB");
    }

    public void DatePurchased() throws ParseException {
        String startDate = getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        Date strDate = addDays(date1, -1);

        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String endDate = dateFormat.format(strDate);
        datePurchasedCalendar.clear();
        sendKeys(datePurchasedCalendar, endDate, "Entered Purchased  calendar");
        lastInspectionDateCalendar.clear();
        sendKeys(lastInspectionDateCalendar, endDate, "Entered installed calendar");

        //keyBoardEvents("TAB");
    }

    public void CommonAreaAsset(String location, String area, String asset, String assetCatg, String item, String make, String color, String condition, String text) {

        explicitWait(5);
        selectLocationType(location);
        selectArea(area);
        selectAsset(asset);
        explicitWait(2);
        selectAssetCategory(assetCatg);
        explicitWait(2);
        selectItem(item);
        selectMake(make);
        selectColor(color);
        selectCondition(condition);
        explicitWait(2);
        String serialNumber = "SN" + generateRandomCharsNumbers();
        String assetNumber = "asset" + generateRandomCharsNumbers();
        System.out.println("Number" + assetNumber);
        sendKeys(serialNumberText, serialNumber, "");
        sendKeys(assetNumberText, assetNumber, "");
        sendKeys(modelText, "444", "Entered the model data");
        sendKeys(PoNumberText, "123", "");
        click(datePurchasedCalendar, "");

        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date purchased ')]/..//raul-date-picker//table//*[contains(@class,'is-today')]/../td[1]")).click();

        click(warrantyExpirationDateCalendar, "click on warranty expiration calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Warranty expiration date ')]/..//raul-date-picker//table//td[@class='is-today']/button")).click();
        explicitWait(2);
        click(lastInspectionDateCalendar, "click on last Inspection calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),' Last inspection date ')]/..//raul-date-picker//table//td[@class='is-today']")).click();
        explicitWait(2);
        sendKeys(purchasePriceText, "120.00", "entered the Purchase Price");
        explicitWait(2);

    }

    public void SingleUnitWoutBuildingAsset(String location, String unit, String asset, String assetCatg, String item, String color, String condition) throws ParseException, InterruptedException {
        explicitWait(3);
        click(newAssetButton, "Click on Assets Button");
        explicitWait(5);

        String startDate = getDateToday(prodDtFormat);
        Date date1 = new SimpleDateFormat(prodDtFormat).parse(startDate);
        Date strDate = addDays(date1, -1);
        DateFormat dateFormat = new SimpleDateFormat(prodDtFormat);
        String endDate = dateFormat.format(strDate);

        selectLocationType(location);

        selectUnitType(unit);

        selectAsset(asset);
        selectAssetCategory(assetCatg);
        explicitWait(3);
        selectItem(item);

        selectColor(color);
        explicitWait(3);

        selectCondition(condition);
        explicitWait(2);
        Date strDate1 = addDays(date1, 2);
        String endDate1 = dateFormat.format(strDate1);
        sendKeys(dateInstalledCalendar, endDate, "Entered installed calendar");
        keyBoardEvents("TAB");
        explicitWait(2);
        serialNumber = "SN" + generateRandomCharsNumbers();
        String assetNumber = "asset" + generateRandomCharsNumbers();
        System.out.println("Number" + assetNumber);
        explicitWait(2);
        sendKeys(serialNumberText, serialNumber, "");
        sendKeys(assetNumberText, assetNumber, "");
        sendKeys(addAssetNotesText, "Auto Asset", "Asset Notes Entered");

        click(datePurchasedCalendar, "Click on Purchase Calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date purchased ')]/..//raul-date-picker//table//td[@class='is-today']")).click();


        click(warrantyExpirationDateCalendar, "click on warranty expiration calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Warranty expiration date ')]/..//raul-date-picker//table//td[@class='is-today']/button")).click();
        explicitWait(2);
        lastInspectionDateCalendar.clear();
        click(lastInspectionDateCalendar, "click on last Inspection calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Last inspection date ')]/..//raul-date-picker//table//td[@class='is-today']")).click();
        explicitWait(2);
        explicitWait(2);

        sendKeys(lastInspectionDateCalendar, endDate, "click on last Inspection calendar");
        keyBoardEvents("TAB");
        sendKeys(PoNumberText, "123455", "entered the PO Number");
        sendKeys(costToReplaceText, "120.00", "'entered Cost to replace value'");
        sendKeys(purchasePriceText, "120.00", "entered the Purchase Price");
        explicitWait(2);
        addNotesText.click();
        sendKeys(addNotesText, "Notes Test", "entered the Notes data");

    }

    public void EditAssetDetails(String text) {
        WebElement icon = driver.findElement(By.cssSelector("app-page-header app-raul-action raul-icon i"));
        jsClick(icon, "icon");
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(options.get(i), "");
                break;
            }
        }
    }


    public void createApartmentWithOutDates(String location, String building, String asset, String assetCatg, String item, String make, String color, String condition) throws ParseException {
        click(assetButton, "Click on Assets Button");
        explicitWait(5);
        selectLocationType(location);
        selectDropDown(apartmentTypeDropDown, apartmentTypeDropDownOptions, building);

        explicitWait(2);
        selectAsset(asset);
        selectAssetCategory(assetCatg);
        explicitWait(3);
        selectItem(item);
        selectMake(make);
        selectColor(color);
        selectCondition(condition);
        explicitWait(2);
        serialNumber = "SN" + generateRandomCharsNumbers();
        String assetNumber = "asset" + generateRandomCharsNumbers();
        System.out.println("Number" + assetNumber);
        explicitWait(3);
        // sendKeys(modelText, "454", "");
        sendKeys(serialNumberText, serialNumber, "");
        sendKeys(assetNumberText, assetNumber, "");
       /* click(datePurchasedCalendar, "");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date purchased ')]/..//raul-date-picker//table//td[@class='is-today']")).click();
        explicitWait(2);*/

        click(warrantyExpirationDateCalendar, "click on warranty expiration calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Warranty expiration date ')]/..//raul-date-picker//table//td[@class='is-today']/button")).click();
        explicitWait(2);
        click(lastInspectionDateCalendar, "click on last Inspection calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),' Last inspection date ')]/..//raul-date-picker//table//td[@class='is-today']")).click();
        explicitWait(2);
        sendKeys(purchasePriceText, "120.00", "entered the Purchase Price");
        explicitWait(2);


    }

    public String createIntegrationAsset(String location, String building, String unit, String asset, String assetCatg, String item, String make, String color, String condition) throws ParseException, InterruptedException {
        explicitWait(5);
        click(newAssetButton, "Click on Assets Button");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//app-assets/app-new-asset//span[text()=' Submit ']/ancestor::raul-button")));

        String startDate = getDateToday("dd MMM yyyy");
        Date date1 = new SimpleDateFormat("dd MMM yyyy").parse(startDate);
        Date strDate = addDays(date1, -1);
        DateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy");
        String endDate = dateFormat.format(strDate);

        selectLocationType(location);
        selectBuildingType(building);

        selectUnitType(unit);
        selectAsset(asset);
        // explicitWait(5);
        //selectAssetLocation("Bedroom");
        selectAssetCategory(assetCatg);
        explicitWait(3);
        selectItem(item);
        selectMake(make);
        selectColor(color);
        explicitWait(3);
        sendKeys(modelText, "123SNO", "entered the Model");
        explicitWait(3);
        selectCondition(condition);

        explicitWait(2);
        serialNumber = "SN" + generateRandomCharsNumbers();
        String assetNumber = "asset" + generateRandomCharsNumbers();
        System.out.println("Number" + assetNumber);
        explicitWait(2);
        sendKeys(serialNumberText, serialNumber, "");
        sendKeys(assetNumberText, assetNumber, "");
        sendKeys(addAssetNotesText, "WebIntegration", "Asset Notes Entered");
        explicitWait(2);
        Date strDate1 = addDays(date1, 2);
        String endDate1 = dateFormat.format(strDate1);
        sendKeys(dateInstalledCalendar, endDate, "Entered installed calendar");
        keyBoardEvents("TAB");
        click(datePurchasedCalendar, "Click on Purchase Calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date purchased ')]/..//raul-date-picker//table//td[@class='is-today']/../td[1]")).click();


        click(dateInstalledCalendar, "click on Date Installed calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date installed ')]/..//raul-date-picker//table//td[contains(@class,'is-today')]/../td[1]")).click();
        explicitWait(2);

        click(warrantyExpirationDateCalendar, "click on warranty expiration calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Warranty expiration date ')]/..//raul-date-picker//table//td[@class='is-today']/button")).click();
        explicitWait(2);
        click(lastInspectionDateCalendar, "click on last Inspection calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Last inspection date ')]/..//raul-date-picker//table//td[@class='is-today']/../td[1]")).click();
        explicitWait(2);
        explicitWait(2);

        sendKeys(lastInspectionDateCalendar, endDate, "click on last Inspection calendar");
        keyBoardEvents("TAB");
        sendKeys(PoNumberText, "123455", "entered the PO Number");
        sendKeys(costToReplaceText, "120.00", "'entered Cost to replace value'");
        sendKeys(purchasePriceText, "120.00", "entered the Purchase Price");
        explicitWait(2);
        sendKeys(addNotesText, "Notes Test", "entered the Notes data");
        jsClick(assetSubmitButton, "click on Asset Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");

        System.out.println("Print" + toastMessageContent.getText());
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset created successfully!"), "toast message");
        softAssert.assertAll();
        explicitWait(5);
        WebElement ele = driver.findElement(By.xpath("(//app-assets/app-new-asset/app-duplicate-assets-aside-panel/raul-aside//span[text()=' Close '])[3]"));
        if (ele.isDisplayed()) {
            explicitWait(2);
            jsClick(ele, "click on close");
        }
        return assetNumber;
    }

    public void VerifyDate(String colNo, String actualValue) {
        explicitWait(8);
        ZoneId zone1 = ZoneId.of("UTC-6");
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(prodDtFormat);
        String x1 = now1.format(DateTimeFormatter.ofPattern(prodDtFormat));
        System.out.println(x1);
        List<WebElement> rowsCount = driver.findElements(By.cssSelector("app-assets> div > app-common-server-side-table > div > div.r-w-full > raul-simple-table > table > tbody > tr"));
        if (rowsCount.size() == 0) {
            explicitWait(5);
            String x = noItemsText.getText().trim();
            ValidateData("Verify that No rows are displaying with search criteria", noItemsText.getText().trim(), "No items.");

        } else {
            WebElement rightArrow = driver.findElement(By.xpath("(//div[@class='container-loaderfit']//*[@icon='arrow-right-v'])[1]"));

            moveToElement(rightArrow);
            explicitWait(5);
            WebElement ele = driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@aria-label='Next Entries']/..//div//div/input"));
            int value = Integer.parseInt(ele.getAttribute("max"));
            System.out.println("value" + value);

            for (int i = 0; i < 1; i++) {
                explicitWait(5);
                System.out.println("Loop" + i);
                scrollToTopOfPage();
                explicitWait(10);
                List<WebElement> rows = driver.findElements(By.cssSelector("app-assets> div > app-common-server-side-table > div > div.r-w-full > raul-simple-table > table > tbody > tr td:nth-child(" + colNo + ")"));
                System.out.println("rows" + rows.size());
                for (int j = 0; j < rows.size(); j++) {
                    String x = rows.get(j).getText();
                    System.out.println(x);
                    System.out.println("Check" + String.valueOf((LocalDate.parse(x, formatter)).isAfter(LocalDate.parse(x1, formatter))));
                    boolean x2 = (LocalDate.parse(x, formatter)).isAfter(LocalDate.parse(x1, formatter));
                    boolean y2 = (LocalDate.parse(x, formatter)).isEqual(LocalDate.parse(x1, formatter));

                    boolean flag = true;
                    if (x2 || y2) {
                        flag = true;
                    } else {
                        flag = false;
                    }
                    ValidateContainsData("Validate the Grid Values", String.valueOf(flag), actualValue);
                }
                rightArrow = driver.findElement(By.xpath("(//div[@class='container-loaderfit']//*[@icon='arrow-right-v'])[1]"));
                moveToElement(rightArrow);
                jsClick(rightArrow, "");
                explicitWait(10);
            }
        }
    }


    public void VerifyAscending(int colNo) {

        List<WebElement> rows = driver.findElements(By.cssSelector("app-assets> div > app-common-server-side-table > div > div.r-w-full > raul-simple-table > table > tbody > tr td:nth-child(" + colNo + ")"));
        checkListOrder(rows);

    }

    public void VerifyDescending(int colNo) {

        List<WebElement> rows = driver.findElements(By.cssSelector("app-assets> div > app-common-server-side-table > div > div.r-w-full > raul-simple-table > table > tbody > tr td:nth-child(" + colNo + ")"));
        checkListDescOrder(rows);

    }

    public static void checkListOrder(List<WebElement> webElements) {
        // Create lists to store original and sorted values
        List<String> originalValues = new ArrayList<>();
        List<String> sortedValues = new ArrayList<>();

        // Extract text from WebElements
        for (WebElement element : webElements) {
            String text = element.getText().trim();
            originalValues.add(text);
            sortedValues.add(text);
        }

        // Sort the copy of the list
        Collections.sort(sortedValues);

        // Check ascending order
        boolean isAscending = originalValues.equals(sortedValues);

        // Create reverse sorted list for descending check
        List<String> reverseSorted = new ArrayList<>(sortedValues);
        Collections.reverse(reverseSorted);

        // Check descending order
        boolean isDescending = originalValues.equals(reverseSorted);

        ValidateData("Verify the Order", String.valueOf(isAscending), "true");

    }

    public static void checkListDescOrder(List<WebElement> webElements) {
        // Create lists to store original and sorted values
        List<String> originalValues = new ArrayList<>();
        List<String> sortedValues = new ArrayList<>();

        // Extract text from WebElements
        for (WebElement element : webElements) {
            String text = element.getText().trim();
            originalValues.add(text);
            sortedValues.add(text);
        }

        // Sort the copy of the list
        Collections.sort(sortedValues);

        // Check ascending order
        //  boolean isAscending = originalValues.equals(sortedValues);

        // Create reverse sorted list for descending check
        List<String> reverseSorted = new ArrayList<>(sortedValues);
        Collections.reverse(reverseSorted);

        // Check descending order
        boolean isDescending = originalValues.equals(reverseSorted);

        ValidateData("Verify the Order", String.valueOf(isDescending), "true");

    }


    public String DynamicAsset() throws ParseException, InterruptedException {
        explicitWait(5);
        click(newAssetButton, "Click on Assets Button");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//app-assets/app-new-asset//span[text()=' Submit ']/ancestor::raul-button")));

        String startDate = getDateToday("dd MMM yyyy");
        Date date1 = new SimpleDateFormat("dd MMM yyyy").parse(startDate);
        Date strDate = addDays(date1, -1);
        DateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy");
        String endDate = dateFormat.format(strDate);

        selectDropDown(locationTypeDropDown, locationTypeDropDownOptions, locationTypeDropDownOptions.get(0).getText());

        selectDropDown(buildingTypeDropDown, buildingTypeDropDownOptions, buildingTypeDropDownOptions.get(0).getText());
        selectDropDown(unitTypeDropDown, unitTypeDropDownOptions, unitTypeDropDownOptions.get(0).getText());
        selectDropDown(colorDropDown, colorDropDownOptions, colorDropDownOptions.get(0).getText());

        selectDropDown(assetLocationDropDown, assetLocationDropDownOptions, assetLocationDropDownOptions.get(0).getText());
        selectDropDown(assetCategoryDropDown, assetCategoryDropDownOptions, assetCategoryDropDownOptions.get(0).getText());
        selectDropDowns(itemDropDown, itemDropDownOptions, 1);
        selectDropDowns(makeDropDown, makeDropDownOptions, 1);


        explicitWait(3);

        explicitWait(3);
        sendKeys(modelText, "123SNO", "entered the Model");
        explicitWait(3);
        selectDropDown(conditionDropDown, conditionDropDownOptions, conditionDropDownOptions.get(0).getText());

        explicitWait(2);
        serialNumber = "SN" + generateRandomCharsNumbers();
        String assetNumber = "asset" + generateRandomCharsNumbers();
        System.out.println("Number" + assetNumber);
        explicitWait(2);
        sendKeys(serialNumberText, serialNumber, "");
        sendKeys(assetNumberText, assetNumber, "");
        sendKeys(addAssetNotesText, "Auto Asset", "Asset Notes Entered");
        explicitWait(2);
        Date strDate1 = addDays(date1, 2);
        String endDate1 = dateFormat.format(strDate1);
        sendKeys(dateInstalledCalendar, endDate, "Entered installed calendar");
        keyBoardEvents("TAB");
        click(datePurchasedCalendar, "Click on Purchase Calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date purchased ')]/..//raul-date-picker//table//td[@class='is-today']/../td[1]")).click();


        click(dateInstalledCalendar, "click on Date Installed calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date installed ')]/..//raul-date-picker//table//td[contains(@class,'is-today')]/../td[1]")).click();
        explicitWait(2);

        click(warrantyExpirationDateCalendar, "click on warranty expiration calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Warranty expiration date ')]/..//raul-date-picker//table//td[@class='is-today']/button")).click();
        explicitWait(2);
        click(lastInspectionDateCalendar, "click on last Inspection calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Last inspection date ')]/..//raul-date-picker//table//td[@class='is-today']/../td[1]")).click();
        explicitWait(2);
        explicitWait(2);

        sendKeys(lastInspectionDateCalendar, endDate, "click on last Inspection calendar");
        keyBoardEvents("TAB");
        sendKeys(PoNumberText, "123455", "entered the PO Number");
        sendKeys(costToReplaceText, "120.00", "'entered Cost to replace value'");
        sendKeys(purchasePriceText, "120.00", "entered the Purchase Price");
        explicitWait(2);
        sendKeys(addNotesText, "Notes Test", "entered the Notes data");
        jsClick(assetSubmitButton, "click on Asset Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");

        System.out.println("Print" + toastMessageContent.getText());
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset created successfully!"), "toast message");
        softAssert.assertAll();
        explicitWait(5);
        WebElement ele = driver.findElement(By.xpath("(//app-assets/app-new-asset/app-duplicate-assets-aside-panel/raul-aside//span[text()=' Close '])[3]"));
        if (ele.isDisplayed()) {
            explicitWait(2);
            jsClick(ele, "click on close");
        }
        return assetNumber;
    }

    public void verifyNoRecords() {
        List<WebElement> rowsCount = driver.findElements(By.cssSelector("app-assets> div > app-common-server-side-table > div > div.r-w-full > raul-simple-table > table > tbody > tr"));
        if (rowsCount.size() == 0) {
            explicitWait(5);
            String x = noItemsText.getText().trim();
            ValidateData("Verify that No rows are displaying with search criteria", noItemsText.getText().trim(), "No items.");

        } else {
            clickFirstRecord();
            click(assetBreadCrumb, "");
            explicitWait(5);
            ValidateContainsData("Verify the default drop down", assetDfltDrpDown.getText(), "Warranty expiring within 30 days");

        }
    }

    public String FirstAssetNumber() {
        String assetNumber = driver.findElement(By.xpath("//raul-simple-table//table//tbody//tr[1]//td[1]//a")).getText();
        return assetNumber;
    }

    public void VerifyTransferAssetFields(String type) {
        explicitWait(10);
        String[] expectedColumns1 = {"Asset number", "Item", "Transfer from"};

        String[] expectedColumns = {"Transfer to location type *", "Transfer to building *", "Transfer to unit *", "Asset location", "Transferred on date *", "Transfer comments *", "Asset status *"};
        String[] expectedColumns2 = {"Transfer to location type *", "Transfer to common area *", "Asset location", "Transferred on date *", "Transfer comments *", "Asset status *"};
        if (transferAssetReadOnlyLbl.size() == expectedColumns1.length) {
            for (int i = 0; i < transferAssetReadOnlyLbl.size(); i++) {
                ValidateContainsData("Validate the Section  Values", getText(transferAssetReadOnlyLbl.get(i)), (expectedColumns1[i]));
            }
        }

        if (type.equals("Single unit")) {
            if (transferAssetLbl.size() == expectedColumns.length) {
                for (int i = 0; i < transferAssetLbl.size(); i++) {
                    ValidateContainsData("Validate the Section  Values", getText(transferAssetLbl.get(i)), (expectedColumns[i]));
                }
            }
        } else {
            if (transferAssetLbl.size() == expectedColumns2.length) {
                for (int i = 0; i < transferAssetLbl.size(); i++) {
                    ValidateContainsData("Validate the Section  Values", getText(transferAssetLbl.get(i)), (expectedColumns2[i]));
                }
            }
        }
    }

    public void selectAssetStatusActive(String text) {
        explicitWait(3);
        click(assetStatusDropDown, "Click on 'Transfer AssetStatus'");
        explicitWait(3);
        click(assetStatusDropDownOptions.get(0), text);
    }

    public void addPngFiles() {
        explicitWait(3);
        scrollToBottomOfPage();
        explicitWait(3);
        click(addFilesLnk, "Click on Files link");
        explicitWait(15);
        sendKeys(fileOpen, System.getProperty("user.dir") + "\\Uploads\\testimg.png", "upload file");
        verifyToastMessage("Asset file has been uploaded successfully!");
        explicitWait(3);

    }

    public void addJpgFiles() {
        explicitWait(3);
        scrollToBottomOfPage();
        explicitWait(3);
        click(addFilesLnk, "Click on Files link");
        explicitWait(15);
        sendKeys(fileOpen, System.getProperty("user.dir") + "\\Uploads\\testimageJPG.jpg", "upload file");
        verifyToastMessage("Asset file has been uploaded successfully!");
        explicitWait(3);

    }

    public void addDocFiles() {
        explicitWait(3);
        scrollToBottomOfPage();
        explicitWait(3);
        click(addFilesLnk, "Click on Files link");
        explicitWait(15);
        sendKeys(fileOpen, System.getProperty("user.dir") + "\\Uploads\\testdoc.docx", "upload file");
        verifyToastMessage("Asset file has been uploaded successfully!");

        explicitWait(3);
    }

    public String[] createSingleUnitAsset_Prod(String location, String building, String unit, String asset, String assetCatg, String item, String make, String color, String condition) throws ParseException, InterruptedException {
        explicitWait(5);
        click(assetButton, "Click on Assets Button");

        String startDate = getDateToday("dd MMM yyyy");
        Date date1 = new SimpleDateFormat("dd MMM yyyy").parse(startDate);
        Date strDate = addDays(date1, -1);
        DateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy");
        String endDate = dateFormat.format(strDate);
        String[] items = AssetValues();
        explicitWait(3);
        sendKeys(modelText, "123SNO", "entered the Model");
        explicitWait(3);


        explicitWait(2);
        serialNumber = "SN" + generateRandomCharsNumbers();
        String assetNumber = "asset" + generateRandomCharsNumbers();
        System.out.println("Number" + assetNumber);
        explicitWait(2);
        sendKeys(serialNumberText, serialNumber, "");
        sendKeys(assetNumberText, assetNumber, "");
        sendKeys(addAssetNotesText, "Auto Asset", "Asset Notes Entered");
        explicitWait(2);
        Date strDate1 = addDays(date1, 2);
        String endDate1 = dateFormat.format(strDate1);
        sendKeys(dateInstalledCalendar, endDate, "Entered installed calendar");
        keyBoardEvents("TAB");
        click(datePurchasedCalendar, "Click on Purchase Calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date purchased ')]/..//raul-date-picker//table//td[@class='is-today']/../td[1]")).click();


        click(dateInstalledCalendar, "click on Date Installed calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date installed ')]/..//raul-date-picker//table//td[contains(@class,'is-today')]/../td[1]")).click();
        explicitWait(2);

        click(warrantyExpirationDateCalendar, "click on warranty expiration calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Warranty expiration date ')]/..//raul-date-picker//table//td[@class='is-today']/button")).click();
        explicitWait(2);
        click(lastInspectionDateCalendar, "click on last Inspection calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Last inspection date ')]/..//raul-date-picker//table//td[@class='is-today']/../td[1]")).click();
        explicitWait(2);
        explicitWait(2);

        sendKeys(lastInspectionDateCalendar, endDate, "click on last Inspection calendar");
        keyBoardEvents("TAB");
        sendKeys(PoNumberText, "123455", "entered the PO Number");
        sendKeys(costToReplaceText, "120.00", "'entered Cost to replace value'");
        sendKeys(purchasePriceText, "120.00", "entered the Purchase Price");
        explicitWait(2);
        sendKeys(addNotesText, "Notes Test", "entered the Notes data");
        jsClick(assetSubmitButton, "click on Asset Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");

        System.out.println("Print" + toastMessageContent.getText());
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset created successfully!"), "toast message");
        softAssert.assertAll();
        explicitWait(5);
        WebElement ele = driver.findElement(By.xpath("(//app-assets/app-new-asset/app-duplicate-assets-aside-panel/raul-aside//span[text()=' Close '])[3]"));
        if (ele.isDisplayed()) {
            explicitWait(2);
            jsClick(ele, "click on close");
        }
        String[] assetValues = {assetNumber, items[0], items[1], items[2], items[3]};
        return assetValues;
    }

    public String[] AssetValues() {
        selectFirstDropDownValue(locationTypeDropDown, locationTypeDropDownOptions, locationTypeDropDownOptions.get(0).getText(), 0);
        String building = selectFirstDropDownValue(buildingTypeDropDown, buildingTypeDropDownOptions, buildingTypeDropDownOptions.get(0).getText(), 0);
        String unit = selectFirstDropDownValue(unitTypeDropDown, unitTypeDropDownOptions, unitTypeDropDownOptions.get(0).getText(), 0);
        explicitWait(2);
        selectFirstDropDownValue(assetLocationDropDown, assetLocationDropDownOptions, assetLocationDropDownOptions.get(0).getText(), 0);

        String category = selectFirstDropDownValue(assetCategoryDropDown, assetCategoryDropDownOptions, assetCategoryDropDownOptions.get(0).getText(), 0);
        explicitWait(2);
        String item = selectFirstDropDownValue(itemDropDown, itemDropDownOptions, itemDropDownOptions.get(0).getText(), 1);
        selectFirstDropDownValue(makeDropDown, makeDropDownOptions, makeDropDownOptions.get(0).getText(), 1);
        selectFirstDropDownValue(colorDropDown, colorDropDownOptions, makeDropDownOptions.get(0).getText(), 0);
        selectFirstDropDownValue(conditionDropDown, conditionDropDownOptions, conditionDropDownOptions.get(0).getText(), 0);
        String[] assetValues = {building, unit, category, item};
        return assetValues;
    }

    public void verifyAssetStatus(String assetNumber, String text) {

        WebElement icon = driver.findElement(By.cssSelector("app-page-header app-raul-action raul-icon i"));
        jsClick(icon, "icon");
        explicitWait(3);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));
        explicitWait(2);
        String expectedColumns[] = {"Edit Asset", "Retire Asset", "Transfer Asset", "Print Barcode", "Print asset record"};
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
        explicitWait(3);
      /*  WebElement continueBtn = driver.findElement(By.xpath("//app-asset-details/app-open-service-retire-asset//span[text()=' Continue ']/..//../button"));
        boolean flag = continueBtn.isDisplayed();
        boolean flag1 = continueBtn.isEnabled();
        System.out.println("1" + flag);
        System.out.println("2" + flag1);
        explicitWait(5);*/

        driver.findElement(By.xpath("(//app-asset-details//app-retire-assets)[2]//raul-aside//label[contains(text(),'Retired date *')]/../raul-date-picker/raul-input")).click();
        driver.findElement(By.xpath("(//app-asset-details//app-retire-assets)[2]//raul-aside//label[contains(text(),'Retired date *')]/..//raul-date-picker//table//td[@class='is-today']")).click();
        driver.findElement(By.xpath("(//app-asset-details//app-retire-assets//raul-aside//span[text()=' Retire ']/../..//button)[2]")).click();
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");

        System.out.println("Print" + toastMessageContent.getText());
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset Retired!"), "toast message");
        softAssert.assertAll();
    }

    public String[] AssetEntryValues() {
        selectFirstDropDownValue(assetLocationDropDown, assetLocationDropDownOptions, assetLocationDropDownOptions.get(0).getText(), 0);
        String category = selectFirstDropDownValue(assetCategoryDropDown, assetCategoryDropDownOptions, assetCategoryDropDownOptions.get(0).getText(), 0);
        explicitWait(2);
        String item = selectFirstDropDownValue(itemDropDown, itemDropDownOptions, itemDropDownOptions.get(0).getText(), 1);
        selectFirstDropDownValue(makeDropDown, makeDropDownOptions, makeDropDownOptions.get(0).getText(), 1);
        selectFirstDropDownValue(colorDropDown, colorDropDownOptions, makeDropDownOptions.get(0).getText(), 0);
        selectFirstDropDownValue(conditionDropDown, conditionDropDownOptions, conditionDropDownOptions.get(0).getText(), 0);
        String[] assetInfo = {category, item};
        return assetInfo;
    }

    public String[] AssetCommonAreaValues() {
        selectFirstDropDownValue(locationTypeDropDown, locationTypeDropDownOptions, locationTypeDropDownOptions.get(0).getText(), 1);
        String area = selectFirstDropDownValue(areaDropDown, areaDropDownOptions, areaDropDownOptions.get(0).getText(), 0);
        String[] assetInfo = {area};
        return assetInfo;
    }

    public String createCommonAreaUnitAsset_Prod(String location, String building, String unit, String asset, String assetCatg, String item, String make, String color, String condition) throws ParseException, InterruptedException {
        explicitWait(5);


        String startDate = getDateToday("dd MMM yyyy");
        Date date1 = new SimpleDateFormat("dd MMM yyyy").parse(startDate);
        Date strDate = addDays(date1, -1);
        DateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy");
        String endDate = dateFormat.format(strDate);
        AssetCommonAreaValues();
        AssetEntryValues();
        explicitWait(3);
        sendKeys(modelText, "123SNO", "entered the Model");
        explicitWait(3);


        explicitWait(2);
        serialNumber = "SN" + generateRandomCharsNumbers();
        String assetNumber = "asset" + generateRandomCharsNumbers();
        System.out.println("Number" + assetNumber);
        explicitWait(2);
        sendKeys(serialNumberText, serialNumber, "");
        sendKeys(assetNumberText, assetNumber, "");
        sendKeys(addAssetNotesText, "Auto Asset", "Asset Notes Entered");
        explicitWait(2);
        Date strDate1 = addDays(date1, 2);
        String endDate1 = dateFormat.format(strDate1);
        sendKeys(dateInstalledCalendar, endDate, "Entered installed calendar");
        keyBoardEvents("TAB");
        click(datePurchasedCalendar, "Click on Purchase Calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date purchased ')]/..//raul-date-picker//table//td[@class='is-today']/../td[1]")).click();


        click(dateInstalledCalendar, "click on Date Installed calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Date installed ')]/..//raul-date-picker//table//td[contains(@class,'is-today')]/../td[1]")).click();
        explicitWait(2);

        click(warrantyExpirationDateCalendar, "click on warranty expiration calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Warranty expiration date ')]/..//raul-date-picker//table//td[@class='is-today']/button")).click();
        explicitWait(2);
        click(lastInspectionDateCalendar, "click on last Inspection calendar");
        driver.findElement(By.xpath("(//app-assets//app-new-asset)[2]//label[contains(text(),'Last inspection date ')]/..//raul-date-picker//table//td[@class='is-today']/../td[1]")).click();
        explicitWait(2);
        explicitWait(2);

        sendKeys(lastInspectionDateCalendar, endDate, "click on last Inspection calendar");
        keyBoardEvents("TAB");
        sendKeys(PoNumberText, "123455", "entered the PO Number");
        sendKeys(costToReplaceText, "120.00", "'entered Cost to replace value'");
        sendKeys(purchasePriceText, "120.00", "entered the Purchase Price");
        explicitWait(2);
        sendKeys(addNotesText, "Notes Test", "entered the Notes data");
        jsClick(assetSubmitButton, "click on Asset Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");

        System.out.println("Print" + toastMessageContent.getText());
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset created successfully!"), "toast message");
        softAssert.assertAll();
        explicitWait(5);
        WebElement ele = driver.findElement(By.xpath("(//app-assets/app-new-asset/app-duplicate-assets-aside-panel/raul-aside//span[text()=' Close '])[3]"));
        if (ele.isDisplayed()) {
            explicitWait(2);
            jsClick(ele, "click on close");
        }
        return assetNumber;
    }

    public void clickOnAddAssetButton() {
        explicitWait(2);
        click(assetButton, "click on add asset button");
    }

    public void AssignStatus(String assetNumber, String text) {

        WebElement icon = driver.findElement(By.cssSelector("app-page-header app-raul-action raul-icon i"));
        jsClick(icon, "icon");
        explicitWait(3);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));
        explicitWait(2);
        String expectedColumns[] = {"Edit Asset", "Retire Asset", "Transfer Asset", "Print Barcode", "Print asset record"};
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
        explicitWait(3);
        WebElement continueBtn = driver.findElement(By.xpath("//app-asset-details/app-open-service-retire-asset//span[text()=' Continue ']/..//../button"));
        boolean flag = continueBtn.isDisplayed();
        boolean flag1 = continueBtn.isEnabled();
        System.out.println("1" + flag);
        System.out.println("2" + flag1);
        explicitWait(5);
    }

    public String[] transferAsset() {
        explicitWait(3);
        isElementDisplayed(transferToUnitDropDown, "");
        isElementDisplayed(transferToBuildingDropDown, "");
        //isElementPresent(transferToCommonAreaDropDown,"");
        explicitWait(3);
        selectTransferLocation("Single unit");
        explicitWait(3);
        VerifyTransferAssetFields("Single Unit");
        String building = selectFirstDropDownValue(transferToBuildingDropDown, transferToBuildingDropDownOptions, transferToBuildingDropDownOptions.get(0).getText(), 0);
        String unit = selectFirstDropDownValue(transferToUnitDropDown, transferToUnitDropDownOptions, transferToUnitDropDownOptions.get(0).getText(), 0);

        sendKeys(transferCommentsText, "Transfer to Common area", "Transfer to common area from single unit");
        jsClick(transferButton, "Click on Transfer button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset Transferred!"), "toast message");
        softAssert.assertAll();
        String[] assetValues = {building, unit};
        return assetValues;
    }

    public String transferAssetCommonArea() {
        explicitWait(3);
        isElementDisplayed(transferToUnitDropDown, "");
        // isElementDisplayed(transferToBuildingDropDown,"");
        //isElementPresent(transferToCommonAreaDropDown,"");
        explicitWait(3);
        selectTransferLocation("Common area");
        explicitWait(3);

        isElementDisplayed(transferToCommonAreaDropDown, "");
        String area = selectFirstDropDownValue(transferToCommonAreaDropDown, transferToCommonAreaDropDownOptions, transferToCommonAreaDropDownOptions.get(0).getText(), 0);
        sendKeys(transferCommentsText, "Transfer to Common area", "Transfer to common area from single unit");
        jsClick(transferButton, "Click on Transfer button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset Transferred!"), "toast message");
        softAssert.assertAll();
        return area;
    }

    /*
       The following method helps create a new asset when multiple properties are involved
    */
    public String newAssetCreation(String property, String location, String building, String unit, String asset, String assetCatg, String item, String make, String color, String condition, String apartment, String area) throws Exception {
        explicitWait(7);
        click(newAssetButton, "Click on Assets Button");
        explicitWait(3);
        if (!property.isEmpty()) {
            selectProperty(property);
        }

        explicitWait(3);
        createAutoNumberAsset(location, building, unit, asset, assetCatg, item, make, color, condition, apartment, area);

        System.out.println(serialNumber);
        return serialNumber;
    }

    /*While creating a new asset, the following method helps populate the fields on the new asset side panel*/

    public String createAutoNumberAsset(String location, String building, String unit, String asset, String assetCatg, String item, String make, String color, String condition, String apartment, String area) throws Exception {
        explicitWait(5);

        selectLocationType(location);
        if (location.equalsIgnoreCase("Single unit")) {
            if (!building.isEmpty()) {
                selectBuildingType(building);
            }
            selectUnitType(unit);
        } else if (location.equalsIgnoreCase("Apartment")) {
            selectDropDown(apartmentTypeDropDown, apartmentTypeDropDownOptions, apartment);
        } else if (location.equalsIgnoreCase("Common area")) {
            selectArea(area);
        }
        explicitWait(4);
        selectAsset(asset);
        selectAssetCategory(assetCatg);
        explicitWait(4);
        selectItem(item);
        selectMake(make);

        serialNumber = "SN" + generateRandomCharsNumbers(); // Auto-generated
        sendKeys(serialNumberText, serialNumber, "Entered Serial Number");
        selectColor(color);
        explicitWait(3);
        selectCondition(condition);
        explicitWait(5);
        sendKeys(modelText, "123SNO", "Entered Model");
        sendKeys(addAssetNotesText, "Auto Asset", "Asset Notes Entered");
        explicitWait(2);
        selectDatePurchase();
        selectInstalledDate();
        selectwarrantyExpirationDate();
        selectLastInspectionDate();
        keyBoardEvents("TAB");
        sendKeys(PoNumberText, "123455", "Entered PO Number");
        sendKeys(costToReplaceText, "120.00", "Entered Cost to Replace");
        sendKeys(purchasePriceText, "120.00", "Entered Purchase Price");
        explicitWait(2);
        sendKeys(addNotesText, AssetNote, "Entered Notes");
        explicitWait(3);
        addFileInNewAsset();
        explicitWait(3);
        jsClick(assetSubmitButton, "Click on Submit");
        explicitWait(3);
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");

        /*The below fluent wait will return the toast messages after clicking on new asset submit button
         * Asset created successfully!
         * file uploaded in new asset page - Asset files have been uploaded successfully!
         */

        List<WebElement> toasts = new WebDriverWait(driver, Duration.ofSeconds(5))
                .pollingEvery(Duration.ofMillis(250))
                .ignoring(StaleElementReferenceException.class)
                .until(d -> {
                    List<WebElement> els = toastMessagesContent;
                    return els.size() >= 2 ? els : null;
                });

        String t1 = toasts.get(0).getText().trim();
        String t2 = toasts.get(1).getText().trim();
        System.out.println("Toast1: " + t1);
        System.out.println("Toast2: " + t2);
        softAssert.assertTrue((t2.contains("Asset created successfully!") && t1.contains("Asset files have been uploaded successfully!")));
        softAssert.assertAll();
        explicitWait(5);
        duplicatePanelClosebutton();
        return serialNumber;
    }

    /*  This method helps identify the unique asset number based on the serial number*/

    public Map<String, String> filterAssetBySerialNumber(String serialNumber) {
        explicitWait(2);
        click(filterButton, "Clicked Filters button in Asset Page");

        explicitWait(1);
        sendKeys(serialNumberFilterTxt, serialNumber, "Entered Serial Number: " + serialNumber);

        explicitWait(1);
        click(findButton, "Clicked Find button in Asset filter panel");
        explicitWait(3);
        assetUniqueRecord.click();
        explicitWait(5);
        String generalassetNotes = generalNoteTxt.getText();
        boolean check_Note = AssetNote.equalsIgnoreCase(generalassetNotes);
        ValidateData("Validating the Asset Notes ", "true", String.valueOf(check_Note));

        explicitWait(3);
        scrollToBottomOfPage();
        selectAction("View File");
        SetWindow();
        explicitWait(5);

          String assetId = assetDetailsAssetId.getText();
          System.out.println("New column asset Id: "+ assetId);

        String assetnum = assetNumber.getText();
        System.out.println(assetnum);

        if (assetnum != null && !assetnum.isEmpty()) {
            System.out.println("Auto-number: " + assetnum);
        } else {
            System.out.println("Auto-number missing.");
        }

        isElementDisplayed(assetNumber, assetnum);

        explicitWait(3);

        driver.navigate().back();
        String cleanedAssetNum = assetnum.substring(6);

        Map<String, String> result = new HashMap<>();
         result.put("assetId", assetId);
        result.put("assetNumber", cleanedAssetNum);
        return result;
    }

    public String newAssetPropertySelection(String property, String location, String building, String unit, String asset, String assetCatg, String item, String make, String color, String condition) throws Exception {
        explicitWait(5);
        click(newAssetButton, "Click on Assets Button");
        explicitWait(3);
        if (!property.isEmpty()) {
            selectProperty(property);
        }
        explicitWait(2);
        selectLocationType(location);
        if (!building.isEmpty()) {
            selectBuildingType(building);
        }
        selectUnitType(unit);
        selectAsset(asset);
        explicitWait(3);
        selectAssetCategory(assetCatg);
        explicitWait(3);
        selectItem(item);
        explicitWait(4);
        try {
            if (newAssetItemTooltip.isDisplayed()) {
                moveToElement(iIconTxt);
                System.out.println(newAssetItemTooltip.getDomAttribute("text"));
                explicitWait(3);
                ValidateData("Verify the Tool tip", "The selected location already has an asset for this item type.", newAssetItemTooltip.getDomAttribute("text"));
            }
        } catch (Exception e) {
        }

        selectMake(make);
        selectColor(color);
        explicitWait(3);
        sendKeys(modelText, "GoodMan", "entered the Model");
        explicitWait(3);
        selectCondition(condition);

        explicitWait(2);
        serialNumber = "SN" + generateRandomCharsNumbers();
        String assetNumber = "asset" + generateRandomCharsNumbers();
        System.out.println("Number" + assetNumber);
        explicitWait(2);
        sendKeys(serialNumberText, serialNumber, "");
        sendKeys(assetNumberText, assetNumber, "");
        sendKeys(addAssetNotesText, "Auto Asset", "Asset Notes Entered");
        explicitWait(2);
        selectDatePurchase();
        selectInstalledDate();
        selectwarrantyExpirationDate();
        selectLastInspectionDate();

        sendKeys(PoNumberText, "123455", "entered the PO Number");
        sendKeys(costToReplaceText, "120.00", "'entered Cost to replace value'");
        sendKeys(purchasePriceText, "120.00", "entered the Purchase Price");
        explicitWait(2);
        sendKeys(addNotesText, "Notes Test", "entered the Notes data");
        jsClick(assetSubmitButton, "click on Asset Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for toast message");

        System.out.println("Print" + toastMessageContent.getText());
        softAssert.assertTrue(getText(toastMessageContent).contains("Asset created successfully!"), "toast message");
        softAssert.assertAll();
        explicitWait(5);

        return assetNumber;
    }

    /*this method is used to collect all the Asset Numbers from the Asset list Page*/

    public List<String> getAllAssetNumbers() {
        List<String> firstColumnValues = new ArrayList<>();
        for (WebElement row : assetPageCommonServerTableRows) {
            WebElement firstColCell = row.findElement(By.xpath(".//td//a"));
            firstColumnValues.add(firstColCell.getText().trim());
        }
        return firstColumnValues;
    }

    /*  this method is used to get the First Row First column text from the Asset List Page*/

    public String getFirstRowFirstColumnText() {

        WebElement firstRow = assetPageCommonServerTableRows.get(0);
        WebElement firstColCell = firstRow.findElement(By.xpath(".//td//a"));
        return firstColCell.getText().trim();
    }

    /**
     * Get text from first row for a given column header name
     * @param columnHeader the visible header text (e.g. "Category", "Item", "Location")
     * @return the text content of that cell in the first row
     */
    public String getFirstRowColumnText(String columnHeader) {
        int colIndex = getColumnNumberByCell(columnHeader);
        WebElement firstRow = assetPageCommonServerTableRows.get(0);
        WebElement cell = firstRow.findElement(By.xpath(".//td[" + colIndex + "]/div"));
        return cell.getText().trim();
    }

    /*this method is used to Validate the Asset Title Count,  Default Page size value, current Page number and
    the collecting the asset numbers and returning the values */

    public Map<String, Object> validateAssetPage() {

        String assetTotalTitleCount = assetCount.getText().trim();
        String totalTitleCount = assetTotalTitleCount.replaceAll("\\D+", "");

        List<String> assetNumbers = getAllAssetNumbers();
        System.out.println("assetNumbers: " + assetNumbers);
        ValidateContainsData("Default assetNumbers", "10", String.valueOf(assetNumbers.size()));

        validateDefaultPageSize(pageSizeDropdown);
        validateCurrentPageNumber(assetPageTableNxtEntryPagingInput);

        Map<String, Object> result = new HashMap<>();
        result.put("totalTitleCount", totalTitleCount);
        result.put("assetNumbers", assetNumbers);

        return result;
    }

    /*this method is used to sort the columns in the Asset Page using Index*/

    public void clickSortButtonByIndex(int sortingIndex) {

        int zeroBasedIndex = sortingIndex - 1;
        int columnIndex = zeroBasedIndex / 2;
        WebElement sortButton = assetPageAscenAndDesecenBtns.get(zeroBasedIndex);
        WebElement header = assetpagetableHeaders.get(columnIndex);
        WebElement directionElement = assetPageAscenAndDesecenBtnsDirection.get(columnIndex);

        String columnName = header.getText().trim();
        if (sortingIndex % 2 != 0) {
            jsClick(sortButton, "" + columnName + " button");
            explicitWait(2);
        } else {
            click(sortButton, "" + columnName + " button");
            explicitWait(2);
            jsClick(sortButton, "" + columnName + " button");
            explicitWait(2);
        }

        String direction = directionElement.getDomAttribute("direction");
        System.out.println("Direction value:" + direction);

        String cls = sortButton.getDomAttribute("class");
        boolean isActive = cls != null && cls.contains("r-grid__sorter__icon--active");
        ValidateContainsData(columnName + " sorted in " + direction + " order", "true", String.valueOf(isActive));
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

    /*this method is used to create half upper and half lower values*/
    public String halfUpperHalfLower(String s) {
        if (s == null) return null;
        int n = s.length();
        int mid = n / 2;
        String first = s.substring(0, mid).toUpperCase();
        String second = s.substring(mid).toLowerCase();
        return first + second;
    }

     /*this method is used to copy the data from Pdf and fetch the particular value from the key based
            sending the key parameter*/
    public Map<String, String> getPrintPreviewValuesForLabels(Set<String> labelsToExtract) throws Exception {

        Map<String, String> actual = new LinkedHashMap<>();

        Set<String> windowHandles = driver.getWindowHandles();
        int i = windowHandles.size();
        System.out.println("Total size of windows" + i);
        List<String> handlesList = new ArrayList<>(windowHandles);
        driver.switchTo().window(handlesList.get(2));

        try {
            // Click inside PDF viewer
            driver.findElement(By.tagName("body")).click();
            Thread.sleep(300);

            // Select all + copy
            Actions actions = new Actions(driver);
            actions.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
            Thread.sleep(250);
            actions.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
            Thread.sleep(600);

            // Read clipboard
            String pdfText = (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);

            if (pdfText == null) pdfText = "";
            // Normalize text (remove weird spaces)
            String normalizedPdf = pdfText.replace('\u00A0', ' ').replace('\u0009', ' ').replace("\r", "");
            // Extract value for each label (simple and robust)
            for (String label : labelsToExtract) {
                if (label == null || label.trim().isEmpty()) {
                    actual.put(label, "");
                    continue;
                }

                String regex = "(?i)" + Pattern.quote(label) + "\\s*:??\\s*(.*)";
                Matcher matcher = Pattern.compile(regex).matcher(normalizedPdf);

                if (matcher.find()) {
                    String raw = matcher.group(1).trim();
                    String value = raw.split("\\s+")[0].replace(":", "");

                    actual.put(label, value);
                } else {
                    actual.put(label, "");
                }
            }
            return actual;
        } finally {
            ((JavascriptExecutor) driver).executeScript("window.close();");
            driver.switchTo().window(handlesList.get(1));
        }
    }

    /*this method is used to validate the Edit asset model upper and lower case values*/
    public void verifyEditAssetModelUpperAndLowerCases(String text) throws Exception {

        clickAsset("Edit Asset");
        String model = editAssetModelInput.getDomProperty("value");
        System.out.println("Model before edit: "+model);
        String mixed = "";
        if(text.equals("halfUpperLower")) {
            mixed= halfUpperHalfLower(model);
        }
        else if(text.equals("upper")) {
            mixed = model.toUpperCase();
        }
        else if(text.equals("lower")) {
            mixed = model.toLowerCase();
        }

        editAssetModelInput.clear();
        editAssetModelInput.sendKeys(mixed);
        click(editAssetSubmitBtn, " save button after editing the model with mixed case");
        explicitWait(5);
        clickAsset("Edit Asset");
        model = editAssetModelInput.getDomProperty("value");
        boolean modelMatch = model.equals(mixed);
        ValidateContainsData("Model in filter selected option should match with the model we edited in asset details page "+model+"", "true", String.valueOf(modelMatch));
        click(editAssetCancelBtn, " Cancel button");
        explicitWait(5);
        click(filterButton, "Click on Filter button");
        selectDropDown(makeTypeFilterDropDown, makeTypeFilterDropDownOptions, "Whirlpool");
        selectDropDown(modelTypeFilterDropDown,modelTypeFilterDropDownOptions, mixed);
        explicitWait(5);
        String modelText = assetFilterModelSelectedOption.getText();
        System.out.println("Model in filter selected option: "+modelText);
        modelMatch = modelText.equals(mixed);
        ValidateContainsData("Model in filter selected option should match with the model we edited in asset page "+modelText+"", "true", String.valueOf(modelMatch));
        click(assetFilterCancelBtn, " Cancel button in filter");
        explicitWait(3);
        clickFirstRecord();
        explicitWait(3);
        getAssetTypeValue("Model");
        modelMatch = model.equals(mixed);
        ValidateContainsData("Model in filter selected option should match with the model we edited in asset details page "+modelText+"", "true", String.valueOf(modelMatch));
        click(assetBreadCrumb," asset breadcrumb");
        explicitWait(3);
        clickAsset("Print asset record");
        explicitWait(7);
        Map<String, String> expected = new LinkedHashMap<>();
        expected.put("Model", mixed);

        Map<String, String> actualFromPdf = getPrintPreviewValuesForLabels(expected.keySet());

        for (String key : expected.keySet()) {
            System.out.println("actual value:"+actualFromPdf.get("Model"));
            ValidateData("Verify Model for asset details — Actual: "+key+" " + actualFromPdf.get("Model") + ", Expected: " + expected.get("Model"), expected.get("Model"),actualFromPdf.get("Model"));
        }
        refresh();
        explicitWait(3);
        click(assetBreadCrumb," asset breadcrumb");
        explicitWait(3);
    }

    /*this method is used to validate the values in the activity tab details page with respect to the asset number and index which is nothing but the column number in the asset page list and expected
    value which we need to compare in the activity details page*/

    public void verifyValuesInUnitDetails(int index, String expected) {
        int totalRows = assetPageCommonServerTableRows.size();
        for (int i = 0; i < totalRows; i++) {
            List<WebElement> rows = assetPageCommonServerTableRows;
            WebElement currentRow = rows.get(i);
            WebElement assetNumber = currentRow.findElement(By.xpath(".//td["+index+"]//a"));
            String number = assetNumber.getText().trim();
            assetNumber.click();
            explicitWait(3);
            insActivityTab.click();
            explicitWait(3);
            assetActivityDateAscAndDscBtn.click();
            assetActivityDateAscAndDscBtn.click();
            explicitWait(3);
            String actual = activityTabValues.get(1).getText().trim();
            explicitWait(3);
            ValidateData("Verified the Statue for asset number "+number+" is same ",expected,actual);
            assetBreadCrumb.click();
            explicitWait(3);
        }
        explicitWait(5);
    }



    /**
     * Selects an item from the edit-asset Item dropdown that is NOT in the provided exclusion list.
     * This is used when the test needs to change an asset's item to one outside the top 5 KPI items.
     *
     * @param excludeItems List of item names to skip (e.g., top 5 KPI items)
     */
    public void assetItemEditDropdownSelectExcluding(List<String> excludeItems) {
        explicitWait(2);
        click(editAssetItemDropDown, "Click on 'Item DropDown'");
        explicitWait(3);
        for (int i = 0; i < editAssetItemDropDownOptions.size(); i++) {
            String optionText = editAssetItemDropDownOptions.get(i).getText().trim();
            if (!optionText.isEmpty() && !excludeItems.contains(optionText)) {
                click(editAssetItemDropDownOptions.get(i), "Select item not in top 5: " + optionText);
                System.out.println("Selected non-top-5 item: " + optionText);
                return;
            }
        }
        // Fallback: if all options are in top 5, select the last option
        click(editAssetItemDropDownOptions.get(editAssetItemDropDownOptions.size() - 1), "Fallback: select last item option");
    }

    /**
     * Selects an item from the edit-asset Item dropdown that IS in the provided inclusion list
     * but is different from the current item. This is used when the test needs to change an
     * asset's item to one that is part of the top 5 KPI items.
     *
     * @param includeItems List of item names to choose from (e.g., top 5 KPI items)
     * @param currentItem  The current item name to avoid selecting the same one
     * @return The name of the newly selected item
     */
    public String assetItemEditDropdownSelectIncluding(List<String> includeItems, String currentItem) {
        explicitWait(2);
        click(editAssetItemDropDown, "Click on 'Item DropDown'");
        explicitWait(3);
        for (int i = 0; i < editAssetItemDropDownOptions.size(); i++) {
            String optionText = editAssetItemDropDownOptions.get(i).getText().trim();
            if (!optionText.isEmpty() && includeItems.contains(optionText) && !optionText.equalsIgnoreCase(currentItem)) {
                click(editAssetItemDropDownOptions.get(i), "Select item in top 5: " + optionText);
                System.out.println("Selected top-5 item: " + optionText);
                return optionText;
            }
        }
        // Fallback: if no matching option found, select the first option that's different from current
        for (int i = 0; i < editAssetItemDropDownOptions.size(); i++) {
            String optionText = editAssetItemDropDownOptions.get(i).getText().trim();
            if (!optionText.isEmpty() && !optionText.equalsIgnoreCase(currentItem)) {
                click(editAssetItemDropDownOptions.get(i), "Fallback: select different item: " + optionText);
                return optionText;
            }
        }
        return currentItem;
    }

    /**
     * Opens the filter panel and filters assets by asset number, category, and item (type).
     * Used to verify an asset no longer appears under a specific category/item combination.
     *
     * @param assetNumber The asset number to enter in the filter
     * @param category    The category to select (e.g., "Flooring")
     * @param item        The item/type to select (e.g., "Carpet")
     */
    public void filterByAssetNumberCategoryAndItem(String assetNumber, String category, String item) {
        explicitWait(2);
        click(filterButton, "Click Filter button to open filter panel");
        explicitWait(2);

        // Enter asset number
        sendKeys(assetNumberFilterTxt, assetNumber, "Enter Asset Number in filter: " + assetNumber);
        explicitWait(1);

        // Select category from filter dropdown
        click(categoryTypeFilterDropDown, "Click Category filter dropdown");
        explicitWait(2);
        for (WebElement option : categoryTypeFilterDropDownOptions) {
            if (option.getText().trim().equalsIgnoreCase(category)) {
                click(option, "Select category: " + category);
                break;
            }
        }
        explicitWait(1);

        // Select item from filter dropdown
        click(itemTypeFilterDropDown, "Click Item filter dropdown");
        explicitWait(2);
        for (WebElement option : itemTypeFilterDropDownOptions) {
            if (option.getText().trim().equalsIgnoreCase(item)) {
                click(option, "Select item: " + item);
                break;
            }
        }
        explicitWait(1);

        // Click Find to apply filter
        click(findButton, "Click Find button to apply filter");
        explicitWait(5);
        System.out.println("Filter applied - Asset Number: " + assetNumber + ", Category: " + category + ", Item: " + item);
    }

    /**
     * Filter assets by asset number only
     * @param assetNumber the asset number to filter by
     */
    public void filterByAssetNumber(String assetNumber) {
        explicitWait(2);
        click(filterButton, "Click Filter button to open filter panel");
        explicitWait(2);
        sendKeys(assetNumberFilterTxt, assetNumber, "Enter Asset Number in filter: " + assetNumber);
        explicitWait(1);
        click(findButton, "Click Find button to apply filter");
        explicitWait(5);
        System.out.println("Filter applied - Asset Number: " + assetNumber);
    }

    /**
     * Retire an asset from the asset detail page.
     * Clicks the retired date calendar, selects today, and clicks Retire.
     * Uses locators matching the actual Retire Asset aside panel DOM.
     */
    public void retireAssetFromDetailPage(String assetNumber) {
        // Use asset-number-scoped locator to uniquely identify the date picker
        String scope = "//raul-list-item-subtitle[contains(.,'" + assetNumber + "')]/ancestor::raul-aside-body/div";
        WebElement datePickerInput = driver.findElement(By.xpath(scope + "//raul-date-picker//input"));
        jsScroll(datePickerInput);
        explicitWait(2);
        datePickerInput.click();
        explicitWait(2);

        // Click today's date in the scoped calendar
        driver.findElement(By.xpath(scope + "//raul-date-picker//table//td[contains(@class,'is-today')]")).click();
        explicitWait(1);

        // Click the scoped Retire button (footer is sibling of aside-body, so go up to raul-aside)
        driver.findElement(By.xpath("//raul-list-item-subtitle[contains(.,'" + assetNumber + "')]/ancestor::raul-aside//raul-aside-footer//button[@type='submit']")).click();
    }

}
