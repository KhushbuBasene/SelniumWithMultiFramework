package CucumberStepDefinition;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import PageObjectModel.BaseTest;
import PageObjectModel.CartPage;
import PageObjectModel.HomePage;
import PageObjectModel.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition extends BaseTest{
	WebDriver driver;
	LoginPage LoginPage;
	HomePage HomePage;
	CartPage CartPage;
	
	@Given("^User landed on web page$")
	public void user_landed_on_web_page() throws IOException
	{
		driver=driverInitialization();
		driver=OpneUrl();
		LoginPage=new LoginPage(driver);
	}
	
	@When("User login to webpage with username {string} and password {string}")
	public void user_login_to_webpage_with_username_and_password(String usename,String password)
	{
		
		HomePage=LoginPage.loginToPage(usename,password);
	}
	
	@Then("User verify the error message")
	public void user_verify_the_error_message()
	{
		Assert.assertTrue(LoginPage.ErrorMessageValidation());
	}
	
	@When("^User login to webpage with username (.+) and password1 (.+)$")
	public void user_login_to_webpage_with_username_and_password1(String usename1,String password1)
	{
		HomePage=LoginPage.loginToPage(usename1,password1);
	}
	
	@And("^user select product (.+) from cart$")
	public void user_select_product_from_cart(String product) throws InterruptedException
	{
		HomePage.toFindNumberOfProduct();
		HomePage.addSpecificProduct(product);
	}
			
	@Then("^user verify the same product (.+) in my cart page$")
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
