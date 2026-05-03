package com.test.selenium.testng.pages;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.test.selenium.testng.utils.ExecutionResult;
import com.test.selenium.testng.validation.Html5ValidationErrorType;
import com.test.selenium.testng.config.JavascriptConfig;
import com.test.selenium.testng.config.SeleniumConfig;

public class BasePage {

	private WebDriver webDriver;

	private WebDriverWait wait;

	private Actions actions;

	private JavascriptExecutor javascriptExecutor;

	public BasePage(WebDriver webDriver) {
		this.webDriver = webDriver;
		this.actions = new Actions(webDriver);
		this.wait = new WebDriverWait(webDriver, Duration.ofSeconds(SeleniumConfig.EXPLICIT_WAIT));
		this.javascriptExecutor = (JavascriptExecutor) webDriver;
	}

	public void setViewport(Dimension dimension) {
		webDriver.manage().window().setSize(dimension);
	}

	public void setDriverSwitch(String url) {
		int initialWindowCount = webDriver.getWindowHandles().size();
		wait.until(ExpectedConditions.numberOfWindowsToBe(initialWindowCount + 1));
		long endTime = System.currentTimeMillis() + Duration.ofSeconds(SeleniumConfig.EXPLICIT_WAIT).toMillis();
		boolean found = false;
		while (System.currentTimeMillis() < endTime) {
		    for (String window : webDriver.getWindowHandles()) {
		        webDriver.switchTo().window(window);
		        if (webDriver.getCurrentUrl().contains("/onboarding")) {
		            found = true;
		            break;
		        }
		    }
		    if (found) {
		        break;
		    }
		    try {
		        Thread.sleep(300);
		    } catch (InterruptedException e) {
		        Thread.currentThread().interrupt();
		        throw new RuntimeException(e);
		    }
		}
		if (!found) {
		    throw new RuntimeException(
		        "Onboarding URL'si hiçbir sekmede bulunamadı!"
		    );
		}
	}

	public void setMaximizeWindow() {
		webDriver.manage().window().maximize();
	}

	public void wait(By locator) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public void wait(WebElement webElement) {
		wait.until(ExpectedConditions.visibilityOf(webElement));
	}

	public void notWait(By locator) {
		wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
	}

	public void notWait(WebElement webElement) {
		wait.until(ExpectedConditions.invisibilityOf(webElement));
	}
	
	public void notWait(By locator, int customSeconds) {
	    WebDriverWait tempWait = new WebDriverWait(webDriver, Duration.ofSeconds(customSeconds));
	    tempWait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
	}

	public void notWait(WebElement webElement, int customSeconds) {
	    WebDriverWait tempWait = new WebDriverWait(webDriver, Duration.ofSeconds(customSeconds));
	    tempWait.until(ExpectedConditions.invisibilityOf(webElement));
	}
	
	public WebElement find(By locator) {
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}

	public List<WebElement> findAll(By locator) {
		return webDriver.findElements(locator);
	}

	public void click(By locator) {
		find(locator).click();
	}

	public void click(WebElement webElement) {
		webElement.click();
	}

	public void input(By locator, String sendKeys) {
		find(locator).sendKeys(sendKeys);
	}

	public void input(WebElement webElement, String sendKeys) {
		webElement.sendKeys(sendKeys);
	}
	
	public void sendKeys(By locator, Keys sendKeys) {
		find(locator).sendKeys(sendKeys);
	}

	public void sendKeys(WebElement webElement, Keys sendKeys) {
		webElement.sendKeys(sendKeys);
	}
	
	public void clear(By locator) {
		find(locator).clear();
	}

	public void clear(WebElement webElement) {
		webElement.clear();
	}

	public void moveToElement(By locator) {
		WebElement webElement = find(locator);
		actions.moveToElement(webElement).perform();
	}

	public void moveToElement(WebElement webElement) {
		actions.moveToElement(webElement).perform();
	}

	public String getAttribute(By locator, String attribute) {
		String value = find(locator).getAttribute(attribute);
		return value;
	}

	public String getAttribute(WebElement webElement, String attribute) {
		String value = webElement.getAttribute(attribute);
		return value;
	}

	public String getText(By locator) {
		String value = find(locator).getText();
		return value;
	}

	public String getText(WebElement webElement) {
		String value = webElement.getText();
		return value;
	}

	public void goToLocation(String URL) {
		webDriver.get(URL);
	}

	public void refleshLocation() {
		webDriver.navigate().refresh();
	}

	public String getUrl() {
		return webDriver.getCurrentUrl();
	}

