package com.training.di.steps;

import com.training.di.context.ContextKeys;
import com.training.di.context.TestContext;
import com.training.di.pages.JsAlertsPage;
import io.cucumber.java.en.When;

public class JsPromptActionSteps {

    private final TestContext testContext;
    private final JsAlertsPage jsAlertsPage;

    public JsPromptActionSteps(TestContext testContext) {
        this.testContext = testContext;
        this.jsAlertsPage = testContext.getPageObjectManager().getJsAlertsPage();
    }

    @When("I enter {string} in the JS Prompt and accept it")
    public void i_enter_in_the_js_prompt_and_accept_it(String inputText) {

        // Store entered text in ScenarioContext
        // This value will be validated later by another step class
        testContext.getScenarioContext().set(ContextKeys.PROMPT_INPUT_TEXT, inputText);

        // Perform the UI interactions
        jsAlertsPage.clickJsPromptButton();
        jsAlertsPage.enterTextInPromptAndAccept(inputText);
    }
}