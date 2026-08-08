package com.vignova.portal.integration.portal;

/**
 * The website and the Client Portal (portal.vignovamarketing.in) are,
 * and remain, two separate applications — two codebases, two
 * databases, two auth systems. This interface is the ONLY place in
 * this backend permitted to know the Portal's API shape; every other
 * module that ever needs something from the Portal goes through this,
 * never calling the Portal's API directly. See Application
 * Architecture, Section 15.
 *
 * No concrete implementation exists yet — the Portal's real API
 * contract is owned by the Portal team, not this codebase. When it's
 * defined, ClientPortalClientImpl implements this interface and wires
 * in the actual HTTP calls; nothing else in this backend needs to change.
 */
public interface ClientPortalClient {

    /**
     * Provisions Portal access for a client — the near-term extension
     * point once Payments is live (a successful payment can trigger
     * this instead of a manual step).
     */
    void provisionAccess(String clientEmail, String clientName);
}
