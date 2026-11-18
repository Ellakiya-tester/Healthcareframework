Feature: Medicare book appointment

  Scenario: Book a appointment
    Given user is on find a doctor page
    When user click view slot
    And user pick a date
    And user pick a time
    And user click book this slot
    And user select appointment for myself
    And user enter patient name "Sara"
    And user enter age "20"
    And user select gender "Female"
    And user enter mobile number "9876543210"
    And user enter email "sara@example.com"
    And user select visit type "New consultation"
    And user enter reason "Chest pain since two days"
    And user select payment at the hospital
    And user confirm details are correct
    And user click confirm appointment
    And user open my appointments
    Then appointment for patient "Sara" should be displayed