package pojo;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class UsePojo 
{
	
	@Test
	public void getpojodata()
	{
		GoRestPojo p= new GoRestPojo("test","test876@gmail.com","male","active");
		RestAssured.baseURI="https://gorest.co.in";
		int test= given().log().all()
		.contentType(ContentType.JSON)
		.header("Authorization","Bearer 3edd87ec1533b6896cc50b73221575441faad6056bb719e76cab248027d80719")
       .body(p)
       .when()
       .post("/public/v2/users")
       .then().log().all()
       .assertThat()
       .statusCode(201)
       .assertThat()
       .body("name", equalTo(p.getName()))
       .extract().path("id");
		System.out.println("id print :"+test);
		
	}

}
