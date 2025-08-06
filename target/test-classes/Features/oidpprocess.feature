Feature: SmartAp

  @idpProcess
  Scenario: Successful login for Subscriber for Idp
    Given Subscriber login for Idp
    When click on multiupload genAi
    And click on choose file button for idpprocess
    And click on upload file button for idpprocess
    Then done with upload file for idpprocess

  @idpProcess
  Scenario: Subscriber will extract invoice data
    Given Subscriber login for Idp invoice loading
    When click on mytask for idpprocess
    And click on view icon for invoice task check
    And check uploaded invoice details
    And click on save and continue idp invoice
    Then invoice uploaded successfully
