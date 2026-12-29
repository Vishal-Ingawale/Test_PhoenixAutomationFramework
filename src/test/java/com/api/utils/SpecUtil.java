package com.api.utils;

import com.api.constant.Role;
import com.api.filters.SensitiveDataFilter;
import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.hamcrest.Matchers;

import static com.api.utils.ConfigManager.getProperty;

public class SpecUtil {

    @Step("Setting up the BaseURI, Content Type as Application/JSON and attaching the Sensitive Data Filter")
    public static RequestSpecification requestSpec() {
        // To take care of the common request sections (methods)
        RequestSpecification request = new RequestSpecBuilder()
                .setBaseUri(getProperty("BASE_URI"))
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addFilter(new SensitiveDataFilter())
                .addFilter(new AllureRestAssured())
                .build();
        return request;
    }

    @Step("Setting up the BaseURI, Content Type as Application/JSON and attaching the Sensitive Data Filter")
    public static RequestSpecification requestSpec(Object payload) {
        // To take care of the common request sections (methods)
        RequestSpecification requestSpecification = new RequestSpecBuilder()
                .setBaseUri(getProperty("BASE_URI"))
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .setBody(payload)
                .addFilter(new SensitiveDataFilter())
                .addFilter(new AllureRestAssured())
                .build();
        return requestSpecification;
    }

    @Step("Setting up the BaseURI, Content Type as Application/JSON and attaching the Sensitive Data Filter for a role")
    public static RequestSpecification requestSpecWithAuth(Role role) {
        RequestSpecification requestSpecification = new RequestSpecBuilder()
                .setBaseUri(getProperty("BASE_URI"))
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addHeader("Authorization", AuthTokenProvider.getToken(role))
                .addFilter(new SensitiveDataFilter())
                .addFilter(new AllureRestAssured())
                .build();
        return requestSpecification;
    }

    @Step("Setting up the BaseURI, Content Type as Application/JSON and attaching the Sensitive Data Filter for arole and attaching payload")
    public static RequestSpecification requestSpecWithAuth(Role role, Object payload) {
        RequestSpecification requestSpecification = new RequestSpecBuilder()
                .setBaseUri(getProperty("BASE_URI"))
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addHeader("Authorization", AuthTokenProvider.getToken(role))
                .setBody(payload)
                .addFilter(new SensitiveDataFilter())
                .addFilter(new AllureRestAssured())
                .build();
        return requestSpecification;
    }

    @Step("Expecting the response to have Content type as Application/JSON, Status 200 and Response Time less than 100 ms")
    public static ResponseSpecification responseSpec_OK() {
        ResponseSpecification responseSpecification = new ResponseSpecBuilder()
                .expectContentType(ContentType.JSON)
                .expectStatusCode(200)
                .expectResponseTime(Matchers.lessThan(1500L))
                .build();
        return responseSpecification;
    }

    @Step("Expecting the response to have Content type as Application/JSON and Response Time less than 100 ms and status code")
    public static ResponseSpecification responseSpec_JSON(int statusCode) {
        ResponseSpecification responseSpecification = new ResponseSpecBuilder()
                .expectContentType(ContentType.JSON)
                .expectStatusCode(statusCode)
                .expectResponseTime(Matchers.lessThan(1500L))
                .build();
        return responseSpecification;
    }

    @Step("Expecting the response to have Content type as Text and Response Time less than 100 ms and status code")
    public static ResponseSpecification responseSpec_TEXT(int statusCode) {
        ResponseSpecification responseSpecification = new ResponseSpecBuilder()
                .expectStatusCode(statusCode)
                .expectResponseTime(Matchers.lessThan(1500L))
                .build();
        return responseSpecification;
    }

}
