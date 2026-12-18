
Feature: To Verify the Functionalities of the RouteIQ Application

  Background:
    Given User Launches the application
    Then User Sucessfully lauches application

  Scenario Outline: Login Scenario
    When user clicks the guest option in the dashboard
    And user clicks the 2FA view option
    And user clicks yes option
    Then logout sucessfull
    And  user enters the "<OrganisationCode>" in the organisation code field
    And user enters the "<WorkEmail>" in the mail field
    And user eners the "<Password>" in the password field
    And user clicks the sign in Button
    Then user logged in sucessfully as "<Expected>"
    And user clicks the launch button
    Then User Navigates to Dashboard

    Examples:
      | OrganisationCode | WorkEmail                 | Password      | Expected |
      | MAH-LOGIX        | testingteamkiaq@gmail.com | Testing@123456 | valid    |


 