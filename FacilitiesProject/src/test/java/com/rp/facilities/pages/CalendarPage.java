package com.rp.facilities.pages;

import com.rp.facilities.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

public class CalendarPage extends BasePage {

    @FindBy(xpath = "//div[@class='cal-days']//mwl-calendar-month-cell[contains(@class,'cal-today')]")
    public WebElement callToday;
    @FindBy(xpath = "//div[@class='cal-days']//mwl-calendar-month-cell[contains(@class,'cal-today')] //raul-popover")
    public List<WebElement> callTodayListItems;
    @FindBy(xpath = "//div[@class='cal-days']//mwl-calendar-month-cell[contains(@class,'cal-today')] //raul-popover")
    public List<WebElement> callTodaySrList;
    @FindBy(xpath = "//div[@class='cal-days']//mwl-calendar-month-cell[contains(@class,'cal-today')] //raul-popover/p")
    public WebElement moreItem;
    @FindBy(xpath = "//app-calendar-events-tab-sr//div[@class='r-paging-bar']//button[@aria-label='Next Entries']")
    public WebElement nextEntry;

    @FindBy(xpath = "//raul-status[.//text()[contains(.,'SR')]]")
    public List<WebElement> srCalEvent;

    @FindBy(xpath = "(//app-view-more-calendar-events //raul-aside//raul-aside-footer//button)[1]")
    public WebElement closeButton;

    @FindBy(xpath = "//raul-popover-controller[contains(@class,'r-popover--open')]//h3/..//span[text()='Edit']/../..//button")
    public WebElement editBtn;

    @FindBy(xpath = "//app-calendar-legend-aside-panel //div[@class='r-paging-bar']/div[3] //button[@aria-label='Next Entries']")
    public WebElement legendNextEntry;

    @FindBy(xpath = "//app-calendar/div/form/following-sibling::div[2]/div[2] //*[contains(text(),'3 - High')]")
    public WebElement highPriorityLegend;

    @FindBy(xpath = "//app-calendar/div/form/following-sibling::div[2]/div[2] //*[contains(text(),'1 - Emergency')]")
    public WebElement emergencyPriorityLegend;
    @FindBy(xpath = "(//app-calendar //label[contains(text(),'Work group')]/..//div/button)[1]")
    public WebElement workgroupDropdown;

    @FindBy(xpath = "//div/div/div/div[1]/raul-select/div//button[@class='r-select__toggle']")
    public WebElement editSrSkillText;

    @FindBy(xpath = "//app-calendar //label[contains(text(),'Work group')]/..//div//div//raul-option//div/div")
    public List<WebElement> workgroupDropdownOptions;

    @FindBy(xpath = "//app-assign-request//raul-aside-body//raul-select[@label='"+groupLocal+"']//div/button")
    public WebElement workGrpAsideDropDown;

    @FindBy(xpath = "//app-assign-request//raul-aside-body//raul-select[@label='"+groupLocal+"']//raul-option//div/div")
    public List<WebElement> workGrpAsideDropDownValues;

    @FindBy(xpath = "(//app-assign-request//raul-aside-body//raul-select)[2]//div//button")
    public WebElement technicianAsideDropDown;

    @FindBy(xpath = "(//app-assign-request//raul-aside-body//raul-select)[2]//raul-option//div/div")
    public List<WebElement> technicianAsideDropDownValues;

    @FindBy(xpath = "(//app-calendar //label[contains(text(),'Assigned To')]/..//div/button)[1]")
    public  WebElement assignedToDropdown;

    @FindBy(xpath = "//app-calendar //label[contains(text(),'Assigned To')]/..//div//div//raul-option//div/div")
    public List<WebElement> assignedToDropdownOptions;

    @FindBy(xpath = "//div[1]/div/div/div/div[2]/raul-select/div/button")
    public WebElement editSrLocalTechnicianText;

    @FindBy(xpath = "(//app-assign-request//raul-aside-footer//raul-button)[2]")
    public WebElement assignTechnicianSubmitButton;

    @FindBy(xpath = "//span[text()=' Bulk Actions ']/../../..//button")
    public WebElement blkActionButton;

    @FindBy(css = "app-calendar-legend-aside-panel div.r-w-full raul-aside-footer raul-button:nth-child(3) div button")
    public WebElement assignButton;

    @FindBy(xpath = "//raul-popover-controller[@x-placement='top-start' or @x-placement='bottom-start' ]//raul-popover-arrow/..//h3/..//raul-button[2]//button")
    public WebElement completeButton;

    @FindBy(xpath = "//raul-popover-controller[@x-placement='top' or @x-placement='bottom' ]//raul-popover-arrow/..//h3/..//raul-button[2]//button")
    public WebElement completeGridButton;

    @FindBy(xpath = "//raul-popover-controller[@x-placement='top-start' or @x-placement='bottom-start' ]//raul-popover-custom//raul-button//span[text()='Complete']/../..//button")
    public WebElement calendarMainPageCompleteGridButton;

    @FindBy(css = "app-complete-required-actions > form raul-aside-footer raul-button:nth-child(2) div button")
    public WebElement completeSubmitButton;

    @FindBy(css = "app-complete-inspection > form raul-aside-footer raul-button:nth-child(2) div button")
    public WebElement completeInsSubmitButton;

    @FindBy(css = "app-complete-inspection > form raul-aside-footer raul-button:nth-child(1) div button")
    public WebElement cancelInsSubmitButton;

    @FindBy(xpath = "(//app-view-more-calendar-events //raul-aside-footer //raul-button//button)[1]")
    public WebElement closeBtn;

    @FindBy(xpath = "(//app-edit-service-aside-panel//raul-aside-footer//button[@class='r-button__element'])[1]")
    public WebElement editSrCancelBtn;

    @FindBy(xpath = "(//app-complete-required-actions//label[contains(text(),'Response method')]/..//div/button)[1]")
    public WebElement responseMethodDropDown;

    @FindBy(xpath = "//app-complete-required-actions//label[contains(text(),'Response method')]/..//div//div//raul-option//div/div")
    public List<WebElement> responseMethodDropDownOptions;

    @FindBy(xpath = "//app-calendar-events-tab-sr //div[@class='r-paging-bar']/div[3] //button[@aria-label='Next Entries']")
    public WebElement rigtArrow;

    @FindBy(xpath = "//app-calendar-events-tab-sr//raul-paging-bar//div[@class='r-paging-bar__input']/input/@max")
    public WebElement rowsSize;

    @FindBy(xpath = "//app-calendar-events-tab-sr//div[@class='r-paging-bar__entry-select']//select")
    public WebElement optionsSelect;

    @FindBy(xpath = "/(//a[contains(text(),' Add ')])[1]")
    public WebElement addTimeLink;

    @FindBy(xpath = "//div[@class='r-p-3 r-w-full'] //raul-checkbox[@label-text='No Inventory Used']/..//input[@type='checkbox']")
    public WebElement inventoryChk;

    @FindBy(css = "raul-snackbar div.r-snackbar__heading span")
    public WebElement toastMessageContent;

    @FindBy(css = "app-page-header app-raul-action button")
    public WebElement calendarDefaultPageButton;

    @FindBy(xpath = "//button[@id='mr-tab' and contains(.,'Make Ready')]")
    public WebElement bukActionMakereadytabButtom;

    @FindBy(xpath = "//button[@id='sr-tab' and contains(.,'Service Request')]")
    public WebElement bulkActionServiceRequestButtom;

