package com.parabank.FileUtility;

import java.io.FileInputStream;
import java.util.Properties;

public class FileUtilityParaBank {
	//METHOD TO GET DATA FROM PROPERTY FILE 
		public String getDataFromPropertyFile(String filepath,String key) throws Throwable {
			FileInputStream fis = new FileInputStream(filepath);
			Properties pobj = new Properties();
			pobj.load(fis);
			String value = pobj.getProperty(key);
			return value;
		}
}
