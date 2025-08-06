Feature: Handbook faq approval flow

  @handbookfaqFlowusercreate
  Scenario: Successful login for Subscriber
    Given Subscriber login for handbook faq
    When click on setupwizard button
    And add roles for handbook faq flow
    And subscriber will add approver and reviewer level
    And add users for handbook flow
    Then subscriber have successfully added users and their roles

  @secondusersignup
  Scenario: level two user go on their mail and register yourself
    Given level two user is on gmail page
    When level two user sign in to gmail
    Then level two user has sucessfully signed up

  @thirdusersignup
  Scenario: level three user go on their mail and register yourself
    Given level three user is on gmail page
    When level three user sign in to gmail
    Then level three user has sucessfully signed up

  @leveltwocreatefaq
  Scenario: Successful login for level two
    Given level two user will sign in
    When level two user will create handbook faq
    Then level two user has successfully created handbook faq

  @leveloneaprovetask
  Scenario: Successful login for level one
    Given level one user will login
    When level one user click on my task
    And level one user will approve the faq by level two user

  @checkfaqindms
  Scenario: Successful login for level two to check their created handbook faq
    Given level two will login to check handbook faq
    When level two user click on handbook
    Then level two has created handbook faq successfuly

  @levelthreecreatefaq
  Scenario: Successful login for level three
    Given level three user will sign in
    When level three user will create handbook faq
    Then level three user has successfully created handbook faq

  @leveltworeviewer
  Scenario: Successful login for level two as a reviewer
    Given level two user will sign in as reviewer
    When level two user will check task as a reviewer and send its for approval to level one user
    Then level two sucessfully send data for approval to level one user

  @leveloneaprovetask2
  Scenario: Successful login for level one to approve task of level three user
    Given level one user will sign in to approve level three users task
    When level one user will check task as a aprover and approves it
    Then level one sucessfully approved level three users data
