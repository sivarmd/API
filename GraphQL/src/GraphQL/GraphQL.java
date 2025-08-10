package GraphQL;

import static io.restassured.RestAssured.given;

import org.testng.Assert;

import io.restassured.path.json.JsonPath;

public class GraphQL {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//Query		
		int characterId = 3333;
		String response = given().log().all().header("Content-Type","application/json")
	            .body("{\"query\":\"query($characterId: Int!,$locationId: Int!,$episodeId:Int!)\\n{\\n  character(characterId: $characterId)\\n  {\\n    name\\n    gender\\n    status\\n    id\\n  }\\n  location(locationId: $locationId)\\n  {\\n    name\\n    dimension\\n  }\\n  episode(episodeId:$episodeId)\\n  {\\n    name\\n    air_date\\n    episode\\n  }\\n  characters(filters: {name:\\\"Rahul1\\\"})\\n  {\\n    info{\\n      count\\n    }\\n    result\\n    {\\n      name\\n      type\\n    }\\n  }\\n  episodes(filters:{episode:\\\"hulu1\\\"})\\n  {\\n    result{\\n      id\\n      name\\n      air_date\\n      episode\\n    }\\n  }\\n}\\n\\n\\n\\n\\n\",\"variables\":{\"characterId\":"+characterId+",\"locationId\":22333,\"episodeId\":12}}")
		        .when().post("https://rahulshettyacademy.com/gq/graphql")
		        .then().extract().response().asString();
	            
	            System.out.println(response);
	            
	            JsonPath js = new JsonPath(response);
	            String characterName = js.getString("data.character.name");
	            Assert.assertEquals(characterName, "Nag");

//Mutations
	        String characterName1 = "Baskin Robin";   
	        String mutationResponse = given().log().all().header("Content-Type","application/json")
	    	            .body("{\"query\":\"mutation($locationName:String!,$characterName:String!,$episodeName:String!)\\n{\\n  createLocation(location :{name:$locationName,type:\\\"southZone\\\",dimension:\\\"234\\\"})\\n  {\\n    id\\n  }\\n  createCharacter(character:{name:$characterName,type:\\\"Macho\\\",status:\\\"dead\\\",species:\\\"fantacy\\\",gender:\\\"male\\\",image:\\\"png\\\",originId:10001,locationId:23318})\\n  {\\n    id\\n  }\\n\\n  createEpisode(episode : {name:$episodeName,air_date:\\\"1990 june\\\",episode:\\\"Netflix\\\"})\\n  {\\n    id\\n  }\\n  deleteLocations(locationIds:[23322])\\n  {\\n    locationsDeleted\\n  }\\n}\",\"variables\":{\"locationName\":\"Newzealand\",\"characterName\":"+characterName1+",\"episodeName\":\"Manifest\"}}")
	    		        .when().post("https://rahulshettyacademy.com/gq/graphql")
	    		        .then().extract().response().asString();
	    	            
	    	            System.out.println(mutationResponse);
	    	            
//	    	            JsonPath js = new JsonPath(response);
//	    	            String characterName = js.getString("data.character.name");
//	    	            Assert.assertEquals(characterName, "Nag");
	   
	}

}
