package com.parabank.WebElementUtility;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;

public class WebElementUtilityParaBank {
	//Method to click the web element 
		public void clickWebElement(WebElement webelement) {
			webelement.click();
		}
		//Method to sendkeys
		public void sendKeysToWebElement(WebElement webelement,String text) {
			webelement.sendKeys(text);
		}
		//method to clear the text
		public void clear(WebElement webelement) {
			webelement.clear();
		}
		//validation methods
		public boolean isElementDisplayed(WebElement element) {
		    return element.isDisplayed();
		}
		public boolean isElementEnabled(WebElement element) {
		    return element.isEnabled();
		}
		public boolean isElementSelected(WebElement element) {
		    return element.isSelected();
		}
		public Point getElementLocation(WebElement element) {
		    return  element.getLocation();
		}
		public Dimension getElementSize(WebElement element) {
		    return element.getSize();
		}
		
}
