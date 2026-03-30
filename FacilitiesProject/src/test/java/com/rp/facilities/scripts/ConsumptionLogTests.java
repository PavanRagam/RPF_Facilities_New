package com.rp.facilities.scripts;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.JsonPath;
import com.rp.automation.framework.annotations.AzureTestCaseId;
import com.rp.automation.framework.reports.AtuReports;
import com.rp.automation.framework.util.DBUtil;
import com.rp.facilities.base.BaseTest;
import com.rp.facilities.pages.*;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.testng.annotations.Test;

import java.io.File;
import java.text.ParseException;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.rp.automation.framework.webdriver.Page.explicitWait;
import static io.restassured.RestAssured.given;

public class ConsumptionLogTests extends BaseTest {

    String action="Re-leveled foundation";

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"976321"})
    @Test(priority = 1, description = "New Consumption Log - CreateConsumption Log")
    public void CL_976321() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("976321");
/*

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        ObjectMapper mapper = new ObjectMapper();
        String filePath = System.getProperty("user.dir") + File.separator + "TestData" + File.separator + "sat" + File.separator + "ServiceRequest.json";

        File file1 = new File(filePath);


        String RequestString = "";
        try {
            // read JSON data from file using fileObj and map it using ObjectMapper and TypeReference classes
            Map<String, Object> userData = mapper.readValue(
                    file1, new TypeReference<Map<String, Object>>() {
                    });

            JsonPath.parse(userData).set("$.createDate", "TodayDateTime").jsonString();
            JsonPath.parse(userData).set("$.dueDate", "Today+1").jsonString();

            JSONObject json1 = new JSONObject(userData);

            RequestString = json1.toString();

        } catch (Exception e) {
            // show error message
            e.printStackTrace();
        }
        if (RequestString.contains("TodayDateTime")) {
            String replace = "TodayDateTime";
            String replacement = (LocalDate.now().plusDays(-1).toString());
            do {
                RequestString = RequestString.replace(replace, replacement);
            } while (RequestString.contains(replace));
        }

        if (RequestString.contains("Today+1")) {
            String replace = "Today+1";

            String replacement = (LocalDate.now().plusDays(1).toString());
            do {
                RequestString = RequestString.replace(replace, replacement);
            } while (RequestString.contains(replace));
        }

        //post the ServiceRequests
        String token = loginPage.getAuthorizationCookies("Authorization token value");
        Response res2 = given().
                baseUri(baseURI).
                header("Authorization", "Bearer " + token).
                header("content-type", "application/json").
                log().headers().
                log().all().
                body(RequestString).
                when().
                post("/v1/ServiceRequests?siteId=" + propertyId).

                then().
                log().all().
                assertThat().
                statusCode(200).
                extract().
                response();
        String inputJson2 = res2.asString();
        inputJson2 = inputJson2.substring(1, inputJson2.length() - 1);
        System.out.println("OutPut API Response:" + inputJson2);

        JSONObject jsonObject = new JSONObject(inputJson2);
        String iD = jsonObject.get("resultId").toString();


        Object[] params = new Object[]{iD};
        DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
        ((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(serverDetails);
        List<Map<String, Object>> list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("getUnitNumber"), params);

        List<Object> reservationCreatedAt = list_DB.stream()
                .map(map -> map.get("woWorkOrderNumber")) // get value by key
                .filter(Objects::nonNull) // check if not null
                .collect(Collectors.toList()); // collect to list


        String orderNumber = reservationCreatedAt.toString();
        orderNumber = orderNumber.substring(1, orderNumber.length() - 1);
        System.out.println(orderNumber);
*/

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", unit, "Bathroom", "Appliance", "Clothes dryer", "Dryer area is dirty", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();

        //Click on 'Request Number'
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.addTimeWork("Service category *", "Flooring");
        serviceRequestsPage.addTimeWork("Service item *", "Sub floor");
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        //Verification of Type
        serviceRequestsPage.addTimeWork("Type", "Fertilizer");
        serviceRequestsPage.verifyConsumptionData("Ounces");
        serviceRequestsPage.verifyConsumptionData("Pounds");
        serviceRequestsPage.addTimeWork("Type", "Freon");
        serviceRequestsPage.verifyConsumptionData("Ounces");
        serviceRequestsPage.verifyConsumptionData("Pounds");
        serviceRequestsPage.addTimeWork("Type", "Paint");
        serviceRequestsPage.verifyConsumptionData("Gallons");
        serviceRequestsPage.verifyConsumptionData("Quarts");
        serviceRequestsPage.populateDataAddTimeWork("No");
        loginPage.clickOnLogoutButton();

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"976370"})
    @Test(priority = 1, description = "Edit Consumption Log - Change Fixed radio button [Yes to No, No to Yes]")
    public void CL_976370() throws InterruptedException {
        AtuReports.setTestCaseId("976370");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        ObjectMapper mapper = new ObjectMapper();
        String filePath = System.getProperty("user.dir") + File.separator + "TestData" + File.separator + "sat" + File.separator + "ServiceRequest.json";

        File file1 = new File(filePath);


        String RequestString = "";
        try {
            // read JSON data from file using fileObj and map it using ObjectMapper and TypeReference classes
            Map<String, Object> userData = mapper.readValue(
                    file1, new TypeReference<Map<String, Object>>() {
                    });

            JsonPath.parse(userData).set("$.createDate", "TodayDateTime").jsonString();
            JsonPath.parse(userData).set("$.dueDate", "Today+1").jsonString();

            JSONObject json1 = new JSONObject(userData);

            RequestString = json1.toString();

        } catch (Exception e) {
            // show error message
            e.printStackTrace();
        }
        if (RequestString.contains("TodayDateTime")) {
            String replace = "TodayDateTime";
            String replacement = (LocalDate.now().plusDays(-1).toString());
            do {
                RequestString = RequestString.replace(replace, replacement);
            } while (RequestString.contains(replace));
        }

        if (RequestString.contains("Today+1")) {
            String replace = "Today+1";

            String replacement = (LocalDate.now().plusDays(1).toString());
            do {
                RequestString = RequestString.replace(replace, replacement);
            } while (RequestString.contains(replace));
        }

        //post the ServiceRequests
        String token = loginPage.getAuthorizationCookies("Authorization token value");
        Response res2 = given().
                baseUri(baseURI).
                header("Authorization", "Bearer " + token).
                header("content-type", "application/json").
                log().headers().
                log().all().
                body(RequestString).
                when().
                post("/v1/ServiceRequests?siteId=" + propertyId).

                then().
                log().all().
                assertThat().
                statusCode(200).
                extract().
                response();
        String inputJson2 = res2.asString();
        inputJson2 = inputJson2.substring(1, inputJson2.length() - 1);
        System.out.println("OutPut API Response:" + inputJson2);

        JSONObject jsonObject = new JSONObject(inputJson2);
        String iD = jsonObject.get("resultId").toString();


        Object[] params = new Object[]{iD};
        DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
        ((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(serverDetails);
        List<Map<String, Object>> list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("getUnitNumber"), params);

        List<Object> reservationCreatedAt = list_DB.stream()
                .map(map -> map.get("woWorkOrderNumber")) // get value by key
                .filter(Objects::nonNull) // check if not null
                .collect(Collectors.toList()); // collect to list


        String orderNumber = reservationCreatedAt.toString();
        orderNumber = orderNumber.substring(1, orderNumber.length() - 1);
        System.out.println(orderNumber);

        //11.
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        //.
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.selectUnitNumber("Request Number", orderNumber);

        //Click on 'Request Number'
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWorkSelectTechnician("Chuck Wilson");
        serviceRequestsPage.addTimeWork("Service category *", "Flooring");
        serviceRequestsPage.addTimeWork("Service item *", "Sub floor");
        serviceRequestsPage.addTimeWork("Service action *", "Re-leveled foundation");
        //Verification of Type
        serviceRequestsPage.addTimeWork("Type", "Fertilizer");
        serviceRequestsPage.verifyConsumptionData("Ounces");
        serviceRequestsPage.verifyConsumptionData("Pounds");
        serviceRequestsPage.addTimeWork("Type", "Freon");
        serviceRequestsPage.verifyConsumptionData("Gallons");
        serviceRequestsPage.verifyConsumptionData("Quarts");
        serviceRequestsPage.addTimeWork("Type", "Gasoline");
        serviceRequestsPage.verifyConsumptionData("Gallons");
        serviceRequestsPage.verifyConsumptionData("Quarts");
        serviceRequestsPage.populateDataAddTimeWork("No");

        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");

        ConsumptionLogPage consumptionLogPage = getPageFactory().getPageObject(ConsumptionLogPage.class);
        consumptionLogPage.searchRequestNumber(orderNumber);
        consumptionLogPage.clickOverFlow();
        consumptionLogPage.selectAction("Edit");
        consumptionLogPage.PopulateConsumptionData();
        consumptionLogPage.verifyToastMessage("Consumption Log Edited");
        consumptionLogPage.searchRequestNumber(orderNumber);
        consumptionLogPage.clickOverFlow();
        consumptionLogPage.selectAction("Edit");
        consumptionLogPage.ValidateConsumptionData();

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"977325"})
    @Test(priority = 1, description = "Delete Consumption Log - Delete Fixed Consumption Log")
    public void CL_977235() throws InterruptedException {
        AtuReports.setTestCaseId("977235");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        ObjectMapper mapper = new ObjectMapper();
        String filePath = System.getProperty("user.dir") + File.separator + "TestData" + File.separator + "sat" + File.separator + "ServiceRequest.json";

        File file1 = new File(filePath);


        String RequestString = "";
        try {
            // read JSON data from file using fileObj and map it using ObjectMapper and TypeReference classes
            Map<String, Object> userData = mapper.readValue(
                    file1, new TypeReference<Map<String, Object>>() {
                    });

            JsonPath.parse(userData).set("$.createDate", "TodayDateTime").jsonString();
            JsonPath.parse(userData).set("$.dueDate", "Today+1").jsonString();

            JSONObject json1 = new JSONObject(userData);

            RequestString = json1.toString();

        } catch (Exception e) {
            // show error message
            e.printStackTrace();
        }
        if (RequestString.contains("TodayDateTime")) {
            String replace = "TodayDateTime";
            String replacement = (LocalDate.now().plusDays(-1).toString());
            do {
                RequestString = RequestString.replace(replace, replacement);
            } while (RequestString.contains(replace));
        }

        if (RequestString.contains("Today+1")) {
            String replace = "Today+1";

            String replacement = (LocalDate.now().plusDays(1).toString());
            do {
                RequestString = RequestString.replace(replace, replacement);
            } while (RequestString.contains(replace));
        }

        //post the ServiceRequests
        String token = loginPage.getAuthorizationCookies("Authorization token value");
        Response res2 = given().
                baseUri(baseURI).
                header("Authorization", "Bearer " + token).
                header("content-type", "application/json").
                log().headers().
                log().all().
                body(RequestString).
                when().
                post("/v1/ServiceRequests?siteId=" + propertyId).

                then().
                log().all().
                assertThat().
                statusCode(200).
                extract().
                response();
        String inputJson2 = res2.asString();
        inputJson2 = inputJson2.substring(1, inputJson2.length() - 1);
        System.out.println("OutPut API Response:" + inputJson2);

        JSONObject jsonObject = new JSONObject(inputJson2);
        String iD = jsonObject.get("resultId").toString();


        Object[] params = new Object[]{iD};
        DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
        ((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(serverDetails);
        List<Map<String, Object>> list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("getUnitNumber"), params);

        List<Object> reservationCreatedAt = list_DB.stream()
                .map(map -> map.get("woWorkOrderNumber")) // get value by key
                .filter(Objects::nonNull) // check if not null
                .collect(Collectors.toList()); // collect to list


        String orderNumber = reservationCreatedAt.toString();
        orderNumber = orderNumber.substring(1, orderNumber.length() - 1);
        System.out.println(orderNumber);

        //11.
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        //.
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.selectUnitNumber("Request Number", orderNumber);

        //Click on 'Request Number'
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWorkSelectTechnician("Chuck Wilson");
        serviceRequestsPage.addTimeWork("Service category *", "Appliance");
        serviceRequestsPage.addTimeWork("Service item *", "Clothes dryer");
        serviceRequestsPage.addTimeWork("Service action *", "Cleaned clothes dryer area");
        //Verification of Type
        serviceRequestsPage.addTimeWork("Type", "Fertilizer");
        serviceRequestsPage.verifyConsumptionData("Ounces");
        serviceRequestsPage.verifyConsumptionData("Pounds");
        serviceRequestsPage.addTimeWork("Type", "Freon");
        serviceRequestsPage.verifyConsumptionData("Gallons");
        serviceRequestsPage.verifyConsumptionData("Quarts");
        serviceRequestsPage.addTimeWork("Type", "Gasoline");
        serviceRequestsPage.verifyConsumptionData("Gallons");
        serviceRequestsPage.verifyConsumptionData("Quarts");
        serviceRequestsPage.populateDataAddTimeWork("No");

        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");

        ConsumptionLogPage consumptionLogPage = getPageFactory().getPageObject(ConsumptionLogPage.class);
        consumptionLogPage.searchRequestNumber(orderNumber);
        consumptionLogPage.clickOverFlow();
        consumptionLogPage.selectAction("Delete");
        consumptionLogPage.verifyToastMessage("Consumption Log Deleted");
        consumptionLogPage.searchRequestNumber(orderNumber);
        consumptionLogPage.verifyNoRecord();
        loginPage.clickOnLogoutButton();

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"976371","976321"})
    @Test(priority = 1, description = "New Consumption Log - CreateConsumption Log")
    public void CL_976371() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("976371");


        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "101", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
            serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();

        //Click on 'Request Number'
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.addTimeWork("Service category *", "Flooring");
        serviceRequestsPage.addTimeWork("Service item *", "Sub floor");
        serviceRequestsPage.addTimeWork("Service action *", action);
        //Verification of Type

        serviceRequestsPage.addTimeWork("Type", "Paint");
        serviceRequestsPage.verifyConsumptionData("Gallons");
        serviceRequestsPage.verifyConsumptionData("Quarts");
        serviceRequestsPage.populateDataAddTimeWork("No");

        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");
        ConsumptionLogPage consumptionLogPage = getPageFactory().getPageObject(ConsumptionLogPage.class);
        consumptionLogPage.searchRequestNumber(no);
        consumptionLogPage.clickOverFlow();
        consumptionLogPage.selectAction("Edit");
        consumptionLogPage.EnterText("AutoTestData");
        consumptionLogPage.ClickSubmit();
        consumptionLogPage.searchRequestNumber(no);
        consumptionLogPage.VerifyTextInGrid(8, "AutoTestData");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"977240","977235"})
    @Test(priority = 1, description = "Delete Consumption Log - Delete Consumption Log with Comments")
    public void CL_977240() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("977240");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "101", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();

        //Click on 'Request Number'
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.addTimeWork("Service category *", "Flooring");
        serviceRequestsPage.addTimeWork("Service item *", "Sub floor");
        serviceRequestsPage.addTimeWork("Service action *", action);
        //Verification of Type

        serviceRequestsPage.addTimeWork("Type", "Paint");
        serviceRequestsPage.verifyConsumptionData("Gallons");
        serviceRequestsPage.verifyConsumptionData("Quarts");
        serviceRequestsPage.populateDataAddTimeWork("No");

        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");
        ConsumptionLogPage consumptionLogPage = getPageFactory().getPageObject(ConsumptionLogPage.class);
        consumptionLogPage.searchRequestNumber(no);
        consumptionLogPage.clickOverFlow();
        consumptionLogPage.selectAction("Edit");
        consumptionLogPage.EnterText("AutoTestData");
        consumptionLogPage.ClickSubmit();
        consumptionLogPage.searchRequestNumber(no);
        consumptionLogPage.VerifyTextInGrid(8, "AutoTestData");
        consumptionLogPage.sleep();
        consumptionLogPage.clickOverFlow();
        consumptionLogPage.selectAction("Delete");
        consumptionLogPage.verifyToastMessage("Consumption Log Deleted");
        consumptionLogPage.searchRequestNumber(no);
        consumptionLogPage.verifyNoRecord();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"977180"})
    @Test(priority = 1, description = "Edit Consumption Log - Change the Unit of Measure field")
    public void CL_977180() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("977180");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "101", "Bathroom", "Appliance", "Clothes dryer", "Dryer area is dirty", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();

        //Click on 'Request Number'
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.addTimeWork("Service category *", "Flooring");
        serviceRequestsPage.addTimeWork("Service item *", "Sub floor");
        serviceRequestsPage.addTimeWork("Service action *", "Re-leveled foundation");
        //Verification of Type

        serviceRequestsPage.addTimeWork("Type", "Paint");
        serviceRequestsPage.verifyConsumptionData("Gallons");
        serviceRequestsPage.verifyConsumptionData("Quarts");
        serviceRequestsPage.populateDataAddTimeWork("No");

        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");
        ConsumptionLogPage consumptionLogPage = getPageFactory().getPageObject(ConsumptionLogPage.class);
        consumptionLogPage.searchRequestNumber(no);
        consumptionLogPage.VerifyTextInGrid(5, "0.00 Gallons 0.00 Quarts");
        consumptionLogPage.clickOverFlow();
        consumptionLogPage.selectAction("Edit");
        consumptionLogPage.EnterText("AutoTestData");
        consumptionLogPage.sleep();
        consumptionLogPage.selectDropDown(consumptionLogPage.typeDropDown, consumptionLogPage.typeDropDownOptions, "Fertilizer");
        consumptionLogPage.sleep();
        consumptionLogPage.sendKeys(consumptionLogPage.poundsText, "1", "entered the pounds");
        consumptionLogPage.sendKeys(consumptionLogPage.ouncesText, "1", "entered the pounds");

        consumptionLogPage.ClickSubmit();
        consumptionLogPage.searchRequestNumber(no);
        consumptionLogPage.VerifyTextInGrid(5, "1.00 Pounds 1.00 Ounces");

    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"976367", "976368", "977180","976370"})
    @Test(priority = 1, description = "Edit Consumption Log - Change the Type")
    public void CL_976367() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("976367");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1",  name2,"Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();

        //Click on 'Request Number'
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.addTimeWork("Service category *", "Flooring");
        serviceRequestsPage.addTimeWork("Service item *", "Sub floor");
        serviceRequestsPage.addTimeWork("Service action *", action);
        //Verification of Type

        serviceRequestsPage.addTimeWork("Type", "Paint");
        serviceRequestsPage.verifyConsumptionData("Gallons");
        serviceRequestsPage.verifyConsumptionData("Quarts");
        serviceRequestsPage.populateDataAddTimeWork("No");

        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");
        ConsumptionLogPage consumptionLogPage = getPageFactory().getPageObject(ConsumptionLogPage.class);
        consumptionLogPage.searchRequestNumber(no);
        consumptionLogPage.VerifyTextInGrid(5, "0.00 Gallons 0.00 Quarts");
        consumptionLogPage.clickOverFlow();
        consumptionLogPage.selectAction("Edit");
        consumptionLogPage.EnterText("AutoTestData");
        consumptionLogPage.sleep();
        consumptionLogPage.selectDropDown(consumptionLogPage.typeDropDown, consumptionLogPage.typeDropDownOptions, "Fertilizer");
        consumptionLogPage.sleep();
        consumptionLogPage.sendKeys(consumptionLogPage.poundsText, "1", "entered the pounds");
        consumptionLogPage.sendKeys(consumptionLogPage.ouncesText, "1", "entered the pounds");

        consumptionLogPage.ClickSubmit();
        consumptionLogPage.searchRequestNumber(no);
        consumptionLogPage.VerifyTextInGrid(5, "1.00 Pounds 1.00 Ounces");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"976368"})
    @Test(priority = 1, description = "Edit Consumption Log - Change the Type")
    public void CL_976368() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("976368");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", unit, "Bathroom", "Appliance", "Clothes dryer", "Dryer area is dirty", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();

        //Click on 'Request Number'
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.addTimeWork("Service category *", "Flooring");
        serviceRequestsPage.addTimeWork("Service item *", "Sub floor");
        serviceRequestsPage.addTimeWork("Service action *", "Re-leveled foundation");
        //Verification of Type

        serviceRequestsPage.addTimeWork("Type", "Paint");
        serviceRequestsPage.verifyConsumptionData("Gallons");
        serviceRequestsPage.verifyConsumptionData("Quarts");
        serviceRequestsPage.populateDataAddTimeWork("No");

        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");
        ConsumptionLogPage consumptionLogPage = getPageFactory().getPageObject(ConsumptionLogPage.class);
        consumptionLogPage.searchRequestNumber(no);
        consumptionLogPage.VerifyTextInGrid(5, "0.00 Gallons 0.00 Quarts");
        consumptionLogPage.clickOverFlow();
        consumptionLogPage.selectAction("Edit");
        consumptionLogPage.EnterText("AutoTestData");
        consumptionLogPage.sleep();
        consumptionLogPage.selectDropDown(consumptionLogPage.typeDropDown, consumptionLogPage.typeDropDownOptions, "Fertilizer");
        consumptionLogPage.sleep();
        consumptionLogPage.sendKeys(consumptionLogPage.poundsText, "1", "entered the pounds");
        consumptionLogPage.sendKeys(consumptionLogPage.ouncesText, "1", "entered the pounds");

        consumptionLogPage.ClickSubmit();
        consumptionLogPage.searchRequestNumber(no);
        consumptionLogPage.VerifyTextInGrid(5, "1.00 Pounds 1.00 Ounces");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"976369", "984117"})
    @Test(priority = 1, description = "Edit Consumption Log - Remove value on Quantity Used field")
    public void CL_976369() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("976369");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");


        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", unit, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();

        //Click on 'Request Number'
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.Wait();
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.addTimeWork("Service category *", "Flooring");
        serviceRequestsPage.addTimeWork("Service item *", "Sub floor");

        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.VerifyConsumptionLog("false");
        serviceRequestsPage.addTimeWork("Service action *", action);
        serviceRequestsPage.VerifyConsumptionSection();

        //Verification of Type

        serviceRequestsPage.addTimeWork("Type", "Paint");
        serviceRequestsPage.verifyConsumptionData("Gallons");
        serviceRequestsPage.verifyConsumptionData("Quarts");
        serviceRequestsPage.populateDataAddTimeWork("No");

        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");
        ConsumptionLogPage consumptionLogPage = getPageFactory().getPageObject(ConsumptionLogPage.class);
        consumptionLogPage.searchRequestNumber(no);
        consumptionLogPage.VerifyTextInGrid(5, "0.00 Gallons 0.00 Quarts");
        consumptionLogPage.clickOverFlow();
        consumptionLogPage.selectAction("Edit");
        consumptionLogPage.EnterText("AutoTestData");
        consumptionLogPage.sleep();
        consumptionLogPage.selectDropDown(consumptionLogPage.typeDropDown, consumptionLogPage.typeDropDownOptions, "Fertilizer");
        consumptionLogPage.sleep();
        consumptionLogPage.sendKeys(consumptionLogPage.poundsText, "1", "entered the pounds");
        consumptionLogPage.sendKeys(consumptionLogPage.ouncesText, "1", "entered the pounds");

        consumptionLogPage.ClickSubmit();
        consumptionLogPage.searchRequestNumber(no);
        consumptionLogPage.VerifyTextInGrid(5, "1.00 Pounds 1.00 Ounces");

        consumptionLogPage.clickOverFlow();
        consumptionLogPage.selectAction("Edit");
        consumptionLogPage.EnterText("AutoTestData");
        consumptionLogPage.sleep();
        consumptionLogPage.selectDropDown(consumptionLogPage.typeDropDown, consumptionLogPage.typeDropDownOptions, "Fertilizer");
        consumptionLogPage.sleep();
        consumptionLogPage.sendKeys(consumptionLogPage.poundsText, "0", "entered the pounds");
        consumptionLogPage.sendKeys(consumptionLogPage.ouncesText, "0", "entered the Ounces");
        consumptionLogPage.ClickSubmit();

        consumptionLogPage.searchRequestNumber(no);
        consumptionLogPage.VerifyTextInGrid(5, "0.00 Pounds 0.00 Ounces");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"976267"})
    @Test(priority = 1, description = "Add Time Worked - Consumption Log Required Disabled")
    public void CL_976267() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("976267");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", name2, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();

        //Click on 'Request Number'
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.addTimeWork("Service category *", "Flooring");
        serviceRequestsPage.addTimeWork("Service item *", "Sub floor");

        serviceRequestsPage.addTimeWork("Service action *", "Resealed cracked flooring");
        serviceRequestsPage.VerifyConsumptionLog("false");

        serviceRequestsPage.populateDataAddTimeWork("No");
        serviceRequestsPage.validateTimeWorkedGrid(technicianName);
        serviceRequestsPage.clickActivity();

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"976170"})
    @Test(priority = 1, description = "Consumption Log List View - Search by using Request Number")
    public void CL_976170() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("976170");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");

        ConsumptionLogPage consumptionLogPage = getPageFactory().getPageObject(ConsumptionLogPage.class);

        consumptionLogPage.selectUnitNumber("Request Number", "128");

        consumptionLogPage.validateDynamicTable("3", "128");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"976171"})
    @Test(priority = 1, description = "Consumption Log List View - Search by using Technician")
    public void CL_976171() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("976171");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");

        ConsumptionLogPage consumptionLogPage = getPageFactory().getPageObject(ConsumptionLogPage.class);

        consumptionLogPage.selectUnitNumber("Technician", "Adam");

        consumptionLogPage.validateDynamicTable("7", "adam");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"976266","976365"})
    @Test(priority = 1, description = "Create Time Worked with Consumption Log")
    public void CL_976266() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("976266");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", unit, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.Wait();
        //Click on 'Request Number'
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.addTimeWork("Service category *", "Flooring");
        serviceRequestsPage.addTimeWork("Service item *", "Sub floor");
        serviceRequestsPage.addTimeWork("Service action *", action);

        serviceRequestsPage.addTimeWork("Type", "Paint");
        serviceRequestsPage.verifyConsumptionData("Gallons");
        serviceRequestsPage.verifyConsumptionData("Quarts");
        serviceRequestsPage.sendKeys(serviceRequestsPage.quartsTxt, "21", "");
        serviceRequestsPage.populateDataAddTimeWork("No");
