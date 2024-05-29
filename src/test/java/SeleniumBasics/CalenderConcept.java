package SeleniumBasics;

import java.time.Duration;
import java.util.Calendar;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class CalenderConcept {
	static WebDriver driver;
	static JavascriptExecutor js;

	public static void main(String[] args) throws InterruptedException {
	//	WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.path2usa.com/travel-companions");
		driver.manage().window().maximize();
		js = (JavascriptExecutor) driver;
		// To select specific date
		GenericCalender(driver, "January", "26");

		// To select current date
		currentDate(driver);
	}

	public static void GenericCalender(WebDriver driver, String Month, String Day) throws InterruptedException {
		WebElement text = driver.findElement(By.xpath("//*[text()='Find A Travel Companion']"));

		js.executeScript("arguments[0].scrollIntoView();", text);

		WebElement date = driver.findElement(By.xpath("//*[@placeholder='Date of travel']"));
		try {
			Thread.sleep(2000);
			date.click();
		}

		catch (ElementClickInterceptedException E) {
			js.executeScript("arguments[0].click();", date);
		}
		String CurrentName = driver.findElement(By.className("flatpickr-current-month")).getText();
		System.out.println("current month is " + CurrentName.trim());
		while (!(CurrentName.equals(Month)))

		{
			driver.findElement(By.xpath("//*[@class='flatpickr-next-month']/*")).click();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("flatpickr-current-month")));
			CurrentName = driver.findElement(By.className("flatpickr-current-month")).getText();
			System.out.println("Month name is " + CurrentName);
		}
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[text()='" + Day + "']")).click();
	}

	public static void currentDate(WebDriver driver) throws InterruptedException {
		driver.navigate().to("https://www.path2usa.com/travel-companions");
		WebElement text = driver.findElement(By.xpath("//*[text()='Find A Travel Companion']"));

		js.executeScript("arguments[0].scrollIntoView();", text);
		WebElement date = driver.findElement(By.xpath("//*[@placeholder='Date of travel']"));
		try {
			Thread.sleep(2000);
			date.click();
		}

		catch (ElementClickInterceptedException E) {
			js.executeScript("arguments[0].click();", date);
		}

		Calendar calendar = Calendar.getInstance();
		int currentDate = calendar.get(Calendar.DAY_OF_MONTH);

		// Integer to String
		String currentDateValue = String.valueOf(currentDate+3);
		System.out.println(currentDateValue);
		List<WebElement> table = driver.findElements(By.xpath("//*[@class='dayContainer']/*"));
		for (int i = 0; i < table.size(); i++) {
			System.out.println(table.get(i).getText());
			if (table.get(i).getText().equals(currentDateValue))
			{		
				System.out.println("Inside if");
				Thread.sleep(2000);
				table.get(i).click();
				break;
			}
			}
		}

	}


