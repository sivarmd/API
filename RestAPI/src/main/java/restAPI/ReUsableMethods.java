package restAPI;

import io.restassured.path.json.JsonPath;

public class ReUsableMethods {
	
	public static JsonPath rawToJson(String getPlaceResponse)
	{
		JsonPath js1=new JsonPath(getPlaceResponse);
		return js1;
	}

}
