Feature: Handbook faq and file upload

  @copilotwelcomemessage
  Scenario: Verify that when user opens handbook Co-pilot a welcome message should be displayed
    Given home page
    And click the copilot icon
    Then welcom message is displayed

  @handbookFAQcreate
  Scenario: handbook(FAQ)
    Given Click on Handbook FAQ
    When Create que and Ans and proceed
    Then Created que and Ans successfully

  @handSanity
  Scenario: will check access handbook easilyvthrough Co-pilot
    Given click on handbook copiolot
    Then user is able to access handbook easilyvthrough Co-pilot

  @handSanity
  Scenario: Verify that user is able enter a question in text field of Co-pilot
    Given Ask your que
    Then user entered question successfully

  @handSanity
  Scenario: verify that send button is working in copiolot
    Given verify that send button is working in copiolot
    And click on submit button
    Then submit button clicked successfully

  @handSanity
  Scenario: Verify the answer to user is in simple form and understandable
    Given login to get answer
    And scroll copilot
    And get the ans string
    Then got correct ans

  @handSanity
  Scenario: Verify that user is able to clear the question typed
    Given login to type a question
    And type a question
    And clear a question
    Then typed question cleared successfully

  @handSanityuploadfile
  Scenario: Handbook upload file process
    Given click on home
    When click on Hnabook upload button
    And fill catagory and subcatagory
    And click on choose file button
    And click on upload button
    Then File uploaded successfully

  @noHeadless
  Scenario: verify that mail has to be received after uploading documents
    Given login to gmail account
    Then uploaded file is present in inbox

  @handSanity
  Scenario: In Documents, should be able to view it by opening the file
    Given click on doc
    When click on handbk drpdwn
    And click on view button
    Then file viwed successfully

  @handSanity
  Scenario: Ask query--What are the elements of Dress code policy
    Given login to ask a dress code que
    When type a que
    And submit a que
    Then got the ans related to dress code policy

  @handSanity
  Scenario: download the uploaded file
    Given login to download file
    Then file downloaded successfully

  @handSanity
  Scenario: In Documents, should be able to delete the file
    Given click the document
    When click the handbook dropdown
    And click on delete button
    Then file deleted successfully

  @handwordfile
  Scenario: Handbook word file upload file process
    Given click home to upload word file
    When click on Handbook upload button
    And fill catagory and subcatagory to upload word file
    And click choose file button
    And click upload button
    Then File uploaded

  @cancelbuttoninuploadfile
  Scenario: Ensure that the Cancel button clears the selected file
    Given login and check cancel button during file upload
    When click on Handbook upload button to check cancel button
    And fill catagory and subcatagory to upload file for cancel button check
    And click choose file button to check cancel button
    Then verify cancel button clicked

  @multiuploadfiles
  Scenario: Verify that multiple files upload successfully when multi-file upload is supported
    Given login to check multiupload file
    When click on Handbook upload button to check multiupload file
    And fill catagory and subcatagory to check multiupload file
    And click choose file button to multiupload file
    Then verify multiupload files can be done

  @lockedfileupload
  Scenario: Verify that password for locked file is correct
    Given login to check locked file upload
    When click on Handbook upload button to check locked file upload
    And fill catagory and subcatagory to check locked file upload
    And click choose file button to locked file upload
    Then verify locked file upload can be done
