package com.vignova.portal.common.exception;

/** For business-rule violations Bean Validation can't express — e.g. an
 * availability window where endTime is before startTime. Distinct from
 * the 400s Spring generates automatically for malformed @Valid DTOs. */
public class BusinessValidationException extends VignovaException {

    public BusinessValidationException(String message) {
        super("VALIDATION_ERROR", message);
    }
}
