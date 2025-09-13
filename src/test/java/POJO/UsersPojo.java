package POJO;

public class UsersPojo {
	
	public String email;
	public String username;
	public String password;
	public NamePojo name;
	public AddressPojo address;
	public String phone;
	
	public UsersPojo(String email, String username, String password, NamePojo name, AddressPojo address, String phone) {
        this.email = email;
        this.username = username;
        this.password = password;
        this.name = name;
        this.address = address;
        this.phone = phone;
    }

    // Getters and Setters
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public NamePojo getName() { return name; }
    public void setName(NamePojo name) { this.name = name; }

    public AddressPojo getAddress() { return address; }
    public void setAddress(AddressPojo address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
	
	
	
	
	
	

}
