package TestNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGSequenceConcepts {

	@BeforeSuite
	public void test()
	{
		System.out.println("Before Suite");
	}
	
	@AfterSuite
	public void test1()
	{
		System.out.println("After Suite");
	}

	@BeforeTest
	public void test2()
	{
		System.out.println("Before Test");
	}

	@AfterTest
	public void test3()
	{
		System.out.println("After Test");
	}

	@BeforeClass
	public void test4()
	{
		System.out.println("Before Class");
	}
	
	@AfterClass
	public void test6()
	{
		System.out.println("After Class");
	}
	@Test
	public void test7()
	{
		System.out.println("Inside Test");
	}

	@Test
	public void test8()
	{
		System.out.println("*************************");
	}
	
	@BeforeMethod
	public void test9()
	{
		System.out.println("Before Method");
	}
	
	@AfterMethod
	public void test10()
	{
		System.out.println("After Method");
	}
}
