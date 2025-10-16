@regression
Feature: Sort products in inventory

  @ordenFiltros
  Scenario: Sort items by price from high to low
    Given I open SauceDemo
    When I login with user "standard_user" and password "secret_sauce"
    And I sort products by "Price (high to low)"
    Then the products should be sorted by price from high to low
