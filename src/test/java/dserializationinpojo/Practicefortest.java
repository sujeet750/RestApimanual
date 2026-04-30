package dserializationinpojo;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import pojodserialize.Productpojo;

public class Practicefortest 
{
	@Test
	public void display()
	{
		ObjectMapper obj= new ObjectMapper();
	    RestAssured.baseURI="https://fakestoreapi.com";
   	  Response rs=given()
   	 .when()
   	 .get("/products");
   	 try {
		Practicerest[] pt =obj.readValue(rs.getBody().asString(),Practicerest[].class);
		for(Practicerest pc:pt)
		{
			System.out.println(pc.getId());
		}
	} catch (JsonMappingException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (JsonProcessingException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
   	
	}

}
