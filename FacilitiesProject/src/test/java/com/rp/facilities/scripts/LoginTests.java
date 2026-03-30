package com.rp.facilities.scripts;

import java.io.File;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.JsonPath;
import com.rp.automation.framework.util.DBUtil;
import com.rp.facilities.pages.LeftMenu;
import com.rp.facilities.pages.ServiceRequestsPage;
import com.rp.facilities.pages.TopMenu;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.testng.annotations.Test;

import com.rp.facilities.base.BaseTest;
import com.rp.facilities.pages.LoginPage;
import com.rp.automation.framework.reports.AtuReports;

import static io.restassured.RestAssured.given;

public class LoginTests extends BaseTest{
	

	@Test(priority = 1,description = "verification")
	public void validateTest() throws InterruptedException {
		AtuReports.setTestCaseId("1021550");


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
		inputJson2=inputJson2.substring(1,inputJson2.length()-1);
		System.out.println("OutPut API Response:"+inputJson2);

		JSONObject jsonObject = new JSONObject(inputJson2);
		String iD = jsonObject.get("resultId").toString();


		Object[] params = new Object[]{iD};
		DBUtil dbutil = ((DBUtil) getContext().getBean("dbUtil"));
		((DriverManagerDataSource) getJdbcTemplate("facilitiesAutomationJdbcTemplate").getDataSource()).setUrl(serverDetails);
		List<Map<String, Object>> list_DB = dbutil.getRows(getJdbcTemplate("facilitiesAutomationJdbcTemplate"), DBUtil.getNamedQuery("getUnitNumber"),params);

		List<Object> reservationCreatedAt = list_DB.stream()
				.map(map -> map.get("woWorkOrderNumber")) // get value by key
				.filter(Objects::nonNull) // check if not null
				.collect(Collectors.toList()); // collect to list


		String orderNumber=reservationCreatedAt.toString();
		orderNumber=orderNumber.substring(1,orderNumber.length()-1);
		System.out.println(orderNumber);

		//11.
		LeftMenu leftMenu = getPageFactory().getPageObject(LeftMenu.class);
		leftMenu.clickAndSwitchToLeftMenu("Service Requests");

		//12.
		ServiceRequestsPage serviceRequestsPage = getPageFactory().getPageObject(ServiceRequestsPage.class);
		serviceRequestsPage.selectUnitNumber("Request Number",orderNumber);

		//Click on 'Request Number'
		serviceRequestsPage.clickUnit();

		serviceRequestsPage.validateFields("SingleUnit");
	/*	serviceRequestsPage.validateFieldLocationSectionValues();
		serviceRequestsPage.validateFieldRequestInfoValues();
		serviceRequestsPage.validateFieldValues("Single unit");*/
		serviceRequestsPage.clickActivityTab();

		//serviceRequestsPage.validateColor();




	}
	


}
