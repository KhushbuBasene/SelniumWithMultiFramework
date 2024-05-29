package BDDCucumberPOMwithConcurrentHashMap.testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.DataProvider;

//import io.cucumber.testng.Cucumber;

//import cucumber.api.CucumberOptions;
//@RunWith(Cucumber.class)
@CucumberOptions(
		

		features= {"@target/FailedRerun.txt"},
		glue= {"stepDefinition"},
		plugin= {"pretty","rerun:target/FailedRerun.txt","html:target/cucumber-reports/report.html"},
		//"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
		dryRun=false,
		monochrome=true
				
		)
public class FailedRunner extends AbstractTestNGCucumberTests{
	
	@Override
	@DataProvider(parallel=true)
	public Object[][] scenarios()
	{
		return super.scenarios();
	}

}
