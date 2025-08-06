Feature: Collabpro process and invoice creation

  @projectmanagment
  Scenario: Verify user able to assign task successufully
    Given login for level one user for project managment
    When click on project managment button
    And fill task from
    And click on proceed after filling task form
    Then level one has successfully assigned a task to level two user for project managment

  @projectmanagment
  Scenario: Verify user able to complete the task and send forward to reviewer successfully
    Given login for level two user for project managment
    When click on my task for project managment
    And complete the project managment task
    Then level two has successfully completed a task for project managment

  @projectmanagment
  Scenario: Successful login with valid credentials for Reviewer level to review the project managmnet task
    Given login for level Reviewer user for project managment task review
    When click on my task to review project managment task
    And complete the project managmnet task
    Then Reviewer level has successfully completed a project managment task received for review

  @projectmanagment
  Scenario: Verify user able to assign task yourself
    Given login for self task project managment
   When click on project managment button for self task
    And fill task from for self task
    And click on proceed after filling task form for self task
    Then successfully assigned a task to yourself for project managment

  @projectmanagment
  Scenario: User will complete the self assigned project managmnet task
    Given login user for project managment self task completion
    When click on my task to complete project managment self task
    And complete the project managmnet self task
    Then successfully completed a project managment self task received

  @projectmanagment
  Scenario: Successful login with valid credentials for invoice creation
    Given login for invoice creation
    When click on invoice creation for project managment
    And fill the invoice creation form
    And click on complete button for ivoice creation
    Then successfully filled invoice creation form for project managment

  @collabproKanbanboard
  Scenario: Verify kanban board to be displayed as microprocess
    Given login to check project managment kanban board process
    When click on canban board

  @collabproKanbanboard
  Scenario: Verify when kanban is opened, dropdown options of that related process is displayed
    Given login to check project managment related process is displyed
    When verify that related process is displayed

  @collabproKanbanboard
  Scenario: Verify when dropdown options are clicked all columns are related to the option selected
    Given login to select dropdown n all columns are selected
    When verify select drowpdown n all columns are selected

  @collabproKanbanboard
  Scenario: Verify user is able to select priority option from drowpdown
    Given login to check if priority option can be selected
    When verify user able to select priority option from dropdown

  @collabproKanbanboard
  Scenario: Verify user is able to drag and drop task from one column to another
    Given login to check drag and drop task in kanban board
    When verify user able to drag and drop selected task in kanban board

  @collabproKanbanboard
  Scenario: Verify all dropdown fields are listed as options
    Given login to check all dropdown fields are listed
    When verify all dropdown fields are listed

  @collabproKanbanboard
  Scenario: Verify user is able to edit task card
    Given login to edit task card from kanban board
    When verify task is edited from kanban

  @collabproKanbanboard
  Scenario: Verify dropdown search functionality filters fields correctly
    Given login and check search functionslity in kanban board
    When verify search functionality in kanban is working

  @collabproKanbanboard1234
  Scenario: Verify My task, task created by me, My team and My department options are displayed
    Given login and check my task task created by me options are displayed
    When verify all these options are displayed

  @collabproKanbanboard
  Scenario: Verify My task, task created by me, My team and My department options when selected columns are displayed for selected options
    Given login and select my team option
    When verify after selecting My Team its related columns are displayed
