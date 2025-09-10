Feature: Login to Swag Labs

  @smoke @sanity
  Scenario: Successful login
    Given user is on login page
    When user logs in with username "standard_user" and password "secret_sauce"
    Then user should be on inventory page

  @sanity
  Scenario: Invalid login with wrong username
    Given user is on login page
    When user logs in with username "wrong_user" and password "secret_sauce"
    Then login error message should contain "Epic sadface"

  @sanity
  Scenario: Invalid login with wrong password
    Given user is on login page
    When user logs in with username "standard_user" and password "wrong_pass"
    Then login error message should contain "Epic sadface"

  @regression
  Scenario: Blank fields login
    Given user is on login page
    When user logs in with username "" and password ""
    Then login error message should contain "Epic sadface"

  @sanity
  Scenario: Locked out user
    Given user is on login page
    When user logs in with username "locked_out_user" and password "secret_sauce"
    Then login error message should contain "Epic sadface"

  @sanity
  Scenario: Performance glitch user
    Given user is on login page
    When user logs in with username "performance_glitch_user" and password "secret_sauce"
    Then user should be on inventory page

  @regression
  Scenario: Error disappears after retry
    Given user is on login page
    When user logs in with username "wrong_user" and password "wrong_pass"
    Then login error message should contain "Epic sadface"
    When user is on login page
    And user logs in with username "standard_user" and password "secret_sauce"
    Then user should be on inventory page

  @regression
  Scenario: Verify URL and Title after login
    Given user is on login page
    When user logs in with username "standard_user" and password "secret_sauce"
    Then page URL should contain "inventory.html"
    And page title should be "Swag Labs"
