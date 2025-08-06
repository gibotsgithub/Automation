Feature: Copilot Question Answering check

  @Copilot
  Scenario: Successful login with valid credentials copilot questioning
    Given login for copilot questioning
    When click on copilot button
    And select collabpro from copilot questionning
    And type your collabpro question
    And check answer got

  @Copilot
  Scenario: Ask que Display inprogress task
    Given login for copilot inprogress task
    When click on copilot button for inprogress task
    And select collabpro from copilot for inprogress task
    And type your collabpro question display inprogress task
    And check answer got for inprogress task

  @Copilot
  Scenario: Ask que Display Deepa completed task
    Given Deepa login for copilot completed task
    When click on copilot button for completed task
    And select collabpro from copilot for completed task task
    And type your collabpro question display Deepa completed task
    And check answer got for Deepa completed task

  @Copilot
  Scenario: Successful login with valid credentials handbook questioning
    Given login for handbook questioning
    When click on copilot for handbook questionning
    And select handbook from copilot questionning
    And type your handbook question
    And check answer got for handbook

  @Copilot
  Scenario: Successful login with valid credentials handbook second questioning
    Given login for handbook second questioning
    When click on copilot for handbook second questionning
    And select handbook from copilot second questionning
    And type your handbook second question
    And check answer got for handbook second que
