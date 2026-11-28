package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {

	                                  // Test001
	@Test(enabled=false, groups={"Sanity","Master"})
	public void testLoginWithValidCredentials() {
		logger.info("*** Starting TC002_LoginTest ***");
		
		try {
		//Home page
		HomePage hp = new HomePage(driver);
		hp.clickMyaccount();
		hp.clickLogin();
		
		//Login page
		LoginPage lp = new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clickLogin();
		
		//My Account
		MyAccountPage macc = new MyAccountPage(driver);
		boolean targetpage = macc.isMyAccountPageExist();
		
		//Assert.assertEquals(targetpage, true, "Login failed");
		Assert.assertTrue(targetpage);
		} 
		
		catch (Exception e) {
			Assert.fail();
		}
		
		logger.info("*** TC002_LoginTest Finished ***");
		
	}
	
	                                               //Test002
	@Test
	public void testLoginWithInvalidCredentials() {
		
		        //Home page
				HomePage hp = new HomePage(driver);
				hp.clickMyaccount();
				hp.clickLogin();
				
				//Login page
				LoginPage lp = new LoginPage(driver);
				lp.setEmail(p.getProperty("email"));
				lp.setPassword(p.getProperty("password"));
				lp.clickLogin();
				//Assert.assertTrue(lp.isInvalidEmailOrPasswordWarningDisplayed(),"Invalid email or password warning is not displayed");
				
				boolean status = lp.isInvalidEmailOrPasswordWarningDisplayed();
				System.out.println("Warning displayed: " + status);
				Assert.assertTrue(status, "Invalid email or password warning is not displayed");
	}
}
