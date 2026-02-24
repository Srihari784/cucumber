package com.training.di.steps;


import com.training.di.context.TestContext;
import com.training.di.pages.JsAlertsPage;
import io.cucumber.java.en.Given;

public class NavigationSteps {

    private final JsAlertsPage jsAlertsPage;

    // PicoContainer injects the shared TestContext instance here
    public NavigationSteps(TestContext testContext) {
        this.jsAlertsPage = testContext.getPageObjectManager().getJsAlertsPage();
    }

    @Given("I open the JavaScript Alerts page")
    public void i_open_the_javascript_alerts_page() {
        jsAlertsPage.open();
    }
}