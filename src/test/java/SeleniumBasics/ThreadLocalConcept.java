package SeleniumBasics;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ThreadLocalConcept extends basePage{
	
	public static ThreadLocal<WebDriver> threadLocal=new ThreadLocal<>();  //Thread Safe
	
	public static WebDriver getDriver()
	{
		return threadLocal.get();
	}
	
	@Test
	public void test()
	{
	
	WebDriver driver=new ChromeDriver();
	threadLocal.set(driver);
	
	getDriver().get("https://rahulshettyacademy.com/AutomationPractice/");
	getDriver().manage().window().maximize();
	getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	
	/*
	 * ThreadLocal in Java is used to create thread-specific variables.

	   Each thread gets:

	   *its own independent copy of the variable
	   *changes made by one thread are NOT visible to other threads
	   
	   ThreadLocal provides local variables for each thread separately.
	   Used in:
		   1. parallel execution
		   2. TestNG parallel tests
		   3. Selenium Grid
		
	   Because:
		   1. WebDriver is NOT thread-safe.
		   2. Each thread gets its own browser instance/separate driver.
		
	   Without ThreadLocal: i.e. static WebDriver driver;
	   Problem:
		   1. all threads share same driver
		   2. tests interfere with each other

	   With ThreadLocal:
		   each test thread gets separate driver
	 */
	}
	

}
