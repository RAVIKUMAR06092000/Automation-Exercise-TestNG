package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class deleteAccountPage extends BasePage {

	private By accountDeletedMessage = By.xpath("//b[contains(text(),\"Account Deleted\")]");
	private By accountCreatedContinueButton = By.xpath("//*[contains(text(),\"Continue\")]");
	
	public deleteAccountPage(WebDriver driver)
	{
		super(driver);
	}
	
	public void accountDelete()
	{
		isDisplayed(accountDeletedMessage);
		click(accountCreatedContinueButton);		
	}

}
