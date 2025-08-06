Feature: Admin login,delete user,and user create setup wizard config

  @gmaildeleteforproduction
  Scenario: delete inbox from gmail production
    Given delete gmails for production sanity
    Then emails deleted succesufully

  @subscriberloginproduction
  Scenario: Successful admin login with valid credentials
    Given Admin is on the login page on production
    When Admin enters valid username and password
    And Admin clicks the login button
    Then Admin should be logged into the account successfully

  @suscribersignup
  Scenario: Subscriber will sign up for production sanity
    Given Subsriber is on home page production
    When Subscriber will sign up production
    Then Subscriber Signed up successfully production

  @setupwizardusercreation
  Scenario: Subscriber will sign in for setup wizard for production sanity
    Given Subscriber will enter user name and password production
    When Subscriber will log in production
    And Subscriber will create role production
    And Subscriber will create user production
    Then Subscriber done with the setup wizard production

  @createdusersignup
  Scenario: Created user signup for production sanity
    Given User will go on gmail page production
    When User will sign in gmail production
    Then User signed up successfuly production

  @gmailverification
  Scenario: clicking on collabpro for verification in production
    Given Assignee will login in prod for verification
    When Assignee will click on collab pro for gmail verification
    And Email verification on prod

  @gmailpageverification
  Scenario: email verification in production
    Given Email verification on gmail inbox on prod
    Then Email verification on gmail inbox on prod successfull
