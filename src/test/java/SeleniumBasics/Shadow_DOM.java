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
	
	public static String getShadowDOMText()
	{
		return driver.findElement(By.cssSelector("#shadow_host")).getShadowRoot()
		.findElement(By.cssSelector("#nested_shadow_host")).getShadowRoot()
		.findElement(By.cssSelector("#nested_shadow_content div")).getText();
		//.findElement(By.xpath("//*[@id='nested_shadow_content']//div")).getText(); --->> xpath wont work in  shadow dom element
	}
	
	public static void main(String [] args)
	{
		/*
		 * DOM inside DOM is called Shadow DOM.
		 * Its a web technology --> to handle the load on the pages --> to increae the performace --> Diff.DOM Diff.Pages
		 * x-path wont work inside shadow DOM
		 * only using css selector, we can locate the element.
		 * Main document == Main DOM
		 */
		
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://dev.automationtesting.in/shadow-dom");
		
		String SimpleShadowRoot=driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot()
								.findElement(By.cssSelector("#shadow-element")).getText();
		
		System.out.println(SimpleShadowRoot);
		
		String NestedShadowRoot=driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot()
								.findElement(By.cssSelector("#inner-shadow-dom")).getShadowRoot()
								.findElement(By.cssSelector("#nested-shadow-element")).getText();
		
		System.out.println(NestedShadowRoot);
		
		String multNestedShadowDOM=driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot()
									.findElement(By.cssSelector("#inner-shadow-dom")).getShadowRoot()
									.findElement(By.cssSelector("#nested-shadow-dom")).getShadowRoot()
									.findElement(By.cssSelector("#multi-nested-shadow-element")).getText();
		
		System.out.println(multNestedShadowDOM);
		
		//second example
		driver.get("http://watir.com/examples/shadow_dom.html");
		System.out.println(getShadowDOMText());
		
	/*	driver.get("chrome://settings/appearance");
		driver.findElement(By.cssSelector("cr-toggle[aria-label=Show home button]")).getShadowRoot()
		.findElement(By.cssSelector("#bar")).click();
		
		
		
		driver.findElement(By.tagName("settings-ui")).getShadowRoot()
		.findElement(By.cssSelector("#main")).getShadowRoot()
		.findElement(By.cssSelector("#switcher")).getShadowRoot() 
		.findElement(By.cssSelector("div[id='appearance']"))
		.findElement(By.tagName("settings-appearance-page-index")).getShadowRoot()
		.findElement(By.cssSelector(".cr-centered-card-container")).getShadowRoot()	
		.findElement(By.cssSelector("#parent")).getShadowRoot()
		.findElement(By.cssSelector("settings-section[page-title='Appearance']")).getShadowRoot()
	//	.findElement(By.tagName("settings-appearance-page")).getShadowRoot()
	//	.findElement(By.cssSelector("#pages")).getShadowRoot()
		.findElement(By.cssSelector("settings-toggle-button[label='Show home button']")).getShadowRoot()
		.findElement(By.cssSelector("*[aria-label=Show home button]")).getShadowRoot()
		.findElement(By.cssSelector("#bar")).click(); */
	}
	

}
