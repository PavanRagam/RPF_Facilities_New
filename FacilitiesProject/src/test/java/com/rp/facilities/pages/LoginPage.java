package com.rp.facilities.pages;

import java.awt.*;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Set;


import com.rp.automation.framework.webdriver.WebDriverBase;
import com.rp.facilities.base.BasePage;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.html5.SessionStorage;
import org.openqa.selenium.remote.RemoteExecuteMethod;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.html5.RemoteWebStorage;
import org.openqa.selenium.support.FindBy;

import com.rp.automation.framework.reports.AtuReports;
import com.rp.automation.framework.webdriver.Page;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage extends BasePage {

	@FindBy(xpath = "//*[@id='Username']")
	public WebElement txtUserName;

	@FindBy(xpath = "//input[@name='Password']")
	public WebElement txtPassword;

	@FindBy(css = "section button[type='submit']")
	public WebElement btnSignIn;

	@FindBy(css = "button[type='submit']")
	public WebElement btnNext;

	@FindBy(xpath = "//div[contains(text(),'Facilities')]")
	public WebElement homeTile;

	@FindBy(css = "app-page-header h1")
	public WebElement dashboardPageHeader;

	@FindBy(xpath = "//div[@class='o-user__logout-link']")
	private WebElement logOutLink;

	@FindBy(xpath = "//button[@class='o-user__info']")
	private WebElement logOutButton;

	@FindBy(xpath = "//div[@title='App Switcher']")
	private WebElement appSwitcher;

	@FindBy(xpath = "//div[@class='o-omnibar-shell'] //div[@class='o-omnibar'] //omnibar-unified-menu[@class='r-hidden-print hydrated'] //div[@class='o-unified-menu'] //div[@class='o-user__dropdown-menu'] //div[@class='o-user__logout-link']/a")
	public WebElement userLogoutLink;
	@FindBy(xpath = "//a[@title='Settings']")
	private WebElement settings;
	@FindBy(xpath = "//a[@title='Manage Settings']")
	private WebElement manageSettings;
	@FindBy(xpath = "//*[@class='fa fa-chevron-down']")
	private WebElement downArrow;
	@FindBy(xpath = "//a[contains(text(), 'Template')]")
	private WebElement temp;
	@FindBy(xpath = "//*[@id='select-template']//button")
	private WebElement selectTemplate;
	@FindBy(xpath = "//*[@id='select-template']//raul-option/div[1]/div[1]")
	private List<WebElement> templateOptions;
	@FindBy(xpath = "//h5[contains(text(), 'Facilities')]")
	private WebElement flts;
	@FindBy(xpath = "//*[contains(text(), 'Consumption Log')]")
	private WebElement cls;
	@FindBy(xpath = "(//lib-form-list-filter-bar//span)[2]/../..//button")
	private WebElement clsBtn;
	@FindBy(xpath = "//input[@id='429829']")
	private WebElement clName;
	@FindBy(xpath = "//*[@for='429831']//button")
	private WebElement drpdown;
	@FindBy(xpath = "//*[@for='429831']//raul-option/div/div")
	 private List<WebElement> options;
	@FindBy(xpath = "(//*[@class='dynamic-form-button-cimpl clearfix']//*[@type='submit'])[2]")
	private WebElement saveBtn;
	@FindBy(xpath = "//*[text()=' Global Updates ']")
	private WebElement glblBtn;
	@FindBy(xpath = "//a[contains(text(), 'Property')]")
	private WebElement prop;

	@FindBy(xpath = "//*[@id='select-property']//button")
	private WebElement selectProp;
	@FindBy(xpath = "//*[@id='select-property']//raul-option/div[1]/div[1]")
	private List<WebElement> propOptions;
	@FindBy(xpath = "//*[text()=' Edit ']")
	private WebElement editBtn;
	@FindBy(xpath = "//*[@id='chk-429831']")
	private WebElement idchk;
	@FindBy(xpath = "//raul-select[@placeholder='Select Option']")
	private WebElement measureOption;
	@FindBy(xpath = "//raul-select[@placeholder='Select Option']//raul-option//div/div")
	private List<WebElement> measureOptions;

	@FindBy(xpath = "(//rp-dynamic-form//*[@type='submit'])[2]")
	private WebElement updateBtn;

    @FindBy(xpath = "//*[@id='chk-429829']")
    private WebElement templateChk;

    @FindBy(xpath = "//rp-dynamic-form//*[@id='429829']")
    private WebElement templateName;
	public static String getUserName(String uName) {
		return (String) WebDriverBase.context.getBean(uName, String.class);
	}

	public static String getPassWord(String pwd) {
		return (String) WebDriverBase.context.getBean(pwd, String.class);
	}

    public static String tempName="TESTTEMPLATE3";
    public static String tempMeasure="Feet, Inches";

	/**
	 * This method is used to login the application with username and password
	 */
	public void Login() {
		openUrl();
		String name = getUserName("uName");
		String password = getUserName("pwd");
		waitForPageElement(txtUserName, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for user name to be load");

		//sendKeys(txtUserName, name, "Username");
		enterUserName(name);
		waitForPageElement(btnNext, "WAIT_FOR_ELEMENT_TO_BE_ENABLED", "wait for user name to be load");
		jsClick(btnNext, "Next");
		sendKeys(txtPassword, password, "password");
		click(btnSignIn, "loginBtn");

		waitForPageElement(appSwitcher, "WAIT_FOR_ELEMENT_TO_BE_CLICKABLE", "wait for home Page to be load");
	}

   /* this method is used to get the current window handle of the current window*/

    public String homeTabHandle(){
        return driver.getWindowHandle();
    }

    /*This method is used to switch to the new tab opened after clicking on the tile in the home page*/
    public void switchToNewTab(String homeTab){

        for (String tab : driver.getWindowHandles()) {
            if (tab.equals(homeTab)) {
                driver.switchTo().window(tab);
            }
        }

    }


    public  synchronized void enterUserName(String name)
	{
		sendKeys(txtUserName, name, "Username");
		waitForPageElement(btnNext, "WAIT_FOR_ELEMENT_TO_BE_ENABLED", "wait for user name to be load");


	}

	/**
	 * This method is used to login the application with username and password
	 */
	public void loginWithSecondUser() {
		driver.switchTo().newWindow(WindowType.TAB);
		openUrl();
		refresh();
        explicitWait(3);
		String name = userName1;
		String password = password1;
		waitForPageElement(txtUserName, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for user name to be load");
		sendKeys(txtUserName, name, "Username");
		waitForPageElement(btnNext, "WAIT_FOR_ELEMENT_TO_BE_ENABLED", "wait for user name to be load");
		jsClick(btnNext, "Next");
		sendKeys(txtPassword, password, "password");
		click(btnSignIn, "loginBtn");
        explicitWait(3);
	}

	/**
	 * this method is used to retrieve the URL
	 */
	public void openUrl() {
		String facilitiesURL = getBaseUrl("baseURL");
		try {
			driver.navigate().to(facilitiesURL);
			AtuReports.passResults1("Navigate to " + facilitiesURL + " Application", "--",
					"Login Page should display", "Login Page is displayed");

		} catch (Exception exception) {
			AtuReports.failResults("Navigate to " + facilitiesURL + " Application", "--",
					"Login Page should display", catchException(exception));
		}
	}

	public void clickAndSwitchToWindow(String tileName) {

		waitForPageElement(homeTile, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for tile to be load");
		String parent = driver.getWindowHandle();
		click(homeTile, "HomeSharingTile");
		Set<String> windowHandles = driver.getWindowHandles();
		for (String window : windowHandles) {
			if (!parent.equalsIgnoreCase(window)) {
				driver.switchTo().window(window);
			}
		}
		waitForLoaderDotsToDisappear();
		//explicitWait(10);
		waitForTextToLoad(dashboardPageHeader, 150);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@class='r-select'])[1]")));
		explicitWait(2);
		/*WebElement ele =driver.findElement(By.xpath("//*[@id='oChat']//button"));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='oChat']//button")));
		explicitWait(4);
		click(ele,"");
		click(ele,"");*/
	}

	/**
	 * to get the Bearer token from the application
	 */
	public String getAuthorizationCookies(String LogMessage) {
		explicitWait(20);
		waitForPageLoad();

		RemoteExecuteMethod executeMethod = new RemoteExecuteMethod((RemoteWebDriver) driver);
		RemoteWebStorage webStorage = new RemoteWebStorage(executeMethod);
		SessionStorage sessionStorage = webStorage.getSessionStorage();
		String jsonString = sessionStorage
				.getItem("oidc.user:https://www-sat.realpage.com/login/identity/:facilitiesui").toString();

		JSONObject json = new JSONObject(jsonString);
		JSONObject jsonObject = new JSONObject(jsonString);
		String bearerToken = jsonObject.get("access_token").toString();
		return bearerToken;

	}

	/**
	 * <ul>
	 *     <li>Click on user management icon</li>
	 *     <li>Click on log-out button</li>
	 * </ul>
	 */
	public void clickOnLogoutButton() {
		waitForPageElement(logOutButton, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for user name to be load");
		click(logOutButton, "LogoutButton");
		waitForPageElement(logOutLink, "WAIT_FOR_ELEMENT_TO_BE_DISPLAYED", "wait for user name to be load");
		click(logOutLink, "LogOutLink");
	}
	public static Point findCellPosition(WebElement table, String targetText) {
		List<WebElement> rows = table.findElements(By.xpath(".//div[@role='row']"));
		for (int rowIndex = 0; rowIndex < rows.size(); rowIndex++) {
			List<WebElement> cells = rows.get(rowIndex).findElements(By.xpath(".//div[@role='gridcell']"));
			for (int colIndex = 0; colIndex < cells.size(); colIndex++) {
				if (cells.get(colIndex).getText().trim().equals(targetText)) {
					return new Point(rowIndex, colIndex);
				}
			}
		}
		return null;
	}

	public void selectSettings()
	{
		click(settings, "Settings");
		explicitWait(2);
		click(manageSettings, "Manage Settings");
		explicitWait(2);
	}

	public void selectTemplate()
	{
		click(downArrow, "Down Arrow");
		explicitWait(2);
		click(temp, "Template");
		explicitWait(10);
	}

	public void clickDownArrow()
	{
		WebElement downArrow1 = driver.findElement(By.xpath("//*[@class='fa fa-chevron-down']"));
		moveToElement(downArrow1);
		click(downArrow1, "Down Arrow");
		explicitWait(2);
	}
	public void SelectTemplateName(String modelName){

		selectDropDown(selectTemplate, templateOptions, "2020 Default Business Model - 4827218");
		explicitWait(5);
	}
	public void clickFacilities()
	{
		moveToElement(flts);
		click(flts, "facilities icon");

	}
	public void clickConsumptionLog()
	{
		moveToElement(cls);
		click(cls, "");
	}

	public void addConsumptionLog()
	{
		moveToElement(clsBtn);
		click(clsBtn,"");
		explicitWait(3);
		sendKeys(clName,tempName,"");
		selectDropDown(drpdown,options,tempMeasure);
		explicitWait(2);
		moveToElement(saveBtn);
		click(saveBtn,"Save");
	}

	public void verifyTheConsumptionLogAdded(String templateName,String measureName)
	{
        // WebElement testRow=driver.findElement(By.xpath("//*[text()='"+templateName+"']/..//..//..//..//*[@title='"+measureName+"']/ancestor::div[@role='row']/../../..//input[@data-ref='eInput']"));

		WebElement testTemplateRow = driver.findElement(By.xpath("//*[text()='"+templateName+"']/..//..//..//..//*[@title='"+measureName+"']/ancestor::div[@role='row']"));
		String x=testTemplateRow.getDomAttribute("row-index");
		int y=Integer.parseInt(x)+1;
		// Find the checkbox within that row
		WebElement checkbox = driver.findElement(By.xpath("(//*[text()='"+templateName+"']/..//..//..//..//*[@title='"+measureName+"']/ancestor::div[@role='row']/../../..//input[@data-ref='eInput'])"+"["+y+"]"));
		if (!checkbox.isSelected()) {
			checkbox.click();
		}
		explicitWait(3);
	}

	public void updateToProperties(String propertyName,String propertyName1)
	{
		moveToElement(glblBtn);
		click(glblBtn, "Global Updates");

		WebElement propertyRow = driver.findElement(By.xpath(
				"//div[contains(@class,'r-grid__cell') and text()='"+propertyName+"']/..//..//input"
		));
		WebElement propertyRow1 = driver.findElement(By.xpath(
				"//div[contains(@class,'r-grid__cell') and text()='"+propertyName1+"']/..//..//input"
		));
		// Find the checkbox in that row
		moveToElement(propertyRow);
		if (!propertyRow.isSelected()) {
			jsClick(propertyRow,"");
		}
		moveToElement(propertyRow1);
		if (!propertyRow1.isSelected()) {
			jsClick(propertyRow1,"");
		}
		WebElement submitBtn=driver.findElement(By.xpath("//app-apply-template//raul-aside-footer//div//*[text()=' Submit ']/../..//button"));
		click(submitBtn,"Submit");

		explicitWait(2);
	}

	public void editCL(String templateName1,String value)
	{
		//Edit

		moveToElement(editBtn);
		click(editBtn,"Edit");
		explicitWait(2);
        jsClick(templateChk,"");
        sendKeys(templateName,templateName1,"Template Name");
		moveToElement(idchk);
		jsClick(idchk,"click");
		selectDropDown(measureOption,measureOptions,value);  //Kilowatts
		moveToElement(updateBtn);
		click(updateBtn,"Update");
		explicitWait(2);
	}
	public void unifiedSettings(String modelName,String name,String propertyName,String propertyName1,String value) {
		selectSettings();
		selectTemplate();
		clickDownArrow();
		SelectTemplateName(modelName);
		clickFacilities();
		clickConsumptionLog();
		addConsumptionLog();
		verifyTheConsumptionLogAdded(tempName,tempMeasure);
		updateToProperties(propertyName,propertyName1);
		clickDownArrow();
		click(prop,"Property");
		explicitWait(5);
		clickDownArrow();
		explicitWait(5);
		selectDropDown(selectProp, propOptions, propertyName);
        verifyTheConsumptionLogAdded(tempName,tempMeasure);
		clickDownArrow();
		selectDropDown(selectProp, propOptions, propertyName1);
        verifyTheConsumptionLogAdded(tempName,tempMeasure);
		selectTemplate();
        verifyTheConsumptionLogAdded(tempName,tempMeasure);
		editCL(tempName,value);
        verifyTheConsumptionLogAdded(tempName,"Kilowatts");
        updateToProperties(propertyName,propertyName1);
        clickDownArrow();
        click(prop,"Property");
        explicitWait(5);
        clickDownArrow();
        explicitWait(5);
        selectDropDown(selectProp, propOptions, propertyName);
        verifyTheConsumptionLogAdded(tempName,"Kilowatts");
        clickDownArrow();
        selectDropDown(selectProp, propOptions, propertyName1);
        verifyTheConsumptionLogAdded(tempName,"Kilowatts");




/*
		WebElement downArrow = driver.findElement(By.xpath("//*[@class='fa fa-chevron-down']"));
		click(downArrow, "Down Arrow");
		explicitWait(2);
		WebElement temp = driver.findElement(By.xpath("//a[contains(text(), 'Template')]"));
		click(temp, "Template");
		explicitWait(10);
		WebElement downArrow1 = driver.findElement(By.xpath("//*[@class='fa fa-chevron-down']"));
		moveToElement(downArrow1);
		click(downArrow1, "Down Arrow");
		explicitWait(2);
		WebElement selectTemplate = driver.findElement(By.xpath("//*[@id='select-template']//button"));
		List<WebElement> templateOptions = driver.findElements(By.xpath("//*[@id='select-template']//raul-option/div[1]/div[1]"));
		selectDropDown(selectTemplate, templateOptions, "2020 Default Business Model - 4827218");
		explicitWait(5);
		WebElement flts = driver.findElement(By.xpath("//h5[contains(text(), 'Facilities')]"));
		moveToElement(flts);
		click(flts, "");

		WebElement cls = driver.findElement(By.xpath("//*[contains(text(), 'Consumption Log')]"));
		moveToElement(cls);
		click(cls, "");
		explicitWait(3);
		WebElement clsBtn=driver.findElement(By.xpath("(//lib-form-list-filter-bar//span)[2]/../..//button"));
		moveToElement(clsBtn);
		click(clsBtn,"");
		explicitWait(3);*//*

		*//*WebElement clName=driver.findElement(By.xpath("//input[@id='429829']"));
		WebElement drpdown=driver.findElement(By.xpath("//*[@for='429831']//button"));
		List<WebElement> options=driver.findElements(By.xpath("//*[@for='429831']//raul-option/div/div"));
		sendKeys(clName,"TESTTEMPLATE1","");
		selectDropDown(drpdown,options,"Feet, Inches");
		explicitWait(2);
		WebElement saveBtn=driver.findElement(By.xpath("(//*[@class='dynamic-form-button-cimpl clearfix']//*[@type='submit'])[2]"));
		moveToElement(saveBtn);
		click(saveBtn,"Save");


		WebElement testTemplateRow = driver.findElement(By.xpath("//span[text()='TESTTEMPLATE1']/ancestor::div[@role='row']"));
		String x=testTemplateRow.getDomAttribute("row-index");
		int y=Integer.parseInt(x)+1;
		// Find the checkbox within that row
		WebElement checkbox = driver.findElement(By.xpath("(//span[text()='TESTTEMPLATE1']/ancestor::div[@role='row']/../../..//input[@data-ref='eInput'])"+"["+y+"]"));
		if (!checkbox.isSelected()) {
			checkbox.click();
		}
		explicitWait(3);


		WebElement glblBtn = driver.findElement(By.xpath("//*[text()=' Global Updates ']"));
		click(glblBtn, "Global Updates");

		WebElement propertyRow = driver.findElement(By.xpath(
				"//div[contains(@class,'r-grid__cell') and text()='Armstrong Ridge']/..//..//input"
		));
		WebElement propertyRow1 = driver.findElement(By.xpath(
				"//div[contains(@class,'r-grid__cell') and text()='Cassidy South']/..//..//input"
		));
		// Find the checkbox in that row
		moveToElement(propertyRow);
		if (!propertyRow.isSelected()) {
			jsClick(propertyRow,"");
		}
		moveToElement(propertyRow1);
		if (!propertyRow1.isSelected()) {
			jsClick(propertyRow1,"");
		}
		WebElement submitBtn=driver.findElement(By.xpath("//app-apply-template//raul-aside-footer//div//*[text()=' Submit ']/../..//button"));
		click(submitBtn,"Submit");

		explicitWait(2);*/

		/*//Verification to the properties-Property 1
		  downArrow = driver.findElement(By.xpath("//*[@class='fa fa-chevron-down']"));
		click(downArrow, "Down Arrow");
		explicitWait(2);

		WebElement prop = driver.findElement(By.xpath("//a[contains(text(), 'Property')]"));
		click(prop, "property");
		explicitWait(10);

		downArrow = driver.findElement(By.xpath("//*[@class='fa fa-chevron-down']"));
		click(downArrow, "Down Arrow");
		explicitWait(2);
		WebElement selectProp = driver.findElement(By.xpath("//*[@id='select-property']//button"));
		List<WebElement> propOptions = driver.findElements(By.xpath("//*[@id='select-property']//raul-option/div[1]/div[1]"));
		selectDropDown(selectProp, propOptions, "Cassidy South");
		explicitWait(5);



		WebElement testTemplateRow = driver.findElement(By.xpath("//span[text()='TESTTEMPLATE1']/ancestor::div[@role='row']"));
		  String  x=testTemplateRow.getDomAttribute("row-index");
		 int y=Integer.parseInt(x)+1;
		// Find the checkbox within that row
		WebElement  checkbox = driver.findElement(By.xpath("(//span[text()='TESTTEMPLATE1']/ancestor::div[@role='row']/../../..//input[@data-ref='eInput'])"+"["+y+"]"));
		if (!checkbox.isSelected()) {
			checkbox.click();
		}
		explicitWait(10);


		//Verification to the 2nd Property
		downArrow = driver.findElement(By.xpath("//*[@class='fa fa-chevron-down']"));
		click(downArrow, "Down Arrow");
		explicitWait(2);


		  selectProp = driver.findElement(By.xpath("//*[@id='select-property']//button"));
		  propOptions = driver.findElements(By.xpath("//*[@id='select-property']//raul-option/div[1]/div[1]"));
		selectDropDown(selectProp, propOptions, "Armstrong Ridge");
		explicitWait(5);

		testTemplateRow = driver.findElement(By.xpath("//span[text()='TESTTEMPLATE1']/ancestor::div[@role='row']"));
		x=testTemplateRow.getDomAttribute("row-index");
		y=Integer.parseInt(x)+1;
		// Find the checkbox within that row
		checkbox = driver.findElement(By.xpath("(//span[text()='TESTTEMPLATE1']/ancestor::div[@role='row']/../../..//input[@data-ref='eInput'])"+"["+y+"]"));
		if (!checkbox.isSelected()) {
			checkbox.click();
		}
		explicitWait(3);



		  downArrow = driver.findElement(By.xpath("//*[@class='fa fa-chevron-down']"));
		click(downArrow, "Down Arrow");
		explicitWait(2);
		  temp = driver.findElement(By.xpath("//a[contains(text(), 'Template')]"));
		click(temp, "Template");
		explicitWait(10);


		testTemplateRow = driver.findElement(By.xpath("//span[text()='TESTTEMPLATE1']/ancestor::div[@role='row']"));
		x=testTemplateRow.getDomAttribute("row-index");
		y=Integer.parseInt(x)+1;
		// Find the checkbox within that row
		checkbox = driver.findElement(By.xpath("(//span[text()='TESTTEMPLATE1']/ancestor::div[@role='row']/../../..//input[@data-ref='eInput'])"+"["+y+"]"));
		if (!checkbox.isSelected()) {
			checkbox.click();
		}
		explicitWait(10);

		//Edit

		moveToElement(editBtn);
		click(editBtn,"Edit");
		explicitWait(2);
		moveToElement(idchk);
		jsClick(idchk,"click");
		selectDropDown(measureOption,measureOptions,"Kilowatts");
		moveToElement(updateBtn);
		click(updateBtn,"Update");
		explicitWait(2);
//raul-select[@placeholder="Select Option"]//raul-option//div/div*/
	}
}
