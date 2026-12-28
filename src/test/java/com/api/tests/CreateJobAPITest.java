package com.api.tests;

import com.api.constant.Role;
import com.api.request.model.*;
import com.api.services.JobService;
import com.api.utils.SpecUtil;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.hamcrest.Matchers;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

@Epic("Job Management")
@Feature("Job Creation")
@Listeners(com.listeners.APITestListener.class)
public class CreateJobAPITest {
    private JobService jobService;
    private CreateJobPayload createJobPayload;


    @BeforeMethod(description = "Creating create job api request payload and instantiating the job Service")
    public void setup() {
        Customer customer = new Customer("Vishal", "Ingawale", "9665431543", "", "vishal96ingawale@gmail.com", "");
        CustomerAddress customerAddress = new CustomerAddress("F:5", "Moraya Krupa", "Sudarshan Nagar", "Chinchwad", "Pune", "411033", "India", "Maharashtra");
        CustomerProduct customerProduct = new CustomerProduct("2025-11-24T18:30:00.000Z", "35991432448469", "35991432448469", "35991432448469", "2025-11-24T18:30:00.000Z", 1, 1);
        Problems problems = new Problems(1, "Battery Issue");
        List<Problems> problemList = new ArrayList<Problems>();
        problemList.add(problems);
        createJobPayload = new CreateJobPayload(0, 2, 1, 1, customer, customerAddress, customerProduct, problemList);
        jobService = new JobService();
    }

    @Story("FD should be able to create Job")
    @Description("Verify if FD is able to use create job api and Inwarranty job is created")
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
