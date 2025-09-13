package Payloads;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Random;

import com.github.javafaker.Faker;

import POJO.AddressPojo;
import POJO.CartPojo;
import POJO.CartProductPojo;
import POJO.GeolocationPojo;
import POJO.LoginPojo;
import POJO.NamePojo;
import POJO.ProductPojo;
import POJO.UsersPojo;

public class Payload {

	Faker faker=new Faker();
	Random random=new Random();
	public String Categories[]= {"electronics", "furniture", "clothing", "books", "beauty"};
	
	public ProductPojo Productpayload()
	{
		
		String title = faker.commerce().productName();
		double price = Double.parseDouble(faker.commerce().price());
		String description = faker.lorem().sentence();
		String category=Categories[random.nextInt(Categories.length)];
		String image="http://example.com/";
		
		ProductPojo pojo=new ProductPojo(title, price, description, category, image);
		return pojo;
		
	}
	
	
	public UsersPojo UsersPayload()
	{
		String email=faker.internet().emailAddress();
		String username=faker.name().username();
		String password=faker.internet().password();
		String firstname=faker.name().firstName();
		String lastname=faker.name().lastName();
		NamePojo namepojo=new NamePojo(firstname, lastname);
		String lat=faker.address().latitude();
		String lng=faker.address().longitude();
		GeolocationPojo geolocationpojo=new GeolocationPojo(lat, lng);
		String city=faker.address().city();
		String street=faker.address().streetName();
		 int number=random.nextInt(100);
		 String zipcode=faker.address().zipCode();
		 AddressPojo addresspojo=new AddressPojo(city, street, number, zipcode, geolocationpojo);
		 String phone=faker.phoneNumber().cellPhone();
		 UsersPojo userpojo=new UsersPojo(email, username, password, namepojo, addresspojo,phone );
		
		return userpojo;
		
		
		
	}
	
	public CartPojo CartPayload(int userId)
	{
		int productId=random.nextInt(100)+1;
		int quantity=random.nextInt(100)+1;
		CartProductPojo cartproductpojo=new CartProductPojo(productId, quantity);
		
		SimpleDateFormat dateformat=new SimpleDateFormat("yyyy-MM-dd",Locale.ENGLISH);
		Date date=new Date();
		String newdate = dateformat.format(date);
		List<CartProductPojo>cartlist=new ArrayList<CartProductPojo>();
		cartlist.add(cartproductpojo);
		
		CartPojo cartpojo=new CartPojo(userId, newdate,cartlist );
		
		return cartpojo;
		
		
	}
	
	
	public LoginPojo LoginPayload()
	{
		String username=faker.name().username();
		String password=faker.internet().password();
		
		LoginPojo loginpojo=new LoginPojo(username, password);
		return loginpojo;
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
}
