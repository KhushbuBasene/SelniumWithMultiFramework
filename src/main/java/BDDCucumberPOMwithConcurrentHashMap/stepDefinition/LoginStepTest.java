package BDDCucumberPOMwithConcurrentHashMap.stepDefinition;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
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
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import com.google.common.io.Files;
//import com.vimalselvam.cucumber.listener.Reporter;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
///import io.github.bonigarcia.wdm.WebDriverManager;
//import pageObjectModel.DriverFactory;
//import pageObjectModel.DriverFactory;
import BDDCucumberPOMwithConcurrentHashMap.pageObjectModel.HomePageObject;
import BDDCucumberPOMwithConcurrentHashMap.pageObjectModel.LoginPageObject;

public class LoginStepTest {

	public WebDriver driver;
	//public DriverFactory BrowserFactory;
//	pageObjectModel.LoginPageObject LoginPageObject = new pageObjectModel.LoginPageObject(driver);

	LoginPageObject LoginPageObject = new LoginPageObject(driver);
	HomePageObject HomePageObject=new HomePageObject(driver);

	public static ConcurrentHashMap<String, WebDriver> driverThreadMap=new  ConcurrentHashMap<String, WebDriver>();


	public static String getThreadName()
	{
		return Thread.currentThread().getName()+"-"+Thread.currentThread().getId();
	}

	public static WebDriver getDriver()
	{
		return driverThreadMap.get(getThreadName());
	}
//	public static ConcurrentHashMap<String, HomePageObject> HomePageObjects=new  ConcurrentHashMap<String, HomePageObject>();
//	public static ConcurrentHashMap<String, LoginPageObject> LoginPageObjects=new  ConcurrentHashMap<String, LoginPageObject>();


	/*
	 * public static String getThreadName() { return
	 * Thread.currentThread().getName()+"-"+Thread.currentThread().getId(); }
	 * 
	 * public static WebDriver getDriver() { return
	 * driverThreadMap.get(driverThreadMap); }
	 * 
	 * public static ConcurrentHashMap<String, WebDriver> driverThreadMap= new
	 * ConcurrentHashMap<String, WebDriver>();
	 */

	@BeforeClass
//	@Parameters("Broswer")
	@Given("^user is in crm home page (.+)$")
	// @Given("^user is in crm home page1 (.+)$")
	public WebDriver user_is_in_crm_home_page(String Browser) {

		// Write code here that turns the phrase above into concrete actions
		/*
		 * switch(Browser) { case "Chrome": WebDriverManager.chromedriver().setup();
		 * 
		 * driver=new ChromeDriver();
		 * 
		 * driver.get("https://freecrm.com/"); driver.manage().window().maximize();
		 * driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		 */

		// driverThreadMap.put(getThreadName(), driver);

		// LoginPageObject=new pageObjectModel.LoginPageObject(driver);
		/*
		 * LoginPageObject.Login.click();
		 * LoginPageObject.Email.sendKeys("khuss009@gmail.com");
		 * LoginPageObject.Password.sendKeys("Password@77");
		 * LoginPageObject.Login1.click();
		 */
		// driver.get("https://freecrm.com/");
		{
			//WebDriver driver=null;
			System.out.println("Broswer value is: " +Browser);
			
			if(Browser.equalsIgnoreCase("Chrome"))
			{	
			//	WebDriverManager.chromedriver().setup();
				driver=new ChromeDriver();
			}

			else if(Browser.equalsIgnoreCase("Edge"))
			{
			//	WebDriverManager.edgedriver().setup();
				driver=new EdgeDriver();
			}
			
			else
			{
				System.out.println("Please pass the correct browser");
			}
			driver.get("https://freecrm.com/"); 
			
			driver.manage().window().maximize();
			driver.manage().deleteAllCookies();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
			
			return driver;
	//		LoginPageObjects.put(getThreadName(), LoginPageObject);
	//		HomePageObjects.put(getThreadName(), HomePageObject);
		}

		// int i=9/0; }
	}

	@Then("page title should be {string}")
	// @Then("^page title should be \"(.*)\"$")
	public void page_title_should_be(String Pagetitle) {
		LoginPageObject LoginPageObject = new LoginPageObject(driver);
		String loginpageTile = LoginPageObject.getLoginPageTitle();
		System.out.println("login page title is: " + loginpageTile);

		Assert.assertTrue(loginpageTile.equals(Pagetitle));

	}

	@When("user click on login link")
	public void user_click_on_login_link() {
		LoginPageObject LoginPageObject = new LoginPageObject(driver);
		LoginPageObject.clickOnLoginLink();
	}

	// {string} {int} {float} is cucumber expression
	@And("user enter username {string} and password {string}")
	public void user_enter_username(String Username, String Password) {
		LoginPageObject LoginPageObject = new LoginPageObject(driver);
		LoginPageObject.enterCredentials(Username, Password);
		LoginPageObject.clickOnLoginBUtton();
	}

	@And("user click on Login button")
	public void user_click_on_login_button() throws InterruptedException {
		LoginPageObject LoginPageObject = new LoginPageObject(driver);
		Thread.sleep(3000);
		LoginPageObject.clickOnLoginBUtton();
		System.out.println("clicked on login button");
	}

}
