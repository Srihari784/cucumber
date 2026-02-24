package com.training.di.context;

import com.training.di.managers.PageObjectManager;
import org.openqa.selenium.WebDriver;

public class TestContext {

    private WebDriver driver;
    private final ScenarioContext scenarioContext;
    private PageObjectManager pageObjectManager;

    // PicoContainer will create this object automatically
    // and inject the SAME object into all step classes within one scenario.
    public TestContext() {
        this.scenarioContext = new ScenarioContext();
    }

    public WebDriver getDriver() {
        if (driver == null) {
            throw new IllegalStateException("WebDriver is not initialized. Ensure Hooks @Before sets it.");
        }
        return driver;
    }

    public void setDriver(WebDriver driver) {
        if (driver == null) {
            throw new IllegalArgumentException("WebDriver passed to setDriver() cannot be null.");
        }
        this.driver = driver;

        // Initialize PageObjectManager once the driver is ready
        this.pageObjectManager = new PageObjectManager(driver);
    }

    public ScenarioContext getScenarioContext() {
        return scenarioContext;
    }

    public PageObjectManager getPageObjectManager() {
        if (pageObjectManager == null) {
            throw new IllegalStateException(
                "PageObjectManager is not initialized. Was WebDriver set in Hooks @Before?"
            );
        }
        return pageObjectManager;
    }
}
