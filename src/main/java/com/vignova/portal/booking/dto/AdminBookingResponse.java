package com.vignova.portal.booking.dto;

import com.vignova.portal.booking.model.Booking;

import java.time.LocalDate;
import java.time.LocalTime;

public record AdminBookingResponse(
        Long id,
        String name,
        String company,
        String email,
        String phone,
        String industry,
        LocalDate slotDate,
        LocalTime slotStartTime,
        boolean welcomeEmailSent,
        boolean dayOfEmailSent,
        boolean reminderEmailSent
) {
    public static AdminBookingResponse from(Booking booking) {
        return new AdminBookingResponse(
                booking.getId(),
                booking.getName(),
                booking.getCompany(),
                booking.getEmail(),
                booking.getPhone(),
                booking.getIndustry(),
                booking.getSlot().getDate(),
                booking.getSlot().getStartTime(),
                booking.isWelcomeEmailSent(),
                booking.isDayOfEmailSent(),
                booking.isReminderEmailSent()
        );
    }
}
