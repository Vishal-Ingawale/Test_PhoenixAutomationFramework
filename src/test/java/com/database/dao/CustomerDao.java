package com.database.dao;

import com.database.DatabaseManager;
import com.database.model.CustomerDBModel;

import java.sql.*;

public class CustomerDao {
    //Execute the query for tr_customer table! which will get the details of customer
    private static final String CUSTOMER_DETAIL_QUERY = "Select * from tr_customer where id= ?";

    private CustomerDao(){
    }

    public static CustomerDBModel getCustomerInfo(int customerId) {
        CustomerDBModel customerDBModel = null;

        try {
            Connection conn = DatabaseManager.getConnection();
            PreparedStatement preparedStatement = conn.prepareStatement(CUSTOMER_DETAIL_QUERY);
            preparedStatement.setInt(1,customerId);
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
            System.err.print(e.getMessage());
        }
        return customerDBModel;
    }
}
