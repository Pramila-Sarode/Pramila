package com.crm.Listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.crm.BaseClass.OrangeHRM1;

public class ExtentReports_OnMultipleTestCases1  implements ITestListener
{
	
	public static ExtentSparkReporter spark = null;
	public static ExtentReports report = null;
	public static ExtentTest test = null;
	
	
	
	@Override
	public void onTestStart(ITestResult result)
	{
	 String tc_name	= result.getMethod().getMethodName();
	 test= report.createTest(tc_name);
	 test.log(Status.INFO, tc_name + "is onTestStart");
	}

	@Override
	public void onTestSuccess(ITestResult result)
	{
		String tc_name	= result.getMethod().getMethodName();
		test.log(Status.PASS, tc_name + "is Passed");
	
	}

	@Override
	public void onTestFailure(ITestResult result)
	{
		String tc_name	= result.getMethod().getMethodName();
		test.log(Status.FAIL, tc_name + "is Failed");
	}

	@Override
	public void onTestSkipped(ITestResult result) 
	{
		String tc_name	= result.getMethod().getMethodName();
		test.log(Status.SKIP, tc_name + "is Skipped");
	}

	@Override
	public void onStart(ITestContext context) 
	{
		spark=new ExtentSparkReporter(".\\src\\test\\resources\\ExtentReports\\MultipleTestCase.html");
	    spark.config().setDocumentTitle("OrangeHRM");
	    spark.config().setReportName("Pramila");
	    spark.config().setTheme(Theme.DARK);
	    report = new ExtentReports();
	    report.setSystemInfo("Brand","HP");
	    report.setSystemInfo("OS", "Windows-11");
	    report.setSystemInfo("Browser", "Chrome-111");
	    report.attachReporter(spark);   		
	    	    
	}

	@Override
	public void onFinish(ITestContext context) 
	{
		report.flush();
	}
	

	
	
	
}
