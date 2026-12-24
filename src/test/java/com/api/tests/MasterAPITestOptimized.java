package com.api.tests;

import com.api.constant.Role;
import com.api.utils.SpecUtil;
import io.restassured.RestAssured;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.hamcrest.Matchers;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.*;
@Listeners(com.listeners.APITestListener.class)
public class MasterAPITestOptimized {
    @Test(description = "Verify if the master api is giving correct response", groups={"api","smoke","regression"})
    public void masterAPITest(){
        RestAssured.given()
                .spec(SpecUtil.requestSpecWithAuth(Role.FD))
                .when()
                .post("master")   //default content-type application/url-formencoded
                .then()
                .spec(SpecUtil.responseSpec_OK())
                .body("message",Matchers.equalTo("Success"))
                .body("data",Matchers.notNullValue())
                .body("data",hasKey("mst_oem"))
                .body("data",hasKey("mst_model"))
                .body("$",hasKey("message"))
                .body("$",hasKey("data"))
                .body("data.mst_oem.size()",equalTo(2))
                .body("data.mst_model.size()", greaterThan(0))
                .body("data.mst_oem.id",everyItem(notNullValue()))
                .body("data.mst_oem.name",everyItem(notNullValue()))
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/MasterAPIResponseSchema.json"));
    }

    @Test(description = "Verify if master api is giving correct status code for invalid token", groups={"api","negative","smoke","regression"})
    public void invalidTokenMasterAPITest(){
        RestAssured.given()
                .spec(SpecUtil.requestSpec())
                .log().all()
                .when()
                .post("master")   //default content-type application/url-formencoded
                .then()
                .spec(SpecUtil.responseSpec_TEXT(401));
    }
}
