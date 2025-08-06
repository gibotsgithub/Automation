Feature: Managment report data check

  @reportdownload
  Scenario: verify downloading managment report
    Given login and download  managment report
    When download the  managment report report

  @userEngagmentreportdetails
  Scenario: verify Pending Tasks Report Details - MyTeam data details
    Given login and check Pending Tasks Report Details-MyTeam data details
    When verify the data details
