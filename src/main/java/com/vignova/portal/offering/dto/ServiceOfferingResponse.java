package com.vignova.portal.offering.dto;

import com.vignova.portal.offering.model.ServiceOffering;

public record ServiceOfferingResponse(Long id, String title, String description, String pipelineStage) {
    public static ServiceOfferingResponse from(ServiceOffering s) {
        return new ServiceOfferingResponse(s.getId(), s.getTitle(), s.getDescription(), s.getPipelineStage());
    }
}
