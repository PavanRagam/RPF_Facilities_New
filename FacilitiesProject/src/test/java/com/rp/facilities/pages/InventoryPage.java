package com.rp.facilities.pages;

import com.rp.automation.framework.reports.AtuReports;
import com.rp.facilities.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import org.testng.asserts.SoftAssert;

import java.util.*;
import java.util.stream.Collectors;

public class InventoryPage extends BasePage {

    SoftAssert softAssert = new SoftAssert();
    String name = null;
    String nSN = null;
    String serialNumber = null;


    @FindBy(css = "div.container-loaderfit raul-simple-table table tbody tr td:nth-child(6) div")
    public WebElement handAmtTxt;
    @FindBy(xpath = "(//app-common-server-side-table//raul-filter-bar//raul-select[@placeholder='Select an option'])[1]")
    public WebElement inventorySearchDropDown;

    @FindBy(xpath = "(//app-common-server-side-table//raul-filter-bar//raul-select[@placeholder='Select an option'])[1]//raul-option//div/div")
    public List<WebElement> inventorySearchDropDownValues;

    @FindBy(xpath = "(//app-common-server-side-table//raul-filter-bar//raul-select[@placeholder='Select an option'])[2]")
    public WebElement invFilterBy;

    @FindBy(xpath = "(//app-common-server-side-table//raul-filter-bar//raul-select[@placeholder='Select an option'])[2]//raul-option//div/div")
    public List<WebElement> invFilterByValues;

    @FindBy(xpath = "//*[@name='meterName']")
    public WebElement search;

