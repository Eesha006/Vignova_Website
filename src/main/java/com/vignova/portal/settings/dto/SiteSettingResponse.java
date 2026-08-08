package com.vignova.portal.settings.dto;

import com.vignova.portal.settings.model.SiteSetting;

public record SiteSettingResponse(String key, String value, String description) {
    public static SiteSettingResponse from(SiteSetting s) {
        return new SiteSettingResponse(s.getKey(), s.getValue(), s.getDescription());
    }
}
