package TestCases;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.MatcherAssert.*;
import java.util.List;

import org.testng.annotations.Test;

import POJO.ProductPojo;
import Payloads.Payload;
import Routes.Routesdata;
import io.restassured.response.Response;

public class Producttestcases extends BaseClass {
	
	public static int Product_id; 

	@Test(priority=1)
	public void getallproducts()
	{
		given()
		
		
		.when()
		  .get(Routesdata.GET_ALL_PRODUCTS)
		
		.then()
		  .statusCode(200)
		  .body("size()", greaterThan(1))
		  .body("[1].title", equalTo("Mens Casual Premium Slim Fit T-Shirts "));
	
	}
	
	@Test(priority=2)
	public void getproductbyid()
	{
		
         given()
		    .pathParam("id", 2)
		
		.when()
		  .get(Routesdata.GET_PRODUCT_BY_ID)
		
		.then()
		  .statusCode(200)
		  .body("id",equalTo(2));
         
		
		
	}
	
	@Test(priority=3)
	public void getproductbylimit()
	{
		
		given()
	      .pathParam("limit", 5)
	
	.when()
	  .get(Routesdata.GET_PRODUCTS_WITH_LIMIT)
	
	.then()
	  .statusCode(200)
	  .body("size()", equalTo(5));
		
		
		
		
		
	}
	
	@Test(priority = 4)
	public void getproductsinascendingorder()
	{
		Response response = given()
		   .pathParam("order", "asc")
		
		.when()
		   .get(Routesdata.GET_PRODUCTS_SORTED)
		.then()
		  .statusCode(200)
		  .extract().response();
		
		List<Integer> idlist = response.jsonPath().getList("id",Integer.class);
		
		boolean arrangementstatus = checkascendingorder(idlist);
		
		assertThat(arrangementstatus,is(true));
		
		
	}
	
	@Test(priority = 5)
	public void getproductsindescendingorder()
	{
		Response response = given()
		   .pathParam("order", "desc")
		
		.when()
		   .get(Routesdata.GET_PRODUCTS_SORTED)
		.then()
		  .statusCode(200)
		  .extract().response();
		
		List<Integer> idlist = response.jsonPath().getList("id",Integer.class);
		
		boolean arrangementstatus = checkdescendingorder(idlist);
		
		assertThat(arrangementstatus,is(true));
		
		
	}
	
	@Test(priority=6)
	public void getallcategories()
	{
		
         given()
		    
		
		.when()
		  .get(Routesdata.GET_ALL_CATEGORIES)
		
		.then()
		  .statusCode(200)
		  .body("[1]", equalTo("jewelery"));
         
		
		
	}
	

	@Test(priority=7)
	public void getproductsbycategories()
	{
		
         given()
           .pathParam("category", "electronics")
		    
		
		.when()
		  .get(Routesdata.GET_PRODUCTS_BY_CATEGORY)
		
		.then()
		  .statusCode(200)
		  .log().body();
         
		
		
	}
	
	@Test(priority=8)
	public void createaproduct()
	{
		
		
		Payload payload=new Payload();
		ProductPojo pojodata = payload.Productpayload();
		Product_id=given()
           .contentType("application/json")
           .body(pojodata)
		    
		
		.when()
		  .post(Routesdata.CREATE_PRODUCT)
		
		.then()
		  .statusCode(201)
		  .body("title", equalTo(pojodata.getTitle()))
		  .extract().response().jsonPath().getInt("id");
         
		
		
	}
	
	@Test(priority=9)
	public void updateaproduct()
	{
		
		
		Payload payload=new Payload();
		ProductPojo pojodata = payload.Productpayload();
         given()
           .pathParam("id", Product_id)
           .contentType("application/json")
           .body(pojodata)
          
		    
     	.when()
		  .put(Routesdata.UPDATE_PRODUCT)
		
		.then()
		  .statusCode(200)
		  .body("title", equalTo(pojodata.getTitle()));
         
		
		
	}
	
	@Test(priority=10)
	public void deleteaproduct()
	{
		
		
		
         given()
           .pathParam("id", Product_id)
           
          
		    
     	.when()
		  .delete(Routesdata.DELETE_PRODUCT)
		
		.then();
		  
	
		  
         
		
		
	}
	
	
	
}
