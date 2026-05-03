package com.test.selenium.testng.data;

import org.openqa.selenium.Dimension;
import org.testng.annotations.DataProvider;

public final class Viewports {

    public static final Dimension MOBILE = new Dimension(390, 844);
    public static final Dimension TABLET = new Dimension(768, 1024);
    public static final Dimension LAPTOP = new Dimension(1366, 768);
    public static final Dimension DESKTOP = new Dimension(1920, 1080);

    @DataProvider(name = "viewports")
    public static Object[][] viewports() {
        return new Object[][] {
            {MOBILE},
            {TABLET},
            {LAPTOP},
            {DESKTOP}
        };
    }

    private Viewports() {
    }
}
