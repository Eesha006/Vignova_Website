package com.vignova.portal.integration.portal;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * The default (and currently only) implementation of ClientPortalClient.
 * Deliberately a no-op that logs what it WOULD have done, rather than
 * either (a) making up a fake API call that would break the moment a
 * real one exists, or (b) leaving every caller with a null to check.
 * Replace this with a real HTTP-calling implementation once the Portal
 * team publishes their actual API contract — nothing else changes.
 */
@Component
public class NoOpClientPortalClient implements ClientPortalClient {

    private static final Logger log = LoggerFactory.getLogger(NoOpClientPortalClient.class);

    @Override
    public void provisionAccess(String clientEmail, String clientName) {
        log.info("[Client Portal integration not yet implemented] Would provision Portal access for {} ({})",
                clientName, clientEmail);
    }
}
