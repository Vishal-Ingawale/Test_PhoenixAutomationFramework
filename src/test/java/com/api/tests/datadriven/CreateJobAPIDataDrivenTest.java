package com.api.tests.datadriven;

import com.api.constant.Role;
import com.api.request.model.CreateJobPayload;
import com.api.services.JobService;
import com.api.utils.SpecUtil;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.hamcrest.Matchers;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.listeners.APITestListener.class)
public class CreateJobAPIDataDrivenTest {

    private CreateJobPayload createJobPayload;
    private JobService jobService;

    @BeforeMethod(description = "Instantiating the job Service")
    public void setup() {
        jobService = new JobService();
    }

    @Test(description = "Verify if the create job api is able to create inwarranty job", groups = {"api", "smoke", "regression"},
            dataProviderClass = com.dataproviders.DataProviderUtils.class,
            dataProvider = "CreateJobAPIDataProvider")
    public void createJobAPITest(CreateJobPayload createJobPayload) {
        jobService.createJob(Role.FD, createJobPayload)
                .then()
                .spec(SpecUtil.responseSpec_OK())
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/CreateJobAPIResponseSchema.json"))
                .body("message", Matchers.equalTo("Job created successfully. "))
                .statusCode(200);
    }
}
