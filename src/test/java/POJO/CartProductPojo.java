package POJO;

public class CartProductPojo {
	
	
	public int ProductId;
	public int quantity;
	
	public CartProductPojo(int ProductId,int quantity)
	{
		
		this.ProductId=ProductId;
		this.quantity=quantity;
		
		
	}

	public int getProductId() {
		return ProductId;
	}

	public void setProductId(int productId) {
		ProductId = productId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	
	
}
