package com.ZRPL.Utilities;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


public class BaseClass {
	
	protected String baseurl;
	protected String institutionalEmail;
	protected String personalEmail;
	protected String mobileNumber;
	
	public BaseClass()
	{
		try {
			Readconfig readConfig = new Readconfig();
			baseurl = readConfig.getbaseurl();
			institutionalEmail = readConfig.getInstitutionalEmail();
			personalEmail = readConfig.getPersonalEmail();
			mobileNumber = readConfig.getMobileNumber();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public WebDriver driver;
	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(baseurl);
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
}
