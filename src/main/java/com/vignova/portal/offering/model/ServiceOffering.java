package com.vignova.portal.offering.model;

import jakarta.persistence.*;

/**
 * Named "offering", not "Service" — deliberately avoiding a collision
 * with Spring's @Service stereotype and the generic "service layer"
 * term used throughout this codebase's documentation. This represents
 * one of the 8 things Vignova sells (Meta Ads, Website Development, etc).
 */
@Entity
@Table(name = "service_offerings")
public class ServiceOffering {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 1000)
    private String description;

    /** Which Method pipeline stage(s) this belongs to, e.g. "Research · Content" —
     * free text, matches the small tag shown on the live Services page. */
    private String pipelineStage;

    @Column(nullable = false)
    private int displayOrder = 0;

    @Column(nullable = false)
    private boolean active = true;

    public ServiceOffering() {
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPipelineStage() {
        return pipelineStage;
    }

    public void setPipelineStage(String pipelineStage) {
        this.pipelineStage = pipelineStage;
    }

    public int getDisplayOrder() {
        return displayOrder;
    }

    public void setDisplayOrder(int displayOrder) {
        this.displayOrder = displayOrder;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
