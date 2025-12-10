package utils;

import java.util.List;

import org.openqa.selenium.WebElement;

public class CommonFunctions {
	List<WebElement> fetchELements;
	
	
	
	public void GetTheElementFromList(List<WebElement> list , String selection)  {
		fetchELements = list;
		
	    for(WebElement el: fetchELements ) {
	    	if(el.getText().equalsIgnoreCase(selection)) {
	    		el.click();
	    	}
		}
	}
	
}
