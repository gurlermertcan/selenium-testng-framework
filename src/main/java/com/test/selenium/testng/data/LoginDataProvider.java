package com.test.selenium.testng.data;

import org.testng.annotations.DataProvider;

public class LoginDataProvider {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
            {true, true},
            {true, false},
            {false, true},
            {false, false}
        };
    }
}
