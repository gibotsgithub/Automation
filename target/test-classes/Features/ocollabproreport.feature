Feature: Colabpro report data check

  @reportcount
  Scenario: Verify report count
    Given login subscribers account and check report count
    When click collabpro report
    And check count

  @reportdownload
  Scenario: verify downloading report
    Given login and download report
    When download the report

  @PendingTasksReportDetails-MyTeam
  Scenario: verify Pending Tasks Report Details - MyTeam data details
    Given login and check Pending Tasks Report Details-MyTeam data details
    When verify the data details

  @checkupdatedcount123
  Scenario: Verify report count updated
    Given login subscribers account and check report count updated
    When click collabpro report to check update count
    And check count update
