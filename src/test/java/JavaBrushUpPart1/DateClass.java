package JavaBrushUpPart1;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateClass {
	
	public static void main(String[]args)
	{
		//To print current date using Date class
		
		Date d =new Date();
		System.out.println("current date via Date class is : "+d.toString());
		
		//To print date in diff. format using SimpleDateFormat class
		
		SimpleDateFormat SD=new SimpleDateFormat("MM/dd/YYYY");
		SimpleDateFormat SD1=new SimpleDateFormat("M/d/Y");
		SimpleDateFormat SD2=new SimpleDateFormat("MM/dd hh:mm:ss");
		System.out.println("current date via SimpleDateFormat class is : " +SD.format(d));
		System.out.println("current date via SimpleDateFormat class is : " +SD1.format(d));
		System.out.println("current date via SimpleDateFormat class is : " +SD2.format(d));
		
		//Tutorial point link format: https://www.tutorialspoint.com/java/java_date_time.htm
		
		
		
		
	}

}
