# RestAssuredCucumberTestProject
This project demonstrates API testing using RestAssured and Cucumber (BDD). It includes automated test scenarios for hotel reservation operations such as creating and deleting bookings on the Restful Booker  API.

Project Structure
src/test/java/com/hotelreservations
 ├── models/              # POJO classes representing request and response bodies
 │    ├── Auth.java
 │    ├── Booking.java
 │    ├── BookingDates.java
 │    └── BookingResponse.java
 │
 ├── services/            # Service and base test classes for API interactions
 │    ├── BaseTest.java
 │    └── ReservationService.java
 │
 └── steps/               # Step definitions for Cucumber scenarios
      └── ReservationSteps.java

src/test/resources/
 └── CreateBooking.feature   # Cucumber feature file defining test scenarios

🚀 Technologies Used

Java 17

RestAssured

Cucumber (BDD)

JUnit

Maven

🧠 What It Does

Generates an authentication token

Creates a new booking

Validates booking details

Deletes the booking and verifies deletion

▶️ How to Run

Clone the repository

Open the project in IntelliJ IDEA or your favorite IDE

Run the feature file or use the Cucumber runner class

View results in the console or Cucumber HTML repo
