package utils;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class Listeners implements ITestListener {

	public void onTestStart(ITestResult result) {
		
	Reporter.log("Test started successful");
	
	}

	public void onTestFailure(ITestResult result) {
		
		Reporter.log("Test Failed");
	}

	
	
}
