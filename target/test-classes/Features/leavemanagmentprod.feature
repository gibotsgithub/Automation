Feature: HRM

  @HRM
  Scenario: Successful login for Subscriber for HRM
    Given Subscriber login for HRM
    When click on HRM
    And click leave Type field select type
    And click leave category field select category
    And click From date field select leave start date
    And click To date field select leave end date
    And click leave reason field type leave reason
    And click on Submit

  #@HRM
  Scenario: Successful login Approver level for HRM
    Given Approver login for HRM
    When click on Mytask
    And click HRM Review on mytask list
    And click checkbox Approver
    Then click on complete

  #@HRM
  Scenario: Successful logout for HRM
    Given Subscriber logout for HRM
    When click on HRM for cancel
    Then click on cancel leave apply

  #@HRM
  Scenario: Successful logout for HRM
    Given Subscriber close the HRM for when click Cross icon
    When click on HRM for prod
    Then click on cross icon

  #@HRM
  Scenario: Successful login for HRM
    Given Subscriber login HRM on prod
    When click HRM
    And fill all the required fields
    Then click Addnew remove the filled inputs on HRM

  #check after
  #@HRM
  Scenario: Successful login for HRM
    Given Subscriber login HRM
    When clickHRM to check days text fields
    Then select dates in long gap

  #check after
  #@HRM
  Scenario: Successful login for HRM
    Given Subscriber login HRM for days field
    When select HRM to check days textBox
    And pick from date and to date
    Then check days text box will give numeric value

  #work fine
  #@HRM
  Scenario: Successful login for HRM
    Given User login HRM
    When click HRM do not fill the dates
    And check err msg hrm
    Then finally we get error message

  #check after
  #@HRM
  Scenario: Successful login for HRM
    Given user login for HRM
    When leave to fill leave description
    Then finally we recevie error message

  #not workin
  #@HRM
  Scenario: Successful login for HRM
    Given login HRM Process
    When apply leave for one year
    Then One year leave accepted

  #work fine
  #@HRM
  Scenario: Successful login for HRM
    Given login LM Process
    When give all required inputs
    And agin click HRM process the old inputs are not show
    Then finally close the cross icon

  #@HRM
  Scenario: Successful login for HRM
    Given once login was done
    When pls goto HRM process and fill the form
    Then submits the form successfully
