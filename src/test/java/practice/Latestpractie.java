package practice;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class Latestpractie 
{
	@Test
     public void getAllusers()
     {
    	 RestAssured.baseURI="https://gorest.co.in";
    	 given()
    	 .header("Authorization","Bearer 3edd87ec1533b6896cc50b73221575441faad6056bb719e76cab248027d80719")
    	 .when()
    	 .post("/public/v2/users")
    	 .then()
    	 .assertThat()
    	 .statusCode(201);
    	 
     }
}
