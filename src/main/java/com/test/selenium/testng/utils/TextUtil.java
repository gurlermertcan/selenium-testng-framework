package com.test.selenium.testng.utils;

public class TextUtil {

    public static int extractNumber(String text) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Text null veya boş olamaz");
        }
        return Integer.parseInt(text.replaceAll("\\D", ""));
    }
}
