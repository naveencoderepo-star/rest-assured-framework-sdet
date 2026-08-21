package com.qa.framework.specs;

import com.qa.framework.config.ConfigManager;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class RequestSpecBuilder {

    public static RequestSpecification getBaseSpec() {

        return new io.restassured.builder.RequestSpecBuilder()

                .setBaseUri(ConfigManager.getInstance().getBaseUrl())
                .setContentType(ContentType.JSON)
                .build();
    }
}