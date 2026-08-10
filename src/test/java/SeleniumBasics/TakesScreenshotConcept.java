package SeleniumBasics;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TakesScreenshotConcept extends basePage{

	public static void main(String[] args) throws Exception{
	
	WebDriver driver=new ChromeDriver();
			
	//1. Full screenshot of Page	
	TakesScreenshot shot=(TakesScreenshot)driver;    //Assigning driver to TakesScreenshot interface
		
	File source=shot.getScreenshotAs(OutputType.FILE);
	
	File dest=new File("path u want to store screenshots .png"); 	//create file at destination
		
	FileUtils.copyFile(source, dest); //copying source into des
	
	//2. Partial Screenshots of WebElement only
	WebElement name=driver.findElement(By.cssSelector("[name='name']"));
	name.sendKeys("abc");

	File file=name.getScreenshotAs(OutputType.FILE);
	FileUtils.copyFile(file, new File("destinationPath.png"));
		

	}

}
