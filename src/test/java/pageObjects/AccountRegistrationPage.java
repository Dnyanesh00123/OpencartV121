package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {

	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
	}
	
	//TC001 TC005 Locators
	@FindBy(xpath="//input[@id='input-firstname']") WebElement txtfirstName;
	@FindBy(xpath="//input[@id='input-lastname']") WebElement txtlastName;
	@FindBy(xpath="//input[@id='input-email']") WebElement txtEmail;
	@FindBy(xpath="//input[@id='input-telephone']") WebElement txtTelephone;
	@FindBy(xpath="//input[@id='input-password']") WebElement txtPassword;
	@FindBy(xpath="//input[@id='input-confirm']") WebElement txtPasswordConfirm;
	@FindBy(xpath="//input[@name='newsletter' and @value='1']") WebElement btnYes;
	@FindBy(xpath="//input[@name='agree']") WebElement chkdPolicy;
	@FindBy(xpath="//input[@value='Continue']") WebElement btnContinue;
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']") WebElement msgConfirmation;
	
	//Newsletter page
	@FindBy(xpath="//a[normalize-space()='Continue']") WebElement btncontOnSucesspage;
	@FindBy(xpath="//a[normalize-space()='Subscribe / unsubscribe to newsletter']") WebElement lnkSubOrUnsubOnAccPage;
	@FindBy(xpath="(//input[@type='radio'])[1]") WebElement btnYesOnNewsLetterPage;
	@FindBy(xpath="//input[@type='submit']") WebElement btnContinueOnNewsLetterPage;
	@FindBy(xpath="//div[@class='alert alert-success alert-dismissible' and contains(.,'Success: Your newsletter subscription has been successfully updated!')]") WebElement msgSubcriptionConfirmation;
	//Success: Your newsletter subscription has been successfully updated!
	
	
	//TC004 Locators
	@FindBy(xpath="//div[@class='col-sm-10']//div[normalize-space()='First Name must be between 1 and 32 characters!']")
	WebElement firstNameError;
	
	@FindBy(xpath="//div[@class='col-sm-10']//div[normalize-space()='Last Name must be between 1 and 32 characters!']")
	WebElement lastNameError;
	
	@FindBy(xpath="//div[@class='col-sm-10']//div[normalize-space()='E-Mail Address does not appear to be valid!']")
	WebElement emailError;
	
	@FindBy(xpath="//div[@class='col-sm-10']//div[normalize-space()='Telephone must be between 3 and 32 characters!']")
	WebElement telephoneError;
	
	@FindBy(xpath="//div[@class='col-sm-10']//div[normalize-space()='Password must be between 4 and 20 characters!']")
	WebElement passwordError;
	
	@FindBy(xpath="//*[normalize-space()='Warning: You must agree to the Privacy Policy!']")
	WebElement privacypPolicyError;
	
	
	// User Register TC001
	
	public void setFirstName(String fname) {
		txtfirstName.sendKeys(fname);
	}
	
	public void setLastName(String lname) {
		txtlastName.sendKeys(lname);
	}
	
	public void setEmail(String email) {
		txtEmail.sendKeys(email);
	}
	
	public void setTelephone(String tel) {
		txtTelephone.sendKeys(tel);
	}
	
	public void setPassword(String psw) {
		txtPassword.sendKeys(psw);
	}
	
	public void setConfirmPassword(String psw) {
		txtPasswordConfirm.sendKeys(psw);
	}
	
	public void clickOnYes() {
		btnYes.click();
	}
	
	public void setPrivacyPolicy() {
		chkdPolicy.click();
	}
	
	public void clickOnContinue() {
		//soln1
		btnContinue.click();
				
//		//soln2
//		btnContinue.submit();
//		
//		//soln3
//		Actions act = new Actions(driver);
//		act.moveToElement(btnContinue).click().perform();
//		
//		//soln4
//		JavascriptExecutor js = (JavascriptExecutor)driver;
//		js.executeScript("arguments[0].click();", btnContinue);
//		
//		//soln5
//		WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		mywait.until(ExpectedConditions.elementToBeClickable(btnContinue)).click();
	}
	
	public String getConfirmationMsg() {
		try {
			return(msgConfirmation.getText());
		}catch(Exception e){
			return(e.getMessage());
		}
	}
	
	//NewsLetter subscription Methods
	public void clickOnContinueBtnOnSucessPage() {
		btncontOnSucesspage.click();
	}
	
	public void clickOnSubOrUnsubLink() {
		lnkSubOrUnsubOnAccPage.click();
	}
	
	public boolean isYesRadioBtnIsSelected() {
		return btnYesOnNewsLetterPage.isSelected();
	}
		
	public void clickOnContinueBtnOnNewsLetterPage() {
		btnContinueOnNewsLetterPage.click();
	}
	
	public String getSubcriptionConfirmationMsg() {
		try {
		return (msgSubcriptionConfirmation.getText());
		} catch(Exception e) {
			return (e.getMessage());
		}
	}
	
	
	//UI Validation methods TC004
	
    public String getFirstNameError() {
        return firstNameError.getText();
    }

    public String getLastNameError() {
        return lastNameError.getText();
    }

    public String getEmailError() {
        return emailError.getText();
    }

    public String getTelephoneError() {
        return telephoneError.getText();
    }

    public String getPasswordError() {
        return passwordError.getText();
    }
	
    public String getPrivacyError() {
        return privacypPolicyError.getText();
    }
	
    
}
