package com.api.services;

import com.api.constant.Role;
import com.api.utils.SpecUtil;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserService {
    private static final String USERDETAILS_ENDPOINT = "/userdetails";

    public Response userDetails(Role role){
        Response response = given()
                .spec(SpecUtil.requestSpecWithAuth(role))
                .when()
                .get(USERDETAILS_ENDPOINT);
        return response;
    }
}
