package SeleniumBasics;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

public class StaleElementReferenceException {

	public static void main(String[] args) {

		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
		
		driver.get("https://www.google.com");
		WebElement serachEngine=driver.findElement(By.xpath("//*[@title='Search']"));
		serachEngine.click();
		
		driver.navigate().refresh();
		try {
		serachEngine.sendKeys("Selenium");
		}
		
		catch(org.openqa.selenium.StaleElementReferenceException e)
		{
			serachEngine=driver.findElement(By.xpath("//*[@title='Search']"));
			serachEngine.sendKeys("Selenium");
		}
		
		/*StaleElementReferenceException in Selenium occurs when:

		Selenium tries to interact with a web element that is no longer attached to the current DOM.
		
		In simple terms:
			1. Selenium found the element earlier
			2. but the page changed afterward
			3. now the old reference became invalid (“stale”)
			
		Why It Happens Internally??

		Selenium stores:
			1. element ID/reference internally
		After DOM change:
			1. browser invalidates old reference
		
		So Selenium cannot use it anymore.
		
		How to handle/ best practices:
			1. explicit waits
			2. fresh locators
			3. retry mechanism
			4. PageFactory carefully
			5. avoid storing elements too long
			
		Difference Between NoSuchElement and StaleElement
		Exception						Meaning
		NoSuchElementException			element never found
		StaleElementReferenceException	element existed earlier but became invalid
		
		Q1. What causes StaleElementReferenceException?
		Answer:
		DOM changed after element identification
		 
		 */
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	/*	List<WebElement> list=driver.findElements(By.xpath("//*[starts-with(@aria-label,'selenium')]"));
		
		for(WebElement i: list)
		{
			System.out.println(i.getText());
			if(i.getText().contains("interview questions and answers"))
			{
				i.click();
				break;
			}
		}
		
		driver.navigate().back(); */
		
		
		
	}

}
