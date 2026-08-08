package com.vignova.portal.settings.repository;

import com.vignova.portal.settings.model.SiteSetting;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SiteSettingRepository extends JpaRepository<SiteSetting, String> {
}
