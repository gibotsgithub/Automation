Feature: HelpTour

  @helptourFlowproduction
  Scenario: Successful login for Subscriber for helptour production
    Given Subscriber login for help tour production
    And click on managment production
    And check all flow on managment production
    And click on collapro to check helptour production
    And check all flow on collabpro production
    And click on setupwizard to check helptour production
    And check all flow on setupwizzard production
    Then help tour working in production
