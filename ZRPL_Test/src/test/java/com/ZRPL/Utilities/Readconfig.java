package com.ZRPL.Utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Readconfig {
	Properties pro;
	String appDirectory = "";
	public Readconfig() throws IOException
	{
		appDirectory = new File("").getAbsolutePath();
		File src=new File("src/test/resources/config.properties");
		try {
			FileInputStream fis = new FileInputStream(src);
			pro=new Properties();
			pro.load(fis);
		}
		catch (Exception e) 
		{
			System.out.println("Exception is" + e.getMessage());
		}
	}
	
	public String getbaseurl()
	{
		String baseurl= pro.getProperty("baseurl");
		return baseurl;
	}
	
	public String getInstitutionalEmail()
	{
		String institutionalEmail = pro.getProperty("institutionalEmail");
		return institutionalEmail;
	}
	
	public String getPersonalEmail()
	{
		String personalEmail = pro.getProperty("personalEmail");
		return personalEmail;
	}
	
	public String getMobileNumber()
	{
		String mobileNumber = pro.getProperty("mobileNumber");
		return mobileNumber;
	}
}
