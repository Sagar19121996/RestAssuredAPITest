package POJO;

public class AddressPojo {

	/*city:String,
    street:String,
    number:Number,
    zipcode:String,
	 * 	 * 
	 */
	
	public String city;
	public String street;
	public int number;
	public String zipcode;
	public GeolocationPojo geolocation;
	
	public AddressPojo(String city,String street,int number,String zipcode,GeolocationPojo geolocation)
	{
		this.city=city;
		this.street=street;
		this.number=number;
		this.zipcode=zipcode;
		this.geolocation=geolocation;
		
		
	}
	
	
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getStreet() {
		return street;
	}
	public void setStreet(String street) {
		this.street = street;
	}
	public int getNumber() {
		return number;
	}
	public void setNumber(int number) {
		this.number = number;
	}
	public String getZipcode() {
		return zipcode;
	}
	public void setZipcode(String zipcode) {
		this.zipcode = zipcode;
	}
	public GeolocationPojo getGeolocation() {
		return geolocation;
	}
	public void setGeolocation(GeolocationPojo geolocation) {
		this.geolocation = geolocation;
	}
	
	

	
	
	
	
	
	
	
}
