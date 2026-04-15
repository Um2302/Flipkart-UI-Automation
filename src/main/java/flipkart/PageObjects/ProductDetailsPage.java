package flipkart.PageObjects;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import flipkart.AbstractComponents.AbstractComponents;

public class ProductDetailsPage extends AbstractComponents{
	WebDriver driver;
	public ProductDetailsPage(WebDriver driver) {
		super(driver);
		this.driver=driver;	
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (xpath="//div[normalize-space()='Add to cart' and @dir='auto']")
	WebElement addToCartButton;
	
	@FindBy(xpath="//div[normalize-space()='Go to cart' and @dir='auto']")
	WebElement goToCartButton;
	
	
	
	public void switchToNewTab() {
		String currentWindow = driver.getWindowHandle();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(driver -> driver.getWindowHandles().size()>1);
		
		for(String windowHandle : driver.getWindowHandles())
		{
			if(!windowHandle.equals(currentWindow)) {
				driver.switchTo().window(windowHandle);
				break;
			}
		}
		wait.until(driver -> ((JavascriptExecutor) driver)
		        .executeScript("return document.readyState").equals("complete"));
	}
	
	public void click(WebElement element) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    wait.until(driver -> element.isDisplayed() && element.isEnabled());

	    ((JavascriptExecutor) driver)
	        .executeScript("arguments[0].scrollIntoView({block:'center'});", element);

	    try {
	        element.click();  // real click
	    } catch (Exception e) {
	        // fallback ONLY if needed
	        ((JavascriptExecutor) driver)
	            .executeScript("arguments[0].click();", element);
	    }

	}
	
	public void clickAddtoCart() {
		By addToCartImage = By.xpath("//div[contains(@style,'translateY(0px) scale(1)')]");
		By addToCartText = By.xpath("//div[normalize-space()='Add to cart' and @dir='auto']");
		By finalLocator;

		if (isElementPresent(addToCartText)){
			System.out.println("Using TEXT button");
	        finalLocator = addToCartText;
		}
		
		else if(isElementPresent(addToCartImage)) {
			System.out.println("Using IMAGE button");
	        finalLocator = addToCartImage;

	    } else {
	        throw new RuntimeException("No Add to Cart button found");
	    }
		
		waitForElementToBeClickableBy(finalLocator);
		
		WebElement element = driver.findElement(finalLocator);
		click(element);
		System.out.println("Add to cart button clicked");
		
	}
	
	public CartPage goToCart() throws InterruptedException {
		
		By goToCartText = By.xpath("//div[normalize-space()='Go to cart' and @dir='auto']");
		By goToCartImage = By.xpath("//a[@title='Cart']");
		By finalLocatorCart;
		if(isElementPresent(goToCartText)) {
			finalLocatorCart=goToCartText;
		}
		else if(isElementPresent(goToCartImage)) {
			finalLocatorCart=goToCartImage;
		}
		else {
	        throw new RuntimeException("No Add to Cart button found");
	    }
		waitForElementToBeClickableBy(finalLocatorCart);
		WebElement finalCart = driver.findElement(finalLocatorCart);
		click(finalCart);
		
		return new CartPage(driver);
	}
	
}
