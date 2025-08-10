package restAPI;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;
public class AddPlace {
	public static void main(String[] args) {
		
//validate add place api is working as expected
	  //give() - all input details
	  //when() - submit the API - resource, http method
	  //then() - Validate the Response
		
	    // Add Address
		System.out.println("validate add place api is working as expected");
		System.out.println("");
		System.out.println("Add Address");
		System.out.println("");
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String response=given().log().all().queryParam("Key","qaclick123").header("Content-Type","application/json")
		.body(Payload.addPlace())
		.when().post("maps/api/place/add/json")
		.then().log().all().assertThat().statusCode(200).body("scope",equalTo("APP"))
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
		.then().log().all().assertThat().statusCode(200).extract().response().asString();
		System.out.println("------------------------------------------------------------------------------------------------------");
		
	   //Get Place
		System.out.println("");
		System.out.println("");
		System.out.println("Get Address");
		System.out.println("");
	    String getPlaceResponse=given().log().all().queryParam("key", "qaclick123").queryParam("place_id", placeid)
	     .when().get("maps/api/place/get/json")
	     .then().log().all().assertThat().statusCode(200).extract().response().asString();
	    JsonPath js1=ReUsableMethods.rawToJson(getPlaceResponse);
	    String actualaddress=js1.getString("address");
	    System.out.println(actualaddress);
	    Assert.assertEquals(actualaddress,newAddress);
	    System.out.println("----------------------------------------------------------------------------------------------------");
	    
	    
	//Delete Place
	       
	       
		//body("scope",equalTo("APP"))
				//.header("Server", "Apache/2.4.52 (Ubuntu)")
	       //body("msg", equalTo("Address successfully updated"))
}  
	
	     }
