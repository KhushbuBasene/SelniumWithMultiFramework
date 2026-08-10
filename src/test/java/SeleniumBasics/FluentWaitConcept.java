package SeleniumBasics;

import java.time.Duration;
import java.util.concurrent.TimeoutException;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
//import org.openqa.selenium.support.ui.FluentWait;

public class FluentWaitConcept {

	public static WebDriver driver;


	//@Test
	public void mainF() {
		 driver=new ChromeDriver();
		
	//	driver.get("https://theautomationzone.blogspot.com/2022/08/dynamic-elements-synchronization.html");
		
		 driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
		driver.findElement(By.xpath("//*[text()='Start']")).click();
		
	//	driver.findElement(By.xpath("//*[text()='Show Message with small delay']")).click();
		
//	System.out.println(driver.findElement(By.xpath("//*[text()='BUTTON']")).getAttribute("disabled"));
	//driver.findElement(By.xpath("//*[text()='This message is shown with small delay']"));
	
	// fluentWait(driver);
	
	/*Wait<WebDriver> wait=new FluentWait<WebDriver>(driver)
			.withTimeout(Duration.ofSeconds(8000))
			.pollingEvery(Duration.ofSeconds(2000))
			.ignoring(NoSuchElementException.class);
	
	WebElement element= wait.until(new Function<WebDriver, WebElement>()	
			{
		public WebElement apply(WebDriver driver)
		{
			WebElement element=driver.findElement(By.xpath("//*[@style='visibility: visible;']//*"));
		if(element.isDisplayed())
			{
			System.out.println(element.getText());
			return element;
			
			}
		else
			{
			System.out.println("FluentWait Failed");
			return null;
			}
		}
		
			});*/
	
	
	Wait<WebDriver> wait=new FluentWait<WebDriver>(driver)
			.withTimeout(Duration.ofSeconds(3)) //capabilities
			.pollingEvery(Duration.ofSeconds(3))
			.ignoring(NoSuchElementException.class);
	
	WebElement ele=wait.until(new Function<WebDriver,WebElement>()
			{
		public WebElement apply(WebDriver driver) //wait until this method return WebElement
		{
			
		WebElement display=driver.findElement(By.xpath("//*[text()='Hello World!']")); //here it is present in DOM hence we wont get any issues
		if(display.isDisplayed()) //we need to check if element is displayed on UI not in DOM
		{
			System.out.println(display.getText());
			return display;
		}
		else
		{
			System.out.println("FluentWait Failed");
			return null;
		}
		}
			});
	
	System.out.println(driver.findElement(By.xpath("//*[text()='Hello World!']")).isDisplayed());
	Assert.assertTrue(driver.findElement(By.xpath("//*[text()='Hello World!']")).isDisplayed()); 
		
	/*	wait.until(
		        d -> {
		        	/*WebElement display=driver.findElement(By.xpath("//*[text()='Hello World!']"));
		        	display.isDisplayed();
		        	return true; //
		        	
		        	WebElement display=driver.findElement(By.xpath("//*[text()='Hello World!']")); //here it is present in DOM hence we wont get any issues
		    		if(display.isDisplayed()) //we need to check if ele is displayed on UI not in DOM
		    		{
		    			return display;
		    		}
		    		else
		    		{
		    			return null;
		    		}
		        });
		System.out.println(driver.findElement(By.xpath("//*[text()='Hello World!']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//*[text()='Hello World!']")).isDisplayed()); */
	driver.close();

		
	
		/**Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
			       .withTimeout(30, TimeUnit.SECONDS)
			       .pollingEvery(5, TimeUnit.SECONDS)
			       .ignoring(NoSuchElementException.class);
			 
			WebElement element = wait.until(new Function<WebDriver, WebElement>() {
			public WebElement apply(WebDriver driver) {
			WebElement element = driver.findElement(By.xpath("//*[@id='softwareTestingMaterial']"));
			String getTextOnPage = element.getText();
			if(getTextOnPage.equals("Software Testing Material - DEMO PAGE")){
			System.out.println(getTextOnPage);
			return element;
			}else{
			System.out.println("FluentWait Failed");
			return null;
			}
			}
			});	
		*/
	}
	
	
	public static void fluentWait(WebDriver driver)
	{
		Wait<WebDriver> wait=new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(8000))
				.pollingEvery(Duration.ofSeconds(2000))
				.ignoring(NoSuchElementException.class);
		