    @FindBy(xpath = "//button[@id='ins-tab' and contains(.,'Inspection')]")
    public WebElement bulkActionInspectionButtom;

    @FindBy(xpath = "//button[@id='ins-tab' and contains(.,'Inspection') and @aria-selected]")
    public WebElement bulkActionInspectionButtomSelected;

    @FindBy(xpath = "//div[contains(@class, 'r-button') and contains(., 'Assign')]/button")
    public WebElement assignButtom;

    @FindBy(xpath = "//raul-aside-title[contains(., 'Assign Technician')]")
    public WebElement assignTechnicianTitle;

    @FindBy(xpath = "//raul-aside-title[contains(., 'Assign Technician')]//ancestor::div[@class='r-aside__dialog']/raul-aside-footer//button[@type='submit']")
    public WebElement assignTechnicianPanelSubmitButton;

    @FindBy(xpath = "//raul-select[@label='Local work group/Skill']//button[@class='r-select__toggle']")
    public WebElement assignTechnicianWorkGroupDropDown;

    @FindBy(xpath = "//raul-select[@label='Work Group/Skill']//button[@class='r-select__toggle']")
    public WebElement assignTechnicianWorkGroupDropDownInspection;

@FindBy(xpath = "//raul-select[@label='Technician']//button[@class='r-select__toggle']")
public WebElement assignTechnicianPanelTechnicianDropDownInspection;

    @FindBy(xpath = "//raul-select[@label='Local technician']//button[@class='r-select__toggle']")
    public WebElement assignTechnicianPanelTechnicianDropDown;

    @FindBy(xpath = "//div[@class='r-select__error']")
    public WebElement assignTechnicianPanelTechnicianRequiredWarningMsg;


    /**
     * Go to the Scheduled date and check Unassigned icon and SR are displayed.
     *
     * @param srDetail
     */
    public void goToUnassignedSrScheduledDate(String[] srDetail) {
        List<String> srDetailList = Arrays.asList(srDetail);
        String srNumber = srDetailList.get(0);
        String srLocation = srDetailList.get(1);
        moveToElement(callToday);
        explicitWait(5);

        if (callTodayListItems.size() > 4) {
            moreItem.click();
            explicitWait(3);
            List<WebElement> srLocated;
            List<WebElement> srTitleList;
            do {
                srTitleList = driver.findElements(By.xpath("//app-calendar-events-tab-sr //raul-list/div[2] //raul-list-item/div //raul-list-item-title"));
                srLocated = srTitleList.stream().filter(s -> s.getText().contains(srNumber)).collect(Collectors.toList());

                if (srLocated.isEmpty()) {
                    scrollDown();
                    Actions actions = new Actions(driver);
                    actions.moveToElement(nextEntry).perform();
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", nextEntry);
                    jsClick(nextEntry, "clicking on next entry");
                    explicitWait(4);
                }
            } while (srLocated.isEmpty());


            WebElement srMatch = driver.findElement(By.xpath("//app-calendar-events-tab-sr //raul-list/div[2] //raul-list-item/div //raul-list-item-title[text()='" + srNumber + "']"));

            ValidateData("SR Number " + srNumber + " is displayed under the Scheduled date", "true", Boolean.toString(srMatch.isDisplayed()));
            boolean value = driver.findElement(By.xpath("//app-calendar-events-tab-sr//raul-list-item-title[text()='" + srNumber + "']/../../../span//raul-icon[@icon='user-block']")).isDisplayed();
            ValidateData("Unassigned user icon is displayed for the SR Number " + srNumber, "true", Boolean.toString(value));

            explicitWait(3);

            jsClick(closeButton, " ");
            explicitWait(5);
        } else {
            String expectedSR = "SR " + srLocation;
            for (WebElement ele : callTodaySrList) {
                if (ele.getText().equalsIgnoreCase(expectedSR)) {
                    ValidateData("SR Number " + srNumber + "with location" + srLocation + " is displayed under the Scheduled date", "true", Boolean.toString(ele.getText().contains(expectedSR)));
                    explicitWait(2);
                    WebElement userIcon = ele.findElement(By.xpath("//raul-icon[@icon='user-block']"));
                    ValidateContainsData("Unassigned icon is displayed for the SR Number " + srNumber, "true", Boolean.toString(userIcon.isDisplayed()));
                    break;
                }
            }

        }

    }

    /**
     * Validate Service Request, Service Issue, Category and User Icon in Legend Section for Priority 3
     *
     * @param srDetail
     */

    public void validateUnassignedDataInLegendSection(String[] srDetail) {
        moveToElement(highPriorityLegend);
        highPriorityLegend.click();
        explicitWait(6);

        List<String> srDetailList = Arrays.asList(srDetail);
        String srNumber = srDetailList.get(0);
        String srLocation = srDetailList.get(1);
        String serviceCategory = srDetailList.get(2);
        List<WebElement> srLocated;
        List<WebElement> srTitleList;
        do {
            srTitleList = driver.findElements(By.xpath("//app-calendar-events-tab-sr //raul-list/div[2] //raul-list-item/div //raul-list-item-title"));
            srLocated = srTitleList.stream().filter(s -> s.getText().contains(srNumber)).collect(Collectors.toList());

            if (srLocated.isEmpty()) {
                Actions actions = new Actions(driver);
                actions.moveToElement(legendNextEntry).perform();
                jsClick(legendNextEntry, " ");
                explicitWait(3);
            }
        } while (srLocated.isEmpty());

        WebElement srMatch = driver.findElement(By.xpath("//app-calendar-legend-aside-panel //raul-list/div[2] //raul-list-item/div //raul-list-item-title[text()='" + srNumber + "']"));

        ValidateData("SR Number " + srNumber + " is displayed under the Scheduled date", "true", Boolean.toString(srMatch.isDisplayed()));
        boolean value = driver.findElement(By.xpath("//app-calendar-legend-aside-panel //raul-list-item-title[text()='" + srNumber + "']/../../../span//raul-icon[@icon='user-block']")).isDisplayed();
        ValidateData("Unassigned user icon is displayed for the SR Number " + srNumber, "true", Boolean.toString(value));

        explicitWait(3);
        WebElement serviceIssue1 = driver.findElement(By.xpath("//app-calendar-legend-aside-panel//raul-list-item-title[text()='" + srNumber + "']/..//raul-list-item-subtitle//a[1]"));
        ValidateData("SR Service Issue Displayed ", serviceCategory, serviceIssue1.getText());
        explicitWait(3);
        WebElement location1 = driver.findElement(By.xpath("//app-calendar-legend-aside-panel//raul-list-item-title[text()='" + srNumber + "']/..//raul-list-item-subtitle//ul"));
        ValidateData("SR Location and Service Issue Category Displayed", srLocation + " " + serviceCategory, location1.getText());

        jsClick(closeButton, " ");
        explicitWait(5);

    }

