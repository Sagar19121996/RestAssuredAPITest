package TestCases;
import static org.hamcrest.MatcherAssert.*;
import org.testng.annotations.Test;

import POJO.LoginPojo;
import Payloads.Payload;
import Routes.Routesdata;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class Logintestcases extends BaseClass {

	@Test
	public void loginwithvalidcredentials()
	{
		String username = configreader.getStringproperty("username");
		String password = configreader.getStringproperty("password");
		
		LoginPojo loginpojo=new LoginPojo(username, password);
		
		given() 
		  .contentType("application/json")
		  .body(loginpojo)
		  
		
		.when()
		   .post(Routesdata.LOGIN_USER)
		
		.then()
		   .statusCode(201)
		   .body("token", notNullValue());
		
		
		
		
		
	}
	
	@Test
	public void Loginwithinvalidlogincredentials()
	{
		Payload loginpayload=new Payload();
		LoginPojo logindata = loginpayload.LoginPayload();
		
		given()
		  .contentType("application/json")
		  .body(logindata)
		
		.when()
		   .post(Routesdata.LOGIN_USER)
		
		.then()
		  .statusCode(401)
		  .body(equalTo("username or password is incorrect"));
		  
		
		
		
		
		
		
		
	}
	
	
	
}
