Feature: Content creation-Video

  @contentcreationVideo
  Scenario: Successful login with valid credentials for content creation-video
    Given login for content creation-video
    When Click on content creation-video
    And fill the form for content creation video
    Then successfully completed content creation video

  @contentcreationVideo
  Scenario: Successful login with valid credentials for content creation-video check in my task
    Given login for content creation-video to check my task
    When Click on my task for video creation
   
