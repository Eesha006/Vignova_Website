package com.vignova.portal.testimonial.dto;

import com.vignova.portal.testimonial.model.Testimonial;

public record TestimonialResponse(
        Long id,
        String clientName,
        String company,
        String designation,
        String quote,
        String photoUrl,
        Integer rating,
        String videoUrl,
        boolean published
) {
    public static TestimonialResponse from(Testimonial t) {
        return new TestimonialResponse(
                t.getId(), t.getClientName(), t.getCompany(), t.getDesignation(),
                t.getQuote(), t.getPhotoUrl(), t.getRating(), t.getVideoUrl(), t.isPublished()
        );
    }
}
