Feature: smartSales report data check

  @smartsalesreportcount
  Scenario: Verify report count
    Given login subscribers account and check report count for smart sales
    When click smart sales report
    And check count smart sales

  @smartsalesreportdownload
  Scenario: verify downloading report smart sales
    Given login and download report smart sales
    When download the report smart sales

  @smartsalesmyleadsReportDetails
  Scenario: verify my leads Report Details
    Given login and check my leads Report Details smart sales
    When verify the data details smart sales

  @smartsalescheckupdatedcount
  Scenario: Verify report count updated
    Given login subscribers account and check report count updated smart sales
    When click smart sales report to check update count
    And check count update smart sales
