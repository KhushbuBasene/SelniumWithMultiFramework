package SeleniumBasics.Practicle_useOf_this_super;

import org.testng.annotations.Test;

public class TestClass1 extends TestClass{
	

	
	@Test
	public void sports()
	{
		System.out.println("inside TestClass1 sports method");
	}
	
	@Test
	public void run()
	{
		System.out.println("inside TestClass1 run method");
	}
	
	
public static void main(String[] args)
{

	TestClass1 testT=new TestClass1();
	testT.sports();
	testT.run();
	

	TestClass testTt=new TestClass();
	testTt.run();
	
	TestClass testT2=new TestClass1();
	testT2.run();
	
//not possible
/*	TestClass1 testT3=new TestClass();
	testT3.sports();
	testT3.run(); */
	

}

}
