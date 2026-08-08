package com.vignova.portal.email;

import com.vignova.portal.booking.model.Booking;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;

/**
 * Sends the three automated emails this feature exists for:
 *   1. Welcome email — the moment a booking is confirmed
 *   2. Day-of email — the morning of the consultation, with the Meet link
 *   3. Reminder email — one hour before the consultation starts
 *
 * All three go out via Gmail SMTP using the address configured in
 * application.properties (spring.mail.username). Gmail requires an
 * App Password, not your normal Gmail password — see the backend
 * README for how to generate one.
 */
@Service
public class EmailService {

    private static final Logger log = LoggerFactory.getLogger(EmailService.class);
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("EEEE, d MMMM yyyy");
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("h:mm a");

    private final JavaMailSender mailSender;
    private final String fromAddress;
    private final String meetLink;

    public EmailService(
            JavaMailSender mailSender,
            @Value("${spring.mail.username}") String fromAddress,
            @Value("${vignova.meet.link}") String meetLink
    ) {
        this.mailSender = mailSender;
        this.fromAddress = fromAddress;
        this.meetLink = meetLink;
    }

    public void sendWelcomeEmail(Booking booking) {
        String subject = "You're booked — Vignova Marketing consultation confirmed";
        String body = """
                Hi %s,

                Your consultation with Vignova Marketing is confirmed for:

                %s at %s (IST)

                We'll email you the Google Meet link again on the morning of the call,
                plus a reminder an hour before it starts — so you don't need to note
                the link down right now.

                In the meantime, if anything changes on your end, just reply to this
                email directly and we'll sort out a new time.

                Talk soon,
                Vignova Marketing
                Elevate. Engage. Empower.
                """.formatted(
                    firstNameOnly(booking.getName()),
                    booking.getSlot().getDate().format(DATE_FMT),
                    booking.getSlot().getStartTime().format(TIME_FMT)
                );

        send(booking.getEmail(), subject, body);
        log.info("Welcome email sent for booking {}", booking.getId());
    }

    public void sendDayOfEmail(Booking booking) {
        String subject = "Today: your Vignova Marketing consultation at " + booking.getSlot().getStartTime().format(TIME_FMT);
        String body = """
                Hi %s,

                Quick reminder that we're speaking today at %s (IST).

                Join here when it's time: %s

                See you shortly,
                Vignova Marketing
                """.formatted(
                    firstNameOnly(booking.getName()),
                    booking.getSlot().getStartTime().format(TIME_FMT),
                    meetLink
                );

        send(booking.getEmail(), subject, body);
        log.info("Day-of email sent for booking {}", booking.getId());
    }

    public void sendReminderEmail(Booking booking) {
        String subject = "Starting in an hour — your Vignova Marketing consultation";
        String body = """
                Hi %s,

                Your consultation starts in about an hour, at %s (IST).

                Join here: %s

                See you soon,
                Vignova Marketing
                """.formatted(
                    firstNameOnly(booking.getName()),
                    booking.getSlot().getStartTime().format(TIME_FMT),
                    meetLink
                );

        send(booking.getEmail(), subject, body);
        log.info("Reminder email sent for booking {}", booking.getId());
    }

    public void sendContactAcknowledgment(String toEmail, String name) {
        String subject = "We've got your message — Vignova Marketing";
        String body = """
                Hi %s,

                Thanks for reaching out — we read every message ourselves and will
                get back to you shortly.

                If it's urgent, you can also book a consultation directly.

                Vignova Marketing
                Elevate. Engage. Empower.
                """.formatted(firstNameOnly(name));

        send(toEmail, subject, body);
        log.info("Contact acknowledgment sent to {}", toEmail);
    }

    /** Notifies the founder's own inbox of a new inquiry — sent to the same
     * address emails go FROM, since that inbox is actively monitored. */
    public void notifyFounderOfNewLead(String leadName, String leadEmail, String message) {
        String subject = "New website inquiry from " + leadName;
        String body = """
                New contact form submission:

                Name: %s
                Email: %s

                Message:
                %s
                """.formatted(leadName, leadEmail, message);

        send(fromAddress, subject, body);
    }

    private void send(String to, String subject, String body) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromAddress);
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);
        mailSender.send(message);
    }

    private String firstNameOnly(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            return "there";
        }
        return fullName.trim().split("\\s+")[0];
    }
}
