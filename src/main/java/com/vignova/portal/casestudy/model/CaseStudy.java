package com.vignova.portal.casestudy.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

/** Real client outcomes only — challenge/method/result, per the UX
 * Research doc's Case Studies wireframe. Never seeded with placeholder
 * data or invented metrics, per the project's standing rule. */
@Entity
@Table(name = "case_studies")
public class CaseStudy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String clientName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Industry industry;

    @Column(nullable = false, length = 1000)
    private String challenge;

    @Column(nullable = false, length = 1000)
    private String method;

    @Column(nullable = false, length = 1000)
    private String result;

    /** A short, real, verified metric string — e.g. "34% lower cost-per-lead
     * over 90 days." Free text so it never implies false precision; the
     * founder writes the exact, true figure, nothing is computed or guessed. */
    private String metricHeadline;

    private String imageUrl;

    @Column(nullable = false)
    private boolean published = false;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public CaseStudy() {
    }

    public Long getId() {
        return id;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public Industry getIndustry() {
        return industry;
    }

    public void setIndustry(Industry industry) {
        this.industry = industry;
    }

    public String getChallenge() {
        return challenge;
    }

    public void setChallenge(String challenge) {
        this.challenge = challenge;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getMetricHeadline() {
        return metricHeadline;
    }

    public void setMetricHeadline(String metricHeadline) {
        this.metricHeadline = metricHeadline;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public boolean isPublished() {
        return published;
    }

    public void setPublished(boolean published) {
        this.published = published;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
