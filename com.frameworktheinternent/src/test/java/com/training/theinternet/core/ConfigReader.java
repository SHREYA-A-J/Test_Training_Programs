package com.training.theinternet.core;

import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {
    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream inputStream =
                     ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (inputStream == null) {
                throw new RuntimeException("config.properties file is missing inside src/test/resources");
            }
            PROPERTIES.load(inputStream);
        } catch (Exception e) {
            throw new RuntimeException("Unable to load config.properties", e);
        }
    }

    private ConfigReader() { }

    public static String getProperty(String key) {
        String value = PROPERTIES.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            throw new RuntimeException("Missing key in config.properties: " + key);
        }
        return value.trim();
    }

    public static long getLongProperty(String key) {
        try {
            return Long.parseLong(getProperty(key));
        } catch (NumberFormatException exception) {
            throw new RuntimeException("Invalid numeric value in config.properties for key: " + key, exception);
        }
    }
}