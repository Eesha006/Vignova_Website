package com.vignova.portal.booking.controller;

import com.vignova.portal.booking.dto.AvailabilityRequest;
import com.vignova.portal.booking.dto.SlotResponse;
import com.vignova.portal.booking.service.SlotService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Requires a valid ADMIN JWT (see SecurityConfig + JwtAuthFilter) —
 * replaces the old shared X-Admin-Token header. This is how the
 * founder opens up bookable time each day from the Admin page, e.g.
 * "today, 7pm to 9pm". Response kept unwrapped (not ApiResponse) to
 * match the existing AvailabilityForm frontend contract — see
 * BookingController for why.
 */
@RestController
@RequestMapping("/api/admin/availability")
public class AvailabilityController {

    private final SlotService slotService;

    public AvailabilityController(SlotService slotService) {
        this.slotService = slotService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<SlotResponse> openAvailability(@Valid @RequestBody AvailabilityRequest request) {
        return slotService.openAvailability(request).stream()
                .map(SlotResponse::new)
                .toList();
    }
}
