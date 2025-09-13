package POJO;

public class ProductPojo {
 
	public String title;
	public double price;
	public String description;
	public String category;
	public String image;
	
	
	//getters and setters
	
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
	
	//constructor 
	public ProductPojo(String title,double price,String description,String category,String image)
	{
		this.title=title;
		this.price=price;
		this.description=description;
		this.category=category;
		this.image=image;
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
