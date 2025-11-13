Feature: TSC Prod test case validation

  @Priority @PPVA_WCS @TC-234449
  Scenario Outline: Verify Homepage and Auto Localization
    Given User is on homepage
    And User navigates to the My Store page
    When Searches for "<Zipcode>" and selects the corresponding address
    And Verifies "<Zipcode>" and confirms the matched address
    And Uploads the selected address
    Then User navigates to the My Store page
    And Views the store location on the map
    Then Verifies the store address "<Zipcode>" on the map page

    Examples:
      | Zipcode |
      | 35004   |

  @Priority @PPVA_WCS @TC-234450
  Scenario:  Verify links under Shop Products menu
    Given User is on homepage
    #For "TSC001" plz refer to the CSV file present under web/testdata path
    Then Verifies navbar in the application "TSC001"
    And Verifies more categories "TSC001"

  @Priority @PPVA_WCS @TC-234451
  Scenario:  Verify Links Under Explore Life Out Here Menu
    Given User is on homepage
    When User verifies the LifeOutHere Blog page
    Then Verifies menu items in LifeOutHere "TSC002"
    And Navigate To Home Page
    And Verifies social media icons "TSC002"

  @Priority @PPVA_WCS @TC-234452
  Scenario Outline: Verify My Profile for a Registered User
    Given User is on homepage
    And User navigates to sign in page and signs in as "<user1>"
    When Navigates to the My Profile page
    Then User verifies the My Profile section
    Then Verifies the Purchase Order Status section
    And Verifies the Neighbors Club section

    Examples:
      | user1                                         |
      | post_production_automation1@tractorsupply.com |

  @Priority @PPVA_WCS @TC-234453
  Scenario Outline:  Verify Category and Product Navigation Functionalities
    Given User is on homepage
    When Under Shop Products select "<shopProductsCategory1>" and from Top Category "<topCategory1>" select sub Category "<subCategory1>"
  #    Then Filter By Availability Online Only
    And User can Choose Options and View Product Details
    And User Verifies Product Details Page
    And Select size of the item
    Then User Adds the Product to Cart from Product Detail Page
    And User verifies the product is added
    And Navigate To Home Page
    Examples:
      | shopProductsCategory1 |  | topCategory1 |  | subCategory1            |
      | Clothing              |  | Kids         |  | Baby & Toddler Clothing |


  @Priority @PPVA_WCS @TC-234454
  Scenario Outline:  Verify Checkout functionality for Guest User
    Given User is on homepage
    When Under Shop Products select "<shopProductsCategory1>" and from Top Category "<topCategory1>" select sub Category "<subCategory1>"
    And User can Choose Options and View Product Details
    And User Verifies Product Details Page
    And Select size of the item
    Then User Adds the Product to Cart from Product Detail Page
    And User verifies the product is added
    When User searches for "<searchKeyword1>"
    Then User Adds the Product to Cart from Product Detail Page
    And User verifies the product is added
    And Perform Checkout from cart
    Then Verify user is in Delivery or Shipping page

    Examples:
      | shopProductsCategory1 |  | topCategory1 |  | subCategory1            | searchKeyword1 |
      | Clothing              |  | Kids         |  | Baby & Toddler Clothing | 1548076        |

  @Priority @PPVA_WCS @TC-234455
  Scenario Outline:Validate the Checkout functionality for a Registered User
    Given User is on homepage
    When User navigates to sign in page and signs in as "<user1>"
    And Remove All Items From Cart
    And User searches for "<searchKeyword1>"
    And Sort Product By Price Low To High and Verify
    When Add Product and Navigate to Shopping cart
    And User verifies the product is added
    Then Perform Checkout from cart

    Examples:
      | user1                                         |  | searchKeyword1 |
      | post_production_automation1@tractorsupply.com |  | cap            |

  @Priority @PPVA_WCS @TC-234456
  Scenario:  Verify Search and Compare Functionality in prod
    Given User is on homepage
    When Enter Search Keyword in Search Bar "TSC005"
    Then Verifies Search Result contains SearchKeyword "TSC005"
    And Choose Back To Top Button and verify user is on top of the page
    And Sort Product By Price Low To High and Verify
    And Selects Compare checkbox for 3 items and initiates comparison
    And Verifies User In Compare Page
    And User Adds a Product to the Cart from the Compare Page
    And User verifies the product is added
    And User Search Product with SkuID "TSC005"
    And User Verifies Product Details Page
    Then Verifies Product Name "TSC005"
    And User Search Product with Brand "TSC005"
    And Verifies Search Result contains brand "TSC005"
    And User searches using a category "TSC005"
    And Verifies Search Result contains Category "TSC005"
    Then Navigates back to the homepage using the breadcrumb

  @Priority @PPVA_WCS @TC-234457 @pov
  Scenario Outline:  Verify Checkout functionality with eGiftCards
    Given User is on homepage
    When User selects "<shopProductsCategory>" under Shop Products
    And Choose E-Gift Card
    Then Adds an E-Gift Card to the cart
    And User verifies the product is added
    And Verify user edits the recipient details
    Then Perform Checkout from cart
    Then Verify user is in Delivery or Shipping page
    And Perform Continue for Payment
    Then Verify Place Order Button is Displayed
    Examples:
      | shopProductsCategory |
      | Gift Cards           |

  @Priority1 @PPVA_WCS @TC-234458
  Scenario Outline: Verify Filter by Savings and offers in PLP page
    Given User is on homepage
    When User searches for "<searchKeyword1>"
    And Filter By Sale Items
    Then Verify Sale label is displayed on items in Search result page
    And Filter By Clearance Items
    Then Verify Clearance label is displayed on items in Search result page

    Examples:
      | searchKeyword1 |
      | Boot laces     |

  @Priority @PPVA_WCS @TC-234459
  Scenario Outline: Verify recommendations and bazaar voice ratings
    Given User is on homepage
    When User selects "<shopProductsCategory>" under Shop Products
    Then User selects "<Category>" from the Category Page
    And Verifies Recommendations in the Category Page
    And Select Bazaarvoice Ratings in the Product Listing Page
    Then User can Choose Options and View Product Details
    And Select size of the item
    And Verifies Recommendations and Bazaarvoice Ratings in the Product Details Page
    Then User Adds the Product to Cart from Product Detail Page
    Examples:
      | shopProductsCategory |  | Category              |
      | Boots & Shoes        |  | Women's Boots & Shoes |

  @Priority @PPVA_WCS @TC-234460
  Scenario Outline: Verify header and footer links
    When User is on homepage
    Then Verify header links
    And Verify footer links "TSC015"
    Then Under Shop Products select "<shopProductsCategory1>" and from Top Category "<topCategory1>" select sub Category "<subCategory1>"
    Then Verify header links
    And Verify footer links "TSC015"
    When User searches for "<searchKeyword1>"
    Then Verify header links
    And Verify footer links "TSC015"
    Then User Adds the Product to Cart from Product Detail Page
    And User navigates to cart page
    Then Verify header links
    And Verify footer links "TSC015"

    Examples:
      | shopProductsCategory1 |  | topCategory1 |  | subCategory1            | searchKeyword1 |
      | Clothing              |  | Kids         |  | Baby & Toddler Clothing | 1548076        |

  @Priority @PPVA_WCS @TC-234461
  Scenario Outline: Verify Ingredients and Guaranteed Analysis in PDP page
    When User is on homepage
    And User searches for "<sku_sale>"
    Then Verify ingredients and guaranteed analysis details exists in pdp page
    Examples:
      | sku_sale  |
      | 100899399 |

  @Priority1 @PPVA_WCS @TC-234462
  Scenario Outline: Verify other payment options in ATC pop up, cart page and payment page
    Given User is on homepage
    When User navigates to sign in page and signs in as "<user1>"
    And Remove All Items From Cart
    And User searches for "<searchSku>"
    Then Add Product to Cart from PDP Page
    And Ensure other Payment methods in Cart overlay
    Then Perform Secure Checkout from Cart overlay
    Then Ensure other Payment methods in Payment page
    Examples:
      | user1                                         | searchSku |
      | post_production_automation1@tractorsupply.com | 1024385   |

  @Priority @PPVA_WCS @TC-234463
  Scenario Outline:  Verify add mutiple types of item to cart functionality
    Given User is on homepage
    When Under Shop Products select "<shopProductsCategory1>" and from Top Category "<topCategory1>" select sub Category "<subCategory1>"
    And User can Choose Options and View Product Details
    And User Verifies Product Details Page
    And Select size of the item
    Then User Adds the Product to Cart from Product Detail Page
    And User searches for "<hazmat>"
    And User Verifies Product Details Page
    Then User Adds the Product to Cart from Product Detail Page
    And User searches for "<GiftCards>"
    And Choose Gift Card
    Then Adds Gift Card to the cart
    And User searches for "<eGiftCards>"
    Then Adds an E-Gift Card to the cart
    And User searches for "<ltlkeyword>"
