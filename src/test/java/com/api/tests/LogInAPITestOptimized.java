package com.api.tests;

import com.api.request.model.UserCredentials;
import com.api.services.AuthService;
import com.api.utils.SpecUtil;
import com.dataproviders.api.bean.UserBean;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.hamcrest.Matchers;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.io.IOException;

import static io.restassured.RestAssured.given;

@Listeners(com.listeners.APITestListener.class)
public class LogInAPITestOptimized {

    private UserBean userCredentials;
    private AuthService authService;

    @BeforeMethod(description = "Create the payload for the Login api")
    public void setup() {
        userCredentials = new UserBean("iamfd", "password");
        authService = new AuthService();
    }

    @Test(description = "Verifying if login api is working for FD user", groups = {"api", "regression", "smoke"})
    public void loginAPITest() throws IOException {

          authService.login(userCredentials)
                .then()
                .spec(SpecUtil.responseSpec_OK())
                .body("message", Matchers.equalTo("Success"))
                .and()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/LogInResponseSchema.json"));
    }
}
