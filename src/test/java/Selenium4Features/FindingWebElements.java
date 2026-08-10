package Selenium4Features;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FindingWebElements {
	
	@Test
	public void webElements()
	{
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		WebElement option1=driver.findElement(By.xpath("//*[@id='checkBoxOption1']"));
		option1.click();
		
		List<WebElement> options=driver.findElements(By.xpath("//*[@type='checkbox']"));
		System.out.println("Size of the List is: "+options.size());
		
		for(int i=0;i<options.size();i++)
		{
			System.out.println("text inside list is: " +options.get(i).getText());
		}
		
	  /*   FindElement								   FindElements
		1. Locates single element					1. Find multiple elements matching given criteria
		2. Return a WebElement						2. Returns List of WebElement
		3. Throws NoSuchElementException if			3. Return empty List when no elements match
		   no matching element is found				*/
		
		//Evaluating a subset of the DOM: Rather than finding a unique locator in the entire DOM, 
		//it is often useful to narrow the search to the scope of another located element. 
		
		WebElement footer=driver.findElement(By.xpath("//*[@id='gf-BIG']"));
		List<WebElement> discoutCoupons=footer.findElements(By.xpath("//*[@id='gf-BIG']//tr[1]//td[1]"));
		
		for(int i=0;i<discoutCoupons.size();i++)
		{
			System.out.println("foot coupon text us: " +discoutCoupons.get(i).getText());

		}
		
		// Get Active Element: Get attribute of current active element
        String attr = driver.switchTo().activeElement().getAttribute("title");
        System.out.println(attr);
		
		
	}

}
