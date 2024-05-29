package SeleniumBasics;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class AlertConcept {

	public static void main(String[] args) {
		//WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver(); //gets methods of WebDriver class
	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();

		// Enter Khushbu in Switch to alert Example text and click on Alert
		WebElement name = driver.findElement(By.cssSelector("*[id='name']"));
		name.sendKeys("Khushbu");
		driver.findElement(By.cssSelector("*[id='alertbtn']")).click();

		// It is Javascripts alerts, not inside HTML, so we can't locate element
		Alert alt = driver.switchTo().alert();

		if (alt.getText().contains("Khushbu")) {
			System.out.println(alt.getText());
			System.out.println("Alert text contains Khushbu");
			Assert.assertTrue(true);
			alt.accept();
		} else {
			Assert.assertFalse(false);
		}

		// perform same and click on Confirm and cancel
		name.sendKeys("Khushbu");
		driver.findElement(By.cssSelector("*[id='confirmbtn']")).click();
		System.out.println("Confirm alert text is: " + alt.getText());
		alt.dismiss();
	}

}
