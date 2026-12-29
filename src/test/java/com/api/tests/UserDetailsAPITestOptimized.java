package com.api.tests;

import com.api.constant.Role;
import com.api.services.UserService;
import com.api.utils.SpecUtil;
import io.qameta.allure.*;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.io.IOException;

import static io.restassured.RestAssured.given;

@Epic("User Management")
@Feature("User Details")
@Listeners(com.listeners.APITestListener.class)
public class UserDetailsAPITestOptimized {
    private UserService userService;

    @BeforeMethod(description = "Setting up the UserService instance")
    public void setup(){
        userService = new UserService();
    }

    @Story("UserDetails should be shown")
    @Description("Verify if the userdetails api response is shown correctly")
    @Test(description = "Verify if the userdetails api response is shown correctly", groups={"api","smoke","regression"})
    public void userDetailsAPITest() throws IOException {
        UserService userService = new UserService();
        userService.userDetails(Role.FD)
        .then()
                .spec(SpecUtil.responseSpec_OK())
                .and()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/UserDetailsResponseSchema.json"));
    }
}
