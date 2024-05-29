package SeleniumBasics.Practicle_useOf_this_super;

import org.testng.annotations.Test;

public class TestClass3{
	
	int a;
	
	public TestClass3(int a)
	{
		this.a=a;
	}
	@Test
	public int multi()
	{
		a=a*2;
		System.out.println("value of a post addition is: "+a);
		return a;
	}
	
	@Test
	public int div()
	{
		a=a/2;
		System.out.println("value of a post substraction is: "+a);
		return a;
	}


}
