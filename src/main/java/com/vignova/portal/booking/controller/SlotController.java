package com.vignova.portal.booking.controller;

import com.vignova.portal.booking.dto.SlotResponse;
import com.vignova.portal.booking.service.SlotService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

/** Public — no admin token required. Only ever returns unbooked slots. */
@RestController
@RequestMapping("/api/slots")
public class SlotController {

    private final SlotService slotService;

    public SlotController(SlotService slotService) {
        this.slotService = slotService;
    }

    @GetMapping
    public List<SlotResponse> getOpenSlots() {
        return slotService.getOpenSlotsFrom(LocalDate.now())
                .stream()
                .map(SlotResponse::new)
                .toList();
    }
}
