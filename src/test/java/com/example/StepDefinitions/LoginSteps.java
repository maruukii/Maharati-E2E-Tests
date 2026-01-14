package com.example.StepDefinitions;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.aventstack.extentreports.Status;
import com.example.Base.TestBase;
import com.example.Pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps extends TestBase {

    private LoginPage loginPage;

    public LoginSteps() {
        this.loginPage = new LoginPage(getDriver(), getWait());
    }

    @Given("the user is on the login page")
    public void userIsOnLoginPage() {
        try {
            loginPage.openLoginPage("http://localhost:5173/login");
            Hooks.extentTest.log(Status.PASS, "The user is on the login page");
        } catch (Exception e) {
            Hooks.extentTest.log(Status.FAIL, "Failed to open login page");
            Hooks.extentTest.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }

    @When("the user enters a username as {string}")
    public void userEnteredUsername(String username) {
        try {
            loginPage.editUsername(username);
            Hooks.extentTest.log(Status.PASS, "The user enters a username");
        } catch (Exception e) {
            Hooks.extentTest.log(Status.FAIL, "Failed to enter a username");
            Hooks.extentTest.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }

    @And("the user enters a password as {string}")
    public void userEnteredPassword(String password) {
        try {
            loginPage.editPassword(password);
            Hooks.extentTest.log(Status.PASS, "The user enters a password");
        } catch (Exception e) {
            Hooks.extentTest.log(Status.FAIL, "Failed to enter a password");
            Hooks.extentTest.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }

    @And("clicks on the login button")
    public void userClickedLoginButton() {
        try {
            loginPage.clickLogin();
            Hooks.extentTest.log(Status.PASS, "The user clicks on the login button");

        } catch (Exception e) {
            Hooks.extentTest.log(Status.FAIL, "Failed to click on the login button");
            Hooks.extentTest.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }

    @Then("the user should see a successful login message")
    public void userShouldBeLoggedIn() {
        try {
            String result = loginPage.getResult();
            assertTrue(result.contains("Welcome to Maharati"),"Expected success message not found");
            Hooks.extentTest.log(Status.PASS, "The user logged in");

        } catch (Throwable t) {
            Hooks.extentTest.log(Status.FAIL, "Failed to login");
            Hooks.extentTest.log(Status.FAIL, t.getMessage());
            throw t;
        }
    }

    @Then("the user should see a login failure message")
    public void errorLogin() {
        try {
            String result = loginPage.getError();
            assertTrue(result.contains("Incorrect User credentials"));
            Hooks.extentTest.log(Status.PASS, "Error message appeared");

        } catch (Throwable t) {
            Hooks.extentTest.log(Status.FAIL, "Failed to show error message");
            Hooks.extentTest.log(Status.FAIL, t.getMessage());
            throw t;
        }
    }

}
