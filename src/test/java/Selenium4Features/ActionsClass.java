package Selenium4Features;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsClass {

	// ctrl+shift+o ==shortcut for import

	public static WebDriver driver;
	public static Actions act;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		driver.get("https://the-internet.herokuapp.com/drag_and_drop");
		
	 /*	Actions class is used to perform 
		1. Drag and Drop
		2. MouseOver
		3. Keyboard event
		4. double click
		5. page down 
		6. context click  -->To click on native element, screen open after right click on mouse
		7. click --> post ElementNotInterceptible Exception
		8. To send text in captital letter
		*/
		
		Actions act = new Actions(driver);
		
		// 1. Drag and Drop
		WebElement drag=driver.findElement(By.xpath("//*[@id='column-a']"));
		WebElement drop=driver.findElement(By.xpath("//*[@id='column-b']"));
		act.dragAndDrop(drag, drop).build().perform(); //-->compile and execute
		
		//act.dragAndDrop(src, x,y).build().perform(); Drag and Drop to specific element
		
		// 2. mouse hover --> to get the hidden element and perform the action
		driver.get("https://www.amazon.in/");
		WebElement signInMH = driver.findElement(By.xpath("(//a[@data-nav-role='signin'])[1]"));
		act.moveToElement(signInMH).build().perform();

		// mouse hover --> to scroll till the element
		WebElement header = driver.findElement(By.xpath("//*[text()='Fashion Brands']7"));
		act.moveToElement(header).click().perform();	
		
		// 3. Keyboard event--> Ctrl A+ Ctrl C+ Ctrl V
		act.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).build().perform();
		act.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).build().perform();
		act.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).build().perform();	
		
		// 4. Double click
		act.doubleClick().build().perform();
		
		// 5. Page Down/Scroll Down
		act.sendKeys(Keys.PAGE_DOWN).build().perform();
		
		// 6. Context click
		act.contextClick(header).build().perform();	
		
		// 7. To send text in capital letters
		act.keyDown(Keys.SHIFT).sendKeys("HELLO").build().perform();

		// mouseHover();
		// mouseHoverAsScrollDown();
	}

	public static void mouseHover() {

		// 1. mouse hover --> to get the hidden element and perform the action
		driver.get("https://www.amazon.in/");

		WebElement signInMH = driver.findElement(By.xpath("(//a[@data-nav-role='signin'])[1]"));

		act.moveToElement(signInMH).build().perform();

		WebElement signIn = driver.findElement(By.xpath("//*[text()='Sign in']"));

		signIn.click();
		driver.close();
	}

	public static void mouseHoverAsScrollDown() {

		// 2. mouse hover --> to scoll till the element
		driver.get("https://www.amazon.in/");

		WebElement header = driver.findElement(By.xpath("//*[text()='Fashion Brands']7"));

		act.moveToElement(header).click().perform();

		// driver.quit();

	}

}
