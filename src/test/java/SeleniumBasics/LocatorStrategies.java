package SeleniumBasics;

import static org.openqa.selenium.support.locators.RelativeLocator.with;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LocatorStrategies extends basePage{
	
	//@Test
	public void relativeLocatorsSelenium4()
	{
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		//above
		WebElement option3=driver.findElement(By.xpath("//input[@value='option3']"));
		WebElement option2=driver.findElement(with(By.tagName("input")).above(option3));
		option3.click();
		
		//below
		WebElement example=driver.findElement(By.xpath("//*[text()='Radio Button Example']"));
		WebElement openWindow=driver.findElement(with(By.tagName("input")).below(example));
		openWindow.click();
		
		//toLeftOf
		WebElement show=driver.findElement(By.xpath("//*[@value='Show']"));
		driver.findElement(with(By.tagName("input")).toLeftOf(show)).click();
		
		Assert.assertFalse(driver.findElement(By.xpath("//*[@placeholder='Hide/Show Example']")).isDisplayed());
		
		//toRightOf
		WebElement hide=driver.findElement(By.xpath("//*[@value='Hide']"));
		driver.findElement(with(By.tagName("input")).toRightOf(hide)).click();
		
		Assert.assertTrue(driver.findElement(By.xpath("//*[@placeholder='Hide/Show Example']")).isDisplayed());
		
		//near		
		WebElement Alert=driver.findElement(By.xpath("//input[@value='Alert']"));
		driver.findElement(with(By.tagName("input")).near(Alert)).click();
		
		Alert alt=driver.switchTo().alert();
		alt.getText();
		Assert.assertEquals(alt.getText().toString(), "Hello , Are you sure you want to confirm?");
	
				
		/* Reative locator doen't suppport flex elements
		 Relative locatros: It helps when elements do not have stable IDs/XPaths. */
	}
	
	//@Test
	public void locators() throws InterruptedException  //ctrl+shift+C --->To open the f12
	{
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		//By.Id
		driver.findElement(By.id("autocomplete")).sendKeys("india");
		
		//By.name
		driver.findElement(By.name("checkBoxOption2")).click();
		
		//By.className
		driver.findElement(By.className("inputs")).sendKeys("khushbu");
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//By.LinkText --> href full text
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		
		Thread.sleep(5);
		
		//By.partialLinkText --> href partial text
		driver.findElement(By.partialLinkText("Contact ")).click();
		
	}
	
	//@Test
	public void xPath()
	{
		
		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
		
		//following-sibling
		WebElement followingSibling=driver.findElement(By.xpath("//*[text()='Email']/following-sibling::input[@type='text']"));
		followingSibling.sendKeys("khuss009");
		
		//preceding-sibling
		WebElement precedingSibling=driver.findElement(By.xpath("//*[text()='Maria Anders']/preceding-sibling::td/*[@type='checkbox']"));
		precedingSibling.click();
		
		//parent
		WebElement parent=driver.findElement(By.xpath("//*[text()='Email']/parent::div[@class='container']/h1"));
		parent.getText();
		
		//child
		List<WebElement> children=driver.findElements(By.xpath("//*[@class='container']/child::input[@type='text']"));
		
		//descendant
		List<WebElement> descendant=driver.findElements(By.xpath("//*[@class='container']/descendant::button"));
		
		//ancestor
		WebElement ancestor=driver.findElement(By.xpath("//*[@class='buttons']/ancestor::div"));
		
		//following:
		WebElement following=driver.findElement(By.xpath("//*[text()='Last Name']/following::input[1]"));
		
		//preceding
		WebElement preceding=driver.findElement(By.xpath("//*[text()='Repeat Password']/preceding::input[4]"));
		
		//using AND
		driver.findElement(By.xpath("//*[@name='radioButton' and @value='radio1']"));
		
		//Youtube:
		//https://www.youtube.com/watch?v=aAWvwGFkySI
				
	}
		

}
