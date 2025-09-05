package com.crm.Listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.crm.BaseClass.OrangeHRM1;

public class ExtentReports_OnMultipleTestCases extends OrangeHRM1 implements ITestListener
{
	@Override
	public void onTestStart(ITestResult result)
	{
	 String tc_name	= result.getMethod().getMethodName();
	 Reporter.log(tc_name+": onTestStart", true);
	}

	@Override
	public void onTestSuccess(ITestResult result)
	{
		String tc_name	= result.getMethod().getMethodName();
		Reporter.log(tc_name+": onTestSuccess", true);
	}

	@Override
	public void onTestFailure(ITestResult result)
	{
		String tc_name	= result.getMethod().getMethodName();
		Reporter.log(tc_name+": onTestFailure", true);
	}

	@Override
	public void onTestSkipped(ITestResult result) 
	{
		String tc_name	= result.getMethod().getMethodName();
		Reporter.log(tc_name+": onTestSkipped", true);
	}

	@Override
	public void onStart(ITestContext context) 
	{
		Reporter.log("onStart", true);
	}

	@Override
	public void onFinish(ITestContext context) 
	{
		Reporter.log("onTestStart", true);
	}
	

	
	
	
}
