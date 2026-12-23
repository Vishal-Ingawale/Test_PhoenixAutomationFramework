package com.dataproviders;

import com.api.request.model.CreateJobPayload;
import com.api.request.model.UserCredentials;
import com.api.utils.*;
import com.database.dao.CreateJobPayloadDataDao;
import com.database.dao.MapJobProblemDao;
import com.dataproviders.api.bean.CreateJobBean;
import com.dataproviders.api.bean.UserBean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.DataProvider;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DataProviderUtils {

    private static final Logger LOGGER = LogManager.getLogger(DataProviderUtils.class);

    @DataProvider(name = "LoginAPIDataProvider", parallel = true)
    public static Iterator<UserBean> loginAPIDataProvider() {
        LOGGER.info("Loading Data from the CSV file testData/LoginCreds.csv");
        return CSVReaderUtil.loadCSV("testData/LoginCreds.csv", UserBean.class);
    }

    @DataProvider(name = "CreateJobAPIDataProvider", parallel = true)
    public static Iterator<CreateJobPayload> createJobDataProvider() {
        LOGGER.info("Loading Data from the CSV file testData/CreateJobData.csv");
        Iterator<CreateJobBean> createJobBeanIterator = CSVReaderUtil.loadCSV("testData/CreateJobData.csv", CreateJobBean.class);

        List<CreateJobPayload> payloadList = new ArrayList<CreateJobPayload>();
        CreateJobBean tempBean;
        CreateJobPayload tempPayload;
        while (createJobBeanIterator.hasNext()) {
            tempBean = createJobBeanIterator.next();
            tempPayload = CreateJobBeanMapper.mapper(tempBean);
            payloadList.add(tempPayload);
        }
        return payloadList.iterator();
    }

    @DataProvider(name = "CreateJobAPIFakerDataProvider", parallel = true)
    public static Iterator<CreateJobPayload> createJobFakerDataProvider() {
        LOGGER.info("Generating fake create job data with the faker count");
        Iterator<CreateJobPayload> payloadIterator = FakerDataGenerator.generateFakeCreateJobData(10);
      return payloadIterator;
    }

    @DataProvider(name = "LoginAPIJsonDataProvider", parallel = true)
    public static Iterator<UserBean> loginAPIJsonDataProvider() {
        LOGGER.info("Loading Data from the CSV file testData/loginAPITestData.json");
        return JsonReaderUtil.loadJSON("testData/loginAPITestData.json", UserBean[].class);
    }

    @DataProvider(name = "CreateJobAPIJsonDataProvider", parallel = true)
    public static Iterator<CreateJobPayload> CreateJobAPIJsonDataProvider() {
        LOGGER.info("Loading Data from the CSV file testData/CreateJobAPIData.json");
        return JsonReaderUtil.loadJSON("testData/CreateJobAPIData.json", CreateJobPayload[].class);
    }

    @DataProvider(name = "LoginAPIExcelDataProvider", parallel = true)
    public static Iterator<UserBean> loginAPIExcelDataProvider() {
        LOGGER.info("Loading Data from the CSV file testData/PhoenixTestData.xlsx and sheet is LoginTestData");
        return ExcelReaderUtil.loadTestData("testData/PhoenixTestData.xlsx","LoginTestData", UserBean.class);
    }

    @DataProvider(name = "CreateJobAPIExcelDataProvider", parallel = true)
    public static Iterator<CreateJobPayload> CreateJobAPIExcelDataProvider() {
        LOGGER.info("Loading Data from the CSV file testData/PhoenixTestData.xlsx and sheet is CreateJobTestData");
        Iterator<CreateJobBean> iterator = ExcelReaderUtil.loadTestData("testData/PhoenixTestData.xlsx","CreateJobTestData", CreateJobBean.class);

        List<CreateJobPayload> payloadList = new ArrayList<CreateJobPayload>();
        CreateJobBean tempBean;
        CreateJobPayload tempPayload;
        while (iterator.hasNext()) {
            tempBean = iterator.next();
            tempPayload = CreateJobBeanMapper.mapper(tempBean);
            payloadList.add(tempPayload);
        }
        return payloadList.iterator();
    }

    @DataProvider(name = "CreateJobAPIDBDataProvider", parallel = true)
    public static Iterator<CreateJobPayload> CreateJobAPIDBDataProvider() {
        LOGGER.info("Loading Data from the Database for CreateJobPayload");
        List<CreateJobBean> beanList = CreateJobPayloadDataDao.getCreateJobPayloadData();
        List<CreateJobPayload> payloadList = new ArrayList<CreateJobPayload>();
        for (CreateJobBean createJobBean : beanList){
            CreateJobPayload payload = CreateJobBeanMapper.mapper(createJobBean);
            payloadList.add(payload);
        }
        return payloadList.iterator();
    }
}
