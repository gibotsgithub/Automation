Feature: Campaign Managment

  @campaignmanagment
  Scenario: Successful login with valid credentials for campaign managment email
    Given login for campaign managment
    When Click on campaign managment
    And fill the form for campaign managment
    Then successfully completed campaign managment

  @campaignmanagment
  Scenario: Successful login with valid credentials for campaign managment whatsup
    Given login for campaign managment whatsup
    When Click on my task whatsup
    And click on complete whatsup
    Then successfully completed campaign managment whatup

  @cmpnegative
  Scenario: Try to submit the form without adding any content in the editor and ensure the system shows a relevant error message.
    Given login and submit cmp form without adding any content
    When click proceed button
    And check err msg

  @cmpnegative
  Scenario: Try to submit the form without adding any content in the camp email screen
    Given login and submit cmp form without adding any content in camp email screen
    When click complete button in email screen
    And check err msg in camp email screen

  @cmpnegative
  Scenario: Try to submit the lead sreen without selecting any lead
    Given login and submit cmp form without adding any lead in lead screen
    When click proceed button in lead screen
    And check err msg in camp lead screen

  @cmpnegative
  Scenario: Try to submit the camp main screen without feeling mandatory fields
    Given login and submit cmp main screen without feeling mandatory fields
    When click complete button in cam main screen
    And check err msg in camp main screen
