package com.vignova.portal.auth.model;

/** ADMIN has full access. EDITOR is scoped to the Blog module — for a
 * future content writer who shouldn't be able to touch availability,
 * payments or other admins. See Application Architecture, Section 11. */
public enum Role {
    ADMIN,
    EDITOR
}
