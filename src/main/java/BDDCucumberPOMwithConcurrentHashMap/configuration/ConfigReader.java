package BDDCucumberPOMwithConcurrentHashMap.configuration;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	private Properties prop;
	/**
	 * This method is used to load the properties from config.properties file
	 * @return properties prop object
	 * @throws IOException
	 */
	public Properties initProp() throws IOException
	{
		
		prop=new Properties();
		
		FileInputStream file=new FileInputStream("src/main/java/configuration/config.properties");
		prop.load(file);
		
		return prop;
		
	}

}
