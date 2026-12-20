@klika
Feature: Closed community demo "Klika"

  @KLIKA-01
  Scenario: Invitation code shorter than 4 characters does not let in
    Given I open "/demo/klika/"
    When I enter the invitation code "7B"
    Then I still see the invitation screen

  @KLIKA-02
  Scenario: Nickname shorter than 2 characters is not accepted
    Given I open "/demo/klika/"
    When I enter the invitation code "7B-LODZ"
    And I create a profile "A"
    Then I still see the profile screen

  @smoke @KLIKA-03
  Scenario: New member joins and publishes a post
    Given I joined Klika as "Tester"
    When I publish the post "Pierwszy wpis testowy"
    Then the first post is "Pierwszy wpis testowy" by "Tester"

  @KLIKA-04
  Scenario: Empty post is not published
    Given I joined Klika as "Tester"
    When I publish the post "   "
    Then the board has 3 posts

  @security @KLIKA-05
  Scenario: HTML in a post is shown as plain text
    Given I joined Klika as "Tester"
    When I publish the post "<img src=x onerror=document.title='hacked'>"
    Then the first post is "<img src=x onerror=document.title='hacked'>" by "Tester"
    And the page title does not contain "hacked"

  @KLIKA-06
  Scenario: Only one sticker can be active under a post
    Given I joined Klika as "Tester"
    When I press the sticker "🔥" under the first post
    And I press the sticker "💖" under the first post
    Then only the sticker "💖" is active under the first post
    When I press the sticker "💖" under the first post
    Then no sticker is active under the first post

  @KLIKA-07
  Scenario: Weekly challenge counts a person once
    Given I joined Klika as "Tester"
    When I open the tab "wyzwanie"
    And I confirm the challenge 2 times
    Then I see "13 z 22 osób już ma (w tym Ty)"

  @KLIKA-08
  Scenario Outline: Tab "<tab>" shows its content
    Given I joined Klika as "Tester"
    When I open the tab "<tab>"
    Then I see "<content>"

    Examples:
      | tab      | content             |
      | ekipa    | Tester (Ty)         |
      | zasady   | Co w klice, zostaje |
      | profil   | Połączone kliki     |

  @KLIKA-09
  Scenario: Profile note needs some text
    Given I joined Klika as "Tester"
    When I open the tab "profil"
    And I save the profile note ""
    Then I see "Wpisz jedno zdanie o sobie."
    When I save the profile note "Lubię szukać błędów"
    Then I see "Zapisane (w demo tylko do odświeżenia strony)."

  @known-issue @BUG-02 @KLIKA-10
  Scenario: Nickname already used in the group is not accepted
    Given I open "/demo/klika/"
    When I enter the invitation code "7B-LODZ"
    And I create a profile "zuza"
    Then I still see the profile screen
    And I see "Ktoś w klice już tak się nazywa"

  @known-issue @KLIKA-12
  Scenario: Too short code and nickname are explained
    Given I open "/demo/klika/"
    When I enter the invitation code "7B"
    Then I see "Kod ma co najmniej 4 znaki."
    When I enter the invitation code "7B-LODZ"
    And I create a profile "A"
    Then I see "Wpisz co najmniej 2 znaki."
