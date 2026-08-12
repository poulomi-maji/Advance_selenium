package property__File;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadDataFromPropertyFile {
	
	
	public String getData(String key) throws IOException {
		//taking the physical path of the file
		FileInputStream fis = new FileInputStream("C:\\Users\\lenovo\\Desktop\\New folder\\Selenium_M1\\Property File\\data.properties");
		//taking the control of property file
		Properties p = new Properties();
		//load the all keys and value
		p.load(fis);
		//fetch the username
		String data = p.getProperty(key);
		return data;
		
	}

}
