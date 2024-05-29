package SeleniumBasics;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class TakesScreenshotConcept extends basePage{

	public static void main(String[] args) throws Exception{
		
	//Assigning driver to TakesScreenshot interface	
	TakesScreenshot shot=(TakesScreenshot)driver;
		
	File source=shot.getScreenshotAs(OutputType.FILE);
	//create file at destination
	
	File dest=new File("path u want to store screenshots");
	
	//copying source into des
	
	FileUtils.copyFile(source, dest);
		

	}

}
