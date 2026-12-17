package com.api.tests;

import com.api.constant.Role;
import com.api.request.model.*;
import com.api.services.JobService;
import com.api.utils.AuthTokenProvider;
import com.api.utils.ConfigManager;
import com.api.utils.SpecUtil;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.hamcrest.Matchers;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;

public class CreateJobAPITest {

    private JobService jobService;
    private CreateJobPayload createJobPayload;


    @BeforeMethod(description = "Creating create job api request payload and instantiating the job Service")
    public void setup() {
        Customer customer = new Customer("Vishal", "Ingawale", "9665431543", "", "vishal96ingawale@gmail.com", "");
        CustomerAddress customerAddress = new CustomerAddress("F:5", "Moraya Krupa", "Sudarshan Nagar", "Chinchwad", "Pune", "411033", "India", "Maharashtra");
        CustomerProduct customerProduct = new CustomerProduct("2025-11-24T18:30:00.000Z", "15991432448469", "15991432448469", "15991432448469", "2025-11-24T18:30:00.000Z", 1, 1);
        Problems problems = new Problems(1, "Battery Issue");
        List<Problems> problemList = new ArrayList<Problems>();
        problemList.add(problems);
        createJobPayload = new CreateJobPayload(0, 2, 1, 1, customer, customerAddress, customerProduct, problemList);
        jobService = new JobService();
    }

    @Test(description = "Verify if the create job api is able to create inwarranty job", groups = {"api", "smoke", "regression"})
    public void createJobAPITest() {
        jobService.createJob(Role.FD, createJobPayload)
                .then()
                .spec(SpecUtil.responseSpec_OK())
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/CreateJobAPIResponseSchema.json"))
                .body("message", Matchers.equalTo("Job created successfully. "))
                .statusCode(200);
    }
}
