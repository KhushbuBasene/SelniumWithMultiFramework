package TestNG;

import org.testng.annotations.Test;
import org.testng.internal.thread.ThreadTimeoutException;

public class ExpectException {
	@Test(invocationTimeOut=1000,enabled=false,expectedExceptions=ThreadTimeoutException.class)
	public void methods()
	{
		int i=0;
		while(i==0)
		{
			System.out.println(i);
		}
		
	}
	@Test(invocationTimeOut=1000,expectedExceptions=NumberFormatException.class,enabled=true)
	public void methodst()
	{
		System.out.println("value of t is: ");
		String a="100A";
	int t=	Integer.parseInt(a);
		System.out.println("value of t is: "+t);
	}

}
