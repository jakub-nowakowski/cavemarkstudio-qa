@rumianek @mobile
Feature: Mobile app demo "Rumianek"
  Pharmacy shopping assistant for seniors. The address is taken from the link on the website,
  so a broken link also fails these tests.

  @smoke @RUM-01
  Scenario: First start, skipping the introduction and choosing privacy
    Given I open the app demo for the first time
    When I click "Pomiń"
    And I click "Tylko niezbędne"
    Then I see "Czego szukasz?"
    When I refresh the page
    Then I see "Czego szukasz?"
    And the privacy question is gone

  @RUM-02
  Scenario: Search understands inflected words
    Given I am a returning user of the app
    When I open the app screen "/szukaj"
    And I search the app for "witaminy c"
    Then I see "Witamina C 1000 mg"
    And I do not see "Omega-3"

  @RUM-03
  Scenario: Search without results suggests what to do
    Given I am a returning user of the app
    When I open the app screen "/szukaj"
    And I search the app for "qwertyuiop"
    Then I see "Nic nie znaleźliśmy"

  @smoke @RUM-04
  Scenario: Chosen size and quantity reach the cart
    Given I am a returning user of the app
    When I open the app screen "/produkt/wit-d3-2000"
    And I click "120 kaps."
    And I press the app button "Zwiększ ilość"
    And I click "Do koszyka"
    And I open the app screen "/koszyk"
    Then I see "120 kaps."
    And I see "85,98"

  @RUM-05
  Scenario: Order without data lists everything that is missing
    Given I am a returning user of the app
    When I open the app screen "/produkt/wit-d3-2000"
    And I click "Do koszyka"
    And I open the app screen "/zamowienie"
    And I click "Zamawiam i płacę"
    Then I see "Podaj imię i nazwisko"
    And I see "Podaj poprawny adres e-mail"
    And I see "Podaj numer telefonu"
    And I see "Zaakceptuj regulamin"

  @RUM-06
  Scenario: Large text and high contrast survive a refresh
    Given I am a returning user of the app
    When I open the app screen "/konto"
    And I switch on "Duży tekst"
    And I switch on "Wysoki kontrast"
    And I refresh the page
    Then the app uses large text and high contrast

  @safety @RUM-07
  Scenario: Emergency number is never dialled with one touch
    Given I am a returning user of the app
    When I open the app screen "/pomoc"
    Then there is no direct link to the number 112
    When I click "Zadzwoń pod 112"
    Then I see "Czy wybrać numer 112?"
    And there is no direct link to the number 112
