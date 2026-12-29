package com.api.tests;

import com.api.services.AuthService;
import com.api.utils.SpecUtil;
import com.dataproviders.api.bean.UserBean;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.hamcrest.Matchers;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.io.IOException;

@Listeners(com.listeners.APITestListener.class)
@Epic("User Management")
@Feature("Authentication")
public class LogInAPITestOptimized {

    private UserBean userCredentials;
    private AuthService authService;

    @BeforeMethod(description = "Create the payload for the Login api")
    public void setup() {
        userCredentials = new UserBean("iamfd", "password");
        authService = new AuthService();
    }

    @Story("Valid user should be able to login into the System")
    @Description("Verify if FD user is able to login via api")
    @Test(description = "Verifying if login api is working for FD user", groups = {"api", "regression", "smoke"},
            retryAnalyzer = com.api.retry.RetryAnalyzer.class)
    public void loginAPITest() throws IOException {

          authService.login(userCredentials)
                .then()
                .spec(SpecUtil.responseSpec_OK())
                .body("message", Matchers.equalTo("Success"))
                .and()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/LogInResponseSchema.json"));
    }
}
