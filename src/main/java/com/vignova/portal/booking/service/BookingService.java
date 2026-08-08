package com.vignova.portal.booking.service;

import com.vignova.portal.booking.dto.BookingRequest;
import com.vignova.portal.booking.model.Booking;
import com.vignova.portal.booking.model.Slot;
import com.vignova.portal.booking.repository.BookingRepository;
import com.vignova.portal.booking.repository.SlotRepository;
import com.vignova.portal.common.exception.ConflictException;
import com.vignova.portal.common.exception.ResourceNotFoundException;
import com.vignova.portal.email.EmailService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class BookingService {

    private final SlotRepository slotRepository;
    private final BookingRepository bookingRepository;
    private final EmailService emailService;

    public BookingService(SlotRepository slotRepository, BookingRepository bookingRepository, EmailService emailService) {
        this.slotRepository = slotRepository;
        this.bookingRepository = bookingRepository;
        this.emailService = emailService;
    }

    @Transactional
    public Booking book(BookingRequest request) {
        // The atomic step: this UPDATE only succeeds for whichever request gets there first.
        int rowsUpdated = slotRepository.tryBook(request.getSlotId());
        if (rowsUpdated == 0) {
            throw new ConflictException("SLOT_ALREADY_BOOKED", "That slot was just booked by someone else — please pick another time.");
        }

        Slot slot = slotRepository.findById(request.getSlotId())
                .orElseThrow(() -> new ResourceNotFoundException("Slot", request.getSlotId()));

        Booking booking = new Booking();
        booking.setSlot(slot);
        booking.setName(request.getName());
        booking.setCompany(request.getCompany());
        booking.setEmail(request.getEmail());
        booking.setPhone(request.getPhone());
        booking.setIndustry(request.getIndustry());

        booking = bookingRepository.save(booking);

        // Welcome email is sent synchronously on booking — if this fails, the booking
        // itself is still saved; the reminder scheduler doesn't depend on this succeeding.
        try {
            emailService.sendWelcomeEmail(booking);
            booking.setWelcomeEmailSent(true);
            booking = bookingRepository.save(booking);
        } catch (Exception emailFailure) {
            // Booking stands even if the welcome email fails to send — don't lose the
            // lead over an SMTP hiccup. Logged inside EmailService.
        }

        return booking;
    }

    /** Admin-only. Lets the founder see upcoming bookings without direct DB access. */
    public List<Booking> listUpcoming() {
        return bookingRepository.findUpcomingOrderBySlotAsc(LocalDate.now());
    }

    /**
     * Admin-only. Cancels a booking and frees its slot back up for someone
     * else to book — the slot row is kept (not deleted) so history isn't
     * lost, its `booked` flag is just reset.
     */
    @Transactional
    public void cancel(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking", bookingId));
        Slot slot = booking.getSlot();
        bookingRepository.delete(booking);
        slot.release();
        slotRepository.save(slot);
    }
}
