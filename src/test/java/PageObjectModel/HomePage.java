package PageObjectModel;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends ReUseableMethods{
	
	public static final Logger LOG = LogManager.getLogger(HomePage.class);
//	public static final Logger LOG1 = LogManager.getLogger(this.getClass().getName());
	
	WebDriver driver;
	public HomePage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	By cart=By.xpath("//*[@class='card-body']");
	
	@FindBy(css="*[class='container'] div[class='row']")
	List<WebElement> products; 
	
	@FindBy(xpath="//*[@class='card-body']")
	List<WebElement> products1; 
	
	@FindBy(xpath="//*[@class='card-body']/*/b")
	List<WebElement> ProductName;
	
	@FindBy(xpath="//*[text()=' Add To Cart']")
	List<WebElement> AddToCart;
	
	//to find no of product
	public void toFindNumberOfProduct()
	{
		WaitTillVisibilityOfElementLocated(cart);
		products1.size();
		System.out.println("no of products available are: "+products1.size());
		LOG.info("no of products available are: "+products1.size());
	}
	
	//to get Products name and select specific product ZARA-COAT 3
	public void addSpecificProduct(String Pname) throws InterruptedException
	{
		ArrayList<String> arrayList=new ArrayList<String>();
		for(WebElement name:ProductName)
		{
			arrayList.add(name.getText());
			if(arrayList.contains(Pname))
			{Thread.sleep(2000);
				AddToCart.get(0).click();
				break;
			}
		}
	System.out.println("Product name under Home page is: "+arrayList);
	}

	
}
