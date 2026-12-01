package com.api.tests;

import com.api.constant.Role;
import com.api.request.model.*;
import com.api.response.model.*;
import com.api.request.model.CreateJobPayload;
import com.api.request.model.Customer;
import com.api.utils.FakerDataGenerator;
import com.database.dao.CustomerAddressDao;
import com.database.dao.CustomerDao;
import com.database.model.CustomerAddressDBModel;
import com.database.model.CustomerDBModel;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.sql.SQLException;

import static com.api.utils.SpecUtil.requestSpecWithAuth;
import static com.api.utils.SpecUtil.responseSpec_OK;
import static io.restassured.RestAssured.given;

public class CreateJobAPITestwithFakerData {

    private CreateJobPayload createJobPayload;

    @BeforeMethod(description = "Creating create job api request payload")
    public void setup() {

        createJobPayload = FakerDataGenerator.generateFakeCreateJobData();
    }

    @Test(description = "Verify if the create job api is able to create inwarranty job", groups = {"api", "smoke", "regression"})
    public void createJobAPITest() throws SQLException {
        int customerId =given()
                .spec(requestSpecWithAuth(Role.FD, createJobPayload))
                .when()
                .post("/job/create")
                .then()
                .spec(responseSpec_OK())
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/CreateJobAPIResponseSchema.json"))
                .body("message", Matchers.equalTo("Job created successfully. "))
                .body("data.mst_service_location_id", Matchers.equalTo(1))
                .body("data.job_number", Matchers.startsWith("JOB_"))
                .extract()
                .body().jsonPath().getInt("data.tr_customer_id");

        Customer expectedCustomerData = createJobPayload.getCustomer();
        CustomerDBModel actualCustomerDataInDB = CustomerDao.getCustomerInfo(customerId);
        Assert.assertEquals(actualCustomerDataInDB.getFirst_name(), expectedCustomerData.getFirst_name());
        Assert.assertEquals(actualCustomerDataInDB.getLast_name(), expectedCustomerData.getLast_name());
        Assert.assertEquals(actualCustomerDataInDB.getMobile_number(), expectedCustomerData.getMobile_number());
        Assert.assertEquals(actualCustomerDataInDB.getMobile_number_alt(), expectedCustomerData.getMobile_number_alt());
        Assert.assertEquals(actualCustomerDataInDB.getEmail_id(), expectedCustomerData.getEmail_id());
        Assert.assertEquals(actualCustomerDataInDB.getEmail_id_alt(), expectedCustomerData.getEmail_id_alt());

        CustomerAddressDBModel customerAddressFromDB = CustomerAddressDao.getCustomerAddressData(actualCustomerDataInDB.getTr_customer_address_id());
        Assert.assertEquals(customerAddressFromDB.getFlat_number(),createJobPayload.getCustomer_address().getFlat_number());
        Assert.assertEquals(customerAddressFromDB.getApartment_name(),createJobPayload.getCustomer_address().getApartment_name());
        Assert.assertEquals(customerAddressFromDB.getArea(),createJobPayload.getCustomer_address().getArea());
        Assert.assertEquals(customerAddressFromDB.getLandmark(),createJobPayload.getCustomer_address().getLandmark());
        Assert.assertEquals(customerAddressFromDB.getState(),createJobPayload.getCustomer_address().getState());
        Assert.assertEquals(customerAddressFromDB.getStreet_name(),createJobPayload.getCustomer_address().getStreet_name());
        Assert.assertEquals(customerAddressFromDB.getCountry(),createJobPayload.getCustomer_address().getCountry());
        Assert.assertEquals(customerAddressFromDB.getPincode(),createJobPayload.getCustomer_address().getPincode());
    }
}