#    Then Filter By Availability Online Only
    And User Adds the Product to Cart from Search Result Page
    And User searches for "<sku>"
    And User Verifies Product Details Page
    Then User Adds the Product to Cart from Product Detail Page
    And User searches for "<mappSku>"
    And User Verifies Product Details Page
    Then User Adds the Product to Cart from Product Detail Page
    And User verifies the product is added
    Examples:
      | shopProductsCategory1 | topCategory1 | subCategory1            | hazmat  | GiftCards | eGiftCards | ltlkeyword  | sku     | mappSku |
      | Clothing              | Kids         | Baby & Toddler Clothing | 5051048 | Giftcards | 9900004    | truck boxes | 1028440 | 1548076 |

  @Priority @PPVA_WCS @TC-234464
  Scenario Outline:  Verify Checkout functionality with Live birds
    Given User is on homepage
    When From More Categories select "<shopProductsCategory1>" and from Top Category "<topCategory1>" select sub Category "<subCategory1>"
    And Ensure the breadcrumb in Category navigation
    And Choose Options and Add To Cart From Search Result Page
#    And Add Product to Cart from category search results
    And User verifies the product is added
    When Perform Secure Checkout from Cart overlay
    And Verify user is in Delivery or Shipping page
    And Ensure product price is displayed
#    And Ensure Delivery Options for Live birds
    When Provide Shipping address on Delivery Page
