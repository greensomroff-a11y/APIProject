Feature: Login API Module
  Scenario: Login API Module
    Given User add Headers
    When User Add BasicAuth Login
    And User send the request "POST"
    Then User should verify status Code is 200
    And User should verify login response contains first name as "Greens"  