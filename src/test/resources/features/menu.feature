Feature: Side menu actions

  Background:
    Given user is on login page
    And user logs in with username "standard_user" and password "secret_sauce"
    And user should be on inventory page

  @sanity
  Scenario: User can logout
    When user opens side menu
    And user clicks Logout
    Then user should be on login page

  @regression
  Scenario: About link redirects
    When user opens side menu
    And user clicks About
    Then current URL should contain "saucelabs.com"

  @sanity
  Scenario: Reset app state clears cart
    When user adds product "Sauce Labs Backpack" to cart
    And user opens side menu
    And user clicks Reset App State
    Then cart badge should not be visible

  @regression
  Scenario: All menu options visible
    When user opens side menu
    Then menu should show options "About,Logout,Reset App State"
