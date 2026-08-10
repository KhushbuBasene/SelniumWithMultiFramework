package PageObjectModel;

import java.awt.Dimension;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import Utils.ExcelUtils;
import io.cucumber.java.After;
//import io.github.bonigarcia.wdm.WebDriverManager;
import io.cucumber.java.Scenario;

public class BaseTest extends ExcelUtils {
	
	public WebDriver driver;
	@BeforeMethod(alwaysRun=true)
	public WebDriver driverInitialization() throws IOException
	{
		Properties prop=new Properties();
		FileReader reder=new FileReader(System.getProperty("user.dir")+"\\src\\test\\java\\PageObjectModel\\property.properties");
		// FileInputStream str=new FileInputStream("path"); this will alos work, as load is expecting FileReader as well InputStream
		prop.load(reder);
		//passing values from jenkins/ cmd directly
		String Browser=System.getProperty("browser")!=null ? System.getProperty("browser") :prop.getProperty("browser");
		//String Browser=prop.getProperty("browser");
		
		/*if(Browser.equalsIgnoreCase("chrome"))
		{
			
		}
		else if(Browser.equalsIgnoreCase("chrome"))
		{
			
		}*/
		switch(Browser)
		{
		case "chrome":
		//	WebDriverManager.chromedriver().setup();	
			driver=new ChromeDriver();
			break;
		case "Edge":
		//	WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
			break;
		case "firefox":
		//	WebDriverManager.firefoxdriver().setup();
			driver=new FirefoxDriver();
			break;
		case "chromeheadless":
			ChromeOptions options = new ChromeOptions();
			//options.addArguments("--remote-allow-origins=*");
			options.addArguments("headless");
			options.addArguments("--window-size=1325x744");
			//options.addArguments("start-maximized"); not working
			driver=new ChromeDriver(options);
		//	driver.manage().window().setSize(new Dimension(1440,900));; not working
			break;
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		return driver;
	}
	
	public WebDriver OpneUrl() throws IOException
	{
		System.out.println("before method initialzing driver and opening url");
		driver.get("https://rahulshettyacademy.com/client");
		return driver;
	}
	
	@AfterMethod(alwaysRun=true)
	public void CloseDriver()
	{
		System.out.println("after method closing driver");
		driver.close();
	}
	
	
	@DataProvider()
	public Object[][] ExcelFileRedaer() throws IOException
	{
		Object obj [][]=readExcel();
		return obj;
	}

	public List<HashMap<String, String>> JsonFileReader() throws FileNotFoundException, JsonMappingException, JsonProcessingException
	{
		FileReader reader=new FileReader("JsonReadAndStoreAsHasMap.json");
		String JSONFile=reader.toString();
		
		ObjectMapper maper=new ObjectMapper();
		TypeReference<List<HashMap<String, String>>> typeRef=new TypeReference<List<HashMap<String,String>>>(){};
		List<HashMap<String,String>> map=maper.readValue(JSONFile, typeRef);
		return map;
	}
	
	
	public String getScreenShot(String testcasename, WebDriver driver) throws IOException
	{
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		File destination=new File(System.getProperty("user.dir")+"//screenshots//"+ testcasename + ".png");
		FileUtils.copyFile(source, destination);
		return System.getProperty("user.dir")+"//screenshots//"+ testcasename + ".png";
		
	}
	
	/*@After
	public void tearDown(Scenario scenario) {

	    if(scenario.isFailed()) {

	        byte[] screenshot =
	            ((TakesScreenshot)driver)
	            .getScreenshotAs(OutputType.BYTES);

	        scenario.attach(
	            screenshot,
	            "image/png",
	            "Failure Screenshot");
	    }
	} */
}
