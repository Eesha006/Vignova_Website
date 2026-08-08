package com.vignova.portal.common.exception;

public class UnauthorizedException extends VignovaException {

    public UnauthorizedException(String message) {
        super("UNAUTHORIZED", message);
    }
}
