Feature: Cart

  Scenario: Verify product in cart
    Given user logs in with valid credentials
    When user adds a product to the cart
    And user opens the cart
    Then the product should be displayed