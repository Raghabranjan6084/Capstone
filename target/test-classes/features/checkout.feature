Feature: Checkout flow

  Background:
    Given user is on login page
    And user logs in with username "standard_user" and password "secret_sauce"
    And user should be on inventory page
    And user adds product "Sauce Labs Backpack" to cart
    And user opens cart
    And user clicks Checkout

  @smoke @sanity
  Scenario: Checkout with valid details
    When user enters checkout details first name "Raghab" last name "Ranjan" postal code "800001"
    Then page URL should contain "checkout-step-two.html"

  @regression
  Scenario: Missing first name
    When user enters checkout details first name "" last name "Ranjan" postal code "800001"
    Then checkout error should contain "First Name is required"

  @regression
  Scenario: Missing last name
    When user enters checkout details first name "Raghab" last name "" postal code "800001"
    Then checkout error should contain "Last Name is required"

  @regression
  Scenario: Missing postal code
    When user enters checkout details first name "Raghab" last name "Ranjan" postal code ""
    Then checkout error should contain "Postal Code is required"

  @sanity
  Scenario: Cancel returns to cart
    When user clicks Cancel on checkout
    Then page URL should contain "cart.html"

  @regression
  Scenario: Overview page visible
    When user enters checkout details first name "Raghab" last name "Ranjan" postal code "800001"
    Then page header should be "Checkout: Overview"

  @sanity
  Scenario: Finish completes order
    When user enters checkout details first name "Raghab" last name "Ranjan" postal code "800001"
    And user clicks Finish
    Then page URL should contain "checkout-complete.html"

  @sanity
  Scenario: Success message after order
    When user enters checkout details first name "Raghab" last name "Ranjan" postal code "800001"
    And user clicks Finish
    Then success banner text should be "Thank you for your order!"

  @regression
  Scenario: Back to products after success
    When user enters checkout details first name "Raghab" last name "Ranjan" postal code "800001"
    And user clicks Finish
    And user clicks Back Home
    Then page URL should contain "inventory.html"
