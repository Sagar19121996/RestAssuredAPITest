package TestCases;
import static org.hamcrest.MatcherAssert.*;
import org.testng.annotations.Test;

import Routes.Routesdata;
import io.restassured.module.jsv.JsonSchemaValidator;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
public class Cartjsonschemavalidation extends BaseClass {
	
	
	@Test
	public void getcartsbyid()
	{
		int cartId = configreader.getintproperty("cartId");
		
		given()
		  .pathParam("id", cartId)
		.when()
		  .get(Routesdata.GET_CART_BY_ID)
		
		.then()
		  .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("cartschema.json"));
		
		
		
		
		
	}
	

}
