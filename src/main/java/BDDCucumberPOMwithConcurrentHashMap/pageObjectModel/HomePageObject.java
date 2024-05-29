package BDDCucumberPOMwithConcurrentHashMap.pageObjectModel;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

/*import stepDefinition.here;
import stepDefinition.into;
import stepDefinition.the;
*/
public class HomePageObject {
	
	public WebDriver driver;
	public HomePageObject(WebDriver driver)
	{
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	

	@FindBy(how=How.XPATH, using="//*[@class='calendar icon']")
	private WebElement CalenderIcon;
	

	@FindBy(how=How.XPATH, using="(//*[@class='plus inverted icon'])[1]")
	private WebElement CalenderPlusButton;
	
	@FindBy(how=How.XPATH, using="//*[@class='item-text']")
	private List<WebElement> Modules;
	
	@FindBy(how=How.XPATH, using="//*[@name='title']")
	private WebElement Title;
	

	@FindBy(how=How.XPATH, using="//*[@class='react-datepicker__input-container']")
	private WebElement StartDate;
	

	@FindBy(how=How.XPATH, using="//*[@class='react-datepicker__month']//div[@class='react-datepicker__week']//div")
	private List<WebElement> StartDateCalender;
	
	@FindBy(how=How.XPATH, using="(//*[@class='react-datepicker__input-container'])[2]")
	private WebElement EndDate;
	

	@FindBy(how=How.XPATH, using="//*[@class='save icon']")
	private WebElement SaveIcon;
	
	//actions:
	
	public void homeModuleMousehover()
	{
		Actions act=new Actions(driver);
		act.moveToElement(CalenderIcon).build().perform();
			
	}
	
	public List<String> listOfModules()
	{
		List<String> list=new ArrayList<String>();
		List<WebElement> modules=Modules;
		for(WebElement i:modules)
		{
			System.out.println(i.getText());
			list.add(i.getText());
		}
		return list;
	}
	
	public void clickOnCalender() throws Exception
	{
		//CalenderPlusButton.click();

		  Actions act=new Actions(driver);
		  act.moveToElement(CalenderIcon).build().perform();
		  Thread.sleep(2000); 
		  try 
		  { 
			  CalenderPlusButton.click();
			  System.out.println("clicked on + icon via try"); 
		  }
		  catch(Exception e) 
		  {
			  act.moveToElement(CalenderPlusButton).click();
			  System.out.println("clicked on + icon via catch"); 
		  }
	}
	
	public void clickonTitle()
	{
		Title.click(); 
	}
	
	public void enterTitle(String TitleString)
	{
		
		Title.sendKeys(TitleString);
	}
	
	public List<WebElement> StartDate()
	{	  
			/*
			 * DateFormat dateFormat2 = new SimpleDateFormat("dd"); Date date2 = new Date();
			 * 
			 * String today = dateFormat2.format(date2);
			 * System.out.println("todays date is: " +today);
			 */

		  try
		  { 
			  StartDate.click(); 
		  } 
		  catch(Exception e) 
		  { 
			 Actions act=new Actions(driver);
			 act.moveToElement(StartDate).build().perform();
		  
		  }
		  //find the calendar WebElement
		 /**
		  * get todays date as number 
		  */
		 Calendar calender=Calendar.getInstance();
		 int todaysDate= calender.get(Calendar.DAY_OF_MONTH);
		 System.out.println("todays date is: " +todaysDate);
		  
		/**
		 * Integer to String conversion
		 */
		 int nextDay=todaysDate+1;
		 String nextDate= String.valueOf(nextDay);
		 
		  List<WebElement> columns=StartDateCalender;
		  
		  //comparing the text of cell with today's date and clicking it. for
		 for (WebElement cell : columns) 
		  { 
			 if (cell.getText().equals(nextDate)) 
			 {
				cell.click(); 
				System.out.println("clicked on next date");
				break; 
			 }
		  }
		  
		  return columns;
	}
	
	public void ClickOnSave()
	{
		  Actions act=new Actions(driver);
		  act.moveToElement(SaveIcon).build().perform();
		  SaveIcon.click();
	}
}
