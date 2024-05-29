package SeleniumBasics;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowkenLinkConcept {
	public static  ThreadLocal<WebDriver> threadLocalDriver = new ThreadLocal<>();

	public static void main(String[] args) throws IOException, MalformedURLException {
		
	/*	ChromeOptions opt=new ChromeOptions();
		opt.addArguments("disable-infobars");
		opt.addArguments("--remote-allow-origins=*");
		opt.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, true);
		opt.addArguments("ignore-certificate-errors");
	//	WebDriverManager.chromedriver().setup();
		
		WebDriver driver=new ChromeDriver(opt);
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		//step 1 to fetch all linkes of webpage
		
		List<WebElement> links=driver.findElements(By.xpath("//a[@href]"));
		
		for(int i=0;i<links.size();i++)
		{
			String url=links.get(i).getAttribute("href");
		//	URL url=new URL(attribute);
			HttpURLConnection conn=(HttpURLConnection)new URL(url).openConnection();
			conn.setRequestMethod("HEAD");
			conn.connect();
			
			int code=conn.getResponseCode();
			if(code>400)
			{
				System.out.println("The link with text " +links.get(i).getText()+ "is browken with code " +code);
				Assert.assertTrue(false);
			}
		
		}*/
		
		brokenImage();
		
		
		int a=123675432;
		String valA=String.valueOf(a);
	String[] arr=	valA.split("");
	System.out.println("first value of int is: "+arr[0]);
	System.out.println("last value is: "+(arr[arr.length-1]));
	int d=Integer.parseInt(arr[0]);
	int d3=Integer.parseInt(arr[arr.length-1]);
	int d2=d+d3;
	System.out.println("sum of first and last digit is: "+d2);
	}
		
		public static void brokenImage()
		{
			
		//	WebDriverManager.chromedriver().setup();
			ChromeOptions opt=new ChromeOptions();
			opt.setAcceptInsecureCerts(true);
			  DesiredCapabilities handlSSLErr = new DesiredCapabilities();
		        handlSSLErr.setCapability (CapabilityType.ACCEPT_INSECURE_CERTS, true);
		        handlSSLErr.setCapability(ChromeOptions.CAPABILITY, opt);
		        opt.merge(handlSSLErr);
			opt.addArguments("--remote-allow-origins=*");
			WebDriver driver=new ChromeDriver(opt);
		//	driver.get("https://makemysushi.com/404?#");
			
			 threadLocalDriver.set(driver);
			 
			 SoftAssert assert1=new SoftAssert();
			  //get thread-safe driver
			   
			 getDriver().get("https://rahulshettyacademy.com/AutomationPractice/");
			List<WebElement> img=driver.findElements(By.tagName("a"));
			
			ArrayList Linklist=new ArrayList<>();
			for(WebElement i:img)
			{
				Linklist.add(i.getAttribute("href"));
			}
			
			System.out.println("link size is: " +Linklist.size());
			
			for(int i=0;i<Linklist.size();i++)
			{
				
		//	Response res=	RestAssured.given().contentType("application/json").when().get(img.get(i).getAttribute("href"));
			Response res=	RestAssured.when().get(img.get(i).getAttribute("href"));
			System.out.println(res.getStatusCode());
			int sts=res.getStatusCode();
			
			if(sts>400)
			{
				System.out.println("the link with text" +img.get(i).getAttribute("href")+ "is broken with"
						+ "status code" +res.getStatusCode());
				assert1.assertTrue(false);

			}
		
		}
			assert1.assertAll();
		//	 getDriver().close();
		//	 getDriver().quit();
		}
		 public static WebDriver getDriver(){
		        return threadLocalDriver.get();
		    }

}
