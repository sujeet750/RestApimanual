package getApis;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class Fetchdetailjsonobject 
{
	
	@Test
	public void ExtractjsonObject()
	{
		//https://gorest.co.in/public/v2/users/7664231
		RestAssured.baseURI="https://gorest.co.in";
		Response res=given().log().all()
		.when()
		.get("/public/v2/users/7664231");
		
		  JsonPath js= res.jsonPath();
		               
		  System.out.println(js.getInt("id"));
		  System.out.println(js.getString("name"));
		  System.out.println(js.getString("email"));
		  
		  res.prettyPrint();
		
	}

}
