package com.rp.facilities.base;

import java.awt.*;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.File;
import java.time.temporal.TemporalAdjusters;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

import com.rp.automation.framework.webdriver.DriverManager;
import com.rp.reports.ATUReports;
import com.rp.reports.logging.LogAs;
import com.rp.selenium.reports.CaptureScreen;
import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.util.SystemOutLogger;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import com.rp.automation.framework.webdriver.Page;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.FindBy;
//import com.rp.facilities.base.selfhealing.SelfHealingElementFinder;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;


/**
 *
 *
 */
public class BasePage extends Page {
	public Properties prop = new Properties();
	public static String propertyName = "Armstrong Ridge";
	public static String propertyCentral = "Facilities Central";
	public static String propertyNameAdam = "Adams Station";
	public static String userName = "rpf automation";
    public static String userNameAut = "automation rpf";
	public static String userNameprod ="rpfpreprod automationuser";//"Ashleigh Rodriguez";// "rpf rpauser";
	public static String technicianName = "Adam Smith";
    public static String AssetNote = "Test Notes";

	public static String userName1 = "rpfautomationuser";

	public static String password1 = "Realpage@01!";
	public static final String group="Work group/Skill *";//Work group *

    public static String group1="Local work group";
    public static String localTechnician="Local technician";
	public static String group2="Work group/Skill";
	public static final String groupLocal="Local work group/Skill";
	public static final String groupSkill1="Work Group/Skill *";
	public static final String groupassigned="Assigned to work group/Skill";
	public static final String groupSkill="Work Group/Skill"; //Work Group/Skill
    public static final String groupSkillProd="Work Group"; //Work Group/Skill

	public static String techSmith= "Adam Smith";
    public String technicianNameRPFautomationuser = "rpf automationuser - Adams Station";
    public String technicianNameArmstrong = "automation rpf - Armstrong Ridge";
	//public static String techSmith1="Adam Smith";
	public static String dtFormat="dd/MM/yyyy";
	public static String dtFormat1="dd/MM/yyyy";
	public static String prodDtFormat="MM/dd/yyyy";
    public static String MonthdtFormat ="MMM dd yyyy";
    public static String MonthdateFormat ="MMM d, yyyy";
    public static String dateMonthFormat="dd MMM yyyy";
    public static String propertyProdDD = " Armstrong Ridge ";
    public static String propertyPreProdDD = "VisionAdams StationWMU";
    public static final String groupSkill2 = "Work group/Skill";
    public static String workGroupGenerallabor = "General labor";
    public static String technicianRaineSydnor = "Raine Sydnor";


	public static String generateRandomCharsNumbers() {

		String candidateChars = "12345678901234567890123456789";
		StringBuilder sb = new StringBuilder();
		Random random = new Random();
		for (int i = 0; i < 6; i++) {
			sb.append(candidateChars.charAt(random.nextInt(candidateChars.length())));
		}

		return sb.toString();
	}

	public static String generateRandomCharsAmount() {

		String candidateChars = "123456789123456789123456789";
		StringBuilder sb = new StringBuilder();
		Random random = new Random();
		for (int i = 0; i < 3; i++) {
			sb.append(candidateChars.charAt(random.nextInt(candidateChars.length())));
		}

		return sb.toString();
	}


	public void enterKeyByActions(String perfomKey) {
		Actions ac = new Actions(driver);
		if (perfomKey.equalsIgnoreCase("enter")) {
			ac.sendKeys(Keys.ENTER).build().perform();
		}
		if (perfomKey.equalsIgnoreCase("down")) {
			ac.sendKeys(Keys.DOWN).build().perform();
		}
		if (perfomKey.equalsIgnoreCase("up")) {
			ac.sendKeys(Keys.UP).build().perform();
		}
	}

	public void waitForLoaderDotsToDisappear() {
		waitForPageElement(By.cssSelector("div.r-container-loader__dots-container"), "WAIT_FOR_ELEMENT_TO_DISAPPEAR", "");
	}

	public synchronized static void ValidateData(String Desc, String Expected, String Actual) {

		ATUReports.setWebDriver(DriverManager.getDriver());
		if (Expected.equalsIgnoreCase(Actual))
			ATUReports.add(Desc, Expected, Actual,
					LogAs.PASSED, null);
		else
			ATUReports.add(Desc, Expected, Actual,
					LogAs.FAILED, new CaptureScreen(CaptureScreen.ScreenshotOf.BROWSER_PAGE));
	}

