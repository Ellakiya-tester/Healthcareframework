Feature: Medicare home screen


@Priority1
  Scenario: Search doctors from home screen
    Given user is on Medicare home screen
    When user click home menu
    And user select speciality "Cardiology"
    And user select branch "Chennai"
    And user click button "Find doctors"