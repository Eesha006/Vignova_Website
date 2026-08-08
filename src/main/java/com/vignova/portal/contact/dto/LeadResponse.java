package com.vignova.portal.contact.dto;

import com.vignova.portal.contact.model.Lead;

import java.time.LocalDateTime;

public record LeadResponse(
        Long id,
        String name,
        String email,
        String message,
        String source,
        boolean read,
        LocalDateTime createdAt
) {
    public static LeadResponse from(Lead lead) {
        return new LeadResponse(
                lead.getId(), lead.getName(), lead.getEmail(), lead.getMessage(),
                lead.getSource(), lead.isRead(), lead.getCreatedAt()
        );
    }
}
