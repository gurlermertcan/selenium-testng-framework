package com.test.selenium.testng.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

import com.test.selenium.testng.config.SeleniumConfig;
import com.test.selenium.testng.driver.WebDriverFactory;
import com.test.selenium.testng.driver.WebDriverStore;
import com.test.selenium.testng.listener.TestAfterListener;
import com.test.selenium.testng.listener.TestExceptionListener;
import com.test.selenium.testng.listener.TestListener;
import com.test.selenium.testng.listener.TestPlanListener;
import com.test.selenium.testng.listener.TestSuiteListener;
import com.test.selenium.testng.utils.BrowserUtil;
import com.test.selenium.testng.utils.Log;

@Listeners({
    TestPlanListener.class,
    TestSuiteListener.class,
    TestListener.class,
    TestExceptionListener.class,
    TestAfterListener.class
})
public class BaseTest {

    private WebDriver webDriver;

    @BeforeClass(alwaysRun = true)
    public void setUpAll() {
        WebDriverFactory factory = new WebDriverFactory();
        webDriver = factory.createDriver(null);
        if (SeleniumConfig.isHeadless()) {
            webDriver.manage().window().setSize(
                new org.openqa.selenium.Dimension(
                    SeleniumConfig.HEADLESS_WIDTH,
                    SeleniumConfig.HEADLESS_HEIGHT
                )
            );
        } else {
            webDriver.manage().window().maximize();
        }
        webDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        webDriver.manage().timeouts().scriptTimeout(Duration.ofSeconds(SeleniumConfig.SCRIPT_WAIT));
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeEachTest() {
        WebDriverStore.putWebDriver(webDriver);
        Log.info("TEST STARTED..");
        webDriver.get(SeleniumConfig.BASE_URL);
    }

    @AfterMethod(alwaysRun = true)
    public void afterEachTest() {
        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(1));
        wait.until(d -> true);
        Log.info("TEST FINISH...");
        BrowserUtil.closeAllTabsExceptMain(webDriver);
        WebDriverStore.removeWebDriver();
    }

    @AfterClass(alwaysRun = true)
    public void tearDownAll() {
        if (webDriver != null) {
            webDriver.quit();
            webDriver = null;
        }
        WebDriverStore.removeWebDriver();
    }

    public WebDriver getWebDriver() {
        return webDriver;
    }
}
