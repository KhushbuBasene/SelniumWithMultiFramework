package SeleniumBasics;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class ExcelReadConcept {
	
	public Object[][] ExcelReader(String path) throws IOException {
	File file=new File(path);
	FileInputStream str=new FileInputStream(file);
	
	XSSFWorkbook workbook=new XSSFWorkbook(str);
	XSSFSheet sheet=workbook.getSheetAt(0);
	
	int totalRow=sheet.getLastRowNum()+1;		
	int totalCell=sheet.getRow(1).getLastCellNum();
	
	System.out.println("Total no of row is: " +totalRow);
	System.out.println("Total no of cell is: " +totalCell);
	
	Object[][] arr=new Object[totalRow][totalCell];
	for(int i=1;i<totalRow;i++)
	{
		for(int j=0;j<totalCell;j++)
		{
			arr[i][j]=sheet.getRow(i).getCell(j).toString();
			System.out.println(arr[i][j]);
			
		}
		
		System.out.println();
	}
	return arr;
	}
	@DataProvider
	public Object[][] data() throws IOException
	{
		
		Object[][] arr1=ExcelReader("C:\\Users\\khushbu_basene\\OneDrive - SintecMedia Ltd\\Desktop\\TestDataExcel.xlsx");
	return arr1;
	
	}
	@Test(dataProvider="data")
	public void test(String username, String password)
	{
		
	//	WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://rahulshettyacademy.com/client");
		driver.findElement(By.id("userEmail")).sendKeys(username);
		driver.findElement(By.id("userPassword")).sendKeys(password);
		
	}

}
