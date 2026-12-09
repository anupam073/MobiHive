package com.Mobile.Utilities;


import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private Properties properties;

    public ConfigReader() {

        properties = new Properties();

        try {
            FileInputStream fis = new FileInputStream(
                    "C:\\Users\\NEW TECH\\eclipse-workspace\\mobileFramework\\config.properties");

            properties.load(fis);
            fis.close();

        } catch (IOException e) {
            throw new RuntimeException(
                    "Unable to load config.properties", e);
        }
    }

    public String getProperty(String key) {

        String value = properties.getProperty(key);

        if (value == null || value.trim().isEmpty()) {
            throw new RuntimeException(
                    "Property not found: " + key);
        }

        return value.trim();
    }
}
