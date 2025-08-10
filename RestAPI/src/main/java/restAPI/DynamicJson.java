package restAPI;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import static io.restassured.RestAssured.*;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
public class DynamicJson {
	@Test(dataProvider="BooksData")
	public void addBook(String isbn,String aisle)
	{
		RestAssured.baseURI="http://216.10.245.166";
		String response= given().log().all().headers("Content-Type","application/json")
		.body(Payload.addBook(isbn,aisle))
		.when().post("/Library/Addbook.php")
		.then().assertThat().statusCode(200).extract().response().asString();
		System.out.println(response);
		JsonPath js=new JsonPath(response);
		String id=js.getString("ID");
		System.out.println(id);
		
		//Delete file
		given().log().all().headers("Content-Type","application/json")
		.body(id)
		.when().delete("/Library/Addbook.php")
		.then().assertThat().log().all().statusCode(200);
		
	}
	
@DataProvider(name="BooksData")
public Object[][] getdata()
{
	//array=collection of elements
	//multi-dimensional array=collection of array
	return new Object[][] {{"ghi","234"},{"ghy","678"},{"frt","654"}};
	
}
}

