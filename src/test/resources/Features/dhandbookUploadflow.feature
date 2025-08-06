Feature: Handbook upload file flow

  @handbookuploadFlow
  Scenario: Successful login for level two to upload a file
    Given level two user will sign in for uploadflow
    When level two user will create handbook upload
    Then level two user has successfully created handbook upload

  @handbookuploadFlow
  Scenario: Successful login for level one for uploadflow
    Given level one user will login for uploadflow
    When level one user click on my task for uploadflow
    And level one user will approve the uploadfile by level two user

  @handbookuploadFlow1234
  Scenario: Successful login for level two to check their created handbook uploadfile
    Given level two will login to check handbook uploadfile
    When level two user click on handbook for uploadfile
    Then level two has created handbook uploadfile successfuly
