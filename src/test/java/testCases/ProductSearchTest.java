package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.SearchPage;
import testBase.BaseClass;

public class ProductSearchTest extends BaseClass {

	//TC001
	@Test//(enabled=false)
	
	public void verifyProductSearchFunctionality() throws InterruptedException {
		
		HomePage hp = new HomePage(driver);
		hp.clickMyaccount();
		hp.clickLogin();
		
		LoginPage lp = new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clickLogin();
		
		SearchPage ps = new SearchPage(driver);
		String productName = "iMac";
		ps.enterProductName(productName);
		ps.clickSearchButton();
		
		Assert.assertTrue(ps.isProductDisplayed(productName));
		Thread.sleep(5000);
	}
	
	//TC002
	@Test//(enabled=false)
	
	public void verifySearchWithNonExistingProduct() throws InterruptedException {
		
		HomePage hp = new HomePage(driver);
		hp.clickMyaccount();
		hp.clickLogin();
		
		LoginPage lp = new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clickLogin();
		
		SearchPage ps = new SearchPage(driver);
		String productName = "fitbit";
		ps.enterProductName(productName);
		ps.clickSearchButton();
		
		Assert.assertTrue(ps.isNoProductMessageDisplayed(), "No-product message was not displayed");
		Thread.sleep(5000);
	}
	
	//TC003
	@Test //(enabled=false)
	public void verifySearchWithoutProductName() {
		
		SearchPage ps = new SearchPage(driver);
		
		ps.searchWithoutProductName();
		Assert.assertTrue(ps.isNoProductMessageDisplayed(), "No-product message was not displayed");
	}
	
	//TC005
	
	@Test
	public void verifySearchWithMultipleProducts() throws InterruptedException {
		
		SearchPage ps = new SearchPage(driver);
		
		ps.enterProductName("iMac");
		ps.clickSearchButton();
		
		Assert.assertTrue(ps.areMultipleProductsDisplayed(),"More than one product was not displayed in search results");
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
