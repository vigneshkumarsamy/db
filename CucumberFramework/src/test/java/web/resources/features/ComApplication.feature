Feature: COM Prod test case validation

  @PPVA_COM
  Scenario: Verify Customer search with communication email
#    When User opens COM application
    Then Authenticate With Username And Password From COM
    And Perform Login From COM
    Then Navigate To Customer Search Page
    And Provide Communication Email In Search Field "tscprodauto@gmail.com"
    Then Perform Search On Customer Search Page
    Then Select Customer ID From The Search List
    And Verify Customer Details Page

  @PPVA_COM
  Scenario Outline: Verify Customer search with First and Last Names
#    When User opens COM application
    Then Authenticate With Username And Password From COM
    And Perform Login From COM
    Then Navigate To Customer Search Page
    And Provide First Name "<FirstName>" And Last Name "<LastName>" In Search Field
    Then Perform Search On Customer Search Page
    And Verify Search results Page
    Examples:
      | FirstName |  | LastName |
      | TSC       |  | Prod     |

  @PPVA_COM
  Scenario Outline: Verify Customer search with Telephone Number
#    When User opens COM application
    Then Authenticate With Username And Password From COM
    And Perform Login From COM
    Then Navigate To Customer Search Page
    And Provide Telephone Number "<phoneNumber>" In Search Field
    Then Perform Search On Customer Search Page
    And Verify Customer ID "<customerId>" on Search Table
    Examples:
      | phoneNumber  | customerId |
      | 123-456-7890 | 395739891  |

  @PPVA_COM
  Scenario Outline: Verify customer is able to perform Order search with Email
#    When User opens COM application
    Then Authenticate With Username And Password From COM
    And Perform Login From COM
    And Select Order Search From Home Page
    And Provide "<email>" as Email
    Then Perform Search Using Find Button
    And Verify whether user navigates to Order Summary page
    Examples:
      | email                    |
      | kganji@tractorsupply.com |

  @PPVA_COM
  Scenario Outline: Verify error message when search is performed with invalid Name
#    When User opens COM application
    Then Authenticate With Username And Password From COM
    And Perform Login From COM
    Then Navigate To Customer Search Page
    And Provide Communication Email In Search Field <email>
    Then Perform Search On Customer Search Page
#    And Verify Error Message <errorMessage> for invalid Search Criteria
    Then Clear All Fields
    And Provide First Name <firstName> And Last Name <lastName> In Search Field
    Then Perform Search On Customer Search Page
    And Verify Error Message <errorMessage> for invalid Search Criteria
    Then Clear All Fields
    And Provide Telephone Number <PhoneNumber> In Search Field
    Then Perform Search On Customer Search Page
    And Verify Error Message <errorMessage> for invalid Search Criteria
    Examples:
      | email                     | errorMessage                | firstName         | lastName         | PhoneNumber    |
      | "tscprodauto13@gmail.com" | "No Customer Records Found" | "RandomFirstName" | "RandomLastName" | "123-456-9999" |

  @PPVA_COM
  Scenario: Verify Tax exempt tab for a customer
#    When User opens COM application
    Then Authenticate With Username And Password From COM
    And Perform Login From COM
    Then Navigate To Customer Search Page
    And Provide Communication Email In Search Field "tscprodauto@gmail.com"
    Then Perform Search On Customer Search Page
    Then Choose the Customer Id from the Search List
    And Verify Tax Exempt Tab Is Displayed

  @PPVA_COM
  Scenario Outline: Verify Create customer and Mange customer
