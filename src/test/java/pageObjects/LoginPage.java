package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
	}
	

		@FindBy(xpath="//input[@id='input-email']") WebElement txtmEailAddress;
		@FindBy(xpath="//input[@id='input-password']") WebElement txtPassword;
		@FindBy(xpath="//input[@value='Login']") WebElement btnLogin;
		@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible' and contains(.,'Warning: No match for E-Mail Address and/or Password.')]") WebElement warningInvalidEmailOrPassword;
		
		public void setEmail(String email) {
			txtmEailAddress.sendKeys(email);
		}
		
		public void setPassword(String psw) {
			txtPassword.sendKeys(psw);
		}
		
		public void clickLogin() {
			btnLogin.click();
		}
		
		//TC002
		public boolean isInvalidEmailOrPasswordWarningDisplayed() {
			return warningInvalidEmailOrPassword.isDisplayed();
		}


}
