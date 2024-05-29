package SeleniumBasics;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class ToAddMultipleIteamsFromCart {

	public static void main(String[] args) {
	//	WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		driver.manage().window().maximize();

		String[] items = { "Brocolli", "Cucumber" };

		List itemsArray = Arrays.asList(items);

		List<WebElement> productName = driver.findElements(By.cssSelector("*[class='product-name']"));

		List<WebElement> addToCart = driver.findElements(By.cssSelector("*[class='product-action'] button"));
		for (int i = 0; i < addToCart.size(); i++) {

			System.out.println(productName.get(i).getText());
			String[] pName = productName.get(i).getText().split("-");
		
			String abc=	pName[0].trim();
			int j = 0;
			if (itemsArray.contains(pName[0].trim())) {
				j++;
				System.out.println(addToCart.get(i).getText());
				addToCart.get(i).click();
				if (j == itemsArray.size())
					break;
			}
		}

		driver.findElement(By.cssSelector("*[alt='Cart']")).click();
		driver.findElement(By.xpath("//*[text()='PROCEED TO CHECKOUT']")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		/**
		 * visibilityOf will expected WebElement
		 * wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.className("promoCode"))));
		 */

		// visibilityOfElementLocated expected locator
		wait.until(ExpectedConditions.visibilityOfElementLocated((By.className("promoCode"))));
		driver.findElement(By.className("promoCode")).sendKeys("rahulshettyacademy");
		driver.findElement(By.className("promoBtn")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated((By.className("promoInfo"))));
		Assert.assertTrue(driver.findElement(By.className("promoInfo")).isDisplayed());

		/**
		 * WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
		 * wait.until(ExpectedConditions.visibilityOfElementLocated(null));
		 * wait.until(ExpectedConditions.visibilityOf(null));
		 */

	}

}
