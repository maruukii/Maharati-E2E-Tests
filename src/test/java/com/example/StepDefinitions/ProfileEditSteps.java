package com.example.StepDefinitions;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import com.aventstack.extentreports.Status;
import com.example.Base.TestBase;
import com.example.Pages.ProfileEditPage;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ProfileEditSteps extends TestBase {
    private ProfileEditPage profileEditPage;
    public ProfileEditSteps() {
        this.profileEditPage = new ProfileEditPage(getDriver(), getWait());
    }

    @When("the user is on the Profile Edit page")
    public void userIsOnProfileEditPage() {
        try {
            profileEditPage.openProfileEditPage("http://localhost:5173/user-profile");
            Hooks.extentTest.log(Status.PASS, "The user is on the profile edit page");
        } catch (Exception e) {
            Hooks.extentTest.log(Status.FAIL, "Failed to open profile edit page");
            Hooks.extentTest.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }
    @And("the user edits the first name as {string}")
    public void editFirstName(String firstname) {
        try {
            profileEditPage.editFirstname(firstname);
            Hooks.extentTest.log(Status.PASS, "The user edits the first name");

        } catch (Exception e) {
            Hooks.extentTest.log(Status.FAIL, "Failed to edit the first name");
            Hooks.extentTest.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }
   
    @And("the user edits the last name as {string}")
    public void editLastName(String lastname) {
        try {
            profileEditPage.editLastname(lastname);
            Hooks.extentTest.log(Status.PASS, "The user edits the last name");
        } catch (Exception e) {
            Hooks.extentTest.log(Status.FAIL, "Failed to edit the last name");
            Hooks.extentTest.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }

    @And("the user edits the phone number as {string}")
    public void editPhoneNumber(String phonenumber) {
        try {
            profileEditPage.editPhonenumber(phonenumber);
            Hooks.extentTest.log(Status.PASS, "The user edits the phone number");
        } catch (Exception e) {
            Hooks.extentTest.log(Status.FAIL, "Failed to edit the phone number");
            Hooks.extentTest.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }
    @And("the user selects the gender as {string}")
    public void selectGender(String gender) {
        try {
            profileEditPage.selectGender(gender);
            Hooks.extentTest.log(Status.PASS, "The user selects the gender");
        } catch (Exception e) {
            Hooks.extentTest.log(Status.FAIL, "Failed to select the gender");
            Hooks.extentTest.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }
    @And("the users should see the profile picture changes as {string} photo")
    public void changedPhoto(String gender) {
        try {
            profileEditPage.changedPhoto(gender);
            Hooks.extentTest.log(Status.PASS, "The user photo changes to the specified gender");

        } catch (Throwable t) {
            Hooks.extentTest.log(Status.FAIL, "Failed to change photo to the specified gender");
            Hooks.extentTest.log(Status.FAIL, t.getMessage());
            throw t;
        }
    }
    @And("the user edits the email as {string}")
    public void editEmail(String email) {
        try {
            profileEditPage.editEmail(email);
            Hooks.extentTest.log(Status.PASS, "The user edits the email");
        } catch (Exception e) {
            Hooks.extentTest.log(Status.FAIL, "Failed to edit the email");
            Hooks.extentTest.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }
    @And("the user clicks on the save profile button")
    public void userClickedSaveButton() {
        try {
            profileEditPage.saveProfile();
            Hooks.extentTest.log(Status.PASS, "the user clicks on the save profile button");

        } catch (Exception e) {
            Hooks.extentTest.log(Status.FAIL, "Failed to click on the save profile button");
            Hooks.extentTest.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }

    @Then("the user should see a successful profile edit toast")
    public void profileShouldBeSaved() {
        try {
            String result = profileEditPage.getResult();
            assertTrue(result.contains("Profile changes saved!"),"Expected success toast not found");
            Hooks.extentTest.log(Status.PASS, "The profile is updated successfully");

        } catch (Throwable t) {
            Hooks.extentTest.log(Status.FAIL, "Failed to update profile");
            Hooks.extentTest.log(Status.FAIL, t.getMessage());
            throw t;
        }
    }
    @Then("the user should see some error messages")
    public void errorInFormValidation() {
        try {
            List<String> result = profileEditPage.getErrors();
            assertTrue(result!=null,"Expected error messages not found");
            boolean num=false; 
            if (result!=null) {
                num = result.size()>1; 
            }
            Hooks.extentTest.log(Status.PASS, "Error message"+(num == true ? "s" : "")+ " appeared: "+result);

        } catch (Throwable t) {
            Hooks.extentTest.log(Status.FAIL, "Failed to show error messages");
            Hooks.extentTest.log(Status.FAIL, t.getMessage());
            throw t;
        }
    }
}
