package ExtentReportsMethods;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;


public class Simple 
{
	@Test
 public void testCase1()
 {
		        //1. Create ExtentSparkReporter
				ExtentSparkReporter spark = new ExtentSparkReporter(".\\src\\test\\resources\\ExtentReports\\Simple.html");
				//2. set configuration for ExtentSparkReporter
				spark.config().setDocumentTitle("OrangeHRM");
				spark.config().setReportName("Pramila");
				spark.config().setTheme(Theme.DARK);
				//3. Create ExtentReports
				ExtentReports report = new ExtentReports();
				//4. Set system info to the ExtentReport
				report.setSystemInfo("Brand", "Lenovo");
				report.setSystemInfo("OS", "windows-11");
				report.setSystemInfo("Browser", "Chrome");
				//5. Attach ExtentSparkReport to the ExtentReport
				report.attachReporter(spark);
				//6. Create or attach the test cases	
				ExtentTest test = report.createTest("testCase1");
				
				//Status in ExtentReports info,pass,fail,skip,warning. Here I am using INFO staus 
				test.log(Status.INFO, "Open browser");
				test.log(Status.INFO, "Maximize browser");
				test.log(Status.INFO, "Enter into browser");
				test.log(Status.INFO, "Close");
				
				//7. Push all the details to the report
				report.flush();
				
				
	
  
 }

}
