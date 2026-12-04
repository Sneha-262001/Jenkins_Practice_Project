package Utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {

	public String readDataFromPropertiesFile(String key) throws IOException {
		FileInputStream fis=new FileInputStream(".\\src\\main\\resources\\Config.properties");
		Properties pobj=new Properties();
		pobj.load(fis);
//		String value = pobj.getProperty(key);
//		return value;
		
		return pobj.getProperty(key);
		
	}
	
}