#    When User opens COM application
    Then Authenticate With Username And Password From COM
    And Perform Login From COM
    Then Create Consumer
    And Provide Contact Information
    Then Provide Address Details And Apply Changes
    And Provide Address Details and click on Apply button Line1 Line2 City State Zipcode
      | Line1 | Line2       | City      | State | Zipcode    |
      | 5401  | Virginia Wa | Brentwood | TN    | 37027-7536 |
    Then Open Select Store Link
    And Provide Store Details and click on Apply button "<postalCode>"
    Then Confirm The Information
    And Verify Default Store "<store1>" is correct
    And Verify Address "<address1>" is correct
    Then Navigate To Home Page of Com Application
    Then Open Customer Search Link
    Then Provide Communication EmailID <"email">
    Then Perform Search On Customer Search Page
    And Verify Customer Details Page
    And Open Manage Consumer link on Customer Details Page
    Then Provide Address Details And Apply Changes
    And Provide Updated Address Details and click on Apply Changes Line City State Zipcode
      | Line               | City       | State | Zipcode |
      | 51802 US Hwy 60 89 | Wickenburg | AZ    | 85390   |
    Then Open Select Store Link
    And Provide Updated Store Details and click on Apply Changes "<postalCode1>"
    Then Confirm The Information
    And Verify Default Store "<store2>" is correct
    And Verify Address "<address2>" is correct
    Examples:
      | store1         | store2        | address1                                      | address2                                            | postalCode | postalCode1 |
      | TSC_STORE_2314 | TSC_STORE_600 | 5401 VIRGINIA WAY_BRENTWOOD, TN 37027-7536_US | 51802 US HIGHWAY 60 89_WICKENBURG, AZ 85390-1577_US | 37027-7536 | 38021       |

  @PPVA_COM
  Scenario Outline: Promotion application and validation in payment summary screen
#    When User opens COM application
    Then Authenticate With Username And Password From COM
    And Perform Login From COM
    Then Open Create Order Link
    And Provide Communication Email ID "<emailID>" in Create Order Customer Search Page
    Then Perform Search in Create Order Customer Search Page
    And Proceed to Next Step in Create Order Page
    And Provide Zip Code And Apply on the Pop-Up
    Then Provide the Product ID "<productId>" and Add it in Create Order Add Products Page and Proceed to Next Step
    Then Proceed To Next Step In Create Order Fulfillment Summary Page
    And Verify Payment Confirmation Page
    Then Provide Promotion Code "<PromotionCode>" and Apply it
    And Verify Invalid promotion code messages
    Examples:
      | emailID               |  | productId |  | PromotionCode |
      | tscprodauto@gmail.com |  | 1097646   |  | promocode     |

  @PPVA_COM
  Scenario Outline: Verify registered user is able to perform Adjustment
#    When User opens COM application
    Then Authenticate With Username And Password From COM
    And Perform Login From COM
    Then Open Create Order Link
    And Provide Communication Email ID "<emailID>" in Create Order Customer Search Page
    Then Perform Search in Create Order Customer Search Page
    And Proceed to Next Step in Create Order Page
    And Provide Zip Code And Apply on the Pop-Up
    Then Provide the Product ID "<productId>" and Add it in Create Order Add Products Page and Proceed to Next Step
    Then Proceed To Next Step In Create Order Fulfillment Summary Page
    And Verify Payment Confirmation Page
    Then Perform Adjustments
    And Verify Adjustments are reflecting on Order Summary
    Examples:
      | emailID               |  | productId |
      | tscprodauto@gmail.com |  | 1097646   |

  @PPVA_COM
  Scenario Outline: Verify guest user is able to Add products
#    When User opens COM application
    Then Authenticate With Username And Password From COM
    And Perform Login From COM
    Then Open Create Order Link
    And Proceed With Unregistered Customer
    Then User Searches for "<zipcode>" and Applies
    Then Provide the Product ID "<productId>" and Add it in Create Order Add Products Page and Proceed to Next Step
    And Verify User is on Add Address Page
    Examples:
      | zipcode | productId |
      | 37027   | 1097646   |

  @PPVA_COM
  Scenario Outline: Verify registered user is able to Add products
#    When User opens COM application
    Then Authenticate With Username And Password From COM
    And Perform Login From COM
    Then Open Create Order Link
    And Provide Communication Email ID "<emailID>" in Create Order Customer Search Page
    Then Perform Search in Create Order Customer Search Page
    And Proceed to Next Step in Create Order Page
    And Provide Zip Code And Apply on the Pop-Up
    Then Provide the Product ID "<productId>" and Add it in Create Order Add Products Page and Proceed to Next Step
    And Verify User is on Fulfillment Summary Page "<productName>"
    Examples:
      | productId | emailID               | productName                |
      | 1097646   | tscprodauto@gmail.com | WR LS CHBY WRK SHRT 2XT BN |


  @PPVA_COM
  Scenario Outline: Verify customer is able to perform change in fulfillment and los
#    When User opens COM application
    Then Authenticate With Username And Password From COM
    And Perform Login From COM
    Then Open Create Order Link
    And Provide Communication Email ID "<emailID>" in Create Order Customer Search Page
    Then Perform Search in Create Order Customer Search Page
    And Proceed to Next Step in Create Order Page
    And Provide Zip Code And Apply on the Pop-Up
    Then Provide the Product ID "<productId>" and Add it in Create Order Add Products Page and Proceed to Next Step
