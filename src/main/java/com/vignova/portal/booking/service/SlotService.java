package com.vignova.portal.booking.service;

import com.vignova.portal.booking.dto.AvailabilityRequest;
import com.vignova.portal.booking.model.Slot;
import com.vignova.portal.booking.repository.SlotRepository;
import com.vignova.portal.common.exception.BusinessValidationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class SlotService {

    /** Consultation length. Change this one constant to resize every future slot. */
    private static final int SLOT_MINUTES = 30;

    private final SlotRepository slotRepository;

    public SlotService(SlotRepository slotRepository) {
        this.slotRepository = slotRepository;
    }

    /**
     * Turns a window like "19:00–21:00" into four 30-minute Slot rows:
     * 19:00, 19:30, 20:00, 20:30. If a slot for that date+time already
     * exists (e.g. you submit an overlapping window by accident), it's
     * silently skipped rather than duplicated or erroring the whole batch.
     */
    public List<Slot> openAvailability(AvailabilityRequest request) {
        if (!request.getEndTime().isAfter(request.getStartTime())) {
            throw new BusinessValidationException("endTime must be after startTime");
        }
        if (request.getDate().isBefore(LocalDate.now())) {
            throw new BusinessValidationException("date cannot be in the past");
        }

        List<Slot> created = new ArrayList<>();
        LocalTime cursor = request.getStartTime();

        while (cursor.plusMinutes(SLOT_MINUTES).compareTo(request.getEndTime()) <= 0) {
            LocalTime slotEnd = cursor.plusMinutes(SLOT_MINUTES);
            try {
                Slot slot = slotRepository.save(new Slot(request.getDate(), cursor, slotEnd));
                created.add(slot);
            } catch (DataIntegrityViolationException alreadyExists) {
                // that exact date+time slot was already opened — skip it, not fatal
            }
            cursor = slotEnd;
        }

        return created;
    }

    public List<Slot> getOpenSlotsFrom(LocalDate fromDate) {
        return slotRepository.findByDateGreaterThanEqualAndBookedFalseOrderByDateAscStartTimeAsc(fromDate);
    }
}
