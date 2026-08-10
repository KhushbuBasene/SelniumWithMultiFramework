package CucumberStepDefinition;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import PageObjectModel.BaseTest;
import PageObjectModel.CartPage;
import PageObjectModel.HomePage;
import PageObjectModel.LoginPage;
import Utils.CucumberHooks;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
public class StepDefinition extends BaseTest{
	WebDriver driver;
	LoginPage LoginPage;
	HomePage HomePage;
	CartPage CartPage;
	
	
	@Given("User landed on {string} web page")
	public void user_landed_on_web_page(String Browser) throws IOException
	{
		CucumberHooks hooks=new CucumberHooks();
		driver=hooks.driverInitilaization(Browser);
		LoginPage=new LoginPage(driver);
	}
	
	@Given("User landed on web page")
	public void user_landed_on_web_page() throws IOException
	{
		//driver=driverInitialization();
		driver=OpneUrl();
		LoginPage=new LoginPage(driver);
	}
	@When("User login to webpage with username {string} and password {string}")
	public void user_login_to_webpage_with_username_and_password(String usename,String password)
	{
		
		HomePage=LoginPage.loginToPage(usename,password);
	}
	@When("User login to webpage with username and password")
	public void user_login_to_webpage_with_username_and_password1(DataTable credentials)
	{
		List<Map<String,String>> cred=credentials.asMaps();	
		
		//HomePage=LoginPage.loginToPage(usename,password);
		for(Map<String,String> a:cred)
		{
			HomePage=LoginPage.loginToPage(a.get("username"),a.get("password"));
		}
		
		//OR
		
		String username=cred.get(0).get("username");
		String password=cred.get(0).get("password");
		HomePage=LoginPage.loginToPage(username,password);
	}
	@Then("User verify the error message")
	public void user_verify_the_error_message()
	{
		Assert.assertTrue(LoginPage.ErrorMessageValidation());
	}
	
	@When("User login to webpage with username {string} and password1 {string}")
	public void user_login_to_webpage_with_username_and_password1(String usename1,String password1)
	{
		HomePage=LoginPage.loginToPage(usename1,password1);
	}
	
	
	
	@Then("user should get the list of below modules under home page")
	public void user_should_get_the_list_of_modules_under_home_page(DataTable modules) {
//	List<	List<String> >expected=modules.asList(String.class);
		List<String> expected=modules.asList();
		System.out.println("Expected modules are: "+expected);
		
	/*	List<String> actual=HomePageObject.listOfModules();
		System.out.println("Actual modules are: "+actual);
		
		Assert.assertTrue(expected.containsAll(actual)); */
	    
		List<String> actual=HomePage.listOfModules();
		Assert.assertTrue(expected.containsAll(actual));
	}

	@And("user select product {string} from cart")
	public void user_select_product_from_cart(String product) throws InterruptedException
	{
		HomePage.toFindNumberOfProduct();
		HomePage.addSpecificProduct(product);
	}
			
	@Then("user verify the same product {string} in my cart page")
	public void user_verify_the_same_product_in_my_cart_page(String product) throws InterruptedException
	{
		CartPage=new CartPage(driver);
		String CartProductName1=CartPage.clickOnCartButton(product);
		Assert.assertEquals("ZARA COAT 3", CartProductName1);
	}
	
	@And("User close the browser")
	public void user_close_the_browser()
	{
		driver.quit();;
	}
}
