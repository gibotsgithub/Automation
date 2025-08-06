Feature: Handbook report data check

  @handbookreportcount
  Scenario: Verify report count update for handbook faq
    Given login subscribers account and check handbook report count
    When click handbook report
    And check count handbook

  @handbookreportcountpdffile
  Scenario: Verify report count update for handbook file upload
    Given login and check handbook report count update after file upload
    When click handbook report to check file upload update count
    Then check count handbook pdf file upload
    
    
     @handbookreportcountreduce
  Scenario: Verify report count reduce if handbook file deleted
    Given login and check handbook report if file delete
    When click handbook report to check reduced count
    Then check  reducedcount handbook pdf delete

  @handbookreportdownload
  Scenario: verify downloading report for handbook
    Given login and download handbook report
    When download the handbook report
