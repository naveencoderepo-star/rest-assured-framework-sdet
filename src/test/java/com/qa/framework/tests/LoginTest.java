package com.qa.framework.tests;

import com.qa.framework.base.BaseTest;
import com.qa.framework.config.ConfigManager;
import com.qa.framework.dto.LoginRequestDTO;
import com.qa.framework.services.AuthService;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

// Extends BaseTest to automatically trigger the @BeforeSuite configuration setup
public class LoginTest extends BaseTest {

    @Test
    public void testSuccessfulLogin() {

        // --- ARRANGE: Prepare the data ---
        // Fetching environment-specific credentials dynamically from the active properties file!
        LoginRequestDTO payload = LoginRequestDTO.builder()
                .userEmail(ConfigManager.getInstance().getUsername())
                .userPassword(ConfigManager.getInstance().getPassword())
                .build();

        // --- ACT: Perform the action ---
        // Call your "postman" service to deliver the payload
        AuthService authService = new AuthService();
        Response response = authService.login(payload);

        // Print the response to your console so you can see the token generated
        System.out.println("Response Body: \n" + response.getBody().asPrettyString());

        // --- ASSERT: Verify the result ---
        // Check if the API returned a 200 OK status
        Assert.assertEquals(response.getStatusCode(), 200, "The login API did not return a 200 status code!");
    }
}