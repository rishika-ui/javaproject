package com.unimanager.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.logging.Logger;

public class DatabaseConfig {
    private static final Logger logger = Logger.getLogger(DatabaseConfig.class.getName());
    private static final Properties properties = new Properties();

    static {
        loadConfiguration();
    }

    private static void loadConfiguration() {
        try (InputStream input = DatabaseConfig.class.getClassLoader()
                .getResourceAsStream("config/application.properties")) {
            
            if (input != null) {
                properties.load(input);
                logger.info("✅ Application configuration loaded successfully");
                logConfiguration();
            } else {
                logger.warning("⚠️ Configuration file not found, using default values");
                setDefaultProperties();
            }
        } catch (IOException e) {
            logger.severe("❌ Failed to load configuration: " + e.getMessage());
            setDefaultProperties();
        }
    }

    private static void setDefaultProperties() {
        properties.setProperty("database.url", "jdbc:h2:mem:university");
        properties.setProperty("database.username", "admin");
        properties.setProperty("database.password", "password");
        properties.setProperty("thread.pool.size", "10");
        properties.setProperty("max.course.capacity", "30");
        properties.setProperty("log.level", "INFO");
        properties.setProperty("university.name", "UniManager Pro University");
        properties.setProperty("academic.year", "2024");
        properties.setProperty("default.grading.strategy", "STANDARD");
    }

    private static void logConfiguration() {
        logger.info("=== Loaded Configuration ===");
        properties.forEach((key, value) -> 
            logger.info("  " + key + ": " + value)
        );
        logger.info("============================");
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    public static int getIntProperty(String key) {
        try {
            return Integer.parseInt(properties.getProperty(key));
        } catch (NumberFormatException e) {
            logger.warning("Invalid integer value for property: " + key);
            return 0;
        }
    }

    public static int getIntProperty(String key, int defaultValue) {
        try {
            return Integer.parseInt(properties.getProperty(key));
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    public static double getDoubleProperty(String key) {
        try {
            return Double.parseDouble(properties.getProperty(key));
        } catch (NumberFormatException e) {
            logger.warning("Invalid double value for property: " + key);
            return 0.0;
        }
    }

    public static double getDoubleProperty(String key, double defaultValue) {
        try {
            return Double.parseDouble(properties.getProperty(key));
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    public static boolean getBooleanProperty(String key) {
        return Boolean.parseBoolean(properties.getProperty(key));
    }

    public static boolean getBooleanProperty(String key, boolean defaultValue) {
        String value = properties.getProperty(key);
        return value != null ? Boolean.parseBoolean(value) : defaultValue;
    }

    // Specific configuration getters
    public static String getDatabaseUrl() {
        return getProperty("database.url");
    }

    public static String getDatabaseUsername() {
        return getProperty("database.username");
    }

    public static String getDatabasePassword() {
        return getProperty("database.password");
    }

    public static int getThreadPoolSize() {
        return getIntProperty("thread.pool.size", 10);
    }

    public static int getMaxCourseCapacity() {
        return getIntProperty("max.course.capacity", 30);
    }

    public static String getUniversityName() {
        return getProperty("university.name", "UniManager Pro University");
    }

    public static String getDefaultGradingStrategy() {
        return getProperty("default.grading.strategy", "STANDARD");
    }
}
