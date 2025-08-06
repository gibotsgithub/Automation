Feature: ChatGenie file upload flow

  @ChatGenieFileupload
  Scenario: Successful login with valid credentials for chatgenie file upload
    Given login for chatgenie file upload
    When click on file upload chatgenie
    And select cat and subcat for file upload chatgenie
    And click on choose file for chatgenie
    And click on upload button in chatgenie
    Then successfully uploaded chatgenie file

  @ChatGenieFileapprovetask
  Scenario: Verify approvar will approve the file upload task of user
    Given login of approver to approve file upload task
    When click my task to approver chatgenie file upload
    And select approve dropdown
    And click on complete to approve file upload task for chatgenie

  @ChatGenieFile
  Scenario: Verify uploader will view the file in dms
    Given login to view uploaded file present in dms
    When click on dms button to view pdf file
    And click on view eys button to view file
