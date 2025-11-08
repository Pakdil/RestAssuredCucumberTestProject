package com.hotelreservations.steps;

import com.hotelreservations.models.BookingResponse;
import com.hotelreservations.services.ReservationService;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class ReservationSteps {

    ReservationService reservationService = new ReservationService();

    String authKey;
    BookingResponse bookingResponse;

    @Given("the user creates a new reservation")
    public void callInitiation () {
        ReservationService reservationService = new ReservationService();
    }

    @Given("the user provides the necessary information for the reservation")
    public void createAuth () {
        authKey = reservationService.generateToken();

    }

    @When("user creates the hotel reservation")
    public void createReservation () {
        bookingResponse = reservationService.createBooking();
    }

    @Then("the reservation is successfully created")
    public void reservationAssertions() {
        Assertions.assertEquals("Udemy", bookingResponse.getBooking().getFirstname());
        Assertions.assertEquals("Cucumber", bookingResponse.getBooking().getLastname());
        Assertions.assertEquals(1000, bookingResponse.getBooking().getTotalprice());
        Assertions.assertEquals(false, bookingResponse.getBooking().isDepositpaid());
        Assertions.assertEquals("Breakfast", bookingResponse.getBooking().getAdditionalneeds());

    }

    @Then("the user deletes the reservation")
    public  void cancelReservation() {
        reservationService.deleteReservation(authKey, bookingResponse.getBookingid());

    }
}
