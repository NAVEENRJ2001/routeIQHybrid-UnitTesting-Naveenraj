Feature: To Verify the Functionalities of the Driver Management module of the RouteIQ

  Background:
    Given user lauches application for Driver Management
    And user logout into Application for Driver Management
    And user login into application  for Driver Management

  Scenario: To Validate the Naviagtion and Data Visibility in the Driver Management module
    When user clicks the Driver Management module button
    Then user navigates to the Driver Managementes module sucessfully
    And user validates the data in the Driver Management table

  
  Scenario Outline: To Verify te Add driver page in the Driver Management module
    When user clicks the driver module
    And user clicks the add driver button
    And user enters Name of the Driver
    And user enters the Contact number of the Driver
    And user enters the Emergency contact number of the Driver
    And user enters the "<DOB>" date of birth of the Driver
    And user enters the Aathar number of the Driver
    And user enters the driving license number of the Driver
    And user enters the "<Expiry>" date of the license
    And user select the license class
    And user upload the license pic
    And user select the "<Terminal>" node of the good
    And user select the "<Corridor>" of delivery
    And user select the shift
    And user click the add driver button
    Then user sucessfully added driver

    Examples:
      | DOB      | Expiry   | Terminal                 | Corridor                |
      | 27062001 | 20122040 | 6b0d75a5ae42d9499a55859d | Mumbai Central Corridor |
