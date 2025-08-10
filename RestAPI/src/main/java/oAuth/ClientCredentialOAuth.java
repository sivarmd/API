package oAuth;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;

import POJO.GetCourse;
import POJO.WebAutomation;
import POJO.api;
import io.restassured.path.json.JsonPath;

public class ClientCredentialOAuth {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String [] Coursedetails= {"Selenium Webdriver Java","Cypress","Protractor"};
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
		GetCourse gc=given().queryParam("access_token",accesstoken)
		.when().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(GetCourse.class);
		System.out.println(gc.getLinkedIn());
		System.out.println(gc.getExpertise());
		//printing Second course price of api
		List<api> apiCourses = gc.getCourses().getApi();
		for (int i=0;i<apiCourses.size();i++)
		{
			if(apiCourses.get(i).getCourseTitle().equalsIgnoreCase("SoapUI Webservices testing"))
			{
				System.out.println(apiCourses.get(i).getPrice());
			}
		}
		
		//Printing allcourceTitle of webAutomation
		
		List<WebAutomation> webAutomationCourses = gc.getCourses().getWebAutomation();
		for (int j=0;j<webAutomationCourses.size();j++)
		{
			System.out.println(webAutomationCourses.get(j).getCourseTitle());
		}
		
		//check expected and actual 
		ArrayList<String> actualCourse=new ArrayList<String>();
		List<WebAutomation> webAutomationCourses1 = gc.getCourses().getWebAutomation();
		for (int j=0;j<webAutomationCourses1.size();j++)
		{
			actualCourse.add(webAutomationCourses1.get(j).getCourseTitle());
		}
		List<String> expectedCourse = Arrays.asList(Coursedetails);
	    Assert.assertTrue(actualCourse.equals(expectedCourse));
	   
	}
}
