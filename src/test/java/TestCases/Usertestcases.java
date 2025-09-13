package TestCases;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.List;

import static org.hamcrest.MatcherAssert.*;
import org.testng.annotations.Test;

import POJO.UsersPojo;
import Payloads.Payload;
import Routes.Routesdata;
import io.restassured.response.Response;

public class Usertestcases extends BaseClass {

	public static int newuserid;
	
	@Test(priority=1)
	public void getallusers()
	{
		given()
		  
		.when()
		  .get(Routesdata.GET_ALL_USERS)
		.then()
		   .statusCode(200)
		   .body("size()", greaterThan(0));
		
		   
		
		
	}
	
	@Test(priority=2)
	public void getuserbyid()
	{
		int userid = configreader.getintproperty("userId");
		given()
		   .pathParam("id", userid)
		  
		.when()
		  .get(Routesdata.GET_USER_BY_ID)
		.then()
		   .statusCode(200)
		   .body("id", equalTo(1));
		
		   
		
		
	}
	
	@Test(priority=3)
	public void getuserwithlimit()
	{
		int limit = configreader.getintproperty("limit");
		
		given()
		   .pathParam("limit", limit)
		
		.when()
		   .get(Routesdata.GET_USERS_WITH_LIMIT)
		
		.then()
		   .statusCode(200)
		   .body("size()", equalTo(3));
		
		
		
		
		
	}
	
	
   @Test(priority=4)
	public void getusersinascendingorder()
	{
		
		Response response = given()
		                        .pathParam("order", "asc")
		.when()
		  .get(Routesdata.GET_USERS_SORTED)
		
		.then()
		  .statusCode(200)
		  .extract().response();
		
		List<Integer> idlist = response.jsonPath().getList("id",Integer.class);
		
		boolean status = checkascendingorder(idlist);
		
		assertThat(status, is(true));
		
		
	}
	
	@Test(priority=5)
	public void getusersindescendingorder()
	{
		
		Response response = given()
		                        .pathParam("order", "desc")
		.when()
		  .get(Routesdata.GET_USERS_SORTED)
		
		.then()
		  .statusCode(200)
		  .extract().response();
		
		List<Integer> idlist = response.jsonPath().getList("id",Integer.class);
		
		boolean status = checkdescendingorder(idlist);
		
		assertThat(status, is(true));
		
		
	}
	
	@Test(priority=6)
	public void createanewuser()
	{
		Payload userpayload=new Payload();
		UsersPojo userpayloaddata = userpayload.UsersPayload();
		
		  newuserid=given()
		  .contentType("application/json")
		  .body(userpayloaddata)
		.when()
		   .post(Routesdata.CREATE_USER)
		
		.then()
		   .log().body()
		   .statusCode(201)
		   .extract().response().jsonPath().getInt("id");
		  
		  
		
	}
	
	@Test(priority=7)
	public void updateuser()
	{
		Payload userpayload=new Payload();
		UsersPojo userpayloaddata = userpayload.UsersPayload();
		
		given()
		  .pathParam("id", newuserid)
		  .contentType("application/json")
		  .body(userpayloaddata)
		  
		.when()
		   .put(Routesdata.UPDATE_USER)
		
		.then()
		  .log().body()
		  .statusCode(200)
		  .body("email", equalTo(userpayloaddata.getEmail()));
		
	}
	
	@Test(priority=8)
	public void deleteuser()
	{
		
		
		given()
		  .pathParam("id", newuserid)
		 
		  
		.when()
		   .delete(Routesdata.DELETE_USER)
		
		.then()
		  ;
		  
		
	}
	
	@Test(priority=9)
	public void getcartsbydaterange()
	{
		String start=configreader.getStringproperty("startdate");
		String end=configreader.getStringproperty("enddate");
		
		
		Response response = given()
		  .pathParam("startdate", start)
		  .pathParam("enddate", end)
		
		.when()
		   .get(Routesdata.GET_CARTS_BY_DATE_RANGE)
		
		.then()
		   .statusCode(200)
		   .log().body()
		   .extract().response();
		
		List<String> datelist = response.jsonPath().getList("date",String.class);
		
		boolean result = readingcardrange(start, end, datelist);
		
		assertThat(result,is(true));
		
		
		
		
		
		
		
		
	}
	
	
	
	
}
