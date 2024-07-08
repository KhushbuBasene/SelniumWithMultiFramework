package SeleniumBasics;
import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
public class Shadow_DOM {
	
	public static WebDriver driver;
	
/*	@Test(priority=1)
	public static WebDriver test()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://books-pwakit.appspot.com/");
		
	SearchContext MainRoot=	driver.findElement(By.cssSelector("book-app[apptitle=BOOKS]")).getShadowRoot();
/*	 MainRoot.findElement(By.cssSelector("app-header[effects=waterfall]")).getShadowRoot()
	.findElement(By.cssSelector("app-toolbar[class=toolbar-bottom]")).getShadowRoot()
	 .findElement(By.cssSelector("book-input-decorator")).getShadowRoot()
	.findElement(By.id("input")).sendKeys("Learning Shadow Root"); */
	
/*	MainRoot.findElement(By.cssSelector("#input")).sendKeys("Learning Shadow Root");
	return driver;

		
	}
	@Test(priority=2)
	public static void shadowDOM()
	{
		driver.manage().window().maximize();
		
		driver.get("chrome://settings/appearance");
		
		driver.findElement(By.cssSelector("settings-ui")).getShadowRoot()
		.findElement(By.cssSelector("#control")).click();
		
	} */
	
	public static void main(String [] args)
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("chrome://settings/appearance");
		
		driver.findElement(By.tagName("settings-ui")).getShadowRoot()
		.findElement(By.cssSelector("#main")).getShadowRoot()
		.findElement(By.cssSelector(".cr-centered-card-container")).getShadowRoot()
		.findElement(By.cssSelector("settings-section[page-title='Appearance']"))
		.findElement(By.tagName("settings-appearance-page")).getShadowRoot()
	//	.findElement(By.cssSelector("#pages")).getShadowRoot()
		.findElement(By.cssSelector("settings-toggle-button[label='Show home button']")).getShadowRoot()
		.findElement(By.cssSelector("#control")).click();
	}
	

}
