package Selenium4Features;

import java.time.Duration;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v147.fetch.Fetch;
import org.openqa.selenium.devtools.v147.network.model.ErrorReason;
import org.testng.annotations.Test;

public class CDP_NetworkFailedRequest {
	
	
	@Test
	public void viaSelenium()
	{
		ChromeDriver driver=new ChromeDriver();
		DevTools devTools=driver.getDevTools();
		devTools.createSession();
		
		devTools.send(Fetch.enable(Optional.empty(), Optional.empty()));
		
		devTools.addListener(Fetch.requestPaused(), request->
		{
				if(request.getRequest().getUrl().contains("=shetty"))
				{
					devTools.send(Fetch.failRequest(request.getRequestId(), ErrorReason.FAILED));
				}
				else
				{
					devTools.send(Fetch.continueRequest(request.getRequestId(), Optional.empty(),
							Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
					
				}
		});
		
		driver.get("https://rahulshettyacademy.com/angularAppdemo/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		
		driver.findElement(By.cssSelector("button[routerlink*='library']")).click();
		
		//we can verify the presence of error message
		
		
	}
	
	/*
	 * To verify the custom message on webPage
	 * Network level fetch failure reason.
      Allowed Values: Failed, Aborted, TimedOut, AccessDenied, ConnectionClosed, ConnectionReset, ConnectionRefused,
      				  ConnectionAborted, ConnectionFailed, NameNotResolved, InternetDisconnected, AddressUnreachable, 
      				  BlockedByClient, BlockedByResponse
	 */

}
