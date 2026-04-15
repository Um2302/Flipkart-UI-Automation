package flipkart.PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import flipkart.AbstractComponents.AbstractComponents;

public class CartPage extends AbstractComponents{
	WebDriver driver;
	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".css-146c3p1.r-dnmrzs.r-1udh08x.r-1udbk01.r-3s2u2q.r-1iln25a.r-cqee49.r-1et8rh5.r-ubezar")
	List <WebElement> cartList;
	
	public boolean validateProducts(String productName) {
		visibilityOfAllElementsLocatedBy(By.cssSelector(".css-146c3p1.r-dnmrzs.r-1udh08x.r-1udbk01.r-3s2u2q.r-1iln25a.r-cqee49.r-1et8rh5.r-ubezar"));
		return cartList.stream()
				.anyMatch(p->p.getText().toLowerCase().contains(productName.toLowerCase()));
		
		
	}
}
