package SeleniumBasics;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class LinkandLimitingWebdriverScopeConcept {

	public static void main(String[] args) {
	//	WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		
		//To find number of links present under webpage
		
		System.out.println("No of link in webpage is: "+driver.findElements(By.tagName("a")).size());
		
		//To find number of link inside Footer section
		
		WebElement footer=driver.findElement(By.xpath("//*[@id='gf-BIG']"));
		System.out.println("No of link in footer is: "+footer.findElements(By.tagName("a")).size());
		
		//To find number of link present under Footer -->Discout coupons
		footer=driver.findElement(By.xpath("(//*[@class='gf-t']/tbody/tr/td)[1]"));
		System.out.println("No of link in footer-->Discout coupons section is: "+footer.findElements(By.tagName("a")).size());
	
		//To click on each link and verify if page is opening
		
		for(int i=0;i<footer.findElements(By.tagName("a")).size();i++)
		{
			String tabWithChord=Keys.chord(Keys.CONTROL,Keys.ENTER);
			footer.findElements(By.tagName("a")).get(i).sendKeys(tabWithChord);
		}
		//To get Title of tags
			
			Set<String> windows=driver.getWindowHandles();
			Iterator<String> windowsIt=	windows.iterator();
			while(windowsIt.hasNext())
			{
				driver.switchTo().window(windowsIt.next());
				System.out.println("text of tabs are: "+driver.getTitle());
				
			}
			
		
	}

}