#    And Perform Continue for Payment
    Then Verify Payment page
    Examples:
      | shopProductsCategory1 |  | topCategory1 |  | subCategory1 |
      | Poultry               |  | Live Birds   |  | Chickens    |

  @Priority @PPVA_WCS @TC-234465
  Scenario Outline: Verify add, update and remove shipping address
    Given User is on homepage
    When User navigates to sign in page and signs in as "<user1>"
    When Navigates to the My Profile page
    Then User verifies the My Profile section
    Then Adds New Shipping Address with Firstname "<firstName>" Lastname "<lastName>" Address "<address>" Zipcode "<Zipcode>" Phone "<phone>" Email "<email>"
    And Edits The Address
    Then User Removes The Address
    And Sign Out From The Website
    Examples:
      | user1                                         |  | Zipcode |  | firstName |  | lastName |  | address            |  | phone      |  | email                    |
      | post_production_automation1@tractorsupply.com |  | 37062   |  | Brito     |  | John     |  | 2320 FAIRVIEW BLVD |  | 6567890988 |  | postproductionautomation |

  @Priority @PPVA_WCS @TC-234466
  Scenario Outline: Verify subscribe pop up is coming for autoship items
    Given User is on homepage
    When User navigates to sign in page and signs in as "<user1>"
    And Remove All Items From Cart
    And User searches for "<searchKeyword1>"
    And Applies Subscription Pickup Filter
#    And Applies Subscription Delivery Filter
#    And Filters By StandardDelivery Under Delivery and Pickup Options
    When Adding product to the cart from Search Result Page
#    And User verifies the product is added
    Then Selects Autoship as "<autoship>" for Product In Shopping Cart
    Then User Proceeds to Secure Checkout
    Examples:
      | user1                                         |  | searchKeyword1 |  | autoship |
      | post_production_automation1@tractorsupply.com |  | dog food       |  | 2 weeks  |

  @Priority @PPVA_WCS @TC-235573 @privacypolicy
  Scenario Outline: Validate the Your Privacy Choices for Guest User
    Given User is on homepage
    When User navigates to your privacy choices
    Then Verifies the your privacy choices window
    Then Checking the privacy request form
    And Coming back to main window
    Then Checking the Privacy Policy
    And Coming back to main window
    And Checking the manage cookie preference "TSC020"
    And Expand the "<cookiesPreference1>" cookies tab
    Then Verify the sale and sharing topics and enable button "TSC020"
    And Expand the "<cookiesPreference2>" cookies tab
    Then Verify the strictly necessary cookies content and always active
    And Expand the "<cookiesPreference3>" cookies tab
    Then Verify the "<cookiesPreference3>" cookies content and enable button
    And Expand the "<cookiesPreference4>" cookies tab
    Then Verify the "<cookiesPreference4>" cookies content and enable button
    And Checking the close button in privacy choices window
    And User confirms their choices
    Examples:
      | cookiesPreference1                            |  | cookiesPreference2         |  | cookiesPreference3 |  | cookiesPreference4 |
      | Sale and Sharing/Targeted Advertising Cookies |  | Strictly Necessary Cookies |  | Functional Cookies |  | Analytics Cookies  |

  @Priority @PPVA_WCS @TC-235574 @privacypolicy
  Scenario Outline: Validate the Your Privacy Choices for Registered User
    Given User is on homepage
    When User navigates to sign in page and signs in as "<user1>"
    When User navigates to your privacy choices
    Then Verifies the your privacy choices window
    Then Checking the privacy request form
    And Coming back to main window
    Then Checking the Privacy Policy
    And Coming back to main window
    And Checking the manage cookie preference "TSC020"
    And Expand the "<cookiesPreference1>" cookies tab
    Then Verify the sale and sharing topics and enable button "TSC020"
    And Expand the "<cookiesPreference2>" cookies tab
    Then Verify the strictly necessary cookies content and always active
    And Expand the "<cookiesPreference3>" cookies tab
    Then Verify the "<cookiesPreference3>" cookies content and enable button
    And Expand the "<cookiesPreference4>" cookies tab
    Then Verify the "<cookiesPreference4>" cookies content and enable button
    And Checking the close button in privacy choices window
    And User confirms their choices
    Examples:
      | user1                                         |  | cookiesPreference1                            |  | cookiesPreference2         |  | cookiesPreference3 |  | cookiesPreference4 |
      | post_production_automation1@tractorsupply.com |  | Sale and Sharing/Targeted Advertising Cookies |  | Strictly Necessary Cookies |  | Functional Cookies |  | Analytics Cookies  |


  @pov
  Scenario Outline:  Verify Checkout functionality with eGiftCards_POC
    Given User is on homepage
    When User selects "<shopProductsCategory>" under Shop Products
    And Choose E-Gift Card
    Then Adds an E-Gift Card to the cart_poc
    And User verifies the product is added
    And Verify user edits the recipient details
    Then Perform Checkout from cart
    Then Verify user is in Delivery or Shipping page
    And Perform Continue for Payment
    Then Verify Place Order Button is Displayed
    Examples:
      | shopProductsCategory |
      | Gift Cards           |

  @pov
  Scenario Outline:  Verify Checkout functionality for Guest User_POC
    Given User is on homepage
    When Under Shop Products select "<shopProductsCategory1>" and from Top Category "<topCategory1>" select sub Category "<subCategory1>"
    And User can Choose Options and View Product Details
    And User Verifies Product Details Page
    And Select size of the item_poc
    Then User Adds the Product to Cart from Product Detail Page
    And User verifies the product is added
    When User searches for "<searchKeyword1>"
    Then User Adds the Product to Cart from Product Detail Page
    And User verifies the product is added
    And Perform Checkout from cart
    Then Verify user is in Delivery or Shipping page

    Examples:
      | shopProductsCategory1 |  | topCategory1 |  | subCategory1            | searchKeyword1 |
      | Clothing              |  | Kids         |  | Baby & Toddler Clothing | 1548076        |



  @PPVA_WCS
  Scenario: Verify user registration
    Given User is on homepage
    When Choose Sign In Enroll option
    And Proceed with sign up button
    And Provide the sign up details and clicks on create account button
    Then Account should be created

  @PPVA_WCS
  Scenario Outline:  Verify Sale item in PDP
    Given User is on homepage
    When User searches for "<sku_sale>"
    And User Verifies Product Details Page
    Then Verify sale tag is displayed on Product Details Page
    Examples:
      | sku_sale |
      | 229679299  |

  @PPVA_WCS
  Scenario Outline:  Verify Clearance item in PDP
    Given User is on homepage
    When User searches for "<sku_clearance>"
    And User Verifies Product Details Page
    Then Verify clearance tag is displayed on Product Details Page
    Examples:
      | sku_clearance |
      | 111668899     |


  @PPVA_WCS
  Scenario Outline: Verify Item Prices in Shopping Cart For On Sale Product
    Given User is on homepage
    When User searches for "<searchKeyword1>"
