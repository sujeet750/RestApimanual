package practice;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static  io.restassured.RestAssured.*;

public class Producttesting 
{
	@Test
     public void testingcart()
     {
		//https://fakestoreapi.com/products?limit=5
    	 RestAssured.baseURI="https://fakestoreapi.com";
    	 Response res=given()
    	 .when()
    	 .queryParam("limit", 5)
    	 .get("/products");
    	 //verify json body data
    	   JsonPath js= res.jsonPath();
    	    int data= js.getInt("[1].id");
    	    System.out.println(data);
    	    //verify and print title in console
    	    String title=js.getString("[0].title");
    	    System.out.println(title);
    	    //verify price
    	    double d= js.getDouble("[2].price");
    	    System.out.println(d);
    	   
    	 
     }
}
