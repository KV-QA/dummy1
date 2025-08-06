package restAssure;

import static io.restassured.RestAssured.given;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class restASSUREDPUT {
public static void main (String[]args) {
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
		
		
		String response = given().log().all().queryParam("key","qaclick123").header("content-type","application/json").body(jsonbodyex.put())
		.when().put("maps/api/place/update/json")
		.then().assertThat().statusCode(200).extract().asString();
		
		System.out.println(response);
		
		JsonPath k = new JsonPath (response);
		String page = k.getString("plac_id");
		System.out.print(page);
		
			}
}



