package DataProvider_DWS;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class PropertiesCode 
{
	@Test
	public void readProperties() throws IOException 
	{
		Properties prop = new Properties();
		File path = new File("C:\\Users\\prami\\OneDrive\\Desktop\\Automation Script\\com.crm.AdvancedSeleniumPramilaSarode\\src\\test\\resources\\configure.properties");
	    FileInputStream fis = new FileInputStream(path);
		prop.load(fis);
		String url = prop.getProperty("url");
		String user = prop.getProperty("user");
		String password = prop.getProperty("password");
		System.out.println(url);
		System.out.println(user);
		System.out.println(password);		
	}
}
