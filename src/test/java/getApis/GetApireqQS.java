package getApis;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import junit.framework.Assert;

public class GetApireqQS 
{
	@Test
	public void wetherApi()
	{
		RestAssured.baseURI="https://api.weatherapi.com";
		RequestSpecification request=RestAssured.given();
		request.header("key","cf71fd4a4473486cb3a130601251912");
		//querystring
		request.queryParam("q", "Delhi");
		request.queryParam("aqi", "no");
		//endpoint
		Response res=request.get("v1/current.json");
		
		//validate status code
		 int code=res.statusCode();
		 System.out.println(code);
		 //Assertion
		 //Assert.assertEquals(code, 200);
		 
	}

}
