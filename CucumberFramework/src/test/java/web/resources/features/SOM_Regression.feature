Feature: Verify SOM Regression Scenarios

  @PPVA_SOM
  Scenario: Validate the error message while searching without Order Number
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    When User Navigates to Advance Search page
    And Apply Search Button
    Then Verify the Error message when user search's without providing required fields data

  @PPVA_SOM
  Scenario Outline: Validate the error message while searching Incorrect Order Number
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    When User Navigates to Advance Search page
    And Apply Search Button
    And Search Order Using Order Number "<wrongOrderNo>"
    Then Verify the error message while searching with Incorrect Order Number
    Examples:
      | wrongOrderNo |
      | 1034538975   |

  @PPVA_SOM
  Scenario Outline: Verify Advanced search with the Customer Name
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    When User Navigates to Advance Search page
    And Search Order Using First Name "<Fname>" and Last Name "<Lname>"
    Then Verify Order Search Results for "<Fname>" and "<Lname>"
    Examples:
      | Fname  | Lname    |
      | pamela | larocque |

  @PPVA_SOM
  Scenario Outline: Verify Advanced search with the Order Number
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    When User Navigates to Advance Search page
    And Apply Search Button
    And Search Order Using Order Number "<orderNo>"
    And Verify Order Search Results for Order Number "<orderNo>"
    Examples:
      | orderNo    |
      | 1184446488 |

  @PPVA_SOM
  Scenario Outline: Verify Advanced search with Phone Number and Name
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    When User Navigates to Advance Search page
    And Search Order Using First Name "<Fname>", Last Name "<Lname>" and Phone "<Phone>"
    And Verify Order Search Results for First Name "<Fname>", Last Name "<Lname>" and Phone "<Phone>"
    Examples:
      | Fname  | Lname    | Phone        |
      | pamela | larocque | 603-566-2659 |

  @PPVA_SOM
  Scenario Outline: Verify Advanced search with Customer name and Fulfillment
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    When User Navigates to Advance Search page
    And Search Order on Fulfillment Using First Name "<Fname>" and Last Name "<Lname>"
    Then Verify Order Search Results for "<Fname>" and "<Lname>"
    Examples:
      | Fname  | Lname    |
      | pamela | larocque |

  @PPVA_SOM
  Scenario Outline: Verify the Order Search Results for First Name and Order Status
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    When User Navigates to Advance Search page
    And Search Order Using First Name "<Fname>" and Last Name "<Lname>" with Order Status
    And Verify Order Search Results for First Name "<Fname>" and Last Name "<Lname>" with Order Status
    Examples:
      | Fname  | Lname    |
      | pamela | larocque |

  @PPVA_SOM
  Scenario Outline: Validate search results page
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    When User Navigates to Advance Search page
    And Search Order Using First Name "<Fname>" and Last Name "<Lname>" with Order Status
    And Verify Order Search Results for First Name "<Fname>" and Last Name "<Lname>" with Order Status
    Then Verify Search Results tab label
    Examples:
      | Fname  | Lname    |
      | pamela | larocque |

  @PPVA_SOM
  Scenario Outline: Validate No orders found message
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    When User Navigates to Advance Search page
    And Select Ship to Store fulfillment type
    And Search Order Using Order Number "<orderNo>"
    Then Verify the error message while searching with Incorrect Order Number
    Examples:
      | orderNo    |
      | 1184446488 |

  @PPVA_SOM
  Scenario Outline:: Verify Advanced search with Order Number with Fulfillment
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    When User Navigates to Advance Search page
    And Select Customer Pickup fulfillment type
    And Search Order Using Order Number "<orderNo>"
    Then Verify Order Search Results for Order Number "<orderNo>"
    Examples:
      | orderNo    |
      | 1184446488 |

  @PPVA_SOM
  Scenario Outline:: Verify Order Search Resulst for Order Number and Status
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    When User Navigates to Advance Search page
    And Search Order Using Order Number "<orderNo>" and Order Status
    And Verify Order Search Results for Order Number and Status "<orderNo>"
    Examples:
      | orderNo    |
      | 1184446488 |

  @PPVA_SOM
  Scenario Outline: Validate the all scenarios in search results page
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    When User Navigates to Advance Search page
    And Search Order Using First Name "<F_name>" and Last Name "<L_name>" with Order Status
    And Verify Order Search Results for First Name "<F_name>" and Last Name "<L_name>" with Order Status
    Then Verify Search Results tab label
    Then Close the Search page
    And Verify Home Dashboard appears
    When User Navigates to Advance Search page
    And Search Order Using Order Number "<orderNo>"
    And Verify Order Search Results for Order Number "<orderNo>"
    Then Close the Search page
    And Verify Home Dashboard appears
    When User Navigates to Advance Search page
    And Search Order Using First Name "<Fname>" and Last Name "<Lname>"
    Then Verify Order Search Results for "<Fname>" and "<Lname>"
    Then Close the Search page
    And Verify Home Dashboard appears
    When User Navigates to Advance Search page
    And Search Order Using First Name "<Fname>", Last Name "<Lname>" and Phone "<Phone>"
    And Verify Order Search Results for First Name "<Fname>", Last Name "<Lname>" and Phone "<Phone>"
    Then Close the Search page
    And Verify Home Dashboard appears
    When User Navigates to Advance Search page
    And Search Order on Fulfillment Using First Name "<Fname>" and Last Name "<Lname>"
    Then Verify Order Search Results for "<Fname>" and "<Lname>"
    Then Close the Search page
    And Verify Home Dashboard appears
    When User Navigates to Advance Search page
    And Apply Search Button
    Then Verify the Error message when user search's without providing required fields data
    Then Close the Search page
    And Verify Home Dashboard appears
    When User Navigates to Advance Search page
    And Search Order Using Order Number "<wrongOrderNo>"
    Then Verify the error message while searching with Incorrect Order Number
    Examples:
      | F_name | L_name | orderNo    | Fname  | Lname    | Phone        | wrongOrderNo |
      | Taylor | Smith  | 1184516705 | pamela | larocque | 603-566-2659 | 1034538975   |

  @PPVA_SOM
  Scenario: Validate print popup in Order Summary
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    Then Selects Status Banner for BOPIS or Delivery "Out for Customer Delivery"
    And Perform click action on Order Number
    And Perform click action on Reprint Acknowledgement
    Then Verify print window is displayed

  @PPVA_SOM
  Scenario Outline:: Validate Banner Ready for back room pick
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    Then Selects Status Banner And Verifies Total Number Of Orders For Order Status "<orderStatus>"

    Examples:
      | orderStatus             |
      | Ready for backroom pick |

  @PPVA_SOM
  Scenario: Validate Banner Ship to Store Shipped
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    Then Selects Ship To Store Banner And Verifies Total Number Of Orders For Order Status

  @PPVA_SOM
  Scenario Outline:: Validate Banner Backroom pick in progress
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    Then Selects Status Banner And Verifies Total Number Of Orders For Order Status "<orderStatus>"

    Examples:
      | orderStatus               |
      | Backroom pick in progress |

  @PPVA_SOM
  Scenario Outline:: Validate Banner Ready for customer pickup
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    Then Selects Status Banner And Verifies Total Number Of Orders For Order Status "<orderStatus>"

    Examples:
      | orderStatus               |
      | Ready for customer pickup |

  @PPVA_SOM
  Scenario Outline:: Validate Banner Cancellations
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    Then Selects Status Banner Based on BOPIS or Delivery Status And Verifies Total Number Of Orders For Order Status "<orderStatus>"

    Examples:
      | orderStatus                   |
      | Cancellations-Action Required |

  @PPVA_SOM
  Scenario Outline:: Validate Banner Unclaimed Orders
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    Then Selects Status Banner Based on BOPIS or Delivery Status And Verifies Total Number Of Orders For Order Status "<orderStatus>"

    Examples:
      | orderStatus             |
      | Ship to Store Unclaimed |

  @PPVA_SOM
  Scenario Outline:: Validate Banner Ready for Delivery pickup
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    Then Selects Status Banner Based on BOPIS or Delivery Status And Verifies Total Number Of Orders For Order Status "<orderStatus>"

    Examples:
      | orderStatus               |
      | Ready for Delivery pickup |

  @PPVA_SOM
  Scenario Outline:: Validate Banner Out for Customer Delivery
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    Then Selects Status Banner Based on BOPIS or Delivery Status And Verifies Total Number Of Orders For Order Status "<orderStatus>"

    Examples:
      | orderStatus               |
      | Out for Customer Delivery |

  @PPVA_SOM
  Scenario Outline:: Expected Returns
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    Then Selects Status Banner Based on BOPIS or Delivery Status And Verifies Total Number Of Orders For Order Status "<orderStatus>"

    Examples:
      | orderStatus                   |
      | Expected Online Order Returns |

  @PPVA_SOM
  Scenario Outline: Validate different banners in SOM
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    Then Selects Status Banner And Verifies Total Number Of Orders For Order Status "<orderStatus>"
    Then Close the Status Banner
    And Verify Home Dashboard appears
    Then Selects Status Banner Based on BOPIS or Delivery Status And Verifies Total Number Of Orders For Order Status "<orderStatus2>"
    Then Close the Status Banner
    And Verify Home Dashboard appears
    Then Selects Status Banner And Verifies Total Number Of Orders For Order Status "<orderStatus3>"
    Then Close the Status Banner
    And Verify Home Dashboard appears
    Then Selects Status Banner And Verifies Total Number Of Orders For Order Status "<orderStatus4>"

    Examples:
      | orderStatus             |  | orderStatus2              |  | orderStatus3              |  | orderStatus4              |
      | Ready for backroom pick |  | Ready for Delivery pickup |  | Backroom pick in progress |  | Ready for customer pickup |

  @PPVA_SOM
  Scenario Outline:: Validate Create Delivery order link
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    Then Selects Status Banner for BOPIS or Delivery "<orderStatus>"
    And Selects Order Fulfillment View
    And Verify Home Dashboard appears
    Examples:
      | orderStatus            |
      | Create Delivery Orders |

  @PPVA_SOM_NO
  Scenario Outline: Validate Creation and Cancellation of Delivery order
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    Then Selects Status Banner for BOPIS or Delivery "<orderStatus>"
    And Search using SKU Number "<SKUNO>"
    Then Provide Customer Information
    And Provide Delivery Service Information
    And Provide POS Ticket Number
    And Confirms the Order
