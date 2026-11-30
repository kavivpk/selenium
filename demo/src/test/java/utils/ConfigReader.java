package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties prop = new Properties();

    static {
        String[] paths = {
            "src/test/resources/config.properties",
            "src/main/resources/config.properties",
            "config.properties"
        };
        boolean loaded = false;
        for (String path : paths) {
            File file = new File(path);
            if (file.exists()) {
                try (FileInputStream fis = new FileInputStream(file)) {
                    prop.load(fis);
                    loaded = true;
                    break;
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        if (!loaded) {
            System.err.println("ERROR: config.properties file not found in src/test/resources/");
        }
    }

    public static String getProperty(String key) {
        return prop.getProperty(key);
    }
}