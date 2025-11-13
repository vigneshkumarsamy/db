Feature: Validate Tractor Supply Create Orders and Primary Functionality

#  Background: User is Loaded Data In
#    Given  Data fetching "TSCPostProdOrders.csv" and "TSCPostProdOrders"

  @PostProd @TC-234467
  Scenario Outline:  Verify Checkout functionality for a Guest User Post PROD Orders
    Given User is on homepage
    When User Enters Search Item in Search Bar from "<TestCaseID>"
    Then Perform Add to Cart Button Or Choose Option
    And Select size of the item
    And Select Delivery Option from "<TestCaseID>"
    And User Selects AddQty from "<TestCaseID>"
    And User verifies the product is added
    Then User search for "<TestCaseID>" and Perform Add to Cart Action
    Then Perform Checkout from cart
    When User perform signIn after checkout "<user1>"
    And Provide Pickup details Post PROD Orders
    Then Perform Continue for Payment
    And Provide Billing address on Payment Page
    And Enter Credit Card Details Post PROD Orders "<TestCaseID>"
    Then Verify Place Order Button is Displayed
#    And Click Complete My Order Button PROD Orders
#    Then Verify User In Order Confirmation Page PROD Orders
#    Then Record Order Number in DB for Cancellation

    Examples:
      | TestCaseID | user1                                         |
      | TC_001     | post_production_automation1@tractorsupply.com |
      | TC_002     | post_production_automation1@tractorsupply.com |
      | TC_003     | post_production_automation1@tractorsupply.com |
      | TC_005     | post_production_automation1@tractorsupply.com |
      | TC_008     | post_production_automation1@tractorsupply.com |
      | TC_009     | post_production_automation1@tractorsupply.com |
      | TC_010     | post_production_automation1@tractorsupply.com |
      | TC_011     | post_production_automation1@tractorsupply.com |
      | TC_012     | post_production_automation1@tractorsupply.com |
      | TC_013     | post_production_automation1@tractorsupply.com |
      | TC_015     | post_production_automation1@tractorsupply.com |
      | TC_016     | post_production_automation1@tractorsupply.com |
      | TC_017     | post_production_automation1@tractorsupply.com |
      | TC_018     | post_production_automation1@tractorsupply.com |
      | TC_019     | post_production_automation1@tractorsupply.com |
      | TC_020     | post_production_automation1@tractorsupply.com |
      | TC_021     | post_production_automation1@tractorsupply.com |
      | TC_023     | post_production_automation1@tractorsupply.com |

  @PostProd @TC-234469
  Scenario Outline:  Verify Checkout functionality for a Guest User Post PROD Orders1
    Given User is on homepage
    When User Enters Search Item in Search Bar from "<TestCaseID>"
    Then Perform Add to Cart Button Or Choose Option
    And User verifies the product is added
    Then User search for "<TestCaseID>" and Perform Add to Cart Action
    Then Perform Checkout from cart
    When User perform signIn after checkout "<user1>"
    And Provide Pickup details Post PROD Orders
    Then Perform Continue for Payment
    And Provide Billing address on Payment Page
    And Enter Credit Card Details Post PROD Orders "<TestCaseID>"
    Then Verify Place Order Button is Displayed

    Examples:
      | TestCaseID | user1                                         |
      | TC_004     | post_production_automation1@tractorsupply.com |
      | TC_006     | post_production_automation1@tractorsupply.com |
      | TC_007     | post_production_automation1@tractorsupply.com |
      | TC_014     | post_production_automation1@tractorsupply.com |
      | TC_022     | post_production_automation1@tractorsupply.com |


  @PostProd @TC-234468
  Scenario Outline:  Verify Checkout functionality for a Registered User Post PROD Orders
    Given User is on homepage
    When User navigates to sign in page and signs in as "<user1>"
    And Remove All Items From Cart
    When User Enters Search Item in Search Bar from "<TestCaseID>"
    Then Perform Add to Cart Button Or Choose Option
    And Select Delivery Option from "<TestCaseID>"
    And User Selects AddQty from "<TestCaseID>"
    And User verifies the product is added
    Then Perform Checkout from cart
    Then Verify Place Order Button is Displayed
#    And Verify User In Order Confirmation Page PROD Orders
#    Then Record Order Number in DB for Cancellation
    Examples:
      | user1                                         | TestCaseID |
      | post_production_automation1@tractorsupply.com | TC_024     |
      | post_production_automation1@tractorsupply.com | TC_025     |
