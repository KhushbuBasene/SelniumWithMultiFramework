package SeleniumBasics;

import java.time.Duration;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Wait;
//import org.openqa.selenium.support.ui.FluentWait;

public class FluentWait {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
	/**	
		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver)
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

}
