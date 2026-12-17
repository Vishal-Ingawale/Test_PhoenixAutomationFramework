package com.api.services;

import com.api.constant.Role;
import com.api.utils.AuthTokenProvider;
import com.api.utils.ConfigManager;
import com.api.utils.SpecUtil;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class DashboardService {
    private static final String COUNT_ENDPOINT = "/dashboard/count";
    private static final String DETAIL_ENDPOINT = "/dashboard/details";

    public Response count(Role role) {
        Response response = given()
                .baseUri(ConfigManager.getProperty("BASE_URI"))
                .and()
                .header("Authorization", AuthTokenProvider.getToken(Role.FD))
                .when()
                .get(COUNT_ENDPOINT);
        return response;
    }

    public Response countwithNoAuth() {
        Response response = given()
                .spec(SpecUtil.requestSpec())
                .when()
                .get(COUNT_ENDPOINT);
        return response;
    }

    public Response details(Role role, Object payload){
        Response response = given()
                .spec(SpecUtil.requestSpecWithAuth(role))
                .body(payload)
                .when()
                .post(DETAIL_ENDPOINT);
        return response;
    }

}
