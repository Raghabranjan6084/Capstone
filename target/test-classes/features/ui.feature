Feature: Basic UI checks

  @smoke
  Scenario: Login page UI elements visible
    Given user is on login page
    Then element "login_logo" should be visible
    And element "user-name" should be visible
    And element "password" should be visible
    And element "login-button" should be visible

  @sanity
  Scenario: Footer links visible after login
    Given user is on login page
    When user logs in with username "standard_user" and password "secret_sauce"
    Then footer links "Twitter,Facebook,LinkedIn" should be visible

  @regression
  Scenario: Browser back after logout should not access app
    Given user is on login page
    When user logs in with username "standard_user" and password "secret_sauce"
    And user opens side menu
    And user clicks Logout
    And user presses browser back
    Then user should be on login page

  @regression
  Scenario: Page title and logo consistent across pages
    Given user is on login page
    When user logs in with username "standard_user" and password "secret_sauce"
    And user opens cart
    Then app logo text should be same across pages
    And page title should be same across pages
