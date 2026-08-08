package com.vignova.portal.casestudy.repository;

import com.vignova.portal.casestudy.model.CaseStudy;
import com.vignova.portal.casestudy.model.Industry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CaseStudyRepository extends JpaRepository<CaseStudy, Long> {
    List<CaseStudy> findByPublishedTrueOrderByCreatedAtDesc();
    List<CaseStudy> findByPublishedTrueAndIndustryOrderByCreatedAtDesc(Industry industry);
}
