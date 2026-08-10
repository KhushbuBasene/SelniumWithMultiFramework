package SeleniumBasics;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.security.DrbgParameters.Capability;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class RemoteWebDriverConcept {
	
	
	public static void main(String [] args) throws MalformedURLException {
		
		ChromeOptions options=new ChromeOptions();
		options.setPlatformName("windows 11");
		
		WebDriver driver=new RemoteWebDriver(new URL("seleniumGrid/hub url e.g. http://localhost:4444"),options);
	}

}
