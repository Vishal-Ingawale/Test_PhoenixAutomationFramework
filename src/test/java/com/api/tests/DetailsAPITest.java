package com.api.tests;

import com.api.constant.Role;
import com.api.request.model.Detail;
import com.api.services.DashboardService;
import com.api.utils.SpecUtil;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.hamcrest.Matchers;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Epic("Job Management")
@Feature("Job Details")
@Listeners(com.listeners.APITestListener.class)
public class DetailsAPITest {
    private DashboardService dashboardService;
    private Detail detailPayload;

    @BeforeMethod(description = "Instantiating the Dashboard service and creating detail payload")
    public void setup(){
    dashboardService = new DashboardService();
    detailPayload = new Detail("created_today");
    }

    @Story("Job Details is shown correctly for FD")
    @Description("Verify if details API is working properly")
@Test(description = "Verify if details API is working properly", groups = {"api","smoke"})
    public void detailAPITest(){
        dashboardService.details(Role.FD, detailPayload)
                .then()
                .log().all()
                .spec(SpecUtil.responseSpec_OK())
                .body("message", Matchers.equalTo("Success"));
    }
}
