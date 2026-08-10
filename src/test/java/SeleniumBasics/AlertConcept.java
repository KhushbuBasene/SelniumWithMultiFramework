package SeleniumBasics;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v147.network.Network;
import org.openqa.selenium.devtools.v147.network.model.Headers;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Optional;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class AlertConcept {
	public static WebDriver driver;
	
	@Test
	public void WebBasedJavascriptAlert() {

		driver = new ChromeDriver(); //gets methods of WebDriver 
		driver.manage().deleteAllCookies();
	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		
		/*
		 * Types of Web/Javascript/browser-based Alert in Selenium
		 * 1. Simple Alert : Used to notify a simple warning message with OK button. 
		 * 2. Confirmation Alert:  A confirmation alert has: OK and CANCLE
		 * 3. Prompt Alert : A prompt alert allows text input. sendKeys(), accept(), dismiss()
		 */

		// 3. Prompt Alert: Enter Khushbu in Switch to alert Example text and click on Alert
		WebElement name = driver.findElement(By.cssSelector("*[id='name']"));
		name.sendKeys("Khushbu");
		driver.findElement(By.cssSelector("*[id='alertbtn']")).click();

		// It is Javascripts alerts, not inside HTML, so we can't locate element
		Alert alt = driver.switchTo().alert();

		if (alt.getText().contains("Khushbu")) 
		{
			System.out.println(alt.getText());
			System.out.println("Alert text contains Khushbu");
			Assert.assertTrue(true);
			alt.accept();			
		} 
		else
		{
			Assert.assertFalse(false);
		}

		// Perform same and click on Confirm and cancel
		name.sendKeys("Khushbu");
		driver.findElement(By.cssSelector("*[id='confirmbtn']")).click();
		System.out.println("Confirm alert text is: " + alt.getText());
		alt.dismiss();
		
		// Handling Delayed JavaScript Alerts
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.alertIsPresent());
		Alert alert = driver.switchTo().alert();
		alert.accept();
		
		// common exception: 
		/* If no alert is present: NoAlertPresentException
			To avoid this:
			Wait for alert
			Switch correctly using:
			driver.switchTo().alert();	*/
		
	}

	//@Test
	public void WindowBasedAlert() throws AWTException, InterruptedException
	{
		/*
		 * Windows alert (Windows popup) is an operating system popup, not a browser JavaScript alert.
		 1. File Upload window   : SendKeys, Robot class
		 2. File Download dialog : Browser settings
		 3. Authentication popup : URL authentication (Proxy auth, Basic auth) Using CDP
		 4. Print dialog         : Robot / AutoIT
		 5. Save As window       : Robot / AutoIT
			Selenium cannot directly handle Windows alerts because Selenium works only inside the browser.
		 
		
		Difference btn      JavaScript Alert     and    Windows Alert
		Feature	    		JavaScript Alert			Windows Alert
		Created By			Browser JavaScript			Operating System
		Selenium Support	Directly supported			Not directly supported
		Handling Method		driver.switchTo().alert()	Robot class / AutoIT / Sikuli   */
		
		// 1. File Upload Window : type=file
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		
		driver.get("https://rahulshettyacademy.com/upload-download-test/index.html");
		driver.findElement(By.xpath("//*[@type='file']")).sendKeys("C:/Users/LENOVO/Downloads/download.xlsx");
		
		WebElement Alert=driver.findElement(By.xpath("//*[@id='1']//div[@role='alert']"));
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5000));
		wait.until(ExpectedConditions.visibilityOf(Alert));
		
		System.out.println("Alert text message is: " +Alert.getText());
		Assert.assertEquals(Alert.getText(), "Updated Excel Data Successfully.");
		
		// 1. File Upload Window : using ROBOT class
		
		driver.get("https://rahulshettyacademy.com/upload-download-test/index.html");
		Thread.sleep(2000);
		try {
		driver.findElement(By.xpath("//*[@id='fileinput']")).click();
		}
		catch(Exception e)
		{
			//Actions act=new Actions(driver);
			//act.moveToElement(driver.findElement(By.xpath("//*[@class='upload_txt']"))).click();
			JavascriptExecutor js=(JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", driver.findElement(By.xpath("//*[@type='file']")));
		}
		
		StringSelection str=new StringSelection("C:/Users/LENOVO/Downloads/download.xlsx");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);
		
		Robot robot=new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		
		System.out.println("Robot class text is: "+driver.findElement(By.xpath("//*[@id='res']")).getText());	
	
	}
	

	//@Test
	public void UsingCDPHashMap()
	{
		/*
		 * switchTo().alert() Does NOT Work as Authentication popup is NOT a JavaScript alert.
		 * Handle Auth Pop Up in Selenium using Chrome DevTools Protocols API
		 */
		
		ChromeDriver driver1 = new ChromeDriver(); 
        
	       // Get the devtools from the running driver and create a session
	       System.out.println("Creating Chrome DevTools session");
	     //  DevTools devTools =((ChromeDriver) driver).getDevTools();
	       DevTools devTools =driver1.getDevTools();
	       devTools.createSession();


	       // Enable the Network domain of devtools
	       devTools.send(Network.enable( Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));

	       // Encoding the username and password using Base64
	       String auth = "admin:admin";
	       String encodeToString = Base64.getEncoder().encodeToString(auth.getBytes());
	       System.out.println("Encoded String: " + encodeToString);


	       // Pass the network header as Authorization : Basic <encoded String>
	       Map<String, Object> headers = new HashMap<String, Object>();
	       headers.put("Authorization", "Basic " + encodeToString);
	       devTools.send(Network.setExtraHTTPHeaders(new Headers(headers)));
	      
	       //Navigate to the website
	       driver1.get("https://the-internet.herokuapp.com/basic_auth");
	      
	       //verify the loaded page
	       String title = driver1.getTitle();
	       System.out.println("The page title is : " + title);


	       String text = driver1.findElement(By.tagName("p")).getText();
	       System.out.println("The text present in page is : " + text);
	  
	       driver1.quit();
	}

}
