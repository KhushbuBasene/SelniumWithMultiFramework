package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
		public LoginPage(WebDriver driver)
	{
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(id="userEmail")
	private WebElement Username;
	
	@FindBy(id="userPassword")
	private WebElement Password;
	
	@FindBy(css="*[id='login']")
	private WebElement LoginButton;
	
	@FindBy(xpath="//*[text()=' Incorrect email or password. ']")
	private WebElement Error;
	
	
	public HomePage loginToPage(String Uname, String password)
	{
		Username.sendKeys(Uname);
		Password.sendKeys(password);
		LoginButton.click();
		HomePage HomePage=new HomePage(driver);
		return HomePage;
		
	}
	
	public boolean ErrorMessageValidation()
	{
		boolean error=Error.isDisplayed();
		return error;
	}

}
