package com.api.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class JsonReaderUtil {
    private static final Logger LOGGER = LogManager.getLogger(JsonReaderUtil.class);

    @Step("Loading the test data from json file")
    public static <T> Iterator<T> loadJSON(String fileName, Class<T[]> clazz) {
        LOGGER.info("Reading the json from the file {}",fileName);
        InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(fileName);
        ObjectMapper objectMapper = new ObjectMapper();
        T[] classArray;
        List<T> list = null;
        try {
            LOGGER.info("Converting the json data to the bean class {}", clazz);
            classArray = objectMapper.readValue(is, clazz);
            list = Arrays.asList(classArray);

        } catch (IOException e) {
            LOGGER.error("Cannot read the json from the file {}", fileName,e);
            e.printStackTrace();
        }
        return list.iterator();
    }
}
