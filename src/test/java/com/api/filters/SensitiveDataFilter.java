package com.api.filters;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SensitiveDataFilter implements Filter {
private static final Logger LOGGER = LogManager.getLogger(SensitiveDataFilter.class);
    @Override
    public Response filter(FilterableRequestSpecification requestSpec, FilterableResponseSpecification responseSpec, FilterContext ctx) {
        System.out.println("------- Hello from the Filter --------");
        redactPayload(requestSpec);
        Response response = ctx.next(requestSpec, responseSpec);
        System.out.println("-------- got the response in filter!!--------");

        redactResponseBody(response);
        return response;
    }

    private void redactResponseBody(Response response) {
        String responseBody = response.asPrettyString();
        responseBody = responseBody.replaceAll("\"token\"\s*:\s*\"[^\"]+\"","\"token\": \"[RADACTED]\"");
        LOGGER.info("Response Body : {}", responseBody);
    }

    //Create method which is going to REDACT/Hide the password from the Request Payload
    public void redactPayload(FilterableRequestSpecification requestSpec){
        String requestPayload = requestSpec.getBody().toString();   //print the request body in string format
        requestPayload = requestPayload.replaceAll("\"password\"\s*:\s*\"[^\"]+\"","\"password\": \"[RADACTED]\"");
        LOGGER.info("Request Payload : {}", requestPayload);
    }
}
