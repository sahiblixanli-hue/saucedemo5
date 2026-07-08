Feature: Checkout

  Scenario: Complete checkout information

    Given user logs in with valid credentials
    When user adds a product to the cart
    And user opens the cart
    And user clicks Checkout
    And user enters first name "John"
    And user enters last name "Doe"
    And user enters zip code "12345"
    And user clicks Continue
    Then user should be on the Checkout Overview page