#    And Filter By Availability Online Only
    And Filter By Sale Items
    When Add Product and Navigate to Shopping cart
    When User verifies the product is added and checks the cart total
    And Increases the item quantity to verify the updated subtotal
    And Decreases the item quantity to ensure the subtotal returns to the original item price
    When User searches for "<searchKeyword2>"
    And Add Product and Navigate to Shopping cart
    Then User verifies the updated order summary, including subtotal, shipping, tax, and total
    And Removes the first item to confirm the order summary updates correctly
    Examples:
      | searchKeyword1          | searchKeyword2          |
      | Shoe Care & Accessories | Shoe Care & Accessories |


  @PPVA_WCS_No
  Scenario Outline:  Basic Search_Misspelled Keyword
    When User is on homepage
    And User searches for "<sku_sale>"
    Then Verify we could not find anything message displayed in Search result
    Examples:
      | sku_sale |
      | Heatr    |


  @PPVA_WCS
  Scenario Outline: Verify Item with video in PDP page
    When User is on homepage
    And Enter "<sku_withvideo>" In Search Bar
    Then User Verifies Product Details Page
    And Verifies and Select Video Button of an Item in PDP
    And Verifies Video Layout of an Item is Displayed in PDP
    And Verifies Video Playbutton Button is Present in Videolayout
    Examples:
      | sku_withvideo |
      | 161765299     |

  @PPVA_WCS
  Scenario Outline: Verify Shipping charge_Tax and cart total displayed in Delivery Page
    When User is on homepage
    And Enter "<ship_item_sku>" In Search Bar
    Then User Verifies Product Details Page
    Then Add Product to Cart from PDP Page
    Then User Proceeds to Secure Checkout in PDP page
    And Verify user is in Delivery or Shipping page
    Then Verify shipping charge tax and cart total is displayed
    Examples:
      | ship_item_sku |
      | 130879999     |

  @PPVA_WCS
  Scenario Outline: Shopping Cart_Mixed Cart
    When User is on homepage
    When User searches for "<item1>"
    Then User Verifies Product Details Page
    Then Add Product to Cart from PDP Page
    Then Verifies Products In Cart
    When User searches for "<item2>"
    Then User Verifies Product Details Page
    Then Add Product to Cart from PDP Page
    Then Verifies Products In Cart
    When User searches for "<item3>"
    Then User Verifies Product Details Page
    Then Add Product to Cart from PDP Page
    Then Verifies Products In Cart
    When User searches for "<item4>"
    Then User Verifies Product Details Page
    Then Add Product to Cart from PDP Page
    Then Verifies Products In Cart
    When User searches for "<item5>"
    Then User Verifies Product Details Page
    Then Add Product to Cart from PDP Page
    Then Verifies Products In Cart

    Examples:
      | item1   | item2   | item3   | item4   | item5   |
      | 1424209 | 3893931 | 1552364 | 1335942 | 1377288 |

  @PPVA_WCS1
  Scenario Outline: Validate Buy Now in PLP as Registered User for catalog/brand/keyword search
    Given User is on homepage
    When User navigates to sign in page and signs in as "<user6>"
    And Remove All Items From Cart
    When User searches for "<Keyword>"
    Then Verify URL Contains "<word>"
    And Verify BuyNow is Present in PLP Page
    And Selects Compare checkbox for 3 items and initiates comparison
    And Verifies User In Compare Page
    When User searches for "<Keyword1>"
    And Verify URL Contains "<word1>"
    And Verify BuyNow is Present in PLP Page
    And Selects Compare checkbox for 3 items and initiates comparison
    And Verifies User In Compare Page
    When User searches for "<Keyword2>"
    And Verify URL Contains "<word2>"
    And Verify BuyNow is Present in PLP Page
    And Selects Compare checkbox for 3 items and initiates comparison
    And Verifies User In Compare Page

    Examples:
      | user6                   | Keyword  | Keyword1 | Keyword2 | word    | word1 | word2  |
      | automation174@gmail.com | Dog food | purina   | kit      | catalog | brand | search |

  @PPVA_WCS
  Scenario Outline: Validate Wish List
    Given User is on homepage
    When User navigates to sign in page and signs in as "<user4>"
    When Navigates to the My Profile page
    And Verifies the Wish List Dashboard section
    Then Deletes the Wish List
    And Remove All Items From Cart
    Then Under Shop Products select "<shopProductsCategory1>" and from Top Category "<topCategory1>" select sub Category "<subCategory1>"