	public int getLocationX(By locator) {
		return find(locator).getLocation().getX();
	}

	public int getLocationX(WebElement webElement) {
		return webElement.getLocation().getX();
	}

	public int getLocationY(By locator) {
		return find(locator).getLocation().getY();
	}

	public int getLocationY(WebElement webElement) {
		return webElement.getLocation().getY();
	}

	public Object javascriptExecuteScript(String script, Object... args) {
		return javascriptExecutor.executeScript(script, args);
	}

	public boolean executeAndReturnStatus(Runnable action) {
		try {
			action.run();
			return true;
		} catch (Exception e) {
			return false;
		}
	}
	
	public ExecutionResult<Boolean> executeSafely(Runnable action) {
		try {
			action.run();
			return ExecutionResult.success(true);
		} catch (Exception e) {
			return ExecutionResult.failure(e);
		}
	}
	
	public String undefinedExpressionChange(String text, String... values) {
		for (String value : values) {
			text = text.replaceFirst("\\?", value);
		}
		return text;
	}
	
	public void scrollToPage(By locator) {
		WebElement webElement = find(locator);
		javascriptExecuteScript(JavascriptConfig.SCROLL_TO_PAGE_JAVASCRIPTS, webElement);
	}

	public void scrollToPage(WebElement webElement) {
		javascriptExecuteScript(JavascriptConfig.SCROLL_TO_PAGE_JAVASCRIPTS, webElement);
	}
	
	public void waitForBrowserToPause(int seconds) {
		javascriptExecutor.executeAsyncScript(JavascriptConfig.WAIT_FOR_BROWSER_TO_PAUSE_JAVASCRIPTS, seconds);
	}

	public boolean checkHtml5Error(By locator, Html5ValidationErrorType errorType) {
	    return (boolean) javascriptExecuteScript(JavascriptConfig.MESSAGE_TYPE, find(locator), errorType.getProperty());
	}
	
	public boolean checkHtml5Error(WebElement webElement, Html5ValidationErrorType errorType) {
	    return (boolean) javascriptExecuteScript(JavascriptConfig.MESSAGE_TYPE, webElement, errorType.getProperty());
	}

	public String getHtml5Message(By locator) {
	    return (String) javascriptExecuteScript(JavascriptConfig.MESSAGE_MESSAGE, find(locator));
	}
	
	public String getHtml5Message(WebElement webElement) {
	    return (String) javascriptExecuteScript(JavascriptConfig.MESSAGE_MESSAGE, webElement);
	}
	
	public boolean checkBorderColor(By locator, String expectedColor) {
		try {
	        return wait.until(d -> {
	            String currentColor = (String) javascriptExecuteScript(JavascriptConfig.BORDER_COLOR, find(locator));
	            return expectedColor.matches(currentColor);
	            });
	    } catch (TimeoutException e) {
	        return false;
	    }
	}
	
	public boolean checkBorderColor(WebElement webElement, String expectedColor) {
		try {
	        return wait.until(d -> {
	            String currentColor = (String) javascriptExecuteScript(JavascriptConfig.BORDER_COLOR, webElement);
	            return Color.fromString(currentColor).equals(Color.fromString(expectedColor));
	            });
	    } catch (TimeoutException e) {
	        return false;
	    }
	}
	
	public void inputEnter(By locator, String sendKeys) {
		find(locator).sendKeys(sendKeys, Keys.ENTER);
	}

	public void inputEnter(WebElement webElement, String sendKeys) {
		webElement.sendKeys(sendKeys, Keys.ENTER);
	}

	public void waitScrollToPage(By locator) {
		Boolean isTrue = executeAndReturnStatus(() -> wait(locator));
		if (isTrue == false) {
			scrollToPage(locator);
			wait(locator);
		}
	}

	public void waitScrollToPage(WebElement webElement) {
		Boolean isTrue = executeAndReturnStatus(() -> wait(webElement));
		if (isTrue == false) {
			scrollToPage(webElement);
			wait(webElement);
		}
	}
	
	public void waitMoveToElement(By locator) {
		waitScrollToPage(locator);
		moveToElement(locator);
	}

	public void waitMoveToElement(WebElement webElement) {
		waitScrollToPage(webElement);
		moveToElement(webElement);
	}

	public void waitClick(By locator) {
		waitScrollToPage(locator);
		click(locator);
	}

	public void waitClick(WebElement webElement) {
		waitScrollToPage(webElement);
		click(webElement);
	}

	public void waitInput(By locator, String value) {
		waitScrollToPage(locator);
		inputEnter(locator, value);
	}