    /**
     * Go to the Scheduled date and verify SR details is displayed, Calendar  icon is not displayed
     */
    public void goToAssignedSrScheduledDate(String[] srDetail) {
        List<String> srDetailList = Arrays.asList(srDetail);
        String srNumber = srDetailList.get(0);
        String srLocation = srDetailList.get(1);
        moveToElement(callToday);
        explicitWait(2);
        if (callTodayListItems.size() > 4) {
            moreItem.click();
            List<WebElement> srTitleList;
            List<WebElement> srLocated;

            do {
                explicitWait(4);
                srTitleList = driver.findElements(By.xpath("//app-calendar-events-tab-sr //raul-list/div[2] //raul-list-item/div //raul-list-item-title"));
                srLocated = srTitleList.stream().filter(s -> s.getText().contains(srNumber)).collect(Collectors.toList());

                if (srLocated.isEmpty()) {
                    Actions actions = new Actions(driver);
                    actions.moveToElement(nextEntry).perform();
                    jsClick(nextEntry, " ");
                    explicitWait(3);
                }
            } while (srLocated.isEmpty());

            WebElement srMatch = driver.findElement(By.xpath("//app-calendar-events-tab-sr //raul-list/div[2] //raul-list-item/div //raul-list-item-title[text()='" + srNumber + "']"));

            ValidateData("SR Number " + srNumber + " is displayed under the Scheduled date", "true", Boolean.toString(srMatch.isDisplayed()));
            try {
                driver.findElement(By.xpath("//app-calendar-events-tab-sr//raul-list-item-title[text()='" + srNumber + "']/../../../span//raul-icon[@icon='calendar-2']"));

            } catch (Exception ex) {
                System.out.println("Calendar icon is not displayed");
                boolean value = false;
                ValidateData("Calendar icon is not displayed for the SR Number " + srNumber, "false", Boolean.toString(value));
            }
            explicitWait(3);
            jsClick(closeButton, " ");
            explicitWait(5);

        } else {
            String expectedSR = " SR " + srLocation + " ";

            WebElement srMatch = driver.findElement(By.xpath("//div[@class='cal-days']/div/div //mwl-calendar-month-cell[contains(@class,'cal-today')] //raul-popover/raul-status/div //div[@title='" + expectedSR + "']"));
            try {
                srMatch.findElement(By.xpath("//span //raul-icon[@icon='calendar-2']")).isDisplayed();
            } catch (Exception ex) {
                System.out.println("Calendar icon is not displayed");
                boolean value = false;
                ValidateData("Calendar icon is not displayed for the SR Number " + srNumber, "false", Boolean.toString(value));
            }
            ValidateData("SR Number " + srNumber + "with location" + srLocation + " is displayed under the Scheduled date", "true", Boolean.toString(srMatch.isDisplayed()));
            explicitWait(2);
        }

    }

    /**
     * Validate SR details, Service issue, Service category and icon in Legend Section for Priority 1
     *
     * @param srDetail
     */

    public void validateAssignedDataInLegendSection(String[] srDetail) {
        moveToElement(emergencyPriorityLegend);
        emergencyPriorityLegend.click();
        explicitWait(6);

        List<String> srDetailList = Arrays.asList(srDetail);
        String srNumber = srDetailList.get(0);
        String srLocation = srDetailList.get(1);
        String serviceCategory = srDetailList.get(2);
        List<WebElement> srLocated;
        List<WebElement> srTitleList;
        do {
            srTitleList = driver.findElements(By.xpath("//app-calendar-events-tab-sr //raul-list/div[2] //raul-list-item/div //raul-list-item-title"));
            srLocated = srTitleList.stream().filter(s -> s.getText().contains(srNumber)).collect(Collectors.toList());

            if (srLocated.isEmpty()) {
                Actions actions = new Actions(driver);
                actions.moveToElement(legendNextEntry).perform();
                jsClick(legendNextEntry, " ");
                explicitWait(3);
            }
        } while (srLocated.isEmpty());


        WebElement srMatch = driver.findElement(By.xpath("//app-calendar-legend-aside-panel //raul-list/div[2] //raul-list-item/div //raul-list-item-title[text()='" + srNumber + "']"));

        ValidateData("SR Number " + srNumber + " is displayed under the Scheduled date", "true", Boolean.toString(srMatch.isDisplayed()));
        try {
            driver.findElement(By.xpath("//app-calendar-events-tab-sr//raul-list-item-title[text()='" + srNumber + "']/../../../span//raul-icon[@icon='calendar-2']"));

        } catch (Exception ex) {
            System.out.println("Calendar icon is not displayed");
            boolean value = false;
            ValidateData("Calendar icon is not displayed for the SR Number " + srNumber, "false", Boolean.toString(value));
        }
        explicitWait(3);
        WebElement serviceIssue1 = driver.findElement(By.xpath("//app-calendar-legend-aside-panel//raul-list-item-title[text()='" + srNumber + "']/..//raul-list-item-subtitle//a[1]"));
        ValidateData("SR Service Issue Displayed ", serviceCategory, serviceIssue1.getText());
        explicitWait(3);
        WebElement location1 = driver.findElement(By.xpath("//app-calendar-legend-aside-panel//raul-list-item-title[text()='" + srNumber + "']/..//raul-list-item-subtitle//ul"));
        ValidateData("SR Location and Service Issue Category Displayed", srLocation + " " + serviceCategory, location1.getText());
    }

    public void ClickBulkAction() {
        click(blkActionButton, "Click on Bulk Action Button");

    }

    public void selectCheckbox(String text) {
        explicitWait(3);

        //selectMaxRowsPerPage("//app-calendar-events-tab-sr//div[@class='r-paging-bar__entry-select']//select");
        moveToElement(optionsSelect);
        explicitWait(2);
        /*int j= Integer.parseInt(rowsSize.getText());
        System.out.println("text"+j);*/

        List<WebElement> srLocated;
        List<WebElement> srTitleList;
        do {
            srTitleList = driver.findElements(By.xpath("//app-calendar-events-tab-sr//raul-list-item-title"));
            srLocated = srTitleList.stream().filter(s -> s.getText().contains(text)).collect(Collectors.toList());

            if (srLocated.isEmpty()) {
                Actions actions = new Actions(driver);
                actions.moveToElement(rigtArrow).perform();
                jsClick(rigtArrow, " ");
                explicitWait(3);
            }
        } while (srLocated.isEmpty());


        WebElement ele = driver.findElement(By.xpath("//app-calendar-events-tab-sr//raul-list-item-title[text()='" + text + "']/../../../../../..//input"));
        moveToElement(ele);
        jsClick(ele, "");


    }

    public void ClickAssignButton() {
        click(assignButton, "Click on Assign Button");

    }

    public void ClickAssignTechButton() {
        click(assignTechnicianSubmitButton, "Click on Assign Technician SubmitButton");

    }


    /**
     * This method is used to select the Values from the Work Group drop Down
     *
     * @param text
     */

    public void selectAsideWorkGroup(String text) {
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
        explicitWait(10);
        moveToElement(technicianAsideDropDown);
        explicitWait(5);
        click(technicianAsideDropDown, "Click on 'Technician DropDown'");
        explicitWait(4);
        for (int i = 0; i < technicianAsideDropDownValues.size(); i++) {
            String dropDownOption = technicianAsideDropDownValues.get(i).getText();
            if (dropDownOption.contains(text)) {
                click(technicianAsideDropDownValues.get(i), "");
                break;
            }
        }
    }

    /**
     * Verify the Technician w.r.to the SR
     *
     * @param text
     * @param tech
     */
    public void VerifyTechnician(String text, String tech) {
        explicitWait(3);
        WebElement ele = driver.findElement(By.xpath("//app-calendar-events-tab-sr//raul-list-item-title[text()='" + text + "']/../../../../../..//input"));
        moveToElement(ele);

        WebElement assign = driver.findElement(By.xpath("//app-calendar-events-tab-sr//raul-list-item-title[text()='" + text + "']/..//raul-list-item-subtitle//a[2]"));
        ValidateData("Verify the Technician", assign.getText(), tech);
    }

