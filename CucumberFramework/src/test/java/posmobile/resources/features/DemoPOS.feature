Feature: Point of sale application demo

  @demo
  Scenario: Login into app and order food
    Given Login into Application
    When Select Items from Menu
    Then Make Payment