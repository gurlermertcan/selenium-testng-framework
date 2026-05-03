package com.test.selenium.testng.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;

import com.test.selenium.testng.config.Config;
import com.test.selenium.testng.driver.WebDriverStore;

public class Screenshots {

    public static void capture(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        Throwable throwable = result.getThrowable();
        String errorMessage = throwable != null ? throwable.getMessage() : "Unknown error";

        Log.error("HATA: " + testName);
        Log.error("Mesaj: " + errorMessage);

        if (!Config.IS_UI) {
            return;
        }

        try {
            WebDriver driver = WebDriverStore.getWebDriver();
            if (driver != null) {
                String safeName = testName.replaceAll("\\W+", "_");
                takeScreenshot(driver, "Error_" + safeName);
                Log.info("Hata ani ekran goruntusu kaydedildi: " + safeName);
            } else {
                Log.error("WebDriver bulunamadi. Screenshot alinamadi.");
            }
        } catch (Exception e) {
            Log.error("Screenshot alinirken teknik bir hata olustu: " + e.getMessage());
        }
    }

    private static void takeScreenshot(WebDriver webDriver, String baseFileName) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String fileName = String.format("%s_%s.png", baseFileName, timestamp);
        File srcFile = ((TakesScreenshot) webDriver).getScreenshotAs(OutputType.FILE);
        try {
            File destFile = new File("screenshots/" + fileName);
            destFile.getParentFile().mkdirs();
            Files.copy(srcFile.toPath(), destFile.toPath());
            Log.info("Ekran goruntusu kaydedildi: " + destFile.getAbsolutePath());
        } catch (IOException e) {
            Log.error("Screenshot dosyasi yazilamadi: " + e.getMessage());
        }
    }
}
