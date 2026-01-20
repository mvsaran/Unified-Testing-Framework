package com.tests.api;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.framework.api.ApiClient;
import com.framework.reporting.ExtentReportManager;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

/**
 * API Test Suite demonstrating RestAssured integration
 */
public class UserApiTest {
    private ApiClient apiClient;
    private ExtentTest extentTest;

    @BeforeMethod
    public void setUp() {
        apiClient = new ApiClient();
    }

    @Test(description = "Verify GET request to fetch all users")
    public void testGetAllUsers() {
        extentTest = ExtentReportManager.createTest("GET All Users", "Verify API returns user list");
        extentTest.log(Status.INFO, "Sending GET request to /users");

        Response response = apiClient.get("/users");

        extentTest.log(Status.INFO, "Response Code: " + response.getStatusCode());
        extentTest.log(Status.INFO, "Response Time: " + response.getTime() + "ms");

        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        Assert.assertTrue(response.getBody().jsonPath().getList("$").size() > 0,
                "Users list should not be empty");

        extentTest.log(Status.PASS, "GET request successful, received " +
                response.getBody().jsonPath().getList("$").size() + " users");
    }

    @Test(description = "Verify POST request to create a new user")
    public void testCreateUser() {
        extentTest = ExtentReportManager.createTest("POST Create User", "Verify user creation via API");
        extentTest.log(Status.INFO, "Preparing request body");

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("name", "Test User");
        requestBody.put("username", "testuser");
        requestBody.put("email", "testuser@example.com");

        extentTest.log(Status.INFO, "Sending POST request to /users");
        Response response = apiClient.withBody(requestBody).post("/users");

        extentTest.log(Status.INFO, "Response Code: " + response.getStatusCode());
        extentTest.log(Status.INFO, "Response Body: " + response.getBody().asString());

        Assert.assertEquals(response.getStatusCode(), 201, "Status code should be 201");
        Assert.assertEquals(response.jsonPath().getString("name"), "Test User",
                "Created user name should match");

        extentTest.log(Status.PASS, "User created successfully with ID: " +
                response.jsonPath().getString("id"));
    }

    @Test(description = "Verify GET request for a specific user")
    public void testGetUserById() {
        extentTest = ExtentReportManager.createTest("GET User By ID", "Verify fetching specific user");
        extentTest.log(Status.INFO, "Sending GET request to /users/1");

        Response response = apiClient.get("/users/1");

        extentTest.log(Status.INFO, "Response Code: " + response.getStatusCode());
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        Assert.assertNotNull(response.jsonPath().getString("name"), "User name should not be null");
        Assert.assertEquals(response.jsonPath().getInt("id"), 1, "User ID should be 1");

        extentTest.log(Status.PASS, "Successfully fetched user: " +
                response.jsonPath().getString("name"));
    }

    @AfterSuite
    public void afterSuite() {
        ExtentReportManager.flush();
    }
}
