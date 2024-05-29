package BDDCucumberPOMwithConcurrentHashMap.pageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class LoginPageObject{
	/**
	 * creating the reference so that we can hold the driver in this variable
	 */
	private WebDriver driver;
	
	//2. constructor of page class
	public LoginPageObject(WebDriver driver)
	{
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	//1. locators
	@FindBy(how=How.XPATH, using="//*[@href='https://ui.freecrm.com']")
	private WebElement Login;
	

	@FindBy(how=How.XPATH, using="//*[@name='email']")
	private WebElement Email;
	

	@FindBy(how=How.XPATH, using="//*[@name='password']")
	private WebElement Password;
	

	@FindBy(how=How.XPATH, using="(//*[contains(text(),'Login')])[1]")
	private WebElement Login1;
	
	private By login12=By.xpath("//*[@href='https://ui.cogmento.com']");
	
	//3. page actions: feature(behavior) of the page in the form of method:
	
	
	public String getLoginPageTitle()
	{
		return driver.getTitle();		
		
	}
	
	public boolean isLoginLinkDisplayed()
	{
		return Login.isDisplayed();
	}
	
	public void clickOnLoginLink()
	{
		Login.click();
	}
	
	public void enterCredentials(String Username, String password)
	{
		Email.sendKeys(Username);
		Password.sendKeys(password);
	}
	
	public void clickOnLoginBUtton()
	{
		/*
		 * Actions act=new Actions(driver);
		 * act.moveToElement(Login1).click().build().perform();
		 */
		Login1.click();
		//return new HomePageObject(driver);
	}

}
