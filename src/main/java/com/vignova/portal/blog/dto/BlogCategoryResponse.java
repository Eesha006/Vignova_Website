package com.vignova.portal.blog.dto;

import com.vignova.portal.blog.model.BlogCategory;

/** `pillar` matches the frontend's PILLAR_COLOR lookup keys exactly
 * (Elevate/Engage/Empower) — see vignova-website/src/pages/BlogPage.jsx. */
public record BlogCategoryResponse(Long id, String name, String slug, String pillar) {
    public static BlogCategoryResponse from(BlogCategory category) {
        String pillarLabel = switch (category.getPillarColor()) {
            case ELEVATE -> "Elevate";
            case ENGAGE -> "Engage";
            case EMPOWER -> "Empower";
        };
        return new BlogCategoryResponse(category.getId(), category.getName(), category.getSlug(), pillarLabel);
    }
}
