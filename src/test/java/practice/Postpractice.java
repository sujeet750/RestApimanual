package practice;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static  io.restassured.RestAssured.*;

public class Postpractice 
{
	@Test
	public void add()
	{
		RestAssured.baseURI="https://gorest.co.in";
		given().log().all()
		.contentType(ContentType.JSON)
		.header("Authorization","Bearer 3edd87ec1533b6896cc50b73221575441faad6056bb719e76cab248027d80719")
		.body("{\r\n"
				+ "    \"name\": \"skumar\",\r\n"
				+ "    \"email\": \"test87@gmail.com\",\r\n"
				+ "    \"gender\": \"male\",\r\n"
				+ "    \"status\": \"active\"\r\n"
				+ "}")
		.when()
		.post("/public/v2/users")
		.then().log().all()
		.assertThat()
		.statusCode(201);
		
	}

}

