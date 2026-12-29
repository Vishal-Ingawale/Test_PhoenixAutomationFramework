package com.database.dao;

import com.database.DatabaseManager;
import com.database.model.CustomerDBModel;
import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.*;

public class CustomerDao {
    //Execute the query for tr_customer table! which will get the details of customer
    private static final String CUSTOMER_DETAIL_QUERY = "Select * from tr_customer where id= ?";
    private static final Logger LOGGER = LogManager.getLogger(CustomerDao.class);
    private CustomerDao(){
    }

    @Step("Retriving the customer information from DB for the specific customer id")
    public static CustomerDBModel getCustomerInfo(int customerId) {
        CustomerDBModel customerDBModel = null;

        try {
            LOGGER.info("Getting the connection from the database manager");
            Connection conn = DatabaseManager.getConnection();
            PreparedStatement preparedStatement = conn.prepareStatement(CUSTOMER_DETAIL_QUERY);
            preparedStatement.setInt(1,customerId);
            LOGGER.info("Executing the SQL query", CUSTOMER_DETAIL_QUERY);
            ResultSet resultSet = preparedStatement.executeQuery();
            while(resultSet.next()){
                customerDBModel = new CustomerDBModel(
                        resultSet.getInt("id"),
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name"),
                        resultSet.getString("mobile_number"),
                        resultSet.getString("mobile_number_alt"),
                        resultSet.getString("email_id"),
                        resultSet.getString("email_id_alt"),
                        resultSet.getInt("tr_customer_address_id")
                        );
            }
        } catch (SQLException e) {
            LOGGER.error("Cannot convert the ResultSet to the CustomerDBModel bean", e);
        }
        return customerDBModel;
    }
}
