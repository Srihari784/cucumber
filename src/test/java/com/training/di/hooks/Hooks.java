package com.training.di.hooks;


import java.time.Duration;

import com.training.di.context.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Hooks {

    private final TestContext testContext;

    // PicoContainer injects shared TestContext here
    public Hooks(TestContext testContext) {
        this.testContext = testContext;
    }

    @Before
    public void setUp() {
        // Configure Chrome (e.g., add headless later, disable notifications, etc.)
        ChromeOptions options = new ChromeOptions();
        // Example: run headless if needed
        // options.addArguments("--headless=new", "--disable-gpu");

        // Selenium Manager (built-in since Selenium 4.6+) will manage ChromeDriver automatically
        WebDriver driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        // Store driver in shared TestContext
        testContext.setDriver(driver);
    }

    @After
    public void tearDown() {
        if (testContext == null) return;

        try {
            WebDriver driver = testContext.getDriver();
            if (driver != null) {
                driver.quit();
            }
        } catch (Exception ignored) {
            // Ignore cleanup errors
        } finally {
            // Clear per-scenario context data
            testContext.getScenarioContext().clear();
        }
    }
}