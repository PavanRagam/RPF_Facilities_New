package com.rp.facilities.scripts;

import com.rp.automation.framework.annotations.AzureTestCaseId;
import com.rp.automation.framework.reports.AtuReports;
import com.rp.automation.framework.util.DBUtil;
import com.rp.facilities.base.BaseTest;
import com.rp.facilities.pages.*;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.testng.annotations.Test;

import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;

import static com.rp.automation.framework.webdriver.Page.explicitWait;
import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.replaceFiltersWith;

public class ServiceRequestsTests extends BaseTest {

    public String locationType = "Single unit";
    public String buildingNo1 = "1";
    public String buildingNo6 = "6";
    public String locationValue101 = "1-101";
    public String locationValue201 = "2-201";
    public String unitNumber12 = "12";
    public String bldgUnitNo606 = "606 - Joe Henderson";
    public String bldgUnitNo102 = "102 - Chris Gillis";
    public String bldgUnitNo111 = "111 - David Winter";
    public String bldgUnitNo110 = "110 - Samantha Trenton";
    public String bldgUnitNo109 = "109 - Beverly Lee";
    public String bldgUnitNo106 = "106 - NIta Hollier";
    public String bldgUnitNo103 = "103";
    public String serviceCategoryFloor = "Flooring";
    public String itemSubFloor = "Sub floor";
    public String issueFloorOther = "Floor-other problem";
    public String sourceEmail = "Email";
    public String problemBathroom = "Bathroom";
    public String priorityEmergency = "1 - Emergency";
    public String priorityRoutine = "3 - Routine";
    public String generalTabLocationValue102 = "1-102";
    public String generalTabLocationValue111 = "1-111";
    public String generalTabLocationValue110 = "1-110";
    public String generalTabLocationValue109 = "1-109";
    public String generalTabLocationValue103 = "1-103";
    public String generalTabFloorPlan1 = "1A";
    public String generalTabFloorPlanRancher  = "1A- rancher NUE";
    public String entryNotes = "No Pet Warnings, No Additional Comments";
    public String permissionEnterAnyTime = "Enter any time";
    public String permissionEnterByAppointment = "Enter by appointment only";
    public String permissionCallEntry = "Call for entry";
    public String permissionCallBefore = "Call before entering";
    public String inprogStatus = "In progress";
    public String workGroup = "Any technician";
    public String localTechnician = "rpf automation";
    public String residentFirstNameMitch = "Mitch";
    public String residentLastName = "Caldwell";
    public String residentMiddleName = "Retro";
    public String residentFullNameMitch = "Mitch Retro Caldwell";
    public String residentFirstNameChris = "Chris";
    public String residentLastNameGillis = "Gillis";
    public String residentFirstAndLastNameChris = "Chris Gillis";
    public String residentLastAndFirstNameGillis = "Gillis Chris";
    public String CooperStationBuildingNo02="2";
    public String CooperStationUnitNo02="25 - Mathew Cal";



    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1021550", "1063772"})
    @Test(priority = 1, description = "Create a service request for a Single unit that is occupied")
    public void SR_1021550() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1021550");

      /*  LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);*/

        /*ObjectMapper mapper = new ObjectMapper();
        String filePath = System.getProperty("user.dir") + File.separator + "TestData" + File.separator + "sat" + File.separator + "ServiceRequest.json";

        File file1 = new File(filePath);


        String RequestString = "";
        try {
            // read JSON data from file using fileObj and map it using ObjectMapper and TypeReference classes
            Map<String, Object> userData = mapper.readValue(
                    file1, new TypeReference<Map<String, Object>>() {
                    });


            userData.put("serviceRequestId", "321");
            try (FileWriter file = new FileWriter(file1)) {
                file.write(userData.toString());
                System.out.println("success");
            }
            catch (Exception e) {
            }
        }
        catch (Exception e) {
        }
*/

          /*  JSONObject json1 = new JSONObject(userData);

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
        }*/

        //post the ServiceRequests
        /*String token = loginPage.getAuthorizationCookies("Authorization token value");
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
        System.out.println(orderNumber);*/

    /*    //11.
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        //12.
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.selectUnitNumber("Request Number", orderNumber);

        //Click on 'Request Number'
        serviceRequestsPage.clickUnit();

        serviceRequestsPage.validateFields();
       serviceRequestsPage.validateFieldLocationSectionValues(propertyName,"1-101","One Bed/One Bath");

        serviceRequestsPage.validateFieldRequestInfoValues("","","");
        //serviceRequestsPage.validateFieldValues("Single unit");
        serviceRequestsPage.clickActivityTab();

        //serviceRequestsPage.validateColor();*/

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "101", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "Y");

        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);

        // serviceRequestsPage.validateFields();
        serviceRequestsPage.validateFieldLocationSectionValues(propertyName, "1-101", "One Bed/One Bath");
        // serviceRequestsPage.validateFieldRequestInfoValues("", "(000) 000-0000", "realpage.com");
        // serviceRequestsPage.validateFieldValues("Single unit", "5 - Low", "Flooring", "Pet Warnings:none@blackhole.realpage.com, No Additional Comments", "Y");
        serviceRequestsPage.clickActivityTab();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1021552"})
    @Test(priority = 1, description = "Create a service request for Common area")
    public void SR_1021552() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1021552");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

    /*    ObjectMapper mapper = new ObjectMapper();
        String filePath = System.getProperty("user.dir") + File.separator + "TestData" + File.separator + "sat" + File.separator + "SRCMNArea.json";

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
        //11.
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        //12.
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);


        serviceRequestsPage.createServiceRequestCommonArea("Common area", "N", "Building 1", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "Y", "");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.validateFields("");
        serviceRequestsPage.clickActivityTab();
        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.ClickNewRequest("click on New Request button");
        serviceRequestsPage.selectType("Common area");
        serviceRequestsPage.verifyFieldsEnabled();

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1021553", "1021561"})
    @Test(priority = 1, description = " Create a service request for Multiple units - each unit")
    public void SR_1021553() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1021553");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

       /* ObjectMapper mapper = new ObjectMapper();
        String filePath = System.getProperty("user.dir") + File.separator + "TestData" + File.separator + "sat" + File.separator + "SRMultiUnit.json";

        File file1 = new File(filePath);

        //Update the Json file with Required Data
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
                header("Authorization", "Bearer " + token ).
                header("content-type", "application/json").
                log().headers().
                log().all().
                body(RequestString).
                when().
                post("/v1/ServiceRequests?siteId="+propertyId).

                then().
                log().all().
                assertThat().
                statusCode(200).
                extract().
                response();
        String inputJson2 = res2.asString();
       */
       /*  inputJson2=inputJson2.substring(1,inputJson2.length()-1);
        System.out.println("OutPut API Response:"+inputJson2);

        //  JSONObject jsonObject = new JSONObject(inputJson2);

        for(int i=0;i<4;i++) {
            String iD = JsonPath.read(inputJson2, "$.[" + i + "].resultId").toString();

            System.out.println("ID"+(i)+":" + iD);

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
            System.out.println(orderNumber);*/

        //11.
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        //12.
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestMultipleUnit("Multiple units - each unit", "N", "1", name2, "102", "104", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "N", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        explicitWait(3);
        serviceRequestsPage.validateFields("SingleUnit");
        explicitWait(3);
        serviceRequestsPage.clickActivityTab();

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Cancel Request");
        serviceRequestsPage.clickAsideSubmitBtn();
        explicitWait(2);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.validateCompleteStatus("Canceled");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        explicitWait(8);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Canceled", "Canceled", "Updated by user. Canceled; Reason: N/A");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1021561"})
    @Test(priority = 1, description = "Cancel a service request via SR List - Reason canceled not required")
    public void SR_1021561() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1021561");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Cooper Station");
