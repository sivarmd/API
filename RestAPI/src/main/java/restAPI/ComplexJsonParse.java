package restAPI;

import io.restassured.path.json.JsonPath;

public class ComplexJsonParse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JsonPath js=new JsonPath(Payload.coursePrice());
		int count=js.getInt("courses.size()");
		System.out.println("Number of courses"+"-"+count);
		int purchaseAmount=js.getInt("dashboard.purchaseAmount");
		System.out.println(purchaseAmount);
		String firsttitle=js.getString("courses[0].title");
		System.out.println(firsttitle);
		String Secondtitle=js.getString("courses[1].title");
		System.out.println(Secondtitle);
		String Thirdtitle=js.getString("courses[2].title");
		System.out.println(Thirdtitle);
		
		//Print All course titles and their respective Prices
		for (int i=0;i<count;i++)
		{
			String title=js.getString("courses["+i+"].title");
			//other way - System.out.println(js.get(("courses["+i+"].title")).toString());
			System.out.println(title);
			int price=js.getInt("courses["+i+"].price");
			System.out.println(price);
		}

		//Number of copies sold by RPA Course
		System.out.println("Number of copies sold by RPA Course");
		for (int i=0;i<count;i++)
		{
			String title=js.getString("courses["+i+"].title");
			if (title.equalsIgnoreCase("RPA"))
			{
				System.out.println(js.getInt("courses["+i+"].price"));
				break;
			}
		
}
	}
}
