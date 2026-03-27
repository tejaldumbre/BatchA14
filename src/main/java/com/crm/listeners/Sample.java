package com.crm.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Sample implements ITestListener{
	
	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("on TestStart");	
	}
	
	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("on TestSuccess");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("on TestFailure");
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

