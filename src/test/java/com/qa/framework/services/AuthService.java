package com.qa.framework.services;

import com.qa.framework.constants.Endpoints;
import com.qa.framework.dto.LoginRequestDTO;
import com.qa.framework.specs.RequestSpecBuilder;
import io.restassured.response.Response;

// This static import lets you use given() directly
import static io.restassured.RestAssured.given;

public class AuthService {

    // This method takes your payload, hits the API, and returns the raw Response
    public Response loginApi(LoginRequestDTO payload) {

        return given()
                // 1. Attach the base URL and Headers we set up earlier
                .spec(RequestSpecBuilder.getBaseSpec())

                // 2. Attach the JSON body (Jackson automatically converts your DTO to JSON here!)
                .body(payload)

                // 3. Perform the POST action to the exact endpoint
                .when()

                .post(Endpoints.LOGIN);
    }
}