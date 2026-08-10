package Selenium4Features;

import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v146.emulation.Emulation;
import org.testng.annotations.Test;

public class CDP_SetGeoLocation {
	
	@Test
	public void seleniumCommand()
	{
		
		ChromeOptions options = new ChromeOptions();

		options.addArguments("--disable-blink-features=AutomationControlled");
		options.setExperimentalOption("excludeSwitches",
		        Arrays.asList("enable-automation"));
		options.setExperimentalOption("useAutomationExtension", false);
		
		ChromeDriver driver=new ChromeDriver(options);
		DevTools devtools=driver.getDevTools();
		
		devtools.createSession();
		
		//all parameters are optional
		
		devtools.send(Emulation.setGeolocationOverride(Optional.of(40), Optional.of(3), Optional.of(1), 
														Optional.empty(),Optional.empty(),Optional.empty()
														,Optional.empty()));

		driver.get("https://www.google.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		
		driver.findElement(By.name("q")).sendKeys("netflix",Keys.ENTER);
		driver.findElements(By.cssSelector(".LC20lb.MBeuO.DKV0Md")).get(0).click();
		//driver.findElement(By.partialLinkText("Netflix")).click();		
	}
	@Test
	public void CMDCommand()
	{
		ChromeOptions options = new ChromeOptions();

		options.addArguments("--disable-blink-features=AutomationControlled");
		options.setExperimentalOption("excludeSwitches",
		        Arrays.asList("enable-automation"));
		options.setExperimentalOption("useAutomationExtension", false);
		
		
		ChromeDriver driver=new ChromeDriver(options);
		DevTools devTools=driver.getDevTools();
		devTools.createSession();
		
		HashMap map=new HashMap<String, Object>();
		map.put("latitude", 40);
		map.put("longitude", 3);
		map.put("accuracy",1);
		
		driver.executeCdpCommand("Emulation.setGeolocationOverride", map);
		
		driver.get("https://www.google.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		
		driver.findElement(By.name("q")).sendKeys("netflix",Keys.ENTER);
		driver.findElements(By.cssSelector(".LC20lb.MBeuO.DKV0Md")).get(0).click();
		//driver.findElement(By.partialLinkText("Netflix")).click();
		
	}
	/*
	 Generally user experience is in native language, localization testing
	 manually we can change the browser language in setting but via automation this can be done via CDP.
	 
	 */
}
