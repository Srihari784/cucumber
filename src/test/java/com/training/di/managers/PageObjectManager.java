package com.training.di.managers;


import com.training.di.pages.JsAlertsPage;
import org.openqa.selenium.WebDriver;

public class PageObjectManager {

    private final WebDriver driver;

    private JsAlertsPage jsAlertsPage;

    public PageObjectManager(WebDriver driver) {
        this.driver = driver;
    }

    public JsAlertsPage getJsAlertsPage() {
        if (jsAlertsPage == null) {
            jsAlertsPage = new JsAlertsPage(driver);
        }
        return jsAlertsPage;
    }
}