#    And Filter By Availability Online Only
    And User can Choose Options and View Product Details
    And Select size of the item
    Then Add item to Wish List
    When Navigates to the My Profile page
    And Verifies the Wish List Dashboard section
    And Renames the Wish List
    And Adds Product to Cart from Wish List page
    Then Verify Products in Cart
    And Navigate To Home Page
    Then Under Shop Products select "<shopProductsCategory1>" and from Top Category "<topCategory1>" select sub Category "<subCategory1>"
#    And Filter By Availability Online Only
    And User can Choose Options and View Product Details
    And Select size of the item
    Then Adds another Item to Wish List
    Examples:
      | user4                                         |  | shopProductsCategory1 |  | topCategory1 |  | subCategory1            |  | Zipcode |
      | post_production_automation4@tractorsupply.com |  | Clothing              |  | Kids         |  | Baby & Toddler Clothing |  | 37064   |

  @PPVA_WCS
  Scenario Outline: Verify Checkout Change LTL date and time
    Given User is on homepage
    And Enter "<item1>" In Search Bar
    And User Verifies Product Details Page
    And Select Delivery as Standard Delivery
    Then Add Product to Cart from PDP Page
    Then Verifies Products In Cart
    Then User Proceeds to Secure Checkout in PDP page
    Then Change delivery date and time and verify the changes
    Examples:
      | item1   |
      | 3496129 |

  @PPVA_WCS
  Scenario Outline: Verify Compare from brand PLP and remove item from compare page
    Given User is on homepage
    And Enter "<searchKeyword>" In Search Bar
    And Selects Compare checkbox for 3 items and initiates comparison
    And Verifies User In Compare Page
    Then Remove Item From Compare Page
    Examples:
      | searchKeyword                 |
      | 4health With Wholesome Grains |

  @PPVA_WCS
  Scenario Outline: Mini cart on ATCi vs PDP
    Given User is on homepage
    And Enter "<item>" In Search Bar
    Then User Verifies Product Details Page
    And Proceed with ATC button and verify minicart in overlay and PDP
    Examples:
      | item    |
      | 1252669 |

  @PPVA_WCS
  Scenario Outline: Verify Pickup Subscription item from PDP
    When User is on homepage
    And User searches for "<pick_sku>"
    And User Verifies Product Details Page
    And Select Pickup Subscription from Delivery Options
    Then Verify Pickup Subscription frequency
    Examples:
      | pick_sku |
      | 2258968  |

  @PPVA_WCS
  Scenario Outline:  Search with two SKUs separated by a Pipe
    When User is on homepage
    And User searches for "<sku>"
    Then Verify Search Result contains "<product1>"
    Then Verify Search Result contains "<product2>"
    And Verify Search header contains "<sku>"
    Examples:
      | sku                    | product1                                                 | product2                                                          |
      | 119888099 \| 111028199 | Large Breed Adult Chicken and Barley Recipe Dry Dog Food | Adult Sensitive Stomach & Skin Chicken & Rice Recipe Dry Dog Food |

  @PPVA_WCS
  Scenario Outline: Verify load more result from next page and back to top
    When User is on homepage
    And User searches for "<searchKeyword>"
    And Choose Back To Top Button and verify user is on top of the page
    Then Load more result on page "<pageno>"
    Examples:
      | searchKeyword |  | pageno |
      | Battery       |  | 9      |

  @PPVA_WCS_No
  Scenario Outline: Verify functionality Guest User Checkout
    Given User is on homepage
    When From More Categories select "<shopProductsCategory>" and from Top Category "<topCategory>"
