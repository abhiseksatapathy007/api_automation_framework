package com.api.framework.examples;

import org.aeonbits.owner.ConfigFactory;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.api.framework.config.Environment;
import com.api.framework.util.APIUtility;
import com.api.framework.util.AuthHelper;
import com.api.framework.util.BaseTest;
import com.api.framework.util.ReportUtils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

/**
 * Sample test class demonstrating how to use the API automation framework
 */
public class SampleAPITest extends BaseTest {
    
    private Environment env;
    private AuthHelper authHelper;
    
    @BeforeClass
    public void setup() {
        env = ConfigFactory.create(Environment.class);
        authHelper = new AuthHelper();
        RestAssured.baseURI = env.baseUrl();
        test = extent.createTest("Sample API Test");
        extenttest.set(test);
    }
    
    @Test
    public void testGetRequest() {
        RequestSpecification request = RestAssured.given();
        
        // Apply authentication
        request = authHelper.authenticate(request);
        
        // Execute request
        Response response = APIUtility.executeGetRequestAndLogCurl(request, test);
        
        // Verify response
        response.then().statusCode(200);
        
        // Log response
        ReportUtils.logResponse(test, response.getBody().asString(), true);
    }
    
    @Test
    public void testPostRequest() {
        String requestBody = "{\"key\":\"value\"}";
        
        RequestSpecification request = RestAssured.given()
            .header("Content-Type", "application/json")
            .body(requestBody);
        
        // Apply authentication
        request = authHelper.authenticate(request);
        
        // Execute request
        Response response = APIUtility.executeRequestAndLogCurl(
            APIUtility.POST, request, test);
        
        // Verify response
        response.then().statusCode(201);
        
        // Log response
        ReportUtils.logResponse(test, response.getBody().asString(), true);
    }
}

