Feature: Purchase order from e-commerce website

Scenario: Vaild test case

     Given logged in with username and password
     When I add product to cart
     And click product placeorderbtn and click purchase option cartpage
     Then quit on the webpage

