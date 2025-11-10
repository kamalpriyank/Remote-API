@smoke @auth
Feature: User Authentication
  As a user of the API
  I want to authenticate with valid credentials
  So that I can access protected resources

  @LOGIN-API-001 @positive
  Scenario: Successful login with valid credentials
    Given I have valid login credentials
    When I submit login request
    Then I should receive a successful response with status code 200
    And I should receive an authentication token

  @LOGIN-API-002 @negative
  Scenario: Login fails with missing password
    Given I have login credentials with missing password
    When I submit login request
    Then I should receive an error response with status code 400
    And the error message should indicate "password is mandatory"
