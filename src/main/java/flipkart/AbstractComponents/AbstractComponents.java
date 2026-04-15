package flipkart.AbstractComponents;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbstractComponents {
	
	protected WebDriver driver;
	
	public AbstractComponents(WebDriver driver) {
		this.driver = driver;
	}
	
	public void WaitForElementVisible(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	
	public void WaitForWebElementVisible(WebElement findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(findBy));
	}
	
	public void WaitForInvisibilityofElement(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(findBy));
	}
	
	
	public void visibilityOfAllElementsLocatedBy(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(findBy));
	}
	public void waitForElementToBeClickable(WebElement element) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	public void waitForElementToBeClickableBy(By element) {
		
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    wait.until(ExpectedConditions.presenceOfElementLocated(element));
	    wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	
	public boolean isElementPresent(By Locator) {
		
		try {
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	        return !driver.findElements(Locator).isEmpty();
	    } catch (Exception e) {
	        return false;
	    } finally {
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); // restore default
	    }
	}
	
	public void waitForElementsToStabilize(By locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(driver->{
			List<WebElement> first = driver.findElements(locator);
			
			try{Thread.sleep(500);}
			catch(Exception e) {}
			
			List<WebElement> second = driver.findElements(locator);
			
			return first.size()==second.size() && first.size()>0;
		});
	}
	
	public WebElement findElementWithRetry(By locator, int maxAttempts) {

	    int attempts = 0;

	    while (attempts < maxAttempts) {
	        try {
	            List<WebElement> elements = driver.findElements(locator);

	            if (!elements.isEmpty()) {
	                return elements.get(0); // ✅ found
	            }

	            Thread.sleep(500); // small wait

	        } catch (Exception e) {
	            // ignore and retry
	        }

	        attempts++;
	    }

	    return null; // not found
	}
}
	
