package com.api.tests;

import com.api.constant.Role;
import com.api.request.model.*;
import com.api.response.model.*;
import com.api.services.JobService;
import com.database.dao.CustomerAddressDao;
import com.database.dao.CustomerDao;
import com.database.dao.CustomerProductDao;
import com.database.dao.MapJobProblemDao;
import com.database.dao.JobHeadDao;
import com.database.model.*;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static com.api.utils.SpecUtil.requestSpecWithAuth;
import static com.api.utils.SpecUtil.responseSpec_OK;
import static io.restassured.RestAssured.given;
@Listeners(com.listeners.APITestListener.class)
public class CreateJobAPIwithDBvalidationTest {

    private CreateJobPayload createJobPayload;
    private Customer customer;
    private CustomerAddress customerAddress;
    private CustomerProduct customerProduct;
    private JobService jobService;

    @BeforeMethod(description = "Creating create job api request payload and instantiating the JobService")
    public void setup() {
        customer = new Customer("Vishal", "Ingawale", "9665431543", "", "vishal96ingawale@gmail.com", "");
        customerAddress = new CustomerAddress("F:5", "Moraya Krupa", "Sudarshan Nagar", "Chinchwad", "Pune", "411033", "India", "Maharashtra");
        customerProduct = new CustomerProduct("2025-11-24T18:30:00.000Z", "15991432448555", "15991432448555", "15991432448555", "2025-11-24T18:30:00.000Z", 1, 1);
        Problems problems = new Problems(1, "Battery Issue");
        List<Problems> problemList = new ArrayList<Problems>();
        problemList.add(problems);
        createJobPayload = new CreateJobPayload(1, 2, 1, 1, customer, customerAddress, customerProduct, problemList);
        jobService = new JobService();
    }

    @Test(description = "Verify if the create job api is able to create inwarranty job", groups = {"api", "smoke", "regression"})
    public void createJobAPITest() throws SQLException {
        Response response = jobService.createJob(Role.FD,createJobPayload)
                .then()
                .spec(responseSpec_OK())
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/CreateJobAPIResponseSchema.json"))
                .body("message", Matchers.equalTo("Job created successfully. "))
                .body("data.mst_service_location_id", Matchers.equalTo(1))
                .body("data.job_number", Matchers.startsWith("JOB_"))
                .extract().response();
        System.out.println("-------------------------------------------------------------------");
        System.out.println();
        int customerId = response.then().extract().body().jsonPath().getInt("data.tr_customer_id");

        CustomerDBModel customerDataFromDB = CustomerDao.getCustomerInfo(customerId);
        System.out.println(customerDataFromDB);

        Assert.assertEquals(customer.getFirst_name(), customerDataFromDB.getFirst_name());
        Assert.assertEquals(customer.getLast_name(), customerDataFromDB.getLast_name());
        Assert.assertEquals(customer.getMobile_number(), customerDataFromDB.getMobile_number());
        Assert.assertEquals(customer.getMobile_number_alt(), customerDataFromDB.getMobile_number_alt());
        Assert.assertEquals(customer.getEmail_id(), customerDataFromDB.getEmail_id());
        Assert.assertEquals(customer.getEmail_id_alt(), customerDataFromDB.getEmail_id_alt());
        System.out.println("--------------------------------------------------------------------------------");

        CustomerAddressDBModel customerAddressFromDB = CustomerAddressDao.getCustomerAddressData(customerDataFromDB.getTr_customer_address_id());
        Assert.assertEquals(customerAddressFromDB.getFlat_number(),customerAddress.getFlat_number());
        Assert.assertEquals(customerAddressFromDB.getApartment_name(),customerAddress.getApartment_name());
        Assert.assertEquals(customerAddressFromDB.getArea(),customerAddress.getArea());
        Assert.assertEquals(customerAddressFromDB.getLandmark(),customerAddress.getLandmark());
        Assert.assertEquals(customerAddressFromDB.getState(),customerAddress.getState());
        Assert.assertEquals(customerAddressFromDB.getStreet_name(),customerAddress.getStreet_name());
        Assert.assertEquals(customerAddressFromDB.getCountry(),customerAddress.getCountry());
        Assert.assertEquals(customerAddressFromDB.getPincode(),customerAddress.getPincode());

        int productId = response.then().extract().body().jsonPath().getInt("data.tr_customer_product_id");
        CustomerProductDBModel customerProductDBData = CustomerProductDao.getProductInfoFromDB(productId);
        Assert.assertEquals(customerProductDBData.getImei1(), customerProduct.getImei1());
        Assert.assertEquals(customerProductDBData.getImei2(), customerProduct.getImei2());
        Assert.assertEquals(customerProductDBData.getSerial_number(), customerProduct.getSerial_number());
        Assert.assertEquals(customerProductDBData.getDop(), customerProduct.getDop().substring(0, 10));
        Assert.assertEquals(customerProductDBData.getPopurl(), customerProduct.getPopurl());
        Assert.assertEquals(customerProductDBData.getMst_model_id(), customerProduct.getMst_model_id());

        JobHeadModel jobHeadDataFromDB = JobHeadDao.getDataFromJobHead(customerId);
        Assert.assertEquals(jobHeadDataFromDB.getMst_oem_id(),createJobPayload.getMst_oem_id());
        Assert.assertEquals(jobHeadDataFromDB.getMst_service_location_id(),createJobPayload.getMst_service_location_id());
        Assert.assertEquals(jobHeadDataFromDB.getMst_warrenty_status_id(),createJobPayload.getMst_warrenty_status_id());
        Assert.assertEquals(jobHeadDataFromDB.getMst_platform_id(),createJobPayload.getMst_platform_id());

        int tr_job_head_id = response.then().extract().body().jsonPath().getInt("data.id");
        MapJobProblemModel jobDataFromDB = MapJobProblemDao.getProblemDetails(tr_job_head_id);
        Assert.assertEquals(jobDataFromDB.getMst_problem_id(), createJobPayload.getProblems().get(0).getId());
        Assert.assertEquals(jobDataFromDB.getRemark(), createJobPayload.getProblems().get(0).getRemark());

    }
}
