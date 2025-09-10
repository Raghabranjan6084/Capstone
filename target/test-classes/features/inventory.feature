Feature: Inventory page interactions

  Background:
    Given user is on login page
    And user logs in with username "standard_user" and password "secret_sauce"
    And user should be on inventory page

  @smoke
  Scenario: Products displayed after login
    Then inventory should contain product "Sauce Labs Backpack"

  @sanity
  Scenario: Add single product to cart
    When user adds product "Sauce Labs Backpack" to cart
    Then product "Sauce Labs Backpack" should show Remove button

  @sanity
  Scenario: Add multiple products to cart
    When user adds product "Sauce Labs Backpack" to cart
    And user adds product "Sauce Labs Bike Light" to cart
    Then at least one product should show Remove button

  @sanity
  Scenario: Remove product from inventory list
    When user adds product "Sauce Labs Backpack" to cart
    And user removes product "Sauce Labs Backpack" from inventory
    Then product "Sauce Labs Backpack" should not show Remove button

  @regression
  Scenario: Sort products by Name A to Z
    When user sorts products by "Name (A to Z)"
    Then products should be sorted by "Name (A to Z)"

  @regression
  Scenario: Sort products by Name Z to A
    When user sorts products by "Name (Z to A)"
    Then products should be sorted by "Name (Z to A)"

  @regression
  Scenario: Sort products by Price low to high
    When user sorts products by "Price (low to high)"
    Then products should be sorted by "Price (low to high)"

  @regression
  Scenario: Sort products by Price high to low
    When user sorts products by "Price (high to low)"
    Then products should be sorted by "Price (high to low)"
