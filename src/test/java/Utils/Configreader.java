package Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Configreader {

	public Properties properties;
	public static String Config_path="C:\\Users\\SAGAR JADHAV\\ECLIPSEPRACTICEWORKSPACE\\FakeStoreAPI\\src\\test\\resources\\config.properties";
	
	public Configreader()
	{
		properties=new Properties();
		try {
			FileInputStream fileinputstream=new FileInputStream(Config_path);
			properties.load(fileinputstream);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
		}
		
	}
	
	public int getintproperty(String key)
	{
		return  Integer.parseInt(properties.getProperty(key));
		
		
	}
	
	public String getStringproperty(String key)
	{
		return properties.getProperty(key);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
