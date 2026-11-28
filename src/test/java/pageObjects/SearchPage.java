package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchPage extends BasePage {

	public SearchPage(WebDriver driver) {
		super(driver);
		
	}

	@FindBy (xpath="//input[@placeholder='Search']") WebElement txtSearchBox;
	@FindBy (xpath="//div[@id='search']//button") WebElement btnSearch;
	@FindBy (xpath="//div[contains(@class,'product-thumb')]//h4/a") List<WebElement> searchedProductNames;
	@FindBy (xpath="//p[text()='There is no product that matches the search criteria.']") WebElement noProductMessage;
	
	public void enterProductName(String product) {
		txtSearchBox.sendKeys(product);
	}
	
	public void clickSearchButton() {
		btnSearch.click();
	}
	
	public boolean isProductDisplayed(String productName) {
		
		for(WebElement product: searchedProductNames) {
			if(product.getText().trim().equalsIgnoreCase(productName)) {
				return true;
			}
		}
		return false;
	}
	
	//TC002
	public boolean isNoProductMessageDisplayed() {
	    return noProductMessage.isDisplayed();
	}
	
	//TC003
	public void searchWithoutProductName() {
		btnSearch.click();
	}
	
	//TC005
	
	public boolean areMultipleProductsDisplayed() {
		return searchedProductNames.size()>1;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
 