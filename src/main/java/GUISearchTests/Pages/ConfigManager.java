package GUISearchTests.Pages;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigManager {
    Properties properties;
    Properties endpoints;

    public ConfigManager() throws IOException {
        properties = new Properties();
        try (FileInputStream configFile = new FileInputStream(
                System.getProperty("user.dir") + "//src//main//resources//config.properties")) {
            properties.load(configFile);
        }
        endpoints = new Properties();
        try (FileInputStream endpointsFile = new FileInputStream(
                System.getProperty("user.dir") + "//src//main//resources//endpoints.properties")) {
            endpoints.load(endpointsFile);
        }
    }


    public String getURL() {
        return properties.getProperty("URL");
    }

    public String getBrowser() {
        return properties.getProperty("browser");
    }

    public String getPageURL() {
        return properties.getProperty("pageURL");
    }

    public String getRegisterClientURL() {
        return endpoints.getProperty("registerClientURL");
    }

    public String getSubmitOrderURL() {
        return endpoints.getProperty("submitOrderURL");
    }

    public String getUpdateOrderURL() {
        return endpoints.getProperty("updateOrderURL");
    }

    public String getDeleteOrderURL() {
        return endpoints.getProperty("deleteOrderURL");
    }
}