serviceRequestsPage.Wait();
        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");
        ConsumptionLogPage consumptionLogPage = getPageFactory().getPageObject(ConsumptionLogPage.class);
        consumptionLogPage.searchRequestNumber(no);
        consumptionLogPage.VerifyTextInGrid(5, "5.00 Gallons 1.00 Quarts");
        consumptionLogPage.clickOverFlow();
        consumptionLogPage.selectAction("Edit");
        consumptionLogPage.EnterText("AutoTestData");
        consumptionLogPage.sleep();
        consumptionLogPage.ClickSubmit();

        consumptionLogPage.searchRequestNumber(no);
        consumptionLogPage.VerifyTextInGrid(5, "5.00 Gallons 1.00 Quarts");
        consumptionLogPage.Wait();


        leftMenu.clickOnSRIcon();
        //leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(2);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", unit, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        no = serviceRequestsPage.requestNumber();

        //Click on 'Request Number'
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.addTimeWork("Service category *", "Flooring");
        serviceRequestsPage.addTimeWork("Service item *", "Sub floor");
        serviceRequestsPage.addTimeWork("Service action *", action);

        serviceRequestsPage.addTimeWork("Type", "Freon");
        serviceRequestsPage.verifyConsumptionData("Ounces");
        serviceRequestsPage.verifyConsumptionData("Pounds");
        serviceRequestsPage.sendKeys(serviceRequestsPage.ouncesTxt, "16", "");
        serviceRequestsPage.populateDataAddTimeWork("No");

        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");
        ConsumptionLogPage consumptionLogPage1 = getPageFactory().getPageObject(ConsumptionLogPage.class);
        consumptionLogPage1.searchRequestNumber(no);
        consumptionLogPage1.VerifyTextInGrid(5, "1.00 Pounds 0.00 Ounces");
        consumptionLogPage1.clickOverFlow();
        consumptionLogPage1.selectAction("Edit");
        consumptionLogPage1.EnterText("AutoTestData");
        consumptionLogPage1.sleep();
        consumptionLogPage1.ClickSubmit();

        consumptionLogPage1.searchRequestNumber(no);
        consumptionLogPage1.VerifyTextInGrid(5, "1.00 Pounds 0.00 Ounces");
        consumptionLogPage1.Wait();

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"976235"})
    @Test(priority = 1, description = "Consumption Log List View - Sort the Column tables")
    public void CL_976235() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("976235");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ConsumptionLogPage consumptionLogPage = getPageFactory().getPageObject(ConsumptionLogPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");
        explicitWait(4);
        consumptionLogPage.clickOnShowEntries();
        consumptionLogPage.sortByColumnName("Type", "1");
        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");
        explicitWait(4);
        consumptionLogPage.clickOnShowEntries();
        consumptionLogPage.sortByColumnName("Number", "3");
        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");
        explicitWait(4);
        consumptionLogPage.clickOnShowEntries();
        consumptionLogPage.sortByColumnName("Location", "4");
        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");
        explicitWait(4);
        consumptionLogPage.clickOnShowEntries();
        consumptionLogPage.sortByColumnName("Fixed", "6");
       /* leftMenu.clickAndSwitchToLeftMenu("Consumption Log");
        explicitWait(4);
        consumptionLogPage.clickOnShowEntries();
        consumptionLogPage.sortByColumnName("Technician", "7");*/
        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");
        explicitWait(4);
        consumptionLogPage.clickOnShowEntries();
        consumptionLogPage.sortByDateColumn("Date", "2");
        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");
        explicitWait(4);
        consumptionLogPage.clickOnShowEntries();
        consumptionLogPage.sortByQuantityColumn("Quantity", "5");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"976278","976322"})
    @Test(priority = 1, description = "Create Time Worked with Consumption Log")
    public void CL_976278() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("976278");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", unit, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");


        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();

        //Click on 'Request Number'
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.addTimeWork("Service category *", "Flooring");
        serviceRequestsPage.addTimeWork("Service item *", "Sub floor");
        serviceRequestsPage.addTimeWork("Service action *", action);

        serviceRequestsPage.addTimeWork("Type", "Paint");
        serviceRequestsPage.verifyConsumptionData("Gallons");
        serviceRequestsPage.verifyConsumptionData("Quarts");
        serviceRequestsPage.sendKeys(serviceRequestsPage.quartsTxt, "21", "");
        serviceRequestsPage.sendKeys(serviceRequestsPage.commentsTxt,"Auto","");
        serviceRequestsPage.populateDataAddTimeWork("No");

        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");
        ConsumptionLogPage consumptionLogPage = getPageFactory().getPageObject(ConsumptionLogPage.class);
        consumptionLogPage.searchRequestNumber(no);
        String date=consumptionLogPage.Date();
        consumptionLogPage.VerifyTextInGrid(5, "5.00 Gallons 1.00 Quarts");
        consumptionLogPage.VerifyTextInGrid(2, date);
        consumptionLogPage.VerifyTextInGrid(1, "Paint");
        consumptionLogPage.VerifyTextInGrid(3, no);
        consumptionLogPage.VerifyTextInGrid(4, "1-101");
        consumptionLogPage.VerifyTextInGrid(6, "No");
        consumptionLogPage.VerifyTextInGrid(7, techSmith);
        consumptionLogPage.VerifyTextInGrid(8, "Auto");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"976319"})
    @Test(priority = 1, description = "New Consumption Log - Create Consumption Log without Quanty used being entered")
    public void CL_976319() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("976319");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", unit, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();

        //Click on 'Request Number'
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.addTimeWork("Service category *", "Flooring");
        serviceRequestsPage.addTimeWork("Service item *", "Sub floor");
        serviceRequestsPage.addTimeWork("Service action *", action);


        serviceRequestsPage.populateDataAddTimeWork("No");
        explicitWait(3);
        leftMenu.clickOnConsumptionLogIcon();
        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");
        ConsumptionLogPage consumptionLogPage = getPageFactory().getPageObject(ConsumptionLogPage.class);
        consumptionLogPage.searchRequestNumber(no);
        String date=consumptionLogPage.Date();
        consumptionLogPage.VerifyTextInGrid(5, "0.00 Pounds 0.00 Ounces");
        consumptionLogPage.VerifyTextInGrid(2, date);
        consumptionLogPage.VerifyTextInGrid(1, "Freon");
        consumptionLogPage.VerifyTextInGrid(3, no);
        consumptionLogPage.VerifyTextInGrid(4, "1-101");
        consumptionLogPage.VerifyTextInGrid(6, "No");
        consumptionLogPage.VerifyTextInGrid(7, "A smith");
        consumptionLogPage.VerifyTextInGrid(8, "");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1033298"})
    @Test(priority = 1, description = "New Consumption Log - Create new consumption log on SR assigned to All Unit - One Request")
    public void CL_1033298() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1033298");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithDiffTypes("All", "1", "103", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "Y","N","N","N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();

        //Click on 'Request Number'
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.addTimeWork("Service category *", "Flooring");
        serviceRequestsPage.addTimeWork("Service item *", "Sub floor");
        serviceRequestsPage.addTimeWork("Service action *", action);

        serviceRequestsPage.addTimeWork("Type", "Paint");
        serviceRequestsPage.verifyConsumptionData("Gallons");
        serviceRequestsPage.verifyConsumptionData("Quarts");
        serviceRequestsPage.sendKeys(serviceRequestsPage.quartsTxt, "21", "");
        serviceRequestsPage.sendKeys(serviceRequestsPage.commentsTxt,"Auto","");
        serviceRequestsPage.populateDataAddTimeWork("No");

        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");
        ConsumptionLogPage consumptionLogPage = getPageFactory().getPageObject(ConsumptionLogPage.class);
        consumptionLogPage.searchRequestNumber(no);
        String date=consumptionLogPage.Date();
        consumptionLogPage.VerifyTextInGrid(5, "5.00 Gallons 1.00 Quarts");
        consumptionLogPage.VerifyTextInGrid(2, date);
        consumptionLogPage.VerifyTextInGrid(1, "Paint");
        consumptionLogPage.VerifyTextInGrid(3, no);
        consumptionLogPage.VerifyTextInGrid(4, "All Units");
        consumptionLogPage.VerifyTextInGrid(6, "No");
        consumptionLogPage.VerifyTextInGrid(7, techSmith);
        consumptionLogPage.VerifyTextInGrid(8, "Auto");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1033299"})
    @Test(priority = 1, description = "New Consumption Log - Create new consumption log on SR assigned to Multiple Unit - One Request")
    public void CL_1033299() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1033299");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestMultipleUnit("Multiple units - each unit", "N", "1", unit, "102 - Dustin Robnett", "104", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email","N","N","N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();

        //Click on 'Request Number'
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.addTimeWork("Service category *", "Flooring");
        serviceRequestsPage.addTimeWork("Service item *", "Sub floor");
        serviceRequestsPage.addTimeWork("Service action *", action);

        serviceRequestsPage.addTimeWork("Type", "Paint");
        serviceRequestsPage.verifyConsumptionData("Gallons");
        serviceRequestsPage.verifyConsumptionData("Quarts");
        serviceRequestsPage.sendKeys(serviceRequestsPage.quartsTxt, "21", "");
        serviceRequestsPage.sendKeys(serviceRequestsPage.commentsTxt,"Auto","");
        serviceRequestsPage.populateDataAddTimeWork("No");

        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");
        ConsumptionLogPage consumptionLogPage = getPageFactory().getPageObject(ConsumptionLogPage.class);
        consumptionLogPage.searchRequestNumber(no);
        String date=consumptionLogPage.Date();
        consumptionLogPage.VerifyTextInGrid(5, "5.00 Gallons 1.00 Quarts");
        consumptionLogPage.VerifyTextInGrid(2, date);
        consumptionLogPage.VerifyTextInGrid(1, "Paint");
        consumptionLogPage.VerifyTextInGrid(3, no);
        consumptionLogPage.VerifyTextInGrid(4, "Multiple Units");
        consumptionLogPage.VerifyTextInGrid(6, "No");
        consumptionLogPage.VerifyTextInGrid(7, techSmith);
        consumptionLogPage.VerifyTextInGrid(8, "Auto");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1033300"})
    @Test(priority = 1, description = "New Consumption Log - Create new consumption log on SR assigned to Apartment")
    public void CL_1033300() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1033300");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.ClickNewRequest("click on New Request button");
        serviceRequestsPage.selectType("Apartment");
        serviceRequestsPage.verifyFieldsEnabled();
        serviceRequestsPage.CreateApartment("Y","Appliance","Clothes dryer","Dryer area is dirty","N","");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        explicitWait(10);
        //Click on 'Request Number'

        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWorkSelectTechnician("Bob Smith");
        serviceRequestsPage.addTimeWork("Service category *", "Appliance");
        serviceRequestsPage.addTimeWork("Service item *", "Clothes dryer");
        serviceRequestsPage.addTimeWork("Service action *", "Cleaned clothes dryer area");

        serviceRequestsPage.addTimeWork("Type", "Freon");
        serviceRequestsPage.verifyConsumptionData("Gallons");
        serviceRequestsPage.verifyConsumptionData("Quarts");
        serviceRequestsPage.sendKeys(serviceRequestsPage.quartsTxt, "21", "");
        serviceRequestsPage.sendKeys(serviceRequestsPage.commentsTxt,"Auto","");
        serviceRequestsPage.populateDataAddTimeWork("No");

        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");
        ConsumptionLogPage consumptionLogPage = getPageFactory().getPageObject(ConsumptionLogPage.class);
        consumptionLogPage.searchRequestNumber(no);
        String date=consumptionLogPage.Date();
        consumptionLogPage.VerifyTextInGrid(5, "5.00 Gallons 1.00 Quarts");
        consumptionLogPage.VerifyTextInGrid(2, date);
        consumptionLogPage.VerifyTextInGrid(1, "Freon");
        consumptionLogPage.VerifyTextInGrid(3, no);
        consumptionLogPage.VerifyTextInGrid(4, "Apt 101");
        consumptionLogPage.VerifyTextInGrid(6, "No");
        consumptionLogPage.VerifyTextInGrid(7, "Bob Smith");
        consumptionLogPage.VerifyTextInGrid(8, "Auto");
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1341373"})
    @Test(priority = 1, description = "Set Consumption Log module as the default page in RPF")
    public void CL_1341373() throws InterruptedException {
        AtuReports.setTestCaseId("1341373");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        explicitWait(5);
        leftMenu.verifyDropdownToggle("Consumption Log");
        explicitWait(5);
        leftMenu.clickOnConsumptionLogIcon();

        ConsumptionLogPage consumptionLogPage = getPageFactory().getPageObject(ConsumptionLogPage.class);
        consumptionLogPage.makeConsumptionLogDefaultPage();

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(5);
        consumptionLogPage.validateDefaultPage();

        leftMenu.verifyDropdownToggle("Dashboard");
        explicitWait(5);
        leftMenu.clickOnDashboardIcon();
        dashBoardPage.makeDashboardDefaultPage();
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(5);
        dashBoardPage.validateDefaultPage();
    }
    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"976371","976321","977240"})
    @Test(priority = 1, description = "New Consumption Log - CreateConsumption Log")
    public void CL_Prod_976371() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("976371");


        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
       // loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
         ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.returnUnit("occupiedUnit");
        String[] infoList = serviceRequestsPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        String sUnit1 = infoList[1].split("-")[1].trim();
        serviceRequestsPage.selectSRValues();
        serviceRequestsPage.createServiceRequestWithOutAssetProd("N", "1", name2, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "N", "");
        serviceRequestsPage.clickToast();
        // serviceRequestsPage.validateFieldLocationSectionValues(propertyProd, building + "-" + sUnit, building + " " + "Studio");
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);

        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        //  serviceRequestsPage.addTimeWork(group, "Maint tech 1");
        serviceRequestsPage.AssignBillTechWgp();
        serviceRequestsPage.addTimeWorkProd("Service action *");
        //serviceRequestsPage.addTimeWorkSelectTechnician("MSR User");
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        //Verification of Type

        serviceRequestsPage.addTimeWork("Type", "Paint");
        serviceRequestsPage.verifyConsumptionData("Pounds");
        serviceRequestsPage.verifyConsumptionData("Ounces");
        serviceRequestsPage.populateDataAddTimeWork("No");

        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");
        ConsumptionLogPage consumptionLogPage = getPageFactory().getPageObject(ConsumptionLogPage.class);
        consumptionLogPage.searchRequestNumber(no);
        consumptionLogPage.clickOverFlow();
        consumptionLogPage.selectAction("Edit");
        consumptionLogPage.EnterText("AutoTestData");
        consumptionLogPage.ClickSubmit();
        consumptionLogPage.searchRequestNumber(no);
        explicitWait(2);
        consumptionLogPage.VerifyTextInGrid(8, "AutoTestData");

        consumptionLogPage.sleep();
        consumptionLogPage.clickOverFlow();
        consumptionLogPage.selectAction("Delete");
        consumptionLogPage.verifyToastMessage("Consumption Log Deleted");
        consumptionLogPage.searchRequestNumber(no);
        explicitWait(2);
        consumptionLogPage.verifyNoRecord();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"976367", "976368", "977180","976370"})
    @Test(priority = 1, description = "Edit Consumption Log - Change the Type")
    public void CL_Prod_976367() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("976367");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.returnUnit("occupiedUnit");
        String[] infoList = serviceRequestsPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        String sUnit1 = infoList[1].split("-")[1].trim();
        serviceRequestsPage.selectSRValues();
        serviceRequestsPage.createServiceRequestWithOutAssetProd("N", "1", name2, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "N", "");
        serviceRequestsPage.clickToast();
        // serviceRequestsPage.validateFieldLocationSectionValues(propertyProd, building + "-" + sUnit, building + " " + "Studio");
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);

        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        //  serviceRequestsPage.addTimeWork(group, "Maint tech 1");
        serviceRequestsPage.AssignBillTechWgp();
        serviceRequestsPage.addTimeWorkProd("Service action *");
        //serviceRequestsPage.addTimeWorkSelectTechnician("MSR User");
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");

        //Verification of Type


        serviceRequestsPage.addTimeWork("Type", "Freon");
        serviceRequestsPage.verifyConsumptionData("Pounds");
        serviceRequestsPage.verifyConsumptionData("Ounces");
        serviceRequestsPage.populateDataAddTimeWork("No");

        leftMenu.clickAndSwitchToLeftMenu("Consumption Log");
        ConsumptionLogPage consumptionLogPage = getPageFactory().getPageObject(ConsumptionLogPage.class);
        consumptionLogPage.searchRequestNumber(no);
        consumptionLogPage.VerifyTextInGrid(5, "0.00 Pounds 0.00 Ounces");
        consumptionLogPage.clickOverFlow();
        consumptionLogPage.selectAction("Edit");
        consumptionLogPage.EnterText("AutoTestData");
        consumptionLogPage.sleep();
        consumptionLogPage.selectDropDown(consumptionLogPage.typeDropDown, consumptionLogPage.typeDropDownOptions, "Fertilizer");
        consumptionLogPage.sleep();
        consumptionLogPage.sendKeys(consumptionLogPage.poundsText, "1", "entered the pounds");
        consumptionLogPage.sendKeys(consumptionLogPage.ouncesText, "1", "entered the pounds");

        consumptionLogPage.ClickSubmit();
        consumptionLogPage.searchRequestNumber(no);
        consumptionLogPage.VerifyTextInGrid(5, "1.00 Pounds 1.00 Ounces");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"976172"})
    @Test(priority = 1, description = "Consumption Log List View - Export to Excel")
    public void CL_976172() throws Exception {
        AtuReports.setTestCaseId("976172");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        explicitWait(5);
        leftMenu.clickOnConsumptionLogIcon();
        ConsumptionLogPage consumptionLogPage = getPageFactory().getPageObject(ConsumptionLogPage.class);
        String path = System.getProperty("user.dir") + File.separator + "\\temp";
        File file = new File(path);
        String cLTitleCount = consumptionLogPage.consumptionLogTitleCount.getText();
        String substringToRemove = "Consumption Logs";
        String newString = cLTitleCount.replace(substringToRemove, "").trim();
        System.out.println("Consumption Logs application count " + newString);
        consumptionLogPage.click(consumptionLogPage.consumptionLogExportToExcelBtn, "");
        explicitWait(5);
        int count = verificationOfData("Consumption Log.xlsx");
        System.out.println("excel " + count);
        consumptionLogPage.ValidateData("Verify the Count matched excel to the application",newString, String.valueOf(count));
        consumptionLogPage.verifyConsumptionLogExcelHeaders(System.getProperty("user.dir") + File.separator + "\\temp" + File.separator + "Consumption Log.xlsx");
        deleteZipFile(file, "Consumption");
        explicitWait(5);
        String no = consumptionLogPage.getFirstRowThirdColumnText();
        consumptionLogPage.searchRequestNumber(no);
        cLTitleCount = consumptionLogPage.consumptionLogTitleCount.getText();
        substringToRemove = "Consumption Log";
        newString = cLTitleCount.replace(substringToRemove, "").trim();
        System.out.println("Consumption Logs application count " + newString);
        consumptionLogPage.click(consumptionLogPage.consumptionLogExportToExcelBtn, "");
        explicitWait(5);
        count = verificationOfData("Consumption Log.xlsx");
        System.out.println("excel " + count);
        consumptionLogPage.ValidateData("Verify the Count matched excel to the application",newString, String.valueOf(count));
        consumptionLogPage.verifyConsumptionLogExcelHeaders(System.getProperty("user.dir") + File.separator + "\\temp" + File.separator + "Consumption Log.xlsx");
        deleteZipFile(file, "Consumption");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2248085"})
    @Test(priority = 2, description = "Verify that the feature refreshes every time Consumption Log is clicked on the left pane")
    public void CL_2248085() throws Exception {
        AtuReports.setTestCaseId("2248085");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        explicitWait(5);
        leftMenu.clickOnConsumptionLogIcon();
        ConsumptionLogPage consumptionLogPage = getPageFactory().getPageObject(ConsumptionLogPage.class);

        Map<String, Object> data = consumptionLogPage.validateConsumptionLogPage();
        System.out.println("Total Title Count: " + data.get("totalTitleCount"));
        System.out.println("clNumbers: " + data.get("clNumbers"));

        consumptionLogPage.clickSortButtonByIndex(6);
        List<String> clNumbers = consumptionLogPage.getAllCLNumbers();
        System.out.println("Ascending numbers " + clNumbers);
        boolean notequal = clNumbers.equals(data.get("clNumbers"));
        consumptionLogPage.ValidateContainsData("Consumption Log numbers are not equal after changing the sorting order", "true", String.valueOf(!notequal));

        leftMenu.clickOnConsumptionLogIcon();
        explicitWait(3);
        data = consumptionLogPage.validateConsumptionLogPage();
        List<String> reqIds = consumptionLogPage.getAllCLNumbers();
        boolean equal = reqIds.equals(data.get("clNumbers"));
        consumptionLogPage.ValidateContainsData("Consumprion logs numbers are exactly equal after refreshing the page", "true", String.valueOf(equal));


    }
}