package SeleniumBasics;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

public class ParsingStringwithDebugger {

	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();

		Proxy proxy = new Proxy();

		proxy.setHttpProxy("ipaddress:4444");

		options.setCapability("proxy", proxy);
		
		WebDriver driver=new ChromeDriver(options);
		
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		JavascriptExecutor exe=(JavascriptExecutor) driver;
		WebElement table=driver.findElement(By.xpath("//*[text()='Web Table Fixed header']"));
		exe.executeScript("arguments[0].scrollIntoView();",table );
		
		
		List<WebElement> amot=driver.findElements(By.cssSelector("*[id='product'] td:nth-child(4)"));
		
		int sum=0;
		for(int i=0;i<amot.size();i++)
		{
			sum=sum+ Integer.parseInt((amot.get(i).getText()));
		}
		
		System.out.println("sum amout is: "+sum);
		
		driver.findElement(By.cssSelector(".totalAmount")).getText();
		
		int UIValue=Integer.parseInt(driver.findElement(By.cssSelector(".totalAmount")).getText().split(":")[1].trim());
		
		Assert.assertEquals(sum, UIValue);
		Assert.assertTrue(true);
		driver.close();
	}

}
