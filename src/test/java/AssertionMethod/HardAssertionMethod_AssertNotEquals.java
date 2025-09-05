package AssertionMethod;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HardAssertionMethod_AssertNotEquals
{
	@Test
	public void dws()
	{
	String expected_url = "https://demowebshop.tricentis.com/";
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get("https://demowebshop.tricentis.com/");
    String actual_url = driver.getCurrentUrl(); 
    assertNotEquals(expected_url, actual_url, "I am in dws page");
    System.out.println(" I am  not in dws page");
    driver.findElement(By.id("small-searchterms")).sendKeys("Jwellery");
    
	}

}
