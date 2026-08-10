package Selenium4Features;

import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v147.network.Network;
import org.openqa.selenium.devtools.v147.network.model.Request;
import org.openqa.selenium.devtools.v147.network.model.Response;
import org.testng.annotations.Test;

public class CDP_NetworkLogActivity {
	/*
	 * API logging can be done to debug the issue.
	 * Which API request in failed. 
	 * if something wrong in UI-->Mostly backend failure.
	 * instead of saying test as falky or rerun we can log the network response and status.
	 * Troubleshooting is faster to check if its backend api issue or UI issue.
	 * Listerners is important
	 */
	
	@Test
	public void selenium()
	{
	ChromeDriver driver =new ChromeDriver();
	DevTools devTools=driver.getDevTools();
	devTools.createSession();
	
	//Enables network tracking, network events will now be delivered to the client.
	
	devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty(), 
								 Optional.empty(), Optional.empty()));
	
	//Fired when page is about to send HTTP request.
	devTools.addListener(Network.requestWillBeSent(), request ->
	
	{
	 Request req=request.getRequest();
	 System.out.println("request url is: " +req.getUrl());
	 System.out.println("request header is: " +req.getHeaders());
	});
	
	//Fired when HTTP response is available.
	devTools.addListener(Network.responseReceived(), response->
	{
		Response res=response.getResponse();
		int status1=res.getStatus();
		if(status1>400)
		{
			System.out.println(res.getUrl() + "is failing with " +res.getStatus());
		}
	});
	
	driver.get("https://rahulshettyacademy.com/angularAppdemo/");
	driver.findElement(By.cssSelector("button[routerlink*='library']")).click();
	}
}
