package com.qa.framework.tests;

import com.qa.framework.base.BaseTest;
import org.apache.logging.log4j.core.util.JsonUtils;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class BeforeTestDemoTest extends BaseTest {

    @BeforeTest
    public void setUpDataModule() {

        System.out.println("Payment Module: Setting up data for payment module");

    }

    @Test
    public void addToCart() {
        System.out.println("Payment Module: Adding items to cart");
    }

    @Test
    public void makePayment() {
        System.out.println("Payment Module: Making payment");
    }


}
