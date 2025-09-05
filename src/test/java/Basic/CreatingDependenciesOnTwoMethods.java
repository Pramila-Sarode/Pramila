package Basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CreatingDependenciesOnTwoMethods
{
	@Test (timeOut = 1000)
	 public void dws() throws InterruptedException
	 {
		 WebDriver driver =  new ChromeDriver();
		 driver.manage().window().maximize();
		 Thread.sleep(1000);
		 driver.get("https://demowebshop.tricentis.com/"); 
	 }
	
	@Test 
	 public void bmi() throws InterruptedException
	 {
		 WebDriver driver =  new ChromeDriver();
		 driver.manage().window().maximize();
		 Thread.sleep(1000);
		 driver.get("https://www.mumbaiindians.com/login"); 
	 } 
	
	@Test (dependsOnMethods = {"dws","bmi"})
	 public void csk() throws InterruptedException
	 {
		 WebDriver driver =  new ChromeDriver();
		 driver.manage().window().maximize();
		 Thread.sleep(1000);
		 driver.get("https://www.chennaisuperkings.com/"); 
		 
	 } 
		
	 @Test (dependsOnMethods = "csk")
	 public void rcb() throws InterruptedException
	 {
		 WebDriver driver =  new ChromeDriver();
		 driver.manage().window().maximize();
		 Thread.sleep(1000);
		 driver.get("https://www.royalchallengers.com/"); 
		
	 }
	 

}
