package com.api.utils;

import io.qameta.allure.Story;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.*;
import java.util.Properties;
public class ConfigManager {
    private static Properties properties = new Properties();
    private static String path = "config/config.properties";
    public static String env;
    private static final Logger LOGGER = LogManager.getLogger(ConfigManager.class);

    private ConfigManager() {
    }

    static {
        LOGGER.info("Reading env value passed from terminal");
        if (System.getProperty("env")==null){
            LOGGER.warn("Env variable is not set... using QA as the env");
        }
        env = System.getProperty("env","qa");
        LOGGER.info("Running the test in the env {}",env);
        switch (env){
            case "dev":{
                path = "config/config.dev.properties";
                break;
            }
            case "qa":{
                path = "config/config.qa.properties";
                break;
            }
            case "uat":{
                path = "config/config.uat.properties";
                break;
            }
            default:
                path = "config/config.qa.properties";
        }
        LOGGER.info("Using the properties file from the path {}", path);

        InputStream input = Thread.currentThread().getContextClassLoader().getResourceAsStream(path);
        if (input == null){
            LOGGER.error("Cannot find the file at the path",path);
            throw new RuntimeException("Cannot find the file at the path: "+ path);
        }
        try {
            properties.load(input);
        } catch (IOException e) {
            LOGGER.error("Cannot find the file at the path",path);
            throw new RuntimeException("Failed to load config file: "+path,e);
        }
    }

    @Story("Getting the Property value from the config file")
    public static String getProperty(String key){
        return properties.getProperty(key);
    }
}

