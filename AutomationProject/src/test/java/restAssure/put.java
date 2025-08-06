package restAssure;
import io.restassured.RestAssured;import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;

public class put {
	public static void main  (String[]args) {
		
		RestAssured.baseURI ="https://rahulshettyacademy.com";
		
		String response = given().log().all().queryParam("key","qaclick123").header("Content-Type","application/json").body(jsonbodyex.put())
			.when().put("maps/api/place/update/json")
			.then().assertThat().statusCode(200).extract().asString();
		System.out.println(response);
			
	}


}
