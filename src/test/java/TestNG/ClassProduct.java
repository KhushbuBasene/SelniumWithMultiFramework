package TestNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ClassProduct {
	@Test
	public void productOpenToProduct()
	{
		System.out.println("1. Product-->Open Product module");
	}
	
	@Test
	public void productCreateNewProduct()
	{
		System.out.println("2. Product-->Create new Product");
	}
	@Test(groups="Regression")
	public void productFetchProduct()
	{
		System.out.println("3. Product-->Fetch new Product");
	}
	@BeforeTest
	public void BeforeTest()
	{
		System.out.println("BeforeTest");
	}
	@AfterTest
	public void AfterTest()
	{
		System.out.println("AfterTest");
	}
	
	@BeforeMethod
	public void BeforeMethod()
	{
		System.out.println("BeforeMethod class product");
	}
	
	@AfterMethod
	public void yyAfterMethod()
	{
		System.out.println("@AfterMethod class product");
	}
}
