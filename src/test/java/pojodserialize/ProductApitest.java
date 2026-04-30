package pojodserialize;

import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class ProductApitest 
{
	ObjectMapper obj= new ObjectMapper();
	@Test
     public void display()
     {
		
    	 RestAssured.baseURI="https://fakestoreapi.com";
    	  given()
    	 .when()
    	 .get("/products")
    	 .then()
    	 .assertThat()
    	 .statusCode(200);
    	  
    	 // obj.readValue()
    	 
    	
    	
    	    // js.prettyPrint();
     }
}
