Feature: Flipkart Automation Case Study

  Scenario: Search product, sort, open product and add to cart

    Given user opens Flipkart website
    When user closes login popup
    And user searches for "Laptop"
    And user applies sorting Low to High
    And user selects first product
    And user switches to new window
    And user adds product to cart
    Then product should be visible in cart
