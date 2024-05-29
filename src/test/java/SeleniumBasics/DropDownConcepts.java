package SeleniumBasics;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class DropDownConcepts {
	public static void main(String[]args) throws InterruptedException
	{
		//WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		System.out.println("Page title is: "+driver.getTitle());
	WebElement selectElement=	driver.findElement(By.xpath("//*[contains(@id,'DropDownListCurrency')]"));
	
	//we should have select tag before using Select class, it can be accessed via select tag
	//to select value from Currency dropdown
		Select s=new Select(selectElement);
		
		s.selectByIndex(0);
		System.out.println("selected value by Index is: "+s.getFirstSelectedOption().getText());
		s.selectByValue("AED");//if we have value tag
		System.out.println("selected value by Index is: "+s.getFirstSelectedOption().getText());
		s.selectByVisibleText("USD");
		System.out.println("selected value by Index is: "+s.getFirstSelectedOption().getText());
		s.getAllSelectedOptions();
		
		
		
	//To add 5 Adults from Passengers drop down
		
	WebElement passengerDefault=	driver.findElement(By.id("divpaxinfo"));
		System.out.println("Default selected Passenger value is: "+passengerDefault.getText());
		passengerDefault.click();
		int i=0;
		while(i<4)
		{
		driver.findElement(By.id("hrefIncAdt")).click();
		i++;
		}
		System.out.println("Selected Passenger value is: "+passengerDefault.getText());
		
		
	//Dynamic Drop-down
	//drop downs which are loaded based on user actions are called Dynamic drop down.	
	//In below example, we have to give indexing, as first element would be present under From drop down	
	
		WebElement fromDefaultValue=driver.findElement(By.xpath("//input[@id='ctl00_mainContent_ddl_originStation1_CTXT']"));
		
		WebElement toDefaultValue=driver.findElement(By.xpath("//input[@id='ctl00_mainContent_ddl_destinationStation1_CTXT']"));
		System.out.println("From default option is: "+fromDefaultValue.getText());
		fromDefaultValue.click();
		driver.findElement(By.xpath("//*[text()=' Mumbai (BOM)']")).click();
		Thread.sleep(2000);
		System.out.println("From selected option is: "+fromDefaultValue.getText());
		
		System.out.println("To selected option is: "+toDefaultValue.getText());
		toDefaultValue.click();
		driver.findElement(By.xpath("(//*[text()=' Pune (PNQ)'])[2]")).click();
		//or
		driver.findElement(By.xpath("(//*[@id='ctl00_mainContent_ddl_destinationStation1_CTNR'])//*[text()=' Pune (PNQ)']")).click();
		Thread.sleep(2000);
		System.out.println("To selected option is: "+toDefaultValue.getText());
	
	//AutoSuggestive drop down
	//To validate Country field
		driver.findElement(By.xpath("//*[@id='autosuggest']")).sendKeys("ind");
	List<WebElement> countryAutoSugg=	driver.findElements(By.xpath("//*[@class='ui-menu-item']/a"));
	
	for(int i1=0;i1<countryAutoSugg.size();i1++)
	{
		if(countryAutoSugg.get(i1).getText().equalsIgnoreCase("India"))
		{
			countryAutoSugg.get(i1).click();
			break;
		}
		
	}
	
		//driver.close();
	}

}
