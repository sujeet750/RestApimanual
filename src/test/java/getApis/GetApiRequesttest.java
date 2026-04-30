package getApis;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import junit.framework.Assert;

public class GetApiRequesttest 
{
	@Test
	public void getAlluserApitest()
	{
		//https://fakestoreapi.com/users---->baseuri + endpoint
		
		RestAssured.baseURI="https://fakestoreapi.com";//this is for baseuri
		
		//for endpoint using given for prerequist
		RequestSpecification request=RestAssured.given();
		Response res= request.get("/users");
		
		//status code
		 int stcode=res.statusCode();
		 System.out.println("status code :"+stcode);
		 //Assertion
		 Assert.assertEquals(stcode, 200);
		 
		 //status message
		  String statusmess=res.statusLine();
		  System.out.println("status message is :"+statusmess);
		  
		  //Fetching the response Body
		  //1st way
		  //res.prettyPrint();
		  
		  //2nd way
		  
		  System.out.println(res.asString());
		  
		  //Fetch the Response header
		  Headers he=res.headers();
		  System.out.println("All Response header are :"+he);
		  
		   List<Header>listHeader= res.getHeaders().asList();
		   
		   for(Header h :listHeader)
		   {
			   System.out.println(h.getName()+"="+h.getValue());
		   }
		   
		  
		  
		  
		
	}

}