    public String ClickCompleteAction() {

        WebElement no = driver.findElement(By.xpath("//raul-popover-controller[@x-placement='top-start' or @x-placement='bottom-start']//raul-popover-arrow/..//h3"));
        String number = no.getText();
        System.out.println(number);
        moveToElement(completeButton);
        click(completeButton, "");
        return number;


    }

    public void ClickCompleteSubmit() {
        explicitWait(7);
        WebElement respondedDate = driver.findElement(By.xpath("(//app-complete-required-actions//label[contains(text(),'Responded on date')]/..//raul-input//input)[1]"));
        respondedDate.click();

        try {
            respondedDate.clear();
            explicitWait(2);
            String date = getUSDateToday(prodDtFormat);
            respondedDate.sendKeys(date);
           // keyBoardEvents("ENTER");
            explicitWait(2);
        } catch (Exception ex) {
            driver.findElement(By.xpath("(//app-complete-required-actions//label[contains(text(),'Responded on date')]/..//raul-date-picker//table//td[@class='is-today'])[1]")).click();
        }


         //selectDropDown(respondedTimeDropDown, respondedTimeDropDownOptions, "12:00 AM");
        explicitWait(2);
        String completedTime = driver.findElement(By.xpath("//app-complete-required-actions//raul-aside-body//label[contains(text(),'Completed time *')]/..//raul-input//input")).getAttribute("value");
        System.out.println(completedTime + "completedTime");
        explicitWait(2);
        keyBoardEvents("TAB");
        driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on time')]/..//raul-input//input")).sendKeys(completedTime,"");
        keyBoardEvents("TAB");
        WebElement respTime=driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on time')]/..//raul-select//button"));
        jsClick(respTime,"");
        explicitWait(3);
        WebElement searchBar = driver.findElement(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on time')]/..//raul-select//input"));
        searchBar.sendKeys(completedTime);
        explicitWait(3);

        keyBoardEvents("TAB");
//        List<WebElement> options = driver.findElements(By.xpath("//app-complete-required-actions//label[contains(text(),'Responded on time')]/..//div//div//raul-option//div/div"));
//        for (WebElement ele : options) {
//            if (ele.getText().equals(completedTime)) {
//                ele.click();
//                break;
//            }
//        }
        explicitWait(2);
        try {
            System.out.println("Response Method is available - try ");
            driver.findElement(By.xpath("(//app-complete-required-actions//label[contains(text(),'Response method')])[1]/..//div/button")).click();
            explicitWait(2);
            List<WebElement> options1 = driver.findElements(By.xpath("(//app-complete-required-actions//label[contains(text(),'Response method')])[1]/..//div//div//raul-option//div/div"));
            options1.get(1).click();
            explicitWait(3);} catch(Exception ex) {
            System.out.println("Response Method is not available");
        }
        WebElement inventoryCheck = driver.findElement(By.xpath("(//div[@class='r-p-3 r-w-full'] //raul-checkbox[@label-text='No parts used' or @label-text='No Inventory Used'])[1]/..//input[@type='checkbox']"));
        System.out.println("Inv chk" + inventoryCheck.isSelected());
        if (!inventoryCheck.isSelected()) {
            bringElementInView(inventoryCheck);
            explicitWait(2);
            jsClick(inventoryCheck, "click on inventory used");
            explicitWait(2);
        }
//           addTimeWork();
        try {
            driver.findElement(By.xpath("(//app-complete-required-actions//form//raul-aside-footer//raul-button)[2]//div//button")).click();
        } catch(Exception ex) {
            respondedDate.click();
            respondedDate.clear();
            explicitWait(2);
            String date = getPreviousDate(prodDtFormat,1);
            respondedDate.sendKeys(date);
            keyBoardEvents("ENTER");
            explicitWait(2);
            driver.findElement(By.xpath("(//app-complete-required-actions//form//raul-aside-footer//raul-button)[2]//div//button")).click();
        }
    }


    public void ClickCompleteInsSubmit() {
        explicitWait(5);
        // selectDropDown(responseMethodDropDown,responseMethodDropDownOptions,"Email");
        click(completeInsSubmitButton, "");

    }

    public void addTimeWork(String Category,String Value)
    {

        explicitWait(5);
        driver.findElement(By.xpath("//app-add-time-worked//label[contains(text(),'"+Category+"')]/../div/button")).click();
        explicitWait(5);
        List<WebElement> options=driver.findElements(By.xpath("//app-add-time-worked//label[contains(text(),'"+Category+"')]/../div//raul-option/div/div"));
        for (int i = 0; i < options.size(); i++) {
            String dropDownOption = options.get(i).getText();
            if(dropDownOption.contains(Value))
            {
                click(options.get(i),"");
                break;
            }
        }
    }

    public void verifyToastMessage(String message) {
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        ValidateContainsData("Verify the warning toast message", getText(toastMessageContent), message);
        explicitWait(2);
    }
    public void addTimeWork() {
        System.out.println("Inv chk" + inventoryChk.isSelected());
        if (!inventoryChk.isSelected()) {
            click(inventoryChk, "click on inventory used");
        }
        explicitWait(3);
        jsClick(addTimeLink, "click on Add Time hyperlink");
        explicitWait(4);
        addTimeWork(group, "Any technician");
        addTimeWork("Service action *", "Resealed cracked flooring");

        WebElement hrs = driver.findElement(By.xpath("//app-add-time-worked//*[@placeholder='hours']"));
        WebElement mnts = driver.findElement(By.xpath("//app-add-time-worked//*[@placeholder='minutes']"));

        sendKeys(hrs, "1", "enter hours data");
        sendKeys(mnts, "10", "enter minutes data");
        keyBoardEvents("TAB");
        explicitWait(2);
        WebElement btn = driver.findElement(By.cssSelector("app-add-time-worked  raul-aside-footer raul-button:nth-child(2) button"));
        moveToElement(btn);
        click(btn, "click on Submit button");
        verifyToastMessage("Time worked has been successfully added!");

    }

    /**
     * complete the Service Request
     *
     * @param
     */
    public void completeSR(String no,String srNo) {
        moveToElement(callToday);
        bringElementInView(callToday);
        explicitWait(5);

        if (callTodayListItems.size() > 4) {
            bringElementInView(moreItem);
            jsClick(moreItem, "");
            explicitWait(5);
            List<WebElement> srLocated;
            List<WebElement> srTitleList;
            do {
                srTitleList = driver.findElements(By.xpath("//app-calendar-events-tab-sr //raul-list-item//raul-list-item-title"));
                srLocated = srTitleList.stream().filter(s -> s.getText().contains(srNo)).collect(Collectors.toList());

                if (srLocated.isEmpty()) {
                    Actions actions = new Actions(driver);
                    actions.moveToElement(nextEntry).perform();
                    jsClick(nextEntry, " ");
                    explicitWait(4);
                }
            } while (srLocated.isEmpty());


            //WebElement srMatch = driver.findElement(By.xpath("//app-calendar-events-tab-sr//raul-list//raul-list-item//raul-list-item-title[text()='"+srNo+"']"));
            WebElement srMatch = driver.findElement(By.xpath("//app-calendar-events-tab-sr //raul-list/div[2] //raul-list-item/div //raul-list-item-title[text()='" + srNo + "']"));
            jsClick(srMatch,"");
            moveToElement(completeGridButton);
            click(completeGridButton, "");

        } else {
            String expectedSR = "SR " + no;
            for (WebElement ele : callTodaySrList) {
                if (ele.getText().equalsIgnoreCase(expectedSR)) {
                    click(ele,"");
                    explicitWait(2);
                    break;
                }
            }
            moveToElement(completeButton);
            click(completeButton, "");
        }
    }

    /**
     * complete the Make Ready
     *
     * @param
     */
    public void completeMR(String no,String mr1) {
        moveToElement(callToday);
        explicitWait(5);

        if (callTodayListItems.size() > 4) {
            moreItem.click();
            waitForPageLoad();
            waitForLoaderDotsToDisappear();
            explicitWait(10);
          /*  refresh();
            explicitWait(10);
            waitForLoaderDotsToDisappear();
            moveToElement(callToday);
            moreItem.click();*/
            explicitWait(8);
            WebElement mrLnk=driver.findElement(By.xpath("//button[@id='mr-tab']"));
            click(mrLnk,"click on MR board link");

            List<WebElement> srLocated;
            List<WebElement> srTitleList;
            do {
                srTitleList = driver.findElements(By.xpath("//app-calendar-events-tab-sr //raul-list-item//raul-list-item-title"));
                srLocated = srTitleList.stream().filter(s -> s.getText().contains(no)).collect(Collectors.toList());

                if (srLocated.isEmpty()) {
                    /*Actions actions = new Actions(driver);
                    actions.moveToElement(nextEntry).perform();*/
                    jsScroll(nextEntry);
                    jsClick(nextEntry, " ");
                    explicitWait(3);
                }
            } while (srLocated.isEmpty());

            explicitWait(3);
            WebElement srMatch = driver.findElement(By.xpath("//app-calendar-events-tab-sr//raul-list//raul-list-item//raul-list-item-title[text()='"+no+"']"));
            System.out.println(srMatch);
            explicitWait(2);
            jsClick(srMatch,"");
            moveToElement(completeGridButton);
            click(completeGridButton, "");

        } else {
            String expectedSR = "MR " + mr1;
            for (WebElement ele : callTodaySrList) {
                if (ele.getText().equalsIgnoreCase(expectedSR)) {
                    click(ele,"");
                    break;
                }
            }
            moveToElement(completeButton);
            click(completeButton, "");
        }
    }
    /**
     * complete the Service Request
     *
     * @param
     */
    public void completeIns(String no, String location) {
        bringElementInView(callToday);
        explicitWait(5);

        if (callTodayListItems.size() > 4) {
            bringElementInView(moreItem);
            jsClick(moreItem, "");
            explicitWait(5);
            WebElement insLnk = driver.findElement(By.xpath("//button[@id='ins-tab']"));
            click(insLnk, "click on inspection link");
            explicitWait(3);

            List<WebElement> insLocated;
            List<WebElement> insTitleList;
            do {
                insTitleList = driver.findElements(By.xpath("//app-calendar-events-tab-sr //raul-list-item//raul-list-item-title"));
                insLocated = insTitleList.stream().filter(s -> s.getText().contains(no)).collect(Collectors.toList());

                if (insLocated.isEmpty()) {
                    Actions actions = new Actions(driver);
                    actions.moveToElement(nextEntry).perform();
                    jsClick(nextEntry, " ");
                    explicitWait(3);
                }
            } while (insLocated.isEmpty());


            WebElement insMatch = driver.findElement(By.xpath("//app-calendar-events-tab-sr//raul-list//raul-list-item//raul-list-item-title[text()='" + no + "']"));
            jsClick(insMatch, "");
            moveToElement(completeGridButton);
            click(completeGridButton, "");

        } else {
            String expectedIns = "IN " + location;
            for (WebElement ele : callTodaySrList) {
                if (ele.getText().equalsIgnoreCase(expectedIns)) {
                    click(ele, "");
                    break;
                }
            }
            bringElementInView(calendarMainPageCompleteGridButton);
            click(calendarMainPageCompleteGridButton, "");
        }
    }

    public void ClickClose()
    {
        explicitWait(3);

        jsClick(closeButton, " ");
    }

    /**
     * Verify MRB Assigned Tech under MRB Tab in Calendar
     * @param mrbInfo
     * @param building
     * @param unit
     * @throws ParseException
     */
    public void verifyMrbTechnician(String[] mrbInfo,String building,String unit) throws ParseException {
        String srNo = mrbInfo[0];
        Date date1 = new SimpleDateFormat("MMM d,yyyy").parse(mrbInfo[1]);
        DateFormat dateFormat = new SimpleDateFormat(dtFormat);
        String dueDate = dateFormat.format(date1).split("/")[0].trim();
        String dueMonth = mrbInfo[1].split(" ")[0].trim();
        String month = driver.findElement(By.xpath("//app-page-header//h1")).getText().split("")[0].trim();
        Boolean value = dueMonth.substring(0, 3).equalsIgnoreCase(month);
        do {
            if (!value.equals(false)) {
                driver.findElement(By.xpath("//app-page-header//raul-button//raul-icon[@icon='arrow-right-v']/../../..//button")).click();
                explicitWait(4);
            }
        } while (!value.equals(false));
        WebElement dateCell = driver.findElement(By.xpath("//div[@class='cal-days']//mwl-calendar-month-cell[contains(@class,'cal-future')]//span[text()='" + dueDate + "']"));
        moveToElement(dateCell);
        bringElementInView(dateCell);
        explicitWait(3);
        List<WebElement> dateCellItemList = driver.findElements(By.xpath("//div[@class='cal-days']//mwl-calendar-month-cell[contains(@class,'cal-future')]//span[text()='" + dueDate + "']/../..//raul-popover"));
        WebElement moreItemLink = driver.findElement(By.xpath("//div[@class='cal-days']//mwl-calendar-month-cell[contains(@class,'cal-future')]//span[text()='" + dueDate + "']/../..//raul-popover/p"));
        if (dateCellItemList.size() > 4) {
            moreItemLink.click();
            explicitWait(5);
            WebElement mrLnk = driver.findElement(By.xpath("//button[@id='mr-tab']"));
            click(mrLnk, "click on MR board link");
            explicitWait(2);
            List<WebElement> mrLocated;
            List<WebElement> mrTitleList;
            do {
                mrTitleList = driver.findElements(By.xpath("//app-calendar-events-tab-sr //raul-list-item//raul-list-item-title"));
                mrLocated = mrTitleList.stream().filter(s -> s.getText().contains(srNo)).collect(Collectors.toList());

                if (mrLocated.isEmpty()) {
                    Actions actions = new Actions(driver);
                    actions.moveToElement(nextEntry).perform();
                    jsClick(nextEntry, " ");
                    explicitWait(3);
                }
            } while (mrLocated.isEmpty());

            explicitWait(3);
            WebElement srMatch = driver.findElement(By.xpath("//app-calendar-events-tab-sr//raul-list//raul-list-item//raul-list-item-title[text()='" + srNo + "']"));
            System.out.println(srMatch);
            explicitWait(2);
            jsClick(srMatch, "");
            explicitWait(2);
        } else {
            String expectedMr = "MR " +building+"-"+unit ;
            for (WebElement ele : dateCellItemList) {
                if (ele.getText().equalsIgnoreCase(expectedMr)) {
                    click(ele, "");
                    explicitWait(2);
                    String sr = driver.findElement(By.xpath("//raul-popover-controller[contains(@class,'r-popover--open')]//h3")).getText();
                    if(!sr.equals(srNo))
                    {
                        ele.click();
                        explicitWait(2);
                    }
                    if(sr.equals(srNo)){
                        break;
                    }

                }
            }
        }
        String techInfo = driver.findElement(By.xpath("(//raul-popover-controller[contains(@class,'r-popover--open')]//h3/..//raul-icon/..//div//span)[1]")).getText();
        ValidateData("Validate Any Technician is Displayed", "Any technician", techInfo);
        WebElement editBtn = driver.findElement(By.xpath("//raul-popover-controller[contains(@class,'r-popover--open')]//h3/..//span[text()='Edit']/../..//button"));
        bringElementInView(editBtn);
        jsClick(editBtn,"");
        explicitWait(2);
        String wgpText = driver.findElement(By.xpath("//app-edit-schedule//label[text()='Work group/Skill']/..//button")).getText();
        String techText = driver.findElement(By.xpath("//app-edit-schedule//label[text()='Technician name']/..//button")).getText();
        ValidateData("Validate Work Group dropdown displays Any technician", "Any technician", wgpText);
        ValidateData("Validate Technician dropdown displays Choose", "Choose", techText);
        explicitWait(2);
        driver.findElement(By.xpath("(//app-edit-schedule//raul-aside-footer//raul-button//span[text()=' Cancel '])[1]/../..//button")).click();
        explicitWait(2);
        driver.findElement(By.xpath("(//app-view-more-calendar-events//raul-aside-footer//raul-button//span[text()=' Close '])[1]/../..//button")).click();
        explicitWait(2);
    }

    /**
     * Update Scheduled Date and Time of SR from Calendar Edit Option
     * @param date
     * @param time
     * @param updateValue
     */
    public void updateScheduledDateTime(String date, String time,String updateValue) {
        ServiceRequestsPage serviceRequestsPage = new ServiceRequestsPage();
        scrollDown();
        if(updateValue.contains("Date")) {
            WebElement sDate = driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Scheduled start date')]/..//raul-input//input"));
            bringElementInView(sDate);
            sDate.click();
            sDate.clear();
            explicitWait(2);
            sDate.click();
            sDate.sendKeys(date);
        }
        jsClick(driver.findElement(By.xpath("//app-edit-service-aside-panel//*[label='Status']/..//button")),"");
        explicitWait(3);
        jsClick(driver.findElement(By.xpath("//app-edit-service-aside-panel//*[label='Status']//raul-option//*[@title='In-Progress']")),"");
        if(updateValue.contains("Time")) {
            scrollUp();
            WebElement scheduledStartTime = driver.findElement(By.xpath("//app-edit-service-aside-panel//raul-aside-body //label[contains(text(),'Scheduled start time')]/..//div/button"));
            List<WebElement> scheduledStartTimeDropDownOptions = driver.findElements(By.xpath("/raul-aside-body //label[contains(text(),'Scheduled start time')]/..//div//div//raul-option//div/div"));
            selectDropDown(scheduledStartTime, scheduledStartTimeDropDownOptions, time);
        }
        WebElement submitBtn = driver.findElement(By.xpath("(//app-edit-service-aside-panel//raul-aside-footer//raul-button[@type='submit'])[1]//button"));
        jsClick(submitBtn, " ");
        explicitWait(3);
        jsClick(closeButton, " ");
        explicitWait(5);
    }

    /**
     * Locate the Scheduled SR , Verify the Scheduled date time and update the records
     * @param srDetail
     * @param day
     * @param date
     * @param time
     * @param i
     * @param exSchDate
     * @param exSchTime
     * @param update
     * @param updateValue
     */
    public void changeScheduledDateTimeFromCalendar(String[] srDetail, String day, String date, String time, int i, String exSchDate, String exSchTime, String update, String updateValue) {
        List<String> srDetailList = Arrays.asList(srDetail);
        String srNumber = srDetailList.get(0);
        String srLocation = srDetailList.get(1);
        if (day.equals("today")) {
            moveToElement(callToday);
            explicitWait(3);
            if (callTodayListItems.size() > 4) {
                moreItem.click();
                explicitWait(3);
                List<WebElement> srLocated;
                List<WebElement> srTitleList;
                do {
                    srTitleList = driver.findElements(By.xpath("//app-calendar-events-tab-sr //raul-list/div[2] //raul-list-item/div //raul-list-item-title"));
                    srLocated = srTitleList.stream().filter(s -> s.getText().contains(srNumber)).collect(Collectors.toList());

                    if (srLocated.isEmpty()) {
                        Actions actions = new Actions(driver);
                        actions.moveToElement(nextEntry).perform();
                        jsClick(nextEntry, " ");
                        explicitWait(4);
                    }
                } while (srLocated.isEmpty());


                WebElement srMatch = driver.findElement(By.xpath("//app-calendar-events-tab-sr //raul-list/div[2] //raul-list-item/div //raul-list-item-title[text()='" + srNumber + "']"));
                ValidateData("SR Number " + srNumber + " is displayed under the Scheduled date", "true", Boolean.toString(srMatch.isDisplayed()));
                jsClick(srMatch, " ");
                explicitWait(2);

                String schDate = driver.findElement(By.xpath("(//app-calendar-events-tab-sr //raul-list/div[2] //raul-list-item/div //raul-list-item-title[text()='" + srNumber + "']/../..//raul-popover-container//*[@icon='calendar-2']/..//span)[1]")).getText();
                String schTime = driver.findElement(By.xpath("(//app-calendar-events-tab-sr //raul-list/div[2] //raul-list-item/div //raul-list-item-title[text()='" + srNumber + "']/../..//raul-popover-container//*[@icon='calendar-2']/..//p)")).getText();
                if (update.contains("Date")) {
                    ValidateContainsData("Validate Scheduled Start Date displayed on pop over", exSchDate, schDate);
                }
                if (update.contains("Time")) {
                    ValidateContainsData("Validate Scheduled Start Time displayed on pop over", exSchTime, schTime);
                }

                if (update.contains("change")) {
                    WebElement editBtn = driver.findElement(By.xpath("//app-calendar-events-tab-sr //raul-list/div[2] //raul-list-item/div //raul-list-item-title[text()='" + srNumber + "']/../..//raul-popover-container//raul-button//*[text()='Edit']/../..//button"));
                    bringElementInView(editBtn);
                    jsClick(editBtn, "");
                    explicitWait(2);
                    updateScheduledDateTime(date, time, updateValue);
                }

            } else {
                String expectedSR = "SR " + srLocation;
                for (WebElement ele : callTodaySrList) {
                    if (ele.getText().equalsIgnoreCase(expectedSR)) {
                        ele.click();
                        explicitWait(3);
                        // String srNo = driver.findElement(By.xpath("//div[@class='cal-days']//mwl-calendar-month-cell[contains(@class,'cal-today')] //raul-status//*[@title='" + " " + expectedSR + " " + "']/../../..//raul-popover-controller//h3")).getText().trim();
                        String srNo = driver.findElement(By.xpath("(//div[@class='cal-days']//mwl-calendar-month-cell[contains(@class,'cal-today')] //raul-status//*[@class='r-status r-status--success']/../../..//raul-popover-controller//h3)[3]")).getText().trim();
                        System.out.println("srNo" + srNo);
                        if (srNo.equals(srNumber)) {
                            WebElement editBtn = driver.findElement(By.xpath("(//div[@class='cal-days']//mwl-calendar-month-cell[contains(@class,'cal-today')] //raul-status//*[@class='r-status r-status--success']/../../..//raul-popover-controller)[3]//raul-popover-container//raul-button//*[text()='Edit']/../..//button"));

                            String schDate = driver.findElement(By.xpath("((//div[@class='cal-days']//mwl-calendar-month-cell[contains(@class,'cal-today')] //raul-status//*[@class='r-status r-status--success']/../../..//raul-popover-controller)[3]//raul-popover-container//*[@icon='calendar-2']/..//span)[1]")).getText();
                            String schTime = driver.findElement(By.xpath("(//div[@class='cal-days']//mwl-calendar-month-cell[contains(@class,'cal-today')] //raul-status//*[@class='r-status r-status--success']/../../..//raul-popover-controller)[3]//raul-popover-container//*[@icon='calendar-2']/..//p")).getText();
                            if (update.contains("Date")) {
                                ValidateContainsData("Validate Scheduled Start Date displayed on pop over", exSchDate, schDate);
                            }
                            if (update.contains("Time")) {
                                ValidateContainsData("Validate Scheduled Start Time displayed on pop over", exSchTime, schTime);
                            }

                            if (update.contains("change")) {
                                moveToElement(editBtn);
                                jsClick(editBtn, " ");
                                explicitWait(2);
                                updateScheduledDateTime(date, time, updateValue);
                                break;
                            }
                        } else {
                            WebElement cancelBtn = driver.findElement(By.xpath("(//div[@class='cal-days']//mwl-calendar-month-cell[contains(@class,'cal-today')] //raul-status//*[@class='r-status r-status--success']/../../..//raul-popover-controller)[3]//raul-popover-container//raul-button//*[text()='Cancel']/../..//button"));
                            bringElementInView(cancelBtn);
                            moveToElement(cancelBtn);
                            explicitWait(2);
                            jsClick(cancelBtn, "");
                            explicitWait(2);
                            moveToElement(callToday);
                            explicitWait(3);
                        }

                    }
                }
            }
        }
        if (day.equals("future")) {
            WebElement ele = driver.findElement(By.xpath("(//div[@class='cal-days']//mwl-calendar-month-cell[contains(@class,'cal-future')])[" + i + "]"));
            moveToElement(ele);
            explicitWait(3);
            List<WebElement> callFutureListItems = driver.findElements(By.xpath("(//div[@class='cal-days']//mwl-calendar-month-cell[contains(@class,'cal-future')])[" + i + "] //raul-popover"));
            WebElement futureMoreItems = driver.findElement(By.xpath("(//div[@class='cal-days']//mwl-calendar-month-cell[contains(@class,'cal-future')])[" + i + "] //raul-popover/p"));
            if (callFutureListItems.size() > 4) {
                futureMoreItems.click();
                explicitWait(3);
                List<WebElement> srLocated;
                List<WebElement> srTitleList;
                do {
                    srTitleList = driver.findElements(By.xpath("//app-calendar-events-tab-sr //raul-list/div[2] //raul-list-item/div //raul-list-item-title"));
                    srLocated = srTitleList.stream().filter(s -> s.getText().contains(srNumber)).collect(Collectors.toList());

                    if (srLocated.isEmpty()) {
                        Actions actions = new Actions(driver);
                        actions.moveToElement(nextEntry).perform();
                        jsClick(nextEntry, " ");
                        explicitWait(4);
                    }
                } while (srLocated.isEmpty());


                WebElement srMatch = driver.findElement(By.xpath("//app-calendar-events-tab-sr //raul-list/div[2] //raul-list-item/div //raul-list-item-title[text()='" + srNumber + "']"));
                ValidateData("SR Number " + srNumber + " is displayed under the Scheduled date", "true", Boolean.toString(srMatch.isDisplayed()));
                jsClick(srMatch, " ");
                explicitWait(2);

                String schDate = driver.findElement(By.xpath("(//app-calendar-events-tab-sr //raul-list/div[2] //raul-list-item/div //raul-list-item-title[text()='" + srNumber + "']/../..//raul-popover-container//*[@icon='calendar-2']/..//span)[1]")).getText();
                String schTime = driver.findElement(By.xpath("(//app-calendar-events-tab-sr //raul-list/div[2] //raul-list-item/div //raul-list-item-title[text()='" + srNumber + "']/../..//raul-popover-container//*[@icon='calendar-2']/..//p)")).getText();
                if (update.contains("Date")) {
                    ValidateContainsData("Validate Scheduled Start Date displayed on pop over", exSchDate, schDate);
                }
                if (update.contains("Time")) {
                    ValidateContainsData("Validate Scheduled Start Time displayed on pop over", exSchTime, schTime);
                }
                if (update.contains("change")) {
                    driver.findElement(By.xpath("//app-calendar-events-tab-sr //raul-list/div[2] //raul-list-item/div //raul-list-item-title[text()='" + srNumber + "']/../..//raul-popover-container//raul-button//*[text()='Edit']/../..//button")).click();
                    explicitWait(2);
                    updateScheduledDateTime(date, time, updateValue);
                }

            } else {
                String expectedSR = "SR " + srLocation;
                for (WebElement element : callFutureListItems) {
                    if (element.getText().equalsIgnoreCase(expectedSR)) {
                        element.click();
                        explicitWait(2);
                        //((//div[@class='cal-days']//mwl-calendar-month-cell[contains(@class,'cal-future')])[2] //raul-popover//raul-status//*[@class='r-status r-status--success']/../../..//raul-popover-controller//h3)[4]
                        // String srNo = driver.findElement(By.xpath("//div[@class='cal-days']//mwl-calendar-month-cell[contains(@class,'cal-today')] //raul-status//*[@title='"+" "+expectedSR+" "+"']/../../..//raul-popover-controller//h3")).getText();
                        String srNo = driver.findElement(By.xpath("((//div[@class='cal-days']//mwl-calendar-month-cell[contains(@class,'cal-future')])[" + i + "] //raul-popover//raul-status//*[@class='r-status r-status--success']/../../..//raul-popover-controller//h3)[4]")).getText();
                        if (srNo.equals(srNumber)) {
                            WebElement editBtn = driver.findElement(By.xpath("((//div[@class='cal-days']//mwl-calendar-month-cell[contains(@class,'cal-future')])[" + i + "] //raul-popover//raul-status//*[@class='r-status r-status--success']/../../..//raul-popover-controller)[4]//raul-popover-container//raul-button//*[text()='Edit']/../..//button"));

                            String schDate = driver.findElement(By.xpath("(((//div[@class='cal-days']//mwl-calendar-month-cell[contains(@class,'cal-future')])[" + i + "] //raul-popover//raul-status//*[@class='r-status r-status--success']/../../..//raul-popover-controller)[4]//raul-popover-container//*[@icon='calendar-2']/..//span)[1]")).getText();
                            String schTime = driver.findElement(By.xpath("(((//div[@class='cal-days']//mwl-calendar-month-cell[contains(@class,'cal-future')])[" + i + "] //raul-popover//raul-status//*[@class='r-status r-status--success']/../../..//raul-popover-controller)[4]//raul-popover-container//*[@icon='calendar-2']/..//p)[2]")).getText();
                            if (update.contains("Date")) {
                                ValidateContainsData("Validate Scheduled Start Date displayed on pop over", exSchDate, schDate);
                            }
                            if (update.contains("Time")) {
                                ValidateContainsData("Validate Scheduled Start Time displayed on pop over", exSchTime, schTime);
                            }
                            if (update.contains("change")) {
                                moveToElement(editBtn);
                                jsClick(editBtn, " ");
                                explicitWait(2);
                                updateScheduledDateTime(date, time, updateValue);
                                break;
                            }
                        } else {
                            WebElement cancelBtn = driver.findElement(By.xpath("((//div[@class='cal-days']//mwl-calendar-month-cell[contains(@class,'cal-future')])[" + i + "] //raul-popover//raul-status//*[@class='r-status r-status--success']/../../..//raul-popover-controller)[4]//raul-popover-container//raul-button//*[text()='Edit']/../..//button"));
                            moveToElement(cancelBtn);
                            jsClick(cancelBtn, "");
                            explicitWait(2);
                        }
                    }
                }
            }
        }
    }
// Clicking the make ready tab in the bulk action panel
    public void ClickMakeReadyTab() {
        explicitWait(2);
        click(bukActionMakereadytabButtom, "Click on make ready tab ");

    }
    // Clicking the Service Request tab in the bulk action panel
    public void ClickServiceReqtTab() {
        explicitWait(2);
        click(bulkActionServiceRequestButtom, "Click on Service request tab ");

    }
    // Clicking the Inspection tab in the bulk action panel
    public void ClickInspectionTab() {
        explicitWait(2);
        click(bulkActionInspectionButtom, "Click on Inspection tab ");

    }

    // Selecting the service requests from the list and assigning the Working group and technician name and validating them in the Bulk action panel
    public void processSelection( int rowCount, String technicianName, String workGroupName,String validationType) {

        List<Map.Entry<Integer, String>> listN = new ArrayList<>();

        for(int i =1 ; i<= rowCount;i++){
            explicitWait(3);
            WebElement el = driver.findElement(By.xpath("(//div[@class='r-relative action-outer ng-star-inserted']//input)["+i+"]"));
            explicitWait(5);
            ((JavascriptExecutor)driver).executeScript("arguments[0].click();", el);
            String  SrText= driver.findElement(By.xpath("(//div[@class='r-relative action-outer ng-star-inserted']//raul-list-item-title)["+i+"]")).getText();
            listN.add(new AbstractMap.SimpleEntry<>(i, SrText));
        }

       explicitWait(5);
        click(assignButtom,"Clicked on the assign button");

        switch (validationType) {
            case "Assign technician Panel":
                explicitWait(2);
                ValidateData(" Navigated to Assign technician Panel ","true",String.valueOf(assignTechnicianTitle.isDisplayed()));
                click(assignTechnicianPanelSubmitButton,"Clicked submit button on the Assign Technician Panel ");
                  break;

            case "WORKGROUP":
                explicitWait(2);
                ValidateData(" Navigated to Assign technician Panel ","true",String.valueOf(assignTechnicianTitle.isDisplayed()));
                explicitWait(2);
                click(assignTechnicianWorkGroupDropDown,"Clicked Work group drop down");
                explicitWait(3);
                driver.findElement(By.xpath("//raul-select[@label='Local work group/Skill']//button[@class='r-select__toggle']/..//raul-option[contains(.,'"+workGroupName+"')]")).click();
                click(assignTechnicianPanelSubmitButton,"Clicked submit button on the Assign Technician Panel ");
                for (Map.Entry<Integer, String> entry : listN) {
                    explicitWait(5);
                    String workGroup = driver.findElement(By.xpath("(//div[@class='r-relative action-outer ng-star-inserted']//raul-list-item-subtitle//a[2])["+entry.getKey()+"]")).getText();
                    System.out.println(workGroupName+" "+workGroup);
                    ValidateData("Verify the Work Group name for Assigned service request ",workGroupName,workGroup);
                }
                break;

            case "TECHNICIAN":
                explicitWait(2);
                ValidateData(" Navigated to Assign technician Panel ","true",String.valueOf(assignTechnicianTitle.isDisplayed()));
                explicitWait(2);
                click(assignTechnicianWorkGroupDropDown,"Clicked Work group drop down");
                driver.findElement(By.xpath("//raul-select[@label='Local work group/Skill']//button[@class='r-select__toggle']/..//raul-option[contains(.,'"+workGroupName+"')]")).click();
                explicitWait(5);
                click(assignTechnicianPanelTechnicianDropDown,"Clicked Work group drop down");
                driver.findElement(By.xpath("//raul-select[@label='Local technician']//button[@class='r-select__toggle']/..//raul-option[contains(.,'"+technicianName+"')]")).click();
                explicitWait(3);
                click(assignTechnicianPanelSubmitButton,"Clicked submit button on the Assign Technician Panel ");
                for (Map.Entry<Integer, String> entry : listN) {
                    explicitWait(5);
                    String assignedtechnicianName = driver.findElement(By.xpath("(//div[@class='r-relative action-outer ng-star-inserted']//raul-list-item-subtitle//a[2])["+entry.getKey()+"]")).getText();
                    System.out.println(technicianName+" "+assignedtechnicianName);
                    ValidateData("Verify the technician name for Assigned service request ",technicianName,assignedtechnicianName);
                }
            break;

            case "INSPECTION":
                explicitWait(2);
                ValidateData(" Navigated to Assign technician Panel ","true",String.valueOf(assignTechnicianTitle.isDisplayed()));
                explicitWait(2);
                click(assignTechnicianWorkGroupDropDownInspection,"Clicked Work group drop down");
                driver.findElement(By.xpath("//raul-select[@label='Work Group/Skill']//button[@class='r-select__toggle']/..//raul-option[contains(.,'"+workGroupName+"')]")).click();
                explicitWait(5);
                        click(assignTechnicianPanelSubmitButton, "Clicked submit button on the Assign Technician Panel ");
                        explicitWait(3);
                        boolean requiredFieldErrorMessage = assignTechnicianPanelTechnicianRequiredWarningMsg.isDisplayed();
                        ValidateData("Verify the required field error message at Technician field", "true", String.valueOf(requiredFieldErrorMessage));
                        explicitWait(5);
                explicitWait(5);
                click(assignTechnicianPanelTechnicianDropDownInspection,"Clicked Work group drop down");
                driver.findElement(By.xpath("//raul-select[@label='Technician']//button[@class='r-select__toggle']/..//raul-option[contains(.,'"+technicianName+"')]")).click();
                explicitWait(3);
                click(assignTechnicianPanelSubmitButton,"Clicked submit button on the Assign Technician Panel ");
                for (Map.Entry<Integer, String> entry : listN) {
                    explicitWait(5);
                    String assignedtechnicianName = driver.findElement(By.xpath("(//div[@class='r-relative action-outer ng-star-inserted']//raul-list-item-subtitle//a[2])["+entry.getKey()+"]")).getText();
                    System.out.println(technicianName+" "+assignedtechnicianName);
                    ValidateData("Verify the technician name for Assigned service request ",technicianName,assignedtechnicianName);
                }
                break;

        }

    }

}


