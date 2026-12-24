package com.api.tests.datadriven;

import com.api.request.model.UserCredentials;
import com.api.services.AuthService;
import com.api.utils.SpecUtil;
import com.dataproviders.api.bean.UserBean;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.hamcrest.Matchers;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
@Listeners(com.listeners.APITestListener.class)
public class LoginAPIJSONDataDrivenTest {
    private AuthService authService;

    @BeforeMethod(description = "Setting up the Auth service reference")
    public void setup() {
        authService = new AuthService();
    }

    @Test(description = "Verifying if login api is working for FD user",
            groups = {"api", "regression", "datadriven"},
            dataProviderClass = com.dataproviders.DataProviderUtils.class,
            dataProvider = "LoginAPIJsonDataProvider"
    )
    public void loginAPITest(UserBean userCredentials) {
        authService.login(userCredentials)
                .then()
                .spec(SpecUtil.responseSpec_OK())
                .body("message", Matchers.equalTo("Success"))
                .and()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/LogInResponseSchema.json"));

    }
}
