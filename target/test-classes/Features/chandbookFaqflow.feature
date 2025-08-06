Feature: Handbook faq flow

  @handbookfaqFlow
  Scenario: Successful login for level two
    Given level two user will sign in
    When level two user will create handbook faq
    Then level two user has successfully created handbook faq

  @handbookfaqFlow
  Scenario: Successful login for level one
    Given level one user will login
    When level one user click on my task
    And level one user will approve the faq by level two user

  @handbookfaqFlow
  Scenario: Successful login for level two to check their created handbook faq
    Given level two will login to check handbook faq
    When level two user click on handbook
    Then level two has created handbook faq successfuly