	public void waitInput(WebElement webElement, String value) {
		waitScrollToPage(webElement);
		inputEnter(webElement, value);
	}

	public String waitGetText(By locator) {
		waitScrollToPage(locator);
		return getText(locator);
	}

	public String waitGetText(WebElement webElement) {
		waitScrollToPage(webElement);
		return getText(webElement);
	}

	public String waitGetAttribute(By locator, String value) {
		waitScrollToPage(locator);
		return getAttribute(locator, value);
	}

	public String waitGetAttribute(WebElement webElement, String value) {
		waitScrollToPage(webElement);
		return getAttribute(webElement, value);
	}

	public boolean waitCheckHtml5Error(By locator, Html5ValidationErrorType errorType) {
		waitScrollToPage(locator);
	    return checkHtml5Error(locator, errorType);
	}
	
	public boolean waitCheckHtml5Error(WebElement webElement, Html5ValidationErrorType errorType) {
		waitScrollToPage(webElement);
		return checkHtml5Error(webElement, errorType);
	}

	public String waitGetHtml5Message(By locator) {
		waitScrollToPage(locator);
	    return getHtml5Message(locator);
	}
	
	public String waitGetHtml5Message(WebElement webElement) {
		waitScrollToPage(webElement);
	    return getHtml5Message(webElement);
	}

	public By locatorBuilder(By locator, String... values) {
		String raw = locator.toString();
		String[] parts = raw.split(": ", 2);
		String type = parts[0].replace("By.", "");
		String selector = parts[1];
		selector = undefinedExpressionChange(selector, values);
		switch (type) {
		case "cssSelector":
			return By.cssSelector(selector);
		case "xpath":
			return By.xpath(selector);
		case "id":
			return By.id(selector);
		case "className":
			return By.className(selector);
		default:
			throw new IllegalArgumentException("Desteklenmeyen locator tipi: %s" + type);
		}
	}

	public Map<String, Double> getWindowAndElementMetrics(WebElement webElement) {
		Map<String, Double> map = new HashMap<>();
		map.put("windowWidth", ((Number) javascriptExecuteScript(JavascriptConfig.WINDOW_WIDTH)).doubleValue());
		map.put("windowHeight", ((Number) javascriptExecuteScript(JavascriptConfig.WINDOW_HEIGHT)).doubleValue());
		map.put("elementWidth", (double) webElement.getSize().getWidth());
		map.put("elementHeight", (double) webElement.getSize().getHeight());
		map.put("elementLeft",
				((Number) javascriptExecuteScript(JavascriptConfig.ELEMENT_LEFT, webElement)).doubleValue());
		map.put("elementTop",
				((Number) javascriptExecuteScript(JavascriptConfig.ELEMENT_TOP, webElement)).doubleValue());
		return map;
	}

	public boolean isElementCentered(WebElement webElement) {
		int tolerance = 25;
		Map<String, Double> map = getWindowAndElementMetrics(webElement);
		double windowWidth = map.get("windowWidth");
		double windowHeight = map.get("windowHeight");
		double elementWidth = map.get("elementWidth");
		double elementHeight = map.get("elementHeight");
		double elementLeft = map.get("elementLeft");
		double elementTop = map.get("elementTop");
		double idealX = (windowWidth - elementWidth) / 2.0;
		double idealY = (windowHeight - elementHeight) / 2.0;
		return Math.abs(elementLeft - idealX) <= tolerance && Math.abs(elementTop - idealY) <= tolerance;
	}

	public boolean isElementResponsive(WebElement webElement) {
		if (!isElementCentered(webElement)) {
			return false;
		}
		int tolerance = 25;
		Map<String, Double> map = getWindowAndElementMetrics(webElement);
		double windowWidth = map.get("windowWidth");
		double windowHeight = map.get("windowHeight");
		double elementWidth = map.get("elementWidth");
		double elementHeight = map.get("elementHeight");
		double elementLeft = map.get("elementLeft");
		double elementTop = map.get("elementTop");
		double elementRight = windowWidth - (elementLeft + elementWidth);
		double elementBottom = windowHeight - (elementTop + elementHeight);
		boolean tooWide = elementWidth > (windowWidth * 0.90) + tolerance;
		boolean tooTall = elementHeight > (windowHeight * 0.90) + tolerance;
		boolean overflowLeft = elementLeft < -tolerance;
		boolean overflowTop = elementTop < -tolerance;
		boolean overflowRight = elementRight < -tolerance;
		boolean overflowBottom = elementBottom < -tolerance;
		return !(tooWide || tooTall || overflowLeft || overflowTop || overflowRight || overflowBottom);
	}

}
