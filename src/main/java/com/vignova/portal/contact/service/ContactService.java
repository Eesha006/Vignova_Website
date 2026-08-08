package com.vignova.portal.contact.service;

import com.vignova.portal.contact.dto.ContactRequest;
import com.vignova.portal.contact.model.Lead;
import com.vignova.portal.contact.repository.LeadRepository;
import com.vignova.portal.common.exception.ResourceNotFoundException;
import com.vignova.portal.email.EmailService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ContactService {

    private final LeadRepository leadRepository;
    private final EmailService emailService;

    public ContactService(LeadRepository leadRepository, EmailService emailService) {
        this.leadRepository = leadRepository;
        this.emailService = emailService;
    }

    @Transactional
    public Lead submit(ContactRequest request) {
        Lead lead = new Lead(request.getName(), request.getEmail(), request.getMessage(), "contact_form");
        lead = leadRepository.save(lead);

        // Same non-blocking pattern as BookingService: the lead is saved
        // regardless of whether either email succeeds.
        try {
            emailService.sendContactAcknowledgment(lead.getEmail(), lead.getName());
            emailService.notifyFounderOfNewLead(lead.getName(), lead.getEmail(), lead.getMessage());
        } catch (Exception emailFailure) {
            // Lead stands even if notification emails fail — logged inside EmailService.
        }

        return lead;
    }

    public Page<Lead> list(Pageable pageable) {
        return leadRepository.findAllByOrderByCreatedAtDesc(pageable);
    }

    @Transactional
    public void markRead(Long leadId) {
        Lead lead = leadRepository.findById(leadId)
                .orElseThrow(() -> new ResourceNotFoundException("Lead", leadId));
        lead.setRead(true);
        leadRepository.save(lead);
    }
}
