package com.vignova.portal.settings.controller;

import com.vignova.portal.common.ApiResponse;
import com.vignova.portal.settings.dto.SiteSettingResponse;
import com.vignova.portal.settings.dto.UpdateSettingRequest;
import com.vignova.portal.settings.service.SettingsService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * ADMIN-only, entirely — site settings are never exposed publicly.
 * The Google Meet link and (once real prices exist) price keys are
 * both read server-side only, by EmailService and PaymentService
 * respectively; the frontend never fetches raw settings directly.
 */
@RestController
@RequestMapping("/api/admin/settings")
@PreAuthorize("hasRole('ADMIN')")
public class AdminSettingsController {

    private final SettingsService settingsService;

    public AdminSettingsController(SettingsService settingsService) {
        this.settingsService = settingsService;
    }

    @GetMapping
    public ApiResponse<List<SiteSettingResponse>> listAll() {
        return ApiResponse.of(settingsService.listAll().stream().map(SiteSettingResponse::from).toList());
    }

    @PutMapping("/{key}")
    public ApiResponse<SiteSettingResponse> upsert(@PathVariable String key, @Valid @RequestBody UpdateSettingRequest request) {
        var setting = settingsService.upsert(key, request.getValue(), request.getDescription());
        return ApiResponse.of(SiteSettingResponse.from(setting));
    }

    @DeleteMapping("/{key}")
    public ApiResponse<String> delete(@PathVariable String key) {
        settingsService.delete(key);
        return ApiResponse.of("Setting deleted.");
    }
}
