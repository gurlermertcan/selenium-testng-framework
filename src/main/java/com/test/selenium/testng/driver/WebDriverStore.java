package com.test.selenium.testng.driver;

import org.openqa.selenium.WebDriver;

public final class WebDriverStore {

    private static final ThreadLocal<WebDriver> WEB_DRIVER = new ThreadLocal<>();

    private WebDriverStore() {
    }

    public static void putWebDriver(WebDriver driver) {
        WEB_DRIVER.set(driver);
    }

    public static WebDriver getWebDriver() {
        return WEB_DRIVER.get();
    }

    public static void removeWebDriver() {
        WEB_DRIVER.remove();
    }
}
