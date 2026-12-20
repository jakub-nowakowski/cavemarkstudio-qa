@boxwerk
Feature: Product configurator demo "BOXWERK"
  The drawing, area, lead time and price must follow every choice.

  @smoke @BOX-01
  Scenario Outline: Ready-made set "<set>" is priced correctly
    Given I open "/demo/kontenery/"
    When I choose the set "<set>"
    Then the summary shows <modules> modules, area "<area>" and terrace "<terrace>"
    And the configurator price is "od <price>"
    And the lead time is "realizacja ok. <weeks> tyg."

    Examples:
      | set               | modules | area    | terrace | price      | weeks |
      | Budka z jedzeniem | 1       | 14,6 m² | brak    | 27 400 zł  | 5     |
      | Stoisko targowe   | 4       | 58,6 m² | 29,3 m² | 124 000 zł | 6     |
      | Biuro             | 2       | 29,3 m² | brak    | 47 700 zł  | 5     |
      | Domek na działkę  | 3       | 43,9 m² | 14,6 m² | 85 200 zł  | 6     |
      | Mini restauracja  | 2       | 58,6 m² | 58,6 m² | 115 700 zł | 5     |

  @BOX-02
  Scenario Outline: Extra "<extra>" changes the price
    Given I open "/demo/kontenery/"
    When I tick the extra "<extra>"
    Then the configurator price is "od <price>"

    Examples:
      | extra | price     |
      | klima | 31 600 zł |
      | sanit | 37 200 zł |
      | led   | 28 900 zł |
      | logo  | 28 300 zł |

  @BOX-03
  Scenario: Upper floor cannot be bigger than the ground floor
    Given I open "/demo/kontenery/"
    When I set the ground floor to 3 modules
    And I set the upper floor to 3 modules
    And I set the ground floor to 1 module
    Then the upper floor has 1 module

  @BOX-04
  Scenario: Drawing follows the configuration
    Given I open "/demo/kontenery/"
    When I set the ground floor to 4 modules
    Then the drawing has changed

  @BOX-05
  Scenario: Enquiry repeats the chosen configuration
    Given I open "/demo/kontenery/"
    When I choose the set "Biuro"
    And I tick the extra "led"
    And I send the enquiry
    Then the enquiry window contains
      | Biuro                             |
      | moduły 6 m: 2 na parterze         |
      | oświetlenie LED                   |
      | orientacyjnie od 49 200 zł        |
      | To demo: zapytanie nigdzie nie trafiło |
    When I close the enquiry window
    Then the enquiry window is closed

  @known-issue @BUG-04 @BOX-06
  Scenario: Terrace cannot stay ticked when the roof has no free space
    Given I open "/demo/kontenery/"
    When I tick the extra "taras"
    And I set the upper floor to 1 module
    Then the terrace cannot be ticked

  @known-issue @BUG-05 @BOX-07
  Scenario: Square metres are written with a small letter
    When I open "/demo/kontenery/"
    Then the area is written as "14,6 m²"
