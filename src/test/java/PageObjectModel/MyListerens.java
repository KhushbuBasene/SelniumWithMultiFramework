package PageObjectModel;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Utils.ExtentReportedNG;

public class MyListerens extends BaseTest implements ITestListener {
	
	ExtentReports extent=ExtentReportedNG.getReporterObject();
	ExtentTest test;
	ThreadLocal<ExtentTest> threadTest=new ThreadLocal<ExtentTest>();
	
	 public void onTestStart(ITestResult result)
	 	{			 		    
		  test= extent.createTest(result.getMethod().getMethodName());
		  threadTest.set(test);
		}
	 
	 public  void onTestSuccess(ITestResult result)
	 	{
		 // test.log(Status.PASS, "TestPassed");
		 threadTest.get().log(Status.PASS, "TestPassed");
		}
	 
	 public  void onTestFailure(ITestResult result) 
	 	{
		// test.fail(result.getTestName());
		 threadTest.get().fail(result.getTestName());
		 threadTest.get().fail(result.getThrowable());
		 
		 //screenshot
		 
		try {
			driver=(WebDriver) result.getTestClass().getRealClass().getField("driver")
			.get(result.getInstance());
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		String filePath = null;
		try 
		{
			filePath = getScreenShot(result.getMethod().getMethodName(),driver);
		}
		catch (IOException e) 
		{
			e.printStackTrace();
		}
		threadTest.get().addScreenCaptureFromPath(filePath,result.getMethod().getMethodName());
		
	 	}
	
	 public void onTestSkipped(ITestResult result) {
		    // not implemented
		  }
	 
	 public void onFinish(ITestContext context) {
		 extent.flush();
		  }
}
