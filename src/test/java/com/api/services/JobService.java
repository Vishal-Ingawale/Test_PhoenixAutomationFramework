package com.api.services;

import com.api.constant.Role;
import com.api.request.model.CreateJobPayload;
import com.api.utils.AuthTokenProvider;
import com.api.utils.ConfigManager;
import com.api.utils.SpecUtil;
import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static io.restassured.RestAssured.given;

public class JobService {
    private static final String CREATE_JOB_ENDPOINT = "/job/create";
    private static final String SEARCH_ENDPOINT = "/job/search";
    private static final Logger LOGGER = LogManager.getLogger(JobService.class);

    @Step("Creating Inwarranty Job with Create Job API")
    public Response createJob(Role role, CreateJobPayload createJobPayload) {
        LOGGER.info("making request to {} with the role {} and payload {}", CREATE_JOB_ENDPOINT,role,createJobPayload);
        Response response = given()
                .baseUri(ConfigManager.getProperty("BASE_URI"))
                .and()
                .spec(SpecUtil.requestSpecWithAuth(role,createJobPayload))
                .contentType(ContentType.JSON)
                .body(createJobPayload)
                .when()
                .post(CREATE_JOB_ENDPOINT);
        return response;
    }

    @Step("Making search API request")
    public Response search(Role role, Object payload){
        LOGGER.info("making request to {} with the role {} and payload {}", SEARCH_ENDPOINT,role,payload);
        Response response = given()
                .spec(SpecUtil.requestSpecWithAuth(role))
                .body(payload)
                .post(SEARCH_ENDPOINT);
        return response;
    }
}
