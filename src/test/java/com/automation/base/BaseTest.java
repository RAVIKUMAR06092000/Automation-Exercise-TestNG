package com.automation.base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.automation.driverfactory.DriverFactory;
import org.openqa.selenium.WebDriver;


public class BaseTest {
	
	protected WebDriver driver;

	public WebDriver getDriver() {
	    return driver;
	}
	
	@BeforeMethod()
	public void setup()
	{
		driver = DriverFactory.initDriver();
        driver.get("https://automationexercise.com/");
	}
	
	@AfterMethod()
	public void teardown()
	{
		DriverFactory.quitDriver();
	}
}