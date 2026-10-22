#Author: gan00149@tjx.com
@Login
Feature: Validate Login

  Background: 
    Given I launch url and conirm login page

  @ValidLogin @para
  Scenario: Validate Login Using Valid Credentials
    And I enter username
    And I enter password
    Then I click login button

  @InvalidLogin @para
  Scenario Outline: Validate Login Using <Credentials>
    And I enter username "<username>"
    And I enter password "<password>"
    Then I click login button

    Examples: 
      | Credentials                      | username | password |
      | Invalid UserName validPassword   | ganesh   | p1       |
      | Valid UserName InvalidPassword   | kumar    | p2       |
      | Invalid UserName InvalidPassword | cucumber | p3       |
