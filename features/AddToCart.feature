Feature: User Add to Cart

  @SmokeTest
  Scenario: Verify User is able to Add to Cart
    Given user is on the Essense Add To Cart Page
    When user clicks the Checkout button
    Then user should be navigated to Checkout page