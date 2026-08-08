package com.vignova.portal.contact.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * A general inquiry from the Contact page — deliberately separate
 * from Booking (booking/model/Booking.java). A Lead is a question;
 * a Booking is a scheduled commitment. Conflating them would blur
 * two very different signals of intent.
 */
@Entity
@Table(name = "leads")
public class Lead {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false, length = 2000)
    private String message;

    /** Where this lead came from — e.g. "contact_form", later maybe
     * "instagram_dm" once an automation module tags inbound sources. */
    @Column(nullable = false)
    private String source = "contact_form";

    @Column(nullable = false)
    private boolean read = false;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public Lead() {
    }

    public Lead(String name, String email, String message, String source) {
        this.name = name;
        this.email = email;
        this.message = message;
        this.source = source;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public boolean isRead() {
        return read;
    }

    public void setRead(boolean read) {
        this.read = read;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
