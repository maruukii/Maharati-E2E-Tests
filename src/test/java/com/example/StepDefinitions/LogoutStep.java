package com.example.StepDefinitions;

import org.junit.jupiter.api.Assertions;

import com.aventstack.extentreports.Status;

import com.example.Base.TestBase;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import com.example.Pages.logoutPage;

public class LogoutStep {
     private logoutPage logoutPage;

    public LogoutStep() {
        this.logoutPage = new logoutPage(TestBase.getDriver());
    }
    @When("the user clicks the logout button")
    public void userClicksLogoutButton() {
        try {
            logoutPage.clickOnLogoutButton();
            Hooks.extentTest.log(Status.PASS, "clicks on the logout button");
        } catch (Exception e) {
            Hooks.extentTest.log(Status.FAIL, "Dailed to click on the logout button");
            Hooks.extentTest.log(Status.FAIL,e.getMessage());
     
        }
    }
    @Then("the user should see a successful logout message")
    public void userSeesSuccessfulLogoutMessage() {
        try {
            String successMessage = logoutPage.getLogoutSuccessMessage();
            Assertions.assertTrue(successMessage.contains("Login / Register"), 
                "Expected success logout message not found");
            Hooks.extentTest.log(Status.PASS, "The user sees a successful logout message: " + successMessage);
        } catch (Throwable t) {
            Hooks.extentTest.log(Status.FAIL, "The user should see a successful logout message");
            Hooks.extentTest.log(Status.FAIL, t.getMessage());
            throw t;
        }
    }
}
