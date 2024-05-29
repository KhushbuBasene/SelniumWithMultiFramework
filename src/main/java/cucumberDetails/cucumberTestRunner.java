package cucumberDetails;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
features="src/main/java/cucumberDetails/cucumberDetailss.feature",
glue= "cucumberDetails",
plugin= {
		"pretty",
		"html:target/cucumberreport/cucumber.html",
},	
dryRun=false,
monochrome=true,
publish=true
		
)
public class cucumberTestRunner extends AbstractTestNGCucumberTests{

}

