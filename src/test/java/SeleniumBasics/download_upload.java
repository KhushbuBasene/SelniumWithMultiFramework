package SeleniumBasics;
import java.time.Duration;
import java.util.List;

import org.apache.commons.collections4.bag.SynchronizedSortedBag;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;


public class download_upload {
	@Test
	public void test() {

	WebDriver driver=new ChromeDriver();
	driver.get("https://rahulshettyacademy.com/upload-download-test/index.html");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
	//Click on Download
	
	driver.findElement(By.xpath("//*[@id='downloadButton']")).click();
	
	//click on Upload
	
	driver.findElement(By.xpath("//*[@type='file']")).sendKeys("C:/Users/LENOVO/Downloads/download.xlsx");
	
//	By message=By.xpath("//*[text()='Updated Excel Data Successfully']");
	By message=By.xpath("//*[@class='Toastify__toast-body']//div/following-sibling::div");
	
	WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(5000));
	wait.until(ExpectedConditions.visibilityOfElementLocated(message));
	
	System.out.println(driver.findElement(message).getText());
	
	wait.until(ExpectedConditions.invisibilityOfElementLocated(message));
	
	//to get Price of Apple
	
	WebElement table=driver.findElement(By.xpath("//*[@role='table']"));
	
	WebElement row=table.findElement(By.xpath("//*[@role='rowgroup']"));
	
	List<WebElement> fruitName=driver.findElements(By.xpath("//*[contains(@id,'row')]//div[2]//div"));
	
	List<WebElement> price=driver.findElements(By.xpath("//*[contains(@id,'row')]//div[4]//div"));
	
	for(int i=0;i<fruitName.size();i++)
	{
		if(fruitName.get(i).getText().contains("Apple"))
		{
			System.out.println(price.get(i).getText());
			break;
		}
	}
	
	driver.close();
	
	
	
	}
}
