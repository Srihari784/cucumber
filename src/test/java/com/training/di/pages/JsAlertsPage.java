package com.training.di.pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class JsAlertsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Page URL (The Internet app)
    private static final String PAGE_URL = "https://the-internet.herokuapp.com/javascript_alerts";

    // Locators
    private final By jsPromptButton = By.xpath("//button[text()='Click for JS Prompt']");
    private final By resultMessage = By.id("result");

    public JsAlertsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Opens the JS Alerts page */
    public void open() {
        driver.get(PAGE_URL);
    }

    /** Clicks the "Click for JS Prompt" button */
    public void clickJsPromptButton() {
        wait.until(ExpectedConditions.elementToBeClickable(jsPromptButton)).click();
    }

    /** Enters text into the JS Prompt and accepts it */
    public void enterTextInPromptAndAccept(String text) {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(text);
        alert.accept();
    }

    /** Dismisses the JS Prompt (Cancel) */
    public void dismissPrompt() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.dismiss();
    }

    /** Reads the displayed result text */
    public String getResultText() {
        WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(resultMessage));
        return result.getText().trim();
    }

    /** Optional helper: returns the alert text if present, otherwise null */
    public String getAlertTextIfPresent() {
        try {
            return driver.switchTo().alert().getText();
        } catch (NoAlertPresentException e) {
            return null;
        }
    }
}