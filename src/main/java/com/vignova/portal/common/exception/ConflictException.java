package com.vignova.portal.common.exception;

/** SlotAlreadyBookedException (booking module) extends this, per the
 * Application Architecture doc's recommendation to unify conflict
 * handling under one family instead of a local per-controller handler. */
public class ConflictException extends VignovaException {

    public ConflictException(String errorCode, String message) {
        super(errorCode, message);
    }

    public ConflictException(String message) {
        super("CONFLICT", message);
    }
}
