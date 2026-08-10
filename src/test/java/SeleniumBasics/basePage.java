package SeleniumBasics;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

//import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class basePage {
	public static WebDriver driver;
	
	@Test
	public void setUp() throws Exception {
	
		/**ChromeDriver is  class
		 * below we are creating an object of CDriver class to access the methods available under CDriver class
		 * but test will might not run on other drivers(edge,safari,firefox etc) i.e. cross browser testing not possible
		 */
	//	ChromeDriver driver=new ChromeDriver();
	//	chromedriver.location();//chromeDriver methods
		
		/**WebDriver is an interface--> will have some unimplemented methods like 
		 * void get(String url); String getTitle();void close();void quit();
		 * creating object of chromDriver, storing it in variable driver , which is of type Webdriver interface
		 * below code ChromeDriver is implementing WebDriver methods ,typecasting
		 */
		
		/**Implement the methods which are exposed by webdriver interface*/
	//	WebDriver driver=new ChromeDriver();
		
		/**we can also use below */
	//	RemoteWebDriver remoteWebDriver=new ChromeDriver();
		
		/**selenium 3 version*/
	//	System.setProperty(null, null);
	//	WebDriver driver1=new ChromeDriver();
		
		/**WebDriverManager 4.0 version*/
	//	WebDriverManager.chromedriver().setup(); 
    //	WebDriver driver2=new ChromeDriver();
		
		/**WebDriverManager 5.0 version*/
	//	WebDriverManager.chromedriver().setup();
		
		Logger log=LogManager.getLogger(this.getClass());
		
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));//it will be applicable for all the webelement
		driver.get("http://google.com"); //it will wait till all the elements of page get loaded
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println("Title of page is: "+driver.getTitle());
		log.info("Title of page is: "+driver.getTitle());
		
		driver.navigate().back();
		System.out.println("Title of page is: "+driver.getTitle());
		
		driver.navigate().forward();
		System.out.println("Title of page is: " +driver.getTitle());
		
		System.out.println("Current URL of page is: " +driver.getCurrentUrl());
		Thread.sleep(10000);
		
		System.out.println("Title of page is: "+driver.getTitle());
		System.out.println("souce page is: "+driver.getPageSource());
	//	WebElement id=driver.findElement(By.id("idToken1"));
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	/**	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("h1.text-center"))));*/
		
    /** driver.findElement(By.id("idToken1")).sendKeys("SupportDev@sincdev.com");
		driver.findElement(By.name("callback_1")).sendKeys("Oper@t1ve");
		driver.findElement(By.id("loginButton_0")).click();

	//	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.className("headerbar-logo"))));
		Thread.sleep(20000);
		System.out.println(driver.getTitle());
	//	List<WebElement> loginSucc=driver.findElements(By.xpath("//*[@class='op-avatar']"));
		List<WebElement> loginSucc=driver.findElements(By.cssSelector("button.op-avatar"));
		if(loginSucc.size()>0)
		{
			System.out.println("login successful");
			
		}
		System.out.println(loginSucc.size());	
		
		*/
		//driver.close();
	}
	
	
	public List<HashMap<String, String>> JsonFileReader(String filepath) throws IOException, ParseException
	{
		FileReader reader=new FileReader(filepath);
		String JSONFile=reader.toString();
		
		JSONParser parser=new JSONParser();
		Object JavaObject1=parser.parse(reader);
		System.out.println("JavaObject is: " +JavaObject1);
		
	/*	File file=new File(filepath);
		
		FileInputStream JSONFile=new FileInputStream(file.toString());*/
		
		
		System.out.println("JSONFile: "+JSONFile);

		//String to JAVA Object
	/*	JSONParser parser=new JSONParser();
		Object JavaObject1=parser.parse(reader);
		System.out.println("JavaObject is: " +JavaObject1);
		
		//JAVA object to JSONObject
		JSONArray JsonCoursesArray=(JSONArray)JavaObject1;
		System.out.println("JsonCoursesArray is: " +JsonCoursesArray);*/
		
		//String JSONFile=FileUtils.readFileToString(new File(filepath), StandardCharsets.UTF_8);
		
		ObjectMapper maper=new ObjectMapper();
		TypeReference<List<HashMap<String, String>>> typeRef=new TypeReference<List<HashMap<String,String>>>(){};
		List<HashMap<String,String>> map=maper.readValue(JavaObject1.toString(), typeRef);
		return map;
	}
	
	@BeforeTest
	public void driverInstallation()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
	}

		
	

}
