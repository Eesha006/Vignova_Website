package com.vignova.portal.booking.controller;

import com.vignova.portal.booking.dto.BookingRequest;
import com.vignova.portal.booking.dto.BookingResponse;
import com.vignova.portal.booking.model.Booking;
import com.vignova.portal.booking.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Public. Response shape kept as a bare BookingResponse (not wrapped in
 * ApiResponse) deliberately — this endpoint predates the envelope
 * convention and the live frontend doesn't expect it. New modules use
 * ApiResponse from day one; this one is grandfathered in per the
 * Application Architecture doc, Section 02.
 *
 * Conflict handling (409 when a slot was just taken) is no longer a
 * local @ExceptionHandler here — BookingService throws the shared
 * ConflictException, and GlobalExceptionHandler maps it to a 409
 * consistently with every other module.
 */
@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public BookingResponse book(@Valid @RequestBody BookingRequest request) {
        Booking booking = bookingService.book(request);
        return BookingResponse.from(booking);
    }
}
