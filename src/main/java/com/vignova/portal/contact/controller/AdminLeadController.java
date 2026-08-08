package com.vignova.portal.contact.controller;

import com.vignova.portal.common.ApiResponse;
import com.vignova.portal.common.PageResponse;
import com.vignova.portal.contact.dto.LeadResponse;
import com.vignova.portal.contact.service.ContactService;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/leads")
@PreAuthorize("hasRole('ADMIN')")
public class AdminLeadController {

    private final ContactService contactService;

    public AdminLeadController(ContactService contactService) {
        this.contactService = contactService;
    }

    @GetMapping
    public ApiResponse<PageResponse<LeadResponse>> list(Pageable pageable) {
        var page = contactService.list(pageable).map(LeadResponse::from);
        return ApiResponse.of(PageResponse.from(page));
    }

    @PutMapping("/{id}/read")
    public ApiResponse<String> markRead(@PathVariable Long id) {
        contactService.markRead(id);
        return ApiResponse.of("Marked as read.");
    }
}
