package com.hotelreservations.services;

import com.hotelreservations.models.Auth;
import com.hotelreservations.models.Booking;
import com.hotelreservations.models.BookingDates;
import com.hotelreservations.models.BookingResponse;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class ReservationService extends BaseTest {
    // create token
    Auth authBody = new Auth("admin", "password123");
    public String generateToken () {
        Response response = given(spec)
                .contentType(ContentType.JSON)
                .when()
                .body(authBody)
                .post("/auth");

        response
                .then()
                .statusCode(200);

        return response.jsonPath().getString("token");
    }

    // create reservation
    public BookingResponse createBooking() {
        BookingDates bookingDates = new BookingDates("2025-10-23", "2025-10-30");
        Booking booking = new Booking("Udemy", "Cucumber", 1000, false, bookingDates, "Breakfast" );

        Response response = given(spec)
                .contentType(ContentType.JSON)
                .when()
                .body(booking)
                .post("/booking");
        response
                .then()
                .statusCode(200);
        return response.as(BookingResponse.class);


    }

    // Delete reservation
    public void deleteReservation(String token, int bookingid) {
        Response response = given(spec)
                .contentType(ContentType.JSON)
                .header("Cookie", "token=" +token)
                .when()
                .delete("/booking/" + bookingid );

        response
                .then()
                .statusCode(201);
    }

}
