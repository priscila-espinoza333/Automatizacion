@regression @checkout
Feature: Complete a purchase on SauceDemo

  @endToEnd
  Scenario: Successful checkout of one item
    Given I open SauceDemo
    When I login with user "standard_user" and password "secret_sauce"
    And I add "Sauce Labs Backpack" to the cart
    And I open the cart
    And I proceed to checkout with first name "John", last name "Doe", postal code "90210"
    Then I should see the order overview
    When I finish the purchase
    Then I should see the success message "Thank you for your order!"
