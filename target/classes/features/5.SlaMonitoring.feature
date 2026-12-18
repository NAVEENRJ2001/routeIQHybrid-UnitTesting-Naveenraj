
Feature: To Verify the Functionalities of the SLA Monitoring module of RouteIQ

  Background:
    Given user lauches application for SLA Monitoring
    And user logout into Application for SLA Monitoring
    And user login into application  for SLA Monitoring

  Scenario: To Verify the navigation of the SLA monitoring module
    When user clicks the sla module button
    Then user naviagtes to the sla module sucessfully
