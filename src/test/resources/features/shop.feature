@shop
Feature: Shop demo PULSAR
  Prices and the free delivery threshold (199 zł) must be right on every step of the purchase.

  @smoke @SHOP-01
  Scenario Outline: Catalogue of "<series>" has <count> products
    When I open the catalogue of "<series>"
    Then the catalogue shows <count> products

    Examples:
      | series   | count |
      | all      | 12    |
      | pulsar   | 4     |
      | mniamfit | 4     |
      | magma    | 4     |

  @SHOP-02
  Scenario Outline: Category "<category>" narrows the list
    Given I open the catalogue of "all"
    When I filter by category "<category>"
    Then the catalogue shows <count> products

    Examples:
      | category         | count |
      | Białko           | 5     |
      | Kreatyna         | 2     |
      | Przed treningiem | 2     |
      | Akcesoria        | 1     |
      | Przekąski        | 2     |

  @SHOP-03
  Scenario Outline: Sorting by price "<order>"
    Given I open the catalogue of "all"
    When I sort by "<order>"
    Then prices are sorted "<direction>"

    Examples:
      | order                | direction  |
      | Cena: od najniższej  | ascending  |
      | Cena: od najwyższej  | descending |

  @SHOP-04
  Scenario: Changing size and quantity changes the price
    Given I open the product "pulsar-bialko"
    Then the product price is "129,00 zł"
    When I choose the size "2 kg"
    Then the product price is "279,00 zł"
    When I increase the quantity 2 times
    Then the product price is "837,00 zł"

  @SHOP-05
  Scenario: Quantity stays between 1 and 20
    Given I open the product "pulsar-shaker"
    When I decrease the quantity 1 time
    Then the product quantity is 1
    When I increase the quantity 25 times
    Then the product quantity is 20

  @smoke @SHOP-06
  Scenario: Selected size reaches the cart and survives a refresh
    Given I open the product "pulsar-bialko"
    When I choose the size "2 kg"
    And I add the product to the cart
    And I open the cart
    And I refresh the page
    Then the cart has 1 item "Białko NOVA" in size "2 kg"
    And the cart total is "279,00 zł"

  @SHOP-07
  Scenario: The same product added twice stays one line
    Given I open the catalogue of "all"
    When I add "mniamfit-malina" from the catalogue
    And I add "mniamfit-malina" from the catalogue
    Then the cart counter shows 2
    When I open the cart
    Then the cart has 1 line
    And the cart total is "198,00 zł"

  @SHOP-08
  Scenario: Free delivery starts at 199 zł
    Given I open the catalogue of "all"
    When I add "mniamfit-malina" from the catalogue
    And I add "mniamfit-malina" from the catalogue
    And I open the cart
    Then I see "Do darmowej dostawy brakuje 1,00 zł"
    When I increase the first cart line
    Then I see "Masz darmową dostawę"

  @SHOP-09
  Scenario: Removing the last item empties the cart
    Given the cart holds "pulsar-shaker"
    When I remove the first cart line
    Then I see "Koszyk jest pusty"
    And the cart counter shows 0

  @SHOP-10
  Scenario Outline: Delivery "<delivery>" below the threshold costs <cost>
    Given the cart holds "pulsar-shaker"
    When I go to the order form
    And I choose the delivery "<delivery>"
    Then the delivery cost is "<cost>"
    And the amount to pay is "<total>"

    Examples:
      | delivery         | cost     | total    |
      | Automat paczkowy | 12,99 zł | 51,99 zł |
      | Kurier           | 16,99 zł | 55,99 zł |
      | Odbiór osobisty  | gratis   | 39,00 zł |

  @SHOP-11
  Scenario: Delivery above the threshold is free
    Given the cart holds "magma-bialko"
    And the cart holds "mniamfit-malina"
    When I go to the order form
    And I choose the delivery "Kurier"
    Then the delivery cost is "gratis"
    And the amount to pay is "248,00 zł"

  @SHOP-12
  Scenario Outline: Order is stopped when <problem>
    Given the cart holds "pulsar-shaker"
    And I go to the order form
    And I fill in the order form with made-up data
    When I spoil the form: <problem>
    And I place the order
    Then I see "Uzupełnij wszystkie pola"
    And the address path is "/sklep/pulsar/zamowienie.html"

    Examples:
      | problem              |
      | name is empty        |
      | e-mail is wrong      |
      | postal code is wrong |
      | consent is missing   |

  @smoke @SHOP-13
  Scenario: Complete purchase
    Given the cart holds "pulsar-shaker"
    And I go to the order form
    And I fill in the order form with made-up data
    When I place the order
    Then the address path is "/sklep/pulsar/dziekujemy.html"
    And I see "Przyjęliśmy zamówienie na 1 szt. za 51,99 zł (Automat paczkowy)."
    And the cart counter shows 0

  @SHOP-14
  Scenario: Order form with an empty cart returns to the cart
    When I open "/sklep/pulsar/zamowienie.html"
    Then the address path is "/sklep/pulsar/koszyk.html"

  @SHOP-15
  Scenario: Unknown product is explained
    When I open "/sklep/pulsar/produkt.html?id=unknown"
    Then the main heading contains "Nie ma takiego produktu"

  @known-issue @BUG-01 @SHOP-16
  Scenario: Name made of spaces only is rejected
    Given the cart holds "pulsar-shaker"
    And I go to the order form
    And I fill in the order form with made-up data
    When I spoil the form: name is only spaces
    And I place the order
    Then the address path stays "/sklep/pulsar/zamowienie.html"
