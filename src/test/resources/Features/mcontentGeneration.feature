Feature: Content Generation

  @contentGenerationmetadatasetup
  Scenario: Successful login with valid credentials for content Generation meta data setup
    Given level two login for content generation meta data setup
    When Click on content creation
    And Add solutions meta data
    Then successfully added meta data for content generation

  @contentGenerationtriggerprocess
  Scenario: Successful login with valid credentials for content Generation
    Given level two login for content generation
    When Click on content generation
    And fill up the content generation form
    Then successfully created content generation

  @contentGenerationtaskapprove
  Scenario: Successful login with valid credentials for content Generation approve task
    Given level one login for content generation task approval
    When Click on my task for content generation
    And Approve and proceed the content generation task
    Then successfully approved content generation task
