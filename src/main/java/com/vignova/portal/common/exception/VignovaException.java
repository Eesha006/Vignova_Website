package com.vignova.portal.common.exception;

/** Base of the whole custom exception hierarchy. Unchecked — Spring's
 * transaction management rolls back on unchecked exceptions by default,
 * which is what every write operation in this codebase relies on. */
public abstract class VignovaException extends RuntimeException {

    private final String errorCode;

    protected VignovaException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}
