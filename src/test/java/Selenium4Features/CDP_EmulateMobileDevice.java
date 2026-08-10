package Selenium4Features;

import java.time.Duration;
import java.util.HashMap;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v147.emulation.Emulation;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CDP_EmulateMobileDevice {
	public static ChromeDriver driver;
	
	@Test(priority=0)
	public void seleniumMethod()
	{
	driver=new ChromeDriver();
	DevTools devtools=driver.getDevTools();
	devtools.createSession();
	
	//using Selenium commands to invoke CDP-->invoke and get access to chromeDevTools.
	
	devtools.send(Emulation.setDeviceMetricsOverride(430, 932, 50, true,
					Optional.empty(),Optional.empty(),Optional.empty(),Optional.empty(),
					Optional.empty(),Optional.empty(),Optional.empty(),Optional.empty(),
					Optional.empty(),Optional.empty(),Optional.empty(),Optional.empty()));
	
	driver.get("https://rahulshettyacademy.com/angularAppdemo/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));

	driver.findElement(By.cssSelector(".navbar-toggler-icon")).click();
	
	String LibraryText=driver.findElement(By.linkText("Library")).getText();
	System.out.println("library test using seleniumMethod is: "+LibraryText);
	
	Assert.assertEquals(LibraryText, "Library");
	
	driver.close();
		
	}
	
	@Test(dependsOnMethods="seleniumMethod")
	public void cdpMethod()
	{
		
	//using direct CDP commands -->invoke and get access to chromeDevTools.
		
	DevTools devtools=driver.getDevTools();	
	devtools.createSession();
	
	HashMap map=new HashMap<Integer,Object>();
	map.put("width", 430);
	map.put("height", 932);
	map.put("deviceScaleFactor", 50);
	map.put("mobile", true);
    
	driver.executeCdpCommand("Emulation.setDeviceMetricsOverride", map);
	
	driver.get("https://rahulshettyacademy.com/angularAppdemo/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));

	driver.findElement(By.cssSelector(".navbar-toggler-icon")).click();
	
	String LibraryText=driver.findElement(By.linkText("Library")).getText();
	System.out.println("library test using CMD command is: "+LibraryText);
	
	Assert.assertEquals(LibraryText, "Library");	
	
	driver.close();
		
	}

}
