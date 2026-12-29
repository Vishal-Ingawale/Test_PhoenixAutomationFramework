package com.api.services;

import com.api.constant.Role;
import com.api.utils.AuthTokenProvider;
import com.api.utils.ConfigManager;
import com.api.utils.SpecUtil;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static io.restassured.RestAssured.given;

public class DashboardService {
    private static final String COUNT_ENDPOINT = "/dashboard/count";
    private static final String DETAIL_ENDPOINT = "/dashboard/details";
    private static final Logger LOGGER = LogManager.getLogger(DashboardService.class);

    @Step("Making Count API Request for the role")
    public Response count(Role role) {
        LOGGER.info("making request to the {} for the role {}",COUNT_ENDPOINT, role);
        Response response = given()
                .baseUri(ConfigManager.getProperty("BASE_URI"))
                .and()
                .header("Authorization", AuthTokenProvider.getToken(Role.FD))
                .when()
                .get(COUNT_ENDPOINT);
        return response;
    }

    @Step("Making Count API Request without Auth Token")
    public Response countwithNoAuth() {
        LOGGER.info("making request to the {} for no Auth token",COUNT_ENDPOINT);
        Response response = given()
                .spec(SpecUtil.requestSpec())
                .when()
                .get(COUNT_ENDPOINT);
        return response;
    }

    @Step("Making Details API Request")
    public Response details(Role role, Object payload){
        LOGGER.info("making request to the {} with role {} and the payload {}",DETAIL_ENDPOINT,role,payload);
        Response response = given()
                .spec(SpecUtil.requestSpecWithAuth(role))
                .body(payload)
                .when()
                .post(DETAIL_ENDPOINT);
        return response;
    }

}
