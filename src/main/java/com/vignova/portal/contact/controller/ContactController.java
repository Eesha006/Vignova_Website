package com.vignova.portal.contact.controller;

import com.vignova.portal.common.ApiResponse;
import com.vignova.portal.contact.dto.ContactRequest;
import com.vignova.portal.contact.dto.LeadResponse;
import com.vignova.portal.contact.model.Lead;
import com.vignova.portal.contact.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/contact")
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @PostMapping
    public ApiResponse<LeadResponse> submit(@Valid @RequestBody ContactRequest request) {
        Lead lead = contactService.submit(request);
        return ApiResponse.of(LeadResponse.from(lead));
    }
}
