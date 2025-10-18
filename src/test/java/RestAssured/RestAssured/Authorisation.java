package RestAssured.RestAssured;
import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class Authorisation {

	public static void main(String[] args) {
		
		String str = given().formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
		.formParam("grant_type", "client_credentials").log().all()
		.when().log().all().post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token")
		.asString();
		
		System.out.println(str);
		JsonPath jp = new JsonPath(str);
		
		String access_token = jp.getString("access_token");
		
		System.out.println(access_token);
		
		//RestAssured.baseURI = "https://rahulshettyacademy.com";
		String rsp = given().queryParam("access_token", access_token)
				.when().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").asString();
				
	
		System.out.println("This is the response");
	System.out.println(rsp);
	}

}
