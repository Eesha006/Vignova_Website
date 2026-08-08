package com.vignova.portal.settings.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * A generic key-value config store for anything the founder should be
 * able to change without a redeploy — the Google Meet link, and (once
 * real pricing exists) price keys the Payment module looks up rather
 * than trusting client-supplied amounts. Values are always strings;
 * callers parse (e.g. to a monetary amount) as needed.
 */
@Entity
@Table(name = "site_settings")
public class SiteSetting {

    @Id
    @Column(name = "setting_key")
    private String key;

    @Column(name = "setting_value", nullable = false, length = 2000)
    private String value;

    private String description;

    @Column(nullable = false)
    private LocalDateTime updatedAt = LocalDateTime.now();

    public SiteSetting() {
    }

    public SiteSetting(String key, String value, String description) {
        this.key = key;
        this.value = value;
        this.description = description;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
        this.updatedAt = LocalDateTime.now();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
