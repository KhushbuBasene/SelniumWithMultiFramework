package Selenium4Features;

import java.net.URI;
import java.util.function.Predicate;

import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.testng.annotations.Test;

public class CDP_AutheticationPopup {
	
	
	@Test 
	public void viaSeleniumCommand()
	{
		ChromeDriver driver=new ChromeDriver();
		DevTools devTools=driver.getDevTools();
		devTools.createSession();
		
		//predicate login is staored at variable called Uripredicate
		Predicate<URI> Uripredicate=uri -> uri.getHost().contains("the-internet.herokuapp.com");
		
		/* casting driver to Has Authetication class so that it support authenticating to a website, 
		 * otherwise driver will have no knowledge 
		 * register is used to register the username and password, when encouter that authentication popup
		 * predicatelogic, for what URL/condition driver has to apply that authentication, this a URL check
		 */
		((HasAuthentication)driver).register(Uripredicate, UsernameAndPassword.of("admin", "admin"));
		
		driver.get("https://the-internet.herokuapp.com/basic_auth");
	}
	

	/*
	  Predicate in Java is a Functional Interface that takes one argument and retrun boolean vlaues based on condition.
	  It’s commonly used for:

	 filtering elements
	 custom wait conditions
	 validation logic
	 stream operations
		
	 Basic Syntax 
	    Predicate<T> name = condition;	
	    
	 Example:
	 Predicate<Integer> isEven = num -> num % 2 == 0;

	 System.out.println(isEven.test(4)); // true
	 System.out.println(isEven.test(5)); // false
	 
	 
	  
	 */
}
