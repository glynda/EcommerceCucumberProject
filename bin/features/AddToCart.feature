Feature: User Add to Cart
  Scenario: Verify User is able to Add to Cart
    Given user is on Essence Home Page
    When user click on the Add to Cart button
    And user click on the Checkout button
    Then user should be navigated to Checkout page