package com.test.selenium.testng.style;

import org.openqa.selenium.support.Color;

public enum ColorPalette {
    VALID_GREEN("rgb(40, 167, 69)", "#28A745", "Başarılı Yeşil"),
    ERROR_RED("rgb(255, 0, 0)", "#FF0000", "Hata Kırmızısı"),
    WARNING_YELLOW("rgb(255, 193, 7)", "#FFC107", "Uyarı Sarısı"),
    SUCCESS_GREEN("rgb(68, 198, 31)", "#44C61F", "Başarı Yeşili"),
    ORANGE_WARNING("rgb(253, 105, 5)", "#FD6905", "Uyarı/Hata Turuncusu"),
    LIGHT_ORANGE_FOCUS("rgb(249, 144, 72)", "#F99048", "Açık Turuncu Odaklanma Rengi"),
    INFO_BLUE("rgb(23, 162, 184)", "#17A2B8", "Bilgi Mavisi"),
    DEFAULT_BORDER("rgb(206, 212, 218)", "#CED4DA", "Varsayılan Kenarlık");

    private final String rgb;
    
    private final String hex;
    
    private final String description;

    ColorPalette(String rgb, String hex, String description) {
        this.rgb = rgb;
        this.hex = hex;
        this.description = description;
    }

    public String getRgb() {
        return rgb;
    }

    public String getHex() {
        return hex;
    }
    
	public String getDescription() {
		return description;
	}

    public boolean matches(String browserColor) {
        String normalizedBrowserColor = Color.fromString(browserColor).asRgb();
        String normalizedEnumColor = Color.fromString(this.rgb).asRgb();
        return normalizedBrowserColor.equals(normalizedEnumColor);
    }
}
