package practice;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.List;

public class JsonpathArray 
{
	@Test
	public void arraypath()
	{
		RestAssured.baseURI="https://fakestoreapi.com";
		Response js=given()
		.when()
		.queryParam("limit", 5)
		.get("/products");
		 JsonPath test= js.jsonPath();
		 List<Integer> intdata= test.getList("id");
		 List<String> sttitle=  test.getList("title");
		 List<Float>   fprice=  test.getList("price");
		 
		 System.out.println(intdata);
		 System.out.println(sttitle);
		 System.out.println(fprice);
		
	}

}
