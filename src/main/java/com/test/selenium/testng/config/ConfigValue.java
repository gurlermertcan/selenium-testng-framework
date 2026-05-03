package com.test.selenium.testng.config;

import java.util.function.Function;
import java.util.function.Supplier;
import com.test.selenium.testng.utils.Log;

public class ConfigValue<T> {

	public enum SourceType { 
		GENERAL, 
		UI, 
		API 
	}
	
    private final String configKey;
    
    private final SourceType sourceType; //Hangi dosyaya ait olduğunu tutar.
    
    private final Supplier<T> supplier;
    
    private volatile T cachedValue;
    
    private volatile long lastReadTime;
    
    private final long cacheDurationMs;
    
    private static final long DEFAULT_CACHE_MS = 300_000;

    private ConfigValue(String configKey, SourceType sourceType, Supplier<T> supplier, long cacheDurationMs) {
        if (configKey == null || configKey.trim().isEmpty()) {
            throw new IllegalArgumentException("configKey boş olamaz!");
        }
        this.configKey = configKey;
        this.sourceType = sourceType;
        this.supplier = supplier;
        this.cacheDurationMs = cacheDurationMs;
    }
    
    public static <T> ConfigValue<T> generalConvert(String key, Function<String, T> converter) {
        return new ConfigValue<>(key, SourceType.GENERAL, () -> converter.apply(ConfigReader.getProperty(key).trim()), DEFAULT_CACHE_MS);
    }

    public static <T> ConfigValue<T> generalConvert(String key, T defaultValue, Function<String, T> converter) {
        return new ConfigValue<>(key, SourceType.GENERAL, () -> {
            String value = ConfigReader.getProperty(key);
            if (value == null || value.trim().isEmpty()) return defaultValue;
            try { return converter.apply(value.trim()); } 
            catch (Exception e) { return defaultValue; }
        }, DEFAULT_CACHE_MS);
    }
    
    public static ConfigValue<String> generalString(String key) {
    	return generalConvert(key, s -> s); 
    }
    public static ConfigValue<Integer> generalInt(String key) {
    	return generalConvert(key, Integer::parseInt); 
    }
    public static ConfigValue<Boolean> generalBoolean(String key) {
    	return generalConvert(key, Boolean::parseBoolean); 
    }

    public void update(Object newValue) {
        synchronized (this) {
            String val = String.valueOf(newValue);
            switch (this.sourceType) {
                case GENERAL:
                    ConfigReader.setProperty(this.configKey, val);
                    break;
                default:
                	new RuntimeException(newValue+" yanlış.");
            }
            refresh();
        }
    }

    public T get() {
        if (cachedValue == null || (System.currentTimeMillis() - lastReadTime) >= cacheDurationMs) {
            synchronized (this) {
                if (cachedValue == null || (System.currentTimeMillis() - lastReadTime) >= cacheDurationMs) {
                    return refresh();
                }
            }
        }
        return cachedValue;
    }

    public T refresh() {
        try {
            this.cachedValue = supplier.get();
            this.lastReadTime = System.currentTimeMillis();
            return this.cachedValue;
        } catch (Exception e) {
            Log.error("Refresh hatası [" + configKey + "]: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public String toString() {
        return String.valueOf(get());
    }
}