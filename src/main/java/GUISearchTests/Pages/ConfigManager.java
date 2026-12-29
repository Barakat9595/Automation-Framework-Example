package GUISearchTests.Pages;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigManager {
    Properties properties;
    FileInputStream file;

    public ConfigManager() throws IOException {
        try {
            properties = new Properties();
            file = new FileInputStream(System.getProperty("user.dir") + "//src//main//resources//config.properties");
            properties.load(file);
        } catch (Exception e) {
            throw e;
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
}
