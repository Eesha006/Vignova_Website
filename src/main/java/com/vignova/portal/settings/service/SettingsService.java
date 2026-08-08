package com.vignova.portal.settings.service;

import com.vignova.portal.common.exception.BusinessValidationException;
import com.vignova.portal.common.exception.ResourceNotFoundException;
import com.vignova.portal.settings.model.SiteSetting;
import com.vignova.portal.settings.repository.SiteSettingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class SettingsService {

    private final SiteSettingRepository siteSettingRepository;

    public SettingsService(SiteSettingRepository siteSettingRepository) {
        this.siteSettingRepository = siteSettingRepository;
    }

    public List<SiteSetting> listAll() {
        return siteSettingRepository.findAll();
    }

    public Optional<String> get(String key) {
        return siteSettingRepository.findById(key).map(SiteSetting::getValue);
    }

    /**
     * Used by PaymentService to resolve a real, admin-configured price
     * — never a client-supplied amount. Throws a clear, actionable
     * error if the price hasn't been set yet, rather than silently
     * defaulting to zero or any invented figure.
     */
    public BigDecimal getRequiredAmount(String priceKey) {
        String raw = siteSettingRepository.findById(priceKey)
                .map(SiteSetting::getValue)
                .orElseThrow(() -> new BusinessValidationException(
                        "Pricing for '" + priceKey + "' has not been configured yet. Set it in the admin dashboard first."));
        try {
            return new BigDecimal(raw);
        } catch (NumberFormatException e) {
            throw new BusinessValidationException("Configured price for '" + priceKey + "' is not a valid number.");
        }
    }

    @Transactional
    public SiteSetting upsert(String key, String value, String description) {
        SiteSetting setting = siteSettingRepository.findById(key)
                .orElse(new SiteSetting(key, value, description));
        setting.setValue(value);
        if (description != null) {
            setting.setDescription(description);
        }
        return siteSettingRepository.save(setting);
    }

    @Transactional
    public void delete(String key) {
        if (!siteSettingRepository.existsById(key)) {
            throw new ResourceNotFoundException("Setting", key);
        }
        siteSettingRepository.deleteById(key);
    }
}
