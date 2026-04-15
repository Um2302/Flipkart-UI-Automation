package flipkart.PageObjects;
import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import flipkart.AbstractComponents.AbstractComponents;

public class ProductListingPage extends AbstractComponents{
	
	WebDriver driver;
	
	public ProductListingPage (WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	By productsBy = By.xpath("//div[contains(@class,'RG5Slk')]");
	@FindBy(xpath = "//div[contains(@class,'RG5Slk')]")
	List<WebElement> products;
	
	@FindBy(xpath = "//div[text()='Availability']")
	WebElement availabileFilter;
	
	@FindBy(xpath = "//label[.//div[text()='Exclude Out of Stock']]")
	WebElement outOfStock;
	
	@FindBy(xpath="//div[text()='Price -- Low to High']")
	WebElement sortLowtoHigh;
	
	By costListBy = By.cssSelector(".hZ3P6w.DeU9vF");
	By outOfStockLocator = By.xpath("//label[.//div[text()='Exclude Out of Stock']]");
	

	
	public void applyFilters() {
		((JavascriptExecutor) driver)
	    .executeScript("arguments[0].scrollIntoView({block: 'center'});", availabileFilter);
		waitForElementToBeClickable(availabileFilter);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", availabileFilter);
		if(isElementPresent(outOfStockLocator)) {
			waitForElementToBeClickableBy(outOfStockLocator);
			outOfStock.click();
		}
		else {
			System.out.print("clicking out of stock skipped");
		}
		waitForElementToBeClickable(sortLowtoHigh);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", sortLowtoHigh);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	}
	
	public List<Integer> getPrices()
	{
		int attempts = 0;

	    while (attempts < 3) {
	        try {
	            waitForElementsToStabilize(costListBy);

	            return driver.findElements(costListBy).stream()
	                .map(e -> e.getText().replaceAll("[^0-9]", ""))
	                .filter(s -> !s.isEmpty())
	                .map(Integer::parseInt)
	                .collect(Collectors.toList());

	        } catch (StaleElementReferenceException e) {
	            attempts++;
	        }
	    }

	    throw new RuntimeException("Failed to fetch prices due to stale elements");
		
	}
	
	public boolean isSorted() {
		List<Integer> priceList = getPrices();
		List<Integer> sortedList = priceList.stream().sorted().collect(Collectors.toList());
		return priceList.equals(sortedList);
	}
	
	public List<String> getProductList(){
		return products.stream().map(WebElement::getText).collect(Collectors.toList());
	}
	
	public String getProductName() {
		List<String> products = getProductList();
	    return products.isEmpty() ? null : products.get(0);
	    }
	public boolean isProductPresent (String productName) {
		return products.stream().anyMatch(p->p.getText().toLowerCase().contains(productName.toLowerCase()));
	}
	
	public ProductDetailsPage selectProductByName(String productName) {
		
		WaitForWebElementVisible(driver.findElements(productsBy).get(0));
		
		WebElement selectProduct = products.stream()
				.filter(p->p.getText().toLowerCase().contains(productName.toLowerCase())).findFirst()
				.orElseThrow(() -> new RuntimeException("Product not found: " + productName));
		
		selectProduct.click();
		
		return new ProductDetailsPage(driver);
		
	}
	

}
