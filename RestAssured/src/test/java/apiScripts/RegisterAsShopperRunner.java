package apiScripts;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import pojo.Register_Shopper_POJO;

public class RegisterAsShopperRunner {

	
	
	@Test
	public void register() throws JsonProcessingException
	{
		Register_Shopper_POJO rs=new Register_Shopper_POJO();
		rs.setCity("Banglore");
		rs.setCountry("India");
		rs.setEmail("dee45@gmail.com");
		rs.setFirstName("Deepa");
		rs.setGender("FEMALE");
		rs.setLastName("Mushtoor");
		rs.setPassword("Deep*99");
		rs.setPhone(9148191889l);
		rs.setState("Karnataka");
		rs.setZoneId("ALPHA");
		ObjectMapper obj=new ObjectMapper();
		String jsonbody = obj.writeValueAsString(rs);
		RestAssured.given().relaxedHTTPSValidation().body(jsonbody).contentType("application/json").when().post("https://www.shoppersstack.com/shopping/shoppers").then().statusCode(201).log().all();
	}
}
