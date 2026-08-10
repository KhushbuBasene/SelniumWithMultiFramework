package SeleniumBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class JavascriptExecutorConcept {	
	
    /*  JavascriptExecutor is an interface that is used to execute Javascript code directly within the browser.
		It enables interaction with elements which are not accessible via standard webdriver action.
		
	    Practical usage:
		1. Clicking button/checkbox when selenium locator fails.
		2. Entering text into input fields.
		3. Scrolling pages.
		4. Refreshing/Reloading browser.
		5. To check if page is loaded
		6. To Zoom In, Zoom out */

	public static void main(String[] args) {

		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		
		WebElement name=driver.findElement(By.name("enter-name"));
		WebElement table=driver.findElement(By.xpath("//*[text()='Web Table Fixed header']"));
				
		//1. Scroll till the element using JavascriptExecutor 
		js.executeScript("arguments[0].scrollIntoView();", table);
		
		//Scroll till the last element using JavascriptExecutor 
		js.executeScript("window.scrollTo(0,document.body.scrollHeight);");
		
		//Scroll using pixel values
		js.executeScript("window.scrollBy(0,500)");
		js.executeScript("window.scrollBy(0,-500)");
		
		//Scroll down inner web table Vertically
		js.executeScript("arguments[0].scrollIntoView();", table);
		js.executeScript("document.querySelector('.tableFixHead').scrollTop=5000");
		
		//Scroll down inner web table Horizontally
		js.executeScript("document.querySelector('.tableFixHead').scrollLeft=5000");
		
		//2. Send values using JavascriptExecutor without sendkeys
		js.executeScript("arguments[0].value='TestViaJavaScriptExe';", name);
		
		//3. Click on WebElement using JavascriptExecutor
		js.executeScript("arguments[0].click();", name);
		
		//4. To Refresh the Browser window using JavascriptExecutor
		js.executeScript("location.reload()");
		
		//5. To Refresh the Browser window using JavascriptExecutor
		boolean flag=js.executeScript("return document.readyState").equals("complete");
		if(flag==true)
		{
			//then perform the further action
		}
		
		//6. To Zoom In, Zoom Out 
		js.executeScript("document.body.style.zoom='50%'");  //chrome
		js.executeScript("document.body.style.MozTransform='scale(0.5)';");  //Mozilla

	}

}
