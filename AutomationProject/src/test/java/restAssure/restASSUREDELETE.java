package restAssure;

import static io.restassured.RestAssured.given;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;

public class restASSUREDELETE {
	public static void main (String[]args) {
		RestAssured.baseURI="https://rahulshettyacademy.com/";
		
	String getPlaceResponse=given().log().all().queryParam("key","qaclick123").queryParam("place_id","5e713dfb7f66ba4219a0c9bac059499e")
			.when().delete("maps/api/place/delete/json")
			.then().log().all().assertThat() .statusCode(200).extract().response().asString();
	
	System.out.println(getPlaceResponse);


}
}
