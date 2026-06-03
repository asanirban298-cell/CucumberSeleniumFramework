Feature: Search and place the order for Products

  @OffersPage
  Scenario Outline: Search Experience for product search in both home and Top Deals page
    Given user is on GreenKart landing page
    When user searched with partial search text "<Name>" and extracted actual name of product
    Then user searched with partial search text "<Name>" in Top Deals page
    And validate product name in Top Deals page

    Examples:
      | Name |
      | Tom  |
      | junk |
