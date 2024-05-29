package PageObjectModel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShoppingCartPage {
	WebDriver driver;
	public ShoppingCartPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//*[@placeholder='Select Country']")
	WebElement Country;
	
	@FindBy(xpath="//*[@type='button']")
	List<WebElement> CountryList;
	
	public void EnterDetails(String CountryName)
	{
		Country.sendKeys(CountryName);
		
		for(WebElement a:CountryList)
		{
			if(a.getText().equalsIgnoreCase(CountryName))
			{
				System.out.println("county name is: "+a.getText());
				a.click();
			}
		}
	}
	

	

}
