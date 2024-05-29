Feature: to verify the free crm loginpage2

#Scenario Outline: free crm login page2

#Given user is in crm home page1 "<Browser>"
#Then user click on the Calender module
#Examples:
#|Browser|
#|Chrome|


#Scenario Outline: free crm login page3

#Given user is in crm home page1 "<Browser>"
#Then user click on the Calender module
#Examples:
#|Browser|
#|Edge|

Scenario Outline: free crm login page

Given user is in crm home page <Browser>
Then page title should be "#1 Free CRM Power Up your Entire Business Free Forever"
When user click on login link
And user enter username and password
|username|password|
|khuss009@gmail.com|Password@77|
#And user click on Login button
When user mousehover on calender module
Then user should get the list of modules under home page
|Home|
|Calendar|
|Contacts|
|Companies|
|Deals|
|Tasks|
|Cases|
|Calls|
|Documents|
|Email|
|Campaigns|
|Forms|

And user click on the Calender module
Then user click on Title
Then user enter the Title
|QATest1|
When user select start date
And user click on Save

Examples:
|Browser|
|Edge|