#    Then Proceed to Next Step from Add Products Page
    And Select order lines in Fulfillment Summary page
    And Change Level of Service delivery "<levelofservice>"
    And Select order lines in Fulfillment
    And Change to Pickup "<postalcode>"
    Then Navigate Back to Previous Step
    And Verify User is on Add products Page
    Examples:
      | postalcode | productId | emailID               | levelofservice    |
      | 37064      | 1097646   | tscprodauto@gmail.com | Standard Delivery |

  @PPVA_COM
  Scenario Outline: Verify Customer is able to Add items of various types
#    When User opens COM application
    Then Authenticate With Username And Password From COM
    And Perform Login From COM
    Then Open Create Order Link
    And Provide Communication Email ID "<emailID>" in Create Order Customer Search Page
    Then Perform Search in Create Order Customer Search Page
    And Proceed to Next Step in Create Order Page
    And Provide Zip Code And Apply on the Pop-Up
    And Provide the Product ID "<productId>" and Add it in Create Order Add Products Page
    Then Provide pickup Item "<pickupItem>" and Select Pickup Option
    Then Provide DeliverFromStore Item "<D2SItem>" and select Deliver From Store Option
    Then Provide PPW Item "<PPWItem>" and Add it
    Then Provide Gift Card Item "<GCItem>" and Add it
    Then Provide ShipToHome Item "<S2SItem>" and Ship to Store Option
    And Proceed to Next Step in Create Order Page
    And Verify Fulfillment Summary Page
    Examples:
      | emailID               |  | productId |  | pickupItem |  | S2SItem |  | D2SItem |  | PPWItem |  | GCItem  |
      | tscprodauto@gmail.com |  | 1097646   |  | 1332385    |  | 2408458 |  | 3552462 |  | 1025507 |  | 9900004 |

  @PPVA_COM
  Scenario Outline: Verify customer is able to modify LTL
#    When User opens COM application
    Then Authenticate With Username And Password From COM
    And Perform Login From COM
    Then Open Create Order Link
    And Provide Communication Email ID "<emailID>" in Create Order Customer Search Page
    Then Perform Search in Create Order Customer Search Page
    And Proceed to Next Step in Create Order Page
    When User is on the Add LTL Products page for "<product ID>"
    Then Select Option Ship To Home
    Then Proceed from the Add Products page
    And select the order lines on the Fulfillment Summary page
    Then choose the first available delivery date
    Then update the LTL delivery slot to "<LTLDeliverySlot>"
    Then proceed from the Fulfillment Summary page
    And Verify Payment Confirmation Page
    Examples:
      | emailID               | product ID | LTLDeliverySlot       |
      | tscprodauto@gmail.com | 1965574    | BETWEEN 1000 AND 1400 |

  @PPVA_COM
  Scenario Outline: Verify Customer is able to proceed to Order search with Order number
#    When User opens COM application
    Then Authenticate With Username And Password From COM
    And Perform Login From COM
    And Provide "<email>" as Email on Home Page
    Then Find Order on Home Page
#    Then Select the first Order Number
    And Capture the Order Number
    Then Navigate To Home Page of Com Application
    Then Find Order on Home Page
    And Enter captured value as Order Number
    And Verify whether user navigates to Order Summary page
    Then Verify Order Number
    Examples:
      | email                    |
      | kganji@tractorsupply.com |

  @PPVA_COM
  Scenario Outline: Verify customer is able to perform Order search with phone number
#    When User opens COM application
    Then Authenticate With Username And Password From COM
    And Perform Login From COM
    And Enter "<phoneNumber>" on Order Telephone field
    Then Find Order on Home Page
    Then Select the first Order Number
    And Verify whether user navigates to Order Summary page
    And Verify Phone Number "<phoneNumber>" is correct
    Examples:
      | phoneNumber  |
      | 715-564-2413 |

  @PPVA_COM
  Scenario Outline: Verify customer is able to Create Draft order
#    When User opens COM application
    Then Authenticate With Username And Password From COM
    And Perform Login From COM
    Then Open Create Order Link
    And Capture the Draft Order
    And Provide Communication Email ID "<emailID>" in Create Order Customer Search Page
    Then Perform Search in Create Order Customer Search Page
    And Proceed to Next Step in Create Order Page
    And User is on the Add LTL Products page for "<product ID3>"
    Then Choose Next button
    And Close the Draft Order
    And Save the Draft Order and Confirm
    Then Enter the Order Number from the Saved Draft
