Feature: bulk upload collabpro and smart sales

  #COLLABPRO_BULK_UPLOAD
  @collabprobulkupload
  Scenario: Verify that the Excel template is downloadable
    Given login for bulk upload template download
    When click on download sheet

  @collabprobulkupload
  Scenario: Upload a file provided template.
    Given login for bulk upload csv file
    When click on upload feeled sheet

  @collabprobulkupload
  Scenario: check the uploaded file
    Given login to check uploaded file
    When check uploaded bulk file

  @collabprobulkupload
  Scenario: check the uploaded file task in my task
    Given login to check uploaded file task in my task
    When check uploaded bulk file task in my task

  @collabprobulkupload
  Scenario: Verify that an empty template does not upload successfully
    Given login to check empty template upload fail
    When empty template should be failed to upload

  @collabprobulkupload
  Scenario: Verify invalid Excel sheet names throw errors during upload
    Given login to check invalid excel sheet name template upload fail
    When invalid sheet name template should be failed to upload

  @collabprobulkupload
  Scenario: Verify that system shows number of successful and failed rows
    Given login n check number of successfull n failed rows
    When Verify number of successfull n failed rows

  #SMARTSALES_BULK_UPLOAD
  @smartsalesbulkupload
  Scenario: Verify that the Excel template is downloadable in smart sales
    Given login for bulk upload template download smart sales
    When click on download sheet smart sales

  @smartsalesbulkupload
  Scenario: Upload a file provided template smart sales
    Given login for bulk upload csv file smart sales
    When click on upload feeled sheet smart sales

  @smartsalesbulkupload
  Scenario: check the uploaded file smart sales
    Given login to check uploaded file smart sales
    When check uploaded bulk file smart sales

  @smartsalesbulkupload
  Scenario: check the uploaded file task in my task smart sales
    Given login to check uploaded file task in my task smart sales
    When check uploaded bulk file task in my task smart sales

  @smartsalesbulkupload1234
  Scenario: Verify that system shows number of successful and failed rows
    Given login n check number of successfull n failed rows smart sales
    When Verify number of successfull n failed rows smart sales
