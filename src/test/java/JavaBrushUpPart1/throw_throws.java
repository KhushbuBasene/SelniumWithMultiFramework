package JavaBrushUpPart1;

import java.util.Scanner;

public class throw_throws {
	static int i=10;
	static int j=0;
	
	public static void sum() throws ArithmeticException
	{
		int k=i/j;
		System.out.println(k);
	}

	public static void main(String[] args) {
		try {
		sum();
		}
		
		catch(Exception e)
		{
			System.out.println("inside main class");
		}
		
	}

}


class classone {
	static int i=10;
	static int j=0;
	
	public static void sum() 
	{
		try {
		int k=i/j;
		System.out.println(k);
		}
		catch(Exception e)
		{
			System.out.println("inside method");
		}
		
	}

	public static void main(String[] args) {
		
		sum();
		
	}

}


class youngAgeException extends RuntimeException
{
	
	youngAgeException(String message)
	{
		super(message);
	}
	
}


class test
{
	
public static void main(String[] args)
{
//	int age=16;
	Scanner sec=new Scanner(System.in);
	System.out.println("enter your age");
	
	int age=sec.nextInt();
	try 
	{
	if(age<18)
	{
		throw new youngAgeException("you are under age");
	}
	else
	{
		System.out.println("you can vote");
	}
	}
	catch(youngAgeException e)
	{
		e.printStackTrace();
	}
	
	System.out.println("hello");

}


}