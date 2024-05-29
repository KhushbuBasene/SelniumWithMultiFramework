package SeleniumBasics;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class WebTableSorting {
public static WebDriver driver;
	public static void main(String[] args) {
	//	WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		driver.manage().window().maximize();
		//click on web element
		//click on sort button
		//get original elements
		//sort original elements
		//compare original and sort elements
		
		//click on Webelement
	WebElement topDeals=driver.findElement(By.xpath("//*[text()='Top Deals']"));
	topDeals.click();
	
	Set<String> windows=driver.getWindowHandles();
	
	Iterator<String> it=windows.iterator();
	String ParentWindow=it.next();
	String ChildWindow=it.next();
	
	driver.switchTo().window(ChildWindow);
	System.out.println(driver.getCurrentUrl());
	
	//click on sort botton
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Veg/fruit name']/following-sibling::*")));
	driver.findElement(By.xpath("//*[text()='Veg/fruit name']/following-sibling::*")).click();
	
	ArrayList<String> OriginalList=new ArrayList<String>();
	List<WebElement> vegNames=driver.findElements(By.xpath("//*[@class='sort-icon sort-descending']/tbody/tr/td[1]"));
	for(int i=0;i<vegNames.size();i++)
	{
		OriginalList.add(vegNames.get(i).getText());
	}
	
	//or using Stream API Lambad expression
	List<Object> StreamOriginalList=vegNames.stream().map(s->s.getText()).collect(Collectors.toList());
	
	//sort original list
	ArrayList<String> sortedList=new ArrayList<String>();
	for(int i=0;i<OriginalList.size();i++)
	{
		sortedList.add(OriginalList.get(i));
	}
	
	//or using Stream API Lambad expression
		List<Object> SortedList=StreamOriginalList.stream().sorted().collect(Collectors.toList());
	Collections.sort(OriginalList);
	Assert.assertEquals(OriginalList, sortedList);
	
	pagination();
	}
	
	public static void pagination()
	{
		//to get price of Guava
		ArrayList<String> ArrayFruits=new ArrayList<String>();
		do {
	List<WebElement>fruitsname=driver.findElements(By.xpath("//table/tbody/tr/td[1]"));
	
	for(int i=0;i<fruitsname.size();i++)
	{
		ArrayFruits.add(fruitsname.get(i).getText());
	}
	System.out.println("List<WebElement>fruitsname contains "+ArrayFruits);
	
	if(!ArrayFruits.contains("Mango"))
	{
		System.out.println("inside if");
		driver.findElement(By.xpath("//*[@aria-label='Next']")).click();
	}}
		while(!ArrayFruits.contains("Mango"));
		
		//table/tbody/tr
	}

}
