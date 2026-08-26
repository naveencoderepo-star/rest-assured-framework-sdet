package com.qa.framework.services;

import com.qa.framework.constants.Endpoints;
import com.qa.framework.dto.LoginRequestDTO;
import com.qa.framework.specs.RequestSpecBuilder;
import io.restassured.response.Response;

// This static import lets you use given() directly
import static io.restassured.RestAssured.given;

public class AuthService {


    public Response loginApi(LoginRequestDTO payload) {

        return   given().spec(RequestSpecBuilder.getBaseSpec()).body(payload)
                .when()
                .post(Endpoints.LOGIN);
    }
}