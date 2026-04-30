package getApis;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GrtApitestwithBDD 
{
	@Test(priority=1)
	public void getApitestwithBDD()
	{
		given().log().all();
		when().get("https://fakestoreapi.com/users")
		.then().log().all()
		.assertThat()
		.statusCode(200)
		.and()
		.assertThat().contentType(ContentType.JSON)
		.and().header("Connection", "keep-alive")
		//Matchers Library directly coming from RestAssured
		.and().body("$size()", equalTo(20))
		.and().body("title", hasItem("Mens Cotton Jacket"));
		
		
	}
	@Test(priority=2)
	public void getAllusertest()
	{
		RestAssured.baseURI="https://gorest.co.in";
		given()
		.header("Authorization","3edd87ec1533b6896cc50b73221575441faad6056bb719e76cab248027d80719")
		.when()
		.get("/public/v2/users/7664207")
		.then()
		.assertThat()
		.statusCode(200)
		.and()
		.contentType(ContentType.JSON);
	}

}
