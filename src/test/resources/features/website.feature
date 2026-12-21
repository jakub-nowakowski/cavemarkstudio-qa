@website
Feature: CaveMarkStudio website
  A visitor can find every offer, open every demo and contact the studio.

  @smoke @WEB-01
  Scenario Outline: Page "<path>" opens without errors
    When I open "<path>"
    Then the main heading contains "<heading>"
    And all images on the page are loaded
    And the browser console has no errors

    Examples:
      | path                    | heading                      |
      | /                       | Więcej klientów w sieci      |
      | /blog/                  | Mały blog dla Ciebie         |
      | /sklep/                 | Mały sklep, duża wygoda      |
      | /aplikacja/             | Aplikacja szyta na miarę     |
      | /testy/                 | Sprawdzamy, czy Twoja strona |
      | /social-media/          | Profil na nowo               |
      | /e-booki/               | Pieniądze i święta           |
      | /regulamin/             | Regulamin                    |
      | /polityka-prywatnosci/  | Polityka prywatności         |
      | /kontakt/               | Napisz do nas                |

  @smoke @WEB-02
  Scenario Outline: Main menu leads to "<item>"
    Given I open "/"
    When I choose "<item>" in the main menu
    Then the address path is "<path>"
    And "<item>" is marked as the current menu item

    Examples:
      | item           | path           |
      | Blog           | /blog/         |
      | Sklep          | /sklep/        |
      | Aplikacja      | /aplikacja/    |
      | Testy          | /testy/        |
      | Profil na nowo | /social-media/ |

  @WEB-03
  Scenario Outline: Offer tile "<tile>" opens its example
    Given I open "/"
    When I open the offer tile "<tile>"
    Then the address path is "<path>"

    Examples:
      | tile                        | path             |
      | Blog                        | /blog/           |
      | Sklep internetowy           | /sklep/          |
      | Aplikacja mobilna           | /aplikacja/      |
      | Mini media społecznościowe  | /demo/klika/     |
      | Strona żłobka lub przedszkola | /demo/babelik/ |
      | Konfigurator produktu       | /demo/kontenery/ |

  @WEB-04
  Scenario: Contact address is the same in the contact section and in the footer
    When I open "/"
    Then the contact section and the footer link to the same e-mail address

  @WEB-05
  Scenario: Internal links lead to existing pages
    Then every internal link on these pages answers with status 200
      | /              |
      | /blog/         |
      | /sklep/        |
      | /aplikacja/    |
      | /testy/        |
      | /social-media/ |
      | /e-booki/      |
      | /kontakt/      |

  @live-only @WEB-06
  Scenario: Unknown address shows the studio's own 404 page
    When I open "/this-page-does-not-exist/"
    Then the main heading contains "Tu nic nie ma"
    And the server answers "/this-page-does-not-exist/" with status 404

  @mobile @WEB-07
  Scenario: Menu on a phone opens and closes
    Given I use a phone
    And I open "/"
    Then the main menu is hidden
    When I tap the menu button
    Then the main menu is visible
    When I tap the menu button
    Then the main menu is hidden

  @mobile @WEB-08
  Scenario Outline: "<path>" fits the phone screen
    Given I use a phone
    When I open "<path>"
    Then the page does not scroll sideways

    Examples:
      | path                              |
      | /                                 |
      | /blog/                            |
      | /sklep/                           |
      | /aplikacja/                       |
      | /testy/                           |
      | /social-media/                    |
      | /e-booki/                         |
      | /blog/dziennik-olivii/            |
      | /sklep/pulsar/                    |
      | /sklep/pulsar/produkty.html       |
      | /demo/klika/                      |
      | /demo/babelik/                    |
      | /demo/kontenery/                  |

  @WEB-09
  Scenario: The hand print on the cave wall comes alive when I scroll
    Given I open "/"
    When I scroll to the hand print on the cave wall
    Then the hand print on the cave wall lights up