    @FindBy(css = "app-inventory app-common-server-side-table:first-child >div.container-loaderfit>div >raul-simple-table:first-child div p")
    public WebElement noItems;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'National stock # (NSN) *')]/..//div//input")
    public WebElement nSNText;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'National stock # (NSN) *')]/..//div//input")
    public WebElement nSNEditText;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Name *')]/..//div//input")
    public WebElement nameText;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Name *')]/..//div//input")
    public WebElement nameEditText;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Manufacturer')]/..//div//input")
    public WebElement manufacturerText;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Manufacturer')]/..//div//input")
    public WebElement manufacturerEditText;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Make')]/..//div//button")
    public WebElement makeDropDown;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Make')]/..//div//button")
    public WebElement makeEditDropDown;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Make')]/..//div//div//raul-option//div/div")
    public List<WebElement> makeDropDownOptions;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Make')]/..//div//div//raul-option//div/div")
    public List<WebElement> makeEditDropDownOptions;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Model')]/..//div//input")
    public WebElement modelText;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Model')]/..//div//input")
    public WebElement modelEditText;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Color')]/..//div//button")
    public WebElement colorDropDown;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Color')]/..//div//button")
    public WebElement colorEditDropDown;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Color')]/..//div//div//raul-option//div/div")
    public List<WebElement> colorDropDownOptions;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Color')]/..//div//div//raul-option//div/div")
    public List<WebElement> colorEditDropDownOptions;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Size')]/..//div//input")
    public WebElement sizeText;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Size')]/..//div//input")
    public WebElement sizeEditText;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Minimum quantity on-hand *')]/..//div//input")
    public WebElement minQuanHandText;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Minimum quantity on-hand *')]/..//div//input")
    public WebElement minQuanHandEditText;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//div[contains(text(),'Active inventory')]/..//input")
    public WebElement activeInvChb;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//div[contains(text(),'Track serial numbers')]/..//input")
    public WebElement trackSerialChb;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Re-order amount *')]/..//div//input")
    public WebElement amountText;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Re-order amount *')]/..//div//input")
    public WebElement amountEditText;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Unit of measure *')]/..//div//button")
    public WebElement measureDropDown;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Unit of measure *')]/..//div//button")
    public WebElement measureEditDropDown;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Description')]/..//div//input")
    public WebElement descEditText;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Unit of measure *')]/..//div//div//raul-option//div/div")
    public List<WebElement> measureDropDownOptions;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Unit of measure *')]/..//div//div//raul-option//div/div")
    public List<WebElement> measureEditDropDownOptions;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Re-order package qty *')]/..//div//button")
    public WebElement pkgQtyDropDown;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Re-order package qty *')]/..//div//div//raul-option//div/div")
    public List<WebElement> pkgQtyDropDownOptions;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Location *')]/..//div//button")
    public WebElement locationDropDown;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Location *')]/..//div//button")
    public WebElement locationEditDropDown;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Location *')]/..//div//div//raul-option//div/div")
    public List<WebElement> locationDropDownOptions;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Location *')]/..//div//div//raul-option//div/div")
    public List<WebElement> locationEditDropDownOptions;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Vendor')]/..//div//input")
    public WebElement vendorText;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Vendor')]/..//div//input")
    public WebElement vendorEditText;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Notes')]/..//div//textarea")
    public WebElement notesText;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Notes')]/..//div//textarea")
    public WebElement notesEditText;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Purchased from')]/..//div//input")
    public WebElement purchasedFromText;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Part number')]/..//div//input")
    public WebElement partNumberText;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Part number')]/..//div//input")
    public WebElement partNumberEditText;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Category *')]/..//div//button")
    public WebElement categoryDropDown;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Category *')]/..//div//button")
    public WebElement categoryEditDropDown;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Category *')]/..//div//div//raul-option//div/div")
    public List<WebElement> categoryDropDownOptions;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Category *')]/..//div//div//raul-option//div/div")
    public List<WebElement> categoryEditDropDownOptions;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Item *')]/..//div//button")
    public WebElement itemDropDown;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Item *')]/..//div//button")
    public WebElement itemEditDropDown;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Item *')]/..//div//div//raul-option//div/div")
    public List<WebElement> itemDropDownOptions;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Item *')]/..//div//div//raul-option//div/div")
    public List<WebElement> itemEditDropDownOptions;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'GL account')]/..//div//button")
    public WebElement gLAccountDropDown;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'GL account')]/..//div//button")
    public WebElement gLAccountEditDropDown;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'GL account')]/..//div//div//raul-option//div/div")
    public List<WebElement> gLAccountOptions;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'GL account')]/..//div//div//raul-option//div/div")
    public List<WebElement> gLAccountEditOptions;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Price')]/..//div//input")
    public WebElement priceText;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Price')]/..//div//input")
    public WebElement priceEditText;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//div[contains(text(),'Track serial numbers')]/..//input")
    public WebElement serialNumberChb;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//div[contains(text(),'Active inventory')]/..//input")
    public WebElement activeInventoryChb;

    @FindBy(css = "app-inventory>app-add-inventory-management-item raul-aside-footer raul-aside-actions>raul-button:nth-child(3) div button")
    public WebElement submitButton;

    @FindBy(css = "app-inventory>app-add-inventory-management-item raul-aside-footer raul-aside-actions>raul-button:nth-child(2) div button")
    public WebElement submitAnotherButton;

    @FindBy(css = "app-inventory app-inventory-panels >app-add-inventory-management-item raul-aside-footer raul-aside-actions>raul-button:nth-child(3) div button")
    public WebElement submitEditButton;

    @FindBy(css = "app-inventory app-inventory-panels >app-add-inventory-management-item raul-aside-footer raul-aside-actions>raul-button:nth-child(1) div button")
    public WebElement cancelEditButton;

    @FindBy(css = "raul-snackbar div.r-snackbar__heading span")
    public WebElement toastMessageContent;

    @FindBy(css = "app-page-header raul-button:nth-child(1) > div button")
    public WebElement newInventoryButton;

    @FindBy(css = "app-inventory-panels app-on-hand-amount raul-aside-body raul-list-item-subtitle")
    public List<WebElement> fieldValues;

    @FindBy(css = "app-inventory-panels app-on-hand-amount raul-aside-body raul-accordion-item-title")
    public WebElement onHand;

    @FindBy(css = "app-inventory-panels app-on-hand-amount raul-aside-body raul-input div:nth-child(2) input")
    public WebElement serialNumberText;

    @FindBy(xpath = "//app-inventory-panels//app-on-hand-amount//raul-aside-body//*[text()=' Receive ']/../..//button")
    public WebElement receiveButton;

    @FindBy(css = "app-inventory-panels app-on-hand-amount raul-aside-footer raul-button div button")
    public WebElement closeButton;


    @FindBy(xpath = "(//app-inventory //raul-grid-sorter[@field='category']//button)[1]//span[1]")
    public WebElement categoryAsc;
    @FindBy(xpath = "(//app-inventory //raul-grid-sorter[@field='INVstatus']//button)[1]//span[1]")
    public WebElement statusAsc;
    @FindBy(xpath = "(//app-inventory //raul-grid-sorter[@field='lowStock']//button)[1]//span[1]")
    public WebElement stockAsc;
    @FindBy(xpath = "(//app-inventory //raul-grid-sorter[@field='quantityOnHand']//button)[1]//span[1]")
    public WebElement quantityAsc;
    @FindBy(xpath = "(//app-inventory //raul-grid-sorter[@field='serial']//button)[1]//span[1]")
    public WebElement serialAsc;

    @FindBy(css = "raul-simple-table table tbody tr td:nth-of-type(3)")
    public List<WebElement> categoryTableAccess;
    @FindBy(css = "raul-simple-table table tbody tr td:nth-of-type(4)")
    public List<WebElement> statusTableAccess;
    @FindBy(css = "raul-simple-table table tbody tr td:nth-of-type(5)")
    public List<WebElement> lowStockTableAccess;
    @FindBy(css = "raul-simple-table table tbody tr td:nth-of-type(6)")
    public List<WebElement> onHandTableAccess;
    @FindBy(css = "raul-simple-table table tbody tr td:nth-of-type(7)")
    public List<WebElement> serialTableAccess;

    @FindBy(xpath = "(//app-inventory// raul-simple-table//table //thead/tr)[1]//th")
    public List<WebElement> tablegrid;
    @FindBy(xpath = "(//app-common-server-side-table//app-raul-action//raul-icon//i)[1]")
    public WebElement editIconRow1;
    @FindBy(css = "bs-dropdown-container button")
    public List<WebElement> editOptions;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Re-order package qty *')]/..//div//input")
    public WebElement editReOrderQty;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Re-order package qty *')]/..//div//input")
    public WebElement reOrderPackageQty;
    @FindBy(xpath = "((//app-inventory//app-add-inventory-management-item)[7]//label[contains(text(),'Supplier code *')]/..//div//input)[1]")
    public WebElement supplierCode;

    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item//*[@name='trackSerialNumber'])[3]")
    public WebElement serialNumberEditChb;
    @FindBy(xpath = "(//app-inventory//app-add-inventory-management-item//*[@name='isActive'])[3]")
    public WebElement editActiveChb;

    @FindBy(css = "app-page-header app-raul-action button")
    public WebElement invDropdownToggle;

    @FindBy(xpath = "//button[@title='Make default page']")
    public WebElement makeInvDefaultPage;

    @FindBy(xpath = "//app-inventory//app-common-server-side-table//raul-filter-bar//following-sibling::div//raul-container-title")
    public WebElement inventoryPageTitleCount;

    @FindBy(xpath = "//app-common-server-side-table//raul-simple-table//table//td[1]//div")
    public List<WebElement> invNSNNumbers;

    @FindBy(xpath = "//raul-paging-bar//div[contains(@class,'entry-select')]//select")
    public WebElement pageSizeDropdown;

    @FindBy(xpath = "//div[@class='container-loaderfit']//*[@aria-label='Next Entries']/..//div//div/input")
    public WebElement inventoryTableNxtEntryPagingInput;

    @FindBy(xpath = "//app-common-server-side-table//table//tr[contains(@class,'whitespace')]//th//button//span")
    public List<WebElement> inventoryPageAscenAndDesecenBtns;

    @FindBy(xpath = "//app-common-server-side-table//table//tr[contains(@class,'whitespace')]//th//raul-grid-sorter")
    public List<WebElement> inventoryPageAscenAndDesecenBtnsDirection;

    /**
     * Enter the basic search value
     *
     * @param value
     */
    public void searchText(String value) {
        search.clear();
        sendKeys(search, value, "Enter the Value");
        keyBoardEvents("ENTER");
    }


    /**
     * this method is used to click the search  dropdown and select the values
     *
     * @param text
     */

    public void selectBasicSearchType(String text) {
        selectDropDown(inventorySearchDropDown, inventorySearchDropDownValues, text);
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
     * this method to retrieve the data present in the grid or not
     *
     * @param colNo
     * @param actualValue
     */
    public void validateDynamicTable(String colNo, String actualValue) {

        WebElement rightArrow = driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@icon='arrow-right-v']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", rightArrow);

        moveToElement(rightArrow);
        explicitWait(5);
        WebElement ele = driver.findElement(By.xpath("//div[@class='container-loaderfit']//*[@aria-label='Next Entries']/..//div//div/input"));
        int value = Integer.parseInt(ele.getAttribute("max"));
        System.out.println("value" + value);

        for (int i = 0; i < 2; i++) {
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

    public String addInventory(String make, String color, String measure, String location, String catg, String item, String acct, String track, String addAnother) {
        nSN = "AutonSN" + generateRandomCharsNumbers();
        name = "Auto" + generateRandomCharsNumbers();
        System.out.println(name);

        sendKeys(nSNText, nSN, "Entered the 'National stock # (NSN) *' value");
        sendKeys(nameText, name, "Entered the 'Name' value");
        sendKeys(manufacturerText, "XYZ Company", "Entered the 'Manufacturer' value");
        selectDropDown(makeDropDown, makeDropDownOptions, make);
        sendKeys(modelText, "2023", "Entered the 'Model' value");

       selectDropDown(makeDropDown, makeDropDownOptions, make);
      selectDropDown(colorDropDown, colorDropDownOptions, color);

        sendKeys(sizeText, "M", "Entered the 'Size' value");
        sendKeys(minQuanHandText, "10", "Entered the 'Minimum quantity on-hand *' value");
        amountText.clear();
        sendKeys(amountText, "100.00", "Entered the 'Re-order amount *' value");
        explicitWait(8);
        selectDropDown(measureDropDown, measureDropDownOptions, measure);

        try {
            reOrderPackageQty.sendKeys("10");
        } catch (Exception ex) {
            System.out.println("ReOrder Package Qty Field is not displayed");
        }
        // selectDropDown(pkgQtyDropDown,pkgQtyDropDownOptions,pkg);
//        moveToElement(notesText);
//        String length = notesText.getAttribute("maxlength");
//        if (length.equals("255")) {
//            ValidateData("Verify the Length of the text is 255", "True", "True");
//        } else {
//            AtuReports.failResults("Verify the Length of the text is not 255", "", "False", "False");
//
//        }
//        sendKeys(notesText, "Auto Text", "Enter the Notes");
        explicitWait(8);
        selectDropDown(locationDropDown, locationDropDownOptions, location);
        try {
            supplierCode.sendKeys("testcode"); }catch(Exception ex) {
            System.out.println("Supplier code Field is not displayed");
        }

        //sendKeys(vendorText, "vendor", "Entered the 'vendor' value");
        //sendKeys(partNumberText, "789Auto", "Entered the 'Part number' value");
        selectDropDown(categoryDropDown, categoryDropDownOptions, catg);
        explicitWait(6);
        selectDropDown(itemDropDown, itemDropDownOptions, item);
        selectDropDown(gLAccountDropDown, gLAccountOptions, acct);
        sendKeys(priceText, "100", "enter the price");
        keyBoardEvents("TAB");
        explicitWait(3);
        scrollToBottomOfPage();
        if (addAnother.equals("N")) {
            if (track.equals("Y")) {
                moveToElement(serialNumberChb);
                jsClick(serialNumberChb, "Click on 'Track serial numbers' checkbox");
                jsClick(submitButton, "click on Submit button");
            } else {
                jsClick(submitButton, "click on Submit button");
            }

            waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
            ValidateContainsData("Verify the warning toast message", getText(toastMessageContent), "Inventory added successfully!");
        }
        return name;
    }

    /**
     * this method is used to Edit the inventory
     *
     * @param text -Edit
     */
    public void editInventory(String text) {
        explicitWait(8);
        WebElement icon = driver.findElement(By.xpath("(//app-common-server-side-table//app-raul-action//raul-icon//i)[1]"));

        jsClick(icon, "icon");
        explicitWait(2);
        List<WebElement> options = driver.findElements(By.cssSelector("bs-dropdown-container button"));

        String[] expectedColumns = {"Edit", "Quantity On-Hand", "Print barcode"};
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
     * this method is used to edit the inventory data after creation
     */
    public void editInventoryData(String active) {
        explicitWait(5);
        if (active.equals("N")) {
            minQuanHandEditText.clear();
            sendKeys(minQuanHandEditText, "5", "Entered the 'Minimum quantity on-hand *' value");
        } else if (active.equals("Notes")) {
            WebElement ele = driver.findElement(By.xpath("(//app-inventory//app-add-inventory-management-item)[3]//label[contains(text(),'Notes')]/..//div/textarea"));
            ValidateData("Verify the length", ele.getAttribute("maxlength"), "255");
        } else {
            jsClick(activeInvChb, "click on Active inventory checkbox");
        }
        moveToElement(submitEditButton);
        jsClick(submitEditButton, "click on Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        ValidateContainsData("Verify the warning toast message", getText(toastMessageContent), "Inventory updated successfully!");

    }

    public String quantityOnHand(String Track) {
        explicitWait(8);
            ValidateData("Verify the Quantity on hand", fieldValues.get(2).getText(), "0");

        //click on 'onHand'
        click(onHand, "Click on 'OnHand'");
        scrollDown();
        moveToElement(serialNumberText);
        serialNumber = "SN" + generateRandomCharsNumbers();
        String number = serialNumber.substring(2, serialNumber.length());
        System.out.println(number);
        if (Track.equals("Y")) {
            sendKeys(serialNumberText, serialNumber, "entered the serial number value");
            scrollToBottomOfPage();
            moveToElement(receiveButton);
            //click on 'Receive'
            click(receiveButton, "clicked on Receive button");
            waitForLoaderDotsToDisappear();

            waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
            ValidateContainsData("Verify the warning toast message", getText(toastMessageContent), "Success, " + serialNumber + " for" + " " + nSN + " Received");
            explicitWait(9);
            ValidateData("Verify the Quantity on hand", fieldValues.get(2).getText(), "1");

        } else {
            sendKeys(serialNumberText, serialNumber, "entered the serial number value");
            scrollToBottomOfPage();
            moveToElement(receiveButton);
            //click on 'Receive'
            click(receiveButton, "clicked on Receive button");
            //explicitWait(2);
            //ValidateContainsData("Verify the Quantity on hand", number, fieldValues.get(2).getText());
            waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
            ValidateContainsData("Verify the warning toast message","Success, " + number + " for" + " " + nSN + " Received",getText(toastMessageContent));

        }
        click(closeButton, "click on Close button");
        explicitWait(6);

        return serialNumber;

    }

    public void SubmitAnother() {
        jsClick(submitAnotherButton, "click on Submit and add another button");
    }

    public void SubmitButton() {
        explicitWait(4);
        jsClick(submitEditButton, "click on Edit -Submit  button");
    }

    public void CancelButton() {
        jsClick(cancelEditButton, "click on cancel Edit button");
    }

    public void VerifyInventoryData(String inv) {
        sleep();
        if (inv.equals("Y")) {
            moveToElement(activeInvChb);
            ValidateData("Verify the active inventory checkbox", String.valueOf(activeInvChb.isEnabled()), "True");
            jsClick(activeInvChb, "Click on Active Inventory Checkbox");
            ValidateData("Verify the Track Number", String.valueOf(trackSerialChb.isEnabled()), "True");
            jsClick(trackSerialChb, "Click on Track Number Checkbox");
        }
        if (inv.equals("N")) {
            ValidateData("Verify the active inventory checkbox", String.valueOf(activeInvChb.isEnabled()), "False");
            ValidateData("Verify the Track Number", String.valueOf(trackSerialChb.isEnabled()), "False");

        }

    }

    /**
     * this method is used to update/move the quantity for Non Serialized items
     *
     * @param nSN
     */
    public void VerifyMoveQuantity(String nSN) {
        WebElement lnk1 = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-accordion-item-title)[1]"));
        WebElement lnk1Text = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-accordion-item-title)[1]/..//div"));
       WebElement lnk2Text = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-accordion-item-title)[2]/..//div"));
        WebElement rcvdBtn = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//*[text()=' Receive ']/../..//button)[1]"));

        explicitWait(3);
        String lnkText = lnk1Text.getText();
        explicitWait(5);
        ValidateData("Verify the Quantity On Hand", lnkText, "0 on-hand");
        jsClick(lnk1, "click on Location 1");
        explicitWait(3);
        WebElement qty1 = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-input//div//input)[2]"));

        sendKeys(qty1, "5", "enter the value");
        explicitWait(3);
        jsClick(rcvdBtn, "Click on Received Button");
        explicitWait(20);
        lnk1Text = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-accordion-item-title)[1]/..//div"));
        lnkText = lnk1Text.getText();
        ValidateData("Verify the Quantity On Hand", lnkText, "5 on-hand");
        explicitWait(5);
        lnk1 = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-accordion-item-title)[1]"));
        jsClick(lnk1, "click on Location 1");
        explicitWait(5);
        WebElement moveQty1 = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-input//div//input)[3]"));
        explicitWait(8);
        moveQty1.clear();
        sendKeys(moveQty1, "6", "Entered the Move out greater than initial");

        WebElement locationDropDown = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//*[contains(text(),'Move to location *')]/..//button)[1]"));
        List<WebElement> locationDropDownOptions = driver.findElements(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//*[contains(text(),'Move to location *')]/..//raul-option/div)[1]"));
        selectDropDown(locationDropDown, locationDropDownOptions, "WH1");
        WebElement moveBtn = driver.findElement(By.xpath("//app-inventory-panels//app-on-hand-amount//raul-aside-body//*[text()=' Move ']/../..//button"));
        jsClick(moveBtn, "Click on Move Button");
        verifyToastMessage("Move quantity cannot be greater than the quantity already in hand!");

            explicitWait(5);
        explicitWait(5);
        moveQty1.clear();
        sendKeys(moveQty1, "4", "Entered the Move out lesser than initial");
        selectDropDown(locationDropDown, locationDropDownOptions, "WH1");
        jsClick(moveBtn, "Click on Move Button");

        verifyToastMessage("Success,");
        explicitWait(5);
        lnk2Text = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-accordion-item-title)[2]/..//div"));
        String lnText = lnk2Text.getText();

        lnk1Text = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-accordion-item-title)[1]/..//div"));
        lnkText = lnk1Text.getText();
            ValidateData("Verify the Quantity On Hand", lnkText, "1 on-hand");
        ValidateData("Verify the Quantity On Hand", lnText, "4 on-hand");
        ValidateData("Verify the Quantity on hand", fieldValues.get(2).getText(), "5");

    }

    public void VerifySerializeMoveQuantity(String option) {
        WebElement lnk1 = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-accordion-item-title)[1]"));
        WebElement lnk1Text = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-accordion-item-title)[1]/..//div"));
        WebElement lnk2Text = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-accordion-item-title)[2]/..//div"));
        WebElement rcvdBtn = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//*[text()=' Receive ']/../..//button)[1]"));

        explicitWait(3);
        String lnkText = lnk1Text.getText();
        String location2 = lnk2Text.getText();
        explicitWait(5);
        ValidateData("Verify the Quantity On Hand -Location 1", lnkText, "0 on-hand");
        ValidateData("Verify the Quantity On Hand- Location 2", location2, "0 on-hand");
        jsClick(lnk1, "click on Location 1");
        explicitWait(5);
        WebElement serialNumber = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-input//div//input[@placeholder='Serial number'])[1]"));
        moveToElement(serialNumber);
        String sNo = "SN" + generateRandomCharsNumbers();
        explicitWait(2);
        sendKeys(serialNumber, sNo, "entered the serial number");
     /*   WebElement conditionDropDowns = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-select[@label='Condition *']/..//button)[1]"));
        List<WebElement> conditionDropDownOptions = driver.findElements(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-select[@label='Condition *'])[1]/..//raul-option//div/div"));
            scrollDown();
        selectDropDown(conditionDropDowns, conditionDropDownOptions, option);*/
        jsClick(rcvdBtn, "Click on Received Button");
        explicitWait(10);
        lnk1Text = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-accordion-item-title)[1]/..//div"));
        lnkText = lnk1Text.getText();
        ValidateData("Verify the Quantity On Hand", lnkText, "1 on-hand");
        explicitWait(5);

        lnk1 = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-accordion-item-title)[1]"));
        jsClick(lnk1, "click on Location 1");
        WebElement serialNoDropDown = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//*[contains(text(),'Select a serial number *')]/..//button)[1]"));
        List<WebElement> serialNoDropDownOptions = driver.findElements(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//*[contains(text(),'Select a serial number *')]/..//raul-option/div)[1]"));

        selectDropDown(serialNoDropDown, serialNoDropDownOptions, sNo);

        explicitWait(5);
        WebElement moveToLocationDropDown = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//*[contains(text(),'Move to location *')]/..//button)[1]"));
        List<WebElement> moveToLocationDropDownOptions = driver.findElements(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//*[contains(text(),'Move to location *')]/..//raul-option/div)[1]"));
        selectDropDown(moveToLocationDropDown, moveToLocationDropDownOptions, "WH1");

        explicitWait(5);
        scrollDown();
        WebElement conditionDropDown = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-select[@label='Condition *']/..//button)[2]"));
        List<WebElement> conditionsDropDownOptions = driver.findElements(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-select[@label='Condition *'])[2]/..//raul-option//div/div"));
       selectDropDown(conditionDropDown, conditionsDropDownOptions, option);

        WebElement saveBtn = driver.findElement(By.xpath("//app-inventory-panels//app-on-hand-amount//raul-aside-body//*[text()=' Save ']/../..//button"));
       moveToElement(saveBtn);
       scrollDown();
        jsClick(saveBtn, "Click on Save Button");
        explicitWait(15);
         lnk2Text = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-accordion-item-title)[2]/..//div"));
        String lnText = lnk2Text.getText();

        lnk1Text = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-accordion-item-title)[1]/..//div"));
        lnkText = lnk1Text.getText();

        if (option.equals("Serviceable")) {
            ValidateData("Verify the Quantity On Hand", lnkText, "0 on-hand");
            ValidateData("Verify the Quantity On Hand", lnText, "1 on-hand");
            ValidateData("Verify the Quantity on hand", fieldValues.get(2).getText(), "1");
        } else if (option.equals("Non-Repairable") || option.equals("Unserviceable")) {
            ValidateData("Verify the Quantity On Hand", lnkText, "0 on-hand");
            ValidateData("Verify the Quantity On Hand", lnText, "0 on-hand");
            ValidateData("Verify the Quantity on hand", fieldValues.get(2).getText(), "0");
        }
    }

    public String generateNsnValue() {
        nSN = "EditNSN" + generateRandomCharsNumbers();
        return nSN;
    }

    public void clickOnEditInventory() {
        explicitWait(5);

        jsClick(editIconRow1, " ");
        explicitWait(3);
        for (WebElement ele : editOptions) {
            if (ele.getText().equals("Edit")) {
                ele.click();
                explicitWait(8);
                break;
            }
        }
    }

    public String[] editInventoryItemFields(String nSN) {

        waitForPageLoad();
        name = "Edit" + generateRandomCharsNumbers();
        String[] element = {name, "Edit EDC Company", "Whirlpool", "MD 2023", "White", "Large", "7",
                "200", "Pack", "Edit Inventory", "WH1", "Edit Vendor", "Edit1001", "Edit Inventory desc",
                "Building exterior", "Deck", "5150.000 - Advertising", "300.00","1"};


        System.out.println(nSN + "nSN");
        String name = element[0];
        String manufacturer = element[1];
        String makeDropDownValue = element[2];
        String Model = element[3];
        String colorOption = element[4];
        String size = element[5];
        String minQty = element[6];
        String reorderAmount = element[7];
        String measureOption = element[8];
        String notes = element[9];
        String locationOption = element[10];
        String vendor = element[11];
        String part = element[12];
        String descValue = element[13];
        String categoryOption = element[14];
        String itemOption = element[15];
        String glAccountValue = element[16];
        String price = element[17];
        String reOrderPkgQty = element[18];

        nSNEditText.click();
        String nSNEditTextBefore = nSNEditText.getAttribute("value");

        System.out.println("nSNTextBeforeEdit" + nSNEditTextBefore);
        nSNEditText.clear();
        sendKeys(nSNEditText, nSN, "Edited NSN Field");
        explicitWait(2);

        nameEditText.clear();
        sendKeys(nameEditText, name, "Edited Name Field");
        explicitWait(2);

        manufacturerEditText.clear();
        sendKeys(manufacturerEditText, manufacturer, "Edited Manufacturer Field");
        explicitWait(2);

        selectDropDown(makeEditDropDown, makeEditDropDownOptions, makeDropDownValue);
        explicitWait(2);

        modelEditText.clear();
        sendKeys(modelEditText, Model, "Edited Model Field");
        explicitWait(2);

        selectDropDown(colorEditDropDown, colorEditDropDownOptions, colorOption);
        explicitWait(2);

        sizeEditText.clear();
        sendKeys(sizeEditText, size, "Edited Size Field");
        explicitWait(2);

        minQuanHandEditText.clear();
        sendKeys(minQuanHandEditText, minQty, "Edited Minimum Quantity on Hand Field");
        explicitWait(2);

        amountEditText.clear();
        sendKeys(amountEditText, reorderAmount, "Edited Reorder Amount Field");
        explicitWait(2);

        selectDropDown(measureEditDropDown, measureEditDropDownOptions, measureOption);
        explicitWait(2);

//        editReOrderQty.clear();
//        sendKeys(editReOrderQty, reOrderPkgQty, "Edited reOrder Field");
//        explicitWait(2);

        notesEditText.clear();
        sendKeys(notesEditText, notes, "Edited Notes Field");
        explicitWait(2);

        selectDropDown(locationEditDropDown, locationEditDropDownOptions, locationOption);
        explicitWait(2);

        vendorEditText.clear();
        sendKeys(vendorEditText, vendor, "Edited Vendor Field");
        explicitWait(2);

        partNumberEditText.clear();
        sendKeys(partNumberEditText, part, "Edited PartNumber Field");
        explicitWait(2);

        descEditText.clear();
        sendKeys(descEditText, descValue, "Edited Description Field");
        explicitWait(2);

//        selectDropDown(categoryEditDropDown, categoryEditDropDownOptions, categoryOption);
//        explicitWait(2);
//
//        selectDropDown(itemEditDropDown, itemEditDropDownOptions, itemOption);
//        explicitWait(2);

        selectDropDown(gLAccountEditDropDown, gLAccountEditOptions, glAccountValue);
        explicitWait(2);

        priceEditText.clear();
        sendKeys(priceEditText, price, "Edited Price Field");
        explicitWait(2);

        moveToElement(submitEditButton);
        jsClick(submitEditButton, "click on Submit button");
        waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
        ValidateContainsData("Verify the warning toast message", getText(toastMessageContent), "Inventory updated successfully!");

        return element;

    }

    public void validateChangesUpdated(String nSN, String[] inventoryDetailList) {

        List<String> invList = Arrays.asList(inventoryDetailList);
        String nSNValue = nSN;
        String name = invList.get(0);
        String manufacturer = invList.get(1);
        String makeDropDownValue = invList.get(2);
        String Model = invList.get(3);
        String colorOption = invList.get(4);
        String size = invList.get(5);
        String minQty = invList.get(6);
        String reorderAmount = invList.get(7);
        String measureOption = invList.get(8);
        String notes = invList.get(9);
        String locationOption = invList.get(10);
        String vendor = invList.get(11);
        String part = invList.get(12);
        String descValue = invList.get(13);
        String categoryOption = invList.get(14);
        String itemOption = invList.get(15);
        String glAccountValue = invList.get(16);
        String price = invList.get(17);
        String reOrderQty = invList.get(18);
        System.out.println(makeEditDropDown.getText() + "makeEditdropdwn");
        ValidateData("Verify nSN Value changes saved", nSNValue, nSNEditText.getAttribute("value"));
        ValidateData("Verify name Value changes saved", name, nameEditText.getAttribute("value"));
        ValidateData("Verify manufacturer Value changes saved", manufacturer, manufacturerEditText.getAttribute("value"));
        ValidateData("Verify makeDropDownValue changes saved", makeDropDownValue, makeEditDropDown.getText());
        ValidateData("Verify Model Value changes saved", Model, modelEditText.getAttribute("value"));
        ValidateData("Verify colorOption Value changes saved", colorOption, colorEditDropDown.getText());
        ValidateData("Verify size Value changes saved", size, sizeEditText.getAttribute("value"));
        ValidateData("Verify minQty Value changes saved", minQty, minQuanHandEditText.getAttribute("value"));
        ValidateData("Verify reorderAmount Value changes saved", reorderAmount, amountEditText.getAttribute("value"));
        ValidateData("Verify measureOption Value changes saved", measureOption, measureEditDropDown.getText());
        // ValidateData("Verify reOrder Package Qty field value changes saved",reOrderQty , editReOrderQty.getAttribute("value"));
        ValidateData("Verify notes Value changes saved", notes, notesEditText.getAttribute("value"));
        ValidateData("Verify locationOption Value changes saved", locationOption, locationEditDropDown.getText());
        ValidateData("Verify vendor Value changes saved", vendor, vendorEditText.getAttribute("value"));
        ValidateData("Verify part Value changes saved", part, partNumberEditText.getAttribute("value"));
        ValidateData("Verify descValue changes saved", descValue, descEditText.getAttribute("value"));
//        ValidateData("Verify categoryOption Value changes saved", categoryOption, categoryEditDropDown.getText());
//        ValidateData("Verify itemOption Value changes saved", itemOption, itemEditDropDown.getText());
        ValidateData("Verify glAccountValue changes saved", glAccountValue, gLAccountEditDropDown.getText());
        ValidateData("Verify price Value changes saved", price, priceEditText.getAttribute("value"));
        explicitWait(5);
    }

    public void sortByColumnName(String columnName, String columnNumber) {

        List<WebElement> elementList = driver.findElements(By.xpath("//raul-simple-table/table//tbody/tr/td[" + columnNumber + "]/div"));
        List<String> unsortedList = elementList.stream().map(s -> s.getText()).collect(Collectors.toList());
        List<String> afterSortAscending1 = unsortedList.stream().sorted().collect(Collectors.toList());

        driver.findElement(By.xpath("//raul-simple-table/table/thead/tr/th[" + columnNumber + "] //raul-grid-sorter //button/span[1]")).click();
        explicitWait(5);
        List<WebElement> elementList2 = driver.findElements(By.xpath("//raul-simple-table/table//tbody/tr/td[" + columnNumber + "]/div"));
        List<String> afterSortingAscending2 = elementList2.stream().map(s -> s.getText()).collect(Collectors.toList());
        System.out.println(afterSortAscending1);
        System.out.println(afterSortingAscending2);

       isListAscending(elementList2);
       // ValidateData("Inventory table column name " + columnName + " sorted in ascending order", "true", Boolean.toString(value));
/*
        List<String> afterSortDescending1 = unsortedList.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());

        driver.findElement(By.xpath("//raul-simple-table/table/thead/tr/th[" + columnNumber + "] //raul-grid-sorter //button/span[2]")).click();
        explicitWait(8);
        List<WebElement> elementList3 = driver.findElements(By.xpath("//raul-simple-table/table//tbody/tr/td[" + columnNumber + "]/div"));
        List<String> afterSortDescending2 = elementList3.stream().map(s -> s.getText()).collect(Collectors.toList());


        boolean value1 = afterSortDescending1.equals(afterSortDescending2);
        ValidateData("Inventory table column name " + columnName + " sorted in descending order", "true", Boolean.toString(value1));
        explicitWait(4);*/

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

    public void validateTable(String LogMessage) {


        for (int i = 0; i < tablegrid.size()-1; i++) {

            if((tablegrid.get(i).getText()).contains("Category")){
                click(categoryAsc,"sort");
                isListAscending(categoryTableAccess);
                System.out.println("Verified");
            }break;
        }

        for (int i = 0; i < tablegrid.size()-1; i++) {

            if((tablegrid.get(i).getText()).contains("Status")){
                click(statusAsc,"sort");
                isListAscending(statusTableAccess);
                System.out.println("Verified");
            }break;
        }
        for (int i = 0; i < tablegrid.size()-1; i++) {

            if ((tablegrid.get(i).getText()).contains("Low Stock")) {
                click(stockAsc, "sort");
                isListAscending(lowStockTableAccess);
                System.out.println("Verified");
            }break;
        }
        for (int i = 0; i < tablegrid.size()-1; i++) {
            if ((tablegrid.get(i).getText()).contains("On Hand")) {
                click(quantityAsc, "sort");
                isListAscending(onHandTableAccess);
                System.out.println("Verified");
            }break;
        }
        for (int i = 0; i < tablegrid.size()-1; i++) {
            if((tablegrid.get(i).getText()).contains("Serial")){
                click(serialAsc,"sort");
                isListAscending(serialTableAccess);
                System.out.println("Verified");
            }break;
        }


        softAssert.assertAll();
    }

    public String VerifyField(int row,int colNo)
    {
        WebElement ele = driver.findElement(By.cssSelector("div.container-loaderfit raul-simple-table table tbody tr:nth-child(" + row + ") td:nth-child(" + colNo + ")"));
        return ele.getText();
    }

    public void fieldValues()
    {
        WebElement ele= driver.findElement(By.xpath("//*[@name='quantityOnHand']"));
        explicitWait(5);

        System.out.println(ele.getDomAttribute("innerHTML"));
        explicitWait(2);

    }

    public void VerifySerialize(String option) {
        WebElement lnk1 = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-accordion-item-title)[1]"));
        WebElement lnk1Text = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-accordion-item-title)[1]/..//div"));
        WebElement lnk2Text = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-accordion-item-title)[2]/..//div"));
        WebElement rcvdBtn = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//*[text()=' Receive ']/../..//button)[1]"));

        explicitWait(3);
        String lnkText = lnk1Text.getText();
        String location2 = lnk2Text.getText();
        explicitWait(5);
        ValidateData("Verify the Quantity On Hand -Location 1", lnkText, "0 on-hand");
        ValidateData("Verify the Quantity On Hand- Location 2", location2, "0 on-hand");
        jsClick(lnk1, "click on Location 1");
        explicitWait(5);
        WebElement serialNumber = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-input//div//input[@placeholder='Serial number'])[1]"));
        moveToElement(serialNumber);
        String sNo = "SN" + generateRandomCharsNumbers();
        explicitWait(2);
        sendKeys(serialNumber, sNo, "entered the serial number");
        WebElement conditionDropDowns = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-select[@label='Condition *']/..//button)[1]"));
        List<WebElement> conditionDropDownOptions = driver.findElements(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-select[@label='Condition *'])[1]/..//raul-option//div/div"));
        scrollDown();
        selectDropDown(conditionDropDowns, conditionDropDownOptions, option);
        jsClick(rcvdBtn, "Click on Received Button");
        explicitWait(10);
        lnk1Text = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-accordion-item-title)[1]/..//div"));
        lnkText = lnk1Text.getText();
        explicitWait(5);

        lnk1 = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-accordion-item-title)[1]"));
        jsClick(lnk1, "click on Location 1");
        WebElement serialNoDropDown = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//*[contains(text(),'Select a serial number *')]/..//button)[1]"));
        List<WebElement> serialNoDropDownOptions = driver.findElements(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//*[contains(text(),'Select a serial number *')]/..//raul-option/div)[1]"));

        selectDropDown(serialNoDropDown, serialNoDropDownOptions, sNo);

        explicitWait(5);
        WebElement moveToLocationDropDown = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//*[contains(text(),'Move to location *')]/..//button)[1]"));
        List<WebElement> moveToLocationDropDownOptions = driver.findElements(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//*[contains(text(),'Move to location *')]/..//raul-option/div)[1]"));
        selectDropDown(moveToLocationDropDown, moveToLocationDropDownOptions, "WH1");

        explicitWait(5);

        WebElement conditionDropDown = driver.findElement(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-select[@label='Condition *']/..//button)[2]"));
        List<WebElement> conditionsDropDownOptions = driver.findElements(By.xpath("(//app-inventory-panels//app-on-hand-amount//raul-aside-body//raul-select[@label='Condition *'])[2]/..//raul-option//div/div"));
        scrollDown();
        scrollDown();
        selectDropDown(conditionDropDown, conditionsDropDownOptions, option);

        WebElement saveBtn = driver.findElement(By.xpath("//app-inventory-panels//app-on-hand-amount//raul-aside-body//*[text()=' Save ']/../..//button"));
        jsClick(saveBtn, "Click on Save Button");
    }

    public void makeInventoryDefaultPage() {
        waitForPageElement(invDropdownToggle, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for drop down toggle to appear");
        moveToElement(invDropdownToggle);
        click(invDropdownToggle, "Clicked");
        explicitWait(3);
        jsClick(makeInvDefaultPage, "Clicked");

    }

    public String verifyTitle() {
        String invTitle = driver.getTitle();
        return invTitle;
    }
    public void validateDefaultPage() {
        String expectedPageTitle = "Inventory";
        ValidateData("Validate Inventory Title", expectedPageTitle, verifyTitle());
    }

    public String[] EnterInventoryData()
    {
        String make = selectFirstDropDownValue(makeDropDown,makeDropDownOptions,makeDropDownOptions.get(0).getText(),0);
        String color = selectFirstDropDownValue(colorDropDown,colorDropDownOptions,colorDropDownOptions.get(0).getText(),1);
        String measure=selectFirstDropDownValue(measureDropDown,measureDropDownOptions,measureDropDownOptions.get(0).getText(),1);
        String location= selectFirstDropDownValue(locationDropDown, locationDropDownOptions, measureDropDownOptions.get(0).getText(),1);
        String catg=selectFirstDropDownValue(categoryDropDown, categoryDropDownOptions, categoryDropDownOptions.get(0).getText(),1);
        explicitWait(6);
        String  item=selectFirstDropDownValue(itemDropDown, itemDropDownOptions, itemDropDownOptions.get(0).getText(),1);
        String acct=selectFirstDropDownValue(gLAccountDropDown, gLAccountOptions, gLAccountOptions.get(0).getText(),1);

        String invData[]={make,color,measure,location,catg,item,acct};
        return invData;
    }

    public String[] addInventory_Prod(String make, String color, String measure, String location, String catg, String item, String acct, String track, String addAnother) {
        nSN = "AutonSN" + generateRandomCharsNumbers();
        name = "Auto" + generateRandomCharsNumbers();
        System.out.println(name);

        waitForLoaderDotsToDisappear();
        explicitWait(3);
        sendKeys(nSNText, nSN, "Entered the 'National stock # (NSN) *' value");
        sendKeys(nameText, name, "Entered the 'Name' value");
        sendKeys(manufacturerText, "XYZ Company", "Entered the 'Manufacturer' value");

        sendKeys(modelText, "2023", "Entered the 'Model' value");


        sendKeys(sizeText, "M", "Entered the 'Size' value");
        sendKeys(minQuanHandText, "10", "Entered the 'Minimum quantity on-hand *' value");
        amountText.clear();
        sendKeys(amountText, "100.00", "Entered the 'Re-order amount *' value");
        explicitWait(8);
        String[] invData=EnterInventoryData();
        try {
            reOrderPackageQty.sendKeys("10");
        } catch (Exception ex) {
            System.out.println("ReOrder Package Qty Field is not displayed");
        }

        explicitWait(8);
        try {
            supplierCode.sendKeys("testcode"); }catch(Exception ex) {
            System.out.println("Supplier code Field is not displayed");
        }
        moveToElement(priceText);
        sendKeys(priceText, "100", "enter the price");
        keyBoardEvents("TAB");
        explicitWait(3);
        scrollToBottomOfPage();
        if (addAnother.equals("N")) {
            if (track.equals("Y")) {
                moveToElement(serialNumberChb);
                jsClick(serialNumberChb, "Click on 'Track serial numbers' checkbox");
                jsClick(submitButton, "click on Submit button");
            } else {
                jsClick(submitButton, "click on Submit button");
            }

            waitForPageElement(toastMessageContent, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "column header");
            ValidateContainsData("Verify the warning toast message", getText(toastMessageContent), "Inventory added successfully!");
        }
        String[] invDataInfo={name,invData[0],invData[1],invData[2],invData[3],invData[4],invData[5],invData[6]};
        return invDataInfo;
    }

    /**
     * Verifies inventory items are present and logs status counts.
     */
    public void verifyAllInventoryItemsDisplayed() {
        List<WebElement> allRows = this.statusTableAccess;

        if (allRows == null || allRows.isEmpty()) {
            BasePage.ValidateData("Verify all inventory items are displayed", "true", "false");
            return;
        }

        Map<String, Integer> statusCounts = new HashMap<>();

        for (WebElement statusCell : allRows) {
            String status = statusCell.getText().trim();
            statusCounts.put(status, statusCounts.getOrDefault(status, 0) + 1);
        }

        for (Map.Entry<String, Integer> entry : statusCounts.entrySet()) {
            System.out.println("Status: " + entry.getKey() + ", Count: " + entry.getValue());
        }

        if (!statusCounts.isEmpty()) {
            BasePage.ValidateData("Verify all inventory items are displayed", "true", "true");
        } else {
            BasePage.ValidateData("Verify all inventory items are displayed", "true", "false");
        }
    }

    /**
     * Validates Low Stock column against the expected value.
     *
     * @param expectedValue expected Low Stock value for all cells
     */
    public void verifyLowStockColumn(String expectedValue) {
        boolean allMatch = true;

        for (WebElement cell : lowStockTableAccess) {
            String actualValue = cell.getText().trim();
            System.out.println("Low Stock value found: " + actualValue);

            if (!actualValue.equalsIgnoreCase(expectedValue)) {
                allMatch = false;
                BasePage.ValidateData("Verify Low Stock value", expectedValue, actualValue);
            }
        }

        if (allMatch) {
            BasePage.ValidateData("Verify all Low Stock values are " + expectedValue, "true", "true");
        } else {
            BasePage.ValidateData("Verify all Low Stock values are " + expectedValue, "true", "false");
        }
    }

    /**
     * Ensures all status cells match the expected status.
     *
     * @param expectedStatus expected status value for all cells
     */
    public void verifyAllStatuses(String expectedStatus) {
        boolean allMatch = true;

        for (WebElement statusCell : statusTableAccess) {
            String actualStatus = statusCell.getText().trim();
            System.out.println("Status found: " + actualStatus);

            if (!actualStatus.equalsIgnoreCase(expectedStatus)) {
                allMatch = false;
                BasePage.ValidateData("Verify SR status", expectedStatus, actualStatus);
            }
        }

        if (allMatch) {
            BasePage.ValidateData("Verify all SR statuses are " + expectedStatus, "true", "true");
        } else {
            BasePage.ValidateData("Verify all SR statuses are " + expectedStatus, "true", "false");
        }
    }

    /* Fetches all NSN values displayed on the page and returns them as a List<String>*/

    public List<String> getAllNSNValues() {
        List<String> nsnList = new ArrayList<>();
        for (WebElement cellDiv : invNSNNumbers) {
            String text = cellDiv.getText().trim();
            nsnList.add(text);
            System.out.println("NSN (getText): [" + text + "]");

        }
        return nsnList;
    }

    /*this method validates all the NSN numbers are in ascending order or not */

    public boolean validateNSNOrder() {
        List<String> nsnList = getAllNSNValues();
        boolean alphaPhaseStarted = false;
        String prevAlpha = null;

        for (String current : nsnList) {
            current = current.trim();
            boolean currIsNumeric = current.matches("\\d+");

            // Once alpha starts, no numbers allowed
            if (alphaPhaseStarted && currIsNumeric) return false;

            if (!currIsNumeric) {
                if (prevAlpha != null) {
                    boolean prevAuto = prevAlpha.matches("(?i)^autonsn\\d+$");
                    boolean currAuto = current.matches("(?i)^autonsn\\d+$");
                    if (prevAuto && currAuto) {
                        long p = Long.parseLong(prevAlpha.replaceAll("(?i)^autonsn", ""));
                        long c = Long.parseLong(current.replaceAll("(?i)^autonsn", ""));
                        if (c < p) return false;
                    } else {
                        if (current.compareToIgnoreCase(prevAlpha) < 0) return false;
                    }
                }
                prevAlpha = current;
                alphaPhaseStarted = true;
            }
        }
        return true;
    }

    /*this method is used to get the first column text of first row in Inventory Page*/

    public String getFirstRowFirstColumnText() {

        WebElement firstRow = invNSNNumbers.get(0);
        return firstRow.getText().trim();
    }

     /*this method is used to Validate the Inventory NSN number are in ascending order or not,
     Title Count,  Default Page size value, current Page number and
    the collecting the Inspection numbers and returning the values */


    public Map<String, Object> validateInventoryPage() {

        boolean ascending = validateNSNOrder();
        ValidateContainsData("NSN numbers are in ascending order","true", String.valueOf(ascending));

        String inventoryTotalTitleCount = inventoryPageTitleCount.getText().trim();
        String totalTitleCount = inventoryTotalTitleCount.replaceAll("\\D+", "");

        List<String> NSNnumbers = getAllNSNValues();
        System.out.println("NSNnumbers: " + NSNnumbers);
        ValidateContainsData("Default NSNnumbers", "10", String.valueOf(NSNnumbers.size()));

        validateDefaultPageSize(pageSizeDropdown);
        validateCurrentPageNumber(inventoryTableNxtEntryPagingInput);

        Map<String, Object> result = new HashMap<>();
        result.put("totalTitleCount", totalTitleCount);
        result.put("NSNnumbers", NSNnumbers);

        return result;
    }

    /*this method is used to sort the columns in the Inventory Page using Index*/

    public void clickSortButtonByIndex(int sortingIndex){

        int zeroBasedIndex = sortingIndex - 1;
        int columnIndex = zeroBasedIndex / 2;
        WebElement sortButton = inventoryPageAscenAndDesecenBtns.get(zeroBasedIndex);
        WebElement header = tablegrid.get(columnIndex);
        WebElement directionElement = inventoryPageAscenAndDesecenBtnsDirection.get(columnIndex);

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


}


