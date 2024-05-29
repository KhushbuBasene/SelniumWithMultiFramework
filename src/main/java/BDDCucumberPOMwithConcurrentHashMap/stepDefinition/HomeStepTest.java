package BDDCucumberPOMwithConcurrentHashMap.stepDefinition;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

import org.testng.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.google.common.io.Files;
//import com.vimalselvam.cucumber.listener.Reporter;

import io.cucumber.datatable.DataTable;
//import cucumber.api.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

//import pageObjectModel.DriverFactory;
//import pageObjectModel.DriverFactory;
import BDDCucumberPOMwithConcurrentHashMap.pageObjectModel.HomePageObject;
import BDDCucumberPOMwithConcurrentHashMap.pageObjectModel.LoginPageObject;

public class HomeStepTest{
	public WebDriver driver;
	LoginPageObject LoginPageObject = new LoginPageObject(driver);
	HomePageObject HomePageObject=new HomePageObject(driver);
	
	@When("user enter username and password")
	public void user_enter_username_and_password(DataTable credentials) 
	{
		List<Map<String, String>> cred=credentials.asMaps();
		
		String username=cred.get(0).get("username");
		String password=cred.get(0).get("password");
		
		/*for(Map<String, String> e: cred)
		{
			cred.get("username");
			cred.get("username");
		}*/
		
		LoginPageObject.enterCredentials(username, password);
		LoginPageObject.clickOnLoginBUtton();
		
	}
	@When("user mousehover on calender module")
	public void user_mousehover_on_calender_module() throws InterruptedException {
		HomePageObject HomePageObject=new HomePageObject(driver);
		Thread.sleep(3000);
		System.out.println("***inside mouse hover**");
		HomePageObject.homeModuleMousehover();
	}
	
	@Then("user should get the list of modules under home page")
	public void user_should_get_the_list_of_modules_under_home_page(DataTable modules) {
//	List<	List<String> >expected=modules.asList(String.class);
		List<String> expected=modules.asList();
		System.out.println("Expected modules are: "+expected);
		
		List<String> actual=HomePageObject.listOfModules();
		System.out.println("Actual modules are: "+actual);
		
		Assert.assertTrue(expected.containsAll(actual));
	    
	}

	
	  @When("user click on the Calender module") 
	  public void user_verify_the_page() throws Exception
	  {
		  HomePageObject HomePageObject=new HomePageObject(driver);
		  HomePageObject.clickOnCalender();
	  	  
	  }
	  @Then("user click on Title") 
	  public void user_click_on_Title()
	  {
		  HomePageObject HomePageObject=new HomePageObject(driver);
	  	  HomePageObject.clickonTitle();
	  }
	  
	  @Then("user enter the Title") 
	  public void user_enter_the_title(DataTable TitleString)
	  {
		  HomePageObject HomePageObject=new HomePageObject(driver);
		  List<List<String>> l1= TitleString.asLists();
		  HomePageObject.enterTitle(l1.get(0).get(0));
	  }
	  
	  @When("user select start date") 
	  public void user_select_start_date()
	  {
		  HomePageObject HomePageObject=new HomePageObject(driver);
	  
	  HomePageObject.StartDate();
	  }
	   
	  
	  @And("user click on Save") 
	  public void user_click_on_save() 
	  {   
		  HomePageObject HomePageObject=new HomePageObject(driver);
	  HomePageObject.ClickOnSave();
	  
	  }
	  
	 }

