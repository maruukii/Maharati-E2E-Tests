package com.example.Pages;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProfileEditPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;

    public ProfileEditPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        this.js = (JavascriptExecutor) driver;

    }

    public void openProfileEditPage(String URL) {
        driver.get(URL);
    }

    public void editFirstname(String input) {
        if (!input.equals("")) {

            WebElement firstname = wait
                    .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[name='firstname']")));
            firstname.click();
            js.executeScript("arguments[0].value = '';", firstname);
            firstname.sendKeys(input);
        }
    }

    public void editLastname(String input) {
        if (!input.equals("")) {

            WebElement lastname = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("lastname")));
            lastname.click();
            js.executeScript("arguments[0].value = '';", lastname);
            lastname.sendKeys(input);
        }
    }

    public void editPhonenumber(String input) {
        if (!input.equals("")) {

            WebElement phonenumber = wait
                    .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[name='phonenumber']")));
            phonenumber.click();
            js.executeScript("arguments[0].value = '';", phonenumber);
            phonenumber.sendKeys(input);
        }
    }

    public void selectGender(String input) {
        if (!input.equals("")) {
            WebElement gender = wait
                    .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("select[name='Gender']")));
            Select select = new Select(gender);
            select.selectByVisibleText(input.substring(0, 1).toUpperCase() + input.substring(1));
        }
    }

    public void changedPhoto(String input) {
        if (!input.equals("")) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("img[src='/src/assets/images/users/" + input.toLowerCase() + ".jpg']")));
        }

    }

    public void editEmail(String input) {
        if (!input.equals("")) {

            WebElement email = wait
                    .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[name='email']")));
            email.click();
            js.executeScript("arguments[0].value = '';", email);
            email.sendKeys(input);
        }

    }

    public void saveProfile() {
        WebElement saveButton = wait
                .until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[class='btn btn-primary mt-3']")));
        saveButton.submit();
    }

    public String getResult() {
        WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("notistack-snackbar")));
        return result.getText();
    }

    public List<String> getErrors() {
        List<WebElement> errorElements = wait
                .until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.className("acceptance")));

        List<String> errorTexts = errorElements.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());

        return errorTexts;
    }
}
