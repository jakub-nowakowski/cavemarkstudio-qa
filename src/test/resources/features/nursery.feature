@babelik
Feature: Nursery website demo "Bąbelik"

  @smoke @BABEL-01
  Scenario: Parents find the plan of the day, news, events and groups
    When I open "/demo/babelik/"
    Then the section "nasz-dzien" has 8 items "li"
    And the section "aktualnosci" has 3 items "article"
    And the section "wydarzenia" has 3 items "h3"
    And I see "Kropelki"
    And I see "Starszaki"
    And all images on the page are loaded

  @BABEL-02
  Scenario Outline: "<link>" leads to the section "<section>"
    Given I open "/demo/babelik/"
    When I click "<link>"
    Then the section "<section>" is on the screen

    Examples:
      | link               | section       |
      | Aktualności        | aktualnosci   |
      | Nasz dzień         | nasz-dzien    |
      | Wydarzenia         | wydarzenia    |
      | Dla rodziców       | dla-rodzicow  |
      | Kontakt            | kontakt       |
      | Zapisz dziecko     | kontakt       |
      | Umów się na wizytę | kontakt       |

  @BABEL-03
  Scenario: Contact form says clearly that it is a demo and sends nothing
    Given I open "/demo/babelik/"
    When I fill in the nursery form with made-up data
    And I click "Wyślij wiadomość"
    Then I see "To demo: wiadomość nie została wysłana"
    And the address path is "/demo/babelik/"

  @known-issue @BUG-03 @BABEL-04
  Scenario: Empty contact form is not accepted
    Given I open "/demo/babelik/"
    When I click "Wyślij wiadomość"
    Then the nursery form is not accepted