#    Then Continue Through the Steps
    Then Perform next button 3 times
    And Verify Payment Confirmation Page
    Examples:
      | emailID               |  | product ID3 |
      | tscprodauto@gmail.com |  | 1213230     |

  @PPVA_COM
  Scenario Outline: Verify Customer is able to Delete Items
#    When User opens COM application
    Then Authenticate With Username And Password From COM
    And Perform Login From COM
    Then Open Create Order Link
    And Capture the Draft Order
    And Provide Communication Email ID "<emailID>" in Create Order Customer Search Page
    Then Perform Search in Create Order Customer Search Page
    Then Choose Next button
    And Proceed to Next Step in Create Order Page
    And User is on the Add LTL Products page for "<product1_Id>"
    And User is on the Add LTL Products page for "<product2_Id>"
    Then Choose Next button
    And Close the Draft Order
    And Save the Draft Order and Confirm
    Then Enter the Order Number from the Saved Draft
    Then Choose Next button
    And Delete first item and click yes button
    Then Perform next button 2 times
    And Verify Payment Confirmation Page
    Examples:
      | emailID               | product1_Id | product2_Id |
      | tscprodauto@gmail.com | 1251454     | 4016396     |

  @PPVA_COM_No
  Scenario Outline: Verify order placement and cancellation in COM
#    When User opens COM application
    Then Authenticate With Username And Password From COM
    Then Open Create Order Link
    And Provide Communication Email ID "<emailID>" in Create Order Customer Search Page
    Then Perform Search in Create Order Customer Search Page
    And Proceed to Next Step in Create Order Page
    And Provide Zip Code And Apply on the Pop-Up
    And User is on the Add LTL Products page for "<product1_Id>"
    Then Proceed to Next Step from Add Products Page
    And Select order lines in Fulfillment Summary page
    Then User Navigate to the Payment Confirmation page and Add a New Payment Method
#    Then Add Card details and Click on Apply
#    And Click on Confirm button
#    And Verify whether user is in Order Confirmation page
#    Then Click on Cancel products
#    And Give the Reason Code and Reason Text and click on Next button
#    Then Click on Confirm button from Payment page
#    And Verify whether user is in Order Cancellation page
#    Then Navigate to Home page
#    And Enter Order Number
#    Then Click on Find button
#    And Verify whether user navigates to Order Summary page

    Examples:
      | emailID               | product1_Id |
      | tscprodauto@gmail.com | product_Id3 |

  @PPVA_COM_No
  Scenario Outline: Verify customer is able to create an order
#    When User opens COM application
    Then Authenticate With Username And Password From COM
    Then Open Create Order Link
    And Provide Communication Email ID "<emailID>" in Create Order Customer Search Page
    Then Perform Search in Create Order Customer Search Page
    And Proceed to Next Step in Create Order Page
    And User is on the Add LTL Products page for "<product1_Id>"
    Then Proceed to Next Step from Add Products Page
    Then Choose Next button
    And Verify Payment Confirmation Page
    Then User Navigate to the Payment Confirmation page and Add a New Payment Method
#    Then Add Card details and Click on Apply
#    Then Click on Confirm button
#    And Verify whether user navigates to Order Summary page

    Examples:
      | emailID               | product1_Id |
      | tscprodauto@gmail.com | product_Id3 |

  @PPVA_COM_No
  Scenario Outline: place an BOPIS order
#    When User opens COM application
    Then Authenticate With Username And Password From COM
    Then Open Create Order Link
    And Provide Communication Email ID "<email>" in Create Order Customer Search Page
    Then Perform Search in Create Order Customer Search Page
    And Proceed to Next Step in Create Order Page
    Then Provide pickup Item "<pickupItem>" and Select Pickup Option
    Then Choose Next button
    Then Choose Next button
    And Verify Payment Confirmation Page
    Then User Navigate to the Payment Confirmation page and Add a New Payment Method
#    Then Add Card details and Click on Apply
#    Then Click on Confirm button
#    And Verify whether user is in Order Confirmation page

    Examples:
      | email                 |  | pickupItem   |
      | tscprodauto@gmail.com |  | pickup_Item2 |