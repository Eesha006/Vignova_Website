package com.vignova.portal.casestudy.service;

import com.vignova.portal.casestudy.dto.CaseStudyRequest;
import com.vignova.portal.casestudy.model.CaseStudy;
import com.vignova.portal.casestudy.model.Industry;
import com.vignova.portal.casestudy.repository.CaseStudyRepository;
import com.vignova.portal.common.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CaseStudyService {

    private final CaseStudyRepository caseStudyRepository;

    public CaseStudyService(CaseStudyRepository caseStudyRepository) {
        this.caseStudyRepository = caseStudyRepository;
    }

    public List<CaseStudy> listPublished(Industry industryFilter) {
        return industryFilter == null
                ? caseStudyRepository.findByPublishedTrueOrderByCreatedAtDesc()
                : caseStudyRepository.findByPublishedTrueAndIndustryOrderByCreatedAtDesc(industryFilter);
    }

    public List<CaseStudy> listAll() {
        return caseStudyRepository.findAll();
    }

    @Transactional
    public CaseStudy create(CaseStudyRequest request) {
        CaseStudy c = new CaseStudy();
        applyRequest(c, request);
        return caseStudyRepository.save(c);
    }

    @Transactional
    public CaseStudy update(Long id, CaseStudyRequest request) {
        CaseStudy c = getById(id);
        applyRequest(c, request);
        return caseStudyRepository.save(c);
    }

    @Transactional
    public void setPublished(Long id, boolean published) {
        CaseStudy c = getById(id);
        c.setPublished(published);
        caseStudyRepository.save(c);
    }

    @Transactional
    public void delete(Long id) {
        if (!caseStudyRepository.existsById(id)) {
            throw new ResourceNotFoundException("Case study", id);
        }
        caseStudyRepository.deleteById(id);
    }

    private CaseStudy getById(Long id) {
        return caseStudyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Case study", id));
    }

    private void applyRequest(CaseStudy c, CaseStudyRequest request) {
        c.setClientName(request.getClientName());
        c.setIndustry(request.getIndustry());
        c.setChallenge(request.getChallenge());
        c.setMethod(request.getMethod());
        c.setResult(request.getResult());
        c.setMetricHeadline(request.getMetricHeadline());
        c.setImageUrl(request.getImageUrl());
    }
}
