package com.vignova.portal.booking.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * A confirmed consultation booking against exactly one Slot.
 * The three boolean "sent" flags are how ReminderScheduler avoids
 * sending the same email twice — each is flipped only after that
 * specific email has actually been sent successfully.
 */
@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "slot_id", nullable = false, unique = true)
    private Slot slot;

    @Column(nullable = false)
    private String name;

    private String company;

    @Column(nullable = false)
    private String email;

    private String phone;

    private String industry;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(nullable = false)
    private boolean welcomeEmailSent = false;

    @Column(nullable = false)
    private boolean dayOfEmailSent = false;

    @Column(nullable = false)
    private boolean reminderEmailSent = false;

    public Booking() {
    }

    public Long getId() {
        return id;
    }

    public Slot getSlot() {
        return slot;
    }

    public void setSlot(Slot slot) {
        this.slot = slot;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getIndustry() {
        return industry;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public boolean isWelcomeEmailSent() {
        return welcomeEmailSent;
    }

    public void setWelcomeEmailSent(boolean welcomeEmailSent) {
        this.welcomeEmailSent = welcomeEmailSent;
    }

    public boolean isDayOfEmailSent() {
        return dayOfEmailSent;
    }

    public void setDayOfEmailSent(boolean dayOfEmailSent) {
        this.dayOfEmailSent = dayOfEmailSent;
    }

    public boolean isReminderEmailSent() {
        return reminderEmailSent;
    }

    public void setReminderEmailSent(boolean reminderEmailSent) {
        this.reminderEmailSent = reminderEmailSent;
    }
}
