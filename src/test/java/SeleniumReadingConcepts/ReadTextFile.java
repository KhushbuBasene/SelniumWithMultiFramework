package SeleniumReadingConcepts;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadTextFile {
	
	
	
	public static void main(String[] args) throws FileNotFoundException
	{
		
		File file=new File(System.getProperty("user.dir") +"\\src\\test\\java\\SeleniumReadingConcepts\\Text.txt");
		
		Scanner sec=new Scanner(file);
		
		//Approach 1 with While
		
	   while(sec.hasNextLine())
		{
			System.out.println(sec.nextLine());
		} 
		
		
		//Approach 2 with Delimeter
	   /*	sec.useDelimiter("\\Z");
		System.out.println(sec.next()); */
		
	}

}
