package com.vignova.portal.booking.repository;

import com.vignova.portal.booking.model.Slot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

public interface SlotRepository extends JpaRepository<Slot, Long> {

    List<Slot> findByDateAndBookedFalseOrderByStartTimeAsc(LocalDate date);

    List<Slot> findByDateGreaterThanEqualAndBookedFalseOrderByDateAscStartTimeAsc(LocalDate fromDate);

    /**
     * The only safe way to book a slot. This is a single conditional
     * UPDATE — "set booked = true WHERE id = ? AND booked = false" —
     * so if two people click the same slot at the same instant, only
     * one UPDATE affects a row. Whoever gets 1 back wins the slot;
     * whoever gets 0 back must be told it's already taken.
     */
    @Modifying
    @Transactional
    @Query("UPDATE Slot s SET s.booked = true WHERE s.id = :id AND s.booked = false")
    int tryBook(@Param("id") Long id);
}
