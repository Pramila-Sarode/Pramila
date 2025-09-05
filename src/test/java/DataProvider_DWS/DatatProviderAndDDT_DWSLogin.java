package DataProvider_DWS;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DatatProviderAndDDT_DWSLogin 
{
	
	@DataProvider
	public Object [][] sender() throws EncryptedDocumentException, IOException
	{
	 //create connection to excel file 
       FileInputStream fis = new FileInputStream("C:\\Users\\prami\\OneDrive\\Desktop\\Manual test cases\\DPAndDDT.xlsx"); //saving file to local drive
	// FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\EmailPassword.xlsx"); //saving file in project report. It is always recommended
	 
	 //enter into particular excel file 
	   Workbook wb = WorkbookFactory.create(fis);
	 //enter into particular shee 
	   Sheet sh = wb.getSheet("Sheet1");
	 //enter into particualr cell
	   Object [][] obj = new Object [3][3];
	  obj[0][0] = sh.getRow(0).getCell(0).toString();
	  obj[0][1] = sh.getRow(0).getCell(1).toString();
	  obj[0][2] = sh.getRow(0).getCell(2).toString();
	  obj[1][0] = sh.getRow(1).getCell(0).toString();
	  obj[1][1] = sh.getRow(1).getCell(1).toString();
	  obj[1][2] = sh.getRow(1).getCell(2).toString();
	  obj[2][0] = sh.getRow(2).getCell(0).toString();
	  obj[2][1] = sh.getRow(2).getCell(1).toString();
	  obj[2][2] = sh.getRow(2).getCell(2).toString();
	 
	  return obj;
}

@Test(dataProvider = "sender") // receiver method
public void login(String user, String password, String credential) throws InterruptedException
{
	
    String homepage= "https://demowebshop.tricentis.com/";
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(3000);
	driver.findElement(By.className("ico-login")).click();
	driver.findElement(By.id("Email")).sendKeys(user);
	driver.findElement(By.id("Password")).sendKeys(password);
	driver.findElement(By.cssSelector(".button-1.login-button")).click();
	String actual_url = driver.getCurrentUrl();
	if(credential.equals("correct"))
	{
		assertEquals(homepage, actual_url, "Login is unsuccessful and bug is found");
	   //System.out.println("Login is successful");
		Reporter.log("Login is successful", true);//to get this printed in cosole as well as in reports
	}
	else
	{
		assertNotEquals(homepage, actual_url, "Login is successful and bug is found");
	   //System.out.println("Login is unsuccessful");
		Reporter.log("Login is unsuccessful", true);//to get this printed in cosole as well as reports
	}
	driver.close();
		
   
}
}

	  

	  

	
