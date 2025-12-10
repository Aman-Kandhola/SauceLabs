package utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {

	private WebDriver driver;
	private WebDriverWait wait;
	
	int timeoutPeriod;
	
	public WaitUtils(WebDriver driver) {

		this.driver = driver;
		int timeoutPeriod = Integer.parseInt(ConfigReader.get("ImplicitWaitPeriod"));
		wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutPeriod));
	
	}
	
	public void waitforvisibility(WebElement e) {
		
		wait.until(ExpectedConditions.visibilityOf(e));
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeoutPeriod));
	}
	
	public void waitforclickability(WebElement e) {
		wait.until(ExpectedConditions.elementToBeSelected(e));
	}
	
}
