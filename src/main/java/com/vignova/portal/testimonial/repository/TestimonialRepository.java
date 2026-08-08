package com.vignova.portal.testimonial.repository;

import com.vignova.portal.testimonial.model.Testimonial;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TestimonialRepository extends JpaRepository<Testimonial, Long> {
    List<Testimonial> findByPublishedTrueOrderByDisplayOrderAsc();
}
