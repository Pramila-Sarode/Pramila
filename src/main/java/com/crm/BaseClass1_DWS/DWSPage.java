package com.crm.BaseClass1_DWS;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import com.beust.jcommander.Parameters;
public class DWSPage
{
	public WebDriver driver = null;

	 @BeforeClass
	 public void precondition()
	 {   
		 driver= new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		 driver.get("https://demowebshop.tricentis.com/");
         String expected_url = "https://demowebshop.tricentis.com/";
     	 String actual_url = driver.getCurrentUrl(); 
     	if(expected_url.equals(actual_url))
    	{
    		System.out.println("I am in my targeted page");
    	}
    	else
    	{
    		System.out.println("I am not in my targeted page");
    	
	    }
     }
	 	 
	 @BeforeMethod
	 public void login()
	 {
		 driver.findElement(By.xpath("//a[@class='ico-login']")).click();
		 driver.findElement(By.xpath("//input[@id='Email']")).sendKeys("pramila.sarode03@gmail.com");
		 driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("Admin12");
		 driver.findElement(By.xpath("//input[@class='button-1 login-button']")).click();
	 }
	 
	 @AfterMethod
	 public void logout()
	 {
	 driver.findElement(By.xpath("//a[@class='ico-logout']")).click();
	 
	 }
	 @AfterClass
	 public void postCondition()
	  {
		 driver.quit();
	  }
}


