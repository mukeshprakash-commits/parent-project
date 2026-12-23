package com.example.ui;

import com.example.core.AppLogger;
import com.example.core.Config;
import com.example.core.DriverFactory;
import com.example.core.MockData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.logging.Logger;

public class LoginUiTest {

    private static final Logger LOG = AppLogger.get(LoginUiTest.class);

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.create(Config.browser());
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get(Config.uiBaseUrl() + "/login");
        LOG.info("Opened login page in " + Config.browser());
    }

    @Test(description = "Valid credentials show the secure area message")
    public void validLoginShowsSecureMessage() {
        login(MockData.VALID_USER, MockData.VALID_PASSWORD);
        String flash = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash"))).getText();
        Assert.assertTrue(flash.contains("You logged into a secure area!"), "Unexpected message: " + flash);
    }

    @Test(description = "Wrong password shows an error message")
    public void invalidPasswordShowsError() {
        login(MockData.VALID_USER, MockData.INVALID_PASSWORD);
        String flash = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash"))).getText();
        Assert.assertTrue(flash.contains("Your password is invalid!"), "Unexpected message: " + flash);
    }

    private void login(String user, String password) {
        driver.findElement(By.id("username")).sendKeys(user);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
