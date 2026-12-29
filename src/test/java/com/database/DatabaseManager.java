package com.database;

import com.api.utils.ConfigManager;
import com.api.utils.EnvUtil;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseManager {
    private static final Logger LOGGER = LogManager.getLogger(DatabaseManager.class);
    private static final String DB_URL = EnvUtil.getValue("DB_URL");
    private static final String DB_USERNAME = EnvUtil.getValue("DB_USER_NAME");
    private static final String DB_PASSWORD = EnvUtil.getValue("DB_PASSWORD");
    private static HikariConfig hikariConfig;
    private volatile static HikariDataSource hikariDataSource;
    private static Connection conn; //Any update that happens to this conn variable

    //All threads will be aware of it!
    private DatabaseManager() {

    }

    @Step("Initializing the database connection pool")
    private static void initializePool() {
        if (hikariDataSource == null) { //First check which all the parallel threads will enter
           LOGGER.warn("Database connection is not available.... creating hikariDatasource");
            synchronized (DatabaseManager.class) {
                if (hikariDataSource == null) {
                    HikariConfig hikariConfig = new HikariConfig();
                    hikariConfig.setJdbcUrl(DB_URL);
                    hikariConfig.setUsername(DB_USERNAME);
                    hikariConfig.setPassword(DB_PASSWORD);
                    hikariConfig.setMaximumPoolSize(Integer.parseInt(ConfigManager.getProperty("MAXIMUM_POOL_SIZE")));
                    hikariConfig.setMinimumIdle(Integer.parseInt(ConfigManager.getProperty("MINIMUM_IDLE_COUNT")));
                    hikariConfig.setConnectionTimeout(Integer.parseInt(ConfigManager.getProperty("CONNECTION_TIMEOUT_IN_SEC")) * 1000); // 10 sec
                    hikariConfig.setIdleTimeout(Integer.parseInt(ConfigManager.getProperty("IDLE_TIMEOUT_IN_SEC")) * 1000);
                    hikariConfig.setMaxLifetime(Integer.parseInt(ConfigManager.getProperty("MAX_LIFE_TIME_IN_MIN")) * 60 * 1000); // 30 min
                    hikariConfig.setPoolName("HIKARICP_POOL_NAME");

                    hikariDataSource = new HikariDataSource(hikariConfig);
                    LOGGER.info("HikariDatasource Created...!!");
                }
            }
        }
    }

    @Step("Getting the Database connection")
    public static Connection getConnection() throws SQLException {
        Connection connection = null;
        if (hikariDataSource == null) {
            LOGGER.info("Initializing the database connection using HikariCP");
            initializePool();
        } else if (hikariDataSource.isClosed()) {
            LOGGER.warn("Hikari Data Source is Closed");
            throw new SQLException("Hikari Data Source is Closed");
        }
        connection = hikariDataSource.getConnection();
        return connection;
    }
}
