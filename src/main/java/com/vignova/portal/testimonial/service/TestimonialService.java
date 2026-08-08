package com.vignova.portal.testimonial.service;

import com.vignova.portal.common.exception.ResourceNotFoundException;
import com.vignova.portal.testimonial.dto.TestimonialRequest;
import com.vignova.portal.testimonial.model.Testimonial;
import com.vignova.portal.testimonial.repository.TestimonialRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TestimonialService {

    private final TestimonialRepository testimonialRepository;

    public TestimonialService(TestimonialRepository testimonialRepository) {
        this.testimonialRepository = testimonialRepository;
    }

    public List<Testimonial> listPublished() {
        return testimonialRepository.findByPublishedTrueOrderByDisplayOrderAsc();
    }

    public List<Testimonial> listAll() {
        return testimonialRepository.findAll();
    }

    @Transactional
    public Testimonial create(TestimonialRequest request) {
        Testimonial t = new Testimonial();
        applyRequest(t, request);
        return testimonialRepository.save(t);
    }

    @Transactional
    public Testimonial update(Long id, TestimonialRequest request) {
        Testimonial t = getById(id);
        applyRequest(t, request);
        return testimonialRepository.save(t);
    }

    @Transactional
    public Testimonial setPublished(Long id, boolean published) {
        Testimonial t = getById(id);
        t.setPublished(published);
        return testimonialRepository.save(t);
    }

    @Transactional
    public void delete(Long id) {
        if (!testimonialRepository.existsById(id)) {
            throw new ResourceNotFoundException("Testimonial", id);
        }
        testimonialRepository.deleteById(id);
    }

    private Testimonial getById(Long id) {
        return testimonialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Testimonial", id));
    }

    private void applyRequest(Testimonial t, TestimonialRequest request) {
        t.setClientName(request.getClientName());
        t.setCompany(request.getCompany());
        t.setDesignation(request.getDesignation());
        t.setQuote(request.getQuote());
        t.setPhotoUrl(request.getPhotoUrl());
        t.setRating(request.getRating());
        t.setVideoUrl(request.getVideoUrl());
        t.setDisplayOrder(request.getDisplayOrder());
    }
}
