package restAPI;

import io.restassured.RestAssured;

public class UpdateBooking {

	public static void main(String[] args) {
		RestAssured.given().auth().preemptive().basic("admin", "password123").body("{\r\n"
				+ "    \"firstname\" : \"Varun\",\r\n"
				+ "    \"lastname\" : \"Dee\",\r\n"
				+ "    \"totalprice\" : 111,\r\n"
				+ "    \"depositpaid\" : false,\r\n"
				+ "    \"bookingdates\" : {\r\n"
				+ "        \"checkin\" : \"2018-01-01\",\r\n"
				+ "        \"checkout\" : \"2019-01-01\"\r\n"
				+ "    },\r\n"
				+ "    \"additionalneeds\" : \"Breakfast\"\r\n"
				+ "}").contentType("application/json").pathParam("id", "13").when()
		.put("https://restful-booker.herokuapp.com/booking/{id}")
		.then().statusCode(200).log().all();

	}

}
