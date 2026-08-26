package com.qa.framework.tests;

import com.qa.framework.base.BaseTest;
import com.qa.framework.services.AuthService;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class BeforeClassDemoTest extends BaseTest {

    private AuthService authService;


    @BeforeClass
    public void initializeAuthService() {

        authService = new AuthService();
        System.out.println("BeforeClass: AuthService object created ONCE for this file.");
    }


    @Test
    public void testingUserAuthServiceOne() {

        System.out.println("Test 1: Using AuthService object to perform login." + authService);

    }


    @Test
    public void testingUserAuthServiceTwo() {

        System.out.println("Test 2: Using AuthService object to perform login." + authService);

    }

}
