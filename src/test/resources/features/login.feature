@smoke @login
Feature: Login to SauceDemo

  @exitoso
  Scenario: Successful login
    Given I open SauceDemo
    When I login with user "standard_user" and password "secret_sauce"
    Then I should see the products page

  @fallido
  Scenario: Locked out user sees an error message
    Given I open SauceDemo
    When I login with user "locked_out_user" and password "secret_sauce"
    Then I should see the error "Epic sadface: Sorry, this user has been locked out."
