package com.crm.fileutility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadFromProperty {

	public static String readProperty(String key) throws IOException {
		
		Properties prop = new Properties();
		FileInputStream fls = new FileInputStream("C:\\Automation selenium\\com.crm.OrangeHRM\\src\\test\\resources\\configuration.properties");
		prop.load(fls);
		return prop.getProperty(key);
	}
}
