package com.api.tests;

import com.api.constant.Role;
import com.api.services.DashboardService;
import com.api.services.UserService;
import com.api.utils.AuthTokenProvider;
import com.api.utils.ConfigManager;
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

import static io.restassured.RestAssured.given;

@Epic("Job Management")
@Feature("Job Count")
@Listeners(com.listeners.APITestListener.class)
public class CountAPITestOptimized {
    private DashboardService dashboardService;

    @BeforeMethod(description = "Setting up the DashboardService instance")
    public void setup() {
        dashboardService = new DashboardService();
    }

    @Story("Job Count Data is shown correctly")
    @Description("Verify if the count api is giving correct response")
    @Test(description = "Verify if the count api is giving correct response", groups = {"api", "smoke", "regression"})
    public void verifyCountAPIResponse() {
        dashboardService.count(Role.FD)
                .then()
                .spec(SpecUtil.responseSpec_OK())
                .body("message", Matchers.equalTo("Success"))
                .time(Matchers.lessThan(1500L))
                .body("data", Matchers.notNullValue())
                .body("data.size()", Matchers.equalTo(3))
                .body("data.count", Matchers.everyItem(Matchers.greaterThanOrEqualTo(0)))
                .body("data.label", Matchers.everyItem(Matchers.not(Matchers.blankOrNullString())))
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/CountAPIResponseSchema-FD.json"));
    }

    @Test(description = "\"Verify if count api is giving correct status code for invalid token", groups = {"api", "negative", "smoke", "regression"})
    public void countAPITest_MissingAuthToken() {
        dashboardService.countwithNoAuth()
                .then()
                .spec(SpecUtil.responseSpec_TEXT(401));
    }
}
