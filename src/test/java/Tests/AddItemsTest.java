package Tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.AddItems;
import pages.LoginPage;
import utils.ConfigReader;

public class AddItemsTest extends BaseTest{

	@Test
	public void AddItem() {
		
		LoginPage LPObject = new LoginPage(driver);
		LPObject.login(ConfigReader.get("username"), ConfigReader.get("password"));
		
		AddItems AddItemObject = new AddItems(driver);
		AddItemObject.AddItemFromList(ConfigReader.get("itemName"));
	}
	
}
