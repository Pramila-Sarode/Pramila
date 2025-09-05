package FunctionalTesting;

import java.time.Duration;

import com.crm.BaseClass.OrangeHRM1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;



public class HomePage extends OrangeHRM1
{
  @Test (priority = 0)
   public void SearchTime() throws InterruptedException 
  {
   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
   driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("Time");
   Thread.sleep(2000);
   WebElement time = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Time']")));
   time.click();
   Thread.sleep(2000);
   }

  @Test (priority = 1)
  public void assignLeave()
  {
   	driver.findElement(By.xpath("//button[@title='Assign Leave']")).click();
  }
  
  @Test (priority = 2)
  public void clickOrangeHRMLink()
  {
	  Actions act = new Actions(driver);	  
	  act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_UP).perform();
	  driver.findElement(By.linkText("OrangeHRM, Inc")).click();
  }
  
   
}


