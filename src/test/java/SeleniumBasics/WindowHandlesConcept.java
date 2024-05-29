package SeleniumBasics;

import java.time.Duration;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class WindowHandlesConcept {

	public static void main(String[] args) {
	//	WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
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
	
	
	}

}
