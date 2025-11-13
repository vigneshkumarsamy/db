Feature: Mobile POS Demo Execution

  Background: User is Loaded Data In and Launch driver
    Given Fetching Mobile POS data "MobilePOS_TestData.xlsx" and "POS_APP_Data"

  @smoke @sanity @demo
  Scenario Outline: Order Items and Make Payment
    Given Loading pos testcase data: "<TestCaseID>"
    When Select table and number of guest for Dine in
    Then Make payment for the Ordered Items
    Examples:
      | TestCaseID    |
      | pos_fr1_tc001 |
#      | pos_fr1_tc002 |

  @smoke @regression
  Scenario: Check Un-Paid table for Items Ordered
    Given Loading pos testcase data: "pos_fr1_tc003"
    When Select table and number of guest for Dine in
    Then Order Items and check for unpaid table history


  @smoke
  Scenario: Login test with Valid Credentials
    Given User should login with default password
    Then Verify Home page is displayed


  @smoke
  Scenario: Login test with InValid Credentials
    Given User should login with wrong password
    Then Verify Home page is not displayed



