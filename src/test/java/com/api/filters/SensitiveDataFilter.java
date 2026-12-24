package com.api.filters;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.http.Header;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.concurrent.TimeUnit;

public class SensitiveDataFilter implements Filter {
private static final Logger LOGGER = LogManager.getLogger(SensitiveDataFilter.class);
    @Override
    public Response filter(FilterableRequestSpecification requestSpec, FilterableResponseSpecification responseSpec, FilterContext ctx) {
        LOGGER.info("********* REQUEST DETAILS *********");
        LOGGER.info("BASE URI: {}",requestSpec.getURI());
        LOGGER.info("HTTP METHOD: {}", requestSpec.getMethod());
        //Header for the Request section
        redactHeader(requestSpec);

        redactPayload(requestSpec);
        Response response = ctx.next(requestSpec, responseSpec);
        LOGGER.info("********* RESPONSE DETAILS *********");
        LOGGER.info("STATUS: {}",response.getStatusLine());
        LOGGER.info("RESPONSE TIME ms: {}", response.timeIn(TimeUnit.MILLISECONDS));
        LOGGER.info("RESPONSE HEADERS: \n {}",response.getHeaders());

        redactResponseBody(response);
        return response;
    }

    private void redactHeader(FilterableRequestSpecification requestSpec) {
        List<Header> headerList = requestSpec.getHeaders().asList();
        for (Header h :headerList) {
            if (h.getName().equalsIgnoreCase("Authorization")) {
                LOGGER.info("HEADER {} : {}", h.getName(), "\"[REDACTED]\"");
            }
            else {
                LOGGER.info("HEADER {} : {}", h.getName(), h.getValue());
            }
        }
    }

    private void redactResponseBody(Response response) {
        String responseBody = response.asPrettyString();
        responseBody = responseBody.replaceAll("\"token\"\s*:\s*\"[^\"]+\"","\"token\": \"[RADACTED]\"");
        LOGGER.info("Response Body : \n {}", responseBody);
    }

    //Create method which is going to REDACT/Hide the password from the Request Payload
    public void redactPayload(FilterableRequestSpecification requestSpec) {
        if (requestSpec.getBody() != null) {
            // Only for POST,PUT,DEL Payload --> Body
            String requestPayload = requestSpec.getBody().toString();   //print the request body in string format
            requestPayload = requestPayload.replaceAll("\"password\"\s*:\s*\"[^\"]+\"", "\"password\": \"[RADACTED]\"");
            LOGGER.info("Request Payload : \n {}", requestPayload);
        }
    }
}
