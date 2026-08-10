package Selenium4Features;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GetActiveElement {

	@Test
	public void getActiveElement() {
		WebDriver driver = new ChromeDriver();
		try {
			driver.get("http://www.google.com");
			driver.findElement(By.cssSelector("[name='q']")).sendKeys("webElement");

			// Get attribute of current active element
			String attr = driver.switchTo().activeElement().getAttribute("title");
			System.out.println(attr);
		} finally 
		{
			driver.quit();
		}
	}

}
