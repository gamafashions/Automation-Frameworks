@Login2
Feature: Login Validation

  Background: Launch URL
    Given I launch URL

  Scenario Outline: Validate Login with <scenario> credential
    And I click Login link
    When I enter "<username>" and "<password>"
    And I click Login button
    Then I verify Profile "<name>" page based on "<scenario>"

    Examples: 
      | scenario | username              | password | name                   |
      | positive | areashwaran@gmail.com | Test@123 | areashwaran@gmail.com  |
      | negative | areash@gmail.com      | Test@123 | Login was unsuccessful |

  Scenario Template: Validate Login with <scenario> credential
    And I click Login link
    When I enter "<username>" and "<password>"
    And I click Login button
    Then I verify Profile "<name>" page based on "<scenario>"

    Scenarios: 
      | scenario | username              | password | name                   |
      | positive | areashwaran@gmail.com | Test@123 | areashwaran@gmail.com  |
      | negative | areash@gmail.com      | Test@123 | Login was unsuccessful |
