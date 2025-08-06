Feature: Handbook upload file flow

  @leveltwouploadfile
  Scenario: Successful login for level two to upload a file
    Given level two user will sign in for uploadflow
    When level two user will create handbook upload
    Then level two user has successfully created handbook upload

  @leveloneaprovefileupload
  Scenario: Successful login for level one for uploadflow
    Given level one user will login for uploadflow
    When level one user click on my task for uploadflow
    And level one user will approve the uploadfile by level two user

  @handbookuploadFlowcheckdms
  Scenario: Successful login for level two to check their created handbook uploadfile
    Given level two will login to check handbook uploadfile
    When level two user click on handbook for uploadfile
    Then level two has created handbook uploadfile successfuly

  @levelthreecreatefileupload
  Scenario: Successful login for level three for uploadfile
    Given level three user will sign in for uploadfile
    When level three user will create handbook uploadfile
    Then level three user has successfully created handbook uploadfile

  @leveltworeviewuploadfiletask
  Scenario: Successful login for level two as a reviewer for uploadfile
    Given level two user will sign in as reviewer for uploadfile
    When level two user will check task as a reviewer and send its for approval to level one user for uploadfile
    Then level two sucessfully send data for approval to level one user for uploadfile

  @leveloneaproveuploadfiletask
  Scenario: Successful login for level one to approve task of level three user for uploadfile
    Given level one user will sign in to approve level three users task for uploadfile
    When level one user will check task as a aprover and approves it for uploadfile
    Then level one sucessfully approved level three users data for uploadfile

  @handbooksearchdms
  Scenario: Test sorting and filtering options for uploaded files
    Given login and click on handbook in dms
    When search pdf file from searchbox
    Then verify searched file is extracted from list
