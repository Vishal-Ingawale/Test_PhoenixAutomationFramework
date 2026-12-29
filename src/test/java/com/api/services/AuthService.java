package com.api.services;

import com.api.request.model.UserCredentials;
import com.api.utils.SpecUtil;
import com.dataproviders.api.bean.UserBean;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static io.restassured.RestAssured.given;

public class AuthService {
    //service class it is going to hold the APIs that belongs to the Auth

    private static final String LOGIN_ENDPOINT = "/login";
    private static final Logger LOGGER = LogManager.getLogger(AuthService.class);

    @Step("Perform login request with the userCredentials")
    public Response login(Object userCredentials) {
        LOGGER.info("making login request for the payload {}", ((UserBean)userCredentials).getUsername());
        Response response = given()
                .spec(SpecUtil.requestSpec(userCredentials))
                .when()
                .post(LOGIN_ENDPOINT);
        return response;
    }
}
