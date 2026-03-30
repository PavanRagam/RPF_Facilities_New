package com.rp.facilities.base;



import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.*;
import java.util.ArrayList;
import java.util.List;
import com.rp.automation.framework.webdriver.DriverManager;
//import com.rp.facilities.base.selfhealing.SelfHealingDriver;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.annotations.BeforeMethod;
import com.rp.automation.framework.util.DBUtil;
import com.rp.automation.framework.util.UnzipUtility;
import org.apache.commons.io.FileUtils;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.testng.annotations.DataProvider;

import com.rp.automation.framework.util.ExcelService;
import com.rp.automation.framework.webdriver.WebDriverBase;
import org.apache.poi.ss.usermodel.*;

import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;

import static com.rp.facilities.base.BasePage.ValidateData;

public class BaseTest extends WebDriverBase {

    /**
     * Wraps the WebDriver with SelfHealingDriver AFTER the parent setUp()
     * creates the real driver. This runs as a @BeforeMethod in the child class,
     * so TestNG guarantees it executes after WebDriverBase.setUp().
     *
     * Once wrapped, ALL findElement/findElements calls — including those from
     * @FindBy PageFactory proxies — go through the self-healing interceptor.
     */
   /* @BeforeMethod(alwaysRun = true)
    public void wrapDriverWithSelfHealing() {
        WebDriver currentDriver = DriverManager.getDriver();
        if (currentDriver != null && !(currentDriver instanceof SelfHealingDriver)) {
            SelfHealingDriver healingDriver = new SelfHealingDriver(currentDriver);
            DriverManager.setWebDriver(healingDriver);
            System.out.println("[SelfHealing] Driver wrapped in SelfHealingDriver for this test method");
        }
    }*/

	public static String propertyProd = "VisionArmstrong RidgeWMU";
    public static String propertyProdSiteAdam = "VisionAdams StationWMU";
	//public static String propertyProd = "Meadow Bey";
	//public static String propertyProdDD = " Barnhouse Creek ";
    public static String propertyProdDD = " VisionArmstrong RidgeWMU ";
    public static String propertyProdAdam = " VisionAdams StationWMU ";
	public static String propertyMRB = "VisionCooper StationWMU";
    public static String propertyShepard = "VisionShepard StationWMU";
	//public static String propertyMRB = "Madison Towers";
	public static String adamsStationPropertyId ="4341842";
	public static String propertyId = "4341846";
	public static String propertyName = "Armstrong Ridge";
    public static String propertyNameMcBar = "McClain Barracks";
    public static String propertyNameAllenHeights = "Allen Heights";
	public static String propertyCentral = "Facilities Central";
	public static String centralPropArm = " Armstrong Ridge ";
    public static String centralPropReilly= " Reilly Summit ";
    public static String centralPropAdam = " Adams Station ";
    public static String centralPropGarden = " Garden Court ";
	public static String propertyNameAdam = "Adams Station";
    public static String propertyNameGarden = "Garden Court";
    public static String propertyNameShepard = "Shepard Station";
    public static String propertyNameAllen = "Allen Heights";
    public static String propertyNameCooper = "Cooper Station";
    public static String centralPropCooper = " Cooper Station ";
    public static String propertyNameReilly = "Reilly Summit";
    public static String propertyNameMcClainBarracks = "McClain Barracks";
	public static String unit = "101";
	public static String name = "John Hayworth";
	public static String name1 = "104 - John Redmond";
    public static String unitNameVacant104 = "104";
	public static String name2 = "101";
	public static String adamName = "101- Megan Tisdale";
	public static String cname1 = "04 - Isabella Lopez";
	public static String chkName = "INSPECTION";
	public static String adamChkName = "pay";
	public static String adamCustChkName = "Custom 1";
	public static String invLoc = "WH1";
	public static String prodDtFormat="MM/dd/yyyy";
	public static String group="Work group/Skill *";
    public static String prodGroup="Work group/Skill *";
	public static String techSmith="Adam Smith";
	public static String dtFormat="dd/MM/yyyy";
	public static String dtFormat1="dd/MM/yyyy";
    public static String locationSingleUnit = "Single unit";
    public static String locationCommonArea = "Common area";
    public static String locationApartment = "Apartment";
    public String unifiedSettingsFacilitiesTile = "Facilities";
    public static String AssignedTechniciandsd = "dsdasd adasdsa";
    public static String AssignedTechnicianTest = "Test Brief";
    public static String userNameAut = "automation rpf";
    public static String workGroupGenerallabor = "General labor";
    public static String technicianRaineSydnor = "Raine Sydnor";
    public static String technicianpfautomation = "rpf automation - Adams Station";
    public String cheklistNamePay = "pay";
    public String technicianNagarjuna = "Nagarjuna ch";
    public String workGroupMainTech2 = "Maint tech 2";
    public String workGroupAnytechnician= "Any technician";
    public String fieldNameworkgroupSkill = "Assigned to work group/Skill";


