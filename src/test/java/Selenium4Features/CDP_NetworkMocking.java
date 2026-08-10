package Selenium4Features;

import java.time.Duration;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v147.fetch.Fetch;
import org.openqa.selenium.devtools.v147.network.Network;
import org.openqa.selenium.devtools.v147.network.model.Request;
import org.openqa.selenium.devtools.v147.network.model.Response;
import org.testng.annotations.Test;

public class CDP_NetworkMocking {
	/*
	 * change the url to get the response wrt to roles
	 * mocking of response to check the edge case scenarios
	 * e.g. to check the UI records wrt roles, etc.
	 */
	
	@Test
	public void selenium()
	{
	ChromeDriver driver =new ChromeDriver();
	DevTools devTools=driver.getDevTools();
	devTools.createSession();

	//enable the activity to listen, A domain for letting clients substitute browser's network layer 
	//with client code to mock and intercept
	
	devTools.send(Fetch.enable(Optional.empty(),Optional.empty()));
	
	//to manipulate the request, its an Event so we have to add listeners (Events, consumer) , 
	//fire the event and consumer consume the data return nothing
	
	devTools.addListener(Fetch.requestPaused(), request->
	
	{
		if(request.getRequest().getUrl().contains("=shetty"))
		{
			System.out.println("urlWithoutMock is " +request.getRequest().getUrl().toString());
			String NewMockedurl=request.getRequest().getUrl().replace("=shetty", "=BadGuy");
			System.out.println("NewMockedurl is " +NewMockedurl);
			
			//we have to continue post modifying the url
			devTools.send(Fetch.continueRequest(request.getRequestId(), Optional.of(NewMockedurl), 
												Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
		}
		else
		{
			devTools.send(Fetch.continueRequest(request.getRequestId(), Optional.of(request.getRequest().getUrl()), 
												Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
		}
	});
	
	driver.get("https://rahulshettyacademy.com/angularAppdemo/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
	
	driver.findElement(By.cssSelector("button[routerlink*='library']")).click();
	
	
	}
}
