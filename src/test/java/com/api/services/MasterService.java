package com.api.services;

import com.api.constant.Role;
import com.api.utils.AuthTokenProvider;
import com.api.utils.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static io.restassured.RestAssured.given;

public class MasterService {
    private static final String MASTER_ENDPOINT = "/master";
    private static final Logger LOGGER = LogManager.getLogger(MasterService.class);

    public Response master(Role role){
        LOGGER.info("making request to {} the role {}",MASTER_ENDPOINT,role);
       Response response = given()
                .baseUri(ConfigManager.getProperty("BASE_URI"))
                .and()
                .header("Authorization", AuthTokenProvider.getToken(role))
                .when()
                .post(MASTER_ENDPOINT);   //default content-type application/url-for encoded
        return response;

    }
}