	public static String baseURI = "https://sat-facilities-srapi.realpage.com";
	public static String technicianName = "Adam Smith";
	public static String categoryNameProd="Work group/Skill *";
	public static String technicianName1 = "David Johnson";
	/*<<<<<<< Updated upstream*/
	public static String serverDetails = "jdbc:sqlserver://RCAONECLNSQL017;databaseName=S4341851";
	public static String serverDetails1 = "jdbc:sqlserver://RCAONECLNSQL017;databaseName=S4341842";
	public static String armStrong = "jdbc:sqlserver://RCAONECLNSQL017;databaseName=S4341846";
	public static String anderson = "jdbc:sqlserver://RCAONECLNSQL017;databaseName=S4341845";
	public static String dueDiligence = "jdbc:sqlserver://RCAONECLNSQL017;databaseName=P4341841";
	public static String serverDetailsCassidy = "jdbc:sqlserver://RCAONECLNSQL017;databaseName=S4341849";
	public static String mcTowers = "jdbc:sqlserver://RCAONECLNSQL017;databaseName=S4341870";
    public static String propertyNameAnderson = "Anderson Creek";
	public static String unifiedTemplateSite ="jdbc:sqlserver://RCAONECLNSQL017;databaseName=S4827218";  //>>>> Template Name = 2020 Default Business Model - 4827218

	/*=======
		public String defaultDashboardDropdownValue= "Dashboard default";
		public static String customDashboard ="Auto25510";
		public static String serverDetails="jdbc:sqlserver://RCAONECLNSQL017;databaseName=S4341846";
	>>>>>>> Stashed changes*/
	@DataProvider(name = "TestData") // ,parallel = true)
	public Iterator<Object[]> dataProvider(Method method) {

		System.out.println("counter===" + counter++);
		return new ExcelService().readTestDataFromExcel(getBeanName("TestDataWorkBookName"), "TestData", method.getName());
	}

