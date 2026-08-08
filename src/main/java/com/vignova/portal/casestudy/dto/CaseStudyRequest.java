package com.vignova.portal.casestudy.dto;

import com.vignova.portal.casestudy.model.Industry;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CaseStudyRequest {

    @NotBlank
    private String clientName;

    @NotNull
    private Industry industry;

    @NotBlank
    private String challenge;

    @NotBlank
    private String method;

    @NotBlank
    private String result;

    private String metricHeadline;
    private String imageUrl;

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
}
