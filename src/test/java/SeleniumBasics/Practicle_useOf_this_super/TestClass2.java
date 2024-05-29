package SeleniumBasics.Practicle_useOf_this_super;

import org.testng.annotations.Test;

public class TestClass2 extends TestClass3{
	
	
	int a;
	
	TestClass2(int a)
	{
		super(a);//parent class constructor is invoked
		this.a=a;
	}
	@Test
	public int addition()
	{
		a=a+5;
		System.out.println("value of a post addition is: "+a);
		return a;
	}
	
	@Test
	public int substraction()
	{
		a=a-1;
		System.out.println("value of a post substraction is: "+a);
		return a;
	}

}
