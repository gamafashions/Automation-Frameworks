@Feature_01
Feature: Validate Login With All Posible Ways

  Scenario Outline: Validate Login <Scenarios>
    When I enter '<username>' and '<password>'
    And I click login

    Examples: 
      | Scenarios                | username | password |
      | with Valid credentials   | ganesh   | kumar    |
      | with InValid credentials | sakthi   | balan    |
