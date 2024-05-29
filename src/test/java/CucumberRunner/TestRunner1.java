package CucumberRunner;

//import java.io.File;
//import java.io.*;
//import org.testng.annotations.AfterClass;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;



//cucumber can not run by itself, so we call calling testng AbstractTestNGCucumberTests to run, 
//in case of plane cucumber report not for extent report etc
@CucumberOptions(features="src/test/java/CucumberFeatureFile",
glue="CucumberStepDefinition",
tags="@tag2",
plugin= {"pretty",
		"html:target/cucumber.html"
		//"com.cucumber.listener.ExtentCucumberFormatter:target/cucumber-reports/report.html"
		},
monochrome=true
)
public class TestRunner1 extends AbstractTestNGCucumberTests{
	/*
	 * @AfterClass public static void writeExtentReport() {
	 * Reporter.loadXMLConfig(new
	 * File(Utils.ConfigFileReader().getReportConfigPath()); }
	 */

}
