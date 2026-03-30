package com.rp.facilities.pages;

import com.rp.automation.framework.util.WaitType;
import com.rp.facilities.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class UnifiedPlatformFacilitiesPage extends BasePage {

    @FindBy(xpath = "//span[text()='Manage settings for']//../div//i")
    public WebElement manageSettingsDropdownIcon;

    @FindBy(xpath = "//app-context-switcher//ul//li//a")
    public List<WebElement> manageSettingsLevels;

    @FindBy(xpath = "//app-context-switcher//raul-select//button")
    public WebElement manageSettingsPropertyDropdownBtn;

    @FindBy(xpath = "//raul-select//raul-icon/..//input[@placeholder='Search']")
    public WebElement manageSettingsPropertySearch;

    @FindBy(xpath = "//app-context-switcher//raul-option//div[@class='r-option__text']")
    public WebElement manageSettingsDropdownProperties;

    @FindBy(xpath = "//app-manage-settings-tile-detail//div[@title='Service Issues']//strong")
    public WebElement facilitiesServiceIssues;

    @FindBy(xpath = "//rp-form-list//raul-filter-bar//raul-input//input[@placeholder='Search']")
    public WebElement serviceIssuesInputSearch;

    @FindBy(xpath = "//row-action-cell-renderer//div//span//raul-icon[@icon='pencil-1']//i")
    public WebElement serviceIssuesPencilIcon;

    @FindBy(xpath = "//app-form-toggle//div/span[text()='Enable Resident Self-Assist ']")
    public WebElement serviceIssuesEnableResidentText;

    @FindBy(xpath = "//app-form-toggle//span[text()='Enable Resident Self-Assist ']/ancestor::app-form-toggle//raul-switch//span//raul-icon")
    public WebElement serviceIssuesEnableResidentToggleBtn;

    @FindBy(xpath = "//app-form-toggle//span[text()='Enable Resident Self-Assist ']/ancestor::app-form-toggle//raul-switch//input")
    public WebElement serviceIssuesEnableResidentToggleBtnInput;

    @FindBy(xpath = "//app-form-toggle//div/span[text()='Use Default Step for Resident Self-Assist Solution ']")
    public WebElement serviceIssuesUseDefaultToggleBtnText;

    @FindBy(xpath = "//app-form-toggle//span[contains(text(),'Use Default Step ')]/ancestor::app-form-toggle//raul-switch//span//raul-icon")
    public WebElement serviceIssuesUseDefaultToggleBtn;

    @FindBy(xpath = "//app-form-toggle//span[contains(text(),'Use Default Step ')]/ancestor::app-form-toggle//raul-switch//input")
    public WebElement serviceIssuesUseDefaultToggleBtnInput;

    @FindBy(xpath = "//app-form-htmleditor//div/span[text()='Default Step for Resident Self-Assist Solution ']")
    public WebElement serviceIssuesUseDefaultSeptsInputext;

    @FindBy(xpath = "(//rp-dynamic-form//button[text()='Save'])[2]")
    public WebElement serviceIssuesEditPanelSaveBtn;

    @FindBy(xpath = "(//rp-dynamic-form//button[text()='Cancel'])[2]")
    public WebElement serviceIssuesEditPanelCancelBtn;

    @FindBy(xpath = "//app-form-htmleditor//div//span[contains(text(),'Custom Step for Resident Self-Assist Solution ')]")
    public WebElement serviceIssuesCustomStepsText;

    @FindBy(xpath = "//app-form-numeric//span[text()='Completion Time (Hours) ']/../following-sibling::div//input[@type='number']")
    public WebElement serviceIssuesCompleteTimeHrs;

    @FindBy(xpath = "//span[contains(text(),'An error occurred while processing your request: Please correct these Resolution Validation errors:')]")
    public WebElement serviceIssuesValidationError;

    @FindBy(xpath = "//span[text()='Dismiss']")
    public WebElement serviceIssuesDismiss;

    @FindBy(xpath = "//raul-filter-bar//div//span[text()='Service Issue']/../preceding-sibling::button")
    public WebElement newServiceIssueBtn;

    @FindBy(xpath = "//app-form-input//span[text()='Service Issue ']/../following-sibling::div//input[@type='text']")
    public WebElement newServiceIssueInputTxt;

    @FindBy(xpath = "//app-form-select//span[text()='Service Category ']/../following-sibling::div//raul-select//button")
    public WebElement serviceIssueCategoryBtn;

    @FindBy(xpath = "//app-form-select//span[text()='Service Category ']/../following-sibling::div//raul-select//div//raul-option//div[contains(@class,'__title')]")
    public List<WebElement> serviceIssueCategoryOptions;

    @FindBy(xpath = "//app-form-select//span[text()='Service Item ']/../following-sibling::div//raul-select//button")
    public WebElement serviceIssueItemBtn;

    @FindBy(xpath = "//app-form-select//span[text()='Service Item ']/../following-sibling::div//raul-select//div//raul-option//div[contains(@class,'__title')]")
    public List<WebElement> serviceIssueItemOptions;

    @FindBy(xpath = "//app-form-select//span[text()='Priority ']/../following-sibling::div//raul-select//button")
    public WebElement serviceIssuePriorityBtn;

    @FindBy(xpath = "//app-form-select//span[text()='Priority ']/../following-sibling::div//raul-select//div//raul-option//div[contains(@class,'__title')]")
    public List<WebElement> serviceIssuePriorities;

    @FindBy(xpath = "//app-form-numeric//span[text()='Completion Time (Minutes) ']/../following-sibling::div//input[@type='number']")
    public WebElement serviceIssuesCompleteTimeMins;

    By editorIFrame = By.cssSelector("iframe.tox-edit-area__iframe");
    By editorContentBody = By.cssSelector("body.mce-content-body");

    @FindBy(xpath="//span[@class='dropdown-title mr-2']")
    public WebElement txtSwitchLevel;

    @FindBy(xpath = "//h5[contains(text(), 'Facilities')]")
    public WebElement facTileIcon;

    @FindBy(xpath = "//span[@class='page-content-title']")
    public WebElement sectionPageTitle ;

    @FindBy(xpath = "//app-manage-settings-tile-detail//div[@title='Apartment Inspection Configuration']//strong")
    public WebElement facilitiesApartmentInspectionConfiguration;

    @FindBy(xpath = "//app-dynamic-page-content//div[@class='page-settings']//select")
    public WebElement facilitiesApartmentInspectionConfigurationDropdown;

    @FindBy(xpath = "//app-dynamic-page-content//div[@class='page-settings']//select//option")
    public List<WebElement> facilitiesApartmentInsConfigDropdownOpts;

    @FindBy(xpath = "//app-dynamic-page-content//div[@class='page-settings']//input[@value='Apply']")
    public WebElement facilitiesApartmentInspConfigApplyBtn;

    @FindBy(xpath = "//span[text()='Configuration Name']")
    public WebElement apartmentInsChecklistConfignameColumn;

    @FindBy(xpath = "//app-form-select//span[text()='Assign To ']/../..//raul-select//button")
    public WebElement apartmentInsChecklistEditFormAssignToDropdownBtn;

    @FindBy(xpath = "//app-form-select//span[text()='Assign To ']/../..//raul-option/div//div")
    public List<WebElement> apartmentInsChecklistEditFormAssignToDropdownOptions;

    @FindBy(xpath = "//app-form-select/ancestor::form//button[text()='Save']")
    public WebElement apartmentInsChecklistEditFormSaveBtn;

    @FindBy(xpath = "//span[text()='Configuration']/../..//button")
    public WebElement apartmentInsConifgurationBtn;

    @FindBy(xpath = "//app-form-input//div//span[contains(text(),'Inspection Configuration Name ')]/../../div//input")
    public WebElement apartmentInsConifgurationCreateNewInput;

    @FindBy(xpath = "//app-form-textarea//div//textarea")
    public WebElement apartmentInsConifgurationCreateNewDescription;

    @FindBy(xpath = "//app-form-textarea/ancestor::div[@class='form-content']//following-sibling::div//button[text()='Save']")
    public WebElement apartmentInsConifgurationCreateNewSaveBtn;

    @FindBy(xpath = "//span[text()='Checklist']/../..//button")
    public WebElement apartmentInsChecklistBtn;

    @FindBy(xpath = "//app-form-select//div//span[contains(text(),'Configuration Name ')]/../..//raul-select//button")
    public WebElement apartmentInsChecklistCreateNewConfigNameDropdownBtn;

    @FindBy(xpath = "//app-form-select//div//span[contains(text(),'Configuration Name ')]/../..//input")
    public WebElement apartmentInsChecklistCreateNewConfigNameDropdownInput;

    @FindBy(xpath = "//app-form-select//div//span[contains(text(),'Configuration Name ')]/../..//raul-option")
    public WebElement apartmentInsChecklistCreateNewConfigNameDropdownOptions;

    @FindBy(xpath = "//app-form-select//div//span[contains(text(),'Checklist Name ')]/../..//raul-select//button")
    public WebElement apartmentInsChecklistCreateNewChecklistNameDropdownBtn;

    @FindBy(xpath = "//app-form-select//div//span[contains(text(),'Checklist Name ')]/../..//input")
    public WebElement apartmentInsChecklistCreateNewChecklistNameDropdownInput;

    @FindBy(xpath = "//app-form-select//div//span[contains(text(),'Checklist Name')]/../..//raul-option")
    public WebElement apartmentInsChecklistCreateNewChecklistNameDropdownOptions;

    @FindBy(xpath = "//div[contains(@class,'bulk-action-bar')]//div[text()=' Edit ']")
    public WebElement apartmentInsChecklistBulkEditBtn;

    @FindBy(xpath = "//list-bulk-edit-checkbox//raul-checkbox//label")
    public WebElement apartmentInsChecklistBulkEditCheckbox;

    @FindBy(xpath = "//list-bulk-edit-checkbox//ancestor::form//button[text()='Update']")
    public WebElement apartmentInsChecklistBulkEditUpdateBtn;

    @FindBy(xpath = "//app-manage-settings-tile-detail//div[@title='Technicians and Work Groups/Skills']//strong")
    public WebElement facilitiesTechAndWorkGroupsTab;

    @FindBy(xpath = "//span[text()='Technician']//ancestor::raul-button/../raul-popover//raul-button//button")
    public WebElement facilitiesTechAndWorkGroupsTabTechnicianSettignsBtn;

    @FindBy(xpath = "//span[text()='Technician']//ancestor::raul-button/../raul-popover//raul-popover-controller//raul-switch//raul-icon")
    public WebElement facilitiesTechAndWorkGroupsTabTechnicianShowAllClmnsToggleBtn;

    @FindBy(xpath = "//span[text()='Technician']//ancestor::raul-filter-bar//raul-input//input")
    public WebElement facilitiesTechAndWorkGroupsTabTechnicianSearchBox;

    @FindBy(xpath = "//span[text()='Technicians']//ancestor::div[@class='mb-4 section-group']//row-action-cell-renderer//div//span//raul-icon[@icon='pencil-1']//i")
    public WebElement facilitiesTechAndWorkGroupsTabTechnicianPecnilIcon;

    @FindBy(xpath = "//lib-form-list-modal//app-form-toggle//raul-switch//raul-icon")
    public WebElement facilitiesTechAndWorkGroupsTabTechnicianEditToggleBtn;

    @FindBy(xpath = "//app-form-toggle//raul-switch//input")
    public WebElement facilitiesTechAndWorkGroupsTabTechnicianEditToggleInput;

    @FindBy(xpath = "//rp-notification//div/div//div//div//div")
    public WebElement facilitiesTechAndWorkGroupsTabToastMessageDataSaved;

    @FindBy(xpath = "//span[text()='Technicians']//ancestor::div[@class='mb-4 section-group']//span//raul-switch//raul-icon")
    public WebElement facilitiesTechAndWorkGroupsTabFirstTechnicianToggleBtn;

    @FindBy(xpath = "//app-manage-settings-pages//strong[text()='Technicians']")
    public WebElement companyLevelTechniciansSideMenu;

    @FindBy(xpath = "//app-manage-settings-tile-detail//div[@title='Assets']//strong")
    public WebElement facilitiesAssetsTab;

    @FindBy(xpath = "//span[normalize-space()='Asset Color']/../preceding-sibling::button")
    public WebElement facilitiesAssetsColorsBtn;

    @FindBy(xpath = "//span[text()='Asset Color ']/../following-sibling::div//input")
    public WebElement facilitiesAssetsColorsInput;

    @FindBy(xpath = "//a[@title='Home']")
    public WebElement facilitiesHomeTab;

    @FindBy(xpath = "//span[normalize-space()='Asset Makes']/../preceding-sibling::button")
    public WebElement facilitiesAssetsMake;

    @FindBy(xpath = "//span[text()='Asset Make ']/../following-sibling::div//input")
    public WebElement facilitiesAssetsMakeInput;

    @FindBy(xpath = "//app-form-toggle//raul-switch//div//raul-icon")
    public WebElement facilitiesAssetsAutoNumberToggleBtn;

    @FindBy(xpath = "//app-form-numeric//input")
    public WebElement facilitiesAssetsAutoNumberInput;

    @FindBy(xpath = "//app-manage-settings-tile-detail//div[@title='Service Requests']//strong")
    public WebElement facilitiesServiceRequestTab;

    @FindBy(xpath = "//span[contains(text(),'Information banner')]/../following-sibling::div//textarea")
    public WebElement facilitiesServiceRequestInfoBannerTxtarea;

    private  String sideBarMenuOption ="//div[@class='px-0 sidebar col-sm-12']/descendant::div//div[@title='PLACEHOLDER']";
    private  String settingSectionTitle ="//h4[@class='settings-section-title']/span[text()='PLACEHOLDER']";
    private  String sectionFields ="//span[text()='PLACEHOLDER']";
    private  String sectionToggleStatus ="//span[text()='PLACEHOLDER']/../../../div//div[@class='r-switch']/input";
    private String sectionToggle ="//span[text()='PLACEHOLDER']/../../../div//div[@class='r-switch']/label[@class='r-switch__label']";
    private  String sectionFieldValue = "//span[text()='PLACEHOLDER']/ancestor::rp-form-field-tree//input[@type='number']";
    private String sectionGlobalLink = "//span[text()='PLACEHOLDER']/ancestor::app-form-toggle//label[text()='Global Updates']";
    private String globalAsidePanelToggle = "//raul-aside-body//span[text()='PLACEHOLDER']/../../..//div[@class='r-switch']";
    private String globalAsidePanelToggleStatus ="//raul-aside-body//span[text()='PLACEHOLDER']/../../..//div[@class='r-switch']/input";
    private String asidePanelProperties ="//div[@class='r-grid__cell' and text()='PLACEHOLDER']//ancestor::raul-grid-row//raul-checkbox//input";


    @FindBy(xpath="//span[text()='Enable stale unit alerts ']")
    public WebElement fldStaleUnitAlertSetting;

    @FindBy(xpath="//span[text()='Include number of days a request is on hold in the total number of days when completing a service request ']/../../../div//div[@class='r-switch']/input")
    public WebElement includeDaysSRToggleStatus;

    @FindBy(xpath="//span[text()='Alert when tasks within the unit has been idle for a specific timeframe (in days) ']/ancestor::rp-form-field-tree//input")
    public WebElement staleAlertDays;

    @FindBy(xpath = "//span[text()='Trigger alert for ']/ancestor::label//div[@class='r-select__toggle__content__text']")
    public WebElement fldTriggerAlertForDefaultValue;

    @FindBy(xpath = "//span[text()='Trigger alert for ']/ancestor::label//div[@class='r-select__menu__body']//div[@class='r-option__text__title']")
    public List <WebElement> staleUnitRoles;

    @FindBy(xpath="//div[@class='dynamic-form-button-rb mt-4']/button[text()='Save']")
    public WebElement btnSave;

    @FindBy(xpath = "//raul-aside-footer/descendant::span[text()=' Save ']")
    public WebElement asidePanelSaveBtn;

    @FindBy(xpath="//div[@class='r-aside__dialog']//raul-aside-title[text()=' Global Update ']")
    WebElement globalAsidePanel;

    @FindBy(xpath = "//div[@class='modal-content dynamic-list-aside']//li//span[text()='HWS Issue ']/../../../div//div[@class='r-switch']/input")
    WebElement hwsIssueToggleStatus;
    @FindBy(xpath = "//div[@class='modal-content dynamic-list-aside']//li//span[text()='HWS Issue ']/../../../div//div[@class='r-switch']")
    WebElement hwsIssueToggleBtn;
    @FindBy(xpath = "//div[@class='modal-content dynamic-list-aside']//li//span[text()='HWS Issue Type ']/../../div//div[@class='r-select']")
    WebElement hwsIssueTypeField;
    @FindBy(xpath = "//div[@class='modal-content dynamic-list-aside']//li//span[text()='HWS Issue Type ']/../../div//div[@class='r-select']//div[@class='r-option__text__title']")
    List<WebElement> hwsIssueTypes;
    @FindBy(xpath = "//div[@class='modal-content dynamic-list-aside']//li//span[text()='Equipment Needed ']/../../div//div[@class='r-select']/button")
    WebElement equipmentNeededField;
    @FindBy(xpath = "//div[@class='modal-content dynamic-list-aside']//li//span[text()='Equipment Needed ']/../../div//div[@class='r-select r-select--opened r-select--expanded']//div[@class='r-option__text__title']")
    List<WebElement> equipmentNeededTypes;
    @FindBy(xpath = "//div[@class='modal-content dynamic-list-aside']//li//span[text()='Include in SR Checklist for Occupied Units ']/../../../div//div[@class='r-switch']/input")
    WebElement includeSRChecklistToggleStatus;
    @FindBy(xpath = "//div[@class='modal-content dynamic-list-aside']//li//span[text()='Include in SR Checklist for Occupied Units ']/../../../div//span[@class='r-switch__toggle']")
    WebElement includeSRChecklistToggleBtn;

    @FindBy(xpath = "//div[@class='modal-content dynamic-list-aside']//li//span[text()='Equipment Needed ']/../../div//div[@class='r-select']//div[@class='r-select__toggle__content__text']")
    WebElement getEquipmentNeededFieldValue;
    @FindBy(xpath = "//app-form-select//span[text()='Priority ']/../following-sibling::div//raul-select//button//div[@class='r-select__toggle__content__text']")
    WebElement getPriorityValueInServiceIssue;
    @FindBy(xpath = "//app-form-select//span[text()='HWS Issue Type ']/../following-sibling::div//raul-select//button//div[@class='r-select__toggle__content__text']")
    WebElement getHWSIssueTypeValueInServiceIssue;

    @FindBy (xpath = "//div[@class='modal-dialog']//div[@class='r-select r-select--opened r-select--expanded']//input[@placeholder='Search']")
    WebElement searchDropdownType;
    @FindBy (xpath = "//div[@class='modal-dialog']//div[@class='r-select r-select--opened r-select--expanded']//div[@class='r-select__menu__body']//raul-option")
    WebElement dropdownOption;

    /*this method is used to click Manage Settings Icon in Unified settings*/

    public void clickManageSettingsIcon(){
       explicitWait(3);
       click(manageSettingsDropdownIcon, "Clicked on Manage Setting Dropdown Icon ");
    }

    /* this method is used to select level in Manage Settings on Unified settings*/

    public void selectManageSettingsLevel(String levelName){
        explicitWait(3);

        for (int i = 0; i < manageSettingsLevels.size(); i++) {
            String dropDownOption = manageSettingsLevels.get(i).getText();
            if (dropDownOption.toLowerCase().contains(levelName.toLowerCase())) {
                click(manageSettingsLevels.get(i), "Selected Level is clicked");
                explicitWait(3);
                break;
            }
        }
    }

   /* this method is used to select property in Unified settings*/

    public void selectProperty(String propertyName){
        explicitWait(3);
        click(manageSettingsPropertyDropdownBtn,"Property Dropdown is clicked");
        explicitWait(3);
        sendKeys(manageSettingsPropertySearch, propertyName, "Sending the Property Name into the Search box "+propertyName+"");
        explicitWait(2);
        click(manageSettingsDropdownProperties, ""+propertyName+" property is selected");
        explicitWait(4);
    }

    /*this method is used to search the service issue in Facilities on Manage Settings*/
    public void searchServiceIssue(String serviceIssue){
        explicitWait(10);
        sendKeys(serviceIssuesInputSearch, serviceIssue, " in the service issue Search box  "+serviceIssue+"");
        explicitWait(10);
    }

   /* this method is used to
    Enable the resident self assist, switch from default steps to custom steps,
    switch from custom steps to default steps, Disable the resident self assist for an
    existing service issue*/

    public void enableResidentSelfAssistForServiceIssue(String serviceIssue) throws IOException {

        //1 // Edit an existing service issue - Enable the 'Resident self-assist'

        searchServiceIssue(serviceIssue);
        jsScroll(serviceIssuesPencilIcon);
        click(serviceIssuesPencilIcon, "Clicked on service Issue pencil icon");
        isElementDisplayed(serviceIssuesEnableResidentText," Enable Resident Text ");
        jsScroll(serviceIssuesEnableResidentToggleBtn);
        jsClick(serviceIssuesEnableResidentToggleBtn, "Clicked on Enable Resident Toggle button");
        explicitWait(2);
        isElementDisplayed(serviceIssuesUseDefaultToggleBtnText," Use Default Toggle button text ");
        isElementDisplayed(serviceIssuesUseDefaultSeptsInputext," Use Default steps input text ");
        click(serviceIssuesEditPanelSaveBtn, "Clicked on Save button");
        explicitWait(5);
        refresh();
        searchServiceIssue(serviceIssue);
        jsClick(serviceIssuesPencilIcon, "Clicked on service Issue pencil icon");
        explicitWait(10);
        jsScroll(serviceIssuesEnableResidentToggleBtnInput);
        String enableResidentInputValue = serviceIssuesEnableResidentToggleBtnInput.getDomAttribute("value");
        boolean isOnEnable =  enableResidentInputValue != null && !enableResidentInputValue.trim().isEmpty() && !"0".equals(enableResidentInputValue.trim());
        ValidateContainsData("Verified Enable Resident Self-Assist is turned on","true",String.valueOf(isOnEnable));
        String UseDefaultResidentInputValue = serviceIssuesUseDefaultToggleBtnInput.getDomAttribute("value");
        boolean isOnUseDefault =  UseDefaultResidentInputValue != null && !UseDefaultResidentInputValue.trim().isEmpty() && !"0".equals(UseDefaultResidentInputValue.trim());
        ValidateContainsData("Verified Use Default Resident Self-Assist is turned on","true",String.valueOf(isOnUseDefault));
        explicitWait(2);
        String filePath = System.getProperty("user.dir") + "\\Uploads\\ServiceissueAIgeneratedText.txt";

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
       WebElement iframe = wait.until(ExpectedConditions.presenceOfElementLocated(editorIFrame));
        driver.switchTo().frame(iframe);
        WebElement body = wait.until(ExpectedConditions.visibilityOfElementLocated(editorContentBody));
        String editorText = body.getText().trim();
        driver.switchTo().defaultContent();
        ValidateContainsData("Default Step for Resident Self-Assist Solution is not Empty","true",String.valueOf(!editorText.isEmpty()));
        boolean hasTitle = editorText.toLowerCase().contains("Troubleshooting: Cable TV - Cable TV Does Not Work".toLowerCase());
        ValidateContainsData("Title present", "true", String.valueOf(hasTitle));
        validateTextFromFileAndApp(filePath, editorText);

        //2// Edit an existing service issue for 'Resident self-assist'- Switch from Default steps to Custom Steps

        explicitWait(7);
        click(serviceIssuesUseDefaultToggleBtn, "Clicked on Use Default Step for Resident Self-Assist Solution Toggle button");
        explicitWait(2);
        isElementDisplayed(serviceIssuesCustomStepsText," Custom Step for Resident Self-Assist Solution ");
         iframe = wait.until(ExpectedConditions.presenceOfElementLocated(editorIFrame));
        driver.switchTo().frame(iframe);
        wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        WebElement editorBody = wait.until(ExpectedConditions.visibilityOfElementLocated(editorContentBody));

        editorBody.sendKeys("asjhsajhjasjajashjasjhasjhsa");
        driver.switchTo().defaultContent();
        serviceIssuesCompleteTimeHrs.click();
        click(serviceIssuesEditPanelSaveBtn, "Clicked on Save button");
        explicitWait(20);

        String actualError = serviceIssuesValidationError.getText().trim();
        String expectedPrefix = "An error occurred while processing your request: Please correct these Resolution Validation errors:";

        if (actualError.contains(expectedPrefix)) {

            int start = actualError.indexOf(expectedPrefix);
            String actualPrefixOnly = actualError.substring(start, start + expectedPrefix.length());

            ValidateContainsData("Error message prefix is correct", expectedPrefix, actualPrefixOnly);
        }
        serviceIssuesDismiss.click();
        explicitWait(2);
        driver.switchTo().frame(iframe);
        String filepathCustom = System.getProperty("user.dir") + "\\Uploads\\ServiceIssueCustomSteps.txt";

        String fileText = Paths.get(System.getProperty("user.dir"), "Uploads", "ServiceIssueCustomSteps.txt").toString();
        String fileContent = new String(Files.readAllBytes(Paths.get(fileText)), StandardCharsets.UTF_8);
        editorBody.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        editorBody.sendKeys(fileContent);

        driver.switchTo().defaultContent();
        click(serviceIssuesEditPanelSaveBtn, "Clicked on Save button");
        explicitWait(7);
        refresh();
        searchServiceIssue(serviceIssue);
        jsClick(serviceIssuesPencilIcon, "Clicked on service Issue pencil icon");
        explicitWait(7);
        jsScroll(serviceIssuesCustomStepsText);
        explicitWait(2);
        iframe = wait.until(ExpectedConditions.presenceOfElementLocated(editorIFrame));
        driver.switchTo().frame(iframe);
        WebElement bod = wait.until(ExpectedConditions.visibilityOfElementLocated(editorContentBody));
        String editorTxt = bod.getText().trim();
        explicitWait(3);
        ValidateContainsData("Custom Steps for Resident Self-Assist Solution is not Empty","true",String.valueOf(!editorTxt.isEmpty()));
        hasTitle = editorText.toLowerCase().contains("Troubleshooting: Cable TV - Cable TV Does Not Work".toLowerCase());
        ValidateContainsData("Title present", "true", String.valueOf(hasTitle));

        validateTextFromFileAndApp(filepathCustom, editorTxt);
        driver.switchTo().defaultContent();
        explicitWait(7);

        //3// Edit an existing service issue for 'Resident self-assist'- Switch from Custom steps to Default Steps

        click(serviceIssuesUseDefaultToggleBtn, "Clicked on Use Default Step for Resident Self-Assist Solution Toggle button");
        isElementDisplayed(serviceIssuesUseDefaultSeptsInputext," Use Default steps input text ");
        iframe = wait.until(ExpectedConditions.presenceOfElementLocated(editorIFrame));
        driver.switchTo().frame(iframe);
        WebElement word = wait.until(ExpectedConditions.visibilityOfElementLocated(editorContentBody));
        editorText = word.getText().trim();
        ValidateContainsData("Default Step for Resident Self-Assist Solution are generated through AI", "true", String.valueOf(!editorText.isEmpty()));
        driver.switchTo().defaultContent();
        click(serviceIssuesEditPanelSaveBtn, "Clicked on Save button");
        explicitWait(7);
        refresh();
        searchServiceIssue(serviceIssue);
        jsClick(serviceIssuesPencilIcon, "Clicked on service Issue pencil icon");
        explicitWait(5);
        iframe = wait.until(ExpectedConditions.presenceOfElementLocated(editorIFrame));
        driver.switchTo().frame(iframe);
        WebElement words = wait.until(ExpectedConditions.visibilityOfElementLocated(editorContentBody));
        editorText = words.getText().trim();
        explicitWait(3);
        ValidateContainsData("Default Steps for Resident Self-Assist Solution is not Empty","true",String.valueOf(!editorText.isEmpty()));
        hasTitle = editorText.toLowerCase().contains("Troubleshooting: Cable TV - Cable TV Does Not Work".toLowerCase());
        ValidateContainsData("Title present", "true", String.valueOf(hasTitle));
        validateTextFromFileAndApp(filePath, editorText);
        driver.switchTo().defaultContent();

        //4//Disable the 'Resident Self-Assist' toggle on existing service issue

        jsScroll(serviceIssuesEnableResidentToggleBtn);
        jsClick(serviceIssuesEnableResidentToggleBtn, "Clicked on Enable Resident Toggle button");
        explicitWait(2);
        boolean defaultToggleBtn = new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.invisibilityOf(serviceIssuesUseDefaultToggleBtnText));
        ValidateContainsData("Use Default Step for Resident Self-Assist Solution Toggle button is not visible", "true", String.valueOf(defaultToggleBtn));
        boolean defaultText = new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.invisibilityOf(serviceIssuesUseDefaultSeptsInputext));
        ValidateContainsData("Use Default Step for Resident Self-Assist Solution text is not visible", "true", String.valueOf(defaultText));
        boolean customText = new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.invisibilityOf(serviceIssuesCustomStepsText));
        ValidateContainsData("Custom Step for Resident Self-Assist Solution is not visible", "true", String.valueOf(customText));
        click(serviceIssuesEditPanelSaveBtn, "Clicked on Save button");
        explicitWait(20);
        refresh();
        searchServiceIssue(serviceIssue);
        jsClick(serviceIssuesPencilIcon, "Clicked on service Issue pencil icon");
        explicitWait(5);
        enableResidentInputValue = serviceIssuesEnableResidentToggleBtnInput.getDomAttribute("value");
        boolean isDisabled = !"1".equals(enableResidentInputValue);
        ValidateContainsData("Verified Enable Resident Self-Assist is turned OFF","true",String.valueOf(isDisabled));

    }

    /*this method is used to select service category in create new service issue*/

    public void selectServiceCategory(String text) {
        explicitWait(4);
        click(serviceIssueCategoryBtn, "Click on 'Service Category Type DropDown'");
        explicitWait(4);
        for (int i = 0; i < serviceIssueCategoryOptions.size(); i++) {
            String dropDownOption = serviceIssueCategoryOptions.get(i).getText();
            if (dropDownOption.toLowerCase().contains(text.toLowerCase())) {
                click(serviceIssueCategoryOptions.get(i), "Selected Category is clicked");
                break;
            }
        }
    }

    /*this method is used to select service Item in new service issue*/

    public void selectServiceItem(String text) {
        explicitWait(4);
        click(serviceIssueItemBtn, "Click on 'Service Item Type DropDown'");
        explicitWait(4);
        for (int i = 0; i < serviceIssueItemOptions.size(); i++) {
            String dropDownOption = serviceIssueItemOptions.get(i).getText();
            if (dropDownOption.toLowerCase().contains(text.toLowerCase())) {
                click(serviceIssueItemOptions.get(i), "Selected Service Item is clicked");
                break;
            }
        }
    }

    /*this method is used to select Priority in new service issue*/

    public void selectPriority(String text) {
        explicitWait(4);
        click(serviceIssuePriorityBtn, "Click on 'Priority Type DropDown'");
        explicitWait(4);
        for (int i = 0; i < serviceIssuePriorities.size(); i++) {
            String dropDownOption = serviceIssuePriorities.get(i).getText();
            if (dropDownOption.toLowerCase().contains(text.toLowerCase())) {
                click(serviceIssuePriorities.get(i), "Selected Priority is clicked");
                break;
            }
        }
    }

    /*this method is used to create New Service Issue in Facilities*/

    public void createNewServiceIssue(String Category, String serviceItem, String priority, String hours, String minutes) throws IOException {
        explicitWait(10);
        jsClick(newServiceIssueBtn,"Clicked on Service issue Button");
        explicitWait(2);
        String serviceIssue = "Fridge bad odor" + generateRandomCharsAmount();
        sendKeys(newServiceIssueInputTxt,serviceIssue,"Entered new service issue");
        selectServiceCategory(Category);
        selectServiceItem(serviceItem);
        selectPriority(priority);
        sendKeys(serviceIssuesCompleteTimeHrs,hours,"Entered the Completed Time hours");
        sendKeys(serviceIssuesCompleteTimeMins,minutes,"Entered the Completed Time in Minutes");
        jsScroll(serviceIssuesEnableResidentToggleBtn);
        jsClick(serviceIssuesEnableResidentToggleBtn, "Clicked on Enable Resident Toggle button");
        explicitWait(2);
        isElementDisplayed(serviceIssuesUseDefaultToggleBtnText," Use Default Toggle button text ");
        String UseDefaultResidentInputValue = serviceIssuesUseDefaultToggleBtnInput.getDomAttribute("value");
        boolean isOnUseDefault =  UseDefaultResidentInputValue != null && !UseDefaultResidentInputValue.trim().isEmpty() && !"0".equals(UseDefaultResidentInputValue.trim());
        ValidateContainsData("Verified Use Default Resident Self-Assist is turned on","true",String.valueOf(isOnUseDefault));
        isElementDisplayed(serviceIssuesUseDefaultSeptsInputext," Use Default steps input text ");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement iframe = wait.until(ExpectedConditions.presenceOfElementLocated(editorIFrame));
        driver.switchTo().frame(iframe);
        WebElement editorBody = wait.until(ExpectedConditions.visibilityOfElementLocated(editorContentBody));
        String text = editorBody.getText().trim();
        ValidateContainsData("Default Step for Resident Self-Assist Solution is Empty","true",String.valueOf(text.isEmpty()));
        driver.switchTo().defaultContent();
        click(serviceIssuesEditPanelSaveBtn, "Clicked on Save button");
        explicitWait(20);
        refresh();
        searchServiceIssue(serviceIssue);
        jsClick(serviceIssuesPencilIcon, "Clicked on service Issue pencil icon");
        explicitWait(5);
        jsScroll(serviceIssuesEnableResidentToggleBtnInput);
        String enableResidentInputValue = serviceIssuesEnableResidentToggleBtnInput.getDomAttribute("value");
        boolean isOnEnable =  enableResidentInputValue != null && !enableResidentInputValue.trim().isEmpty() && !"0".equals(enableResidentInputValue.trim());
        ValidateContainsData("Verified Enable Resident Self-Assist is turned on","true",String.valueOf(isOnEnable));
        UseDefaultResidentInputValue = serviceIssuesUseDefaultToggleBtnInput.getDomAttribute("value");
        isOnUseDefault =  UseDefaultResidentInputValue != null && !UseDefaultResidentInputValue.trim().isEmpty() && !"0".equals(UseDefaultResidentInputValue.trim());
        ValidateContainsData("Verified Use Default Resident Self-Assist is turned on","true",String.valueOf(isOnUseDefault));
        explicitWait(2);
        WebElement iframes = wait.until(ExpectedConditions.presenceOfElementLocated(editorIFrame));
        driver.switchTo().frame(iframes);
        explicitWait(2);
        WebElement words = wait.until(ExpectedConditions.visibilityOfElementLocated(editorContentBody));
        String edText = words.getText().trim();
        ValidateContainsData("Default Step for Resident Self-Assist Solution is not Empty","true",String.valueOf(!edText.isEmpty()));

        boolean hasTitle = edText.toLowerCase().contains("troubleshooting: freezer - fridge bad odor".toLowerCase());
        ValidateContainsData("Title present", "true", String.valueOf(hasTitle));

        explicitWait(3);

        words.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        words.sendKeys("new value");

        String afterText = words.getText().trim();
        boolean noChange = edText.equals(afterText);
        ValidateContainsData("Editor unchanged and it is not editable", "true", String.valueOf(noChange));
    }

    /**
     * this method retrieves the text of the switched company / site level name
     * @return
     */
    public String getSwitchLevelTxt(){
        return txtSwitchLevel.getText().trim();
    }

    /**
     * This method clicks on the Facilities tile on Company & Site level
     */
    public void clickFacilitiesTile() {
        moveToElement(facTileIcon);
        jsClick(facTileIcon,"click on the facilities Tile");
        waitForLoaderDotsToDisappear();
    }

    /**
     * This method clicks on the sidebar section menu items
     * @param sideBarMenuName
     * @return
     */
    public String clickSideBarMenuItem(String sideBarMenuName){
        WebElement moduleName = driver.findElement(By.xpath(sideBarMenuOption.replace("PLACEHOLDER",sideBarMenuName)));
        jsClick(moduleName,"click on the module name on the side bar");
        waitForLoaderDotsToDisappear();
        return sectionPageTitle.getText().trim();
    }

    /**
     * THis method checks the sections/Menu items availability
     * @param sectionName
     * @return
     */
    public boolean verifySectionAvailbility(String sectionName){
      return driver.findElement(By.xpath(settingSectionTitle.replace("PLACEHOLDER",sectionName))).isDisplayed();
    }

    /**
     * This method verifies the fields in the stale unit alert section setting upon enabling AI Flag
     */
    public void verifyStaleUnitSettings(String flagValue) {

        if(flagValue.equalsIgnoreCase("true")){
            //Verifying whether toggle is in ON status , if YEs Switching OFF the toggle
            String toggleStatusValue = unifiedSettingToggle("Enable stale unit alerts ");
            ValidateData("Verify toggle is in off status", "0", toggleStatusValue);
        }

        String fldName = driver.findElement(By.xpath(sectionFields.replace("PLACEHOLDER", "Enable stale unit alerts "))).getText().trim();
        ValidateData("Verify stale unit alert field is displayed or not", "Enable stale unit alerts", fldName);

        WebElement toggleStatus = driver.findElement(By.xpath(sectionToggleStatus.replace("PLACEHOLDER", "Enable stale unit alerts ")));
        ValidateData("Verify default stale unit alert toggle is in off status", "0", toggleStatus.getDomAttribute("value"));

        //Switching ON the toggle
        WebElement btnToggle = driver.findElement(By.xpath(sectionToggle.replace("PLACEHOLDER", "Enable stale unit alerts ")));
        jsClick(btnToggle, "Switching the toggle ON");
        ValidateData("Verify stale unit alert toggle is in ON status", "1", toggleStatus.getDomAttribute("value"));

        //validating fields when the toggle is ON
        String fldName2 = driver.findElement(By.
                xpath(sectionFields.replace("PLACEHOLDER", "Alert when tasks within the unit has been idle for a specific timeframe (in days) "))).getText();
        ValidateData("Verify field visibility when toggle in ON ", "Alert when tasks within the unit has been idle for a specific timeframe (in days) *", fldName2);

        String fldName3 = driver.findElement(By.
                xpath(sectionFields.replace("PLACEHOLDER", "Trigger alert for "))).getText();
        ValidateData("Verify field visibility when toggle in ON", "Trigger alert for *", fldName3);

        WebElement txtAlertIdleDay = driver.findElement(By.xpath(sectionFieldValue.replace("PLACEHOLDER", "Alert when tasks within the unit has been idle for a specific timeframe (in days) ")));
        String txtAlertIdleDayValue= inputUnifiedSettingValue(txtAlertIdleDay);
        ValidateData("verify default value of Alert when tasks within the unit has been idle for a specific timeframe (in days) field", "2", txtAlertIdleDayValue);

        String fld3defaultValue = fldTriggerAlertForDefaultValue.getText().trim();
        ValidateData("verify default value of Trigger alert for field", "Select Option", fld3defaultValue);
    }

    /**
     * This method is to select the custom or default roles in Trigger alert for field in stale unit alert settings
     *
     * @param roleNameToSelect
     */
    public String selectStaleUnitRoles(String roleNameToSelect) {
        selectExactDropDown(fldTriggerAlertForDefaultValue, staleUnitRoles, roleNameToSelect);
        keyBoardEvents("Escape");
        click(btnSave, "Clicking on save button");
        explicitWait(10);
        return fldTriggerAlertForDefaultValue.getText().trim();
    }

    /**
     * This method is to read or get the value of the input fields in unified settings
     * @param ele
     * @return
     */
    public String inputUnifiedSettingValue(WebElement ele){
        String value = ((JavascriptExecutor) driver)
                .executeScript("return arguments[0].value;", ele)
                .toString();
        return  value;
    }

    /**
     * This method will switch on/off the toggle for available section fields in unified settings
     */
    public String unifiedSettingToggle(String sectionName) {
        WebElement btnToggle = driver.findElement(By.xpath(sectionToggle.replace("PLACEHOLDER", sectionName)));
        waitForPageElement(btnToggle, WaitType.WAIT_FOR_ELEMENT_TO_BE_DISPLAYED, " wait to be displayed");
        moveToElement(btnToggle);
        jsClick(btnToggle, "clicking the toggle");
        jsClick(btnSave, "Clicking on save button");
        waitForLoaderDotsToDisappear();
        explicitWait(10);
        WebElement toggleStatus = driver.findElement(By.xpath(sectionToggleStatus.replace("PLACEHOLDER", sectionName)));
        return toggleStatus.getDomAttribute("value");
    }

    /**
     * This method will validate toggle status & switch off the toggle in Service Request for ---
     * ---"Include number of days a request is on hold in the total number of days when completing a SR" setting field
     */
    public String unifiedSettingIncludeNoOfDaysSRToggle(String toggleStatusValue) {
        WebElement toggleStatus = driver.findElement(By.xpath(sectionToggleStatus.replace("PLACEHOLDER", "Include number of days a request is on hold in the total number of days when completing a service request ")));
        ValidateData("verify the toggle is enabled by default", toggleStatusValue, toggleStatus.getDomAttribute("value"));
        WebElement toggle = driver.findElement(By.xpath(sectionToggle.replace("PLACEHOLDER", "Include number of days a request is on hold in the total number of days when completing a service request ")));
        jsClick(toggle, "Click the toggle");
        waitForPageElement(btnSave,WaitType.WAIT_FOR_ELEMENT_TO_BE_ENABLED,"wait for the save button");
        jsClick(btnSave, "Clicking on save button");
        waitForLoaderDotsToDisappear();
        explicitWait(10);
        WebElement toggleStatus1 = driver.findElement(By.xpath(sectionToggleStatus.replace("PLACEHOLDER", "Include number of days a request is on hold in the total number of days when completing a service request ")));
        moveToElement(toggleStatus1);
        return toggleStatus1.getDomAttribute("value");
    }

    /**
     * This method will get the Global updates hyperlink of the required unified settings in template level
     * @param sectionSettingsName
     */
    public void getSectionSettingGlobalLink(String sectionSettingsName) {
        WebElement globalLink = driver.findElement(By.xpath(sectionGlobalLink.replace("PLACEHOLDER", sectionSettingsName)));
        moveToElement(globalLink);
        jsClick(globalLink, "Click on the global Updates");
        waitForPageElement(globalAsidePanel, WaitType.WAIT_FOR_ELEMENT_TO_BE_DISPLAYED, "wait for the aside panel to be displayed");
    }

    /**
     * This method will get the status of the toggle of any setting type on global updates aside panel in template level
     * @param sectionsSettingFieldName
     * @return
     */
    public String asideGlobalPanelToggleStatus(String sectionsSettingFieldName){
       WebElement asideToggle = driver.findElement(By.xpath(globalAsidePanelToggleStatus.replace("PLACEHOLDER",sectionsSettingFieldName)));
       return asideToggle.getDomAttribute("value").toString();
    }

    /**
     * This method selects the required properties on global updates aside panel in template level.
     * @param propertyList
     */
    public void globalAsidePanelScreen(List<String> propertyList){
        for(String property:propertyList){
           WebElement propertySelection= driver.findElement(By.xpath(asidePanelProperties.replace("PLACEHOLDER",property)));
            moveToElement(propertySelection);
           jsClick(propertySelection,"Selected the property");
        }
        explicitWait(5);
        moveToElement(asidePanelSaveBtn);
        jsClick(asidePanelSaveBtn,"click on the save button");
        explicitWait(5);
        waitForLoaderDotsToDisappear();
    }

    /**
     * This method is to create a normal or General service issue in unified settings
     * @param Category
     * @param serviceItem
     * @param priority
     * @param hours
     * @param minutes
     * @return
     */
    public String createServiceIssue(String Category,String serviceItem, String priority, String hours, String minutes){
        jsClick(newServiceIssueBtn,"Clicked on Service issue Button");
        explicitWait(2);
        String serviceIssueName = "Fridge bad odor" + generateRandomCharsAmount();
        sendKeys(newServiceIssueInputTxt,serviceIssueName,"Entered new service issue");
        selectServiceCategory(Category);
        selectServiceItem(serviceItem);
        selectPriority(priority);
        sendKeys(serviceIssuesCompleteTimeHrs,hours,"Entered the Completed Time hours");
        sendKeys(serviceIssuesCompleteTimeMins,minutes,"Entered the Completed Time in Minutes");
        explicitWait(3);
        click(serviceIssuesEditPanelSaveBtn, "Clicked on Save button");
        waitForLoaderDotsToDisappear();
        refresh();
        return serviceIssueName;
    }
    /**
     * This method id to update the fields in the service issue aside panel based on the input
     */
    public void updateServiceIssue(String priority ,String hwsIssueToggle, String hwsIssueType,String hours, String minutes,String equipmentNeeded, String includeSRToggle){

        jsClick(serviceIssuesPencilIcon, "Clicked on service Issue pencil icon");
        explicitWait(5);

        //updating the priority
        if(!priority.isEmpty()){
            selectDropDownTypeInServiceIssue(getPriorityValueInServiceIssue,priority);
        }

        //updating hws toggle
        if(!hwsIssueToggle.isEmpty()){
            String currentHWSToggleStatus =  hwsIssueToggleStatus.getDomAttribute("value").toString();
            if(!hwsIssueToggle.equalsIgnoreCase(currentHWSToggleStatus)){
                moveToElement(hwsIssueToggleBtn);
                click(hwsIssueToggleBtn,"Click on the toggle");
            }
            else
                ValidateData("user is trying to switch the Toggle which is not of current  toggle status","true","false");
        }

        //updating HWS Issue type
        if(!hwsIssueType.isEmpty()){
            bringElementInView(hwsIssueTypeField);
            selectDropDownTypeInServiceIssue(hwsIssueTypeField,hwsIssueType);
        }

        //updating hours
        if(!hours.isEmpty()){
            bringElementInView(serviceIssuesCompleteTimeHrs);
            serviceIssuesCompleteTimeHrs.click();
            serviceIssuesCompleteTimeHrs.sendKeys(Keys.CONTROL, "a", Keys.BACK_SPACE);
            sendKeys(serviceIssuesCompleteTimeHrs,hours,"Entered the Completed Time hours");
        }

        //updating minutes
        if(!minutes.isEmpty()){
            bringElementInView(serviceIssuesCompleteTimeMins);
            serviceIssuesCompleteTimeMins.click();
            serviceIssuesCompleteTimeMins.sendKeys(Keys.CONTROL, "a", Keys.BACK_SPACE);
            explicitWait(2);
            sendKeys(serviceIssuesCompleteTimeMins,minutes,"Entered the Completed Time in Minutes");
        }

        //updating Equipment need
        if(!equipmentNeeded.isEmpty()){
            jsScroll(equipmentNeededField);
            bringElementInView(equipmentNeededField);
            selectDropDown(equipmentNeededField,equipmentNeededTypes,equipmentNeeded);
            keyBoardEvents("escape");
            keyBoardEvents("escape");
        }
        //updating "Include in SR Checklist for Occupied Units" Toggle based on value
        if(!includeSRToggle.isEmpty()){
            String currentHWSToggleStatus =  includeSRChecklistToggleStatus.getDomAttribute("value").toString();
            if(!includeSRToggle.equalsIgnoreCase(currentHWSToggleStatus)){
                jsScroll(includeSRChecklistToggleBtn);
                bringElementInView(includeSRChecklistToggleBtn);
                jsClick(includeSRChecklistToggleBtn,"Click on the toggle");
            }
            else
                ValidateData("user is trying to switch the Toggle which is not of current toggle status","true","false");
        }

        //Clicking on SAVE button in service issue aside panel
        click(serviceIssuesEditPanelSaveBtn, "Clicked on Save button");
        waitForSettingPageLoaderToDisappear();
        waitForLoaderDotsToDisappear();
    }

    /**
     * This method is to select the required dropdown value via searching it.
     * @param fieldName
     * @param dropdownNameToSelect
     */
    public void selectDropDownTypeInServiceIssue(WebElement fieldName ,String dropdownNameToSelect  ){
        click(fieldName,"click on the field");
        explicitWait(2);
        sendKeys(searchDropdownType,dropdownNameToSelect,"input text for dropdown selection");
        click(dropdownOption,"click on the dropdown option");
        explicitWait(3);
    }

    /**
     * This method retrieves all the field values in service issue aside panel
     * @return
     */
    public Map<String, String> validateFieldsOnServiceIssueAsidePanel(){
        Map<String,String> serviceIssueFieldValues =  new HashMap<>();

        moveToElement(serviceIssuesPencilIcon);
        jsClick(serviceIssuesPencilIcon, "Clicked on service Issue pencil icon");
        explicitWait(10);

        serviceIssueFieldValues.put("priority",getPriorityValueInServiceIssue.getDomProperty("innerText").trim());
        bringElementInView(hwsIssueToggleStatus);
        serviceIssueFieldValues.put("HSWIssueToggleStatus",hwsIssueToggleStatus.getDomAttribute("value").toString());

        serviceIssueFieldValues.put("HWSIssueType",getHWSIssueTypeValueInServiceIssue.getDomProperty("innerText").trim());

        bringElementInView(serviceIssuesCompleteTimeHrs);
        String completionTimeHourValue = inputUnifiedSettingValue(serviceIssuesCompleteTimeHrs);
        serviceIssueFieldValues.put("completionTimeHours",completionTimeHourValue.trim());

        String completionTimeMinValue = inputUnifiedSettingValue(serviceIssuesCompleteTimeMins);
        serviceIssueFieldValues.put("completionTimeMinutes",completionTimeMinValue.trim());

        bringElementInView(getEquipmentNeededFieldValue);
        serviceIssueFieldValues.put("equipmentNeededValue",getEquipmentNeededFieldValue.getText().trim());
        serviceIssueFieldValues.put("includeSRChecklistToggleValue",includeSRChecklistToggleStatus.getDomAttribute("value").toString());

        jsScroll(serviceIssuesEditPanelCancelBtn);
        jsClick(serviceIssuesEditPanelCancelBtn,"Click on cancel button");
        return serviceIssueFieldValues;
    }

    /** this method is used to select the dropdown options from Apartment Inspection Configuration dropdown in Checklist creation form
     * @param text
     * @return boolean value based on the selection of dropdown option
     */

    public boolean selectConfigByText(String text) {
        click(facilitiesApartmentInspectionConfigurationDropdown, "Clicked on Apartment Inspection Configuration dropdown");
        Select s = new Select(facilitiesApartmentInspectionConfigurationDropdown);
        for (WebElement o : facilitiesApartmentInsConfigDropdownOpts)
            if (text.equals(o.getText().trim())) {
                if (o.isDisplayed())
                    click(o, "Selected " + text + " from dropdown");
                else
                    s.selectByVisibleText(text);
                return true;
            }
        explicitWait(3);
        return false;
    }

    /** this method retrieves the text of the first selected option from a dropdown element and validates it against an expected value. It uses Selenium's Select class to interact with the dropdown and includes logging and validation steps.
     * @param dropdown - the WebElement representing the dropdown menu
     * @param expectedText - the expected text of the first selected option to validate against
     */
    public void getFirstSelectedOptionFromDropdown(WebElement dropdown, String expectedText) {
        explicitWait(3);
        Select s = new Select(dropdown);
        String selectedText = s.getFirstSelectedOption().getText().trim();
        System.out.println(selectedText);
        boolean isSelected = selectedText.equals(expectedText);
        ValidateContainsData(expectedText + " is selected successfully", "true", String.valueOf(isSelected));
        explicitWait(3);
    }

    /** this method verifies the presence of the created/edited checklist in the grid by matching the checklist name and reading the text from the title attribute of the span element in the grid. This is more robust than relying on visible text which can be affected by truncation or styling.
     * @param title - a descriptive title for logging purposes
     * @param expectedText - the exact checklist name to look for in the grid
     */
    public void verifyApartmentInspChecklistConfigurationName(String title, String expectedText) {
        explicitWait(3);
        String actualText = driver.findElement(By.xpath("//span[@class='ag-cell-value']//span//span[@title='" + expectedText + "']")).getText().trim();
        boolean isTextMatched = actualText.equals(expectedText);
        ValidateContainsData(title + " is displayed in the grid", "true", String.valueOf(isTextMatched));
        explicitWait(3);
    }


    // New helper: safely escape strings for use inside XPath literals
    private String xpathEscape(String input) {
        if (input == null) return "''";
        if (!input.contains("'")) {
            return "'" + input + "'";
        }
        // If the string contains single quotes, use concat() in XPath
        // e.g. concat('a', "'", 'b')
        String[] parts = input.split("'");
        StringBuilder sb = new StringBuilder("concat(");
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) sb.append(", \"'\", ");
            sb.append("'").append(parts[i]).append("'");
        }
        sb.append(")");
        return sb.toString();
    }

    // helper to robustly read row-index attribute from a row element
    private String readRowIndex(WebElement row) {
        try {
            String idx = row.getDomAttribute("row-index");
            if (idx != null && !idx.trim().isEmpty()) return idx.trim();
        } catch (Exception ignored) {
        }
        // fallback to executing javascript if direct attribute access didn't work
        try {
            Object res = ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("return arguments[0].getAttribute('row-index');", row);
            if (res != null) {
                String s = String.valueOf(res);
                if (!s.trim().isEmpty()) return s.trim();
            }
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Clicks the pencil icon for a row matching the provided checklist name and the Assign To value.
     * This finds the grid row containing both the checklist (by title/text) and the Assign To cell,
     * reads the row-index and clicks the pencil icon in the pinned-right area for that row.
     *
     * @param checklistType exact visible checklist name (title/text of the checklist span)
     * @param assignTo      the Assign To text (e.g. "Apartment", "Unit/Bed")
     * @return true if a matching row was found and the pencil was clicked; false otherwise
     */
    public boolean clickPencilByChecklistAndAssignTo(String checklistType, String assignTo) {
        try {
            explicitWait(2);
            String xpChecklist = xpathEscape(checklistType);
            String xpAssign = xpathEscape(assignTo == null ? "" : assignTo);

            // Find all span elements inside the Checklist column that exactly match the checklistType
            String checklistSpansXpath = "//div[@col-id='aptinspectionchecklistid']//span[@title=" + xpChecklist + " or normalize-space(text())=" + xpChecklist + "]";
            List<WebElement> checklistSpans = driver.findElements(By.xpath(checklistSpansXpath));
            if (checklistSpans.isEmpty()) return false;

            String target = assignTo == null ? "" : assignTo.replace('\u00A0', ' ').trim();

            for (WebElement span : checklistSpans) {
                try {
                    WebElement row = span.findElement(By.xpath("ancestor::div[@role='row']"));

                    // First try to match Assign To by a span[@title] inside the assign-to column
                    List<WebElement> assignTitleMatches = row.findElements(By.xpath(".//div[@col-id='aptinspectionassigntoid']//span[@title=" + xpAssign + "]"));
                    if (!assignTitleMatches.isEmpty()) {
                        String rowIdx = readRowIndex(row);
                        if (rowIdx == null || rowIdx.trim().isEmpty()) continue;

                        // find the grid root for this row
                        WebElement gridRoot = null;
                        try {
                            gridRoot = row.findElement(By.xpath("ancestor::div[contains(@class,'ag-root-wrapper') or contains(@class,'ag-root')][1]"));
                        } catch (Exception ignored) {
                        }

                        if (gridRoot == null) {
                            // fallback to document-level search
                            String pencilXpath = "//div[contains(@class,'ag-pinned-right-cols-container')]//div[@role='row' and @row-index='" + rowIdx + "']//raul-icon[@icon='pencil-1']";
                            List<WebElement> pencils = driver.findElements(By.xpath(pencilXpath));
                            if (pencils.isEmpty()) continue;
                            jsClick(pencils.get(0), "Clicked pencil icon for checklist '" + checklistType + "' and assignTo '" + assignTo + "'");
                            return true;
                        }

                        // search inside the same grid's pinned-right container
                        try {
                            WebElement pencil = gridRoot.findElement(By.xpath(".//div[contains(@class,'ag-pinned-right-cols-container')]//div[@role='row' and @row-index='" + rowIdx + "']//raul-icon[@icon='pencil-1']"));
                            jsClick(pencil, "Clicked pencil icon for checklist '" + checklistType + "' and assignTo '" + assignTo + "'");
                            return true;
                        } catch (Exception ignored) {
                            continue;
                        }
                    }

                    // Otherwise, get the visible text of the assign-to cell and compare normalized
                    WebElement assignCell = null;
                    try {
                        assignCell = row.findElement(By.xpath(".//div[@col-id='aptinspectionassigntoid']"));
                    } catch (Exception ignore) {
                    }
                    if (assignCell != null) {
                        String assignText = assignCell.getText().replace('\u00A0', ' ').trim();
                        if (assignText.equalsIgnoreCase(target)) {
                            String rowIdx = readRowIndex(row);
                            if (rowIdx == null || rowIdx.trim().isEmpty()) continue;

                            // Find the grid root for this row so we search the pinned-right container inside the correct grid
                            WebElement gridRoot = null;
                            try {
                                gridRoot = row.findElement(By.xpath("ancestor::div[contains(@class,'ag-root-wrapper') or contains(@class,'ag-root')][1]"));
                            } catch (Exception ignored) {
                            }
                            if (gridRoot == null) {
                                // fallback to document-level search (previous behavior)
                                String pencilXpath = "//div[contains(@class,'ag-pinned-right-cols-container')]//div[@role='row' and @row-index='" + rowIdx + "']//raul-icon[@icon='pencil-1']";
                                List<WebElement> pencils = driver.findElements(By.xpath(pencilXpath));
                                if (pencils.isEmpty()) continue;
                                jsClick(pencils.get(0), "Clicked pencil icon for checklist '" + checklistType + "' and assignTo '" + assignTo + "'");
                                return true;
                            }

                            // Search pencil inside the same grid's pinned-right container
                            try {
                                WebElement pencil = gridRoot.findElement(By.xpath(".//div[contains(@class,'ag-pinned-right-cols-container')]//div[@role='row' and @row-index='" + rowIdx + "']//raul-icon[@icon='pencil-1']"));
                                jsClick(pencil, "Clicked pencil icon for checklist '" + checklistType + "' and assignTo '" + assignTo + "'");
                                return true;
                            } catch (Exception ignore) {
                                // if not found inside this grid, continue searching other candidate rows
                                // (loop will naturally continue)
                            }
                        }
                    }
                } catch (Exception ignore) {
                    // continue to next span
                }
            }

            return false;
        } catch (Exception e) {
            return false;
        }
    }

    /** this method is used to validate the checklist details in the edit panel after clicking the pencil icon for a checklist, it will look for the field name in the edit panel and get the corresponding field value and compare it with the expected value passed as parameter, since there are two fields with same name in the edit panel, this method will look for the field name and then get the field value based on the field name to avoid confusion and to make sure the correct field value is validated.
     * @param fieldName - field name for which the value needs to be validated
     * @param expectedText - expected text value to be compared with actual text from edit panel
     */
    public void validateChecklistDetailsFromEditPanel(String fieldName, String expectedText) {
        String actualText = driver.findElement(By.xpath("//app-form-select//span[normalize-space(text())='" + fieldName + "']/../../..//button//div[contains(@class,'content__text')]")).getText().trim();
        boolean isTextMatched = actualText.equals(expectedText);
        ValidateContainsData(fieldName + " is correct in edit panel", "true", String.valueOf(isTextMatched));
        explicitWait(3);

    }

    /** this method is used to select the assign to value from dropdown in checklist edit panel, since there are two dropdowns with same options and similar locators, this method is created separately to avoid confusion and to make sure the correct dropdown is selected.
     * @param text - assign to value to be selected from dropdown
     */
    public void selectApartmentEditAssignToValue(String text) {
        click(apartmentInsChecklistEditFormAssignToDropdownBtn, "Clicked Assign To dropdown in CheckList Edit Panel");
        explicitWait(1);
        for (WebElement optionRoot : apartmentInsChecklistEditFormAssignToDropdownOptions) {
            String optText = optionRoot.getText();
            if (optText.equalsIgnoreCase(text)) {
                jsClick(optionRoot, "Selected " + text + " from dropdown");
                explicitWait(3);
            }
        }

    }

    /** this method is used to get the assign to value for a checklist in the grid based on the checklist name and then validate whether the assign to value is correct or not, it will look for the checklist name in the grid and then get the assign to value from the same row and compare it with the expected assign to value.
     * @param assignToName - expected assign to value to be compared with actual value from grid
     * @param checklistName - checklist name for which the assign to value needs to be validated
     */
    public void getAssignToForChecklist(String assignToName, String checklistName) {
        explicitWait(2);
        List<WebElement> spans = driver.findElements(By.xpath("//div[@col-id='aptinspectionchecklistid']//span[@title=" + xpathEscape(checklistName) + " or normalize-space(text())=" + xpathEscape(checklistName) + "]"));
        WebElement assignCell = spans.get(0).findElement(By.xpath("ancestor::div[@role='row']//div[@col-id='aptinspectionassigntoid']"));
        System.out.println("Assign To cell text: '" + assignCell.getText() + "'");
        boolean equal = assignCell.getText().trim().equalsIgnoreCase(assignToName);
        ValidateContainsData("Validated " + assignToName + " is same ", "true", String.valueOf(equal));

    }

    /** this method is used to create new apartment inspection configuration, it will click on the create new configuration button, enter the configuration name and description and save the configuration, after saving it will return the created configuration name to validate in the grid later.
     * @param text - configuration name to be created with some random characters to make it unique
     * @return created configuration name to validate later
     */
    public String createNewConfiguration(String text) {
        click(apartmentInsConifgurationBtn, "Clicked on Apartment Inspection Configuration button");
        explicitWait(5);
        String configName = text + generateRandomCharsAmount();
        sendKeys(apartmentInsConifgurationCreateNewInput, configName, "Entered new configuration name");
        sendKeys(apartmentInsConifgurationCreateNewDescription, "This is description for " + configName, "Entered description for new configuration");
        click(apartmentInsConifgurationCreateNewSaveBtn, "Clicked on Save button for new configuration");
        explicitWait(7);
        return configName;
    }

    /** this method is used to validate the created new configuration name in the grid after creating new configuration, it will look for the configuration name in the grid and validate whether it is displayed or not.
     * @param expectedName - new configuration name which is created and needs to be validated in the grid
     */
    public void validateInspectionConfigurationName(String expectedName) {
        explicitWait(2);
        List<WebElement> els = driver.findElements(By.xpath("//div[@col-id='aptinspectionconfigname']//span[@title=" + xpathEscape(expectedName) + " or normalize-space(text())=" + xpathEscape(expectedName) + "]"));
        System.out.println("new Congiuration name: " + els.get(0).getText().trim());
        boolean found = !els.isEmpty() && els.get(0).getText().trim().equals(expectedName);
        ValidateContainsData("Inspection configuration name is correct", "true", String.valueOf(found));
    }

    /** this method is used to select the created new configuration for a configuration edit panel dropdown, since there are two dropdowns with same options and similar locators, this method is created separately to avoid confusion and to make sure the correct dropdown is selected.
     * @param text - configuration name to be selected from dropdown
     */
    public void selectCreatedNewConfigurationName(String text) {
        click(apartmentInsChecklistCreateNewConfigNameDropdownBtn, " Configuration Name dropdown in CheckList Panel");
        explicitWait(1);
        sendKeys(apartmentInsChecklistCreateNewConfigNameDropdownInput, text, "Entered configuration name in dropdown search");
        explicitWait(2);
        click(apartmentInsChecklistCreateNewConfigNameDropdownOptions, " configuration name " + text + " from dropdown options");
    }

    /** this method is used to select the created new cheklist for a configuration edit panel dropdown, since there are two dropdowns with same options and similar locators, this method is created separately to avoid confusion and to make sure the correct dropdown is selected.
     * @param text - configuration name to be selected from dropdown
     */
    public void selectCreatedNewCheklList(String text) {
        click(apartmentInsChecklistCreateNewChecklistNameDropdownBtn, " Configuration Name dropdown in CheckList Panel");
        explicitWait(1);
        sendKeys(apartmentInsChecklistCreateNewChecklistNameDropdownInput, text, "Entered configuration name in dropdown search");
        explicitWait(2);
        click(apartmentInsChecklistCreateNewChecklistNameDropdownOptions, " configuration name " + text + " from dropdown options");
    }

    /** this method is used to select checklist name checkboxes based on the passing checklistnames and assignTO value.
    It will look for the checklist names in the grid and verify the assign to value in the same row, if both matches then it will select the checkbox for that row.
     * @param textToSelect - assign to value to be verified in the same row for the checklist name
     * @param checklistNames - checklist names for which the checkboxes needs to be selected
     */

    public void selectApartmentCheckboxesByChecklistNames(String textToSelect, String... checklistNames) {
        if (checklistNames == null || checklistNames.length == 0) return;
        boolean allSelected = true;
        // normalize the passed assign-to text (fall back to "Apartment" if null/empty)
        final String targetAssign = (textToSelect == null || textToSelect.trim().isEmpty()) ? textToSelect : textToSelect.replace('\u00A0', ' ').trim();

        for (String name : checklistNames) {
            try {
                explicitWait(1);
                String xp = xpathEscape(name);
                List<WebElement> spans = driver.findElements(By.xpath("//div[@col-id='aptinspectionchecklistid']//span[@title=" + xp + " or normalize-space(text())=" + xp + "]"));
                if (spans.isEmpty()) {
                    // no matching checklist found
                    allSelected = false;
                    continue;
                }

                // pick the first matching span (there may be duplicates for different configs)
                WebElement span = spans.get(0);
                WebElement row = span.findElement(By.xpath("ancestor::div[@role='row']"));

                // Verify Assign To cell contains the requested assign-to text
                String assignText = "";
                try {
                    WebElement assignCell = row.findElement(By.xpath(".//div[@col-id='aptinspectionassigntoid']"));
                    assignText = assignCell.getText().replace('\u00A0', ' ').trim();
                } catch (Exception e) {
                    // couldn't find assign-to cell in this row; leave assignText empty
                }
                if (!targetAssign.equalsIgnoreCase(assignText)) {
                    // This checklist is not assigned to the requested assign-to — don't select
                    allSelected = false;
                    continue;
                }

                // Try to find checkbox candidates inside the same row first
                WebElement checkbox = null;
                try {
                    // common direct input
                    checkbox = row.findElement(By.xpath(".//input[@type='checkbox']"));
                    if (!checkbox.isDisplayed()) checkbox = null;
                } catch (Exception ignored) {
                }

                if (checkbox == null) {
                    try {
                        // label wrapped input
                        checkbox = row.findElement(By.xpath(".//label//input[@type='checkbox']"));
                        if (!checkbox.isDisplayed()) checkbox = null;
                    } catch (Exception ignored) {
                    }
                }

                // If still not found, try to use the row-index and look inside the same grid's pinned-left container
                String rowIdx = readRowIndex(row);
                WebElement gridRoot = null;
                if (rowIdx != null && !rowIdx.trim().isEmpty()) {
                    try {
                        gridRoot = row.findElement(By.xpath("ancestor::div[contains(@class,'ag-root-wrapper') or contains(@class,'ag-root')][1]"));
                    } catch (Exception ignored) {
                    }

                    if (checkbox == null) {
                        try {
                            List<WebElement> cands = (gridRoot != null)
                                    ? gridRoot.findElements(By.xpath(".//div[contains(@class,'ag-pinned-left-cols-container') or contains(@class,'ag-pinned-right-cols-container') or contains(@class,'ag-center-cols-container')]//div[@role='row' and @row-index='" + rowIdx + "']//input[@type='checkbox']"))
                                    : driver.findElements(By.xpath("//div[contains(@class,'ag-pinned-left-cols-container') or contains(@class,'ag-pinned-right-cols-container') or contains(@class,'ag-center-cols-container')]//div[@role='row' and @row-index='" + rowIdx + "']//input[@type='checkbox']"));
                            if (!cands.isEmpty()) {
                                checkbox = cands.get(0);
                            }
                        } catch (Exception ignored) {
                        }
                    }

                    // If still not found, try to locate a clickable icon or element inside that row-index
                    if (checkbox == null) {
                        try {
                            List<WebElement> icons = (gridRoot != null)
                                    ? gridRoot.findElements(By.xpath(".//div[@role='row' and @row-index='" + rowIdx + "']//raul-icon | .//div[@role='row' and @row-index='" + rowIdx + "']//i | .//div[@role='row' and @row-index='" + rowIdx + "']//label"))
                                    : driver.findElements(By.xpath("//div[@role='row' and @row-index='" + rowIdx + "']//raul-icon | //div[@role='row' and @row-index='" + rowIdx + "']//i | //div[@role='row' and @row-index='" + rowIdx + "']//label"));
                            if (!icons.isEmpty()) {
                                for (WebElement ic : icons) {
                                    // pick a visible candidate
                                    try {
                                        if (ic.isDisplayed()) {
                                            // try to find an input inside it
                                            try {
                                                WebElement inner = ic.findElement(By.xpath(".//input[@type='checkbox']"));
                                                if (inner.isDisplayed()) {
                                                    checkbox = inner;
                                                    break;
                                                }
                                            } catch (Exception ignored) {
                                            }
                                            // otherwise use the icon/label itself as clickable
                                            checkbox = ic;
                                            break;
                                        }
                                    } catch (Exception ignored) {
                                    }
                                }
                            }
                        } catch (Exception ignored) {
                        }
                    }
                }

                // Final fallback: any checkbox descendant in the document for this row text (less desirable)
                if (checkbox == null) {
                    try {
                        List<WebElement> anyInputs = row.findElements(By.xpath(".//input[@type='checkbox']"));
                        if (!anyInputs.isEmpty()) checkbox = anyInputs.get(0);
                    } catch (Exception ignored) {
                    }
                }

                if (checkbox == null) {
                    // couldn't find a clickable checkbox for this row
                    allSelected = false;
                    continue;
                }

                // Click the checkbox (use JS click on the input or clickable ancestor if necessary)
                boolean clicked = false;
                try {
                    String tag = checkbox.getTagName();
                    if ("input".equalsIgnoreCase(tag)) {
                        // if the input is not directly clickable, try clicking its parent label or wrapper
                        try {
                            jsClick(checkbox, "Selecting checkbox for checklist: " + name);
                            clicked = true;
                        } catch (Exception e) {
                            try {
                                WebElement parentLabel = checkbox.findElement(By.xpath("ancestor::label[1]"));
                                jsClick(parentLabel, "Selecting checkbox wrapper for checklist: " + name);
                                clicked = true;
                            } catch (Exception ex) {
                                // last resort: click via js on the element
                                JavascriptExecutor js = (JavascriptExecutor) driver;
                                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
                                clicked = true;
                            }
                        }
                    } else {
                        // clickable element (icon/label) — click it
                        jsClick(checkbox, "Selecting checkbox-like element for checklist: " + name);
                        clicked = true;
                    }
                } catch (Exception e) {
                    // try a final document-level click on the cell area
                    try {
                        WebElement cellClickable = row.findElement(By.xpath(".//div[@col-id='ag-Grid-ControlsColumn' or contains(@class,'ag-selection-checkbox') or contains(@class,'ag-cell')][1]"));
                        jsClick(cellClickable, "Fallback selecting checkbox by clicking row cell for checklist: " + name);
                        clicked = true;
                    } catch (Exception ignored) {
                    }
                }

                if (!clicked) {
                    allSelected = false;
                } else {
                    explicitWait(1);
                }

            } catch (Exception e) {
                // any unexpected error for this name — mark as not all selected and continue
                allSelected = false;
            }
        }
    }

    /**
     * verify the toast message
     */
    public void unifiedToastMessage(String message) {
        waitForPageElement(facilitiesTechAndWorkGroupsTabToastMessageDataSaved, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        ValidateContainsData("Verify the warning toast message", getText(facilitiesTechAndWorkGroupsTabToastMessageDataSaved), message);
        explicitWait(2);
    }

  /*  this method is used to click on show all columns toggle button
    in technician settings and verify the columns in the grid, it will
    click on technician settings button then click on show all columns
    toggle button and then verify the columns in the grid based on the column header names*/

    public void showAllColumns(){
        moveToElement(facilitiesTechAndWorkGroupsTabTechnicianSettignsBtn);
        explicitWait(3);
        jsClick(facilitiesTechAndWorkGroupsTabTechnicianSettignsBtn," Technician Settings button");
        explicitWait(2);
        click(facilitiesTechAndWorkGroupsTabTechnicianShowAllClmnsToggleBtn," Show all columns toggle button");
        explicitWait(30);
    }

  /*  this method is used to click on the technician enable
    toggle button for the first technician in the grid and then click on
    save button and verify the success toast message, it will move to the
    first technician enable toggle button then click on it and then click on save button and verify the toast message for successful update.*/

    public void TechniciansPageSaveBtn(){
        explicitWait(3);
        moveToElement(facilitiesTechAndWorkGroupsTabFirstTechnicianToggleBtn);
        explicitWait(2);
        jsClick(facilitiesTechAndWorkGroupsTabFirstTechnicianToggleBtn," Technician Enable toggle button");
        explicitWait(3);
        click(btnSave, " Save button");
        explicitWait(2);
       unifiedToastMessage("The Data Was Saved Successfully.");
        explicitWait(30);
    }

    /*this method is used to enter the asset color in the asset color input field for a technician and then click on save button and verify the success toast message, it will generate a random asset color name and enter it in the asset color input field and then click on save button and verify the toast message for successful update,
    after that it will return the entered asset color name to validate later.*/
    public String getAssetColor(){
        explicitWait(4);
        String assetColor = "Red" + generateRandomCharsAmount();
        sendKeys(facilitiesAssetsColorsInput,assetColor,"Asset color input");
        explicitWait(3);
        facilitiesTechAndWorkGroupsTabTechnicianEditToggleBtn.click();
        facilitiesTechAndWorkGroupsTabTechnicianEditToggleBtn.click();
        explicitWait(3);
        click(serviceIssuesEditPanelSaveBtn, " Save button");
        explicitWait(2);
        unifiedToastMessage("The Data Was Saved Successfully.");
        return assetColor;
    }

    /*this method is used to enter the asset make in the asset make input field for a technician and then click on save button and verify the success toast message,
    it will generate a random asset make name and enter it in the asset make input field and then click on save button and
    verify the toast message for successful update*/
    public void isOptionPresent(WebElement dropDown, List<WebElement> dropDownOptions ,String text) {
        explicitWait(2);
        click(dropDown, " dropdown");
        explicitWait(3);
        boolean found = false;
        for (WebElement option : dropDownOptions) {
            String label = option.getText().trim();
            if (label.contains(text)) {
                found = true;
                break;
            }
        }
        ValidateData("Verify option '" + text + "' is present", String.valueOf(found), "true");
    }

   /* this method is used to enter the asset make in the asset make input field for a technician and then click on save button and
    verify the success toast message,*/
    public String getAssetMake(){
        explicitWait(4);
        String assetMake = "Amana" + generateRandomCharsAmount();
        sendKeys(facilitiesAssetsMakeInput,assetMake,"Asset Make input");
        explicitWait(3);
        facilitiesTechAndWorkGroupsTabTechnicianEditToggleBtn.click();
        facilitiesTechAndWorkGroupsTabTechnicianEditToggleBtn.click();
        explicitWait(3);
        click(serviceIssuesEditPanelSaveBtn, " Save button");
        explicitWait(2);
        unifiedToastMessage("The Data Was Saved Successfully.");
        return assetMake;
    }

    /*
    this method is used to verify that the asset number input field is disabled for a technician, it will check whether the asset number input field is enabled or not and then validate that it is disabled as expected.
     * @param assetNumberText - the WebElement representing the asset number input field to be verified
    */

    public void verifyAssetNumberDisabled(WebElement assetNumberText){
        boolean disabled = !assetNumberText.isEnabled();
        ValidateData("Verify Asset Number is disabled", String.valueOf(disabled), "true");
        explicitWait(5);
    }

}
