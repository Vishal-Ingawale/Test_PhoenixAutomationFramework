package com.api.services;

import com.api.constant.Role;
import com.api.utils.AuthTokenProvider;
import com.api.utils.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class MasterService {
    private static final String MASTER_ENDPOINT = "/master";

    public Response master(Role role){
       Response response = given()
                .baseUri(ConfigManager.getProperty("BASE_URI"))
                .and()
                .header("Authorization", AuthTokenProvider.getToken(role))
                .when()
                .post(MASTER_ENDPOINT);   //default content-type application/url-for encoded
        return response;

    }
}
