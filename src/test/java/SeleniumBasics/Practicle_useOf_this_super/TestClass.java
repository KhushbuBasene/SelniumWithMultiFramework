package SeleniumBasics.Practicle_useOf_this_super;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestClass {
	
	
	@Test
	public void run()
	{
		System.out.println("inside TestClass run method");
	}
	
	@BeforeTest
	public void swim()
	{
		System.out.println("inside TestClass swim @BeforeTest method");
	}
	
	@BeforeMethod
	public void badminton()
	{
		System.out.println("inside TestClass badminton @BeforeMethod method");
	}

}
