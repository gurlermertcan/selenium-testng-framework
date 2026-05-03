package com.test.selenium.testng.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.test.selenium.testng.config.SeleniumConfig;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebDriverFactory {

	public WebDriver createDriver(String browserName) {

		if (browserName == null) {
			browserName = "chrome";
		}

		switch (browserName.toLowerCase()) {

		case "chrome":
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--remote-allow-origins=*");
			options.addArguments("--incognito");
			options.addArguments("--disable-dev-shm-usage");
			options.addArguments("--no-sandbox");
		    if (SeleniumConfig.isHeadless()) {
		        options.addArguments("--headless=new");
		        options.addArguments("--window-size=" + SeleniumConfig.HEADLESS_WIDTH + "," + SeleniumConfig.HEADLESS_HEIGHT);
		        options.addArguments("--disable-gpu");
		        options.addArguments("--disable-software-rasterizer");
		        options.addArguments("--disable-extensions");
		        options.addArguments("--disable-blink-features=AutomationControlled");
		        options.addArguments("--user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/144.0.0.0 Safari/537.36");
		        System.out.println("🚀 Browser running in HEADLESS mode");
		    } else {
		        System.out.println("🌐 Browser running in NORMAL mode");
		    }
			options.setAcceptInsecureCerts(true);
			options.setCapability("webSocketUrl", false);
			System.setProperty("webdriver.chrome.silentOutput", "true");
			WebDriverManager.chromedriver().setup();
			return new ChromeDriver(options);

		case "firefox":
			WebDriverManager.firefoxdriver().setup();
			return new FirefoxDriver();

		case "edge":
			WebDriverManager.edgedriver().setup();
			return new EdgeDriver();

		default:
			throw new IllegalArgumentException("Desteklenmeyen browser: " + browserName);
		}
	}
}