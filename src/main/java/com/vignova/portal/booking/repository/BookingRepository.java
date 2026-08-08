package com.vignova.portal.booking.repository;

import com.vignova.portal.booking.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    @Query("SELECT b FROM Booking b WHERE b.slot.date >= :fromDate ORDER BY b.slot.date ASC, b.slot.startTime ASC")
    List<Booking> findUpcomingOrderBySlotAsc(LocalDate fromDate);

    @Query("SELECT b FROM Booking b WHERE b.slot.date = :today AND b.dayOfEmailSent = false")
    List<Booking> findNeedingDayOfEmail(LocalDate today);

    @Query("""
        SELECT b FROM Booking b
        WHERE b.reminderEmailSent = false
        AND FUNCTION('TIMESTAMP', b.slot.date, b.slot.startTime) BETWEEN :now AND :windowEnd
        """)
    List<Booking> findNeedingReminderEmail(LocalDateTime now, LocalDateTime windowEnd);
}
