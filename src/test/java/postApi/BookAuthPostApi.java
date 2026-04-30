package postApi;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import static org.hamcrest.Matchers.*;

import static  io.restassured.RestAssured.*;

public class BookAuthPostApi 
{
	@Test
	public void Authtest()
	{
		RestAssured.baseURI="https://restful-booker.herokuapp.com";
		String tokenid=given().log().all()
		.contentType(ContentType.JSON)
		.body("{\r\n"
				+ "    \"username\" : \"admin\",\r\n"
				+ "    \"password\" : \"password123\"\r\n"
				+ "}")
		.when()
		.post("/auth")
		.then().log().all()
		.assertThat()
		.statusCode(200)
		.extract().path("token");
		System.out.println("token id :"+tokenid);
		
		
		
		
	}

}
