package com.api.utils;

import com.api.constant.Role;
import com.api.request.model.UserCredentials;
import com.api.services.AuthService;
import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hamcrest.Matchers;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static io.restassured.RestAssured.given;

public class AuthTokenProvider {

    private static Map<Role, String> tokenCache = new ConcurrentHashMap<Role, String>();
    private static final Logger LOGGER = LogManager.getLogger(AuthTokenProvider.class);

    private AuthTokenProvider() {
    }

    @Step("Getting the Auth Token for role")
    public static String getToken(Role role) {

        LOGGER.info("cheking if the token for {} is present in the cache", role);
        if (tokenCache.containsKey(role)) {
            LOGGER.info("token found for {}", role);
            return tokenCache.get(role);
        }
        LOGGER.info("token not found making the login request for the role {}", role);

        UserCredentials userCredentials = null;
        if (role == Role.FD) {
            userCredentials = new UserCredentials("iamfd", "password");
        } else if (role == Role.SUP) {
            userCredentials = new UserCredentials("iamsup", "password");
        } else if (role == Role.ENG) {
            userCredentials = new UserCredentials("iameng", "password");
        } else if (role == Role.QC) {
            userCredentials = new UserCredentials("iamqc", "password");
        }

        String token =
                given()
                        .baseUri(ConfigManager.getProperty("BASE_URI"))
                        .contentType(ContentType.JSON)
                        .body(userCredentials)
                        .when()
                        .post("login")
                        .then()
                        .log()
                        .ifValidationFails()
                        .statusCode(200)
                        .body("message", Matchers.equalTo("Success"))
                        .extract()
                        .body()
                        .jsonPath()
                        .getString("data.token");
        LOGGER.info("token cached for future request");
        tokenCache.put(role, token);
        return token;
    }
}
