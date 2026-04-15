package testComponents;

import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;
import java.io.IOException;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	public static Properties prop;
	
	public WebDriver getDriver() {
		return driver.get();}
	
	public void LaunchApplication() throws IOException{
		
		prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"/src/main/java/flipkart/Properties/config.properties");
		prop.load(fis);
		
		try {
			if(prop.getProperty("browser").equalsIgnoreCase("chrome")) {
				WebDriverManager.chromedriver().setup();
				WebDriver localdriver = new ChromeDriver();
				driver.set(localdriver);
			}
			else if(prop.getProperty("browser").equalsIgnoreCase("firefox")) {
				WebDriverManager.firefoxdriver().setup();
				WebDriver localdriver = new FirefoxDriver();
				driver.set(localdriver);
			}
			
			getDriver().manage().window().maximize();
			getDriver().get(prop.getProperty("url"));
			}
		
		catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public String getScreenshot(String testCaseName) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) getDriver();
		File source = ts.getScreenshotAs(OutputType.FILE);
		String filePath = System.getProperty("user.dir")+"//reports//" +testCaseName+ ".png";
		FileUtils.copyFile(source,new File(filePath));
		return filePath;
	}
	
	public void teardown() {
		getDriver().quit();
		driver.remove();
	}
	
	
}
