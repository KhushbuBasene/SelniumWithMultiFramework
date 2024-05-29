package JavaBrushUpPart1;

import java.io.File;
import java.io.FileInputStream;

public class try_catch_finally {
	
	static int i=5;
	static int j=0;
	
	public static void add()
	{
		try
		{
		int k=i/j;
		}
		
		//not possible to have other specific exception with main Exception
		
		/*
		 * catch(ArithmeticException | ArrayIndexOutOfBoundsException | Exception exe)
		{
			System.out.println("Inside catch block");
		}
		
		  catch(Exception |ArithmeticException | ArrayIndexOutOfBoundsException  exe)
		{
			System.out.println("Inside catch block");
		}*/
		
		//can't define other specific exception post main Exception, 
	
		/*catch(Exception ex)
		{
			System.out.println("Inside catch block");
		}
		
		catch(ArithmeticException ex)
		{
			System.out.println("Inside catch block");
		}
		
		catch(ArrayIndexOutOfBoundsException ex)
		{
			System.out.println("Inside catch block");
		}*/
		
		
		
		catch(ArithmeticException ex)
		{
			System.out.println("Inside catch block");
		}
		
		catch(ArrayIndexOutOfBoundsException ex)
		{
			System.out.println("Inside catch block");
		}
		
		catch(Exception ex)
		{
			System.out.println("Inside catch block");
		}
		
		finally
		{
			System.out.println("inside finally block");
		}
		
		//can not have multiple finally bloc
		
		/*
		 * finally
		 
		{
			System.out.println("inside finally block");
		}*/
	}

	public static void main(String[] args) {
		
		
			add();
	}

}

//we can't define/declare/initialize static variable inside try-catch block
//bcoz static variables get memory allocated during class loading, and try catch during run-time
class Example {
	
	public static void add()
	{
		//static int i;
		int i;
	}
	   public static void main(String args[]){
	      System.out.println("Hello");
	      try{
	        // static String path = "my_file";
	    	  String path = "my_file";
	         File file =new File(path);
	         FileInputStream fis = new FileInputStream(file);
	      }catch(Exception e){
	         System.out.println("Given file path is not found");
	      }
	   }
	}
