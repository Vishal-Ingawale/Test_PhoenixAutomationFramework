package com.database.dao;

import com.database.model.CustomerProductDBModel;

import java.sql.SQLException;

public class DemoDaoRunner {
    public static void main(String[] args) throws SQLException {
       CustomerProductDBModel customerProductDBModel = CustomerProductDao.getProductInfoFromDB(511779);
        System.out.println(customerProductDBModel);
    }
}
