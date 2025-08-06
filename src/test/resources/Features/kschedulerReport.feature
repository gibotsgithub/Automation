Feature: Schedular Report

  @schedularReport
  Scenario: Successful login with valid credentials for schedule report
    Given login to schedule a report
    When click collabpro process to schedule its report
    And click on schedular report
    And fill up the schedular form
    And click on save to schedule a report
    Then Report sceduled successfully

    
    @schedularReport
  Scenario: Successful login with valid credentials for schedule weekely report
    Given login to schedule a weekely report
    When click collabpro process to schedule its weekely report
    And click on collabpro schedular report
    And fill up the schedular report form
    And click on save button to schedule a report
    Then Report sceduled successfully message should display