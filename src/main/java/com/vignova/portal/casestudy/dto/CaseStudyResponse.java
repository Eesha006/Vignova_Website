package com.vignova.portal.casestudy.dto;

import com.vignova.portal.casestudy.model.CaseStudy;
import com.vignova.portal.casestudy.model.Industry;

public record CaseStudyResponse(
        Long id,
        String clientName,
        Industry industry,
        String challenge,
        String method,
        String result,
        String metricHeadline,
        String imageUrl
) {
    public static CaseStudyResponse from(CaseStudy c) {
        return new CaseStudyResponse(
                c.getId(), c.getClientName(), c.getIndustry(), c.getChallenge(),
                c.getMethod(), c.getResult(), c.getMetricHeadline(), c.getImageUrl()
        );
    }
}