#    And Filter By Availability Online Only
    And Choose Options and Add To Cart From Search Result Page
    And From the cart detail page ensure product is there in cart
    When Perform Secure Checkout from Cart overlay
    And Ensure product price is displayed
    And Provide Shipping address on Delivery Page
    And Perform Continue for Payment
    Then Verify Payment page
    Examples:
      | shopProductsCategory |  | topCategory             |
      | Boots & Shoes        |  | Shoe Care & Accessories |

  @PPVA_WCS
  Scenario: Create new account
    Given User is on homepage
    When Choose Sign In Enroll option
    And Proceed with sign up button
    And Provide the sign up details and clicks on create account button
    Then Account should be created
    And Sign out from the website

  @PPVA_WCS
  Scenario Outline:  Verify Toro Online and Shared Sku item
    Given User is on homepage
    When User searches for "<toro_online>"
    And User Verifies Product Details Page
    Then Verify White Glove Delivery from Delivery Options
    And Verify Standard Delivery Option is not displayed
    And User searches for "<toro_shared>"
    And User Verifies Product Details Page
    Then Verify White Glove Delivery from Delivery Options
    And Verify Standard Delivery Option is displayed
    Examples:
      | toro_online | toro_shared |
      | 2271887     | 2271901     |

  @PPVA_WCS
  Scenario Outline:  Verify Age restricted and Prop65 item
    Given User is on homepage
    Given User navigates to the My Store page
    When Searches for "<Zipcode>" and selects the corresponding address
    And Verifies "<Zipcode>" and confirms the matched address
    And Uploads the selected address
    When User searches for "<age_prop65>"
    And User Verifies Product Details Page
    When Perform Add To Cart from product details page and view cart from ATC overlay
    And From the cart detail page ensure product is there in cart
    Then Perform Secure Checkout from Cart overlay
    And Verify user is in Delivery or Shipping page
    Then Verify AgeRestricted and Prop65 message
    Examples:
      | age_prop65 | Zipcode |
      | 1000738    | 95380   |

  @PPVA_WCS
  Scenario Outline:  Verify Shipping restricted item in PDP
    Given User is on homepage
    When User searches for "<shipping_restricted>"
    And User Verifies Product Details Page
    Then Ensure the shipping restricted message
    Examples:
      | shipping_restricted |
      | 2104775             |

  @PPVA_WCS
  Scenario Outline:  Verify non returnable item message in PDP
    Given User is on homepage
    When User searches for "<non_returnable_item>"
    And User Verifies Product Details Page
    Then Verify non returnable item message
    Examples:
      | non_returnable_item |
      | 124163299           |

  @PPVA_WCS
  Scenario: Verify Basic Page Navigation to Blue Book and Top Brands Page
    Given User is on homepage
    When Navigate To BlueBook Page
    And Verify the Bluebook Page
    And Navigate To Top Brands Page
    Then Verify Top Brands Page

  @PPVA_WCS
  Scenario Outline: Promo messages and learn more links in Product details page
    Given User is on homepage
    When User searches for "<promoSku>"
    And Verify Promo messages and learn more links present in PDP
    Then Add To Cart after selecting Product Details and view cart from ATC overlay
    And From the cart detail page ensure product is there in cart
    Examples:
      | promoSku |
      | 1329764  |

  @PPVA_WCS
  Scenario Outline: Checkout login_Short Checkout
    Given User is on homepage
    When User navigates to sign in page and signs in as "<user4>"
    And Remove All Items From Cart
    And Sign Out From The Website
    Then User searches for "<item>"
    And User Verifies Product Details Page
    And User Adds the Product to Cart from Product Detail Page
    And User verifies the product is added
    Then Perform Checkout from cart
    And Verify user is in Delivery or Shipping page
    Then Perform Sign in as "<user4>" from Checkout or Delivery Page
    Examples:
      | user4                                         | item    |
      | post_production_automation4@tractorsupply.com | 1313326 |

  @PPVA_WCS
  Scenario Outline: Verify multivariant in PDP for MV1 and single child
    Given User is on homepage
    Then User searches for "<Multi_variant_sku>"
    And User Verifies Product Details Page
    Then Verify multi variant options on Product details page
    Then User searches for "<Single_variant_sku>"
    And User Verifies Product Details Page
    Then Verify single variant option on Product details page
    Examples:
      | Multi_variant_sku | Single_variant_sku |
      | 1854022           | 1382010            |

  @PPVA_WCS
  Scenario Outline: Verify user able to Edit existing pet profile
    Given User is on homepage
    When User navigates to sign in page and signs in as "<user4>"
    And Navigates to the My Profile page
    Then User verifies the My Profile section
    And Navigates to the Pet Profile section
    And Remove if any existing profiles
    Then User Creates a new Pet profile
    And Verify Pet Profile created successfully or not
    Then Verify Profile is editable
    Examples:
      | user4                                         |
      | post_production_automation4@tractorsupply.com |

  @PPVA_WCS
  Scenario Outline: Verify Multivariant item with sale and clearance in PDP page
    Given User is on homepage
    When User searches for "<search_SaleKeyword>"
    And Filter By Sale Items
    And User can Choose Options and View Product Details
    And User Verifies Product Details Page
    Then Verify sale tag is displayed on Product Details Page
    When User searches for "<search_ClearanceKeyword>"
    And Filter By Clearance Items
    And Sort Product By Price Low To High and Verify
    And User can Choose Options and View Product Details
    And User Verifies Product Details Page
    Then Verify clearance tag is displayed on Product Details Page
    Examples:
      | search_SaleKeyword | search_ClearanceKeyword |
      | Boot Laces         | Shirts                  |


  @PPVA_WCS
  Scenario Outline: Verify PLP Page Add to Cart Single mutlivariant and case pack items
    Given User is on homepage
    When User searches for "<Single_variant>"
    And User Adds the Product to Cart from Search Result Page
    And User verifies the product is added
    When User searches for "<Multi_variant>"
    And User can Choose Options and View Product Details
    And Select size of the item
    Then User Adds the Product to Cart from Product Detail Page
    And User verifies the product is added
    When User searches for "<Case_pack_keyword>"
    And User can Choose Options and View Product Details
    And Choose Case option for case pack items
    Then User Adds the Product to Cart from Product Detail Page
    And User verifies the product is added
    Examples:
      | Single_variant | Multi_variant | Case_pack_keyword                                                 | Case_Selection |
      | Plush Toys     | Mens boots    | Hills Science Diet Adult Sensitive Stomach & Skin Canned Dog Food | Case           |


  @PPVA_WCS
  Scenario Outline: Verify Case pack item with Single and Case selection from PDP
    Given User is on homepage
    When User searches for "<casepack_sku>"
    And User Verifies Product Details Page
