package ua.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SettingsLoader {

    private static final Logger logger = Logger.getLogger(SettingsLoader.class.getName());

    private final Properties properties = new Properties();

    public SettingsLoader(String path) {
        try (FileInputStream in = new FileInputStream(path)) {
            properties.load(in);
            logger.info("Loaded config from " + path);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error loading config.properties", e);
            throw new RuntimeException("Cannot load config.properties", e);
        }
    }

    public String getString(String key) {
        return properties.getProperty(key);
    }

    public int getInt(String key, int defaultValue) {
        String value = properties.getProperty(key);
        if (value == null) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}
