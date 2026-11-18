Feature: MediCare Lab reports

  Scenario: Search and filter lab reports
    Given user is on Lab reports screen
    When user search report "Cardiology"
    And user select report type "Cardiology"
    And user select status "In progress"