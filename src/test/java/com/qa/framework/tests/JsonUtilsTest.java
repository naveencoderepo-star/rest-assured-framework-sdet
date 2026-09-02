package com.qa.framework.tests;

import com.qa.framework.dto.LoginRequestDTO;
import com.qa.framework.utils.JsonUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class JsonUtilsTest {

    @Test
    public void verifyJsonFileReading() {

        List<LoginRequestDTO> loginData =
                JsonUtils.readJsonFile(
                        "testdata/static/login-data.json",
                        LoginRequestDTO.class
                );

        System.out.println("Number of test data records: " + loginData.size());

        for (LoginRequestDTO login : loginData) {
            System.out.println("Email: " + login.getUserEmail());
            System.out.println("Password: " + login.getUserPassword());
        }

        Assert.assertFalse(loginData.isEmpty(),
                "Login test data should not be empty");

        Assert.assertNotNull(loginData.get(0).getUserEmail(),
                "User email should not be null");

        Assert.assertNotNull(loginData.get(0).getUserPassword(),
                "User password should not be null");
    }
}