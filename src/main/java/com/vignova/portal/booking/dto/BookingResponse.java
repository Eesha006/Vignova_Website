package com.vignova.portal.booking.dto;

import com.vignova.portal.booking.model.Booking;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * What POST /api/bookings actually returns to the client. The
 * Application Architecture doc (Section 06) flagged that this
 * endpoint used to return the raw Booking entity, including its
 * nested Slot — this DTO is that cleanup: an explicit, intentional
 * shape instead of "whatever fields the entity happens to have."
 */
public record BookingResponse(
        Long id,
        String name,
        String company,
        String email,
        String phone,
        String industry,
        LocalDate slotDate,
        LocalTime slotStartTime
) {
    public static BookingResponse from(Booking booking) {
        return new BookingResponse(
                booking.getId(),
                booking.getName(),
                booking.getCompany(),
                booking.getEmail(),
                booking.getPhone(),
                booking.getIndustry(),
                booking.getSlot().getDate(),
                booking.getSlot().getStartTime()
        );
    }
}