/*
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

        //11.*/
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        //12.
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        serviceRequestsPage.sleep();
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "2", "09", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        //Click on 'Request Number'

        serviceRequestsPage.verifyRequest("Cancel Request");
        serviceRequestsPage.clickAsideSubmitBtn();

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.validateCompleteStatus("Canceled");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.Wait();
        serviceRequestsPage.Wait();
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Canceled", "Canceled", "Updated by user. Canceled; Reason: N/A");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1021562"})
    @Test(priority = 1, description = "Complete a service request via SR List - no required actions")
    public void SR_1021562() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1021562");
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

        //11.
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
*/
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
        serviceRequestsPage.verifyRequest("Complete Request");
        explicitWait(5);
        serviceRequestsPage.click(serviceRequestsPage.addLnk, "");
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWork("Service action *", "Re-leveled foundation");
        serviceRequestsPage.addTimeWorkSelectTechnician(technicianName);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.sendKeys(serviceRequestsPage.addTimeNotesText, "Auto", "");
        serviceRequestsPage.sendKeys(serviceRequestsPage.hoursEditText, "1", "");
        serviceRequestsPage.sendKeys(serviceRequestsPage.minutesEditText, "0", "");
        serviceRequestsPage.scrollDown();
        serviceRequestsPage.jsClick(serviceRequestsPage.submittedEditButton, "click on Submit button");
        boolean flag = serviceRequestsPage.inventoryChk.isSelected();
        if (!flag) {
            serviceRequestsPage.moveToElement(serviceRequestsPage.inventoryChk);
        }
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickCompleteAsideSubmit();

        explicitWait(2);
        //   leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.clickCompleted();
        explicitWait(2);
        serviceRequestsPage.validateCompleteStatus("Completed Past 7 Days");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.colorValidation();
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.verifyCompleteRecord("Completed", "Complete", "Updated by User");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1021564", "1021563", "1063856", "102155"})
    @Test(priority = 1, description = "Add a time worked entry on service request - Use Actual time worked")
    public void SR_1021564() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1021564");

       /* LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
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
*/
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        explicitWait(2);
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        serviceRequestsPage.advanceFilterSearchCriteria("101");
        //serviceRequestsPage.selectUnitNumber("Unit Number", "2-101B1");
        serviceRequestsPage.validateDynamicTable("2", "101");

        serviceRequestsPage.selectUnitNumber("Unit Number", "10");
        serviceRequestsPage.validateDynamicTable("2", "10");
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(2);
        serviceRequestsPage.searchText("101");
        serviceRequestsPage.validateDynamicTable("2", "101");
        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.searchText("10");
        serviceRequestsPage.validateDynamicTable("2", "10");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.searchText("101");
        serviceRequestsPage.validateDynamicTable("2", "101");

        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", name2, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();

        serviceRequestsPage.validateFieldLocationSectionValues(propertyName, "1-101", "One Bed/One Bath");
        // serviceRequestsPage.validateFieldRequestInfoValues("", "(000) 000-0000", "realpage.com");
        // serviceRequestsPage.validateFieldValues("Single unit", "5 - Low", "Flooring", "Pet Warnings:none@blackhole.realpage.com, No Additional Comments", "Y");
        serviceRequestsPage.clickActivityTab();

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);

        //Click on 'Request Number'
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWork("Service action *", "Re-leveled foundation");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.sendKeys(serviceRequestsPage.addTimeNotesText, "Auto", "");
        serviceRequestsPage.populateDataAddTimeWork("No");
        serviceRequestsPage.validateTimeWorkedGrid(techSmith);
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Time worked added");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1021563"})
    @Test(priority = 1, description = "Advanced filter - Search for service requests using unit number")
    public void SR_1021563() throws InterruptedException {
        AtuReports.setTestCaseId("1021563");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        //11.
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        //12.
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.advanceFilterSearchCriteria("101");
        //serviceRequestsPage.selectUnitNumber("Unit Number", "2-101B1");
        serviceRequestsPage.validateDynamicTable("2", "101");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063856"})
    @Test(priority = 1, description = "[SR Basic Find] Search for service requests by Unit number - Building Off")
    public void SR_1063856() throws InterruptedException {
        AtuReports.setTestCaseId("1063856");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        //11.
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        //12.
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        serviceRequestsPage.selectUnitNumber("Unit Number", "10");
        serviceRequestsPage.validateDynamicTable("2", "10");
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(2);
        serviceRequestsPage.searchText("101");
        serviceRequestsPage.validateDynamicTable("2", "101");
        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.searchText("10");
        serviceRequestsPage.validateDynamicTable("2", "10");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.searchText("101");
        serviceRequestsPage.validateDynamicTable("2", "101");

    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063778"})
    @Test(priority = 1, description = "Create a service request - SR date created is in the future")
    public void SR_1063778() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063778");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", unit, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "Y");
        serviceRequestsPage.clickToast();
        serviceRequestsPage.refresh();
        serviceRequestsPage.Wait();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        serviceRequestsPage.validateFieldLocationSectionValues(propertyName, "1-101", "One Bed/One Bath");
        // serviceRequestsPage.validateFieldRequestInfoValues(name, "(000) 000-0000", "realpage.com");
        //serviceRequestsPage.validateFieldValues("Single unit", "5 - Low", "Flooring", "Pet Warnings:none@blackhole.realpage.com, No Additional Comments", "Y");
        serviceRequestsPage.clickActivityTab();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.sleep();
        serviceRequestsPage.selectUnitNumber("Request Number", no);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063820"})
    @Test(priority = 1, description = "Add a time worked using the actual time worked - Time worked spent is not required")
    public void SR_1063820() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063820");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", name2, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "Y");
        serviceRequestsPage.clickToast();
        serviceRequestsPage.refresh();
        serviceRequestsPage.Wait();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        /* leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.Wait();
        serviceRequestsPage.clickUnit();*/
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Maint tech 1");
        serviceRequestsPage.addTimeWorkSelectTechnician("David Johnson");
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.ClickLaborStandards();
        serviceRequestsPage.ValidateLaborStandards("Name of work group");
        serviceRequestsPage.ValidateLaborStandards("Regular hourly labor rate");
        serviceRequestsPage.ValidateLaborStandards("On call hourly labor rate");
        serviceRequestsPage.ValidateLaborStandards("External contractor");
        serviceRequestsPage.ValidateLaborStandards("Bill charge to resident");
        serviceRequestsPage.ValidateLaborStandards("Charge to resident");
        serviceRequestsPage.populateDataAddTimeWork("N");
        serviceRequestsPage.sleep();
        serviceRequestsPage.validateTimeWorkedDetails("David Johnson", "$8.00", "1 hour 10 min", "1:10 hours", "No", "Repaired loose flooring", "$0.00","$8.00");
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Time worked added");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();
        // serviceRequestsPage.click(serviceRequestsPage.tabTime,"");
        serviceRequestsPage.VerifyTimeWorked("David Johnson (Maint tech 1)", "1 hours, 10 minutes");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063821"})
    @Test(priority = 1, description = "Add a time worked using the actual date and time of work performed using labor rate - Time worked spent is not required")
    public void SR_1063821() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063821");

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
        /*serviceRequestsPage.refresh();
        serviceRequestsPage.Wait();*/
        String no = serviceRequestsPage.requestNumber();
      /*  System.out.println("Number" + no);
        leftMenu.clickOnSRIcon();*/
        // leftMenu.clickAndSwitchToLeftMenu("Service Requests");
       /* serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();*/
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.UseActualDate();
        serviceRequestsPage.addTimeWork(group, "Maint tech 1");
        serviceRequestsPage.addTimeWorkSelectTechnician("David Johnson");
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.ClickLaborStandards();

        serviceRequestsPage.ValidateLaborStandards("Name of work group");
        serviceRequestsPage.ValidateLaborStandards("Regular hourly labor rate");
        serviceRequestsPage.ValidateLaborStandards("On call hourly labor rate");
        serviceRequestsPage.ValidateLaborStandards("External contractor");
        serviceRequestsPage.ValidateLaborStandards("Bill charge to resident");
        serviceRequestsPage.ValidateLaborStandards("Charge to resident");
        serviceRequestsPage.SelectTime("12:15 AM", "N");

        serviceRequestsPage.validateTimeWorkedDetails("David Johnson", "$2.00", "0 hour 15 min", "0:15 hours", "No", "Repaired loose flooring", "$0.00","$2.00");
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Time worked added");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.VerifyTimeWorked("David Johnson (Maint tech 1)", "0 hours, 15 minutes");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063822"})
    @Test(priority = 1, description = "Add a time worked using On-Call rate - Time worked spent is required")
    public void SR_1063822() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063822");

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
        System.out.println("Number" + no);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.UseActualDate();
        serviceRequestsPage.addTimeWork(group, "Maint tech 1");
        serviceRequestsPage.addTimeWorkSelectTechnician("David Johnson");
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.ClickLaborStandards();

        serviceRequestsPage.ValidateLaborStandards("Name of work group");
        serviceRequestsPage.ValidateLaborStandards("Regular hourly labor rate");
        serviceRequestsPage.ValidateLaborStandards("On call hourly labor rate");
        serviceRequestsPage.ValidateLaborStandards("External contractor");
        serviceRequestsPage.ValidateLaborStandards("Bill charge to resident");
        serviceRequestsPage.ValidateLaborStandards("Charge to resident");
        serviceRequestsPage.SelectTime("12:15 AM", "Y");

        serviceRequestsPage.validateTimeWorkedDetails("David Johnson", "$3.00", "0 hour 15 min", "0:15 hours", "Yes", "Repaired loose flooring", "$0.00","$3.00");
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Time worked added");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.VerifyTimeWorked("David Johnson (Maint tech 1)", "0 hours, 15 minutes");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063769"})
    @Test(priority = 1, description = "[Building OFF] Create a service request using the Single type of request - Unit is occupied")
    public void SR_1063769() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063769");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameShepard);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("Y", "1", "103A - Molly Hart", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");

        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        //serviceRequestsPage.validateFieldLocationSectionValues("Garden Court", "14", "1 Bedroom, 1 Bath");
        //  serviceRequestsPage.validateFieldRequestInfoValues("Kai Lowe", "+19713976591", "none@blackhole.realpage.com");
        //serviceRequestsPage.validateFieldValues("Single unit", "5 - Preventative", "Flooring", "No Pet Warnings, No Additional Comments", "Q");
        serviceRequestsPage.clickActivityTab();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063845"})
    @Test(priority = 1, description = "Add related request on a Single type of request")
    public void SR_1063845() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063845");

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
        System.out.println("Number" + no);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Add Related Request");
        serviceRequestsPage.AddRelatedRequest("Flooring", "Sub floor", "Floor-other problem", "5 - Low", "na");
        serviceRequestsPage.verifyToastMessage("Related request added!");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickActivityTab();

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063843","2757306"})
    @Test(priority = 1, description = "Reopen a completed request assigned to Single Unit")
    public void SR_1063843() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063843");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "101 - John Hayworth", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
       /* System.out.println("Number" + no);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
       explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();*/
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();
      /*  serviceRequestsPage.clickTime();
        serviceRequestsPage.moveToElement(serviceRequestsPage.inventoryChk);
        serviceRequestsPage.jsClick(serviceRequestsPage.inventoryChk, "click check box");

        serviceRequestsPage.clickOnCompleteAside();*/
        serviceRequestsPage.clickCompleted();
        explicitWait(4);
        serviceRequestsPage.validateCompleteStatus("Completed Past 7 Days");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.verifyReOpenRequest("Re-open request","SRPageICon");
        serviceRequestsPage.verifyReOpenRequestFieldValues(no, "1-101", "Floor-other problem");
        serviceRequestsPage.jsClick(serviceRequestsPage.reOpenSubmitBtn, "");
        explicitWait(10);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Re-opened", "In progress", "Re-opened by user");
        explicitWait(2);
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.UseActualDate();
        serviceRequestsPage.addTimeWork(group,"Any technician");
        serviceRequestsPage.addTimeWork("Service action *","Re-leveled foundation");
        serviceRequestsPage.addTimeWorkSelectTechnician(technicianName);
        serviceRequestsPage.SelectTime("12:15 AM", "Y");
        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, " general tab");
        explicitWait(2);
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.click(serviceRequestsPage.completeSubmitButton, "submit button");
        explicitWait(2);
        serviceRequestsPage.verifyToastMessage("Request completed!");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063847"})
    @Test(priority = 1, description = "Bulk cancel related requests")
    public void SR_1063847() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063847");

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
        System.out.println("Number" + no);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Add Related Request");
        // serviceRequestsPage.AddRelatedRequest("Appliance","Cook top","Cook top dirty","5 - Low");
        serviceRequestsPage.AddRelatedRequest("Flooring", "Sub floor", "Floor-other problem", "5 - Low", "na");

        serviceRequestsPage.verifyToastMessage("Related request added!");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(5);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.Wait();
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Add Related Request");
        //serviceRequestsPage.AddRelatedRequest("Appliance","Cook top","Cook top dirty","5 - Low");
        serviceRequestsPage.AddRelatedRequest("Flooring", "Sub floor", "Floor-other problem", "5 - Low", "na");

        serviceRequestsPage.verifyToastMessage("Related request added!");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Add Related Request");
        //serviceRequestsPage.AddRelatedRequest("Appliance","Cook top","Cook top dirty","5 - Low");
        serviceRequestsPage.AddRelatedRequest("Flooring", "Sub floor", "Floor-other problem", "5 - Low", "na");

        serviceRequestsPage.verifyToastMessage("Related request added!");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("View Related Request");
        serviceRequestsPage.BulkCancel();
        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.validateCompleteStatus("Canceled");
        no = no.substring(0, no.length() - 2);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.VerifyStatus("Canceled");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063837"})
    @Test(priority = 1, description = "Bulk complete service requests")
    public void SR_1063837() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063837");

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
        System.out.println("Number" + no);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Add Related Request");
        //serviceRequestsPage.AddRelatedRequest("Appliance","Cook top","Cook top dirty","5 - Low");
        serviceRequestsPage.AddRelatedRequest("Flooring", "Sub floor", "Floor-other problem", "5 - Low", "na");

        serviceRequestsPage.verifyToastMessage("Related request added!");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Add Related Request");
        // serviceRequestsPage.AddRelatedRequest("Appliance","Cook top","Cook top dirty","5 - Low");
        serviceRequestsPage.AddRelatedRequest("Flooring", "Sub floor", "Floor-other problem", "5 - Low", "na");

        serviceRequestsPage.verifyToastMessage("Related request added!");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Add Related Request");
        //serviceRequestsPage.AddRelatedRequest("Appliance","Cook top","Cook top dirty","5 - Low");
        serviceRequestsPage.AddRelatedRequest("Flooring", "Sub floor", "Floor-other problem", "5 - Low", "na");
        serviceRequestsPage.verifyToastMessage("Related request added!");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        no = no.substring(0, no.length() - 2);

        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.BulkActiveComplete();
        serviceRequestsPage.verifyToastMessage("Request completed!");

        serviceRequestsPage.clickCompleted();
        explicitWait(15);
        serviceRequestsPage.validateCompleteStatus("Completed This Month");

        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.VerifyStatus("Complete");
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.verifyCompleteRecord("Completed", "Complete", "Completed from Bulk SR Activity");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063823"})
    @Test(priority = 1, description = "Complete related requests in View Related Requests - No required Actions")
    public void SR_1063823() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063823");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "02", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        leftMenu.sleep();
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Add Related Request");
        //  serviceRequestsPage.AddRelatedRequest("Appliance","Cook top","Cook top dirty","5 - Low");
        serviceRequestsPage.AddRelatedRequest("Flooring", "Sub floor", "Floor-other problem", "5 - Low", "na");

        serviceRequestsPage.verifyToastMessage("Related request added!");
        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Add Related Request");
        //serviceRequestsPage.AddRelatedRequest("Appliance","Cook top","Cook top dirty","5 - Low");
        serviceRequestsPage.AddRelatedRequest("Flooring", "Sub floor", "Floor-other problem", "5 - Low", "na");
        serviceRequestsPage.verifyToastMessage("Related request added!");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Add Related Request");
        // serviceRequestsPage.AddRelatedRequest("Appliance","Cook top","Cook top dirty","5 - Low");
        serviceRequestsPage.AddRelatedRequest("Flooring", "Sub floor", "Floor-other problem", "5 - Low", "na");

        serviceRequestsPage.verifyToastMessage("Related request added!");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("View Related Request");
        serviceRequestsPage.BulkComplete();

        serviceRequestsPage.verifyToastMessage("4 Requests Completed!");
        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.validateCompleteStatus("Completed This Month");
        no = no.substring(0, no.length() - 2);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.VerifyStatus("Complete");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954204"})
    @Test(priority = 1, description = "Complete a service request - Responsed on date and time are required")
    public void SR_954204() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954204");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN = "00";
        String serialNumber = "00";
        inventoryPage.click(inventoryPage.newInventoryButton, "Click on Inventory button");
        nSN = inventoryPage.addInventory("whirlpool", "White", "Square Yard", "WH1", "Appliance", "Disposal", "5150.000 - Advertising", "Y", "N");
        inventoryPage.verifyToastMessage("Inventory added successfully!");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        System.out.println("NSN" + nSN);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.editInventory("Quantity On-Hand");
        serialNumber = inventoryPage.quantityOnHand("Y");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", name, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.VerifyRules();
        /**
         * Time Work is made as non-mandatory to complete the SR Request - commenting the below code of lines
         */
        serviceRequestsPage.verifyToastMessage("Time worked entry is required.");
        System.out.println("nO+" + serialNumber);
        serviceRequestsPage.CompleteAsideSubmit("Appliance", "Disposal", nSN, serialNumber, "WH1");

        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWork("Service action *", "Resealed cracked flooring");
        serviceRequestsPage.addTimeWorkSelectTechnician(technicianName);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.CompleteDataAddTimeWork();
        serviceRequestsPage.verifyToastMessage("Time worked has been successfully added!");
        serviceRequestsPage.ClickAsideSubmitPop();
        serviceRequestsPage.verifyToastMessage("Request completed!");
        explicitWait(4);
        serviceRequestsPage.clickCompleted();
        //serviceRequestsPage.tabComplete.click();
        explicitWait(4);
        explicitWait(2);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        explicitWait(2);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.verifyCompleteRecord("Completed", "Complete", "Updated by User");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063855", "954204"})
    @Test(priority = 1, description = "Complete related requests - Required actions are enabled")
    public void SR_1063855() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063855");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        explicitWait(6);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN = "00";
        String serialNumber = "00";
        explicitWait(5);
        inventoryPage.click(inventoryPage.newInventoryButton, "Click on Inventory button");
        nSN = inventoryPage.addInventory("Whirlpool", "White", "Square Yard", "WH1", "Flooring", "Sub floor", "5150.000 - Advertising", "Y", "N");
        inventoryPage.verifyToastMessage("Inventory added successfully!");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        System.out.println("NSN" + nSN);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.editInventory("Quantity On-Hand");
        serialNumber = inventoryPage.quantityOnHand("Y");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "101 - John Hayworth", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        leftMenu.clickOnSRIcon();
        //leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();

        serviceRequestsPage.verifyRequest("Add Related Request");
        // serviceRequestsPage.AddRelatedRequest("Appliance","Cook top","Cook top dirty","4 - Make ready");
        serviceRequestsPage.AddRelatedRequest("Flooring", "Sub floor", "Floor-other problem", "4 - Make ready", "na");

        serviceRequestsPage.verifyToastMessage("Related request added!");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(4);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        explicitWait(6);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("View Related Request");
        explicitWait(3);
        serviceRequestsPage.ClickInComplete();
        serviceRequestsPage.EnterData();


        serviceRequestsPage.VerifyRules();
        serviceRequestsPage.verifyToastMessage("Time worked entry is required.");
        System.out.println("nO+" + serialNumber);
        serviceRequestsPage.CompleteAsideSubmit("Flooring", "Sub floor", nSN, serialNumber, "WH1");

        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWork("Service action *", "Resealed cracked flooring");
        serviceRequestsPage.addTimeWorkSelectTechnician(technicianName);
        serviceRequestsPage.addNotesToTimeWork();
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.CompleteDataAddTimeWork();
        serviceRequestsPage.verifyToastMessage("Time worked has been successfully added!");
        explicitWait(3);
        serviceRequestsPage.clickPopup();
        serviceRequestsPage.verifyToastMessage("Request completed!");
        serviceRequestsPage.Wait();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.clickCompletedTab();
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        explicitWait(6);
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.verifyCompleteRecord("Completed", "Complete", "Updated by User");

    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063824"})
    @Test(priority = 1, description = "Edit the existing time worked")
    public void SR_1063824() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063824");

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
        System.out.println("Number" + no);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.Wait();
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.UseActualDate();
        serviceRequestsPage.addTimeWork(group, "Maint tech 1");
        serviceRequestsPage.addTimeWorkSelectTechnician("David Johnson");
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.addNotesToTimeWork();
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.ClickLaborStandards();

        serviceRequestsPage.ValidateLaborStandards("Name of work group");
        serviceRequestsPage.ValidateLaborStandards("Regular hourly labor rate");
        serviceRequestsPage.ValidateLaborStandards("On call hourly labor rate");
        serviceRequestsPage.ValidateLaborStandards("External contractor");
        serviceRequestsPage.ValidateLaborStandards("Bill charge to resident");
        serviceRequestsPage.ValidateLaborStandards("Charge to resident");
        serviceRequestsPage.SelectTime("12:15 AM", "Y");
        serviceRequestsPage.Wait();
        serviceRequestsPage.validateTimeWorkedDetails("David Johnson", "$3.00", "0 hour 15 min", "0:15 hours", "Yes", "Repaired loose flooring", "$0.00","$3.00");

        serviceRequestsPage.EditTimeWork("Edit");
        serviceRequestsPage.addTimeWork(group, "Maint tech 2");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.SelectTime("1:00 AM", "S");

        serviceRequestsPage.validateTimeWorkedDetails(techSmith, "$2.50", "0 hour 15 min", "0:15 hours", "No", "Repaired loose flooring", "$0.00","$2.50");

        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Time worked edited");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);

        serviceRequestsPage.clickUnit();
        serviceRequestsPage.VerifyTimeWorked("Adam Smith (Maint tech 2)", "0 hours, 15 minutes");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063833"})
    @Test(priority = 1, description = "Add a note while canceling a service request - Reason canceled is required")
    public void SR_1063833() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063833");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "101 - John Hayworth", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "4 - Make ready", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyRequest("Cancel Request");
        serviceRequestsPage.ClickCancelUnit();
        serviceRequestsPage.sleep();
        leftMenu.clickOnSRIcon();


        serviceRequestsPage.clickCompleted();
        explicitWait(3);
        serviceRequestsPage.validateCompleteStatus("Canceled");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        //serviceRequestsPage.VerifyStatus("Canceled");
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickActivity();

        serviceRequestsPage.verifyCancelRecord("Canceled", "Canceled", "Updated by user. Canceled; Reason: Duplicate request");
        serviceRequestsPage.verifyCompleteRecord("Canceled", "Canceled", " entered the cancel request text");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063835"})
    @Test(priority = 1, description = "Complete an in progress service request - Time worked is required")
    public void SR_1063835() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063835");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN = "00";
        String serialNumber = "00";

        inventoryPage.click(inventoryPage.newInventoryButton, "");
        nSN = inventoryPage.addInventory("Whirlpool", "White", "Square Yard", invLoc, "Flooring", "Sub floor", "5150.000 - Advertising", "Y", "N");
        inventoryPage.verifyToastMessage("Inventory added successfully!");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        System.out.println("NSN" + nSN);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.editInventory("Quantity On-Hand");
        serialNumber = inventoryPage.quantityOnHand("Y");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "105", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.Wait();
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
      /*  serviceRequestsPage.VerifyRules();
        serviceRequestsPage.verifyToastMessage("Time worked entry is required.");*/
        System.out.println("nO+" + serialNumber);
        serviceRequestsPage.CompleteAsideSubmit("Flooring", "Sub floor", nSN, serialNumber, "WH1");

        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWork("Service action *", "Resealed cracked flooring");
        serviceRequestsPage.addTimeWorkSelectTechnician(technicianName);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.CompleteDataAddTimeWork();
        serviceRequestsPage.verifyToastMessage("Time worked has been successfully added!");

        serviceRequestsPage.ClickSubmitPopup();
        serviceRequestsPage.verifyToastMessage("Request completed!");

        serviceRequestsPage.clickCompleted();
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.validateCompleteStatus("Completed Past 7 Days");
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.verifyCompleteRecord("Completed", "Complete", "Updated by User");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063836"})
    @Test(priority = 1, description = "Complete an on hold service request - Inventory used is required")
    public void SR_1063836() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063836");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN = "00";
        String serialNumber = "00";
        inventoryPage.click(inventoryPage.newInventoryButton, "");
        nSN = inventoryPage.addInventory("whirlpool", "White", "Square Yard", invLoc, "Flooring", "Sub floor", "5150.000 - Advertising", "Y", "N");
        inventoryPage.verifyToastMessage("Inventory added successfully!");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        System.out.println("NSN" + nSN);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.editInventory("Quantity On-Hand");
        serialNumber = inventoryPage.quantityOnHand("Y");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "103", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        explicitWait(10);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.Wait();
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        // serviceRequestsPage.VerifyRules();
        // serviceRequestsPage.verifyToastMessage("Time worked entry is required.");
        System.out.println("nO+" + serialNumber);
        try {
            if (serviceRequestsPage.responseMethodDropdown.isDisplayed()) {
                serviceRequestsPage.click(serviceRequestsPage.responseMethodDropdown, "");
                explicitWait(2);
                serviceRequestsPage.responseMethodDropdownOptions.get(1).click();
            }
        } catch (Exception e) {

        }

        serviceRequestsPage.CompleteAsideSubmit("Flooring", "Sub floor", nSN, serialNumber, "WH1");

        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWork("Service action *", "Resealed cracked flooring");
        serviceRequestsPage.addTimeWorkSelectTechnician(technicianName);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.CompleteDataAddTimeWork();
        serviceRequestsPage.verifyToastMessage("Time worked has been successfully added!");
        explicitWait(3);
        serviceRequestsPage.clickPopup();
        serviceRequestsPage.verifyToastMessage("Request completed!");

        serviceRequestsPage.clickCompleted();
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.Wait();
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.verifyCompleteRecord("Completed", "Complete", "Updated by User");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063770"})
    @Test(priority = 1, description = "[Building OFF] Create a service request using the Multiple Type of request - Each Unit")
    public void SR_1063770() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063770");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameShepard);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestMultipleUnit("Multiple units - each unit", "Y", "", "101A", "102A", "103A - Molly Hart", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "N", "N");

        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();

        serviceRequestsPage.validateFields("SingleUnit");
        serviceRequestsPage.clickActivityTab();

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063773"})
    @Test(priority = 1, description = "[Building ON] Create a service request using the Multiple units type of request - Each Unit - Different Buildings")
    public void SR_1063773() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063773");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestMultipleUnit("Multiple units - each unit", "N", "1", unit, name2, name1, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "N", "N");

        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();

        serviceRequestsPage.validateFields("SingleUnit");
        serviceRequestsPage.clickActivityTab();

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954355"})
    @Test(priority = 1, description = "Change the status of in progress SR to On hold - On hold until date/time and On hold reason are required")
    public void SR_954355() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954355");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameCooper);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "2", "10", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "Y");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.Wait();
        serviceRequestsPage.Wait();
        serviceRequestsPage.selectOnHold();
        serviceRequestsPage.verifyToastMessage("Service request has been updated successfully!");
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.verifyCompleteRecord("Modified", "On hold", "Updated by user. Placed on hold; Reason: Parts needed; on hold until: ");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063826"})
    @Test(priority = 1, description = "Bill the time worked to the resident")
    public void SR_1063826() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063826");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "104 - John Redmond", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.UseActualDate();
        serviceRequestsPage.addTimeWork(group, "Maint tech 1");
        serviceRequestsPage.addTimeWorkSelectTechnician("David Johnson");
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.addNotesToTimeWork();
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.ClickLaborStandards();

        serviceRequestsPage.ValidateLaborStandards("Name of work group");
        serviceRequestsPage.ValidateLaborStandards("Regular hourly labor rate");
        serviceRequestsPage.ValidateLaborStandards("On call hourly labor rate");
        serviceRequestsPage.ValidateLaborStandards("External contractor");
        serviceRequestsPage.ValidateLaborStandards("Bill charge to resident");
        serviceRequestsPage.ValidateLaborStandards("Charge to resident");
        serviceRequestsPage.billBack("120");
        serviceRequestsPage.SelectTime("12:15 AM", "Y");

        serviceRequestsPage.validateTimeWorkedDetails("David Johnson", "$3.00", "0 hour 15 min", "0:15 hours", "Yes", "Repaired loose flooring", "$120.00","$3.00");
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Time worked added");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.VerifyTimeWorked("David Johnson (Maint tech 1)", "0 hours, 15 minutes");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954254"})
    @Test(priority = 1, description = "[Building off] Create a recurring SR template for a Single Unit - Frequency is Weekly")
    public void SR_954254() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954254");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Garden Court");
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("Y", "1", "12", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Preventative", "Weekly", "Y", 4, 12);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954353"})
    @Test(priority = 1, description = "[Building ON] Create a recurring SR template for a Single Unit - Frequency is \"Daily, Weekdays only\"")
    public void SR_954353() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954353");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("N", "1", "103", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Daily, weekdays only", "Y", 4, 8);
        //serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063860"})
    @Test(priority = 1, description = "[SR Basic Find] Search for service requests by Unit number - Building On")
    public void SR_1063860() throws InterruptedException {
        AtuReports.setTestCaseId("1063860");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameGarden);

        //11.
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        //12.
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        serviceRequestsPage.selectUnitNumber("Unit Number", "10");
        serviceRequestsPage.validateDynamicTable("2", "10");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

     /*   serviceRequestsPage.searchText("101");

        serviceRequestsPage.validateDynamicTable("2", "101");*/
        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.searchText("10");

        serviceRequestsPage.sleep();
        serviceRequestsPage.validateDynamicTable("2", "10");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.searchText("101");
        serviceRequestsPage.sleep();
        serviceRequestsPage.validateDynamicTable("2", "101");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954375"})
    @Test(priority = 1, description = "Create a recurring SR template for a Common Area - Frequency is Every two weeks")
    public void SR_954375() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954375");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("Common", "1", "103", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Every two weeks", "Y", 2, 18);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954401"})
    @Test(priority = 1, description = "Create a recurring SR template for All Units - one request -  Frequency is Annually")
    public void SR_954401() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954401");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("All", "1", "103", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Annually", "Y", 1, 365);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");
        //serviceRequestsPage.clickToast();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063804"})
    @Test(priority = 1, description = "Auto-assign a work group when creating a service request - Specific Service Category")
    public void SR_1063804() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063804");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Cooper Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "");
        serviceRequestsPage.VerifyWorkGroup("Flooring", "Sub floor", "A/C technician");
        serviceRequestsPage.click(serviceRequestsPage.cancelBtn, "");
        serviceRequestsPage.sleep();
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "2", "09", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "3 - Routine", "Email", "Y");
        serviceRequestsPage.clickToast();

        serviceRequestsPage.ValidateContainsData("Verify the WorkGroup", serviceRequestsPage.wgbLbl.getText(), "A/C technician");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"101576", "1063805"})
    @Test(priority = 1, description = "Auto assign workgroup and technician upon creating a service request")
    public void SR_101576() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("101576");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Reilly Summit");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "");
        serviceRequestsPage.VerifyWorkGroupTech("Appliance", "Clothes dryer", "Maint supervisor", "Joe Curd");
        serviceRequestsPage.click(serviceRequestsPage.cancelBtn, "");
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "101 - Debbie Wilcox", "Bathroom", "Appliance", "Clothes dryer", "Dryer area is dirty", "1 - Emergency", "Email", "Y");
        serviceRequestsPage.clickToast();
        serviceRequestsPage.ValidateContainsData("Verify the WorkGroup", serviceRequestsPage.wgbLbl.getText(), "Maint supervisor");
        serviceRequestsPage.ValidateContainsData("Verify the Technician", serviceRequestsPage.techLbl.getText(), "Joe Curd");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063806"})
    @Test(priority = 1, description = "Change the assigned priority of a service issue")
    public void SR_1063806() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063806");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Cooper Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "");
        explicitWait(3);
        serviceRequestsPage.VerifyPriority("Heating and cooling", "Air conditioner", "A/C-other problem", "3 - Routine");
        serviceRequestsPage.click(serviceRequestsPage.cancelBtn, "");
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "2", "09", "Bathroom", "Heating and cooling", "Air conditioner", "A/C-other problem", "3 - Routine", "Email", "Y");
        serviceRequestsPage.clickToast();
        serviceRequestsPage.ValidateContainsData("Verify the Priority", serviceRequestsPage.priorityLbl.getText(), "3 - Routine");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063792"})
    @Test(priority = 1, description = "Customize the Service requests page")
    public void SR_1063792() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063792");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("McCully Towers");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "");
        serviceRequestsPage.VerifyActiveTabDefaultHeaders();
        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.VerifyCompletedTabDefaultHeaders();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063763"})
    @Test(priority = 1, description = "Add service request banner on Service requests")
    public void SR_1063763() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063763");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.Wait();
        serviceRequestsPage.VerifyBanner();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063825", "1063789"})
    @Test(priority = 1, description = "Delete attach file on service request")
    public void SR_1063825() throws Exception {
        AtuReports.setTestCaseId("1063825");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        serviceRequestsPage.createServiceRequest("2", "201 - Hayden Slate", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "4 - Medium", "X", "");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        //serviceRequestsPage.clickUnit();
        serviceRequestsPage.Wait();
        serviceRequestsPage.addFiles();
        serviceRequestsPage.fileOptions();
        serviceRequestsPage.selectAction("View File");
        serviceRequestsPage.SetWindow();
        serviceRequestsPage.fileOptions();
        serviceRequestsPage.selectAction("Delete File");
        serviceRequestsPage.verifyToastMessage("File deleted successfully!");


        serviceRequestsPage.addDocFiles();
        serviceRequestsPage.fileOptions();
        serviceRequestsPage.selectAction("View File");
        explicitWait(3);
        readWordFile("testdoc.docx");
        serviceRequestsPage.fileOptions();
        serviceRequestsPage.selectAction("Delete File");
        serviceRequestsPage.verifyToastMessage("File deleted successfully!");

        serviceRequestsPage.addJpgFiles();
        serviceRequestsPage.fileOptions();
        serviceRequestsPage.selectAction("View File");
        serviceRequestsPage.click(serviceRequestsPage.closeIcon, "");
        serviceRequestsPage.fileOptions();
        serviceRequestsPage.selectAction("Delete File");
        serviceRequestsPage.verifyToastMessage("File deleted successfully!");

        serviceRequestsPage.addPngFiles();
        serviceRequestsPage.fileOptions();
        serviceRequestsPage.selectAction("View File");
        serviceRequestsPage.click(serviceRequestsPage.closeIcon, "");
        serviceRequestsPage.fileOptions();
        serviceRequestsPage.selectAction("Delete File");
        serviceRequestsPage.verifyToastMessage("File deleted successfully!");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063790"})
    @Test(priority = 1, description = "Add Notes on service request")
    public void SR_1063790() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063790");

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
        System.out.println("Number" + no);
        serviceRequestsPage.Wait();
        serviceRequestsPage.ClickAddNotes();
        serviceRequestsPage.AddText("AutoTest");
        serviceRequestsPage.VerifyAddNotesText("AutoTest");
        serviceRequestsPage.ClickViewAll();
        serviceRequestsPage.clickNoteActivityTab();
        serviceRequestsPage.ClickNotesOverFlow();
        serviceRequestsPage.fileNoteOptions();
        serviceRequestsPage.ClickAddNote();
        serviceRequestsPage.AddText("AutoTest2");
        serviceRequestsPage.VerifyAddNotes2Text("AutoTest2");
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Comment added", "In progress", "AutoTest");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063830"})
    @Test(priority = 1, description = "Edit notes on service request")
    public void SR_1063830() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063830");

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
        System.out.println("Number" + no);
        serviceRequestsPage.Wait();
        serviceRequestsPage.ClickAddNotes();
        serviceRequestsPage.AddText("AutoTest");
        explicitWait(5);
        serviceRequestsPage.VerifyAddNotesText("AutoTest");
        serviceRequestsPage.ClickViewAll();
        serviceRequestsPage.clickNoteActivityTab();
        serviceRequestsPage.ClickNotesOverFlow();
        serviceRequestsPage.fileNoteOptions();
        serviceRequestsPage.selectAction("Edit");
        serviceRequestsPage.editText("AutoTest2");
        serviceRequestsPage.VerifyAddNotesText("AutoTest2");
        serviceRequestsPage.jsClick(serviceRequestsPage.noteCloseBtn, "");

        //Verifies the text:
        serviceRequestsPage.ClickViewAll();
        serviceRequestsPage.clickNoteActivityTab();
        serviceRequestsPage.ClickNotesOverFlow();
        serviceRequestsPage.fileNoteOptions();
        serviceRequestsPage.selectAction("Edit");
        serviceRequestsPage.sleep();
       /* serviceRequestsPage.ValidateContainsData("Verifies the NotesData",serviceRequestsPage.editNotesText.getText(),"AutoTest2");
        serviceRequestsPage.click(serviceRequestsPage.leaveNotesSubmitBtn,"");
*/
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Comment added", "In progress", "AutoTest");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063829"})
    @Test(priority = 1, description = "Delete notes on service request")
    public void SR_1063829() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063829");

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
        System.out.println("Number" + no);
        serviceRequestsPage.Wait();
        serviceRequestsPage.ClickAddNotes();
        serviceRequestsPage.AddText("AutoTest");
        explicitWait(5);
        serviceRequestsPage.VerifyAddNotesText("AutoTest");
        serviceRequestsPage.ClickViewAll();
        serviceRequestsPage.clickNoteActivityTab();
        serviceRequestsPage.ClickNotesOverFlow();
        serviceRequestsPage.Wait();
        serviceRequestsPage.fileNoteOptions();
        serviceRequestsPage.ClickAddNote();
        serviceRequestsPage.AddText("AutoTest2");
        serviceRequestsPage.VerifyAddNotes2Text("AutoTest2");

        serviceRequestsPage.ClickViewAll();
        serviceRequestsPage.clickNoteActivityTab();
        serviceRequestsPage.click(serviceRequestsPage.notesOverFlowIcons.get(1), "");
        serviceRequestsPage.selectAction("Delete");
        serviceRequestsPage.click(serviceRequestsPage.deleteSubmitButton, "");
        serviceRequestsPage.verifyToastMessage("Service Note Successfully Deleted!");
        serviceRequestsPage.jsClick(serviceRequestsPage.noteCloseBtn, "");
        serviceRequestsPage.Wait();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Comment added", "In progress", "AutoTest");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063876", "1569505", "1569519"})
    @Test(priority = 1, description = "Create a service request for a Common area - Location has one existing asset")
    public void SR_1063876() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063876");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createCommonArea("Common area", "Clubhouse", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor", "Retire Asset");
        assetPage.isDuplicateAssetPageDisplayed();
        assetPage.searchValue(assetNumber);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestCommonArea("Common area", "N", "Clubhouse", "Bathroom", "Flooring", "Carpet", "Carpet damaged", "5 - Low", "Email", "Y", assetNumber);

        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyAssetInGeneral(assetNumber);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063878"})
    @Test(priority = 1, description = "Create a service request with attached file")
    public void SR_1063878() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063878");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);


        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithAttachedFile("N", "1", "105", "Bedroom", "Flooring", "Sub floor", "Floor-other problem", "4 - Medium", "Email", "N");

        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1341350"})
    @Test(priority = 1, description = "Create a service request using Apartment Type")
    public void SR_1341350() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1341350");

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
        serviceRequestsPage.CreateApartment("Y", "Flooring", "Sub floor", "Floor-other problem", "N", "");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        //  serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Created", "In progress", "Created by user");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063774"})
    @Test(priority = 1, description = "Create a service request using the All units - one request")
    public void SR_1063774() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063774");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithDiffTypes("All", "1", "103", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "Y", "N", "N", "N");
        //serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");
        serviceRequestsPage.clickToast();
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickActivityTab();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063783"})
    @Test(priority = 1, description = "Create a service request using the All units -each unit")
    public void SR_1063783() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063783");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithDiffTypes("Unit", "1", "103", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "Y", "N", "N", "N");

        serviceRequestsPage.clickToast();
        serviceRequestsPage.refresh();
        // serviceRequestsPage.verifyGeneralText("Location","1-101");
        serviceRequestsPage.verifyGeneralText("Type", "All units");
        // serviceRequestsPage.verifyGeneralText("Entry notes","Notes");
        serviceRequestsPage.verifyGeneralText("Service category", "Flooring");
        serviceRequestsPage.verifyGeneralText("Item", "Sub floor");
        //serviceRequestsPage.verifyGeneralText("Service issue","Floor-other problem");
        // serviceRequestsPage.verifyGeneralText("Location of problem","Bathroom");
        serviceRequestsPage.clickActivityTab();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1341349"})
    @Test(priority = 1, description = "Change the Due date/time of service request based on the date/time of request")
    public void SR_1341349() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1341349");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Garden Court");
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequestWithCompleteHours("Single unit", "1 - Amy Walsh", "Building exterior", "Deck", "Deck needs washing", "4 - Make ready");
        explicitWait(4);
        serviceRequestsPage.clickOnServiceNumber();
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.changePriority();
        serviceRequestsPage.clickOnChangeByDateOrTimeOfRequest();
        String[] createdDateTime = serviceRequestsPage.getCreatedDateAndTime();
        String[] dueDateTime = serviceRequestsPage.manipulateDueDateAndTime(createdDateTime);
        serviceRequestsPage.validateExpectedDueDate(createdDateTime, dueDateTime);
        serviceRequestsPage.submitEditedSr();
        serviceRequestsPage.verifyDetailsInGeneralTab(createdDateTime, dueDateTime);
        serviceRequestsPage.validateActivityTab(prodDtFormat);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063828"})
    @Test(priority = 1, description = "Change the Due date/time of service request based on the current date/time of request")
    public void SR_1063828() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063828");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript("Garden Court");
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequestWithCompleteHours("Single unit", "1", "Building exterior", "Deck", "Deck needs washing", "4 - Make ready");
        explicitWait(2);
        serviceRequestsPage.clickToast();
        explicitWait(3);
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(4);
        serviceRequestsPage.changePriority();
        String[] currentDateAndTime = serviceRequestsPage.clickOnChangeByCurrentDateAndTime();
        System.out.println(currentDateAndTime);
        String[] calculatedDueDateTime = serviceRequestsPage.manipulateDueDateAndTime1(currentDateAndTime);
        System.out.println("This is calculatedandtime " + Arrays.toString(calculatedDueDateTime));
        String[] dueDateAndTime = serviceRequestsPage.getChangedDueDateAndTime();

        System.out.println("This is dueandtime " + Arrays.toString(calculatedDueDateTime));

        serviceRequestsPage.validateExpectedDueDate(dueDateAndTime, calculatedDueDateTime);
        serviceRequestsPage.submitEditedSr();
        serviceRequestsPage.explicitWait(6);
        serviceRequestsPage.verifyDetailsInGeneralTab1(dueDateAndTime);
        serviceRequestsPage.validateActivityTab(prodDtFormat);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063775"})
    @Test(priority = 1, description = "Create a repeat service request with service comments")
    public void SR_1063775() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063775");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("McCully Towers");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);


        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "N1", "101", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "4 - Make ready", "Email", "N");
        serviceRequestsPage.clickToast();
        serviceRequestsPage.VerifyRepeatLabel("Yes");
        serviceRequestsPage.VerifyServiceData("Auto Test Service");

        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063863","2757301"})
    @Test(priority = 1, description = "Request a call back")
    public void SR_1063863() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063863");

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
        serviceRequestsPage.verifyRequest("Complete Request");

        //serviceRequestsPage.clickTimeHrs();
       /* serviceRequestsPage.moveToElement(serviceRequestsPage.inventoryChk);
        serviceRequestsPage.jsClick(serviceRequestsPage.inventoryChk, "click check box");*/
        serviceRequestsPage.clickCompleteAsideSubmit();
        serviceRequestsPage.click(serviceRequestsPage.completedTab, "");
        serviceRequestsPage.sleep();
        serviceRequestsPage.validateCompleteStatus("Completed Past 7 Days");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        //serviceRequestsPage.colorValidation();
        serviceRequestsPage.sleep();
        serviceRequestsPage.verifyReOpenRequest("Requestor call back","SRPageICon");
        String[] out = serviceRequestsPage.RequestCallBack();
        String date  = out[0];
        String notes = out[1];

        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Call back", "Complete", "AutoTest");
        explicitWait(2);
        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, " general tab");
        explicitWait(2);
        serviceRequestsPage.verifyReOpenRequest("Requestor call back","");
        serviceRequestsPage.verifyRequestCallBackDetails(date, notes);


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063864"})
    @Test(priority = 1, description = "Add time work entry on completed request")
    public void SR_1063864() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063864");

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
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickTime();

        serviceRequestsPage.moveToElement(serviceRequestsPage.inventoryChk);
        serviceRequestsPage.jsClick(serviceRequestsPage.inventoryChk, "click check box");

        serviceRequestsPage.clickCompleteAsideSubmit();

        serviceRequestsPage.click(serviceRequestsPage.completedTab, "");
        serviceRequestsPage.sleep();
        serviceRequestsPage.validateCompleteStatus("Completed Past 7 Days");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.colorValidation();
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWork("Service action *", "Re-leveled foundation");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("No");
        serviceRequestsPage.validateTimeWorkedGrid(techSmith);
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "Complete", "Time worked added");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063865"})
    @Test(priority = 1, description = "Add inventory used on completed request")
    public void SR_1063865() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063865");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        String nSN = "00";
        String serialNumber = "00";
        inventoryPage.click(inventoryPage.newInventoryButton, "Click on Inventory button");
        nSN = inventoryPage.addInventory("Whirlpool", "White", "Square Yard", "WH1", "Flooring", "Sub floor", "5150.000 - Advertising", "Y", "N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        inventoryPage.validateDynamicTable("7", "Y");
        inventoryPage.sleep();
        inventoryPage.editInventory("Quantity On-Hand");
        serialNumber = inventoryPage.quantityOnHand("Y");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", unit, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickTime();
        serviceRequestsPage.moveToElement(serviceRequestsPage.inventoryChk);
        serviceRequestsPage.jsClick(serviceRequestsPage.inventoryChk, "click check box");

        serviceRequestsPage.clickCompleteAsideSubmit();
        serviceRequestsPage.click(serviceRequestsPage.completedTab, "");
        serviceRequestsPage.sleep();
        serviceRequestsPage.validateCompleteStatus("Completed Past 7 Days");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.colorValidation();
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();

        serviceRequestsPage.addInventory(nSN, serialNumber, "Y");

        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "Complete", "Parts used added");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1373028"})
    @Test(priority = 1, description = "[Building OFF] Create a service request using the Single type of request - Unit is vacant")
    public void SR_1373028() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1373028");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameShepard);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("Y", "1", "101A", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        serviceRequestsPage.clickActivityTab();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1341352"})
    @Test(priority = 1, description = "Create a service request - Issue needs parts and equipment")
    public void SR_1341352() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1341352");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Cooper Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "2", "09", "Bathroom", "Appliance", "Clothes dryer", "Other - Please see comments", "3 - Routine", "Email", "N");
        serviceRequestsPage.clickToast();
        explicitWait(10);
        serviceRequestsPage.VerifyPartsLabel("Misc clothes dryer part");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1341351"})
    @Test(priority = 1, description = "Create a service request - Source field is required")
    public void SR_1341351() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1341351");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Cooper Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutSource("N", "2", "09", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "N");
        serviceRequestsPage.ValidateErrors();
        serviceRequestsPage.SelectSource("Email");
        serviceRequestsPage.ClickSRSubmit();
        serviceRequestsPage.clickToast();
        serviceRequestsPage.refresh();
        serviceRequestsPage.Wait();
        serviceRequestsPage.VerifySourceLabel("Email");
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063877"})
    @Test(priority = 1, description = "Create a service request - Resident must be present is enabled")
    public void SR_1063877() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063877");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", name1, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
       /* serviceRequestsPage.createServiceRequestWithOutAsset("N", "N/A", "103B - Holli Test Update 17:12 Bail", "Bathroom", "Appliance", "Clothes dryer", "Other - Please see comments", "3 - Standard", "Email", "N");
        serviceRequestsPage.clickToast();*/
        serviceRequestsPage.verifyRequest("Edit Request");
        boolean chb = serviceRequestsPage.residentChb.isSelected();
        if (!chb) {
            serviceRequestsPage.click(serviceRequestsPage.residentChb, "Click on Resident CheckBox");
        }

        serviceRequestsPage.click(serviceRequestsPage.editSubmitBtn, "Click on Submit Button on 'Edit Request screen'");
        serviceRequestsPage.verifyToastMessage("Service request has been updated successfully!");
        serviceRequestsPage.VerifyResidentData("Yes");
        serviceRequestsPage.sleep();
        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.VerifyResidentEditSRData();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1583984"})
    @Test(priority = 1, description = "Unit alert when multiple service requests are created for the same Service Item")
    public void SR_1583984() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1583984");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Cooper Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "2", "09", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "Y");
        serviceRequestsPage.createServiceRequestWithOutSource("N", "2", "09", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "N");
        serviceRequestsPage.ValidateUnitAlert();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1622076"})
    @Test(priority = 1, description = "[createRelatedSR] Create related SR to SR assigned to Common Area when there is ONLY 1 created Asset with the same Location, category and item")
    public void SR_1622076() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1622076");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createCommonArea("Common area", "Exercise area", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor", "Retire Asset");

        assetPage.searchValue(assetNumber);
        assetPage.Wait();

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestCommonArea("Common area", "N", "Exercise area", "Bedroom", "Flooring", "Carpet", "Carpet damaged", "5 - Low", "Email", "Y", assetNumber);

        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();

        serviceRequestsPage.verifyAssetInGeneral(assetNumber);

        serviceRequestsPage.verifyRequest("Add Related Request");
        serviceRequestsPage.AddRelatedRequestWithAsset("Flooring", "Carpet", "Carpet damaged", "5 - Low", assetNumber);
        serviceRequestsPage.verifyToastMessage("Related request added!");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyAssetInGeneral(assetNumber);
        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.ValidateContainsData("Verify the asset in Edit Request", serviceRequestsPage.editAssetTxt.getText(), assetNumber);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1608233"})
    @Test(priority = 1, description = "[createRelatedSR] Create related SR to SR assigned to Common Area when there is ONLY 1 created Asset with the same Location, category and item")
    public void SR_1608233() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1608233");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber, assetNumber1, assetNumber2 = "0";
        assetNumber = assetPage.createCommonArea("Common area", "Exercise area", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor", "Retire Asset");

        assetPage.searchValue(assetNumber);

        assetNumber1 = assetPage.createCommonArea("Common area", "Exercise area", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor", "Retire Asset");

        assetPage.searchValue(assetNumber1);

        assetNumber2 = assetPage.createCommonArea("Common area", "Exercise area", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor", "Retire Asset");

        assetPage.searchValue(assetNumber2);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestCommonArea("Common area", "N", "Exercise area", "Bedroom", "Flooring", "Carpet", "Carpet damaged", "5 - Low", "Email", "Y", assetNumber);

        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        explicitWait(3);
        serviceRequestsPage.verifyAssetInGeneral(assetNumber);

        serviceRequestsPage.verifyRequest("Add Related Request");
        serviceRequestsPage.AddRelatedRequestWithAsset("Flooring", "Carpet", "Carpet damaged", "5 - Low", assetNumber1);
        serviceRequestsPage.verifyToastMessage("Related request added!");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no.substring(0, no.length() - 1) + "2");
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyAssetInGeneral(assetNumber1);
        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.ValidateContainsData("Verify the asset in Edit Request", serviceRequestsPage.editAssetTxt.getText(), assetNumber1);
        serviceRequestsPage.click(serviceRequestsPage.editSRCancelBtn, "");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(3);
        serviceRequestsPage.selectUnitNumber("Request Number", no.substring(0, no.length() - 1) + "2");
        serviceRequestsPage.clickUnit();

        serviceRequestsPage.verifyRequest("Add Related Request");
        serviceRequestsPage.AddRelatedRequestWithAsset("Flooring", "Carpet", "Carpet damaged", "5 - Low", assetNumber2);
        serviceRequestsPage.verifyToastMessage("Related request added!");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no.substring(0, no.length() - 1) + "3");
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyAssetInGeneral(assetNumber2);
        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.ValidateContainsData("Verify the asset in Edit Request", serviceRequestsPage.editAssetTxt.getText(), assetNumber2);
        serviceRequestsPage.click(serviceRequestsPage.editSRCancelBtn, "");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1576869"})
    @Test(priority = 1, description = "Create a service request using Apartment Type with only 1 Asset created without warranty assigned")
    public void SR_1576869() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1576869");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createApartment("Apartment", "101", "Bathroom", "Flooring", "Carpet", "whirlpool", "white", "Poor", "Retire Asset");

        assetPage.searchValue(assetNumber);


        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        explicitWait(3);
        serviceRequestsPage.ClickNewRequest("click on New Request button");
        serviceRequestsPage.selectType("Apartment");
        serviceRequestsPage.verifyFieldsEnabled();
        serviceRequestsPage.CreateApartment("Y", "Flooring", "Carpet", "Carpet is wet", "X", assetNumber);
        //assetPage.isDuplicateAssetPageDisplayed();
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Created", "In progress", "Created by user");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        explicitWait(3);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyAssetInGeneral(assetNumber);
        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.ValidateContainsData("Verify the asset in Edit Request", serviceRequestsPage.editAssetTxt.getText(), assetNumber);
        serviceRequestsPage.click(serviceRequestsPage.editSRCancelBtn, "");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1579845", "1622080"})
    @Test(priority = 1, description = "Edit SR to a Service Request assigned to Apartment type without selected Asset but there are created Assets for the apartment")
    public void SR_1579845() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1579845");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createApartment("Apartment", "101", "Bathroom", "Flooring", "Carpet", "whirlpool", "white", "Poor", "Retire Asset");
        assetPage.isDuplicateAssetPageDisplayed();
        assetPage.searchValue(assetNumber);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.ClickNewRequest("click on New Request button");
        serviceRequestsPage.selectType("Apartment");
        serviceRequestsPage.verifyFieldsEnabled();
        serviceRequestsPage.CreateApartment("Y", "Flooring", "Carpet", "Carpet is wet", "N", assetNumber);
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Created", "In progress", "Created by user");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Edit Request");
        explicitWait(5);
        System.out.println("Out" + serviceRequestsPage.editAssetTxt.getText());
        serviceRequestsPage.ValidateContainsData("Verify the asset in Edit Request", serviceRequestsPage.editAssetTxt.getText(), assetNumber);

        serviceRequestsPage.Wait();
        serviceRequestsPage.selectCreatedDate();
        serviceRequestsPage.click(serviceRequestsPage.editSubmitBtn, "");
        serviceRequestsPage.verifyToastMessage("Service request has been updated successfully!");
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Updated by user");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1579567"})
    @Test(priority = 1, description = "Edit SR to a Service Request assigned to Apartment type with Asset that is NOT under warranty")
    public void SR_1579567() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1579567");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createApartment("Apartment", "101", "Bathroom", "Flooring", "Carpet", "whirlpool", "white", "Poor", "Retire Asset");
        assetPage.isDuplicateAssetPageDisplayed();
        assetPage.searchValue(assetNumber);


        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.ClickNewRequest("click on New Request button");
        serviceRequestsPage.selectType("Apartment");
        serviceRequestsPage.verifyFieldsEnabled();
        serviceRequestsPage.CreateApartment("Y", "Flooring", "Carpet", "Carpet is wet", "X", assetNumber);
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Created", "In progress", "Created by user");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInGeneral(assetNumber);
        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.ValidateContainsData("Verify the asset in Edit Request", serviceRequestsPage.editAssetTxt.getText(), assetNumber);
        serviceRequestsPage.Wait();
        serviceRequestsPage.selectCreatedDate();
        serviceRequestsPage.click(serviceRequestsPage.editSubmitBtn, "");
        serviceRequestsPage.verifyToastMessage("Service request has been updated successfully!");
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Updated by user");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1579820", "1622078", "1622079"})
    @Test(priority = 1, description = "Edit SR to a Service Request assigned to Apartment type with Asset that is still under warranty")
    public void SR_1579820() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1579820");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createApartmentWithDates("Apartment", "101", "Bathroom", "Flooring", "Carpet", "whirlpool", "white", "Poor", "Retire Asset");
        assetPage.isDuplicateAssetPageDisplayed();
        assetPage.searchValue(assetNumber);


        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.ClickNewRequest("click on New Request button");
        serviceRequestsPage.selectType("Apartment");
        serviceRequestsPage.verifyFieldsEnabled();
        serviceRequestsPage.CreateApartment("Y", "Flooring", "Carpet", "Carpet is wet", "Y", assetNumber);
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Created", "In progress", "Created by user");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInGeneral(assetNumber);
        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.ValidateContainsData("Verify the asset in Edit Request", serviceRequestsPage.editAssetTxt.getText(), assetNumber);
        serviceRequestsPage.Wait();
        serviceRequestsPage.selectCreatedDate();
        serviceRequestsPage.click(serviceRequestsPage.editSubmitBtn, "");
        serviceRequestsPage.verifyToastMessage("Service request has been updated successfully!");
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Updated by user");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1580088", "1622075", "1622076"})
    @Test(priority = 1, description = "Edit SR to a Service Request assigned to Common Area type with Asset that is still under warranty")
    public void SR_1580088() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1580088");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createCommonArea("Common area", "Exercise area", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor", "Retire Asset");
        assetPage.isDuplicateAssetPageDisplayed();
        assetPage.searchValue(assetNumber);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestCommonArea("Common area", "N", "Exercise area", "Bedroom", "Flooring", "Carpet", "Carpet damaged", "5 - Low", "Email", "Y", assetNumber);

        serviceRequestsPage.clickToast();
        serviceRequestsPage.refresh();
        serviceRequestsPage.Wait();
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyAssetInGeneral(assetNumber);

        System.out.println("Number" + no);
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Created", "In progress", "Created by user");

        leftMenu.clickOnSRIcon();
        //  leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInGeneral(assetNumber);
        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.ValidateContainsData("Verify the asset in Edit Request", serviceRequestsPage.editAssetTxt.getText(), assetNumber);
        serviceRequestsPage.Wait();

        serviceRequestsPage.click(serviceRequestsPage.editSubmitBtn, "");
        serviceRequestsPage.verifyToastMessage("Service request has been updated successfully!");
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Updated by user");
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1580084", "1608231"})
    @Test(priority = 1, description = "Edit SR to a Service Request assigned to Single Unit type with Asset that is still under warranty")
    public void SR_1580084() throws Exception {
        AtuReports.setTestCaseId("1580084");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Cooper Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createSingleUnitAsset("Single unit", "2", "09", "Bathroom", "Appliance", "Clothes dryer", "Whirlpool", "White", "Poor");
        ;

        assetPage.searchValue(assetNumber);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequest("2", "09", "Bathroom", "Appliance", "Clothes dryer", "Dryer area is dirty", "4 - Make ready", "Y", assetNumber);
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyAssetInGeneral(assetNumber);

       /* serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Created", "In progress", "Created by user");
*/
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInGeneral(assetNumber);
        serviceRequestsPage.verifyRequest("Edit Request");
        explicitWait(7);

        serviceRequestsPage.ValidateContainsData("Verify the asset in Edit Request", serviceRequestsPage.editAssetTxt.getText(), assetNumber);
        serviceRequestsPage.Wait();

        serviceRequestsPage.click(serviceRequestsPage.editSubmitBtn, "");
        serviceRequestsPage.verifyToastMessage("Service request has been updated successfully!");
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Updated by user");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1580090"})
    @Test(priority = 1, description = "Edit SR to a Service Request assigned to Common Area type without selected Asset but there are created Assets for the Common Area")
    public void SR_1580090() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1580090");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createCommonArea("Common area", "Building 1", "Bathroom", "Flooring", "Carpet", "whirlpool", "White", "Poor", "Retire Asset");
        assetPage.isDuplicateAssetPageDisplayed();
        assetPage.searchValue(assetNumber);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestCommonArea("Common area", "N", "Building 1", "Bathroom", "Flooring", "Carpet", "Carpet damaged", "5 - Low", "Email", "Y", "");

        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();

        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Created", "In progress", "Created by user");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        explicitWait(4);

        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.ValidateContainsData("Verify the asset in Edit Request", serviceRequestsPage.editAssetTxt.getText(), assetNumber);
        serviceRequestsPage.Wait();

        serviceRequestsPage.click(serviceRequestsPage.editSubmitBtn, "");
        serviceRequestsPage.verifyToastMessage("Service request has been updated successfully!");
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Updated by user");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1580091"})
    @Test(priority = 1, description = "Edit SR to a Service Request assigned to Common Area type with Asset that is NOT under warranty")
    public void SR_1580091() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1580091");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        // topMenu.selectPropertyFromPropertySelectorFromScript("Shepard Station");
        topMenu.selectPropertyFromPropertySelectorFromScript("Scott Living");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        // assetNumber = assetPage.createCommonAreaWoutDates("Common area", "Building 1", "Bathroom", "Flooring", "Carpet", "whirlpool", "white", "Poor", "Retire Asset");
        assetNumber = assetPage.createCommonAreaWoutDates("Common area", "Exercise area", "Exterior", "Building exterior", "Roof", "Whirlpool", "White", "Poor", "Retire Asset");
        assetPage.searchValue(assetNumber);


        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestCommonArea("Common area", "N", "Exercise area", "Exterior", "Building exterior", "Roof", "Roof leaks", "5 - High", "Email", "N", assetNumber);

        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyAssetInGeneral(assetNumber);

        System.out.println("Number" + no);
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.verifyCompleteRecord("Created", "In progress", "Created by user");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInGeneral(assetNumber);
        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.ValidateContainsData("Verify the asset in Edit Request", serviceRequestsPage.editAssetTxt.getText(), assetNumber);
        serviceRequestsPage.Wait();

        serviceRequestsPage.click(serviceRequestsPage.editSubmitBtn, "");
        serviceRequestsPage.verifyToastMessage("Service request has been updated successfully!");
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.verifyCompleteRecord("Modified", "In progress", "Updated by user");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1580087", "1608232"})
    @Test(priority = 1, description = "Edit SR to a Service Request assigned to Single Unit type with Asset that is NOT under warranty")
    public void SR_1580087() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1580087");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Cooper Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createSingleUnitAssetWoutDates("Single unit", "2", "09", "Bathroom", "Appliance", "Clothes dryer", "Whirlpool", "White", "Poor");
        ;
        assetPage.isDuplicateAssetPageDisplayed();
        assetPage.searchValue(assetNumber);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequest("2", "09", "Bathroom", "Appliance", "Clothes dryer", "Dryer area is dirty", "4 - Make ready", "N", assetNumber);
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyAssetInGeneral(assetNumber);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        explicitWait(4);
        serviceRequestsPage.verifyAssetInGeneral(assetNumber);
        serviceRequestsPage.verifyRequest("Edit Request");
        explicitWait(7);

        serviceRequestsPage.ValidateContainsData("Verify the asset in Edit Request", serviceRequestsPage.editAssetTxt.getText(), assetNumber);
        serviceRequestsPage.Wait();

        serviceRequestsPage.click(serviceRequestsPage.editSubmitBtn, "");
        serviceRequestsPage.verifyToastMessage("Service request has been updated successfully!");
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Updated by user");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1580085", "1608233"})
    @Test(priority = 1, description = "Edit SR to a Service Request assigned to Single Unit type without selected Asset but there are created Assets for the Unit")
    public void SR_1580085() throws Exception {
        AtuReports.setTestCaseId("1580085");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Cooper Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createSingleUnitAsset("Single unit", "2", "09", "Bathroom", "Appliance", "Clothes dryer", "Whirlpool", "White", "Poor");
        ;
        assetPage.isDuplicateAssetPageDisplayed();
        assetPage.searchValue(assetNumber);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequest("2", "09", "Bathroom", "Appliance", "Clothes dryer", "Dryer area is dirty", "4 - Make ready", "X", "");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.clickActivityTab();
        //serviceRequestsPage.getRowColNumber("Modified", "In progress", "SR created email sent to resident");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        explicitWait(4);

        serviceRequestsPage.verifyRequest("Edit Request");
        explicitWait(2);
        serviceRequestsPage.ValidateContainsData("Verify the asset in Edit Request", serviceRequestsPage.editAssetTxt.getText(), assetNumber);
        serviceRequestsPage.Wait();

        serviceRequestsPage.click(serviceRequestsPage.editSubmitBtn, "");
        serviceRequestsPage.verifyToastMessage("Service request has been updated successfully!");
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Updated by user");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954334"})
    @Test(priority = 1, description = "Create a recurring SR template for a All Units One Request - Frequency is \"Daily, Weekdays Only\"")
    public void SR_954334() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954334");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("All", "1", "103", "Bedroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Daily, weekdays only", "Y", 4, 14);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");
        String date = serviceRequestsPage.FutureDate(4);
        String date1 = serviceRequestsPage.FutureDate(14);
        serviceRequestsPage.ClickSort();
        serviceRequestsPage.ValidateDynamicTable("All units - one request", 2);
        serviceRequestsPage.ValidateDynamicTable("Flooring", 3);
        serviceRequestsPage.ValidateDynamicTable("Sub floor", 4);
        serviceRequestsPage.ValidateDynamicTable("Floor-other problem", 5);
        serviceRequestsPage.ValidateDynamicTable("Daily, weekdays only", 6);
        serviceRequestsPage.ValidateDynamicTable(date, 7);
        serviceRequestsPage.ValidateDynamicTable(date1, 8);
        serviceRequestsPage.EditRecurring();


        serviceRequestsPage.verifyText("Location", "All units - one request");
        serviceRequestsPage.verifyText("Service category", "Flooring");
        serviceRequestsPage.verifyText("Item", "Sub floor");
        serviceRequestsPage.verifyText("Service issue", "Floor-other problem");
        serviceRequestsPage.verifyDropDownText("Preset priority *", "5 - Low");
        serviceRequestsPage.verifyDropDownText("Frequency *", "Daily, weekdays only");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954394"})
    @Test(priority = 1, description = "Create a recurring SR template for a All Units One request - Frequency is \"Daily, including weekends\"")
    public void SR_954394() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954394");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("All", "1", "103", "Bedroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Daily, including weekends", "Y", 4, 14);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");
        String date = serviceRequestsPage.FutureDate(4);
        String date1 = serviceRequestsPage.FutureDate(14);
        serviceRequestsPage.ClickSort();
        serviceRequestsPage.ValidateDynamicTable("All units - one request", 2);
        serviceRequestsPage.ValidateDynamicTable("Flooring", 3);
        serviceRequestsPage.ValidateDynamicTable("Sub floor", 4);
        serviceRequestsPage.ValidateDynamicTable("Floor-other problem", 5);
        serviceRequestsPage.ValidateDynamicTable("Daily, including weekends", 6);
        serviceRequestsPage.ValidateDynamicTable(date, 7);
        serviceRequestsPage.ValidateDynamicTable(date1, 8);
        serviceRequestsPage.EditRecurring();


        serviceRequestsPage.verifyText("Location", "All units - one request");
        serviceRequestsPage.verifyText("Service category", "Flooring");
        serviceRequestsPage.verifyText("Item", "Sub floor");
        serviceRequestsPage.verifyText("Service issue", "Floor-other problem");
        serviceRequestsPage.verifyDropDownText("Preset priority *", "5 - Low");
        serviceRequestsPage.verifyDropDownText("Frequency *", "Daily, including weekends");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954395"})
    @Test(priority = 1, description = "Create a recurring SR template for a All Units One request - Frequency is \"Daily, including weekends\"")
    public void SR_954395() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954395");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("All", "1", "103", "Bedroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Weekly", "Y", 1, 7);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");
        String date = serviceRequestsPage.FutureDate(1);
        String date1 = serviceRequestsPage.FutureDate(7);
        serviceRequestsPage.ClickSort();
        serviceRequestsPage.ValidateDynamicTable("All units - one request", 2);
        serviceRequestsPage.ValidateDynamicTable("Flooring", 3);
        serviceRequestsPage.ValidateDynamicTable("Sub floor", 4);
        serviceRequestsPage.ValidateDynamicTable("Floor-other problem", 5);
        serviceRequestsPage.ValidateDynamicTable("Weekly", 6);
        serviceRequestsPage.ValidateDynamicTable(date, 7);
        serviceRequestsPage.ValidateDynamicTable(date1, 8);
        serviceRequestsPage.EditRecurring();


        serviceRequestsPage.verifyText("Location", "All units - one request");
        serviceRequestsPage.verifyText("Service category", "Flooring");
        serviceRequestsPage.verifyText("Item", "Sub floor");
        serviceRequestsPage.verifyText("Service issue", "Floor-other problem");
        serviceRequestsPage.verifyDropDownText("Preset priority *", "5 - Low");
        serviceRequestsPage.verifyDropDownText("Frequency *", "Weekly");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954396"})
    @Test(priority = 1, description = "Create a recurring SR template for All units One Request - Frequency is \"Every two weeks\"")
    public void SR_954396() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954396");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("All", "1", "103", "Bedroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Every two weeks", "Y", 4, 14);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");
        String date = serviceRequestsPage.FutureDate(4);
        String date1 = serviceRequestsPage.FutureDate(14);
        serviceRequestsPage.ClickSort();
        serviceRequestsPage.ValidateDynamicTable("All units - one request", 2);
        serviceRequestsPage.ValidateDynamicTable("Flooring", 3);
        serviceRequestsPage.ValidateDynamicTable("Sub floor", 4);
        serviceRequestsPage.ValidateDynamicTable("Floor-other problem", 5);
        serviceRequestsPage.ValidateDynamicTable("Every two weeks", 6);
        serviceRequestsPage.ValidateDynamicTable(date, 7);
        serviceRequestsPage.ValidateDynamicTable(date1, 8);
        serviceRequestsPage.EditRecurring();


        serviceRequestsPage.verifyText("Location", "All units - one request");
        serviceRequestsPage.verifyText("Service category", "Flooring");
        serviceRequestsPage.verifyText("Item", "Sub floor");
        serviceRequestsPage.verifyText("Service issue", "Floor-other problem");
        serviceRequestsPage.verifyDropDownText("Preset priority *", "5 - Low");
        serviceRequestsPage.verifyDropDownText("Frequency *", "Every two weeks");
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954245"})
    @Test(priority = 1, description = "[Building off] Create a recurring SR template for a Single Unit - Frequency is \"Daily, Including Weekends\"")
    public void SR_954245() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954245");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Garden Court");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("Y", "1", "12", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Preventative", "Daily, including weekends", "Y", 4, 15);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");

        String date = serviceRequestsPage.FutureDate(4);
        String date1 = serviceRequestsPage.FutureDate(15);
        serviceRequestsPage.ClickSort();
        serviceRequestsPage.ValidateDynamicTable("12", 2);
        serviceRequestsPage.ValidateDynamicTable("Flooring", 3);
        serviceRequestsPage.ValidateDynamicTable("Sub floor", 4);
        serviceRequestsPage.ValidateDynamicTable("Floor-other problem", 5);
        serviceRequestsPage.ValidateDynamicTable("Daily, including weekends", 6);
        serviceRequestsPage.ValidateDynamicTable(date, 7);
        serviceRequestsPage.ValidateDynamicTable(date1, 8);
        serviceRequestsPage.EditRecurring();


        serviceRequestsPage.verifyText("Location", "12");
        serviceRequestsPage.verifyText("Service category", "Flooring");
        serviceRequestsPage.verifyText("Item", "Sub floor");
        serviceRequestsPage.verifyText("Service issue", "Floor-other problem");
        serviceRequestsPage.verifyDropDownText("Preset priority *", "5 - Preventative");
        serviceRequestsPage.verifyDropDownText("Frequency *", "Daily, including weekends");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954259"})
    @Test(priority = 1, description = "[Building off] Create a recurring SR template for a Single Unit - Frequency is \"Every two weeks\"")
    public void SR_954259() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954259");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Garden Court");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("Y", "1", "12", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Preventative", "Every two weeks", "Y", 4, 15);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");

        String date = serviceRequestsPage.FutureDate(4);
        String date1 = serviceRequestsPage.FutureDate(15);
        serviceRequestsPage.ClickSort();
        serviceRequestsPage.ValidateDynamicTable("12", 2);
        serviceRequestsPage.ValidateDynamicTable("Flooring", 3);
        serviceRequestsPage.ValidateDynamicTable("Sub floor", 4);
        serviceRequestsPage.ValidateDynamicTable("Floor-other problem", 5);
        serviceRequestsPage.ValidateDynamicTable("Every two weeks", 6);
        serviceRequestsPage.ValidateDynamicTable(date, 7);
        serviceRequestsPage.ValidateDynamicTable(date1, 8);
        serviceRequestsPage.EditRecurring();


        serviceRequestsPage.verifyText("Location", "12");
        serviceRequestsPage.verifyText("Service category", "Flooring");
        serviceRequestsPage.verifyText("Item", "Sub floor");
        serviceRequestsPage.verifyText("Service issue", "Floor-other problem");
        serviceRequestsPage.verifyDropDownText("Preset priority *", "5 - Preventative");
        serviceRequestsPage.verifyDropDownText("Frequency *", "Every two weeks");
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954267"})
    @Test(priority = 1, description = "[Building off] Create a recurring SR template for a Single Unit - Frequency is \"Monthly\"")
    public void SR_954267() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954267");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Garden Court");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("Y", "1", "12", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Preventative", "Monthly", "Y", 4, 30);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");

        String date = serviceRequestsPage.FutureDate(4);
        String date1 = serviceRequestsPage.FutureDate(30);
        serviceRequestsPage.ClickSort();
        serviceRequestsPage.ValidateDynamicTable("12", 2);
        serviceRequestsPage.ValidateDynamicTable("Flooring", 3);
        serviceRequestsPage.ValidateDynamicTable("Sub floor", 4);
        serviceRequestsPage.ValidateDynamicTable("Floor-other problem", 5);
        serviceRequestsPage.ValidateDynamicTable("Monthly", 6);
        serviceRequestsPage.ValidateDynamicTable(date, 7);
        serviceRequestsPage.ValidateDynamicTable(date1, 8);
        serviceRequestsPage.EditRecurring();


        serviceRequestsPage.verifyText("Location", "12");
        serviceRequestsPage.verifyText("Service category", "Flooring");
        serviceRequestsPage.verifyText("Item", "Sub floor");
        serviceRequestsPage.verifyText("Service issue", "Floor-other problem");
        serviceRequestsPage.verifyDropDownText("Preset priority *", "5 - Preventative");
        serviceRequestsPage.verifyDropDownText("Frequency *", "Monthly");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954274"})
    @Test(priority = 1, description = "[Building off] Create a recurring SR template for a Single Unit - Frequency is \"Quarterly\"")
    public void SR_954274() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954274");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Garden Court");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("Y", "1", "12", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Preventative", "Quarterly", "Y", 4, 90);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");

        String date = serviceRequestsPage.FutureDate(4);
        String date1 = serviceRequestsPage.FutureDate(90);
        serviceRequestsPage.ClickSort();
        serviceRequestsPage.ValidateDynamicTable("12", 2);
        serviceRequestsPage.ValidateDynamicTable("Flooring", 3);
        serviceRequestsPage.ValidateDynamicTable("Sub floor", 4);
        serviceRequestsPage.ValidateDynamicTable("Floor-other problem", 5);
        serviceRequestsPage.ValidateDynamicTable("Quarterly", 6);
        serviceRequestsPage.ValidateDynamicTable(date, 7);
        serviceRequestsPage.ValidateDynamicTable(date1, 8);
        serviceRequestsPage.EditRecurring();


        serviceRequestsPage.verifyText("Location", "12");
        serviceRequestsPage.verifyText("Service category", "Flooring");
        serviceRequestsPage.verifyText("Item", "Sub floor");
        serviceRequestsPage.verifyText("Service issue", "Floor-other problem");
        serviceRequestsPage.verifyDropDownText("Preset priority *", "5 - Preventative");
        serviceRequestsPage.verifyDropDownText("Frequency *", "Quarterly");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954292"})
    @Test(priority = 1, description = "[Building off] Create a recurring SR template for a Single Unit - Frequency is \"Annually\"")
    public void SR_954292() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954292");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Garden Court");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("Y", "1", "12", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Preventative", "Annually", "Y", 4, 365);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");

        String date = serviceRequestsPage.FutureDate(4);
        String date1 = serviceRequestsPage.FutureDate(365);
        serviceRequestsPage.ClickSort();
        serviceRequestsPage.ValidateDynamicTable("12", 2);
        serviceRequestsPage.ValidateDynamicTable("Flooring", 3);
        serviceRequestsPage.ValidateDynamicTable("Sub floor", 4);
        serviceRequestsPage.ValidateDynamicTable("Floor-other problem", 5);
        serviceRequestsPage.ValidateDynamicTable("Annually", 6);
        serviceRequestsPage.ValidateDynamicTable(date, 7);
        serviceRequestsPage.ValidateDynamicTable(date1, 8);
        serviceRequestsPage.EditRecurring();


        serviceRequestsPage.verifyText("Location", "12");
        serviceRequestsPage.verifyText("Service category", "Flooring");
        serviceRequestsPage.verifyText("Item", "Sub floor");
        serviceRequestsPage.verifyText("Service issue", "Floor-other problem");
        serviceRequestsPage.verifyDropDownText("Preset priority *", "5 - Preventative");
        serviceRequestsPage.verifyDropDownText("Frequency *", "Annually");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954325"})
    @Test(priority = 1, description = "[Building off] Create a recurring SR template for a Single Unit - Frequency is \"Semi-annually\"")
    public void SR_954325() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954325");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Garden Court");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("Y", "1", "12", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Preventative", "Semi-annually", "Y", 4, 180);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");

        String date = serviceRequestsPage.FutureDate(4);
        String date1 = serviceRequestsPage.FutureDate(180);
        serviceRequestsPage.ClickSort();
        serviceRequestsPage.ValidateDynamicTable("12", 2);
        serviceRequestsPage.ValidateDynamicTable("Flooring", 3);
        serviceRequestsPage.ValidateDynamicTable("Sub floor", 4);
        serviceRequestsPage.ValidateDynamicTable("Floor-other problem", 5);
        serviceRequestsPage.ValidateDynamicTable("Semi-annually", 6);
        serviceRequestsPage.ValidateDynamicTable(date, 7);
        serviceRequestsPage.ValidateDynamicTable(date1, 8);
        serviceRequestsPage.EditRecurring();


        serviceRequestsPage.verifyText("Location", "12");
        serviceRequestsPage.verifyText("Service category", "Flooring");
        serviceRequestsPage.verifyText("Item", "Sub floor");
        serviceRequestsPage.verifyText("Service issue", "Floor-other problem");
        serviceRequestsPage.verifyDropDownText("Preset priority *", "5 - Preventative");
        serviceRequestsPage.verifyDropDownText("Frequency *", "Semi-annually");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954397"})
    @Test(priority = 1, description = "[Building OFF - Create a recurring SR template for Multiple units - Each Unit] Frequency is \"Monthtly\"")
    public void SR_954397() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954397");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameShepard);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("Multiple units - each unit", "1", "101A", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Monthly", "Y", 4, 30);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");

        String date = serviceRequestsPage.FutureDate(4);
        String date1 = serviceRequestsPage.FutureDate(30);
        serviceRequestsPage.ClickSort();
        serviceRequestsPage.ValidateDynamicTable("Multiple units - each unit", 2);
        serviceRequestsPage.ValidateDynamicTable("Flooring", 3);
        serviceRequestsPage.ValidateDynamicTable("Sub floor", 4);
        serviceRequestsPage.ValidateDynamicTable("Floor-other problem", 5);
        serviceRequestsPage.ValidateDynamicTable("Monthly", 6);
        serviceRequestsPage.ValidateDynamicTable(date, 7);
        serviceRequestsPage.ValidateDynamicTable(date1, 8);
        serviceRequestsPage.EditRecurring();


        serviceRequestsPage.verifyText("Location", "Multiple units - each unit");
        serviceRequestsPage.verifyText("Service category", "Flooring");
        serviceRequestsPage.verifyText("Item", "Sub floor");
        serviceRequestsPage.verifyText("Service issue", "Floor-other problem");
        serviceRequestsPage.verifyDropDownText("Preset priority *", "5 - Preventative");
        serviceRequestsPage.verifyDropDownText("Frequency *", "Monthly");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954398"})
    @Test(priority = 1, description = "[Building OFF - Create a recurring SR template for Multiple units - Each Unit] Frequency is \"Quarterly\"")
    public void SR_954398() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954398");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameShepard);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("Multiple units - each unit", "1", "101A", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Quarterly", "Y", 4, 90);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");

        String date = serviceRequestsPage.FutureDate(4);
        String date1 = serviceRequestsPage.FutureDate(90);
        serviceRequestsPage.ClickSort();
        serviceRequestsPage.ValidateDynamicTable("Multiple units - each unit", 2);
        serviceRequestsPage.ValidateDynamicTable("Flooring", 3);
        serviceRequestsPage.ValidateDynamicTable("Sub floor", 4);
        serviceRequestsPage.ValidateDynamicTable("Floor-other problem", 5);
        serviceRequestsPage.ValidateDynamicTable("Quarterly", 6);
        serviceRequestsPage.ValidateDynamicTable(date, 7);
        serviceRequestsPage.ValidateDynamicTable(date1, 8);

        serviceRequestsPage.EditRecurring();

        serviceRequestsPage.verifyText("Location", "Multiple units - each unit");
        serviceRequestsPage.verifyText("Service category", "Flooring");
        serviceRequestsPage.verifyText("Item", "Sub floor");
        serviceRequestsPage.verifyText("Service issue", "Floor-other problem");
        serviceRequestsPage.verifyDropDownText("Preset priority *", "5 - Preventative");
        serviceRequestsPage.verifyDropDownText("Frequency *", "Quarterly");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954399"})
    @Test(priority = 1, description = "[Building ON - Create a recurring SR template for Multiple units - Each Unit] Frequency is \"Quarterly\"")
    public void SR_954399() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954399");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("X", "1", name1, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Quarterly", "Y", 4, 90);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");

        String date = serviceRequestsPage.FutureDate(4);
        String date1 = serviceRequestsPage.FutureDate(90);
        serviceRequestsPage.ClickSort();
        serviceRequestsPage.ValidateDynamicTable("Multiple units - each unit", 2);
        serviceRequestsPage.ValidateDynamicTable("Flooring", 3);
        serviceRequestsPage.ValidateDynamicTable("Sub floor", 4);
        serviceRequestsPage.ValidateDynamicTable("Floor-other problem", 5);
        serviceRequestsPage.ValidateDynamicTable("Quarterly", 6);
        serviceRequestsPage.ValidateDynamicTable(date, 7);
        serviceRequestsPage.ValidateDynamicTable(date1, 8);

        serviceRequestsPage.EditRecurring();

        serviceRequestsPage.verifyText("Location", "Multiple units - each unit");
        serviceRequestsPage.verifyText("Service category", "Flooring");
        serviceRequestsPage.verifyText("Item", "Sub floor");
        serviceRequestsPage.verifyText("Service issue", "Floor-other problem");
        serviceRequestsPage.verifyDropDownText("Preset priority *", "5 - Low");
        serviceRequestsPage.verifyDropDownText("Frequency *", "Quarterly");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1021560"})
    @Test(priority = 1, description = "[Building ON - Create a recurring SR template for Multiple units - Each Unit] Frequency is \"Monthly\"")
    public void SR_1021560() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1021560");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("X", "1", name1, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Monthly", "Y", 4, 30);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");

        String date = serviceRequestsPage.FutureDate(4);
        String date1 = serviceRequestsPage.FutureDate(30);
        serviceRequestsPage.ClickSort();
        serviceRequestsPage.ValidateDynamicTable("Multiple units - each unit", 2);
        serviceRequestsPage.ValidateDynamicTable("Flooring", 3);
        serviceRequestsPage.ValidateDynamicTable("Sub floor", 4);
        serviceRequestsPage.ValidateDynamicTable("Floor-other problem", 5);
        serviceRequestsPage.ValidateDynamicTable("Monthly", 6);
        serviceRequestsPage.ValidateDynamicTable(date, 7);
        serviceRequestsPage.ValidateDynamicTable(date1, 8);

        serviceRequestsPage.EditRecurring();

        serviceRequestsPage.verifyText("Location", "Multiple units - each unit");
        serviceRequestsPage.verifyText("Service category", "Flooring");
        serviceRequestsPage.verifyText("Item", "Sub floor");
        serviceRequestsPage.verifyText("Service issue", "Floor-other problem");
        serviceRequestsPage.verifyDropDownText("Preset priority *", "5 - Low");
        serviceRequestsPage.verifyDropDownText("Frequency *", "Monthly");
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954357"})
    @Test(priority = 1, description = "[Building ON] Create a recurring SR template for a Single Unit - Frequency is \"Monthly\"")
    public void SR_954357() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954357");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("N", "1", "103", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Monthly", "Y", 4, 30);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");


        String date = serviceRequestsPage.FutureDate(4);
        String date1 = serviceRequestsPage.FutureDate(30);
        serviceRequestsPage.ClickSort();
        serviceRequestsPage.ValidateDynamicTable("1-103", 2);
        serviceRequestsPage.ValidateDynamicTable("Flooring", 3);
        serviceRequestsPage.ValidateDynamicTable("Sub floor", 4);
        serviceRequestsPage.ValidateDynamicTable("Floor-other problem", 5);
        serviceRequestsPage.ValidateDynamicTable("Monthly", 6);
        serviceRequestsPage.ValidateDynamicTable(date, 7);
        serviceRequestsPage.ValidateDynamicTable(date1, 8);

        serviceRequestsPage.EditRecurring();

        serviceRequestsPage.verifyText("Location", "1-103");
        serviceRequestsPage.verifyText("Service category", "Flooring");
        serviceRequestsPage.verifyText("Item", "Sub floor");
        serviceRequestsPage.verifyText("Service issue", "Floor-other problem");
        serviceRequestsPage.verifyDropDownText("Preset priority *", "5 - Low");
        serviceRequestsPage.verifyDropDownText("Frequency *", "Monthly");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954358"})
    @Test(priority = 1, description = "[Building ON] Create a recurring SR template for a Single Unit - Frequency is \"Quarterly\"")
    public void SR_954358() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954358");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("N", "1", "103", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Quarterly", "Y", 4, 90);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");


        String date = serviceRequestsPage.FutureDate(4);
        String date1 = serviceRequestsPage.FutureDate(90);
        serviceRequestsPage.ClickSort();
        serviceRequestsPage.ValidateDynamicTable("1-103", 2);
        serviceRequestsPage.ValidateDynamicTable("Flooring", 3);
        serviceRequestsPage.ValidateDynamicTable("Sub floor", 4);
        serviceRequestsPage.ValidateDynamicTable("Floor-other problem", 5);
        serviceRequestsPage.ValidateDynamicTable("Quarterly", 6);
        serviceRequestsPage.ValidateDynamicTable(date, 7);
        serviceRequestsPage.ValidateDynamicTable(date1, 8);

        serviceRequestsPage.EditRecurring();

        serviceRequestsPage.verifyText("Location", "1-103");
        serviceRequestsPage.verifyText("Service category", "Flooring");
        serviceRequestsPage.verifyText("Item", "Sub floor");
        serviceRequestsPage.verifyText("Service issue", "Floor-other problem");
        serviceRequestsPage.verifyDropDownText("Preset priority *", "5 - Low");
        serviceRequestsPage.verifyDropDownText("Frequency *", "Quarterly");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954359"})
    @Test(priority = 1, description = "[Building ON] Create a recurring SR template for a Single Unit - Frequency is \"Annually\"")
    public void SR_954359() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954359");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("N", "1", "103", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Annually", "Y", 4, 365);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");


        String date = serviceRequestsPage.FutureDate(4);
        String date1 = serviceRequestsPage.FutureDate(365);
        serviceRequestsPage.ClickSort();
        serviceRequestsPage.ValidateDynamicTable("1-103", 2);
        serviceRequestsPage.ValidateDynamicTable("Flooring", 3);
        serviceRequestsPage.ValidateDynamicTable("Sub floor", 4);
        serviceRequestsPage.ValidateDynamicTable("Floor-other problem", 5);
        serviceRequestsPage.ValidateDynamicTable("Annually", 6);
        serviceRequestsPage.ValidateDynamicTable(date, 7);
        serviceRequestsPage.ValidateDynamicTable(date1, 8);

        serviceRequestsPage.EditRecurring();

        serviceRequestsPage.verifyText("Location", "1-103");
        serviceRequestsPage.verifyText("Service category", "Flooring");
        serviceRequestsPage.verifyText("Item", "Sub floor");
        serviceRequestsPage.verifyText("Service issue", "Floor-other problem");
        serviceRequestsPage.verifyDropDownText("Preset priority *", "5 - Low");
        serviceRequestsPage.verifyDropDownText("Frequency *", "Annually");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954360"})
    @Test(priority = 1, description = "[Building ON] Create a recurring SR template for a Single Unit - Frequency is \"Semi-annually\"")
    public void SR_954360() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954360");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("N", "1", "103", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Semi-annually", "Y", 4, 180);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");


        String date = serviceRequestsPage.FutureDate(4);
        String date1 = serviceRequestsPage.FutureDate(180);
        serviceRequestsPage.ClickSort();
        serviceRequestsPage.ValidateDynamicTable("1-103", 2);
        serviceRequestsPage.ValidateDynamicTable("Flooring", 3);
        serviceRequestsPage.ValidateDynamicTable("Sub floor", 4);
        serviceRequestsPage.ValidateDynamicTable("Floor-other problem", 5);
        serviceRequestsPage.ValidateDynamicTable("Semi-annually", 6);
        serviceRequestsPage.ValidateDynamicTable(date, 7);
        serviceRequestsPage.ValidateDynamicTable(date1, 8);

        serviceRequestsPage.EditRecurring();

        serviceRequestsPage.verifyText("Location", "1-103");
        serviceRequestsPage.verifyText("Service category", "Flooring");
        serviceRequestsPage.verifyText("Item", "Sub floor");
        serviceRequestsPage.verifyText("Service issue", "Floor-other problem");
        serviceRequestsPage.verifyDropDownText("Preset priority *", "5 - Low");
        serviceRequestsPage.verifyDropDownText("Frequency *", "Semi-annually");
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954372"})
    @Test(priority = 1, description = "Create a recurring SR template for a Common Area - Frequency is \"Daily, Weekdays only\"")
    public void SR_954372() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954372");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("Common", "1", "103", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Daily, weekdays only", "Y", 2, 8);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");

        String date = serviceRequestsPage.FutureDate(2);
        String date1 = serviceRequestsPage.FutureDate(8);
        serviceRequestsPage.ClickSort();
        serviceRequestsPage.ValidateDynamicTable("Clubhouse", 2);
        serviceRequestsPage.ValidateDynamicTable("Flooring", 3);
        serviceRequestsPage.ValidateDynamicTable("Sub floor", 4);
        serviceRequestsPage.ValidateDynamicTable("Floor-other problem", 5);
        serviceRequestsPage.ValidateDynamicTable("Daily, weekdays only", 6);
        serviceRequestsPage.ValidateDynamicTable(date, 7);
        serviceRequestsPage.ValidateDynamicTable(date1, 8);

        serviceRequestsPage.EditRecurring();

        serviceRequestsPage.verifyText("Location", "Clubhouse");
        serviceRequestsPage.verifyText("Service category", "Flooring");
        serviceRequestsPage.verifyText("Item", "Sub floor");
        serviceRequestsPage.verifyText("Service issue", "Floor-other problem");
        serviceRequestsPage.verifyDropDownText("Preset priority *", "5 - Low");
        serviceRequestsPage.verifyDropDownText("Frequency *", "Daily, weekdays only");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954373"})
    @Test(priority = 1, description = "Create a recurring SR template for a Common Area - Frequency is \"Daily, Including Weekends\"")
    public void SR_954373() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954373");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("Common", "1", "103", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Daily, including weekends", "Y", 2, 8);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");

        String date = serviceRequestsPage.FutureDate(2);
        String date1 = serviceRequestsPage.FutureDate(8);
        serviceRequestsPage.ClickSort();
        serviceRequestsPage.ValidateDynamicTable("Clubhouse", 2);
        serviceRequestsPage.ValidateDynamicTable("Flooring", 3);
        serviceRequestsPage.ValidateDynamicTable("Sub floor", 4);
        serviceRequestsPage.ValidateDynamicTable("Floor-other problem", 5);
        serviceRequestsPage.ValidateDynamicTable("Daily, including weekends", 6);
        serviceRequestsPage.ValidateDynamicTable(date, 7);
        serviceRequestsPage.ValidateDynamicTable(date1, 8);

        serviceRequestsPage.EditRecurring();

        serviceRequestsPage.verifyText("Location", "Clubhouse");
        serviceRequestsPage.verifyText("Service category", "Flooring");
        serviceRequestsPage.verifyText("Item", "Sub floor");
        serviceRequestsPage.verifyText("Service issue", "Floor-other problem");
        serviceRequestsPage.verifyDropDownText("Preset priority *", "5 - Low");
        serviceRequestsPage.verifyDropDownText("Frequency *", "Daily, including weekends");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954374"})
    @Test(priority = 1, description = "Create a recurring SR template for a Common Area - Frequency is \"Weekly\"")
    public void SR_954374() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954374");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("Common", "1", "103", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Weekly", "Y", 2, 8);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");

        String date = serviceRequestsPage.FutureDate(2);
        String date1 = serviceRequestsPage.FutureDate(8);
        serviceRequestsPage.ClickSort();
        serviceRequestsPage.ValidateDynamicTable("Clubhouse", 2);
        serviceRequestsPage.ValidateDynamicTable("Flooring", 3);
        serviceRequestsPage.ValidateDynamicTable("Sub floor", 4);
        serviceRequestsPage.ValidateDynamicTable("Floor-other problem", 5);
        serviceRequestsPage.ValidateDynamicTable("Weekly", 6);
        serviceRequestsPage.ValidateDynamicTable(date, 7);
        serviceRequestsPage.ValidateDynamicTable(date1, 8);

        serviceRequestsPage.EditRecurring();

        serviceRequestsPage.verifyText("Location", "Clubhouse");
        serviceRequestsPage.verifyText("Service category", "Flooring");
        serviceRequestsPage.verifyText("Item", "Sub floor");
        serviceRequestsPage.verifyText("Service issue", "Floor-other problem");
        serviceRequestsPage.verifyDropDownText("Preset priority *", "5 - Low");
        serviceRequestsPage.verifyDropDownText("Frequency *", "Weekly");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954378"})
    @Test(priority = 1, description = "Create a recurring SR template for a Common Area - Frequency is \"Annually\"")
    public void SR_954378() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954378");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("Common", "1", "103", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Annually", "Y", 2, 365);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");

        String date = serviceRequestsPage.FutureDate(2);
        String date1 = serviceRequestsPage.FutureDate(365);
        serviceRequestsPage.ClickSort();
        serviceRequestsPage.ValidateDynamicTable("Clubhouse", 2);
        serviceRequestsPage.ValidateDynamicTable("Flooring", 3);
        serviceRequestsPage.ValidateDynamicTable("Sub floor", 4);
        serviceRequestsPage.ValidateDynamicTable("Floor-other problem", 5);
        serviceRequestsPage.ValidateDynamicTable("Annually", 6);
        serviceRequestsPage.ValidateDynamicTable(date, 7);
        serviceRequestsPage.ValidateDynamicTable(date1, 8);

        serviceRequestsPage.EditRecurring();

        serviceRequestsPage.verifyText("Location", "Clubhouse");
        serviceRequestsPage.verifyText("Service category", "Flooring");
        serviceRequestsPage.verifyText("Item", "Sub floor");
        serviceRequestsPage.verifyText("Service issue", "Floor-other problem");
        serviceRequestsPage.verifyDropDownText("Preset priority *", "5 - Low");
        serviceRequestsPage.verifyDropDownText("Frequency *", "Annually");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954379"})
    @Test(priority = 1, description = "Create a recurring SR template for a Common Area - Frequency is \"Semi-Annually\"")
    public void SR_954379() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954379");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.sleep();
        serviceRequestsPage.createRecurringServiceRequest("Common", "1", "103", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Semi-annually", "Y", 2, 180);
        serviceRequestsPage.verifyToastMessage("Success; Recurring Request Created!");

        String date = serviceRequestsPage.FutureDate(2);
        String date1 = serviceRequestsPage.FutureDate(180);
        serviceRequestsPage.ClickSort();
        serviceRequestsPage.ValidateDynamicTable("Clubhouse", 2);
        serviceRequestsPage.ValidateDynamicTable("Flooring", 3);
        serviceRequestsPage.ValidateDynamicTable("Sub floor", 4);
        serviceRequestsPage.ValidateDynamicTable("Floor-other problem", 5);
        serviceRequestsPage.ValidateDynamicTable("Semi-annually", 6);
        serviceRequestsPage.ValidateDynamicTable(date, 7);
        serviceRequestsPage.ValidateDynamicTable(date1, 8);

        serviceRequestsPage.EditRecurring();

        serviceRequestsPage.verifyText("Location", "Clubhouse");
        serviceRequestsPage.verifyText("Service category", "Flooring");
        serviceRequestsPage.verifyText("Item", "Sub floor");
        serviceRequestsPage.verifyText("Service issue", "Floor-other problem");
        serviceRequestsPage.verifyDropDownText("Preset priority *", "5 - Low");
        serviceRequestsPage.verifyDropDownText("Frequency *", "Semi-annually");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1681585", "1681588", "1941388"})
    @Test(priority = 1, description = "Change request location from common area to occupied unit")
    public void SR_1681585() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1681585");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestCommonArea("Common area", "N", "Exercise area", "Bedroom", "Flooring", "Carpet", "Carpet damaged", "5 - Low", "Email", "Y", "");

        serviceRequestsPage.clickToast();
        serviceRequestsPage.refresh();
        serviceRequestsPage.Wait();
        String no = serviceRequestsPage.requestNumber();
        // serviceRequestsPage.verifyResidentInfo("auto", "1231231231", "test@test.com");

        //changing the Location  to Occupied Unit
        serviceRequestsPage.verifyRequest("Change Location");
        explicitWait(4);
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeLocationTypeDropDown, serviceRequestsPage.changeLocationTypeDropDownOptions, "Single Unit");
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeBuildingTypeDropDown, serviceRequestsPage.changeBuildingTypeDropDownOptions, "1");
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeUnitDropDown, serviceRequestsPage.changeUnitDropDownOptions, name2);
        explicitWait(2);
        serviceRequestsPage.click(serviceRequestsPage.changeSubmitBtn, "");
        serviceRequestsPage.verifyToastMessage("The location of the following service requests has been changed.");
        explicitWait(5);


        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Location changed from Exercise area to 1-101.");
        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, "");
        //serviceRequestsPage.verifyResidentInfo("","(000) 000-0000","none@blackhole.realpage.com");

        // changing the Location to Non-Occupied unit
        serviceRequestsPage.verifyRequest("Change Location");
        explicitWait(2);
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeLocationTypeDropDown, serviceRequestsPage.changeLocationTypeDropDownOptions, "Single Unit");
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeBuildingTypeDropDown, serviceRequestsPage.changeBuildingTypeDropDownOptions, "1");
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeUnitDropDown, serviceRequestsPage.changeUnitDropDownOptions, "103");
        explicitWait(2);
        serviceRequestsPage.click(serviceRequestsPage.changeSubmitBtn, "");
        serviceRequestsPage.verifyToastMessage("The location of the following service requests has been changed.");
        //serviceRequestsPage.verifyResidentInfo("", "", "");

        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Location changed from 1-101 to 1-103.");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1304628", "1304637", "1941389"})
    @Test(priority = 1, description = "Change request location from common area to a vacant unit")
    public void SR_1304628() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1304628");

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

        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Created", "In progress", "Created by user");

        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, "");
        // serviceRequestsPage.verifyResidentInfo("John Hayworth","(000) 000-0000","none@blackhole.realpage.com");

        serviceRequestsPage.verifyRequest("Change Location");
        explicitWait(4);

        //Scenario: occupied to different occupied
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeLocationTypeDropDown, serviceRequestsPage.changeLocationTypeDropDownOptions, "Single Unit");
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeBuildingTypeDropDown, serviceRequestsPage.changeBuildingTypeDropDownOptions, "1");
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeUnitDropDown, serviceRequestsPage.changeUnitDropDownOptions, "104 - John Redmond");
        explicitWait(3);
        serviceRequestsPage.click(serviceRequestsPage.changeSubmitBtn, "");
        serviceRequestsPage.verifyToastMessage("The location of the following service requests has been changed.");
        // serviceRequestsPage.verifyResidentInfo("John Redmond","(972) 555-5555","none@blackhole.realpage.com");

        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Location changed from 1-101 to 1-104.");

        // change the Location from Occupied unit to  Occupied vacant
        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, "");
        serviceRequestsPage.verifyRequest("Change Location");
        explicitWait(4);

        //Scenario: occupied to different occupied
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeLocationTypeDropDown, serviceRequestsPage.changeLocationTypeDropDownOptions, "Single Unit");
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeBuildingTypeDropDown, serviceRequestsPage.changeBuildingTypeDropDownOptions, "1");
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeUnitDropDown, serviceRequestsPage.changeUnitDropDownOptions, "103");
        explicitWait(3);
        serviceRequestsPage.click(serviceRequestsPage.changeSubmitBtn, "");
        serviceRequestsPage.verifyToastMessage("The location of the following service requests has been changed.");
        //serviceRequestsPage.verifyResidentInfo("", "", "");
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Location changed from 1-104 to 1-103.");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1304639", "1341318"})
    @Test(priority = 1, description = "Change request location from occupied unit to Common Area")
    public void SR_1304639() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1304639");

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
        //serviceRequestsPage.verifyResidentInfo("John Hayworth","(000) 000-0000","none@blackhole.realpage.com");
