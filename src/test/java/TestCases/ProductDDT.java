package TestCases;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;

import static org.hamcrest.MatcherAssert.*;
import org.testng.annotations.Test;

import POJO.ProductPojo;
import Payloads.Payload;
import Routes.Routesdata;
import io.restassured.response.Response;
public class ProductDDT extends BaseClass {

	
	@Test(dataProvider = "jsonDataProvider",dataProviderClass =Utils.DataProviders.class)
	public void createanddeleteproduct(Map<String, String> data)
	{
		String title = data.get("title");
		double price = Double.parseDouble(data.get("price"));
		String description = data.get("description");
		String category = data.get("category");
		String image = data.get("image");
		ProductPojo productpojo=new ProductPojo(title, price, description, category, image);
		
		
		
		
		
		 int product_id = given()
		   .contentType("application/json")
		   .body(productpojo) 
		
		.when()
		   .post(Routesdata.CREATE_PRODUCT)
		
		.then()
		  .statusCode(201)
		  .log().body()
		  .extract().response().jsonPath().getInt("id");
		
		
		System.out.println("Created product id is "+product_id);
		
		Response deleteresponse = given()
				                     .pathParam("id", product_id)
				
				.when()
				   .delete(Routesdata.DELETE_PRODUCT)
				
				.then()
				  .log().body()
				  .extract().response();
				
				
				
				System.out.println("Deleted product id is "+product_id);
		
		

				
				
		
		
		
	}
	
	
	
	
	
}
