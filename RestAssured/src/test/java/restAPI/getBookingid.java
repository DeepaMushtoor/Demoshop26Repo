package restAPI;

import io.restassured.RestAssured;

public class getBookingid {

	public static void main(String[] args) {
		RestAssured.given().pathParam("id", "13").when().get("https://restful-booker.herokuapp.com/booking/{id}").then().statusCode(200).log().all();

	}

}