	public void DeleteRecords(String name) {
		DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
		((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(name);
		try {
			List<Map<String, Object>> list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("DeleteMR"));
		} catch (Exception e) {

		}
	}

	public void DeleteInsRecords(String name) {
		DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
		((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(name);
		try {
			List<Map<String, Object>> list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("DeleteInsTemp"));
		} catch (Exception e) {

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


	public Integer verificationOfData(String fileName)
			throws IOException {

		// downloading the XLS format
		UnzipUtility unzipUtil = new UnzipUtility();
		String path = System.getProperty("user.dir") + File.separator + "\\temp" + File.separator + fileName;

		File directory = new File(path);

		//deleteUnZippedfolder(path);
		/*String startsWith = "Active";
		String fileExtension = "XLSX";
		unzipUtil.unzip(path, startsWith);
		String finalPath = unzipUtil.getMeFullFilePath(path, startsWith, fileExtension);
		System.out.println(finalPath);*/

		File src = new File(path);
		FileInputStream fis = new FileInputStream(src);
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sheet = wb.getSheetAt(0);
		System.out.println("sheet name: " + sheet);

		int rowcount = sheet.getLastRowNum();
		System.out.println("sheet name: " + rowcount);
		//int colcount = sheet.getRow(5).getLastCellNum();
		System.out.println("sheet name: " + sheet);
		System.out.println();
		//deleteZipFile(directory, "Analysis");
		return rowcount;

	}

	public LinkedList<Map<String, String>> getTheExcelData(String fileName)

			throws IOException {

		// downloading the XLS format

		UnzipUtility unzipUtil = new UnzipUtility();

		String path = System.getProperty("user.dir") + File.separator + "\\temp" + File.separator + fileName;

		File src = new File(path);

		FileInputStream fis = new FileInputStream(src);

		XSSFWorkbook wb = new XSSFWorkbook(fis);

		XSSFSheet sheet = wb.getSheetAt(0);

		System.out.println("sheet name: " + sheet);


		int rowcount = sheet.getLastRowNum();

		int colcount = sheet.getRow(5).getLastCellNum();

		LinkedList<Map<String, String>> listofExcelmaps = new LinkedList<Map<String, String>>();

		for (int i = 1; i <= rowcount; i++) {

			LinkedHashMap<String, String> excelmap = new LinkedHashMap<String, String>();

			for (int j = 0; j < colcount; j++) {

				String celldata = sheet.getRow(i).getCell(j).toString();

				if (celldata == null) {

					celldata = " ";

				}

				switch (Integer.toString(j)) {

					case "0":

						excelmap.put("Unit Type", celldata.trim());

						break;

					case "2":

						excelmap.put("Building", celldata.trim());

						break;

					case "4":

						excelmap.put("Unit", celldata.trim());

						break;

				}

			}

			listofExcelmaps.add(excelmap);

			//AtuReports.info("", "Downloaded Grid Excel Format Data: ", listofExcelmaps.toString(), "");

		}

		return listofExcelmaps;

	}


	public void verifyData1(List<List<String>> appData, String excelPath) throws Exception {
		FileInputStream fs = new FileInputStream(excelPath);
		XSSFWorkbook workbook = new XSSFWorkbook(fs);
		XSSFSheet sheet = workbook.getSheetAt(0);

		Iterator<Row> rowIterator = sheet.iterator();
		rowIterator.next(); // Skip header

		int rowIndex = 1;
		while (rowIterator.hasNext()) {
			Row excelRow = rowIterator.next();
			//String appRow = appData.get(rowIndex).get(rowIndex);

			Iterator<Cell> cellIterator = excelRow.cellIterator();
			int cellIndex = 0;

			while (cellIterator.hasNext()) {
				Cell excelCell = cellIterator.next();
				Object appValue = appData.get(rowIndex).get(cellIndex);

				String excelValue = excelCell.getStringCellValue();
				String appStringValue = String.valueOf(appValue);

				if (!excelValue.equals(appStringValue)) {
					System.out.println("Mismatch at row " + rowIndex +
							", column " + cellIndex +
							": Excel value = " + excelValue +
							", App value = " + appStringValue);
				}
				cellIndex++;

			}

			rowIndex++;
		}


		fs.close();
	}

	public void verifyData(String excelPath) throws Exception {
		FileInputStream fs = new FileInputStream(excelPath);
		XSSFWorkbook workbook = new XSSFWorkbook(fs);
		XSSFSheet sheet = workbook.getSheetAt(0);

		Iterator<Row> rowIterator = sheet.iterator();
		rowIterator.next(); // Skip header

		int rowIndex = 0;
		while (rowIterator.hasNext()) {
			Row excelRow = rowIterator.next();


			Iterator<Cell> cellIterator = excelRow.cellIterator();
			int cellIndex = 1;

			while (cellIterator.hasNext()) {
				Cell excelCell = cellIterator.next();


				String excelValue = excelCell.getStringCellValue();

				System.out.println("val" + excelValue);

				/*	System.out.println("Mismatch at row " + rowIndex +
							", column " + cellIndex +
							": Excel value = " + excelValue
							);*/

				cellIndex++;
			}
			rowIndex++;
		}


		fs.close();
	}


	/*public void verifyData0( String excelPath) throws Exception {
		FileInputStream fs = new FileInputStream(excelPath);
		XSSFWorkbook workbook = new XSSFWorkbook(fs);
		XSSFSheet sheet = workbook.getSheetAt(0);

		Iterator<Row> rowIterator = sheet.iterator();
		rowIterator.next(); // Skip header

		int rowIndex = 0;
		while (rowIterator.hasNext()) {
			Row excelRow = rowIterator.next();


			Iterator<Cell> cellIterator = excelRow.cellIterator();
			int cellIndex = 0;

			while (cellIterator.hasNext()) {

				Thread.sleep(1000);
				Cell excelCell = cellIterator.next();
				int cellType = excelCell.getCellType();
				String cellTypeDesc = "BLANK";
				String cellValue = "";
				switch (cellType) {
					case 0:
						cellTypeDesc = "NUMERIC";
						Double doubleValue = excelCell.getNumericCellValue();
						cellValue = doubleValue.toString();
						break;
					case 1:
						cellTypeDesc = "STRING";
						cellValue = excelCell.getStringCellValue();
						break;
					case 2:
						cellTypeDesc = "FORMULA";
						cellValue = excelCell.getCellFormula();
						break;
					case 3:
						cellTypeDesc = "BLANK";
						cellValue = "BLANK";
						break;
					case 4:
						cellTypeDesc = "BOOLEAN";
						boolean booleanValue = excelCell.getBooleanCellValue();
						cellValue = ""+booleanValue;
						break;
					case 5:
						cellTypeDesc = "ERROR";
						byte byteValue = excelCell.getErrorCellValue();
						cellValue = ""+byteValue;
						break;
				}
				//String excelValue = excelCell.getStringCellValue();
				System.out.println("Column " + ++cellIndex + " has value " + cellValue + " of type " + cellTypeDesc);
				cellIndex++;
			}
		}
		fs.close();
	}*/



					/*	System.out.println("Mismatch at row " + rowIndex +
							", column " + cellIndex +
							": Excel value = " + excelValue +
							", App value = " + "");

				cellIndex++;
			}

		}


		fs.close();
	}*/

	public void readWordFile(String fileName) throws Exception {

		String path = System.getProperty("user.dir") + File.separator + "\\Uploads" + File.separator + fileName;

		File src = new File(path);
		FileInputStream fis = new FileInputStream(src);

		XWPFDocument document = new XWPFDocument(fis);
		List<XWPFParagraph> paragraphs = document.getParagraphs();
		for (XWPFParagraph para : paragraphs) {
			System.out.println("DATA WORD" + para.getText());
		}

		fis.close();
		if (src.exists()) {
			src.delete();
		}
	}

	public String[] properties() {

		// Map to store the values
		Map<String, Integer> values = new HashMap<>();

		String keys = "Adams Stations (MN),Akers Lake, Allen Heights, Anderson Creek, Armstrong Ridge (MN), Carter Plaza MN, Cassidy South, Chatham Court, Collins Plaza, Cooper Station";

		String propertyIds = "S4341842,S4341843,S4341844,S4341845,S4341846,S4341847,S4341849,S4686338,S4341850,S4341851";
		List<String> iD = Arrays.asList(propertyIds.split(","));
		List<String> iD1 = Arrays.asList(keys.split(","));
		for (int i = 0; i < iD.size(); i++) {

			String serverDetails = "jdbc:sqlserver://RCAONECLNSQL017;databaseName=" + iD.get(i);


			DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
			((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(serverDetails);
			List<Map<String, Object>> list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("centralInsDB"));

			/*for (String propertyId : keys) {*/
			//String value = list_DB.get(0).toString();
			values.put(iD1.get(i), Integer.parseInt(list_DB.get(0).get("number").toString())); //values.put(propertyId, value);

		}
		System.out.println(values);


		List<Map.Entry<String, Integer>> sortedList = new ArrayList<>(values.entrySet());
		sortedList.sort((a, b) -> b.getValue().compareTo(a.getValue()));

		// Get top 3
		System.out.println("Top 3 Properties by Count:");
		for (int i = 0; i < Math.min(3, sortedList.size()); i++) {
			Map.Entry<String, Integer> entry = sortedList.get(i);
			System.out.println(entry.getKey() + " -> " + entry.getValue());
		}
		System.out.println(sortedList.get(0).getKey());
		System.out.println(sortedList.get(0).getValue().toString());

		int total = values.values().stream().mapToInt(Integer::intValue).sum();
		System.out.println("Total value: " + total);

		String[] siteData = {sortedList.get(0).getKey(), sortedList.get(0).getValue().toString(), sortedList.get(1).getKey(), sortedList.get(1).getValue().toString(),sortedList.get(2).getKey(), sortedList.get(2).getValue().toString(),String.valueOf(total)};
		System.out.println(siteData);
		return siteData;
	}

	public String[] srProperties() {

		// Map to store the values
		Map<String, Integer> values = new HashMap<>();

        String keys = "Adams Stations (MN), Allen Heights, Anderson Creek, Armstrong Ridge, Cooper Station,Garden Court,McClain Barracks,McCully Towers,Reilly Summit,Scott Living";
        String propertyIds = "S4341842,S4341844,S4341845,S4341846,S4341851,S4476658,S4341861,S4341870,S4341871,S4341877";
        List<String> iD = Arrays.asList(propertyIds.split(","));
		List<String> iD1 = Arrays.asList(keys.split(","));
		for (int i = 0; i < iD.size(); i++) {

			String serverDetails = "jdbc:sqlserver://RCAONECLNSQL017;databaseName=" + iD.get(i);

			DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
			((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(serverDetails);
			List<Map<String, Object>> list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("centralSRDB"));

			/*for (String propertyId : keys) {*/
			//String value = list_DB.get(0).toString();
			values.put(iD1.get(i), Integer.parseInt(list_DB.get(0).get("number").toString())); //values.put(propertyId, value);

		}
		System.out.println(values);


		List<Map.Entry<String, Integer>> sortedList = new ArrayList<>(values.entrySet());
		sortedList.sort((a, b) -> b.getValue().compareTo(a.getValue()));

		// Get top 3
		System.out.println("Top 3 Properties by Count:");
		for (int i = 0; i < Math.min(3, sortedList.size()); i++) {
			Map.Entry<String, Integer> entry = sortedList.get(i);
			System.out.println(entry.getKey() + " -> " + entry.getValue());
		}
		System.out.println(sortedList.get(0).getKey());
		System.out.println(sortedList.get(0).getValue().toString());

		int total = values.values().stream().mapToInt(Integer::intValue).sum();
		System.out.println("Total SR value: " + total);

		String[] siteData = {sortedList.get(0).getKey(), sortedList.get(0).getValue().toString(), sortedList.get(1).getKey(), sortedList.get(1).getValue().toString(),sortedList.get(2).getKey(), sortedList.get(2).getValue().toString(),String.valueOf(total)};
		System.out.println(siteData);
		return siteData;
	}

	/**
	 * This method is to create a new inspection with status as dispatched with Standard checklist 'Move in/out Inspection'
	 * @param name
	 * @return
	 */
	public Map<String, String> createINS(String name) {

		Map<String, String> values = new HashMap<>();
		List<Map<String, Object>> list_DB   = new ArrayList<>();
		List<Map<String, Object>> list_DB_2 = new ArrayList<>();
		List<Map<String, Object>> list_DB_3 = new ArrayList<>();

		try {
			DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
			((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(name);

			 list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("insCreation"));
			if (list_DB == null || list_DB.size() <= 0 || list_DB.get(0).get("InspectionsEventID") == null) {
				throw new IllegalStateException("createINS did not return expected rows or InspectionsEventID");
			}

			list_DB_2 = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("getInsID")
					.replace("<InspectionsEventID>", list_DB.get(0).get("InspectionsEventID").toString()));

			 list_DB_3 = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("getInseciID")
					.replace("<inseID>", list_DB_2.get(0).get("inseID").toString()));

			values.put("insID", "IN-" + list_DB_2.get(0).get("insesID").toString().concat("-1"));
			values.put("inseciID", list_DB_3.get(0).get("inseciID").toString());
			values.put("checkListItemName",list_DB_3.get(0).get("inseciName").toString().trim());
		} catch (Exception e) {
			System.out.println("DB Script not executed");
		}
		return values;
	}

	/**
	 * This method is to upload photos to the first row displayed checklist Item of Standard inspection ('Move in/out Inspection') of DB table.
	 * @param name
	 * @param inseciID
	 * @param runCount
	 */
	public void uploadPhotoInINS(String name, String inseciID, int runCount,String propertyID) {
		DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
		((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(name);
		for (int i = 0; i < runCount; i++) {
			try {
				dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("uploadPhotos")
						.replace("<inseciID>", inseciID)
						.replace("<siteID>", propertyID));
			} catch (Exception e) {

			}
		}
	}

	/**
	 * This method is to enable/Disable the AI Agent Flag on Company/PMC level
	 * @param name
	 * @param flagValue
	 * @return
	 */
	public List<Map<String, Object>> enableOrDisableCompanyAIFlag(String name, String flagValue){

		List<Map<String, Object>> list_FlagValue ;

		DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
		((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(name);
		list_FlagValue = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("enableDisableCompanyAIFlag")
				.replace("<value>", flagValue));
		return  list_FlagValue;
    }

	/**
	 * This method checks the status of the unified setting include number of days toggle status and updates to 1 if in case it is 0
	 * @param name
	 */
	public void srIncludeNoOfDaysToggleUpdate(String name){
		List<Map<String, Object>> value;
		List<Map<String,Object>> toggleValue = unifiedSettingSRToggleStatus(name);

		if(toggleValue.get(0).get("includeOnHoldTimesFromDaysOpen").toString().equalsIgnoreCase("false")){
			DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
			((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(name);
			value = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("updateSRToggle")
					.replace("<value>", "1"));
			ValidateData("validate whether stale unit alert toggle is disable","true",value.get(0).get("includeOnHoldTimesFromDaysOpen").toString());
		}
	}

	/**
	 * This method is to get toggle status of the SR Toggle status of unified setting Include no. of days field
	 * @param name
	 * @return
	 */
	public List<Map<String, Object>> unifiedSettingSRToggleStatus(String name){
		List<Map<String, Object>> toggleValue;
		DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
		((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(name);
		toggleValue	= dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("srToggleStatus"));
		return toggleValue;
	}
}


