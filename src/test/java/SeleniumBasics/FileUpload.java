package SeleniumBasics;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class FileUpload {
	
	public static void main(String[]args) throws InterruptedException, AWTException
	{
		
	//	WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/upload-download-test/index.html");
		Thread.sleep(2000);
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", driver.findElement(By.xpath("//*[@type='file']")));
		
	//	driver.findElement(By.xpath("//*[@type='file']")).sendKeys("C:\\Users\\khushbu_basene\\OneDrive - SintecMedia Ltd\\Desktop\\Persistent\\1st award_Bravo Award.png");
		
	//	driver.findElement(By.xpath("//*[@type='file']")).sendKeys(Keys.chord(Keys.CONTROL,"z"));
		
	//	driver.findElement(By.xpath("//*[@type='file']")).click();
	
	//C:\Users\khushbu_basene\OneDrive - SintecMedia Ltd\Desktop\Persistent\1st award_Bravo Award.png
		//File file=new File("C:\\Users\\khushbu_basene\\OneDrive - SintecMedia Ltd\\Desktop\\Persistent\\1st award_Bravo Award.png");
		
		StringSelection str=new StringSelection("C:\\Users\\khushbu_basene\\OneDrive - SintecMedia Ltd\\Desktop\\Persistent\\1st award_Bravo Award.png");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);
		
		Robot robot=new Robot();
		
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_V);
		
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		
		
	}


}
