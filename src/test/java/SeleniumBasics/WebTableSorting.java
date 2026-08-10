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
import org.testng.annotations.Test;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class WebTableSorting extends basePage{
	@Test
	public void webTableSorting() 
	{
		driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		/* Steps:
		 1. click on web element
		 2. click on sort button
		 3. get original elements
		 4. sort original elements
		 5. compare original and sort elements */

		// click on WebElement
		WebElement topDeals = driver.findElement(By.xpath("//*[text()='Top Deals']"));
		topDeals.click();

		Set<String> windows = driver.getWindowHandles();

		Iterator<String> it = windows.iterator();
		String ParentWindow = it.next();
		String ChildWindow = it.next();

		driver.switchTo().window(ChildWindow);
		System.out.println(driver.getCurrentUrl());

		// click on sort button
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//*[text()='Veg/fruit name']/following-sibling::*")));
		
		driver.findElement(By.xpath("//*[text()='Veg/fruit name']/following-sibling::*")).click();

		ArrayList<String> OriginalList = new ArrayList<String>();
		
		List<WebElement> vegNames = driver
				.findElements(By.xpath("//*[@class='sort-icon sort-descending']/tbody/tr/td[1]"));
		for (int i = 0; i < vegNames.size(); i++) 
		{
			OriginalList.add(vegNames.get(i).getText());
		}

		// or using Stream API Lambda expression
		List<Object> StreamOriginalList = vegNames.stream().map(s -> s.getText()).collect(Collectors.toList());
	
		// sort original list
		ArrayList<String> sortedList = new ArrayList<String>();
		for (int i = 0; i < OriginalList.size(); i++) 
		{
			sortedList.add(OriginalList.get(i));
		}

		// or using Stream API Lambda expression
		List<Object> SortedList = StreamOriginalList.stream().sorted().collect(Collectors.toList());
		Collections.sort(OriginalList);
		Assert.assertEquals(OriginalList, sortedList);

		pagination();
	}
	
	public static void pagination() {
		// to get price of Guava
		ArrayList<String> ArrayFruits = new ArrayList<String>();
		do {
			List<WebElement> fruitsname = driver.findElements(By.xpath("//table/tbody/tr/td[1]"));

			for (int i = 0; i < fruitsname.size(); i++) {
				ArrayFruits.add(fruitsname.get(i).getText());
			}
			System.out.println("List<WebElement>fruitsname contains " + ArrayFruits);

			if (!ArrayFruits.contains("Mango")) {
				System.out.println("inside if");
				driver.findElement(By.xpath("//*[@aria-label='Next']")).click();
			}
		} while (!ArrayFruits.contains("Mango"));

		// table/tbody/tr
	}
	
	//@Test
	public void fetchDataFromTable()
	{
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		WebElement webTable=driver.findElement(By.xpath("(//*[@id='product'])[1]"));
		List<WebElement> row=webTable.findElements(By.xpath(".//tr"));
		for(int i=0; i<row.size();i++)
		{
			List<WebElement> column=row.get(i).findElements(By.tagName("td"));
			
			for(int j=0;j<column.size();j++)
			{
			System.out.print(column.get(j).getText()+ "\t");
			}
			System.out.println();
		}
		driver.close();
		
	}

}
