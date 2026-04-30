package producttest;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.List;
//fetch the data from json Array
public class ExtractBodyResponseJsonArray 
{
	@Test
	public void getAllproductjsonArray()
	{
		RestAssured.baseURI="https://fakestoreapi.com";
		  Response res=given()
		  .queryParam("limit", 5)
		  .when()
		  .get("/products");
		   JsonPath js= res.jsonPath();
		   List<Integer> listid= js.getList("id");
		   List<String> listtitle= js.getList("title");
		   List<Float> listprice= js.getList("price");
		   
		   System.out.println(listid);
		   System.out.println(listtitle);
		   System.out.println(listprice);
		   
		  
		
	}

}
