Feature: To Validate the Fuctionalities of Order & Staging Module in RouteIQ

  Background:
    Given user lauches application for order & Staging
    And user logout into Application for order & Staging
    And user login into application  for order & Staging

  Scenario: To Verify the navigation and Data Presentation in Order & Staging
    When user clicks the order module button
    Then user navigates order module sucessfully
    And user validates the datas in order table

  Scenario Outline: To Verify the Import order page in order and Staging
    When user in order module
    And click import button
    And uploads the file for order
    Then File Uploaded Sucessfully
    And user clicks the create manual order
    And user enters the Customer name in the customer field
    And user enters the Contact number in the contact field
    And user enters the Address in the address field
    And user enters the City in the city field
    And user enters the Pincode in the code field
    And user enters the "<Latitude>" in the latitude field
    And user enters the "<Longitude>" in the longitude field
    And user enters the "<Weight>" in the weight field
    And user enters the "<Volume>" in the volume field
    And user enters the "<priority>" in the priority field
    And user enters the "<Delivery>" zone in the delivery field
    And user enters the "<Date>" of delivery
    And user enters the "<From>" time
    And user enters the "<To>" time of delivery
    And user clicks the create order button
    Then user sucessfully craeted the order as "<Expected>"

    Examples:
      | Latitude | Longitude | Weight | Volume | priority | Delivery | Date     | From | To   | Expected |
      | 11.11    | 23.10     | 5      | 10     | EXPRESS  | Chennai  | 12122026 | 1000 | 1200 | valid    |
