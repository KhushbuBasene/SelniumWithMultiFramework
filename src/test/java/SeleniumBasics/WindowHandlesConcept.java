package SeleniumBasics;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class WindowHandlesConcept {
	public static WebDriver driver;

	public void windowHandles(){

		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/loginpagePractise/#");
		driver.manage().window().maximize();
		
		driver.findElement(By.className("blinkingText")).click();
		
		Set<String> windows=driver.getWindowHandles();
		Iterator<String> windowIt=windows.iterator();
		
		String parentWindowHashCode=windowIt.next();
		String childWindowHashCode=windowIt.next();
		
		driver.switchTo().window(childWindowHashCode);
		
		String childTet=driver.findElement(By.xpath("//*[text()='mentor@rahulshettyacademy.com']")).getText();
		System.out.println("child wondow text is: "+childTet);
		
		String[] arr=childTet.split("@");
		System.out.println("Array 0 text is: "+arr[0]);
		System.out.println("Array 1 text is: "+arr[1]);
		
		String[] arr1=arr[1].split(" ");
		System.out.println("Array 0 text is: "+arr1[0]);
		
/**		String arrayString=	Arrays.toString(arr1);
		System.out.println("arrayString t is: "+arrayString);
		String[] a1=arrayString.split(" ");
		System.out.println("arrayString t is: "+a1[0]);	
		System.out.println("arrayString t is: "+a1[1]);
		*/
		driver.close();
		driver.switchTo().window(parentWindowHashCode);
		driver.findElement(By.cssSelector("*#username")).click();
		driver.findElement(By.cssSelector("*#username")).sendKeys(arr1[0]);
		
		//2. Check and Switch if Current window and other window is not same
		
		String CurrentWindow=driver.getWindowHandle();
		Set<String> Window=driver.getWindowHandles();
		for(String i: Window)
		{
			if(!(CurrentWindow.equals(i)))
			{
				driver.switchTo().window(i);
			}
		}
		
		//3. Switch to new TAB/WINDOW--->Selenium 4 feature
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.switchTo().newWindow(WindowType.WINDOW);
		
		//4. To click on Each Footer link and verify page is opening 
		
		WebElement footer=driver.findElement(By.xpath("//*[@id='gf-BIG']"));
		List<WebElement> discoutCoupons=footer.findElements(By.xpath("//*[@id='gf-BIG']//tr[1]//td[1]"));
		
		for(int i=0;i<discoutCoupons.size();i++)
		{
			System.out.println("foot coupon text us: " +discoutCoupons.get(i).getText());
			String keys=Keys.chord(Keys.CONTROL, Keys.ENTER);
			discoutCoupons.get(i).sendKeys(keys);
		}
	}

	//@Test
	public void LinkandLimitingWebdriverScopeConcept() {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();

		// 1. To find number of links present under webpage

		System.out.println("No of link in webpage is: " + driver.findElements(By.tagName("a")).size());

		// 2. To find number of link inside Footer section

		WebElement footer = driver.findElement(By.xpath("//*[@id='gf-BIG']"));
		System.out.println("No of link in footer is: " + footer.findElements(By.tagName("a")).size());

		// 3. To find number of link present under Footer -->Discount coupons
		footer = driver.findElement(By.xpath("(//*[@class='gf-t']/tbody/tr/td)[1]"));
		System.out.println("No of link in footer-->Discout coupons section is: " + footer.findElements(By.tagName("a")).size());

		// 4. To click on each link and verify if page is opening

		for (int i = 0; i < footer.findElements(By.tagName("a")).size(); i++) {
			String tabWithChord = Keys.chord(Keys.CONTROL, Keys.ENTER);
			footer.findElements(By.tagName("a")).get(i).sendKeys(tabWithChord);
		}
		// 5. To get Title of tags

		Set<String> windows = driver.getWindowHandles();
		Iterator<String> windowsIt = windows.iterator();
		while (windowsIt.hasNext()) {
			driver.switchTo().window(windowsIt.next());
			System.out.println("text of tabs are: " + driver.getTitle());

		}

	}
	@Test
	public void openWithGetTitle()
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://freelance-learn-automation.vercel.app/login");
		
		WebElement social=driver.findElement(By.xpath("//*[@class='social']"));
		
		for(int i=0;i<social.findElements(By.tagName("a")).size();i++)
		{
			String openNewLink=Keys.chord(Keys.CONTROL,Keys.ENTER);
			social.findElements(By.tagName("a")).get(i).sendKeys(openNewLink);
			System.out.println(driver.getTitle());
			if(driver.getTitle().contains("Facebook"))
			{
				driver.findElement(By.xpath("//input[@name='email']")).sendKeys("Khushbu");
			}
		}
		
		
	}
}
