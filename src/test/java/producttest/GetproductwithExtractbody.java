package producttest;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class GetproductwithExtractbody
{
	@Test
	public void ExtractjsonBody()
	{
		RestAssured.baseURI="https://fakestoreapi.com";
		  Response response=given()
		  .when()
		  .queryParam("limit", 5)
		  .get("/products");
		  JsonPath js= response.jsonPath();
		  //fetching the id
		  int id=js.getInt("[0].id");
		  System.out.println("Id is :"+id);
		  //fetching the title
		   String title= js.getString("[0].title");
		   System.out.println("Title is :"+title);
		   //fetching the price
		    Double price=js.getDouble("[0].price");
		    System.out.println("price is :"+price);
		  
		  
	}

}
