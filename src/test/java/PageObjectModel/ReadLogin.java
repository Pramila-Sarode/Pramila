package PageObjectModel;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.POM.Login;

public class ReadLogin 
{
	@Test
 public void test1()
 {
	 WebDriver  driver = new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	 Login l = new Login(driver);
	 //These steps are for accessing webElement when you are providing public modifier 	 
	// l.user.sendKeys("Admin");
	// l.password.sendKeys("admin123");
	// l.login_button.click();
	 
	 //This if for security . Webelements are private 	  	 
	 l.username("Admin");
	 l.password("admin123");
	 l.login_button();
	 //driver.close();
	  
 }
}
