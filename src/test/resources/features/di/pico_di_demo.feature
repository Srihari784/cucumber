Feature: Dependency Injection with PicoContainer on The Internet app
 
  Scenario: Share scenario context across step classes using JS Prompt
    Given I open the JavaScript Alerts page
    When I enter "Mohan" in the JS Prompt and accept it
    Then I should see the same text in the result message