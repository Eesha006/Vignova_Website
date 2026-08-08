package com.vignova.portal.common.exception;

/** A raw Stripe/JavaMail/HTTP exception should never reach a Controller —
 * Services catch the vendor-specific exception and rethrow this instead,
 * so GlobalExceptionHandler has exactly one shape to handle regardless
 * of which external system failed. */
public class ExternalServiceException extends VignovaException {

    public ExternalServiceException(String serviceName, String message, Throwable cause) {
        super("EXTERNAL_SERVICE_ERROR", serviceName + ": " + message);
        initCause(cause);
    }
}
