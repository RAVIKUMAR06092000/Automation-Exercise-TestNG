package com.automation.tests;

import org.testng.annotations.Test;

import com.automation.base.BaseTest;
import com.automation.pages.ContactUsPage;
import com.automation.pages.HomePage;
import com.automation.pages.LoginPage;
import com.automation.pages.ProductDetailsPage;
import com.automation.pages.ProductPage;
import com.automation.pages.TestCasePage;
import com.automation.pages.accountCreatedPage;
import com.automation.pages.deleteAccountPage;
import com.automation.pages.signUpPage;

import org.testng.Assert;

public class HomeTest extends BaseTest {

	@Test
	public void testCase1_Register_User() {
		HomePage homepage = new HomePage(getDriver());
		String actualTitle = homepage.fetchHomePageTitle();
		Assert.assertTrue(actualTitle.contains("Automation Exercise"), "Title does not match!");
		homepage.clickSignupLogin();
		LoginPage loginpage = new LoginPage(getDriver());
		String userSignUpValue = loginpage.isNewUserSignUpVisible();
		Assert.assertTrue(userSignUpValue.contains("New User Signup!"), "Text does not appear in the page");
		loginpage.enterSignUpDetails();
		signUpPage sup = new signUpPage(driver);
		sup.enterAccountInformation();
		sup.addressInformation();
		sup.createAccount();
		accountCreatedPage acp = new accountCreatedPage(driver);
		acp.accountCreated();
		acp.clickContinue();
		deleteAccountPage dap = new deleteAccountPage(driver);
		loginpage.deleteAccount();
		dap.accountDelete();
		Assert.assertTrue(actualTitle.contains("Automation Exercise"), "Title does not match!");
	}

	@Test
	public void testCase2_LoginUserWithCorrectEmailAndPassword() {
		HomePage homepage = new HomePage(getDriver());
		String actualTitle = homepage.getPageTitle();
		Assert.assertTrue(actualTitle.contains("Automation Exercise"),"Title does not match!");
		homepage.clickSignupLogin();
		LoginPage loginpage = new LoginPage(getDriver());
		String logInToYourAccount = loginpage.isLoginToYourAccountVisible();
		Assert.assertTrue(logInToYourAccount.contains("Login to your account"), "Text does not appear in the page");
		loginpage.enterLoginDetails();
		homepage.isLoggedInVisible();
//		deleteAccountPage dap = new deleteAccountPage(driver);
//		loginpage.deleteAccount();
//		dap.accountDelete();
//		Assert.assertTrue(actualTitle.contains("Automation Exercise"), "Title does not match!");	
	}

	@Test
	public void testCase3_LoginUserWithInCorrectEmailAndPassword()
	{
		HomePage homepage = new HomePage(getDriver());
		String actualTitle = homepage.getPageTitle();
		Assert.assertTrue(actualTitle.contains("Automation Exercise"),"Title does not match!");
		homepage.clickSignupLogin();
		LoginPage loginpage = new LoginPage(getDriver());
		loginpage.enterIncorrectLoginDetails();
		loginpage.isInvalidEmailOrPasswordVisible();
	}
	
	@Test
	public void testcase4_Logout_User()
	{
		HomePage homepage = new HomePage(getDriver());
		String actualTitle = homepage.getPageTitle();
		Assert.assertTrue(actualTitle.contains("Automation Exercise"),"Title does not match!");
		homepage.clickSignupLogin();
		LoginPage loginpage = new LoginPage(getDriver());
		String loginToYourAccount =  loginpage.isLoginToYourAccountVisible();
		Assert.assertTrue(loginToYourAccount.contains("Login to your account"), "Text does not appear in the page");
		loginpage.enterLoginDetails();
		homepage.isLoggedInVisible();
		homepage.logOutUser();
		String logintoyourAcc = loginpage.isLoginToYourAccountVisible();
		Assert.assertTrue(logintoyourAcc.contains("Login to your account"), "Text does not appear in the page");
	}
	
	@Test
	public void testcase5_RegisterUserWithExistingEmail()
	{
		HomePage homepage = new HomePage(getDriver());
		String actualTitle = homepage.getPageTitle();
		Assert.assertTrue(actualTitle.contains("Automation Exercise"),"Title does not match!");
		homepage.clickSignupLogin();
		LoginPage loginpage = new LoginPage(getDriver());
		String userSignUpValue = loginpage.isNewUserSignUpVisible();
		Assert.assertTrue(userSignUpValue.contains("New User Signup!"), "Text does not appear in the page"); 
		loginpage.enterExistingSignUpEmailDetails();
		loginpage.isAlreadyExistEmailVisible();
	}
	
	@Test
	public void testcase6_ContactUsForm()
	{
		HomePage homepage = new HomePage(getDriver());
		String actualTitle = homepage.getPageTitle();
		Assert.assertTrue(actualTitle.contains("Automation Exercise"),"Title does not match!");
		homepage.clickContactUsPage();
		ContactUsPage contactUsPage = new ContactUsPage(getDriver());
		contactUsPage.contact_us_name();
		contactUsPage.contact_us_email();
		contactUsPage.contact_us_message();
		contactUsPage.contact_us_subscribe_mail();
		contactUsPage.contact_us_submit();
		contactUsPage.acceptAlert();
	}
	
	@Test
	public void testcase7_VerifyTestCasePage()
	{
		HomePage homepage = new HomePage(getDriver());
		String actualTitle= homepage.getPageTitle();
		Assert.assertTrue(actualTitle.contains("Automation Exercise"),"Title does not match!");
		homepage.clickTestCaseButton();
		TestCasePage testcasepage = new TestCasePage(getDriver());
		testcasepage.isTitleVisible();
		
	}
	
	@Test
	public void testCase8_VerifyAllProductsAndProductDetailPage()
	{
		HomePage homepage = new HomePage(getDriver());
		String actualTitle = homepage.getPageTitle();
		Assert.assertTrue(actualTitle.contains("Automation Exercise"),"Title does not match!");
		homepage.clickProductsButton();
		ProductPage productpage = new ProductPage(getDriver());
		Assert.assertTrue(productpage.isAllProductsVisible());
		productpage.clickViewProduct();
		ProductDetailsPage productdetailspage = new ProductDetailsPage(getDriver());
		productdetailspage.isDetailedDetailIsVisible();
	}
	
	@Test
	public void testcase9_SearchProduct()
	{
		HomePage homepage = new HomePage(getDriver());
		String actualTitle = homepage.getPageTitle();
		Assert.assertTrue(actualTitle.contains("Automation Exercise"),"Title does not match!");
		homepage.clickProductsButton();
		ProductPage productpage = new ProductPage(getDriver());
		productpage.isAllProductsVisible();
		productpage.clickOnSearchBoxAndEnterProductName();
	}
	
	@Test
	public void testcase10_VerifySubscriptionInHomePage()
	{
		HomePage homepage = new HomePage(getDriver());
		String actualTitle = homepage.getPageTitle();
		Assert.assertTrue(actualTitle.contains("Automation Exercise"),"Title does not match!");
		Assert.assertTrue(homepage.isSubscriptionVisible());
		homepage.typeSubscEmailAndOk();
		
	}
	
	
}