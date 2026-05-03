package com.test.selenium.testng.config;

public class Config {

	public static final Boolean IS_UI = Boolean.parseBoolean(ConfigReader.getProperty("is.ui"));

	public static final Boolean IS_RPR = Boolean.parseBoolean(ConfigReader.getProperty("is.rpr"));

	public static final String CONFIG_URL = "config/config.properties";
}
