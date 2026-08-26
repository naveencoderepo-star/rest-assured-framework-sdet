package com.qa.framework.tests;

import com.qa.framework.base.BaseTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BeforeMethodDemotTest extends BaseTest {


    @BeforeMethod
    public void setups() {

        System.out.println("BeforeMethod: Setting up data for each test method");
    }

    @Test
    public void methodOne() {
        System.out.println("Test Method One: Executing test method one");
    }

    @Test
    public void methodTwo() {
        System.out.println("Test Method Two: Executing test method two");
    }

}
