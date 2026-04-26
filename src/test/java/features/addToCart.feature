Feature: Select and add product to cart

  @PlaceOrder
  Scenario Outline: Search Experience for product search in both home and Top Deals page
    Given user is on GreenKart landing page
    When user searched with partial search text "<Name>" and extracted actual name of product
    Then user selected the quantity 2 and goes to cart page
    And validate product name and quantity in cart page

    Examples:
      | Name |
      | Tom  |
