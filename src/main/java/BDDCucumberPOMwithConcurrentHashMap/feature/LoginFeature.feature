Feature: to verify the free crm loginpage

#Scenario Outline: free crm login page

#Given user is in crm home page1 "<Browser>"
#Then user click on the Calender module
#Examples:
#|Browser|
#|Chrome|


Scenario Outline: free crm login page1

Given user is in crm home page <Browser>
Then page title should be "#1 Free CRM Power Up your Entire Business Free Forever"
When user click on login link
And user enter username "khuss009@gmail.com" and password "Password@77"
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

When user click on the Calender module
Then user click on Title
Then user enter the Title
|QATest2|
When user select start date
And user click on Save
Examples:
|Browser|
|Chrome|