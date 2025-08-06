Feature: Project Managment (collabpro)

  @projectmanagmentsetupwizard
  Scenario: Subscriber will set a hrs charges for project managment in setup wizard
    Given subscriber will login for setting hrs charges project managment
    When subscriber will click on setup wizard for setting charges
    And click on project managment in setup wizard
    And set the values for project managmnet
    Then subscriber has successfully added hrs charges for project managment

  @projectmanagmentlevel1
  Scenario: Successful login with valid credentials for one level
    Given login for level one user for project managment
    When click on project managment button
    And fill task from
    And click on proceed after filling task form
    Then level one has successfully assigned a task to level two user for project managment

  @projectmanagmentlevel2
  Scenario: Verify user able to complete the task and send forward to reviewer successfully
    Given login for level two user for project managment
    When click on my task for project managment
    And complete the project managment task
    Then level two has successfully completed a task for project managment

  @projectmanagmentlevel3
  Scenario: Successful login with valid credentials for task completion from reviewers side
    Given login for level reviewer user for collabpro
    When click on my task for collabpro from reviewers side
    And complete the collabpro task from reviewers side
    Then reviewer has successfully completed a task for collabpro

  @noHeadless
  Scenario: email verification for task link in production
    Given Email verification on gmail inbox to check task link
    Then Email verification for task link on gmail inbox on stage successfull

  @selftaskassignment
  Scenario: Successful login for self task assignment
    Given login for subscriber for self task project managment
    When click on project managment button to assign self task
    And fill self task assign form
    And click on proceed after filling self task form
    Then subscriber successfully assigned a self task

  @projectmanagmentaddnewbutton
  Scenario: Verify when user select the Add New button to assign task immidatly after first task assigned
    Given login for subscriber for simulteneous two task assignment
    When click on project managment button to assign two task
    And fill task assign form for two task
    And click on proceed after filling two task form
    Then subscriber successfully checked add new button

  @projectmanagmentassignnote
  Scenario: Successful login to assign notes while task creation
    Given login to create one project mngnt task with notes
    When click on project managment button to add notes
    And fill task from and add notes
    And click on proceed after filling task form with adding notes
    Then Successfully added notes while creating a task

  @projectmanagmentuseraddnotes
  Scenario: Verify user able to add notes whileforwarding to reviewer
    Given login for level two user for project managment and add notes
    When click on my task for project managment to add notes
    And complete the project managment task with adding notes

  @projectmanagmentverifyaddednotes
  Scenario: Successful login with valid credentials to check notes from reviewers side
    Given login for Reviewer user for project managment task notes
    When click on my task to check notes project managment task
    And complete the project managmnet task after checking notes

  @tasktocheckrejection
  Scenario: Successful login with valid credentials to check rejection functionality
    Given Subscribers login for task assign to one of the user
    When click on project managment button checking rejection functionality
    And fill task from checking rejection
    And click on proceed after filling task form to check rejection

  @assigneesendtasktoreview
  Scenario: user will forward his task to reviewer
    Given login for level two user for project managment and forward the task to reviewer
    When click on my task for project managment to forward the task
    And complete the project managment task and forward it

  @reviwerrejecttask
  Scenario: reviewer will reject the task
    Given reviewer login and reject the task
    When click on my task for project managment to reject the task
    And complete the project managment task and forward back to user

  @metadatasearchstatusvalue
  Scenario: metadata search functionality using status value
    Given login and check search functinality in metadata
    When click setupwizard and check status
    Then check searched status fetced in searchbar

  @metadatasearchordervalue
  Scenario: metadata search functionality using order value
    Given login and check search functinality in metadata for order value
    When click setupwizard and check search with order
    Then check searched order fetced in searchbar

  
    
     @deletemetadatavalue
  Scenario: delete one value from metadata
    Given login to delete value from metadata
    When click setupwizard and delete value from metadata
    Then checked value can be deleted

  #collabpro_kanban
  @collabproKanbanboard
  Scenario: create task to check kanban
    Given login and assign a task to check canban
    When assign a task for kanban process check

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

  @collabproKanbanboard
  Scenario: Verify My task, task created by me, My team and My department options are displayed
    Given login and check my task task created by me options are displayed
    When verify all these options are displayed

  @collabproKanbanboard
  Scenario: Verify My task, task created by me, My team and My department options when selected columns are displayed for selected options
    Given login and select my team option
    When verify after selecting My Team its related columns are displayed

  @collabproKanbanboard
  Scenario: Verify that multiple selected items can be dragged and dropped into a valid target area
    Given login and try multiple drag and drop
    When verify multiple items can be drag and droped
