package com.vignova.portal.offering.controller;

import com.vignova.portal.common.ApiResponse;
import com.vignova.portal.offering.dto.ServiceOfferingResponse;
import com.vignova.portal.offering.service.ServiceOfferingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/services")
public class ServiceOfferingController {

    private final ServiceOfferingService serviceOfferingService;

    public ServiceOfferingController(ServiceOfferingService serviceOfferingService) {
        this.serviceOfferingService = serviceOfferingService;
    }

    @GetMapping
    public ApiResponse<List<ServiceOfferingResponse>> listActive() {
        List<ServiceOfferingResponse> offerings = serviceOfferingService.listActive().stream()
                .map(ServiceOfferingResponse::from)
                .toList();
        return ApiResponse.of(offerings);
    }
}
