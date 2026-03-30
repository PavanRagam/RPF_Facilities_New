package com.rp.facilities.pages;

import com.rp.facilities.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.Arrays;
import java.util.List;

public class TopMenu extends BasePage {

    @FindBy(css = "div h1.r-heading-xl")
    public WebElement pageHeader;
    @FindBy(css = "omnibar-select[placeholder='Select an option']")
    public WebElement propertyList;
    @FindBy(css = "omnibar-select input[placeholder='Search']")
    public WebElement propertySearchBox;
    @FindBy(css = "omnibar-option.o-option:not([class*='o-option--group'])")
    public WebElement propertySearchOption;
    @FindBy(css = "div.o-select button")
    public WebElement propertySelectDropDown;
    @FindBy(css = "div.o-select omnibar-option div.o-option__text")
    public List<WebElement> propertiesList;
    @FindBy(css = "div[title='App Switcher']")
    public WebElement appSwitcherIcon;
    @FindBy(css = "a[title='Setup']")
    public WebElement setupIcon;
    @FindBy(xpath = "//*[@class='o-scope__product']")
    public WebElement productName;

    @FindBy(xpath ="//raul-aside-title[text()='Select Property']")
    public WebElement propertyAside;

    @FindBy(xpath ="//p[text()=' item selected ']//span/../..//raul-icon/i")
    public WebElement deselectItem;

    @FindBy(xpath = "//raul-simple-table//a/..//input")
    public List<WebElement> propertiesListChb;

    @FindBy(xpath = "//raul-simple-table//a")
    public List<WebElement> centralPropertiesList;

    @FindBy(xpath ="(//raul-aside-footer//raul-aside-actions//raul-button//span[text()=' Cancel '])[1]/../..//button")
    public WebElement facilitiesCenterCancelBtn;

    @FindBy(xpath ="(//raul-aside-footer//raul-aside-actions//raul-button//span[text()=' OK '])[1]/../..//button")
    public WebElement okBtn;

    @FindBy(xpath = "//omnibar-icon//following-sibling::input")
    public WebElement omnibarSearchBox;

    public void selectPropertyFromPropertySelectorFromScript(String propertyName) {

        explicitWait(2);

        //waitForPageElement(setupIcon,"WAIT_FOR_ELEMENT_TO_BE_DISPLAYED","Wait for element to be display");
        waitForPageElement(appSwitcherIcon, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "Wait for element to be display");
        click(propertySelectDropDown, "click on property selector dropdown");
        explicitWait(2);
        sendKeys(omnibarSearchBox, propertyName, "Enter the property name in the search box");
        explicitWait(2);
        for (WebElement property : propertiesList) {
            if (getText(property).contains(propertyName)) {
                click(property, " "+propertyName+" property");
                break;
            }
        }
        explicitWait(2);
    }
    public void selectPropertyFromMultipleProperties(String propertyName) {

        explicitWait(2);

        waitForPageElement(propertyAside, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "Wait for element to be display");

       try {
           deselectItem.click();
       }
       catch (Exception e)
       {}
        explicitWait(1);
        selectMaxRowsPerPage("(//app-root//raul-paging-bar//select)[1]");
        explicitWait(1);
        WebElement ele=driver.findElement(By.xpath("//*[@id='propertyMultiSelect']//a[text()='"+propertyName+"']/..//raul-checkbox//input[@type='checkbox']"));
        moveToElement(ele);
       jsClick(ele,"select the "+propertyName+" from the Multiple Properties");

        explicitWait(1);
        scrollToBottomOfPage();
        jsClick(okBtn,"Click on OK button in the Multiple Properties Aside Poop up");

        explicitWait(3);
    }

    public void selectAllProperties() {
        explicitWait(2);

        for (WebElement property : propertiesListChb) {
            jsClick(property, "click on property");

        }

    }

    /**
     * Selects all properties except the specified property.
     *
     * @param propertyToExclude the property name that should NOT be selected
     */
    public void selectAllPropertiesExcept(String propertyToExclude) {
        explicitWait(2);
        selectMaxRowsPerPage("(//app-root//raul-paging-bar//select)[1]");
        List<WebElement> propertyLinks = driver.findElements(
                By.xpath("//table//tbody//tr//a")
        );

        for (WebElement propertyLink : propertyLinks) {
            String propertyName = propertyLink.getText().trim();

            if (propertyName.equalsIgnoreCase(propertyToExclude)) {
                continue;
            }
            try {
                WebElement checkbox = driver.findElement(
                        By.xpath("//table//tbody//tr[.//a[normalize-space(text())='" + propertyName + "']]//input[@type='checkbox']"));
                moveToElement(checkbox);
                jsClick(checkbox, "Select the " + propertyName + " from the Multiple Properties");

            } catch (Exception e) {
                System.out.println("Unable to select property: " + propertyName);
            }
        }
    }

    public void selectTwoPropertiesFromMultipleProperites(){
        explicitWait(3);

        int count = 0;
        for (WebElement property : propertiesListChb) {
            jsClick(property, "click on two properties");
            count++;
            if (count == 2) {
                break;
            }
        }
        explicitWait(5);
        scrollToBottomOfPage();
        click(okBtn,"Click on OK button in the Multiple Properties Aside Poop up");
        explicitWait(3);
    }

    public void selectTwoSpecificPropertiesFromMultipleProperties(String propertyName1, String propertyName2) {
        explicitWait(2);
        waitForPageElement(propertyAside, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "Wait for element to be displayed");
        selectMaxRowsPerPage("(//app-root//raul-paging-bar//select)[1]");
        explicitWait(2);
        List<String> targetProperties = Arrays.asList(propertyName1, propertyName2);

        for (String propertyName : targetProperties) {
            try {
                WebElement ele = driver.findElement(By.xpath("//table//tbody//tr[.//a[normalize-space(text())='"+propertyName+"']]//input[@type='checkbox']"));
                System.out.println("webelement "+ele);
                moveToElement(ele);
                jsClick(ele, "Select the " + propertyName + " from the Multiple Properties");
            } catch (NoSuchElementException e) {
                throw new RuntimeException("Property not found: " + propertyName);
            }
        }
        explicitWait(1);
        scrollToBottomOfPage();
        click(okBtn, "Click on OK button in the Multiple Properties Aside Popup");
        explicitWait(1);
    }
}
