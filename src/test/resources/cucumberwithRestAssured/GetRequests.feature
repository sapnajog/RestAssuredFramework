Feature: This feature file contains 'GET'method request test cases
  
  @smoke 
  Scenario: To verify valid 'Activities>GET' method for valid response...
    Given Base URL which is as "https://fakerestapi.azurewebsites.net/api/v1/Activities"
    When  I am sending the url you are going to perform get operation
    Then I want to get a valid status code as 200
    And I want to complete valid response body or payloads should be displayed in the console

																						