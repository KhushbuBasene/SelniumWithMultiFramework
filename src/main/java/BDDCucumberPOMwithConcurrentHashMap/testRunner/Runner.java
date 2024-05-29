package BDDCucumberPOMwithConcurrentHashMap.testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.DataProvider;

//import io.cucumber.testng.Cucumber;

//import cucumber.api.CucumberOptions;
//@RunWith(Cucumber.class)
@CucumberOptions(
		
		features= {"src/main/java/BDDCucumberPOMwithConcurrentHashMap/feature/LoginFeature.feature"},
		glue= {"BDDCucumberPOMwithConcurrentHashMap.stepDefinition"},
		plugin= {"pretty",
				"html:target/cucumber-reports/report.html",
				"rerun:target/FailedRerun.txt",},
		
		//"com.cucumber.listener.ExtentCucumberFormatter:src/main/java/extent-config.xml"
		//"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
		//
		dryRun=false,
		monochrome=true,
		publish=true
		)
public class Runner extends AbstractTestNGCucumberTests{
	
/*	@Override
	@DataProvider(parallel=true)
	public Object[][] scenarios()
	{
		return super.scenarios();
	} */
}


