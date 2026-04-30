package practice;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class WithQueryString 
{
	@Test
	public void display()
	{
		RestAssured.baseURI="https://fakestoreapi.com";
		given()
		.queryParam("limit", 5)
		.when()
		.get("/products")
		.then()
		.assertThat()
		.statusCode(200)
		.contentType(ContentType.JSON)
		.and()
		.header("Connection", "keep-alive");
		
		
	}

}
