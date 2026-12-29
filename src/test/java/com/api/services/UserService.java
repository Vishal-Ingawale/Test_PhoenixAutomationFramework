package com.api.services;

import com.api.constant.Role;
import com.api.utils.SpecUtil;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static io.restassured.RestAssured.given;

public class UserService {
    private static final String USERDETAILS_ENDPOINT = "/userdetails";
    private static final Logger LOGGER = LogManager.getLogger(UserService.class);

    @Step("Making UserDetails API Request")
    public Response userDetails(Role role){
        LOGGER.info("making request to {} the role {}",USERDETAILS_ENDPOINT,role);
        Response response = given()
                .spec(SpecUtil.requestSpecWithAuth(role))
                .when()
                .get(USERDETAILS_ENDPOINT);
        return response;
    }
}
