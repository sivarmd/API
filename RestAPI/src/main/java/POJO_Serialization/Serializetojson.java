package POJO_Serialization;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.List;

import io.restassured.RestAssured;

public class Serializetojson {
	public static void main(String[] args) {
		
	AddPlace p=new AddPlace();
	p.setAccuracy(50);
	p.setName("Frontline house");
	p.setPhonenumber("(+91) 983 893 3937");
	p.setAddress("29, side layout, cohen 09");
	p.setLanguage("French-IN");
	p.setWebsite("http://google.com");
	List<String> MyList=new ArrayList<String>();
	MyList.add("shoe park");
	MyList.add("shop");
	
	
	p.setTypes(MyList);
	Location l=new Location();
	l.setLat(-38.383494);
	l.setLang(33.427362);
	p.setLocation(l);
	
	RestAssured.baseURI="https://rahulshettyacademy.com";
	
	 String response1=given()
	.queryParam("key","qaclick123").log().all()
	.body(p)
	
	.when().post("/maps/api/place/add/json")
	
	.then().assertThat().statusCode(200).extract().asString();
	System.out.println(response1);
	
}
}