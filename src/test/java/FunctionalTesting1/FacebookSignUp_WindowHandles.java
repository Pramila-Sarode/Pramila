package FunctionalTesting1;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import com.crm.BaseClass1_DWS.DWSPage;


public class FacebookSignUp_WindowHandles extends DWSPage
{
	@Test
	public void FacebookSignup() throws InterruptedException
	{
		
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30)); 
	String expected_url= "https://demowebshop.tricentis.com/";
	driver.manage().window().maximize();		
	Thread.sleep(2000);
	driver.get("https://demowebshop.tricentis.com/");
	String actual_url = driver.getCurrentUrl();
	
	if(expected_url.equals(actual_url))
	{	
	 System.out.println("I am in my targeted page.");   
	}
	
	Actions act = new Actions(driver);
	act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_UP).perform();
    
	
 List<WebElement> links = driver.findElements(By.xpath("//a[@target='_blank']"));
 for(WebElement eachlink:links)
 {
	 eachlink.click();
 }
	Set<String> windowIDS = driver.getWindowHandles();
	for(String WinId:windowIDS)
	{
		String title = driver.switchTo().window(WinId).getTitle();
		
		if(title.equals("NopCommerce | Facebook"))
		{			
		    driver.findElement(By.xpath("//span[text()='Create new account']")).click();
		    Set<String> windowIDS2 = driver.getWindowHandles();
			for(String WinId2:windowIDS2)
			{
				String title2 = driver.switchTo().window(WinId2).getTitle();
				
			if(title2.equals("Sign up for Facebook"))
			{   
		    driver.findElement(By.xpath("//input[@aria-label='First name']")).sendKeys("Pramila");
			driver.findElement(By.cssSelector("input[aria-label='Surname']")).sendKeys("Sarode");
			driver.findElement(By.cssSelector("select[aria-label='Day']")).sendKeys("2");// 
			driver.findElement(By.cssSelector("select[aria-label='Month']")).sendKeys("April");
			driver.findElement(By.cssSelector("select[aria-label='Year']")).sendKeys("1980");
			driver.findElement(By.cssSelector("input[value='1']")).click();
			driver.findElement(By.cssSelector("input[aria-label='Mobile number or email address']")).sendKeys("9028528909");
			driver.findElement(By.cssSelector("input[type='password']")).sendKeys("Admin1@");
			driver.close();		
			  
				Set<String> childsIDs =driver.getWindowHandles();
				List<String> windowList = new ArrayList(childsIDs);
			     System.out.println(childsIDs);//both childs and parent 
			   String WinID1 =  windowList.get(0);
			   String WinID2 =  windowList.get(1);
			   String WinID3 =  windowList.get(2);
			   String WinID4 =  windowList.get(3);
			   String WinID5 =  windowList.get(4);
			   driver.switchTo().window(WinID1);
			   System.out.println(driver.getTitle());
			   act.keyDown(Keys.PAGE_UP).keyDown(Keys.PAGE_DOWN).perform(); 	
		  }	
		}
	}
  }
}
	
}
	




