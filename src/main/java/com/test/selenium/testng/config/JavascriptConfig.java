package com.test.selenium.testng.config;

public class JavascriptConfig {
	
	public static final String WAIT_FOR_BROWSER_TO_PAUSE_JAVASCRIPTS = "var callback = arguments[arguments.length - 1];"
			+ "var delay = arguments[0];" + "setTimeout(callback, delay * 1000);";

	public static final String SCROLL_TO_PAGE_JAVASCRIPTS = "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center', inline: 'center'})";

	public static final String LOCAL_STORAGE_JAVASCRIPTS = "window.localStorage.clear();";

	public static final String SESSION_STORAGE_JAVASCRIPTS = "window.sessionStorage.clear();";

	public static final String CLICK_JAVASCRIPTS = "arguments[0].click();";

	public static final String STYLE_ZOOM_JAVASCRIPTS = "document.body.style.zoom = arguments[0];";

	public static final String WINDOW_WIDTH = "return window.innerWidth;";

	public static final String WINDOW_HEIGHT = "return window.innerHeight;";

	public static final String ELEMENT_LEFT = "return arguments[0].getBoundingClientRect().left;";

	public static final String ELEMENT_TOP = "return arguments[0].getBoundingClientRect().top;";
	
	public static final String MESSAGE_TYPE = "return arguments[0].validity[arguments[1]];";
	
	public static final String MESSAGE_MESSAGE = "return arguments[0].validationMessage;";
	
	public static final String BORDER_COLOR = "return window.getComputedStyle(arguments[0]).getPropertyValue('border-color');";
}
