package TestNG;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import SeleniumBasics.basePage;
//import io.github.bonigarcia.wdm.WebDriverManager;

public class DataProviderConcept_JsonReadViaHashMap extends basePage{
	@Test(dataProvider="dataProvider")
//	public void SendkeyMethod(String name, String Id) 
	public void SendkeyMethod(HashMap<String,String> name)
	{
	//	WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));//it will be applicable for all the webelement
		driver.get("https://rahulshettyacademy.com/AutomationPractice/"); //it will wait till all the elements of page get loaded
		
		
	//	driver.findElement(By.xpath("//*[text()='Switch To Alert Example']/following-sibling::*")).sendKeys(name);
		driver.findElement(By.xpath("//*[text()='Switch To Alert Example']/following-sibling::*")).sendKeys(name.get("name"));
	}
	
	@DataProvider
	public Object[] dataProvider() throws IOException, ParseException
	{
	/*	String[][] arr={{"komal","Sonu"}, {"nitu","pk"}};
		return  arr; */
		
		//or using HashMap
		
	/*	HashMap<String, String> map=new HashMap<String, String>();
		map.put("name", "Khushbu");
		map.put("surname", "Nagpure");
		
		HashMap<String, String> map1=new HashMap<String, String>();
		map1.put("name", "Pravin");
		map1.put("surname", "Pravik");
		
		Object[][] to= {{map},{map1}};
		return to; 
		//OR
		//return new Object[][] {{map},{map1}};*/
		
		//via JSON to HashMap
		
		List<HashMap<String,String>> map=JsonFileReader("JsonReadAndStoreAsHasMap.json");
		
		return new Object[][] {{map.get(0)},{map.get(1)}};
		
	}

}
