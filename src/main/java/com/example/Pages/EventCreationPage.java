package com.example.Pages;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EventCreationPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public EventCreationPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;

    }

    public void openEventManagerPage(String URL) {
        driver.get(URL);
    }

    public void clickSpecificDate(String input) {
        if (!input.equals("")) {
        
        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat outputFormat = new SimpleDateFormat("MMMM d, yyyy");
        String formattedDate="";
        try {
            Date date = inputFormat.parse(input);

            formattedDate = outputFormat.format(date);
        } catch (ParseException e) {
        }
        WebElement dateElement = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[aria-label='" + formattedDate + "']")));
        dateElement.click();
    }

    }
    public void seeEventCreationModal(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".modal-content")));
    }
    public void editTitle(String input) {
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[name='title']")));
        username.sendKeys(input);
    }
    public void editDescription(String input) {
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("textarea[name='description']")));
        username.sendKeys(input);
    }
    public void selectCategory(String input) {
        if (!input.equals("")) {        
        WebElement category = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("select[name='category']")));
        Select select = new Select(category);
        select.selectByVisibleText(input);}
    }

    public void selectStartTime(String input) {
        if (!input.equals("")) {
          
        String[] time = input.split(":");
        WebElement startTime = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[name='start']")));
        startTime.sendKeys(time[0], time[1], time[2]);}

    }
    public void selectEndTime(String input) {
        if (!input.equals("")) {

        String[] time = input.split(":");
        WebElement startTime = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[name='end']")));
        startTime.sendKeys(time[0], time[1], time[2]);}
    }
    public void createEvent() {
        WebElement createButton= wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[class='btn btn-success save-event']")));
        createButton.submit();    }
    public String getResult(){
        WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("notistack-snackbar")));
        return result.getText();
    }
    public List<String> getErrors(){
        List<WebElement> errorElements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.className("invalid-feedback")));

        List<String> errorTexts = errorElements.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());

        return errorTexts;
    }   
}
