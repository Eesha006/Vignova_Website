package com.vignova.portal.common.exception;

public class ResourceNotFoundException extends VignovaException {

    public ResourceNotFoundException(String resource, Object identifier) {
        super("RESOURCE_NOT_FOUND", resource + " not found: " + identifier);
    }

    public ResourceNotFoundException(String message) {
        super("RESOURCE_NOT_FOUND", message);
    }
}
