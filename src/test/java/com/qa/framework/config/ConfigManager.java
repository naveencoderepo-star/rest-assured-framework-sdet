package com.qa.framework.config;

import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {

    // Properties file-la irukka data-va (like baseUrl) store panna oru object
    private Properties properties;

    // 1. Ore oru copy-a save panna oru private variable (Ithu thaan antha Single Instance)
    private static ConfigManager instance;


    // 2. Constructor-a 'private' aakittom! So, velila irunthu yaarum 'new' pottu pudhu instance create panna mudiyathu.
    private ConfigManager() {

        properties = new Properties();

        // Command line-la irunthu '-Denv=qa' nu env name edukkirom. Edhuvum tharalana default ah 'qa' nu set aagum.
        String env = System.getProperty("env", "qa").toLowerCase();

        try {
            // First, common aana global properties file-a memory la load pandrom
            InputStream globalStream = getClass().getClassLoader().getResourceAsStream("config/global-config.properties");
            if (globalStream != null) {
                properties.load(globalStream);
            }

            // Next, specific aana env properties file-a load pandrom (eg: qa-config.properties)
            // Ithu mela ulla global data-va override pannidum
            InputStream envStream = getClass().getClassLoader().getResourceAsStream("config/" + env + "-config.properties");
            if (envStream != null) {
                properties.load(envStream);
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to load configuration properties", e);
        }
    }


    // 3. Intha gatekeeper method vazhiya thaan antha ore oru instance-a edukka mudiyum
    public static ConfigManager getInstance() {
        if (instance == null) {
            // First time mattum thaan pudhusa create aagum. Appo thaan mela irukka file loading (disk read) nadakkum.
            instance = new ConfigManager();
        }
        // Next time ketkumpothu, file load panna pazhaya instance-aiye thiruppi kuduthudum. Super fast!
        return instance;
    }

    // Key kudutha value tharuthu (eg: getProperty("username"))
    public String getProperty(String key) {
        return properties.getProperty(key);
    }

    // Base URL edukka oru simple method
    public String getBaseUrl() {
        return properties.getProperty("baseUrl");
    }
    public String getUsername() {
        return properties.getProperty("username");
    }

    public String getPassword() {
        return properties.getProperty("password");
    }
}