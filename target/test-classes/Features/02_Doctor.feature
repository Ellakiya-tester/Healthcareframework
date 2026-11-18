Feature: Medicare find a doctor screen

@Priority2
  Scenario: Filter doctors on find a doctor page
    Given user is on find a doctor page
    When user select sort by "Fee: low to high"
    And user select filter speciality "Cardiology"
    And user select branch name "Chennai"
    And user move fee slider left 3 times
    And user select experience "10 years and above"
    And user select rating 4.5 and above
    And user click clear all filters