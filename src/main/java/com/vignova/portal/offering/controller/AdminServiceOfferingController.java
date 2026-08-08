package com.vignova.portal.offering.controller;

import com.vignova.portal.common.ApiResponse;
import com.vignova.portal.offering.dto.ServiceOfferingRequest;
import com.vignova.portal.offering.dto.ServiceOfferingResponse;
import com.vignova.portal.offering.model.ServiceOffering;
import com.vignova.portal.offering.service.ServiceOfferingService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/services")
@PreAuthorize("hasRole('ADMIN')")
public class AdminServiceOfferingController {

    private final ServiceOfferingService serviceOfferingService;

    public AdminServiceOfferingController(ServiceOfferingService serviceOfferingService) {
        this.serviceOfferingService = serviceOfferingService;
    }

    @GetMapping
    public ApiResponse<List<ServiceOfferingResponse>> listAll() {
        return ApiResponse.of(serviceOfferingService.listAll().stream().map(ServiceOfferingResponse::from).toList());
    }

    @PostMapping
    public ApiResponse<ServiceOfferingResponse> create(@Valid @RequestBody ServiceOfferingRequest request) {
        ServiceOffering offering = serviceOfferingService.create(request);
        return ApiResponse.of(ServiceOfferingResponse.from(offering));
    }

    @PutMapping("/{id}")
    public ApiResponse<ServiceOfferingResponse> update(@PathVariable Long id, @Valid @RequestBody ServiceOfferingRequest request) {
        ServiceOffering offering = serviceOfferingService.update(id, request);
        return ApiResponse.of(ServiceOfferingResponse.from(offering));
    }

    @PutMapping("/{id}/deactivate")
    public ApiResponse<String> deactivate(@PathVariable Long id) {
        serviceOfferingService.setActive(id, false);
        return ApiResponse.of("Offering deactivated.");
    }

    @PutMapping("/{id}/activate")
    public ApiResponse<String> activate(@PathVariable Long id) {
        serviceOfferingService.setActive(id, true);
        return ApiResponse.of("Offering activated.");
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(@PathVariable Long id) {
        serviceOfferingService.delete(id);
        return ApiResponse.of("Offering deleted.");
    }
}
