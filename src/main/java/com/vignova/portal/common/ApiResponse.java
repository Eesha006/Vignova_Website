package com.vignova.portal.common;

import java.time.Instant;

/**
 * Wraps every successful response so the frontend has exactly one shape
 * to parse, regardless of module. Per the Application Architecture doc
 * (Section 02) — new endpoints use this from day one; the original
 * Booking module's raw-entity responses predate this convention and are
 * grandfathered in rather than broken retroactively (see BookingResponse
 * DTO note in the booking module for the one exception being cleaned up).
 */
public record ApiResponse<T>(T data, Instant timestamp) {

    public static <T> ApiResponse<T> of(T data) {
        return new ApiResponse<>(data, Instant.now());
    }
}
