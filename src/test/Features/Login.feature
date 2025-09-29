Feature: Login Feature
  Description: This feature will test a login functionality


   #Simple login without parameter parameters
#  Scenario: Log-in with valid username and password
#    Given Open browser
#    When Enter the URL "http://practice.automationtesting.in/"
#    And Click on my Account Menu
#    And Enter registered "pavanoltraining" and "Test@selenium123"
#    And Click on login button
#    Then User must successfully login to the web page


   #login with scenario Outline & Examples keyboard
#  Scenario Outline: Log-in with valid username and password
#    Given Open browser
#    When Enter the URL "http://practice.automationtesting.in/"
#    And Click on my Account Menu
#    And Enter registered username= "<username>" and password= "<password>"
#    And Click on login button
#    Then Verify login
#
#    Examples:
#      | username        | password         |
#      | pavanoltraining | Test@selenium    |
#      | pavanol         | Test@selenium123 |
#      | pavanol         | Test@selenium    |

  #Simple login with data table single input params
#  Scenario: Log-in with valid username and password
#    Given Open browser
#    When Enter the URL "http://practice.automationtesting.in/"
#    And Click on my Account Menu
#    And Enter registered username and password
#         |pavanoltraining|Test@selenium123|
#    And Click on login button
#    Then User must successfully login to the web page

   #Simple login with data table params with header
  Scenario: Log-in with valid username and password
    Given Open browser
    When Enter the URL "http://practice.automationtesting.in/"
    And Click on my Account Menu
    And Enter registered username and password
      | user            | pwd              |
      | pavanoltraining | Test@selenium123 |
      | pavanoltraining | Test@selenium123 |
      | pavanol         | Test@selenium    |
    And Click on login button
    Then User must successfully login to the web page

