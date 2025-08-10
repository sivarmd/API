package restAPI;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.given;

public class ClientCredentialOAuth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String response1=given()
		.formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
		.formParam("grant_type", "client_credentials")
		.formParam("scope", "trust").log().all()		
		.when().post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").then().assertThat().statusCode(200)
		.extract().asString();
		System.out.println(response1);
		JsonPath js=new JsonPath(response1);
		String accesstoken=js.getString("access_token");
		
		//get response
		String response2=given().queryParam("access_token",accesstoken)
		.when().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").asString();
		System.out.println(response2);
		
	}

}
