package shoppersstack;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class Shopper_profile {
	String email;
	String jwtToken;
	int userId;
	@Test(enabled = true,priority=0)
	public void register()
	
	{
		String randomEmail=RandomStringUtils.randomAlphanumeric(8)+"@gmail.com";
		Response res = RestAssured.given().relaxedHTTPSValidation().body("{\r\n"
				+ "  \"city\": \"DEEPA\",\r\n"
				+ "  \"country\": \"India\",\r\n"
				+ "  \"email\": \""+randomEmail+"\",\r\n"
				+ "  \"firstName\": \"Deepa\",\r\n"
				+ "  \"gender\": \"FEMALE\",\r\n"
				+ "  \"lastName\": \"Mushtoor\",\r\n"
				+ "  \"password\": \"Datta@23\",\r\n"
				+ "  \"phone\": 9148191889,\r\n"
				+ "  \"state\": \"Karnataka\",\r\n"
				+ "  \"zoneId\": \"ALPHA\"\r\n"
				+ "}").contentType("application/json").when().post("https://www.shoppersstack.com/shopping/shoppers").then().statusCode(201).extract().response();
		System.out.println(res.statusCode());//statusCode
		System.out.println(res.time());//Response Time
		System.out.println(res.asPrettyString());//Response Body
		
		//json Parsing
		JsonPath jp=new JsonPath(res.asPrettyString());
		String msg = jp.getString("message");
		System.out.println(msg);
		userId = jp.getInt("data.userId");
		System.out.println(userId);
		 email = jp.getString("data.email");
		System.out.println(email);
		
	}
	
	@Test(enabled = true,priority=1)
	public void login()
	{
		Response bearer = RestAssured.given().relaxedHTTPSValidation().body("{\r\n"
				+ "  \"email\": \""+email+"\",\r\n"
				+ "  \"password\": \"Datta@23\",\r\n"
				+ "  \"role\": \"SHOPPER\"\r\n"
				+ "}").contentType("application/json").when().post("https://www.shoppersstack.com/shopping/users/login").then().statusCode(200).extract().response();
		JsonPath jp=new JsonPath(bearer.asPrettyString());
		 jwtToken = jp.getString("data.jwtToken");
		 
		
	}
		@Test(enabled=true,priority=2)
	public void get()
	{
		RestAssured.given().relaxedHTTPSValidation().auth().preemptive().oauth2(jwtToken).pathParam("shopperId", userId).when().get("https://www.shoppersstack.com/shopping/shoppers/{shopperId}").then().statusCode(200).log().all();

	//get("https://www.shoppersstack.com/shopping/shoppers/"+userId);
	
	
	}
	
	
	
}
