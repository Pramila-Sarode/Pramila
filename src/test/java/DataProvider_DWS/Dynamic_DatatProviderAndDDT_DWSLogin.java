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

public class Dynamic_DatatProviderAndDDT_DWSLogin 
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
	   	 int row = sh.getPhysicalNumberOfRows();
		 int column = sh.getRow(0).getPhysicalNumberOfCells();
		 System.out.println(row);
		 System.out.println(column);
	 //enter into particualr cell
	   Object [][] obj = new Object [row][column];
	   for (int i = 0;i<obj.length; i++ )
		 {
			 for(int j = 0 ; j <obj.length ; j++)
			 {
				 obj[i][j] = sh.getRow(i).getCell(j).toString();
				 
			 }
		 }  
	   	   	  return obj;
}

@Test(dataProvider = "sender")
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
		Reporter.log("Login is successful", true);//to get this printed in cosole as well as reports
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

	  

	  

	

