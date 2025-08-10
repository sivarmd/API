package restAPI;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class StaticJsonPayload {
	@Test
	public void convertfile() throws IOException {
		//validate add place api is working as expected
		
		  //give() - all input details
		  //when() - submit the API - resource, http method
		  //then() - Validate the Response
		  // content of the file to string -> content of the file convert into byte -> byte to String
		System.out.println("validate add place api is working as expected");
		System.out.println("");
		System.out.println("Add Address");
		System.out.println("");
			RestAssured.baseURI="https://rahulshettyacademy.com";
			String response=given().log().all().queryParam("Key","qaclick123").header("Content-Type","application/json")
			.body(new String(Files.readAllBytes(Paths.get("C:\\Users\\sivar\\Downloads\\Static Json Payload.txt"))))
			.when().post("maps/api/place/add/json")
			.then().assertThat().log().all().statusCode(200).body("scope",equalTo("APP"))
			.header("Server", "Apache/2.4.52 (Ubuntu)").extract().response().asString();
			System.out.println(response);
			JsonPath js=new JsonPath(response);
			String placeid=js.getString("place_id");
			System.out.println(placeid);
			System.out.println("------------------------------------------------------------------------------------------------------");

		//Update Address
			System.out.println("");
			System.out.println("Update Address");
			System.out.println("");
			String newAddress = "Summer Walk, Africa";
			given().log().all().queryParam("key","qaclick123").header("Content-Type","application/json")
			.body("{\r\n"
					+ "\"place_id\":\""+placeid+"\",\r\n"
					+ "\"address\":\""+newAddress+"\",\r\n"
					+ "\"key\":\"qaclick123\"\r\n"
					+ "}")
			.when().put("maps/api/place/update/json")
			.then().assertThat().log().all().statusCode(200).body("msg", equalTo("Address successfully updated"));
			System.out.println("------------------------------------------------------------------------------------------------------");

		//Get Place
			System.out.println("");
			System.out.println("Get Address");
			System.out.println("");
		     String getPlaceResponse=given().log().all().queryParam("key", "qaclick123").queryParam("place_id", placeid)
		     .when().get("maps/api/place/get/json")
		     .then().assertThat().log().all().statusCode(200).extract().response().asString();
		       JsonPath js1=ReUsableMethods.rawToJson(getPlaceResponse);
		       String actualaddress=js1.getString("address");
		       System.out.println(actualaddress);
		       Assert.assertEquals(actualaddress,newAddress);
			System.out.println("------------------------------------------------------------------------------------------------------");

	}
}
