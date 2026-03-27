package com.crm.listeners;

import java.io.File;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.crm.BaseClass.DwsLogin;

public class TakeScreenShotWithListeners extends DwsLogin implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("onTestStart");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("on TestSuccess");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		try {
			Thread.sleep(1000);
		}catch(InterruptedException e){
			e.printStackTrace();	
		}
		System.out.println("onTestFailure");
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		String date = LocalDateTime.now().toString().replaceAll(":", "-");
		File from = ts.getScreenshotAs(OutputType.FILE); 
		File to = new File(".\\src\\test\\resources\\Screenshot\\TestCase"+date+".png");
		try {
			FileHandler.copy(from, to);
			Thread.sleep(1000);
		}catch(Exception e) {
			e.printStackTrace();
		}	
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("on TestSkipped");
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("on TestStart");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("on TestFinish");
	}
	
	
	
	

}
