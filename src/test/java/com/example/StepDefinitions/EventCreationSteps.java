package com.example.StepDefinitions;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import com.aventstack.extentreports.Status;
import com.example.Base.TestBase;
import com.example.Pages.EventCreationPage;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class EventCreationSteps extends TestBase {
    private EventCreationPage eventCreationPage;
    public EventCreationSteps() {
        this.eventCreationPage = new EventCreationPage(getDriver(), getWait());
    }

    @When("the user is on the Event Manager page")
    public void userIsOnEventManagerPage() {
        try {
            eventCreationPage.openEventManagerPage("http://localhost:5173/calendar");
            Hooks.extentTest.log(Status.PASS, "The user is on the event manager page");
        } catch (Exception e) {
            Hooks.extentTest.log(Status.FAIL, "Failed to open event manager page");
            Hooks.extentTest.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }
    @And("the user clicks on a specific data in the calendar as {string}")
    public void userClickedSpecificDate(String date) {
        try {
            eventCreationPage.clickSpecificDate(date);
            Hooks.extentTest.log(Status.PASS, "The user clicks on a specific date");

        } catch (Exception e) {
            Hooks.extentTest.log(Status.FAIL, "Failed to click on a specific date");
            Hooks.extentTest.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }
    @And("the user sees the event creation modal")
    public void viewCreationModal() {
        try {
            eventCreationPage.seeEventCreationModal();
            Hooks.extentTest.log(Status.PASS, "the user sees the event creation modal");
        } catch (Exception e) {
            Hooks.extentTest.log(Status.FAIL, "Failed to show the event creation modal");
            Hooks.extentTest.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }
    @And("the user enters the event title as {string}")
    public void userEnteredTitle(String title) {
        try {
            eventCreationPage.editTitle(title);
            Hooks.extentTest.log(Status.PASS, "The user enters a title");
        } catch (Exception e) {
            Hooks.extentTest.log(Status.FAIL, "Failed to enter a title");
            Hooks.extentTest.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }

    @And("the user enters the event description as {string}")
    public void userEnteredDescription(String description) {
        try {
            eventCreationPage.editDescription(description);
            Hooks.extentTest.log(Status.PASS, "The user enters a description");
        } catch (Exception e) {
            Hooks.extentTest.log(Status.FAIL, "Failed to enter a description");
            Hooks.extentTest.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }
    @And("the user selects the category as {string}")
    public void userSelectedCategory(String category) {
        try {
            eventCreationPage.selectCategory(category);
            Hooks.extentTest.log(Status.PASS, "The user selects a category");
        } catch (Exception e) {
            Hooks.extentTest.log(Status.FAIL, "Failed to select a category");
            Hooks.extentTest.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }
    @And("the user selects the event start time as {string}")
    public void userSelectedStartTime(String start) {
        try {
            eventCreationPage.selectStartTime(start);
            Hooks.extentTest.log(Status.PASS, "The user selects a startime");
        } catch (Exception e) {
            Hooks.extentTest.log(Status.FAIL, "Failed to select a startime");
            Hooks.extentTest.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }
    @And("the user selects the event end time as {string}")
    public void userSelectedEndTime(String end) {
        try {
            eventCreationPage.selectEndTime(end);
            Hooks.extentTest.log(Status.PASS, "The user selects an endtime");
        } catch (Exception e) {
            Hooks.extentTest.log(Status.FAIL, "Failed to select an endtime");
            Hooks.extentTest.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }
    @And("the user clicks on the create button")
    public void userClickedCreateButton() {
        try {
            eventCreationPage.createEvent();
            Hooks.extentTest.log(Status.PASS, "the user clicks on the create button");

        } catch (Exception e) {
            Hooks.extentTest.log(Status.FAIL, "Failed to click on the create button");
            Hooks.extentTest.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }

    @Then("the user should see a successful event creation toast")
    public void eventShouldBeCreated() {
        try {
            String result = eventCreationPage.getResult();
            assertTrue(result.contains("Event Added"),"Expected success toast not found");
            Hooks.extentTest.log(Status.PASS, "The event is added");

        } catch (Throwable t) {
            Hooks.extentTest.log(Status.FAIL, "Failed to add event");
            Hooks.extentTest.log(Status.FAIL, t.getMessage());
            throw t;
        }
    }
    @Then("the user should see error message")
    public void errorInFormValidation() {
        try {
            List<String> result = eventCreationPage.getErrors();
            assertTrue(result!=null,"Expected error message not found");
            boolean num=false; 
            if (result!=null) {
                num = result.size()>1; 
            }
            Hooks.extentTest.log(Status.PASS, "Error message"+(num == true ? "s" : "")+ " appeared: "+result);

        } catch (Throwable t) {
            Hooks.extentTest.log(Status.FAIL, "Failed to show error message");
            Hooks.extentTest.log(Status.FAIL, t.getMessage());
            throw t;
        }
    }
}
