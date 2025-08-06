Feature: Handbook Access Control

  @handbookAccesscontrol
  Scenario: Subscriber login and upload file and give access to user
    Given Subscriber login and upload handbook pdf file
    When upload file for access control
    And Subscriber will give access to one user
    And Click on save access control
    Then Subcriber has successfully uploaded file and gave access to one user

  @handbookAccesscontrol
  Scenario: User login and check if it has got the access
    Given user login and click on dms to check access got
    When click on dms and view the file
    Then user successfully got the access

  @handbookAccesscontrol
  Scenario: Subscriber will give access to another user from DMS
    Given Subscriber login to give access to another user from dms
    When Subscriber clicked on dms to give access to another user
    And Subscriber clicked on ownership button
    And Subscriber will give access to another user
    Then Subsciber has successfully given access to another user from DMS

  @handbookAccesscontrol
  Scenario: Another user will login to check if he got access
    Given Another user login to check if he got access
    When Another user click on dms and view the file
    Then Another user successfully got the access

  @handbookAccesscontrol
  Scenario: Should be able to give access to multiple users by selecting all users
    Given Subscriber login to give access to all users
    When Subscriber will try to upload a file and give access to all users
    And click on access controll icon
    And select all users
    Then Subsciber has successfully given access to all user

  @handbookAccesscontrol
  Scenario: Should be able to give access based on single department
    Given Subscriber login to give access based on single dept
    When Subscriber will try to upload a file and give access based on single dept
    And click on access controll icon to give access for single dept
    And select single dept
    Then Subsciber has successfully given access to single dept

  @handbookAccesscontrol
  Scenario: Verify that by default for access control can be selected
    Given Subscriber login to give by default access
    When upload file to give by default access
    Then Subscriber can give by default access
