Feature: SmartAp

  @idpProcess
  Scenario: Successful login for Subscriber for Idp enable tally false
    Given Subscriber login for Idp
    When click on multiupload genAi
    And click on choose file button for idpprocess
    And click on upload file button for idpprocess
    Then done with upload file for idpprocess

  @idpProcess
  Scenario: Subscriber will extract invoice data for enable tally false
    Given Subscriber login for Idp invoice loading
    When click on mytask for idpprocess
    And click on view icon for invoice task check
    And check uploaded invoice details
    And click on save and continue idp invoice
    Then invoice uploaded successfully

  @idpProcess123456
  Scenario: Successful login for Subscriber for Idp enable tally true
    Given Subscriber login for smart ap enable tally true
    When click on setup wizard to make tally value true
    And select smart ap extraction
    And enter true value in enable tally input box
    Then done with enable tally true

  @idpProcess
  Scenario: Successful login for smart Ap enable tally true invoice upload
    Given User login for invoice upload

  @idpProcess
  Scenario: check the tally cloud for updated entry
    Given login tally cloud to check updated entry

  #new flow
  @idpProcess
  Scenario: Add company in company gstn list
    Given login for comapany gstn add
    When from setup wizard add comapany gstn
    Then successfully added company gstn

  @idpProcess
  Scenario: upload invoice
    Given login and upload invoice smart ap
    When upload invoice smart api
    Then successfully uploaded invoice smart ap

  @idpProcess
  Scenario: invoice extraction and tally upload
    Given login and check extraction
    When check invoice extraction process
    Then successfully uploaded into tally

  @idpProcess
  Scenario: While running smart ap if Tally is off an error should appear Tally is not running.
    Given login and trigger the process to check tally not running
    Then successfully tally not runnig

  @idpProcess
  Scenario: Verify cancel buton is working on view screen
    Given login and check cancel button working
    Then successfully checked cancel button working

  @idpProcess
  Scenario: download tally utility
    Given login and download tally utility
    Then successfully checked tally utility can be downloaded

  @idpProcess
  Scenario: Add a duplicate company name with GST–Should show an error or merge logic
    Given login and add duplicate comapany
    When add same company with gstn
    Then successfully checked duplicate company gives error

  @idpProcess
  Scenario: Verify view invoice button
    Given login and click view invoice
    When click on view invoice button
    Then successfully checked view invoice button
