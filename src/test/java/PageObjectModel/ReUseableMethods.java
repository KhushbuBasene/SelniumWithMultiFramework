package PageObjectModel;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;

import Utils.ExcelUtils;

public class ReUseableMethods {
	
	WebDriver driver;
	JavascriptExecutor js;
	
	public ReUseableMethods(WebDriver driver) {
	this.driver=driver;
	}

	public void WaitTillVisibilityOfElementLocated(By findBy)
	{
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
		
		
	}
	
	public void ScollIntoViewElement(WebElement CheckOutButton)
	{
		 js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView", CheckOutButton);
		
	}
	
	public void ClickViaJavascript(WebElement Ele)
	{
		 js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();", Ele);
	}
	
	public void waitForPageLoad() {
		    ExpectedCondition<Boolean> pageLoadCondition = driver -> ((JavascriptExecutor) driver).executeScript("return document.readyState")
		        .equals("complete");
		    getWebDriverWait().until(pageLoadCondition);
		  }
	  
	public Wait<WebDriver> getWebDriverWait() {
		    return getWebDriverWait(30);
		  }
	
	  public Wait<WebDriver> getWebDriverWait(long waitTime) {
		    return new WebDriverWait(driver, Duration.ofSeconds(waitTime), Duration.ofSeconds(5));
		  }


}
