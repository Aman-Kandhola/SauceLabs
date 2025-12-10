package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.CommonFunctions;

public class AddItems extends CommonFunctions{
    private WebDriver driver;
   
	
	public AddItems(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(className = "inventory_item_name")
	private List<WebElement> Additems;
	
	
	
	public void AddItemFromList(String item) {
		GetTheElementFromList(Additems,item);
	}
	
}
