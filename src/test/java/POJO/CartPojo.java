package POJO;

import java.util.List;

public class CartPojo {

	public int userId;
	public String date;
	public List<CartProductPojo> products;
	
	public CartPojo(int userId,String date,List<CartProductPojo>products)
	{
		this.userId=userId;
		this.date=date;
		this.products=products;
		
		
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public List<CartProductPojo> getProducts() {
		return products;
	}

	public void setProducts(List<CartProductPojo> products) {
		this.products = products;
	}
	
}
