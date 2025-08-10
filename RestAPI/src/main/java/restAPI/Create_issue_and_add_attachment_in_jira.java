package restAPI;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.io.File;

public class Create_issue_and_add_attachment_in_jira {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.baseURI="https://sivarmd1997.atlassian.net/";		
		String createIssueResponse= given().header("Content-Type","application/json")
		.header("Authorization","Basic c2l2YXJtZDE5OTdAZ21haWwuY29tOkFUQVRUM3hGZkdGMF9MVUw4R290NzkybmpORlNYRGd6b0t3NnFMSGZZWEhqQUEtTV9iR3JxVWxUczdtdkg3Z1RtUVJHcW1GS3JDdGIzVDVCZDhrVkc4Y0ExWV9Ebmlkc1d5Ul9sVDVXYS1sNGZhWExPZDlIdGxIV21BdkhWTnRheG94VmFuaHh3eFJWbW5kLVFOVmpudEdTWEFNcDcwa3ZJMGNWd1ozbFE4Szc1M09GQkNZS2E5Yz0wMzEwODUyMQ")		
		.body("{\n"				+ "    \"fields\": {\n"				+ "       \"project\":\n"				+ "       {\n"				+ "          \"key\": \"SCRUM\"\n"				+ "       },\n"				+ "       \"summary\": \"Website items are not working- automation Rest Assured\",\n"				+ "       \"issuetype\": {\n"				+ "          \"name\": \"Bug\"\n"				+ "       }\n"				+ "   }\n"				+ "}")		
		.log().all()		
		.when().post("rest/api/3/issue").then().log().all().assertThat().statusCode(201).contentType("application/json")
		.extract().response().asString();		 		 
		JsonPath js = new JsonPath(createIssueResponse);		 
		String issueId = js.getString("id");		 
		System.out.println(issueId);	
		
		//Add attachment	
		given().pathParam("key", issueId)
		.header("X-Atlassian-Token","no-check")			
		.header("Authorization","Basic c2l2YXJtZDE5OTdAZ21haWwuY29tOkFUQVRUM3hGZkdGMF9MVUw4R290NzkybmpORlNYRGd6b0t3NnFMSGZZWEhqQUEtTV9iR3JxVWxUczdtdkg3Z1RtUVJHcW1GS3JDdGIzVDVCZDhrVkc4Y0ExWV9Ebmlkc1d5Ul9sVDVXYS1sNGZhWExPZDlIdGxIV21BdkhWTnRheG94VmFuaHh3eFJWbW5kLVFOVmpudEdTWEFNcDcwa3ZJMGNWd1ozbFE4Szc1M09GQkNZS2E5Yz0wMzEwODUyMQ")			
		.multiPart("file",new File("C:\\Users\\sivar\\Downloads\\Screenshot 2024-12-14 104327.png")).log().all()
		.when().post("rest/api/3/issue/{key}/attachments").then().log().all().assertThat().statusCode(200);			
		


	}

}
