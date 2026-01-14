package com.example.StepDefinitions;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.example.Base.TestBase;
import com.example.ExtentReport.ExtentManager;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {
    private ExtentReports extent;
    protected static ExtentTest extentTest;

    @Before
    public void setUp(Scenario scenario) {
        TestBase.setup();
        extent = ExtentManager.getInstance();
        extentTest = extent.createTest(scenario.getName());
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                // Capture screenshot on failure and attach to Extent Report
                String screenshotPath = TestBase.captureScreenshot(scenario.getName());
                if (!screenshotPath.isEmpty()) {
                    extentTest.fail("Scenario Failed", 
                        MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
                } else {
                    extentTest.fail("Scenario Failed: Screenshot not captured");
                }
            } else {
                extentTest.pass("Scenario Passed");
            }
        } catch (Exception e) {
            extentTest.fail("Error in afterScenario: " + e.getMessage());
        } finally {
            extent.flush();
        }


        TestBase.teardown();
    }
}
