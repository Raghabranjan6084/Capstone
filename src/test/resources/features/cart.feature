Feature: Cart behaviour

  Background:
    Given user is on login page
    And user logs in with username "standard_user" and password "secret_sauce"
    And user should be on inventory page

  @sanity
  Scenario: Cart badge increases after adding item
    When user adds product "Sauce Labs Backpack" to cart
    Then cart badge should show "1"

  @regression
  Scenario: Cart becomes empty after removing item
    When user adds product "Sauce Labs Backpack" to cart
    And user removes product "Sauce Labs Backpack" from inventory
    Then cart badge should not be visible

  @sanity
  Scenario: Navigate to cart page
    When user adds product "Sauce Labs Backpack" to cart
    And user opens cart
    Then page URL should contain "cart.html"

  @sanity
  Scenario: Product details visible in cart
    When user adds product "Sauce Labs Backpack" to cart
    And user opens cart
    Then cart should contain product "Sauce Labs Backpack"

  @sanity
  Scenario: Continue shopping navigates back
    When user adds product "Sauce Labs Backpack" to cart
    And user opens cart
    And user clicks Continue Shopping
    Then page URL should contain "inventory.html"

  @sanity
  Scenario: Checkout button navigates to step one
    When user adds product "Sauce Labs Backpack" to cart
    And user opens cart
    And user clicks Checkout
    Then page URL should contain "checkout-step-one.html"
