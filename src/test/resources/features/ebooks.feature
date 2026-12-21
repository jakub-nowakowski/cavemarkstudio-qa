@ebooks
Feature: E-books for sale
  A visitor sees the price of every e-book, can look inside before buying and goes straight to the Naffy shop.

  @smoke @EBOOK-01
  Scenario Outline: Buy button for "<title>" shows the price and leads to its product in Naffy
    Given I open "/e-booki/"
    Then the buy button for "<title>" says "<label>" and leads to "<url>"

    Examples:
      | title                | label         | url                                                      |
      | Budżet na plusie     | Kup za 29 zł  | https://www.naffy.io/cavemarkstudio/budzet-na-plusie     |
      | Inwestowanie od zera | Kup za 39 zł  | https://www.naffy.io/cavemarkstudio/inwestowanie-od-zera |
      | Święta na luzie      | Kup za 19 zł  | https://www.naffy.io/cavemarkstudio/swieta-na-luzie      |

  @EBOOK-02
  Scenario: The set of three e-books has its own buy button
    Given I open "/e-booki/"
    Then the set button says "Kup komplet za 59 zł" and leads to "https://www.naffy.io/cavemarkstudio/komplet-3-e-booki"

  @EBOOK-03
  Scenario Outline: Preview of "<title>" shows five pages and then invites to buy
    Given I open "/e-booki/"
    When I open the preview of "<title>"
    Then the preview shows page 1 of 5 with a loaded picture
    When I go to the next preview page 4 times
    Then the preview shows page 5 of 5 with a loaded picture
    When I go to the next preview page 1 time
    Then the preview ends with the buy button "<label>" leading to "<url>"

    Examples:
      | title                | label         | url                                                      |
      | Budżet na plusie     | Kup za 29 zł  | https://www.naffy.io/cavemarkstudio/budzet-na-plusie     |
      | Inwestowanie od zera | Kup za 39 zł  | https://www.naffy.io/cavemarkstudio/inwestowanie-od-zera |
      | Święta na luzie      | Kup za 19 zł  | https://www.naffy.io/cavemarkstudio/swieta-na-luzie      |
