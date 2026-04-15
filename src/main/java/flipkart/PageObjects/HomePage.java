package flipkart.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import flipkart.AbstractComponents.AbstractComponents;

public class HomePage extends AbstractComponents {
	WebDriver driver;
	
	public HomePage(WebDriver driver) {	
		super(driver);
		this.driver = driver;
		
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="q")
	WebElement searchBox;
	
	@FindBy(xpath="//span[contains(@class,'b3wTlE') and @role ='button']")
	WebElement closePopUp;
	
	By closePopUpBY = By.xpath("//span[contains(@class,'b3wTlE') and @role ='button']");
	By searchBoxBy = By.name("x");
	
	public ProductListingPage searchItems(String product) {
		WaitForElementVisible(closePopUpBY);
		closePopUp.click();
		WaitForWebElementVisible(searchBox);
		searchBox.click();
		searchBox.sendKeys(product);
		searchBox.sendKeys(Keys.ENTER);
		return new ProductListingPage(driver);
	}
}
