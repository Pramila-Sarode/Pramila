package AssertionMethod;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HardAssertionMethod_AssertNull
{
	@Test
	public void dws()
	{
    ChromeDriver d = new ChromeDriver();
	String expected_homepage = "https://demowebshop.tricentis.com/";
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
    String actual_url1 = driver.getCurrentUrl(); 
    assertEquals(expected_homepage, actual_url1, "I am not in dws page");
    System.out.println(" I am in dws page");
    driver.findElement(By.id("small-searchterms")).sendKeys("Jwellery");
    driver.findElement(By.className("ico-login")).click();
    String actual_url2 = driver.getCurrentUrl();
    assertNotEquals(expected_homepage, actual_url2, "I am not in login page");
    System.out.println("I am in login page");
    driver.navigate().back();
     WebElement good=driver.findElement(By.id("pollanswers-2"));
     good.click();
     assertTrue(good.isSelected()," good is not selected");
     System.out.println("good is selected");
     assertNull(d, "d is not null");
     System.out.println();
        
	}
}
