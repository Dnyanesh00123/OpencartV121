package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class AccountRegistrationTest extends BaseClass {


	                                //TC001
	
	@Test(enabled=false, groups={"Regression","Master"})//enabled=false
	public void verifyRegistrationWithMandatoryFields() throws InterruptedException {
		
		logger.info("***Starting TC001_AccountRegistrationTest***");
		
		try {
		HomePage hp = new HomePage(driver);
		hp.clickMyaccount();
		logger.info("Clicked on my account link");
		hp.clickRegister();
		logger.info("Clicked on register link");
		
		AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
		logger.info("Providing customer details");
		regpage.setFirstName(randomString().toUpperCase());
		regpage.setLastName(randomString().toUpperCase());
		regpage.setEmail(randomString()+"@gmail.com");// randomly generate the email
		regpage.setTelephone(randomNumber());
		
		String password = randomAlphaNumberic();
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);
		
		regpage.setPrivacyPolicy();
		regpage.clickOnContinue();
		
		logger.info("Validating expected message");
		String confmsg = regpage.getConfirmationMsg();
		
		if(confmsg.equals("Your Account Has Been Created!")) {
			Assert.assertTrue(true);
		} else {
			
			logger.error("Test failed");
			logger.debug("debug logs..");
			Assert.assertTrue(false);
		}
		
		Thread.sleep(4000);
		
	    }catch(Exception e) {
		
		Assert.fail();
	    }
		logger.info("***TC001_AccountRegistrationTest Finished***");
			
	}
	
	                        // TC004
	
	@Test (enabled=false)
	public void verifyMandatoryFieldMessagesOnRegistration() throws InterruptedException {
		logger.info("***Starting TC001_AccountRegistrationTest***");
		
		HomePage hp = new HomePage(driver);
		hp.clickMyaccount();
		logger.info("Clicked on my account link");
		hp.clickRegister();
		logger.info("Clicked on register link");
		
		AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
				
		// Click Continue without entering any data
		regpage.clickOnContinue();
		
		// Validate error messages
		SoftAssert softAssert = new SoftAssert();
		softAssert.assertEquals(regpage.getFirstNameError(), "First Name must be between 1 and 32 characters!");
		softAssert.assertEquals(regpage.getLastNameError(), "Last Name must be between 1 and 32 characters!");
		softAssert.assertEquals(regpage.getEmailError(), "E-Mail Address does not appear to be valid!");
		softAssert.assertEquals(regpage.getTelephoneError(), "Telephone must be between 3 and 32 characters!");
		softAssert.assertEquals(regpage.getPasswordError(), "Password must be between 4 and 20 characters!");
		softAssert.assertEquals(regpage.getPrivacyError(), "Warning: You must agree to the Privacy Policy!");
		softAssert.assertAll();
			}

	                       // TC005
	@Test 
	public void testRegisterAccountWhenNewsletterIsSelected() {
	    
		try {
			HomePage hp = new HomePage(driver);
			hp.clickMyaccount();
			logger.info("Clicked on my account link");
			hp.clickRegister();
			logger.info("Clicked on register link");
			
			AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
			logger.info("Providing customer details");
			regpage.setFirstName(randomString().toUpperCase());
			regpage.setLastName(randomString().toUpperCase());
			regpage.setEmail(randomString()+"@gmail.com");// randomly generate the email
			regpage.setTelephone(randomNumber());
			
			String password = randomAlphaNumberic();
			regpage.setPassword(password);
			regpage.setConfirmPassword(password);
			regpage.clickOnYes();
			regpage.setPrivacyPolicy();
			regpage.clickOnContinue();
			regpage.clickOnContinueBtnOnSucessPage();
			regpage.clickOnSubOrUnsubLink();
			
			SoftAssert softAssert = new SoftAssert();
			boolean status = regpage.isYesRadioBtnIsSelected();
			softAssert.assertTrue(status, "Yes radio button is not selected");
			
			
			regpage.clickOnContinueBtnOnNewsLetterPage();
			
			// Validate subscription confirmation message
			softAssert.assertEquals(regpage.getSubcriptionConfirmationMsg(), "Success: Your newsletter subscription has been successfully updated!");
			softAssert.assertAll();
			
	} catch(Exception e) {
		Assert.fail();
	}
	
	}
	}
