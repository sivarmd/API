package restAPI;

public class UpdatePlace {
	public static String updatePlace()
	{
		String newAddress = "Summer Walk, Africa";
		return"{\r\n"
				+ "\"place_id\":\""+placeid+"\",\r\n"
				+ "\"address\":\""+newAddress+"\",\r\n"
				+ "\"key\":\"qaclick123\"\r\n"
				+ "}";
	}

}
