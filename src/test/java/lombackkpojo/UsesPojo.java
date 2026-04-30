package lombackkpojo;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UsesPojo 
{
	@Test
	public void createuserwithlombok()
	{
		UserPojo up= new UserPojo("test2","test87@gmail.com","male","active");
		RestAssured.baseURI="https://gorest.co.in";
		 Response res=given().log().all()
		.contentType(ContentType.JSON)
		.header("Authorization","Bearer 3edd87ec1533b6896cc50b73221575441faad6056bb719e76cab248027d80719")
       .body(up)
       .when()
       .post("/public/v2/users");
       res.prettyPrint();
       
       //Fetch the detail along with deserialization:
       
       ObjectMapper ob= new ObjectMapper();
       
      // ob.readValue(getResponse.getBody().asString(),UserPojo.class)
       
	}

}
