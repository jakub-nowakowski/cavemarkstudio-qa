@contact
Feature: Demo first, contact everywhere
  A visitor sees the demo at the top of every offer page, can read the details on demand
  and can always write to the studio: from the offer pages, the demos and the contact form.

  @smoke @CONTACT-01
  Scenario Outline: "<path>" shows the demo button at the top of the page
    When I open "<path>"
    Then I see "Tu sprawdź, jak działa:" above the demo button "<button>" leading to "<demo>"
    And the demo button is visible without scrolling
    And the details are hidden until I choose "Czytaj więcej i sprawdź specyfikację"

    Examples:
      | path        | button                  | demo                                              |
      | /sklep/     | Otwórz demo sklepu →    | /sklep/pulsar/                                    |
      | /blog/      | Otwórz demo bloga →     | /blog/dziennik-olivii/                            |
      | /aplikacja/ | Otwórz demo aplikacji ↗ | https://jakub-nowakowski.github.io/rumianek-demo/ |

  @CONTACT-02
  Scenario Outline: "<path>" asks "<question>" and leads to the contact form
    When I open "<path>"
    Then I see the question "<question>" with the address hello@cavemarkstudio.com
    And the "Napisz do nas" button leads to "/kontakt/?temat=<topic>"

    Examples:
      | path           | question                        | topic     |
      | /sklep/        | Potrzebujesz takiego sklepu?    | sklep     |
      | /blog/         | Potrzebujesz takiego bloga?     | blog      |
      | /aplikacja/    | Potrzebujesz takiej aplikacji?  | aplikacja |
      | /social-media/ | Potrzebujesz takiego profilu?   | profil    |

  @CONTACT-03
  Scenario Outline: The demo "<path>" offers contact in its demo note and in a pinned button
    When I open "<path>"
    Then the demo bar and the pinned button both lead to "/kontakt/?temat=<topic>"

    Examples:
      | path                    | topic        |
      | /sklep/pulsar/          | sklep        |
      | /blog/dziennik-olivii/  | blog         |
      | /demo/klika/            | spolecznosc  |
      | /demo/babelik/          | strona       |
      | /demo/kontenery/        | konfigurator |

  @CONTACT-04
  Scenario: The contact form picks the topic from the link and checks the fields before sending
    When I open "/kontakt/?temat=sklep"
    Then the topic "Sklep internetowy" is selected
    When I send the empty contact form
    Then the form says "Wpisz imię." and nothing is sent

  @CONTACT-05
  Scenario: The header links to the studio's Instagram and to the contact form
    When I open "/"
    Then the header has an Instagram link to "https://www.instagram.com/cavemarkstudio/" that opens in a new tab
    And the header has a "Kontakt" button leading to "/kontakt/"

  @CONTACT-07
  Scenario: The testing services page is hidden from visitors
    When I open "/"
    Then no link on the page leads to "/testy/"

  @CONTACT-06
  Scenario Outline: "<path>" never calls its examples made up
    When I open "<path>"
    Then the page does not contain the word "zmyślon"

    Examples:
      | path                   |
      | /                      |
      | /sklep/                |
      | /blog/                 |
      | /aplikacja/            |
      | /social-media/         |
      | /sklep/pulsar/         |
      | /demo/klika/           |
      | /demo/babelik/         |
      | /demo/kontenery/       |

  @CONTACT-08
  Scenario: The home page explains the offer and lets me write without leaving it
    When I open "/"
    Then the home page has the sections "Czego potrzebuje Twój biznes?, Nie musisz wierzyć nam na słowo. Zobacz, co potrafimy., Od pomysłu do gotowego projektu., Masz pomysł? Zacznijmy od rozmowy."
    And the home page contact section has the contact form
    When I send the empty contact form
    Then the form says "Wpisz imię." and nothing is sent
