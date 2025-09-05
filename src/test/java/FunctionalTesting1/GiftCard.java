package FunctionalTesting1;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.crm.BaseClass1_DWS.DWSPage;

public class GiftCard extends DWSPage
{
	@Test
	public void addGiftCard() throws InterruptedException 
	  {
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));  
	   driver.findElement(By.xpath("(//li[@class='inactive'])[7]/a")).click();  //click on Gift Cards
	   driver.findElement(By.linkText("$25 Virtual Gift Card")).click(); //click on $25 virtual gift card product
		 driver.findElement(By.name("giftcard_2.RecipientName")).sendKeys("Shweta");
		 driver.findElement(By.name("giftcard_2.RecipientEmail")).sendKeys("shweta.deshmukh@gmail.com");
		 driver.findElement(By.name("giftcard_2.Message")).sendKeys("Hi");
		 driver.findElement(By.xpath("//input[@value='1']")).clear();
		 driver.findElement(By.xpath("//input[@value='1']")).sendKeys("2");		 
		 driver.findElement(By.xpath("(//input[@type='button'])[2]")).click();
		 Thread.sleep(3000);				 
		 driver.findElement(By.linkText("Shopping cart")).click();	
		   try 
			{
				driver.findElement(By.linkText("$25 Virtual Gift Card"));
				System.out.println("$25 virtual gift card product is successfully added inside in your shopping cart page");			
			} 
			catch (Exception e) 
			{
			    throw new NoSuchElementException("Product is not added successfully"); 
			}
		 
	}	
	
	
		
		


}

	   	   
	 
	  
	   


