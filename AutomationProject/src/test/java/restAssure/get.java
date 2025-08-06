package restAssure;

import static io.restassured.RestAssured.given;

import io.restassured.RestAssured;

public class get {

	public static void main (String[]args) {
		
		RestAssured.baseURI = "http://rahulshettyacademy.com";
		  
				String getPlaceResponse=given().log().all().queryParam("key","qaclick123").queryParam("place_id","a16a88302e5e9ee76266189b63713b73")
				.when().get("maps/api/place/get/json")
				.then().log().all().assertThat()  .statusCode(200).extract().response().asString();
		
		System.out.println(getPlaceResponse);
		
	}
}
	
	