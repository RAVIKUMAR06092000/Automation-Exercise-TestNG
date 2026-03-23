package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ViewCartPage {

	public void cart_subscription_email(WebDriver driver)
	{
		driver.findElement(By.xpath("//a[contains(text(),'Contact us')]"));
	}
	
	public void cart_submit_button(WebDriver driver)
	{
		driver.findElement(By.id("subscribe"));
	}
}
