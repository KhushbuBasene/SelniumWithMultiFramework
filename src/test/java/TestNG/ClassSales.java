package TestNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class ClassSales {
	
	@Test
//	@Parameters({"URL","PWD"})
//	public void viaParameterization(String url, int id)
	public void viaParameterization()
	{
	//	System.out.println("viaParameterization url value is: "+url +" and id is: " +id);
		System.out.println("viaParameterization url value is: ");
	}
	@Test
	public void SalesOpenToSales()
	{
		System.out.println("1. sales-->Open sales module");
	}
	
	@Test(groups="Regression")
	public void salesCreateNewSales()
	{
		System.out.println("2. sales-->Create new sales");
	}
	
	@Test(groups="Regression",dependsOnMethods="salesCreateNewSales")
	public void salesFetchSales()
	{
		System.out.println("3. sales-->Fetch new sales");
	}
	
	@BeforeMethod
	public void BeforeMethod()
	{
		System.out.println("BeforeMethod");
	}
	
	@AfterMethod
	public void AfterMethod()
	{
		System.out.println("AfterMethod");
	}
}
