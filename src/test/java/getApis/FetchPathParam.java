package getApis;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class FetchPathParam 
{
	@Test
	public void pathparameter()
	{
		//https://gorest.co.in/public/v2/users/7664231
		
		RestAssured.baseURI="https://gorest.co.in";
		Response res=given()
		.pathParam("id", "7664231")
		.when()
		.get("/public/v2/users/{id}");
		 String name=res.path("name");
		 String email=res.path("email");
		 String userid=res.path("id");
		 
		// System.out.println(name+ ""+email+"+userid );
		
	}

}
