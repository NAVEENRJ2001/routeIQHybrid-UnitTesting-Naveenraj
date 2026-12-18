
Feature: To Verify the Functionalities of the Dispatch Board Module in RouteIQ

  Background:
    Given user lauches application for Dispatch Board
    And user logout into Application for Dispatch Board
    And user login into application  for Dispatch Board

  Scenario: To Validate the Naviagtion and Data Visibility in the Dispatch Board Module
    When user clicks the Dispatch Board Module button
    Then user navigates to the Dispatch Board Module sucessfully