		WebElement element= wait.until(new Function<WebDriver, WebElement>()	
				{
			public WebElement apply(WebDriver driver)
			{
				WebElement element=driver.findElement(By.xpath("//*[@style='visibility: visible;']//*"));
			if(element.isDisplayed())
				{
				System.out.println(element.getText());
				return element;
				
				}
			else
				{
				System.out.println("FluentWait Failed");
				return null;
				}
			}
			
				});
	}
	
	
	
	public void ImplicitWait()
	{
		driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
		 
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//*[text()='Start']")).click();
		
	//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	//	driver.manage().timeouts().implicitlyWait(Duration.ofDays(2)); //ofHours //ofMinutes
		
		/*
		1. Selenium built-in wait, to automatically wait for an element.
		
		2. It’s a Global wait, applies to all web elements present for that session.
		
		3. It is a Dynamic wait.
		
		4. If an implicit wait is set, the driver will wait for the duration of the provided value before returning the error.
		
		5. Note that as soon as the element is located, the driver will return the element reference and the code will continue executing, 
		   so a larger implicit wait value won’t necessarily increase the duration of the session.
		   
		6. If we give timeout of 5sec and WebElement is visible within 3 sec then the driver will come out of Implicit Wait and perform the next 
		   operation. (i.e. it will wait for complete 5 sec, will skip the 2sec)
		   
		7. We should ignore applying Implicit wait specially in large application.
		   It is not preferable.
		   
		8. We can override the ImplicitWait. 
		
		9. Pros: It looks code Optimized, as we have to use it only once.
		   Cons: It hides the performance issue. (i.e. if we want to check that specific element works within specific time and if we use Implicit wait, 
		   it will hide the performance issue.)
		
		*/
		
	}
	
	public void ExplicitWait()
	{
		WebElement webElement=driver.findElement(By.cssSelector("#abc"));
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		
		wait.until(ExpectedConditions.alertIsPresent());
		
		wait.until(ExpectedConditions.elementToBeClickable(By.id("abc")));
		
		wait.until(ExpectedConditions.elementToBeClickable(webElement));
		
		wait.until(ExpectedConditions.elementToBeSelected(webElement));
		
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(webElement));
		
		wait.until(ExpectedConditions.invisibilityOf(webElement));
		
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("abc")));
		
		wait.until(ExpectedConditions.presenceOfElementLocated(By.id("abc"))); //presence of Element on DOM not necessarily visible
		
		wait.until(ExpectedConditions.textToBePresentInElement(webElement, "abc"));
		
		wait.until(ExpectedConditions.titleContains("abc"));
		
		wait.until(ExpectedConditions.urlToBe(("abc")));
		
		wait.until(ExpectedConditions.alertIsPresent());
		
		wait.until(ExpectedConditions.stalenessOf(webElement));
		
		wait.until(ExpectedConditions.numberOfWindowsToBe(0));
		
		/*
		 1. Two Types of Explicit wait: 
		 	WebDriverWait and FluentWait
		 	
		 2. Applicable only to particular/specific web element
		 
		 3. Keeps on monitoring DOM 
		 
		 4. Pros: Applied whenever required, so no performance issue
		 	Cons: More code 
		 */
	}
	
	//@Test
	public void FluentWait()
	{
		 driver=new ChromeDriver();
		 driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
		 
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
		 driver.findElement(By.xpath("//*[text()='Start']")).click();
		 
		 Wait<WebDriver> wait=new FluentWait<>(driver)
				 			  .withTimeout(Duration.ofSeconds(3))
				 			  .pollingEvery(Duration.ofSeconds(1))
				 			  .ignoring(NoSuchElementException.class);
		 
		 wait.until(
				/* new Function<WebDriver,WebElement>()
					{
				public WebElement apply(WebDriver driver) //wait until this method return WebElement*/
				 d ->
				 { 	
					 WebElement display=driver.findElement(By.xpath("//*[text()='Hello World!']")); //here it is present in DOM hence we wont get any issues
		    		 if(display.isDisplayed()) //we need to check if element is displayed on UI not in DOM
		    		  {
		    			return display;
		    		  }
		    		else
		    		 {
		    			return null;
		    		 }
					 
				 }
				 );
				 
		System.out.println(driver.findElement(By.xpath("//*[text()='Hello World!']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//*[text()='Hello World!']")).isDisplayed()); 
		driver.close();
	}

	
	//@Test
	public void FluentWait2()
	{
		
		driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
		
		driver.findElement(By.xpath("//*[text()='Start']")).click();
		
		Wait<WebDriver> wait=new FluentWait<>(driver)
							 .withTimeout(Duration.ofSeconds(3))
							 .pollingEvery(Duration.ofSeconds(1))
							 .ignoring(ElementNotInteractableException.class); //NoSuchElementException.class, TimeoutException.class, ElementNotInteractableException
		
		WebElement display=driver.findElement(By.xpath("//*[text()='Hello World!']"));//here it is present in DOM hence we wont get any issues
		
		wait.until(
			d->{
				/*WebElement display=driver.findElement(By.xpath("//*[text()='Hello World!']"));
	        	display.isDisplayed();
	        	return true; */
	        	
	       // 	WebElement display=driver.findElement(By.xpath("//*[text()='Hello World!']")); //here it is present in DOM hence we wont get any issues
	    		if(display.isDisplayed()) //we need to check if ele is displayed on UI not in DOM
	    		{
	    			return display;
	    		}
	    		else
	    		{
	    			return null;
	    		}
			
				});
		
		System.out.println(display.isDisplayed());
		driver.close();
		
		
	}
	@Test
	public void FluentWait3()
	{
		
		driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
		
		driver.findElement(By.xpath("//*[text()='Start']")).click();
		
		Wait<WebDriver> wait=new FluentWait<>(driver)
							 .withTimeout(Duration.ofSeconds(5))
							 .pollingEvery(Duration.ofSeconds(1))
							 .ignoring(ElementNotInteractableException.class); //NoSuchElementException.class, ElementNotInteractableException
		
		WebElement display=driver.findElement(By.xpath("//*[text()='Hello World!']")); //here it is present in DOM hence we wont get any issues
		
	//	wait.until(ExpectedConditions.visibilityOf(display));
		wait.until(
			d->{
							        	
		   	if(display.isDisplayed()) //we need to check if element is displayed on UI not in DOM
		    	{
			   		 System.out.println(display.getText());
			    	 return display;
		    	}
		    else
		    	{
		    	    System.out.println("FluentWait Failed");
		    		return null;
		    	}
				
				});
		System.out.println(display.isDisplayed());
		driver.close();
	}
}
