package com.example.Base;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestBase {
    private static WebDriver driver;
    private static WebDriverWait wait;

    public static WebDriver getDriver() {
        return driver;
    }

    public static WebDriverWait getWait() {
        return wait;
    }

    public static void setup() {
        if (driver == null) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            driver.manage().window().maximize();   
        }
    }

    public static void teardown() {
        if (driver != null) {
            driver.quit();
            driver = null; 
        }
    }
    public static String captureScreenshot(String scenarioName) {
        File screenshotDir = new File("target/screenshots/");
        if (!screenshotDir.exists()) {
            screenshotDir.mkdirs();
        }
        
        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;

        byte[] screenshotBytes = takesScreenshot.getScreenshotAs(OutputType.BYTES);

        String timestamp = new SimpleDateFormat("yyyyMMdd-HHmmss").format(new Date());

        String fileName = scenarioName + "-" + timestamp + ".png";
        File screenshotFile = new File(screenshotDir, fileName);

        try (FileOutputStream fos = new FileOutputStream(screenshotFile)) {
            fos.write(screenshotBytes);
            fos.flush();
            System.out.println("Capture d'écran enregistrée à : " + screenshotFile.getAbsolutePath());
            return screenshotFile.getAbsolutePath();
        } catch (IOException e) {
            System.err.println("Erreur lors de l'écriture du fichier : " + e.getMessage());
            return "";
        }
    }
}
