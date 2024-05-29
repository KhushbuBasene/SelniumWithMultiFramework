package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

public class CartPage extends ReUseableMethods{
	WebDriver driver;
	public CartPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//*[@routerlink='/dashboard/cart']")
	WebElement CartButton;
	
	@FindBy(xpath="//*[@class='cartSection']/h3")
	WebElement CartProductName;
	
	
	@FindBy(xpath="(//*[@type='button'])[2]")
	WebElement CheckOutButton;
	
	By cart=By.xpath("//*[@class='cartSection']/h3");
	
	//click on cart button 
	public String clickOnCartButton(String Pname) throws InterruptedException
	{
	//	Thread.sleep(5000);
		waitForPageLoad();
		try
		{
			CartButton.click();
		}
		catch(Exception e)
		{
			ClickViaJavascript(CartButton);
		}
		WaitTillVisibilityOfElementLocated(cart);
		String CartProductName1=CartProductName.getText();
		System.out.println("Cart product is: "+CartProductName1);
		return CartProductName1;
	}
	//click on checkout
	public ShoppingCartPage clickOnCheckOutButton() throws InterruptedException
	{
		Thread.sleep(2000);
		ScollIntoViewElement(CheckOutButton);
		try
		{
			CheckOutButton.click();
		}
		catch(Exception e)
		{
			ClickViaJavascript(CheckOutButton);
		}
		ShoppingCartPage ShoppingCartPage=new ShoppingCartPage(driver);
		return ShoppingCartPage ;
		
	}


}
