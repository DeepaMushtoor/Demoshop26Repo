package restAPI;

import io.restassured.RestAssured;

public class DeleteBooking {

	public static void main(String[] args) {
		RestAssured.given().when().get("https://restful-booker.herokuapp.com/booking/1926").then().statusCode(200).log().all();

	}

}
