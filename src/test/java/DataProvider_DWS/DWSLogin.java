package DataProvider_DWS;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import net.bytebuddy.asm.Advice.Return;


public class DWSLogin
{	
	@DataProvider
	public Object [][] sender()
	{
		Object [][] obj = new  Object [3][3];
	
		obj[0][0]= "admin01@gmail.com";
		obj[0][1]= "admin01";
		obj[0][2]= "correct";
		obj[1][0]= "admin02@gmail.com";
		obj[1][1]= "Admin02";
		obj[1][2]= "correct";
		obj[2][0]= "admin01@gmail.com";
		obj[2][1]= "admin";
		obj[2][2]=	"worng";		
		return obj;
	
	}
	@Test(dataProvider = "sender")
	public void login(String user, String password, String credential ) throws InterruptedException
	{
		
	    String homepage= "https://demowebshop.tricentis.com/";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys(user);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		String actual_url = driver.getCurrentUrl();
		if(credential.equals("correct"))
		{
			assertEquals(homepage, actual_url, "Login is unsuccessful and bug is found");
		   //System.out.println("Login is successful");
			Reporter.log("Login is successful", true);//to get this printed in cosole as well as reports
		}
		else
		{
			assertNotEquals(homepage, actual_url, "Login is successful and bug is found");
		   //System.out.println("Login is unsuccessful");
			Reporter.log("Login is unsuccessful", true);//to get this printed in cosole as well as reports
		}
		driver.close();
			
	   
	}
}
