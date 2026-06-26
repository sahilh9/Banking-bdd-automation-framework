Feature: Banking customer registration and login
  As a banking customer
  I want to register and access my account
  So that I can manage fund transfers securely

  Scenario: Register and login using data-driven credentials
    Given the banking application is open
    When a new customer registers using Excel test data
    Then the customer registration should be successful
    When the customer logs in with registered credentials and password "Password@123"
    Then the account dashboard title should be "Accounts Overview"
