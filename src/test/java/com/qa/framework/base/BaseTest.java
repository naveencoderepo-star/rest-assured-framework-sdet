package com.qa.framework.base;

import com.qa.framework.config.ConfigManager;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class BaseTest {

    @BeforeSuite
    public void setup() {
        // This wakes up our Singleton ConfigManager and loads the .properties files
        // before any of your actual API tests start running.
        ConfigManager.getInstance();
        System.out.println("Test Suite Setup: Configuration Loaded.");
    }

    @AfterSuite
    public void teardown() {
        // In Step 16, we will put the code here to generate your final HTML test report!
        System.out.println("Test Suite Teardown Complete.");
    }
}