package com.vignova.portal.booking.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * A single bookable consultation slot, e.g. 2026-07-20 19:00–19:30.
 * Slots are generated in bulk from an availability window the founder
 * submits (see AvailabilityController) and are booked atomically —
 * see SlotRepository#tryBook, which is the only safe way to claim one.
 */
@Entity
@Table(
    name = "slots",
    uniqueConstraints = @UniqueConstraint(columnNames = {"slot_date", "start_time"})
)
public class Slot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "slot_date", nullable = false)
    private LocalDate date;

    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;

    /**
     * Flipped to true only via SlotRepository#tryBook's atomic
     * conditional update — never set directly from a service method,
     * or two visitors could both "win" the same slot.
     */
    @Column(nullable = false)
    private boolean booked = false;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public Slot() {
    }

    public Slot(LocalDate date, LocalTime startTime, LocalTime endTime) {
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public boolean isBooked() {
        return booked;
    }

    /**
     * Frees this slot back up. Unlike claiming a slot, releasing one
     * doesn't need SlotRepository's atomic conditional UPDATE — there's
     * no race to protect against here (an admin cancelling a booking is
     * not competing with anyone), so a plain setter is safe. Used only
     * from BookingService#cancel.
     */
    public void release() {
        this.booked = false;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getStartDateTime() {
        return LocalDateTime.of(date, startTime);
    }
}
