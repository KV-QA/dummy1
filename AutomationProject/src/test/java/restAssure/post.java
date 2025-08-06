package restAssure;

import static io.restassured.RestAssured.given;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class post {
	public static void main (String[]args) {
	
	RestAssured.baseURI="https://rahulshettyacademy.com";
	
	String response = given().log().all().queryParam("key","qaclick123").header("Content-Type","application/json\r\n").body(jsonbodyex.addplace())
		.when().post("maps/api/place/add/json")
		.then().assertThat().statusCode(200).extract().asString();
		
	System.out.print(response);
	
//	JsonPath js = new JsonPath(response);
//	String place = js.getString("place_id");
//	
//	System.out.println("my place id ="+place);
	

}
}
