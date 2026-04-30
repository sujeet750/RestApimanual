package practice;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class Practicetestingpurpose 
{
	@Test
	public void add()
	{
		RestAssured.baseURI="https://fakestoreapi.com";
		given().log().all()
		.when()
		.get("/products")
		.then().log().all()
		.assertThat()
		.statusCode(200)
		.contentType(ContentType.JSON)
		.and()
		.header("Connection", "keep-alive");
		
	}

}
