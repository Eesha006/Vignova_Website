package com.vignova.portal.booking.controller;

import com.vignova.portal.booking.dto.AdminBookingResponse;
import com.vignova.portal.booking.service.BookingService;
import com.vignova.portal.common.ApiResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** ADMIN-only. New endpoints (post-dating the envelope convention), so
 * these use ApiResponse — no existing frontend contract to preserve here. */
@RestController
@RequestMapping("/api/admin/bookings")
@PreAuthorize("hasRole('ADMIN')")
public class AdminBookingController {

    private final BookingService bookingService;

    public AdminBookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    public ApiResponse<List<AdminBookingResponse>> listUpcoming() {
        List<AdminBookingResponse> bookings = bookingService.listUpcoming().stream()
                .map(AdminBookingResponse::from)
                .toList();
        return ApiResponse.of(bookings);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> cancel(@PathVariable Long id) {
        bookingService.cancel(id);
        return ApiResponse.of("Booking cancelled and slot released.");
    }
}
