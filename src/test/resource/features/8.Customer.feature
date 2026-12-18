Feature: To Verify the Functionalities of the Customer & Geofences Module in RouteIQ

  Background:
    Given user lauches application for Customer & Geofences
    And user logout into Application for Customer & Geofences
    And user login into application  for Customer & Geofences

  Scenario: To Validate the Naviagtion and Data Visibility in the Customer & Geofences module
    When user clicks the Customer & Geofences module button
    Then user navigates to the Customer & Geofences module sucessfully
    And user validates the data in the Customer & Geofences table

  Scenario Outline: To Verify the Customer Module
    When user clicks the customer module
    And user clicks the add customer button
    And user select the customer type
    And user enters the customer code
    And user enters the customer name
    And user enters the gst number
    And user enters the primary customer name
    And user enters the dispatch member name
    And user enters the Contact Email
    And user enters the delivery address lane1
    And user enters the delivery address lane2
    And user enters the "<Landmark>" landmark
    And user enters the city
    And user enters the state
    And user enters the pincode
    And user select the "<HubZone>" as staging zone
    And user clicks the location value
    And user drag the location
    And user enters the "<VehicleRestriction>" vehicle restriction
    And user enters the "<GateEntry>" gate entry protocol
    And user click save customer btn
    Then user saved the customer sucessfully

    Examples:
      | Landmark        | HubZone              | VehicleRestriction | GateEntry |
      | Ponniamman koil | Navi Mumbai (Zone 1) | 2                  | 1         |
