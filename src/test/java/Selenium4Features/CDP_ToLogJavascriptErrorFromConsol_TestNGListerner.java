package Selenium4Features;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v147.log.Log;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;
import org.testng.annotations.Test;

public class CDP_ToLogJavascriptErrorFromConsol_TestNGListerner {
	
	@Test
	public void viaSelenium()
	{
		WebDriver driver=new ChromeDriver();
		
		//Listerner - OnTestFailure 
		
		driver.get("https://example.com");

        LogEntries entry = driver.manage().logs().get(LogType.BROWSER); //get LogEntries object
        
        List<LogEntry> logs= entry.getAll(); //retrun all log entries

        for (LogEntry e : logs) {            //iterating through list and printing all message
            System.out.println(e.getLevel());
            System.out.println(e.getMessage());   //add in Log4j
        }
	}
	
	@Test
	public void viaCDPCommand()
	{
		ChromeDriver driver = new ChromeDriver();

		DevTools devTools = driver.getDevTools();
		devTools.createSession();

		devTools.send(Log.enable());

		devTools.addListener(Log.entryAdded(), logEntry -> {
		    System.out.println("JS Error: " + logEntry.getText());
		});

		driver.get("https://example.com");
	}
	
	
	/*
	 To get the JavaScript error at FrontEnd application.
	 JavaScript error comes at Console 
	 */

}
