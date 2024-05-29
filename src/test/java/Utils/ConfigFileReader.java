package Utils;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigFileReader {
	public String getReportConfigPath() throws Exception{
		Properties properties=new Properties();
//		\src\Utils\Configuration.properties
		FileReader reader=new FileReader(System.getProperty("user.dir")+"\\src\\test\\java\\Utils\\Configuration.properties");
		properties.load(reader);
		String reportConfigPath = properties.getProperty("reportConfigPath");
		if(reportConfigPath!= null) return reportConfigPath;
		else throw new RuntimeException("Report Config Path not specified in the Configuration.properties file for the Key:reportConfigPath");		
	}

}
