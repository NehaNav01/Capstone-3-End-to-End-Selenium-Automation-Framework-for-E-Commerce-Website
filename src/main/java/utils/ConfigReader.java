package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop;

    // Load properties from config file
    public static Properties initProp() {
        if (prop == null) {
            prop = new Properties();
            try {
                // Path to your config.properties file
                FileInputStream fis = new FileInputStream("config.properties");
                prop.load(fis);
            } catch (IOException e) {
                e.printStackTrace();
                System.out.println("Failed to load config.properties file!");
            }
        }
        return prop;
    }

    // Get a specific property by key
    public static String get(String key) {
        if (prop == null) {
            initProp();
        }
        return prop.getProperty(key);
    }
}
