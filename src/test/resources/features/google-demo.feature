#TODO: move previous homework (session 13 SQLDemo) to Cucumber

Feature: WEB + API + DB test

  Scenario: store, pick and search random person
    Given request 3 random people from randomuser service as "group_1"
    And store "group_1" in DB
    Given pick one random person from DB as "random_user_1"
    And open google main page
    And accept cookies if present
    When set search input to "random_user_1" name and last name
    Then search input has value of "random_user_1" name and last name
