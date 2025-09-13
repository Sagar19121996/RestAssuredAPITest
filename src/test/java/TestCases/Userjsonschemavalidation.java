package TestCases;
import static org.hamcrest.MatcherAssert.*;
import org.testng.annotations.Test;

import Routes.Routesdata;
import io.restassured.module.jsv.JsonSchemaValidator;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
public class Userjsonschemavalidation extends BaseClass{

	@Test
	public void getuserbyid()
	{
		int userid = configreader.getintproperty("userId");
		given()
		   .pathParam("id", userid)
		  
		.when()
		  .get(Routesdata.GET_USER_BY_ID)
		.then()
		   .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("userschema.json"));
		
		   
		
		
	}
	
	
}
