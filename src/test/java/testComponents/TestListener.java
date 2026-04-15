package testComponents;

import java.io.IOException;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import flipkart.utils.ExtentReporterNG;

public class TestListener extends BaseTest implements ITestListener{
	
	ExtentReports extent = ExtentReporterNG.getReportObject();
	
	ExtentTest test;
	
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
	
	@Override
	public void onTestStart(ITestResult result) {
		test = extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test);
	}
	
	@Override
	public void onTestSuccess(ITestResult result) {
		extentTest.get().pass("Passed");
	}
	
	
	@Override
	public void onTestFailure(ITestResult result) {
		extentTest.get().fail(result.getThrowable());
		String testName = result.getMethod().getMethodName();
		try {
			String screenShotPath = getScreenshot(testName);
			extentTest.get().addScreenCaptureFromPath(screenShotPath,testName);
		}
		catch (IOException e){
			e.printStackTrace();
		}
	}
	
	@Override
	public void onFinish(org.testng.ITestContext context) {
		extent.flush();
	}

}

