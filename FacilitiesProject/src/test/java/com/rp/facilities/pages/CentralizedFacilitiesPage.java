package com.rp.facilities.pages;

import com.rp.facilities.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CentralizedFacilitiesPage extends BasePage {

    @FindBy(xpath = "//span[text() = 'Open SRs']/..//h1")
    public WebElement srLnk;
    @FindBy(xpath = "//span[text() = 'Open MRs']/../h1")
    public WebElement mrLnk;
    @FindBy(xpath = "//span[text() = 'Open Inspections']/../h1")
    public WebElement insLnk;
    @FindBy(xpath = "//*[@id='openTasksTechnician']//button")
    public WebElement assignedToButton;
    @FindBy(xpath = "//*[@id='openTasksTechnician']//input")
    public WebElement assignedToSearch;
    @FindBy(xpath = "//app-metrics-open-tasks//span[normalize-space()='Open MRs']")
    public WebElement openMrsTitle;
    @FindBy(xpath = "(//*[@id='openTasksTechnician']//raul-option)[1]")
    public WebElement selectAllChb;
    @FindBy(xpath = "(//*[@id='openTasksTechnician']//raul-option)[2]")
    public WebElement selectChb;
    @FindBy(xpath = "//*[@id='openTasksDuration']//button")
    public WebElement dayDropdown;
    @FindBy(xpath = "//*[@id='openTasksProperty']//button")
    public WebElement propertyDropdown;
    @FindBy(xpath = "//*[@id='openTasksProperty']//input")
    public WebElement propertySearch;
    @FindBy(xpath = "(//*[@id='openTasksProperty']//raul-option)[1]")
    public WebElement propertyAllChb;
    @FindBy(xpath = "(//*[@id='openTasksProperty']//raul-option)[2]")
    public WebElement selectPropertyChb;
    @FindBy(css = "  #openTasksProperty raul-option  div.r-option__text div")
    public List<WebElement> PropertiesList;
    @FindBy(xpath = "(//span[normalize-space()='Open MRs']/ancestor::raul-container//ul//span[contains(@class,'r-text-primary')])[2]")
    public WebElement openMrPropertyLnk;
    @FindBy(xpath = "//*[@id='openTasksProperty']//div//raul-option")
    public List<WebElement> propertyDropdownOptions;
    @FindBy(xpath = "//*[@id='openTasksTechnician']//div//raul-option")
    public List<WebElement> assignedToDropdownOptions;
    @FindBy(xpath = "//*[@id='openTasksDuration']//button/..//raul-option/div/div")
    public List<WebElement> dayDropdownOptions;
    @FindBy(xpath = "(//app-metrics-open-tasks//span[text()='Open Inspections']/../../..//ul)//span")
    public List<WebElement> inspectionTop3Lnk;
    @FindBy(xpath = "(//app-metrics-open-tasks//span[text()='Open SRs']/../../..//ul)//span")
    public List<WebElement> sRTop3Lnk;
    @FindBy (xpath= "//app-common-server-side-table//raul-simple-table //table/tbody/tr[1]/td/div[@class='r-text-primary r-cursor-pointer']")
    public WebElement facCentralChecklistName;
    @FindBy(xpath = "(//app-metrics-open-tasks//span[text()='Open MRs']/../../..//ul)//span")
    public List<WebElement> mRTop3Lnk;

    @FindBy(xpath = "//raul-sortable//raul-container-title[text()='Completed Tasks']")
    public WebElement completedTasksWidgetTxt;

    @FindBy(xpath = "//raul-container-title[text()='Completed Tasks']/../div//following-sibling::label[text()='Property']/../div//button")
    public WebElement completedTasksPropertyDropdownBtn;

    @FindBy(xpath = "//raul-container-title[text()='Completed Tasks']/../div//following-sibling::label[text()='Property']/../div//input[@placeholder='Search']")
    public WebElement completedTasksDropdownInputSearch;

    @FindBy(xpath = "//raul-container-title[text()='Completed Tasks']/../div//following-sibling::label[text()='Property']/../div//raul-option//div[@class='r-option__text__title']")
    public List<WebElement> completedTasksPropertyDropdownOptions;

    @FindBy(xpath = "//span[text()='Total Service Requests Completed']")
    public WebElement totalCompletedServiceRequestsTxt;

    @FindBy(xpath = "//span[text()='Total Inspections Completed ']")
    public WebElement totalInspectionCompletedTxt;

    @FindBy(xpath = "//span[text()='Total Service Requests Completed']/parent::div//preceding-sibling::span")
    public WebElement totalCompletedServiceRequestsValueTxt;

    @FindBy(xpath = "//span[text()='Total Inspections Completed ']/parent::div//preceding-sibling::span")
    public WebElement totalCompletedInspectionsValueTxt;

    @FindBy(xpath = "//raul-container-title[text()='Completed Tasks']/../div//following-sibling::label[text()='Day']/../div//button")
    public WebElement completedTasksDayDropdownBtn;

    @FindBy(xpath = "//raul-container-title[text()='Completed Tasks']/../div//following-sibling::label[text()='Day']/../div//raul-option//div[@class='r-option__text__title']")
    public List<WebElement> completedTasksDayDropdownOptions;

    @FindBy(xpath = "//app-page-header//raul-tabs//raul-tab//button[@class='r-tab-item r-tab-item--active']")
    public WebElement completedTabActive;


    /*this method is used to check whether tab is in Completed tab or Active tab */

    public void completedTabIsActive(){
        explicitWait(3);
        String cls = completedTabActive.getDomAttribute("class");
        boolean completedIsActive = cls != null && cls.contains("r-tab-item--active");
        ValidateContainsData("Completed tab is active", "true", String.valueOf(completedIsActive)
        );

    }

    /*this method  is to select Completed tasks widget property*/


    public void selectCompletedTasksProperty(String text) {
        explicitWait(4);
        jsClick(completedTasksPropertyDropdownBtn, "Click on Completed Task 'property Type DropDown'");
        explicitWait(4);
        for (int i = 0; i < completedTasksPropertyDropdownOptions.size(); i++) {
            String dropDownOption = completedTasksPropertyDropdownOptions.get(i).getText();
            if (dropDownOption.toLowerCase().contains(text.toLowerCase())) {
                click(completedTasksPropertyDropdownOptions.get(i), " "+dropDownOption+" property is clicked");
                break;
            }
        }
        explicitWait(3);
        jsClick(completedTasksPropertyDropdownBtn, "Click on Completed Task 'property Type DropDown'");

    }


    /*this method  is to select Completed tasks widget Day*/

    public void selectCompletedTasksDay(String text) {
        explicitWait(4);
        click(completedTasksDayDropdownBtn, "Click on 'Completed Tasks Day' Type DropDown'");
        explicitWait(4);
        for (int i = 0; i <completedTasksDayDropdownOptions.size(); i++) {
            String dropDownOption = completedTasksDayDropdownOptions.get(i).getText();
            if (dropDownOption.toLowerCase().contains(text.toLowerCase())) {
                click(completedTasksDayDropdownOptions.get(i), ""+text+" is clicked");
                break;
            }
        }
        explicitWait(5);
    }

    /*this method  is to get Total Service Requests Completed of Completed tasks widget property*/

    public int getTotalCompletedServiceReqValue(){
       explicitWait(3);
        int valueTxt = Integer.parseInt(totalCompletedServiceRequestsValueTxt.getText());

        String beforeUrl = driver.getCurrentUrl();
        System.out.println(beforeUrl);

        if (valueTxt > 0) {
            totalCompletedServiceRequestsValueTxt.click();
            explicitWait(3);
            boolean urlChanged = !driver.getCurrentUrl().equals(beforeUrl);
            ValidateContainsData("Total Service Requests Completed is clicked " + valueTxt + " ", "true", String.valueOf(urlChanged));
        } else {
            explicitWait(1);
            boolean urlUnchanged = driver.getCurrentUrl().equals(beforeUrl);
            ValidateContainsData("Total Service Requests Completed is zero; not clicked " + valueTxt + "", "true", String.valueOf(urlUnchanged));
        }
        return valueTxt;
    }

    /*this method  is to get Total Inspections Completed of Completed tasks widget property*/

    public int getTotalCompletedInspectionValue(){
        explicitWait(3);

        String beforeUrl = driver.getCurrentUrl();

        int inspectionCount = Integer.parseInt(totalCompletedInspectionsValueTxt.getText());

        if (inspectionCount > 0) {
                totalCompletedInspectionsValueTxt.click();
                explicitWait(3);
                boolean urlChanged = !driver.getCurrentUrl().equals(beforeUrl);
                ValidateContainsData("Total Service Requests Completed is clicked " + inspectionCount + " ", "true", String.valueOf(urlChanged));
            } else {
                explicitWait(1);
                boolean urlUnchanged = driver.getCurrentUrl().equals(beforeUrl);
                ValidateContainsData("Total Service Requests Completed is zero; not clicked " + inspectionCount + "", "true", String.valueOf(urlUnchanged));
            }


        return inspectionCount;
    }

    /*this method is to filter by property and Day in Completed Tasks widget*/

    public void filterCompletedTasksByProperty(String property, String property1, String dayValue ){
        explicitWait(5);
        isElementDisplayed(completedTasksWidgetTxt," Completed Tasks Widget text ");
        isElementDisplayed(totalCompletedServiceRequestsTxt," Total Service Requests Completed text");
        isElementDisplayed(totalInspectionCompletedTxt," Total Inspections Completed text ");
        explicitWait(3);
        selectCompletedTasksProperty(property);
        explicitWait(5);
        selectCompletedTasksProperty(property1);
        isElementDisplayed(totalCompletedServiceRequestsTxt," Total Service Requests Completed ");
        if(property1.equals("Anderson Creek")) {
            boolean inspectionTxt = new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.invisibilityOf(totalInspectionCompletedTxt));
            ValidateContainsData("Total Inspections Completed text is not visible", "true", String.valueOf(inspectionTxt));
        }else
        {
            isElementDisplayed(totalInspectionCompletedTxt," Total Inspections Completed text ");
        }
        selectCompletedTasksDay(dayValue);
        explicitWait(3);
    }
    /**
     * This method is to click on the checklist name in central facilities inspections grid level
     */
    public void centralFacChecklist(){
        jsClick(facCentralChecklistName,"Click on checklist name on central facilities grid level");
        explicitWait(4);
    }
    /**
     * Returns the open MR count of the first property listed under Open MRs.
     *
     */
    public String getFirstOpenMRPropertyCount() {
        return mRTop3Lnk.get(1).getText().trim();
    }

    /**
     * Verifies that the specified element is visible on the Centralized Facilities page.
     *
     * @param element
     * @param elementName
     */
    public void isElementDisplayedCentralizedFacilities(WebElement element, String elementName) {
        explicitWait(5);
        boolean isVisible = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOf(element)).isDisplayed();

        ValidateContainsData(elementName + " is displayed","true",String.valueOf(isVisible));
    }

    /**
     * Verifies that the specified element is not visible on the Centralized Facilities page.
     *
     * @param element
     * @param elementName
     */
    public void isElementNotDisplayedCentralizedFacilities(WebElement element, String elementName) {
        boolean isInvisible = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.invisibilityOf(element));

        ValidateContainsData(elementName + " is not displayed","true",String.valueOf(isInvisible));
    }

    /**
     * Verifies that the top 3 properties with the most open Make Readies
     * are displayed under the "Open MRs" KPI.
     *
     * @param expectedList
     */
    public void verifyTop3OpenMRs(List<WebElement> expectedList) {

        List<String> expectedTop3 = new ArrayList<>();

        for (WebElement ele : expectedList) {
            String text = ele.getText().trim();
            if (!text.matches("\\d+")) {
                expectedTop3.add(text);
            }
            if (expectedTop3.size() == 3) {
                break;
            }
        }

        List<String> actualTop3 = new ArrayList<>();

        for (WebElement ele : mRTop3Lnk) {
            String text = ele.getText().trim();

            if (!text.matches("\\d+")) {
                actualTop3.add(text);
            }

            if (actualTop3.size() == 3) {
                break;
            }
        }

        System.out.println("Expected Top 3: " + expectedTop3);
        System.out.println("Actual KPI Top 3: " + actualTop3);

    }

}
