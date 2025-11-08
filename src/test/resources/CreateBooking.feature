Feature: I can create a reservation as a user

  Scenario: The user can create and delete a hotel reservation
    Given the user creates a new reservation
    And the user provides the necessary information for the reservation
    When user creates the hotel reservation
    Then the reservation is successfully created
    And the user deletes the reservation




