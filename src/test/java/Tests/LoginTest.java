package Tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginTest extends BaseTest{

	@Test
	public void LoginUser() {
		
		LoginPage LPObject = new LoginPage(driver);
		LPObject.login(ConfigReader.get("username"), ConfigReader.get("password"));
	}
	
}
