package Selenium4Features;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v147.network.Network;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableList;

public class CDP_BlockNetworkRequest {
	
	@Test
	public void viaSeleniumMethods()
	{
		
		ChromeDriver driver=new ChromeDriver();
		DevTools devTools=driver.getDevTools();
		devTools.createSession();
		
		devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), 
				                     Optional.empty()));
		
		devTools.send(Network.setBlockedURLs(Optional.empty(),Optional.of(ImmutableList.of("*.jpg","*.css"))));
		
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
	
	@Test
	public void viaCDPCommand() //not working
	{
		ChromeDriver driver=new ChromeDriver();
		DevTools devTools=driver.getDevTools();
		devTools.createSession();
		
		HashMap map=new HashMap<Object,Object>();
		
		driver.executeCdpCommand("Network.enable", map);
		
		LinkedHashMap map1=new LinkedHashMap<String,Object>();
		//map1.put("urlPatterns", Optional.empty());
		map1.put("urls", "*.jpg");
		map1.put("urls", "*.css");
		
		driver.executeCdpCommand("Network.setBlockedURLs", map1);
		Long startTime=System.currentTimeMillis();
		driver.get("https://rahulshettyacademy.com/angularAppdemo/");
		
		driver.findElement(By.linkText("Browse Products")).click();
		
		driver.findElement(By.linkText("Selenium")).click();
		
		driver.findElement(By.cssSelector(".add-to-cart.btn")).click();
		
		System.out.println(driver.findElement(By.xpath("//p[@class='sp']")).getText());
		
		Long endTime=System.currentTimeMillis();
		
		System.out.println(endTime-startTime); //552 824
		
		driver.close();
		
	}

}
