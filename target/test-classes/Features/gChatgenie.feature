Feature: ChatGenie

  @ChatGenie
  Scenario: Successful login with valid credentials for chatgenie code copy
    Given login for chatgenie
    When click on setup wizard for chatgenie
    And click on chatlogin to copy code
    And click on copy code
    Then successfully copied chatgenie code

  @ChatGenie
  Scenario: login for creating queAns for chatgenie
    Given login for creating queAns chatgenie
    When click on chatGenie button
    And create QueAns for chatGenie
    And click on proceed button in chat genie form
    Then successfully created chatgenie QueAns

  @ChatGenie
  Scenario: login for approving queAns for chatgenie
    Given login for approving queAns chatgenie
    When level one user click on my task for chatginie
    And level one user will approve the chat faq by level two user

  @ChatGenie
  Scenario: Added faq should be displayed in Dms
    Given login to chech faq in dms
    When click on dms
    And click on chatgenie to check faq
    And click on view button to check faq
    Then successfully viewd created faq in DMS

  @ChatGenie
  Scenario: downloading chat faq from dms
    Given login to download created chatfaq
    When click on dms to download chat faq
    And select chatgenie to download the chatfaq
    And click on download button to download chatfaq
    Then successfully downloaded the chatfaq

  @ChatGenie
  Scenario: deleting chat faq from dms
    Given login to delete chatfaq from dms
    When click on dms to delete chat faq
    And select chatgenie from dms
    And click on delete icon

  @ChatGenie
  Scenario: Verify that error message is displayed if Sub category is not filled
    Given login to check error msg when sub cat not filled
    When click on chat genie to check err msg
    And deleberately dont select sub cat field
    Then successfully checked the err msg

  @ChatGenie
  Scenario: verify close button is working
    Given login to check close btn working
    When click chatgenie to chk cls btn
    And click on close btn

  @ChatGenie
  Scenario: verify add new btn wrking
    Given login to check add new clickable
    When click chat genie to check add new btn
    And click add new btn

  @ChatGenie
  Scenario: Verify that when reviewer Selects revise, the FAQ will be sent back to Person adding FAQ
    Given login to revise a chat faq
    When click my task to revise
    And revise the task

  @ChatGenie
  Scenario: Verify that when reviewer Selects Approve, the FAQ will be approved
    Given login to check revised que in my task
    When click on my task to check revised que
    And send back revised task for approval

  @ChatGenie
  Scenario: Approver should be able to select refuse the FAQ will be rejected
    Given Approver login to reject chat faq
    When click my task to refuse chatque
    And select reject dropdown
    Then reject the task

  @ChatGenie
  Scenario: Ask a que with que mark in chatgenie copilot
    Given user login to ask que in chatgenie copilot
    When click on make a wish icon
    And type your que in input box
    And verify your answer
    Then successfully verified the ans

  @ChatGenie
  Scenario: Ask a que without que mark in chatgenie copilot
    Given user login to ask que without que mark in chatgenie copilot
    When click on make a wish icon to check without que mark
    And type your que without que mark in input box
    And verify your answer for without que mark
    Then successfully verified the ans for without que mark

  @ChatGenie
  Scenario: Ask a que by changing language in chatgenie copilot
    Given user login to ask by changing language in chatgenie copilot
    When click on make a wish icon to check by changing language
    And type your que by changing language in input box
    And verify your answer for by changing language
    Then successfully verified the ans for by changing language

  @ChatGenie
  Scenario: Ask a que to verify link in chatgenie copilot
    Given user login to verify link in chatgenie copilot
    When click on make a wish icon to check link
    And type your que in input box to check link
    And click the link
    Then successfully verified the link

  @chatgeniediffsite
  Scenario: Successful login for Subscriber for chatgeniediffsite
    Given checking chatgenie response from different site
    When verify the ans given by chatgenie
