
Feature: To Validate the Functionalities of the FleetManagement Module in the RouteIQ

  Background:
    Given user lauches application for Fleet Management
    And user logout into Application for Fleet Management
    And user login into application  for Fleet Management

  Scenario: To Validate the Naviagtion and Data Visibility in the Fleet management module
    When user clicks the fleet management module button
    Then user navigates to the module sucessfully
    And user validates the data in the fleet table

  Scenario Outline: To Validate the Add Vehicle Page of the Fleet Management
    When user on fleet management
    And user clicks the add vehicle button
    And user enter Registration number in the column
    And user enters "<Model>" of vehicle
    And user select the fuel type
    And user enters the "<Payload>" capacity
    And user enters the "<Volume>" capacity of vehicle
    And user select the "<Body>" type of vehicle
    And user enters the "<ODB>" telemertics
    And user enters the "<Initial>" odometer
    And user enters the "<Fuel>" calibration
    And user select the "<HomeTerminal>" mode
    And user select the "<Driver>" of the vehicle
    And user select the "<AddCorridor>" of vehicle
    And user clicks the register button
    Then user add vehicle sucessfully

    Examples:
      | Model    | Payload | Volume | Body    | ODB            | Initial | Fuel | HomeTerminal         | Driver | AddCorridor |
      | Tata Ace | 1000    | 700    | Dry Van | ODB-IN-88914-B | 0       | 100  | Bhiwandi Central Hub | Vikas  | Pune        |
