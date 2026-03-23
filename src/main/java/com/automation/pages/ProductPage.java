package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {
	
	private By productsVisible = By.xpath("//h2[contains(normalize-space(.), \'All Products\')]");
	private By searchBox = By.xpath("//input[@name = \"search\"]");
	private By searchButton = By.id("submit_search");
	private By viewproduct = By.cssSelector(".fa.fa-plus-square");
	
	public ProductPage(WebDriver driver)
	{
		super(driver);
	}
	
	public boolean isAllProductsVisible()
	{
		waitForVisibilityOfElement(productsVisible);
		return isDisplayed(productsVisible);
	}
	
	public void clickOnSearchBoxAndEnterProductName()
	{
		type(searchBox, "sleeveless");
		click(searchButton);
	}
	
	public void clickViewProduct()
	{
		waitForVisibilityOfElement(viewproduct);
		click(viewproduct);
	}
	


}