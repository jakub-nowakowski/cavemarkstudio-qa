@blog
Feature: Blog demo "Dziennik Olivii"

  @smoke @BLOG-01
  Scenario: The list shows all five posts
    When I open "/blog/dziennik-olivii/"
    Then the list has 5 posts
    And all images on the page are loaded

  @BLOG-02
  Scenario: A post opens from the list
    Given I open "/blog/dziennik-olivii/"
    When I open post number 3 from the list
    Then the main heading contains "Randka"
    And I see "Dzień 3 · Dziennik Olivii"

  @BLOG-03
  Scenario: Reading from the first to the last post
    Given I open "/blog/dziennik-olivii/"
    When I click "Czytaj od początku"
    And I go to the next post 4 times
    Then the main heading contains "Karteczka"
    And there is no link to a next post

  @BLOG-04
  Scenario Outline: Post number "<number>" outside the range opens the first post
    When I open "/blog/dziennik-olivii/wpis.html?nr=<number>"
    Then I see "Dzień 1 · Dziennik Olivii"

    Examples:
      | number |
      | 0      |
      | 99     |
      | abc    |
