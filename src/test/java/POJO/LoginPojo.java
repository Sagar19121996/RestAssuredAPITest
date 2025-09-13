package POJO;

public class LoginPojo {

	public String username;
	public String password;
	
	public LoginPojo(String username,String password)
	{
		this.username=username;
		this.password=password;
		
	}
	
	
	
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	
	
	
}
