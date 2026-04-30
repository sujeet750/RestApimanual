package request;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import junit.framework.Assert;

public class TestGetMethod 
{
	@Test
	public void display()
	   {
		   Response response=RestAssured.get("https://reqres.in/api/users?page=2");
		   System.out.println(response.asString());
		   System.out.println("Response code" +response.asString());
		   System.out.println("Response body" +response.getBody());
		   System.out.println("Response time"+response.getTime());
		   System.out.println("Response header"+response.getHeader("Content-Type"));
		   
		   //validate status code
		   int expectedstatuscode=200;
		   int Actualstatuscode=response.getStatusCode();
		   Assert.assertEquals(expectedstatuscode, Actualstatuscode);
	   }
}
