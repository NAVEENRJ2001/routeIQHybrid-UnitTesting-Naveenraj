
Feature: To Verify the Functionalities of the Audit & Compliance Module in RouteIQ

  Background:
    Given user lauches application for Audit & Compliance report
    And user logout into Application for Audit & Compliance report
    And user login into application  for Audit & Compliance report

  Scenario: To Validate the Naviagtion and Data Visibility in the Audit & Compliance Module
    When user clicks the Audit & Compliance Module button
    Then user navigates to the Audit & Compliance Module sucessfully
