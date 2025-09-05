package Basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HelperMethod1
{
	
			 @Test (priority = -100)
			 public void abc1()
			 {
				System.out.println("run abc1");			
			 }
			 
			 @Test (priority = 1)
			 public void abc2() 
			 {
				System.out.println("run abc2");			
			 }
			 
			 @Test (priority = -16)
			 public void abc() 
			 {
				System.out.println("run abc");			
			 }
			 
				
}
