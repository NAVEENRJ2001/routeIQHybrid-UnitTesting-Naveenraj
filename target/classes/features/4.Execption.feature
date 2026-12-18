
Feature: To Verify the Functionalities of the Execption and Recovery Module of RouteIQ

  Background:
    Given user lauches application for Exception & Recovery
    And user logout into Application for Exception & Recovery
    And user login into application  for Exception & Recovery

  Scenario: To Verify the navigation of the exception and recovery module
    When user clicks the exception module
    Then user navigates to the exception module sucessfully
