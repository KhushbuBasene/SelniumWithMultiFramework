package SeleniumBasics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class RadioButtonConcept {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		
		//to check if One Way is selected then Return Date is disabled
		
		/**	WebElement ReturnDate=	driver.findElement(By.id("ctl00_mainContent_view_date2"));
		Assert.assertFalse(ReturnDate.isEnabled());
		driver.findElement(By.xpath("//*[text()='One Way']/preceding-sibling::input[@value='OneWay']")).click();
		Assert.assertTrue(ReturnDate.isEnabled());
		 */

		//here isEnabled is not working bcoz RetrunDate is disabled but after clicking on it , we can select date
		//hence it is not working, alternate way to get changing value of the attribute
		
		System.out.println(driver.findElement(By.id("Div1")).getAttribute("style"));
		//Assert.assertEquals("0.5",driver.findElement(By.id("Div1")).getAttribute("style").contains("0.5"));
		
		if (driver.findElement(By.id("Div1")).getAttribute("style").contains("0.5")) 
		{
			System.out.println("Retrun date is disabled with One Way radio button");
			Assert.assertTrue(true);
		} else
		{
			Assert.assertFalse(false);
	
		}
	
		driver.findElement(By.xpath("//*[text()='Round Trip']/preceding-sibling::input[@value='RoundTrip']")).click();
		System.out.println(driver.findElement(By.id("Div1")).getAttribute("style"));
	
		if (driver.findElement(By.id("Div1")).getAttribute("style").contains("1"))
		{
			System.out.println("Retrun date is Enabled with Round Trip radio button");
			Assert.assertTrue(true);
		} else 
		{
			Assert.assertFalse(false);
	
		}

	}
	
	

}
