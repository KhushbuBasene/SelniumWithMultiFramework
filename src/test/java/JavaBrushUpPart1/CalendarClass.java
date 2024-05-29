package JavaBrushUpPart1;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalendarClass {

	public static void main(String[] args) {
		//Difference between Calendar and Date class
		//Calendar is advance version of Date having more features/methods ,java 1.4 onwards
		
		Calendar cal=Calendar.getInstance();
		
		//	Calendar ca=new Calendar(); not possible to create object of class, it is Abstract class
		
		SimpleDateFormat sdf= new SimpleDateFormat("MM/dd/yyyy hh:mm:ss");
		
		//IllegalArgumentException example, remove .getTime and execute
		
		System.out.println(sdf.format(cal.getTime()));
		System.out.println(cal.get(Calendar.DAY_OF_MONTH));
		System.out.println(cal.get(Calendar.DAY_OF_WEEK_IN_MONTH));
		System.out.println(cal.get(Calendar.AM_PM)); // 0 for AM, 1 for PM
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		
		driver.findElement(By.cssSelector("* [class='react-date-picker__calendar-button__icon react-date-picker__button__icon']")).click();
		System.out.println(cal.get(Calendar.DAY_OF_MONTH));
		
		driver.findElement(By.cssSelector("* [class='react-calendar__navigation__label']")).click();
		driver.findElement(By.xpath("//*[text()='August']")).click();
		driver.findElement(By.xpath("//button//*[text()='15']"));
		List<WebElement> lt=driver.findElements(By.xpath("//*[contains(@class,'react-date-picker__inputGroup__input')]"));
		
		for(WebElement i: lt)
		{
			String att=i.getAttribute("value");
			System.out.println(att);
		}
		

	}

}
