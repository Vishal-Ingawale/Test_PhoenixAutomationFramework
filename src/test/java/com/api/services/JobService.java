package com.api.services;

import com.api.constant.Role;
import com.api.request.model.CreateJobPayload;
import com.api.utils.AuthTokenProvider;
import com.api.utils.ConfigManager;
import com.api.utils.SpecUtil;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class JobService {
    private static final String CREATE_JOB_ENDPOINT = "/job/create";

    public Response createJob(Role role, CreateJobPayload createJobPayload) {
        Response response = given()
                .baseUri(ConfigManager.getProperty("BASE_URI"))
                .and()
                .spec(SpecUtil.requestSpecWithAuth(role,createJobPayload))
                //.header("Authorization", AuthTokenProvider.getToken(role))
                .contentType(ContentType.JSON)
                .body(createJobPayload)
                .when()
                .post(CREATE_JOB_ENDPOINT);
        return response;
    }
}
