package TestCases;
import static org.hamcrest.MatcherAssert.*;
import org.testng.annotations.Test;

import POJO.CartPojo;
import Payloads.Payload;
import Routes.Routesdata;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.List;
public class Carttestcases extends BaseClass{

	public static int cartid;
	@Test(priority=1)
	public void getallcarts()
	{
		given()
		
		.when()
		  .get(Routesdata.GET_ALL_CARTS)
		
		.then()
		  .body("size()", greaterThan(1))
		  .statusCode(200);
		  
		
		
		
		
		
	}
	
	@Test(priority=2)
	public void getcartsbyid()
	{
		int cartId = configreader.getintproperty("cartId");
		
		given()
		  .pathParam("id", cartId)
		.when()
		  .get(Routesdata.GET_CART_BY_ID)
		
		.then()
		  .statusCode(200)
		  .body("id", equalTo(1));
		
		
		
		
		
	}
	
	@Test(priority=3)
	public void getusercarts()
	{
		int userId = configreader.getintproperty("userId");
		
		given()
		  .pathParam("userId", userId)
		.when()
		  .get(Routesdata.GET_USER_CART)
		
		.then()
		  .statusCode(200)
		  .body("[0].userId",equalTo(1))
		  .body("[1].userId",equalTo(1));
		  
		
		
		
		
		
	}
	
	@Test(priority=4)
	public void getcartswithlimit()
	{
		int limit=configreader.getintproperty("limit");
		
		given()
		   .pathParam("limit", limit)
		.when()
		   .get(Routesdata.GET_CARTS_WITH_LIMIT)
		
		.then()
		  .statusCode(200)
		  .body("size()", equalTo(3));
		
		
		
		
		
		
	}
	
	
	@Test(priority=5)
	public void getcartssortedinascending()
	{
		Response response = given() 
		   .pathParam("order", "asc")
		.when()
		  .get(Routesdata.GET_CARTS_SORTED)
		
		.then()
		   .statusCode(200)
		   .extract().response();
		 
            List<Integer> idlist = response.jsonPath().getList("id",Integer.class);
		
           boolean status = checkascendingorder(idlist);
            
            assertThat(status, is(true));
		
		
		
	}
	
		@Test(priority=6)
	public void getcartssortedindescending()
	{
		Response response = given() 
		   .pathParam("order", "desc")
		.when()
		  .get(Routesdata.GET_CARTS_SORTED)
		
		.then()
		   .statusCode(200)
		   .extract().response();
		 
            List<Integer> idlist = response.jsonPath().getList("id",Integer.class);
		
           boolean status = checkdescendingorder(idlist);
            
            assertThat(status, is(true));
		
		
		
		
	}
	
	@Test(priority=7)
	public void createanewcart()
	{
		
		 Payload cartpayload=new Payload();
		 CartPojo cartpayloaddata = cartpayload.CartPayload(1);
		
		cartid=given()
		 .contentType("application/json")
		 .body(cartpayloaddata)
		.when()
		   .post(Routesdata.CREATE_CART)
		
		.then()
		  .statusCode(201)
		  .extract().response().jsonPath().getInt("id");
		  
		
		
		
		
		
	}
	
	@Test(priority=8)
	public void updatecart()
	{
		
		
		 Payload cartpayload=new Payload();
		 CartPojo cartpayloaddata = cartpayload.CartPayload(1);
		
		given()
		 .contentType("application/json")
		 .body(cartpayloaddata)
		 .pathParam("id", cartid)
		.when()
		   .put(Routesdata.UPDATE_CART)
		
		.then()
		  .statusCode(200)
		  .body("userId",equalTo(cartpayloaddata.getUserId()));
		
		
		
		
	}
	
	@Test(priority=9)
	public void deletecart()
	{
		given()
		 .pathParam("id", cartid)
		.when()
		  .delete(Routesdata.DELETE_CART)
		
		.then()
		  ;
		
		
		
		
	}
	
}
