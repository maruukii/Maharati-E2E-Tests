package com.example.Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class logoutPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public logoutPage(WebDriver driver) {
        if (driver == null)
            throw new IllegalArgumentException("Driver cannot be null");
        this.driver = driver;
        this.wait = new WebDriverWait(this.driver, Duration.ofSeconds(10));
    }

    public void clickOnLogoutButton() {
        WebElement logoutBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".authentification")));
        logoutBtn.click();
    }

    public String getLogoutSuccessMessage() {
        WebElement successMsg = wait
                .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".authentification")));
        return successMsg.getText();
    }
}
