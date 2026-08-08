package com.vignova.portal.booking.dto;

import com.vignova.portal.booking.model.Slot;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * What the public /api/slots endpoint returns — deliberately excludes
 * the "booked" flag and internal fields, since booked slots are never
 * included in the response in the first place.
 */
public class SlotResponse {

    private final Long id;
    private final LocalDate date;
    private final LocalTime startTime;
    private final LocalTime endTime;

    public SlotResponse(Slot slot) {
        this.id = slot.getId();
        this.date = slot.getDate();
        this.startTime = slot.getStartTime();
        this.endTime = slot.getEndTime();
    }

    public Long getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }
}
