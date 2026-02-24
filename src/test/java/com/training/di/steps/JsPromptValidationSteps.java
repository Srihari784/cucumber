package com.training.di.steps;


import com.training.di.context.ContextKeys;
import com.training.di.context.TestContext;
import com.training.di.pages.JsAlertsPage;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class JsPromptValidationSteps {

    private final TestContext testContext;
    private final JsAlertsPage jsAlertsPage;

    public JsPromptValidationSteps(TestContext testContext) {
        this.testContext = testContext;
        this.jsAlertsPage = testContext.getPageObjectManager().getJsAlertsPage();
    }

    @Then("I should see the same text in the result message")
    public void i_should_see_the_same_text_in_the_result_message() {
        // Get the value stored earlier by the action step(s)
        Object value = testContext.getScenarioContext().get(ContextKeys.PROMPT_INPUT_TEXT);

        // Fail fast if the context wasn't set (prevents NPE + gives a clear reason)
        Assert.assertNotNull(
                value,
                "ScenarioContext does not contain a value for key '" + ContextKeys.PROMPT_INPUT_TEXT +
                "'. Make sure the step that sets the prompt text ran before this assertion."
        );

        String enteredText = value.toString();

        // Expected result shown on the page after accepting the JS prompt
        String expectedResult = "You entered: " + enteredText;

        // Actual result from the page
        String actualResult = jsAlertsPage.getResultText();

        // Validate
        Assert.assertEquals(
                actualResult,
                expectedResult,
                "Prompt result message does not match the text stored in ScenarioContext."
        );
    }
}