package com.vignova.portal.booking.scheduler;

import com.vignova.portal.booking.model.Booking;
import com.vignova.portal.booking.repository.BookingRepository;
import com.vignova.portal.email.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * The engine behind "day-of" and "1 hour prior" emails. Runs every
 * 5 minutes rather than being scheduled per-booking — much simpler,
 * and 5 minutes of slack on a reminder email is unnoticeable.
 *
 * Each booking is only ever matched by ONE of these checks per day
 * because of the dayOfEmailSent / reminderEmailSent flags — so a
 * booking that already got its day-of email this morning won't get
 * a second one if the scheduler happens to run again before the
 * reminder window opens.
 */
@Component
public class ReminderScheduler {

    private static final Logger log = LoggerFactory.getLogger(ReminderScheduler.class);

    private final BookingRepository bookingRepository;
    private final EmailService emailService;

    public ReminderScheduler(BookingRepository bookingRepository, EmailService emailService) {
        this.bookingRepository = bookingRepository;
        this.emailService = emailService;
    }

    /** Runs at the top of every 5-minute mark: 00, 05, 10, ... */
    @Scheduled(cron = "0 */5 * * * *")
    public void sendDueEmails() {
        sendDayOfEmails();
        sendReminderEmails();
    }

    private void sendDayOfEmails() {
        List<Booking> due = bookingRepository.findNeedingDayOfEmail(LocalDate.now());
        for (Booking booking : due) {
            try {
                emailService.sendDayOfEmail(booking);
                booking.setDayOfEmailSent(true);
                bookingRepository.save(booking);
            } catch (Exception e) {
                log.error("Failed to send day-of email for booking {}", booking.getId(), e);
                // left unset on failure so the next scheduler run retries it
            }
        }
    }

    private void sendReminderEmails() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime windowEnd = now.plusHours(1);

        List<Booking> due = bookingRepository.findNeedingReminderEmail(now, windowEnd);
        for (Booking booking : due) {
            try {
                emailService.sendReminderEmail(booking);
                booking.setReminderEmailSent(true);
                bookingRepository.save(booking);
            } catch (Exception e) {
                log.error("Failed to send reminder email for booking {}", booking.getId(), e);
            }
        }
    }
}
