package SeleniumBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class JavascriptExecutorConcept {

	public static void main(String[] args) {

	//	WebDriverManager.chromiumdriver().setup();
		WebDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		
		WebElement name=driver.findElement(By.name("enter-name"));
		WebElement table=driver.findElement(By.xpath("//*[text()='Web Table Fixed header']"));
		
		//Send values using JavascriptExecutor without sendkeys
		
		js.executeScript("arguments[0].value='TestViaJavaScriptExe';", name);
		
		//Scroll till the element using JavascriptExecutor 
		js.executeScript("arguments[0].scrollIntoView();", table);
		
		//Scroll till the last element using JavascriptExecutor 
		js.executeScript("window.scrollTo(0,document.body.scrollHeight);");
		
		//scroll down inner web table vertically
		js.executeScript("arguments[0].scrollIntoView();", table);
		js.executeScript("document.querySelector('.tableFixHead').scrollTop=5000");

	}

}
