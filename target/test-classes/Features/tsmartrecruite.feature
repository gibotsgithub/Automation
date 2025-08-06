Feature: Smart recruite

  @smartrecruite
  Scenario: Successful login for hiring manager to create request
    Given Hiring manager login to create job request
    When click on job posting
    And fill job title no of opening
    And Upload JD
    And select mandatory skills

  @smartrecruite
  Scenario: HR will upload resumes
    Given login for hr to upload resume
    When upload resumes

  @smartrecruite123
  Scenario: Successful login for HR to run smart recruite process
    Given login for hr to start smart recruite
    When accept reject resume

  @firstroundinterview
  Scenario: Successful login for round first interview
    Given first round interviewer login successfully
    When open assigned interview task from Queued Tasks
    And assign selected interview task to yourself

  @firstroundinerview1
  Scenario: Successful login for round first candidate first
    Given first round first candidate interviewer login successfully
    When open assigned interview task from my task
    And take interview for each candidate
    And take interview for second candidate

  @secondroundinterview
  Scenario: Successful login for round second candidate first
    Given second round interviewer login successfully
    When open assigned interview task from queued task for second round
    And take interview for the condidate for second round
    And complte the interview

  @finalround
  Scenario: Successful login for round final
    Given final round interviewer login successfully
    When open assigned interview task from queued task for final round
    And take interview for the condidate for final round
    And complte the final interview round

  @HRfinalselection
  Scenario: HR will finalize candidate selection
    Given HR login to finalize candidates selection
    When Candidate traker click
    And open task to finalize candidate
    Then successfully selection done from HR side

  @selectedcandidateinreport
  Scenario: check selected candidate name is in dashboard report
    Given HR login and check selected candidate in report dashboard
    When click smart recruite dashboard
    And verify selected candidate name present in report dashboard
    Then successfully verified selected candidate name present in report dashboard
