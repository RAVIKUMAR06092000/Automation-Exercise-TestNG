package com.automation.pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage 
{
	protected WebDriver driver;
	public BasePage(WebDriver driver)
    {
        this.driver = driver;
    }
	    public String getPageTitle()
    {
        return driver.getTitle();
    }
    
    public void click(By locator)
    {
    	driver.findElement(locator).click();
    }
    
    public void type(By locator, String text)
    {
    	driver.findElement(locator).sendKeys(text);
    }
    
    public boolean isDisplayed(By locator)
    {
    	return driver.findElement(locator).isDisplayed();
    }
    
    public String getText(By locator)
    {
    	return driver.findElement(locator).getText();
    }
    public void isClickable(By locator)
    {
    	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
    	wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
	    
    public void waitForVisibilityOfElement(By locator)
    {
    	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
    	wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    	System.out.println("HI>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
    }
    
    public void acceptAlert()
    {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	Alert alert = wait.until(ExpectedConditions.alertIsPresent());
    	alert.accept();
    }
	    
}