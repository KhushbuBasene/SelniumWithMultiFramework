package SeleniumBasics;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class CheckBoxConcept {

	public static void main(String[] args) {
		//to select Senior citizen checkbox and validate if it checked or not
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		
		WebElement senoirCheckbox=driver.findElement(By.xpath("//*[contains(@id,'SeniorCitizenDiscount')]"));
		Assert.assertFalse(senoirCheckbox.isSelected());
		senoirCheckbox.isDisplayed();
		senoirCheckbox.isEnabled();
		senoirCheckbox.isSelected();
		
		senoirCheckbox.click();
		
		Assert.assertTrue(senoirCheckbox.isSelected());
	
		//To check no of checkbox and respective names
		
		List<WebElement> checkbox=driver.findElements(By.xpath("//*[@id='discount-checkbox']//input"));
		Assert.assertEquals(checkbox.size(), 5);
		
		List<WebElement> checkboxText=driver.findElements(By.xpath("//*[@id='discount-checkbox']//input/following-sibling::label"));
	
		for(int i=0;i<checkboxText.size();i++)
		{
			System.out.println("Checkbox of index " +i + " text is: " +checkboxText.get(i).getText());
		}
	}

}
