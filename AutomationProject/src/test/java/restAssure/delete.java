package restAssure;

import static io.restassured.RestAssured.given;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class delete {
	public static void main (String[]args) {
		RestAssured.baseURI="https://rahulshettyacademy.com";
		
		String response = given().log().all().queryParam("key","qaclick123").queryParam("place_id","0f4d9f10e15636c86a9d5ad7a1c37c7d")
				.when().delete("maps/api/place/delete/json")
				.then().log().all().assertThat().statusCode(200).extract().response().asString();
		
		
		
	}

}
