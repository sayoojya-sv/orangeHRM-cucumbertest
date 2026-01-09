
Feature: Login functionality of OrangeHRM

@Smoke
Scenario: Login using correct username and password

 Given The website is loaded
  When user types username "Admin" and password "admin123"
  And clicks on login button
  Then Page redirects to homepage
  
 @Regression
 
 Scenario: Login with multiple users using Datatable
 Given The website is loaded
  When i enter the following users
  | username       | password     |
  | admin          | Admin        | 
  | user           | user123      |
