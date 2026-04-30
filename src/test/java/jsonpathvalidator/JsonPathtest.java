package jsonpathvalidator;

import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.List;

public class JsonPathtest 
{
	@Test
	public void Allproduct()
	{
		RestAssured.baseURI="https://fakestoreapi.com";
		Response response=given()
		.when()
		.get("/products");
		//js.prettyPrint();
		
		//Fetch all the id
		
		List<Integer>idList=JsonPath.read(response.asString(),"$..id");
		System.out.println("print id :"+idList);
		
		//Fetch the title and category of item whose price is greater than 100.
		
		 List<String>titlecategorylist=JsonPath.read(response.asString(),"$..[?(@.price>100)].title");
		 System.out.println("titlecategorylist :"+titlecategorylist);
		
	}

}
