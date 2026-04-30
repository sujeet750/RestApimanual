package postApi;

import org.testng.annotations.Test;

import static org.hamcrest.Matchers.*;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class GoRestPost 
{
	@Test
	public void Gorest()
	{
		RestAssured.baseURI="https://gorest.co.in";
		 given().log().all()
		.contentType(ContentType.JSON)
		.header("Authorization","Bearer 3edd87ec1533b6896cc50b73221575441faad6056bb719e76cab248027d80719")
        .body("{\r\n"
        		+ "    \"name\": \"skumar\",\r\n"
        		+ "    \"email\": \"test76534522@gmail.com\",\r\n"
        		+ "    \"gender\": \"male\",\r\n"
        		+ "    \"status\": \"active\"\r\n"
        		+ "}")
        .when()
        .post("/public/v2/users")
        .then().log().all()
        .assertThat()
        .statusCode(201)
        .assertThat()
        .body("name", equalTo("skumar"))
        .extract().path("name");
		
	}

}
