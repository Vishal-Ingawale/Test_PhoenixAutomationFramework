package com.api.utils;

import com.poiji.bind.Poiji;
import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;

public class ExcelReaderUtil {
    private static final Logger LOGGER = LogManager.getLogger(ExcelReaderUtil.class);
    private ExcelReaderUtil() {

    }

    @Step("Loading the test data from excel file")
    public static <T> Iterator<T> loadTestData(String xlsxFile, String sheetName, Class<T> clazz) {
        //Apache POI OOXML LIB
        LOGGER.info("Reading the test data from .xlsx file {} and the sheet name is {}", xlsxFile,sheetName);
        InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream("testData/PhoenixTestData.xlsx");
        XSSFWorkbook myWorkBook = null;
        try {
            myWorkBook = new XSSFWorkbook(is);
        } catch (IOException e) {
            LOGGER.error("Cannot read the excel {}", xlsxFile,e);
            throw new RuntimeException(e);
        }

        XSSFSheet mySheet = myWorkBook.getSheet(sheetName); //"LoginTestData"
        LOGGER.info("Converting the XSSFSheet {} to POJO class of type {}", sheetName,clazz);
        List<T> dataList = Poiji.fromExcel(mySheet, clazz);
        return dataList.iterator();
    }
}
