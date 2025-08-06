Feature: Admin login,delete user, and setup wizard config

  @productionSanitycollabpro
  Scenario: Successful login with valid credentials for production sanity
    Given Admin in on the login page production
    When Admin will enter username and password production
    And Admin will click the login button production
    And Admin should be logged in to the account production
    And delete subscriber production
    Then Subscriber deleted successfully production

  @productionSanitycollabpro
  Scenario: Subscriber will sign up for production sanity
    Given Subsriber is on home page production
    When Subscriber will sign up production
    Then Subscriber Signed up successfully production

  @productionSanitycollabpro
  Scenario: Subscriber will sign in for setup wizard for production sanity
    Given Subscriber will enter user name and password production
    When Subscriber will log in production
    And Subscriber will create role production
    And Subscriber will create user production
    Then Subscriber done with the setup wizard production

  @productionSanitycollabpro
  Scenario: Created user signup for production sanity
    Given User will go on gmail page production
    When User will sign in gmail production
    Then User signed up successfuly production

  @productionSanitycollabpro
  Scenario: email verification in production
    Given Assignee will login in prod for verification
    When Assignee will click on collab pro for gmail verification
    And Email verification on prod
    And Email verification on gmail inbox on prod

  @productionSanitycollabpro
  Scenario: collabpro process for production sanity
    Given Assignee will login to assign a task for created user in prod
    When Assignee will click on collab pro production
    Then Assignee has successfully assigned task to the user production

  @productionSanitycollabpro
  Scenario: collabpro process for production sanity self task assignment
    Given Assignee will login production self task assignment
    When Assignee will click on collab pro production self task
    And Assignee will assign task to himself in production
    Then Assignee has successfully assigned task himself in production

  @productionSanitycollabpro
  Scenario: User will send task for review for production sanity
    Given User will go on home page production
    When User will sign in production
    And User will send task for review production

  @productionSanitycollabpro
  Scenario: Assignee will approve and reject the task for production sanity
    Given Assignee will login for task check production
    When Assignee will approve the task production
    And Assignee will reject the task production

  @productionSanitycollabpro
  Scenario: User will complete a rejected task for production sanity
    Given User will go on home page production to complete rejected task
    When User will sign in production to complete rejected task
    And User will complete the rejected task in production

  @productionSanitycollabpro
  Scenario: Assignee will dowload reports for production sanity
    Given download reports production
