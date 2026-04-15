package flipkart.tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import flipkart.PageObjects.CartPage;
import flipkart.PageObjects.HomePage;
import flipkart.PageObjects.ProductDetailsPage;
import flipkart.PageObjects.ProductListingPage;
import testComponents.BaseTest;
import testData.DataReader;
import testData.Retry;

@Listeners(testComponents.TestListener.class)
public class EndToEndTest extends BaseTest {
	HomePage homePage;
	ProductListingPage listing;
	ProductDetailsPage productDetailsPage;
	CartPage cartPage;
	
	@BeforeMethod
	public void setUp() throws IOException {
		LaunchApplication();
		homePage = new HomePage(getDriver());
	}
	
	@DataProvider(parallel=true)
	public Object[][] getData() throws IOException{
		List<HashMap<String,String>> data = DataReader.getJsonDatatoMap(System.getProperty("user.dir")+"/src/test/java/testData/Products.json");
		
		Object[][] result = new Object[data.size()][1];
		
		for(int i=0; i<data.size(); i++)
		{
			result[i][0]=data.get(i);
		}
		
		return result;
	}
	

	@Test(dataProvider = "getData", retryAnalyzer=Retry.class)
	public void endToEndFlow(HashMap<String, String> input) throws InterruptedException {
		String product= input.get("product");
		listing = homePage.searchItems(product);
		listing.applyFilters();
		
		Assert.assertTrue(listing.isSorted(),"Sorting Failed!");
		
		String productName = listing.getProductName();
		
		Assert.assertTrue(listing.isProductPresent(productName),"Product Not Found");
		
		productDetailsPage = listing.selectProductByName(productName);
		productDetailsPage.switchToNewTab();
		System.out.println(getDriver().getTitle());
		productDetailsPage.clickAddtoCart();
		cartPage = productDetailsPage.goToCart();
		Assert.assertTrue(cartPage.validateProducts(productName),"Product is not present in cart");
		
	}
}
