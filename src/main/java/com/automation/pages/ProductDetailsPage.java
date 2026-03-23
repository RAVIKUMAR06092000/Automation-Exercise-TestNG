package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage extends BasePage{
	
	private By productName = By.xpath("//h2[contains(text(),\"Blue Top\")]");
	private By category = By.xpath("//p[contains(text(), \"Category:\")]");
	private By price = By.xpath("//span[contains(text(), \"Rs.\")]");
	private By availability = By.xpath("//b[contains(text(), \"Availability\")]");
	private By condition = By.xpath("//b[contains(text(), \"Condition\")]");
	private By brand = By.xpath("//b[contains(text(), \"Brand\")]");
	
	public ProductDetailsPage(WebDriver driver)
	{
		super(driver);
	}
	
	public void isDetailedDetailIsVisible()
	{
//		9. Verify that detail detail is visible: product name, category, price, availability, condition, brand
		waitForVisibilityOfElement(productName);
		isDisplayed(productName);
		waitForVisibilityOfElement(category);
		isDisplayed(category);
		waitForVisibilityOfElement(price);
		isDisplayed(price);
		waitForVisibilityOfElement(availability);
		isDisplayed(availability);
		waitForVisibilityOfElement(condition);
		isDisplayed(condition);
		waitForVisibilityOfElement(brand);
		isDisplayed(brand);
	}

}
