package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage
{
	private By singnup_loginbutton = By.xpath("//a[contains(text(),' Signup / Login')]");
	private By contact_Us_Page = By.xpath("//a[contains(text(),'Contact us')]");
	private By loggedInAs = By.xpath("//a[contains(text(),\"Logged in as\")]");
	private By logOutButton = By.xpath("//a[contains(text(),\"Logout\")]");
	private By viewCartButton = By.xpath("//a[contains(text(),'Cart')]");
	private By testCaseButton = By.xpath("//a[contains(text(),\"Test Cases\")]");
	private By productsButton = By.xpath("//a[@href='/products']");
	
//	a[href='/products']
	//a[@href='/products']
//	li a[href='/products']
	private By subscription = By.xpath("//h2[contains(text(),\"Subscription\")]");
	private By subscriptionEmail = By.id("susbscribe_email");
	private By subscriptionArrowButton = By.id("subscribe");
	private By subscriptionMessage = By.xpath("//div[contains(text(),\"You have been successfully subscribed!\")]");
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
 
	public String fetchHomePageTitle() 
	{
		return getPageTitle();
	}

	public boolean isHomePageVisible()
	{
		return driver.getTitle().contains("Automation Exercise");
	}

	public void view_cart()
	{
		driver.findElement(viewCartButton);
	}

	public void move_To_Contact_Us_page()
	{
		driver.findElement(contact_Us_Page);
	}

	public void clickSignupLogin() 
	{
		waitForVisibilityOfElement(singnup_loginbutton);
		click(singnup_loginbutton);
	}
	
	public void clickContactUsPage()
	{
		click(contact_Us_Page);
	}
	
	public void clickTestCaseButton()
	{
		click(testCaseButton);
	}
	
	public void clickProductsButton()
	{
		waitForVisibilityOfElement(productsButton);
		click(productsButton);
	}
	
	public void isLoggedInVisible()
	{
		waitForVisibilityOfElement(loggedInAs);
		isDisplayed(loggedInAs);
	}
	
	public void logOutUser()
	{
		click(logOutButton);
	}
	
	public boolean isSubscriptionVisible()
	{
		return isDisplayed(subscription);
	}
	
	public void typeSubscEmailAndOk()
	{
		type(subscriptionEmail, "ravi.kumar.123@gmail.com");
		click(subscriptionArrowButton);
		isDisplayed(subscriptionMessage);
	}
}