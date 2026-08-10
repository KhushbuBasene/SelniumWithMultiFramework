package SeleniumReadingConcepts;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadCSVFile {

	public static void main(String[] args) throws FileNotFoundException 
	
	{
			
		File file=new File(System.getProperty("user.dir") + "\\src\\test\\java\\SeleniumReadingConcepts\\CSVFile.csv");
		Scanner scanner=new Scanner(file);
		
		while(scanner.hasNextLine())
		{
			String line=scanner.nextLine();
			String[] data=line.split(",");
			
			
		/*	for(int i=0; i<data.length;i++)
			{
				System.out.println(data[i]);
			} */
			System.out.println(data[0] + "|" + data[1] + "|");
			
			
		}
		
		

	}

}