#    Then Focus Browser Window
#    When Open COM Application
#    Then Authenticate With Username And Password From COM
#    And Login from COM
#    And Input Order Number from SOM
#    Then Find the Order
#    Then Cancel the Products
#    Then Provide Reason Code and Reason Text And Proceed
#    Then Confirms the Payment
#    And Verify User is on Order Cancellation Page
#    Then Navigate to Home Page
    Examples:
      | orderStatus            | SKUNO   |
      | Create Delivery Orders | 1359910 |

  @PPVA_SOM
  Scenario Outline: Cancel order from backroom pick
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    Then Selects Status Banner for "<orderStatus>"
    When Selects Start Backroom Pick
    And Close print window
    Then Select Record Shortage and enter cancel reason
    And Verify order is cancelled
    Examples:
      | orderStatus             |
      | Ready for backroom pick |

  @PPVA_SOM
  Scenario Outline: Cancel order from customer pick
    Given Login with Username and Password from SOM
    And Verify Home Dashboard appears after Login
    When User Navigates to Advance Search page
    And Selects Ready for backroom pick checkbox
    And Search Order Using First Name "<Fname>" and Last Name "<Lname>"
    When Selects Start Backroom Pick
    And Close print window
    And Click on Pick All button
    Then Perform click on Yes button
    And Selects Finish Pick button
    When Perform click on Cancel Entire Order option
    And Select cancel reason and choose Inventory Not Found option
    And Perform click on OK button on Cancellation Confirmation pop up
    Then Verify order is cancelled
    Examples:
      | Fname  | Lname    |
      | pamela | larocque |