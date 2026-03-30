package com.rp.facilities.pages;

import com.rp.facilities.base.BasePage;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.tracing.opentelemetry.SeleniumSpanExporter;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.List;

public class LeftMenu extends BasePage {

    SoftAssert softAssert = new SoftAssert();

    @FindBy(css = "a[title='Dashboard']")
    public WebElement dashboardIcon;
    @FindBy(css = "a[title='Calendar']")
    public WebElement calendarIcon;
    @FindBy(css = "a[title='Service Requests']")
    public WebElement serviceRequestsIcon;
    @FindBy(css = "a[title='Make Ready Board']")
    public WebElement makeReadyBoardIcon;
    @FindBy(css = "a[title='Consumption Log']")
    public WebElement consumptionLogIcon;
    @FindBy(css = "a[title='Assets']")
    public WebElement assetsIcon;
    @FindBy(css = "div.o-omnibar div.o-navigation-toggle")
    public WebElement leftMenuNavigation;


    @FindBy(css = "omnibar-navigation-item omnibar-icon[icon='omnibar-angle-down']")
    public List<WebElement> leftExpandIcon;

    @FindBy(css = "omnibar-navigation-item span")
    public List<WebElement> leftMenuItem;

    @FindBy(xpath = "//omnibar-icon[@icon = 'omnibar-hamburger']")
    public WebElement hamburgerButton;

    @FindBy(css = "app-page-header app-raul-action button")
    public WebElement dropdownToggle;

    @FindBy(xpath = "//div[@id='dropdown-action'] //button[@title='Make default page']")
    public WebElement makeDefaultPageButton;

    @FindBy(css = "a[title='Inspections']")
    public WebElement inspectionsIcon;
    @FindBy(css = "a[title='Inventory']")
    public WebElement inventoryIcon;
    @FindBy(css = "a[title='Turn Board']")
    public WebElement turnBoardIcon;

    @FindBy(xpath = " //*[contains(text(),'Make Ready Board')]")
    public WebElement makeReadyboardLnk;

    @FindBy(xpath = "//*[contains(text(),'Unit Turn Over')]/../omnibar-icon[@icon='key-1']")
    public WebElement unitTurnOverLnk;

    @FindBy(css = "a[title='Centralized Facilities']")
    public WebElement centralizedFacilitiesIcon;

    public void clickAndSwitchToLeftMenu(String menuItem) {
        waitForPageLoad();
        leftMenuNavigation.click();
        explicitWait(5);
//        for (int i = 0; i < leftExpandIcon.size(); i++) {
//            explicitWait(1);
//            try {
//                leftExpandIcon.get(i).click();
//            } catch (Exception e) {
//            }
//        }

        for (int i = 0; i < leftMenuItem.size(); i++) {
            if (leftMenuItem.get(i).getText().equals(menuItem)) {
                moveToElement(leftMenuItem.get(i));
                leftMenuItem.get(i).click();
                break;
            }
        }
        leftMenuNavigation.click();
        explicitWait(5);
    }


    /**
     * <ul>
     *     <li>Click on Dashboard icon</li>
     * </ul>
     */
    public void clickOnDashboardIcon() {
        click(dashboardIcon, "DashBoardIcon");
        explicitWait(4);
    }

    public void clickOnSRIcon() {
        click(serviceRequestsIcon, "Service Request");
        explicitWait(6);
    }

    public void clickOnCalendarIcon() {
        click(calendarIcon, "CalendarIcon");
        explicitWait(2);
    }
    public void clickOnAssetIcon() {
        click(assetsIcon, "Assets");
        explicitWait(6);
    }

    /**
     * To verify dropdown toggle present in which page.
     */

    public void verifyDropdownToggle(String text) {
        hamburgerButton.click();
        explicitWait(3);

        String leftMenuItemName = text;
        for (WebElement ele : leftMenuItem) {
            try {
                explicitWait(5);
                ele.click();
//                waitForPageLoad();
                explicitWait(5);
                if ((!(ele.getText().equals(leftMenuItemName))) && (dropdownToggle.isDisplayed())) {
                    explicitWait(2);
                    moveToElement(dropdownToggle);
                    click(dropdownToggle, "Clicked");
                    explicitWait(3);
                    click(makeDefaultPageButton, "Clicked");
                    explicitWait(2);
                    hamburgerButton.click();
                    break;
                }
            } catch (NoSuchElementException ex) {
                System.out.println("Dropdown toggle is not present in " + ele.getText() + " Page");
            }
        }
    }

    public void clickOnInspectionIcon() {
        click(inspectionsIcon, "Inspection");
        explicitWait(2);
    }

    public void clickOnInventoryIcon() {
        click(inventoryIcon, "Inventory ");
        explicitWait(2);
    }
    public void clickOnTurnBoardIcon() {
        click(turnBoardIcon, "Turn board icon clicked");
        explicitWait(2);
    }
    public void clickOnConsumptionLogIcon() {
        click(consumptionLogIcon, "Consumption Log ");
        explicitWait(2);
    }
    public void clickOnMakeReadyBoardIcon() {
        click(makeReadyBoardIcon, "Make Ready Board icon ");
        explicitWait(2);
    }

    public void clickOnCentralizedFacilities() {
        click(centralizedFacilitiesIcon, "Centralized Facilities");
        explicitWait(3);
    }

}