/*
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Created", "In progress", "Created by user");

        serviceRequestsPage.click(serviceRequestsPage.tabGeneral,"");*/
        serviceRequestsPage.verifyRequest("Change Location");
        explicitWait(2);

        //Scenario: single unit to Common Area.
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeLocationTypeDropDown, serviceRequestsPage.changeLocationTypeDropDownOptions, "Common area");
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeAreaTypeDropDown, serviceRequestsPage.changeAreaTypeDropDownOptions, "Clubhouse");
        explicitWait(2);
        serviceRequestsPage.click(serviceRequestsPage.changeSubmitBtn, "");
        serviceRequestsPage.verifyToastMessage("The location of the following service requests has been changed.");
        serviceRequestsPage.verifyResidentInfo("", "", "");

        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Location changed from 1-101 to Clubhouse.");


        //Scenario:  Common Area to different common area
        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, "");

        serviceRequestsPage.verifyRequest("Change Location");
        explicitWait(2);
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeLocationTypeDropDown, serviceRequestsPage.changeLocationTypeDropDownOptions, "Common area");
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeAreaTypeDropDown, serviceRequestsPage.changeAreaTypeDropDownOptions, "Building 1");
        explicitWait(2);
        serviceRequestsPage.click(serviceRequestsPage.changeSubmitBtn, "");
        serviceRequestsPage.verifyToastMessage("The location of the following service requests has been changed.");
        serviceRequestsPage.verifyResidentInfo("", "", "");

        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Location changed from Clubhouse to Building 1.");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1273367", "1063431"})
    @Test(priority = 1, description = "Add time worked entry on complete related requests")
    public void SR_1273367() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1273367");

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
        System.out.println("Number" + no);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.Wait();
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.UseActualDate();
        serviceRequestsPage.addTimeWork(group, "Maint tech 1");
        serviceRequestsPage.addTimeWorkSelectTechnician("David Johnson");
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.addNotesToTimeWork();
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");

        serviceRequestsPage.SelectTime("12:15 AM", "Y");

        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, "");
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.clickCompleteAsideSubmit();


        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.clickCompleted();
        serviceRequestsPage.validateCompleteStatus("Completed Past 7 Days");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.colorValidation();
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.verifyCompleteRecord("Completed", "Complete", "Updated by User");
        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, "");
        serviceRequestsPage.verifyRequest("Re-open request");
        serviceRequestsPage.click(serviceRequestsPage.reOpenSubmitBtn, "");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.Wait();
        serviceRequestsPage.clickUnit();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063840"})
    @Test(priority = 1, description = "Enter a responded date/time and response method on service request")
    public void SR_1063840() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063840");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequest("1", name2, "Exterior", "Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", " ", " ");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        serviceRequestsPage.clickOnEditSrToggle();
        String time = serviceRequestsPage.updateSrWithResponseMethod();
        serviceRequestsPage.verifyResponseMethodUpdated(time);
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Updated by user. The Responded on Date/time was set to");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063471"})
    @Test(priority = 1, description = "Override complete date and time on the complete related requests")
    public void SR_1063471() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063471");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequest("1", "104 - John Redmond", "Exterior", "Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", " ", " ");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyRequest("Add Related Request");
        serviceRequestsPage.AddRelatedRequest("Doors and locks", "Garage door", "Gar door damaged/broken", "5 - Low", "assignWgp");
        serviceRequestsPage.verifyToastMessage("Related request added!");
        serviceRequestsPage.Wait();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        String srNo = no.substring(0, no.length() - 1) + "2";
        serviceRequestsPage.selectUnitNumber("Find By Request Number", srNo);
        serviceRequestsPage.clickUnit();
       serviceRequestsPage.completeAddRelatedRequest("Oiled garage door");
        serviceRequestsPage.overrideCompleteDateTime(srNo);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.validateOverrideCompleteDateTime(srNo, "Actual completed date and time ", serviceRequestsPage.getPreviousDate(prodDtFormat, 2));
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1484871"})
    @Test(priority = 1, description = "Add responded date/time on the complete related requests")
    public void SR_1484871() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1484871");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequest("1", "104 - John Redmond", "Exterior", "Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", " ", " ");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyRequest("Add Related Request");
        serviceRequestsPage.AddRelatedRequest("Doors and locks", "Garage door", "Gar door damaged/broken", "5 - Low", "assignWgp");
        serviceRequestsPage.verifyToastMessage("Related request added!");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        String srNo = no.substring(0, no.length() - 1) + "2";
        serviceRequestsPage.selectUnitNumber("Find By Request Number", srNo);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.completeAddRelatedRequest("Oiled garage door");
        serviceRequestsPage.addRespondedOnDateTimeToAddRelatedSr(srNo);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.validateOverrideCompleteDateTime(srNo, "Responded date and time", serviceRequestsPage.getPreviousDate(dtFormat, 1));
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1941359"})
    @Test(priority = 1, description = "[SR] Edit the Permission to Enter of the created Service Request")
    public void SR_1941359() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1941359");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequest("2", "206 - Sarah Davis", "Exterior", "Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", " ", " ");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        //  serviceRequestsPage.verifyEditPermissionOnSr("Call for entry", "Enter by appointment only");
        serviceRequestsPage.verifyEditPermissionOnSr("Enter by appointment only", "Enter any time");
        serviceRequestsPage.verifyEditPermissionOnSr("Enter any time", "Enter any time");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1941380"})
    @Test(priority = 1, description = "[SR] Add Related SR - Permission To Enter is set")
    public void SR_1941380() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1941380");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequest("2", "206 - Sarah Davis", "Exterior", "Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", " ", " ");
        serviceRequestsPage.clickToast();
        String sr1 = serviceRequestsPage.requestNumber();
        System.out.println("SR No" + sr1);
        serviceRequestsPage.verifyAddRelatedPermissionToEnter("No Pet Warnings, No Additional Comments", "Enter by appointment only");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequest("1", "104 - John Redmond", "Exterior", "Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", " ", " ");
        serviceRequestsPage.clickToast();
        String sr2 = serviceRequestsPage.requestNumber();
        System.out.println("SR No" + sr2);
        serviceRequestsPage.verifyAddRelatedPermissionToEnter("No Pet Warnings, No Additional Comments", "Enter by appointment only");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequest("1", "103", "Exterior", "Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", " ", " ");
        serviceRequestsPage.clickToast();
        String sr3 = serviceRequestsPage.requestNumber();
        System.out.println("SR No" + sr3);
        serviceRequestsPage.verifyAddRelatedPermissionToEnter("No Pet Warnings, No Additional Comments", "Enter any time");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1941375"})
    @Test(priority = 1, description = "Change the request location of service request with related requests assigned to  occupied unit")
    public void SR_1941375() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1941375");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequest("1", "104 - John Redmond", "Exterior", "Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", " ", " ");
        serviceRequestsPage.clickToast();
        String sr = serviceRequestsPage.requestNumber();

        serviceRequestsPage.verifyRequest("Add Related Request");
        serviceRequestsPage.AddRelatedRequest("Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", "na");
        serviceRequestsPage.verifyToastMessage("Related request added!");
        serviceRequestsPage.verifyRequest("Add Related Request");
        serviceRequestsPage.AddRelatedRequest("Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", "na");
        serviceRequestsPage.verifyToastMessage("Related request added!");
        serviceRequestsPage.changeRequestLocation("2", "206 - Sarah Davis", "Sarah Davis", "(023) 659-8745", "test@email.com", sr);
        serviceRequestsPage.validateChangeLocation(0, "2", "206 - Sarah Davis", "Sarah Davis", "(023) 659-8745", "test@email.com");
        serviceRequestsPage.tabGeneral.click();
        explicitWait(2);
        serviceRequestsPage.validateChangeLocation(2, "2", "206 - Sarah Davis", "Sarah Davis", "(023) 659-8745", "test@email.com");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"974302"})
    @Test(priority = 1, description = "Edit request on Service Request Details Page - Populate/Change Schedule start date ONLY")
    public void SR_974302() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("974302");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        CalendarPage calendarPage = getPageFactory().getPageObject(CalendarPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createNewServiceRequest("1", "101", "Flooring", "Sub floor", "Water seeping through subfloor", "3 - High");
      /*  serviceRequestsPage.advanceFilterByPriority("3 - High");
        serviceRequestsPage.findByPriority("3 - High");*/
        serviceRequestsPage.ClickEditServiceRequest();
        serviceRequestsPage.EnterScheduleStartDate();
        serviceRequestsPage.EnterScheduleStartTime("04:00 pm - 06:00 pm");
        serviceRequestsPage.ClickEditSRSubmit();


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1941360", "1635905", "1063875"})
    @Test(priority = 1, description = "[SR] Edit Service Request - Remove the Asset")
    public void SR_1941360() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1941360");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Assets");

        AssetsPage assetPage = getPageFactory().getPageObject(AssetsPage.class);
        String assetNumber = "0";
        assetNumber = assetPage.createCommonArea("Common area", "Clubhouse", "Bedroom", "Flooring", "Carpet", "Whirlpool", "White", "Poor", "Retire Asset");
        assetPage.isDuplicateAssetPageDisplayed();
        assetPage.searchValue(assetNumber);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestCommonArea("Common area", "N", "Clubhouse", "Bathroom", "Flooring", "Carpet", "Carpet damaged", "5 - Low", "Email", "Y", assetNumber);

        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.refresh();
        serviceRequestsPage.Wait();
        serviceRequestsPage.verifyAssetInGeneral(assetNumber);

        serviceRequestsPage.refresh();
        serviceRequestsPage.Wait();
        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.ValidateContainsData("Verify the asset in Edit Request", serviceRequestsPage.editAssetTxt.getText(), assetNumber);
        serviceRequestsPage.selectEditAssetNumber("Choose");
        serviceRequestsPage.click(serviceRequestsPage.editSRSubmitBtn, "");
        serviceRequestsPage.Wait();
        serviceRequestsPage.verifyAsset();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"954377"})
    @Test(priority = 1, description = "Change the request location of service request with related requests assigned to  occupied unit")
    public void SR_954377() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("954377");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "104 - John Redmond", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();

        serviceRequestsPage.verifyRequest("Add Related Request");
        serviceRequestsPage.AddRelatedRequest("Flooring", "Sub floor", "Floor-other problem", "5 - Low", "na");
        serviceRequestsPage.verifyToastMessage("Related request added!");

        serviceRequestsPage.verifyRequest("Add Related Request");
        serviceRequestsPage.AddRelatedRequest("Flooring", "Sub floor", "Floor-other problem", "5 - Low", "na");

        serviceRequestsPage.verifyToastMessage("Related request added!");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();

        // changing the  One Location to another Location  unit
        serviceRequestsPage.verifyRequest("Change Location");
        explicitWait(2);
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeLocationTypeDropDown, serviceRequestsPage.changeLocationTypeDropDownOptions, "Single Unit");
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeBuildingTypeDropDown, serviceRequestsPage.changeBuildingTypeDropDownOptions, "1");
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeUnitDropDown, serviceRequestsPage.changeUnitDropDownOptions, "106 - Meghana Bai");
        explicitWait(2);
        serviceRequestsPage.click(serviceRequestsPage.changeSubmitBtn, "");
        serviceRequestsPage.verifyToastMessage("The location of the following service requests has been changed.");
        serviceRequestsPage.verifyResidentInfo("Meghana Bai", "", "none@blackhole.realpage.com");

        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Location changed from 1-104 to 1-106.");

        String srNo = no.substring(0, no.length() - 1) + "2";

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", srNo);
        explicitWait(5);
        serviceRequestsPage.clickUnit();

        // changing the  One Location to another Location  unit
        serviceRequestsPage.verifyRequest("Change Location");
        explicitWait(2);
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeLocationTypeDropDown, serviceRequestsPage.changeLocationTypeDropDownOptions, "Single Unit");
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeBuildingTypeDropDown, serviceRequestsPage.changeBuildingTypeDropDownOptions, "1");
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeUnitDropDown, serviceRequestsPage.changeUnitDropDownOptions, "104 - John Redmond");
        explicitWait(2);
        serviceRequestsPage.click(serviceRequestsPage.changeSubmitBtn, "");
        serviceRequestsPage.verifyToastMessage("The location of the following service requests has been changed.");
        //serviceRequestsPage.verifyResidentInfo("John Redmond", "(404) 675-3456", "johnredomond@none.com");

        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Location changed from 1-106 to 1-104.");


        String srNo1 = no.substring(0, no.length() - 1) + "3";

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", srNo);
        explicitWait(4);
        serviceRequestsPage.clickUnit();
        // changing the  One Location to another Location  unit
        serviceRequestsPage.verifyRequest("Change Location");
        explicitWait(2);
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeLocationTypeDropDown, serviceRequestsPage.changeLocationTypeDropDownOptions, "Single Unit");
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeBuildingTypeDropDown, serviceRequestsPage.changeBuildingTypeDropDownOptions, "1");
        serviceRequestsPage.selectDropDown(serviceRequestsPage.changeUnitDropDown, serviceRequestsPage.changeUnitDropDownOptions, "107 - Robin Deskins");
        explicitWait(2);
        serviceRequestsPage.click(serviceRequestsPage.changeSubmitBtn, "");
        serviceRequestsPage.verifyToastMessage("The location of the following service requests has been changed.");
        serviceRequestsPage.verifyResidentInfo("Robin Ellen Deskins", "(888) 000-5555", "none@blackhole.realpage.com");

        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Location changed from 1-104 to 1-107.");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1748855", "1063791","1748857"})
    @Test(priority = 1, description = "[Active Tab] Search for created Service Request with Unit that has special characters")
    public void SR_1748855() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1748855");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameMcClainBarracks);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "58", "308A-1 - Max Stoley", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        String todayDate = serviceRequestsPage.getDateToday(prodDtFormat);
        serviceRequestsPage.verifyGeneralText("Due date and time", todayDate);
        leftMenu.clickOnSRIcon();
        leftMenu.Wait();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.sendKeys(serviceRequestsPage.search, "308A-1", "");
        serviceRequestsPage.validateDynamicTable("2", "308A-1");
        explicitWait(3);
        serviceRequestsPage.advanceFilterSearchCriteria("308A-1");
        explicitWait(5);
        serviceRequestsPage.validateDynamicTable("2", "308A-1");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1748856", "1748858"})
    @Test(priority = 1, description = "[Completed Tab] Search for created Service Request with Unit that has special characters")
    public void SR_1748856() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1748856");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("McClain Barracks");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "58", "308A-1 - Max Stoley", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();

        serviceRequestsPage.verifyRequest("Complete Request");

        serviceRequestsPage.sleep();
        serviceRequestsPage.clickCompleteAsideSubmit();
        explicitWait(2);
        serviceRequestsPage.clickCompleted();
        serviceRequestsPage.Wait();

        serviceRequestsPage.search.clear();
        serviceRequestsPage.sendKeys(serviceRequestsPage.search, "308A-1", "");
        explicitWait(3);
        //serviceRequestsPage.selectUnitNumber("Unit Number", "204A-10");
        serviceRequestsPage.validateDynamicTable("2", "308A-1");


        serviceRequestsPage.advanceFilterSearchCriteria("308A-1");
        serviceRequestsPage.validateDynamicTable("2", "308A-1");

        serviceRequestsPage.createServiceRequestWithOutAsset("N", "58", "308A-1 - Max Stoley", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        no = serviceRequestsPage.requestNumber();

        serviceRequestsPage.verifyRequest("Cancel Request");
        serviceRequestsPage.ClickCancelUnit();

        serviceRequestsPage.clickCompleted();
        serviceRequestsPage.Wait();
        serviceRequestsPage.sendKeys(serviceRequestsPage.search, "308A-1", "");
        serviceRequestsPage.keyBoardEvents("TAB");
        serviceRequestsPage.Wait();
        serviceRequestsPage.validateDynamicTable("2", "308A-1");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1836309"})
    @Test(priority = 1, description = "Create Service Request for different Types - populate Preferred date and Preferred time")
    public void SR_1836309() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1836309");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "Click on Service request button");
        serviceRequestsPage.click(serviceRequestsPage.serviceRequestSubmittedButton, "Click on Submit");
        serviceRequestsPage.ValidateAlerts("Building *");
        serviceRequestsPage.selectBuilding("1");
        serviceRequestsPage.selectUnit("104 - John Redmond");
        serviceRequestsPage.keyBoardEvents("TAB");
        serviceRequestsPage.Wait();
        serviceRequestsPage.ValidateData("Verify the Resident Name", "John Redmond", serviceRequestsPage.residentName.getText());
        serviceRequestsPage.ValidateData("Verify the Permission To enter ", "Enter by appointment only", serviceRequestsPage.permissionToEnter.getText());
        serviceRequestsPage.createSR("Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "N", "N", "Y");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        leftMenu.clickOnSRIcon();
        //  leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        String todayDate = serviceRequestsPage.getDateToday(dtFormat);
        String timeSet = "04:00 pm - 06:00 pm";
        String day = todayDate + " " + timeSet;
        System.out.println(day);

        serviceRequestsPage.validateDynamicTable("11", day);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyScheduledDateTimeIsDisplayed();

        //All Units-One Request
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.createServiceRequestWithDiffTypes("All", "1", "103", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "Y", "N", "N", "Y");
        serviceRequestsPage.clickToast();
        no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyScheduledDateTimeIsDisplayed();
        leftMenu.clickOnSRIcon();
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.validateDynamicTable("11", day);

        //All units - each unit
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.createServiceRequestWithDiffTypes("Unit", "1", "103", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "Y", "N", "N", "Y");
        serviceRequestsPage.clickToast();
        no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyScheduledDateTimeIsDisplayed();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.validateDynamicTable("11", day);

        //Multiple units - each unit
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.createServiceRequestMultipleUnit("Multiple units - each unit", "N", "1", "101", "102", "104", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "N", "Y");
        serviceRequestsPage.clickToast();
        no = serviceRequestsPage.requestNumber();

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.validateDynamicTable("11", day);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyScheduledDateTimeIsDisplayed();

        //Multiple units - one request
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.createServiceRequestMultipleUnit("Multiple units - one request", "N", "1", "101", "102", "104", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "N", "Y");
        serviceRequestsPage.clickToast();
        no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.Wait();
        serviceRequestsPage.verifyScheduledDateTimeIsDisplayed();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.validateDynamicTable("11", day);

        //Building:
        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "Click on Service request button");
        serviceRequestsPage.Wait();
        //  serviceRequestsPage.click(serviceRequestsPage.serviceRequestSubmittedButton,"Click on Submit");
        // serviceRequestsPage.ValidateAlerts("Building *");
        serviceRequestsPage.selectType("Building");
        serviceRequestsPage.selectBuilding("1");
        serviceRequestsPage.createSR("Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "N", "N", "Y");
        serviceRequestsPage.clickToast();
        no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyScheduledDateTimeIsDisplayed();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.validateDynamicTable("11", day);

        //Common Area:
        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "Click on Service request button");
        serviceRequestsPage.click(serviceRequestsPage.serviceRequestSubmittedButton, "Click on Submit");
        serviceRequestsPage.ValidateAlerts("Building *");
        serviceRequestsPage.selectType("Common area");
        serviceRequestsPage.selectDropDown(serviceRequestsPage.areaDropDown, serviceRequestsPage.areaDropDownOptions, "Building 1");
        serviceRequestsPage.selectLocationProblem("Bedroom");
        serviceRequestsPage.createSR("Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "N", "N", "Y");
        serviceRequestsPage.clickToast();
        no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyScheduledDateTimeIsDisplayed();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.validateDynamicTable("11", day);

    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1836311"})
    @Test(priority = 1, description = "Create Service Request for different Types - populate Preferred date only")
    public void SR_1836311() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1836311");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "Click on Service request button");
        serviceRequestsPage.click(serviceRequestsPage.serviceRequestSubmittedButton, "Click on Submit");
        serviceRequestsPage.ValidateAlerts("Building *");
        serviceRequestsPage.selectBuilding("1");
        serviceRequestsPage.selectUnit("104 - John Redmond");
        serviceRequestsPage.keyBoardEvents("TAB");
        serviceRequestsPage.Wait();
        serviceRequestsPage.ValidateData("Verify the Resident Name", "John Redmond", serviceRequestsPage.residentName.getText());
        serviceRequestsPage.ValidateData("Verify the Permission To enter ", "Enter by appointment only", serviceRequestsPage.permissionToEnter.getText());
        serviceRequestsPage.createSR("Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "Y", "N", "N");
        serviceRequestsPage.clickToast();
        serviceRequestsPage.refresh();
        String no = serviceRequestsPage.requestNumber();
        leftMenu.clickOnSRIcon();
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        String todayDate = serviceRequestsPage.getDateToday(dtFormat);
        String timeSet = "04:00 pm - 06:00 pm";
        String day = todayDate;
        System.out.println(day);

        serviceRequestsPage.validateDynamicTable("11", day);

        explicitWait(10);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyScheduledDateIsDisplayed();

        //All Units-One Request
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.createServiceRequestWithDiffTypes("All", "1", "103", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "Y", "Y", "N", "N");
        serviceRequestsPage.clickToast();
        no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.refresh();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.keyBoardEvents("ENTER");
        serviceRequestsPage.validateDynamicTable("11", day);
        explicitWait(8);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyScheduledDateIsDisplayed();

        //All units - each unit
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.createServiceRequestWithDiffTypes("Unit", "1", "103", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "Y", "Y", "N", "N");
        serviceRequestsPage.clickToast();
        no = serviceRequestsPage.requestNumber();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.validateDynamicTable("11", day);
        explicitWait(6);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyScheduledDateIsDisplayed();
        //Multiple units - each unit

        leftMenu.clickOnSRIcon();
        serviceRequestsPage.createServiceRequestMultipleUnit("Multiple units - each unit", "N", "1", "101", "102", "104", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "Y", "N", "N");
        serviceRequestsPage.clickToast();
        no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyScheduledDateIsDisplayed();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.validateDynamicTable("11", day);

        //Multiple units - one request
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.createServiceRequestMultipleUnit("Multiple units - one request", "N", "1", "101", "102", "104", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "Y", "N", "N");
        serviceRequestsPage.clickToast();
        no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyScheduledDateIsDisplayed();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.validateDynamicTable("11", day);

        //Building:
        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "Click on Service request button");
        serviceRequestsPage.click(serviceRequestsPage.serviceRequestSubmittedButton, "Click on Submit");
        serviceRequestsPage.ValidateAlerts("Building *");
        serviceRequestsPage.selectType("Building");
        serviceRequestsPage.selectBuilding("1");
        serviceRequestsPage.createSR("Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "Y", "N", "N");
        serviceRequestsPage.clickToast();
        no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyScheduledDateIsDisplayed();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.validateDynamicTable("11", day);

        //Common Area:
        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "Click on Service request button");
        serviceRequestsPage.click(serviceRequestsPage.serviceRequestSubmittedButton, "Click on Submit");
        serviceRequestsPage.ValidateAlerts("Building *");
        serviceRequestsPage.selectType("Common area");
        serviceRequestsPage.selectDropDown(serviceRequestsPage.areaDropDown, serviceRequestsPage.areaDropDownOptions, "Building 1");
        serviceRequestsPage.selectLocationProblem("Bedroom");
        serviceRequestsPage.createSR("Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "Y", "N", "N");
        serviceRequestsPage.clickToast();
        no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyScheduledDateIsDisplayed();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.validateDynamicTable("11", day);


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1836313"})
    @Test(priority = 1, description = "Create Service Request for different Types - populate Preferred Time only")
    public void SR_1836313() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1836313");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "Click on Service request button");
        serviceRequestsPage.click(serviceRequestsPage.serviceRequestSubmittedButton, "Click on Submit");
        serviceRequestsPage.ValidateAlerts("Building *");
        serviceRequestsPage.selectBuilding("1");
        serviceRequestsPage.selectUnit("104 - John Redmond");
        serviceRequestsPage.keyBoardEvents("TAB");
        serviceRequestsPage.Wait();
        serviceRequestsPage.ValidateData("Verify the Resident Name", "John Redmond", serviceRequestsPage.residentName.getText());
        serviceRequestsPage.ValidateData("Verify the Permission To enter ", "Enter by appointment only", serviceRequestsPage.permissionToEnter.getText());
        serviceRequestsPage.createSR("Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "N", "Y", "N");
        serviceRequestsPage.clickToast();
        serviceRequestsPage.refresh();
        String no = serviceRequestsPage.requestNumber();
        leftMenu.clickOnSRIcon();
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        String todayDate = serviceRequestsPage.getDateToday(dtFormat);
        String timeSet = "04:00 pm - 06:00 pm";
        String day = todayDate;
        System.out.println(timeSet);

        serviceRequestsPage.validateDynamicTable("11", timeSet);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyScheduledTimeIsDisplayed();

        //All Units-One Request
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.createServiceRequestWithDiffTypes("All", "1", "103", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "Y", "N", "Y", "N");
        serviceRequestsPage.clickToast();
        no = serviceRequestsPage.requestNumber();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.validateDynamicTable("11", timeSet);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyScheduledTimeIsDisplayed();

        //All units - each unit
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.createServiceRequestWithDiffTypes("Unit", "1", "103", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "Y", "N", "Y", "N");
        serviceRequestsPage.clickToast();
        no = serviceRequestsPage.requestNumber();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.validateDynamicTable("11", timeSet);
        explicitWait(10);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyScheduledTimeIsDisplayed();
        //Multiple units - each unit


        leftMenu.clickOnSRIcon();
        serviceRequestsPage.createServiceRequestMultipleUnit("Multiple units - each unit", "N", "1", "101", "102", "104", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "Y", "N");
        serviceRequestsPage.clickToast();
        no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyScheduledTimeIsDisplayed();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.validateDynamicTable("11", timeSet);

        //Multiple units - one request
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.createServiceRequestMultipleUnit("Multiple units - one request", "N", "1", "101", "102", "104", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "Y", "N");
        serviceRequestsPage.clickToast();
        no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyScheduledTimeIsDisplayed();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.validateDynamicTable("11", timeSet);

        //Building:
        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "Click on Service request button");
        serviceRequestsPage.click(serviceRequestsPage.serviceRequestSubmittedButton, "Click on Submit");
        serviceRequestsPage.ValidateAlerts("Building *");
        serviceRequestsPage.selectType("Building");
        serviceRequestsPage.selectBuilding("1");
        serviceRequestsPage.createSR("Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "N", "Y", "N");
        serviceRequestsPage.clickToast();
        no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyScheduledTimeIsDisplayed();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.validateDynamicTable("11", timeSet);

        //Common Area:
        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "Click on Service request button");
        serviceRequestsPage.click(serviceRequestsPage.serviceRequestSubmittedButton, "Click on Submit");
        serviceRequestsPage.ValidateAlerts("Building *");
        serviceRequestsPage.selectType("Common area");
        serviceRequestsPage.selectDropDown(serviceRequestsPage.areaDropDown, serviceRequestsPage.areaDropDownOptions, "Building 1");
        serviceRequestsPage.selectLocationProblem("Bedroom");
        serviceRequestsPage.createSR("Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "N", "Y", "N");
        serviceRequestsPage.clickToast();
        no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyScheduledTimeIsDisplayed();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.validateDynamicTable("11", timeSet);


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1606388"})
    @Test(priority = 1, description = "Create a service request with attached file")
    public void SR_1606388() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1606388");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);


        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequest("2", "206 - Sarah Davis", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "4 - Medium", "X", "");

        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.Wait();
        serviceRequestsPage.editAndVerifyPermissionToEnter("Enter by appointment only", "Enter any time");
        serviceRequestsPage.verifyRequest("Add Related Request");
        serviceRequestsPage.AddRelatedRequest("Flooring", "Sub floor", "Floor-other problem", "5 - Low", "na");

        serviceRequestsPage.verifyToastMessage("Related request added!");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no.substring(0, no.length() - 1) + "2");


        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyTextGeneral("Priority", "5 - Low");
        serviceRequestsPage.verifyGeneralText("Type", "Single unit");
        serviceRequestsPage.verifyTextGeneral("Status", "In progress");
        serviceRequestsPage.verifyGeneralText("Service category", "Flooring");
        serviceRequestsPage.verifyGeneralText("Item", "Sub floor");
        serviceRequestsPage.verifyGeneralText("Issue", "Floor-other problem");


        serviceRequestsPage.editAndVerifyPermissionToEnter("Enter any time", "Enter by appointment only");

        serviceRequestsPage.verifyRequest("Add Related Request");
        serviceRequestsPage.AddRelatedRequest("Flooring", "Sub floor", "Floor-other problem", "5 - Low", "na");

        serviceRequestsPage.verifyToastMessage("Related request added!");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no.substring(0, no.length() - 1) + "3");


        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyTextGeneral("Priority", "5 - Low");
        serviceRequestsPage.verifyGeneralText("Type", "Single unit");
        serviceRequestsPage.verifyTextGeneral("Status", "In progress");
        serviceRequestsPage.verifyGeneralText("Service category", "Flooring");
        serviceRequestsPage.verifyGeneralText("Item", "Sub floor");
        serviceRequestsPage.verifyGeneralText("Issue", "Floor-other problem");

        serviceRequestsPage.editAndVerifyPermissionToEnter("Enter by appointment only", "Enter by appointment only");
        serviceRequestsPage.verifyRequest("Add Related Request");
        serviceRequestsPage.AddRelatedRequest("Flooring", "Sub floor", "Floor-other problem", "5 - Low", "na");

        serviceRequestsPage.verifyToastMessage("Related request added!");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(6);
        serviceRequestsPage.selectUnitNumber("Request Number", no.substring(0, no.length() - 1) + "4");


        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyTextGeneral("Priority", "5 - Low");
        serviceRequestsPage.verifyGeneralText("Type", "Single unit");
        serviceRequestsPage.verifyTextGeneral("Status", "In progress");
        serviceRequestsPage.verifyGeneralText("Service category", "Flooring");
        serviceRequestsPage.verifyGeneralText("Item", "Sub floor");
        serviceRequestsPage.verifyGeneralText("Issue", "Floor-other problem");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1341314"})
    @Test(priority = 1, description = "SR – Active tab – Overdue Requests")
    public void SR_1341314() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1341314");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.validateCompleteStatus("Overdue Requests");
        serviceRequestsPage.Wait();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(prodDtFormat);
        String todayDate = serviceRequestsPage.getDateToday(prodDtFormat);
        String todayDate1 = serviceRequestsPage.getFutureDate(prodDtFormat, 2);
        Date date1 = simpleDateFormat.parse(todayDate);
        Date date2 = simpleDateFormat.parse(todayDate1);
        boolean flag = date1.before(date2);
        System.out.println(flag);

        serviceRequestsPage.verifyDates("4");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.ValidateContainsData("Verify the Value", serviceRequestsPage.requestDropDown.getText(), "Select an option");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"974912", "974302", "974395", "974258", "974256", "973955"})
    @Test(priority = 1, description = "Edit request on Service Request Details Page - Populate/Change Schedule start date and time")
    public void SR_974912() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("974912");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", name2, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "Y");

        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.Wait();
        String todayDate = serviceRequestsPage.getDateToday(prodDtFormat);
        String timeSet = "04:00 pm - 06:00 pm";
        String day = todayDate;
        System.out.println(timeSet);
        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.EnterScheduleStartDate();
        serviceRequestsPage.EnterScheduleStartTime("04:00 pm - 06:00 pm");
        serviceRequestsPage.ClickEditSRSubmit();
        serviceRequestsPage.verifyScheduledDateTimeIsDisplayed();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.validateDynamicTable("11", todayDate + " " + timeSet);
        serviceRequestsPage.clickUnit();
        // serviceRequestsPage.verifyTextGeneral("Preferred/scheduled start date and time",todayDate+" "+timeSet);
        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.ClearScheduleDate();
        serviceRequestsPage.EnterScheduleStartTime("08:00 am - 10:00 am");
        serviceRequestsPage.ClickEditSRSubmit();
        serviceRequestsPage.Wait();
        timeSet = "08:00 am - 10:00 am";
        serviceRequestsPage.verifyScheduledTimeValue("08:00 am - 10:00 am");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.validateDynamicTable("11", timeSet);
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {""})
    @Test(priority = 1, description = "Edit request on Service Request Details Page - Populate/Change Schedule start date and time")
    public void SRIntegrationMobile() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Adams Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
        ((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(serverDetails1);
        List<Map<String, Object>> list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("SRNumber"));
        String number = list_DB.get(0).get("srNumber").toString();
        serviceRequestsPage.selectUnitNumber("Request Number", number + "-1");
        explicitWait(3);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyTextGeneral("Location", "1-101");
        serviceRequestsPage.verifyTextGeneral("Priority", "3 - High");
        serviceRequestsPage.verifyGeneralText("Property", "Adams Stations");
        serviceRequestsPage.verifyGeneralText("Type", "Single unit");
        serviceRequestsPage.verifyTextGeneral("Status", "In progress");
        serviceRequestsPage.verifyGeneralText("Service category", "Appliance");
        serviceRequestsPage.verifyGeneralText("Item", "Clothes washer");
        serviceRequestsPage.verifyGeneralText("Issue", "Washer area is dirty");
        serviceRequestsPage.verifyTextGeneral("Service Comments (visible to resident)", "MobileAuto");
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.validateTimeWorkedDetails("David Johnson", "0.01", "0 hour 1 min", "0:01 hours", "No", "Cleaned clothes washer area", "0.00","0.01");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1341317"})
    @Test(priority = 1, description = "SR – Completed tab – Completed Past 7 Days")
    public void SR_1341317() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1341317");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.validateCompleteStatus("Completed Past 7 Days");
        serviceRequestsPage.Wait();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(prodDtFormat);
        String todayDate = serviceRequestsPage.getDateToday(prodDtFormat);
        String todayDate1 = serviceRequestsPage.getFutureDate(prodDtFormat, 2);
        Date date1 = simpleDateFormat.parse(todayDate);
        Date date2 = simpleDateFormat.parse(todayDate1);
        boolean flag = date1.before(date2);
        System.out.println(flag);

        serviceRequestsPage.verifyDates("3");
        serviceRequestsPage.ValidateContainsData("Verify the Value", serviceRequestsPage.requestDropDown.getText(), "Completed Past 7 Days");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.ValidateContainsData("Verify the Value", serviceRequestsPage.requestDropDown.getText(), "Completed This Month");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1583996"})
    @Test(priority = 1, description = "[Completed Tab] Search for service requests using Basic Find")
    public void SR_1583996() throws InterruptedException {
        AtuReports.setTestCaseId("1583996");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        //11.
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        //12.
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        serviceRequestsPage.selectUnitNumber("Unit Number", "10");
        serviceRequestsPage.validateDynamicTable("2", "10");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        serviceRequestsPage.searchText("101");
        serviceRequestsPage.validateDynamicTable("2", "101");

        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.searchText("10");

        serviceRequestsPage.sleep();
        serviceRequestsPage.validateDynamicTable("2", "10");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.searchText("101");
        serviceRequestsPage.sleep();
        serviceRequestsPage.validateDynamicTable("2", "101");

    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063866"})
    @Test(priority = 1, description = "[Active Tab] Search for service requests using Basic Find")
    public void SR_1063866() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063866");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        //11.
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        //12.
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.ValidateContainsData("Verify the Value", serviceRequestsPage.requestDropDown.getText(), "Completed This Month");

        serviceRequestsPage.click(serviceRequestsPage.activeTab, "");
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", name1, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "Y");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.Wait();
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.Wait();
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.ValidateContainsData("Verify the Value", serviceRequestsPage.requestDropDown.getText(), "Completed This Month");


        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Unit Number", "10");
        serviceRequestsPage.validateDynamicTable("2", "10");

        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.ValidateContainsData("Verify the Value", serviceRequestsPage.requestDropDown.getText(), "Completed This Month");


        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Technician", techSmith);
        serviceRequestsPage.validateDynamicTable("10", techSmith);

        serviceRequestsPage.selectUnitNumber("Priority", "5 - Low");
        serviceRequestsPage.validateDynamicTable("12", "5 - Low");

        serviceRequestsPage.selectUnitNumber("Resident Name", "John Redmond");
        serviceRequestsPage.validateDynamicTable("6", "John Redmond");


        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Submitter", "rpf");
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyTextGeneral("Created by", "rpf automation");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Work Group", "Technician");
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyGeneralText("Assigned to work group", "Any technician");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1341315","1063868"})
    @Test(priority = 1, description = "SR – Active tab – My Requests")
    public void SR_1341315() throws Exception {
        AtuReports.setTestCaseId("1341315");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        String path = System.getProperty("user.dir") + File.separator + "\\temp";
        File file = new File(path);

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.validateCompleteStatus("My Requests");
        explicitWait(3);
        String serviceTitleCount = serviceRequestsPage.serviceRequestCount.getText().trim();
        String actualCount = serviceTitleCount.replaceAll("\\D+", "");
        int serviceCount = Integer.parseInt(actualCount);
        System.out.println("service request application count " + actualCount);
        serviceRequestsPage.Wait();
        serviceRequestsPage.validateDynamicTable("10", "David Johnson");

        if(serviceCount>0) {
            serviceRequestsPage.selectMaxRowsPerPage("//app-root//app-service-requests//raul-paging-bar//select");
        }
        serviceRequestsPage.ValidateContainsData("Verify the Value", serviceRequestsPage.requestDropDown.getText(), "My Requests");
        explicitWait(3);
        deleteZipFile(file, "Active");
        serviceRequestsPage.click(serviceRequestsPage.excelBtn, "Clicked the excel button");
        explicitWait(5);
        int count = verificationOfData("Active Service Request.xlsx");
        System.out.println("excel" + count);
        serviceRequestsPage.ValidateData("Verify the Count matched excel to the application", actualCount, String.valueOf(count));
        serviceRequestsPage.verifyServiceRequestActiveExcelHeadersSiteLevel(System.getProperty("user.dir") + File.separator + "\\temp" + File.separator + "Active Service Request.xlsx");
        deleteZipFile(file, "Active");

        serviceRequestsPage.validateCompleteStatus("Overdue Requests");
        serviceRequestsPage.Wait();
        serviceRequestsPage.validateDynamicTable("10", "David Johnson");
        serviceRequestsPage.ValidateContainsData("Verify the Value", serviceRequestsPage.requestDropDown.getText(), "2 options selected");
        explicitWait(3);
        serviceRequestsPage.click(serviceRequestsPage.completedStatusDropDown, "Click on the dropDown");
        explicitWait(3);
        serviceRequestsPage.validateCompleteStatus("My Requests");
        explicitWait(3);
        serviceRequestsPage.ValidateContainsData("Verify the Value", serviceRequestsPage.requestDropDown.getText(), "Overdue Requests");

        explicitWait(3);
        serviceTitleCount = serviceRequestsPage.serviceRequestCount.getText().trim();
        actualCount = serviceTitleCount.replaceAll("\\D+", "");
        System.out.println("service request application count " + actualCount);
        deleteZipFile(file, "Active");
        serviceRequestsPage.click(serviceRequestsPage.excelBtn, "Clicked the excel button");
        explicitWait(5);
        count = verificationOfData("Active Service Request.xlsx");
        System.out.println("excel" + count);
        serviceRequestsPage.ValidateData("Verify the Count matched excel to the application", actualCount, String.valueOf(count));
        serviceRequestsPage.verifyServiceRequestActiveExcelHeadersSiteLevel(System.getProperty("user.dir") + File.separator + "\\temp" + File.separator + "Active Service Request.xlsx");
        deleteZipFile(file, "Active");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063870"})
    @Test(priority = 1, description = "[Active Tab] Search for Service Requests using Advanced find")
    public void SR_1063870() throws InterruptedException {
        AtuReports.setTestCaseId("1063870");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.clickAdvanceFilter("Status", "In progress");
        serviceRequestsPage.validateDynamicTable("13", "In progress");

        serviceRequestsPage.clickAdvanceFilter("Status", "On hold");
        serviceRequestsPage.validateDynamicTable("13", "On hold");


        serviceRequestsPage.clickAdvanceFilter("Common Area", "Building 1");
        serviceRequestsPage.validateDynamicTable("2", "Building 1");

        serviceRequestsPage.clickAdvanceFilter("Location of Problem", "Bedroom");
        serviceRequestsPage.validateDynamicTable("7", "Bedroom");

       /* serviceRequestsPage.clickAdvanceFilter("Work Group","Any technician");
        serviceRequestsPage.scrollToTopOfPage();
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyGeneralText("Assigned to work group","Any technician");*/

       /* leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.clickAdvanceFilter("Assigned To",techSmith);
        serviceRequestsPage.Wait();
        serviceRequestsPage.validateDynamicTable("10",techSmith);*/

        serviceRequestsPage.clickAdvanceFilter("Service category", "Flooring");
        serviceRequestsPage.validateDynamicTable("8", "Flooring");

        serviceRequestsPage.clickAdvanceFilter("Service category", "Flooring");
        serviceRequestsPage.validateDynamicTable("8", "Flooring");

        serviceRequestsPage.clickAdvanceFilter("Service category", "Flooring");
        serviceRequestsPage.validateDynamicTable("8", "Flooring");

        serviceRequestsPage.clickAdvanceFilterCategory("Service category", "Flooring");
        serviceRequestsPage.Wait();
        serviceRequestsPage.clickAdvanceFilterCategory("Item", "Sub floor");
        serviceRequestsPage.clickAdvanceFilterCategory("Service issue", "Floor-other problem");
        serviceRequestsPage.click(serviceRequestsPage.advancedFilterSubmittedButton, "click on Apply button");
        serviceRequestsPage.validateDynamicTable("9", "Floor-other problem");
        serviceRequestsPage.clickUnit();

        serviceRequestsPage.verifyGeneralText("Item", "Sub floor");


        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.clickAdvanceFilter("Priority", "3 - High");
        serviceRequestsPage.validateDynamicTable("12", "3 - High");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {""})
    @Test(priority = 1, description = "Create a service request for a Single unit that is occupied")
    public void SRIntegration() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("");


        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Adams Station");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAssetIntegration("N", "1", "101", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "Y");

        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
      /*  serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.Wait();*/
        /*  serviceRequestsPage.clickUnit();*/
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWork("Service action *", "Re-leveled foundation");
        serviceRequestsPage.addTimeWorkSelectTechnician(technicianName);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("No");
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1932084"})
    @Test(priority = 1, description = "[Centralized SR] Add Related Service Request")
    public void SR_1932084() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1932084");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(" Armstrong Ridge (MN) ");
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequestMultiProperty(propertyName, "1", "104 - John Redmond", "Exterior", "Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", " ", " ");
        serviceRequestsPage.clickToast();
        String sr = serviceRequestsPage.requestNumber();

        serviceRequestsPage.verifyRequest("Add Related Request");
        serviceRequestsPage.AddRelatedRequestMultipleProp("Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", "assignWgp");
        serviceRequestsPage.click(serviceRequestsPage.addServiceRequestSubmittedAddButton, "");
        serviceRequestsPage.verifyToastMessage("Related request added!");

        serviceRequestsPage.AddRelatedRequestMultipleProp("Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", "assignWgp");
        serviceRequestsPage.scrollToBottomOfPage();
        serviceRequestsPage.click(serviceRequestsPage.addServiceRequestSubmittedButton, "");
        serviceRequestsPage.verifyToastMessage("Related request added!");


        leftMenu.clickOnSRIcon();
        explicitWait(2);

        serviceRequestsPage.selectUnitNumber("Request Number", sr.substring(0, sr.length() - 1) + "3");
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyTextGeneral("Location", "1-104");
        serviceRequestsPage.verifyTextGeneral("Priority", "1 - Emergency");
        serviceRequestsPage.verifyGeneralText("Type", "Single unit");
        serviceRequestsPage.verifyTextGeneral("Status", "In progress");
        serviceRequestsPage.verifyGeneralText("Service category", "Building exterior");
        serviceRequestsPage.verifyGeneralText("Item", "Deck");
        serviceRequestsPage.verifyGeneralText("Issue", "Deck floor/steps repair");
        serviceRequestsPage.verifyGeneralText("Assigned to work group", "Any technician");
        serviceRequestsPage.verifyGeneralText("Technician", techSmith);
        serviceRequestsPage.verifyGeneralText("Location of problem", "");
        serviceRequestsPage.verifyTextGeneral("Service Comments (visible to resident)", "");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2081633"})
    @Test(priority = 1, description = "Add related request on a Single type of request in Multi-property view")
    public void SR_2081633() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2081633");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(" Armstrong Ridge (MN) ");
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequestMultiProperty(propertyName, "1", "104 - John Redmond", "Exterior", "Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", " ", " ");
        serviceRequestsPage.clickToast();
        String sr = serviceRequestsPage.requestNumber();

        serviceRequestsPage.verifyRequest("Add Related Request");

        serviceRequestsPage.AddRelatedRequestMultipleProp("Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", "assignWgp");
        serviceRequestsPage.click(serviceRequestsPage.addServiceRequestSubmittedButton, "");
        serviceRequestsPage.verifyToastMessage("Related request added!");
/*
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.selectUnitNumber("Request Number", sr);
        serviceRequestsPage.clickUnit();*/
        serviceRequestsPage.clickActivityTab();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063222"})
    @Test(priority = 1, description = "Delete inventory used for a Service Request")
    public void SR_1063222() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063222");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        explicitWait(3);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        String nSN = "00";
        String serialNumber = "00";
        inventoryPage.click(inventoryPage.newInventoryButton, "");
        nSN = inventoryPage.addInventory("Whirlpool", "White", "Square Yard", invLoc, "Flooring", "Sub floor", "5150.000 - Advertising", "Y", "N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);

        inventoryPage.editInventory("Quantity On-Hand");
        serialNumber = inventoryPage.quantityOnHand("Y");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "103", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();

        serviceRequestsPage.addInventory(nSN, serialNumber, "Y");


        leftMenu.clickAndSwitchToLeftMenu("Inventory");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        explicitWait(6);
        String name = inventoryPage.VerifyField(1, 6);
        System.out.println("initial value" + name);
        explicitWait(1);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();

        serviceRequestsPage.moveToElement(serviceRequestsPage.inventoryUsedTab);
        serviceRequestsPage.click(serviceRequestsPage.inventoryUsedTab, "click on Inventory Tab");
        explicitWait(2);
        makeReadyBoardPage.DeleteInventory();
        makeReadyBoardPage.sleep();

        leftMenu.clickAndSwitchToLeftMenu("Inventory");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);
        explicitWait(6);
        String name1 = inventoryPage.VerifyField(1, 6);
        System.out.println("name" + name1);
        explicitWait(3);

        if (Integer.parseInt(name1) > Integer.parseInt(name)) {
            inventoryPage.ValidateData("Verify that inventory >> on hand amount is increased", "true", "true");
        } else {
            inventoryPage.ValidateData("Verify that inventory >> on hand amount is not increased", "true", "false");

        }

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1499977"})
    @Test(priority = 1, description = "[Non-Integrated] [Inventory used Tab] Add a non-serialized inventory used - Quantity entered > Amount in location and Total on hand amount")
    public void SR_1499977() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1499977");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        explicitWait(3);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        String nSN = "00";
        String serialNumber = "00";
        inventoryPage.click(inventoryPage.newInventoryButton, "");
        nSN = inventoryPage.addInventory("Whirlpool", "White", "Square Yard", invLoc, "Flooring", "Sub floor", "5150.000 - Advertising", "N", "N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);

        inventoryPage.editInventory("Quantity On-Hand");
        serialNumber = inventoryPage.quantityOnHand("N");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", unit, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();

        serviceRequestsPage.editInventory(nSN, serialNumber, "N");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063227"})
    @Test(priority = 1, description = "Inventory Used - Complete SR with Inventory used already created for the SR")
    public void SR_1063227() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063227");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        explicitWait(3);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        InventoryPage inventoryPage = getPageFactory().getPageObject(InventoryPage.class);
        leftMenu.clickAndSwitchToLeftMenu("Inventory");

        String nSN = "00";
        String serialNumber = "00";
        inventoryPage.click(inventoryPage.newInventoryButton, "");
        nSN = inventoryPage.addInventory("Whirlpool", "White", "Square Yard", "WH1 - Subloc1", "Flooring", "Sub floor", "5150.000 - Advertising", "Y", "N");
        inventoryPage.selectBasicSearchType("Name");
        inventoryPage.searchText(nSN);

        inventoryPage.editInventory("Quantity On-Hand");
        serialNumber = inventoryPage.quantityOnHand("Y");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", unit, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();

        serviceRequestsPage.addInventory(nSN, serialNumber, "Y");

        leftMenu.clickOnSRIcon();
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.VerifyRules();
        /*  *
         * Time Work is made as non-mandatory to complete the SR Request - commenting the below code of lines
         */
        serviceRequestsPage.verifyToastMessage("Time worked entry is required.");
        System.out.println("nO+" + serialNumber);
        serviceRequestsPage.ValidateContainsData("Verify that inventory used is displaying", serviceRequestsPage.invUsedTxt.getText(), ": 1");
        serviceRequestsPage.click(serviceRequestsPage.addLnk, "click on Add");
        //  serviceRequestsPage.CompleteAsideSubmit("Flooring", "Sub floor", nSN, serialNumber, "WH1");

        serviceRequestsPage.addTimeWork(group, "Any technician");
        serviceRequestsPage.addTimeWork("Service action *", "Resealed cracked flooring");
        serviceRequestsPage.addTimeWorkSelectTechnician(technicianName);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.CompleteDataAddTimeWork();
        serviceRequestsPage.verifyToastMessage("Time worked has been successfully added!");
        serviceRequestsPage.ClickAsideSubmitPop();
        //serviceRequestsPage.verifyToastMessage("Request completed!");
        explicitWait(4);
        serviceRequestsPage.clickCompleted();
        //serviceRequestsPage.tabComplete.click();
        explicitWait(4);
        explicitWait(2);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        explicitWait(2);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.verifyCompleteRecord("Completed", "Complete", "Updated by User");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1531593"})
    @Test(priority = 1, description = "Export Service Request Active tab to Excel file")
    public void Excel_1531593() throws Exception {

        AtuReports.setTestCaseId("test");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        String path = System.getProperty("user.dir") + File.separator + "\\temp";
        File file = new File(path);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(10);
        List<List<String>> tets = serviceRequestsPage.getAllTableData("//*[@class='table-responsive hydrated']");

        System.out.println("do" + tets.get(1));

        String x = serviceRequestsPage.serviceRequestCount.getText();
        String substringToRemove = "Service Requests";
        String newString = x.replace(substringToRemove, "").trim();
        System.out.println("count" + newString);

        serviceRequestsPage.click(serviceRequestsPage.excelBtn, "");
        explicitWait(5);
        int count = verificationOfData("Active Service Request.xlsx");
        System.out.println("excel" + count);
        serviceRequestsPage.ValidateData("Verify the Count matched excel to the application", newString, String.valueOf(count));
        serviceRequestsPage.VerifyExcelFirstRow(tets, System.getProperty("user.dir") + File.separator + "\\temp" + File.separator + "Active Service Request.xlsx");
        deleteZipFile(file, "Active");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1531594", "1683689", "1683690", "1683691","1063869"})
    @Test(priority = 1, description = "Export Service Request Complete tab to Excel file")
    public void Excel_1531594() throws InterruptedException, ParseException, IOException {
        AtuReports.setTestCaseId("1531594");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        String path = System.getProperty("user.dir") + File.separator + "\\temp";
        File file = new File(path);
        //  deleteUnZippedfolder(path);
        // deleteZipFile(file,"Completed");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(2);
        serviceRequestsPage.clickCompleted();
        explicitWait(3);
        String expectedDefaultTxt = "Completed This Month";
        serviceRequestsPage.clickCompleted();
        String actualDefaultTxt = serviceRequestsPage.completedStatusDropDownDefaultTxt.getText();
        boolean bothSame = expectedDefaultTxt.equals(actualDefaultTxt);
        serviceRequestsPage.ValidateContainsData("Default Completed Tab status drop down is " + expectedDefaultTxt + "", "true", String.valueOf(bothSame));

        String x = serviceRequestsPage.serviceRequestCount.getText();
        String substringToRemove = "Service Requests";
        String newString = x.replace(substringToRemove, "").trim();
        System.out.println("count" + newString);

        serviceRequestsPage.click(serviceRequestsPage.excelBtn, "");
        explicitWait(5);
        int count = verificationOfData("Completed Service Request.xlsx");
        System.out.println("excel" + count);
        serviceRequestsPage.ValidateData("Verify the Count matched excel to the application", newString, String.valueOf(count));
        explicitWait(3);
        serviceRequestsPage.validateCompletedDateColumnValue(3,"Completed Date","Completed This Month");

        explicitWait(4);
        //deleteUnZippedfolder(path);
        deleteZipFile(file, "Completed");
        serviceRequestsPage.validateCompleteStatus("Completed Past 7 Days");
        explicitWait(3);
        x = serviceRequestsPage.serviceRequestCount.getText();
        substringToRemove = "Service Requests";
        newString = x.replace(substringToRemove, "").trim();
        System.out.println("completed Past 7 days count" + newString);

        serviceRequestsPage.click(serviceRequestsPage.excelBtn, "");
        explicitWait(5);
        count = verificationOfData("Completed Service Request.xlsx");
        System.out.println("excel" + count);
        serviceRequestsPage.ValidateData("Verify the Count matched excel to the application for Completed Past 7 days", newString, String.valueOf(count));
        serviceRequestsPage.validateCompletedDateColumnValue(3,"Completed Date","Completed Past 7 Days");
        deleteZipFile(file, "Completed");

        explicitWait(4);
        //deleteUnZippedfolder(path);
        deleteZipFile(file, "Completed");
        serviceRequestsPage.validateCompleteStatus("Canceled");
        explicitWait(3);
        x = serviceRequestsPage.serviceRequestCount.getText();
        substringToRemove = "Service Requests";
        newString = x.replace(substringToRemove, "").trim();
        System.out.println("Canceled" + newString);

        serviceRequestsPage.click(serviceRequestsPage.excelBtn, "");
        explicitWait(5);
        count = verificationOfData("Completed Service Request.xlsx");
        System.out.println("excel" + count);
        serviceRequestsPage.ValidateData("Verify the Count matched excel to the application for Canceled", newString, String.valueOf(count));
        serviceRequestsPage.validateStatusColumnValue(13);
        deleteZipFile(file, "Completed");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1890804", "1890814"})
    @Test(priority = 1, description = "[Centralized SR] Create Service Request assigned to Single Unit with Building Enabled.")
    public void SR_1890804() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1932084");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequestMultiPropertyAll(propertyName, "N", "1", "104 - John Redmond", "Exterior", "Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", "Once", " ", "");
        serviceRequestsPage.clickToast();
        String sr = serviceRequestsPage.requestNumber();
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.selectUnitNumber("Request Number", sr);
        explicitWait(2);

        ZoneId zone1 = ZoneId.of("UTC-6");
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);
        java.time.LocalDate now2 = LocalDate.now().plusDays(2);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));

        serviceRequestsPage.verifySRData("1", "Number", sr);
        serviceRequestsPage.verifySRData("2", "Property", propertyName);
        serviceRequestsPage.verifySRData("3", "Location", "1-104");
        serviceRequestsPage.verifySRData("4", "Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        serviceRequestsPage.verifySRData("5", "Due date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        serviceRequestsPage.verifySRData("7", "Requestor", "John Redmond");
        serviceRequestsPage.verifySRData("8", "Location of problem", "Exterior");
        serviceRequestsPage.verifySRData("9", "Service Category", "Building exterior");
        serviceRequestsPage.verifySRData("10", "Issue", "Deck floor/steps repair");
        serviceRequestsPage.verifySRData("11", "Assigned to", "Unassigned");
        serviceRequestsPage.verifySRData("13", "Priority", "1 - Emergency");
        serviceRequestsPage.verifySRData("15", "Photos", "N");
        serviceRequestsPage.verifySRData("14", "Status", "In progress");
        serviceRequestsPage.verifySRData("16", "Printed", "N");
        serviceRequestsPage.verifySRData("17", "Source", "Email");
        serviceRequestsPage.verifySRData("18", "Creating System", "RP Facilities");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1892271"})
    @Test(priority = 1, description = "[Centralized SR] Create Service Request assigned to Single Unit with Building Disabled.")
    public void SR_1892271() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1892271");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(" Garden Court ");
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequestMultiPropertyAll("Garden Court", "Y", "1", "1", "Exterior", "Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", "", "", "");
        serviceRequestsPage.clickToast();
        String sr = serviceRequestsPage.requestNumber();
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.selectUnitNumber("Request Number", sr);
        explicitWait(2);

        ZoneId zone1 = ZoneId.of("UTC-5");
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);
        java.time.LocalDate now2 = LocalDate.now().plusDays(1);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));

        serviceRequestsPage.verifySRData("1", "Number", sr);
        serviceRequestsPage.verifySRData("2", "Property", " Garden Court ");
        serviceRequestsPage.verifySRData("3", "Location", "1");
        serviceRequestsPage.verifySRData("4", "Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        // serviceRequestsPage.verifySRData("5","Due date",now2.format(DateTimeFormatter.ofPattern(dtFormat)));
        //serviceRequestsPage.verifySRData("7","Requestor","Amy Walsh");
        serviceRequestsPage.verifySRData("8", "Location of problem", "Exterior");
        serviceRequestsPage.verifySRData("9", "Service Category", "Building exterior");
        serviceRequestsPage.verifySRData("10", "Issue", "Deck floor/steps repair");
        serviceRequestsPage.verifySRData("11", "Assigned to", "Unassigned");
        serviceRequestsPage.verifySRData("13", "Priority", "1 - Emergency");
        serviceRequestsPage.verifySRData("15", "Photos", "N");
        serviceRequestsPage.verifySRData("14", "Status", "In progress");
        serviceRequestsPage.verifySRData("16", "Printed", "N");
        serviceRequestsPage.verifySRData("17", "Source", "Email");
        serviceRequestsPage.verifySRData("18", "Creating System", "RP Facilities");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1890815"})
    @Test(priority = 1, description = "[Centralized SR] Create Service Request assigned to Multiple Units - one request")
    public void SR_1890815() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1890815");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequestMultiPropertyAll(propertyName, "Multiple units - one request", "1", "101 - John Hayworth", "Exterior", "Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", "", "", "");
        serviceRequestsPage.clickToast();
        String sr = serviceRequestsPage.requestNumber();
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.selectUnitNumber("Request Number", sr);
        explicitWait(2);

        ZoneId zone1 = ZoneId.of("UTC-6");
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);
        java.time.LocalDate now2 = LocalDate.now().plusDays(2);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));

        serviceRequestsPage.verifySRData("1", "Number", sr);
        serviceRequestsPage.verifySRData("2", "Property", propertyName);
        serviceRequestsPage.verifySRData("3", "Location", "Multiple");
        serviceRequestsPage.verifySRData("4", "Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        serviceRequestsPage.verifySRData("5", "Due date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        serviceRequestsPage.verifySRData("7", "Requestor", "");
        serviceRequestsPage.verifySRData("8", "Location of problem", "Exterior");
        serviceRequestsPage.verifySRData("9", "Service Category", "Building exterior");
        serviceRequestsPage.verifySRData("10", "Issue", "Deck floor/steps repair");
        serviceRequestsPage.verifySRData("11", "Assigned to", "Unassigned");
        serviceRequestsPage.verifySRData("13", "Priority", "1 - Emergency");
        serviceRequestsPage.verifySRData("15", "Photos", "N");
        serviceRequestsPage.verifySRData("14", "Status", "In progress");
        serviceRequestsPage.verifySRData("16", "Printed", "N");
        serviceRequestsPage.verifySRData("17", "Source", "Email");
        serviceRequestsPage.verifySRData("18", "Creating System", "RP Facilities");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1890817"})
    @Test(priority = 1, description = "[Centralized SR] Create Service Request assigned to Multiple Units - Each Unit")
    public void SR_1890817() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1890817");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequestMultiPropertyAll(propertyName, "Multiple units - each unit", "1", name2, "Exterior", "Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", "", "", "");
        serviceRequestsPage.clickToast();
        String sr = serviceRequestsPage.requestNumber();
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.selectUnitNumber("Request Number", sr);
        explicitWait(2);

        ZoneId zone1 = ZoneId.of("UTC-6");
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);
        java.time.LocalDate now2 = LocalDate.now().plusDays(2);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));

        String sr1 = sr.substring(0, sr.length() - 1) + "2";
        String sr2 = sr.substring(0, sr.length() - 1) + "3";

        serviceRequestsPage.verifySRData("1", "Number", sr);
        serviceRequestsPage.verifySRData("2", "Property", propertyName);
        serviceRequestsPage.verifySRData("3", "Location", "1-101");
        serviceRequestsPage.verifySRData("4", "Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        serviceRequestsPage.verifySRData("5", "Due date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        serviceRequestsPage.verifySRData("7", "Requestor", "");
        serviceRequestsPage.verifySRData("8", "Location of problem", "Exterior");
        serviceRequestsPage.verifySRData("9", "Service Category", "Building exterior");
        serviceRequestsPage.verifySRData("10", "Issue", "Deck floor/steps repair");
        serviceRequestsPage.verifySRData("11", "Assigned to", "Unassigned");
        serviceRequestsPage.verifySRData("13", "Priority", "1 - Emergency");
        serviceRequestsPage.verifySRData("15", "Photos", "N");
        serviceRequestsPage.verifySRData("14", "Status", "In progress");
        serviceRequestsPage.verifySRData("16", "Printed", "N");
        serviceRequestsPage.verifySRData("17", "Source", "Email");
        serviceRequestsPage.verifySRData("18", "Creating System", "RP Facilities");

        serviceRequestsPage.selectUnitNumber("Request Number", sr1);
        explicitWait(3);
        serviceRequestsPage.verifySRData("1", "Number", sr1);
        serviceRequestsPage.verifySRData("2", "Property", propertyName);
        serviceRequestsPage.verifySRData("3", "Location", "1-104");
        serviceRequestsPage.verifySRData("4", "Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        serviceRequestsPage.verifySRData("5", "Due date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        serviceRequestsPage.verifySRData("7", "Requestor", "");
        serviceRequestsPage.verifySRData("8", "Location of problem", "Exterior");
        serviceRequestsPage.verifySRData("9", "Service Category", "Building exterior");
        serviceRequestsPage.verifySRData("10", "Issue", "Deck floor/steps repair");
        serviceRequestsPage.verifySRData("11", "Assigned to", "Unassigned");
        serviceRequestsPage.verifySRData("13", "Priority", "1 - Emergency");
        serviceRequestsPage.verifySRData("15", "Photos", "N");
        serviceRequestsPage.verifySRData("14", "Status", "In progress");
        serviceRequestsPage.verifySRData("16", "Printed", "N");
        serviceRequestsPage.verifySRData("17", "Source", "Email");
        serviceRequestsPage.verifySRData("18", "Creating System", "RP Facilities");
        serviceRequestsPage.selectUnitNumber("Request Number", sr2);
        explicitWait(3);
        serviceRequestsPage.verifySRData("1", "Number", sr2);
        serviceRequestsPage.verifySRData("2", "Property", propertyName);
        serviceRequestsPage.verifySRData("3", "Location", "1-103");
        serviceRequestsPage.verifySRData("4", "Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        serviceRequestsPage.verifySRData("5", "Due date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        serviceRequestsPage.verifySRData("7", "Requestor", "");
        serviceRequestsPage.verifySRData("8", "Location of problem", "Exterior");
        serviceRequestsPage.verifySRData("9", "Service Category", "Building exterior");
        serviceRequestsPage.verifySRData("10", "Issue", "Deck floor/steps repair");
        serviceRequestsPage.verifySRData("11", "Assigned to", "Unassigned");
        serviceRequestsPage.verifySRData("13", "Priority", "1 - Emergency");
        serviceRequestsPage.verifySRData("15", "Photos", "N");
        serviceRequestsPage.verifySRData("14", "Status", "In progress");
        serviceRequestsPage.verifySRData("16", "Printed", "N");
        serviceRequestsPage.verifySRData("17", "Source", "Email");
        serviceRequestsPage.verifySRData("18", "Creating System", "RP Facilities");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1890813"})
    @Test(priority = 1, description = "[Centralized SR] Create Service Request assigned to Common Area")
    public void SR_1890813() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1890813");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequestMultiPropertyAll(propertyName, "Common area", "1", name2, "Exterior", "Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", "", "", "");
        serviceRequestsPage.clickToast();
        String sr = serviceRequestsPage.requestNumber();
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.selectUnitNumber("Request Number", sr);
        explicitWait(2);

        ZoneId zone1 = ZoneId.of("UTC-6");
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);
        java.time.LocalDate now2 = LocalDate.now().plusDays(2);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));


        serviceRequestsPage.verifySRData("1", "Number", sr);
        serviceRequestsPage.verifySRData("2", "Property", propertyName);
        serviceRequestsPage.verifySRData("3", "Location", "clubhouse");
        serviceRequestsPage.verifySRData("4", "Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        serviceRequestsPage.verifySRData("5", "Due date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        serviceRequestsPage.verifySRData("7", "Requestor", "");
        serviceRequestsPage.verifySRData("8", "Location of problem", "Exterior");
        serviceRequestsPage.verifySRData("9", "Service Category", "Building exterior");
        serviceRequestsPage.verifySRData("10", "Issue", "Deck floor/steps repair");
        serviceRequestsPage.verifySRData("11", "Assigned to", "Unassigned");
        serviceRequestsPage.verifySRData("13", "Priority", "1 - Emergency");
        serviceRequestsPage.verifySRData("15", "Photos", "N");
        serviceRequestsPage.verifySRData("14", "Status", "In progress");
        serviceRequestsPage.verifySRData("16", "Printed", "N");
        serviceRequestsPage.verifySRData("17", "Source", "Email");
        serviceRequestsPage.verifySRData("18", "Creating System", "RP Facilities");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1890816"})
    @Test(priority = 1, description = "[Centralized SR] Create Service Request assigned to Apartment")
    public void SR_1890816() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1890816");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(" Shepard Station ");
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequestMultiPropertyAll("Shepard Station", "Apartment", "1", name2, "Exterior", "Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", "", "", "");
        serviceRequestsPage.clickToast();
        String sr = serviceRequestsPage.requestNumber();
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.selectUnitNumber("Request Number", sr);
        explicitWait(2);

        ZoneId zone1 = ZoneId.of("UTC-6");
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);
        java.time.LocalDate now2 = LocalDate.now().plusDays(3);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));
        System.out.println(now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));

        serviceRequestsPage.verifySRData("1", "Number", sr);
        serviceRequestsPage.verifySRData("2", "Property", " Shepard Station ");
        serviceRequestsPage.verifySRData("3", "Location", "Apt 101");
        serviceRequestsPage.verifySRData("4", "Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        serviceRequestsPage.verifySRData("5", "Due date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        serviceRequestsPage.verifySRData("7", "Requestor", "");
        serviceRequestsPage.verifySRData("8", "Location of problem", "Exterior");
        serviceRequestsPage.verifySRData("9", "Service Category", "Building exterior");
        serviceRequestsPage.verifySRData("10", "Issue", "Deck floor/steps repair");
        serviceRequestsPage.verifySRData("11", "Assigned to", "Unassigned");
        serviceRequestsPage.verifySRData("13", "Priority", "1 - Emergency");
        serviceRequestsPage.verifySRData("15", "Photos", "N");
        serviceRequestsPage.verifySRData("14", "Status", "In progress");
        serviceRequestsPage.verifySRData("16", "Printed", "N");
        serviceRequestsPage.verifySRData("17", "Source", "Email");
        serviceRequestsPage.verifySRData("18", "Creating System", "RP Facilities");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1890811"})
    @Test(priority = 1, description = "[Centralized SR] Create Service Request assigned to All Units - one request")
    public void SR_1890811() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1890811");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequestMultiPropertyAll(propertyName, "All", "1", "101 - John Hayworth", "Exterior", "Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", "", "", "");
        serviceRequestsPage.clickToast();
        String sr = serviceRequestsPage.requestNumber();
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.selectUnitNumber("Request Number", sr);
        explicitWait(2);

        ZoneId zone1 = ZoneId.of("UTC-6");
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);
        java.time.LocalDate now2 = LocalDate.now().plusDays(2);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));


        serviceRequestsPage.verifySRData("1", "Number", sr);
        serviceRequestsPage.verifySRData("2", "Property", propertyName);
        serviceRequestsPage.verifySRData("3", "Location", "All units");
        serviceRequestsPage.verifySRData("4", "Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        serviceRequestsPage.verifySRData("5", "Due date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        serviceRequestsPage.verifySRData("7", "Requestor", "");
        serviceRequestsPage.verifySRData("8", "Location of problem", "Exterior");
        serviceRequestsPage.verifySRData("9", "Service Category", "Building exterior");
        serviceRequestsPage.verifySRData("10", "Issue", "Deck floor/steps repair");
        serviceRequestsPage.verifySRData("11", "Assigned to", "Unassigned");
        serviceRequestsPage.verifySRData("13", "Priority", "1 - Emergency");
        serviceRequestsPage.verifySRData("15", "Photos", "N");
        serviceRequestsPage.verifySRData("14", "Status", "In progress");
        serviceRequestsPage.verifySRData("16", "Printed", "N");
        serviceRequestsPage.verifySRData("17", "Source", "Email");
        serviceRequestsPage.verifySRData("18", "Creating System", "RP Facilities");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1890812"})
    @Test(priority = 1, description = "[Centralized SR] Create Service Request assigned to All Units - each unit")
    public void SR_1890812() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1890812");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        String x = serviceRequestsPage.serviceRequestCount.getText();
        String substringToRemove = "Service Requests";
        String newString = x.replace(substringToRemove, "").trim();
        System.out.println("count" + newString);

        serviceRequestsPage.createServiceRequestMultiPropertyAll(propertyName, "unit", "1", name2, "Exterior", "Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", "", "", "");
        serviceRequestsPage.clickToast();
        String sr = serviceRequestsPage.requestNumber();
        leftMenu.clickOnSRIcon();

        String x1 = serviceRequestsPage.serviceRequestCount.getText();
        substringToRemove = "Service Requests";
        String newCount = x1.replace(substringToRemove, "").trim();
        System.out.println("count" + newCount);
        int before = Integer.parseInt(newString);
        int after = Integer.parseInt(newCount);
        if (after > before) {
            serviceRequestsPage.ValidateData("SR's are created as Expected", "true", "true");
        } else {
            serviceRequestsPage.ValidateData("SR's are created as Expected", "true", "false");
        }
        serviceRequestsPage.selectUnitNumber("Request Number", sr);
        explicitWait(2);
        serviceRequestsPage.clickSortButtonByIndex(1);
        explicitWait(3);

        ZoneId zone1 = ZoneId.of("UTC-6");
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);
        java.time.LocalDate now2 = LocalDate.now().plusDays(2);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));


        serviceRequestsPage.verifySRData("1", "Number", sr);
        serviceRequestsPage.verifySRData("2", "Property", propertyName);
        serviceRequestsPage.verifySRData("3", "Location", "1-101");
        serviceRequestsPage.verifySRData("4", "Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        serviceRequestsPage.verifySRData("5", "Due date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        serviceRequestsPage.verifySRData("7", "Requestor", "");
        serviceRequestsPage.verifySRData("8", "Location of problem", "Exterior");
        serviceRequestsPage.verifySRData("9", "Service Category", "Building exterior");
        serviceRequestsPage.verifySRData("10", "Issue", "Deck floor/steps repair");
        serviceRequestsPage.verifySRData("11", "Assigned to", "Unassigned");
        serviceRequestsPage.verifySRData("13", "Priority", "1 - Emergency");
        serviceRequestsPage.verifySRData("15", "Photos", "N");
        serviceRequestsPage.verifySRData("14", "Status", "In progress");
        serviceRequestsPage.verifySRData("16", "Printed", "N");
        serviceRequestsPage.verifySRData("17", "Source", "Email");
        serviceRequestsPage.verifySRData("18", "Creating System", "RP Facilities");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2250489"})
    @Test(priority = 1, description = "Create an HWS service request - Resident must be present is checked by default")
    public void SR_2250489() throws InterruptedException, ParseException, IOException, UnsupportedFlavorException {
        AtuReports.setTestCaseId("2250489");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithHWS("N", "1", name2, "Bathroom", "Flooring", "Vinyl tile", "Vinyl flooring damaged", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.Wait();
        serviceRequestsPage.Wait();

        serviceRequestsPage.ValidateData("verify the checkbox is Disabled", String.valueOf(serviceRequestsPage.residentChb.isEnabled()), "false");
        serviceRequestsPage.ValidateData("verify the checkbox is unchecked", String.valueOf(serviceRequestsPage.residentChb.isSelected()), "false");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2250500"})
    @Test(priority = 1, description = "Create an HWS service request - Resident must be present is manually selected")
    public void SR_2250500() throws InterruptedException, ParseException, IOException, UnsupportedFlavorException {
        AtuReports.setTestCaseId("2250500");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithHWS("N", "2", "206 - Sarah Davis", "Bathroom", "Flooring", "Vinyl tile", "Vinyl flooring damaged", "5 - Low", "Email", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.Wait();
        serviceRequestsPage.Wait();

        serviceRequestsPage.ValidateData("verify the checkbox is Disabled", String.valueOf(serviceRequestsPage.residentChb.isEnabled()), "false");
        serviceRequestsPage.ValidateData("verify the checkbox is unchecked", String.valueOf(serviceRequestsPage.residentChb.isSelected()), "false");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2250546"})
    @Test(priority = 1, description = "Change the service issue of existing SR to HWS issue - Resident must be present is checked by default")
    public void SR_2250546() throws InterruptedException, ParseException, IOException, UnsupportedFlavorException {
        AtuReports.setTestCaseId("2250546");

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
        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.Wait();
        serviceRequestsPage.Wait();

        serviceRequestsPage.selectDropDown(serviceRequestsPage.servicingEditCategoryDropDown, serviceRequestsPage.servicingEditCategoryDropDownOptions, "Flooring");
        serviceRequestsPage.selectDropDown(serviceRequestsPage.itemEditDropDown, serviceRequestsPage.itemEditDropDownOptions, "Vinyl tile");
        serviceRequestsPage.selectDropDown(serviceRequestsPage.issueEditDropDown, serviceRequestsPage.issueEditDropDownOptions, "Vinyl flooring damaged");
        serviceRequestsPage.VerifyHWSMessage();
        serviceRequestsPage.jsClick(serviceRequestsPage.CRBasedOnCurrentDateRadioBtn, "");
        serviceRequestsPage.ValidateData("verify the checkbox is Disabled", String.valueOf(serviceRequestsPage.residentChb.isEnabled()), "false");
        serviceRequestsPage.ValidateData("verify the checkbox is unchecked", String.valueOf(serviceRequestsPage.residentChb.isSelected()), "false");

        serviceRequestsPage.ClickEditSRSubmit();
        serviceRequestsPage.Wait();
        explicitWait(4);
        //  serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyTextGeneral("Resident must be present ", "No");
        //Click on 'Request Number'
        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.Wait();
        serviceRequestsPage.Wait();

        serviceRequestsPage.ValidateData("verify the checkbox is Disabled", String.valueOf(serviceRequestsPage.residentChb.isEnabled()), "false");
        serviceRequestsPage.ValidateData("verify the checkbox is unchecked", String.valueOf(serviceRequestsPage.residentChb.isSelected()), "false");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2275284"})
    @Test(priority = 1, description = "Create a deferred service request")
    public void SR_2275284() throws InterruptedException, ParseException, IOException, UnsupportedFlavorException {
        AtuReports.setTestCaseId("2275284");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithDeferred("N", "1", "105 - Alejandro Chavez", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.moveToElement(serviceRequestsPage.serviceRequestSubmittedButton);
        serviceRequestsPage.jsClick(serviceRequestsPage.serviceRequestSubmittedButton, "");
        serviceRequestsPage.clickToast();
        explicitWait(3);
        serviceRequestsPage.verifyTextGeneral("Deferred item", "Yes");
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        //  serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Created", "In progress", "Service request is a deferred item");
        explicitWait(5);
        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, "");
        explicitWait(3);

        serviceRequestsPage.verifyRequest("Print to PDF");

        //serviceRequestsPage.VerifyPDFData("Deferred item");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2310639"})
    @Test(priority = 1, description = "[Multiple property View] Create a deferred service request")
    public void SR_2310639() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2310639");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropAdam);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequestMultiProperty(propertyNameAdam, "1", "102 - Chris Gillis", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "1 - Emergency", "Z", "");
        serviceRequestsPage.clickToast();
        String sr = serviceRequestsPage.requestNumber();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Created", "In progress", "Service request is a deferred item");
        explicitWait(5);
        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, "");
        explicitWait(3);
        serviceRequestsPage.verifyTextGeneral("Deferred item", "Yes");
        //  serviceRequestsPage.verifyRequest("Print to PDF");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2275297"})
    @Test(priority = 1, description = "Create several deferred SRs for the same unit and issue")
    public void SR_2275297() throws InterruptedException, ParseException, IOException, UnsupportedFlavorException {
        AtuReports.setTestCaseId("2275297");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestWithDeferred("N", "1", "105 - Alejandro Chavez", "Bathroom", "Electrical and lighting", "Misc electrical", "Fuse blows frequently", "5 - Low", "Email", "N");
        serviceRequestsPage.moveToElement(serviceRequestsPage.serviceRequestSubmittedButton);
        serviceRequestsPage.jsClick(serviceRequestsPage.serviceRequestSubmittedButton, "");
        serviceRequestsPage.clickToast();
        explicitWait(3);
        serviceRequestsPage.clickActivity();

        explicitWait(5);
        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, "");
        explicitWait(3);
        serviceRequestsPage.verifyTextGeneral("Deferred item", "Yes");
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");


        serviceRequestsPage.createServiceRequestWithDeferred("N", "1", "105 - Alejandro Chavez", "Bathroom", "Electrical and lighting", "Misc electrical", "Fuse blows frequently", "5 - Low", "Email", "N");
        serviceRequestsPage.moveToElement(serviceRequestsPage.DeferredIssueIcon);
        explicitWait(5);

        serviceRequestsPage.ValidateContainsData("verify the Data", serviceRequestsPage.DeferredIssue.getDomAttribute("text"), "open service requests tagged as deferred item.");

        serviceRequestsPage.moveToElement(serviceRequestsPage.serviceRequestSubmittedButton);
        serviceRequestsPage.jsClick(serviceRequestsPage.serviceRequestSubmittedButton, "");
        serviceRequestsPage.clickToast();
        explicitWait(3);
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Created", "In progress", "Service request is a deferred item");
        explicitWait(5);
        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, "");
        explicitWait(3);

        serviceRequestsPage.verifyRequest("Print to PDF");

    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2310640"})
    @Test(priority = 1, description = "[Multiple Property View] Create duplicate deferred SRs for the same unit and issue")
    public void SR_2310640() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2310640");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(" Cassidy South ");
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequestMultiProperty("Cassidy South", "1", "105 - Alejandro Chavez", "Bathroom", "Electrical and lighting", "Misc electrical", "Fuse blows frequently", "1 - Emergency", "X", " ");
        serviceRequestsPage.clickToast();
        String sr = serviceRequestsPage.requestNumber();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Created", "In progress", "Service request is a deferred item");
        explicitWait(5);
        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, "");
        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequestMultiProperty("Cassidy South", "1", "105 - Alejandro Chavez", "Bathroom", "Electrical and lighting", "Misc electrical", "Fuse blows frequently", "5 - Low", "Z", "");
        serviceRequestsPage.clickToast();
        explicitWait(5);
        String sr1 = serviceRequestsPage.requestNumber();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Created", "In progress", "Service request is a deferred item");
        explicitWait(5);
        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, "");
        explicitWait(3);

        serviceRequestsPage.verifyRequest("Print to PDF");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2279095"})
    @Test(priority = 1, description = "Change the existing SR to a deferred item - SR type is single unit")
    public void SR_2279095() throws InterruptedException, ParseException, IOException, UnsupportedFlavorException {
        AtuReports.setTestCaseId("2279095");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "105 - Alejandro Chavez", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");

        serviceRequestsPage.clickToast();
        explicitWait(3);


        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);

        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.scrollToBottomOfPage();
        serviceRequestsPage.moveToElement(serviceRequestsPage.DeferredItemChb);
        serviceRequestsPage.jsClick(serviceRequestsPage.DeferredItemChb, "");
        serviceRequestsPage.click(serviceRequestsPage.editSRSubmitBtn, "");

        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Modified", "In progress", "Service request is a deferred item");
        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, "");

        explicitWait(5);
        serviceRequestsPage.verifyTextGeneral("Deferred item", "Yes");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2310641"})
    @Test(priority = 1, description = "[Single Property view] Search for Deferred SR items")
    public void SR_2310641() throws InterruptedException {
        AtuReports.setTestCaseId("2310641");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        explicitWait(8);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
        ((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(serverDetailsCassidy);
        List<Map<String, Object>> list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("isDeferredActive"));
        String totalRecords = list_DB.get(0).get("number").toString();
        System.out.println("total records" + totalRecords);

        dbutil = ((DBUtil) getContext().getBean("dbUtil"));
        ((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(serverDetailsCassidy);
        list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("isDeferredComp"));
        String totalRecords1 = list_DB.get(0).get("number").toString();
        System.out.println("total records completed tab" + totalRecords1);


        serviceRequestsPage.jsClick(serviceRequestsPage.advanceFilterButton, "");
        explicitWait(3);
        serviceRequestsPage.scrollToBottomOfPage();
        serviceRequestsPage.moveToElement(serviceRequestsPage.isDeferredChb);
        serviceRequestsPage.jsClick(serviceRequestsPage.isDeferredChb, "");
        explicitWait(3);
        serviceRequestsPage.jsClick(serviceRequestsPage.advancedFilterSubmittedButton, "");
        explicitWait(5);
        String activeCount = serviceRequestsPage.srCountInCompletedTab();
        serviceRequestsPage.ValidateContainsData("Verify the SR count w.r.to the DB & UI", activeCount, totalRecords);
        explicitWait(3);

        serviceRequestsPage.jsClick(serviceRequestsPage.tabComplete, "");
        serviceRequestsPage.jsClick(serviceRequestsPage.advanceFilterButton, "");
        explicitWait(3);
        serviceRequestsPage.scrollToBottomOfPage();
        serviceRequestsPage.moveToElement(serviceRequestsPage.isDeferredChb);
        serviceRequestsPage.jsClick(serviceRequestsPage.isDeferredChb, "");
        explicitWait(3);
        serviceRequestsPage.jsClick(serviceRequestsPage.advancedFilterSubmittedButton, "");
        explicitWait(5);
        String completedTabCount = serviceRequestsPage.srCountInCompletedTab();
        serviceRequestsPage.ValidateContainsData("Verify the completed tab SR count w.r.to the DB & UI", completedTabCount, totalRecords1);


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2532549", "2532550"})
    @Test(priority = 1, description = "[Single Property view] Search for Deferred SR items")
    public void unified() throws InterruptedException {
        AtuReports.setTestCaseId("2532549");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.unifiedSettings("2020 Default Business Model - 4827218", "TESTTEMPLATE1", "Armstrong Ridge", "Cassidy South", "Kilowatts");


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2310637","2279096"})
    @Test(priority = 1, description = "Add a related Deferred SR")
    public void SR_2310637() throws InterruptedException, ParseException, IOException, UnsupportedFlavorException {
        AtuReports.setTestCaseId("2310637");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript("Cassidy South");

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        serviceRequestsPage.createServiceRequestWithOutAsset("N", "1", "105 - Alejandro Chavez", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");

        serviceRequestsPage.clickToast();
        explicitWait(3);


        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);

        serviceRequestsPage.verifyRequest("Add Related Request");
        serviceRequestsPage.scrollToBottomOfPage();
        serviceRequestsPage.moveToElement(serviceRequestsPage.DeferredItemAddChb);
        serviceRequestsPage.jsClick(serviceRequestsPage.DeferredItemAddChb, "");

        serviceRequestsPage.AddRelatedRequest("Flooring", "Sub floor", "Floor-other problem", "5 - Low", "na");
        serviceRequestsPage.verifyToastMessage("Related request added!");
        explicitWait(2);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no.substring(0, no.length() - 1) + "2");
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Created", "In progress", "Service request is a deferred item");
        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, "");

        explicitWait(5);
        serviceRequestsPage.verifyTextGeneral("Deferred item", "Yes");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2310642"})
    @Test(priority = 1, description = "[Single Property view] Search for Deferred SR items")
    public void SR_2310642() throws InterruptedException {
        AtuReports.setTestCaseId("2310642");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(" Cassidy South ");
        explicitWait(4);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        explicitWait(8);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
        ((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(serverDetailsCassidy);
        List<Map<String, Object>> list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("isDeferredActive"));
        String totalRecords = list_DB.get(0).get("number").toString();
        System.out.println("total records" + totalRecords);

        dbutil = ((DBUtil) getContext().getBean("dbUtil"));
        ((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(serverDetailsCassidy);
        list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("isDeferredComp"));
        String totalRecords1 = list_DB.get(0).get("number").toString();
        System.out.println("total records completed tab" + totalRecords1);


        serviceRequestsPage.jsClick(serviceRequestsPage.advanceFilterButton, "");
        explicitWait(3);
        serviceRequestsPage.scrollToBottomOfPage();
        serviceRequestsPage.moveToElement(serviceRequestsPage.isDeferredChb);
        serviceRequestsPage.jsClick(serviceRequestsPage.isDeferredChb, "");
        explicitWait(3);
        serviceRequestsPage.jsClick(serviceRequestsPage.advancedFilterSubmittedButton, "");
        explicitWait(5);
        String activeCount = serviceRequestsPage.srCountInCompletedTab();
        serviceRequestsPage.ValidateContainsData("Verify the SR count w.r.to the DB & UI", activeCount, totalRecords);
        explicitWait(3);

        serviceRequestsPage.jsClick(serviceRequestsPage.tabComplete, "");
        serviceRequestsPage.jsClick(serviceRequestsPage.advanceFilterButton, "");
        explicitWait(3);
        serviceRequestsPage.scrollToBottomOfPage();
        serviceRequestsPage.moveToElement(serviceRequestsPage.isDeferredChb);
        serviceRequestsPage.jsClick(serviceRequestsPage.isDeferredChb, "");
        explicitWait(3);
        serviceRequestsPage.jsClick(serviceRequestsPage.advancedFilterSubmittedButton, "");
        explicitWait(5);
        String completedTabCount = serviceRequestsPage.srCountInCompletedTab();
        serviceRequestsPage.ValidateContainsData("Verify the completed tab SR count w.r.to the DB & UI", completedTabCount, totalRecords1);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2310653", "2573502"})
    @Test(priority = 1, description = "Create multiple deferred SRs for the unit - Different issues")
    public void SR_2310653() throws Exception {
        AtuReports.setTestCaseId("2310653");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        serviceRequestsPage.createServiceRequestWithDeferred("N", buildingNo6, bldgUnitNo606, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.moveToElement(serviceRequestsPage.serviceRequestSubmittedButton);
        serviceRequestsPage.jsClick(serviceRequestsPage.serviceRequestSubmittedButton, "");
        serviceRequestsPage.clickToast();
        explicitWait(3);

        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        leftMenu.clickOnSRIcon();

        serviceRequestsPage.createServiceRequestWithDeferred("N", buildingNo6, bldgUnitNo606, "Bathroom", "Appliance", "Clothes dryer", "Dryer area is dirty", "5 - Low", "Email", "N");
        serviceRequestsPage.moveToElement(serviceRequestsPage.serviceRequestSubmittedButton);
        serviceRequestsPage.jsClick(serviceRequestsPage.serviceRequestSubmittedButton, "");
        serviceRequestsPage.clickToast();
        explicitWait(3);


        String no1 = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no1);
        leftMenu.clickOnSRIcon();

        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Edit Request");
        explicitWait(4);
        serviceRequestsPage.scrollToBottomOfPage();
        serviceRequestsPage.moveToElement(serviceRequestsPage.DeferredItemChb);
        serviceRequestsPage.ValidateContainsData("verify that deferred checkbox is checked", String.valueOf(serviceRequestsPage.DeferredItemChb.isSelected()), "true");

        serviceRequestsPage.click(serviceRequestsPage.editSRCancelBtn, "");
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Created", "In progress", "Service request is a deferred item");
        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, "");

        explicitWait(5);
        serviceRequestsPage.verifyTextGeneral("Deferred item", "Yes");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no1);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Edit Request");
        serviceRequestsPage.scrollToBottomOfPage();
        serviceRequestsPage.moveToElement(serviceRequestsPage.DeferredItemChb);
        serviceRequestsPage.ValidateContainsData("verify that deferred checkbox is checked", String.valueOf(serviceRequestsPage.DeferredItemChb.isSelected()), "true");

        serviceRequestsPage.click(serviceRequestsPage.editSRCancelBtn, "");
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Created", "In progress", "Service request is a deferred item");
        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, "");

        explicitWait(5);
        serviceRequestsPage.verifyTextGeneral("Deferred item", "Yes");
        explicitWait(2);
        leftMenu.clickOnSRIcon();
        explicitWait(5);
        List<String> srNumbers = new ArrayList<>();
        srNumbers.add(no1);
        srNumbers.add(no);
        System.out.println("SR Numbers: " + srNumbers);
        serviceRequestsPage.selectServiceRequestCheckboxes(srNumbers);
        serviceRequestsPage.jsClick(serviceRequestsPage.printPDFActiveButton, "Click on 'Print to PDF' button");
        explicitWait(20);

        String pdfText = serviceRequestsPage.getPrintPreviewText();

        String sr1Text = serviceRequestsPage.sliceByRequestNumber(pdfText, no, no1);
        String sr2Text = serviceRequestsPage.sliceByRequestNumber(pdfText, no1, no);

        Map<String, String> actualSr1 = serviceRequestsPage.parseVerticalKeyValues(sr1Text);
        Map<String, String> actualSr2 = serviceRequestsPage.parseVerticalKeyValues(sr2Text);

        Map<String, String> expected = new LinkedHashMap<>();
        expected.put("deferred item", "Yes");

        for (String key : expected.keySet()) {
            serviceRequestsPage.ValidateData("Verify " + key + " for SR " + no, actualSr1.get(key), expected.get(key));
        }

        for (String key : expected.keySet()) {
            serviceRequestsPage.ValidateData("Verify " + key + " for SR " + no1, actualSr2.get(key), expected.get(key));
        }

        serviceRequestsPage.ValidateData("Verify 'Deferred item' is beside (next line) after 'Parts and Equipment needed' for SR " + no,
                serviceRequestsPage.isDeferredItemOnNextLineAfterParts(sr1Text) ? "Yes" : "No", "Yes");

        serviceRequestsPage.ValidateData("Verify 'Deferred item' is beside (next line) after 'Parts and Equipment needed' for SR " + no1,
                serviceRequestsPage.isDeferredItemOnNextLineAfterParts(sr2Text) ? "Yes" : "No", "Yes");

        serviceRequestsPage.refresh();
        explicitWait(5);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.clickMakeReadyButton();
        explicitWait(5);
        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.buildingDropDown, makeReadyBoardPage.buildingDropDownOptions, buildingNo6);
        makeReadyBoardPage.selectDropDown(makeReadyBoardPage.unitIdDropDown, makeReadyBoardPage.unitIDDropDownOptions, bldgUnitNo606);
        makeReadyBoardPage.createMakeReady(buildingNo6, bldgUnitNo606, "N");
        makeReadyBoardPage.verifyToastMessage("Make ready created successfully!");
        String sUnit = bldgUnitNo606.split("-", 2)[0].trim();
        makeReadyBoardPage.searchBasic(buildingNo6 + "-" + sUnit);
        makeReadyBoardPage.ValidateContainsData("Verify the unit", makeReadyBoardPage.unitLink.getText(), buildingNo6 + "-" + sUnit);
        makeReadyBoardPage.click(makeReadyBoardPage.unitLink, "Click on " + bldgUnitNo606 + "-" + sUnit + " Unit");
        explicitWait(7);

        boolean found = makeReadyBoardPage.isSrPresentIgnoringAlphabets(no);
        serviceRequestsPage.ValidateData("Verify SR " + no + "exists", found ? "Yes" : "No", "Yes");

        boolean found1 = makeReadyBoardPage.isSrPresentIgnoringAlphabets(no1);
        serviceRequestsPage.ValidateData("Verify SR " + no1 + " exists", found1 ? "Yes" : "No", "Yes");

        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Make Ready Board");
        makeReadyBoardPage.searchBasic(buildingNo6 + "-" + sUnit);
        makeReadyBoardPage.cancelMrbToRevertUnit();

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1957589"})
    @Test(priority = 1, description = "Request a call back")
    public void SR_1957589() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1957589");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropArm);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        serviceRequestsPage.createServiceRequestMultiProperty("Armstrong Ridge (MN)", "1", name2, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
      /*  serviceRequestsPage.moveToElement(serviceRequestsPage.serviceRequestSubmittedButton);
        serviceRequestsPage.jsClick(serviceRequestsPage.serviceRequestSubmittedButton, "");
        */
        serviceRequestsPage.clickToast();
        explicitWait(3);

        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.verifyRequest("Complete Request");

        serviceRequestsPage.clickTimeHrs();
       /* serviceRequestsPage.moveToElement(serviceRequestsPage.inventoryChk);
        serviceRequestsPage.jsClick(serviceRequestsPage.inventoryChk, "click check box");*/
        serviceRequestsPage.clickMultiCompleteAsideSubmit();

        serviceRequestsPage.click(serviceRequestsPage.completedTab, "");
        serviceRequestsPage.sleep();
        serviceRequestsPage.validateCompleteStatus("Completed Past 7 Days");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        //serviceRequestsPage.colorValidation();
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyReOpenRequest("Requestor call back","");
        serviceRequestsPage.RequestCallBack();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Call back", "Complete", "AutoTest");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2445505"})
    @Test(priority = 1, description = "[Centralized Facilities] View the open tasks from Open Tasks widget")
    public void SR_2445505() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2445505");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        explicitWait(4);
        topMenu.selectAllProperties();
        topMenu.click(topMenu.okBtn, "");
        explicitWait(8);
        topMenu.waitForLoaderDotsToDisappear();

        CentralizedFacilitiesPage centralizedFacilitiesPage = getPageFactory().getPageObject(CentralizedFacilitiesPage.class);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.assignedToButton, "");
        explicitWait(2);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.selectAllChb, "");
        centralizedFacilitiesPage.sendKeys(centralizedFacilitiesPage.assignedToSearch, "Any Technician", "");
        explicitWait(2);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.selectChb, "");
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.dayDropdown, "");
        centralizedFacilitiesPage.keyBoardEvents("TAB");
        explicitWait(2);

        String srValue = centralizedFacilitiesPage.srLnk.getText();
        System.out.println("OPEN SR's" + srValue);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.srLnk, "");
        explicitWait(4);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        explicitWait(5);
        serviceRequestsPage.waitForLoaderDotsToDisappear();
        String mediumPrioritySrCount = serviceRequestsPage.srCountInCompletedTab();
        System.out.println(mediumPrioritySrCount);
        serviceRequestsPage.ValidateData("Verify the Open SR count ", mediumPrioritySrCount, srValue);

        leftMenu.clickOnCentralizedFacilities();
        explicitWait(5);
        String insValue = centralizedFacilitiesPage.insLnk.getText();
        System.out.println("OPEN INS's" + insValue);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.insLnk, "");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        explicitWait(10);
        String count = inspectionsPage.countInInspectionActiveTab();
        inspectionsPage.ValidateData("Verify the Open inspection count ", count, insValue);
        leftMenu.clickOnCentralizedFacilities();
        explicitWait(10);
        String mrValue = centralizedFacilitiesPage.mrLnk.getText();
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.mrLnk, "");

        explicitWait(5);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        String x = makeReadyBoardPage.unitViewCount.getText();
        String substringToRemove = "Unit View (";
        String substringToRemove1 = ")";

        String newString = x.replace(substringToRemove, "").trim();
        newString = newString.replace(substringToRemove1, "").trim();

        System.out.println(newString);
        System.out.println("OPEN MR's" + mrValue);
        explicitWait(10);
        makeReadyBoardPage.ValidateData("Verify the Open MR count ", newString, mrValue);


    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2470982", "2378702"})
    @Test(priority = 1, description = "[Centralized Facilities] View the open tasks from Open Tasks widget")
    public void SR_2470982() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2470982");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        explicitWait(4);
        topMenu.selectAllProperties();
        topMenu.click(topMenu.okBtn, "");
        explicitWait(8);
        topMenu.waitForLoaderDotsToDisappear();

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        serviceRequestsPage.createServiceRequestMultiProperty("Armstrong Ridge (MN)", "1", name2, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N");
        serviceRequestsPage.moveToElement(serviceRequestsPage.serviceRequestSubmittedButton);
        serviceRequestsPage.jsClick(serviceRequestsPage.serviceRequestSubmittedButton, "");
        serviceRequestsPage.clickToast();
        explicitWait(3);

        String no = serviceRequestsPage.requestNumber();
        leftMenu.clickOnCentralizedFacilities();

        CentralizedFacilitiesPage centralizedFacilitiesPage = getPageFactory().getPageObject(CentralizedFacilitiesPage.class);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.assignedToButton, "");
        explicitWait(2);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.selectAllChb, "");
        centralizedFacilitiesPage.sendKeys(centralizedFacilitiesPage.assignedToSearch, "Any Technician", "");
        explicitWait(2);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.selectChb, "");
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.dayDropdown, "");
        centralizedFacilitiesPage.keyBoardEvents("TAB");
        explicitWait(2);

        String srValue = centralizedFacilitiesPage.srLnk.getText();
        System.out.println("OPEN SR's" + srValue);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.srLnk, "");
        explicitWait(4);
        String mediumPrioritySrCount = serviceRequestsPage.srCountInCompletedTab();
        System.out.println(mediumPrioritySrCount);
        serviceRequestsPage.ValidateData("Verify the Open SR count w.r.to Assigned Technician ", mediumPrioritySrCount, srValue);

        leftMenu.clickOnCentralizedFacilities();

        centralizedFacilitiesPage.click(centralizedFacilitiesPage.assignedToButton, "");
        explicitWait(2);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.selectAllChb, "");
        centralizedFacilitiesPage.sendKeys(centralizedFacilitiesPage.assignedToSearch, "David Johnson", "");
        explicitWait(2);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.selectChb, "");
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.assignedToButton, "");
        centralizedFacilitiesPage.keyBoardEvents("TAB");
        explicitWait(3);

        srValue = centralizedFacilitiesPage.srLnk.getText();
        System.out.println("OPEN SR's" + srValue);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.srLnk, "");
        explicitWait(4);
        mediumPrioritySrCount = serviceRequestsPage.srCountInCompletedTab();
        System.out.println(mediumPrioritySrCount);
        serviceRequestsPage.ValidateData("Verify the SR count w.r.to Assigned Technician Name ", mediumPrioritySrCount, srValue);

        leftMenu.clickOnCentralizedFacilities();

        leftMenu.waitForLoaderDotsToDisappear();
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.assignedToButton, "");
        explicitWait(2);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.selectAllChb, "");
        centralizedFacilitiesPage.sendKeys(centralizedFacilitiesPage.assignedToSearch, "Any Technician", "");
        explicitWait(2);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.selectChb, "");
        centralizedFacilitiesPage.assignedToSearch.clear();

        centralizedFacilitiesPage.sendKeys(centralizedFacilitiesPage.assignedToSearch, "David Johnson", "");
        explicitWait(2);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.selectChb, "");
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.assignedToButton, "");
        //centralizedFacilitiesPage.click(centralizedFacilitiesPage.assignedToButton,"");
        explicitWait(5);

        srValue = centralizedFacilitiesPage.srLnk.getText();
        System.out.println("OPEN SR's" + srValue);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.srLnk, "");
        explicitWait(4);
        mediumPrioritySrCount = serviceRequestsPage.srCountInCompletedTab();
        System.out.println(mediumPrioritySrCount);
        serviceRequestsPage.ValidateData("Verify the Open SR count w.r.to Assigned Technician ", mediumPrioritySrCount, srValue);
        serviceRequestsPage.isSRNumberPresent(no);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063228"})
    @Test(priority = 2, description = "Inventory Used - Complete SR with Inventory used already created for the SR")
    public void SR_1063228() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1063228");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequestCommonArea("Common area", "N", "Clubhouse", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "Y", "");
        serviceRequestsPage.clickToast();
        String SRnum = serviceRequestsPage.requestNumber();
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.selectUnitNumber("Request Number", SRnum);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        explicitWait(5);
        serviceRequestsPage.CompleteAsideSubmitNonSerialInventory("Appliance","Clothes dryer","Dryer Belt","WH1");
        serviceRequestsPage.click(serviceRequestsPage.completeSubmitButton,"Submit button clicked");
        serviceRequestsPage.verifyToastMessage("Request completed!");
        explicitWait(2);
        serviceRequestsPage.clickCompleted();
        explicitWait(4);
        serviceRequestsPage.selectUnitNumber("Request Number", SRnum);
        explicitWait(2);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyCompleteRecord(SRnum,"Complete","Completed");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1021562", "1021564", "1021563", "1063856", "1021550"})
    @Test(priority = 1, description = "Complete a service request via SR List - no required actions")
    public void SR_Prod_1021564() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1021564");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        //topMenu.click(topMenu.facilitiesCenterCancelBtn, "Clicked on Cancel Button");
       // explicitWait(5);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        serviceRequestsPage.advanceFilterSearchCriteria("101");
        //serviceRequestsPage.selectUnitNumber("Unit Number", "2-101B1");
        serviceRequestsPage.validateDynamicTable("2", "101");

        serviceRequestsPage.selectUnitNumber("Unit Number", "10");
        serviceRequestsPage.validateDynamicTable("2", "10");
        leftMenu.clickAndSwitchToLeftMenu("Assets");
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(2);
        serviceRequestsPage.searchText("101");
        serviceRequestsPage.validateDynamicTable("2", "101");
        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.searchText("10");
        serviceRequestsPage.validateDynamicTable("2", "10");

        serviceRequestsPage.returnUnit("occupiedUnit");
        String[] infoList = serviceRequestsPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        serviceRequestsPage.selectSRValues();
        serviceRequestsPage.createServiceRequestWithOutAssetProd("N", "1", name2, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "N", "");
        serviceRequestsPage.clickToast();
        // serviceRequestsPage.validateFieldLocationSectionValues(propertyProd, building + "-" + sUnit, building + " " + "Studio");
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.clickActivityTab_Prod();

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        explicitWait(2);
        serviceRequestsPage.addTimeWork(categoryNameProd, "Any technician");
        serviceRequestsPage.addTimeWork_Prod("Service action *");
        serviceRequestsPage.addTimeWorkSelectTechnician_Prod();
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.sendKeys(serviceRequestsPage.addTimeNotesText, "Auto", "");
        serviceRequestsPage.populateDataAddTimeWork("No");
        serviceRequestsPage.validateTimeWorkedGrid(technicianName);
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber_Prod("Modified", "In progress", "Time worked added");

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Complete Request");
        explicitWait(5);
        serviceRequestsPage.click(serviceRequestsPage.addLnk, "");
        serviceRequestsPage.addTimeWork("Work group/Skill *", "Any technician");
        serviceRequestsPage.addTimeWork_Prod("Service action *");
        serviceRequestsPage.addTimeWorkSelectTechnician_Prod();
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.sendKeys(serviceRequestsPage.addTimeNotesText, "Auto", "");
        serviceRequestsPage.sendKeys(serviceRequestsPage.hoursEditText, "1", "");
        serviceRequestsPage.sendKeys(serviceRequestsPage.minutesEditText, "0", "");
        serviceRequestsPage.scrollDown();
        serviceRequestsPage.jsClick(serviceRequestsPage.submittedEditButton, "click on Submit button");
        boolean flag = serviceRequestsPage.inventoryChk.isSelected();
        if (!flag) {
            serviceRequestsPage.moveToElement(serviceRequestsPage.inventoryChk);
            serviceRequestsPage.jsClick(serviceRequestsPage.inventoryChk, "");

        }
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickCompleteAsideSubmit_Prod();

        explicitWait(2);
        serviceRequestsPage.clickCompleted();
        explicitWait(2);
        serviceRequestsPage.validateCompleteStatus("Completed Past 7 Days");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.colorValidation();
        serviceRequestsPage.sleep();
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.verifyCompleteRecord("Completed", "Complete", "Updated by User");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2378700"})
    @Test(priority = 1, description = "[Centralized Facilities] Filter the Open Tasks Widget by 'Property' for service requests")
    public void SR_2378700() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2378700");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        explicitWait(4);
        String[] info = srProperties();

        List<WebElement> list2 = topMenu.centralPropertiesList;

        List<String> texts = new ArrayList<>();

        for (WebElement element : topMenu.centralPropertiesList) {
            texts.add(element.getText());
        }
        System.out.println(texts);

        System.out.println(list2);
        topMenu.selectAllProperties();
        topMenu.click(topMenu.okBtn, "");
        explicitWait(8);
        topMenu.waitForLoaderDotsToDisappear();
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        CentralizedFacilitiesPage centralizedFacilitiesPage = getPageFactory().getPageObject(CentralizedFacilitiesPage.class);


        explicitWait(10);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.propertyDropdown, "");
        explicitWait(5);
        List<WebElement> list1 = centralizedFacilitiesPage.PropertiesList;


        List<String> texts1 = new ArrayList<>();

        for (WebElement element : list1) {
            texts1.add(element.getText());
        }
        System.out.println("List1" + texts1);
        texts1 = texts1.subList(1, texts1.size());
        boolean result = texts.equals(texts1);
        System.out.println(result);
        System.out.println(texts1);
        leftMenu.clickOnCentralizedFacilities();

        String value = centralizedFacilitiesPage.sRTop3Lnk.get(1).getText().trim();

        serviceRequestsPage.ValidateData("Verify the Open inspection Top1  property ", info[0].toString().trim(), centralizedFacilitiesPage.sRTop3Lnk.get(0).getText().trim());
        serviceRequestsPage.ValidateData("Verify the Open inspection Top1  value ", info[1].toString().trim(), centralizedFacilitiesPage.sRTop3Lnk.get(1).getText().trim());

        serviceRequestsPage.ValidateData("Verify the Open inspection Top2  property ", info[2].toString().trim(), centralizedFacilitiesPage.sRTop3Lnk.get(2).getText().trim());
        serviceRequestsPage.ValidateData("Verify the Open inspection Top2  value ", info[3].toString().trim(), centralizedFacilitiesPage.sRTop3Lnk.get(3).getText().trim());

        serviceRequestsPage.ValidateData("Verify the Open inspection Top3  property ", info[4].toString().trim(), centralizedFacilitiesPage.sRTop3Lnk.get(4).getText().trim());
        serviceRequestsPage.ValidateData("Verify the Open inspection Top3  value ", info[5].toString().trim(), centralizedFacilitiesPage.sRTop3Lnk.get(5).getText().trim());

        serviceRequestsPage.ValidateData("Verify the total count", info[6].toString(), centralizedFacilitiesPage.srLnk.getText().trim());


        explicitWait(2);

        String srValue = centralizedFacilitiesPage.srLnk.getText();
        System.out.println("OPEN SR's" + srValue);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.srLnk, "");
        explicitWait(4);
        serviceRequestsPage.waitForLoaderDotsToDisappear();
        String mediumPrioritySrCount = serviceRequestsPage.srCountInCompletedTab();
        System.out.println(mediumPrioritySrCount);

        serviceRequestsPage.ValidateData("Verify the Open SR count ", srValue, mediumPrioritySrCount);

        //Top1 property
        leftMenu.clickOnCentralizedFacilities();
        explicitWait(3);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.sRTop3Lnk.get(0), "");
        explicitWait(2);
        serviceRequestsPage.waitForLoaderDotsToDisappear();
        mediumPrioritySrCount = serviceRequestsPage.srCountInCompletedTab();

        System.out.println("mediumPrioritySrCount1" + value);
        System.out.println("mediumPrioritySrCount" + mediumPrioritySrCount);
        serviceRequestsPage.ValidateData("Verify the Open SR count ", value, mediumPrioritySrCount);


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1021552", "1021561"})
    @Test(priority = 1, description = "Create a service request for Common area")
    public void SR_Prod_1021552() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1021552");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
       // loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
       // topMenu.click(topMenu.facilitiesCenterCancelBtn, "Clicked on Cancel Button");
        //explicitWait(5);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);

        //11.
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        //12.
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createServiceRequestCommonArea_Prod("Common area", "N", "Building 1", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "Y", "");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.validateFields("");
        serviceRequestsPage.clickActivityTab_Prod();
        explicitWait(3);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.ClickNewRequest("click on New Request button");
        serviceRequestsPage.selectType("Common area");
        serviceRequestsPage.verifyFieldsEnabled();
        serviceRequestsPage.click(serviceRequestsPage.cancelBtn, "Cancel button");

        leftMenu.clickOnSRIcon();
        //  leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyRequest("Cancel Request");
        serviceRequestsPage.clickAsideSubmitBtn();
        explicitWait(2);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.validateCompleteStatus("Canceled");
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        explicitWait(8);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber_Prod("Canceled", "Canceled", "Updated by user. Canceled; Reason: N/A");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1021553"})
    @Test(priority = 1, description = "Complete a service request via SR List - no required actions")
    public void SR_Prod_1021553() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1021553");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        //topMenu.click(topMenu.facilitiesCenterCancelBtn, "Clicked on Cancel Button");
       // explicitWait(5);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProd);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        serviceRequestsPage.createServiceRequestMultipleUnit_Prod("Multiple units - each unit", "N", "", "", "", "", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "N", "N");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.validateFields("SingleUnit");
        serviceRequestsPage.clickActivityTab_Prod();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2445505"})
    @Test(priority = 1, description = "[Centralized Facilities] View the open tasks from Open Tasks widget")
    public void SR_Prod_2445505() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2445505");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        // loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
      topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        explicitWait(4);
        topMenu.selectAllProperties();
        topMenu.click(topMenu.okBtn, "");
        explicitWait(8);
        topMenu.waitForLoaderDotsToDisappear();

        CentralizedFacilitiesPage centralizedFacilitiesPage = getPageFactory().getPageObject(CentralizedFacilitiesPage.class);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.assignedToButton, "");
        explicitWait(2);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.selectAllChb, "");
        centralizedFacilitiesPage.sendKeys(centralizedFacilitiesPage.assignedToSearch, "Any Technician", "");
        explicitWait(2);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.selectChb, "");
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.dayDropdown, "");
        centralizedFacilitiesPage.keyBoardEvents("TAB");
        explicitWait(2);

        String srValue = centralizedFacilitiesPage.srLnk.getText();
        System.out.println("OPEN SR's" + srValue);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.srLnk, "");
        explicitWait(4);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        explicitWait(5);
        serviceRequestsPage.waitForLoaderDotsToDisappear();
        String mediumPrioritySrCount = serviceRequestsPage.srCountInCompletedTab();
        System.out.println(mediumPrioritySrCount);
        serviceRequestsPage.ValidateData("Verify the Open SR count ", mediumPrioritySrCount, srValue);

        leftMenu.clickOnCentralizedFacilities();
        explicitWait(5);
        String insValue = centralizedFacilitiesPage.insLnk.getText();
        System.out.println("OPEN INS's" + insValue);
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.insLnk, "");
        InspectionsPage inspectionsPage = getPageFactory().getPageObject(InspectionsPage.class);
        explicitWait(10);
        String count = inspectionsPage.countInInspectionActiveTab();
        inspectionsPage.ValidateData("Verify the Open inspection count ", count, insValue);
        leftMenu.clickOnCentralizedFacilities();
        explicitWait(10);
        String mrValue = centralizedFacilitiesPage.mrLnk.getText();
        centralizedFacilitiesPage.click(centralizedFacilitiesPage.mrLnk, "");

        explicitWait(5);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        String x = makeReadyBoardPage.unitViewCount.getText();
        String substringToRemove = "Unit View (";
        String substringToRemove1 = ")";

        String newString = x.replace(substringToRemove, "").trim();
        newString = newString.replace(substringToRemove1, "").trim();

        System.out.println(newString);
        System.out.println("OPEN MR's" + mrValue);
        explicitWait(10);
        makeReadyBoardPage.ValidateData("Verify the Open MR count ", newString, mrValue);


    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1890804", "1890814"})
    @Test(priority = 1, description = "[Centralized SR] Create Service Request assigned to Single Unit with Building Enabled.")
    public void SR_Prod_1890804() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1890804");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
      //  loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(propertyProdAdam);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        serviceRequestsPage.returnUnit("occupiedUnit");
        String[] infoList = serviceRequestsPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        String name = infoList[1].split("-", 2)[1].trim();
        String actualResidentName = infoList[2];

        System.out.println("resident buid" + building);
        System.out.println(unit);
        System.out.println("resident unit" + sUnit);
        System.out.println("resident Name" + name);
        System.out.println("Actual resident Name" + actualResidentName);

        //serviceRequestsPage.selectDropDown(serviceRequestsPage.propertyTypeDropDown,serviceRequestsPage.propertyTypeDropDownOptions,propertyProdDD.trim());
        String data[] = serviceRequestsPage.selectSRValuesData();
        System.out.println(data[0] + data[1] + data[2] + data[3]);
        serviceRequestsPage.createServiceRequestWithOutAssetProd("N", "1", name2, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "N", "");
        serviceRequestsPage.clickToast();
        // serviceRequestsPage.validateFieldLocationSectionValues(propertyProd, building + "-" + sUnit, building + " " + "Studio");
        String no = serviceRequestsPage.requestNumber();
        //serviceRequestsPage.createServiceRequestMultiPropertyAll("Armstrong Ridge (MN)", "N", "1", "104 - John Redmond", "Exterior", "Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", "Once", " ", "");
        //serviceRequestsPage.clickToast();
        // String sr = serviceRequestsPage.requestNumber();
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        explicitWait(2);

        ZoneId zone1 = ZoneId.of("UTC-5");
        java.time.LocalDate now1 = java.time.LocalDate.now(zone1);
        java.time.LocalDate now2 = LocalDate.now().plusDays(2);
        now1.format(DateTimeFormatter.ofPattern(prodDtFormat));

        serviceRequestsPage.verifySRData("1", "Number", no);
        serviceRequestsPage.verifySRData("2", "Property", propertyProdAdam);
        serviceRequestsPage.verifySRData("3", "Location", building + "-" + sUnit);
        serviceRequestsPage.verifySRData("4", "Created Date", now1.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        //serviceRequestsPage.verifySRData("5", "Due date", now2.format(DateTimeFormatter.ofPattern(prodDtFormat)));
        serviceRequestsPage.verifySRData("7", "Requestor", actualResidentName);
        serviceRequestsPage.verifySRData("8", "Location of problem", data[0]);
        serviceRequestsPage.verifySRData("9", "Service Category", data[2]);
        serviceRequestsPage.verifySRData("10", "Issue", data[4]);
        serviceRequestsPage.verifySRData("11", "Assigned to", "Unassigned");
        serviceRequestsPage.verifySRData("13", "Priority", data[5]);
        serviceRequestsPage.verifySRData("15", "Photos", "N");
        serviceRequestsPage.verifySRData("14", "Status", "In progress");
        serviceRequestsPage.verifySRData("16", "Printed", "N");
        serviceRequestsPage.verifySRData("17", "Source", "Email");
        serviceRequestsPage.verifySRData("18", "Creating System", "RP Facilities");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2275284"})
    @Test(priority = 1, description = "Create a deferred service request")
    public void SR_Prod_2275284() throws InterruptedException, ParseException, IOException, UnsupportedFlavorException {
        AtuReports.setTestCaseId("2275284");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
      //  topMenu.click(topMenu.facilitiesCenterCancelBtn, "Clicked on Cancel Button");
       // explicitWait(5);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyProdSiteAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        serviceRequestsPage.returnUnit("occupiedUnit");
        String[] infoList = serviceRequestsPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        String name = infoList[1].split("-", 2)[1].trim();

        System.out.println("resident buid" + building);
        System.out.println(unit);
        System.out.println("resident unit" + sUnit);
        System.out.println("resident Name" + name);

        //serviceRequestsPage.selectDropDown(serviceRequestsPage.propertyTypeDropDown,serviceRequestsPage.propertyTypeDropDownOptions,propertyProdDD.trim());
        String data[] = serviceRequestsPage.selectSRValuesData();
        System.out.println(data[0] + data[1] + data[2] + data[3]);
        serviceRequestsPage.moveToElement(serviceRequestsPage.DeferredItemChb);
        serviceRequestsPage.jsClick(serviceRequestsPage.DeferredItemChb, "Deferred checkbox is clicked");
        serviceRequestsPage.createServiceRequestWithOutAssetProd("N", "1", name2, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "N", "");
        serviceRequestsPage.clickToast();
        // serviceRequestsPage.validateFieldLocationSectionValues(propertyProd, building + "-" + sUnit, building + " " + "Studio");
        serviceRequestsPage.verifyTextGeneral("Deferred item", "Yes");
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        //  serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Created", "In progress", "Service request is a deferred item");
        explicitWait(5);
        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, "");
        explicitWait(3);

        serviceRequestsPage.verifyRequest("Print to PDF");

        //serviceRequestsPage.VerifyPDFData("Deferred item");
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2310639"})
    @Test(priority = 1, description = "[Multiple property View] Create a deferred service request")
    public void SR_Prod_2310639() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2310639");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        //loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(propertyProdAdam);
        // topMenu.selectPropertyFromMultipleProperties(" Cassidy South ");
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.returnUnit("occupiedUnit");
        String[] infoList = serviceRequestsPage.returnUnitInfo();
        String building = infoList[0];
        String unit = infoList[1];
        String sUnit = infoList[1].split("-")[0].trim();
        String name = infoList[1].split("-", 2)[1].trim();

        System.out.println("resident buid" + building);
        System.out.println(unit);
        System.out.println("resident unit" + sUnit);
        System.out.println("resident Name" + name);

        //serviceRequestsPage.selectDropDown(serviceRequestsPage.propertyTypeDropDown,serviceRequestsPage.propertyTypeDropDownOptions,propertyProdDD.trim());
        String data[] = serviceRequestsPage.selectSRValuesData();
        System.out.println(data[0] + data[1] + data[2] + data[3]);
        serviceRequestsPage.moveToElement(serviceRequestsPage.DeferredItemChb);
        serviceRequestsPage.jsClick(serviceRequestsPage.DeferredItemChb, "");
        serviceRequestsPage.createServiceRequestWithOutAssetProd("N", "1", name2, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "N", "N", "");
        serviceRequestsPage.clickToast();
        // serviceRequestsPage.validateFieldLocationSectionValues(propertyProd, building + "-" + sUnit, building + " " + "Studio");
        serviceRequestsPage.verifyTextGeneral("Deferred item", "Yes");
        String no = serviceRequestsPage.requestNumber();
        System.out.println("Number" + no);
        //  serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickActivity();
        serviceRequestsPage.getRowColNumber("Created", "In progress", "Service request is a deferred item");
        explicitWait(5);
        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, "");
        explicitWait(3);

        serviceRequestsPage.verifyRequest("Print to PDF");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1896129"})
    @Test(priority = 1, description = "[Centralized SR] Export to Excel - Service Request - Active tab")
    public void SR_1896129() throws Exception {
        AtuReports.setTestCaseId("1896129");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        String path = System.getProperty("user.dir") + File.separator + "\\temp";
        File file = new File(path);

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoPropertiesFromMultipleProperites();
        explicitWait(3);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.validateActiveHeaderscolumns();

        String x = serviceRequestsPage.serviceRequestCount.getText();
        String substringToRemove = "Service Requests";
        String newString = x.replace(substringToRemove, "").trim();
        System.out.println("service request application count " + newString);
        deleteZipFile(file, "Active");
        serviceRequestsPage.click(serviceRequestsPage.excelBtn, "Clicked the excel button");
        explicitWait(5);
        int count = verificationOfData("Active Service Request.xlsx");
        System.out.println("excel" + count);
        serviceRequestsPage.ValidateData("Verify the Count matched excel to the application", newString, String.valueOf(count));
        serviceRequestsPage.verifyServiceRequestActiveExcelHeaders(System.getProperty("user.dir") + File.separator + "\\temp" + File.separator + "Active Service Request.xlsx");
        deleteZipFile(file, "Active");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1896313"})
    @Test(priority = 1, description = "[Centralized SR] Export to Excel - Service Request - Completed tab")
    public void SR_1896313() throws Exception {
        AtuReports.setTestCaseId("1896313");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        String path = System.getProperty("user.dir") + File.separator + "\\temp";
        File file = new File(path);

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoPropertiesFromMultipleProperites();
        explicitWait(3);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        explicitWait(2);
        serviceRequestsPage.clickCompleted();
        explicitWait(3);
        serviceRequestsPage.validateCompletedHeaderscolumns();

        // Completed This Month

        String x = serviceRequestsPage.serviceRequestCount.getText();
        String newString = x.trim().split("\\s+")[0];
        System.out.println("service request application count " + newString);

        serviceRequestsPage.click(serviceRequestsPage.excelBtn, "");
        explicitWait(5);
        int count = verificationOfData("Completed Service Request.xlsx");
        System.out.println("excel " + count);
        serviceRequestsPage.ValidateData("Verify the Count matched excel to the application completed for the current month", newString, String.valueOf(count));
        serviceRequestsPage.verifyServiceRequestCompletedExcelHeaders(System.getProperty("user.dir") + File.separator + "\\temp" + File.separator + "Completed Service Request.xlsx");

        //Completed Past 7 Days
        serviceRequestsPage.clickCompleted();
        explicitWait(4);
        deleteZipFile(file, "Completed");
        serviceRequestsPage.validateCompleteStatus("Completed Past 7 Days");
        explicitWait(3);

        x = serviceRequestsPage.serviceRequestCount.getText();
        newString = x.trim().split("\\s+")[0];

        System.out.println("completed Past 7 days count" + newString);

        serviceRequestsPage.click(serviceRequestsPage.excelBtn, "");
        explicitWait(5);
        count = verificationOfData("Completed Service Request.xlsx");
        System.out.println("excel COMPLETED " + count);
        serviceRequestsPage.ValidateContainsData("Verify the Count matched excel to the application for Completed Past 7 days", newString, String.valueOf(count));
        serviceRequestsPage.verifyServiceRequestCompletedExcelHeaders(System.getProperty("user.dir") + File.separator + "\\temp" + File.separator + "Completed Service Request.xlsx");
        deleteZipFile(file, "Completed");

        //Cancelled Past 7 Days

        serviceRequestsPage.clickCompleted();
        explicitWait(4);
        //deleteZipFile(file, "Completed");
        serviceRequestsPage.validateCompleteStatus("Canceled Past 7 Days");
        explicitWait(3);
        x = serviceRequestsPage.serviceRequestCount.getText();
        newString = x.trim().split("\\s+")[0];
        System.out.println("Canceled Past 7 days count" + newString);

        serviceRequestsPage.click(serviceRequestsPage.excelBtn, "");
        explicitWait(5);
        count = verificationOfData("Completed Service Request.xlsx");
        System.out.println("excel" + count);
        serviceRequestsPage.ValidateContainsData("Verify the Count matched excel to the application for Canceled Past 7 days", newString, String.valueOf(count));
        serviceRequestsPage.verifyServiceRequestCompletedExcelHeaders(System.getProperty("user.dir") + File.separator + "\\temp" + File.separator + "Completed Service Request.xlsx");
        deleteZipFile(file, "Completed");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1341366"})
    @Test(priority = 2, description = "Set \"Service request\" module as the default page in RPF")
    public void SR_1341366() {
        AtuReports.setTestCaseId("1341366");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        explicitWait(2);
        serviceRequestsPage.setModulesToDefaultPage(serviceRequestsPage.srDropdownToggle);
        serviceRequestsPage.validateDefaultsPage("Service Requests");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        serviceRequestsPage.validateDefaultsPage("Service Requests");
        explicitWait(2);
        leftMenu.verifyDropdownToggle("Dashboard");
        explicitWait(5);
        leftMenu.clickOnDashboardIcon();
        DashBoardPage dashBoardPage = getPageFactory().getPageObject(DashBoardPage.class);
        dashBoardPage.makeDashboardDefaultPage();
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyName);
        explicitWait(5);
        dashBoardPage.validateDefaultPage();

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1502474"})
    @Test(priority = 2, description = "Edit Request on a Scheduled/Dispatched SR - Verify Vendor radio button is DISABLED")
    public void SR_1502474() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1502474");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameMcBar);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        explicitWait(3);
        serviceRequestsPage.createServiceRequest("58", "308B-1 - Murphy White", "Exterior", "Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", " ", " ");
        explicitWait(3);
        serviceRequestsPage.clickToast();
        String sr = serviceRequestsPage.requestNumber();

        serviceRequestsPage.backNavigation();
        explicitWait(7);
        serviceRequestsPage.selectUnitNumber("Request Number", sr);
        serviceRequestsPage.clickOnEditSrToggle();
        serviceRequestsPage.selectScheduled("Scheduled");
        serviceRequestsPage.editRequestSubmitButton();
        explicitWait(3);
        serviceRequestsPage.clickOnEditSrToggle();
        explicitWait(3);
        serviceRequestsPage.ValidateData("Vendor radio button is disabled for Scheduled status on Edit Request panel", "true", String.valueOf(!serviceRequestsPage.editSidePanelVendor.isEnabled()));
        explicitWait(3);
        serviceRequestsPage.editRequestSubmitButton();
        explicitWait(3);
        serviceRequestsPage.clickOnEditSrToggle();
        serviceRequestsPage.selectDropDown(serviceRequestsPage.statusReasonDropDown, serviceRequestsPage.statusReasonDropDownOptions, "Dispatched");
        serviceRequestsPage.editRequestSubmitButton();
        explicitWait(3);
        serviceRequestsPage.clickOnEditSrToggle();
        serviceRequestsPage.ValidateData("Vendor radio button is disabled for Dispatched status on Edit Request panel", "true", String.valueOf(!serviceRequestsPage.editSidePanelVendor.isEnabled()));
        serviceRequestsPage.editRequestSubmitButton();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1502478"})
    @Test(priority = 2, description = "Assign Request on a Scheduled/Dispatched SR - Verify that Vendor option must be DISABLED")
    public void SR_1502478() throws InterruptedException {
        AtuReports.setTestCaseId("1502478");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameMcBar);
        explicitWait(4);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequest("58", "308B-1 - Murphy White", "Exterior", "Building exterior", "Deck", "Deck floor/steps repair", "1 - Emergency", " ", " ");
        explicitWait(2);
        serviceRequestsPage.clickToast();
        String sr = serviceRequestsPage.requestNumber();

        serviceRequestsPage.backNavigation();
        explicitWait(7);
        serviceRequestsPage.selectUnitNumber("Request Number", sr);
        serviceRequestsPage.clickOnEditSrToggle();
        serviceRequestsPage.selectScheduled("Scheduled");
        serviceRequestsPage.editRequestSubmitButton();
        explicitWait(3);
        serviceRequestsPage.clickOnAssignSrToggle();
        serviceRequestsPage.ValidateData("Vendor radio button is disabled for Scheduled status on Assign Request panel", "true", String.valueOf(!serviceRequestsPage.assignRequestPanel.isEnabled()));
        explicitWait(3);
        serviceRequestsPage.assignRequestPanelSubmitButton();
        explicitWait(3);
        serviceRequestsPage.clickOnEditSrToggle();
        serviceRequestsPage.selectDropDown(serviceRequestsPage.statusReasonDropDown, serviceRequestsPage.statusReasonDropDownOptions, "Dispatched");
        serviceRequestsPage.editRequestSubmitButton();
        explicitWait(3);
        serviceRequestsPage.clickOnAssignSrToggle();
        serviceRequestsPage.ValidateData("Vendor radio button is disabled for Dispatched status on Assign Request panel", "true", String.valueOf(!serviceRequestsPage.assignRequestPanel.isEnabled()));
        explicitWait(3);
        serviceRequestsPage.assignRequestPanelSubmitButton();

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1604037", "1589035", "1063831", "1589035"})
    @Test(priority = 2, description = "[SR feature] Create Service Request to an Occupied Unit - Permission To Enter set to: Enter by appointment only")
    public void SR_1604037() throws Exception {

        AtuReports.setTestCaseId("1604037");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        explicitWait(4);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "Click on Service request button");
        explicitWait(3);
        serviceRequestsPage.validateTypeDropDownDefaultValue(locationType);
        serviceRequestsPage.createAndValidateNewServiceRequestDependentFields(buildingNo1, bldgUnitNo102, "(972) 820-4540", "prasanna.ambati@realpage.com", serviceCategoryFloor, itemSubFloor, issueFloorOther, sourceEmail, problemBathroom, priorityEmergency, permissionEnterByAppointment);
        serviceRequestsPage.verifyToastMessage("Success; Service Request Created!");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        explicitWait(5);
        serviceRequestsPage.validateFields("SingleUnit");
        serviceRequestsPage.validateFieldLocationSectionValues(propertyNameAdam, generalTabLocationValue102, generalTabFloorPlan1);
        serviceRequestsPage.validateFieldRequestInfoValues("Chris Gillis", "(972) 820-4540", "prasanna.ambati@realpage.com");
        serviceRequestsPage.verifyRequestInformation(issueFloorOther, priorityEmergency, locationType, serviceCategoryFloor, itemSubFloor, entryNotes, permissionEnterByAppointment, inprogStatus);
        explicitWait(3);
        serviceRequestsPage.clickOnAssignSrToggle();
        serviceRequestsPage.selectWGPAssignReqOnServiceDetails(workGroup);
        serviceRequestsPage.selectTechAssignReqOnServiceDetails(localTechnician);
        serviceRequestsPage.jsClick(serviceRequestsPage.serviceReqDetailsAssignReqSubmitBtn, "Clicked on Assign request Submit button");
        serviceRequestsPage.verifyToastMessage("Service Request Successfully Assigned!");
        explicitWait(5);
        serviceRequestsPage.clickActivityTab();
        serviceRequestsPage.tabGeneral.click();
        serviceRequestsPage.editAndVerifyPermissionToEnter(permissionEnterByAppointment, permissionEnterByAppointment);
    }

    /* Precondition: In Onesite click Residents then set the Building number and Unit number as the default
    Call for Entry option in the Permission to Entry dropdown then save and
    use the same Building and Unit number as test data*/

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1604040", "1063832"})
    @Test(priority = 2, description = "[SR feature] Create Service Request to an Occupied Unit - Permission To Enter set to: Call for entry")
    public void SR_1604040() throws Exception {

        AtuReports.setTestCaseId("1604040");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        explicitWait(4);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "Click on Service request button");
        explicitWait(3);
        serviceRequestsPage.validateTypeDropDownDefaultValue(locationType);
        serviceRequestsPage.createAndValidateNewServiceRequestDependentFields(buildingNo1, bldgUnitNo110, "", "gabriel.loera@realpage.com", serviceCategoryFloor, itemSubFloor, issueFloorOther, sourceEmail, problemBathroom, priorityEmergency, permissionCallEntry);
        serviceRequestsPage.verifyToastMessage("Success; Service Request Created!");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println(no);
        explicitWait(5);
        serviceRequestsPage.validateFields("SingleUnit");
        serviceRequestsPage.validateFieldLocationSectionValues(propertyNameAdam, generalTabLocationValue110, generalTabFloorPlan1);
        serviceRequestsPage.validateFieldRequestInfoValues("Samantha Trenton", "", "gabriel.loera@realpage.com");
        serviceRequestsPage.verifyRequestInformation(issueFloorOther, priorityEmergency, locationType, serviceCategoryFloor, itemSubFloor, entryNotes, permissionCallBefore, inprogStatus);
        explicitWait(3);
        serviceRequestsPage.clickOnAssignSrToggle();
        serviceRequestsPage.selectWGPAssignReqOnServiceDetails(workGroup);
        serviceRequestsPage.selectTechAssignReqOnServiceDetails(localTechnician);
        serviceRequestsPage.jsClick(serviceRequestsPage.serviceReqDetailsAssignReqSubmitBtn, "Clicked on Assign request Submit button");
        serviceRequestsPage.verifyToastMessage("Service Request Successfully Assigned!");
        explicitWait(5);
        serviceRequestsPage.clickActivityTab();
        serviceRequestsPage.tabGeneral.click();
        serviceRequestsPage.editAndVerifyPermissionToEnter(permissionCallEntry, permissionCallEntry);
    }


    /*Precondition: In Onesite click Residents and set the Building number and Unit number as the default
    Enter any time option in the Permission to Entry dropdown then save and
    use the same Building and Unit number as test data*/

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1604036", "2484244","2757281","2757284"})
    @Test(priority = 2, description = "[SR feature] Create Service Request to an Occupied Unit - Permission To Enter set to: Enter any time")
    public void SR_1604036() throws Exception {

        AtuReports.setTestCaseId("1604036");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        explicitWait(4);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "Click on Service request button");
        explicitWait(3);
        serviceRequestsPage.validateTypeDropDownDefaultValue(locationType);
        serviceRequestsPage.createAndValidateNewServiceRequestDependentFields(buildingNo1, bldgUnitNo109, "", "rpdemo7@gmail.com", serviceCategoryFloor, itemSubFloor, issueFloorOther, sourceEmail, problemBathroom, priorityEmergency, permissionEnterAnyTime);
        serviceRequestsPage.verifyToastMessage("Success; Service Request Created!");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        explicitWait(5);
        serviceRequestsPage.validateFields("SingleUnit");
        serviceRequestsPage.validateFieldLocationSectionValues(propertyNameAdam, generalTabLocationValue109, generalTabFloorPlan1);
        serviceRequestsPage.validateFieldRequestInfoValues("Beverly Lee", "", "rpdemo7@gmail.com");
        serviceRequestsPage.verifyRequestInformation(issueFloorOther, priorityEmergency, locationType, serviceCategoryFloor, itemSubFloor, entryNotes, permissionEnterAnyTime, inprogStatus);
        explicitWait(3);
        serviceRequestsPage.clickOnAssignSrToggle();
        serviceRequestsPage.selectWGPAssignReqOnServiceDetails("Maint tech 2");
        serviceRequestsPage.selectTechAssignReqOnServiceDetails(techSmith);
        serviceRequestsPage.jsClick(serviceRequestsPage.serviceReqDetailsAssignReqSubmitBtn, "Clicked on Assign request Submit button");
        serviceRequestsPage.verifyToastMessage("Service Request Successfully Assigned!");
        explicitWait(5);
        serviceRequestsPage.clickActivityTab();
        serviceRequestsPage.tabGeneral.click();
        serviceRequestsPage.editAndVerifyPermissionToEnter(permissionEnterAnyTime, permissionEnterAnyTime);
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.sendKeys(serviceRequestsPage.hoursEditText, "1", "");
        serviceRequestsPage.sendKeys(serviceRequestsPage.minutesEditText, "0", "");
        explicitWait(5);
        String time = serviceRequestsPage.useActualdtTimeWorkedTxt.getDomProperty("value");
        serviceRequestsPage.ValidateData("Verified the Time worked field is prepoulated after selecting time", "true", String.valueOf(!time.isEmpty()));
        System.out.println("Time worked text is: " + time);
        String cost = serviceRequestsPage.useActualdtLabourTxt.getDomProperty("value");
        serviceRequestsPage.ValidateData("Verified the labor cost is prepoulated after selecting time", "true", String.valueOf(!cost.isEmpty()));
        System.out.println("Cost text is: " + cost);
        serviceRequestsPage.billBack("120");
        serviceRequestsPage.scrollDown();
        serviceRequestsPage.jsClick(serviceRequestsPage.submittedEditButton, "click on Submit button");
        explicitWait(5);
        serviceRequestsPage.ValidateContainsData("Validate the Bill back amount KPI", "$120.00", serviceRequestsPage.timeWrkTabBillBackKPI.getText());
        serviceRequestsPage.validateTimeWorkedDetails(techSmith, "$10.00", "1 hour 0 min", "1:00 hours", "No", "Repaired loose flooring", "$120.00", "$10.00");
        explicitWait(2);
        explicitWait(2);
        serviceRequestsPage.click(serviceRequestsPage.srCheckListTab," SR checklist tab");
        explicitWait(2);
        serviceRequestsPage.click(serviceRequestsPage.srCheckListTabCheckListExpandBtn," SR checklist expand button");
        explicitWait(2);
        serviceRequestsPage.clickSRChecklistRadioBtns();
        serviceRequestsPage.tabGeneral.click();
        explicitWait(3);
        serviceRequestsPage.verifyRequest("Complete Request");
        serviceRequestsPage.click(serviceRequestsPage.completeSubmitButton,"Submit button clicked");
        serviceRequestsPage.verifyToastMessage("Request completed!");
        explicitWait(2);
        serviceRequestsPage.clickCompleted();
        explicitWait(4);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        explicitWait(2);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.verifyCompleteRecord(no,"Complete","Completed");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2484268", "2652950", "1943162", "1943159", "1943160"})
    @Test(priority = 1, description = "[PTE][CentralizedSR] Verify that PTE does not get updated when assigning SR to WG and Technician")
    public void SR_2484268() throws Exception {

        AtuReports.setTestCaseId("2484268");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropAdam);
        explicitWait(4);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "Click on Service request button");
        explicitWait(3);
        serviceRequestsPage.selectProperty(propertyNameAdam);
        explicitWait(2);
        serviceRequestsPage.validateTypeDropDownDefaultValue(locationType);
        explicitWait(2);
        serviceRequestsPage.createAndValidateNewServiceRequestDependentFields(buildingNo1, bldgUnitNo111, "(817) 302-6198", "karandeep.purewal@realpage.com", serviceCategoryFloor, itemSubFloor, issueFloorOther, sourceEmail, problemBathroom, priorityEmergency, permissionEnterByAppointment);
        serviceRequestsPage.verifyToastMessage("Success; Service Request Created!");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        System.out.println(no);
        serviceRequestsPage.validateFields("SingleUnit");
        serviceRequestsPage.validateFieldLocationSectionValues(propertyNameAdam, generalTabLocationValue111, "1A");
        serviceRequestsPage.validateFieldRequestInfoValues("David Winter", "(817) 302-6198", "karandeep.purewal@realpage.com");
        serviceRequestsPage.verifyRequestInformation(issueFloorOther, priorityEmergency, locationType, serviceCategoryFloor, itemSubFloor, entryNotes, permissionEnterByAppointment, inprogStatus);
        explicitWait(5);
        serviceRequestsPage.clickActivityTab();
        explicitWait(3);
        serviceRequestsPage.jsClick(serviceRequestsPage.tabGeneral,"Clicked on General tab");
        explicitWait(2);
        serviceRequestsPage.clickOnAssignSrToggle();
        serviceRequestsPage.selectWGPAssignReqOnServiceDetails(workGroup);
        serviceRequestsPage.selectTechAssignReqOnServiceDetails(techSmith);
        serviceRequestsPage.jsClick(serviceRequestsPage.serviceReqDetailsAssignReqSubmitBtn, "Clicked on Assign request Submit button");
        serviceRequestsPage.verifyToastMessage("Service Request Successfully Assigned!");
        explicitWait(5);
        serviceRequestsPage.backNavigation();
        explicitWait(2);
        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "Click on Service request button");
        explicitWait(3);
        serviceRequestsPage.selectProperty(propertyNameAdam);
        explicitWait(2);
        serviceRequestsPage.validateTypeDropDownDefaultValue(locationType);
        serviceRequestsPage.createAndValidateNewServiceRequestDependentFields(buildingNo1, bldgUnitNo110, "", "gabriel.loera@realpage.com", serviceCategoryFloor, itemSubFloor, issueFloorOther, sourceEmail, problemBathroom, priorityEmergency, permissionCallEntry);
        serviceRequestsPage.verifyToastMessage("Success; Service Request Created!");
        serviceRequestsPage.clickToast();
        String no1 = serviceRequestsPage.requestNumber();
        System.out.println(no1);
        serviceRequestsPage.validateFields("SingleUnit");
        serviceRequestsPage.validateFieldLocationSectionValues(propertyNameAdam, generalTabLocationValue110, "1A");
        serviceRequestsPage.validateFieldRequestInfoValues("Samantha Trenton", "", "gabriel.loera@realpage.com");
        serviceRequestsPage.verifyRequestInformation(issueFloorOther, priorityEmergency, locationType, serviceCategoryFloor, itemSubFloor, entryNotes, permissionCallBefore, inprogStatus);
        explicitWait(5);
        serviceRequestsPage.clickActivityTab();
        explicitWait(3);
        serviceRequestsPage.jsClick(serviceRequestsPage.tabGeneral,"Clicked on General tab");
        explicitWait(2);
        serviceRequestsPage.clickOnAssignSrToggle();
        serviceRequestsPage.selectWGPAssignReqOnServiceDetails(workGroup);
        serviceRequestsPage.selectTechAssignReqOnServiceDetails(techSmith);
        serviceRequestsPage.jsClick(serviceRequestsPage.serviceReqDetailsAssignReqSubmitBtn, "Clicked on Assign request Submit button");
        serviceRequestsPage.verifyToastMessage("Service Request Successfully Assigned!");
        explicitWait(5);
        serviceRequestsPage.backNavigation();
        explicitWait(2);
        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "Click on Service request button");
        explicitWait(3);
        serviceRequestsPage.selectProperty(propertyNameAdam);
        explicitWait(2);
        serviceRequestsPage.validateTypeDropDownDefaultValue(locationType);
        serviceRequestsPage.createAndValidateNewServiceRequestDependentFields(buildingNo1, bldgUnitNo109, "", "rpdemo7@gmail.com", serviceCategoryFloor, itemSubFloor, issueFloorOther, sourceEmail, problemBathroom, priorityEmergency, permissionEnterAnyTime);
        serviceRequestsPage.verifyToastMessage("Success; Service Request Created!");
        serviceRequestsPage.clickToast();
        String no2 = serviceRequestsPage.requestNumber();
        System.out.println(no2);
        serviceRequestsPage.validateFields("SingleUnit");
        serviceRequestsPage.validateFieldLocationSectionValues(propertyNameAdam, generalTabLocationValue109, "1A");
        serviceRequestsPage.validateFieldRequestInfoValues("Beverly Lee", "", "rpdemo7@gmail.com");
        serviceRequestsPage.verifyRequestInformation(issueFloorOther, priorityEmergency, locationType, serviceCategoryFloor, itemSubFloor, entryNotes, permissionEnterAnyTime, inprogStatus);
        explicitWait(5);
        serviceRequestsPage.clickActivityTab();
        explicitWait(3);
        serviceRequestsPage.jsClick(serviceRequestsPage.tabGeneral,"Clicked on General tab");
        explicitWait(2);
        serviceRequestsPage.clickOnAssignSrToggle();
        serviceRequestsPage.selectWGPAssignReqOnServiceDetails(workGroup);
        serviceRequestsPage.selectTechAssignReqOnServiceDetails(techSmith);
        serviceRequestsPage.jsClick(serviceRequestsPage.serviceReqDetailsAssignReqSubmitBtn, "Clicked on Assign request Submit button");
        serviceRequestsPage.verifyToastMessage("Service Request Successfully Assigned!");
        explicitWait(5);
        leftMenu.clickOnSRIcon();
        explicitWait(2);
        List<String> srNumbers = new ArrayList<>();
        srNumbers.add(no2);
        srNumbers.add(no1);
        srNumbers.add(no);
        System.out.println("SR Numbers: " + srNumbers);
        explicitWait(3);
        serviceRequestsPage.selectServiceRequestCheckboxes(srNumbers);
        serviceRequestsPage.jsClick(serviceRequestsPage.bulkAssignActiveButton, "Click on 'Assign' button");
        explicitWait(2);
        serviceRequestsPage.jsClick(serviceRequestsPage.serviceReqDetailsAssignReqSubmitBtn, "Clicked on Assign request Submit button");
        serviceRequestsPage.verifyToastMessage("Assignment Successful!");
        explicitWait(2);
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        serviceRequestsPage.Wait();
        serviceRequestsPage.clickUnit();
        explicitWait(2);
        serviceRequestsPage.verifyRequestInformation(issueFloorOther, priorityEmergency, locationType, serviceCategoryFloor, itemSubFloor, entryNotes, permissionEnterByAppointment, inprogStatus);
        serviceRequestsPage.backNavigation();
        explicitWait(2);
        serviceRequestsPage.selectUnitNumber("Request Number", no1);
        serviceRequestsPage.Wait();
        serviceRequestsPage.clickUnit();
        explicitWait(2);
        serviceRequestsPage.verifyRequestInformation(issueFloorOther, priorityEmergency, locationType, serviceCategoryFloor, itemSubFloor, entryNotes, permissionCallBefore, inprogStatus);
        serviceRequestsPage.backNavigation();
        explicitWait(2);
        serviceRequestsPage.selectUnitNumber("Request Number", no2);
        serviceRequestsPage.Wait();
        serviceRequestsPage.clickUnit();
        explicitWait(2);
        serviceRequestsPage.verifyRequestInformation(issueFloorOther, priorityEmergency, locationType, serviceCategoryFloor, itemSubFloor, entryNotes, permissionEnterAnyTime, inprogStatus);
        serviceRequestsPage.backNavigation();

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2247692"})
    @Test(priority = 2, description = "Verify that the feature refreshes every time Service Request is clicked on the left pane")
    public void SR_2247692() throws Exception {

        AtuReports.setTestCaseId("2247692");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        explicitWait(4);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        leftMenu.clickOnSRIcon();
        explicitWait(5);

        Map<String, Object> data = serviceRequestsPage.validateServiceRequestPage();
        System.out.println("Total Title Count: " + data.get("totalTitleCount"));
        System.out.println("SR IDs: " + data.get("srIds"));

        String no = serviceRequestsPage.getFirstRowThirdColumnText();
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        explicitWait(3);
        String serviceReqTitleCount = serviceRequestsPage.serviceRequestCount.getText().trim();
        String actualCount = serviceReqTitleCount.replaceAll("\\D+", "");
        serviceRequestsPage.ValidateContainsData("Service Requests title count", "1", actualCount);

        leftMenu.clickOnSRIcon();
        explicitWait(3);
        data = serviceRequestsPage.validateServiceRequestPage();
        List<String> reqIds = serviceRequestsPage.getAllSrNumbersText();
        boolean equal = reqIds.equals(data.get("srIds"));
        serviceRequestsPage.ValidateContainsData("SR IDs lists are exactly equal after refreshing the page", "true", String.valueOf(equal));
        serviceRequestsPage.advanceFilterSearchCriteria("101");
        explicitWait(5);
        serviceReqTitleCount = serviceRequestsPage.serviceRequestCount.getText().trim();
        actualCount = serviceReqTitleCount.replaceAll("\\D+", "");
        boolean countsMatch = data.get("totalTitleCount").equals(actualCount);
        serviceRequestsPage.ValidateContainsData("Title count and actual count should NOT match", "true", String.valueOf(!countsMatch));

        leftMenu.clickOnSRIcon();
        explicitWait(3);
        data = serviceRequestsPage.validateServiceRequestPage();
        reqIds = serviceRequestsPage.getAllSrNumbersText();
        equal = reqIds.equals(data.get("srIds"));
        serviceRequestsPage.ValidateContainsData("SR IDs lists are exactly equal after refreshing the page", "true", String.valueOf(equal));
        serviceRequestsPage.validateNextButtonDisabledForSinglePage(serviceRequestsPage.serviceReqTableNxtEntryPagingInput, serviceRequestsPage.serviceReqTableNxtEntryRightArrow);
        explicitWait(3);

        leftMenu.clickOnSRIcon();
        explicitWait(5);
        data = serviceRequestsPage.validateServiceRequestPage();
        reqIds = serviceRequestsPage.getAllSrNumbersText();
        equal = reqIds.equals(data.get("srIds"));
        serviceRequestsPage.ValidateContainsData("SR IDs lists are exactly equal after refreshing the page", "true", String.valueOf(equal));
        serviceRequestsPage.clickSortButtonByIndex(1);
        List<String> ascenReqIds = serviceRequestsPage.getAllSrNumbersText();
        System.out.println("AscendSR Ids " + ascenReqIds);
        boolean notequal = ascenReqIds.equals(reqIds);
        serviceRequestsPage.ValidateContainsData("SR IDs lists are not equal after changing the sorting order", "true", String.valueOf(!notequal));

        leftMenu.clickOnSRIcon();
        explicitWait(5);
        data = serviceRequestsPage.validateServiceRequestPage();
        reqIds = serviceRequestsPage.getAllSrNumbersText();
        equal = reqIds.equals(data.get("srIds"));
        serviceRequestsPage.ValidateContainsData("SR IDs lists are exactly equal after refreshing the page", "true", String.valueOf(equal));
        explicitWait(3);
        serviceRequestsPage.click(serviceRequestsPage.completedTab, " Completed Tab ");
        explicitWait(3);
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        no = serviceRequestsPage.getFirstRowThirdColumnText();
        serviceRequestsPage.selectUnitNumber("Request Number", no);
        explicitWait(3);
        serviceReqTitleCount = serviceRequestsPage.serviceRequestCount.getText().trim();
        actualCount = serviceReqTitleCount.replaceAll("\\D+", "");
        serviceRequestsPage.ValidateContainsData("Service Requests title count", "1", actualCount);
        explicitWait(3);

        leftMenu.clickOnSRIcon();
        explicitWait(5);
        data = serviceRequestsPage.validateServiceRequestPage();
        reqIds = serviceRequestsPage.getAllSrNumbersText();
        equal = reqIds.equals(data.get("srIds"));
        serviceRequestsPage.ValidateContainsData("SR IDs lists are exactly equal after refreshing the page", "true", String.valueOf(equal));
        explicitWait(3);
        serviceRequestsPage.click(serviceRequestsPage.completedTab, " Compledted Tab ");
        explicitWait(3);
        data = serviceRequestsPage.validateServiceRequestPage();
        explicitWait(3);
        serviceRequestsPage.advanceFilterSearchCriteria("101");
        explicitWait(3);
        serviceReqTitleCount = serviceRequestsPage.serviceRequestCount.getText().trim();
        actualCount = serviceReqTitleCount.replaceAll("\\D+", "");
        countsMatch = data.get("totalTitleCount").equals(actualCount);
        serviceRequestsPage.ValidateContainsData("Title count and actual count should NOT match", "true", String.valueOf(!countsMatch));
        explicitWait(3);

        leftMenu.clickOnSRIcon();
        explicitWait(5);
        data = serviceRequestsPage.validateServiceRequestPage();
        reqIds = serviceRequestsPage.getAllSrNumbersText();
        equal = reqIds.equals(data.get("srIds"));
        serviceRequestsPage.ValidateContainsData("SR IDs lists are exactly equal after refreshing the page", "true", String.valueOf(equal));
        explicitWait(3);
        serviceRequestsPage.click(serviceRequestsPage.completedTab, " Compledted Tab ");
        explicitWait(3);
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        serviceRequestsPage.validateNextButtonDisabledForSinglePage(serviceRequestsPage.serviceReqTableNxtEntryPagingInput, serviceRequestsPage.serviceReqTableNxtEntryRightArrow);
        explicitWait(3);

        leftMenu.clickOnSRIcon();
        explicitWait(5);
        data = serviceRequestsPage.validateServiceRequestPage();
        reqIds = serviceRequestsPage.getAllSrNumbersText();
        equal = reqIds.equals(data.get("srIds"));
        serviceRequestsPage.ValidateContainsData("SR IDs lists are exactly equal after refreshing the page", "true", String.valueOf(equal));
        explicitWait(3);
        serviceRequestsPage.click(serviceRequestsPage.completedTab, " Compledted Tab ");
        explicitWait(3);
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        serviceRequestsPage.clickSortButtonByIndex(1);
        ascenReqIds = serviceRequestsPage.getAllSrNumbersText();
        System.out.println("AscendSR Ids " + ascenReqIds);
        notequal = ascenReqIds.equals(reqIds);
        serviceRequestsPage.ValidateContainsData("SR IDs lists are not equal after changing the sorting order", "true", String.valueOf(!notequal));
        explicitWait(3);

        leftMenu.clickOnSRIcon();
        explicitWait(5);
        data = serviceRequestsPage.validateServiceRequestPage();
        reqIds = serviceRequestsPage.getAllSrNumbersText();
        equal = reqIds.equals(data.get("srIds"));
        serviceRequestsPage.ValidateContainsData("SR IDs lists are exactly equal after refreshing the page", "true", String.valueOf(equal));
        serviceRequestsPage.click(serviceRequestsPage.completedTab, " Compledted Tab ");
        explicitWait(3);
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        serviceReqTitleCount = serviceRequestsPage.serviceRequestCount.getText().trim();
        actualCount = serviceReqTitleCount.replaceAll("\\D+", "");
        explicitWait(3);
        serviceRequestsPage.validateCompleteStatus("Canceled");
        explicitWait(3);
        String serviceReqTotalTitleCount = serviceRequestsPage.serviceRequestCount.getText().trim();
        String canceledCount = serviceReqTotalTitleCount.replaceAll("\\D+", "");
        countsMatch = canceledCount.equals(actualCount);
        serviceRequestsPage.ValidateContainsData("Title count and actual count should NOT match", "true", String.valueOf(!countsMatch));
        explicitWait(3);

        leftMenu.clickOnSRIcon();
        explicitWait(5);
        data = serviceRequestsPage.validateServiceRequestPage();
        reqIds = serviceRequestsPage.getAllSrNumbersText();
        equal = reqIds.equals(data.get("srIds"));
        serviceRequestsPage.ValidateContainsData("SR IDs lists are exactly equal after refreshing the page", "true", String.valueOf(equal));
        explicitWait(3);
        serviceRequestsPage.clickTimeWorked();
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        List<String> numbers = serviceRequestsPage.getAllSrNumbersText();
        System.out.println("Numbers " + numbers);
        serviceRequestsPage.clickSortButtonByIndex(2);
        List<String> descenReqIds = serviceRequestsPage.getAllSrNumbersText();
        System.out.println("DescendSR Ids " + descenReqIds);
        notequal = ascenReqIds.equals(reqIds);
        serviceRequestsPage.ValidateContainsData("Number are not equal after changing the sorting order", "true", String.valueOf(!notequal));

        leftMenu.clickOnSRIcon();
        explicitWait(5);
        data = serviceRequestsPage.validateServiceRequestPage();
        reqIds = serviceRequestsPage.getAllSrNumbersText();
        equal = reqIds.equals(data.get("srIds"));
        serviceRequestsPage.ValidateContainsData("SR IDs lists are exactly equal after refreshing the page", "true", String.valueOf(equal));

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1943166"})
    @Test(priority = 2, description = "[Centralized SR] Create Service Request assigned to Vacant Unit - PTE: \"Enter any time\" ")
    public void SR_1943166() throws Exception {

        AtuReports.setTestCaseId("1943166");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropAdam);
        explicitWait(4);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "Click on Service request button");
        explicitWait(3);
        serviceRequestsPage.selectProperty(propertyNameAdam);
        explicitWait(2);
        serviceRequestsPage.validateTypeDropDownDefaultValue(locationType);
        serviceRequestsPage.createAndValidateNewServiceRequestDependentFields(buildingNo1, bldgUnitNo103, "", "", serviceCategoryFloor, itemSubFloor, issueFloorOther, sourceEmail, problemBathroom, priorityEmergency, permissionEnterAnyTime);
        serviceRequestsPage.verifyToastMessage("Success; Service Request Created!");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        explicitWait(5);
        serviceRequestsPage.validateFields("SingleUnit");
        serviceRequestsPage.validateFieldLocationSectionValues(propertyNameAdam, generalTabLocationValue103, generalTabFloorPlan1);
        serviceRequestsPage.verifyRequestInformation(issueFloorOther, priorityEmergency, locationType, serviceCategoryFloor, itemSubFloor, "", permissionEnterAnyTime, inprogStatus);
        serviceRequestsPage.clickActivityTab();
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063857"})
    @Test(priority = 2, description = "[SR Basic Find] Search for service requests by \"Request number\"")
    public void SR_1063857() throws Exception {

        AtuReports.setTestCaseId("1063857");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        explicitWait(4);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        leftMenu.clickOnSRIcon();
        explicitWait(3);

        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        List<String> srNumbersBeforeFilter = serviceRequestsPage.getAllSrNumbersText();

        serviceRequestsPage.selectUnitNumber("Find By Request Number", "srsr88sr");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Active Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Active Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Request Number", "22");
        List<String> srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        boolean equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 2 digits in the Find by Request Filer in Active Tab","true", String.valueOf(equal));
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Request Number", "123");
        srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        serviceRequestsPage.validateSrNumbersContain(srNumbersAfterFilter,"123");
        equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is modified after entering 3 digits in the Find by Request Filer in Active Tab","true", String.valueOf(!equal));
        explicitWait(2);
        serviceRequestsPage.refresh();
        explicitWait(4);
        String srNo = serviceRequestsPage.getSrNumber();
        serviceRequestsPage.selectUnitNumber("Find By Request Number",srNo);
        String srNo1 = serviceRequestsPage.getSrNumber();
        boolean serviceRequestNoEqual = srNo.equals(srNo1);
        serviceRequestsPage.ValidateContainsData("Verify SR number is same after entering the correct SR number in the Find by Request Filer in Active Tab","true", String.valueOf(serviceRequestNoEqual));
        serviceRequestsPage.ValidateData("Verify that Service count is displaying ", serviceRequestsPage.noItemsTxt.getText().trim(), "1 Service Request");

        explicitWait(4);
        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        srNumbersBeforeFilter = serviceRequestsPage.getAllSrNumbersText();
        System.out.println(srNumbersBeforeFilter);

        serviceRequestsPage.selectUnitNumber("Find By Request Number", "srsr88sr");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Completed Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Completed Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(5);

        serviceRequestsPage.selectUnitNumber("Find By Request Number", "22");
        srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 2 digits in the Find by Request Filer in Completed Tab","true", String.valueOf(equal));
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Request Number", "123");
        srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        serviceRequestsPage.validateSrNumbersContain(srNumbersAfterFilter,"123");
        equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is modified after entering 3 digits in the Find by Request Filer in Completed Tab","true", String.valueOf(!equal));
        explicitWait(4);
        serviceRequestsPage.refresh();
        explicitWait(3);
        srNo = serviceRequestsPage.getSrNumber();
        serviceRequestsPage.selectUnitNumber("Find By Request Number",srNo);
        srNo1 = serviceRequestsPage.getSrNumber();
        serviceRequestNoEqual = srNo.equals(srNo1);
        serviceRequestsPage.ValidateContainsData("Verify SR number is same after entering the correct SR number in the Find by Request Filer in Completed Tab","true", String.valueOf(serviceRequestNoEqual));
        serviceRequestsPage.ValidateData("Verify that Service count is displaying Completed Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "1 Service Request");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063858"})
    @Test(priority = 2, description = "[SR Basic Find] Search for service requests by \"Technician\"")
    public void SR_1063858() throws Exception {

        AtuReports.setTestCaseId("1063858");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        explicitWait(4);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        leftMenu.clickOnSRIcon();
        explicitWait(3);
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        serviceRequestsPage.selectUnitNumber("Find By Technician","abc123");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Active Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Active Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Technician",AssignedTechniciandsd);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(10,"Assigned to",AssignedTechniciandsd);

        serviceRequestsPage.clickCompleted();
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        serviceRequestsPage.selectUnitNumber("Find By Technician","abc123");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Completed Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Completed Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(3);
        serviceRequestsPage.selectUnitNumber("Find By Technician",AssignedTechniciandsd);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(9,"Assigned to",AssignedTechniciandsd);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063859"})
    @Test(priority = 2, description = "[SR Basic Find] Search for service requests by \"Priority\"")
    public void SR_1063859() throws Exception {

        AtuReports.setTestCaseId("1063859");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        explicitWait(4);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        leftMenu.clickOnSRIcon();
        explicitWait(3);
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "Click on new Service request button");
        explicitWait(3);
        serviceRequestsPage.jsScroll(serviceRequestsPage.priorityDropDown);


        boolean found = serviceRequestsPage.validatePriorityNotPresent(serviceRequestsPage.priorityDropDownOptions, "2 - Overtime approved");
        explicitWait(3);
        serviceRequestsPage.cancelBtn.click();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Priority","230");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Active Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Active Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Priority","3 -");
        serviceRequestsPage.moveToElement(serviceRequestsPage.serviceRequestPagePriorityHeader);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(12,"Priority","3 - High");
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Priority","High");
        serviceRequestsPage.moveToElement(serviceRequestsPage.serviceRequestPagePriorityHeader);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(12,"Priority","3 - High");
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Priority","2 -");
        serviceRequestsPage.moveToElement(serviceRequestsPage.serviceRequestPagePriorityHeader);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(12,"Priority","2 - Overtime approved");
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Priority","Overtime");
        serviceRequestsPage.moveToElement(serviceRequestsPage.serviceRequestPagePriorityHeader);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(12,"Priority","2 - Overtime approved");
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Priority","Overtime approved");
        serviceRequestsPage.moveToElement(serviceRequestsPage.serviceRequestPagePriorityHeader);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(12,"Priority","2 - Overtime approved");
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.clickCompleted();
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        serviceRequestsPage.selectUnitNumber("Find By Priority","230");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Completed Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Completed Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Priority","3 -");
        serviceRequestsPage.moveToElement(serviceRequestsPage.serviceRequestPagePriorityHeader);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(11,"Priority","3 - High");
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Priority","High");
        serviceRequestsPage.moveToElement(serviceRequestsPage.serviceRequestPagePriorityHeader);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(11,"Priority","3 - High");
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Priority","2 -");
        serviceRequestsPage.moveToElement(serviceRequestsPage.serviceRequestPagePriorityHeader);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(11,"Priority","2 - Overtime approved");
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Priority","Overtime");
        serviceRequestsPage.moveToElement(serviceRequestsPage.serviceRequestPagePriorityHeader);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(11,"Priority","2 - Overtime approved");
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Priority","Overtime approved");
        serviceRequestsPage.moveToElement(serviceRequestsPage.serviceRequestPagePriorityHeader);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(11,"Priority","2 - Overtime approved");
    }


    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063861"})
    @Test(priority = 2, description = "[SR Basic Find] Search for service requests by \"Resident name\"")
    public void SR_1063861() throws Exception {

        AtuReports.setTestCaseId("1063861");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        explicitWait(4);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        leftMenu.clickOnSRIcon();
        explicitWait(3);
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        serviceRequestsPage.selectUnitNumber("Find By Resident Name","asjaksjkkss");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Active Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Active Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Resident Name",residentFirstNameMitch);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(6,"Requestor",residentFullNameMitch);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Resident Name",residentMiddleName);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(6,"Requestor",residentFullNameMitch);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Resident Name",residentLastName);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(6,"Requestor",residentFullNameMitch);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Resident Name",residentFullNameMitch);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(6,"Requestor",residentFullNameMitch);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.clickCompleted();
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        serviceRequestsPage.selectUnitNumber("Find By Resident Name","asjaksjkkss");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Completed Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Completed Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Resident Name",residentFirstNameMitch);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(5,"Requestor",residentFullNameMitch);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Resident Name",residentMiddleName);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(5,"Requestor",residentFullNameMitch);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Resident Name",residentLastName);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(5,"Requestor",residentFullNameMitch);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Resident Name",residentFullNameMitch);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(5,"Requestor",residentFullNameMitch);
        serviceRequestsPage.refresh();
        explicitWait(3);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1063862"})
    @Test(priority = 2, description = "[SR Basic Find] Search for service requests by \"Submitter\"")
    public void SR_1063862() throws Exception {

        AtuReports.setTestCaseId("1063862");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        explicitWait(4);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        leftMenu.clickOnSRIcon();
        explicitWait(3);
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        serviceRequestsPage.selectUnitNumber("Find By Submitter", "asjaksjkkss");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Active Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Active Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Submitter",userNameAut);
        serviceRequestsPage.verifyValuesInUnitDetails(1,userNameAut);

        serviceRequestsPage.clickCompleted();
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        serviceRequestsPage.selectUnitNumber("Find By Submitter", "asjaksjkkss");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Completed Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Completed Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Submitter",userNameAut);
        serviceRequestsPage.verifyValuesInUnitDetails(1,userNameAut);
    }
    @AzureTestCaseId(productName="SpendAndAccounting",testCaseIds = {"907745"})
    @Test(priority = 2, description = "Time worked on Completed Service Request - Verify time worked functionality when user is assigned to \"Edit closed WO\"")
    public void SR_907745() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("907745");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        MakeReadyBoardPage makeReadyBoardPage = getPageFactory().getPageObject(MakeReadyBoardPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyNameAdam);
        explicitWait(5);
        leftMenu.clickAndSwitchToLeftMenu("Service Requests");
        serviceRequestsPage.createServiceRequestCommonArea("Common area", "N", "Clubhouse", "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "Email", "Y", "");
        serviceRequestsPage.clickToast();
        String SRnum = serviceRequestsPage.requestNumber();
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.selectUnitNumber("Request Number", SRnum);
        serviceRequestsPage.clickUnit();
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group,"Any technician");
        serviceRequestsPage.addTimeWork("Service action *","Re-leveled foundation");
        serviceRequestsPage.addTimeWorkSelectTechnician(technicianName);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.populateDataAddTimeWork("No");
        serviceRequestsPage.validateTimeWorkedGrid(technicianName);
        makeReadyBoardPage.click(makeReadyBoardPage.overFlowActiveTaskIcon,"clicked three dots");
        serviceRequestsPage.selectAction("View");
        explicitWait(3);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1892527","1894546"})
    @Test(priority = 2, description = "[Centralized SR] Filter the Service Requests > Active Tab to My Requests")
    public void SR_1892527() throws Exception {

        AtuReports.setTestCaseId("1892527");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameAdam,propertyName);
        explicitWait(4);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        leftMenu.clickOnSRIcon();
        explicitWait(3);
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        serviceRequestsPage.validateCompleteStatus("My Requests");
        explicitWait(3);
        serviceRequestsPage.click(serviceRequestsPage.completedStatusDropDown, "Click on the dropDown");
        serviceRequestsPage.ValidateContainsData("Verify the Value", serviceRequestsPage.requestDropDown.getText(), "My Requests");
        serviceRequestsPage.validateDynamicTable("10", "David Johnson");
        explicitWait(3);

        serviceRequestsPage.refresh();
        explicitWait(3);
        serviceRequestsPage.validateCompleteStatus("Overdue Requests");
        explicitWait(3);
        serviceRequestsPage.click(serviceRequestsPage.completedStatusDropDown, "Click on the dropDown");
        serviceRequestsPage.ValidateContainsData("Verify the Value", serviceRequestsPage.requestDropDown.getText(), "Overdue Requests");
        serviceRequestsPage.selectMaxRowsPerPage("//app-root//app-service-requests//raul-paging-bar//select");
        serviceRequestsPage.validateDueDate();


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1894473","1892528","1894474"})
    @Test(priority = 2, description = "[Centralized SR] Filter the Service Request > Completed Tab to Completed this month")
    public void SR_1894473() throws Exception {

        AtuReports.setTestCaseId("1894473");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameAdam, propertyName);
        explicitWait(4);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        leftMenu.clickOnSRIcon();
        explicitWait(3);
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        serviceRequestsPage.clickCompleted();
        explicitWait(5);
        String expectedDefaultTxt = "Completed This Month";
        serviceRequestsPage.clickCompleted();
        String actualDefaultTxt = serviceRequestsPage.completedStatusDropDownDefaultTxt.getText();
        boolean bothSame = expectedDefaultTxt.equals(actualDefaultTxt);
        serviceRequestsPage.ValidateContainsData("Default Completed Tab status drop down is " + expectedDefaultTxt + "", "true", String.valueOf(bothSame));
        serviceRequestsPage.validateCompletedTabDropDownValues(serviceRequestsPage.completedStatusDropDown,serviceRequestsPage.completedStatusDropDownOptions);

        //Completed This Month
        try {
            serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        } catch (Exception e) {
            serviceRequestsPage.validateCompletedDateColumnValue(4, "Completed Date", "Completed This Month");
        }

        //Completed Past 7 days
        serviceRequestsPage.validateCompleteStatus("Completed Past 7 Days");
        explicitWait(3);
        try {
            serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        } catch (Exception e) {
            serviceRequestsPage.validateCompletedDateColumnValue(4, "Completed Date", "Completed Past 7 Days");
        }

        //Canceled Past 7 days
        serviceRequestsPage.validateCompleteStatus("Canceled Past 7 Days");
        explicitWait(3);
        try {
            serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        } catch (Exception e) {
            serviceRequestsPage.validateStatusColumnValue(14);
        }

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1892587"})
    @Test(priority = 2, description = "[Centralized SR] [Basic Find] Search Service Request using Find by Request Number")
    public void SR_1892587() throws Exception {

        AtuReports.setTestCaseId("1892587");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameAdam, propertyName);
        explicitWait(4);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        leftMenu.clickOnSRIcon();
        explicitWait(3);

        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        List<String> srNumbersBeforeFilter = serviceRequestsPage.getAllSrNumbersText();
        String srNo = serviceRequestsPage.getSrNumber();

        serviceRequestsPage.selectUnitNumber("Find By Request Number", "srsr88sr");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Active Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Active Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Request Number", "22");
        explicitWait(2);
        List<String> srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        boolean equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 2 digits in the Find by Request Filter in Active Tab","true", String.valueOf(equal));
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Request Number",srNo);
        String srNo1 = serviceRequestsPage.getSrNumber();
        boolean serviceRequestNoEqual = srNo.equals(srNo1);
        serviceRequestsPage.ValidateContainsData("Verify SR number is same after entering the correct SR number in the Find by Request Filer in Active Tab","true", String.valueOf(serviceRequestNoEqual));
        serviceRequestsPage.ValidateData("Verify that Service count is displaying ", serviceRequestsPage.noItemsTxt.getText().trim(), "1 Service Request");

        serviceRequestsPage.searchBox.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        explicitWait(3);
        srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 2 digits in the Find by Request Filter in Active Tab","true", String.valueOf(equal));
        explicitWait(3);

        explicitWait(4);
        serviceRequestsPage.clickCompletedTab();
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        srNumbersBeforeFilter = serviceRequestsPage.getAllSrNumbersText();
        System.out.println(srNumbersBeforeFilter);
        srNo = serviceRequestsPage.getSrNumber();

        serviceRequestsPage.selectUnitNumber("Find By Request Number", "srsr88sr");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Completed Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Completed Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(5);

        serviceRequestsPage.selectUnitNumber("Find By Request Number", "22");
        explicitWait(2);
        srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 2 digits in the Find by Request Filer in Completed Tab","true", String.valueOf(equal));
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Request Number",srNo);
        srNo1 = serviceRequestsPage.getSrNumber();
        serviceRequestNoEqual = srNo.equals(srNo1);
        serviceRequestsPage.ValidateContainsData("Verify SR number is same after entering the correct SR number in the Find by Request Filer in Completed Tab","true", String.valueOf(serviceRequestNoEqual));
        serviceRequestsPage.ValidateData("Verify that Service count is displaying Completed Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "1 Service Request");

        serviceRequestsPage.searchBox.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        explicitWait(3);
        srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 2 digits in the Find by Request Filer in Completed Tab","true", String.valueOf(equal));
        explicitWait(3);

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1892588"})
    @Test(priority = 2, description = "[SR Basic Find] Search for service requests by \"Technician\"")
    public void SR_1892588() throws Exception {

        AtuReports.setTestCaseId("1892588");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameAdam, propertyName);
        explicitWait(4);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        leftMenu.clickOnSRIcon();
        explicitWait(3);

        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        List<String> srNumbersBeforeFilter = serviceRequestsPage.getAllSrNumbersText();

        serviceRequestsPage.selectUnitNumber("Find By Technician","abc123");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Active Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Active Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Technician", "Te");
        List<String> srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        boolean equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 2 digits in the Find by Technician Filter in Active Tab","true", String.valueOf(equal));
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Technician",AssignedTechnicianTest);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(11,"Assigned to",AssignedTechnicianTest);

        serviceRequestsPage.searchBox.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        explicitWait(3);
        srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 2 digits in the Find by Technician Filter in Active Tab","true", String.valueOf(equal));
        explicitWait(3);

        serviceRequestsPage.clickCompleted();
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        srNumbersBeforeFilter = serviceRequestsPage.getAllSrNumbersText();

        serviceRequestsPage.selectUnitNumber("Find By Technician","abc123");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Completed Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Completed Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Technician", "Te");
        srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 2 digits in the Find by Technician Filter in Completed Tab","true", String.valueOf(equal));
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Technician",AssignedTechnicianTest);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(10,"Assigned to",AssignedTechnicianTest);

        serviceRequestsPage.searchBox.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        explicitWait(3);
        srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 2 digits in the Find by Technician Filter in Completed Tab","true", String.valueOf(equal));
        explicitWait(3);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1892592"})
    @Test(priority = 2, description = "[Centralized SR] [Basic Find] Search Service Request using Find by Resident Name")
    public void SR_1892592() throws Exception {

        AtuReports.setTestCaseId("1892592");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameAdam, propertyName);
        explicitWait(4);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        leftMenu.clickOnSRIcon();
        explicitWait(3);
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        List<String> srNumbersBeforeFilter = serviceRequestsPage.getAllSrNumbersText();

        serviceRequestsPage.selectUnitNumber("Find By Resident Name","asjaksjkkss");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Active Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Active Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(5);

        serviceRequestsPage.selectUnitNumber("Find By Resident Name", "Te");
        explicitWait(5);
        List<String> srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        boolean equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 2 digits in the Find By Resident Name Filer in Active Tab","true", String.valueOf(equal));
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Resident Name",residentFirstNameChris);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(7,"Requestor",residentFirstAndLastNameChris);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Resident Name",residentLastNameGillis);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(7,"Requestor",residentFirstAndLastNameChris);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Resident Name",residentFirstAndLastNameChris);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(7,"Requestor",residentFirstAndLastNameChris);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Resident Name",residentLastAndFirstNameGillis);
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        explicitWait(2);
        serviceRequestsPage.searchBox.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        explicitWait(3);
        srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 2 digits in the Find by Resident Name Filter in Active Tab","true", String.valueOf(equal));
        explicitWait(3);

        serviceRequestsPage.clickCompleted();
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        srNumbersBeforeFilter = serviceRequestsPage.getAllSrNumbersText();

        serviceRequestsPage.selectUnitNumber("Find By Resident Name","asjaksjkkss");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Completed Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Completed Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(5);

        serviceRequestsPage.selectUnitNumber("Find By Resident Name", "Te");
        explicitWait(5);
        srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 2 digits in the Find By Resident Name Filer in Active Tab","true", String.valueOf(equal));
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Resident Name",residentFirstNameChris);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(6,"Requestor",residentFirstAndLastNameChris);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Resident Name",residentLastNameGillis);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(6,"Requestor",residentFirstAndLastNameChris);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Resident Name",residentFirstAndLastNameChris);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(6,"Requestor",residentFirstAndLastNameChris);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Resident Name",residentLastAndFirstNameGillis);
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        explicitWait(2);
        serviceRequestsPage.searchBox.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        explicitWait(3);
        srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 2 digits in the Find by Resident Name Filter in Completed Tab","true", String.valueOf(equal));
        explicitWait(3);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1892593"})
    @Test(priority = 2, description = "[Centralized SR] [Basic Find] Search Service Request using Find by Submitter")
    public void SR_1892593() throws Exception {

        AtuReports.setTestCaseId("1892593");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameAdam, propertyName);
        explicitWait(4);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        leftMenu.clickOnSRIcon();
        explicitWait(3);
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        List<String> srNumbersBeforeFilter = serviceRequestsPage.getAllSrNumbersText();

        serviceRequestsPage.selectUnitNumber("Find By Submitter", "asjaksjkkss");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Active Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Active Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(5);

        serviceRequestsPage.selectUnitNumber("Find By Submitter", "Te");
        explicitWait(5);
        List<String> srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        boolean equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 2 digits in the Find By Submitter Filter in Active Tab","true", String.valueOf(equal));
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Submitter",userNameAut);
        serviceRequestsPage.verifyValuesInUnitDetails(1,userNameAut);

        serviceRequestsPage.searchBox.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        explicitWait(3);
        srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 2 digits in the Find By Submitter Filter in Active Tab","true", String.valueOf(equal));
        explicitWait(3);

        serviceRequestsPage.clickCompleted();
        explicitWait(2);
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        srNumbersBeforeFilter = serviceRequestsPage.getAllSrNumbersText();

        serviceRequestsPage.selectUnitNumber("Find By Submitter", "asjaksjkkss");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Completed Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Completed Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(5);

        serviceRequestsPage.selectUnitNumber("Find By Submitter", "Te");
        explicitWait(5);
        srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
       equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 2 digits in the Find By Submitter Filter in Active Tab","true", String.valueOf(equal));
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Submitter",userNameAut);
        serviceRequestsPage.verifyValuesInUnitDetails(1,userNameAut);

        serviceRequestsPage.searchBox.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        explicitWait(3);
        srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 2 digits in the Find By Submitter Filter in Completed Tab","true", String.valueOf(equal));
        explicitWait(3);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1892511"})
    @Test(priority = 1, description = "[Centralized SR] Create Service Request - Source Field is a required field")
    public void SR_1892511() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1892511");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameCooper, propertyName);
        explicitWait(4);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "Click on Service request button");
        explicitWait(3);
        serviceRequestsPage. selectProperty(propertyNameCooper);
        explicitWait(2);
        serviceRequestsPage.validateTypeDropDownDefaultValue(locationType);
        serviceRequestsPage.PropertyNameValidation(propertyNameCooper);
        explicitWait(5);
        serviceRequestsPage.createAndValidateNewServiceRequestDependentFields(CooperStationBuildingNo02, CooperStationUnitNo02, "(888) 960-6960", "mattcallender3@gmail.com", serviceCategoryFloor, itemSubFloor, issueFloorOther,problemBathroom, "",  priorityRoutine, permissionEnterByAppointment);
        serviceRequestsPage.SelectSoucreField(sourceEmail);
        serviceRequestsPage.jsClick(serviceRequestsPage.serviceRequestSubmittedButton,"");
        serviceRequestsPage.verifyToastMessage("Success; Service Request Created!");
        serviceRequestsPage.clickToast();
        String srNumber = serviceRequestsPage.requestNumber();
        serviceRequestsPage.click(serviceRequestsPage.srRequestDetailbreadcrumb,"");
        serviceRequestsPage.selectUnitNumber("Find By Request Number",srNumber);
        serviceRequestsPage.ValidateData("Validate the Column Number data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Number",srNumber)));
        serviceRequestsPage.ValidateData("Validate the Column Property column data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Property",propertyNameCooper)));
        serviceRequestsPage.ValidateData("Validate the Column Location data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Location","2-25")));
        serviceRequestsPage.ValidateData("Validate the Column Created Date data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Created Date",LocalDate.now().format(DateTimeFormatter.ofPattern(prodDtFormat)))));
        serviceRequestsPage.ValidateData("Validate the Column Due date data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Due date",LocalDate.now().plusDays(21).format(DateTimeFormatter.ofPattern(prodDtFormat)))));
        serviceRequestsPage.ValidateData("Validate the Column Days Open data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Days Open","0")));
        serviceRequestsPage.ValidateData("Validate the Column Requestor data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Requestor","Mathew Cal")));
        serviceRequestsPage.ValidateData("Validate the Column Location of problem data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Location of problem",problemBathroom)));
        serviceRequestsPage.ValidateData("Validate the Column Service Category data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Service Category",serviceCategoryFloor)));
        serviceRequestsPage.ValidateData("Validate the Column Issue data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Issue",issueFloorOther)));
        serviceRequestsPage.ValidateData("Validate the Column Priority data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Priority",priorityRoutine)));
        serviceRequestsPage.ValidateData("Validate the Column Status data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Status","In progress")));
        serviceRequestsPage.ValidateData("Validate the Column Photos data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Photos","N")));
        serviceRequestsPage.ValidateData("Validate the Column Printed data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Printed","N")));
        serviceRequestsPage.ValidateData("Validate the Column Source data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Source","Email")));
        serviceRequestsPage.ValidateData("Validate the Column Creating System data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Creating System","RP Facilities")));

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1942806"})
    @Test(priority = 1, description = "[Centralized SR] Create Service Request - Submit and Add another")
    public void SR_1942806() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("1942806");
        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameCooper, propertyName);
        explicitWait(4);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        leftMenu.clickOnSRIcon();
        serviceRequestsPage.click(serviceRequestsPage.newServiceRequestButton, "Click on Service request button");
        explicitWait(3);
        serviceRequestsPage. selectProperty(propertyNameCooper);
        explicitWait(2);
        serviceRequestsPage.validateTypeDropDownDefaultValue(locationType);
        serviceRequestsPage.PropertyNameValidation(propertyNameCooper);
        explicitWait(5);
        serviceRequestsPage.createAndValidateNewServiceRequestDependentFields(CooperStationBuildingNo02, CooperStationUnitNo02, "(888) 960-6960", "mattcallender3@gmail.com", serviceCategoryFloor, itemSubFloor, issueFloorOther,problemBathroom, "",  priorityRoutine, permissionEnterByAppointment);
        serviceRequestsPage.SelectSoucreField(sourceEmail);
        explicitWait(2);
        serviceRequestsPage.click(serviceRequestsPage.srRequestSubmitandAddAnother, "");
        serviceRequestsPage.verifyToastMessage("Success; Service Request Created!");
        explicitWait(3);
        serviceRequestsPage.AddRelatedRequestMultipleProp(serviceCategoryFloor, itemSubFloor, issueFloorOther, priorityRoutine, "");
        serviceRequestsPage.scrollToBottomOfPage();
        String SrID= serviceRequestsPage.addRelatedRequestSRId.getText();
        serviceRequestsPage.click(serviceRequestsPage.addRelatedRequestSubmitandAddAnother, "");
        serviceRequestsPage.verifyToastMessage("Related request added!");
        explicitWait(2);
        serviceRequestsPage.AddRelatedRequestMultipleProp(serviceCategoryFloor, itemSubFloor, issueFloorOther, priorityRoutine, "");
        serviceRequestsPage.click(serviceRequestsPage.addRelatedRequestSubmit, "");
        serviceRequestsPage.verifyToastMessage("Related request added!");
        serviceRequestsPage.selectUnitNumber("Find By Request Number",SrID);
        serviceRequestsPage.ValidateData("Validate the Column Number data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Number",SrID)));
        serviceRequestsPage.ValidateData("Validate the Column Property column data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Property",propertyNameCooper)));
        serviceRequestsPage.ValidateData("Validate the Column Location data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Location","2-25")));
        serviceRequestsPage.ValidateData("Validate the Column Created Date data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Created Date",LocalDate.now().format(DateTimeFormatter.ofPattern(prodDtFormat)))));
        serviceRequestsPage.ValidateData("Validate the Column Due date data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Due date",LocalDate.now().plusDays(21).format(DateTimeFormatter.ofPattern(prodDtFormat)))));
        serviceRequestsPage.ValidateData("Validate the Column Days Open data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Days Open","0")));
        serviceRequestsPage.ValidateData("Validate the Column Requestor data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Requestor","Mathew Cal")));
        serviceRequestsPage.ValidateData("Validate the Column Location of problem data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Location of problem",problemBathroom)));
        serviceRequestsPage.ValidateData("Validate the Column Service Category data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Service Category",serviceCategoryFloor)));
        serviceRequestsPage.ValidateData("Validate the Column Issue data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Issue",issueFloorOther)));
        serviceRequestsPage.ValidateData("Validate the Column Priority data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Priority",priorityRoutine)));
        serviceRequestsPage.ValidateData("Validate the Column Status data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Status","In progress")));
        serviceRequestsPage.ValidateData("Validate the Column Photos data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Photos","N")));
        serviceRequestsPage.ValidateData("Validate the Column Printed data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Printed","N")));
        serviceRequestsPage.ValidateData("Validate the Column Source data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Source","Email")));
        serviceRequestsPage.ValidateData("Validate the Column Creating System data","true",String.valueOf(serviceRequestsPage.ValidateTableData("Creating System","RP Facilities")));


    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"2685971","2685972"})
    @Test(priority = 1, description = "[CentralizedSR] Bill the time worked to the resident - Details Page > Time worked tab > Add time")
    public void SR_2685971() throws InterruptedException, ParseException {
        AtuReports.setTestCaseId("2685971");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectPropertyFromMultipleProperties(centralPropAdam);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        leftMenu.clickAndSwitchToLeftMenu("Service Requests");

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        serviceRequestsPage.createFacCentralServiceRequest(propertyNameAdam, buildingNo1, bldgUnitNo106, "Bathroom", "Flooring", "Sub floor", "Floor-other problem", "5 - Low", "", "");
        serviceRequestsPage.clickToast();
        String no = serviceRequestsPage.requestNumber();
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.clickAddTimeLink();
        serviceRequestsPage.addTimeWork(group, "Maint tech 2");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.addNotesToTimeWork();
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.ClickLaborStandards();

        serviceRequestsPage.ValidateLaborStandards("Name of work group");
        serviceRequestsPage.ValidateLaborStandards("Regular hourly labor rate");
        serviceRequestsPage.ValidateLaborStandards("On call hourly labor rate");
        serviceRequestsPage.ValidateLaborStandards("External contractor");
        serviceRequestsPage.ValidateLaborStandards("Bill charge to resident");
        serviceRequestsPage.ValidateLaborStandards("Charge to resident");
        serviceRequestsPage.sendKeys(serviceRequestsPage.hoursEditText, "1", "");
        serviceRequestsPage.sendKeys(serviceRequestsPage.minutesEditText, "0", "");
        explicitWait(5);
        String time = serviceRequestsPage.useActualdtTimeWorkedTxt.getDomProperty("value");
        serviceRequestsPage.ValidateData("Verified the Time worked field is prepoulated after selecting time", "true", String.valueOf(!time.isEmpty()));
        System.out.println("Time worked text is: " + time);
        String cost = serviceRequestsPage.useActualdtLabourTxt.getDomProperty("value");
        serviceRequestsPage.ValidateData("Verified the labor cost is prepoulated after selecting time", "true", String.valueOf(!cost.isEmpty()));
        System.out.println("Cost text is: " + cost);
        serviceRequestsPage.billBack("120");
        serviceRequestsPage.scrollDown();
        serviceRequestsPage.jsClick(serviceRequestsPage.submittedEditButton, "click on Submit button");
        explicitWait(5);
        serviceRequestsPage.ValidateContainsData("Validate the Bill back amount KPI", "$120.00", serviceRequestsPage.timeWrkTabBillBackKPI.getText());
        serviceRequestsPage.validateTimeWorkedDetails(techSmith, "$10.00", "1 hour 0 min", "1:00 hours", "No", "Repaired loose flooring", "$120.00", "$10.00");

        serviceRequestsPage.scrollToTopOfPage();
        explicitWait(2);
        serviceRequestsPage.click(serviceRequestsPage.srCheckListTab," SR checklist tab");
        explicitWait(2);
        serviceRequestsPage.click(serviceRequestsPage.srCheckListTabCheckListExpandBtn," SR checklist expand button");
        explicitWait(2);
        serviceRequestsPage.clickSRChecklistRadioBtns();
        serviceRequestsPage.click(serviceRequestsPage.tabGeneral, " general tab");
        explicitWait(2);
        serviceRequestsPage.verifyRequest("Complete Request");
        explicitWait(5);
        serviceRequestsPage.click(serviceRequestsPage.addLnk, "");
        explicitWait(2);
        serviceRequestsPage.addTimeWork(group, "Maint tech 2");
        serviceRequestsPage.addTimeWork("Service action *", "Repaired loose flooring");
        serviceRequestsPage.addTimeWorkSelectTechnician(techSmith);
        serviceRequestsPage.validateValuesTimeWorkTab("Service category *");
        serviceRequestsPage.validateValuesTimeWorkTab("Service item *");
        serviceRequestsPage.scrollToTopOfPage();
        serviceRequestsPage.ClickLaborStandards();

        serviceRequestsPage.ValidateLaborStandards("Name of work group");
        serviceRequestsPage.ValidateLaborStandards("Regular hourly labor rate");
        serviceRequestsPage.ValidateLaborStandards("On call hourly labor rate");
        serviceRequestsPage.ValidateLaborStandards("External contractor");
        serviceRequestsPage.ValidateLaborStandards("Bill charge to resident");
        serviceRequestsPage.ValidateLaborStandards("Charge to resident");

        serviceRequestsPage.sendKeys(serviceRequestsPage.addTimeNotesText, "Auto", "");
        serviceRequestsPage.sendKeys(serviceRequestsPage.hoursEditText, "2", "");
        serviceRequestsPage.sendKeys(serviceRequestsPage.minutesEditText, "0", "");
        serviceRequestsPage.billBack("120");
        serviceRequestsPage.scrollDown();
        serviceRequestsPage.jsClick(serviceRequestsPage.submittedEditButton, "click on Submit button");
        explicitWait(3);
        serviceRequestsPage.click(serviceRequestsPage.completeSRCancelBtn, "Click on complete SR Canel button");
        explicitWait(3);
        serviceRequestsPage.clickTimeWorkedTab();
        serviceRequestsPage.ValidateContainsData("Validate the Bill back amount KPI", "$240.00", serviceRequestsPage.timeWrkTabBillBackKPI.getText());
        serviceRequestsPage.timeWrkTabTimeWorkedHeaderSortBtn.click();
        serviceRequestsPage.validateTimeWorkedDetails(techSmith, "$30.00", "3 hours 0 min", "2:00 hours", "No", "Repaired loose flooring", "$120.00", "$20.00");
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1892584"})
    @Test(priority = 2, description = "[Centralized SR] [Basic Find] Search Service Request using Find by Unit Number - Building On")
    public void SR_1892584() throws InterruptedException {
        AtuReports.setTestCaseId("1892584");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameAdam, propertyNameGarden);
        explicitWait(4);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        leftMenu.clickOnSRIcon();
        explicitWait(3);
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        List<String> srNumbersBeforeFilter = serviceRequestsPage.getAllSrNumbersText();
        explicitWait(2);

        serviceRequestsPage.selectUnitNumber("Find By Unit Number", "@#@");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Active Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Active Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(5);

        serviceRequestsPage.selectUnitNumber("Find By Unit Number", "10101");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Active Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Active Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(5);

        serviceRequestsPage.selectUnitNumber("Find By Unit Number", "1");
        explicitWait(2);
        List<String> srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        boolean equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 1 digit in the Find By unit Filter in Active Tab","true", String.valueOf(equal));
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Unit Number", "1-101");
        explicitWait(2);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(3,"Location",locationValue101);

        serviceRequestsPage.selectUnitNumber("Find By Unit Number", "201");
        explicitWait(2);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(3,"Location",locationValue201);


        serviceRequestsPage.selectUnitNumber("Find By Unit Number", "1-");
        explicitWait(2);
        List<String> expectedLocations = serviceRequestsPage.getAllSrLocationValues();
        serviceRequestsPage.validateSrLocationsAgainstTable(3, expectedLocations, "1-", "Location");

        serviceRequestsPage.clickCompleted();
        explicitWait(2);
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        srNumbersBeforeFilter = serviceRequestsPage.getAllSrNumbersText();

        serviceRequestsPage.selectUnitNumber("Find By Unit Number", "@#@");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Completed Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Completed Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(5);

        serviceRequestsPage.selectUnitNumber("Find By Unit Number", "10101");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Completed Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Completed Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(5);

        serviceRequestsPage.selectUnitNumber("Find By Unit Number", "1");
        explicitWait(2);
        srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 1 digit in the Find By unit Filter in Completed Tab","true", String.valueOf(equal));
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Unit Number", "101");
        explicitWait(2);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(3,"Location",locationValue101);

        serviceRequestsPage.selectUnitNumber("Find By Unit Number", "2-201");
        explicitWait(2);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(3,"Location",locationValue201);

        serviceRequestsPage.selectUnitNumber("Find By Unit Number", "1-");
        explicitWait(2);
        expectedLocations = serviceRequestsPage.getAllSrLocationValues();
        serviceRequestsPage.validateSrLocationsAgainstTable(3, expectedLocations, "1-", "Location");

    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1892585"})
    @Test(priority = 2, description = "[Centralized SR] [Basic Find] Search Service Request using Find by Unit Number - Building Off")
    public void SR_1892585() throws InterruptedException {
        AtuReports.setTestCaseId("1892585");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow("Facilities");

        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameGarden, propertyName);
        explicitWait(4);

        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);

        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        leftMenu.clickOnSRIcon();
        explicitWait(3);
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        List<String> srNumbersBeforeFilter = serviceRequestsPage.getAllSrNumbersText();
        explicitWait(2);

        serviceRequestsPage.selectUnitNumber("Find By Unit Number", "@#@");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Active Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Active Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(5);

        serviceRequestsPage.selectUnitNumber("Find By Unit Number", "10101");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Active Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Active Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(5);


        serviceRequestsPage.selectUnitNumber("Find By Unit Number", "1");
        explicitWait(2);
        List<String> srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        boolean equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 1 digit in the Find By unit Filter in Active Tab","true", String.valueOf(equal));
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Unit Number", "12");
        explicitWait(2);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(3,"Location",unitNumber12);

        serviceRequestsPage.clickCompleted();
        explicitWait(2);
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        srNumbersBeforeFilter = serviceRequestsPage.getAllSrNumbersText();

        serviceRequestsPage.selectUnitNumber("Find By Unit Number", "@#@");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Completed Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Completed Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(5);

        serviceRequestsPage.selectUnitNumber("Find By Unit Number", "10101");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Completed Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Completed Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(5);

        serviceRequestsPage.selectUnitNumber("Find By Unit Number", "1");
        explicitWait(2);
        srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 2 digits in the Find By unit Filter in Completed Tab","true", String.valueOf(equal));
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Unit Number", "12");
        explicitWait(2);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(3,"Location",unitNumber12);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1892594"})
    @Test(priority = 2, description = "[Centralized SR] [Basic Find] Search Service Request using Find by WorkGroup")
    public void SR_1892594() throws InterruptedException {
        AtuReports.setTestCaseId("1892594");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameAdam, propertyName);
        explicitWait(4);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
        leftMenu.clickOnSRIcon();
        explicitWait(3);

        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        List<String> srNumbersBeforeFilter = serviceRequestsPage.getAllSrNumbersText();

        serviceRequestsPage.selectUnitNumber("Find By Work Group/Skill","$%!");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Active Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Active Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Work Group/Skill", "Wo");
        List<String> srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        boolean equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 2 digits in the Find By Work Group/Skill Filter in Active Tab","true", String.valueOf(equal));
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Work Group/Skill","Any");
        serviceRequestsPage.verifyValuesInGeneralTab(1,workGroupAnytechnician,fieldNameworkgroupSkill);

        serviceRequestsPage.selectUnitNumber("Find By Work Group/Skill",workGroupAnytechnician);
        serviceRequestsPage.verifyValuesInGeneralTab(1,workGroupAnytechnician,fieldNameworkgroupSkill);


        serviceRequestsPage.searchBox.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        explicitWait(3);
        srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified in the Find By Work Group/Skill Filter in Active Tab","true", String.valueOf(equal));
        explicitWait(3);

        serviceRequestsPage.clickCompleted();
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        srNumbersBeforeFilter = serviceRequestsPage.getAllSrNumbersText();

        serviceRequestsPage.selectUnitNumber("Find By Work Group/Skill","$%!");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Completed Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Completed Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Work Group/Skill", "Wo");
        srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified after entering 2 digits in the Find By Work Group/Skill Filter in Completed Tab","true", String.valueOf(equal));
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Work Group/Skill","Any");
        serviceRequestsPage.verifyValuesInGeneralTab(1,workGroupAnytechnician,fieldNameworkgroupSkill);

        serviceRequestsPage.selectUnitNumber("Find By Work Group/Skill",workGroupAnytechnician);
        serviceRequestsPage.verifyValuesInGeneralTab(1,workGroupAnytechnician,fieldNameworkgroupSkill);


        serviceRequestsPage.searchBox.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        explicitWait(3);
        srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified in Find By Work Group/Skill Filter in Completed Tab","true", String.valueOf(equal));
        explicitWait(3);
    }

    @AzureTestCaseId(productName = "SpendAndAccounting", testCaseIds = {"1892589"})
    @Test(priority = 2, description = "[Centralized SR] [Basic Find] Search Service Request using Find by Priority")
    public void SR_1892589() throws Exception {

        AtuReports.setTestCaseId("1892589");

        LoginPage loginPage = getPageFactory().getPageObject(LoginPage.class);
        loginPage.Login();
        loginPage.clickAndSwitchToWindow(unifiedSettingsFacilitiesTile);
        TopMenu topMenu = getPageFactory().getPageObject(TopMenu.class);
        LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
        topMenu.selectPropertyFromPropertySelectorFromScript(propertyCentral);
        topMenu.selectTwoSpecificPropertiesFromMultipleProperties(propertyNameAdam, propertyName);
        explicitWait(4);
        ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);

        leftMenu.clickOnSRIcon();
        explicitWait(3);
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        List<String> srNumbersBeforeFilter = serviceRequestsPage.getAllSrNumbersText();

        serviceRequestsPage.selectUnitNumber("Find By Priority","3-");
        List<String> srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        boolean equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified in the Find By Priority Filter in Active Tab","true", String.valueOf(equal));
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Priority","$%!");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Active Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Active Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Priority","3-High");
        serviceRequestsPage.moveToElement(serviceRequestsPage.serviceRequestPagePriorityHeader);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(14,"Priority","3 - High");
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.searchBox.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        explicitWait(3);
        srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified in the Find By Priority Filter in Active Tab","true", String.valueOf(equal));
        explicitWait(3);

        serviceRequestsPage.clickCompleted();
        explicitWait(2);
        serviceRequestsPage.getSelectedTab(serviceRequestsPage.selectedTab);
        srNumbersBeforeFilter = serviceRequestsPage.getAllSrNumbersText();

        serviceRequestsPage.selectUnitNumber("Find By Priority","3-");
        srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified in the Find By Priority Filter in Completed Tab","true", String.valueOf(equal));
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Priority","$%!");
        serviceRequestsPage.ValidateData("Verify that No rows are displaying with search criteria in Completed Tab", serviceRequestsPage.noItemsText.getText().trim(), "No items.");
        serviceRequestsPage.ValidateData("Verify that Service count is displaying in Completed Tab", serviceRequestsPage.noItemsTxt.getText().trim(), "0 Service Request");
        explicitWait(3);
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.selectUnitNumber("Find By Priority","3-High");
        serviceRequestsPage.moveToElement(serviceRequestsPage.serviceRequestPagePriorityHeader);
        serviceRequestsPage.basicfilterAndValidateServicePageClmns(12,"Priority","3 - High");
        serviceRequestsPage.refresh();
        explicitWait(3);

        serviceRequestsPage.searchBox.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        explicitWait(3);
        srNumbersAfterFilter = serviceRequestsPage.getAllSrNumbersText();
        equal = srNumbersBeforeFilter.equals(srNumbersAfterFilter);
        serviceRequestsPage.ValidateContainsData("Verify SR numbers data is not modified in the Find By Priority Filter in Completed Tab","true", String.valueOf(equal));
        explicitWait(3);

    }

}

