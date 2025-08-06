Feature: Smart Sales(kanban_board)

  #SMART_SALES_KANBAN_BOARD
  @smartsalesKanbanboard
  Scenario: Verify kanban board to be displayed as microprocess
    Given login to check smart sales kanban board process
    When click on smart sales canban board

  @smartsalesKanbanboard
  Scenario: Verify when kanban is opened, dropdown options of that related process is displayed
    Given login to check smart sales related process is displyed
    When verify that smart sales related process is displayed

  @smartsalesKanbanboard
  Scenario: Verify when dropdown options are clicked all columns are related to the option selected
    Given login to select dropdown n all columns are selected for smart sales
    When verify select drowpdown n all columns are selected for smart sales

  @smartsalesKanbanboard
  Scenario: Verify user is able to select BDR option from drowpdown
    Given login to check if BDR option can be selected for samrt sales
    When verify user able to select BDR option from dropdown for smart sales

  @smartsalesKanbanboard
  Scenario: Verify user is able to drag and drop task from one column to another
    Given login to check drag and drop task in smart sales kanban board
    When verify user able to drag and drop selected task in smart sales kanban board

  @smartsalesKanbanboard
  Scenario: Verify all dropdown fields are listed as options
    Given login to check all dropdown fields are listed for smart sales
    When verify all dropdown fields are listed for smart sales

  @smartsalesKanbanboard
  Scenario: Verify user is able to edit task card
    Given login to edit task card from smart sales kanban board
    When verify task is edited from smart sales kanban

  @smartsalesKanbanboard
  Scenario: Verify dropdown search functionality filters fields correctly
    Given login and check search functionslity in smart sales kanban board
    When verify search functionality in smart sales kanban is working

  @smartsalesKanbanboard
  Scenario: Verify My task, task created by me, My team and My department options are displayed
    Given login and check my task task created by me options are displayed for smart sales
    When verify all these options are displayed for smart sales

  @smartsalesKanbanboard
  Scenario: Verify My task, task created by me, My team and My department options when selected columns are displayed for selected options
    Given login and select my team option for smart sales
    When verify after selecting My Team its related columns are displayed for smart sales
