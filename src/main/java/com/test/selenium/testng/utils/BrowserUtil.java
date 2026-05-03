package com.test.selenium.testng.utils;

import org.openqa.selenium.WebDriver;

public class BrowserUtil {
	
	public static void closeAllTabsExceptMain(WebDriver webDriver) {
	    String mainWindow = webDriver.getWindowHandle();
	    for (String handle : webDriver.getWindowHandles()) {
	        if (!handle.equals(mainWindow)) {
	        	webDriver.switchTo().window(handle);
	        	webDriver.close();
	        }
	    }
	    webDriver.switchTo().window(mainWindow);
	}
}
