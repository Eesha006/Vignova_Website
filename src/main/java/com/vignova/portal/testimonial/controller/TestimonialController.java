package com.vignova.portal.testimonial.controller;

import com.vignova.portal.common.ApiResponse;
import com.vignova.portal.testimonial.dto.TestimonialResponse;
import com.vignova.portal.testimonial.service.TestimonialService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/testimonials")
public class TestimonialController {

    private final TestimonialService testimonialService;

    public TestimonialController(TestimonialService testimonialService) {
        this.testimonialService = testimonialService;
    }

    @GetMapping
    public ApiResponse<List<TestimonialResponse>> listPublished() {
        List<TestimonialResponse> testimonials = testimonialService.listPublished().stream()
                .map(TestimonialResponse::from)
                .toList();
        return ApiResponse.of(testimonials);
    }
}
