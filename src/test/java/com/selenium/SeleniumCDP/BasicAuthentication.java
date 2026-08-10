package com.selenium.SeleniumCDP;
import java.net.URI;
import java.util.function.Predicate;

import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class BasicAuthentication {
	@Test
	public void usingPredicate() {
	
		
		ChromeDriver driver = new ChromeDriver();
		//predicate, consumer
		Predicate<URI> uriPredicate =uri ->  uri.getHost().contains("httpbin.org");
		
		((HasAuthentication)driver).register(uriPredicate,UsernameAndPassword.of("foo", "bar")); 
		
		driver.get("http://httpbin.org/basic-auth/foo/bar");
		
		//OR
		//2nd Option, passing username and password in url-->always add @ post password in url
		//but if u have @in user/pass, then go with 1st logic
		
		String userName="foo";
		String password="bar";
		String url ="http://" + userName + ":" +password+ "@httpbin.org/basic-auth/foo/bar";
		//	url = “https://” + username + “:” + password + “@” + domain;
		driver.get(url);
	
		
		   
		
	}
	

}
