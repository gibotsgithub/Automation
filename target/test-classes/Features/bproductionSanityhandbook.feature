Feature: Handbook Faq and File Upload

  @handSanity
  Scenario: Verify that when user opens handbook Co-pilot a welcome message should be displayed
    Given home page
    And click the copilot icon
    Then welcom message is displayed

  @handSanity
  Scenario: handbook(FAQ)
    Given Click on Handbook FAQ
    When Create que and Ans and proceed
    Then Created que and Ans successfully

  @handSanity
  Scenario: will check for correct ans for created que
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

  @handSanity
  Scenario: Handbook upload file process
    Given click on home
    When click on Hnabook upload button
    And fill catagory and subcatagory
    And click on choose file button
    And click on upload button
    And click on yes button
    Then File uploaded successfully

  @handSanity
  Scenario: check dms for updated file version
    Given click on home for version controll
    When click on dms for version check
    And click on handbook for version check
    And click on version button and check updated version
    Then successfully checked version

  @handSanity
  Scenario: check file edit in version controll
    Given click on home for version controll file edit
    When click on handbook upload file for edit file
    And click on choose file button to edit file
    And click on click on eys button to edit file
    And select version
    And click on save changes
    And click on upload button to proceed
    Then successfully done this step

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
