package PageObjectModel;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import TestNG.RetryAnalyzer;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class TestClass extends BaseTest{
	
	WebDriver driver;
	@Test(dataProvider="ExcelFileRedaer", retryAnalyzer = RetryAnalyzer.class)
	public void positiveFlow(String Uname, String password) throws InterruptedException, IOException
	{
		
		driver=OpneUrl();
		//login page
		
		LoginPage LoginPage=new LoginPage(driver);
	//	HomePage HomePage=LoginPage.loginToPage("khushbubasene30@gmail.com","Selenium@11");
		HomePage HomePage=LoginPage.loginToPage(Uname,password);
			
		//home page
		
		//HomePage HomePage=new HomePage(driver);
		HomePage.toFindNumberOfProduct();
		HomePage.addSpecificProduct("ZARA COAT 3");
		
		//cart page
		CartPage CartPage=new CartPage(driver);
		String CartProductName1=CartPage.clickOnCartButton("ZARA COAT 3");
		Assert.assertEquals("ZARA COAT 3", CartProductName1);
		Thread.sleep(2000);
		ShoppingCartPage ShoppingCartPage=	CartPage.clickOnCheckOutButton();
		
		//shopping page
		
	//	ShoppingCartPage ShoppingCartPage=new ShoppingCartPage(driver);
		ShoppingCartPage.EnterDetails("india");
		
	}
	@Test(enabled=true)
	public void negativeFlow() throws InterruptedException, IOException
	{
		
		driver=OpneUrl();
		//login page
		
		LoginPage LoginPage=new LoginPage(driver);
		HomePage HomePage=LoginPage.loginToPage("khushbubasene30@gmail.comm","Selenium@11");
			
		Assert.assertFalse(LoginPage.ErrorMessageValidation());
		
	}
	@Test(enabled=false)
	public void name() throws InterruptedException
	{
		String Pname="ZARA COAT 3";
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='card-body']")));
		
		List<WebElement>products=driver.findElements(By.cssSelector("*[class='container'] div[class='row']"));
		//to find no of product and add ZARA-COAT 3
		System.out.println("no of products available are: "+products.size());
		
		List<WebElement>products1=driver.findElements(By.xpath("//*[@class='card-body']"));
		//to find no of product and add ZARA-COAT 3
		System.out.println("no of products available are: "+products1.size());
		
		//to get Products name and select specific product
		List<WebElement> ProductName=driver.findElements(By.xpath("//*[@class='card-body']/*/b"));
		List<WebElement> AddToCart=driver.findElements(By.xpath("//*[text()=' Add To Cart']"));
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
		
		
		//click on cart button
		Thread.sleep(5000);
		driver.findElement(By.xpath("//*[@routerlink='/dashboard/cart']")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='cartSection']/h3")));
		String cartProductName=driver.findElement(By.xpath("//*[@class='cartSection']/h3")).getText();
		System.out.println("Cart product is: "+cartProductName);
		Assert.assertEquals(Pname, cartProductName);
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//*[@type='button'])[2]")).click();
		
		//Shopping cart page
		WebElement Country=driver.findElement(By.xpath("//*[@placeholder='Select Country']"));
		String countryName="india";
		Country.sendKeys(countryName);
		List<WebElement> CountryList=driver.findElements(By.xpath("//*[@type='button']"));
		for(WebElement a:CountryList)
		{
			if(a.getText().equalsIgnoreCase(countryName))
			{
				System.out.println("county name is: "+a.getText());
				a.click();
			}
		}
	}
	
	
	}
	


