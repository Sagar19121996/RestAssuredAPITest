package TestCases;
import static org.hamcrest.MatcherAssert.*;
import org.testng.annotations.Test;

import Routes.Routesdata;
import io.restassured.module.jsv.JsonSchemaValidator;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class Productjsonschemavalidation extends BaseClass {

	@Test
	public void getproductbyid()
	{
		
         given()
		    .pathParam("id", 2)
		
		.when()
		  .get(Routesdata.GET_PRODUCT_BY_ID)
		
		.then()
		  .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("productschema.json"));
         
		
		
	}
	
	
	
	
	
	
}

