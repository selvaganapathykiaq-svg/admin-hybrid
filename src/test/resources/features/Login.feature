Feature: admin login

Scenario Outline: verify the login with invalid details
Given User is on login page 
And User enters the "<username>" of user 
And User enters the "<password>" of password 
When User clicks the sign-in button 
Then User will navigate to the dashboard with "<result>"

Examples:
|username          |password          |result|
|admin@corzaar.com           |1234                 |unsuccessful   |
|selva@gmail                 |Admin@123            |unsuccessful   |
|selvag                      |1234                 |unsuccessful   |
|    122222                  | sosjoj              |unsuccessful   |

Scenario:
When user enter valid login details 
Then  otp page should displayed








