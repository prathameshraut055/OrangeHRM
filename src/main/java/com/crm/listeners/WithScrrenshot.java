package com.crm.listeners;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.crm.base.HomePageBase;
import com.crm.javauitlity.GenerateDynamicData;


public class WithScrrenshot extends HomePageBase implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
		
		String name = result.getMethod().getMethodName(); /// this is hold your all method names
		Reporter.log(name +" onTestStart", true);
		
	}
	

	@Override
	public void onTestSuccess(ITestResult result) {
		
		String name = result.getMethod().getMethodName();
		Reporter.log(name +" onTestSuccess", true);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		String name = result.getMethod().getMethodName();
		Reporter.log(name +" is onTestFailure", true);
		String dyanamicName = GenerateDynamicData.nameWithDateAndTime(name);
		TakesScreenshot ts = (TakesScreenshot) driver ;
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File(".\\src\\test\\resources\\Scrrenshots\\"+dyanamicName+".png");
		try {
			FileHandler.copy(from, to);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
		String name = result.getMethod().getMethodName();
		Reporter.log(name +" onTestSkipped", true);
	}

	@Override
	public void onStart(ITestContext context) {
		Reporter.log("onStart", true);
	}

	@Override
	public void onFinish(ITestContext context) {
		Reporter.log("onFinish", true);
	}
}
