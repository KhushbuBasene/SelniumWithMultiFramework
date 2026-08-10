package Selenium4Features;

import java.util.Optional;	

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v147.network.Network;
import org.openqa.selenium.devtools.v147.network.model.ConnectionType;
import org.testng.annotations.Test;

public class CDP_NetworkSpeed {
	
	//to check the sync issue when we see inconsistency in test execution, to reduce flaky test count
	//Network emulation  -->Fake a network condition for testing
	//we have to listen to the events using Listener
	
	@Test
	public void viaSeleniumCmd()
	{
		
		ChromeDriver driver=new ChromeDriver();
		DevTools devTools=driver.getDevTools();
		devTools.createSession();
		
		devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), 
									 Optional.empty()));
		
		/* Boolen false, true=no network connection
		   Number latency, Number downloadThroughput,Number uploadThroughput*/
		
		//devTools.send(Network.emulateNetworkConditions(null, null, null, null, null, null, null, null)); deprecated
		
		//devTools.send(Network.overrideNetworkState(false, 400, 50000, 50000, Optional.of(ConnectionType.ETHERNET)));
		
		//to get the loading failure and timestamp, set boolen to true
		devTools.send(Network.overrideNetworkState(true, 400, 50000, 50000, Optional.of(ConnectionType.ETHERNET)));
			
		devTools.addListener(Network.loadingFailed(), loadingFailed->
		{
			System.out.println(loadingFailed.getErrorText());
			System.out.println(loadingFailed.getTimestamp());
		});
		Long startTime=System.currentTimeMillis();
		driver.get("https://rahulshettyacademy.com/angularAppdemo/");
		
		driver.findElement(By.linkText("Browse Products")).click();
		
		driver.findElement(By.linkText("Selenium")).click();
		
		driver.findElement(By.cssSelector(".add-to-cart.btn")).click();
		
		System.out.println(driver.findElement(By.xpath("//p[@class='sp']")).getText());
		
		Long endTime=System.currentTimeMillis();
		
		System.out.println(endTime-startTime); //552 824ms
		
		driver.close();
	}

}
