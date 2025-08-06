Feature: Smart Sales

  @leadManagmentprod
  Scenario: Successful login lead managment
    Given Subscriber login for lead managment
    When click on smart sales
    And fill the form for lead managment
    And click on proceed buttor for lead managment
    Then successfully created lead managment task

  @leadManagmentprod
  Scenario: Successful login for Approver(bdr) for lead managment
    Given approver login for lead managment to check task
    When click on my task for lead managment
    And check for lead mangment task
    And click on complete button for lead managment
    Then successfully completed lead managment task

  @leadManagmentprod123
  Scenario: Successful login to close task for lead managment
    Given login for lead managment to close the task
    When click on my task for lead managment to close task
    And click on complete button for lead managment to close task
    Then successfully closed lead managment task

  @leadManagmentprod
  Scenario: Smart sales gmail body verify
    Given login for smart sales gmail body
    When click on smart sales for gmail body
    And fill the form for gmail body verify
    Then check the email body

  @leadManagmentprod
  Scenario: Verify is user did not enter any value in search box and tries to add then toaster message should display
    Given login to check toster message without filling smart sales form
    When click on smart sales for checking toster message
    And click proceed without feeling form
    Then verify toster message is displayd

  @leadManagmentprod
  Scenario: Verify after triggering the process user can change the values
    Given login and trigger the process and change values
    When fill the smart sales form and proceed to check value change
    And click complete by changing the values
    Then successfully checked the process
