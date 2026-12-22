@legal
Feature: Legal and privacy basics
  Terms, privacy policy, consent for digital content and the security basics of the website.

  @LEG-01
  Scenario: Terms describe the right of withdrawal and give the model form
    Given I open "/regulamin/"
    Then I see "adres do korespondencji"
    And I see "art. 38 ust. 1 pkt 13"
    And I see "Wzór formularza odstąpienia od umowy"
    And I see "Brak odpowiedzi w tym terminie oznacza uznanie reklamacji"

  @LEG-02
  Scenario: Privacy policy names the contact address and the optional data rules
    Given I open "/polityka-prywatnosci/"
    Then I see "adres do korespondencji"
    And I see "Czy musisz podać dane"
    And I see "dopiero wtedy, gdy klikniesz „Zaloguj się przez Google”"

  @smoke @LEG-03
  Scenario Outline: "<path>" asks Google for nothing before the visitor clicks
    Given I open "<path>"
    Then the page loads nothing from "fonts.googleapis.com"
    And the page loads nothing from "accounts.google.com"

    Examples:
      | path         |
      | /            |
      | /e-booki/    |
      | /kontakt/    |
      | /panel/      |
      | /kalkulator/ |
      | /demo/babelik/ |

  @LEG-04
  Scenario: Creating an account shows the terms
    Given I open "/panel/"
    When I click "Zarejestruj się"
    Then I see "Zakładając konto, akceptujesz Regulamin"

  @LEG-05
  Scenario: Google sign-in loads only after a click
    Given I open "/panel/"
    When I click "Zaloguj się przez Google"
    Then the page loads something from "accounts.google.com"

  @LEG-06
  Scenario: Contact form does not pretend to ask for consent
    Given I open "/kontakt/"
    Then I see "Wiem, że moje dane posłużą tylko do odpowiedzi na tę wiadomość"
    And I do not see "Zgadzam się na użycie moich danych"

  @smoke @LEG-07
  Scenario: The server sends the basic security headers
    Given I open "/"
    Then the response has the header "strict-transport-security"
    And the response has the header "x-content-type-options" with "nosniff"
    And the response has the header "x-frame-options" with "SAMEORIGIN"
    And the response has the header "referrer-policy"

  @LEG-08
  Scenario: Plain HTTP moves to HTTPS
    Then the plain HTTP address redirects to HTTPS
