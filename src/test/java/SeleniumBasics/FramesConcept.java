package SeleniumBasics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class FramesConcept {

	public static void main(String[] args) {

		
	//	WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://jqueryui.com/droppable/");
		driver.manage().window().maximize();
		
		//to find number of frame inside DOM
		System.out.println(driver.findElements(By.tagName("iframe")).size());
//		driver.switchTo().frame(0); //refere to 1st frame
		driver.switchTo().frame(driver.findElement(By.cssSelector("iframe.demo-frame")));
		//Drag and Drop using action class
		
		Actions a=new Actions(driver);
		WebElement Source=driver.findElement(By.id("draggable"));
		WebElement dest=driver.findElement(By.id("droppable"));
		a.dragAndDrop(Source, dest).build().perform();
		
		driver.switchTo().defaultContent();
		
		driver.findElement(By.xpath("//*[text()='Accept']")).click();

	}

}