### Comment:-  Selecting 'Case of 12' option for the Product
    And Choose Case option for case pack items
    Then User Adds the Product to Cart from Product Detail Page
    And User verifies the product is added
    When User searches for "<casepack_sku>"
    And User Verifies Product Details Page
    And Choose Delivery as Standard Delivery on Product Details Page
    Then Verify the Error message for Single Case Selection
    And Ensure Add to cart button is disabled
    Examples:
      | casepack_sku |
      | 138201899    |

  @PPVA_WCS
  Scenario Outline: Verify Search Store_Select a different store link in PDP
    Given User is on homepage
    When User searches for "<Pickup_search_store_option_skuId>"
    And User Verifies Product Details Page
    And Verify Search Store link and search "<zipcode>" in search store modal
    And User Verifies Product Details Page
    When User searches for "<Select_different_store_option_skuId>"
    And User Verifies Product Details Page
    And Verify Select Different Store link and search "<zipcode>" in search store modal
    And User Verifies Product Details Page
    Examples:
      | Pickup_search_store_option_skuId | zipcode | Select_different_store_option_skuId |
      | 2258942                          | 37064   | 155038199                           |


  @PPVA_WCS
  Scenario Outline: Validate Add to Cart DFS item from delivery modal popup
    Given User is on homepage
    When User searches for "<change_delivery_sku>"
    And User Verifies Product Details Page
    And Choose Delivery as Standard Delivery on Product Details Page
    Then User Adds the Product to Cart from Product Detail Page
    And User verifies the product is added
    Then Search "<zipcode>" and select DFS item in Delivery Modal Popup
    And Verify Same day delivery option is selected
    Examples:
      | change_delivery_sku | zipcode |
      | 1045256             | 37064   |


  @PPVA_WCS
  Scenario Outline:  Verify PPW Item In PDP
    Given User is on homepage
    When User searches for "<PPW_Item>"
    And User Verifies Product Details Page
    Then Verify PPW Warranty Section is displayed on the Page
    And Choose 1 Year Warranty Plan
    And Add To Cart after selecting Product Details and view cart from ATC overlay
    Then From the cart detail page ensure product is there in cart
    Examples:
      | PPW_Item |
      | 1292201  |

  @PPVA_WCS @Vault
  Scenario Outline: Verify User Account Related Contact Us
    Given User is on homepage
    When User navigates to sign in page and signs in as "<user1>"
    And Navigates to the My Profile page
    And Choose Contact Us
    Then Verify first name field in Contact Us
    Examples:
      | user1                                         |
      | post_production_automation1@tractorsupply.com |

  @PPVA_WCS
  Scenario Outline: Verify check store availability and change delivery link
    Given User is on homepage
    When User searches for "<SKU1>"
    And User Verifies Product Details Page
    When Verify Search Store link and search "<zipcode>" in search store modal
    And User Verifies Product Details Page
    Then User searches for "<SKU2>"
    And User Verifies Product Details Page
    And Select Delivery as Standard Delivery
    And Perform Add To Cart from product details page and view cart from ATC overlay
    Then From the cart detail page ensure product is there in cart
    And Verify Change Delivery Link and Search "<zipcode>" in Change Delivery Modal
    Then From the cart detail page ensure product is there in cart
    And Verify Changed Delivery Zipcode "<zipcode>"
    Examples:
      | SKU1    |  | zipcode |  | SKU2    |
      | 1024385 |  | 37064   |  | 1252669 |

  @PPVA_WCS
  Scenario Outline:  Verify Live bird item
    Given User is on homepage
    When User searches for "<live_bird>"
    And Verify Search Result contains "<live_bird>"
    When Proceed with first live bird item
    And User Verifies Product Details Page
    Then Ensure the live bird message
    Examples:
      | live_bird |
      | Live Bird |


  @PPVA_WCS
  Scenario Outline: PDP-Wish list icon
    Given User is on homepage
    When User searches for "<searchSku>"
    Then Verify wish list icon visible
    Examples:
      | searchSku |
      | 1313326   |


  @PPVA_WCS
  Scenario Outline: Verify Online only label is displayed in PDP page
    Given User is on homepage
    When User searches for "<Online_only_item>"
    And Verify Online only label is displayed and pickup section is not displayed in Product details page
    And Add To Cart after selecting Product Details and view cart from ATC overlay
    Then From the cart detail page ensure product is there in cart
    Examples:
      | Online_only_item |
      | 189651899          |


  @PPVA_WCS
  Scenario Outline: Basic Page Navigation_Services Page
    Given User is on homepage
    And From More Categories select "<shopProductsCategory>"
    Then Choose view all for services and verify heading
    Examples:
      | shopProductsCategory |
      | Services             |


  @PPVA_WCS
  Scenario Outline: Basic Page Navigation_Back to Home page
    Given User is on homepage
    When User searches for "<searchSku>"
    And Navigate To Home Page
    Then Navigate to Life Out Here Blog
    And Navigate To Home Page
    Examples:
      | searchSku |
      | 1313326   |


  @PPVA_WCS
  Scenario: Verify Basic Page Navigation to Tractor Supply Apps Page
    Given User is on homepage
    When Navigate To Tractor Supply Apps Page
    Then Verify Tractor Supply Apps Label is displayed


  @PPVA_WCS
  Scenario Outline: PLP Page_Store localization for BOPIS Facet
    Given User is on homepage
    When User searches for "<searchKeyword>"
    And Ensure User In PLP
    And User navigates to the My Store page
    When Searches for "<Zipcode>" and selects the corresponding address
    And Verifies "<Zipcode>" and confirms the matched address
    And Uploads the selected address
    Then User navigates to the My Store page
    Examples:
      | searchKeyword | Zipcode |
      | Dog Foods     | 37064   |


  @PPVA_WCS
  Scenario Outline: Verify Change Store Functionality from Google Map in StoreLocator page
    Given User is on homepage
    And User navigates to the My Store page
    When Verify My Store is displayed with City and State
    And Proceed with Change store arrow and enter zipcode "<zipCode>"
    And Verify the State of Stores Listed as per zipcode entered "<state>"
    Then Choose Make My Store Link from Google Map
    And Verify My Store is updated with state "<state>"
    Examples:
      | zipCode |  | state |
      | 36035   |  | AL    |


  @PPVA_WCS
  Scenario Outline: Verify Change store from Cart page for Ship to Store and Free In Store Pickup
    Given User is on homepage
    When User searches for "<ship_item_sku>"
    And User Verifies Product Details Page
    And Select Delivery as Ship To Store
    When Add To Cart after selecting Product Details and view cart from ATC overlay
    And From the cart detail page ensure product is there in cart
    Then Verify S2S Change Store and Search "<zipcode>" in Change Store Modal
    And User searches for "<pickup_item_sku>"
    And User Verifies Product Details Tab
    And Select Delivery as Pick Up In Store
    Then Add To Cart after selecting Product Details and view cart from ATC overlay
    And From the cart detail page ensure product is there in cart
    Then Verify PickUp Change Store and Search "<zipcode>" in Change Store Modal
    Examples:
      | ship_item_sku |  | zipcode |  | pickup_item_sku |
      | 189651899     |  | 37064   |  | 1424210         |


  @PPVA_WCS
  Scenario Outline: Verify PDP Express Checkout
    Given User is on homepage
    Given User navigates to sign in page and signs in as "<user1>"
    And User searches for "<searchKeyword1>"
    And Choose Buy Now button
    Then Perform Checkout from cart
    Examples:
      | user1                                         |  | searchKeyword1                                         |
      | post_production_automation1@tractorsupply.com |  | Sportmix Small Bites Puppy Chicken Recipe Dry Dog Food |


  @PPVA_WCS
  Scenario Outline: Cart Page_Save For Later
    Given User is on homepage
    And User searches for "<searchKeyword2>"
    Then User Adds the Product to Cart from Product Detail Page
    And User verifies the product is added
    Then verify save for later exist
    Examples:
      | searchKeyword2 |
      | 235217499      |


  @PPVA_WCS_NO
  Scenario Outline: Verify Bonus Buy Item
    Given User is on homepage
    And User searches for "<searchKeyword3>"
    Then User Adds a Product to the Cart from the Compare Page
    Then Verify bonus buy message is displayed
    Examples:
      | searchKeyword3 |
      | 205326999      |


  @PPVA_WCS
  Scenario Outline: Verify Pagination in PLP page
    Given User is on homepage
    And User searches for "<searchKeyWorDP>"
    And Verify Search Result contains "<searchKeyWorDP>"
    And Verify pagination is displayed in PLP page
    Examples:
      | searchKeyWorDP |
      | Dog Food       |


  @PPVA_WCS
  Scenario: Basic Page Navigation_Shop Menu-savings & offers
    Given User is on homepage
    Then Choose more category
    Then Selects savings and Offers
    Then Proceed with Sale
    And Verify Sale label
    Then Choose more category
    Then Selects savings and Offers
    Then Proceed with Clearance
    And Verify Clearance label


  @PPVA_WCS
  Scenario Outline: Verify Edit pickup person from Delivery Page and Navigation from cart to payment
    Given User is on homepage
    When User navigates to sign in page and signs in as "<user1>"
    And User searches for "<searchKeyword2>"
    Then User Adds the Product to Cart from PDP
    And Close the Secure Checkout tab
    Then User Proceeds to Secure Checkout in PDP page
    Then Verify the Edit Pickup Information
    Examples:
      | user1                                         |  | searchKeyword2 |
      | post_production_automation1@tractorsupply.com |  | 2258968        |


  @PPVA_WCS
  Scenario Outline: Verify Mini Cart Item Count
    Given User is on homepage
    When User searches for "<searchKeyword1>"
    And User Adds the Product to Cart from Product Detail Page
    And User verifies the product is added
    When User searches for "<searchKeyword2>"
    And User Adds the Product to Cart from Product Detail Page
    And User verifies the product is added
    Then Verify mini cart item count
    Examples:
      | searchKeyword1 | searchKeyword2 |
      | 1024385        | 2258968        |


  @PPVA_WCS
  Scenario Outline: Verify Buy Now in PDP as Registered User
    Given User is on homepage
    When User navigates to sign in page and signs in as "<user1>"
    And Remove All Items From Cart
    And User searches for "<searchKeyword1>"
    Then User Verify Buy now button is visible on the PDP
    Examples:
      | user1                                         | searchKeyword1 |
      | post_production_automation1@tractorsupply.com | 196557499      |


  @PPVA_WCS
  Scenario Outline:  Verify add subscription from cart page
    Given User is on homepage
    When User searches for "<sku_sale>"
    Then User Adds the Product to Cart from PDP
    And User Verify Edit Cart
    Then User Verify add subscription page
    Examples:
      | sku_sale  |
      | 225896899 |


  @PPVA_WCS
  Scenario:  Verify State level landing page
    Given User is on homepage
    When User verify state homepage
    And Navigate to state level landing page
    Then Selects a state and verify url and Heading

  @BS_Test
  Scenario Outline:  Verify the BS functionality with TSC site
    Given User is on homepage
    When User searches for "<sku_sale>"
    Then Verify the "<sku_sale>" id on PDP page

    Examples:
      | sku_sale |
      | 2258968  |

  @BS_Check
  Scenario Outline: Verify End to End functionality Check with TSC site
    Given User is on homepage
    When User navigates to sign in page and signs in as "<user1>"
    And User searches for "<searchKeyword1>"
    Then Perform Add to cart Button Or Choose Option
    Then User Adds the Product to Cart from Product Detail Page
    Then Perform Secure Checkout from Cart overlay

    Examples:
      | user1                                         | searchKeyword1    |
      | post_production_automation4@tractorsupply.com | Dog Food          |