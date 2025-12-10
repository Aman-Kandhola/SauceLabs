package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ConfigReader;

public class BaseTest {

	protected WebDriver driver;
	
	@BeforeMethod
	public void setUp(){
		
		
		ConfigReader.loadConfig();
		
		String Browser = ConfigReader.get("browser");
		
		if(Browser.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		}
		else if(Browser.equalsIgnoreCase("safari")) {
			WebDriverManager.safaridriver().setup();
			driver = new SafariDriver();
		}
		else{
			System.out.println("invalid browser name");
			throw new RuntimeException("Invalid Browser Name");
		}
		
	     int timeoutPeriod = Integer.parseInt(ConfigReader.get("ImplicitWaitPeriod"));
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeoutPeriod));
			driver.manage().window().maximize();
			driver.get(ConfigReader.get("baseURL"));
	}
	
	@Test
	public void BaseTest() {
		System.out.println("This is the base test");
	}
	
	
	@AfterMethod
	public void closeTests() {
	//	if(driver!=null)
	//	driver.quit();
	}
}
