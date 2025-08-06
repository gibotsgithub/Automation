Feature: Bhashini

  @bhashini
  Scenario: Verify that the copilot is answering in the language selected for Handbook
    Given User login and change profile language
    When click the copilot icon to ask que in selected lang
    And User verify the ans

  @bhashini
  Scenario: Verify asking in english answer should be provided in choosen language
    Given login and change your lang
    When open copilot and ask handbook que
    And verify ans got in choosen lang

  @bhashini
  Scenario: Verify asking question in choosen language answer should be provided in choosen language
    Given login to ask que in choosen language
    When open copilot and ask handbook que in choosen language
    And verify ans got in choosen lang correctly

  @bhashini
  Scenario: verify querying file and check for the answer
    Given login to ask que for pdf file
    When open copilot and ask handbook que for pdf file
    Then verify ans got properly

  @bhashini
  Scenario: verify speaker button gets disabled
    Given login and ask que for pdf file and check mike button if getting disabled
    When open copilot and ask handbook que for pdf file and click on mike disable
    And clicked on disable mike

  @bhashini
  Scenario: in profile change language to hindi
    Given login and change language to hindi
    When click on chaticon and ask que in Hindi
    And verify user ans in hindi
