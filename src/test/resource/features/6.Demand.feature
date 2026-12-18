
Feature: To Verify the Functionalities of the Demand Forecast module in the RouteIQ

  Background:
    Given user lauches application for Demand Forecast
    And user logout into Application for Demand Forecast
    And user login into application  for Demand Forecast

  Scenario: To Verify the navigation of the demand forecast module
    When user clicks the demand module
    Then user navigates to the demand module sucessfully
