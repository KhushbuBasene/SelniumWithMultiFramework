@tag
Feature: To add product in ecommerse app

Background:
Given User landed on "Chrome" web page
@tag1
Scenario: Negative add product flow
When User login to webpage with username "khushbubasene30@gmail.comm" and password "Selenium@11"
When User login to webpage with username and password
|username|password|
|khushbubasene30@gmail.comm|Selenium@11|
Then User verify the error message
And User close the browser

@tag2
Scenario Outline: Positive add product flow
When User login to webpage with username "<username>" and password1 "<password>"
Then user should get the list of below modules under home page 
|HOME|
|ORDERS|
|Cart|
|Sign Out|
And user select product "<product>" from cart
Then user verify the same product "<product>" in my cart page
And User close the browser

Examples:
|username									|password		|product		|
|khushbubasene30@gmail.com|Selenium@11|ZARA COAT 3|