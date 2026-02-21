Feature: Add iPhone 16 Pro Cases

  Scenario: Add Hard Soft and Glass variants to cart
    Given I open the Casekaro website
    When I go to Phone Cases By Model page
    And I search for iPhone 16 Pro
    And I select iPhone 16 Pro product
    And I add Hard Soft and Glass cases to cart
    Then I open cart page