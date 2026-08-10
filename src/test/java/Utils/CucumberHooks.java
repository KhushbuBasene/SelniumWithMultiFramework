package Utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class CucumberHooks {

	String Browser;
	WebDriver driver;
	
	@Before
	public WebDriver driverInitilaization(String Browser)
	{
		switch(Browser)
		{
		case "Chrome":
		driver=new ChromeDriver();
		break;
				
		case "Edge":
		driver=new EdgeDriver();
		break;
		
		case "FireFox":
		driver=new FirefoxDriver();
		break;
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://rahulshettyacademy.com/client");
		
		return driver;
			
	}
	
	public WebDriver openUrl(String Browser)
	{
		this.Browser=Browser;
		driver.get("https://rahulshettyacademy.com/client");
		return driver;
	}
	
	@After
	public void closeBrowser()
	{
		driver.quit();
	}
	
}
