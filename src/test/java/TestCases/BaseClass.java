package TestCases;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.PrintStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.joda.time.format.DateTimeFormat;
import org.testng.annotations.BeforeClass;

import Routes.Routesdata;
import Utils.Configreader;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;

public class BaseClass {

	public RequestLoggingFilter reqloggingfilter;
	public ResponseLoggingFilter resploggingfilter;
	public Configreader configreader;
	
	@BeforeClass
	public void projectsetup() throws FileNotFoundException
	{
		//set Base_url
		RestAssured.baseURI=Routesdata.BASE_URL;
		
		//to initialize config.properties file
				configreader=new Configreader();
		
		//to create logs in log folder
		FileOutputStream fos=new FileOutputStream("C:\\Users\\SAGAR JADHAV\\ECLIPSEPRACTICEWORKSPACE\\FakeStoreAPI\\logs\\logsdata.log");
		PrintStream log=new PrintStream(fos);
		reqloggingfilter=new RequestLoggingFilter(log);
		resploggingfilter=new ResponseLoggingFilter(log);
		RestAssured.filters(reqloggingfilter,resploggingfilter);
		
		
		
		
		
	}
	
	
	public boolean checkascendingorder(List<Integer> idlist)
	{
	     
		for(int a=0;a<=idlist.size()-1;a++)
		{
			if(idlist.get(a)<idlist.get(a+1))
			{
				return true;
				
			}
			
			
		}
		
		
		return false;
		
	}
	
	public boolean checkdescendingorder(List<Integer> idlist)
	{
	    
		for(int a=0;a<=idlist.size()-1;a++)
		{
			if(idlist.get(a)>idlist.get(a+1))
			{
				return true;
				
			}
			
			
		}
		
		
		return false;
		
	}
	
	public static DateTimeFormatter formatter=DateTimeFormatter.ofPattern("yyyy-MM-dd");
	public boolean readingcardrange(String start,String end,List<String>datelist)
	{
		LocalDate startdate = LocalDate.parse(start, formatter);
		LocalDate enddate = LocalDate.parse(end, formatter);
		
		for(String cartdate:datelist)
		{
			LocalDate responsedate = LocalDate.parse(cartdate.substring(0, 10),formatter);
			
			if(responsedate.isBefore(startdate)||responsedate.isAfter(enddate))
			{
				return false;
			}
			
			
		}
		
		return true;
	}
	
	
	
	
	
	
}
