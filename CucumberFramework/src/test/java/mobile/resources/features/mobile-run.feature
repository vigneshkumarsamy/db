Feature: Mobile Demo Execution

  Background: User is Loaded Data In and Launch driver
    Given Fetching Mobile data "Mobile_TestData.xlsx" and "Mobile_Q4_ECOMM"

  @smoke @regression @sanity
  Scenario: TSC Login test scenario
    Given Loading testcase data: "mobile_fr1_tc004"
    When User tries to login with email and password
    Then Verify Sign in error message

  @smoke @sanity
  Scenario: Check the order Status details
    Given Loading testcase data: "mobile_fr1_tc001"
    When Check order status with order number and name
    Then Verify the order details status

  @smoke
  Scenario Outline: Search product in search bar
    Given Loading testcase data: "<TestCaseID>"
    When Product is searched in the search bar
    Then Verify product is displayed

    Examples:
      | TestCaseID       |
      | mobile_fr1_tc002 |
      | mobile_fr1_tc003 |


  @smoke
  Scenario: Product category page scenario
    Given User selects a product category from the menu
    Then The respective product category page should be displayed

  @smoke @sanity
  Scenario: TSC Forgot password test scenario
    Given On login page user navigates to the Forgot your password page
    Then The Change password page should be displayed


#    @Demo
  Scenario Outline: Sauce Demo site testing
    Given Loading testcase data: "<TestCaseID>"
    When Login to Saucedemo site
    Then Select product and add to cart

    Examples:
      | TestCaseID       |
      | mobile_fr1_tc005 |

  @demo
  Scenario: Login into app and order food
    Given Login into POS Application
    When Select Items from POS Menu
    Then Make POS Payment
