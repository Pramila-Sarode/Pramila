package DataProvider_DWS;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.FileUtility.PropertiesFile;

public class PropertiesCode1 
{
	@Test
	public void readProperties() throws IOException, InterruptedException 
	{
		String url= PropertiesFile.readProperty("url");//PropertiesFile is the File utility class
		String user= PropertiesFile.readProperty("user");
		String password= PropertiesFile.readProperty("password");
			
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
		Thread.sleep(3000);
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys(user);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		driver.close();
	}
	
}
