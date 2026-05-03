package com.test.selenium.testng.tests;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.test.selenium.testng.base.BaseTest;
import com.test.selenium.testng.data.LoginDataProvider;
import com.test.selenium.testng.pages.HomepagePage;
import com.test.selenium.testng.utils.Log;

public class HomepageTest extends BaseTest {

    @BeforeClass
    public void beforeClass() {
        Log.info("Homepage test started.");
    }

    @Test(priority = 1, groups = {"slow"})
    public void testOne() {
        HomepagePage homepagePage = new HomepagePage(getWebDriver());
        String currentUrl = homepagePage.getUrl();
        Assert.assertTrue(currentUrl != null && currentUrl.startsWith("http"),
                "Current URL is invalid: " + currentUrl);
    }

    @Test(priority = 2, groups = {"slow"}, enabled = false)
    public void testTwo() {
        HomepagePage homepagePage = new HomepagePage(getWebDriver());
        String currentUrl = homepagePage.getUrl();
        Assert.assertTrue(currentUrl != null && currentUrl.startsWith("http"),
                "Current URL is invalid: " + currentUrl);
    }

    @Test(priority = 3, groups = {"slow"}, dataProvider = "loginData", dataProviderClass = LoginDataProvider.class)
    public void testThree(Boolean username, Boolean password) {
        Assert.assertNotNull(username, "Username degeri null olmamali.");
        Assert.assertNotNull(password, "Password degeri null olmamali.");
    }

    @AfterClass
    public void afterClass() {
        Log.info("Homepage test finished.");
    }
}