	public synchronized void ValidateContainsData(String Desc, String Expected, String Actual) {

		ATUReports.setWebDriver(DriverManager.getDriver());
		if (Expected.contains(Actual))
			ATUReports.add(Desc, Expected, Actual,
					LogAs.PASSED, null);
		else
			ATUReports.add(Desc, Expected, Actual,
					LogAs.FAILED, new CaptureScreen(CaptureScreen.ScreenshotOf.BROWSER_PAGE));
	}

	public String getDateToday(String formatType) {
		DateFormat dateFormat = new SimpleDateFormat(formatType);
		Date date = new Date();
		String dateToday = dateFormat.format(date.getTime());
		return dateToday;
	}

	public String getUSDateToday(String formatType) {
		Date date = new Date();
		DateFormat pstFormat = new SimpleDateFormat(formatType);
		TimeZone pstTime = TimeZone.getTimeZone("PST");
		pstFormat.setTimeZone(pstTime);
		return pstFormat.format(date);
	}

	public String getPreviousDate(String formatType, int days) {
		LocalDate date = LocalDate.now();
		LocalDate newDate = date.minusDays(days);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(formatType);
		return newDate.format(formatter);
	}

	public String getFutureDate(String formatType, int days) {
		LocalDate date = LocalDate.now();
		LocalDate newDate = date.plusDays(days);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(formatType);
		return newDate.format(formatter);
	}

    /** Start of the current month (e.g., "01/01/2026") */
    public String getStartOfCurrentMonth(String formatType) {
        LocalDate start = LocalDate.now().withDayOfMonth(1);
        return start.format(DateTimeFormatter.ofPattern(formatType));
    }


    /** End of the current month (e.g., "01/31/2026") */
    public String getEndOfCurrentMonth(String formatType) {
        LocalDate end = LocalDate.now().withDayOfMonth(LocalDate.now().lengthOfMonth());
        return end.format(DateTimeFormatter.ofPattern(formatType));
    }

    public String addUSDateToday(String formatType, int days) throws ParseException {
		Date date = new Date();
		DateFormat pstFormat = new SimpleDateFormat(formatType);
		TimeZone pstTime = TimeZone.getTimeZone("CST");
		pstFormat.setTimeZone(pstTime);
		//String date1= pstFormat.format(date);
		Date date2 = new SimpleDateFormat(formatType).parse(pstFormat.format(date));
		System.out.println("recurring" + date2);
		Date strDate = addDays(date2, days);
		return strDate.toString();
	}

	public List<WebElement> dropDownValues(String locator) {
		int count = 0;
		List<WebElement> title1;
		while (true) {
			title1 = driver.findElements(By.xpath(locator));

			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView(true);", title1.get(title1.size() - 1));
			explicitWait(1);
			if (count != title1.size()) {
				count = title1.size();
			} else {
				break;
			}
		}
		return title1;
	}

	/**
	 * this method is used to click the any  dropdown and select the values
	 *
	 * @param text
	 */

    public void selectDropDown(WebElement dropDown, List<WebElement> dropDownOptions, String text) {
        //waitForPageElement(dropDown, "WAIT_FOR_ELEMENT_TO_BE_CLICKABLE", "wait for dropdown to be load");
        //moveToElement(dropDown);
        explicitWait(3);
        jsScroll(dropDown);
        explicitWait(2);
        try {
            click(dropDown, "Click on 'on DropDown'");
        }
        catch (Exception e)
        {
            jsClick(dropDown, "Click on 'on DropDown'");
        }
        explicitWait(3);
        for (int i = 0; i < dropDownOptions.size(); i++) {

            WebElement opt = dropDownOptions.get(i);
            jsScroll(opt);
            explicitWait(2);
            String dropDownOption = opt.getText();
            if (dropDownOption.contains(text)) {
                click(dropDownOptions.get(i), "Selected the dropdown value " + text);
                explicitWait(2);
                break;
            }
        }
    }

    /**
     * this method is used to unselect dropdown values when they are checkboxes
     *
     * @param dropDown
     * @param dropDownOptions
     * @param text
     */
    public void unselectDropDown(WebElement dropDown, List<WebElement> dropDownOptions, String text) {
        explicitWait(3);
        moveToElement(dropDown);
        explicitWait(2);
        try {
            click(dropDown, "Click on 'DropDown'");
        } catch (Exception e) {
            jsClick(dropDown, "Click on 'DropDown'");
        }

        explicitWait(3);
        for (WebElement option : dropDownOptions) {
            String dropDownOption = option.getText().trim();
            if (dropDownOption.contains(text)) {
                try {
                    WebElement checkbox = option.findElement(By.xpath("//div[text()='"+text+"']/parent::div//following-sibling::raul-checkbox//input[@type='checkbox']"));
                    if (checkbox.isSelected()) {
                        click(option, "Unselected dropdown value: " + text);
                    } else {
                        System.out.println("Value '" + text + "' is already unchecked.");
                    }
                } catch (NoSuchElementException ex) {
                    click(option, "Unselected dropdown value: " + text);
                }
                explicitWait(2);
                break;
            }
        }
    }

