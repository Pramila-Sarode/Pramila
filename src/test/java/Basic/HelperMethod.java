package Basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HelperMethod
{
		 @Test (priority = 1,enabled = false)
		 public void dws() throws InterruptedException
		 {
			 WebDriver driver =  new ChromeDriver();
			 driver.manage().window().maximize();
			 Thread.sleep(1000);
			 driver.get("https://demowebshop.tricentis.com/"); 
		
		 }
		 @Test (priority = 2, invocationCount = 2, threadPoolSize = 2)
		 public void rcb() throws InterruptedException
		 {
			 WebDriver driver =  new ChromeDriver();
			 driver.manage().window().maximize();
			 Thread.sleep(1000);
			 driver.get("https://www.royalchallengers.com/"); 
			
		 }
		 @Test (priority = 3,invocationCount = 2, threadPoolSize = 3)
		 public void mi() throws InterruptedException
		 {
			 WebDriver driver =  new ChromeDriver();
			 driver.manage().window().maximize();
			 Thread.sleep(1000);
			 driver.get("https://www.mumbaiindians.com/login"); 
			 
		 } 
		 
}
