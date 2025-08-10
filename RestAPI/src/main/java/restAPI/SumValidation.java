package restAPI;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;

public class SumValidation {
	
	public static void main(String[] args) {
	
		JsonPath js=new JsonPath(Payload.coursePrice());
		int course=js.getInt("courses.size()");
		int sum=0;
		for (int i=0;i<course;i++)
		{
			int price=js.getInt("courses["+i+"].price");
			int copies=js.getInt("courses["+i+"].copies");
			int amount=price*copies;
			System.out.println(amount);
			sum=sum+amount;
			
		}
		System.out.println("Total sum="+" "+sum);
		int purchaseamount=js.getInt("dashboard.purchaseAmount");
		Assert.assertEquals(sum, purchaseamount);
	}

}
