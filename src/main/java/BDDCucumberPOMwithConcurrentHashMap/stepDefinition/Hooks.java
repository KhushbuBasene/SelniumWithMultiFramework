package BDDCucumberPOMwithConcurrentHashMap.stepDefinition;

import java.io.File;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

//import pageObjectModel.DriverFactory;
import BDDCucumberPOMwithConcurrentHashMap.pageObjectModel.HomePageObject;
import BDDCucumberPOMwithConcurrentHashMap.pageObjectModel.LoginPageObject;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import com.google.common.io.Files;

import BDDCucumberPOMwithConcurrentHashMap.configuration.ConfigReader;
//import gherkin.formatter.Reporter;
import io.cucumber.java.After;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks{
private WebDriver driver;
//private DriverFactory DriverFactory;
private Properties prop;
private ConfigReader configReader;

/*
  public Hooks(Test test) 
  { driver=test.getDriver(); }
 */
 

/*
 * Test testContext;
 * 
 * public Hooks(Test context) { testContext = context; }
 */

 
 	/**
	 * IN Cucumber hooks, for After, order=1 will be executed 1st then order=0
	 * Before, order=0 will be executed 1st then order=1
	 * @param scenario
	 */
	
	
	  @After(order=0) public void quitBrowser() 
	  { 
		  LoginStepTest.getDriver().quit();
	  }
	  
	 
	@After(order=1)
	public void TearDown(Scenario scenario)
	
	{
		if(scenario.isFailed())
		{
	
		String screenshotName= scenario.getName().replaceAll(" ", "_");
		
		TakesScreenshot tk=(TakesScreenshot)driver;
		
		byte[] source=tk.getScreenshotAs(OutputType.BYTES);
		
	//	File destination=new File(System.getProperty("user.dir") + "/target/cucumber-reports/screenshorts/" + screenshotName + ".png");
	//	Files.copy(source, destination);
		
		scenario.attach(source,"image/png", screenshotName);
	
	}
	


	}


}
