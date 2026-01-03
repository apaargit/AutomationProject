@tag
  Feature:Purchase the order from Ecommerce Website
    Background:
      Given I landed on Ecommerce Page

    @Regression
    Scenario Outline:Positive Test of Submitting the order
      Given Logged in with username <name> and password <password>
      When I add product <productName> to cart
      And Checkout <productName> and submit the order
      Then "THANKYOU FOR THE ORDER." message is displayed on ConfirmationPage
      Examples:
        | name | password | productName |
        | Anshika@gmail.com | Practice@12345 | ZARA COAT 3 |



