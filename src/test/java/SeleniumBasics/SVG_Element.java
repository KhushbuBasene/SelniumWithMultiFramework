package SeleniumBasics;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SVG_Element {
	
	@Test
	public static void test() throws InterruptedException
	{
		// small icons are SVG elements with SVG tags, it doesn't support absolute/standard xpath, recommended to use name in xpath.
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		
		driver.get("https://opensource-demo.orangehrmlive.com/");
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//*[@type='submit']")).click();
		Thread.sleep(5000);
		
		//driver.findElement(By.xpath("(//*[text()='Admin']//parent::a//*)[1]")).click();
	    //driver.findElement(By.xpath("//*[@href='/web/index.php/time/viewTimeModule']//*[name()='svg']//*[local-name()='g']")).click();
		
		driver.findElement(By.xpath("//*[@href='/web/index.php/time/viewTimeModule']//*[name()='svg']")).click();
		
		/*
		 * SVG stands for: Scalable Vector Graphics
		 * It is an XML-based format used to draw:

			icons, charts, graphs, maps, shapes, animations on web pages.
			
			Common SVG Tags
			| Tag        | Meaning    |
			| ---------- | ---------- |
			| `<svg>`    | container  |
			| `<path>`   | shape/path |
			| `<circle>` | circle     |
			| `<rect>`   | rectangle  |
			| `<line>`   | line       |
			| `<text>`   | text       |
			| `<g>`      | group      |

			Xpath: //svg/path --->this may fail
			use
			//*[name()='svg'] or
			//*[name()='path']
			 			 
		 Q1. Why use name() in XPath?
			Because SVG elements belong to XML namespace.
			
		 Q2. Can normal XPath work?
			Sometimes yes, but:
			unreliable across browsers
			name() is recommended. 
		 
		 */
		
	}

}
