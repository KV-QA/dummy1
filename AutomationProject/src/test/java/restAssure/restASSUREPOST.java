package restAssure;

import io.restassured.RestAssured;

import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;

public class restASSUREPOST {
	public static void main (String[]args) {
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
		

		String response = given().log().all().queryParam("key","qaclick123").header("content-type","application/json").body(jsonbodyex.addplace())
		.when().post("maps/api/place/add/json")
		.then().assertThat().statusCode(200).extract().asString();
		
		System.out.print(response);
		
		JsonPath js = new JsonPath(response);
		String place = js.getString("place_id");
		
		System.out.println( "this is my place id=" +place);
	}

}
