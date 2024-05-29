package TestNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class ClassInventory {
	@BeforeSuite
	public void LoginToAOS()
	{
		System.out.println("login to AOS");
	}
	@Test
	public void InventoryOpenToInventory()
	{
		System.out.println("1. Inventory-->Open Inventory module");
	}
	
	@Test
	public void InventoryCreateNewInventory()
	{
		System.out.println("2. Inventory-->Create new Inventory");
	}
	@Test(groups="Regression")
	public void InventoryFetchInventory()
	{
		System.out.println("3. Inventory-->Fetch new Inventory");
	}
	@AfterSuite
	public void LogoutToAOS()
	{
		System.out.println("logout to AOS");
		
	}
	
	@BeforeClass
	public void BeforeClass()
	{
		System.out.println("BeforeClass");
	}
	@AfterClass
	public void AfterClass()
	{
		System.out.println("AfterClass");
	}
}

