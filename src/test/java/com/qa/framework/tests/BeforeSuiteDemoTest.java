package com.qa.framework.tests;

import com.qa.framework.base.BaseTest;
import org.testng.annotations.Test;

public class BeforeSuiteDemoTest extends BaseTest {


    @Test
    public static void firstTest() {

        System.out.println("First test is loaded");
    }

    @Test
    public static void secondTest() {
        System.out.println("Second test is loaded");
    }

}