	public void bringElementInView(WebElement element) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
	}

	/**
	 * Select the Max Rows per Page
	 */
	public void selectMaxRowsPerPage(String selectXpath) {
		// id="rowsPerPage"
		scrollToBottomOfPage();
		WebElement rowsSelect = driver.findElement(By.xpath(selectXpath));

		bringElementInView(rowsSelect);

		Select rSelect = new Select(rowsSelect);
		rSelect.selectByIndex(rSelect.getOptions().size() - 1);
		scrollToTopOfPage();
		explicitWait(1);
	}

	public void sleep() {
		explicitWait(6);
	}

	public void Wait() {
		explicitWait(6);
	}

	public void implicitWait() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

	public void backNavigation() {
		driver.navigate().back();
	}

	public static String generateRandomCharText(int count) {

		String candidateChars = "abcdefghijklmnopqrstuvwxyz";
		StringBuilder sb = new StringBuilder();
		Random random = new Random();
		for (int i = 0; i < count; i++) {
			sb.append(candidateChars.charAt(random.nextInt(candidateChars.length())));
		}
		return sb.toString();
	}

	public boolean isWithinRange(LocalDate testDate, LocalDate startDate, LocalDate endDate) {

		// exclusive startDate and endDate
		//return testDate.isBefore(endDate) && testDate.isAfter(startDate);

		// inclusive startDate and endDate
		return (testDate.isEqual(startDate) || testDate.isEqual(endDate))
				|| (testDate.isBefore(endDate) && testDate.isAfter(startDate));


	}

	public String selectValueDropDown(WebElement dropDown, List<WebElement> dropDownOptions) {
		moveToElement(dropDown);
		explicitWait(5);
		click(dropDown, "Click on 'on DropDown'");
		String dropDownOption = "";
		explicitWait(3);
		for (int i = 0; i < dropDownOptions.size(); i++) {
			dropDownOption = dropDownOptions.get(1).getText();
			break;
		}
		return dropDownOption;
	}

	public List<List<String>> getAllTableData(String tableName) {
		WebElement table = driver.findElement(By.xpath(tableName));
		List<List<String>> tableData = new ArrayList<>();

		// Get all rows
		List<WebElement> rows = table.findElements(By.tagName("tr"));

		for (WebElement row : rows) {
			List<String> rowData = new ArrayList<>();
			List<WebElement> cols = row.findElements(By.tagName("td"));

			// Add column data
			for (WebElement col : cols) {
				rowData.add(col.getText());
			}
			tableData.add(rowData);
		}
		System.out.println("table" + tableData);
		return tableData;
	}

	public List<Object[]> getTableData(WebElement tableElement) {
		List<Object[]> rowData = new ArrayList<>();

		// Get all rows
		List<WebElement> rows = tableElement.findElements(By.tagName("tr"));

		for (WebElement row : rows) {
			List<String> cellData = new ArrayList<>();
			List<WebElement> cells = row.findElements(By.tagName("td"));

			// Add all cell texts to the list
			for (WebElement cell : cells) {
				cellData.add(cell.getText());
			}

			// Convert List<String> to Object[]
			rowData.add(cellData.toArray());
		}
		System.out.println("checking" + rowData.toArray());
		return rowData;
	}

	public void checkData(List<List<String>> appData, String excelPath) throws Exception {
		FileInputStream fs = new FileInputStream(excelPath);
		XSSFWorkbook workbook = new XSSFWorkbook(fs);
		XSSFSheet sheet = workbook.getSheetAt(0);

		for (int i = 0; i < sheet.getRow(0).getPhysicalNumberOfCells(); i++) {
			String header = sheet.getRow(0).getCell(i).getStringCellValue().toString();

			try {
				if (!sheet.getRow(1).getCell(i + 15).equals("null")) {
					String excelValue = sheet.getRow(1).getCell(i + 15, Row.RETURN_BLANK_AS_NULL).getStringCellValue().toString();
					String appValue = appData.get(1).get(i + 1).toString();


					ValidateContainsData("Verify the data", excelValue.replaceAll("\\s", "").trim(), appValue.replaceAll("\\s", "").trim());

				}
			} catch (Exception e) {
			}


			fs.close();
		}
	}

	public void VerifyExcelFirstRow(List<List<String>> appData, String excelPath) throws Exception {
		FileInputStream fs = new FileInputStream(excelPath);
		XSSFWorkbook workbook = new XSSFWorkbook(fs);
		XSSFSheet sheet = workbook.getSheetAt(0);

		for (int i = 0; i < sheet.getRow(0).getPhysicalNumberOfCells(); i++) {
			String header = sheet.getRow(0).getCell(i).getStringCellValue().toString();

			String excelValue = sheet.getRow(1).getCell(i).getStringCellValue().toString();
			String appValue = appData.get(1).get(i).toString();
			ValidateContainsData("Verify the data",  excelValue.replaceAll("\\s", "").trim(), appValue.replaceAll("\\s", "").trim());

		}


		fs.close();

	}


	public void VerifyExcelHeaders( String excelPath) throws Exception {
		FileInputStream fs = new FileInputStream(excelPath);
		XSSFWorkbook workbook = new XSSFWorkbook(fs);
		XSSFSheet sheet = workbook.getSheetAt(0);

		String expectedTiles[] = {"Units","Floorplan Code","Floorplan Name","Unit Status","Tasks Completed","Created Date","Move-Out Date","Start Make Ready On","Due Date","Move-In Date","Made Ready Date","Former Resident","Future Resident","Move out reason","For Renovation"};
		for (int i = 0; i < 15; i++) {
			String header;

			header = sheet.getRow(0).getCell(i).getStringCellValue().toString();

			ValidateContainsData("Verify the headers", header.trim(),expectedTiles[i]);

		}


		fs.close();

	}

	public int getRowNumberByCellText(String searchText) {
		// Find all rows containing the search text
		List<WebElement> matchingRows = driver.findElements(
				By.xpath("//raul-simple-table//tbody/tr[contains(., '" + searchText + "')]")
		);

		// Return row number if match found
		if(!matchingRows.isEmpty()) {
			// Get all rows to calculate position
			List<WebElement> allRows = driver.findElements(By.xpath("//table/tbody/tr"));

			// Find index of matching row
			return allRows.indexOf(matchingRows.get(0)) + 1;
		}

		return -1; // Return -1 if text not found
	}

	public int getColumnNumberByCellText(String searchText) {
		// Find all rows containing the search text
		List<WebElement> matchingRows = driver.findElements(
				By.xpath("//raul-simple-table//table//th//span[contains(., '" + searchText + "')]")
		);

		// Return row number if match found
		if(!matchingRows.isEmpty()) {
			// Get all rows to calculate position
			List<WebElement> allRows = driver.findElements(By.xpath("//raul-simple-table//table//th/span"));

			// Find index of matching row
			return allRows.indexOf(matchingRows.get(0)) + 1;
		}

		return -1; // Return -1 if text not found
	}


	public void selectExactDropDown(WebElement dropDown, List<WebElement> dropDownOptions, String text) {
		//waitForPageElement(dropDown, "WAIT_FOR_ELEMENT_TO_BE_CLICKABLE", "wait for dropdown to be load");
		//moveToElement(dropDown);
		explicitWait(3);
		moveToElement(dropDown);
		explicitWait(2);
		try {
			click(dropDown, "Click on 'on DropDown'");
		}
		catch (Exception e)
		{
			jsClick(dropDown, "Click on 'on DropDown'");
		}
		explicitWait(3);
		for (int i = 0; i < dropDownOptions.size(); i++) {
			String dropDownOption = dropDownOptions.get(i).getText();
			if (dropDownOption.equals(text)) {
				click(dropDownOptions.get(i), "Selected the dropdown value" + text);
				explicitWait(2);
				break;
			}
		}
	}

	/**
	 * Checks if dates are in ascending or descending order
	 */
	public  String checkDateOrder(List<LocalDate> dates) {
		int x=dates.size();
		if (dates.size() < 2) {
			return "ascending"; // Default for single element lists
		}

		boolean isAscending = true;
		boolean isDescending = true;

		for (int i = 0; i < dates.size() - 1; i++) {
			LocalDate currentDate = dates.get(i);
			LocalDate nextDate = dates.get(i + 1);

			// Check ascending order
			if (currentDate.isAfter(nextDate)) {
				isAscending = false;
			}

			// Check descending order
			if (currentDate.isBefore(nextDate)) {
				isDescending = false;
			}
		}

		if (isAscending) {
			System.out.println("ascending");
			ValidateData("Verify the order ascending ","true","true");
			return "ascending";
		} else if (isDescending) {
			ValidateData("Verify the order descending","true","false");
			System.out.println("descending");
			return "descending";
		} else {
			System.out.println("neither ascending nor descending");
			return "neither ascending nor descending";
		}
	}
	public void selectDropDowns(WebElement dropDown,List<WebElement> dropDownOptions,int col)
	{
		//waitForPageElement(dropDown, "WAIT_FOR_ELEMENT_TO_BE_CLICKABLE", "wait for dropdown to be load");
		moveToElement(dropDown);
		explicitWait(5);
		click(dropDown,"Click on 'on DropDown'");
		explicitWait(3);
		System.out.println(dropDownOptions.get(1).getText());
		click(dropDownOptions.get(col),"");
		explicitWait(2);

	}

		public  void DateVerifier(List<LocalDate> dates,int days) {
		explicitWait(5);
			int x=dates.size();
			System.out.println("Value"+x);
			// Format of the dates in the column
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern(prodDtFormat);

			// Get today's date and the date 7 days ago
			LocalDate today = LocalDate.now();
			LocalDate sevenDaysAgo = today.minusDays(days);

			for (int i = 0; i < dates.size() - 1; i++) {
				LocalDate currentDate = dates.get(i);

				// Check ascending order
				if (!currentDate.isBefore(sevenDaysAgo) && !currentDate.isAfter(today)) {
					System.out.println(dates.get(i) + " is within the past" +days+" days.");
					ValidateData("Verify that dates are within the past" +days+" days. ","true","true");
				} else {
					ValidateData("Verify that dates are Not within the past" +days+" days.","true","false");
				}
			}



	}
	public List<LocalDate> convertToDates(List<WebElement> elements) {
		List<LocalDate> dates = new ArrayList<>();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(prodDtFormat);

		for (WebElement element : elements) {
			String dateString = element.getText().trim();
			try {
				LocalDate date = LocalDate.parse(dateString, formatter);
				dates.add(date);
			} catch (DateTimeParseException e) {
				System.err.println("Invalid date format: " + dateString);
			}
		}
		return dates;
	}

	public int getColumnNumberByCell(String searchText) {
		// Find all rows containing the search text
		List<WebElement> matchingRows = driver.findElements(
				By.xpath("//raul-simple-table//table//th[contains(., '" + searchText + "')]")
		);

		// Return row number if match found
		if(!matchingRows.isEmpty()) {
			// Get all rows to calculate position
			List<WebElement> allRows = driver.findElements(By.xpath("//raul-simple-table//table//th"));

			// Find index of matching row
			return allRows.indexOf(matchingRows.get(0));
		}

		return -1; // Return -1 if text not found
	}

	public  String checkDateOrderDesc(List<LocalDate> dates) {
		int x=dates.size();
		if (dates.size() < 2) {
			return "ascending"; // Default for single element lists
		}

		boolean isAscending = true;
		boolean isDescending = true;

		for (int i = 0; i < dates.size() - 1; i++) {
			LocalDate currentDate = dates.get(i);
			LocalDate nextDate = dates.get(i + 1);

			// Check ascending order
			if (currentDate.isAfter(nextDate)) {
				isAscending = false;
			}

			// Check descending order
			if (currentDate.isBefore(nextDate)) {
				isDescending = false;
			}
		}

		 if (isDescending) {
			ValidateData("Verify the order descending","true","true");
			System.out.println("descending");
			return "descending";
		} else {
			System.out.println("neither ascending nor descending");
			return "neither ascending nor descending";
		}
	}


	public  void DateVerifierWithInMonth(List<LocalDate> dates) {
		explicitWait(5);
		int x=dates.size();
		System.out.println("Value"+x);
		// Format of the dates in the column

		ZoneId zone1 = ZoneId.of("UTC-6");
		LocalDate now1 = LocalDate.now(zone1).plusDays(0);

		String dateString = LocalDate.now().toString();

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("[yyyy-MM-dd][MM/dd/yyyy]");
		LocalDate today = LocalDate.parse(dateString, formatter);
		System.out.println(today);
		explicitWait(3);
		// Get today's date and the date 7 days ago
		for (int i = 0; i < dates.size() - 1; i++) {
			System.out.println("appl"+dates.get(i));
			System.out.println(dates.get(i).getMonth());
			System.out.println(today.getDayOfMonth());


			boolean flag =dates.get(i).getMonth().equals(today.getMonth()) &&
					dates.get(i).getYear() == today.getYear();

			// Check ascending order
			if (flag) {
				System.out.println(dates.get(i) + " is within the Same"+" month");
				ValidateData("Verify that dates are within the month ","true","true");
			} else {
				ValidateData("Verify that dates are Not within the month","true","false");
			}
		}


	}

    public int getChecklistCol(String searchText) {
        // Find all rows containing the search text
        List<WebElement> matchingRows = driver.findElements(
                By.xpath("//app-move-out-checklist//raul-accordion-item-panel//raul-grid-header//raul-grid-row//raul-grid-cell//div//div//div[3]//div//div[normalize-space(text())='"+searchText+"']")
        );

        System.out.println(matchingRows);

        // Return row number if match found
        if(!matchingRows.isEmpty()) {
            // Get all rows to calculate position
            List<WebElement> allRows = driver.findElements(By.xpath("//app-move-out-checklist//raul-accordion-item-panel//raul-grid-header//raul-grid-row//raul-grid-cell//div//div//div[3]//div"));

            // Find index of matching row
            return allRows.indexOf(matchingRows.get(0));
        }

        return -1; // Return -1 if text not found
    }

	public int getChecklistColNumber(String searchText) {
		// Find all rows containing the search text
		List<WebElement> matchingRows = driver.findElements(
				By.xpath("//app-make-ready-board-general-details//raul-simple-table//table//tbody//tr/*[contains(., '" + searchText + "')]")
		);

		// Return row number if match found
		if(!matchingRows.isEmpty()) {
			// Get all rows to calculate position"
			List<WebElement> allRows = driver.findElements(By.xpath("//app-make-ready-board-general-details//raul-simple-table//table//tbody//tr/td[5]"));

			// Find index of matching row
			return allRows.indexOf(matchingRows.get(0));
		}

		return -1; // Return -1 if text not found
	}

	public String timeValue()
	{
		ZonedDateTime utcMinus6 = ZonedDateTime.now(ZoneOffset.ofHours(-6));
		ZonedDateTime oneSecondEarlier = utcMinus6.minusSeconds(4);
		DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("hh:mm a");
		String formattedTime = oneSecondEarlier.format(timeFormatter);
		System.out.println("Time in UTC-6 (1 second earlier): " + formattedTime);
		return formattedTime;
	}
	public void VerifyPDFData(String text) throws IOException, UnsupportedFlavorException {
		explicitWait(4);
		Set<String> windowHandles = driver.getWindowHandles();
		int i = windowHandles.size();
		System.out.println(i);
		List<String> handlesList = new ArrayList<>(windowHandles);
		driver.switchTo().window(handlesList.get(2));
		System.out.println("Switched to the third window.");


		explicitWait(5);
		// Select all text (Ctrl+A) and copy (Ctrl+C)
		Actions actions = new Actions(driver);
		actions.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
		actions.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
		explicitWait(3);

		String clipboardContent = (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);
		System.out.println(clipboardContent);


		ValidateData("verify data",String.valueOf(clipboardContent.contains(text)),"true");
	}
	public void SetWindow()
	{
		explicitWait(4);
		Set<String> windowHandles = driver.getWindowHandles();
		int i = windowHandles.size();
		System.out.println(i);
		List<String> handlesList = new ArrayList<>(windowHandles);
		driver.switchTo().window(handlesList.get(1));
	}

	public  void overDueDateVerifier(List<LocalDate> dates) {
		explicitWait(5);
		int x=dates.size();
		System.out.println("Value"+x);
		// Format of the dates in the column
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(dtFormat);

		// Get today's date and the date 7 days ago
		LocalDate today = LocalDate.now();


		for (int i = 0; i < dates.size() - 1; i++) {
			LocalDate currentDate = dates.get(i);

			// Check ascending order
			if (currentDate.isBefore(today) ) {

				ValidateData("Verify that dates are within the past.","true","true");
			} else {
				ValidateData("Verify that dates are Not within the past" ,"true","false");
			}
		}



	}


	public String selectFirstDropDownValue(WebElement dropDown, List<WebElement> dropDownOptions, String text,int index) {
		explicitWait(3);
		moveToElement(dropDown);
		explicitWait(2);
		try {
			click(dropDown, "Click on 'on DropDown'");
		}
		catch (Exception e)
		{
			jsClick(dropDown, "Click on 'on DropDown'");
		}
		explicitWait(3);

			String dropDownOption = dropDownOptions.get(index).getText();
		System.out.println(dropDownOption);
			try {
				click(dropDownOptions.get(index), "Selected the dropdown value" + text);
			}
			catch (Exception e)
			{
				jsClick(dropDownOptions.get(index), "Selected the dropdown value" + text);

			}
			return dropDownOption;
	}




	/**
	 * Gets the next bi-weekly Tuesday date from today.
	 * If today is Tuesday, returns the Tuesday after next.
	 *
	 * @return LocalDate representing the next bi-weekly Tuesday
	 */
	public static LocalDate getBiWeeklyTuesdayDates() {
		LocalDate today = LocalDate.now();
		LocalDate nextTuesday = today.with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY));

		// If today is Tuesday, get the one after next
		if (nextTuesday.isEqual(today)) {
			nextTuesday = today.plusWeeks(2);
		} else {
			nextTuesday = nextTuesday.plusWeeks(1);
		}

		return nextTuesday;
	}

	public static LocalDate getBiWeeklyMondayDates() {
		LocalDate today = LocalDate.now();
		LocalDate nextTuesday = today.with(TemporalAdjusters.nextOrSame(DayOfWeek.MONDAY));

		// If today is Tuesday, get the one after next
		if (nextTuesday.isEqual(today)) {
			nextTuesday = today.plusWeeks(2);
		} else {
			nextTuesday = nextTuesday.plusWeeks(1);
		}

		return nextTuesday;
	}

    /*Checks the 'Active' tab headers on the Service Request page against
     * the headers in the downloaded Completed Excel sheet */

    public void verifyServiceRequestActiveExcelHeaders(String excelPath) throws Exception {
        FileInputStream fs = new FileInputStream(excelPath);
        XSSFWorkbook workbook = new XSSFWorkbook(fs);
        XSSFSheet sheet = workbook.getSheetAt(0);

        String[] expectedHeaderTitles = {"Number","Property","Location","Created Date","Due date","Days Open","Requestor","Location of problem","Service Category","Issue","Assigned to","Scheduled for","Priority","Status","Photos","Printed","Source","Creating System"};
        for (int i = 0; i < 18; i++) {
            String header;
            header = sheet.getRow(0).getCell(i).getStringCellValue().toString();
            ValidateData("Verify the headers",header.trim(), expectedHeaderTitles[i]);
        }
        fs.close();
    }


     /*Checks the 'Completed' tab headers on the Service Request page against
     * the headers in the downloaded Completed Excel sheet */

    public void verifyServiceRequestCompletedExcelHeaders(String excelPath) throws Exception {
        FileInputStream fs = new FileInputStream(excelPath);
        XSSFWorkbook workbook = new XSSFWorkbook(fs);
        XSSFSheet sheet = workbook.getSheetAt(0);

        String[] expectedHeaderTitles = {"Number", "Property", "Location", "Completed Date", "Days Open",
                "Requestor", "Location of problem", "Service Category", "Issue", "Assigned to",
                "Scheduled for", "Priority", "Callback", "Status", "Photos", "Printed", "Source", "Creating System"};

        for (int i = 0; i < 18; i++) {
            String header;
            header = sheet.getRow(0).getCell(i).getStringCellValue().toString();

            ValidateData("Verify the headers",header.trim(), expectedHeaderTitles[i]);
        }

        fs.close();
    }

    /*this method is used to make the page default*/

    public void setModulesToDefaultPage(WebElement ele) {
        moveToElement(ele);
        click(ele, "Clicked");
        explicitWait(2);
        jsClick(ele, "Clicked");
        explicitWait(2);
    }

    /*this method is used to validate the page as default*/

    public void validateDefaultsPage(String pageTitle){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.titleContains(pageTitle));
        ValidateData("Validate the Page Title", pageTitle, driver.getTitle());
        explicitWait(3);
        driver.navigate().refresh();
        wait.until(ExpectedConditions.titleContains(pageTitle));

    }

   /* this method is used to validate the text between the provided file path and the text
            getting from the application*/

    public void validateTextFromFileAndApp(String filePath, String appText) throws IOException {
        String fileContent = "";

        try (FileInputStream fis = new FileInputStream(filePath))
        {
            int ch;
            StringBuilder sb = new StringBuilder();
            while ((ch = fis.read()) != -1) {
                sb.append((char) ch);
            }

            fileContent = sb.toString();
        } catch (IOException e) {
            throw new RuntimeException("Failed to read file: " + filePath, e);
        }

        String normalizedFileText = fileContent.replaceAll("[^a-zA-Z ]", "").replaceAll("\\s+", "").toLowerCase();
        String normalizedAppText = appText.replaceAll("[^a-zA-Z ]", "").replaceAll("\\s+", "").toLowerCase();

        String printableFile = normalizedFileText.replaceAll("(.{100})", "$1\n");
        String printableApp  = normalizedAppText.replaceAll("(.{100})", "$1\n");
        System.out.println(printableFile);
        System.out.println(printableApp);

        if(normalizedAppText.equals(normalizedFileText)){
            ValidateContainsData("Verified the data is matching", printableFile,printableApp);
        }

    }

    /*this method scrolls the page so that the element appears at the top of the visible screen*/

    public void jsScroll(WebElement pageElement){

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", pageElement);
    }

   /* this method validates whether the Current selected Tab is Active or not*/

    public void getSelectedTab(WebElement tabSelected){
        explicitWait(3);
        String cls = tabSelected.getDomAttribute("class");
        boolean currentTab = cls != null && cls.contains("r-tab-item--active");
        String tabName = tabSelected.getText().trim();
        ValidateContainsData(""+tabName+" tab is active", "true", String.valueOf(currentTab));

    }


    /**
     * Validates that the table currently displays 10 entries in the first column.
     * Waits until at least one row exists to avoid flakiness.
     */
    public void validateDefaultPageSize(WebElement pageSizeDropdown) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(pageSizeDropdown));

        Select select = new Select(pageSizeDropdown);
        String selectedValue = select.getFirstSelectedOption().getAttribute("value");

        ValidateContainsData("Page size is "+selectedValue+"", "10", selectedValue);

    }

    /**
     * Gets the current page number from the paging input and validates it.
     */
    public String validateCurrentPageNumber(WebElement pageNumberInput) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(pageNumberInput));

        String currentPage = pageNumberInput.getAttribute("value");

        ValidateContainsData("Current page number "+currentPage+"", "1", currentPage);
        return currentPage;
    }

   /* this method validates whether the next page entry button is enable or disabled*/

    public void validateNextButtonDisabledForSinglePage(WebElement pageInput, WebElement nextEntryArrow){

        String previousPage = validateCurrentPageNumber(pageInput);
        boolean isDisabled = !nextEntryArrow.isEnabled();
        if(isDisabled){
            ValidateContainsData("Verified Next button is disabled when only one page is present", "true", String.valueOf(isDisabled));
        }
        else{
            jsClick(nextEntryArrow, "Clicked on next Entry arrow");
            String newPage = pageInput.getAttribute("value");
            boolean notSame = !previousPage.equals(newPage);
            ValidateContainsData("Verified page changed after clicking Next", "true", String.valueOf(notSame));

        }


    }

    public void deleteZipFile(File directory, String fileNameStartwith) {
        File[] fList = directory.listFiles();
        if (fList.length != 0) {
            for (File file : fList) {
                if (file.getName().contains(fileNameStartwith)) {
                    file.delete();
                }
            }
        }

    }

    public void deleteUnZippedfolder(String path) {
        File directory = new File(path);
        if (directory.exists()) {
            try {
                FileUtils.deleteDirectory(directory);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

    }

    public int getColumnNumberByCellIns(String searchText) {
        List<WebElement> matchingRows = driver.findElements(
                By.xpath("//app-common-server-side-table//raul-simple-table//table//th[normalize-space(text())='"+searchText+"']")
        );
        if(!matchingRows.isEmpty()) {
            List<WebElement> allRows = driver.findElements(By.xpath("//app-common-server-side-table//raul-simple-table//table//th"));
            return allRows.indexOf(matchingRows.get(0));
        }
        return -1;
    }
    /**
     * This method will wait till the loader circle icon in unified settings disappears
     */
    public void waitForSettingPageLoaderToDisappear(){
        waitForPageElement(By.xpath("//div[@class='raul-page-loader']"), "WAIT_FOR_ELEMENT_TO_DISAPPEAR", "");

    }


    // ==================== SELF-HEALING LOCATOR METHODS ====================

    /**
     * Finds a single element with self-healing capability.
     * When the locator fails, AI (OpenAI GPT-4) analyzes the page source
     * and returns a corrected locator. The source code is auto-updated.
     *
     * Usage: WebElement el = selfHealFindElement(By.xpath("..."));
     *
     * @param locator the By locator to find the element
     * @return the found WebElement
     */
    /*public WebElement selfHealFindElement(By locator) {
        return SelfHealingElementFinder.findElement(driver, locator);
    }*/

    /**
     * Finds multiple elements with self-healing capability.
     * When the locator returns no results, AI analyzes the page source
     * and returns a corrected locator.
     *
     * Usage: List<WebElement> els = selfHealFindElements(By.xpath("..."));
     *
     * @param locator the By locator to find elements
     * @return list of found WebElements
     */
    /*public List<WebElement> selfHealFindElements(By locator) {
        return SelfHealingElementFinder.findElements(driver, locator);
    }*/



}










