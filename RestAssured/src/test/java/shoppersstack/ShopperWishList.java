package shoppersstack;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class ShopperWishList extends Shopper_profile{

	
	@Test(enabled=false)
	public void  addProductToWishlist()
	{
		
	}
	
	@Test
	public void  getAllProductId()
	{
		RestAssured.given().relaxedHTTPSValidation().when().get("https://www.shoppersstack.com/shopping/products").then().statusCode(200).log().all();
	}
	
}
