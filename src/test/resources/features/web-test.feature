Feature: ny demo feature

  Background:
    Given Before scenario

  Scenario:
    Given i click COOKIES_LINK
    Given i click COOKIES_BUTTON_ACCEPT
    Given i click SEARCH_BAR

  Scenario: my scenario 1
#         i create ........... user in DB
    Given i create "My Demo User" user in DB
    When i login as that test user
    Then i am successfully logged in
    Then there is 1 user "My Demo User" in DB

  Scenario:
    Given data table one:
      | this   |
      | is     |
      | list   |
      | of     |
      | string |

  Scenario:
    Given data table two:
      | key_1 | value_1 |
      | key_2 | value_2 |
      | key_3 | value_3 |
      | key_4 | value_4 |
      | key_5 | value_5 |
      | key_6 | value_6 |

  Scenario Outline:
    Given i create "<value>" user in DB
    Examples:
      | value |
      | test1 |
      | test2 |
      | test3 |
      | test4 |
      | test5 |