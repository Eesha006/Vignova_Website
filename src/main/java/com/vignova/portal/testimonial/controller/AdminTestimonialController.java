package com.vignova.portal.testimonial.controller;

import com.vignova.portal.common.ApiResponse;
import com.vignova.portal.testimonial.dto.TestimonialRequest;
import com.vignova.portal.testimonial.dto.TestimonialResponse;
import com.vignova.portal.testimonial.model.Testimonial;
import com.vignova.portal.testimonial.service.TestimonialService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/testimonials")
@PreAuthorize("hasRole('ADMIN')")
public class AdminTestimonialController {

    private final TestimonialService testimonialService;

    public AdminTestimonialController(TestimonialService testimonialService) {
        this.testimonialService = testimonialService;
    }

    @GetMapping
    public ApiResponse<List<TestimonialResponse>> listAll() {
        return ApiResponse.of(testimonialService.listAll().stream().map(TestimonialResponse::from).toList());
    }

    @PostMapping
    public ApiResponse<TestimonialResponse> create(@Valid @RequestBody TestimonialRequest request) {
        Testimonial t = testimonialService.create(request);
        return ApiResponse.of(TestimonialResponse.from(t));
    }

    @PutMapping("/{id}")
    public ApiResponse<TestimonialResponse> update(@PathVariable Long id, @Valid @RequestBody TestimonialRequest request) {
        Testimonial t = testimonialService.update(id, request);
        return ApiResponse.of(TestimonialResponse.from(t));
    }

    @PutMapping("/{id}/publish")
    public ApiResponse<TestimonialResponse> publish(@PathVariable Long id) {
        return ApiResponse.of(TestimonialResponse.from(testimonialService.setPublished(id, true)));
    }

    @PutMapping("/{id}/unpublish")
    public ApiResponse<TestimonialResponse> unpublish(@PathVariable Long id) {
        return ApiResponse.of(TestimonialResponse.from(testimonialService.setPublished(id, false)));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(@PathVariable Long id) {
        testimonialService.delete(id);
        return ApiResponse.of("Testimonial deleted.");
    }
}
